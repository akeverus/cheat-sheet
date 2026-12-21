---
title: "Вопросы на собеседовании: Neo4j"
description: "Neo4j: graph database, nodes, relationships, properties, Cypher query language, индексы, traversal, графовые алгоритмы (PageRank, shortest path), GDS library, applications"
tags:
  - interview
  - databases
  - neo4j-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Neo4j"
  - "Neo4j interview"
  - "Neo4j собеседование"
prerequisites:
  - "[[neo4j-basics]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `Neo4j`

Neo4j хранит данные в виде property graph и использует Cypher для сопоставления паттернов. Примеры ориентированы на Neo4j 5.26 и Cypher 5. Для аналитики над проекциями используется совместимая библиотека GDS 2.13.2. При сравнении редакций и других языков версия и границы указаны в вопросе.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Neo4j Documentation](https://neo4j.com/docs/)
- [Cypher Manual](https://neo4j.com/docs/cypher-manual/)
- [Graph Algorithms Book](https://www.oreilly.com/library/view/graph-algorithms/9781492047674/)
- [Neo4j Graph Data Science (GDS)](https://neo4j.com/docs/graph-data-science/)
- [GraphAcademy by Neo4j](https://graphacademy.neo4j.com/)
- [openCypher Specification](https://opencypher.org/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое graph database?](#q1--что-такое-graph-database)
- [Q2. (!) Когда graph DB лучше реляционной?](#q2--когда-graph-db-лучше-реляционной)
- [Q3. Что такое property graph model?](#q3-что-такое-property-graph-model)
- [Q4. Что такое native graph storage?](#q4-что-такое-native-graph-storage)

**Data model**
- [Q5. (!) Что такое nodes, relationships, properties?](#q5--что-такое-nodes-relationships-properties)
- [Q6. Labels на nodes?](#q6-labels-на-nodes)
- [Q7. Как устроено направление relationships?](#q7-как-устроено-направление-relationships)

**Cypher**
- [Q8. (!) Что такое Cypher?](#q8--что-такое-cypher)
- [Q9. (!) Что делают MATCH, WHERE, RETURN?](#q9--что-делают-match-where-return)
- [Q10. (!) Как устроен синтаксис pattern matching (`(a)-[r]->(b)`)?](#q10--как-устроен-синтаксис-pattern-matching-a-r-b)
- [Q11. Чем отличаются CREATE, MERGE, SET, DELETE?](#q11-чем-отличаются-create-merge-set-delete)
- [Q12. Что такое variable-length paths?](#q12-что-такое-variable-length-paths)
- [Q13. Зачем нужен WITH (chaining queries)?](#q13-зачем-нужен-with-chaining-queries)

**Indexes и constraints**
- [Q14. (!) Индексы в Neo4j?](#q14--индексы-в-neo4j)
- [Q15. Какие бывают constraints (UNIQUE, NOT NULL)?](#q15-какие-бывают-constraints-unique-not-null)
- [Q16. Что такое full-text search index?](#q16-что-такое-full-text-search-index)

**Performance**
- [Q17. (!) Как читать query plan через EXPLAIN и PROFILE?](#q17--как-читать-query-plan-через-explain-и-profile)
- [Q18. (!) Index-free adjacency — что это?](#q18--index-free-adjacency--что-это)
- [Q19. Anchor patterns в Cypher?](#q19-anchor-patterns-в-cypher)

**Графовые алгоритмы**
- [Q20. (!) Что такое библиотека Graph Data Science (GDS)?](#q20--что-такое-библиотека-graph-data-science-gds)
- [Q21. Какие есть алгоритмы поиска кратчайшего пути?](#q21-какие-есть-алгоритмы-поиска-кратчайшего-пути)
- [Q22. Что такое PageRank и меры centrality?](#q22-что-такое-pagerank-и-меры-centrality)
- [Q23. Как работает community detection (Louvain, Leiden)?](#q23-как-работает-community-detection-louvain-leiden)

**Applications**
- [Q24. (!) Как графы помогают в social networks (friends-of-friends)?](#q24--как-графы-помогают-в-social-networks-friends-of-friends)
- [Q25. (!) Как построить recommendations engine на графе?](#q25--как-построить-recommendations-engine-на-графе)
- [Q26. Как графы применяют для fraud detection?](#q26-как-графы-применяют-для-fraud-detection)
- [Q27. Что такое knowledge graphs?](#q27-что-такое-knowledge-graphs)

**Production**
- [Q28. (!) Какие есть редакции Neo4j (Community vs Enterprise vs Aura)?](#q28--какие-есть-редакции-neo4j-community-vs-enterprise-vs-aura)
- [Q29. Как устроен Causal Cluster (репликация)?](#q29-как-устроен-causal-cluster-репликация)
- [Q30. (!) Альтернативы Neo4j?](#q30--альтернативы-neo4j)

## Q1. (!) Что такое graph database?

```text
Neo4j 5.26. В каталоге Alice и Bob представлены как Person, товар «Чай» как Product.
Запись Alice → Bob имеет тип FOLLOWS, запись Alice → «Чай» имеет тип LIKES.
У каждой связи можно запросить собственное свойство createdAt.
```

Графовая БД хранит и запрашивает данные как граф. В модели Neo4j узлы представляют сущности, связи являются самостоятельными элементами с типом, направлением и свойствами. Можно начать с известного узла и сопоставить паттерн его окрестности или путь между узлами.

Где связи входят в саму задачу: подписки и рекомендации, графы знаний, топология, полномочия, расследование подозрительных операций. Графы также можно моделировать реляционными таблицами. Выбор реализации зависит от запросов, ограничений, данных и эксплуатации.

## Q2. (!) Когда graph DB лучше реляционной?

```text
Нагрузка A: от пользователя с уникальным ID часто ищут достижимых по FRIEND за 1–5 шагов.
Нагрузка B: считают суммы продаж по дате и категории по большой плоской таблице.
Обе СУБД дают нужные транзакции, а подходящие индексы можно создать в каждой.
Поисковые запросы сравнивают на одинаковых данных и с одинаковой семантикой результата.
```

Частый обход с переменной глубиной и сопоставление структур, например циклов, делают графовую модель естественной для A. Для B часто проще реляционная модель и подходящий план агрегации. Само число JOIN не предсказывает производительность. Neo4j поддерживает ACID-транзакции, поэтому требование ACID само по себе здесь не различает варианты.

В Neo4j 5.26, если `userId` на `User` уникален, запрос ищет конечных участников по направленным путям длиной 1–5, по одному результату на ID. При наличии циклов результат может включать исходный узел.

```cypher
MATCH (u:User {userId: $userId})-[:FRIEND*1..5]->(v:User)
RETURN DISTINCT v.userId
```

В SQL ту же задачу можно выразить рекурсивным CTE с границей глубины и правилом уникальности рёбер на пути, если нужно точно повторить семантику примера. На результат сравнения влияют ветвление, селективность входа, объём результата, индексы, кэш и план. Для ровно трёх шагов возможна цепочка JOIN. Например, если `users.id` и `friendships.id` уникальны, а `src_id` и `dst_id` ссылаются на пользователей, следующий запрос соответствует направленному паттерну `[:FRIEND*3]` с уникальностью связей на пути.

```sql
SELECT DISTINCT v.id
FROM users u
JOIN friendships r1 ON r1.src_id = u.id
JOIN friendships r2 ON r2.src_id = r1.dst_id AND r2.id <> r1.id
JOIN friendships r3 ON r3.src_id = r2.dst_id AND r3.id NOT IN (r1.id, r2.id)
JOIN users v ON v.id = r3.dst_id
WHERE u.id = :userId;
```

## Q3. Что такое property graph model?

```cypher
// Neo4j 5.26, пустой учебный граф. Рассмотрите элементы, создаваемые этим запросом.
CREATE (:Person:Customer {name: 'Alice', age: 30})
       -[:KNOWS {since: 2020}]->(:Person {name: 'Bob'})
```

Это property graph. Узлы несут метки и свойства, связи имеют ровно один тип, направление и свои свойства. `since` относится к конкретному знакомству. Alice имеет две метки, Bob одну. Создаются два узла и одна связь. У пары узлов могут быть несколько отдельных связей одного типа.

В RDF основной элемент представления фактов состоит из subject, predicate и object. Метаданные утверждения моделируют средствами выбранной RDF-модели, например через отдельный ресурс утверждения. SPARQL запрашивает RDF, Cypher работает с property graph. См. [RDF 1.1 Concepts](https://www.w3.org/TR/rdf11-concepts/).

## Q4. Что такое native graph storage?

```text
В Neo4j 5.26 уже найден узел Alice. Запросу нужны исходящие связи KNOWS и их конечные узлы.
Сравните этап расширения от Alice с первоначальным поиском Alice по свойству email.
В окрестности Alice могут быть тысячи связей. Граф может превышать размер page cache.
```

Физическая организация Neo4j рассчитана на хранение узлов и связей с доступом к локальной смежности. При расширении от известного узла движок читает подходящие ему связи и их конечные точки без отдельного глобального поиска по свойству соседа для каждой связи. Такой принцип называют index-free adjacency.

Форматы хранилища отличаются. Для ответа достаточно знать, что движку доступна локальная смежность. Модель «у каждого узла лежит массив указателей на все узлы-соседи» слишком буквально описывает физическую раскладку. Стоимость поиска начального узла и суммарная работа обхода зависят от запроса, степени узлов, числа кандидатов и попаданий в page cache. См. [форматы хранилища Neo4j](https://neo4j.com/docs/operations-manual/current/database-internals/store-formats/).

## Q5. (!) Что такое nodes, relationships, properties?

```cypher
// Neo4j 5.26, пустая база.
CREATE (alice:Person {name: 'Alice', age: 30})
CREATE (bob:Person {name: 'Bob', age: 25})
CREATE (alice)-[:FRIEND_OF {since: 2020}]->(bob)
```

`alice` и `bob` привязаны к разным узлам. `Person` является меткой. `FRIEND_OF` является типом направленной связи с началом в Alice и концом в Bob. `name` и `age` находятся на узлах, а `since` на связи.

У узла может быть ноль или больше меток. Связь имеет ровно один тип и две конечные точки, которые могут совпадать. У узлов и связей бывает ноль или больше свойств. Среди допустимых сохраняемых значений есть строки, числа, логические, пространственные и временные значения, а также однородные списки простых значений без `null`. Произвольную карту в свойство записать нельзя. См. [типы значений Cypher](https://neo4j.com/docs/cypher-manual/5/values-and-types/property-structural-constructed/).

## Q6. Labels на nodes?

```cypher
// Все данные Neo4j 5.26: (:Person:Customer {name:'Alice'}), (:Person {name:'Bob'}).
MATCH (n:Person:Customer)
RETURN n.name AS name
```

Метки группируют узлы и участвуют в сопоставлении. В примере условия по двум меткам должны выполниться на одном узле, поэтому возвращается только Alice. `MATCH (n:Person) RETURN n.name` вернёт оба имени, `MATCH (n:Customer) RETURN n.name` только Alice. Порядок без `ORDER BY` не задан. Дублировать узел для второй категории не нужно.

RANGE-индекс `CREATE INDEX FOR (p:Person) ON (p.name)` покрывает свойство узлов `Person`. Token lookup index служит поиску по самим меткам узлов или типам связей. При запросе с двумя метками планировщик выбирает способ входа и проверяет оставшиеся условия.

## Q7. Как устроено направление relationships?

```cypher
// Neo4j 5.26. Весь граф: (:Person {name:'Alice'})-[:KNOWS]->(:Person {name:'Bob'}).
// Сравните три независимых запроса, где фиксируется один и тот же узел Bob.
MATCH (b:Person {name:'Bob'})-[:KNOWS]->(p) RETURN p.name;
MATCH (b:Person {name:'Bob'})<-[:KNOWS]-(p) RETURN p.name;
MATCH (b:Person {name:'Bob'})-[:KNOWS]-(p) RETURN p.name;
```

У сохранённой связи есть начало и конец. Первому паттерну нужны исходящие связи Bob, поэтому строк нет. Второй читает входящие и возвращает Alice. Третий допускает оба направления и также возвращает Alice. Он не создаёт обратного ребра. При двух свободных концах ненаправленный паттерн может сопоставить одну связь в обеих ориентациях.

Взаимную дружбу можно хранить одной связью и читать без стрелки при согласованной модели записи. Относительная стоимость обхода зависит от подходящих связей и плана.

## Q8. (!) Что такое Cypher?

```cypher
// Neo4j 5.26. У Alice исходящие FRIEND_OF к Bob (25) и к Carol (32).
// Все трое имеют метку Person, в графе других узлов и связей нет.
MATCH (alice:Person {name: 'Alice'})-[:FRIEND_OF]->(friend)
WHERE friend.age > 25
RETURN friend.name AS name, friend.age AS age
ORDER BY age DESC
LIMIT 10
```

Cypher является декларативным языком запросов к графу. Паттерн задаёт структуру и направление, `WHERE` ограничивает совпадения, `RETURN` формирует результат, а планировщик выбирает физические операторы. Здесь выходит одна строка `('Carol', 32)`. Аналогии с `FROM`/`JOIN`, `WHERE` и `SELECT` помогают читать запрос, но Cypher описывает рёбра и пути непосредственно в паттерне.

openCypher публикует спецификацию и средства проверки языка. Диалект Neo4j развивается и включает собственные возможности. GQL опубликован как отдельный стандарт ISO/IEC 39075:2024.

## Q9. (!) Что делают MATCH, WHERE, RETURN?

```cypher
// Neo4j 5.26. Узлы :Person с (name, age): Alice(31), Bob(29), Carol(35).
// Единственная связь KNOWS направлена от Alice к Bob.
MATCH (a:Person)
WHERE a.age > 30
OPTIONAL MATCH (a)-[:KNOWS]->(b:Person)
RETURN a.name AS person, b.name AS friend
ORDER BY person
```

`MATCH` привязывает переменные по паттерну. `WHERE` относится к предшествующему `MATCH`, а `RETURN` выбирает выходные значения. Здесь Alice и Carol проходят фильтр по возрасту. Для Alice находится Bob, для Carol `OPTIONAL MATCH` сохраняет строку и подставляет `null` вместо отсутствующего `b`. Результат: `('Alice','Bob')`, `('Carol',null)`.

Обычный второй `MATCH` отбросил бы строку Carol. Предикат при `OPTIONAL MATCH` участвует в поиске необязательного совпадения. Фильтрация через `WITH ... WHERE` уже после сопоставления также умеет убрать строки, дополненные `null`.

## Q10. (!) Как устроен синтаксис pattern matching (`(a)-[r]->(b)`)?

```cypher
// Neo4j 5.26. Alice, Bob, Carol имеют метку Person, имена уникальны.
// KNOWS: Alice → Bob (since: 2020), Bob → Carol (since: 2022), Carol → Alice (since: 2023).
MATCH (a:Person {name:'Alice'})-[r:KNOWS]->(b:Person)-[:KNOWS]->(c:Person)
WHERE a <> c
RETURN b.name AS intermediary, c.name AS destination, r.since AS since
```

Круглые скобки описывают узлы, квадратные связи, `:Person` ограничивает метку, `:KNOWS` ограничивает тип связи. Стрелка требует указанного направления. Фильтр свойств в узле и `WHERE a <> c` задают дополнительные условия. Выход: `('Bob','Carol',2020)`. Переменная `r` привязана к первой связи, поэтому `r.since` не берётся со второй.

Для направленного треугольника можно замкнуть паттерн на ту же переменную и потребовать попарно разные узлы.

```cypher
MATCH (a)-[:KNOWS]->(b)-[:KNOWS]->(c)-[:KNOWS]->(a)
WHERE a <> b AND b <> c AND a <> c
RETURN a, b, c
```

На трёх указанных узлах незакреплённый `a` даёт три поворота одного треугольника. Если нужны уникальные треугольники, задайте правило канонического начала.

## Q11. Чем отличаются CREATE, MERGE, SET, DELETE?

```cypher
// Neo4j 5.26. В графе одна Person с id='a', age=30, одна Person с id='b'
// и связь KNOWS от a к b. На Person.id действует UNIQUE.
// A–D выполняются по отдельности, каждый на исходном графе.
// A
CREATE (:Person {id:'a', age:31});
// B
MERGE (a:Person {id:'a'}) SET a.age = 31;
// C
MATCH (a:Person {id:'a'}) DELETE a;
// D
MATCH (a:Person {id:'a'}) DETACH DELETE a;
```

A пытается создать новый узел и нарушает уникальность. B сопоставляет существующий узел, а `SET` меняет возраст до 31. C завершится ошибкой из-за существующей связи. D удаляет узел `a` вместе со связью, оставляя узел `b`.

`MERGE` работает по целому паттерну. Для создания связи между известными сущностями сначала свяжите обе переменные через `MATCH` или отдельные `MERGE`, потом примените `MERGE` к связи. `ON CREATE SET` и `ON MATCH SET` дают разное обновление для двух исходов. Для уникальности сущностей при конкурентных операциях нужна поддержка схемы, а не один лишь `MERGE`. См. [Cypher MERGE](https://neo4j.com/docs/cypher-manual/5/clauses/merge/).

## Q12. Что такое variable-length paths?

```cypher
// Neo4j 5.26. В графе :Person с уникальными именами A, B и C.
// Только три связи KNOWS: A → B, B → A, B → C.
MATCH p = (a:Person {name:'A'})-[:KNOWS*1..3]->(b)
RETURN b.name AS name, length(p) AS hops
ORDER BY hops, name
```

`*1..3` допускает от 1 до 3 рёбер, `*4` задаёт ровно 4, `*` снимает явную верхнюю границу при минимуме 1. В одном совпадении паттерна Cypher 5 запрещает повтор той же связи. Узлы могут повторяться. Результат примера: `(B,1)`, `(A,2)`, `(C,2)`. Путь `A→B→A→B` повторяет первую связь и не проходит правило.

Запрос строит совпадения путей, поэтому число результатов может быстро расти даже в конечном графе. Для списка уникальных конечных узлов нужна соответствующая проекция с `DISTINCT`, а для путей по числу шагов есть `shortestPath`, `allShortestPaths` и селекторы путей Cypher 5.26. Ограничение длины и предикаты на расширении помогают ограничить поиск. См. [переменная длина пути](https://neo4j.com/docs/cypher-manual/5/patterns/variable-length-paths/).

## Q13. Зачем нужен WITH (chaining queries)?

```cypher
// Neo4j 5.26. Alice, Bob и Carol имеют метку Person.
// Единственные KNOWS: Alice → Bob, Alice → Carol, Bob → Carol.
MATCH (p:Person)-[:KNOWS]->(f:Person)
WITH p, count(DISTINCT f) AS friendCount
WHERE friendCount > 1
MATCH (p)-[:KNOWS]->(candidate:Person)
RETURN p.name AS person, candidate.name AS candidate, friendCount
ORDER BY candidate
```

`WITH` передаёт промежуточные строки и задаёт область видимости переменных. Здесь остаются `p` и `friendCount`. Агрегат группируется по `p`, после фильтра остаётся Alice с двумя знакомыми. Второй `MATCH` расширяет эту строку до двух, с Bob и Carol. Переменная `f` не доступна в следующем `MATCH` или `RETURN`, если её не передать.

`WITH` также используют для переименования, вычисления выражений, удаления дублей, сортировки и ограничения данных перед последующим сопоставлением. См. [Cypher WITH](https://neo4j.com/docs/cypher-manual/5/clauses/with/).

## Q14. (!) Индексы в Neo4j?

```cypher
// Neo4j 5.26. На Person работают обычные lookup indexes, индексов свойств пока нет.
// email хранится строкой и очень селективен. A и B: DDL; C: запрос после ONLINE.
CREATE INDEX person_email FOR (p:Person) ON (p.email);
CREATE RANGE INDEX person_name FOR (p:Person) ON (p.firstName, p.lastName);
MATCH (p:Person)-[:KNOWS]->(friend) WHERE p.email = $email RETURN friend;
```

`CREATE INDEX` создаёт RANGE-индекс по умолчанию. A индексирует одно свойство, B создаёт составной индекс. Для C первый индекс даёт планировщику возможность точечного входа по `Person.email`. Без пригодного индекса свойств возможен поиск узлов по метке с проверкой email, а при его наличии выбранный оператор всё равно надо проверить планом. Индекс может помочь поиску нескольких частей паттерна, например связей по их свойствам. Он не нужен для самого перехода по уже известной связи.

RANGE поддерживает многие сравнения, TEXT оптимизирован для строковых предикатов вроде `CONTAINS` и `ENDS WITH`, POINT для пространственных. LOOKUP ищет по метке или типу связи. FULLTEXT и VECTOR являются отдельными видами индекса. В 5.26 тип и состояние смотрят через `SHOW INDEXES`, удаляют именованный индекс через `DROP INDEX person_email`. См. [индексы Cypher](https://neo4j.com/docs/cypher-manual/5/indexes/performance-indexes/).

## Q15. Какие бывают constraints (UNIQUE, NOT NULL)?

```cypher
// Neo4j 5.26 Community, пустая база без ранее созданных индексов свойств.
// Выполнена следующая команда:
CREATE CONSTRAINT person_name_pair
FOR (p:Person) REQUIRE (p.firstName, p.lastName) IS UNIQUE;
// Затем из исходного состояния с этой схемой создают по два Person:
// A: ('Alice','Lee') и ('Alice','Lee'); B: ('Alice', без lastName) дважды.
// Других ограничений нет; рассматривайте A и B как отдельные транзакции.
```

Составная уникальность доступна в Community. A нарушает её, B проходит, поскольку у узлов нет полного набора ограничиваемых свойств. Обычный `IS UNIQUE` тоже не требует наличия свойства. Индекс создаётся автоматически для uniqueness и key constraints. Проверки существования и типа не создают backing index сами по себе.

В Neo4j 5.26 `REQUIRE p.name IS NOT NULL`, тип `REQUIRE p.age IS :: INTEGER` и ключ `REQUIRE (p.firstName, p.lastName) IS NODE KEY` относятся к Enterprise. Тип ограничивает присутствующее значение, ключ требует и наличия, и уникальности. Добавление ограничения проверяет текущие данные. Существующий отдельный RANGE-индекс на той же метке и наборе свойств нужно удалить до создания соответствующего uniqueness constraint. См. [синтаксис и backing indexes](https://neo4j.com/docs/cypher-manual/5/constraints/create-constraints/).

## Q16. Что такое full-text search index?

```cypher
// Neo4j 5.26. article_search уже ONLINE, настройки Lucene по умолчанию.
// Две Article: title='Neo4j guide', content='Cypher queries';
// title='Other guide', content='Relational tables'. После индексации записей не было.
CALL db.index.fulltext.queryNodes('article_search', 'cypher')
YIELD node, score
RETURN node.title AS title, score
ORDER BY score DESC
```

Lucene-анализатор разбивает текст на токены. Этот запрос находит `Neo4j guide` по слову из `content` и отдаёт оценку релевантности. Точное значение `score` зависит от корпуса и анализатора. `MATCH` с равенством свойства задаёт другое условие. Планировщик Cypher в 5.26 не подставляет full-text индекс автоматически вместо предиката, поиск вызывают явно.

```cypher
CREATE FULLTEXT INDEX article_search
FOR (n:Article) ON EACH [n.title, n.content]
```

В full-text индексе можно указать несколько меток или типов и несколько свойств. Проверяйте `ONLINE` перед поиском, а при `fulltext.eventually_consistent: true` учитывайте задержку видимости изменений. Для фасетов и специализированного ранжирования бывает оправдан отдельный поиск в OpenSearch или Elasticsearch. См. [Neo4j full-text indexes](https://neo4j.com/docs/cypher-manual/5/indexes/search-indexes/full-text-indexes/).

## Q17. (!) Как читать query plan через EXPLAIN и PROFILE?

```cypher
// Neo4j 5.26. Оба префикса применяют по отдельности к одному запросу чтения.
// Данные, индексы и параметры между прогонами одинаковы.
EXPLAIN MATCH (a:Person {email:$email})-[:KNOWS]->(b) RETURN b;
PROFILE MATCH (a:Person {email:$email})-[:KNOWS]->(b) RETURN b;
```

`EXPLAIN` планирует запрос без его выполнения. `PROFILE` выполняет запрос и дополняет план фактическими счётчиками, включая `Rows` и `DB Hits` у подходящих операторов. Если запрос пишет данные, `PROFILE` также выполняет запись в рамках транзакции.

При чтении плана сравнивают `Estimated Rows` и `Rows`, ищут расширения с большим числом строк, фильтры и дорогие операции. `DB Hits` описывает логические обращения движка к данным, а не число физических чтений диска или миллисекунды. Для широкого запроса `NodeByLabelScan` может быть разумным. Если `NodeIndexSeek` отдал 1 строку, а `Expand(All)` отдал 50, селективный вход уже есть, а прирост числа строк случился на расширении. Эти числа иллюстративны. См. [Understanding query plans](https://neo4j.com/docs/cypher-manual/5/planning-and-tuning/execution-plans/).

## Q18. (!) Index-free adjacency — что это?

```text
Два графа Neo4j 5.26. В обоих узел A уже найден.
Из A по заданному типу и направлению выходит 2 связи в первом графе и 20 000 во втором.
Запрос должен перечислить конечный узел каждой такой связи, без LIMIT и без фильтра по соседу.
Что меняется при выполнении самого обхода, если мы не меняем способ поиска A?
```

Index-free adjacency означает переход от известного узла к его смежным связям и дальше к конечным узлам через структуру графа. Для каждого такого перехода не требуется заново искать соседа по глобальному индексу свойств. При перечислении всех подходящих связей объём результата во втором графе всё равно растёт как минимум пропорционально числу связей. Глубокий обход может перечислять много путей из-за ветвления. Время одного шага тоже зависит от доступа к данным и состояния кэша.

В реляционной модели сходный обход можно выразить соединениями. Его стоимость определяется планом, индексами и числом строк, поэтому универсального сравнения асимптотики только по типу хранилища нет.

## Q19. Anchor patterns в Cypher?

```cypher
// Neo4j 5.26. RANGE-индекс Person.email в ONLINE. $email задан строкой.
// Запросы отличаются размещением одного предиката; остальные условия одинаковы.
EXPLAIN MATCH (a:Person)-[:KNOWS]->(b) WHERE a.email = $email RETURN b;
EXPLAIN MATCH (a:Person {email:$email})-[:KNOWS]->(b) RETURN b;
```

Anchor представляет точку входа в паттерн, например найденный по селективному индексу узел. В обоих запросах планировщик может распознать одно и то же равенство и использовать индекс. Положение предиката и порядок записи узлов в паттерне не диктуют порядок выполнения.

Подходящий индекс по ID или email даёт планировщику дешёвого кандидата для входа. Например, функция над свойством может сделать исходный индекс непригодным для данного предиката. Проверяйте фактический оператор и число строк через план. См. [использование индексов в планах](https://neo4j.com/docs/cypher-manual/5/indexes/performance-indexes/using-indexes/).

## Q20. (!) Что такое библиотека Graph Data Science (GDS)?

```text
Neo4j 5.26 с установленным GDS 2.13.2. Из :Person и направленных KNOWS уже создана
именованная проекция social в каталоге GDS. Затем в БД создан новый узел :Person.
Аналитик хочет получить оценки PageRank по исходной проекции и не менять данные БД.
```

Graph Data Science является отдельной библиотекой процедур Neo4j. Алгоритм работает с проекцией графа в памяти. Проекция не получает изменения из транзакционной базы автоматически. Для расчёта по новой топологии её надо обновить явно, например создать заново. Здесь новый узел не участвует в расчёте.

```cypher
CALL gds.pageRank.stream('social')
YIELD nodeId, score
RETURN gds.util.asNode(nodeId).name AS name, score
ORDER BY score DESC, name
```

`stream` возвращает строки, `mutate` добавляет результаты в именованную проекцию, `write` записывает в БД. Для ряда алгоритмов `stats` возвращает агрегированную статистику. Перед большим расчётом оценивают объём памяти, выбирают модель ориентации и свойств и освобождают проекцию через `gds.graph.drop`, когда анализ закончен. Семейства алгоритмов включают centrality, similarity (Jaccard, Cosine), маршруты, сообщества, прогнозирование связей и эмбеддинги (FastRP, Node2Vec). См. [совместимость версий GDS](https://neo4j.com/docs/graph-data-science/current/installation/supported-neo4j-versions/).

## Q21. Какие есть алгоритмы поиска кратчайшего пути?

```cypher
// Neo4j 5.26, GDS 2.13.2. Три уникальных :City: A, B, C.
// Только ROAD A → C (cost:10), A → B (cost:2), B → C (cost:3).
// Именованная проекция cities включает эти узлы, ROAD в NATURAL и свойство cost.
// Сравните длину в рёбрах и сумму строго положительных cost.
MATCH (a:City {name:'A'}), (c:City {name:'C'})
MATCH p = shortestPath((a)-[:ROAD*]->(c))
RETURN length(p) AS hops, [n IN nodes(p) | n.name] AS route;
MATCH (a:City {name:'A'}), (c:City {name:'C'})
CALL gds.shortestPath.dijkstra.stream('cities', {
  sourceNode: a, targetNodes: [c], relationshipWeightProperty: 'cost'
})
YIELD totalCost, nodeIds
RETURN totalCost, [n IN nodeIds | gds.util.asNode(n).name] AS route;
```

`shortestPath` минимизирует число рёбер. Он выберет `A→C`, один шаг. `allShortestPaths` при той же паре возвращает все пути с минимальным числом шагов. При нескольких путях одинаковой минимальной длины один выбранный путь может зависеть от выполнения.

Dijkstra из GDS минимизирует сумму указанных весов. Здесь `A→B→C` имеет стоимость 5. Нужно включить свойство `cost` в проекцию и передать его как `relationshipWeightProperty`. Пример создания такой проекции: `CALL gds.graph.project('cities', 'City', {ROAD: {orientation: 'NATURAL', properties: 'cost'}})`. A* использует эвристику для поиска маршрута до цели, в Neo4j GDS она географическая. Yen выдаёт до `k` кратчайших путей. См. [GDS Dijkstra Source-Target](https://neo4j.com/docs/graph-data-science/current/algorithms/dijkstra-source-target/) и [Графы](../algorithms/data-structures/graphs-interview.md).

## Q22. Что такое PageRank и меры centrality?

```text
Neo4j 5.26, GDS 2.13.2. Направленная, невзвешенная проекция страниц без параллельных рёбер.
У страниц X и Y по одному входящему ребру. На X ссылается P, на Y ссылается Q.
P имеет одну исходящую ссылку, Q имеет четыре. На рассматриваемой итерации оценки P и Q равны
и положительны. Сравните вклад по этим двум рёбрам при одинаковом dampingFactor > 0.
```

PageRank в таком расчёте распределяет вклад исходной страницы по её исходящим рёбрам и применяет коэффициент затухания. Вклад `P→X` в четыре раза больше вклада `Q→Y`. При равном входящем degree это даёт разный вклад на данном шаге. Сравнение отдельного шага не фиксирует итоговые ранги на произвольной топологии. Взвешенный режим и персонализация меняют расчёт.

Degree считает связи в выбранной ориентации, betweenness измеряет долю кратчайших путей, проходящих через узел, closeness опирается на расстояния до других узлов с учётом соглашения о недостижимых, eigenvector оценивает связность с узлами, которые сами имеют высокие оценки. PageRank добавляет нормировку по исходящим связям и затухание. См. [GDS PageRank](https://neo4j.com/docs/graph-data-science/current/algorithms/page-rank/).

## Q23. Как работает community detection (Louvain, Leiden)?

```text
Neo4j 5.26, GDS 2.13.2. В невзвешенной UNDIRECTED-проекции два треугольника
соединены одним ребром, весь граф связен. Число сообществ заранее не задано.
Нужно выявить плотные группы, а связность каждой выданной группы является требованием.
Сравните WCC, Louvain и Leiden по этому критерию, без предсказания номеров групп.
```

WCC вернёт одну компоненту: мост делает граф связным. Louvain оптимизирует модульность и может выделять плотные части, но имеет известную проблему несвязных сообществ. Leiden включает фазу уточнения, обеспечивающую связность найденных сообществ. Он подходит под требование о связности. Точное разбиение и идентификаторы групп не надо обещать по одной картинке. Они могут зависеть от конфигурации и особенностей запуска. Label Propagation ищет группы через распространение меток, а SCC ищет взаимную достижимость в направленном графе.

На подготовленной проекции `social` результат Louvain можно посмотреть запросом ниже. Сравнивать следует принадлежность узлов группам, а не конкретные номера `communityId`.

```cypher
CALL gds.louvain.stream('social')
YIELD nodeId, communityId
RETURN gds.util.asNode(nodeId).name AS name, communityId
ORDER BY communityId, name
```

См. [GDS Louvain](https://neo4j.com/docs/graph-data-science/current/algorithms/louvain/) и [GDS Leiden](https://neo4j.com/docs/graph-data-science/current/algorithms/leiden/).

## Q24. (!) Как графы помогают в social networks (friends-of-friends)?

```cypher
// Neo4j 5.26. Все узлы :Person, имена уникальны. Дружба взаимна,
// на пару хранится одно ребро в произвольном направлении.
// Все FRIEND: Alice → Bob, Carol → Alice, Bob → Dan, Dan → Carol, Bob → Eve, Bob → Carol.
MATCH (alice:Person {name:'Alice'})-[:FRIEND]-(friend:Person)-[:FRIEND]-(fof:Person)
WHERE fof <> alice AND NOT (alice)-[:FRIEND]-(fof)
RETURN fof.name AS name, count(DISTINCT friend) AS mutualFriends
ORDER BY mutualFriends DESC, name
LIMIT 10
```

У Alice два прямых друга, Bob и Carol. Dan достижим через обоих, Eve через Bob. Прямые друзья и сама Alice исключены. Выход: `(Dan,2)`, `(Eve,1)`. Паттерн без стрелок отражает договорённость о взаимности. `count(DISTINCT friend)` считает разных посредников, а не число совпавших маршрутов. При неуникальных именах группировать надо по идентичности кандидата или его ключу. Вторичная сортировка даёт однозначный порядок при равном счёте.

## Q25. (!) Как построить recommendations engine на графе?

```cypher
// Neo4j 5.26. BOUGHT от User к Product, имена/ID уникальны в своей метке.
// Покупки: u1 → A,B; u2 → A,B,C; u3 → A,C,D. На пару User–Product ровно одно ребро.
// Учитывайте кратность строк и исключайте уже купленное u1.
MATCH (u:User {id:'u1'})-[:BOUGHT]->(p:Product)<-[:BOUGHT]-(other:User)
MATCH (other)-[:BOUGHT]->(rec:Product)
WHERE other <> u AND NOT (u)-[:BOUGHT]->(rec)
RETURN rec.name AS name, count(*) AS frequency, count(DISTINCT other) AS buyerCount
ORDER BY frequency DESC, name
```

Это простой способ получить рекомендации по совместным покупкам. Для C есть три совпадения: два общих товара с u2 и один с u3. Для D одно совпадение, через u3. Результат: `(C,3,2)`, `(D,1,1)`. `count(*)` взвешивает кандидата количеством совпадений паттерна. Если критерий требует число разных покупателей, используйте `count(DISTINCT other)`. При параллельных рёбрах повторные покупки тоже влияют на кратность, если их явно не дедуплицировать.

Для фильмов аналогичный паттерн может связать пользователей через `RATED {rating:5}` и исключить уже оценённые кандидаты. Это эвристика; качество рекомендации проверяют на данных с учётом популярности, разреженности и доступности признаков во времени.

## Q26. Как графы применяют для fraud detection?

```cypher
// Neo4j 5.26, синтетический граф внутреннего контроля, все узлы :Account.
// Единственные TRANSFER: A → B (11000), B → C (12000), C → A (13000),
// A → D (9000), D → A (14000). amount задан в одной валюте, ID уникальны.
// Проверяем только замкнутые обходы от счёта A и только структуру, без вывода о нарушении.
MATCH p = (a:Account {id:'A'})-[:TRANSFER*1..5]->(a)
WHERE all(r IN relationships(p) WHERE r.amount > 10000)
RETURN [n IN nodes(p) | n.id] AS accounts
```

В примере проходит `[A,B,C,A]`. Путь через D не проходит предикат по каждому ребру. Возврат к исходному счёту означает замкнутый путь по графу. Запрос не проверяет временной порядок и происхождение средств и может находить составные замкнутые маршруты с повтором узлов. Если нужна простая петля, порядок событий или окно времени, эти правила надо задать отдельно.

Циклы, схемы «много отправителей → один счёт → много получателей» и узлы с аномальной степенью используют как сигналы для последующего рассмотрения. Фильтр по сумме и ограничение длины помогают задать область поиска. Сигнал не является доказательством мошенничества.

## Q27. Что такое knowledge graphs?

```text
В каталоге узлы Person, City, Country и Topic имеют устойчивые ID.
(Person)-[:BORN_IN]->(City), (City)-[:LOCATED_IN]->(Country), (Person)-[:WORKED_ON]->(Topic).
К утверждению WORKED_ON можно добавить идентификатор источника.
Запрос должен найти темы, над которыми работали люди, родившиеся в заданной стране.
```

Граф знаний моделирует факты предметной области как именованные сущности и семантически определённые связи. Можно составить маршрут от страны через город рождения к человеку и его темам. Устойчивые ключи, согласованные типы, правила разрешения идентичности и происхождение фактов помогают соединять сведения из разных источников.

Модель можно реализовать как property graph в Neo4j, например хранить источник в свойстве связи. Для RDF есть общая модель утверждений и язык SPARQL. Wikidata, DBpedia, внутренние каталоги экспертизы и связи лекарств с заболеваниями иллюстрируют применения.

## Q28. (!) Какие есть редакции Neo4j (Community vs Enterprise vs Aura)?

```text
Сравнивают Neo4j 5.26 Community и Enterprise на своей инфраструктуре, а также Neo4j AuraDB.
Команде A нужны три primary для одной прикладной БД и возможность самой управлять серверами.
Команде B нужно делегировать обновления и обслуживание сервера облачному провайдеру.
Потребности в GDS и межрегиональной отказоустойчивости согласуются отдельно.
```

Community Edition распространяется по GPLv3. Она подходит для одиночного сервера, поддерживает системную и одну пользовательскую базу. Enterprise Edition добавляет кластеризацию, несколько пользовательских БД, расширенное разграничение прав и штатный online backup. A выбирает Enterprise, поскольку требуется самостоятельно эксплуатируемый кластер.

AuraDB является управляемой поставкой. B подбирает её тариф по функциям, политике бэкапов, доступности и регионам. Лимиты и возможности облака относятся к тарифу и дате. В официальной таблице квот на 21 декабря 2026 года для AuraDB Free указаны до 200 000 узлов и 400 000 связей. GDS имеет отдельную версию, матрицу совместимости и лицензирование. Наличие Enterprise Edition у БД само по себе не предоставляет GDS Enterprise. См. [редакции Neo4j](https://neo4j.com/docs/operations-manual/current/introduction/), [квоты AuraDB](https://neo4j.com/docs/aura/quotas-and-limits/) и [редакции GDS](https://neo4j.com/docs/graph-data-science/current/introduction/#_editions).

## Q29. Как устроен Causal Cluster (репликация)?

```text
Neo4j 5.26 Enterprise, одна БД, P1/P2/P3 в роли primary, S в роли secondary.
Запись W подтверждена, клиент передал её bookmark в следующую читающую транзакцию той же БД.
Маршрутизатор направил чтение на S: запись W там ещё не применена.
Сравните с той же читающей транзакцией без bookmark.
```

```mermaid
flowchart LR
    W["Клиент: коммит W"] --> P1["P1: текущий лидер"]
    P1 --- P2["P2: primary"]
    P1 --- P3["P3: primary"]
    R["Клиент: чтение с bookmark W"] --> S["S: secondary, W ещё не применена"]
```

В Neo4j 5 роли относятся к копиям конкретной базы. Primaries участвуют в Raft. Пишет текущий лидер этой БД, коммит требует простого большинства primary. При трёх primary кластер сохраняет возможность записи при отказе одного после восстановления лидерства, если два оставшихся доступны друг другу. Secondaries реплицируют изменения и масштабируют чтение, в кворуме записи не участвуют. В материалах по старым версиям встречаются названия core и read replica.

Bookmark задаёт причинную зависимость. Успешное чтение с ним открывается после достижения нужного состояния. Отстающая копия может ждать, а при невозможности догнать за допустимое время операция может завершиться ошибкой. Bookmark не обещает успешного ответа, малого времени ожидания или чтения самых свежих чужих записей. Без этой зависимости отдельная сессия может прочитать устаревшее состояние. См. [архитектуру кластера](https://neo4j.com/docs/operations-manual/current/clustering/introduction/) и [bookmarks Java Driver](https://neo4j.com/docs/java-manual/current/bookmarks/).

## Q30. (!) Альтернативы Neo4j?

```text
Сценарий A: управляемый сервис AWS, два сценария доступа: property graph через openCypher
и RDF через SPARQL. Сценарий B: self-hosted, Gremlin и внешний распределённый
storage backend Cassandra. Сценарий C: документы и графовые связи в одном движке.
Выбор ограничен описанными возможностями, производительность сравнивают отдельно.
```

По требованиям A подходит Amazon Neptune. Для B подходит JanusGraph с Cassandra. Для C можно рассмотреть ArangoDB. При миграции проверяют возможности конкретного диалекта, ограничения на запись, поддержку индексов, транзакции и реальную стоимость обходов на характерной нагрузке.

| Движок | Что сравнивать |
| --- | --- |
| Amazon Neptune | Управляемый AWS-сервис, Gremlin и openCypher для property graph, SPARQL для RDF |
| ArangoDB | Документы и графы, AQL |
| JanusGraph | Gremlin, поддерживаемые хранилища Cassandra и HBase |
| OrientDB | Графовая и документная модели |
| TigerGraph | Распределённое графовое хранилище, GSQL |
| NebulaGraph | Распределённое графовое хранилище, nGQL |
| Memgraph | Графовый движок в памяти, Cypher |
| Dgraph | Графовое хранилище, DQL и GraphQL API |
| Azure Cosmos DB for Apache Gremlin | Управляемый property graph через Gremlin API |

Cypher/openCypher, Gremlin, SPARQL и GraphQL относятся к разным интерфейсам и моделям. GQL уже опубликован как ISO/IEC 39075:2024. Поддержку конкретных возможностей GQL проверяют по версии продукта. См. [Neptune](https://docs.aws.amazon.com/neptune/latest/userguide/migrating-from-neo4j-general.html), [JanusGraph](https://docs.janusgraph.org/storage-backend/), [ArangoDB](https://docs.arango.ai/arangodb/stable/graphs/) и [ISO/IEC 39075:2024](https://www.iso.org/standard/76120.html?browse=tc).

---

## See also

- [Графы (алгоритмы)](../algorithms/data-structures/graphs-interview.md) — algorithms
- [PostgreSQL](postgresql-interview.md) — для сравнения relational
- [MongoDB](mongodb-interview.md) — document DB
- [Cassandra](cassandra-interview.md) — wide-column
- [Database Architecture](database-architecture-interview.md) — NoSQL context
- [Redis](redis-interview.md) — for caching
- [Микросервисы](../architecture/microservices-interview.md) — graph DB per service
- [Caching](../architecture/caching-strategies-interview.md) — graph queries cache
- [[recommendations-interview|Recommendations]] — если будем добавлять
- [[fraud-detection-interview|Fraud Detection]] — если будем добавлять
- [AI Agents](../ai-ml/ai-agents-interview.md) — knowledge graphs для agents
- [RAG](../ai-ml/rag-interview.md) — GraphRAG
