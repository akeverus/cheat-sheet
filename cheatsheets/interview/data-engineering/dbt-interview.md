---
title: "Вопросы на собеседовании: dbt"
description: "dbt (data build tool): SQL transformations в data warehouse, models, tests, документация, macros, refs, sources, materializations (table, view, incremental), dbt Cloud vs Core"
tags:
  - interview
  - data-engineering
  - dbt-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "dbt"
  - "dbt interview"
  - "data build tool interview"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `dbt`

`dbt (data build tool)` управляет преобразованиями данных на целевой платформе. В теме основной контекст: dbt Core 1.10.15 и SQL-модели. Если результат зависит от адаптера, стратегии или версии хранилища, они указаны в примере.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [dbt Documentation](https://docs.getdbt.com/)
- [dbt Best Practices](https://docs.getdbt.com/best-practices)
- [dbt vs Airflow Comparison](https://www.getdbt.com/blog/dbt-airflow-comparison)
- [Data Engineering with dbt — Books](https://www.packtpub.com/product/data-engineering-with-dbt/9781803246284)
- [dbt Discourse](https://discourse.getdbt.com/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое dbt?](#q1--что-такое-dbt)
- [Q2. (!) ETL vs ELT — какой подход у dbt?](#q2--etl-vs-elt--какой-подход-у-dbt)
- [Q3. (!) Чем dbt отличается от Airflow?](#q3--чем-dbt-отличается-от-airflow)
- [Q4. Чем отличаются dbt Core и dbt Cloud?](#q4-чем-отличаются-dbt-core-и-dbt-cloud)

**Models**
- [Q5. (!) Что такое model в dbt?](#q5--что-такое-model-в-dbt)
- [Q6. (!) ref() и source() — что и зачем?](#q6--ref-и-source--что-и-зачем)
- [Q7. (!) Способы материализации: table, view, incremental, ephemeral?](#q7--способы-материализации-table-view-incremental-ephemeral)
- [Q8. Snapshot — что это?](#q8-snapshot--что-это)

**Конфигурация**
- [Q9. (!) Что задаётся в dbt_project.yml?](#q9--что-задаётся-в-dbt_projectyml)
- [Q10. profiles.yml — как описываются подключения к хранилищу?](#q10-profilesyml--как-описываются-подключения-к-хранилищу)
- [Q11. Какие БД поддерживаются (adapters)?](#q11-какие-бд-поддерживаются-adapters)

**Тесты**
- [Q12. (!) Какие тесты встроены в dbt?](#q12--какие-тесты-встроены-в-dbt)
- [Q13. Как написать собственный тест данных?](#q13-как-написать-собственный-тест-данных)
- [Q14. Что даёт пакет dbt-utils?](#q14-что-даёт-пакет-dbt-utils)

**Macros и Jinja**
- [Q15. (!) Macros — что это?](#q15--macros--что-это)
- [Q16. Как работает шаблонизация Jinja в dbt?](#q16-как-работает-шаблонизация-jinja-в-dbt)
- [Q17. Что такое hooks (on-run-start, post-hook)?](#q17-что-такое-hooks-on-run-start-post-hook)

**Документация и lineage**
- [Q18. (!) dbt docs — что генерирует?](#q18--dbt-docs--что-генерирует)
- [Q19. (!) Что такое data lineage в dbt?](#q19--что-такое-data-lineage-в-dbt)

**Команды и workflow**
- [Q20. (!) Основные dbt команды?](#q20--основные-dbt-команды)
- [Q21. (!) Чем dbt run отличается от dbt build?](#q21--чем-dbt-run-отличается-от-dbt-build)
- [Q22. Selectors — как выбирать, какие модели запускать?](#q22-selectors--как-выбирать-какие-модели-запускать)

**Best practices**
- [Q23. (!) Слоистая архитектура: staging, intermediate, marts?](#q23--слоистая-архитектура-staging-intermediate-marts)
- [Q24. (!) Incremental models — в чём особенности?](#q24--incremental-models--в-чём-особенности)
- [Q25. Что такое семантический слой (Semantic Layer)?](#q25-что-такое-семантический-слой-semantic-layer)

**Production**
- [Q26. (!) Как развернуть dbt в production?](#q26--как-развернуть-dbt-в-production)
- [Q27. (!) Как интегрируют dbt с Airflow?](#q27--как-интегрируют-dbt-с-airflow)
- [Q28. Какие минусы dbt?](#q28-какие-минусы-dbt)

## Q1. (!) Что такое dbt?

```text
Заказы уже загружены в Snowflake. Команда хранит SQL в Git и хочет по одному
проекту собирать витрины, проверять данные и отслеживать зависимости моделей.
```

**dbt (data build tool)** управляет трансформациями в хранилище. В SQL-моделях описывают запросы, а dbt разворачивает Jinja, определяет зависимости и через адаптер отправляет SQL целевой платформе. Адаптер и материализация определяют, какие операции над таблицами или представлениями потребуются.

К моделям привязывают проверки качества данных и описания. Граф зависимостей, код и YAML можно ревьюить и использовать в CI. В типичном ELT-процессе загрузчик сначала доставляет исходные данные, после чего dbt строит модели. Для некоторых адаптеров доступны и [Python-модели](https://docs.getdbt.com/docs/build/python-models).

## Q2. (!) ETL vs ELT — какой подход у dbt?

```text
Поток A. Заказы очищает отдельный сервис, затем он пишет очищенные данные в DWH.
Поток B. Загрузчик пишет исходные заказы в DWH, затем там выполняется SQL очистки.
На каком участке и в каком потоке применим обычный проект dbt?
```

В потоке A преобразование выполняется до загрузки в целевое хранилище, это **ETL**. В потоке B данные сначала попадают в слой raw, а затем хранилище выполняет трансформацию, это **ELT**. dbt управляет шагом T в потоке B.

Один конвейер может сочетать оба подхода. Например, загрузчик убирает чувствительные поля перед записью в raw, а dbt потом рассчитывает выручку по регионам. Вычисления внутри DWH используют его ресурсы и тарификацию. Решение о месте очистки зависит от требований к хранению исходных данных и стоимости обработки.

## Q3. (!) Чем dbt отличается от Airflow?

```text
Каждое утро внешний загрузчик должен завершить импорт заказов. После него
нужно построить SQL-витрины в DWH, проверить их и уведомить команду.
У импорта и SQL-моделей разные исполнители и правила повтора.
```

**Airflow** планирует и связывает задачи разных систем. **dbt Core** управляет графом моделей внутри проекта и выполняет трансформации и проверки через адаптер. Airflow может запустить dbt только после успешного импорта, а dbt сам определит порядок SQL-моделей по зависимостям.

Например, DAG Airflow выполняет загрузку, запускает `dbt build` и сообщает об ошибке. Загрузчик передаёт данные, воркер запускает клиент dbt, хранилище выполняет SQL. Расписание принадлежит Airflow, а тесты данных объявляются в dbt-проекте.

## Q4. Чем отличаются dbt Core и dbt Cloud?

```text
У команды A уже есть Airflow, CI и среда для запуска CLI. Команде B нужны
браузерная IDE, управляемое расписание и история запусков с логами.
Обе команды поддерживают SQL-модели в Git.
```

**dbt Core** предоставляет CLI с открытым исходным кодом. Команда выбирает его версию и адаптер, разворачивает среду исполнения и отвечает за расписание и хранение артефактов.

**dbt Cloud**, в актуальной документации [dbt platform](https://docs.getdbt.com/docs/platform/about-platform/dbt-platform-features), предоставляет управляемые задания, Studio IDE, CI, логи и документацию. Возможности зависят от плана и конфигурации. Например, команда A может запускать Core своим оркестратором, а команда B использовать задания платформы. Название платформы само по себе не определяет версию или движок исполнения задания.

## Q5. (!) Что такое model в dbt?

```sql
-- models/marts/customer_orders.sql, dbt Core 1.10.15
-- Модели stg_customers и stg_orders существуют, alias не задан.
{{ config(materialized='table') }}

select
    c.customer_id,
    count(o.order_id) as order_count,
    coalesce(sum(o.amount), 0) as total_spent
from {{ ref('stg_customers') }} c
left join {{ ref('stg_orders') }} o on c.customer_id = o.customer_id
group by c.customer_id
```

SQL-модель описывает запрос, а материализация определяет способ его исполнения и результат. В этом примере `dbt run` построит таблицу `customer_orders` в целевой схеме модели. При одной строке на клиента в `stg_customers` и двух его заказах на 30 и 20 в таблице будет одна строка для этого клиента с `order_count = 2` и `total_spent = 50`.

`ref()` задаёт зависимости и при компиляции разрешается в имена объектов соответствующего запуска. У `view` результатом было бы представление, у `ephemeral` запрос встроился бы в зависимую модель. Имя физического объекта можно переопределить через `alias`.

## Q6. (!) ref() и source() — что и зачем?

```text
Внешний процесс пишет в ingest.events_v2. В проекте есть YAML-объявление
источника с логическим именем raw.events и модель stg_events, которую читает
fact_events. При смене физического имени хочется поменять одно объявление.
```

`source('raw', 'events')` разрешает **логические** имена источника и таблицы из YAML в физический объект. `ref('stg_events')` связывает потребителя с узлом dbt. Обе функции добавляют зависимости в манифест. Наличие `source()` не запускает загрузку и не подтверждает свежесть источника.

```yaml
# models/sources.yml
version: 2
sources:
  - name: raw
    schema: ingest
    tables:
      - name: events
        identifier: events_v2
```

```sql
-- models/stg_events.sql
select event_id, event_type from {{ source('raw', 'events') }}
```

```sql
-- models/fact_events.sql
select * from {{ ref('stg_events') }}
```

При смене имени `events_v2` обновляют `identifier`. Если таблица переехала в другую схему, отдельно обновляют `schema`. Если использовать физическое имя напрямую, запрос всё ещё может работать, но dbt не получит из него ту зависимость, которую создали бы эти функции. Проверка разрешимости ссылки в проекте и проверка существования объекта в хранилище происходят на разных этапах. [ref](https://docs.getdbt.com/reference/dbt-jinja-functions/ref), [source](https://docs.getdbt.com/reference/dbt-jinja-functions/source).

## Q7. (!) Способы материализации: table, view, incremental, ephemeral?

```text
Есть четыре модели. A читает простую проекцию raw, отдельное хранение строк
не нужно, но BI должен обращаться к объекту по имени. B содержит дорогую
агрегацию и читается много раз после ночной полной сборки. C хранит большую
таблицу, следующие запуски обрабатывают прибывшую порцию. D нужен только
двум зависимым SQL-моделям, отдельного объекта для D быть не должно.
```

**Материализация** задаёт, как dbt реализует запрос. Для условий карточки подходят следующие варианты.

| Материализация | Механизм | Модель |
|---|---|---|
| `view` | Сохраняет запрос как объект, вычисление происходит при чтении по правилам платформы | A |
| `table` | Сохраняет результат запроса, обычный запуск пересобирает таблицу | B |
| `incremental` | При первом построении создаёт таблицу, следующие запуски применяют выбранную стратегию | C |
| `ephemeral` | Встраивает SQL как CTE в SQL потребителей | D |

Например, `{{ config(materialized='ephemeral') }}` означает, что клиент BI не найдёт модель как отдельную relation. Для инкрементальной таблицы отдельно задают, какие входные строки выбрать и как применить их к цели. Доступные стратегии зависят от адаптера. [Материализации](https://docs.getdbt.com/docs/build/materializations).

## Q8. Snapshot — что это?

```text
dbt Core 1.10.15. Snapshot настроен с strategy: timestamp, unique_key: user_id,
updated_at: updated_at и стандартными метаполями. dbt_valid_to_current не задан.
Цели до первого запуска нет. Оба запуска успешны. Источник хранит одну строку
на user_id. При первом запуске у пользователя 10 статус trial и updated_at =
2025-01-01 09:00. При втором, 2025-01-02 в 12:00, статус active и updated_at =
2025-01-02 10:00. Все отметки в одной часовой зоне, удалений нет.
```

**Snapshot** хранит обнаруженные версии строки по схеме SCD Type 2. Стратегия `timestamp` сверяет `updated_at` для одного `unique_key`. В dbt Core 1.9+ snapshot можно объявить в YAML.

```yaml
# snapshots/users.yml
snapshots:
  - name: users_snapshot
    relation: source('raw', 'users')
    config:
      unique_key: user_id
      strategy: timestamp
      updated_at: updated_at
```

После двух `dbt snapshot` у пользователя 10 две строки истории. У `trial` интервал имеет границы `2025-01-01 09:00` и `2025-01-02 10:00`. У `active` начало `2025-01-02 10:00`, а `dbt_valid_to` по умолчанию равен `NULL`. Границу версий задаёт отметка источника, поэтому время второго запуска, 12:00, на неё не влияет. При `strategy: check` с `check_cols: [status]` и без настроенного `updated_at` тот же переход получил бы границу по времени выполнения snapshot, около 12:00. При явно заданном `updated_at` у `check` временные поля могут брать значение из этой колонки, а изменения по-прежнему определяются сравнением `check_cols`.

Изменение, которое источник успел перезаписать между двумя прогонами, snapshot не увидит. Для обработки исчезнувших строк отдельно выбирают политику `hard_deletes` и проверяют поддержку адаптером. [Snapshots](https://docs.getdbt.com/docs/build/snapshots).

## Q9. (!) Что задаётся в dbt_project.yml?

```text
У проекта есть staging/ и marts/. Для staging нужно по умолчанию собирать
представления, для marts таблицы. Одна модель marts может переопределить
настройку. Параметры подключения должны отличаться между окружениями.
```

`dbt_project.yml` связывает проект с профилем по имени, задаёт пути, переменные и конфигурацию ресурсов. Настройки под путём проекта и каталога действуют на модели в этом каталоге и подкаталогах.

```yaml
# dbt_project.yml
name: my_project
version: '1.0.0'
config-version: 2
profile: my_warehouse
model-paths: ["models"]
seed-paths: ["seeds"]
snapshot-paths: ["snapshots"]
test-paths: ["tests"]

models:
  my_project:
    staging:
      +materialized: view
    marts:
      +materialized: table
      +schema: marts

vars:
  start_date: '2025-01-01'
```

Префикс `+` отличает конфигурационное свойство от компонента пути. Модель может задать `config(materialized='view')` и переопределить `table`. С макросом именования схем по умолчанию при `target.schema = dbt_alice` и `+schema: marts` целевая схема будет `dbt_alice_marts`. Реквизиты подключения задаются в профиле. [Конфигурация проекта](https://docs.getdbt.com/reference/dbt_project.yml), [пользовательские схемы](https://docs.getdbt.com/docs/build/custom-schemas).

## Q10. profiles.yml — как описываются подключения к хранилищу?

```text
dbt Core 1.10.15 с адаптером Snowflake. В dbt_project.yml задан профиль
my_warehouse. У него два подключения, dev и prod, с разными базами, схемами
и ролями. Разработчик иногда явно выбирает prod. Секреты поступают из среды.
```

`profiles.yml` описывает подключения для dbt Core. Имя профиля выбирается в проекте, `target` задаёт подключение по умолчанию, а `--target` переопределяет его на конкретный запуск. Например, `dbt debug --profiles-dir ./profiles --target prod` проверит конфигурацию и подключение `prod` из указанного каталога.

```yaml
# profiles.yml, учебные имена
my_warehouse:
  target: dev
  outputs:
    dev:
      type: snowflake
      account: demo-org-demo-account
      user: dbt_dev
      password: "{{ env_var('DBT_ENV_SECRET_SNOWFLAKE_DEV_PASSWORD') }}"
      database: ANALYTICS_DEV
      warehouse: DEV_WH
      schema: dbt_alice
      role: TRANSFORMER_DEV
      threads: 4
    prod:
      type: snowflake
      account: demo-org-demo-account
      user: dbt_prod
      password: "{{ env_var('DBT_ENV_SECRET_SNOWFLAKE_PROD_PASSWORD') }}"
      database: ANALYTICS_PROD
      warehouse: PROD_WH
      schema: reporting
      role: TRANSFORMER_PROD
      threads: 4
```

Распространённое местоположение файла для локального Core: `~/.dbt/profiles.yml`. `--profiles-dir` удобно указывать в CI. Переменные с префиксом `DBT_ENV_SECRET_` предназначены, в частности, для секретов профиля. Способ аутентификации и обязательные поля сверяют для конкретной версии адаптера. [Profiles](https://docs.getdbt.com/docs/local/profiles.yml), [Snowflake setup](https://docs.getdbt.com/docs/core/connect-data-platform/snowflake-setup).

## Q11. Какие БД поддерживаются (adapters)?

```text
Часть моделей переносится из Snowflake в BigQuery. В старом проекте есть
SQL с конструкциями Snowflake и модель с incremental_strategy = merge.
Что нужно проверить помимо установки CLI и смены реквизитов?
```

**Адаптер** задаёт способ подключения, поведение материализаций и операции для конкретной платформы. Для BigQuery используют `dbt-bigquery` и `type: bigquery` в профиле. Версии ядра, адаптера и поддерживаемых возможностей сверяют до миграции. Другие примеры: `dbt-snowflake`, `dbt-postgres`, `dbt-redshift`, `dbt-databricks`, `dbt-spark`, `dbt-duckdb`, `dbt-clickhouse`. Пакеты поддерживаются dbt Labs, вендорами или сообществом.

Адаптер не переводит произвольный SQL одного диалекта в другой. Нужны проверка функций и типов, настройка стратегий инкремента, проверка прав и пробный запуск. Например, BigQuery документирует свою поддержку `merge` и `insert_overwrite` и ожидает для них разные конфигурации. [Поддерживаемые платформы](https://docs.getdbt.com/docs/supported-data-platforms), [BigQuery](https://docs.getdbt.com/reference/resource-configs/bigquery-configs).

## Q12. (!) Какие тесты встроены в dbt?

```text
dbt Core 1.10.15. В customers три строки с customer_id 10, 10 и NULL.
Статусы active, paused и NULL. Допустимы active и inactive, NULL разрешён.
В region_id значения 2, 7 и NULL, а regions содержит только region_id = 2.
NULL для region_id разрешён. Какие нарушения обнаружат четыре проверки?
```

| Тест | Какое нарушение находит в примере |
|---|---|
| `unique` | `customer_id = 10` повторяется |
| `not_null` | Одна строка без `customer_id` |
| `accepted_values` | `paused` отсутствует в списке |
| `relationships` | `region_id = 7` отсутствует в справочнике |

`unique`, `accepted_values` и `relationships` в этом примере не сигнализируют о `NULL`. Если значение обязательно, добавляют отдельный `not_null`. Тест проверяет данные при запуске. Само объявление теста не создаёт ограничение в DWH.

```yaml
# models/customers.yml
version: 2
models:
  - name: customers
    columns:
      - name: customer_id
        data_tests:
          - unique
          - not_null
      - name: status
        data_tests:
          - accepted_values:
              arguments:
                values: [active, inactive]
      - name: region_id
        data_tests:
          - relationships:
              arguments:
                to: ref('regions')
                field: region_id
```

Вложенный блок `arguments` применим с Core 1.10.5. В dbt Core 1.8+ отдельно доступны unit tests для SQL-логики на фикстурах. Data tests проверяют данные объектов проекта. [Data tests](https://docs.getdbt.com/reference/resource-properties/data-tests), [unit tests](https://docs.getdbt.com/docs/build/unit-tests).

## Q13. Как написать собственный тест данных?

```text
В orders есть строки (order_id, total): (1, 12), (2, -3), (3, 0), (4, NULL).
По правилу total не может быть отрицательным или отсутствовать, ноль допустим.
Нужна одна именованная SQL-проверка с диагностикой по order_id.
```

**Singular data test** представляет собой запрос в `tests/`, который возвращает строки-нарушители. При стандартных настройках ошибка возникает, если результат содержит хотя бы одну строку.

```sql
-- tests/assert_order_totals_nonnegative.sql
select order_id, total
from {{ ref('orders') }}
where total < 0 or total is null
```

`dbt test --select assert_order_totals_nonnegative` обнаружит заказы 2 и 4. Одно сравнение `total < 0` пропустило бы `NULL`. Для повторного применения к разным моделям то же правило можно оформить как generic test с аргументами. Итоговый статус зависит от настроек `severity`, `error_if` и `warn_if`.

Код завершения команды сам по себе не содержит идентификаторов. Чтобы увидеть обе строки, запусти `dbt test --select assert_order_totals_nonnegative --store-failures` и выполни `select order_id, total from <отношение_из_лога> order by order_id` в хранилище. В сохранённом результате будут `(2, -3)` и `(4, NULL)`. Роли dbt нужны права на запись в схему результатов. [store_failures](https://docs.getdbt.com/reference/resource-configs/store_failures).

## Q14. Что даёт пакет dbt-utils?

```text
В проекте на dbt Core 1.10.15 нужна готовая проверка диапазона amount от 0 до
1000 включительно и переиспользуемые операции для разворота строк в колонки
и дедупликации. В модели встречаются суммы -1, 0, 1000 и 1001.
```

[dbt-utils](https://github.com/dbt-labs/dbt-utils) содержит generic tests и макросы для SQL. Пакет `dbt-labs/dbt_utils` указывают в `packages.yml` с совместимой версией и устанавливают через `dbt deps`. В примере версия пакета 1.3.3.

```yaml
# models/orders.yml, фрагмент
version: 2
models:
  - name: orders
    columns:
      - name: amount
        data_tests:
          - dbt_utils.accepted_range:
              arguments:
                min_value: 0
                max_value: 1000
                inclusive: true
```

Нарушения: `-1` и `1001`. Если `NULL` тоже запрещён, добавляют `not_null`. Для проверки произвольного SQL-предиката подходит `expression_is_true`. Макросы `pivot`, `deduplicate` и `date_spine` помогают повторно использовать преобразования. Для `deduplicate` нужен устойчивый критерий выбора строки, если ключ сортировки допускает равенство.

## Q15. (!) Macros — что это?

```text
В нескольких SQL-моделях PostgreSQL поле amount_cents имеет тип integer.
В каждой нужно получать денежное значение numeric(16,2): из 125 получить
1.25. Формула должна храниться в одном месте и попадать в SQL при сборке.
```

**Макрос dbt** выполняется при рендеринге Jinja и может вернуть фрагмент SQL. В PostgreSQL целочисленное деление `125 / 100` даёт `1`, поэтому к десятичному типу приводят операнд до деления.

```sql
-- macros/cents_to_dollars.sql
{% macro cents_to_dollars(column_name) %}
    cast(cast({{ column_name }} as numeric) / 100 as numeric(16, 2))
{% endmacro %}
```

```sql
-- models/order_amounts.sql
select order_id, {{ cents_to_dollars('amount_cents') }} as amount_dollars
from {{ ref('stg_orders') }}
```

В хранилище приходит SQL с выражением `cast(cast(amount_cents as numeric) / 100 as numeric(16, 2))`. Оно применяется к строкам в СУБД. Макрос не регистрирует в ней UDF. Для нескольких диалектов проверяют скомпилированный SQL каждого адаптера. [Jinja и макросы](https://docs.getdbt.com/docs/build/jinja-macros), [операторы PostgreSQL](https://www.postgresql.org/docs/17/functions-math.html).

## Q16. Как работает шаблонизация Jinja в dbt?

```sql
-- models/recent_orders.sql
-- target.name = 'dev', var('cutoff') не передана, stg_orders существует.
{% set cutoff = var('cutoff', '2025-01-01') %}
select order_id
from {{ ref('stg_orders') }}
where order_date >= cast('{{ cutoff }}' as date)
{% if target.name == 'dev' %}
limit 1000
{% endif %}
```

Jinja в dbt формирует текст запроса. В этом примере `dbt compile` разрешит ссылку на `stg_orders`, подставит дату `2025-01-01` и оставит `limit 1000` для `dev`. При `prod` этой строки в SQL не будет. `env_var()` читает переменные окружения, а `var()` параметры проекта или запуска.

Отдельная модель может сгенерировать три агрегата по регионам. `loop.last` позволяет поставить запятые только между выражениями.

```sql
-- models/revenue_by_region.sql
{% set regions = ['us', 'eu', 'asia'] %}
select
{% for region in regions %}
    sum(case when region = '{{ region }}' then amount else 0 end) as revenue_{{ region }}{% if not loop.last %},{% endif %}
{% endfor %}
from {{ ref('stg_orders') }}
```

Если `ref('stg_orders')` разрешается в `analytics.stg_orders`, после компиляции получится такой запрос с точностью до пробелов и кавычек идентификаторов.

```sql
select
    sum(case when region = 'us' then amount else 0 end) as revenue_us,
    sum(case when region = 'eu' then amount else 0 end) as revenue_eu,
    sum(case when region = 'asia' then amount else 0 end) as revenue_asia
from analytics.stg_orders
```

При отладке полезно проверить результат в `target/compiled/`. Ограничение `LIMIT` без `ORDER BY` не задаёт, какие именно строки попадут в выборку.

## Q17. Что такое hooks (on-run-start, post-hook)?

```text
dbt Core 1.10.15, dbt-postgres. Один успешный dbt run строит две таблицы.
Схему аудита нужно создать один раз до начала, статистику обновить сразу
после построения каждой таблицы, итоговый SQL выполнить после всего прогона.
Роль dbt имеет необходимые права, обе таблицы собираются в этом запуске.
```

`on-run-start` и `on-run-end` задают SQL вокруг поддерживаемой команды. `pre-hook` и `post-hook` обрамляют исполнение выбранного ресурса. В этом случае начальный и конечный хуки выполнятся по одному разу, а модельный `post-hook` дважды.

```yaml
# dbt_project.yml, фрагмент
on-run-start:
  - "create schema if not exists dbt_audit"
on-run-end:
  - "select count(*) from information_schema.tables where table_schema = 'dbt_audit'"

models:
  my_project:
    marts:
      +materialized: table
      +post-hook:
        - "analyze {{ this }}"
```

На транзакционных адаптерах вроде PostgreSQL ресурсные хуки по умолчанию идут в транзакции построения модели. Для команды, которая требует выполнения вне транзакции, например `VACUUM`, используют поддерживаемый механизм `after_commit` или отдельную задачу. Семантику повторов и права проверяют так же, как для любого SQL. Гранты на объекты можно задавать через `grants`, если это поддерживает адаптер. [Resource hooks](https://docs.getdbt.com/reference/resource-configs/pre-hook-post-hook), [run hooks](https://docs.getdbt.com/reference/project-configs/on-run-start-on-run-end).

## Q18. (!) dbt docs — что генерирует?

```text
dbt Core 1.10.15. В YAML изменили описание customers, в DWH уже есть таблица
этой модели. Коллеге нужно увидеть новое описание, типы колонок и зависимости.
Локально уже открыт сайт документации, собранный до изменения.
```

`dbt docs generate` подготавливает сайт и артефакты. `manifest.json` описывает ресурсы, зависимости, SQL и свойства из проекта. `catalog.json` содержит метаданные объектов, доступные адаптеру в целевом хранилище. `dbt docs serve` обслуживает собранные файлы. Чтобы увидеть изменение, снова выполняют `generate` и обновляют страницу.

```yaml
version: 2
models:
  - name: customers
    description: "Одна строка на клиента после очистки"
    columns:
      - name: customer_id
        description: "Идентификатор клиента"
        data_tests:
          - unique
```

Тест на графе означает объявленную проверку. Для наблюдения результатов нужны артефакты соответствующих прогонов. Свежесть проверяет отдельная команда `dbt source freshness`, её результаты записываются в `sources.json`. Генерация документации не гарантирует совпадения описания с бизнес-смыслом таблицы. [dbt docs](https://docs.getdbt.com/reference/commands/cmd-docs), [source freshness](https://docs.getdbt.com/reference/commands/source).

## Q19. (!) Что такое data lineage в dbt?

```text
В проекте есть две ветки, users и orders. Все показанные рёбра получены
из объявленных ссылок между узлами. Как определить входы витрины и
подобрать узлы для проверки после изменения stg_orders?
```

```mermaid
graph LR
    raw_users --> stg_users
    raw_orders --> stg_orders
    stg_users --> dim_customers
    stg_orders --> fact_orders
    dim_customers --> customer_orders_summary
    fact_orders --> customer_orders_summary
```

**Lineage** описывает зависимости ресурсов. dbt связывает модели с помощью `ref()` и источники с помощью `source()`. Стрелки в схеме идут от входа к потребителю.

Если меняется `stg_orders`, по графу проверяют `fact_orders` и `customer_orders_summary`. Ветка `dim_customers` сама по себе от `stg_orders` не зависит. Чтобы найти происхождение данных витрины, обходят граф в обратном направлении и доходят до обоих источников. Эту картину можно посмотреть через `dbt docs serve`. Зависимости вне явных ссылок, включая прямой SQL по физическому имени, могут отсутствовать в графе.

## Q20. (!) Основные dbt команды?

```text
После checkout у проекта Core 1.10.15 отсутствуют локально установленные
пакеты. Нужно получить SQL одной модели для диагностики Jinja, затем запустить
сборку с проверками и отдельно измерить свежесть raw.orders. Для этой
таблицы источника настроены порог freshness и loaded_at_field.
В проекте нет хуков и макросов с побочными эффектами.
```

| Команда | Что выполняет |
|---|---|
| `dbt deps` | Разрешает и устанавливает пакеты проекта |
| `dbt compile --select orders` | Компилирует SQL выбранной модели без её материализации |
| `dbt run` | Строит выбранные модели с учётом DAG |
| `dbt seed` | Загружает выбранные CSV проекта как таблицы |
| `dbt snapshot` | Обновляет историю выбранных snapshots |
| `dbt test` | Выполняет выбранные data tests и unit tests |
| `dbt build` | Выполняет выбранные ресурсы, включая модели, seed, snapshots и тесты в порядке DAG |
| `dbt source freshness` | Проверяет свежесть источников с настроенным freshness |
| `dbt docs generate`, `dbt docs serve` | Собирает и обслуживает документацию |
| `dbt run-operation имя_макроса` | Вызывает указанный макрос |

В сценарии сначала выполняют `dbt deps`, потом `dbt compile --select orders` и смотрят SQL в `target/compiled/`. Для сборки с проверками подходит `dbt build`, а для свежести выполняют `dbt source freshness --select source:raw.orders` и смотрят статус и `max_loaded_at` в `target/sources.json`. При компиляции dbt может подключаться к DWH ради метаданных и выполнения макросов. Отсутствие материализации само по себе не гарантирует отсутствия SQL-запросов. [Compile](https://docs.getdbt.com/reference/commands/compile), [build](https://docs.getdbt.com/reference/commands/build), [source freshness](https://docs.getdbt.com/reference/commands/source).

## Q21. (!) Чем dbt run отличается от dbt build?

```text
dbt Core 1.10.15. stg_orders является родителем fact_orders, а dim_dates
не зависит от этих моделей. Выбраны все три модели и тест not_null(order_id)
с единственным родителем stg_orders. Тест с severity: error заведомо падает.
Модели сами по себе строятся успешно. Флаг --fail-fast выключен.
```

`dbt run` построит все три модели и не запустит тест. Если потом запустить `dbt test`, ошибка появится уже после записи `fact_orders`. `dbt build` построит `stg_orders`, выполнит тест и пометит `fact_orders` как `SKIP`. Независимая `dim_dates` может быть построена. Пропуск зависимого узла не откатывает уже построенные объекты.

В `build` входят выбранные модели, seeds, snapshots и тесты. Unit test запускается до построения соответствующей модели. Предупреждение data test само по себе не блокирует потомков при штатной обработке предупреждений. У multi-parent-тестов, например `relationships`, есть отдельные правила пропуска, поэтому пример использует одного родителя. [Порядок build и пропуск узлов](https://docs.getdbt.com/reference/commands/build).

## Q22. Selectors — как выбирать, какие модели запускать?

```text
dbt Core 1.10.15. В графе stg_orders → int_orders → fact_orders,
dim_dates → fact_orders, а fact_refunds не связан с ними. Эталонный
manifest.json находится в ./baseline. Относительно него изменился только
int_orders. Как выбрать для CI изменённую модель и её потребителей?
Какие модели попадут в выборку, если считать только ресурсы типа model?
```

Селекторы ограничивают набор узлов команды. `+int_orders` выбирает саму модель и её предков, здесь `stg_orders` и `int_orders`. `int_orders+` включает саму модель и потомка `fact_orders`. Чтобы добавить всех предков выбранных потомков, существует конструкция `@`. Имена, теги, пути и `--exclude` позволяют дополнительно уточнить набор.

```bash
dbt ls --select 'state:modified+' --state ./baseline --resource-type model
dbt build --select 'state:modified+' --state ./baseline --defer --target ci
```

Первая команда покажет две модели, `int_orders` и `fact_orders`. При `build` косвенный выбор может добавить тесты, поэтому список моделей не перечисляет все выполняемые ресурсы. Вторая команда использует `state:modified+` для выбора, а `--defer` помогает разрешать ссылки на непостроенные в CI узлы по эталонному состоянию. Для этого нужны доступ к baseline-объектам и подходящая конфигурация targets. При наличии отношения в текущей схеме оно обычно имеет приоритет без `--favor-state`. Рабочий `target/` держат отдельно от `./baseline`, чтобы новый манифест не затёр эталон. Другие примеры методов: `tag:critical`, `path:models/staging`. [Селекторы](https://docs.getdbt.com/reference/node-selection/methods), [выбор тестов](https://docs.getdbt.com/reference/node-selection/test-selection-examples), [defer](https://docs.getdbt.com/reference/node-selection/defer).

## Q23. (!) Слоистая архитектура: staging, intermediate, marts?

```text
Stripe отдаёт charges и customers. Нужно стандартизировать имена и типы
колонок источника, затем один раз описать сопоставление платежа с клиентом
для двух отчётов. В BI должна быть витрина с одной строкой на платёж.
```

Разделение на слои задаёт ответственность моделей.

- **Staging.** `stg_stripe__charges` и `stg_stripe__customers` приводят поля к согласованным именам и типам. Обычно сохраняют гранулярность исходных таблиц.
- **Intermediate.** `int_charges_with_customers` связывает платёж с клиентом. Здесь можно зафиксировать, как выбирать запись при нескольких версиях клиента.
- **Marts.** `fact_payments` предоставляет BI одну строку на платёж, а `dim_customers` служит согласованным измерением.

Файлы размещают в `models/staging/stripe/`, `models/intermediate/` и `models/marts/`. Частый выбор для staging: `view`. Для промежуточной модели смотрят на стоимость повторного вычисления и количество потребителей. Для большой витрины выбирают `table` или `incremental` под требования к свежести и пересборке. Гранулярность и материализация остаются явными решениями проекта. [Структура dbt-проектов](https://docs.getdbt.com/best-practices/how-we-structure/1-guide-overview).

## Q24. (!) Incremental models — в чём особенности?

```sql
-- dbt Core 1.10.15, dbt-duckdb 1.10.0, DuckDB 1.4.3
-- Цель orders уже существует как таблица. Запуск dbt run без --full-refresh.
-- В конфигурации модели full_refresh: false.
-- В цели (order_id, updated_at, amount): (1, 10:00, 50), (2, 10:15, 20).
-- В источнике: (1, 10:10, 75), (2, 10:15, 20), (3, 10:20, 40).
-- Все отметки в один день и часовой пояс, order_id уникален и NOT NULL.
{{ config(materialized='incremental', unique_key='order_id',
          incremental_strategy='merge') }}

select order_id, updated_at, amount from {{ source('raw', 'orders') }}
{% if is_incremental() %}
where updated_at > (select max(updated_at) from {{ this }})
{% endif %}
```

Фильтр входа и стратегия записи делают разную работу. `is_incremental()` позволяет применить фильтр на повторном запуске. Он истинен, если цель уже таблица, модель настроена как `incremental` и пересборка не запрошена с учётом `full_refresh`. `this` указывает на текущую relation модели.

В условии максимум цели равен `10:15`. В `MERGE` попадёт только заказ 3 с суммой `40`. Суммы заказов 1 и 2 останутся `50` и `20`. Запись заказа 1 с `10:10` отсекается до сопоставления по `order_id`.

Если по контракту доставки хватает 30-минутного перекрытия и источник возвращает одну актуальную строку на заказ, для DuckDB фильтр можно заменить следующим.

```sql
{% if is_incremental() %}
where updated_at >= (
    select coalesce(
        max(updated_at) - interval '30 minutes',
        timestamp '1970-01-01 00:00:00'
    )
    from {{ this }}
)
{% endif %}
```

Резервная отметка нужна на случай пустой цели, если данные гарантированно не старше неё. В примере граница перекрытия равна 09:45, поэтому отберутся все три строки. После такого запуска заказ 1 получит `75`, заказ 2 сохранит `20`, заказ 3 получит `40`. Ключ сопоставления сам по себе не проверяет уникальность и не компенсирует опоздания за границей перекрытия. Для ленты нескольких версий одного ключа сначала выбирают актуальную строку по детерминированному порядку. Удаления требуют отдельного контракта CDC или периодической сверки.

- `merge` обновляет совпавшие ключи и вставляет новые записи при обычной конфигурации, показанной выше.
- `append` добавляет результат запроса. Повтор той же порции требует отдельной защиты от дублей.
- `delete+insert` заменяет строки по ключам через удаление и вставку.
- `insert_overwrite` в BigQuery заменяет выбранные партиции, поэтому запрос должен дать полный набор строк нужных партиций.

При первом построении цели ещё нет, поэтому фильтр выключен и модель создаёт таблицу из полного запроса. Если в dbt-duckdb 1.10.0 на месте цели уже есть представление, адаптер заменит его таблицей из полного запроса. При существующей таблице и эффективной полной пересборке адаптер тоже выполнит полный запрос. В этих случаях из показанного источника получатся суммы `75`, `20` и `40`, а стратегия `merge` не применяется.

Настройка ресурса `full_refresh: true` включает пересборку и без флага, а `full_refresh: false` выключает пересборку по флагу. Когда настройка не задана, режим для существующей таблицы определяет `--full-refresh`. [Материализация dbt-duckdb 1.10.0](https://raw.githubusercontent.com/duckdb/dbt-duckdb/1.10.0/dbt/include/duckdb/macros/materializations/incremental.sql).

Для поздних данных за границей окна требуется контролируемый backfill или пересборка, а `on_schema_change` сам по себе не пересчитывает историю. [Incremental models](https://docs.getdbt.com/docs/build/incremental-models), [dbt-duckdb](https://github.com/duckdb/dbt-duckdb#incremental-strategy-configuration), [full_refresh](https://docs.getdbt.com/reference/resource-configs/full_refresh).

## Q25. Что такое семантический слой (Semantic Layer)?

```text
В модели orders одна строка на заказ. Два заказа на 30 и 20 датированы январём
2025 года. Ещё один заказ на 40 датирован февралём 2025 года. Два BI-клиента
должны применять одну формулу выручки и запрашивать её по месяцам. Установлен MetricFlow-совместимый
стек с dbt Core 1.10.15 и календарём time spine.
```

**Semantic Layer** задаёт общие определения метрик поверх моделей. MetricFlow использует эти определения и запрошенные разрезы, чтобы построить SQL. Для Core 1.10 пример использует спецификацию с верхнеуровневыми `semantic_models`, `measures` и `metrics`. В спецификации, доступной с dbt v1.12, семантические аннотации можно описывать внутри определения модели.

```yaml
# models/orders_metrics.yml, dbt Core 1.10
semantic_models:
  - name: orders
    model: ref('orders')
    defaults:
      agg_time_dimension: order_date
    entities:
      - name: order
        type: primary
        expr: order_id
    measures:
      - name: total_revenue
        agg: sum
        expr: amount
    dimensions:
      - name: order_date
        type: time
        type_params:
          time_granularity: day

metrics:
  - name: revenue
    label: Revenue
    type: simple
    type_params:
      measure: total_revenue
```

Для запуска потребуется [дневной time spine](https://docs.getdbt.com/docs/build/metricflow-time-spine). Например, для DuckDB модель `time_spine_daily.sql` может выбирать даты `cast(day as date) as date_day` из `generate_series(date '2025-01-01', date '2025-02-28', interval '1 day') as t(day)`. В YAML модели указывают `time_spine.standard_granularity_column: date_day` и `granularity: day` для колонки `date_day`.

После построения `orders` и time spine запрос через локальный MetricFlow CLI выглядит как `mf query --metrics revenue --group-by metric_time__month`. При указанных данных и без дополнительных фильтров значения будут `50` за январь и `40` за февраль. Месячная детализация задаётся запросом. На управляемой платформе есть подключаемые клиенты и `dbt sl query`. Согласованность отчётов требует, чтобы клиенты запрашивали одну метрику с одинаковыми фильтрами и временными разрезами. [MetricFlow CLI](https://docs.getdbt.com/docs/build/metricflow-commands), [спецификации YAML](https://docs.getdbt.com/docs/build/latest-metrics-spec).

## Q26. (!) Как развернуть dbt в production?

```text
Проект dbt Core 1.10.15 запускается в двух режимах. Pull request должен
проверяться в изолированной схеме без записи в prod. Ночная сборка работает
после успешной загрузки сырья и публикует статус. Есть эталонный манифест
последнего успешного production-запуска.
```

Для Core отдельно настраивают среду исполнения, триггеры и артефакты. В CI используют отдельный `target` и роль без записи в production. Для ночного запуска задают зависимость от готовности входов и нужный production target. dbt platform предлагает управляемые CI и расписание. Airflow или другой оркестратор удобен, если снаружи есть загрузки и обратные зависимости.

```bash
# На CI-исполнителе из корня проекта. CI_TARGET указывает на изолированную схему.
set -e
dbt deps
dbt build --profiles-dir ./profiles --target "$CI_TARGET" \
  --select 'state:modified+' --state ./baseline --defer
```

В примере эталонный манифест загружается в `./baseline` до запуска. Для `--defer` нужны доступные upstream-объекты, а роль должна иметь право чтения необходимых данных. В production отдельно фиксируют версии зависимостей и образа, сохраняют `manifest.json` и `run_results.json` успешных запусков, публикуют логи и настраивают уведомления. CI проверяет выбранные ресурсы, поэтому покрытие селектора важно для интерпретации результата. [Планировщик dbt platform](https://docs.getdbt.com/docs/deploy/job-scheduler), [defer](https://docs.getdbt.com/reference/node-selection/defer).

## Q27. (!) Как интегрируют dbt с Airflow?

```text
Airflow 3 и standard provider 1.22.1. Задача load_raw ждёт доступности данных.
На воркере есть dbt Core 1.10.15, адаптер, проект и профиль. Bash-процесс
стартует, проверяет локальную конфигурацию перед dbt build и может завершиться
кодом 99 на этой проверке. Любой ненулевой код завершившейся Bash-команды,
включая 99, должен давать статус failed задачи. Блокирующие тесты настроены
так, чтобы нарушение давало ошибку dbt. Публикация допустима после успеха
всей команды.
```

Airflow управляет межсистемными зависимостями, а отдельная задача запускает dbt. Ниже фрагмент внутри DAG, где `load_raw` и `publish` уже объявлены. У `publish` стандартный trigger rule `all_success`.

```python
from airflow.providers.standard.operators.bash import BashOperator

build_marts = BashOperator(
    task_id="build_marts",
    cwd="/opt/dbt",
    bash_command=(
        "/opt/dbt/bin/check-config && "
        "dbt build --profiles-dir /opt/dbt/profiles --target prod"
    ),
    skip_on_exit_code=None,
)
load_raw >> build_marts >> publish
```

В этом примере локальный `check-config` возвращает 0 при готовности и 99 при ошибке конфигурации. Благодаря `&&` при ошибке проверки dbt не стартует, а Bash возвращает 99. При успешной проверке код всей команды совпадает с кодом `dbt build`. Для CLI dbt документированы коды 0, 1 и 2. Код 99 в сценарии принадлежит обвязке. `skip_on_exit_code=None` отключает перевод ненулевого exit code в skipped. При ненулевом коде завершившейся команды `build_marts` получает failed и `publish` не запускается. Ошибка запуска самого Bash-процесса обрабатывается как исключение и не имеет такого exit code.

Data test с `severity: error` блокирует публикацию при срабатывании `error_if`. С `severity: warn` диагностика может появиться при нулевом коде dbt, и тогда `all_success` допускает публикацию. [Коды dbt](https://docs.getdbt.com/reference/exit-codes), [настройки тестов](https://docs.getdbt.com/reference/resource-configs/severity), [BashOperator 1.22.1](https://airflow.apache.org/docs/apache-airflow-providers-standard/stable/_api/airflow/providers/standard/operators/bash/index.html).

Доступ к хранилищу настраивают отдельно, секреты подставляет среда исполнения. Если нужен граф Airflow по ресурсам dbt, [Astronomer Cosmos](https://astronomer.github.io/astronomer-cosmos/) умеет отобразить проект на задачи Airflow. Число задач и семантика тестов зависят от настроек Cosmos.

## Q28. Какие минусы dbt?

```text
Команде нужны ночные SQL-витрины из уже загруженных таблиц. В соседнем
потоке требуется непрерывная обработка событий до их попадания в DWH.
Рассматривается dbt Core, а две SQL-модели ещё используют разные диалекты.
Где появятся дополнительные зависимости и эксплуатационные затраты?
```

dbt хорошо подходит для управляемых трансформаций данных, доступных адаптеру. Из этого следуют практические границы.

- Доставку событий и непрерывную обработку выполняет отдельный компонент. Для периодических запусков Core нужен внешний запуск по расписанию или событию.
- SQL-модели зависят от диалекта и возможностей адаптера. Python-модели доступны на поддерживаемых платформах, но среда и материализации также зависят от адаптера.
- Jinja добавляет этап отладки. Для больших проектов измеряют время разбора и выполнения отдельно, сравнивают скомпилированный SQL и учитывают объём данных, который читает хранилище.
- Data tests работают на заданных данных и правилах. Дополнительное профилирование и мониторинг качества могут потребовать отдельных инструментов. Изменение колонки источника выявляют через подходящие тесты, явные поля в staging и, где уместно, контракты моделей.
- При переносе с управляемой платформы нужно учитывать её интеграции и замену прикладных настроек, от CI и расписания до доступа к метрикам.

Для ночных витрин можно оставить dbt, а потоковый движок использовать для обработки до DWH. Решение о переносимости принимают по списку реально используемых функций адаптера и платформы.

## See also

- [Apache Airflow](apache-airflow-interview.md) — частая пара (orchestration + dbt)
- [Apache Spark](apache-spark-interview.md) — для ETL до dbt в warehouse
- [Data Warehousing](data-warehousing-interview.md) — где работает dbt
- [Data Lake / Lakehouse](data-lake-lakehouse-interview.md) — modern context
- [PostgreSQL](../databases/postgresql-interview.md) — один из targets
- [SQL](../databases/sql-interview.md) — основа dbt models
- [Stream Processing](stream-processing-interview.md) — vs batch dbt
- [Микросервисы](../architecture/microservices-interview.md) — другой паттерн (event-driven)
- [Git](../devops/git-interview.md) — обязательный для dbt projects
- [Unit Testing](../testing/unit-testing-interview.md) — концепции тестов

- [Apache Flink](apache-flink-interview.md)
- [Apache Spark](apache-spark-interview.md)
- [Data Lake и Lakehouse](data-lake-lakehouse-interview.md)
- [Data Warehousing](data-warehousing-interview.md)
- [Kafka Streams](kafka-streams-interview.md)
