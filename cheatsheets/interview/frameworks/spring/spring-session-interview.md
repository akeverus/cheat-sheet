---
title: "Вопросы на собеседовании: Spring Session"
description: "Spring Session для внешнего хранения HTTP-сессий: Redis/JDBC/MongoDB store, sticky sessions, кластеризация, интеграция со Spring Security, события"
tags:
  - interview
  - spring
  - spring-session-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Session"
  - "Spring Session interview"
  - "Spring Session собеседование"
prerequisites:
  - "[[spring-session]]"
next: []
updated: 2026-05-31
---
# Вопросы на собеседовании: `Spring Session`

Spring Session позволяет нескольким экземплярам приложения читать и сохранять сессии через общий репозиторий. При совместимой конфигурации это убирает требование sticky sessions. Доступность и репликацию самого хранилища настраивают отдельно.

Дата последнего обновления: 2026-05-14

## Полезные ссылки

### Официальная документация

- [Spring Session Docs](https://docs.spring.io/spring-session/reference/) — официальная документация
- [Baeldung: Spring Session](https://www.baeldung.com/spring-session) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

## Q1. Что такое Spring Session и какую проблему он решает?

**Spring Session** — абстракция управления HTTP-сессиями, которая отделяет хранилище сессии от контейнера сервлетов (Tomcat/Jetty) и выносит её во внешнее хранилище.

**Какую проблему решает.** По умолчанию HTTP-сессия живёт в памяти Tomcat — то есть привязана к одному конкретному узлу. В кластере из N узлов запрос пользователя через балансировщик может попасть на другой сервер, где этой сессии нет, и пользователь её «теряет» (например, его разлогинивает). Исторические обходные пути — sticky sessions (балансировщик закрепляет клиента за узлом) или Tomcat Session Replication (узлы реплицируют сессии между собой) — либо ограничивают балансировку, либо плохо масштабируются.

**Как решает.** Spring Session перехватывает работу с сессией и хранит её во внешнем сторе (Redis, JDBC, MongoDB), общем для всех узлов. Узлы читают уже сохранённую сессию по общему ID. Например, A записал в Redis атрибут `cartId=42`. Когда следующий запрос с той же cookie поступит на B, он получит `42` при доступном Redis и совместимой конфигурации. Серверное состояние остаётся в хранилище.

```java
// Подключение
@EnableRedisIndexedHttpSession
@Configuration
public class SessionConfig { }
```

В servlet-приложении Boot 3.5 может автоконфигурировать Redis (`spring-session-data-redis`), JDBC (`spring-session-jdbc`), Hazelcast или MongoDB при наличии нужных модулей и инфраструктуры. В Boot 4 штатные стартеры и автоконфигурация покрывают Redis и JDBC. Интеграции с Hazelcast и MongoDB в этом случае настраивают отдельно.

## Q2. Как настроить Redis Session Store?

> [!quiz-input]
> ```text
> Servlet-приложение на Spring Boot 3.5.16 использует автоконфигурацию.
> Есть рабочий RedisConnectionFactory и только одна реализация стора для
> Spring Session. Репозиторий и аннотации @Enable*HttpSession не заданы.
> Нужно вынести сессии в Redis и разделить ключи двух приложений.
> Уже добавлена зависимость:
> <dependency>
>     <groupId>org.springframework.session</groupId>
>     <artifactId>spring-session-data-redis</artifactId>
> </dependency>
> ```

В Spring Boot 3.5 библиотека `spring-session-data-redis` вместе с `RedisConnectionFactory` позволяет Boot настроить репозиторий и фильтр. Например, фабрику даёт `spring-boot-starter-data-redis` с настройками соединения. В Boot 3.0 убрали свойство `spring.session.store-type`. В Boot 2.7.18 значение `redis` могло явно выбрать тип стора при наличии нужной инфраструктуры. В Boot 4 для Redis используют `spring-boot-starter-session-data-redis`; для Boot 4.2 namespace задаёт `spring.session.data.redis.namespace`. При нескольких поддерживаемых модулях Boot 3.5 выбирает первый подходящий в порядке Redis, JDBC, Hazelcast, MongoDB. Явная конфигурация через `@Enable*HttpSession` позволяет управлять выбором самостоятельно.

**Зависимость:**

```xml
<dependency>
    <groupId>org.springframework.session</groupId>
    <artifactId>spring-session-data-redis</artifactId>
</dependency>
```

**Конфигурация:**

```yaml
spring:
  session:
    timeout: 30m              # максимальный период бездействия
    redis:
      namespace: myapp:session
      flush-mode: on-save     # или immediate
  data:
    redis:
      host: localhost
      port: 6379
```

Ключевые параметры: `namespace` задаёт префикс ключей (чтобы ключи нескольких приложений не совпадали в одном Redis). Доступ к чужим ключам ограничивают полномочия Redis. Параметры `spring.data.redis.host` и `port` задают адрес соединения, а `flush-mode` определяет, когда изменения пишутся в Redis – `on-save` (по умолчанию, запись в конце запроса, эффективнее) или `immediate` (сразу при изменении атрибута, нужно для редких сценариев с межзапросной видимостью).

**Транспорт session ID настраивается отдельно.** По умолчанию ID ездит в cookie с именем `SESSION`; бин `DefaultCookieSerializer` (реализация `CookieSerializer`) позволяет поменять имя cookie, домен и path, а главное — атрибут `SameSite` через `setSameSite(...)` (по умолчанию `Lax`; для cross-site сценариев вроде iframe нужен `None` вместе с `Secure`). Для REST API без cookie регистрируют бин `HttpSessionIdResolver` через `HeaderHttpSessionIdResolver.xAuthToken()` — тогда session ID передаётся в заголовке `X-Auth-Token`: сервер возвращает его в ответе на логин, клиент шлёт в каждом следующем запросе.

**Как сессия хранится в Redis** — в виде hash:

```java
// В Redis сессия хранится как hash:
// key: myapp:session:sessions:<sessionId>
// fields: lastAccessedTime, maxInactiveInterval, sessionAttr:<name>
```

**Что происходит под капотом.** `SessionRepositoryFilter` перехватывает вызов `HttpServletRequest.getSession()` и подменяет стандартную сессию контейнера на загруженную из Redis. Для кода приложения API не меняется — это всё тот же `HttpSession`.

## Q3. Как настроить JDBC Session Store?

> [!quiz-input]
> ```text
> Spring Boot 3.5.16, servlet, настроенный DataSource и spring-session-jdbc.
> Сессии должны храниться в общей БД. Нужно физически удалять истёкшие строки,
> даже если клиент после истечения больше не отправит ни одного запроса.
> ```

JDBC-стор хранит сессии в реляционной БД – подходит, когда Redis нет, а отдельную инфраструктуру под сессии заводить не хочется. Подключается модулем `spring-session-jdbc`: как и с Redis, Spring Boot 3.x выбирает стор по classpath – указывать `store-type: jdbc` не нужно, это свойство удалено в Boot 3.0.

**Зависимость:**

```xml
<dependency>
    <groupId>org.springframework.session</groupId>
    <artifactId>spring-session-jdbc</artifactId>
</dependency>
```

**Конфигурация:**

```yaml
spring:
  session:
    jdbc:
      initialize-schema: always  # auto-create tables
      table-name: SPRING_SESSION
  datasource:
    url: jdbc:postgresql://localhost:5432/mydb
```

**Схема.** Spring Session хранит данные в двух таблицах: сама сессия и её атрибуты (последние — сериализованными байтами в `ATTRIBUTE_BYTES`):

```sql
-- Автоматически создаваемые таблицы:
-- SPRING_SESSION (PRIMARY_ID, SESSION_ID, CREATION_TIME, LAST_ACCESS_TIME, MAX_INACTIVE_INTERVAL, EXPIRY_TIME, PRINCIPAL_NAME)
-- SPRING_SESSION_ATTRIBUTES (SESSION_PRIMARY_ID, ATTRIBUTE_NAME, ATTRIBUTE_BYTES)
```

**Важный нюанс – очистка.** В отличие от Redis, у БД нет встроенного TTL, поэтому истёкшие сессии не удаляются сами. При автоконфигурации Boot задаёт расписание уборки через `spring.session.jdbc.cleanup-cron`. По умолчанию задача запускается в начале каждой минуты. Для отдельного стенда можно включить инициализацию схемы как в YAML. Если DDL выполняет Flyway или Liquibase, примените миграцию с обеими таблицами и поставьте `initialize-schema: never`.

Пусть две записи истекли в 10:30:05, а следующий плановый запуск будет в 10:31:00. В 10:30:30 строка клиента, который ушёл и больше не обращается, ещё может быть в таблице. Прямой `findById` для **другой** истёкшей записи в Spring Session JDBC 3.5.7 удаляет найденную строку и возвращает `null`. В 10:31 плановая задача удаляет оставшуюся просроченную строку, если уборка выполнится успешно.

**Компромисс:** JDBC проще в эксплуатации (используется уже имеющаяся БД), но запись/чтение сессии на путях с доступом к сессии делит ресурсы БД с основными запросами. Выбор между JDBC и Redis зависит от профиля нагрузки и эксплуатации.

## Q4. Как Spring Session интегрируется с Spring Security?

При входе через форму Spring Security сохраняет контекст аутентификации в HTTP-сессии. Если фильтр Spring Session уже настроен перед Spring Security, этот же контекст сохраняется в общем репозитории. Поверх этого Spring Security даёт управление сессиями: политику создания, лимит одновременных сессий, страницу истечения.

```java
@Configuration
@EnableWebSecurity
// Упрощённое приложение: UserDetailsService задан отдельно.
// Реестр для кластера добавляется отдельно, см. Q12.
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/session-expired").permitAll()
                .anyRequest().authenticated())
            .formLogin(Customizer.withDefaults())
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                .maximumSessions(1)              // максимум 1 активная сессия на пользователя
                .maxSessionsPreventsLogin(false) // разрешить новый вход и пометить прежнюю сессию
                .expiredUrl("/session-expired")
            );
        return http.build();
    }
}
```

```java
// Получение информации о текущей сессии
@GetMapping("/me")
public SessionInfo getCurrentSession(HttpSession session, Principal principal) {
    return new SessionInfo(
        principal.getName(),
        session.getCreationTime(),
        session.getLastAccessedTime()
    );
}
```

Листинг задаёт локальный реестр по умолчанию. При превышении лимита настройка `false` разрешает вход и помечает наименее недавно использованную сессию истёкшей. При следующем запросе с ней `ConcurrentSessionFilter` завершит её и применит настроенное поведение `expiredUrl`, если сессия ещё существует.

**Как они работают вместе.** Spring Security кладёт `SecurityContext` (с `Authentication` пользователя) в сессию как обычный атрибут. Раз сессия теперь во внешнем сторе, авторизованное состояние автоматически становится общим для всего кластера — пользователь остаётся залогинен на любом узле. А благодаря индексу по `PRINCIPAL_NAME` репозиторий `FindByIndexNameSessionRepository` умеет найти все сессии конкретного пользователя (см. Q5) — это основа для «выйти со всех устройств» и concurrency control.

## Q5. Что такое FindByIndexNameSessionRepository и зачем он нужен?

> [!quiz-input]
> ```text
> Spring Boot 3.5.16. Сравните два запуска, в которых единственный
> репозиторий сессий имеет тип RedisIndexedSessionRepository
> или RedisSessionRepository.
> В обоих запусках при старте требуется бин SessionManagementService.
> Его обязательный параметр конструктора:
> FindByIndexNameSessionRepository<? extends Session> sessionRepository
>
> Для запуска с индексом заданы активные S1 и S2 под именем alice, S3 под bob.
> Сервису нужно перечислить сессии alice и отозвать найденный набор.
> Что вернёт поиск и что изменится при замене репозитория?
> ```

`FindByIndexNameSessionRepository` — расширение базового `SessionRepository`, которое умеет искать сессии не только по ID, но и по индексу (чаще всего — по имени пользователя). Это даёт возможность найти **все** сессии конкретного человека.

**Зачем это нужно.** Базовый репозиторий знает сессию только по её `sessionId`, а это бесполезно для задач уровня пользователя: «показать список активных устройств», «принудительно завершить все сессии при смене пароля», ограничить число одновременных входов. Индекс по `PRINCIPAL_NAME` решает именно эти кейсы.

```java
// Получение всех сессий конкретного пользователя
@Service
@RequiredArgsConstructor
public class SessionManagementService {
    private final FindByIndexNameSessionRepository<? extends Session> sessionRepository;

    public Map<String, ? extends Session> getUserSessions(String username) {
        return sessionRepository.findByPrincipalName(username);
    }

    public void invalidateAllUserSessions(String username) {
        getUserSessions(username)
            .forEach((id, session) -> sessionRepository.deleteById(id));
    }
}
```

```java
// @EnableRedisIndexedHttpSession — индексирование по имени пользователя
// @EnableRedisHttpSession — базовая поддержка без индексации
@EnableRedisIndexedHttpSession
@Configuration
public class SessionConfig { }
```

В примере поиск по `alice` вернёт S1 и S2. Индекс строит репозиторий, когда имя задано атрибутом индекса или извлекается из сохранённого `SecurityContext`. Для сессии без имени записи в индексе может не быть. Поддержка индекса добавляет в Redis служебные ключи и операции записи.

У Boot 3.5 есть два способа выбрать индексируемый Redis: `spring.session.redis.repository-type=indexed` при автоконфигурации или ручное включение через `@EnableRedisIndexedHttpSession`. Базовый `RedisSessionRepository` не реализует индексный интерфейс. Если другого подходящего бина нет, показанная инъекция завершится ошибкой при старте. Пустая карта возможна при рабочем индексном поиске без совпадений.

Цикл удаления обрабатывает набор, полученный поиском. Для отзыва при смене пароля новый вход, завершившийся после получения этого набора, требует отдельного правила допуска.

## Q6. Как обрабатывать события сессий?

> [!quiz-input]
> ```text
> Servlet, Spring Session 3.5.7, один Redis, RedisIndexedSessionRepository.
> Уведомления keyevent для DEL и expired включены, подписчик подключён.
> В t=0 сохранена S1 с 30 минутами бездействия, дальше запросов с ней нет.
> В t=30 минут приложение пробует findById(S1). Hash S1 ещё существует.
> Подписчик получает Redis-уведомление expired о служебном ключе S1.
> К моменту обработки этого уведомления подписчиком hash S1 всё ещё
> доступен, его поля читаются без ошибок.
> Что вернёт поиск и что получат слушатели Spring в этой трассе?
> ```

Индексируемый Redis-репозиторий преобразует уведомления Redis в события Spring. `SessionCreatedEvent` связан с первой записью сессии. При обработке уведомления об удалении или истечении репозиторий читает данные сессии. Если они доступны, он публикует соответственно `SessionDeletedEvent` или `SessionExpiredEvent`. Для обоих событий подходит слушатель общего типа `SessionDestroyedEvent`.

```java
@Component
class SessionEventListener {
    private final SessionResources resources;

    SessionEventListener(SessionResources resources) {
        this.resources = resources;
    }

    @EventListener
    void onSessionDestroyed(SessionDestroyedEvent event) {
        resources.releaseIfPresent(event.getSessionId());
    }
}
```

В примере `SessionResources` представляет прикладной реестр ресурсов. `releaseIfPresent` должен выдерживать повтор. ID сессии передаётся внутри приложения для поиска ресурсов. Для журналов используйте отдельный корреляционный идентификатор.

1. В t=30 минут `findById` уже отвергает сессию по времени бездействия.
2. Истечение служебного ключа `sessions:expires:<id>` даёт событие `expired`. При явном удалении используется событие `del` того же ключа. Доставка уведомления о TTL может запаздывать.
3. TTL основного hash при сохранении положительного интервала бездействия рассчитан с запасом в пять минут. Это даёт слушателю окно для чтения данных. `findById` проверяет логическое истечение, а обработчик уведомления читает данные с разрешением загрузить уже истёкшую сессию.
4. В трассе из условия чтение hash удаётся, поэтому слушатели Spring получают `SessionExpiredEvent`. Если обработать то же уведомление после исчезновения hash, штатный обработчик 3.5.7 запишет предупреждение и завершится без публикации Spring-события. В обоих случаях `findById` на отметке t=30 возвращает `null`. Истечение самого hash не запускает этот обработчик: он реагирует на ключ `sessions:expires:<id>`.

Для событий удаления и истечения нужны флаги `Egx` в `notify-keyspace-events`. Если Redis запрещает `CONFIG`, попытка применить штатную конфигурацию может сорвать старт. Настройте флаги на стороне Redis и зарегистрируйте бин `ConfigureRedisAction.NO_OP` вместо автоматической настройки. Сам `NO_OP` уведомлений не включает.

Обычный `RedisSessionRepository` этих событий не публикует. Для indexed-варианта Redis Pub/Sub не хранит уведомления для отключённых подписчиков. В Cluster слушатель может пропустить события с других узлов. Сделайте освобождение ресурсов повторяемым и запускайте независимую периодическую сверку с фактическим состоянием, чтобы освободить ресурс и при пропущенном callback.

[Redis sessions и события](https://docs.spring.io/spring-session/reference/3.5/api.html)

## Q7. Как настроить timeout сессии?

Timeout — это период бездействия (max inactive interval), после которого сессия истекает. Настраивается на трёх уровнях: глобально в конфиге, программно для отдельной сессии и динамически по условию (например, по роли пользователя).

**Глобально** — одно свойство для всех сессий:

```yaml
# Servlet, Spring Boot 3.5.16, автоконфигурация Spring Session.
# Одно приложение и один form-login для ROLE_USER и ROLE_ADMIN.
# Маршрут и цепочка входа одинаковы для обеих ролей.
# Обычной сессии нужны 30 минут бездействия, сессии администратора
# после успешного входа нужны 8 часов. Как применить оба интервала?
spring:
  session:
    timeout: 30m   # сокращённая запись Boot, ISO 8601: PT30M
```

**Программно.** На текущем запросе `HttpSession#setMaxInactiveInterval` принимает секунды. Изменение сохранит `SessionRepositoryFilter`. Время жизни cookie задаётся отдельно. Даже если браузер ещё отправляет cookie, истёкшая запись на сервере уже не восстанавливается по ней.

При интервале 30 минут сессия создана в 10:00, последний доступ был сохранён в 10:25. Без новых запросов она истечёт в 10:55. В отдельной ветке запрос в 10:40 успешно использует сессию и сохраняет новое время доступа. Тогда при дальнейшем бездействии срок сдвигается до 11:10. Клиентский `Max-Age` в обеих ветках одинаков.

**По роли.** Вызовите настройку в обработчике успешного входа после того, как применена стратегия фиксации сессии. Если сессия создана до логина, новый `SessionCreatedEvent` при записи `SecurityContext` не гарантирован.

```java
// savedRequestHandler: экземпляр SavedRequestAwareAuthenticationSuccessHandler.
.formLogin(form -> form.successHandler((request, response, authentication) -> {
    boolean admin = authentication.getAuthorities().stream()
        .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
    request.getSession().setMaxInactiveInterval(admin ? 28_800 : 1_800);
    savedRequestHandler
        .onAuthenticationSuccess(request, response, authentication);
}))
```

Если работа идёт напрямую через репозиторий, проверьте, что сессия ещё есть, и явно сохраните изменение. Интерфейс `Session` принимает `Duration`.

```java
static <S extends Session> boolean changeIdleTimeout(
        SessionRepository<S> repository, String id, Duration timeout) {
    S session = repository.findById(id);
    if (session == null) {
        return false;
    }
    session.setMaxInactiveInterval(timeout);
    repository.save(session);
    return true;
}
```

Этот пример меняет найденную запись. При параллельных изменениях через HTTP согласуйте порядок обновления и удаления отдельно.

## Q8. Как реализовать кастомную сериализацию сессии?

> [!quiz-input]
> ```java
> // Spring Boot 3.5.16 и Spring Session Redis 3.5.7, rolling deploy.
> // Старые и новые узлы используют один Redis, namespace и cookie.
> // Redis уже содержит действующую сессию, записанную старым узлом
> // стандартным Java-сериализатором. Запрос с её cookie попадает на новый
> // узел, где добавлен следующий бин. Что произойдёт при чтении?
> @Configuration
> class SessionConfig {
>
>     @Bean
>     RedisSerializer<Object> springSessionDefaultRedisSerializer() {
>         return new GenericJackson2JsonRedisSerializer();
>     }
> }
> ```

**Разбор.** Spring Session для Redis по умолчанию использует Java Serialization. Бин с именем `springSessionDefaultRedisSerializer` переопределяет сериализатор. JSON упрощает отладку, но совместимость типов и версий классов всё равно нужно проверять. Для объектов Spring Security может потребоваться `ObjectMapper` с соответствующими модулями Jackson.

Новый сериализатор не читает старые Java-байты, а старые узлы не читают данные, записанные в JSON. При чтении старого значения как JSON декодер может выбросить `SerializationException`. Итоговый HTTP-ответ зависит от обработки исключения.

Для сохранения сессий можно сначала развернуть на всех узлах совместимое чтение обоих форматов с записью в старом формате. Затем переключить запись на JSON, сохраняя чтение старых данных до их миграции или истечения TTL. Изменённые поля могут записываться по отдельности, поэтому в одном hash на переходном этапе возможны значения обоих форматов. Откат до версии, которая читает только Java, безопасен по формату лишь до начала записи JSON либо после обратной миграции данных. Ограничьте допустимые типы десериализации и доступ к Redis. Java-десериализация недоверенных данных опасна, а полиморфный JSON также требует проверки типов. Новый namespace разделяет форматы ключами, а для сохранения сессий потребуется перенос. Если повторный вход допустим, можно переключиться на новый namespace и завершить прежние сессии.

[Spring Session 3.5 — Redis Configurations](https://docs.spring.io/spring-session/reference/3.5/configuration/redis.html)

## Q9. Как использовать Spring Session с WebFlux (реактивный стек)?

В реактивном стеке нет блокирующего `HttpSession` – его роль играет `WebSession`, а конфигурация включается аннотацией `@EnableRedisWebSession` (вместо `@EnableRedisHttpSession` из MVC). Зависимость та же, `spring-session-data-redis`. Нужна `ReactiveRedisConnectionFactory`. В Boot 3.5 при автоконфигурации Redis WebSession ручная аннотация не нужна. При ручной конфигурации можно выбрать индексируемый вариант через `@EnableRedisIndexedWebSession`, доступный с Spring Session 3.3.

```xml
<dependency>
    <groupId>org.springframework.session</groupId>
    <artifactId>spring-session-data-redis</artifactId>
</dependency>
```

```java
// Реактивная Session конфигурация
@EnableRedisWebSession
@Configuration
public class ReactiveSessionConfig { }
```

Получение через `ServerWebExchange#getSession()` и операции реактивного репозитория возвращают `Mono`. У уже полученной `WebSession` методы `getId()`, `getMaxIdleTime()` и чтение атрибутов синхронны. Они читают объект в памяти.

```java
@RestController
public class ReactiveController {

    @GetMapping("/session")
    public Mono<String> getSessionInfo(ServerWebExchange exchange) {
        return exchange.getSession()
            .map(session -> "Max Idle: " + session.getMaxIdleTime());
    }
}
```

Получение пустой `WebSession` само по себе не запускает её. Для запуска можно записать атрибут или вызвать `start()`. В показанном обработчике чтение настройки бездействия не создаёт сохранённую сессию, если её не запустил другой компонент.

## Q10. Как Spring Session работает в кластере?

Состояние сессии вынесено в общий репозиторий. При обращении к сессии каждый узел может найти её по ID из cookie и сохранить изменения.

```text
Browser ─── LB ─┬─ App1 ─┐
                │          ├── Redis Session Store
                └─ App2 ─┘
```

**Путь запроса:**

1. Запрос от браузера приходит с `SESSION` cookie.
2. Балансировщик маршрутизирует на любой узел (round-robin).
3. Spring Session Filter перехватывает запрос.
4. Загружает сессию из Redis по ID из cookie.
5. Делает сессию доступной через `HttpSession`.
6. После обработки сохраняет изменённую сессию обратно в Redis.

Sticky sessions не нужны для чтения общего состояния, когда узлы согласованы по cookie, namespace и сериализации, а Redis доступен. Смена узла сохраняет уже записанное состояние. При падении во время запроса изменения, ещё не дошедшие до Redis, могут потеряться.

Общий репозиторий не сериализует прикладные обновления. Если два запроса прочитали `visits=7` и каждый записал `8`, итог будет `8` после двух инкрементов. Для счётчика, где важен каждый инкремент, используйте отдельную атомарную операцию в хранилище.

## Q11. Как мигрировать с HTTP Session на Spring Session Redis?

**Условие.** Приложение переводят на Spring Session Redis поэтапно. Уже вошедшие пользователи должны сохранить активные сессии при выводе старых узлов. Что произойдёт при отправке запроса пользователя на узел C и что понадобится для миграции?

```text
Старый пул A/B: HttpSession контейнера, отдельная память каждого узла
Новый пул C/D: Spring Session, общий Redis
Активная сессия пользователя создана и обновлялась на узле A.
Redis пуст для этого пользователя. Запрос с прежней cookie идёт прямо на C.
Активный вход нужно сохранить, а A вывести к фиксированному сроку,
даже если клиент продолжает обращаться и продлевать idle timeout.
Что произойдёт с запросом на C и что потребуется к моменту вывода A?
```

**Разбор.** Фильтр Spring Session подменяет контейнерную реализацию `HttpSession`. Переход на Redis не переносит локальные данные, поэтому C не найдёт сессию A даже при передаче того же идентификатора. Пустой `MapSessionRepository` имеет собственное хранилище и не получает доступ к сессиям контейнера.

При дренировании прежние сессии направляют на их узлы, а новые создают в Redis. Активность может продлевать idle timeout, поэтому один дренаж не обеспечивает заданный срок вывода A. Для оставшихся активных сессий к сроку нужен перенос:

1. На A получить атрибуты, включая контекст аутентификации, и вычислить остаток срока бездействия. Истёкшие сессии не переносить.
2. Согласовать остановку записи на A с переносом, например временно сериализовать запросы для этого ID и сохранить последний снимок в Redis до переключения маршрута. Dual-write требует собственной координации и сам не прочитает ранее созданные сессии контейнера.
3. После успешного сохранения перевести запросы на новый пул. При новом ID ответ должен установить новую cookie, а переходный маршрут должен корректно обработать ещё не обновлённые cookie. Убедиться, что C читает перенесённый контекст, прежде чем отключать A. Если повторный вход допустим, можно переключить пользователей без переноса состояния.

[Spring Session 3.5 — HttpSession Integration](https://docs.spring.io/spring-session/reference/3.5/http-session.html)

## Q12. Что такое Session Concurrency Control?

> [!quiz-input]
> ```text
> Spring Security 6.5.11, Spring Session 3.5.7. На A и B Security использует
> SpringSessionBackedSessionRegistry. Оба экземпляра читают один общий
> индексируемый Redis-репозиторий. Настроены maximumSessions(3)
> и maxSessionsPreventsLogin(true).
>
> До входов в индексе видны две сохранённые активные сессии пользователя alice.
> Два клиента без прежних сессий входят как alice, один на A, другой на B.
> Обе проверки допуска выполняются до сохранения любой новой сессии.
> Если входы допущены, каждый сохраняет отдельную новую сессию.
> Сохранения успешны, обе новые записи индексируются под alice.
> Внешней координации, истечения и удаления сессий в этой трассе нет.
> Что произойдёт при проверках допуска и сколько активных сессий будет видно
> в общем индексе после обоих сохранений?
> ```

**Concurrency Control** — ограничение числа одновременных активных сессий одного пользователя (например, «не больше 3 устройств»). Типичные применения: защита аккаунта, лицензионные ограничения, запрет на одновременный вход с разных мест.

При срабатывании лимита есть два поведения, задаваемых `maxSessionsPreventsLogin`: либо пометить наименее недавно использованную сессию истёкшей и пустить новый вход (`false`), либо заблокировать новый логин до закрытия одной из существующих сессий (`true`).

```java
// Servlet, Spring Session 3.5, Security 6.5.
// Redis-репозиторий выбран как indexed, UserDetailsService настроен.
@Bean
public SecurityFilterChain filterChain(HttpSecurity http,
                                        SessionRegistry sessionRegistry) throws Exception {
    http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        .formLogin(Customizer.withDefaults())
        .sessionManagement(session -> session
        .maximumSessions(3)                    // порог проверки допуска
        .maxSessionsPreventsLogin(true)        // блокировать новый логин если лимит исчерпан
        .sessionRegistry(sessionRegistry)      // общий индексируемый репозиторий
    );
    return http.build();
}

@Bean
public SessionRegistry sessionRegistry(
        RedisIndexedSessionRepository sessionRepository) {
    return new SpringSessionBackedSessionRegistry<>(sessionRepository);
}
```

**Ключевой момент для кластера.** Стандартный `SessionRegistry` хранит данные о сессиях в памяти одного узла, поэтому в кластере лимит «протекает»: разные узлы не видят сессий друг друга. `SpringSessionBackedSessionRegistry` решает это – он реализует `SessionRegistry` поверх Spring Session, считая активные сессии прямо из общего стора через `FindByIndexNameSessionRepository`. При обычном Redis-репозитории показанный типизированный бин создать не из чего. Общий реестр видит сессии, уже сохранённые и доступные по индексу. Он не даёт атомарного допуска.

Например, лимит равен трём, две сессии уже сохранены, на A и B одновременно идут два входа одного пользователя. Оба могут увидеть по две сессии до того, как любой из новых входов сохранится и появится в индексе. Оба проходят проверку, и после сохранения сессий становится четыре. Если первая новая сессия уже видна в индексе ко второй проверке, второй узел видит три активные сессии и отклоняет вход. В этой последовательности итог равен трём. Если нужен строгий предел, участок координации должен покрыть проверку и публикацию сессии в индексе либо атомарное резервирование слота. Освобождение блокировки до публикации оставляет прежнее окно. Для резервирования нужны также освобождение при ошибке входа и согласование с истечением и удалением.

## Q13. Чем Spring Session отличается от Tomcat Session Manager?

Сравним стандартный локальный менеджер Tomcat 10.1 и Spring Session с общим хранилищем в Boot 3.5. Tomcat также поддерживает сохранение между запусками и отдельные кластерные менеджеры с репликацией. Свойства этих конфигураций отличаются от локального сценария.

| Критерий | Tomcat Session Manager | Spring Session |
|----------|------------------------|----------------|
| Хранилище | Память Tomcat | Redis/JDBC/MongoDB |
| Кластер | Для доступа к локальной сессии запрос направляют на узел-владелец | Любой совместимый узел при доступном общем хранилище |
| Контейнер | Tomcat | Servlet-контейнеры Boot 3.5, включая Tomcat, Jetty и Undertow |
| Реактивный стек | Нет | Есть (WebSession) |
| Find-by-user | Нет | Через FindByIndexNameSessionRepository |
| Наблюдаемость | Метрики и управление Tomcat | Actuator `/sessions` при подключении и настройке, поиск по имени требует индекса |

В Boot 4.0 поддержка Undertow убрана. Перенос сессий во внешний репозиторий помогает при пересоздании инстансов, если сохранённое состояние остаётся доступным и совместимым. Доступность репозитория и поведение кластера при отказах проверяются отдельно.

## Q14. Как настроить мониторинг сессий через Actuator?

> [!quiz-input]
> ```yaml
> # Servlet, Spring Boot 3.5.16 с Actuator, RedisIndexedSessionRepository.
> # Точка входа Actuator /actuator. Стор доступен. Сессия abc123 активна
> # и индексирована под john.doe@example.com.
> # Оператор аутентифицирован. Spring Security пропускает оба запроса,
> # для DELETE требования CSRF выполнены.
> # GET    /actuator/sessions?username=john.doe%40example.com
> # DELETE /actuator/sessions/abc123
> # Что произойдёт с каждым запросом при этой конфигурации?
> management:
>   endpoints:
>     access:
>       max-permitted: read-only
>     web:
>       exposure:
>         include: sessions, health, metrics
>   endpoint:
>     sessions:
>       access: unrestricted
> ```

**Разбор.** GET по имени возвращает список сессий пользователя, включая `abc123`. Глобальный потолок `read-only` оставляет операции чтения даже при локальном `unrestricted`. Операция DELETE не публикуется, сессия от этого вызова не удалится. Для удаления эффективный уровень должен быть `unrestricted`. При уровне `none` endpoint недоступен целиком.

HTTP-экспозиция публикует разрешённые операции по HTTP. Права оператора определяет Spring Security. При собственной `SecurityFilterChain` приложение задаёт правила доступа к Actuator, включая права на просмотр и удаление. При включённой CSRF-защите запрос DELETE должен пройти её проверку.

В Boot 3.5.16 endpoint может работать и с обычным `SessionRepository`. В базовом Redis-варианте `GET /actuator/sessions/abc123` ищет запись по ID. Для `GET /actuator/sessions?username=...` реализации нужен индексный репозиторий; без него операция возвращает `null`, что для HTTP GET отображается как 404. При разрешённой операции удаление по ID также использует базовый репозиторий.

**Метрики.** Метрики `tomcat.sessions.*` относятся к сессиям контейнера. Например, при работе с индексируемой Redis-сессией список Actuator может содержать её, хотя счётчик активных сессий Tomcat равен нулю. Для Spring Session можно добавить метрику по внешнему хранилищу. В JDBC следует считать записи с неистёкшим сроком, а в Redis учитывать формат ключей и правила очистки выбранного репозитория. Подсчёт всех ключей namespace включает служебные записи.

[Spring Boot 3.5 — Application Properties](https://docs.spring.io/spring-boot/3.5/appendix/application-properties/index.html) · [Actuator Endpoints](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html) · [Sessions API](https://docs.spring.io/spring-boot/3.5/api/rest/actuator/sessions.html)

## Q15. Когда не стоит использовать Spring Session?

Spring Session решает проблему общего серверного состояния в кластере — если этой проблемы нет или вы сознательно делаете систему stateless, он добавляет лишнюю сложность и сетевые накладные расходы без выгоды.

**Когда он избыточен:**

1. **Bearer API с JWT.** Если каждый запрос аутентифицируется по токену, а прикладной сценарий не требует HTTP-сессии, общий репозиторий не нужен этому API. Настройте проверку токена для своего issuer и audience.

2. **Одноузловые приложения без HA** — раз узел один, «потерять сессию на другом узле» невозможно: стандартных in-memory HTTP-сессий достаточно.

3. **Горячие маршруты с частым доступом к сессии.** На этих запросах чтение и сохранение сессии добавляют сетевой ввод-вывод и нагрузку на хранилище. На маршрутах, которые не обращаются к сессии, чтение из репозитория может не понадобиться.

4. **Микросервисы без общей сессии.** Внутренние сервисы могут принимать Bearer-токены. BFF при этом может хранить самостоятельную сессию браузера для OAuth2/OIDC-входа.

**Граница настройки.** При `SessionCreationPolicy.STATELESS` Spring Security не создаёт HTTP-сессию для `SecurityContext` и не загружает из неё контекст. Прикладной вызов `request.getSession()` или другая конфигурация всё ещё могут создать сессию.

## See also

- [Spring Security](spring-security-interview.md) — аутентификация и авторизация, интеграция с сессиями
- [Redis](../../databases/redis-interview.md) — Redis как наиболее популярное хранилище сессий
- [Spring Boot](spring-boot-interview.md) — auto-configuration для Spring Session
- [JWT](../../security/jwt-interview.md) — stateless альтернатива session-based auth
- [OAuth2](../../security/oauth2-interview.md) — OAuth2 вместо сессий в микросервисах
- [Load Balancing](../../architecture/load-balancing-interview.md) — sticky sessions vs external session store
- [Scalability Patterns](../../architecture/scalability-patterns-interview.md) — horizontal scaling с shared сессиями
- [Microservices](../../architecture/microservices-interview.md) — session sharing между инстансами
- [Auth Patterns](../../security/authentication-authorization-patterns-interview.md) — session vs token-based аутентификация
- [MongoDB](../../databases/mongodb-interview.md) — MongoDB как альтернативное хранилище сессий
