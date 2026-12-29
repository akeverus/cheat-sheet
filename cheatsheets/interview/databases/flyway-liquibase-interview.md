---
title: "Вопросы на собеседовании: Flyway и Liquibase"
description: "Полное покрытие миграций БД: Flyway (версионные/повторяемые миграции, callbacks, placeholders, baseline, repair), Liquibase (changelog, changeset, rollback, preconditions, contexts), сравнение, Spring Boot интеграция, zero-downtime стратегии."
tags:
  - interview
  - databases
  - flyway-liquibase-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Flyway и Liquibase"
  - "Flyway"
  - "Liquibase"
prerequisites:
  - "[[flyway-liquibase]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `Flyway` и `Liquibase`

Полное покрытие инструментов миграции баз данных: `Flyway` (версионные и повторяемые миграции, callbacks, placeholders, baseline, repair, clean) и `Liquibase` (changelog, changeset, rollback, preconditions, contexts, labels, diff). Сравнение подходов, интеграция со `Spring Boot`, стратегии zero-downtime миграций.

Краткое введение: **Миграции баз данных** — это контролируемые, версионируемые изменения схемы и данных БД. Два самых популярных инструмента в Java-экосистеме — `Flyway` и `Liquibase`. На собеседованиях проверяют понимание принципов миграций, умение выбрать подходящий инструмент и знание стратегий безопасного развёртывания. Тема тесно связана с [SQL](sql-interview.md), [архитектурой БД](database-architecture-interview.md) и [Spring Boot](../frameworks/spring/spring-boot-interview.md).

Примеры используют Flyway 10.15 в режиме JDBC, Liquibase Community 4.33, Spring Boot 3.5, PostgreSQL 16 и MySQL 8.4/InnoDB, если в вопросе нет другой оговорки. Коммерческие функции рассматриваются отдельно.

## Полезные ссылки

### Официальная документация

- [Flyway Documentation](https://documentation.red-gate.com/flyway/) — документация Flyway (Redgate)
- [Liquibase Documentation](https://docs.liquibase.com/) — документация Liquibase
- [Spring Boot — Database Initialization](https://docs.spring.io/spring-boot/reference/data/sql.html#howto.data-initialization.migration-tool) — автоконфигурация миграций

### Статьи Baeldung

- [Database Migrations with Flyway](https://www.baeldung.com/database-migrations-with-flyway) — основы Flyway
- [Flyway Callbacks](https://www.baeldung.com/flyway-callbacks) — callbacks в Flyway
- [Flyway Repair with Spring Boot](https://www.baeldung.com/spring-boot-flyway-repair) — команда repair
- [Rolling Back Migrations with Flyway](https://www.baeldung.com/flyway-roll-back) — откат миграций
- [Liquibase to Safely Evolve Your Database Schema](https://www.baeldung.com/liquibase-refactor-schema-of-java-app) — основы Liquibase
- [Introduction to Liquibase Rollback](https://www.baeldung.com/liquibase-rollback) — откат в Liquibase
- [Liquibase vs Flyway](https://www.baeldung.com/liquibase-vs-flyway) — сравнение инструментов

- [Redgate Flyway, транзакции миграций](https://documentation.red-gate.com/fd/schema-model-273973399.html)
- [Liquibase Community 4.33, команды отката](https://docs.liquibase.com/oss/reference-guide-4-33/init-update-and-rollback-commands/what-are-rollback-commands)
- [Spring Boot 3.5, инициализация БД](https://docs.spring.io/spring-boot/3.5/how-to/data-initialization.html)
- [PostgreSQL 16, ALTER TABLE](https://www.postgresql.org/docs/16/sql-altertable.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Зачем нужны миграции БД**
- [Q1. (!) Что такое миграции базы данных и зачем они нужны?](#q1--что-такое-миграции-базы-данных-и-зачем-они-нужны)
- [Q2. Какие проблемы решает инструмент миграций?](#q2-какие-проблемы-решает-инструмент-миграций)

**Flyway — основы**
- [Q3. (!) Что такое Flyway и как он работает?](#q3--что-такое-flyway-и-как-он-работает)
- [Q4. (!) Какие типы миграций поддерживает Flyway?](#q4--какие-типы-миграций-поддерживает-flyway)
- [Q5. (!) Какое соглашение об именовании файлов миграций в Flyway?](#q5--какое-соглашение-об-именовании-файлов-миграций-в-flyway)
- [Q6. Что такое таблица flyway_schema_history?](#q6-что-такое-таблица-flyway_schema_history)
- [Q7. Какие основные команды Flyway существуют?](#q7-какие-основные-команды-flyway-существуют)

**Flyway — продвинутые возможности**
- [Q8. (!) Что такое Flyway Callbacks и для чего они используются?](#q8--что-такое-flyway-callbacks-и-для-чего-они-используются)
- [Q9. Что такое placeholders в Flyway?](#q9-что-такое-placeholders-в-flyway)
- [Q10. Что такое baseline в Flyway?](#q10-что-такое-baseline-в-flyway)
- [Q11. Когда и как используется команда repair?](#q11-когда-и-как-используется-команда-repair)
- [Q12. Что делает команда clean и почему она опасна?](#q12-что-делает-команда-clean-и-почему-она-опасна)

**Liquibase — основы**
- [Q13. (!) Что такое Liquibase и чем он отличается от Flyway?](#q13--что-такое-liquibase-и-чем-он-отличается-от-flyway)
- [Q14. (!) Что такое Changelog и Changeset в Liquibase?](#q14--что-такое-changelog-и-changeset-в-liquibase)
- [Q15. В каких форматах можно описывать миграции в Liquibase?](#q15-в-каких-форматах-можно-описывать-миграции-в-liquibase)
- [Q16. Как Liquibase отслеживает выполненные миграции?](#q16-как-liquibase-отслеживает-выполненные-миграции)

**Liquibase — продвинутые возможности**
- [Q17. (!) Как работает rollback в Liquibase?](#q17--как-работает-rollback-в-liquibase)
- [Q18. Что такое preconditions в Liquibase?](#q18-что-такое-preconditions-в-liquibase)
- [Q19. Что такое contexts и labels в Liquibase?](#q19-что-такое-contexts-и-labels-в-liquibase)
- [Q20. Что делает команда diff в Liquibase?](#q20-что-делает-команда-diff-в-liquibase)

**Сравнение Flyway и Liquibase**
- [Q21. (!) Flyway vs Liquibase: ключевые различия](#q21--flyway-vs-liquibase-ключевые-различия)
- [Q22. Когда выбрать Flyway, а когда Liquibase?](#q22-когда-выбрать-flyway-а-когда-liquibase)

**Spring Boot интеграция**
- [Q23. (!) Как Spring Boot автоконфигурирует Flyway и Liquibase?](#q23--как-spring-boot-автоконфигурирует-flyway-и-liquibase)
- [Q24. Как настроить миграции для нескольких DataSource?](#q24-как-настроить-миграции-для-нескольких-datasource)

**Стратегии и лучшие практики**
- [Q25. (!) Что такое expand-contract pattern для zero-downtime миграций?](#q25--что-такое-expand-contract-pattern-для-zero-downtime-миграций)
- [Q26. Какие правила backward-compatible миграций надо соблюдать?](#q26-какие-правила-backward-compatible-миграций-надо-соблюдать)
- [Q27. Как тестировать миграции?](#q27-как-тестировать-миграции)
- [Q28. Как организовать миграции в multi-tenant приложении?](#q28-как-организовать-миграции-в-multi-tenant-приложении)

**Продвинутые сценарии**
- [Q29. Как Flyway и Liquibase работают в multi-module приложениях?](#q29-как-flyway-и-liquibase-работают-в-multi-module-приложениях)
- [Q30. (!) Как обрабатывать failed migrations и восстанавливаться после сбоя?](#q30--как-обрабатывать-failed-migrations-и-восстанавливаться-после-сбоя)
- [Q31. Что такое Flyway Teams (Enterprise) и его ключевые возможности?](#q31-что-такое-flyway-teams-enterprise-и-его-ключевые-возможности)
- [Q32. Как в Liquibase работает `tagDatabase` и rollback по тегу?](#q32-как-в-liquibase-работает-tagdatabase-и-rollback-по-тегу)

**Лучшие практики**
- [Q33. (!) Лучшие практики именования и структуры миграций](#q33--лучшие-практики-именования-и-структуры-миграций)
- [Q34. Как обеспечить идемпотентность и атомарность миграций?](#q34-как-обеспечить-идемпотентность-и-атомарность-миграций)
- [Q35. Как мигрировать данные (data migration) безопасно?](#q35-как-мигрировать-данные-data-migration-безопасно)

**Kubernetes и продвинутые сценарии**
- [Q36. Как запускать Flyway в Kubernetes — init containers и Job?](#q36-как-запускать-flyway-в-kubernetes--init-containers-и-job)
- [Q37. Что такое Liquibase Hub и Liquibase Pro — чем они расширяют OSS-версию?](#q37-что-такое-liquibase-hub-и-liquibase-pro--чем-они-расширяют-oss-версию)
- [Q38. Как работают Flyway Callbacks — beforeMigrate, afterMigrate и другие хуки?](#q38-как-работают-flyway-callbacks--beforemigrate-aftermigrate-и-другие-хуки)
- [Q39. Expand-contract pattern для zero-downtime миграций — как реализовать?](#q39-expand-contract-pattern-для-zero-downtime-миграций--как-реализовать)
- [Q40. Стратегии rollback в Flyway и Liquibase — undo-скрипты и команда rollback](#q40-стратегии-rollback-в-flyway-и-liquibase--undo-скрипты-и-команда-rollback)
- [Q41. Как использовать Testcontainers для интеграционного тестирования миграций?](#q41-как-использовать-testcontainers-для-интеграционного-тестирования-миграций)
- [Q42. Как безопасно мигрировать большие таблицы — pg_repack, CONCURRENTLY, batching](#q42-как-безопасно-мигрировать-большие-таблицы--pg_repack-concurrently-batching)

---

## Q1. (!) Что такое миграции базы данных и зачем они нужны?

```text
Локально таблицу users создали вручную. В staging таблицы нет, а новая версия приложения уже читает users.
Команда хочет воспроизводить схему на пустой БД и проверять каждое изменение в репозитории.
```

**Миграция базы данных** — это версионируемое, воспроизводимое изменение схемы или данных БД, оформленное в виде скрипта и применяемое автоматически. Главная идея: схема БД развивается так же, как код, — через проверяемые в Git изменения, а не через ручные правки на сервере.

Что это даёт:

- **Версионирование схемы** — каждое изменение схемы лежит в репозитории рядом с кодом, который от него зависит, и проходит обычный code review
- **Воспроизводимость**, любой разработчик поднимает базу с нуля, последовательно применив все миграции; результат воспроизводим при одинаковой СУБД и настройках
- **Консистентность окружений**, общий набор миграций позволяет проверить, до какой версии дошло каждое окружение
- **Аудит изменений**, журнал показывает применённые шаги и время, авторство прослеживается в репозитории
- **Автоматизация** — миграции применяются при старте приложения или в CI/CD pipeline, без ручного запуска SQL на проде

```mermaid
flowchart LR
    Repo["Репозиторий: V1, V2, V3"] --- Local["Локально: users создана вручную"]
    Repo --- Stage["Staging: users отсутствует"]
```

Без инструмента миграций команды скатываются к ручным SQL-скриптам, пересылке дампов и устным договорённостям. Итог предсказуем: окружения расходятся, и появляются баги, которые невозможно воспроизвести, — на одном стенде колонка есть, на другом её нет.

## Q2. Какие проблемы решает инструмент миграций?

```text
Две ветки добавляют колонки в orders. Часть стендов уже обновлена, а на одном изменения внесли вручную.
При повторном деплое нужно понять, какие скрипты уже отработали и какие ещё предстоит выполнить.
```

Инструмент миграций (`Flyway`, `Liquibase`) превращает изменение схемы в управляемый процесс. Конкретно он закрывает такие боли:

| Проблема | Решение |
|----------|---------|
| «На моей машине работает, а на staging — нет» | Единый набор миграций для всех окружений |
| Ручное применение SQL-скриптов на production | Автоматическое последовательное применение |
| Непонятно, какая версия схемы на сервере | Таблица истории миграций в самой БД |
| Параллельная разработка и запуск | Проверка уникальности версий и блокировки прогона. Порядок зависимых изменений согласует команда |
| Невозможно откатить изменение | Rollback-механизмы (особенно в `Liquibase`) |
| Тестирование схемы | Миграции запускаются в тестах через `Testcontainers` |

Оба инструмента написаны на Java и встраиваются в проект несколькими способами: CLI для ручного запуска и CI, плагины Maven/Gradle, программный API и автоконфигурация в `Spring Boot` (миграции прогоняются при старте приложения).

## Q3. (!) Что такое Flyway и как он работает?

```text
Flyway 10.15, JDBC, PostgreSQL 16. В истории успешно применены V1 и V2, файлы не менялись.
В locations лежат V4, V2, V1, V3. Настройки target и group не заданы. Все скрипты поддерживают транзакцию.
```

**`Flyway`** — инструмент миграции баз данных, основанный на принципе **версионных SQL-скриптов**: каждое изменение схемы — это пронумерованный файл, который применяется ровно один раз. Развивается компанией Redgate.

Как работает migrate по шагам:

1. При запуске `Flyway` сканирует указанную директорию (`classpath:db/migration` по умолчанию в Spring Boot и Java API) на наличие файлов миграций
2. Проверяет таблицу `flyway_schema_history` — какие миграции уже применены
3. Сортирует непримененные миграции по версии
4. Выполняет миграции по очереди, обычно в отдельной транзакции на скрипт, если СУБД и команды это допускают. Параметр `group=true` меняет границу транзакции на поддерживаемых СУБД
5. Записывает успешное применение в журнал. При полном откате неудачного шага строки об ошибке может не быть

```mermaid
flowchart LR
    F["locations: V4, V2, V1, V3"] --- M["Вызов migrate"]
    H["История: V1 и V2 успешны"] --- M
```

После вызова из вводной порядок действий можно проследить по диаграмме последовательности:

```
 Приложение           Flyway              База данных
     │                   │                     │
     │  flyway.migrate() │                     │
     │──────────────────▶│                     │
     │                   │ Читает flyway_      │
     │                   │ schema_history      │
     │                   │────────────────────▶│
     │                   │ Уже применены:V1,V2 │
     │                   │◀────────────────────│
     │                   │                     │
     │     ┌─────────────┴──────────────┐      │
     │     │ Сканирует файлы:           │      │
     │     │ V1, V2, V3, V4             │      │
     │     └─────────────┬──────────────┘      │
     │                   │   Применяет V3      │
     │                   │────────────────────▶│
     │                   │   Записывает V3     │
     │                   │────────────────────▶│
     │                   │   Применяет V4      │
     │                   │────────────────────▶│
     │                   │   Записывает V4     │
     │                   │────────────────────▶│
     │ Миграция завершена│                     │
     │◀──────────────────│                     │
     │                   │                     │
```

**Философия Flyway — простота.** Ты пишешь обычный SQL, который и так знаешь по своей СУБД; учить отдельный DSL не нужно. Платой за это становится привязка к конкретной СУБД (SQL не переносим) и отсутствие бесплатного rollback.

## Q4. (!) Какие типы миграций поддерживает Flyway?

```text
Flyway 10.15 Teams. V2 уже применён. После этого изменился текст R__active_users.sql и появился V3.
В артефакте также есть U3__add_phone.sql. Рассмотрите обычный вызов migrate.
```

Ниже три формы из примера: `V`, `R` и `U`. Отдельный механизм baseline migrations использует `B` для развёртывания новой среды из накопленного состояния. Команда `baseline` для существующей схемы разбирается в Q10.

### 1. Versioned migrations (версионные)

Успешно применённую версионную миграцию учитывает журнал. При обычном прямом прогоне ожидающие версии применяются в порядке возрастания, это и есть последовательная эволюция схемы. Подходят для любого необратимого изменения: создание таблиц, добавление колонок, индексов.

```sql
-- V1__create_users_table.sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP
);

-- V2__add_user_roles.sql
ALTER TABLE users ADD COLUMN role VARCHAR(50) DEFAULT 'USER';
CREATE INDEX idx_users_role ON users(role);
```

### 2. Repeatable migrations (повторяемые)

Не имеют версии и применяются заново **каждый раз, когда меняется их checksum** (то есть когда вы отредактировали файл). Ожидающие repeatable выполняются после ожидающих версионных, в порядке описания. Это идеально для объектов, которые проще пересоздавать целиком, чем менять по шагам: представления, функции, хранимые процедуры. Вместо `V1`, `V2`, `V3` с правками вьюхи держите один `R__`-файл и редактируете его.

```sql
-- R__create_active_users_view.sql
CREATE OR REPLACE VIEW active_users AS
SELECT id, email
FROM users
WHERE deleted_at IS NULL;
```

### 3. Undo migrations (платная версия)

Файлы с префиксом `U`, позволяют откатить конкретную версионную миграцию:

```sql
-- U2__add_user_roles.sql
DROP INDEX idx_users_role;
ALTER TABLE users DROP COLUMN role;
```

> **Важно**: Undo-миграции доступны только в платной версии `Flyway`. В Community Edition откат делается через создание новой версионной миграции.

## Q5. (!) Какое соглашение об именовании файлов миграций в Flyway?

```text
Flyway 10.15, стандартные префиксы, разделитель и суффикс. В каталоге четыре имени:
V1__create_users.sql, V1_add_email.sql, R__active_users.sql, create_orders_V2.sql.
```

Имя файла для `Flyway` — не косметика, а часть протокола: из него инструмент определяет тип миграции, её версию и описание. Поэтому соглашение строгое:

```
V<Version>__<Description>.sql
R__<Description>.sql
U<Version>__<Description>.sql
```

| Компонент | Значение | Пример |
|-----------|----------|--------|
| Prefix | `V` — версионная, `R` — повторяемая, `U` — undo | `V` |
| Version | Числовая версия у `V` и `U`. У `R` её нет | `1.2`, `1_2`, `202604121530` |
| `__` | Два подчёркивания — обязательный разделитель | `__` |
| Description | Описание миграции (подчёркивания = пробелы) | `create_users_table` |
| Suffix | Расширение файла | `.sql` |

Примеры корректных имён:

```
V1__create_users_table.sql
V1.1__add_email_index.sql
V2__add_orders_table.sql
R__refresh_materialized_views.sql
```

Примеры **некорректных** имён:

```
V1_create_users.sql      ← одно подчёркивание вместо двух
create_users_V1.sql      ← нет префикса в начале
```

> **Рекомендация для команд**: используйте timestamp-версии (`V20260412153000__...`) вместо порядковых номеров. При параллельной разработке двое легко создадут две разные `V5__`-миграции в разных ветках, при merge получится конфликт версий. Timestamp снижает вероятность коллизий. CI всё равно проверяет уникальность числовых версий. С `validateMigrationNaming=true` Flyway сообщает о нарушениях соглашения, которые при значении `false` может проигнорировать.

## Q6. Что такое таблица flyway_schema_history?

```text
Flyway 10.15. В строке V2 истории указаны success=true, checksum=143, script=V2__add_email.sql.
Скрипт с тем же именем в текущем артефакте даёт checksum=289. Фактическую схему ещё не проверяли.
```

`flyway_schema_history` — служебная таблица, которую `Flyway` создаёт автоматически в целевой БД. Это «журнал» применённых миграций: именно по нему `Flyway` понимает, что уже накатано, а что предстоит, и проверяет, не менялись ли уже применённые скрипты.

Ключевые колонки:

| Колонка | Назначение |
|---------|------------|
| `installed_rank` | Порядок применения |
| `version` | Версия миграции (`NULL` для repeatable) |
| `description` | Описание из имени файла |
| `type` | `SQL`, `JDBC`, `BASELINE` и т.д. |
| `script` | Имя файла миграции |
| `checksum` | CRC32 для SQL. Для Java-миграции значение можно задать явно |
| `installed_by` | Пользователь БД |
| `installed_on` | Время применения |
| `execution_time` | Время выполнения (мс) |
| `success` | Успешность (`true`/`false`) |

Колонка `checksum`, защита от незаметного изменения истории. Если checksum версионного SQL в артефакте отличается от сохранённого, `validate` сообщает о расхождении. Фактические объекты схемы сравнивают отдельно. Это не даёт случайно поменять прошлое: история должна быть неизменной, новое изменение, всегда новая миграция.

```sql
SELECT version, description, checksum, success
FROM flyway_schema_history
ORDER BY installed_rank;
```

## Q7. Какие основные команды Flyway существуют?

```text
Flyway 10.15. Оператору нужно узнать статус V8, проверить совпадение артефакта с журналом и затем применить ожидающие файлы.
Схему и журнал до принятия решения менять нельзя.
```

Для повседневной работы полезны семь команд из таблицы. На практике в CI/CD рабочая лошадка, `migrate` (накатить) и `validate` (проверить целостность); `info` нужен для диагностики, `repair` и `baseline`, для нештатных ситуаций, а `clean`, опасный инструмент для dev.

| Команда | Назначение |
|---------|------------|
| `migrate` | Применяет все непримененные миграции |
| `clean` | Удаляет поддерживаемые объекты управляемых схем, включая таблицы с данными |
| `info` | Показывает состояние всех миграций |
| `validate` | Проверяет, что примененные миграции совпадают с файлами |
| `baseline` | Помечает существующую БД как baseline для начала миграций |
| `repair` | Исправляет таблицу history (удаляет неудачные, обновляет checksum) |
| `undo` | Откатывает последнюю миграцию (платная версия) |

Использование через Gradle:

```groovy
plugins {
    id 'java'
    id 'org.flywaydb.flyway' version '10.15.0'
}

repositories { mavenCentral() }
dependencies {
    implementation 'org.flywaydb:flyway-database-postgresql:10.15.0'
    runtimeOnly 'org.postgresql:postgresql:42.7.3'
}

flyway {
    url = 'jdbc:postgresql://localhost:5432/mydb'
    user = 'postgres'
    password = System.getenv('FLYWAY_PASSWORD')
}
```

```bash
./gradlew flywayMigrate
./gradlew flywayInfo
./gradlew flywayValidate
```

## Q8. (!) Что такое Flyway Callbacks и для чего они используются?

```text
Flyway 10.15.0, JDBC. Первый migrate выполняет SQL файлов V1 и V2, второй не находит новых миграций.
Оба вызова успешны. Нужны записи о начале каждой миграционной фазы и о завершении SQL каждого файла без ошибки.
```

**Callbacks** — это хуки, которые `Flyway` вызывает на определённых этапах жизненного цикла миграции (до/после `migrate`, до/после каждого файла, при ошибке и т.д.). Они нужны для логики, которую неудобно или неправильно держать в самих миграциях, — сквозных задач вроде аудита или подготовки окружения.

Основные callback-события:

| Callback | Когда вызывается |
|----------|-----------------|
| `beforeMigrate` | Перед началом миграции |
| `afterMigrate` | В конце успешной миграционной фазы, в том числе без новых файлов |
| `afterMigrateError` | После ошибки миграции |
| `beforeEachMigrate` | Перед каждым отдельным файлом |
| `afterEachMigrate` | После успешного выполнения SQL файла, до записи успеха в историю |
| `beforeValidate` | Перед валидацией |
| `beforeClean` / `afterClean` | До/после clean |

### SQL Callback

Файл с именем события размещают в настроенном каталоге callbacks. В примере таблица `migration_prerequisite` уже создана инфраструктурой тестового стенда. Запрос завершится ошибкой, если таблица недоступна.

```sql
-- beforeMigrate.sql
-- Проверка доступности справочной таблицы в целевой схеме.
SELECT id FROM migration_prerequisite LIMIT 0;
```

### Java Callback

```java
@Component
public class FlywayCallbackLogger implements Callback {

    @Override
    public boolean supports(Event event, Context context) {
        return event == Event.BEFORE_MIGRATE || event == Event.AFTER_EACH_MIGRATE;
    }

    @Override
    public boolean canHandleInTransaction(Event event, Context context) {
        return true;
    }

    @Override
    public void handle(Event event, Context context) {
        String message = event == Event.BEFORE_MIGRATE
            ? "Начало миграционной фазы"
            : "SQL выполнен для " + context.getMigrationInfo().getScript();
        System.getLogger(getClass().getName()).log(System.Logger.Level.INFO, message);
    }

    @Override
    public String getCallbackName() {
        return "flyway-callback-logger";
    }
}
```

Логгер запишет начало, V1 и V2 в первом прогоне и только начало во втором. Событие `afterMigrate` возникает в обоих прогонах, но этот логгер на него не подписан.

Callbacks удобны для аудита, проверки расширений и прав. Flyway не регистрирует их как отдельные версии. Сообщение о выполнении SQL может сохраниться и при последующем откате транзакции. Для учёта зафиксированных изменений сверяйте историю, а результат вызова `migrate()` регистрируйте на стороне вызывающего кода. Пример сбоя разобран в Q38.

## Q9. Что такое placeholders в Flyway?

```text
Flyway 10.15, JDBC, PostgreSQL 16. В SQL есть CREATE TABLE ${schema_name}.config (...).
Из доверенной конфигурации передаётся schema_name=app_dev. У роли есть право на создание таблиц в app_dev.
```

**Placeholders** — это переменные в SQL-скриптах, которые `Flyway` подставляет на этапе выполнения (синтаксис по умолчанию — `${name}`). Нужны, чтобы один и тот же скрипт работал в разных окружениях без копипасты: имя схемы, признак среды, права для конкретного пользователя задаются снаружи, а не зашиваются в файл.

```sql
-- V3__create_schema.sql
CREATE SCHEMA IF NOT EXISTS ${schema_name};
CREATE TABLE ${schema_name}.config (
    key VARCHAR(100) PRIMARY KEY,
    value TEXT
);
INSERT INTO ${schema_name}.config (key, value)
VALUES ('env', '${environment}');
```

Конфигурация в `application.yml`:

```yaml
spring:
  flyway:
    placeholders:
      schema_name: "app"
      environment: "production"
```

Или в `flyway.conf`:

```properties
flyway.placeholders.schema_name=app
flyway.placeholders.environment=production
```

Встроенные placeholders:

| Placeholder | Значение |
|-------------|----------|
| `${flyway:defaultSchema}` | Схема по умолчанию |
| `${flyway:user}` | Пользователь БД |
| `${flyway:database}` | Имя базы данных |
| `${flyway:timestamp}` | Текущее время |

> **Важно**: значение подставляется текстом. Используйте только контролируемую конфигурацию, а идентификаторы и литералы оформляйте по правилам СУБД. Для repeatable изменение подставленного значения может изменить checksum и вызвать повторное выполнение.

## Q10. Что такое baseline в Flyway?

```text
Flyway 10.15. Существующая схема соответствует V1, журнала ещё нет. В артефакте лежат V1 и V2.
Команда проверила схему и указала baselineVersion=1. Что изменится после baseline и следующего migrate?
```

**Baseline** — это способ «подружить» `Flyway` с **уже существующей базой**, которую раньше вели без инструмента миграций. Команда фиксирует текущее состояние схемы как стартовую точку, с которой начнётся отсчёт миграций.

Проблема, которую он решает: у вас есть production-база с десятками таблиц, но без `flyway_schema_history`. При `baselineOnMigrate=false` Flyway откажется мигрировать непустую управляемую схему без таблицы истории. До baseline сравните фактическую схему с состоянием выбранной версии. Сама команда сравнение не выполняет.

Решение:

```bash
# Пометить текущее состояние БД как версию 1
flyway -baselineVersion=1 baseline
```

После этого `Flyway`:
1. Создаёт таблицу `flyway_schema_history`
2. Добавляет запись с типом `BASELINE` и указанной версией
3. Версионные миграции до `baselineVersion` включительно будут пропущены
4. Новые миграции (V2, V3...) будут применяться как обычно

```yaml
# application.yml — автоматический baseline при первом запуске
spring:
  flyway:
    baseline-on-migrate: true
    baseline-version: 1
```

При автоматическом baseline особенно важно проверить целевую схему: инструмент примет существующее состояние за указанную версию. Файл `B5__baseline.sql` решает отдельную задачу: он может заменить цепочку ранних версий при развёртывании новой среды.

## Q11. Когда и как используется команда repair?

```text
Flyway 10.15, MySQL 8.4/InnoDB. Первый ALTER из V7 завершился, второй вернул ошибку.
Есть колонка от первого ALTER и запись V7 с success=false. В отдельном случае validate сообщает о несовпадении checksum уже успешной V5.
```

`repair` чинит таблицу `flyway_schema_history`, когда её состояние перестаёт совпадать с реальностью. Важно понимать: `repair` правит только журнал, а не саму схему, он не выполняет и не откатывает SQL. Команда также выравнивает тип и описание применённых миграций и помечает отсутствующие файлы как удалённые. Для `repair` указывайте те же `locations`, что и для `migrate`.

### 1. Неудачная миграция (failed migration)

Если миграция упала на БД без транзакционного DDL (например, `MySQL`, `Oracle`), в `flyway_schema_history` остаётся запись с `success=false`. Новый `migrate` не пройдёт, пока эта запись не будет удалена.

```bash
# Удалить записи о неудачных миграциях
flyway repair
# Исправить SQL и повторить
flyway migrate
```

### 2. Изменённый checksum

Если файл миграции был отредактирован после применения (например, исправили опечатку в комментарии), `validate` упадёт из-за несовпадения checksum. `repair` обновит checksum в history-таблице.

Для случайно изменённого применённого файла восстановите исходник. Выравнивание checksum уместно после проверки и согласования расхождения. Автоматический `repair` перед каждым стартом может скрыть несоответствие артефакта и журнала.

> **Важно**: `repair` не откатывает SQL, который уже выполнился. Если часть DDL-команд из неудачной миграции успела примениться (на БД без транзакционного DDL), нужно вручную привести БД в консистентное состояние.

## Q12. Что делает команда clean и почему она опасна?

```text
Flyway 10.15. В изолированной тестовой БД указаны schemas=app_test, cleanDisabled=false.
В app_test есть таблица с тестовыми данными и служебный журнал. Рассмотрите действие команды clean.
```

При разрешённом `clean` Flyway удаляет поддерживаемые объекты настроенных схем, включая таблицы с данными и размещённый там журнал. В PostgreSQL объекты расширений могут остаться.

```bash
flyway -environment=disposable_test -cleanDisabled=false clean
flyway -environment=disposable_test migrate
```

Пример предполагает настроенное TOML-окружение `disposable_test` с отдельной одноразовой БД. Восстановление через `migrate` вернёт схему и предусмотренные скриптами данные.

Когда полезна:
- В **dev/test** — для быстрого сброса БД к чистому состоянию
- В CI — для проверки, что миграции корректно создают схему с нуля

Почему опасна:
- На **production** вызовет полную потерю данных
- Команда действует по фактическому подключению и списку управляемых схем

Защита от случайного запуска:

```yaml
spring:
  flyway:
    clean-disabled: true  # Запретить clean (рекомендация для production)
```

Начиная с `Flyway 9+`, `cleanDisabled=true` — **значение по умолчанию**, что значительно снижает риск случайного удаления данных.

## Q13. (!) Что такое Liquibase и чем он отличается от Flyway?

```text
Команда сравнивает Flyway 10.15 Community и Liquibase 4.33 Community для миграций PostgreSQL 16.
Один проект хранит V1__create.sql, другой использует XML с addColumn и параллельно допускает formatted SQL.
```

**`Liquibase`**, инструмент миграции, построенный на changelog с changeset-ами. Изменения можно описать декларативно через change types или написать SQL. Например, из декларативного `addColumn` Liquibase генерирует SQL для целевой СУБД. Описывать изменения можно в XML, YAML, JSON или SQL.

Главное следствие этой абстракции: часть декларативных миграций можно применять к нескольким СУБД после проверки поддерживаемых типов и поведения, есть встроенный rollback, preconditions и diff, то, чего у `Flyway` либо нет, либо это платно. Платой становится более высокий порог входа (свой DSL) по сравнению с «просто SQL».

Ключевые отличия от `Flyway`:

| Аспект | `Flyway` | `Liquibase` |
|--------|----------|-------------|
| Формат миграций | SQL (+ Java) | XML, YAML, JSON, SQL |
| Единица изменения | Файл миграции | Changeset внутри Changelog |
| Rollback | Платная версия (Undo) | Встроенный (Community) |
| Preconditions | Нет | Да |
| Contexts/Labels | Нет | Да |
| Database diff | Возможности сравнения зависят от коммерческой редакции | Базовый `diff` в Community |
| Кривая обучения | Низкая | Средняя |
| Философия | SQL-first, простота | Абстракция, гибкость |

```mermaid
flowchart LR
    F["Проект A: V1__create.sql"] --- DB["PostgreSQL 16"]
    L["Проект B: changelog.xml"] --- DB
```

Порядок версий Flyway и состав changelog Liquibase на одном примере:

```
        Flyway                              Liquibase
   (линейная цепочка)                  (дерево changelog-а)

┌───────────────────┐                 ┌──────────────────────┐
│ V1__create.sql    │                 │ master-changelog.xml │
└─────────┬─────────┘                 └──────────┬───────────┘
          │                                      │
          ▼                       ┌──────────────┼──────────────┐
┌───────────────────┐             ▼              ▼              ▼
│ V2__alter.sql     │       ┌───────────┐  ┌───────────┐  ┌───────────┐
└─────────┬─────────┘       │changeset-1│  │changeset-2│  │changeset-3│
          │                 └─────┬─────┘  └─────┬─────┘  └───────────┘
          ▼                       │              │
┌───────────────────┐            ▼              ▼
│ V3__data.sql      │       ┌───────────┐  ┌───────────┐
└───────────────────┘       │rollback-1 │  │rollback-2 │
                            └───────────┘  └───────────┘
```

## Q14. (!) Что такое Changelog и Changeset в Liquibase?

```text
Liquibase 4.33. Корневой файл явно включает a.xml перед b.xml. В обоих файлах есть changeset id=1, author=team.
Пути различаются, logicalFilePath и фильтры отсутствуют. База пустая.
```

### Changelog

**Changelog**, корневой файл (или дерево файлов), который задаёт **упорядоченный список** всех изменений базы. Это оглавление миграций: в нём через `include`/`includeAll` подключаются отдельные файлы, а порядок применения определяется порядком записей в changelog при явных `include`. `includeAll` по умолчанию обходит файлы в алфавитном порядке.

```xml
<!-- db/changelog/db.changelog-master.xml -->
<databaseChangeLog
    xmlns="http://www.liquibase.org/xml/ns/dbchangelog"
    xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
    xsi:schemaLocation="http://www.liquibase.org/xml/ns/dbchangelog
        http://www.liquibase.org/xml/ns/dbchangelog/dbchangelog-latest.xsd">

    <include file="db/changelog/changes/001-create-users.xml"/>
    <include file="db/changelog/changes/002-add-orders.xml"/>
</databaseChangeLog>
```

### Changeset

**Changeset**, единица применения и учёта изменений, аналог одной миграции в `Flyway`. Уникален по тройке `id` + `author` + путь к файлу, именно по ней `Liquibase` решает, выполнялся ли changeset. При изменении любого компонента тройки Liquibase может считать changeset новым. При переносе файла сохраните исторический путь через `logicalFilePath`. Транзакционность зависит от `runInTransaction` и СУБД.

```xml
<changeSet id="001" author="sergey">
    <createTable tableName="users">
        <column name="id" type="BIGINT" autoIncrement="true">
            <constraints primaryKey="true"/>
        </column>
        <column name="email" type="VARCHAR(255)">
            <constraints nullable="false" unique="true"/>
        </column>
        <column name="created_at" type="TIMESTAMP" defaultValueComputed="CURRENT_TIMESTAMP"/>
    </createTable>
    <rollback>
        <dropTable tableName="users"/>
    </rollback>
</changeSet>
```

Каждый changeset может содержать:
- Одно или несколько **изменений** (change types: `createTable`, `addColumn`, `createIndex`...)
- Блок **rollback** для отката
- **Preconditions** для условного выполнения
- Атрибуты `context`, `labels`, `runAlways`, `runOnChange`

## Q15. В каких форматах можно описывать миграции в Liquibase?

```text
Liquibase 4.33 Community. Команда переносит декларативное добавление users.phone из XML в другой формат.
Часть разработчиков хочет сохранить декларативный тип изменения, часть предпочитает написать ALTER TABLE вручную.
```

`Liquibase` поддерживает 4 формата описания миграций, XML, YAML и JSON описывают декларативные change types. В formatted SQL SQL-команды и обратные операции задаёт автор. Поддержка директив и preconditions зависит от формата, версии и редакции. Краткий ориентир: XML, самый полный и проверяемый по схеме (валидация в IDE); YAML/JSON удобны командам, которые и так живут в этих форматах; formatted SQL, компромисс для тех, кто хочет писать обычный SQL, но при этом получить rollback и трекинг changeset-ов от `Liquibase`.

### XML

```xml
<changeSet id="001" author="sergey">
    <addColumn tableName="users">
        <column name="phone" type="VARCHAR(20)"/>
    </addColumn>
</changeSet>
```

### YAML

```yaml
databaseChangeLog:
  - changeSet:
      id: "001"
      author: sergey
      changes:
        - addColumn:
            tableName: users
            columns:
              - column:
                  name: phone
                  type: VARCHAR(20)
```

### JSON

```json
{
  "databaseChangeLog": [{
    "changeSet": {
      "id": "001",
      "author": "sergey",
      "changes": [{
        "addColumn": {
          "tableName": "users",
          "columns": [{"column": {"name": "phone", "type": "VARCHAR(20)"}}]
        }
      }]
    }
  }]
}
```

### SQL (formatted SQL changelog)

```sql
--liquibase formatted sql

--changeset sergey:001
ALTER TABLE users ADD COLUMN phone VARCHAR(20);

--rollback ALTER TABLE users DROP COLUMN phone;
```

## Q16. Как Liquibase отслеживает выполненные миграции?

```text
Liquibase 4.33. Два процесса вызывают update для одной схемы с общими служебными таблицами.
В первом процессе выполнен changeset id=42, author=team, файл changes.xml. Второй видит тот же changelog.
```

`Liquibase` создаёт две служебные таблицы: одну для истории, другую для блокировки. Это аналог `flyway_schema_history`, только разнесённый на две сущности.

### DATABASECHANGELOG

Журнал применённых changeset-ов — по нему `Liquibase` понимает, что уже выполнено. Аналог `flyway_schema_history`, только хеш считается по содержимому changeset, а не файла целиком:

| Колонка | Назначение |
|---------|------------|
| `ID` | ID changeset |
| `AUTHOR` | Автор |
| `FILENAME` | Путь к changelog-файлу |
| `DATEEXECUTED` | Время выполнения |
| `ORDEREXECUTED` | Порядок выполнения |
| `EXECTYPE` | `EXECUTED`, `FAILED`, `SKIPPED`, `RERAN`, `MARK_RAN` |
| `MD5SUM` | Версионированная контрольная сумма changeset. Liquibase учитывает его изменения, а не весь файл побайтно |
| `DESCRIPTION` | Описание (автоматическое) |
| `TAG` | Тег для rollback по тегу |

### DATABASECHANGELOGLOCK

Таблица-блокировка: один инстанс захватывает её перед миграцией, остальные ждут. Так предотвращается одновременный запуск `Liquibase` с нескольких реплик приложения, который иначе привёл бы к гонке и порче схемы.

| Колонка | Назначение |
|---------|------------|
| `ID` | Всегда `1` |
| `LOCKED` | `true`/`false` |
| `LOCKGRANTED` | Когда захвачена |
| `LOCKEDBY` | Кто захватил (hostname + IP) |

> **Проблема на практике**: если приложение упало во время миграции, блокировка может остаться. Проверьте, что активных прогонов нет. Для оставленной блокировки используйте `liquibase release-locks`.

## Q17. (!) Как работает rollback в Liquibase?

```text
Liquibase 4.33, PostgreSQL 16. Успешный changeset 1 содержит createTable, а успешный changeset 2 содержит произвольный SQL UPDATE без rollback.
Оператор планирует откатить оба изменения.
```

`Liquibase` предоставляет полноценный rollback-механизм **в Community Edition** — это одно из ключевых преимуществ перед `Flyway`.

### Авто-rollback

Сила декларативного подхода в том, что для обратимых change types `Liquibase` сам знает обратную операцию и генерирует rollback без вашего участия:

| Change Type | Автоматический Rollback |
|-------------|------------------------|
| `createTable` | `dropTable` |
| `addColumn` | `dropColumn` |
| `createIndex` | `dropIndex` |
| `addForeignKeyConstraint` | `dropForeignKeyConstraint` |
| `insert` | Обратный SQL задаёт автор |

### Ручной rollback

Для произвольного SQL `Liquibase` не может угадать, как откатить изменение, — обратную операцию нужно задать самому в блоке `<rollback>`:

```xml
<changeSet id="003" author="sergey">
    <sql>
        ALTER TABLE users ADD COLUMN status VARCHAR(20);
    </sql>
    <rollback>
        ALTER TABLE users DROP COLUMN status;
    </rollback>
</changeSet>
```

Откат примера удаляет колонку и все её текущие значения. Для произвольного `UPDATE` без сохранённых исходных значений восстановление данных отдельным SQL может быть невозможно.

### Команды отката

```bash
# Откатить последние N changeset-ов
liquibase rollback-count --count=3 --changelog-file=changelog.xml

# Откатить до указанного тега
liquibase rollback --tag=release-1.0 --changelog-file=changelog.xml

# Откатить до указанной даты
liquibase rollback-to-date --date=2026-04-01 --changelog-file=changelog.xml

# Сгенерировать SQL отката (без выполнения) — для ревью
liquibase rollback-count-sql --count=3 --changelog-file=changelog.xml
```

### Тегирование

```bash
liquibase tag --tag=release-1.0
```

```xml
<changeSet id="tag-release" author="sergey">
    <tagDatabase tag="release-1.0"/>
</changeSet>
```

## Q18. Что такое preconditions в Liquibase?

```text
Liquibase 4.33. В PostgreSQL таблица audit_log уже есть. У changeset с createTable стоит условие NOT tableExists(audit_log), onFail=MARK_RAN.
Проверка выполнена без ошибки JDBC. Changeset ещё отсутствует в журнале.
```

**Preconditions** — условия, которые `Liquibase` проверяет перед выполнением changeset. Они делают миграцию умной: changeset срабатывает только если БД в нужном состоянии. Типичные применения — идемпотентность (не создавать таблицу, если уже есть), привязка к конкретной СУБД и проверка инвариантов данных перед опасной операцией.

```xml
<changeSet id="005" author="sergey">
    <preConditions onFail="MARK_RAN">
        <not>
            <tableExists tableName="audit_log"/>
        </not>
    </preConditions>
    <createTable tableName="audit_log">
        <column name="id" type="BIGINT" autoIncrement="true">
            <constraints primaryKey="true"/>
        </column>
        <column name="action" type="VARCHAR(50)"/>
        <column name="timestamp" type="TIMESTAMP"/>
    </createTable>
</changeSet>
```

Что произойдёт, если условие не выполнилось, задаёт атрибут `onFail`. Разница между `CONTINUE` и `MARK_RAN` тонкая, но важная: `MARK_RAN` помечает changeset как выполненный и больше к нему не вернётся, а `CONTINUE` просто пропускает его сейчас и повторит проверку при следующем запуске.

| Значение | Поведение |
|----------|-----------|
| `HALT` | Остановить выполнение (по умолчанию) |
| `CONTINUE` | Пропустить changeset, не записывать в историю |
| `MARK_RAN` | Пропустить changeset, записать как выполненный |
| `WARN` | Вывести предупреждение, выполнить changeset |

Перед `MARK_RAN` для существующего объекта проверьте его определение. `tableExists` подтверждает имя, но не состав колонок или ограничений. Ошибку самой проверки задаёт `onError`.

Доступные проверки: `tableExists`, `columnExists`, `indexExists`, `viewExists`, `foreignKeyConstraintExists`, `dbms`, `runningAs`, `sqlCheck`, `changeSetExecuted` и другие.

```xml
<!-- Применять только на PostgreSQL -->
<preConditions>
    <dbms type="postgresql"/>
</preConditions>

<!-- Проверить значение в БД -->
<preConditions>
    <sqlCheck expectedResult="0">
        SELECT COUNT(*) FROM users WHERE role = 'ADMIN'
    </sqlCheck>
</preConditions>
```

## Q19. Что такое contexts и labels в Liquibase?

```text
Liquibase 4.33. В changelog есть общий changeset без меток, seed с context="@test" и миграция с labels="feature-123".
Планируется запуск с --context-filter=production и --label-filter=feature-123.
```

### Contexts

**Contexts** позволяют включать или выключать changeset-ы в зависимости от окружения. Помечаете changeset контекстом (`test`, `dev or staging`), а при запуске указываете активные контексты — выполнятся только подходящие. Классический сценарий: тестовые данные накатываются на dev/test, но не на production.

```xml
<!-- Выполнится только в test-окружении -->
<changeSet id="010" author="sergey" context="@test">
    <insert tableName="users">
        <column name="email" value="test@example.com"/>
        <column name="role" value="ADMIN"/>
    </insert>
</changeSet>

<!-- При заданном фильтре подходит для dev или staging. Без фильтра тоже допускается. -->
<changeSet id="011" author="sergey" context="dev or staging">
    <sql>INSERT INTO config (key, value) VALUES ('debug', 'true');</sql>
</changeSet>
```

Запуск с указанием контекста:

```bash
liquibase update --context-filter=production --changelog-file=changelog.xml
```

```yaml
# application.yml
spring:
  liquibase:
    contexts: production
```

Без runtime-фильтра обычный `context="test"` сам по себе не исключает changeset из прогона. Префикс `@` в `context="@test"` требует явного совпадения.

### Labels

**Labels**, второй механизм фильтрации, технически похожий на contexts. Принципиальная разница в том, где живёт логика выражения: у contexts логическое условие (`dev or staging`) пишется на самом changeset, а у labels changeset просто помечается тегами (`feature-123`), и логика выбора задаётся в фильтре при запуске (`--label-filter`). На практике contexts удобны для окружений, labels, для фич, спринтов и релизов.

```xml
<changeSet id="012" author="sergey" labels="feature-123, sprint-42">
    <addColumn tableName="users">
        <column name="avatar_url" type="VARCHAR(500)"/>
    </addColumn>
</changeSet>
```

```bash
# Выбрать feature-123 вместе с общими changeset-ами без labels
liquibase update --label-filter=feature-123 --changelog-file=changelog.xml
```

В примере проходят общий changeset без меток и изменение с `feature-123`. Для seed не совпал контекст. Если добавить четвёртый changeset только с `labels="feature-456"`, фильтр `feature-123` его исключит. Пустой список меток и другая непустая метка дают разные результаты.

| Аспект | Contexts | Labels |
|--------|----------|--------|
| Задаётся на | Changeset | Changeset |
| Фильтруется при | Запуске (`--context-filter`) | Запуске (`--label-filter`) |
| Логические выражения | На changeset (`dev or staging`) | В фильтре при запуске |
| Типичное применение | Окружения (dev, prod) | Фичи, спринты, релизы |

## Q20. Что делает команда diff в Liquibase?

```text
Liquibase 4.33, PostgreSQL 16. В эталонной базе есть users.email, в целевой базе колонки нет.
Обе базы доступны для чтения метаданных. Нужно выявить отличие и отдельно получить черновик миграции на ревью.
```

`diff` сравнивает **две базы** (или базу с офлайн-снимком) и показывает, чем они отличаются. Главное применение — поймать «дрифт»: ручные изменения, которые кто-то внёс на сервере в обход миграций и из-за которых окружения разъехались.

```bash
# Сравнить reference-БД с target-БД
liquibase diff \
    --reference-url=jdbc:postgresql://localhost/reference_db \
    --reference-username=postgres \
    --url=jdbc:postgresql://localhost/target_db \
    --username=postgres
```

Результат показывает:
- Отсутствующие/лишние таблицы, колонки, индексы, FK, представления, процедуры
- Различия в типах данных, constraints, default values

Доступные типы объектов и полнота сравнения зависят от драйвера, СУБД и редакции. Например, базовый diff подходит для колонок и индексов, а поддержку процедур проверяют отдельно.

### diff-changelog

Генерирует changelog для приведения target-БД к состоянию reference-БД:

```bash
liquibase diff-changelog \
    --reference-url=jdbc:postgresql://localhost/reference_db \
    --url=jdbc:postgresql://localhost/target_db \
    --changelog-file=diff-changelog.xml
```

> **Важно**: `diff` полезен для обнаружения «дрифта» (ручных изменений на production), но **не рекомендуется** для генерации production-миграций — автоматически сгенерированные changesets часто требуют ручной доработки (порядок, данные, rollback).

## Q21. (!) Flyway vs Liquibase: ключевые различия

```text
Команда сравнивает Flyway 10.15 Community и Liquibase 4.33 Community. Нужны история применения, диагностика отличий checksum и поддержка собственных SQL.
Отдельно оценивают формат источников, порядок выполнения и возможности отката.
```

Если свести всё к одной фразе: `Flyway` ставит на **простоту** (пишешь привычный SQL, но привязан к СУБД и без бесплатного rollback), `Liquibase` — на **гибкость и переносимость** (абстрактный DSL, rollback и diff из коробки, но выше порог входа). Развёрнуто:

| Критерий | `Flyway` | `Liquibase` |
|----------|----------|-------------|
| **Формат миграций** | SQL + Java | XML, YAML, JSON, SQL |
| **Философия** | «Пиши SQL, который знаешь» | «Описывай изменения абстрактно» |
| **Rollback (бесплатно)** | Нет (только новая миграция) | Да (auto + manual) |
| **Preconditions** | Нет | Да |
| **Contexts/Environments** | Через profiles/placeholders | Встроенные contexts + labels |
| **Database diff** | Зависит от редакции Flyway | Базовый `diff` в Community |
| **Переносимость** | Определяется SQL и Java-кодом миграции | Change types генерируют SQL для поддерживаемых СУБД. Произвольный SQL и особенности типов требуют проверки |
| **Кривая обучения** | Очень низкая | Средняя |
| **Spring Boot** | Автоконфигурация из коробки | Автоконфигурация из коробки |
| **Порядок миграций** | По версии файла | По порядку в changelog |
| **Checksum** | CRC32 по содержимому файла | MD5 по changeset |
| **Community** | Очень большое (Redgate) | Большое |
| **Лицензия** | Apache 2.0 (Community 10.15) | Для 4.33 и ветки 5.x проверяйте лицензию конкретного дистрибутива |

> **Что спрашивают на собеседовании**: интервьюеры ожидают, что вы знаете оба инструмента, понимаете trade-offs и можете обосновать выбор для конкретного проекта. «Мы используем Flyway, потому что он проще» — слабый ответ. «Мы выбрали Flyway, потому что команда пишет database-specific SQL, rollback нам не нужен (мы используем expand-contract), а низкий порог входа важен для онбординга» — сильный ответ.

## Q22. Когда выбрать Flyway, а когда Liquibase?

```text
Проект A работает только с PostgreSQL 16, предпочитает SQL и исправляет схему новыми версиями. Проект B поддерживает две СУБД и требует декларативные изменения, условия и обратные операции.
Обе команды могут тестировать миграции на всех целевых СУБД.
```

### Выбирайте Flyway, если:

- Команда пишет **database-specific SQL** и не планирует менять СУБД
- Важна **простота** и минимальный порог входа
- Команда исправляет схему новыми миграциями, сохраняя историю уже применённых версий
- Используете expand-contract pattern для zero-downtime (см. [стратегии деплоя](../cicd/deployment-strategies-interview.md))

### Выбирайте Liquibase, если:

- Нужна **поддержка нескольких СУБД** одними миграциями (XML change types)
- Требуется встроенный **rollback** без платной лицензии
- Нужны **preconditions** для условного применения миграций
- Сложная **среда с множеством окружений** (contexts + labels)
- Нужен **database diff** для обнаружения дрифта

Выбирайте по требованиям к миграциям и проверкам. Размер проекта сам по себе мало говорит о нужных возможностях.

## Q23. (!) Как Spring Boot автоконфигурирует Flyway и Liquibase?

```text
Spring Boot 3.5, JDBC и JPA, один основной DataSource для PostgreSQL 16. В двух независимых прогонах подключён ровно один инструмент: Flyway с PostgreSQL-модулем либо liquibase-core.
Пользовательских бинов и отдельного URL для миграций нет, автоматическая инициализация включена. В обоих прогонах spring.jpa.defer-datasource-initialization=false.
```

Spring Boot 3.5 запускает миграции при старте, если есть нужные зависимости, подходящий DataSource или отдельное подключение инструмента и автоконфигурация включена. При `spring.jpa.defer-datasource-initialization=false` Boot обнаруживает `EntityManagerFactory` как потребителя инициализации БД. При `true` этот механизм исключает его из списка зависимых бинов. Для такого запуска проверьте порядок отдельно.

В зависимостях примера версии предоставляет BOM Spring Boot 3.5. Проверьте фактические версии инструментов в конкретной сборке.

### Flyway

```groovy
// build.gradle
dependencies {
    implementation 'org.flywaydb:flyway-core'
    // Для PostgreSQL дополнительно:
    implementation 'org.flywaydb:flyway-database-postgresql'
}
```

По умолчанию:
- Миграции ищутся в `classpath:db/migration`
- Используется основной `DataSource`
- Миграции запускаются **до** инициализации `Hibernate`/JPA

```yaml
# application.yml
spring:
  flyway:
    enabled: true                    # default: true
    locations: classpath:db/migration
    baseline-on-migrate: false
    clean-disabled: true             # default с Flyway 9+
    out-of-order: false
    validate-on-migrate: true
```

### Liquibase

```groovy
dependencies {
    implementation 'org.liquibase:liquibase-core'
}
```

```yaml
spring:
  liquibase:
    enabled: true
    change-log: classpath:db/changelog/db.changelog-master.xml
    contexts: production
    default-schema: public
```

### Порядок инициализации

```mermaid
flowchart LR
    D["Основной DataSource: PostgreSQL 16"] --- F["Прогон A: Boot и Flyway"]
    D --- L["Прогон B: Boot и Liquibase"]
    F --- J["JPA использует схему"]
    L --- J
```

Flyway и Liquibase имеют независимые условия автоконфигурации. Наличие Flyway в classpath само по себе не выключает Liquibase. Для общей схемы назначьте один инструмент или явно задайте отдельные цели и порядок для двух. При необходимости выберите `@FlywayDataSource`, `@LiquibaseDataSource` либо отдельные URL и учётные данные. [Spring Boot 3.5, инициализация БД](https://docs.spring.io/spring-boot/3.5/how-to/data-initialization.html)

> **Важно**: `spring.jpa.hibernate.ddl-auto` должен быть `none` или `validate` при использовании инструмента миграций. Значение `update` или `create` будет конфликтовать с миграциями.

### Кастомизация через Java

```java
@Configuration
public class FlywayConfig {

    @Bean
    public FlywayMigrationStrategy flywayMigrationStrategy() {
        return flyway -> {
            System.getLogger(getClass().getName()).log(
                System.Logger.Level.INFO, "Запуск Flyway");
            flyway.migrate();
        };
    }
}
```

## Q24. Как настроить миграции для нескольких DataSource?

```text
Spring Boot 3.5. Два DataSource ведут к разным БД PostgreSQL 16. Для primary и secondary есть независимые скрипты, у обоих начинается нумерация с V1.
Обе БД нужно обновить до запуска потребителей.
```

Автоконфигурация выбирает источник для одного стандартного экземпляра каждого инструмента. Чтобы мигрировать две БД, назначьте каждой своё подключение, набор файлов и журнал. Для Flyway нужны инициализаторы или явные вызовы `migrate()`. Для потребителей проверьте порядок запуска относительно обеих миграций.

### Flyway с несколькими DataSource

```java
@Configuration
public class MultiDatabaseFlywayConfig {

    @Bean
    public Flyway primaryFlyway(@Qualifier("primaryDataSource") DataSource ds) {
        return Flyway.configure()
            .dataSource(ds)
            .locations("classpath:db/migration/primary")
            .table("flyway_schema_history")
            .load();
    }

    @Bean
    public Flyway secondaryFlyway(@Qualifier("secondaryDataSource") DataSource ds) {
        return Flyway.configure()
            .dataSource(ds)
            .locations("classpath:db/migration/secondary")
            .table("flyway_schema_history")
            .load();
    }

    @Bean
    public FlywayMigrationInitializer primaryFlywayInitializer(
            @Qualifier("primaryFlyway") Flyway flyway) {
        return new FlywayMigrationInitializer(flyway);
    }

    @Bean
    public FlywayMigrationInitializer secondaryFlywayInitializer(
            @Qualifier("secondaryFlyway") Flyway flyway) {
        return new FlywayMigrationInitializer(flyway);
    }
}
```

Если пользовательский бин читает обе БД при создании, укажите зависимость от обоих инициализаторов. Например, метод в той же конфигурации создаёт сервис сверки. Имена в `@DependsOn` совпадают с именами методов `@Bean` выше.

```java
@Bean
@DependsOn({"primaryFlywayInitializer", "secondaryFlywayInitializer"})
ReconciliationService reconciliationService(
        @Qualifier("primaryDataSource") DataSource primary,
        @Qualifier("secondaryDataSource") DataSource secondary) {
    return new ReconciliationService(primary, secondary);
}
```

Если второй инициализатор завершится ошибкой, Spring не создаст сервис. Первая БД при этом уже может быть обновлена. В варианте с Liquibase используйте имена `primaryLiquibase` и `secondaryLiquibase`.

Структура директорий:

```
src/main/resources/
  db/migration/
    primary/
      V1__create_users.sql
      V2__create_orders.sql
    secondary/
      V1__create_analytics.sql
      V2__create_reports.sql
```

### Liquibase с несколькими DataSource

```java
@Bean
public SpringLiquibase primaryLiquibase(
        @Qualifier("primaryDataSource") DataSource ds) {
    SpringLiquibase liquibase = new SpringLiquibase();
    liquibase.setDataSource(ds);
    liquibase.setChangeLog("classpath:db/changelog/primary/master.xml");
    return liquibase;
}

@Bean
public SpringLiquibase secondaryLiquibase(
        @Qualifier("secondaryDataSource") DataSource ds) {
    SpringLiquibase liquibase = new SpringLiquibase();
    liquibase.setDataSource(ds);
    liquibase.setChangeLog("classpath:db/changelog/secondary/master.xml");
    return liquibase;
}
```

## Q25. (!) Что такое expand-contract pattern для zero-downtime миграций?

```text
PostgreSQL 16, rolling deploy. В users старое поле name, новое приложение хочет full_name. Во время обновления старый код продолжает читать и писать name.
Прямого простоя нет в бюджете, старые клиенты могут писать и во время переноса.
```

**Expand-contract** (расширение-сжатие), паттерн изменения схемы без остановки приложения. При rolling-деплое старая и новая версии кода некоторое время работают одновременно. Схема должна поддерживать обе. Поэтому любое разрушающее изменение разбивается на несколько обратно-совместимых шагов: сначала только добавляем (expand), потом переносим данные, и лишь когда старый код полностью выведен, удаляем лишнее (contract).

### Пример: переименование колонки `name` → `full_name`

Один `RENAME COLUMN` сразу меняет контракт для живых реплик. При поэтапном переходе учитывайте и чтение, и запись.

```mermaid
flowchart LR
    O["Старая версия: читает и пишет name"] --- T["Общая таблица users"]
    N["Целевая версия: читает и пишет full_name"] --- T
```

1. Добавьте nullable-колонку `full_name`. Выпустите переходную версию, которая читает `name` и пишет оба поля одним обновлением строки.
2. Дождитесь остановки всех писателей, которые обновляют только `name`. До этого момента даже заполненное `full_name` могло устареть. Сверьте и перенесите отличающиеся значения, при большом объёме отдельными транзакциями.
3. Переключите чтение на `full_name`, пока все писатели обновляют оба поля. Затем подготовьте отказ от записи в `name`, учитывая ограничения старой колонки.
4. Удалите `name` после ухода всех читателей и писателей, которые её используют. До удаления проверьте сценарий возврата приложения.

```sql
-- Expand
ALTER TABLE users ADD COLUMN full_name VARCHAR(255);

-- После ухода старых писателей, здесь пример для небольшой таблицы
UPDATE users SET full_name = name WHERE full_name IS DISTINCT FROM name;
```

### Принципы zero-downtime миграций

1. **Никогда** не удаляйте и не переименовывайте колонки в одном релизе с изменением кода
2. Проверьте, какое значение получит новая колонка при записи старым клиентом
3. **Разделяйте** миграцию схемы и деплой кода во времени
4. **Тестируйте** обратную совместимость: старый код должен работать с новой схемой

Подробнее о стратегиях деплоя — в [вопросах по стратегиям деплоя](../cicd/deployment-strategies-interview.md).

## Q26. Какие правила backward-compatible миграций надо соблюдать?

```text
PostgreSQL 16. Старая версия использует INSERT с явным списком колонок и допускает NULL в orders.note.
Нужно различить совместимость с этим клиентом, переписывание таблицы и ожидание DDL-блокировки.
```

Обратно-совместимая (backward-compatible) миграция, та, после которой **старая версия приложения продолжает работать**. Это обязательное условие zero-downtime деплоя: пока новая версия раскатывается по репликам, схема не должна ломать ещё живущий старый код. Проверьте старые запросы и инварианты. Даже совместимое изменение может ждать блокировку или увеличить задержку.

### Операции, совместимость которых зависит от условий

| Операция | Почему безопасна |
|----------|-----------------|
| `ADD COLUMN ... NULL` | Явный список колонок и стабильная проекция сохраняют контракт. Потребителей `SELECT *` проверяют отдельно |
| `ADD COLUMN ... DEFAULT` | Проверьте смысл default для старых записей и вставок. В PostgreSQL 11+ non-volatile default избегает переписывания таблицы, но DDL всё равно берёт блокировку |
| `CREATE TABLE` | Новая таблица не влияет на старый код |
| `CREATE INDEX CONCURRENTLY` | Не блокирует обычный DML на время построения, но ждёт транзакции и конфликтует с некоторыми DDL. Уникальный индекс меняет допустимость записей |
| `ADD CONSTRAINT ... NOT VALID` | В PostgreSQL для CHECK и FK пропускает исходное сканирование, но правило действует для новых и затронутых изменениями строк |

### Опасные операции (требуют expand-contract)

| Операция | Проблема |
|----------|----------|
| `DROP COLUMN` | Старый код упадёт при SELECT * или маппинге |
| `RENAME COLUMN` | Старый код ссылается на старое имя |
| `ALTER COLUMN ... NOT NULL` | Старый код может вставлять NULL |
| `ALTER COLUMN TYPE` | Несовместимость типов |
| `DROP TABLE` | Полная потеря данных |

### Чек-лист перед production-миграцией

1. Миграция идемпотентна? (можно запустить повторно без ошибки)
2. Обратно совместима с текущей версией кода?
3. Не содержит блокирующих DDL-операций на больших таблицах?
4. Есть план отката?
5. Протестирована на копии production-данных?

## Q27. Как тестировать миграции?

```text
В production PostgreSQL 16, в текущих тестах H2. Есть пустая схема и снимок с данными версии V12.
Для V13 нужно проверить чистую установку, обновление с V12 и работу старого кода на новой схеме.
```

Тестировать миграции стоит на нескольких уровнях — от прогона на реальной СУБД до проверки обратной совместимости.

### 1. Testcontainers с целевой СУБД

Поднимаем реальную целевую СУБД в Docker и прогоняем на ней все миграции. Это ловит то, что не поймает H2: специфичный синтаксис, типы и поведение конкретной базы. Успешный прогон проверяет выбранную версию сервера и фикстуру. Влияние на блокировки и объём работы проверяйте отдельно.

```java
@Testcontainers
@SpringBootTest
class MigrationIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16")
        .withDatabaseName("testdb");

    @DynamicPropertySource
    static void configure(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Test
    void contextStartsWithMigrationsEnabled() {
        // Старт контекста завершится ошибкой при сбое инициализации БД.
    }

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void migrationCreatesExpectedSchema() {
        Integer count = jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM information_schema.tables WHERE table_name = 'users'",
            Integer.class
        );
        assertThat(count).isEqualTo(1);
    }
}
```

### 2. Flyway validate в CI

```bash
# CI pipeline — проверяет, что миграции консистентны
./gradlew flywayValidate
```

### 3. Liquibase validate + dry-run

```bash
# Проверить changelog без выполнения
liquibase validate

# Сгенерировать SQL для ревью
liquibase update-sql --changelog-file=changelog.xml
```

### 4. Тест на обратную совместимость

```java
@Test
void oldCodeWorksWithNewSchema() {
    // Применяем миграцию V(N+1)
    flyway.migrate();
    // Проверяем, что код текущей версии всё ещё работает
    User user = userRepository.findByEmail("test@example.com");
    assertThat(user).isNotNull();
}
```

> **Лучшая практика**: в CI запускайте полный цикл, `clean` → `migrate` → тесты. Пустая одноразовая база проверяет чистую установку. Для обновления разверните предшествующую версию со служебной историей и представительными обезличенными данными, примените новый артефакт и прогоните запросы старого приложения.

## Q28. Как организовать миграции в multi-tenant приложении?

```text
Вариант A: одна PostgreSQL 16 БД, у каждого тенанта отдельная схема. Вариант B: отдельная БД на тенанта.
Один неудачный прогон не должен скрывать успехи остальных или разрешать этому тенанту работать с неподходящей версией.
```

В multi-tenant приложении одну и ту же миграцию нужно применить ко множеству изолированных схем или баз — по одной на арендатора. Это меняет задачу: вместо «накатить миграцию на одну БД» получается «накатить её на N баз надёжно, быстро и с обработкой частичных сбоев». Базовая идея во всех подходах одна — в цикле прогоняем `Flyway`/`Liquibase` по каждому tenant.

### Подход 1: Schema-per-tenant с Flyway

```java
@Component
public class TenantMigrationRunner {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private TenantRegistry tenantRegistry;

    // Вызывается отдельным шагом деплоя до маршрутизации трафика.
    public void migrateAllTenants() {
        for (String tenantSchema : tenantRegistry.getAllSchemas()) {
            Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .schemas(tenantSchema)
                .locations("classpath:db/migration/tenant")
                .load();
            flyway.migrate();
        }
    }
}
```

Цикл показывает выбор схемы и останавливается при первом исключении. Если A обновлена, а `migrate()` для B выбросил исключение, до C цикл не дойдёт. Для независимого запуска фиксируйте результат каждой цели, обрабатывайте ошибку внутри итерации и продолжайте со следующей схемой. Открывайте трафик только после проверки требуемой версии в журнале конкретного тенанта. Различайте ошибку B и отсутствие попытки для C.

### Подход 2: Database-per-tenant

```java
public void migrateTenant(String tenantId) {
    DataSource tenantDs = tenantDataSourceProvider.getDataSource(tenantId);
    Flyway.configure()
        .dataSource(tenantDs)
        .locations("classpath:db/migration")
        .load()
        .migrate();
}
```

### Подход 3: Liquibase contexts для общей схемы

```xml
<!-- Общие данные -->
<changeSet id="100" author="sergey">
    <createTable tableName="products">...</createTable>
</changeSet>

<!-- Данные конкретного тенанта -->
<changeSet id="101" author="sergey" context="@tenant-acme">
    <insert tableName="config">
        <column name="key" value="theme"/>
        <column name="value" value="acme-blue"/>
    </insert>
</changeSet>
```

Контекст выбирает changeset в общей схеме. Изоляцию данных обеспечивают ключ тенанта и правила доступа. Для отдельных схем проверяйте, что каждый прогон ведёт собственную историю и что SQL не зашивает другую схему. Ограничьте параллелизм по бюджету соединений и блокировок.

### Ключевые проблемы multi-tenant миграций

- **Скорость**: миграция 1000 схем может занимать часы — используйте параллельное выполнение
- **Частичный сбой**: один тенант может упасть — нужен механизм retry и мониторинг
- **Версии**: тенанты могут быть на разных версиях схемы — усложняет код приложения
- **Тестирование**: нужно проверять миграцию и на пустой, и на «живой» базе каждого тенанта

## Q29. Как Flyway и Liquibase работают в multi-module приложениях?

```text
Flyway 10.15 видит locations core и billing, в обоих по файлу V2 с разным SQL.
В альтернативном варианте Liquibase 4.33 root явно включает core перед billing, а changeset-ы имеют разные пути. Схема общая.
```

Когда модули (`core`, `billing`, `notifications`) ведут свои миграции к одной базе, главная проблема — не дать им столкнуться по порядку и версиям. `Flyway` и `Liquibase` решают это по-разному: `Flyway` собирает файлы из нескольких locations и сортирует их глобально по версии, поэтому нужна дисциплина версионирования; `Liquibase` подключает модульные changelog-и через `include`, и порядок становится явным.

### Flyway: несколько locations

```yaml
spring:
  flyway:
    locations:
      - classpath:db/migration/core
      - classpath:db/migration/billing
      - classpath:db/migration/notifications
```

`Flyway` сортирует все найденные файлы из всех locations по версии и применяет глобально. Важно **не допускать конфликтов версий** между модулями.

**Рекомендуемые подходы к версионированию:**

```
# Диапазоны версий по модулям:
core:          V1__   – V99__
billing:       V100__ – V199__
notifications: V200__ – V299__

# Или timestamp-based:
V20260413100000__core_create_users.sql
V20260413100001__billing_create_invoices.sql
```

### Liquibase: иерархия changelog-файлов

```xml
<!-- db/changelog/master.xml — точка входа -->
<databaseChangeLog>
    <include file="db/changelog/modules/core/master.xml"/>
    <include file="db/changelog/modules/billing/master.xml"/>
    <include file="db/changelog/modules/notifications/master.xml"/>
</databaseChangeLog>
```

```xml
<!-- db/changelog/modules/core/master.xml -->
<databaseChangeLog>
    <include file="db/changelog/modules/core/001-create-users.xml"/>
    <include file="db/changelog/modules/core/002-add-roles.xml"/>
</databaseChangeLog>
```

Диапазоны версий не разрешают применить поздно добавленный номер автоматически. Если billing уже установил V100, добавленный V50 требует отдельного решения о порядке или новой версии.

**Ключевой момент**: в Liquibase порядок определяется порядком `include`, а не сортировкой имён файлов, что даёт более явный контроль. Уникальность changeset гарантируется тройкой `id + author + filename`.

## Q30. (!) Как обрабатывать failed migrations и восстанавливаться после сбоя?

```text
Flyway 10.15, без group. PostgreSQL 16: V7 выполняется в штатной транзакции, первый ALTER успешен, второй выдаёт ошибку.
MySQL 8.4/InnoDB: те же два ALTER, первый завершился, второй выдаёт ошибку. В обоих случаях V6 ранее успешна.
```

Сначала выясните, какие команды фактически зафиксированы и что записано в журнале. Сбой Flyway в транзакционной миграции PostgreSQL 16 откатывает V7 целиком, включая первый ALTER. Успешная V6 остаётся, поскольку Flyway в этом примере использует отдельные транзакции. Строка failed для V7 после отката отсутствует. Если V7 ещё нигде не была успешно применена, исправьте её и повторите прогон.

В MySQL 8.4/InnoDB атомарность поддерживаемого DDL относится к отдельному оператору. Первый успешный ALTER остался зафиксированным, хотя второй завершился ошибкой. Сверьте схему с планом: приведите её к состоянию до V7 либо подготовьте проверенный способ безопасно довести частично обновлённую схему до цели. После разбора исправьте причину, снимите failed-запись через `repair` с теми же locations и повторите `migrate`. При потере ответа сервера проверьте оба состояния, даже если в журнале нет строки.

Та же оговорка действует для PostgreSQL, если скрипт заведомо выполнен вне транзакции, например строит индекс через `CREATE INDEX CONCURRENTLY`. После ошибки проверьте, не остался ли индекс с `indisvalid=false`.

В Liquibase `runInTransaction=true` действует там, где СУБД поддерживает транзакцию для всех команд changeset. После сбоя нетранзакционного changeset сопоставьте выполненные команды с `DATABASECHANGELOG` и исправьте частичное состояние перед повтором. Команда `clear-checksums` сбрасывает контрольные суммы. Для зависшей блокировки используйте `release-locks` только после подтверждения, что активных прогонов нет.

[Flyway, границы транзакции](https://documentation.red-gate.com/fd/schema-model-273973399.html) · [MySQL 8.4, atomic DDL](https://dev.mysql.com/doc/refman/8.4/en/atomic-ddl.html) · [Flyway, repair](https://documentation.red-gate.com/flyway/reference/commands/repair)

## Q31. Что такое Flyway Teams (Enterprise) и его ключевые возможности?

```text
Сравниваются Community и Teams Flyway для JDBC. Нужно показать SQL ожидающих миграций на ревью, выбрать конкретные версии и отменить последнюю применённую версию, для которой приготовлен U-скрипт.
Права и зависимости версий учитываются отдельно.
```

**Flyway Teams** и **Flyway Enterprise** являются отдельными коммерческими редакциями Redgate. Возможности Teams из примера: `undo` с подготовленным `U`-скриптом, генерация SQL для ревью и выбор версий через `cherryPick`.

### Что даёт Teams сверх Community:

| Возможность | Community | Teams |
|-------------|-----------|-------|
| SQL миграции | Да | Да |
| Java миграции | Да | Да |
| Undo migrations (U__) | Нет | **Да** |
| Dry runs | Нет | **Да** |
| Schema model | Нет | **Да** |
| Batching | Нет | **Да** |
| Cherry-pick миграций | Нет | **Да** |

### Dry runs (пробный запуск)

Генерирует SQL планируемых SQL-миграций без применения этого SQL. Для Java-миграций нельзя обещать эквивалентный SQL-превью. Перед запуском проверьте целевое подключение:

```java
Flyway flyway = Flyway.configure()
    .dataSource(url, user, password)
    .dryRunOutput("/tmp/migration-preview.sql")
    .load();
flyway.migrate();
// Файл содержит все SQL-команды, но ничего не выполнено в БД
```

### Cherry-pick: применить конкретные миграции

```java
Flyway.configure()
    .dataSource(url, user, password)
    .cherryPick("2.0", "2.1", "2.3")
    .load()
    .migrate();
```

### Undo migrations

```sql
-- U2__add_user_roles.sql (пара к V2__)
DROP INDEX idx_users_role;
ALTER TABLE users DROP COLUMN role;
```

```bash
flyway undo  # откатывает последнюю применённую версионную миграцию
```

Указанный порядок cherry-pick может отличаться от сортировки версий. Перед запуском проверяйте зависимости, включая пропущенную 2.2. Схема model в Flyway Desktop и возможности драйверов зависят от СУБД, редакции и версии.

## Q32. Как в Liquibase работает `tagDatabase` и rollback по тегу?

```text
Liquibase Community 4.33.0. На каждом стенде тег v2 встречается один раз. Сначала применён changeset 010.
На A вызвали CLI tag --tag=v2 без добавления новой строки. На B применили отдельный changeset tagDatabase с tag="v2" и keepTagOnRollback=false.
Затем на обоих стендах применили обратимый 011. Какие строки останутся в DATABASECHANGELOG после успешного rollback --tag=v2?
```

Тег задаёт границу в истории изменений. Чтобы предсказать результат отката, найдите строку с этим тегом и определите, как она появилась. Сам тег не хранит копию данных.

### Создание тега

**Через changeset** (рекомендуется — тег становится частью истории):

```xml
<!-- Добавляется в конец changelog перед релизом -->
<changeSet id="tag-v2" author="sergey" runAlways="false">
    <tagDatabase tag="v2" keepTagOnRollback="false"/>
</changeSet>
```

**Через CLI** (внешняя пометка):

```bash
liquibase tag --tag=v2
# Помечает последний выполненный changeset в DATABASECHANGELOG.TAG
```

### Rollback по тегу

На обоих стендах Liquibase отменит 011 и удалит его запись. На A метка стоит на строке 010. Эта строка останется вместе с `v2`. На B при `keepTagOnRollback=false` исчезнет отдельная строка `tag-v2`, останется 010 без тега.

Если изначально задать на B `keepTagOnRollback=true`, после того же отката останутся и 010, и `tag-v2` с меткой. Проверяйте это на отдельном стенде с исходной настройкой. Для сравнения выполните запрос до и после отката.

```sql
SELECT ID, TAG FROM DATABASECHANGELOG
WHERE ID IN ('010', 'tag-v2', '011')
ORDER BY ORDEREXECUTED;
```

```bash
liquibase rollback-sql --tag=v2 --changelog-file=changelog.xml
liquibase rollback --tag=v2 --changelog-file=changelog.xml
```

[Liquibase 4.33, rollback и происхождение тега](https://docs.liquibase.com/oss/reference-guide-4-33/init-update-and-rollback-commands/rollback)

### Типичный релизный workflow

```bash
# 1. Перед деплоем — тег текущего состояния
liquibase tag --tag=before-v3.0.0

# 2. Применить миграции
liquibase update --changelog-file=changelog.xml

# 3. Если что-то пошло не так — откат к тегу
liquibase rollback --tag=before-v3.0.0 --changelog-file=changelog.xml
```

## Q33. (!) Лучшие практики именования и структуры миграций

```text
Flyway 10.15. В двух ветках независимо появились разные V5. В другой ситуации V6 уже применена, а новая ветка приносит ранее не применённую V5.
Команда хочет избежать конфликтов, сохранив возможность ревью и установки с нуля.
```

Цель хорошей структуры миграций — чтобы их было легко ревьюить, безопасно откатывать и невозможно случайно сломать при параллельной работе. Отсюда две главные идеи: уникальные неконфликтующие версии (timestamp лучше порядковых номеров) и маленькие миграции с одной целью.

### Именование файлов Flyway

```
# Timestamp-based (рекомендуется для команд)
V20260413_100000__create_users_table.sql
V20260413_100100__add_email_index.sql

# Sequential (риск конфликтов при parallel-разработке)
V001__create_users.sql
V002__add_orders.sql

# CI проверяет уникальность каждой версии во всех locations.
```

```yaml
spring:
  flyway:
    out-of-order: true  # допустить применение V1.3 после V1.5 (если кто-то опоздал)
```

Параметр `out-of-order=true` разрешает позднее применение более ранней версии. Дубликаты версий он не разрешает. Проверьте эквивалентность чистой установки и обновления с опоздавшей версией.

### Структура директорий

```
src/main/resources/
  db/
    migration/                    # Flyway versioned
      V1__create_schema.sql
      V2__add_indexes.sql
    repeatable/                   # Flyway repeatable (R__)
      R__create_views.sql
    changelog/                    # Liquibase
      db.changelog-master.xml
      changes/
        001-create-users.xml
        002-add-orders.xml
      seed/
        test-data.xml             # changeset с context="@dev"
```

Если repeatable лежат отдельно, добавьте `classpath:db/repeatable` в locations вместе с `classpath:db/migration`.

### Принципы хороших миграций

1. **Одна цель** — каждая миграция делает одно логическое изменение
2. **Маленький размер** — меньше риск при откате, легче ревью
3. **Описательное имя** — `V5__add_index_on_users_email.sql`, не `V5__fix.sql`
4. **Тестовые данные** вынесите в отдельный набор миграций. Для Liquibase задайте `context="@dev"` и передавайте `--context-filter=dev` только на dev. Обычный `context="dev"` допускает запуск без фильтра. Для Flyway исключите тестовый каталог из production locations.
5. **Комментарии** — объясняйте «почему», не «что» (SQL и так покажет «что»)
6. **Ревью миграций** — обязательный code review, особенно для production

## Q34. Как обеспечить идемпотентность и атомарность миграций?

```text
PostgreSQL 16. Ожидается public.users.phone типа varchar(20) с допустимым NULL. После прошлой попытки известно только имя существующей колонки.
Отдельная задача для непустой orders без status. Добавление status и установка NOT NULL должны либо зафиксироваться вместе, либо обе отмениться.
```

**Идемпотентность** — повторный запуск миграции не ломается и не меняет результат. Это страховка на случай, когда миграция могла частично примениться (сбой на non-transactional СУБД) или прогоняется повторно в CI. Достигается через `IF EXISTS`/`IF NOT EXISTS` в SQL или preconditions в `Liquibase`.

```sql
-- ✅ Идемпотентные DDL (PostgreSQL)
CREATE TABLE IF NOT EXISTS users (id BIGSERIAL PRIMARY KEY, email TEXT);
ALTER TABLE users ADD COLUMN IF NOT EXISTS phone VARCHAR(20);
CREATE INDEX IF NOT EXISTS idx_users_email ON users(email);
DROP TABLE IF EXISTS temp_migration;

-- ❌ Не идемпотентно
CREATE TABLE users (...);         -- упадёт при повторном запуске
ALTER TABLE users ADD COLUMN ...;  -- упадёт если колонка уже есть
```

```xml
<!-- Это условие проверяет только наличие колонки. -->
<changeSet id="add-phone" author="sergey">
    <preConditions onFail="MARK_RAN">
        <not><columnExists tableName="users" columnName="phone"/></not>
    </preConditions>
    <addColumn tableName="users">
        <column name="phone" type="VARCHAR(20)"/>
    </addColumn>
</changeSet>
```

Если `phone` имеет тип `integer`, то `IF NOT EXISTS` сохранит его, а `MARK_RAN` отметит changeset выполненным без исправления схемы. Проверьте каталог от имени владельца таблицы.

```sql
SELECT data_type, character_maximum_length, is_nullable
FROM information_schema.columns
WHERE table_schema = 'public' AND table_name = 'users' AND column_name = 'phone';
```

Ожидается одна строка `character varying, 20, YES`. При `integer` остановите прогон и согласуйте преобразование данных. Когда колонка действительно отсутствует, её можно создать. Если два процесса могут менять схему, сериализуйте проверку и DDL.

**Атомарность** проверяют на сбое. В отдельной сессии PostgreSQL выполните команды по очереди на тестовой таблице `orders` хотя бы с одной строкой. После ошибки отправьте `ROLLBACK`.

```sql
BEGIN;
ALTER TABLE orders ADD COLUMN status varchar(50);
ALTER TABLE orders ALTER COLUMN status SET NOT NULL;
ROLLBACK;
```

У существующих строк значение `NULL`, поэтому второй `ALTER` завершится ошибкой. После отката не будет и новой колонки. При отдельном коммите первого шага она бы осталась. Для успешного варианта на небольшой таблице заполните значения между двумя DDL в той же транзакции.

```sql
-- Группируйте логически связанные DDL в одну транзакцию (PostgreSQL поддерживает)
ALTER TABLE orders ADD COLUMN status VARCHAR(50);
UPDATE orders SET status = 'PENDING' WHERE status IS NULL;
ALTER TABLE orders ALTER COLUMN status SET NOT NULL;
-- Границу транзакции задаёт Flyway или Liquibase.

-- Для больших таблиц с LOCK: разбейте на несколько миграций
-- V5__add_status_nullable.sql    ← ADD COLUMN, отдельная короткая DDL-транзакция
-- V6__populate_status.sql        ← UPDATE отдельными коммитами, возможны блокировки затронутых строк
-- V7__set_status_not_null.sql    ← NOT NULL constraint
```

> **Правило**: в одной миграции — только те операции, которые должны быть атомарными. Если DDL и DML логически независимы — разделяйте их на отдельные версии.

## Q35. Как мигрировать данные (data migration) безопасно?

```text
PostgreSQL 16. Нужно заполнить full_name у миллионов users. id уникален, first_name и last_name заданы. Текущие писатели сохраняют полное имя при вставке и изменении исходных полей.
После аварии воркер перезапускается. Нужно ограничить время удержания блокировок на строках.
```

**Data migration** — изменение самих данных (заполнение новых колонок, трансформация, очистка), а не структуры. Опасность в объёме: один большой `UPDATE` на миллионы строк держит долгую транзакцию и блокировки, подвешивая прод. Поэтому главные приёмы — отделять изменение данных от изменения схемы и обновлять данные батчами с паузами.

### Стратегия: schema отдельно от данных

```sql
-- V10__add_full_name_column.sql
ALTER TABLE users ADD COLUMN full_name VARCHAR(255);
```

При большом объёме запустите отдельный воркер. Каждый вызов следующего SQL выполняется в новой транзакции. Воркер коммитит пакет, записывает прогресс и только потом делает паузу. Повторяет до пустого результата. Условие `IS NULL` позволяет продолжить после перезапуска при заданных входных данных. При нескольких воркерах с `SKIP LOCKED` пустой пакет может означать, что оставшиеся строки сейчас заблокированы. Нужна отдельная проверка завершения.

```sql
WITH batch AS (
    SELECT id FROM users
    WHERE full_name IS NULL
    ORDER BY id LIMIT 1000
    FOR UPDATE
)
UPDATE users AS t
SET full_name = t.first_name || ' ' || t.last_name
FROM batch
WHERE t.id = batch.id AND t.full_name IS NULL
RETURNING t.id;
```

### Обеспечение безопасности data-миграций

1. **Батчирование**: не держите блокировки изменённых строк и версии строк до конца обновления всей таблицы. Цикл `DO` внутри одной транзакции Flyway с паузами блокировки между пакетами не отпускает
2. **Идемпотентность**: добавьте `WHERE new_col IS NULL` или аналогичное условие
3. **Тестирование на копии**: прогоните на представительной обезличенной копии и измерьте время
4. **Мониторинг**: для долгих миграций — логируйте прогресс
5. **Разделение деплоя**: сначала schema migration + деплой кода, затем data migration

```java
// Java-миграция для небольшого объёма. Один UPDATE, одна транзакция.
public class V12__MigrateUserData extends BaseJavaMigration {
    @Override
    public void migrate(Context context) throws Exception {
        try (var stmt = context.getConnection().prepareStatement(
                "UPDATE users SET full_name = first_name || ' ' || last_name " +
                "WHERE full_name IS NULL")) {
            stmt.executeLargeUpdate();
        }
    }
}
```

> **Антипаттерн**: data migration, зависящая от бизнес-логики приложения (вызов service-методов из миграции). Миграции должны быть самодостаточными SQL/JDBC-операциями, не зависящими от состояния Spring Context.

---

## Q36. Как запускать Flyway в Kubernetes — init containers и Job?

```text
Kubernetes Deployment с тремя репликами подключается к одной PostgreSQL 16 БД. У приложения стартовая зависимость от новой схемы.
Команда сравнивает init-контейнер каждого Pod и Job с повторными попытками.
```

В Kubernetes ключевое требование, прогнать миграции **до** старта основного приложения, иначе под поднимется на ещё не обновлённой схеме. Два подхода: init container (просто, но запускается в каждом поде при `replicas > 1`) и отдельный Job. При релизе оркестратор должен дождаться его успеха до выкладки приложения.

### Init Container

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: app
spec:
  replicas: 3
  selector:
    matchLabels: {app: demo}
  template:
    metadata:
      labels: {app: demo}
    spec:
      initContainers:
        - name: flyway-migrate
          image: flyway/flyway:10-alpine
          args:
            - -url=jdbc:postgresql://postgres:5432/mydb
            - -schemas=public
            - migrate
          envFrom:
            - secretRef:
                name: flyway-db-credentials
          volumeMounts:
            - name: migrations
              mountPath: /flyway/sql
      containers:
        - name: app
          image: myapp:1.0.0
      volumes:
        - name: migrations
          configMap:
            name: flyway-migrations
```

Секрет `flyway-db-credentials` предоставляет `FLYWAY_USER` и `FLYWAY_PASSWORD`. В этом варианте init-контейнер получает SQL из ConfigMap `flyway-migrations`. Перед созданием Pod подготовьте оба ресурса и проверьте версию SQL.

**Плюсы init container:** простота, миграции всегда запускаются перед приложением.
**Минусы:** init-контейнер запускается для каждого Pod, включая пересозданные. Flyway JDBC для PostgreSQL сериализует конкурирующее применение к общему журналу через блокировку. Ожидание этой блокировки задерживает готовность Pod.

### Kubernetes Job (рекомендуется для production)

```yaml
apiVersion: batch/v1
kind: Job
metadata:
  name: flyway-migrate-v1-2-0
spec:
  backoffLimit: 3
  template:
    spec:
      restartPolicy: OnFailure
      containers:
        - name: flyway
          image: registry.example.org/demo/migrations:1.2.0
          args: ["-url=jdbc:postgresql://postgres:5432/mydb", "-schemas=public", "migrate"]
          envFrom:
            - secretRef:
                name: flyway-db-credentials
```

В учебном примере CI заранее собирает образ с Flyway 10.15.0, драйвером PostgreSQL и SQL релиза 1.2.0 в `/flyway/sql`. Тег в реестре неизменяемый. В образе сохранена точка входа Flyway. Инфраструктурная команда до установки chart готовит БД, сетевой доступ, имя `postgres` и Secret в namespace Job.

Job допускает повторные запуски процесса, включая повтор после сбоя Pod. Сохраняйте одинаковые настройки истории и безопасный повтор. Порядок выкладки задаёт оркестратор, например Argo CD Sync Waves или Helm hooks `pre-upgrade`. Сам объект Job не устанавливает зависимость для Deployment. [Kubernetes Jobs](https://kubernetes.io/docs/concepts/workloads/controllers/job/)

Для Helm добавьте аннотации к `metadata` этой Job. При `pre-install` Helm ждёт окончания Job до создания обычных ресурсов chart. Если Secret объявлен только среди этих ресурсов, контейнер не стартует. При `pre-upgrade` ConfigMap от предыдущего релиза ещё может содержать старые скрипты. Образ с SQL текущего релиза устраняет эту зависимость. [Helm, Chart Hooks](https://helm.sh/docs/topics/charts_hooks/)

**Helm hook для миграций:**
```yaml
metadata:
  annotations:
    "helm.sh/hook": pre-upgrade,pre-install
    "helm.sh/hook-weight": "-5"
    "helm.sh/hook-delete-policy": before-hook-creation
```

---

## Q37. Что такое Liquibase Hub и Liquibase Pro — чем они расширяют OSS-версию?

```text
Команда мигрирует со старого Liquibase Hub и выбирает между Community и Secure (ранее Pro). Нужны отчёт о расхождении схем, проверки политик и сценарий реагирования на сбой update.
Обычный откат до тега требуется сохранить.
```

Liquibase Hub был отдельным сервисом наблюдаемости. Его закрытие объявлено в 2022 году. Liquibase Secure, ранее Pro, представляет собой коммерческую редакцию. С версии 5.0 у Secure и Community отдельные дистрибутивы.

- **Community 4.33** выполняет явный `rollback` по тегу, числу или дате, генерирует SQL для предварительного просмотра и умеет инвертировать поддерживаемые декларативные change types. Произвольный SQL требует обратных команд.
- **Secure** добавляет автоматизацию через Flow, Policy Checks, отчёты и расширенные возможности сравнения для поддерживаемых объектов. Возможности для процедур, триггеров и конкретной СУБД сверяйте с матрицей версии.
- **Secure 6.0** поддерживает `update --rollback-on-error=true`. При ошибке он пытается отменить успешно применённые changeset-ы текущей операции. Для этого нужны доступные обратные операции. Это не гарантия восстановления частично выполненного нетранзакционного changeset.

Пример Flow для Secure. В конфигурации уже заданы changelog и подключение к тестовой базе:

```yaml
stages:
  Default:
    actions:
      - type: liquibase
        command: status
      - type: liquibase
        command: update
```

Для проверки дрифта сравните фактическую схему с эталоном через `diff` или средства отчётности Secure. `status --verbose` показывает ожидающие changeset-ы.

[Закрытие Hub](https://www.liquibase.com/blog/liquibase-hub-sunset) · [Дистрибутивы](https://support.liquibase.com/hc/en-us/articles/43664454014107-How-to-Download-Liquibase-Secure-and-Liquibase-Community) · [Secure 6.0, rollback-on-error](https://docs.liquibase.com/secure/reference-guide-6-0/parameters/rollback-on-error)

## Q38. Как работают Flyway Callbacks — beforeMigrate, afterMigrate и другие хуки?

```text
Flyway 10.15.0, JDBC, PostgreSQL 16, group=false. Все файлы транзакционные. Валидация проходит, callbacks не выбрасывают исключений.
A успешно выполняет V1 и V2, B успешно завершается без новых файлов, C получает ошибку SQL в единственном новом файле V3.
Какие события считать для успешного завершения миграционной фазы, выполнения SQL файла без ошибки и ошибки фазы?
```

**Flyway Callbacks** выполняют SQL или Java-код на определённых этапах прогона миграций. Удобно понимать их как набор именованных точек: SQL-callback — это просто файл, чьё имя совпадает с событием (`beforeMigrate.sql`, `afterMigrate.sql`), а Java-callback реализует `supports()` для выбора нужного события. Применяют их для сквозных задач: аудита, управления соединением и сессией, подготовки seed-данных.

### Именование callback-файлов

```
beforeMigrate.sql          начало миграционной фазы
afterMigrate.sql           успешное завершение фазы, включая пустой прогон
afterMigrateError.sql      ошибка в ходе миграционной фазы
beforeEachMigrate.sql      перед выполнением файла
afterEachMigrate.sql       SQL файла выполнен без ошибки
afterEachMigrateError.sql  ошибка выполнения файла
beforeValidate.sql         перед validate
afterValidate.sql          после validate
beforeClean.sql            перед clean
afterRepair.sql           после repair

```

### Пример SQL-callback

SQL callback при достижении `afterMigrate` пишет строку в заранее созданную таблицу аудита. Он подходит и для успешного пустого прогона. Первая установка схемы должна учитывать зависимость от этой таблицы.

```sql
-- afterMigrate.sql
INSERT INTO migration_audit(run_at, status) VALUES (CURRENT_TIMESTAMP, 'AFTER_MIGRATE');
```

### Java Callback

```java
public class AuditCallback implements Callback {
    @Override
    public boolean supports(Event event, Context context) {
        return event == Event.AFTER_MIGRATE;
    }

    @Override
    public boolean canHandleInTransaction(Event event, Context context) {
        return true;
    }

    @Override
    public void handle(Event event, Context context) {
        System.getLogger(getClass().getName()).log(
            System.Logger.Level.INFO, "Получено событие afterMigrate");
    }

    @Override
    public String getCallbackName() {
        return "audit-callback";
    }
}

// Регистрация в конфигурации Spring Boot:
@Bean
public FlywayConfigurationCustomizer flywayCustomizer() {
    return config -> config.callbacks(new AuditCallback());
}
```

В A Flyway генерирует два события `afterEachMigrate`, одно `afterMigrateApplied` и одно `afterMigrate`. В B из этих трёх событий Flyway генерирует только `afterMigrate`. В C ошибка SQL вызовет `afterEachMigrateError` для V3 и `afterMigrateError` для фазы. Показанный `AuditCallback` поддерживает только `AFTER_MIGRATE`, поэтому пишет по одной строке в A и B, а в C записей от него нет. Если считать только ошибки файлов, можно пропустить сбой вне исполнения SQL.

**Что именно измерено.** В Flyway 10.15.0 событие `afterEachMigrate` следует за выполнением SQL, но предшествует записи успеха в историю и коммиту. Например, если изменить условия и после `INSERT` в обработчике увеличить внешний счётчик и выбросить исключение, значение счётчика вырастет. В PostgreSQL транзакция откатится даже при `group=false`. В таблице не будет вставленной строки. Назовите такую метрику `migration_sql_completed_total`.

Для результата API оберните вызов `migrate()` во внешний обработчик. После нормального возврата учитывайте успешный вызов и `MigrateResult.migrationsExecuted`. При исключении регистрируйте ошибку вызова, включая ошибку валидации до начала миграционной фазы. Если V1 успела зафиксироваться отдельно до сбоя V2, сверяйте историю до и после прогона. Сами callbacks отдельных версий в журнале не создают.

[Flyway 10.15.0, порядок событий и записи истории](https://github.com/flyway/flyway/blob/flyway-10.15.0/flyway-core/src/main/java/org/flywaydb/core/internal/command/DbMigrate.java) · [Redgate, события callback](https://documentation.red-gate.com/flyway/reference/callback-events)

---

## Q39. Expand-contract pattern для zero-downtime миграций — как реализовать?

```text
PostgreSQL 16, rolling deploy. users.user_name пока NOT NULL без default. v1 читает и пишет только user_name, целевая версия использует только username.
Записи обновляются во время backfill, а удаление user_name запрещено, пока им пользуется хотя бы один процесс.
```

Для переименования `user_name` в `username` нужно поэтапно вывести зависимости от старой колонки. Пока старые реплики продолжают менять только `user_name`, оно остаётся источником истины.

1. **Expand.** Добавьте `username` как nullable. Переходный код читает `user_name` и пишет оба поля в одной транзакции.
2. **Migrate.** Дождитесь завершения всех старых писателей. Восстановите согласованность для всех строк, включая уже заполненные: старая запись могла изменить только `user_name`. После проверки переключите чтения на `username`, сохранив двойную запись.
3. **Contract.** Перед первым релизом, который пишет только `username`, ослабьте старый `NOT NULL` без default и проверьте остальные ограничения. Все читающие процессы должны уже использовать `username`. Дождитесь ухода двойных писателей, затем удалите старую колонку.

```sql
-- Expand, отдельная миграция
ALTER TABLE users ADD COLUMN username VARCHAR(100);

-- После ухода старых писателей, пример для небольшой таблицы
UPDATE users SET username = user_name WHERE username IS DISTINCT FROM user_name;

-- После сверки и проверки всех текущих путей записи
ALTER TABLE users ALTER COLUMN username SET NOT NULL;
ALTER TABLE users ALTER COLUMN user_name DROP NOT NULL;

-- После перехода всех читателей и писателей на username
ALTER TABLE users DROP COLUMN user_name;
```

Это операции разных релизных этапов. На большой таблице backfill выполняется отдельными коммитами, а проверка `NOT NULL` требует плана блокировок. После отказа от записи в `user_name` простой возврат к старому приложению может читать устаревшие данные. Тот же принцип применим при смене типа и при разбиении таблицы.

## Q40. Стратегии rollback в Flyway и Liquibase — undo-скрипты и команда rollback

```text
Две независимые БД PostgreSQL 16. Flyway Teams 10.15.0 применил V2, затем V3. Других миграций нет. U3 проверен, U2 отсутствует. Вызывают undo без target и cherryPick.
В Liquibase Community 4.33.0 после уникального тега release-1.1 применили сначала addColumn, затем formatted SQL с UPDATE без --rollback. Планируют rollback до тега.
Какие изменения можно отменить этими командами и что проверить заранее?
```

Главное различие здесь принципиальное: у `Liquibase` rollback встроен в OSS, а у `Flyway` бесплатной версии его нет вовсе — откат реализуется обходными путями.

### Flyway: undo-скрипты (только Teams/Enterprise)

В бесплатной версии Flyway **нет автоматического rollback**. В Flyway Teams доступна команда `undo`, которая без `target` пытается отменить последнюю применённую версионную миграцию. С `target` проходит назад по порядку применения и останавливается, если для очередной версии нет U-скрипта. Repeatable возвращают к предыдущему определению через новый `migrate`.

```
V3__add_index.sql       — применяет миграцию
U3__add_index.sql       — отменяет миграцию (undo-скрипт)
```

```sql
-- V3__add_index.sql
CREATE INDEX CONCURRENTLY idx_users_email ON users(email);

-- U3__add_index.sql
DROP INDEX IF EXISTS idx_users_email;
```

В примере V3 выполняется вне транзакции с настройкой блокировки из Q42. Для обычного `DROP INDEX` в U3 выделено окно, допускающее `ACCESS EXCLUSIVE` на таблице. Если останавливать записи нельзя, для обычного индекса без ограничений на непартиционированной таблице рассмотрите отдельный `DROP INDEX CONCURRENTLY` вне транзакции. [PostgreSQL 16, DROP INDEX](https://www.postgresql.org/docs/16/sql-dropindex.html)

**В OSS Flyway** стратегии rollback:
1. **Forward-only** — создать новую миграцию, которая отменяет изменения
2. **Snapshot backup** — снять дамп БД до деплоя, восстановить при необходимости
3. **Blue-green** требует отдельного плана переключения БД и согласования записей, принятых после переключения. При общей БД возврат к старому приложению требует совместимой схемы

### Liquibase: rollback (доступен в OSS)

```bash
# Откат последних N changeset'ов
liquibase rollback-count --count=3 --changelog-file=changelog.xml

# Откат до определённого тега
liquibase rollback --tag=release-1.1 --changelog-file=changelog.xml

# Откат до определённой даты
liquibase rollback-to-date --date=2024-01-15T12:00:00 --changelog-file=changelog.xml

# Генерация SQL без выполнения
liquibase rollback-count-sql --count=3 --changelog-file=changelog.xml
```

Для formatted SQL задайте `--rollback`. Для обратимых change types, например `addColumn`, Liquibase может создать обратную операцию автоматически. Ниже тот же откат задан явно:
```xml
<changeSet id="3" author="dev">
    <addColumn tableName="users">
        <column name="phone" type="varchar(20)"/>
    </addColumn>
    <rollback>
        <dropColumn tableName="users" columnName="phone"/>
    </rollback>
</changeSet>
```

**Порядок определяет границу отката.** Последней применена V3. Обычный `undo` выполнит U3 и оставит V2. Для следующей отмены нет U2. Если независимая V2 попала в историю после V3 с `outOfOrder=true`, первым кандидатом стала бы V2. Без U2 обычный `undo` не перейдёт к U3. Сверяйте `installed_rank`. [Redgate, Undo](https://documentation.red-gate.com/flyway/reference/commands/undo)

Liquibase пойдёт от последнего changeset к тегу. В заданном порядке он сразу встретит `UPDATE` без обратной команды. Колонка останется. Если поменять независимые шаги местами, Liquibase может успеть удалить колонку и зафиксировать этот откат до ошибки на `UPDATE`. После остановки проверьте схему и `DATABASECHANGELOG`.

Сначала запустите `liquibase rollback-sql --tag=release-1.1 --changelog-file=changelog.xml`. Просмотр позволяет обнаружить отсутствие обратной команды без применения отката. Даже успешно сформированный SQL не гарантирует доступность блокировок и восстановление прежних значений. Проверьте результат на копии данных.

---

## Q41. Как использовать Testcontainers для интеграционного тестирования миграций?

```text
Spring Boot 3.5, Flyway при старте контекста, чистая PostgreSQL 16. V1 создаёт таблицу public.users, V2 добавляет nullable-колонку phone типа varchar(20).
Других миграций и callbacks нет. Нужно подтвердить точный набор версий, свойства таблицы и колонки и отсутствие новых выполнений при повторном migrate с теми же файлами.
```

**Testcontainers** поднимает реальную СУБД в Docker прямо во время тестов. Это снимает главный риск тестирования миграций на встроенной H2: H2 прощает то, что отвергнет PostgreSQL (другой синтаксис, типы, поведение), и зелёные тесты на H2 ничего не гарантируют для прода. Контейнер проверяет конкретную версию СУБД, SQL и фикстуру. Боевые объёмы, настройки и одновременный трафик проверяют отдельно.

### Зависимости (Gradle)

```groovy
testImplementation 'org.testcontainers:postgresql:1.19.8'
testImplementation 'org.testcontainers:junit-jupiter:1.19.8'
testImplementation 'org.flywaydb:flyway-core'
testRuntimeOnly 'org.flywaydb:flyway-database-postgresql'
testRuntimeOnly 'org.postgresql:postgresql'
```

### Тест с Flyway и PostgreSQL

Пример предполагает чистую БД, две версионные миграции V1 и V2 и отсутствие повторяемых скриптов.

```java
@Testcontainers
@SpringBootTest
class FlywayMigrationTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private Flyway flyway;

    @Autowired
    private DataSource dataSource;

    @Test
    void allMigrationsApplySuccessfully() {
        MigrationInfo[] migrations = flyway.info().applied();
        assertThat(Arrays.stream(migrations).map(m -> m.getVersion().toString()))
                .containsExactly("1", "2");
        assertThat(Arrays.stream(migrations)
                .noneMatch(m -> m.getState().isFailed()))
                .isTrue();
    }

    @Test
    void schemaContainsExpectedTables() throws Exception {
        try (var conn = dataSource.getConnection()) {
            var meta = conn.getMetaData();
            try (var tables = meta.getTables(null, "public", "users", new String[]{"TABLE"})) {
                assertThat(tables.next()).isTrue();
                assertThat(tables.getString("TABLE_TYPE")).isEqualTo("TABLE");
                assertThat(tables.next()).isFalse();
            }
            try (var col = meta.getColumns(null, "public", "users", "phone")) {
                assertThat(col.next()).isTrue();
                assertThat(col.getInt("DATA_TYPE")).isEqualTo(java.sql.Types.VARCHAR);
                assertThat(col.getInt("COLUMN_SIZE")).isEqualTo(20);
                assertThat(col.getInt("NULLABLE")).isEqualTo(java.sql.DatabaseMetaData.columnNullable);
                assertThat(col.next()).isFalse();
            }
        }
    }
}
```

Для отрицательной проверки на новой пустой БД замените в тестовой V2 тип на `integer`. История по-прежнему покажет две успешные версии, а проверка `DATA_TYPE` обнаружит расхождение. Если V2 вообще не создаёт `phone`, первый `col.next()` вернёт `false`. [JDBC, DatabaseMetaData](https://docs.oracle.com/en/java/javase/21/docs/api/java.sql/java/sql/DatabaseMetaData.html)

### Тест "чистой миграции" с проверкой idempotency

```java
@Test
void unchangedMigrateAppliesNothingNew() {
    MigrationInfo[] first = flyway.info().applied();

    // Повторный запуск не должен добавлять новых миграций
    assertThat(flyway.migrate().migrationsExecuted).isZero();
    MigrationInfo[] second = flyway.info().applied();

    assertThat(second.length).isEqualTo(first.length);
}
```

**Testcontainers + Flyway** — стандарт для проверки:
- Что все скрипты валидны для целевой СУБД
- Что нет конфликтов между миграциями
- Что повторный запуск не применяет новые версии. Это проверка поведения Flyway с журналом, а повторное исполнение SQL проверяют отдельной фикстурой
- Что schema соответствует ожидаемой структуре (можно использовать `flyway.info()` и `jdbc.getMetaData()`)

---

## Q42. Как безопасно мигрировать большие таблицы — pg_repack, CONCURRENTLY, batching

```text
PostgreSQL 16, активно записываемая непартиционированная orders с PK id. Нужно заполнить status, добавить индекс и отдельно устранить bloat.
Допустимы краткие окна блокировки, длинный запрет записей не подходит. Новые записи получают status, а существующие писатели не возвращают его к NULL.
```

На большой таблице оценивайте отдельно время ожидания блокировки, длительность её удержания и объём работы. Размер в строках сам по себе не определяет эти величины.

### Добавление и заполнение колонки

PostgreSQL 16 при `ADD COLUMN` с non-volatile default хранит начальное значение в метаданных без переписывания таблицы. Это поведение появилось в PostgreSQL 11. Volatile default, например `clock_timestamp()` для колонки времени, требует rewrite. Даже быстрый `ADD COLUMN` обычно берёт `ACCESS EXCLUSIVE`: ограничьте время ожидания и учитывайте длинные транзакции.

Если значения вычисляются индивидуально или нужна отдельная проверка, добавьте nullable-колонку. Приложение уже пишет `status` для новых строк. Для старых запускайте следующий запрос в отдельной транзакции на каждый пакет и делайте паузу после commit, как в Q35.

```sql
WITH batch AS (
    SELECT id FROM orders WHERE status IS NULL
    ORDER BY id LIMIT 1000 FOR UPDATE
)
UPDATE orders AS o
SET status = 'pending'
FROM batch
WHERE o.id = batch.id AND o.status IS NULL
RETURNING o.id;
```

Уже заполненная таблица сама по себе не избавляет `SET NOT NULL` от сканирования. В PostgreSQL 16 для этого можно использовать доказательство в виде валидного CHECK. Запускайте этапы с отдельными коммитами, иначе блокировка первого ALTER может сохраниться на время валидации.

```sql
-- Первая транзакция: новые и обновляемые строки уже обязаны пройти проверку.
ALTER TABLE orders ADD CONSTRAINT orders_status_nn CHECK (status IS NOT NULL) NOT VALID;

-- Вторая транзакция: сканирование под SHARE UPDATE EXCLUSIVE.
ALTER TABLE orders VALIDATE CONSTRAINT orders_status_nn;

-- Третья: короткая смена атрибута, если CHECK всё ещё существует.
ALTER TABLE orders ALTER COLUMN status SET NOT NULL;
```

### Индекс при продолжающихся записях

```sql
CREATE INDEX CONCURRENTLY idx_orders_status ON orders(status);
```

`CONCURRENTLY` допускает обычный DML, но делает дополнительные проходы и ждёт другие транзакции. Команда должна выполняться вне блока транзакции. Для SQL Flyway можно выделить отдельный скрипт и указать `executeInTransaction=false` в соседнем файле `V10__add_index.sql.conf`. Для PostgreSQL JDBC проверьте режим блокировки Flyway: с concurrent build может понадобиться `flyway.postgresql.transactional.lock=false`. В Java-миграции переопределите `canExecuteInTransaction()`. Для Liquibase выделите отдельный changeset с `runInTransaction=false`.

```java
public class V10__AddIndexConcurrently extends BaseJavaMigration {
    @Override
    public boolean canExecuteInTransaction() {
        return false;
    }

    @Override
    public void migrate(Context context) throws Exception {
        try (var statement = context.getConnection().createStatement()) {
            statement.execute("CREATE INDEX CONCURRENTLY idx_orders_status ON orders(status)");
        }
    }
}
```

После сбоя проверьте `pg_index.indisvalid`: одноимённый INVALID-индекс может остаться. `IF NOT EXISTS` проверяет имя и пропустит такой объект. Подготовьте явное удаление или `REINDEX INDEX CONCURRENTLY` после проверки фактического состояния.

### Перестройка таблицы с pg_repack

`pg_repack` создаёт новую копию, переносит в неё конкурентные изменения и переключает таблицы. Полная перестройка требует подходящего PK или полного UNIQUE-индекса по NOT NULL колонкам, дополнительного диска, совместимого расширения и клиента. Краткий `ACCESS EXCLUSIVE` нужен при подготовке и переключении. Измерьте ожидание этих окон. Например, на подготовленном тестовом стенде команда `pg_repack --table=public.orders --no-kill-backend` не завершает мешающие сессии ради получения блокировки.

[PostgreSQL 16, ALTER TABLE](https://www.postgresql.org/docs/16/sql-altertable.html) · [CREATE INDEX](https://www.postgresql.org/docs/16/sql-createindex.html) · [Flyway, PostgreSQL JDBC](https://documentation.red-gate.com/flyway/reference/database-driver-reference/postgresql-database) · [pg_repack](https://github.com/reorg/pg_repack/blob/master/doc/pg_repack.rst)

---

## See also

- [SQL](sql-interview.md) — основы SQL, DDL/DML, оптимизация запросов
- [Database Architecture](database-architecture-interview.md) — архитектура БД, индексы, репликация, шардирование
- [Транзакции и уровни изоляции](database-transactions-interview.md) — ACID, MVCC, блокировки, распределённые транзакции
- [Hibernate](hibernate-interview.md) — ORM, кэширование, маппинг сущностей
- [Spring Data JPA](../frameworks/spring/spring-data-jpa-interview.md) — репозитории, query methods, спецификации
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — автоконфигурация миграций, DataSource, профили
- [Стратегии деплоя](../cicd/deployment-strategies-interview.md) — zero-downtime деплой и его связь с миграциями БД

- [Apache Cassandra](cassandra-interview.md)
- [ClickHouse](clickhouse-interview.md)
- [CockroachDB](cockroachdb-interview.md)
- [Database Architecture](database-architecture-interview.md)
- [Транзакции и уровни изоляции](database-transactions-interview.md)
- [DynamoDB](dynamodb-interview.md)
- [Шпаргалка: Flyway и Liquibase — миграции баз данных](../../databases/migrations/flyway-liquibase.md) — теория
