---
title: "Вопросы на собеседовании: Domain-Driven Design"
description: "Полное покрытие DDD: Bounded Context, Ubiquitous Language, агрегаты, Entity vs Value Object, доменные события, репозитории, стратегический и тактический дизайн, CQRS, Event Sourcing, Saga, Specification."
tags:
  - interview
  - architecture
  - ddd-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Domain-Driven Design"
  - "DDD interview"
  - "DDD собеседование"
prerequisites:
  - "[[ddd]]"
next: []
updated: "2026-11-09"
---
# Вопросы на собеседовании: `Domain-Driven Design`

Полное покрытие `Domain-Driven Design` (`DDD`): `Bounded Context`, `Ubiquitous Language`, агрегаты, `Entity` vs `Value Object`, доменные события, репозитории, стратегический и тактический дизайн, `CQRS`, `Event Sourcing`, `Saga`, `Specification`.

**Domain-Driven Design** -- подход к проектированию сложных систем, предложенный Эриком Эвансом в 2003 году. На собеседованиях `DDD` особенно актуален для Senior-позиций: вопросы охватывают как стратегическое разделение системы на контексты, так и тактические паттерны моделирования домена. Знание `DDD` показывает способность проектировать системы, отражающие реальную бизнес-логику.

## Полезные ссылки

### Первоисточники и документация

- [Domain-Driven Design Reference (Eric Evans)](https://www.domainlanguage.com/ddd/reference/) -- краткий справочник от автора DDD
- [Bounded Context (Martin Fowler)](https://martinfowler.com/bliki/BoundedContext.html) -- каноническое описание Bounded Context
- [DDD Aggregate (Martin Fowler)](https://martinfowler.com/bliki/DDD_Aggregate.html) -- граница агрегата
- [Spring Data: Domain Events](https://docs.spring.io/spring-data/commons/reference/repositories/core-domain-events.html) -- публикация при вызовах репозитория
- [Spring Data: AbstractAggregateRoot](https://docs.spring.io/spring-data/data-commons/docs/current/api/org/springframework/data/domain/AbstractAggregateRoot.html) -- API регистрации событий
- [Spring Modulith: Application Modules](https://docs.spring.io/spring-modulith/reference/fundamentals.html) -- обнаружение и API модулей
- [Spring Modulith: Verification](https://docs.spring.io/spring-modulith/reference/verification.html) -- проверка границ модулей
- [Spring Modulith: Application Events](https://docs.spring.io/spring-modulith/reference/events.html) -- реестр публикаций и повторная обработка

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы DDD**
- [Q1. (!) Что такое Domain-Driven Design и зачем он нужен?](#q1--что-такое-domain-driven-design-и-зачем-он-нужен)
- [Q2. (!) Что такое Ubiquitous Language?](#q2--что-такое-ubiquitous-language)
- [Q3. Какие проблемы решает DDD?](#q3-какие-проблемы-решает-ddd)
- [Q4. Когда стоит и не стоит применять DDD?](#q4-когда-стоит-и-не-стоит-применять-ddd)

**Стратегический дизайн**
- [Q5. (!) Что такое Bounded Context?](#q5--что-такое-bounded-context)
- [Q6. Что такое Context Mapping и какие паттерны интеграции существуют?](#q6-что-такое-context-mapping-и-какие-паттерны-интеграции-существуют)
- [Q7. Что такое Anti-Corruption Layer?](#q7-что-такое-anti-corruption-layer)
- [Q8. Что такое Shared Kernel?](#q8-что-такое-shared-kernel)
- [Q9. В чём разница между стратегическим и тактическим DDD?](#q9-в-чём-разница-между-стратегическим-и-тактическим-ddd)
- [Q10. Что такое Subdomain и какие типы бывают?](#q10-что-такое-subdomain-и-какие-типы-бывают)

**Entity и Value Object**
- [Q11. (!) В чём разница между Entity и Value Object?](#q11--в-чём-разница-между-entity-и-value-object)
- [Q12. Как правильно реализовать Value Object в Java?](#q12-как-правильно-реализовать-value-object-в-java)
- [Q13. Когда использовать Entity, а когда Value Object?](#q13-когда-использовать-entity-а-когда-value-object)

**Агрегаты**
- [Q14. (!) Что такое Aggregate и Aggregate Root?](#q14--что-такое-aggregate-и-aggregate-root)
- [Q15. Какие правила проектирования агрегатов?](#q15-какие-правила-проектирования-агрегатов)
- [Q16. Как определить границы агрегата?](#q16-как-определить-границы-агрегата)
- [Q17. Как реализовать Aggregate Root в Java/Spring?](#q17-как-реализовать-aggregate-root-в-javaspring)

**Доменные события**
- [Q18. Что такое Domain Event?](#q18-что-такое-domain-event)
- [Q19. Как реализовать доменные события в Spring?](#q19-как-реализовать-доменные-события-в-spring)
- [Q20. В чём разница между Domain Event и Integration Event?](#q20-в-чём-разница-между-domain-event-и-integration-event)

**Репозитории и сервисы**
- [Q21. (!) Что такое Repository в DDD?](#q21--что-такое-repository-в-ddd)
- [Q22. (!) В чём разница между Domain Service и Application Service?](#q22--в-чём-разница-между-domain-service-и-application-service)
- [Q23. Что такое Factory в DDD?](#q23-что-такое-factory-в-ddd)

**CQRS и Event Sourcing**
- [Q24. (!) Что такое CQRS?](#q24--что-такое-cqrs)
- [Q25. (!) Что такое Event Sourcing?](#q25--что-такое-event-sourcing)
- [Q26. Как связаны CQRS и Event Sourcing?](#q26-как-связаны-cqrs-и-event-sourcing)

**Saga и распределённые транзакции**
- [Q27. (!) Что такое Saga Pattern в контексте DDD?](#q27--что-такое-saga-pattern-в-контексте-ddd)
- [Q28. В чём разница между хореографией и оркестрацией в Saga?](#q28-в-чём-разница-между-хореографией-и-оркестрацией-в-saga)

**Specification Pattern**
- [Q29. Что такое Specification Pattern?](#q29-что-такое-specification-pattern)

**DDD с Spring и Java**
- [Q30. Как организовать пакетную структуру проекта по DDD?](#q30-как-организовать-пакетную-структуру-проекта-по-ddd)
- [Q31. Как DDD сочетается с гексагональной архитектурой?](#q31-как-ddd-сочетается-с-гексагональной-архитектурой)
- [Q32. Как использовать Spring Modulith для реализации DDD?](#q32-как-использовать-spring-modulith-для-реализации-ddd)
- [Q33. Какие анти-паттерны встречаются при реализации DDD?](#q33-какие-анти-паттерны-встречаются-при-реализации-ddd)
- [Q34. (!) Как связаны DDD и микросервисы?](#q34--как-связаны-ddd-и-микросервисы)
- [Q35. Как тестировать доменную модель?](#q35-как-тестировать-доменную-модель)

**Продвинутые темы**
- [Q36. (!) Как реализовать Anti-Corruption Layer (ACL) в Spring?](#q36--как-реализовать-anti-corruption-layer-acl-в-spring)
- [Q37. Какие стратегии Context Mapping применяются на практике?](#q37-какие-стратегии-context-mapping-применяются-на-практике)
- [Q38. (!) Как правильно проектировать Value Objects в Java?](#q38--как-правильно-проектировать-value-objects-в-java)

---

## Q1. (!) Что такое Domain-Driven Design и зачем он нужен?

**Domain-Driven Design** (`DDD`) -- это подход к проектированию, при котором структура кода повторяет структуру бизнес-домена, а не технические решения. Главный приоритет -- сложность самого бизнеса, а не базы данных или фреймворка. Подход описал Эрик Эванс в книге "Domain-Driven Design: Tackling Complexity in the Heart of Software" (2003).

В основе лежат четыре идеи, и каждая отвечает на конкретную боль:

1. **Домен в центре** -- архитектуру диктует бизнес-логика, а инфраструктура (БД, фреймворк, транспорт) -- лишь деталь на периферии. Это защищает ядро системы от смены технологий.
2. **Единый язык** (`Ubiquitous Language`) -- разработчики и бизнес используют одни и те же термины. Имена классов и методов = слова из разговора с экспертом, поэтому код не нужно «переводить».
3. **Модель как знание** -- код не просто работает, а фиксирует понимание домена; читая модель, можно изучить бизнес.
4. **Чёткие границы** -- система делится на контексты, у каждого своя модель. Это не даёт сложности расползтись по всему коду.

**Зачем нужен:** в сложных доменах это окупается тем, что:

- снижает когнитивную нагрузку -- большая система разбита на изолированные части;
- точно переносит бизнес-правила в код, без двойного толкования;
- упрощает диалог разработчиков и доменных экспертов (общий язык);
- даёт объективный критерий, как резать систему на модули и микросервисы (по границам контекстов).

> **Что хотят услышать на собеседовании**: `DDD` -- не набор паттернов, а философия проектирования. Главная мысль: код должен говорить на языке бизнеса, а структура системы -- повторять структуру домена. Паттерны (`Aggregate`, `Repository` и пр.) -- лишь инструменты для этой цели, а не самоцель.

---

## Q2. (!) Что такое Ubiquitous Language?

```java
// Кредитный эксперт: заявитель подаёт заявку с условиями кредита.
// Кредитный эксперт одобряет заявку или отклоняет её с указанием причины.
interface DataProcessor {
    void processRecord(Map<String, Object> data);
}

interface LoanApplication {
    void submitForApproval(Applicant applicant, LoanTerms terms);
    void approve(CreditOfficer officer);
    void reject(RejectionReason reason);
}
```

**Ubiquitous Language** (единый язык) -- это общий словарь разработчиков и доменных экспертов, на котором они описывают бизнес-процессы. Один и тот же язык пронизывает всё: код, документацию, устные обсуждения. Смысл -- убрать «перевод» между тем, что говорит бизнес, и тем, что написано в коде: чем меньше перевода, тем меньше ошибок понимания.

Принципы:

- **Один термин -- одно значение**: «Заказ» значит ровно одно и то же и в коде, и в разговоре с бизнесом -- никаких синонимов вроде `Order`/`Purchase`/`Deal` для одной сущности.
- **Модель отражает язык**: имена классов, методов и переменных дословно совпадают с терминами домена, а не с техническим жаргоном.
- **Язык эволюционирует**: углубляя понимание домена, команда уточняет термины -- и сразу же переименовывает их в коде. Язык и модель меняются синхронно.

В первом интерфейсе одна техническая операция скрывает разные действия. Во втором имена операций и типы аргументов повторяют словарь эксперта, поэтому переходы заявки можно обсуждать в терминах, которые встречаются в коде.

Признаки нарушения `Ubiquitous Language`:

| Симптом | Проблема |
|---------|----------|
| Разработчики и бизнес говорят разными терминами | Код не отражает домен |
| Класс `Manager`, `Processor`, `Handler` | Размытая ответственность, нет доменного смысла |
| Комментарии объясняют бизнес-смысл кода | Код недостаточно выразителен |

---

## Q3. Какие проблемы решает DDD?

`DDD` целится в проблемы, которые возникают именно в **сложных** бизнес-доменах -- там, где правил много и они запутанны. На каждую проблему есть свой ответ:

1. **Big Ball of Mud** -- монолитный код без границ, где всё зависит от всего и любое изменение рискованно. `DDD` вводит `Bounded Context`, который изолирует подсистемы друг от друга.
2. **Разрыв между бизнесом и кодом** -- требования трактуются по-разному на словах и в коде. `Ubiquitous Language` убирает двойную интерпретацию.
3. **Анемичная модель домена** -- данные лежат в «мешках» (геттеры/сеттеры), а логика размазана по процедурным сервисам. `DDD` предлагает Rich Domain Model, где поведение живёт рядом с данными.
4. **Неконтролируемая сложность** -- система растёт и перестаёт умещаться в голове. Стратегический дизайн режет её на управляемые части с явными границами.
5. **Трудности масштабирования команд** -- несколько команд мешают друг другу в общем коде. Каждая команда владеет своим `Bounded Context` и развивает его независимо.

---

## Q4. Когда стоит и не стоит применять DDD?

Короткий ответ: `DDD` оправдан там, где сложность лежит в **бизнес-правилах**, а не в технике, и где этот код будет жить и меняться годами. Платой за `DDD` становится дополнительная структура (агрегаты, контексты, маппинги) -- она окупается только при реальной сложности домена.

| Стоит применять | Не стоит применять |
|-----------------|-------------------|
| Сложный бизнес-домен с нетривиальными правилами | CRUD-приложения без бизнес-логики |
| Долгоживущий проект с активным развитием | Прототипы и одноразовые скрипты |
| Доступ к доменным экспертам | Простые интеграционные адаптеры |
| Несколько команд работают над одной системой | Маленькие проекты одного разработчика |
| Ядро бизнеса (`Core Domain`) | Утилитарные и инфраструктурные модули |

**Эмпирическое правило (Эрик Эванс):** если бизнес-логику можно полностью описать через `CRUD`, то `DDD` будет лишним грузом. Его сложность оправдана только в доменах, где правила действительно нетривиальны. На практике `DDD` применяют точечно -- к `Core Domain`, а вспомогательные модули оставляют простыми.

---

## Q5. (!) Что такое Bounded Context?

```mermaid
flowchart TB
    A["Заказы: Customer описывает покупателя, важны ID и имя"]
    B["Доставка: Customer описывает получателя, важен адрес доставки"]
    C["Биллинг: Customer описывает плательщика, важны платёжные реквизиты"]
```

**Bounded Context** (ограниченный контекст) -- центральный паттерн стратегического `DDD`. Это явная граница, внутри которой одна доменная модель и один `Ubiquitous Language` остаются согласованными и однозначными. За границей те же слова могут значить другое.

Зачем он нужен: попытка построить единую модель на всю компанию проваливается, потому что одно понятие в разных отделах означает разное. В примере `Customer` обозначает разные понятия: для заказов важны id и имя, для доставки -- адрес, для биллинга -- платёжные данные. `Bounded Context` разрешает этот конфликт: вместо одного раздутого `Customer` -- три узких, каждый под свою задачу.

```mermaid
graph TB
    subgraph "Bounded Context: Заказы"
        O[Order]
        OI[OrderItem]
        C1[Customer — id + имя]
    end
    subgraph "Bounded Context: Доставка"
        S[Shipment]
        SI[ShipmentItem]
        C2[Customer — id + адрес]
    end
    subgraph "Bounded Context: Биллинг"
        I[Invoice]
        P[Payment]
        C3[Customer — id + платёжные данные]
    end
    O -.->|Integration Event| S
    O -.->|Integration Event| I
```

Ключевые свойства:

1. **Одна модель -- один контекст**: `Customer` в «Заказах» и `Customer` в «Биллинге» -- это разные классы с разным составом полей, а не один общий.
2. **Лингвистическая граница**: внутри контекста язык однозначен -- каждый термин имеет ровно один смысл.
3. **Независимость моделей**: изменение модели в одном контексте не ломает другие -- они общаются через события/контракты, а не через общие классы.
4. **Техническая автономность**: у контекста может быть своя БД, свой стек, свой темп релизов.

**Как определить границы `Bounded Context`:**

- ищите места, где одни и те же слова означают разное -- это шов между контекстами;
- смотрите, какие команды над чем работают: граница контекста обычно проходит по границе команды (закон Конвея);
- проводите `Event Storming`, чтобы увидеть потоки событий и естественные разрывы в них;
- держитесь принципа «один контекст -- одна команда»: так контекст остаётся управляемым одной командой целиком.

---

## Q6. Что такое Context Mapping и какие паттерны интеграции существуют?

```mermaid
flowchart LR
    I["Identity поддерживает API профилей и схему ответа для нескольких команд"]
    O["Заказы используют поля и значения ответа в своей модели без преобразования"]
    S["Доставка преобразует ответ в свои понятия получателя и контактных данных"]
    I --> O
    I --> S
```

**Context Map** -- это карта всех `Bounded Context` системы и связей между ними: кто от кого зависит и через какой паттерн интегрируется. Она делает видимыми отношения власти (кто диктует контракт) и точки риска, поэтому её рисуют до начала разработки.

Связь на карте описывается в терминах upstream/downstream: **upstream** -- поставщик модели (от него зависят), **downstream** -- потребитель (зависит от upstream). Паттерн интеграции определяет, как именно downstream справляется с этой зависимостью.

```mermaid
graph LR
    subgraph "Upstream"
        A[Identity Context<br/>OHS + PL]
    end
    subgraph "Downstream"
        B[Orders Context<br/>CF]
        C[Shipping Context<br/>ACL]
    end
    A -->|Published Language| B
    A -->|Published Language| C
    D[Legacy System] -->|ACL| C
```

Основные паттерны `Context Mapping`:

| Паттерн | Описание | Пример |
|---------|----------|--------|
| **Shared Kernel** | Общая часть модели между двумя контекстами | Общая библиотека доменных примитивов |
| **Customer-Supplier** | Upstream учитывает потребности downstream при планировании контракта | API-команда согласует приоритеты и изменения с командой клиента |
| **Conformist** | Downstream принимает модель upstream без изменений | Интеграция со сторонним API «как есть» |
| **Anti-Corruption Layer** | Downstream переводит модель upstream на свой язык | Адаптер к legacy-системе |
| **Open Host Service** (`OHS`) | Upstream публикует протокол для всех downstream | REST API с версионированием |
| **Published Language** (`PL`) | Документированный формат обмена данными | JSON Schema, Protobuf |
| **Separate Ways** | Контексты не интегрируются | Два автономных модуля |
| **Partnership** | Контексты развиваются совместно | Два контекста одной команды |

---

## Q7. Что такое Anti-Corruption Layer?

```java
record LegacyCustomerDTO(String custNo, String custName, int custType) {}

// Контракт поставщика: custType 1 = физлицо, 2 = организация.
// Локальная модель работает с CustomerId, FullName и CustomerType.
// Бизнес-операции должны обходиться без DTO поставщика и числовых кодов.
```

```mermaid
flowchart LR
    L["Внешняя система: custNo, custName, custType"]
    C["Приложение: CustomerId, FullName, CustomerType"]
    L -->|Данные клиента| C
```

**Anti-Corruption Layer** (`ACL`) -- слой-переводчик между вашим `Bounded Context` и внешней системой (legacy, сторонний сервис, другой контекст). Он принимает чужие структуры данных и превращает их в объекты вашей доменной модели -- и обратно.

Зачем он нужен: без `ACL` чужие концепции и кривая модель внешней системы протекают внутрь и «загрязняют» ваш домен -- ваш код начинает говорить на чужом языке. `ACL` локализует эту чужеродность в одном слое: всё уродство интеграции остаётся снаружи, а ядро остаётся чистым. Бонус -- если внешний контракт изменится, чинить нужно только `ACL`, а не весь домен.

```mermaid
graph LR
    A[Ваш Bounded Context] --> B[ACL]
    B --> C[Legacy / Внешняя система]
    B -->|Adapter| D[Translator]
    D -->|Facade| C
```

Реализация на Java:

```java
public record LegacyCustomerDTO(String custNo, String custName, int custType) {}

public record Customer(CustomerId id, FullName name, CustomerType type) {}

// Anti-Corruption Layer
@Component
@RequiredArgsConstructor
public class CustomerAntiCorruptionLayer {

    private final LegacyCustomerClient legacyClient;

    public Optional<Customer> findCustomer(CustomerId id) {
        LegacyCustomerDTO dto = legacyClient.getCustomer(id.value());
        return Optional.ofNullable(dto)
            .map(this::translateToDomain);
    }

    private Customer translateToDomain(LegacyCustomerDTO dto) {
        return new Customer(
            new CustomerId(dto.custNo()),
            FullName.parse(dto.custName()),
            switch (dto.custType()) {
                case 1 -> CustomerType.INDIVIDUAL;
                case 2 -> CustomerType.ORGANIZATION;
                default -> throw new IllegalArgumentException("Unknown customer type");
            }
        );
    }
}
```

Когда применять `ACL`:

- Интеграция с legacy-системой, модель которой нельзя менять
- Работа со сторонним API с неудобной моделью данных
- Защита `Core Domain` от влияния `Generic` или `Supporting Subdomain`

---

## Q8. Что такое Shared Kernel?

**Shared Kernel** -- паттерн, при котором два `Bounded Context` совместно владеют общей частью модели (например, общей библиотекой). Ключевой момент: эта часть -- общая ответственность, поэтому любое изменение в ней требует согласия обеих команд.

Это компромисс между дублированием и связностью: вы убираете копипасту общих типов ценой того, что контексты больше не полностью независимы.

**Плюсы:**
- убирает дублирование общих концепций (один `Money` вместо двух);
- гарантирует, что общие типы одинаковы во всех контекстах.

**Минусы:**
- создаёт связность (coupling) -- изменение в одном контексте задевает другой;
- любая правка требует координации двух команд, что замедляет обе;
- легко превращается в «свалку»: туда тянут всё подряд, и ядро разрастается.

Пример: общая библиотека доменных примитивов:

```java
// shared-kernel module
public record Money(BigDecimal amount, Currency currency) {
    public Money {
        Objects.requireNonNull(amount);
        Objects.requireNonNull(currency);
        if (amount.scale() > currency.getDefaultFractionDigits()) {
            throw new IllegalArgumentException("Invalid scale for currency");
        }
    }

    public Money add(Money other) {
        requireSameCurrency(other);
        return new Money(amount.add(other.amount), currency);
    }

    private void requireSameCurrency(Money other) {
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Cannot add different currencies");
        }
    }
}
```

> Рекомендация: `Shared Kernel` должен быть минимальным. Если он разрастается -- это сигнал о неправильно определённых границах контекстов.

---

## Q9. В чём разница между стратегическим и тактическим DDD?

```mermaid
flowchart TB
    A["Решение A: у заказов и биллинга свои модели клиента. Команды согласуют формат обмена."]
    B["Решение B: адрес равен по компонентам. Заказ защищает свои строки и сумму при изменениях."]
```

Коротко: **стратегический DDD** отвечает на вопрос «из каких частей состоит система и как они связаны», а **тактический DDD** -- «как устроена модель внутри одной части». Первый работает с границами между контекстами, второй -- с классами внутри контекста.

| Аспект | Стратегический DDD | Тактический DDD |
|--------|-------------------|-----------------|
| **Уровень** | Архитектура системы в целом | Внутренняя структура одного контекста |
| **Фокус** | Границы контекстов, отношения между ними | Моделирование доменных объектов |
| **Паттерны** | `Bounded Context`, `Context Map`, `Subdomain` | `Entity`, `Value Object`, `Aggregate`, `Repository`, `Domain Event` |
| **Участники** | Архитекторы, доменные эксперты, тех-лиды | Разработчики |
| **Ошибки дорогие?** | Да -- неправильные границы ведут к переписыванию | Менее болезненные -- рефакторинг в рамках контекста |

```mermaid
graph TB
    subgraph "Стратегический DDD"
        SD1[Bounded Context]
        SD2[Context Map]
        SD3[Subdomain]
        SD4[Ubiquitous Language]
    end
    subgraph "Тактический DDD"
        TD1[Entity]
        TD2[Value Object]
        TD3[Aggregate]
        TD4[Repository]
        TD5[Domain Event]
        TD6[Domain Service]
        TD7[Factory]
    end
    SD1 --> TD3
```

> **Важно**: частая ошибка -- начинать с тактических паттернов (классов и интерфейсов), не определив стратегические границы. Правильный порядок: сначала `Bounded Context`, потом модели внутри.

---

## Q10. Что такое Subdomain и какие типы бывают?

**Subdomain** (поддомен) -- логическая область бизнеса, которая существует независимо от того, какую систему вы строите. Это не технический артефакт.

Ключевое различие -- проблема против решения:

- **Subdomain** -- это **проблемное пространство** (problem space): что есть в бизнесе как данность (продажи, доставка, биллинг).
- **Bounded Context** -- это **пространство решений** (solution space): как вы решили смоделировать эту область в коде.

То есть поддомен вы *обнаруживаете* в бизнесе, а контекст *проектируете* под него. Это объясняет, почему типы поддоменов задают разный подход к разработке.

Три типа поддоменов:

| Тип | Описание | Пример (e-commerce) | Подход к разработке |
|-----|----------|---------------------|---------------------|
| **Core Domain** | Конкурентное преимущество бизнеса | Алгоритм рекомендаций, ценообразование | Максимум инвестиций, лучшие разработчики, `DDD` |
| **Supporting Subdomain** | Поддерживает core, но не уникально | Управление каталогом товаров | Средние инвестиции, можно аутсорсить |
| **Generic Subdomain** | Общее для всех бизнесов | Аутентификация, отправка e-mail | Готовое решение (Keycloak, SendGrid) |

Связь между `Subdomain` и `Bounded Context`:

- Возможный вариант: один `Subdomain` соотносится с одним `Bounded Context`, если его модель и язык образуют самостоятельную границу
- На практике: один `Bounded Context` может покрывать несколько `Supporting Subdomain`
- Если контекст охватывает несколько важных поддоменов, проверьте, не скрывает ли общая модель разные языки и правила.

---

## Q11. (!) В чём разница между Entity и Value Object?

```text
Заказы O-17 и O-18 имеют одинаковые статус, строки и сумму. Их ID различаются.
Два адреса созданы отдельно с одинаковыми городом, улицей, индексом и страной.
В каких случаях экземпляры представляют один и тот же заказ или один и тот же адрес?
```

Главное различие -- в **идентичности**. У `Entity` есть собственное «я»: два заказа с одинаковыми полями -- это всё равно два разных заказа, потому что у каждого свой ID и своя судьба во времени. `Value Object` -- это просто значение: две купюры по 100 рублей взаимозаменяемы, важна сумма, а не «какая именно купюра». Отсюда вытекают и остальные отличия -- мутабельность, сравнение, хранение.

| Характеристика | `Entity` | `Value Object` |
|---------------|----------|----------------|
| **Идентичность** | Определяется уникальным ID | Определяется значением атрибутов |
| **Мутабельность** | Может изменяться (сохраняя ID) | Иммутабельный |
| **Жизненный цикл** | Создаётся, изменяется, удаляется | Создаётся и заменяется целиком |
| **Сравнение** | По ID (`equals` по ID) | По всем атрибутам |
| **Примеры** | `User`, `Order`, `Product` | `Money`, `Address`, `DateRange`, `Email` |
| **Хранение в БД** | Зависит от модели хранения | Встроенное значение или отдельное представление — выбор инфраструктуры |

```java
public class Order {
    private final OrderId id;
    private OrderStatus status;
    private final List<OrderLine> lines;
    private Money totalPrice;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

public record Address(
    String city,
    String street,
    String zipCode,
    String country
) {
    public Address {
        Objects.requireNonNull(city, "City must not be null");
        Objects.requireNonNull(zipCode, "Zip code must not be null");
    }
}
```

> **Правило**: предпочитайте `Value Object` там, где это возможно. Они проще, безопаснее (иммутабельность) и лучше выражают бизнес-концепции. В типичной хорошо спроектированной модели `Value Object` больше, чем `Entity`.

---

## Q12. Как правильно реализовать Value Object в Java?

```java
record DeliveryInstructions(List<String> steps) {}

var steps = new ArrayList<>(List.of("Позвонить получателю"));
var instructions = new DeliveryInstructions(steps);
steps.add("Оставить у двери");

var observed = instructions.steps();
// Требование: инструкции сохраняют исходный состав после создания.
// Что увидит вызывающий код и как обеспечить это требование?
```

Правильный `Value Object` держится на четырёх требованиях -- и каждое имеет практический смысл:

1. **Иммутабельность** -- состояние значения после создания нельзя изменить. Поля `final` и отсутствие сеттеров сохраняют ссылки, поэтому изменяемые компоненты требуют дополнительной защиты.
2. **Валидация в конструкторе** -- невалидный `Value Object` нельзя создать в принципе. Если объект существует, он гарантированно корректен, и проверки не нужно дублировать по всему коду.
3. **Сравнение по значению** -- `equals`/`hashCode` по всем атрибутам. Два VO с одинаковыми полями считаются равными -- это и есть «равенство по значению».
4. **Самодокументирующийся** -- имя типа выражает бизнес-концепцию (`Email`, а не `String`), поэтому сигнатуры методов читаются как предложения на языке домена.

В Java `record` создаёт final-поля и структурные `equals`/`hashCode`, но валидацию и защиту от изменяемых компонентов нужно реализовать явно. У исходного `record` и вызывающего кода одна ссылка на список, поэтому `observed` содержит оба элемента. Для списка неизменяемых строк достаточно сохранить немодифицируемую копию. Если элементы изменяемые, потребуется также защитить состояние элементов. [Java SE 25, Record](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Record.html)

```java
record DeliveryInstructions(List<String> steps) {
    DeliveryInstructions {
        steps = List.copyOf(steps);
    }
}
```

Ещё примеры простых значений. Проверка `Email` рассчитана на ограниченный ASCII-формат этого приложения. Регистр локальной части сохраняется. Только домен приводится к нижнему регистру через `Locale.ROOT`. [RFC 5321, §§ 2.3.11 и 2.4](https://www.rfc-editor.org/rfc/rfc5321.html#section-2.4)

```java
public record Email(String value) {
    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public Email {
        Objects.requireNonNull(value, "Email must not be null");
        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        int at = value.indexOf('@');
        value = value.substring(0, at + 1)
            + value.substring(at + 1).toLowerCase(Locale.ROOT);
    }
}

public record Money(BigDecimal amount, Currency currency) {
    public Money {
        Objects.requireNonNull(amount);
        Objects.requireNonNull(currency);
        amount = amount.setScale(
            currency.getDefaultFractionDigits(), RoundingMode.HALF_UP
        );
    }

    public Money add(Money other) {
        if (!currency.equals(other.currency)) {
            throw new CurrencyMismatchException(currency, other.currency);
        }
        return new Money(amount.add(other.amount), currency);
    }

    public Money multiply(int quantity) {
        return new Money(amount.multiply(BigDecimal.valueOf(quantity)), currency);
    }
}

public record DateRange(LocalDate start, LocalDate end) {
    public DateRange {
        Objects.requireNonNull(start);
        Objects.requireNonNull(end);
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Start must be before end");
        }
    }

    public boolean contains(LocalDate date) {
        return !date.isBefore(start) && !date.isAfter(end);
    }

    public boolean overlaps(DateRange other) {
        return !this.end.isBefore(other.start) && !other.end.isBefore(this.start);
    }
}
```

`Value Object` как замена примитивов (`Primitive Obsession` -- антипаттерн):

```java
// Плохо: примитивы
void createUser(String email, String phone, int age) { ... }

// Хорошо: Value Objects
void createUser(Email email, PhoneNumber phone, Age age) { ... }
```

---

## Q13. Когда использовать Entity, а когда Value Object?

Правило простое: если объекту нужна собственная история и идентичность -- это `Entity`; если он просто описывает «какое значение» -- это `Value Object`. По умолчанию выбирайте `Value Object` (он проще и безопаснее) и повышайте до `Entity`, только если обнаружили потребность в идентичности.

Вопросы-подсказки для определения:

1. **Нужно ли отслеживать объект во времени?** Да → `Entity`
2. **Важна ли уникальная идентичность?** Да → `Entity`
3. **Можно ли заменить объект целиком на другой с такими же значениями?** Да → `Value Object`
4. **Объект разделяется между несколькими `Entity`?** Обычно → `Value Object`

Примеры:

| Концепция | `Entity` или `Value Object`? | Почему? |
|-----------|------------------------------|---------|
| Деньги (100 руб.) | `Value Object` | Одна купюра 100 руб. неотличима от другой |
| Банковский счёт | `Entity` | Имеет уникальный номер и состояние |
| Адрес доставки | `Value Object` | Определяется значением, не идентичностью |
| Пользователь | `Entity` | Имеет уникальную идентичность |
| Координата GPS | `Value Object` | Определяется широтой и долготой |
| Товар в каталоге | `Entity` | Уникальный SKU, изменяемая цена |
| Элемент заказа (строка) | `Value Object` или `Entity` | Зависит от домена: если нужно отслеживать изменения строки -- `Entity` |

---

## Q14. (!) Что такое Aggregate и Aggregate Root?

```text
В заказе O-17 со статусом DRAFT две строки: A = 2 × 100 ₽, B = 1 × 50 ₽. Текущий итог 250 ₽.
Приложение передаёт ID существующей строки и новое положительное количество.
Прямая правка строки приложением и передача рассчитанного извне итога запрещены.
После каждого успешного изменения количества итог должен равняться сумме всех строк.
Для примера приложение передаёт ID A и количество 3. Где должно выполняться правило для любого допустимого изменения?
```

```mermaid
flowchart LR
    APP["Приложение"] -->|"ID строки и новое положительное количество"| CMD["Запрос изменения: A, 3"]
    subgraph O17["Заказ O-17, DRAFT, итог 250 ₽"]
        A["Строка A: 2 × 100 ₽"]
        B["Строка B: 1 × 50 ₽"]
    end
    RULE["После каждого успешного изменения итог равен сумме строк"]
    LIMIT["Прямая правка строки и внешний итог запрещены"]
```

**Aggregate** -- группа доменных объектов (`Entity` и `Value Object`), которые изменяются и сохраняются как единое целое. **Aggregate Root** -- одна «главная» сущность внутри группы, единственная дверь, через которую внешний код взаимодействует с агрегатом.

Сумма заказа должна совпадать с суммой его строк. Корень владеет формулой и скрывает изменяемое состояние строк. Граница агрегата определяет, какие данные должны оставаться согласованными после каждого перехода.

```mermaid
graph TB
    subgraph "Aggregate: Order"
        AR[Order<br/>Aggregate Root]
        OL1[OrderLine 1<br/>Entity]
        OL2[OrderLine 2<br/>Entity]
        A1[Address<br/>Value Object]
        M1[Money<br/>Value Object]
    end
    AR --> OL1
    AR --> OL2
    AR --> A1
    AR --> M1
    EXT[Внешний код] -->|только через root| AR
    EXT -.->|запрещено напрямую| OL1
```

Вызов `changeQuantity(A, 3)` меняет строку внутри `Order`. Подытог A составит `3 × 100 ₽ = 300 ₽`, подытог B останется `50 ₽`. Метод `calculateTotal()` вернёт `350 ₽` и будет применять ту же формулу к любому допустимому изменению. Одна атомарная запись могла бы правильно сохранить конкретную пару значений с итогом 350 ₽. Формулу пришлось бы проверять отдельно, а прямая правка строки и внешний итог нарушили бы контракт задания.

Если итог хранится в БД отдельно, репозиторий фиксирует обновлённую строку и вычисленный моделью итог в одной транзакции. При конфликте параллельных изменений нужна отдельная защита. Например, запись сверяет и меняет версию заказа при каждом изменении любой строки. При несовпадении версии команда откатывается, а возможный повтор читает актуальный заказ и заново применяет правило. При пессимистической схеме все пути записи берут одну блокировку заказа до чтения и изменения его строк.

Правила агрегата (и зачем каждое):

1. **Внешний код обращается только к `Aggregate Root`** -- никогда напрямую к внутренним объектам. Иначе инварианты можно обойти в обход корня.
2. **`Aggregate Root` имеет внешнюю идентичность** -- внутренние `Entity` идентифицируют в пределах агрегата; способ хранения идентификатора зависит от модели.
3. **Транзакционная граница** -- инварианты одного агрегата защищают в одной транзакции. Из этого не следует запрет на любую транзакцию, затрагивающую несколько агрегатов; такое решение требует осознанного выбора границы согласованности.
4. **Ссылки между агрегатами обычно хранят по ID** -- это помогает не затягивать чужое состояние в границу инварианта. Удобство навигации само по себе не определяет границу агрегата.
5. **Инварианты внутри агрегата** -- корень гарантирует согласованность всех своих данных после каждой операции.

В листинге все цены в рублях. `Money` неизменяем и поддерживает умножение на количество. У строки свой ID в пределах заказа, поэтому выбор позиции не зависит от ID товара.

```java
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.data.domain.AbstractAggregateRoot;

public class Order extends AbstractAggregateRoot<Order> {
    private final OrderId id;
    private final CustomerId customerId; // ссылка на другой агрегат по ID
    private OrderStatus status = OrderStatus.DRAFT;
    private final Map<OrderLineId, OrderLine> lines = new LinkedHashMap<>();
    private Address shippingAddress;

    public Order(OrderId id, CustomerId customerId, Address shippingAddress) {
        this.id = id;
        this.customerId = customerId;
        this.shippingAddress = shippingAddress;
    }

    public void addLine(OrderLineId lineId, ProductId productId, int quantity, Money price) {
        requireDraft();
        requirePositiveQuantity(quantity);
        if (lines.containsKey(lineId)) {
            throw new IllegalArgumentException("Строка уже существует: " + lineId);
        }
        lines.put(lineId, new OrderLine(productId, quantity, price));
    }

    public void changeQuantity(OrderLineId lineId, int quantity) {
        requireDraft();
        requirePositiveQuantity(quantity);
        OrderLine line = lines.get(lineId);
        if (line == null) {
            throw new IllegalArgumentException("Неизвестная строка: " + lineId);
        }
        lines.put(lineId, new OrderLine(line.productId(), quantity, line.price()));
    }

    public void submit() {
        requireDraft();
        if (lines.isEmpty()) {
            throw new EmptyOrderException(id);
        }
        this.status = OrderStatus.SUBMITTED;
        registerEvent(new OrderSubmittedEvent(id, customerId, calculateTotal()));
    }

    public Money calculateTotal() {
        return lines.values().stream()
            .map(OrderLine::subtotal)
            .reduce(Money.ZERO, Money::add);
    }

    private void requireDraft() {
        if (status != OrderStatus.DRAFT) {
            throw new OrderAlreadySubmittedException(id);
        }
    }

    private void requirePositiveQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть положительным");
        }
    }

    private record OrderLine(ProductId productId, int quantity, Money price) {
        Money subtotal() {
            return price.multiply(quantity);
        }
    }
}
```

У заказа O-17 вызов `addLine` для A и B подготавливает исходные строки с итогом 250 ₽. После `changeQuantity(A, 3)` итог становится 350 ₽. При изменении только количества на 4 итог составит 450 ₽. После `submit()` изменение количества отклоняется и итог остаётся прежним. Повторный `submit()` отклоняется до смены статуса и регистрации ещё одного события.

---

## Q15. Какие правила проектирования агрегатов?

```text
Заказ должен хранить покупателя и адрес, выбранный при оформлении.
Клиент часто меняет профиль независимо от изменения заказов. Обновление профиля не должно менять адрес ранее оформленных заказов.
Варианты связи заказа с клиентом: поле Customer customer или поле CustomerId customerId.
Какой вариант лучше соответствует отдельным циклам изменений?
```

Вон Вернон (Vaughn Vernon, "Implementing Domain-Driven Design") сводит проектирование агрегатов к четырём правилам. Все они -- про поиск баланса: агрегат должен быть достаточно большим, чтобы защитить инварианты, и достаточно маленьким, чтобы не мешать конкурентности.

### 1. Защищайте бизнес-инварианты внутри агрегата

Границу агрегата определяют инварианты, которые должны выполняться после операции над ним. Межагрегатные правила сначала уточняют по требуемой согласованности, а не автоматически объединяют все связанные данные.

### 2. Делайте агрегаты маленькими

Большие агрегаты:
- При общей версии увеличивают вероятность конфликта версий (`OptimisticLockException`)
- Загружают лишние данные из БД
- Усложняют понимание кода

### 3. Используйте ID для ссылок между независимыми агрегатами

```java
// Прямая объектная ссылка
public class Order {
    private Customer customer;
}

// Ссылка по идентификатору
public class Order {
    private CustomerId customerId;
}
```

В этом сценарии `CustomerId` связывает заказ с независимым клиентом. Адрес доставки хранится в заказе как значение на момент оформления. Прямая ссылка сама по себе не объединяет транзакции. Объём загрузки при такой ссылке зависит от стратегии хранения и выборки.

### 4. Используйте Eventual Consistency между агрегатами

Внутри агрегата инварианты защищают атомарно. Между агрегатами часто выбирают отдельные транзакции и события, когда допустима отложенная согласованность. Если бизнесу нужна немедленная атомарность, границу и транзакционный механизм нужно пересмотреть; событие само по себе такой гарантии не даёт. Подробнее в [паттернах согласованности](consistency-patterns-interview.md).

---

## Q16. Как определить границы агрегата?

```text
Покупатель, его платёжные методы, заказ, строки заказа, товар, варианты товара, отправление и позиции отправления связаны в системе.
Количество и цена в строках заказа и его итог должны фиксироваться вместе.
Профиль покупателя и цены каталога меняются отдельно. Доставку можно оформить в отдельной транзакции после заказа.
Где провести границу согласованности заказа?
```

Границы агрегата ищут не от структуры данных, а от инвариантов: «что обязано меняться вместе». Практический алгоритм:

1. **Определите инварианты**: какие данные должны быть согласованы в любой момент времени? Они задают минимальное ядро агрегата.
2. **Найдите `Aggregate Root`**: какая сущность «владеет» этими данными и отвечает за их целостность? Она и станет корнем.
3. **Проверьте конкурентность**: если две части часто меняются разными пользователями независимо -- это сигнал разнести их по разным агрегатам.
4. **Примените правило «маленького агрегата»**: всё, что не нужно для инвариантов, выносите наружу и связывайте по ID.

Пример: интернет-магазин

```
Один большой агрегат:
   Order → Customer → PaymentMethod → ShippingAddress → OrderLines → Product

Вариант с отдельными границами:
   Order (root) → OrderLines
   Customer (root) → PaymentMethods
   Product (root) → ProductVariants
   Shipment (root) → ShipmentItems
```

Заказ и строки входят в одну границу, потому что строка и итог должны согласованно меняться. Цену из каталога фиксируют в строке на момент покупки, а выбор адреса сохраняют как значение заказа. Каталог, платежи клиента и отправления имеют свои жизненные циклы.

Сигналы, что агрегат слишком большой:
- Частые `OptimisticLockException` при параллельных изменениях
- Медленные запросы из-за загрузки лишних данных
- Изменение одной части ломает тесты другой части

---

## Q17. Как реализовать Aggregate Root в Java/Spring?

```text
Spring Data. Счёт активен, на нём 1000 ₽, событий открытия в буфере уже нет.
Вызов приложения: account.withdraw(300 ₽), затем repository.save(account).
В отдельном прогоне с тем же начальным состоянием запрашивают списание 1200 ₽.
Кто проверяет остаток и в какой момент Spring Data инициирует публикацию события?
```

Полный пример агрегата с использованием `Spring Data` и `AbstractAggregateRoot`:

```java
// Aggregate Root
public class BankAccount extends AbstractAggregateRoot<BankAccount> {

    @Id
    private final AccountId id;
    private final CustomerId ownerId;
    private Money balance;
    private AccountStatus status;
    private final List<Transaction> transactions = new ArrayList<>();

    public BankAccount(AccountId id, CustomerId ownerId, Money initialDeposit) {
        this.id = id;
        this.ownerId = ownerId;
        this.balance = initialDeposit;
        this.status = AccountStatus.ACTIVE;
        registerEvent(new AccountOpenedEvent(id, ownerId, initialDeposit));
    }

    public void deposit(Money amount) {
        requireCanDeposit(amount);
        this.balance = balance.add(amount);
        transactions.add(Transaction.deposit(amount));
        registerEvent(new MoneyDepositedEvent(id, amount, balance));
    }

    public void withdraw(Money amount) {
        requireCanWithdraw(amount);
        this.balance = balance.subtract(amount);
        transactions.add(Transaction.withdrawal(amount));
        registerEvent(new MoneyWithdrawnEvent(id, amount, balance));
    }

    public void close() {
        requireActive();
        if (!balance.isZero()) {
            throw new NonZeroBalanceException(id, balance);
        }
        this.status = AccountStatus.CLOSED;
        registerEvent(new AccountClosedEvent(id));
    }

    void requireCanDeposit(Money amount) {
        requireActive();
        requireValidAmount(amount);
    }

    void requireCanWithdraw(Money amount) {
        requireActive();
        requireValidAmount(amount);
        if (balance.isLessThan(amount)) {
            throw new InsufficientFundsException(id, balance, amount);
        }
    }

    private void requireValidAmount(Money amount) {
        if (!amount.currency().equals(balance.currency())) {
            throw new IllegalArgumentException("Currencies must match");
        }
        if (!amount.isGreaterThan(Money.zero(amount.currency()))) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    private void requireActive() {
        if (status != AccountStatus.ACTIVE) {
            throw new AccountNotActiveException(id);
        }
    }
}
```

Списание 300 ₽ оставляет 700 ₽ и регистрирует событие в буфере. При отказе из-за недостатка средств буфер и остаток сохраняют исходное состояние. `close()` разрешён только для активного счёта с нулевым остатком. Повторное закрытие отклоняется до регистрации второго `AccountClosedEvent`.

Репозиторий для агрегата:

```java
public interface BankAccountRepository
        extends CrudRepository<BankAccount, AccountId> {

    Optional<BankAccount> findByOwnerId(CustomerId ownerId);
}
```

> Обратите внимание: `AbstractAggregateRoot` из `Spring Data` позволяет регистрировать доменные события через `registerEvent()`. Spring Data публикует зарегистрированные события при вызове поддерживаемых методов репозитория, например `save(...)` и `delete(...)`; это само по себе не гарантирует доставку во внешний брокер.

---

## Q18. Что такое Domain Event?

**Domain Event** -- объект, фиксирующий факт, который уже произошёл в домене и важен для бизнеса. Имя обычно в прошедшем времени, потому что событие описывает свершившееся: `OrderPlaced`, `PaymentReceived`, `AccountClosed`.

Характеристики доменного события (и почему они такие):

1. **Иммутабельное** -- прошлое нельзя переписать, поэтому факт нельзя менять задним числом.
2. **Именуется в прошедшем времени** -- это маркер «уже случилось», в отличие от команды (`PlaceOrder`), которая лишь просит что-то сделать.
3. **Содержит контекст** -- несёт достаточно данных, чтобы подписчик обработал событие, не дёргая источник обратно.
4. **Не содержит логики** -- это данные о факте, а не поведение; реагируют на событие обработчики.

```java
public record OrderPlacedEvent(
    OrderId orderId,
    CustomerId customerId,
    Money totalAmount,
    List<OrderLineSnapshot> lines,
    Instant occurredAt
) {
    public OrderPlacedEvent {
        Objects.requireNonNull(orderId);
        Objects.requireNonNull(customerId);
        Objects.requireNonNull(totalAmount);
        lines = List.copyOf(lines);
        if (occurredAt == null) {
            occurredAt = Instant.now();
        }
    }
}
```

Зачем нужны доменные события:

- **Декаплинг**: заказ не знает про доставку, но публикует `OrderPlacedEvent`
- **Аудит**: полная история появляется только при надёжном сохранении событий, например в Event Store; обычная публикация события её не создаёт
- **Реактивность**: другие обработчики могут реагировать на событие; переход через границу контекста требует явного интеграционного контракта
- **Eventual Consistency**: синхронизация между агрегатами и контекстами

---

## Q19. Как реализовать доменные события в Spring?

```text
В одной активной транзакции вызваны order.place() и orderRepository.save(order). place() регистрирует OrderPlaced в агрегате Spring Data.
Вариант A: транзакция успешно фиксируется. Вариант B: происходит rollback.
Вариант C (Spring Modulith 2.0): коммит выполнен, запись для слушателя есть в постоянном Event Publication Registry, процесс остановился до запуска слушателя. Повторная публикация незавершённых записей при старте включена.
Когда может стартовать обработчик, если он должен реагировать только на зафиксированный заказ, и что меняется при перезапуске?
```

В `Spring` можно регистрировать события на агрегате или публиковать их из прикладного сервиса. Это разные способы инициировать обработку; надёжность доставки зависит от выбранного хранилища публикаций и механизма повторов.

### `AbstractAggregateRoot` + `Spring Data`

`registerEvent()` накапливает событие в агрегате. Spring Data публикует его при вызове поддерживаемого метода репозитория, например `save(...)`; простой вызов доменного метода или flush изменённой JPA-сущности этого не обещает. `@TransactionalEventListener` может выполнить обработчик после коммита локальной транзакции, но сам по себе не гарантирует доставку в брокер.

```java
public class Order extends AbstractAggregateRoot<Order> {
    public void place() {
        this.status = OrderStatus.PLACED;
        registerEvent(new OrderPlacedEvent(this.id, this.customerId));
    }
}

@Component
@RequiredArgsConstructor
public class OrderPlacedHandler {
    private final LocalOrderPlacedHandler localHandler;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handle(OrderPlacedEvent event) {
        localHandler.handle(event);
    }
}
```

При `save(order)` Spring Data передаёт событие механизму публикации внутри активной транзакции. В варианте A слушатель с `AFTER_COMMIT` выполняет реакцию после успешной фиксации, при rollback из варианта B его обработчик пропускается. [Транзакционные события Spring](https://docs.spring.io/spring-framework/reference/data-access/transaction/event.html)

### `ApplicationEventPublisher`

Прикладной сервис может вызвать `publishEvent(...)` сам. Нужно согласовать момент публикации с транзакцией: вызов до коммита не делает внешний эффект атомарным с записью агрегата.

```java
@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;
    private final ApplicationEventPublisher publisher;

    @Transactional
    public void placeOrder(PlaceOrderCommand cmd) {
        Order order = Order.create(cmd);
        repository.save(order);
        publisher.publishEvent(new OrderPlacedEvent(order.getId()));
    }
}
```

### Надёжная обработка между модулями

Spring Modulith может хранить записи о публикации для транзакционных слушателей через Event Publication Registry. Нужны подходящее хранилище, настройка повторной обработки незавершённых публикаций и идемпотентность слушателя. В варианте C при старте подходит настройка `spring.modulith.events.republish-outstanding-events-on-restart=true` в Spring Modulith 2.0. Реестр записывает публикацию для конкретного слушателя в исходной транзакции и помечает её завершённой после успешной обработки. Повтор может дублировать эффект, если слушатель успел его выполнить до сбоя. Отправка в брокер требует отдельного механизма внешней публикации. [Реестр публикаций Spring Modulith](https://github.com/spring-projects/spring-modulith/blob/2.0.0/src/docs/antora/modules/ROOT/pages/events.adoc#the-event-publication-registry)

```java
@ApplicationModuleListener
public void on(OrderPlacedEvent event) {
    // обработчик должен допускать повторное выполнение
}
```

Подробнее о событийных паттернах в [Event-Driven паттернах](event-driven-patterns-interview.md).

---

## Q20. В чём разница между Domain Event и Integration Event?

```mermaid
flowchart LR
    O["Заказы: фиксируют изменение заказа"]
    L["Локальный обработчик: использует понятия модели заказов"]
    S["Доставка: внешний потребитель со своим контрактом"]
    B["Биллинг: внешний потребитель со своим контрактом"]
    O --- L
    O --- S
    O --- B
    R["Изменение зафиксировано. Процесс может упасть до отправки внешнего сообщения."]
    O --- R
```

Разница -- в границе контракта и назначении события. **Domain Event** остаётся внутри одного `Bounded Context` и говорит на языке его модели. **Integration Event** пересекает границу контекста, поэтому должен быть стабильным, сериализуемым контрактом, не зависящим от внутренней модели. Часто Domain Event внутри становится поводом опубликовать Integration Event наружу.

| Характеристика | `Domain Event` | `Integration Event` |
|---------------|----------------|---------------------|
| **Область видимости** | Внутри `Bounded Context` | Между `Bounded Context` |
| **Транспорт** | Локальное событие или иной внутренний механизм | Контракт между контекстами: брокер, HTTP или другой транспорт |
| **Формат** | Данные на языке своего контекста | Стабильный внешний контракт |
| **Надёжность** | Зависит от способа публикации и обработки | Для надёжной асинхронной отправки нужен outbox или эквивалентный механизм |
| **Связность** | Знает о доменной модели | Не зависит от внутренней модели |

```mermaid
graph LR
    subgraph "Bounded Context: Orders"
        A[Order Aggregate] -->|Domain Event| B[OrderPlacedHandler]
        B -->|Integration Event| C[Outbox Table]
    end
    C -->|Outbox Relay| D[Kafka]
    D -->|Integration Event| E[Shipping Context]
    D -->|Integration Event| F[Billing Context]
```

Паттерн `Transactional Outbox`: запись интеграционного события сохраняется в `outbox` в той же транзакции, что и изменение агрегата. Отдельный процесс вычитывает `outbox` и отправляет в брокер. После сбоя между коммитом и первой отправкой запись остаётся доступной. Сбой после отправки, но до отметки об успехе может привести к повторной доставке, поэтому потребителю нужна дедупликация или идемпотентная обработка. [Transactional Outbox](https://microservices.io/patterns/data/transactional-outbox.html)

---

## Q21. (!) Что такое Repository в DDD?

```text
Order имеет ID и содержит строки OrderLine.
Оформление требует загрузить Order по ID, изменить строки через заказ и сохранить его согласованное состояние.
В текущем развёртывании хранение реализовано через JPA. Бизнес-сценарий должен работать с той же моделью при замене хранилища.
Какой контракт дать сценарию оформления?
```

**Repository** -- паттерн, который выдаёт агрегаты так, будто они лежат в обычной коллекции в памяти. Доменный код вызывает `find`/`save` и не знает, что за этим стоит SQL, JPA или вызов по сети -- вся персистенция спрятана за интерфейсом.

Смысл -- развязать домен и хранилище: модель работает с объектами, а не с таблицами, и остаётся чистой от инфраструктуры.

Правила репозиториев в `DDD` (и почему так):

1. **Репозиторий для нужных aggregate roots** -- не на каждую `Entity` или таблицу. Агрегат -- единица загрузки и сохранения, поэтому репозитории привязаны к нему, а не к схеме БД.
2. **Интерфейс в доменном слое, реализация -- в инфраструктурном** -- так домен задаёт контракт, но не зависит от технологии хранения (инверсия зависимостей).
3. **Оперирует только `Aggregate Root`** -- внутренние `Entity` достаются и меняются только через корень, иначе нарушится правило агрегата.
4. **Скрывает механизм хранения** -- API выбирают по операциям над агрегатом; не нужно буквально копировать методы коллекции или запрещать имя `delete`.

```java
// Доменный слой: интерфейс
public interface OrderRepository {
    Optional<Order> findById(OrderId id);
    List<Order> findByCustomerId(CustomerId customerId);
    void save(Order order);
    void delete(Order order);
    OrderId nextId();
}

// Инфраструктурный слой: реализация через Spring Data
@Repository
@RequiredArgsConstructor
public class JpaOrderRepository implements OrderRepository {
    private final SpringDataOrderRepository springRepo;

    @Override
    public Optional<Order> findById(OrderId id) {
        return springRepo.findById(id.value())
            .map(OrderMapper::toDomain);
    }

    @Override
    public void save(Order order) {
        springRepo.save(OrderMapper.toEntity(order));
    }

    @Override
    public List<Order> findByCustomerId(CustomerId customerId) {
        return springRepo.findByCustomerId(customerId.value()).stream()
            .map(OrderMapper::toDomain)
            .toList();
    }

    @Override
    public void delete(Order order) {
        springRepo.deleteById(order.getId().value());
    }

    @Override
    public OrderId nextId() {
        return new OrderId(UUID.randomUUID());
    }
}
```

В примере предполагается, что `SpringDataOrderRepository` предоставляет выборку сущностей по ID клиента, а `OrderMapper` восстанавливает строки вместе с заказом.

> `Repository` ≠ `DAO`. `DAO` -- это доступ к данным (data-centric), а `Repository` -- это коллекция объектов домена (domain-centric). `Repository` работает с агрегатами, `DAO` -- с таблицами.

---

## Q22. (!) В чём разница между Domain Service и Application Service?

```text
Перевод 300 ₽ с активного счёта A (1000 ₽) на активный счёт B (500 ₽).
В отдельном прогоне A тот же, а B закрыт и имеет нулевой баланс.
У A и B разные идентификаторы. Для перевода оба счёта должны быть активны. Требуются положительная сумма, одна валюта и достаточный остаток.
При отказе по бизнес-правилу балансы, записи операций и буферы событий обоих объектов остаются прежними.
Счета находятся в одной БД. Приложение должно загрузить оба счёта и атомарно записать успешный перевод. При сбое записи ни одно изменение не должно сохраниться в БД.
Какие обязанности относятся к бизнес-правилам, а какие к выполнению сценария?
```

Различие -- в типе ответственности. **Domain Service** содержит доменное правило, которому не подходит владение одной сущностью или value object. Перевод между счетами может быть примером, но его согласованность зависит от границ агрегатов и механизма записи. **Application Service** -- это дирижёр: он не знает бизнес-правил, а только организует сценарий -- достать агрегаты из репозитория, вызвать домен, сохранить результат, открыть транзакцию. Правило: бизнес-решения -- в домене, координация -- в приложении.

| Аспект | `Domain Service` | `Application Service` |
|--------|------------------|----------------------|
| **Слой** | Доменный слой | Слой приложения |
| **Зависимости** | В этом примере только доменные объекты. Правило с внешними данными может зависеть от доменного порта | Репозитории, инфраструктура, доменные сервисы |
| **Состояние** | Stateless | Stateless |
| **Бизнес-логика** | Содержит доменную логику, не принадлежащую одному агрегату | Оркестрирует, не содержит бизнес-логику |
| **Транзакции** | Не управляет транзакциями | Управляет транзакциями (`@Transactional`) |
| **Входные/выходные типы** | Доменные объекты | DTO, команды |

```java
// TransferService находится в доменном пакете вместе с BankAccount из Q17.
public class TransferService {
    public void transfer(BankAccount from, BankAccount to, Money amount) {
        from.requireCanWithdraw(amount);
        to.requireCanDeposit(amount);

        from.withdraw(amount);
        to.deposit(amount);
    }
}

// Сервис приложения координирует сохранение.
@Service
@RequiredArgsConstructor
public class TransferApplicationService {
    private final BankAccountRepository accountRepo;
    private final TransferService transferService; // Domain Service

    @Transactional
    public void executeTransfer(TransferCommand cmd) {
        var from = accountRepo.findById(cmd.fromAccountId())
            .orElseThrow();
        var to = accountRepo.findById(cmd.toAccountId())
            .orElseThrow();

        transferService.transfer(from, to, cmd.amount());

        accountRepo.save(from);
        accountRepo.save(to);
    }
}
```

В примере у счетов разные идентификаторы. Во время вызова экземпляры агрегатов принадлежат одному сценарию и не меняются параллельно. Обе проверки выполняются до первой мутации. Методы счёта также защищают свои инварианты при отдельном вызове. После успешного перевода остатки составляют 700 ₽ у A и 800 ₽ у B. Если получатель закрыт, проверка завершает перевод до списания и регистрации событий. Эта гарантия относится к доменному отказу по указанным правилам. Откат транзакции защищает записи в БД, а уже изменённые Java-объекты и их буферы сам по себе не восстанавливает.

Вызов `executeTransfer` проходит через Spring-прокси. Оба `save` участвуют в одной локальной транзакции с общим менеджером. При ошибке записи, которая приводит к rollback, изменения обоих счетов откатываются в БД. При конкурентных переводах нужна защита от потерянных обновлений, например контроль версий при записи с откатом всей транзакции при конфликте. Если после перевода нужно отправить уведомление, его публикацию и повторную обработку проектируют отдельно от локального коммита.

Когда нужен `Domain Service`:

- Бизнес-правило требует взаимодействия нескольких агрегатов
- Логика не принадлежит ни одному конкретному агрегату
- Операция связана с доменной концепцией (например, «перевод денег»)

---

## Q23. Что такое Factory в DDD?

```text
Вход: заявитель и условия кредита. Заявка получает ID, кредитный балл и категорию риска.
Кредитный балл рассчитывается по доступным данным о заявителе. Категория определяется политикой оценки по условиям и баллу.
Заявка может появиться только после проверки входов и определения всех обязательных полей.
Где расположить шаги создания, чтобы вызывающий код получал согласованный объект одним вызовом?
```

**Factory** -- паттерн, который прячет сложную логику создания доменного объекта за одним вызовом. Нужен, когда обычного конструктора мало: создание требует вычислений, валидации, обращения к сервисам или выбора конкретного типа.

Зачем выделять отдельно: создание агрегата может само по себе быть бизнес-операцией со своими правилами (рассчитать скоринг, оценить риск). Если запихнуть это в конструктор, он перегрузится зависимостями; фабрика собирает уже готовый, согласованный объект и оставляет конструктор простым.

```java
// Factory Method на самом агрегате
public class Order {
    public static Order create(CustomerId customerId, Address shippingAddress) {
        var order = new Order(OrderId.generate(), customerId);
        order.shippingAddress = shippingAddress;
        order.status = OrderStatus.DRAFT;
        order.createdAt = Instant.now();
        order.registerEvent(new OrderCreatedEvent(order.id));
        return order;
    }
}

// Отдельная Factory для сложных случаев
@Component
@RequiredArgsConstructor
public class LoanApplicationFactory {
    private final CreditScoreService creditScoreService;
    private final RiskAssessmentPolicy riskPolicy;

    public LoanApplication create(Applicant applicant, LoanTerms terms) {
        CreditScore score = creditScoreService.calculate(applicant);
        RiskLevel risk = riskPolicy.assess(applicant, terms, score);

        return new LoanApplication(
            LoanApplicationId.generate(),
            applicant,
            terms,
            score,
            risk
        );
    }
}
```

Когда использовать `Factory`:
- Создание объекта требует сложной валидации или вычислений
- Нужно выбрать конкретный тип на основе входных данных
- Создание требует данных, полученных через внешние сервисы; сам вызов обычно координирует application-слой

---

## Q24. (!) Что такое CQRS?

```text
При оформлении заказа нужно проверить доступные в модели правила и сохранить новое состояние.
Для экрана заказов нужна сводка по клиенту: номер, итог, статус оплаты и доставки. Экран состояние не изменяет.
Обе операции могут использовать одну БД. Как организовать модели для этих требований?
```

```mermaid
flowchart LR
    C["Интерфейс магазина"]
    A["Оформить заказ: проверить правила и зафиксировать изменение"]
    B["Открыть сводку: номер, сумма, оплата, доставка"]
    D["Допустима одна база данных"]
    C --> A
    C --> B
    D --- A
    D --- B
```

**CQRS** (`Command Query Responsibility Segregation`) -- паттерн, который разделяет работу с данными на две модели: **команды** меняют состояние (write), **запросы** только читают (read). Вместо одной модели «на все случаи» появляются две, заточенные каждая под свою задачу.

Зачем: у чтения и записи разные требования. Запись должна защищать инварианты и работать с агрегатами; чтение должно быстро отдавать данные в удобной для UI форме, часто из нескольких агрегатов сразу. Если единая модель усложняет один из сценариев, `CQRS` позволяет развивать их отдельно. В примере обе модели могут использовать одну БД. Схема ниже показывает вариант с раздельными хранилищами. [CQRS, Martin Fowler](https://martinfowler.com/bliki/CQRS.html)

```mermaid
graph TB
    Client[Клиент]
    Client -->|Command| CmdHandler[Command Handler]
    Client -->|Query| QueryHandler[Query Handler]
    CmdHandler -->|Write| WriteDB[(Write Store)]
    QueryHandler -->|Read| ReadDB[(Read Store)]
    WriteDB -->|Sync / Events| ReadDB
```

`CQRS` бывает разной глубины -- от лёгкой до радикальной. Берите минимально достаточную:

1. **На уровне кода**: разные сервисы/интерфейсы для чтения и записи при одной БД. Самый дешёвый вариант, часто его достаточно.
2. **На уровне модели**: отдельные модели для чтения и записи (write-модель с агрегатами, read-модель из плоских DTO).
3. **На уровне хранения**: разные БД -- пишем в PostgreSQL, читаем из оптимизированного хранилища (например, Elasticsearch). Максимальная гибкость, но появляется eventual consistency и сложность синхронизации.

```java
// Command — изменение состояния
public record PlaceOrderCommand(
    CustomerId customerId,
    List<OrderLineDTO> lines,
    Address shippingAddress
) {}

@Service
public class OrderCommandService {
    @Transactional
    public OrderId handle(PlaceOrderCommand cmd) {
        Order order = Order.create(cmd.customerId(), cmd.shippingAddress());
        cmd.lines().forEach(l -> order.addLine(l.productId(), l.quantity(), l.price()));
        order.submit();
        orderRepository.save(order);
        return order.getId();
    }
}

// Query — чтение без побочных эффектов
public record OrderSummaryQuery(CustomerId customerId) {}

@Service
public class OrderQueryService {
    @Transactional(readOnly = true)
    public List<OrderSummaryDTO> handle(OrderSummaryQuery query) {
        return orderReadRepository.findSummariesByCustomer(query.customerId());
    }
}
```

Подробнее о `CQRS` в контексте [микросервисов](microservices-interview.md).

---

## Q25. (!) Что такое Event Sourcing?

```text
Счёт A-17. События хранятся в порядке записи:
1. AccountOpened: начальный баланс 0 ₽.
2. MoneyDeposited: 1000 ₽.
3. MoneyWithdrawn: 300 ₽.
4. MoneyDeposited: 500 ₽.
Как восстановить состояние счёта из этого журнала?
```

```mermaid
flowchart LR
    A["1. Счёт открыт с 0 ₽"] --> B["2. Внесено 1000 ₽"]
    B --> C["3. Снято 300 ₽"]
    C --> D["4. Внесено 500 ₽"]
```

**Event Sourcing** -- паттерн, при котором источником истины становится не текущий снимок состояния, а полный журнал произошедших событий. В БД хранят не «баланс = 1200», а всю цепочку: открыли счёт, положили, сняли, положили. Текущее состояние получают, «проиграв» события по порядку.

В учебном примере баланс выводится из операций в журнале. Сохранённый снимок баланса может ускорить чтение, если его можно восстановить из журнала. Главный выигрыш -- история не теряется: видно не только «что сейчас», но и «как к этому пришли».

```mermaid
graph LR
    subgraph "Event Store"
        E1[AccountOpened<br/>balance: 0]
        E2[MoneyDeposited<br/>+1000]
        E3[MoneyWithdrawn<br/>-300]
        E4[MoneyDeposited<br/>+500]
    end
    E1 --> E2 --> E3 --> E4
    E4 -->|Replay| S[Current State<br/>balance: 1200]
```

```java
// Восстановление состояния из событий
public class BankAccount {
    private AccountId id;
    private Money balance;

    public static BankAccount reconstitute(List<DomainEvent> events) {
        var account = new BankAccount();
        events.forEach(account::apply);
        return account;
    }

    private void apply(DomainEvent event) {
        switch (event) {
            case AccountOpenedEvent e -> {
                this.id = e.accountId();
                this.balance = Money.ZERO;
            }
            case MoneyDepositedEvent e -> {
                this.balance = balance.add(e.amount());
            }
            case MoneyWithdrawnEvent e -> {
                this.balance = balance.subtract(e.amount());
            }
            default -> throw new UnknownEventException(event);
        }
    }
}
```

Преимущества и недостатки:

| Преимущества | Недостатки |
|-------------|-----------|
| Полная история изменений | Сложность реализации |
| Аудит «из коробки» | Eventual consistency для read-моделей |
| Отладка: можно воспроизвести любое состояние | Версионирование событий при эволюции |
| Легко строить проекции для `CQRS` | Снапшоты могут понадобиться при дорогом восстановлении длинных потоков |

---

## Q26. Как связаны CQRS и Event Sourcing?

Главное, что хотят услышать: это **два независимых паттерна**, а не один. Их часто соединяют, потому что они хорошо дополняют друг друга, но каждый работает и сам по себе. Распространённая ошибка на собеседовании -- считать, что одно невозможно без другого.

Все три комбинации жизнеспособны:

- **`CQRS` без `Event Sourcing`**: команды пишут в обычную реляционную БД, запросы читают из отдельного оптимизированного read-store. Состояние хранится как снимок.
- **`Event Sourcing` без `CQRS`**: события дают историю, но чтение и запись идут через одну модель (восстановили агрегат -- и читаем, и меняем).
- **`CQRS` + `Event Sourcing`** (естественный союз): команды порождают события → события ложатся в Event Store (он же write-store) → проекции «раскладывают» их в read-модель под запросы. Event Store служит источником событий для проекций. Обработчик сохраняет позицию чтения, учитывает повторную доставку и умеет восстановить проекцию.

```mermaid
graph TB
    CMD[Command] --> AGG[Aggregate]
    AGG -->|Domain Events| ES[(Event Store)]
    ES -->|Projection| RM[(Read Model)]
    Q[Query] --> RM
    ES -->|Snapshot| SNAP[(Snapshots)]
```

Фреймворки для реализации в Java:

| Фреймворк | Описание |
|-----------|----------|
| `Axon Framework` | Полноценная реализация CQRS + ES |
| `Spring Modulith` | Модульный подход с событиями |
| `EventStoreDB` | Специализированная БД для событий |
| `Eventuate` | CQRS/ES для микросервисов |

---

## Q27. (!) Что такое Saga Pattern в контексте DDD?

```mermaid
sequenceDiagram
    participant O as Заказы
    participant P as Оплата
    participant S as Склад
    participant D as Доставка
    Note over P: Списание за заказ подтверждено и зафиксировано
    Note over S: Резерв товара зафиксирован
    O->>D: Создать доставку
    D-->>O: Окончательный отказ. Доставка не создана
    Note over O,D: По бизнес-правилам заказ отменяется. Другого способа исполнить заказ нет
```

**Saga** координирует цепочку локальных транзакций без единого атомарного коммита участников. При окончательном отказе завершённые шаги, для которых определена компенсация, исправляются отдельными бизнес-операциями. В примере отказ доставки требует освободить резерв и вернуть оплату.

Участники сохраняют результаты независимо. До завершения обработки видны промежуточные состояния. Компенсация также может завершиться сбоем: процесс сохраняет прогресс, повторяет её идемпотентно и предусматривает ручное вмешательство, если автоматический повтор исчерпан. Возврат денег остаётся отдельной операцией от исходного списания. [Saga, Chris Richardson](https://microservices.io/patterns/data/saga.html)

```mermaid
sequenceDiagram
    participant OS as Order Service
    participant PS as Payment Service
    participant SS as Stock Service
    participant DS as Delivery Service

    OS->>PS: Списать оплату
    PS-->>OS: Оплата успешна
    OS->>SS: Зарезервировать товар
    SS-->>OS: Товар зарезервирован
    OS->>DS: Создать доставку
    alt Доставка создана
        DS-->>OS: Доставка создана
        Note over OS: Заказ переходит к исполнению
    else Окончательный отказ
        DS-->>OS: Доставка не создана
        Note over OS: Заказ отменяется
        OS->>SS: Освободить резерв
        OS->>PS: Вернуть оплату
    end
```

При таймауте исход доставки остаётся неизвестным. Координатор сохраняет состояние ожидания и сверяет результат по идентификатору операции. Пока исход неизвестен, ветвь отмены из примера не запускается.

Шаг фиксирует локальную транзакцию и передаёт результат следующему участнику или координатору. Для уже выполненных компенсируемых шагов определяют обратные бизнес-операции. Точки, после которых откат по бизнес-правилам невозможен, требуют отдельного проектирования.

`2PC` координирует общее решение о коммите, а подготовленные участники могут удерживать ресурсы до этого решения. `Saga` оставляет коммиты локальными. Платой за это становятся промежуточные состояния, повторная доставка и логика компенсаций. Задержка и доступность зависят от реализации и отказов участников.

Подробнее о компенсирующих транзакциях в [вопросах по микросервисам](microservices-interview.md).

---

## Q28. В чём разница между хореографией и оркестрацией в Saga?

```mermaid
flowchart TB
    subgraph A["Поток A"]
        direction LR
        A1["Заказы"] -->|Заказ принят| A2["Оплата"]
        A2 -->|Оплата подтверждена| A3["Склад"]
        A3 -->|Товар зарезервирован| A4["Доставка"]
    end
    subgraph B["Поток B"]
        direction LR
        B0["Компонент выполнения заказа"]
        B0 -->|Списать оплату| B1["Оплата"]
        B1 -->|Результат оплаты| B0
        B0 -->|Зарезервировать товар| B2["Склад"]
        B2 -->|Результат резерва| B0
        B0 -->|Создать доставку| B3["Доставка"]
        B3 -->|Результат доставки| B0
    end
```

В потоке A работает **хореография**: каждый участник решает, на какие события реагировать. В потоке B работает **оркестрация**: координатор отправляет команды и по результатам выбирает следующий шаг. Хореография может упростить короткий поток. Оркестрация делает явными состояние процесса и порядок сложных ветвлений.

| Аспект | Хореография | Оркестрация |
|--------|------------|-------------|
| **Управление** | Децентрализованное (каждый сервис реагирует на события) | Центральный оркестратор |
| **Связность** | Низкая | Средняя (оркестратор знает обо всех шагах) |
| **Наблюдаемость** | Сложно отследить поток | Легко видеть весь процесс |
| **Циклические зависимости** | Возможны при неудачном дизайне | Тоже возможны при неудачном дизайне |
| **Сложность** | Сложнее проследить распределённый процесс | Сложнее поддерживать центральный координатор |
| **Когда использовать** | Небольшой поток с понятными событиями | Поток, где нужна явная координация шагов и компенсаций |

```mermaid
graph LR
    subgraph "Хореография"
        A1[Order Service] -->|OrderPlaced| B1[Payment Service]
        B1 -->|PaymentCompleted| C1[Stock Service]
        C1 -->|StockReserved| D1[Delivery Service]
    end
```

```mermaid
graph TB
    subgraph "Оркестрация"
        O[Saga Orchestrator]
        O -->|1. Pay| P[Payment]
        O -->|2. Reserve| S[Stock]
        O -->|3. Ship| D[Delivery]
        P -->|Result| O
        S -->|Result| O
        D -->|Result| O
    end
```

---

## Q29. Что такое Specification Pattern?

```text
Премиальный уровень: больше 10 заказов и больше 50 000 ₽ расходов.
Активность: последний заказ позже 11 июня 2026 г. (дата оценки 11 декабря 2026 г.).
Анна: 12 заказов, 65 000 ₽, последняя покупка 1 декабря.
Борис: 12 заказов, 65 000 ₽, последняя покупка 10 июня.
Вера: 8 заказов, 60 000 ₽, последняя покупка 1 декабря.
Критерии нужны по отдельности и для отбора только активных премиальных клиентов.
```

**Specification** -- паттерн, который превращает бизнес-правило («клиент имеет право на премиум») в отдельный объект, а не прячет его в `if` где-то в сервисе. Раз правило -- это объект, его можно переиспользовать, тестировать изолированно и комбинировать через булевы операции (`and`, `or`, `not`).

Спецификация делает бизнес-критерий явным. Один и тот же критерий можно использовать в разных сценариях, если реализация поддерживает нужный способ применения:

1. **Валидация** -- проверить, удовлетворяет ли объект правилу (`isSatisfiedBy`).
2. **Выборка** -- отфильтровать коллекцию в памяти либо выразить критерий средствами конкретного хранилища.
3. **Создание** -- сконструировать объект, заведомо соответствующий правилу.

```java
// Базовый интерфейс спецификации
public interface Specification<T> {
    boolean isSatisfiedBy(T candidate);

    default Specification<T> and(Specification<T> other) {
        return candidate -> this.isSatisfiedBy(candidate) && other.isSatisfiedBy(candidate);
    }

    default Specification<T> or(Specification<T> other) {
        return candidate -> this.isSatisfiedBy(candidate) || other.isSatisfiedBy(candidate);
    }

    default Specification<T> not() {
        return candidate -> !this.isSatisfiedBy(candidate);
    }
}

// Конкретные спецификации
public class EligibleForPremiumSpec implements Specification<Customer> {
    public boolean isSatisfiedBy(Customer customer) {
        return customer.totalOrders() > 10
            && customer.totalSpent().isGreaterThan(Money.of(50_000));
    }
}

public record ActiveCustomerSpec(LocalDate asOf) implements Specification<Customer> {
    public boolean isSatisfiedBy(Customer customer) {
        return customer.lastOrderDate().isAfter(asOf.minusMonths(6));
    }
}

// Композиция
Specification<Customer> premiumAndActive =
    new EligibleForPremiumSpec().and(new ActiveCustomerSpec(LocalDate.of(2026, 12, 11)));

List<Customer> vipCustomers = customers.stream()
    .filter(premiumAndActive::isSatisfiedBy)
    .toList();
```

Оба критерия выполняются у Анны. Борис проходит проверку премиального уровня, а Вера проходит проверку активности. Java-предикат `isSatisfiedBy` сам по себе не преобразуется в SQL. Для выполнения в БД выражают то же правило через `Criteria API` или `Spring Data JPA Specification<T>` и проверяют согласованность результатов. [Evans и Fowler, Specifications](https://martinfowler.com/apsupp/spec.pdf)

---

## Q30. Как организовать пакетную структуру проекта по DDD?

```text
Классы заказов: Order, OrderLine, PlaceOrderUseCase, JpaOrderRepository.
Классы каталога: Product, ProductSummary, UpdateProductUseCase, JpaProductRepository.
Классы доставки: Shipment, ScheduleShipmentUseCase, KafkaShipmentPublisher.
У каждой области свой владелец. Между областями разрешены зависимости только от опубликованных контрактов. Бизнес-правила должны работать без JPA и Kafka.
Как сгруппировать классы по пакетам?
```

Есть два способа резать пакеты: **по слоям** (наверху `controller`, `service`, `repository`, внутри -- все фичи вперемешку) и **по `Bounded Context`** (наверху бизнес-области, слои -- внутри каждой). В `DDD` рекомендуют второй: пакеты должны отражать домен, а не технические слои. Так весь код одной фичи лежит рядом, а границы контекстов видны прямо в структуре каталогов.

### По Bounded Context (рекомендуемый)

```
com.example.shop
├── order/                          # Bounded Context: Заказы
│   ├── domain/
│   │   ├── model/                  # Entity, Value Object, Aggregate Root
│   │   │   ├── Order.java
│   │   │   ├── OrderLine.java
│   │   │   └── OrderStatus.java
│   │   ├── event/                  # Domain Events
│   │   │   └── OrderPlacedEvent.java
│   │   ├── service/                # Domain Services
│   │   │   └── OrderPricingService.java
│   │   ├── repository/             # Repository interfaces
│   │   │   └── OrderRepository.java
│   │   └── specification/          # Specifications
│   │       └── OverdueOrderSpec.java
│   ├── application/                # Application Services, Use Cases
│   │   ├── PlaceOrderUseCase.java
│   │   └── dto/
│   │       └── PlaceOrderCommand.java
│   └── infrastructure/             # Implementations
│       ├── persistence/
│       │   └── JpaOrderRepository.java
│       └── messaging/
│           └── KafkaOrderEventPublisher.java
├── catalog/                        # Bounded Context: Каталог
│   ├── domain/
│   ├── application/
│   └── infrastructure/
└── shipping/                       # Bounded Context: Доставка
    ├── domain/
    ├── application/
    └── infrastructure/
```

Ключевые правила:

- **`domain/` не зависит от `infrastructure/`** -- инверсия зависимостей
- Между контекстами -- через явно согласованные контракты; в зависимости от связи это могут быть API, интеграционные события или ACL
- `application/` зависит от `domain/`, но не наоборот

---

## Q31. Как DDD сочетается с гексагональной архитектурой?

```text
В приложении есть HTTP-контроллер, сценарий оформления, модель Order, сохранение через JPA и отправка событий через Kafka.
Предстоит заменить реализацию на JPA другим хранилищем без изменения модели заказа или реализации сценария.
Кто должен определять контракт сохранения и в какую сторону пойдёт зависимость в коде?
```

```mermaid
flowchart TB
    C["HTTP-контроллер"]
    U["Оформление заказа"]
    O["Модель Order"]
    D["Хранилище через JPA"]
    M["Отправка через Kafka"]
    R["Требование: заменить JPA без изменений модели и сценария"]
    R --- D
    R --- U
    R --- O
```

**Гексагональная архитектура** (Ports and Adapters) -- естественная «упаковка» для `DDD`: она физически изолирует доменную модель от инфраструктуры. `DDD` отвечает на вопрос «что моделировать» (агрегаты, сервисы, события), гексагон -- «куда это положить, чтобы инфраструктура не протекла в домен».

Идея в инверсии зависимостей через **порты**: ядро приложения определяет входные и выходные контракты. Входной порт реализует сценарий, а выходной порт реализует инфраструктурный адаптер. Поэтому стрелки зависимостей всегда направлены внутрь, к домену -- ядро не знает ни про REST, ни про JPA, ни про Kafka. Их можно заменить, не трогая бизнес-логику.

```mermaid
graph TB
    subgraph "Adapters (Infrastructure)"
        REST[REST Controller<br/>Driving Adapter]
        DB[JPA Repository<br/>Driven Adapter]
        MQ[Kafka Publisher<br/>Driven Adapter]
    end
    subgraph "Ports"
        IP[Input Port<br/>Use Case Interface]
        OP[Output Port<br/>Repository Interface]
        EP[Event Port<br/>Event Publisher Interface]
    end
    subgraph "Domain Core"
        DM[Domain Model<br/>Aggregates, Entities,<br/>Value Objects,<br/>Domain Services]
    end
    REST --> IP
    IP --> DM
    DM --> OP
    DM --> EP
    OP -->|Вызов во время выполнения| DB
    EP -->|Вызов во время выполнения| MQ
```

```java
// Port (Input) — интерфейс use case
public interface PlaceOrderUseCase {
    OrderId execute(PlaceOrderCommand command);
}

// Port (Output) — интерфейс репозитория (в доменном слое)
public interface OrderRepository {
    void save(Order order);
    Optional<Order> findById(OrderId id);
}

// Domain — чистая бизнес-логика
public class Order { /* ... */ }

// Adapter (Input) — REST контроллер
@RestController
@RequiredArgsConstructor
public class OrderController {
    private final PlaceOrderUseCase placeOrder;

    @PostMapping("/orders")
    public ResponseEntity<OrderId> create(@RequestBody PlaceOrderRequest req) {
        return ResponseEntity.ok(placeOrder.execute(req.toCommand()));
    }
}

// Adapter (Output) — JPA реализация
@Repository
public class JpaOrderRepository implements OrderRepository { /* ... */ }
```

На схеме стрелка от выходного порта к адаптеру показывает направление вызова при выполнении. В исходном коде зависимость идёт от класса адаптера к интерфейсу порта. [Ports and Adapters, Alistair Cockburn](https://alistair.cockburn.us/hexagonal-architecture)

Подробнее в [вопросах по Clean Architecture](clean-architecture-interview.md).

---

## Q32. Как использовать Spring Modulith для реализации DDD?

```text
Главный класс: com.example.shop.ShopApplication.
В модуле catalog есть публичные Java-типы com.example.shop.catalog.CatalogApi
и com.example.shop.catalog.internal.JpaProductStore.
Класс из пакета com.example.shop.order вызывает CatalogApi.find(id)
и объявляет поле private JpaProductStore productStore.
Spring Modulith 2.0.0 обнаруживает модули по стандартной структуре пакетов.
Модуль catalog закрытый, без дополнительных именованных интерфейсов.
Какие из двух зависимостей допустимы при ApplicationModules.verify()?
```

`Spring Modulith` -- расширение `Spring`, позволяющее построить `DDD`-систему как модульный монолит: чёткие `Bounded Context` и слабая связанность, но без накладных расходов микросервисов (сети, отдельных деплоев, распределённых транзакций). Это золотая середина для старта -- структура микросервисов внутри одного процесса.

Что он даёт:

1. **Модульная структура** -- пакеты и аннотации задают модули приложения; соответствие модуля `Bounded Context` проектируют отдельно; границы заданы соглашением, а не разрозненно.
2. **Event-driven коммуникация** -- модули могут общаться через публичные API или события; `@ApplicationModuleListener` помогает с событийным взаимодействием, что сохраняет развязку между контекстами.
3. **Верификация зависимостей** -- `ApplicationModules.of(...).verify()` проверяет ограничения между обнаруженными модулями, включая доступ к их API. Смысл выбранных границ требует отдельной проверки с экспертами.
4. **Event Publication Registry** -- реестр хранит записи о доставке события транзакционным слушателям при настроенном хранилище. Повторную обработку и идемпотентность нужно настроить и проверить. Для отправки событий во внешний брокер требуется внешняя публикация.

```java
// Структура проекта
// com.example.shop.order    → модуль "order"
// com.example.shop.catalog  → модуль "catalog"
// com.example.shop.shipping → модуль "shipping"

// Публикация события из модуля Order
@Service
@RequiredArgsConstructor
public class OrderService {
    private final ApplicationEventPublisher events;
    private final OrderRepository orderRepo;

    @Transactional
    public void placeOrder(PlaceOrderCommand cmd) {
        Order order = Order.create(cmd);
        orderRepo.save(order);
        events.publishEvent(new OrderPlacedEvent(order.getId()));
    }
}

// Обработка в модуле Shipping (другой Bounded Context)
@ApplicationModuleListener
public void on(OrderPlacedEvent event) {
    shippingService.scheduleShipment(event.orderId());
}

// Тест верификации модульной структуры
@Test
void verifyModularStructure() {
    ApplicationModules.of(ShopApplication.class).verify();
}
```

Публичный `CatalogApi` в базовом пакете входит в API закрытого модуля. Компилятор Java разрешает также сослаться на публичный `JpaProductStore` из внутреннего подпакета. Правило Spring Modulith строже: поле этого типа создаёт зависимость от внутренностей `catalog`, и `verify()` выявляет нарушение. Само объявление `import` без использования типа такой зависимости в скомпилированном классе не создаёт. Modulith анализирует классы через ArchUnit. [Правила верификации Spring Modulith](https://docs.spring.io/spring-modulith/reference/2.0/verification.html) · [ApplicationModules 2.0.0](https://github.com/spring-projects/spring-modulith/blob/2.0.0/spring-modulith-core/src/main/java/org/springframework/modulith/core/ApplicationModules.java)

---

## Q33. Какие анти-паттерны встречаются при реализации DDD?

```java
public void cancelOrder(Long orderId) {
    Order order = repo.findById(orderId);
    if (!"PLACED".equals(order.getStatus())) {
        throw new IllegalStateException("Cannot cancel");
    }
    order.setStatus("CANCELLED");
    for (OrderLine line : order.getLines()) {
        stockService.release(line.getProductId(), line.getQuantity());
    }
    repo.save(order);
}
```

Большинство провалов `DDD` -- не от незнания паттернов, а от их формального применения без понимания сути. Самые частые анти-паттерны и лекарство к каждому:

| Анти-паттерн | Описание | Как исправить |
|-------------|----------|---------------|
| **Anemic Domain Model** | Модель без поведения: сущности -- «мешки с данными», логика в сервисах | Перенести бизнес-логику в агрегаты и Entity |
| **God Aggregate** | Один огромный агрегат с десятками Entity | Разделить на несколько маленьких агрегатов |
| **CRUD-мышление** | Операции `create/read/update/delete` вместо доменных команд | Именовать методы на языке домена: `place()`, `cancel()`, `approve()` |
| **Repository per Entity** | Отдельный репозиторий для каждой таблицы | Один репозиторий на `Aggregate Root` |
| **Leaking Domain** | Доменные объекты возвращаются через API (Entity как DTO) | Использовать DTO / маппинг на границе контекста |
| **Shared Database** | Несколько контекстов работают с одной БД без границ | Каждый контекст -- своя схема или БД |
| **DDD Everywhere** | Применение DDD к простым CRUD-модулям | Применять DDD только к `Core Domain` |
| **Tactical без Strategic** | Паттерны без понимания границ контекстов | Начинать со стратегического дизайна |

Сравнение исходной отмены и варианта, в котором заказ защищает переход состояния:

```java
// Отмена управляется сервисом
public class Order {
    private Long id;
    private String status;
    private List<OrderLine> lines;
    // только геттеры и сеттеры
}

@Service
public class OrderService {
    public void cancelOrder(Long orderId) {
        Order order = repo.findById(orderId);
        if (!"PLACED".equals(order.getStatus())) {
            throw new IllegalStateException("Cannot cancel");
        }
        order.setStatus("CANCELLED");
        for (OrderLine line : order.getLines()) {
            stockService.release(line.getProductId(), line.getQuantity());
        }
        repo.save(order);
    }
}

// Заказ управляет переходом состояния
public class Order {
    private OrderId id;
    private OrderStatus status;
    private List<OrderLine> lines;

    public void cancel() {
        if (status != OrderStatus.PLACED) {
            throw new OrderCannotBeCancelledException(id, status);
        }
        this.status = OrderStatus.CANCELLED;
        registerEvent(new OrderCancelledEvent(id, lines));
    }
}
```

---

## Q34. (!) Как связаны DDD и микросервисы?

```mermaid
flowchart TB
    subgraph A["Одно развёртывание"]
        AO["Модель заказов"]
        AI["Модель запасов"]
        AS["Модель доставки"]
    end
    subgraph B["Три развёртывания"]
        BO["Сервис заказов"]
        BI["Сервис запасов"]
        BS["Сервис доставки"]
    end
    AO -.->|Та же модель| BO
    AI -.->|Та же модель| BI
    AS -.->|Та же модель| BS
```

Главная связь: `DDD` отвечает на самый трудный вопрос микросервисов -- **где провести границы**. Резать по техническим слоям или «по таблицам» приводит к распределённому монолиту, где сервисы намертво связаны. Стратегический `DDD` даёт правильный критерий: `Bounded Context` помогает выбрать смысловую границу сервиса, но соответствие не обязано быть один к одному.

Стратегические паттерны помогают описать границы и взаимодействие сервисов:

- **`Bounded Context` помогает выбрать границу микросервиса** -- модель и язык показывают зоны самостоятельного владения, но деплой может объединять или делить контексты по другим требованиям.
- **`Context Map` = карта взаимодействий** -- показывает, кто от кого зависит и через какой контракт.
- **`ACL` = адаптер между сервисами** -- защищает модель от чужих контрактов на границе.
- **Интеграционные события** могут связывать сервисы асинхронно; внутренние Domain Events требуют адаптации к внешнему контракту и надёжной публикации.

```mermaid
graph TB
    subgraph "Микросервис: Order"
        BC1[Bounded Context: Order]
        A1[Order Aggregate]
    end
    subgraph "Микросервис: Inventory"
        BC2[Bounded Context: Inventory]
        A2[Product Aggregate]
    end
    subgraph "Микросервис: Shipping"
        BC3[Bounded Context: Shipping]
        ACL[ACL]
        A3[Shipment Aggregate]
    end
    BC1 -->|OrderPlaced Event| K[Kafka]
    K --> BC2
    K --> ACL
    ACL --> A3
```

Порядок проектирования:

1. **Event Storming** -- определить домен, события, команды
2. **Выделить Bounded Context** -- сгруппировать связанные концепции
3. **Определить Context Map** -- паттерны интеграции между контекстами
4. **Решить: монолит или микросервисы** -- `DDD` работает в обоих случаях
5. **Реализовать тактические паттерны** внутри каждого контекста

> Важно: `DDD` не требует микросервисов. Модульный монолит с чёткими `Bounded Context` (через `Spring Modulith`) может быть лучшим стартом, который при необходимости можно разделить на микросервисы после оценки контрактов и данных.

---

## Q35. Как тестировать доменную модель?

```java
// Чистый unit-тест доменной модели, без репозитория и Spring-контекста.
Order order = Order.create(customerId, address);
order.addLine(productId, 2, price);

order.submit();
```

Доменную модель тестировать и важнее, и проще всего: в ней живут бизнес-правила (значит, цена ошибки высока), но она не зависит от инфраструктуры -- ни Spring-контекста, ни БД, ни моков. Это чистые объекты, которые проверяются обычными unit-тестами «создал -- вызвал метод -- проверил состояние и события».

Тестирование выстраивают пирамидой: основная масса быстрых доменных тестов внизу, тяжёлые интеграционные -- сверху.

Уровни тестирования в `DDD`:

| Уровень | Что тестируем | Инструменты |
|---------|--------------|-------------|
| **Unit** (домен) | Агрегаты, Value Objects, Domain Services | JUnit, AssertJ |
| **Integration** | Application Services, Repositories | Spring Test, Testcontainers |
| **Contract** | Формат Integration Events | Spring Cloud Contract, Pact |

```java
// Тест Value Object
@Test
void moneyAddition_sameCurrency_returnsSum() {
    Money a = new Money(BigDecimal.valueOf(100), Currency.getInstance("RUB"));
    Money b = new Money(BigDecimal.valueOf(250), Currency.getInstance("RUB"));

    Money result = a.add(b);

    assertThat(result.amount()).isEqualByComparingTo("350");
    assertThat(result.currency()).isEqualTo(Currency.getInstance("RUB"));
}

@Test
void moneyAddition_differentCurrency_throwsException() {
    Money rub = new Money(BigDecimal.valueOf(100), Currency.getInstance("RUB"));
    Money usd = new Money(BigDecimal.valueOf(50), Currency.getInstance("USD"));

    assertThatThrownBy(() -> rub.add(usd))
        .isInstanceOf(CurrencyMismatchException.class);
}

// Тест Aggregate
@Test
void orderSubmit_withLines_changesStatusAndRegistersEvent() {
    Order order = Order.create(customerId, address);
    order.addLine(productId, 2, price);

    order.submit();

    assertThat(order.getStatus()).isEqualTo(OrderStatus.SUBMITTED);
    assertThat(order.domainEvents())
        .filteredOn(OrderSubmittedEvent.class::isInstance)
        .hasSize(1);
}

@Test
void orderSubmit_emptyOrder_throwsException() {
    Order order = Order.create(customerId, address);

    assertThatThrownBy(order::submit)
        .isInstanceOf(EmptyOrderException.class);
}

// Тест Domain Service
@Test
void transfer_sufficientFunds_movesMoneyBetweenAccounts() {
    BankAccount from = new BankAccount(id1, ownerId, Money.of(1000));
    BankAccount to = new BankAccount(id2, ownerId, Money.of(500));

    new TransferService().transfer(from, to, Money.of(300));

    assertThat(from.getBalance()).isEqualTo(Money.of(700));
    assertThat(to.getBalance()).isEqualTo(Money.of(800));
}
```

`domainEvents()` показывает события, зарегистрированные в агрегате. Например, создание может также зарегистрировать `OrderCreatedEvent`, поэтому тест считает только `OrderSubmittedEvent`. Для `AbstractAggregateRoot` этот метод `protected`. Пример предполагает переопределение в `Order` с доступом из пакета доменной модели и тест в том же пакете. Публикацию репозиторием или доставку слушателю проверяют отдельно. [Spring Data, AbstractAggregateRoot](https://docs.spring.io/spring-data/commons/docs/current/api/org/springframework/data/domain/AbstractAggregateRoot.html)

Преимущество `DDD` для тестирования: доменные тесты не требуют Spring-контекста, базы данных или моков инфраструктуры. Они быстрые и стабильные.

## Q36. (!) Как реализовать Anti-Corruption Layer (ACL) в Spring?

```text
ERP, товар A-42: {"artNumber":"A-42","listPrice":1450.00,"availStatus":"RESERVED"}
Цена передаётся в RUB. Модель заказов оперирует ProductId, Money и ProductAvailability.
Отдельный вызов для отсутствующего товара завершается HTTP 404 по контракту ERP.
Другой запрос отправлен в ERP, но истёк таймаут. В локальном кэше записи для этого товара нет.
Что должна увидеть модель заказов в каждом из трёх случаев?
```

```mermaid
flowchart LR
    O["Заказы используют ProductId, Money и ProductAvailability"]
    E["ERP возвращает artNumber, listPrice, availStatus"]
    O --- E
    E --- F["Один запрос: товар не найден, HTTP 404"]
    E --- T["Другой запрос: ответа ERP до таймаута нет"]
    T --- C["В локальном кэше нет записи для запрошенного товара"]
```

**Anti-Corruption Layer (ACL)** — слой-переводчик между двумя `Bounded Context` с разными моделями. Защищает собственный контекст от «загрязнения» чужими концепциями и языком. В Spring `ACL` -- это обычно `@Component`, который инкапсулирует клиент к внешней системе и метод-транслятор: внутрь контекста выходят только доменные объекты, чужие DTO дальше не проходят.

**Сценарий применения:** Order Context интегрируется с внешней ERP-системой (SAP), у которой своя модель данных (`artNumber`, `availStatus` и пр.). Задача `ACL` -- превратить эту чужую модель в доменный `Product` и не пустить ERP-термины в ядро.

В примере используется Resilience4j 2.3.0 с включённым Spring AOP. Вызывающий код обращается к `findProduct` через внедрённый Spring-прокси. Клиент ERP преобразует HTTP 404 в `ErpProductNotFoundException`, а таймаут в `ErpServiceException`. Аспект получает выброшенный адаптером `ProductCatalogUnavailableException` и подбирает перегрузку по типу исключения. [Resilience4j 2.3.0, FallbackMethod](https://github.com/resilience4j/resilience4j/blob/v2.3.0/resilience4j-spring/src/main/java/io/github/resilience4j/fallback/FallbackMethod.java)

```java
// Внешняя модель ERP (чужой язык/концепции)
public record ErpProductDto(
    String artNumber,
    BigDecimal listPrice,
    String availStatus    // "IN_STOCK", "OUT_OF_STOCK", "RESERVED"
) {}

// --- ACL: Translator ---
@Component
@RequiredArgsConstructor
public class ProductCatalogACL {

    private final ErpProductClient erpClient;
    private final ProductCache localProductCache;

    @CircuitBreaker(name = "erp", fallbackMethod = "fallback")
    public Optional<Product> findProduct(ProductId productId) {
        try {
            ErpProductDto erp = erpClient.getProduct(productId.value());
            return Optional.of(translate(erp));
        } catch (ErpProductNotFoundException e) {
            return Optional.empty();
        } catch (ErpServiceException e) {
            throw new ProductCatalogUnavailableException("ERP unavailable", e);
        }
    }

    private Product translate(ErpProductDto erp) {
        return new Product(
            ProductId.of(erp.artNumber()),
            Money.of(erp.listPrice(), Currency.getInstance("RUB")),
            switch (erp.availStatus()) {
                case "IN_STOCK"  -> ProductAvailability.AVAILABLE;
                case "RESERVED"  -> ProductAvailability.LIMITED;
                case "OUT_OF_STOCK" -> ProductAvailability.UNAVAILABLE;
                default -> throw new IllegalArgumentException("Unknown ERP availability");
            }
        );
    }

    private Optional<Product> fallback(ProductId id, ProductCatalogUnavailableException cause) {
        return findAcceptableCachedProduct(id, cause);
    }

    private Optional<Product> fallback(ProductId id, CallNotPermittedException cause) {
        return findAcceptableCachedProduct(id,
            new ProductCatalogUnavailableException("ERP unavailable", cause));
    }

    private Optional<Product> findAcceptableCachedProduct(
            ProductId id, ProductCatalogUnavailableException cause) {
        Product product = localProductCache.findAcceptable(id).orElseThrow(() -> cause);
        return Optional.of(product);
    }
}
```

```mermaid
graph LR
    subgraph "Order Context"
        OS[Order Service] -->|ProductId| ACL[ProductCatalogACL]
        ACL -->|Product доменная модель| OS
    end
    subgraph "ERP System"
        ACL -->|HTTP artNumber| ERP[ERP API]
        ERP -->|ErpProductDto| ACL
    end
```

Для `RESERVED` переводчик отдаёт `LIMITED`. Подтверждённое отсутствие товара даёт `Optional.empty()`. При таймауте и пустом кэше модель получает `ProductCatalogUnavailableException`. Если бы запись по нужному ID была в кэше и укладывалась в допустимый для чтения срок, fallback вернул бы её.

В показанном варианте `Circuit Breaker` подключён к вызову адаптера для чтения, которое допускает устаревшие данные. `ProductCache.findAcceptable(id)` возвращает запись для запрошенного ID только при допустимом возрасте. При промахе кэша сохраняется техническая ошибка. Перегрузки fallback покрывают недоступность ERP и открытый breaker. Штатный ответ о том, что товар отсутствует, по-прежнему даёт пустой результат. [Resilience4j, fallback](https://resilience4j.readme.io/docs/getting-started-3#fallback-methods)

**Когда нужен ACL:**
- интеграция с legacy (SAP, 1C, SOAP), модель которой нельзя поменять;
- чужой upstream с «плохой» моделью, навязывающей свои концепции;
- высокая изменчивость внешнего API -- правки локализуются в одном слое.

## Q37. Какие стратегии Context Mapping применяются на практике?

```mermaid
flowchart LR
    C["Каталог задаёт API и публикует схему обмена для нескольких команд"]
    E["Поставщик ERP задаёт контракт. Команда заказов не может его менять."]
    O["Заказы могут согласовывать требования с каталогом. Для данных ERP им нужны свои статусы товара."]
    C --> O
    E --> O
```

**Context Mapping** — описание отношений и паттернов интеграции между `Bounded Context`. Выбор паттерна определяется балансом сил: насколько вы зависите от чужого контекста, можете ли влиять на его модель и насколько важно изолироваться от его изменений.

| Паттерн | Отношение | Описание |
|---------|-----------|----------|
| **Partnership** | Равноправные | Совместная разработка API; одна команда или тесная коллаборация |
| **Shared Kernel** | Общий код | Разделяемая часть модели; риск тесной связи |
| **Customer/Supplier** | Downstream/Upstream | Потребности downstream учитываются при планировании upstream |
| **Conformist** | Подчинение | Downstream копирует модель Upstream без власти над ней |
| **Anti-Corruption Layer** | Защита | Переводчик; применяется при интеграции с legacy |
| **Open Host Service** | Открытый протокол | Upstream публикует стабильный API/протокол |
| **Published Language** | Стандартный формат | Общий формат обмена (JSON Schema, AsyncAPI) |
| **Separate Ways** | Нет интеграции | Контексты изолированы; максимальная автономность |

```mermaid
graph LR
    CS[Catalog Service\nUpstream]
    OS[Order Service\nDownstream]
    ERP[Legacy ERP<br/>Upstream]

    CS -->|Open Host Service + Published Language| OS
    ERP -->|Anti-Corruption Layer| OS
```

Каталог предоставляет открытый протокол и опубликованную схему. Возможность согласовать требования с каталогом сама по себе ещё не доказывает Customer/Supplier: важно, как команда поставщика учитывает их при планировании. Для ERP выбор ACL следует из необходимости перевести данные и статусы в модель заказов. [Eric Evans, Domain-Driven Design, гл. 14](https://fabiofumarola.github.io/nosql/readingMaterial/Evans03.pdf)

**Прагматичные рекомендации:**
- Зафиксируйте карту контекстов (`Context Map`) до начала разработки
- Выбирайте ACL, когда нужна собственная семантика. Conformist описывает решение потребителя принять модель поставщика, если она подходит и влиять на неё трудно.
- Минимизируйте `Shared Kernel` — он создаёт скрытые зависимости между командами
- Задокументируйте паттерн в ADR (Architecture Decision Record)

## Q38. (!) Как правильно проектировать Value Objects в Java?

```text
Условный Money в этой модели хранит неотрицательную сумму и обязательную валюту. Нормализация для всех поддерживаемых валют: 2 знака после запятой, HALF_UP. Отрицательный вход надо отклонить до округления.
Сложение разрешено только в одной валюте и не меняет операнды.
Проверить суммы: 10.005 RUB, -0.001 RUB, 0 RUB. Проверить пары: 10.005 RUB + 0.10 RUB и 10.005 RUB + 2.00 USD.
```

**Value Object (VO)** — объект, который определяется своими атрибутами, а не идентификатором. Он **неизменяем** по наблюдаемому состоянию, поэтому его можно безопасно передавать при условии, что компоненты также неизменяемы или защищены копированием. В Java `record` удобен для простого VO, но обычный класс тоже подходит. Выбор хранения не определяет доменную семантику.

**Признаки правильного Value Object:**
1. **Неизменяемость**: состояние не меняется после создания; изменяемые поля, включая коллекции, требуют защитных копий.
2. **Структурное равенство**: `equals/hashCode` по значениям -- два VO с одинаковыми полями равны.
3. **Самовалидация**: конструктор проверяет принятые доменные ограничения; для разных задач могут потребоваться разные типы значений.
4. **Выразительный API**: методы говорят на языке домена (`add`, `isGreaterThan`), а не на языке примитивов.

```java
// Java record — удобная основа для простого Value Object
public record Money(BigDecimal amount, Currency currency) {

    // Compact constructor = валидация
    public Money {
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(currency, "Currency cannot be null");
        if (amount.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Amount cannot be negative");
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public static Money of(BigDecimal amount, Currency currency) {
        return new Money(amount, currency);
    }

    public static Money zero(Currency currency) {
        return new Money(BigDecimal.ZERO, currency);
    }

    // Доменные методы возвращают новый VO (неизменяемость)
    public Money add(Money other) {
        if (!this.currency.equals(other.currency))
            throw new CurrencyMismatchException(this.currency, other.currency);
        return new Money(this.amount.add(other.amount), this.currency);
    }

    public Money multiply(int factor) {
        return new Money(this.amount.multiply(BigDecimal.valueOf(factor)), this.currency);
    }

    public boolean isGreaterThan(Money other) {
        if (!this.currency.equals(other.currency))
            throw new CurrencyMismatchException(this.currency, other.currency);
        return this.amount.compareTo(other.amount) > 0;
    }
    // equals/hashCode генерируются автоматически для record
}

// Типизированный идентификатор — тоже Value Object
public record OrderId(UUID value) {
    public OrderId { Objects.requireNonNull(value); }
    public static OrderId generate() { return new OrderId(UUID.randomUUID()); }
    public static OrderId of(String value) { return new OrderId(UUID.fromString(value)); }
}
```

В рамках заданных правил `10.005 RUB` становится `10.01 RUB`, `-0.001 RUB` отклоняется до округления, а ноль хранится как `0.00 RUB`. Сложение с `0.10 RUB` даёт `10.11 RUB`, смешение с `USD` отклоняется. Масштаб 2 здесь задан бизнес-контрактом примера. В другом домене правила масштаба и округления могут зависеть от валюты и операции.

**Использование в агрегате:**

```java
public class Order {
    private final OrderId id;           // типизированный ID
    private final CustomerId customerId;
    private Money totalAmount;           // Value Object для денег
    private Address shippingAddress;     // Value Object для адреса

    public Money calculateTotal() {
        return lines.stream()
            .map(l -> l.unitPrice().multiply(l.quantity()))
            .reduce(Money.zero(Currency.getInstance("RUB")), Money::add);
    }
}
```

**Вариант персистенции через отдельный JPA-тип:**

```java
@Embeddable
public class MoneyEmbeddable {
    @Column(name = "amount")   private BigDecimal amount;
    @Column(name = "currency") private String currency;
    // Преобразование в Money и обратно выполняет явный mapper
}
```

**Антипаттерны:**
- `Money` с сеттерами — VO должен быть immutable
- Использование `BigDecimal` вместо `Money` в сигнатурах методов — теряется выразительность
- Проверка валидности снаружи VO: `if (amount < 0) throw ...` в сервисе — логика должна быть в конструкторе VO

---

## See also

- [Микросервисы](microservices-interview.md) — DDD как один из ориентиров для границ микросервисов
- [Design Patterns](../design-patterns/design-patterns-interview.md) с примерами порождающих паттернов GoF и Strategy
- [Event-Driven паттерны](event-driven-patterns-interview.md) — доменные события, Outbox Pattern и событийная архитектура
- [Clean Architecture](clean-architecture-interview.md) — слоёная архитектура, изоляция домена, порты и адаптеры
- [CQRS и Event Sourcing](cqrs-event-sourcing-interview.md) — CQRS как надстройка над доменной моделью, Event Sourcing для агрегатов
- [Распределённые системы](distributed-systems-interview.md) — согласованность и транзакции между контекстами
- [Паттерны согласованности](consistency-patterns-interview.md) — eventual consistency в DDD, Saga Pattern
- [Паттерны отказоустойчивости](resilience-patterns-interview.md) — Circuit Breaker для Anti-Corruption Layer при межконтекстных вызовах
- [Архитектура баз данных](../databases/database-architecture-interview.md) — стратегии персистенции агрегатов: CRUD vs Event Sourcing

- [API Gateway](api-gateway-interview.md)
- [BFF Pattern](bff-pattern-interview.md)
- [Стратегии кэширования](caching-strategies-interview.md)
- [CAP-теорема](cap-theorem-interview.md)
- [Шпаргалка: Domain-Driven Design (DDD)](../../architecture/ddd.md) — теория
