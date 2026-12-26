---
title: "Вопросы на собеседовании: Производительность баз данных"
description: "Database performance tuning: indexes, query plans, N+1, connection pooling, EXPLAIN ANALYZE, partitioning, stats, slow query log, pgbench, Aurora"
tags:
  - interview
  - performance
  - database-performance-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Database Performance"
  - "Database Performance interview"
  - "Query optimization"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Производительность баз данных

Производительность базы данных зависит от плана запроса, объёма работы, ожиданий и работы приложения с соединениями. Сценарии ниже используют PostgreSQL 17, если в условии не названы другая версия или технология. Данные и замеры в условиях учебные.

## Полезные ссылки

### Официальная документация

- [PostgreSQL Performance Tuning](https://wiki.postgresql.org/wiki/Performance_Optimization)
- [MySQL Performance Schema](https://dev.mysql.com/doc/refman/8.0/en/performance-schema.html)
- [Use the Index, Luke](https://use-the-index-luke.com/) (Markus Winand)
- [pgtune](https://pgtune.leopard.in.ua/) (config calculator)
- [PostgreSQL EXPLAIN](https://www.postgresql.org/docs/current/sql-explain.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Диагностика**
- [Q1. (!) Как диагностировать slow query?](#q1--как-диагностировать-slow-query)
- [Q2. (!) Чем EXPLAIN отличается от EXPLAIN ANALYZE?](#q2--чем-explain-отличается-от-explain-analyze)
- [Q3. (!) Как читать execution plan?](#q3--как-читать-execution-plan)
- [Q4. Чем различаются Seq Scan, Index Scan и Bitmap Scan?](#q4-чем-различаются-seq-scan-index-scan-и-bitmap-scan)

**Индексы**
- [Q5. (!) Когда индекс помогает, а когда нет?](#q5--когда-индекс-помогает-а-когда-нет)
- [Q6. (!) Как выбрать порядок колонок в составном индексе?](#q6--как-выбрать-порядок-колонок-в-составном-индексе)
- [Q7. Что такое covering index (INCLUDE) и зачем он нужен?](#q7-что-такое-covering-index-include-и-зачем-он-нужен)
- [Q8. Что такое partial index и когда он полезен?](#q8-что-такое-partial-index-и-когда-он-полезен)
- [Q9. Что такое index bloat и как с ним бороться через REINDEX?](#q9-что-такое-index-bloat-и-как-с-ним-бороться-через-reindex)

**N+1 и ORM**
- [Q10. (!) Что такое N+1 problem, как её обнаружить и исправить?](#q10--что-такое-n1-problem-как-её-обнаружить-и-исправить)
- [Q11. Чем различаются JOIN FETCH, subselect и batch size?](#q11-чем-различаются-join-fetch-subselect-и-batch-size)

**Connection management**
- [Q12. (!) Зачем нужен connection pooling?](#q12--зачем-нужен-connection-pooling)
- [Q13. (!) Какие настройки HikariCP важны и как их подбирать?](#q13--какие-настройки-hikaricp-важны-и-как-их-подбирать)
- [Q14. Чем различаются режимы transaction и session pooling в PgBouncer?](#q14-чем-различаются-режимы-transaction-и-session-pooling-в-pgbouncer)

**Партицирование и шардирование**
- [Q15. (!) Когда применять партиционирование таблиц?](#q15--когда-применять-партиционирование-таблиц)
- [Q16. Чем различаются range-, list- и hash-партиционирование?](#q16-чем-различаются-range--list--и-hash-партиционирование)

**Статистика и vacuum**
- [Q17. (!) Зачем нужны ANALYZE и статистика оптимизатора?](#q17--зачем-нужны-analyze-и-статистика-оптимизатора)
- [Q18. Что делают VACUUM, autovacuum и как возникает bloat?](#q18-что-делают-vacuum-autovacuum-и-как-возникает-bloat)

**Конфигурация**
- [Q19. Как настраивать shared_buffers, work_mem и effective_cache_size?](#q19-как-настраивать-shared_buffers-work_mem-и-effective_cache_size)
- [Q20. Как тюнить WAL и checkpoint?](#q20-как-тюнить-wal-и-checkpoint)

**Оптимизация запросов**
- [Q21. (!) В чём проблема пагинации через LIMIT + OFFSET?](#q21--в-чём-проблема-пагинации-через-limit--offset)
- [Q22. Что выбрать: JOIN, подзапрос или EXISTS?](#q22-что-выбрать-join-подзапрос-или-exists)
- [Q23. Что важно знать про производительность window functions?](#q23-что-важно-знать-про-производительность-window-functions)
- [Q24. Чем materialized view отличается от обычного view?](#q24-чем-materialized-view-отличается-от-обычного-view)

**Production**
- [Q25. (!) Когда и как применять read replicas?](#q25--когда-и-как-применять-read-replicas)
- [Q26. (!) Как находить slow queries в prod?](#q26--как-находить-slow-queries-в-prod)
- [Q27. Как нагрузочно тестировать БД (pgbench, sysbench)?](#q27-как-нагрузочно-тестировать-бд-pgbench-sysbench)

## Q1. (!) Как диагностировать slow query?

```text
PostgreSQL 17. APM: у GET /orders p95 = 900 мс, из них около 830 мс занимает SQL.
Шаблон: SELECT * FROM orders WHERE user_id = $1 AND status = $2.
У одного арендатора сотни заказов, у другого сотни тысяч. В тестовой копии
сохранено это распределение. Нужно установить причину и измерить эффект правки.
```

1. Свяжите медленный запрос с пользовательской операцией по APM. Для агрегатов за интервал сравните дельты в `pg_stat_statements`, для отдельного медленного вызова используйте лог с учётом настроек сбора.
2. Воспроизведите на тестовых данных с сопоставимым объёмом, перекосом, индексами и статистикой. Проверьте параметры медленного вызова и обычного. При подготовленных запросах учитывайте generic и custom plan.
3. Получите план и фактические счётчики для выбранных параметров.

```sql
EXPLAIN (ANALYZE, BUFFERS)
SELECT * FROM orders WHERE user_id = 123 AND status = 'PAID';
```

4. Локализуйте расхождение оценки строк, высокий объём работы, временные файлы или ожидания. `Seq Scan` может быть экономичным, `Nested Loop` стоит оценивать вместе с `loops`, а `shared read` требует сверки с I/O-метриками.
5. Проверьте одну гипотезу за раз. Например, при селективном предикате сравните индекс с исходным планом на нескольких типичных параметрах. Сопоставьте execution time, строки, буферы и latency endpoint в повторных прогонах при сопоставимом состоянии кэшей. После выката проверьте также цену изменения для записи.

Если серверное время мало, проверьте ожидание соединения, блокировки, передачу результатов и обработку в приложении. [PostgreSQL 17: Using EXPLAIN](https://www.postgresql.org/docs/17/using-explain.html)

## Q2. (!) Чем EXPLAIN отличается от EXPLAIN ANALYZE?

```text
PostgreSQL 17. На локальной фикстуре orders(id bigint PRIMARY KEY, amount integer)
есть строка (42, 100). Триггеров, последовательностей и внешних побочных эффектов нет.
A: EXPLAIN UPDATE orders SET amount = 200 WHERE id = 42;
B: BEGIN; EXPLAIN (ANALYZE, BUFFERS) UPDATE orders SET amount = 200 WHERE id = 42;
   Затем в той же транзакции SELECT amount FROM orders WHERE id = 42; ROLLBACK;
```

`EXPLAIN` планирует запрос и показывает оценки стоимости и числа выходных строк. Запрос в режиме A не обновляет строку. `ANALYZE` в режиме B запускает исполнитель. В транзакции виден итог `200`, после отката снова `100`. Узел верхнего `Update` без `RETURNING` может показать ноль выходных строк, хотя его дочерний скан нашёл строку и обновление состоялось.

Откат сохраняет исходные данные в этом сценарии. На реальной схеме отдельно учитывайте блокировки, нагрузку, нетранзакционные операции и внешние эффекты триггеров. Сбор таймингов сам добавляет накладные расходы. `TIMING OFF` с `ANALYZE` сохраняет счётчики строк и общее время выполнения без таймингов каждого узла.

- `BUFFERS` показывает обращения к буферам. `shared hit` означает попадание в shared buffers. `shared read` означает загрузку страницы в shared buffers, в том числе из файлового кэша ОС. По этому счётчику нельзя установить число физических чтений с устройства.
- `VERBOSE` добавляет детали, например выходные колонки. `SETTINGS` показывает влияющие на план настройки со значениями, отличными от встроенных. `FORMAT JSON` удобен для программной обработки.
- `WAL` с `ANALYZE` доступен с PostgreSQL 13 и показывает записи, full-page images и байты WAL. В PostgreSQL 17 указывайте `BUFFERS` явно. В PostgreSQL 18 эта опция автоматически включается при `ANALYZE`, если её явно не выключить.

Сравнивайте оценки и факт в одинаковых единицах: строки на вызов узла со строками на вызов, время с временем. [PostgreSQL 17: EXPLAIN](https://www.postgresql.org/docs/17/sql-explain.html), [PostgreSQL 18: EXPLAIN](https://www.postgresql.org/docs/18/sql-explain.html)

## Q3. (!) Как читать execution plan?

```text
PostgreSQL 17, фрагмент EXPLAIN (ANALYZE, BUFFERS), округление для задачи.
Nested Loop  (cost=0.42..410.00 rows=100 width=32) (actual time=0.05..12.00 rows=800 loops=1)
  -> Seq Scan on users  (cost=0.00..5.00 rows=100 width=8) (actual time=0.01..0.10 rows=100 loops=1)
  -> Index Scan using orders_user_idx on orders  (cost=0.42..4.04 rows=1 width=24)
       (actual time=0.01..0.10 rows=8 loops=100)
       Index Cond: (user_id = users.id)
       Buffers: shared hit=380 read=20
```

План устроен как дерево итераторов. Родитель запрашивает строки у дочерних узлов. В `Nested Loop` каждая строка внешнего входа задаёт очередной запуск внутреннего. Узлы с блокирующими фазами, например сортировка или построение хэш-таблицы, сначала потребляют соответствующий вход.

У внутреннего скана оценка 1 строка за запуск, факт в среднем 8. За 100 запусков он выдал около 800 строк. Усреднённое полное время 0,10 мс за запуск даёт около 10 мс суммарно по этому узлу. Не складывайте его с 12 мс родителя: время узла включает работу потомков. `Buffers` уже суммирует обращения по запускам. `read=20` не умножают на 100 и не трактуют как 20 обращений к устройству. `cost=startup..total` измеряется в единицах модели, `width` оценивает ширину строки в байтах.

- `Seq Scan`, `Index Scan`, `Index Only Scan` и пара bitmap-узлов отличаются способом доступа. `Index Cond` задаёт условие индексного поиска, `Filter` отбрасывает строки позже.
- `Hash Join` строит хэш по одному из входов, `Merge Join` использует упорядоченные входы. `Nested Loop` часто выгоден при малом внешнем входе и дешёвом внутреннем.
- `Sort Method: external merge` и temp blocks показывают работу с временными файлами. `Aggregate` и `HashAggregate` агрегируют, `Gather` и `Gather Merge` собирают результаты параллельного плана.

Расхождение строк даёт направление для проверки распределения, условий, статистики и оценок предыдущих узлов. [PostgreSQL 17: Using EXPLAIN](https://www.postgresql.org/docs/17/using-explain.html)

## Q4. Чем различаются Seq Scan, Index Scan и Bitmap Scan?

```text
PostgreSQL 17, orders: 1 млн строк, обычный непокрывающий B-tree по user_id.
A: выбрать одну строку по user_id. B: выбрать тысячи строк, разбросанных по heap.
C: прочитать почти все строки. Во всех случаях SELECT *, без ORDER BY и LIMIT.
Сравните механизмы доступа. Конкретный выбор планировщика зависит от оценок.
```

- `Seq Scan` читает страницы таблицы и применяет фильтр. Это разумный кандидат для C и для компактной таблицы. Для `COUNT(*)` без фильтра возможны и другие планы, например параллельный index-only scan по небольшому индексу.
- `Index Scan` получает адреса строк из индекса и обращается к heap. Малый набор совпадений делает его кандидатом для A. B-tree также может поставить строки в нужном порядке при совместимом `ORDER BY`.
- `Bitmap Index Scan` находит адреса, `Bitmap Heap Scan` посещает подходящие heap-страницы в физическом порядке. Это позволяет объединить обращения к одной странице для B. Соседство страниц и физическое чтение с устройства не гарантированы. Bitmap может быть lossy при ограничении памяти, тогда растёт объём перепроверок. Порядок ключей теряется.
- `Index Only Scan` возможен при наличии всех нужных данных в индексе и поддержке метода доступа. При отсутствии all-visible бита конкретной страницы потребуется heap fetch.

Границу выбора определяют стоимость чтения, корреляция ключа с физическим порядком, доля затронутых страниц, кэш и потребность в порядке. Для настройки `random_page_cost` и `seq_page_cost` измеряйте свою среду, универсального порога по проценту строк нет. [PostgreSQL 17: Using EXPLAIN](https://www.postgresql.org/docs/17/using-explain.html)

## Q5. (!) Когда индекс помогает, а когда нет?

```text
PostgreSQL 17, accounts: 10 млн строк, email text и status text.
Есть B-tree по email, но нет индекса по выражению lower(email).
По условию lower(email) = 'a@example.test' ожидается 1 строка.
По status = 'ACTIVE' ожидается 99% таблицы, запрашиваются все колонки.
```

Упорядоченный индекс может ускорять равенство, диапазон, совместимый порядок, группировку и поиск по условию соединения. В примере обычный ключ `email` не даёт точечного поиска по `lower(email)`. Селективный запрос может использовать ключ по выражению:

```sql
CREATE INDEX accounts_lower_email_idx ON accounts (lower(email));
SELECT * FROM accounts WHERE lower(email) = 'a@example.test';
```

- Для `LIKE '%term%'` обычный B-tree не даёт префиксного диапазона. Для поиска подстроки подходит `pg_trgm`, для поиска по лексемам применяют full-text search.
- В PostgreSQL сравнение `varchar = integer` может завершиться ошибкой отсутствия оператора. Приведите вход к совместимому типу и проверьте, какой оператор и ключ использует план. Приведение самой индексированной колонки к другому типу может потребовать индекса по выражению.
- Для `a = 1 OR b = 2` PostgreSQL может сделать `BitmapOr` двух индексных путей. Переписывание в `UNION ALL` требует исключить двойную выдачу совпавших строк. `UNION` удаляет дубликаты выходной проекции и тоже может поменять смысл.
- Для массовой выборки `ACTIVE` полный обход может быть дешевле heap fetch для почти всех строк. Для редкого и востребованного `DELETED` рассмотрите частичный индекс. `NOT IN` и `<>` оценивайте по данным и семантике NULL.
- `pg_stat_user_indexes.idx_scan` помогает искать кандидатов на ревью. Учитывайте период сбора, редкие задания, реплики и роль индекса в ограничениях.

[PostgreSQL 17: Indexes on Expressions](https://www.postgresql.org/docs/17/indexes-expressional.html), [pg_trgm](https://www.postgresql.org/docs/17/pgtrgm.html)

## Q6. (!) Как выбрать порядок колонок в составном индексе?

```text
PostgreSQL 17, orders: данные многих пользователей с общей временной шкалой.
Q A: WHERE user_id = $1 AND created_at > $2
Q B: WHERE user_id = $1 ORDER BY created_at DESC LIMIT 20
Нужен один B-tree для узкого диапазона пользователя и выдачи B по порядку.
Кандидаты: (user_id, created_at) и (created_at, user_id).
```

`(user_id, created_at)` ограничивает сканирование одним пользователем, затем диапазоном времени. Для B тот же B-tree с порядком ASC допускает обратный обход внутри фиксированного `user_id`. Обратный вариант `(created_at, user_id)` тоже может дать порядок по времени. При этом проверка пользователя не превращает интервал времени всех пользователей в один узкий интервал.

Для PostgreSQL 17 в B-tree `(a,b,c)` ведущие равенства и ограничение по первой следующей колонке задают границы стандартного прохода. Условие по `c` при заданном только `a` может проверяться в индексе, хотя не сужает весь проход до одного непрерывного отрезка по `c`. По одному `b` возможен полный обход индекса. PostgreSQL 18 добавляет B-tree skip scan: планировщик может сделать серию поисков, например при малом числе значений ведущего ключа. Порядок выбирают по фактическим шаблонам чтения и сортировки.

```sql
CREATE INDEX orders_user_date_idx ON orders (user_id, created_at)
INCLUDE (amount, status);
```

`INCLUDE` добавляет данные для выдачи и увеличивает цену хранения и записи. Если данные нужны только части запросов, сравнивайте варианты на этой нагрузке. [PostgreSQL 17](https://www.postgresql.org/docs/17/indexes-multicolumn.html), [PostgreSQL 18](https://www.postgresql.org/docs/18/indexes-multicolumn.html)

## Q7. Что такое covering index (INCLUDE) и зачем он нужен?

```text
PostgreSQL 17. B-tree: CREATE INDEX idx ON orders (user_id) INCLUDE (amount, status);
Запрос: SELECT amount, status FROM orders WHERE user_id = 42;
Планировщик выбрал Index Only Scan в обоих прогонах.
A: все затронутые heap-страницы all-visible. B: на одной странице бит сброшен
после UPDATE, на этой странице есть строки-кандидаты по user_id.
```

`user_id` ищется как ключ, `amount` и `status` берутся из листовых записей. INCLUDE для B-tree доступен с PostgreSQL 11. До этого для покрытия запроса можно было добавить `amount` и `status` как ключи, тогда они влияли бы на порядок. INCLUDE-колонки не входят в ключ уникальности и не задают порядок поиска.

В A индексный скан может проверить all-visible по visibility map и дать `Heap Fetches: 0`. В B тот же тип узла обращается к heap для проверки видимости на соответствующей странице. `VACUUM` может установить all-visible при выполнении условий MVCC. Покрытие и ноль heap fetches проверяются отдельно:

```sql
EXPLAIN (ANALYZE, BUFFERS)
SELECT amount, status FROM orders WHERE user_id = 42;
```

Широкие payload-колонки увеличивают индекс и могут приблизить запись к лимиту размера кортежа. Для B-tree с INCLUDE дедупликация отключена. [PostgreSQL 17: Covering Indexes](https://www.postgresql.org/docs/17/indexes-index-only-scans.html)

## Q8. Что такое partial index и когда он полезен?

```text
PostgreSQL 17, 100 млн orders, 1% в статусе PENDING.
Индекс: CREATE INDEX idx_pending_orders ON orders (created_at) WHERE status = 'PENDING';
A: WHERE status = 'PENDING' AND created_at >= $1
B: WHERE status = $2 AND created_at >= $1, generic plan для произвольного $2.
C: WHERE created_at >= $1, любой статус. Сравните применимость индекса.
```

Индекс содержит подмножество по предикату. A логически гарантирует принадлежность к нему. B при generic plan не даёт такой гарантии, даже если конкретный запуск передаст `PENDING`. Custom plan, которому известно значение параметра, может использовать индекс. C требует строки из других статусов, поэтому не может получить весь результат этим индексом. Применимость индекса и выбор по стоимости проверяют отдельно.

```sql
SELECT id, created_at FROM orders
WHERE status = 'PENDING' AND created_at >= TIMESTAMP '2024-01-01';
```

Полный индекс охватывает 100 млн строк, частичный в этой модели около 1 млн. Это отношение числа строк, а размер на диске зависит и от формата индекса. Цена обслуживания возникает в том числе при переходе строки через предикат. Другие случаи: мягкое удаление (`deleted_at IS NULL`) или малое подмножество активных записей. [PostgreSQL 17: Partial Indexes](https://www.postgresql.org/docs/17/indexes-partial.html)

## Q9. Что такое index bloat и как с ним бороться через REINDEX?

```text
PostgreSQL 17, обычный B-tree orders_user_idx, не exclusion constraint.
После большого цикла UPDATE/DELETE и завершения VACUUM число живых строк прежнее.
В сравнении с свежей копией того же индекса размер и число читаемых страниц выросли.
Запись должна продолжаться, место для второй копии индекса есть.
```

Bloat проявляется как лишние страницы и низкая плотность относительно сопоставимого индекса. Причины включают мёртвые индексные записи, расщепления страниц и динамику записей после очистки. Сравните размер, план и чтение страниц, плотность листьев и fillfactor. Низкая плотность сама по себе не задаёт порог для перестроения.

```sql
SELECT pg_size_pretty(pg_relation_size('orders_user_idx'::regclass));
-- При установленном pgstattuple:
SELECT avg_leaf_density, leaf_fragmentation FROM pgstatindex('orders_user_idx');
REINDEX INDEX CONCURRENTLY orders_user_idx;
```

Обычный `REINDEX` блокирует запись и может блокировать запросы, собирающиеся использовать индекс. Вариант `CONCURRENTLY` с PostgreSQL 12 разрешает обычное чтение и запись, но требует дополнительных проходов, места, ожидания транзакций и всё равно берёт блокировки. Запускайте его вне явного блока транзакции. Для старых версий возможна процедура CREATE INDEX CONCURRENTLY и замена после проверки зависимостей. Инструменты вроде pg_repack имеют свои требования.

Устраните причину: проверьте удержание снимков и autovacuum. HOT-обновление может обойти создание новых записей обычных индексов, если изменяемые колонки не требуют их обновления и новая версия помещается на той же heap-странице. [PostgreSQL 17: REINDEX](https://www.postgresql.org/docs/17/sql-reindex.html), [HOT](https://www.postgresql.org/docs/17/storage-hot.html)

## Q10. (!) Что такое N+1 problem, как её обнаружить и исправить?

```text
Hibernate ORM 6.6, открытая Session, одна транзакция, пустой контекст и L2 cache отключён.
findAll() одним SQL возвращает 100 заказов со 100 разными user_id.
Order.user ленивый, batch fetch отключён, имя требует инициализации User.
Далее для каждого заказа вызывается order.getUser().getName().
```

Первый запрос загружает заказы. Каждая инициализация нового `User` делает ещё один SQL. При заданных условиях получается 101 SQL-выполнение. Если несколько заказов ссылаются на одного пользователя, контекст сеанса может повторно использовать уже загруженную сущность.

```java
List<Order> orders = orderRepo.findAll();
for (Order order : orders) {
    System.out.println(order.getUser().getName());
}
```

Диагностируйте повторяющиеся SQL на одной трассе, по JDBC-логам (например, p6spy) или счётчиком подготовленных JDBC-операторов в изолированном тесте. `Statistics.getQueryExecutionCount()` не является счётчиком всех SQL догрузок. `getPrepareStatementCount()` измеряет подготовку statements и требует контролировать остальные операции теста.

Задайте загрузку нужной связи через `JOIN FETCH` или применимый `EntityGraph` и проверьте SQL. DTO-проекция подходит, если нужны только поля заказа и имя. Batch fetching группирует догрузки. Для коллекций учитывайте размножение SQL-строк и пагинацию, как в Q11. [Hibernate ORM 6.6: Fetching](https://docs.hibernate.org/orm/6.6/userguide/html_single/#fetching)

## Q11. Чем различаются JOIN FETCH, subselect и batch size?

```text
Hibernate ORM 6.6 и PostgreSQL 17. Корневой запрос возвращает 32 Order.
В отдельной пустой Session проверяют каждую стратегию для одной коллекции items.
Коллекции ленивые при отдельных запросах, L2 cache выключен, все 32 коллекции читаются.
Для batch доступны все 32 ключа, размер пачки 16. Отдельно требуется пагинация родителей.
```

- `JOIN FETCH` запрашивает родителей и элементы вместе. При `LEFT JOIN FETCH` сохраняются также родители без элементов. Две независимые коллекции могут перемножить строки, а одновременная fetch-загрузка нескольких bag может быть отклонена Hibernate. Hibernate 6 удаляет дубликаты сущностей из результата fetch join в памяти, SQL-объём при этом остаётся.
- Batch fetching группирует ключи ожидающих инициализации коллекций. При двух полных пачках получается один корневой запрос плюс две догрузки. SQL использует набор ключей, например `IN (...)` или `= ANY (...)` для PostgreSQL. Количество запросов зависит от сессии, кэша, диалекта и порядка чтения. В Hibernate 6.6 задавайте `hibernate.default_batch_fetch_size` или `@BatchSize` на коллекции.
- `@Fetch(FetchMode.SUBSELECT)` позволяет при загрузке роли коллекции переиспользовать условие, по которому получили множество родителей. В примере без пагинации один корневой запрос и одна догрузка этой роли. Сверяйте фактический SQL на ограниченной странице, особенно повторное применение фильтра и границ выборки.

```java
@OneToMany(mappedBy = "order", fetch = FetchType.LAZY)
@Fetch(FetchMode.SUBSELECT)
private List<OrderItem> items = new ArrayList<>();
```

В Hibernate ORM 6.6 fetch join коллекции вместе с limit/offset может привести к пагинации в памяти. `hibernate.query.fail_on_pagination_over_collection_fetch=true` делает такой случай явной ошибкой. Для строгой страницы примените сортировку и limit к корневым ID, затем отдельным запросом загрузите коллекции для этих ID и восстановите порядок. [Hibernate ORM 6.6: Fetching](https://docs.hibernate.org/orm/6.6/userguide/html_single/#fetching)

## Q12. (!) Зачем нужен connection pooling?

```text
PostgreSQL 17, приложение обрабатывает 60 одновременных запросов.
Каждый берёт одно JDBC-соединение на короткую транзакцию.
Пул допускает 12 физических соединений, все прогреты и сейчас заняты.
Сравните с прямым открытием нового соединения для каждого запроса.
```

Пул переиспользует уже открытые сессии, экономя TCP/TLS, аутентификацию и создание backend-процесса. При 12 занятых соединениях следующий клиент ждёт возврата или получает ошибку по таймауту приобретения. Прикладной пул ограничивает соединения этого процесса, суммарный предел по базе считают по всем экземплярам и другим клиентам.

После окончания работы приложение возвращает соединение, обычно через `try-with-resources`. Удержание соединения на время внешнего вызова сокращает доступную ёмкость независимо от скорости SQL. Встроенный HikariCP обслуживает экземпляр приложения, PgBouncer или RDS Proxy могут мультиплексировать подключения от нескольких экземпляров при совместимом режиме. Цель подбора размера: выдержать SLA без насыщения CPU, I/O и блокировок. Проверяйте под типичной и пиковой нагрузкой. [HikariCP 6.3.3: Configuration](https://github.com/brettwooldridge/HikariCP/tree/HikariCP-6.3.3#configuration-knobs-baby)

## Q13. (!) Какие настройки HikariCP важны и как их подбирать?

```text
HikariCP 6.3.3. PostgreSQL разрешает 100 соединений.
20 мест зарезервированы для администрирования и остальных клиентов.
Во время rolling deploy одновременно работают до 10 экземпляров, по одному пулу.
Сейчас maximumPoolSize = 12, connectionTimeout = 500 мс,
hikaricp.connections.pending растёт, замеры времени удержания ещё не собраны.
```

Бюджет сервиса 80 соединений, при десяти равных пулах верхняя граница 8 на экземпляр. Это ограничение, а рабочий размер определяют замером. Рост pending может означать и долгую транзакцию, перегрузку БД или утечку. Увеличение пула сейчас расходует уже превышенный бюджет.

```yaml
spring:
  datasource:
    hikari:
      maximum-pool-size: 8
      minimum-idle: 4
      connection-timeout: 500
      idle-timeout: 600000
      max-lifetime: 1800000
      keepalive-time: 120000
      leak-detection-threshold: 60000
```

- `maximumPoolSize` ограничивает idle и active вместе. `minimumIdle` регулирует запас свободных соединений. Idle timeout действует при `minimumIdle < maximumPoolSize`.
- `connectionTimeout` ограничивает ожидание выдачи соединения. JDBC-ошибка станет HTTP 503 только при соответствующей обработке приложением.
- `maxLifetime` выбирают с учётом предельной длительности на БД и прокси. Занятое соединение выводят из пула после возврата. `keepaliveTime` проверяет idle-соединение и должен быть меньше lifetime.
- `leakDetectionThreshold` логирует подозрительное удержание, не освобождает ресурс. В Micrometer сопоставляйте `hikaricp.connections.active`, `idle`, `pending`, `acquire` и время удержания `usage` с нагрузкой на БД.

[HikariCP 6.3.3](https://github.com/brettwooldridge/HikariCP/tree/HikariCP-6.3.3#configuration-knobs-baby)

## Q14. Чем различаются режимы transaction и session pooling в PgBouncer?

```text
PgBouncer 1.24, PostgreSQL 17. Сервис сохраняет JDBC-соединение между транзакциями.
Один сценарий: SQL PREPARE в T1, SQL EXECUTE в T2 на том же клиенте.
Другой сценарий: параметры JDBC через protocol-level named prepared statements,
max_prepared_statements = 200, долговременного состояния сессии нет.
```

В `session` серверное соединение закреплено за клиентом до отключения. В `transaction` оно возвращается после COMMIT/ROLLBACK, поэтому между T1 и T2 серверная сессия может смениться. `statement` возвращает соединение после команды и не допускает многооператорные транзакции.

В первом сценарии нужен session pooling или отказ от зависимости между T1 и T2. SQL `PREPARE/EXECUTE` не отслеживаются механизмом PgBouncer. Со второй задачей transaction pooling совместим: поддержка именованных подготовленных запросов протокола появилась в PgBouncer 1.21 и включается ненулевым `max_prepared_statements`, без условия PostgreSQL 14+. У pgJDBC `prepareThreshold=0` отключает серверную подготовку, сохраняя параметризацию на JDBC-уровне.

При transaction pooling подходят `SET LOCAL` внутри транзакции и временная таблица `ON COMMIT DROP`. Состояние произвольного `SET`, `LISTEN`, persistent temp table и курсор WITH HOLD требуют совместимого режима. Отправка `NOTIFY` доступна и в transaction pooling.

Путь запроса: экземпляры приложения с HikariCP → PgBouncer → пул PostgreSQL. Лимит клиентских сокетов и лимиты серверных подключений на пул задаются отдельно. [PgBouncer: Features](https://www.pgbouncer.org/features.html), [Configuration](https://www.pgbouncer.org/config.html), [pgJDBC](https://jdbc.postgresql.org/documentation/server-prepare/)

## Q15. (!) Когда применять партиционирование таблиц?

```text
PostgreSQL 17, журнал на 24 месяца. 95% запросов фильтруют occurred_at
полуоткрытым диапазоном одного месяца. Retention удаляет целые старые месяцы,
при этом активные месяцы должны остаться доступны. Поиск по event_id без даты редок.
```

Месячное range-партиционирование совпадает и с фильтром, и с жизненным циклом. Pruning исключает партиции по их границам при планировании или, для поддерживаемых случаев, при исполнении. Удаление или отделение целой партиции меняет структуру таблицы и избегает построчного DELETE. Проверьте блокировки конкретного DDL. В PostgreSQL 17 `DETACH PARTITION CONCURRENTLY` ослабляет блокировку родителя при соблюдении ограничений, в частности без default partition.

```sql
CREATE TABLE logs (occurred_at timestamp NOT NULL, event_id bigint NOT NULL, msg text)
PARTITION BY RANGE (occurred_at);
CREATE TABLE logs_2024_01 PARTITION OF logs
  FOR VALUES FROM ('2024-01-01') TO ('2024-02-01');
CREATE TABLE logs_2024_02 PARTITION OF logs
  FOR VALUES FROM ('2024-02-01') TO ('2024-03-01');
EXPLAIN SELECT event_id FROM logs
WHERE occurred_at >= TIMESTAMP '2024-02-01' AND occurred_at < TIMESTAMP '2024-03-01';
```

Здесь январь отсекается. Поиск по одному event_id может пройти все партиции. Индексы, VACUUM и REINDEX обслуживают отдельные части. Перебор множества частей увеличивает время планирования и потребление памяти. Уникальное или первичное ограничение родителя должно включать все колонки ключа партиционирования. Декларативный RANGE и LIST есть с PostgreSQL 10, HASH с 11. Pg_partman помогает создавать секции заранее. Шардирование решает другую задачу, распределяя данные между узлами. [PostgreSQL 17: Table Partitioning](https://www.postgresql.org/docs/17/ddl-partitioning.html)

## Q16. Чем различаются range-, list- и hash-партиционирование?

```text
PostgreSQL 17. Три независимые таблицы.
A: фильтры по дате и удаление целых месяцев.
B: запросы по region из небольшого фиксированного списка EU, US, APAC.
C: запросы по равенству user_id, пользователей много, нагрузка по ключам
сопоставима, диапазоны user_id не важны. Сопоставьте с range, list и hash.
```

- **Range** размещает A по полуоткрытым интервалам. Верхняя граница исключена, поэтому полночь первого дня февраля принадлежит февральской партиции.
- **List** размещает B по явно перечисленным значениям или группам значений. Можно создать default partition для оставшихся значений. Без неё вставка для непокрытого ключа завершится ошибкой.
- **Hash** распределяет C по остатку хэша ключа PostgreSQL. При модуле 4 нужны остатки 0–3. Это хэш значения, поэтому `user_id % 4` не предсказывает партицию. Один горячий ключ остаётся в одной части. Равенство по полному ключу позволяет отсекать части, диапазоны обычно не дают того же эффекта.

```sql
CREATE TABLE visits (user_id bigint NOT NULL) PARTITION BY HASH (user_id);
CREATE TABLE visits_0 PARTITION OF visits FOR VALUES WITH (MODULUS 2, REMAINDER 0);
CREATE TABLE visits_1 PARTITION OF visits FOR VALUES WITH (MODULUS 2, REMAINDER 1);
```

Можно сочетать уровни, например диапазон по дате и LIST по региону внутри месяца. Увеличение модуля HASH требует перераспределения соответствующих частей. Следите за перекосом и количеством частей. [PostgreSQL 17: Table Partitioning](https://www.postgresql.org/docs/17/ddl-partitioning.html)

## Q17. (!) Зачем нужны ANALYZE и статистика оптимизатора?

```text
PostgreSQL 17, 100 000 строк, col_a и col_b одинаковы в каждой строке,
оба равномерно распределены от 0 до 99. Обычный ANALYZE уже выполнен.
В выборке WHERE col_a = 7 AND col_b = 7 фактически 1 000 строк,
план оценивает около 10. Нужно улучшить оценку для совместного фильтра.
```

`ANALYZE` строит статистику по выборке данных. Планировщик использует размер таблицы, число различных значений, наиболее частые значения, гистограммы, долю NULL и среднюю ширину. Значения доступны в `pg_stats`. Устаревшие данные исправляются повторным сбором, но свежая одноколоночная статистика примера всё ещё даёт ошибку при оценке независимых предикатов: 100 000 × 0,01 × 0,01 = 10.

```sql
CREATE STATISTICS pair_dep (dependencies, ndistinct) ON col_a, col_b FROM events;
ANALYZE events;
EXPLAIN SELECT * FROM events WHERE col_a = 7 AND col_b = 7;
```

`dependencies` применимы к равенствам с константами в такой задаче. `ndistinct` помогает с оценкой числа разных комбинаций, например для GROUP BY, а multivariate MCV хранит частые сочетания. Расширенная статистика доступна с PG 10, MCV с PG 12. Оценки join, диапазонов и равенств между колонками имеют другие ограничения.

`default_statistics_target` по умолчанию 100 в PG 17. Его повышают точечно, оценивая цену сбора. Для auto-analyze учитывают базовый порог и долю: `autovacuum_analyze_threshold + autovacuum_analyze_scale_factor × reltuples`. [PostgreSQL 17: Planner Statistics](https://www.postgresql.org/docs/17/planner-stats.html), [Multivariate Statistics Examples](https://www.postgresql.org/docs/17/multivariate-statistics-examples.html)

## Q18. Что делают VACUUM, autovacuum и как возникает bloat?

```text
PostgreSQL 17. Сеанс A держит старый REPEATABLE READ snapshot, где строки ещё видны.
Сеанс B удалил эти строки и зафиксировал транзакцию. Обычный VACUUM запущен
до завершения A. Таблица продолжает обслуживать чтение и запись.
Нужно понять, что мешает очистке и когда можно переиспользовать место.
```

Снимок A удерживает горизонт видимости, поэтому VACUUM не может убрать нужные A версии. После завершения A при отсутствии других удерживающих снимков обычный VACUUM сможет очистить эти версии и передать место для повторного использования. Возврат места ОС обычно ограничен пустыми страницами в конце файла и подходящей блокировкой. При обычном VACUUM чтение и запись в основном продолжаются. `VACUUM FULL` переписывает таблицу, требует дополнительного места и `ACCESS EXCLUSIVE`, блокируя чтение и запись.

Autovacuum выполняет очистку и запускает auto-analyze по своим условиям. Есть отдельные пороги для DELETE/UPDATE, вставок, статистики и возраста XID. Freeze защищает от неверной интерпретации старых версий при обороте 32-битных XID. Следите за `age(relfrozenxid)`, `n_dead_tup`, последними запусками и отставанием. Для поиска удерживающего снимка проверьте `backend_xmin`, давность транзакции, prepared transactions и горизонты replication slots. Одного состояния `idle in transaction` недостаточно.

```sql
SELECT pid, backend_xmin, xact_start, state
FROM pg_stat_activity
WHERE backend_xmin IS NOT NULL
ORDER BY age(backend_xmin) DESC;
-- Пример индивидуального порога после измерений:
ALTER TABLE events SET (autovacuum_vacuum_scale_factor = 0.05);
```

Bloat оценивайте по фактическим страницам и динамике, например через pgstattuple. [PostgreSQL 17: Routine Vacuuming](https://www.postgresql.org/docs/17/routine-vacuuming.html)

## Q19. Как настраивать shared_buffers, work_mem и effective_cache_size?

```text
PostgreSQL 17, 32 GiB RAM. 10 сессий одновременно выполняют по две сортировки
и одной hash-операции. В модели все три узла активны одновременно и используют
полные бюджеты; parallel workers нет. work_mem = 32 MB, hash_mem_multiplier = 2.
Сравните с shared_buffers = 8 GB и effective_cache_size = 24 GB.
```

`shared_buffers` выделяет общий кэш страниц. 25% RAM на выделенном сервере можно взять как стартовый ориентир и измерить результат с учётом файлового кэша ОС. `effective_cache_size` оценивает доступный для запроса кэш ОС и БД для расчёта стоимости плана. Он не резервирует 24 GB.

`work_mem` задаёт базовый бюджет отдельной сортировки или хэш-операции. В заданной модели 10 × (2 × 32 + 32 × 2) = 1280 MiB. Это оценка активных узлов, без прочей памяти и накладных расходов. Параллельные процессы могут добавить бюджеты, а отсутствие одновременного исполнения уменьшает сумму. Реальный пик проверяйте по плану и измерениям.

```sql
BEGIN;
SET LOCAL work_mem = '64MB';
EXPLAIN (ANALYZE, BUFFERS) SELECT * FROM orders ORDER BY amount;
ROLLBACK;
```

`maintenance_work_mem` применяется к операциям обслуживания. Для autovacuum учтите `autovacuum_work_mem` и число воркеров. `wal_buffers` обслуживает записи WAL. Автоматический размер в PG 17 равен 1/32 shared buffers с нижней границей 64 kB и верхней в один WAL-сегмент, обычно 16 MB. pgtune даёт отправную точку, которую проверяют на нагрузке. [PostgreSQL 17: Resource Consumption](https://www.postgresql.org/docs/17/runtime-config-resource.html), [WAL](https://www.postgresql.org/docs/17/runtime-config-wal.html)

## Q20. Как тюнить WAL и checkpoint?

```text
PostgreSQL 17. Во время длительной записи checkpoint_timeout = 5 min,
max_wal_size = 1 GB. Checkpoint log регулярно показывает причину WAL,
интервалы около 1 min и рост p99 записи в эти периоды. Ручных CHECKPOINT нет.
Бюджет диска и допустимое время восстановления надо сохранить.
```

WAL должен быть сохранён до записи соответствующей изменённой страницы данных. Checkpoint записывает нужные грязные страницы и задаёт точку, с которой начинается replay после сбоя. Архивация и репликация могут удерживать более старые сегменты.

- `max_wal_size` является мягким порогом, влияющим на частоту checkpoint. При подтверждённой причине WAL тестируйте его изменение и измеряйте I/O, объём `pg_wal` и время восстановления. Увеличение `checkpoint_timeout` не устраняет срабатывание по WAL.
- `checkpoint_completion_target` (по умолчанию 0,9 в PG 17) растягивает запись. `min_wal_size` влияет на запас перерабатываемых сегментов.
- `synchronous_commit=on` при `fsync=on` ждёт локального сброса WAL и, если настроена синхронная репликация, нужных подтверждений standby. `remote_write` ждёт записи на уровне ОС standby, `remote_apply` ждёт применения. `off` может потерять недавно подтверждённые транзакции при сбое. Для возобновляемой загрузки применяйте его только в рамках явно принятого риска.
- `wal_level` задаёт детализацию WAL. Для логической репликации нужен `logical`. Архивация нужна для PITR вместе с базовой копией. `wal_keep_size` с PG 13 задаёт минимальный запас для standby, а слоты удерживают нужный WAL в пределах настроек и доступного места.

В PG 17 сверяйте `pg_stat_checkpointer.num_requested`, `num_timed`, время записи и синхронизации с причиной в журнале. В PG 16 счётчики checkpoint находились в `pg_stat_bgwriter`. [PostgreSQL 17: WAL Configuration](https://www.postgresql.org/docs/17/wal-configuration.html), [Monitoring Statistics](https://www.postgresql.org/docs/17/monitoring-stats.html)

## Q21. (!) В чём проблема пагинации через LIMIT + OFFSET?

```text
PostgreSQL 17. orders(id bigint PRIMARY KEY, created_at timestamp NOT NULL).
B-tree (created_at DESC, id DESC), фильтров нет. Нужна следующая страница из 20 строк.
Порядок ORDER BY created_at DESC, id DESC; метки времени могут совпадать.
OFFSET = 10 000. Последняя показанная строка имеет ключ ('2024-01-15 10:00', 1234).
Для сравнения объёма работы снимок и ключи строк считаем неизменными.
```

OFFSET пропускает 10 000 уже полученных выходных строк. В модели упорядоченного индексного прохода при достаточном числе строк нижний узел отдаёт 10 020 строк. Доступ к heap и число прочитанных страниц отслеживаются отдельно.

```sql
SELECT id, created_at FROM orders
ORDER BY created_at DESC, id DESC LIMIT 20 OFFSET 10000;

SELECT id, created_at FROM orders
WHERE (created_at, id) < (TIMESTAMP '2024-01-15 10:00', 1234::bigint)
ORDER BY created_at DESC, id DESC LIMIT 20;
```

Второй запрос позиционируется по составному ключу. `id` разрешает повторы `created_at`, строгое сравнение исключает последнюю строку предыдущей страницы. Цена индексного поиска и выдачи страницы зависит от плана, а работа не растёт линейно с номером страницы. Для случайного перехода к странице нужен заранее известный ключ или отдельный механизм. `pg_class.reltuples` даёт приблизительное число строк таблицы, без учёта произвольного фильтра.

Keyset менее чувствителен к вставке перед курсором. Смена ключа сортировки и новые снимки всё ещё могут менять набор между страницами. [PostgreSQL 17: LIMIT and OFFSET](https://www.postgresql.org/docs/17/queries-limit.html), [Row Comparison](https://www.postgresql.org/docs/17/functions-comparisons.html#ROW-WISE-COMPARISON)

## Q22. Что выбрать: JOIN, подзапрос или EXISTS?

```text
PostgreSQL 17. orders(id, user_id): (10, 1), (20, 2), (30, 3); user_id NOT NULL.
eligible(user_id): (1), (1), (NULL), ограничения уникальности нет.
Сравните результат SELECT o.id для JOIN по user_id, IN и EXISTS.
Отдельно сравните отрицания NOT IN и NOT EXISTS с теми же данными.
```

```sql
SELECT o.id FROM orders o JOIN eligible e ON e.user_id = o.user_id;
SELECT o.id FROM orders o WHERE o.user_id IN (SELECT user_id FROM eligible);
SELECT o.id FROM orders o WHERE EXISTS (
    SELECT 1 FROM eligible e WHERE e.user_id = o.user_id
);
```

JOIN возвращает 10 дважды, поскольку есть две подходящие строки. IN и EXISTS возвращают 10 один раз. Для 20 и 30 `IN` даёт UNKNOWN из-за NULL справа, `EXISTS` даёт false. После отрицания `NOT IN` не возвращает ни одной строки, а `NOT EXISTS` возвращает 20 и 30. При уникальном и ненулевом ключе справа положительное соединение с проекцией только `o.id` эквивалентно положительной проверке принадлежности.

Планировщик может реализовать IN и EXISTS как semi join, а NOT EXISTS как anti join. Тип соединения и быстродействие проверяют на реальном распределении. EXISTS позволяет прекратить поиск первого совпадения, хотя физический план может сначала построить хэш. JOIN нужен, когда важна кратность совпадений или колонки обеих сторон. [PostgreSQL 17: Subquery Expressions](https://www.postgresql.org/docs/17/functions-subquery.html)

## Q23. Что важно знать про производительность window functions?

```text
PostgreSQL 17. orders содержит 5 млн строк, created_at и id NOT NULL.
ROW_NUMBER() OVER (PARTITION BY user_id ORDER BY created_at DESC, id DESC)
принимает все строки. Наблюдается Sort Method: external merge, Disk: 480 MB.
Сравните B-tree (user_id, created_at, id) и (user_id ASC, created_at DESC, id DESC).
```

Оконная функция сохраняет строки и добавляет значение для каждой. В данном случае `WindowAgg` требуется вход по `user_id`, затем по убыванию `created_at, id`. Второй индекс может дать нужный смешанный порядок целиком. Прямой обход первого даёт всё по возрастанию, обратный меняет направление всех ключей. Частичный порядок по `user_id` может помочь incremental sort. Планировщик всё равно сравнивает стоимость индексного пути и сортировки.

```sql
SELECT user_id, id, amount,
       ROW_NUMBER() OVER (PARTITION BY user_id ORDER BY created_at DESC, id DESC) AS rn,
       SUM(amount) OVER (PARTITION BY user_id) AS total
FROM orders;
```

Разные определения окна могут потребовать несколько стадий обработки. Итоговый порядок результата задаётся внешним ORDER BY. При ORDER BY рамка по умолчанию включает все строки до последней строки с тем же значением порядка, что и текущая. Когда ORDER BY отсутствует, рамка по умолчанию охватывает всю секцию. Для предыдущих шести строк и текущей задайте `ROWS BETWEEN 6 PRECEDING AND CURRENT ROW` и однозначный порядок.

Для задачи «одна строка на пользователя» сравните `DISTINCT ON (user_id)` с тем же ORDER BY. Сокращайте вход только при сохранении семантики окна. Предварительная агрегация меняет гранулярность, а `AS MATERIALIZED` для CTE с PostgreSQL 12 может ограничить оптимизацию. [PostgreSQL 17: Window Functions](https://www.postgresql.org/docs/17/tutorial-window.html), [Indexes and ORDER BY](https://www.postgresql.org/docs/17/indexes-ordering.html)

## Q24. Чем materialized view отличается от обычного view?

```text
PostgreSQL 17, READ COMMITTED. В orders для user_id = 7 сумма 100.
Созданы обычный view и заполненный materialized view по SUM(amount) GROUP BY user_id.
На materialized view есть обычный UNIQUE INDEX (user_id) без WHERE.
Другой сеанс добавил amount = 25 и сделал COMMIT. Сравните чтение после коммита
до REFRESH и после завершившегося REFRESH MATERIALIZED VIEW CONCURRENTLY.
```

Обычное представление хранит определение запроса. SELECT работает со снимком текущего оператора и в данной задаче видит 125. Материализованное представление хранит результат с предыдущего заполнения и до обновления выдаёт 100. После успешного refresh при отсутствии других изменений оно выдаёт 125.

```sql
CREATE VIEW user_summary AS
SELECT user_id, SUM(amount) AS total FROM orders GROUP BY user_id;

CREATE MATERIALIZED VIEW user_summary_mv AS
SELECT user_id, SUM(amount) AS total FROM orders GROUP BY user_id;
CREATE UNIQUE INDEX ON user_summary_mv (user_id);
REFRESH MATERIALIZED VIEW CONCURRENTLY user_summary_mv;
```

Обычный REFRESH может блокировать чтение. CONCURRENTLY позволяет читать старое состояние во время обновления. Оно требует уже заполненного представления и уникального индекса на обычных колонках, охватывающего все строки. Одно представление обновляется одним refresh за раз. В ядре PostgreSQL 17 оба варианта вычисляют запрос заново. При ограничении на свежесть измерьте время обновления и рассмотрите обслуживаемую приложением агрегатную таблицу, CDC или подходящее расширение. Читающая реплика распределяет вычисление, а материализованный результат устраняет повтор этого вычисления для читателей. [PostgreSQL 17: REFRESH MATERIALIZED VIEW](https://www.postgresql.org/docs/17/sql-refreshmaterializedview.html)

## Q25. (!) Когда и как применять read replicas?

```text
PostgreSQL 17, физическая асинхронная streaming replication. Запись подтверждена
primary, но выбранный standby ещё не проиграл WAL этой транзакции.
Следующий запрос должен увидеть запись; отчёт по каталогу допускает задержку
до 30 секунд. У приложения отдельные writer и reader подключения.
```

Чтение с primary в новом снимке после COMMIT обеспечивает требование для немедленного чтения. Для чтения со standby можно передать нижнюю границу WAL, полученную на primary после фиксации, дождаться `pg_last_wal_replay_lsn()` не ниже этой границы на выбранной реплике и затем открыть подходящий снимок. Это требует ограниченного ожидания и ветки возврата на primary. TTL привязки к primary полезен как эвристика, но сам по себе не гарантирует, что любая реплика догнала запись.

Отчёт может использовать реплику, удовлетворяющую бюджету устаревания. На primary смотрите `pg_stat_replication`, различайте sent, write, flush и replay, а также дельту WAL и момент измерения. Поля lag не дают прогноз времени догоняния. Слоты отвечают за удержание WAL и требуют отдельного контроля диска. `readOnly=true` в приложении само по себе не настраивает выбор реплики.

Физический hot standby обслуживает чтение, логическая репликация имеет другой контракт и переносит изменения выбранных таблиц. `synchronous_commit=remote_apply` может дать более строгую видимость на подтвердившем синхронном standby. Это не распространяется на произвольный reader, а RPO зависит от политики подтверждения и выбора узла при failover. В Aurora реплики внутри кластера используют общее хранилище, но условия чтения и наблюдаемый лаг всё равно важны. [PostgreSQL 17: Warm Standby](https://www.postgresql.org/docs/17/warm-standby.html), [Amazon Aurora Replication](https://docs.aws.amazon.com/AmazonRDS/latest/AuroraUserGuide/Aurora.Replication.html)

## Q26. (!) Как находить slow queries в prod?

```text
PostgreSQL 17. pg_stat_statements включён, счётчики не сбрасывались.
Дельты за 10 минут: SQL A 20 000 вызовов × 8 мс, SQL B 10 вызовов × 900 мс.
Нужно отдельно найти основной вклад в суммарное время, медленные отдельные
вызовы B и запросы, ожидающие прямо сейчас. Доступ к диагностике авторизован.
```

За десять минут A занял 20 000 × 8 мс = 160 с, B занял 10 × 900 мс = 9 с. Если цель в том, чтобы сократить суммарное время выполнения, начните с A. У B выше среднее время вызова. Из среднего нельзя узнать, какие именно вызовы были медленными.

**Вклад за интервал.** На одном сервере в одной диагностической сессии с автоматической фиксацией снимите все доступные ключи в начале и в конце интервала. Для сравнения запросов других пользователей нужны права на чтение их `queryid`, например роль `pg_read_all_stats`. В примере используется версия расширения `pg_stat_statements` из PostgreSQL 17 с полем `stats_since`. Для работы расширения нужны загрузка через `shared_preload_libraries` и установка SQL-интерфейса через `CREATE EXTENSION` в диагностической базе.

```sql
CREATE TEMP TABLE snap_start AS
SELECT dbid, userid, queryid, toplevel, stats_since, calls, total_exec_time
FROM pg_stat_statements;

-- Через 10 минут в той же сессии
CREATE TEMP TABLE snap_end AS
SELECT dbid, userid, queryid, toplevel, stats_since, calls, total_exec_time
FROM pg_stat_statements;

WITH delta AS (
    SELECT dbid, userid, queryid, toplevel,
           e.calls - s.calls AS n,
           e.total_exec_time - s.total_exec_time AS elapsed_ms
    FROM snap_start s JOIN snap_end e USING (dbid, userid, queryid, toplevel)
    WHERE e.stats_since = s.stats_since
      AND e.calls > s.calls
      AND e.total_exec_time >= s.total_exec_time
)
SELECT dbid, userid, queryid, toplevel, n, elapsed_ms, elapsed_ms / n AS mean_ms
FROM delta
ORDER BY elapsed_ms DESC, dbid, userid, queryid, toplevel
LIMIT 20;
```

Проверьте порядок действий на 22 ключах. У двадцати старых запросов было и осталось по 1 000 с. У A счётчик вырос с 1 до 161 с, у B с 1 до 10 с. По накопленному времени оба дважды оказались бы за пределами первой двадцатки. По приросту A занимает первое место, B второе.

Запрос ранжирует только сопоставимые ключи с завершёнными вызовами. Новый или вытесненный ключ отсутствует в одном из снимков. При сбросе или повторном создании записи может измениться `stats_since`, даже если новые значения уже превысили старые. Проверьте такие строки отдельно через `FULL JOIN` по тем же четырём полям. Без подтверждения непрерывности сбора нельзя подставлять ноль вместо неизвестного начала или считать рейтинг полным.

**Текущие ожидания.** В отдельном запросе посмотрите, какие активные процессы сейчас ждут события.

```sql
SELECT pid, statement_timestamp() - query_start AS query_age,
       wait_event_type, wait_event
FROM pg_stat_activity
WHERE state = 'active' AND wait_event IS NOT NULL
  AND pid <> pg_backend_pid();
```

`query_age` показывает возраст запроса. Длительность самого ожидания по нему определить нельзя. Чтобы оставить только долгие запросы среди ожидающих, добавьте `AND query_start < statement_timestamp() - interval '5 seconds'`. Так вы потеряете запрос, который стартовал две секунды назад и уже ждёт блокировку. Если нужны все долгие активные запросы, замените условие `wait_event IS NOT NULL` фильтром возраста. [PostgreSQL 17: pg_stat_activity](https://www.postgresql.org/docs/17/monitoring-stats.html#MONITORING-PG-STAT-ACTIVITY-VIEW)

**Отдельные вызовы B.** Сопоставьте записи журнала медленных запросов с трассировками APM. При `log_min_duration_statement = '500ms'` завершившийся оператор длительностью 900 мс попадёт в журнал, а при пороге 1 с этот вызов можно пропустить. Для MySQL 8.0 похожие задачи решают slow query log и агрегаты Performance Schema. Учитывайте параметры доступа и объём логов, не отправляйте чувствительный SQL во внешние визуализаторы.

```sql
LOAD 'auto_explain';
SET auto_explain.log_min_duration = '1s';
SET auto_explain.sample_rate = 0.1;
SET auto_explain.log_analyze = on;
SET auto_explain.log_timing = off;
SET auto_explain.log_buffers = on;
```

Это пример для выделенной диагностической сессии. auto_explain может добавлять накладные расходы и к операторам, которые в итоге не попали в лог из-за порога. План тяжелого запроса исследуйте на тестовой копии с типичными параметрами. [PostgreSQL 17: pg_stat_statements](https://www.postgresql.org/docs/17/pgstatstatements.html), [auto_explain](https://www.postgresql.org/docs/17/auto-explain.html), [MySQL 8.0: Slow Query Log](https://dev.mysql.com/doc/refman/8.0/en/slow-query-log.html)

## Q27. Как нагрузочно тестировать БД (pgbench, sysbench)?

```text
Изолированный PostgreSQL 17, синтетические данные с тем же объёмом и перекосом.
Цель: 2 000 транзакций/с при p99 ≤ 60 мс. Смесь 70% чтений и 30% записей.
В прогоне 2 000 TPS задано планом генератора, а фактически завершено 1 450 TPS.
Клиентский CPU 100%, серверный 30%, ошибок БД нет. Как проверить предел БД?
```

Цифры показывают, что сначала нужно снять ограничение генератора. Разнесите генератор и сервер, проверьте клиентские потоки, сеть и фактический темп. После этого повторите прогон с тем же профилем и сопоставьте p99, успешные TPS, ошибки, отставание от расписания и ожидания на БД. Для измерения ёмкости ступенчато повышайте нагрузку и ищите предел при заданном SLO. Проверьте также время прогрева, настройки пула, локальность данных, объём WAL, I/O и блокировки.

```bash
# testdb: отдельная локальная БД. Инициализация создаёт таблицы pgbench.
pgbench -i -s 100 testdb
pgbench -c 50 -j 4 -T 60 -l testdb
# Собственные сценарии read.sql и write.sql с весами 70 и 30
pgbench -c 50 -j 4 -T 60 -R 2000 -l -f read.sql@70 -f write.sql@30 testdb
```

Первый прогон использует встроенную TPC-B-подобную нагрузку без внешней сертификации. `-R` задаёт целевой темп, `-l` сохраняет измерения отдельных транзакций для расчёта процентилей. В rate-limited режиме учитывайте schedule lag. Для сценария чтения подставляйте распределение реального трафика, например начинайте с воспроизводимой выборки:

```sql
\set uid random(1, 10000)
SELECT id, name FROM users WHERE id = :uid;
```

Для sysbench 1.0 с драйвером pgsql можно использовать `oltp_read_write` с фазами `prepare`, `run`, `cleanup` на отдельной тестовой БД. Сценарий и настройки нужно сверить со своей нагрузкой. HammerDB даёт стандартные OLTP-сценарии, k6 или JMeter измеряют путь через приложение. [PostgreSQL 17: pgbench](https://www.postgresql.org/docs/17/pgbench.html), [sysbench](https://github.com/akopytov/sysbench)

## See also

- [JVM Performance Tuning](jvm-performance-tuning-interview.md) (application side)
- [Application Profiling](application-profiling-interview.md) (JFR, async-profiler)
- [Caching Strategies](../architecture/caching-strategies-interview.md) (reduce DB load)
- [PostgreSQL](../databases/postgresql-interview.md) (deeper DB-specific questions)
- [Hibernate](../databases/hibernate-interview.md) (ORM performance patterns (N+1))
- [Database Architecture](../databases/database-architecture-interview.md) (replication, sharding)
- [Caching Performance](caching-performance-interview.md) (cache tuning)
- [Performance Testing](performance-testing-interview.md) (methodology, tools)
- [Memory Management](memory-management-interview.md) (JVM ↔ DB interplay)
- [Consistency Patterns](../architecture/consistency-patterns-interview.md) (read replicas trade-offs)

- [Caching Performance](caching-performance-interview.md)
- [JVM Performance Tuning](jvm-performance-tuning-interview.md)
- [Memory Management](memory-management-interview.md)
- [Network Performance](network-performance-interview.md)
- [Performance Testing](performance-testing-interview.md)
