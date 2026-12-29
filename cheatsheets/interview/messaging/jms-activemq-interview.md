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

> [!quiz-input]
> ```java
> // Java SE. Сборка A использует Jakarta-клиент Artemis 2.42.0.
> // Сборка B использует Jakarta-клиент ActiveMQ Classic 6.x.
> // В обеих сборках factory передаётся этим же методом.
> void publish(jakarta.jms.ConnectionFactory factory) {
>     try (var context = factory.createContext()) {
>         var queue = context.createQueue("orders");
>         var message = context.createTextMessage("order-42");
>         context.createProducer().send(queue, message);
>     }
> }
> ```

JMS (Java Message Service) — это **стандартный API**, а не брокер. Он описывает интерфейсы (`ConnectionFactory`, `Session`, `MessageProducer`, `Message` и т.д.), через которые Java-приложение отправляет и принимает сообщения, не привязываясь к конкретной реализации брокера.

Суть «vendor-neutral»: код пишется против интерфейсов `jakarta.jms.*`, а конкретный брокер (ActiveMQ, IBM MQ, Artemis, Solace) подключается как зависимость и реализует эти интерфейсы. Смена брокера в идеале сводится к замене `ConnectionFactory` и конфигурации, без переписывания бизнес-логики.

```java
void publish(jakarta.jms.ConnectionFactory factory) {
    try (var context = factory.createContext()) {
        var queue = context.createQueue("orders");
        var message = context.createTextMessage("order-42");
        context.createProducer().send(queue, message);
    }
}
```

JMS задаёт интерфейсы Java-клиента. Сетевой обмен требует совместимого протокола у клиента и брокера. Например, поддержка AMQP 1.0 обеими сторонами может обеспечить соединение. Отдельно проверяют представление заголовков, типы сообщений и доступные операции.

При смене провайдера сохраняются вызовы стандартного API. Фабрику соединений, параметры адресов и расширения брокера проверяют при миграции.

## Q2. В чём разница между `jakarta.jms` (JMS 3.0) и `javax.jms` (JMS 2.0)?

> [!quiz-input]
> ```text
> Spring Boot 3, код использует jakarta.jms.
> JmsTemplate ожидает jakarta.jms.ConnectionFactory.
> Старая клиентская библиотека возвращает javax.jms.ConnectionFactory.
> Нужно сохранить отправку через Spring JMS после миграции.
> ```

Jakarta Messaging 3.0 перенесла JMS API из `javax.jms` в `jakarta.jms` при переходе на Jakarta EE 9.

| Аспект | JMS 2.0 (`javax.jms`) | Jakarta Messaging 3.0 (`jakarta.jms`) |
|--------|----------------------|----------------------------------------|
| Пакет | `javax.jms.*` | `jakarta.jms.*` |
| API/семантика | — | функционально эквивалентна 2.0 |
| Связка | старый Java EE / Spring Boot 2.x | Jakarta EE 9+ / Spring Boot 3.x |
| Артефакт | `javax.jms:javax.jms-api` | `jakarta.jms:jakarta.jms-api` (актуальная — 3.1.0) |

Типы двух пространств имён несовместимы при компиляции и выполнении. На странице спецификации текущим завершённым выпуском указан 3.1. [Выпуски Jakarta Messaging](https://jakarta.ee/specifications/messaging/).

При миграции обнови импорты и подбери клиент провайдера и версию Spring для одного пространства имён. Например, фабрику типа javax.jms.ConnectionFactory нельзя передать компоненту, ожидающему jakarta.jms.ConnectionFactory. JMSContext, shared subscriptions и delivery delay появились ещё в JMS 2.0.

Для подключения к удалённому ActiveMQ Classic ветка 5.18.1+ предлагает отдельный клиент `activemq-client-jakarta`. Его не смешивают с клиентом `javax.jms` и не используют для embedded/VM в той же JVM с брокером 5.x. В Classic 6.x артефакт `activemq-client` уже использует Jakarta API. Проверяйте реализацию нужных методов для выбранной версии. [Матрица ActiveMQ Classic](https://activemq.apache.org/components/classic/documentation/jms2).

## Q3. (!) Queue (P2P) vs Topic (pub-sub): в чём принципиальная разница?

> [!quiz-input]
> ```text
> Artemis 2.42.0 с Jakarta-клиентом поддерживает shared subscriptions.
> Billing A и Billing B выполняют одну работу. В рамках одной попытки заказ должен обрабатывать только один из них.
> Аудит выполняет отдельную работу и должен получать свою копию каждого события.
> При сбое обработка может повториться. Все три consumer подключены.
> ```

JMS поддерживает две модели доставки (домена):

- **Queue (Point-to-Point)**. Потребители делят работу. Неподтверждённое сообщение после сбоя может получить другой экземпляр. TTL ограничивает срок ожидания.
- **Topic (Publish-Subscribe)**. Каждая подходящая подписка получает собственную копию. Несколько потребителей одной shared subscription делят эту копию между собой.

```mermaid
flowchart LR
    subgraph Queue["Queue (P2P)"]
        P1[Producer] --> Q[(orders)]
        Q -->|"Первая попытка"| C1[Consumer A]
        Q -.->|"Возможный повтор после отката"| C2[Consumer B]
    end
    subgraph Topic["Topic (pub-sub)"]
        P2[Publisher] --> T((prices))
        T --> SB["Одна shared subscription биллинга"]
        SB -->|"Одна попытка у одного из двух"| S1["Billing A или Billing B"]
        T --> S2["Независимая подписка аудита"]
    end
```

| Критерий | Queue (P2P) | Topic (pub-sub) |
|----------|-------------|------------------|
| Доставка | одному консьюмеру | каждой подходящей подписке |
| Несколько консьюмеров | делят нагрузку | независимые подписки получают копии |
| Временно нет потребителя | ждёт в очереди в пределах срока жизни | подходящая копия `PERSISTENT` ждёт в зарегистрированной durable subscription до истечения TTL (см. Q8) |
| Типовой кейс | задачи, команды, work queue | события, нотификации, broadcast |

Если к моменту публикации нет подходящей зарегистрированной подписки, в обычной модели JMS у будущего подписчика нет копии этой публикации. Durable subscription позволяет сохранить подходящие публикации во время отключения потребителя при условиях Q8.

При одной публикации две реплики биллинга делят одну shared subscription, а аудит получает отдельную копию по своей подписке. Поддержка конкретного API shared subscription зависит от провайдера. Для примера выбран Artemis 2.42.0 с Jakarta-клиентом.

## Q4. Какие объекты участвуют в JMS API: `ConnectionFactory`, `Connection`, `Session`, `Producer`, `Consumer`?

> [!quiz-input]
> ```text
> Java SE, Jakarta Messaging 3.1, без web/EJB-контейнера.
> Есть один общий Connection и потоки A и B. Они работают параллельно.
> A должен фиксировать свою отправку независимо от rollback отправки B.
> Нужно выбрать, как разместить Session и producer.
> ```

Классический (до JMS 2.0) набор объектов выстраивается иерархией: тяжёлые/общие — выше, лёгкие/частые — ниже.

- **`ConnectionFactory`** — фабрика соединений, обычно берётся из JNDI или конфигурируется как бин. Thread-safe, создаётся один раз.
- **`Connection`** представляет соединение с провайдером и допускает совместное использование. У нового соединения доставка входящих сообщений остановлена до `start()`. Отправлять можно до старта.
- **`Session`** — единица работы для отправки/приёма; задаёт acknowledge mode и транзакционность. **Не thread-safe** — один `Session` на поток.
- **`MessageProducer` и `MessageConsumer`** создаются через сессию. Потребитель читает из заданного destination. Producer можно создать с адресом либо передать null и выбирать destination в каждом send.

В Java SE можно дать двум Java-потокам одно соединение, а каждому потоку свою сессию и свои producer/consumer. Тогда `commit()` первой сессии не фиксирует работу второй. Контейнер Jakarta EE web/EJB ограничивает число активных Session на одном Connection; правила Java SE туда не переносятся.

```java
// Каждый worker вызывает метод отдельно. Общий Connection закрывает владелец.
void sendOrder(Connection shared, String body) throws JMSException {
    try (Session session = shared.createSession(Session.SESSION_TRANSACTED);
         MessageProducer producer = session.createProducer(session.createQueue("orders"))) {
        producer.send(session.createTextMessage(body));
        if (body.isBlank()) {
            session.rollback();
        } else {
            session.commit();
        }
    }
}
```

В JMS 2.0 всё упрощается до `JMSContext` (объединяет `Connection` + `Session`) и `JMSProducer`/`JMSConsumer`, что заметно сокращает boilerplate.

**Вывод:** запоминаем правила thread-safety (`ConnectionFactory`/`Connection` — да, `Session` — нет) и про обязательный `connection.start()` на стороне приёма.

## Q5. Какие типы сообщений определяет JMS?

> [!quiz-input]
> ```text
> В теле сообщения нужен непустой JSON-документ {"orderId":42}.
> Партнёр читает тело стандартным message.getBody(String.class).
> Дополнительное преобразование байтов, коллекций или Java-объектов контракт не предусматривает.
> ```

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

Например, если получателю нужен непустой JSON-документ, передайте строку `session.createTextMessage("{\"orderId\":42}")`. Получатель извлекает её через `message.getBody(String.class)` и отдельно декодирует JSON.

## Q6. (!) Какие acknowledgement modes есть в JMS и чем они отличаются?

> [!quiz-input]
> ```java
> // Одна нетранзакционная Session, CLIENT_ACKNOWLEDGE.
> // Три receive завершились и вернули разные ненулевые сообщения.
> // До приведённого вызова подтверждений не было.
> Message m1 = consumer.receive();
> Message m2 = consumer.receive();
> Message m3 = consumer.receive();
> m2.acknowledge();
> ```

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

В последовательности из трёх успешных `receive()` вызов `m2.acknowledge()` после третьего подтверждает m1, m2 и m3. Если клиент успел загрузить m4 во внутренний буфер, но `receive()` ещё не вернул его приложению, m4 не входит в эту группу.

## Q7. Что такое transacted session и чем она лучше `CLIENT_ACKNOWLEDGE`?

> [!quiz-input]
> ```text
> Локальная transacted Session одного брокера. Входное сообщение получено из incoming.
> В той же Session вызов send результата в validated завершился.
> До любой попытки commit приложение вызывает session.rollback().
> Входное сообщение ещё пригодно для повторной доставки по политике брокера.
> ```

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

Уже зафиксированное изменение в отдельной JDBC-транзакции останется в БД после отката JMS. Для атомарной фиксации двух ресурсов нужны поддержка XA у обоих и координатор транзакций. Другой вариант для потребителя состоит в записи eventId и бизнес-изменения в одной транзакции БД с последующим подтверждением JMS. Повтор того же eventId должен пропускать уже выполненное изменение. [Транзакции Jakarta Messaging](https://jakarta.ee/specifications/messaging/3.1/jakarta-messaging-spec-3.1.html).

В видимом сценарии после `receive` и `send` код явно делает rollback. На выходном destination новой записи нет. Вход можно получить повторно в пределах настроек доставки. Успешный путь из листинга отличается тем, что вызывает `commit` вместо `rollback`.

## Q8. Что такое durable subscription и зачем она нужна?

> [!quiz-input]
> ```text
> Аудит должен дочитать публикации topic после отключения на 15 минут.
> Подписку можно зарегистрировать до отключения и следующих публикаций.
> Пока аудитор отключён, отправитель успешно публикует сообщения в режиме DeliveryMode.PERSISTENT.
> Сообщения соответствуют правилам отбора аудитора. Брокер продолжает работать, потерь из-за лимитов или удаления нет.
> К моменту дочитывания TTL ещё действует.
> При возврате один экземпляр аудитора может использовать прежние client ID, имя подписки, topic и параметры отбора.
> ```

После закрытия consumer брокер сохраняет запись durable subscription. Для уже зарегистрированной подходящей подписки успешно отправленные `PERSISTENT`-сообщения доступны и после периода без потребителя. При восстановлении той же подписки их можно дочитать до истечения TTL. Из этого накопления нельзя получить события до регистрации, сообщения, исключённые правилами подписки, или удалённые копии. Лимиты ресурсов и административное удаление тоже ограничивают гарантию. [Jakarta Messaging 3.1, §9.1](https://jakarta.ee/specifications/messaging/3.1/jakarta-messaging-spec-3.1.html#reliability).

Для unshared durable subscription идентичность задают client ID и имя. При повторном открытии используй те же topic, selector и `noLocal`. Если у подписки нет активного потребителя, смена любого из этих трёх параметров при прежней идентичности эквивалентна удалению старой подписки и созданию новой. При `noLocal=true` публикации с собственного соединения или с другого соединения с тем же client ID исключаются. [Jakarta Messaging 3.1, §8.3.3](https://jakarta.ee/specifications/messaging/3.1/jakarta-messaging-spec-3.1.html#unshared-durable-subscriptions).

Пример использует новый topic `prices` и заранее свободную пару `audit-client` / `price-audit`. Фабрика подключена к одному брокеру и не назначает client ID автоматически. Метод выполняется сначала для регистрации, затем для дочитывания. Между вызовами consumer закрыт, а отправитель использует отдельное соединение.

```java
static Message auditPrices(ConnectionFactory factory, boolean read) throws JMSException {
    try (Connection connection = factory.createConnection()) {
        connection.setClientID("audit-client");
        try (Session session = connection.createSession(Session.AUTO_ACKNOWLEDGE);
             MessageConsumer consumer = session.createDurableConsumer(
                     session.createTopic("prices"), "price-audit", "region = 'EU'", true)) {
            if (!read) {
                return null;
            }
            connection.start();
            return consumer.receive(5_000);
        }
    }
}

auditPrices(factory, false);
try (Connection publisher = factory.createConnection();
     Session session = publisher.createSession(Session.AUTO_ACKNOWLEDGE);
     MessageProducer producer = session.createProducer(session.createTopic("prices"))) {
    TextMessage update = session.createTextMessage("x");
    update.setStringProperty("region", "EU");
    producer.send(update, DeliveryMode.PERSISTENT, 4, 1_200_000L);
}
Message update = auditPrices(factory, true);
```

При достаточном TTL и исправном брокере в исходной трассе consumer получает `x`. Для контрпримера повтори опыт с чистой подпиской и замени только режим отправки на `NON_PERSISTENT`. Брокер вправе не сохранить `x` для неактивной подписки, даже если продолжает работать. Получение `x` при таком прогоне показывает поведение конкретного провайдера, а пустой результат тоже совместим со спецификацией.

Закрытие потребителя оставляет подписку. Когда накопление больше не нужно, закрой её потребителей, заверши незакрытые транзакции и подтверждения, затем вызови `unsubscribe("price-audit")` из сессии с тем же client ID. Это удалит подписку и её накопленные сообщения.

Unshared разрешает одного активного потребителя. В shared durable subscription несколько экземпляров делят поток одной подписки, и client ID может отсутствовать. Двум сервисам, которым нужна своя копия каждой публикации, создай две подписки. Shared durable subscription появилась в JMS 2.0. Для конкретной версии клиента проверь поддержку этого API. [Jakarta Messaging 3.1, §8.3.4](https://jakarta.ee/specifications/messaging/3.1/jakarta-messaging-spec-3.1.html#shared-durable-subscriptions).

## Q9. Что такое message selectors и какой у них синтаксис?

> [!quiz-input]
> ```java
> // Каждая запись отправляется отдельным TextMessage. В теле JSON.
> // payload, session, queue и producer уже подготовлены.
> for (String region : new String[] {"EU", "NEU", "eu", null}) {
>     TextMessage event = session.createTextMessage(payload);
>     if (region != null) {
>         event.setStringProperty("region", region);
>     }
>     producer.send(event);
> }
> // Потребитель должен получить ровно сообщения региона EU.
> ```

Message selector — это **серверный фильтр**, заданный строкой при создании консьюмера. Брокер доставляет подписчику только те сообщения, чьи заголовки/свойства удовлетворяют выражению. Фильтрация на стороне брокера экономит сеть и CPU клиента.

Синтаксис — подмножество условных выражений **SQL92**: операторы сравнения, `AND/OR/NOT`, `BETWEEN`, `IN`, `LIKE`, `IS NULL`.

```java
String selector = "region = 'EU'";
MessageConsumer consumer = session.createConsumer(queue, selector);
```

Селектор работает по **JMS-заголовкам** (`JMSPriority`, `JMSType`, `JMSCorrelationID` и т.д.) и **свойствам сообщения** (произвольные `setStringProperty`/`setIntProperty`), но **не по телу** сообщения. Поэтому всё, по чему хотите фильтровать, нужно класть в свойства при отправке.

Подвохи:
- Сложные селекторы на больших очередях дают нагрузку на брокер — он перебирает сообщения.
- Сообщения, не подошедшие ни под один селектор на queue, остаются лежать в очереди и могут её забивать.

**Итог:** селекторы — это SQL92-фильтр по заголовкам/свойствам (не по телу), удобный для маршрутизации, но требующий аккуратности по производительности.

Результат для `EU`, `NEU`, `eu` и отсутствующего свойства: проходит только `EU`. Значения строк сравниваются с учётом регистра. Отсутствующее свойство даёт NULL. Сравнение с ним не истинно; для отдельного выбора сообщений без значения применяют `IS NULL`. Если отправитель записал число, строковое выражение не заменяет преобразование типа.

## Q10. Как работают приоритеты, TTL и persistence (`PERSISTENT`/`NON_PERSISTENT`)?

> [!quiz-input]
> ```text
> Брокер использует исправное устойчивое хранилище.
> Синхронный send команды в локальной нетранзакционной Session успешно завершился.
> Потребитель подключится только после перезапуска. При восстановлении до дедлайна нужна доставка.
> Команда теряет смысл через 30 секунд от send. Приоритет должен остаться обычным (4).
> Выберите deliveryMode, priority и timeToLive для producer.send(message, …).
> ```

Это три ключевых параметра доставки, задаваемых при отправке (на `producer` или в перегрузке `send`).

- **Приоритет** — целое `0..9` (0 — низший, 9 — высший), по умолчанию 4. Брокер **может** доставлять более приоритетные раньше, но строгая упорядоченность по приоритету не гарантируется спецификацией — это «best effort».
- **TTL (time-to-live)** – время жизни в миллисекундах. TTL отсчитывается от `send`, включая отправку внутри транзакции. `0` означает отсутствие срока истечения.
- **Delivery mode**:
  - `PERSISTENT` задаёт гарантию сохранения при сбое провайдера в рамках требований спецификации. Конкретный механизм хранения и момент записи определяет реализация.
  - `NON_PERSISTENT` допускает потерю при сбое провайдера. Этот режим не запрещает брокеру временно записать данные на диск.

```java
producer.send(
    message,
    DeliveryMode.PERSISTENT,
    4,
    30_000L
);
```

Подвох: `PERSISTENT` сам по себе **не гарантирует** end-to-end надёжность, если консьюмер использует `AUTO_ACKNOWLEDGE` и падает в обработке — для надёжности persistence сочетают с transacted/`CLIENT_ACKNOWLEDGE` и DLQ.

**Вывод:** приоритет — подсказка брокеру, TTL — срок годности, persistence — про переживание рестарта брокера; надёжность достигается их комбинацией с ack-стратегией.

Если `send` произошёл в 12:00:00, а транзакция JMS зафиксирована в 12:00:35, 30-секундный TTL к commit уже истёк. Expiration и исчерпание повторных доставок являются разными причинами. Дальнейшая маршрутизация зависит от политики брокера. TTL ограничивает ожидание доставки, а бизнес-дедлайн при начале или завершении работы проверяет обработчик.

## Q11. (!) ActiveMQ Classic vs Artemis: в чём различия?

> [!quiz-input]
> ```text
> Миграция очередей ActiveMQ Classic → Artemis с возможностью сменить клиентскую библиотеку.
> Код использует только стандартный Jakarta Messaging API.
> В Classic настроены рабочие очереди, повторы и DLQ; их поведение требуется сохранить.
> Нужно определить, какие элементы конфигурации переносить по смыслу.
> ```

При миграции очередей из ActiveMQ Classic в Artemis стандартный прикладной JMS API можно сохранить. Для перехода отдельно проверяют клиентский API, сетевой протокол, адреса и политики доставки.

| Что сравнить | ActiveMQ Classic | Apache Artemis |
|-------------|------------------|----------------|
| Клиенты | OpenWire у классического клиента | CORE у клиента Artemis, также поддерживается OpenWire |
| Хранение | В распространённых конфигурациях используется KahaDB | Файловый журнал или JDBC-хранилище |
| Адресация | Очереди и топики, политики по destination | Сообщения направляются на address и маршрутизируются в привязанные очереди |
| Настройки повторов | У OpenWire-клиента есть RedeliveryPolicy | Политика задаётся через address settings |

При переходе на Jakarta проверяй поддержку нужных методов в конкретной версии клиента Classic. Доступность интерфейса при компиляции сама по себе не доказывает поддержку shared consumers или асинхронной отправки. [Таблица поддержки ActiveMQ Classic](https://activemq.apache.org/components/classic/documentation/jms2).

Например, для рабочей очереди Artemis используют anycast, для независимых подписок топика используют multicast. Перед переносом сравни поведение при отключении подписчика, повторной доставке и истечении TTL. Производительность сравнивай на одинаковом размере сообщений, режиме сохранения и числе потребителей. [Адресная модель Artemis](https://artemis.apache.org/components/artemis/documentation/latest/address-model.html).

## Q12. Как устроены DLQ и redelivery в ActiveMQ?

> [!quiz-input]
> ```xml
> <!-- Artemis 2.42.0, фрагмент broker.xml.
>     У orders уже есть рабочая очередь. Обработчик всегда делает rollback.
>     Служба разбора должна читать исчерпанные сообщения отдельно.
>     Дополните ресурсы брокера; ниже текущая политика исходного адреса. -->
> <address-settings>
>     <address-setting match="orders">
>         <dead-letter-address>orders.dead</dead-letter-address>
>         <max-delivery-attempts>3</max-delivery-attempts>
>         <auto-create-dead-letter-resources>false</auto-create-dead-letter-resources>
>     </address-setting>
> </address-settings>
> ```

У ActiveMQ Classic с OpenWire-клиентом rollback локальной сессии делает сообщение доступным для повтора. Клиент применяет RedeliveryPolicy. После исчерпания разрешённых повторов он отправляет брокеру poison ACK. Брокер применяет свою dead-letter strategy. По умолчанию подходящие недоставленные сообщения направляются в ActiveMQ.DLQ, а сообщения с NON_PERSISTENT исключаются, если не включить `processNonPersistent` в dead-letter strategy. [Повторы и DLQ Classic](https://activemq.apache.org/components/classic/documentation/message-redelivery-and-dlq-handling).

Параметры `RedeliveryPolicy` (ActiveMQ Classic):

- `maximumRedeliveries` считает повторы после первой доставки (по умолчанию 6). Когда повторы исчерпаны, клиент посылает poison ACK, а брокер применяет свою политику.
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
- `maximumRedeliveries=-1` без задержки может вызвать частые повторы и увеличить задержку остальной работы. Для долгих повторов задайте backoff, его потолок и наблюдайте скорость ошибок.
- Без `maximumRedeliveryDelay` экспоненциальный backoff может разогнаться до часов — обычно ограничивают 5–10 минутами.
- Сообщения в DLQ надо **мониторить и разбирать** — иначе они копятся незаметно.

В Artemis проверь `max-delivery-attempts`, `redelivery-delay` и `dead-letter-address` у исходного адреса. Для разбора нужна очередь, привязанная к dead-letter address. Если адрес для сбойных сообщений не задан, по достижении предела брокер удалит сообщение. [Повторная доставка Artemis](https://artemis.apache.org/components/artemis/documentation/latest/undelivered-messages.html).

Artemis 2.42.0. В дополнение к настройкам исходного адреса из условия добавьте адрес и очередь для разбора в `<addresses>`. Предполагается, что `orders` уже имеет исходную anycast-очередь.

```xml
<address name="orders.dead">
    <anycast>
        <queue name="orders.dead.inspect"/>
    </anycast>
</address>
```

После третьей неуспешной доставки и rollback у `orders` сообщение маршрутизируется на адрес `orders.dead`. Служба разбора с разрешением `consume` на этом ресурсе читает очередь по полному имени `orders.dead::orders.dead.inspect`. Создание одноимённой очереди на другом адресе эту привязку не заменяет. Отдельно наблюдайте накопление, причину отказа и повторную публикацию.

## Q13. (!) Как организован Spring JMS: `JmsTemplate`, `@JmsListener`, контейнеры?

> [!quiz-input]
> ```java
> // Spring JMS 7.0.9. Настройка фабрики DMLC, которую использует @JmsListener.
> // Внешнего transaction manager нет. Исключение выходит из метода listener.
> // Брокер допускает повтор после rollback.
> var factory = new DefaultJmsListenerContainerFactory();
> factory.setConnectionFactory(connectionFactory);
> factory.setSessionAcknowledgeMode(Session.AUTO_ACKNOWLEDGE);
> factory.setSessionTransacted(false);
> factory.setErrorHandler(errorHandler);
> ```

Spring прячет JMS-boilerplate за несколькими абстракциями.

- **`JmsTemplate`** – синхронная отправка/приём по аналогии с `JdbcTemplate`. Метод `convertAndSend()` сериализует объект через `MessageConverter` (по умолчанию `SimpleMessageConverter`; в Spring Framework 7 для JSON на Jackson 3 есть `JacksonJsonMessageConverter`).
- **`@JmsListener`** регистрирует метод бина как JMS-эндпоинт (асинхронный приём). Включается через `@EnableJms`.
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

В автонастроенной фабрике Spring Boot может использовать бины `MessageConverter`, `DestinationResolver` и `ExceptionListener`. Для ручного `@Bean` из примера установите их явно или примените Boot `DefaultJmsListenerContainerFactoryConfigurer` и затем задайте локальные настройки. В Spring Framework 7.0.9 наблюдаемая трасса для локальной транзакции такова: первый вызов listener завершился исключением, DMLC сделал rollback, брокер разрешил повтор, второй вызов завершился успешно, DMLC сделал commit. При AUTO_ACKNOWLEDGE контейнер отдельно вызывает синхронный `receive()`, и `ErrorHandler` не отменяет уже подтверждённую доставку. [Spring Boot JMS](https://docs.spring.io/spring-boot/reference/messaging/jms.html).

**Итог:** `JmsTemplate` — отправка, `@JmsListener` + DMLC — приём; конкурентность и транзакции настраиваются на фабрике контейнеров, а Spring Boot минимизирует ручную конфигурацию.

## Q14. Как реализовать request-reply поверх JMS?

> [!quiz-input]
> ```text
> Один клиент отправил два запроса. У обоих JMSReplyTo = T, это общая reply-очередь клиента.
> Первый запрос имеет JMSCorrelationID = a, второй JMSCorrelationID = b.
> По договорённости ответы сопоставляются по JMSCorrelationID, созданному клиентом.
> Сервис сначала готовит ответ на b, затем на a.
> Для каждого ответа заполните destination = ? и JMSCorrelationID = ?.
> ```

Для нескольких запросов можно создать одну `TemporaryQueue` и одного consumer на клиентское соединение. Очередь принадлежит этому соединению и удаляется при его закрытии. Сервер может отправлять в неё через своё соединение. Ожидающие ответы сопоставляются по `JMSCorrelationID`, а обратный маршрут берётся из `JMSReplyTo`.

```mermaid
sequenceDiagram
    participant C as Клиент
    participant S as Сервис
    participant T as Общая очередь ответа
    C->>S: a, JMSReplyTo=T
    C->>S: b, JMSReplyTo=T
    S->>T: ответ b, JMSCorrelationID=b
    S->>T: ответ a, JMSCorrelationID=a
    T->>C: завершить ожидание b
    T->>C: завершить ожидание a
```

Ниже клиент Java SE в одной нетранзакционной Session ставит два запроса и читает ответы до общего дедлайна. Он возвращает карту ожидаемых ID и результатов. `UUID` импортируется из `java.util`. Для долгоживущего клиента этот consumer читает в одном потоке, а вместо локальной карты синхронных результатов используются ожидающие futures по ID.

```java
Map<String, String> askTwice(ConnectionFactory factory) throws JMSException {
    try (Connection connection = factory.createConnection();
         Session session = connection.createSession(Session.AUTO_ACKNOWLEDGE);
         MessageProducer sender = session.createProducer(session.createQueue("requests"))) {
        TemporaryQueue replyQueue = session.createTemporaryQueue();
        try (MessageConsumer replies = session.createConsumer(replyQueue)) {
            connection.start();
            Map<String, String> expected = new HashMap<>();
            for (String job : List.of("job-a", "job-b")) {
                String id = UUID.randomUUID().toString();
                expected.put(id, job);
                TextMessage request = session.createTextMessage(job);
                request.setJMSReplyTo(replyQueue);
                request.setJMSCorrelationID(id);
                sender.send(request);
            }
            Map<String, String> result = new HashMap<>();
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(5);
            while (result.size() < expected.size()) {
                long remaining = deadline - System.nanoTime();
                if (remaining <= 0) throw new JMSException("Reply timeout");
                Message reply = replies.receive(Math.max(1, TimeUnit.NANOSECONDS.toMillis(remaining)));
                if (reply == null) throw new JMSException("Reply timeout");
                String id = reply.getJMSCorrelationID();
                if (expected.containsKey(id)) {
                    result.putIfAbsent(id, reply.getBody(String.class));
                }
            }
            return result;
        }
    }
}
```

У сервиса producer создаётся с `null` destination, потому что адрес меняется с каждым запросом. Ниже пример для нетранзакционной Session. В транзакционной схеме сервер делает commit после отправки, а клиент фиксирует отправку запросов до ожидания.

```java
TextMessage reply = session.createTextMessage(resultBody);
reply.setJMSCorrelationID(request.getJMSCorrelationID());
producer.send(request.getJMSReplyTo(), reply);
```

Допустим и вариант с отдельной TemporaryQueue для каждого вызова. Например, Spring `JmsTemplate.sendAndReceive` создаёт её на вызов и учитывает `receiveTimeout`. Общая queue с одним consumer требует демультиплексирования по ID. Поздние ответы после удаления ожидающего ID не должны завершать следующий запрос. [Рецепт ActiveMQ Classic](https://activemq.apache.org/components/classic/documentation/how-should-i-implement-request-response-with-jms), [JmsTemplate 7.0.9](https://github.com/spring-projects/spring-framework/blob/v7.0.9/spring-jms/src/main/java/org/springframework/jms/core/JmsTemplate.java).

## Q15. (!) JMS-брокер vs Kafka: когда что выбирать?

> [!quiz-input]
> ```text
> Три системы независимо получают события заказов.
> Через неделю приходит четвёртая. Ей нужно перечитать все записи с первого дня.
> Для неё не создана подписка, отдельного архива нет. Требуется полная история, включая прежние версии одного ключа.
> ```

В обычной JMS-очереди подтверждение завершает доставку из этой очереди. Подтверждение копии одной подписки не удаляет копии других подписок. Kafka хранит записи независимо от подтверждения прогресса конкретной группы и читает их по offsets.

| Критерий | JMS-брокер (ActiveMQ) | Kafka |
|----------|------------------------|-------|
| Модель хранения | доставка по очереди или конкретной подписке с учётом TTL и политики брокера | distributed log; хранится по retention |
| Отслеживание прогресса | брокер знает, что доставлено | группа обычно фиксирует offsets в Kafka |
| Replay сообщений | обычная доставка не восстанавливает уже подтверждённые записи | штатный (перемотал offset – перечитал) |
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

Четвёртая группа Kafka читает с самых ранних сохранившихся offsets без заранее заведённой подписки. Чтобы это была полная история, настройте retention по времени и размеру так, чтобы уцелели все исходные записи, и не используйте compaction, удаляющую нужные версии. Для новой группы без сохранённых offsets задайте `auto.offset.reset=earliest`. [Kafka consumer configs](https://kafka.apache.org/44/configuration/consumer-configs/).

## Q16. Какие типичные подвохи и антипаттерны при работе с JMS?

> [!quiz-input]
> ```text
> Команда списывает положительное число баллов в PostgreSQL. У команды есть стабильный уникальный commandId.
> Listener фиксирует транзакцию PostgreSQL до локального JMS commit. XA не используется.
> Разберите два падения после выполнения SQL: до commit PostgreSQL и после него, но до commit JMS.
> Брокер в обоих случаях повторит доставку. Счёт существует, баллов хватает.
> После успешной повторной обработки в базе должно быть одно списание при любом числе доставок.
> ```

Подборка граблей, которые любят спрашивать на senior-собеседовании:

- **Забыли `connection.start()`** — продюсер работает, а консьюмер «молча» ничего не получает (соединение по умолчанию stopped).
- **Шарят `Session` между потоками** — `Session`, `MessageProducer`, `MessageConsumer` **не thread-safe**. Нужен пул соединений (`PooledConnectionFactory`/`CachingConnectionFactory`) или сессия-на-поток.
- **Создают `Connection`/`Session` на каждое сообщение** — это дорого; без кэширования убивает throughput. В Spring используют `CachingConnectionFactory`.
- **Сбой между подтверждением и обработкой.** При синхронном receive в AUTO_ACKNOWLEDGE приложение может упасть после получения, но до записи результата. В локальной JMS-транзакции подтверждение можно отложить до commit, а повторную запись в БД нужно исключать отдельно.
- **`ObjectMessage`** — tight coupling по классам и риск небезопасной десериализации; предпочитают `TextMessage` + JSON.
- **Бесконечные ретраи без backoff** (`maximumRedeliveries=-1`, нулевая задержка) – повышенная частота повторов и задержка других сообщений.
- **Забытые durable-подписки** — копят сообщения и раздувают хранилище; неиспользуемые надо `unsubscribe()`.
- **Не мониторят DLQ** — «ядовитые» сообщения накапливаются молча.
- **Тяжёлые селекторы на больших очередях** — нагрузка на брокер; фильтрация не бесплатна.
- **Ожидание строгого FIFO при нескольких консьюмерах** – несколько обработчиков могут завершаться в другом порядке. Один consumer устраняет параллельную обработку. Порядок зависит также от отправителей, приоритетов и повторов. Message groups ограничивают параллельность по одному ключу в пределах поддержки провайдера.

**Однократный эффект в PostgreSQL.** По контракту `commandId` уникален для логической команды в базе и стабилен на повторе. Команда содержит положительное списание и идентификатор счёта. Счёт имеет уникальный ключ `id`. Оба SQL-оператора выполняются на одном соединении в одной транзакции. Отдельный `PRIMARY KEY (command_id)` задаёт конфликт.

```sql
INSERT INTO processed_commands(command_id)
VALUES (?)
ON CONFLICT (command_id) DO NOTHING
RETURNING command_id;
```

При одной возвращённой строке выполните списание:

```sql
UPDATE accounts
SET points = points - ?
WHERE id = ? AND points >= ?;
```

Передайте сумму списания в первый и третий параметры. Фиксируйте транзакцию после успешного изменения ровно одной строки. Если счёт отсутствует или баланса недостаточно, откатите и списание, и регистрацию. Дальнейший исход бизнес-отказа должен быть определён отдельной политикой. При пустом `RETURNING` эффект уже выполнен в ранее зафиксированной транзакции, поэтому второй UPDATE пропускается. PostgreSQL сериализует конкурирующие попытки вставки того же уникального ключа. Подтверждение входа через JMS commit выполняется после commit PostgreSQL.

| Точка падения | Состояние БД при повторе | Итог после успешной обработки |
|---|---|---|
| После SQL, до commit PostgreSQL | Оба изменения откатились | Регистрация и списание фиксируются один раз |
| После commit PostgreSQL, до JMS commit | Оба изменения уже видимы | Повтор не изменяет баланс |

`JMSRedelivered` описывает доставку брокером. Оно не показывает, зафиксировался ли UPDATE в PostgreSQL. Здесь гарантия касается одной базы и сохранённого ключа. Для внешнего эффекта требуется отдельный контракт. [PostgreSQL INSERT](https://www.postgresql.org/docs/16/sql-insert.html).

---

## See also

- [Apache Kafka](kafka-interview.md) — лог-ориентированный брокер: партиции, offset, replay, consumer groups (контраст с JMS-моделью)
- [RabbitMQ](rabbitmq-interview.md) — AMQP-брокер с exchange/routing key; альтернативная модель маршрутизации сообщений
- [Сравнение брокеров сообщений](message-brokers-comparison-interview.md) — обзорное сравнение Kafka/RabbitMQ/ActiveMQ/SQS и критерии выбора
- [AWS SQS и SNS](aws-sqs-sns-interview.md) — managed-очереди и pub-sub в облаке как альтернатива self-hosted ActiveMQ
- [Spring Messaging](../frameworks/spring/spring-messaging-interview.md) — абстракции Spring для обмена сообщениями, `@JmsListener`, конвертеры
- [Event-driven паттерны](../architecture/event-driven-patterns-interview.md) — архитектурный контекст: события, очереди и пабсаб в распределённых системах
- [Apache Camel](apache-camel-interview.md) — интеграционный фреймворк поверх JMS и других транспортов (EIP-паттерны)
