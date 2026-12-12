---
title: "Вопросы на собеседовании: JMS и ActiveMQ"
description: "Спецификация JMS (queue/topic, типы сообщений, acknowledge, durable subscriptions, selectors), ActiveMQ Classic vs Artemis, Spring JMS и сравнение с Kafka"
tags:
  - interview
  - messaging
  - jms-activemq
type: "interview"
difficulty: "intermediate"
aliases:
  - "JMS и ActiveMQ interview"
  - "JMS и ActiveMQ собеседование"
  - "JMS и ActiveMQ вопросы"
related:
  - "[[jms-activemq]]"
updated: "2026-12-12"
---

# Вопросы на собеседовании: `JMS и ActiveMQ`

JMS (Java Message Service) — это стандартный vendor-neutral API для асинхронного обмена сообщениями в Java-приложениях, а ActiveMQ — одна из самых распространённых его реализаций (брокер). На собеседованиях эту пару спрашивают, чтобы проверить, понимаете ли вы модель queue/topic, гарантии доставки (acknowledge, transacted, persistence) и где JMS-брокер уместнее лог-ориентированной Kafka.

Дата последнего обновления: 2026-12-12

## Полезные ссылки

### Официальная документация

- [Jakarta Messaging Specification](https://jakarta.ee/specifications/messaging/) — официальная спецификация (бывш. JMS), `jakarta.jms`
- [Apache ActiveMQ Classic](https://activemq.apache.org/components/classic/) — документация классического брокера (OpenWire, KahaDB)
- [Apache ActiveMQ Artemis](https://activemq.apache.org/components/artemis/) — документация нового брокера (CORE, append-only journal)
- [Spring Framework: JMS](https://docs.spring.io/spring-framework/reference/integration/jms.html) — `JmsTemplate`, `@JmsListener`, контейнеры
- [Spring Boot: JMS](https://docs.spring.io/spring-boot/reference/messaging/jms.html) — авто-конфигурация ActiveMQ/Artemis
- [Baeldung: JMS и ActiveMQ](https://www.baeldung.com/spring-jms) — туториал

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**JMS как спецификация и базовая модель**
- [Q1. (!) Что такое JMS и почему его называют vendor-neutral API?](#q1--что-такое-jms-и-почему-его-называют-vendor-neutral-api)
- [Q2. В чём разница между `jakarta.jms` (JMS 3.0) и `javax.jms` (JMS 2.0)?](#q2-в-чём-разница-между-jakartajms-jms-30-и-javaxjms-jms-20)
- [Q3. (!) Queue (P2P) vs Topic (pub-sub): в чём принципиальная разница?](#q3--queue-p2p-vs-topic-pub-sub-в-чём-принципиальная-разница)
- [Q4. Какие объекты участвуют в JMS API: `ConnectionFactory`, `Connection`, `Session`, `Producer`, `Consumer`?](#q4-какие-объекты-участвуют-в-jms-api-connectionfactory-connection-session-producer-consumer)
- [Q5. Какие типы сообщений определяет JMS?](#q5-какие-типы-сообщений-определяет-jms)

**Гарантии доставки и подписки**
- [Q6. (!) Какие acknowledgement modes есть в JMS и чем они отличаются?](#q6--какие-acknowledgement-modes-есть-в-jms-и-чем-они-отличаются)
- [Q7. Что такое transacted session и чем она лучше `CLIENT_ACKNOWLEDGE`?](#q7-что-такое-transacted-session-и-чем-она-лучше-client_acknowledge)
- [Q8. Что такое durable subscription и зачем она нужна?](#q8-что-такое-durable-subscription-и-зачем-она-нужна)
- [Q9. Что такое message selectors и какой у них синтаксис?](#q9-что-такое-message-selectors-и-какой-у-них-синтаксис)
- [Q10. Как работают приоритеты, TTL и persistence (`PERSISTENT`/`NON_PERSISTENT`)?](#q10-как-работают-приоритеты-ttl-и-persistence-persistentnon_persistent)

**ActiveMQ как брокер**
- [Q11. (!) ActiveMQ Classic vs Artemis: в чём различия?](#q11--activemq-classic-vs-artemis-в-чём-различия)
- [Q12. Как устроены DLQ и redelivery в ActiveMQ?](#q12-как-устроены-dlq-и-redelivery-в-activemq)

**Spring JMS и интеграция**
- [Q13. (!) Как организован Spring JMS: `JmsTemplate`, `@JmsListener`, контейнеры?](#q13--как-организован-spring-jms-jmstemplate-jmslistener-контейнеры)
- [Q14. Как реализовать request-reply поверх JMS?](#q14-как-реализовать-request-reply-поверх-jms)

**Выбор технологии**
- [Q15. (!) JMS-брокер vs Kafka: когда что выбирать?](#q15--jms-брокер-vs-kafka-когда-что-выбирать)
- [Q16. Какие типичные подвохи и антипаттерны при работе с JMS?](#q16-какие-типичные-подвохи-и-антипаттерны-при-работе-с-jms)

## Q1. (!) Что такое JMS и почему его называют vendor-neutral API?

JMS (Java Message Service) — это **стандартный API**, а не брокер. Он описывает интерфейсы (`ConnectionFactory`, `Session`, `MessageProducer`, `Message` и т.д.), через которые Java-приложение отправляет и принимает сообщения, не привязываясь к конкретной реализации брокера.

Суть «vendor-neutral»: код пишется против интерфейсов `jakarta.jms.*`, а конкретный брокер (ActiveMQ, IBM MQ, Artemis, Solace) подключается как зависимость и реализует эти интерфейсы. Смена брокера в идеале сводится к замене `ConnectionFactory` и конфигурации, без переписывания бизнес-логики.

```java
// Код не зависит от того, какой брокер за ConnectionFactory
ConnectionFactory factory = /* ActiveMQ, IBM MQ, Artemis... */;
try (JMSContext ctx = factory.createContext()) {
    Queue queue = ctx.createQueue("orders");
    ctx.createProducer().send(queue, "order-42");
}
```

JMS задаёт интерфейсы Java-клиента. Сетевой обмен требует совместимого протокола у клиента и брокера. Например, поддержка AMQP 1.0 обеими сторонами может обеспечить соединение. Отдельно проверяют представление заголовков, типы сообщений и доступные операции.

При смене провайдера сохраняются вызовы стандартного API. Фабрику соединений, параметры адресов и расширения брокера проверяют при миграции.

## Q2. В чём разница между `jakarta.jms` (JMS 3.0) и `javax.jms` (JMS 2.0)?

Это **в первую очередь смена namespace из-за перехода Java EE → Jakarta EE**, а не функциональный скачок. Oracle сохранил права на бренд `javax`, поэтому при передаче спецификации в Eclipse Foundation все пакеты переименовали в `jakarta`.

| Аспект | JMS 2.0 (`javax.jms`) | Jakarta Messaging 3.0 (`jakarta.jms`) |
|--------|----------------------|----------------------------------------|
| Пакет | `javax.jms.*` | `jakarta.jms.*` |
| API/семантика | — | функционально эквивалентна 2.0 |
| Связка | старый Java EE / Spring Boot 2.x | Jakarta EE 9+ / Spring Boot 3.x |
| Артефакт | `javax.jms:javax.jms-api` | `jakarta.jms:jakarta.jms-api` (актуальная — 3.1.0) |

Jakarta Messaging 3.0 перенесла API в пакет jakarta.jms. Типы двух пространств имён несовместимы при компиляции и выполнении. На странице спецификации текущим завершённым выпуском указан 3.1. [Выпуски Jakarta Messaging](https://jakarta.ee/specifications/messaging/).

При миграции обнови импорты и подбери клиент провайдера и версию Spring для одного пространства имён. Например, фабрику типа javax.jms.ConnectionFactory нельзя передать компоненту, ожидающему jakarta.jms.ConnectionFactory. JMSContext, shared subscriptions и delivery delay появились ещё в JMS 2.0.

**Вывод:** `javax → jakarta` — это переименование под Jakarta EE; реальная функциональная веха («новый» простой API) появилась ещё в JMS 2.0.

## Q3. (!) Queue (P2P) vs Topic (pub-sub): в чём принципиальная разница?

JMS поддерживает две модели доставки (домена):

- **Queue (Point-to-Point)**. Потребители делят работу. Неподтверждённое сообщение после сбоя может получить другой экземпляр. TTL ограничивает срок ожидания.
- **Topic (Publish-Subscribe)**. Каждая подходящая подписка получает собственную копию. Несколько потребителей одной shared subscription делят эту копию между собой.

```mermaid
flowchart LR
    subgraph Queue["Queue (P2P)"]
        P1[Producer] --> Q[(orders)]
        Q --> C1[Consumer A]
        Q -.не получит.-> C2[Consumer B]
    end
    subgraph Topic["Topic (pub-sub)"]
        P2[Publisher] --> T((prices))
        T --> S1[Subscriber A]
        T --> S2[Subscriber B]
    end
```

| Критерий | Queue (P2P) | Topic (pub-sub) |
|----------|-------------|------------------|
| Доставка | одному консьюмеру | каждой подходящей подписке |
| Несколько консьюмеров | делят нагрузку | независимые подписки получают копии |
| Сообщение без получателя | ждёт в очереди | теряется (если подписка не durable) |
| Типовой кейс | задачи, команды, work queue | события, нотификации, broadcast |

Подвох: на пустом topic без активных подписчиков сообщения **просто теряются**. Чтобы топик «накапливал» сообщения для отключённого подписчика, нужна durable subscription (см. Q8).

Например, три экземпляра службы выставления счетов могут делить одну очередь. Для независимого аудита всех тех же событий потребуется отдельный маршрут или подписка.

## Q4. Какие объекты участвуют в JMS API: `ConnectionFactory`, `Connection`, `Session`, `Producer`, `Consumer`?

Классический (до JMS 2.0) набор объектов выстраивается иерархией: тяжёлые/общие — выше, лёгкие/частые — ниже.

- **`ConnectionFactory`** — фабрика соединений, обычно берётся из JNDI или конфигурируется как бин. Thread-safe, создаётся один раз.
- **`Connection`** представляет соединение с провайдером и допускает совместное использование. У нового соединения доставка входящих сообщений остановлена до `start()`. Отправлять можно до старта.
- **`Session`** — единица работы для отправки/приёма; задаёт acknowledge mode и транзакционность. **Не thread-safe** — один `Session` на поток.
- **`MessageProducer` и `MessageConsumer`** создаются через сессию. Потребитель читает из заданного destination. Producer можно создать с адресом либо передать null и выбирать destination в каждом send.

```java
ConnectionFactory factory = new ActiveMQConnectionFactory("tcp://localhost:61616");
Connection connection = factory.createConnection();
connection.start();                               // важно: иначе consumer молчит
Session session = connection.createSession(false, Session.AUTO_ACKNOWLEDGE);
Queue queue = session.createQueue("orders");
MessageProducer producer = session.createProducer(queue);
producer.send(session.createTextMessage("order-42"));
```

В JMS 2.0 всё упрощается до `JMSContext` (объединяет `Connection` + `Session`) и `JMSProducer`/`JMSConsumer`, что заметно сокращает boilerplate.

**Вывод:** запоминаем правила thread-safety (`ConnectionFactory`/`Connection` — да, `Session` — нет) и про обязательный `connection.start()` на стороне приёма.

## Q5. Какие типы сообщений определяет JMS?

JMS определяет базовый `Message` (только заголовки + свойства, без тела) и **пять подтипов** по типу payload:

| Тип | Тело | Когда использовать |
|-----|------|--------------------|
| `TextMessage` | `String` | текст, JSON, XML — самый частый выбор |
| `ObjectMessage` | сериализуемый Java-объект | обмен внутри одной экосистемы Java |
| `BytesMessage` | сырой `byte[]` | бинарные данные, интеграция с внешним форматом |
| `MapMessage` | пары имя-значение (`String` → примитив) | структурированные поля без общего класса |
| `StreamMessage` | поток примитивов по порядку | последовательное чтение типизированных значений |

`StreamMessage` похож на `BytesMessage`, но дополнительно хранит порядок и типы записанных примитивов (читается строго по порядку и типам). `MapMessage` — доступ по имени, порядок записей не определён.

Подвох — `ObjectMessage`: он завязан на Java-сериализацию, требует наличия одинаковых классов на обеих сторонах и потенциально опасен (десериализация недоверенного payload). На практике предпочитают `TextMessage` с JSON/XML — это переносимо между языками и безопаснее.

Для межсервисного JSON-контракта подходит TextMessage. Для схемы в бинарном формате подходит BytesMessage. Выбор зависит от кодировки и совместимости получателей.

## Q6. (!) Какие acknowledgement modes есть в JMS и чем они отличаются?

В обычном Java-клиенте режим нетранзакционной сессии определяет момент подтверждения доставки.

- **AUTO_ACKNOWLEDGE**. При синхронном чтении подтверждение связано с успешным возвратом из `receive()`. Если процесс упал в следующей строке при записи результата, нельзя рассчитывать на повторную доставку. Если провайдер сам вызывает зарегистрированный `MessageListener`, момент подтверждения наступает при успешном возврате из `onMessage()`.
- **CLIENT_ACKNOWLEDGE**. Вызов `acknowledge()` подтверждает все уже полученные сообщения этой сессии, в том числе от других её потребителей. Если одной сессией прочитаны A и B, вызов на A подтвердит также B. Заканчивайте обработку всей полученной группы до подтверждения.
- **DUPS_OK_ACKNOWLEDGE**. Провайдер может отложить подтверждение, чтобы сократить накладные расходы. При восстановлении возможны повторные доставки. Для начисления по событию используйте устойчивый идентификатор и уникальное ограничение в базе.

В этом примере сессия последовательно обрабатывает по одному сообщению. Сбой между записью и подтверждением допускает повтор, поэтому запись должна быть идемпотентной.

```java
try (Session session = connection.createSession(Session.CLIENT_ACKNOWLEDGE);
     MessageConsumer consumer = session.createConsumer(orders)) {
    Message order = consumer.receive(5000);
    if (order != null) {
        saveOrderOnce(order);
        order.acknowledge();
    }
}
```

Контейнер Spring может сам вызвать `receive()` и затем передать результат вашему методу. Для такого случая см. Q13. [Контракт Session](https://jakarta.ee/specifications/messaging/3.1/apidocs/jakarta.messaging/jakarta/jms/session).

## Q7. Что такое transacted session и чем она лучше `CLIENT_ACKNOWLEDGE`?

В локальной транзакции `Session` приём и отправка через эту сессию образуют одну операцию. Например, сервис переносит заказ из очереди входящих сообщений в очередь проверенных. Оба участника примера созданы на одной сессии, соединение уже запущено.

```java
try (Session session = connection.createSession(Session.SESSION_TRANSACTED);
     MessageConsumer input = session.createConsumer(incoming);
     MessageProducer output = session.createProducer(validated)) {
    try {
        Message order = input.receive(5000);
        if (order != null) {
            output.send(session.createTextMessage(validate(order)));
        }
        session.commit();
    } catch (JMSException | RuntimeException e) {
        session.rollback();
        throw e;
    }
}
```

При commit брокер подтверждает вход и делает выходное сообщение доступным. При rollback выходная отправка отменяется, а входное сообщение подлежит повторной доставке. В режиме CLIENT_ACKNOWLEDGE отправка и последующее подтверждение входа совершаются отдельно. Падение между ними может дать два ответа на один заказ.

Изменение в обычной JDBC-транзакции останется в БД после отката JMS. Для атомарной фиксации двух ресурсов нужны поддержка XA у обоих и координатор транзакций. Другой вариант для потребителя состоит в записи eventId и бизнес-изменения в одной транзакции БД с последующим подтверждением JMS. Повтор того же eventId должен пропускать уже выполненное изменение. [Транзакции Jakarta Messaging](https://jakarta.ee/specifications/messaging/3.1/jakarta-messaging-spec-3.1.html).

## Q8. Что такое durable subscription и зачем она нужна?

Долговечная подписка хранит подходящие публикации после регистрации, в том числе пока у неё нет активного потребителя. При возвращении приложение открывает ту же подписку. События до её создания и сообщения с истёкшим TTL в накопленный поток не входят.

Для обычной unshared durable subscription задай стабильные client ID и имя подписки. Пример предполагает новое соединение, которому фабрика ещё не назначила client ID.

```java
connection.setClientID("billing");
try (Session session = connection.createSession(Session.AUTO_ACKNOWLEDGE);
     MessageConsumer prices = session.createDurableConsumer(topic, "prices")) {
    connection.start();
    Message update = prices.receive(5000);
    // Обработать update, если оно получено.
}
```

Закрытие потребителя оставляет подписку. Когда приложению больше не нужны сообщения, закрой всех её потребителей, заверши незакрытые транзакции и подтверждения, затем вызови `unsubscribe("prices")` из сессии с той же идентичностью подписчика. Это удалит накопленные сообщения этой подписки.

Unshared разрешает одного активного потребителя. В shared durable subscription несколько экземпляров делят поток одной подписки, и client ID может отсутствовать. Двум сервисам, которым нужна своя копия каждой публикации, создай две подписки. [Подписки Jakarta Messaging](https://jakarta.ee/specifications/messaging/3.1/jakarta-messaging-spec-3.1.html).

## Q9. Что такое message selectors и какой у них синтаксис?

Message selector — это **серверный фильтр**, заданный строкой при создании консьюмера. Брокер доставляет подписчику только те сообщения, чьи заголовки/свойства удовлетворяют выражению. Фильтрация на стороне брокера экономит сеть и CPU клиента.

Синтаксис — подмножество условных выражений **SQL92**: операторы сравнения, `AND/OR/NOT`, `BETWEEN`, `IN`, `LIKE`, `IS NULL`.

```java
// Только сообщения с приоритетом > 4 и типом 'urgent'
String selector = "JMSPriority > 4 AND type = 'urgent' AND region IN ('eu','us')";
MessageConsumer consumer = session.createConsumer(queue, selector);
```

Селектор работает по **JMS-заголовкам** (`JMSPriority`, `JMSType`, `JMSCorrelationID` и т.д.) и **свойствам сообщения** (произвольные `setStringProperty`/`setIntProperty`), но **не по телу** сообщения. Поэтому всё, по чему хотите фильтровать, нужно класть в свойства при отправке.

Подвохи:
- Сложные селекторы на больших очередях дают нагрузку на брокер — он перебирает сообщения.
- Сообщения, не подошедшие ни под один селектор на queue, остаются лежать в очереди и могут её забивать.

**Итог:** селекторы — это SQL92-фильтр по заголовкам/свойствам (не по телу), удобный для маршрутизации, но требующий аккуратности по производительности.

## Q10. Как работают приоритеты, TTL и persistence (`PERSISTENT`/`NON_PERSISTENT`)?

Это три ключевых параметра доставки, задаваемых при отправке (на `producer` или в перегрузке `send`).

- **Приоритет** — целое `0..9` (0 — низший, 9 — высший), по умолчанию 4. Брокер **может** доставлять более приоритетные раньше, но строгая упорядоченность по приоритету не гарантируется спецификацией — это «best effort».
- **TTL (time-to-live)** — время жизни в миллисекундах. По истечении сообщение становится «протухшим» (expired) и обычно уходит в специальную очередь (`ActiveMQ.DLQ` / expiry-destination) или отбрасывается. `0` означает «бессрочно».
- **Delivery mode**:
  - `PERSISTENT` задаёт гарантию сохранения при сбое провайдера в рамках требований спецификации. Конкретный механизм хранения и момент записи определяет реализация.
  - `NON_PERSISTENT` допускает потерю при сбое провайдера. Этот режим не запрещает брокеру временно записать данные на диск.

```java
producer.send(
    message,
    DeliveryMode.PERSISTENT,   // или NON_PERSISTENT
    7,                          // приоритет
    60_000L                     // TTL = 60 секунд
);
```

Подвох: `PERSISTENT` сам по себе **не гарантирует** end-to-end надёжность, если консьюмер использует `AUTO_ACKNOWLEDGE` и падает в обработке — для надёжности persistence сочетают с transacted/`CLIENT_ACKNOWLEDGE` и DLQ.

**Вывод:** приоритет — подсказка брокеру, TTL — срок годности, persistence — про переживание рестарта брокера; надёжность достигается их комбинацией с ack-стратегией.

## Q11. (!) ActiveMQ Classic vs Artemis: в чём различия?

У ActiveMQ Classic и Apache Artemis разные кодовые базы. Для миграции отдельно проверяют клиентский API, сетевой протокол, адреса и политики доставки.

| Что сравнить | ActiveMQ Classic | Apache Artemis |
|-------------|------------------|----------------|
| Клиенты | OpenWire у классического клиента | CORE у клиента Artemis, также поддерживается OpenWire |
| Хранение | В распространённых конфигурациях используется KahaDB | Файловый журнал или JDBC-хранилище |
| Адресация | Очереди и топики, политики по destination | Сообщения направляются на address и маршрутизируются в привязанные очереди |
| Настройки повторов | У OpenWire-клиента есть RedeliveryPolicy | Политика задаётся через address settings |

При переходе на Jakarta проверяй поддержку нужных методов в конкретной версии клиента Classic. Доступность интерфейса при компиляции сама по себе не доказывает поддержку shared consumers или асинхронной отправки. [Таблица поддержки ActiveMQ Classic](https://activemq.apache.org/components/classic/documentation/jms2).

Например, для рабочей очереди Artemis используют anycast, для независимых подписок топика используют multicast. Перед переносом сравни поведение при отключении подписчика, повторной доставке и истечении TTL. Производительность сравнивай на одинаковом размере сообщений, режиме сохранения и числе потребителей. [Адресная модель Artemis](https://artemis.apache.org/components/artemis/documentation/latest/address-model.html).

## Q12. Как устроены DLQ и redelivery в ActiveMQ?

У ActiveMQ Classic с OpenWire-клиентом rollback локальной сессии делает сообщение доступным для повтора. Клиент применяет RedeliveryPolicy. После исчерпания разрешённых повторов он отправляет брокеру poison ACK. Брокер применяет свою dead-letter strategy. По умолчанию для подходящих сообщений используется ActiveMQ.DLQ. [Повторы и DLQ Classic](https://activemq.apache.org/components/classic/documentation/message-redelivery-and-dlq-handling).

Параметры `RedeliveryPolicy` (ActiveMQ Classic):

- `maximumRedeliveries` — сколько раз повторять (по умолчанию 6); после превышения → poison ACK → DLQ.
- `initialRedeliveryDelay` — задержка перед первым повтором.
- `useExponentialBackOff` + `backOffMultiplier` — экспоненциальный рост задержки. Например, при multiplier=3: 1с, 3с, 9с…
- `maximumRedeliveryDelay` — потолок задержки (важно при backoff).

```java
RedeliveryPolicy policy = connection.getRedeliveryPolicy();
policy.setMaximumRedeliveries(5);
policy.setInitialRedeliveryDelay(1000);
policy.setUseExponentialBackOff(true);
policy.setBackOffMultiplier(2);
policy.setMaximumRedeliveryDelay(5 * 60_000); // потолок 5 минут
```

Подвохи:
- `maximumRedeliveries = -1` (бесконечно) **без задержки** создаёт tight loop — CPU 100% и блокировка остальных сообщений. Если нужны бесконечные ретраи — обязательно с backoff и `maximumRedeliveryDelay`.
- Без `maximumRedeliveryDelay` экспоненциальный backoff может разогнаться до часов — обычно ограничивают 5–10 минутами.
- Сообщения в DLQ надо **мониторить и разбирать** — иначе они копятся незаметно.

В Artemis проверь `max-delivery-attempts`, `redelivery-delay` и `dead-letter-address` у исходного адреса. Для разбора нужна очередь, привязанная к dead-letter address. Если адрес для сбойных сообщений не задан, по достижении предела брокер удалит сообщение. [Повторная доставка Artemis](https://artemis.apache.org/components/artemis/documentation/latest/undelivered-messages.html).

## Q13. (!) Как организован Spring JMS: `JmsTemplate`, `@JmsListener`, контейнеры?

Spring прячет JMS-boilerplate за несколькими абстракциями.

- **`JmsTemplate`** — синхронная отправка/приём по аналогии с `JdbcTemplate`. Метод `convertAndSend()` сериализует объект через `MessageConverter` (по умолчанию — `SimpleMessageConverter`; часто подключают JSON через `MappingJackson2MessageConverter`).
- **`@JmsListener`** — единственная аннотация, превращающая метод бина в JMS-эндпоинт (асинхронный приём). Включается через `@EnableJms`.
- **`DefaultMessageListenerContainer` (DMLC)** — стандартный контейнер слушателей: управляет пулом потоков, конкурентностью (`concurrency`), транзакциями и восстановлением соединения.
- **`DefaultJmsListenerContainerFactory`** — фабрика контейнеров, которую использует `@JmsListener`.

```java
@Configuration
@EnableJms
class JmsConfig {
    @Bean
    DefaultJmsListenerContainerFactory jmsListenerContainerFactory(ConnectionFactory cf) {
        var factory = new DefaultJmsListenerContainerFactory();
        factory.setConnectionFactory(cf);
        factory.setSessionTransacted(true);
        factory.setConcurrency("3-10");          // от 3 до 10 параллельных консьюмеров
        return factory;
    }
}

@Component
class OrderListener {
    @JmsListener(destination = "orders", selector = "type = 'urgent'")
    public void onOrder(String body) {
        // обработка
    }
}
```

В примере включена локальная JMS-транзакция. Если метод выбросит исключение, контейнер откатит получение. Если перехватить исключение и успешно вернуть управление, контейнер может подтвердить сообщение. У вручную созданного DMLC в AUTO_ACKNOWLEDGE подтверждение происходит до вызова метода слушателя. [Режимы подтверждения Spring JMS](https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/jms/listener/AbstractMessageListenerContainer.html).

В Spring Boot многое авто-конфигурируется: при наличии ActiveMQ/Artemis на classpath поднимается `ConnectionFactory`, `JmsTemplate` и `DefaultJmsListenerContainerFactory`. Если объявить бины `MessageConverter`, `DestinationResolver` или `ExceptionListener` — Boot подхватит их автоматически.

**Итог:** `JmsTemplate` — отправка, `@JmsListener` + DMLC — приём; конкурентность и транзакции настраиваются на фабрике контейнеров, а Spring Boot минимизирует ручную конфигурацию.

## Q14. Как реализовать request-reply поверх JMS?

JMS асинхронен по природе, но паттерн request-reply (синхронный «запрос-ответ») реализуется через два заголовка: **`JMSReplyTo`** и **`JMSCorrelationID`**.

Канонический рецепт (рекомендованный ActiveMQ):

1. Клиент при старте создаёт **временную очередь** (`TemporaryQueue`) и консьюмера на неё. Временная очередь живёт, пока живо `Connection`.
2. В запрос клиент кладёт `JMSReplyTo = временная очередь` и уникальный `JMSCorrelationID`.
3. Сервис («replier») обрабатывает запрос и шлёт ответ в очередь из `JMSReplyTo`, копируя тот же `JMSCorrelationID`.
4. Клиент по `JMSCorrelationID` сопоставляет ответ с конкретным запросом (используя селектор).

```mermaid
sequenceDiagram
    participant C as Client
    participant Q as request-queue
    participant S as Service
    participant T as TemporaryQueue (reply)
    C->>T: createTemporaryQueue()
    C->>Q: send(req, JMSReplyTo=T, correlationID=42)
    S->>Q: receive()
    S->>T: send(reply, correlationID=42)
    C->>T: receive(selector "JMSCorrelationID='42'")
```

```java
TemporaryQueue replyTo = session.createTemporaryQueue();
TextMessage request = session.createTextMessage("get-price");
request.setJMSReplyTo(replyTo);
String corrId = UUID.randomUUID().toString();
request.setJMSCorrelationID(corrId);
producer.send(requestQueue, request);

MessageConsumer replyConsumer =
    session.createConsumer(replyTo, "JMSCorrelationID = '" + corrId + "'");
Message reply = replyConsumer.receive(5000); // ждём ответ с таймаутом
```

Подвохи: одна `TemporaryQueue` на клиента (а не на запрос) — переиспользуем; обязательно ставить **таймаут** на `receive`, чтобы не зависнуть навсегда. В Spring это инкапсулировано в `JmsTemplate.sendAndReceive(...)` и `JmsMessagingTemplate.convertSendAndReceive(...)`.

**Вывод:** request-reply = временная очередь в `JMSReplyTo` + `JMSCorrelationID` для сопоставления; всегда с таймаутом, чтобы не повиснуть.

## Q15. (!) JMS-брокер vs Kafka: когда что выбирать?

Главное концептуальное различие: **JMS-брокер удаляет сообщение после подтверждения (broker-centric ack)**, а **Kafka — это append-only лог, где сообщения хранятся заданное время и читаются по offset (consumer-centric)**.

| Критерий | JMS-брокер (ActiveMQ) | Kafka |
|----------|------------------------|-------|
| Модель хранения | очередь/тема; сообщение живёт до обработки | distributed log; хранится по retention |
| Отслеживание прогресса | брокер знает, что доставлено | группа обычно фиксирует offsets в Kafka |
| Replay сообщений | не предусмотрен (сообщение исчезает) | штатный (перемотал offset — перечитал) |
| Доставка | один консьюмер забирает (queue) | партиции, много consumer groups |
| Селекторы/фильтры | да (SQL92 на брокере) | нет (фильтрует консьюмер) |
| Масштаб throughput | хорош, но требует тюнинга | заточен под очень высокий поток |
| Транзакции/приоритеты/TTL | богатый набор из коробки | проще, без приоритетов сообщений |
| Типовой кейс | enterprise messaging, команды, транзакционные системы | event streaming, лог-агрегация, real-time |

Когда **JMS-брокер**:
- Нужны строгие гарантии доставки, транзакции, приоритеты, TTL, селекторы.
- Классический enterprise integration, очереди задач, request-reply, умеренный объём.

Когда **Kafka**:
- Высокий поток данных, event-driven архитектура, потоковая обработка.
- Нужен replay, несколько независимых потребителей одного потока, горизонтальное масштабирование.

Подвох: «Kafka вместо MQ всегда» — антипаттерн. Для очереди команд с приоритетами, TTL и серверной фильтрацией JMS-брокер проще и выразительнее; Kafka не имеет приоритетов сообщений и серверных селекторов.

**Итог:** JMS — «сообщение исчезает после обработки, богатые гарантии»; Kafka — «лог с replay и масштабом». Выбор по тому, нужны ли replay/streaming/масштаб или транзакции/приоритеты/фильтрация.

## Q16. Какие типичные подвохи и антипаттерны при работе с JMS?

Подборка граблей, которые любят спрашивать на senior-собеседовании:

- **Забыли `connection.start()`** — продюсер работает, а консьюмер «молча» ничего не получает (соединение по умолчанию stopped).
- **Шарят `Session` между потоками** — `Session`, `MessageProducer`, `MessageConsumer` **не thread-safe**. Нужен пул соединений (`PooledConnectionFactory`/`CachingConnectionFactory`) или сессия-на-поток.
- **Создают `Connection`/`Session` на каждое сообщение** — это дорого; без кэширования убивает throughput. В Spring используют `CachingConnectionFactory`.
- **Сбой между подтверждением и обработкой.** При синхронном receive в AUTO_ACKNOWLEDGE приложение может упасть после получения, но до записи результата. В локальной JMS-транзакции подтверждение можно отложить до commit, а повторную запись в БД нужно исключать отдельно.
- **`ObjectMessage`** — tight coupling по классам и риск небезопасной десериализации; предпочитают `TextMessage` + JSON.
- **Бесконечные ретраи без backoff** (`maximumRedeliveries=-1`, нулевая задержка) — tight loop, 100% CPU, блокировка очереди.
- **Забытые durable-подписки** — копят сообщения и раздувают хранилище; неиспользуемые надо `unsubscribe()`.
- **Не мониторят DLQ** — «ядовитые» сообщения накапливаются молча.
- **Тяжёлые селекторы на больших очередях** — нагрузка на брокер; фильтрация не бесплатна.
- **Ожидание строгого FIFO при нескольких консьюмерах** — competing consumers нарушают порядок; для строгого порядка нужен один консьюмер или message groups.

**Вывод:** большинство проблем — про lifecycle/thread-safety объектов, правильную ack-стратегию с DLQ и осознанный выбор типа сообщения; держите эти грабли в голове на проде.

---

## See also

- [Apache Kafka](kafka-interview.md) — лог-ориентированный брокер: партиции, offset, replay, consumer groups (контраст с JMS-моделью)
- [RabbitMQ](rabbitmq-interview.md) — AMQP-брокер с exchange/routing key; альтернативная модель маршрутизации сообщений
- [Сравнение брокеров сообщений](message-brokers-comparison-interview.md) — обзорное сравнение Kafka/RabbitMQ/ActiveMQ/SQS и критерии выбора
- [AWS SQS и SNS](aws-sqs-sns-interview.md) — managed-очереди и pub-sub в облаке как альтернатива self-hosted ActiveMQ
- [Spring Messaging](../frameworks/spring/spring-messaging-interview.md) — абстракции Spring для обмена сообщениями, `@JmsListener`, конвертеры
- [Event-driven паттерны](../architecture/event-driven-patterns-interview.md) — архитектурный контекст: события, очереди и пабсаб в распределённых системах
- [Apache Camel](apache-camel-interview.md) — интеграционный фреймворк поверх JMS и других транспортов (EIP-паттерны)
