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

`jOOQ` (Java Object Oriented Querying) — это библиотека, которая делает SQL первоклассным языком внутри Java: она генерирует типобезопасный fluent-DSL из реальной схемы БД, так что запросы выглядят как SQL, но проверяются компилятором. На собеседованиях `jOOQ` проверяют, чтобы понять, умеет ли кандидат выбирать SQL-centric инструмент вместо ORM там, где это оправдано, и насколько глубоко он владеет SQL.

Дата последнего обновления: 2026-06-25

## Полезные ссылки

### Официальная документация

- [jOOQ Manual](https://www.jooq.org/doc/latest/manual/) — основное руководство по библиотеке
- [Fetching](https://www.jooq.org/doc/latest/manual/sql-execution/fetching/) — все способы извлечения данных
- [Transaction management](https://www.jooq.org/doc/latest/manual/sql-execution/transaction-management/) — управление транзакциями
- [Dynamic SQL](https://www.jooq.org/doc/latest/manual/sql-building/dynamic-sql/) — динамическое построение запросов
- [MULTISET value constructor](https://www.jooq.org/doc/latest/manual/sql-building/column-expressions/multiset-value-constructor/) — вложенные коллекции
- [Licensing](https://www.jooq.org/legal/licensing) — модель лицензирования

### Статьи Baeldung

- [Baeldung: jOOQ](https://www.baeldung.com/jooq-with-spring) — туториал
- [Spring Boot Support for jOOQ](https://www.baeldung.com/spring-boot-support-for-jooq) — интеграция со Spring Boot
- [Getting Started with jOOQ](https://www.baeldung.com/jooq-intro) — основы и code generation
- [jOOQ and Kotlin](https://www.baeldung.com/kotlin/jooq) — использование с Kotlin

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
// Запрос выглядит почти как SQL, но проверяется компилятором
Result<Record2<String, Integer>> result =
    dsl.select(AUTHOR.FIRST_NAME, AUTHOR.AGE)
       .from(AUTHOR)
       .where(AUTHOR.AGE.gt(30))
       .orderBy(AUTHOR.FIRST_NAME)
       .fetch();
```

`jOOQ` — это **не ORM**. Он не управляет жизненным циклом сущностей, не делает lazy loading, не держит persistence context. Это типобезопасный построитель SQL плюс лёгкий маппинг результата в объекты.

Каждый вызов fetch() выполняет запрос. Если в цикле по авторам запрашивать книги отдельно, получится N+1. Чтобы получить авторов и книги за один запрос, можно явно выбрать JOIN или вложенную коллекцию (Q15).

## Q2. Что такое генерация кода в jOOQ и какие классы она создаёт?

Генерация кода (code generation) — это процесс, в котором инструмент `jooq-codegen` подключается к существующей схеме БД (или к DDL-скрипту) и генерирует Java-классы, отражающие таблицы, колонки и связи. Именно это даёт типобезопасность.

Генератор создаёт несколько видов классов:

| Тип класса | Что описывает | Пример |
|------------|---------------|--------|
| `Table` | Таблицу как объект DSL | `Author.AUTHOR`, статический референс `AUTHOR` |
| `TableField` | Колонку с типом | `AUTHOR.FIRST_NAME` типа `Field<String>` |
| `Record` | Строку конкретной таблицы | `AuthorRecord` |
| `POJO` (опционально) | Простой data-класс без DSL | `Author` |
| `DAO` (опционально) | Базовые CRUD-операции | `AuthorDao` |

Генерацию обычно запускают через Maven/Gradle-плагин, привязанный к фазе `generate-sources`:

```xml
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
            <password>secret</password>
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

**Итог:** code generation — это то, что превращает `jOOQ` из «ещё одного query-билдера» в типобезопасный инструмент: компилятор знает реальную структуру вашей БД.

## Q3. Что такое DSLContext и как строится fluent-запрос?

`DSLContext` — это центральная точка входа в `jOOQ`. Через него создаются все запросы; он держит `Configuration` (соединение/`DataSource`, SQL-диалект, настройки).

```java
// Создание вручную
DSLContext dsl = DSL.using(connection, SQLDialect.POSTGRES);

// Или через DataSource
DSLContext dsl = DSL.using(dataSource, SQLDialect.POSTGRES);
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

Каждый шаг возвращает следующий допустимый тип в цепочке — это и есть источник типобезопасности. Например, после `where(...)` нельзя вызвать `from(...)`, потому что компилятор не разрешит несуществующий переход.

```mermaid
flowchart LR
    A[DSLContext] --> B[select]
    B --> C[from]
    A --> S[selectFrom]
    S --> D[where / and / or]
    C --> D[where / and / or]
    D --> E[groupBy / having]
    E --> F[orderBy / limit]
    F --> G[fetch / fetchInto / fetchOne]
```

**Подвох:** в Spring Boot не создавайте `DSLContext` вручную через `DSL.using(connection)` — стартер уже даёт настроенный бин, который участвует в транзакциях Spring (см. Q12).

**Итог:** `DSLContext` — это объект, через который вы всегда начинаете запрос; fluent-цепочка отражает порядок SQL-клауз.

## Q4. (!) Чем jOOQ отличается от JPA/Hibernate и когда что выбирать?

Это разные парадигмы, а не «конкуренты за одну нишу». `Hibernate`/`JPA` — это ORM, который прячет SQL и работает с графом объектов; `jOOQ` — типобезопасный SQL-билдер, который SQL принимает и усиливает.

| Аспект | jOOQ | JPA / Hibernate |
|--------|------|-----------------|
| Парадигма | SQL-centric DSL | Object-centric ORM |
| Источник истины | Схема БД (database-first) | Сущности/маппинг |
| Контроль над SQL | Полный, видишь точный запрос | Частичный, SQL генерируется |
| Типобезопасность | Колонки и типы из схемы | JPQL/Criteria, меньше гарантий |
| Кеш 1-го/2-го уровня | Нет | Есть (persistence context, 2L cache) |
| Lazy loading | Нет | Есть |
| Сложный/специфичный SQL | Сильная сторона (CTE, window, JSON) | Слабая сторона, упирается в JPQL |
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

**Итог:** это не «или-или». `jOOQ` — про SQL и производительность запросов; `Hibernate` — про управление объектами. На senior-интервью важно сказать именно это, а не «jOOQ заменяет Hibernate».

## Q5. Чем jOOQ отличается от Spring Data JDBC и Spring Data JPA?

Все три уровня находятся на разной высоте абстракции над JDBC.

| Инструмент | Абстракция | Типобезопасность запросов | Маппинг объектов |
|------------|------------|---------------------------|------------------|
| `Spring Data JPA` | Высокая (ORM) | Низкая (строковый JPQL) | Полный ORM-маппинг, lazy |
| `Spring Data JDBC` | Средняя (простой ORM без lazy) | Низкая (строковый SQL) | Агрегаты, без persistence context |
| `jOOQ` | Низкая (SQL-DSL) | Высокая (DSL из схемы) | Лёгкий маппинг в Record/POJO |

- `Spring Data JPA` — даёт репозитории, derived queries, кеш, lazy loading; SQL скрыт.
- `Spring Data JDBC` — намеренно проще JPA: нет lazy loading и persistence context, работает с агрегатами, но запросы в `@Query` — обычные строки.
- `jOOQ` — не репозиторный фреймворк, а инструмент построения запросов; зато запросы проверяются компилятором.

Строковый SQL в @Query компилятор Java воспринимает как текст. У Spring Data JPA есть и другие способы задавать запросы, например спецификации на Criteria API со статической метамоделью. В jOOQ проверка обращения BOOK.TITLE работает, пока код использует поля сгенерированной модели. При переименовании столбца она обнаружит старую ссылку после обновления модели.

## Q6. Когда стоит выбрать jOOQ, а когда — нет?

Выбор зависит от природы приложения и от того, насколько команда владеет SQL.

**Выбирать `jOOQ`, когда:**

- Приложение data/report-centric: много сложных запросов, агрегаций, аналитики.
- Нужен полный контроль над SQL и его производительностью.
- Активно используются возможности конкретной СУБД (window-функции, CTE, `JSON`, upsert).
- Команда комфортно мыслит на SQL и хочет защиту компилятора вместо строковых запросов.

**Скорее не выбирать `jOOQ`, когда:**

- Классический CRUD-домен с богатым объектным графом — ORM даст меньше бойлерплейта.
- Нужны из коробки кеш 2-го уровня, lazy loading, автоматический dirty checking.
- В целевых БД присутствуют коммерческие СУБД (Oracle, SQL Server, DB2), а бюджета на коммерческую лицензию нет (см. Q16).
- Команда не хочет добавлять шаг генерации кода в сборку.

**Подвох на интервью:** не противопоставляйте `jOOQ` и ORM как взаимоисключающие. Часто правильный ответ — «оба в одном проекте»: ORM для агрегатов, `jOOQ` для отчётов.

**Итог:** `jOOQ` оправдан там, где SQL — центр приложения; для объектно-центричных CRUD-доменов чаще выигрывает ORM.

## Q7. Как строить SELECT с from/where/join/groupBy в jOOQ?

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

Группировка по ID и фамилии сохраняет разных авторов с одинаковой фамилией. Виды JOIN-ов выражаются методами: `join` (INNER), `leftJoin`, `rightJoin`, `fullOuterJoin`, `crossJoin`. Для соединения по внешнему ключу условие можно указать через `.on(...)`. CROSS JOIN строит все пары без условия ON.

```java
// LEFT JOIN с двумя таблицами
var rows = dsl.select(AUTHOR.FIRST_NAME, BOOK.TITLE)
              .from(AUTHOR)
              .leftJoin(BOOK).on(BOOK.AUTHOR_ID.eq(AUTHOR.ID))
              .fetch();
```

Полезные приёмы:

- `selectFrom(TABLE)` — короткая форма для выборки всех колонок одной таблицы (возвращает типизированный `Record` этой таблицы).
- `select(field1, field2)` — явный список колонок (типизированный `Record2`, `Record3` и т.д.).
- Агрегаты и функции — через `DSL.count()`, `DSL.sum(...)`, `DSL.max(...)`.

**Подвох:** условия (`Condition`) можно собирать и комбинировать как объекты (см. Q13), а не только инлайном — это основа динамического SQL.

**Итог:** DSL зеркалит SQL-синтаксис, поэтому если вы знаете SQL — вы уже знаете `jOOQ`.

## Q8. (!) Чем различаются fetch, fetchInto, fetchOne и fetchOptional?

Эти методы определяют, **как** результат запроса материализуется. Выбор зависит от того, сколько строк вы ожидаете и в какой тип хотите маппить.

| Метод | Возвращает | Поведение при количестве строк |
|-------|------------|--------------------------------|
| `fetch()` | `Result<Record>` (список) | Любое число строк |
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

// Ровно одна или ноль (но не больше одной — иначе TooManyRowsException)
BookRecord one = dsl.selectFrom(BOOK).where(BOOK.ID.eq(1)).fetchOne();

// Безопасный вариант с Optional
Optional<BookRecord> opt = dsl.selectFrom(BOOK).where(BOOK.ID.eq(1)).fetchOptional();
```

Для простого изменяемого POJO можно создать открытый конструктор без аргументов и сеттеры, соответствующие именам полей результата. Если запрос возвращает вычисляемый столбец, задайте ему псевдоним или укажите маппинг явно через лямбду.

**Подвохи:**

- `fetchOne()` бросает `TooManyRowsException` при >1 строке — не используйте его там, где запрос может вернуть несколько.
- `fetchOne()` возвращает `null` при 0 строках; `fetchOptional()` безопаснее для «может не быть».
- `fetchAny()` не бросает исключение на множестве строк — он возвращает первую строку результата.

**Итог:** `fetch`/`fetchInto` — для коллекций, `fetchOne`/`fetchOptional` — для одиночных результатов; `Optional`-версии предпочтительнее для «возможно отсутствует».

## Q9. Чем Record отличается от POJO и когда что использовать?

Тип записи зависит от проекции. В этом примере генератор знает первичный ключ таблицы BOOK. Выборка всей строки даёт BookRecord с операциями записи. Выборка двух полей даёт Record2 с двумя значениями.

```java
BookRecord book = dsl.selectFrom(BOOK).where(BOOK.ID.eq(42)).fetchSingle();
book.setTitle("Новое название");
book.store();

var titles = dsl.select(BOOK.ID, BOOK.TITLE).from(BOOK).fetch();
```

Вызов fetchSingle() требует ровно одну строку. После чтения запись book привязана к конфигурации, через которую store() выполняет SQL. У проекции из второго запроса метода store() нет.

Для передачи за пределы слоя доступа к данным можно выбрать DTO. Например, fetchInto(Book.class) материализует список объектов Book. Изменение поля такого объекта само по себе SQL не выполняет. Чтобы записать новое название, репозиторий может явно вызвать update(BOOK) с условием по ключу. [Контракт UpdatableRecord](https://www.jooq.org/javadoc/latest/org.jooq/org/jooq/UpdatableRecord.html)

## Q10. Как выполнять CRUD через UpdatableRecord?

Сгенерированный `UpdatableRecord` представляет строку таблицы с основным уникальным ключом. По этому ключу jOOQ может адресовать одну строку для обновления или удаления. Рассмотрим таблицу BOOK с первичным ключом ID, который приложение назначает само.

```java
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

Для `store()` и `delete()` нужна привязанная конфигурация. Если запись отсоединили, её можно привязать через `attach(dsl.configuration())`. Для обновления всех книг одного автора достаточно одного `dsl.update(BOOK).set(...).where(...).execute()`. Предварительно загружать записи для такой операции не требуется. [Контракт UpdatableRecord](https://www.jooq.org/javadoc/latest/org.jooq/org/jooq/UpdatableRecord.html)

## Q11. (!) Как управлять транзакциями в jOOQ?

У `jOOQ` есть собственный транзакционный API, и при этом он умеет интегрироваться с транзакциями Spring.

**Собственный API `jOOQ`** — лямбда-ориентированный. Нормальное завершение лямбды коммитит, исключение — откатывает:

```java
// Без возвращаемого значения
dsl.transaction(configuration -> {
    DSLContext ctx = DSL.using(configuration);
    ctx.insertInto(AUTHOR, AUTHOR.FIRST_NAME).values("John").execute();
    ctx.insertInto(AUTHOR, AUTHOR.FIRST_NAME).values("Jane").execute();
});

// С возвращаемым значением
int inserted = dsl.transactionResult(configuration -> {
    DSLContext ctx = DSL.using(configuration);
    int r = ctx.insertInto(AUTHOR, AUTHOR.FIRST_NAME).values("John").execute();
    return r;
});
```

Важная деталь дизайна: внутри лямбды нужно работать через **локально переданную** `Configuration` (`DSL.using(configuration)`), а не через глобальный `DSLContext` — это и обеспечивает корректную транзакционную область, в том числе вложенные транзакции (savepoints).

**Интеграция со Spring** — чаще всего на практике именно так. При использовании `spring-boot-starter-jooq` бин `DSLContext` подключается к Spring-управляемому соединению. Тогда транзакциями управляет Spring через `@Transactional`, а `jOOQ`-запросы автоматически в неё попадают:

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

**Подвох:** не смешивайте `dsl.transaction(...)` и `@Transactional` бессистемно — выберите один уровень управления. В Spring-приложениях обычно полагаются на `@Transactional`.

**Итог:** у `jOOQ` есть лямбда-API (`transaction`/`transactionResult`), но в Spring-проектах транзакциями обычно рулит `@Transactional`, а `jOOQ` к ним прозрачно подключается.

## Q12. Как интегрировать jOOQ со Spring Boot?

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
- Оборачивает SQL-исключения `jOOQ` в иерархию `DataAccessException` Spring (через `JooqExceptionTranslator`).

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

```mermaid
flowchart TD
    A[spring-boot-starter-jooq] --> B[DSLContext bean]
    B --> C[Spring-managed DataSource]
    C --> D[Transaction-aware Connection]
    B --> E[Auto-detected SQLDialect]
    B --> F[JooqExceptionTranslator → DataAccessException]
```

**Подвох:** для коммерческих диалектов (Oracle/SQL Server) автодетекта диалекта open-source-версией может быть недостаточно — там нужна коммерческая редакция `jOOQ` (см. Q16).

**Итог:** со стартером достаточно инжектить `DSLContext` — соединение, транзакции, диалект и трансляция исключений настраиваются автоматически.

## Q13. Как строить динамический SQL в jOOQ?

Поскольку запрос в `jOOQ` — это обычные Java-объекты, а не строки, условия можно собирать программно. Это одна из сильнейших сторон библиотеки.

`Condition` — это объект; его можно накапливать в цикле или по `if`-ам:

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

Если ни один фильтр не задан, `noCondition()` оставляет запрос без WHERE. Это подходит для поиска по всему каталогу. Если пустой список разрешённых ID должен дать ноль строк, начните объединение через OR с `DSL.falseCondition()`. Для объединения через AND нейтрален `DSL.trueCondition()`. SQL-представление логических констант зависит от диалекта.

В примере `likeIgnoreCase` принимает значение шаблона. Символы `%` и `_` в пользовательском вводе сохраняют смысл шаблонов LIKE. Для поиска буквального текста внутри названия используйте `BOOK.TITLE.containsIgnoreCase(title)`. [Опциональные условия](https://www.jooq.org/doc/latest/manual/sql-building/dynamic-sql/no-condition/)

## Q14. Как выполнять batch-операции в jOOQ?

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

Для разных готовых запросов есть `dsl.batch(query1, query2).execute()`. Для коллекции типизированных записей выбирают одну операцию по задаче: `batchInsert(records)`, `batchUpdate(records)` или `batchStore(records)`. Метод `execute()` возвращает массив JDBC-счётчиков. Если нужны ID созданных строк, проверьте поддержку многострочного INSERT с RETURNING в выбранной СУБД. Число сетевых обменов и выигрыш по времени зависят от драйвера. [Batch в jOOQ](https://www.jooq.org/doc/latest/manual/sql-execution/batch-execution/)

## Q15. (!) Что такое MULTISET и зачем нужны вложенные коллекции?

`MULTISET` (появился в `jOOQ` 3.15) — это конструктор, который собирает результат вложенного (не-скалярного) подзапроса в одну вложенную коллекцию прямо внутри строки родительского запроса. Это решает классическую проблему «to-many» отношений без N+1.

Идея: вы декларируете результат сразу в той форме, которая нужна клиенту — например, автор со списком его книг — и `jOOQ` типобезопасно маппит это в вложенные Java-объекты одним запросом.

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

// authors.get(0).value3() — это вложенный Result<Record2<String,Integer>> (список книг)
```

Почему это важно:

- **Нет N+1.** Вся вложенная структура приходит одним SQL-запросом, без отдельного запроса на каждого родителя.
- **Нет ручной дедупликации.** При JOIN-подходе пришлось бы схлопывать декартово произведение вручную; `MULTISET` отдаёт уже структурированный результат.
- **Полная типобезопасность.** Вложенная коллекция типизирована, как и всё остальное.

Под капотом `MULTISET` редко поддерживается БД нативно — `jOOQ` эмулирует его через `SQL/JSON` или `SQL/XML` в зависимости от диалекта. С `Field.convertFrom()` (ad-hoc conversion API, тоже 3.15) вложенные коллекции легко маппятся в собственные типы.

**Подвох:** `MULTISET` мощный, но генерирует `JSON`/`XML`-агрегации — на очень больших объёмах вложенных данных стоит замерять план запроса.

**Итог:** `MULTISET` — это типобезопасный способ получить вложенные коллекции (родитель + дети) одним запросом без N+1 и ручной дедупликации; одна из «фишек» `jOOQ`, которую трудно повторить в ORM.

## Q16. Как лицензируется jOOQ?

В таблице редакций jOOQ 3.21.10 выбор зависит от диалекта, версии СУБД, версии Java и нужных возможностей библиотеки. Open Source Edition распространяется по Apache License 2.0. Её можно использовать в коммерческом сервисе. В матрице этой редакции PostgreSQL указан с поддержкой последних версий.

Например, для нового сервиса на PostgreSQL сначала сверьте целевую версию БД с матрицей Open Source Edition. Если заказчик требует поддержку PostgreSQL 12, проверьте диапазон версий платных редакций. В матрице Express для PostgreSQL указан диапазон от 9.3. Для Oracle отдельно проверьте редакцию самой СУБД: строка Oracle Express Edition имеет собственные условия поддержки.

Поставщик указывает цену коммерческих редакций за рабочее место разработчика. Перед выбором зафиксируйте требования проекта и сверьте их с актуальными условиями. [Редакции, лицензии и матрица диалектов jOOQ](https://www.jooq.org/download/)

## Q17. Как использовать jOOQ с Kotlin?

Kotlin может вызывать Java DSL jOOQ и использовать классы, сгенерированные для Java. Если нужны исходники на Kotlin, выберите `org.jooq.codegen.KotlinGenerator`. При включённой генерации POJO параметр `pojosAsKotlinDataClasses` задаёт форму класса, а `immutablePojos` управляет возможностью переназначать его свойства. В Kotlin допустим и `data class Book(var title: String)`. Такой объект можно изменить после создания.

Для собственной проекции достаточно Kotlin-класса с конструктором. Например, пусть ID книги в схеме имеет тип INTEGER NOT NULL, а название может отсутствовать.

```kotlin
data class BookSummary(val id: Int, val title: String?)

val books = dsl.select(BOOK.ID, BOOK.TITLE)
    .from(BOOK)
    .fetch { row -> BookSummary(requireNotNull(row[BOOK.ID]), row[BOOK.TITLE]) }
```

Здесь SQL задаёт форму результата, а лямбда явно связывает поля с аргументами конструктора. При LEFT JOIN поле с правой стороны может стать NULL даже при ограничении NOT NULL в исходной таблице. Для такой проекции тип свойства выбирают с учётом результата соединения. [Настройки генерации POJO](https://www.jooq.org/doc/latest/manual/code-generation/codegen-object-types/codegen-pojos/)

## Q18. Как jOOQ обеспечивает типобезопасность и почему это важно?

Типобезопасность `jOOQ` строится на двух механизмах: **генерация кода из схемы** и **типизированный fluent-DSL**.

1. **Имена и типы из схемы.** Колонка `BOOK.PUBLISHED_YEAR` — это `Field<Integer>`, сгенерированный из реальной схемы. Опечатка в имени колонки или сравнение строки с числом не скомпилируются.

2. **Типизированные шаги DSL.** Каждый метод цепочки возвращает только допустимые следующие типы, поэтому невалидный SQL-«синтаксис» отлавливается компилятором.

```java
// Не скомпилируется: PUBLISHED_YEAR это Integer, нельзя сравнить со String
dsl.selectFrom(BOOK).where(BOOK.PUBLISHED_YEAR.eq("not a number")); // ошибка компиляции

// Не скомпилируется: такой колонки нет в сгенерированном классе
dsl.selectFrom(BOOK).where(BOOK.PUBLISH_YEARR.eq(2020)); // ошибка компиляции
```

Почему это ценно по сравнению со строковыми запросами (`@Query`, нативный SQL, JPQL):

- Ошибки имён/типов всплывают на **компиляции**, а не в проде.
- Рефакторинг схемы (переименование колонки → регенерация кода) ломает компиляцию во всех местах использования — вы их сразу видите.
- IDE даёт автодополнение по реальным колонкам.
- Защита от SQL-инъекций: значения уходят как bind-параметры, а не конкатенацией строк.

Компилятор видит снимок схемы. Если миграция уже удалила поле в базе, а приложение собрано со старой моделью, запрос может успешно собраться и завершиться ошибкой при выполнении. Проверяйте миграции и запросы на той же версии СУБД, которую используете в сервисе.

**Trade-off:** цена — шаг генерации кода в сборке и необходимость регенерации при изменении схемы. Для большинства команд это окупается надёжностью.

**Итог:** `jOOQ` сдвигает ошибки SQL с рантайма на этап компиляции за счёт кодогенерации из схемы и типизированного DSL — это его главное преимущество над строковыми запросами.

---

## See also

- [Вопросы на собеседовании: SQL](sql-interview.md) — основы SQL, на которые опирается DSL jOOQ
- [Вопросы на собеседовании: Hibernate](hibernate-interview.md) — ORM-альтернатива, с которой часто сравнивают jOOQ
- [Вопросы на собеседовании: PostgreSQL](postgresql-interview.md) — основная open-source БД для бесплатной редакции jOOQ
- [Вопросы на собеседовании: транзакции БД](database-transactions-interview.md) — транзакционная семантика, важная для jOOQ
- [Вопросы на собеседовании: Flyway и Liquibase](flyway-liquibase-interview.md) — миграции схемы, по которой генерируется код jOOQ
- [Вопросы на собеседовании: Spring Data JPA](../frameworks/spring/spring-data-jpa-interview.md) — репозиторный подход, часто комбинируемый с jOOQ
