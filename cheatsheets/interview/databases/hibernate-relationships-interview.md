---
title: "Вопросы на собеседовании: Связи в Hibernate"
description: "Hibernate/JPA relationships: @OneToOne, @OneToMany, @ManyToOne, @ManyToMany, mappedBy, FetchType LAZY/EAGER, CascadeType, N+1 проблема и её решения"
tags:
  - interview
  - databases
  - hibernate-relationships-interview
type: "interview"
difficulty: "advanced"
aliases:
  - "Вопросы на собеседовании"
  - "Hibernate Relationships"
  - "OneToMany ManyToOne interview"
  - "Hibernate associations вопросы"
prerequisites:
  - "[[hibernate-relationships]]"
next: []
updated: 2026-12-12
---
# Вопросы на собеседовании: Связи в Hibernate

`Hibernate/JPA relationships` — настройка связей между entity: `@OneToOne`, `@OneToMany`, `@ManyToOne`, `@ManyToMany`. Критически важная тема: неправильная настройка приводит к N+1, пустым коллекциям, невозможности сохранения. Почти всегда спрашивается на middle/senior Java интервью.

Дата последнего обновления: 2026-12-12

## Полезные ссылки

### Официальная документация

- [Hibernate ORM 7.4.18.Final. Маппинг и загрузка связей](https://docs.hibernate.org/orm/7.4/introduction/html_single/)
- [Hibernate Query Language. Fetch join](https://docs.hibernate.org/orm/7.4/querylanguage/html_single/#association-fetching)
- [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2)
- [Baeldung: Hibernate Relationships](https://www.baeldung.com/jpa-hibernate-associations) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [Q1. Какие типы связей поддерживает Hibernate?](#q1-какие-типы-связей-поддерживает-hibernate)
- [Q2. Чем отличается unidirectional от bidirectional связей?](#q2-чем-отличается-unidirectional-от-bidirectional-связей)
- [Q3. Что такое FetchType.LAZY vs EAGER?](#q3-что-такое-fetchtypelazy-vs-eager)
- [Q4. Что такое N+1 проблема и как её решить?](#q4-что-такое-n1-проблема-и-как-её-решить)
- [Q5. Что такое CascadeType и какие варианты?](#q5-что-такое-cascadetype-и-какие-варианты)
- [Q6. Что такое orphanRemoval?](#q6-что-такое-orphanremoval)
- [Q7. Как моделировать @ManyToMany связь?](#q7-как-моделировать-manytomany-связь)
- [Q8. Какие коллекции использовать для @OneToMany?](#q8-какие-коллекции-использовать-для-onetomany)
- [Q9. Как работает @OneToOne и какие есть варианты?](#q9-как-работает-onetoone-и-какие-есть-варианты)
- [Q10. Как работают JoinTable vs JoinColumn?](#q10-как-работают-jointable-vs-joincolumn)
- [Q11. Как использовать @EntityGraph для оптимизации?](#q11-как-использовать-entitygraph-для-оптимизации)
- [Q12. Как работает @ElementCollection?](#q12-как-работает-elementcollection)
- [Q13. Какие типичные ошибки при работе с связями?](#q13-какие-типичные-ошибки-при-работе-с-связями)
- [Q14. Как тестировать связи между entities?](#q14-как-тестировать-связи-между-entities)
- [Q15. Какие best practices при работе с отношениями?](#q15-какие-best-practices-при-работе-с-отношениями)
- [See also](#see-also)

## Q1. Какие типы связей поддерживает Hibernate?

Hibernate/JPA поддерживает четыре типа связей между entity — они отражают кардинальность отношения в реляционной модели:

- **`@OneToOne`** связывает объект максимум с одним объектом другого типа. Например, у пользователя может ещё не быть профиля.
- **`@ManyToOne`** — многие к одному. Это «рабочая лошадка» маппинга: именно на стороне `@ManyToOne` лежит FK-колонка (OrderItem → Order).
- **`@OneToMany`** — один ко многим. Обратная сторона `@ManyToOne`: у родителя коллекция детей (Order → OrderItems).
- **`@ManyToMany`** — многие ко многим. Реализуется через отдельную junction-таблицу (Student ↔ Course).

В примере OrderItem хранит FK заказа. Поле Order.items даёт обратную навигацию по тому же ключу. У однонаправленной коллекции возможна и другая схема, с промежуточной таблицей.

```java
// @OneToOne — один к одному (User ↔ UserProfile)
@Entity
public class User {
    @Id Long id;
    @OneToOne(mappedBy = "user")
    UserProfile profile;
}

// @OneToMany — один ко многим (Order → OrderItems)
@Entity
public class Order {
    @Id Long id;
    @OneToMany(mappedBy = "order", cascade = ALL, orphanRemoval = true)
    List<OrderItem> items = new ArrayList<>();
}

// @ManyToOne — многие к одному (OrderItem → Order)
@Entity
public class OrderItem {
    @Id Long id;
    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "order_id")
    Order order;
}

// @ManyToMany — многие ко многим (Student ↔ Course)
@Entity
public class Student {
    @Id Long id;
    @ManyToMany
    @JoinTable(name = "student_course",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id"))
    Set<Course> courses = new HashSet<>();
}
```

## Q2. Чем отличается unidirectional от bidirectional связей?

Разница в том, со скольких сторон в Java-коде доступна связь. На уровне БД схема может быть одинаковой — отличается только маппинг.

**Unidirectional** — только одна сторона знает о другой. Навигация возможна лишь в одном направлении:

```java
@Entity
class Order {
    @OneToMany
    @JoinColumn(name = "order_id")  // колонка в order_item
    List<OrderItem> items;
}

@Entity
class OrderItem {
    @Id Long id;
    // нет ссылки на Order
}
```

**Bidirectional** — обе стороны знают друг о друге:

```java
@Entity
class Order {
    @OneToMany(mappedBy = "order")   // mappedBy — owning side on other entity
    List<OrderItem> items;
}

@Entity
class OrderItem {
    @ManyToOne
    @JoinColumn(name = "order_id")   // owning side
    Order order;
}
```

В двунаправленном Order.items / OrderItem.order значение FK задаёт поле OrderItem.order. Атрибут `mappedBy = "order"` указывает имя этого Java-атрибута. В однонаправленном примере коллекцией управляет Order, хотя FK физически находится в таблице order_item. Для many-to-many владеющая сторона управляет строками таблицы связи.

**Подводный камень:** Hibernate сохраняет связь по owning side. Если выставить только inverse-сторону (`order.getItems().add(item)`), но не выставить `item.setOrder(order)`, FK останется `null`. Отсюда — необходимость helper-методов.

**Рекомендация:** helper-методы для синхронизации обеих сторон:

```java
public void addItem(OrderItem item) {
    items.add(item);
    item.setOrder(this);  // синхронизируем обе стороны
}
public void removeItem(OrderItem item) {
    items.remove(item);
    item.setOrder(null);
}
```

## Q3. Что такое FetchType.LAZY vs EAGER?

В Jakarta Persistence 3.2 EAGER требует загрузить связь к моменту возврата результата. Hibernate может выполнить JOIN или отдельный SELECT. Для LAZY стандарт допускает отложенную загрузку. По умолчанию связи to-one имеют EAGER, а to-many имеют LAZY.

```java
@Entity
class Order {
    @ManyToOne(fetch = FetchType.EAGER)
    Customer customer;

    @OneToMany(mappedBy = "order", fetch = FetchType.LAZY)
    List<OrderItem> items;
}

// Новый контекст, пустые кэши, запрос без fetch join и графа.
List<Order> orders = em.createQuery("from Order", Order.class).getResultList();
```

К возврату списка у каждого заказа доступен customer. Если заказы принадлежат разным покупателям и Hibernate догружает их отдельными запросами, N+1 возможен уже внутри getResultList(). Чтение items может вызвать SQL позже, пока заказ связан с открытой сессией. У отсоединённого заказа доступ к ещё не загруженной коллекции обычно приводит к LazyInitializationException.

Выбирайте план загрузки под операцию. Для экрана с позициями используйте fetch join или граф. Для выдачи нескольких полей подойдёт DTO-проекция. Проверяйте фактические SQL на данных с несколькими заказами и разными покупателями.

## Q4. Что такое N+1 проблема и как её решить?

**N+1** — это когда вместо одного запроса Hibernate выполняет 1 запрос за списком родителей плюс ещё по одному за связанными данными каждого из N родителей. Итого `1 + N` запросов вместо одного-двух. Главный источник деградации производительности на ORM.

**Откуда берётся:** связь `LAZY`, вы прошли по списку родителей и в цикле тронули у каждого ленивую коллекцию — каждое обращение порождает отдельный `SELECT`.

```java
// ПЛОХО: 1 SQL за заказами + N SQL за OrderItems
List<Order> orders = em.createQuery("FROM Order", Order.class).getResultList();
for (Order order : orders) {
    System.out.println(order.getItems().size());  // лишний SELECT * FROM order_items
}
// 101 SQL для 100 заказов
```

**Решения** (по убыванию частоты применения):

- **`JOIN FETCH`** — подтягивает связь одним запросом прямо в JPQL. Точечно, под конкретный кейс.
- **Граф сущностей** задаёт атрибуты, которые должны быть загружены к возврату результата. Число SQL зависит от провайдера и плана.
- **`@BatchSize`** позволяет инициализировать коллекции нескольких заказов одной выборкой. Параметр size ограничивает размер группы сверху.
- **`@Fetch(FetchMode.SUBSELECT)`** — все коллекции родителей грузятся одним подзапросом по выборке родителей.

```java
// 1. JOIN FETCH — загрузка items вместе с orders
List<Order> orders = em.createQuery(
    "FROM Order o LEFT JOIN FETCH o.items", Order.class
).getResultList();  // 1 SQL с JOIN

// 2. @EntityGraph — декларативно
@EntityGraph(attributePaths = {"items", "customer"})
@Query("FROM Order")
List<Order> findAllWithDetails();

// 3. @BatchSize — батч загрузка
@Entity
class Order {
    @OneToMany(mappedBy = "order")
    @BatchSize(size = 20)       // загружает items пачками по 20
    List<OrderItem> items;
}

// 4. @Fetch(FetchMode.SUBSELECT) — подзапрос
@OneToMany(mappedBy = "order")
@Fetch(FetchMode.SUBSELECT)
List<OrderItem> items;          // SELECT * FROM order_items WHERE order_id IN (выборка orders)
```

## Q5. Что такое CascadeType и какие варианты?

`CascadeType` определяет, какие операции с родителем автоматически распространяются на связанные дочерние entity. Без каскада нужно вручную вызывать `persist`/`merge`/`remove` на каждом ребёнке — каскад избавляет от этой рутины.

```java
@OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
List<OrderItem> items;
```

Каждый тип соответствует одной операции EntityManager:

| CascadeType | Действие |
|-------------|----------|
| `PERSIST` | `em.persist(order)` → `em.persist(item)` |
| `MERGE` | `em.merge(order)` → `em.merge(item)` |
| `REMOVE` | `em.remove(order)` → `em.remove(item)` |
| `REFRESH` | `em.refresh(order)` → `em.refresh(item)` |
| `DETACH` | `em.detach(order)` → `em.detach(item)` |
| `ALL` | Все выше |

```java
// Пример с PERSIST + REMOVE (типичная связь Order → OrderItems)
@OneToMany(mappedBy = "order", cascade = {PERSIST, REMOVE})
List<OrderItem> items;

// Создание — сохранятся и Order, и все items
Order order = new Order();
order.addItem(new OrderItem(...));
em.persist(order);

// Удаление — удалятся Order и все его items
em.remove(order);
```

**Подводный камень:** `CascadeType.ALL` НЕ включает `orphanRemoval` — это отдельный атрибут `@OneToMany`. `REMOVE` срабатывает только при удалении самого родителя, а `orphanRemoval` — ещё и при удалении ребёнка из коллекции (разницу см. в Q6).

**Рекомендация:** не вешайте `ALL` бездумно. Перечисляйте только реально нужные операции — иначе можно нечаянно каскадно удалить или смержить данные, которые трогать не следовало.

## Q6. Что такое orphanRemoval?

`orphanRemoval = true` означает: как только ребёнок убран из родительской коллекции, он становится «сиротой» и автоматически удаляется из БД. Так выражается отношение, в котором ребёнок не может существовать без родителя (composition, а не association).

Пусть заказ и позиция уже сохранены и управляются текущим контекстом. Helper из Q2 удаляет позицию из items и обнуляет item.order.

```java
order.removeItem(item);
em.flush();
```

С orphanRemoval Hibernate удалит строку позиции при синхронизации. Без orphanRemoval изменение владеющей стороны запишет NULL, если схема это разрешает. Для обязательного FK такая операция нарушит ограничение. Изменение только обратной коллекции не задаёт новое значение FK.

**Разница с `CascadeType.REMOVE`** — это два разных триггера:

- `REMOVE` срабатывает при `em.remove(order)` — удаляешь родителя, каскадно удаляются items.
- `orphanRemoval` срабатывает при удалении item **из коллекции** (родитель остаётся жив).

Они не взаимозаменяемы: `REMOVE` не отловит сироту, оставшуюся после `remove(item)` из коллекции, а `orphanRemoval` сам по себе сработает и при удалении родителя (раз все дети становятся сиротами).

**Сценарий применения:** включайте `orphanRemoval` для строго владеемых детей, у которых нет жизни вне родителя (OrderItem без Order бессмыслен). Не включайте для shared-сущностей, на которые ссылаются и другие entity, — иначе случайное удаление из одной коллекции снесёт запись из БД целиком.

## Q7. Как моделировать @ManyToMany связь?

`@ManyToMany` маппится на отдельную junction-таблицу с двумя FK. Для bidirectional одна сторона объявляет `@JoinTable` (owning side), вторая — `mappedBy`.

```java
// Простой @ManyToMany
@Entity
class Student {
    @Id Long id;

    @ManyToMany
    @JoinTable(
        name = "student_course",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    Set<Course> courses = new HashSet<>();
}

@Entity
class Course {
    @Id Long id;

    @ManyToMany(mappedBy = "courses")   // mappedBy для bidirectional
    Set<Student> students = new HashSet<>();
}
```

Таблица регистрации на курс может хранить дату и оценку. Коллекция Course в Student не предоставляет Java-объекта для чтения и изменения этих атрибутов связи.

**Решение** — повысить связь до самостоятельной entity: junction-таблица становится обычной таблицей `Enrollment`, а `@ManyToMany` распадается на два `@ManyToOne` (со стороны Enrollment) / `@OneToMany` (со стороны Student и Course). Композитный ключ собирается через `@EmbeddedId` + `@MapsId`:

```java
// Студент ←→ Enrollment ←→ Course (с дополнительными полями)
@Entity
class Enrollment {
    @EmbeddedId
    EnrollmentId id;

    @ManyToOne
    @MapsId("studentId")
    Student student;

    @ManyToOne
    @MapsId("courseId")
    Course course;

    LocalDate enrolledAt;
    Integer grade;  // дополнительное поле
}

@Embeddable
class EnrollmentId implements Serializable {
    Long studentId;
    Long courseId;
}
```

## Q8. Какие коллекции использовать для @OneToMany?

Сначала определите, допустимы ли повторы и сохраняет ли пользователь позиции элементов. Стоимость записи зависит также от владельца связи, ключей таблицы и конкретной операции.

| Коллекция | Особенности | Применение |
|-----------|-------------|------------|
| `List<T>` с `@OrderColumn` | Хранит индекс элемента | Ручная перестановка позиций |
| `Set<T>` | Уникальность, быстрее для contains | По умолчанию без дубликатов |
| Bag | Допускает повторы без сохранения позиции | Позиция не входит в контракт |
| `SortedSet`/`TreeSet` | Автосортировка | Нужна сортировка в Java |
| `Map<K, V>` | Ключ-значение | Индексированный доступ |

```java
// List с ORDER BY
@OneToMany(mappedBy = "order")
@OrderBy("price DESC")           // сортировка при загрузке
List<OrderItem> items;

// Set
@OneToMany(mappedBy = "post")
Set<Comment> comments;

// Map (ключ — одно из полей child entity)
@OneToMany(mappedBy = "user")
@MapKey(name = "type")
Map<String, Phone> phones;       // Phone.type → Phone
```

Две независимые коллекции при параллельном fetch join перемножают строки. Для заказа с тремя позициями и четырьмя отправлениями получится 12 строк. Замена bag на Set меняет семантику повторов, а объём результата SQL сохраняется. Загружайте коллекции разными запросами в одном persistence context, если нужны обе.

## Q9. Как работает @OneToOne и какие есть варианты?

У `@OneToOne` две принципиально разные реализации на уровне БД — выбор зависит от того, как связаны ключи:

- **Shared Primary Key**. Первичный ключ профиля одновременно служит FK на пользователя. У пользователя может быть максимум один такой профиль.
- **Отдельный FK**. У таблиц собственные PK. Для связи один к одному добавьте UNIQUE на FK и, если ссылка обязательна, NOT NULL. Сам FK обеспечивает существование указанной целевой строки.

```java
// Shared Primary Key (одна и та же PK)
@Entity
class User {
    @Id Long id;
    @OneToOne(mappedBy = "user", cascade = ALL)
    UserProfile profile;
}

@Entity
class UserProfile {
    @Id Long id;                    // ← тот же ID что и User

    @OneToOne
    @MapsId                         // маппит user.id на profile.id
    @JoinColumn(name = "id")
    User user;
}
```

```java
// Foreign Key (разные PK, FK в одной стороне)
@Entity
class User {
    @Id Long id;
    @OneToOne(cascade = ALL)
    @JoinColumn(name = "profile_id", unique = true)
    UserProfile profile;
}

@Entity
class UserProfile {
    @Id Long id;
    // unidirectional — не знает о User
}
```

На обратной стороне необязательной связи у пользователя нет FK, по которому можно отличить отсутствие профиля от ещё не загруженного профиля. Возможен дополнительный SELECT. Если таблица профиля использует общий PK, профиль можно искать по ID пользователя только там, где он нужен. Для ленивой загрузки обратного поля проверьте bytecode enhancement и фактические SQL. Указывайте optional=false только при реальной обязательности связи.

## Q10. Как работают JoinTable vs JoinColumn?

Оба определяют, где физически хранится связь, но по-разному:

- **`@JoinColumn`** описывает колонку соединения. Для Order.customer FK расположен в orders. Для однонаправленной Order.items из Q2 он расположен в order_item.
- **`@JoinTable`** — связь выносится в отдельную таблицу-связку с двумя FK. Обязательно для `@ManyToMany` (FK некуда положить в самих таблицах), иногда применяется и в `@OneToMany`, когда не хотят FK в дочерней таблице.

```java
// @JoinColumn — FK в таблице этой entity
@Entity
class Order {
    @Id Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")   // колонка customer_id в таблице orders
    Customer customer;
}
// SQL: CREATE TABLE orders (id, customer_id, ...);

// @JoinTable — отдельная таблица связей
@Entity
class Student {
    @ManyToMany
    @JoinTable(
        name = "student_course",        // отдельная таблица
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    Set<Course> courses;
}
// SQL: CREATE TABLE student_course (student_id, course_id);
```

Если схема задана, сначала найдите FK или таблицу связи. Затем определите, какой атрибут сущности управляет записью.

## Q11. Как использовать @EntityGraph для оптимизации?

Jakarta Persistence предоставляет именованные и программные графы. Аннотация Spring Data JPA `@EntityGraph` применяет граф к методу репозитория и поддерживает список attributePaths.

Граф можно задать тремя способами: именованный (`@NamedEntityGraph` на entity), ad-hoc (`attributePaths` прямо над методом репозитория) и программный (`em.createEntityGraph`).

```java
// Именованный EntityGraph
@Entity
@NamedEntityGraph(
    name = "Order.withItems",
    attributeNodes = {
        @NamedAttributeNode("items"),
        @NamedAttributeNode("customer")
    }
)
class Order { ... }

// Использование
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @EntityGraph("Order.withItems")
    Optional<Order> findById(Long id);

    @EntityGraph(attributePaths = {"items", "customer"})  // ad-hoc
    List<Order> findByStatus(OrderStatus status);
}
```

```java
// Программно
EntityGraph<Order> graph = em.createEntityGraph(Order.class);
graph.addAttributeNodes("items", "customer");

Map<String, Object> hints = Map.of("jakarta.persistence.fetchgraph", graph);
Order order = em.find(Order.class, 1L, hints);
```

Fetch graph требует загрузить перечисленные атрибуты и трактует остальные как ленивые. Load graph сохраняет для остальных их правила маппинга. Провайдер вправе загрузить дополнительные данные. Ни один граф не устанавливает число SELECT. В HQL используйте LEFT JOIN FETCH, чтобы сохранить заказы без позиций. Для фильтрации заказов по подходящей позиции и загрузки всей коллекции применяйте отдельный предикат EXISTS: ограничение самой загружаемой коллекции может оставить её неполной.

## Q12. Как работает @ElementCollection?

`@ElementCollection` маппит коллекцию **значений** (примитивы вроде `String`/`Integer` или `@Embeddable`), у которых нет собственной identity и своего PK. Hibernate хранит их в отдельной таблице (`@CollectionTable`), привязанной FK к владельцу, и управляет ими целиком как частью владельца.

Ключевое отличие от `@OneToMany`: элементы не являются entity. У них нет id, на них нельзя сослаться извне, а при изменении коллекции Hibernate часто просто удаляет и пересоздаёт все строки.

```java
@Entity
class User {
    @Id Long id;

    // Простые значения — отдельная таблица
    @ElementCollection
    @CollectionTable(name = "user_emails",
                      joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "email")
    Set<String> emails = new HashSet<>();

    // Embeddable
    @ElementCollection
    @CollectionTable(name = "user_addresses",
                      joinColumns = @JoinColumn(name = "user_id"))
    List<Address> addresses = new ArrayList<>();
}

@Embeddable
class Address {
    String street;
    String city;
    String country;
}
```

**Сценарий применения:** коллекции значений, целиком принадлежащие владельцу (теги, e-mail'ы, адреса). Как только элементу нужна identity — на него ссылаются другие сущности, у него свой жизненный цикл или его надо запрашивать напрямую — это уже `@OneToMany` с полноценной entity.

## Q13. Какие типичные ошибки при работе с связями?

Пять самых частых граблей, на которых сыпется большинство ORM-проектов:

1. **Лишняя загрузка.** При стандартном плане EAGER для to-one может потребовать отдельные SELECT для покупателей. Определите, когда конкретному запросу нужны данные покупателя.

```java
// ПЛОХО
@ManyToOne  // default EAGER!
Customer customer;

// ХОРОШО
@ManyToOne(fetch = FetchType.LAZY)
Customer customer;
```

2. **Забытая синхронизация bidirectional.** Выставили только одну сторону — вторая в памяти рассинхронизирована с БД, а коллекция в текущей сессии содержит неверные данные. Спасают helper-методы (см. Q2):

```java
// ПЛОХО — только одна сторона знает
order.setCustomer(customer);  // но customer.orders не содержит order

// ХОРОШО — helper метод
order.assignToCustomer(customer);  // устанавливает обе стороны
```

3. **MultipleBagFetchException** возникает при одновременной загрузке двух bag. Если нужны обе коллекции, выполните два запроса в одном контексте. В примере ids содержит ID требуемых заказов.

```java
var orders = em.createQuery(
    "from Order o left join fetch o.items where o.id in :ids", Order.class)
    .setParameter("ids", ids).getResultList();
em.createQuery(
    "from Order o left join fetch o.shipments where o.id in :ids", Order.class)
    .setParameter("ids", ids).getResultList();
```

Контекст сопоставит обе выборки тем же экземплярам Order. Каждый запрос загружает одну коллекцию.

4. **@ManyToMany там, где связи нужны атрибуты.** Удаление через `remove` чистит junction-строку, и любые данные связи теряются. Если у связи есть поля (`enrolledAt`, `grade`) — нужна промежуточная entity (см. Q7):

```java
// Потеря полей (enrolledAt, grade)
student.getCourses().remove(course);  // удаляет из junction
```

5. **Некорректный equals/hashCode для entity в Set.** `@GeneratedValue`-id равен `null` до сохранения и появляется после — если хэш зависит от него, объект «теряется» в `HashSet` после `save`. Считайте равенство по стабильному ключу (natural ID/UUID), а `hashCode` делайте константным или по natural ID:

```java
// ПЛОХО — ломает контракт hashCode (меняется после save)
@EqualsAndHashCode  // Lombok по всем полям
class User { @Id @GeneratedValue Long id; ... }

// Класс без наследования сущностей. Сгенерированный ID, стабильный hashCode.
class User {
    @Id @GeneratedValue Long id;

    @Override
    public boolean equals(Object o) {
        return this == o || (o instanceof User u && getId() != null
            && getId().equals(u.getId()));
    }
    @Override
    public int hashCode() { return 31; }  // сохраняется после назначения ID
}
```

## Q14. Как тестировать связи между entities?

Используйте @DataJpaTest для JPA-среза. Для проверки конкретного диалекта настройте тестовую БД явно. flush() синхронизирует изменения, clear() отсоединяет объекты. Для проверки фактического SQL также учитывайте второй уровень кэша. Проверка размера коллекции показывает её содержимое. Для проверки ленивости проверьте Hibernate.isInitialized до первого обращения к элементам.

Три показательных сценария:

- **save + lazy-чтение** — после `flush/clear` коллекция действительно подгружается из БД.
- **orphanRemoval** — `clear()` коллекции должен удалить детей из таблицы.
- **детект N+1** — через Hibernate `Statistics` проверяем число подготовленных запросов.

```java
@DataJpaTest(properties = "spring.jpa.properties.hibernate.generate_statistics=true")
class OrderRepositoryTest {
    @Autowired OrderRepository repository;
    @Autowired TestEntityManager em;

    @Test
    void shouldSaveOrderWithItems() {
        Order order = new Order(...);
        order.addItem(new OrderItem(...));
        order.addItem(new OrderItem(...));

        Order saved = repository.save(order);
        em.flush();
        em.clear();   // сбросить L1 cache

        Order loaded = repository.findById(saved.getId()).orElseThrow();
        assertThat(Hibernate.isInitialized(loaded.getItems())).isFalse();
        assertThat(loaded.getItems()).hasSize(2);  // items загружены lazy
    }

    @Test
    void shouldRemoveOrphanItems() {
        Order order = new Order(...);
        order.addItem(new OrderItem(...));
        repository.save(order);
        em.flush();

        order.getItems().clear();  // orphanRemoval удалит items
        repository.save(order);
        em.flush();

        assertThat(em.getEntityManager()
            .createQuery("FROM OrderItem", OrderItem.class)
            .getResultList()).isEmpty();
    }

    @Test
    void shouldReadOrdersAndItemsInOneStatement() {
        // Arrange — 5 orders по 3 items
        for (int i = 0; i < 5; i++) {
            Order o = new Order(...);
            for (int j = 0; j < 3; j++) o.addItem(new OrderItem(...));
            em.persist(o);
        }
        em.flush();
        em.clear();

        // Act — с Hibernate Statistics
        Statistics stats = em.getEntityManager().getEntityManagerFactory()
            .unwrap(SessionFactory.class).getStatistics();
        stats.clear();

        List<Order> orders = em.getEntityManager().createQuery(
            "from Order o left join fetch o.items", Order.class).getResultList();
        orders.forEach(o -> o.getItems().size());

        // Изолированная SessionFactory, других EAGER-связей и параллельных запросов нет.
        assertThat(orders).hasSize(5);
        assertThat(stats.getPrepareStatementCount()).isEqualTo(1);
    }
}
```

## Q15. Какие best practices при работе с отношениями?

Сводный чек-лист — большинство пунктов раскрыты в предыдущих вопросах, здесь они собраны в одно место:

**Fetch и производительность:**

1. Выбирайте LAZY для ассоциаций с разными сценариями чтения, а требуемые данные указывайте в запросе (Q3).
2. **`@EntityGraph` / `JOIN FETCH`** там, где связь действительно нужна, — чтобы убрать N+1 (Q4, Q11).
3. **Hibernate Statistics в проде** — мониторинг числа запросов и раннее обнаружение N+1.

**Маппинг и направление связи:**

4. **Bidirectional → helper-методы** для синхронизации обеих сторон в памяти (Q2).
5. В двунаправленной связи mappedBy указывает Java-атрибут владельца (Q2).
6. Выбирайте Set для уникальности и индексированный List для хранимой позиции. Проверяйте объём SQL при загрузке нескольких коллекций (Q8).
7. **Избегайте `@ManyToMany` с атрибутами связи** — заводите промежуточную entity (Q7).

**Жизненный цикл и идентичность:**

8. **`orphanRemoval = true`** для строго владеемых детей, у которых нет жизни без родителя (Q6).
9. **Не вешайте `CascadeType.ALL` по умолчанию** — перечисляйте только нужные операции (Q5).
10. **`equals`/`hashCode` по стабильному ID, не по всем полям** — иначе entity «теряется» в `Set` после save (Q13).

## See also

- [Hibernate](hibernate-interview.md) — основы Hibernate, Session, entity states
- [Hibernate Caching](hibernate-caching-interview.md) — L1/L2 cache, как relationships взаимодействуют с кэшем
- [Spring Data JPA](../frameworks/spring/spring-data-jpa-interview.md) — JPA repositories, JPQL, @EntityGraph
- [Spring Data JDBC](../frameworks/spring/spring-data-jdbc-interview.md) — альтернатива без ORM магии
- [Database Performance](../performance/database-performance-interview.md) — производительность БД
- [SQL](sql-interview.md) — SQL основы, JOIN типы
- [PostgreSQL](postgresql-interview.md) — типичная БД для Hibernate
- [Database Transactions](database-transactions-interview.md) — транзакции и видимость изменений
- [Spring @Transactional](../frameworks/spring/spring-transaction-interview.md) — управление транзакциями в Spring
- [Domain-Driven Design](../architecture/ddd-interview.md) — aggregate boundaries и relationships
- [Hibernate JPQL & Criteria API](hibernate-jpql-criteria-interview.md) — синтаксис, subqueries, Criteria Query, JPA Metamodel, Spring Data…
