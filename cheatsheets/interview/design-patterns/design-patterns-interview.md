---
title: "Вопросы на собеседовании: Паттерны проектирования"
description: "Полный разбор паттернов проектирования (GoF): Creational, Structural, Behavioral — с Java-примерами, диаграммами и практическими рекомендациями."
tags:
  - interview
  - design-patterns
  - design-patterns-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Design Patterns"
  - "Design Patterns interview"
  - "Design Patterns собеседование"
prerequisites: []
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: Паттерны проектирования

Полный разбор паттернов проектирования (`GoF`): `Creational`, `Structural`, `Behavioral` – с Java-примерами, диаграммами и практическими рекомендациями.

**Design Patterns** (паттерны проектирования) – фундаментальная тема на собеседованиях по Java. Интервьюер ожидает не только знание названий, но и умение объяснить когда и зачем применять паттерн, привести пример из JDK или `Spring`, а также честно назвать ситуации, когда паттерн применять **не** стоит (overengineering). Тема тесно связана с [ООП](../programming-languages/java/java-oop-interview.md) и [Spring Framework](../frameworks/spring/spring-framework-interview.md), где паттерны используются повсеместно.

Java-примеры рассчитаны на Java SE 21, если в условии не указана другая версия. Для примеров Spring использованы Spring Framework 7.1 и Spring Data JPA 4.2.

## Полезные ссылки

### Официальная документация

- [GoF, Design Patterns](https://cs.gonzaga.edu/faculty/crandall/misc/GoF.pdf#page=30)
- [Каталог Refactoring Guru](https://refactoring.guru/design-patterns) содержит 22 паттерна. Полный каталог GoF также включает Interpreter.
- [Java Design Patterns – Baeldung](https://www.baeldung.com/design-patterns-series) – серия статей с Java-примерами
- [Design Patterns in the Spring Framework – Baeldung](https://www.baeldung.com/spring-framework-design-patterns) – паттерны в Spring
- [Martin Fowler – Patterns of Enterprise Application Architecture](https://martinfowler.com/eaaCatalog/) – каталог enterprise-паттернов
- [Introduction to Creational Design Patterns](https://www.baeldung.com/creational-design-patterns) – Creational паттерны: Singleton, Factory, Builder, Prototype
- [The Observer Pattern in Java](https://www.baeldung.com/java-observer-pattern) – Observer паттерн с Java-примерами
- [The Factory Design Pattern in Java](https://www.baeldung.com/java-factory-pattern) – Factory Method паттерн
- [Implement the Builder Pattern in Java](https://www.baeldung.com/java-builder-pattern) – Builder паттерн

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы паттернов**
- [Q1. (!) Что такое `Design Patterns` и зачем они нужны?](#q1--что-такое-design-patterns-и-зачем-они-нужны)
- [Q2. (!) Какие категории `GoF`-паттернов существуют?](#q2--какие-категории-gof-паттернов-существуют)
- [Q3. (!) Что такое антипаттерны? Приведите примеры](#q3--что-такое-антипаттерны-приведите-примеры)
- [Q4. Каковы преимущества и риски использования `Design Patterns`?](#q4-каковы-преимущества-и-риски-использования-design-patterns)
- [Q5. Как связаны принципы `SOLID` и `Design Patterns`?](#q5-как-связаны-принципы-solid-и-design-patterns)

**Creational Patterns (Порождающие)**
- [Q6. (!) Что такое `Singleton` и как его правильно реализовать в Java?](#q6--что-такое-singleton-и-как-его-правильно-реализовать-в-java)
- [Q7. (!) Почему `enum` — рекомендуемый способ создания `Singleton`?](#q7--почему-enum--рекомендуемый-способ-создания-singleton)
- [Q8. Какие проблемы возникают с `Singleton` в многопоточной среде?](#q8-какие-проблемы-возникают-с-singleton-в-многопоточной-среде)
- [Q9. В чём недостатки паттерна `Singleton`?](#q9-в-чём-недостатки-паттерна-singleton)
- [Q10. (!) Что такое `Factory Method` и чем он отличается от `Simple Factory`?](#q10--что-такое-factory-method-и-чем-он-отличается-от-simple-factory)
- [Q11. (!) Что такое `Abstract Factory`? Когда применять вместо `Factory Method`?](#q11--что-такое-abstract-factory-когда-применять-вместо-factory-method)
- [Q12. (!) Что такое `Builder` Pattern?](#q12--что-такое-builder-pattern)
- [Q13. Что такое `Prototype` Pattern?](#q13-что-такое-prototype-pattern)

**Structural Patterns (Структурные)**
- [Q14. (!) Обзор структурных паттернов](#q14--обзор-структурных-паттернов)
- [Q15. (!) Что такое `Adapter` и когда его применять?](#q15--что-такое-adapter-и-когда-его-применять)
- [Q16. Что такое `Bridge` Pattern?](#q16-что-такое-bridge-pattern)
- [Q17. В чём разница между `Bridge` и `Adapter`?](#q17-в-чём-разница-между-bridge-и-adapter)
- [Q18. (!) Что такое `Decorator` Pattern?](#q18--что-такое-decorator-pattern)
- [Q19. В чём разница между `Decorator` и наследованием?](#q19-в-чём-разница-между-decorator-и-наследованием)
- [Q20. (!) Что такое `Proxy` Pattern?](#q20--что-такое-proxy-pattern)
- [Q21. Что такое `Facade` Pattern?](#q21-что-такое-facade-pattern)
- [Q22. Что такое `Composite` Pattern?](#q22-что-такое-composite-pattern)
- [Q23. Что такое `Flyweight` Pattern?](#q23-что-такое-flyweight-pattern)

**Behavioral Patterns (Поведенческие)**
- [Q24. (!) Обзор поведенческих паттернов](#q24--обзор-поведенческих-паттернов)
- [Q25. (!) Что такое `Strategy` Pattern?](#q25--что-такое-strategy-pattern)
- [Q26. Что такое `State` Pattern и чем он отличается от `Strategy`?](#q26-что-такое-state-pattern-и-чем-он-отличается-от-strategy)
- [Q27. (!) Что такое `Observer` Pattern?](#q27--что-такое-observer-pattern)
- [Q28. Что такое `Chain of Responsibility`?](#q28-что-такое-chain-of-responsibility)
- [Q29. Что такое `Command` Pattern?](#q29-что-такое-command-pattern)
- [Q30. (!) Что такое `Template Method` Pattern?](#q30--что-такое-template-method-pattern)
- [Q31. Что такое `Visitor` Pattern?](#q31-что-такое-visitor-pattern)
- [Q32. Что такое `Iterator` Pattern?](#q32-что-такое-iterator-pattern)
- [Q33. Что такое `Mediator` Pattern?](#q33-что-такое-mediator-pattern)
- [Q34. Что такое `Memento` Pattern?](#q34-что-такое-memento-pattern)

**Паттерны в JDK и Spring**
- [Q35. (!) Какие `Design Patterns` используются в JDK?](#q35--какие-design-patterns-используются-в-jdk)
- [Q36. (!) Какие `Design Patterns` используются в `Spring Framework`?](#q36--какие-design-patterns-используются-в-spring-framework)
- [Q37. (!) Разница между `Dependency Injection` и `Service Locator`?](#q37--разница-между-dependency-injection-и-service-locator)
- [Q38. Чем отличается `Singleton`-паттерн от Spring singleton scope?](#q38-чем-отличается-singleton-паттерн-от-spring-singleton-scope)

**Практические вопросы**
- [Q39. Как выбрать правильный паттерн для задачи?](#q39-как-выбрать-правильный-паттерн-для-задачи)
- [Q40. Как паттерны связаны друг с другом?](#q40-как-паттерны-связаны-друг-с-другом)
- [Q41. (!) Как паттерны изменились с появлением `Java 8+`?](#q41--как-паттерны-изменились-с-появлением-java-8)
- [Q42. Что такое `Null Object` Pattern?](#q42-что-такое-null-object-pattern)
- [Q43. Какие паттерны используются вместе чаще всего?](#q43-какие-паттерны-используются-вместе-чаще-всего)
- [Q44. `Interpreter` Pattern — когда и зачем?](#q44-interpreter-pattern--когда-и-зачем)
- [Q45. Назовите паттерны, которые вы использовали в реальных проектах](#q45-назовите-паттерны-которые-вы-использовали-в-реальных-проектах)
- [Q46. Что такое `Object Pool` Pattern?](#q46-что-такое-object-pool-pattern)
- [Q47. (!) Когда НЕ нужно применять паттерны проектирования?](#q47--когда-не-нужно-применять-паттерны-проектирования)
- [Q48. Что такое паттерн `Specification`?](#q48-что-такое-паттерн-specification)

---

## Q1. (!) Что такое `Design Patterns` и зачем они нужны?

```text
Команды решают похожую задачу интеграции со сторонним API. Конкретные классы, язык и библиотека различаются. На ревью нужно кратко объяснить общий способ организации ролей и понять, какие детали придётся адаптировать.
```

`Design Patterns` (паттерны проектирования) – это проверенные, повторно используемые решения для типичных задач проектирования ПО. Термин популяризирован «Бандой четырёх» (`GoF` – Gamma, Helm, Johnson, Vlissides) в книге *Design Patterns: Elements of Reusable Object-Oriented Software* (1994).

**Ключевые свойства паттернов:**
- Это **не готовый код**, а шаблон решения, который нужно адаптировать под контекст
- Описывают **взаимодействие классов и объектов**, а не конкретную реализацию
- Предоставляют **общий словарь** для общения между разработчиками (вместо «у нас класс, который оборачивает другой» – сказать «это `Decorator`»)

**Три категории GoF:**

| Категория | Назначение | Примеры |
|-----------|-----------|---------|
| `Creational` | Создание объектов | `Singleton`, `Factory Method`, `Builder` |
| `Structural` | Композиция классов/объектов | `Adapter`, `Decorator`, `Proxy` |
| `Behavioral` | Взаимодействие объектов | `Strategy`, `Observer`, `Command` |

> **На собеседовании:** интервьюер ожидает, что вы не просто перечислите паттерны, а объясните, какую проблему каждый решает и приведёте пример из реального кода (JDK, `Spring`).

## Q2. (!) Какие категории `GoF`-паттернов существуют?

```text
За основу возьмите каталог Gamma, Helm, Johnson и Vlissides в книге Design Patterns 1994 года. Считайте позиции самой книги, включая Interpreter, и группируйте их по назначению.
```

Всего 23 паттерна в трёх категориях:

| Категория | Паттерны |
|-----------|----------|
| Creational (5) | Singleton, Factory Method, Abstract Factory, Builder, Prototype |
| Structural (7) | Adapter, Bridge, Composite, Decorator, Facade, Flyweight, Proxy |
| Behavioral (11) | Chain of Responsibility, Command, Interpreter, Iterator, Mediator, Memento, Observer, State, Strategy, Template Method, Visitor |

**Порождающие (Creational)** – абстрагируют процесс создания объектов, делают систему независимой от способа создания, композиции и представления объектов.

**Структурные (Structural)** – описывают, как классы и объекты компонуются в более крупные структуры, при этом сохраняя гибкость и эффективность.

**Поведенческие (Behavioral)** – определяют алгоритмы и распределение обязанностей между объектами, описывают паттерны взаимодействия.

## Q3. (!) Что такое антипаттерны? Приведите примеры

```text
В одном релизе изменение цены, миграция формата писем и замена формата хранения затрагивают один и тот же CheckoutService. Этот класс рассчитывает скидки, сохраняет данные и сам формирует письма. При выделении проблемы ориентируйтесь на причины изменения класса.
```

**Антипаттерн** – это решение, которое поначалу кажется разумным и потому повторяется снова и снова, но в долгосрочной перспективе делает код хуже: сложнее в поддержке, отладке и развитии. Это «ловушка» – естественный путь, который заводит не туда. Знание антипаттернов не менее важно, чем знание паттернов: именно оно помогает распознать проблему до того, как она укоренится в кодовой базе.

| Антипаттерн | Описание | Как исправить |
|-------------|----------|---------------|
| **God Object** | Один класс делает всё | Разбить на классы с единственной ответственностью (SRP) |
| **Spaghetti Code** | Запутанная, неструктурированная логика | Рефакторинг с применением паттернов |
| **Golden Hammer** | Применение одного паттерна везде | Выбирать паттерн под задачу |
| **Lava Flow** | Мёртвый код, который боятся удалить | Тесты + безопасное удаление |
| **Copy-Paste Programming** | Дублирование кода | Extract Method, Template Method |
| **Magic Numbers/Strings** | Литералы без имён в коде | Константы и `enum` |
| **Premature Optimization** | Оптимизация до профилирования | «Make it work, make it right, make it fast» |

Подробнее о рефакторинге и устранении code smells – в [паттернах рефакторинга](../code-quality/refactoring-patterns-interview.md).

## Q4. Каковы преимущества и риски использования `Design Patterns`?

```text
Два стабильных правила цены укладываются в пару строк и тестируются независимо от хранилища. Команда предлагает ввести несколько классов ради общего словаря и гипотетического третьего правила. Новых требований пока нет. Сравните пользу и стоимость изменения.
```

**Преимущества:**
1. **Общий словарь** – команда говорит на одном языке («это `Strategy`», «тут нужен `Adapter`»)
2. **Проверенные решения** – не нужно изобретать велосипед
3. **Улучшение расширяемости** – Open/Closed Principle реализуется через паттерны
4. **Упрощение code review** – паттерн легко распознать и проверить

**Риски и ограничения:**
1. **Overengineering** – применение паттерна там, где достаточно простого `if`
2. **Рост числа классов** – выделение каждого короткого варианта в отдельный класс может усложнить навигацию
3. **Ложное ощущение архитектуры** – паттерны не заменяют продуманный дизайн
4. **Устаревание** – часть реализаций стала компактнее с появлением лямбд в [Java 8+](../programming-languages/java/java-8-interview.md)

> **На собеседовании:** покажите, что вы умеете **не** применять паттерн, когда он не нужен. Это ценится выше, чем знание всех 23 паттернов.

## Q5. Как связаны принципы `SOLID` и `Design Patterns`?

```text
Модуль расчёта зависит от контракта PriceRule. При добавлении правила для нового тарифа можно зарегистрировать ещё одну реализацию, оставив расчёт и старые правила без правок. Сопоставьте это свойство с принципом SOLID.
```

Паттерн может помочь выдержать принцип SOLID в конкретной точке изменения. В условии расчёт закрыт для изменения при добавлении варианта и открыт для расширения через контракт правила. Это OCP, если механизм регистрации уже позволяет подключить новую реализацию.

| Принцип | Примеры при подходящем контракте |
|---------|-------------------------------|
| **SRP** (Single Responsibility) | `Strategy`, `Command`, `Chain of Responsibility` |
| **OCP** (Open/Closed) | `Decorator`, `Strategy`, `Observer` |
| **LSP** (Liskov Substitution) | подменяемые продукты и подклассы соблюдают контракты базовых типов |
| **ISP** (Interface Segregation) | `Adapter`, `Facade` |
| **DIP** (Dependency Inversion) | `Abstract Factory`, `DI`, `Strategy` |

Подробнее о принципах ООП – в [вопросах по ООП](../programming-languages/java/java-oop-interview.md).

---

## Q6. (!) Что такое `Singleton` и как его правильно реализовать в Java?

```java
// Java 21. Один определяющий загрузчик. Другие обращения к полю отсутствуют.
final class Registry {
    private static Registry instance;
    int capacity;
    private Registry() { capacity = 32; }

    static Registry get() {
        if (instance == null) {
            synchronized (Registry.class) {
                if (instance == null) instance = new Registry();
            }
        }
        return instance;
    }
}
// Поток A создаёт экземпляр. Поток B может пройти внешнюю проверку без монитора.
```

`Singleton` контролирует создание экземпляра и даёт общую точку доступа. Для вариантов со статическим полем область такой гарантии ограничена одним определением класса, то есть его определяющим загрузчиком. В примере первое чтение в `get()` идёт вне монитора. Запись в `volatile` и последующее чтение этого поля образуют happens-before и публикуют состояние, записанное конструктором. Внутренняя проверка под общим монитором отвечает за отсутствие повторного создания.


**5 способов реализации в Java с разными условиями инициализации:**

**1. Eager initialization** – создание при инициализации класса, которая отделена от загрузки:

```java
public class Singleton {
    private static final Singleton INSTANCE = new Singleton();
    private Singleton() {}
    public static Singleton getInstance() {
        return INSTANCE;
    }
}
```

**2. Lazy initialization** (не потокобезопасный!):

```java
public class Singleton {
    private static Singleton instance;
    private Singleton() {}
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();  // Race condition!
        }
        return instance;
    }
}
```

**3. Double-Checked Locking** (DCL):

```java
public class Singleton {
    private static volatile Singleton instance; // публикует созданный экземпляр
    private Singleton() {}
    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
```

**4. Bill Pugh – Initialization-on-demand holder:**

```java
public class Singleton {
    private Singleton() {}

    private static class Holder {
        private static final Singleton INSTANCE = new Singleton();
    }

    public static Singleton getInstance() {
        return Holder.INSTANCE;
    }
}
```

**5. Enum (рекомендуемый способ – Joshua Bloch, Effective Java):**

```java
public enum Singleton {
    INSTANCE;

    public void doSomething() {
        // бизнес-логика
    }
}
```

> **На собеседовании:** объясните выбор под требования. Для одного экземпляра без параметров подходит `enum`, для отложенного доступа к отдельному полю подходит holder (см. Q7).

## Q7. (!) Почему `enum` — рекомендуемый способ создания `Singleton`?

```text
Java 21, один определяющий ClassLoader. Есть enum Registry { INSTANCE }. Сравните повторное чтение константы после штатной Java-сериализации, вызов её конструктора через Constructor.newInstance при наличии доступа и возможность extends AbstractRegistry.
```

У одноэлементного `enum` JVM создаёт константу при инициализации enum-класса. В пределах одного определения класса повторный доступ возвращает ту же константу.

| Свойство | Одноэлементный enum | Обычный Java-класс |
|----------|---------------------|---------------------|
| Инициализация | Гарантии инициализации класса | Eager и holder используют инициализацию класса, DCL использует `volatile` и монитор |
| Reflection | Даже при наличии доступа `Constructor.newInstance()` для enum бросает `IllegalArgumentException` | Результат зависит от доступа, границ модулей и реализации |
| Java-сериализация | Поток хранит имя константы, при чтении используется существующая константа | Для сериализуемого класса канонический экземпляр часто возвращает `readResolve()` |
| Клонирование | `Enum.clone()` является `final` и бросает `CloneNotSupportedException` | Зависит от реализации, обычному классу достаточно не предоставлять доступного пути клонирования |
| Наследование | Уже неявно наследует `Enum<Registry>`, интерфейсы реализовывать можно | Выбор суперкласса доступен при проектировании |

**Момент создания.** Обращение к `INSTANCE` инициирует класс при первом активном использовании, если он ещё не инициализирован. Инициализацию может запустить и другое активное использование класса. Holder отделяет инициализацию внешнего класса от создания ресурса во вложенном классе. Для настройки первого создания параметрами нужен отдельный контракт, включая поведение при повторном вызове с другими параметрами.

Основания: [JLS §8.9](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.9), [Java SE 21 Constructor](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/reflect/Constructor.html#newInstance(java.lang.Object...)), [спецификация Java-сериализации §1.12](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/serial-arch.html#serialization-of-enum-constants).

## Q8. Какие проблемы возникают с `Singleton` в многопоточной среде?

```java
// Java 21. До запуска двух потоков instance == null; каждый вызывает get() один раз.
final class Registry {
    private static Registry instance;
    private Registry() {}
    static Registry get() {
        if (instance == null) instance = new Registry();
        return instance;
    }
}
// A и B уже прочитали null, оба ещё не выполнили new.
```

В показанной реализации два потока уже прошли проверку, поэтому оба создадут объект. Какие ссылки вернутся, зависит от порядка присваиваний и чтений. У реализации без синхронизации три риска:

1. **Race condition** – два потока одновременно проходят проверку `instance == null`, оба видят `null` и оба вызывают `new`. В итоге создаётся два экземпляра, и инвариант Singleton нарушен.
2. **Небезопасная публикация.** Между записью ссылки и чтением другого потока отсутствует happens-before. Поток может получить ссылку без гарантии видимости записей конструктора в обычные поля. У `final`-полей действуют отдельные правила JMM.
3. **Несогласованное состояние** – как следствие первых двух пунктов, разные потоки получают разные экземпляры, и любое состояние внутри Singleton (кэш, счётчик, конфиг) расходится.

**Как лечить:** DCL с `volatile`, Bill Pugh Holder или `enum` (см. Q6, Q7) – эти способы обеспечивают однократное создание и публикацию при штатной инициализации. Изменяемое состояние после создания требует собственной синхронизации. Подробнее о модели памяти и `volatile` – в [вопросах по Java Concurrency](../programming-languages/java/java-concurrency-interview.md).

## Q9. В чём недостатки паттерна `Singleton`?

```text
Сервис сам вызывает Config.getInstance() внутри расчёта. Singleton хранит изменяемый конфиг. Два unit-теста в одном процессе должны параллельно проверить разные конфиги. Конструктор сервиса их принять не может. Сравните с явной зависимостью.
```

Коротко: `Singleton` решает реальную задачу (один экземпляр), но платит за это связанностью и тестируемостью – зависимость через конструктор позволяет управлять экземпляром отдельно от потребителя.

1. **Глобальное состояние** – `Singleton` по сути замаскированная глобальная переменная. Любой код в системе может его читать и менять, что делает поведение труднопредсказуемым.
2. **Затрудняет тестирование** – зависимость нельзя подменить моком без специальных усилий: классы жёстко прибиты к конкретной реализации через `getInstance()`. Тесты начинают влиять друг на друга через общее состояние.
3. **Нарушает SRP** – класс отвечает и за свою бизнес-логику, и за контроль собственного жизненного цикла (количество экземпляров). Это две разные ответственности.
4. **Скрытые зависимости** – вызов `Singleton.getInstance()` спрятан внутри метода, поэтому зависимость не видна из сигнатуры класса. Читатель и тесты узнают о ней только заглянув в реализацию.
5. **Проблемы с classloader'ами** – в среде с несколькими `ClassLoader` (например, application server) каждый загрузчик, который сам определил класс, получает собственные статические поля, и «единственность» нарушается.

> **Вместо `Singleton`** в современной Java используйте DI-контейнер ([Spring IoC](../frameworks/spring/spring-framework-interview.md)) с singleton scope либо обычную передачу общего экземпляра через конструктор. Общий изменяемый объект по-прежнему требует контроля доступа и изоляции тестов.

## Q10. (!) Что такое `Factory Method` и чем он отличается от `Simple Factory`?

```text
Обе схемы поддерживают Email и SMS. Нужно добавить Push, сохранив общий сценарий отправки.
Схема 1. Метод send вызывает create(). Подкласс определяет, какой продукт создать. Конфигурация позволяет регистрировать новые подклассы.
Схема 2. Фабрика выбирает продукт только через switch по каналу. Ветки Email и SMS создают соответствующие продукты, default отклоняет любой другой канал.
```

```mermaid
flowchart LR
    A["Схема 1. Общий send"] --> B["Подкласс выбирает продукт"]
    X["Схема 2. Общий send"] --> Y["switch по каналу"]
    Z["Новый канал Push"]
```

**`Factory Method`** – выносит создание объекта в отдельный метод, который переопределяют подклассы, чтобы решить, какой именно класс инстанциировать. Базовый класс описывает алгоритм работы с продуктом (в примере `notify()`), но не знает его конкретного типа – за тип отвечает подкласс фабрики. Так логика «что мы делаем с объектом» отделяется от «какой объект создаём», и добавление продукта позволяет оставить базовый алгоритм и прежние реализации без правок. Новую реализацию всё равно нужно подключить в точке сборки.

```mermaid
classDiagram
    class Creator {
        <<abstract>>
        +factoryMethod(): Product
        +someOperation()
    }
    class ConcreteCreatorA {
        +factoryMethod(): Product
    }
    class ConcreteCreatorB {
        +factoryMethod(): Product
    }
    class Product {
        <<interface>>
    }
    class ConcreteProductA
    class ConcreteProductB

    Creator <|-- ConcreteCreatorA
    Creator <|-- ConcreteCreatorB
    Product <|.. ConcreteProductA
    Product <|.. ConcreteProductB
    ConcreteCreatorA ..> ConcreteProductA : creates
    ConcreteCreatorB ..> ConcreteProductB : creates
```

```java
// Продукт
interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsNotification implements Notification {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

// Factory Method
abstract class NotificationFactory {
    abstract Notification createNotification();

    public void notify(String message) {
        Notification notification = createNotification();
        notification.send(message);
    }
}

class EmailNotificationFactory extends NotificationFactory {
    Notification createNotification() {
        return new EmailNotification();
    }
}

class SmsNotificationFactory extends NotificationFactory {
    Notification createNotification() {
        return new SmsNotification();
    }
}
```

В схеме 1 роль `send` выполняет `notify`, а роль `create` выполняет `createNotification`. Для Push добавляют продукт и подкласс фабрики, затем регистрируют подкласс. В схеме 2 без новой ветки канал попадёт в `default`.

**Отличие от Simple Factory:**

| | `Simple Factory` | `Factory Method` |
|---|---|---|
| Тип | Не GoF-паттерн, просто идиома | GoF-паттерн |
| Расширение | Через `if/switch` в одном классе | Через новый подкласс фабрики |
| OCP | Закрытый `switch` нужно расширять для нового ключа | Базовый сценарий остаётся прежним |

`Calendar.getInstance()` и `NumberFormat.getInstance()` представляют статические фабричные методы JDK. GoF Factory Method опирается на переопределяемую точку создания.

## Q11. (!) Что такое `Abstract Factory`? Когда применять вместо `Factory Method`?

```text
Экрану нужны Button и Checkbox. У Material и iOS разные реализации каждого типа, и в пределах экрана стиль должен совпадать. Клиент получает один объект конфигурации при создании экрана. После этого стиль экрана фиксирован.
```

`Abstract Factory` создаёт **семейства связанных объектов** без привязки к их конкретным классам. Согласованность в примере обеспечивает реализация фабрики, которую клиент использует для всего экрана. Сигнатура `Checkbox createCheckbox()` сама по себе не запрещает вернуть `IosCheckbox` из `MaterialUIFactory`. Этот контракт проверяют тестами либо выражают типами, если нужна проверка компилятором.

```java
// Семейства продуктов
interface Button { void render(); }
interface Checkbox { void render(); }

// Конкретные продукты – Material Design
class MaterialButton implements Button {
    public void render() { System.out.println("Material Button"); }
}
class MaterialCheckbox implements Checkbox {
    public void render() { System.out.println("Material Checkbox"); }
}

// Конкретные продукты – iOS
class IosButton implements Button {
    public void render() { System.out.println("iOS Button"); }
}
class IosCheckbox implements Checkbox {
    public void render() { System.out.println("iOS Checkbox"); }
}

// Абстрактная фабрика
interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

class MaterialUIFactory implements UIFactory {
    public Button createButton() { return new MaterialButton(); }
    public Checkbox createCheckbox() { return new MaterialCheckbox(); }
}

class IosUIFactory implements UIFactory {
    public Button createButton() { return new IosButton(); }
    public Checkbox createCheckbox() { return new IosCheckbox(); }
}
```

**Когда `Abstract Factory` вместо `Factory Method`:**
- Создаётся **семейство** взаимосвязанных объектов (кнопка + чекбокс + текстовое поле одного стиля), а не один объект.
- Объекты внутри семейства должны быть **совместимы** друг с другом, и систему нужно защитить от их случайного смешивания.
- Factory Method определяет переопределяемую точку создания внутри сценария. Abstract Factory предоставляет клиенту объект, создающий согласованное семейство. Конкретная фабрика может реализовать свои операции через фабричные методы.

## Q12. (!) Что такое `Builder` Pattern?

```text
Java 21. У запроса обязателен URL, метод по умолчанию GET, заголовки добавляются независимо. Метод build() должен отдавать готовый запрос. После первого build() клиент добавляет заголовок через тот же объект сборки. Первый запрос должен остаться прежним.
```

`Builder` собирает сложный объект пошагово, через цепочку именованных вызовов. Решает проблему **telescoping-конструкторов**: когда у объекта много опциональных полей, без Builder приходится либо плодить десяток перегрузок конструктора, либо вызывать `new HttpRequest(url, "POST", headers, body, 5000)` – где по позиции аргументов невозможно понять, что есть что, и легко перепутать порядок. Builder даёт читаемый код (`.method("POST").timeout(5000)`), позволяет задавать значения по умолчанию и собирать **иммутабельный** объект (поля `final`, приватный конструктор, защитные копии изменяемых данных). После второго `header(...)` у первого запроса остаётся снимок прежних заголовков.

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

final class HttpRequest {
    private final String url;
    private final String method;
    private final Map<String, String> headers;
    private final String body;
    private final int timeout;

    private HttpRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = Map.copyOf(builder.headers);
        this.body = builder.body;
        this.timeout = builder.timeout;
    }

    public static class Builder {
        private final String url;       // обязательный
        private String method = "GET";  // значение по умолчанию
        private final Map<String, String> headers = new HashMap<>();
        private String body;
        private int timeout = 30_000;

        public Builder(String url) {
            this.url = Objects.requireNonNull(url);
        }

        public Builder method(String method) {
            this.method = method;
            return this;
        }

        public Builder header(String key, String value) {
            this.headers.put(key, value);
            return this;
        }

        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public Builder timeout(int timeout) {
            this.timeout = timeout;
            return this;
        }

        public HttpRequest build() {
            if (timeout <= 0) throw new IllegalArgumentException("timeout must be positive");
            return new HttpRequest(this);
        }
    }
}

// Использование
HttpRequest request = new HttpRequest.Builder("https://api.example.com")
    .method("POST")
    .header("Content-Type", "application/json")
    .body("{\"name\": \"test\"}")
    .timeout(5000)
    .build();
```

**В JDK:** `Stream.Builder`, `Locale.Builder`. `StringBuilder` представляет изменяемый накопитель с операцией получения строки.
**В библиотеках:** Lombok `@Builder`, Immutables, AutoValue.

## Q13. Что такое `Prototype` Pattern?

```text
Java 21. У GameUnit есть int health и изменяемый ArrayList<String> abilities. Сравните прямой результат super.clone() и вариант, который затем присваивает копии new ArrayList<>(abilities). После копирования меняется только список копии. Элементы списка неизменяемы.
```

`Prototype` (прототип) создаёт новые объекты, **копируя** уже готовый объект-образец, вместо построения с нуля через `new`. Полезен в двух случаях: когда инициализация дорогая (чтение из БД, тяжёлые вычисления) – дешевле склонировать готовый экземпляр; и когда клиенту нужно создать копию, не зная её конкретного класса – он просто зовёт `clone()` на прототипе.

```java
import java.util.ArrayList;
import java.util.List;

final class GameUnit implements Cloneable {
    private String type;
    private int health;
    private List<String> abilities;

    public GameUnit(String type, int health, List<String> abilities) {
        this.type = type;
        this.health = health;
        this.abilities = new ArrayList<>(abilities);
    }

    @Override
    public GameUnit clone() {
        try {
            GameUnit copy = (GameUnit) super.clone();
            copy.abilities = new ArrayList<>(this.abilities); // отдельный список с общими строками
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
```

> **Внимание:** `Object.clone()` делает **shallow copy**. После `super.clone()` оба объекта разделяют исходный список. Новый `ArrayList` отделяет контейнер, а неизменяемые строки можно разделять. При изменяемых элементах потребовалась бы отдельная политика копирования элементов. Альтернативой `clone()` служат копирующий конструктор или метод `copy()`. Подробнее – в [вопросах по Java Core](../programming-languages/java/java-core-interview.md).

---

## Q14. (!) Обзор структурных паттернов

```text
В каталоге GoF сопоставьте с категорией задачи из разных систем: совместить существующие интерфейсы, запрашивать размер файла и целой папки через одну операцию, разделить повторяющееся состояние и дать удобный вход к подсистеме. Ориентируйтесь на назначение каждого решения.
```

Структурные паттерны описывают, как собирать объекты и классы в более крупные структуры:

| Паттерн | Задача |
|---------|--------|
| Adapter | Согласовать существующие интерфейсы |
| Bridge | Разделить независимо изменяемые стороны |
| Composite | Работать с группой и листом через один контракт |
| Decorator | Добавить поведение отдельному экземпляру |
| Facade | Дать удобный вход в подсистему |
| Flyweight | Разделить общее состояние между объектами |
| Proxy | Управлять обращениями к целевому объекту |

**Мнемоника для запоминания:** «ABCDFFP» – Adapter, Bridge, Composite, Decorator, Facade, Flyweight, Proxy.

## Q15. (!) Что такое `Adapter` и когда его применять?

```java
// Java 21. Сторонний парсер и клиентский контракт уже выпущены.
final class LegacyXmlParser {
    String parseXml(String xml) { return "parsed: " + xml; }
}
interface DataParser {
    String parse(String data);
}
// Клиент передаёт XML через DataParser.parse. Менять оба API нельзя.
```

```mermaid
flowchart LR
    C["Клиент: parse(xml)"] --> X["Граница интеграции"]
    X --> P["Legacy: parseXml(xml)"]
```

`Adapter` (адаптер) преобразует интерфейс существующего класса в интерфейс, который ожидает клиент. Прямая аналогия – переходник для розетки: вилку менять нельзя, розетку тоже, а адаптер между ними делает их совместимыми. Так и в коде: есть готовый класс с «неудобным» API (legacy или сторонняя библиотека), который трогать нельзя, и клиент, ожидающий другой интерфейс – адаптер встаёт между ними и переводит вызовы.

```mermaid
classDiagram
    class Target {
        <<interface>>
        +request()
    }
    class Adaptee {
        +specificRequest()
    }
    class Adapter {
        -adaptee: Adaptee
        +request()
    }
    Target <|.. Adapter
    Adapter --> Adaptee
```

```java
// Старый интерфейс (нельзя менять)
class LegacyXmlParser {
    public String parseXml(String xml) {
        return "parsed: " + xml;
    }
}

// Новый интерфейс, который ожидает клиент
interface DataParser {
    String parse(String data);
}

// Adapter
class XmlParserAdapter implements DataParser {
    private final LegacyXmlParser legacyParser;

    public XmlParserAdapter(LegacyXmlParser legacyParser) {
        this.legacyParser = legacyParser;
    }

    @Override
    public String parse(String data) {
        return legacyParser.parseXml(data);
    }
}
```

**Class adapter vs object adapter** – частый follow-up по GoF, в книге описаны оба варианта:

- **Object adapter (композиция)** – адаптер хранит ссылку на adaptee и делегирует ему вызовы. Именно этот вариант в примере выше, и именно он основной в Java: работает с любым подклассом adaptee, adaptee может быть даже `final`, и один адаптер при желании оборачивает разные реализации.
- **Class adapter (наследование)** – адаптер одновременно реализует целевой интерфейс и **наследует** adaptee, переводя вызовы через переопределение/вызов унаследованных методов. В GoF он построен на множественном наследовании (C++); в Java возможен только в форме `class Adapter extends Adaptee implements Target`, то есть адаптируемый тип должен быть классом (не `final`), и адаптировать можно ровно один класс. Плюс – можно точечно переопределять поведение adaptee без делегирования; минус – жёсткая связка с конкретным классом и его иерархией.

На собеседовании достаточно сказать: «в Java по умолчанию object adapter – композиция гибче наследования», и пояснить, что class adapter ограничен одиночным наследованием.

**В JDK:** `Arrays.asList()` – возвращает представление массива фиксированного размера, изменения элементов видны через список и массив, `InputStreamReader` – адаптирует `InputStream` к `Reader`.

**Когда применять:** интеграция с legacy-кодом, сторонними библиотеками, несовместимыми API.

## Q16. Что такое `Bridge` Pattern?

```text
Есть три уровня срочности уведомлений и четыре транспорта. Любой уровень работает с любым транспортом. Срочность определяет оформление, транспорт определяет доставку. Новые варианты обеих осей должны добавляться независимо.
```

`Bridge` (мост) разделяет абстракцию и её реализацию на две независимые иерархии, чтобы они могли развиваться отдельно. Применяется, когда у задачи есть **два ортогональных измерения** изменчивости – в примере ниже это «тип уведомления» (срочное / обычное) и «способ доставки» (email / SMS). Эти измерения не зависят друг от друга, и Bridge связывает их через композицию, а не наследование.

```java
// Реализация (Implementation)
interface MessageSender {
    void send(String message);
}

class EmailSender implements MessageSender {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsSender implements MessageSender {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

// Абстракция
abstract class Notification {
    protected final MessageSender sender;

    public Notification(MessageSender sender) {
        this.sender = sender;
    }

    abstract void notify(String message);
}

class UrgentNotification extends Notification {
    public UrgentNotification(MessageSender sender) { super(sender); }

    void notify(String message) {
        sender.send("[URGENT] " + message);
    }
}

class RegularNotification extends Notification {
    public RegularNotification(MessageSender sender) { super(sender); }

    void notify(String message) {
        sender.send(message);
    }
}
```

**Почему это выгодно.** Если связывать измерения наследованием, число классов растёт как их произведение: 2 типа × 2 способа = 4 класса (`UrgentEmail`, `UrgentSms`, `RegularEmail`, `RegularSms`), а 3 типа × 4 способа дали бы уже 12. С `Bridge` каждое измерение живёт в своей иерархии, поэтому рост **аддитивный** (2 + 2 = 4 реализации, 3 + 4 = 7, без учёта двух базовых типов), а не мультипликативный. Добавить новый способ доставки – это один новый класс `MessageSender`, который сразу работает со всеми типами уведомлений.

## Q17. В чём разница между `Bridge` и `Adapter`?

```text
Схема 1. Сторонний XML-парсер предоставляет parseXml, клиент вызывает parse. Оба контракта уже выпущены и менять их нельзя.
Схема 2. При проектировании уведомлений нужно независимо развивать тип сообщения и канал доставки. Сравните цели двух решений.
```

| Критерий | `Adapter` | `Bridge` |
|----------|-----------|----------|
| **Когда проектируется** | Часто появляется при интеграции несовместимых интерфейсов | Выделяет независимые оси, в том числе при рефакторинге |
| **Цель** | Совместимость | Гибкость и расширяемость |
| **Иерархии** | Два согласуемых контракта | Две независимо развиваемые стороны |
| **Пример** | Интеграция со старым API | Срочность уведомления и транспорт из Q16 |

## Q18. (!) Что такое `Decorator` Pattern?

```text
Один DataSource принимает строку. Снаружи стоит обёртка B, внутри неё обёртка A, затем хранилище. Каждая преобразует строку до делегирования записи и отменяет только своё преобразование после делегирования чтения. Оба преобразования обратимы и зависят от порядка.
```

```mermaid
sequenceDiagram
    participant C as Клиент
    participant B as Обёртка B
    participant A as Обёртка A
    participant S as Хранилище
    C->>B: writeData(data)
    B->>A: writeData(...)
    A->>S: writeData(...)
    C->>B: readData()
    B->>A: readData()
    A->>S: readData()
```

`Decorator` добавляет поведение экземпляру через обёртку с совместимым контрактом. В условии запись обрабатывает строку в порядке B, затем A. При чтении из хранилища обратные операции идут в порядке A, затем B. Порядок важен, поэтому при сборке нужно проверить и общий интерфейс, и сочетание эффектов.

Ниже `TagLayer` моделирует два обратимых этапа на строках. Теги служат только для наблюдения за порядком вызовов. В реальном потоке такими этапами могут быть сжатие и шифрование, реализованные профильными библиотеками.

```java
interface DataSource {
    void writeData(String data);
    String readData();
}

final class MemoryDataSource implements DataSource {
    private String data;
    public void writeData(String data) { this.data = data; }
    public String readData() { return data; }
}

final class TagLayer implements DataSource {
    private final DataSource wrapped;
    private final String prefix;

    TagLayer(DataSource wrapped, String tag) {
        this.wrapped = wrapped;
        this.prefix = tag + "(";
    }

    public void writeData(String data) {
        wrapped.writeData(prefix + data + ")");
    }

    public String readData() {
        String value = wrapped.readData();
        if (value == null || !value.startsWith(prefix) || !value.endsWith(")")) {
            throw new IllegalStateException("unexpected layer");
        }
        return value.substring(prefix.length(), value.length() - 1);
    }
}

// Внутри метода, после создания классов:
var storage = new MemoryDataSource();
DataSource source = new TagLayer(new TagLayer(storage, "A"), "B");
source.writeData("abc");
// storage.readData() возвращает A(B(abc)), source.readData() возвращает abc.
```

**В JDK:** `BufferedInputStream` и `DataInputStream` оборачивают `InputStream`, а `GZIPOutputStream` оборачивает `OutputStream`.

## Q19. В чём разница между `Decorator` и наследованием?

```text
Есть N независимых возможностей. Любой их поднабор должен собираться при запуске из конфигурации. Все возможности работают через один публичный контракт. В ветке с наследованием каждой комбинации соответствует отдельный конечный подкласс.
```

| Критерий | Наследование | `Decorator` |
|----------|-------------|-------------|
| Когда расширяется | Связь подкласса с базовым классом фиксирована | Состав обёрток выбирается при сборке объекта |
| Комбинируемость | Каждая комбинация – отдельный подкласс | Допустимые композиции через общий контракт, порядок может менять результат |
| Принцип OCP | Можно расширять базовый класс через подклассы | Можно добавлять обёртки без правки компонента |
| Количество классов | До `2^N` конечных классов в модели «класс на комбинацию» | До `N` отдельных обёрток в модели «обёртка на возможность» |
| Доступ к `protected`-полям | Да | Нет (только через интерфейс) |

**Правило:** если вы пишете `class EncryptedCompressedBufferedFileDataSource extends ...` – это знак, что нужен `Decorator`.

## Q20. (!) Что такое `Proxy` Pattern?

```text
Оба объекта реализуют UserService. При первом findById(7) обёртка передаёт вызов дорогому сервису. Для повторного вызова с тем же ключом она вправе вернуть запись из памяти. Между вызовами запись существует, срок хранения не истекает.
```

`Proxy` (заместитель) предоставляет представителя реального объекта с **тем же интерфейсом**, который контролирует доступ к нему. Клиент не замечает подмены – он вызывает методы прокси, а тот решает, когда и как обратиться к настоящему объекту (и обращаться ли вообще). Ключевое отличие от `Decorator`: декоратор **расширяет** поведение объекта, а прокси **управляет доступом** к нему – кэширует, проверяет права, откладывает создание, перенаправляет вызов по сети.

```java
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

record User(long id) {}

interface UserService {
    User findById(Long id);
}

class UserServiceImpl implements UserService {
    public User findById(Long id) {
        // Локальная имитация дорогого чтения с гарантированным результатом.
        return new User(id);
    }
}

// Кэширующий прокси
class CachingUserServiceProxy implements UserService {
    private final UserService delegate;
    private final Map<Long, User> cache = new ConcurrentHashMap<>();

    public CachingUserServiceProxy(UserService delegate) {
        this.delegate = delegate;
    }

    public User findById(Long id) {
        return cache.computeIfAbsent(id, delegate::findById);
    }
}
```

**Виды прокси:**
- **Virtual Proxy** – ленивая загрузка (`Hibernate` lazy loading)
- **Protection Proxy** – контроль прав доступа
- **Caching Proxy** – кэширование результатов
- **Remote Proxy** – доступ к удалённому объекту (RMI)
- **Logging Proxy** – логирование вызовов

При двух последовательных запросах из условия делегат вызывается один раз. `computeIfAbsent` не сохраняет `null`, а в примере отсутствуют вытеснение и инвалидирование.

**В Spring Framework 7.1:** при настройке соответствующей инфраструктуры в proxy mode внешние вызовы проходят через JDK dynamic proxy или прокси на основе подкласса CGLIB. Аннотация сама по себе прокси не создаёт. Вызов через `this` обходит прокси. Стратегия AspectJ, где она настроена, работает через weaving. Подробнее в [вопросах по Spring](../frameworks/spring/spring-framework-interview.md).

## Q21. Что такое `Facade` Pattern?

```text
Для воспроизведения клиент последовательно вызывает декодер, микшер, парсер субтитров и рендерер. Нужен один сценарий play(file), а диагностический код должен сохранить прямой доступ к подсистемам. Механизмы обработки уже существуют.
```

`Facade` (фасад) даёт **один простой интерфейс** к сложной подсистеме из множества классов. В примере ниже клиент вызывает один метод `play()`, а фасад сам оркестрирует кодек, микшер, парсер субтитров и рендерер. Фасад даёт готовый сценарий и уменьшает число внутренних зависимостей клиента. Специализированный код может продолжить пользоваться исходными API.

**Отличие от Adapter:** Adapter подгоняет интерфейс под *требуемый* (совместимость), Facade *упрощает* доступ к группе классов (удобство). Adapter обычно оборачивает один объект, Facade – целую подсистему.

```java
// Сложная подсистема
class VideoCodec { public byte[] decode(byte[] raw) { /*...*/ return raw; } }
class AudioMixer { public byte[] mix(byte[] audio) { /*...*/ return audio; } }
class SubtitleParser { public String parse(String file) { /*...*/ return "subs"; } }
class VideoRenderer { public void render(byte[] video, byte[] audio, String subs) { /*...*/ } }

// Фасад
class VideoPlayerFacade {
    private final VideoCodec codec = new VideoCodec();
    private final AudioMixer mixer = new AudioMixer();
    private final SubtitleParser subtitles = new SubtitleParser();
    private final VideoRenderer renderer = new VideoRenderer();

    public void play(String videoFile) {
        byte[] video = codec.decode(readTrack(videoFile, ".video"));
        byte[] audio = mixer.mix(readTrack(videoFile, ".audio"));
        String subs = subtitles.parse(videoFile + ".srt");
        renderer.render(video, audio, subs);
    }

    private byte[] readTrack(String file, String track) {
        // В фикстуре имя дорожки заменяет содержимое файла.
        return (file + track).getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }
}
```

`DriverManager.getConnection()` иллюстрирует удобную точку входа в JDBC. `FacesContext` относится к Jakarta Faces, вне состава JDK.

## Q22. Что такое `Composite` Pattern?

```text
Файловое дерево ациклично. В корне файл a размером 4 байта и каталог docs, в котором файл b размером 6 байт. Клиенту нужен один вызов getSize() и для файла, и для папки. Каталог считает суммарный размер потомков.
```

```mermaid
flowchart TD
    R["root"] --> A["a: 4 байта"]
    R --> D["docs"]
    D --> C["b: 6 байт"]
```

`Composite` (компоновщик) строит древовидные структуры «часть-целое» и позволяет обращаться к отдельному объекту (листу) и к группе объектов (узлу) через **один и тот же интерфейс**. В примере `File` и `Directory` оба реализуют `FileSystemComponent`, поэтому клиент вызывает `getSize()`, не зная и не проверяя, файл это или папка. Папка же рекурсивно суммирует размеры детей – и клиентский код не разрастается ветвлениями `if (это папка) ... else ...`. Именно в этом ценность: единообразие обхода вместо проверок типа на каждом шаге.

```java
import java.util.ArrayList;
import java.util.List;

interface FileSystemComponent {
    long getSize();
    String getName();
}

class File implements FileSystemComponent {
    private String name;
    private long size;

    public File(String name, long size) { this.name = name; this.size = size; }
    public long getSize() { return size; }
    public String getName() { return name; }
}

class Directory implements FileSystemComponent {
    private String name;
    private List<FileSystemComponent> children = new ArrayList<>();

    public Directory(String name) { this.name = name; }

    public void add(FileSystemComponent component) { children.add(component); }

    public long getSize() {
        return children.stream().mapToLong(FileSystemComponent::getSize).sum();
    }

    public String getName() { return name; }
}
```

Папка `root` из условия возвращает `10`, файл `a` возвращает `4`. Клиент использует тот же `getSize()`. Пример предполагает дерево без циклов.

**В JDK:** `java.awt.Container` (содержит `Component`), `javax.swing.JPanel`.

## Q23. Что такое `Flyweight` Pattern?

```text
У 1 000 000 деревьев 12 комбинаций породы, цвета и текстуры. Текстуры неизменяемы и тяжёлые. Координаты различаются и нужны при отрисовке. Количество логических деревьев и их координаты должны сохраниться.
```

`Flyweight` (легковес) экономит память, разделяя одно и то же неизменяемое состояние между множеством объектов. Ключ к паттерну – разделение состояния на две части:

- **Intrinsic (внутреннее)** – общее, неизменяемое, не зависит от контекста. В примере это `name`, `color`, `texture` дерева. Хранится **внутри** flyweight'а и переиспользуется фабрикой.
- **Extrinsic (внешнее)** – уникальное для каждого использования, зависит от контекста. Это координаты `x`, `y`, которые передаются **снаружи** в метод `draw(x, y)`.

Вместо миллиона объектов-деревьев с дублирующимися текстурами создаётся горстка `TreeType` (по одному на уникальную комбинацию), а позиции хранятся отдельно. Так память тратится на один экземпляр intrinsic-состояния, а не на каждое дерево в лесу.

```java
// Flyweight – неизменяемое разделяемое состояние
import java.util.HashMap;
import java.util.Map;

class TreeType {
    private final String name;
    private final String color;
    private final String texture;

    TreeType(String name, String color, String texture) {
        this.name = name; this.color = color; this.texture = texture;
    }

    void draw(int x, int y) {
        System.out.printf("Drawing %s tree at (%d, %d)%n", name, x, y);
    }
}

// Flyweight Factory
class TreeTypeFactory {
    private record Key(String name, String color, String texture) {}
    private static final Map<Key, TreeType> cache = new HashMap<>();

    static TreeType getTreeType(String name, String color, String texture) {
        Key key = new Key(name, color, texture);
        return cache.computeIfAbsent(key, k -> new TreeType(name, color, texture));
    }
}
```

В примере один `TreeType` на комбинацию и отдельные координаты на каждое дерево. Фабрика рассчитана на один поток и ограниченный справочник. Составной ключ избегает неоднозначности склейки строк.

**В Java 21:** `Integer.valueOf(int)` гарантирует кэширование от -128 до 127 включительно, реализация может кэшировать и другие значения. Это пример разделения представлений значений, идентичность ссылок вне диапазона использовать для сравнения нельзя. Другие аналогии: интернированные строки и `Boolean.valueOf`.

---

## Q24. (!) Обзор поведенческих паттернов

```text
Сравните задачи из каталога GoF: заменить алгоритм расчёта, распределить уведомления между подписчиками, передать запрос следующему звену. Сопоставьте их по основной ответственности решения.
```

Поведенческие паттерны – самая большая группа (11 штук). Они описывают алгоритмы и распределение ответственности:

| Паттерн | Одной фразой | JDK-пример |
|---------|-------------|------------|
| `Strategy` | Сменный алгоритм | `Comparator` |
| `Observer` | Подписка на события | `PropertyChangeListener` |
| `Command` | Действие как объект | `Runnable` |
| `Template Method` | Скелет алгоритма + переопределяемые шаги | `AbstractList.add()` |
| `Iterator` | Обход коллекции | `java.util.Iterator` |
| `State` | Поведение зависит от состояния | `Thread.State` только перечисляет состояния. См. пример делегирования в Q26 |
| `Chain of Responsibility` | Цепочка обработчиков | Jakarta Servlet Filters (вне JDK) |
| `Mediator` | Централизованное взаимодействие | координация коллег показана в Q33 |
| `Visitor` | Операция над структурой без изменения классов | `FileVisitor` |
| `Memento` | Сохранение/восстановление состояния | снимок в Q34. Swing `UndoManager` хранит операции `UndoableEdit` |
| `Interpreter` | Грамматика как классы | языковая аналогия `java.util.regex.Pattern`. См. пример в Q44 |

## Q25. (!) Что такое `Strategy` Pattern?

```text
Java 21. Корзина передаёт один и тот же BigDecimal каждой реализации PaymentStrategy. Внешняя конфигурация перед оплатой выбирает карту или PayPal. Реализация оплаты не меняет статус заказа и не выбирает следующий способ.
```

```mermaid
flowchart LR
    A["Конфигурация"] --> B["Касса"]
    B -->|"amount"| C["Операция оплаты"]
    C -. варианты .-> D["Карта"]
    C -. варианты .-> E["PayPal"]
```

`Strategy` (стратегия) выносит каждый из взаимозаменяемых алгоритмов за общим интерфейсом, например в класс или лямбду, и позволяет переключать их в runtime. Решает проблему «толстого» метода с разрастающимся `if/else` или `switch` по типу: вместо одного `PaymentService`, который внутри проверяет способ оплаты и ветвится, каждый способ инкапсулируется в свою стратегию (`CreditCardPayment`, `PayPalPayment`). Новый алгоритм можно подключить через тот же контракт без правок `checkout()`. Точка сборки по-прежнему должна уметь выбрать его. Контекст хранит ссылку на интерфейс и не знает, какая конкретно реализация в нём лежит.

```mermaid
classDiagram
    class Context {
        -strategy: Strategy
        +setStrategy(Strategy)
        +executeStrategy()
    }
    class Strategy {
        <<interface>>
        +execute()
    }
    class ConcreteStrategyA {
        +execute()
    }
    class ConcreteStrategyB {
        +execute()
    }
    Context --> Strategy
    Strategy <|.. ConcreteStrategyA
    Strategy <|.. ConcreteStrategyB
```

```java
// Классический подход
import java.math.BigDecimal;

interface PaymentStrategy {
    void pay(BigDecimal amount);
}

class CreditCardPayment implements PaymentStrategy {
    public void pay(BigDecimal amount) {
        System.out.println("Paid " + amount + " via Credit Card");
    }
}

class PayPalPayment implements PaymentStrategy {
    public void pay(BigDecimal amount) {
        System.out.println("Paid " + amount + " via PayPal");
    }
}

class PaymentService {
    private PaymentStrategy strategy;

    PaymentService(PaymentStrategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = java.util.Objects.requireNonNull(strategy);
    }

    public void checkout(BigDecimal amount) {
        strategy.pay(amount);
    }
}
```

**С Java 8+ лямбдами** (упрощение – не нужны отдельные классы):

```java
// Strategy как функциональный интерфейс
PaymentService service = new PaymentService(new CreditCardPayment());
service.setStrategy(amount -> System.out.println("Crypto: " + amount));
service.checkout(new BigDecimal("99.99"));
```

**В JDK:** `Comparator` – самый известный пример `Strategy`. `Collections.sort(list, comparator)`. Подробнее о лямбдах – в [вопросах по Java 8](../programming-languages/java/java-8-interview.md).

## Q26. Что такое `State` Pattern и чем он отличается от `Strategy`?

```text
Заказ стартует в NEW. next() продвигает NEW в PAID и PAID в SHIPPED. cancel() переводит NEW или PAID в CANCELLED, а в SHIPPED сохраняет текущий статус. На одном заказе вызывают next(), next(), cancel().
```

```mermaid
flowchart LR
    N["NEW"] -->|"next()"| P["PAID"]
    P -->|"next()"| S["SHIPPED"]
    N -->|"cancel()"| C["CANCELLED"]
    P -->|"cancel()"| C
    S -->|"cancel()"| S
```

`State` (состояние) позволяет объекту менять поведение при изменении внутреннего состояния – со стороны кажется, будто объект меняет свой класс. Каждое состояние выносится в отдельный класс, а объект-контекст делегирует ему вызовы. Это убирает громоздкий `switch (status)` в каждом методе: вместо проверки «если статус NEW, то..., если PAID, то...» объект просто вызывает `state.next()`, а конкретный класс состояния знает, что делать и в какое состояние перейти. В примере заказ переходит `New → Paid → Shipped`, и каждый класс сам определяет допустимые переходы (например, отгруженный заказ нельзя отменить).

```java
interface OrderState {
    void next(Order order);
    void cancel(Order order);
    String getStatus();
}

class NewOrder implements OrderState {
    public void next(Order order) { order.setState(new PaidOrder()); }
    public void cancel(Order order) { order.setState(new CancelledOrder()); }
    public String getStatus() { return "NEW"; }
}

class PaidOrder implements OrderState {
    public void next(Order order) { order.setState(new ShippedOrder()); }
    public void cancel(Order order) { order.setState(new CancelledOrder()); }
    public String getStatus() { return "PAID"; }
}

class ShippedOrder implements OrderState {
    public void next(Order order) { System.out.println("Already shipped"); }
    public void cancel(Order order) { System.out.println("Cannot cancel shipped order"); }
    public String getStatus() { return "SHIPPED"; }
}

class CancelledOrder implements OrderState {
    public void next(Order order) { System.out.println("Order is cancelled"); }
    public void cancel(Order order) { System.out.println("Already cancelled"); }
    public String getStatus() { return "CANCELLED"; }
}

class Order {
    private OrderState state = new NewOrder();
    void setState(OrderState state) { this.state = state; }
    void next() { state.next(this); }
    void cancel() { state.cancel(this); }
    String getStatus() { return state.getStatus(); }
}
```

После `next(), next(), cancel()` статус остаётся `SHIPPED`. Вызов отмены сообщает `Cannot cancel shipped order`.

**Ключевые отличия от `Strategy`:**

| | `Strategy` | `State` |
|---|---|---|
| Кто меняет | Алгоритм задаёт клиент, конфигурация или политика выбора | Переход задают правила жизненного цикла в контексте либо в объектах состояний |
| Осведомлённость | Реализации могут работать независимо | В примере состояния знают допустимые переходы |
| Цель | Выбор алгоритма | Машина состояний |

## Q27. (!) Что такое `Observer` Pattern?

```text
Java 21. Один поток регистрирует обработчики Email, затем Log, для order.created. publish обходит список по порядку в том же потоке, без перехвата исключений. Email выбрасывает исключение до записи, Log мог бы записать сообщение.
```

`Observer` (наблюдатель) задаёт зависимость «один ко многим»: когда издатель (subject) меняет состояние, он автоматически уведомляет всех подписчиков (observers). Решает проблему связанности: издатель работает с контрактом подписки. В простом варианте он сам вызывает зарегистрированные обработчики, не завися от их конкретных классов. Подписчиков можно добавлять и удалять в runtime, не трогая код издателя. В примере `EventBus` публикует событие `order.created`, а кто его слушает (отправка email, запись в лог) – издателю безразлично.

```java
import java.util.*;
import java.util.function.Consumer;

// Издатель
class EventBus<T> {
    private final Map<String, List<Consumer<T>>> listeners = new HashMap<>();

    public void subscribe(String event, Consumer<T> listener) {
        listeners.computeIfAbsent(event, k -> new ArrayList<>()).add(listener);
    }

    public void publish(String event, T data) {
        listeners.getOrDefault(event, List.of())
                 .forEach(listener -> listener.accept(data));
    }
}

// Использование
EventBus<String> bus = new EventBus<>();
bus.subscribe("order.created", msg -> System.out.println("Email: " + msg));
bus.subscribe("order.created", msg -> System.out.println("Log: " + msg));
bus.publish("order.created", "Order #123");
```

В исходном вызове обработчики печатают `Email: Order #123` и `Log: Order #123` в таком порядке. При исключении в первом обработчике, как в условии, второй не вызывается и исключение возвращается вызывающему коду.

**Подводные камни Observer:**

- **Lapsed listener problem (утечка памяти).** Издатель держит **сильные ссылки** на подписчиков. Если объект больше не нужен приложению, но забыл отписаться, GC не сможет его собрать – он «жив» через список слушателей издателя-долгожителя. Классический источник утечек в UI и долгоживущих сервисах. Лечение: явная отписка в методе очистки (`close()`/`destroy()`), либо хранение слушателей через `WeakReference` – тогда забытый подписчик не мешает сборке мусора, но появляется недетерминизм «слушатель может молча исчезнуть». В примере выше `EventBus` именно с сильными ссылками и без `unsubscribe` – для продакшена метод отписки обязателен.
- **Синхронная vs асинхронная доставка.** Синхронная (как в примере: `publish` обходит слушателей в текущем потоке) проста, сохраняет порядок и видит контекст вызова (например, транзакцию), но медленный подписчик тормозит издателя, а исключение в одном слушателе ломает доставку остальным. Асинхронная (очередь + отдельный поток/пул) изолирует издателя от подписчиков и друг от друга, но добавляет вопросы порядка событий, обработки ошибок и того, что событие может обработаться уже после отката транзакции. В Spring Framework 7.1 стандартный `SimpleApplicationEventMulticaster` по умолчанию вызывает слушателей **синхронно**, асинхронность включают явно (`@Async` на слушателе); для «после коммита» есть `@TransactionalEventListener`.

> **Примечание:** `java.util.Observable` / `java.util.Observer` – **deprecated** с Java 9. Используйте `PropertyChangeListener`, `Flow API` (reactive streams) или event bus из Spring (`ApplicationEvent`). Подробнее о событиях в Spring – в [вопросах по Spring](../frameworks/spring/spring-framework-interview.md).

## Q28. Что такое `Chain of Responsibility`?

```text
Цепочка Console(DEBUG) → File(INFO) → Alert(ERROR). Каждый обработчик пишет только при совпадении уровня и всегда вызывает следующее звено, если оно есть. Вход ERROR. Сравните число посещённых звеньев с числом записей.
```

`Chain of Responsibility` (цепочка обязанностей) пропускает запрос через цепочку обработчиков: каждое звено решает само, обработать запрос, передать дальше или сделать и то, и другое. Отправитель не знает, кто именно обработает запрос – он просто кидает его в начало цепочки. Это развязывает отправителя и получателей: набор и порядок обработчиков можно менять, не трогая клиента.

Есть два варианта поведения цепочки: остановиться на первом подходящем обработчике (если участник намеренно завершает обработку и не вызывает следующее звено) или прогнать запрос через все звенья. В примере ниже реализован второй вариант – каждый логгер проверяет уровень и в любом случае передаёт сообщение следующему.

```java
enum LogLevel { DEBUG, INFO, ERROR }

abstract class LogHandler {
    private LogHandler next;

    public LogHandler setNext(LogHandler next) {
        this.next = next;
        return next;
    }

    public void handle(String message, LogLevel level) {
        if (canHandle(level)) {
            write(message);
        }
        if (next != null) {
            next.handle(message, level);
        }
    }

    abstract boolean canHandle(LogLevel level);
    abstract void write(String message);
}

class ConsoleLogger extends LogHandler {
    boolean canHandle(LogLevel level) { return level == LogLevel.DEBUG; }
    void write(String message) { System.out.println("Console: " + message); }
}

class FileLogger extends LogHandler {
    boolean canHandle(LogLevel level) { return level == LogLevel.INFO; }
    void write(String message) { System.out.println("File: " + message); }
}

class AlertLogger extends LogHandler {
    boolean canHandle(LogLevel level) { return level == LogLevel.ERROR; }
    void write(String message) { System.out.println("ALERT: " + message); }
}

// Сборка цепочки
LogHandler chain = new ConsoleLogger();
chain.setNext(new FileLogger()).setNext(new AlertLogger());
chain.handle("System failure", LogLevel.ERROR);
```

В условии пройдены три звена, запись одна: `ALERT: System failure`. Servlet Filter может вызвать `chain.doFilter(...)` или завершить обработку самостоятельно. Для Jakarta Servlet 6.1 интерфейс называется `jakarta.servlet.Filter`. `java.util.logging.Handler` сам по себе цепочку не задаёт.

## Q29. Что такое `Command` Pattern?

```text
Одна лампа изначально выключена. Пульт дважды подряд выполняет команду включения на этой лампе. Для каждого вызова создают отдельную команду. Оба вызова успешны и оба попадают в историю, даже если состояние не изменилось.
Затем пульт вызывает undo() дважды, начиная с последней команды. Сразу после каждого undo() проверяют, вернулась ли лампа в состояние непосредственно перед выполнением отменённой команды. Других изменений нет.
```

`Command` (команда) превращает запрос (действие) в самостоятельный объект. Почему это полезно: как только действие становится объектом, его можно передавать, хранить в переменной, складывать в очередь или историю, логировать и откатывать. В примере объект `LightOnCommand` несёт в себе и сам вызов (`execute`), и восстановление предыдущего состояния (`undo`) – поэтому история команд `CommandHistory` умеет отменять последнее действие, а `MacroCommand` – собирать несколько команд в одну. Команда развязывает «того, кто инициирует действие» и «того, кто его выполняет».

```java
import java.util.*;

class Light {
    private boolean on;
    boolean isOn() { return on; }
    void setOn(boolean on) { this.on = on; }
}

interface Command {
    void execute();
    void undo();
}

class LightOnCommand implements Command {
    private final Light light;
    public LightOnCommand(Light light) { this.light = light; }
    private boolean previous;
    public void execute() {
        previous = light.isOn();
        light.setOn(true);
    }
    public void undo() { light.setOn(previous); }
}

class MacroCommand implements Command {
    private final List<Command> commands;
    public MacroCommand(List<Command> commands) { this.commands = List.copyOf(commands); }

    public void execute() { commands.forEach(Command::execute); }
    public void undo() {
        // Отмена в обратном порядке
        var reversed = new ArrayList<>(commands);
        Collections.reverse(reversed);
        reversed.forEach(Command::undo);
    }
}

// История для поддержки undo
class CommandHistory {
    private final Deque<Command> history = new ArrayDeque<>();

    public void execute(Command cmd) {
        cmd.execute();
        history.push(cmd);
    }

    public void undo() {
        if (!history.isEmpty()) {
            history.peek().undo();
            history.pop();
        }
    }
}
```

**В JDK:** `Runnable` и `Callable` представляют операции как объекты. Для истории нужна новая команда на выполнение либо отдельная запись состояния. Перед первым включением лампа выключена, перед вторым уже горит. Первая отмена снимает вторую команду и оставляет свет включённым (`true`). Вторая снимает первую и выключает свет (`false`). Общий снимок дал бы `false` оба раза. Проверка только в конце пропустила бы ошибку. Пример предполагает успешные операции и отмену. Частично выполнившаяся макрокоманда требует явной политики компенсации, очередь сама её не даёт.

## Q30. (!) Что такое `Template Method` Pattern?

```text
Импорт в Java 21 всегда проходит чтение, разбор, валидацию и сохранение. Базовый метод фиксирован, а CSV и JSON переопределяют чтение и разбор. Ошибка валидации прерывает выполнение; сохранение должно происходить только после её успеха.
```

```mermaid
sequenceDiagram
    participant C as Клиент
    participant I as Импорт
    C->>I: importData()
    I->>I: readSource()
    I->>I: parse(raw)
    I->>I: validate(parsed)
    opt Валидация успешна
        I->>I: save(parsed)
    end
```

`Template Method` (шаблонный метод) фиксирует **скелет алгоритма** в базовом классе, а отдельные шаги делегирует подклассам. Базовый класс владеет общим порядком действий (в примере: прочитать → распарсить → провалидировать → сохранить), а варьируемые детали оставляет абстрактными. Это реализация принципа «Hollywood Principle» – «не звоните нам, мы сами вам позвоним»: подкласс не управляет ходом алгоритма, а лишь поставляет реализацию конкретных шагов, которые базовый класс вызовет в нужный момент. Сам шаблонный метод делают `final`, чтобы подкласс не сломал порядок шагов. Шаги бывают двух видов: обязательные (`abstract`, подкласс **должен** реализовать) и hook-методы (с реализацией по умолчанию, переопределять необязательно – как `validate()` в примере).

```mermaid
classDiagram
    class AbstractClass {
        +templateMethod()
        #step1()
        #step2()*
        #step3()*
        +hook()
    }
    class ConcreteClassA {
        #step2()
        #step3()
    }
    class ConcreteClassB {
        #step2()
        #step3()
    }
    AbstractClass <|-- ConcreteClassA
    AbstractClass <|-- ConcreteClassB
```

```java
import java.util.List;

abstract class DataImporter {
    // Template method – final, чтобы подклассы не меняли порядок шагов
    public final void importData() {
        String raw = readSource();
        List<String> parsed = parse(raw);
        validate(parsed);
        save(parsed);
    }

    abstract String readSource();
    abstract List<String> parse(String raw);

    // Шаг с реализацией по умолчанию (hook)
    void validate(List<String> records) {
        if (records.isEmpty()) throw new IllegalArgumentException("Нет записей");
    }

    abstract void save(List<String> records);
}

class CsvImporter extends DataImporter {
    String readSource() { return "one,two"; }
    List<String> parse(String raw) { return List.of(raw.split(",")); }
    void save(List<String> records) { System.out.println(records); }
}

// В этой фикстуре JSON целиком считается одним элементом.
class JsonImporter extends DataImporter {
    String readSource() { return "{\"name\":\"one\"}"; }
    List<String> parse(String raw) { return List.of(raw); }
    void save(List<String> records) { System.out.println(records); }
}
```

Проверим, что пустой результат разбора останавливает импорт. Тестовый подкласс наследует проверку и считает обращения к хранилищу.

```java
class EmptyImportTest extends CsvImporter {
    int saves;
    String readSource() { return ""; }
    List<String> parse(String raw) { return List.of(); }
    void save(List<String> records) { saves++; }

    static void check() {
        var job = new EmptyImportTest();
        try {
            job.importData();
            throw new AssertionError("Ожидался отказ");
        } catch (IllegalArgumentException ex) {
            if (!"Нет записей".equals(ex.getMessage()) || job.saves != 0)
                throw new AssertionError(ex);
        }
    }
}
```

В `EmptyImportTest.check()` исключение выходит из `validate` до вызова `save`. Если любой формат обязан отклонять пустой набор, проверку стоит вынести в сам `final importData()`. Переопределяемый шаг позволяет подклассу изменить правило.

**В Java SE 21:** реализация `AbstractList.add(E)` делегирует `add(size(), e)`, а `InputStream.read(byte[])` делегирует `read(b, 0, b.length)`. В Jakarta Servlet `HttpServlet.service()` диспетчеризует запросы к `doGet()` и `doPost()`.
**В Spring:** `JdbcTemplate`, `RestTemplate` и `JmsTemplate` иллюстрируют фиксированный сценарий с подставляемыми операциями, часто через callback.

> **`Template Method` vs `Strategy`:** Template Method использует **наследование** и виртуальные вызовы шагов, Strategy – **композицию** с заменяемой реализацией. Strategy предпочтительнее, когда нужна гибкость.

## Q31. Что такое `Visitor` Pattern?

```java
// Java 21. У DocumentVisitor объявлены visit(Paragraph) и visit(Image).
interface DocumentElement { void accept(DocumentVisitor v); }
final class Paragraph implements DocumentElement {
    public void accept(DocumentVisitor v) { v.visit(this); }
}
// HtmlExportVisitor реализует обе перегрузки.
DocumentElement element = new Paragraph();
DocumentVisitor visitor = new HtmlExportVisitor();
element.accept(visitor);
```

`Visitor` (посетитель) выносит операции над структурой объектов в отдельные классы-визиторы, позволяя добавлять новые операции **без изменения** самих классов структуры. Чтобы посчитать слова или экспортировать документ в HTML, не нужно дописывать методы в `Paragraph` и `Image` – достаточно написать новый визитор.

**Механизм – double dispatch.** Вызываемый метод выбирается по двум типам сразу: элемента и визитора. Работает так: клиент зовёт `element.accept(visitor)` (первый dispatch – по типу элемента), а внутри `accept` элемент зовёт `visitor.visit(this)`. Компилятор выбирает перегрузку `visit(Paragraph)` по статическому типу `this` внутри `Paragraph.accept`. Затем JVM виртуально выбирает реализацию этого метода по фактическому типу визитора. В условии вызывается `HtmlExportVisitor.visit(Paragraph)`.

**Компромисс:** добавлять новые **операции** легко (новый визитор), но добавлять новые **типы элементов** дорого – придётся править интерфейс визитора и все его реализации. Поэтому Visitor хорош для стабильной иерархии типов с растущим набором операций.

```java
interface DocumentElement {
    void accept(DocumentVisitor visitor);
}

class Paragraph implements DocumentElement {
    String text;
    public Paragraph(String text) { this.text = text; }
    public void accept(DocumentVisitor visitor) { visitor.visit(this); }
}

class Image implements DocumentElement {
    String url;
    public Image(String url) { this.url = url; }
    public void accept(DocumentVisitor visitor) { visitor.visit(this); }
}

interface DocumentVisitor {
    void visit(Paragraph p);
    void visit(Image img);
}

class HtmlExportVisitor implements DocumentVisitor {
    public void visit(Paragraph p) { System.out.println("<p>" + p.text + "</p>"); }
    public void visit(Image img) { System.out.println("<img src=\"" + img.url + "\"/>"); }
}

class WordCountVisitor implements DocumentVisitor {
    int count = 0;
    public void visit(Paragraph p) {
        String text = p.text.strip();
        if (!text.isEmpty()) count += text.split("\\p{javaWhitespace}+").length;
    }
    public void visit(Image img) { /* images don't have words */ }
}
```

Для `WordCountVisitor` слово здесь означает непустую последовательность символов между разделителями `Character.isWhitespace`. Текст задан и не равен `null`. Пустой абзац и строка из пробелов дают ноль, `"  два   слова  "` добавляет два. Изображение счётчик не меняет. `HtmlExportVisitor` рассчитан только на фиксированные учебные значения `"Привет"` и `"logo.png"`. Для внешних данных нужны проверка допустимых URL и экранирование с учётом контекста текста и атрибута.

**В JDK:** `java.nio.file.FileVisitor`, `javax.lang.model.element.ElementVisitor` (annotation processing).

## Q32. Что такое `Iterator` Pattern?

```text
Java 21. NumberRange(1, 2) создаёт свежий Iterator на каждый вызов iterator(). Диапазон включает границы. Вызовите hasNext(), next(), next(), hasNext(), next() на первом итераторе, затем next() на втором.
```

`Iterator` (итератор) даёт единый способ последовательно обходить элементы коллекции, не раскрывая её внутреннее устройство (массив, связный список, дерево). Клиент работает с интерфейсом `hasNext()`/`next()` и не зависит от того, как коллекция хранится внутри – один и тот же цикл обходит и `ArrayList`, и `HashSet`. В Java паттерн встроен в язык: реализовав `Iterable`, класс автоматически работает с `for-each`, как в примере `NumberRange` ниже.

```java
import java.util.Iterator;
import java.util.NoSuchElementException;

// В Java Iterator встроен в язык через java.util.Iterator и for-each
class NumberRange implements Iterable<Integer> {
    private final int start;
    private final int end;

    public NumberRange(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            private long current = start;
            public boolean hasNext() { return current <= end; }
            public Integer next() {
                if (!hasNext()) throw new NoSuchElementException();
                return (int) current++;
            }
        };
    }
}

// Использование – for-each
for (int n : new NumberRange(1, 5)) {
    System.out.println(n);
}
```

По условию первый итератор наблюдает `true, 1, 2, false`, затем `NoSuchElementException`. Второй начинает с `1`. Курсор `long` позволяет завершить диапазон на `Integer.MAX_VALUE`.

Подробнее о коллекциях и итераторах – в [вопросах по Java Collections](../programming-languages/java/java-collections-interview.md).

## Q33. Что такое `Mediator` Pattern?

```text
В комнате зарегистрированы Анна, Борис и Вера. Каждый пользователь знает только объект комнаты. Когда Анна вызывает send, комната доставляет сообщение зарегистрированным участникам кроме отправителя. Кто определяет, кому уйдёт сообщение?
```

`Mediator` (посредник) централизует взаимодействие группы объектов: вместо того чтобы каждый знал о каждом и обращался напрямую, все общаются через одного посредника. Это решает проблему «паутины связей»: при прямом взаимодействии N объектов в худшем случае образуется до N×(N−1) направленных связей между разными участниками, и любое изменение задевает многих. С медиатором каждый объект знает только о посреднике – связи становятся «звездой», а логика взаимодействия собирается в одном месте. В примере `User` не держит ссылок на других пользователей: он шлёт сообщение в `GroupChat`, а тот рассылает его остальным.

```java
import java.util.ArrayList;
import java.util.List;

interface ChatMediator {
    void sendMessage(String message, User sender);
    void addUser(User user);
}

class GroupChat implements ChatMediator {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) { users.add(user); }

    public void sendMessage(String message, User sender) {
        users.stream()
             .filter(u -> u != sender)
             .forEach(u -> u.receive(message));
    }
}

abstract class User {
    protected ChatMediator mediator;
    protected String name;

    public User(ChatMediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }

    abstract void send(String message);
    abstract void receive(String message);
}

class ChatUser extends User {
    public ChatUser(ChatMediator mediator, String name) { super(mediator, name); }
    public void send(String message) { mediator.sendMessage(message, this); }
    public void receive(String message) { System.out.println(name + " received: " + message); }
}
```

В примере решение о получателях принимает `GroupChat`. Он доставит сообщение Борису и Вере и пропустит Анну. Spring MVC документирует `DispatcherServlet` как Front Controller. Он координирует делегатов, что полезно как аналогия с Mediator.

## Q34. Что такое `Memento` Pattern?

```text
Редактор начинает с текста A и позиции 1. История делает снимок перед type("BC"), затем редактор дописывает текст и ставит курсор в конец. undo() передаёт снимок обратно редактору. История не должна читать поля сохранённого состояния.
```

`Memento` позволяет сохранить снимок состояния объекта и позже восстановить его, сохранив инкапсуляцию. У паттерна три роли. Originator (`TextEditor`) делает и применяет снимок. Memento содержит состояние. Caretaker (`EditorHistory`) хранит снимок и управляет порядком отмены. В условии восстановятся текст `A` и позиция `1`.

```java
import java.util.ArrayDeque;
import java.util.Deque;

final class TextEditor {
    sealed interface Snapshot permits EditorMemento {}

    private record EditorMemento(String content, int cursorPosition)
        implements Snapshot {}

    private String content = "";
    private int cursorPosition;

    void type(String text) {
        content += text;
        cursorPosition = content.length();
    }

    Snapshot save() { return new EditorMemento(content, cursorPosition); }

    void restore(Snapshot snapshot) {
        EditorMemento saved = (EditorMemento) snapshot;
        content = saved.content();
        cursorPosition = saved.cursorPosition();
    }
}

final class EditorHistory {
    private final Deque<TextEditor.Snapshot> history = new ArrayDeque<>();

    void save(TextEditor editor) { history.push(editor.save()); }
    void undo(TextEditor editor) {
        if (!history.isEmpty()) editor.restore(history.pop());
    }
}
```

Пример рассчитан на историю одного редактора за сеанс. Открытый тип снимка не содержит методов для чтения текста или позиции. Для нескольких редакторов история может дополнительно проверять принадлежность снимка. `redo` потребует отдельной истории или повторного выполнения команды.

## Q35. (!) Какие `Design Patterns` используются в JDK?

```text
Java SE 21. Сопоставьте API с ролями: Comparator передают в сортировку; InputStreamReader принимает поток байтов; BufferedInputStream принимает InputStream; Iterator ведёт позицию обхода; Calendar.getInstance() вызывается статически.
```

| Паттерн | Примеры в JDK |
|---------|--------------|
| **Singleton** | `Runtime.getRuntime()` возвращает объект среды текущего приложения |
| **Статическая фабрика** | `Calendar.getInstance()`, `NumberFormat.getInstance()`. Фабричный метод GoF показан в Q10 |
| **Abstract Factory** | `DocumentBuilderFactory` и `TransformerFactory` иллюстрируют абстракцию фабрики для подключаемых реализаций JAXP |
| **Builder** | `StringBuilder`, `Stream.Builder`, `Locale.Builder` |
| **Prototype** | `Object.clone()`, `Cloneable` |
| **Adapter** | `Arrays.asList()`, `InputStreamReader`, `OutputStreamWriter` |
| **Decorator** | `BufferedInputStream`, `DataOutputStream`, `Collections.unmodifiableList()` |
| **Proxy** | `java.lang.reflect.Proxy`, `RMI` |
| **Composite** | `java.awt.Container`, `javax.swing.JComponent` |
| **Flyweight** | `Integer.valueOf()` (-128..127), `String` pool |
| **Facade** | `DriverManager.getConnection()` как единая точка входа в JDBC |
| **Observer** | `PropertyChangeListener`, `java.util.concurrent.Flow` |
| **Iterator** | `java.util.Iterator`, `Enumeration` |
| **Strategy** | `Comparator`, `java.util.function.*` |
| **Template Method** | `AbstractList.add(E)`, `InputStream.read(byte[])`. `HttpServlet` относится к Jakarta Servlet |
| **Command** | `Runnable`, `Callable` |
| **Chain of Responsibility** | Jakarta Servlet FilterChain вне JDK. Пример на Java SE показан в Q28 |

## Q36. (!) Какие `Design Patterns` используются в `Spring Framework`?

```text
Spring Framework 7.1, включён proxy mode для транзакций. Клиент получает бин из контейнера и извне вызывает публичный транзакционный метод. Этот метод может вызвать другой метод того же объекта через this. Сопоставьте границу перехвата с механизмами контейнера, событий и MVC.
```

В Spring Framework 7.1 паттерны узнаются по ответственности конкретного API:

| Механизм | Где в Spring | Что делает |
|----------|--------------|------------|
| Singleton scope | Контейнер IoC | Общий экземпляр на определение бина в контейнере |
| Factory | `BeanFactory`, `FactoryBean<T>` | Получение бина и делегирование создания продукта |
| Proxy | AOP в proxy mode | Перехват вызова, прошедшего через прокси |
| Шаблон с callback | `JdbcTemplate`, `TransactionTemplate` | Общий цикл работы с ресурсом и переменная операция |
| Observer | `ApplicationEventPublisher`, `@EventListener` | Доставка событий зарегистрированным слушателям |
| Strategy | `HandlerMapping`, `ViewResolver` | Подключаемые реализации этапов обработки HTTP |
| Adapter | `HandlerAdapter` | Вызов разных типов обработчиков через общий контракт MVC |
| DI | Весь контейнер | Передача зависимостей потребителю |
| Chain of Responsibility | Spring Security filters | Упорядоченная цепочка сменных звеньев |

При настроенной инфраструктуре транзакций публичный вызов через прокси может перехватываться, а внутренний вызов через `this` проходит напрямую. Уже открытая внешним вызовом транзакция при этом остаётся активной, если её не завершили. Тип прокси зависит от настроек и доступных интерфейсов. `BeanPostProcessor` может вернуть обёртку, но его общий контракт охватывает и другие преобразования. Группы health contributors относятся к Spring Boot Actuator.

Подробнее в [Spring Framework](../frameworks/spring/spring-framework-interview.md), [Spring Boot](../frameworks/spring/spring-boot-interview.md) и [справочнике Spring AOP](https://docs.spring.io/spring-framework/reference/core/aop/proxying.html).

## Q37. (!) Разница между `Dependency Injection` и `Service Locator`?

```text
У двух сервисов одна задача: вызвать PaymentGateway. Первый требует gateway параметром конструктора, второй принимает заказ и внутри запрашивает gateway у реестра. Оба запускаются без Spring. Сравните, что потребуется передать в unit-тесте.
```

Оба паттерна решают одну задачу – доставить классу его зависимости, но с противоположным направлением управления. При **DI** зависимости *внедряются* извне (контейнер/вызывающий код передаёт их в конструктор), и класс пассивен. При **Service Locator** класс сам *запрашивает* зависимость у реестра внутри метода. Отсюда ключевая разница: при DI зависимости видны в сигнатуре и легко подменяются в тестах, а Service Locator прячет их внутри реализации и привязывает класс к реестру.

| Критерий | `DI` (Dependency Injection) | `Service Locator` |
|----------|---------------------------|-------------------|
| **Направление** | Зависимости **внедряются** извне | Класс **запрашивает** зависимость сам |
| **Видимость зависимостей** | Явные (в конструкторе) | Скрытые (внутри метода) |
| **Тестируемость** | Легко подменить моком | Подмена требует управлять конфигурацией или экземпляром локатора |
| **Связанность** | Слабая | Класс привязан к реестру |
| **Пример** | Spring DI, Guice | JNDI, `ServiceLoader` |

```java
// DI – зависимость явная
class OrderService {
    private final PaymentGateway gateway;

    // Зависимость видна сразу
    public OrderService(PaymentGateway gateway) {
        this.gateway = gateway;
    }
}

// Service Locator – зависимость скрыта
class LookupOrderService {
    public void processOrder(Order order) {
        // Зависимость не видна из сигнатуры
        PaymentGateway gateway = ServiceLocator.getService(PaymentGateway.class);
        gateway.charge(order.getTotal());
    }
}
```

> **Правило:** в прикладном сервисе зависимости удобно объявлять в конструкторе. Поиск провайдеров через `ServiceLoader` можно оставить на границе сборки и передать найденную реализацию через DI.

## Q38. Чем отличается `Singleton`-паттерн от Spring singleton scope?

```text
Spring Framework 7.1. В двух независимых контекстах ctx1 и ctx2 без родителя зарегистрированы отдельные singleton-бины a и b. В каждом контексте каждое определение создаёт свой new Service(). Псевдонимов нет.
r1 = ctx1.getBean("a")
r2 = ctx1.getBean("a")
r3 = ctx1.getBean("b")
r4 = ctx2.getBean("a")
Сразу после четвёртого вызова сравнивают сохранённые ссылки через ==. Оба контекста открыты и с начала вызовов не обновлялись. Учитывают только эти четыре результата.
```

В GoF `Singleton` класс контролирует количество экземпляров. У обычной реализации со статическим полем граница равна одному определению класса. В Spring Framework 7.1 singleton scope задаёт общий экземпляр **на определение бина в конкретном контейнере**.

| Аспект | GoF Singleton | Spring singleton scope |
|--------|---------------|------------------------|
| Кто управляет | Класс или выделенный механизм создания | Контейнер Spring |
| Область | Одно определение класса при штатном использовании | Одно определение бина в контейнере |
| Вызов конструктора | Обычно приватный | Обычный конструктор допустим |
| Подмена | Зависит от способа получения ссылки | При constructor injection тест передаёт свою реализацию |

Совпадает только пара `r1 == r2`. Оба вызова обращаются к определению `a` в `ctx1`. У `r3` другое определение в том же контейнере, у `r4` другой контейнер. Получаем `a1, a1, b1, a2` и три разных объекта среди возвращённых ссылок. Бин `b` второго контекста в сравнении не участвует. Псевдоним имени `a` указывал бы на тот же бин. При иерархии контекстов дочерний контекст также может получить бин родителя, если поиск делегирован ему. Spring scope не ограничивает прямой вызов `new Service()` и не делает изменяемый бин потокобезопасным. [Справочник Spring Framework по scope](https://docs.spring.io/spring-framework/reference/core/beans/factory-scopes.html#beans-factory-scopes-singleton).

---

## Q39. Как выбрать правильный паттерн для задачи?

```text
В платёжном модуле три алгоритма расчёта комиссии имеют общий контракт. Алгоритм задаёт внешний тариф, варианты добавляются ежемесячно, бизнес-процесс остаётся прежним. Определите общую задачу, ось изменений и критерий, когда новая абстракция окупится.
```

Алгоритм выбора:

1. **Определите проблему:** создание объекта? расширение поведения? организация взаимодействия?
2. **Категория:** Creational → Structural → Behavioral
3. **Сузьте выбор:**

| Задача | Кандидаты |
|--------|-----------|
| Создать один экземпляр | `Singleton` |
| Создать объект без привязки к конкретному классу | `Factory Method`, `Abstract Factory` |
| Объект с множеством опциональных параметров | `Builder` |
| Добавить поведение без наследования | `Decorator` |
| Совместить несовместимые интерфейсы | `Adapter` |
| Упростить сложный API | `Facade` |
| Менять алгоритм в runtime | `Strategy` |
| Машина состояний | `State` |
| Подписка на события | `Observer` |
| Undo/Redo | `Command` + `Memento` |

4. **Задайте себе вопрос:** «Что если просто не использовать паттерн? Будет ли код хуже?»

## Q40. Как паттерны связаны друг с другом?

```text
Сравните три пары по механизму, а не по форме стрелок: создание семейства продуктов и выбор конкретного продукта в подклассе; дерево компонентов и одиночная обёртка; состояние заказа и взаимозаменяемый алгоритм.
```

| Связь | Как она работает |
|-------|-----------------|
| Abstract Factory, Factory Method, Prototype | Семейство может создаваться через переопределяемые методы или копироваться из прототипов |
| Builder и Composite | Пошаговая сборка может создавать дерево |
| Adapter и Bridge | Первый согласует контракты, второй разделяет оси изменений, оба могут делегировать |
| Decorator, Composite и Proxy | Композиция служит расширению объекта, обходу группы или контролю доступа |
| Observer и Mediator | Уведомления могут доставлять события посреднику, который применяет правила координации |
| Iterator, Visitor и Composite | Итератор обходит структуру, визитор задаёт операцию над её элементами |
| Template Method и Strategy | Фиксированная последовательность может включать шаг с заменяемой реализацией |

**Частые связи:**
- `Abstract Factory` часто реализуется через `Factory Method`
- `Decorator` и `Composite` имеют похожую структуру (рекурсивная композиция)
- `Strategy` и `State` – одинаковая структура, разная семантика
- `Command` + `Memento` = Undo/Redo
- `Iterator` + `Composite` = обход дерева

## Q41. (!) Как паттерны изменились с появлением `Java 8+`?

```text
Сравните Java 8, 9 и 16. Для одинакового контракта Comparator меняется только формула сравнения; команде нужен только вызов без истории; заявки имеют два обязательных поля. Определите, какие языковые возможности и API доступны в каждом выпуске.
```

С появлением лямбд и функциональных интерфейсов многие паттерны **упростились**:

| Паттерн | Типичный вариант до Java 8 | Возможности с указанием версии |
|---------|-----------|---------|
| **Strategy** | Именованный или анонимный класс | Лямбда: `list.sort((a, b) -> a.compareTo(b))` |
| **Command** | Класс-команда с `execute()` | `Runnable`, `Supplier<T>` |
| **Observer** | Интерфейс `Observer` + `update()` | `Consumer<T>` с Java 8, `Flow.Subscriber` с Java 9 |
| **Template Method** | Абстрактный класс + наследование | Функциональная композиция через `Function<T,R>` |
| **Factory** | Отдельная фабрика | `Supplier<T>`: `Supplier<Connection> factory = () -> new PostgresConnection();` |
| **Builder** | Вложенный класс Builder | `record` с Java 16 упрощает конструктор для простых данных. `with`-методы автоматически не появляются |
| **Iterator** | Класс-итератор | `Stream`, `Spliterator` |

```java
// Java 8: стратегия сравнения передаётся как функция.
List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
names.stream()
     .sorted(Comparator.comparing(String::length)) // Strategy = Comparator
     .forEachOrdered(System.out::println);          // Consumer обрабатывает готовые элементы

// Supplier доступен с Java 8. Здесь Map.of требует Java 9.
Map<String, Supplier<Shape>> factories = Map.of(
    "circle", Circle::new,
    "square", Square::new
);
Shape shape = factories.get("circle").get();
```

В фрагменте имена печатаются как `Bob`, `Alice`, `Charlie`. Вторая часть использует `Map.of` и требует Java 9+. Стабильные records появились в Java 16. Команда с историей и отменой требует отдельного контракта. [JEP 395](https://openjdk.org/jeps/395).

Подробнее – в [вопросах по Java 8](../programming-languages/java/java-8-interview.md) и [Java Stream API](../programming-languages/java/java-stream-interview.md).

## Q42. Что такое `Null Object` Pattern?

```text
Логирование отладки необязательно по контракту. Service всегда вызывает logger.log("started"). В тесте внешний логгер отсутствует, операция должна завершаться без записи. Для обязательного аудита действует отдельный контракт запрета запуска без логгера.
```

`Null Object` (нулевой объект) заменяет `null` объектом с «ничего-не-делающим» поведением, реализующим тот же интерфейс. Выгода – клиентский код избавляется от проверок `if (x != null)`: он всегда вызывает методы как обычно, а нулевой объект просто молча ничего не делает. Это убирает проверку отсутствия логгера на данном пути. Для обязательного аудита бездействующая реализация нарушила бы контракт. В примере `NullLogger` реализует `Logger`, но его `log()` пуст, поэтому сервис может звать `logger.log(...)` без оглядки на `null`.

```java
interface Logger {
    void log(String message);
}

class ConsoleLogger implements Logger {
    public void log(String message) { System.out.println(message); }
}

// Null Object – ничего не делает, но не null
class NullLogger implements Logger {
    public void log(String message) { /* intentionally empty */ }
}

class Service {
    private final Logger logger;

    // Отсутствие логгера допускается в этом сервисе.
    public Service(Logger logger) {
        this.logger = logger != null ? logger : new NullLogger();
    }

    public void start() { logger.log("started"); }
}
```

**В Java:** Пустой список годится как нейтральный объект для чтения в подходящем контракте. `Optional.empty()` явно моделирует отсутствие значения.

## Q43. Какие паттерны используются вместе чаще всего?

```text
Форматы отчётов выбирают по ключу, обработчики имеют общий контракт. В независимом сценарии редактор ставит изменения в очередь и должен восстанавливать состояние до последней операции. Сопоставьте роли, необходимые для каждого сценария.
```

| Комбинация | Зачем |
|-----------|-------|
| `Factory` + `Strategy` | Фабрика создаёт стратегии по ключу |
| `Command` + `Memento` | Undo/Redo |
| `Composite` + `Iterator` + `Visitor` | Обход и обработка дерева |
| `Proxy` + `Decorator` | Прокси для кэширования + декораторы для логирования |
| `Abstract Factory` + `Singleton` | Единственная фабрика для семейства объектов |
| `Observer` + `Mediator` | Event bus – медиатор пересылает события подписчикам |
| `Template Method` + `Strategy` | Скелет алгоритма с подменяемыми шагами |

## Q44. `Interpreter` Pattern — когда и зачем?

```text
Мини-DSL допускает литералы, переменные и сложение. Для выражения x + 2 + y уже построено дерево Add(Add(Var(x), Lit(2)), Var(y)). Контекст x=3, y=4. Нужно сопоставить правила грамматики с объектами, которые вычисляют выражение.
```

`Interpreter` (интерпретатор) представляет правила небольшой грамматики как узлы со своим `interpret(context)`. Разбор строки и вычисление уже построенного дерева могут быть отдельными этапами. Применяется для разбора **грамматик** и **DSL** (Domain-Specific Languages). На практике встречается редко: для нетривиальной грамматики число классов взрывается, а поддержка усложняется.

**Когда использовать:**
- Вычисление простых математических и логических выражений после разбора
- Реализация правил (бизнес-правила, фильтры)
- DSL для конфигурации

Пример вычисления уже разобранного дерева на Java 21:

```java
import java.util.Map;

interface Expr {
    int eval(Map<String, Integer> context);
}
record Lit(int value) implements Expr {
    public int eval(Map<String, Integer> context) { return value; }
}
record Var(String name) implements Expr {
    public int eval(Map<String, Integer> context) { return context.get(name); }
}
record Add(Expr left, Expr right) implements Expr {
    public int eval(Map<String, Integer> context) {
        return left.eval(context) + right.eval(context);
    }
}

// Внутри метода. Все переменные определены, значения малы.
Expr expr = new Add(new Add(new Var("x"), new Lit(2)), new Var("y"));
int result = expr.eval(Map.of("x", 3, "y", 4)); // 9
```

**В JDK:** `java.util.regex.Pattern` – API компилирует регулярное выражение для сопоставления. Это аналогия со специализированным языком, без утверждения о внутренней архитектуре JDK.

> **На практике:** вместо `Interpreter` чаще используют готовые парсеры (ANTLR, JavaCC) или expression languages (SpEL в Spring).

## Q45. Назовите паттерны, которые вы использовали в реальных проектах

```text
Кандидат разбирает один кейс из своего проекта. Известны исходное ограничение, частота изменений, роль кандидата и данные после внедрения. Интервьюеру важно понять, почему решение выбрали, какой был компромисс и как проверяли эффект.
```

Разберите одно изменение, за которое отвечали лично. Покажите, как сравнивали варианты и по какому наблюдению судили о результате.

**Учебный пример ответа**

> В нашем магазине каждый месяц появлялось новое правило скидки. Две последние акции потребовали правок общего расчёта корзины. Я предложил оставить в корзине один вызов `DiscountRule`, а формулу выбирать по коду акции при сборке сервиса. Мы могли расширять `switch`, но тогда при добавлении каждой акции снова меняли бы расчёт. Выбрали `Strategy` и заплатили за это отдельной регистрацией правил и проверкой неизвестных кодов.
>
> Я перенёс старые формулы и прогнал на обеих версиях 12 контрольных корзин. Суммы совпали во всех 12 случаях. Для следующих двух акций по истории изменений я проверил, что хватило новых правил и регистрации. Общий расчёт мы больше не меняли.

Сравнение сумм проверяет сохранение поведения на выбранных данных. История двух изменений показывает, где теперь добавляют формулу. О сроках разработки эти наблюдения ничего не говорят. Если меняется только размер скидки, сравните решение с таблицей коэффициентов.

## Q46. Что такое `Object Pool` Pattern?

```text
Пул ограничен одним исправным ресурсом. Клиент A его взял и временно изменил состояние. Клиент B вызывает блокирующее acquire без таймаута. A освобождает ресурс в finally. По контракту возврат публикует ресурс только после успешного reset.
```

```mermaid
sequenceDiagram
    participant A as Клиент A
    participant P as Пул размера 1
    participant B as Клиент B
    A->>P: acquire()
    P-->>A: ресурс R
    B->>P: acquire()
    A->>A: изменить R
    A->>P: release(R)
```

`Object Pool` – порождающий паттерн, который повторно выдаёт ресурсы, которые дорого создавать и освобождать. Пул может создавать их заранее или по запросу.

```java
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ConnectionPool {
    private final BlockingQueue<DatabaseConnection> pool;

    public ConnectionPool(int size) {
        pool = new LinkedBlockingQueue<>(size);
        for (int i = 0; i < size; i++) {
            pool.offer(new DatabaseConnection());  // создаём заранее
        }
    }

    // Взять объект из пула (блокируется, если пул пуст)
    public DatabaseConnection acquire() throws InterruptedException {
        return pool.take();
    }

    // Вернуть объект в пул
    public void release(DatabaseConnection conn) {
        conn.reset();     // сбросить состояние перед возвратом
        if (!pool.offer(conn)) throw new IllegalStateException("pool is full");
    }
}

// Использование
ConnectionPool pool = new ConnectionPool(10);
DatabaseConnection conn = pool.acquire();
try {
    conn.execute("SELECT ...");
} finally {
    pool.release(conn);  // ВСЕГДА возвращать в пул
}
```

В модели `DatabaseConnection` обозначает локальную заглушку, а `reset()` успешно восстанавливает состояние. B получит R после возврата. Рабочий пул также контролирует владение и двойной возврат, вводит таймаут и изымает ресурс при неуспешном сбросе. [Контракт Apache Commons Pool](https://commons.apache.org/proper/commons-pool/apidocs/org/apache/commons/pool2/impl/GenericObjectPool.html).

**Применение в JDK и фреймворках:**
- `HikariCP`, `c3p0`, `DBCP` – пулы соединений с БД
- `Executors.newFixedThreadPool()` переиспользует рабочие потоки, которые остаются под управлением executor
- `PooledByteBufAllocator` в Netty управляет памятью буферов `ByteBuf`
- `Tomcat` / `Jetty` – пул HTTP-соединений

**Когда применять:**
- Создание объекта дорогое (TCP-соединение, поток ОС)
- Объекты создаются/уничтожаются часто
- Количество одновременно используемых объектов ограничено

**Риски:**
- **Утечка объектов** – объект взят из пула, но не возвращён (try-finally обязателен)
- **Dirty state** – забыли сбросить состояние объекта перед возвратом
- **Истощение пула** задерживает выдачу. Взаимная блокировка возможна, если владелец удерживает ресурс и ждёт другого, который некому вернуть

```mermaid
sequenceDiagram
    participant C1 as Client 1
    participant P as Pool
    participant O1 as Object 1

    C1->>P: acquire()
    P->>O1: выдать из пула
    P-->>C1: conn
    C1->>O1: use()
    C1->>P: release(conn)
    P->>O1: reset() + вернуть в пул
```

## Q47. (!) Когда НЕ нужно применять паттерны проектирования?

```text
Два стабильных случая сводятся к чистому вычислению. Вариант выбирается входным флагом. Настроек, сменных реализаций и отдельного жизненного цикла нет. Функцию тестируют напрямую. Нужна минимальная структура, сохраняющая читаемость.
```

Это один из самых важных практических вопросов. Знание когда **не** применять паттерн ценится выше, чем знание всех 23.

**Признаки overengineering (избыточного применения паттернов):**

| Ситуация при стабильных требованиях | Лишняя структура | Достаточная структура |
|----------|-------------|-----------|
| Два варианта поведения | Strategy с 2 классами | `if/else` или лямбда |
| Один способ создания | Abstract Factory | Просто `new MyClass()` |
| Один обработчик | Chain of Responsibility с 1 звеном | Прямой вызов метода |
| Простое действие | Command pattern | Прямой вызов или лямбда |
| Один подписчик | Observer/EventBus | Прямой вызов метода |

**Когда `Singleton` не нужен:**
```java
// Overengineering – класс без состояния
@Singleton
class MathHelper {
    public int add(int a, int b) { return a + b; }
}

// Правильно – просто статический метод
class MathUtils {
    public static int add(int a, int b) { return a + b; }
}
```

**Когда `Builder` не нужен:**
```java
// Overkill для 2 параметров
Person person = new PersonBuilder()
    .name("Alice")
    .age(30)
    .build();

// Достаточно простого конструктора или record
record Person(String name, int age) {}
var person = new Person("Alice", 30);
```

**Правило YAGNI** (You Aren't Gonna Need It):
> Вводите абстракцию, когда она решает наблюдаемую задачу. Даже один случай может требовать контракта, например на границе зависимости.

**«Три удара» (Three Strikes and Refactor):**
- Первый раз – просто пишешь
- Второй раз – замечаешь похожий код, дублируешь
- Третий раз – рефакторишь, вводишь паттерн

**Красные флаги применения паттерна:**
1. Паттерн добавил больше классов, чем упростил логику
2. Единственная причина – «так правильно» или «по книге»
3. Другие разработчики не понимают, зачем он здесь
4. Паттерн мешает чтению кода, а не помогает

> **На собеседовании:** если интервьюер спрашивает «какой паттерн бы вы использовали?» – часто правильный ответ: «никакой, простого решения достаточно». Это показывает зрелость.

## Q48. Что такое паттерн `Specification`?

```text
Сравните проверку в памяти и запрос Spring Data JPA 4.2 на одних данных без NULL. Для допуска нужны все три условия: аккаунт активен, покупки строго больше 10000, возраст не меньше 18 лет. Клиенты A=(да, 10000, 21), B=(да, 10001, 18), C=(нет, 12000, 25). Отдельные правила нужны и другим сценариям.
```

`Specification` (спецификация) – паттерн (не из GoF 23, но широко применяется в DDD), который оборачивает одно **бизнес-правило** в отдельный объект с методом-предикатом `isSatisfiedBy()`. Главная ценность – **комбинируемость**: мелкие правила собираются в сложные через `and`/`or`/`not`, как кубики. Вместо громоздкого условия `if (c.isActive() && c.getTotalPurchases() > 10000 && c.getAge() >= 18)`, разбросанного по коду, каждое правило живёт в своём классе, переиспользуется и тестируется отдельно, а нужная комбинация собирается декларативно (см. `eligibleForLoan` ниже).

```java
@FunctionalInterface
interface Specification<T> {
    boolean isSatisfiedBy(T candidate);

    default Specification<T> and(Specification<T> other) {
        return candidate -> this.isSatisfiedBy(candidate) && other.isSatisfiedBy(candidate);
    }

    default Specification<T> or(Specification<T> other) {
        return candidate -> this.isSatisfiedBy(candidate) || other.isSatisfiedBy(candidate);
    }

    default Specification<T> not() {
        return candidate -> !this.isSatisfiedBy(candidate);
    }
}

// Конкретные спецификации
class ActiveCustomerSpec implements Specification<Customer> {
    public boolean isSatisfiedBy(Customer c) { return c.isActive(); }
}

class PremiumCustomerSpec implements Specification<Customer> {
    public boolean isSatisfiedBy(Customer c) {
        return c.getTotalPurchases().compareTo(new BigDecimal("10000")) > 0;
    }
}

class MinAgeSpec implements Specification<Customer> {
    private final int minAge;
    MinAgeSpec(int minAge) { this.minAge = minAge; }
    public boolean isSatisfiedBy(Customer c) { return c.getAge() >= minAge; }
}

// Комбинирование через булеву логику
Specification<Customer> eligibleForLoan =
    new ActiveCustomerSpec()
        .and(new PremiumCustomerSpec())
        .and(new MinAgeSpec(18));

List<Customer> eligibleCustomers = customers.stream()
    .filter(eligibleForLoan::isSatisfiedBy)
    .collect(toList());
```

**С Spring Data JPA 4.2:** `Specification<T>` строит JPA `Predicate` через Criteria API. Нужен репозиторий с `JpaSpecificationExecutor<Customer>`. У сущности `Customer` поля `active`, `totalPurchases` и `age` имеют типы `boolean`, `BigDecimal` и `int`. Все три столбца заданы как `NOT NULL`. Обычный `isSatisfiedBy(T)` выполняется в памяти и сам по себе в запрос не транслируется.

```java
// Spring Data Specification (для динамических запросов)
org.springframework.data.jpa.domain.Specification<Customer> spec = (root, query, cb) ->
    cb.and(
        cb.isTrue(root.get("active")),
        cb.greaterThan(root.<BigDecimal>get("totalPurchases"), new BigDecimal("10000")),
        cb.greaterThanOrEqualTo(root.get("age"), 18)
    );

customerRepository.findAll(spec);
```

В памяти и в запросе проходит только B. A находится ровно на пороге покупок, C не проходит условие активности. В реализации на Java оператор `&&` прекращает проверку после первого ложного условия. В SQL на порядок вычисления условий полагаться нельзя. Для композиции предпочтительны предикаты без побочных эффектов. [Evans и Fowler, Specifications](https://www.martinfowler.com/apsupp/spec.pdf).

**Когда применять:**
- Сложная бизнес-логика фильтрации с множеством условий
- Динамические запросы к БД (`Spring Data Specification`)
- Правила валидации, которые можно комбинировать
- Правила ценообразования или скидок в e-commerce

**Связь с DDD:** паттерн из книги Эрика Эванса «Domain-Driven Design». В DDD `Specification` используют для инкапсуляции бизнес-инвариантов и запросов к репозиторию.

---

## See also

- [ООП и Java](../programming-languages/java/java-oop-interview.md) — принципы SOLID, наследование, полиморфизм
- [Spring Framework](../frameworks/spring/spring-framework-interview.md) — DI, AOP, IoC и паттерны в Spring
- [Паттерны рефакторинга](../code-quality/refactoring-patterns-interview.md) — рефакторинг и устранение code smells
- [Java Collections](../programming-languages/java/java-collections-interview.md) — паттерны Iterator, Composite в коллекциях
- [Микросервисы](../architecture/microservices-interview.md) — архитектурные паттерны
- [Технический долг](../code-quality/technical-debt-interview.md) — антипаттерны и код-смеллы
- [System Design](../system-design/system-design-interview.md) — паттерны в контексте проектирования систем

- [AI Agents](../ai-ml/ai-agents-interview.md)
- [Embeddings](../ai-ml/embeddings-interview.md)
- [LLM Basics](../ai-ml/llm-basics-interview.md)
- [LLM Integration Patterns](../ai-ml/llm-integration-patterns-interview.md)
- [MLOps](../ai-ml/mlops-interview.md)
- [Model Serving](../ai-ml/model-serving-interview.md)
