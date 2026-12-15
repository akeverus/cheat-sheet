---
title: "Вопросы на собеседовании: Spring Cache"
description: "Кэширование в Spring: @Cacheable, @CacheEvict, @CachePut, CacheManager, Caffeine, Redis, SpEL-ключи"
tags:
  - interview
  - frameworks
  - spring-cache-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Cache"
  - "Spring Cache interview"
  - "Spring Cache собеседование"
prerequisites:
  - "[[spring-cache]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `Spring Cache`

Spring Cache Abstraction — декларативный слой кэширования поверх любого провайдера (`Caffeine`, `Redis`, `EhCache`). Позволяет добавить кэш одной аннотацией, не меняя бизнес-логику. На собеседованиях проверяют понимание аннотаций, SpEL-ключей, инвалидации и выбора провайдера.

Дата последнего обновления: 2026-04-20

## Полезные ссылки

### Официальная документация

- [Spring Cache Abstraction](https://docs.spring.io/spring-framework/docs/current/reference/html/integration.html#cache) — официальная документация
- [Spring Boot Caching](https://docs.spring.io/spring-boot/docs/current/reference/html/io.html#io.caching) — автоконфигурация и провайдеры
- [Baeldung: Spring Cache Tutorial](https://www.baeldung.com/spring-cache-tutorial) — подробный туториал
- [Baeldung: Caffeine in Spring Boot](https://www.baeldung.com/spring-boot-caffeine-cache) — настройка Caffeine

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы кэширования**
- [Q1. (!) Что такое Spring Cache Abstraction и зачем она нужна?](#q1--что-такое-spring-cache-abstraction-и-зачем-она-нужна)
- [Q2. Как подключить кэширование в Spring Boot?](#q2-как-подключить-кэширование-в-spring-boot)
- [Q3. (!) Что делает @Cacheable и как работает?](#q3--что-делает-cacheable-и-как-работает)
- [Q4. Чем @CachePut отличается от @Cacheable?](#q4-чем-cacheput-отличается-от-cacheable)
- [Q5. (!) Как работает @CacheEvict?](#q5--как-работает-cacheevict)
- [Q6. Для чего нужны @Caching и @CacheConfig?](#q6-для-чего-нужны-caching-и-cacheconfig)

**Ключи и условия**
- [Q7. (!) Как формируется ключ кэша по умолчанию?](#q7--как-формируется-ключ-кэша-по-умолчанию)
- [Q8. Как задать кастомный ключ через SpEL?](#q8-как-задать-кастомный-ключ-через-spel)
- [Q9. Чем отличаются condition и unless в @Cacheable?](#q9-чем-отличаются-condition-и-unless-в-cacheable)
- [Q10. Как создать кастомный KeyGenerator?](#q10-как-создать-кастомный-keygenerator)

**CacheManager и провайдеры**
- [Q11. (!) Какие CacheManager реализации поддерживает Spring Boot?](#q11--какие-cachemanager-реализации-поддерживает-spring-boot)
- [Q12. Как настроить Caffeine как провайдер кэша?](#q12-как-настроить-caffeine-как-провайдер-кэша)
- [Q13. Как подключить Redis-кэш?](#q13-как-подключить-redis-кэш)
- [Q14. Как настроить TTL для Redis-кэша?](#q14-как-настроить-ttl-для-redis-кэша)

**Подводные камни**
- [Q15. (!) Почему self-invocation ломает @Cacheable?](#q15--почему-self-invocation-ломает-cacheable)
- [Q16. Какие ограничения у Spring Cache Abstraction?](#q16-какие-ограничения-у-spring-cache-abstraction)
- [Q17. Как тестировать кэш в Spring Boot?](#q17-как-тестировать-кэш-в-spring-boot)
- [Q18. (!) Как защититься от cache stampede в Spring Cache и зачем нужен `@Cacheable(sync = true)`?](#q18--как-защититься-от-cache-stampede-в-spring-cache-и-зачем-нужен-cacheablesync--true)

---

## Q1. (!) Что такое Spring Cache Abstraction и зачем она нужна?

```text
Метод getProduct(id) загружает товар из репозитория. Команде нужно
переиспользовать результаты чтения и иметь возможность сменить локальное
хранилище на общее, сохранив тело метода. Какую роль здесь играет Spring Cache?
```

**Spring Cache Abstraction** — это слой, который позволяет добавить кэширование декларативно, через аннотации, не привязываясь к конкретному провайдеру. Вы помечаете метод `@Cacheable` — и Spring сам перехватывает вызов, проверяет кэш и при попадании возвращает сохранённый результат, не заходя в тело метода.

Главная идея — отделить *что* кэшировать (бизнес-решение в аннотации) от того, *где* и *как* это хранится (Caffeine, Redis, EhCache — деталь конфигурации). Сравните ручной и декларативный варианты — во втором кэширования в коде метода не видно вовсе:

Без абстракции:
```java
public Product getProduct(Long id) {
    if (cache.containsKey(id)) return cache.get(id);
    Product p = repository.findById(id).orElseThrow();
    cache.put(id, p);
    return p;
}
```

С абстракцией:
```java
@Cacheable("products")
public Product getProduct(Long id) {
    return repository.findById(id).orElseThrow();
}
```

**Зачем нужна:**
- **Чистый бизнес-код** — логика кэширования не размазана по методу, тело занимается только своей задачей.
- **Сменяемый провайдер** — переход Caffeine → Redis → EhCache меняет конфигурацию, а не код сервиса.
- **Работает через Spring AOP** — кэширование подключается прокси-механизмом, как `@Transactional` и `@Async`.

**Как это работает под капотом:** аннотация превращается в AOP advice. Spring оборачивает бин в прокси; при вызове метода advice перехватывает его, проверяет кэш *до* выполнения (`@Cacheable`), кладёт результат *после* (`@CachePut`) или удаляет запись (`@CacheEvict`). Из этого вытекает важное следствие — кэширование срабатывает только при вызове **через прокси** (см. Q15 про self-invocation).

---

## Q2. Как подключить кэширование в Spring Boot?

```text
Проект использует Spring Boot 3.5. У метода Spring-бина есть @Cacheable("products"),
но инфраструктура кэширования не включена. Пользовательских CacheManager и CacheResolver
нет. Какие шаги нужны, чтобы два внешних чтения одного ключа изначально пустого кэша
дали один вызов репозитория?
```

В обычном проекте добавляют `spring-boot-starter-cache` и включают обработку аннотаций через `@EnableCaching`. Если нужные библиотеки уже есть в classpath, отдельный стартер необязателен. Для приведённого примера используется стандартный режим с прокси.

**1. Зависимость:**
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-cache</artifactId>
</dependency>
```

**2. Включение** — `@EnableCaching` ставит инфраструктуру AOP-прокси, которая и обрабатывает аннотации:
```java
@Configuration(proxyBeanMethods = false)
@EnableCaching
class CacheConfig {}
```

Без инфраструктуры обработки аннотаций метод выполняется при каждом вызове. Бин CacheManager выбирает хранилище, а свойство `spring.cache.cache-names` задаёт имена регионов у поддерживающих эту настройку менеджеров. Обработку аннотаций включает `@EnableCaching`.

Если автоконфигурация Boot 3.5 дошла до режима Simple, она создаёт `ConcurrentMapCacheManager`. Он хранит записи в памяти одного процесса без автоматического TTL и ограничения размера. Для сценария с двумя внешними последовательными вызовами при пустом `products` и успешной записи репозиторий вызывается один раз. [Spring Boot 3.5, кэширование](https://docs.spring.io/spring-boot/3.5/reference/io/caching.html)

---

## Q3. (!) Что делает @Cacheable и как работает?

```java
@Cacheable(value = "products", key = "#p0")
public Product getProduct(Long id) {
    return repository.findById(id).orElseThrow();
}

// Включено proxy-кэширование с ConcurrentMapCacheManager. Кэш пуст, товар 42L существует.
// Вызовы идут через Spring-бин. Между ними никто не меняет кэш.
productService.getProduct(42L);
productService.getProduct(42L);
```

`@Cacheable` реализует паттерн **read-through**: при первом вызове выполняет метод и кладёт результат в кэш по вычисленному ключу. При повторных вызовах с тем же ключом возвращает значение из кэша, **не заходя в тело метода**. То есть аннотация заменяет ручную проверку «есть в кэше? верни : посчитай и положи».

**Поток выполнения:**

1. При первом вызове перехватчик ищет ключ `42L` в кэше `products`. Записи ещё нет, поэтому метод читает товар из репозитория, а перехватчик сохраняет результат.
2. Второй вызов с тем же ключом находит значение в кэше. Перехватчик возвращает его вызывающему коду. Репозиторий получает один вызов за весь сценарий.

Ключевое для понимания: при cache hit метод **не вызывается вообще**, поэтому любые побочные эффекты внутри него (логирование, инкремент счётчика, запрос в БД) пропадают. Кэшируйте только чистые операции чтения.

**Параметры:**
- `value` / `cacheNames` задают имя кэша или имена нескольких регионов.
- `key` — SpEL-выражение для ключа; по умолчанию ключ строится из аргументов (см. Q7).
- `condition` — условие, проверяемое **до** выполнения: кэшировать или нет.
- `unless` — условие, проверяемое **после** выполнения (имеет доступ к `#result`): исключить результат из кэша.
- `sync = true` — передаёт загрузку кэшу для координации одновременных промахов. Гарантии зависят от провайдера (см. Q18).

---

## Q4. Чем @CachePut отличается от @Cacheable?

```text
Spring Framework 6.2.19, синхронный вызов через прокси. Два независимых прогона
начинаются одинаково: products[42L] содержит v1, репозиторий вернул бы v2.
В первом прогоне у метода только @Cacheable, во втором только @CachePut.
Регион и ключ совпадают, условий и конкурирующих операций нет. Если тело
выполняется, оно завершается успешно. Вызывается ли тело и что остаётся в кэше?
```

При `@Cacheable` попадание по `42L` пропускает тело метода, клиент получает `v1`, в кэше остаётся `v1`. При `@CachePut` тело выполняется и возвращает `v2`. Перехватчик сохраняет `v2` по тому же ключу.

| В показанном синхронном сценарии | `@Cacheable` | `@CachePut` |
|---|---|---|
| Выполняет тело при попадании | Нет | Да |
| Результат вызова и значение в кэше | `v1` | `v2` |

Запись через `@CachePut` требует нормального возврата. `condition` и `unless` могут исключить её. Наличие аннотации само по себе также не гарантирует, что провайдер успешно запишет значение. [Spring Framework 6.2.19, аннотации кэша](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.19/framework-docs/modules/ROOT/pages/integration/cache/annotations.adoc)

Типичный сценарий — метод создания/обновления: данные уже посчитаны и сохранены в БД, остаётся положить их в кэш, чтобы следующее чтение не ходило в базу:

```java
@CachePut(value = "products", key = "#result.id")
public Product createProduct(ProductDto dto) {
    return repository.save(mapper.toEntity(dto));
}

@Cacheable(value = "products", key = "#id")
public Product getProduct(Long id) {
    return repository.findById(id).orElseThrow();
}
```

После `createProduct` следующий `getProduct(id)` сразу даст cache hit. Важно, чтобы оба метода писали по одному ключу — здесь `#result.id` у `@CachePut` совпадает с `#id` у `@Cacheable`; иначе обновлённое значение ляжет под другим ключом и чтение его не найдёт.

---

## Q5. (!) Как работает @CacheEvict?

```text
В products есть записи 42L и 43L. Вызовы синхронные, через Spring-прокси,
без транзакционного декоратора кэша. Один метод удаляет товар 42L, другой
выполняет массовое изменение. Для одиночного удаления сравните обычную и раннюю
инвалидацию при успехе и исключении. Конкурирующих чтений в этой трассе нет.
```

`@CacheEvict` удаляет запись (или весь кэш) — это инструмент **инвалидации**. Его вешают на методы, которые меняют данные: после изменения в БД устаревшая копия в кэше должна исчезнуть, иначе чтения будут отдавать старое значение.

```java
@CacheEvict(value = "products", key = "#p0")
public void deleteProduct(Long id) {
    repository.deleteById(id);
}

// Очистить весь кэш
@CacheEvict(value = "products", allEntries = true)
public void clearAll() { }
```

**Область и момент удаления**

- `key = "#p0"` удаляет запись для переданного ID. `allEntries = true` очищает регион, ключ при этом не нужен.
- При `beforeInvocation = false` успешное удаление `42L` оставляет только `43L`. Если метод выбросил исключение, перехватчик не выполняет эту операцию, остаются обе записи.
- При `beforeInvocation = true` перехватчик удаляет `42L` перед входом в тело. При успехе и при исключении в заданной трассе остаётся `43L`.

В конкурентном сценарии ранняя очистка удаляет имеющуюся запись. Читатель может сразу получить промах, прочитать старое состояние БД до коммита и заполнить кэш им снова. Нормальный возврат из метода и коммит могут происходить в разное время. Если поздний `evict` или `clear` вызван при активной синхронизации Spring-транзакции, `TransactionAwareCacheDecorator` выполняет его после успешного коммита. Ранний `evictIfPresent` или `invalidate` выполняется сразу. [CacheAspectSupport 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-context/src/main/java/org/springframework/cache/interceptor/CacheAspectSupport.java), [TransactionAwareCacheDecorator](https://docs.spring.io/spring-framework/docs/6.2.x/javadoc-api/org/springframework/cache/transaction/TransactionAwareCacheDecorator.html)

---

## Q6. Для чего нужны @Caching и @CacheConfig?

```text
Spring Framework 6.2.19. После успешного updatePrice(id, price) нужно
записать результат в productsByName по неизменному имени и очистить allProducts.
В том же классе getById и delete используют общий регион products. Его имя
должно быть задано один раз для этих операций. Как настроить класс и методы?
Как это повлияет на неаннотированный exists?
```

`@Caching` объединяет операции одного метода, а `@CacheConfig` задаёт настройки по умолчанию для кэш-операций класса. Явный регион операции переопределяет классовый. Для метода без кэш-аннотации `@CacheConfig` не добавляет перехват.

```java
@Service
@CacheConfig(cacheNames = "products")
public class ProductService {

    @Cacheable
    public Product getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @CacheEvict
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Caching(
        put = @CachePut(cacheNames = "productsByName", key = "#result.name"),
        evict = @CacheEvict(cacheNames = "allProducts", allEntries = true)
    )
    public Product updatePrice(Long id, BigDecimal price) {
        return repository.updatePrice(id, price);
    }

    public boolean exists(Long id) {
        return repository.existsById(id);
    }
}
```

`repository.updatePrice` в примере сохраняет новую цену и возвращает DTO товара с доступным свойством `name`. После нормального возврата кэш по имени получает новый товар, а `allProducts` очищается. `exists` обращается к репозиторию при каждом вызове. Если обновление допускает переименование, удалите также ключ старого имени. Если `products` уже хранит прежние цены, его запись по `id` также нужно отдельно обновить или инвалидировать. Вопрос задаёт только две операции записи и очистки. Их выполнение само по себе не образует атомарную транзакцию между регионами.

Сочетание `@Cacheable` и `@CachePut` на одном методе обычно создаёт конфликт ожиданий. Первой операции может соответствовать попадание, а вторая требует результата вызова. Лучше развести чтение и обновление по методам. [Spring Framework 6.2.19, Caching и CacheConfig](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.19/framework-docs/modules/ROOT/pages/integration/cache/annotations.adoc)

---

## Q7. (!) Как формируется ключ кэша по умолчанию?

```java
@Cacheable("cache")
public A methodA(Long id) { return loadA(id); }

@Cacheable("cache")
public B methodB(Long id) { return loadB(id); }

// Используются ConcurrentMapCacheManager и стандартный генератор ключей.
// A и B несовместимы по типу. Кэш пуст, между вызовами запись не вытесняется.
// Через прокси последовательно вызывают methodA(42L), затем methodB(42L).
```

Для обычных Java-методов при стандартном `SimpleKeyGenerator` действуют три правила.

- Без аргументов используется `SimpleKey.EMPTY`. Безаргументные операции одного региона используют этот общий ключ.
- Единственный ненулевой аргумент, который не является массивом, используется как есть. В примере это объект `Long` со значением `42L`.
- Для одного `null`, одного массива или нескольких аргументов создаётся `SimpleKey`. Сравнение составных ключей использует глубокое равенство аргументов.

В ключ не входят имя метода, сигнатура и возвращаемый тип. [SimpleKeyGenerator в Spring Framework 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-context/src/main/java/org/springframework/cache/interceptor/SimpleKeyGenerator.java)

**Проблема: два метода, один кэш, одинаковые типы параметров:**
```java
@Cacheable("cache")
public A methodA(Long id) { ... }  // ключ: 42L

@Cacheable("cache")
public B methodB(Long id) { ... }  // ключ тоже: 42L → коллизия!
```

`methodA` загружает `A` и записывает его под `42L`. Вызов `methodB` попадает в ту же запись, поэтому `loadB` не выполняется. При несовместимых типах возникает `ClassCastException` при приведении результата. При совместимых типах клиент может получить значение от чужой операции.

**Решение:** задавать **разные `cacheNames`** для разных методов либо явный `key`, включающий имя метода (или использовать кастомный `KeyGenerator` из Q10, который добавляет в ключ метод и класс).

---

## Q8. Как задать кастомный ключ через SpEL?

```text
Spring Framework 6.2.19, Java-код собран с -parameters.
getUser(Long userId): для getUser(7L) нужен ключ Long со значением 7.
processOrder(Order order): у order есть свойство id типа Long, пример 42L.
getProducts(String category, int page): для ("books", 2) нужен ключ "books:2".
Какие три выражения key дадут эти результаты до вызова тела?
```

Атрибут `key` принимает SpEL. Для `@Cacheable` ключ поиска вычисляется до входа в тело. Имена Java-параметров доступны при наличии метаданных, в примере их сохраняет `javac -parameters`. Позиционные псевдонимы `#p0` и `#a0` работают без имён параметров. `#result` доступен в выражениях, вычисляемых после успешного возврата, например в `key` для `@CachePut` и позднего `@CacheEvict`, а также в `unless`.

Для трёх вызовов подходят `#userId`, `#order.id` и `#category + ':' + #page`. Позиционная запись тех же выражений: `#p0`, `#p0.id` и `#p0 + ':' + #p1`. Обе формы дают ключи `7L`, `42L` и `"books:2"`. [Spring Framework 6.2.19, контекст SpEL](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.19/framework-docs/modules/ROOT/pages/integration/cache/annotations.adoc)

```java
// Простой параметр
@Cacheable(value = "users", key = "#userId")
public User getUser(Long userId) { ... }

// Поле объекта
@Cacheable(value = "orders", key = "#order.id")
public Order processOrder(Order order) { ... }

// Составной ключ
@Cacheable(value = "products", key = "#category + ':' + #page")
public List<Product> getProducts(String category, int page) { ... }

// По результату (для @CachePut)
@CachePut(value = "users", key = "#result.id")
public User saveUser(User user) { ... }
```

**Доступные SpEL-переменные:**
| Переменная | Описание |
|---|---|
| `#paramName` | Параметр метода по имени при наличии метаданных |
| `#p0`, `#p1` | Параметр по индексу |
| `#result` | Результат для `unless` и выражений `@CachePut` или позднего `@CacheEvict`, вычисляемых после вызова |
| `#root.method` | Объект `Method` |
| `#root.target` | Целевой бин |
| `#root.caches` | Коллекция кэшей текущей операции |

---

## Q9. Чем отличаются condition и unless в @Cacheable?

```java
@Cacheable(value = "products", condition = "#p0 > 0", unless = "#result == null")
public Product findProduct(Long id) {
    return repository.findById(id).orElse(null);
}

// Каждый случай начинается с пустого кэша. Для -1L и 42L репозиторий
// возвращает товар, для 43L возвращает Optional.empty().
```

Оба фильтруют кэширование, но по-разному и в разные моменты. `condition` решает **до** вызова, стоит ли вообще задействовать кэш (и проверять его, и писать в него); `unless` решает **после** вызова, не выкинуть ли уже посчитанный результат из кэша. Главное практическое следствие: `unless` имеет доступ к `#result`, а `condition` — нет.

| | `condition` | `unless` |
|---|---|---|
| Когда вычисляется | До выполнения метода | После выполнения |
| Доступен `#result` | Нет | Да |
| Смысл значения `true` | Кэшировать (использовать кэш) | **НЕ** кэшировать (выбросить результат) |

В показанной трассе `-1L` обращается к репозиторию в обход кэша. `42L` получает товар и записывает его. `43L` возвращает `null`, который `unless` исключает из записи. Значение `unless` влияет на сохранение, а возвращённый вызывающему результат остаётся прежним.

Логика двойная: значение попадёт в кэш, только если `condition` истинно **и** `unless` ложно. Поэтому `condition` фильтруют по входным данным (например, не кэшировать запросы с пейджингом), а `unless` — по результату (не кэшировать `null` или пустые коллекции).

```java
// Кэшировать только если id > 0
@Cacheable(value = "products", condition = "#id > 0")
public Product getProduct(Long id) { ... }

// Не кэшировать null-результаты
@Cacheable(value = "products", unless = "#result == null")
public Product findProduct(Long id) { ... }

// Не кэшировать пустые списки
@Cacheable(value = "list", unless = "#result.isEmpty()")
public List<Product> getAll() { ... }
```

---

## Q10. Как создать кастомный KeyGenerator?

```text
Два Java-метода используют общий локальный кэш на Spring Framework 6.2.19.
Ключ должен различать целевые классы, перегрузки и значения аргументов.
Аргументы неизменяемые. Например, пары ("a, b", "c") и ("a", "b, c") различны.
Как зарегистрировать и подключить одну стратегию к нескольким методам?
```

`KeyGenerator.generate(target, method, params)` возвращает объект ключа. Для локального кэша включите в него целевой класс, полную сигнатуру операции и структурированный набор аргументов. Обе пары из условия дают одинаковый `Arrays.toString(params)`, но два разных составных ключа.

```java
@Component("myKeyGenerator")
public class MyKeyGenerator implements KeyGenerator {
    private record OperationKey(Class<?> targetType, Method method, SimpleKey arguments) {}

    @Override
    public Object generate(Object target, Method method, Object... params) {
        Class<?> targetType = ClassUtils.getUserClass(target);
        Method operation = AopUtils.getMostSpecificMethod(method, targetType);
        return new OperationKey(targetType, operation, new SimpleKey(params));
    }
}
```

Компоненты ключа должны сохранять стабильные `equals` и `hashCode`. Для изменяемых аргументов выделите неизменяемые бизнес-идентификаторы или снимок значений. Для Redis потребуется однозначное преобразование ключа в строку или байты, одинаковое на всех экземплярах. Например, задайте версионированный формат с явными границами полей. `toString()` локального ключа сам по себе такого контракта не даёт.

**Точечно** — указать на конкретном методе по имени бина (нельзя одновременно с `key`: либо ключ через SpEL, либо генератор):
```java
@Cacheable(value = "products", keyGenerator = "myKeyGenerator")
public Product getProduct(Long id) { ... }
```

**Глобально** — переопределить `keyGenerator()` в `CachingConfigurer`, тогда генератор станет дефолтным для всех методов без явного `key`:
```java
@Configuration
@EnableCaching
public class CacheConfig implements CachingConfigurer {
    @Bean
    @Override
    public KeyGenerator keyGenerator() {
        return new MyKeyGenerator();
    }
}
```

---

## Q11. (!) Какие CacheManager реализации поддерживает Spring Boot?

```text
Spring Boot 3.5, кэширование включено. В classpath есть Ehcache 3
с одним JCache-провайдером и Caffeine. Пользовательского CacheManager,
CacheResolver с именем cacheResolver и бинов Cache нет.
Как Boot выберет менеджер и как закрепить использование Ehcache 3?
```

`CacheManager` — это абстракция провайдера: именно он создаёт и хранит сами кэши. Аннотации (`@Cacheable` и т.д.) одинаковы для любого провайдера, а вот хранилище за ними определяет `CacheManager`. Spring Boot 3.5 проверяет classpath и условия автоконфигурации. Ниже несколько распространённых вариантов.

| Провайдер | Артефакт | CacheManager |
|---|---|---|
| `ConcurrentMap` (дефолт) | нет зависимостей | `ConcurrentMapCacheManager` |
| Caffeine | `com.github.ben-manes.caffeine:caffeine` | `CaffeineCacheManager` |
| Redis | `spring-boot-starter-data-redis` | `RedisCacheManager` |
| EhCache 3 | `org.ehcache:ehcache` | `JCacheCacheManager` |
| Hazelcast | `com.hazelcast:hazelcast-spring` и `HazelcastInstance` | `HazelcastCacheManager` (нативный вариант) |
| Infinispan | `org.infinispan:infinispan-spring-boot-starter` | `SpringEmbeddedCacheManager` |

При включённом кэшировании и без пользовательского бина `CacheManager` или бина `CacheResolver` с именем `cacheResolver` Boot выбирает первый вариант, для которого выполнены условия. Порядок в Boot 3.5: Generic (есть бины Spring `Cache`), JCache, Hazelcast, Infinispan, Couchbase, Redis, Caffeine, Cache2k, Simple. При доступном JCache-провайдере Ehcache 3 из условия JCache выбирается раньше Caffeine.

`spring.cache.type` фиксирует тип автоконфигурации. Зависимость и остальные условия для выбранного типа по-прежнему нужны. Для Ehcache 3 используйте `jcache`:

```yaml
spring:
  cache:
    type: jcache
    jcache:
      config: classpath:ehcache.xml
```

В примере `ehcache.xml` содержит конфигурацию используемых кэшей. При нескольких JCache-провайдерах задайте `spring.cache.jcache.provider`, например `org.ehcache.jsr107.EhcacheCachingProvider`. [Провайдеры кэша в Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/io/caching.html#io.caching.provider)

`type: none` — заглушка-`NoOpCacheManager`: аннотации остаются, но ничего не кэшируется (метод выполняется каждый раз). Удобно отключить кэш в тестах или временно сравнить поведение с кэшем и без.

---

## Q12. Как настроить Caffeine как провайдер кэша?

```text
Spring Boot 3.5, кэширование включено, пользовательского CacheManager нет.
Нужно выбрать Caffeine и задать для products, users и orders общий лимит
500 записей на кэш и истечение через 10 минут после записи.
В отдельной конфигурации products должен истекать через 10 минут с записи,
а sessions через 30 минут без доступа. Как настроить оба случая?
```

Caffeine хранит записи в процессе приложения. В Boot 3.5 общий spec задаёт политику каждого управляемого кэша. Для отдельных политик зарегистрируйте нативные кэши через `CaffeineCacheManager.registerCustomCache`. Если объявлен собственный менеджер, он отвечает за эти настройки. [Spring Boot 3.5, Caffeine](https://docs.spring.io/spring-boot/3.5/reference/io/caching.html#io.caching.provider.caffeine), [CaffeineCacheManager 6.2.19](https://docs.spring.io/spring-framework/docs/6.2.x/javadoc-api/org/springframework/cache/caffeine/CaffeineCacheManager.html)

**Зависимость:**
```xml
<dependency>
    <groupId>com.github.ben-manes.caffeine</groupId>
    <artifactId>caffeine</artifactId>
</dependency>
```

**Через `application.yml`:**
```yaml
spring:
  cache:
    type: caffeine
    caffeine:
      spec: maximumSize=500,expireAfterWrite=10m
    cache-names: products, users, orders
```

**Через Java Config (для разных TTL на разные кэши):**
```java
@Configuration
@EnableCaching
public class CacheConfig {

    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager manager = new CaffeineCacheManager();
        manager.registerCustomCache("products",
            Caffeine.newBuilder()
                .maximumSize(1000)
                .expireAfterWrite(10, TimeUnit.MINUTES)
                .recordStats()
                .build());
        manager.registerCustomCache("sessions",
            Caffeine.newBuilder()
                .maximumSize(500)
                .expireAfterAccess(30, TimeUnit.MINUTES)
                .build());
        return manager;
    }
}
```

**Срок истечения и фактическое наличие**

- `expireAfterWrite` отсчитывает срок от создания записи или последней замены значения. Чтение на девятой минуте не меняет момент истечения. Через десять минут после записи значение уже недоступно для чтения.
- `expireAfterAccess` отсчитывает время с последнего чтения или записи. При том же десятиминутном сроке и единственном чтении на девятой минуте граница сдвинется к девятнадцатой минуте.
- В обоих случаях запись может исчезнуть раньше из-за ограничения размера или явной инвалидации. `recordStats()` полезен для наблюдения, а для разбора причины конкретного удаления можно использовать уведомление с `RemovalCause`. [Политики вытеснения Caffeine](https://github.com/ben-manes/caffeine/wiki/Eviction)

---

## Q13. Как подключить Redis-кэш?

```text
Два экземпляра Spring Boot 3.5 используют один регион products. Кэширование
уже включено. Пользовательских CacheManager, cacheResolver и RedisConnectionFactory
нет. Оба процесса видят один и тот же Redis по localhost:6379 и используют базу 0.
Как выбрать зависимость и задать подключение, чтобы оба читали одну запись?
```

В Boot 3.5 с включённым кэшированием и без пользовательских бинов из условия Boot настраивает `RedisConnectionFactory` по `spring.data.redis.*` и создаёт `RedisCacheManager` для выбранного типа `redis`. `spring.cache.type` управляет автоконфигурацией. Объявленный вручную менеджер продолжает действовать со своей конфигурацией. [Spring Boot 3.5, Redis Cache](https://docs.spring.io/spring-boot/3.5/reference/io/caching.html#io.caching.provider.redis)

**Зависимость:**
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-redis</artifactId>
</dependency>
```

**Конфигурация:**
```yaml
spring:
  cache:
    type: redis
  data:
    redis:
      host: localhost
      port: 6379
      database: 0
```

Оба экземпляра должны совпадать по адресу Redis, индексу базы, имени региона, преобразованию и префиксу ключа и кодеку значения. По умолчанию Spring Data Redis 3.5 хранит значение в байтах через `JdkSerializationRedisSerializer` и добавляет к ключу префикс региона, например `products::42`. Caffeine в каждом процессе хранит свой экземпляр записи. [Spring Data Redis 3.5, настройки по умолчанию](https://docs.spring.io/spring-data/redis/reference/3.5/redis/redis-cache.html)

При стандартной JDK-сериализации значения и их сериализуемый граф должны соответствовать контракту `Serializable`. Несовместимое изменение класса может сделать старые записи нечитаемыми. Добавление поля обычного класса при совместимой версии и стандартном чтении допускается, новое поле получит значение по умолчанию. [Java SE 21, эволюция сериализуемых классов](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/version.html)

При переходе на JSON, например в Q14, согласуйте кодек между версиями приложения. Для уже записанных JDK-байтов нужен совместимый переход или миграция. Новый префикс позволяет начать с пустого региона и даёт старым экземплярам продолжить работу со своим форматом во время выкладки.

---

## Q14. Как настроить TTL для Redis-кэша?

```text
Приложение на Spring Data Redis 3.5 использует RedisCacheManager. Требуемый TTL по умолчанию
30 минут, для products 10 минут, для sessions 1 час. Для значения нужен
один и тот же JSON-сериализатор. Как задать эту конфигурацию?
```

TTL задаётся через `entryTtl(Duration)` в `RedisCacheConfiguration`. Удобно так: один `defaultConfig` с общим TTL и сериализатором, а для отдельных кэшей переопределяете TTL через `withInitialCacheConfigurations`. Это и решает частую задачу «у `products` свой срок, у `sessions` — свой».

```java
@Configuration
@EnableCaching
public class RedisCacheConfig {

    @Bean
    public RedisCacheManager cacheManager(RedisConnectionFactory factory) {
        RedisCacheConfiguration defaultConfig = RedisCacheConfiguration.defaultCacheConfig()
            .entryTtl(Duration.ofMinutes(30))
            .serializeValuesWith(
                RedisSerializationContext.SerializationPair
                    .fromSerializer(new GenericJackson2JsonRedisSerializer()));

        Map<String, RedisCacheConfiguration> configs = Map.of(
            "products", defaultConfig.entryTtl(Duration.ofMinutes(10)),
            "sessions", defaultConfig.entryTtl(Duration.ofHours(1))
        );

        return RedisCacheManager.builder(factory)
            .cacheDefaults(defaultConfig)
            .withInitialCacheConfigurations(configs)
            .build();
    }
}
```

**Через `application.yml`** — короткий вариант, когда хватает одного TTL на все Redis-кэши:
```yaml
spring:
  cache:
    redis:
      time-to-live: 30m
```

Свойство YAML задаёт общий TTL у менеджера, созданного Boot. При ручном создании менеджера настройки передаются через builder. В примере запись в `products` истекает через 10 минут, в `sessions` через 60, в остальных регионах с настройками по умолчанию через 30. Все конфигурации используют один JSON-кодек.

Обычный TTL Redis обновляется при записи и не продлевается обычным чтением. В Spring Data Redis с 3.2 можно явно включить имитацию срока бездействия через `enableTimeToIdle()`. Тогда чтения через `RedisCache` обновляют TTL командой `GETEX`, требующей Redis 6.2+. Доступ через обычный `GET` его не обновляет. [Spring Data Redis 3.5, TTL и TTI](https://docs.spring.io/spring-data/redis/reference/3.5/redis/redis-cache.html)

---

---

## Q15. (!) Почему self-invocation ломает @Cacheable?

```java
// Spring Framework 6.2.19, режим PROXY. Клиент дважды вызывает refresh(42L).
// В начале products пуст. Репозиторий возвращает товар, записей никто не удаляет.
@Service
public class ProductService {

    public Product refresh(Long id) {
        return getProduct(id);
    }

    @Cacheable("products")
    public Product getProduct(Long id) {
        return repository.findById(id).orElseThrow();
    }
}
```

Потому что кэширование живёт в **прокси**, а не в самом классе. Spring оборачивает бин прокси-объектом, и весь advice (проверка кэша) находится там. Когда метод вызывает другой метод того же класса как `this.getProduct(id)`, обращение идёт напрямую к экземпляру, минуя прокси, — advice не срабатывает, кэш не используется.


Суть всех решений одна — добиться, чтобы вызов проходил **через прокси**, а не через `this`.

**Решения:**

1. **Вынести кэшируемый метод в отдельный бин** (рекомендуется как самое чистое): вызов через внедрённый прокси второго бина проходит через кэш-перехватчик.
```java
@Service
public class ProductService {
    @Autowired
    private ProductCacheService cacheService;

    public Product refresh(Long id) {
        return cacheService.getProduct(id);  // через прокси
    }
}

@Service
public class ProductCacheService {
    @Cacheable("products")
    public Product getProduct(Long id) { ... }
}
```

2. **Внедрить самого себя через `@Lazy`** — `self` указывает на прокси, а не на `this`, поэтому вызов `self.getProduct(id)` снова проходит advice. `@Lazy` нужен, чтобы разорвать циклическую зависимость бина на самого себя:
```java
@Service
public class ProductService {
    @Autowired @Lazy
    private ProductService self;

    public Product refresh(Long id) {
        return self.getProduct(id);
    }
}
```

Сравните три независимых прогона с пустым кэшем. Два внешних вызова `refresh` в исходном коде дают два обращения к репозиторию. Два внешних вызова `getProduct` дают одно. После выделения `ProductCacheService` два вызова `refresh` также дают одно обращение, поскольку оба доходят до внедрённого прокси.

**Связь с другими механизмами:** это та же проблема, что у self-invocation в `@Transactional` и `@Async` — все три работают через прокси, у всех один корень и одни и те же решения. Если поняли её здесь, поймёте и там.

---

---

## Q16. Какие ограничения у Spring Cache Abstraction?

```text
Spring Framework 6.2.19. Сравните один локальный ConcurrentMapCacheManager
и два процесса с общим RedisCacheManager из Spring Data Redis 3.5.
Сервис возвращает null для отсутствующего товара, а другой метод возвращает Flux<Product>.
Какие гарантии о сроке, размере и совместном доступе даёт сам слой Spring Cache?
Какие настройки нужно проверить для null и для кэширования результатов Flux?
```

Абстракция описывает операции кэша. Срок жизни, лимит размера, модель хранения и доступ из нескольких процессов определяет выбранный адаптер и его конфигурация.

- `ConcurrentMapCacheManager` по умолчанию хранит ссылки в одном процессе без автоматического TTL и ограничения размера. Caffeine поддерживает локальные политики срока и размера. Redis хранит сериализованные значения в отдельном процессе. Для общего Redis-региона нужны совпадающий адрес и формат ключей и значений (Q13).
- Начиная со Spring Framework 6.1, при стандартной обработке аннотаций кэшируется результат поддерживаемого асинхронного или реактивного типа. Для `CompletableFuture` и `Mono` сохраняется значение, для `Flux` собирается список до завершения потока. Пустой `Flux` даёт пустой список. Бесконечный поток полного значения для записи не формирует. Для реактивного поиска результата адаптер должен поддерживать нужный путь `Cache.retrieve`. У `CaffeineCacheManager` включите `setAsyncCacheMode(true)` и убедитесь, что используемый регион создан на асинхронном нативном кэше. [Spring Framework 6.2.19, реактивное кэширование](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.19/framework-docs/modules/ROOT/pages/integration/cache/annotations.adoc), [CaffeineCacheManager](https://docs.spring.io/spring-framework/docs/6.2.x/javadoc-api/org/springframework/cache/caffeine/CaffeineCacheManager.html)
- Если адаптер допускает `null`, он может сохранить отрицательный результат как маркер. Последующее чтение этого ключа даст попадание с результатом `null`. В синхронном `@Cacheable` без `sync = true` условие `unless = "#result == null"` запрещает запись до вызова кэша. В Spring Data Redis 3.5 `disableCachingNullValues()` запрещает `put(key, null)` и такая попытка приводит к ошибке. Если бизнес-контракт требует вернуть `null` без сохранения, явно исключите его на уровне операции. [RedisCacheConfiguration 3.5](https://docs.spring.io/spring-data/redis/docs/3.5.x/api/org/springframework/data/redis/cache/RedisCacheConfiguration.html)
- В режиме `PROXY` вызовы через `this` обходят перехватчик (Q15).

---

---

## Q17. Как тестировать кэш в Spring Boot?

```java
@Autowired ProductService productService;
@MockitoBean ProductRepository repository;

// Сервис внедрён из Spring-контекста, включён proxy-режим кэширования.
// getProduct(1L) вызывается дважды подряд, репозиторий возвращает товар.
// Во втором тесте до удаления нужно подтвердить попадание. Удаление выполняют
// через тот же бин. После удаления репозиторий возвращает Optional.empty(),
// а getProduct на пустом результате репозитория выбрасывает NoSuchElementException.
// Как подготовить кэш и проверить чтение и инвалидацию?
```

Идея теста: кэш не проверяют напрямую, а **считают вызовы зависимости**. Замокайте репозиторий, вызовите кэшируемый метод дважды с одним ключом и убедитесь, что в репозиторий ушёл только **один** запрос. Второй вызов должен вернуть сохранённое значение. В тесте удаления подтвердите попадание до инвалидации, вызовите удаление через внедрённый бин и проверьте исключение и новый вызов репозитория после него. Без проверки первого попадания тест может пройти и при отключённом кэшировании.

Для проверки прокси достаточно минимального Spring-контекста с сервисом, `@EnableCaching`, тестовым `CacheManager` и подменой репозитория. Очищайте кэш перед каждым тестом, если контекст переиспользуется. `@SpringBootTest` подходит, когда нужно проверить и конфигурацию приложения целиком.

```java
@SpringJUnitConfig(ProductServiceCacheTest.Config.class)
class ProductServiceCacheTest {

    @Configuration(proxyBeanMethods = false)
    @EnableCaching(proxyTargetClass = true)
    @Import(ProductService.class)
    static class Config {
        @Bean
        CacheManager cacheManager() {
            return new ConcurrentMapCacheManager("products");
        }
    }

    @Autowired ProductService productService;
    @Autowired CacheManager cacheManager;
    @MockitoBean ProductRepository repository;

    @BeforeEach
    void clearCaches() {
        cacheManager.getCacheNames()
            .forEach(name -> cacheManager.getCache(name).clear());
    }

    @Test
    void shouldCacheResult() {
        Product product = new Product(1L, "Widget");
        when(repository.findById(1L)).thenReturn(Optional.of(product));

        productService.getProduct(1L);
        productService.getProduct(1L);  // второй вызов — из кэша

        verify(repository, times(1)).findById(1L);  // метод вызван 1 раз
    }

    @Test
    void shouldEvictOnDelete() {
        // сначала заполнить кэш
        when(repository.findById(1L)).thenReturn(Optional.of(new Product(1L, "X")));
        productService.getProduct(1L);
        productService.getProduct(1L);
        verify(repository, times(1)).findById(1L);

        productService.deleteProduct(1L);

        // после evict — снова обращение к репозиторию
        when(repository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(NoSuchElementException.class, () -> productService.getProduct(1L));
        verify(repository, times(2)).findById(1L);
    }
}
```

---

---

## Q18. (!) Как защититься от cache stampede в Spring Cache и зачем нужен `@Cacheable(sync = true)`?

```text
Spring Framework 6.2.19. Два синхронных вызова getProduct(42L) приходят
через прокси одновременно. Кэш пуст, запросы успевают начать поиск до записи.
Оба загрузчика при вызове успешно вернут товар. Сравните один процесс с Caffeine
и два процесса с общим Redis Cache 3.5 и стандартным non-locking writer.
Что гарантирует sync = true для числа загрузок в каждом случае?
```

**Cache stampede** возникает, когда несколько запросов одновременно получают промах по одному ключу и каждый начинает загрузку. В обычном режиме проверка кэша и запись результата выполняются отдельно. С `sync = true` Spring передаёт кэшу загрузчик через `Cache.get(key, valueLoader)`. Координация вычислений зависит от провайдера. [Контракт Cacheable в Spring Framework 6.2](https://docs.spring.io/spring-framework/docs/6.2.x/javadoc-api/org/springframework/cache/annotation/Cacheable.html#sync())

```java
@Cacheable(cacheNames = "products", sync = true)
public Product getProduct(Long id) {
    return repository.findById(id).orElseThrow();
}
```

При успешной загрузке Caffeine координирует вызовы для одного ключа внутри одного локального кэша. `ConcurrentMapCache` тоже координирует загрузку через `computeIfAbsent`. `sync = true` требует одного кэша и исключает `unless` и совмещение с другими кэш-операциями. `condition` допустим.

В одном Caffeine-кэше при успешной загрузке `42L` и сохранении результата за время сценария выполняется один вызов загрузчика. На двух JVM стандартный Redis writer без блокировок допускает два промаха и две загрузки, если обе JVM успели прочитать отсутствие записи до первой записи. В синхронном пути `DefaultRedisCacheWriter` Spring Data Redis 3.5.0 опциональный locking writer при промахе берёт блокировку региона и перечитывает значение под ней. Если значения всё ещё нет, он выполняет загрузку и запись под этой блокировкой. Это сериализует такие промахи даже по разным ключам региона. Для асинхронного пути и отказов действуют отдельные условия. [Исходник DefaultRedisCacheWriter 3.5.0](https://github.com/spring-projects/spring-data-redis/blob/3.5.0/src/main/java/org/springframework/data/redis/cache/DefaultRedisCacheWriter.java)

Пример координации по одному ключу через Redisson. Все экземпляры должны использовать одинаковый ключ блокировки и общий кэш. Здесь `null` означает промах, а загрузчик возвращает товар или бросает исключение.

```java
Product readProduct(Long id) {
    Product cached = cache.get(id, Product.class);
    if (cached != null) {
        return cached;
    }

    RLock lock = redisson.getLock("cache:products:load:" + id);
    lock.lock();
    try {
        Product loadedByAnother = cache.get(id, Product.class);
        if (loadedByAnother != null) {
            return loadedByAnother;
        }

        Product product = loadFromDb(id);
        cache.put(id, product);
        return product;
    } finally {
        lock.unlock();
    }
}
```

Ожидающий поток перечитывает кэш после захвата блокировки. Вариант рассчитан на прямую запись в общий кэш, видимую другим экземплярам до освобождения блокировки. `lock()` ждёт захвата без заданного в примере дедлайна. Для ограниченного ожидания можно задать `tryLock` и отдельно обработать истечение бюджета. Гарантии блокировки при сбоях зависят от топологии Redis. [Redisson: locks and synchronizers](https://redisson.pro/docs/data-and-services/locks-and-synchronizers/)

---

---

## See also

- [Spring Boot](spring-boot-interview.md) — автоконфигурация, starter-cache
- [Spring Framework](spring-framework-interview.md) — AOP-прокси, механизм работы аннотаций
- [Spring AOP](spring-aop-interview.md) — self-invocation problem, прокси-механизм
- [Redis](../../databases/redis-interview.md) — Redis как провайдер кэша, TTL, persistence
- [Spring Data JPA](spring-data-jpa-interview.md) — кэширование второго уровня Hibernate vs Spring Cache
- [Spring WebFlux](spring-webflux-interview.md) — ограничения Spring Cache в реактивном стеке
- [Performance Testing](../../performance/performance-testing-interview.md) — замер эффективности кэша
- [Caching Performance](../../performance/caching-performance-interview.md) — стратегии кэширования, eviction policies
- [Database Performance](../../performance/database-performance-interview.md) — когда кэш вместо БД
- [Шпаргалка: Spring Cache: Полное руководство по кеши](../../../frameworks/java-frameworks/spring/spring-cache.md) — теория
