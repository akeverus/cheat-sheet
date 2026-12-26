---
title: "Вопросы на собеседовании: Стратегии кэширования"
description: "Полный набор вопросов по стратегиям кэширования: Cache-Aside, Write-Through, Write-Behind, TTL/инвалидация, Spring Cache, Caffeine, Redis, многоуровневый кэш, stampede, coherence, мониторинг и выбор технологий."
tags:
  - interview
  - architecture
  - caching-strategies-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Стратегии кэширования"
  - "Caching strategies interview"
  - "Кэширование собеседование"
prerequisites: []
next: []
updated: "2026-11-09"
---
# Вопросы на собеседовании: Стратегии кэширования

Краткое введение: типичные вопросы по **стратегиям кэширования** — локальный и распределённый кэш, `Cache-Aside`, `Write-Through`, `Write-Behind`, `TTL`, инвалидация, `Spring Cache`, `Caffeine`, `Redis`, stampede, мониторинг. Стратегии кэширования критичны для производительности и консистентности; на собеседованиях часто спрашивают про выбор паттерна, конфигурацию в `Spring Boot` и поведение при сбоях.

## Полезные ссылки

### Источники

- [Spring Cache Abstraction](https://docs.spring.io/spring-framework/reference/integration/cache.html) — официальная документация Spring Cache
- [Spring Data Redis Cache](https://docs.spring.io/spring-data/redis/reference/redis/redis-cache.html) — конфигурация RedisCacheManager
- [Spring Boot Cache](https://docs.spring.io/spring-boot/reference/io/caching.html) — настройка провайдеров
- [CaffeineCacheManager API](https://docs.spring.io/spring-framework/docs/6.1.8/javadoc-api/org/springframework/cache/caffeine/CaffeineCacheManager.html) — per-cache конфигурация
- [Redis Keyspace Notifications](https://redis.io/docs/latest/manual/keyspace-notifications/) — события и ограничения доставки
- [Redis distributed locks](https://redis.io/docs/latest/develop/use/patterns/distributed-locks/) — безопасное снятие блокировки

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы кэширования**
- [Q1. (!) Что такое локальный кэш и распределённый кэш?](#q1--что-такое-локальный-кэш-и-распределённый-кэш)
- [Q2. Что такое многоуровневый кэш (L1/L2)?](#q2-что-такое-многоуровневый-кэш-l1l2)
- [Q3. Что такое HTTP-кэш (браузерный и прокси)?](#q3-что-такое-http-кэш-браузерный-и-прокси)
- [Q4. Что такое hit ratio и miss ratio?](#q4-что-такое-hit-ratio-и-miss-ratio)
- [Q5. (!) Что такое eviction policy и какие бывают?](#q5--что-такое-eviction-policy-и-какие-бывают)

**Spring Cache и аннотации**
- [Q6. (!) Как работает Spring Cache Abstraction?](#q6--как-работает-spring-cache-abstraction)
- [Q7. (!) Как использовать @Cacheable, @CacheEvict и @CachePut?](#q7--как-использовать-cacheable-cacheevict-и-cacheput)
- [Q8. Как настроить Caffeine Cache в Spring Boot?](#q8-как-настроить-caffeine-cache-в-spring-boot)
- [Q9. (!) Как настроить Redis Cache в Spring Boot?](#q9--как-настроить-redis-cache-в-spring-boot)
- [Q10. Как использовать несколько CacheManager в одном приложении?](#q10-как-использовать-несколько-cachemanager-в-одном-приложении)

**Стратегии записи и чтения**
- [Q11. (!) Что такое Cache-Aside (Lazy Loading)?](#q11--что-такое-cache-aside-lazy-loading)
- [Q12. (!) Что такое Write-Through?](#q12--что-такое-write-through)
- [Q13. Что такое Write-Behind (Write-Back)?](#q13-что-такое-write-behind-write-back)
- [Q14. Что такое Read-Through Cache?](#q14-что-такое-read-through-cache)
- [Q15. Что такое Write-Around и когда его использовать?](#q15-что-такое-write-around-и-когда-его-использовать)
- [Q16. (!) Когда использовать TTL, а когда инвалидацию по событию?](#q16--когда-использовать-ttl-а-когда-инвалидацию-по-событию)

**Проблемы кэширования**
- [Q17. (!) Что такое cache stampede (thundering herd) и как его избежать?](#q17--что-такое-cache-stampede-thundering-herd-и-как-его-избежать)
- [Q18. Что такое cache penetration и cache avalanche?](#q18-что-такое-cache-penetration-и-cache-avalanche)
- [Q19. (!) Как обеспечить консистентность кэша и БД?](#q19--как-обеспечить-консистентность-кэша-и-бд)
- [Q20. Что такое stale-while-revalidate и когда применять?](#q20-что-такое-stale-while-revalidate-и-когда-применять)

**Ключи, сериализация и дизайн**
- [Q21. Что такое cache key design и какие ошибки избегать?](#q21-что-такое-cache-key-design-и-какие-ошибки-избегать)
- [Q22. Как кэшировать списки и пагинированные результаты?](#q22-как-кэшировать-списки-и-пагинированные-результаты)
- [Q23. (!) Что такое cache serialization и какие форматы предпочтительны?](#q23--что-такое-cache-serialization-и-какие-форматы-предпочтительны)
- [Q24. Что такое cache invalidation по тегу?](#q24-что-такое-cache-invalidation-по-тегу)

**Кэширование в микросервисах**
- [Q25. Как кэшировать в микросервисной архитектуре?](#q25-как-кэшировать-в-микросервисной-архитектуре)
- [Q26. Что такое Near Cache и когда его использовать?](#q26-что-такое-near-cache-и-когда-его-использовать)
- [Q27. Что такое cache warming и когда его применять?](#q27-что-такое-cache-warming-и-когда-его-применять)
- [Q28. (!) Что такое cache coherence в распределённом кэше?](#q28--что-такое-cache-coherence-в-распределённом-кэше)

**Выбор технологий и production**
- [Q29. Как выбрать TTL для кэша?](#q29-как-выбрать-ttl-для-кэша)
- [Q30. (!) Как выбирать между Caffeine, Redis и Hazelcast?](#q30--как-выбирать-между-caffeine-redis-и-hazelcast)
- [Q31. Как мониторить кэш в production?](#q31-как-мониторить-кэш-в-production)
- [Q32. (!) Как обрабатывать сбои кэша (Redis unavailable)?](#q32--как-обрабатывать-сбои-кэша-redis-unavailable)
- [Q33. Как обеспечить безопасность кэша (Redis)?](#q33-как-обеспечить-безопасность-кэша-redis)
- [Q34. Как тестировать кэширование (unit, integration)?](#q34-как-тестировать-кэширование-unit-integration)
- [Q35. Как кэш влияет на латентность и throughput приложения?](#q35-как-кэш-влияет-на-латентность-и-throughput-приложения)
- [Q36. Что такое cache partitioning и зачем оно нужно?](#q36-что-такое-cache-partitioning-и-зачем-оно-нужно)
- [Q37. Что такое cache coherence в мультидатацентровой среде?](#q37-что-такое-cache-coherence-в-мультидатацентровой-среде)
- [Q38. Как измерять и интерпретировать метрики кэша в production?](#q38-как-измерять-и-интерпретировать-метрики-кэша-в-production)

**Продвинутые темы**
- [Q39. (!) Как предотвратить cache stampede с помощью distributed lock?](#q39--как-предотвратить-cache-stampede-с-помощью-distributed-lock)
- [Q40. (!) Что такое probabilistic early expiration (PER) и как оно работает?](#q40--что-такое-probabilistic-early-expiration-per-и-как-оно-работает)
- [Q41. Как организовать cache warming при старте приложения?](#q41-как-организовать-cache-warming-при-старте-приложения)
- [Q42. (!) Как работает инвалидация кэша через pub/sub (Redis Keyspace Notifications)?](#q42--как-работает-инвалидация-кэша-через-pubsub-redis-keyspace-notifications)

---

## Q1. (!) Что такое локальный кэш и распределённый кэш?

```mermaid
flowchart LR
    subgraph P1["Процесс A"]
        A["Приложение A"] --- CA["Caffeine"]
    end
    subgraph P2["Процесс B"]
        B["Приложение B"] --- CB["Caffeine"]
    end
    A --- R[("Redis")]
    B --- R
    X["Ключа x нет в Redis и в Caffeine B.<br/>A записал x только в свой Caffeine.<br/>Увидит ли B эту запись через свои кэши?"] --- B
```

Это два способа разместить кэш относительно приложения. **Локальный** живёт внутри процесса (быстро, но у каждого инстанса свой), **распределённый** — на отдельных серверах (медленнее, но общий для всех). Выбор между ними — это компромисс между латентностью и согласованностью.

**Локальный кэш** — кэш в памяти процесса приложения (`Caffeine`, `Guava Cache`, `Ehcache`).
- **Плюсы:** доступ без сетевого вызова; задержка зависит от ключа, размера данных и конкуренции потоков.
- **Минусы:** не разделяется между инстансами — при масштабировании у каждого инстанса свой кэш; инвалидация на других узлах сложнее.

**Распределённый кэш** — кэш на отдельных узлах (`Redis`, `Memcached`, `Hazelcast`).
- **Плюсы:** общий кэш для всех инстансов; централизованная инвалидация.
- **Минусы:** сетевая задержка, зависимость от доступности кэш-сервера, необходимость сериализации (см. [вопросы по Redis](../databases/redis-interview.md)).

```mermaid
graph LR
    subgraph "Локальный кэш"
        A1[App Instance 1] --> C1[Caffeine L1]
        A2[App Instance 2] --> C2[Caffeine L1]
    end
    subgraph "Распределённый кэш"
        A1 --> R[Redis]
        A2 --> R
    end
    R --> DB[(Database)]
    C1 -.->|miss| R
    C2 -.->|miss| R
```

**На собеседовании:** ожидают, что кандидат объяснит компромисс между латентностью и согласованностью, и предложит гибридный подход (L1 + L2): локальный кэш для скорости, распределённый — для общего состояния.

## Q2. Что такое многоуровневый кэш (L1/L2)?

```text
Ключ user:42 отсутствует в L1 (Caffeine) и L2 (Redis).
В БД хранится User(42, "Анна"). Два вызова getUser(42) идут подряд в одном процессе.
Контракт чтения: проверяем L1, затем при промахе L2, а при двойном промахе читаем БД.
При попадании в L2 заполняем L1. После чтения из БД заполняем сначала L2, затем L1.
Запись завершается до ответа. Операции успешны, данные не меняются, записи
не истекают и не вытесняются. Какие чтения и записи сделает каждый вызов?
```

```mermaid
flowchart LR
    A["Один процесс<br/>getUser(42), затем getUser(42)"] --- C["L1 Caffeine<br/>user:42 отсутствует"]
    A --- R[("L2 Redis<br/>user:42 отсутствует")]
    A --- D[("БД<br/>User(42, Анна)")]
```

**Многоуровневый кэш** объединяет два слоя, чтобы взять лучшее от каждого: скорость локального кэша и общий второй уровень; согласованность L1 требует отдельной инвалидации. **L1** — локальный (`Caffeine`), **L2** — распределённый (`Redis`).

Запрос сначала проверяет `L1`, затем при промахе переходит к `L2`. Если в `L2` тоже нет записи, запрос читает БД. При попадании в Redis значение записывается в Caffeine. При загрузке из БД сервис записывает результат сначала в Redis, затем в Caffeine. Первый вызов читает Caffeine, Redis и БД и заполняет оба кэша. Второй читает только Caffeine и ничего не записывает.

```mermaid
flowchart LR
    Client([Запрос]) --> L1{L1 Caffeine}
    L1 -->|hit| Response([Ответ])
    L1 -->|miss| L2{L2 Redis}
    L2 -->|hit| WriteL1[Записать в L1]
    WriteL1 --> Response
    L2 -->|miss| DB[(БД)]
    DB --> WriteL2[Записать в L2]
    WriteL2 --> WriteL1
```

**Пример двухуровневого доступа:**

```java
@Service
@RequiredArgsConstructor
public class UserService {
    private final Cache<String, User> localCache;  // Caffeine L1
    private final RedisTemplate<String, User> redis; // L2
    private final UserRepository userRepository;

    public User getUser(Long id) {
        String key = "user:" + id;

        // L1 — локальный кэш
        User user = localCache.getIfPresent(key);
        if (user != null) return user;

        // L2 — Redis
        user = redis.opsForValue().get(key);
        if (user != null) {
            localCache.put(key, user);
            return user;
        }

        // БД
        user = userRepository.findById(id).orElseThrow();
        redis.opsForValue().set(key, user, Duration.ofMinutes(30));
        localCache.put(key, user);
        return user;
    }
}
```

**Нюанс с TTL.** `TTL` в `L1` часто выбирают короче, чем в `L2`, чтобы ограничить время устаревания при потере события. Конкретные сроки зависят от требований к свежести и нагрузки; TTL не гарантирует мгновенного обновления.

**Подводный камень.** При обновлении данных мало очистить `L2` — нужно сбросить `L1` во **всех** инстансах сразу, иначе они продолжат отдавать старое значение из локальной памяти. Для этого рассылают событие инвалидации через `Redis Pub/Sub`. Подробнее о реализации в [Spring Boot](../frameworks/spring/spring-boot-interview.md).

## Q3. Что такое HTTP-кэш (браузерный и прокси)?

**HTTP-кэш** — это кэширование ответов на стороне клиента и прокси по специальным заголовкам (`Cache-Control`, `ETag`, `Last-Modified`). Браузер и прокси (`CDN`, `Nginx`) хранят полученный ответ и при повторном запросе отдают его сами, не обращаясь к серверу.

**Как работает условный запрос (валидация).** Сервер вместе с ответом может отдать `ETag` — непрозрачный валидатор версии, не обязательно хеш тела. Когда срок свежести истёк, клиент не запрашивает данные заново, а шлёт `If-None-Match` с этим `ETag`. Если данные не изменились, сервер отвечает **304 Not Modified** без тела — клиент берёт версию из своего кэша, а по сети уходит лишь короткий заголовок. Так экономится трафик при сохранении актуальности. Для персональных данных кэширование на прокси отключают через `private` или `no-store`.

**Пример конфигурации в `Spring`:**

```java
@GetMapping("/products/{id}")
public ResponseEntity<Product> getProduct(@PathVariable Long id) {
    Product product = productService.findById(id);
    return ResponseEntity.ok()
        .cacheControl(CacheControl.maxAge(1, TimeUnit.HOURS).cachePublic())
        .eTag(String.valueOf(product.getVersion()))
        .body(product);
}
```

**Рекомендация по типам ресурсов:**
- **Статика** (`JS/CSS`) — `Cache-Control: public, max-age=31536000` (год) с версией в имени файла: новый билд = новое имя = гарантированно свежий ресурс.
- **API** — политику выбирают по типу ответа; публичным ответам может подойти `ETag`, а персональные не кладут в общий кэш.
- **Персональные данные** — `Cache-Control: private, no-store`: на общих прокси такое кэшировать нельзя.

## Q4. Что такое hit ratio и miss ratio?

**Hit ratio** — доля запросов, обслуженных из кэша: `hit_ratio = hits / (hits + misses)`. **Miss ratio** = 1 - hit_ratio. Это один из индикаторов полезности кэша. Его читают вместе с задержкой, стоимостью промаха, распределением ключей и нагрузкой на источник: высокий hit ratio сам по себе не гарантирует меньшую пользовательскую задержку.

**Цель** задают для каждого кэша по профилю чтений и допустимой нагрузке на источник. Для персональных данных hit ratio закономерно ниже: ключей много, каждый запрашивается редко, поэтому большинство запросов попадает в БД (высокая кардинальность ключей). Метрики снимают через `Redis INFO stats` (`keyspace_hits`, `keyspace_misses`) или `Micrometer CacheMetrics`.

**Рекомендация по мониторингу:**
- Алерт по отклонению от своей базовой линии с учётом влияния на источник.
- Дашборд с трендом по каждому кэшу отдельно.
- Падение сразу после деплоя — ожидаемо (кэш холодный); дайте время на прогрев, прежде чем считать это инцидентом.

Подробнее о метриках в [вопросах по наблюдаемости](../monitoring/observability-interview.md).

## Q5. (!) Что такое eviction policy и какие бывают?

**Eviction policy** — правило, по которому кэш выбирает, какую запись удалить, когда место закончилось. Память конечна, а данных потенциально больше, чем влезает, — поэтому при добавлении новой записи в полный кэш одну из старых нужно вытеснить. От выбора политики напрямую зависит hit ratio: хорошая политика выкидывает то, что вряд ли запросят снова.

Основные политики:

| Политика | Описание | Когда использовать |
|----------|----------|--------------------|
| **LRU** | Вытесняются наименее недавно использованные | Большинство сценариев |
| **LFU** | Наименее часто используемые | Когда важна частота обращений |
| **TTL** | Удаление по истечении времени | Данные с ограниченным сроком актуальности |
| **FIFO** | Первым пришёл — первым вытеснен | Простые сценарии |
| **Window TinyLFU** | Сочетает свежесть и оценку частоты | Подходящий для многих нагрузок алгоритм Caffeine |

`Caffeine` использует политику на основе Window TinyLFU: она учитывает недавние обращения и частоту. Выигрыш над LRU зависит от распределения запросов. В `Redis` поведение при достижении лимита памяти задают через `maxmemory-policy`: при `noeviction` новые записи получают ошибку, а политики вытеснения выбирают кандидатов на удаление.

```conf
maxmemory 256mb
maxmemory-policy allkeys-lru
```

Варианты в `Redis`: `allkeys-lru`, `volatile-lru`, `allkeys-lfu`, `volatile-ttl`, `noeviction`.

## Q6. (!) Как работает Spring Cache Abstraction?

```java
// Режим PROXY. A и B запускают отдельно с пустым кэшем users.
// Запись 42 есть в БД. usersService внедрён как Spring-бин.
@Configuration
@EnableCaching
class CacheConfig {
}

@Service
@RequiredArgsConstructor
class UsersService {
    private final UserRepository repository;

    @Cacheable("users")
    public User findById(long id) {
        return repository.findById(id).orElseThrow();
    }

    public User findViaSameInstance() {
        return this.findById(42);
    }
}

// A: usersService.findById(42)
// B: usersService.findViaSameInstance()
// В каком сценарии результат появится в кэше users?
```

```mermaid
sequenceDiagram
    participant C as Клиент
    participant S as Spring-бин UsersService
    Note over C,S: Независимые сценарии. Каждый начинается с пустым users.
    C->>S: A. findById(42)
    C->>S: B. findViaSameInstance()
    Note over S: B вызывает this.findById(42)
```

`Spring Cache Abstraction` — единый API кэширования поверх разных провайдеров (`Caffeine`, `Redis`, `EhCache`): код помечается аннотациями, а конкретный кэш меняется в конфигурации без правок бизнес-логики. Включается через `@EnableCaching`, а работает за счёт AOP-прокси: Spring оборачивает бин в прокси, и при вызове метода с `@Cacheable` сначала отрабатывает прокси — проверяет кэш и обращается к самому методу только при промахе.

```java
@Configuration
@EnableCaching
public class CacheConfig {
    // Spring Boot автоматически подберёт CacheManager
    // на основе зависимостей в classpath
}
```

```mermaid
sequenceDiagram
    participant Client
    participant Proxy as AOP Proxy
    participant Cache as CacheManager
    participant Service as Метод сервиса
    participant DB as БД

    Client->>Proxy: findById(42)
    Proxy->>Cache: get("users::42")
    alt cache hit
        Cache-->>Proxy: User
        Proxy-->>Client: User
    else cache miss
        Cache-->>Proxy: null
        Proxy->>Service: findById(42)
        Service->>DB: SELECT ...
        DB-->>Service: User
        Service-->>Proxy: User
        Proxy->>Cache: put("users::42", User)
        Proxy-->>Client: User
    end
```

**Подводные камни (классические вопросы на собеседовании):**
- **Самовызов не кэшируется.** Внутренний вызов `this.method()` идёт напрямую, минуя прокси, — кэш не сработает. Перехват возможен только когда метод дёргают извне, через бин. Обычно выносят вызываемый метод в отдельный бин; режим AspectJ имеет другую семантику перехвата.
- Хранение `null` зависит от CacheManager: у Spring `CaffeineCacheManager` оно разрешено по умолчанию через адаптер, а настройки других провайдеров могут отличаться. Чтобы не кэшировать пустой результат, используйте `unless = "#result == null"`.
- Прокси не может перехватить вызов приватного метода с `@Cacheable`.

## Q7. (!) Как использовать @Cacheable, @CacheEvict и @CachePut?

```java
// Вызовы идут через внедрённый Spring-бин в режиме PROXY.
// products пуст. У Product есть свойство id типа Long. У всех версий товара ID 42L.
// Товар существует. Обращения к БД и коммиты успешны.
// Вызовы идут последовательно вне общей внешней транзакции.
// К началу следующего вызова операции предыдущего вызова с кэшем завершены.
// Между вызовами нет истечения TTL и других обращений к кэшу.
@Cacheable(value = "products", key = "#p0", unless = "#result == null")
public Product findById(Long id) {
    return productRepository.findById(id).orElse(null);
}

@CachePut(value = "products", key = "#p0.id")
@Transactional
public Product update(Product product) {
    return productRepository.save(product);
}

@CacheEvict(value = "products", key = "#p0")
@Transactional
public void delete(Long id) {
    productRepository.deleteById(id);
}

// findById(42L) → findById(42L) → update(изменённый товар 42)
// → findById(42L) → delete(42L)
// Какие методы обращаются к БД и как меняется products?
```

Три аннотации покрывают полный жизненный цикл записи в кэше, и их легко перепутать:
- **`@Cacheable`** — для чтения: при промахе выполняет метод и кладёт результат в кэш, при попадании метод вообще не вызывается.
- **`@CachePut`** — для записи: **всегда** выполняет метод и обновляет кэш свежим значением (в отличие от `@Cacheable`, который при попадании пропускает метод).
- **`@CacheEvict`** — для удаления: выбрасывает запись из кэша (или весь кэш через `allEntries`).

В этом сценарии каждый вызов видит результат предыдущей операции с кэшем. Первый поиск загружает товар из БД, второй возвращает запись из кэша. Обновление сохраняет товар и помещает в кэш результат `save`. Следующий поиск получает это значение без запроса к БД. Успешное удаление удаляет товар из БД и ключ из кэша.

Spring предоставляет позиционные аргументы SpEL `#p0` и `#p1` независимо от наличия имён параметров в байткоде. `#p0.id` читает свойство первого аргумента, поэтому поиск, обновление и удаление используют один и тот же ключ типа `Long`. [Контекст SpEL в Spring Cache](https://docs.spring.io/spring-framework/reference/integration/cache/annotations.html#cache-spel-context)

Пример с разбором каждого случая:

```java
@Service
public class ProductService {

    // @Cacheable — кэширует результат; при повторном вызове
    // с тем же ключом метод не выполняется
    @Cacheable(value = "products", key = "#p0",
               unless = "#result == null")
    public Product findById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    // @Cacheable с составным ключом
    @Cacheable(value = "productSearch",
               key = "#p0 + ':' + #p1")
    public List<Product> search(String category, int page) {
        return productRepository.findByCategory(category,
            PageRequest.of(page, 20));
    }

    // @CachePut — всегда выполняет метод и обновляет кэш
    @CachePut(value = "products", key = "#p0.id")
    @Transactional
    public Product update(Product product) {
        return productRepository.save(product);
    }

    // @CacheEvict — удаляет запись из кэша
    @CacheEvict(value = "products", key = "#p0")
    @Transactional
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    // @CacheEvict — очистка всего кэша
    @CacheEvict(value = "products", allEntries = true)
    @Scheduled(fixedRate = 3600000) // каждый час
    public void evictAllProducts() {
        log.info("Products cache cleared");
    }

    // @Caching — комбинация аннотаций
    @Caching(
        put = @CachePut(value = "products", key = "#p0.id"),
        evict = @CacheEvict(value = "productSearch",
                            allEntries = true)
    )
    @Transactional
    public Product save(Product product) {
        return productRepository.save(product);
    }
}
```

**Ключевые параметры:**
- `value` / `cacheNames` — имя кэша
- `key` — SpEL-выражение для ключа (по умолчанию — все аргументы метода)
- `condition` задаёт условие кэширования, например `condition = "#p0 > 10"`
- `unless` — условие исключения результата: `unless = "#result.size() == 0"`
- `sync = true` — синхронизация вычисления одного ключа в рамках возможностей провайдера; между инстансами координация не гарантируется

## Q8. Как настроить Caffeine Cache в Spring Boot?

```text
Spring Boot 3.3, Caffeine 3.1.
Кэш products: срок после записи 30 минут, максимум 500 записей.
Кэш users: срок после записи 5 минут, максимум 200 записей.
Как задать обе политики в одном менеджере кэшей?
```

Для Spring Boot 3.3 с Caffeine 3.1 общий размер и TTL удобно задать через `spring.cache.caffeine.spec`. Если разные кэши требуют разных правил, используйте `CaffeineCacheManager.registerCustomCache`: синхронная перегрузка доступна с Spring Framework 5.2.8, перегрузка для AsyncCache с 6.1. `SimpleCacheManager` для этого не обязателен.

```groovy
implementation 'org.springframework.boot:spring-boot-starter-cache'
implementation 'com.github.ben-manes.caffeine:caffeine'
```

Общая настройка:

```yaml
spring:
  cache:
    type: caffeine
    cache-names: products,users
    caffeine:
      spec: maximumSize=500,expireAfterWrite=10m
```

Для разных TTL создайте один менеджер и зарегистрируйте каждый нативный кэш с собственной политикой:

```java
@Bean
CacheManager cacheManager() {
    CaffeineCacheManager manager = new CaffeineCacheManager();
    manager.registerCustomCache("products", Caffeine.newBuilder()
        .maximumSize(500).expireAfterWrite(Duration.ofMinutes(30))
        .recordStats().build());
    manager.registerCustomCache("users", Caffeine.newBuilder()
        .maximumSize(200).expireAfterWrite(Duration.ofMinutes(5))
        .recordStats().build());
    return manager;
}
```

`recordStats()` нужен для статистики Caffeine. Автоматическую привязку метрик через Spring Boot Actuator проверяют отдельно: уже существующие при старте кэши подхватываются, созданные позднее регистрируют через `CacheMetricsRegistrar`. [API `registerCustomCache`](https://docs.spring.io/spring-framework/docs/6.1.8/javadoc-api/org/springframework/cache/caffeine/CaffeineCacheManager.html).

## Q9. (!) Как настроить Redis Cache в Spring Boot?

```text
Spring Data Redis 3.5.x и Jackson 2.
Кэш users хранит UserDto до 5 минут, products хранит ProductDto до 30 минут.
Прочие кэши используют TTL 10 минут. Ключи строковые, значения хранятся в JSON
и при чтении должны восстанавливаться в исходный тип DTO.
Как настроить общую сериализацию и разные сроки для имён кэшей?
```

Для Spring Data Redis 3.5.x и Jackson 2 подключите стартеры `data-redis` и `cache`. Адрес Redis и общий TTL можно задать в `application.yml`. Разные TTL по именам кэшей и формат значений задаются конфигурацией `RedisCacheManager`.

**Зависимость:**
```groovy
implementation 'org.springframework.boot:spring-boot-starter-data-redis'
implementation 'org.springframework.boot:spring-boot-starter-cache'
implementation 'com.fasterxml.jackson.core:jackson-databind'
```

**application.yml:**
```yaml
spring:
  data:
    redis:
      host: localhost
      port: 6379
      password: ${REDIS_PASSWORD}
      timeout: 2000ms
  cache:
    type: redis
    redis:
      time-to-live: 10m
      cache-null-values: false
```

**Программная конфигурация с JSON-сериализацией:**

```java
@Configuration
@EnableCaching
public class RedisCacheConfig {

    @Bean
    public RedisCacheManager cacheManager(
            RedisConnectionFactory connectionFactory) {

        // Конфигурация по умолчанию
        RedisCacheConfiguration defaultConfig =
            RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(10))
                .disableCachingNullValues()
                .serializeKeysWith(
                    SerializationPair.fromSerializer(
                        new StringRedisSerializer()))
                .serializeValuesWith(
                    SerializationPair.fromSerializer(
                        new GenericJackson2JsonRedisSerializer()));

        // Разные TTL для разных кэшей
        Map<String, RedisCacheConfiguration> configs = Map.of(
            "users", defaultConfig.entryTtl(Duration.ofMinutes(5)),
            "products", defaultConfig.entryTtl(Duration.ofMinutes(30))
        );

        return RedisCacheManager.builder(connectionFactory)
            .cacheDefaults(defaultConfig)
            .withInitialCacheConfigurations(configs)
            .transactionAware()
            .build();
    }
}
```

**Важно:** стандартная конфигурация `GenericJackson2JsonRedisSerializer` использует сведения о типе (обычно `@class`); при переименовании класса старые записи могут не десериализоваться. Этот вариант предполагает доверенный кэш и совместимые версии DTO у всех читателей и писателей. Если набор типов фиксирован для каждого кэша, можно назначить отдельный типизированный сериализатор каждому имени. В Spring Data Redis 4.x используйте Jackson 3 API и отдельно проверьте совместимость с ранее записанными значениями (см. Q23). [Миграция Spring Data Redis 4.0](https://docs.spring.io/spring-data/redis/reference/upgrading.html#upgrading.from-3.x-to-4.x). Используйте версию в ключе или управляемую миграцию, если этот формат выбран. Подробнее о `Redis` в [вопросах по Redis](../databases/redis-interview.md).

## Q10. Как использовать несколько CacheManager в одном приложении?

Несколько `CacheManager` нужны, когда разным данным подходят разные хранилища. **Типичный сценарий:** `Caffeine` для горячих локальных данных (минимальная латентность) + `Redis` для общего кэша между инстансами. Один бин помечают `@Primary` — он используется по умолчанию; остальные выбирают явно через `cacheManager = "..."` в аннотации.

```java
// Кастомного CacheResolver и CachingConfigurer в контексте нет.
@Configuration
@EnableCaching
public class MultiCacheConfig {

    @Bean
    @Primary
    public CacheManager caffeineCacheManager() {
        CaffeineCacheManager manager = new CaffeineCacheManager("hotData");
        manager.setCaffeine(Caffeine.newBuilder()
            .maximumSize(100)
            .expireAfterWrite(Duration.ofMinutes(1)));
        return manager;
    }

    @Bean("redisCacheManager")
    public CacheManager redisCacheManager(
            RedisConnectionFactory factory) {
        return RedisCacheManager.builder(factory)
            .cacheDefaults(RedisCacheConfiguration.defaultCacheConfig()
                .entryTtl(Duration.ofMinutes(30)))
            .build();
    }
}

@Service
public class ProductService {

    @Cacheable("hotData")
    public Product getHotProduct(Long id) { ... }

    @Cacheable(value = "allProducts",
               cacheManager = "redisCacheManager")
    public Product getProduct(Long id) { ... }
}
```

## Q11. (!) Что такое Cache-Aside (Lazy Loading)?

```text
Кэш пуст. Он предоставляет get(key), put(key, value) и delete(key).
БД содержит User(42). Два последовательных чтения user:42 идут через приложение.
После первого чтения запись должна быть в кэше. Между чтениями она не истекает.
Кто должен обратиться к БД при промахе и кто заполнит кэш?
```

```mermaid
flowchart LR
    R["Два последовательных чтения user:42"] --> A["Приложение"]
    A --- C["Пустой кэш<br/>get, put, delete"]
    A --- D[("БД<br/>User(42)")]
```

`Cache-Aside` (он же Lazy Loading) — стратегия, где **кэшем управляет само приложение**, а не кэш-библиотека. Логика простая: при чтении сначала смотрим в кэш; промах — грузим из БД и кладём в кэш. При записи обновляем БД и удаляем ключ из кэша (инвалидируем), чтобы следующее чтение подтянуло свежие данные. «Lazy» — потому что кэш наполняется лениво, только теми данными, которые реально запросили.

```mermaid
sequenceDiagram
    participant App as Приложение
    participant Cache as Кэш
    participant DB as БД

    Note over App,DB: Чтение (Cache-Aside)
    App->>Cache: get(key)
    alt hit
        Cache-->>App: данные
    else miss
        Cache-->>App: null
        App->>DB: SELECT
        DB-->>App: данные
        App->>Cache: put(key, данные)
    end

    Note over App,DB: Запись (Invalidate)
    App->>DB: UPDATE
    DB-->>App: COMMIT завершён
    App->>Cache: delete(key)
```

**Реализация в `Spring`:**

Событие публикуется в транзакции записи. При внешней транзакции обработчик ждёт её успешного коммита. В этом примере он удаляет запись из обычного кэша без отложенных операций.

```java
@Cacheable(value = "users", key = "#p0")
public User findById(Long id) {
    return userRepository.findById(id).orElseThrow();
}

@Transactional
public User update(User user) {
    User saved = userRepository.save(user);
    applicationEventPublisher.publishEvent(new UserChanged(saved.getId()));
    return saved;
}

@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
public void evict(UserChanged event) {
    cacheManager.getCache("users").evict(event.id());
}
```

Другой вариант использует обычное удаление через кэш, настроенный как transaction-aware. При вызове `Cache.evict()` внутри активной транзакции Spring откладывает операцию до коммита. `evictIfPresent()` нельзя отложить этим декоратором. [Транзакционные события Spring](https://docs.spring.io/spring-framework/reference/data-access/transaction/event.html) · [TransactionAwareCacheDecorator](https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/cache/transaction/TransactionAwareCacheDecorator.html).

**Плюсы:** кэш хранит запрошенные данные и не является источником истины. При недоступности кэша нужна явная политика деградации: сам вызов кэша может завершиться ошибкой.

**Минусы:**
- При промахе — два обращения подряд (кэш + БД) и заполнение кэша.
- Возможна гонка чтения и записи: один поток читает старое значение из БД и кладёт его в кэш ровно в тот момент, когда другой уже обновил БД, — в кэш попадают устаревшие данные.

**Правило записи:** после успешного коммита БД инвалидировать ключ; при сбое инвалидации нужен повтор или TTL (см. Q19).

## Q12. (!) Что такое Write-Through?

**Write-Through** означает, что запись проходит через кэш-слой и синхронно сохраняется в системе-источнике. Ответ об успехе не должен опережать необходимую фиксацию данных. Конкретный порядок операций, атомарность и поведение при частичном сбое задаёт реализация, а не название паттерна.

При записи в БД и затем в кэш без общей транзакции возможен промежуток между шагами. Если БД сохранила значение, а обновление кэша не удалось, там может остаться старая копия; нужен сброс, повтор с контролем версии или короткий TTL. Если кэш обновился раньше коммита БД, читатель может увидеть неподтверждённые данные. Поэтому `@CachePut` рядом с `@Transactional` само по себе не даёт атомарности кэша и БД. Транзакционно осведомлённый CacheManager откладывает `put`/`evict` до успешного коммита, но сбой после коммита всё ещё требует стратегии восстановления.

Write-Through полезен, когда после записи ожидают частые чтения и синхронная стоимость обновления кэша приемлема. Для критичных данных опираются на БД как источник истины и проверяют сбои между шагами. [Spring transaction-aware cache](https://docs.spring.io/spring-framework/docs/6.1.x/javadoc-api/org/springframework/cache/transaction/TransactionAwareCacheDecorator.html).

## Q13. Что такое Write-Behind (Write-Back)?

```mermaid
flowchart LR
    C["Клиент получил подтверждение записи x = 2"] --- O["Наблюдения в момент ответа"]
    O --- K["Кэш: x = 2"]
    O --- Q["Запись x = 2 зафиксирована в надёжной очереди до ответа"]
    O --- D[("БД, источник истины: x = 1")]
```

**Write-Behind** (Write-Back) — запись принимается кэширующим слоем, а в БД попадает позже асинхронно. Подтверждать успех до надёжной фиксации очереди рискованно: сбой может потерять изменения. В отличие от `Write-Through`, источник здесь обновляется позже; задержка подтверждения зависит от того, фиксируется ли изменение в надёжной очереди до ответа. Батчинг ещё и разгружает БД — десятки изменений превращаются в один `batch UPDATE`.

```mermaid
sequenceDiagram
    participant App as Приложение
    participant Cache as Кэш
    participant Queue as Очередь
    participant Worker as Worker
    participant DB as БД

    App->>Cache: put(key, value)
    Cache->>Queue: сохранить изменение (если нужна гарантия доставки)
    Queue-->>App: подтверждение фиксации
    App-->>App: ответ после фиксации очереди
    Worker->>Queue: poll batch
    Worker->>DB: batch INSERT/UPDATE
```

В этом сценарии ответ подтверждает приём изменения в надёжную очередь. Применение к БД произойдёт при обработке записи воркером. Чтение напрямую из БД в момент ответа ещё видит `x = 1`.

**Плюсы:** запись может отвечать быстрее прямого сохранения в БД; батчинг снижает нагрузку на источник.

**Минусы:** главный риск — потеря данных, если кэш упадёт до сброса в БД (изменения ещё нигде не зафиксированы); плюс сложнее держать согласованность.

**Сценарий применения:** агрегируемые счётчики или другая нагрузка, где допустимая потеря и восстановление явно определены. Для платежей нужна надёжная фиксация в системе-источнике; название кэш-стратегии не заменяет транзакционный контракт. На практике требует надёжной очереди (подробнее в [вопросах по Kafka](../messaging/kafka-interview.md)) и идемпотентной записи в БД, чтобы повторная доставка батча не задвоила данные.

## Q14. Что такое Read-Through Cache?

**Read-Through** — кэш сам загружает данные из источника при промахе, прозрачно для приложения. Приложение всегда вызывает только `cache.get(key)` и не знает, откуда пришли данные: при попадании — из памяти, при промахе кэш сам дёрнет `CacheLoader`, сходит в БД, запишет результат и вернёт его. Логика «что делать при промахе» вынесена внутрь кэша, а не размазана по коду.

```java
// Кэш пуст, User(42) существует. Между вызовами TTL не истекает.
LoadingCache<Long, User> cache = Caffeine.newBuilder()
    .maximumSize(1000)
    .expireAfterWrite(Duration.ofMinutes(10))
    .build(id -> userRepository.findById(id).orElse(null));

User first = cache.get(42L);
User second = cache.get(42L);
```

Первый `get(42L)` вызывает загрузчик и сохраняет найденного пользователя в кэше. Второй получает ту же запись без загрузки.

**Отличие от `Cache-Aside`:** в `Cache-Aside` приложение управляет логикой загрузки; в `Read-Through` логика инкапсулирована в кэше. В `Spring @Cacheable` — это **cache-aside**, а не read-through; для настоящего read-through нужен `CacheLoader` (`Caffeine`) или `MapLoader` (`Hazelcast`).

## Q15. Что такое Write-Around и когда его использовать?

**Write-Around** — при записи данные идут в систему-источник, не прогревая кэш новым значением. Если там уже лежит старый ответ, его инвалидируют либо сознательно допускают устаревание до TTL. Кэш наполняется лениво — лишь когда данные кто-то прочитает: первое чтение нового или инвалидированного ключа уйдёт в БД и заодно положит свежее значение в кэш. Смысл — не засорять кэш данными, которые, скорее всего, никто не перечитает.

**Плюсы:** запись не нагружает кэш и не вытесняет из него полезные горячие записи.

**Минусы:** после новой записи первый запрос может промахнуться. Для обновления существующей записи без инвалидации возможен stale hit; короткий TTL лишь ограничивает окно устаревания.

**Сценарий применения:** запись частая, а повторные чтения тех же данных редки (логи, аудит), либо допустима задержка согласованности до истечения `TTL`.

## Q16. (!) Когда использовать TTL, а когда инвалидацию по событию?

```text
Один кэш хранит копию профиля v1, заполненную в 12:00:00.
БД фиксирует v2 в 12:00:10. При штатной доставке чтения после 12:00:12
должны видеть v2. Если уведомление задержится или потеряется, заполненная
в 12:00:00 копия должна перестать выдаваться к 12:01:00.
В этом сценарии начатых ранее загрузок нет, а каждая новая загрузка
после коммита читает v2 из БД. Как совместить оба срока?
```

Короткий ответ: **TTL** ограничивает срок жизни отдельной записи; событие может досрочно инвалидировать копию после изменения, если оно доставлено и обработано. TTL прост, но до истечения запись может оставаться старой. Инвалидация по событию требует публикации, доставки и обработки сообщения.

| Критерий | TTL | Инвалидация по событию |
|----------|-----|----------------------|
| Частота изменений | Редко | Часто |
| Требования к актуальности | Допустима задержка до TTL | Нужно сократить окно после изменения |
| Сложность реализации | Простая | Сложнее (события, подписчики) |
| Пример данных | Справочник с допустимой задержкой | Профиль, каталог после изменения |

**Комбинированный подход (рекомендуется):** `TTL` как страховка + инвалидация при обновлении:

```java
// TTL задан отдельно в конфигурации кэша.
// Событие публикуется внутри транзакции. Фаза AFTER_COMMIT задана у слушателя. Здесь кэш удаляет запись сразу при evict().
@Transactional
public User update(User user) {
    User saved = userRepository.save(user);
    applicationEventPublisher.publishEvent(new UserChanged(saved.getId()));
    return saved;
}

@TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
public void evict(UserChanged event) {
    cacheManager.getCache("users").evict(event.id());
}
```

TTL в 60 секунд отсчитывается от заполнения. Чтения его не продлевают. При штатной доставке две секунды от коммита включают публикацию, доставку и применение инвалидации. Например, удаление в 12:00:11 означает, что чтение после 12:00:12 загрузит v2 или найдёт её в кэше. При потере уведомления запись v1, созданная в 12:00:00, истекает в 12:01:00. Этот срок ограничивает жизнь именно этой записи. Если параллельный читатель успел получить v1 до коммита, простой eviction не запретит ему записать v1 с новым TTL после удаления (см. Q19). Для запрета любой выдачи v1 нужна отдельная гарантия на загрузку и выдачу. Например, при обработке события можно установить минимально допустимую версию и проверять её при чтении и при записи результата загрузки. Проверка версии и публикация записи должны быть согласованы, иначе между ними остаётся гонка. В нескольких слоях сначала применяют изменение в общем L2, затем инвалидируют L1 с учётом начатых заполнений (см. Q25).

Для справочников с допустимой задержкой подходит `TTL` с jitter. Для персональных данных окно устаревания согласуют с владельцем и при необходимости добавляют событие; если слушатель в другом процессе, потребуется надёжная доставка. Подробнее о событийной архитектуре в [вопросах по Event-Driven](event-driven-patterns-interview.md).

## Q17. (!) Что такое cache stampede (thundering herd) и как его избежать?

**Cache stampede** — залп одинаковых загрузок после промаха по горячему ключу. Истечение TTL — частый, но не единственный триггер: такой же эффект бывает после purge или холодного старта.

В одном процессе `LoadingCache` Caffeine или `@Cacheable(sync = true)` при поддержке провайдера объединяет вычисление одного ключа. `sync = true` не координирует разные инстансы приложения. Между инстансами применяют координацию через распределённую блокировку либо допускают ограниченное число вычислений; альтернативы — фоновый refresh, разрешённый stale и прогрев. Jitter разносит истечение **разных** ключей, но не предотвращает одновременный промах одного горячего ключа.

Если используется lock, после захвата повторно проверяют кэш, задают срок действия и освобождают блокировку только при совпадении токена владельца. При превышении срока блокировки возможно повторное вычисление, поэтому обещать ровно один запрос к БД нельзя. Подробности — в Q39. [Spring `sync`](https://docs.spring.io/spring-framework/reference/integration/cache/annotations.html), [Redis distributed lock](https://redis.io/docs/latest/develop/use/patterns/distributed-locks/).

## Q18. Что такое cache penetration и cache avalanche?

```text
За минуту наблюдаются два независимых всплеска обращений к БД.
A. Одни и те же 20 ID запрашивают многократно. Таких записей в БД нет.
B. 50 000 существующих ключей загрузили в одну минуту с одинаковым TTL.
К концу этого TTL запросы к ним снова начинают читать БД.
Как различаются причины всплесков и что поможет в каждом случае?
```

Это две разные патологии нагрузки на БД через кэш. **Penetration** — кэш бесполезен, потому что данных нет в принципе (запросы по несуществующим ключам). **Avalanche** — кэш разом «опустел», потому что множество ключей протухло одновременно. Обе кончаются всплеском запросов в БД, но лечатся по-разному.

**Cache penetration** — запросы по несуществующим ключам проходят сквозь кэш в БД каждый раз: данных нет и без отрицательного кэша каждый такой запрос становится промахом и походом в БД (частый вектор атаки — перебор несуществующих id). Решения:
- Кэшировать отрицательный результат с коротким `TTL`, если провайдер это поддерживает
- Bloom-фильтр для отсечения заведомо несуществующих ключей, учитывая его обновление и ложноположительные ответы
- Лимит запросов по одному ключу

**Cache avalanche** — массовое истечение `TTL` многих ключей одновременно; всплеск запросов к БД. Решения:
- Разброс `TTL` (базовый + случайное отклонение — jitter)
- Высокая доступность кэша (`Redis Cluster`, `Sentinel`)
- Постепенная загрузка при холодном старте (cache warming по приоритету)

```java
// Jitter для TTL — предотвращение avalanche
private Duration ttlWithJitter(Duration base) {
    long seconds = Math.max(1, base.toSeconds() / 10);
    long jitter = ThreadLocalRandom.current().nextLong(seconds + 1);
    return base.plusSeconds(jitter); // только положительное отклонение
}
```

## Q19. (!) Как обеспечить консистентность кэша и БД?

```mermaid
sequenceDiagram
    participant W as Писатель
    participant C as Кэш
    participant R as Читатель
    participant D as БД
    Note over C,D: Изначально x = 1 в обоих хранилищах
    W->>C: DELETE x
    R->>C: GET x
    R->>D: SELECT x
    R->>C: SET x значением из SELECT
    W->>D: UPDATE x = 2
    W->>D: COMMIT
    Note over C,D: Других операций и истечения TTL нет.<br/>Какое значение в каждом хранилище после COMMIT?
```

Для `Cache-Aside` обычно сначала фиксируют изменение в БД, затем удаляют ключ из кэша. При Spring-транзакции удаление привязывают к успешному коммиту. Этот порядок уменьшает риск, но не устраняет гонку между параллельным чтением и записью.

Почему не наоборот: если сначала удалить ключ, а потом писать в БД, между этими шагами другой поток может прочитать ключ, промахнуться, загрузить из БД **старое** значение (новое ещё не записано) и положить его обратно в кэш. Кэш «залипнет» на устаревших данных до следующей инвалидации.

```mermaid
flowchart TD
    Write[Запись данных] --> UpdateDB[1. UPDATE в БД]
    UpdateDB --> EvictCache[2. DELETE из кэша]
    EvictCache --> Done[Готово]

    style UpdateDB fill:#4CAF50,color:white
    style EvictCache fill:#FF9800,color:white

    BadOrder[Антипаттерн] --> EvictFirst[1. DELETE из кэша]
    EvictFirst --> Race[Другой поток читает — miss — загружает старые данные из БД]
    Race --> UpdateLate[2. UPDATE в БД]
    UpdateLate --> StaleData[Кэш содержит устаревшие данные!]

    style BadOrder fill:#f44336,color:white
    style StaleData fill:#f44336,color:white
```

**Подходы:**
- `Cache-Aside` с инвалидацией — при записи в БД удалять ключ в кэше
- `Write-Through` — запись в кэш и БД синхронно
- Короткий `TTL` — приемлемая задержка консистентности
- События — при изменении данных публиковать событие; потребители инвалидируют кэш

При распределённом кэше и нескольких писателях нужна единая стратегия, иначе один сервис может инвалидировать ключ, а другой — перезаписать устаревшим значением. Подробнее в [паттернах согласованности](consistency-patterns-interview.md).

## Q20. Что такое stale-while-revalidate и когда применять?

**Stale-while-revalidate (SWR)** разрешает временно отдать сохранённую устаревшую копию, пока кэш обновляет её. Это компромисс свежести и задержки. Если копии нет после первого запуска, удаления или вытеснения, отвечать stale нечем — запрос должен ждать загрузку либо получить другое явно выбранное поведение.

В HTTP это расширение `Cache-Control: stale-while-revalidate=<seconds>` по RFC 5861; оно **разрешает**, а не гарантирует такую выдачу. Для серверного кэша аналогичную политику реализуют отдельно: сохранённая запись должна оставаться доступной в stale-окне, а обновление по ключу нужно объединять или ограничивать, иначе каждый запрос запустит свой фоновый пересчёт.

SWR подходит публичным каталогам, лентам и другим данным, где краткая несвежесть допустима. Для баланса, цены в момент оплаты и авторизованного ответа нужна своя политика согласованности. [RFC 5861](https://www.rfc-editor.org/rfc/rfc5861.html).

## Q21. Что такое cache key design и какие ошибки избегать?

```text
Четыре запроса к одному поиску каталога
A. tenant=sever, sort=price.asc, format=v1
B. tenant=yug, sort=price.asc, format=v1
C. tenant=sever, sort=price.desc, format=v1
D. tenant=sever, sort=price.asc, format=v2
Арендаторы видят разные товары. Сортировка меняет порядок результата,
v1 и v2 имеют несовместимое представление. Список хранится в общем кэше.
Какие параметры должны различать записи?
```

Дизайн ключа — это то, как вы формируете строку-идентификатор записи в кэше. От него напрямую зависят hit ratio и сопровождаемость: плохой ключ либо размывает попадания (слишком много уникальных ключей), либо ломает данные при изменении формата. Цель — ключи **стабильные, осмысленные и с ограниченной кардинальностью**.

**Рекомендации:**
- Осмысленный префикс: `product:v2:42`, `user:profile:123`
- Версия в ключе при смене формата сериализации
- Оценка кардинальности: ключи по id полезны для горячих сущностей, но редкие ключи не должны вытеснять рабочий набор
- Короткие стабильные ключи: длинные ключи тратят память и усложняют диагностику

В примере ключ должен учитывать арендатора, порядок сортировки и версию формата. Если комбинации параметров слишком многочисленны, ограничьте набор кэшируемых запросов, сохранив все параметры, влияющие на ответ, в ключах тех запросов, которые кэшируются.

**Ошибки:**
- Высокая кардинальность без контроля — миллионы ключей, низкий hit ratio
- Отсутствие версии — при переименовании полей старые записи ломают десериализацию
- Неоднозначные ключи — разные данные под одним ключом

```java
// Хорошо — осмысленный, версионированный ключ
@Cacheable(value = "products",
           key = "'v2:' + #id")
public Product findById(Long id) { ... }

// Плохо — все аргументы в ключе без контроля
@Cacheable("search")
public List<Product> search(String q, String cat,
    String sort, int page, int size) { ... }
// Огромная кардинальность → низкий hit ratio
```

## Q22. Как кэшировать списки и пагинированные результаты?

```text
В кэше есть карточка товара entity:42 и первые страницы двух запросов каталога.
У обоих размер страницы 2, сортировка по цене, при равенстве по ID.
Запрос A отбирает категорию books. Страница содержит [7, 42].
Запрос B отбирает товары в наличии. Страница содержит [42, 99].
Товар 42 входит в оба набора. После изменения цены его позиция
может измениться в обоих наборах. Какие записи нужно инвалидировать,
чтобы не отдавать старые данные, если страницы заранее не пересчитываются?
```

Каждая комбинация фильтров, сортировки и номера страницы создаёт отдельный ключ. Чем больше таких комбинаций, тем ниже может быть hit ratio. Изменение поля, от которого зависят состав, порядок или сохранённые данные страницы, может сделать её устаревшей.

В этом примере инвалидируют `entity:42` и обе страницы, поскольку без пересчёта нельзя исключить изменение их состава или порядка. При кэшировании состава страницы как списка ID смена цены всё равно может сделать старый порядок или содержимое страницы неверными.

**Подходы:**

1. **Кэшировать сущности по id** и собирать список из кэша
2. **Кэшировать только популярные комбинации** (первая страница, топ-фильтры)
3. **Короткий TTL** для списков
4. **Инвалидация по тегу** при изменении сущности

```java
// Кэш по id — entity:42, entity:99
@Cacheable(value = "products", key = "#id")
public Product findById(Long id) { ... }

// Пример для одного фиксированного фильтра, порядка и размера страницы.
// Короткий TTL для productIds задан в CacheManager.
@Cacheable(value = "productIds",
           key = "'page:' + #page")
public List<Long> getProductIds(int page) { ... }

// При обновлении — инвалидация конкретной сущности
// и всего списка id
@Caching(evict = {
    @CacheEvict(value = "products", key = "#product.id"),
    @CacheEvict(value = "productIds", allEntries = true)
})
public Product update(Product product) { ... }
```

## Q23. (!) Что такое cache serialization и какие форматы предпочтительны?

```text
Java DTO: record UserProfile(long id, String displayName) {}
В Redis под ключом profile:v1:42 сохранены байты UTF-8:
{"id":42,"displayName":"Анна"}
Кэш profiles хранит только UserProfile. Как восстановить DTO
при чтении и учесть несовместимое изменение формата?
```

Сериализация — превращение объекта в байты для хранения в распределённом кэше (`Redis`, `Memcached`) и обратная сборка при чтении. Локальному кэшу (`Caffeine`) она не нужна — объекты лежат в куче как есть; а вот всё, что уходит по сети, сериализовать обязательно. Выбор формата — это компромисс между читаемостью, размером, скоростью и совместимостью версий. JSON удобен для чтения и межъязыкового обмена, бинарный формат может быть компактнее; устойчивость к эволюции зависит от схемы и настроек сериализатора.

| Формат | Плюсы | Минусы |
|--------|-------|--------|
| **JSON** (Jackson) | Читаемость, межъязыковость | Больше места, медленнее |
| **MessagePack/Protobuf** | Компактность, скорость | Нечитаемый, схема |
| **Java Serialization** | Встроен в JDK | Медленно, небезопасно, не рекомендуется |
| **Kryo/FST** | Очень быстро, компактно | Только JVM, версионирование |

**Конфигурация JSON-сериализации для одного типа в Spring Data Redis 4.0.0**

```java
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext.SerializationPair;

@Configuration
public class ProfileCacheConfig {
    public record UserProfile(long id, String displayName) {}

    @Bean
    public RedisCacheConfiguration profileCacheConfiguration() {
        var serializer = new JacksonJsonRedisSerializer<>(UserProfile.class);
        return RedisCacheConfiguration.defaultCacheConfig()
            .disableCachingNullValues()
            .serializeValuesWith(SerializationPair.fromSerializer(serializer));
    }
}
```

Эту конфигурацию значений назначают кэшу `profiles` при настройке `RedisCacheManager`. `JacksonJsonRedisSerializer<UserProfile>` читает JSON в заранее известный тип через Jackson 3. При выборе нового формата `profile:v1:42` иллюстрирует версию в пространстве ключей. Фактический ключ Spring Cache также зависит от настроенного префикса и преобразования ключа.

В Spring Data Redis 4.x `GenericJackson2JsonRedisSerializer` устарел и помечен к удалению. Если один кэш должен хранить несколько типов, задайте закрытый перечень допустимых подтипов, например через явное сопоставление логических имён классам. Здесь достаточно одного фиксированного DTO. [JacksonJsonRedisSerializer 4.0.0](https://docs.spring.io/spring-data/redis/docs/4.0.0/api/org/springframework/data/redis/serializer/JacksonJsonRedisSerializer.html) · [GenericJackson2JsonRedisSerializer](https://docs.spring.io/spring-data/redis/docs/current/api/org/springframework/data/redis/serializer/GenericJackson2JsonRedisSerializer.html)

**Важно:** при смене схемы старые записи могут не десериализоваться; используйте версию ключа или управляемую миграцию. Не включайте полиморфную десериализацию недоверенных типов без строгого ограничения допустимых классов. Подробнее о сериализации в [вопросах по Java Serialization](../programming-languages/java/java-serialization-interview.md).

## Q24. Что такое cache invalidation по тегу?

Инвалидация по тегу связывает несколько кэш-записей с одним доменным объектом: например, `product:42` может быть связан с карточкой и несколькими списками. При изменении товара находят связанные ключи и удаляют их. Это полезно, когда заранее неизвестен полный набор выборок, в которые попала сущность.

В Redis связь «тег → ключи» можно хранить в Set, но простой порядок `SET` → `SADD` не атомарен. Если процесс упадёт между операциями, запись останется без тега. Если ключ протух, Set сохранит устаревшую ссылку. При инвалидации одновременно с новой записью возможна гонка. Для production нужно согласовать запись значения и индекса, TTL/очистку индекса и порядок удаления; альтернативой бывает версия в ключе или короткий TTL. Если CDN или кэш предоставляет готовую tag invalidation, сначала проверяют её семантику и ограничения.

Тег не заменяет правило свежести для персональных данных: неполный индекс приводит к сохранению старых ответов.

## Q25. Как кэшировать в микросервисной архитектуре?

```mermaid
flowchart LR
    B["Каталог владеет ценой<br/>price(42): 100 → 120"] --- A["Витрина читает цену"]
    A --- C["Копия в Caffeine каждого процесса"]
    A --- R[("Общая копия в Redis витрины")]
    A --- F["Обе копии могут жить 30 с<br/>без обращения в каталог на каждое чтение"]
    F --- T["С момента коммита до новой цены<br/>во всех процессах не более 2 с при штатной работе"]
    B --- V["Чтение каталога после коммита даёт 120.<br/>Загрузка, начатая до коммита, может завершиться позже.<br/>После дедлайна выдавать 100 нельзя, в том числе из новой записи."]
```

У каждого сервиса свой кэш, а данные принадлежат соседям. Кэш-ключ в сервисе A может истечь по TTL независимо от сервиса B, но досрочно узнать об изменении данных можно только через согласованный механизм уведомления или проверку источника. Поэтому ключевой принцип: **для чужих данных нужен контракт свежести**. В зависимости от требований он может опираться на уведомления владельца, TTL или проверку источника.

**Принципы:**
- Локальный кэш в каждом сервисе — быстрый, но инвалидация при изменении в другом сервисе сложна.
- Распределённый кэш (`Redis`) — общий для инстансов одного сервиса.
- Для чужих данных определить контракт свежести: событие владельца, ограниченный TTL или проверка источника.

```mermaid
graph TB
    subgraph "Service A"
        A[Сервис A] --> AL1[Caffeine L1]
        A --> AR[Redis L2]
    end
    subgraph "Service B"
        B[Сервис B] --> BL1[Caffeine L1]
        B --> BR[Redis L2]
    end
    A -->|API call| B
    B -->|Событие инвалидации| Kafka[Kafka]
    Kafka -->|1. Применить версию в L2| AR
    Kafka -->|2. После подтверждения L2 обновить порог и удалить старый L1| AL1
```

Две секунды охватывают весь путь от коммита каталога до применения изменения в каждом L1. Один возможный протокол передаёт номер версии в событии. Обработчик сначала атомарно повышает минимально допустимую версию в L2 и удаляет старое значение или заменяет его новым. После подтверждения L2 уведомление о применённой версии должно дойти до каждого обслуживающего процесса. Каждый процесс повышает свой порог и удаляет старый L1. Если очистить L1 до применения изменения в L2, новый промах может скопировать старое значение из L2.

Один порядок инвалидации не блокирует загрузчик, уже получивший старую версию. В каждом слое проверка порога и запись должны выполняться атомарно относительно его инвалидации. Перед выдачей результата загрузки также проверяют, что он пригоден по версии. Храните порог отдельно от значения, в том числе после удаления записи. Повторное или более старое событие не должно его понижать. Например, загрузчик прочитал цену 100 с версией v1 до коммита. После применения события v2 в L2 и L1 его поздняя попытка сохранить v1 будет отклонена обоими слоями. Если загрузчик получил отказ, он перечитывает цену из доверенного источника либо возвращает временную ошибку. Штатный бюджет предполагает доставку и применение события на всех обслуживающих инстансах в срок. Для отставшего инстанса, который не может подтвердить свежесть, нужен обход копий с чтением источника или временный отказ. Подробнее в [вопросах по микросервисам](microservices-interview.md).

## Q26. Что такое Near Cache и когда его использовать?

**Near Cache** — это маленький локальный кэш «перед» распределённым: клиент держит горячие ключи в своей памяти и обращается к удалённому `Redis`/`Hazelcast` только при промахе. По сути это частный случай L1/L2: востребованные значения отдаются без сетевого обращения из локальной памяти, а сеть не нагружается на каждый повторный запрос. Реализуется через `Hazelcast Near Cache` или `Caffeine` поверх клиента `Redis`.

**Подходит:** read-heavy с повторяющимся набором ключей (топ товаров, конфигурация).

**Не подходит:** высокая кардинальность ключей; частые обновления; данные, требующие строгой консистентности.

В Hazelcast 5.6 для Near Cache задайте `invalidate-on-change: true`, `time-to-live-seconds` и параметры `eviction.size` и `eviction.max-size-policy`, например `ENTRY_COUNT`. [Настройки Near Cache](https://docs.hazelcast.com/hazelcast/5.6/cluster-performance/near-cache). В клиенте `Redis` (`Lettuce`, `Jedis`) можно держать локальный `Caffeine` поверх `Redis` для горячих ключей.

## Q27. Что такое cache warming и когда его применять?

```text
После деплоя кэш одного процесса пуст. На 100 самых популярных товаров
приходится 80% ожидаемых запросов, остальные 20% распределены по 9900 товарам.
До начала прогрева доступен список ID по убыванию популярности.
На товар нужен один запрос к БД. Бюджет прогрева: не более 20 запросов к БД в секунду.
При таком бюджете за каждую секунду успешно завершаются 20 загрузок
с записью в кэш, пока остаётся не меньше 20 выбранных для прогрева товаров.
Кэш вмещает 100 товаров. До открытия трафика записи не истекают и не вытесняются.
Маршрутизатор учитывает readiness. На прогрев перед readiness отведено 10 секунд.
Что и когда загрузить, чтобы покрыть не менее 80% запросов к открытию трафика?
```

**Cache warming** (прогрев) — заполнение кэша заранее, до прихода реальных запросов: при старте приложения или по расписанию популярные ключи загружают в кэш «впрок». Зачем: сразу после деплоя или перезапуска кэш пуст («холодный»), и первая волна запросов целиком уходит в БД — это и всплеск нагрузки, и просадка латентности. Прогрев убирает этот провал, делая кэш «тёплым» к моменту, когда на инстанс пойдёт трафик.

```java
@Component
@RequiredArgsConstructor
@Slf4j
public class CacheWarmer implements ApplicationRunner {

    private final ProductService productService;

    private final RateLimiter warmupLimiter;

    @Override
    public void run(ApplicationArguments args) {
        List<Long> topIds = productService.getTopProductIds(100);
        for (Long id : topIds) {
            if (!warmupLimiter.acquirePermission()) {
                throw new IllegalStateException("Cache warming budget exhausted");
            }
            productService.findById(id);
        }
        log.info("Cache warmed with {} products", topIds.size());
    }
}
```

Загружаем первые 100 ID до открытия трафика. При заданном темпе `100 / 20 = 5` секунд включают чтение из БД и запись в кэш. Все 100 записей остаются в кэше к моменту readiness, поэтому по заданному профилю они покрывают 80% ожидаемых запросов.

В примере `getTopProductIds(100)` берёт ID из уже доступного списка, а `findById` вызывается через Spring-бин и наполняет кэш. Выделенный `RateLimiter` из Resilience4j ограничивает выдачу разрешений. Темп завершения загрузок проверяют отдельно: на него влияют задержка БД, запись в кэш и число одновременно стартующих процессов. [Resilience4j RateLimiter](https://resilience4j.readme.io/docs/ratelimiter)

`ApplicationRunner` выполняется до `ApplicationReadyEvent` и штатного перехода readiness в `ACCEPTING_TRAFFIC`. Контроль readiness позволяет задержать трафик до завершения обязательного прогрева. Большой набор можно догружать в фоне под отдельным бюджетом. [Порядок запуска Spring Boot](https://docs.spring.io/spring-boot/reference/features/spring-application.html)

## Q28. (!) Что такое cache coherence в распределённом кэше?

```text
Redis Cluster. Primary P обслуживает слот ключа profile:42, R является его репликой.
Изначально на обоих узлах profile:42 = v1.
В t=0 клиент получил OK на SET profile:42 v2 от P.
В t=1 мс он отправил GET узлу R по соединению с включённым READONLY.
Репликация асинхронная. Момент применения записи на R неизвестен.
До чтения ключ не удаляется и не истекает. Failover и других записей нет.
Что может вернуть GET? Что изменится, если направить его на P?
```

**Cache coherence** — это согласованность одних и тех же данных между разными узлами кэша: видят ли все читатели одинаковое (актуальное) значение. Проблема возникает из-за асинхронной репликации. В `Redis Cluster` каждый ключ закреплён за одним шардом по хешу слота, а его реплики получают копию асинхронно. Поэтому чтение с реплики сразу после записи в primary может вернуть старое значение; длительность отставания зависит от нагрузки и сети.

**Стратегии:**
- Инвалидация по событию (`Redis Pub/Sub`, `Kafka`)
- Короткий `TTL`
- Для чтения после своей записи направляйте GET на текущий primary того же слота. В показанном сценарии он вернёт v2. Более общий вывод требует, чтобы подтверждённая запись сохранилась при failover и значение между операциями не изменилось. Redis Cluster с асинхронной репликацией допускает потерю подтверждённых записей. [READONLY](https://redis.io/docs/latest/commands/readonly/) · [Гарантии Redis Cluster](https://redis.io/docs/latest/management/scaling/#redis-cluster-consistency-guarantees).
- `Near Cache` усложняет coherence — при обновлении нужно инвалидировать все клиенты

Отдельный пример для прикладного L1. Обработчик Redis Pub/Sub инвалидирует локальную запись при получении сообщения. Он не управляет репликацией Redis, а отключённый подписчик может пропустить уведомление.

```java
@Component
public class CacheInvalidationListener {

    @Autowired
    private Cache<String, Object> localCache;

    @Bean
    public RedisMessageListenerContainer container(
            RedisConnectionFactory factory) {
        var container = new RedisMessageListenerContainer();
        container.setConnectionFactory(factory);
        container.addMessageListener(
            (message, pattern) -> {
                String key = new String(message.getBody());
                localCache.invalidate(key);
                log.info("Invalidated local cache: {}", key);
            },
            new ChannelTopic("cache:invalidate"));
        return container;
    }
}
```

Подробнее о согласованности в [паттернах согласованности](consistency-patterns-interview.md).

## Q29. Как выбрать TTL для кэша?

```text
Большая группа ключей записывается одновременно.
Для любой записи срок жизни после заполнения не должен превышать 60 секунд.
По нагрузке допустимо, чтобы часть записей истекала уже после 50 секунд.
Как развести моменты истечения, соблюдая жёсткий максимум?
```

`TTL` — это компромисс между свежестью и нагрузкой: чем он короче, тем актуальнее данные, но тем чаще промахи и обращения к БД; чем длиннее — тем выше hit ratio, но дольше живут устаревшие значения. Поэтому отталкиваются от того, как часто меняются данные и насколько критична их актуальность.

Ориентиры по типам данных:

| Тип данных | TTL | Подход |
|------------|-----|--------|
| Конфигурация | По требованиям свежести | TTL и инвалидация по необходимости |
| Справочники | По частоте изменений | TTL с jitter при массовом истечении |
| Пользовательские данные | По допустимому окну устаревания | Инвалидация и TTL как страховка |
| Сессии | Не дольше срока сессии | Учитывать обновление/продление |
| Часто обновляемые | Секунды | Инвалидация по событию |

Разброс TTL (jitter) снижает риск одновременных промахов. Здесь TTL выбирается в диапазоне 50–60 секунд включительно. Верхняя граница относится к одному заполнению и сама по себе не ограничивает повторное заполнение старым значением.

```java
// Caffeine с фиксированным TTL
Caffeine.newBuilder()
    .expireAfterWrite(Duration.ofMinutes(10))
    .build();

// Срок жизни Redis-записи ограничен 60 секундами.
public void cacheWithJitter(String key, Object value) {
    long ttlSeconds = ThreadLocalRandom.current().nextLong(50, 61);
    redis.opsForValue().set(key, value, Duration.ofSeconds(ttlSeconds));
}
```

## Q30. (!) Как выбирать между Caffeine, Redis и Hazelcast?

`Caffeine`, `Redis` и `Hazelcast` выбирают по нескольким требованиям: нужен ли общий кэш между инстансами, сколько стоит сетевой доступ, как устроены инвалидация и отказ, какие нужны структуры данных и сколько команда готова эксплуатировать.

| Средство | Размещение | Особенность |
|---|---|---|
| `Caffeine` | память одного процесса | быстрый локальный доступ, но копии у инстансов расходятся |
| `Redis` | отдельный сервис/кластер | общий удалённый кэш с сетевой задержкой и собственной эксплуатацией |
| `Hazelcast` | распределённый кластер | карты и Near Cache, требуется согласовать топологию и поведение при сбоях |

Для горячего повторяющегося чтения возможен L1 на Caffeine перед Redis/Hazelcast, если продуманы TTL и инвалидация L1. Строгую свежесть такой гибрид сам по себе не обеспечивает. Сравнивайте измеренную задержку и режимы отказа на своей нагрузке; универсальных чисел и одного лучшего продукта нет.

## Q31. Как мониторить кэш в production?

Мониторинг кэша показывает его пользу и цену. Смотрят hit/miss по именам кэшей, задержку чтения и записи, ошибки, размер/eviction, запросы к БД и пользовательскую задержку. Одно низкое hit ratio сразу после релиза может быть нормальным прогревом; стабильное падение при росте обращений к БД требует разбора ключей, TTL и вытеснения.

Для Caffeine включают `recordStats()`. Spring Boot Actuator автоматически привязывает поддерживаемые кэши, существующие при запуске приложения; кэши, созданные позже, регистрируют через `CacheMetricsRegistrar`. Для экспорта в Prometheus нужны Actuator, реестр Prometheus и открытый endpoint по правилам приложения. В Redis дополнительно смотрят `INFO stats` и серверные показатели; агрегированные `keyspace_hits` не заменяют метрики отдельного прикладного кэша.

Пороги алертов устанавливают по нормальному профилю нагрузки и влиянию на БД, а не по универсальному проценту. [Spring Boot Cache Metrics](https://docs.spring.io/spring-boot/reference/actuator/metrics.html#actuator.metrics.supported.cache).

## Q32. (!) Как обрабатывать сбои кэша (Redis unavailable)?

```text
Сервис принимает 1000 запросов на чтение в секунду. В штатном режиме
из 1000 запросов за секунду 950 получают значение из Redis.
Сейчас восемь из десяти обращений к Redis истекают по таймауту.
Для всех инстансов вместе БД допускает не больше 200 новых чтений
в любом скользящем интервале в 1 секунду, включая время восстановления.
У части ключей есть копия в L1. Её можно вернуть, пока с момента
последней записи в L1 прошло меньше 60 секунд.
После восстановления Redis часть ключей отсутствует, и L2 нужно снова наполнить.
Как ограничить задержку и нагрузку на БД при сбое и восстановлении?
```

```mermaid
flowchart LR
    S["Сервис<br/>1000 чтений/с"] --- R[("Redis<br/>8 таймаутов на 10 обращений")]
    S --- L["Локальные копии части ключей<br/>допустимый возраст до 60 с"]
    S --- D[("БД, общий бюджет всех инстансов<br/>200 новых чтений за любую секунду")]
    R --- E["После восстановления<br/>часть ключей L2 отсутствует"]
```

Главное правило: недоступность кэша не должна ронять приложение — кэш это оптимизация, а не источник правды. При падении `Redis` запросы должны деградировать к БД, но **контролируемо**, иначе вся нагрузка, которую держал кэш, разом обрушится на БД и положит уже её.

**Антипаттерн:** при падении `Redis` без ограничений лить весь трафик в БД и параллельно засыпать упавший `Redis` агрессивными retry. Итог — каскадный сбой: перегруженная БД тянет за собой остальное. Поэтому ставят `Circuit Breaker` (быстро отсекать недоступный `Redis`) и локальный fallback-кэш с коротким `TTL` (снять часть нагрузки с БД, пока `Redis` восстанавливается).

**Стратегии:**

```mermaid
flowchart TD
    Request["Запрос"] --> CB{"Breaker пропускает вызов?"}
    CB -->|Да| Redis["Читать из Redis с таймаутом"]
    CB -->|Нет| Local["Проверить допустимую локальную копию"]
    Redis -->|Ошибка| Local
    Redis -->|Попадание| Response["Ответ"]
    Redis -->|Промах| Budget{"Бюджет БД есть?"}
    Local -->|Копия пригодна| Response
    Local -->|Копии нет| Budget
    Budget -->|Да| DB[("БД")]
    Budget -->|Нет| Reject["Временный отказ"]
    DB --> Miss{"Redis ответил промахом?"}
    Miss -->|Да| Fill["Попытаться заполнить L2"]
    Miss -->|Нет| Response
    Fill --> Response
```

```java
@Service
@RequiredArgsConstructor
public class ProductReader {
    private final RedisProductReader redisReader;
    private final Cache<String, Product> local;
    private final ProductRepository repository;
    private final DatabaseReadBudget databaseBudget;

    public Product get(String key) {
        Product value;
        boolean redisMiss = false;
        try {
            value = redisReader.get(key);
            redisMiss = value == null;
        } catch (RedisConnectionFailureException | QueryTimeoutException
                 | CallNotPermittedException ex) {
            Product cached = local.getIfPresent(key);
            if (cached != null) {
                return cached;
            }
            value = null;
        }

        if (value == null) {
            if (!databaseBudget.tryAcquire()) {
                throw new ServiceTemporarilyUnavailableException();
            }
            value = repository.findByKey(key).orElseThrow();
            if (redisMiss) {
                redisReader.tryFill(key, value);
            }
        }
        local.put(key, value);
        return value;
    }
}

@Service
@RequiredArgsConstructor
@Slf4j
class RedisProductReader {
    private final RedisTemplate<String, Product> redis;

    @CircuitBreaker(name = "redis")
    public Product get(String key) {
        return redis.opsForValue().get(key);
    }

    public void tryFill(String key, Product value) {
        try {
            redis.opsForValue().setIfAbsent(key, value, Duration.ofMinutes(5));
        } catch (RedisConnectionFailureException | QueryTimeoutException ex) {
            log.debug("Could not fill product cache for key {}", key, ex);
        }
    }
}

interface DatabaseReadBudget {
    boolean tryAcquire();
}
```

В примере отдельный бин позволяет применить AOP-перехват к вызову Redis. В Spring Data Redis 4.0.0 адаптер Lettuce преобразует ошибки соединения в `RedisConnectionFailureException`, а таймаут команды в `QueryTimeoutException`. Настройки breaker должны учитывать эти исключения. В примере `DatabaseReadBudget.tryAcquire()` обращается к общему для всех инстансов ограничителю. Его контракт требует атомарно проверить и учесть допуск непосредственно перед стартом чтения, без ожидания свободной квоты. При недоступности бюджета чтение в БД не допускается. При отказе контроллер может вернуть `503`. [LettuceExceptionConverter 4.0.0](https://raw.githubusercontent.com/spring-projects/spring-data-redis/4.0.0/src/main/java/org/springframework/data/redis/connection/lettuce/LettuceExceptionConverter.java) Для local в примере используется Caffeine с ограничением размера и `expireAfterWrite(Duration.ofSeconds(60))`. Чтение локальной копии при отказе Redis не продлевает срок её пригодности. Время с записи в L1 измеряет возраст локальной копии. Если есть отдельный предел от чтения источника или коммита, его проверяют по исходной метке времени или версии и сохраняют при переносе из L2 в L1.

Resilience4j открывает breaker по результатам окна после `minimumNumberOfCalls`, когда доля ошибок или медленных вызовов достигает настроенного порога. Частота таймаутов во вводных сама по себе не определяет состояние breaker. Бюджет БД проверяют отдельно для каждого чтения из неё, включая штатный промах Redis. Лимит из условия можно реализовать общим скользящим окном: при каждом допуске убрать отметки за пределами предыдущей секунды и атомарно записать новую, если осталось меньше 200. Resilience4j `RateLimiter` с `limitForPeriod = 200` и `limitRefreshPeriod = 1s` даёт квоту на фиксированный период. У его границы можно выдать остаток одной квоты и следующую квоту почти подряд. Такой вариант годится, когда БД допускает этот всплеск и суммарная квота всех процессов укладывается в её бюджет. [Resilience4j CircuitBreaker](https://resilience4j.readme.io/docs/circuitbreaker) · [Resilience4j RateLimiter](https://resilience4j.readme.io/docs/ratelimiter).

Когда breaker снова пропускает чтения, успешный GET с промахом приводит к загрузке одного ключа из БД под общей квотой. Затем приложение пытается записать значение в L2 с TTL, если ключ всё ещё отсутствует. Ошибка этой записи не отменяет уже полученный результат. При таймауте GET или открытом breaker запись в L2 пропускается. Короткий таймаут Redis применяется и к попытке заполнения. Например, первый GET после восстановления получает промах по ключу. Приложение берёт один допуск БД, загружает значение и заполняет L2. Если запись удалась и ключ не истёк, повторный GET получает попадание без чтения БД. При недоступной квоте и отсутствии пригодной копии возвращается временный отказ. Массовый прогрев после восстановления в этом сценарии не требуется. `setIfAbsent` защищает от перезаписи существующего значения. Для конкурентного изменения товара и запоздалого заполнения после инвалидации нужна отдельная защита версий (см. Q25).

## Q33. Как обеспечить безопасность кэша (Redis)?

Безопасность Redis строят из изоляции сети, аутентификации, прав команд и ключей, TLS и контроля чувствительных данных. Redis с конфигурацией по умолчанию использует защищённый режим для удалённых подключений без пароля; это не замена сетевой изоляции и управления доступом. `requirepass` — старый общий пароль, а ACL позволяет выдать отдельным клиентам только нужные команды и ключи.

Для приложения задают отдельного пользователя ACL, разрешают требуемые команды и пространство ключей, ограничивают доступ к административным операциям и защищают канал TLS, если он проходит недоверенную сеть. Не передают Redis напрямую из браузера. Для PII оценивают необходимость хранения, срок жизни, шифрование и контроль дампов/бэкапов. Секреты берут из штатного хранилища, не помещают в конфигурационный пример.

[Redis security](https://redis.io/docs/latest/manual/security/), [Redis ACL](https://redis.io/docs/latest/operate/oss_and_stack/management/security/acl/).

## Q34. Как тестировать кэширование (unit, integration)?

```text
Spring Boot 4.0, кэширование включено в режиме PROXY.
В тест внедрён Spring-бин ProductService. Репозиторий заменён моком.
findById(1L) помечен @Cacheable и при выполнении тела один раз вызывает
productRepository.findById(1L). Мок возвращает существующий товар.
update(product1) помечен @CacheEvict с beforeInvocation=false для того же
кэша и ключа 1L. Его тело успешно вызывает только productRepository.save(product1).
Кэш локальный, операции с ним выполняются без отложенных изменений.
Каждый сценарий начинается с пустого кэша и без предыдущих вызовов мока.
Вызовы последовательны, записи не истекают и не вытесняются по ёмкости.
A. findById(1L) → findById(1L)
B. findById(1L) → update(product1) → findById(1L)
Сколько раз в каждом сценарии вызван productRepository.findById(1L)?
```

В таком тесте проверяют поведение аннотаций. При попадании в кэш тело метода пропускается. `@CacheEvict` удаляет запись, а `@CachePut` обновляет её. Базовый приём состоит в том, чтобы замокать репозиторий и убедиться через `verify(..., times(N))`, что в источник данных сходили ровно столько раз, сколько ожидается. Это разделяет два уровня:
- **Тесты Spring-контекста** с моком репозитория проверяют прокси на лёгком `CacheManager` (например, `Caffeine`/`SimpleCacheManager`): попадание, инвалидация, обновление.
- **Integration-тесты** — реальный `Redis` через `Testcontainers`: сериализация, `TTL`, поведение по сети.

**Тест Spring-контекста в Spring Boot 4.0**

Тестовое приложение включает `@EnableCaching` и использует локальный кэш без отложенных операций. В сценарии A репозиторий получает один `findById(1L)`. В сценарии B первый поиск заполняет кэш, успешный `update(product1)` вызывает только `save(product1)` и затем аннотация инвалидирует ключ. Поиск после обновления снова обращается к репозиторию. Итого два вызова `findById(1L)`. Обычный unit-тест экземпляра, созданного через `new`, проверяет бизнес-логику без перехвата аннотаций.

```java
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class ProductServiceCacheTest {

    @Autowired
    private ProductService productService;

    @MockitoBean
    private ProductRepository productRepository;

    @Autowired
    private CacheManager cacheManager;

    @Test
    void shouldReturnCachedValue() {
        when(productRepository.findById(1L))
            .thenReturn(Optional.of(new Product(1L, "Test")));

        // Первый вызов — идёт в repository
        productService.findById(1L);
        // Второй вызов — из кэша
        productService.findById(1L);

        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    void shouldEvictOnUpdate() {
        Product original = new Product(1L, "Test");
        Product product1 = new Product(1L, "Updated");
        when(productRepository.findById(1L))
            .thenReturn(Optional.of(original), Optional.of(product1));
        when(productRepository.save(product1)).thenReturn(product1);

        productService.findById(1L);
        productService.update(product1);
        productService.findById(1L);

        verify(productRepository, times(2)).findById(1L);
        verify(productRepository).save(product1);
    }

    @BeforeEach
    void clearCache() {
        cacheManager.getCacheNames()
            .forEach(name -> cacheManager.getCache(name).clear());
    }
}
```

`@MockBean` устарел с Boot 3.4. В примере Boot 4.0 используется `@MockitoBean` из Spring Framework. [MockBean в Boot 3.4](https://docs.spring.io/spring-boot/3.4/api/java/org/springframework/boot/test/mock/mockito/MockBean.html) · [MockitoBean](https://docs.spring.io/spring-framework/reference/7.0/testing/annotations/integration-spring/annotation-mockitobean.html)

**Integration-тесты:** с реальным `Redis` через `Testcontainers`; проверить запись, чтение, `TTL`, инвалидацию. Подробнее в [вопросах по интеграционному тестированию](../testing/integration-testing-interview.md).

## Q35. Как кэш влияет на латентность и throughput приложения?

Кэш может снизить задержку и нагрузку на источник, если экономия на попаданиях превышает стоимость кэш-операций и промахов. Локальное попадание обычно дешевле сетевого; Redis добавляет сеть и сериализацию. Промах обычно требует дополнительного обращения к кэшу перед источником. Эффект зависит от нагрузки, стоимости исходного запроса и распределения ключей; один hit ratio не показывает пользовательскую задержку.

| Метрика | Без кэша | С кэшем (hit) | С кэшем (miss) |
|---------|----------|---------------|-----------------|
| Латентность (локальный) | зависит от источника | зависит от вычисления ключа | источник + накладные расходы |
| Латентность (Redis) | зависит от источника | зависит от сети и сериализации | источник + сетевой вызов |
| Throughput | Ограничен БД | Высокий (при высоком hit ratio) | Ниже (двойной вызов) |

Снижение средней латентности тем выше, чем выше hit ratio. **Риски:** при промахах добавляется обращение к кэшу (сеть, сериализация); неправильный размер или `TTL` может не дать выигрыша.

## Q36. Что такое cache partitioning и зачем оно нужно?

**Partitioning** (шардирование) — распределение ключей по нескольким узлам кэша по хешу ключа, так что каждый узел отвечает за свою часть данных. Нужно потому, что один узел ограничен по памяти и пропускной способности: когда данных или нагрузки больше, чем тянет одна машина, кэш масштабируют горизонтально — добавляют узлы и раскидывают ключи между ними. Партиционирование даёт:
- Горизонтального масштабирования объёма кэша
- Распределения нагрузки
- Увеличения пропускной способности

В `Redis Cluster` ключ хешируется в один из 16384 слотов; каждый узел владеет диапазоном слотов. Hash tags позволяют направить связанные ключи одной сущности в один слот для атомарных операций. Например, `user:{123}:profile` и `user:{123}:permissions` используют тег `123`. Общий тег `user` для всех пользователей собрал бы их ключи в одном слоте. [Спецификация Redis Cluster](https://redis.io/docs/latest/operate/oss_and_stack/reference/cluster-spec/).

## Q37. Что такое cache coherence в мультидатацентровой среде?

Это та же проблема согласованности, что и в Q28, но в куда более жёстких условиях: между датацентрами высокая сетевая задержка, поэтому мгновенно синхронизировать кэши нельзя. Каждый `DC` держит свой кэш, и после записи в одном из них кэши остальных какое-то время отдают устаревшие данные. Задача — сделать это окно несогласованности приемлемо коротким либо вовсе отказаться от кэша для критичных данных.

**Подходы:**
- **Инвалидация по событию** — при записи в DC1 публикуется событие через `Kafka` (cross-DC репликация); подписчики в DC2 инвалидируют ключ
- **Короткий TTL** — уменьшает окно несогласованности
- **Централизованный кэш** — один `Redis Cluster` с репликами в DC (выше latency для удалённого DC)
- **Версионирование** — версия в ключе/значении, клиент сравнивает

Для строгой консистентности между DC часто используют отказ от кэша для критичных данных. Подробнее в [вопросах по распределённым системам](distributed-systems-interview.md).

## Q38. Как измерять и интерпретировать метрики кэша в production?

Метрики кэша интерпретируют вместе и с учётом событий: релиза, изменения ключа, трафика и состояния БД. Hit ratio имеет смысл по конкретному кэшу и временному окну; высокий показатель при медленном Redis не означает хороший пользовательский ответ.

| Сочетание | Что проверить |
|---|---|
| HIT падает, origin/БД нагружается | прогрев, TTL, кардинальность ключей, evictions |
| HIT высок, p99 запроса растёт | задержку кэша, сеть, сериализацию и другие зависимости |
| Evictions растут | размер, TTL, форму ключей и давление памяти |
| Ошибки/таймауты кэша | деградацию и ограничение нагрузки на источник |

Micrometer/Actuator, `Caffeine.stats()` и `Redis INFO stats` дают разные срезы: Redis считает операции на уровне сервера, Caffeine — своего экземпляра, пользовательскую задержку измеряют отдельно. Порог алерта берут из базовой линии и влияния на продукт, а не из универсального hit ratio.

## Q39. (!) Как предотвратить cache stampede с помощью distributed lock?

```text
Инстансы A и B работают с одним Redis. Ключ user:42 отсутствует в кэше.
t=0 мс: A получает lock:user:42 с токеном a и lease 100 мс, начинает чтение БД.
t=100 мс: lease A истекает, значение ещё не записано в кэш.
t=110 мс: B получает тот же lock с токеном b и lease 100 мс.
t=111 мс: B проверяет кэш. Значение user:42 ещё отсутствует.
t=130 мс: A заканчивает загрузку и пытается снять блокировку.
К этому моменту B ещё не освобождал блокировку, Redis хранит токен b.
Может ли B тоже начать загрузку? Что произойдёт с lock при безусловном
удалении из A и при освобождении с проверкой токена?
```

При stampede на нескольких инстансах распределённая блокировка может ограничить число одновременных вычислений одного ключа. После промаха один клиент пытается взять lock с TTL и уникальным токеном; победитель повторно читает кэш, вычисляет значение и публикует его. Остальные ждут ограниченное время, повторно читают кэш или используют допустимую stale-копию.

```text
value = cache.get(key)
if value exists: return value
token = randomUniqueToken()
if acquire(lock:key, token, ttl):
    try:
        value = cache.get(key)          # повторная проверка
        if value absent: value = loadAndCache(key)
        return value
    finally:
        releaseOnlyIfTokenMatches(lock:key, token)
else:
    waitWithBoundedBackoff(); retryReadOrFail()
```

TTL защищает от вечной блокировки, но если вычисление длится дольше TTL, другой инстанс может взять lock и тоже обратиться к БД. Поэтому это средство уменьшения stampede, а не гарантия ровно одного запроса. В этой трассе B может начать вторую загрузку после промаха в t=111 мс. В t=130 мс безусловный `DEL` из A удалит ключ с токеном `b`. Атомарное освобождение по токену `a` сохранит блокировку B. В Redis 8.4 доступен `DELEX ... IFEQ`; в более старых версиях используют атомарный Lua-скрипт сравнения токена и удаления. Размер TTL, продление, ограничение ожидания и поведение при сбое Redis выбирают по нагрузке. [Redis distributed locks](https://redis.io/docs/latest/develop/clients/patterns/distributed-locks/).

## Q40. (!) Что такое probabilistic early expiration (PER) и как оно работает?

**Probabilistic Early Expiration (PER, XFetch)** запускает пересчёт до истечения срока кэша с вероятностью, которая растёт по мере приближения к нему. Для решения используют время предыдущего вычисления `delta`, коэффициент `beta` и случайное число `u` из интервала `(0,1)`. Один из вариантов условия: `now - delta * beta * ln(u) > expiry`.

Пока старая копия ещё свежа, один из запросов может обновить её раньше общего промаха. Метод снижает вероятность stampede без обязательной блокировки всех читателей, но **не гарантирует**, что обновление начнёт ровно один поток. Несколько запросов могут одновременно пройти вероятностную проверку; при высокой стоимости пересчёта PER сочетают с ограничением конкурентности или singleflight. При отсутствии записи загрузка остаётся обычным промахом.

`beta` и окно раннего обновления подбирают по частоте запросов и стоимости вычисления. Если данные нельзя отдавать устаревшими, отдельно проверяют требования к свежести.

## Q41. Как организовать cache warming при старте приложения?

```text
После перезапуска у каждого инстанса пустой L1 Caffeine. Общий L2 доступен,
но его задержка не позволяет выполнить требования к первым запросам.
До readiness в L1 каждого инстанса нужны 100 известных горячих ключей.
Остальные 50 000 ключей не нужны для readiness и запрашиваются редко.
Из них 5000 отсутствуют в L2 и требуют по одному чтению из БД.
До начала приёма трафика сервису отведено 10 секунд. Обязательный набор
можно заполнить за это время из L2. Для всех инстансов и текущего трафика
действует общий бюджет БД в 100 чтений/с. Как организовать запуск?
```

Прогрев кэша перед трафиком полезен для небольшого известного набора горячих ключей. При старте можно загрузить справочник через `ApplicationRunner`, но он задерживает завершение запуска; большой каталог лучше прогревать ограниченными порциями в фоне или лениво по запросам. В этом сценарии каждый инстанс ждёт только заполнения обязательных 100 ключей в своём L1. Прогрев читает доступный L2 и использует общий остаток бюджета БД на промахах. Дополнительные ключи можно загружать по запросу или небольшими фоновыми порциями после readiness под той же квотой. В Spring Boot 4.0 штатный переход в `ACCEPTING_TRAFFIC` следует после завершения runners. [Жизненный цикл SpringApplication](https://docs.spring.io/spring-boot/4.0/reference/features/spring-application.html#features.spring-application.application-events-and-listeners).

`readinessProbe` должна ждать прогрева только тогда, когда без этих ключей приложение действительно не может выдержать трафик. Если кэш — лишь ускорение, готовность может наступить раньше полного прогрева, но объём входящего трафика ограничивают и наблюдают за БД. Логика прогрева должна быть идемпотентной и учитывать TTL, обновления данных и перезапуск.

За 10 секунд БД может принять не больше 1000 чтений даже без текущего трафика. Одни только 5000 отсутствующих ключей требуют минимум 50 секунд при полном выделении квоты. Восстановление Redis из RDB может ускорить загрузку из L2, но каждый новый процесс всё равно должен заполнить обязательные записи в своём L1. Если убрать требование к задержке первых чтений и L2 сможет обслужить трафик сам, готовность можно объявить без обязательного прогрева L1.

## Q42. (!) Как работает инвалидация кэша через pub/sub (Redis Keyspace Notifications)?

**Redis Keyspace Notifications** публикуют события о командах и истечении ключей через Redis Pub/Sub. По умолчанию они выключены. Настройка `notify-keyspace-events` выбирает семейство событий и тип канала: например, события `set` и `del` можно слушать по `__keyevent@0__:set` и `__keyevent@0__:del`. У keyspace-канала имя ключа находится в канале, а тип события — в сообщении; у keyevent-канала наоборот.

Это может инвалидировать локальный L1 после изменения соответствующего ключа L2, но подписчик должен слушать **те события, которыми обновляет L2 владелец данных**, сопоставлять Redis-ключ с ключом L1 и учитывать собственные записи. Обработчик только `RedisKeyExpiredEvent` не поймает обычный `SET`. Событие `expire` означает установку срока, а `expired` — фактическое удаление позже; время последнего не является точным таймером.

Pub/Sub не сохраняет сообщения для отключённых подписчиков. Для критичной инвалидации нужен надёжный канал событий с повторной обработкой либо ограниченный TTL/версия как страховка. Redis Streams дают сохраняемые записи и consumer groups, но fan-out всем L1-инстансам нужно спроектировать отдельно: одна consumer group распределяет сообщения между участниками, а не доставляет каждому. Дополнительные уведомления расходуют ресурсы Redis; конкретный overhead измеряют на своей нагрузке. [Redis Keyspace Notifications](https://redis.io/docs/latest/manual/keyspace-notifications/).

## See also

- [Redis](../databases/redis-interview.md) — вопросы по Redis как распределённому кэшу и хранилищу данных
- [Микросервисная архитектура](microservices-interview.md) — кэширование в контексте микросервисов
- [Распределённые системы](distributed-systems-interview.md) — консистентность и репликация кэшированных данных
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — конфигурация и автоконфигурация кэша (`@Cacheable`, `@CacheEvict`)
- [Паттерны масштабируемости](scalability-patterns-interview.md) — кэш как инструмент масштабирования и снижения нагрузки на БД
- [Паттерны отказоустойчивости](resilience-patterns-interview.md) — кэш как fallback при недоступности upstream сервиса
- [Архитектура баз данных](../databases/database-architecture-interview.md) — read replica vs кэш, стратегии снижения нагрузки на БД
- [API Gateway](api-gateway-interview.md)
- [BFF Pattern](bff-pattern-interview.md)
- [CAP-теорема](cap-theorem-interview.md)
- [Clean Architecture](clean-architecture-interview.md)
- [Паттерны согласованности](consistency-patterns-interview.md)
- [CQRS и Event Sourcing](cqrs-event-sourcing-interview.md)
