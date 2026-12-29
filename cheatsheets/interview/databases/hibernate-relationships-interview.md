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
updated: 2026-12-26
---
# Вопросы на собеседовании: Связи в Hibernate

В Hibernate у связи есть три разных свойства. Кардинальность определяет допустимые пары строк, владеющая сторона управляет записью связи, а план загрузки задаёт доступность связанных данных при чтении. Примеры независимы. В них используются Jakarta Persistence 3.2 и Hibernate ORM 7.4, если явно не указано другое.

Дата последнего обновления: 2026-12-26

## Полезные ссылки

### Официальная документация

- [Hibernate ORM 7.4.18.Final. Маппинг и загрузка связей](https://docs.hibernate.org/orm/7.4/introduction/html_single/)
- [Hibernate Query Language. Fetch join](https://docs.hibernate.org/orm/7.4/querylanguage/html_single/#association-fetching)
- [Jakarta Persistence 3.2](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2)
- [Baeldung: Hibernate Relationships](https://www.baeldung.com/jpa-hibernate-associations). Практическое введение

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

```text
Заказ 7 содержит две позиции с ID 41 и 42. Как они представлены в БД?
Order (orders)                 @Id Long id
                               @OneToMany(mappedBy="order") List<OrderItem> items
OrderItem (order_item)         @Id Long id
                               @ManyToOne @JoinColumn(name="order_id") Order order
```

Четыре типа связей отражают кардинальность отношения в реляционной модели.

- **`@OneToOne`** связывает объект максимум с одним объектом другого типа. Например, у пользователя может ещё не быть профиля.
- **`@ManyToOne`** позволяет нескольким позициям ссылаться на один заказ. В этой схеме обе строки `order_item` содержат `order_id = 7`.
- **`@OneToMany`** открывает путь от заказа к его позициям. Обратная коллекция использует тот же внешний ключ.
- **`@ManyToMany`** связывает студентов и курсы через таблицу пар ключей.

В примере OrderItem хранит FK заказа. Поле Order.items даёт обратную навигацию по тому же ключу. У однонаправленной коллекции возможна и другая схема, с промежуточной таблицей.

```java
// @OneToOne. Один к одному (User ↔ UserProfile)
@Entity
public class User {
    @Id Long id;
    @OneToOne(mappedBy = "user")
    UserProfile profile;
}

// @OneToMany. Один ко многим (Order → OrderItems)
@Entity
public class Order {
    @Id Long id;
    @OneToMany(mappedBy = "order", cascade = ALL, orphanRemoval = true)
    List<OrderItem> items = new ArrayList<>();
}

// @ManyToOne. Многие к одному (OrderItem → Order)
@Entity
public class OrderItem {
    @Id Long id;
    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "order_id")
    Order order;
}

// @ManyToMany. Многие ко многим (Student ↔ Course)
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

```java
// Оба объекта сохранены и управляются. Коллекция уже загружена и пуста.
// item.order == null, FK допускает NULL. Как привязать позицию так,
// чтобы обе стороны сразу согласовались в Java, а связь сохранилась при flush?
@Entity class Order {
    @Id Long id;
    @OneToMany(mappedBy = "order") List<OrderItem> items = new ArrayList<>();
}
@Entity class OrderItem {
    @Id Long id;
    @ManyToOne @JoinColumn(name = "order_id") Order order;
}
```

Разница в том, со скольких сторон в Java-коде доступна связь. На уровне БД схема может быть одинаковой при разных маппингах.

В однонаправленной модели (unidirectional) только одна сторона знает о другой.

```java
@Entity
class Order {
    @Id Long id;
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

В двунаправленном примере из условия можно пройти от заказа к позиции и обратно.

В двунаправленном Order.items / OrderItem.order значение FK задаёт поле OrderItem.order. Атрибут `mappedBy = "order"` указывает имя этого Java-атрибута. В однонаправленном примере коллекцией управляет Order, хотя FK физически находится в таблице order_item. Для many-to-many владеющая сторона управляет строками таблицы связи.

Если добавить позицию только в `items`, Hibernate не получит значения для FK. Если задать только `item.order`, уже загруженная коллекция останется пустой. `flush()` синхронизирует изменения с БД и не перестраивает ссылки в Java.

Оба изменения удобно выполнять в одном методе заказа.

```java
public void addItem(OrderItem item) {
    items.add(item);
    item.order = this;
}
public void removeItem(OrderItem item) {
    if (items.remove(item)) item.order = null;
}
```

Этот helper рассчитан на свободную позицию при добавлении и на тот же экземпляр позиции при удалении. Для переноса между заказами учитывайте прежнюю коллекцию. При `orphanRemoval=true` переносимый код не должен повторно присоединять уже осиротевший объект (Q6).
## Q3. Что такое FetchType.LAZY vs EAGER?

В Jakarta Persistence 3.2 EAGER требует загрузить связь к моменту возврата результата. Hibernate может выполнить JOIN или отдельный SELECT. Для LAZY стандарт допускает отложенную загрузку. По умолчанию связи to-one имеют EAGER, а to-many имеют LAZY.

```java
@Entity
class Order {
    @Id Long id;
    @ManyToOne(fetch = FetchType.EAGER)
    Customer customer;

    @OneToMany(mappedBy = "order", fetch = FetchType.LAZY)
    List<OrderItem> items;
}

// Новый контекст, пустые кэши, запрос без fetch join и графа.
// У заказов разные покупатели. Что доступно к возврату getResultList() и сколько SQL гарантировано?
List<Order> orders = em.createQuery("from Order", Order.class).getResultList();
```

К возврату списка у каждого заказа доступен customer. Если заказы принадлежат разным покупателям и Hibernate догружает их отдельными запросами, N+1 возможен уже внутри getResultList(). Чтение items может вызвать SQL позже, пока заказ связан с открытой сессией. У отсоединённого заказа доступ к ещё не загруженной коллекции обычно приводит к LazyInitializationException.

Выбирайте план загрузки под операцию. Для экрана с позициями используйте fetch join или граф. Для выдачи нескольких полей подойдёт DTO-проекция. Проверяйте фактические SQL на данных с несколькими заказами и разными покупателями.

## Q4. Что такое N+1 проблема и как её решить?

```java
// Hibernate ORM 7.4. Из 100 заказов часть без позиций. items ленивые.
// Новый контекст, без кэшей, batch и subselect. Других связей для загрузки нет.
// Как получить все заказы со всеми позициями за один SELECT без пагинации?
List<Order> orders = em.createQuery("from Order", Order.class).getResultList();
for (Order order : orders) {
    System.out.println(order.getItems().size());
}
```

При отдельной инициализации каждой коллекции первый SELECT возвращает 100 заказов, затем ещё 100 SELECT загружают позиции, включая проверку пустых коллекций. Итого 101. В этом примере `left join fetch` сохраняет и пустые заказы. Внутреннее соединение их исключит, а обычный `left join` без `fetch` не требует инициализации коллекции. Для страницы заказов см. Q15.

**Способы загрузки**

- **`JOIN FETCH`** загружает связь вместе с корнями запроса.
- **Граф сущностей** задаёт атрибуты, которые должны быть загружены к возврату результата. Число SQL зависит от провайдера и плана.
- **`@BatchSize`** позволяет инициализировать коллекции нескольких заказов одной выборкой. Параметр size ограничивает размер группы сверху.
- **`@Fetch(FetchMode.SUBSELECT)`** позволяет загрузить коллекции отдельным SELECT с подзапросом по исходной выборке заказов.

```java
// 1. JOIN FETCH. Загрузка items вместе с orders
List<Order> orders = em.createQuery(
    "FROM Order o LEFT JOIN FETCH o.items", Order.class
).getResultList();  // 1 SQL с JOIN

// 2. @EntityGraph. Декларативно
@EntityGraph(attributePaths = {"items", "customer"})
@Query("FROM Order")
List<Order> findAllWithDetails();

// 3. @BatchSize. Пакетная загрузка
@Entity
class Order {
    @OneToMany(mappedBy = "order")
    @BatchSize(size = 20)       // до 20 коллекций за раз
    List<OrderItem> items;
}

// 4. @Fetch(FetchMode.SUBSELECT). Подзапрос
@OneToMany(mappedBy = "order")
@Fetch(FetchMode.SUBSELECT)
List<OrderItem> items;          // SELECT * FROM order_items WHERE order_id IN (выборка orders)
```

## Q5. Что такое CascadeType и какие варианты?

```java
// Новый заказ и две новые позиции. Обе стороны связи заполнены.
// Удаление сервис контролирует отдельно. Какой один каскад нужен на items?
Order order = new Order();
order.addItem(new OrderItem());
order.addItem(new OrderItem());
em.persist(order);  // единственный вызов EntityManager в сервисе
```

`CascadeType` определяет, какие операции распространяются по связи. Здесь достаточно `@OneToMany(mappedBy = "order", cascade = CascadeType.PERSIST)`. Для изменения обычных полей уже управляемых объектов повторные `persist` и `merge` не нужны. Hibernate обнаруживает изменения при синхронизации (dirty checking).

Отдельные каскады соответствуют операциям EntityManager.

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

// Создание. Сохранятся и Order, и все items
Order order = new Order();
order.addItem(new OrderItem());
em.persist(order);

// Удаление. Удалятся Order и все его items
em.remove(order);
```

`CascadeType.ALL` объединяет пять операций. Удаление сирот задают отдельно через `orphanRemoval` на `@OneToMany` или `@OneToOne` (Q6).

Выбирайте каскады под жизненный цикл данных. Например, удаление регистрации не должно удалять студента и курс.

## Q6. Что такое orphanRemoval?

```java
// Order.items: @OneToMany(mappedBy = "order", orphanRemoval = true)
// Заказ и его позиция сохранены и управляются. FK допускает NULL.
// Позицию больше никуда не добавляют. Что останется в БД после flush?
order.getItems().remove(item);  // вернуло true
item.order = null;
em.flush();
```

При `flush` применяется операция удаления осиротевшей позиции. Заказ остаётся. Сам вызов `List.remove` не означает, что SQL уже выполнен. В прикладном коде обе строки изменения связи можно объединить в `order.removeItem(item)` из Q2.

Без `orphanRemoval` обнуление владеющей стороны оставит строку с NULL при таком FK. Обязательный FK не позволит записать NULL. Один `CascadeType.REMOVE` распространяет удаление при `em.remove(order)` и не реагирует на исключение позиции из коллекции.

При удалении управляемого заказа `orphanRemoval=true` также распространяет удаление на его дочерние объекты. Отдельный каскад REMOVE для этого не нужен. Используйте настройку для частных дочерних объектов. Для новых, отсоединённых или уже удалённых объектов правила удаления сироты не применяются. Общие справочные записи требуют отдельного жизненного цикла.

## Q7. Как моделировать @ManyToMany связь?

`@ManyToMany` использует таблицу связи с двумя FK. В двунаправленной модели сторона с `mappedBy` ссылается на атрибут владельца. Если имена по умолчанию подходят, явную `@JoinTable` можно опустить.

```java
// На пару студент и курс приходится одна регистрация. Как менять её оценку
// через управляемый объект, если у каждого студента и курса много регистраций?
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

Выделите сущность `Enrollment`. Две ссылки `@ManyToOne` связывают регистрацию со студентом и курсом. Если нужна обратная навигация, добавьте на этих сторонах коллекции `@OneToMany`. Составной ключ задают через `@EmbeddedId` и `@MapsId`.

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

    @Override public boolean equals(Object other) {
        return other instanceof EnrollmentId id
            && Objects.equals(studentId, id.studentId)
            && Objects.equals(courseId, id.courseId);
    }

    @Override public int hashCode() {
        return Objects.hash(studentId, courseId);
    }
}
```

```java
// student и course уже управляются, их ID заданы.
Enrollment e = new Enrollment();
e.id = new EnrollmentId();
e.student = student;
e.course = course;
e.enrolledAt = LocalDate.of(2026, 9, 1);
e.grade = 5;
em.persist(e);
```

`@MapsId` связывает части ключа с идентификаторами студента и курса. Два экземпляра ключа (7, 3) должны быть равны и иметь одинаковый хеш. Альтернатива для одной регистрации на пару состоит в отдельном ID регистрации и ограничении `UNIQUE(student_id, course_id)`.

## Q8. Какие коллекции использовать для @OneToMany?

```text
Order.items владеет однонаправленной связью OneToMany через order_item.order_id.
В Hibernate ORM 7.4 для List без аннотации порядка задана семантика BAG
(hibernate.mapping.default_list_semantics=BAG).
У позиций 41 и 42 одинаковая цена. Пользователь меняет [41, 42] на [42, 41].
После записи и чтения в новом контексте нужен именно выбранный порядок.
Какой маппинг сохранит его без изменения цен и идентификаторов?
```

Сначала определите, допустимы ли повторы и сохраняет ли пользователь позиции элементов. Стоимость записи зависит также от владельца связи, ключей таблицы и конкретной операции.

| Коллекция | Особенности | Применение |
|-----------|-------------|------------|
| `List<T>` с `@OrderColumn` | Хранит индекс элемента | Ручная перестановка позиций |
| `Set<T>` | Уникальность по правилам множества | Повторы недопустимы |
| Bag | Допускает повторы без сохранения позиции | Позиция не входит в контракт |
| `SortedSet`/`TreeSet` | Автосортировка | Нужна сортировка в Java |
| `Map<K, V>` | Ключ-значение | Индексированный доступ |

```java
@OneToMany
@JoinColumn(name = "order_id")
@OrderColumn(name = "item_index")
List<OrderItem> items = new ArrayList<>();
```

После перестановки у позиции 42 индекс 0, у 41 индекс 1. При загрузке `@OrderColumn` восстанавливает последовательность по индексам. Сортировка по цене не различит эти две позиции. Для обратной коллекции с `mappedBy` можно явно хранить `OrderItem.position`, обновлять его при перестановке и читать по `@OrderBy("position ASC")`. Ниже приведены альтернативы для других требований.

```java
// List с ORDER BY
@OneToMany(mappedBy = "order")
@OrderBy("price DESC")           // сортировка при загрузке
List<OrderItem> items;

// Set
@OneToMany(mappedBy = "post")
Set<Comment> comments;

// Map с ключом по атрибуту дочернего объекта
@OneToMany(mappedBy = "user")
@MapKey(name = "type")
Map<String, Phone> phones;       // Phone.type → Phone
```

Две независимые коллекции при параллельном fetch join перемножают строки. Для заказа с тремя позициями и четырьмя отправлениями получится 12 строк. Замена bag на Set меняет семантику повторов, а объём результата SQL сохраняется. Загружайте коллекции разными запросами в одном persistence context, если нужны обе.

## Q9. Как работает @OneToOne и какие есть варианты?

```text
У пользователя может ещё не быть профиля. UserProfile.user помечено @MapsId.
users(id PRIMARY KEY)
profiles(id PRIMARY KEY REFERENCES users(id))
Какие ограничения действуют для каждой стороны?
```

Для `@OneToOne` рассмотрим два способа связать ключи таблиц.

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
    // unidirectional. Не знает о User
}
```

На обратной стороне необязательной связи у пользователя нет FK, по которому можно отличить отсутствие профиля от ещё не загруженного профиля. Возможен дополнительный SELECT. Если таблица профиля использует общий PK, профиль можно искать по ID пользователя только там, где он нужен. Для ленивой загрузки обратного поля проверьте bytecode enhancement и фактические SQL. Указывайте optional=false только при реальной обязательности связи.

## Q10. Как работают JoinTable vs JoinColumn?

```sql
-- Владелец связи Student.courses. Как задать обе группы колонок @JoinTable?
CREATE TABLE student_course (
    student_id BIGINT REFERENCES student(id),
    course_id BIGINT REFERENCES course(id),
    PRIMARY KEY (student_id, course_id)
);
```

Оба определяют, где физически хранится связь, но по-разному:

- **`@JoinColumn`** описывает колонку соединения. Для Order.customer FK расположен в orders. Для однонаправленной Order.items из Q2 он расположен в order_item.
- **`@JoinTable`** задаёт маппинг таблицы связи. Для `@ManyToMany` нужна сама таблица, а аннотация нужна для переопределения стандартного маппинга. У `Student.courses` группа `joinColumns` указывает на владельца Student, а `inverseJoinColumns` на Course. Таблицу связи можно использовать и для `@OneToMany`.

```java
// Order.customer использует orders.customer_id
@Entity @Table(name = "orders")
class Order {
    @Id Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id")   // колонка customer_id в таблице orders
    Customer customer;
}
// SQL: CREATE TABLE orders (id, customer_id, ...);

// @JoinTable. Отдельная таблица связей
@Entity
class Student {
    @Id Long id;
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

```java
// Spring Data JPA. Что гарантировано для items и customer после закрытия
// контекста и можно ли из этого вывести число SELECT при чтении?
@EntityGraph(attributePaths = {"items", "customer"})
List<Order> findByStatus(OrderStatus status);
```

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
class Order { @Id Long id; /* атрибуты опущены */ }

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

```java
// У User сейчас есть адреса. Подписке нужна обычная JPA-ссылка на конкретный
// контакт, которая сохранится после смены адреса. Как изменить модель?
@ElementCollection
Set<String> emails = new HashSet<>();
```

`@ElementCollection` хранит базовые значения (например, `String` и `Integer`) или объекты `@Embeddable` в таблице коллекции. У таблицы может быть физический ключ. Через JPQL можно выбрать значения по владельцу, например `select e from Account a join a.emails e where a.id = :id` для сущности с именем `Account`.

У значения нет идентичности сущности. Для подписки выделите `EmailContact` со стабильным ID и ссылку `Subscription.contact` через `@ManyToOne`. Если у контакта 17 изменился адрес, ссылка по ID 17 остаётся действительной. Состав SQL зависит от коллекции и маппинга. Удаление одного адреса из Set может ограничиться удалением одной строки.

```java
@Entity
class User {
    @Id Long id;

    // Простые значения. Отдельная таблица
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

Для тегов и адресов, которые нужны только как значения владельца, достаточно исходного маппинга. Отдельная сущность нужна при независимой идентичности или жизненном цикле контакта.

## Q13. Какие типичные ошибки при работе с связями?

```text
Hibernate ORM 7.4. Нужны те же 20 заказов по заданному набору ID.
Order.items и Order.shipments представляют две независимые bag без индекса.
В обеих важны повторы. Пустые заказы тоже нужны. Данные стабильны.
Как получить обе коллекции на тех же экземплярах Order за два SELECT
без изменения маппинга и без дополнительных запросов на каждый заказ?
```

При проверке маппинга разберите пять сценариев.

1. **Лишняя загрузка.** При стандартном плане EAGER для to-one может потребовать отдельные SELECT для покупателей. Определите, когда конкретному запросу нужны данные покупателя.

```java
// ПЛОХО
@ManyToOne  // default EAGER!
Customer customer;

// ХОРОШО
@ManyToOne(fetch = FetchType.LAZY)
Customer customer;
```

2. **Рассогласование сторон связи.** Изменение одной ссылки само по себе не обновляет загруженную обратную коллекцию. Синхронизируйте их в одном методе (Q2).

```java
// ПЛОХО. Только одна сторона знает
order.setCustomer(customer);  // но customer.orders не содержит order

// ХОРОШО. helper метод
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

Контекст сопоставит обе выборки тем же экземплярам Order. Каждый запрос загружает одну коллекцию. Стабильный набор ID сам по себе не гарантирует один снимок данных. Если между чтениями возможны изменения, подберите изоляцию транзакции под требуемую согласованность. DISTINCT не даёт способа отличить реальные повторы от повторов из-за перемножения строк.

4. **Атрибуты связи.** Удаляя пару из таблицы связи, можно потерять дату регистрации и оценку. Если нужно менять эти поля, выделите сущность регистрации (Q7).

```java
// Потеря полей (enrolledAt, grade)
student.getCourses().remove(course);  // удаляет из junction
```

5. **Изменяемый ключ в Set.** Если хеш зависит от сгенерированного ID, после назначения ID поиск в исходном HashSet может не найти объект. Используйте неизменяемый бизнес-ключ либо сравнение по ненулевому ID со стабильным хешем.

```java
// ПЛОХО. Ломает контракт hashCode (меняется после save)
@EqualsAndHashCode  // Lombok по всем полям
class User { @Id @GeneratedValue Long id; }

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

```text
Hibernate ORM 7.4. В пустой БД тест создаёт пять заказов по три позиции.
Связь items ленивая, других загружаемых связей нет. L2 и query cache отключены.
Statistics включена, SessionFactory изолирована. Тест выполняется в транзакции.
Как измерить только повторное чтение и обход всех позиций, исключив подготовку?
Бюджет на этот участок составляет один подготовленный JDBC-оператор.
```

В `@DataJpaTest` задайте тестовую БД нужного диалекта. Здесь у новых объектов генерируются ID. У `Order.items` включены `cascade=PERSIST` и `orphanRemoval=true`. Репозиторий читает по ID без графа и fetch join. В примере проверяются три разных свойства.

1. После `flush` и `clear` чтение возвращает другой экземпляр. Проверяйте `Hibernate.isInitialized` до обращения к элементам, иначе сам тест может загрузить коллекцию. Ожидание начальной ленивости относится к конкретному плану Hibernate.
2. После исключения позиции через helper проверьте по ID и отсутствие строки позиции, и сохранность заказа после очистки контекста.
3. Сбросьте статистику после подготовки. `getPrepareStatementCount()` считает полученные JDBC prepared statements всей SessionFactory. Это не счётчик сетевых обращений. Поэтому исключите параллельную работу и проверьте состав результата до чтения счётчика.

```java
@DataJpaTest(properties = {
    "spring.jpa.properties.hibernate.generate_statistics=true",
    "spring.jpa.properties.hibernate.cache.use_second_level_cache=false",
    "spring.jpa.properties.hibernate.cache.use_query_cache=false"
})
class OrderRepositoryTest {
    @Autowired OrderRepository repository;
    @Autowired TestEntityManager em;

    @Test
    void shouldSaveOrderWithItems() {
        Order order = new Order();
        order.addItem(new OrderItem());
        order.addItem(new OrderItem());

        Order saved = repository.save(order);
        em.flush();
        em.clear();   // сбросить L1 cache

        Order loaded = repository.findById(saved.getId()).orElseThrow();
        assertThat(Hibernate.isInitialized(loaded.getItems())).isFalse();
        assertThat(loaded.getItems()).hasSize(2);  // items загружены lazy
    }

    @Test
    void shouldRemoveOrphanItems() {
        Order order = new Order();
        OrderItem item = new OrderItem();
        order.addItem(item);
        em.persist(order);
        em.flush();
        Long itemId = item.getId();
        Long orderId = order.getId();

        order.removeItem(item);
        em.flush();
        em.clear();

        assertThat(em.find(OrderItem.class, itemId)).isNull();
        assertThat(em.find(Order.class, orderId)).isNotNull();
    }

    @Test
    void shouldReadOrdersAndItemsInOneStatement() {
        var fixtures = new ArrayList<Order>();
        for (int i = 0; i < 5; i++) {
            Order o = new Order();
            for (int j = 0; j < 3; j++) o.addItem(new OrderItem());
            em.persist(o);
            fixtures.add(o);
        }
        em.flush();
        Map<Long, List<Long>> expected = new HashMap<>();
        for (Order o : fixtures) {
            expected.put(o.getId(), o.getItems().stream().map(OrderItem::getId).toList());
        }
        em.clear();

        // Начало измерения
        Statistics stats = em.getEntityManager().getEntityManagerFactory()
            .unwrap(SessionFactory.class).getStatistics();
        stats.clear();

        List<Order> orders = em.getEntityManager().createQuery(
            "from Order o left join fetch o.items", Order.class).getResultList();
        assertThat(orders).extracting(Order::getId)
            .containsExactlyInAnyOrderElementsOf(expected.keySet());
        for (Order o : orders) {
            assertThat(o.getItems()).extracting(OrderItem::getId)
                .containsExactlyInAnyOrderElementsOf(expected.get(o.getId()));
        }
        assertThat(stats.getPrepareStatementCount()).isEqualTo(1);
    }
}
```

## Q15. Какие best practices при работе с отношениями?

```text
Нужны первые 20 заказов по возрастанию уникального ID со всеми позициями.
Заказов больше 20. Первый пуст, у второго 25 позиций. Данные стабильны.
БД должна ограничить набор заказов до загрузки позиций. Допустимы два запроса.
Нужна переносимая семантика Jakarta Persistence 3.2 без привязки к версии
Hibernate или диалекту. Для обычной выборки без соединений лимит выполняется в БД.
Как построить чтение и сохранить порядок страницы?
```

Сначала ограничьте выборку ID заказов. Во втором JPQL-запросе загрузите выбранные заказы с позициями через `left join fetch` и используйте `SELECT DISTINCT o`, чтобы убрать повторные ссылки на один заказ из результата. Пустой заказ останется в результате. В первом запросе каждая строка соответствует одному заказу. Если взять 20 строк после обычного левого соединения, первая строка будет принадлежать пустому заказу, а следующие 19 покажут лишь часть позиций второго.

В примере имя сущности задано через `@Entity(name = "PurchaseOrder")`. Оба запроса выполняются в одном новом контексте. `distinct` убирает повторные ссылки на корень в результате JPQL. Порядок значений в `IN` не задаёт порядок выдачи, поэтому повторяем сортировку.

```java
List<Long> ids = em.createQuery(
    "select o.id from PurchaseOrder o order by o.id", Long.class)
    .setMaxResults(20).getResultList();
List<Order> page = ids.isEmpty() ? List.of() : em.createQuery(
    "select distinct o from PurchaseOrder o left join fetch o.items " +
    "where o.id in :ids order by o.id", Order.class)
    .setParameter("ids", ids).getResultList();
```

[Jakarta Persistence 3.2, § 3.11.1](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2.html) оставляет эффект `setMaxResults` и `setFirstResult` при fetch join коллекции неопределённым. В задаче на переносимость нельзя рассчитывать на такой запрос. При конкурентных изменениях двум чтениям может понадобиться общий снимок данных.

[Hibernate ORM 7.4](https://github.com/hibernate/hibernate-orm/blob/7.4/whats-new.adoc) умеет ограничивать корни в SQL при поддержке лимита и смещения в подзапросе. Тогда `from Order o left join fetch o.items order by o.id` с `setMaxResults(20)` для сущности с именем `Order` может решить задачу одним запросом. На Sybase ASE, а также в Hibernate 6 и 7 до 7.4 при стандартном поведении лимит применяется в памяти после чтения всего подходящего набора. Проверяйте SQL на целевом диалекте.

**Чек-лист для других сценариев**

**Загрузка и производительность**

1. Выбирайте LAZY для ассоциаций с разными сценариями чтения, а требуемые данные указывайте в запросе (Q3).
2. Подбирайте `@EntityGraph` или `JOIN FETCH` под операцию и проверяйте число запросов. Для страницы корней учитывайте версию Hibernate и диалект (Q4, Q11, Q15).
3. Используйте Hibernate Statistics для наблюдения за числом подготовленных операторов. Учитывайте весь трафик SessionFactory.

**Маппинг и направление связи**

4. **Bidirectional → helper-методы** для синхронизации обеих сторон в памяти (Q2).
5. В двунаправленной связи mappedBy указывает Java-атрибут владельца (Q2).
6. Выбирайте Set для уникальности и индексированный List для хранимой позиции. Проверяйте объём SQL при загрузке нескольких коллекций (Q8).
7. Моделируйте связь с собственными атрибутами как сущность (Q7).

**Жизненный цикл и идентичность**

8. **`orphanRemoval = true`** для строго владеемых детей, у которых нет жизни без родителя (Q6).
9. Включайте только нужные каскады (Q5).
10. Проверяйте, что после сохранения объект по-прежнему находится в Set (Q13).

## See also

- [Hibernate](hibernate-interview.md). Основы Hibernate, Session, entity states
- [Hibernate Caching](hibernate-caching-interview.md). L1/L2 cache, как relationships взаимодействуют с кэшем
- [Spring Data JPA](../frameworks/spring/spring-data-jpa-interview.md). JPA repositories, JPQL, @EntityGraph
- [Spring Data JDBC](../frameworks/spring/spring-data-jdbc-interview.md). Альтернатива без ORM магии
- [Database Performance](../performance/database-performance-interview.md). Производительность БД
- [SQL](sql-interview.md). SQL основы, JOIN типы
- [PostgreSQL](postgresql-interview.md). Типичная БД для Hibernate
- [Database Transactions](database-transactions-interview.md). Транзакции и видимость изменений
- [Spring @Transactional](../frameworks/spring/spring-transaction-interview.md). Управление транзакциями в Spring
- [Domain-Driven Design](../architecture/ddd-interview.md). aggregate boundaries и relationships
- [Hibernate JPQL & Criteria API](hibernate-jpql-criteria-interview.md). Синтаксис, subqueries, Criteria Query, JPA Metamodel, Spring Data…
