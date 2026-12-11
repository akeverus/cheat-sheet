---
title: "Вопросы на собеседовании: Паттерны масштабируемости"
description: "Краткие ответы по масштабированию: vertical/horizontal scale, cache/sharding/queues, CQRS, connection pooling, autoscaling, backpressure, SLO и эксплуатационные компромиссы."
tags:
  - interview
  - architecture
  - scalability-patterns-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Паттерны масштабируемости"
  - "Scalability patterns interview"
  - "Масштабирование Java"
prerequisites: []
next: []
updated: "2026-05-08"
---
# Вопросы на собеседовании: Паттерны масштабируемости

Комплексное руководство по вопросам собеседования на тему паттернов масштабируемости для Senior Java Developer. Охватывает горизонтальное и вертикальное масштабирование, кэширование, шардирование, асинхронную обработку, `CQRS`, автоскейлинг и мониторинг.

## Полезные ссылки

### Официальная документация

- [Scalability (Martin Fowler)](https://martinfowler.com/articles/scalability.html) — обзор подходов к масштабированию
- [Designing Data-Intensive Applications (O'Reilly)](https://www.oreilly.com/library/view/designing-data-intensive-applications/9781491903063/) — фундаментальная книга по проектированию масштабируемых систем
- [A Guide To Caching in Spring (Baeldung)](https://www.baeldung.com/spring-cache-tutorial) — кэширование в `Spring`
- [Guide to Resilience4j With Spring Boot (Baeldung)](https://www.baeldung.com/spring-boot-resilience4j) — `Circuit Breaker` и `Rate Limiter`
- [CQRS and Event Sourcing in Java (Baeldung)](https://www.baeldung.com/cqrs-event-sourcing-java) — паттерн `CQRS`
- [Configuring a Hikari Connection Pool with Spring Boot (Baeldung)](https://www.baeldung.com/spring-boot-hikari) — пул соединений `HikariCP`
- [Rate Limiting a Spring API Using Bucket4j (Baeldung)](https://www.baeldung.com/spring-bucket4j) — ограничение частоты запросов
- [Guide to Spring Session (Baeldung)](https://www.baeldung.com/spring-session) — внешнее хранение сессий

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы масштабирования**
- [Q1. (!) Что такое вертикальное и горизонтальное масштабирование?](#q1--что-такое-вертикальное-и-горизонтальное-масштабирование)
- [Q2. (!) Почему для горизонтального масштабирования приложение должно быть stateless?](#q2--почему-для-горизонтального-масштабирования-приложение-должно-быть-stateless)
- [Q3. Когда предпочтительнее вертикальное, а когда горизонтальное масштабирование?](#q3-когда-предпочтительнее-вертикальное-а-когда-горизонтальное-масштабирование)
- [Q4. Что такое эластичное масштабирование (autoscaling)?](#q4-что-такое-эластичное-масштабирование-autoscaling)
- [Q5. Что такое узкое место (bottleneck) и как его выявлять?](#q5-что-такое-узкое-место-bottleneck-и-как-его-выявлять)

**Кэширование**
- [Q6. (!) Как кэширование помогает масштабированию?](#q6--как-кэширование-помогает-масштабированию)
- [Q7. Как реализовать двухуровневый кэш в Spring Boot?](#q7-как-реализовать-двухуровневый-кэш-в-spring-boot)
- [Q8. Какие стратегии инвалидации кэша существуют?](#q8-какие-стратегии-инвалидации-кэша-существуют)

**Шардирование и партиционирование**
- [Q9. (!) Что такое шардирование и когда его применять?](#q9--что-такое-шардирование-и-когда-его-применять)
- [Q10. Что такое «горячая партиция» / «горячий шард» и как избежать?](#q10-что-такое-горячая-партиция--горячий-шард-и-как-избежать)
- [Q11. Чем отличается шардирование от партиционирования таблиц?](#q11-чем-отличается-шардирование-от-партиционирования-таблиц)

**Асинхронность и очереди**
- [Q12. (!) Как асинхронность и очереди помогают масштабированию?](#q12--как-асинхронность-и-очереди-помогают-масштабированию)
- [Q13. Что такое backpressure и зачем он нужен?](#q13-что-такое-backpressure-и-зачем-он-нужен)
- [Q14. Как масштабировать обработку очередей (Kafka, RabbitMQ)?](#q14-как-масштабировать-обработку-очередей-kafka-rabbitmq)

**Репликация и CQRS**
- [Q15. (!) Что такое read replica и как это помогает масштабировать чтение?](#q15--что-такое-read-replica-и-как-это-помогает-масштабировать-чтение)
- [Q16. (!) Что такое CQRS в контексте масштабирования?](#q16--что-такое-cqrs-в-контексте-масштабирования)
- [Q17. Как масштабировать запись (write scaling)?](#q17-как-масштабировать-запись-write-scaling)

**Устойчивость и защита от перегрузок**
- [Q18. (!) Что такое circuit breaker и как он связан с масштабируемостью?](#q18--что-такое-circuit-breaker-и-как-он-связан-с-масштабируемостью)
- [Q19. (!) Что такое rate limiting и как он помогает при масштабировании?](#q19--что-такое-rate-limiting-и-как-он-помогает-при-масштабировании)
- [Q20. Что такое bulkhead pattern и как он предотвращает каскадные сбои?](#q20-что-такое-bulkhead-pattern-и-как-он-предотвращает-каскадные-сбои)
- [Q21. Как таймауты и retry-стратегии влияют на масштабируемость?](#q21-как-таймауты-и-retry-стратегии-влияют-на-масштабируемость)

**Мониторинг и SLO**
- [Q22. Как мониторинг связан с масштабируемостью?](#q22-как-мониторинг-связан-с-масштабируемостью)
- [Q23. Что такое SLO и как он связан с масштабированием?](#q23-что-такое-slo-и-как-он-связан-с-масштабированием)

**Автоскейлинг и проектирование**
- [Q24. Что такое auto-scaling по кастомным метрикам?](#q24-что-такое-auto-scaling-по-кастомным-метрикам)
- [Q25. (!) Как проектировать приложение для горизонтального масштабирования с первого дня?](#q25--как-проектировать-приложение-для-горизонтального-масштабирования-с-первого-дня)
- [Q26. Что такое scale to zero и когда его используют?](#q26-что-такое-scale-to-zero-и-когда-его-используют)

**Масштабирование БД и инфраструктуры**
- [Q27. (!) Как масштабировать базу данных?](#q27--как-масштабировать-базу-данных)
- [Q28. Что такое вертикальное масштабирование БД и его ограничения?](#q28-что-такое-вертикальное-масштабирование-бд-и-его-ограничения)
- [Q29. (!) Что такое connection pooling и как он связан с масштабированием?](#q29--что-такое-connection-pooling-и-как-он-связан-с-масштабированием)
- [Q30. Что такое database connection limit и как с ним работать?](#q30-что-такое-database-connection-limit-и-как-с-ним-работать)
- [Q31. Как масштабировать поиск и полнотекстовый индекс?](#q31-как-масштабировать-поиск-и-полнотекстовый-индекс)

**Продвинутые темы**
- [Q32. Как масштабировать микросервисы?](#q32-как-масштабировать-микросервисы)
- [Q33. Что такое data partitioning strategies и как выбрать ключ шардирования?](#q33-что-такое-data-partitioning-strategies-и-как-выбрать-ключ-шардирования)
- [Q34. Как тестировать масштабируемость?](#q34-как-тестировать-масштабируемость)
- [Q35. Что такое capacity planning и как он связан с масштабированием?](#q35-что-такое-capacity-planning-и-как-он-связан-с-масштабированием)
- [Q36. Что такое chaos engineering в контексте масштабируемости?](#q36-что-такое-chaos-engineering-в-контексте-масштабируемости)

**Продвинутые паттерны масштабирования**
- [Q37. (!) Что такое Fan-out и Fan-in паттерны масштабирования?](#q37--что-такое-fan-out-и-fan-in-паттерны-масштабирования)
- [Q38. Что такое Write-Behind (Write-Back) кэширование?](#q38-что-такое-write-behind-write-back-кэширование)
- [Q39. (!) Что такое Cell-Based Architecture?](#q39--что-такое-cell-based-architecture)
- [Q40. Как масштабировать систему в нескольких регионах (Multi-Region)?](#q40-как-масштабировать-систему-в-нескольких-регионах-multi-region)
- [Q41. Как предотвратить hotspot при шардировании?](#q41-как-предотвратить-hotspot-при-шардировании)

---

Паттерны масштабируемости — способы увеличить производительность и пропускную способность системы при росте нагрузки. Масштабирование может быть вертикальным (увеличение ресурсов одного узла) или горизонтальным (добавление узлов). На собеседовании Senior Java Developer ожидают понимание: горизонтальное и вертикальное масштабирование; stateless vs stateful; кэширование, шардирование, асинхронность; автоскейлинг и мониторинг; типичные узкие места и их устранение.

## Q1. (!) Что такое вертикальное и горизонтальное масштабирование?

```mermaid
flowchart LR
    A1["A до: 1 сервер, 2 CPU и 4 GB"] --> A2["A после: 1 сервер, 16 CPU и 64 GB"]
    B1["B до: 1 сервер, 2 CPU и 4 GB"] --> B2["B после: 3 сервера, каждый с 2 CPU и 4 GB"]
```

Это два способа нарастить производительность: вертикальное (`scale up`) делает один узел мощнее, горизонтальное (`scale out`) добавляет новые узлы. Предел первого подхода задаёт доступная мощность одной машины. Предел второго зависит от общих ресурсов и способности распределить работу между узлами.

**Вертикальное масштабирование** (`scale up`) — увеличение ресурсов одного узла (`CPU`, память, диск).
- **Плюсы:** простота, не нужно менять архитектуру.
- **Минусы:** ограниченный потолок, `single point of failure`, дороже с определённого размера.
- **Когда применять:** БД и компоненты, которые сложно шардировать, или умеренная нагрузка.

**Горизонтальное масштабирование** (`scale out`) — добавление новых узлов в систему.
- **Плюсы:** возможность распределить нагрузку и пережить отказ отдельного узла.
- **Минусы:** нужно распределять нагрузку и управлять состоянием, согласованностью данных и отказами.
- **Когда применять:** веб-приложения, микросервисы, воркеры очередей. Масштабируется добавлением реплик за [балансировщиком](load-balancing-interview.md) (`Kubernetes Deployment`, облачные группы).

```mermaid
graph LR
    subgraph "Вертикальное (Scale Up)"
        A1[Сервер 2 CPU / 4 GB] -->|upgrade| A2[Сервер 16 CPU / 64 GB]
    end
    subgraph "Горизонтальное (Scale Out)"
        LB[Load Balancer] --> B1[Instance 1]
        LB --> B2[Instance 2]
        LB --> B3[Instance N]
    end
```

| Характеристика | Вертикальное | Горизонтальное |
|----------------|-------------|----------------|
| Сложность | Низкая | Высокая |
| Потолок | Ограничен оборудованием | Зависит от общих ресурсов |
| Отказоустойчивость | `SPOF` | Высокая |
| Стоимость | Цена конфигурации узла | Цена узлов и координации |
| Downtime при масштабировании | Возможен при замене узла | Зависит от запаса ёмкости и развёртывания |

## Q2. (!) Почему для горизонтального масштабирования приложение должно быть stateless?

Потому что любой запрос должен обрабатываться любым узлом — иначе нельзя свободно добавлять и убирать узлы. **Stateless** означает, что сервер не хранит состояние запроса между вызовами: вся информация либо приходит в запросе, либо лежит во внешнем хранилище.

В **stateful**-варианте (сессии в памяти) запросы одного пользователя обязаны попадать на тот же узел (`sticky session`). Это усложняет [балансировку](load-balancing-interview.md) и ломает равномерное распределение при добавлении или удалении узлов.

Решение — вынести состояние в общее хранилище ([Redis](../databases/redis-interview.md), БД, кэш). Тогда:
- **Добавление узла:** новый инстанс сразу получает долю трафика. В stateful-системе часть сессий пришлось бы мигрировать, иначе они теряются.
- **Падение узла:** затронуты только активные на нём запросы; сессии в `Redis` остаются доступны с других узлов. В stateful-системе упали бы все сессии этого узла.

**Пример — `Spring Session` с `Redis`:**

```java
@Configuration
@EnableRedisHttpSession(maxInactiveIntervalInSeconds = 1800)
public class SessionConfig {

    @Bean
    public LettuceConnectionFactory connectionFactory() {
        return new LettuceConnectionFactory("redis-host", 6379);
    }
}
```

```yaml
# application.yml
spring:
  session:
    store-type: redis
  data:
    redis:
      host: redis-host
      port: 6379
```

С `spring-session-data-redis` серия запросов с одним session cookie обрабатывается разными инстансами — сессия подгружается из `Redis` по id. Без него при масштабировании до N инстансов пришлось бы держать `sticky session` и терять сессии при падении узла.

```mermaid
graph LR
    C[Client] --> LB[Load Balancer]
    LB --> S1[Instance 1]
    LB --> S2[Instance 2]
    LB --> S3[Instance 3]
    S1 --> R[(Redis — Sessions)]
    S2 --> R
    S3 --> R
```

## Q3. Когда предпочтительнее вертикальное, а когда горизонтальное масштабирование?

Короткое правило: **вертикально** — пока проще докупить ресурсов одной машине; **горизонтально** — как только нужен рост без потолка и отказоустойчивость.

**Вертикальное** выбирают, когда:
- нагрузка умеренная и одного мощного узла достаточно;
- код нельзя свободно менять (legacy);
- компонент сложно шардировать (монолитная БД, stateful-системы).

**Горизонтальное** выбирают, когда:
- нужен рост без потолка;
- это веб-приложения и [микросервисы](microservices-interview.md);
- важны отказоустойчивость и эластичность (автоскейлинг).

На практике подходы комбинируют: приложение масштабируют горизонтально, а БД — сначала вертикально и через `read replicas`, и только затем шардируют.

| Сценарий | Рекомендация |
|----------|-------------|
| БД до исчерпания возможностей одного инстанса | Вертикально |
| Legacy-приложение без рефакторинга | Вертикально |
| `API` и stateless веб-сервисы | Горизонтально |
| Воркеры [Kafka](../messaging/kafka-interview.md) / `RabbitMQ` | Горизонтально |
| `Read replicas` БД | Горизонтально |

## Q4. Что такое эластичное масштабирование (autoscaling)?

Эластичное масштабирование — автоматическое добавление и удаление узлов в зависимости от метрик (`CPU`, память, длина очереди, `latency`). Система сама расширяется под пик и сворачивается, когда нагрузка спадает, — платишь только за реально нужные ресурсы. В [Kubernetes](../devops/kubernetes-interview.md) это `HPA` (`Horizontal Pod Autoscaler`) по `CPU`/памяти или кастомным метрикам; в облаках — группы автоскейлинга.

**Рекомендация:** опираться на метрику, которая реально отражает деградацию `SLO` (`latency`, `lag`, `queue depth`), а не только на `CPU`. `CPU` может быть низким, пока сервис тормозит из-за БД или внешнего вызова.

**Подводные камни** — пороги и тайминг:
- слишком агрессивное масштабирование вверх при коротких пиках плодит лишние инстансы;
- слишком медленное — даёт рост `latency`;
- ограничение `min`/`max` инстансов защищает от обоих краёв.

Период усреднения и окно стабилизации (`stabilizationWindowSeconds`) сглаживают колебания, чтобы автоскейлер не «дёргался» туда-сюда.

## Q5. Что такое узкое место (bottleneck) и как его выявлять?

Узкое место — самый медленный ресурс или компонент в цепочке: именно он, а не сумма всех остальных, определяет максимальный throughput системы. Расширять что-то другое бесполезно, пока не устранено узкое место — работает «закон самого слабого звена».

Как выявлять (от дешёвого к дорогому):
1. **Профилирование** — `CPU`, память, `GC`, потоки (см. [профилирование приложений](../performance/application-profiling-interview.md))
2. **Метрики** — `latency` по компонентам, throughput, error rate
3. **Трассировка** — `Jaeger`, `Zipkin`: показывают, какое именно звено в цепочке вызовов тормозит
4. **Нагрузочное тестирование** — постепенно повышают `RPS` и ловят точку насыщения

```mermaid
flowchart LR
    A["Вход: 1000 запросов/с"] --> B["API Gateway: до 1200 запросов/с"]
    B --> C["Сервис: до 800 запросов/с"]
    C -->|"1 вызов БД на запрос, без кеша"| D["БД: до 200 вызовов/с"]
    E["Где первым измерять насыщение?"]
```

Для этого пути предел составляет 200 запросов/с. Сначала измеряют насыщение БД, например загрузку ресурса, время запроса и ожидание в пуле. При длительной перегрузке избыток может накапливаться, отклоняться или уходить в таймауты в зависимости от режима приёма. После изменения повторяют замер. Следующим ограничением может стать сервис.

## Q6. (!) Как кэширование помогает масштабированию?

Кэш перехватывает повторные чтения до того, как они дойдут до источника данных: запрос обслуживается из памяти, а не из БД или внешнего `API`. Это даёт сразу два эффекта — снижает латентность ответа и снимает нагрузку с источника, который обычно и есть узкое место. Часто читаемые данные держат в локальном кэше или распределённом ([Redis](../databases/redis-interview.md)). Подробнее о стратегиях — в [вопросах по кэшированию](caching-strategies-interview.md).

Многоуровневый кэш (`L1` — локальный `Caffeine`, `L2` — `Redis`) поднимает `hit ratio`: чем больше запросов отвечают из кэша, тем меньше доходит до БД. **Ключевые вопросы:** стратегия инвалидации, `TTL` и консистентность — иначе пользователь увидит устаревшие данные.

**Пример — кэширование в `Spring Boot` с `Caffeine`:**

```java
@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager manager = new CaffeineCacheManager("products");
        manager.setCaffeine(Caffeine.newBuilder()
                .maximumSize(10_000)
                .expireAfterWrite(Duration.ofMinutes(5))
                .recordStats());
        return manager;
    }
}

@Service
public class ProductService {

    @Cacheable(value = "products", key = "#productId")
    public Product getProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found"));
    }

    @CacheEvict(value = "products", key = "#product.id")
    public Product updateProduct(Product product) {
        return productRepository.save(product);
    }
}
```

**Подводный камень при масштабировании:** каждый инстанс держит свой локальный кэш, и при обновлении данных остальные инстансы об этом не знают — у них останется устаревшая копия. Чтобы синхронизировать их, используют распределённый кэш или инвалидацию по событиям ([Kafka](../messaging/kafka-interview.md), `Redis Pub/Sub`).

```mermaid
graph TD
    REQ[Запрос] --> L1{L1 Caffeine}
    L1 -->|HIT| RES[Ответ]
    L1 -->|MISS| L2{L2 Redis}
    L2 -->|HIT| RES
    L2 -->|MISS| DB[(Database)]
    DB --> L2
    L2 --> L1
    L1 --> RES
```

## Q7. Как реализовать двухуровневый кэш в Spring Boot?

Идея в каскаде из двух кэшей разной скорости и охвата: `L1` — локальный `Caffeine` в памяти процесса (наносекунды), `L2` — общий `Redis` по сети (миллисекунды). Запрос идёт сверху вниз и останавливается на первом попадании: сначала `L1`, при промахе `L2`, и только при двойном промахе — источник данных. `L1` отсекает сетевые вызовы к `Redis`, `L2` — попадания в БД; вместе они дают высокий `hit ratio`.

```java
@Component
public class TwoLevelCacheManager implements CacheManager {

    private final CaffeineCacheManager l1CacheManager;
    private final RedisCacheManager l2CacheManager;

    public TwoLevelCacheManager(RedisConnectionFactory redisConnectionFactory) {
        // L1: локальный, быстрый, ограниченный размер
        this.l1CacheManager = new CaffeineCacheManager();
        l1CacheManager.setCaffeine(Caffeine.newBuilder()
                .maximumSize(1_000)
                .expireAfterWrite(Duration.ofMinutes(1)));

        // L2: распределённый, больше данных, дольше живёт
        RedisCacheConfiguration redisConfig = RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(10));
        this.l2CacheManager = RedisCacheManager.builder(redisConnectionFactory)
                .cacheDefaults(redisConfig)
                .build();
    }

    @Override
    public Cache getCache(String name) {
        return new TwoLevelCache(
                l1CacheManager.getCache(name),
                l2CacheManager.getCache(name));
    }
    // ...
}
```

**Подводный камень:** инвалидировать нужно оба уровня. `L2` чистится централизованно через `Redis`, но `L1` живёт в памяти каждого инстанса — чтобы все они сбросили локальную копию, рассылают сигнал через `Redis Pub/Sub` или [Kafka](../messaging/kafka-interview.md). Иначе один инстанс отдаст свежие данные, а другой — устаревшие.

## Q8. Какие стратегии инвалидации кэша существуют?

| Стратегия | Описание | Плюсы | Минусы |
|-----------|----------|-------|--------|
| **TTL** | Запись истекает через фиксированное время | Простота | Stale data до истечения |
| **Write-through** | Запись обновляет кэш синхронно | Консистентность | Увеличивает latency записи |
| **Write-behind** | Запись обновляет кэш, БД — асинхронно | Быстрая запись | Риск потери данных |
| **Event-driven** | Кэш инвалидируется по событию | Гибкость | Сложность реализации |
| **Cache-aside** | Приложение явно управляет кэшем | Контроль | Бойлерплейт |

Что выбрать: `TTL` — самый простой и часто достаточный вариант, если допустимо короткое окно устаревших данных. Когда нужна согласованность между многими инстансами, `event-driven`-инвалидация через [Kafka](../messaging/kafka-interview.md) — самый надёжный способ: при изменении данных публикуется событие, и все инстансы-подписчики разом сбрасывают свой локальный кэш.

## Q9. (!) Что такое шардирование и когда его применять?

Шардирование — горизонтальное разделение данных по ключу между несколькими узлами (БД, топики [Kafka](../messaging/kafka-interview.md)). В отличие от реплик (где каждый узел держит полную копию), здесь каждый шард хранит только свою часть данных — поэтому растёт не только пропускная способность, но и общий объём, который можно хранить. Применяют, когда данные или нагрузка на запись перерастают возможности одного узла.

Сердце шардирования — **ключ шардирования**: он определяет, на какой шард попадёт запись. От него зависит равномерность распределения и отсутствие «горячих» шардов. В БД шардируют по доменному ключу (`user_id`, `tenant_id`); в `Kafka` ключ сообщения задаёт партицию.

```mermaid
graph TD
    APP[Application] --> ROUTER{Shard Router}
    ROUTER -->|user_id % 3 = 0| S0[(Shard 0)]
    ROUTER -->|user_id % 3 = 1| S1[(Shard 1)]
    ROUTER -->|user_id % 3 = 2| S2[(Shard 2)]
```

**Пример — маршрутизация по шарду в `Spring`:**

```java
public class ShardRoutingDataSource extends AbstractRoutingDataSource {

    @Override
    protected Object determineCurrentLookupKey() {
        Long userId = ShardContext.getCurrentUserId();
        int shardIndex = (int) (userId % getNumberOfShards());
        return "shard_" + shardIndex;
    }
}

// Использование
@Service
public class UserService {

    public User getUser(Long userId) {
        ShardContext.setCurrentUserId(userId);
        try {
            return userRepository.findById(userId).orElseThrow();
        } finally {
            ShardContext.clear();
        }
    }
}
```

## Q10. Что такое «горячая партиция» / «горячий шард» и как избежать?

```text
Топик orders, 10 партиций, стандартное распределение по ключу user_id.
За минуту user-42 отправляет 8000 событий, остальные 2000 приходят от разных пользователей.
События user-42 допускают обработку в произвольном порядке.
Как разгрузить партицию, сохранив ключи остальных пользователей?
```

**Горячая партиция (шард)** — партиция или шард, на который приходится непропорционально большая доля нагрузки. Смысл шардирования — равномерно размазать нагрузку, а горячий шард сводит его на нет: он становится узким местом, пока остальные простаивают. Возникает, когда один ключ генерирует большую часть трафика.

Решения:
- Пересмотреть ключ шардирования (выбрать с большей кардинальностью)
- Добавить соль (`random suffix`) в ключ для распределения
- Кэшировать горячие данные
- Разделить горячий ключ на несколько логических партиций

**Как это выглядит в `Kafka`.** При фиксированном числе партиций и стандартном распределении одинаковые ключи направляют записи в одну партицию. Увеличение числа партиций само по себе не делит трафик одного ключа. Составной ключ с суффиксом распределяет события, если порядок по пользователю не нужен. При строгом порядке можно ускорить обработку внутри одной партиции или пересмотреть требования к порядку. В БД кеш и реплика разгружают горячий шард, если перегрузка вызвана чтением. [Горячие участки и ключи Bigtable](https://docs.cloud.google.com/bigtable/docs/schema-design)

```java
// Kafka: соль в ключе для распределения горячего пользователя
String key = userId + "-" + ThreadLocalRandom.current().nextInt(10);
kafkaTemplate.send("orders", key, orderEvent);
```

## Q11. Чем отличается шардирование от партиционирования таблиц?

Ключевое различие — где лежат части данных. **Партиционирование** делит таблицу на части внутри одной БД на одном сервере; **шардирование** разносит данные по разным серверам. Отсюда всё остальное: партиционирование не снимает потолок одного узла (это, по сути, оптимизация в рамках вертикального масштабирования), а шардирование даёт горизонтальный рост ценой распределённых транзакций и сложных `JOIN`.

| Характеристика | Шардирование | Партиционирование |
|----------------|-------------|-------------------|
| Размещение данных | Разные серверы | Один сервер |
| Масштабирование | Горизонтальное | Вертикальное |
| Транзакции | Распределённые | Локальные |
| Сложность | Высокая | Средняя |
| `JOIN` между частями | Сложный/невозможный | Прозрачный |

**Партиционирование** — разделение таблицы на части внутри одной БД (по диапазону, хэшу, списку). Ускоряет запросы (сканируется только нужная партиция) и упрощает обслуживание (удаление старых данных = `DROP` партиции), но потолок одного сервера остаётся.

```sql
-- PostgreSQL: партиционирование по диапазону дат
CREATE TABLE orders (
    id BIGINT,
    user_id BIGINT,
    created_at TIMESTAMP,
    total DECIMAL
) PARTITION BY RANGE (created_at);

CREATE TABLE orders_2026_q1 PARTITION OF orders
    FOR VALUES FROM ('2026-01-01') TO ('2026-04-01');
CREATE TABLE orders_2026_q2 PARTITION OF orders
    FOR VALUES FROM ('2026-04-01') TO ('2026-07-01');
```

**Шардирование** — данные физически на разных серверах; нужен роутинг по ключу и может понадобиться [согласованность](consistency-patterns-interview.md) между шардами. Часто их сочетают: данные шардируют по серверам, а внутри каждого шарда ещё и партиционируют таблицы.

## Q12. (!) Как асинхронность и очереди помогают масштабированию?

```text
Клиент ждёт ответ POST /orders до 2 с. Выполнение занимает около 30 с.
Успешный приём по контракту требует подтверждённой записи задачи в Kafka.
Kafka: acks=all, replication factor=3, min.insync.replicas=2.
Сравните подтверждённую отправку и случай, когда подтверждение не получено.
```

```mermaid
sequenceDiagram
    participant C as Клиент
    participant A as API
    participant K as Kafka
    participant W as Воркер
    C->>A: POST /orders
    Note over A,K: Контракт приёма требует подтверждения записи в Kafka
    Note over K,W: Выполнение занимает 30 с, клиент ждёт HTTP до 2 с
    Note over C,A: Что подтверждает 202 и когда его можно отправить?
```

Очередь отделяет приём запроса от выполнения задачи. После подтверждения приёма API возвращает `202 Accepted`, освобождая ресурсы HTTP-запроса. Воркеры читают задачи из [Kafka](../messaging/kafka-interview.md) или RabbitMQ и выполняют их независимо от клиента.

```mermaid
sequenceDiagram
    participant C as Клиент
    participant API as API
    participant Q as Kafka
    participant W as Воркер
    C->>API: POST /orders
    API->>Q: отправить задачу
    alt Kafka подтвердила запись
        Q-->>API: запись подтверждена
        API-->>C: 202 и URI задачи
        Q->>W: запись доступна для обработки
    else Подтверждение не получено
        API-->>C: ошибка приёма по контракту API
    end
```

Очередь сглаживает кратковременные всплески в пределах своей ёмкости. Если продюсеры длительно пишут быстрее, чем потребители обрабатывают, растёт backlog. Число воркеров можно менять по глубине очереди, возрасту задач и пропускной способности обработки.

```java
@RestController
@RequiredArgsConstructor
public class OrderController {
    private final KafkaTemplate<String, OrderTask> kafkaTemplate;

    @PostMapping("/orders")
    public ResponseEntity<Void> createOrder(@RequestBody OrderRequest request,
                                           @RequestHeader("Idempotency-Key") UUID taskId) {
        OrderTask task = new OrderTask(taskId, request);
        try {
            kafkaTemplate.send("order-tasks", taskId.toString(), task)
                    .get(500, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        } catch (ExecutionException | TimeoutException | org.springframework.kafka.KafkaException
                 | org.apache.kafka.common.KafkaException e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        }
        return ResponseEntity.accepted().location(URI.create("/order-tasks/" + taskId)).build();
    }
}
```

В этом API `202` сообщает о подтверждённом приёме. Статус выполнения доступен по URI задачи. В примере Spring Kafka 3.3 продюсер использует `acks=all`, топик настроен на три реплики и `min.insync.replicas=2`. Общее ожидание включает блокировку в `send` до `max.block.ms` и ожидание future. При ошибке или таймауте приём не подтверждён, но запись могла состояться. Клиент повторяет те же данные с тем же ID, а воркер дедуплицирует эффект. URI в примере относится к отдельному API статусов. Вариант с транзакционным outbox подтверждает коммит задачи, которую позже опубликует relay. [Spring Kafka, отправка](https://docs.spring.io/spring-kafka/reference/kafka/sending-messages.html) · [Kafka 4.1, acks](https://kafka.apache.org/41/configuration/producer-configs/#producerconfigs_acks) · [Kafka 4.1, настройки топика](https://kafka.apache.org/41/configuration/topic-configs/#topicconfigs_min.insync.replicas) · [RFC 9110, статус 202](https://www.rfc-editor.org/rfc/rfc9110.html#section-15.3.3)

## Q13. Что такое backpressure и зачем он нужен?

```text
Источник: Flux.range(1, 10_000), без промежуточных операторов.
Подписчик вызывает request(4) при подписке. Следующий request(4) он вызовет только после обработки всех четырёх элементов.
Сколько значений источник может выдать до следующего сигнала спроса?
```

**Backpressure** («обратное давление») — механизм, который заставляет быстрого производителя притормозить, когда потребитель не успевает. Это защитный клапан: без него очередь между ними растёт неограниченно, и система рано или поздно теряет сообщения или падает с `OOM`. Суть — пропускную способность диктует самый медленный участник, а не самый быстрый.

Как реализуется на разных уровнях:
- **Reactive Streams** (`Reactor`, `RxJava`) — подписчик сам запрашивает `request(n)` элементов, то есть тянет ровно столько, сколько может обработать (`pull`-модель)
- **Kafka** — потребитель не забирает следующую партию, пока не обработал текущую; давление проявляется как рост `lag`
- **HTTP** — сервис отдаёт `429 Too Many Requests` или замедляет ответы (rate limiting), сигналя клиенту «сбавь темп»

`Flux.range` выдаёт до четырёх значений после первого `request(4)`. Когда обработан пакет, подписчик возобновляет спрос.

```java
Flux.range(1, 10_000).subscribe(new BaseSubscriber<Integer>() {
    private int remaining;

    @Override
    protected void hookOnSubscribe(Subscription subscription) {
        remaining = 4;
        request(remaining);
    }

    @Override
    protected void hookOnNext(Integer item) {
        processItem(item);
        if (--remaining == 0) {
            remaining = 4;
            request(remaining);
        }
    }
});
```

В примере ниже `onBackpressureBuffer(256)` запрашивает неограниченный спрос у upstream и буферизует до 256 ожидающих элементов при нехватке спроса downstream. Переполнение сигнализирует ошибку. Буфер ограничивает число ожидающих элементов на этом участке. [Reactor, onBackpressureBuffer](https://projectreactor.io/docs/core/release/api/reactor/core/publisher/Flux.html#onBackpressureBuffer(int))

```java
// Reactor: backpressure с ограниченным буфером
Flux.range(1, 10_000)
    .onBackpressureBuffer(256)   // буфер 256 элементов
    .publishOn(Schedulers.boundedElastic())
    .subscribe(item -> {
        // Медленная обработка
        processItem(item);
    });
```

В [Kafka](../messaging/kafka-interview.md) `backpressure` косвенный: продюсер не тормозят напрямую, а следят за `consumer lag` — его рост триггерит алерт или автоскейлинг воркеров через `KEDA`, чтобы догнать поток.

## Q14. Как масштабировать обработку очередей (Kafka, RabbitMQ)?

Масштабируют либо вширь (больше потребителей), либо вглубь (быстрее обрабатывать одно сообщение):
1. Увеличить число партиций (`Kafka`) или воркеров (`RabbitMQ`)
2. Масштабировать потребителей по числу партиций (в `Kafka` — один потребитель на партицию в группе)
3. Оптимизировать обработку одного сообщения (батчи, асинхронность)
4. Мониторить `lag` и длину очереди
5. При необходимости — шардировать топики по доменам

**Ключевое ограничение `Kafka`:** число потребителей в `consumer group` не должно превышать число партиций топика — параллелизм упирается в партиции, и лишние потребители просто простаивают. Поэтому при растущем `lag` сначала увеличивают число партиций (с перебалансировкой) либо ускоряют саму обработку.

```java
// Spring Kafka: конкурентная обработка
@Configuration
public class KafkaConsumerConfig {

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, OrderEvent>
            kafkaListenerContainerFactory(ConsumerFactory<String, OrderEvent> cf) {
        var factory = new ConcurrentKafkaListenerContainerFactory<String, OrderEvent>();
        factory.setConsumerFactory(cf);
        factory.setConcurrency(8); // 8 потоков = 8 партиций
        factory.setBatchListener(true); // батч-обработка
        return factory;
    }
}

@KafkaListener(topics = "orders", groupId = "order-processor")
public void processOrders(List<OrderEvent> events) {
    events.forEach(this::processOrder);
}
```

## Q15. (!) Что такое read replica и как это помогает масштабировать чтение?

```mermaid
flowchart LR
    A["A: список заказов, допустима давность 2 с"]
    B["B: чтение только что записанного заказа, нужна новая версия"]
    P["Primary: заказ записан в t=0"] --> R["Реплика: заказ появится в t=1 с"]
```

```text
Spring JDBC 6.1.2+, два пула соединений. Вызовы через Spring-прокси, без внешней транзакции.
A: список заказов может отставать на 2 с.
B: клиент читает заказ сразу после подтверждённой записи и обязан увидеть её.
Реплика применяет запись через 1 с, primary не меняется. Как выбрать источник для A и B?
```

В учебной схеме запись идёт на один `primary`, а `read replica` асинхронно применяет его изменения. Перенос подходящих чтений на реплики разгружает primary. Он продолжает обслуживать запись и чтения, которым нужна актуальная версия.

**Главное ограничение — `replication lag`:** реплика отстаёт от `primary`, поэтому сразу после записи чтение с реплики может вернуть старые данные (`eventual consistency`). Где это критично (например, «прочитай свою запись»), читают с `primary`. Подробнее о моделях консистентности — в [паттернах согласованности](consistency-patterns-interview.md).

**Пример — маршрутизация read/write в `Spring`:**

```java
@Configuration
@EnableTransactionManagement
class OrderJdbcConfig {
    @Bean
    DataSource orderDataSource(@Qualifier("primaryPool") DataSource primary,
                               @Qualifier("replicaPool") DataSource replica) {
        var dataSource = new LazyConnectionDataSourceProxy(primary);
        dataSource.setReadOnlyDataSource(replica);
        return dataSource;
    }

    @Bean
    JdbcTransactionManager orderTx(@Qualifier("orderDataSource") DataSource dataSource) {
        return new JdbcTransactionManager(dataSource);
    }

    @Bean
    JdbcTemplate orderJdbc(@Qualifier("orderDataSource") DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}

@Service
class OrderService {
    private final OrderRepository orderRepository;

    OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(transactionManager = "orderTx", readOnly = true)
    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    @Transactional(transactionManager = "orderTx")
    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

    @Transactional(transactionManager = "orderTx")
    public Order getFreshOrder(Long orderId) {
        return orderRepository.findById(orderId);
    }
}
```

```mermaid
graph LR
    APP[Application] --> RDS{Routing DataSource}
    RDS -->|write| PRI[(Primary)]
    RDS -->|read| REP1[(Replica 1)]
    RDS -->|read| REP2[(Replica 2)]
    PRI -->|async replication| REP1
    PRI -->|async replication| REP2
```

Репозиторий использует `orderJdbc` и тот же проксированный источник, что и менеджер транзакций. В Spring JDBC начиная с 6.1.2 `LazyConnectionDataSourceProxy` получает физическое соединение при первом statement, когда read-only уже задан для транзакции. Пул реплики настраивают на read-only по умолчанию. В примере A идёт на реплику, B начинает новую транзакцию на primary после коммита записи. Если метод присоединяется к уже активной транзакции, его аннотация сама по себе не переключает источник. [Spring Framework 6.1.2, LazyConnectionDataSourceProxy](https://docs.spring.io/spring-framework/docs/6.1.2/javadoc-api/org/springframework/jdbc/datasource/LazyConnectionDataSourceProxy.html)

## Q16. (!) Что такое CQRS в контексте масштабирования?

```text
Заказ 42 зафиксирован на стороне записи в t=0.
Пользовательская сводка читается из отдельной проекции. До команды заказа 42 там не было.
Обработчик сообщения начинает обновление проекции в t=200 мс.
Что вернёт запрос к сводке в t=30 мс?
```

```mermaid
sequenceDiagram
    participant C as Клиент
    participant W as Сервис записи
    participant R as Сервис чтения
    C->>W: Создать заказ 42
    W-->>C: Коммит состоялся, t=0
    C->>R: Запросить сводку заказов, t=30 мс
    Note over W,R: Отдельный обработчик сообщения начнёт обновлять сводку в t=200 мс
    Note over C,R: Что покажет сводка в t=30 мс?
```

**CQRS** (`Command Query Responsibility Segregation`) — разделение модели на запись (`command`) и чтение (`query`), вплоть до разных хранилищ. Идея в том, что у чтения и записи разные требования: write-модель оптимизируют под транзакции и целостность (нормализованная схема), а read-модель — под скорость запросов (денормализованные проекции, готовые индексы).

Главный выигрыш для масштабирования: чтение и запись масштабируются независимо. Под чтение можно держать много `read replicas` или вовсе отдельное хранилище, заточенное под конкретные запросы (например, `Elasticsearch` для поиска), не трогая write-сторону.

```mermaid
graph TD
    C[Client] -->|Command| CS[Command Service]
    C -->|Query| QS[Query Service]
    CS --> WDB[(Write DB - PostgreSQL)]
    WDB -->|Committed outbox| RELAY[Outbox Relay]
    RELAY --> MQ[Kafka]
    MQ --> PROJ[Projection Builder]
    PROJ --> RDB[(Read DB - Elasticsearch)]
    QS --> RDB
```

Ниже синхронный внутрипроцессный вариант CQRS. Обычный `@EventListener` при стандартном multicaster вызывается в потоке издателя. Здесь обе модели используют один менеджер транзакций и одну БД. Обработчик сохраняет проекцию в транзакции команды. [Spring, события приложения](https://docs.spring.io/spring-framework/reference/core/beans/context-introduction.html)

```java
// Command side
@Service
@RequiredArgsConstructor
public class OrderCommandService {

    private final OrderRepository repository;
    private final ApplicationEventPublisher events;

    @Transactional
    public Long createOrder(CreateOrderCommand cmd) {
        Order order = Order.create(cmd.userId(), cmd.items());
        order = repository.save(order);
        events.publishEvent(new OrderCreatedEvent(order.getId(), order.getUserId()));
        return order.getId();
    }
}

// Отдельная модель чтения в той же базе
@Service
@RequiredArgsConstructor
public class OrderQueryService {

    private final OrderProjectionRepository projections;

    @Transactional(readOnly = true)
    public List<OrderSummary> getUserOrders(Long userId) {
        return projections.findByUserId(userId);
    }
}

// Обработчик строит read-проекцию
@Component
@RequiredArgsConstructor
public class OrderProjectionUpdater {
    private final OrderProjectionRepository projections;

    @EventListener
    public void on(OrderCreatedEvent event) {
        projections.upsert(new OrderSummary(event.orderId(), event.userId()));
    }
}
```

В асинхронной схеме команда сохраняет заказ и строку outbox одной транзакцией. После коммита relay публикует сообщение, а отдельный потребитель обновляет проекцию. Поэтому в t=30 мс в сводке заказа 42 ещё нет. `@TransactionalEventListener(AFTER_COMMIT)` привязывает обработчик к фазе транзакции. Для надёжной доставки после сбоя нужен персистентный механизм, например outbox. Асинхронное обновление требует следить за отставанием, обрабатывать повторы и уметь пересобирать проекцию. [Spring, транзакционные слушатели](https://docs.spring.io/spring-framework/reference/data-access/transaction/event.html) · [Martin Fowler, CQRS](https://martinfowler.com/bliki/CQRS.html)

## Q17. Как масштабировать запись (write scaling)?

Запись масштабировать принципиально сложнее, чем чтение: реплики решают проблему чтения (любую можно добавить), но запись стекается в единственный `primary`, и просто «добавить реплику» здесь не помогает. Чтобы распараллелить саму запись, нужно разбить поток на несколько независимых получателей.

Подходы:
1. **Шардирование** по ключу — несколько шардов, у каждого свой `primary` (единственный способ дать несколько точек записи)
2. **Партиционирование таблиц** — по диапазону или хэшу
3. **Асинхронная запись** — очередь + воркеры, сглаживание пиков
4. **CQRS** с отдельной write-моделью и событийной синхронизацией
5. **Батчирование** — группировка записей, чтобы снизить число транзакций

При шардировании записи каждый шард принимает только своё подмножество ключей, поэтому критично равномерное распределение — иначе один шард снова станет узким местом. Асинхронная запись через очередь не убирает потолок записи, но сглаживает пики и позволяет масштабировать воркеров независимо.

## Q18. (!) Что такое circuit breaker и как он связан с масштабируемостью?

```text
Resilience4j, исходное состояние CLOSED, окно пустое, тип COUNT_BASED.
slidingWindowSize=4, minimumNumberOfCalls=4, failureRateThreshold=50%.
Исходы по порядку: ошибка, успех, ошибка, успех. Медленных вызовов и повторов нет.
Будет ли допущен следующий вызов, сделанный сразу после четвёртого?
```

```mermaid
flowchart LR
    A["Исходное состояние: CLOSED, окно пустое"] --> B["Завершились вызовы: ошибка, успех, ошибка, успех"]
    C["Окно: 4 последних вызова. Минимум: 4. Порог ошибок: 50%."]
    D["Медленных вызовов и повторов нет. Пройдёт ли следующий вызов сразу?"]
```

**Circuit breaker** («предохранитель») — паттерн по аналогии с электрическим автоматом: когда вызовы сервиса начинают массово падать, он «размыкает цепь» и на время вообще перестаёт его вызывать, мгновенно отдавая ошибку или fallback. Это разрывает каскад сбоев и снимает нагрузку с уже падающего сервиса, давая ему шанс восстановиться.

```mermaid
stateDiagram-v2
    [*] --> Closed
    Closed --> Open : Достигнут минимум, доля ошибок или медленных вызовов достигла порога
    Open --> HalfOpen : Первый вызов после интервала ожидания
    HalfOpen --> Closed : Доли ниже порогов в пробных вызовах
    HalfOpen --> Open : Порог достигнут в пробных вызовах
```

В учебном сценарии после первых трёх результатов минимум ещё не набран. После четвёртого доля ошибок составляет 2/4 = 50%, и breaker открывается. Немедленный следующий вызов отклоняется с `CallNotPermittedException`. В `HALF_OPEN` разрешено настроенное число пробных вызовов. Решение принимается по их результатам. [Resilience4j, CircuitBreaker](https://resilience4j.readme.io/docs/circuitbreaker)

**Связь с масштабируемостью.** Открытый breaker разгружает зависимость, отклоняя новые вызовы. Уже начатые вызовы требуют собственных таймаутов. Для ограничения числа одновременно работающих вызовов нужен bulkhead.

**Пример совмещения CircuitBreaker, Retry и fallback.** Retry оборачивает breaker, поэтому breaker видит каждую попытку. Retry повторяет только выбранную временную ошибку. Fallback срабатывает после исчерпания повторов или при отказе открытого breaker. Для списания нужен один ключ у всех попыток и у последующего обработчика очереди.

```java
PaymentResult processPayment(PaymentRequest request, String idempotencyKey) {
    Supplier<PaymentResult> attempt = CircuitBreaker.decorateSupplier(breaker,
            () -> paymentGatewayClient.charge(request, idempotencyKey));
    Supplier<PaymentResult> withRetry = Retry.decorateSupplier(retry, attempt);
    try {
        return withRetry.get();
    } catch (GatewayTemporarilyUnavailable | CallNotPermittedException e) {
        paymentRetryQueue.enqueueOnce(idempotencyKey, request);
        return PaymentResult.pending();
    }
}
```

```yaml
# application.yml
resilience4j:
  circuitbreaker:
    instances:
      paymentGateway:
        sliding-window-type: COUNT_BASED
        minimum-number-of-calls: 4
        failure-rate-threshold: 50
        wait-duration-in-open-state: 30s
        sliding-window-size: 4
        permitted-number-of-calls-in-half-open-state: 3
  retry:
    instances:
      paymentGateway:
        max-attempts: 3
        wait-duration: 500ms
        retry-exceptions:
          - com.example.payment.GatewayTemporarilyUnavailable
```

`breaker` и `retry` берутся из реестров по имени `paymentGateway`. Конфиг задаёт три попытки вместе с первой. В показанном примере временный отказ представлен `GatewayTemporarilyUnavailable`. Если постановка в очередь не удалась, метод не возвращает `pending`. [Resilience4j, Retry](https://resilience4j.readme.io/docs/retry)

## Q19. (!) Что такое rate limiting и как он помогает при масштабировании?

**Rate limiting** — ограничение частоты запросов от клиента или по `API`: всё сверх лимита отбивается `429 Too Many Requests`. Это входной клапан, который защищает систему от перегрузки при всплесках и злоупотреблениях ещё до того, как трафик дойдёт до дорогих компонентов. Заодно он гарантирует справедливость — один агрессивный клиент не «съест» ресурсы и не сломает `SLO` для остальных.

Алгоритмы:
- **Token Bucket** — бакет пополняется токенами с фиксированной скоростью; запрос забирает токен, при пустом бакете — `429`. Допускает короткие всплески, пока в бакете есть запас.
- **Sliding Window** — считаются запросы за скользящее окно в N секунд; точнее, но дороже по памяти.
- **Fixed Window** — лимит на фиксированный интервал (минута, секунда); просто, но даёт всплеск на стыке двух окон.

**Пример — `Bucket4j` в `Spring Boot`:**

```java
@Component
public class RateLimitFilter extends OncePerRequestFilter {

    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                     HttpServletResponse response,
                                     FilterChain chain) throws ServletException, IOException {
        String clientId = request.getRemoteAddr();
        Bucket bucket = buckets.computeIfAbsent(clientId, this::createBucket);

        if (bucket.tryConsume(1)) {
            chain.doFilter(request, response);
        } else {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.getWriter().write("Rate limit exceeded");
        }
    }

    private Bucket createBucket(String clientId) {
        return Bucket.builder()
                .addLimit(Bandwidth.classic(100, Refill.intervally(100, Duration.ofMinutes(1))))
                .build();
    }
}
```

**Подводный камень при масштабировании шлюза.** Если лимит **локальный** (на инстанс), то при N инстансах клиент фактически получает N×лимит — каждый инстанс считает свою квоту независимо. Чтобы лимит на клиента не умножался на число инстансов, его делают **распределённым**: все инстансы шлюза ведут счётчики в одном `Redis`, и квота остаётся общей сколько бы инстансов ни добавили.

## Q20. Что такое bulkhead pattern и как он предотвращает каскадные сбои?

**Bulkhead** (переборка) — изоляция ресурсов под разные потребители или операции, чтобы сбой одного не утянул остальных. Название — от водонепроницаемых переборок корабля: пробоина в одном отсеке не топит весь корабль. В приложении «отсек» — это выделенный пул потоков или лимит параллелизма на конкретную интеграцию.

Типы:
- **Thread pool bulkhead** — отдельный пул потоков под каждый внешний вызов; жёсткая изоляция, но дороже по ресурсам
- **Semaphore bulkhead** — ограничение числа параллельных вызовов без отдельных потоков; легче, но без изоляции по потокам

```java
@Service
public class IntegrationService {

    @Bulkhead(name = "inventoryService", type = Bulkhead.Type.THREADPOOL)
    public CompletableFuture<InventoryResponse> checkInventory(String sku) {
        return CompletableFuture.supplyAsync(() ->
                inventoryClient.check(sku));
    }

    @Bulkhead(name = "pricingService", type = Bulkhead.Type.SEMAPHORE)
    public PriceResponse getPrice(String sku) {
        return pricingClient.getPrice(sku);
    }
}
```

```yaml
resilience4j:
  bulkhead:
    instances:
      pricingService:
        max-concurrent-calls: 20
        max-wait-duration: 500ms
  thread-pool-bulkhead:
    instances:
      inventoryService:
        max-thread-pool-size: 10
        core-thread-pool-size: 5
        queue-capacity: 50
```

**Зачем это для масштабируемости.** Без `bulkhead` один медленный внешний сервис постепенно набирает на себя все потоки приложения — и блокируются даже те эндпоинты, которые с ним никак не связаны. Переборка ограничивает «зону поражения» размером одного отсека, не давая локальной проблеме положить весь сервис.

## Q21. Как таймауты и retry-стратегии влияют на масштабируемость?

Напрямую: таймауты определяют, как быстро поток освобождается, а retry — сколько дополнительной нагрузки вы создаёте. Неверная настройка обоих — одна из самых частых причин каскадных сбоев под нагрузкой.

- **Слишком длинные таймауты** — потоки висят в ожидании, пул исчерпывается, новые запросы встают в очередь (тот же эффект, что и отсутствие `circuit breaker`)
- **Слишком короткие** — ложные ошибки и лишние retry при нормальной нагрузке
- **Retry без backoff** — «retry storm»: клиенты дружно повторяют запросы и добивают и без того перегруженный сервис, мешая ему восстановиться

**Правила для масштабируемых систем:**
1. Устанавливать таймауты на каждый внешний вызов
2. Retry с **exponential backoff** и **jitter**
3. Ограничивать число retry (обычно 2-3)
4. Комбинировать с `circuit breaker`

```java
@Configuration
public class RestClientConfig {

    @Bean
    public RestTemplate restTemplate() {
        var factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(2));
        factory.setReadTimeout(Duration.ofSeconds(5));
        return new RestTemplate(factory);
    }
}
```

```yaml
resilience4j:
  retry:
    instances:
      externalApi:
        max-attempts: 3
        wait-duration: 500ms
        enable-exponential-backoff: true
        exponential-backoff-multiplier: 2
        retry-exceptions:
          - java.io.IOException
          - java.net.SocketTimeoutException
```

## Q22. Как мониторинг связан с масштабируемостью?

```text
Одна общая очередь заказов. При трёх последовательных замерах в ней 12, 35 и 4 записи.
Система мониторинга должна экспортировать текущее значение глубины под одним и тем же именем и тегами.
Какие метрики позволят отличить краткий всплеск от продолжающегося отставания?
```

Мониторинг — это «приборная панель» масштабирования: без метрик нельзя понять, где узкое место, и тем более нельзя автоматически масштабироваться — автоскейлеру просто не на что опереться. Метрики дают и сигнал «пора расширяться», и обратную связь «помогло ли». Подробнее — в [вопросах по observability](../monitoring/observability-interview.md) и [метрикам и трейсингу](../monitoring/metrics-tracing-interview.md).

Необходимые метрики:
- **Ресурсы** — `CPU`, память, диск, сеть
- **Приложение** — `throughput`, `latency` (p50, p95, p99), `error rate`
- **Очереди** — длина, `lag`, скорость обработки
- **SLO** и алерты

В [Kubernetes](../devops/kubernetes-interview.md) `HPA` использует метрики из `Metrics Server` или внешних адаптеров (`Prometheus`); `KEDA` добавляет метрики из очередей ([Kafka](../messaging/kafka-interview.md) `lag`, `RabbitMQ` length). Трассировка (`Jaeger`, `Zipkin`) помогает выявить медленные звенья в цепочке вызовов.

```java
// Метрики для автоскейлинга через Spring Boot Actuator и Micrometer
@Component
public class OrderMetrics {

    private final MeterRegistry registry;
    private final AtomicInteger queueDepth = new AtomicInteger();

    public OrderMetrics(MeterRegistry registry) {
        this.registry = registry;
        Gauge.builder("order.queue.depth", queueDepth, AtomicInteger::get)
                .register(registry);
    }

    public void recordOrderProcessingTime(Duration duration) {
        registry.timer("order.processing.time").record(duration);
    }

    public void incrementOrderCount() {
        registry.counter("order.processed.total").increment();
    }

    public void recordQueueDepth(int depth) {
        queueDepth.set(depth);
    }
}
```

Gauge регистрируется один раз. Бин хранит сильную ссылку на `AtomicInteger`, а при сборе метрик Micrometer читает его текущее значение. Повторная регистрация с теми же именем и тегами и новым `Integer` не меняет объект, уже связанный с gauge. Для оценки отставания глубину сопоставляют с темпом поступления и обработки, а также с возрастом старейшего сообщения. [Micrometer, Gauges](https://docs.micrometer.io/micrometer/reference/1.13/concepts/gauges.html)

## Q23. Что такое SLO и как он связан с масштабированием?

`SLO` (`Service Level Objective`) — измеримая цель по качеству сервиса (например, 99.9% доступности, p99 `latency` < 200 ms). По сути это формальный ответ на вопрос «насколько хорошо система обязана работать» — и именно он превращает масштабирование из интуиции в правило.

Связь с масштабированием: `SLO` задаёт порог, при пересечении которого нужно действовать.
- Нарушение `SLO` — естественный триггер для алертов и автоскейлинга
- Кастомные метрики `HPA` / `KEDA` привязывают прямо к `SLO` (масштабировать при p99 > 200 ms), а не к косвенному `CPU`
- Алерты по `SLO` дают реагировать до того, как деградацию заметят пользователи

| Метрика | SLO | Действие при нарушении |
|---------|-----|----------------------|
| Доступность | 99.9% | Увеличить реплики, проверить health checks |
| p99 latency | < 200ms | Масштабировать горизонтально, добавить кэш |
| Error rate | < 0.1% | Circuit breaker, fallback, откат деплоя |
| Kafka lag | < 1000 | Добавить воркеров через KEDA |

## Q24. Что такое auto-scaling по кастомным метрикам?

**Auto-scaling по кастомным метрикам** — масштабирование подов по показателям, которые ближе к реальной нагрузке, чем `CPU`: `RPS`, `latency`, длина очереди [Kafka](../messaging/kafka-interview.md), число сообщений в `RabbitMQ`. Нужен он потому, что `CPU` часто врёт: воркер очереди может стоять с пустым `CPU`, пока `lag` растёт, — масштабировать его надо по `lag`, а не по загрузке процессора.

В [Kubernetes](../devops/kubernetes-interview.md) `HPA` из коробки умеет только `CPU` и память; кастомные метрики подключают через `Prometheus Adapter` или `KEDA`.

**Пример `KEDA ScaledObject` (Kafka lag):**

```yaml
apiVersion: keda.sh/v1alpha1
kind: ScaledObject
metadata:
  name: kafka-consumer-scaler
spec:
  scaleTargetRef:
    name: my-consumer-deployment
  minReplicaCount: 1
  maxReplicaCount: 10
  triggers:
    - type: kafka
      metadata:
        topic: orders
        lagThreshold: "100"
        bootstrapServers: kafka:9092
        consumerGroup: order-processor
```

Логика проста: `lag` > 100 — `KEDA` добавляет подов consumer'а, чтобы разгрести отставание; `lag` = 0 — сворачивает до `minReplicaCount`. Так число воркеров привязано к реальному объёму невыполненной работы, а не к загрузке `CPU`.

## Q25. (!) Как проектировать приложение для горизонтального масштабирования с первого дня?

```text
Один клиент дважды отправляет POST /payments с одинаковым Idempotency-Key и тем же телом.
t=0: реплика A не находит строку по ключу в общей БД.
t=1: реплика B тоже не находит строку.
t=2: обе реплики готовы вызвать process(), который обращается к платёжному провайдеру.
Как обеспечить одно списание, в том числе при сбое после ответа провайдера?
```

Общий принцип: инстанс должен быть **взаимозаменяемым** — его можно в любой момент убить, добавить или заменить без последствий для пользователя. Всё, что этому мешает (состояние в памяти, локальные файлы, нескоординированные побочные эффекты), убирают заранее, потому что переделывать под нагрузкой намного дороже.

Ключевые принципы:

1. **Stateless** — не хранить состояние в памяти; сессии в [Redis](../databases/redis-interview.md)
2. **Идемпотентность** ограничивает бизнес-эффект при повторах. Ответ может меняться вместе со статусом операции.
3. **Нет локальных файлов** — хранить в `S3`, `MinIO`, иначе файл доступен только на одном инстансе
4. **Нет глобальных блокировок** — если нужны, то распределённые (`Redis`, `ZooKeeper`)
5. **Пул соединений** — рассчитывать с учётом числа инстансов и лимита БД (см. Q29)
6. **Асинхронность** — тяжёлые операции через очереди
7. **Circuit breaker и таймауты** — при вызове внешних сервисов
8. **Health checks** — readiness/liveness, чтобы [Kubernetes](../devops/kubernetes-interview.md) не слал трафик на неготовый под

Оба чтения могут завершиться до первой вставки. Атомарно резервируют ключ в общей БД до обращения к провайдеру. В примере у таблицы есть уникальность по `(tenant_id, idempotency_key)`. Запись содержит отпечаток и необходимые для выполнения неизменяемые данные. Она сама служит сохраняемым заданием.

```sql
INSERT INTO payment_requests (tenant_id, idempotency_key, request_hash, payload, status)
VALUES (:tenant_id, :key, :request_hash, :payload, 'PENDING')
ON CONFLICT (tenant_id, idempotency_key) DO NOTHING
RETURNING tenant_id, idempotency_key;
```

После коммита работник может обработать задание. Если вставка не вернула строку, отдельный запрос в `READ COMMITTED` читает существующую запись. Для другого отпечатка API возвращает конфликт. Для того же отпечатка API передаёт текущий статус или сохранённый результат. Упавшее задание остаётся доступным для восстановления.

Во всех попытках работник передаёт один и тот же ключ провайдеру, с учётом области его уникальности. Если провайдер списал деньги, а работник упал до сохранения результата, повтор с тем же ключом защищён в пределах контракта и срока хранения ключа у провайдера. После истечения срока нужна сверка с провайдером перед новой попыткой. Уникальность локальной строки сама по себе не ограждает внешний вызов в этом окне. [PostgreSQL, ON CONFLICT](https://www.postgresql.org/docs/current/sql-insert.html#SQL-ON-CONFLICT) · [Stripe, идемпотентные запросы](https://docs.stripe.com/api/idempotent_requests)

## Q26. Что такое scale to zero и когда его используют?

`Scale to zero` — сворачивание сервиса до нуля инстансов, когда нагрузки нет (серверлесс, `Knative`, `KEDA`). Цель — не платить за простаивающие ресурсы: имеет смысл для непостоянной нагрузки (batch-задачи, редкие запросы), которая большую часть времени отсутствует.

**Плата за это — холодный старт.** Первый запрос после нуля ждёт, пока поднимется новый инстанс: для `Spring Boot` это 5-15 секунд. Поэтому `scale to zero` не подходит сервисам с постоянным трафиком и жёсткими требованиями к `latency` — там экономия не окупает задержку на каждом «пробуждении».

Оптимизации холодного старта:
- `Spring Boot` `CDS` (Class Data Sharing)
- `GraalVM Native Image` — старт за миллисекунды
- `KEDA` с `minReplicaCount: 0` + `cooldownPeriod`

```yaml
# KEDA: scale to zero при отсутствии сообщений в очереди
apiVersion: keda.sh/v1alpha1
kind: ScaledObject
metadata:
  name: batch-processor
spec:
  scaleTargetRef:
    name: batch-worker
  minReplicaCount: 0        # scale to zero
  maxReplicaCount: 20
  cooldownPeriod: 300        # 5 минут без нагрузки → scale to zero
  triggers:
    - type: rabbitmq
      metadata:
        queueName: batch-tasks
        queueLength: "5"
```

## Q27. (!) Как масштабировать базу данных?

```mermaid
flowchart TB
    A["Профиль A: 95% запросов читают одни и те же карточки. Допустима давность 30 с. Второй сервер пока недоступен."]
    A --> A1["Предел primary: CPU на чтении. Индексы проверены. Ёмкость на запись есть."]
    B["Профиль B: 90% запросов пишут. Записи независимы между tenant."]
    B --> B1["Насыщен диск primary. Батчи и индексы проверены, более мощного узла нет."]
    Q["Какой первый шаг обоснован для каждого профиля?"]
```

Первый шаг выбирают по измеренному ограничению и требованиям к данным. Сначала оценивают решения, которые можно проверить и откатить с меньшими затратами.

В профиле A начните с измерения выигрыша от кеширования карточек при допустимой давности. Если кеш не даёт нужного hit rate, проверьте перенос чтений на реплики. В профиле B измерьте распределение записи по tenant и оцените шардирование по этой границе. Раздельное чтение само по себе не увеличит пропускную способность диска под запись.

```mermaid
graph TD
    START[Проблема с БД] --> OPT{Оптимизация запросов?}
    OPT -->|Да| IDX[Индексы, EXPLAIN, slow query log]
    OPT -->|Уже сделано| CACHE{Кэширование?}
    CACHE -->|Да| REDIS[Redis / Caffeine L1+L2]
    CACHE -->|Уже есть| READ{Read-heavy?}
    READ -->|Да| REPL[Read Replicas]
    READ -->|Write-heavy| SHARD[Шардирование]
    REPL -->|Не хватает| SHARD
```

Подходы, которые стоит проверить для обнаруженного ограничения:
1. **Оптимизация запросов** — индексы, `EXPLAIN`, [SQL](../databases/sql-interview.md)-оптимизация (часто снимает проблему без всякого «масштабирования»)
2. **Кэширование** — [Redis](../databases/redis-interview.md), `Caffeine`: убирает повторные чтения
3. **Read replicas** — масштабирование чтения
4. **Партиционирование таблиц** — ускорение запросов по диапазону в пределах одного сервера
5. **Шардирование** — горизонтальное разделение данных по серверам, в т.ч. масштабирование записи
6. **CQRS** разделяет модели чтения и записи, если у них существенно разные требования. **Event Sourcing** хранит изменения в виде событий. Оба решения оценивают отдельно от шардирования и друг от друга. [Martin Fowler, CQRS](https://martinfowler.com/bliki/CQRS.html)

## Q28. Что такое вертикальное масштабирование БД и его ограничения?

Вертикальное масштабирование БД — наращивание `CPU`, памяти и диска на одном инстансе. Это самый простой шаг (код не меняется), но он лишь отодвигает потолок, а не убирает его.

Ограничения:
- Жёсткий потолок одного узла — упрёшься в физические лимиты, а стоимость растёт экспоненциально
- `Single point of failure` — узел один, его падение кладёт всю БД
- Миграция на больший инстанс обычно требует простоя или сложной процедуры

Прежде чем докупать «железо», проверьте, не упирается ли БД в неэффективность, а не в ресурсы:
- Индексы и медленные запросы (`pg_stat_statements`, `EXPLAIN ANALYZE`)
- Лимит соединений и настройки [Hibernate](../databases/hibernate-interview.md)
- Размер `shared_buffers` и `work_mem`
- Наличие `N+1` запросов

**Эмпирическое правило:** оптимизация запросов и `read replicas` чаще дают больший эффект при меньших затратах, чем апгрейд инстанса.

## Q29. (!) Что такое connection pooling и как он связан с масштабированием?

`Connection pooling` — пул заранее открытых, переиспользуемых соединений к БД вместо открытия нового на каждый запрос. Открытие соединения дорого (`TCP`-рукопожатие, `SSL`, аутентификация) — пул платит эту цену один раз и затем раздаёт готовые соединения, снижая `latency`. Заодно пул ограничивает число одновременных соединений, не давая всплеску запросов перегрузить БД.

**Критический момент при масштабировании.** Каждый инстанс держит свой пул, поэтому суммарная нагрузка на БД = `инстансы × размер пула`. 20 инстансов с пулом 10 — это уже 200 соединений к БД, и про этот множитель легко забыть (см. Q30 о лимите соединений).

**Пример — настройка `HikariCP` в `Spring Boot`:**

```yaml
spring:
  datasource:
    hikari:
      maximum-pool-size: 10
      minimum-idle: 5
      idle-timeout: 300000       # 5 минут
      max-lifetime: 1800000      # 30 минут
      connection-timeout: 20000  # 20 секунд
      pool-name: OrderServicePool
      # Важно для мониторинга
      register-mbeans: true
```

```java
// Программная настройка HikariCP
@Bean
public DataSource dataSource() {
    HikariConfig config = new HikariConfig();
    config.setJdbcUrl("jdbc:postgresql://primary:5432/orders");
    config.setUsername("app");
    config.setPassword("secret");
    config.setMaximumPoolSize(10);
    config.setMinimumIdle(5);
    config.setPoolName("OrderServicePool");
    // Метрики для Prometheus
    config.setMetricRegistry(meterRegistry);
    return new HikariDataSource(config);
}
```

**Эмпирическое правило размера пула:** `max_pool_size = max_connections_db / expected_instances`, оставив запас под миграции и `admin`-соединения. То есть размер пула привязывают к числу инстансов, а не выставляют «на глаз», иначе суммарно превысите лимит БД.

## Q30. Что такое database connection limit и как с ним работать?

**Database connection limit** — жёсткий предел числа одновременных соединений к БД (в `PostgreSQL` по умолчанию `max_connections = 100`). Это потолок не из настроек ради настроек: каждое соединение в `PostgreSQL` — отдельный процесс со своей памятью, и сотни соединений реально съедают ресурсы сервера.

**Проблема при масштабировании:** `N инстансов × размер пула` легко перебивает этот лимит, и новые инстансы начинают получать отказ в соединении — масштабирование приложения упирается в БД.

Решения:
1. **Уменьшить пул** на инстанс — самый прямой способ снизить множитель
2. **Connection proxy** — `PgBouncer`, `ProxySQL`: мультиплексируют много клиентских соединений на немного реальных
3. **Read replicas** — увести часть соединений (чтения) на реплики
4. **Увеличить лимит БД** — крайняя мера: каждое соединение потребляет память, безоглядно поднимать `max_connections` нельзя

```mermaid
graph LR
    I1[Instance 1<br>pool: 5] --> PGB[PgBouncer<br>pool: 20]
    I2[Instance 2<br>pool: 5] --> PGB
    I3[Instance 3<br>pool: 5] --> PGB
    I4[Instance N<br>pool: 5] --> PGB
    PGB --> PG[(PostgreSQL<br>max_conn: 100)]
```

`PgBouncer` мультиплексирует соединения: 50 инстансов с пулом 5 = 250 виртуальных соединений, но `PgBouncer` держит лишь 20 реальных соединений к `PostgreSQL`, переиспользуя их.

## Q31. Как масштабировать поиск и полнотекстовый индекс?

Поисковые движки ([Elasticsearch](../databases/elasticsearch-interview.md), `OpenSearch`, `Solr`) изначально распределённые: индекс режется на **шарды** и раскладывается по узлам кластера, плюс держит **реплики**. Эти две оси и масштабируют независимо — шарды отвечают за объём и параллелизм, реплики за отказоустойчивость и чтение.

- Больше **шардов** → выше параллелизм поиска и пропускная способность записи (каждый шард обрабатывается отдельно)
- Больше **реплик** → выше отказоустойчивость и throughput чтения (запрос можно отдать любой реплике)
- Данные должны распределяться по шардам равномерно, иначе один шард станет узким местом
- Следить за размером шардов (**рекомендация:** 10-50 GB на шард — слишком крупные тормозят, слишком мелкие дают накладные расходы)
- Кэшировать частые запросы (`Elasticsearch query cache`)

**Важный нюанс:** число первичных шардов фиксируется при создании индекса. Поэтому при росте данных обычно добавляют узлы и перебалансируют существующие шарды, а для смены их количества переиндексируют в новый индекс.

## Q32. Как масштабировать микросервисы?

Главное преимущество микросервисов для масштабирования — независимость: расширяют только тот [сервис](microservices-interview.md), который стал узким местом, а не всю систему. Каждый масштабируется горизонтально за [балансировщиком](load-balancing-interview.md) ([Kubernetes](../devops/kubernetes-interview.md) `Deployment`, облачные группы), с автоскейлингом по `CPU`, памяти или кастомным метрикам — поэтому на схеме ниже у сервисов разное число реплик (×2, ×3, ×5).

Ключевые принципы (те же, что в Q25, но в межсервисном масштабе):
- Состояние — во внешних хранилищах (БД, кэш, очереди), а не в инстансе
- `API` — идемпотентные, где возможно (важно при retry между сервисами)
- Service discovery — `Kubernetes Service`, `Consul`, [Spring Cloud](../frameworks/spring/spring-cloud-interview.md): новые реплики находят друг друга автоматически
- Circuit breaker и таймауты при межсервисных вызовах, чтобы сбой одного сервиса не каскадировал
- Мониторинг и трассировка для каждого сервиса (иначе не понять, какой из них узкое место)

```mermaid
graph TD
    GW[API Gateway] --> A[Order Service x3]
    GW --> B[Payment Service x2]
    GW --> C[Inventory Service x5]
    A --> K[Kafka]
    B --> K
    K --> D[Notification Service x2]
    A --> DB1[(Orders DB)]
    B --> DB2[(Payments DB)]
    C --> DB3[(Inventory DB)]
```

**Подводный камень:** с ростом числа сервисов растёт и число межсервисных вызовов, и их нужно держать под контролем — лимиты соединений, общая политика таймаутов и retry. Это удобно вынести в `service mesh` (`Istio`, `Linkerd`), который управляет трафиком, балансировкой и устойчивостью на уровне инфраструктуры, а не в коде каждого сервиса.

## Q33. Что такое data partitioning strategies и как выбрать ключ шардирования?

Выбор ключа шардирования — одно из самых дорогих решений при масштабировании данных: его трудно поменять задним числом (придётся перераскладывать все данные), а ошибка приводит к горячим шардам и cross-shard запросам. Поэтому стоит понимать компромиссы каждой стратегии:

| Стратегия | Описание | Плюсы | Минусы |
|-----------|----------|-------|--------|
| **Hash-based** | `hash(key) % N` | Равномерное распределение | Сложный resharding |
| **Range-based** | По диапазону значений | Эффективные range-запросы | Горячие шарды |
| **Directory-based** | Lookup-таблица | Гибкость | Дополнительный hop |
| **Geo-based** | По географии | Низкая latency | Неравномерность |

Главный компромисс — между равномерностью и удобством range-запросов: hash распределяет ровно, но ломает диапазонные запросы; range удобен для диапазонов, но порождает горячие шарды на «свежих» данных.

Критерии выбора ключа:
1. **Кардинальность** — достаточно значений для равномерного распределения
2. **Частота запросов** — ключ должен совпадать с основным паттерном доступа
3. **Рост** — ключ не должен создавать горячих шардов при росте данных
4. **Cross-shard запросы** — минимизировать необходимость `JOIN` между шардами

**Consistent hashing** решает главную боль `hash(key) % N` — resharding. При наивном `% N` смена числа узлов меняет остаток почти для всех ключей, и переезжает почти весь датасет. Consistent hashing раскладывает узлы и ключи на одном «кольце», поэтому добавление или удаление узла трогает лишь соседний участок — перемещается минимум данных. Используется в [Redis Cluster](../databases/redis-interview.md), `Cassandra`, [Kafka](../messaging/kafka-interview.md).

## Q34. Как тестировать масштабируемость?

Цель — заранее найти, где система ломается, и убедиться, что под нагрузкой работают сами механизмы масштабирования (автоскейлинг, балансировка, stateless). **Критерий полезного теста:** он фиксирует конкретную «точку отказа» (`RPS` / `latency` / `error budget`), а не просто показывает, что сервис «как-то работает под нагрузкой».

Виды тестирования — каждый отвечает на свой вопрос:
1. **Нагрузочное** — где точка насыщения? Постепенно повышают `RPS`, пока `latency` не поплывёт
2. **Стресс-тестирование** — как система деградирует за пределом? Дают нагрузку выше ожидаемой
3. **Spike testing** — успевает ли автоскейлинг? Резкий всплеск трафика
4. **Soak testing** — нет ли утечек? Длительная ровная нагрузка
5. **Тестирование с несколькими инстансами** — действительно ли сервис stateless? Ловит гонки и проблемы с блокировками

Инструменты: `Gatling`, `k6`, `JMeter`; в [Kubernetes](../devops/kubernetes-interview.md) дополнительно запускают несколько реплик и проверяют равномерность распределения запросов.

```java
// Gatling: простой сценарий нагрузочного тестирования
public class OrderLoadSimulation extends Simulation {
    {
        HttpProtocolBuilder httpProtocol = http
                .baseUrl("http://localhost:8080")
                .acceptHeader("application/json");

        ScenarioBuilder scenario = scenario("Create Orders")
                .exec(http("create-order")
                        .post("/api/orders")
                        .body(StringBody("{\"userId\": 1, \"items\": []}"))
                        .check(status().is(202)));

        setUp(
            scenario.injectOpen(
                rampUsersPerSec(1).to(100).during(Duration.ofMinutes(5)),
                constantUsersPerSec(100).during(Duration.ofMinutes(10))
            )
        ).protocols(httpProtocol)
         .assertions(global().responseTime().percentile3().lt(200));
    }
}
```

## Q35. Что такое capacity planning и как он связан с масштабированием?

`Capacity planning` — заблаговременный расчёт ресурсов под ожидаемую нагрузку: сколько инстансов, какой БД и каких лимитов хватит на прогнозируемый трафик. По сути это ответ на вопрос «выдержим ли мы пик и распродажу», который дают до пика, а не во время.

Что оценивают:
- Пиковую нагрузку (`RPS`, объём данных) — на неё и планируют, а не на среднюю
- Метрики на один инстанс (`throughput`, `latency`) — сколько тянет одна реплика
- Из этого — число инстансов и ресурсы БД

**Capacity planning и автоскейлинг дополняют друг друга, а не заменяют.** Планирование задаёт рамки (`min`/`max` реплик, типы инстансов, лимиты БД), а автоскейлинг внутри этих рамок реагирует на фактические метрики. Без планирования автоскейлер либо упрётся в `max` на пике, либо разорит бюджет.

Формула для грубой оценки:
```
instances_needed = peak_rps / rps_per_instance * safety_factor(1.3-1.5)
db_connections = instances_needed * pool_size_per_instance
```

Регулярный пересмотр `capacity planning` при изменении нагрузки и после инцидентов помогает корректировать `min`/`max` реплик и лимиты пулов соединений.

## Q36. Что такое chaos engineering в контексте масштабируемости?

`Chaos engineering` — контролируемое внесение сбоев в работающую систему, чтобы проверить её устойчивость не в теории, а на практике. Идея простая: сбои в распределённой системе неизбежны, и лучше вызвать их самому при свидетелях, чем ждать аварии ночью в проде. В контексте масштабируемости проверяют, что механизмы устойчивости реально срабатывают:

- При отказе части инстансов оставшиеся справляются с нагрузкой
- Автоскейлинг корректно добавляет узлы
- [Балансировщик](load-balancing-interview.md) исключает нездоровые инстансы
- Очереди и кэш ведут себя предсказуемо при сбоях
- `Circuit breaker` срабатывает, алерты уходят

Инструменты: `Chaos Monkey`, `Chaos Mesh`, `Gremlin`, `Litmus`.

Типичные сценарии:
1. Убийство случайного пода в [Kubernetes](../devops/kubernetes-interview.md)
2. Задержка или отказ вызова к БД / внешнему `API`
3. Переполнение очереди [Kafka](../messaging/kafka-interview.md)
4. Исчерпание пула соединений
5. Сетевой partition между сервисами (см. [CAP-теорему](cap-theorem-interview.md))

**Рекомендация:** каждый эксперимент проводят с заранее сформулированной гипотезой и измеримым критерием успеха («`SLO` не нарушен при потере 30% инстансов») и держат наготове кнопку отката — это эксперимент, а не диверсия.

## Q37. (!) Что такое Fan-out и Fan-in паттерны масштабирования?

```text
Поиск отправляет вызовы к A, B и C одновременно в t=0.
Ответы приходят через 20, 40 и 90 мс. Бюджет на ожидание 100 мс, расходы на слияние не учитываются.
Контракт допускает успех только с результатами всех трёх шардов.
Когда можно вернуть успех? Что делать, если C вместо результата вернул ошибку?
```

```mermaid
flowchart LR
    C["Один поисковый запрос, t=0"] --> S["Сервис поиска"]
    S --> A["Шард A, результат через 20 мс"]
    S --> B["Шард B, результат через 40 мс"]
    S --> D["Шард C, результат через 90 мс либо ошибка"]
    S --- R["Ответу нужны результаты всех трёх шардов. Бюджет 100 мс."]
```

**Fan-out** разветвляет один запрос на параллельные подзапросы. **Fan-in** собирает их результаты в один ответ. При полном ответе критический путь проходит через самую медленную обязательную ветвь и сбор результата.

```mermaid
graph LR
    subgraph "Fan-out"
        R[Запрос] --> W1[Worker 1]
        R --> W2[Worker 2]
        R --> W3[Worker 3]
        R --> W4[Worker N]
    end
    subgraph "Fan-in"
        W1 --> A[Aggregator]
        W2 --> A
        W3 --> A
        W4 --> A
        A --> Resp[Ответ]
    end
```

**Типичные применения:**
- **Scatter-Gather** в поисковых системах: запрос → N шардов индекса → merge результатов
- **Feed aggregation**: лента новостей = fan-out по всем подпискам пользователя
- **MapReduce**: map-фаза (fan-out) → reduce-фаза (fan-in)

В примере Java 21 ожидает все результаты в одном бюджете. При ошибке ветви, таймауте или прерывании запрос завершается соответствующей ошибкой.
```java
public SearchResult search(SearchRequest request, List<ShardClient> shards) {
    long startedAt = System.nanoTime();
    long budgetNanos = TimeUnit.MILLISECONDS.toNanos(100);
    var futures = shards.stream()
            .map(shard -> CompletableFuture.supplyAsync(
                    () -> shard.search(request), searchExecutor))
            .toList();
    var all = CompletableFuture.allOf(futures.toArray(CompletableFuture<?>[]::new));
    try {
        long remaining = budgetNanos - (System.nanoTime() - startedAt);
        all.get(Math.max(0, remaining), TimeUnit.NANOSECONDS);
    } catch (TimeoutException e) {
        throw new SearchDeadlineExceeded(e);
    } catch (ExecutionException e) {
        throw new ShardSearchFailed(e.getCause());
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new SearchInterrupted(e);
    }
    return SearchResultMerger.merge(futures.stream().map(CompletableFuture::join).toList());
}
```

В сценарии полный результат можно собрать через 90 мс без учёта слияния. При ошибке C полный ответ невозможен. `allOf` ждёт завершения всех futures, поэтому при сочетании ошибки одной ветви с зависанием другой внешний `get` может сначала достичь таймаута. Клиентам шардов задают собственные дедлайны, поскольку завершение ожидания `get` само по себе не останавливает работу. Если контракт допускает частичный ответ, собирают только успешные результаты и явно отмечают отказавшие или пропущенные шарды. [Java SE 21, CompletableFuture](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CompletableFuture.html#allOf(java.util.concurrent.CompletableFuture...))

**Подводный камень — write fan-out.** До сих пор речь шла о fan-out на чтении. Но если разветвлять запись (например, разносить пост по лентам всех подписчиков), у пользователя с 10M подписчиков один пост превращается в 10M записей — это лавина нагрузки. Решение — гибрид (подход Twitter): для обычных пользователей `push model` (записываем в ленты подписчиков сразу), а для «звёзд» `pull model` (их посты подмешиваются в ленту в момент чтения).

## Q38. Что такое Write-Behind (Write-Back) кэширование?

```text
t=0: Redis и БД содержат значение счётчика 10. Клиент просит добавить 1.
t=3 мс: клиент получает HTTP 200. Redis содержит 11, БД ещё содержит 10.
t=150 мс: БД содержит 11. Между замерами других изменений нет.
Что подтверждает ответ в t=3 мс? Можно ли из него вывести, что запись уже долговечна?
```

```mermaid
sequenceDiagram
    participant C as Клиент
    participant API as API счётчиков
    participant R as Redis
    participant D as БД
    C->>API: Добавить 1 к счётчику 42
    Note over R,D: t=0: в обоих хранилищах 10
    API-->>C: t=3 мс: HTTP 200
    Note over R,D: t=3 мс: Redis = 11, БД = 10
    Note over R,D: t=150 мс: Redis = 11, БД = 11
```

**Write-Behind** (`Write-Back`) откладывает запись в БД. Клиент получает подтверждение после приёма изменения по контракту системы, например после записи в кеш или в надёжный журнал. Сокращается путь до ответа, а каноническая запись в БД появляется позже. При `Write-Through` успешный ответ ждёт синхронной записи.

```mermaid
graph LR
    Client -->|write| Cache[(Cache)]
    Cache -->|"async (delay)"| DB[(Database)]
    Cache -->|ack| Client

    style Cache fill:#51cf66,color:#fff
    style DB fill:#74c0fc,color:#000
```

**Сравнение стратегий записи:**

| Стратегия | Запись в | Latency | Durability | Риск |
|-----------|----------|---------|------------|------|
| `Write-Through` | Кэш + БД синхронно | Включает запись в БД | По контракту БД | Возможен частичный сбой двух записей |
| `Write-Behind` | Кэш, потом БД | По пути приёма | Зависит от механизма приёма | Возможна потеря до надёжной фиксации |
| `Write-Around` | Только БД | Включает запись в БД | По контракту БД | Cache miss или устаревшая копия без инвалидации |

В t=3 мс наблюдения подтверждают обновление Redis к моменту ответа. Из наблюдений нельзя вывести ни запись в БД к этому моменту, ни надёжность приёма задачи на запись. Ниже вариант с подтверждением Kafka перед успешным ответом. БД по-прежнему обновляется отдельно. Вызов Redis выполняется вне pipeline и транзакции Redis. Продюсер настроен на `acks=all`, а топик хранит записи с требуемой репликацией.
```java
@Service
@RequiredArgsConstructor
public class WriteBackCacheService {
    private final StringRedisTemplate redis;
    private final KafkaTemplate<String, WriteEvent> kafka;
    private final CounterRepository counterRepository;

    public CompletableFuture<SendResult<String, WriteEvent>> updateCounter(String counterId, long delta) {
        if (delta <= 0) {
            throw new IllegalArgumentException("delta must be positive");
        }
        long value = redis.opsForValue().increment("counter:" + counterId, delta);
        return kafka.send("counter-updates", counterId, new WriteEvent(counterId, value));
    }

    @KafkaListener(topics = "counter-updates")
    public void persistCounter(WriteEvent event) {
        counterRepository.upsertMax(event.counterId(), event.value());
    }
}
```

В показанном варианте контракт контроллера требует успешного завершения future перед ответом об успешном приёме. Синхронное исключение при отправке, ошибка future и таймаут относятся к неподтверждённому приёму. Если процесс упал между `increment` и подтверждением Kafka, Redis мог уже измениться, а сообщения в Kafka может не быть. Поэтому нельзя слепо повторять весь метод. Успешный future сужает окно для подтверждённых клиенту операций, но не делает Redis и Kafka атомарными. Для счётчика только с положительными приращениями и без сбросов `upsertMax` атомарно сохраняет наибольшее наблюдённое абсолютное значение. Это защищает БД от повторного или запоздалого Kafka-сообщения. При строгом контракте приёма можно сделать надёжный журнал операций источником истины, а Redis и БД обновлять из него с дедупликацией. [Spring Kafka, результат отправки](https://docs.spring.io/spring-kafka/reference/kafka/sending-messages.html)

**Сценарии применения** — там, где скорость записи важнее, чем 100%-я надёжность каждой записи:
- Счётчики просмотров, лайков — потерять пару инкрементов при падении Redis не страшно
- Метрики и аналитика — eventual consistency допустима по своей природе
- Нагрузка, при которой замеры показывают, что синхронная запись в БД стала узким местом

**Подводные камни.** При подтверждении только в Redis результат зависит от настроек персистентности, репликации и failover. Они не закрывают окно между двумя независимыми записями в Redis и Kafka. Для платежей и других критичных операций сначала определяют сохраняемый источник истины, границу подтверждения и процедуру восстановления.

## Q39. (!) Что такое Cell-Based Architecture?

**Cell-Based Architecture** (клеточная архитектура) — система разбивается на **независимые изолированные ячейки** (`cells`), и каждая обслуживает свой срез пользователей или данных целиком, полным стеком. Главная цель — ограничить `blast radius`: отказ одной ячейки затрагивает только её пользователей, а не всю систему. Вместо «один большой кластер на всех» получается набор маленьких, изолированных друг от друга.

```mermaid
graph TD
    Router[Global Router] -->|"user 1-1M"| Cell1
    Router -->|"user 1M-2M"| Cell2
    Router -->|"user 2M-3M"| Cell3

    subgraph Cell1
        S1[Service A] & S2[Service B] & DB1[(DB Shard 1)]
    end
    subgraph Cell2
        S3[Service A] & S4[Service B] & DB2[(DB Shard 2)]
    end
    subgraph Cell3
        S5[Service A] & S6[Service B] & DB3[(DB Shard 3)]
    end
```

**Ключевые свойства:**
- **Изоляция отказов** — проблема в Cell 2 не затрагивает Cell 1 и Cell 3
- **Blast radius** — максимальный ущерб от инцидента ограничен одной ячейкой
- **Независимый деплой** — можно обновлять ячейки по очереди (canary по ячейкам)
- **Масштабирование** — добавление ячейки = линейный рост ёмкости

**Применяют:** Amazon (Availability Zones as cells), Slack (sharding по рабочим пространствам), Netflix (regional cells), Salesforce (pods).

**Реализация роутинга:**
```java
@Component
public class CellRouter {
    private final List<CellConfig> cells;

    public CellConfig routeUser(UUID userId) {
        // Детерминированное присвоение ячейки по userId
        int cellIndex = Math.abs(userId.hashCode()) % cells.size();
        return cells.get(cellIndex);
    }

    public CellConfig routeTenant(String tenantId) {
        // Для B2B: один tenant всегда в одной ячейке
        return tenantCellMapping.get(tenantId);
    }
}
```

**Чем это отличается от обычного шардирования.** При шардировании делят только данные (БД), а сервисы остаются общими — значит, остаётся и общая точка отказа на уровне приложения. Ячейка же содержит **полный стек** (все сервисы + своя БД), поэтому она автономна: сбой в одной ячейке физически не может задеть другую, ведь у них нет общих компонентов.

## Q40. Как масштабировать систему в нескольких регионах (Multi-Region)?

**Multi-Region** — развёртывание системы сразу в нескольких географических регионах. Решает три задачи разом: снижает latency (пользователя обслуживает ближайший регион), повышает доступность (выживает падение целого региона) и даёт disaster recovery. Главная сложность — не сами серверы, а согласование данных между регионами через высокую сетевую задержку.

```mermaid
graph TD
    Users_EU[Пользователи EU] --> DNS{GeoDNS / Anycast}
    Users_US[Пользователи US] --> DNS
    Users_APAC[Пользователи APAC] --> DNS

    DNS --> EU[Region: eu-west-1]
    DNS --> US[Region: us-east-1]
    DNS --> APAC[Region: ap-southeast-1]

    EU <-->|"Cross-region<br/>replication"| US
    US <-->|replication| APAC
    APAC <-->|replication| EU
```

**Стратегии согласованности данных:**

| Стратегия | Описание | Применение |
|-----------|----------|-----------|
| **Active-Passive** | Один регион — primary, остальные — read replicas | DR, читающие нагрузки |
| **Active-Active** | Все регионы принимают записи | Глобальные системы |
| **Follow-the-sun** | Primary мигрирует по часовым поясам | Рабочий день бизнеса |

**Главная боль Active-Active — конфликты записи.** Поскольку запись принимают все регионы, два пользователя в разных регионах могут одновременно изменить одну запись, и согласовать это через межрегиональную задержку синхронно нельзя. Способы разрешения:
- `CRDT` — структуры данных, которые сливаются без конфликтов по построению
- `Last-Write-Wins` — побеждает запись с последним таймстампом (просто, но теряет данные)
- бизнес-правила слияния — доменная логика решает, как объединить
- partition данных по регионам — чтобы конкретную запись писал только один регион (конфликта нет вовсе)

**Партиционирование данных по регионам (Data Residency):**
```java
// Пользователи EU → данные хранятся только в eu-west-1
// Пользователи US → данные только в us-east-1
public class RegionAwareRouter {
    public DataSource resolve(User user) {
        return switch (user.region()) {
            case EU -> euDataSource;
            case US -> usDataSource;
            case APAC -> apacDataSource;
        };
    }
}
```

**Ключевые решения:**
- `Amazon Aurora Global Database` — один primary, реплики в 5 регионах, RPO < 1 сек
- `CockroachDB` — built-in multi-region, geo-partitioning
- `Cassandra` — multi-DC replication с `NetworkTopologyStrategy`
- `Spanner` — глобальная согласованность через TrueTime

## Q41. Как предотвратить hotspot при шардировании?

```text
A: 3 шарда по диапазонам ID. ID растут, поступают новые вставки. Чтения в основном точечные.
B: 3 шарда по хэшу ключа. 90% операций увеличивают popular-product-1; остальные ключи распределены равномерно.
В B нужен сходящийся итог всех подтверждённых приращений, единый снимок при параллельных записях не требуется.
Как распределить запись в A и B и что изменится при чтении?
```

```mermaid
flowchart TB
    A["A: вставки с монотонно растущим ID"] --> A1["3 шарда, каждый хранит свой диапазон ID"]
    A --> A2["Чтение по ID частое, чтение диапазонов редкое"]
    B["B: 90% записей увеличивают один счётчик popular-product-1"] --> B1["3 шарда, размещение по полному ключу счётчика"]
    B --> B2["Все подтверждённые приращения должны учитываться. Единый снимок при чтении не нужен."]
```

**Hotspot** (горячая партиция) — один шард принимает несоразмерно большую долю нагрузки и становится узким местом, пока остальные простаивают. Это прямое отрицание цели шардирования: данные распределены, а нагрузка — нет. Типичные причины: плохой ключ шардирования (монотонный или с малой кардинальностью), «звёздные» данные знаменитостей, временные пики. Лечение всегда сводится к одному — сделать распределение нагрузки равномернее.

```mermaid
graph LR
    subgraph "Hotspot (плохой ключ: timestamp)"
        Req1[Запросы] --> HS1[Shard 1<br/>Старые данные<br/>LOW]
        Req1 --> HS2[Shard 2<br/>Вчера<br/>MEDIUM]
        Req1 --> HS3[Shard 3<br/>Сегодня<br/>🔥 OVERLOADED]
    end
    subgraph "Равномерно (хэш ключ)"
        Req2[Запросы] --> GS1[Shard 1<br/>~33%]
        Req2 --> GS2[Shard 2<br/>~33%]
        Req2 --> GS3[Shard 3<br/>~33%]
    end
```

**Причины и решения:**

| Причина | Решение |
|---------|---------|
| Монотонный ID и размещение по диапазонам | Хэш от ID при преимущественно точечном чтении. Составной ключ с распределяющим префиксом, если важны локальные диапазоны |
| «Горячий» ключ | Разделить на бакеты, если это допускают требования к порядку, инвариантам и чтению |
| Всплеск нагрузки по многим ключам | Добавить ёмкость, если профиль допускает распределение работы между узлами |
| Несбалансированное распределение | `Virtual nodes` в consistent hashing |

**Техника salting для горячих ключей:**
```java
String counterId = "popular-product-1";

int saltBuckets = 10;
int salt = Math.floorMod(operationId.hashCode(), saltBuckets);
String shardKey = counterId + "#" + salt;
cache.incrementOnce(shardKey, operationId, 1);

// Отсутствующий бакет даёт нулевой вклад в сумму.
List<CompletableFuture<Long>> futures = IntStream.range(0, saltBuckets)
    .mapToObj(i -> CompletableFuture.supplyAsync(
        () -> cache.getOrDefault(counterId + "#" + i, 0L), readExecutor))
    .toList();
long totalCount = futures.stream()
    .map(CompletableFuture::join)
    .mapToLong(Long::longValue)
    .sum();
```

Хэш разных ID разгружает последний диапазон в A, но чтение диапазона теряет локальность и может обратиться к нескольким шардам. В B хэш одного неизменного ключа сам по себе не разносит записи. Разделение счётчика на бакеты распределяет прибавления при достаточном разбросе бакетов по физическим шардам. Код иллюстрирует инкремент и чтение суммы. При повторе операции её ID должен однозначно определять бакет, а хранилище должно атомарно фиксировать ID операции вместе с инкрементом. Сумма сходится после применения всех приращений. При параллельной записи простое чтение бакетов не даёт атомарного снимка. [Bigtable, проектирование ключей](https://docs.cloud.google.com/bigtable/docs/schema-design)

**Мониторинг hotspots:**
- Prometheus метрика `requests_per_shard` — аномальный рост одного шарда
- В `Cassandra`: `nodetool tpstats`, `nodetool tablestats` — `Read Latency` по нодам
- В `Kafka`: consumer lag per partition через AKHQ/Confluent Control Center
- В `Redis Cluster`: `redis-cli --cluster info` — `keys` и `used_memory` по нодам

---

## See also

- [Распределённые системы](distributed-systems-interview.md) — CAP теорема, репликация, партиционирование и согласованность
- [Стратегии кэширования](caching-strategies-interview.md) — Cache-Aside, Write-Through, CDN и локальные кэши для снижения нагрузки
- [Балансировка нагрузки](load-balancing-interview.md) — алгоритмы балансировки, health checks и горизонтальное масштабирование
- [Архитектура баз данных](../databases/database-architecture-interview.md) — шардирование, read replica и партиционирование для масштабирования
- [Микросервисная архитектура](microservices-interview.md) — декомпозиция и независимое масштабирование сервисов
- [CQRS и Event Sourcing](cqrs-event-sourcing-interview.md) — разделение read/write нагрузки для масштабирования
- [Apache Kafka](../messaging/kafka-interview.md) — партиционирование и потоковая обработка для высокопроизводительных систем
- [Kubernetes](../devops/kubernetes-interview.md) — HPA, VPA и автоматическое масштабирование приложений

- [API Gateway](api-gateway-interview.md)
- [BFF Pattern](bff-pattern-interview.md)
- [Стратегии кэширования](caching-strategies-interview.md)
- [CAP-теорема](cap-theorem-interview.md)
- [Clean Architecture](clean-architecture-interview.md)
- [Паттерны согласованности](consistency-patterns-interview.md)
