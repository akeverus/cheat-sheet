---
title: "Вопросы на собеседовании: JPQL и Criteria API в Hibernate"
description: "JPQL и Criteria API в Hibernate/JPA: синтаксис, subqueries, Criteria Query, JPA Metamodel, Spring Data Specifications, type-safety, native queries"
tags:
  - interview
  - databases
  - hibernate-jpql-criteria-interview
type: "interview"
difficulty: "advanced"
aliases:
  - "Вопросы на собеседовании"
  - "Hibernate JPQL & Criteria API"
  - "JPQL interview"
  - "Criteria API interview"
prerequisites:
  - "[[hibernate-jpql-criteria]]"
next: []
updated: 2026-10-05
---
# Вопросы на собеседовании: JPQL и Criteria API в Hibernate

При выборе запроса к JPA сначала определите, что меняется между вызовами. Для разных значений часто достаточно привязать параметры. Если меняются сами соединения и предикаты, полезно научиться строить запрос по частям.

Дата последнего обновления: 2026-10-05

## Полезные ссылки

### Официальная документация

- [Hibernate JPQL Docs](https://docs.jboss.org/hibernate/orm/current/userguide/html_single/Hibernate_User_Guide.html#hql) – JPQL/HQL документация
- [Hibernate Criteria API](https://docs.jboss.org/hibernate/orm/current/userguide/html_single/Hibernate_User_Guide.html#criteria) – Criteria API
- [Hibernate 7.1: `@Find`](https://docs.hibernate.org/orm/7.1/javadocs/org/hibernate/annotations/processing/Find.html) – генерация finder-методов
- [Baeldung: JPA Criteria](https://www.baeldung.com/hibernate-criteria-queries) – практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

## Q1. Какие способы запросов существуют в JPA/Hibernate?

```text
1. Поиск User по email. Текст запроса по модели фиксирован.
2. Конструктор отчёта. В Java нужно добавлять и убирать предикаты
   и соединения по выбранным фильтрам без сборки текста запроса.
3. Отчёт PostgreSQL. Требуется выполнить заданный SQL с crosstab()
   из расширения tablefunc в секции FROM.
```

| Способ | Что проверяется | Как меняется запрос |
|---|---|---|
| JPQL | Провайдер разбирает текст по модели сущностей | Можно собрать другой текст из заранее заданных частей. Параметры меняют значения |
| Criteria API | Компилятор проверяет ссылки на атрибуты статической метамодели. Имена в строках проверяет провайдер | Java-код добавляет узлы дерева запроса |
| Native SQL | Схему и синтаксис конкретного SQL проверяет СУБД | Разработчик выбирает SQL и привязывает значения |
| HQL | Hibernate разбирает текст с расширениями JPQL | Как в JPQL, можно менять текст |
| Spring Data JPA | Проверки зависят от реализации метода репозитория | Возможны запрос по имени метода, фиксированный `@Query` и композиция спецификаций |

Для первого поиска достаточно JPQL. Во втором случае Criteria позволяет добавить `join` только при наличии фильтра по заказам. Для третьей задачи передайте готовый SQL через `createNativeQuery`.

```java
em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
    .setParameter("email", email);

CriteriaBuilder cb = em.getCriteriaBuilder();
CriteriaQuery<User> cq = cb.createQuery(User.class);
Root<User> u = cq.from(User.class);
cq.select(u);
if (status != null) {
    cq.where(cb.equal(u.join("orders").get("status"), status)).distinct(true);
}

em.createNativeQuery("SELECT * FROM users WHERE email = ?", User.class)
    .setParameter(1, email);
```

Фиксированное `:country IS NULL OR u.country = :country` тоже позволяет пропустить фильтр при `null`. При этом предикат остаётся в тексте. Если сразу включить внутреннее соединение с заказами, пользователь без заказов исчезнет ещё до проверки предиката. Именно здесь важно уметь убрать само соединение.

## Q2. Что такое JPQL и чем он отличается от SQL?

**JPQL (Java Persistence Query Language)** – объектно-ориентированный язык запросов JPA. Ключевое отличие от SQL: JPQL оперирует entity и их полями, а не таблицами и колонками. Вы пишете запрос в терминах доменной модели, а Hibernate сам транслирует его в SQL под конкретную БД.

```text
User.firstName → users.first_name
User.orders → orders.user_id = users.id
SELECT u.id, u.first_name FROM users u JOIN orders o ON o.user_id = u.id WHERE o.status = 'CONFIRMED'
SELECT u.id, u.firstName FROM User u JOIN u.orders o WHERE o.status = :status
status = "CONFIRMED" (String). Колонку first_name переименовали в given_name.
Маппинг обновили, имя Java-атрибута сохранили. Какой текст изменится?
```

Обе выборки возвращают пары значений. В SQL замените `u.first_name` на `u.given_name`. В JPQL сохраните `u.firstName`. Два подходящих заказа одного пользователя дадут две пары без `DISTINCT`.

**Чем отличается от SQL**:
- `FROM User` – это entity, а не таблица `users`.
- `u.orders` – навигация по связи `@OneToMany`; JOIN-условие выводится из маппинга, его не пишут руками.
- `:status` – named parameter вместо безымянного `?`.
- Нет `SELECT *` – указывают либо entity целиком, либо конкретные поля.
- Нет БД-специфичного синтаксиса: `LIMIT`/`OFFSET` задают через `setFirstResult`/`setMaxResults`, и Hibernate сам подставит диалект нужной СУБД.

За счёт этого один и тот же JPQL переносим между БД, а ссылки на поля проверяются маппингом, а не «вслепую» по строке.

## Q3. Как использовать параметры в JPQL?

```java
String namedJpql = "SELECT u FROM User u WHERE u.email = :email";
String positionalJpql = "SELECT u FROM User u WHERE u.email = ?1";
String email = "alice@example.com";
```

В одном JPQL-запросе используйте либо именованные параметры, либо позиционные с нумерацией от единицы. Передавайте значения отдельно от текста. Имена атрибутов для сортировки выбирайте из допустимого набора.

```java
// Named parameters (рекомендуется – читаемее)
TypedQuery<User> query = em.createQuery(
    "SELECT u FROM User u WHERE u.email = :email AND u.age > :minAge",
    User.class);
query.setParameter("email", "alice@example.com");
query.setParameter("minAge", 18);

TypedQuery<User> byPosition = em.createQuery(
    "SELECT u FROM User u WHERE u.email = ?1 AND u.age > ?2", User.class);
byPosition.setParameter(1, "alice@example.com");
byPosition.setParameter(2, 18);
```

## Q4. Как делать JOIN в JPQL?

JOIN в JPQL чаще всего пишут не по колонкам, а по навигации через связь entity (`u.orders`), и условие соединения Hibernate берёт из маппинга. Доступны обычные `INNER`/`LEFT JOIN`, `JOIN FETCH` для загрузки коллекций и implicit join через точечную навигацию.

```text
User.orders содержит заказы. Контекст пуст, коллекция LAZY.
У Анны нет заказов, у Бориса один на 50, у Веры один на 150.
SELECT u FROM User u LEFT JOIN u.orders o ON o.total > 100
SELECT u FROM User u LEFT JOIN u.orders o WHERE o.total > 100
SELECT u FROM User u JOIN FETCH u.orders
```

При условии в `ON` все трое остаются в результате. Для Анны и Бориса нет подходящего заказа, поэтому правая часть строки содержит `NULL`. Вторая выборка оставит только Веру. Даже добавка `OR o.id IS NULL` в `WHERE` вернёт лишь Анну и Веру. У Бориса есть совпадение до фильтрации, поэтому строка с пустой правой частью для него не создаётся.

Обычный `JOIN` позволяет фильтровать, выбирать и сортировать данные. Он сам по себе не требует инициализации коллекции. Учитывайте маппинг, граф загрузки и уже загруженное состояние. Внутренний `JOIN FETCH` в третьем запросе выберет Бориса и Веру и загрузит их заказы. Чтобы сохранить Анну, нужен `LEFT JOIN FETCH`.

```sql
SELECT u FROM User u JOIN u.orders o WHERE o.total > 100
SELECT u FROM User u WHERE u.profile.country = 'USA'
SELECT u, o FROM User u JOIN PurchaseOrder o ON o.userId = u.id AND o.status = 'CONFIRMED'
```

Навигация через `u.profile.country` подразумевает внутреннее соединение с `profile`. В последнем примере `PurchaseOrder` имеет отображённые `Long userId` и `String status`, а `User.id` имеет тип `Long`. Это соединение с отдельным корнем доступно в [HQL с Hibernate 5.1](https://in.relation.to/2016/02/10/hibernate-orm-510-final-release/) и в [JPQL 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2#from-clause). Условие `ON` на отображённой ассоциации поддерживается уже в JPA 2.1.

## Q5. Что такое Criteria API и когда его использовать?

**Criteria API** – программный, type-safe способ строить запросы из Java-объектов (`CriteriaBuilder`, `CriteriaQuery`, `Root`, `Predicate`) вместо текстовой строки. Главная ценность – динамика: предикаты можно собирать по условию, добавляя их в зависимости от заполненных фильтров, а ошибки в именах полей ловятся компилятором (при использовании Metamodel из Q6).

```java
// email и minAge могут быть null. User_.age имеет тип SingularAttribute<User, Integer>.
CriteriaBuilder cb = em.getCriteriaBuilder();
CriteriaQuery<User> cq = cb.createQuery(User.class);
Root<User> user = cq.from(User.class);
List<Predicate> filters = new ArrayList<>();
if (email != null) filters.add(cb.equal(user.get(User_.email), email));
if (minAge != null) filters.add(cb.greaterThan(user.get(User_.age), minAge));
cq.select(user).where(filters.toArray(new Predicate[0]));
List<User> results = em.createQuery(cq).getResultList();
```

**Когда использовать**:
- **Динамические запросы** – фильтры по optional-параметрам в REST API, где набор условий заранее неизвестен.
- **Нужна type-safety** – после чистой регенерации метамодели компилятор обнаружит обращение к удалённому атрибуту. Для `get("email")` такой проверки нет.
- **Переиспользование** – отдельные предикаты можно вынести и собирать из них разные запросы.

**Когда НЕ использовать**:
- **Статичные запросы** – JPQL короче и читаемее.
- **Сложные запросы** – Criteria быстро становится громоздким и плохо читается; здесь обычно выигрывает JPQL или native SQL.

В Spring Data JPA композицию таких фильтров удобно вынести в спецификации (Q8).

## Q6. Что такое JPA Metamodel и как Hibernate Processor реализует `@Find`?

```java
// Hibernate ORM и Processor 7.1, чистая сборка с генерацией метамодели.
@Entity
class Book {
    protected Book() {}
    @Id String isbn;
    String title;
}

interface BookQueries {
    @Find Book byIsbn(String isbn);
}
class Paths {
    void selectPaths(Root<Book> book) {
        Path<String> typed = book.get(Book_.title);
        Path<String> named = book.get("title");
    }
}
// Независимые изменения: title → caption только в Book,
// byIsbn → lookup с прежним параметром String isbn.
```

Статическая метамодель описывает атрибуты сущностей в Java. После переименования `title` и чистой регенерации у `Book_` исчезнет `title`. Первая строка с путём перестанет компилироваться. Обращение по строке пройдёт компиляцию, но при построении пути провайдер не найдёт атрибут. Тип переменной `Path<String>` сам по себе не проверяет имя.

У `@Find` проверьте отдельно параметр и возвращаемый тип. В примере `String isbn` соответствует идентификатору `Book`. Переименование метода меняет имя сгенерированного вызова, поиск остаётся поиском по ID. Обычное поле `title` не становится идентификатором из-за названия метода.

```java
// Оригинальный entity
@Entity
public class User {
    @Id Long id;
    String email;
    Integer age;
    @OneToMany List<Order> orders;
}

// Сгенерированный metamodel (User_.java)
@StaticMetamodel(User.class)
public abstract class User_ {
    public static volatile SingularAttribute<User, Long> id;
    public static volatile SingularAttribute<User, String> email;
    public static volatile SingularAttribute<User, Integer> age;
    public static volatile ListAttribute<User, Order> orders;
}

// Использование в Criteria
CriteriaQuery<User> cq = cb.createQuery(User.class);
Root<User> user = cq.from(User.class);

cq.select(user)
  .where(
      cb.equal(user.get(User_.email), "alice@example.com"),   // type-safe!
      cb.greaterThan(user.get(User_.age), 18)
  );
```

**Генерация metamodel:** для Hibernate 7.1 подключите `org.hibernate.orm:hibernate-processor` как *annotation processor* (например, через Gradle `annotationProcessor`), с версией, согласованной с `hibernate-core`. Прежний артефакт `hibernate-jpamodelgen` встречается в старых руководствах. Процессор при сборке создаёт `*_.java` классы. Главная выгода – рефакторинг становится безопасным: переименовали или удалили поле `User.email` → исчезает `User_.email` → код, где использовалось старое имя, перестаёт компилироваться. Со строковым `"email"` такая ошибка всплыла бы только в рантайме. [Hibernate 7: compile-time tooling](https://docs.hibernate.org/orm/7.1/introduction/html_single/).

**Hibernate-расширение `@Find`:** начиная с Hibernate **6.3** процессор умеет генерировать реализацию finder-метода по сигнатуре интерфейса или абстрактного класса. В Hibernate 7.1 для поиска по первичному ключу процессор может сгенерировать вызов `EntityManager.find()`. Если параметры точно соответствуют всем полям `@NaturalId`, он может сгенерировать вызов `Session.byNaturalId()`. Для остальных сочетаний постоянных полей используется Criteria. [Hibernate 7.1, finder methods](https://docs.hibernate.org/orm/7.1/introduction/html_single/). Для простого поиска по равенству в примере имена **и типы параметров** должны совпадать с постоянными полями entity; имя самого метода условие поиска не определяет.

```java
Book book = BookQueries_.byIsbn(entityManager, isbn); // сгенерированный метод
```

`@Find` остаётся Hibernate-специфичным и помечен `@Incubating` в 7.1. Его стоит рассматривать там, где проект уже использует Hibernate Processor; для переносимого JPA-кода остаются обычные JPQL/Criteria. [Hibernate `@Find` Javadoc](https://docs.hibernate.org/orm/7.1/javadocs/org/hibernate/annotations/processing/Find.html).

## Q7. Как делать subqueries?

Подзапросы в JPQL пишут внутри `WHERE` – как и в SQL. Поддерживаются `IN`, `EXISTS`, коррелированные подзапросы (ссылаются на внешнюю таблицу) и кванторы `ALL`/`ANY`/`SOME`. Важное ограничение: в стандартном JPQL подзапрос нельзя поставить во `FROM` – только в `WHERE`/`HAVING`. В Criteria API за подзапрос отвечает отдельный объект `Subquery`.

```java
// User.id: Long, PurchaseOrder.total: Integer. У User 7 два заказа на 1100 и 1200.
String byTotal = "SELECT u FROM User u WHERE u.id IN " +
    "(SELECT o.user.id FROM PurchaseOrder o WHERE o.total > 1000)";
String pending = "SELECT u FROM User u WHERE EXISTS " +
    "(SELECT o FROM PurchaseOrder o WHERE o.user = u AND o.status = 'PENDING')";
String byAge = "SELECT u FROM User u WHERE u.age > " +
    "(SELECT AVG(u2.age) FROM User u2 WHERE u2.country = u.country)";
String byPrice = "SELECT p FROM Product p WHERE p.price > ALL " +
    "(SELECT p2.price FROM Product p2 WHERE p2.category = 'LEGACY')";
```

```java
CriteriaBuilder cb = em.getCriteriaBuilder();
CriteriaQuery<User> cq = cb.createQuery(User.class);
Root<User> user = cq.from(User.class);

Subquery<Long> subquery = cq.subquery(Long.class);
Root<PurchaseOrder> order = subquery.from(PurchaseOrder.class);
subquery.select(order.get("user").get("id"))
        .where(cb.gt(order.<Integer>get("total"), 1000));

cq.select(user).where(user.get("id").in(subquery));
```

В первом запросе `IN` проверяет принадлежность. Два значения 7 в подзапросе дают одного пользователя 7. Сам подзапрос независим. В `EXISTS` ссылка `o.user = u` зависит от текущей внешней строки, это корреляция. Если категория LEGACY пуста, сравнение `> ALL` истинно, а `> ANY` ложно. `SOME` равнозначно `ANY`.

## Q8. Что такое Spring Data Specifications?

**Specifications** – обёртка Spring Data над Criteria API: каждый фильтр оформляется как `Specification<T>` (по сути лямбда `(root, query, cb) -> Predicate`), а потом фильтры комбинируются через `.and()`/`.or()`. Это решает главную боль голого Criteria – динамические запросы без лестницы if-else внутри `CriteriaBuilder`. Репозиторий должен наследовать `JpaSpecificationExecutor<T>`, после чего доступен `findAll(spec)`.

```java
// Spring Data JPA 3.5.2. email=null, minAge=18, country="DE".
public interface UserRepository extends JpaRepository<User, Long>,
                                          JpaSpecificationExecutor<User> {}

// Specifications как лямбды
public class UserSpecifications {

    public static Specification<User> hasEmail(String email) {
        return (root, query, cb) -> cb.equal(root.get("email"), email);
    }

    public static Specification<User> olderThan(int age) {
        return (root, query, cb) -> cb.greaterThan(root.get("age"), age);
    }

    public static Specification<User> inCountry(String country) {
        return (root, query, cb) -> cb.equal(root.get("country"), country);
    }
}

// Комбинирование
@Service
public class UserService {
    @Autowired private UserRepository repository;

    public List<User> search(UserFilter filter) {
        Specification<User> spec = Specification.unrestricted();

        if (filter.email() != null) {
            spec = spec.and(UserSpecifications.hasEmail(filter.email()));
        }
        if (filter.minAge() != null) {
            spec = spec.and(UserSpecifications.olderThan(filter.minAge()));
        }
        if (filter.country() != null) {
            spec = spec.and(UserSpecifications.inCountry(filter.country()));
        }

        return repository.findAll(spec);
    }
}
```

Здесь каждый необязательный параметр фильтра добавляет свой `Specification` только если он задан, а `Specification.unrestricted()` даёт нейтральную стартовую точку: при `.and()` и `.or()` она не добавляет предикат. Метод доступен начиная со Spring Data JPA **3.5.2**, в том числе в 4.x. В ветке 3.5 прежний вызов `Specification.where(null)` устарел; в 4.x полагаться на передачу `null` нельзя. Для более ранней версии можно начать с ненулевой спецификации `(root, query, cb) -> null`, которая не вносит предикат при композиции. [Spring Data JPA 3.5: Specification](https://docs.spring.io/spring-data/jpa/docs/3.5.x/api/org/springframework/data/jpa/domain/Specification.html).

При таких данных останутся условия `age > 18` и `country = 'DE'`. Пустая строка `""` пройдёт проверку на `null` и добавит сравнение. При трёх `null` запрос охватит всю таблицу. Для большой выборки передайте `Pageable` в `findAll(spec, pageable)`. При композиции `unrestricted().or(spec)` останется только `spec`. Выражение `TRUE OR predicate` пропустило бы каждую строку.

## Q9. Что такое @NamedQuery и когда его использовать?

**@NamedQuery** – это статически заданный JPQL-запрос с именем, объявленный аннотацией на entity. По имени его потом вызывают через `createNamedQuery`. Главный смысл – вынести запрос из кода в одно место и проверить его заранее.

```java
// Hibernate 7.4, hibernate.query.startup_check=true. User.email уникален.
@Entity
@NamedQueries({
    @NamedQuery(
        name = "User.findByEmail",
        query = "SELECT u FROM User u WHERE u.email = :email"
    ),
    @NamedQuery(
        name = "User.countActive",
        query = "SELECT COUNT(u) FROM User u WHERE u.active = true"
    )
})
public class User { @Id Long id; String email; boolean active; }

// Использование
User user = em.createNamedQuery("User.findByEmail", User.class)
    .setParameter("email", "alice@example.com")
    .getSingleResult();

Long count = em.createNamedQuery("User.countActive", Long.class)
    .getSingleResult();
```

При `hibernate.query.startup_check=true` (по умолчанию в Hibernate 7.4) провайдер проверяет именованные JPQL-запросы при создании фабрики. Если вместо `u.email` написать `u.emali`, ошибка пути проявится уже тогда. Имя запроса должно быть уникальным в persistence unit.

Регистрация удобна для повторного использования. Она не гарантирует единственного разбора во всех режимах или постоянного плана СУБД. Проверьте SQL и план на целевой базе с характерными значениями параметров. У Spring Data `@Query` текст расположен рядом с методом. Проверка запроса при создании репозитория может отложиться до первого обращения в режиме `LAZY`. [Настройка Hibernate](https://github.com/hibernate/hibernate-orm/blob/7.4/hibernate-core/src/main/java/org/hibernate/cfg/QuerySettings.java), [Bootstrap Mode](https://docs.spring.io/spring-data/jpa/reference/repositories/create-instances.html#jpa.bootstrap-mode).

## Q10. Как использовать native SQL запросы?

Native SQL – это запрос на чистом SQL конкретной БД, который выполняют через `createNativeQuery` (или `@Query(nativeQuery = true)` в Spring Data). Результат можно мапить обратно в entity (`resultClass`/`@EntityResult`) или в произвольные колонки через `@SqlResultSetMapping`. Берут его, когда возможностей JPQL не хватает – ценой потери переносимости между СУБД.

```java
// Hibernate 7.4. users(id, email, created_at), orders(user_id). Email уникален.
Query query = em.createNativeQuery(
    "SELECT * FROM users WHERE email = ?", User.class);
query.setParameter(1, "alice@example.com");
User user = (User) query.getSingleResult();
```

Зарегистрируйте описание смешанного результата на сущности в составе persistence unit. Имя в вызове должно совпасть с именем маппинга.

```java
// Hibernate поддерживает :email в native SQL.
@Entity
@NamedNativeQuery(
    name = "User.findByEmailNative",
    query = "SELECT * FROM users WHERE email = :email",
    resultClass = User.class
)
@Table(name = "users")
@SqlResultSetMapping(
    name = "UserWithOrderCount",
    entities = @EntityResult(entityClass = User.class),
    columns = @ColumnResult(name = "order_count", type = Long.class)
)
public class User {
    @Id Long id;
    String email;
    @Column(name = "created_at") LocalDateTime createdAt;
}
```

```java
List<?> rows = em.createNativeQuery(
    "SELECT u.*, (SELECT COUNT(*) FROM orders o WHERE o.user_id = u.id) AS order_count " +
    "FROM users u",
    "UserWithOrderCount"
).getResultList();
for (Object result : rows) {
    Object[] row = (Object[]) result;
    User owner = (User) row[0];
    Long orderCount = (Long) row[1];
}
```

Сначала идёт сущность, затем скаляр. Для пользователя без заказов счётчик равен нулю. Для запроса в интерфейсе репозитория можно выбрать только сущности.

```java
// Spring Data JPA с Hibernate, именованный параметр native SQL.
@Query(value = "SELECT * FROM users WHERE created_at > :since", nativeQuery = true)
List<User> findRecentUsers(@Param("since") LocalDateTime since);
```

**Когда использовать**:
- **БД-специфичные возможности** – `crosstab()` из расширения PostgreSQL `tablefunc`, рекурсивные CTE в SQL Server и прочее, чего нет в JPQL.
- **Сложные CTE** – стандартный JPQL их не поддерживает.
- **Критичные по производительности запросы** – когда нужен контроль над SQL. Накладные расходы маппинга зависят от выбранной формы результата.

Native `SELECT` с маппингом на entity может вернуть сущность, управляемую текущим persistence context. Изменения её состояния подлежат обычной проверке при синхронизации, если сущность остаётся managed и доступна для записи. Значения скалярной или DTO-проекции не становятся сущностями. Для именованного параметра в native SQL, как в примере, проверьте поддержку провайдером: переносимый вариант Jakarta Persistence – позиционный параметр. [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2), [PostgreSQL `tablefunc`](https://www.postgresql.org/docs/19/tablefunc.html).

## Q11. Что такое @EntityGraph и как он предотвращает проблему N+1?

**`@EntityGraph`** задаёт, какие атрибуты и связи должны быть загружены, не меняя текст запроса. Провайдер может выполнить join или дополнительные запросы. Граф помогает управлять загрузкой, а число SQL и устранение N+1 проверяются на фактическом плане и логах SQL. Граф можно задать заранее через `@NamedEntityGraph` или собрать ad-hoc списком `attributePaths`.

```java
// Spring Data JPA, FETCH. User.orders и Order.items отображены как Set,
// profile имеет тип Profile. Связи ещё не загружены.
@Entity
@NamedEntityGraph(
    name = "User.withOrdersAndProfile",
    attributeNodes = {
        @NamedAttributeNode("orders"),
        @NamedAttributeNode("profile")
    }
)
public class User {
    @Id Long id;
    @OneToMany Set<Order> orders;
    @OneToOne Profile profile;
    String country;
}

// Использование в Spring Data
@EntityGraph("User.withOrdersAndProfile")
@Query("SELECT u FROM User u WHERE u.id = :id")
Optional<User> findByIdWithDetails(@Param("id") Long id);

// Ad-hoc graph
@EntityGraph(attributePaths = {"orders.items", "profile"})
List<User> findByCountry(String country);

// В JPA напрямую
EntityGraph<User> graph = em.createEntityGraph(User.class);
graph.addAttributeNodes("profile");
Subgraph<Order> orderGraph = graph.addSubgraph("orders");
orderGraph.addAttributeNodes("items");

Map<String, Object> hints = Map.of("jakarta.persistence.fetchgraph", graph);
User user = em.find(User.class, 1L, hints);
```

**`@EntityGraph` и `JOIN FETCH`** помогают управлять загрузкой связей:
- `@EntityGraph` – декларативный: что грузить, указано аннотацией отдельно от текста запроса, поэтому один граф переиспользуется разными методами.
- `JOIN FETCH` – императивный: fetch встроен прямо в JPQL, виден в самом запросе и привязан к нему. [Entity Graphs в Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2).

В режиме FETCH перечисленные атрибуты запрашиваются как eager. Остальные считаются lazy, при этом провайдер вправе загрузить дополнительные данные. Если обе коллекции имеют семантику bag, одновременная загрузка через соединения может вызвать `MultipleBagFetchException`. Сначала загрузите пользователей с заказами, затем в том же контексте заказы с позициями по ID заказов. Замена коллекций на `Set` меняет правила хранения повторов.

## Q12. Какие типичные ошибки при работе с JPQL?

```java
// Hibernate ORM 7.4, PostgreSQL 17 (PostgreSQLDialect).
// User.orders: коллекция. Подсказка org.hibernate.limitInMemory отсутствует.
// Первые 12 пользователей по id имеют по три заказа. Контекст пуст.
// hibernate.query.fail_on_pagination_over_collection_fetch=false.
TypedQuery<User> query = em.createQuery(
    "SELECT u FROM User u JOIN FETCH u.orders ORDER BY u.id", User.class);
List<User> page = query.setFirstResult(0).setMaxResults(10).getResultList();
```

1. **Выборка сущности.** В JPQL укажите алиас сущности вместо SQL-звёздочки.

```java
// SELECT * FROM User не является JPQL.
em.createQuery("SELECT u FROM User u", User.class);
```

2. **`IN` с коллекцией.** В JPQL подходят и именованный, и позиционный параметры, когда параметр стоит целиком справа от `IN`. Пустой список обработайте отдельно: переносимое поведение для него стандарт не определяет.

```java
em.createQuery("SELECT u FROM User u WHERE u.email IN ?1", User.class)
    .setParameter(1, List.of("alice@x.com", "bob@x.com"));

em.createQuery("SELECT u FROM User u WHERE u.email IN :emails", User.class)
    .setParameter("emails", List.of("alice@x.com", "bob@x.com"));
```

3. **`UPDATE`/`DELETE` без `@Modifying`** – без этой аннотации Spring Data попытается выполнить запрос как `SELECT` и упадёт; вдобавок методу нужна транзакция:

```java
// Метод Spring Data JPA вызывается через прокси в транзакции записи.
@Transactional
@Modifying(flushAutomatically = true, clearAutomatically = true)
@Query("UPDATE User u SET u.active = false WHERE u.lastLogin < :threshold")
int deactivateOld(@Param("threshold") LocalDateTime threshold);
```

4. **Пагинация с `JOIN FETCH` коллекции.** В примере Hibernate ORM 7.4 с PostgreSQL применяет лимит в SQL к родительским сущностям до загрузки их коллекций. PostgreSQL поддерживает лимит и смещение в подзапросе. Лимит на строки итогового соединения мог бы обрезать коллекцию. На странице окажутся десять пользователей. Их три заказа на каждого дадут 30 строк соединения. При материализации Hibernate вернёт десять корней.

   В Hibernate 6.6 и версиях 7.x до 7.4 в таком запросе лимит применяется в JVM. В 7.4 пагинация в памяти используется, если диалект не поддерживает лимит в подзапросе или запрос задаёт `org.hibernate.limitInMemory=true`. В Hibernate 7.4.18.Final флаг `hibernate.query.fail_on_pagination_over_collection_fetch=true` вызывает исключение при автоматическом переходе к пагинации в памяти, например если без подсказки диалект не поддерживает смещение в подзапросе. По умолчанию флаг выключен. Явная подсказка `org.hibernate.limitInMemory=true` включает пагинацию в памяти при обоих значениях флага. На тех же данных запрос с подсказкой читает как минимум 36 строк соединения без SQL-лимита и возвращает те же десять пользователей с полными коллекциями. При таком ограничении диалекта можно выбрать страницу ID отдельным запросом и затем загрузить коллекции для выбранных ID.

   [Hibernate ORM 7.4, Limits and Fetch Joins](https://docs.hibernate.org/orm/7.4/whats-new/#limits-and-fetch-joins), [Hibernate 7.4 QuerySettings](https://docs.hibernate.org/orm/7.4/javadocs/org/hibernate/cfg/QuerySettings.html#FAIL_ON_PAGINATION_OVER_COLLECTION_FETCH), [Hibernate 6.6 QuerySettings](https://docs.hibernate.org/orm/6.6/javadocs/org/hibernate/cfg/QuerySettings.html#FAIL_ON_PAGINATION_OVER_COLLECTION_FETCH), [Hibernate 7.4.18, ветви пагинации](https://github.com/hibernate/hibernate-orm/blob/7.4.18/hibernate-core/src/main/java/org/hibernate/query/sqm/internal/AbstractSqmSelectionQuery.java#L88).

5. **Дубли при `JOIN FETCH` коллекции.** SQL-соединение даёт несколько строк для одного родителя. Начиная с версии 6 Hibernate после материализации сам убирает повторы корневых сущностей, вызванные fetch join. Для этого случая добавлять `DISTINCT` вручную не требуется. Для скалярных и DTO-проекций кратность следует проверять отдельно.

```java
em.createQuery("SELECT u FROM User u JOIN FETCH u.orders", User.class);
```

[Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2), [Hibernate 6.6 HQL](https://docs.hibernate.org/orm/6.6/querylanguage/html_single/).

## Q13. Что такое Projection в JPQL/Criteria?

```text
Jakarta Persistence 3.2, Java 21. User.id имеет тип Long, email имеет тип String.
Для списка нужны только id и email. DTO com.example.UserDto(Long id, String email).
В Criteria требуются имена колонок результата uid и mail для чтения по алиасу.
```

Проекция определяет состав результата. Если нужны только ID и почта, выборка этих полей уменьшает объём передаваемых данных. Экономию времени проверяйте измерением. Ниже приведены независимые фрагменты для Jakarta Persistence 3.2 и Spring Data JPA.

```java
// JPQL – tuple
List<Object[]> results = em.createQuery(
    "SELECT u.id, u.email FROM User u", Object[].class)
    .getResultList();

for (Object[] row : results) {
    Long id = (Long) row[0];
    String email = (String) row[1];
}

// JPQL – DTO через constructor
// В отдельном файле com/example/UserDto.java в пакете com.example
public record UserDto(Long id, String email) {}

List<UserDto> users = em.createQuery(
    "SELECT new com.example.UserDto(u.id, u.email) FROM User u",
    UserDto.class)
    .getResultList();

// Criteria – Tuple
CriteriaQuery<Tuple> cq = cb.createTupleQuery();
Root<User> u = cq.from(User.class);
cq.select(cb.tuple(u.get("id").alias("uid"), u.get("email").alias("mail")));

List<Tuple> tuples = em.createQuery(cq).getResultList();
for (Tuple t : tuples) {
    Long id = t.get("uid", Long.class);
    String email = t.get("mail", String.class);
}

// Spring Data JPA – Interface projection
public interface UserSummary {
    Long getId();
    String getEmail();
}

List<UserSummary> findByActive(boolean active);
```

**Сценарий применения**: read-only выборки, где из entity нужна пара полей – списки, дашборды, отчёты. Для DTO-конструктора в JPQL обязательно полное имя класса (`SELECT new com.example.UserDto(...)`), иначе Hibernate не найдёт конструктор. В Jakarta Persistence 3.2 прежний `cq.multiselect(...)` помечен устаревшим. В `Tuple` сохраняйте согласованные имена и типы. В закрытой проекции `UserSummary` оба геттера соответствуют свойствам модели.

## Q14. Как реализовать pagination в JPA?

```text
Нужны только активные пользователи. Сначала идут самые новые по createdAt,
при равном времени выше пользователь с большим id. Время задано, id уникален.
Нумерация страниц с нуля. Запрашивается страница 1 размера 2 и общее число активных.
id   createdAt   active   (один день)
 9   12:00       true
 8   11:00       true
 7   11:00       true
 6   10:00       false
 5   09:00       true
Сначала данные неизменны. Отдельный случай: после страницы 0 перед чтением
страницы 1 стал виден новый активный пользователь 10 со временем 13:00.
```

Смещение равно произведению номера страницы на её размер. Для страницы 1 пропускаем две записи. Порядок `9, 8, 7, 5` даёт страницу `7, 5` и всего четыре активные записи. Сортировка только по времени оставила бы порядок 8 и 7 неопределённым как раз на границе страниц.

```java
int number = 1, size = 2;
List<User> content = em.createQuery(
    "SELECT u FROM User u WHERE u.active = true ORDER BY u.createdAt DESC, u.id DESC",
    User.class).setFirstResult(number * size).setMaxResults(size).getResultList();
Long total = em.createQuery(
    "SELECT COUNT(u) FROM User u WHERE u.active = true", Long.class).getSingleResult();
```

В Spring Data передайте тот же фильтр и оба ключа сортировки.

```java
public interface UserRepository extends JpaRepository<User, Long> {
    Page<User> findByActive(boolean active, Pageable pageable);
}
```

```java
Page<User> page = userRepository.findByActive(true,
    PageRequest.of(1, 2, Sort.by(Sort.Direction.DESC, "createdAt", "id")));
long total = page.getTotalElements();
int totalPages = page.getTotalPages();
List<User> content = page.getContent();
```

`Page` предоставляет общее число элементов. Spring Data может пропустить `COUNT`, если итог выводится из размера результата и параметров страницы, например при неполной первой странице.

После вставки порядок станет `10, 9, 8, 7, 5`. По прежнему смещению попадут 8 и 7, хотя 8 уже был на первой странице. Для продолжения после 8 при неизменных ключах подойдёт условие `u.createdAt < :time OR (u.createdAt = :time AND u.id < :id)` в скобках вместе с фильтром активности. Курсор не фиксирует состав данных. Если странице и подсчёту нужен один снимок, обеспечьте его на уровне транзакции и изоляции СУБД.

Для пагинации с `JOIN FETCH` коллекции см. Q12, пункт 4. [Порядок строк PostgreSQL](https://www.postgresql.org/docs/17/queries-limit.html), [Spring Data PageableExecutionUtils](https://docs.spring.io/spring-data/commons/docs/current/api/org/springframework/data/support/PageableExecutionUtils.html).


## Q15. Какие best practices при работе с JPA queries?

```text
Spring Data JPA 3.5.2 и Hibernate. Email уникален. Требуются поиск по email,
выборка с меняющимися соединениями без сборки строк и отчёт с SQL PostgreSQL
DISTINCT ON. Отдельно выполняется массовое обновление через @Query:
UPDATE User u SET u.active = false WHERE u.lastLogin < :threshold
В транзакции уже загружен активный User 7 с lastLogin раньше порога.
До повторного find никто больше не меняет User 7.
```

Для поиска по уникальному email достаточно метода по соглашению об именах. Условные соединения удобнее собирать из спецификаций. Для заданного `DISTINCT ON` используйте native SQL. Вызов скалярной функции через `FUNCTION(...)` не изменит грамматику `SELECT`.

1. **Для простых случаев – derived-методы Spring Data JPA**; имя метода само превращается в запрос:

```java
List<User> findByEmailAndActive(String email, boolean active);
Optional<User> findByEmail(String email);
long countByCountry(String country);
```

2. **`@Query`** – для запросов посложнее, с named parameter `:parameter`:

```java
@Query("SELECT u FROM User u WHERE u.email = :email AND u.active = true")
Optional<User> findActiveByEmail(@Param("email") String email);
```

3. **Используйте Specifications** для динамических фильтров.

4. **JPA Metamodel** для type-safety в Criteria.

5. **Native SQL** только когда JPQL недостаточен (DB-specific features).

6. **`JOIN FETCH`** помогает устранить N+1. При пагинации с fetch join коллекции проверьте, где применяется лимит. См. Q12, пункт 4, и Q14.

7. **Projections** для отчётов – возвращайте только нужные поля.

8. **@EntityGraph** для декларативного fetch profile.

9. **Hibernate Statistics** для мониторинга количества SQL-запросов.

10. Для массового JPQL-обновления через `@Query` задайте `@Modifying` и транзакцию записи, как в Q12.

```java
// Метод сервиса вызывается через Spring-прокси. Репозиторий настроен как в Q12.
@Transactional
public boolean deactivateAndRead(LocalDateTime threshold) {
    User previous = em.find(User.class, 7L);
    repository.deactivateOld(threshold);
    return em.find(User.class, 7L).isActive();
}
```

Массовая операция обновляет таблицу напрямую. При отсутствии конкурирующих изменений старый объект сохраняет `true`. В Q12 предварительный flush отправляет накопленные изменения, затем после DML очистка отсоединяет все объекты контекста. Повторный `find` возвращает пользователя с `false`. Без очистки или `refresh` повторный поиск может вернуть прежний объект.

## Q16. (!) Какие возможности есть в HQL 6.6 и JPQL по Jakarta Persistence 3.2 (set-операции, оконные функции, CTE)?

HQL в Hibernate ORM **6.6** и стандартный JPQL в Jakarta Persistence **3.2** поддерживают `UNION`, `INTERSECT`, `EXCEPT` и вариант `ALL` для каждой операции. Для переносимости этих запросов нужен провайдер с поддержкой Jakarta Persistence 3.2. HQL 6.6 также поддерживает оконные функции и CTE. Грамматика JPQL 3.2 их не включает. [Jakarta Persistence 3.2, §4.2.1.1](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2#set-operators-in-select-statements).

```java
// HQL 6.6 и PostgreSQL 17. В одном отделе зарплаты 100, 100, 90.
// Сравните возможности с JPQL Jakarta Persistence 3.2.
List<Object[]> rows = session.createQuery(
    "select e.name, rank() over (partition by e.dept order by e.salary desc) " +
    "from Employee e", Object[].class).getResultList();
```

При сортировке зарплат по убыванию ранги составят 1, 1, 3. Окно определяет ранги, порядок выдачи строк задаётся отдельным внешним `ORDER BY`.


Рекурсивный CTE в HQL 6.6 начинается с `with`. Hibernate распознаёт рекурсию по ссылке CTE на самого себя и добавляет нужный синтаксис при генерации SQL. Пример предполагает, что `Employee.manager` ссылается на другого сотрудника, а иерархия не содержит циклов:

```sql
with team as (
    select e.id as id
    from Employee e
    where e.id = :managerId
    union all
    select e.id as id
    from team t
    join Employee e on e.manager.id = t.id
)
select t.id from team t
```

Hibernate может преобразовать некоторые нерекурсивные CTE в подзапрос, если диалект не поддерживает CTE. Для рекурсивного CTE нужна поддержка рекурсии самой СУБД. Доступность оконных функций также зависит от диалекта. [Hibernate 6.6 HQL](https://docs.hibernate.org/orm/6.6/querylanguage/html_single/).

## See also

- [Hibernate](hibernate-interview.md) – основы Hibernate, Session, entity states
- [Hibernate Relationships](hibernate-relationships-interview.md) – @OneToMany, @ManyToOne и JPQL JOIN FETCH
- [Hibernate Caching](hibernate-caching-interview.md) – query cache, кэширование результатов JPQL
- [Spring Data JPA](../frameworks/spring/spring-data-jpa-interview.md) – Specifications API, @Query, derived methods
- [SQL](sql-interview.md) – SQL основы, JOIN, GROUP BY
- [PostgreSQL](postgresql-interview.md) – типичная БД для JPA приложений
- [Database Performance](../performance/database-performance-interview.md) – оптимизация запросов
- [Database Transactions](database-transactions-interview.md) – транзакции и видимость данных
- [Spring @Transactional](../frameworks/spring/spring-transaction-interview.md) – @Modifying запросы требуют транзакции
- [Spring Data JDBC](../frameworks/spring/spring-data-jdbc-interview.md) – альтернатива без JPQL/Criteria
