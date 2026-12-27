---
title: "Вопросы на собеседовании: Spring Data JPA"
description: "Полное покрытие Spring Data JPA: репозитории, @Query, Specifications, проекции, аудит, пагинация, жизненный цикл сущностей, N+1, производительность."
tags:
  - interview
  - frameworks
  - spring-data-jpa-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Data JPA"
  - "Spring Data JPA interview"
  - "Spring Data JPA собеседование"
prerequisites:
  - "[[spring-data-jpa]]"
next: []
updated: "2026-10-07"
---
# Вопросы на собеседовании: `Spring Data JPA`

Полное покрытие `Spring Data JPA`: репозитории, `@Query`, `Specifications`, проекции, аудит, пагинация, жизненный цикл сущностей, N+1, производительность.

**`Spring Data JPA`** — подпроект `Spring Data`, который радикально упрощает работу с `JPA`-репозиториями. На собеседованиях это одна из самых частых тем для Java-backend-разработчиков: от базовых вопросов про иерархию репозиториев до глубоких — про N+1, блокировки и оптимизацию запросов. Тесно связан с [Hibernate](../../databases/hibernate-interview.md) как реализацией `JPA`.

## Полезные ссылки

### Официальная документация

- [Spring Data JPA Reference](https://docs.spring.io/spring-data/jpa/reference/) — актуальная документация
- [Jakarta Persistence Specification](https://jakarta.ee/specifications/persistence/) — спецификация JPA
- [Hibernate ORM Documentation](https://hibernate.org/orm/documentation/) — документация Hibernate

### Baeldung

- [Introduction to Spring Data JPA](https://www.baeldung.com/the-persistence-layer-with-spring-data-jpa) — основы: репозитории, иерархия интерфейсов
- [Spring Data JPA @Query](https://www.baeldung.com/spring-data-jpa-query) — JPQL и нативные запросы через @Query
- [Derived Query Methods in Spring Data JPA](https://www.baeldung.com/spring-data-derived-queries) — методы запросов по именованию
- [REST Query Language with Spring Data JPA Specifications](https://www.baeldung.com/rest-api-search-language-spring-data-specifications) — динамические запросы через Specification
- [Joining Tables With Spring Data JPA Specifications](https://www.baeldung.com/spring-jpa-joining-tables) — JOIN через Specification API
- [Spring Data JPA Query by Example](https://www.baeldung.com/spring-data-query-by-example) — запросы через объект-образец
- [Types of JPA Queries](https://www.baeldung.com/jpa-queries) — обзор всех типов JPA-запросов

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы Spring Data JPA**
- [Q1. (!) Что такое `Spring Data JPA` и зачем он нужен?](#q1--что-такое-spring-data-jpa-и-зачем-он-нужен)
- [Q2. (!) Какова иерархия репозиториев в `Spring Data`?](#q2--какова-иерархия-репозиториев-в-spring-data)
- [Q3. Что такое `JPQL` и чем он отличается от `SQL`?](#q3-что-такое-jpql-и-чем-он-отличается-от-sql)
- [Q4. Как Spring Data JPA 4.1.1 реализует методы репозитория при обычном запуске и с AOT?](#q4-как-spring-data-jpa-411-реализует-методы-репозитория-при-обычном-запуске-и-с-aot)

**Query Methods и @Query**
- [Q5. (!) Что такое `Query Methods` и какие ключевые слова поддерживаются?](#q5--что-такое-query-methods-и-какие-ключевые-слова-поддерживаются)
- [Q6. (!) Как работает аннотация `@Query`?](#q6--как-работает-аннотация-query)
- [Q7. Как выполнять нативные `SQL`-запросы?](#q7-как-выполнять-нативные-sql-запросы)
- [Q8. Что такое `@Modifying` и когда его использовать?](#q8-что-такое-modifying-и-когда-его-использовать)
- [Q9. Как использовать `@Query` с `SpEL`?](#q9-как-использовать-query-с-spel)

**Транзакции и блокировки**
- [Q10. (!) Что такое `@Transactional` и как она работает через прокси?](#q10--что-такое-transactional-и-как-она-работает-через-прокси)
- [Q11. (!) Как работает `propagation` транзакций?](#q11--как-работает-propagation-транзакций)
- [Q12. (!) Что такое `@Lock` и стратегии блокировок?](#q12--что-такое-lock-и-стратегии-блокировок)

**Проекции и DTO**
- [Q13. (!) Что такое `Projections` и какие виды бывают?](#q13--что-такое-projections-и-какие-виды-бывают)
- [Q14. Как использовать динамические проекции?](#q14-как-использовать-динамические-проекции)

**Пагинация и сортировка**
- [Q15. (!) Как работает пагинация в `Spring Data JPA`?](#q15--как-работает-пагинация-в-spring-data-jpa)
- [Q16. В чём разница между `Page`, `Slice` и `List`?](#q16-в-чём-разница-между-page-slice-и-list)

**Specifications и динамические запросы**
- [Q17. (!) Что такое `Specifications` и как их использовать?](#q17--что-такое-specifications-и-как-их-использовать)

**Аудит**
- [Q18. (!) Как работает `Auditing` в `Spring Data JPA`?](#q18--как-работает-auditing-в-spring-data-jpa)

**Жизненный цикл сущностей**
- [Q19. (!) Какие состояния имеет сущность в `JPA`?](#q19--какие-состояния-имеет-сущность-в-jpa)
- [Q20. Что такое `@EntityListeners` и callback-методы жизненного цикла?](#q20-что-такое-entitylisteners-и-callback-методы-жизненного-цикла)
- [Q21. Что такое `FlushMode` и когда его менять?](#q21-что-такое-flushmode-и-когда-его-менять)

**Fetch стратегии и N+1**
- [Q22. (!) Что такое `FetchType LAZY` vs `EAGER`?](#q22--что-такое-fetchtype-lazy-vs-eager)
- [Q23. (!) Что такое N+1 проблема и как её решить?](#q23--что-такое-n1-проблема-и-как-её-решить)
- [Q24. Что такое `@EntityGraph` и как он работает?](#q24-что-такое-entitygraph-и-как-он-работает)

**Связи и каскады**
- [Q25. Что такое `CascadeType` и когда применять каскады?](#q25-что-такое-cascadetype-и-когда-применять-каскады)
- [Q26. Что такое `@Embedded` и `@Embeddable`?](#q26-что-такое-embedded-и-embeddable)

**Наследование**
- [Q27. Как работает наследование сущностей (`JPA Inheritance`)?](#q27-как-работает-наследование-сущностей-jpa-inheritance)

**Batch-обработка и производительность**
- [Q28. (!) Как работает batch-обработка?](#q28--как-работает-batch-обработка)
- [Q29. Как настроить второуровневый кэш (`L2 cache`)?](#q29-как-настроить-второуровневый-кэш-l2-cache)

**Soft Delete и фильтры**
- [Q30. Что такое `Soft Delete` и как реализовать?](#q30-что-такое-soft-delete-и-как-реализовать)
- [Q31. Что такое `Hibernate Filters`?](#q31-что-такое-hibernate-filters)

**Custom Repositories**
- [Q32. Как создать custom repository implementation?](#q32-как-создать-custom-repository-implementation)
- [Q33. Что такое derived delete и `deleteBy`?](#q33-что-такое-derived-delete-и-deleteby)

**Тестирование**
- [Q34. (!) Как тестировать `Spring Data JPA` репозитории?](#q34--как-тестировать-spring-data-jpa-репозитории)

**Best Practices**
- [Q35. Какие best practices для производительности `JPA`?](#q35-какие-best-practices-для-производительности-jpa)

**Продвинутые возможности**
- [Q36. (!) Как работают derived query methods и каков их синтаксис?](#q36--как-работают-derived-query-methods-и-каков-их-синтаксис)
- [Q37. (!) Как использовать `Specification` API для построения динамических запросов?](#q37--как-использовать-specification-api-для-построения-динамических-запросов)
- [Q38. (!) Как работают `Projection`-интерфейсы в Spring Data JPA?](#q38--как-работают-projection-интерфейсы-в-spring-data-jpa)
- [Q39. (!) Где Spring Data JPA Auditing не срабатывает и как учитывать фоновые операции?](#q39--где-spring-data-jpa-auditing-не-срабатывает-и-как-учитывать-фоновые-операции)
- [Q40. (!) Как интегрировать `Flyway` со Spring Data JPA?](#q40--как-интегрировать-flyway-со-spring-data-jpa)
- [Q41. (!) Как работает `@EntityGraph` и когда он предпочтительнее `JOIN FETCH`?](#q41--как-работает-entitygraph-и-когда-он-предпочтительнее-join-fetch)
- [Q42. Как корректно использовать `@Modifying` с `@Query` для bulk-операций?](#q42-как-корректно-использовать-modifying-с-query-для-bulk-операций)
- [Q43. (!) Что такое Scroll API и keyset-пагинация в Spring Data (`ScrollPosition`)?](#q43--что-такое-scroll-api-и-keyset-пагинация-в-spring-data-scrollposition)

---

## Q1. (!) Что такое `Spring Data JPA` и зачем он нужен?

**`Spring Data JPA`** — надстройка над `JPA` (`Jakarta Persistence API`), которая избавляет от boilerplate при работе с репозиториями: вы объявляете интерфейс, а реализацию `Spring` генерирует сам. Это подпроект `Spring Data`, специализированный под реляционные БД через `ORM`.

Главная боль, которую он решает: в «голом» `JPA` для каждого репозитория приходилось писать класс с инжектированным `EntityManager` и вручную собирать запросы. `Spring Data JPA` убирает этот слой целиком.

**Что даёт:**
- Автоматическая реализация репозиториев по интерфейсу — не нужен `@Repository`-класс с `EntityManager`
- Генерация запросов по именам методов (`findByEmail`, `countByStatus`) — без единой строки SQL
- Встроенная поддержка пагинации, сортировки, `Specifications`
- Интеграция с `@Transactional`, аудитом, кэшированием

```java
// Минимальный рабочий пример — ни одной строки реализации
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    private String firstName;
    private String lastName;

    @Enumerated(EnumType.STRING)
    private UserStatus status;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<Order> orders = new ArrayList<>();

    // getters, setters
}

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByStatusAndLastName(UserStatus status, String lastName);
    boolean existsByEmail(String email);
    Page<User> findByStatus(UserStatus status, Pageable pageable);
}
```

```java
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Transactional
    public User createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }
        User user = new User();
        user.setEmail(request.email());
        user.setFirstName(request.firstName());
        user.setStatus(UserStatus.ACTIVE);
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public Page<User> findActiveUsers(Pageable pageable) {
        return userRepository.findByStatus(UserStatus.ACTIVE, pageable);
    }
}
```

На собеседовании важно показать, что `Spring Data JPA` — это не замена `JPA`, а надстройка. Под капотом используется [Hibernate](../../databases/hibernate-interview.md) (или другая реализация `JPA`), `Spring Data` лишь генерирует реализацию репозиториев.

## Q2. (!) Какова иерархия репозиториев в `Spring Data`?

> [!quiz-input]
> ```java
> // Spring Data JPA 4.1.1. Сравните операции по наследованию.
> interface Accounts extends Repository<User, Long> {}
> interface Orders extends CrudRepository<Order, Long> {}
> interface Products extends PagingAndSortingRepository<Product, Long> {}
> interface Customers extends JpaRepository<Customer, Long> {}
> ```

Какие операции доступны каждому интерфейсу по наследованию в Spring Data JPA 4.1.1?

Иерархия интерфейсов репозиториев — от общего к конкретному:

```mermaid
graph TD
    R["Repository&lt;T, ID&gt;<br/>маркерный интерфейс"] --> CR["CrudRepository&lt;T, ID&gt;<br/>save, findById, delete, count"]
    CR --> LCR["ListCrudRepository&lt;T, ID&gt;<br/>findAll() → List"]
    R --> PSR["PagingAndSortingRepository&lt;T, ID&gt;<br/>findAll(Pageable), findAll(Sort)"]
    PSR --> LPSR["ListPagingAndSortingRepository&lt;T, ID&gt;"]
    LPSR --> JPR["JpaRepository&lt;T, ID&gt;<br/>flush, saveAllAndFlush,<br/>deleteAllInBatch, getReferenceById"]

    LCR --> JPR
    QBE["QueryByExampleExecutor&lt;T&gt;"] --> JPR

    style JPR fill:#e1f5fe,stroke:#0277bd
    style R fill:#fff3e0,stroke:#e65100
```

```java
// CrudRepository — базовый CRUD
public interface CrudRepository<T, ID> extends Repository<T, ID> {
    <S extends T> S save(S entity);
    Optional<T> findById(ID id);
    Iterable<T> findAll();
    long count();
    void deleteById(ID id);
    boolean existsById(ID id);
}

// JpaRepository — расширяет всё + JPA-специфичные методы
public interface JpaRepository<T, ID> extends
        ListCrudRepository<T, ID>,
        ListPagingAndSortingRepository<T, ID>,
        QueryByExampleExecutor<T> {

    void flush();
    <S extends T> S saveAndFlush(S entity);
    void deleteAllInBatch();
    T getReferenceById(ID id); // ссылка на сущность, момент обращения к БД зависит от провайдера
}
```

Начиная со Spring Data 3.0 CRUD и пагинация образуют отдельные ветви. `JpaRepository` объединяет их через интерфейсы с результатами в виде списков и дополнительно поддерживает Query by Example. `Repository` — пустой маркер, `CrudRepository` даёт базовый CRUD, `PagingAndSortingRepository` добавляет пагинацию и сортировку, а `JpaRepository` — JPA-специфику (`flush`, batch-удаление, `getReferenceById`). Чем выше по иерархии наследуетесь, тем меньше методов получаете в API репозитория.

**Когда что использовать:**
- `CrudRepository` — когда нужен минимум (микросервис с простыми операциями)
- `JpaRepository` — стандартный выбор для большинства проектов (пагинация, `flush`, batch-удаление)
- `Repository` — маркерный интерфейс, когда хочется объявить только конкретные методы и не тащить весь CRUD в публичный API

[Spring Data JPA 3.0](https://docs.spring.io/spring-data/jpa/docs/3.0.0/reference/html/index.html).

## Q3. Что такое `JPQL` и чем он отличается от `SQL`?

**JPQL** (`Java Persistence Query Language`) — язык запросов `JPA`, который оперирует **сущностями и их Java-полями**, а не таблицами и колонками БД. Вы пишете запрос в терминах объектной модели, а провайдер `JPA` транслирует его в `SQL` под конкретный диалект БД.

Стандартный `JPQL` меньше привязан к схеме и диалекту БД, поэтому запрос проще переносить при сохранении той же модели сущностей и поддержке возможностей провайдером. Синтаксис и набор функций ограничены спецификацией. Hibernate HQL расширяет JPQL, в частности поддерживает оконные функции и CTE, но такой запрос уже зависит от провайдера и возможностей целевой БД.

| Аспект | JPQL | SQL |
|--------|------|-----|
| Оперирует | Сущностями (`User`) | Таблицами (`users`) |
| Поля | `u.firstName` | `u.first_name` |
| Наследование | Полиморфные запросы | Нет |
| Переносимость | Выше в пределах стандартного JPQL и возможностей провайдера | Зависит от диалекта БД |
| Функции | Набор стандарта; у провайдера могут быть расширения | Возможности целевой БД |

```java
@Query("SELECT u FROM User u WHERE u.status = :status AND u.lastName LIKE :pattern")
List<User> findActiveByLastName(@Param("status") UserStatus status,
                                 @Param("pattern") String pattern);
@Query(value = "SELECT * FROM users WHERE status = :status AND last_name LIKE :pattern",
       nativeQuery = true)
List<User> findActiveByLastNameNative(@Param("status") String status,
                                      @Param("pattern") String pattern);
```

Для запросов, которые неудобно выразить через `Query Methods`, используйте стандартный `JPQL`, если важна переносимость. Для CTE и оконных функций можно выбрать расширения Hibernate HQL, учитывая зависимость от провайдера и диалекта; для возможностей конкретной БД используйте нативный `SQL`. [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2); [Hibernate HQL 7.0](https://docs.hibernate.org/orm/7.0/querylanguage/html_single/).

## Q4. Как Spring Data JPA 4.1.1 реализует методы репозитория при обычном запуске и с AOT?

> [!quiz-input]
> ```java
> // UserSearchImpl implements UserSearch и обнаружен в области сканирования
> // по стандартному суффиксу Impl. Сравните обычный запуск и сборку
> // с включённым Spring AOT для JPA-репозиториев на Hibernate.
> interface UserSearch {
>     void refreshSearchIndex(long userId);
> }
>
> interface UserRepository extends JpaRepository<User, Long>, UserSearch {
>     Optional<User> findByEmail(String email);
> }
> ```

Сравните унаследованный `save`, `findByEmail` и метод подключённого пользовательского фрагмента `refreshSearchIndex`.

<a id="q4-как-spring-data-jpa-создаёт-реализацию-репозиториев"></a>

В обычном запуске приложения `Spring` сканирует интерфейсы-репозитории и создаёт для каждого **прокси-объект**. Базовый CRUD при этом делегируется в готовый класс `SimpleJpaRepository`, query methods превращаются в запросы, а `refreshSearchIndex` делегируется подключённой реализации пользовательского фрагмента.

Понимание этого механизма помогает на собеседовании объяснить, почему интерфейс без реализации «волшебным образом» работает: магии нет — есть фабрика прокси и парсер имён методов.

```mermaid
graph LR
    A["@EnableJpaRepositories<br/>сканирование пакета"] --> B["JpaRepositoryFactoryBean<br/>фабрика для каждого интерфейса"]
    B --> C["SimpleJpaRepository<br/>базовая реализация CRUD"]
    B --> D["Query Method Parser<br/>разбор имён методов"]
    D --> E["PartTree<br/>дерево предикатов"]
    E --> F["JPQL в Spring Data JPA 4.x<br/>сгенерированный запрос"]

    style C fill:#c8e6c9,stroke:#2e7d32
    style F fill:#e1f5fe,stroke:#0277bd
```

Процесс:
1. `@EnableJpaRepositories` (автоматически включена в `Spring Boot`) запускает сканирование
2. Для каждого интерфейса создаётся `JpaRepositoryFactoryBean`
3. Методы `CrudRepository` делегируются в `SimpleJpaRepository` (которая использует `EntityManager`)
4. При выводе из имени `PartTree` разбирает метод (например, `findByEmail`). В Spring Data JPA 4.x `JpaQueryCreator` строит JPQL. В ветке 3.x для этого использовался Criteria API
5. Методы с `@Query` — напрямую в `JPQL` или нативный `SQL`

**AOT-режим в Spring Data JPA 4.1.1** переносит анализ и генерацию реализаций *подходящих query methods* на этап сборки. Он поддерживает derived methods, `@Query`/`@NativeQuery`, named queries и ряд других форм; для них создаются исходники фрагмента репозитория и JSON-метаданные. Базовый CRUD и методы, реализованные пользовательским fragment, этим механизмом не заменяются. AOT может ускорить запуск и обычного JVM-приложения, не только native image, но часть решений (например, диалект БД) фиксируется при сборке. AOT-оптимизация JPA-репозиториев в 4.1.1 поддерживает Hibernate. По умолчанию она собирает метаданные через in-memory Hibernate без обращения к рабочей БД; при необходимости можно включить использование `EntityManagerFactory` через `spring.aot.jpa.repositories.use-entitymanager=true`. Ограничения 4.1.1: `ScrollPosition`/keyset и dynamic projections не генерируются; для `QueryRewriter` поддерживается класс с конструктором без аргументов. Получение `QueryRewriter` из Spring-контекста в этом AOT-механизме не поддерживается. Сгенерированный класс - внутренняя деталь Spring Data, вызывать его напрямую не следует. [Spring Data JPA AOT reference](https://docs.spring.io/spring-data/jpa/reference/jpa/aot.html).

**Проверка перед выкладкой.** Допустим, приложение собрано с AOT для PostgreSQL, а среда тестирования запускает этот артефакт на H2. Если при сборке зафиксировалось решение, зависящее от диалекта, смены JDBC URL может быть недостаточно. Запустите собранный артефакт с той же СУБД, что и в целевой среде, и вызовите через интерфейс репозитория как сгенерированный метод, так и метод с `ScrollPosition` (см. Q43). Отсутствие второго метода в сгенерированном фрагменте означает, что он исключён из этой оптимизации. Работу обоих методов проверяют при запуске приложения, поскольку сбор метаданных при AOT не проверяет запросы на целевой БД.

```java
// Упрощённый эквивалент JPQL для derived-метода в Spring Data JPA 4.x
entityManager.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
    .setParameter("email", email);
```

[Spring Data JPA 4.0 JpaQueryCreator](https://docs.spring.io/spring-data/jpa/docs/4.0.0/api/org/springframework/data/jpa/repository/query/JpaQueryCreator.html).

## Q5. (!) Что такое `Query Methods` и какие ключевые слова поддерживаются?

Здесь речь о **derived query methods**: `Spring Data JPA` разбирает имя метода и строит запрос по свойствам сущности. Query method можно также задать явно через `@Query` или named query; у него имя уже не обязано описывать условия. Вывод запроса из имени удобен для коротких выборок, проверок существования и подсчёта.

Работает так: парсер `PartTree` делит имя на префикс (`findBy`, `countBy`, `existsBy`, `deleteBy`) и набор условий, соединённых `And`/`Or`. Каждое условие — это поле сущности плюс опциональный оператор (`Between`, `GreaterThan`, `Like` и т.д.).

**Поддерживаемые ключевые слова:**

| Ключевое слово | Пример | Смысл |
|----------------|--------|-----------------|
| `findBy` | `findByEmail(String)` | Поиск по свойству сущности |
| `countBy` | `countByStatus(Status)` | Подсчёт совпадений |
| `existsBy` | `existsByEmail(String)` | Проверка существования |
| `deleteBy` | `deleteByStatus(Status)` | Поиск и удаление найденных сущностей по одной, с lifecycle callbacks; не bulk `DELETE` |
| `And` / `Or` | `findByFirstNameAndLastName` | `WHERE ... AND ...` |
| `Between` | `findByAgeBetween(int, int)` | `WHERE age BETWEEN ?1 AND ?2` |
| `LessThan` / `GreaterThan` | `findByAgeGreaterThan(int)` | `WHERE age > ?1` |
| `Like` / `Containing` | `findByNameContaining(String)` | `WHERE name LIKE %?1%` |
| `In` | `findByStatusIn(Collection)` | `WHERE status IN (?1)` |
| `IsNull` / `IsNotNull` | `findByDeletedAtIsNull()` | Проверка Java-свойства `deletedAt` на `NULL` |
| `OrderBy` | `findByStatusOrderByCreatedAtDesc` | `ORDER BY created_at DESC` |
| `Top` / `First` | `findTop5ByStatus(Status)` | Ограничение числа результатов; конкретный SQL зависит от диалекта |
| `Distinct` | `findDistinctByLastName(String)` | `SELECT DISTINCT ...` |

```java
public interface UserRepository extends JpaRepository<User, Long> {

    // Простой поиск
    Optional<User> findByEmail(String email);

    // Комбинация условий
    List<User> findByStatusAndLastNameContainingIgnoreCase(
            UserStatus status, String lastNamePart);

    // PostgreSQL. В БД users.created_at имеет ограничение NOT NULL.
    List<User> findTop10ByStatusOrderByCreatedAtDesc(UserStatus status);

    // Проверка существования
    boolean existsByEmailAndStatus(String email, UserStatus status);

    // Подсчёт
    long countByStatus(UserStatus status);

    // Поиск по вложенному полю (через _ или camelCase)
    List<User> findByAddress_City(String city);

    // Поток нужно потребить и закрыть в рамках внешней транзакции
    Stream<User> streamByStatus(UserStatus status);
}
```

Метод выбирает до десяти пользователей заданного статуса по убыванию даты. При равных датах состав на границе десятки не определён. Для воспроизводимого выбора добавьте уникальный критерий, например `findTop10ByStatusOrderByCreatedAtDescIdAsc`. Это не меняет позицию NULL. Если колонка допускает NULL, в PostgreSQL при `DESC` они идут первыми по умолчанию. Например, один NULL и десять датированных совпадений дадут одну пустую дату и девять дат. Если нужны только датированные записи, добавьте `CreatedAtIsNotNull`. Если пустые даты должны участвовать после датированных, задайте явный порядок `created_at DESC NULLS LAST, id ASC` в SQL. [PostgreSQL 18, ORDER BY](https://www.postgresql.org/docs/18/queries-order.html).

`Stream<T>` может удерживать ресурсы JDBC: потребляйте и закрывайте его через `try`-with-resources **внутри транзакции вызывающего сервиса**. Транзакция только на методе репозитория может завершиться до чтения возвращённого потока. Сам `Stream` не гарантирует, что провайдер и драйвер читают строки порциями. [Spring Data JPA query methods](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html); [return types](https://docs.spring.io/spring-data/jpa/reference/repositories/query-return-types-reference.html); [transactionality](https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html).

**Подводный камень:** имя метода — это контракт, и при росте числа условий оно становится нечитаемым (`findByStatusAndCityAndAgeGreaterThanAndCreatedAtAfter`). Как только имя перестаёт читаться с первого взгляда — переходите на `@Query` (явный JPQL) или `Specifications` (динамическая сборка условий).

## Q6. (!) Как работает аннотация `@Query`?

`@Query` задаёт JPQL (в Hibernate также поддерживаются его HQL-расширения) или нативный `SQL` при `nativeQuery = true` прямо на методе репозитория — когда запрос удобнее выразить явно, чем выводить из имени. Для нативного SQL есть также `@NativeQuery`.

Запрос привязывается к методу аннотацией, параметры подставляются по `@Param` (именованные) или по позиции (`?1`, `?2`). Именованные предпочтительнее: при рефакторинге сигнатуры позиционные легко перепутать местами.

```java
public interface OrderRepository extends JpaRepository<Order, Long> {

    // JPQL с именованными параметрами
    @Query("SELECT o FROM Order o WHERE o.user.id = :userId AND o.status = :status")
    List<Order> findUserOrders(@Param("userId") Long userId,
                                @Param("status") OrderStatus status);

    // JPQL с позиционными параметрами
    @Query("SELECT o FROM Order o WHERE o.createdAt > ?1 ORDER BY o.total DESC")
    List<Order> findRecentOrders(LocalDateTime after);

    // Агрегация
    @Query("SELECT new com.example.dto.OrderStats(o.status, COUNT(o), SUM(o.total)) " +
           "FROM Order o GROUP BY o.status")
    List<OrderStats> getOrderStatistics();

    // JOIN FETCH для избежания N+1
    @Query("SELECT o FROM Order o JOIN FETCH o.items WHERE o.id = :id")
    Optional<Order> findByIdWithItems(@Param("id") Long id);

    // Пагинация с @Query
    @Query("SELECT o FROM Order o WHERE o.status = :status")
    Page<Order> findByStatus(@Param("status") OrderStatus status, Pageable pageable);

    @Transactional
    @Modifying
    @Query("UPDATE Order o SET o.status = :status WHERE o.createdAt < :before")
    int archiveOldOrders(@Param("status") OrderStatus status,
                         @Param("before") LocalDateTime before);
}
```

Метод `archiveOldOrders` вызывается через репозиторий с доступной для записи транзакцией. Аргумент `status` имеет тип `OrderStatus`, как и свойство `Order.status`. `@Modifying` переключает выполнение на DML. [Транзакции Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html).

При стандартной стратегии `CREATE_IF_NOT_FOUND` запрос ищется в таком порядке:
1. `@Query` на методе
2. Named Query (`@NamedQuery` на сущности)
3. Разбор имени метода (derived query)

При `USE_DECLARED_QUERY` запрос должен быть объявлен. Если его нет, инициализация репозитория завершается ошибкой. `CREATE` выводит запрос из имени метода.

[Стратегии поиска запросов Spring Data](https://docs.spring.io/spring-data/jpa/reference/repositories/query-methods-details.html#repositories.query-methods.query-lookup-strategies).

## Q7. Как выполнять нативные `SQL`-запросы?

Нативный `SQL` задают через `@Query(..., nativeQuery = true)` или `@NativeQuery`. Он полезен, когда нужны таблицы, колонки, операторы и функции конкретной БД. CTE и оконные функции отсутствуют в стандартном JPQL, но доступны в Hibernate HQL как расширения; выбор между HQL и нативным SQL зависит от провайдера, диалекта и требований к запросу.

Пример предполагает схему `products.category_id → categories.id` из Q42. Параметр `cat` содержит имя категории. При нативной пагинации Spring Data может вывести `count` для простого SQL; сложный запрос требует подходящего парсера, например JSqlParser, либо явного `countQuery`. Проверяйте полученный count и сортировку на целевой БД. [Spring Data JPA query methods](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html).

```java
// Spring Data JPA 4.1.1, Hibernate и PostgreSQL.
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Простой нативный запрос
    @Query(value = "SELECT p.* FROM products p JOIN categories c ON c.id = p.category_id WHERE c.name = :cat AND p.price < :maxPrice",
           nativeQuery = true)
    List<Product> findCheapProducts(@Param("cat") String category,
                                     @Param("maxPrice") BigDecimal maxPrice);

    // Нативный с пагинацией и явным count-запросом
    @Query(value = "SELECT * FROM products WHERE active = true ORDER BY rating DESC, id ASC",
           countQuery = "SELECT COUNT(*) FROM products WHERE active = true",
           nativeQuery = true)
    Page<Product> findTopRated(Pageable pageable);

    // Оконная функция вне стандартного JPQL; у Hibernate есть аналог в HQL
    @Query(value = """
            SELECT p.*, RANK() OVER (PARTITION BY p.category_id ORDER BY p.rating DESC) as rnk
            FROM products p
            WHERE p.active = true
            """, nativeQuery = true)
    List<Object[]> findProductsWithRank();

    // Проекция с нативным запросом через интерфейс
    @Query(value = "SELECT p.name, p.price, p.rating FROM products p JOIN categories c ON c.id = p.category_id WHERE c.name = :cat",
           nativeQuery = true)
    List<ProductSummary> findSummaryByCategory(@Param("cat") String category);
}

// Интерфейсная проекция — алиасы колонок = имена геттеров
interface ProductSummary {
    String getName();
    BigDecimal getPrice();
    Double getRating();
}
```

Именованные параметры в этом нативном SQL поддерживает Hibernate. Для переносимого нативного запроса JPA гарантирует позиционную привязку. Интерфейсная проекция по алиасам относится к Spring Data JPA. Для DTO с несовместимым порядком или типами колонок задайте явный маппинг, например `@SqlResultSetMapping`. `id` разрешает равенство рейтингов. Для этого порядка передавайте `Pageable` без дополнительной сортировки. [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2). [Spring Data JPA, проекции](https://docs.spring.io/spring-data/jpa/reference/repositories/projections.html).

**Подводный камень:** автоматическое построение `count` работает для простого нативного SQL, но не покрывает произвольный диалект и сложный запрос. Для сложной пагинации используйте JSqlParser либо задайте явный `countQuery` и проверьте результат на целевой БД.

## Q8. Что такое `@Modifying` и когда его использовать?

`@Modifying` помечает метод с `@Query` как изменяющий данные (`UPDATE`, `DELETE`, нативный `INSERT` или DDL), чтобы Spring Data выполнил его как modifying query. Для derived `deleteBy…` эта аннотация не нужна: такой метод сам определяет операцию по имени. Объявленные query methods не получают транзакцию автоматически; вызывайте bulk-операцию внутри транзакции сервиса либо задайте `@Transactional` на методе репозитория.

Главная ценность — bulk-операции: один `UPDATE`/`DELETE` напрямую в БД вместо загрузки N сущностей в память, их изменения по одной и сброса dirty checking'ом. На больших объёмах это разница в порядки.

```java
public interface UserRepository extends JpaRepository<User, Long> {

    // Вызовы через Spring-репозиторий. Все методы выполняются в транзакции записи.
    @Transactional
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE User u SET u.status = :newStatus WHERE u.lastLoginAt < :before")
    int deactivateInactiveUsers(@Param("newStatus") UserStatus newStatus,
                                 @Param("before") LocalDateTime before);

    // Для удаления передайте UserStatus.DELETED и дату отсечения.
    @Transactional
    @Modifying
    @Query("DELETE FROM User u WHERE u.status = :status AND u.deletedAt < :before")
    int purgeDeletedUsers(@Param("status") UserStatus status,
                          @Param("before") LocalDateTime before);

    // Нативный INSERT для таблицы связей, пример на Hibernate
    @Transactional
    @Modifying
    @Query(value = "INSERT INTO user_roles (user_id, role_id) VALUES (:userId, :roleId)",
           nativeQuery = true)
    void assignRole(@Param("userId") Long userId, @Param("roleId") Long roleId);
}
```

**Ключевые параметры** (оба про синхронизацию с кэшем первого уровня):
- `clearAutomatically = true` — очищает persistence context **после** запроса: ранее загруженные сущности устарели, их нужно «забыть»
- `flushAutomatically = true` — сбрасывает накопленные изменения в БД **перед** запросом, чтобы bulk-операция увидела актуальные данные

**Подводный камень:** bulk-запрос идёт напрямую в БД, минуя загруженные сущности и их lifecycle callbacks. Без `clearAutomatically` сущности в persistence context могут остаться со старыми значениями. Очистка удаляет из контекста и несохранённые изменения, поэтому перед ней при необходимости выполните `flush`; показанная комбинация `flushAutomatically` и `clearAutomatically` делает порядок явным. [Spring Data JPA modifying queries](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html); [transactionality](https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html).

## Q9. Как использовать `@Query` с `SpEL`?

В `@Query` доступны ограниченные шаблонные выражения Spring Data с `SpEL`. Они позволяют использовать метаданные репозитория и аргументы метода в объявленном запросе; это не произвольная подстановка SQL из пользовательской строки.

Главный приём — `#{#entityName}`: Spring Data подставляет JPA-имя сущности конкретного репозитория. Оно берётся из `@Entity(name = ...)` либо из простого имени класса, а не из имени таблицы. Так один метод в базовом интерфейсе можно переиспользовать для нескольких сущностей с общим полем.

```java
@MappedSuperclass
abstract class ActiveEntity {
    @Id Long id;
    boolean active;
}

@NoRepositoryBean
public interface BaseRepository<T extends ActiveEntity> extends JpaRepository<T, Long> {
    @Query("SELECT e FROM #{#entityName} e WHERE e.active = true")
    List<T> findAllActive();
    @Query("SELECT COUNT(e) FROM #{#entityName} e WHERE e.active = true")
    long countActive();
}

@Entity
class User extends ActiveEntity { }

@Entity
class Product extends ActiveEntity { }
public interface UserRepository extends BaseRepository<User> {
}
public interface ProductRepository extends BaseRepository<Product> {
}
```

`#{#entityName}` привязан к типу конкретного репозитория. В запросе `findAllActive()` подставится `User` для `UserRepository` и `Product` для `ProductRepository`. Выражения для значений аргументов, например `?#{[0]}` или `:#{#name}`, оцениваются при выполнении запроса; для простой привязки обычно достаточно `@Param`. В обобщённом интерфейсе нужна `@NoRepositoryBean`, чтобы Spring не пытался создать репозиторий для абстрактного `T`. [Spring Data JPA templated queries](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html); [repository interfaces](https://docs.spring.io/spring-data/jpa/reference/repositories/definition.html).

## Q10. (!) Что такое `@Transactional` и как она работает через прокси?

> [!quiz-input]
> ```java
> // Контроллер вызывает processPayment на Spring-бине через прокси.
> // До вызова активной транзакции нет. Используются PostgreSQL и JpaTransactionManager
> // с HibernateJpaDialect и удержанием JDBC-соединения (ON_CLOSE).
> @Service
> @Transactional(readOnly = true)
> public class OrderService {
>
>     private final OrderRepository orderRepository;
>     private final PaymentService paymentService;
>
>     public OrderService(OrderRepository orderRepository, PaymentService paymentService) {
>         this.orderRepository = orderRepository;
>         this.paymentService = paymentService;
>     }
>
>     public Order findById(Long id) {
>         return orderRepository.findById(id)
>             .orElseThrow(() -> new OrderNotFoundException(id));
>     }
>
>     @Transactional
>     public Order createOrder(CreateOrderRequest request) {
>         Order order = new Order();
>         order.setStatus(OrderStatus.CREATED);
>         order.setTotal(request.total());
>         return orderRepository.save(order);
>     }
>
>     @Transactional(
>         isolation = Isolation.REPEATABLE_READ,
>         timeout = 10,
>         rollbackFor = PaymentException.class
>     )
>     public Order processPayment(Long orderId) throws PaymentException {
>         Order order = findById(orderId);
>         paymentService.charge(order);
>         order.setStatus(OrderStatus.PAID);
>         return orderRepository.save(order);
>     }
> }
> ```

`@Transactional` задаёт правила транзакции для метода или класса. В стандартном proxy-режиме Spring применяет их при вызове **через прокси** бина: JDK-прокси работает через интерфейс, class-based прокси создаётся через CGLIB. Одна аннотация без включённого управления транзакциями и вызова через соответствующий прокси не даёт эффекта.

При вызове извне прокси обращается к `TransactionManager`: с распространением `REQUIRED` он начинает транзакцию, если её нет, или участвует в существующей. После вызова метода применяется правило завершения; физический `COMMIT`/`ROLLBACK` происходит на границе владельца транзакции. По умолчанию откат вызывают `RuntimeException` и `Error`, но не checked-исключения. Для последних укажите `rollbackFor` или, начиная со Spring Framework 6.2, настройте глобальный `rollbackOn = ALL_EXCEPTIONS`.

```mermaid
sequenceDiagram
    participant C as Controller
    participant P as Proxy @Transactional
    participant S as Service (реальный объект)
    participant TM as TransactionManager
    participant DB as Database

    C->>P: вызов метода
    P->>TM: getTransaction(REQUIRED)
    TM-->>P: новая или существующая транзакция
    P->>S: вызов реального метода
    S->>DB: SQL запросы
    S-->>P: return / exception
    alt Успех или исключение без правила отката
        P->>TM: commit(status)
    else Исключение с правилом отката
        P->>TM: rollback(status)
    end
    Note over TM,DB: Физическое завершение на границе владельца транзакции
    P-->>C: результат или исключение
```


Если `PaymentService` обращается к отдельной платёжной системе, уже подтверждённое списание переживёт ошибку SQL или отказ локального коммита. `rollbackFor` касается ресурсов, которыми управляет выбранный менеджер транзакций. Для такого платежа фиксируйте отдельно его идентификатор и исход. После неопределённого завершения сверяйте его у провайдера и восстанавливайте локальное состояние с учётом идемпотентности. [Spring Framework, правила отката](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/rolling-back.html).

**Критический подводный камень — self-invocation:** внутренний вызов `this.method()` минует прокси. Настройки `@Transactional` вызываемого метода не применяются: если внешней транзакции нет, новая не появится; если она есть, выполнение остаётся внутри неё.

```java
@Service
public class UserService {

    @Transactional
    public void updateUser(Long id) { /* транзакция при внешнем вызове через прокси */ }

    public void doSomething() {
        // doSomething не транзакционный: этот self-вызов новую транзакцию не создаст
        this.updateUser(1L);
    }
}
```

Обычно границу транзакции задают на внешнем методе или выносят отдельную операцию в другой бин. Если перехват именно внутренних вызовов необходим, Spring поддерживает AspectJ mode с weaving вместо прокси. `private`-метод прокси не перехватит; с Spring Framework 6.0 class-based прокси могут перехватывать также `protected` и package-visible методы, но для интерфейсного прокси нужны `public` методы интерфейса. `final`-метод нельзя переопределить class-based прокси. [Spring `@Transactional`](https://docs.spring.io/spring-framework/reference/6.2/data-access/transaction/declarative/annotations.html); [propagation](https://docs.spring.io/spring-framework/reference/6.2/data-access/transaction/declarative/tx-propagation.html); [proxying](https://docs.spring.io/spring-framework/reference/6.2/core/aop/proxying.html).

## Q11. (!) Как работает `propagation` транзакций?

> [!quiz-input]
> ```java
> // Вызовы placeOrder и recordAttempt проходят через Spring-прокси разных бинов.
> // recordAttempt завершается успешно. Затем внешняя транзакция откатывается.
>
> @Service
> @RequiredArgsConstructor
> public class OrderService {
>
>     private final OrderRepository orderRepository;
>     private final AuditService auditService;
>
>     @Transactional
>     public void placeOrder(OrderRequest request) {
>         auditService.recordAttempt("ORDER_ATTEMPTED");
>         orderRepository.save(new Order(request));
>     }
> }
>
> @Service
> @RequiredArgsConstructor
> public class AuditService {
>
>     private final AuditRepository auditRepository;
>
>     @Transactional(propagation = Propagation.REQUIRES_NEW)
>     public void recordAttempt(String action) {
>         auditRepository.save(new AuditLog(action));
>     }
> }
> ```

`Propagation` (распространение) определяет, что делать, когда `@Transactional`-метод вызван внутри уже идущей транзакции: присоединиться к ней, открыть новую, приостановить текущую или вообще запретить такой вызов.

По умолчанию — `REQUIRED`: метод участвует в существующей физической транзакции либо создаёт её при отсутствии. `REQUIRES_NEW` приостанавливает внешнюю транзакцию и создаёт независимую; `NESTED` при поддержке менеджера использует savepoint внутри одной физической транзакции.

| Propagation | Есть транзакция | Нет транзакции |
|-------------|-----------------|----------------|
| `REQUIRED` (default) | Присоединяется | Создаёт новую |
| `REQUIRES_NEW` | Приостанавливает, создаёт новую | Создаёт новую |
| `NESTED` | JDBC savepoint, если поддержан менеджером и драйвером | Создаёт новую |
| `MANDATORY` | Присоединяется | Бросает исключение |
| `SUPPORTS` | Присоединяется | Без транзакции |
| `NOT_SUPPORTED` | Приостанавливает | Без транзакции |
| `NEVER` | Бросает исключение | Без транзакции |

```java
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final AuditService auditService;

    @Transactional
    public void placeOrder(OrderRequest request) {
        // Фиксируем попытку независимо от результата основной операции
        auditService.recordAttempt("ORDER_ATTEMPTED");
        orderRepository.save(new Order(request));
    }
}

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository auditRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void recordAttempt(String action) {
        // Отдельная транзакция: запись о попытке сохранится при откате заказа
        auditRepository.save(new AuditLog(action));
    }
}
```

**Подводный камень:** если внутренний метод с `REQUIRED` вызван через прокси и из него наружу выходит исключение, подходящее под rollback-правило, его логическая область может пометить общую физическую транзакцию как `rollback-only`. Перехват исключения внешним методом после этого не снимает метку: при попытке коммита будет `UnexpectedRollbackException`. Если исключение обработано внутри внутреннего метода или вызов миновал прокси, такого вывода автоматически делать нельзя. `REQUIRES_NEW` изолирует внутренний результат, но требует отдельного соединения при удержании внешнего и достаточного пула.

`NESTED` — сценарий прежде всего для JDBC. `JpaTransactionManager` допускает JDBC savepoint, но он не откатывает состояние JPA `EntityManager`; в Spring Framework 6.2.19 флаг `nestedTransactionAllowed` по умолчанию `true`, а с 7.0 — `false`. Не рассчитывайте на вложенную JPA-транзакцию только из-за этой настройки. Для сообщения о **состоявшемся** заказе отдельный `REQUIRES_NEW` аудит до коммита не подходит: используйте событие после коммита или transactional outbox. [Spring propagation](https://docs.spring.io/spring-framework/reference/6.2/data-access/transaction/declarative/tx-propagation.html); [`JpaTransactionManager` 6.2.19](https://docs.spring.io/spring-framework/docs/6.2.x/javadoc-api/org/springframework/orm/jpa/JpaTransactionManager.html).

## Q12. (!) Что такое `@Lock` и стратегии блокировок?

`@Lock` в Spring Data JPA задаёт `LockModeType` для запроса репозитория; аннотацию можно поставить и на переобъявленный CRUD-метод. Это один из инструментов защиты от конфликтов, когда транзакции работают с одной сущностью.

Два подхода:
- **Пессимистический** (`PESSIMISTIC_READ`/`PESSIMISTIC_WRITE`) — получает блокировку БД при запросе и удерживает её до конца транзакции. `READ` рассчитан на согласованное чтение, `WRITE` — на сериализацию конкурирующих изменений. Ожидание, таймаут и точный SQL зависят от БД и провайдера; `READ` разрешено реализовать как `WRITE`.
- **Оптимистический** (`@Version`, при необходимости явный `OPTIMISTIC`) — версия автоматически проверяется при обновлении или удалении versioned-сущности. Явный `OPTIMISTIC` защищает также чтение versioned-сущности без последующего изменения. Типичный вариант не удерживает долгую блокировку сразу; спецификация допускает и другую реализацию. При конфликте возникает `OptimisticLockException`, проверка может откладываться до `flush`/`commit`.

```java
// Сервис вызывается через прокси. Account.version имеет @Version.
@Service
@RequiredArgsConstructor
class AccountReader {
    private final AccountRepository accounts;

    @Transactional
    public Account inspect(Long id) {
        // Для сравнения замените вызов одним из двух других методов.
        return accounts.findByIdForUpdate(id).orElseThrow();
    }
}

public interface AccountRepository extends JpaRepository<Account, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT a FROM Account a WHERE a.id = :id")
    Optional<Account> findByIdForUpdate(@Param("id") Long id);

    @Lock(LockModeType.PESSIMISTIC_READ)
    @Query("SELECT a FROM Account a WHERE a.id = :id")
    Optional<Account> findByIdForConsistentRead(@Param("id") Long id);

    @Lock(LockModeType.OPTIMISTIC)
    @Query("SELECT a FROM Account a WHERE a.id = :id")
    Optional<Account> findByIdForVersionCheck(@Param("id") Long id);
}
```

```java
// Версия для автоматической проверки при изменении
@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Version
    private Long version;

    private BigDecimal balance;
}

// Для оптимистического обновления достаточно обычного чтения versioned-сущности
@Transactional
public void debitOptimistically(Long accountId, BigDecimal amount) {
    Account account = accountRepository.findById(accountId).orElseThrow();
    account.setBalance(account.getBalance().subtract(amount));
    // UPDATE с проверкой версии при flush/commit; конфликт откатывает транзакцию
}
```

Все показанные запросы с явным режимом, отличным от `NONE`, в том числе `OPTIMISTIC`, требуют активной транзакции, к которой присоединён persistence context. Иначе JPA выбросит `TransactionRequiredException`. Одно лишь наличие `@Lock` транзакцию не открывает. [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2).

| Стратегия | Гарантия и применение |
|-----------|-----------------------|
| `PESSIMISTIC_WRITE` | Немедленная блокировка до конца транзакции; конкурирующие обновления |
| `PESSIMISTIC_READ` | Немедленная блокировка для согласованного чтения; может быть усилена до `WRITE` |
| `@Version` / `OPTIMISTIC` | Проверка версии при изменении или явном optimistic lock; редкие конфликты |

Для пессимистической стратегии нужен активный транзакционный контекст; блокировки увеличивают риск ожиданий и deadlock. При оптимистическом конфликте повторяйте **всю** бизнес-операцию в новой транзакции после повторного чтения. Синтаксис `FOR UPDATE`/`FOR SHARE` — только возможное отображение, а не контракт JPA. [Spring Data JPA Locking](https://docs.spring.io/spring-data/jpa/reference/jpa/locking.html); [Jakarta Persistence 3.2 §3.5](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2#locking-and-concurrency).

## Q13. (!) Что такое `Projections` и какие виды бывают?

**Projections** — способ вернуть из репозитория представление сущности через интерфейс или DTO. Для простых top-level полей это позволяет ограничить выборку, но форма проекции и запрос определяют, сколько данных реально загрузится.

Зачем: если экрану нужны два поля «широкой» сущности, можно не читать остальные колонки. Для вложенных свойств Spring Data JPA создаёт join и может материализовать связанное свойство целиком; проверяйте SQL и план запроса.

### Закрытая интерфейсная проекция

```java
public interface UserSummary {
    String getFirstName();
    String getLastName();
    String getEmail();
}

public interface UserRepository extends JpaRepository<User, Long> {
    List<UserSummary> findByStatus(UserStatus status);
}
```

### DTO-проекция (class-based)

```java
// Этот record объявлен в пакете com.example.dto.
public record UserDto(String firstName, String lastName, String email) {}

public interface UserRepository extends JpaRepository<User, Long> {

    // Через @Query с конструктором в JPQL
    @Query("SELECT new com.example.dto.UserDto(u.firstName, u.lastName, u.email) " +
           "FROM User u WHERE u.status = :status")
    List<UserDto> findDtoByStatus(@Param("status") UserStatus status);
}
```

### Открытая проекция (с вычисляемыми полями)

```java
public interface UserFullName {
    String getFirstName();
    String getLastName();

    @Value("#{target.firstName + ' ' + target.lastName}")
    String getFullName(); // SpEL может обратиться к любому свойству target
}
```

### Вложенная проекция

```java
public interface OrderWithUser {
    Long getId();
    BigDecimal getTotal();
    UserSummary getUser(); // вложенная проекция

    interface UserSummary {
        String getFirstName();
        String getEmail();
    }
}
```

**Ключевое для собеседования — границы оптимизации:**
- **Закрытая интерфейсная** (геттеры свойств сущности) — Spring Data знает нужные атрибуты и может оптимизировать выборку top-level полей. Вложенный getter создаёт join; Spring Data JPA может материализовать связанную часть целиком.
- **DTO/class-based** — JPA создаёт объект через конструктор, без интерфейсного прокси и без вложенных проекций. Для JPQL `SELECT new` нужен полный путь к типу и подходящий конструктор; сеттеры не требуются.
- **Открытая интерфейсная** (`@Value`/SpEL) — выражение может читать любое свойство `target`, поэтому оптимизация закрытой проекции недоступна. Для вычисления только из уже выбранных геттеров можно использовать `default`-метод интерфейса и сохранить закрытую проекцию.

Выбирайте минимальное представление под задачу, но не выводите фактический объём данных из названия проекции: проверьте сгенерированный SQL, особенно для вложенных свойств и явных `@Query`. [Spring Data JPA Projections](https://docs.spring.io/spring-data/jpa/reference/repositories/projections.html).

## Q14. Как использовать динамические проекции?

Динамическая проекция — это один метод репозитория, который возвращает разные представления данных в зависимости от переданного `Class<T>`. Тип проекции выбирается уже в рантайме, на стороне вызывающего кода.

Зачем это нужно: для одного и того же условия поиска не приходится заводить отдельные методы `findSummaryByStatus`, `findAdminByStatus`, `findFullByStatus`. Дженерик-метод `<T> List<T> findByStatus(status, Class<T>)` выбирает форму результата при вызове.

```java
public interface UserRepository extends JpaRepository<User, Long> {

    <T> List<T> findByStatus(UserStatus status, Class<T> type);

    <T> Optional<T> findByEmail(String email, Class<T> type);
}

// Использование — разные проекции для разных контекстов
interface UserSummary {
    String getFirstName();
    String getEmail();
}

interface UserAdmin {
    String getEmail();
    UserStatus getStatus();
    LocalDateTime getCreatedAt();
    LocalDateTime getLastLoginAt();
}

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<UserSummary> getPublicList() {
        // Для публичного API — минимум данных
        return userRepository.findByStatus(UserStatus.ACTIVE, UserSummary.class);
    }

    public List<UserAdmin> getAdminList() {
        // Для админки — больше полей
        return userRepository.findByStatus(UserStatus.ACTIVE, UserAdmin.class);
    }

    public List<User> getFullList() {
        // Полная сущность (тоже работает)
        return userRepository.findByStatus(UserStatus.ACTIVE, User.class);
    }
}
```

Параметр `Class<T>`, связанный с типом результата `T`, Spring Data распознаёт как селектор проекции: он **недоступен** как аргумент запроса или SpEL. Если сам класс нужен как обычный параметр запроса, для него используют другой generic-тип, например `Class<?>`. Правила закрытых, открытых и DTO-проекций из Q13 сохраняются; выбор `User.class` возвращает полную сущность. [Spring Data JPA Projections](https://docs.spring.io/spring-data/jpa/reference/repositories/projections.html#dynamic-projections).

## Q15. (!) Как работает пагинация в `Spring Data JPA`?

```java
// Order.lines — коллекция позиций. Для первой страницы нужны 20 заказов.
// Настройки Hibernate по умолчанию, hint org.hibernate.limitInMemory не задан.
// Где применится лимит в Hibernate 6.6 и в Hibernate 7.4
// на СУБД с поддержкой лимита и смещения в подзапросе?
// Изменит ли countQuery способ выполнения запроса данных?
interface OrderWithLinesRepository extends JpaRepository<Order, Long> {

    @Query(value = "select o from Order o left join fetch o.lines order by o.id",
           countQuery = "select count(o) from Order o")
    Page<Order> findWithLines(Pageable pageable);
    default Page<Order> firstPageWithLines() {
        return findWithLines(PageRequest.of(0, 20));
    }
}
```

Пагинация — выдача результата частями. Метод репозитория принимает `Pageable` (`PageRequest.of(page, size, sort)`), а Spring Data JPA применяет offset, лимит и сортировку через JPA-провайдер и SQL-диалект. Номер первой страницы — `0`; конкретный SQL может отличаться от `LIMIT/OFFSET`.

`Page<T>` даёт общее число элементов и страниц; для этого **может** потребоваться отдельный count-запрос. `Slice<T>` сообщает лишь, есть ли следующая часть, и не требует общего count (подробнее в Q16). Для устойчивого порядка добавьте уникальный tie-breaker, например `id`: сортировки только по `createdAt` недостаточно при одинаковом времени. Даже так offset-страницы могут смещаться между запросами при конкурентных вставках и удалениях; для большого смещения рассмотрите keyset scrolling.

```java
public interface OrderRepository extends JpaRepository<Order, Long> {

    Page<Order> findByStatus(OrderStatus status, Pageable pageable);

    Slice<Order> findByUserId(Long userId, Pageable pageable);
}
```

```java
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;

    @GetMapping
    public Page<OrderDto> getOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(
            Sort.Order.desc("createdAt"),
            Sort.Order.asc("id") // стабильная сортировка
        ));

        return orderRepository.findByStatus(OrderStatus.ACTIVE, pageable)
            .map(OrderDto::from);
    }
}
```

**`JOIN FETCH` коллекции + `Pageable` проверяйте отдельно.** В Hibernate 6 и версиях 7 до 7.4 такой запрос мог загрузить все подходящие строки и применить лимит в JVM. В Hibernate 6.6 настройка `hibernate.query.fail_on_pagination_over_collection_fetch=true` вместо пагинации в памяти приводит к исключению. С Hibernate 7.4 пагинация с collection fetch join выполняется корректно в БД, если СУБД поддерживает лимит/offset во вложенном запросе; для неподдерживаемого диалекта остаётся дорогой вариант в памяти. В примере `LEFT JOIN FETCH` сохраняет заказы без позиций, а строки заказов с несколькими позициями размножаются в результате соединения. Размер страницы задан в заказах. `countQuery` считает заказы для метаданных `Page` и выполняется отдельно, когда нужен общий итог. Сам запрос данных и место применения лимита от `countQuery` не меняются. Если важна переносимая предсказуемость, сначала выберите страницу ID родителей, затем отдельным запросом загрузите их коллекции и восстановите порядок страницы. [Spring Data Paging](https://docs.spring.io/spring-data/jpa/reference/repositories/query-methods-details.html), [Hibernate 6.6 QuerySettings](https://docs.hibernate.org/orm/6.6/javadocs/org/hibernate/cfg/QuerySettings.html#FAIL_ON_PAGINATION_OVER_COLLECTION_FETCH), [Hibernate 7.4 What's New](https://docs.hibernate.org/orm/7.4/whats-new/#limits-and-fetch-joins).

Заказ с 30 позициями даёт 30 строк соединения, но занимает одно из 20 мест на странице заказов. Для двухшагового варианта сохраните последовательность ID и восстановите её в приложении. `IN (:ids)` сам порядок не задаёт. При PostgreSQL `READ COMMITTED` второй SELECT видит новый снимок. Если после выбора 20 ID другая транзакция удалила один заказ, загрузка графа может вернуть 19 заказов. Если нужен один снимок, выполните оба чтения в одной транзакции с подходящей изоляцией (например, PostgreSQL `REPEATABLE READ`) либо используйте один проверенный запрос с поддерживаемым планом. Спецификация JPA оставляет результат `setFirstResult`/`setMaxResults` с collection fetch join неопределённым. Указанное поведение Hibernate зависит от версии и диалекта. [PostgreSQL 18, изоляция](https://www.postgresql.org/docs/18/transaction-iso.html). [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2).

**В `Spring MVC` при включённой Spring Data web support** можно принять `Pageable` напрямую как параметр контроллера: resolver создаст его из query-параметров `page`, `size`, `sort`. Spring Boot включает web support автоконфигурацией при нужных зависимостях:

```java
@GetMapping("/users")
public Page<UserDto> getUsers(Pageable pageable) {
    // GET /users?page=0&size=20&sort=firstName,asc&sort=lastName,asc
    return userRepository.findAll(pageable).map(UserDto::from);
}
```

Для публичного HTTP-контракта лучше явно задать DTO страницы или `PagedModel`: сериализация `PageImpl` напрямую не обещает стабильную JSON-структуру. [Spring Data web support](https://docs.spring.io/spring-data/jpa/reference/repositories/core-extensions.html).

## Q16. В чём разница между `Page`, `Slice` и `List`?

Все три могут возвращать выборку с `Pageable`, но отличаются **метаданными и возможной ценой запросов**. Главный вопрос — нужны ли total и признак следующей части:

- `Page<T>` сообщает число элементов и страниц. Для total обычно нужен дополнительный count-запрос, но Spring Data может его пропустить, когда число элементов выводится из содержимого страницы и `Pageable`.
- `Slice<T>` count не делает: чтобы понять, есть ли следующая страница, он запрашивает `size + 1` запись. Если пришла лишняя — `hasNext() == true`.
- `List<T>` — просто страница данных без всяких метаданных.

| Тип | `COUNT` запрос | Метаданные | Когда использовать |
|-----|---------------|------------|-------------------|
| `Page<T>` | Может потребоваться | Общее число элементов и страниц | Пагинация с номерами страниц |
| `Slice<T>` | Нет | Только `hasNext()` | Бесконечный скролл, "Load more" |
| `List<T>` | Нет | Нет | Когда метаданные не нужны |

```java
public interface UserRepository extends JpaRepository<User, Long> {
    Page<User> findByStatus(UserStatus status, Pageable pageable);
    Slice<User> findByCity(String city, Pageable pageable);
    List<User> findByLastName(String lastName, Pageable pageable);
}
```

**Рекомендация:** на больших таблицах `COUNT(*)` может быть дорогим. Если клиенту нужен только переход к следующей части — берите `Slice`; если даже `hasNext()` не нужен — `List` с `Pageable`. `List` не даёт total автоматически. [Spring Data Paging](https://docs.spring.io/spring-data/jpa/reference/repositories/query-methods-details.html); [`PageableExecutionUtils`](https://docs.spring.io/spring-data/commons/reference/api/java/org/springframework/data/support/PageableExecutionUtils.html).

## Q17. (!) Что такое `Specifications` и как их использовать?

`Specifications` — способ собирать условия запроса в рантайме, как из кубиков, поверх `JPA Criteria API`. Каждая спецификация — один предикат (`WHERE`-условие); их можно комбинировать через `.and()`/`.or()` и применять только те, что реально заданы.

Идеальный сценарий — фильтрация с опциональными параметрами: поисковые формы и API, где пользователь может задать любое подмножество фильтров. Вместо комбинаторного взрыва методов (`findByCategory`, `findByCategoryAndPrice`, `findByPriceAndKeyword`, ...) у вас один `findAll(spec, pageable)`, в который собирается ровно нужный набор условий.

```java
// Репозиторий расширяет JpaSpecificationExecutor
public interface ProductRepository extends JpaRepository<Product, Long>,
                                            JpaSpecificationExecutor<Product> {
}

// Класс со спецификациями — переиспользуемые предикаты
// Product.category — связь с Category. Строковый фильтр сопоставляем с Category.name.
public class ProductSpecs {

    public static Specification<Product> hasCategory(String category) {
        return (root, query, cb) -> cb.equal(root.get("category").<String>get("name"), category);
    }

    public static Specification<Product> priceBetween(BigDecimal min, BigDecimal max) {
        return (root, query, cb) -> cb.between(root.get("price"), min, max);
    }

    public static Specification<Product> nameContains(String keyword) {
        String escaped = EscapeCharacter.DEFAULT.escape(keyword.toLowerCase(Locale.ROOT));
        return (root, query, cb) ->
            cb.like(cb.lower(root.get("name")), "%" + escaped + "%",
                EscapeCharacter.DEFAULT.getEscapeCharacter());
    }

    public static Specification<Product> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("active"));
    }

    public static Specification<Product> hasMinRating(Double rating) {
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("rating"), rating);
    }
}
```

```java
@Service
@RequiredArgsConstructor
public class ProductSearchService {

    private final ProductRepository productRepository;

    public Page<Product> search(ProductFilter filter, Pageable pageable) {
        Specification<Product> spec = ProductSpecs.isActive();

        // Условия добавляются только если фильтр задан
        if (filter.category() != null) {
            spec = spec.and(ProductSpecs.hasCategory(filter.category()));
        }
        if (filter.minPrice() != null && filter.maxPrice() != null) {
            spec = spec.and(ProductSpecs.priceBetween(filter.minPrice(), filter.maxPrice()));
        }
        if (filter.keyword() != null && !filter.keyword().isBlank()) {
            spec = spec.and(ProductSpecs.nameContains(filter.keyword()));
        }
        if (filter.minRating() != null) {
            spec = spec.and(ProductSpecs.hasMinRating(filter.minRating()));
        }

        return productRepository.findAll(spec, pageable);
    }
}
```

```mermaid
graph LR
    F["ProductFilter<br/>category, price, keyword"] --> S1["Specification 1<br/>hasCategory"]
    F --> S2["Specification 2<br/>priceBetween"]
    F --> S3["Specification 3<br/>nameContains"]
    S1 --> AND["isActive().and(...).and(...)"]
    S2 --> AND
    S3 --> AND
    AND --> Q["Criteria Query<br/>SELECT ... WHERE ... AND ..."]

    style AND fill:#c8e6c9,stroke:#2e7d32
    style Q fill:#e1f5fe,stroke:#0277bd
```

**Преимущество перед множеством `@Query`-методов:** не нужно создавать `findByCategoryAndPriceBetween`, `findByCategory`, `findByPriceBetween` и т.д. — один метод `findAll(spec, pageable)` покрывает все комбинации.

В Spring Data JPA 4.1.1 `Specification.where(nonNullSpec)` существует, но для известного базового условия достаточно начать с самой спецификации. Если условия может не быть вообще, используйте `Specification.unrestricted()`: начиная с 4.0 `where(null)` не принимается. Для пользовательского `LIKE` экранируйте `%`/`_` вместе с указанием escape-символа; `EscapeCharacter` уже есть в Spring Data JPA. [Specifications](https://docs.spring.io/spring-data/jpa/reference/jpa/specifications.html); [`Specification` API](https://docs.spring.io/spring-data/jpa/reference/api/java/org/springframework/data/jpa/domain/Specification.html); [`EscapeCharacter` API](https://docs.spring.io/spring-data/jpa/reference/api/java/org/springframework/data/jpa/repository/query/EscapeCharacter.html).

## Q18. (!) Как работает `Auditing` в `Spring Data JPA`?

Spring Data JPA Auditing заполняет метаданные создания и изменения сущности. `@EnableJpaAuditing` включает инфраструктуру, `AuditingEntityListener` подключается к сущности через `@EntityListeners` (или в `orm.xml`), а поля помечаются `@CreatedDate`, `@LastModifiedDate`, `@CreatedBy`, `@LastModifiedBy`.

Для **одних дат** `AuditorAware` не нужен. Для полей «кто» он возвращает `Optional<T>` текущего пользователя или системного субъекта; тип `T` должен соответствовать типу полей `@CreatedBy`/`@LastModifiedBy`. Источник автора выбирает приложение: Spring Security — лишь один вариант. При единственном бине `AuditorAware` его можно обнаружить автоматически; `auditorAwareRef` явно выбирает нужный бин. Альтернатива аннотациям на полях — реализовать `Auditable`; это сильнее связывает доменную модель со Spring Data.

```java
// 1. Включить аудит и определить источник автора
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class JpaConfig {

    @Bean
    public AuditorAware<String> auditorProvider() {
        AuthenticationTrustResolver trustResolver = new AuthenticationTrustResolverImpl();
        return () -> Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication())
            .filter(trustResolver::isAuthenticated)
            .map(Authentication::getName);
    }
}

// 2. Базовая аудируемая сущность
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
public abstract class AuditableEntity {

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private Instant updatedAt;

    @CreatedBy
    @Column(name = "created_by", updatable = false)
    private String createdBy;

    @LastModifiedBy
    @Column(name = "updated_by")
    private String updatedBy;
}

// 3. Сущность наследует аудит-поля
@Entity
@Table(name = "products")
public class Product extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private BigDecimal price;
}
```

При JPA `@PrePersist` заполняются поля создания; по умолчанию `@EnableJpaAuditing(modifyOnCreate = true)` также ставит last-modified поля **при создании**. При фактическом обновлении `@PreUpdate` меняет last-modified поля; один вызов `save()` без изменения сущности не обещает `UPDATE` и нового времени. `createdAt`/`createdBy` не должны переписываться при обновлении. `setDates = true` — настройка по умолчанию; для иного источника времени есть `dateTimeProviderRef`.

Для этого механизма нужны включённая инфраструктура и JPA listener; документация Spring Data JPA 4.1.1 также указывает `spring-aspects.jar` в classpath. Следите, чтобы `AuditorAware` не считал анонимный `Authentication` реальным пользователем: `Authentication::isAuthenticated` само по себе недостаточно, поэтому в примере используется `AuthenticationTrustResolver`. Для фоновых задач и bulk-операций см. Q39. [Spring Data JPA Auditing](https://docs.spring.io/spring-data/jpa/reference/auditing.html); [`@EnableJpaAuditing` API](https://docs.spring.io/spring-data/jpa/reference/api/java/org/springframework/data/jpa/repository/config/EnableJpaAuditing.html); [Spring Security `AuthenticationTrustResolver`](https://docs.spring.io/spring-security/reference/api/java/org/springframework/security/authentication/AuthenticationTrustResolver.html).

## Q19. (!) Какие состояния имеет сущность в `JPA`?

> [!quiz-input]
> ```java
> // Вызов через Spring-прокси. Persistence context присоединён к транзакции.
> @Transactional
> public void entityLifecycleDemo() {
>     User user = new User("John");
>
>     entityManager.persist(user);
>     user.setEmail("john@example.com");
>
>     entityManager.flush();
>
>     entityManager.detach(user);
>     user.setEmail("new@example.com");
>
>     User merged = entityManager.merge(user);
>
>     entityManager.remove(merged);
> }
> ```

Сущность в `JPA` проходит четыре состояния, и от текущего состояния зависит, попадут ли ваши изменения в БД. Понимание этого цикла — ключ к работе с `Persistence Context` (кэшем первого уровня) и к объяснению странных багов вроде «поменял поле, а в БД ничего не изменилось».

Коротко о состояниях:
- **New/Transient** — обычный Java-объект, `EntityManager` о нём не знает.
- **Managed/Persistent** — привязан к `EntityManager`; любое изменение полей будет синхронизировано в БД при flush (dirty checking).
- **Detached** — был managed, но контекст закрылся; изменения больше не отслеживаются.
- **Removed** — помечен на удаление, `DELETE` уйдёт при flush/commit.

| Состояние | Описание | Отслеживается EM | В БД |
|-----------|----------|:----------------:|:----:|
| **New** (Transient) | Создан, ещё не передан под управление JPA; ID может быть назначен приложением | Нет | Назначенный ID сам не вставляет строку |
| **Managed** (Persistent) | Связан с `EntityManager` | Да | Новая запись может ожидать flush |
| **Detached** | Был managed, но больше не связан с текущим контекстом | Нет | Состояние БД не обязано совпадать с объектом |
| **Removed** | Помечен на удаление | Да, до завершения операции | Удаление синхронизируется при flush/commit |


```mermaid
stateDiagram-v2
    [*] --> New: new Entity()
    New --> Managed: persist() / save()
    Managed --> Detached: detach() / clear() / close()
    Managed --> Removed: remove() / delete()
    Detached --> Managed: merge() → managed-результат
    Removed --> Removed: flush может отправить DELETE
    Removed --> [*]: commit фиксирует удаление
    Removed --> [*]: rollback отменяет изменения БД
    Managed --> Managed: flush() → SQL
    Managed --> Detached: commit при transaction-scoped PC

    note right of Managed
        Отслеживается EntityManager.
        Dirty checking при flush/commit.
    end note

    note right of Detached
        Не отслеживается.
        Изменения не попадут в БД.
        merge не меняет исходный экземпляр.
    end note
```

После `flush()` транзакцию всё ещё можно откатить, даже если SQL `DELETE` уже отправлен. После rollback прежние Java-объекты не служат снимком состояния БД. Проверяйте его в новом контексте.

**Семантика `save()` поверх этих состояний.** Spring Data JPA выбирает `EntityManager.persist()` для сущности, которую считает новой, и `EntityManager.merge()` для остальных. После `persist()` сам аргумент становится managed. При `merge(detached)` состояние копируется в **возвращённый** managed-экземпляр (он может уже существовать в контексте), а аргумент остаётся detached. При `merge(managed)` возвращается тот же экземпляр. Поэтому при неизвестном состоянии объекта используйте результат `save()`.

«Новая или нет» Spring Data определяет по стратегиям, в порядке приоритета:

- сущность реализует `Persistable` → решает её собственный метод `isNew()`;
- есть поле `@Version` ссылочного (не примитивного) типа → новая, пока version == `null`;
- иначе по `@Id` → новая, пока id == `null`; примитивный `@Version` для такой проверки не подходит.

Подводный камень: новая сущность с присвоенным приложением ID и без ссылочного `@Version` по стандартной стратегии считается «не новой»: `save()` вызовет `merge()`. Провайдеру может понадобиться дополнительное чтение БД, если нужной сущности нет в persistence context; обязательный `SELECT` перед каждым `merge()` контракт JPA не обещает. Для назначаемых ID явно задайте `Persistable.isNew()` с корректным переходом флага после сохранения/загрузки либо используйте ссылочный `@Version`. [Jakarta Persistence 3.2, lifecycle и merge](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2); [Spring Data JPA 4.1.1, Persisting Entities](https://docs.spring.io/spring-data/jpa/reference/jpa/entity-persistence.html).

## Q20. Что такое `@EntityListeners` и callback-методы жизненного цикла?

JPA вызывает callback-методы при операциях с сущностью: `persist`, `remove`, фактическом SQL `UPDATE`, загрузке или `refresh`. Эти callbacks привязаны к жизненному циклу управляемой сущности, а не ко всем SQL-запросам (см. Q39).

Два способа объявить callback'и:
- **Прямо в сущности** — методы без аргументов с `@PrePersist`, `@PreUpdate` и т.д.; подходят для простой подготовки собственных полей.
- **В отдельном listener-классе** через `@EntityListeners` — метод получает экземпляр сущности аргументом. Это удобно для общей локальной логики нескольких сущностей; внешние действия требуют отдельного решения по транзакции.

```java
// Callback-аннотации прямо на сущности
@Entity
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private OrderStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = OrderStatus.CREATED;
        }
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    @PreRemove
    void onRemove() {
        // Валидация: нельзя удалить оплаченный заказ
        if (this.status == OrderStatus.PAID) {
            throw new IllegalStateException("Cannot delete paid order");
        }
    }
}
```

```java
// Альтернатива: callback в отдельном listener-классе
public class OrderDisplayListener {

    @PostLoad
    public void afterLoad(Order order) {
        order.setDisplayLabel("Order #" + order.getId());
    }
}

@Entity
@EntityListeners(OrderDisplayListener.class)
public class Order {
    @Id
    private Long id;

    @Transient
    private String displayLabel;

    public Long getId() { return id; }
    public void setDisplayLabel(String label) { this.displayLabel = label; }
}
```

| Callback | Когда срабатывает |
|----------|-------------------|
| `@PrePersist` | При `persist` до вставки; ID стратегии `IDENTITY` здесь ещё недоступен |
| `@PostPersist` | После SQL `INSERT`, но не обязательно после commit |
| `@PreUpdate` / `@PostUpdate` | До / после фактического SQL `UPDATE`; один `save()` без изменений его не обещает |
| `@PreRemove` | При вызове `remove`, до SQL `DELETE` |
| `@PostRemove` | После SQL `DELETE`, но не обязательно после commit |
| `@PostLoad` | После загрузки или `refresh` сущности |

**Границы:** спецификация допускает изменение собственных нереляционных полей и исключение из callback (runtime exception пометит присоединённую транзакцию на rollback). Для переносимого кода она **не рекомендует** из callback вызывать `EntityManager`/запросы, трогать другие сущности или менять отношения в том же контексте. `@PostPersist`/`@PostRemove` не подтверждают commit: отправка внешнего сообщения в них может пережить последующий rollback. Событие можно публиковать из сервисного слоя и обрабатывать через `@TransactionalEventListener` (по умолчанию `AFTER_COMMIT`); для надёжной доставки нужен журнал публикаций, например transactional outbox или Spring Modulith Event Publication Registry. [Jakarta Persistence 3.2, callbacks](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2); [Spring Framework, transaction-bound events](https://docs.spring.io/spring-framework/reference/data-access/transaction/event.html); [Spring Modulith, event publication registry](https://docs.spring.io/spring-modulith/reference/events.html).

## Q21. Что такое `FlushMode` и когда его менять?

`flush` синхронизирует изменения управляемых сущностей с БД (`INSERT`/`UPDATE`/`DELETE`), но не подтверждает транзакцию. Режим flush управляет тем, когда провайдер выполняет эту синхронизацию; вызов `EntityManager.flush()` остаётся явным способом потребовать её сейчас.

Стандарт JPA определяет `FlushModeType.AUTO` (по умолчанию) и `COMMIT`. При `AUTO` внутри присоединённой транзакции изменения, **способные повлиять на результат запроса**, должны быть видны ему; провайдер может выполнить flush или обеспечить видимость иным способом. Hibernate 7.4 перед JPQL/HQL делает flush при пересечении запроса с ожидающими изменениями, а также перед нативным SQL без зарегистрированной синхронизации. Это не означает flush перед каждым `SELECT`.

| FlushMode | Когда flush | Использование |
|-----------|------------|---------------|
| JPA `AUTO` (default) | Перед commit и при необходимости для видимости изменений запросу | Обычная семантика чтения после записи |
| JPA `COMMIT` | При commit; провайдер вправе выполнить flush и раньше | Результат запроса относительно ещё не сброшенных изменений не определён стандартом |
| Hibernate `MANUAL` | Только явный `flush()` | Специфичный режим Hibernate; требует полного контроля приложения |

```java
@Transactional
public void batchInsertWithFlushControl(List<CreateUserRequest> requests) {
    for (int i = 0; i < requests.size(); i++) {
        User user = new User(requests.get(i));
        entityManager.persist(user);

        if ((i + 1) % 50 == 0) {
            entityManager.flush(); // синхронизируем накопленные изменения
            entityManager.clear(); // освобождаем managed-объекты из контекста
        }
    }
    if (requests.size() % 50 != 0) {
        entityManager.flush();
        entityManager.clear();
    }
}
```

Здесь **режим не меняется**: в цикле нет запросов, от которых нужно подавлять auto-flush. `flush()`/`clear()` каждые 50 объектов ограничивают размер persistence context, но сами по себе не включают JDBC batching; для него нужна настройка `hibernate.jdbc.batch_size`, а генерация ID через `IDENTITY` в Hibernate 7.4 отключает insert batching. `COMMIT` выбирайте только если промежуточные запросы не зависят от накопленных изменений и это проверено измерениями; в отличие от `AUTO`, JPA не определяет их видимость. [Jakarta Persistence 3.2, FlushModeType](https://jakarta.ee/specifications/persistence/3.2/apidocs/jakarta.persistence/jakarta/persistence/flushmodetype); [Hibernate ORM 7.4, Flushing и Batching](https://docs.hibernate.org/orm/7.4/userguide/html_single/).

## Q22. (!) Что такое `FetchType LAZY` vs `EAGER`?

> [!quiz-input]
> ```java
> // Jakarta Persistence 3.2. Сравните показанный fetch с заменой LAZY на EAGER.
>
> @Entity
> public class User {
>
>     @Id
>     private Long id;
>     @ManyToOne(fetch = FetchType.LAZY)
>     @JoinColumn(name = "department_id")
>     private Department department;
>     @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
>     private List<Order> orders;
> }
> ```

`FetchType` задаёт политику загрузки связи. По Jakarta Persistence 3.2 `EAGER` — **обязательство** загрузить её до выдачи результата, `LAZY` — **подсказка** отложить загрузку: провайдер вправе загрузить её раньше. Ни одна из стратегий сама по себе не задаёт форму SQL.

| Связь | FetchType по умолчанию | Важная граница |
|---|---|---|
| `@ManyToOne`, `@OneToOne` | `EAGER` | Может быть JOIN или отдельный SELECT; Hibernate JPQL без `JOIN FETCH` способен дать N+1 вторичных запросов. |
| `@OneToMany`, `@ManyToMany` | `LAZY` | Коллекция обычно загружается при обращении, но явный fetch в запросе или решение провайдера может загрузить её раньше. |

```java
@Entity
public class User {

    @Id
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<Order> orders;
}
```

```mermaid
flowchart TD
    A[Запрос User] --> B{Политика и план запроса}
    B -->|EAGER| C[Связь загружена до выдачи результата]
    C --> D[JOIN или отдельный SELECT]
    B -->|LAZY| E[Загрузка может быть отложена]
    E -->|обращение при открытом контексте| F[Инициализация связи]
```

Для контроля выборки обычно задают `LAZY` связям и явно выбирают нужный fetch-план для конкретного запроса (`JOIN FETCH`, `@EntityGraph`, batch/subselect). Это особенно полезно для to-one связей с умолчанием `EAGER`: при JPQL без fetch join Hibernate может выполнить вторичные SELECT для каждой строки. `LAZY` не означает обязательный proxy или один SELECT при каждом обращении; фактический план проверяйте по SQL и профилю нагрузки.

**`LazyInitializationException`** возникает при доступе к ещё не загруженной связи после закрытия Hibernate `Session`. Сам commit сервисной транзакции не обязательно закрывает session: в web-приложении может действовать OSIV. Чтобы не зависеть от него:

- загрузите требуемую связь внутри сервисной транзакции через подходящий fetch-план;
- обращайтесь к ней, пока persistence context открыт;
- отдавайте наружу DTO с уже подготовленными полями вместо неинициализированной сущности.

**OSIV (`Open EntityManager in View`)** в web-приложении Spring Boot включён по умолчанию и держит `EntityManager` открытым на время обработки запроса, позволяя lazy-загрузку после сервисного метода. Это может скрывать дополнительные SQL в контроллере или сериализаторе; решение об OSIV принимайте явно. Для строгой границы доступа к данным установите `spring.jpa.open-in-view=false` и подготовьте результат в сервисе. [Jakarta Persistence 3.2 `FetchType`](https://jakarta.ee/specifications/persistence/3.2/apidocs/jakarta.persistence/jakarta/persistence/fetchtype); [Hibernate ORM 7.4, fetching](https://docs.hibernate.org/orm/7.4/userguide/html_single/); [Hibernate `LazyInitializationException`](https://docs.hibernate.org/orm/7.4/javadocs/org/hibernate/LazyInitializationException.html); [Spring Boot, Open EntityManager in View](https://docs.spring.io/spring-boot/reference/data/sql.html).

## Q23. (!) Что такое N+1 проблема и как её решить?

**N+1** — это 1 запрос за список из N сущностей плюс до N отдельных запросов за их связями. Классический случай — обращение к lazy-связи в цикле. Но и `EAGER` to-one связь в Hibernate может дать N+1: JPQL без `JOIN FETCH` иногда загружает её вторичными SELECT ещё до возврата списка. Точное число зависит от кэша, повторяющихся связей и fetch-плана.

Способ решения выбирают по нужным данным: `JOIN FETCH` загружает связь с корнем, `@EntityGraph` задаёт требуемый граф загрузки, batch/subselect объединяют дополнительные запросы, а DTO-проекция позволяет вообще не материализовать связи. `@EntityGraph` не гарантирует конкретный JOIN или ровно один SQL — проверяйте реальные запросы.

```java
@Transactional(readOnly = true)
public List<UserDto> getAllUsersWithOrders() {
    List<User> users = userRepository.findAll();

    return users.stream()
        .map(user -> new UserDto(
            user.getName(),
            user.getOrders().size()
        ))
        .toList();
}
```

В показанном коде для N пользователей при незагруженных коллекциях, без кэша и пакетной загрузки Hibernate может выполнить один SELECT за пользователями и N SELECT за заказами.

### Решения

**1. `JOIN FETCH` в JPQL:**
```java
@Query("SELECT u FROM User u LEFT JOIN FETCH u.orders WHERE u.status = :status")
List<User> findByStatusWithOrders(@Param("status") UserStatus status);
// Один SQL с JOIN для этой связи; LEFT сохраняет пользователей без заказов
```

**2. `@EntityGraph`:**
```java
@EntityGraph(attributePaths = {"orders", "orders.items"})
List<User> findByStatus(UserStatus status);
// Граф требует загрузить указанные пути; форму SQL выбирает Hibernate
```

**3. `@BatchSize` (Hibernate):**
```java
@Entity
public class User {
    @OneToMany(mappedBy = "user")
    @BatchSize(size = 25) // загружает orders для 25 users за один запрос
    private List<Order> orders;
}
// Вместо N отдельных дозагрузок — обычно около ceil(N/25) пакетных SELECT
```

**4. Глобальный `batch_size` в конфиге:**
```yaml
spring:
  jpa:
    properties:
      hibernate:
        default_batch_fetch_size: 25
```

**5. DTO-проекция (вообще без связей):**
```java
@Query("SELECT new com.example.UserOrderCount(u.id, u.name, COUNT(o)) " +
       "FROM User u LEFT JOIN u.orders o GROUP BY u.id, u.name")
List<UserOrderCount> getUserOrderCounts();
// 1 запрос, без загрузки сущностей
```

Не объединяйте несколько независимых коллекций одним fetch join без проверки: возможны декартово произведение и, для нескольких bag-коллекций Hibernate, `MultipleBagFetchException`. При пагинации по коллекции отдельно проверяйте версию Hibernate и итоговый SQL/план. **Как обнаружить N+1:** включить логирование SQL (`spring.jpa.show-sql=true` или `logging.level.org.hibernate.SQL=DEBUG`) и смотреть количество запросов; в тестах можно считать запросы через [datasource-proxy](https://github.com/ttddyy/datasource-proxy). [Hibernate ORM 7.4, fetching](https://docs.hibernate.org/orm/7.4/userguide/html_single/); [Jakarta Persistence 3.2, entity graphs](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2); [Spring Data JPA, query methods](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html).

## Q24. Что такое `@EntityGraph` и как он работает?

`@EntityGraph` — декларативный способ задать граф атрибутов для конкретного метода репозитория, не переписывая JPQL с `JOIN FETCH`. `attributePaths` или именованный граф указывают, что требуется загрузить; Jakarta Persistence не предписывает `LEFT JOIN` или один SQL. Hibernate может использовать JOIN либо дополнительные запросы, поэтому число SQL проверяйте для конкретного запроса.

Граф удобен, когда требуется описать загрузку связей без изменения маппинга сущности; именованный граф можно переиспользовать на нескольких методах.

```java
@Entity
@NamedEntityGraph(
    name = "User.withOrdersAndItems",
    attributeNodes = {
        @NamedAttributeNode(value = "orders", subgraph = "orders-items")
    },
    subgraphs = {
        @NamedSubgraph(name = "orders-items",
                        attributeNodes = @NamedAttributeNode("items"))
    }
)
public class User {
    @Id
    private Long id;
    private String name;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<Order> orders;
}

public interface UserRepository extends JpaRepository<User, Long> {

    // Ad-hoc EntityGraph через attributePaths
    @EntityGraph(attributePaths = {"orders"})
    List<User> findByStatus(UserStatus status);

    // Именованный EntityGraph
    @EntityGraph(value = "User.withOrdersAndItems", type = EntityGraphType.LOAD)
    Optional<User> findById(Long id);

    // EntityGraph + @Query
    @EntityGraph(attributePaths = {"orders", "department"})
    @Query("SELECT u FROM User u WHERE u.createdAt > :after")
    List<User> findRecentUsers(@Param("after") LocalDateTime after);
}
```

**`LOAD` vs `FETCH`:**
- `EntityGraphType.LOAD` — указанные атрибуты считаются `EAGER`, остальные сохраняют свои настройки маппинга;
- `EntityGraphType.FETCH` — указанные атрибуты считаются `EAGER`, остальные трактуются как `LAZY`-подсказка. Провайдеру разрешено загрузить и дополнительные данные.

**Подводный камень:** JOIN по коллекции размножает строки **на уровне SQL**. Hibernate 6+ удаляет дубликаты корневых сущностей из результата fetch join в памяти; `DISTINCT` не нужен только ради этого. `Set` вместо `List` не устраняет декартово произведение и не является средством исправления SQL. Для нескольких коллекций и пагинации оценивайте план, объём строк и версию Hibernate. [Jakarta Persistence 3.2, entity graphs](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2); [Spring Data JPA, `@EntityGraph`](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html); [Hibernate ORM 7.4, fetch joins и DISTINCT](https://docs.hibernate.org/orm/7.4/userguide/html_single/).

## Q25. Что такое `CascadeType` и когда применять каскады?

> [!quiz-input]
> ```java
> // Сначала сохраните новый заказ с новыми позициями.
> // В другой транзакции загрузите тот же заказ, вызовите removeItem для
> // управляемой позиции и выполните flush. Сравните состояние строк в БД.
>
> @Entity
> public class Order {
>     @Id
>     @GeneratedValue(strategy = GenerationType.IDENTITY)
>     private Long id;
>     @OneToMany(mappedBy = "order",
>                cascade = {CascadeType.PERSIST, CascadeType.MERGE},
>                orphanRemoval = true)
>     private List<OrderItem> items = new ArrayList<>();
>
>     public void addItem(OrderItem item) {
>         items.add(item);
>         item.setOrder(this);
>     }
>
>     public void removeItem(OrderItem item) {
>         items.remove(item);
>         item.setOrder(null);
>     }
> }
>
> @Entity
> public class OrderItem {
>     @Id
>     @GeneratedValue(strategy = GenerationType.IDENTITY)
>     private Long id;
>
>     @ManyToOne(fetch = FetchType.LAZY)
>     @JoinColumn(name = "order_id")
>     private Order order;
>
>     private String productName;
>     private int quantity;
>     private BigDecimal price;
> }
> ```

`CascadeType` задаёт, какие операции над сущностью распространяются по конкретной связи. Например, при `persist(order)` каскад `PERSIST` распространяет сохранение на новые `OrderItem`; Spring Data `save()` выберет `persist` для нового `Order` или `merge` для существующего по своей стратегии определения нового объекта.

Каскады выбирают по жизненному циклу связи; `ALL` включает `PERSIST`, `MERGE`, `REMOVE`, `REFRESH` и `DETACH`. Отдельный параметр `orphanRemoval = true` доступен для `@OneToMany`/`@OneToOne` с приватно принадлежащими дочерними сущностями: удаление **управляемого** ребёнка из связи приводит к `remove` при flush. Для `new`, `detached` или уже `removed` объекта эта семантика не применяется. В отличие от этого, `CascadeType.REMOVE` срабатывает при удалении самого родителя; при `orphanRemoval=true` его удаление тоже каскадируется к детям без отдельного `REMOVE`.

```java
@Entity
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // PERSIST/MERGE распространяются по связи; orphanRemoval удаляет управляемого сироту при flush
    @OneToMany(mappedBy = "order",
               cascade = {CascadeType.PERSIST, CascadeType.MERGE},
               orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(item);
        item.setOrder(this); // синхронизация обеих сторон связи
    }

    public void removeItem(OrderItem item) {
        items.remove(item);
        item.setOrder(null); // поддерживаем обе стороны связи; удаление сироты — при flush
    }
}

@Entity
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private Order order;

    private String productName;
    private int quantity;
    private BigDecimal price;
}
```

```java
@Transactional
public Order createOrderWithItems(CreateOrderRequest request) {
    Order order = new Order();

    request.items().forEach(itemReq -> {
        OrderItem item = new OrderItem();
        item.setProductName(itemReq.productName());
        item.setQuantity(itemReq.quantity());
        item.setPrice(itemReq.price());
        order.addItem(item); // cascade PERSIST сохранит item вместе с order
    });

    return orderRepository.save(order);
    // Один вызов save() — INSERT order + INSERT для каждого item
}
```

| CascadeType | Что каскадируется | Когда использовать |
|-------------|--------------------|--------------------|
| `PERSIST` | `persist()` | Новые зависимые дети (`Order` → `OrderItem`) |
| `MERGE` | `merge()` | Копирование состояния в managed-граф |
| `REMOVE` | `remove()` | Удаление приватно принадлежащих детей вместе с родителем |
| `REFRESH`, `DETACH` | `refresh()`, `detach()` | Только если эти операции нужны всему графу |
| `ALL` | Все пять операций выше | Лишь когда их семантика нужна всей связи |

**Осторожно с `@ManyToMany`:** `REMOVE`/`ALL` распространяет удаление **сущности-партнёра** при `remove` владельца, а не при обычном удалении элемента из коллекции. Для разделяемых `User` → `Role` это может затронуть роли других пользователей; спецификация считает `cascade=REMOVE` вне `@OneToOne`/`@OneToMany` непереносимым. При удалении элемента коллекции обычно меняется запись таблицы связи. [Jakarta Persistence 3.2, `CascadeType`](https://jakarta.ee/specifications/persistence/3.2/apidocs/jakarta.persistence/jakarta/persistence/cascadetype); [orphan removal и каскады](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2); [Spring Data JPA, `save`](https://docs.spring.io/spring-data/jpa/reference/jpa/entity-persistence.html).

## Q26. Что такое `@Embedded` и `@Embeddable`?

`@Embeddable` помечает тип без собственной persistent identity и `@Id`; его состояние принадлежит сущности-владельцу. `@Embedded` задаёт одиночное встраиваемое поле: у самого embeddable нет отдельной таблицы, его состояние хранится в таблице или таблицах владельца. Для коллекции embeddable через `@ElementCollection` нужна уже таблица коллекции.

Зачем: группировать логически связанные поля (`amount` + `currency` → `Money`; `street` + `city` + `zip` → `Address`) в осмысленный тип с поведением, не плодя для них отдельную таблицу и связь. Это про чистоту модели, а не про маппинг ради маппинга.

```java
@Embeddable
public record Money(
    @Column(name = "amount", nullable = false)
    BigDecimal amount,

    @Column(name = "currency", length = 3, nullable = false)
    String currency
) {
    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Currency mismatch");
        }
        return new Money(this.amount.add(other.amount), this.currency);
    }
}

@Embeddable
public record Address(
    String street,
    String city,
    String zipCode,
    String country
) {}

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private Money total; // → колонки amount, currency

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "street", column = @Column(name = "shipping_street")),
        @AttributeOverride(name = "city", column = @Column(name = "shipping_city")),
        @AttributeOverride(name = "zipCode", column = @Column(name = "shipping_zip")),
        @AttributeOverride(name = "country", column = @Column(name = "shipping_country"))
    })
    private Address shippingAddress;

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "street", column = @Column(name = "billing_street")),
        @AttributeOverride(name = "city", column = @Column(name = "billing_city")),
        @AttributeOverride(name = "zipCode", column = @Column(name = "billing_zip")),
        @AttributeOverride(name = "country", column = @Column(name = "billing_country"))
    })
    private Address billingAddress;
}
```

**Зачем `@AttributeOverrides`:** при повторном встраивании `Address` имена колонок могут совпасть. Явные override задают разные колонки для `shippingAddress` и `billingAddress`; они меняют SQL-маппинг, а не имена Java-полей. Для ассоциаций внутри embeddable используют `@AssociationOverride`.

**Граница версий:** Java `record` доступен с Java 16, а поддержка record как `@Embeddable` стандартизована в **Jakarta Persistence 3.2**. Record не нужен конструктор без параметров; обычному embeddable-классу он нужен (`public` или `protected`). `@Entity` record быть не может. Record полезен для неизменяемого значения и даёт value-based `equals`/`hashCode`, но обычный embeddable не обязан быть неизменяемым. В более ранних версиях JPA record-embeddable зависит от расширений провайдера. [Jakarta Persistence 3.2 `@Embeddable`](https://jakarta.ee/specifications/persistence/3.2/apidocs/jakarta.persistence/jakarta/persistence/embeddable); [`@AttributeOverride`](https://jakarta.ee/specifications/persistence/3.2/apidocs/jakarta.persistence/jakarta/persistence/attributeoverride); [релиз 3.2](https://jakarta.ee/specifications/persistence/3.2/).

## Q27. Как работает наследование сущностей (`JPA Inheritance`)?

Jakarta Persistence определяет три стратегии маппинга иерархии `@Entity`. `SINGLE_TABLE` (умолчание) и `JOINED` обязательны для провайдера, а поддержка `TABLE_PER_CLASS` в JPA 3.2 **необязательна**. Выбор зависит от полиморфных запросов, ограничений БД и состава подтипов:

- **`SINGLE_TABLE`** — вся иерархия в одной таблице с дискриминатором. Между таблицами наследования JOIN не нужен; поля одного подтипа должны допускать `NULL` для строк других подтипов. Условный `CHECK` может требовать значение только для нужного дискриминатора.
- **`JOINED`** — базовая таблица и таблицы подтипов связаны по первичному ключу. Для материализации подтипа и полиморфного чтения нужны JOIN; это не означает, что любой запрос в приложении обязательно делает JOIN.
- **`TABLE_PER_CLASS`** — каждая таблица конкретного класса содержит и унаследованные поля. Полиморфный запрос обычно требует UNION или отдельных запросов по подтипам; Hibernate показывает UNION ALL. Цена зависит от запроса, объёма данных и СУБД.

```mermaid
graph TD
    subgraph "SINGLE_TABLE"
        ST["payments<br/>id | dtype | amount | card_number | bank_account"]
    end

    subgraph "JOINED"
        J1["payments<br/>id | amount"] --> J2["card_payments<br/>id | card_number"]
        J1 --> J3["bank_payments<br/>id | bank_account"]
    end

    subgraph "TABLE_PER_CLASS"
        TPC1["card_payments<br/>id | amount | card_number"]
        TPC2["bank_payments<br/>id | amount | bank_account"]
    end
```

```java
// SINGLE_TABLE — одна таблица, дискриминатор DTYPE
@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "payment_type")
public abstract class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal amount;
    private LocalDateTime createdAt;
}

@Entity
@DiscriminatorValue("CARD")
public class CardPayment extends Payment {
    private String cardNumber;  // nullable в общей таблице
    private String cardHolder;
}

@Entity
@DiscriminatorValue("BANK")
public class BankPayment extends Payment {
    private String bankAccount; // nullable в общей таблице
    private String bankName;
}

// Полиморфный репозиторий
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    // Возвращает и CardPayment, и BankPayment
    List<Payment> findByAmountGreaterThan(BigDecimal amount);
}
```

| Стратегия | Плюсы | Минусы |
|-----------|-------|--------|
| `SINGLE_TABLE` | Одна таблица, без JOIN между таблицами иерархии | Поля подтипов допускают NULL для других строк; для условной обязательности нужен CHECK |
| `JOINED` | Колонки подтипов в своих таблицах, возможен обычный NOT NULL | JOIN при материализации подтипа и полиморфном чтении |
| `TABLE_PER_CLASS` | Самостоятельные таблицы конкретных классов | Поддержка в JPA необязательна; полиморфное чтение требует объединять подтипы |

**Как выбирать:** `SINGLE_TABLE` удобна, когда полиморфные выборки часты и разреженные поля допустимы; `JOINED` — когда важны отдельные ограничения таблиц подтипов; `TABLE_PER_CLASS` требует проверки поддержки провайдера и SQL конкретных полиморфных запросов. Не обещайте производительность по одной аннотации: сравните планы и ограничения своей БД. [Jakarta Persistence 3.2, inheritance mapping](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2); [Hibernate ORM 7.4, inheritance](https://docs.hibernate.org/orm/7.4/userguide/html_single/); [Jakarta Persistence 3.2 `@CheckConstraint`](https://jakarta.ee/specifications/persistence/3.2/apidocs/jakarta.persistence/jakarta/persistence/checkconstraint).

## Q28. (!) Как работает batch-обработка?

JDBC batching передаёт несколько совместимых SQL-операций одного `PreparedStatement` драйверу пакетом; драйвер обычно отправляет пакет меньшим числом сетевых вызовов. Это уменьшает накладные расходы массовых `INSERT`/`UPDATE`, но не превращает их в один SQL и не гарантирует ровно один round-trip на `batch_size` строк.

В Hibernate 7.4 положительный `hibernate.jdbc.batch_size` **включает** JDBC batching для stateful session; значение задаёт верхний размер пакета. `order_inserts`/`order_updates` — необязательная сортировка операций по типу сущности и ключу ради более полных пакетов; её стоимость нужно измерять. Для большого импорта периодические `flush()`/`clear()` ограничивают размер persistence context и отправляют накопленные операции, но сами по себе batching **не включают**. `flush()` выполняет SQL внутри текущей транзакции, а не делает `commit`. `saveAll()` сохраняет переданные сущности, но не гарантирует JDBC batch без подходящих настроек и генератора ID.

```yaml
# application.yml
spring:
  jpa:
    properties:
      hibernate:
        jdbc:
          batch_size: 50          # максимум операций в одном JDBC batch
        order_inserts: true        # опционально: группировать по типу и ключу
        order_updates: true        # опционально: измерить выигрыш и стоимость
```

```java
@Service
@RequiredArgsConstructor
public class ProductImportService {

    private final EntityManager entityManager;

    @Transactional
    public int importProducts(List<ProductCsvRow> rows) {
        int batchSize = 50;
        int count = 0;

        for (int i = 0; i < rows.size(); i++) {
            Product product = mapToEntity(rows.get(i));
            entityManager.persist(product);
            count++;

            if (count % batchSize == 0) {
                entityManager.flush();  // выполнить накопленные SQL, не commit
                entityManager.clear();  // ограничить размер persistence context
            }
        }

        if (count % batchSize != 0) {
            entityManager.flush();
            entityManager.clear();
        }
        return count;
    }
}
```

**Критический момент с `GenerationType.IDENTITY`:**
```java
// Hibernate 7.4 отключает JDBC insert batching для IDENTITY
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

// SEQUENCE позволяет получить id до INSERT и применять JDBC batching
@Id
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
@SequenceGenerator(name = "product_seq", sequenceName = "product_seq", allocationSize = 50)
private Long id;
```

`IDENTITY` требует INSERT для получения ключа, поэтому Hibernate отключает **insert** batching для такой сущности; это не выключает batching других подходящих операций. `SEQUENCE` даёт ключ до INSERT; при подходящем pooled-генераторе `allocationSize` уменьшает число обращений за ключами. Схема sequence и настройки генератора должны совпадать, а фактическое число JDBC-вызовов зависит от драйвера и набора SQL. Одна длинная `@Transactional`-операция удерживает транзакцию и соединение до завершения; для очень больших импортов отдельно продумывают границы транзакций и чтение входа порциями. [Hibernate ORM 7.4, batching](https://docs.hibernate.org/orm/7.4/userguide/html_single/#batch); [Spring Data JPA, transactions](https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html); [Spring Data JPA, `saveAll`](https://docs.spring.io/spring-data/jpa/docs/current/api/org/springframework/data/jpa/repository/support/SimpleJpaRepository.html).

## Q29. Как настроить второуровневый кэш (`L2 cache`)?

Второуровневый кэш (`L2`) привязан к `EntityManagerFactory`/`SessionFactory` и может переиспользоваться разными `EntityManager`/`Session`. Кэш первого уровня (`L1`, persistence context) принадлежит **одному** `EntityManager`/`Session` и живёт до его закрытия или `clear()`; завершение транзакции само по себе не задаёт время жизни контекста, если он остаётся открытым.

Часто читаемые, редко изменяемые справочники — кандидаты для L2. Повторный поиск по ID **может** обойти БД при попадании в настроенную область кэша; результат зависит от маппинга, инвалидирования и провайдера. L2 хранит состояние сущностей, а не общие для сессий managed-объекты. Кэш коллекции настраивается отдельно.

```mermaid
graph LR
    APP["Приложение"] --> L1["L1 Cache<br/>Persistence Context<br/>(per EntityManager)"]
    L1 --> L2["L2 Cache<br/>EhCache / Hazelcast<br/>(per SessionFactory)"]
    L2 --> DB["Database"]

    style L1 fill:#c8e6c9,stroke:#2e7d32
    style L2 fill:#fff9c4,stroke:#f9a825
```

```yaml
# application.yml
spring:
  jpa:
    properties:
      hibernate:
        cache:
          use_second_level_cache: true  # можно указать явно; с провайдером default true
          region.factory_class: jcache
        javax:
          cache:
            provider: org.ehcache.jsr107.EhcacheCachingProvider
```

Для этого примера нужны `hibernate-jcache` и реализация JCache (например, Ehcache) совместимых версий. `hibernate.javax.cache.provider` задаёт реализацию JCache, а `hibernate.cache.region.factory_class` — интеграцию Hibernate. При выбранном `RegionFactory` L2 по умолчанию включается; без провайдера он не работает. По умолчанию сущности кэшируются выборочно (`ENABLE_SELECTIVE`): `@Cacheable` отмечает сущность, а Hibernate `@Cache` задаёт стратегию/область. Для production задайте размер, eviction и TTL регионов у провайдера; области, созданные с его настройками по умолчанию, могут оказаться неподходящими.

```java
@Entity
@Table(name = "categories")
@Cacheable                    // JPA: включить кэширование
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE) // Hibernate: стратегия
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "category")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE) // отдельная область: ID элементов коллекции
    private List<Product> products;
}
```

| Стратегия | Описание | Когда |
|-----------|----------|-------|
| `READ_ONLY` | Для данных, которые приложение не обновляет | Неизменяемые справочники |
| `READ_WRITE` | Согласованный доступ к одной сущности, без обещания serializable изоляции | Редкие изменения |
| `NONSTRICT_READ_WRITE` | Допускает временно устаревшие чтения | Редкие записи, допустима слабая согласованность |
| `TRANSACTIONAL` | Транзакционная стратегия при поддержке JTA и провайдера | Когда она действительно нужна и поддерживается |

Кэш коллекции `@OneToMany` хранит **идентификаторы** элементов, а не автоматически их состояние; для дочерних сущностей нужен собственный кэш, если требуются попадания без БД. При переносе продукта из категории A в B меняется owning side `Product.category`. Если обновить только её, Hibernate 7.4 по умолчанию может оставить устаревшие ID в ранее закэшированных обратных коллекциях. Настройка `hibernate.cache.auto_evict_collection_cache` по умолчанию выключена. Синхронизируйте обе стороны связи в одной транзакции.

```java
// product, from и to загружены в одной транзакции, from != to.
from.getProducts().remove(product);
product.setCategory(to);
to.getProducts().add(product);
```

Чтобы проверить инвалидацию, загрузите обе коллекции в кэш, перенесите продукт и зафиксируйте транзакцию. В свежих контекстах проверьте, что A не содержит ID продукта, а B содержит его ровно один раз. Вариант, где обновляется только owning side, тоже проверяйте на выбранном маппинге, если полагаетесь на явное включение `hibernate.cache.auto_evict_collection_cache`. [Hibernate ORM 7.4, caching](https://docs.hibernate.org/orm/7.4/userguide/html_single/); [Hibernate ORM 7.4, JCache](https://docs.hibernate.org/orm/7.4/userguide/html_single/#caching-provider-jcache).

## Q30. Что такое `Soft Delete` и как реализовать?

**Soft delete** (мягкое удаление) оставляет строку в таблице и помечает её удалённой. Обычные чтения не показывают такую строку; данные можно сохранить для восстановления или аудита. Нужно решить две разные задачи: заменить физический `DELETE` на изменение индикатора и исключить помеченные строки из чтения.

В Hibernate 6.4+ для сущности есть `@SoftDelete`: при удалении через `EntityManager.remove()` (и обычные методы `JpaRepository.delete…`) Hibernate обновляет индикатор и скрывает строку от обычной загрузки. Это расширение Hibernate, а не стандарт Jakarta Persistence. В Hibernate 7.4 стратегия `TIMESTAMP` записывает время удаления; у неё `NULL` означает активную строку. Для Hibernate 6.4 без проверки нужной версии и схемы можно использовать булеву стратегию `DELETED` (по умолчанию).

```java
@Entity
@Table(name = "users")
@SoftDelete(strategy = SoftDeleteType.TIMESTAMP, columnName = "deleted_at")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
}

public interface UserRepository extends JpaRepository<User, Long> {}
```

При вызове `userRepository.deleteById(id)` используется транзакционный CRUD-метод; `findAll()` возвращает активные строки. Индикатор `deleted_at` в примере принадлежит маппингу `@SoftDelete`: отдельно объявлять его как обычное поле сущности не требуется. Для чтения удалённых строк в административном сценарии используйте отдельный явно контролируемый SQL-запрос с DTO/скалярами: нативный SQL не получает автоматический предикат Hibernate, а возврат той же ORM-сущности может столкнуться с её ограничением мягкого удаления. [Hibernate ORM 7.4, soft delete](https://docs.hibernate.org/orm/7.4/userguide/html_single/#soft-delete); [Spring Data JPA, transactions](https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html).

`@SQLRestriction("deleted_at IS NULL")` (Hibernate 6.3+) — **статическое ограничение для SQL, генерируемого Hibernate**, а не реализация операции удаления. Оно не переводит `remove()` в `UPDATE`; для ручной схемы нужен отдельный механизм записи индикатора. Ограничение нельзя выключить или параметризовать. JPQL bulk `UPDATE` через `@Modifying @Query` выполняется отдельно от состояния уже загруженных сущностей; объявленному методу нужна транзакция в сервисе или `@Transactional` на методе. После bulk-операции учитывайте устаревшие объекты в persistence context: `clearAutomatically` помогает, но может отбросить несброшенные изменения. Прямой SQL и bulk DML проверяйте отдельно на соблюдение правил мягкого удаления; они не заменяют обычный `remove()` с его жизненным циклом. См. [Q8](#q8-что-такое-modifying-и-когда-его-использовать), [Q33](#q33-что-такое-derived-delete-и-deleteby) и [Q39](#q39--где-spring-data-jpa-auditing-не-срабатывает-и-как-учитывать-фоновые-операции). [Hibernate `@SQLRestriction`](https://docs.hibernate.org/orm/7.4/javadocs/org/hibernate/annotations/SQLRestriction.html); [Spring Data JPA, modifying queries](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html).

**Уникальность активных записей:** обычный `UNIQUE(email)` учитывает и помеченные строки. В PostgreSQL частичный уникальный индекс может ограничить уникальность только активными строками:

```sql
-- PostgreSQL: уникальность только для неудалённых записей
CREATE UNIQUE INDEX idx_users_email_active ON users(email) WHERE deleted_at IS NULL;
```

Такой индекс зависит от возможностей СУБД и не делает данные физически удалёнными. [PostgreSQL, partial indexes](https://www.postgresql.org/docs/current/indexes-partial.html).

## Q31. Что такое `Hibernate Filters`?

`Hibernate Filters` добавляют к SQL условие, которое можно параметризовать и включать для конкретной `Session`. Объявление `@FilterDef` + `@Filter` само по себе фильтр не включает: обычно вызывают `session.enableFilter(...).setParameter(...)`; в Hibernate 7.4 есть также `autoEnabled` с поставщиком параметра. В отличие от статического `@SQLRestriction`, фильтр можно выключить для нужного сценария. Условие `@Filter` пишется на языке колонок SQL, а не полей JPQL. [Hibernate ORM 7.4, filtering entities](https://docs.hibernate.org/orm/7.4/userguide/html_single/#pc-filter).

Для контекстного чтения, например по `tenant_id`, параметр берут из доверенного контекста запроса и включают фильтр до выполнения запросов. В Hibernate 7.4 фильтр по умолчанию применяется к запросам сущностей, **но не к прямой загрузке по ключу** (`find`/`findById`); для неё требуется `applyToLoadByKey = true` в `@FilterDef`. Уже находящиеся в persistence context объекты не становятся невидимыми задним числом.

```java
@Entity
@Table(name = "documents")
@FilterDef(name = "tenantFilter",
    parameters = @ParamDef(name = "tenantId", type = String.class),
    applyToLoadByKey = true)
@Filter(name = "tenantFilter", condition = "tenant_id = :tenantId")
public class Document {
    @Id
    private Long id;

    @Column(name = "tenant_id")
    private String tenantId;

    private String title;
    private String content;

    public Long getId() { return id; }
    public String getTitle() { return title; }
}

public interface DocumentRepository extends JpaRepository<Document, Long> {}

record DocumentSummary(Long id, String title) {}

@Component
@RequiredArgsConstructor
class DocumentReader {
    private final EntityManagerFactory factory;
    private final CurrentTenant currentTenant;

    public List<DocumentSummary> findForCurrentTenant() {
        // CurrentTenant возвращает проверенный ID из контекста аутентификации.
        String tenantId = currentTenant.requireId();
        try (Session session = factory.unwrap(SessionFactory.class).openSession()) {
            var tx = session.beginTransaction();
            try {
                session.enableFilter("tenantFilter").setParameter("tenantId", tenantId);
                List<DocumentSummary> result = session.createSelectionQuery(
                    "select d from Document d order by d.id", Document.class)
                    .getResultList().stream()
                    .map(d -> new DocumentSummary(d.getId(), d.getTitle()))
                    .toList();
                tx.commit();
                return result;
            } catch (RuntimeException ex) {
                if (tx.isActive()) tx.rollback();
                throw ex;
            }
        }
    }
}
```

Пример для resource-local транзакций. `DocumentReader` владеет новой `Session`. Фильтр действует с первого чтения до закрытия сессии и не меняет фильтры внешней транзакции. DTO собираются внутри этой области. Чтение в отдельной транзакции не видит незакоммиченные записи внешней. Если необходимо читать в общей транзакции, задавайте проверенный tenant при создании её контекста и сохраняйте этот tenant до закрытия. Метод, который присоединился к чужой сессии, не должен выключать установленный её владельцем фильтр.

**Граница безопасности:** фильтр можно не включить, выключить слишком рано или обойти прямым SQL; ленивая загрузка после `disableFilter` также требует отдельной проверки. Для строгой изоляции арендаторов проверяйте все пути чтения/записи и права в БД; в PostgreSQL дополнительно доступна [Row-Level Security](https://www.postgresql.org/docs/current/ddl-rowsecurity.html). `applyToLoadByKey` тоже проверяйте с ассоциациями: отфильтрованный обязательный target может нарушить ожидания к связи; сочетание с `@NotFound(IGNORE)` Hibernate отдельно отмечает как риск потери данных. [Hibernate ORM 7.4, `@Filter`](https://docs.hibernate.org/orm/7.4/userguide/html_single/#pc-filter).

## Q32. Как создать custom repository implementation?

> [!quiz-input]
> ```java
> // Spring Data JPA 4.1.1. Используется стандартный суффикс,
> // реализация находится в сканируемом пакете, ручной регистрации нет.
> // Какие декларации нужно добавить для подключения findUsersWithComplexCriteria?
> interface UserRepositoryCustom {
>     List<User> findUsersWithComplexCriteria(UserSearchCriteria criteria);
> }
> ```

Когда derived-методов, `@Query` и `Specification` недостаточно для собственной логики доступа к данным, добавляют **фрагмент репозитория**: интерфейс с нужными методами, его реализацию и основной репозиторий, наследующий этот интерфейс вместе с `JpaRepository`. Spring Data собирает их в один репозиторий; фрагмент можно переиспользовать в нескольких репозиториях. Для простого динамического фильтра сначала достаточно `Specification` из [Q17](#q17--что-такое-specifications-и-как-их-использовать).

В Spring Data JPA 4.1.1 при автоматическом обнаружении класс реализации называют **по интерфейсу фрагмента**: `UserRepositoryCustomImpl implements UserRepositoryCustom`. Суффикс `Impl` — значение по умолчанию, его можно настроить. Исторический паттерн `UserRepositoryImpl` по имени **основного** репозитория поддерживается, но считается устаревшим и не рекомендуется. [Spring Data JPA, Custom Repository Implementations](https://docs.spring.io/spring-data/jpa/reference/repositories/custom-implementations.html).

```java
public record UserSearchCriteria(String email, Set<UserStatus> statuses) {}

// Интерфейс фрагмента
public interface UserRepositoryCustom {
    List<User> findUsersWithComplexCriteria(UserSearchCriteria criteria);
}

@RequiredArgsConstructor
public class UserRepositoryCustomImpl implements UserRepositoryCustom {

    private final EntityManager entityManager;

    @Override
    public List<User> findUsersWithComplexCriteria(UserSearchCriteria criteria) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<User> query = cb.createQuery(User.class);
        Root<User> root = query.from(User.class);

        List<Predicate> predicates = new ArrayList<>();

        if (criteria.email() != null) {
            predicates.add(cb.equal(root.get("email"), criteria.email()));
        }
        if (criteria.statuses() != null && !criteria.statuses().isEmpty()) {
            predicates.add(root.get("status").in(criteria.statuses()));
        }

        query.where(predicates.toArray(new Predicate[0]));
        return entityManager.createQuery(query).getResultList();
    }
}

public interface UserRepository extends JpaRepository<User, Long>, UserRepositoryCustom {
    Optional<User> findByEmail(String email);
}
```

Показанный запрос сам по себе можно выразить через `Specification`: здесь он иллюстрирует подключение фрагмента и доступ к `EntityManager`. Реальный повод выделить фрагмент — дополнительный алгоритм, повторное использование или работа с API, которую декларативный запрос выражает хуже. Реализация может быть обычным Spring bean с внедрёнными зависимостями. При специальной конфигурации её можно зарегистрировать вручную с ожидаемым именем bean; фрагмент вне сканируемого пакета — через `META-INF/spring.factories`. Суффикс меняют через `@EnableJpaRepositories(repositoryImplementationPostfix = "CustomImpl")`. [Spring Data JPA, Configuration and Manual Wiring](https://docs.spring.io/spring-data/jpa/reference/repositories/custom-implementations.html).

## Q33. Что такое derived delete и `deleteBy`?

`Derived delete` — методы вида `deleteBy...`/`removeBy...`, которые Spring Data выводит из имени. В Spring Data JPA 4.1.1 такой метод сначала выбирает подходящие **сущности**, затем вызывает удаление каждой из них. Поэтому провайдер может выполнить `@PreRemove` и каскады, в отличие от bulk JPQL `DELETE`. [Spring Data JPA, Derived Delete Queries](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html#jpa.modifying-queries).

Цена — загрузка всех найденных объектов в память и отдельная обработка каждого; число SQL зависит от маппинга, каскадов и пакетирования. Объявленные методы не получают транзакцию автоматически: поставьте `@Transactional` на метод или вызовите его из транзакционного сервиса. Возвращаемый `long` — число удалённых сущностей, `List<Session>` — загруженные перед удалением объекты. [Spring Data JPA, transactionality](https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html).

```java
public interface SessionRepository extends JpaRepository<Session, Long> {

    @Transactional
    long deleteByExpiredAtBefore(LocalDateTime before);

    @Transactional
    List<Session> removeByUserId(Long userId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Session s WHERE s.expiredAt < :before")
    int bulkDeleteExpired(@Param("before") LocalDateTime before);
}
```

**Выбор:** когда нужны JPA-каскады и callback'и, используйте удаление сущностей. Для массовой операции без этих эффектов подходит `@Modifying @Query("DELETE ...")`: один JPQL-вызов, но Hibernate может породить несколько SQL-операторов для сложного маппинга. Bulk-удаление не синхронизирует уже загруженные сущности в persistence context; каскады внешних ключей самой БД при этом остаются отдельным правилом. С `@SoftDelete` из [Q30](#q30-что-такое-soft-delete-и-как-реализовать) обычное удаление сущности меняет индикатор, но поведение bulk-запроса нельзя автоматически приравнивать к `remove()` — проверяйте выбранный способ и версию Hibernate. [Hibernate ORM 7.4, bulk DML](https://docs.hibernate.org/orm/7.4/userguide/html_single/#batch-bulk-hql); [Hibernate ORM 7.4, soft delete](https://docs.hibernate.org/orm/7.4/userguide/html_single/#soft-delete).

## Q34. (!) Как тестировать `Spring Data JPA` репозитории?

Репозитории тестируют через `@DataJpaTest` — это «срезовый» (slice) тест: Spring поднимает только JPA-слой (`EntityManager`, репозитории, маппинг), без веба, сервисов и остального контекста. Тесты получаются быстрыми и сфокусированными именно на доступе к данным.

По умолчанию `@DataJpaTest` выполняет каждый тест в откатываемой транзакции и подменяет **не тестовый** `DataSource` на доступную embedded-БД. Это не обязательно H2: выбор зависит от classpath. Для PostgreSQL-специфичных запросов нужен тест на PostgreSQL, например через Testcontainers. В Spring Boot 3.4+ (в том числе 3.5 и 4.1) `@AutoConfigureTestDatabase` по умолчанию использует `replace = NON_TEST`: автонастроенное подключение к Testcontainers через `@DynamicPropertySource`, `@ServiceConnection` или JDBC URL `jdbc:tc:` распознаётся как тестовое и не заменяется. `replace = NONE` можно указать явно для другой конфигурации или более старой версии; он не обязателен в показанном случае. [Spring Boot 4.1.1, `@DataJpaTest`](https://docs.spring.io/spring-boot/api/java/org/springframework/boot/data/jpa/test/autoconfigure/DataJpaTest.html); [Spring Boot 3.5, `Replace.NON_TEST`](https://docs.spring.io/spring-boot/3.5/api/java/org/springframework/boot/test/autoconfigure/jdbc/AutoConfigureTestDatabase.Replace.html).

```java
@DataJpaTest
@Testcontainers
class UserRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private DataSource dataSource;

    @Test
    void usesContainerDatabase() throws SQLException {
        try (var connection = dataSource.getConnection()) {
            assertThat(connection.getMetaData().getURL()).isEqualTo(postgres.getJdbcUrl());
        }
    }

    @Test
    void findByEmail_shouldReturnUser_whenExists() {
        // given
        User user = new User();
        user.setEmail("test@example.com");
        user.setFirstName("John");
        user.setStatus(UserStatus.ACTIVE);
        entityManager.persistAndFlush(user);
        entityManager.clear();

        // when
        Optional<User> found = userRepository.findByEmail("test@example.com");

        // then
        assertThat(found).isPresent();
        assertThat(found.get().getFirstName()).isEqualTo("John");
    }

    @Test
    void findByStatus_shouldReturnPagedResult() {
        // given
        IntStream.range(0, 25).forEach(i -> {
            User user = new User();
            user.setEmail("user" + i + "@example.com");
            user.setStatus(UserStatus.ACTIVE);
            entityManager.persist(user);
        });
        entityManager.flush();

        // when
        Page<User> page = userRepository.findByStatus(
            UserStatus.ACTIVE,
            PageRequest.of(0, 10, Sort.by("email"))
        );

        // then
        assertThat(page.getContent()).hasSize(10);
        assertThat(page.getTotalElements()).isEqualTo(25);
        assertThat(page.getTotalPages()).isEqualTo(3);
    }

    @Test
    void deactivateInactiveUsers_shouldUpdateStatus() {
        // given
        User oldUser = new User();
        oldUser.setEmail("old@example.com");
        oldUser.setStatus(UserStatus.ACTIVE);
        oldUser.setLastLoginAt(LocalDateTime.now().minusMonths(6));
        entityManager.persistAndFlush(oldUser);

        // when
        int updated = userRepository.deactivateInactiveUsers(
            UserStatus.INACTIVE,
            LocalDateTime.now().minusMonths(3)
        );

        // then
        assertThat(updated).isEqualTo(1);
        entityManager.clear(); // сброс кэша L1
        User reloaded = userRepository.findById(oldUser.getId()).orElseThrow();
        assertThat(reloaded.getStatus()).isEqualTo(UserStatus.INACTIVE);
    }
}
```

**Ключевые практики:**
- `Testcontainers` для PostgreSQL-специфичного поведения — тестируем на нужном диалекте; embedded-БД полезна лишь для сценариев, не зависящих от особенностей СУБД
- `TestEntityManager` для подготовки данных — пишем фикстуры в обход тестируемого репозитория, иначе тест проверяет сам себя
- `entityManager.clear()` после `@Modifying` — сбрасываем L1-кэш, иначе проверка прочитает устаревшую сущность из persistence context, а не реальные данные из БД

## Q35. Какие best practices для производительности `JPA`?

Начинать стоит с измерения SQL и плана выполнения: число запросов, объём строк и время БД подскажут, нужна ли настройка загрузки, индекса или записи. Затем загружайте данные под конкретный сценарий и устраняйте подтверждённые лишние запросы.

| Практика | Проблема | Решение |
|----------|----------|---------|
| Загрузка связей | EAGER и обход LAZY-связей могут дать лишние SELECT | Для нужных связей `LAZY` в маппинге, `@EntityGraph`/`JOIN FETCH` в конкретном запросе; проверять SQL, особенно пагинацию с коллекциями |
| Проекции | Сущность целиком нужна не каждому экрану | Закрытая interface/DTO-проекция на уровне запроса; `.map(Dto::from)` после `findAll()` не уменьшает выборку |
| JDBC batching | Много похожих `INSERT`/`UPDATE` | Настроить `hibernate.jdbc.batch_size` и проверить фактические batch-вызовы; `IDENTITY` мешает batching вставок, `SEQUENCE` может подойти лучше |
| Индексы | Медленный фильтр/сортировка | Сверять `EXPLAIN ANALYZE` и реальные параметры; индекс создавать миграцией по измеренному запросу |
| `readOnly` | Ненужный flush/dirty checking при чтении | `@Transactional(readOnly = true)` — подсказка, не запрет записи; с Hibernate Spring устанавливает flush mode `MANUAL` |
| OSIV | Lazy-запросы после сервисной транзакции | Если отключить `spring.jpa.open-in-view`, подготовить нужные данные внутри сервиса |
| L2 кэш | Повторные чтения по ID редко меняющихся сущностей | Включить совместимый cache provider и выбрать сущности/стратегию; одного `@Cacheable` недостаточно |
| Мониторинг | Невидимые N+1 и дорогие запросы | SQL-логи, Hibernate Statistics и план БД в тесте/профилировании |

```java
// Spring Data JPA 4.1.1: закрытая interface-проекция
interface ProductSummary {
    Long getId();
    String getName();
    BigDecimal getPrice();
}

interface ProductRepository extends JpaRepository<Product, Long>,
        JpaSpecificationExecutor<Product> {

    @EntityGraph(attributePaths = {"category", "reviews"})
    @Query("select p from Product p where p.id = :id")
    Optional<Product> findWithDetailsById(@Param("id") Long id);
}

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Page<ProductSummary> search(ProductFilter filter, Pageable pageable) {
        Specification<Product> spec = buildSpec(filter);
        return productRepository.findBy(spec,
            query -> query.as(ProductSummary.class).page(pageable));
    }

    public ProductDetails getDetails(Long id) {
        return productRepository.findWithDetailsById(id)
            .map(ProductDetails::from)
            .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
```

`findWithDetailsById` задаёт план загрузки для одного продукта. `findBy(spec, query -> query.as(...).page(...))` проецирует **в запросе**; после `findAll()` преобразование через `Page.map(...)` происходит уже в памяти. Проекции вложенных связей и пагинация с `JOIN FETCH` коллекции требуют отдельной проверки генерируемого SQL. [Spring Data JPA 4.1.1, Specifications](https://docs.spring.io/spring-data/jpa/reference/jpa/specifications.html); [Projections](https://docs.spring.io/spring-data/jpa/reference/repositories/projections.html); [Transactions](https://docs.spring.io/spring-data/jpa/reference/jpa/transactions.html). Подробнее — [batch-обработка, Q28](#q28--как-работает-batch-обработка), [L2-кэш, Q29](#q29-как-настроить-второуровневый-кэш-l2-cache), [SQL](../../databases/sql-interview.md).

## Q36. (!) Как работают derived query methods и каков их синтаксис?

> [!quiz-input]
> ```java
> public interface UserRepository extends JpaRepository<User, Long> {
>
>     // SELECT u FROM User u WHERE u.email = ?1
>     Optional<User> findByEmail(String email);
>
>     // SELECT u FROM User u WHERE u.firstName = ?1 AND u.lastName = ?2
>     List<User> findByFirstNameAndLastName(String firstName, String lastName);
>
>     // SELECT u FROM User u WHERE u.age BETWEEN ?1 AND ?2 ORDER BY u.lastName ASC
>     List<User> findByAgeBetweenOrderByLastNameAsc(int minAge, int maxAge);
>
>     // SELECT COUNT(u) FROM User u WHERE u.status = ?1
>     long countByStatus(UserStatus status);
>
>     @Transactional
>     void deleteByDeletedAtIsNotNull();
>
>     // Проверка существования
>     boolean existsByEmail(String email);
>
>     // PostgreSQL. В БД users.created_at имеет ограничение NOT NULL.
>     List<User> findTop5ByStatusOrderByCreatedAtDesc(UserStatus status);
>     Optional<User> findFirstByEmailOrderByCreatedAtDesc(String email);
> }
> ```

**Derived query methods** (запросы по имени метода) — механизм, где имя метода задаёт тип операции, предикат и, при необходимости, сортировку или лимит. Spring Data JPA разбирает имя и строит соответствующий JPA-запрос; конкретный SQL зависит от провайдера и диалекта. [Spring Data JPA 4.1.1, query methods](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html); [keywords](https://docs.spring.io/spring-data/jpa/reference/repositories/query-keywords-reference.html).

**Структура имени метода:**

```
find|read|get|query|search|stream  By  [Conditions]  [OrderBy...]
count | exists | delete | remove   By  [Conditions]
```

**Ключевые слова условий:**

| Ключевое слово | SQL | Пример |
|----------------|-----|--------|
| `And` | `AND` | `findByNameAndEmail` |
| `Or` | `OR` | `findByNameOrEmail` |
| `Is`, `Equals` | `=` | `findByName`, `findByNameIs` |
| `Not` | `!=` | `findByNameNot` |
| `Like` | `LIKE` | `findByNameLike` |
| `StartingWith` | `LIKE 'x%'` | `findByNameStartingWith` |
| `EndingWith` | `LIKE '%x'` | `findByNameEndingWith` |
| `Containing` | `LIKE '%x%'` | `findByNameContaining` |
| `In` | `IN (...)` | `findByStatusIn` |
| `Between` | `BETWEEN` | `findByAgeBetween` |
| `LessThan` / `GreaterThan` | `<` / `>` | `findByPriceLessThan` |
| `IsNull` / `IsNotNull` | `IS NULL` | `findByDeletedAtIsNull` |
| `True` / `False` | `= true` | `findByActiveTrue` |
| `OrderBy` | `ORDER BY` | `findByStatusOrderByCreatedAtDesc` |

**Примеры:**


`findTop5ByStatusOrderByCreatedAtDesc` ограничивает уже отсортированные совпадения. При равной дате добавьте уникальный второй ключ, например `findTop5ByStatusOrderByCreatedAtDescIdAsc`. Если дата допускает NULL, обычный PostgreSQL `DESC` помещает их перед датами даже с таким вторым ключом. Для отбора только датированных записей добавьте `CreatedAtIsNotNull`, для их приоритета без исключения NULL используйте явный `NULLS LAST`. [PostgreSQL 18, ORDER BY](https://www.postgresql.org/docs/18/queries-order.html).

`deleteBy...` не является одним bulk `DELETE`: он сначала выбирает подходящие сущности и удаляет их по одной, чтобы сработали JPA callbacks. Для большого числа строк это требует памяти; объявленному методу нужна транзакционная граница. Подробности и альтернатива через `@Modifying @Query` — в [Q33](#q33-что-такое-derived-delete-и-deleteby).

**Граница применимости:** derived-методы хороши, пока имя читается с первого взгляда. Несколько JOIN'ов, подзапросы и агрегации обычно требуют `@Query` или `Specification`.

## Q37. (!) Как использовать `Specification` API для построения динамических запросов?

> [!quiz-input]
> | Параметр | Условие |
> | --- | --- |
> | Версия | Spring Data JPA 4.1.1. |
> | Исходные данные | Товар 1 активен, бренд отсутствует. Товар 2 неактивен, бренд A. Товар 3 неактивен, бренд B. |
> | Повторное использование | Одна реализация `hasBrandName(brand)` используется и в `active.and(hasBrandName(brand))`, и в `active.or(hasBrandName(brand))`. |
> | Бренд не задан | При `brand == null` набор товаров в каждой композиции должен совпасть с отдельным запросом по `active`. |
> | Бренд задан | При `brand = "A"` OR допускает товар по активности или совпадению бренда. Активный товар с отсутствующей связью `brand` должен остаться в выборке. |
>
> ```java
> public interface ProductRepository extends JpaRepository<Product, Long>,
>         JpaSpecificationExecutor<Product> { }
> ```

`Specification` — функциональный интерфейс Spring Data, тонкая обёртка над JPA `Criteria API`. Один объект `Specification` описывает один предикат (`WHERE`-условие), а лямбда внутри получает `root` (корень запроса), `query` и `cb` (`CriteriaBuilder`) для построения этого условия типобезопасно.

Сила — в композиции: спецификации комбинируются через `.and()`/`.or()`, поэтому динамический фильтр собирается из независимых, переиспользуемых кусочков. Включается это наследованием репозитория от `JpaSpecificationExecutor`, который добавляет метод `findAll(Specification, Pageable)`.

**Включение:**

```java
public interface ProductRepository extends JpaRepository<Product, Long>,
        JpaSpecificationExecutor<Product> { }
```

**Создание Specification:**

```java
// Product.category — связь с Category. Строковый фильтр применяется к Category.name (Q17, Q35).
public class ProductSpecs {

    // Статические фабричные методы
    public static Specification<Product> hasCategory(String category) {
        if (category == null) return Specification.unrestricted();
        return (root, query, cb) -> cb.equal(root.get("category").<String>get("name"), category);
    }

    public static Specification<Product> priceBetween(BigDecimal min, BigDecimal max) {
        if (min == null && max == null) return Specification.unrestricted();
        return (root, query, cb) -> {
            if (min == null) return cb.lessThanOrEqualTo(root.get("price"), max);
            if (max == null) return cb.greaterThanOrEqualTo(root.get("price"), min);
            return cb.between(root.get("price"), min, max);
        };
    }

    public static Specification<Product> nameContains(String keyword) {
        if (keyword == null) return Specification.unrestricted();
        EscapeCharacter escape = EscapeCharacter.DEFAULT;
        String pattern = "%" + escape.escape(keyword.toLowerCase(Locale.ROOT)) + "%";
        return (root, query, cb) ->
            cb.like(cb.lower(root.get("name")), pattern, escape.getEscapeCharacter());
    }

    public static Specification<Product> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("active"));
    }

    // JOIN через Specification
    public static Specification<Product> hasBrandName(String brandName) {
        if (brandName == null) return Specification.unrestricted();
        return (root, query, cb) -> {
            Join<Product, Brand> brandJoin = root.join("brand", JoinType.LEFT);
            return cb.equal(brandJoin.get("name"), brandName);
        };
    }
}
```

`Specification.unrestricted()` (с 3.5.2) пропускается при композиции через `and` и `or`. `cb.conjunction()` даёт истинный предикат, поэтому при `or` делает истинным всё условие. Для буквального поиска `EscapeCharacter` экранирует спецсимволы `LIKE`, а тот же символ передаётся в `cb.like`.

**Комбинирование и использование:**

```java
@Service
public class ProductSearchService {

    private final ProductRepository repository;

    public Page<Product> search(ProductFilter filter, Pageable pageable) {
        Specification<Product> spec = Specification.where(isActive())
            .and(hasCategory(filter.getCategory()))
            .and(priceBetween(filter.getMinPrice(), filter.getMaxPrice()))
            .and(nameContains(filter.getKeyword()));

        return repository.findAll(spec, pageable);
    }
}
```

`isActive().or(hasBrandName("A"))` с `LEFT JOIN` сохраняет активные продукты без бренда. При `INNER JOIN` они отсекаются до проверки OR. Для проверки наличия связи можно также выразить отдельную ветку через `EXISTS`. В 4.1.1 `Specification.where(null)` без указания типа неоднозначен из-за двух перегрузок. Типизированный null вместо спецификации отклоняется. `null`, возвращённый из `toPredicate`, означает отсутствие предиката. Для необязательной спецификации возвращайте `Specification.unrestricted()`. [Исходник Specification 4.1.1](https://github.com/spring-projects/spring-data-jpa/blob/4.1.1/spring-data-jpa/src/main/java/org/springframework/data/jpa/domain/Specification.java).

На тех же трёх товарах сравните одинаковую реализацию для обоих операторов. В таблице перечислены ID в порядке возрастания.

| Вход и композиция | Отсутствующая спецификация и LEFT для заданного бренда | `cb.disjunction()` и тот же LEFT для заданного бренда |
| --- | --- | --- |
| Бренд не задан, OR | [1] | [1] |
| Бренд не задан, AND | [1] | [] |
| Бренд A, OR | [1, 2] | [1, 2] |

`cb.disjunction()` без аргументов даёт ложный предикат. `active OR FALSE` сохраняет результат, а `active AND FALSE` исключает все строки. `Specification.unrestricted()` не участвует ни в одной композиции. При заданном A замена LEFT на INNER оставляет только [2]. Соединение убирает товар 1 из входных строк ещё до оценки предиката OR. Сначала проверьте, какие строки допускает JOIN, затем проверьте логический оператор.

**Устранение повторов корневых объектов после JOIN коллекции:**

```java
public static Specification<Product> withDistinctRoot() {
    return (root, query, cb) -> {
        query.distinct(true);  // предотвращаем дубликаты при JOIN коллекций
        return null; // не добавляем предикат
    };
}
```

`distinct(true)` устраняет повторы корневых результатов. Каждый независимый вызов `root.join(...)` по-прежнему может создать отдельное соединение. В `SimpleJpaRepository` 4.1.1 distinct у Criteria count-запроса приводит к `countDistinct(root)`. Проверьте total на корне с несколькими совпавшими дочерними строками. У отдельной count-спецификации должны сохраниться условия отбора корней. [SimpleJpaRepository 4.1.1](https://github.com/spring-projects/spring-data-jpa/blob/4.1.1/spring-data-jpa/src/main/java/org/springframework/data/jpa/repository/support/SimpleJpaRepository.java).

[Spring Data JPA Specification API](https://docs.spring.io/spring-data/jpa/reference/api/java/org/springframework/data/jpa/domain/Specification.html).

## Q38. (!) Как работают `Projection`-интерфейсы в Spring Data JPA?

`Projection` — способ вернуть из репозитория только нужные поля, а не весь объект-сущность. Меньше данных тянется из БД, меньше трафика и памяти — особенно ощутимо на широких таблицах.

**Варианты проекций:**

### 1. Interface-based Projection

```java
public interface UserSummary {
    Long getId();
    String getFirstName();
    String getLastName();

    default String getFullName() {
        return getFirstName() + " " + getLastName();
    }
}

public interface UserRepository extends JpaRepository<User, Long> {
    List<UserSummary> findByStatus(UserStatus status);
}
```

### 2. Class-based Projection (DTO-проекция)

```java
// Immutable DTO — создаётся через конструктор
public record UserDto(Long id, String firstName, String email) { }

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("SELECT new com.example.UserDto(u.id, u.firstName, u.email) " +
           "FROM User u WHERE u.status = :status")
    List<UserDto> findDtoByStatus(@Param("status") UserStatus status);
}
```

### 3. Dynamic Projection (выбор проекции в runtime)

```java
public interface UserRepository extends JpaRepository<User, Long> {
    <T> List<T> findByStatus(UserStatus status, Class<T> type);
}

// Использование:
List<UserSummary> summaries = repo.findByStatus(ACTIVE, UserSummary.class);
List<UserDto> dtos = repo.findByStatus(ACTIVE, UserDto.class);
List<User> full = repo.findByStatus(ACTIVE, User.class);
```

**Вложенные проекции:**

```java
public interface OrderSummary {
    Long getId();
    BigDecimal getTotalAmount();
    CustomerInfo getCustomer();   // вложенная проекция

    interface CustomerInfo {
        String getEmail();
        String getFullName();
    }
}
```

Закрытая интерфейсная проекция и DTO позволяют ограничить выборку нужными атрибутами верхнего уровня. Вложенная проекция может потребовать загрузки связанного объекта. Геттер с `@Value` и SpEL делает проекцию открытой. Spring Data не может вывести из произвольного выражения безопасный список атрибутов для оптимизации запроса.

[Spring Data JPA Projections](https://docs.spring.io/spring-data/jpa/reference/repositories/projections.html).

## Q39. (!) Где Spring Data JPA Auditing не срабатывает и как учитывать фоновые операции?

Обычную настройку `@EnableJpaAuditing`, `AuditingEntityListener` и полей см. в Q18. Аудит через listener следует **жизненному циклу JPA-сущности**; он не является универсальным перехватчиком SQL и хранит в самой строке лишь последние метаданные, а не историю изменений.

| Сценарий | Что проверить |
|---|---|
| Фоновая задача без пользователя в `SecurityContext` | `AuditorAware` может вернуть `Optional.empty()`: дата заполнится, но автор для новой строки может остаться `null`. Если столбец `NOT NULL`, вставка может завершиться ошибкой. Для такой задачи явно задайте согласованного системного автора; не приписывайте анонимный HTTP-запрос системному пользователю молча. |
| Анонимный HTTP-запрос | В контексте Spring Security может быть `AnonymousAuthenticationToken`; проверка одного `Authentication.isAuthenticated()` не доказывает, что это реальный пользователь. Используйте `AuthenticationTrustResolver` или явную политику для анонимных записей. |
| JPQL `@Modifying` bulk update/delete или прямой SQL | Эти операции обходят изменения управляемых сущностей и их listener-callbacks: аудит-поля автоматически не обновятся. В bulk update задайте их явно или меняйте загруженные сущности; после bulk-запроса учитывайте рассинхронизацию persistence context. |
| Полная история изменений | `createdAt`/`updatedAt` на текущей строке не хранят предыдущие состояния. Нужен отдельный журнал/история, если требуется ответить, что именно менялось. |

`@Version` решает другую задачу — контроль конкурирующих изменений. По Jakarta Persistence 3.2 bulk update также обходит обычную optimistic version check; при ручном bulk-запросе отдельно продумайте версию и условие обновления. [Spring Data JPA Auditing](https://docs.spring.io/spring-data/jpa/reference/auditing.html); [Spring Data JPA Modifying Queries](https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html); [Jakarta Persistence 3.2, Bulk Update](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2); [Spring Security Anonymous Authentication](https://docs.spring.io/spring-security/reference/servlet/authentication/anonymous.html).

## Q40. (!) Как интегрировать `Flyway` со Spring Data JPA?

`Flyway` версионирует схему БД через нумерованные SQL-миграции, а Spring Data JPA работает уже поверх готовой схемы. Разделение ответственности чёткое: за структуру таблиц отвечает Flyway, за маппинг и доступ — JPA.

Ключевой момент порядка: Flyway должен накатить миграции **до** того, как Hibernate инициализирует `EntityManagerFactory`. Поэтому `ddl-auto` ставят в `validate` (не `create`/`update`!) — Hibernate не трогает схему, а лишь сверяет, что таблицы соответствуют сущностям. Стандартная автоконфигурация Spring Boot настраивает эту зависимость.

**Зависимости для Spring Boot 4.1 и PostgreSQL:**

```groovy
implementation 'org.springframework.boot:spring-boot-starter-flyway'
// Для PostgreSQL дополнительно:
implementation 'org.flywaydb:flyway-database-postgresql'
```

**Конфигурация:**

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: validate   # НЕ create/update — схемой управляет Flyway!
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
  flyway:
    enabled: true
    locations: classpath:db/migration   # папка с миграциями
    validate-on-migrate: true           # проверять checksums
```

`spring.flyway.baseline-on-migrate` по умолчанию выключен. Для подключения непустой схемы без таблицы истории включайте его отдельно, после сверки целевой схемы и версии baseline. Миграции с версией до baseline включительно будут считаться уже учтёнными.

**Структура миграций:**

```
src/main/resources/db/migration/
├── V1__create_users.sql
├── V2__create_products.sql
├── V3__add_audit_columns.sql
└── R__refresh_user_view.sql   # repeatable migration (без версии)
```

**Пример миграции:**

```sql
-- V3__add_audit_columns.sql
ALTER TABLE products
    ADD COLUMN created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    ADD COLUMN updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    ADD COLUMN created_by VARCHAR(100) NOT NULL DEFAULT 'system',
    ADD COLUMN updated_by VARCHAR(100) NOT NULL DEFAULT 'system',
    ADD COLUMN version BIGINT NOT NULL DEFAULT 0;

-- Индекс для аудит-запросов
CREATE INDEX idx_products_created_by ON products(created_by);
```

Для полей `Instant` из Q18 с маппингом по умолчанию Hibernate 7.4 использует `TIMESTAMP_UTC`. На PostgreSQL ему соответствует `timestamp with time zone` (`TIMESTAMPTZ`). У `timestamp without time zone` другая семантика. Сверяйте фактический тип колонки явно: `ddl-auto=validate` учитывает эквивалентность типов у диалекта и JDBC-метаданные, поэтому успешная проверка не гарантирует точное совпадение DDL. Если маппинг переопределён, сверяйте DDL с его ожидаемым типом. [PostgreSQLDialect Hibernate 7.4.18](https://github.com/hibernate/hibernate-orm/blob/7.4.18/hibernate-core/src/main/java/org/hibernate/dialect/PostgreSQLDialect.java).

**Порядок при стандартной автоконфигурации Spring Boot:**
1. `DataSource` инициализируется
2. `FlywayAutoConfiguration` запускает миграции
3. `HibernateJpaAutoConfiguration` инициализирует `EntityManagerFactory` (с `validate`)

**Тестирование с `@DataJpaTest` и Flyway:**

```java
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestPropertySource(properties = {
    "spring.flyway.locations=classpath:db/migration,classpath:db/testdata"
})
class ProductRepositoryTest {
    // Flyway выполнит и prod-миграции, и тестовые данные
}
```

[Spring Boot 4.1 Database Initialization](https://docs.spring.io/spring-boot/4.1/how-to/data-initialization.html).

## Q41. (!) Как работает `@EntityGraph` и когда он предпочтительнее `JOIN FETCH`?

`@EntityGraph` — декларативный способ задать, какие связи подтянуть в конкретном запросе, **не меняя `FetchType` в маппинге сущности**. Сущность остаётся с `LAZY`-связями (как и должно быть), а нужный набор связей догружается точечно, под конкретный метод.

Граф отделён от текста запроса. Именованный граф можно использовать в нескольких методах, включая derived-методы. Граф задаёт обязательные для загрузки атрибуты, а способ загрузки и SQL выбирает провайдер. В `JOIN FETCH` тип соединения задаётся явно через `INNER` или `LEFT`. [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2.html#use-of-entity-graphs-in-find-and-query-operations).

**Определение EntityGraph на сущности:**

```java
@Entity
@NamedEntityGraph(
    name = "Order.withItemsAndCustomer",
    attributeNodes = {
        @NamedAttributeNode("items"),
        @NamedAttributeNode(value = "customer", subgraph = "customer-address")
    },
    subgraphs = {
        @NamedSubgraph(
            name = "customer-address",
            attributeNodes = @NamedAttributeNode("address")
        )
    }
)
public class Order {
    @Id Long id;

    @OneToMany(fetch = FetchType.LAZY)
    private List<OrderItem> items;

    @ManyToOne(fetch = FetchType.LAZY)
    private Customer customer;
}
```

**Использование в репозитории:**

```java
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Именованный EntityGraph
    @EntityGraph(value = "Order.withItemsAndCustomer")
    Optional<Order> findById(Long id);

    // Ad-hoc EntityGraph (без @NamedEntityGraph)
    @EntityGraph(attributePaths = {"items", "customer.address"})
    List<Order> findByStatus(OrderStatus status);
}
```

При загрузке коллекции соединением одна корневая сущность может занимать несколько строк SQL. Hibernate 7.4 умеет применять лимит и смещение к корневым сущностям в БД, если диалект поддерживает их в подзапросе. На более ранних версиях или при отсутствии такой поддержки Hibernate может выполнить пагинацию в памяти. Для предсказуемого плана можно сначала выбрать страницу ID, затем загрузить коллекции по этим ID и восстановить исходный порядок либо использовать порционную загрузку через `@BatchSize`. В двухшаговом варианте `IN` не сохраняет порядок, а при PostgreSQL `READ COMMITTED` удаление между SELECT может сократить страницу. Если нужна общая версия данных, используйте подходящую изоляцию в одной транзакции или один поддерживаемый запрос, как в Q15. [Hibernate 7.4, Limits and Fetch Joins](https://docs.hibernate.org/orm/7.4/whats-new/).

`MultipleBagFetchException` возникает при одновременной загрузке соединением нескольких коллекций, отображённых Hibernate как bag. Одна из проверок — как замаппирована каждая коллекция. Тип Java `List` сам по себе этого не определяет.

**Явный запрос подсчёта для `Page`:**

```java
// Граф загрузки для запроса данных и отдельный подсчёт
@EntityGraph(attributePaths = "items")
@Query(value = "SELECT o FROM Order o WHERE o.status = :status",
       countQuery = "SELECT COUNT(o) FROM Order o WHERE o.status = :status")
Page<Order> findByStatus(@Param("status") OrderStatus status, Pageable pageable);
```

`countQuery` задаёт только подсчёт корневых сущностей. Он не меняет SQL запроса данных и сам по себе не переносит пагинацию в БД.

## Q42. Как корректно использовать `@Modifying` с `@Query` для bulk-операций?

`@Modifying` сообщает Spring Data, что `@Query` — это DML (`UPDATE`, `DELETE`, `INSERT`), а не чтение. Spring Data JPA выполняет такой запрос через `executeUpdate()`.

Смысл bulk-операции через `@Modifying` — изменить набор строк в БД без загрузки каждой сущности. Количество SQL-команд зависит от маппинга и провайдера. Но именно «минуя память» и порождает главную тонкость: кэш первого уровня про эти изменения не знает, и его нужно синхронизировать вручную (флаги ниже).

**Базовый синтаксис:**

```java
// Вызов updateStatusByIds из транзакционного сервиса, транзакция записи.
// ids содержит хотя бы один существующий ID. В том же persistence context
// загружен один из этих User, у него изменён lastName, изменения ещё не сброшены.
// Для status передано значение UserStatus, отличное от текущего в БД.
public interface UserRepository extends JpaRepository<User, Long> {

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Transactional
    @Query("UPDATE User u SET u.status = :status WHERE u.id IN :ids")
    int updateStatusByIds(
        @Param("status") UserStatus status,
        @Param("ids") List<Long> ids
    );

    @Modifying
    @Transactional
    @Query("DELETE FROM User u WHERE u.status = :status AND u.updatedAt < :before")
    int deleteInactiveUsers(
        @Param("status") UserStatus status,
        @Param("before") Instant before
    );
}
```

**Критически важно: синхронизация с Persistence Context**

В первом примере `flush` синхронизирует изменение `lastName`, bulk-запрос записывает новый статус, а `clear` отсоединяет все сущности. Старая ссылка на `User` не обновляется. Повторная загрузка в той же транзакции читает оба новых значения. Для пустого списка ID вызывающий код может сразу вернуть 0.

Hibernate кэширует сущности в `PersistenceContext` (1-й уровень кэша). После выполнения `@Modifying`-запроса (который идёт напрямую в БД, минуя кэш) кэш становится устаревшим.

```java
@Modifying(
    clearAutomatically = true,    // очищает PersistenceContext после выполнения
    flushAutomatically = true     // сбрасывает pending changes перед выполнением
)
@Transactional
@Query("""
    UPDATE Product p SET p.price = p.price * :factor
    WHERE p.category.id IN (SELECT c.id FROM Category c WHERE c.name = :cat)
    """)
int adjustPrices(@Param("factor") BigDecimal factor, @Param("cat") String category);
```

**Когда какой флаг использовать:**

| Флаг | Когда нужен |
|------|-------------|
| `clearAutomatically = true` | Если нужно отсоединить все управляемые сущности и заново читать данные. Без предварительного flush несохранённые изменения могут быть потеряны. |
| `flushAutomatically = true` | Если перед `@Modifying` были изменения сущностей в PersistenceContext, которые должны попасть в БД сначала |

**Пример с нативным SQL.** Предполагаем, что связь `Product.category` хранится в `products.category_id`, а имя категории — в `categories.name`.

```java
@Modifying
@Transactional
@Query(
    value = """
        INSERT INTO product_audit (product_id, old_price, new_price, changed_at)
        SELECT p.id, p.price, :newPrice, NOW()
        FROM products p
        JOIN categories c ON c.id = p.category_id
        WHERE c.name = :category
        """,
    nativeQuery = true
)
int insertPriceAuditEntries(
    @Param("category") String category,
    @Param("newPrice") BigDecimal newPrice
);
```

**Возвращаемые типы:** в Spring Data JPA 4.1.1 поддерживаются `int`/`Integer` и `long`/`Long` и `void`. JPA `executeUpdate()` возвращает `int`. Для JPQL счётчик относится к затронутым сущностям, для нативного SQL он отражает число строк по правилам запроса и драйвера. Возврат `long` со стороны репозитория не расширяет диапазон исходного счётчика. [Spring Data JPA 4.1.1 JpaQueryExecution](https://github.com/spring-projects/spring-data-jpa/blob/4.1.1/spring-data-jpa/src/main/java/org/springframework/data/jpa/repository/query/JpaQueryExecution.java).

---

## Q43. (!) Что такое Scroll API и keyset-пагинация в Spring Data (`ScrollPosition`)?

Scroll API (`Spring Data 3.1+`, `Spring Boot 3.1+`) — современная замена `Pageable` для последовательного «пролистывания» больших результатов. Метод репозитория возвращает `Window<T>`, а позиция передаётся через `ScrollPosition`.

Два режима:

| Режим | Как | Глубокие страницы |
|-------|-----|-------------------|
| Offset-based | `ScrollPosition.offset()` | `OFFSET N` деградирует на больших N (БД отбрасывает N строк) |
| Keyset-based (seek) | `ScrollPosition.keyset()` | фильтрует по последнему ключу, стоимость зависит от плана и индекса |

```java
interface OrderRepository extends Repository<Order, Long> {
    Window<Order> findFirst20ByOrderByIdAsc(ScrollPosition position);
}

Window<Order> window = repo.findFirst20ByOrderByIdAsc(ScrollPosition.keyset());
if (!window.isEmpty() && window.hasNext()) {
    ScrollPosition next = window.positionAt(window.size() - 1);
    Window<Order> nextWindow = repo.findFirst20ByOrderByIdAsc(next);
}
```

Offset-позиция эксклюзивна. `ScrollPosition.offset()` обозначает старт до первой записи, а `ScrollPosition.offset(0)` обозначает уже прочитанную первую запись и продолжает со второй.

**Keyset-пагинация** продолжает выборку от последнего ключа. Для сортировки по ID это соответствует `WHERE id > :lastId ORDER BY id`. База избегает пропуска строк через `OFFSET`, а стоимость зависит от плана и подходящего индекса.

Spring Data требует стабильной сортировки, ненулевых атрибутов ключа и их присутствия в результате, включая проекцию. `WindowIterator` упрощает итерацию по окнам. Для нумерованных страниц и общего количества результатов подходит `Page` с `Pageable`. [Spring Data Scrolling](https://docs.spring.io/spring-data/jpa/reference/data-commons/repositories/scrolling.html).

---

## See also

- [Spring Framework](spring-framework-interview.md) — IoC и жизненный цикл бинов репозиториев
- [Spring Boot](spring-boot-interview.md) — автоконфигурация datasource и JPA
- [Spring MVC](spring-mvc-interview.md) — контроллеры, использующие JPA-репозитории
- [Spring WebFlux](spring-webflux-interview.md) — R2DBC как реактивная альтернатива JPA
- [Spring Security](spring-security-interview.md) — UserDetailsService на основе JPA
- [Spring Cloud](spring-cloud-interview.md) — репозитории в cloud-native микросервисах
- [Spring Boot Actuator](spring-boot-actuator-interview.md) — health indicators для datasource
- [Spring Batch](spring-batch-interview.md) — JpaPagingItemReader и batch-доступ к данным
- [Hibernate](../../databases/hibernate-interview.md) — ORM под капотом Spring Data JPA
- [Архитектура баз данных](../../databases/database-architecture-interview.md) — транзакции и производительность

- [Spring AOP](spring-aop-interview.md)
- [Spring Batch](spring-batch-interview.md)
- [Spring Boot Actuator](spring-boot-actuator-interview.md)
- [Spring Boot](spring-boot-interview.md)
- [Spring Cloud](spring-cloud-interview.md)
- [Spring Framework](spring-framework-interview.md)
- [Шпаргалка: Spring Data JPA/Hibernate](../../../frameworks/java-frameworks/spring/spring-data-jpa.md) — теория
- [jOOQ](../../databases/jooq-interview.md) — типобезопасный SQL-DSL как альтернатива ORM, часто комбинируется с JPA для сложных запросов
