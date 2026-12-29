---
title: "Вопросы на собеседовании: Gradle и Maven"
description: "Вопросы и ответы по Gradle и Maven: жизненный цикл сборки, POM, build.gradle, управление зависимостями, плагины, профили, multi-module проекты, Gradle Daemon, build cache, version catalogs, convention plugins, BOM."
tags:
  - interview
  - devops
  - gradle-maven-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Gradle и Maven"
  - "Gradle interview"
  - "Maven interview"
prerequisites:
  - "[[gradle]]"
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `Gradle` и `Maven`

Вопросы и ответы по инструментам сборки `Gradle` и `Maven`: жизненный цикл сборки, структура `POM`, `build.gradle`, управление зависимостями, плагины, профили, `multi-module` проекты, `Gradle Daemon`, `build cache`, `version catalogs`, `convention plugins`, `BOM`.

**`Gradle`** и **`Maven`** — два основных инструмента сборки в экосистеме `Java`/`JVM`. `Maven` — стандарт де-факто с конвенциональным подходом и XML-конфигурацией (`pom.xml`). `Gradle` — более современный инструмент с `Groovy`/`Kotlin` DSL, инкрементальной сборкой и гибкой моделью задач. Знание обоих инструментов — обязательное требование для backend-разработчиков и [проектировщиков CI/CD пайплайнов](../cicd/pipeline-design-interview.md).

Базовые версии для разбора: Maven 3.10.3 и Gradle 9.9.4. Примеры Spring Boot 3.3.0 используют Gradle 8.7 и JDK 21. Версии учебных зависимостей закреплены для примеров.

## Полезные ссылки

### Официальная документация

- [Gradle User Manual](https://docs.gradle.org/current/userguide/userguide.html) — официальная документация `Gradle`
- [Apache Maven Documentation](https://maven.apache.org/guides/) — официальная документация `Maven`
- [Gradle Build Lifecycle](https://docs.gradle.org/current/userguide/build_lifecycle.html) — жизненный цикл сборки `Gradle`
- [Maven Build Lifecycle](https://maven.apache.org/guides/introduction/introduction-to-the-lifecycle.html) — жизненный цикл `Maven`
- [Ant vs Maven vs Gradle (Baeldung)](https://www.baeldung.com/ant-maven-gradle) — сравнение инструментов сборки
- [Introduction to Gradle (Baeldung)](https://www.baeldung.com/gradle) — введение в `Gradle`
- [Maven Goals and Phases (Baeldung)](https://www.baeldung.com/maven-goals-phases) — фазы и цели `Maven`
- [Spring with Maven BOM (Baeldung)](https://www.baeldung.com/spring-maven-bom) — использование `BOM` в `Spring`
- [Gradle Build Cache (Baeldung)](https://www.baeldung.com/gradle-build-cache) — кэширование сборки в `Gradle`
- [Writing Custom Gradle Plugins (Baeldung)](https://www.baeldung.com/gradle-create-plugin) — написание плагинов `Gradle`

- [Версии Maven](https://maven.apache.org/docs/history)
- [Maven: механизм зависимостей](https://maven.apache.org/guides/introduction/introduction-to-dependency-mechanism.html)
- [Maven: настройки зеркал](https://maven.apache.org/guides/mini/guide-mirror-settings.html)
- [Maven: reactor](https://maven.apache.org/guides/mini/guide-multiple-modules.html)
- [Maven: воспроизводимые сборки](https://maven.apache.org/guides/mini/guide-reproducible-builds.html)
- [Версии Gradle](https://gradle.org/releases/)
- [Gradle: ленивая конфигурация задач](https://docs.gradle.org/current/userguide/task_configuration_avoidance.html)
- [Gradle: Java Library Plugin](https://docs.gradle.org/current/userguide/java_library_plugin.html)
- [Gradle: кэширование outputs](https://docs.gradle.org/current/userguide/build_cache.html)
- [Gradle: Configuration Cache](https://docs.gradle.org/current/userguide/configuration_cache.html)
- [Gradle: Version Catalogs](https://docs.gradle.org/current/userguide/version_catalogs.html)
- [Gradle: precompiled script plugins](https://docs.gradle.org/current/userguide/implementing_gradle_plugins_precompiled.html)
- [Gradle: составные сборки](https://docs.gradle.org/current/userguide/composite_builds.html)
- [Gradle: публикация](https://docs.gradle.org/current/userguide/publishing_maven.html)
- [Gradle: фиксирование версий](https://docs.gradle.org/current/userguide/dependency_locking.html)
- [Gradle: проверка зависимостей](https://docs.gradle.org/current/userguide/dependency_verification.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы Maven**
- [Q1. (!) Что такое Maven и какую проблему он решает?](#q1--что-такое-maven-и-какую-проблему-он-решает)
- [Q2. (!) Какова структура файла pom.xml?](#q2--какова-структура-файла-pomxml)
- [Q3. (!) Опишите жизненный цикл сборки Maven](#q3--опишите-жизненный-цикл-сборки-maven)
- [Q4. Что такое фаза (phase) и цель (goal) в Maven?](#q4-что-такое-фаза-phase-и-цель-goal-в-maven)
- [Q5. Какие стандартные фазы входят в default lifecycle?](#q5-какие-стандартные-фазы-входят-в-default-lifecycle)

**Зависимости в Maven**
- [Q6. (!) Как Maven управляет зависимостями?](#q6--как-maven-управляет-зависимостями)
- [Q7. (!) Какие scope зависимостей существуют в Maven?](#q7--какие-scope-зависимостей-существуют-в-maven)
- [Q8. Что такое транзитивные зависимости и как решаются конфликты?](#q8-что-такое-транзитивные-зависимости-и-как-решаются-конфликты)
- [Q9. (!) В чём разница между dependencyManagement и dependencies?](#q9--в-чём-разница-между-dependencymanagement-и-dependencies)

**Maven: плагины, профили, multi-module**
- [Q10. Как работают плагины в Maven?](#q10-как-работают-плагины-в-maven)
- [Q11. Что такое Maven Profiles и когда их используют?](#q11-что-такое-maven-profiles-и-когда-их-используют)
- [Q12. (!) Как организовать multi-module проект в Maven?](#q12--как-организовать-multi-module-проект-в-maven)
- [Q13. Что такое BOM (Bill of Materials) и зачем он нужен?](#q13-что-такое-bom-bill-of-materials-и-зачем-он-нужен)

**Основы Gradle**
- [Q14. (!) Что такое Gradle и чем он отличается от Maven?](#q14--что-такое-gradle-и-чем-он-отличается-от-maven)
- [Q15. (!) Из каких фаз состоит жизненный цикл сборки Gradle?](#q15--из-каких-фаз-состоит-жизненный-цикл-сборки-gradle)
- [Q16. В чём разница между Groovy DSL и Kotlin DSL в Gradle?](#q16-в-чём-разница-между-groovy-dsl-и-kotlin-dsl-в-gradle)
- [Q17. Какова структура файлов Gradle-проекта?](#q17-какова-структура-файлов-gradle-проекта)

**Задачи и плагины Gradle**
- [Q18. (!) Что такое задача (task) в Gradle и как её создать?](#q18--что-такое-задача-task-в-gradle-и-как-её-создать)
- [Q19. Как работают плагины в Gradle?](#q19-как-работают-плагины-в-gradle)
- [Q20. Что такое Gradle Wrapper и зачем он нужен?](#q20-что-такое-gradle-wrapper-и-зачем-он-нужен)

**Зависимости в Gradle**
- [Q21. (!) Какие конфигурации зависимостей есть в Gradle?](#q21--какие-конфигурации-зависимостей-есть-в-gradle)
- [Q22. Как исключить транзитивные зависимости в Gradle?](#q22-как-исключить-транзитивные-зависимости-в-gradle)

**Продвинутые возможности Gradle**
- [Q23. (!) Что такое Gradle Daemon и зачем он нужен?](#q23--что-такое-gradle-daemon-и-зачем-он-нужен)
- [Q24. (!) Как работает Build Cache в Gradle?](#q24--как-работает-build-cache-в-gradle)
- [Q25. (!) Что такое Version Catalogs в Gradle?](#q25--что-такое-version-catalogs-в-gradle)
- [Q26. Что такое Convention Plugins в Gradle?](#q26-что-такое-convention-plugins-в-gradle)
- [Q27. (!) Как организовать multi-module проект в Gradle?](#q27--как-организовать-multi-module-проект-в-gradle)

**Сравнение и миграция**
- [Q28. (!) Сравните Gradle и Maven: когда что выбрать?](#q28--сравните-gradle-и-maven-когда-что-выбрать)
- [Q29. Как мигрировать проект с Maven на Gradle?](#q29-как-мигрировать-проект-с-maven-на-gradle)
- [Q30. Как ускорить сборку в Gradle и Maven?](#q30-как-ускорить-сборку-в-gradle-и-maven)
- [Q31. (!) Gradle Configuration Cache — что это и как включить?](#q31--gradle-configuration-cache--что-это-и-как-включить)
- [Q32. Dependency Locking в Gradle — зачем и как использовать?](#q32-dependency-locking-в-gradle--зачем-и-как-использовать)
- [Q33. Gradle Composite Builds — чем отличаются от multi-project?](#q33-gradle-composite-builds--чем-отличаются-от-multi-project)
- [Q34. (!) Maven BOM: создание и использование](#q34--maven-bom-создание-и-использование)
- [Q35. (!) Convention Plugins в Gradle — организация переиспользуемой конфигурации](#q35--convention-plugins-в-gradle--организация-переиспользуемой-конфигурации)
- [Q36. Публикация артефактов в Nexus/Artifactory через Gradle](#q36-публикация-артефактов-в-nexusartifactory-через-gradle)
- [Q37. Gradle Test Fixtures — что это и когда использовать?](#q37-gradle-test-fixtures--что-это-и-когда-использовать)
- [Q38. Dependency Verification в Gradle — checksum и подпись](#q38-dependency-verification-в-gradle--checksum-и-подпись)

---

## Q1. (!) Что такое Maven и какую проблему он решает?

**`Maven`** — инструмент автоматизации сборки и управления проектами для `Java`/`JVM`. Главная идея — **convention over configuration** (соглашение важнее конфигурации): если проект следует стандартной структуре, конфигурацию писать почти не нужно — `Maven` сам знает, где код, где тесты, как собирать.

До `Maven` каждый проект собирался самописными `Ant`-скриптами, а библиотеки приходилось вручную скачивать и складывать в `lib/`. `Maven` снимает четыре проблемы:

- **Стандартная структура проекта** — все `Maven`-проекты выглядят одинаково, и любой разработчик сразу понимает, где что лежит
- **Управление зависимостями** — библиотеки и их транзитивные зависимости скачиваются автоматически из репозитория по координатам, а не складываются руками
- **Основа воспроизводимой сборки**: общая конфигурация и команды. Для побайтного совпадения дополнительно фиксируют версии зависимостей и плагинов, JDK и параметры архивов, например `project.build.outputTimestamp`
- **Единый жизненный цикл** — фиксированные фазы `compile` → `test` → `package` → `deploy`, одинаковые во всех проектах

Стандартная структура проекта:

```
my-project/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/          # исходный код
│   │   └── resources/     # ресурсы
│   └── test/
│       ├── java/          # тесты
│       └── resources/     # тестовые ресурсы
└── target/                # результаты сборки
```

## Q2. (!) Какова структура файла pom.xml?

`pom.xml` описывает модель проекта. Maven читает из него координаты, зависимости, плагины и настройки сборки.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.3.0</version>
        <relativePath/>
    </parent>
    <groupId>example.training</groupId>
    <artifactId>catalog-app</artifactId>
    <version>1.0.0-SNAPSHOT</version>
    <packaging>jar</packaging>
    <properties>
        <java.version>21</java.version>
    </properties>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
    </dependencies>
    <profiles>
        <profile>
            <id>ci</id>
            <properties>
                <build.environment>ci</build.environment>
            </properties>
        </profile>
    </profiles>
</project>
```

Ключевые элементы:

| Элемент | Назначение |
|---------|-----------|
| `groupId:artifactId:version` | Уникальные координаты артефакта (GAV) |
| `parent` | Наследование конфигурации от родительского `POM` |
| `properties` | Переменные, переиспользуемые через `${property.name}` |
| `dependencies` | Прямые зависимости проекта |
| `dependencyManagement` | Централизованное управление версиями |
| `build > plugins` | Плагины сборки |
| `profiles` | Условные конфигурации для разных окружений |

## Q3. (!) Опишите жизненный цикл сборки Maven

```bash
# Единственный запуск из корня проекта Maven 3.x с packaging jar
mvn clean package
```

```mermaid
flowchart LR
    A["Maven 3.x. Проект с packaging jar и стандартными привязками"]
    B["Вызов из корня: mvn clean package"]
    A --> B
```

Жизненный цикл `Maven` — это упорядоченная последовательность фаз, через которые проходит сборка. Всего встроено **три независимых цикла**:

1. **`clean`** — очистка артефактов предыдущей сборки
2. **`default`** — основной цикл: компиляция, тесты, упаковка, деплой
3. **`site`** — генерация документации проекта

Циклы независимы: вызов фазы одного цикла не запускает фазы другого (поэтому пишут `mvn clean package` с двумя фазами из разных циклов в одном вызове).

```mermaid
graph LR
    subgraph "clean lifecycle"
        direction LR
        C1[pre-clean] --> C2[clean] --> C3[post-clean]
    end

    subgraph "default (фрагмент)"
        direction LR
        D1[validate] --> D2[compile] --> D3[test]
        D3 --> D4[package] --> D5[verify]
        D5 --> D6[install] --> D7[deploy]
    end

    subgraph "site lifecycle"
        direction LR
        S1[pre-site] --> S2[site] --> S3[post-site] --> S4[site-deploy]
    end
```

При вызове фазы Maven проходит её и предыдущие фазы того же цикла. Работу выполняют привязанные цели. Автоматические привязки зависят от `packaging`, дополнительные задаются в POM. Так, `mvn package` у стандартного `jar`-проекта проходит компиляцию, тестирование и упаковку. `-DskipTests` меняет поведение поддерживающих этот параметр тестовых плагинов. Например, Surefire пропускает запуск unit-тестов, при этом компиляция тестов остаётся в плане.

```bash
# Для сравнения запустите каждую команду отдельно
mvn package
mvn site

# Очистить и собрать пакет, пропуская тесты
mvn clean package -DskipTests

# Установить в локальный репозиторий
mvn clean install

# Пройти default lifecycle до фазы test включительно
mvn test

# Задеплоить в удалённый репозиторий
mvn clean deploy
```

## Q4. Что такое фаза (phase) и цель (goal) в Maven?

```text
Maven 3.10.3 работает на JDK 21. Packaging jar, стандартные привязки фаз.
В обоих POM явно задан maven-compiler-plugin:3.13.0 с <release>21</release>.
Все нужные плагины и зависимости доступны. Дополнительных executions и профилей нет.
Две независимые копии проекта, в каждой отсутствует target.
src/main/java/demo/App.java: package demo; class App {}
src/main/resources/application.properties: mode=demo

В копии A выполняют mvn compile
В копии B выполняют mvn compiler:compile
```

```mermaid
flowchart LR
    P["Maven 3.10.3, JDK 21, одинаковые проекты jar"]
    P --> A["Чистая копия A: mvn compile"]
    P --> B["Чистая копия B: mvn compiler:compile"]
```

Фаза задаёт этап сборки, а цель задаёт выполняемое действие плагина.

**Фаза (phase)** — этап жизненного цикла. Сама по себе фаза работы не выполняет, она лишь точка в последовательности, к которой что-то привязано.

**Цель (goal)** выполняет действие плагина, например компиляцию или упаковку JAR. Плагин может предоставлять несколько целей. При достижении фазы Maven запускает цели, которые к ней привязаны.

```mermaid
graph TD
    P[Phase: compile] --> G1["maven-compiler-plugin:compile"]
    P2[Phase: test] --> G2["maven-surefire-plugin:test"]
    P3[Phase: package] --> G3["maven-jar-plugin:jar"]
    P4[Phase: install] --> G4["maven-install-plugin:install"]
```

Формат вызова цели напрямую:

```bash
# Вызов конкретной цели плагина (без прохождения lifecycle)
mvn compiler:compile
mvn surefire:test

# Вызов фазы (выполняются все предшествующие фазы + привязанные цели)
mvn compile
```

**В чём практическая разница:**
- `mvn compile` — вызов **фазы**: прогонит `validate` → `compile` со всеми привязанными к ним целями
- `mvn compiler:compile` — вызов **цели** напрямую: выполнит только компиляцию, минуя предшествующие фазы

В копии A появятся `target/classes/demo/App.class` и `target/classes/application.properties`. Maven проходит фазу `process-resources` и запускает привязанную к ней цель `resources:resources`, затем компилирует исходник. В копии B появится `target/classes/demo/App.class`. Вызов `compiler:compile` сам по себе не запускает `resources:resources`. Раздельные чистые каталоги исключают влияние ранее скопированного ресурса. [Привязки jar в Maven 3.10.3](https://maven.apache.org/ref/3.10.3/maven-core/default-bindings.html#plugin-bindings-for-jar-packaging) · [Compiler Plugin 3.13.0, параметр release](https://maven.apache.org/plugins-archives/maven-compiler-plugin-3.13.0/compile-mojo.html#release)

Прямой вызов цели удобен, когда нужно прогнать одно действие быстро и точечно, не запуская весь хвост lifecycle.

## Q5. Какие стандартные фазы входят в default lifecycle?

```text
Maven 3.x, packaging jar. Цель failsafe:integration-test привязана к фазе integration-test,
failsafe:verify привязана к verify. Тесты включены и проходят, остальные проверки успешны.
Две команды выполняются по отдельности: mvn install и mvn deploy.
Локальный репозиторий и удалённый distributionManagement настроены и доступны.
```

В Maven 3.x цикл `default` содержит 23 фазы. Их порядок определяет, какие этапы пройдёт сборка при заданной команде.

| Фаза | Описание |
|------|----------|
| `validate` | Проверка корректности проекта и доступности информации |
| `compile` | Компиляция исходного кода |
| `test-compile` | Компиляция тестов |
| `test` | Запуск unit-тестов (через `Surefire`) |
| `package` | Упаковка в `JAR`/`WAR`/`EAR` |
| `integration-test` | Запуск интеграционных тестов, если привязана цель `failsafe:integration-test` |
| `verify` | Проверки, привязанные к фазе, включая `failsafe:verify` при его настройке |
| `install` | Установка в локальный репозиторий (`~/.m2/repository`) |
| `deploy` | Публикация в удалённый репозиторий (`Nexus`, `Artifactory`) |

## Q6. (!) Как Maven управляет зависимостями?

```xml
<!-- settings.xml. В effective POM единственный удалённый репозиторий central.
     example.training:util:1.0 ещё отсутствует в локальном репозитории. -->
<mirrors>
    <mirror>
        <id>corp</id>
        <mirrorOf>central</mirrorOf>
        <url>https://repo.example.invalid/maven-public/</url>
    </mirror>
</mirrors>
```

Maven находит артефакт по координатам `groupId:artifactId:version` и добавляет его вместе с применимыми транзитивными зависимостями в нужные classpath. Локальный репозиторий обычно находится в `~/.m2/repository`. Политика обновлений и тип версии влияют на обращения к удалённым репозиториям.

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
        <version>3.3.0</version>
        <exclusions>
            <exclusion>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-starter-tomcat</artifactId>
            </exclusion>
        </exclusions>
    </dependency>
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter</artifactId>
        <version>5.10.2</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

Maven сначала проверяет доступность артефакта в локальном репозитории. Список удалённых репозиториев определяется эффективными настройками и POM, включая активные профили. `mirrorOf` подставляет URL зеркала вместо URL сопоставленного репозитория. При `mirrorOf=central` Central заменяется зеркалом, поэтому отказ корпоративного URL сам по себе не запускает обращение к исходному URL. Корпоративный репозиторий может сам проксировать Central.

Важные команды:

```bash
# Показать дерево зависимостей
mvn dependency:tree

# Показать эффективный POM (с наследованием)
mvn help:effective-pom

# Найти используемые необъявленные и объявленные неиспользуемые зависимости
mvn dependency:analyze
```

## Q7. (!) Какие scope зависимостей существуют в Maven?

**Scope** определяет, на каком этапе зависимость видна (компиляция, тесты, запуск) и попадает ли она к потребителям как транзитивная. Правильный scope — это не формальность: лишнее `compile` раздувает `classpath` и тянет ненужные библиотеки во все зависящие проекты.

| Scope | Compile classpath | Test classpath | Runtime classpath | Транзитивность |
|-------|:-:|:-:|:-:|:-:|
| `compile` (default) | + | + | + | Да |
| `provided` | + | + | - | Нет |
| `runtime` | - | + | + | Да |
| `test` | - | + | - | Нет |
| `system` | + | + | - | Нет |
| `import` | — | — | — | Только в `dependencyManagement` |

Как выбирать на практике:
- **`compile`** — нужна и при компиляции, и в рантайме (большинство библиотек)
- **`provided`** — нужна для компиляции, но в рантайме её даст контейнер или платформа (Servlet API в Tomcat)
- **`runtime`** — в коде на неё не ссылаются, но она нужна при запуске (JDBC-драйвер подхватывается по имени класса)
- **`test`** доступна в тестовом classpath. Состав архива определяет плагин упаковки

Практические примеры:

```xml
<!-- Фрагмент dependencies. Версии заданы явно. -->
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.17.0</version>
</dependency>
<dependency>
    <groupId>jakarta.servlet</groupId>
    <artifactId>jakarta.servlet-api</artifactId>
    <version>6.0.0</version>
    <scope>provided</scope>
</dependency>
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.7.3</version>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>org.mockito</groupId>
    <artifactId>mockito-core</artifactId>
    <version>5.11.0</version>
    <scope>test</scope>
</dependency>
```

## Q8. Что такое транзитивные зависимости и как решаются конфликты?

**Транзитивные зависимости** — это зависимости ваших зависимостей. Вы подключаете библиотеку A, ей нужна B, а B нужна C — `Maven` сам вытянет всю цепочку, вам не надо перечислять её руками.

Проблема возникает, когда одна и та же библиотека приходит в проект в **разных версиях** по разным путям дерева. Для одного ключа зависимости (groupId, artifactId, type, classifier) Maven 3.x выполняет медиацию. Для фиксированных версий и без применимого dependency management действуют следующие правила.

1. **Nearest-wins** (ближайшая побеждает) — выигрывает версия, до которой **короче путь** в дереве зависимостей. Логика: чем ближе зависимость к вашему проекту, тем «осознаннее» она выбрана
2. **First declaration** — при равной глубине берётся та, что объявлена раньше в `pom.xml`
Прямая зависимость с тем же ключом находится на глубине 1. `dependencyManagement` может задать версию транзитивной зависимости до медиации. Диапазоны версий и зависимости плагинов требуют отдельного разбора.

```
Maven 3.x. Версии фиксированы. Для C нет dependencyManagement, exclusions или classifier.
A -> B -> C 2.0
A -> D -> E -> C 1.0
```

Здесь выиграет `C 2.0` — путь до неё короче (глубина 2 против 3). Важный нюанс: nearest-wins может выбрать **более старую** версию, если она ближе, — это частая причина «загадочных» `NoSuchMethodError`.

Инструменты для анализа:

```bash
# Полное дерево зависимостей
mvn dependency:tree

# Ограничить дерево координатами и показать также пропущенные узлы
mvn dependency:tree -Dverbose -Dincludes=groupId:artifactId

# Анализ неиспользуемых и необъявленных зависимостей
mvn dependency:analyze
```

## Q9. (!) В чём разница между dependencyManagement и dependencies?

`dependencies` объявляет прямую зависимость. `dependencyManagement` задаёт параметры подходящей зависимости, когда она появляется напрямую или транзитивно. Объявление управления само по себе не добавляет её в граф.

| Аспект | `dependencies` | `dependencyManagement` |
|--------|---------------|----------------------|
| Эффект | Реально добавляет зависимость в `classpath` | Управляет версией и другими параметрами зависимости, например scope, когда она присутствует в графе |
| Наследование | Дочерние модули наследуют зависимость | Применяется, когда зависимость появляется напрямую или транзитивно |
| Назначение | Объявление зависимостей проекта | Централизация версий в parent `POM` |

```xml
<!-- parent/pom.xml -->
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>com.fasterxml.jackson.core</groupId>
            <artifactId>jackson-databind</artifactId>
            <version>2.17.0</version>
        </dependency>
    </dependencies>
</dependencyManagement>

<!-- app/pom.xml: наследует parent. Второй дочерний модуль cli не использует Jackson. -->
<dependencies>
    <dependency>
        <groupId>com.fasterxml.jackson.core</groupId>
        <artifactId>jackson-databind</artifactId>
    </dependency>
</dependencies>
```

Это особенно полезно в **multi-module проектах** — версии зависимостей определяются в одном месте и не дублируются по модулям.

## Q10. Как работают плагины в Maven?

```text
Maven 3.10.3 на JDK 21, packaging jar. Выполняют mvn verify в чистом проекте.
В src/main/java/App.java лежит class App {}. Все нужные плагины доступны.
Только в build/pluginManagement/plugins заданы maven-compiler-plugin:3.13.0
с release=21 и spring-boot-maven-plugin:3.3.0 с execution repackage в package.
Нет родителя, build/plugins, активных профилей или других привязок сверх стандартных.
```

Компиляцию, упаковку и тесты выполняют цели плагинов. Maven запускает их по привязкам к фазам. Например, для проекта `jar` цель `compiler:compile` привязана к `compile`, а `surefire:test` к `test`.

Проверьте два условия по отдельности. Что включает цель в план сборки? Какую конфигурацию получит плагин, если цель запустится? Для примера из условия достаточно такого `pom.xml`.

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0">
  <modelVersion>4.0.0</modelVersion>
  <groupId>example.training</groupId>
  <artifactId>sample</artifactId>
  <version>1.0</version>
  <packaging>jar</packaging>
  <build>
    <pluginManagement>
      <plugins>
        <plugin>
          <groupId>org.apache.maven.plugins</groupId>
          <artifactId>maven-compiler-plugin</artifactId>
          <version>3.13.0</version>
          <configuration><release>21</release></configuration>
        </plugin>
        <plugin>
          <groupId>org.springframework.boot</groupId>
          <artifactId>spring-boot-maven-plugin</artifactId>
          <version>3.3.0</version>
          <executions>
            <execution>
              <id>repackage</id>
              <phase>package</phase>
              <goals><goal>repackage</goal></goals>
            </execution>
          </executions>
        </plugin>
      </plugins>
    </pluginManagement>
  </build>
</project>
```

В сокращённом журнале `mvn verify` ожидаются такие этапы (номера остальных плагинов опущены).

```text
compiler:3.13.0:compile (default-compile)
Compiling 1 source file with javac [debug release 21] to target/classes
jar:…:jar (default-jar)
BUILD SUCCESS
```

Стандартная привязка для `jar` активирует компилятор. Он получает `release=21`. Для Boot такой привязки нет, поэтому в журнале нет `repackage` и получается обычный JAR. Версия компилятора существенна. Например, Maven 3.8.8 без явной версии для `jar` использует Compiler Plugin 3.1, а параметр `release` появился в 3.6.

Следующий фрагмент показывает **другую сборку**, приложение с точкой входа `main`. Здесь плагины явно подключены в `build/plugins`, поэтому при `verify` выполняются также переупаковка и цели Failsafe.

```xml
<build>
    <plugins>
        <!-- Настройка версии Java -->
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-compiler-plugin</artifactId>
            <version>3.13.0</version>
            <configuration>
                <release>21</release>
            </configuration>
        </plugin>

        <!-- Генерация fat JAR -->
        <plugin>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-maven-plugin</artifactId>
            <version>3.3.0</version>
            <executions>
                <execution>
                    <goals>
                        <goal>repackage</goal>
                    </goals>
                </execution>
            </executions>
        </plugin>

        <!-- Интеграционные тесты -->
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-failsafe-plugin</artifactId>
            <version>3.5.2</version>
            <executions>
                <execution>
                    <goals>
                        <goal>integration-test</goal>
                        <goal>verify</goal>
                    </goals>
                </execution>
            </executions>
        </plugin>
    </plugins>
</build>
```

Разница между `plugins` и `pluginManagement` аналогична `dependencies` vs `dependencyManagement`: `pluginManagement` декларирует конфигурацию плагина, но не применяет его. Управляемые настройки применяются к используемому плагину. Он может использоваться через явный `build/plugins` или через стандартную привязку для `packaging`. Для произвольного плагина без такой привязки одной записи в `pluginManagement` мало.

## Q11. Что такое Maven Profiles и когда их используют?

```text
Maven 3.x запущен на JDK 21, toolchain компиляции настроен на JDK 17.
В одном POM: baseline с activeByDefault=true, jdk21 с activation/jdk=21,
local-dev с activation/file/exists=.env.local. Файла нет, -P не передан.
```

**Профили** — это куски конфигурации, которые включаются не всегда, а только при выполнении условия. Они нужны, чтобы одной кодовой базой собирать артефакты под разные окружения (dev/staging/prod), под разные JDK или ОС — не плодя отдельные `pom.xml`. Активируются явно через `-P` или автоматически по условию.

```xml
<profiles>
    <profile>
        <id>prod</id>
        <properties>
            <container.registry>registry.example.invalid</container.registry>
        </properties>
        <build>
            <plugins>
                <plugin>
                    <groupId>com.google.cloud.tools</groupId>
                    <artifactId>jib-maven-plugin</artifactId>
                    <configuration>
                        <to>
                            <image>${container.registry}/my-app:${project.version}</image>
                        </to>
                    </configuration>
                </plugin>
            </plugins>
        </build>
    </profile>

    <profile>
        <id>local-dev</id>
        <activation>
            <file>
                <exists>.env.local</exists>
            </file>
        </activation>
    </profile>

    <profile>
        <id>jdk21</id>
        <activation>
            <jdk>21</jdk>
        </activation>
    </profile>
</profiles>
```

```bash
# Активация профиля вручную
mvn clean package -Pprod

# Несколько профилей
mvn clean package -Pprod,jdk21

# Показать активные профили
mvn help:active-profiles
```

Способы активации профилей:
- **Явно** через `-P` в командной строке
- **По свойству** (`-Denv=prod`)
- **По версии JDK**, на которой запущен Maven. JDK, выбранная через toolchains для компиляции, может отличаться
- **По ОС**
- **По наличию/отсутствию файла**
- **По умолчанию** (`<activeByDefault>true</activeByDefault>`)

**Подводный камень:** `activeByDefault` отключается, как только активирован любой другой профиль того же `pom.xml` — даже не вручную, а по условию. Поэтому на «дефолтный» профиль нельзя полагаться как на гарантированно включённый.

## Q12. (!) Как организовать multi-module проект в Maven?

Агрегатор с `<packaging>pom</packaging>` перечисляет проекты в `<modules>`. Наследование задаётся отдельно через `<parent>` в POM модуля. Один POM часто играет обе роли, но агрегированный модуль может наследовать от другого родителя.

```text
Maven 3.x, команда из корня: mvn install -pl app -am
Агрегатор перечисляет app, persistence, domain в таком порядке.
Прямые зависимости: app -> persistence, persistence -> domain.
Координаты зависимостей совпадают с координатами модулей reactor.
Каждый модуль наследует корневой POM.
```

Parent `pom.xml`:

```xml
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.example</groupId>
    <artifactId>my-project</artifactId>
    <version>1.0.0-SNAPSHOT</version>
    <packaging>pom</packaging>

    <modules>
        <module>app</module>
        <module>persistence</module>
        <module>domain</module>
    </modules>

    <dependencyManagement>
        <dependencies>
            <!-- Внутренние модули -->
            <dependency>
                <groupId>com.example</groupId>
                <artifactId>domain</artifactId>
                <version>${project.version}</version>
            </dependency>
            <dependency>
                <groupId>com.example</groupId>
                <artifactId>persistence</artifactId>
                <version>${project.version}</version>
            </dependency>
        </dependencies>
    </dependencyManagement>
</project>
```

Reactor упорядочивает проекты по фактическим связям. Если `app` зависит от `persistence`, а тот от `domain`, сборка идёт в порядке `domain → persistence → app`. Записи в `dependencyManagement` сами по себе рёбер reactor не создают.

```bash
# Собрать только один модуль с его зависимостями
mvn install -pl app -am

# Продолжить с persistence, если пропущенные зависимости доступны локально
mvn install -rf persistence
```

## Q13. Что такое BOM (Bill of Materials) и зачем он нужен?

**BOM** (Bill of Materials) публикует рекомендованный набор версий в `dependencyManagement` POM с `packaging=pom`. Потребитель может импортировать этот набор и объявлять нужные ему зависимости без повторения их версий.

`BOM` **импортируют** через `scope: import` в свою секцию `dependencyManagement`. После этого зависимости из набора можно подключать без указания версии — её даст `BOM`.

```xml
<!-- Фрагмент исходного pom.xml для Maven 3.x. Родитель этого проекта не управляет starter-web. -->
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-dependencies</artifactId>
            <version>3.3.0</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-dependencies</artifactId>
            <version>2023.0.2</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>


<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
</dependencies>
```

Выполните `mvn help:effective-pom`. В сокращённом выводе видны два разных места, где теперь указана версия.

```xml
<dependencyManagement>
  <dependencies>
    <dependency>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-starter-web</artifactId>
      <version>3.3.0</version>
    </dependency>
    <dependency>
      <groupId>org.springframework.boot</groupId>
      <artifactId>spring-boot-starter-jdbc</artifactId>
      <version>3.3.0</version>
    </dependency>
  </dependencies>
</dependencyManagement>
<dependencies>
  <dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
    <version>3.3.0</version>
    <scope>compile</scope>
  </dependency>
</dependencies>
```

В итоговой модели импорт заменён управляемыми записями. Из двух показанных стартеров проект запросил только `starter-web`. Для проверки фактического графа используйте `mvn dependency:tree`. Родитель проекта остаётся прежним.

Преимущества `BOM`:
- **Согласованность версий**. Автор набора рекомендует совместно использовать перечисленные версии. Переопределения и сочетание разных BOM требуют проверки
- **Упрощение `pom.xml`** — не нужно указывать версии каждой зависимости
- **Простое обновление**. Потребитель меняет версию импорта `BOM` и проверяет итоговый граф
- **Нет обязательного наследования** — в отличие от `parent`, `BOM` импортируется через `scope: import`

## Q14. (!) Что такое Gradle и чем он отличается от Maven?

**`Gradle`** — инструмент автоматизации сборки, где конфигурация описывается кодом на `Groovy` или `Kotlin` DSL, а не XML. Главная разница с `Maven` концептуальная: `Maven` декларативен и работает по фиксированному жизненному циклу, а `Gradle` строит **граф задач (DAG)**, который можно программировать. Отсюда и его сильные стороны — инкрементальная сборка, кэширование и гибкая кастомизация.

| Аспект | Maven | Gradle |
|--------|-------|--------|
| Конфигурация | XML (`pom.xml`) | `Groovy`/`Kotlin` DSL |
| Модель | Декларативная, фиксированный lifecycle | Программируемый DAG задач |
| Производительность | Зависит от плагинов. Доступно отдельное расширение Build Cache | `Daemon`, инкрементальная сборка, `build cache` |
| Гибкость | Convention over configuration | Произвольная логика в билд-скрипте |
| Кривая обучения | Проще для новичков | Сложнее, но мощнее |
| Расширяемость | Только через плагины | Плагины + inline-код в билд-скрипте |
| Использование | Энтерпрайз, `Spring Boot` starter | `Android`, `Spring` (сам фреймворк), `Kotlin` |

Пример проекта на Gradle 8.7 и JDK 21 с плагином [Spring Boot](../frameworks/spring/spring-boot-interview.md).

```kotlin
plugins {
    java
    id("org.springframework.boot") version "3.3.0"
    id("io.spring.dependency-management") version "1.1.5"
}

group = "com.example"
version = "1.0.0-SNAPSHOT"

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

tasks.test {
    useJUnitPlatform()
}
```

## Q15. (!) Из каких фаз состоит жизненный цикл сборки Gradle?

```mermaid
flowchart LR
    A["Gradle 9.x; ./gradlew hello --no-configuration-cache"]
    A --> B["settings.gradle.kts"]
    A --> C["build.gradle.kts: зарегистрированы hello и unused"]
```

Обычный жизненный цикл Gradle описывают тремя фазами. На повторном запуске Gradle может пропустить конфигурацию при попадании в Configuration Cache (Q31).

```mermaid
graph LR
    I[Initialization<br/>Определение проектов] --> C[Configuration<br/>Конфигурация задач]
    C --> E[Execution<br/>Выполнение задач]
```

1. **`Initialization`** — `Gradle` читает `settings.gradle(.kts)` и определяет, какие проекты участвуют в сборке (single- или multi-project)
2. **`Configuration`**: Gradle оценивает нужные проекты и строит граф задач для текущего запроса. Тело `tasks.register { ... }` выполняется, когда Gradle нужен объект задачи. Лениво зарегистрированная задача может остаться без реализации.
3. **`Execution`** — `Gradle` выполняет только запрошенные задачи (и их зависимости) в порядке, заданном DAG. Код внутри `doLast {}` / `doFirst {}` исполняется именно здесь

```kotlin
// Gradle 9.x. ./gradlew hello --no-configuration-cache
// Нет других обращений к объектам задач.
// settings.gradle.kts
rootProject.name = "my-project"

// build.gradle.kts
tasks.register("hello") {
    println("config hello")

    doLast {
        println("run hello")
    }
}
tasks.register("unused") {
    println("config unused")
    doLast { println("run unused") }
}
```

Сначала появится `config hello`, затем `run hello`. Задача `unused` остаётся зарегистрированной и сообщений не печатает. При попадании в configuration cache обычная конфигурация пропускается (Q31).

## Q16. В чём разница между Groovy DSL и Kotlin DSL в Gradle?

```text
Gradle 9.9.4, JDK 21. Два отдельных проекта с плагином java и mavenCentral().
build.gradle       dependencies { testImplementation 'org.junit.jupiter:junit-jupiter:5.10.2' }
build.gradle.kts   dependencies { testImplementation("org.junit.jupiter:junit-jupiter:5.10.2") }
В обоих скриптах заменяют testImplementation на testImplementaton и запускают help.
Одноимённых расширений и пользовательских методов нет.
```

Оба DSL описывают одну и ту же модель сборки, разница — в языке и его свойствах. Главный практический водораздел: **динамическая типизация Groovy против статической типизации Kotlin**, из которой вытекает почти всё остальное.

| Аспект | Groovy DSL (`.gradle`) | Kotlin DSL (`.gradle.kts`) |
|--------|----------------------|---------------------------|
| Типизация | Динамическая | Статическая |
| IDE-поддержка | Ограниченная | Полный автокомплит и рефакторинг |
| Синтаксис | Менее строгий, скобки необязательны | Строгий, стандартный `Kotlin` |
| Компиляция скриптов | Groovy | Kotlin. Время зависит от скриптов и состояния кэшей |
| Примеры проектов | Существующие и новые проекты | Новые проекты, рекомендация `Gradle` |

С опечаткой `testImplementaton` компилятор Kotlin DSL сообщит о неразрешённой ссылке. В Groovy DSL ошибка появится при выполнении блока `dependencies` во время конфигурации, когда Gradle не найдёт такой метод. В обоих случаях до выполнения `help` дело не дойдёт.

Ниже обе исправленные сборки запускают тесты Jupiter. Для стандартной задачи `test` в Gradle 9 явно добавьте в тестовый runtime совместимый launcher. В Gradle 8 его отсутствие мог скрывать сам дистрибутив.

```groovy
// Groovy DSL: build.gradle
plugins {
    id 'java'
}

repositories { mavenCentral() }

dependencies {
    implementation 'com.google.guava:guava:33.1.0-jre'
    testImplementation 'org.junit.jupiter:junit-jupiter:5.10.2'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher:1.10.2'
}

test {
    useJUnitPlatform()
}
```

```kotlin
// Kotlin DSL: build.gradle.kts
plugins {
    java
}

repositories { mavenCentral() }

dependencies {
    implementation("com.google.guava:guava:33.1.0-jre")
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.10.2")
}

tasks.test {
    useJUnitPlatform()
}
```

С Gradle 8.2 Kotlin DSL выбирается по умолчанию в `gradle init`, когда доступны оба DSL. Статический анализ скриптов даёт IDE информацию для автодополнения и рефакторинга.

## Q17. Какова структура файлов Gradle-проекта?

Gradle-проект собирается из нескольких служебных файлов, у каждого своя роль: `settings.gradle.kts` отвечает за состав модулей, `build.gradle.kts` — за саму сборку, а `gradle/` хранит wrapper и version catalog. Ниже типовая раскладка.

```
my-project/
├── settings.gradle.kts
├── build.gradle.kts
├── gradle.properties
├── gradle/
│   ├── wrapper/
│   │   ├── gradle-wrapper.jar
│   │   └── gradle-wrapper.properties
│   └── libs.versions.toml
├── gradlew
├── gradlew.bat
├── buildSrc/
│   ├── build.gradle.kts
│   └── src/main/kotlin/
└── modules/
    ├── domain/
    │   └── build.gradle.kts
    └── app/
        └── build.gradle.kts
```

| Файл | Назначение |
|------|-----------|
| `settings.gradle.kts` | Определяет проекты, читается первым (фаза `Initialization`) |
| `build.gradle.kts` | Билд-скрипт: плагины, зависимости, задачи |
| `gradle.properties` | Свойства: `org.gradle.daemon=true`, `org.gradle.parallel=true` |
| `libs.versions.toml` | `Version Catalog` — централизованное управление версиями |
| `buildSrc/` | Собственные плагины и переиспользуемая логика сборки |

## Q18. (!) Что такое задача (task) в Gradle и как её создать?

```kotlin
// Gradle 9.x, чистый проект. Команда ./gradlew report.
val prepare = tasks.register("prepare") { doLast { println("prepare") } }
val verify = tasks.register("verify") { doLast { println("verify") } }
val cleanup = tasks.register("cleanup") { doLast { println("cleanup") } }
tasks.register("report") {
    dependsOn(prepare)
    mustRunAfter(verify)
    finalizedBy(cleanup)
    doLast { println("report") }
}
```

Задача представляет единицу работы Gradle, например компиляцию, запуск тестов или копирование. `dependsOn` добавляет в граф необходимую задачу, `finalizedBy` добавляет завершающую, а `mustRunAfter` задаёт порядок, если обе задачи уже попали в граф.

Команда `tasks.register(...)` регистрирует задачу лениво. Gradle конфигурирует её при реализации, например когда планирует выполнение или получает объект через `TaskProvider.get()`. `tasks.create` создаёт объект сразу.

```kotlin
// Создание простой задачи
tasks.register("greet") {
    group = "custom"
    description = "Prints a greeting"

    doLast {
        println("Hello, Gradle!")
    }
}

// Задача с зависимостью
tasks.register("deploy") {
    dependsOn("build")

    doLast {
        println("Deploying...")
    }
}

// Typed task — копирование файлов
tasks.register<Copy>("copyDocs") {
    from("src/docs")
    into("build/docs")
    include("**/*.md")
}

// Задача с входами/выходами (для инкрементальности)
tasks.register("generateConfig") {
    val env = providers.gradleProperty("env").orElse("dev")
    val output = layout.buildDirectory.file("config.yml")
    inputs.property("env", env)
    outputs.file(output)
    doLast {
        val file = output.get().asFile
        file.parentFile.mkdirs()
        file.writeText("environment: "+env.get())
    }
}
```

Сообщения идут в порядке `prepare → report → cleanup`. `verify` в граф не попадает.

Lifecycle-задачи (`build`, `check`, `assemble`) сами по себе ничего не делают — это «зонтики», которые через `dependsOn` **агрегируют** реальные задачи. Например, `build` тянет за собой `assemble` + `check`:

```bash
# Показать все доступные задачи
./gradlew tasks

# Показать DAG задачи
./gradlew build --dry-run

# Запуск с подробным выводом
./gradlew build --info
```

## Q19. Как работают плагины в Gradle?

Плагин добавляет в сборку задачи, конфигурации и соглашения. Gradle также компилирует precompiled script plugins в классы (Q26).

1. **Script plugins** — подключаемые `.gradle(.kts)` файлы (через `apply(from = ...)`); подходят для простой локальной логики
2. **Binary plugins** — скомпилированные классы из репозитория (подключаются в блоке `plugins {}` по id); это основной способ — так распространяются `java`, `org.springframework.boot` и др.

```kotlin
// build.gradle.kts
plugins {
    application
    id("com.github.ben-manes.versions") version "0.51.0"
}
apply(from = "custom-checks.gradle.kts")
```

Что делает плагин при применении:
- Добавляет **задачи** (например, `java` plugin добавляет `compileJava`, `test`, `jar`)
- Создаёт **конфигурации зависимостей** (`implementation`, `testImplementation`)
- Настраивает **conventions** (стандартная структура каталогов)
- Добавляет **extensions** (DSL-блоки для настройки)

Часто используемые плагины:

| Плагин | Назначение |
|--------|-----------|
| `java` | Компиляция `Java`, запуск тестов |
| `java-library` | То же + `api` конфигурация для библиотек |
| `application` | Запуск приложений, создание дистрибутивов |
| `org.springframework.boot` | Упаковка `Spring Boot` fat JAR |
| `io.spring.dependency-management` | Импорт `Maven BOM` в `Gradle` |
| `jacoco` | Покрытие кода тестами |
| `com.google.cloud.tools.jib` | Контейнеризация без `Docker` daemon |

## Q20. Что такое Gradle Wrapper и зачем он нужен?

Gradle Wrapper запускает версию из `gradle-wrapper.properties` и скачивает дистрибутив, если его ещё нет. Версии JDK и плагинов фиксируют отдельно.

```properties
# gradle/wrapper/gradle-wrapper.properties
distributionBase=GRADLE_USER_HOME
distributionPath=wrapper/dists
distributionUrl=https\://services.gradle.org/distributions/gradle-8.7-bin.zip
zipStoreBase=GRADLE_USER_HOME
zipStorePath=wrapper/dists
```

```bash
# Всегда используйте wrapper вместо глобального gradle
./gradlew build          # вместо gradle build

# Обновить версию Gradle
./gradlew wrapper --gradle-version 8.7

# Проверить версию
./gradlew --version
```

При обновлении Wrapper первый запуск задачи меняет версию дистрибутива. Повторный запуск под новой версией обновляет остальные файлы. Wrapper **коммитится целиком** в репозиторий (включая `gradle-wrapper.jar`). Это позволяет собирать проект на CI без предустановленного Gradle. [Интеграция в CI/CD](../cicd/pipeline-design-interview.md).

## Q21. (!) Какие конфигурации зависимостей есть в Gradle?

```text
Gradle 9.x. Модуль lib использует java-library, app зависит от project(":lib").
Публичная сигнатура lib: ImmutableList<String> names(). App вызывает names()
и использует возвращаемый тип. Guava нужна и во время выполнения.
App сам Guava не объявляет. В lib сейчас implementation("com.google.guava:guava:33.1.0-jre").
```

Конфигурации Gradle могут служить для объявления зависимостей (`implementation`), разрешения графа (`compileClasspath`, `runtimeClasspath`) и экспорта вариантов для потребителей (`apiElements`, `runtimeElements`). Maven scope сопоставим с частью этой модели. В Java Library Plugin `implementation` видна потребителю в runtime classpath, её нет в compile classpath. `api` нужна, если потребитель компилируется с типами из зависимости и использует её во время выполнения.

| Конфигурация | Compile classpath | Runtime classpath | Попадает в API потребителей |
|-------------|:-:|:-:|:-:|
| `api` | + | + | Да (только `java-library`) |
| `implementation` | + | + | Нет |
| `compileOnlyApi` | + | - | Да, только при компиляции |
| `compileOnly` | + | - | Нет |
| `runtimeOnly` | - | + | Нет |
| `testImplementation` | + (tests) | + (tests) | Нет |
| `testCompileOnly` | + (tests) | - | Нет |
| `testRuntimeOnly` | - | + (tests) | Нет |
| `annotationProcessor` | Annotation processing | - | Нет |

```kotlin
dependencies {
    // java-library: Guava используется в сигнатурах этой библиотеки
    api("com.google.guava:guava:33.1.0-jre")

    // implementation доступна потребителю в runtime, её нет в его compile classpath
    implementation("org.springframework.boot:spring-boot-starter-web")

    // compileOnly — нужно только при компиляции (Lombok, Servlet API)
    compileOnly("org.projectlombok:lombok:1.18.32")
    annotationProcessor("org.projectlombok:lombok:1.18.32")

    // runtimeOnly — нужно только при запуске (JDBC-драйвер)
    runtimeOnly("org.postgresql:postgresql:42.7.3")

    // testImplementation — зависимости тестов
    testImplementation("org.springframework.boot:spring-boot-starter-test")
}
```

## Q22. Как исключить транзитивные зависимости в Gradle?

```kotlin
// Gradle 9.x, Java plugin, граф runtimeClasspath для фиктивных координат:
// demo:a:1.0 -> demo:common:1.0
// demo:b:1.0 -> demo:common:1.0
dependencies {
    implementation("demo:a:1.0") {
        exclude(group = "demo", module = "common")
    }
    implementation("demo:b:1.0")
}
```

Исключить транзитивную зависимость нужно, когда она конфликтует, дублирует функциональность или тянет лишнее (классика — заменить встроенный Tomcat на Jetty). В `Gradle` для этого есть три уровня: точечный `exclude` для одной зависимости, полное отключение транзитивности (`isTransitive = false`) и глобальное правило на все конфигурации. Отдельно — `resolutionStrategy.force` для принудительной версии при конфликте.

```kotlin
dependencies {
    // Исключение конкретной транзитивной зависимости
    implementation("org.springframework.boot:spring-boot-starter-web") {
        exclude(group = "org.springframework.boot", module = "spring-boot-starter-tomcat")
    }

    // Отключение всех транзитивных зависимостей
    implementation("com.example:some-lib:1.0") {
        isTransitive = false
    }
}

// Глобальное исключение для всех конфигураций
configurations.all {
    exclude(group = "commons-logging", module = "commons-logging")
}

// Принудительная версия зависимости
configurations.all {
    resolutionStrategy {
        force("com.google.guava:guava:33.1.0-jre")
    }
}
```

В этом сценарии `common` остаётся доступной через `b`. Чтобы исключить её из графа, устраните все пути либо задайте исключение на нужной конфигурации. Правило `force` меняет версию выбранной зависимости.

Полезные команды для отладки зависимостей:

```bash
# Дерево зависимостей
./gradlew dependencies

# Только runtimeClasspath
./gradlew dependencies --configuration runtimeClasspath

# Причина выбора конкретной версии
./gradlew dependencyInsight --dependency guava --configuration compileClasspath
```

## Q23. (!) Что такое Gradle Daemon и зачем он нужен?

```text
Gradle 9.x. Два последовательных вызова ./gradlew help. Совпадают JDK,
версия Gradle, JVM-аргументы и GRADLE_USER_HOME. Daemon разрешён,
между вызовами процесс не завершался. Build Cache и Configuration Cache выключены.
```

```mermaid
flowchart LR
    A["Первый вызов ./gradlew help"]
    B["Второй вызов ./gradlew help"]
    C["Те же Gradle, JDK, JVM-аргументы и GRADLE_USER_HOME"]
    D["Daemon разрешён, оба кэша, build и configuration, отключены"]
    A --> B
    C --> B
    D --> B
```

Gradle Daemon обслуживает несколько запусков в долгоживущем JVM-процессе. Повторное использование совместимого процесса экономит время запуска и прогрева.

- **Прогретый JIT-компилятор** — горячий код `Gradle` уже скомпилирован в машинный, повторно греть не нужно
- **Кэши в памяти**. Daemon переиспользует часть данных о сборке и файловой системе. Пропуск вычисления графа требует попадания в configuration cache
- **Нет холодного старта JVM** — пропускается дорогая инициализация виртуальной машины

```mermaid
graph TD
    U1["./gradlew build<br/>(1-й запуск)"] --> D["Gradle Daemon<br/>(JVM процесс)"]
    U2["./gradlew test<br/>(2-й запуск)"] --> D
    U3["./gradlew check<br/>(3-й запуск)"] --> D
    D --> C["Прогретая JVM и данные в памяти"]
```

Настройки в `gradle.properties`:

```properties
# Включить Daemon (по умолчанию включен с Gradle 3.0)
org.gradle.daemon=true

# Время жизни неактивного Daemon (по умолчанию 3 часа)
org.gradle.daemon.idletimeout=10800000

# Память для Daemon
org.gradle.jvmargs=-Xmx2g -XX:+UseG1GC
```

```bash
# Статус Daemon
./gradlew --status

# Остановить daemon-процессы этой версии Gradle
./gradlew --stop

# Запуск без Daemon (для CI)
./gradlew build --no-daemon
```

В одноразовом CI-контейнере повторного запуска может не быть. Сравните время и память в своей среде. При `--no-daemon` Gradle иногда запускает одноразовый JVM-процесс для заданных JVM-аргументов и завершает его после сборки.

## Q24. (!) Как работает Build Cache в Gradle?

```bash
# Запуск в checkout B. Gradle 9.x, Java plugin, исходники существуют.
# Ключ совпадает с доступной записью из checkout A. Локальных outputs нет.
./gradlew :compileJava --build-cache --no-configuration-cache
```

```mermaid
flowchart LR
    A["Gradle 9.x; checkout A; :compileJava выполнена с --build-cache"]
    B["Checkout B; тот же ключ :compileJava; build/ отсутствует"]
    C["Общий Build Cache содержит запись задачи; Configuration Cache выключен"]
    A --> B
    C --> B
```

**`Build Cache`** хранит **результаты выполнения задач** под ключом, вычисленным из их входов. Если задача с теми же входами уже выполнялась — `Gradle` не запускает её заново, а достаёт готовый результат из кэша.

Проверка `UP-TO-DATE` сравнивает текущее состояние объявленных входов и выходов с локальной историей задачи. Build Cache восстанавливает результаты по ключу даже в чистом checkout. Общий удалённый кэш позволяет взять результаты сборки коллеги или CI.

```mermaid
graph LR
    T["Task: compileJava"] --> H["Compute cache key<br/>(входы и реализация задачи)"]
    H --> C{"Есть в кэше?"}
    C -->|Да| R["Извлечь результат<br/>из кэша"]
    C -->|Нет| E["Выполнить задачу"]
    E --> S["Сохранить результат<br/>в кэш"]
```

В checkout B задача получает `FROM-CACHE`. Статус `UP-TO-DATE` потребовал бы подходящих локальных outputs и истории выполнения.

Типы кэша:
- **Локальный**: используется по умолчанию после включения Build Cache. Сам Build Cache по умолчанию выключен
- **Удалённый** (HTTP-сервер, `Gradle Enterprise`) — общий между разработчиками и CI

```properties
# gradle.properties
org.gradle.caching=true
```

```kotlin
// settings.gradle.kts — настройка удалённого кэша
buildCache {
    local {
        isEnabled = true
        directory = file("${rootDir}/.gradle/build-cache")
    }
    remote<HttpBuildCache> {
        url = uri("https://cache.example.com/cache/")
        isPush = System.getenv("CI") != null  // push только с CI
    }
}
```

Для корректной работы кэша задача должна объявлять **inputs** (исходники, свойства) и **outputs** (результаты). Задача должна поддерживать кэширование, например через `@CacheableTask`. `compileJava` и `test` поддерживают его. `jar` по умолчанию в Build Cache не сохраняется.

```bash
# Сборка с кэшированием
./gradlew build --build-cache

# Показать, какие задачи взяты из кэша
./gradlew build --build-cache --info | grep "FROM-CACHE"
```

## Q25. (!) Что такое Version Catalogs в Gradle?

```text
Gradle 9.x. libs.versions.toml задаёт для demo:codec версию 1.0.
На runtimeClasspath библиотека подключена через alias из каталога, и другая
зависимость запрашивает demo:codec:2.0. Других запросов codec нет.
Доступны POM и JAR обеих версий и все остальные зависимости графа.
Стандартное разрешение конфликтов без failOnVersionConflict(), strict constraints,
force, locks и подстановок. Обе версии совместимы с атрибутами потребителя.
```

**`Version Catalogs`** (с `Gradle 7.0+`, стабильно с `7.4+`) — единый TOML-файл (`gradle/libs.versions.toml`), где собраны версии, библиотеки, бандлы и плагины всего проекта. Решает типичную боль multi-module сборок: когда версия одной библиотеки прописана в десятке `build.gradle` и при обновлении часть мест забывают. Каталог делает источник версий одним, а доступ к зависимостям — типобезопасным (`libs.spring.boot.starter.web` с автодополнением). Заменяет старые подходы — `ext`-блоки и константы в `buildSrc`.

```toml
# gradle/libs.versions.toml
[versions]
spring-boot = "3.3.0"
junit = "5.10.2"
lombok = "1.18.32"
jackson = "2.17.0"
testcontainers = "1.19.8"

[libraries]
spring-boot-starter-web = { module = "org.springframework.boot:spring-boot-starter-web", version.ref = "spring-boot" }
spring-boot-starter-test = { module = "org.springframework.boot:spring-boot-starter-test", version.ref = "spring-boot" }
junit-jupiter = { module = "org.junit.jupiter:junit-jupiter", version.ref = "junit" }
lombok = { module = "org.projectlombok:lombok", version.ref = "lombok" }
jackson-databind = { module = "com.fasterxml.jackson.core:jackson-databind", version.ref = "jackson" }
testcontainers-postgresql = { module = "org.testcontainers:postgresql", version.ref = "testcontainers" }

[bundles]
testing = ["junit-jupiter", "spring-boot-starter-test"]
testcontainers = ["testcontainers-postgresql"]

[plugins]
spring-boot = { id = "org.springframework.boot", version.ref = "spring-boot" }
```

Использование в `build.gradle.kts`:

```kotlin
plugins {
    java
    alias(libs.plugins.spring.boot)
}

dependencies {
    implementation(libs.spring.boot.starter.web)
    implementation(libs.jackson.databind)
    compileOnly(libs.lombok)

    // Bundle — группа зависимостей
    testImplementation(libs.bundles.testing)
}
```

Вернёмся к `demo:codec`. В секции `[versions]` можно записать `codec = "1.0"`, а в `[libraries]` указать `codec = { module = "demo:codec", version.ref = "codec" }`. Тогда `implementation(libs.codec)` запрашивает `1.0`. Группу алиасов из `[bundles]` подключают одним вызовом, как `libs.bundles.testing` выше.

Проверьте `./gradlew dependencyInsight --dependency demo:codec --configuration runtimeClasspath`. При двух обычных запросах отчёт покажет переход `1.0 -> 2.0` из-за конфликта версий. TOML сохранит `1.0`. Если метаданные `2.0` доступны, но её JAR отсутствует, отчёт о графе ещё не гарантирует успех задачи, которой нужен файл. Получение JAR завершится ошибкой без автоматического отката к `1.0`.

Преимущества:
- **Типобезопасный доступ** — IDE автодополняет `libs.spring.boot.starter.web`
- **Общие объявления** для модулей. Каталог запрашивает версии, итог определяет разрешение зависимостей. Для управления графом используют platforms и constraints
- **Bundles** — группировка часто используемых зависимостей
- **Шаринг** между модулями в multi-module проекте

## Q26. Что такое Convention Plugins в Gradle?

```text
Gradle 8.7, модули :modules:domain и :modules:app. Оба используют JDK 21 и JaCoCo.
Только app собирает Spring Boot приложение. domain собирается как Java-библиотека.
Изменение общей настройки тестов должно применяться к обоим модулям.
```

**Convention plugins** — это ваши собственные плагины (в `buildSrc/` или `build-logic/`), в которые вынесена повторяющаяся конфигурация сборки. Идея простая: вместо того чтобы копировать настройку компилятора, репозиториев и code quality в каждый `build.gradle.kts`, вы один раз описываете «соглашение» как плагин и подключаете его строкой `id("java-conventions")`. Это рекомендуемый `Gradle` способ DRY-конфигурации — современная замена `allprojects`/`subprojects`.

```
buildSrc/
├── build.gradle.kts
└── src/main/kotlin/
    ├── java-conventions.gradle.kts
    └── spring-app-conventions.gradle.kts
```

```kotlin
// buildSrc/build.gradle.kts
plugins { `kotlin-dsl` }
repositories { gradlePluginPortal(); mavenCentral() }
dependencies {
    implementation("org.springframework.boot:org.springframework.boot.gradle.plugin:3.3.0")
    implementation("io.spring.dependency-management:io.spring.dependency-management.gradle.plugin:1.1.5")
}
```

```kotlin
// buildSrc/src/main/kotlin/java-conventions.gradle.kts
plugins {
    `java-library`
    jacoco
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

repositories {
    mavenCentral()
}

tasks.test {
    useJUnitPlatform()
}

tasks.jacocoTestReport {
    reports {
        xml.required.set(true)
    }
}
```

```kotlin
// buildSrc/src/main/kotlin/spring-app-conventions.gradle.kts
plugins {
    id("java-conventions")
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}
```

Применение в модуле:

```kotlin
// modules/app/build.gradle.kts
plugins {
    id("spring-app-conventions")  // вся конфигурация в одной строке
}

dependencies {
    implementation(project(":modules:domain"))
    implementation("org.springframework.boot:spring-boot-starter-web")
}
```

Преимущества перед `allprojects` / `subprojects`:
- **Композируемость** — модуль подключает только нужные convention plugins
- **Явное применение**: изменение действует на проекты, которые применяют плагин прямо или через другую конвенцию
- **Testability** — convention plugins можно тестировать

## Q27. (!) Как организовать multi-module проект в Gradle?

```text
Gradle 8.7, Java 21. :modules:persistence применяет java-library, а
:modules:app зависит от persistence. Публичная сигнатура persistence возвращает
тип из :modules:domain. Код app использует этот тип, прямой зависимости app
от domain нет. domain нужен и при компиляции app, и во время выполнения.
Собирать :modules:domain нужно из исходников этого checkout. Публиковать domain
для сборки нельзя, правил подстановки модульных координат на проект нет.
```

Состав модулей объявляется один раз в `settings.gradle.kts` через `include(...)`, а каждый модуль получает свой `build.gradle.kts`. Связи между модулями задают через `project(":path")`, а общую конфигурацию выносят в convention plugins (Q26). Строка с GAV запрашивает опубликованный модуль. Maven Local может вернуть заранее опубликованный JAR, а для сборки исходников соседнего проекта используйте проектную зависимость. [Типы зависимостей Gradle](https://docs.gradle.org/current/userguide/declaring_dependencies_basics.html) Ключевой выбор при связывании — `api` против `implementation` (Q21): `api` пробрасывает зависимость дальше по графу, `implementation` инкапсулирует её.

```kotlin
// settings.gradle.kts
rootProject.name = "my-project"

include(
    "modules:domain",
    "modules:persistence",
    "modules:app"
)
```

```kotlin
// modules/domain/build.gradle.kts
plugins {
    id("java-conventions")
}

// Чистый домен — без Spring, без инфраструктуры
dependencies {
    // только стандартные Java-библиотеки
}
```

```kotlin
// modules/persistence/build.gradle.kts
plugins {
    id("java-conventions")
}

dependencies {
    api(project(":modules:domain"))
    implementation("org.springframework.boot:spring-boot-starter-data-jdbc:3.3.0")
    runtimeOnly("org.postgresql:postgresql:42.7.3")
}
```

```kotlin
// modules/app/build.gradle.kts
plugins {
    id("spring-app-conventions")
}

dependencies {
    implementation(project(":modules:persistence"))
    implementation("org.springframework.boot:spring-boot-starter-web")
}
```

Ключевые настройки для multi-module:

```properties
# gradle.properties
# Параллельная сборка модулей
org.gradle.parallel=true

# Configuration on demand: инкубационный режим для развязанных проектов
org.gradle.configureondemand=true
```

```bash
# Собрать один модуль
./gradlew :modules:app:build

# Собрать все модули
./gradlew build

# Запустить тесты только в одном модуле
./gradlew :modules:domain:test
```

## Q28. (!) Сравните Gradle и Maven: когда что выбрать?

```text
Проект A: один JVM-модуль, стандартные плагины, Maven в CI, сборка укладывается в бюджет.
Проект B: Android Gradle Plugin обязателен, 25 модулей, несколько общих правил сборки.
Для B измеряют clean build, повторный запуск и восстановление на чистом агенте.
```

Оцените обязательные плагины, длительность характерных сборок, стоимость миграции и простоту сопровождения. Для стандартной JVM-сборки подходят оба инструмента.

### Выбирайте Maven, если:
- Команда привыкла к `Maven` и нет причин мигрировать
- Проект простой, стандартный (микросервис с [Spring Boot](../frameworks/spring/spring-boot-interview.md))
- Команде подходит фиксированный lifecycle и настройка через POM
- Корпоративные инструменты проекта уже поддерживают нужные плагины Maven

### Выбирайте Gradle, если:
- Проект большой, multi-module, скорость сборки критична
- Нужна гибкая кастомизация процесса сборки
- Проект использует Android Gradle Plugin или другую экосистему, ориентированную на Gradle
- Команда готова инвестировать время в изучение `Gradle`
- Нужен `build cache` для ускорения CI

### Сравнение производительности

Измеряйте одинаковый набор действий в чистой и повторной сборках. Отдельно измеряйте восстановление кэша при пустом рабочем каталоге. У Maven инкрементальное поведение зависит от плагинов, а для переиспользования результатов есть [Maven Build Cache Extension](https://maven.apache.org/extensions/maven-build-cache-extension/concepts.html). Maven Daemon (`mvnd`) распространяется отдельно. В Gradle встроены проверка `UP-TO-DATE`, Build Cache, Configuration Cache и daemon. Параллелизм Maven reactor (`-T`) и Gradle (`--parallel`) ограничивают граф зависимостей и возможности плагинов.

## Q29. Как мигрировать проект с Maven на Gradle?

```text
Отдельная рабочая копия проекта Maven 3.x. В корневом POM перечислены app и lib.
У app есть provided Servlet API, профиль ci и execution Failsafe в verify.
Цель миграции на Gradle 9.x: сохранить classpath, интеграционные тесты и публикацию.
```

Миграция делается в два этапа: автоматическая конвертация структуры командой `gradle init`, а затем ручная доводка того, что инструмент перенести не может (специфичные плагины, профили). Полностью автоматической миграции не бывает — рассчитывайте на ручную работу.

`Gradle` умеет сгенерировать стартовый билд из существующего `pom.xml`:

```bash
# В отдельной копии проекта с pom.xml
gradle init --type pom
```

Эта команда:
- Создаёт `build.gradle(.kts)` на основе `pom.xml`
- Переносит известные элементы модели. Итоговые графы и classpath требуют сверки
- Создаёт `settings.gradle(.kts)` для multi-module проектов
- Генерирует `Gradle Wrapper`

Маппинг scope `Maven` → конфигурации `Gradle`:

| Maven scope | Gradle конфигурация |
|-------------|-------------------|
| `compile` | `implementation` (или `api` для библиотек) |
| `provided` | Обычно `compileOnly`. Отдельно проверьте API потребителей и test classpath |
| `runtime` | `runtimeOnly` |
| `test` | `testImplementation` |
| `system` | `files(...)` или `fileTree(...)` |

Что нужно сделать вручную:
- Заменить `maven-specific` плагины на `Gradle`-аналоги
- Настроить `buildSrc` / convention plugins для DRY
- Перевести профили `Maven` на conditional logic или `Gradle` properties
- При необходимости вынести декларации в `libs.versions.toml`
- Сравнить effective POM, classpath, набор тестов и публикуемые артефакты

## Q30. Как ускорить сборку в Gradle и Maven?

```text
CI выполняет один и тот же Gradle build из чистого checkout и тратит 75 с на :compileJava.
JDK, исходники и ключ задачи совпадают, локальных outputs на агенте нет.
В Maven reactor нужно собрать app и его зависимости. Граф: app -> lib, tools независим.
Итоговый прогон тестов обязателен для обеих сборок.
```

Базовый принцип ускорения один для обоих инструментов: **делать меньше работы и распараллеливать оставшееся**. На практике это три рычага — параллелизм (сборка модулей и тестов в несколько потоков), переиспользование результатов (кэши, инкрементальная сборка) и отсечение лишнего (пропуск тестов на промежуточных шагах, минимум плагинов). Ниже — конкретные настройки.

### Gradle

```properties
# gradle.properties

# Параллельная сборка модулей
org.gradle.parallel=true

# Включить build cache
org.gradle.caching=true

# Размер heap подбирают по измерениям
org.gradle.jvmargs=-Xmx4g -XX:+UseG1GC -XX:+HeapDumpOnOutOfMemoryError

# Configuration Cache для совместимых задач и плагинов
org.gradle.configuration-cache=true

# Configuration on demand
org.gradle.configureondemand=true
```

```bash
# Упаковка в стандартном Java-проекте без запуска check
./gradlew assemble

# Параллелизм задач. Число JVM для одной задачи Test задаётся maxParallelForks.
./gradlew test --parallel

# Continuous build — пересобирает при изменении файлов
./gradlew build --continuous
```

### Maven

```bash
# Параллельная сборка (4 потока)
mvn -T 4 clean install

# По числу ядер
mvn -T 1C clean install

# Пропуск тестов
mvn clean package -DskipTests

# Offline (без проверки обновлений)
mvn clean package -o

# Выбрать модуль и его зависимости в reactor (Maven 3.x)
mvn clean install -pl module-name -am
```

Общие рекомендации:
- Используйте [Docker layer caching](docker-interview.md) для зависимостей в CI
- Настройте корпоративный `Nexus`/`Artifactory` как зеркало Maven Central
- Минимизируйте число плагинов, выполняемых на каждой сборке
- В CI используйте `build cache` (`Gradle`) или кэш `~/.m2` между пайплайнами
- Измерьте время конфигурации, задач и разрешения зависимостей. Для локального отчёта Gradle есть `--profile`. `mvn -X` показывает диагностику сборки

---

## Q31. (!) Gradle Configuration Cache — что это и как включить?

```text
Gradle 9.x, совместимые плагины. Из одного каталога дважды запускают
./gradlew compileJava --configuration-cache --no-build-cache. Между запусками
удаляют только build/classes, входы конфигурации и Java-исходники неизменны.
```

Configuration Cache сохраняет граф задач с настройками и связями. Возможность появилась в Gradle 6.6 и стала стабильной в 8.1. При попадании в кэш Gradle восстанавливает граф и переходит к выполнению. Build Cache отвечает за результаты отдельных задач (Q24).

### Что кэшируется

Запись содержит набор задач, их конфигурацию и связи. Она относится к запросу задач и учитывает входы конфигурации, включая build-скрипты и прочитанные при конфигурации свойства. При попадании Gradle восстанавливает граф. Задачи затем могут выполниться, оказаться `UP-TO-DATE` или восстановить outputs из отдельного Build Cache.

### Как включить

```properties
# gradle.properties
org.gradle.configuration-cache=true

# Предупреждать вместо ошибки при нарушениях (период миграции)
org.gradle.configuration-cache-problems=warn
```

Или в командной строке:

```bash
./gradlew build --configuration-cache
./gradlew build --configuration-cache-problems=warn
```

### Ограничения и требования

Configuration Cache накладывает строгие требования на задачи:
- Задачи не должны обращаться к `Project` во время выполнения (только во время конфигурации)
- Нельзя хранить `Project` в полях задач
- Внешние инструменты (некоторые старые плагины) могут быть несовместимы

```kotlin
// Нарушение — Project в execution-фазе
tasks.register("myTask") {
    doLast {
        project.file("...") // ОШИБКА: project недоступен во время execution
    }
}

// Корректно
tasks.register("myTask") {
    val outputFile = project.file("output.txt") // captured at configuration time
    doLast {
        outputFile.writeText("done")
    }
}
```

В сценарии выше Gradle может повторно использовать конфигурацию. `compileJava` при отсутствующих классах и выключенном Build Cache должна восстановить результаты выполнением задачи.

### Прирост скорости

Выигрыш измеряют повторным запуском тех же задач. Он зависит от стоимости конфигурации, валидности записи и стоимости восстановления.

---

## Q32. Dependency Locking в Gradle — зачем и как использовать?

```text
Gradle Wrapper запускает Gradle 9.9.4. В :app включён dependency locking.
Запрос example.training:library:1.+. В репозитории доступны версии 1.2.3 и 1.3.0.
В app/gradle.lockfile есть строка example.training:library:1.2.3=runtimeClasspath.
Граф совместим с этой записью, других ограничений на версию нет.
Из корня запускают ./gradlew :app:dependencies --configuration runtimeClasspath
Это обычное разрешение с существующим lockfile без --write-locks и --update-locks.
```

Dependency Locking сохраняет выбранные версии для разрешённых конфигураций, где он включён. Разработчики коммитят lock-файл, чтобы следующая сборка с тем же графом разрешала те же версии. Изменения разрешённых версий видны при обновлении файла.

### Проблема

Динамические версии зависимостей (`1.+`, `latest.release`) или диапазоны версий приводят к недетерминированным сборкам: разные разработчики/CI получают разные версии.

```kotlin
// Динамическая версия — опасно!
implementation("com.example:library:1.+")
```

### Dependency Locking

Gradle может зафиксировать (`lock`) точные версии всех разрешённых зависимостей в lock-файле. Lock-файл коммитится в репозиторий.

**Включение лока для конфигурации:**

```kotlin
// build.gradle.kts
dependencyLocking {
    lockAllConfigurations()
}
```

**Создание/обновление lock-файлов:**

```bash
# Записать lock state разрешённых конфигураций текущего проекта
./gradlew dependencies --write-locks

# Обновить конкретную зависимость
./gradlew dependencies --update-locks com.example:library
```

**Структура lock-файла** (`gradle.lockfile`):

```
# This is a Gradle generated file for dependency locking.
com.example:library:1.2.3=compileClasspath,runtimeClasspath
org.springframework:spring-core:6.1.0=compileClasspath,runtimeClasspath
```

**Верификация при сборке:**

```bash
./gradlew build  # автоматически проверяет lock-файл
```

Gradle применяет версии из lock state как строгие ограничения. Если граф несовместим с зафиксированным состоянием, разрешение завершается ошибкой. В команде из условия `runtimeClasspath` выбирает 1.2.3, а файл блокировки остаётся прежним.

`--update-locks group:module` снимает прежнюю блокировку с выбранных модулей и записывает обновлённое состояние. При переопределении графа могут измениться и связанные транзитивные зависимости. `--write-locks` разрешает граф без прежних ограничений lock state и перезаписывает состояние реально разрешённых конфигураций. Если в примере добавить только `--write-locks` и репозиторий при новом разрешении отдаёт свежие метаданные с обеими версиями, `runtimeClasspath` выберет 1.3.0 и запишет её. Команда вызывает отчёт только для `runtimeClasspath` проекта `:app`. [Gradle Dependency Locking](https://docs.gradle.org/current/userguide/dependency_locking.html) · [DefaultDependencyLockingProvider 9.9.4](https://github.com/gradle/gradle/blob/v9.9.4/platforms/software/dependency-management/src/main/java/org/gradle/internal/locking/DefaultDependencyLockingProvider.java#L1029-L1077)

### Когда использовать

- Воспроизводимые production-сборки
- Аудит изменений зависимостей через diff lock-файла в PR
- Сборки в изолированных средах (air-gapped CI)

**Отличие от Maven.** Maven допускает диапазоны версий. `dependencyManagement` и Maven Enforcer централизуют ограничения и проверяют выбранный граф, но автоматически сохранённого lock state транзитивных версий в Maven Core нет. Gradle locking фиксирует версию, а проверка содержимого артефакта относится к Dependency Verification (Q38).

---

## Q33. Gradle Composite Builds — чем отличаются от multi-project?

```text
Gradle 9.x. my-app и ../my-library запускаются отдельно и имеют собственные settings.
my-app зависит от example.training:client:1.0. Группа included build example.training,
имя корневого проекта my-library, опубликованный artifactId client.
Нужно подхватить локальный исходный код, сохранив опубликованные координаты.
```

Разница в одной фразе: **multi-project — это один build из нескольких модулей, composite — несколько независимых build-ов, объединённых на время сборки**. В multi-project все модули живут под общим `settings.gradle`; в composite каждый проект самостоятелен (со своим `settings.gradle`), и один проект подключает другой через `includeBuild`. Главный сценарий composite — разрабатывать библиотеку и приложение одновременно, без публикации библиотеки в Nexus между правками.

### Multi-project build

Все модули — части одного build, объявлены в `settings.gradle`:

```kotlin
// settings.gradle.kts
include(":core", ":api", ":service")
```

Модули собираются вместе, изменения в `:core` видны `:api`, если у неё объявлена зависимость от `:core`.

### Composite Build

Несколько **независимых** Gradle-проектов (со своими `settings.gradle`) объединяются в одну сборку. Чаще всего используется для разработки библиотек локально без публикации в Nexus.

```kotlin
// settings.gradle.kts главного проекта
includeBuild("../my-library") {
    dependencySubstitution {
        substitute(module("com.example:my-library"))
            .using(project(":"))
    }
}
```

На конфигурациях, где включена подстановка из composite, зависимость `com.example:my-library` разрешается из локального проекта `../my-library`. По умолчанию Gradle сопоставляет `project.group:project.name`. Явное правило полезно, если публикуемый artifactId отличается от имени проекта.

Для `example.training:client` в этой карточке автоматическое сопоставление по имени проекта не сработает. Настройте явную подстановку с `substitute(module("example.training:client")).using(project(":"))`.

### Сравнение

| Критерий | Multi-project | Composite Build |
|---|---|---|
| settings.gradle | один общий | каждый проект свой |
| Независимость сборки | нет | да |
| Замена библиотеки локальной | не применимо | да (substitution) |
| Типичный use case | монорепо | локальная разработка библиотеки |

### Практический пример

```text
# Структура
projects/
  my-app/       # основное приложение
    settings.gradle.kts  # includeBuild("../shared-lib")
  shared-lib/   # библиотека (отдельный gradle-проект)
    settings.gradle.kts
```

Разработчик изменяет `shared-lib`, и `my-app` немедленно подхватывает изменения без публикации в Nexus — Gradle строит единый граф задач.

---

## Q34. (!) Maven BOM: создание и использование

```text
У example.training:platform:1.0 есть managed записи module-a:1.0 и module-b:1.0.
Доступны сам BOM, POM и JAR module-a:1.0, module-a:2.0 и module-b:1.0.
Maven 3.x импортирует BOM и объявляет только module-a без версии.
Gradle использует стандартное разрешение конфликтов без failOnVersionConflict() и подстановок.
Gradle 9.x подключает platform и module-a, а в runtimeClasspath ещё запрошен module-a:2.0.
Между module-a и module-b нет зависимости. В Gradle нет strict constraints, force или locks.
```

BOM (Bill of Materials) публикует управляемые зависимости через `dependencyManagement` в проекте с `packaging=pom`.

Для входных данных выше Maven подставляет `1.0` в прямую зависимость. В Gradle обычное ограничение платформы допускает более высокую запрошенную версию `2.0`. В обоих графах `module-b` отсутствует, поскольку ни один путь его не запрашивает.

### Создание BOM

Дальше приведён отдельный пример `com.example:my-platform:1.0.0` без второго запроса версии.

```xml
<!-- my-platform/pom.xml -->
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>com.example</groupId>
    <artifactId>my-platform</artifactId>
    <version>1.0.0</version>
    <packaging>pom</packaging>

    <dependencyManagement>
        <dependencies>
            <!-- Версии всех управляемых зависимостей -->
            <dependency>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-dependencies</artifactId>
                <version>3.3.0</version>
                <type>pom</type>
                <scope>import</scope>
            </dependency>
            <dependency>
                <groupId>com.example</groupId>
                <artifactId>module-a</artifactId>
                <version>${project.version}</version>
            </dependency>
            <dependency>
                <groupId>com.example</groupId>
                <artifactId>module-b</artifactId>
                <version>${project.version}</version>
            </dependency>
        </dependencies>
    </dependencyManagement>
</project>
```

### Использование BOM в другом POM

```xml
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>com.example</groupId>
            <artifactId>my-platform</artifactId>
            <version>1.0.0</version>
            <type>pom</type>
            <scope>import</scope>   <!-- импорт BOM -->
        </dependency>
    </dependencies>
</dependencyManagement>

<dependencies>
    <!-- Версии не указываются — берутся из BOM -->
    <dependency>
        <groupId>com.example</groupId>
        <artifactId>module-a</artifactId>
    </dependency>
</dependencies>
```

### Использование Maven BOM в Gradle

```kotlin
// build.gradle.kts
dependencies {
    implementation(platform("com.example:my-platform:1.0.0"))
    implementation("com.example:module-a")  // версия из BOM
}
```

Здесь оба потребителя получат `com.example:module-a:1.0.0`. Для повторения конфликта добавьте в Gradle `implementation("com.example:module-a:2.0")` при наличии этой версии в репозитории.

### Примеры известных BOM

- `spring-boot-dependencies` — все Spring Boot зависимости
- `spring-cloud-dependencies` — Spring Cloud компоненты
- `jackson-bom` — Jackson модули

Потребители получают новые управляемые версии после обновления импорта. Обычный Gradle `platform(...)` добавляет constraints. Они участвуют в разрешении, поэтому более высокая версия из графа может победить обычный constraint. `enforcedPlatform(...)` принудительно задаёт версии и может передавать это требование потребителям.

---

## Q35. (!) Convention Plugins в Gradle — организация переиспользуемой конфигурации

```text
Gradle 9.x. У module-a и module-b дублируются настройки Java 21, Checkstyle и JaCoCo.
Конвенции должны жить в отдельном build-logic со своими settings. Сборка модулей
должна подключать их через plugins { id("java-conventions") }. Публикации плагина нет.
```

**Convention Plugin** — собственный плагин, в который вынесены общие соглашения сборки (версия Java, репозитории, code quality, настройка тестов). В multi-module проекте без него один и тот же блок настроек копируется в каждый `build.gradle.kts` — и при изменении приходится править все модули. Convention plugin делает эту конфигурацию единым переиспользуемым артефактом: меняете в одном месте — применяется везде, где плагин подключён.

### Проблема без Convention Plugins

```kotlin
// module-a/build.gradle.kts — повторяется в каждом модуле
plugins { java; id("checkstyle") }
java { sourceCompatibility = JavaVersion.VERSION_21 }
repositories { mavenCentral() }
checkstyle { toolVersion = "10.12.0" }
```

### Структура Convention Plugins

Convention plugins размещаются в специальном модуле `buildSrc` или в директории `build-logic`:

```
my-project/
  build-logic/           # отдельный Gradle-проект
    settings.gradle.kts
    build.gradle.kts
    src/main/kotlin/
      java-conventions.gradle.kts    # конвенция для Java-модулей
      spring-conventions.gradle.kts  # конвенция для Spring-модулей
      library-conventions.gradle.kts # конвенция для публикуемых библиотек
  module-a/
    build.gradle.kts
  module-b/
    build.gradle.kts
```

### Пример Convention Plugin

```kotlin
// settings.gradle.kts основной сборки
pluginManagement { includeBuild("build-logic") }
include("module-a", "module-b")

// build-logic/settings.gradle.kts
rootProject.name = "build-logic"

// build-logic/build.gradle.kts
plugins { `kotlin-dsl` }
repositories { gradlePluginPortal() }
```

```kotlin
// build-logic/src/main/kotlin/java-conventions.gradle.kts
plugins {
    java
    checkstyle
    jacoco
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

repositories {
    mavenCentral()
}

checkstyle {
    toolVersion = "10.12.0"
    configFile = rootProject.file("config/checkstyle/checkstyle.xml") // файл основной сборки
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.10.2")
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}
```

### Применение в модуле

```kotlin
// module-b/build.gradle.kts
plugins { id("java-conventions") }

// module-a/build.gradle.kts
plugins {
    id("java-conventions")   // применить всё из конвенции
}

dependencies {
    implementation(project(":module-b"))
}
```

### buildSrc vs build-logic

Gradle автоматически включает `buildSrc` и делает его классы доступными скриптам сборки. `build-logic` подключают явно, при этом это самостоятельная сборка со своими settings и зависимостями. Оба подхода поддерживают совместимые с Configuration Cache плагины. Изменение общей build-логики может инвалидировать записи кэша в обоих случаях. Проверяйте требования к выполняемому коду плагина отдельно от способа его подключения.

Например, обращение к `project.version` внутри `doLast` нарушает требования Configuration Cache в обоих вариантах. Передайте версию задаче как входное свойство во время конфигурации и читайте это свойство в действии задачи.

---

## Q36. Публикация артефактов в Nexus/Artifactory через Gradle

```text
Gradle 9.x, Java-библиотека example.training:sample:1.0-SNAPSHOT.
Объявлены публикация mavenJava из компонента java и один Maven-репозиторий nexus.
Его настройка в build.gradle.kts при разных snapshotsUrl и releasesUrl:
url = if (project.version.toString().endsWith("-SNAPSHOT")) snapshotsUrl else releasesUrl
Оба адреса доступны и принимают запись соответствующего типа. Локальный Maven repo
отдельный и доступен для записи. Сборка успешна, дополнительных артефактов нет.
withSourcesJar и withJavadocJar не вызваны.
Сравните publishMavenJavaPublicationToNexusRepository с publishToMavenLocal.
```

Плагин `maven-publish` разделяет публикацию, репозиторий и задачу отправки. Публикация описывает компонент, артефакты и метаданные. Репозиторий задаёт адрес и способ получения учётных данных. Для SNAPSHOT и release часто настраивают разные URL. `publish` запускает публикации в объявленные репозитории, а `publishToMavenLocal` использует локальный Maven-репозиторий.

### Подключение плагина

```kotlin
// build.gradle.kts
plugins {
    `java-library`
    `maven-publish`
}
```

### Настройка публикации

```kotlin
// settings.gradle.kts содержит rootProject.name = "sample"
group = "example.training"
version = "1.0-SNAPSHOT"

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])  // основной JAR и модель зависимостей

            pom {
                name.set("My Library")
                description.set("A sample library")
                url.set("https://example.com/library")
                licenses {
                    license {
                        name.set("Apache License 2.0")
                        url.set("https://www.apache.org/licenses/LICENSE-2.0")
                    }
                }
            }
        }
    }

    repositories {
        maven {
            name = "nexus"
            // Snapshots и releases — разные репозитории
            val releasesUrl = uri("https://nexus.example.invalid/repository/maven-releases/")
            val snapshotsUrl = uri("https://nexus.example.invalid/repository/maven-snapshots/")
            url = if (project.version.toString().endsWith("-SNAPSHOT")) snapshotsUrl else releasesUrl

            credentials(PasswordCredentials::class)
        }
    }
}
```

### Публикация

```bash
# Публикация этой библиотеки в настроенный Nexus
./gradlew publishMavenJavaPublicationToNexusRepository

# Публикация в локальный Maven (~/.m2) для разработки
./gradlew publishToMavenLocal
```

### Публикация sources и javadoc

```kotlin
java {
    withSourcesJar()   // -sources.jar
    withJavadocJar()   // -javadoc.jar
}
```

Для проверки на диске оставьте исходный компонент без `withSourcesJar()` и `withJavadocJar()`. Замените весь блок `publishing.repositories` следующим фрагментом внутри `publishing`. Доступ к Nexus не потребуется.

```kotlin
repositories {
    maven {
        name = "nexus"
        val snapshotsUrl = uri("build/repo/snapshots")
        val releasesUrl = uri("build/repo/releases")
        url = if (project.version.toString().endsWith("-SNAPSHOT")) snapshotsUrl else releasesUrl
    }
}
```

```bash
./gradlew publishMavenJavaPublicationToNexusRepository
./gradlew -Dmaven.repo.local="$PWD/build/local-m2" publishToMavenLocal
```

В чистом проекте после первой команды ищите JAR, POM и метаданные в `build/repo/snapshots/example/training/sample/1.0-SNAPSHOT/`. Имя JAR может включать метку времени и номер сборки. Версия `1.0` при том же имени публикации направит файлы в `build/repo/releases`. Адрес определяет условие в скрипте. Если жёстко задать `url = releasesUrl`, суффикс сам адрес не исправит, а сервер может отклонить такую запись.

Вторая команда при исходной версии устанавливает `sample-1.0-SNAPSHOT.jar` и метаданные в `build/local-m2/example/training/sample/1.0-SNAPSHOT/`. Она не отправляет файлы в `nexus`. Для проверки именно этих путей используйте `rootProject.name = "sample"` в `settings.gradle.kts`. Подпись и требования удалённого репозитория настраивают отдельно.

### Переменные окружения в CI

```yaml
# Шаг GitHub Actions
- name: Publish
  run: ./gradlew publish
  env:
    ORG_GRADLE_PROJECT_nexusUsername: ${{ secrets.NEXUS_USER }}
    ORG_GRADLE_PROJECT_nexusPassword: ${{ secrets.NEXUS_PASSWORD }}
```

---

## Q37. Gradle Test Fixtures — что это и когда использовать?

**Test Fixtures** (`java-test-fixtures` плагин) — специальный source set `testFixtures`, позволяющий публиковать тестовые утилиты (builders, mocks, helpers) вместе с библиотекой для использования в тестах других модулей.

### Проблема без Test Fixtures

```
module-a/
  src/test/java/demo/TestHelper.java
module-b/
  src/test/java/demo/OrderTest.java
  # java-library, testImplementation(project(":module-a"))
  # OrderTest нужен TestHelper, production classpath менять нельзя
```

### Решение — Test Fixtures

```kotlin
// module-a/build.gradle.kts
plugins {
    java
    `java-test-fixtures`
}
```

```
module-a/
  src/main/java/          # основной код
  src/testFixtures/java/  # тестовые утилиты (новый source set)
    TestUserBuilder.java
    MockPaymentGateway.java
  src/test/java/          # тесты самого модуля
```

### Зависимость на Test Fixtures из другого модуля

```kotlin
// module-b/build.gradle.kts
dependencies {
    // Использовать тестовые фикстуры из module-a
    testImplementation(testFixtures(project(":module-a")))
}
```

### Пример тестовой фикстуры

```java
// module-a/src/testFixtures/java/com/example/TestUserBuilder.java
package com.example;

// User из module-a/src/main/java/com/example/User.java
public class TestUserBuilder {
    private String name = "Test User";
    private String email = "test@example.com";

    public TestUserBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public User build() {
        return new User(name, email);
    }
}
```

Для исходного `TestHelper` достаточно двух файлов при уже показанном подключении фикстур.

```java
// module-a/src/testFixtures/java/demo/TestHelper.java
package demo;
public class TestHelper {
    public static String orderId() { return "order-7"; }
}
```

```java
// module-b/src/test/java/demo/OrderTest.java
package demo;
class OrderTest {
    String id = TestHelper.orderId();
}
```

Проверьте `:module-b:compileTestJava`. Если перенести вызов в `src/main/java` модуля B, одной тестовой зависимости для компиляции основного кода не хватит.

Проект с фикстурами может разделять их публичные и внутренние зависимости через `testFixturesApi` и `testFixturesImplementation`. Для внешнего потребителя Gradle обычно выбирает вариант фикстур по capability через Gradle Module Metadata. Локальная зависимость между проектами использует модель вариантов напрямую.

### Когда использовать

- Переиспользуемые тестовые builders (паттерн Test Data Builder)
- Общие Mocks или Fakes для интеграционных тестов
- Тестовые конфигурации Spring (Test ApplicationContext)
- Shared Testcontainers base-классы

---

## Q38. Dependency Verification в Gradle — checksum и подпись

```text
Gradle 9.x, режим strict. У example.training:sample:1.0 есть запись SHA-256 в
verification-metadata.xml. Подписи и исключения в этом сценарии не используются.
Полученный JAR по тем же координатам имеет иную сумму. Задача CI читает метаданные
из репозитория и не запускает --write-verification-metadata.
```

**Dependency Verification** сопоставляет артефакты и, при включённой проверке метаданных, POM и другие метаданные с доверенной конфигурацией. Проверка применяется при разрешении зависимостей, включая повторное использование содержимого из кэша. Контрольная сумма позволяет сверить содержимое с ранее одобренным артефактом. Подпись связывает содержимое с ключом, которому сборка доверяет. Гарантия зависит от того, как получены исходные контрольные суммы и доверенные ключи.

В этом случае Gradle остановит разрешение артефакта. Причину расхождения проверяют до обновления метаданных.

### Инициализация verification metadata

```bash
# Сгенерировать verification metadata для зависимостей, которые Gradle разрешит
./gradlew --write-verification-metadata sha256 help

# Для PGP-подписей (дополнительно)
./gradlew --write-verification-metadata pgp,sha256 help
```

Будет создан `gradle/verification-metadata.xml`. Сверьте новые записи с доверенным источником перед коммитом. Автогенерация фиксирует содержимое, полученное во время запуска. Ниже формат записи с демонстрационным заполнителем суммы, который при реальной проверке заменяет проверенная SHA-256.

```xml
<verification-metadata>
  <configuration>
    <verify-metadata>true</verify-metadata>
    <verify-signatures>false</verify-signatures>
  </configuration>
  <components>
    <component group="example.training" name="sample" version="1.0">
      <artifact name="sample-1.0.jar">
        <sha256 value="SHA256_ИЗ_ДОВЕРЕННОГО_ИСТОЧНИКА"/>
      </artifact>
    </component>
  </components>
</verification-metadata>
```

### Режим только с checksums (sha256)

Сопоставляет байты JAR с утверждённой контрольной суммой SHA-256.

```bash
# Обновить verification при добавлении новой зависимости
./gradlew --write-verification-metadata sha256 dependencies
```

### Режим с PGP-подписями

Gradle проверяет подписи доверенными ключами. Для артефактов без подписи или с недоступным ключом нужны утверждённые checksum-записи. Для доверенного ключа используйте сверенный полный отпечаток. Ниже показан вложенный в verification-metadata блок configuration.

```xml
<configuration>
    <verify-signatures>true</verify-signatures>
    <trusted-keys>
        <trusted-key id="ПОЛНЫЙ_ДОВЕРЕННЫЙ_ОТПЕЧАТОК" group="example.training"/>
    </trusted-keys>
</configuration>
```

### Доверенные артефакты

```xml
<!-- Внутри configuration. Точное исключение из проверки, если оно согласовано. -->
<trusted-artifacts>
    <trust group="example.training" name="sample" version="1.0" file="sample-1.0.jar"/>
</trusted-artifacts>
```

### Интеграция в CI

```bash
# CI должен ТОЛЬКО читать verification-metadata.xml, не обновлять
./gradlew build --dependency-verification strict
```

Храните `verification-metadata.xml` в репозитории. При изменении графа пересмотрите записи для новых артефактов. В checksum-режиме добавьте проверенные суммы, а при проверке подписей проверьте доверие к ключам.

---

## See also

- [Docker](docker-interview.md) — контейнеризация и сборка образов через `Gradle`/`Maven` плагины (jib, dockerfile-maven)
- [Дизайн пайплайнов](../cicd/pipeline-design-interview.md) — интеграция `Gradle`/`Maven` в CI/CD: кэширование зависимостей, параллельные сборки
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — `Spring Boot Gradle Plugin` и `spring-boot-starter-parent`, BOM управление версиями
- [Стратегии деплоя](../cicd/deployment-strategies-interview.md) — артефакты сборки в процессе деплоя: JAR, WAR, Docker image
- [Kubernetes](kubernetes-interview.md) — деплой артефактов в кластер, Helm-чарты и сборочные пайплайны
- [Git](git-interview.md) — управление версиями кода: теги, ветки, интеграция с CI/CD сборками

- [Ansible](ansible-interview.md)
- [ArgoCD и GitOps](argocd-interview.md)
- [HashiCorp Consul](consul-interview.md)
- [Docker](docker-interview.md)
- [Git](git-interview.md)
- [Helm](helm-interview.md)
