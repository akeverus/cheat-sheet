---
title: "Вопросы на собеседовании: Spring Kafka"
description: "Spring Kafka для работы с Apache Kafka: KafkaTemplate, @KafkaListener, Consumer Groups, DLT, транзакции, тестирование с EmbeddedKafka"
tags:
  - interview
  - spring
  - spring-kafka-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Kafka"
  - "Spring Kafka interview"
  - "Spring Kafka собеседование"
prerequisites:
  - "[[spring-kafka]]"
next: []
updated: 2026-05-31
---
# Вопросы на собеседовании: `Spring Kafka`

`Spring Kafka` — интеграция Apache Kafka в экосистему Spring. Предоставляет `KafkaTemplate` для отправки, `@KafkaListener` для потребления, поддержку транзакций и Dead Letter Topics. Часто задаётся в интервью рядом с основами Kafka.

Дата последнего обновления: 2026-04-20

## Полезные ссылки

### Официальная документация

- [Spring Kafka Docs](https://docs.spring.io/spring-kafka/docs/current/reference/html/) — официальная документация
- [Baeldung: Spring Kafka](https://www.baeldung.com/spring-kafka) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. Что такое Spring Kafka и какие ключевые абстракции он предоставляет?](#q1-что-такое-spring-kafka-и-какие-ключевые-абстракции-он-предоставляет)
- [Q2. Как настроить KafkaTemplate и отправить сообщение?](#q2-как-настроить-kafkatemplate-и-отправить-сообщение)
- [Q3. Как написать Kafka Consumer с @KafkaListener?](#q3-как-написать-kafka-consumer-с-kafkalistener)
- [Q4. Что такое Consumer Group и почему это важно?](#q4-что-такое-consumer-group-и-почему-это-важно)

**Обработка ошибок**
- [Q5. Как обрабатывать ошибки в @KafkaListener?](#q5-как-обрабатывать-ошибки-в-kafkalistener)
- [Q6. Что такое Dead Letter Topic (DLT) и как его использовать?](#q6-что-такое-dead-letter-topic-dlt-и-как-его-использовать)

**Конфигурация и особенности**
- [Q7. Как работают транзакции в Spring Kafka?](#q7-как-работают-транзакции-в-spring-kafka)
- [Q8. Как настроить Kafka Listener для конкурентного чтения?](#q8-как-настроить-kafka-listener-для-конкурентного-чтения)
- [Q9. Как управлять offset коммитами?](#q9-как-управлять-offset-коммитами)
- [Q10. Как работает сериализация/десериализация в Spring Kafka?](#q10-как-работает-сериализациядесериализация-в-spring-kafka)

**Тестирование и специальные случаи**
- [Q11. Как тестировать Spring Kafka без отдельного кластера?](#q11-как-тестировать-spring-kafka-без-реального-брокера)
- [Q12. Что такое Kafka Streams в контексте Spring?](#q12-что-такое-kafka-streams-в-контексте-spring)
- [Q13. Какие стратегии обеспечения порядка сообщений есть в Kafka?](#q13-какие-стратегии-обеспечения-порядка-сообщений-есть-в-kafka)
- [Q14. Как настроить idempotent producer?](#q14-как-настроить-idempotent-producer)
- [Q15. Как работает Pause/Resume для @KafkaListener?](#q15-как-работает-pauseresume-для-kafkalistener)

## Q1. Что такое Spring Kafka и какие ключевые абстракции он предоставляет?

Spring Kafka — это обёртка над клиентом `kafka-clients`, которая встраивает Apache Kafka в экосистему Spring: вместо ручного создания продюсеров, консьюмеров и циклов опроса вы работаете через бины и аннотации, а инфраструктуру (пулы, ребаланс, коммиты offset) берёт на себя фреймворк. Брокер при этом остаётся внешним — Spring его не заменяет.

Ключевые абстракции закрывают весь цикл «отправил — получил — обработал ошибку»:

- **`KafkaTemplate`** — отправка сообщений (надстройка над Producer API). Управляет пулом продюсеров, поддерживает синхронную и асинхронную отправку.
- **`@KafkaListener`** — декларативная подписка на топик: помечаете метод, а контейнер сам опрашивает брокер и вызывает метод на каждое сообщение (надстройка над Consumer API).
- **`KafkaListenerContainerFactory`** — фабрика, которая собирает контейнеры слушателей: число потоков, режим коммита, обработчик ошибок.
- **`ConsumerRecord` / `ProducerRecord`** — обёртки над сырыми записями Kafka (ключ, значение, заголовки, метаданные партиции и offset).
- **`KafkaTransactionManager`** — интеграция Kafka-транзакций в механизм `@Transactional`.

**Важно:** Spring Kafka упрощает код, но не прячет модель Kafka. Партиции, offset и consumer group нужно понимать всё равно — иначе декларативный `@KafkaListener` приведёт к неожиданным ребалансам и потере порядка.

## Q2. Как настроить KafkaTemplate и отправить сообщение?

> [!quiz-input]
> ```text
> Spring Kafka 3.x, Jackson 2. Продюсер отправляет OrderEvent с ключом
> orderId в orders. Клиенту может потребоваться дождаться метаданных
> или места в буфере. Один вызывающий поток продолжает работу после send,
> другой ждёт результат future не больше 5 секунд после возврата send.
> Какие результаты относятся к публикации, а какие к обработке listener?
> ```

`KafkaTemplate` создаётся автоматически: достаточно задать `bootstrap-servers` и сериализаторы в `application.yml`, после чего бин можно внедрять и вызывать `send(...)`. Spring Boot сам поднимет `ProducerFactory` и шаблон.

В Spring Kafka 3.x `send` возвращает `CompletableFuture`. Сам вызов может ждать метаданные топика или место в буфере до `max.block.ms` и может выбросить исключение до возврата future. Ошибки сериализации тоже могут возникнуть в вызывающем потоке.

- **Асинхронное ожидание:** зарегистрировать callback на future. При успехе в нём доступны метаданные по политике `acks`, а при неудаче можно обработать исключение.
- **Блокирующее ожидание:** вызвать `get(timeout, unit)` на возвращённом future. Этот таймаут ограничивает ожидание результата после возврата `send`. Истечение таймаута само по себе не отменяет запись. `flush()` дожидается завершения ранее начатых отправок, а исход конкретной отправки читают из её future.

ACK продюсера подтверждает результат записи по настройке `acks`. Успешную обработку потребителем проверяют отдельно. Первый аргумент после топика задаёт ключ. При стандартном выборе партиции по ключу и неизменном наборе партиций одинаковые сериализованные ключи маршрутизируются в одну партицию. Границы порядка разобраны в Q13 и Q14.

```yaml
# Spring Kafka 3.x, Jackson 2
spring:
  kafka:
    bootstrap-servers: localhost:9092
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.springframework.kafka.support.serializer.JsonSerializer
```

```java
@Service
@RequiredArgsConstructor
@Slf4j
public class OrderProducer {
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public void sendOrderSync(OrderEvent event) throws Exception {
        SendResult<String, OrderEvent> result =
            kafkaTemplate.send("orders", event.orderId().toString(), event).get(5, TimeUnit.SECONDS);
        log.info("Sent offset: {}", result.getRecordMetadata().offset());
    }

    // Асинхронная (Spring Kafka 3.x: send() возвращает CompletableFuture;
    // старые ListenableFuture/addCallback удалены)
    public CompletableFuture<SendResult<String, OrderEvent>> sendAsync(OrderEvent event) {
        return kafkaTemplate.send("orders", event.orderId().toString(), event)
            .whenComplete((result, ex) -> {
                if (ex == null) log.info("Sent offset: {}", result.getRecordMetadata().offset());
                else log.error("Failed to send: {}", event.orderId(), ex);
            });
    }
}
```

## Q3. Как написать Kafka Consumer с @KafkaListener?

Помечаете метод `@KafkaListener(topics = ..., groupId = ...)` — и Spring запускает контейнер, который в фоне опрашивает брокер и вызывает ваш метод на каждое сообщение. Десериализация значения в нужный тип (здесь `OrderEvent`) происходит автоматически, по настроенному десериализатору.

Клиентский десериализатор преобразует байты в значение `ConsumerRecord`. При необходимости Spring затем преобразует значение в аргумент метода через message converter. Выбор record или batch определяет способ вызова метода, а момент фиксации позиции отдельно задаёт `AckMode`.

Ниже три альтернативы. Регистрируйте только выбранный класс. Если зарегистрировать несколько слушателей одного топика с общим `groupId`, они будут делить партиции этой группы.

- **Только payload** — самый частый вариант: метод принимает уже распарсенный объект.
- **Payload + метаданные** — через `@Header` достаются топик, партиция, offset (например, `orders-2@48` обозначает одну запись в данном журнале. Повторная публикация того же события может получить другой offset).
- **Batch listener** — метод принимает `List<...>` и обрабатывает целую пачку записей за один вызов (требует фабрики с `batchListener = true`); снижает накладные расходы на коммиты при высоком потоке.

```java
@Component
@Slf4j
public class OrderConsumer {

    @KafkaListener(topics = "orders", groupId = "order-service")
    public void handle(OrderEvent event) {
        log.info("Received: {}", event.orderId());
        processOrder(event);
    }
}
```

```java
@Component
@Slf4j
class OrderConsumerWithMetadata {
    @KafkaListener(topics = "orders", groupId = "order-service")
    public void handleWithMeta(
            @Payload OrderEvent event,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset) {
        log.info("topic={}, partition={}, offset={}: {}", topic, partition, offset, event);
    }
}
```

```java
@Component
@Slf4j
class OrderBatchConsumer {
    @KafkaListener(topics = "orders", containerFactory = "batchFactory")
    public void handleBatch(List<OrderEvent> events) {
        log.info("Received batch of {}", events.size());
    }
}
```

## Q4. Что такое Consumer Group и почему это важно?

> [!quiz-input]
> ```text
> Обычная consumer group order-service подписана только на orders.
> У топика три партиции. Назначение стабильно.
>
> orders-0 → A
> orders-1 → B
> orders-2 → C
>
> К подписке на orders присоединяется D с тем же groupId.
> Оцените распределение после ребаланса и возможность повтора,
> если эффект от записи выполнен, а позиция группы ещё не зафиксирована.
> ```

Обычная consumer group объединяет потребителей с общим `groupId`. Когда они подписаны на один топик и распределение стабилизировалось, у каждой его партиции один владелец внутри группы. При ребалансе партиция может временно остаться без владельца. Это ограничивает число одновременно читающих участников и помогает распределять нагрузку.

В исходной схеме три владельца. После стабилизации ребаланса с четвёртым потребителем у трёх будут назначения, один останется без партиции. Независимая группа ведёт собственные позиции и может читать тот же топик с доступных ей offsets. Так аналитика и уведомления могут потреблять одни и те же события независимо.

Назначение описывает право чтения, а повтор обработки зависит от фиксации позиции. Допустим, на `orders-0@48` потребитель A записал результат в БД и упал до коммита позиции 49. Если сохранена позиция 48, новый владелец снова получит запись 48. Дедупликация эффекта или транзакционная обработка в пределах Kafka решает другую задачу, чем распределение партиций.

В Apache Kafka 4.2 Share Groups стали доступны для production. В такой группе несколько потребителей могут одновременно получать разные записи одной партиции. Ниже и в Q8 рассматривается обычная consumer group.

- [Apache Kafka 4.2, Share Groups](https://kafka.apache.org/blog/2026/02/17/apache-kafka-4.2.0-release-announcement/)
- [KafkaConsumer, позиции и обработка при сбоях](https://kafka.apache.org/41/javadoc/org/apache/kafka/clients/consumer/KafkaConsumer.html)

## Q5. Как обрабатывать ошибки в @KafkaListener?

> [!quiz-input]
> ```text
> Нетранзакционный record listener читает orders. Временный сбой
> разрешено повторять до трёх раз с интервалами 1, 2 и 4 секунды.
> ValidationException можно сразу передавать на разбор.
> Для разбора создан orders.DLT с тем же числом партиций, что у orders.
> Как задать поведение для этих исключений на уровне контейнера?
> ```

В примере с нетранзакционным record listener ошибки обрабатывает `DefaultErrorHandler` на уровне контейнера: при исключении в листенере он по политике backoff повторяет обработку записи, а когда попытки исчерпаны — передаёт запись recoverer'у (как правило, отправляет в DLT). Число повторов и дальнейшая судьба записи зависят от настроенного обработчика.

Из чего складывается настройка:

- **Политика повторов (backoff)** — сколько раз и с какими паузами повторять. `ExponentialBackOffWithMaxRetries` задаёт растущие интервалы. Аргумент `3` означает до трёх повторов после первой попытки.
- **Recoverer** — что делать после исчерпания попыток. `DeadLetterPublishingRecoverer` публикует запись в DLT (здесь — в топик с суффиксом `.DLT`).
- **Классификация исключений** — `addNotRetryableExceptions(...)` помечает ошибки, которые повторять бессмысленно (например, `ValidationException`): такая запись уходит в DLT сразу, без повторов.

**Эмпирическое правило:** повторять стоит только транзиентные ошибки (таймаут БД, недоступность сервиса). Ошибки данных (невалидный payload) — сразу в DLT, иначе впустую жжём попытки.

```java
// Нетранзакционный record listener. orders.DLT создан с числом партиций не меньше orders.
@Bean
public DefaultErrorHandler errorHandler(KafkaTemplate<?, ?> template) {
    ExponentialBackOffWithMaxRetries backOff = new ExponentialBackOffWithMaxRetries(3);
    backOff.setInitialInterval(1000L);
    backOff.setMultiplier(2.0);

    DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(template,
        (record, ex) -> new TopicPartition(record.topic() + ".DLT", record.partition()));

    DefaultErrorHandler handler = new DefaultErrorHandler(recoverer, backOff);
    handler.addNotRetryableExceptions(ValidationException.class);
    return handler;
}

@Bean
public ConcurrentKafkaListenerContainerFactory<Object, Object> kafkaListenerContainerFactory(
        ConsumerFactory<Object, Object> cf, DefaultErrorHandler errorHandler) {
    ConcurrentKafkaListenerContainerFactory<Object, Object> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(cf);
    factory.setCommonErrorHandler(errorHandler);
    return factory;
}
```

При повторяемой ошибке серия состоит из первой попытки и трёх повторов через 1, 2 и 4 секунды соответственно. `ValidationException` сразу передаётся recoverer.

Отдельная точка перехвата, `KafkaListenerErrorHandler`, задаётся у метода. Если она завершится нормально, исходное исключение не дойдёт до `DefaultErrorHandler` контейнера. Чтобы retry и recovery остались за контейнером, методовый обработчик должен пробросить исключение.

```java
@Bean
KafkaListenerErrorHandler myErrorHandler() {
    return (message, ex) -> { throw ex; };
}

@KafkaListener(topics = "orders", errorHandler = "myErrorHandler")
public void handle(OrderEvent event) {
    processOrder(event);
}
```

## Q6. Что такое Dead Letter Topic (DLT) и как его использовать?

> [!quiz-input]
> ```text
> Нетранзакционный listener исчерпал попытки обработать orders-2@48.
> Resolver направляет её в orders.DLT-2. В топике orders.DLT столько же
> партиций, сколько в orders. Брокер подтвердил публикацию, а позиция группы в orders
> ещё 48. Процесс останавливается. Бизнес допускает разбор 48 отдельно.
> Что произойдёт при возобновлении, как отследить источник и хранение?
> ```

DLT (Dead Letter Topic) хранит записи, которые не удалось обработать либо признали непригодными для повтора. При успешном recovery и продвижении позиции исходной группы listener может перейти от `orders-2@48` к `orders-2@49`. Это уместно, если бизнес допускает временно обработать 49 без результата от 48. Повтор после исправления данных нужно проектировать явно, учитывая порядок и идемпотентность.

В Q5 собственный resolver направляет запись из `orders-2` в `orders.DLT-2`. Создайте DLT с числом партиций не меньше исходного топика. Стандартные суффиксы менялись: `.DLT` в Spring Kafka 3.2.10, `-dlt` в проверенных 3.3.0, 3.3.15 и 4.1.1. В примере имя определяется resolver и сохраняется на всех этих версиях.

```java
// Имя совпадает с собственным resolver из Q5.
// Listener рассчитан на OrderEvent, который удалось десериализовать.
@KafkaListener(topics = "orders.DLT", groupId = "orders-dlt-handler")
public void handleDlt(
        @Payload OrderEvent event,
        @Header(KafkaHeaders.DLT_EXCEPTION_FQCN) String exceptionClass,
        @Header(value = KafkaHeaders.DLT_EXCEPTION_CAUSE_FQCN,
                required = false) String causeClass,
        @Header(KafkaHeaders.DLT_ORIGINAL_TOPIC) String originalTopic,
        @Header(KafkaHeaders.DLT_ORIGINAL_PARTITION) int partition,
        @Header(KafkaHeaders.DLT_ORIGINAL_OFFSET) long offset) {
    log.error("DLT source={}-{}@{}, error={}, cause={}",
            originalTopic, partition, offset, exceptionClass, causeClass);
    alertingService.notify(event, exceptionClass);
}
```

Основной класс исключения доступен отдельно от класса причины. При recovery ошибки десериализации значение, а иногда и ключ, может оказаться исходным `byte[]`. Для этого пути в продюсере DLT нужны совместимые сериализаторы, а в потребителе нужен разбор байтов. Пример выше относится к уже декодированному DTO.

В 3.3.15 и 4.1.1 у `DeadLetterPublishingRecoverer` по умолчанию включён `failIfSendResultIsError`. Результат публикации проверяется с учётом `acks`. В нетранзакционном сценарии публикация и коммит исходной позиции происходят раздельно. Если процесс упадёт после записи в DLT и до коммита позиции 49, исходная запись может быть вычитана снова и дать повторную запись в DLT. Чтение DLT продвигает позицию его группы. Хранение в обычном delete-топике ограничено настройками retention.

Для атомарного recovery внутри Kafka транзакционный контейнер может использовать `DefaultAfterRollbackProcessor` с recoverer, транзакционным `KafkaTemplate` и `commitRecovered=true`. Публикация в DLT и отправка recovered offset выполняются в новой Kafka-транзакции после отката первой.

- [Spring Kafka 3.3, обработка ошибок и recovery](https://docs.spring.io/spring-kafka/reference/3.3/kafka/annotation-error-handling.html)
- [Реализация recoverer в 3.3.15](https://github.com/spring-projects/spring-kafka/blob/v3.3.15/spring-kafka/src/main/java/org/springframework/kafka/listener/DeadLetterPublishingRecoverer.java)

## Q7. Как работают транзакции в Spring Kafka?

> [!quiz-input]
> ```text
> Spring Boot 3.5.16, Spring Kafka 3.3.x.
> В обоих сценариях потребители Kafka-выходов используют
> isolation.level=read_committed.
> 1. orders-2@48, сохранённая позиция группы 48. Контейнер открывает
>    Kafka-транзакцию через KafkaTransactionManager. Listener отправляет
>    в orders-audit и orders-ready через шаблон с той же ProducerFactory.
>    Сравните commit и abort.
> 2. Отдельный синхронный вызов сервиса через Spring-прокси.
>    @Transactional(transactionManager = "jpaTransactionManager").
>    Сервис сохраняет заказ и отправляет событие через шаблон
>    с транзакционной ProducerFactory. Коммит JPA успешен,
>    а Kafka-коммит завершается подтверждённым отказом и abort.
>    Что увидят вызывающая сторона, БД и потребитель?
> ```

Для атомарного исхода двух отправок нужен общий Kafka transaction. Для **consume → process → produce** контейнер начинает Kafka-транзакцию, listener отправляет обе выходные записи через `KafkaTemplate` с той же `ProducerFactory`, а контейнер добавляет входную позицию группы в ту же транзакцию. Коммит фиксирует оба выхода и позицию 49. При исключении и abort позиция остаётся 48, а listener может получить запись заново. Exactly-once semantics относится к закоммиченному результату внутри Kafka. Вызов обработчика и внешний эффект могут повториться.

`read_committed` исключает выдачу отменённых транзакционных записей. Два результата могут прийти в разных вызовах `poll()`. В конкретной партиции даже закоммиченная запись может ждать за более ранней открытой транзакцией, поскольку выдачу ограничивает last stable offset (LSO).

В Spring Boot 3.5 настройка ниже даёт транзакционно способную фабрику и при выполнении условий автоконфигурации `KafkaTransactionManager`. Префикс должен быть уникальным для каждого одновременно работающего экземпляра. Граница конкретного вызова определяется контейнером, выбранным менеджером или `executeInTransaction`.

```yaml
spring:
  kafka:
    producer:
      transaction-id-prefix: tx-orders-${INSTANCE_ID}-
```

В отдельном **DB-first** сценарии JPA-менеджер явно объявлен в конфигурации. Сервис вызывается из другого Spring-бина через прокси. Внутри активной JPA-транзакции шаблон с транзакционной фабрикой синхронизирует свою Kafka-транзакцию с JPA.

```java
@Configuration
class OrderTransactionConfig {
    @Bean("jpaTransactionManager")
    JpaTransactionManager jpaTransactionManager(EntityManagerFactory emf) {
        return new JpaTransactionManager(emf);
    }
}

@Service
@RequiredArgsConstructor
class OrderService {
    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, OrderCreated> kafkaTemplate;

    @Transactional(transactionManager = "jpaTransactionManager")
    public void processAndPublish(OrderCommand cmd) {
        Order order = orderRepository.save(new Order(cmd));
        kafkaTemplate.send("orders", order.getId().toString(), new OrderCreated(order));
    }
}
```

При успехе коммит БД предшествует коммиту Kafka. Если второй коммит вернул подтверждённый отказ и Kafka-транзакция прервана, вызывающая сторона получает исключение, строка заказа остаётся в БД, а `read_committed` не получит событие. При таймауте с неопределённым исходом нельзя заключить по исключению, был ли Kafka-коммит. Для долговечного намерения публикации сохраняют бизнес-данные и запись transactional outbox в одной транзакции БД. Отдельный отправитель повторяет публикацию, а получатель учитывает возможные дубликаты.

`ChainedKafkaTransactionManager` устарел с 2.7. Класс есть в исходниках 3.0.0 и API 4.1.1.

- [Spring Kafka 3.3, транзакции и синхронизация](https://docs.spring.io/spring-kafka/reference/3.3/kafka/transactions.html)
- [Spring Kafka 3.3, EOS](https://docs.spring.io/spring-kafka/reference/3.3/kafka/exactly-once.html)
- [Spring Boot 3.5.16, условие создания JPA-менеджера](https://github.com/spring-projects/spring-boot/blob/v3.5.16/spring-boot-project/spring-boot-autoconfigure/src/main/java/org/springframework/boot/autoconfigure/orm/jpa/JpaBaseConfiguration.java#L89)

## Q8. Как настроить Kafka Listener для конкурентного чтения?

Параллелизм задаётся параметром `concurrency` — это число потоков-консьюмеров внутри одного экземпляра приложения. Каждый поток берёт свой набор партиций, и они обрабатываются независимо. Установить можно на фабрике (`setConcurrency(3)`) или прямо в аннотации (`concurrency = "3"`).

В примере у топика `orders` три партиции. В группе `order-service` работает один экземпляр приложения, и группа читает только этот топик.

```java
// Обычная группа order-service подписана только на orders (3 партиции).
// Сейчас работает один экземпляр приложения. Что изменит четвёртый consumer?
@Bean
public ConcurrentKafkaListenerContainerFactory<String, OrderEvent> factory(
        ConsumerFactory<String, OrderEvent> cf) {
    ConcurrentKafkaListenerContainerFactory<String, OrderEvent> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(cf);
    factory.setConcurrency(3);
    factory.setCommonErrorHandler(new DefaultErrorHandler(new FixedBackOff(1000L, 2L)));
    factory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL);
    return factory;
}

@KafkaListener(topics = "orders", groupId = "order-service", containerFactory = "factory")
public void handle(OrderEvent event, Acknowledgment ack) {
    processOrder(event);
    ack.acknowledge();
}
```

После распределения партиций каждый из трёх потребителей получает по одной. Четвёртый потребитель в этой группе остался бы без партиции.

При `AckMode.MANUAL` вызов `acknowledge()` передаёт подтверждение контейнеру, который фиксирует offsets по правилам пакетного коммита. Если `processOrder` выбрасывает исключение, оно доходит до `DefaultErrorHandler`. Для ошибок, допускающих повтор, политика выше даёт до двух повторов с паузой в секунду. После исчерпания применяется стандартный recoverer, который журналирует запись. Для публикации в DLT нужен явно настроенный recoverer, как в Q5. Если перехватить исключение внутри метода, контейнер его не увидит. Само отсутствие ack не заставляет потребителя немедленно перечитать запись.

## Q9. Как управлять offset коммитами?

> [!quiz-input]
> ```text
> Нетранзакционный record listener. enable.auto.commit=false.
> Один poll вернул offsets 10 и 11 из orders-2.
> Предыдущая позиция группы 10. Сравните сбой до и после коммита.
> Для ручного режима дополнительно сравните ack для 11 до ack для 10
> при выключенном и при включённом asyncAcks.
> ```

Offset — это «закладка» в партиции: при коммите вы сообщаете брокеру, с какой позиции этой группы нужно продолжить чтение. После записи с offset 10 коммитят позицию 11. Если консьюмер упадёт, после перезапуска он продолжит с последнего закоммиченного offset. Поэтому **когда именно коммитить** — это компромисс между «at-least-once» (закоммитить после обработки → при сбое сообщение перечитается) и «at-most-once» (закоммитить до обработки → при сбое потеряется).

В Spring Kafka момент коммита определяется режимом `AckMode`. Первым шагом отключают авто-коммит Kafka-клиента (`enable-auto-commit: false`) и отдают управление контейнеру:

| AckMode | Поведение |
|---------|-----------|
| `BATCH` (default) | Коммит после обработки пачки записей |
| `RECORD` | Коммит после каждой записи |
| `MANUAL` | Ручной вызов `ack.acknowledge()` |
| `MANUAL_IMMEDIATE` | На consumer thread вызов `acknowledge()` сразу инициирует коммит. Из другого потока подтверждение ставится в очередь |
| `TIME` | После обработки записей из `poll()`, если прошёл заданный интервал `ackTime` |
| `COUNT` | После обработки записей из `poll()`, если набралось `ackCount` записей |

```yaml
spring:
  kafka:
    consumer:
      enable-auto-commit: false
      auto-offset-reset: earliest  # или latest
```

Если записи 10 и 11 пришли в одном `poll()`, порядок ручных подтверждений важен. Без `asyncAcks` ack для 11 при незавершённой 10 может зафиксировать позицию 12. После сбоя запись 10 тогда не будет прочитана этой группой при обычном возобновлении. С `asyncAcks=true` контейнер ждёт ack для 10 перед продвижением позиции и приостанавливает доставку новых записей, пока не получит все подтверждения предыдущего poll. Повтор уже обработанного после сбоя возможен, `nack()` в этом режиме недоступен.

- [Spring Kafka 3.3, AckMode](https://docs.spring.io/spring-kafka/reference/3.3/kafka/receiving-messages/message-listener-container.html)
- [Spring Kafka 3.3, подтверждения вне порядка](https://docs.spring.io/spring-kafka/reference/3.3/kafka/receiving-messages/ooo-commits.html)

## Q10. Как работает сериализация/десериализация в Spring Kafka?

> [!quiz-input]
> ```yaml
> # Spring Kafka 3.x, Jackson 2. Без собственного type mapper.
> spring:
>   kafka:
>     producer:
>       value-serializer: org.springframework.kafka.support.serializer.JsonSerializer
>     consumer:
>       value-deserializer: org.springframework.kafka.support.serializer.JsonDeserializer
>       properties:
>         spring.json.trusted.packages: "com.example.*"
>         spring.json.value.default.type: com.example.OrderEvent
> # Сравните две записи с телом {"orderId":"42","status":"PENDING"}.
> # У первой __TypeId__ отсутствует, у второй он указывает на other.dto.UnknownEvent.
> ```

Kafka хранит и передаёт байты. Сериализатор кодирует значение при отправке, десериализатор восстанавливает его при чтении. Примеры используют `JsonSerializer` и `JsonDeserializer` из Spring Kafka 3.x с Jackson 2. В линейке 4.x для Jackson 3 есть `JacksonJsonSerializer` и `JacksonJsonDeserializer`.

У `JsonDeserializer` есть три разные задачи, которые важно различать:

- **Выбор класса.** По умолчанию десериализатор учитывает заголовок `__TypeId__`. Когда заголовка нет, `spring.json.value.default.type` задаёт целевой тип. Чтобы один DTO использовался и при наличии заголовка, задайте тип явно и отключите использование заголовков.
- **Ограничение разрешённых типов из заголовка.** У штатного mapper базовый список содержит `java.lang` и `java.util`. Настроенные пакеты добавляются к нему. `*` снимает ограничение по пакету. Для доверенного обмена разными DTO можно согласовать явные mapping токенов.
- **Валидация данных.** Проверка пакета относится к разрешению Java-класса. Схему и бизнес-правила проверяют отдельно.

В конфигурации из условия `{"orderId":"42","status":"PENDING"}` без type header читается как `OrderEvent`. Если придёт неизвестный заголовок с типом вне разрешённых пакетов, десериализатор отклонит его, даже при наличии типа по умолчанию.

Для одного DTO настройте фабрику следующим образом. Здесь конфигурация десериализатора задана конструктором и методом `ignoreTypeHeaders()`. В `consumerProps` оставьте клиентские настройки и не дублируйте настройку десериализатора через `spring.json.*`.

```java
JsonDeserializer<OrderEvent> deserializer =
        new JsonDeserializer<>(OrderEvent.class).ignoreTypeHeaders();

ConsumerFactory<String, OrderEvent> consumerFactory =
        new DefaultKafkaConsumerFactory<>(consumerProps, new StringDeserializer(), deserializer);
```

Если в одном топике два типа, например `created` и `cancelled`, настройте на продюсере и консьюмере `spring.json.type.mapping` со значением `created:com.example.OrderCreated,cancelled:com.example.OrderCancelled`. На стороне чтения используйте заголовки и настройте consumer для этих типов. Один токен может обозначать разные совместимые Java-классы на разных сторонах.

- [Spring Kafka 3.3, JSON SerDes](https://docs.spring.io/spring-kafka/reference/3.3/kafka/serdes.html)
- [Spring Kafka 4.1, JSON SerDes](https://docs.spring.io/spring-kafka/reference/4.1/kafka/serdes.html)

## Q11. Как тестировать Spring Kafka без отдельного кластера?

> [!quiz-input]
> ```text
> Spring Boot 3.5, Spring Kafka 3.3.x. Отдельного кластера и Docker нет.
> Интеграционный тест должен пройти путь KafkaTemplate → брокер → listener.
> У listener новый groupId, сохранённых offsets нет, auto.offset.reset=latest.
> Запись может попасть в топик до первой установки позиции потребителя.
> Как настроить тест, чтобы проверить обработку записи с новым UUID?
> ```

<a id="q11-как-тестировать-spring-kafka-без-реального-брокера"></a>

`@EmbeddedKafka` из `spring-kafka-test` запускает Kafka-брокер в JVM теста. Это позволяет проверить путь producer → broker → listener без Docker и отдельного кластера. Для unit-теста логики метода достаточно вызова с тестовым событием и заглушками, если проверять транспорт не требуется. Testcontainers подходит, если важно отдельно запустить выбранный серверный образ Kafka.

Критичная гонка возникает при новом `groupId` и `auto.offset.reset=latest`. Если запись уже попала в журнал до выбора начальной позиции у группы, listener может её пропустить. В примере изолированный однопартиционный топик, новая тестовая группа с `earliest` и явное ожидание назначения. Тест дожидается результата публикации с таймаутом, затем отдельно проверяет эффект обработки по новому UUID. Awaitility ограничивает ожидание и проверяет фактическое условие.

```xml
<dependency>
  <groupId>org.springframework.kafka</groupId>
  <artifactId>spring-kafka-test</artifactId>
  <scope>test</scope>
</dependency>
```

В тестовом приложении listener имеет `id="ordersListener"`, подписан на `orders` и берёт `groupId` из `spring.kafka.consumer.group-id`. Для приложения из примера уже настроены JSON-сериализация `OrderEvent` и `OrderService.findById`. KRaft-брокер сам выбирает порт. Аннотация явно передаёт адрес в свойство Boot. Начиная с Spring Kafka 3.0.10 эта привязка используется по умолчанию.

```java
@SpringBootTest(properties = "spring.kafka.consumer.auto-offset-reset=earliest")
@EmbeddedKafka(
    kraft = true,
    partitions = 1,
    topics = {"orders", "orders.DLT"},
    bootstrapServersProperty = "spring.kafka.bootstrap-servers"
)
class OrderConsumerTest {
    @DynamicPropertySource
    static void consumerGroup(DynamicPropertyRegistry properties) {
        String groupId = "orders-test-" + UUID.randomUUID();
        properties.add("spring.kafka.consumer.group-id", () -> groupId);
    }

    @Autowired
    private KafkaTemplate<String, OrderEvent> template;
    @Autowired
    private KafkaListenerEndpointRegistry registry;
    @Autowired
    private OrderService orderService;

    @Test
    void shouldProcessOrderEvent() throws Exception {
        var container = Objects.requireNonNull(registry.getListenerContainer("ordersListener"));
        ContainerTestUtils.waitForAssignment(container, 1);

        OrderEvent event = new OrderEvent(UUID.randomUUID(), "PENDING");
        template.send("orders", event.orderId().toString(), event).get(5, SECONDS);

        await().atMost(5, SECONDS).until(() ->
            orderService.findById(event.orderId()).isPresent());
    }
}
```

- [Spring Kafka 3.3, Embedded Kafka и тестовые утилиты](https://docs.spring.io/spring-kafka/reference/3.3/testing.html)
- [Kafka, auto.offset.reset](https://kafka.apache.org/41/configuration/consumer-configs/#consumerconfigs_auto.offset.reset)

## Q12. Что такое Kafka Streams в контексте Spring?

Kafka Streams — это библиотека для потоковой обработки «топик → топик»: вы описываете цепочку преобразований (фильтр, map, агрегация, join), и она непрерывно гоняет данные из входных топиков в выходные. В отличие от `@KafkaListener`, где вы сами пишете императивный обработчик, здесь декларативно задаётся топология, а состояние агрегаций (счётчики, join'ы) Streams хранит в локальных state store и реплицирует в Kafka.

Spring подключает её через `@EnableKafkaStreams` и `StreamsBuilderFactoryBean`: фреймворк сам поднимает и останавливает `KafkaStreams` по жизненному циклу контекста, а вам остаётся объявить бины `KStream`/`KTable` с нужной топологией. В примере две ветки: фильтр по статусу `COMPLETED` и `count` по ключу среди всех ненулевых событий. Kafka Streams 4.1 без настройки не задаёт default SerDes для ключа и значения. Укажите типы на источнике, выходах и в агрегации, где счётчик хранится как `Long`. В примере Spring Kafka 3.x с Jackson 2, ключи строковые, значения `null` отфильтровываются.

**Когда применять:** агрегации, оконные вычисления, join потоков, enrichment. Для простой обработки «получил — записал в БД» это избыточно — там достаточно обычного `@KafkaListener`.

```java
// Kafka Streams 4.1 API, Spring Kafka 3.x с Jackson 2.
// Состояние пустое. С ключом "42" поступают PENDING и COMPLETED, в таком порядке.
// Кэш состояния включён. Сравните итог веток и промежуточные записи.
@Configuration
@EnableKafkaStreams
public class KafkaStreamsConfig {

    @Bean(name = KafkaStreamsDefaultConfiguration.DEFAULT_STREAMS_CONFIG_BEAN_NAME)
    public KafkaStreamsConfiguration streamsConfig() {
        return new KafkaStreamsConfiguration(Map.of(
            StreamsConfig.APPLICATION_ID_CONFIG, "orders-processor",
            StreamsConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092"
        ));
    }

    @Bean
    public KStream<String, OrderEvent> orderStream(StreamsBuilder builder) {
        Serde<String> keySerde = Serdes.String();
        Serde<OrderEvent> orderSerde = new JsonSerde<>(OrderEvent.class).ignoreTypeHeaders();
        Serde<Long> countSerde = Serdes.Long();

        KStream<String, OrderEvent> stream = builder.stream("orders",
                Consumed.with(keySerde, orderSerde));
        KStream<String, OrderEvent> events = stream.filter((key, value) -> value != null);

        events.filter((key, value) -> "COMPLETED".equals(value.status()))
              .to("completed-orders", Produced.with(keySerde, orderSerde));

        events.groupByKey(Grouped.with(keySerde, orderSerde))
              .count(Materialized.with(keySerde, countSerde))
              .toStream()
              .to("order-counts", Produced.with(keySerde, countSerde));

        return stream;
    }
}
```

Если с пустого состояния пришли `42/PENDING` и `42/COMPLETED`, в `completed-orders` попадёт только вторая запись. Итоговое значение в `order-counts` для ключа `42` равно `2L`. При включённом кэше промежуточное значение `1L` может не выйти отдельно.

- [Kafka Streams 4.1, конфигурация SerDes](https://kafka.apache.org/41/streams/developer-guide/config-streams/#default-value-serde)

## Q13. Какие стратегии обеспечения порядка сообщений есть в Kafka?

> [!quiz-input]
> ```text
> critical-orders имеет одну партицию. orders имеет три партиции.
> Один producer с включённой идемпотентностью использует стандартный
> выбор партиции по сериализованному ключу и не указывает partition явно.
> Он отправляет Created, затем Paid с одинаковым ключом customer-42 в orders.
> Сравните стабильное разбиение и добавление партиций между отправками.
> Что отдельно задаёт @KafkaListener с явным назначением partition 0?
> ```

Kafka гарантирует порядок **только внутри одной партиции**, а не по топику целиком. Значит, чтобы связанные события (например, по одному заказу) обрабатывались строго по порядку, нужно гарантировать, что они попадут в одну и ту же партицию. Отсюда стратегии:

- **Одна партиция на топик** — абсолютный порядок для всех сообщений, но и потолок параллелизма единица: пропускная способность низкая. Подходит для небольших критичных потоков.
- **Партиционирование по ключу (основной приём)** — отправляем связанные события с одинаковым ключом (`customerId`, `orderId`). При стандартном партиционировании по ключу одинаковые сериализованные ключи направляются в одну партицию, пока набор партиций стабилен. Разные ключи могут распределяться по разным партициям. Лучший баланс порядка и throughput.
- **Sequence-номер в заголовке** — пробрасываем порядковый номер, чтобы потребитель мог сам обнаружить пропуск или переупорядочить. Применяют, когда строгий порядок на стороне продюсера обеспечить нельзя.

**Подводный камень:** при включённых повторах без идемпотентности продюсер может переставить сообщения местами (см. Q14). Потребитель читает записи партиции в порядке журнала. Чтобы этот порядок совпадал с порядком отправки при повторах, важны настройки продюсера.

В первом сценарии топик `critical-orders` создан с одной партицией. Единственная партиция ограничивает маршрут записей. Явное назначение в `@KafkaListener` лишь выбирает партицию для этого читателя и применимо также к многопартиционному топику. Без принудительного seek читатель использует сохранённую позицию группы, а при её отсутствии срабатывает `auto.offset.reset`. Явный `initialOffset = "0"` в `@PartitionOffset` задаёт стартовый seek и может повторно прочитать запись 0 при новом старте, даже если сохранена позиция 11.

```java
@KafkaListener(topicPartitions = @TopicPartition(
        topic = "critical-orders",
        partitions = "0"), groupId = "critical-order-service")
public void handleCritical(OrderEvent event) {
    processOrder(event);
}
```

```java

// 2. Одинаковый ключ для связанных сообщений (partition per key)
kafkaTemplate.send("orders", "customer-42", created);
kafkaTemplate.send("orders", "customer-42", paid);

// 3. Заголовки для отслеживания порядка
ProducerRecord<String, OrderEvent> record = new ProducerRecord<>("orders", event.orderId().toString(), event);
record.headers().add(new RecordHeader("sequence", ByteBuffer.allocate(8).putLong(sequence).array()));
kafkaTemplate.send(record);
```

При увеличении числа партиций между отправками маршрут ключа может измениться. Если два независимых producer пишут в одну партицию, порядок журнала отражает порядок записи брокером. Чтобы он соответствовал бизнес-порядку событий, приложению нужен отдельный контракт упорядочивания, например последовательность для конкретного заказа.

## Q14. Как настроить idempotent producer?

> [!quiz-input]
> ```yaml
> # Kafka Clients 4.1. Настройки переданы при создании producer.
> spring:
>   kafka:
>     producer:
>       acks: 1
>       retries: 3
>       properties:
>         enable.idempotence: true
>         max.in.flight.requests.per.connection: 5
> # Какой результат даст эта конфигурация?
> # Чем внутренний retry batch отличается от второго прикладного send?
> ```

Идемпотентный producer предотвращает дубли при внутренних повторах отправки. Если брокер уже записал batch, но подтверждение потерялось, повтор того же batch распознаётся по producer ID, epoch и номерам последовательности в рамках партиции. Для допустимых настроек сохраняется порядок при повторах.

При явном `enable.idempotence=true` в Kafka Clients 4.1 нужны `acks=all`, `retries>0` и `max.in.flight.requests.per.connection<=5`. В условии явно задан конфликтующий `acks=1`. При создании продюсера конфигурация отклоняется с `ConfigException`. Если идемпотентность оставлена неявной, конфликтующий параметр может отключить её. Рабочий пример:

```yaml
spring:
  kafka:
    producer:
      acks: all
      retries: 3
      properties:
        enable.idempotence: true
        max.in.flight.requests.per.connection: 5
```

Второй прикладной вызов `send` с тем же ключом считается новой отправкой. Идемпотентность Kafka действует для внутренних повторов producer в рамках его сессии. Транзакции дают атомарный исход нескольких записей (Q7), а дедупликация бизнес-событий требует отдельного контракта.

- [Kafka Clients 4.1, настройки продюсера](https://kafka.apache.org/41/configuration/producer-configs/#producerconfigs_enable.idempotence)

## Q15. Как работает Pause/Resume для @KafkaListener?

> [!quiz-input]
> ```text
> Spring Kafka 3.3.x. Нетранзакционный record listener с AckMode.BATCH.
> Один poll вернул orders-0@10, orders-0@11 и orders-1@20.
> На записи 10 listener вызывает pausePartition(orders-0)
> и возвращается без бизнес-обработки. Остальные вызовы успешны,
> ошибок коммита нет. После паузы вызывают resumePartition(orders-0).
> Какие записи уже получены, когда изменится выборка и что будет с позицией?
> ```

Pause/Resume управляет выборкой новых сообщений. Контейнер продолжает вызывать `poll()` и остаётся в группе, если соблюдаются остальные условия её работы. Внешний ребаланс всё ещё возможен. Вызов `pausePartition` ставит запрос на паузу партиции, который применяется перед следующим `poll()`. Уже вычитанная пачка остаётся у контейнера. После применения паузы другие назначенные партиции продолжают читаться.

В примере из условия возврат из record listener без обработки выглядит для контейнера как успешный вызов. В `BATCH` после обработки всей пачки позиция `orders-0` может продвинуться до 12. Простое `resumePartition` не возвращает потребителя к записи 10. Если обработку уже вычитанных записей нужно отложить, используйте явную политику повторной доставки, например выброс исключения с настроенным обработчиком ошибок, который возвращает запись на повтор. Учитывайте, что по исчерпании повторов политика recovery может продвинуть позицию.

Для backpressure удобно запрашивать паузу отдельным вызовом при изменении доступности зависимости. В листенере уже полученные записи проходят обычную обработку и обработчик ошибок. После восстановления возобновите соответствующий контейнер или партицию:

```java
@RequiredArgsConstructor
class OrdersConsumptionControl {
    private final KafkaListenerEndpointRegistry registry;

    public void pauseOrders() {
        container().pause();
    }

    public void resumeOrders() {
        container().resume();
    }

    public void pauseOrdersPartition(int partition) {
        container().pausePartition(new TopicPartition("orders", partition));
    }

    public void resumeOrdersPartition(int partition) {
        container().resumePartition(new TopicPartition("orders", partition));
    }

    private MessageListenerContainer container() {
        return Objects.requireNonNull(registry.getListenerContainer("ordersContainer"));
    }
}
```

При общей паузе `pauseImmediate=true` контейнер может приостановить доставку после текущей записи и сохранить остаток уже вычитанной пачки до resume. Этот параметр относится к паузе контейнера. Вызов `pausePartition` не отменяет текущую запись и не включает такое поведение для отдельно выбранной партиции.

- [Spring Kafka 3.3, пауза и возобновление контейнера](https://docs.spring.io/spring-kafka/reference/3.3/kafka/pause-resume.html)
- [Spring Kafka 3.3, пауза и возобновление партиций](https://docs.spring.io/spring-kafka/reference/3.3/kafka/pause-resume-partitions.html)

## See also

- [Apache Kafka](../../messaging/kafka-interview.md) — основы Kafka: partitions, offsets, consumer groups, delivery semantics
- [Spring Boot](spring-boot-interview.md) — auto-configuration, Spring Boot starters
- [Spring @Transactional](spring-transaction-interview.md) (выбор менеджера и синхронизация Kafka с JPA)
- [Spring Retry](spring-retry-interview.md) — retry в Kafka listeners через DefaultErrorHandler
- [Spring Modulith](spring-modulith-interview.md) — ApplicationEvents как альтернатива Kafka в монолите
- [Spring WebFlux](spring-webflux-interview.md) — реактивный стек с ReactiveKafkaConsumerTemplate
- [Spring Testing](spring-testing-interview.md) — @EmbeddedKafka для интеграционных тестов
- [Message Brokers](../../messaging/message-brokers-comparison-interview.md) — сравнение Kafka, RabbitMQ, Pulsar
- [Spring Events](spring-events-interview.md) — ApplicationEventPublisher как лёгкая альтернатива
- [Resilience4j](resilience4j-interview.md) — circuit breaker для Kafka producers
