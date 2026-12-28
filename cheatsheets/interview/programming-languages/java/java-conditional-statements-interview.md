---
title: "Вопросы на собеседовании: Условные конструкции Java"
description: "Условные конструкции Java: if/else, switch, switch expression, pattern matching, sealed classes, циклы, try-catch-finally и best practices"
tags:
  - interview
  - programming-languages
  - java-conditional-statements-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Conditional Statements"
  - "Java условные операторы"
  - "Java switch expression"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Условные конструкции Java

Условные конструкции и управление потоком выполнения -- одна из базовых тем на собеседовании по `Java`. Вопросы охватывают классические `if/else` и `switch`, современные `switch expression` (`Java 14+`), `pattern matching` (`Java 16-21`), `sealed classes`, циклы, обработку исключений и best practices. Тема тесно связана с [Java Core](java-core-interview.md), [ООП в Java](java-oop-interview.md) и [системой типов Java](java-types-interview.md).

## Полезные ссылки

### Официальная документация

- [Java Tutorial -- Control Flow](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/flow.html) -- базовые управляющие конструкции
- [Java Language Specification -- Statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html) -- спецификация операторов в JLS 21
- [JEP 441: Pattern Matching for switch](https://openjdk.org/jeps/441) -- финальная версия pattern matching в `Java 21`
- [JEP 394: Pattern Matching for instanceof](https://openjdk.org/jeps/394) -- финальная версия в `Java 16`
- [JEP 409: Sealed Classes](https://openjdk.org/jeps/409) -- sealed classes в `Java 17`

- [JLS 21, Expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html)
- [JVMS 21, инструкции JVM](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-6.html)
- [JEP 361](https://openjdk.org/jeps/361), [JEP 440](https://openjdk.org/jeps/440), [JEP 456](https://openjdk.org/jeps/456)
- [Stream API Java 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/stream/Stream.html)

### Статьи

- [Pattern Matching for Switch -- Baeldung](https://www.baeldung.com/java-switch-pattern-matching) -- подробный разбор pattern matching в switch
- [Java Switch Statement -- Baeldung](https://www.baeldung.com/java-switch) -- switch statement и switch expression
- [Pattern Matching for instanceof -- Baeldung](https://www.baeldung.com/java-pattern-matching-instanceof) -- pattern matching для instanceof
- [Sealed Classes and Interfaces -- Baeldung](https://www.baeldung.com/java-sealed-classes-interfaces) -- sealed классы
- [Guide to the yield Keyword -- Baeldung](https://www.baeldung.com/java-yield-switch) -- ключевое слово yield

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Условия `if` и `switch` (классика)**
- [Q1. (!) Опишите операторы `if-then` и `if-then-else`. Какие типы выражений допустимы в условии?](#q1--опишите-операторы-if-then-и-if-then-else-какие-типы-выражений-допустимы-в-условии)
- [Q2. (!) Опишите оператор `switch`. Какие типы можно использовать в выражении `switch`?](#q2--опишите-оператор-switch-какие-типы-можно-использовать-в-выражении-switch)
- [Q3. Что такое `fall-through` в `switch` и когда он полезен?](#q3-что-такое-fall-through-в-switch-и-когда-он-полезен)
- [Q4. Когда предпочтительнее `switch` вместо `if-else` и наоборот?](#q4-когда-предпочтительнее-switch-вместо-if-else-и-наоборот)
- [Q5. Что такое тернарный оператор и когда его использовать?](#q5-что-такое-тернарный-оператор-и-когда-его-использовать)

**`Switch expression` (`Java 14+`)**
- [Q6. (!) Что такое `switch expression` и чем он отличается от `switch statement`?](#q6--что-такое-switch-expression-и-чем-он-отличается-от-switch-statement)
- [Q7. (!) Что такое `yield` в `switch expression`?](#q7--что-такое-yield-в-switch-expression)
- [Q8. (!) Что такое `exhaustive switch` и зачем он нужен?](#q8--что-такое-exhaustive-switch-и-зачем-он-нужен)
- [Q9. Можно ли комбинировать стрелочный и двоеточный синтаксис в одном `switch`?](#q9-можно-ли-комбинировать-стрелочный-и-двоеточный-синтаксис-в-одном-switch)

**`Pattern matching` (`Java 16-21`)**
- [Q10. (!) Что такое `pattern matching for instanceof` (`Java 16`)?](#q10--что-такое-pattern-matching-for-instanceof-java-16)
- [Q11. (!) Что такое `pattern matching for switch` (`Java 21`)?](#q11--что-такое-pattern-matching-for-switch-java-21)
- [Q12. (!) Что такое `guarded patterns` (клауза `when`)?](#q12--что-такое-guarded-patterns-клауза-when)
- [Q13. Как обрабатывается `null` в `pattern matching for switch`?](#q13-как-обрабатывается-null-в-pattern-matching-for-switch)
- [Q14. Что такое `dominance` (доминирование) паттернов и порядок `case`?](#q14-что-такое-dominance-доминирование-паттернов-и-порядок-case)
- [Q15. (!) Как `sealed classes` работают с `pattern matching for switch`?](#q15--как-sealed-classes-работают-с-pattern-matching-for-switch)
- [Q16. Что такое `record patterns` (`Java 21`) и деконструкция записей?](#q16-что-такое-record-patterns-java-21-и-деконструкция-записей)
- [Q17. Что такое `unnamed patterns` (`Java 22`)?](#q17-что-такое-unnamed-patterns-java-22)

**Циклы**
- [Q18. Какие типы циклов поддерживает `Java`?](#q18-какие-типы-циклов-поддерживает-java)
- [Q19. Что такое расширенный цикл `for-each`?](#q19-что-такое-расширенный-цикл-for-each)
- [Q20. (!) В чём разница между немаркированным и маркированным `break`?](#q20--в-чём-разница-между-немаркированным-и-маркированным-break)
- [Q21. В чём разница между немаркированным и маркированным `continue`?](#q21-в-чём-разница-между-немаркированным-и-маркированным-continue)
- [Q22. В чём разница между `break` и `return` в контексте циклов?](#q22-в-чём-разница-между-break-и-return-в-контексте-циклов)
- [Q23. Как обработать бесконечный цикл и когда он уместен?](#q23-как-обработать-бесконечный-цикл-и-когда-он-уместен)

**`try-catch-finally` и `try-with-resources`**
- [Q24. (!) Опишите поток выполнения `try-catch-finally`.](#q24--опишите-поток-выполнения-try-catch-finally)
- [Q25. В каких ситуациях блок `finally` может не выполниться?](#q25-в-каких-ситуациях-блок-finally-может-не-выполниться)
- [Q26. Каков результат выполнения кода с `return` в `catch` и присваиванием в `finally`?](#q26-каков-результат-выполнения-кода-с-return-в-catch-и-присваиванием-в-finally)
- [Q27. (!) Как работает `try-with-resources` и что такое `suppressed exceptions`?](#q27--как-работает-try-with-resources-и-что-такое-suppressed-exceptions)
- [Q28. Как обработать несколько исключений в одном `catch` (`Java 7+`)?](#q28-как-обработать-несколько-исключений-в-одном-catch-java-7)

**Best practices и продвинутые темы**
- [Q29. (!) Как избежать глубокой вложенности `if-else` (`guard clauses`)?](#q29--как-избежать-глубокой-вложенности-if-else-guard-clauses)
- [Q30. Как заменить цепочку `if-else` паттерном `Strategy`?](#q30-как-заменить-цепочку-if-else-паттерном-strategy)
- [Q31. Что такое `assert` и когда его применять?](#q31-что-такое-assert-и-когда-его-применять)
- [Q32. Как условия влияют на производительность (`tableswitch` vs `lookupswitch`)?](#q32-как-условия-влияют-на-производительность-tableswitch-vs-lookupswitch)
- [Q33. Как использовать условия в `Stream API` (`filter`, `takeWhile`, `dropWhile`)?](#q33-как-использовать-условия-в-stream-api-filter-takewhile-dropwhile)
- [Q34. Как условия и ветвление связаны с тестируемостью и цикломатической сложностью?](#q34-как-условия-и-ветвление-связаны-с-тестируемостью-и-цикломатической-сложностью)
- [Q35. Как эволюционировал `switch` от `Java 1` до `Java 21+`?](#q35-как-эволюционировал-switch-от-java-1-до-java-21)

**Short-circuit evaluation и оптимизация условий**
- [Q36. Что такое short-circuit evaluation и как использовать его для оптимизации?](#q36-что-такое-short-circuit-evaluation-и-как-использовать-его-для-оптимизации)
- [Q37. Каков правильный порядок проверок в условиях для максимальной производительности?](#q37-каков-правильный-порядок-проверок-в-условиях-для-максимальной-производительности)

**Антипаттерны и читаемость**
- [Q38. Каковы антипаттерны использования тернарного оператора?](#q38-каковы-антипаттерны-использования-тернарного-оператора)
- [Q39. `if-else` vs `switch` vs `Map dispatch` — производительность и читаемость?](#q39-if-else-vs-switch-vs-map-dispatch--производительность-и-читаемость)

**Null checks и defensive programming**
- [Q40. Как правильно делать null-checks: `Objects.requireNonNull`, `Optional`, fail-fast?](#q40-как-правильно-делать-null-checks-objectsrequirenonnull-optional-fail-fast)

**Stream API и условия**
- [Q41. Как использовать условия в `Stream API` с `map` и `flatMap`?](#q41-как-использовать-условия-в-stream-api-с-map-и-flatmap)

**Pattern matching: продвинутые темы**
- [Q42. Как использовать `sealed classes` с `guards` в реальном коде?](#q42-как-использовать-sealed-classes-с-guards-в-реальном-коде)

---

## Q1. (!) Опишите операторы `if-then` и `if-then-else`. Какие типы выражений допустимы в условии?

```java
// Java 21. Выполните каждый вызов в отдельном прогоне.
static void byAge(int age) {
    if (age >= 18) System.out.println("доступ");
    else System.out.println("отказ");
}
static void byFlag(Boolean flag) {
    if (flag) System.out.println("доступ");
    else System.out.println("отказ");
}
// Вызовы: byAge(19) и byFlag(null).
```

При `age >= 18` печатается `доступ`. Для `flag` компиляция проходит, но распаковка `null` бросает `NullPointerException` до входа в любую ветку.

`if-then` выполняет блок кода, только если условие истинно. `if-then-else` добавляет альтернативную ветку, которая срабатывает при `false`. Ветки `else if` позволяют выстроить цепочку взаимоисключающих условий – условия проверяются по порядку до первого истинного:

```java
if (age >= 21) {
    System.out.println("Допущен");
} else if (age >= 18) {
    System.out.println("Ограниченный доступ");
} else {
    System.out.println("Не допущен");
}
```

**Главное про тип условия:** в `Java` условие `if` принимает **только** `boolean` или его обёртку `Boolean`. В отличие от `C/C++`, нельзя подставить `int`, `String` или `null` – это ошибка компиляции, а не «истинно/ложно по значению». Поэтому `if (count)` или `if (str)` не скомпилируются.

**Подводный камень:** если в условии стоит обёртка `Boolean` со значением `null`, при автораспаковке (unboxing) в примитив бросается `NullPointerException` – на ровном месте, без явного разыменования:

```java
Boolean flag = null;
if (flag) {
    System.out.println("enabled");
}
```

## Q2. (!) Опишите оператор `switch`. Какие типы можно использовать в выражении `switch`?

```java
// Java 21 без preview. Каждый вариант проверяется отдельно.
// A: int key = 1;
// B: long key = 1L;
// Для варианта A также проверьте замену case 1 на case Integer.parseInt("1").
switch (key) {
    case 1: System.out.println("one"); break;
    default: System.out.println("other");
}
```

Вариант A печатает `one`. Вариант B не компилируется в Java 21. Замена `case 1` вызовом `Integer.parseInt` тоже не компилируется. Селектор вычисляют один раз. Если подходящей метки и `default` нет, классический statement с ненулевым селектором заканчивается без действий.

`switch` выбирает одну из веток по значению выражения-селектора, сравнивая его с константами в метках `case`. При отсутствии совпадения выполняется `default`, если он есть. Это компактная замена длинной цепочке `if-else`, когда сравнивается одна переменная с набором конкретных значений:

```java
switch (yearsOfExperience) {
    case 0:
        System.out.println("Student");
        break;
    case 1:
        System.out.println("Junior");
        break;
    case 2:
    case 3:
        System.out.println("Middle");
        break;
    default:
        System.out.println("Senior");
}
```

Набор допустимых типов селектора расширялся от версии к версии:

| Версия `Java` | Допустимые типы |
|---|---|
| 1.0 | `byte`, `short`, `char`, `int` |
| 5.0 | + `enum`, `Byte`, `Short`, `Character`, `Integer` |
| 7 | + `String` |
| 21+ (pattern matching) | + любой ссылочный тип через type patterns |

`long`, `float`, `double` и `boolean` как примитивные селекторы недопустимы в Java 21 и 22 без preview. С Java 21 ссылочные типы `Long`, `Float`, `Double` и `Boolean` допустимы. Поддержка остальных примитивных селекторов описана отдельно в [JEP 530](https://openjdk.org/jeps/530) для Java 26, где это четвёртое preview.

**Ограничение на метки:** константные `case` требуют константного выражения или `enum`-константы. Обычный вызов метода не годится. В Java 21 совместимую enum-константу можно указать квалифицированным именем. Метка `case` может содержать type pattern и `case null`; это не константные выражения.

## Q3. Что такое `fall-through` в `switch` и когда он полезен?

```java
int operation = 2;
int number = 10;
switch (operation) {
    case 1:
        number += 10;
        break;
    case 2:
        number -= 6;
    case 3:
        number *= 5;
        break;
}
System.out.println(number);
```

Печатается `20`. После `case 2` выполняется умножение из группы `case 3`, хотя селектор равен `2`. Fall-through происходит при нормальном завершении группы. `return`, `throw` и `yield` тоже могут прервать этот путь.

`Fall-through` – «проваливание» выполнения в следующие ветки `case`, когда в текущей нет `break`. После совпадения с меткой управление идёт строго вниз по коду, **игнорируя остальные `case`-метки**, пока не встретит `break` или конец `switch`. Это поведение классического `switch` с двоеточием. В Java 21 нельзя провалиться из предыдущей группы в группу, чья метка объявляет pattern variable: привязка могла бы отсутствовать.

**Где fall-through полезен:** когда несколько меток должны выполнять один и тот же код. Пустые `case` подряд группируют значения, и общий блок пишется один раз:

```java
switch (month) {
    case 1: case 3: case 5: case 7: case 8: case 10: case 12:
        days = 31;
        break;
    case 2:
        days = 28;
        break;
    default:
        days = 30;
}
```

**Вывод:** в любой форме `switch` со стрелочным синтаксисом (`->`) fall-through **невозможен** в принципе – каждая ветка выполняется изолированно. Это устраняет целый класс ошибок «забытого `break`», поэтому современный код предпочитает стрелочный синтаксис.

## Q4. Когда предпочтительнее `switch` вместо `if-else` и наоборот?

```text
// Java 21. Две независимые задачи. Приоритет: читаемость и контроль покрытия.
enum Status { NEW, PAID, CANCELLED }
// A: вернуть отдельный текст для каждого Status без null.
// При добавлении статуса компилятор должен запросить обработку.
// B: отклонить отсутствующий пароль или строку короче 8 символов.
// String password может быть null.
```

Для A подойдёт `switch` expression с перечислением констант `Status` без `default`. Для B достаточно `if` с null-проверкой перед вызовом метода на строке. Порог по количеству веток язык не задаёт.

Короткое правило: `switch` удобен для выбора по одному значению или типу; `if-else` – для разных предикатов и диапазонов. Для `switch` в Java 21 доступны type patterns и `when`, поэтому граница зависит от конкретной задачи. Скорость проверяют измерением.

| Критерий | `switch` | `if-else` |
|---|---|---|
| Тип условия | Значение, тип и `when` в Java 21 | Разные предикаты и диапазоны |
| Читаемость | Удобен для набора веток одной операции | Удобен для коротких независимых проверок |
| Расширяемость | enum + exhaustive -- компилятор проверит | Требует ручной проверки |
| Производительность | Зависит от меток и JIT | Зависит от проверок и JIT |

```java
// switch -- набор конкретных значений
String description = switch (httpStatus) {
    case 200 -> "OK";
    case 404 -> "Not Found";
    case 500 -> "Server Error";
    default -> "Unknown";
};

// if-else -- сложные условия с диапазонами
if (password == null || password.isEmpty()) {
    throw new ValidationException("Password required");
} else if (password.length() < 8) {
    throw new ValidationException("Too short");
}
```

## Q5. Что такое тернарный оператор и когда его использовать?

```java
// Java 21. int score = 59; int x = -4.
int score = 59;
int x = -4;
String status = score >= 60 ? "Pass" : "Fail";
int abs = x >= 0 ? x : -x;
var number = score >= 60 ? 1 : 2.0;
```

Значения в примере: `Fail`, `4` и `2.0`. Статический тип `number` здесь `double`. Вычисляется только выбранная ветвь. В общем случае тип зависит от категории операндов и правил JLS §15.25, в том числе от специальных правил для некоторых узких числовых типов и констант.

Тернарный оператор `condition ? valueIfTrue : valueIfFalse` – единственный трёхместный (тернарный) оператор в `Java`. Ключевое отличие от `if`: это **выражение**, а не инструкция, – оно возвращает значение, которое можно сразу присвоить или передать в аргумент:

```java
String status = score >= 60 ? "Pass" : "Fail";
int abs = x >= 0 ? x : -x;
```

**Когда применять:**
- Только для простых присваиваний или возвратов в одну строку, где обе ветви тривиальны.
- **Не вкладывать** тернарные операторы друг в друга – вложенность мгновенно превращает строку в ребус.
- Если веток больше двух – это сигнал перейти на `switch expression` (`Java 14+`).
- Помни про тип результата: в числовом примере смешение `int` и `double` приводит к промоции, поэтому `true ? 1 : 2.0` даёт `double`, а не `int`.

```java
// Плохо -- вложенный тернарный
String level = exp > 5 ? "Senior" : exp > 2 ? "Middle" : exp > 0 ? "Junior" : "Student";

// Хорошо -- switch expression
String level = switch (exp) {
    case 0 -> "Student";
    case 1, 2 -> "Junior";
    case 3, 4, 5 -> "Middle";
    default -> exp > 5 ? "Senior" : "Student";
};
```

## Q6. (!) Что такое `switch expression` и чем он отличается от `switch statement`?

```java
// Java 14 без preview. DayOfWeek импортирован из java.time.
DayOfWeek day = DayOfWeek.SATURDAY;
switch (day) {
    case SATURDAY, SUNDAY -> System.out.println("Выходной");
    default -> System.out.println("Будний день");
}
String text = switch (day) {
    case SATURDAY, SUNDAY -> "Выходной";
    default -> "Будний день";
};
```

```mermaid
flowchart LR
    A["day = SATURDAY"] --> B["switch с вызовами print"]
    A --> C["String text = switch"]
```

Первый `switch` печатает `Выходной`. Второй вычисляет ту же строку для присваивания. После `->` statement принимает выражение, разрешённое как отдельная инструкция, блок или `throw`. Expression может вычислять произвольное допустимое выражение либо завершить ветку через `throw`.

`switch expression` (финальный в `Java 14`, JEP 361) – это форма `switch`, которая **возвращает значение**, тогда как классический `switch statement` лишь выполняет ветки ради побочных эффектов. Expression должен покрывать все значения и дать результат. Обе формы допускают стрелочные и двоеточные метки; стрелочная форма не проваливается в следующую ветку, а двоеточная может.

```mermaid
graph TD
    A[switch] --> B[switch statement]
    A --> C[switch expression]
    B --> D["case L: или case L ->"]
    B --> E["Не возвращает значение"]
    B --> F["break для выхода из двоеточной ветки"]
    C --> G["case L -> или case L:"]
    C --> H["Возвращает значение"]
    C --> I["yield для блока с результатом"]
    C --> J["Exhaustive – проверка полноты"]
```

| Свойство | `switch statement` | `switch expression` |
|---|---|---|
| Синтаксис | `case L:` или `case L ->` | `case L:` или `case L ->` |
| `Fall-through` | В двоеточных ветках | В двоеточных ветках, если управление продолжается |
| Возвращает значение | Нет | Да |
| Exhaustiveness | Обязательна для enhanced statement, см. Q8 | Обязательна |
| Множественные метки | Допустимы | Допустимы |

```java
// Вариант с двоеточиями. day имеет тип java.time.DayOfWeek.
String text;
switch (day) {
    case MONDAY:
    case FRIDAY:
        text = "Рабочий день";
        break;
    case SATURDAY:
    case SUNDAY:
        text = "Выходной";
        break;
    default:
        text = "Середина недели";
}

// Отдельный вариант на Java 14+
String expressionText = switch (day) {
    case MONDAY, FRIDAY -> "Рабочий день";
    case SATURDAY, SUNDAY -> "Выходной";
    default -> "Середина недели";
};  // обратите внимание на точку с запятой!
```

## Q7. (!) Что такое `yield` в `switch expression`?

```java
// Java 14 без preview. Что возвращает метод для statusCode = 404?
static String label(int statusCode) {
    String result = switch (statusCode) {
        case 404 -> {
            System.out.print("miss ");
            yield "Not Found";
        }
        case 500 -> throw new IllegalStateException("server error");
        default -> "OK";
    };
    return "[" + result + "]";
}
```

Сначала печатается `miss `, затем метод возвращает `[Not Found]`. `yield` передаёт значение всему `switch` expression, после чего продолжается исполнение метода. Если ветка завершает работу исключением, `yield` ей не требуется. Нормально выйти из стрелочного блока expression без результата нельзя.

`yield` отдаёт значение из ветки `switch expression`, когда ветка – это блок `{ ... }`, а не одно выражение. Правило простое: `case L -> выражение` возвращает значение неявно; но как только справа от стрелки стоит фигурный блок (нужна логика перед возвратом), при выходе со значением его задаёт `yield`:

```java
String result = switch (statusCode) {
    case 200 -> "OK";  // неявный return значения

    case 404 -> {
        logger.warn("Resource not found");
        yield "Not Found";  // явный yield из блока
    }

    case 500 -> {
        logger.error("Internal server error");
        notifyOps();
        yield "Server Error";  // значение для switch expression
    }

    default -> "Unknown: " + statusCode;
};
```

**Важно:** `yield` можно использовать и с двоеточным синтаксисом (`case L:`) внутри `switch expression`:

```java
String result = switch (x) {
    case 1:
        yield "one";   // yield вместо break в switch expression
    case 2:
        yield "two";
    default:
        yield "other";
};
```

`yield` -- **не** `return`. Он завершает вычисление охватывающего `switch expression`, а не метод.

## Q8. (!) Что такое `exhaustive switch` и зачем он нужен?

```java
// Java 21. Текущий код компилируется вместе с enum.
// Затем в Season добавляют MONSOON и заново компилируют метод.
enum Season { SPRING, SUMMER, AUTUMN, WINTER }

static String clothes(Season season) {
    return switch (season) {
        case SPRING -> "Куртка";
        case SUMMER -> "Футболка";
        case AUTUMN -> "Плащ";
        case WINTER -> "Пуховик";
    };
}
```

После добавления `MONSOON` компиляция метода завершится ошибкой. В Java 21 исчерпываемость нужна также enhanced `switch` statement: достаточно селектора нового ссылочного типа, метки с паттерном или `case null`. Исчерпываемость по типам не обрабатывает `null` автоматически. При отдельной замене enum без перекомпиляции потребителя неожиданный ненулевой селектор в таком expression приводит в Java 21 к `MatchException`.

**Exhaustive switch** – это `switch`, который покрывает требуемые спецификацией варианты типа селектора, не оставляя «дыр». Для `switch expression` это требование компилятора: выражение должно дать результат при нормальном завершении. В Java 21 полнота может требоваться и от statement с pattern или null labels. Для `enum` это значит перечислить все константы (или поставить `default`):

**Зачем это нужно:**
- При добавлении новой константы в `enum` компилятор сообщит об ошибке при повторной компиляции expressions без покрытия новой константы. Это превращает рантайм-баг в ошибку сборки.
- Снижает риск молча пропустить случай.
- Для `sealed`-классов компилятор по списку `permits` тоже проверяет, что покрыты все подтипы.

**Когда `default` всё-таки нужен:**
- Для выражения `switch` по отдельным константам `int` или `String`, если перечисленные метки не покрывают тип.
- Как «страховочная сетка» на случай неизвестных значений.

```java
// Рекомендация: бросать исключение в default для enum
String msg = switch (status) {
    case ACTIVE -> "Active";
    case INACTIVE -> "Inactive";
    // Новый PENDING попадёт сюда. Перекомпиляция сама об этом не сообщит.
    default -> throw new IllegalStateException("Unexpected: " + status);
};
```

## Q9. Можно ли комбинировать стрелочный и двоеточный синтаксис в одном `switch`?

```java
// Java 21. Проверяется компиляция всего фрагмента.
int x = 2;
switch (x) {
    case 1 -> System.out.println("one");
    case 2:
        System.out.println("two");
        break;
}
```

Компилятор отклоняет фрагмент. Можно выбрать другой стиль для отдельного, в том числе вложенного, `switch`.

Нет. В пределах одного `switch` – будь то statement или expression – стрелочный (`case L ->`) и двоеточный (`case L:`) синтаксис смешивать **запрещено**: компилятор выдаст ошибку. Стиль выбирается один на весь блок:

**Рекомендация:** с `Java 14+` основным выбирают стрелочный синтаксис (`->`) – он исключает fall-through и читается чище.

## Q10. (!) Что такое `pattern matching for instanceof` (`Java 16`)?

```java
// Java 16 без preview. Вызовы: length("hello"), length(null), length(5).
static int length(Object obj) {
    if (!(obj instanceof String s)) {
        return -1;
    }
    return s.length();
}
```

Вызовы возвращают `5`, `-1` и `-1`. До `return s.length()` доходят только пути, на которых паттерн совпал. `instanceof` с `null` даёт `false`.

`Pattern matching for instanceof` (финальный в `Java 16`, JEP 394) объединяет проверку типа и приведение в один шаг: если `obj instanceof String s` истинно, компилятор сам приводит `obj` к `String` и кладёт результат в переменную `s`. Это убирает дублирование `instanceof` + ручной cast, где легко ошибиться с типом:

```java
// До Java 16 – явное приведение
if (obj instanceof String) {
    String s = (String) obj;
    System.out.println(s.length());
}

// Java 16+ – pattern variable
if (obj instanceof String s) {
    System.out.println(s.length());  // s уже типизирована
}
```

**Область видимости (flow scoping):** переменная-паттерн `s` видна не во всём методе, а только там, где компилятор может **доказать**, что паттерн совпал. Эта область вычисляется из потока управления, поэтому работает и после early-return, и в правой части `&&`:

```java
if (obj instanceof String s && s.length() > 5) {
    // s доступна -- && гарантирует, что instanceof == true
}

if (!(obj instanceof String s)) {
    return;  // early return
}
// s доступна здесь – компилятор знает, что obj – String
s.toUpperCase();
```

Это первый шаг к полноценному pattern matching, продолженный в [sealed classes](java-oop-interview.md) и `switch` (`Java 21`).

## Q11. (!) Что такое `pattern matching for switch` (`Java 21`)?

```java
// Java 21 без preview. Вызовы: format(7), format("7"), format(null).
static String format(Object obj) {
    return switch (obj) {
        case Integer i -> "int: " + i;
        case Double d -> "double: " + d;
        case String s -> "string: " + s;
        case null -> "null";
        default -> "unknown";
    };
}
```

Результаты: `int: 7`, `string: 7`, `null`. Выбор определяется типом и значением объекта, поэтому строка из цифр обрабатывается как строка.

`Pattern matching for switch` (финальный в `Java 21`, JEP 441) разрешает в `case` сравнивать не с константой, а с **паттерном по типу** (`case String s`), добавлять условие (`when`) и явно ловить `null`. По сути это компактная и проверяемая компилятором замена длинной лестнице `if (obj instanceof ...) ... else if`:

```java
// Java 16+, цепочка instanceof
static String formatWithIf(Object obj) {
    if (obj instanceof Integer i) {
        return "int: %d".formatted(i);
    } else if (obj instanceof Double d) {
        return "double: %.2f".formatted(d);
    } else if (obj instanceof String s) {
        return "string: %s".formatted(s);
    }
    return obj == null ? "null" : "unknown";
}

// Java 21 без preview
static String format(Object obj) {
    return switch (obj) {
        case Integer i -> "int: %d".formatted(i);
        case Double d  -> "double: %.2f".formatted(d);
        case String s  -> "string: %s".formatted(s);
        case null      -> "null";
        default        -> "unknown";
    };
}
```

Обе реализации возвращают текст `null` для пустой ссылки и `unknown` для ненулевого объекта, тип которого не обработан.

Ключевые возможности:
- **Type patterns**: `case Integer i` -- проверка типа + binding variable
- **Null handling**: `case null` -- явная обработка (до `Java 21` без preview switch по `null` бросал `NullPointerException`)
- **Guarded patterns**: `case String s when s.length() > 5` -- дополнительное условие
- **Exhaustiveness**: компилятор проверяет полноту для `sealed` типов

## Q12. (!) Что такое `guarded patterns` (клауза `when`)?

```java
// Java 21. Вызовы: categorize(""), categorize("ok"), categorize(0).
static String categorize(Object obj) {
    return switch (obj) {
        case String s when s.isEmpty() -> "empty";
        case String s -> "text";
        case Integer i when i == 0 -> "zero";
        case Integer i -> "number";
        case null, default -> "other";
    };
}
```

Результаты: `empty`, `text`, `zero`. Guard вычисляется после успешного сопоставления типа. При `false` поиск продолжается с последующими метками. Guard может иметь тип `boolean` или `Boolean`. Константный `false` запрещён. Для покрытия и доминирования guard с константным `true` считается отсутствующим.

`Guarded pattern` – это паттерн плюс дополнительное булево условие после ключевого слова `when`. Ветка срабатывает, только если совпал и тип, и условие. Это позволяет различать значения одного типа (например, пустая строка против длинной) прямо в `switch`, не вкладывая внутрь `if`:

```java
static String categorize(Object obj) {
    return switch (obj) {
        case String s when s.isEmpty()      -> "пустая строка";
        case String s when s.length() > 100 -> "длинная строка";
        case String s                        -> "строка: " + s;
        case Integer i when i < 0           -> "отрицательное число";
        case Integer i when i == 0          -> "ноль";
        case Integer i                       -> "положительное число: " + i;
        case null                            -> "null";
        default                              -> "неизвестный тип";
    };
}
```

**Нюанс:** `when` – не полноценное зарезервированное слово, а контекстно-зависимое (context-sensitive): оно особо трактуется только внутри `case`, а в остальном коде `when` спокойно остаётся допустимым именем переменной. `when` заменил синтаксис guarded patterns с `&&` в третьем preview (Java 19) и сохранился в финальной Java 21.

## Q13. Как обрабатывается `null` в `pattern matching for switch`?

```java
// Java 21. Вызов describe(null).
// Затем отдельно замените default на case null, default и повторите вызов.
static String describe(Object input) {
    return switch (input) {
        case String s -> "string";
        case Integer i -> "int";
        default -> "other";
    };
}
```

Первый вызов бросает `NullPointerException`, второй возвращает `other`. Обычный `default` и одиночный паттерн `case Object o` не подхватывают `null`. `case null` доступен без preview с Java 21.

До `Java 21` без preview `switch` бросал `NullPointerException`, едва селектор оказывался `null` – приходилось ставить отдельную `if`-проверку перед ним. С `Java 21` появилась метка `case null`, которая ловит `null` как обычную ветку:

```java
String result = switch (input) {
    case null             -> "null value";
    case String s         -> "string: " + s;
    case Integer i        -> "int: " + i;
    default               -> "other";
};
```

Если `null` и неизвестные значения нужно обработать одинаково, метки объединяют – `case null, default`:

```java
String result = switch (input) {
    case String s  -> "string";
    case Integer i -> "int";
    case null, default -> "null или неизвестный тип";
};
```

**Важно:** поведение по умолчанию не изменилось – если `case null` не написан явно, `null` по-прежнему приводит к `NullPointerException`. Это сделано ради обратной совместимости со старым кодом.

## Q14. Что такое `dominance` (доминирование) паттернов и порядок `case`?

```java
// Java 21 без preview. Проверяется компиляция метода целиком.
static String describe(Object obj) {
    return switch (obj) {
        case Object o -> "object";
        case String s -> "string";
    };
}
```

```mermaid
flowchart TB
    A["Селектор Object"] --> B["Верхняя метка: Object o"]
    B --> C["Следующая метка: String s"]
```

Метод не компилируется: безусловный для `Object` паттерн покрывает все ненулевые `String` и доминирует над следующей меткой. Если поменять метки местами, метод скомпилируется. Неконстантный guard компилятор не доказывает истинным для всех значений. При анализе доминирования паттерн с `when true` рассматривается как паттерн без guard.

`Dominance` (доминирование) – ситуация, когда более общий паттерн стоит раньше более конкретного и «перехватывает» все значения, не давая нижней ветке сработать. Поскольку `case` проверяются сверху вниз, такой порядок делает конкретную ветку недостижимой – и компилятор это запрещает:

Ставь паттерн подтипа перед покрывающим его паттерном супертипа. Для селектора `Object` метки `String` и `Number` можно располагать в любом порядке: эти типы не пересекаются. В примере ниже ненулевая строка попадает в первую ветку, а остальные ненулевые значения обслуживает `Object`, покрывающий тип селектора. Дополнительный `default` вместе с такой безусловной меткой вызовет ошибку компиляции.

```java
// Java 21. Тип селектора Object, значение не равно null.
String label = switch (obj) {
    case String s -> "string";
    case Object o -> "object";
};
```

```mermaid
graph TD
    A["Ненулевой селектор Object"] --> B["case String s"]
    B -->|"если не совпало"| C["case Object o"]
    style B fill:#4CAF50,color:#fff
    style C fill:#FF9800,color:#fff
```

Это правило также относится к `guarded patterns`: `case String s when s.isEmpty()` должен стоять **перед** `case String s`.

## Q15. (!) Как `sealed classes` работают с `pattern matching for switch`?

```java
// Java 21. Все объявления находятся в одном файле.
// После изменения перекомпилируют и иерархию, и метод area.
// В permits добавляют Square и объявляют record Square(double side) implements Shape {}.
sealed interface Shape permits Circle, Rectangle, Triangle {}
record Circle(double radius) implements Shape {}
record Rectangle(double width, double height) implements Shape {}
record Triangle(double base, double height) implements Shape {}

static double area(Shape shape) {
    return switch (shape) {
        case Circle c -> Math.PI * c.radius() * c.radius();
        case Rectangle r -> r.width() * r.height();
        case Triangle t -> 0.5 * t.base() * t.height();
    };
}
```

Исходный метод компилируется. После добавления `Square` исходный метод перестаёт быть исчерпывающим. `permits` перечисляет прямых наследников. У `non-sealed` наследника могут быть свои подтипы, которые покрывает паттерн на самом наследнике.

`Sealed classes` (`Java 17`, JEP 409) задают **закрытый** список наследников через `permits`. Это даёт компилятору знание, какие типы могут быть прямыми наследниками. В паре с `pattern matching for switch` (`Java 21`) он использует этот факт: если `case` покрывают все разрешённые подтипы, `default` не нужен, а `switch` исчерпывающий по типам:

```mermaid
classDiagram
    class Shape {
        <<sealed>>
    }
    class Circle {
        <<record>>
        +double radius
    }
    class Rectangle {
        <<record>>
        +double width
        +double height
    }
    class Triangle {
        <<record>>
        +double base
        +double height
    }
    Shape <|-- Circle
    Shape <|-- Rectangle
    Shape <|-- Triangle
```

**Преимущества связки `sealed` + `switch`:**
- При добавлении нового подтипа (`Pentagon`) -- при повторной компиляции ошибка в switch, которые больше не покрывают все разрешённые типы
- Заменяет паттерн `Visitor` для простых случаев
- Более безопасная альтернатива `default` ветке -- подробнее в [вопросах по ООП](java-oop-interview.md)

## Q16. Что такое `record patterns` (`Java 21`) и деконструкция записей?

```java
// Java 21. Вызовы: describe(new Point(0, 5)), describe("point").
record Point(int x, int y) {}

static String describe(Object obj) {
    return switch (obj) {
        case Point(int x, int y) when x == 0 && y == 0 -> "origin";
        case Point(int x, int y) when x == 0 -> "Y";
        case Point(int x, int y) when y == 0 -> "X";
        case Point(int x, int y) -> x + "," + y;
        default -> "other";
    };
}
```

Результаты: `Y` и `other`. Компоненты извлекаются через аксессоры записи. Сам record pattern не совпадает с `null`. Внутри деконструкции вложенный record pattern также не совпадает с `null`, а безусловный для типа компонента паттерн, например `var name`, может связать `null`.

`Record patterns` (финальные в `Java 21`, JEP 440) позволяют не просто проверить, что объект – это `record`, но и тут же **разобрать его на компоненты**. Запись `case Point(int x, int y)` за один шаг проверяет тип и привязывает поля к переменным `x` и `y` – без отдельных вызовов `point.x()` и `point.y()`:

```java
record Point(int x, int y) {}

String describe(Object obj) {
    return switch (obj) {
        case Point(int x, int y) when x == 0 && y == 0 -> "начало координат";
        case Point(int x, int y) when x == 0           -> "на оси Y";
        case Point(int x, int y) when y == 0           -> "на оси X";
        case Point(int x, int y)                        -> "точка (%d, %d)".formatted(x, y);
        default                                         -> "не точка";
    };
}
```

Деконструкция работает и **рекурсивно** – паттерн внутри паттерна разбирает вложенные записи на любую глубину:

```java
record Pair<T>(T first, T second) {}

String segment = switch (obj) {
    case Pair(Point(var x1, var y1), Point(var x2, var y2)) ->
        "отрезок от (%d,%d) до (%d,%d)".formatted(x1, y1, x2, y2);
    default -> "не пара точек";
};
```

## Q17. Что такое `unnamed patterns` (`Java 22`)?

```java
// Сравните компиляцию в Java 21 и Java 22 без preview.
// При успешной компиляции вызовы: sound(new Dog("Рекс", 3)), sound(new Cat(null)).
sealed interface Animal permits Dog, Cat, Fish {}
record Dog(String name, int age) implements Animal {}
record Cat(String name) implements Animal {}
record Fish(String species) implements Animal {}

static String sound(Animal animal) {
    return switch (animal) {
        case Dog(var name, _) -> name + " лает";
        case Cat(_) -> "мяу";
        case Fish _ -> "...";
    };
}
```

Без preview Java 21 отклоняет `_` в этой роли. Java 22 принимает код, а вызовы возвращают `Рекс лает` и `мяу`. Вложенный `_` не объявляет переменную и принимает в том числе `null` компонента. `Fish _` всё равно проверяет тип объекта целиком.

`Unnamed patterns` (JEP 456, `Java 22`) вводят символ `_` для компонентов, которые в ветке не используются. Вместо того чтобы придумывать имя переменной, которую всё равно не читаешь, ставишь `_` – и компилятор видит, что значение намеренно проигнорировано:

Это снижает визуальный шум и делает явным, какие компоненты используются. Подробнее о `record` и `var` -- в [Java Core](java-core-interview.md).

## Q18. Какие типы циклов поддерживает `Java`?

```java
// Сравните значения a, b и c после выполнения этих трёх циклов.
int a = 0, b = 0, c = 0;
int limit = 0;
for (int i = 0; i < limit; i++) { a++; }
while (b < limit) { b++; }
do { c++; } while (c < limit);
```

После этих циклов значения равны `0`, `0`, `1`. В базовом `for` сначала выполняется инициализация, затем проверка условия, тело и шаг обновления. Условие можно опустить. У `do-while` первая проверка идёт после тела.

`Java` поддерживает три базовых цикла – `for`, `while` и `do-while`, – различающихся тем, **когда** и **сколько раз** проверяется условие.

**`for`** – когда число итераций известно заранее (счётчик в заголовке):
```java
for (int i = 0; i < 10; i++) {
    process(i);
}
```

**`while`** -- условие проверяется **перед** итерацией:
```java
while (iterator.hasNext()) {
    process(iterator.next());
}
```

**`do-while`** -- тело выполняется **минимум один раз**, условие проверяется после:
```java
int attempt = 0;
do {
    result = tryConnect();
    attempt++;
} while (!result.isSuccess() && attempt < 3);
```

Начиная с `Java 5`, также доступен **enhanced for** (`for-each`) для коллекций и массивов. С `Java 8` многие циклы заменяются на [Stream API](java-stream-interview.md).

## Q19. Что такое расширенный цикл `for-each`?

```java
// Java 21. Что будет в names[0] после цикла?
// В отдельной версии вместо массива используйте List.of("Анна", "Борис").
String[] names = {"Анна", "Борис"};
for (String name : names) {
    name = name.toUpperCase(java.util.Locale.ROOT);
}
```

В массиве остаётся `Анна`. Для списка результат такой же: переприсваивается локальная переменная цикла. Для массива enhanced `for` использует индексы, для `Iterable` получает итератор. Гарантии при изменении коллекции задаёт её итератор: например, fail-fast у `ArrayList` работает по возможности, а `CopyOnWriteArrayList` обходит снимок.

Enhanced for (`for-each`) – синтаксический сахар для перебора всех элементов массива или любого объекта, реализующего `Iterable`. Он убирает ручное управление счётчиком и `Iterator`, делая цикл короче и безопаснее от off-by-one ошибок:

```java
for (String name : names) {
    System.out.println(name);
}
```

**Ограничения:**
- Нет доступа к индексу (для индекса -- классический `for` или `IntStream.range`)
- Цикл не выдаёт итератор для `remove()`. Если нужно удалять элементы, используйте предусмотренный коллекцией способ
- `continue` пропускает остаток тела. Для обратного обхода нужен другой источник или явное управление индексом

## Q20. (!) В чём разница между немаркированным и маркированным `break`?

```java
// Сравните checks в этом коде и после замены break outer на break.
// Метка outer стоит непосредственно перед внешним for.
int[][] matrix = {{1, 2, 3}, {25, 37, 49}, {55, 68, 93}};
int checks = 0;
outer:
for (int[] row : matrix) {
    for (int cell : row) {
        checks++;
        if (cell == 37) {
            break outer;
        }
    }
}
```

С меткой `checks == 5`, без метки `checks == 8`. Во втором варианте после совпадения пропускается остаток второй строки, но обход третьей продолжается. Цель маркированного `break` может быть любым охватывающим помеченным оператором, в том числе обычным блоком.

Немаркированный `break` выходит только из **самого внутреннего** цикла или `switch`, в котором стоит. Маркированный `break label` завершает охватывающий оператор, помеченный меткой `label:`:

Маркированный `break` полезен для поиска в многомерных структурах, но часто лучше заменить его отдельным методом с `return`.

## Q21. В чём разница между немаркированным и маркированным `continue`?

```java
// Сравните processed до и после замены continue outer на continue.
// Метка outer стоит непосредственно перед внешним for.
int[][] table = {{1, 15, 3}, {25, 15, 49}, {15, 68, 93}};
int processed = 0;
outer:
for (int[] row : table) {
    for (int cell : row) {
        processed++;
        if (cell == 15) {
            continue outer;
        }
    }
}
```

С меткой счётчик равен `5`, без неё `9`. `continue` с меткой допустим только для охватывающего цикла. У базового `for` переход включает шаг обновления, а у `do-while` ведёт к проверке условия.

Немаркированный `continue` прерывает текущую итерацию и переходит к **следующей** итерации самого внутреннего цикла. Маркированный `continue label` пропускает остаток внутренних циклов и переходит к следующей итерации **внешнего** цикла, помеченного меткой:

## Q22. В чём разница между `break` и `return` в контексте циклов?

```java
// Вход: search(new int[]{3, 7, 9}). Тело цикла не вложено в switch.
// Сравните вывод и результат с заменой break на return item.
static int search(int[] items) {
    int result = -1;
    for (int item : items) {
        if (item == 7) {
            result = item;
            break;
        }
    }
    System.out.print("done");
    return result;
}
```

Оба варианта возвращают `7`, но `done` печатается только в первом. Если переход пересекает `try` с `finally`, сначала выполняется `finally`. При его аварийном завершении исходный переход может быть заменён.

Оба прерывают цикл, но на разном уровне: `break` выходит **из цикла** и метод продолжает работу после него, а `return` выходит **из всего метода** – код после цикла не выполняется. Выбор зависит от того, нужна ли вам ещё какая-то работа после найденного результата.

| | `break` | `return` |
|---|---|---|
| Область действия | Текущий цикл / `switch` | Весь метод |
| Код после цикла | Выполняется | Не выполняется |
| Применение | Досрочное завершение итераций | Когда результат найден и метод может завершиться |

```java
// break – код после цикла выполнится
for (Item item : items) {
    if (item.isTarget()) {
        result = item;
        break;  // выход из цикла, продолжаем метод
    }
}
log.info("Search complete");  // выполнится

// return – метод завершается
for (Item item : items) {
    if (item.isTarget()) {
        return item;  // выход из метода
    }
}
log.info("Not found");  // выполнится, только если ничего не найдено
```

## Q23. Как обработать бесконечный цикл и когда он уместен?

```java
// Java 21. queue: BlockingQueue<Task>, stop: AtomicBoolean.
// Один потребитель. Другой поток может установить stop = true.
// Контракт: закончить начатую итерацию, остаток очереди не осушать.
// poll ждёт до секунды и возвращает null по таймауту.
// process(task) завершается за ограниченное время без исключения.
// Прерывание poll передаётся вызывающему коду через InterruptedException.
while (!stop.get()) {
    Task task = queue.poll(1, java.util.concurrent.TimeUnit.SECONDS);
    if (task != null) {
        process(task);
    }
}
```

`poll` ограничивает ожидание при пустой очереди. Если флаг уже установлен при проверке условия, потребитель завершает цикл и оставляет задачи в очереди. Проверка флага и извлечение задачи выполняются отдельно. Если сигнал поступил после проверки, уже начатая итерация вправе снять одну задачу и передать её в `process`. Если `poll` вернул `null`, вызова `process` не будет. После этого цикл снова проверит флаг.

Бесконечный цикл (`while (true)` или эквивалентный `for (;;)`) уместен там, где работа по своей природе не имеет фиксированного конца и продолжается до внешнего сигнала остановки:
- серверные циклы – приём запросов до shutdown;
- event loop / game loop;
- чтение из очереди сообщений.

Тот же контракт можно записать через `while (true)` и `break`. Проверка остановки стоит перед `poll`, а каждая снятая задача передаётся в `process`.

```java
while (true) {
    if (stop.get()) {
        break;
    }
    Task task = queue.poll(1, java.util.concurrent.TimeUnit.SECONDS);
    if (task != null) {
        process(task);
    }
}
```

Для остановки с обработкой всей очереди нужен отдельный протокол: прекратить приём задач и обработать оставшиеся. Для немедленной отмены отдельно задают судьбу уже снятой задачи. [Java 21, контракт BlockingQueue.poll](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/BlockingQueue.html#poll(long,java.util.concurrent.TimeUnit)).

Для работы с очередями сообщений в `Spring` часто используют `@KafkaListener` или `@RabbitListener`, которые скрывают цикл за абстракцией.

## Q24. (!) Опишите поток выполнения `try-catch-finally`.

```java
// Вызовы: run(false), run(true). Никакого другого кода с исключениями нет.
static void run(boolean fail) {
    try {
        System.out.print("T");
        if (fail) throw new IllegalArgumentException();
    } catch (IllegalArgumentException ex) {
        System.out.print("A");
    } catch (RuntimeException ex) {
        System.out.print("R");
    } finally {
        System.out.print("F");
    }
    System.out.print("Z");
}
```

```mermaid
flowchart LR
    A["run(false)"] --> C["Сравнить порядок печати"]
    B["run(true)"] --> C
```

Печатаются `TFZ` и `TAFZ`. Сначала выполняется первый подходящий `catch`. При несовпадении обработчиков исключение продолжит распространение после `finally`, если он завершится нормально. Если `finally` завершится через `throw` или `return`, его причина завершения заменит прежнюю.

```mermaid
graph TD
    A[Начало try] --> B{Исключение?}
    B -->|Нет| C[try завершается нормально]
    B -->|Да| D{Есть подходящий catch?}
    D -->|Да| E[Выполняется catch]
    D -->|Нет| F[Нет подходящего обработчика]
    C --> G[finally выполняется]
    E --> G
    F --> G
    G --> H[Продолжение или проброс исключения]
```

Логика проста: `try` – основной код, `catch` срабатывает только при подходящем исключении, `finally` обычно выполняется при выходе из конструкции.

1. Выполняется блок `try`.
2. Если исключения не было – все `catch` пропускаются.
3. Если исключение брошено – ищется **первый** `catch`, чей тип подходит (по иерархии исключений); остальные `catch` пропускаются.
4. Блок `finally` выполняется при обычном завершении, `return` и пробросе исключения, если управление дошло до него (исключения – см. Q25).

Подробнее об иерархии исключений -- в [вопросах по исключениям](java-exceptions-interview.md).

## Q25. В каких ситуациях блок `finally` может не выполниться?

```java
// Java 21. Отдельный учебный процесс JVM, завершение разрешено,
// shutdown hooks отсутствуют. Что успеет напечатать этот процесс?
try {
    System.out.println("try");
    System.exit(0);
} finally {
    System.out.println("finally");
}
```

В этом процессе печатается `try`. Разрешённый `System.exit` начинает остановку JVM, стек метода при этом не разворачивается. Если завершение отклонено и вызов бросил исключение, обычные правила `try/finally` продолжают действовать. `OutOfMemoryError` сам по себе подчиняется правилам исключений. Исторический `Thread.stop()` мог инициировать разворачивание стека через `ThreadDeath`, а в Java 21 этот метод бросает `UnsupportedOperationException`.

Тот же предел действует при падении или принудительном завершении процесса JVM. При зависании в try или catch выполнение может вообще не дойти до выхода из блока.

## Q26. Каков результат выполнения кода с `return` в `catch` и присваиванием в `finally`?

```java
static int assignment() {
    int number = 1;
    try {
        number = 3;
        throw new IllegalStateException("test");
    } catch (IllegalStateException ex) {
        return number;
    } finally {
        number = 4;
    }
}
```

Метод возвращает `3`. При входе в `finally` значение уже вычислено. Присваивание локальной переменной не заменяет вычисленный результат. Если бы `finally` выбросил исключение, вызов завершился бы этим исключением.

**Исключение из правила:** если в самом `finally` стоит собственный `return`, он **затирает** результат из `catch` (и заодно глушит проброс исключения) – это явный антипаттерн, `return` в `finally` лучше не писать.

**Для ссылочных типов** нюанс важнее: `return` фиксирует **ссылку**, а не глубокую копию объекта. Поэтому `finally` может изменить **состояние** возвращаемого объекта (через ту же ссылку), и вызывающий код увидит эти изменения.

## Q27. (!) Как работает `try-with-resources` и что такое `suppressed exceptions`?

```java
// Java 21. Каждый вызов создаёт новое исключение с обычным suppression.
static class Resource implements AutoCloseable {
    private final String name;
    Resource(String name) { this.name = name; }

    @Override
    public void close() {
        System.out.print(name);
        throw new IllegalStateException(name);
    }
}

static void run(boolean fail) {
    try (Resource a = new Resource("A"); Resource b = new Resource("B")) {
        if (fail) throw new IllegalArgumentException("body");
    } catch (RuntimeException ex) {
        System.out.println(" " + ex.getMessage());
        for (Throwable suppressed : ex.getSuppressed()) {
            System.out.println(suppressed.getMessage());
        }
    }
}
// Сравните вызовы run(true) и run(false).
```

В обоих вызовах закрытия печатают `BA`. Для `run(true)` основное исключение имеет сообщение `body`, подавленные идут в порядке `B`, `A`. Для `run(false)` основное имеет сообщение `B`, подавленное `A`. Из уже успешно инициализированных ресурсов закрываются только ненулевые. Если очередная инициализация бросила исключение, предыдущие ресурсы всё равно закрываются. Явные `catch` и `finally` внешней формы выполняются после закрытий.

`Try-with-resources` (`Java 7+`) – конструкция, которая сама закрывает ресурсы, объявленные в круглых скобках после `try`, как только блок завершается (нормально или с исключением). Работает для любого объекта, реализующего `AutoCloseable`, и избавляет от ручного `finally { x.close(); }`. Ресурсы закрываются в **обратном** порядке объявления – последний открытый закрывается первым, что важно при зависимостях (`stmt` зависит от `conn`):

Синтаксис объявления ресурса с `var` требует Java 10 или новее.

```java
try (var conn = dataSource.getConnection();
     var stmt = conn.prepareStatement(sql);
     var rs = stmt.executeQuery()) {
    while (rs.next()) {
        process(rs);
    }
}
// rs, stmt, conn закрываются автоматически в обратном порядке
```

Если тело `try` и `close()` бросают разные экземпляры исключений, основным остаётся исключение из тела. При включённом suppression ошибка закрытия добавляется к нему и доступна через `getSuppressed()`. Если suppression у основного исключения отключён, оно сохраняется без записи ошибки закрытия. Если тело и `close()` бросают один и тот же экземпляр, попытка добавить его к самому себе через `addSuppressed` бросает `IllegalArgumentException`. [JLS 21 §14.20.3.1](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.20.3.1) · [Java 21, Throwable.addSuppressed](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Throwable.html#addSuppressed(java.lang.Throwable)).

С `Java 9` можно использовать effectively-final переменные:

```java
Connection conn = dataSource.getConnection();
try (conn) {  // Java 9+ – не нужно объявлять в ()
    // используем conn
}
```

## Q28. Как обработать несколько исключений в одном `catch` (`Java 7+`)?

```java
// Java 7+. Импортированы java.io.IOException и java.sql.SQLException.
static void load(boolean fromFile) throws IOException, SQLException {
    if (fromFile) throw new IOException("file");
    throw new SQLException("db");
}
static void run() {
    // Сравните с заменой SQLException на Exception внутри catch.
    try {
        load(true);
    } catch (IOException | SQLException e) {
        System.out.println(e.getMessage());
    }
}
```

Первая версия печатает `file`. После замены компилятор отклоняет `IOException | Exception`: одна альтернатива является подтипом другой. Параметр multi-catch неявно `final`. Его тип вычисляется как наименьший общий надтип альтернатив (LUB, JLS §14.20).

Multi-catch (`Java 7+`) позволяет обработать несколько типов исключений одним блоком `catch`, перечислив их через `|`. Это убирает дублирование, когда для разных исключений нужна одна и та же реакция:

```java
try {
    parseAndSave(input);
} catch (IOException | SQLException | ParseException e) {
    log.error("Ошибка обработки: {}", e.getMessage(), e);
    throw new ApplicationException("Processing failed", e);
}
```

**Ограничения:**
- Перечисленные типы не должны быть в отношении наследования: `IOException | Exception` – ошибка компиляции, ведь `Exception` уже покрывает `IOException`, и одна из меток избыточна.
- Переменная `e` неявно `final` – её нельзя переприсвоить внутри блока.
- Статический тип `e` определяется как LUB перечисленных типов, поэтому в блоке доступны только методы этого супертипа.

## Q29. (!) Как избежать глубокой вложенности `if-else` (`guard clauses`)?

```java
// Требуется уменьшить вложенность и сохранить наблюдаемое поведение.
// null, невалидный или пустой заказ пропускается без исключения.
// Ниже метод целиком. После вложенных условий общей работы нет.
public void processOrder(Order order) {
    if (order != null) {
        if (order.isValid()) {
            if (order.hasItems()) {
                if (paymentService.charge(order)) {
                    shipOrder(order);
                }
            }
        }
    }
}
```

В этом `void`-методе проверки можно последовательно заменить на ранние `return`. Сохраняем порядок: наличие заказа, валидность, позиции, результат оплаты. `charge` вызывается один раз для валидного непустого заказа, а `shipOrder` только после успешной оплаты. Если бы после исходного `if` стояла общая работа, например аудит каждой попытки, её нужно было бы сохранить. Один вариант в таком случае: вынести условную обработку в отдельный метод и оставить аудит у вызывающего. [JLS 21 §14.17](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.17).

**Guard clauses** (защитные проверки) переворачивают логику: вместо того чтобы оборачивать счастливый путь во вложенные `if`, мы в начале метода отсеиваем все «плохие» случаи ранним `return` или `throw`. В итоге основной код остаётся на верхнем уровне вложенности и читается линейно, сверху вниз:

```java
public void processOrder(Order order) {
    if (order == null) return;
    if (!order.isValid()) return;
    if (!order.hasItems()) return;
    if (!paymentService.charge(order)) return;

    shipOrder(order);  // основная логика без вложенности
}
```

**Альтернативы для сложных ветвлений:**
- Паттерн [Strategy](../../design-patterns/design-patterns-interview.md) -- вынос каждой ветки в отдельный класс
- `Map<Key, Handler>` -- таблица стратегий
- `Optional` для цепочек проверок на `null`
- `switch expression` с pattern matching для проверки по типу

## Q30. Как заменить цепочку `if-else` паттерном `Strategy`?

```java
// Java 21. Сейчас тарифы выбираются по непустому String type.
// Новые тарифы поставляются отдельными модулями. Код выбора менять нельзя.
// Для неизвестного ключа нужно сохранить IllegalArgumentException.
static double fee(String type, double amount) {
    if ("standard".equals(type)) return amount * 0.10;
    if ("premium".equals(type)) return amount * 0.05;
    if ("vip".equals(type)) return 0;
    throw new IllegalArgumentException("Unknown: " + type);
}
```

Модуль делегирует вычисление своей реализации `DoubleUnaryOperator`, а точка выбора читает её из переданного реестра и обрабатывает неизвестный ключ. Чтобы новый тариф добавлялся без изменения точки выбора, наполнение реестра нужно передать модулям или конфигурации.

Если цепочка `if-else` (или `switch`) лишь выбирает поведение по типу/ключу, это сигнал применить паттерн [Strategy](../../design-patterns/design-patterns-interview.md): каждую ветку выносят в отдельную функцию, а выбор делают через `Map<ключ, стратегия>`. Главный выигрыш – Open-Closed Principle: добавить новый вариант можно, не трогая код выбора:

```java
// Плохо – if-else, нарушает Open-Closed Principle
double calculate(String type, double amount) {
    if ("standard".equals(type)) return amount * 0.1;
    else if ("premium".equals(type)) return amount * 0.05;
    else if ("vip".equals(type)) return 0;
    else throw new IllegalArgumentException("Unknown: " + type);
}

// Хорошо – Strategy через Map
// Пример фиксированного набора. При загрузке модулей передайте
// готовый реестр в код выбора.
Map<String, DoubleUnaryOperator> strategies = Map.of(
    "standard", amount -> amount * 0.1,
    "premium",  amount -> amount * 0.05,
    "vip",      amount -> 0.0
);

double calculate(String type, double amount) {
    var strategy = strategies.get(type);
    if (strategy == null) throw new IllegalArgumentException("Unknown: " + type);
    return strategy.applyAsDouble(amount);
}

// Для закрытого набора тарифов: enum + switch expression
enum CustomerType {
    STANDARD, PREMIUM, VIP;

    double calculateFee(double amount) {
        return switch (this) {
            case STANDARD -> amount * 0.1;
            case PREMIUM  -> amount * 0.05;
            case VIP      -> 0.0;
        };
    }
}
```

## Q31. Что такое `assert` и когда его применять?

```java
// Один и тот же обычный прикладной класс запускают с -ea и с -da.
public class CheckAge {
    public static void main(String[] args) {
        int age = -1;
        assert age >= 0 : "invalid age";
        System.out.println("continue");
    }
}
```

С `-ea` программа бросает `AssertionError` с сообщением `invalid age` до печати. С `-da` выражение условия не вычисляется и печатается `continue`. Для обычных прикладных классов без настройки assertions по умолчанию выключены. Их также можно настраивать для пакета или класса.

`assert` проверяет внутренний инвариант («здесь это условие обязано быть истинным») и при нарушении бросает `AssertionError`. Ключевая особенность: ассерты по умолчанию **отключены** в JVM и могут включаться флагом `java -ea`. Поэтому их нельзя использовать для логики, без которой программа работает неверно:

```java
assert age >= 0 : "Возраст не может быть отрицательным: " + age;
```

| Когда использовать | Когда **не** использовать |
|---|---|
| Внутренние инварианты | Валидация входных данных пользователя |
| Постусловия private-методов | Проверки в public API |
| Проверка «невозможных» состояний | Логика, влияющая на бизнес-процесс |

**Итог:** раз в продакшене ассерты обычно выключены, они **не заменяют** реальную валидацию входных данных. Для проверки аргументов public API применяйте то, что работает всегда: `Objects.requireNonNull()`, `Preconditions.checkArgument()` (Guava) или `Validate.notNull()` (Apache Commons).

## Q32. Как условия влияют на производительность (`tableswitch` vs `lookupswitch`)?

```java
// Java 21. Сравните вывод javap -c для двух методов,
// скомпилированных javac 21. Производительность программы не измерялась.
static int dense(int x) {
    return switch (x) {
        case 1 -> 10; case 2 -> 20; case 3 -> 30; case 4 -> 40;
        case 5 -> 50; case 6 -> 60; case 7 -> 70; default -> 0;
    };
}
static int sparse(int x) {
    return switch (x) {
        case 200 -> 1; case 404 -> 2; case 500 -> 3; default -> 0;
    };
}
```

Для этих двух методов `javac` 21 использует `tableswitch` в `dense` и `lookupswitch` в `sparse`. Первая инструкция хранит смещения для всего диапазона, вторая хранит отсортированные пары ключей и смещений. JVMS описывает формат и переходы. Выбор инструкции зависит от компилятора, а машинный код и время исполнения от JVM и профиля нагрузки.

Для целочисленного `switch` компилятор может выбрать `tableswitch` или `lookupswitch`. Плотность меток влияет на выбор, а итоговую скорость определяют также JIT и данные:

| Инструкция | Когда | Представление |
|---|---|---|
| `tableswitch` | Плотные значения (0, 1, 2, 3...) | Таблица смещений по диапазону |
| `lookupswitch` | Разреженные значения (1, 100, 500) | Пары ключей и смещений; алгоритм исполнения зависит от JVM |

```java
// плотные метки: возможен tableswitch
String dayName = switch (dayOfWeek) {
    case 1 -> "Пн";
    case 2 -> "Вт";
    case 3 -> "Ср";
    case 4 -> "Чт";
    case 5 -> "Пт";
    case 6 -> "Сб";
    case 7 -> "Вс";
    default -> "Неизвестный день";
};

// разреженные метки: возможен lookupswitch
String response = switch (errorCode) {
    case 200 -> "OK";
    case 404 -> "Not Found";
    case 500 -> "Error";
    default -> "Other";
};
```

Результат `javap` показывает байткод. `JIT`-компилятор может иначе организовать горячие пути. Выбор между `if` и `switch` должен определяться **читаемостью**, а не микрооптимизацией. `Switch expression` полезен, когда нужно получить значение и проверить покрытие вариантов.

## Q33. Как использовать условия в `Stream API` (`filter`, `takeWhile`, `dropWhile`)?

```java
// Java 21. List импортирован из java.util.
// Каждый вызов stream() создаёт отдельный последовательный упорядоченный поток.
List<Integer> numbers = List.of(2, 4, 6, 3, 8, 10);
var a = numbers.stream().filter(n -> n % 2 == 0).toList();
var b = numbers.stream().takeWhile(n -> n % 2 == 0).toList();
var c = numbers.stream().dropWhile(n -> n < 5).toList();
```

`a` даёт `[2, 4, 6, 8, 10]`, `b` даёт `[2, 4, 6]`, `c` даёт `[6, 3, 8, 10]`. На unordered stream с частичным совпадением `takeWhile` может взять любое подмножество совпавших элементов, а `dropWhile` может удалить любое их подмножество. `Stream.toList()` появился в Java 16.

В `Stream API` условие выражается через `Predicate`, и есть три похожих, но разных по семантике операции. для `filter` решение по элементу не зависит от позиции, а `takeWhile`/`dropWhile` (`Java 9`) ориентируются на **позицию**: они останавливаются на первом элементе, где условие меняется, и для упорядоченного стрима результат предсказуем. Подробнее о Stream API – в [отдельном разделе](java-stream-interview.md).

| Метод | Версия | Описание |
|---|---|---|
| `filter(Predicate)` | `Java 8` | Оставляет элементы, удовлетворяющие условию |
| `takeWhile(Predicate)` | `Java 9` | Берёт элементы, пока условие `true` |
| `dropWhile(Predicate)` | `Java 9` | Пропускает элементы, пока условие `true` |

**Комбинирование предикатов:**

```java
Predicate<String> notEmpty = s -> !s.isEmpty();
Predicate<String> notTooLong = s -> s.length() <= 100;

list.stream()
    .filter(notEmpty.and(notTooLong))
    .toList();
```

## Q34. Как условия и ветвление связаны с тестируемостью и цикломатической сложностью?

```java
// Считаем McCabe для одного метода: 1 на вход и 1 на каждое простое решение.
// Выберите входы для покрытия обеих ветвей каждого if.
static int score(boolean priority, int total) {
    int value = 0;
    if (total < 0) return value;
    if (total > 1000) value++;
    if (priority) value++;
    return value;
}
```

По заданному правилу сложность равна `4`. Для покрытия обеих ветвей каждого `if` достаточно трёх входов, например `score(false, -1)`, `score(false, 1000)` и `score(true, 1001)`. Метрика оценивает структуру графа. Она не равна минимальному числу тестов и не гарантирует, что все пути достижимы.

**Цикломатическая сложность** (McCabe) оценивает число линейно независимых путей через код. Ветвления повышают метрику, но точный подсчёт составных условий и `switch` зависит от анализатора. Поэтому она напрямую связана с тестируемостью: ветви помогают выбирать тестовые входы и проверять граничные условия:

```java
// Сложность = 4 (1 + три условия)
void process(Order order) {
    if (order == null) return;                    // +1
    if (order.getTotal() > 1000) applyDiscount(); // +1
    if (order.isPriority()) expedite();           // +1
}
```

| Сложность | Оценка | Тестируемость |
|---|---|---|
| 1-5 | Простой код | Легко тестировать |
| 6-10 | Умеренно сложный | Требует внимания |
| 11-20 | Сложный | Проверить структуру и тесты |
| 20+ | Очень сложный | Трудно поддерживать |

**Способы сделать ветвление понятнее:**
- Guard clauses снижают вложенность; число ветвлений само по себе не уменьшается
- Вынос веток в отдельные методы
- `Switch expression` с exhaustive проверкой
- Паттерн Strategy / Map-based dispatch
- `SonarQube` / `Checkstyle` могут автоматически отслеживать метрику

## Q35. Как эволюционировал `switch` от `Java 1` до `Java 21+`?

```java
// Сравните минимальные версии для фрагментов A–D без preview.
// Каждый фрагмент находится в отдельном методе с указанным аргументом.
// A, String s
switch (s) { case "ok": break; default: break; }
// B, int n
return switch (n) { case 1 -> 10; default -> 0; };
// C, Object o
return switch (o) { case String s when s.isEmpty() -> 1; default -> 0; };
// D, Object o
return switch (o) { case String _ -> 1; default -> 0; };
```

```mermaid
flowchart TB
    A["A: switch по String"] --> E["Минимальная версия без preview"]
    B["B: switch как значение"] --> E
    C["C: паттерн с when"] --> E
    D["D: паттерн с _"] --> E
```

Минимальные финальные версии A–D: 7, 14, 21 и 22. `switch` expressions были preview в 12 и 13, pattern matching для `switch` был preview в 17–20, unnamed variables and patterns были preview в 21. Версии рассматриваются с тем синтаксисом, который показан в условии.

Кратко: `switch` прошёл путь от примитивной проверки `int` к полноценному pattern matching. Сначала расширялся набор допустимых типов (`enum` в 5, `String` в 7), затем `Java 14` сделала его выражением (стрелки, `yield`, exhaustiveness), а `Java 16-22` добавили сопоставление по типам, `sealed`-классы, guards, деконструкцию записей и `_`.

```mermaid
timeline
    title Эволюция switch в Java
    Java 1.0 (1996) : switch по int/byte/short/char
    Java 5 (2004) : + enum и распаковка поддерживаемых обёрток
    Java 7 (2011) : + String
    Java 14 (2020) : switch expression (JEP 361) – стрелочный синтаксис, yield, exhaustive
    Java 16 (2021) : pattern matching for instanceof (JEP 394)
    Java 17 (2021) : sealed classes (JEP 409)
    Java 21 (2023) : pattern matching for switch (JEP 441) – type patterns, guarded patterns, null handling
    Java 22 (2024) : unnamed patterns (JEP 456) – underscore wildcard
```

| Версия | Что добавлено | JEP |
|---|---|---|
| `Java 1` | `switch` по `int`, `byte`, `short`, `char` | -- |
| `Java 5` | + `enum` и распаковка поддерживаемых обёрток | -- |
| `Java 7` | + `String` | -- |
| `Java 14` | `switch expression`: `->`, `yield`, exhaustive | JEP 361 |
| `Java 16` | `instanceof` pattern matching | JEP 394 |
| `Java 17` | `sealed classes` | JEP 409 |
| `Java 21` | Pattern matching for switch: type patterns, `when`, `null` | JEP 441 |
| `Java 21` | Record patterns (деконструкция) | JEP 440 |
| `Java 22` | Unnamed patterns (`_`) | JEP 456 |

Каждая следующая версия сделала `switch` мощнее и безопаснее. Современный `Java 21+` `switch` с pattern matching приближается по выразительности к `when` в `Kotlin` и `match` в `Scala`/`Rust`.

## Q36. Что такое short-circuit evaluation и как использовать его для оптимизации?

```java
// Вызовы run(false), run(true). Каждый начинает с flags = false.
// probe печатает "probe" и возвращает true.
static void run(boolean eager) {
    boolean flags = false;
    boolean result = eager ? (flags & probe()) : (flags && probe());
    System.out.println(result);
}

static boolean probe() {
    System.out.println("probe");
    return true;
}
```

`run(false)` печатает только `false`, `run(true)` печатает `probe` и затем `false`. С булевыми `&` и `|` правая часть вычисляется после нормального вычисления левой. Если левая часть бросила исключение, вычисление до правой не дойдёт.

**Short-circuit evaluation** (ленивое вычисление) – поведение операторов `&&` и `||`, при котором правый операнд **не вычисляется вообще**, если результат уже известен по левому. Это не оптимизация компилятора, а гарантия языка, и именно она позволяет безопасно писать `obj != null && obj.method()`: при `obj == null` правая часть просто не запустится.

**Правила:**
- `A && B` – если `A == false`, то `B` не вычисляется (результат уже `false`)
- `A || B` – если `A == true`, то `B` не вычисляется (результат уже `true`)
- `&` и `|` (без short-circuit) – вычисляют правый операнд после нормального вычисления левого

```java
// Short-circuit: database.query() не вызывается если isEnabled == false
if (isEnabled && database.query(id) != null) {
    process();
}

// Short-circuit: expensive вызов не выполняется если null check не прошёл
if (user != null && user.isActive() && user.getRole() == Role.ADMIN) {
    grantAccess();
}

// НЕПРАВИЛЬНО – & вычисляет оба операнда, что может вызвать NPE
if (user != null & user.isActive()) { /* NPE если user == null */ }
```

**Практические применения:**

| Применение | Пример |
|---|---|
| Null guard + метод | `obj != null && obj.isValid()` |
| Дорогой вызов на второй позиции | `isSimpleCheck() || heavyValidation()` |
| Условное построение сообщения | `if (log.isDebugEnabled()) log.debug(buildMessage());` |

**Отличие от non-short-circuit (`&`, `|`):**
```java
// & используется только при работе с битами или когда нужны оба side effects
int flags = FLAG_A & FLAG_B;  // побитовое AND

// В условиях – только && (с исключениями в тестах для проверки обоих вызовов)
boolean result = methodA() & methodB();  // methodB вызывается, если methodA завершился нормально
```

> Компилятор и JIT не переставляют операнды в `&&`/`||` – порядок гарантирован спецификацией JLS §15.23-15.24.

## Q37. Каков правильный порядок проверок в условиях для максимальной производительности?

```text
// Модель: обе проверки чистые, независимые и всегда завершаются.
// Стоимость каждой фиксирована. Порядок можно менять.
// A: cost = 1 мс, P(false) = 1%.
// B: cost = 4 мс, P(false) = 90%.
// Какой порядок A && B или B && A даёт меньшее среднее время на запрос?
```

При A первым среднее время равно `1 + 0,99 × 4 = 4,96 мс`. При B первым оно равно `4 + 0,10 × 1 = 4,10 мс`. Вторая проверка выгоднее первой по доле остановленных запросов на единицу затрат. Для двух проверок с фиксированной стоимостью сравнивают отношение вероятности короткого замыкания к стоимости. Зависимости, порядок ошибок и побочные эффекты ограничивают перестановки.

Поскольку short-circuit гарантирует обрыв вычисления на первом «решающем» операнде, порядок проверок влияет и на скорость, и на безопасность. Сначала сохраняют зависимости и наблюдаемое поведение. Затем сравнивают стоимость проверок и вероятность раннего выхода.

**Принципы упорядочивания для `&&`:**

1. **Учитывайте стоимость и вероятность false** – чтобы как можно скорее завершить с `false`
2. **Null checks – первыми** – защита от NPE
3. **Дорогие вызовы стоит пропускать там, где их результат уже не нужен** – минимизация вызовов

```java
// Два варианта одного условия. isAdmin(id) читает неизменные данные
// без побочных эффектов и исключений. Для null метод не вызывается.
boolean allowedBefore = id != null && isAdmin(id) && isEnabled;
boolean allowedAfter  = id != null && isEnabled && isAdmin(id);
```

Оба условия дают один результат. При заданном `id` и выключенном флаге второй вариант пропускает проверку `isAdmin(id)`.

**Принципы для `||`:**

1. **Учитывайте стоимость и вероятность true** – ранний выход через `true`
2. **Редкие дорогие пути – в конце**

```java
// Если cachedResult чаще всего != null – ставим его первым
if (cachedResult != null || computeExpensiveResult() != null) { ... }
```

**Мнемоника:**

| Оператор | Что ставить первым | Цель |
|---|---|---|
| `&&` | Самое likely-false / дешёвое | Ранний выход через false |
| `\|\|` | Самое likely-true / дешёвое | Ранний выход через true |

```java
// Иллюстрация проверок аутентификации:
if (authentication != null
        && authentication.isAuthenticated()
        && hasRequiredAuthority(authentication, resource)) {
    // null check → дешёвый флаг → дорогая проверка полномочий
}
```


## Q38. Каковы антипаттерны использования тернарного оператора?

```java
// int a, b, c. При одинаковых максимумах допустимое поведение фиксировано
// исходным выражением. Проверьте, например, вход a = 3, b = 3, c = 1.
String label = a > b ? a > c ? "a max" : "c max"
                     : b > c ? "b max" : "c max";
```

На указанном входе результат `b max`. Рефакторинг должен сохранить строгие `>` и порядок выбора при равенстве. Замена на `>=` может изменить выбираемую метку.

Тернарный оператор хорош для коротких выражений, но превращается в антипаттерн, когда им пытаются заменить полноценный `if` или прятать в него логику. Главное правило: тернарный должен **возвращать значение**, а не выполнять действия, и читаться с первого взгляда. Четыре частых злоупотребления:

**Антипаттерн 1: Вложенные тернарные операторы**

```java
// Нечитаемо – вложенный тернарный
String label = a > b ? a > c ? "a max" : "c max" : b > c ? "b max" : "c max";

// Лучше – обычный if-else по a/b/c, читается с первого взгляда
String label;
if (a > b && a > c) {
    label = "a max";
} else if (b >= a && b > c) {
    label = "b max";
} else {
    label = "c max";
}
```

**Антипаттерн 2: Тернарный с side effects**

```java
// Плохо – side effects в тернарном создают сюрпризы
String result = isActive ? saveUser(user) : deleteUser(user);

// Хорошо – side effects в явных ветках
String result;
if (isActive) {
    result = saveUser(user);
} else {
    result = deleteUser(user);
}
```

**Антипаттерн 3: Тернарный возвращает boolean**

```java
// Бессмысленно – condition уже boolean
boolean isValid = (x > 0) ? true : false;

// Правильно
boolean isValid = x > 0;
```

**Антипаттерн 4: Слишком длинный тернарный**

```java
// Трудно читать – слишком много логики
String msg = user.getAge() >= 18 && user.hasAccepted() && !user.isBanned()
    ? "Welcome, " + user.getName() + "!"
    : "Access denied: " + user.getBlockReason().orElse("unknown");

// Лучше вынести в метод
String msg = buildWelcomeMessage(user);
```

**Когда тернарный уместен:**

```java
// Короткое присвоение с простым условием – хорошо
int max = a > b ? a : b;
String display = name != null ? name : "Anonymous";
List<String> list = input != null ? input : Collections.emptyList();
```

> Правило: тернарный уместен, если всё выражение помещается в одну строку и не требует объяснения. Если нужен комментарий – лучше `if-else`.

## Q39. `if-else` vs `switch` vs `Map dispatch` — производительность и читаемость?

```text
// Java 21. Команды приходят как непустые строки без null.
// При запуске модули регистрируют обработчики по ключу, состав зависит
// от конфигурации. После запуска набор фиксирован. Дубликаты запрещены.
// Для неизвестного ключа нужен handleUnknown.
// Исходный код точки диспетчеризации должен оставаться прежним.
// Отдельно сравните случай с фиксированным enum и проверкой покрытия при сборке.
```

Для зарегистрированных команд подходит реестр `Map<String, Handler>` с явным обработчиком отсутствующего ключа. Для закрытого enum подходит `switch` expression без `default`. Из одного выбора конструкции нельзя вывести, какой вариант быстрее при конкретной нагрузке.

Все три помогают выбрать действие, но подходят разным условиям: `if-else` – разным предикатам, `switch` – значениям и типам, `Map dispatch` – набору зарегистрированных обработчиков. Производительность зависит от конкретных ключей, компилятора и нагрузки.

**`if-else chain`** – гибкая цепочка предикатов; число проверок зависит от данных:

```java
// Подходит: сложные предикаты, диапазоны, несравнимые типы
if (status.equals("PENDING") && retryCount < 3) handlePending();
else if (status.equals("FAILED")) handleFailed();
else handleUnknown();
```

**`switch expression` (Java 14+)** возвращает значение и требует исчерпываемости; его реализация зависит от типа селектора:

```java
// Подходит: конкретные значения enum/String/примитивов
String message = switch (status) {
    case PENDING  -> "Ожидает обработки";
    case ACTIVE   -> "Активен";
    case EXPIRED  -> "Истёк";
    case CANCELED -> "Отменён";
};
```

**`Map dispatch`** позволяет регистрировать обработчики; стоимость поиска зависит от карты и ключей:

```java
// Статическая иллюстрация чтения реестра. Map.of создаёт неизменяемую карту.
Map<String, Runnable> handlers = Map.of(
    "start",  this::handleStart,
    "stop",   this::handleStop,
    "status", this::handleStatus
);

handlers.getOrDefault(command, this::handleUnknown).run();
```

**Сравнение:**

| Критерий | `if-else` | `switch` | `Map dispatch` |
|---|---|---|---|
| Производительность | Зависит от числа и порядка проверок | Зависит от меток и JIT | Зависит от карты, ключей и JIT |
| Exhaustiveness | Не проверяется автоматически | Обязательна для expression и enhanced statement | Не проверяется автоматически |
| Расширяемость | Плохая | Плохая | Хорошая |
| Читаемость | Средняя | Высокая | Высокая |
| Сложные условия | Да | `when` с Java 21 | Обычно нет |
| Тип ключа | Любые булевы условия | Поддерживаемый тип селектора | Ключ карты |

**Когда что выбирать:**
- `if-else` – разные типы условий, диапазоны, сложная логика
- `switch expression` – enum или конечный набор строк/значений, нужна exhaustiveness
- `Map dispatch` – Strategy Pattern, регистрация обработчиков, Command Pattern

## Q40. Как правильно делать null-checks: `Objects.requireNonNull`, `Optional`, fail-fast?

```java
// Java 21. Objects импортирован из java.util.
// repo обязан быть задан при создании сервиса.
// name может отсутствовать. defaultName() логирует вызов, возвращает "Anonymous".
Objects.requireNonNull(repo, "repo");
String a = Objects.requireNonNullElse(name, defaultName());
String b = Objects.requireNonNullElseGet(name, () -> defaultName());
// Сравните отдельные прогоны с repo = null, name = "Анна"
// и с валидным repo, name = "Анна".
```

При `repo = null` выполнение обрывается в `requireNonNull` до вычисления `a` и `b`. С валидным `repo` и именем `Анна` оба результата равны `Анна`. `defaultName()` вызывается только в строке с `requireNonNullElse`: аргумент метода вычисляется до вызова. `ElseGet` вызывает поставщика только при отсутствующем основном значении.

Null-проверки – частый источник ошибок и шаблонного кода. У `Java` есть готовые инструменты, и выбор зависит от того, **где** возникает null: на входе в метод, на выходе или в контракте API. Главный принцип – fail-fast: падать с понятным сообщением как можно ближе к источнику некорректного значения, а не ловить случайный NPE глубоко в стеке.

**`Objects.requireNonNull` – fail-fast на входе:**

```java
// Лучше, чем ручной if-null
public UserService(UserRepository repo) {
    this.repo = Objects.requireNonNull(repo, "UserRepository must not be null");
}

// Java 9+: requireNonNullElse и requireNonNullElseGet
String directName = Objects.requireNonNullElse(user.getName(), "Anonymous");
String lazyName = Objects.requireNonNullElseGet(user.getName(), () -> defaultName());
```

**`Optional` обычно используют для возможно отсутствующего результата:**

```java
// Хорошо: Optional как возвращаемый тип
public Optional<User> findById(Long id) {
    return Optional.ofNullable(repository.findById(id));
}

// Использование
findById(42L)
    .filter(User::isActive)
    .map(User::getName)
    .orElse("Anonymous");

// Параметр Optional допустим, если это осознанный контракт API; часто проще другой тип параметра
public void process(Optional<User> user) { ... }
```

**Null checks в Collections:**

```java
// Java 9+: подставить пустой список при отсутствии исходного
List<String> safe = Objects.requireNonNullElseGet(list, ArrayList::new);

// Collections.emptyList() вместо null
public List<Order> getOrders() {
    return orders != null ? orders : Collections.emptyList();
}
```

**Аннотации `@NonNull` / `@Nullable`:**

```java
// Используйте аннотации для документирования контракта (Jakarta, Lombok, JetBrains)
public void process(@NonNull String input) { ... }
public @Nullable String findName(Long id) { ... }
```

**Когда использовать что:**

| Инструмент | Когда |
|---|---|
| `Objects.requireNonNull` | Валидация параметров в конструкторах и методах |
| `Optional` | Возвращаемый тип когда значение может отсутствовать |
| `@NonNull` / `@Nullable` | Документирование контракта для статического анализа |
| Null Object Pattern | Когда нужно устранить null вообще через дефолтный объект |

> Правило fail-fast: лучше бросить `NullPointerException` с понятным сообщением при получении некорректного аргумента, чем получить NPE в глубине стека позже.

## Q41. Как использовать условия в `Stream API` с `map` и `flatMap`?

```java
// Java 21. List и Optional импортированы из java.util.
// Два отдельных последовательных потока с порядком списка.
List<Optional<String>> entries = List.of(
    Optional.of("anna"), Optional.empty(), Optional.of("boris")
);
var a = entries.stream().map(e -> e.orElse("?")).toList();
var b = entries.stream().flatMap(Optional::stream).toList();
```

`a` равно `[anna, ?, boris]`, `b` равно `[anna, boris]`. У `map` каждый вход даёт одно значение. При `flatMap(Optional::stream)` пустой `Optional` даёт ноль элементов. Для этого сочетания нужны Java 9 для `Optional.stream()` и Java 16 для `Stream.toList()`.

`filter` отбрасывает элементы, но условие нужно и для другого – **по-разному преобразовать** элемент (`map`), **развернуть или отсеять** вложенные значения (`flatMap`) или **разложить** стрим на группы. Главное правило: простое условие можно встроить прямо в лямбду, сложное – вынести в отдельный метод, чтобы стрим оставался декларативным.

**Условное преобразование через `map`:**

```java
// Условие внутри map – допустимо для простых случаев
List<String> labels = users.stream()
    .map(u -> u.isAdmin() ? "[ADMIN] " + u.getName() : u.getName())
    .toList();

// Лучше для сложной логики – вынести в метод
List<String> formattedLabels = users.stream()
    .map(this::formatUserLabel)
    .toList();

private String formatUserLabel(User user) {
    return switch (user.getRole()) {
        case ADMIN   -> "[ADMIN] " + user.getName();
        case MANAGER -> "[MGR] " + user.getName();
        default      -> user.getName();
    };
}
```

**`flatMap` с условием – раскрытие Optional:**

```java
// Java 9+: Optional::stream позволяет фильтровать пустые Optional
List<String> emails = userIds.stream()
    .map(userService::findById)     // Stream<Optional<User>>
    .flatMap(Optional::stream)      // Stream<User> – убирает пустые
    .map(User::getEmail)
    .toList();
```

**Условная коллекция через `mapMulti` (Java 16+):**

```java
// mapMulti – замена flatMap для условной генерации
List<String> result = items.stream()
    .<String>mapMulti((item, consumer) -> {
        if (item.isActive()) consumer.accept(item.getName());
        if (item.hasAlias()) consumer.accept(item.getAlias());
    })
    .toList();
```

**Разделение стрима на части (`partitioningBy`, `groupingBy`):**

```java
// Разделить на два списка по условию
Map<Boolean, List<User>> partition = users.stream()
    .collect(Collectors.partitioningBy(User::isActive));

List<User> active   = partition.get(true);
List<User> inactive = partition.get(false);

// Группировка по значению enum
Map<Role, List<User>> byRole = users.stream()
    .collect(Collectors.groupingBy(User::getRole));
```

> Главное правило: стримы должны быть **декларативными**. Если логика внутри `map` / `flatMap` сложная – выносите в отдельный метод или используйте `switch expression`.

## Q42. Как использовать `sealed classes` с `guards` в реальном коде?

```java
// Java 21. event не равен null. Иерархия целиком объявлена здесь.
sealed interface Event permits Paid, Failed {}
record Paid(String id) implements Event {}
record Failed(String id, boolean retriable) implements Event {}

static String handle(Event event) {
    return switch (event) {
        case Failed f when f.retriable() -> "retry";
        case Paid p -> "ok";
    };
}
// Нужно вернуть "stop" для new Failed("42", false),
// сохранив поведение остальных веток и проверку полноты компилятором.
```

Код в условии пока не компилируется. После guarded `case Failed f when f.retriable()` добавляют `case Failed f -> "stop"`. При `false` guard поиск доходит до второй ветки. Если поставить её первой, guarded ветка будет доминироваться. Для этого решения требуется Java 21 без preview.

Связка `sealed` + `pattern matching for switch` + `when`-guards даёт безопасный exhaustive-dispatch: компилятор гарантирует, что обработаны все варианты, а при повторной компиляции новые непокрытые подтипы требуют новых веток. Это Java-эквивалент алгебраических типов данных и идеально ложится на доменные события, `Result`/`Either` и конечные автоматы.

**Реальный пример: обработка платёжных событий:**

```java
sealed interface PaymentEvent permits
    PaymentCreated, PaymentCompleted, PaymentFailed, PaymentRefunded {}

record PaymentCreated(String id, BigDecimal amount, String currency) implements PaymentEvent {
    PaymentCreated {
        java.util.Objects.requireNonNull(amount, "amount");
    }
}
record PaymentCompleted(String id, String transactionRef) implements PaymentEvent {}
record PaymentFailed(String id, String reason, boolean retriable) implements PaymentEvent {}
record PaymentRefunded(String id, BigDecimal refundAmount) implements PaymentEvent {}

// BigDecimal импортирован из java.math
String handleEvent(PaymentEvent event) {
    return switch (event) {
        case PaymentCreated e when e.amount().compareTo(BigDecimal.ZERO) <= 0
                              -> throw new IllegalArgumentException("Amount must be positive");
        case PaymentCreated e -> "Создан платёж " + e.id() + " на " + e.amount() + " " + e.currency();

        case PaymentCompleted e -> "Платёж " + e.id() + " завершён, ref: " + e.transactionRef();

        case PaymentFailed e when e.retriable()
                              -> "Платёж " + e.id() + " не прошёл, будет retry: " + e.reason();
        case PaymentFailed e  -> "Платёж " + e.id() + " отклонён: " + e.reason();

        case PaymentRefunded e -> "Возврат по платежу " + e.id() + " на " + e.refundAmount();
        // default не нужен – компилятор знает все подтипы sealed interface
    };
}
```

**Преимущества подхода:**

| Характеристика | Традиционный if-else | sealed + pattern matching |
|---|---|---|
| Exhaustiveness | Нет гарантий | Проверяется компилятором |
| Добавление непокрытого типа | Может остаться незамеченным | Ошибка при повторной компиляции |
| Деконструкция полей | Ручная проверка/приведение | Через record patterns, если они применены |
| Гибкость условий | Да | Да (через `when`) |

**Типичные кейсы применения:**

```java
// Domain events (DDD)
// Result/Either types
// AST-узлы в компиляторах и парсерах
// Конечные автоматы (FSM)
sealed interface State permits Idle, Running, Paused, Stopped {}
record Idle() implements State {}
record Running() implements State {}
record Paused() implements State {}
record Stopped() implements State {}
```

> `Sealed classes` с `pattern matching` – это Java-ответ на `algebraic data types` из функциональных языков. Начиная с Java 21, этот паттерн производственно стабилен и рекомендован для доменного моделирования.

## See also

- [Java Core](java-core-interview.md) — базовые концепции языка
- [ООП в Java](java-oop-interview.md) — наследование, полиморфизм, sealed classes
- [Система типов Java](java-types-interview.md) — примитивы, обёртки, автобоксинг
- [Исключения в Java](java-exceptions-interview.md) — try-catch, checked/unchecked
- [Stream API](java-stream-interview.md) — функциональные условия, предикаты
- [Java 8+](java-8-interview.md) — лямбды, Optional, функциональные интерфейсы
- [Паттерны проектирования](../../design-patterns/design-patterns-interview.md) — Strategy, State вместо ветвлений

- [Java 8](java-8-interview.md)
- [Java Annotations](java-annotations-interview.md)
- [Java Collections](java-collections-interview.md)
- [Java Concurrency](java-concurrency-interview.md)
- [Java Core](java-core-interview.md)
