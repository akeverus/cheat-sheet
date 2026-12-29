---
title: "Вопросы на собеседовании: ArchUnit"
description: "Юнит-тесты на архитектуру: Library API, слои, циклы, naming, freezing, JUnit 5 и кастомные правила"
tags:
  - interview
  - testing
  - archunit
type: "interview"
difficulty: "intermediate"
aliases:
  - "ArchUnit interview"
  - "ArchUnit собеседование"
  - "ArchUnit вопросы"
related:
  - "[[archunit]]"
updated: "2026-11-05"
---

# Вопросы на собеседовании: `ArchUnit`

`ArchUnit` — библиотека от `TNG Technology Consulting` для проверки архитектурных правил Java-проекта обычными юнит-тестами. Она импортирует байт-код в графовую модель (`JavaClass`, `JavaMethod`, зависимости) и позволяет писать декларативные правила: «слой A не зависит от слоя B», «нет циклов между пакетами», «классы с суффиксом `Controller` лежат в `..controller..`». На собеседовании тему спрашивают, чтобы проверить понимание fitness functions, направления зависимостей и того, как защитить архитектуру от деградации в CI.

Дата последнего обновления: 2026-11-05

## Полезные ссылки

### Официальная документация

- [ArchUnit User Guide](https://www.archunit.org/userguide/html/000_Index.html) — официальный гайд: core API, Library API, интеграция с JUnit, freezing
- [TNG/ArchUnit (GitHub)](https://github.com/TNG/ArchUnit) — исходники, issues, релизы
- [Baeldung: ArchUnit](https://www.baeldung.com/java-archunit-intro) — туториал
- [Baeldung: DDD with jMolecules](https://www.baeldung.com/java-jmolecules-domain-driven-design) — jMolecules + ArchUnit-интеграция
- [xmolecules/jmolecules-integrations (archunit)](https://github.com/xmolecules/jmolecules-integrations/tree/main/jmolecules-archunit) — готовые правила для DDD-аннотаций

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и модель импорта**
- [Q1. Что такое ArchUnit и зачем нужны юнит-тесты на архитектуру](#q1)
- [Q2. Как ArchUnit импортирует классы: ClassFileImporter и ImportOptions](#q2)
- [Q3. Как устроено базовое правило: classes().that().should()](#q3)

**Library API: слои и циклы**
- [Q4. Как описать слоистую архитектуру через layeredArchitecture()](#q4)
- [Q5. Чем onionArchitecture() отличается от layeredArchitecture()](#q5)
- [Q6. Как обнаружить циклические зависимости через slices().beFreeOfCycles()](#q6)

**Naming, типовые правила, кастомные условия**
- [Q7. Как проверять naming conventions](#q7)
- [Q8. Какие типовые правила пишут чаще всего](#q8)
- [Q9. Как написать кастомное правило через ArchCondition](#q9)

**JUnit 5, производительность, CI**
- [Q10. Как интегрировать ArchUnit с JUnit 5: @AnalyzeClasses и @ArchTest](#q10)
- [Q11. Как исключить тестовые классы: ImportOption.DoNotIncludeTests](#q11)
- [Q12. Как работает кэширование импорта и производительность](#q12)
- [Q13. Как встроить ArchUnit в CI](#q13)

**Легаси, экосистема, практика**
- [Q14. Как внедрить правило в легаси: FreezingArchRule](#q14)
- [Q15. Что даёт jMolecules и как этот проект использует ArchUnit](#q15)

<a id="q1"></a>

## Q1. Что такое ArchUnit и зачем нужны юнит-тесты на архитектуру

**Сценарий для самопроверки**

```text
В CI запускается JUnit. Нужно запретить зависимость домена от Spring.
В com.shop.domain.Invoice есть поле типа org.springframework.context.ApplicationContext.
Тест импортирует пакет com.shop.domain. Какие данные нужны проверке и как она проявится в CI?
```

`ArchUnit` — это Java-библиотека, которая позволяет проверять архитектурные ограничения проекта обычными тестами (`JUnit`, `TestNG`). Идея: архитектура — это набор правил («домен не зависит от инфраструктуры», «контроллеры не лезут в репозитории напрямую»), и эти правила можно выразить как код и прогонять в CI вместе с остальными тестами.

Такие тесты — это **fitness functions** из словаря Evolutionary Architecture: автоматическая, исполняемая проверка нефункционального свойства системы (в данном случае — структурной целостности).

Зачем это нужно:

- Архитектурные диаграммы в Confluence устаревают, а нарушения границ накапливаются молча. ArchUnit делает правило исполняемым — нарушение ломает сборку.
- Ревью не ловит каждое «протекание» зависимости; тест ловит его воспроизводимо — в пределах написанного правила и импортированного scope. Вне поля зрения остаются связи через рефлексию, имена классов в строках и внешних конфигах.
- Правило живёт в репозитории рядом с кодом и эволюционирует вместе с ним.

Под капотом ArchUnit разбирает байт-код (не исходники) через свой импортёр и строит графовую модель: `JavaClass`, `JavaMethod`, `JavaField`, рёбра зависимостей (`extends`, `implements`, вызовы методов и конструкторов, обращения к полям, типы полей и сигнатур, аннотации, объявления `throws`). Поверх модели — fluent-DSL для правил.

```java
@Test
void domainShouldNotDependOnSpring() {
    JavaClasses classes = new ClassFileImporter()
            .importPackages("com.shop.domain");

    ArchRule rule = noClasses()
            .that().resideInAPackage("..domain..")
            .should().dependOnClassesThat()
            .resideInAPackage("org.springframework..")
            .because("домен должен быть свободен от фреймворка");

    rule.check(classes);
}
```

В сценарии для нарушения достаточно самого поля `Invoice`: его тип образует ребро в байт-коде. `rule.check(classes)` бросит `AssertionError`, а JUnit отметит тест как упавший. Если этот тест обязателен в CI, сборка с нарушением не пройдёт.

**Итог:** ArchUnit превращает архитектурные договорённости в тесты, которые падают при нарушении. Это дешёвая страховка от энтропии в больших долгоживущих проектах.

<a id="q2"></a>

## Q2. Как ArchUnit импортирует классы: ClassFileImporter и ImportOptions

**Сценарий для самопроверки**

```text
На тестовом classpath присутствуют локации пакета com.shop:
  target/classes/com/shop/Order.class
  target/test-classes/com/shop/OrderTest.class
  jar:file:/opt/shared.jar!/com/shop/Shared.class
Нужно выбрать основной исходный набор для проверки. Что прочитает импортёр
и как ограничить первичный набор каталогом target/classes?
```

`ClassFileImporter` — точка входа для загрузки классов в модель. Он читает скомпилированный байт-код (`.class`-файлы), а не `.java`-исходники, поэтому проект должен быть собран до запуска.

Способы импорта:

- `importPackages("com.myapp", "com.other")` — пакеты из classpath;
- `importPackagesOf(SomeClass.class)` — пакет указанного класса;
- `importClasspath()` — все доступные локации classpath, включая JAR-зависимости. Если они не нужны, добавляют `.withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_JARS)`;
- `importJar(...)` / импорт по `URL` / `Path` — локации как JAR-файлы или каталоги.

Результат — объект `JavaClasses` (коллекция `JavaClass`), к которому применяют правила через `rule.check(classes)`.

`ImportOption` фильтрует локации, из которых классы попадут в модель. Частые предопределённые опции:

| Опция | Что делает |
|-------|------------|
| `ImportOption.Predefined.DO_NOT_INCLUDE_TESTS` | исключает тестовые классы по каталогу сборки: `target/test-classes` (Maven), `build/classes/<lang>/test` (Gradle), `out/test/…` (IntelliJ) |
| `ImportOption.Predefined.DO_NOT_INCLUDE_JARS` | исключает классы из JAR-зависимостей |
| `ImportOption.Predefined.DO_NOT_INCLUDE_ARCHIVES` | исключает локации JAR и JRT (образ модулей JDK) |

```java
JavaClasses prodClasses = new ClassFileImporter()
        .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
        .importPackages("com.myapp");
```

Можно написать **свою** опцию, реализовав интерфейс `ImportOption` с методом `boolean includes(Location location)` — например, исключать сгенерированные классы.

В **ArchUnit 1.3.0** результат зависит от того, какие локации допускает импорт. Среди трёх классов из вводной получатся такие первичные наборы `JavaClasses`.

- `importPackages("com.shop")` только с `DO_NOT_INCLUDE_TESTS` оставит `Order` и `Shared`. Фильтр исключит `target/test-classes`.
- Тот же импорт только с `DO_NOT_INCLUDE_JARS` оставит `Order` и `OrderTest`. Фильтр исключит JAR.
- Тот же импорт с обеими опциями оставит `Order`. Локация должна пройти оба фильтра. Если добавить на classpath обычный каталог с ещё одним классом `com.shop`, он тоже может войти в набор.
- `new ClassFileImporter().importPath(Path.of("target/classes"))` из каталога модуля оставит среди перечисленных только `Order`. Первичный импорт охватывает дерево `target/classes`, включая другие классы внутри него, если они там есть.

Разрешение типов происходит отдельно. Если поле `Order` имеет тип `Shared`, стандартный резолвер может дочитать байт-код `Shared` из JAR на classpath. Описание `Shared` тогда доступно через тип поля, а в первичной коллекции по-прежнему только `Order`. Если отключить резолвер и импортировать `com.shop` без фильтров, первичная коллекция всё равно включает все три показанных класса.

[ImportOption 1.3.0](https://github.com/TNG/ArchUnit/blob/v1.3.0/archunit/src/main/java/com/tngtech/archunit/core/importer/ImportOption.java), [ClassFileImporter 1.3.0](https://github.com/TNG/ArchUnit/blob/v1.3.0/archunit/src/main/java/com/tngtech/archunit/core/importer/ClassFileImporter.java), [разрешение зависимостей](https://www.archunit.org/userguide/html/000_Index.html#_configuring_the_resolution_behavior).

**Подвох:** так как импортируется байт-код, нельзя «сходить» в исходники за комментариями или форматированием. Зато видны реальные зависимости после компиляции, включая те, что не очевидны в исходнике (синтетические классы, мосты).

<a id="q3"></a>

## Q3. Как устроено базовое правило: classes().that().should()

**Сценарий для самопроверки**

```text
Импортированы три класса. Оба класса Billing отмечены @Service. Один из них лежит вне service:
  com.shop.service.Billing        @Service
  com.shop.api.Billing            @Service
  com.shop.api.Health             без @Service
Все классы доступны импортёру. Как описать требование к пакету @Service-классов,
когда цепочка проверит его и какой класс появится в отчёте?
```

Ядро DSL — статические фабрики из `ArchRuleDefinition`: `classes()`, `noClasses()`, `methods()`, `fields()`, `constructors()`. Дальше идёт fluent-цепочка из двух логических частей, а её результат — объект `ArchRule`, который потом применяют к классам.

- **Селектор** — `that()` отбирает подмножество классов: `resideInAPackage("..service..")`, `haveSimpleNameEndingWith("Controller")`, `areAnnotatedWith(Service.class)`.
- **Условие** (`ArchCondition`) — `should()` задаёт проверку: `beAnnotatedWith(...)`, `notBePublic()` завершают правило сразу, а `dependOnClassesThat()` и `onlyBeAccessed()` требуют продолжения — `resideInAPackage(...)`, `byAnyPackage(...)`. Предикат же — это то, что принимает `that()` (`DescribedPredicate`).
- **Применение** — отдельный шаг уже поверх готового правила: `rule.check(classes)` вручную или автоматическое исполнение `@ArchTest`-полей. Само построение цепочки ничего не проверяет — правило существует до того, как ему покажут классы.

Разница `classes()` и `noClasses()` ключевая:

- `classes().that(A).should(B)` — **все** классы из множества A обязаны удовлетворять B.
- `noClasses().that(A).should(B)` — **ни один** класс из A не должен удовлетворять B.

```java
// Все @Service-классы должны лежать в ..service..
ArchRule r1 = classes()
        .that().areAnnotatedWith(Service.class)
        .should().resideInAPackage("..service..");

// Ни один класс из ..persistence.. не должен зависеть от ..api..
ArchRule r2 = noClasses()
        .that().resideInAPackage("..persistence..")
        .should().dependOnClassesThat().resideInAPackage("..api..");
```

В сценарии `r1.check(classes)` сообщит о `com.shop.api.Billing`. `Health` не выбран селектором, а `com.shop.service.Billing` удовлетворяет условию.

Полезные модификаторы:

- `.because("причина")` — попадёт в текст ошибки, объясняя _зачем_ правило.
- `.allowEmptyShould(true)` — послабление для правила, у которого `that()` не отобрал ни одного класса: по умолчанию такой прогон считается ошибкой конфигурации. Снимается точечно этим вызовом либо глобально свойством `archRule.failOnEmptyShould=false` в `archunit.properties`.
- `..` в паттерне пакета — любое число пакетов, включая ноль; `*` — любая последовательность символов внутри одного сегмента, кроме точки: `com.*.service` матчит `com.foo.service`, а `com.myapp*` — `com.myapplication`.

**Итог:** правило читается как английское предложение «no classes that reside in X should depend on Y». Эта читаемость — главное преимущество core API перед ручным разбором графа.

<a id="q4"></a>

## Q4. Как описать слоистую архитектуру через layeredArchitecture()

**Сценарий для самопроверки**

```text
ArchUnit 1.3.0. Все классы на схеме импортированы, имена на схеме
указаны относительно com.shop. Непустые слои Controller, Service
и Persistence заданы пакетами com.shop.controller..,
com.shop.service.. и com.shop.persistence.. соответственно. Пакет
com.shop.util не относится ни к одному из этих слоёв.

Входы в Controller из других слоёв и пакетов запрещены.
Входы в Service разрешены из Controller, в Persistence из Service.
Внутрислойные зависимости допустимы. Как задать эти ограничения
и какие рёбра из схемы попадут в отчёт для каждого режима:
consideringAllDependencies() и consideringOnlyDependenciesInLayers()?
```

```mermaid
flowchart LR
    C["controller.OrderController"] --> S["service.OrderService"]
    S --> P["persistence.OrderRepository"]
    P --> S
    U["util.OrderExport"] --> P
```

В **ArchUnit 1.3.0** фабрика `Architectures.layeredArchitecture()` сначала возвращает **`DependencySettings`**. Выбор `consideringAllDependencies()` или другого режима `considering*` даёт `LayeredArchitecture`, реализующий `ArchRule`. Начальный объект не является `DescribedPredicate` для `that()`. Так настраивают составное правило слоёв, а готовое правило отдельно применяют через `check(classes)`. [Architectures 1.3.0](https://github.com/TNG/ArchUnit/blob/v1.3.0/archunit/src/main/java/com/tngtech/archunit/library/Architectures.java).

Шаги:

1. Выбрать режим учёта зависимостей через `considering*`.
2. `layer("Имя").definedBy("..пакет..")` — объявить слой и привязать к пакетам.
3. `whereLayer("Имя").mayOnlyBeAccessedByLayers(...)` или `mayNotBeAccessedByAnyLayer()` — задать, кто имеет право обращаться к слою.

```java
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.library.Architectures.LayeredArchitecture;

import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

class LayerChecks {
    static ArchRule boundaries(LayeredArchitecture architecture) {
        return architecture
                .layer("Controller").definedBy("com.shop.controller..")
                .layer("Service").definedBy("com.shop.service..")
                .layer("Persistence").definedBy("com.shop.persistence..")
                .whereLayer("Controller").mayNotBeAccessedByAnyLayer()
                .whereLayer("Service").mayOnlyBeAccessedByLayers("Controller")
                .whereLayer("Persistence").mayOnlyBeAccessedByLayers("Service");
    }

    static void printReports(JavaClasses classes) {
        var all = boundaries(layeredArchitecture().consideringAllDependencies());
        var layers = boundaries(layeredArchitecture().consideringOnlyDependenciesInLayers());

        System.out.println(all.evaluate(classes).getFailureReport());
        System.out.println(layers.evaluate(classes).getFailureReport());
    }
}
```

Здесь зафиксировано направление зависимостей: `Controller` → `Service` → `Persistence`, и обратные обращения запрещены. `mayNotBeAccessedByAnyLayer()` ограничивает входящие зависимости из других классов в выбранной области. Зависимости внутри самого слоя допустимы. Правило проверяет рёбра зависимостей байт-кода, включая типы полей и сигнатур.

На входном графе `persistence → service` нарушает правило в обоих режимах. `util → persistence` нарушает его при `consideringAllDependencies()`. При `consideringOnlyDependenciesInLayers()` это ребро пропускается, так как `util` вне слоёв.

Нюансы:

- `consideringOnlyDependenciesInLayers()` оставляет только рёбра, у которых оба конца принадлежат объявленным слоям. `consideringAllDependencies()` такого фильтра не добавляет.
- `consideringOnlyDependenciesInAnyPackage("com.shop..")` оставляет рёбра, у которых оба конца входят в заданную область пакетов. В данном графе `com.shop.util` входит в эту область, поэтому отчёт по показанным рёбрам совпадёт с полным режимом.
- `mayOnlyAccessLayers(...)` — обратная формулировка: «этот слой может обращаться только к перечисленным», полезна, когда удобнее описывать исходящие зависимости.
- `optionalLayer(...)` — слой может быть пустым без ошибки.

Составное правило удобно для согласованной модели слоёв. Отдельные `noClasses()`-правила остаются вариантом для границ, которые не укладываются в эту модель.

<a id="q5"></a>

## Q5. Чем onionArchitecture() отличается от layeredArchitecture()

**Сценарий для самопроверки**

```text
ArchUnit 1.3.0. Импортированы классы всех пяти непустых групп.
Роли заданы по пакетам. Для указанных типов они распределены так:
  RestController (rest-адаптер)
  OrderApplicationService (applicationServices)
  Order (domainModels)
  JdbcOrderRepository (persistence-адаптер)

Прямые зависимости на проверку:
  1. RestController → OrderApplicationService
  2. OrderApplicationService → Order
  3. RestController → JdbcOrderRepository
  4. Order → OrderApplicationService

Какие рёбра допустимы в onionArchitecture() и как выразить те же ограничения
через layeredArchitecture()?
```

`onionArchitecture()` — специализированное составное правило из того же Library API для архитектуры с доменным ядром в центре и адаптерами по краям. Этот вариант близок к идее гексагональной и clean architecture, но их правила не тождественны. В отличие от линейной слойки, здесь зависимости направлены **внутрь**: внешние кольца могут зависеть от домена, а домен не зависит ни от application-сервисов, ни от адаптеров. Модель нужно сопоставить с реальными пакетами и импортированными классами. Имя необъявленного пакета само не делает его адаптером, а зависимость домена от произвольной JDK-библиотеки не становится запрещённой просто из-за её внешнего происхождения.

В **1.3.0** роли задаются отдельными методами. Фрагмент предполагает импорт классов из всех перечисленных пакетов.

```java
ArchRule onion = onionArchitecture()
        .domainModels("..domain.model..")
        .domainServices("..domain.service..")
        .applicationServices("..application..")
        .adapter("rest", "..adapter.rest..")
        .adapter("persistence", "..adapter.persistence..");
```

Сравнение двух составных правил:

| Критерий | `layeredArchitecture()` | `onionArchitecture()` |
|----------|-------------------------|------------------------|
| Модель | линейные слои, доступ задаёшь вручную | фиксированные роли (domain / application / adapters) |
| Направление зависимостей | как опишешь через `whereLayer` | жёстко внутрь, к домену |
| Гибкость | высокая | ниже, но правила уже встроены |
| Когда применять | классическая N-слойка | DDD / hexagonal / clean architecture |

Что `onionArchitecture()` проверяет автоматически:

- `domainModels` и `domainServices` не зависят ни от application, ни от адаптеров;
- application-сервисы могут пользоваться доменом, но не адаптерами;
- адаптеры (`adapter("name", ...)`) изолированы друг от друга — один адаптер не должен зависеть от другого напрямую.

В сценарии допустимы первые две связи. Прямой переход из REST в persistence связывает два адаптера, а зависимость `Order → OrderApplicationService` идёт из модели во внешний слой.

Для тех же пяти непересекающихся ролей в `layeredArchitecture()` выберите `consideringAllDependencies()` и объявите отдельный слой для каждой роли. Входящие ограничения задаются по слою назначения.

| Назначение | Допустимые источники из других слоёв |
|---|---|
| Модель домена | Доменные сервисы, сервисы приложения, оба адаптера |
| Доменные сервисы | Сервисы приложения, оба адаптера |
| Сервисы приложения | Оба адаптера |
| REST-адаптер | Нет |
| Persistence-адаптер | Нет |

Для первых трёх строк используйте `mayOnlyBeAccessedByLayers(...)`, для каждого адаптера используйте `mayNotBeAccessedByAnyLayer()`. Связь внутри одного слоя допустима. Например, `OrderMapper` из persistence-адаптера может зависеть от `JdbcOrderRepository` из того же адаптера.

**Проверка полноты модели:** обязательные роли в 1.3.0 должны содержать импортированные классы. Пропущенный `domainServices` или слишком узкая область импорта может дать ошибку пустого слоя. `withOptionalLayers(true)` разрешает пустые роли, но не исправляет ошибочную модель. Если persistence adapter не объявлен, связь REST→этот пакет нельзя считать проверенной как связь двух adapters. При двух объявленных и импортированных adapters такая прямая зависимость нарушает правило.

Внутри onion используется layered-проверка с `consideringAllDependencies()`: зависимости из классов вне ролей в объявленные слои тоже могут оказаться нарушениями. Утверждение «все необъявленные пакеты всегда игнорируются» неверно. Проверяйте состав импорта, роли и направление конкретной связи. [Onion implementation 1.3.0](https://github.com/TNG/ArchUnit/blob/v1.3.0/archunit/src/main/java/com/tngtech/archunit/library/Architectures.java).

<a id="q6"></a>

## Q6. Как обнаружить циклические зависимости через slices().beFreeOfCycles()

**Сценарий для самопроверки**

```text
ArchUnit 1.3.0. Импортированы все классы на схеме. Рёбра показывают
прямые зависимости. Для matching используется шаблон com.myapp.(*)..
Как разобьются классы, что покажет проверка циклов и что изменит namingSlices("$1")?
```

```mermaid
flowchart LR
    A["com.myapp.order.api.OrderApi"] --> B["com.myapp.payment.Payment"]
    B --> C["com.myapp.notification.Notifier"]
    C --> D["com.myapp.order.model.Order"]
    E["com.myapp.order.internal.Mapping"] --> D
```

Циклы между пакетами/модулями — одна из главных архитектурных болезней: они мешают выделять модули, ломают порядок сборки и затрудняют понимание кода. ArchUnit ищет их через **slices** (срезы) из `SlicesRuleDefinition`.

Slice — это группа классов, выделенная по паттерну пакета. Капчер-группа `(*)` в паттерне определяет, по какому сегменту резать.

```java
ArchRule noCycles = slices()
        .matching("com.myapp.(*)..")   // срез = первый пакет под com.myapp
        .should().beFreeOfCycles();
```

- `matching("com.myapp.(*)..")` — каждый прямой подпакет `com.myapp` становится отдельным срезом; `..` после группы захватывает всё внутри.
- `(**)` захватывает несколько сегментов пакета. Для срезов по одному прямому подпакету достаточно `(*)`.
- `.namingSlices("$1")` — задаёт человекочитаемые имена срезам в отчёте об ошибке: `$1`, `$2` подставляют значения капчер-групп паттерна. Ссылаться можно только на существующие группы — для `com.myapp.(*)..` доступна одна, а `"$2 of $1"` пишут при двух, как в `com.(*).(*)..`.

Внутри среза `order` связь `Mapping → Order` остаётся внутрисрезовой. `OrderApi` и `Order` относятся к одному срезу, хотя показанные рёбра между отдельными классами не замыкаются.

На диаграмме `order → payment → notification → order` — цикл, который `beFreeOfCycles()` пометит как нарушение и перечислит все рёбра, образующие петлю.

Нюансы:

- Поиск циклов дороже простых правил: ArchUnit обходит граф зависимостей. На больших проектах ограничивайте срез разумным паттерном, а не всем classpath.
- Цикл через четыре или пять срезов также нарушает правило. Размер отчёта ограничивают `cycles.maxNumberToDetect` и `cycles.maxNumberOfDependenciesPerEdge`. [Настройки slices](https://www.archunit.org/userguide/html/000_Index.html#_slices).

**Итог:** `slices().matching(...).should().beFreeOfCycles()` — стандартный способ держать модули ацикличными. Это часто первое правило, которое добавляют при разбиении монолита на модули.

<a id="q7"></a>

## Q7. Как проверять naming conventions

**Сценарий для самопроверки**

```text
ArchUnit 1.3.0. Импортированы четыре класса:
  com.shop.api.UserController
  com.shop.controller.Helper
  com.shop.service.UserService       @Service
  com.shop.service.UserServiceImpl   @Service

В этой задаче контроллер определяется суффиксом Controller в простом имени.
Все контроллеры должны лежать в ..controller.., а все классы этого пакета
должны иметь суффикс Controller. Для @Service допустимы окончания Service
и ServiceImpl. Какие правила это проверят и какие классы попадут в отчёт?
```

Соглашения об именовании легко описываются связкой «селектор по имени → ожидание по пакету/аннотации». Базовые предикаты: `haveSimpleNameEndingWith`, `haveSimpleNameStartingWith`, `haveSimpleNameContaining`, `haveNameMatching` (регулярка по полному имени).

```java
// Классы-контроллеры лежат в ..controller..
ArchRule controllerNaming = classes()
        .that().haveSimpleNameEndingWith("Controller")
        .should().resideInAPackage("..controller..");

// И наоборот: всё в ..controller.. оканчивается на Controller
ArchRule controllerPackage = classes()
        .that().resideInAPackage("..controller..")
        .should().haveSimpleNameEndingWith("Controller");
```

Первое правило сообщит о `UserController` в пакете `api`, второе о `Helper` в `controller`. Если проект определяет роль по аннотации Spring MVC, для проверки размещения подойдёт селектор по этой аннотации. Например, `@RestController OrdersEndpoint` в пакете `api` будет выбран таким селектором и пропущен селектором по суффиксу.

Можно комбинировать имя и аннотацию:

```java
ArchRule serviceConvention = classes()
        .that().areAnnotatedWith(Service.class)
        .should().haveSimpleNameEndingWith("Service")
        .orShould().haveSimpleNameEndingWith("ServiceImpl");
```

Операторы `.and()`, `.or()`, `.andShould()`, `.orShould()` собирают сложные условия. `.haveNameMatching(".*Repository")` пригодится, когда нужен regex по полному имени класса — здесь именно `java.util.regex`, а не пакетная нотация: точка-точка как «любой пакет» работает только внутри `resideInAPackage("..repository..")`.

**Два допустимых способа:** конкретное `haveSimpleNameEndingWith("Service")` отвергнет `UserServiceImpl`, потому что это имя оканчивается на `Impl`. Для имён `UserService` и `UserServiceImpl` показанное правило с `orShould` проходит для обоих классов. Те же окончания можно задать одним регулярным выражением. Например, альтернативное правило для тех же `@Service`-классов:

```java
ArchRule serviceConventionRegex = classes()
        .that().areAnnotatedWith(Service.class)
        .should().haveNameMatching(".*Service(Impl)?");
```

Это проверка полного имени через регулярное выражение, а не пакетный шаблон `..service..`. В примерах предполагается `org.springframework.stereotype.Service`; для другой аннотации задайте свой селектор. [ClassesShould 1.3.0](https://github.com/TNG/ArchUnit/blob/v1.3.0/archunit/src/main/java/com/tngtech/archunit/lang/syntax/elements/ClassesShould.java).

<a id="q8"></a>

## Q8. Какие типовые правила пишут чаще всего

**Сценарий для самопроверки**

```text
ArchUnit 1.3.0. У импортированного OrderService есть поле с @Autowired.
OrderController хранит поле типа OrderRepository и вызывает repo.save(order).
В проекте запрещены инъекция в поля и прямые зависимости контроллеров от репозиториев.
Что можно проверить готовым правилом, а для чего нужно правило проекта?
```

Частые правила касаются общих практик кодирования и границ конкретного проекта. Часть готовых проверок есть в `GeneralCodingRules`.

- **Нет field injection** — `GeneralCodingRules.NO_CLASSES_SHOULD_USE_FIELD_INJECTION` (поля с `@Autowired` и `@Value` из Spring, `@Inject` из javax, jakarta или Guice и `@Resource` из javax/jakarta); поощряет конструкторную инъекцию.
- **Нет стандартного логирования JDK** — `NO_CLASSES_SHOULD_USE_JAVA_UTIL_LOGGING` (используйте SLF4J).
- **Нет `System.out`/`System.err`** — `NO_CLASSES_SHOULD_ACCESS_STANDARD_STREAMS`.
- **Нет бросков обобщённых исключений** (`Exception`, `RuntimeException`, `Throwable`) — `NO_CLASSES_SHOULD_THROW_GENERIC_EXCEPTIONS`.
- **Контроллеры не зовут репозитории напрямую** — между ними должен быть сервисный слой.

```java
@ArchTest
static final ArchRule noFieldInjection =
        NO_CLASSES_SHOULD_USE_FIELD_INJECTION;

@ArchTest
static final ArchRule controllersDontTouchRepos = noClasses()
        .that().resideInAPackage("..controller..")
        .should().dependOnClassesThat().resideInAPackage("..repository..")
        .because("контроллер обязан ходить в репозиторий через сервис");
```

В сценарии готовое правило укажет на поле с `@Autowired`. Правило проекта обнаружит и вызов `repo.save(order)`, и объявление поля типа `OrderRepository`: `dependOnClassesThat()` проверяет зависимости шире самих вызовов. [GeneralCodingRules 1.3.0](https://github.com/TNG/ArchUnit/blob/v1.3.0/archunit/src/main/java/com/tngtech/archunit/library/GeneralCodingRules.java).

Ещё частые правила:

- репозитории аннотированы `@Repository` и оканчиваются на `Repository`;
- DTO не зависят от сущностей persistence;
- `@Test`-методы в JUnit 5 не публичные (артефакт миграции с JUnit 4);
- утилитные классы `final` с приватным конструктором.

**Вывод:** начните с подходящих правил `GeneralCodingRules` и нескольких правил про границы слоёв. Состав зависит от архитектуры проекта; готовые правила не заменяют проверку его конкретных зависимостей.

<a id="q9"></a>

## Q9. Как написать кастомное правило через ArchCondition

**Сценарий для самопроверки**

```text
В com.shop.service.OrderService есть объявленное поле repo с @Autowired.
В com.shop.service.PriceService зависимость передаётся через конструктор.
Импортирован и com.shop.base.BaseService. У него есть protected-поле repo
с @Autowired. com.shop.service.LegacyService наследует BaseService
и своих полей не объявляет.
Нужно проверить только объявленные поля классов ..service.. и показать в отчёте
полное имя каждого поля с @Autowired. Как разделить отбор классов и проверку поля?
```

Когда встроенных предикатов не хватает, пишут своё условие — наследник `ArchCondition<T>` с методом `check(T item, ConditionEvents events)`. Внутри проверяете объект (`JavaClass`, `JavaMethod`, `JavaField`) и добавляете `SimpleConditionEvent` с вердиктом «удовлетворяет / нарушает».

```java
ArchCondition<JavaClass> notUseFieldInjection =
        new ArchCondition<>("not use field injection") {
            @Override
            public void check(JavaClass clazz, ConditionEvents events) {
                var injectedFields = clazz.getFields().stream()
                        .filter(field -> field.isAnnotatedWith(
                                "org.springframework.beans.factory.annotation.Autowired"))
                        .toList();
                if (injectedFields.isEmpty()) {
                    events.add(SimpleConditionEvent.satisfied(
                            clazz, clazz.getName() + " не объявляет полей с @Autowired"));
                }
                for (var field : injectedFields) {
                    events.add(SimpleConditionEvent.violated(
                            field, field.getFullName() + " использует field injection"));
                }
            }
        };

ArchRule rule = classes()
        .that().resideInAPackage("..service..")
        .should(notUseFieldInjection);
```

В примере используется Java 17. `getFields()` возвращает объявленные поля, а `getAllFields()` включает унаследованные. При `rule.check(classes)` в отчёт попадёт `OrderService.repo`. `PriceService` и `LegacyService` пройдут проверку. С `getAllFields()` тот же обход ошибочно сообщит и о `BaseService.repo`, полученном при проверке `LegacyService`. Для запрета любых поддерживаемых видов инъекции в поля подойдёт готовое правило из Q8. [JavaClass 1.3.0](https://javadoc.io/doc/com.tngtech.archunit/archunit/1.3.0/com/tngtech/archunit/core/domain/JavaClass.html).

Ключевые приёмы:

- `SimpleConditionEvent.violated(item, message)` — зафиксировать нарушение; сообщение попадёт в отчёт.
- `SimpleConditionEvent.satisfied(item, message)` фиксирует выполнение. Это полезно, если условие затем используют в инвертированной форме. Например, при проверке через `noClasses()` событие выполнения превращается в нарушение.
- Условия комбинируются: `condA.and(condB)`, `condA.or(condB)`.
- Симметрично можно описать кастомный **предикат** для `that()` через `DescribedPredicate<JavaClass>`.

Когда это оправдано:

- проверка специфична для домена (например, «команды реализуют интерфейс `Command` и лежат в `..command..`»);
- нужна логика, которой нет в DSL (анализ сигнатур методов, конкретных аннотаций с атрибутами).

**Подвох:** не плодите кастомные условия там, где хватает `classes().that().should()`. Кастом — это код, который тоже надо поддерживать; начинайте с готового DSL и опускайтесь до `ArchCondition` только при реальной необходимости.

<a id="q10"></a>

## Q10. Как интегрировать ArchUnit с JUnit 5: @AnalyzeClasses и @ArchTest

**Сценарий для самопроверки**

```text
Тест запускается через JUnit Platform. На test runtime classpath присутствуют
archunit-junit5:1.3.0 и Jupiter. У ArchitectureTest есть два статических
поля типа ArchRule. Нужно импортировать com.shop и выполнить оба правила.
Какие роли у @AnalyzeClasses, @ArchTest и движков?
```

Для JUnit 5 есть отдельный артефакт `archunit-junit5`, который убирает бойлерплейт ручного импорта. Вместо `new ClassFileImporter()` в каждом тесте используется аннотация на классе.

```java
@AnalyzeClasses(
        packages = "com.myapp",
        importOptions = {ImportOption.DoNotIncludeTests.class}
)
class ArchitectureTest {

    @ArchTest
    static final ArchRule services_do_not_depend_on_controllers =
            noClasses()
                .that().resideInAPackage("..service..")
                .should().dependOnClassesThat().resideInAPackage("..controller..");

    @ArchTest
    static final ArchRule no_field_injection =
            NO_CLASSES_SHOULD_USE_FIELD_INJECTION;
}
```

Как это работает:

- `@AnalyzeClasses(packages = ...)` — указывает, какие пакеты импортировать один раз для всего класса.
- `importOptions = {...}` — те же `ImportOption`, что и в core API (часто `DoNotIncludeTests`).
- `@ArchTest` помечает поля типа `ArchRule` и методы вида `void m(JavaClasses classes)`. `ArchUnitTestEngine` вызывает `check()` для полей и передаёт импортированные классы методам.

Правила можно вынести в отдельный класс и подключать в нескольких модулях через `@ArchTest static final ArchTests myRules = ArchTests.in(MyRulesLibrary.class)`. ArchUnit соберёт члены этого класса, помеченные `@ArchTest`. Метод `ArchTests.in(...)` появился в 0.17.0, а прежний `ArchRules.in(...)` в той версии сохранился и был объявлен устаревшим. [Релиз ArchUnit 0.17.0](https://github.com/TNG/ArchUnit/releases/tag/v0.17.0)

**Итог:** интеграция с JUnit 5 делает архитектурные правила обычными тест-полями — импорт происходит автоматически и кэшируется, а каждый `@ArchTest` отображается как отдельный тест в отчёте.

<a id="q11"></a>

## Q11. Как исключить тестовые классы: ImportOption.DoNotIncludeTests

**Сценарий для самопроверки**

```text
ArchUnit 1.3.0. Тестовый classpath Maven содержит:
  target/classes/com/shop/SmokeTest.class
  target/test-classes/com/shop/Fixture.class
Оба класса лежат в импортируемом пакете com.shop. Какие из них попадут
в исходную коллекцию JavaClasses при ImportOption.DoNotIncludeTests?
```

По умолчанию импортёр тянет всё, что попадает под пакет, включая скомпилированные тестовые классы. Это почти всегда нежелательно: архитектурные правила пишут про **production**-код, а тесты живут по своим правилам (например, field injection в тестах допустим).

`ImportOption.DoNotIncludeTests` исключает классы из «тестовых» каталогов сборки: `target/test-classes` (Maven), `build/classes/java/test`, `build/classes/<lang>/test` (Gradle).

```java
@AnalyzeClasses(
        packages = "com.myapp",
        importOptions = {ImportOption.DoNotIncludeTests.class}
)
class ArchitectureTest { /* ... */ }
```

Важные оговорки:

- Фильтр работает по **расположению** скомпилированных классов, а не по имени или суффиксу `Test`. Если тестовый класс случайно собрался в `main`-каталог, он не отфильтруется.
- В сценарии `SmokeTest` остаётся в исходной коллекции, а `Fixture` исключается. Для нестандартного каталога используйте фильтр по его реальному пути. Kotlin-классы из обычного `build/classes/kotlin/test` покрыты тем же шаблоном Gradle. Синтетичность класса сама по себе на фильтрацию не влияет.
- В core API ту же опцию подключают через `.withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)`.

Именно так настроен ArchUnit в этом проекте — см. `LayeredArchitectureTest` ниже (Q15).

**Вывод:** `DoNotIncludeTests` — почти обязательная опция для архитектурных тестов: без неё широкие правила, не сузившие область через `that()`, начинают проверять и код самих тестов и дают ложные срабатывания — например, на field injection в тестовом классе.

<a id="q12"></a>

## Q12. Как работает кэширование импорта и производительность

**Сценарий для самопроверки**

```text
ArchUnit 1.3.0, один JVM-процесс и один кэш JUnit-интеграции.
Тесты A и B используют FOREVER, одинаковые локации и типы ImportOption.
Тест C использует те же локации с другим типом ImportOption.
Тест D использует настройки A с PER_CLASS. Какие импорты можно разделить
и выполнится ли заново правило при повторном использовании JavaClasses?
```

Импорт строит модель `JavaClasses` из байт-кода; проверка правил — отдельный этап. В JUnit-интеграции **ArchUnit 1.3.0** `ClassCache` содержит кэш для текущего тест-класса и общий кэш переиспользования. Ключ общего кэша включает **набор локаций и классы `ImportOption`**, а не только URL или имя теста. При одинаковых локациях разные типы фильтров дают разные ключи. [ClassCache 1.3.0](https://github.com/TNG/ArchUnit/blob/v1.3.0/archunit-junit/src/main/java/com/tngtech/archunit/junit/internal/ClassCache.java).

| `cacheMode` в `@AnalyzeClasses` | Поведение в 1.3.0 |
|---|---|
| `CacheMode.FOREVER` — по умолчанию | Допускает переиспользование импорта между тест-классами при совпадении локаций и типов фильтров. Общий кэш использует мягкие ссылки (soft references): название режима не гарантирует удержание модели независимо от памяти. |
| `CacheMode.PER_CLASS` | Импорт переиспользуется внутри одного тест-класса; общий кэш локаций для такого запроса не используется. |

```java
@AnalyzeClasses(packages = "com.myapp.special", cacheMode = CacheMode.PER_CLASS)
class IsolatedArchTest { /* ... */ }
```

Пользовательская `ImportOption` должна стабильно отвечать для одной `Location`: состояние экземпляра фильтра или внешнего файла не является отдельной частью общего ключа. Иначе один и тот же тип фильтра может дать несовместимые результаты при переиспользовании. [ImportOption contract 1.3.0](https://github.com/TNG/ArchUnit/blob/v1.3.0/archunit/src/main/java/com/tngtech/archunit/core/importer/ImportOption.java).

Кэш не хранит готовый результат каждого `ArchRule`: одинаковый импорт не отменяет повторное выполнение условия или поиска циклов. Данные также не являются общим кэшем между отдельными процессами CI.

В сценарии A и B могут получить одну модель. C имеет другой ключ, а D использует кэш своего тест-класса. Если мягкая ссылка очищена, даже A и B могут выполнить отдельные импорты.

Для производительности отдельно измеряйте импорт и применение правил. Сужайте `packages` до нужной области, задавайте необходимые фильтры и проверяйте дорогие циклы на осмысленных срезах. Несколько `@ArchTest` могут использовать один импорт, а разные тест-классы с одинаковым ключом могут разделять его при `FOREVER`; универсального обещания ускорения от объединения тест-классов нет.

<a id="q13"></a>

## Q13. Как встроить ArchUnit в CI

**Сценарий для самопроверки**

```text
В репозитории есть @AnalyzeClasses и поля @ArchTest. CI запускает
обычный Gradle test. Оба прогона используют JUnit Platform без фильтров.
В A на test runtime classpath есть Jupiter и archunit-junit5-api:1.3.0.
В B к ним добавлен archunit-junit5-engine:1.3.0.
Что произойдёт с полями @ArchTest и как проверить результат в CI?
```

```mermaid
flowchart LR
    A["CI Gradle test"] --> B["JUnit Platform"]
    B --> C["Прогон A"]
    B --> D["Прогон B"]
```

Архитектурные проверки можно включить в обычную тестовую фазу сборки. Ручной `rule.check(classes)` выполняется внутри выбранного тестового фреймворка. Для автоматического исполнения `@AnalyzeClasses`/`@ArchTest` в JUnit Platform нужен отдельный **`ArchUnitTestEngine`** из `archunit-junit5-engine`; один Jupiter engine эти поля не исполняет. Агрегирующая зависимость `archunit-junit5:1.3.0` подключает соответствующие модули.

Настройте сборку на JUnit Platform. В Gradle обычный способ — `Test.useJUnitPlatform()`, но Platform может выбрать JVM test suite или convention plugin: буквальная строка не обязательна в каждом build-файле. В данном проекте `modules/quiz-app/build.gradle.kts` содержит `useJUnitPlatform()` и зависимость ArchUnit. Для Maven нужен совместимый настроенный тестовый runner, например Surefire с поддержкой Platform. [Gradle test suites](https://docs.gradle.org/8.9/userguide/jvm_test_suite_plugin.html), [ArchUnit JUnit support](https://www.archunit.org/userguide/html/000_Index.html#_junit_support).

В A аннотации и типы доступны для компиляции, но Jupiter не обнаружит поля `@ArchTest`. В B их обнаружит ArchUnit. Зелёный Gradle `test` может означать, что прошли только Jupiter-тесты. Признак корректной настройки виден в отчёте, где перечислены исполненные правила ArchUnit.

```bash
# Maven
mvn test

# Gradle — тот же таск test, при желании с фильтром
./gradlew test --tests "*ArchitectureTest"
```

Практики интеграции:

- **Запускать на каждом PR.** Нарушение границ должно ломать сборку до мержа, а не обнаруживаться через месяц.
- **Держать архитектурные тесты в отдельном пакете/теге** (`@ArchTag("architecture")` — обычная `@Tag` из Jupiter на `@ArchTest`-поля не действует), чтобы при необходимости гонять их отдельно — для проверки нужен собранный байт-код; стоимость зависит от импорта и правил.
- **Сообщение `.because(...)`** в каждом правиле — чтобы упавший CI сразу объяснял разработчику, _какую_ договорённость он нарушил.

```mermaid
flowchart LR
    A["Push / PR"] --> B["Compile main"]
    B --> C["Run ArchUnit @ArchTest"]
    C -->|violation| D["Build fails<br/>+ because-сообщение"]
    C -->|clean| E["Архитектурная проверка пройдена"]
```

Где окупается:

- большие команды и долгоживущие монолиты, где границы легко размываются;
- разбиение монолита на модули — правило `beFreeOfCycles()` страхует от новых циклов;
- enforce-политик уровня компании (нет `java.util.logging`, нет field injection) на множестве сервисов через переиспользуемую библиотеку правил.

Убедитесь по тестовому отчёту, что правила обнаружены и выполнены. Для блокировки merge успешную проверку нужно сделать обязательной в настройках репозитория/CI; само наличие теста такой политики не создаёт.

<a id="q14"></a>

## Q14. Как внедрить правило в легаси: FreezingArchRule

**Сценарий для самопроверки**

```text
ArchUnit 1.3.0. Файловый store уже подготовлен для этого же описания правила.
В нём записаны нарушения A и B. В первом прогоне найдены B и C,
во втором A, B и C. Стандартный matcher различает A, B и C.
Создание store выключено, обновление разрешено, freeze.refreeze=false.
Прогоны выполняются последовательно. Второй читает тот же каталог
с сохранённым результатом первого, даже если первый тест упал.
Что попадёт в отчёт каждого прогона и что останется в baseline?
```

```mermaid
flowchart LR
    A["Store: A, B"] --> B["Прогон 1: B, C"]
    B -->|"Тот же каталог после первого прогона"| C["Прогон 2: A, B, C"]
```

`FreezingArchRule` сравнивает текущие нарушения с согласованным **baseline**. Известный долг можно оставить на время, а новые нарушения правило обнаружит. Это требует подготовленного хранилища и исправной конфигурации: утверждение «первый запуск всегда проходит» не описывает стандартный файловый store **ArchUnit 1.3.0**.

```java
@ArchTest
static final ArchRule frozen =
        FreezingArchRule.freeze(
            noClasses()
                .that().resideInAPackage("..service..")
                .should().dependOnClassesThat().resideInAPackage("..controller..")
        );
```

**Подготовка baseline для стандартного файлового store:**

1. Локально задайте согласованный путь и **явно разрешите создание** store. Пример разовой настройки `archunit.properties` на тестовом classpath:

```properties
freeze.store.default.path=archunit_store
freeze.store.default.allowStoreCreation=true
```

2. Выполните правило, проверьте сохранённые нарушения и передайте согласованный каталог в CI через Git или другой воспроизводимый механизм. Текущий байт-код не содержит исторического списка уже принятого долга.
3. Для обычного CI используйте готовый store; `freeze.store.default.allowStoreCreation=false` запрещает создавать новый индекс вместо отсутствующего. Это значение по умолчанию в 1.3.0: без `stored.rules` возникает `StoreInitializationFailedException`. Оно не запрещает все изменения уже существующего store.

Файловый store содержит `stored.rules` и отдельные файлы нарушений. Настройки **1.3.0** различаются:

| Свойство | По умолчанию | Смысл |
|---|---|---|
| `freeze.store.default.allowStoreCreation` | `false` | Разрешить создание нового файлового индекса. Для первой подготовки требуется осознанное включение. |
| `freeze.store.default.allowStoreUpdate` | `true` | Разрешить запись baseline. При `false` попытка записи даёт `StoreUpdateFailedException`, в том числе при удалении исправленного долга. |
| `freeze.refreeze` | `false` | При `true` заменить baseline текущими нарушениями вместо обычного сравнения; это может принять новый долг. |

При обычном сравнении с разрешённым обновлением исправленные нарушения вычёркиваются; их возвращение считается новым. В первом прогоне сценария в отчёт попадает C, а в store остаётся B. A удаляется из baseline во время сравнения, хотя прогон завершается с ошибкой из-за C. Второй прогон читает сохранённый baseline B. Он сообщит о новых A и C, в store останется B. Если два независимых CI-job начинают с исходной копии A+B и каждый теряет свою запись после завершения, оба сообщат только о C. Следующий чистый checkout снова получит A+B. `refreeze` и запрет записи не являются двумя равнозначными способами выключить этот «храповик». Новое правило с другой строкой описания также требует проверки baseline: запрет создания индекса сам по себе не запрещает добавление записи правила в существующий store. [FreezingArchRule 1.3.0](https://github.com/TNG/ArchUnit/blob/v1.3.0/archunit/src/main/java/com/tngtech/archunit/library/freeze/FreezingArchRule.java), [file store 1.3.0](https://github.com/TNG/ArchUnit/blob/v1.3.0/archunit/src/main/java/com/tngtech/archunit/library/freeze/TextFileBasedViolationStore.java).

```mermaid
flowchart TD
    A["Согласовать правило и начальный долг"] --> B["Разрешить инициализацию store локально"]
    B --> C["Проверить и передать baseline в CI"]
    C --> D["Обычное сравнение с baseline"]
    D -->|новое нарушение| E["Тест падает"]
    D -->|исправлено старое| F["Обновить store, если запись разрешена"]
    D -->|известное| G["Не считать новым нарушением"]
```

Стандартный line matcher игнорирует номера строк и автоматически сгенерированные номера анонимных классов/лямбд; он не доказывает смысловую эквивалентность произвольных изменений. Пользовательский `ViolationStore` и matcher задают свои контракты. Ошибки чтения, записи и конфигурации тоже могут уронить тест — причину падения нужно различать с новым архитектурным нарушением.

<a id="q15"></a>

## Q15. Что даёт jMolecules и как этот проект использует ArchUnit

**Сценарий для самопроверки**

```java
// ArchUnit 1.3.0. Фрагмент LayeredArchitectureTest из quiz-app.
@ArchTest
static final ArchRule serviceDoesNotDependOnApi = noClasses()
        .that().resideInAPackage("..service..")
        .should().dependOnClassesThat()
        .resideInAnyPackage("..api.controller..", "..api.security..", "..api.exception..");

// Импортированы классы com.cheatsheet.quiz. У service.OrderService
// два поля типов api.dto.OrderResponse и api.controller.OrderController.
// Все три имени указаны относительно com.cheatsheet.quiz.
// Какие из этих зависимостей попадут в отчёт данного правила?
// В другом проекте классы помечены @AggregateRoot. Что понадобится,
// чтобы там выполнялись проверки DDD из jmolecules-archunit?
```

**jMolecules** — библиотека от `xmolecules` для выражения архитектурных абстракций аннотациями и интерфейсами: `@AggregateRoot`, `@Entity`, `@ValueObject`, `@Repository`, аннотации слоёв/гексагона/onion. Для автоматической проверки этих ограничений подключают подходящую интеграцию.

Модуль `jmolecules-archunit` предоставляет готовые `ArchRule` для DDD и архитектурных стилей. Например, в интеграции 0.29.0 объявите правила как `@ArchTest` в классе с `@AnalyzeClasses` и запустите движок ArchUnit. При ручном импорте можно применить правило через `check(classes)`. Аннотации модели дают правилам данные о ролях. Саму проверку запускает тест. [jMolecules ArchUnit 0.29.0](https://github.com/xmolecules/jmolecules-integrations/tree/0.29.0/jmolecules-archunit).

```java
@ArchTest
static final ArchRule onion = JMoleculesArchitectureRules.ensureOnionSimple();

@ArchTest
static final ArchRule ddd = JMoleculesDddRules.all();
```

Что даёт связка:

- Правила архитектурных стилей (onion, hexagonal, layered) используют аннотации для определения ролей.
- `JMoleculesDddRules.all()` объединяет несколько DDD-проверок. Например, в аннотированной модели он может сообщить об отсутствии поля или метода с `@Identity`, даже если ссылки между агрегатами корректны. [JMoleculesDddRules 0.29.0](https://github.com/xmolecules/jmolecules-integrations/blob/0.29.0/jmolecules-archunit/src/main/java/org/jmolecules/archunit/JMoleculesDddRules.java)

**Отдельный проект с jMolecules.** Для примера ниже нужны JDK 17 или новее и зависимости `org.jmolecules:jmolecules-ddd:1.10.0`, `org.jmolecules.integrations:jmolecules-archunit:0.29.0` и `com.tngtech.archunit:archunit:1.4.1` на classpath. Интеграция 0.29.0 объявляет эти версии ArchUnit и jMolecules. Тип `Association<T, ID>` требует корень, реализующий `AggregateRoot<T, ID>`, и тип идентификатора, реализующий `Identifier`. Аннотация `@AggregateRoot` сама по себе эту сигнатуру не удовлетворяет. [POM интеграции 0.29.0](https://github.com/xmolecules/jmolecules-integrations/blob/0.29.0/pom.xml), [Association 1.10.0](https://github.com/xmolecules/jmolecules/blob/1.10.0/jmolecules-ddd/src/main/java/org/jmolecules/ddd/types/Association.java)

Сохраните пример как `example/ddd/AggregateReferenceCheck.java` и запустите `example.ddd.AggregateReferenceCheck` с указанными зависимостями. Каждый импорт содержит корень `Customer` и один вариант модели заказа.

```java
package example.ddd;

import com.tngtech.archunit.core.importer.ClassFileImporter;
import org.jmolecules.archunit.JMoleculesDddRules;
import org.jmolecules.ddd.types.AggregateRoot;
import org.jmolecules.ddd.types.Association;
import org.jmolecules.ddd.types.Identifier;

public class AggregateReferenceCheck {
    record CustomerId(long value) implements Identifier {}
    record OrderId(long value) implements Identifier {}

    record Customer(CustomerId id) implements AggregateRoot<Customer, CustomerId> {
        @Override
        public CustomerId getId() { return id; }
    }

    record Order(OrderId id, Association<Customer, CustomerId> customer)
            implements AggregateRoot<Order, OrderId> {
        @Override
        public OrderId getId() { return id; }
    }

    record OrderWithDirectReference(OrderId id, Customer customer)
            implements AggregateRoot<OrderWithDirectReference, OrderId> {
        @Override
        public OrderId getId() { return id; }
    }

    public static void main(String[] args) {
        var rule = JMoleculesDddRules.aggregateReferencesShouldBeViaIdOrAssociation();
        var importer = new ClassFileImporter();

        rule.check(importer.importClasses(Customer.class, Order.class));
        var direct = rule.evaluate(importer.importClasses(
                Customer.class, OrderWithDirectReference.class));
        System.out.println(direct.getFailureReport());
    }
}
```

`check()` для `Order` проходит. В отчёте второго прогона поле `OrderWithDirectReference.customer` нарушает правило: оно хранит другой корень напрямую. Поле типа `CustomerId` тоже подходит для ссылки. Например, значение `Association.forId(new CustomerId(42))` хранит идентификатор клиента с типом ссылки на `Customer`.

В этом же типизированном контексте правило `entitiesShouldBeDeclaredForUseInSameAggregate()` проверяет владельца сущности. Если `Address implements Entity<Customer, AddressId>`, то поле `Address shippingAddress` у `Order implements AggregateRoot<Order, OrderId>` нарушит правило. Проверка учитывает и тип элемента поддерживаемой коллекции. [JMoleculesDddRules 0.29.0](https://github.com/xmolecules/jmolecules-integrations/blob/0.29.0/jmolecules-archunit/src/main/java/org/jmolecules/archunit/JMoleculesDddRules.java)

**Как ArchUnit используется в этом проекте** (`cheat-sheet`). Модуль `quiz-app` использует ArchUnit 1.3.0 и содержит `LayeredArchitectureTest`, который исполняет собственный движок JUnit Platform из `archunit-junit5-engine` (`ArchUnitTestEngine`), а не Jupiter-расширение; аннотации `@AnalyzeClasses` и `@ArchTest` приходят из `archunit-junit5-api`:

```java
@AnalyzeClasses(
        packages = "com.cheatsheet.quiz",
        importOptions = {ImportOption.DoNotIncludeTests.class}
)
class LayeredArchitectureTest {

    @ArchTest
    static final ArchRule domainIsIndependent = noClasses()
            .that().resideInAPackage("..domain..")
            .should().dependOnClassesThat()
            .resideInAnyPackage("..api..", "..service..", "..persistence..", "..config..")
            .because("доменный слой должен оставаться независимым от инфраструктуры и транспорта");
    // + serviceDoesNotDependOnApi, persistenceDoesNotDependOnApi
}
```

Фактические правила фиксируют три границы: `domain` не зависит от `api`/`service`/`persistence`/`config`; `service` не зависит от `..api.controller..`, `..api.security..` и `..api.exception..` (зависимость от `api.dto` разрешена). Слой `persistence` не зависит от `..api..`. Например, `service → api.dto.OrderResponse` допустима, а `service → api.controller.OrderController` нарушает ограничение для `service`.

**Вывод:** связка jMolecules и `jmolecules-archunit` позволяет проверять выраженные в коде DDD-правила. В `quiz-app` используется ArchUnit без jMolecules: три правила `noClasses()` проверяют перечисленные выше границы.

---

## See also

- [Юнит-тестирование](unit-testing-interview.md) — база юнит-тестов, на которых строятся архитектурные правила ArchUnit
- [Интеграционное тестирование](integration-testing-interview.md) — уровень тестов выше архитектурного: проверка взаимодействия компонентов
- [JUnit](junit-interview.md) — фреймворк, через который запускаются `@ArchTest`-правила (`archunit-junit5`)
- [Clean Architecture](../architecture/clean-architecture-interview.md) — правила зависимостей, которые ArchUnit и enforce-ит (`layeredArchitecture`)
- [Гексагональная архитектура](../architecture/hexagonal-architecture-interview.md) — стиль, проверяемый через `onionArchitecture()` и порты/адаптеры
- [Spring Modulith](../frameworks/spring/spring-modulith-interview.md) — модульные границы в Spring, родственная ArchUnit задача (модули и циклы)
