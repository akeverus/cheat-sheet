---
title: "Вопросы на собеседовании: DynamoDB"
description: "AWS DynamoDB: serverless NoSQL, partition key, sort key, GSI/LSI, single-table design, capacity modes, DynamoDB Streams, DAX, transactions, global tables, best practices"
tags:
  - interview
  - databases
  - dynamodb-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "DynamoDB"
  - "DynamoDB interview"
  - "AWS DynamoDB interview"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `DynamoDB`

`AWS DynamoDB` — serverless NoSQL key-value/document-хранилище. Однозначные миллисекунды задержки при любом масштабе. Используют Amazon (Cart, Prime), Netflix, Lyft. На интервью спрашивают: partition keys, индексы (GSI/LSI), single-table design, режимы capacity, hot partitions, DynamoDB Streams, транзакции, Global Tables.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [DynamoDB Documentation](https://docs.aws.amazon.com/dynamodb/)
- [DynamoDB Best Practices](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/best-practices.html)
- [The DynamoDB Book — Alex DeBrie](https://www.dynamodbbook.com/) — лучший ресурс
- [DynamoDB Guide (Alex DeBrie)](https://www.dynamodbguide.com/)
- [Single-Table Design Tutorial](https://www.alexdebrie.com/posts/dynamodb-single-table/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое DynamoDB?](#q1--что-такое-dynamodb)
- [Q2. (!) Чем DynamoDB отличается от MongoDB и Cassandra?](#q2--чем-dynamodb-отличается-от-mongodb-и-cassandra)
- [Q3. (!) Когда DynamoDB не подходит?](#q3--когда-dynamodb-не-подходит)

**Data model**
- [Q4. (!) Как устроен primary key: partition key и sort key?](#q4--как-устроен-primary-key-partition-key-и-sort-key)
- [Q5. Что такое item и attribute?](#q5-что-такое-item-и-attribute)
- [Q6. (!) Какие типы данных поддерживает DynamoDB?](#q6--какие-типы-данных-поддерживает-dynamodb)
- [Q7. Каков лимит размера item?](#q7-каков-лимит-размера-item)

**Indexes**
- [Q8. (!) GSI (Global Secondary Index) — что это и зачем?](#q8--gsi-global-secondary-index--что-это-и-зачем)
- [Q9. (!) LSI (Local Secondary Index) — чем отличается от GSI?](#q9--lsi-local-secondary-index--чем-отличается-от-gsi)
- [Q10. Что такое разреженные индексы (sparse indexes)?](#q10-что-такое-разреженные-индексы-sparse-indexes)

**Single-table design**
- [Q11. (!) Что такое single-table design?](#q11--что-такое-single-table-design)
- [Q12. (!) Access patterns — почему они важны?](#q12--access-patterns--почему-они-важны)
- [Q13. Какие бывают стратегии композитных ключей (PK/SK)?](#q13-какие-бывают-стратегии-композитных-ключей-pksk)

**Capacity и pricing**
- [Q14. (!) Чем отличаются режимы On-demand и Provisioned capacity?](#q14--чем-отличаются-режимы-on-demand-и-provisioned-capacity)
- [Q15. Что такое RCU и WCU?](#q15-что-такое-rcu-и-wcu)
- [Q16. (!) В чём проблема hot partition?](#q16--в-чём-проблема-hot-partition)
- [Q17. Что такое adaptive capacity?](#q17-что-такое-adaptive-capacity)

**Querying**
- [Q18. (!) GetItem, Query, Scan — чем отличаются?](#q18--getitem-query-scan--чем-отличаются)
- [Q19. Что даёт PartiQL для DynamoDB?](#q19-что-даёт-partiql-для-dynamodb)
- [Q20. Как работают filter expressions?](#q20-как-работают-filter-expressions)
- [Q21. Как устроена пагинация в DynamoDB?](#q21-как-устроена-пагинация-в-dynamodb)

**Transactions**
- [Q22. (!) Как работают DynamoDB Transactions?](#q22--как-работают-dynamodb-transactions)
- [Q23. Что такое условные записи (conditional writes)?](#q23-что-такое-условные-записи-conditional-writes)
- [Q24. Как реализовать optimistic locking?](#q24-как-реализовать-optimistic-locking)

**Streams и event-driven**
- [Q25. (!) Что такое DynamoDB Streams?](#q25--что-такое-dynamodb-streams)
- [Q26. Как настроить Lambda-триггеры на Streams?](#q26-как-настроить-lambda-триггеры-на-streams)

**Performance**
- [Q27. (!) Что такое DAX (DynamoDB Accelerator)?](#q27--что-такое-dax-dynamodb-accelerator)
- [Q28. (!) Что такое Global Tables (multi-region)?](#q28--что-такое-global-tables-multi-region)

**Production**
- [Q29. Как устроены backup и PITR?](#q29-как-устроены-backup-и-pitr)
- [Q30. (!) Какие частые ошибки в DynamoDB production?](#q30--какие-частые-ошибки-в-dynamodb-production)

## Q1. (!) Что такое DynamoDB?

**DynamoDB** — полностью управляемое serverless NoSQL key-value/document-хранилище от AWS (доступно с 2012). Главное обещание — стабильная задержка в однозначных миллисекундах при любом объёме данных и трафика, без ручного шардинга и тюнинга.

Ключевая идея: вы не управляете серверами, репликами и партициями — AWS делает это за вас. Взамен модель данных и запросы приходится проектировать заранее под конкретные access patterns (см. Q12).

**Что важно для собеседования:**
- **Стабильная задержка** в однозначных миллисекундах — не «в среднем», а предсказуемо, при росте таблицы до терабайт.
- **Serverless** — нет инстансов, версий движка и патчей; масштабирование (on-demand) или выделенная capacity (provisioned).
- **Встроенная отказоустойчивость** — данные синхронно реплицируются по 3 зонам доступности (AZ) внутри региона.
- **Multi-region** — Global Tables дают активную репликацию в несколько регионов.
- **Оплата** — pay-per-request (on-demand) либо за выделенную capacity (provisioned).

В основе — принципы статьи Amazon Dynamo (2007). DynamoDB обкатан на собственных сервисах Amazon (Cart, Prime, ad tech) под пиковыми нагрузками.

## Q2. (!) Чем DynamoDB отличается от MongoDB и Cassandra?

| Критерий | DynamoDB | MongoDB | Cassandra |
|----------|----------|---------|-----------|
| Хостинг | Только AWS (managed) | Self-host / Atlas | Self-host / Astra |
| Тип | Key-value / Document | Document | Wide-column |
| Схема | Schemaless | Schemaless | Со схемой (CQL) |
| Joins | Нет | Ограниченно (`$lookup`) | Нет |
| Транзакции | Да (ограниченно) | Да (4.0+) | Ограниченно |
| Задержка | Однозначные мс | Переменная | Однозначные мс |
| Масштабирование | Авто | Ручной шардинг | Ручное |
| Vendor lock-in | Высокий | Низкий | Низкий |
| Стоимость | Переменная | Переменная | Self-host: низкая |

Главная разница в том, кто управляет масштабированием. У DynamoDB это полностью на стороне AWS (и отсюда vendor lock-in), у MongoDB и Cassandra — на вас (но можно вынести в любое облако). MongoDB сильнее в гибких запросах по документам, Cassandra — в линейном горизонтальном масштабировании под запись.

**Когда DynamoDB:** AWS-native приложения, заранее известные access patterns, нужен serverless без обслуживания инфраструктуры.
**Когда MongoDB:** гибкая схема, сложные и заранее неизвестные запросы, документная модель.
**Когда Cassandra:** очень большой масштаб, multi-region active-active, write-heavy нагрузка.

## Q3. (!) Когда DynamoDB не подходит?

Главное ограничение: DynamoDB эффективно отвечает только на те запросы, под которые таблица спроектирована заранее. Всё, что требует гибких или агрегирующих запросов «на лету», — против его природы.

**Не подходит, когда:**
- **Сложные запросы** (joins, агрегации) — это не аналитическая БД; считать суммы и группировки на стороне DynamoDB неудобно и дорого.
- **Ad-hoc запросы** (заранее неизвестные access patterns) — добавить новый запрос задним числом часто означает новый GSI или переразметку данных.
- **Отчётность / BI** — выгружайте данные и считайте в Athena или Redshift.
- **Полнотекстовый поиск** — для поиска по тексту используйте OpenSearch.
- **Межрегиональная строгая согласованность для уже заполненной таблицы.** В Global Tables версии `2019.11.21` можно добавить MREC-реплику к существующей таблице с данными. Для преобразования в MRSC исходная таблица должна быть пустой. Если данные уже есть, заложите создание отдельной MRSC-таблицы и миграцию (Q28).
- **Произвольные запросы по любым полям** — здесь реляционная БД с индексами удобнее.

**Подходит, когда:**
- Access patterns известны и стабильны.
- Нужна предсказуемая производительность на любом масштабе.
- Стек serverless-дружественный (Lambda, API Gateway).
- Вы уже в экосистеме AWS.

## Q4. (!) Как устроен primary key: partition key и sort key?

**Primary key** однозначно идентифицирует item. В таблице с простым ключом достаточно PK, с составным нужна пара PK и SK.

```text
Таблица A: PK = user_id
Таблица B: PK = user_id, SK = order_id
В обе таблицы обычным PutItem без условий записывают два заказа пользователя user#123 с order#456 и order#789.
Чем отличается идентичность записей в этих таблицах?
```

- **Partition key** служит входом для хеш-функции DynamoDB. Сервис управляет физическим размещением данных. В таблице A обе записи адресуют один item, поэтому второй обычный `PutItem` заменит первый.
- **Sort key** различает записи с одинаковым PK и задаёт их порядок в результатах `Query`. В таблице B разные SK позволяют хранить оба заказа и читать их по одному значению PK, при необходимости с условием по SK.
- **Item collection** объединяет items с одним значением PK. Без LSI DynamoDB может распределить такую коллекцию по нескольким физическим партициям. При наличии LSI коллекция остаётся в одной партиции и ограничена 10 ГБ с учётом записей таблицы и проекций LSI (Q9).

При выборе PK учитывайте и число разных значений, и распределение трафика по ним. Даже при высокой кардинальности к одному популярному item может идти большая часть запросов (Q16). [Распределение данных DynamoDB](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/HowItWorks.Partitions.html)

## Q5. Что такое item и attribute?

**Item** — отдельная запись, аналог строки в SQL.
**Attribute** — поле внутри item, аналог колонки.

```json
{
  "user_id": "user#123",      // PK attribute
  "order_id": "order#456",     // SK attribute
  "amount": 99.99,
  "items": ["A", "B"],
  "created_at": "2025-04-19T10:00:00Z"
}
```

По сути каждый item — это JSON-документ. Схема не фиксирована: обязательны только атрибуты ключа (PK и, для составного ключа, SK), а остальные поля у разных items в одной таблице могут различаться. Именно эта гибкость делает возможным single-table design (см. Q11), где в одной таблице живут сущности разного типа.

## Q6. (!) Какие типы данных поддерживает DynamoDB?

Типы делятся на три группы: скалярные (одно значение), документные (вложенные структуры) и множества (наборы уникальных значений). Дат как отдельного типа нет — их хранят строкой в ISO-8601 (`S`) или числом-timestamp (`N`).

**Скалярные** (одно значение):
- `S` — String
- `N` — Number
- `B` — Binary
- `BOOL` — Boolean
- `NULL`

**Документные** (вложенные структуры):
- `M` — Map (вложенный объект)
- `L` — List (массив)

**Множества** (наборы уникальных значений одного типа):
- `SS` — String Set
- `NS` — Number Set
- `BS` — Binary Set

```json
{
  "user_id": {"S": "user#123"},
  "age": {"N": "30"},
  "tags": {"SS": ["premium", "verified"]},
  "address": {"M": {"city": {"S": "London"}}}
}
```

## Q7. Каков лимит размера item?

Жёсткий лимит — **400 KB на один item**, и в этот размер входят и имена атрибутов, и их значения. Лимит обойти нельзя — большие данные нужно либо ужать, либо вынести из таблицы.

Лимит важно учитывать на этапе проектирования: если поле может неограниченно расти (например, список вложенных элементов), его нельзя держать внутри одного item.

**Как обойти для больших данных:**
- **Сжать** значение перед записью (gzip) и хранить как `B`.
- **Разбить** одну логическую сущность на несколько items через composite key.
- **Вынести payload в S3**, а в DynamoDB держать только метаданные и ссылку — это самый частый паттерн для крупных объектов.

```python
# Pattern: large body → S3, reference в DynamoDB
{
  "PK": "doc#123",
  "metadata": {...},
  "body_s3_uri": "s3://bucket/docs/123.txt"
}
```

## Q8. (!) GSI (Global Secondary Index) — что это и зачем?

**GSI** — это альтернативный первичный ключ поверх той же таблицы, который позволяет делать `Query` по другим атрибутам, а не только по основному PK. Под капотом это отдельная копия данных, переразложенная по новому ключу, которую DynamoDB обновляет асинхронно.

Зачем он нужен: основной ключ даёт ровно один способ доступа к данным. Каждый дополнительный access pattern (например, «найти заказ по его номеру» или «список заказов по статусу») закрывается отдельным GSI.

```
Main table:
  PK: user_id, SK: order_id

GSI 1:
  PK: order_id, SK: created_at
  → Query orders by order_id directly

GSI 2:
  PK: status, SK: created_at
  → Query orders by status, sorted by date
```

**Особенности:**
- **Только eventually consistent** — GSI обновляется асинхронно, поэтому свежая запись может на доли секунды отставать. Strongly consistent чтения по GSI невозможны.
- **Своя capacity** — отдельная provisioned capacity (или общий on-demand с таблицей); запись в таблицу тратит ещё и capacity GSI.
- **Дополнительное хранилище** — это физическая копия данных, переразложенная по ключу индекса.
- До **20 GSI на таблицу** (квота по умолчанию).
- **Sparse по умолчанию** — в индекс попадают только те items, у которых заданы атрибуты ключа GSI (см. Q10).

## Q9. (!) LSI (Local Secondary Index) — чем отличается от GSI?

**LSI** использует тот же partition key, что и основная таблица, и задаёт альтернативный sort key для той же коллекции.

```
Main table:
  PK: user_id, SK: order_date

Ключ A: PK=user_id, SK=amount.
Ключ B: PK=amount, SK=order_date.
Нужно читать заказы одного user_id в порядке amount. Также требуется опция строгого чтения.
Какой ключ подходит и какой тип индекса его поддержит?
```

**Отличия от GSI:**

| Критерий | GSI | LSI |
|-----------|-----|-----|
| Partition key | Может отличаться | **Такой же, как у основной** |
| Когда создаётся | В любой момент | **Только при создании таблицы** |
| Консистентность | Eventually | Есть опция strongly consistent |
| Capacity | Отдельная | Общая с основной таблицей |
| Лимит | 20 на таблицу | 5 на таблицу |

LSI делит capacity с таблицей и поддерживает строгие чтения. При наличии хотя бы одного LSI DynamoDB не разбивает коллекцию с одним PK по физическим партициям. Предел 10 ГБ учитывает items таблицы и их проекции во всех LSI для данного PK. В Global Tables версии `2019.11.21` режим MREC поддерживает LSI, а MRSC его исключает. [Ограничения LSI](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/LSI.html) · [Режимы Global Tables](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/V2globaltables_HowItWorks.html)

**На практике LSI применяют редко.** GSI гибче почти во всём. Выбирайте LSI только тогда, когда нужен альтернативный порядок сортировки в пределах того же PK и критична строгая консистентность чтения.

## Q10. Что такое разреженные индексы (sparse indexes)?

**Sparse index** (разреженный индекс) — item попадает в индекс, только если у него заданы атрибуты ключа этого индекса. Items без нужного атрибута в индекс просто не включаются. Это не отдельная настройка, а естественное свойство любого индекса в DynamoDB, которое используют намеренно.

```python
# Item 1
{"PK": "user#1", "SK": "order#1", "status": "PENDING"}

# Item 2
{"PK": "user#2", "SK": "order#2"}  # no status attribute
```

GSI по `status`:
- Item 1 → попадает в индекс
- Item 2 → **не попадает в индекс**

**Сценарий применения** — выборка только «активных» items. Атрибут-ключ GSI выставляют лишь тем items, которые должны быть в выборке, а у остальных его убирают. В результате GSI остаётся маленьким и дешёвым, а запрос по нему не приходится фильтровать.

```python
# Add "active" attribute только для active orders
{"PK": "order#1", "active": "Y", ...}  # in active GSI
{"PK": "order#2", ...}                  # closed, not in active GSI
```

Закрытому заказу достаточно удалить атрибут `active` — он автоматически выпадет из индекса. Запрос активных заказов читает только небольшой GSI вместо полного `Scan` с фильтром.

## Q11. (!) Что такое single-table design?

**Single-table design** хранит сущности разных типов в одной таблице. Ключи и индексы проектируют под запросы приложения. Записи, которые нужно читать вместе, можно объединить в коллекцию с общим PK.

```
PK              | SK              | type    | data...
user#123        | profile          | USER    | {name, email}
user#123        | order#456        | ORDER   | {amount, date}
user#123        | order#789        | ORDER   | {amount, date}
order#456       | item#a           | ITEM    | {sku, qty}
order#456       | item#b           | ITEM    | {sku, qty}
product#sku-1   | metadata         | PRODUCT | {name, price}

Экрану нужны профиль user#123, его заказы и позиции заказа order#456.
Доступна только основная таблица. Какие данные можно прочитать вместе через Query?
```

`Query` с `PK = user#123` может вернуть профиль и оба заказа. Чтобы прочитать позиции `order#456`, нужен отдельный `Query` по `PK = order#456`. Префикс `order#` в SK первой коллекции помогает выбрать заказы, но не следует по ссылкам. Коллекции логические и без LSI могут занимать несколько физических партиций. Один `Query` может потребовать нескольких страниц (Q21).

**Плюсы:**
- Один запрос по ключу на совместно читаемую коллекцию.
- В поддерживаемых режимах связанные items можно изменить одной транзакцией (Q22).
- Capacity и алерты настраиваются для меньшего числа таблиц, хотя нагрузку каждого access pattern всё равно нужно учитывать.

**Компромиссы:**
- **Сложнее проектировать** — нужно знать все access patterns заранее, до создания таблицы.
- **Непривычно после SQL** — данные выглядят «свалкой» разных сущностей в одной таблице.
- **Тяжелее эволюционировать** — новые паттерны и миграции данных требуют осторожности.

Для простых независимых моделей можно начать с нескольких таблиц. Single-table design приносит пользу, когда известные access patterns часто читают связанные записи вместе.

## Q12. (!) Access patterns — почему они важны?

Access patterns — это полный список запросов, которые приложение будет делать к данным. В DynamoDB проектирование идёт от них, а не от структуры данных. Это переворот привычного порядка: в SQL сначала нормализуют модель, а запросы пишут потом; в DynamoDB наоборот — сначала фиксируют запросы, и под них строят ключи и индексы.

**Порядок проектирования:**

1. **Сначала перечислите все access patterns** — конкретные запросы, а не сущности:
   - Получить пользователя по ID
   - Получить заказы пользователя
   - Получить заказ вместе с items
   - Получить топ-10 популярных продуктов
   ...

2. **Спроектируйте таблицу под каждый паттерн:**
   - Подберите PK/SK так, чтобы каждый запрос закрывался одним `Query` или `GetItem`.
   - Для паттернов, которые не ложатся на основной ключ, спланируйте GSI.

3. **Избегайте `Scan`** — полный скан таблицы медленный и дорогой; если запрос приводит к `Scan`, скорее всего, модель спроектирована неверно.

Причина строгости проста: добавить новый access pattern задним числом тяжело — он почти всегда тянет за собой новый GSI или переразложение данных. Без проектирования заранее DynamoDB либо упирается в `Scan`, либо требует дорогой переделки.

## Q13. Какие бывают стратегии композитных ключей (PK/SK)?

Подберите PK для коллекции, которую приложение читает вместе, и структуру SK для отбора по диапазону или префиксу. Физическое размещение коллекции AWS может менять без изменения запроса.

**Иерархический ключ (one-to-many):** под одним PK держим разнотипные записи, а тип кодируем в префиксе SK.
```
PK: user#123, SK: profile
PK: user#123, SK: order#456
PK: user#123, SK: order#789
Каким условием на ключи выбрать только два заказа?
```
`Query` с `PK = :user AND begins_with(SK, :order_prefix)` выбирает заказы из коллекции пользователя. Если результат разбит на страницы, запрос повторяют с курсором (Q21).

**Сортировка по дате:** дату ставим в начало SK, чтобы работал диапазонный поиск по времени.
```
PK: user#123 + SK: 2025-04-19#order#456
```
Тогда `Query` с условием `BETWEEN` по SK достаёт заказы за нужный период.

**Инвертированный индекс:** GSI, в котором PK и SK меняются местами, открывает обратное направление связи (например, «по ID заказа найти пользователя»).
```
GSI: PK = SK, SK = PK
```

## Q14. (!) Чем отличаются режимы On-demand и Provisioned capacity?

```text
Таблица DynamoDB в us-east-1 работает в режиме on-demand.
Предыдущий пик: 15 000 WRU/с. Через 5 минут после него нагрузка скачком достигает 36 000 WRU/с.
Предварительного прогрева не было. Текущий warm throughput составляет 30 000 единиц записи в секунду.
Ключи распределены равномерно, квоты выше новой нагрузки, максимум для таблицы не задан.
Можно ли исключить throttling только на основании выбранного режима?
```

**On-demand.** AWS масштабирует capacity, а счёт учитывает потреблённые единицы чтения (RRU) и записи (WRU). Выход за удвоенный предыдущий пик в пределах 30 минут может привести к throttling. В примере удвоенный пик равен 30 000 WRU/с. Для запланированного роста можно заранее поднять warm throughput либо наращивать нагрузку постепенно. Квоты, заданные максимумы таблицы и GSI и пределы отдельных партиций действуют независимо от этого правила. [Масштабирование on-demand](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/on-demand-capacity-mode.html) · [Warm throughput](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/warm-throughput.html)

**Provisioned.** Вы задаёте RCU/WCU и платите за выделенную ёмкость по времени. Auto Scaling может менять её по наблюдаемой загрузке, поэтому при резком всплеске throttling возможен до увеличения выделенной ёмкости. Для предсказуемой базовой нагрузки имеет смысл проверить стоимость reserved capacity.

**Сравнение цены.** Для одной нагрузки в us-east-1 оцените счёт за месяц. Для on-demand возьмите суммарные RRU/WRU с учётом размеров items, согласованности и операций GSI. Для provisioned посчитайте часы выделенных RCU/WCU по профилю нагрузки с запасом на пики. Например, у сервиса с коротким дневным пиком и длительным простоем доля оплачиваемой без запросов ёмкости выше, чем при ровной круглосуточной нагрузке. Используйте тариф для выбранного региона и класса таблицы. [Тарифы DynamoDB](https://aws.amazon.com/dynamodb/pricing/)

## Q15. Что такое RCU и WCU?

RCU и WCU — единицы пропускной способности, в которых DynamoDB измеряет и тарифицирует чтения и записи. Одна единица привязана к фиксированному размеру item, и важно помнить пороги: для чтения это 4 KB, для записи — 1 KB. Item крупнее порога стоит пропорционально больше единиц (округление вверх).

**RCU (Read Capacity Unit)** — за секунду одна RCU обеспечивает:
- 1 strongly consistent чтение item до 4 KB,
- 2 eventually consistent чтения item до 4 KB (eventually вдвое дешевле),
- 0.5 транзакционного чтения (транзакции дороже).

**WCU (Write Capacity Unit)** — за секунду одна WCU обеспечивает:
- 1 запись item до 1 KB,
- 0.5 транзакционной записи (то есть транзакционная запись стоит 2 WCU).

**Примеры расчёта:**
- Чтение item 8 KB strongly consistent = 2 RCU (8 KB / 4 KB).
- Запись item 2 KB = 2 WCU (2 KB / 1 KB).

**Provisioning:**
```
RCU: 1000 = 1000 reads/sec для < 4 KB items
WCU: 500 = 500 writes/sec для < 1 KB items
```

При throttling — `ProvisionedThroughputExceededException`.

## Q16. (!) В чём проблема hot partition?

```text
Таблица без индексов в режиме provisioned имеет 5 000 WCU. Приложение выполняет 1 400 обычных
UpdateItem в секунду по одному полному ключу. Размер item не превышает 1 КБ.
Остальные ключи почти не используются. Часть обновлений получает throttling.
Что ограничивает запись и поможет ли одно лишь увеличение WCU всей таблицы?
```

**Hot partition** получает непропорционально много запросов и достигает собственного предела throughput. Для отдельной физической партиции предел записи составляет 1 000 WCU. В примере 1 400 WCU/с приходятся на один item, который нельзя распределить по нескольким партициям. Табличного запаса хватает, но увеличение только этого запаса не снимет предел партиции.

Низкая кардинальность PK, например `status` с несколькими значениями, повышает риск перекоса. Однако популярное значение PK может обозначать коллекцию, которая без LSI уже разбита по SK на несколько партиций. Для диагностики различайте нагрузку на один полный ключ, на диапазон SK и на всю таблицу.

- **Выбор PK.** Обычно `user_id` или `order_id` дают больше возможностей распределить трафик. Проверяйте, не концентрируется ли он на нескольких крупных клиентах или отдельных items.
- **Write sharding.** Добавьте суффикс к PK, если модель позволяет хранить независимые записи по разным ключам. Например, счётчик можно разбить на несколько items. Чтобы прочитать всё, приложению придётся опросить нужные шарды и собрать результат.
- **Повторные чтения.** Кеш вроде DAX может разгрузить чтение, если допустима eventual consistency (Q27).
- **Adaptive capacity.** DynamoDB перераспределяет нагрузку и при определённых условиях делит горячие коллекции (Q17). [Партиции и adaptive capacity](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/burst-adaptive-capacity.html)

## Q17. Что такое adaptive capacity?

**Adaptive capacity** автоматически направляет доступную пропускную способность на физические партиции с большим трафиком. Механизм действует в пределах общей capacity таблицы и максимума партиции.

Например, из выделенных 400 WCU три партиции потребляют по 50 WCU/с, а четвёртая потребляет 150 WCU/с. DynamoDB может дать четвёртой больше исходной доли в 100 WCU. Устойчивый перекос и кратковременный запас burst capacity объясняют разные механизмы.

При устойчивой нагрузке DynamoDB может изолировать горячий item. Если LSI нет, сервис также может разделить коллекцию одного PK по диапазонам SK. Разбиение по нагрузке может не помочь, если монотонный SK направляет новые записи в один край диапазона. С LSI коллекция остаётся целой. Высокую нагрузку на один item или монотонный хвост стоит учитывать при моделировании ключей (Q16). [Adaptive capacity и изоляция горячих записей](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/burst-adaptive-capacity.html#adaptive-capacity)

## Q18. (!) GetItem, Query, Scan — чем отличаются?

```text
Таблица с ключом (PK, SK), без LSI и GSI.
A. Найти профиль по PK=user#123 и SK=profile.
B. Найти все заказы с PK=user#123 и SK с префиксом order#.
C. Найти все записи со status=ACTIVE среди разных PK.
Какой вызов соответствует каждому требованию для этой схемы?
```

- **`GetItem`** читает максимум один item по полному ключу. В A известны обе его части.
- **`Query`** требует равенство одному значению PK. В B дополнительно задаём префикс SK. DynamoDB сортирует результат по SK и может возвращать его страницами. Запрос работает и тогда, когда коллекция физически разделена между партициями.
- **`Scan`** обходит таблицу либо указанный индекс страницами. При C ни таблица, ни индекс не дают доступа по `status`. Фильтр исключает лишние items из ответа после чтения. Для частого запроса C можно спроектировать отдельный GSI с подходящим ключом.

```python
from boto3.dynamodb.conditions import Attr, Key

table.get_item(Key={"PK": "user#123", "SK": "profile"})
table.query(
    KeyConditionExpression=Key("PK").eq("user#123") & Key("SK").begins_with("order#")
)
table.scan(FilterExpression=Attr("status").eq("ACTIVE"))
```

Последние два вызова показывают по одной странице, продолжение описано в Q21. [Чтение коллекций и распределение данных](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/HowItWorks.Partitions.html) · [Пагинация Query](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/Query.Pagination.html)

## Q19. Что даёт PartiQL для DynamoDB?

**PartiQL** — SQL-подобный язык запросов к DynamoDB (доступен с 2020). Он даёт привычный синтаксис `SELECT` / `INSERT` / `UPDATE` / `DELETE` поверх обычного API.

```sql
-- MyTable существует. Строковый составной ключ (PK, SK).
-- Профиль user#123 существует, профиль user#456 ещё не создан.
SELECT * FROM "MyTable" WHERE PK = 'user#123' AND begins_with(SK, 'order#');
INSERT INTO "MyTable" VALUE {'PK': 'user#456', 'SK': 'profile', 'name': 'Alice'};
UPDATE "MyTable" SET status = 'ACTIVE' WHERE PK = 'user#123' AND SK = 'profile';
```

Составной ключ задают целиком при вставке и обновлении конкретного item. Первый запрос выбирает заказы по префиксу SK, второй вставляет профиль другого пользователя, третий адресует один существующий профиль. Выполняйте операторы по отдельности, например через `ExecuteStatement`. Строки с `--` описывают условия примера.

PartiQL сохраняет ограничения DynamoDB. Соединения таблиц недоступны. `SELECT` по полю без подходящего условия на ключ может вызвать полный скан, даже если написан с `WHERE`. [PartiQL INSERT](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/ql-reference.insert.html) · [PartiQL UPDATE](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/ql-reference.update.html)

## Q20. Как работают filter expressions?

**Filter expression** отсеивает items уже **после** их чтения из таблицы операцией `Query`/`Scan`, но **до** отправки клиенту. Это ключевой момент: фильтр сужает результат, но не сужает объём прочитанных данных.

```python
table.query(
    KeyConditionExpression=Key("PK").eq("user#123"),
    FilterExpression=Attr("status").eq("ACTIVE")
)
```

**Подводный камень:** фильтр **не снижает потребление read capacity**. Если `Scan` прочитал миллион items и фильтр оставил десять — вы заплатили за чтение всего миллиона. Фильтр экономит трафик в сеть, но не деньги и не время на чтение.

**Рекомендация:** сужать выборку нужно условиями по ключу (key condition) — они работают на этапе чтения и реально экономят capacity. Если фильтрация по какому-то полю нужна часто, заведите под него GSI, а не полагайтесь на filter expression.

## Q21. Как устроена пагинация в DynamoDB?

```text
Query: PK = user#123, без условия по SK, Limit=2, FilterExpression: status = ACTIVE.
Все три записи вместе занимают меньше 1 МБ.
По возрастанию SK: order#001 PENDING, order#002 CANCELLED, order#003 ACTIVE.
Первый ответ: Items=[], LastEvaluatedKey={PK: user#123, SK: order#002}.
Можно ли завершить обход после этого ответа?
```

`Query` выдаёт страницы. `Limit` ограничивает число проверенных items, а предел 1 МБ ограничивает объём, прочитанный за один вызов. Оба ограничения действуют до `FilterExpression`. Поэтому пустой `Items` совместим с непустым `LastEvaluatedKey`. В примере следующий вызов с тем же условием и `ExclusiveStartKey` после `order#002` возвращает `order#003`. Непустой курсор сам по себе не гарантирует дополнительные совпадения. Остановиться можно, когда курсор пуст или отсутствует.

```python
from boto3.dynamodb.conditions import Attr, Key

query = {
    "KeyConditionExpression": Key("PK").eq("user#123"),
    "FilterExpression": Attr("status").eq("ACTIVE"),
    "Limit": 2,
}

while True:
    page = table.query(**query)
    for item in page["Items"]:
        print(item)
    last_key = page.get("LastEvaluatedKey")
    if not last_key:
        break
    query["ExclusiveStartKey"] = last_key
```

Даже без `Limit` применяется предел 1 МБ на прочитанные данные за вызов. Если нужен весь результат, обработайте все страницы. [Пагинация DynamoDB Query](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/Query.Pagination.html) · [API Query](https://docs.aws.amazon.com/amazondynamodb/latest/APIReference/API_Query.html)

## Q22. (!) Как работают DynamoDB Transactions?

```python
# Три обычные таблицы DynamoDB без реплик в одном аккаунте и регионе.
# У каждой простой строковый ключ PK. client настроен на этот регион.
# order#456 отсутствует, sku#A имеет qty=1, user#123 имеет active=True.
# Параллельных изменений этих записей нет.
client.transact_write_items(
    TransactItems=[
        {"Put": {
            "TableName": "Orders",
            "Item": {"PK": {"S": "order#456"}, "sku": {"S": "sku#A"}, "qty": {"N": "2"}},
        }},
        {"Update": {
            "TableName": "Inventory",
            "Key": {"PK": {"S": "sku#A"}},
            "UpdateExpression": "SET #qty = #qty - :n",
            "ConditionExpression": "#qty >= :n",
            "ExpressionAttributeNames": {"#qty": "qty"},
            "ExpressionAttributeValues": {":n": {"N": "2"}},
        }},
        {"ConditionCheck": {
            "TableName": "Users",
            "Key": {"PK": {"S": "user#123"}},
            "ConditionExpression": "#active = :true",
            "ExpressionAttributeNames": {"#active": "active"},
            "ExpressionAttributeValues": {":true": {"BOOL": True}},
        }},
    ]
)
```

**`TransactWriteItems`** группирует `Put`, `Update`, `Delete` и `ConditionCheck` в одну атомарную операцию. В примере активный пользователь проходит проверку, но на складе 1 единица при запросе 2. DynamoDB отменяет всю транзакцию с `TransactionCanceledException`: заказ не появляется, остаток остаётся равным 1. Бизнес-отказ по условию требует обработки причины, например отказа в заказе при нехватке товара.

**`TransactGetItems`** атомарно читает набор items. Для каждого транзакционного вызова действуют пределы в 100 разных items и 4 МБ совокупного размера. Таблицы должны находиться в одном аккаунте и регионе. Подготовка и фиксация требуют двух чтений или записей на item вместо одного при сопоставимой обычной операции. При повторе той же `TransactWriteItems` после неопределённого сетевого исхода можно использовать тот же `ClientRequestToken` в пределах его 10-минутного окна.

В **MREC** версия Global Tables `2019.11.21` поддерживает эти API, но атомарность ограничена регионом вызова. Другая реплика может увидеть часть изменений, пока догоняет остальные. В **MRSC** транзакционные API недоступны. [TransactWriteItems](https://docs.aws.amazon.com/amazondynamodb/latest/APIReference/API_TransactWriteItems.html) · [Транзакции Global Tables](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/V2globaltables_HowItWorks.html#V2globaltables_HowItWorks.transactions)

## Q23. Что такое условные записи (conditional writes)?

**Conditional write** — это запись, которая применяется только если выполнено заданное условие, проверяемое атомарно на стороне DynamoDB. Если условие ложно — операция отклоняется (`ConditionalCheckFailed`) и ничего не меняется. Это даёт атомарность для одного item без накладных расходов полноценной транзакции.

```python
table.put_item(
    Item={"PK": "user#123", "name": "Alice"},
    ConditionExpression="attribute_not_exists(PK)"  # Only if doesn't exist
)

table.update_item(
    Key={"PK": "order#123"},
    UpdateExpression="SET #s = :new",
    ConditionExpression="#s = :expected",  # CAS
    ExpressionAttributeNames={"#s": "status"},
    ExpressionAttributeValues={":new": "SHIPPED", ":expected": "PROCESSING"}
)
```

**Сценарии применения:**
- **Идемпотентность** — вставить item, только если его ещё нет (`attribute_not_exists`), чтобы повторная попытка не создала дубль.
- **Оптимистичная блокировка** — обновить, только если значение совпало с ожидаемым (см. Q24).
- **Атомарные счётчики и переходы статусов** — изменить поле только из конкретного предыдущего состояния.

## Q24. Как реализовать optimistic locking?

```text
Одна региональная таблица, ключ PK=account#17. amount=100, version=7.
A хочет прибавить 20, B хочет прибавить 30. Оба прочитали один и тот же item.
A отправляет amount=120, B отправляет amount=130. Оба требуют version=7
и увеличивают версию в том же UpdateItem. Запрос A обрабатывается первым.
Что будет с записью B и как продолжить, если оба изменения нужно применить?
```

Оптимистичная блокировка защищает от потерянных обновлений. Клиент читает значение вместе с версией. При записи DynamoDB атомарно проверяет ожидаемую версию и повышает её вместе с изменением данных. Это CAS (compare-and-swap).

```python
from botocore.exceptions import ClientError

key = {"PK": "account#17"}

def add_amount(delta):
    item = table.get_item(Key=key, ConsistentRead=True)["Item"]
    table.update_item(
        Key=key,
        UpdateExpression="SET amount = :new, #v = #v + :one",
        ConditionExpression="#v = :expected",
        ExpressionAttributeNames={"#v": "version"},
        ExpressionAttributeValues={
            ":new": item["amount"] + delta,
            ":one": 1,
            ":expected": item["version"],
        },
    )

def apply_b_with_one_retry():
    try:
        add_amount(30)
    except ClientError as error:
        if error.response["Error"]["Code"] != "ConditionalCheckFailedException":
            raise
        add_amount(30)
```

В заданной последовательности A сохраняет `amount=120, version=8`. B получает `ConditionalCheckFailedException`. Чтобы повторить B, надо перечитать item и заново применить «прибавить 30». При отсутствии нового конфликта получится `150, version=9`. Если повторно отправить рассчитанное ранее `130` с ожидаемой версией 8, прибавление A потеряется. Повторный конфликт можно вернуть вызывающей стороне. Пример повторяет только явный отказ условия. Неопределённый исход записи после сетевого сбоя требует отдельной идемпотентности.

В AWS SDK for Java 2.x Enhanced Client проверку версии и инкремент поддерживает `VersionedRecordExtension` с `@DynamoDbVersionAttribute`. В MREC нельзя полагаться на региональную CAS-проверку как на глобальную блокировку: две реплики могут принять запись на основе одной версии, а при репликации конфликт разрешит last writer wins. В MRSC конкурентная запись в другом регионе может получить `ReplicatedWriteConflictException`. При повторе проверяйте актуальные данные и бизнес-условия. [UpdateItem](https://docs.aws.amazon.com/amazondynamodb/latest/APIReference/API_UpdateItem.html) · [Enhanced Client](https://docs.aws.amazon.com/sdk-for-java/latest/developer-guide/ddb-en-client-extensions.html) · [Global Tables](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/V2globaltables_HowItWorks.html)

## Q25. (!) Что такое DynamoDB Streams?

**DynamoDB Streams** реализует change data capture (CDC). Поток сохраняет порядок изменений одного item. Записи потока используют события `INSERT`, `MODIFY` и `REMOVE`.

Главная ценность — реакция на изменения без опроса таблицы: вместо периодического `Scan` приложение подписывается на поток и обрабатывает события по мере их появления.

```text
StreamViewType=NEW_AND_OLD_IMAGES. Ключ user#123 ранее отсутствовал.
PutItem создаёт профиль Alice для user#123.
Какие изображения записи доступны потребителю в событии INSERT?
```

Фрагмент записи stream для настройки `NEW_AND_OLD_IMAGES`:
```json
{
  "eventName": "INSERT",
  "dynamodb": {
    "Keys": {"PK": {"S": "user#123"}},
    "StreamViewType": "NEW_AND_OLD_IMAGES",
    "NewImage": {"PK": {"S": "user#123"}, "name": {"S": "Alice"}}
  }
}
```

`Keys` присутствует всегда. `KEYS_ONLY` оставляет только ключи. `NEW_IMAGE` добавляет состояние после изменения, `OLD_IMAGE` добавляет прежнее состояние, а `NEW_AND_OLD_IMAGES` включает оба доступных состояния. У `INSERT` прежней версии нет, поэтому `OldImage` отсутствует даже при `NEW_AND_OLD_IMAGES`. У `REMOVE` нет `NewImage`. [DynamoDB Streams](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/Streams.html)

**Срок хранения:** события живут в stream 24 часа — за это время их нужно успеть обработать.

**Сценарии применения:**
- Запускать Lambda в ответ на изменения данных (см. Q26).
- Реплицировать данные в ElasticSearch / OpenSearch для поиска.
- Пересчитывать агрегаты или инвалидировать кеш.
- Отправлять уведомления и события в другие сервисы.
- Вести журнал аудита (audit log) изменений.

## Q26. Как настроить Lambda-триггеры на Streams?

```text
Один шард DynamoDB Streams, StreamViewType=NEW_IMAGE.
Lambda event source mapping: ReportBatchItemFailures включён, BisectBatchOnFunctionError выключен.
Пакет INSERT: SequenceNumber 101, 102, 103 (номера сокращены).
Обработчик успешно выполнил действия для 101 и 103. На 102 действие завершилось ошибкой.
Функция вернула {"batchItemFailures": [{"itemIdentifier": "102"}]}.
Лимит повторов ещё не исчерпан, срок хранения не истёк. Какие записи могут прийти снова?
```

Lambda опрашивает DynamoDB Streams и вызывает функцию с пакетом `event["Records"]`. Для чтения `NewImage` в обработчике `INSERT` нужен режим `NEW_IMAGE` или `NEW_AND_OLD_IMAGES`. Параметры подписки включают размер пакета от 1 до 10 000 записей, окно накопления от 0 до 300 секунд (не менее секунды при размере пакета больше 10), `ParallelizationFactor` от 1 до 10 на шард и критерии фильтрации событий.

По умолчанию ошибка одного вызова приводит к повтору пакета с учётом лимитов повторов и срока хранения. При `ReportBatchItemFailures` Lambda берёт наименьший возвращённый `SequenceNumber` как точку начала повтора. В примере он начнётся с 102, поэтому 103 может обработаться снова, хотя в первом вызове операция для него прошла. Внешний эффект должен оставаться идемпотентным при повторной доставке.

Обработчик ниже предполагает, что `process_new_order` идемпотентна по `eventID` и сигнализирует о временном сбое через `RetryableOrderError`.

```python
def handler(event, context):
    failures = []
    for record in event["Records"]:
        if record["eventName"] != "INSERT":
            continue
        change = record["dynamodb"]
        try:
            process_new_order(change["NewImage"], event_id=record["eventID"])
        except RetryableOrderError:
            failures.append({"itemIdentifier": change["SequenceNumber"]})
    return {"batchItemFailures": failures}
```

[Параметры event source mapping](https://docs.aws.amazon.com/lambda/latest/api/API_CreateEventSourceMapping.html) · [Частичный отказ пакета](https://docs.aws.amazon.com/lambda/latest/dg/services-ddb-batchfailurereporting.html) · [AWS Lambda](../cloud/aws-lambda-interview.md)

## Q27. (!) Что такое DAX (DynamoDB Accelerator)?

```text
Один регион, основная таблица Orders без индексов, ключ (PK, SK).
1. Через DAX выполнили Query по PK=user#123 с ConsistentRead=False. Заказа order#456 ещё не было.
2. Через тот же DAX успешно выполнили PutItem с PK=user#123 и SK=order#456.
3. До истечения TTL и без вытеснения предыдущего результата повторили тот же Query.
4. Через DAX вызвали GetItem по (user#123, order#456) с ConsistentRead=True.
Запись никто больше не менял. Что может вернуть каждый из двух вызовов чтения после записи?
```

```mermaid
graph LR
    App[Приложение] --- DAX[DAX Cluster]
    DAX --- DDB[(DynamoDB)]
```

**DAX** хранит данные в памяти и снижает задержку чтений при попадании в кеш. Приложение использует DAX-клиент для поддерживаемых операций DynamoDB. При промахе на eventually consistent чтении DAX запрашивает данные и заполняет соответствующий кеш.

- **Item cache** хранит результаты чтения отдельных items. Обычная запись через DAX синхронно проходит в DynamoDB. После успеха DAX обновляет кеш элементов на ведущем узле. Репликация кеша на остальные узлы асинхронна. Прямая запись через DynamoDB-клиент обходит этот механизм обновления DAX.
- **Query cache** хранит результаты `Query` и `Scan` отдельно. Обновление item cache не инвалидирует прошлую выдачу. В примере повторный `Query` использует сохранённый результат без нового заказа.
- **Строгое чтение** DAX передаёт в DynamoDB и возвращает ответ без кеширования. `GetItem` с `ConsistentRead=True` в примере увидит заказ. Тот же принцип обхода действует для поддерживаемого строгого `Query` по основной таблице. GSI строгие чтения не поддерживает.

DAX полезен на повторяющихся чтениях с допустимой задержкой обновления. Если приложение преимущественно пишет или проверяет данные строгими чтениями, ожидаемый выигрыш от кеша меньше. [Согласованность DAX](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/DAX.consistency.html)

## Q28. (!) Что такое Global Tables (multi-region)?

```text
Сравните два независимых развёртывания Global Tables версии 2019.11.21: MREC и MRSC.
В каждом три полные реплики в us-east-1, us-east-2 и us-west-2, все доступны.
Изначально во всех репликах и GSI у заказа order#456 статус NEW.
В us-east-1 UpdateItem по order#456 сменил status с NEW на PAID и вернул успех.
До следующего изменения в us-east-2 запускаются GetItem по ключу с ConsistentRead=True
и Query по GSI с PK=customer_id, SK=order_id и проекцией status для того же заказа.
Какие результаты возможны для каждого чтения? Отдельно сравните случай, когда два региона одновременно пытаются изменить один item.
```

**Global Tables** реплицируют данные между регионами. Приложение читает и пишет через региональный endpoint своей реплики. Режим выбирают при создании глобальной таблицы. В одной таблице все реплики работают в одном режиме.

- **MREC (multi-Region eventual consistency).** Изменения передаются асинхронно. Строгий `GetItem` в другом регионе может вернуть `NEW`, если региональная реплика ещё не получила `PAID`. Конкурирующие изменения одного item разрешаются по last writer wins, поэтому одно обновление может быть потеряно.
- **MRSC (multi-Region strong consistency).** Успех записи требует синхронной репликации как минимум в ещё один регион. Успешный строгий `GetItem` базовой таблицы на любой реплике увидит `PAID`. Конкурирующая запись одного item из другого региона может завершиться `ReplicatedWriteConflictException`. Условные записи проверяют актуальную версию item.
- **GSI** в обоих режимах обновляется асинхронно. `Query` по GSI может ещё вернуть `NEW`. Режим MRSC не делает индекс строго согласованным.

**Ограничения MRSC.** Преобразовать существующую региональную таблицу можно, пока она пуста и в неё не пишут. Топология состоит из трёх полных реплик или двух реплик и witness в поддерживаемом наборе регионов. LSI, TTL и транзакционные API недоступны. Межрегиональный обмен влияет на задержку записи и строгого чтения. При потере кворума такие запросы могут завершаться ошибкой. У MREC региональная транзакция поддерживается, но её изменения догоняют другие регионы по отдельности (Q22).

При планировании DR проверьте маршрутизацию клиентов и допустимый лаг данных для выбранного режима. Если действуют требования к месту хранения, выбирайте регионы с учётом того, что реплики содержат данные таблицы. [Версия и режимы Global Tables](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/V2globaltables_HowItWorks.html) · [Проектирование Global Tables](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/bp-global-table-design.html)

## Q29. Как устроены backup и PITR?

```text
Таблица MyTable, PITR включён, RecoveryPeriodInDays=7.
DescribeContinuousBackups возвращает:
  EarliestRestorableDateTime = 2026-04-18T12:00:00Z
  LatestRestorableDateTime   = 2026-04-25T11:55:00Z
Приложение удалило данные в 11:57:00 UTC 25 апреля 2026 года.
Можно ли восстановить состояние на 11:56:59 UTC по этим границам?
Что произойдёт с MyTable при восстановлении на доступное время?
```

**On-demand backup** создаёт снимок таблицы по запросу, например перед миграцией.

```bash
aws dynamodb create-backup --table-name MyTable --backup-name backup-1
```

**PITR (Point-in-time recovery)** ведёт непрерывные резервные копии. Настраиваемый период восстановления составляет от 1 до 35 дней. Восстановление с точностью до секунды возможно внутри фактических границ `EarliestRestorableDateTime` и `LatestRestorableDateTime`. Последняя доступная точка обычно отстаёт от текущего времени примерно на пять минут. В примере `11:56:59` пока вне окна, а `11:55:00` доступно. Восстановление создаёт новую таблицу. Исходная `MyTable` сохраняется и переключение клиентов выполняется отдельно.

```bash
aws dynamodb update-continuous-backups \
  --table-name MyTable \
  --point-in-time-recovery-specification PointInTimeRecoveryEnabled=true,RecoveryPeriodInDays=7

aws dynamodb describe-continuous-backups --table-name MyTable

aws dynamodb restore-table-to-point-in-time \
  --source-table-name MyTable \
  --target-table-name MyTable-restored \
  --restore-date-time 2026-04-25T11:55:00Z
```

Дата в команде соответствует учебному сценарию. Для реального восстановления подставьте доступное время из текущего окна. PITR тарифицируется отдельно. Стоимость зависит от размера таблицы и региона. [PITR в DynamoDB](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/PointInTimeRecovery_Howitworks.html) · [Тарифы DynamoDB](https://aws.amazon.com/dynamodb/pricing/)

## Q30. (!) Какие частые ошибки в DynamoDB production?

Большинство этих ошибок — следствие переноса реляционного мышления на DynamoDB. Корень почти всех проблем один: данные спроектированы не под реальные access patterns.

1. **Неудачный выбор PK** — низкая кардинальность ведёт к hot partitions и throttling (Q16).
2. **`Scan` на горячем пути** — медленно и дорого; обычно признак неверной модели (Q18).
3. **Нет проектирования access patterns** — реляционное мышление вместо проектирования от запросов (Q12).
4. **Недооценка цены GSI.** Если изменились только атрибуты вне ключа и проекции GSI, индекс не требует записи. Изменение значения индексного ключа требует удаления старой записи и добавления новой. Размер проекции влияет на стоимость обслуживания индекса и его хранения (Q8). [Расход ёмкости GSI](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/GSI.html#GSI.ThroughputConsiderations)
5. **Items больше 400 KB** — упирается в лимит; нужно дробить или выносить payload в S3 (Q7).
6. **Не включён PITR** — риск безвозвратно потерять данные при ошибке (Q29).
7. **Неверная provisioned capacity** — слишком много означает переплату, слишком мало — throttling (Q14).
8. **Filter вместо key condition** — чтения всё равно оплачиваются, экономии нет (Q20).
9. **Чтение только первой страницы `Query`.** Без `Limit` один вызов всё равно читает до 1 МБ до фильтрации. Если приложению нужна вся выборка, продолжайте по `LastEvaluatedKey`, даже когда текущий `Items` пуст (Q21). [Пагинация DynamoDB](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/Query.Pagination.html)
10. **Лишняя строгая консистентность** — strongly consistent чтение стоит вдвое дороже eventually consistent (Q15).

**Рекомендация:** для глубокого погружения — [The DynamoDB Book by Alex DeBrie](https://www.dynamodbbook.com/).

---

## See also

- [MongoDB](mongodb-interview.md) — альтернативное документное хранилище
- [Cassandra](cassandra-interview.md) — wide-column NoSQL
- [Redis](redis-interview.md) — для кеширования
- [AWS](../cloud/aws-interview.md) — контекст
- [AWS Lambda](../cloud/aws-lambda-interview.md) — триггеры на Streams
- [Serverless](../cloud/serverless-interview.md) — хорошо дружит с DynamoDB
- [Database Architecture](database-architecture-interview.md) — контекст NoSQL
- [Scalability Patterns](../architecture/scalability-patterns-interview.md) — как DynamoDB масштабируется
- [Caching Strategies](../architecture/caching-strategies-interview.md) — DAX
- [Микросервисы](../architecture/microservices-interview.md) — DynamoDB на микросервис
- [Event-driven](../architecture/event-driven-patterns-interview.md) — Streams

- [Apache Cassandra](cassandra-interview.md)
- [ClickHouse](clickhouse-interview.md)
- [CockroachDB](cockroachdb-interview.md)
- [Database Architecture](database-architecture-interview.md)
- [Транзакции и уровни изоляции](database-transactions-interview.md)
- [Elasticsearch](elasticsearch-interview.md)
