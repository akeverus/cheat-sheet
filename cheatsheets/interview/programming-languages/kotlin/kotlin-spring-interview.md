---
title: "Вопросы на собеседовании: Kotlin + Spring"
description: "Kotlin со Spring Boot: kotlin-spring plugin, open-классы, data class vs @Entity, CoroutineCrudRepository, WebFlux с suspend, DSL, extension functions"
tags:
  - interview
  - kotlin
  - kotlin-spring-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Kotlin + Spring"
  - "Kotlin Spring interview"
  - "Kotlin backend interview"
prerequisites:
  - "[[kotlin-spring]]"
next: []
updated: "2026-12-13"
---
# Вопросы на собеседовании: `Kotlin + Spring`

Примеры ориентированы на Kotlin/JVM 2.4.10, Java 17+, Spring Boot 3.5.16 и Spring Framework 6.2.19. Для безопасности используется Spring Security 6.5.11, для корутинных примеров `kotlinx.coroutines` 1.10.2. Вопросы о JPA относятся к Jakarta Persistence и Hibernate ORM 6.6. Отличия других версий указаны там, где они влияют на результат.

Дата последнего обновления: 2026-12-13

## Полезные ссылки

### Официальная документация

- [Spring + Kotlin Docs](https://docs.spring.io/spring-framework/reference/languages/kotlin.html) — официальная документация
- [Baeldung: Kotlin with Spring](https://www.baeldung.com/spring-boot-kotlin) — практическое введение
- [Spring Boot Kotlin Tutorial](https://spring.io/guides/tutorials/spring-boot-kotlin/) — официальный туториал

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

## Q1. За что отвечают плагины kotlin-spring, kotlin-jpa и kotlin-allopen?

```text
Gradle, Kotlin JVM 2.4.10, Spring Boot 3.5.16, Jakarta Persistence.
OrderService: @Service, публичный метод с @Transactional, вызов из другого
бина, нужны class-based proxies. Purchase: @Entity с обязательным name,
Hibernate создаёт экземпляры и использует прокси. Report: только @ReportModel.
Что меняет в этих классах каждый из трёх плагинов?
```

`kotlin-spring` открывает классы и члены, охваченные Spring-пресетом `all-open`. Пресет учитывает метааннотации, поэтому `@Service` подпадает под правило через `@Component`. Подходящий бин получает прокси только при наличии соответствующего механизма, например транзакционного advice.

`kotlin-jpa` создаёт конструктор без параметров для `@Entity`, `@Embeddable` и `@MappedSuperclass`. Начиная с Kotlin **2.3.20** Gradle-плагин также включает `all-open` с JPA-пресетом. На прежней версии для открытия этих типов настраивали `all-open` отдельно.

`kotlin-allopen` принимает свои аннотации. В этом примере он нужен для `@ReportModel`. Если такой задачи нет, достаточно соответствующих пресетов.

```kotlin
// build.gradle.kts
plugins {
    kotlin("jvm") version "2.4.10"
    kotlin("plugin.spring") version "2.4.10"
    kotlin("plugin.jpa") version "2.4.10"
    id("org.springframework.boot") version "3.5.16"
    id("io.spring.dependency-management") version "1.1.7"
}

allOpen {
    annotation("com.example.ReportModel")
}
```

Расширение `allOpen` здесь уже доступно через пресеты. Держите версии Kotlin-плагинов одинаковыми. Для Spring Boot добавьте нужные стартеры и `kotlin-reflect`. Модуль Jackson для Kotlin регистрируется Boot при наличии в classpath.

Boot 3.5 по умолчанию предпочитает class-based AOP. CGLIB не может создать подкласс финального класса или переопределить финальный метод открытого класса. В первом случае создание требуемого прокси падает, во втором такой метод остаётся без advice. При интерфейсном прокси JDK вызов должен идти через прокси по интерфейсу. Отдельно `@Configuration(proxyBeanMethods = true)` требует подкласса для перехвата вызовов `@Bean`-методов. С `proxyBeanMethods = false` регистрация остаётся доступной, а прямой вызов метода выполняется как обычный вызов.

Источники [Spring Boot 3.5, Kotlin](https://docs.spring.io/spring-boot/3.5/reference/features/kotlin.html), [Spring Boot 3.5, AOP](https://docs.spring.io/spring-boot/3.5/reference/features/aop.html), [Spring AOP](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/core/aop/proxying.adoc), [Kotlin 2.3.20, JPA-пресет](https://kotlinlang.org/docs/whatsnew2320.html#improved-jpa-support-in-the-kotlin-plugin-jpa-plugin), [all-open](https://kotlinlang.org/docs/all-open-plugin.html).

## Q2. Чем отличается работа с Dependency Injection в Kotlin?

```text
Spring Framework 6.2.19, обычный bean, единственный конструктор.
Контекст содержит один PriceSource. Service должен работать и в unit-тесте
без Spring, где источник цены возвращает 42. Требуется неизменяемая ссылка.
Как объявить и передать зависимость? Требуется ли @Autowired?
```

Spring выбирает единственный конструктор бина без `@Autowired` начиная с Framework 4.3. В Kotlin параметр `private val` одновременно создаёт свойство без сеттера. Это фиксирует ссылку на зависимость, а изменяемость объекта определяется его собственным контрактом.

```kotlin
import org.springframework.stereotype.Service

fun interface PriceSource {
    fun price(): Int
}

@Service
class PriceService(private val source: PriceSource) {
    fun price(): Int = source.price()
}

fun main() {
    check(PriceService(PriceSource { 42 }).price() == 42)
}
```

В контейнере тот же класс получит зарегистрированный `PriceSource`. При нескольких кандидатах понадобятся, например, `@Qualifier` или `@Primary`. Инъекция через `@Autowired private lateinit var source: PriceSource` тоже работает под управлением Spring, но экземпляр, созданный в тесте вручную, должен отдельно получить значение до первого обращения. Иначе Kotlin бросит `UninitializedPropertyAccessException`.

[Spring Framework 6.2, выбор конструктора](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/core/beans/annotation-config/autowired.adoc).

## Q3. Почему `data class` не подходит для JPA @Entity?

```text
Kotlin JVM 2.4.10. JPA-плагины уже настроены. Все свойства ниже входят
в первичный конструктор, equals/hashCode/copy сгенерированы компилятором.

@Entity
data class Purchase(@Id @GeneratedValue var id: Long?, var units: Int)

Новый Purchase(null, 1) добавили в HashSet. После persist и flush
в id записано 7L. Какие проблемы возникают при поиске объекта
в наборе и при редактировании экземпляра purchase.copy()?
```

JPA идентифицирует запись по типу сущности и первичному ключу. Это правило persistence context, а `equals`/`hashCode` самого Kotlin-объекта определяет класс. У указанного `data class` участвуют все свойства первичного конструктора, включая изменяемый `id` и `units`.

```kotlin
// Сокращённая модель для проверки поведения коллекции без базы.
data class Purchase(var id: Long?, var units: Int)

fun main() {
    val purchase = Purchase(null, 1)
    val set = hashSetOf(purchase)
    val before = purchase.hashCode()
    purchase.id = 7L
    println(listOf(before, purchase.hashCode(), purchase in set))
    val copy = purchase.copy(units = 2)
    println(listOf(purchase == copy, purchase.units, copy.units))
}
// [1, 218, false]
// [false, 1, 2]
```

`copy()` создаёт новый объект с поверхностным копированием. Hibernate не начинает автоматически отслеживать его даже при том же `id`. Если в первичном конструкторе сущности есть изменяемая коллекция, исходный экземпляр и копия могут делить одну ссылку. Ассоциации в сгенерированных `toString`, `equals` и `hashCode` также могут вызвать чтение ленивых данных.

Обычный класс позволяет выбрать семантику под модель. Внутри одного persistence context часто достаточно ссылочного равенства. Для сравнения между контекстами полезен стабильный уникальный бизнес-ключ. Если сравнение основано на сгенерированном `id`, две разные сущности без присвоенного ID не должны считаться равными, хеш должен быть стабилен до и после сохранения, а сравнение должно учитывать прокси. Прямой `javaClass` у прокси может отличаться. `Hibernate.getClass(proxy)` способен инициализировать прокси, поэтому эту операцию тоже нужно учитывать в реализации.

У Hibernate 6.6 обычный прокси сущности строится подклассом. Финальный класс мешает такому прокси. Это отдельная проблема от равенства. Эффект на конкретную связь зависит от отображения и наличия bytecode enhancement. Коллекции Hibernate может оборачивать отдельно. Для JPA-конфигурации Kotlin 2.3.20+ открытие по пресету описано в Q1.

[Hibernate ORM 6.6, равенство и прокси](https://docs.hibernate.org/orm/6.6/userguide/html_single/#entity-pojo-equalshashcode).

## Q4. Как работает Kotlin с конструктором @Entity?

```text
Kotlin JVM 2.4.10, Jakarta Persistence. Сравните JVM-конструкторы
двух сущностей из отдельных сборок. У Customer включён kotlin-jpa.
У Contact плагин выключен. Проверки: вызов из Kotlin, вызов из Java
и Class.getDeclaredConstructor().newInstance().

@Entity class Customer(@Id var id: Long, var name: String)
@Entity class Contact(@Id var id: Long = 0, var name: String = "")
```

JPA требует публичный или защищённый конструктор без аргументов. При чтении Hibernate может создать им экземпляр сущности, а затем заполнить её состояние согласно настройке доступа.

У `Customer` с Kotlin 2.4.10 плагин добавляет публичный JVM-конструктор с `@Deprecated(level = HIDDEN)`. Он доступен через рефлексию. `Customer()` скрыт для исходного Kotlin-кода, а `new Customer()` в Java компилируется с предупреждением об устаревании при `-Xlint:deprecation`. Для более старых версий встречается синтетический конструктор, скрытый и от обычного Java-вызова. Не переносите вывод о видимости между версиями без проверки байткода.

У `Contact` все параметры имеют значения по умолчанию, поэтому Kotlin/JVM генерирует обычный конструктор без аргументов и без плагина. `Contact()` и `new Contact()` доступны, а при создании выполняется обычная цепочка инициализации.

```kotlin
val type = Customer::class.java
check(type.declaredConstructors.any { it.parameterCount == 0 })
val hydratedLater = type.getDeclaredConstructor().newInstance()
```

Сгенерированный плагином конструктор по умолчанию пропускает инициализаторы экземпляра. Для `noArg` есть настройка `invokeInitializers`. Не обращайтесь к непрочитанным из БД non-null полям в момент выделения объекта. Конструктор также не решает вопрос с финальными классами и прокси. См. Q1 для версии JPA-пресета.

[Jakarta Persistence 3.1, класс сущности](https://jakarta.ee/specifications/persistence/3.1/jakarta-persistence-spec-3.1#the-entity-class), [Kotlin no-arg](https://kotlinlang.org/docs/no-arg-plugin.html), [конструкторы Kotlin](https://kotlinlang.org/docs/classes.html#constructors).

## Q5. Как использовать Kotlin Coroutines с Spring WebFlux?

```text
Spring WebFlux 6.2.19. В classpath есть kotlin-reflect и корутинный мост
к Reactor. Реактивный драйвер даёт Mono<Order> для GET /orders/{id}
и Flux<Order> для GET /orders/events. Первый Mono может завершиться пустым.
Клиенту нужен 404 при отсутствии заказа и SSE для событий по мере появления.
Какие сигнатуры и преобразования нужны на границе сервиса и контроллера?
```

Для одного значения подходит `suspend fun` с типом `Order?` или `Order` в зависимости от контракта. Для последовательности используйте `fun(): Flow<Order>`. Spring адаптирует эти сигнатуры на границе WebFlux. При вызове реактивного драйвера используйте `awaitSingleOrNull()` для допускающего пустой результат `Mono`, `awaitSingle()` при обязательном значении и `asFlow()` для многоэлементного publisher.

```kotlin
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.springframework.http.MediaType.TEXT_EVENT_STREAM_VALUE
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

data class Order(val id: String)

interface OrderSource {
    fun find(id: String): Mono<Order>
    fun events(): Flux<Order>
}

@RestController
@RequestMapping("/orders")
class OrderController(private val source: OrderSource) {
    @GetMapping("/{id}")
    suspend fun find(@PathVariable("id") id: String): ResponseEntity<Order> =
        source.find(id).awaitSingleOrNull()?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()

    @GetMapping("/events", produces = [TEXT_EVENT_STREAM_VALUE])
    fun events(): Flow<Order> = source.events().asFlow()
}
```

При пустом `Mono` первый маршрут отвечает 404, при `Order("42")` выдаёт 200 и JSON заказа. SSE подписывается на последовательность без сборки её в список. Клиент может получать события до завершения потока. Nullable-тип сам по себе не задаёт HTTP 404. Приостановка на реактивном I/O освобождает поток, а `Thread.sleep`, JDBC и другие блокирующие вызовы сохраняют блокирующую семантику даже внутри `suspend`.

[Spring Framework 6.2, корутины](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/languages/kotlin/coroutines.adoc), [Kotlin WebFlux](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/languages/kotlin/web.adoc).

## Q6. Что такое CoroutineCrudRepository?

```text
Spring Data Relational 3.5, R2DBC и корутинные зависимости подключены.
В orders есть записи 1 и 2, статус обеих PAID. Записи 99 нет.
Нужно получить один заказ по ключу, сохранить заказ и прочитать
все оплаченные заказы по порядку. Сопоставьте API с этим контрактом.
Что изменится, если вместо R2DBC подключить только JPA или Redis?
```

`CoroutineCrudRepository` предоставляет корутинные сигнатуры поверх реактивного хранилища. Например, `findById(id)` возвращает `T?` из `suspend`-функции, `save(entity)` возвращает сохранённый `T`, `count()` даёт `Long`, а `findAll()` возвращает `Flow<T>`.

```kotlin
import java.math.BigDecimal
import kotlinx.coroutines.flow.Flow
import org.springframework.data.annotation.Id
import org.springframework.data.r2dbc.repository.Query
import org.springframework.data.relational.core.mapping.Table
import org.springframework.data.repository.kotlin.CoroutineCrudRepository

@Table("orders")
data class Order(@Id val id: Long?, val status: String, val total: BigDecimal)

interface OrderRepository : CoroutineCrudRepository<Order, Long> {
    fun findByStatusOrderById(status: String): Flow<Order>

    @Query("SELECT id, status, total FROM orders WHERE total > :min ORDER BY id")
    fun findHighValueOrders(min: BigDecimal): Flow<Order>

    suspend fun countByStatus(status: String): Long
}
```

В указанной базе `findById(99L)` даёт `null`. При сборе `findByStatusOrderById("PAID")` приходят заказы 1 и 2. Если производный запрос с одиночным результатом может найти несколько строк, нужно либо задать уникальность, либо выбрать многозначную сигнатуру.

Поддержка зависит от Spring Data модуля и его реактивного репозитория. Такой API есть у R2DBC, Reactive MongoDB и Reactive Cassandra. JPA и Spring Data JDBC остаются блокирующими. Spring Data Redis 3.5 предоставляет `ReactiveRedisTemplate`, а Redis repositories работают по отдельному синхронному контракту. Проверьте зависимости на `kotlinx-coroutines-core`, `reactive` и `reactor`.

[Spring Data Relational 3.5](https://docs.spring.io/spring-data/relational/reference/3.5/kotlin/coroutines.html), [Redis 3.5, repositories](https://docs.spring.io/spring-data/redis/reference/3.5/repositories.html), [реактивный Redis template](https://docs.spring.io/spring-data/redis/reference/3.5/redis/template.html).

## Q7. Как тестировать Kotlin Spring приложения?

```text
Spring Test 6.2.19, JUnit Jupiter. Два независимых теста. Первый
использует @SpringBootTest, OrderService есть в контексте. Режим
автосвязывания тестового конструктора по умолчанию, иных резолверов нет.
Во втором тесте мок на Mockito и suspend-вызов с delay(1000).
Задержка выполняется на диспетчере теста. Как настроить оба теста?
```

Используйте обычные средства Spring Test. `@SpringBootTest` загружает приложение, `@WebMvcTest` ограничивает контекст MVC-слоем, а `@WebFluxTest` служит срезом для WebFlux. Для тестового конструктора в JUnit Jupiter укажите `@Autowired constructor`, `@TestConstructor(autowireMode = ALL)` или задайте общий режим `spring.test.constructor.autowire.mode=all`. Правило единственного конструктора бина на тестовый класс не переносится.

```kotlin
@SpringBootTest
class OrderServiceTest @Autowired constructor(private val service: OrderService) {
    @Test
    fun `reads existing order`() {
        // Тестовая база содержит заказ 1.
        assertEquals(1L, service.getRequired(1L).id)
    }
}
```

Отдельный unit-тест может вообще не поднимать контекст. `mockito-kotlin` оборачивает Mockito, в том числе помогает с матчерами для non-null параметров. `runTest` виртуально продвигает `delay` на диспетчерах, использующих его планировщик.

```kotlin
import kotlin.test.assertEquals
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

fun interface PriceSource {
    fun price(id: String): Int
}

class PriceService(private val source: PriceSource) {
    suspend fun fetch(id: String): Int {
        delay(1000)
        return source.price(id)
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class PriceTest {
    @Test
    fun `fetches price`() = runTest {
        val source = mock<PriceSource>()
        whenever(source.price("1")).thenReturn(42)
        assertEquals(42, PriceService(source).fetch("1"))
        assertEquals(1000L, currentTime)
    }
}
```

Имя в обратных кавычках факультативно. При переключении на обычный `Dispatchers.IO` или `Dispatchers.Default` задержка вне тестового планировщика может идти по реальному времени. Для управляемого теста можно передать диспетчер в сервис.

[Spring Test 6.2, конструкторы JUnit](https://docs.spring.io/spring-framework/docs/6.2.x/javadoc-api/org/springframework/test/context/TestConstructor.html), [runTest](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-test/kotlinx.coroutines.test/run-test.html), [Mockito-Kotlin](https://github.com/mockito/mockito-kotlin).

## Q8. Как работает null-safety в Kotlin + Spring?

```text
Kotlin/JVM 2.4.10, обычные runtime-проверки компилятора. Java-метод
User unknown(String id) не размечен и фактически возвращает null.
JpaRepository<User, Long>.findById(99L) возвращает Optional.empty().
Оцените три независимые строки и укажите, где требуется проверка.

val a: User = javaService.unknown("99")
val b: User? = javaService.unknown("99")
val c: User? = repo.findById(99L).orElse(null)
```

Kotlin различает `User` и `User?`. Неразмеченный Java-результат имеет гибкий платформенный тип, который IDE показывает как `User!`. Компилятор разрешит обе формы присваивания. В первом случае включённая runtime-проверка бросит `NullPointerException` при присваивании. Во втором случае получится `null`. Для `b` дальше понадобятся, например, `?.`, `?:` или проверка с последующим smart cast.

В третьей строке `Optional.empty().orElse(null)` тоже даёт `null`. Для обязательного результата можно использовать `orElseThrow { UserNotFoundException(id) }`, чтобы явно отразить доменный контракт. Вызов `orElseThrow()` без аргумента бросает `NoSuchElementException`.

```java
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

interface JavaService {
    @Nullable User findUser(String id);
    @NotNull User getUser(String id);
    User unknown(String id);
}
```

В Spring Framework 6.2 собственные nullability-аннотации основаны на JSR-305. Для строгого применения этого контракта задают `-Xjsr305=strict`. Неразмеченный код этим флагом автоматически не размечается. Для Spring Framework 7 применяется JSpecify, режим которого Kotlin настраивает отдельно. У JVM-проверок бывают и другие точки срабатывания, например передача платформенного значения в Kotlin-функцию с non-null параметром.

[Spring Framework 6.2, null-safety](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/languages/kotlin/null-safety.adoc), [Spring Framework 7, JSpecify](https://docs.spring.io/spring-framework/reference/7.0/core/null-safety.html), [Kotlin, платформенные типы](https://kotlinlang.org/docs/java-interop.html#null-safety-and-platform-types).

## Q9. Как использовать Kotlin DSL для конфигурации Spring?

```text
Spring Boot 3.5.16, WebFlux, Framework 6.2.19. OrderLookup нужен при любом
профиле, DevProbe только при dev. Бины регистрируются программно.
Готовый обработчик GET /orders/{id} имеет тип
suspend (ServerRequest) -> ServerResponse. По контракту регистрации
нужно передать его в GET напрямую, с исходной сигнатурой, без обёртки
в Mono на стороне приложения. Где подключить регистрацию бинов и маршрут?
```

В Framework 6.2 `beans { }` создаёт `ApplicationContextInitializer<GenericApplicationContext>`. Boot принимает его через `addInitializers` до `refresh`. Регистрация позволяет использовать фабрики, `ref<T>()` и проверки профиля. `coRouter { }` строит `RouterFunction<ServerResponse>` WebFlux, которую можно зарегистрировать через `@Bean`.

```kotlin
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.support.beans
import org.springframework.web.reactive.function.server.ServerRequest
import org.springframework.web.reactive.function.server.ServerResponse
import org.springframework.web.reactive.function.server.bodyValueAndAwait
import org.springframework.web.reactive.function.server.buildAndAwait
import org.springframework.web.reactive.function.server.coRouter

class DevProbe
class OrderLookup {
    suspend fun find(id: String): String? = "order-42".takeIf { id == "42" }
}

val appBeans = beans {
    bean<OrderLookup>()
    profile("dev") {
        bean<DevProbe>()
    }
}

@SpringBootApplication(proxyBeanMethods = false)
class Application

@Configuration(proxyBeanMethods = false)
class Routes {
    @Bean
    fun orders(lookup: OrderLookup) = coRouter {
        "/orders".nest {
            GET("/{id}", OrderHandler(lookup)::handle)
        }
        // Общий filter можно объявить здесь для всех маршрутов этой группы.
    }
}

class OrderHandler(private val lookup: OrderLookup) {
    suspend fun handle(request: ServerRequest): ServerResponse {
        val order = lookup.find(request.pathVariable("id"))
        return if (order == null) ServerResponse.notFound().buildAndAwait()
        else ServerResponse.ok().bodyValueAndAwait(order)
    }
}

fun main(args: Array<String>) {
    runApplication<Application>(*args) {
        addInitializers(appBeans)
    }
}
```

`GET /orders/42` отвечает 200 с телом `order-42`, `GET /orders/99` отвечает 404. Профиль влияет только на `DevProbe`. В фабрике вроде `bean { OrderHandler(ref<OrderLookup>()) }` вызов `ref` разрешает ссылку на бин по типу. При нескольких кандидатах нужно уточнять выбор. Типы проверяются компилятором, а отсутствие бина или пересечение HTTP-маршрутов выявляются при запуске или запросах.

Такой контракт нужен, когда код регистрации принимает уже готовые
корутинные обработчики и оставляет адаптацию к Reactor инфраструктуре
WebFlux. Если разрешить приложению явную адаптацию, можно оставить бины
и обработчик прежними и заменить только фабрику маршрута. Такой вариант
даёт те же 200 и 404. Обычный DSL принимает обработчик с результатом
`Mono<ServerResponse>`, поэтому здесь между `GET` и `handle` есть `mono`.

```kotlin
import kotlinx.coroutines.reactor.mono
import org.springframework.web.reactive.function.server.router

fun adaptedOrders(lookup: OrderLookup) = router {
    val handler = OrderHandler(lookup)
    GET("/orders/{id}") { request -> mono { handler.handle(request) } }
}
```

[Spring Framework 6.2, Bean Definition DSL](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/languages/kotlin/bean-definition-dsl.adoc), [маршрутизация WebFlux на Kotlin](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/languages/kotlin/web.adoc).

## Q10. Как разместить Bean Validation ограничения на свойствах data class DTO в Kotlin?

```text
Spring MVC 6.2.19. Провайдер Jakarta Validation подключён. POST /users
принимает @Valid @RequestBody, отдельной проверки конструктора нет.
JSON {"name":""} успешно преобразован в DTO. Сравните Kotlin 2.4.10
по умолчанию и тот же компилятор с -Xannotation-default-target=first-only.

data class Request(@NotBlank val name: String)

Как предсказуемо разместить ограничение для проверки свойства?
```

Задайте цель явно. `@field:NotBlank` проверяет backing field, `@get:NotBlank` проверяет свойство через getter. Для одного ограничения достаточно выбрать один из этих вариантов. `@param:NotBlank` адресует параметр конструктора и относится к executable validation, которая в условии отдельно не запускается.

```kotlin
import jakarta.validation.Valid
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.springframework.web.bind.annotation.*

data class CreateUserRequest(
    @field:NotBlank
    @field:Size(min = 3, max = 50)
    val name: String,
    @field:Email val email: String,
    @field:Min(18) val age: Int
)

@RestController
class UserController {
    @PostMapping("/users")
    fun create(@Valid @RequestBody request: CreateUserRequest): String = request.name
}
```

При пустом имени валидатор возвращает нарушения, а MVC отвечает 400 до вызова `create`. Успешная десериализация важна для сравнения. Отсутствие обязательного параметра или повреждённый JSON может остановить запрос ещё при чтении тела.

В Kotlin **2.4** прежнее правило первой подходящей цели заменено на распространение аннотации на `param` и `property`, если они допустимы, либо на `param` и `field`, если `property` неприменима, а `field` допустима. У Jakarta `@NotBlank` есть цель для параметра и поля. В показанном DTO версия 2.4.10 по умолчанию кладёт аннотацию на оба, поэтому проверка поля сработает и без префикса. В режиме `first-only` она остаётся на параметре. В Kotlin 2.2 новый режим можно было включить флагом `-Xannotation-default-target=param-property`. Явная цель сохраняет поведение в обоих режимах.

`@Valid` каскадирует проверку свойств DTO. Ограничение на отдельный параметр контроллера, например `@Min(1)` на ID маршрута, относится к method validation. В MVC 6.2 для встроенной проверки методов класса не требуется `@Validated`, которое выбирает отдельный прокси-механизм.

[Kotlin 2.4, изменение умолчания](https://kotlinlang.org/docs/compatibility-guide-24.html), [Spring MVC 6.2, валидация](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/webmvc/mvc-controller/ann-validation.adoc).

## Q11. Как обрабатывать исключения в Kotlin Spring приложении?

```text
Spring MVC 6.2.19, два @RestController, провайдер Jakarta Validation
подключён. При GET /users/99 сервис бросает UserNotFoundException
с message == null. При POST /users тело {"name":""} успешно прочитано
в DTO, но нарушает ограничение имени. Используется @Valid @RequestBody,
без BindingResult и ограничений на других параметрах.
Для GET нужен 404, для POST 400. Формат ошибок общий.
MVC должен сам выбрать отдельный метод для каждого типа исключения
по объявленным типам. В обработчиках нет ручного ветвления по типу,
в контроллерах нет try/catch.
```

Вынесите общий формат ответа в `@RestControllerAdvice`, а обработчики разделите по типу. При `message == null` используйте сообщение по умолчанию. Оператор `?:` сохраняет пустую строку. Для ошибок DTO можно сохранить несколько нарушений одного поля через `groupBy`.

```kotlin
import java.time.Instant
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

class UserNotFoundException(message: String? = null) : RuntimeException(message)

data class ErrorResponse(
    val code: String,
    val message: String,
    val details: Map<String, List<String>> = emptyMap(),
    val timestamp: Instant = Instant.now()
)

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException::class)
    fun notFound(ex: UserNotFoundException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(404).body(
            ErrorResponse("USER_NOT_FOUND", ex.message ?: "User not found")
        )

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun validation(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val fields = ex.bindingResult.fieldErrors.groupBy(
            { it.field },
            { it.defaultMessage ?: "Invalid value" }
        )
        return ResponseEntity.badRequest().body(
            ErrorResponse("VALIDATION_FAILED", "Invalid input", fields)
        )
    }
}
```

Для заданного GET тело содержит `USER_NOT_FOUND` и запасное сообщение. Для POST с пустым именем ответ содержит `VALIDATION_FAILED` и список сообщений в `details.name`. Отдельно решите, нужно ли возвращать ошибки уровня объекта из `globalErrors`. Ошибка чтения JSON и ошибка проверки аргумента различаются. Для сопоставимого DTO в WebFlux 6.2 используется `WebExchangeBindException`, а валидация параметров метода может дать `HandlerMethodValidationException`.

[Spring MVC 6.2, обработчики исключений](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/webmvc/mvc-controller/ann-exceptionhandler.adoc), [Spring WebFlux 6.2, валидация](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/webflux/controller/ann-validation.adoc).

## Q12. Что такое extension functions в контексте Spring?

```text
В одном Kotlin-файле видны два расширения.
ServerHttpRequest наследует HttpRequest. У самих типов нет метода kind().

fun HttpRequest.kind() = "http"
fun ServerHttpRequest.kind() = "server"

fun describe(request: ServerHttpRequest): List<String> {
    val base: HttpRequest = request
    return listOf(base.kind(), request.kind())
}

Какой результат получим для одного экземпляра запроса и почему?
```

Расширение выбирается по статическому типу выражения в точке вызова, включая уточнение типа через smart cast. Здесь `describe(...)` вернёт `["http", "server"]`, хотя обе ссылки указывают на один объект. Функция верхнего уровня представлена на JVM статическим методом с получателем в первом параметре. Если у самого типа есть подходящий метод с такой же сигнатурой, при вызове приоритет у члена типа.

```kotlin
import java.util.Optional
import org.slf4j.LoggerFactory
import reactor.core.publisher.Mono

private val log = LoggerFactory.getLogger("order-adapters")

fun <T : Any> Optional<T>.toKotlinNullable(): T? = orElse(null)

fun <T : Any> Mono<T>.logOnError(tag: String): Mono<T> =
    doOnError { log.error("[$tag]", it) }
```

Первый адаптер разворачивает `Optional.empty()` в `null`. Второй добавляет лог при ошибке подписки и передаёт ошибку дальше. Внешнее расширение не получает доступа к `private`. Объявление внутри класса пользуется обычными правами своего лексического контекста. Для текущего аутентифицированного пользователя опирайтесь на Spring Security. Наличие заголовка `Authorization` само по себе не подтверждает личность.

[Kotlin, extensions](https://kotlinlang.org/docs/extensions.html), [Spring Framework 6.2, расширения Kotlin](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/languages/kotlin/extensions.adoc).

## Q13. Как интегрировать Kotlin с Spring Security?

```text
Spring Security 6.5.11, два отдельных приложения: MVC и WebFlux.
Оба являются JWT resource server со стандартным JWT-конвертером
и настроенными декодерами. GET /api/me требует аутентификации.
Контроллеру нужен Jwt principal. В WebFlux suspend-контроллер напрямую
вызывает suspend-сервис в корутине этого запроса. Мост к Reactor
подключён. Сервису нужна та же Authentication после приостановки.
В обеих фабриках команды согласовали единый стиль конфигурации.
Правила задаются через Kotlin extension-оператор `http { … }` для
соответствующего стека. Укажите типы цепочек, как их получить при таком
вызове и откуда взять principal и контекст в каждом приложении.
```

В Spring Security 6.5.11 операторы `invoke` импортируются из разных пакетов. В MVC вызов `http { ... }` возвращает `Unit` и настраивает `HttpSecurity`. Затем `http.build()` строит `SecurityFilterChain`. В WebFlux вызов `http { ... }` настраивает `ServerHttpSecurity`, сам строит цепочку и возвращает `SecurityWebFilterChain`. Верните это значение из фабрики. Если после оператора вызвать `http.build()` на том же реактивном builder, создание бина завершится ошибкой `This has already been built`.

```kotlin
// MVC, отдельное приложение
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.web.invoke
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.web.SecurityFilterChain
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@Configuration(proxyBeanMethods = false)
@EnableWebSecurity
class ServletSecurity {
    @Bean
    fun chain(http: HttpSecurity): SecurityFilterChain {
        http {
            authorizeHttpRequests {
                authorize("/api/public/**", permitAll)
                authorize("/api/admin/**", hasRole("ADMIN"))
                authorize(anyRequest, authenticated)
            }
            oauth2ResourceServer { jwt { } }
        }
        return http.build()
    }
}

@RestController
class ServletMeController {
    @GetMapping("/api/me")
    fun me(@AuthenticationPrincipal jwt: Jwt): String = jwt.subject
}
```

```kotlin
// WebFlux, отдельное приложение
import kotlinx.coroutines.delay
import kotlinx.coroutines.reactor.awaitSingle
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity
import org.springframework.security.config.web.server.ServerHttpSecurity
import org.springframework.security.config.web.server.invoke
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.context.ReactiveSecurityContextHolder
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.security.web.server.SecurityWebFilterChain
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@Configuration(proxyBeanMethods = false)
@EnableWebFluxSecurity
class ReactiveSecurity {
    @Bean
    fun chain(http: ServerHttpSecurity): SecurityWebFilterChain =
        http {
            authorizeExchange {
                authorize("/api/public/**", permitAll)
                authorize("/api/admin/**", hasRole("ADMIN"))
                authorize(anyExchange, authenticated)
            }
            oauth2ResourceServer { jwt { } }
        }
}

@Service
class CurrentUserService {
    suspend fun authenticatedName(): String {
        delay(10)
        return ReactiveSecurityContextHolder.getContext().awaitSingle().authentication.name
    }
}

@RestController
class ReactiveMeController(private val currentUser: CurrentUserService) {
    @GetMapping("/api/me")
    suspend fun me(@AuthenticationPrincipal jwt: Jwt): String =
        "${jwt.subject}:${currentUser.authenticatedName()}"
}
```

В обоих приложениях запрос без токена к `GET /api/me` получает 401. С действительным JWT, у которого `sub = "u-42"`, MVC возвращает `u-42`, а WebFlux возвращает `u-42:u-42`. Первое значение в ответе WebFlux получено из аргумента контроллера, второе из `Authentication` после `delay`. При стандартном JWT-конвертере principal имеет тип `Jwt`, а `authentication.name` берётся из `sub`. Для ролей из произвольного claim, например для `ROLE_ADMIN`, нужно настроить преобразование authorities.

В синхронном MVC стандартный `SecurityContextHolder` хранит контекст в `ThreadLocal`. Доступ к его значению после смены потока требует отдельного переноса. В WebFlux `ReactiveSecurityContextHolder` читает Reactor Context подписки. Адаптер `kotlinx-coroutines-reactor` делает его доступным в корутине запроса и передаёт при подписке из `awaitSingle()`. Обычная приостановка сохраняет контекст корутины независимо от потока возобновления. Это относится к связанному с запросом вызову сервиса. На публичном маршруте контекст может отсутствовать или содержать анонимную аутентификацию. `awaitSingleOrNull()` позволяет обработать отсутствие контекста, а тип principal проверяется отдельно. Чтение bearer-токена, аутентификация и авторизация остаются обязанностью цепочки безопасности.

При другом соглашении фабрику WebFlux можно написать через методы
`ServerHttpSecurity`. Те же правила применяются к прежнему builder, после
чего фабрика собирает его один раз. Если заменить только фабричный метод в
`ReactiveSecurity`, проверки `/api/me` дадут те же результаты.

```kotlin
@Bean
fun chain(http: ServerHttpSecurity): SecurityWebFilterChain {
    http.authorizeExchange { exchanges ->
        exchanges.pathMatchers("/api/public/**").permitAll()
            .pathMatchers("/api/admin/**").hasRole("ADMIN")
            .anyExchange().authenticated()
    }
    http.oauth2ResourceServer { resource -> resource.jwt { } }
    return http.build()
}
```

[Spring Security 6.5, Servlet Kotlin DSL](https://docs.spring.io/spring-security/reference/6.5/servlet/configuration/kotlin.html), [WebFlux Security](https://docs.spring.io/spring-security/reference/6.5/reactive/configuration/webflux.html), [JWT в WebFlux](https://docs.spring.io/spring-security/reference/6.5/reactive/oauth2/resource-server/jwt.html), [Spring Framework 6.2.19, корутины](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/languages/kotlin/coroutines.adoc).

## Q14. Какие типичные ошибки при использовании Kotlin + Spring?

```text
Два независимых случая. В MVC findById(99L) из JpaRepository
вернул Optional.empty(), код вызывает .get(). В WebFlux обычный
non-suspend обработчик выполняется на event loop Reactor Netty,
без переноса на рабочий пул. Он вызывает runBlocking { delay(300) },
и второй запрос ждёт тот же поток. Что наблюдается и что менять?
```

Вызов `Optional.get()` для пустого результата бросает `NoSuchElementException`. Работайте с `orElse(null)` и nullable-контрактом или бросайте доменное исключение через `orElseThrow { ... }`. Это позволяет, например, вернуть 404 через обработчик из Q11.

`runBlocking` блокирует вызывающий поток до завершения своей корутины. Если он вызван на event loop, поток недоступен другим запросам на этом loop около 300 мс в сценарии, а после завершения снова продолжает работу. В WebFlux при неблокирующей операции используйте `suspend`-обработчик и корутинный API напрямую.

```kotlin
@GetMapping("/slow")
suspend fun slow(): String {
    delay(300)
    return "ready"
}
```

Поток свободен во время `delay`, хотя HTTP-клиент всё ещё ждёт ответ. Если операция сама блокирует, например JDBC, `suspend`-сигнатура её не меняет. Такой вызов выделяют в подходящий рабочий пул с ограничением нагрузки либо переходят на реактивный драйвер.

Другие распространённые ошибки из этой темы:

- Финальный класс там, где требуется class-based proxy (Q1).
- Изменяемый хеш сущности после установки идентификатора (Q3).
- Платформенное Java-значение, присвоенное non-null переменной (Q8).
- Проверка поля DTO с аннотацией, оказавшейся только на параметре конструктора (Q10).
- Обращение к `lateinit` до внедрения зависимости (Q2).

[Java SE 17, Optional.get](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Optional.html#get()), [runBlocking](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/run-blocking.html), [Spring Framework 6.2, модель WebFlux](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/web/webflux/new-framework.adoc).

## Q15. Можно ли начать WebFlux-проект на Kotlin и переводить существующий Java-код постепенно?

```text
Java 17, Kotlin/JVM 2.4.10, Spring Boot 3.5.16/WebFlux.
Существующий Java API: OrderLookup.find(String id): Mono<Order>.
Его вызывают другие Java-модули. Новый HTTP-обработчик хотят писать
на Kotlin с suspend и Flow. Старый клиент должен продолжить сборку
без изменений, а миграция идти по одному компоненту. Как провести границу?
```

Оставьте `OrderLookup` Java-совместимым контрактом. Новый Kotlin-код вызывает его напрямую. Контроллер WebFlux может приостанавливаться на `awaitSingleOrNull()` и возвращать `Flow` для последовательности. Старый Java API при этом продолжает работать, а реализацию интерфейса можно заменить Kotlin-классом без смены сигнатур.

```java
import reactor.core.publisher.Mono;

public interface OrderLookup {
    Mono<Order> find(String id);
}
```

```kotlin
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
class OrderEndpoint(private val lookup: OrderLookup) {
    @GetMapping("/orders/{id}")
    suspend fun find(@PathVariable("id") id: String): ResponseEntity<Order> =
        lookup.find(id).awaitSingleOrNull()?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()
}
```

Если Java-реализация вернула пустой `Mono`, новый HTTP-обработчик отвечает 404, а прямой вызов Java-клиента по-прежнему получает пустой `Mono`. Для обратной границы обычные публичные Kotlin-методы доступны Java. `@JvmStatic` добавляет статическую точку входа у `object` или `companion object`, `@JvmOverloads` генерирует перегрузки для подходящих аргументов со значениями по умолчанию, `@JvmName` меняет JVM-имя. Каждая аннотация нужна только при соответствующем контракте.

У `suspend`-метода JVM-сигнатура содержит `Continuation`. Для обычного Java-вызова удобнее фасад с `Mono` или `CompletionStage`. Для Kotlin-функции с `reified` предоставьте отдельный API с явным токеном типа, если операция нужна Java. На границах проверяйте nullability, совместимость сигнатур и тесты обоих языков. `data class` для DTO и DSL можно вводить отдельно от изменений persistence и AOP.

[Kotlin, вызовы из Java](https://kotlinlang.org/docs/java-to-kotlin-interop.html), [спецификация Kotlin, CPS](https://kotlinlang.org/spec/asynchronous-programming-with-coroutines.html#continuation-passing-style), [Spring Framework 6.2, корутины](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/languages/kotlin/coroutines.adoc).

## See also

- [Kotlin](kotlin-interview.md) — основы языка, null safety, data classes
- [Kotlin Coroutines](kotlin-coroutines-interview.md) — suspend функции, CoroutineScope
- [Kotlin Flow](kotlin-flow-interview.md) — реактивные потоки, StateFlow/SharedFlow
- [Spring Boot](../../frameworks/spring/spring-boot-interview.md) — auto-configuration, Spring Boot Starter
- [Spring WebFlux](../../frameworks/spring/spring-webflux-interview.md) — реактивный стек с Kotlin Coroutines
- [Spring R2DBC](../../frameworks/spring/spring-r2dbc-interview.md) — CoroutineCrudRepository
- [Spring Security](../../frameworks/spring/spring-security-interview.md) — интеграция с Kotlin
- [Spring Data JPA](../../frameworks/spring/spring-data-jpa-interview.md) — data class vs @Entity проблема
- [Kotlin DSL](kotlin-dsl-interview.md) — Router Functions, Bean DSL
- [Kotlin/Java Interop](kotlin-interop-java-interview.md) — миграция с Java на Kotlin
