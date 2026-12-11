---
title: "Вопросы на собеседовании: GraphQL"
description: "Вопросы и ответы по GraphQL для Java-разработчика: схема, типы, запросы, мутации, подписки, резолверы, DataLoader, пагинация, безопасность, федерация, Spring for GraphQL."
tags:
  - interview
  - api
  - graphql-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "GraphQL"
  - "GraphQL interview"
  - "GraphQL собеседование"
prerequisites:
  - "[[graphql]]"
next: []
updated: "2026-11-05"
---
# Вопросы на собеседовании: `GraphQL`

Практичные вопросы и ответы по `GraphQL`: от базовых концепций схемы и типов до продвинутых тем -- `DataLoader`, пагинация, федерация, безопасность и интеграция с `Spring Boot`.

## Полезные ссылки

### Официальная документация

- [GraphQL — Official Docs](https://graphql.org/learn/) — основная документация по спецификации
- [GraphQL Specification](https://spec.graphql.org/draft/) — актуальная спецификация
- [Spring for GraphQL Reference](https://docs.spring.io/spring-graphql/reference/) — Spring-интеграция
- [Getting Started with GraphQL and Spring Boot — Baeldung](https://www.baeldung.com/spring-graphql) — пошаговое руководство
- [Introduction to GraphQL — Baeldung](https://www.baeldung.com/graphql) — обзорная статья
- [GraphQL vs REST — Baeldung](https://www.baeldung.com/graphql-vs-rest) — сравнение подходов
- [Error Handling in GraphQL — Baeldung](https://www.baeldung.com/spring-graphql-error-handling) — обработка ошибок
- [Pagination in Spring Boot GraphQL — Baeldung](https://www.baeldung.com/spring-boot-graphql-pagination) — пагинация

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы GraphQL**
- [Q1. Что такое GraphQL и чем он отличается от REST?](#q1)
- [Q2. Что такое Schema Definition Language (SDL)?](#q2)
- [Q3. Какие типы данных существуют в GraphQL?](#q3)
- [Q4. Что такое Input-типы и зачем они нужны?](#q4)

**Запросы, мутации и подписки**
- [Q5. Как устроены Query, Mutation и Subscription?](#q5)
- [Q6. Что такое переменные и директивы в GraphQL?](#q6)
- [Q7. Что такое фрагменты и зачем они нужны?](#q7)
- [Q8. Как работают Inline Fragments и Union-типы?](#q8)

**Резолверы и выполнение запросов**
- [Q9. Что такое резолверы и как они работают?](#q9)
- [Q10. Как GraphQL выполняет запрос (execution model)?](#q10)
- [Q11. Что такое проблема N+1 в GraphQL и как её решить?](#q11)
- [Q12. Как работает DataLoader?](#q12)

**Пагинация**
- [Q13. Какие подходы к пагинации существуют в GraphQL?](#q13)
- [Q14. Что такое Relay-спецификация для пагинации (Connections)?](#q14)

**Обработка ошибок и интроспекция**
- [Q15. Как устроена обработка ошибок в GraphQL?](#q15)
- [Q16. Что такое интроспекция и зачем она нужна?](#q16)

**GraphQL vs REST**
- [Q17. Когда выбирать GraphQL, а когда REST?](#q17)
- [Q18. Какие основные проблемы REST решает GraphQL?](#q18)

**Spring for GraphQL**
- [Q19. Как работает Spring for GraphQL?](#q19)
- [Q20. Как определить контроллер в Spring for GraphQL?](#q20)
- [Q21. Как подключить DataLoader в Spring for GraphQL?](#q21)

**Безопасность**
- [Q22. Какие угрозы безопасности специфичны для GraphQL?](#q22)
- [Q23. Как ограничить глубину и сложность запросов?](#q23)

**Кэширование и производительность**
- [Q24. Почему кэширование в GraphQL сложнее, чем в REST?](#q24)
- [Q25. Что такое Persisted Queries?](#q25)

**Масштабирование и архитектура**
- [Q26. Что такое GraphQL Federation?](#q26)
- [Q27. Чем Federation отличается от Schema Stitching?](#q27)
- [Q28. Schema-first vs Code-first: в чём разница?](#q28)

**Продвинутые темы**
- [Q29. Как реализовать загрузку файлов в GraphQL?](#q29)
- [Q30. Как организовать батчинг запросов?](#q30)

**Продвинутые темы**
- [Q31. Как работают GraphQL Subscriptions и как их реализовать в Spring?](#q31)
- [Q32. Что такое @defer и @stream директивы в GraphQL?](#q32)
- [Q33. Как решить проблему N+1 с помощью DataLoader в Spring for GraphQL?](#q33)

**Дополнительные темы**
- [Q34. Что такое Persisted Queries и зачем они нужны?](#q34)
- [Q35. Как масштабировать GraphQL Subscriptions через WebSocket?](#q35)
- [Q36. Чем Schema Stitching отличается от Federation и почему Federation предпочтительнее?](#q36)
- [Q37. Как реализовать rate limiting в GraphQL через ограничение сложности запроса?](#q37)
- [Q38. Как устроена обработка ошибок в GraphQL: partial responses и поле errors?](#q38)
- [Q39. Как работает Apollo Federation 2 и что такое subgraph schemas?](#q39)
- [Q40. GraphQL vs REST vs gRPC: когда что выбирать?](#q40)

---

<a id="q1"></a>

## Q1. Что такое GraphQL и чем он отличается от REST?

GraphQL — язык запросов к API и среда их выполнения. Клиент выбирает поля из типизированной схемы, а сервер определяет, какие поля доступны и как получать данные. Часто все операции одного GraphQL API обслуживает один HTTP endpoint, но язык не запрещает несколько API и схем.

GraphQL удобен, когда клиентам нужны разные представления связанных данных. REST часто даёт отдельные ресурсные адреса и использует обычную семантику HTTP. Выбор зависит от модели данных, нагрузки, кэширования и инструментов команды.

---

<a id="q2"></a>

## Q2. Что такое Schema Definition Language (SDL)?

**`SDL`** (Schema Definition Language) -- декларативный язык, которым описывают схему `GraphQL`: какие есть типы, поля, операции и связи между ними. Сама схема -- это контракт между клиентом и сервером: клиент знает, что можно запросить и какой формы будет ответ, а сервер обязан этому соответствовать.

SDL не зависит от языка реализации (Java, Node, Go) -- это нейтральное текстовое описание, поэтому одну и ту же схему понимают и бэкенд, и фронтенд, и инструменты (codegen, GraphiQL).

```graphql
type Author {
    id: ID!
    name: String!
    books: [Book!]!
}

type Book {
    id: ID!
    title: String!
    publishedYear: Int
    author: Author!
}

type Query {
    book(id: ID!): Book
    books(limit: Int = 10): [Book!]!
    author(id: ID!): Author
}

type Mutation {
    createBook(input: CreateBookInput!): Book!
    deleteBook(id: ID!): Boolean!
}

input CreateBookInput {
    title: String!
    publishedYear: Int
    authorId: ID!
}
```

**Основные элементы SDL:**
- **Скалярные типы:** `Int`, `Float`, `String`, `Boolean`, `ID` (+ пользовательские: `DateTime`, `BigDecimal`)
- **`!`** -- non-null модификатор (поле обязательно)
- **`[Type]`** -- список, `[Type!]!` -- обязательный список обязательных элементов
- **`input`** -- специальный тип для входных данных мутаций
- **`enum`** -- перечисления
- **`interface`** и **`union`** -- полиморфизм

---

<a id="q3"></a>

## Q3. Какие типы данных существуют в GraphQL?

В GraphQL **шесть видов именованных типов**: Scalar, Object, Interface, Union, Enum и Input Object. `List` и `Non-Null` — обёртки вокруг них. Интроспекция показывает восемь `__TypeKind`, считая эти две обёртки.

```graphql
scalar DateTime
type User { id: ID!, name: String!, roles: [Role!]! }
interface Node { id: ID! }
union SearchResult = User | Article
enum Role { ADMIN USER }
input UserFilter { role: Role }
```

Object описывает выдаваемые поля. Interface и Union дают разные формы полиморфизма. Input Object используют для структурированных аргументов. Порядок обёрток важен: `[User!]` допускает `null` вместо списка, а `[User]!` допускает `null` среди его элементов.

---

<a id="q4"></a>

## Q4. Что такое Input-типы и зачем они нужны?

Input Object задаёт структурированные значения аргументов и полей ввода. Обычный Object нельзя использовать типом аргумента: он может содержать поля с аргументами и ссылки на выходные типы, для которых нет входного значения.

```graphql
input CreateUserInput { name: String!, role: Role }
type Mutation { createUser(input: CreateUserInput!): User! }
```

Поля Input Object содержат допустимые входные типы и сами не принимают аргументы. Для создания и обновления удобно задавать разные входные типы, если у операций различаются обязательные поля; универсального требования делать это всегда нет.

---

<a id="q5"></a>

## Q5. Как устроены Query, Mutation и Subscription?

`Query` описывает чтение, `Mutation` — изменения, `Subscription` — поток результатов по событиям. Корневые поля mutation выполняются **последовательно в порядке запроса**. Для полей query такой порядок не требуется.

```graphql
mutation {
  first: updateUser(id: "1", name: "Анна") { id }
  second: updateUser(id: "2", name: "Ирина") { id }
}
```

Последовательность касается корневых полей mutation. Она не даёт автоматической транзакции и не распространяет гарантию порядка на все вложенные резолверы. Побочные эффекты в полях query нарушают ожидаемую семантику чтения.

---

<a id="q6"></a>

## Q6. Что такое переменные и директивы в GraphQL?

### Переменные

Переменные параметризуют запрос, отделяя его структуру от конкретных значений. Текст запроса остаётся неизменным (его можно закэшировать, переиспользовать, занести в персистированные запросы), а данные приходят отдельно. Это безопаснее ручной конкатенации строк -- нет места для injection.

```graphql
query GetUser($userId: ID!, $withPosts: Boolean!) {
    user(id: $userId) {
        name
        email
        posts @include(if: $withPosts) {
            title
        }
    }
}
```

Переменные передаются отдельно как JSON:
```json
{
    "userId": "42",
    "withPosts": true
}
```

### Директивы

Директива -- это аннотация (помечается `@`), которая меняет поведение выполнения или валидации, не меняя сами данные. Одни директивы работают в тексте запроса (управляют тем, включать поле или нет), другие -- в схеме (помечают поля, навешивают авторизацию).

**Встроенные директивы** (применяются в запросе или схеме):
- **`@include(if: Boolean)`** -- включить поле, если условие `true`
- **`@skip(if: Boolean)`** -- пропустить поле, если условие `true`
- **`@deprecated(reason: String)`** -- пометить поле как устаревшее (на стороне схемы)

```graphql
type User {
    id: ID!
    name: String!
    username: String @deprecated(reason: "Используйте поле name")
}
```

**Пользовательские директивы** (на уровне схемы):
```graphql
directive @auth(role: Role!) on FIELD_DEFINITION

type Query {
    users: [User!]! @auth(role: ADMIN)
    publicPosts: [Post!]!
}
```

---

<a id="q7"></a>

## Q7. Что такое фрагменты и зачем они нужны?

**Фрагмент** -- именованный, переиспользуемый набор полей конкретного типа. Объявляешь его один раз и подставляешь в разные запросы через `...ИмяФрагмента`, вместо того чтобы вручную повторять один и тот же список полей. Это устраняет дублирование и держит «форму» данных в одном месте.

```graphql
fragment UserBasicInfo on User {
    id
    name
    email
    avatarUrl
}

query {
    currentUser {
        ...UserBasicInfo
        role
    }
    teamMembers {
        ...UserBasicInfo
        joinedAt
    }
}
```

**Когда использовать фрагменты:**
- Одинаковые наборы полей в нескольких запросах
- Компонентный подход на фронтенде: каждый UI-компонент объявляет свой фрагмент с нужными данными
- Сокращение размера запросов

**Важно:** фрагмент всегда привязан к конкретному типу (`on User`), что даёт проверку типов на этапе валидации запроса.

---

<a id="q8"></a>

## Q8. Как работают Inline Fragments и Union-типы?

**Коротко:** union-тип -- это «или то, или другое»: поле возвращает один тип из заранее перечисленного набора (например, результат поиска -- `User`, `Post` или `Comment`). А inline fragment (`... on Type`) -- синтаксис, которым в запросе указывают, какие поля брать для каждого конкретного типа.

**Union-типы** позволяют полю возвращать один из нескольких типов:

```graphql
union SearchResult = User | Post | Comment

type Query {
    search(term: String!): [SearchResult!]!
}
```

Для полей конкретного типа в union/interface используют inline fragment или именованный фрагмент с type condition:

```graphql
query {
    search(term: "java") {
        ... on User {
            name
            email
        }
        ... on Post {
            title
            content
        }
        ... on Comment {
            text
            author {
                name
            }
        }
        __typename   # мета-поле: возвращает имя типа
    }
}
```

**`__typename`** -- мета-поле, доступное для любого Object-типа, которое возвращает имя конкретного типа. Клиентские библиотеки (Apollo, Relay) используют его для нормализации кэша.

---

<a id="q9"></a>

## Q9. Что такое резолверы и как они работают?

**Резолвер** -- функция, которая знает, как получить значение для одного конкретного поля схемы. Схема описывает *что* можно запросить, а резолверы реализуют *как* эти данные добываются (из БД, другого сервиса, кэша). У каждого поля есть свой резолвер; движок вызывает их по дереву запроса сверху вниз, и результат родительского резолвера становится входом (`parent`) для дочерних.

```mermaid
graph TD
    Q[Query: user id=1] --> R1[Resolver: Query.user]
    R1 -->|User| R2[Resolver: User.name]
    R1 -->|User| R3[Resolver: User.posts]
    R3 -->|List Post| R4[Resolver: Post.title]
    R3 -->|List Post| R5[Resolver: Post.author]
```

**Аргументы резолвера** (четыре стандартных):

1. **`parent`** (root) -- результат родительского резолвера
2. **`args`** -- аргументы, переданные полю
3. **`context`** -- общий контекст запроса (аутентификация, DataLoader, соединения с БД)
4. **`info`** -- метаданные о запросе (дерево полей, фрагменты)

**Пример на Java (Spring for GraphQL):**

```java
@Controller
public class BookController {

    @QueryMapping
    public Book book(@Argument Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @SchemaMapping(typeName = "Book", field = "author")
    public Author author(Book book) {
        return authorRepository.findById(book.getAuthorId());
    }
}
```

**Тривиальные резолверы (default):** если для поля не написан явный резолвер, движок применяет тривиальный -- он просто берёт одноимённое свойство из parent-объекта (как геттер в Java). Поэтому в Spring явно описывают только нетривиальные поля (`Book.author` -- нужен отдельный запрос), а скаляры вроде `Book.title` мапятся автоматически из полей объекта.

---

<a id="q10"></a>

## Q10. Как GraphQL выполняет запрос (execution model)?

Сервер разбирает документ, проверяет операцию по схеме, выполняет выбранные поля через резолверы и собирает результат. Резолвер дочернего поля получает родительское значение и контекст выполнения.

Форма `data` следует выбранным полям и alias. Ошибка отдельного поля может дать частичный ответ с `errors`; правило Non-Null способно распространить `null` выше по дереву. Это описание общей модели, а не требование к числу внутренних стадий реализации.

---

<a id="q11"></a>

## Q11. Что такое проблема N+1 в GraphQL и как её решить?

**Проблема N+1** -- классическая просадка производительности: чтобы отдать список из N элементов со связанными данными, выполняется 1 запрос на сам список плюс ещё по одному запросу на каждый элемент (итого N+1).

В `GraphQL` она проявляется особенно легко из-за модели резолверов: резолвер поля `author` вызывается отдельно для каждой книги из списка, и каждый вызов наивно бьёт в БД. Движок не знает, что эти вызовы можно объединить -- их нужно собрать самому.

**Пример:**
```graphql
query {
    books {          # 1 запрос: SELECT * FROM books
        title
        author {     # N запросов: SELECT * FROM authors WHERE id = ?
            name     #   для каждой книги отдельный запрос
        }
    }
}
```

Если в базе 100 книг, будет выполнено 1 + 100 = 101 SQL-запрос.

**Решения:**

| Подход | Описание | Когда использовать |
|--------|----------|--------------------|
| `DataLoader` | Батчинг + кэширование запросов | Стандартный подход |
| `JOIN FETCH` | Загрузка в одном SQL-запросе | Простые случаи, один уровень |
| `@BatchMapping` | Spring for GraphQL батч-маппинг | Spring-проекты |
| Look-ahead | Анализ запроса до выполнения | Продвинутая оптимизация |

**В простом случае DataLoader сокращает N+1 до 1+1:**
```
Без DataLoader:
SELECT * FROM books                    -- 1 запрос
SELECT * FROM authors WHERE id = 1     -- N запросов
SELECT * FROM authors WHERE id = 2
SELECT * FROM authors WHERE id = 3
...

С DataLoader:
SELECT * FROM books                    -- 1 запрос
SELECT * FROM authors WHERE id IN (1, 2, 3, ...)  -- 1 запрос
```

---

<a id="q12"></a>

## Q12. Как работает DataLoader?

`DataLoader` собирает вызовы `load(key)` и передаёт накопленные ключи batch-функции. За счёт этого связанные объекты можно получить одним запросом по набору ID вместо одного запроса на каждый родительский объект.

Кэш повторных ключей должен жить в рамках одного GraphQL-запроса, иначе данные и права разных пользователей могут смешаться. Один batch не гарантирован: количество вызовов зависит от этапов выполнения, ограничений batch-функции и источника данных.

В Spring for GraphQL простой случай оформляют через `@BatchMapping` (см. Q21). Для большего контроля регистрируют загрузчик в предоставленном Spring `BatchLoaderRegistry`; создавать собственный bean этого реестра ради одной загрузки не требуется.

---

<a id="q13"></a>

## Q13. Какие подходы к пагинации существуют в GraphQL?

Сама спецификация `GraphQL` пагинацию не навязывает -- это просто соглашение о форме аргументов и ответа. На практике используют два подхода: **offset-based** (страница + размер, как `LIMIT/OFFSET` в SQL) и **cursor-based** (курсор «после какого элемента продолжить»). Выбор -- это компромисс между удобством перехода на произвольную страницу и стабильностью при изменении данных.

### 1. Offset-based (страничная)

```graphql
type Query {
    books(page: Int = 0, size: Int = 10): BookPage!
}

type BookPage {
    content: [Book!]!
    totalElements: Int!
    totalPages: Int!
    hasNext: Boolean!
}
```

**Плюсы:** простота, возможность перехода на произвольную страницу.
**Минусы:** граница может сдвигаться при вставке или удалении; большой OFFSET в SQL может быть дорогим.

### 2. Cursor-based (курсорная, Relay-стиль)

```graphql
type Query {
    books(first: Int, after: String, last: Int, before: String): BookConnection!
}

type BookConnection {
    edges: [BookEdge!]!
    pageInfo: PageInfo!
}

type BookEdge {
    node: Book!
    cursor: String!   # opaque cursor (обычно base64 от ID)
}

type PageInfo {
    hasNextPage: Boolean!
    hasPreviousPage: Boolean!
    startCursor: String
    endCursor: String
}
```

**Плюсы:** стабильна при мутациях данных, эффективна для бесконечной прокрутки, хорошо масштабируется.
**Минусы:** нельзя "прыгнуть" на произвольную страницу, сложнее в реализации.

**Рекомендация:** для публичных API и мобильных приложений предпочтительна cursor-based пагинация. Для админ-панелей с таблицами -- offset-based может быть удобнее.

---

<a id="q14"></a>

## Q14. Что такое Relay-спецификация для пагинации (Connections)?

Relay Cursor Connections — соглашение о форме курсорной пагинации. Connection содержит `edges` и обязательное `pageInfo`; каждое ребро содержит `node` и `cursor`.

```graphql
query { users(first: 10, after: "cursor") {
  edges { cursor node { id name } }
  pageInfo { hasNextPage endCursor }
} }
```

Аргументы `first`/`after` и `last`/`before` поддерживают движение в обе стороны. Глобальный `Node` с уникальным ID описан отдельным соглашением Relay; он не является обязательным полем Connection.

---

<a id="q15"></a>

## Q15. Как устроена обработка ошибок в GraphQL?

Ошибки GraphQL находятся в массиве `errors`; результат выполнения может одновременно содержать частичные `data`. Путь ошибки помогает найти поле, а `extensions` может нести прикладной код.

HTTP-статус зависит от того, дошёл ли запрос до выполнения, от вида ошибки и от используемого GraphQL over HTTP медиатипа. Ошибку валидации нельзя автоматически приравнивать к ошибке резолвера. Транспортная ошибка тоже не обязана выглядеть как успешный ответ GraphQL.

---

<a id="q16"></a>

## Q16. Что такое интроспекция и зачем она нужна?

Интроспекция позволяет запросить сведения о схеме через `__schema` и `__type`. Её используют IDE, генераторы клиентов и документация.

```graphql
{ __type(name: "User") { name fields { name } } }
```

В production доступ к интроспекции решают по модели угроз и потребностям клиентов. Отключение само по себе не защищает поля данных: нужны авторизация, ограничения стоимости запросов и контроль раскрываемых ошибок. Для публичного API интроспекция может быть полезной частью контракта.

---

<a id="q17"></a>

## Q17. Когда выбирать GraphQL, а когда REST?

**Эмпирическое правило:** `GraphQL` выигрывает там, где данные связаны в граф и клиентов много с разными потребностями; `REST` -- там, где операции простые, важно HTTP-кэширование и/или передаются файлы. Это не «лучше/хуже», а выбор под профиль нагрузки и команды.

**Выбирайте `GraphQL`, когда:**
- Разнородные клиенты (мобильное приложение, SPA, IoT) с разными потребностями в данных
- Сложные связанные данные (графовая модель)
- Частые изменения требований к API на стороне фронтенда
- Нужна строгая типизация и самодокументирующийся API
- Проблемы over-fetching/under-fetching критичны (ограниченный трафик на мобильных)

**Выбирайте `REST`, когда:**
- Простой CRUD без сложных связей
- Критично HTTP-кэширование (CDN, прокси)
- Загрузка/скачивание файлов как основной сценарий
- Команда не имеет опыта с `GraphQL`
- Микросервисная коммуникация (здесь лучше подходит [gRPC](grpc-interview.md))
- Публичный API с широкой аудиторией (REST более распространён)

**Гибридный подход** на практике распространён: `REST` для простых CRUD-операций и загрузки файлов, `GraphQL` для сложных запросов к данным, [gRPC](grpc-interview.md) для inter-service коммуникации.

---

<a id="q18"></a>

## Q18. Какие основные проблемы REST решает GraphQL?

GraphQL позволяет клиенту выбирать только нужные поля и за один запрос получать связанные данные. Это уменьшает избыточную выдачу и число сетевых запросов в подходящих сценариях, но не гарантирует меньшую нагрузку на сервер: вложенные резолверы могут породить N+1.

Схему обычно развивают совместимыми добавлениями и пометками `@deprecated`. Несовместимые изменения всё ещё требуют миграции клиентов или отдельной версии. Дополнительные задачи — оценка стоимости запросов, наблюдаемость и кэширование.

---

<a id="q19"></a>

## Q19. Как работает Spring for GraphQL?

**`Spring for GraphQL`** -- официальный проект Spring, интегрирующий `GraphQL` в Spring-приложения; пришёл на замену сторонним библиотекам (GraphQL Java Tools, GraphQL SPQR). Под капотом он использует движок `graphql-java`, а сверху даёт привычную Spring-модель: schema-first схему в `resources/graphql/` и резолверы как методы `@Controller`, размеченные аннотациями вроде `@QueryMapping`.

**Подключение:**
```groovy
// build.gradle
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-graphql'
    implementation 'org.springframework.boot:spring-boot-starter-web'
    // Для WebSocket subscriptions:
    // implementation 'org.springframework.boot:spring-boot-starter-websocket'
}
```

**Структура проекта:**
```
src/main/resources/
  graphql/
    schema.graphqls      # основная схема
    book.graphqls        # дополнительные файлы схемы (автоматически объединяются)
```

**Конфигурация:**
```yaml
spring:
  graphql:
    graphiql:
      enabled: true         # GraphiQL UI по /graphiql
    schema:
      locations: classpath:graphql/
      printer:
        enabled: true       # endpoint для получения SDL
    websocket:
      path: /graphql        # путь для WebSocket subscriptions
```

```mermaid
graph TD
    C[HTTP Client] -->|POST /graphql| SC[Spring Controller Layer]
    SC --> GE[GraphQL Engine]
    GE --> QM["@QueryMapping"]
    GE --> MM["@MutationMapping"]
    GE --> SM["@SchemaMapping"]
    GE --> BM["@BatchMapping"]
    QM --> S[Service Layer]
    MM --> S
    SM --> S
    BM --> S
    S --> R[(Repository)]
```

**Ключевые аннотации:**
- `@QueryMapping` -- резолвер для Query-полей
- `@MutationMapping` -- резолвер для Mutation-полей
- `@SubscriptionMapping` -- резолвер для Subscription-полей
- `@SchemaMapping` -- резолвер для поля произвольного типа
- `@BatchMapping` -- батч-резолвер (решает N+1)
- `@Argument` -- привязка аргументов GraphQL к параметрам метода

---

<a id="q20"></a>

## Q20. Как определить контроллер в Spring for GraphQL?

```graphql
# Фрагмент SDL. BookService возвращает Page<Book> для списка.
type Query {
  books(page: Int = 0, size: Int = 10): BookPage!
  book(id: ID!): Book
}
type Mutation {
  createBook(input: CreateBookInput!): Book!
}
type BookPage {
  content: [Book!]!
  totalElements: Int!
  totalPages: Int!
  hasNext: Boolean!
}
type Book {
  id: ID!
  author: Author
}
```

Контроллер в `Spring for GraphQL` -- обычный `@Controller`, в котором методы помечены аннотациями, привязывающими их к полям схемы. Spring сам сопоставляет имя метода или указанный `field` с полем схемы и подставляет аргументы через `@Argument`.

**Аннотированный контроллер (основной подход):**

```java
@Controller
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    // Query: books(page: Int = 0, size: Int = 10): BookPage!
    @QueryMapping
    public BookPage books(@Argument("page") Integer page, @Argument("size") Integer size) {
        int pageNumber = page == null ? 0 : page;
        int pageSize = size == null ? 10 : size;
        Page<Book> result = bookService.findAll(PageRequest.of(pageNumber, pageSize));
        return new BookPage(result.getContent(), Math.toIntExact(result.getTotalElements()),
            result.getTotalPages(), result.hasNext());
    }

    // Query: book(id: ID!): Book
    @QueryMapping
    public Book book(@Argument Long id) {
        return bookService.findById(id);
    }

    // Mutation: createBook(input: CreateBookInput!): Book!
    @MutationMapping
    public Book createBook(@Argument CreateBookInput input) {
        return bookService.create(input);
    }

    // Поле Book.author (вместо отдельного резолвера)
    @SchemaMapping(typeName = "Book")
    public Author author(Book book) {
        return authorService.findById(book.getAuthorId());
    }
}

record BookPage(List<Book> content, int totalElements, int totalPages, boolean hasNext) {}
```

Здесь `bookService.findAll` возвращает `Page<Book>`. Контроллер формирует объект с полями `BookPage`. Пример предполагает, что счётчик помещается в GraphQL `Int`. Объектный тип страницы требует соответствующей структуры и метаданных.

**Альтернатива для `Book.author`.** Замените метод с `@SchemaMapping` следующим методом в том же контроллере. Регистрируйте только один вариант. Отсутствие книги в возвращённой карте даёт `null` для nullable-поля `author`.

```java
@BatchMapping(typeName = "Book")
public Map<Book, Author> author(List<Book> books) {
    List<Long> authorIds = books.stream()
        .map(Book::getAuthorId)
        .distinct()
        .toList();
    Map<Long, Author> authors = authorService.findAllById(authorIds)
        .stream()
        .collect(Collectors.toMap(Author::getId, a -> a));
    Map<Book, Author> result = new LinkedHashMap<>();
    for (Book book : books) {
        Author author = authors.get(book.getAuthorId());
        if (author != null) {
            result.put(book, author);
        }
    }
    return result;
}
```

**Subscription (с WebSocket):**

```java
@Controller
public class MessageController {

    @SubscriptionMapping
    public Flux<Message> messageAdded(@Argument Long chatId) {
        return messageService.subscribe(chatId);
    }
}
```

**Контекст безопасности** -- Spring Security интегрируется прозрачно:

```java
@QueryMapping
public User currentUser(@AuthenticationPrincipal UserDetails user) {
    return userService.findByUsername(user.getUsername());
}
```

[Spring for GraphQL: аннотированные контроллеры](https://docs.spring.io/spring-graphql/reference/controllers.html)

---

<a id="q21"></a>

## Q21. Как подключить DataLoader в Spring for GraphQL?

`Spring for GraphQL` даёт два способа подключить `DataLoader` -- от самого простого к более гибкому:

### 1. @BatchMapping (рекомендуемый)

Самый простой способ -- Spring автоматически создаёт `DataLoader`:

```java
@Controller
public class BookController {

    @BatchMapping(typeName = "Book", field = "author")
    public Mono<Map<Book, Author>> author(List<Book> books) {
        Set<Long> ids = books.stream()
            .map(Book::getAuthorId)
            .collect(Collectors.toSet());
        return authorRepository.findAllById(ids)
            .collectMap(Author::getId)
            .map(authorsById -> books.stream()
                .collect(Collectors.toMap(
                    b -> b,
                    b -> authorsById.get(b.getAuthorId())
                )));
    }
}
```

### 2. Ручная регистрация через BatchLoaderRegistry

Для большего контроля:

```java
@Configuration
public class DataLoaderConfig {

    @Bean
    public RuntimeWiringConfigurer runtimeWiringConfigurer(
            BatchLoaderRegistry registry) {
        registry.forTypePair(Long.class, Author.class)
            .registerMappedBatchLoader((authorIds, env) ->
                Flux.fromIterable(authorRepository.findAllById(authorIds))
                    .collectMap(Author::getId));
        return wiringBuilder -> {};
    }
}
```

Использование в контроллере:

```java
@SchemaMapping(typeName = "Book")
public CompletableFuture<Author> author(
        Book book,
        DataLoader<Long, Author> authorDataLoader) {
    return authorDataLoader.load(book.getAuthorId());
}
```

**`@BatchMapping` предпочтительнее**, так как Spring сам управляет жизненным циклом `DataLoader` и не требует ручной конфигурации.

---

<a id="q22"></a>

## Q22. Какие угрозы безопасности специфичны для GraphQL?

```graphql
# Учебная схема
type Query { user(id: ID!): User }
type User { name: String!, friends: [User!]! }

# Запрос к этой схеме
# Лимит: 4 уровня полей. Корневое поле считается первым уровнем.
query {
  user(id: "1") {
    friends {
      friends {
        friends {
          name
        }
      }
    }
  }
}
```

Корень специфичных для `GraphQL` угроз -- та самая гибкость: клиент сам конструирует запрос произвольной формы и сложности. Даже короткий запрос может потребовать много работы, если резолверы раскрывают большие коллекции. Поэтому защита строится не вокруг URL, а вокруг ограничения формы и стоимости самого запроса.

**1. Глубоко вложенные запросы (Depth Attack):**
В учебном запросе пять уровней полей от `user` до `name`. Документ синтаксически корректен и соответствует схеме. Ограничение глубины отклонит его до вызова резолверов. Цикл в связях типов схемы допускается, а раскрытие фрагментов в документе должно быть конечным.

**2. Широкие запросы (Breadth Attack):**
```graphql
query {
  a: users(first: 2) { name }
  b: users(first: 2) { name }
  c: users(first: 2) { name }
}
```

**3. Интроспекция** позволяет клиенту изучать доступную ему схему. Ограничение интроспекции может сократить раскрытие деталей, а доступ к данным по-прежнему проверяют правила авторизации.

**4. Injection** -- если аргументы не валидируются, возможны SQL/NoSQL injection.

**5. Batching attack** -- множество мутаций (например, попыток входа) в одном запросе.

**Меры защиты:**

| Мера | Описание |
|------|----------|
| Depth limiting | Ограничение максимальной глубины запроса |
| Query complexity | Оценка стоимости запроса по весам полей |
| Rate limiting | Ограничение частоты запросов |
| Persisted queries | Белый список разрешённых запросов |
| Timeout | Ограничение времени выполнения |
| Ограничение интроспекции | По требованиям к раскрытию схемы |
| Валидация входных данных | Для всех аргументов |
| Аутентификация/авторизация | На уровне резолверов |

[GraphQL September 2025: синтаксис фрагментов](https://spec.graphql.org/September2025/#sec-Language.Fragments)

---

<a id="q23"></a>

## Q23. Как ограничить глубину и сложность запросов?

```graphql
# GraphQL Java 22.0. Лимит глубины: 4. Лимит сложности: 200.
# Корневое поле считается первым уровнем.
# Скаляр: 1. Одиночный объект: 2 плюс стоимость дочерних полей.
# Для Query.users: first * (5 плюс стоимость дочерних полей).
# В учебной схеме first обязателен, profile возвращает один объект.
query {
  users(first: 100) {
    name
    profile { displayName }
  }
}
```

Глубина измеряет число вложенных полей. Сложность оценивает работу по выбранной модели стоимости, включая число запрошенных элементов списка. В примере глубина равна 3, а сложность равна `100 × (5 + 1 + 2 + 1) = 900`. Поэтому проходит проверка глубины, а лимит сложности отклоняет операцию до вызова резолверов.

При автоконфигурации GraphQL в Spring Boot 3.3 зарегистрируйте два бина `Instrumentation`. В GraphQL Java 22.0 конструктор `MaxQueryComplexityInstrumentation(200)` по умолчанию добавляет единицу к стоимости дочерних полей. Для расчёта из условия передайте свой `FieldComplexityCalculator`. В учебной схеме `Query.users` объявлен с аргументом `first: Int!`. Допустимый диапазон для него проверяется отдельно или задаётся контрактом схемы.

```java
@Configuration
class GraphQLConfig {
    @Bean
    Instrumentation maxQueryDepthInstrumentation() {
        return new MaxQueryDepthInstrumentation(4);
    }

    @Bean
    Instrumentation maxQueryComplexityInstrumentation() {
        return new MaxQueryComplexityInstrumentation(200, (env, childCost) -> {
            String field = env.getFieldDefinition().getName();
            if ("Query".equals(env.getParentType().getName()) && "users".equals(field)) {
                int first = (Integer) env.getArguments().get("first");
                return first * (5 + childCost);
            }
            return "profile".equals(field) ? 2 + childCost : 1 + childCost;
        });
    }
}
```

Для реальной схемы веса задают по типу и имени поля. Верхняя граница аргументов списков и расчёт без переполнения нужны даже тогда, когда сам запрос укладывается в лимит глубины.

**Директивы `@cost` и `@listSize`** (демандконтроль Apollo Router, а не базовая спецификация языка):
```graphql
type Query {
    users(first: Int): [User!]! @listSize(assumedSize: 50)
}

type User {
    name: String!
    profile: Profile! @cost(weight: 3)  # дорогая операция
}
```

[GraphQL Java 22.0: расчёт сложности](https://github.com/graphql-java/graphql-java/blob/v22.0/src/main/java/graphql/analysis/MaxQueryComplexityInstrumentation.java) · [ограничение глубины](https://github.com/graphql-java/graphql-java/blob/v22.0/src/main/java/graphql/analysis/MaxQueryDepthInstrumentation.java) · [Spring Boot 3.3: регистрация Instrumentation](https://docs.spring.io/spring-boot/3.3/api/java/org/springframework/boot/autoconfigure/graphql/GraphQlAutoConfiguration.html)

---

<a id="q24"></a>

## Q24. Почему кэширование в GraphQL сложнее, чем в REST?

Многие клиенты отправляют разные операции как `POST /graphql`. Обычный HTTP-кэш по методу и URI не видит различий в теле POST, поэтому кэшировать такие ответы на CDN сложнее, чем ресурсные GET.

GraphQL query можно передавать методом GET, если сервер его поддерживает. Сохранённые документы дают короткий идентификатор для адресуемого запроса. При корректных заголовках и ключах это позволяет использовать HTTP-кэш. Также применяют нормализованный клиентский кэш и серверный кэш данных резолверов.

---

<a id="q25"></a>

## Q25. Что такое Persisted Queries?

Persisted document хранит текст операции под идентификатором, обычно хешем. Клиент отправляет короткий ID, сервер находит сохранённый документ и выполняет его.

**Automatic Persisted Queries (APQ)** могут разрешать клиенту дослать полный текст при неизвестном хеше и зарегистрировать его. Это сокращает трафик, но **не является allowlist**. В строгом режиме trusted documents сервер принимает только заранее одобренные операции; именно он ограничивает произвольные запросы. Для HTTP-кэширования используют GET и корректную политику кэша.

---

<a id="q26"></a>

## Q26. Что такое GraphQL Federation?

**`GraphQL Federation`** -- архитектурный подход, который собирает единый `GraphQL` API из нескольких микросервисов, где каждый владеет своей частью общей схемы. Клиент видит один graph, а под капотом шлюз (Router) раскладывает запрос по нужным сервисам (subgraph) и сшивает их ответы. Это даёт распределённую разработку без монолитного «графа на всех».

```mermaid
graph TD
    C[Client] --> GW[GraphQL Gateway<br/>Apollo Router / Supergraph]
    GW --> US[Users Service<br/>User, Profile]
    GW --> PS[Products Service<br/>Product, Category]
    GW --> OS[Orders Service<br/>Order, Payment]

    style GW fill:#f9f,stroke:#333
```

**Ключевые концепции:**

**1. Subgraph** -- отдельный `GraphQL`-сервис со своей частью схемы:
```graphql
# Users Subgraph
type User @key(fields: "id") {
    id: ID!
    name: String!
    email: String!
}
```

**2. Entity** -- тип, который может быть расширен другими subgraph'ами. Директива `@key` определяет уникальный идентификатор:
```graphql
# Orders Subgraph — расширяет User
type User @key(fields: "id") {
    id: ID!
    orders: [Order!]!  # добавляет поле orders к User
}
```

**3. Gateway (Router)** -- точка входа, которая объединяет subgraph'ы в единую схему (supergraph), маршрутизирует запросы и собирает ответы.

**Преимущества:**
- Каждая команда владеет своим subgraph (team ownership)
- Независимый деплой сервисов
- Единый API для клиентов
- Инкрементальная миграция с монолита

---

<a id="q27"></a>

## Q27. Чем Federation отличается от Schema Stitching?

Schema Stitching и Federation объединяют несколько схем в один граф. В типичном stitching шлюз содержит больше логики объединения и делегирования. Federation переносит часть деклараций о владении полями и связях в схемы подграфов; router составляет план обращения к ним.

Это различие в распределении ответственности, а не автоматическая гарантия независимого деплоя. Обоим подходам нужны совместимость схем, наблюдаемость и управление изменениями. Federation удобна, когда команды владеют разными частями общего графа; stitching остаётся возможным для интеграции существующих схем.

---

<a id="q28"></a>

## Q28. Schema-first vs Code-first: в чём разница?

Вопрос сводится к тому, что считать источником правды -- SDL-схему или код. **Schema-first**: сначала пишут схему, потом подгоняют под неё резолверы. **Code-first**: пишут аннотированный код, а схема генерируется из него. `Spring for GraphQL` -- schema-first.

### Schema-first (SDL-first)

Сначала пишется SDL-схема, затем реализуются резолверы:

```graphql
# schema.graphqls -- пишется первым
type Query {
    book(id: ID!): Book
}

type Book {
    id: ID!
    title: String!
    author: Author!
}
```

```java
// Контроллер привязывается к схеме
@Controller
public class BookController {
    @QueryMapping
    public Book book(@Argument Long id) { ... }
}
```

**Плюсы:** схема как контракт, удобно для командной работы, фронтенд может начать работу до реализации бэкенда.
**Минусы:** дублирование (схема + Java-классы), ошибки рассинхронизации.

### Code-first

Схема генерируется из аннотированного Java-кода:

```java
// Схема генерируется автоматически из аннотаций
@GraphQLApi
public class BookApi {
    @Query
    public Book book(@Argument Long id) { ... }
}

@Type
public class Book {
    private Long id;
    private String title;
    private Author author;
}
```

**Плюсы:** единственный источник правды -- код, нет рассинхронизации, IDE-поддержка.
**Минусы:** схема менее читаема для не-Java разработчиков, сложнее использовать как контракт.

| Критерий | Schema-first | Code-first |
|----------|-------------|------------|
| Spring for GraphQL | Да (основной подход) | Нет (нужна SPQR или DGS) |
| Netflix DGS | Да | Да |
| GraphQL SPQR | Нет | Да (основной подход) |
| Команда | Кросс-функциональная | Java-only |

**Spring for GraphQL** использует **schema-first** подход, что считается рекомендуемой практикой.

---

<a id="q29"></a>

## Q29. Как реализовать загрузку файлов в GraphQL?

Спецификация `GraphQL` намеренно не описывает загрузку файлов -- это язык для структурированных данных, а не для бинарных потоков. Поэтому используют один из двух обходных путей: протолкнуть файл прямо через GraphQL-запрос (multipart) или вынести бинарную передачу за пределы GraphQL (signed URL). Второй вариант на практике предпочтительнее.

### 1. Multipart Request (graphql-multipart-request-spec)

```graphql
scalar Upload

type Mutation {
    uploadFile(file: Upload!): FileInfo!
}
```

```java
// Spring for GraphQL не поддерживает Upload из коробки
// Используется с DGS или кастомным скаляром
@MutationMapping
public FileInfo uploadFile(@Argument MultipartFile file) {
    String path = storageService.store(file);
    return new FileInfo(path, file.getOriginalFilename(), file.getSize());
}
```

### 2. Signed URL (рекомендуемый подход)

```graphql
type Mutation {
    createUploadUrl(filename: String!, contentType: String!): UploadUrl!
}

type UploadUrl {
    uploadUrl: String!     # pre-signed URL для PUT
    fileId: String!
}
```

```mermaid
sequenceDiagram
    participant C as Client
    participant G as GraphQL API
    participant S3 as Object Storage

    C->>G: mutation createUploadUrl(filename: "photo.jpg")
    G-->>C: {uploadUrl: "https://s3.../presigned", fileId: "abc"}
    C->>S3: PUT uploadUrl + файл
    S3-->>C: 200 OK
    C->>G: mutation attachFile(fileId: "abc", postId: "1")
    G-->>C: {success: true}
```

**Рекомендация:** используйте signed URL для файлов. `GraphQL` оптимизирован для структурированных данных, а не для бинарных потоков. Подробнее о работе с REST-эндпоинтами для загрузки файлов -- в [вопросах по HTTP & REST](http-rest-interview.md).

---

<a id="q30"></a>

## Q30. Как организовать батчинг запросов?

```text
Клиент запрашивает имя пользователя с ID 1 и заголовки книг.
Операции выполняются независимо. Клиент отправляет один HTTP POST.
На эндпоинте включён HTTP-батчинг. Клиент задаёт operationName для каждой операции.
```

Здесь речь о **батчинге на уровне транспорта** -- клиент кладёт несколько независимых `GraphQL`-операций в один HTTP-запрос (массив операций), а сервер возвращает массив ответов в том же порядке. Это не то же, что `DataLoader`: тот батчит запросы к данным *внутри* выполнения одной операции, а здесь объединяются сами операции, чтобы сэкономить на HTTP round-trips.

```json
[
    {
        "query": "query GetUser { user(id: 1) { name } }",
        "operationName": "GetUser"
    },
    {
        "query": "query GetBooks { books { title } }",
        "operationName": "GetBooks"
    }
]
```

Имя в `operationName` выбирает одноимённую операцию внутри её документа. В показанном контракте батчинга сервер возвращает массив ответов в порядке входных операций:
```json
[
    { "data": { "user": { "name": "Alice" } } },
    { "data": { "books": [{ "title": "GraphQL in Action" }] } }
]
```

**Преимущества:**
- Уменьшение количества HTTP round-trips
- Снижение overhead на установку соединений
- Особенно полезно для мобильных клиентов с высоким latency

**Риски и ограничения:**
- **Безопасность:** злоумышленник может отправить сотни операций в одном запросе (batching attack)
- **Тайм-аут:** одна медленная операция задерживает весь batch -- ответ уходит, только когда готовы все операции
- **Сложность мониторинга:** сложнее отслеживать производительность отдельных операций

**Ограничение для батча.** Проверяйте размер массива до раздачи операций на выполнение. Например, в Apollo Router можно включить такой транспорт и задать верхнюю границу:
```yaml
batching:
  enabled: true
  mode: batch_http_link
  maximum_size: 10
```

**Отдельный способ улучшить время появления первых данных:** `@defer` и `@stream` директивы (экспериментальные), которые позволяют серверу отправлять части ответа по мере готовности, не дожидаясь завершения всех резолверов. Подробнее об оптимизации API-запросов -- в [вопросах по микросервисам](../architecture/microservices-interview.md).

[GraphQL September 2025: выбор операции](https://spec.graphql.org/September2025/#sec-Executing-Requests) · [Apollo Router: формат батча и настройка](https://www.apollographql.com/docs/graphos/routing/performance/query-batching)

---

<a id="q31"></a>

## Q31. Как работают GraphQL Subscriptions и как их реализовать в Spring?

**GraphQL Subscriptions** — третий корневой тип, дающий данные в реальном времени. В отличие от `Query` (один запрос — один ответ), подписка — это долгоживущий поток: клиент один раз подписывается, а сервер шлёт новое сообщение при каждом наступлении события. Резолвер подписки возвращает не значение, а поток (в Spring — реактивный `Flux`).

**Транспорт:** для WebSocket библиотека `graphql-ws` использует подпротокол `graphql-transport-ws`. Устаревшая библиотека `subscriptions-transport-ws` использовала другой подпротокол — `graphql-ws`; эти протоколы несовместимы. Spring for GraphQL поддерживает современный вариант, а также передачу подписок через SSE. Подписка описывает поток результатов и не требует именно двустороннего транспорта. [Spring transports](https://docs.spring.io/spring-graphql/reference/transports.html), [GraphQL over WebSocket Protocol](https://github.com/enisdenjo/graphql-ws/blob/master/PROTOCOL.md).

**Схема:**

```graphql
type Subscription {
    orderStatusChanged(orderId: ID!): OrderStatusEvent!
    newOrderPlaced: Order!
}

type OrderStatusEvent {
    orderId: ID!
    oldStatus: OrderStatus!
    newStatus: OrderStatus!
    timestamp: String!
}
```

**Реализация в Spring for GraphQL:**

```java
@Controller
public class OrderSubscriptionController {

    private final Sinks.Many<OrderStatusEvent> orderEventSink =
        Sinks.many().multicast().onBackpressureBuffer();

    // Resolver для подписки
    @SubscriptionMapping
    public Flux<OrderStatusEvent> orderStatusChanged(@Argument String orderId) {
        return orderEventSink.asFlux()
            .filter(event -> event.orderId().equals(orderId))
            .timeout(Duration.ofMinutes(30));  // ошибка после 30 мин без следующего события
    }

    // Публикация события при изменении статуса заказа
    @EventListener
    public void onOrderStatusChanged(OrderStatusChangedEvent event) {
        orderEventSink.tryEmitNext(new OrderStatusEvent(
            event.orderId(), event.oldStatus(), event.newStatus(),
            Instant.now().toString()
        ));
    }
}
```

**Конфигурация WebSocket в Spring:**

```yaml
spring:
  graphql:
    websocket:
      path: /graphql-ws
      connection-init-timeout: 60s
```

`timeout(Duration)` ограничивает ожидание первого и каждого следующего события, а не общий срок подписки. При регулярных событиях поток может работать дольше 30 минут. В примере результат `tryEmitNext` опущен; в рабочем приложении нужно обработать отказ публикации. [Reactor Flux.timeout](https://projectreactor.io/docs/core/release/api/reactor/core/publisher/Flux.html#timeout-java.time.Duration-).

**Клиентский запрос (библиотека `graphql-ws`, подпротокол `graphql-transport-ws`):**

```javascript
import { createClient } from 'graphql-ws';

const client = createClient({ url: 'ws://localhost:8080/graphql-ws' });

client.subscribe(
  {
    query: `subscription OnOrderStatus($orderId: ID!) {
      orderStatusChanged(orderId: $orderId) {
        oldStatus newStatus timestamp
      }
    }`,
    variables: { orderId: '123' }
  },
  {
    next: (data) => console.log('Status update:', data),
    error: (err) => console.error('Subscription error:', err),
    complete: () => console.log('Subscription complete')
  }
);
```

**Subscription vs SSE vs WebSocket:**

| Критерий | GraphQL Subscription | SSE | WebSocket |
|----------|---------------------|-----|-----------|
| Направление | Поток результатов от сервера; зависит от транспорта | Сервер → клиент | Двунаправленное |
| Типизация | Схема GraphQL | Сам транспорт не задаёт схему | Сам транспорт не задаёт схему |
| Сложность | Средняя | Низкая | Средняя |
| Применение | Real-time UI обновления | Уведомления, feeds | Чат, игры |

---

<a id="q32"></a>

## Q32. Что такое @defer и @stream директивы в GraphQL?

```graphql
# Клиент и сервер поддерживают @defer и @stream.
# В этом сценарии сервер применяет директивы и отдаёт готовые части без ожидания остальных.
# id и status готовы сразу, customer и analytics готовы позже, в разные моменты.
query GetOrder {
  order(id: "123") {
    id
    status

    ... @defer {
      customer {
        name
        email
      }
    }

    ... @defer(label: "analytics") {
      analytics {
        viewCount
        lastViewed
      }
    }
  }
}
```

Экспериментальные директивы `@defer` и `@stream` позволяют доставлять данные частями. `@defer` применяется к фрагменту, а `@stream` применяется к полю списка. Так клиент может начать отображать данные, пока сервер готовит остальную часть ответа.

**`@defer` откладывает фрагмент.** Поля `id` и `status` в данном сценарии доступны для первого ответа. `customer` и `analytics` могут прийти в следующих частях, в том числе вместе. Порядок объявления фрагментов не гарантирует порядок их доставки.

**Пример формата GraphQL Java 22.0 поверх HTTP.** Заголовок ответа для иллюстрации: `Content-Type: multipart/mixed; boundary=graphql`. Здесь отдельный HTTP-обработчик записывает исходный результат и последующие payload как JSON-части. Имена и структура полей в новых редакциях протокола могут отличаться.

```
--graphql
Content-Type: application/json

{"data": {"order": {"id": "123", "status": "SHIPPED"}}, "hasNext": true}

--graphql
Content-Type: application/json

{"incremental": [{"path": ["order"], "data": {"customer": {"name": "Alice", "email": "alice@example.com"}}}], "hasNext": true}

--graphql
Content-Type: application/json

{"incremental": [{"path": ["order"], "label": "analytics", "data": {"analytics": {"viewCount": 42, "lastViewed": "2026-03-01"}}}], "hasNext": false}
--graphql--
```

**`@stream` задаёт инкрементальную доставку элементов списка.** `initialCount` задаёт желаемый размер начальной порции. Сервер может объединять последующие элементы в одну часть.

```graphql
query GetOrders {
  orders @stream(initialCount: 1) {
    id
    status
  }
}
```

**Статус поддержки:**
- `@defer` и `@stream` описаны предложением GraphQL WG. Клиенту и серверу нужна совместимая редакция протокола.
- Пример `@defer` из каталога Spring GraphQL использует Spring Boot 3.3.0, Spring for GraphQL 1.3.0 и экспериментальный API GraphQL Java 22.0. Он явно включает инкрементальное выполнение в контексте и подключает собственный WebFlux-обработчик для `multipart/mixed`.
- Разделение ответа на MIME-части относится к формату тела HTTP. Сам формат не требует HTTP/2.

**Когда полезно:**
- Страница со множеством независимых виджетов (dashboard)
- Длинные списки данных
- Когда часть данных доступна быстро, часть — медленно

[GraphQL WG: предложение Defer and Stream](https://github.com/graphql/graphql-wg/blob/main/rfcs/DeferStream.md) · [пример HTTP-обработчика](https://github.com/felipe-gdr/spring-graphql-defer/blob/main/src/main/java/org/example/springgraphqldefer/ExtendedGraphQlHttpHandler.java) · [версии зависимостей Boot 3.3.0](https://github.com/spring-projects/spring-boot/blob/v3.3.0/spring-boot-project/spring-boot-dependencies/build.gradle)

---

<a id="q33"></a>

## Q33. Как решить проблему N+1 с помощью DataLoader в Spring for GraphQL?

N+1 возникает, если после одного запроса за списком резолвер связанного поля делает отдельный запрос для каждого элемента. В Spring for GraphQL простой случай удобно решить через `@BatchMapping`:

```java
@Controller
class OrderController {
    @BatchMapping(typeName = "Order", field = "customer")
    Map<Order, Customer> customer(List<Order> orders) {
        return customerService.findByOrders(orders);
    }
}
```

Метод получает пакет родительских объектов и возвращает соответствующие значения. `DataLoader` группирует ключи и кэширует повторные загрузки в пределах запроса. Вместо `1 + N` обращений может получиться два, если все связи загрузились одним пакетом; число зависит от батчей и источника данных. При сложной логике можно зарегистрировать DataLoader через `BatchLoaderRegistry`.

---

<a id="q34"></a>

## Q34. Что такое Persisted Queries и зачем они нужны?

В APQ клиент сначала отправляет хеш операции. Если сервер не знает его и поддерживает регистрацию по запросу, клиент досылает полный текст, после чего повторные вызовы используют короткий ID.

Это экономит трафик и при GET может помочь HTTP-кэшу. APQ не запрещает новые операции: полный текст при промахе разрешён. Для allowlist нужны заранее зарегистрированные trusted documents и отказ на неизвестный ID. Spring for GraphQL позволяет подключить `PreparsedDocumentProvider` и реализацию persisted query support через `GraphQlSource.Builder`.

---

<a id="q35"></a>

## Q35. Как масштабировать GraphQL Subscriptions через WebSocket?

**Корень сложности:** обычные запросы stateless — любой запрос идёт на любую ноду. А подписки живут поверх `WebSocket` — это stateful, долгоживущее соединение, привязанное к конкретной ноде. Когда нод несколько, событие, сгенерированное на одной ноде, должно дойти до клиентов, чьи WebSocket-соединения висят на других. Поэтому масштабирование подписок — это в первую очередь задача доставки событий между нодами.

**Проблема горизонтального масштабирования:**

```
Client --WS--> Node1   \
                        > Разные ноды не знают о подписках друг друга
Client --WS--> Node2   /
```

**Решения:**

1. **Sticky sessions** — все WebSocket-соединения клиента попадают на одну ноду (nginx `ip_hash`). Простое решение, но неравномерная нагрузка.

2. **Pub/Sub через Redis** — каждый сервер публикует события в Redis-канал, все серверы подписаны и рассылают нужным клиентам:

```java
// Spring WebSocket + Redis pub/sub
@Service
public class SubscriptionService {
    private final RedisTemplate<String, Object> redisTemplate;

    public Flux<OrderStatus> orderUpdates(String orderId) {
        return Flux.create(sink -> {
            MessageListenerAdapter adapter = new MessageListenerAdapter(
                (MessageListener) (message, pattern) -> {
                    OrderStatus status = deserialize(message.getBody());
                    sink.next(status);
                });
            redisTemplate.execute(connection -> {
                connection.subscribe(adapter, ("order:" + orderId).getBytes());
                return null;
            }, true);
        });
    }
}
```

3. **Dedicated WebSocket Gateway** — специализированный сервис для Subscriptions (например, Hasura, Ably); основной сервис публикует события через Kafka/Redis.

**Рекомендации:**
- Ограничивать количество активных подписок на пользователя
- Реализовать heartbeat (`keep-alive`) для детектирования разорванных соединений
- Мониторить активные WebSocket-соединения и память
- Рассмотреть SSE как более простую альтернативу для односторонних обновлений

---

<a id="q36"></a>

## Q36. Чем Schema Stitching отличается от Federation и почему Federation предпочтительнее?

Schema Stitching обычно централизует правила объединения в шлюзе. В Federation подграфы публикуют сведения о сущностях и полях, а router использует собранную supergraph-схему и планирует выполнение запросов.

В обоих подходах изменения схем нужно согласовывать и проверять. Публикация подграфа не гарантирует автоматической регистрации и независимого деплоя: это зависит от платформы и процесса доставки. Federation может уменьшить ручную логику шлюза, если команды владеют своими подграфами.

---

<a id="q37"></a>

## Q37. Как реализовать rate limiting в GraphQL через ограничение сложности запроса?

Один GraphQL-запрос может быть дешевле или намного дороже другого. Поэтому частотный лимит на endpoint дополняют оценкой стоимости операции до выполнения: учитывают глубину, ширину, веса полей и аргументы размера списков.

Для списка `first: 1000` стоимость обычно выше, чем для `first: 10`. Отдельно ограничивают размер страниц, время выполнения и число запросов на пользователя или ключ. Оценка приблизительна, поэтому её сверяют с реальной нагрузкой.

---

<a id="q38"></a>

## Q38. Как устроена обработка ошибок в GraphQL: partial responses и поле errors?

```graphql
# Фрагмент схемы
type Query { user(id: ID!): User }
type User { id: ID!, name: String!, orders: [Order!] }
type Order { id: ID! }

# user существует. id и name загружаются успешно.
# Резолвер User.orders выбрасывает исключение.
query {
  user(id: "1") {
    id
    name
    orders { id }
  }
}
```

Результат выполнения GraphQL может содержать одновременно `data` и `errors`. При ошибке до исполнения спецификация предписывает вернуть `errors` без поля `data`. HTTP-статус зависит от транспорта, вида ошибки и медиатипа.

**Структура ответа с ошибкой:**

```json
{
  "data": {
    "user": {
      "id": "1",
      "name": "Alice",
      "orders": null
    }
  },
  "errors": [
    {
      "message": "Failed to load orders",
      "locations": [{"line": 12, "column": 5}],
      "path": ["user", "orders"],
      "extensions": {
        "code": "SERVICE_UNAVAILABLE",
        "classification": "DataFetchingException"
      }
    }
  ]
}
```

**Частичный ответ.** В условии список `orders: [Order!]` допускает `null`, поэтому ошибка оставляет `data.user.orders = null`, а `id` и `name` сохраняются. Для `orders: [Order!]!` ошибка распространилась бы до ближайшего nullable-родителя, в этой схеме до `user`. Если распространение достигает корня, результат выполнения содержит `data: null`. Путь ошибки указывает её исходное поле.

**Типы ошибок в GraphQL:**

| Тип | Когда | Поведение |
|-----|-------|-----------|
| Syntax error | Документ не разбирается | `errors`, поле `data` отсутствует |
| Validation error | Документ не соответствует схеме | `errors`, поле `data` отсутствует |
| Resolver error | Сбой при выполнении | `errors` и `data`. Значение зависит от nullability, вплоть до `data: null` |
| Network error | Сбой соединения или таймаут | HTTP-ответ может отсутствовать |

**Обработка в Spring for GraphQL:**

```java
@Component
public class CustomExceptionResolver implements DataFetcherExceptionResolver {

    @Override
    public Mono<List<GraphQLError>> resolveException(Throwable ex,
            DataFetchingEnvironment env) {
        if (ex instanceof NotFoundException e) {
            GraphQLError error = GraphqlErrorBuilder.newError(env)
                .message(e.getMessage())
                .errorType(ErrorType.NOT_FOUND)
                .extensions(Map.of("code", "NOT_FOUND"))
                .build();
            return Mono.just(List.of(error));
        }
        // Для неизвестных исключений — скрыть детали от клиента
        GraphQLError error = GraphqlErrorBuilder.newError(env)
            .message("Internal error")
            .errorType(ErrorType.INTERNAL_ERROR)
            .build();
        return Mono.just(List.of(error));
    }
}
```

**Рекомендации:**
- Никогда не пробрасывать стектрейс в поле `message` в проде -- это утечка внутренностей; наружу отдавать обобщённое сообщение
- Использовать `extensions.code` для машиночитаемых кодов ошибок: клиент должен реагировать на код, а не парсить текст `message`
- Не злоупотреблять частичными ответами -- если поле критично для экрана, надёжнее пробросить ошибку выше, чем оставить клиента с тихим `null`

[GraphQL September 2025: структура ответа](https://spec.graphql.org/September2025/#sec-Response) · [Spring for GraphQL: HTTP-транспорт](https://docs.spring.io/spring-graphql/reference/transports.html#server-transports.http)

---

<a id="q39"></a>

## Q39. Как работает Apollo Federation 2 и что такое subgraph schemas?

Apollo Federation 2 собирает supergraph из схем подграфов. Директивы, включая `@key`, `@shareable` и `@external`, помогают выразить сущности, общие поля и зависимости. Композиция проверяет совместимость схем.

Router строит план для конкретной операции: зависимые обращения выполняются последовательно, независимые могут идти параллельно. Нельзя обещать параллельность для любого запроса или считать, что само наличие registry гарантирует успешную совместимую выкатку.

---

<a id="q40"></a>

## Q40. GraphQL vs REST vs gRPC: когда что выбирать?

Коротко: эти три подхода занимают разные ниши. REST-подход удобен для ресурсных HTTP API, `GraphQL` -- для выборок с разными формами данных, `gRPC` -- для типизированных вызовов и потоков между сервисами. Их часто не противопоставляют, а комбинируют: внешний слой на `GraphQL`/`REST`, внутри -- `gRPC`.

**Сравнительная таблица:**

| Критерий | REST | GraphQL | gRPC |
|----------|------|---------|------|
| Клиент | Браузер, мобильный, сторонний | Браузер, мобильный (множество клиентов) | Backend-to-backend |
| Формат | JSON/XML | JSON | Protobuf (бинарный) |
| Контракт | OpenAPI (опционально) | Schema (SDL) | `.proto` (обязательный) |
| Streaming | Ограниченный (SSE) | Subscriptions (WebSocket) | Нативный (4 типа) |
| Кэширование | Простое (HTTP-кэш) | Сложное (APQ, CDN) | Нет нативного |
| Типизация | Нет стандарта | Строгая | Строгая |
| Производительность | Средняя | Средняя | Высокая |
| Браузерная поддержка | Отличная | Отличная | gRPC-Web (через proxy) |
| Learning curve | Низкий | Средний | Средний |

**Когда выбирать REST:**
- Публичный API для сторонних разработчиков
- Простые CRUD-операции
- Необходимо HTTP-кэширование из коробки
- Нет строгих требований к производительности

**Когда выбирать GraphQL:**
- Разнородные клиенты с разными потребностями в данных (мобильный vs веб)
- Сложный граф данных с множеством связей
- BFF (Backend for Frontend) — один API для нескольких клиентов
- Нужна гибкость: клиент сам решает, какие поля запрашивать

**Когда выбирать gRPC:**
- Высоконагруженное межсервисное взаимодействие внутри кластера
- Streaming данных (телеметрия, события)
- Строгий контракт и генерация кода обязательны
- Latency критична (protobuf на 5-10x компактнее JSON)

**Гибридный подход (рекомендуемый):**

```
Mobile/Web Client → GraphQL API → (внутри) gRPC → Microservices
External Partners → REST API  → (внутри) gRPC → Microservices
```

GraphQL или REST — на внешнем слое (developer experience), gRPC — внутри инфраструктуры (производительность).

---

## See also

- [HTTP и REST](http-rest-interview.md) — сравнение REST и GraphQL: когда использовать каждый подход, over-fetching vs under-fetching, версионирование
- [gRPC](grpc-interview.md) — альтернатива GraphQL для высокопроизводительного межсервисного взаимодействия с типизированными контрактами
- [Микросервисная архитектура](../architecture/microservices-interview.md) — GraphQL Federation как способ объединить несколько GraphQL-сервисов за одним endpoint
- [API Gateway](../architecture/api-gateway-interview.md) — GraphQL-слой часто размещается за Gateway: аутентификация, rate limiting, маршрутизация
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — интеграция Spring for GraphQL: аннотации `@QueryMapping`, `@MutationMapping`, контроллеры и DataLoader
- [API Design Best Practices](api-design-best-practices-interview.md)
- [API Versioning](api-versioning-interview.md)
- [OpenAPI / Swagger](openapi-swagger-interview.md)
- [Richardson Maturity Model (REST)](rest-maturity-interview.md)
- [Шпаргалка: GraphQL для Java](../../development/api/graphql/graphql.md) — теория
