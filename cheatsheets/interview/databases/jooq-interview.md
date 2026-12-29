---
title: "Вопросы на собеседовании: jOOQ"
description: "Полное покрытие jOOQ: type-safe SQL DSL, генерация кода из схемы, DSLContext и fluent API, fetch-методы, Record vs POJO, CRUD через UpdatableRecord, транзакции, интеграция со Spring Boot, динамический SQL, batch, MULTISET, лицензирование и сравнение с JPA/Hibernate."
tags:
  - interview
  - databases
  - jooq
type: "interview"
difficulty: "intermediate"
aliases:
  - "jOOQ interview"
  - "jOOQ собеседование"
  - "jOOQ вопросы"
related:
  - "[[jooq]]"
updated: "2026-06-25"
---

# Вопросы на собеседовании: `jOOQ`

В jOOQ запрос собирают из выражений Java. Генератор может прочитать схему и создать типизированные поля. Компилятор проверяет обращения к этой модели, а СУБД определяет допустимость SQL и план выполнения.

Дата последнего обновления: 2026-06-25

## Полезные ссылки

### Официальная документация

- [jOOQ Manual](https://www.jooq.org/doc/latest/manual/) – основное руководство по библиотеке
- [Fetching](https://www.jooq.org/doc/latest/manual/sql-execution/fetching/) – все способы извлечения данных
- [Transaction management](https://www.jooq.org/doc/latest/manual/sql-execution/transaction-management/) – управление транзакциями
- [Dynamic SQL](https://www.jooq.org/doc/latest/manual/sql-building/dynamic-sql/) – динамическое построение запросов
- [MULTISET value constructor](https://www.jooq.org/doc/latest/manual/sql-building/column-expressions/multiset-value-constructor/) – вложенные коллекции
- [Licensing](https://www.jooq.org/legal/licensing) – модель лицензирования

### Статьи Baeldung

- [Baeldung: jOOQ](https://www.baeldung.com/jooq-with-spring) – туториал
- [Spring Boot Support for jOOQ](https://www.baeldung.com/spring-boot-support-for-jooq) – интеграция со Spring Boot
- [Getting Started with jOOQ](https://www.baeldung.com/jooq-intro) – основы и code generation
- [jOOQ and Kotlin](https://www.baeldung.com/kotlin/jooq) – использование с Kotlin

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и философия**
- [Q1. (!) Что такое jOOQ и в чём его философия?](#q1--что-такое-jooq-и-в-чём-его-философия)
- [Q2. Что такое генерация кода в jOOQ и какие классы она создаёт?](#q2-что-такое-генерация-кода-в-jooq-и-какие-классы-она-создаёт)
- [Q3. Что такое DSLContext и как строится fluent-запрос?](#q3-что-такое-dslcontext-и-как-строится-fluent-запрос)

**Сравнения и выбор**
- [Q4. (!) Чем jOOQ отличается от JPA/Hibernate и когда что выбирать?](#q4--чем-jooq-отличается-от-jpahibernate-и-когда-что-выбирать)
- [Q5. Чем jOOQ отличается от Spring Data JDBC и Spring Data JPA?](#q5-чем-jooq-отличается-от-spring-data-jdbc-и-spring-data-jpa)
- [Q6. Когда стоит выбрать jOOQ, а когда — нет?](#q6-когда-стоит-выбрать-jooq-а-когда--нет)

**Запросы и извлечение данных**
- [Q7. Как строить SELECT с from/where/join/groupBy в jOOQ?](#q7-как-строить-select-с-fromwherejoingroupby-в-jooq)
- [Q8. (!) Чем различаются fetch, fetchInto, fetchOne и fetchOptional?](#q8--чем-различаются-fetch-fetchinto-fetchone-и-fetchoptional)
- [Q9. Чем Record отличается от POJO и когда что использовать?](#q9-чем-record-отличается-от-pojo-и-когда-что-использовать)

**Модификация данных и транзакции**
- [Q10. Как выполнять CRUD через UpdatableRecord?](#q10-как-выполнять-crud-через-updatablerecord)
- [Q11. (!) Как управлять транзакциями в jOOQ?](#q11--как-управлять-транзакциями-в-jooq)

**Интеграция и продвинутые возможности**
- [Q12. Как интегрировать jOOQ со Spring Boot?](#q12-как-интегрировать-jooq-со-spring-boot)
- [Q13. Как строить динамический SQL в jOOQ?](#q13-как-строить-динамический-sql-в-jooq)
- [Q14. Как выполнять batch-операции в jOOQ?](#q14-как-выполнять-batch-операции-в-jooq)
- [Q15. (!) Что такое MULTISET и зачем нужны вложенные коллекции?](#q15--что-такое-multiset-и-зачем-нужны-вложенные-коллекции)

**Эксплуатационные вопросы**
- [Q16. Как лицензируется jOOQ?](#q16-как-лицензируется-jooq)
- [Q17. Как использовать jOOQ с Kotlin?](#q17-как-использовать-jooq-с-kotlin)
- [Q18. Как jOOQ обеспечивает типобезопасность и почему это важно?](#q18-как-jooq-обеспечивает-типобезопасность-и-почему-это-важно)

## Q1. (!) Что такое jOOQ и в чём его философия?

jOOQ (Java Object Oriented Querying) позволяет выразить SQL через методы Java. Генератор читает схему и создаёт объекты для таблиц и полей. Например, тип AUTHOR.AGE определяет, какой аргумент примет сравнение и какой тип получит второе поле результата.

```java
// FIRST_NAME имеет тип Field<String>, AGE имеет тип Field<Integer>.
Result<Record2<String, Integer>> result =
    dsl.select(AUTHOR.FIRST_NAME, AUTHOR.AGE)
       .from(AUTHOR)
       .where(AUTHOR.AGE.gt(30))
       .orderBy(AUTHOR.FIRST_NAME)
       .fetch();
```

В jOOQ разработчик явно выбирает данные и способ их записи. Библиотека не держит контекст управляемых сущностей с ленивой загрузкой связей.

Каждый вызов fetch() выполняет запрос. Если в цикле по авторам запрашивать книги отдельно, получится N+1. Чтобы получить авторов и книги за один запрос, можно явно выбрать JOIN или вложенную коллекцию (Q15).

## Q2. Что такое генерация кода в jOOQ и какие классы она создаёт?

Генератор `jooq-codegen` читает метаданные через JDBC. Альтернативный источник для сборки без рабочей базы даёт [DDLDatabase](https://www.jooq.org/doc/latest/manual/code-generation/codegen-meta-sources/codegen-ddl/). Он интерпретирует DDL-скрипты. Для специфичных конструкций диалекта сравните результат с метаданными после реальных миграций.

Генератор создаёт несколько видов классов:

| Тип класса | Что описывает | Пример |
|------------|---------------|--------|
| `Table` | Таблицу как объект DSL | `Author.AUTHOR`, статический референс `AUTHOR` |
| `TableField` | Колонку с типом | `AUTHOR.FIRST_NAME` типа `Field<String>` |
| `Record` | Строку конкретной таблицы | `AuthorRecord` |
| `POJO` (опционально) | Простой data-класс без DSL | `Author` |
| `DAO` (опционально) | Базовые CRUD-операции | `AuthorDao` |

Фрагмент Maven для фазы `generate-sources` предполагает, что версия плагина закреплена в родительском POM, а драйвер PostgreSQL подключён в зависимостях плагина.

```xml
<!-- Фрагмент Maven. Версия и JDBC-драйвер заданы в родительском POM. -->
<plugin>
    <groupId>org.jooq</groupId>
    <artifactId>jooq-codegen-maven</artifactId>
    <executions>
        <execution>
            <goals><goal>generate</goal></goals>
        </execution>
    </executions>
    <configuration>
        <jdbc>
            <url>jdbc:postgresql://localhost:5432/app</url>
            <user>app</user>
            <password>${env.CODEGEN_PASSWORD}</password>
        </jdbc>
        <generator>
            <database>
                <inputSchema>public</inputSchema>
            </database>
            <target>
                <packageName>com.example.db</packageName>
                <directory>target/generated-sources/jooq</directory>
            </target>
        </generator>
    </configuration>
</plugin>
```

**Подвох:** сгенерированный код надо регенерировать при каждом изменении схемы. Поэтому генерацию связывают с миграциями (`Flyway`/`Liquibase`): миграции применяются к БД (часто в `Testcontainers`), затем по обновлённой схеме генерируется код.

Компилятор знает только сгенерированную версию схемы. Чтобы проверить переименование колонки, примените миграцию, заново сгенерируйте классы и соберите код, который обращается к прежнему полю.

## Q3. Что такое DSLContext и как строится fluent-запрос?

`DSLContext` связывает запрос с `Configuration`, в которой заданы источник соединений, диалект и настройки. Фрагменты можно создавать отдельно через статические методы `DSL`.

```java
// Два независимых способа настройки для PostgreSQL
DSLContext first = DSL.using(connection, SQLDialect.POSTGRES);
DSLContext dsl = DSL.using(dataSource, SQLDialect.POSTGRES);

var step = dsl.selectFrom(BOOK).where(BOOK.PUBLISHED_YEAR.ge(2020));
// Сравните продолжения step.and(BOOK.TITLE.likeIgnoreCase("%java%")) и step.from(BOOK).
```

Fluent-DSL строится цепочкой методов, повторяющих структуру SQL-выражения:

```java
List<BookRecord> books =
    dsl.selectFrom(BOOK)
       .where(BOOK.PUBLISHED_YEAR.ge(2020))
       .and(BOOK.TITLE.likeIgnoreCase("%java%"))
       .orderBy(BOOK.PUBLISHED_YEAR.desc())
       .limit(10)
       .fetch();
```

Каждый шаг возвращает следующий допустимый тип в цепочке – это и есть источник типобезопасности. Например, после `where(...)` нельзя вызвать `from(...)`, потому что компилятор не разрешит несуществующий переход.

```mermaid
flowchart TD
    A[BOOK] --> B[Год с 2020 включительно]
    A --> C[В названии есть java без учёта регистра]
    B --> D[Требуются оба условия]
    C --> D
    D --> E[Сначала новые книги, до 10 строк]
```

`step.and(...)` добавляет условие, а `step.from(BOOK)` не компилируется. В типе шага после `where` нет такого метода. Построение этой цепочки не читает строки. Запрос выполняется при вызове `fetch()`. При равных годах для стабильной десятки добавьте в сортировку уникальный ключ.

В Spring Boot используйте настроенный бин `DSLContext` для нужного источника данных (Q12).

## Q4. (!) Чем jOOQ отличается от JPA/Hibernate и когда что выбирать?

```text
В одном сервисе меняют граф управляемых сущностей и строят отчёт с CTE.
Отчёт должен видеть ещё не зафиксированные изменения этого вызова.
Есть один DataSource, общий менеджер транзакций JPA с доступом к JDBC.
Диалект поддерживает CTE. Команда хочет явно задавать SQL отчёта.
```

Для отчёта важны состав SQL и план на целевой СУБД. Для изменения графа сущностей важны идентичность объектов и отслеживание изменений.

| Аспект | jOOQ | JPA / Hibernate |
|--------|------|-----------------|
| Парадигма | SQL-centric DSL | Object-centric ORM |
| Источник истины | Схема БД (database-first) | Сущности/маппинг |
| Контроль над SQL | DSL преобразуется в SQL выбранного диалекта | ORM генерирует SQL, можно задать нативный запрос |
| Типобезопасность | Поля из схемы | Строковый JPQL или Criteria со статической метамоделью |
| Кеш | Нет контекста сущностей | Контекст персистентности, второй уровень подключают отдельно |
| Lazy loading | Нет | Есть |
| Сложный SQL | CTE, окна, JSON с учётом диалекта | Переносимый JPQL ограничен. HQL Hibernate 7.1 поддерживает CTE и оконные функции с учётом возможностей СУБД |
| N+1 проблема | Не возникает скрыто | Классическая ловушка |
| CRUD-«бойлерплейт» | Чуть больше ручной работы | Минимальный (репозитории) |

**Когда `jOOQ` лучше:**

- Сложные аналитические/отчётные запросы, window-функции, CTE, `JSON`-агрегации.
- Нужно видеть и оптимизировать каждый запрос; критична производительность.
- Используются vendor-специфичные фичи БД.

**Когда `JPA`/`Hibernate` лучше:**

- CRUD-heavy доменные приложения с богатым графом объектов.
- Нужны кеширование, lazy loading, автоматическое отслеживание изменений.
- Быстрый старт greenfield-проекта.

**Гибрид (частая практика):** `Spring Data JPA` для рутинного CRUD + `jOOQ` (через `DSLContext`) для тяжёлых отчётных запросов. Для общей транзакции оба механизма доступа должны участвовать в одной транзакции одного источника данных. Если отчёту нужны отложенные изменения сущностей, сначала вызовите flush() у EntityManager. После прямого SQL UPDATE уже загруженной сущности может понадобиться refresh().

Сравните SQL, который получится из [HQL 7.1](https://docs.hibernate.org/orm/7.1/querylanguage/html_single/), jOOQ или нативного запроса. Проверьте план на данных сопоставимого объёма. Само наличие CTE не определяет выбор библиотеки.

## Q5. Чем jOOQ отличается от Spring Data JDBC и Spring Data JPA?

```text
Для заказов нужны репозитории агрегатов без ленивой загрузки.
Другой модуль уже использует управляемые сущности JPA.
В отчёте после обновления модели хотят находить обращения к удалённым колонкам при сборке.
```

Все три уровня находятся на разной высоте абстракции над JDBC.

| Инструмент | Абстракция | Типобезопасность запросов | Маппинг объектов |
|------------|------------|---------------------------|------------------|
| `Spring Data JPA` | Репозитории поверх JPA | Зависит от способа построения запроса | ORM, возможна ленивая загрузка |
| `Spring Data JDBC` | Средняя (простой ORM без lazy) | Низкая (строковый SQL) | Агрегаты, без persistence context |
| `jOOQ` | Низкая (SQL-DSL) | Высокая (DSL из схемы) | Лёгкий маппинг в Record/POJO |

- `Spring Data JPA` предоставляет производные запросы по именам методов. За контекст сущностей и загрузку связей отвечает провайдер JPA.
- `Spring Data JDBC` сохраняет агрегаты без контекста персистентности. SQL в `@Query` задаётся строкой.
- В jOOQ можно использовать поля сгенерированной модели в Java DSL.

Строковый SQL в @Query компилятор Java воспринимает как текст. У Spring Data JPA есть и другие способы задавать запросы, например спецификации на Criteria API со статической метамоделью. В jOOQ проверка обращения BOOK.TITLE работает, пока код использует поля сгенерированной модели. При переименовании столбца она обнаружит старую ссылку после обновления модели.

## Q6. Когда стоит выбрать jOOQ, а когда — нет?

```text
В одном модуле нужны отчёты с управляемыми вручную соединениями и окнами.
В другом преобладают изменения связанных сущностей с отслеживанием изменений.
Команда знает SQL, сборка допускает генерацию, обе библиотеки доступны.
```

Выбор зависит от природы приложения и от того, насколько команда владеет SQL.

**Выбирать `jOOQ`, когда:**

- Приложение data/report-centric: много сложных запросов, агрегаций, аналитики.
- Нужен полный контроль над SQL и его производительностью.
- Активно используются возможности конкретной СУБД (window-функции, CTE, `JSON`, upsert).
- Команда комфортно мыслит на SQL и хочет защиту компилятора вместо строковых запросов.

**Скорее не выбирать `jOOQ`, когда:**

- Классический CRUD-домен с богатым объектным графом – ORM даст меньше бойлерплейта.
- Нужны из коробки кеш 2-го уровня, lazy loading, автоматический dirty checking.
- В целевых БД присутствуют коммерческие СУБД (Oracle, SQL Server, DB2), а бюджета на коммерческую лицензию нет (см. Q16).
- Команда не хочет добавлять шаг генерации кода в сборку.

**Подвох на интервью:** не противопоставляйте `jOOQ` и ORM как взаимоисключающие. Часто правильный ответ – «оба в одном проекте»: ORM для агрегатов, `jOOQ` для отчётов.

**Итог:** `jOOQ` оправдан там, где SQL – центр приложения; для объектно-центричных CRUD-доменов чаще выигрывает ORM.

## Q7. Как строить SELECT с from/where/join/groupBy в jOOQ?

```text
AUTHOR(ID, LAST_NAME) содержит (1, Lee), (2, Lee).
BOOK(AUTHOR_ID, PUBLISHED_YEAR) содержит (1, 2015), (1, 2019), (2, 2014), (2, 2020).
Каждая строка BOOK представляет одну книгу. ID автора уникален.
Вывести фамилию и число книг отдельно для каждого автора,
у которого больше одной книги с 2015 года включительно.
```

Структура DSL повторяет SQL: `select` → `from` → `join`/`on` → `where` → `groupBy`/`having` → `orderBy`.

```java
Result<Record2<String, Integer>> result =
    dsl.select(AUTHOR.LAST_NAME, DSL.count())
       .from(AUTHOR)
       .join(BOOK).on(BOOK.AUTHOR_ID.eq(AUTHOR.ID))
       .where(BOOK.PUBLISHED_YEAR.ge(2015))
       .groupBy(AUTHOR.ID, AUTHOR.LAST_NAME)
       .having(DSL.count().gt(1))
       .orderBy(DSL.count().desc())
       .fetch();
```

У автора 1 проходят обе книги, у автора 2 только книга 2020 года. Получится одна строка `(Lee, 2)`. Группировка только по фамилии дала бы `(Lee, 3)`. Условие года отбирает строки до подсчёта, а `having` проверяет размер полученной группы.

Группировка по ID и фамилии сохраняет разных авторов с одинаковой фамилией. Виды JOIN-ов выражаются методами: `join` (INNER), `leftJoin`, `rightJoin`, `fullOuterJoin`, `crossJoin`. Для соединения по внешнему ключу условие можно указать через `.on(...)`. CROSS JOIN строит все пары без условия ON.

```java
// LEFT JOIN с двумя таблицами
var rows = dsl.select(AUTHOR.FIRST_NAME, BOOK.TITLE)
              .from(AUTHOR)
              .leftJoin(BOOK).on(BOOK.AUTHOR_ID.eq(AUTHOR.ID))
              .fetch();
```

Если нужны и авторы без подходящих книг, перенесите ограничение года в `ON` левого соединения и считайте `count(BOOK.ID)` при ненулевом ключе книги. Уберите порог `HAVING`. Фильтр года в `WHERE` исключил бы строки с `NULL` справа.

- `selectFrom(TABLE)` – короткая форма для выборки всех колонок одной таблицы (возвращает типизированный `Record` этой таблицы).
- `select(field1, field2)` – явный список колонок (типизированный `Record2`, `Record3` и т.д.).
- Агрегаты и функции – через `DSL.count()`, `DSL.sum(...)`, `DSL.max(...)`.

**Подвох:** условия (`Condition`) можно собирать и комбинировать как объекты (см. Q13), а не только инлайном – это основа динамического SQL.

**Итог:** DSL зеркалит SQL-синтаксис, поэтому если вы знаете SQL – вы уже знаете `jOOQ`.

## Q8. (!) Чем различаются fetch, fetchInto, fetchOne и fetchOptional?

```text
В BOOK только три строки (ID, AUTHOR_ID) со значениями (1, 7), (2, 7), (3, 8).
Для каждого authorId из [9, 8, 7] построен запрос
dsl.selectFrom(BOOK).where(BOOK.AUTHOR_ID.eq(authorId)).
Независимо вызовите fetch(), fetchInto(Book.class), fetchOne() и fetchOptional().
Маппинг Book настроен. Ограничения числа строк нет.
```

Эти методы определяют, **как** результат запроса материализуется. Выбор зависит от того, сколько строк вы ожидаете и в какой тип хотите маппить.

| Метод | Возвращает | Поведение при количестве строк |
|-------|------------|--------------------------------|
| `fetch()` | `Result<R>` | Любое число строк |
| `fetchInto(Class)` | `List<T>` | Любое число, маппинг в POJO |
| `fetchOne()` | `Record` или `null` | 0 → `null`; 1 → запись; >1 → исключение |
| `fetchOptional()` | `Optional<Record>` | 0 → empty; 1 → present; >1 → исключение |
| `fetchOptionalInto(Class)` | `Optional<T>` | то же + маппинг в POJO |
| `fetchAny()` | `Record` или `null` | Любое число, берёт первую строку результата |

```java
// Список записей
Result<BookRecord> all = dsl.selectFrom(BOOK).fetch();

// Список POJO
List<Book> books = dsl.selectFrom(BOOK).fetchInto(Book.class);

// Ровно одна или ноль (но не больше одной – иначе TooManyRowsException)
BookRecord one = dsl.selectFrom(BOOK).where(BOOK.ID.eq(1)).fetchOne();

// Безопасный вариант с Optional
Optional<BookRecord> opt = dsl.selectFrom(BOOK).where(BOOK.ID.eq(1)).fetchOptional();
```

Для ID авторов 9, 8 и 7 размеры обеих коллекций равны 0, 1 и 2. У автора 9 одиночные методы дают `null` и `Optional.empty()`. У автора 8 оба представляют книгу 3. У автора 7 оба выбросят `TooManyRowsException`. Уникальный ID книги в листинге выше исключает последний случай, ID автора такой гарантии не даёт.

Для простого изменяемого POJO можно создать открытый конструктор без аргументов и сеттеры, соответствующие именам полей результата. Если запрос возвращает вычисляемый столбец, задайте ему псевдоним или укажите маппинг явно через лямбду.

**Подвохи:**

- `fetchOne()` бросает `TooManyRowsException` при >1 строке – не используйте его там, где запрос может вернуть несколько.
- `fetchOne()` возвращает `null` при 0 строках; `fetchOptional()` безопаснее для «может не быть».
- `fetchAny()` не бросает исключение на множестве строк – он возвращает первую строку результата.

**Итог:** `fetch`/`fetchInto` – для коллекций, `fetchOne`/`fetchOptional` – для одиночных результатов; `Optional`-версии предпочтительнее для «возможно отсутствует».

## Q9. Чем Record отличается от POJO и когда что использовать?

Тип записи зависит от проекции. В этом примере генератор знает первичный ключ таблицы BOOK. Выборка всей строки даёт BookRecord с операциями записи. Выборка двух полей даёт Record2 с двумя значениями.

```java
// BOOK.ID известен генератору как PK. Книга 42 существует, её название другое.
// Включена стандартная автоматическая привязка записей: attachRecords=true.
BookRecord book = dsl.selectFrom(BOOK).where(BOOK.ID.eq(42)).fetchSingle();
book.setTitle("Новое название");
book.store();

var titles = dsl.select(BOOK.ID, BOOK.TITLE).from(BOOK).fetch();
```

Вызов fetchSingle() требует ровно одну строку. При attachRecords=true прочитанный BookRecord автоматически привязывается к конфигурации, через которую store() выполняет SQL. У проекции из второго запроса метода store() нет.

Для передачи за пределы слоя доступа к данным можно выбрать DTO. Например, fetchInto(Book.class) материализует список объектов Book. Изменение поля такого объекта само по себе SQL не выполняет. Чтобы записать новое название, репозиторий может явно вызвать update(BOOK) с условием по ключу. [Контракт UpdatableRecord](https://www.jooq.org/javadoc/latest/org.jooq/org/jooq/UpdatableRecord.html)

## Q10. Как выполнять CRUD через UpdatableRecord?

Сгенерированный `UpdatableRecord` представляет строку таблицы с основным уникальным ключом. По этому ключу jOOQ может адресовать одну строку для обновления или удаления. Рассмотрим таблицу BOOK с первичным ключом ID, который приложение назначает само.

```java
// BOOK.ID известен генератору как PK, назначается приложением. ID 42 свободен.
// Настройки jOOQ стандартные, других обязательных полей и конкурирующих записей нет.
BookRecord book = dsl.newRecord(BOOK);
book.setId(42);
book.setTitle("Первое издание");
book.store();

BookRecord saved = dsl.selectFrom(BOOK).where(BOOK.ID.eq(42)).fetchSingle();
saved.setTitle("Второе издание");
saved.store();
saved.delete();
```

Первый `store()` выполняет INSERT. Даже с заполненным ID объект остаётся новой записью. Если ID 42 уже занят, база вернёт ошибку уникальности. Второй `store()` при обычных настройках выполнит UPDATE по прежнему ключу. Менялось только название. По умолчанию jOOQ учитывает вызовы сеттеров, поэтому присваивание прежнего значения тоже может включить поле в UPDATE. При изменении ключа действуют отдельные правила.

После `INSERT → SELECT → UPDATE → DELETE` строки 42 нет. Если ID генерирует сама БД, оставьте поле identity незаданным. Проверьте по диалекту, драйверу и настройкам возврата ключа, заполнился ли `book.getId()` после вставки.

Для `store()` и `delete()` нужна привязанная конфигурация. Если запись отсоединили, её можно привязать через `attach(dsl.configuration())`. Для обновления всех книг одного автора достаточно одного `dsl.update(BOOK).set(...).where(...).execute()`. Предварительно загружать записи для такой операции не требуется. [Контракт UpdatableRecord](https://www.jooq.org/javadoc/latest/org.jooq/org/jooq/UpdatableRecord.html)

## Q11. (!) Как управлять транзакциями в jOOQ?

У `jOOQ` есть собственный транзакционный API, и при этом он умеет интегрироваться с транзакциями Spring.

```text
Таблица AUTHOR пуста. JDBC, DefaultTransactionProvider, вложенность включена, драйвер поддерживает savepoint.
Внешний callback вставляет John. Вложенный успешно вставляет Jane.
Затем из внешнего callback выходит RuntimeException. Обе записи в одной транзакции.
Что останется в таблице? Как использовать переданную Configuration?
```

Во внешней транзакции `DefaultTransactionProvider` при нормальном выходе из callback выполняет commit. Если исключение выходит из callback, провайдер откатывает изменения.

```java
// Без возвращаемого значения. Пример выполняется отдельно.
dsl.transaction(configuration -> {
    DSLContext ctx = DSL.using(configuration);
    ctx.insertInto(AUTHOR, AUTHOR.FIRST_NAME).values("John").execute();
    ctx.transaction(inner -> {
        DSL.using(inner).insertInto(AUTHOR, AUTHOR.FIRST_NAME).values("Jane").execute();
    });
    throw new IllegalStateException("Отменяем импорт");
});

// Отдельный пример с возвращаемым значением, выполняется независимо
int inserted = dsl.transactionResult(configuration -> {
    DSLContext ctx = DSL.using(configuration);
    int r = ctx.insertInto(AUTHOR, AUTHOR.FIRST_NAME).values("John").execute();
    return r;
});
```

Внутри каждого callback создавайте контекст из переданной `Configuration`. Вложенность зависит от провайдера и драйвера. При работе через savepoint успешное завершение внутреннего блока оставляет Jane во внешней транзакции. Её откат уберёт и John, и Jane. Для проверки противоположного случая дайте ошибке выйти только из внутреннего блока и обработайте её снаружи этого блока. При успешном откате к savepoint и фиксации внешней транзакции останется John.

В Spring вызов публичного метода ниже приходит извне через прокси. Менеджер транзакций и внедрённый `DSLContext` используют тот же транзакционный `DataSource`. По стандартным правилам вышедшее наружу непроверяемое исключение вызывает откат. Для проверяемых исключений учитывайте `rollbackFor`.

```java
@Service
public class BookService {

    private final DSLContext dsl;

    public BookService(DSLContext dsl) {
        this.dsl = dsl;
    }

    @Transactional
    public void importBooks() {
        dsl.insertInto(BOOK, BOOK.TITLE).values("A").execute();
        dsl.insertInto(BOOK, BOOK.TITLE).values("B").execute();
        // откат при исключении управляется Spring
    }
}
```

**Подвох:** не смешивайте `dsl.transaction(...)` и `@Transactional` бессистемно – выберите один уровень управления. В Spring-приложениях обычно полагаются на `@Transactional`.

**Итог:** у `jOOQ` есть лямбда-API (`transaction`/`transactionResult`), но в Spring-проектах транзакциями обычно рулит `@Transactional`, а `jOOQ` к ним прозрачно подключается.

## Q12. Как интегрировать jOOQ со Spring Boot?

```text
Spring Boot 3.5, стандартная автоконфигурация, один JDBC DataSource PostgreSQL
и один JDBC-менеджер транзакций. Пользовательских бинов jOOQ нет.
Внешний вызов через Spring-прокси должен провести два INSERT как одно целое.
Второй INSERT нарушает уникальность. Исключение не перехватывают.
Как подключить jOOQ и где провести границу операции?
```

Spring Boot даёт автоконфигурацию через стартер `spring-boot-starter-jooq`.

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-jooq</artifactId>
</dependency>
```

Что делает стартер автоматически:

- Создаёт бин `DSLContext`, который можно инжектить куда угодно.
- Подключает `DSLContext` к Spring-управляемому `DataSource` и соединению, так что `jOOQ` участвует в транзакциях Spring (`@Transactional`).
- Определяет диалект для настроенного DataSource. Свойство `spring.jooq.sql-dialect` задаёт его явно. Если автоматическое определение не удалось, Boot использует `DEFAULT`. [Справочник Spring Boot](https://docs.spring.io/spring-boot/reference/data/sql.html#data.sql.jooq.sql-dialect)
- В Boot 3.5 [ExceptionTranslatorExecuteListener](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/autoconfigure/jooq/ExceptionTranslatorExecuteListener.html) переводит JDBC `SQLException` из контекста выполнения в исключение Spring семейства `DataAccessException`. Произвольная ошибка построения DSL без `SQLException` под эту гарантию не попадает. Старый [JooqExceptionTranslator](https://docs.spring.io/spring-boot/3.3/api/java/org/springframework/boot/autoconfigure/jooq/JooqExceptionTranslator.html) помечен к удалению с 3.3.0.

```java
@Repository
public class BookRepository {

    private final DSLContext dsl;

    public BookRepository(DSLContext dsl) {
        this.dsl = dsl;
    }

    public List<Book> findRecent() {
        return dsl.selectFrom(BOOK)
                  .where(BOOK.PUBLISHED_YEAR.ge(2020))
                  .fetchInto(Book.class);
    }
}
```

Путь записи в примере Q11 проходит через `Spring-прокси → @Transactional importBooks() → DSLContext → транзакционное JDBC-соединение`. Оба INSERT используют это соединение. Для проверки задайте `UNIQUE(TITLE)` для таблицы `BOOK` и заранее сохраните в ней только книгу с названием B, без книги A. Вызовите `importBooks()` через прокси. Ошибка уникальности второго INSERT выходит из метода как непроверяемое исключение, поэтому откатывается и первый INSERT. После сбоя отдельное чтение таблицы покажет только исходную книгу B. Репозиторий выше показывает чтение через тот же бин.

У автоконфигурации есть две отдельные задачи. Диалект определяет форму SQL до отправки, а слушатель переводит ошибку драйвера после попытки выполнения. Если источников несколько, для каждого проверьте привязку контекста и менеджера транзакций.

**Подвох:** для коммерческих диалектов (Oracle/SQL Server) автодетекта диалекта open-source-версией может быть недостаточно – там нужна коммерческая редакция `jOOQ` (см. Q16).

Само внедрение `DSLContext` не объединяет последовательные обращения в одну транзакцию. Общую границу в этом примере задаёт метод сервиса.

## Q13. Как строить динамический SQL в jOOQ?

```text
Каталог (ID, TITLE, PUBLISHED_YEAR) содержит (1, Java, 2018),
(2, Java Basics, 2022), (3, SQL, 2022).
Поиск по фрагменту названия без учёта регистра и нижняя граница года включительно.
Все заданные фильтры обязательны одновременно. null означает отсутствие фильтра.
Пустая форма показывает весь каталог. Сравните ("java", 2022) и (null, null).
```

При добавлении предиката сохраняйте возвращённый `Condition`. Вызов `condition.and(...)` без присваивания оставляет прежнее условие в переменной.

```java
Condition condition = DSL.noCondition();   // «пустое» условие

if (title != null) {
    condition = condition.and(BOOK.TITLE.likeIgnoreCase("%" + title + "%"));
}
if (yearFrom != null) {
    condition = condition.and(BOOK.PUBLISHED_YEAR.ge(yearFrom));
}

List<Book> result = dsl.selectFrom(BOOK)
                       .where(condition)
                       .fetchInto(Book.class);
```

В первом случае подходит только книга 2. Объединение через OR вернуло бы все три книги. Во втором случае подходят все три. Если ни один фильтр не задан, `noCondition()` оставляет запрос без WHERE. Это подходит для поиска по всему каталогу. Если пустой список разрешённых ID должен дать ноль строк, начните объединение через OR с `DSL.falseCondition()`. Для объединения через AND нейтрален `DSL.trueCondition()`. SQL-представление логических констант зависит от диалекта.

В примере `likeIgnoreCase` принимает значение шаблона. Символы `%` и `_` в пользовательском вводе сохраняют смысл шаблонов LIKE. Для поиска буквального текста внутри названия используйте `BOOK.TITLE.containsIgnoreCase(title)`. [Опциональные условия](https://www.jooq.org/doc/latest/manual/sql-building/dynamic-sql/no-condition/)

## Q14. Как выполнять batch-операции в jOOQ?

```text
Транзакционная таблица BOOK(ID PRIMARY KEY, TITLE) содержит только (2, "Старая").
Нужно одним JDBC batch с одним шаблоном вставить по порядку (1, "A"), (2, "B").
Вторая вставка нарушит уникальность. После ошибки должна остаться только исходная строка.
Внешней транзакции нет. Ошибка должна выйти к вызывающему коду.
```

JDBC batch передаёт драйверу несколько операций вместе. Для вставки книг с разными ID и названиями удобно подготовить один SQL-шаблон. В этом примере обе книги должны сохраниться вместе.

```java
dsl.transaction(configuration -> {
    DSLContext tx = DSL.using(configuration);
    tx.batch(tx.insertInto(BOOK, BOOK.ID, BOOK.TITLE)
               .values((Integer) null, (String) null))
      .bind(1, "A")
      .bind(2, "B")
      .execute();
});
```

Параметры в `bind` идут в порядке ID, TITLE. После создания шаблона этот вызов принимает `Object...`, поэтому перестановка значений может обнаружиться только при выполнении. Ошибка второй вставки выходит из callback, и транзакция откатывает первую вставку вместе со второй при работе с транзакционной таблицей. Само объединение команд в batch такой гарантии не даёт.

Для разных готовых запросов есть `dsl.batch(query1, query2).execute()`. Для коллекции типизированных записей выбирают одну операцию по задаче: `batchInsert(records)`, `batchUpdate(records)` или `batchStore(records)`. `batchUpdate` обновляет записи, а `batchStore` выбирает вставку или обновление по правилам `store()` для каждой записи. Метод `execute()` возвращает массив JDBC-счётчиков. Если нужны ID созданных строк, проверьте поддержку многострочного INSERT с RETURNING в выбранной СУБД. Число сетевых обменов и выигрыш по времени зависят от драйвера. [Batch в jOOQ](https://www.jooq.org/doc/latest/manual/sql-execution/batch-execution/)

## Q15. (!) Что такое MULTISET и зачем нужны вложенные коллекции?

```text
Автор 1 написал две книги с одинаковыми названием и годом, у автора 2 книг нет.
Нужна одна строка на автора и список пар (название, год) без потери повторов.
Разрешён один запрос. Порядок книг не важен.
```

`MULTISET` (появился в `jOOQ` 3.15) – это конструктор, который собирает результат вложенного (не-скалярного) подзапроса в одну вложенную коллекцию прямо внутри строки родительского запроса. Это решает классическую проблему «to-many» отношений без N+1.

Идея: вы декларируете результат сразу в той форме, которая нужна клиенту – например, автор со списком его книг – и `jOOQ` типобезопасно маппит это в вложенные Java-объекты одним запросом.

```java
var authors =
    dsl.select(
            AUTHOR.FIRST_NAME,
            AUTHOR.LAST_NAME,
            multiset(
                select(BOOK.TITLE, BOOK.PUBLISHED_YEAR)
                .from(BOOK)
                .where(BOOK.AUTHOR_ID.eq(AUTHOR.ID))
            ).as("books")
        )
        .from(AUTHOR)
        .fetch();

// Для непустого результата authors.get(0).value3() имеет тип Result<Record2<String, Integer>>.
```

Почему это важно:

- **Нет N+1.** Вся вложенная структура приходит одним SQL-запросом, без отдельного запроса на каждого родителя.
- **Кратность.** Книги не размножают строки внешнего запроса. У первого автора в коллекции две одинаковые пары, у второго пустой список. Дубликаты внутри `MULTISET` сохраняются, если сам подзапрос их не устраняет.
- **Полная типобезопасность.** Вложенная коллекция типизирована, как и всё остальное.

Под капотом `MULTISET` редко поддерживается БД нативно – `jOOQ` эмулирует его через `SQL/JSON` или `SQL/XML` в зависимости от диалекта. С `Field.convertFrom()` (ad-hoc conversion API, тоже 3.15) вложенные коллекции легко маппятся в собственные типы.

**Подвох:** `MULTISET` мощный, но генерирует `JSON`/`XML`-агрегации – на очень больших объёмах вложенных данных стоит замерять план запроса.

Для проекции в DTO замените третье поле запроса выше на `books`. Тип конструктора должен совпадать с типами выбранных полей.

```java
record BookView(String title, Integer year) {}
Field<List<BookView>> books = DSL.multiset(
    DSL.select(BOOK.TITLE, BOOK.PUBLISHED_YEAR)
       .from(BOOK)
       .where(BOOK.AUTHOR_ID.eq(AUTHOR.ID))
).convertFrom(rows -> rows.map(Records.mapping(BookView::new))).as("books");
```

## Q16. Как лицензируется jOOQ?

```text
Коммерческий сервис на Java 21 выбирает редакцию jOOQ 3.21.10.
Одна установка работает с PostgreSQL 18, вторая с PostgreSQL 12.
Нужна официальная поддержка версии СУБД. Специальные функции платных редакций не требуются.
Какие требования нужно проверить для каждой установки?
```

В таблице редакций jOOQ 3.21.10 выбор зависит от диалекта, версии СУБД, версии Java и нужных возможностей библиотеки. Open Source Edition распространяется по Apache License 2.0. Её можно использовать в коммерческом сервисе. В матрице этой редакции PostgreSQL указан с поддержкой последних версий.

В [матрице СУБД](https://www.jooq.org/download/support-matrix) для ветки 3.21 минимальная версия PostgreSQL в OSS равна 18. Первая установка подходит. Для PostgreSQL 12 официальная поддержка в этой ветке указана в коммерческих редакциях. Возможность выполнить отдельный запрос ещё не означает поддержку версии. По [матрице JDK](https://www.jooq.org/download/support-matrix-jdk) открытый артефакт 3.21 требует Java 21. Для Java 17 пришлось бы отдельно выбирать совместимый артефакт. Для Oracle проверьте также редакцию самой СУБД, включая отдельную строку Express Edition.

Поставщик указывает цену коммерческих редакций за рабочее место разработчика. Перед выбором зафиксируйте требования проекта и сверьте их с актуальными условиями. [Редакции, лицензии и матрица диалектов jOOQ](https://www.jooq.org/download/)

## Q17. Как использовать jOOQ с Kotlin?

Kotlin может вызывать Java DSL jOOQ и использовать классы, сгенерированные для Java. Если нужны исходники на Kotlin, выберите `org.jooq.codegen.KotlinGenerator`. При включённой генерации POJO параметр `pojosAsKotlinDataClasses` задаёт форму класса, а `immutablePojos` управляет возможностью переназначать его свойства. В Kotlin допустим и `data class Book(var title: String)`. Такой объект можно изменить после создания.

Для собственной проекции достаточно Kotlin-класса с конструктором. Например, пусть ID книги в схеме имеет тип INTEGER NOT NULL, а название может отсутствовать.

```kotlin
// JDBC. BOOK.ID INTEGER NOT NULL, TITLE допускает NULL. Читаем прямо из BOOK.
// Сравните с тем же маппингом для AUTHOR LEFT JOIN BOOK
// по BOOK.AUTHOR_ID = AUTHOR.ID, если у автора нет книг.
data class BookSummary(val id: Int, val title: String?)

val books = dsl.select(BOOK.ID, BOOK.TITLE)
    .from(BOOK)
    .fetch { row -> BookSummary(requireNotNull(row[BOOK.ID]), row[BOOK.TITLE]) }
```

Здесь SQL задаёт форму результата, а лямбда явно связывает поля с аргументами конструктора. При LEFT JOIN поле с правой стороны может стать NULL даже при ограничении NOT NULL в исходной таблице. Для такой проекции тип свойства выбирают с учётом результата соединения. [Настройки генерации POJO](https://www.jooq.org/doc/latest/manual/code-generation/codegen-object-types/codegen-pojos/)

При прямом чтении ID каждой полученной строки задан. Для автора без книг `requireNotNull` получит `null` и выбросит `IllegalArgumentException`. Чтобы сохранить автора, можно представить отсутствие книги как `row[BOOK.ID]?.let { BookSummary(it, row[BOOK.TITLE]) }` при nullable-типе поля результата.

Вызов `fetch` через JDBC блокирует поток и внутри корутины. Для неблокирующего обращения нужен реактивный драйвер и выполнение запроса как [Publisher через R2DBC](https://www.jooq.org/doc/latest/manual/sql-execution/fetching/reactive-fetching/).

## Q18. Как jOOQ обеспечивает типобезопасность и почему это важно?

Типобезопасность `jOOQ` строится на двух механизмах: **генерация кода из схемы** и **типизированный fluent-DSL**.

1. **Имена и типы из схемы.** Колонка `BOOK.PUBLISHED_YEAR` – это `Field<Integer>`, сгенерированный из реальной схемы. Опечатка в имени колонки или сравнение строки с числом не скомпилируются.

2. **Шаги DSL.** Статический тип определяет доступные методы Java. Например, после `where` нельзя повторно вызвать `from`. Компилятор не проверяет все правила SQL.

```java
// В сгенерированной модели BOOK есть PUBLISHED_YEAR типа Field<Integer>.
// Рассмотрите строки независимо. Целевая СУБД PostgreSQL.
dsl.selectFrom(BOOK).where(BOOK.PUBLISHED_YEAR.eq("not a number"));
dsl.selectFrom(BOOK).where(BOOK.PUBLISH_YEARR.eq(2020));
dsl.selectFrom(BOOK).where(DSL.count().gt(1)).fetch();
```

В первой строке нет подходящей перегрузки `eq` для `String`. Во второй нет поля с указанным именем. IDE может подсказать правильное имя из модели. В третьей `count().gt(1)` даёт `Condition`, поэтому Java допускает вызов. PostgreSQL отвергнет агрегат в `WHERE` того же уровня. Для отбора групп нужен `HAVING`, как в Q7.

В типизированном DSL значения обычно передаются как bind-параметры. При встраивании значения jOOQ формирует литерал с экранированием для диалекта. В [Plain SQL](https://www.jooq.org/doc/latest/manual/sql-building/plain-sql/plain-sql-api/) вызывающий код отвечает за текст шаблона и передаёт данные отдельно. Например, `DSL.condition("published_year >= ?", 2020)` создаёт объект `Condition`, но Java не проверит написание имени внутри строки.

Компилятор видит снимок схемы. Если миграция уже удалила поле в базе, а приложение собрано со старой моделью, запрос может успешно собраться и завершиться ошибкой при выполнении. Проверяйте миграции и запросы на той же версии СУБД, которую используете в сервисе.

После переименования колонки регенерируйте модель. Ссылки на исчезнувшее Java-поле перестанут компилироваться, а строковый шаблон потребует отдельной проверки.

---

## See also

- [Вопросы на собеседовании: SQL](sql-interview.md) – основы SQL, на которые опирается DSL jOOQ
- [Вопросы на собеседовании: Hibernate](hibernate-interview.md) – ORM-альтернатива, с которой часто сравнивают jOOQ
- [Вопросы на собеседовании: PostgreSQL](postgresql-interview.md) – основная open-source БД для бесплатной редакции jOOQ
- [Вопросы на собеседовании: транзакции БД](database-transactions-interview.md) – транзакционная семантика, важная для jOOQ
- [Вопросы на собеседовании: Flyway и Liquibase](flyway-liquibase-interview.md) – миграции схемы, по которой генерируется код jOOQ
- [Вопросы на собеседовании: Spring Data JPA](../frameworks/spring/spring-data-jpa-interview.md) – репозиторный подход, часто комбинируемый с jOOQ
