---
title: "Вопросы на собеседовании: Spring Security"
description: "Ответы по Spring Security: SecurityFilterChain, аутентификация, авторизация, JWT, OAuth2, CORS/CSRF, method security, тестирование."
tags:
  - interview
  - frameworks
  - spring-security-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Security"
  - "Spring Security interview"
  - "Spring Security собеседование"
prerequisites:
  - "[[spring-security]]"
next: []
updated: "2026-10-07"
---
# Вопросы на собеседовании: `Spring Security`

Ответы по `Spring Security`: `SecurityFilterChain`, аутентификация, авторизация, `JWT`, `OAuth2`, `CORS`/`CSRF`, method security, тестирование.

**`Spring Security`** — де-факто стандарт безопасности в экосистеме `Spring`. На собеседованиях проверяют понимание архитектуры фильтров, механизмов аутентификации/авторизации, работу с токенами и умение конфигурировать защиту для REST API.

## Полезные ссылки

### Официальная документация

- [Spring Security Reference](https://docs.spring.io/spring-security/reference/) — основная документация
- [Spring Security OAuth2](https://docs.spring.io/spring-security/reference/servlet/oauth2/index.html) — OAuth2 интеграция

### Baeldung

- [Spring Security Tutorials](https://www.baeldung.com/security-spring) — серия практических туториалов
- [Custom Filter in the Spring Security Filter Chain](https://www.baeldung.com/spring-security-custom-filter) — кастомные фильтры в цепочке безопасности
- [Spring Security — OAuth2 Login](https://www.baeldung.com/spring-security-5-oauth2-login) — вход через OAuth2 провайдеров (Google, GitHub)
- [OAuth 2.0 Resource Server With Spring Security](https://www.baeldung.com/spring-security-oauth-resource-server) — настройка Resource Server с JWT и opaque-токенами
- [Using JWT with Spring Security OAuth](https://www.baeldung.com/spring-security-oauth-jwt) — интеграция JWT в Spring Security
- [Find the Registered Spring Security Filters](https://www.baeldung.com/spring-security-registered-filters) — просмотр цепочки фильтров безопасности
- [Handle Spring Security Exceptions With @ExceptionHandler](https://www.baeldung.com/spring-security-exceptionhandler) — обработка ошибок аутентификации и авторизации

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и архитектура**
- [Q1. (!) Что такое `Spring Security` и какие задачи он решает?](#q1--что-такое-spring-security-и-какие-задачи-он-решает)
- [Q2. (!) Как устроена архитектура фильтров `Spring Security`?](#q2--как-устроена-архитектура-фильтров-spring-security)
- [Q3. (!) В чём разница между аутентификацией и авторизацией?](#q3--в-чём-разница-между-аутентификацией-и-авторизацией)
- [Q4. (!) Как работает `SecurityFilterChain` и как его настроить?](#q4--как-работает-securityfilterchain-и-как-его-настроить)
- [Q5. Что такое `SecurityContext` и `SecurityContextHolder`?](#q5-что-такое-securitycontext-и-securitycontextholder)

**Аутентификация**
- [Q6. (!) Как работает процесс аутентификации (`AuthenticationManager`, `Provider`)?](#q6--как-работает-процесс-аутентификации-authenticationmanager-provider)
- [Q7. Как реализовать `UserDetailsService` для загрузки из БД?](#q7-как-реализовать-userdetailsservice-для-загрузки-из-бд)
- [Q8. Как настроить хеширование паролей (`PasswordEncoder`)?](#q8-как-настроить-хеширование-паролей-passwordencoder)
- [Q9. Как настроить `form-based` аутентификацию?](#q9-как-настроить-form-based-аутентификацию)
- [Q10. Как настроить `HTTP Basic` аутентификацию?](#q10-как-настроить-http-basic-аутентификацию)

**JWT и токены**
- [Q11. (!) Как интегрировать `Spring Security` с `JWT`?](#q11--как-интегрировать-spring-security-с-jwt)
- [Q12. (!) Как написать `JWT`-фильтр (`JwtAuthenticationFilter`)?](#q12--как-написать-jwt-фильтр-jwtauthenticationfilter)
- [Q13. Как реализовать endpoint выдачи `JWT`-токена?](#q13-как-реализовать-endpoint-выдачи-jwt-токена)
- [Q14. Как реализовать refresh-токен?](#q14-как-реализовать-refresh-токен)

**OAuth2 и SSO**
- [Q15. (!) Как настроить `OAuth2 Login` (вход через `Google`/`GitHub`)?](#q15--как-настроить-oauth2-login-вход-через-googlegithub)
- [Q16. Как настроить `Spring Security` как `OAuth2 Resource Server`?](#q16-как-настроить-spring-security-как-oauth2-resource-server)

**Авторизация и Method Security**
- [Q17. (!) Как настроить авторизацию по URL-паттернам?](#q17--как-настроить-авторизацию-по-url-паттернам)
- [Q18. (!) Как работают `@PreAuthorize`, `@PostAuthorize` и `@Secured`?](#q18--как-работают-preauthorize-postauthorize-и-secured)
- [Q19. Как использовать `@PreFilter` и `@PostFilter`?](#q19-как-использовать-prefilter-и-postfilter)
- [Q20. Как реализовать доступ на основе данных (domain object security)?](#q20-как-реализовать-доступ-на-основе-данных-domain-object-security)

**CORS и CSRF**
- [Q21. (!) Как настроить `CORS` в `Spring Security`?](#q21--как-настроить-cors-в-spring-security)
- [Q22. (!) Как работает `CSRF`-защита и когда её отключать?](#q22--как-работает-csrf-защита-и-когда-её-отключать)

**Сессии и Remember Me**
- [Q23. Как управлять сессиями (session management)?](#q23-как-управлять-сессиями-session-management)
- [Q24. Как настроить `Remember Me`?](#q24-как-настроить-remember-me)
- [Q25. Как обеспечить безопасность сессий в кластере?](#q25-как-обеспечить-безопасность-сессий-в-кластере)

**Обработка ошибок и безопасность REST API**
- [Q26. Как обработать ошибки аутентификации и авторизации?](#q26-как-обработать-ошибки-аутентификации-и-авторизации)
- [Q27. (!) Как защитить `REST API` с помощью `Spring Security`?](#q27--как-защитить-rest-api-с-помощью-spring-security)
- [Q28. Как настроить rate limiting?](#q28-как-настроить-rate-limiting)

**Тестирование и продвинутые темы**
- [Q29. (!) Как тестировать защищённые эндпоинты?](#q29--как-тестировать-защищённые-эндпоинты)
- [Q30. Как настроить двухфакторную аутентификацию (2FA)?](#q30-как-настроить-двухфакторную-аутентификацию-2fa)

**SecurityContext в асинхронном коде и продвинутые темы**
- [Q31. (!) Как работает `SecurityContext` в async-методах и `@Async`?](#q31--как-работает-securitycontext-в-async-методах-и-async)
- [Q32. (!) Как настроить `OAuth2 Resource Server` с `JWT` и кастомными клеймами?](#q32--как-настроить-oauth2-resource-server-с-jwt-и-кастомными-клеймами)
- [Q33. (!) Как работает `@PreAuthorize` с выражениями `SpEL` и кастомным `Permission Evaluator`?](#q33--как-работает-preauthorize-с-выражениями-spel-и-кастомным-permission-evaluator)
- [Q34. Как включить `Method Security` и в чём разница между `@PreAuthorize` и `@PostFilter`?](#q34-как-включить-method-security-и-в-чём-разница-между-preauthorize-и-postfilter)
- [Q35. Как одновременно настроить `CORS` и `CSRF` в `SecurityFilterChain`?](#q35-как-одновременно-настроить-cors-и-csrf-в-securityfilterchain)
- [Q36. Как ограничить доступ к `Actuator`-эндпоинтам через `SecurityFilterChain`?](#q36-как-ограничить-доступ-к-actuator-эндпоинтам-через-securityfilterchain)

**Spring Security 6, JWT/OAuth2 Resource Server и тестирование**
- [Q37. Чем SecurityFilterChain в Spring Security 6 отличается от WebSecurityConfigurerAdapter?](#q37-чем-securityfilterchain-в-spring-security-6-отличается-от-websecurityconfigureradapter)
- [Q38. Как настроить OAuth2 Resource Server через spring-security-oauth2-resource-server?](#q38-как-настроить-oauth2-resource-server-через-spring-security-oauth2-resource-server)
- [Q39. Как использовать JwtDecoder и BearerTokenAuthenticationFilter?](#q39-как-использовать-jwtdecoder-и-bearertokenauthenticationfilter)
- [Q40. CSRF защита — когда отключать и SameSite cookies как альтернатива?](#q40-csrf-защита--когда-отключать-и-samesite-cookies-как-альтернатива)
- [Q41. Как тестировать Spring Security — @WithMockUser и SecurityMockMvcRequestPostProcessors?](#q41-как-тестировать-spring-security--withmockuser-и-securitymockmvcrequestpostprocessors)
- [Q42. Как передавать SecurityContext между потоками и в реактивном стеке?](#q42-как-передавать-securitycontext-между-потоками-и-в-реактивном-стеке)
- [Q43. Что такое @PostAuthorize и @Secured — когда использовать вместо @PreAuthorize?](#q43-что-такое-postauthorize-и-secured--когда-использовать-вместо-preauthorize)

**Современные механизмы аутентификации (Spring Security 6.3+)**
- [Q44. (!) Как настроить вход по passkeys (WebAuthn) в Spring Security?](#q44--как-настроить-вход-по-passkeys-webauthn-в-spring-security)
- [Q45. Что такое One-Time Token Login в Spring Security 6.4?](#q45-что-такое-one-time-token-login-в-spring-security-64)
- [Q46. (!) Что такое OAuth 2.0 Token Exchange (RFC 8693) и зачем он нужен?](#q46--что-такое-oauth-20-token-exchange-rfc-8693-и-зачем-он-нужен)

---

## Q1. (!) Что такое `Spring Security` и какие задачи он решает?

`Spring Security` — фреймворк аутентификации и авторизации для `Spring`-приложений, де-факто стандарт безопасности в экосистеме. Его сила в том, что вся защита вешается декларативно — отдельным слоем фильтров поверх приложения, не размазывая проверки прав по бизнес-коду.

Что он закрывает:

- **Аутентификация** («кто ты») — форма входа, `Basic`, `JWT`, `OAuth2`, `LDAP`
- **Авторизация** («что тебе можно») — по URL-паттернам и по методам через `@PreAuthorize`
- **Веб-защита** включает CSRF-токены, защиту от фиксации сессии и заголовки, ограничивающие, например, встраивание страницы. Для защиты от XSS приложение экранирует вывод по контексту и очищает разрешённый HTML. Настроенная политика CSP дополняет эти меры. [OWASP Top 10](../../security/owasp-top10-interview.md)
- **Управление сессиями** — таймауты, ограничение одновременных сессий
- **Хеширование паролей** — `BCrypt`, `Argon2`, `SCrypt`

Начиная с `Spring Security 6` конфигурация строится вокруг бина `SecurityFilterChain`; устаревший `WebSecurityConfigurerAdapter` удалён.

## Q2. (!) Как устроена архитектура фильтров `Spring Security`?

> [!quiz-input]
> ```text
> Две цепочки зарегистрированы в порядке @Order(1), затем @Order(2).
> @Order(1): securityMatcher("/api/**"), HTTP Basic.
> @Order(2): securityMatcher("/**"), formLogin.
> GET /api/orders совпадает с обоими matcher. Какие фильтры будут применены?
> ```

`Spring Security` встраивается в запрос как **цепочка `Servlet`-фильтров**, а не как магия внутри контроллеров. Один-единственный `Servlet`-фильтр (`DelegatingFilterProxy`) делегирует управление в `FilterChainProxy`, а тот прогоняет запрос через нужный `SecurityFilterChain`. Каждый фильтр в цепочке отвечает строго за свою задачу и передаёт запрос дальше:

На схеме показан один из возможных наборов фильтров внутри выбранной цепочки. Состав зависит от включённых механизмов.

```mermaid
graph TD
    A[HTTP Request] --> B[DelegatingFilterProxy]
    B --> C[FilterChainProxy]
    C --> D[SecurityFilterChain]
    D --> E[DisableEncodeUrlFilter]
    E --> F[CorsFilter]
    F --> G[CsrfFilter]
    G --> H[LogoutFilter]
    H --> I[UsernamePasswordAuthenticationFilter]
    I --> J[BearerTokenAuthenticationFilter]
    J --> K[ExceptionTranslationFilter]
    K --> L[AuthorizationFilter]
    L --> M[DispatcherServlet]
```

Ключевые фильтры:

| Фильтр | Задача |
|--------|--------|
| `CorsFilter` | Обработка CORS preflight-запросов |
| `CsrfFilter` | Проверка CSRF-токена |
| `UsernamePasswordAuthenticationFilter` | Обработка form login |
| `BearerTokenAuthenticationFilter` | Аутентификация по Bearer-токену |
| `ExceptionTranslationFilter` | Перехват `AuthenticationException` и `AccessDeniedException` |
| `AuthorizationFilter` | Проверка прав доступа |

**Порядок важен:** фильтры выполняются строго по списку, поэтому, например, `CorsFilter` стоит раньше аутентификации (иначе preflight `OPTIONS` получит `401`), а `ExceptionTranslationFilter` обёрнут вокруг `AuthorizationFilter`, чтобы перехватить отказ в доступе и превратить его в `401`/`403`.

`FilterChainProxy` может содержать **несколько** `SecurityFilterChain` для разных URL-паттернов — например, stateless-цепочку для `/api/**` и сессионную для остального приложения. Подходящая цепочка выбирается по первому совпавшему `securityMatcher`.

## Q3. (!) В чём разница между аутентификацией и авторизацией?

> [!quiz-input]
> ```text
> GET /api/admin требует ROLE_ADMIN. Используется штатный HTTP Basic.
> Запрос A передаёт неверный пароль учётной записи с ролью USER.
> Запрос B передаёт верный пароль той же учётной записи.
> Клиент не передаёт X-Requested-With. Какие проверки определят исходы A и B?
> ```

Аутентификация устанавливает, кто предъявил учётные данные. Авторизация решает, может ли этот субъект выполнить операцию. Если маршрут разрешён через `permitAll`, подтверждённая личность для допуска не требуется.

Для запроса A проверка credentials завершается отказом HTTP Basic с 401. В запросе B аутентификация проходит, но имеющейся роли USER недостаточно для маршрута, поэтому результат 403. Для form login точка входа может отправить редирект вместо 401.

| Аспект | Аутентификация | Авторизация |
|--------|---------------|-------------|
| Вопрос | «Кто ты?» | «Что тебе можно?» |
| Когда | При предъявлении credentials | При проверке правила маршрута или метода |
| Данные | Логин/пароль, токен, сертификат | Роли, разрешения (authorities) |
| Результат | `Authentication` объект | Разрешение или `AccessDeniedException` |
| HTTP-код ошибки | `401 Unauthorized` | `403 Forbidden` |

```mermaid
sequenceDiagram
    participant Client
    participant AuthFilter as Authentication Filter
    participant AuthManager as AuthenticationManager
    participant AuthzFilter as Authorization Filter
    participant Controller

    Client->>AuthFilter: Запрос с credentials
    AuthFilter->>AuthManager: authenticate(Authentication)
    AuthManager-->>AuthFilter: Authentication (principal + authorities)
    AuthFilter->>AuthFilter: Сохранение Authentication в SecurityContext
    AuthFilter->>AuthzFilter: Продолжение цепочки
    AuthzFilter->>AuthzFilter: Проверка authorities
    alt Доступ разрешён
        AuthzFilter->>Controller: Запрос
    else Доступ запрещён
        AuthzFilter-->>Client: 403 Forbidden
    end
```

Подробнее о паттернах авторизации — в [вопросах по паттернам аутентификации и авторизации](../../security/authentication-authorization-patterns-interview.md).

## Q4. (!) Как работает `SecurityFilterChain` и как его настроить?

`SecurityFilterChain` — центральный бин конфигурации `Spring Security 6+`, заменивший устаревший `WebSecurityConfigurerAdapter`. Вы описываете правила через `HttpSecurity` (DSL с лямбдами) и возвращаете готовую цепочку как `@Bean` — Spring сам соберёт из неё нужный набор фильтров.

Минимальная конфигурация API с HTTP Basic. CSRF остаётся включённым: браузер может автоматически повторить Basic credentials.

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated())
            .httpBasic(Customizer.withDefaults())
            .build();
    }
}
```

Каждый вызов DSL включает или настраивает группу фильтров: `csrf` — `CsrfFilter`, `authorizeHttpRequests` — `AuthorizationFilter`, `httpBasic` — `BasicAuthenticationFilter` и так далее.

Когда у приложения две разные модели доступа (например, stateless API и сессионный web-UI), объявляют **несколько** `SecurityFilterChain`. Их порядок задаётся через `@Order`, а зона ответственности каждой — через `securityMatcher`. Цепочка с меньшим `@Order` проверяется первой:

```java
@Bean
@Order(1)
public SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
    return http
        .securityMatcher("/api/**")
        .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        .httpBasic(Customizer.withDefaults())
        .build();
}

@Bean
@Order(2)
public SecurityFilterChain webFilterChain(HttpSecurity http) throws Exception {
    return http
        .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        .formLogin(Customizer.withDefaults())
        .build();
}
```

## Q5. Что такое `SecurityContext` и `SecurityContextHolder`?

Это пара объектов, через которую любой код узнаёт, кто выполняет текущий запрос. **`SecurityContext`** — контейнер, хранящий объект `Authentication` (текущий пользователь и его роли). **`SecurityContextHolder`** — статический хелпер, который отдаёт этот контекст из любой точки кода без проброса его через параметры.

После успешной аутентификации фильтр кладёт `Authentication` в контекст, и дальше до конца запроса любой сервис может его прочитать:

```java
// Пример: после успешной аутентификации в контексте есть Authentication
Authentication auth = SecurityContextHolder.getContext().getAuthentication();
String username = auth.getName();
Collection<? extends GrantedAuthority> roles = auth.getAuthorities();

// В контроллере — через параметр
@GetMapping("/me")
public UserDto currentUser(@AuthenticationPrincipal UserDetails user) {
    return new UserDto(user.getUsername(), user.getAuthorities());
}
```

По умолчанию контекст живёт в `ThreadLocal`, то есть привязан к потоку, обрабатывающему запрос. Из этого вытекают стратегии хранения и их ограничения:

- **`MODE_THREADLOCAL`** (по умолчанию) — контекст в `ThreadLocal`, виден только в текущем потоке
- **`MODE_INHERITABLETHREADLOCAL`** — наследуется дочерними потоками (но не пулами, см. Q31)
- **`MODE_GLOBAL`** — один контекст на всё приложение (применяется редко, в основном в desktop-сценариях)

Привязка к `ThreadLocal` — причина, по которой контекст «теряется» в `@Async` и пулах потоков (см. Q31). Для реактивного стека (`WebFlux`) `ThreadLocal` не подходит вовсе — там используется `ReactiveSecurityContextHolder`, который держит контекст в `Reactor Context` (подробнее в [Spring WebFlux](spring-webflux-interview.md)).

## Q6. (!) Как работает процесс аутентификации (`AuthenticationManager`, `Provider`)?

Аутентификация в `Spring Security` — это конвейер с чётким разделением ответственности: фильтр собирает данные, `AuthenticationManager` оркеструет проверку, `AuthenticationProvider` проверяет конкретный тип учётных данных. Такое разделение позволяет добавить новый способ входа (например, LDAP или одноразовый код), не трогая существующие.

DAO-путь входа по логину и паролю через `DaoAuthenticationProvider`:

```mermaid
sequenceDiagram
    participant Filter as AuthenticationFilter
    participant AM as AuthenticationManager
    participant AP as DaoAuthenticationProvider
    participant UDS as UserDetailsService
    participant PE as PasswordEncoder

    Filter->>AM: authenticate(UsernamePasswordAuthenticationToken)
    AM->>AP: authenticate(token)
    AP->>UDS: loadUserByUsername(username)
    UDS-->>AP: UserDetails
    AP->>PE: matches(rawPassword, encodedPassword)
    PE-->>AP: true/false
    alt Пароль верный
        AP-->>AM: Authentication (authenticated=true)
        AM-->>Filter: Authentication
        Filter->>Filter: context = SecurityContextHolder.createEmptyContext()
        Filter->>Filter: context.setAuthentication(auth)
        Filter->>Filter: SecurityContextHolder.setContext(context)
    else Пароль неверный
        AP-->>AM: throw BadCredentialsException
    end
```

Роли участников:

- **`AuthenticationManager`** — точка входа (`authenticate()`); стандартная реализация `ProviderManager` перебирает провайдеры, пока один не справится
- **`AuthenticationProvider`** — проверяет конкретный тип учётных данных; `DaoAuthenticationProvider` отвечает за пару логин/пароль
- **`UserDetailsService`** — загружает пользователя по имени (обычно из БД)
- **`PasswordEncoder`** — сравнивает введённый пароль с хешем

`supports()` отсеивает провайдеры по типу `Authentication`. Если поддерживающий провайдер вернул `null` или отказал обычным `BadCredentialsException`, следующий может успешно аутентифицировать запрос. `AccountStatusException` и зависящий от инфраструктуры `InternalAuthenticationServiceException` прекращают перебор.

Отдельный пример провайдера для внешнего сервиса. Зарегистрируйте этот бин в нужной цепочке через `http.authenticationProvider(customAuthProvider)`. Если несколько провайдеров поддерживают один тип, явно определите их состав и порядок. Тип `ExternalCredentialService` обозначает клиент с методом `boolean verify(String username, String password)`.

```java
@Component
@RequiredArgsConstructor
public class CustomAuthProvider implements AuthenticationProvider {

    private final ExternalCredentialService externalService;

    @Override
    public Authentication authenticate(Authentication authentication) {
        String username = authentication.getName();
        String password = authentication.getCredentials().toString();
        
        // Своя логика проверки (LDAP, внешний сервис и т.д.)
        if (externalService.verify(username, password)) {
            return new UsernamePasswordAuthenticationToken(
                username, null, List.of(new SimpleGrantedAuthority("ROLE_USER")));
        }
        throw new BadCredentialsException("Invalid credentials");
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
```

## Q7. Как реализовать `UserDetailsService` для загрузки из БД?

`UserDetailsService` — это единственный метод `loadUserByUsername`, который превращает запись пользователя из вашей БД в объект `UserDetails`, понятный `Spring Security`. Реализация сводится к трём шагам: найти пользователя, смапить его роли в `GrantedAuthority`, вернуть `UserDetails` (с хешем пароля, а не с открытым паролем). Если пользователя нет — кидаем `UsernameNotFoundException`.

```java
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException(
                "User not found: " + username));

        return org.springframework.security.core.userdetails.User.builder()
            .username(user.getUsername())
            .password(user.getPasswordHash())  // уже захешированный
            .authorities(user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                .toList())
            .accountExpired(!user.isActive())
            .accountLocked(user.isLocked())
            .build();
    }
}
```

Глобальная настройка может автоматически создать DAO-провайдер при одном подходящем бине `UserDetailsService`, если глобальный менеджер ещё не настроен. При нескольких сервисах или собственном менеджере задайте соответствие явно. Для формата хешей `{bcrypt}…` используйте `DelegatingPasswordEncoder` из Q8.

```java
@Bean
public AuthenticationManager authManager(UserDetailsService uds, PasswordEncoder encoder) {
    var provider = new DaoAuthenticationProvider(uds);
    provider.setPasswordEncoder(encoder);
    return new ProviderManager(provider);
}
```

## Q8. Как настроить хеширование паролей (`PasswordEncoder`)?

Пароли никогда не хранят в открытом виде — только их **необратимый хеш**, посчитанный медленным адаптивным алгоритмом. `PasswordEncoder` отвечает за два действия: захешировать пароль при регистрации (`encode`) и сравнить введённый пароль с хешем при входе (`matches`). Медленность здесь — фича: чем дороже один хеш, тем тяжелее перебор по украденной базе.

Этот бин совместим с форматом `{bcrypt}…` из Q7:

```java
@Bean
public PasswordEncoder passwordEncoder() {
    return PasswordEncoderFactories.createDelegatingPasswordEncoder();
}
```

`encode(rawPassword)` создаёт хеш с солью, а `matches(rawPassword, storedHash)` сверяет пароль с сохранённым результатом. Два вызова `encode` для одного пароля могут дать разные строки. Параметры стойкости выбирают по времени проверки на своём оборудовании.

| Алгоритм | Класс | Рекомендация |
|----------|-------|-------------|
| BCrypt | `BCryptPasswordEncoder` | Рекомендован для большинства случаев |
| Argon2 | `Argon2PasswordEncoder` | Лучшая защита от GPU-атак |
| SCrypt | `SCryptPasswordEncoder` | Альтернатива Argon2 |
| PBKDF2 | `Pbkdf2PasswordEncoder` | Совместимость с FIPS |

`DelegatingPasswordEncoder` решает проблему миграции: он хранит в самом хеше префикс с именем алгоритма (`{bcrypt}…`, `{argon2}…`) и при проверке сам выбирает нужный энкодер. Это позволяет постепенно перевести базу на новый алгоритм, не ломая старые хеши:

```java
// Отдельный вариант для хранилища без префикса {bcrypt}
PasswordEncoder bcrypt = new BCryptPasswordEncoder(12);
String stored = bcrypt.encode(rawPassword); // формат $2a$12$…
boolean valid = bcrypt.matches(rawPassword, stored);
```

**Подводный камень:** хранить пароли в открытом виде (префикс `{noop}`) допустимо **только** в тестах и демках. В production это прямая утечка всех паролей при компрометации БД.

## Q9. Как настроить `form-based` аутентификацию?

Form-based вход — классическая схема для серверного web-приложения с сессиями: пользователь видит HTML-форму, отправляет логин и пароль POST-запросом, `Spring Security` создаёт сессию и кладёт в неё аутентификацию. Всё, что нужно настроить, — это блок `formLogin`, где указываются URL страницы входа, URL обработки и куда редиректить при успехе/ошибке.

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    return http
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/login", "/css/**").permitAll()
            .anyRequest().authenticated())
        .formLogin(form -> form
            .loginPage("/login")              // кастомная страница
            .loginProcessingUrl("/login")     // куда POST форма
            .defaultSuccessUrl("/dashboard")  // после успешного входа
            .failureUrl("/login?error=true")) // при ошибке
        .logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/login?logout"))
        .build();
}
```

`UsernamePasswordAuthenticationFilter` автоматически перехватывает `POST /login` и читает параметры `username` и `password` – поэтому именно так должны называться поля формы. Приложение обслуживает `GET /login` и отображает форму. Имена полей можно поменять через `.usernameParameter("email").passwordParameter("passcode")`, согласовав их с HTML. После успешного входа сохранённый в request cache запрос имеет приоритет над `/dashboard`. Флаг `defaultSuccessUrl("/dashboard", true)` делает редирект на dashboard обязательным. Пример формы для `Thymeleaf`:

```html
<form th:action="@{/login}" method="post">
    <input type="text" name="username" />
    <input type="password" name="password" />
    <button type="submit">Войти</button>
</form>
```

## Q10. Как настроить `HTTP Basic` аутентификацию?

> [!quiz-input]
> ```text
> Spring Security 6.5.11. HTTPS API требует HTTP Basic с realm "My API".
> Для обычного запроса без credentials требуется стандартный challenge.
> GET /api/profile приходит без Authorization и без X-Requested-With.
> Разберите ответ и способ передачи credentials в следующем запросе.
> ```

`HTTP Basic` — простейшая схема аутентификации: клиент передаёт логин и пароль в заголовке каждого запроса, без формы и без сессии. Сервер на закрытый ресурс отвечает `401` с заголовком `WWW-Authenticate`, и браузер показывает системное окно ввода. Включается одной строкой `httpBasic`.

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    return http
        .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        .httpBasic(basic -> basic.realmName("My API"))
        .build();
}
```

Учётные данные передаются в заголовке `Authorization: Basic <base64(user:pass)>`. Ключевой момент: `base64` — это **не шифрование**, а просто кодирование, поэтому без HTTPS пароль фактически летит в открытом виде. Отсюда правила применения:

- **Когда подходит:** внутренние API, machine-to-machine, простые интеграции — только поверх HTTPS.
- **Когда не стоит:** Basic передаёт пароль на каждом запросе. Сервер может отключить учётную запись или сменить пароль. Если клиенту нужен отдельный ограниченный срок и область доступа, используйте подходящую схему выдачи токенов, например OAuth 2.0.

Обычный запрос получает `401` с `WWW-Authenticate: Basic realm="My API"`. В Spring Security 6.5 стандартная настройка выделяет запросы с `X-Requested-With: XMLHttpRequest`: для них точка входа возвращает 401 без Basic challenge. Переданный в DSL собственный `AuthenticationEntryPoint` заменяет используемый обработчик, поэтому его заголовки зависят от реализации.

## Q11. (!) Как интегрировать `Spring Security` с `JWT`?

Идея JWT-аутентификации в том, чтобы сделать API **stateless**: вместо серверной сессии каждый запрос несёт самодостаточный подписанный токен, по которому сервер восстанавливает личность, ничего не храня у себя. Это упрощает горизонтальное масштабирование — любой узел кластера проверит токен сам.

В этом примере API принимает учётные данные только из явно установленного клиентом заголовка `Authorization: Bearer <token>`. Браузер не подставляет этот токен автоматически, а API не принимает аутентификационные cookie или HTTP Basic.

Схема состоит из двух частей: эндпоинт логина выдаёт токен, а фильтр на каждом последующем запросе его проверяет и наполняет `SecurityContext`.

```mermaid
sequenceDiagram
    participant Client
    participant AuthController
    participant JwtFilter
    participant SecurityContext
    participant API

    Client->>AuthController: POST /api/auth/login {username, password}
    AuthController->>AuthController: Проверка credentials
    AuthController-->>Client: 200 OK {accessToken, refreshToken}
    
    Client->>JwtFilter: GET /api/data (Authorization: Bearer <token>)
    JwtFilter->>JwtFilter: Парсинг и валидация JWT
    JwtFilter->>SecurityContext: Установка Authentication
    JwtFilter->>API: Продолжение цепочки
    API-->>Client: 200 OK {data}
```

В показанной цепочке CSRF отключён из-за выбранного способа предъявления токена. Политика `STATELESS` отдельно задаёт работу Spring Security без сессионного контекста. В Servlet Boot пользовательский фильтр уже объявлен бином. Отключаем его автоматическую регистрацию в контейнере через `org.springframework.boot.web.servlet.FilterRegistrationBean`. Вызов фильтра остаётся в цепочке Spring Security перед `UsernamePasswordAuthenticationFilter`.

```java
@Bean
FilterRegistrationBean<JwtAuthenticationFilter> jwtServletRegistration(
        JwtAuthenticationFilter jwtFilter) {
    var registration = new FilterRegistrationBean<>(jwtFilter);
    registration.setEnabled(false);
    return registration;
}

@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http,
        JwtAuthenticationFilter jwtFilter) throws Exception {
    return http
        .csrf(csrf -> csrf.disable())
        .sessionManagement(session -> 
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/api/auth/**").permitAll()
            .requestMatchers("/api/admin/**").hasRole("ADMIN")
            .anyRequest().authenticated())
        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
        .exceptionHandling(ex -> ex
            .authenticationEntryPoint((req, res, e) -> 
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED)))
        .build();
}
```

В листинге точка входа показывает только формирование статуса 401. Для Bearer challenge подключите обработчики из Q12 или Q26. Если refresh-токен браузер отправляет через cookie автоматически, для маршрута обновления нужна отдельная политика CSRF.

## Q12. (!) Как написать `JWT`-фильтр (`JwtAuthenticationFilter`)?

> [!quiz-input]
> ```text
> Spring Security 6.5.11. /api/data требует аутентификации.
> Порядок: SecurityContextHolderFilter → JwtAuthenticationFilter →
> AnonymousAuthenticationFilter → ExceptionTranslationFilter → AuthorizationFilter.
> На входе контекст пуст. Других способов подтверждения личности нет.
> Во фрагменте entryPoint соответствует BearerTokenAuthenticationEntryPoint фильтра.
> Для ExceptionTranslationFilter настроена своя Bearer-точка входа.
> Результаты декодера: <valid-jwt> принят, <expired-jwt> отклонён.
>
> try {
>     if (token != null) {
>         Authentication result = manager.authenticate(bearer(token));
>         context.setAuthentication(result);
>     }
> } catch (AuthenticationException failure) {
>     SecurityContextHolder.clearContext();
>     entryPoint.commence(request, response, failure);
>     return;
> }
> chain.doFilter(request, response);
>
> A: GET /api/data
> B: GET /api/data, Authorization: Bearer <valid-jwt>
> C: GET /api/data, Authorization: Bearer <expired-jwt>
> ```

**Разбор.** В Spring Security 6.5 штатный вариант для JWT — OAuth2 Resource Server. В собственном фильтре можно использовать те же компоненты извлечения, аутентификации и формирования отказа. В примере `AuthenticationManager` настроен с `JwtAuthenticationProvider` и `JwtDecoder`, который проверяет подпись, срок действия, issuer и audience по политике API.

```java
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final AuthenticationManager authenticationManager;
    private final BearerTokenResolver resolver = new DefaultBearerTokenResolver();
    private final AuthenticationEntryPoint entryPoint =
        new BearerTokenAuthenticationEntryPoint();

    @Override
    protected void doFilterInternal(HttpServletRequest request,
            HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        try {
            String token = resolver.resolve(request);
            if (token != null) {
                Authentication result = authenticationManager.authenticate(
                    new BearerTokenAuthenticationToken(token));
                SecurityContext context = SecurityContextHolder.createEmptyContext();
                context.setAuthentication(result);
                SecurityContextHolder.setContext(context);
            }
        } catch (AuthenticationException failure) {
            SecurityContextHolder.clearContext();
            entryPoint.commence(request, response, failure);
            return;
        }
        chain.doFilter(request, response);
    }
}
```

Без Bearer-токена фильтр продолжает цепочку с текущим контекстом. Для защищённого маршрута запрос без аутентификации может быть отклонён позднее, через настроенную точку входа. Ошибка разбора Bearer-заголовка или проверки токена обрабатывается в самом фильтре. `BearerTokenAuthenticationEntryPoint` формирует отказ и заголовок `WWW-Authenticate` по типу ошибки, например 401 с `invalid_token`. Вызов остальной цепочки находится за пределами этого обработчика ошибок.

В описанной цепочке зарегистрируйте отдельный экземпляр фильтра через `http.addFilterBefore(jwtFilter, AnonymousAuthenticationFilter.class)`. Настройте Bearer entry point для позднего отказа в `exceptionHandling`. При использовании Spring Boot избегайте второй регистрации того же фильтра в Servlet-контейнере. При использовании `oauth2ResourceServer(...)` эту работу выполняет штатный `BearerTokenAuthenticationFilter`.

Для A собственный фильтр пропускает запрос без подтверждённой личности. В цепочке может появиться `AnonymousAuthenticationToken`, которого недостаточно для `authenticated()`; на поздний отказ отвечает точка входа `ExceptionTranslationFilter`. В B фильтр устанавливает успешную аутентификацию и запрос проходит правило маршрута. В C фильтр сам завершает запрос через свой entry point. `ExceptionTranslationFilter` расположен позже и в этой ветке не вызывается.

## Q13. Как реализовать endpoint выдачи `JWT`-токена?

Эндпоинт логина делает три вещи: проверяет логин и пароль через `AuthenticationManager`, и если они верны — генерирует пару токенов и отдаёт клиенту. Короткоживущий access-токен идёт в каждый запрос, долгоживущий refresh-токен — только для обновления (см. Q14). Саму проверку учётных данных не пишут руками — её делегируют `AuthenticationManager`, который под капотом задействует `UserDetailsService` и `PasswordEncoder`.

```java
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final AccessTokens accessTokens;
    private final RefreshGrants refreshGrants;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.username(), request.password()));

        UserDetails user = (UserDetails) auth.getPrincipal();
        String accessToken = accessTokens.issueForOrdersApi(user, Duration.ofMinutes(15));
        String refreshToken = refreshGrants.open(user.getUsername(), Duration.ofDays(7));

        return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken));
    }
}

record AuthRequest(String username, String password) {}
record AuthResponse(String accessToken, String refreshToken) {}
```

В примере `AuthenticationManager` использует DAO-провайдер с `UserDetailsService`, а успешный `Authentication` содержит `UserDetails` в `principal`. При подключении внешнего провайдера из Q6 согласуйте тип principal с контрактом выдачи. Сервис обслуживает одного заранее известного клиента. `AccessTokens` выпускает подписанный JWT с `iss` из конфигурации, `sub` пользователя, `aud=orders-api` и обязательным `exp`. API проверяет эти поля по своей политике. `RefreshGrants` возвращает случайный непрозрачный секрет, а на сервере сохраняет его хеш, пользователя, идентификатор клиента, срок и статус grant. Этот секрет не имеет формата JWT и принимается только endpoint обновления. Для нескольких клиентов grant привязывают к уже установленной личности клиента. OAuth2-выдачу лучше реализовать средствами Authorization Server. [RFC 8725 §3.12](https://www.rfc-editor.org/rfc/rfc8725.html#section-3.12)

Чтобы инжектить `AuthenticationManager` в контроллер, в `Spring Security 6` его нужно явно достать из `AuthenticationConfiguration` и объявить бином:

```java
@Bean
public AuthenticationManager authenticationManager(
        AuthenticationConfiguration config) throws Exception {
    return config.getAuthenticationManager();
}
```

## Q14. Как реализовать refresh-токен?

Refresh-токен решает дилемму JWT: access-токен делают короткоживущим (15 минут), чтобы ограничить ущерб от кражи, но заставлять пользователя логиниться каждые 15 минут — неприемлемо. Долгоживущий refresh-токен позволяет тихо получить новый access-токен без повторного ввода логина и пароля.

Главный компромисс — отзываемость. Выбор подхода — это выбор между простотой и контролем:

| Подход | Плюсы | Минусы |
|--------|-------|--------|
| JWT refresh-токен | Stateless | Нельзя отозвать до истечения |
| Refresh-токен в БД | Можно отозвать, ротировать | Запрос к БД при каждом обновлении |
| HttpOnly cookie | JavaScript не может прочитать cookie | Браузер прикладывает cookie автоматически, нужна CSRF-защита |

```java
@PostMapping("/refresh")
public ResponseEntity<AuthResponse> refresh(@RequestBody RefreshRequest request) {
    return refreshGrants.rotateForConfiguredClient(
            request.refreshToken(), accessTokens)
        .map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
}

record RefreshRequest(String refreshToken) {}
```

`rotateForConfiguredClient` обозначает прикладную операцию для того же клиента, что и в Q13. Она ищет grant по хешу предъявленного секрета, проверяет клиента, срок и состояние grant, а также статус учётной записи по политике приложения. Успешная операция фиксирует ротацию в хранилище до отправки новой пары клиенту. Access JWT из Q13 не соответствует записи refresh grant. В варианте без ротации проверки grant те же, но ответ содержит только новый access-токен и старый refresh остаётся действующим.

При ротации сервер атомарно погашает старый refresh-токен и выпускает новый, сохраняя связь в рамках одного grant. Повторное предъявление погашенного токена позволяет обнаружить повторное использование и отозвать действующий refresh-токен этого grant. Для публичных OAuth-клиентов RFC 9700 §4.14.2 требует ротацию либо привязку refresh-токена к отправителю.

Пример времени: access выдан в 10:00 со сроком до 10:15, refresh успешно заменён в 10:05. Само погашение старого refresh не отзывает старый access. Если API проверяет JWT локально и у него нет отдельной проверки отзыва, access остаётся пригодным до `exp` с учётом настроенного допуска часов.

**Рекомендация:** для отзываемых токенов храните refresh-токены в БД или `Redis` и проверяйте их при каждом обновлении — чисто stateless JWT-refresh нельзя отозвать до истечения срока. Подробнее об OAuth2-потоках — в [вопросах по OAuth2](../../security/oauth2-interview.md).

## Q15. (!) Как настроить `OAuth2 Login` (вход через `Google`/`GitHub`)?

`OAuth2 Login` делает приложение **OAuth2-клиентом**: пользователь логинится не паролем у вас, а через внешнего провайдера (Google, GitHub), который после согласия возвращает данные о пользователе. Вы не храните и не видите его пароль — только токен и профиль. `Spring Security` реализует весь Authorization Code flow за вас: редирект к провайдеру, обмен кода на токен, загрузку профиля. Остаётся прописать `client-id`/`client-secret` и при желании — что делать с пользователем после входа.

Конфигурация регистраций провайдеров в `application.yml`:

```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          google:
            client-id: ${GOOGLE_CLIENT_ID}
            client-secret: ${GOOGLE_CLIENT_SECRET}
            scope: openid, email, profile
          github:
            client-id: ${GITHUB_CLIENT_ID}
            client-secret: ${GITHUB_CLIENT_SECRET}
            scope: read:user, user:email
```

Конфигурация `SecurityFilterChain`:

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http, ExternalIdentities identities) throws Exception {
    return http
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/", "/login/**").permitAll()
            .anyRequest().authenticated())
        .oauth2Login(oauth2 -> oauth2
            .userInfoEndpoint(userInfo -> userInfo
                .oidcUserService(googleOidcUsers(identities))
                .userService(githubOAuth2Users(identities))))
        .build();
}
```

Штатная страница входа показывает ссылки на регистрации. При настройке `loginPage("/login")` приложение должно само отдать страницу по `GET /login` со ссылками `/oauth2/authorization/google` и `/oauth2/authorization/github`.

Два делегата загружают профили своими протоколами. `ExternalIdentities` обозначает сервис приложения с методами `resolveOidc(String issuer, String subject)` и `resolveGitHub(String id)`, которые находят или создают локальную запись по внешнему ключу:

```java
OAuth2UserService<OidcUserRequest, OidcUser> googleOidcUsers(ExternalIdentities identities) {
    var delegate = new OidcUserService();
    return request -> {
        OidcUser user = delegate.loadUser(request);
        identities.resolveOidc(user.getIssuer().toString(), user.getSubject());
        return user;
    };
}

OAuth2UserService<OAuth2UserRequest, OAuth2User> githubOAuth2Users(ExternalIdentities identities) {
    var delegate = new DefaultOAuth2UserService();
    return request -> {
        OAuth2User user = delegate.loadUser(request);
        identities.resolveGitHub(user.getName()); // для регистрации GitHub principal name берётся из id
        return user;
    };
}
```

Ключ Google с `openid` состоит из `(iss, sub)`. Ключ GitHub включает пространство имён GitHub и ID пользователя. Email может измениться, совпасть между провайдерами или отсутствовать в профиле GitHub. Совпадение email само по себе не связывает учётные записи. Привязку выполняют отдельно, подтверждая владение текущей локальной и новой внешней учётной записью. [OIDC Core §5.7](https://openid.net/specs/openid-connect-core-1_0.html#ClaimStability)

## Q16. Как настроить `Spring Security` как `OAuth2 Resource Server`?

Resource Server — это роль приложения, которое **само не логинит** пользователей, а только принимает уже выданные кем-то `Bearer`-токены и проверяет их. Типичный случай: микросервис за внешним IdP (Keycloak, Auth0). Приложению достаточно знать, где взять публичные ключи провайдера, — подпись токена оно проверит локально, без обращения к IdP на каждый запрос.

Для Boot 3.5 с автоматически настроенным декодером задаём ожидаемые issuer и audience. Явный URL JWKS убирает запрос к metadata для discovery, а `issuer-uri` продолжает задавать проверку `iss`:

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: https://auth.example.com/realms/my-realm
          jwk-set-uri: https://auth.example.com/realms/my-realm/protocol/openid-connect/certs
          audiences: orders-api
```

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    return http
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/public/**").permitAll()
            .anyRequest().authenticated())
        .oauth2ResourceServer(oauth2 -> oauth2
            .jwt(jwt -> jwt
                .jwtAuthenticationConverter(jwtAuthConverter())))
        .build();
}

// Маппинг claims → GrantedAuthority
@Bean
public JwtAuthenticationConverter jwtAuthConverter() {
    var converter = new JwtGrantedAuthoritiesConverter();
    converter.setAuthoritiesClaimName("roles");
    converter.setAuthorityPrefix("ROLE_");
    
    var jwtConverter = new JwtAuthenticationConverter();
    jwtConverter.setJwtGrantedAuthoritiesConverter(converter);
    return jwtConverter;
}
```

`JwtAuthenticationConverter` здесь решает частую проблему: провайдер кладёт роли в свой claim (например, `roles`), а `Spring Security` по умолчанию ждёт `scope`. Конвертер переопределяет, из какого claim брать права и какой префикс добавлять (`ROLE_`), чтобы заработали `hasRole(...)`. Саму подпись токена `Spring Security` валидирует автоматически по ключам с JWKS-endpoint провайдера.

Один `jwk-set-uri` задаёт источник ключей. Ожидаемого issuer он не задаёт. При собственном `JwtDecoder` проверки issuer, audience и обязательных claims включают в сам декодер. Если политика требует присутствия `exp`, дополнительно проверьте это требование: проверка времени у стандартного валидатора и обязательность claim являются отдельными настройками. [Spring Security 6.5, JWT](https://docs.spring.io/spring-security/reference/6.5/servlet/oauth2/resource-server/jwt.html)

## Q17. (!) Как настроить авторизацию по URL-паттернам?

URL-авторизация — это правила вида «такой путь доступен таким ролям», задаваемые в `authorizeHttpRequests`. Это самый грубый, но самый быстрый уровень защиты: проверка идёт в фильтре, до контроллера. Правила можно различать по пути, по HTTP-методу и по конкретному authority.

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    return http
        .authorizeHttpRequests(auth -> auth
            // Публичные ресурсы
            .requestMatchers("/", "/login", "/register").permitAll()
            .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
            
            // По ролям
            .requestMatchers("/api/admin/**").hasRole("ADMIN")
            .requestMatchers("/api/moderator/**").hasAnyRole("ADMIN", "MODERATOR")
            
            // По HTTP-методу
            .requestMatchers(HttpMethod.GET, "/api/articles/**").permitAll()
            .requestMatchers(HttpMethod.POST, "/api/articles/**").hasRole("AUTHOR")
            .requestMatchers(HttpMethod.DELETE, "/api/articles/**").hasRole("ADMIN")
            
            // По authority (без префикса ROLE_)
            .requestMatchers("/api/reports/**").hasAuthority("REPORT_VIEW")
            
            // Всё остальное — только для аутентифицированных
            .anyRequest().authenticated())
        .build();
}
```

**Главный подводный камень – порядок.** `requestMatchers` проверяются сверху вниз, и **первое совпадение выигрывает**. Ранний широкий matcher может перекрыть более узкое правило. Попытку добавить matcher после `anyRequest()` DSL отклоняет при сборке конфигурации, поэтому это правило ставят последним.

Различия по типу проверки:

- `hasRole("ADMIN")` ожидает authority с префиксом `ROLE_` (`ROLE_ADMIN`) и добавляет его сам.
- `hasAuthority("REPORT_VIEW")` сверяет authority дословно, без префикса.

В Security 6.5 строковый `requestMatchers` может выбрать `MvcRequestMatcher` при наличии Spring MVC и соответствующего servlet-контекста. В Security 7 DSL использует `PathPatternRequestMatcher`. Для явного выбора в 6.5 можно передать объект `PathPatternRequestMatcher.withDefaults().matcher("/api/admin/**")`. Пути задаются без context path. [Руководство по миграции на Security 7](https://docs.spring.io/spring-security/reference/6.5/migration-7/web.html)

## Q18. (!) Как работают `@PreAuthorize`, `@PostAuthorize` и `@Secured`?

Method security переносит проверку прав с уровня URL на уровень **методов сервиса** — там, где есть доступ к параметрам и результату вызова. Работает через AOP-прокси: перед (или после) вызовом метода `Spring` вычисляет условие, и если оно ложно — бросает `AccessDeniedException`. Это даёт более тонкий контроль, чем URL-правила, и защищает метод независимо от того, откуда его вызвали.

Сначала method security надо включить (`@EnableMethodSecurity` в `Spring Security 6+` заменил старый `@EnableGlobalMethodSecurity`):

```java
@Configuration
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true)
public class MethodSecurityConfig {
}
```

Примеры использования:

```java
@Service
public class ArticleService {

    // Проверка ДО вызова метода
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteArticle(Long id) { ... }

    // SpEL с параметрами метода
    @PreAuthorize("#userId == authentication.principal.id")
    public UserProfile getProfile(Long userId) { ... }

    // Проверка ПОСЛЕ вызова (доступ к returnObject)
    @PostAuthorize("returnObject.author == authentication.name")
    public Article findArticle(Long id) { ... }

    // Комбинация условий
    @PreAuthorize("hasRole('ADMIN') or @articleSecurity.isOwner(#id, authentication)")
    public void updateArticle(Long id, ArticleDto changes) { ... }

    // @Secured — упрощённый вариант (без SpEL)
    @Secured({"ROLE_ADMIN", "ROLE_MODERATOR"})
    public void moderateContent(Long id) { ... }

    // @RolesAllowed — JSR-250 аналог @Secured
    @RolesAllowed("ADMIN")
    public List<User> getAllUsers() { ... }
}
```

| Аннотация | SpEL | Когда проверяет | Доступ к результату |
|-----------|------|-----------------|---------------------|
| `@PreAuthorize` | Да | До вызова | Нет |
| `@PostAuthorize` | Да | После вызова | `returnObject` |
| `@Secured` | Нет | До вызова | Нет |
| `@RolesAllowed` | Нет | До вызова | Нет |

**Как выбрать:** `@PreAuthorize` — рабочая лошадка, его SpEL покрывает почти всё (роли, параметры, поля объектов). `@PostAuthorize` берут, только когда права зависят от результата, которого до вызова ещё нет. `@Secured`/`@RolesAllowed` — для простейшей проверки роли без SpEL.

**Подводный камень AOP-прокси:** аннотация не сработает при вызове метода **изнутри того же бина** (self-invocation) — вызов идёт мимо прокси. Защищаемый метод должен вызываться извне, через бин.

В примере имена параметров `#id` и `#userId` доступны при компиляции с `-parameters`. Для записи проверка читает владельца из доверенного источника по ID. Если право может измениться между проверкой и записью, сама операция хранения также ограничивает изменение актуальным условием доступа, как в Q20.

## Q19. Как использовать `@PreFilter` и `@PostFilter`?

> [!quiz-input]
> ```text
> Spring Security 6.5.11, @EnableMethodSecurity и стандартный expression handler.
> Сервис вызывают через прокси. Вход preview: изменяемый ArrayList с документами
> alice и bob. Текущий пользователь alice. Отдельный метод возвращает список
> тех же документов из БД. Требуется показать только документы пользователя
> в preview и в ответе. Как различаются точки фильтрации?
> ```

Если `@PreAuthorize`/`@PostAuthorize` принимают решение «всё или ничего» для всего вызова, то `@PreFilter` и `@PostFilter` работают тоньше — **отсеивают отдельные элементы коллекции** по доступу. `@PreFilter` чистит входную коллекцию перед вызовом метода, `@PostFilter` — возвращаемую после. Внутри выражения текущий элемент доступен как `filterObject`.

```java
@Service
public class DocumentService {

    @PreFilter("filterObject.owner == authentication.name")
    public List<Document> preview(List<Document> candidates) {
        return List.copyOf(candidates);
    }

    @PostFilter("filterObject.owner == authentication.name")
    public List<Document> findAll() {
        return documentRepository.findAll();
    }
}
```

В 6.5.11 `@PreFilter` для изменяемой коллекции меняет переданный контейнер перед вызовом метода. Если коллекция неизменяема, стандартный handler может вернуть отфильтрованную копию, но pre-interceptor этой версии игнорирует возвращённое значение. Массив в аргументе pre-interceptor явно отклоняет. `@PostFilter` использует возвращённый handler контейнер, поэтому для результата копия коллекции или новый массив объектов могут дойти до вызывающего кода. Для Map выражение видит `Map.Entry`; для нескольких аргументов задайте `filterTarget`. [PreFilter 6.5.11](https://github.com/spring-projects/spring-security/blob/6.5.11/core/src/main/java/org/springframework/security/authorization/method/PreFilterAuthorizationMethodInterceptor.java) · [Handler 6.5.11](https://github.com/spring-projects/spring-security/blob/6.5.11/core/src/main/java/org/springframework/security/access/expression/method/DefaultMethodSecurityExpressionHandler.java)

Массовое удаление проверяет доступ к строкам независимо от типа входной коллекции. Вариант для политики «удалить только свои»: в транзакции выполнить `DELETE FROM document WHERE id IN (:ids) AND owner_id = :currentOwner`. Идентификатор владельца берётся из аутентифицированного principal. Для политики «всё или ничего» сравните число удалённых строк с числом уникальных ID и откатите транзакцию при несовпадении.

**Подводный камень `@PostFilter`:** метод сначала достаёт **все** записи из БД, и только потом `Spring` отсеивает лишние в памяти. На большой выборке это и лишняя нагрузка на БД, и зря потраченная память — для таких случаев фильтруйте прямо в SQL-запросе (по `WHERE owner = :user`), а не аннотацией.

## Q20. Как реализовать доступ на основе данных (domain object security)?

Domain object security — это авторизация на уровне **конкретного экземпляра**, а не типа: «пользователь может редактировать только *свои* статьи». Ролей здесь недостаточно — решение зависит от данных самого объекта (кто владелец). В `Spring Security` это решают двумя способами в порядке роста сложности.

**Вариант 1 — вызов своего бина в SpEL `@PreAuthorize`.** Самый прямой путь: выносим проверку в метод бина и зовём его из выражения через `@beanName`.

```java
@PreAuthorize("@articleSecurity.isOwner(#id, authentication)")
public Article updateArticle(Long id, ArticleDto dto) { ... }

@Component("articleSecurity")
@RequiredArgsConstructor
public class ArticleSecurity {
    private final ArticleRepository articleRepository;
    public boolean isOwner(Long articleId, Authentication auth) {
        return articleRepository.existsByIdAndAuthor(articleId, auth.getName());
    }
}
```

**Вариант 2 — `PermissionEvaluator`.** Более стандартизированный путь: реализуем единый `PermissionEvaluator` и вызываем встроенную функцию `hasPermission(...)`. Удобно, когда проверок прав на объекты много и хочется единую точку логики.

```java
@PreAuthorize("hasPermission(#id, 'Article', 'WRITE')")
public void editArticle(Long id) { ... }

@Component
@RequiredArgsConstructor
public class CustomPermissionEvaluator implements PermissionEvaluator {
    private final PermissionRepository permissionRepository;

    @Override
    public boolean hasPermission(Authentication auth, Object target, Object permission) {
        return target instanceof Article article
            && hasPermission(auth, article.getId(), "Article", permission);
    }

    @Override
    public boolean hasPermission(Authentication auth, 
            Serializable targetId, String targetType, Object permission) {
        return targetId instanceof Long id && "Article".equals(targetType)
            && permission instanceof String action
            && permissionRepository.exists(auth.getName(), id, targetType, action);
    }
}
```

Зарегистрируйте этот evaluator в `static @Bean` типа `MethodSecurityExpressionHandler`, как в Q33. Примеры предполагают `-parameters`. Если владелец может измениться между проверкой и записью, ограничьте сам `UPDATE` условием `WHERE id = :id AND author = :currentUser` и обработайте ноль изменённых строк как отсутствие доступной записи. Имя в `currentUser` получает сервер из контекста.

**Когда что брать:** вариант 1 — для точечных проверок «свой/чужой»; вариант 2 — когда таких проверок много и нужна единая точка. Для полноценных ACL-сценариев (наследование прав, разрешения на иерархии объектов) существует отдельный модуль `spring-security-acl` с таблицами разрешений в БД — но он тяжёлый, и без реальной потребности его обычно не берут.

## Q21. (!) Как настроить `CORS` в `Spring Security`?

CORS (Cross-Origin Resource Sharing) – браузерный механизм, который ограничивает кросс-origin доступ JavaScript к ответу. Для запросов с preflight он также решает, отправит ли браузер основной запрос. Чтобы разрешить такие запросы, сервер должен явно перечислить доверенные origin, методы и заголовки. В `Spring Security` это делается через `CorsConfigurationSource`, который подключается вызовом `cors(...)`.

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    return http
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        .oauth2ResourceServer(oauth -> oauth.jwt(Customizer.withDefaults()))
        .build();
}

@Bean
public CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration config = new CorsConfiguration();
    config.setAllowedOrigins(List.of(
        "https://frontend.example.com",
        "http://localhost:3000"));
    config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
    config.setAllowedHeaders(List.of("Authorization", "Content-Type"));
    config.setExposedHeaders(List.of("X-Total-Count"));
    config.setAllowCredentials(true);
    config.setMaxAge(3600L);  // кэш preflight на 1 час

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/api/**", config);
    return source;
}
```

**Ключевой нюанс с preflight.** Перед «сложным» кросс-доменным запросом браузер шлёт предварительный `OPTIONS`-запрос **без** учётных данных. Если бы он проходил аутентификацию, то получал бы `401` и реальный запрос вообще не отправлялся. Поэтому `CorsFilter` обязан стоять **до** аутентификации — при вызове `cors(...)` внутри `HttpSecurity` `Spring` расставляет фильтры в правильном порядке сам.

**Тонкости настройки:**

- Spring Framework отклоняет сочетание `allowCredentials(true)` и `allowedOrigins("*")` через `IllegalArgumentException`. Укажите доверенные origins явно. Если нужны шаблоны, используйте `allowedOriginPatterns` с ограниченным набором доверенных адресов.
- `exposedHeaders` нужен, чтобы JS мог прочитать нестандартные заголовки ответа (например, `X-Total-Count`).
- `maxAge` кэширует результат preflight, снижая число `OPTIONS`-запросов.

Можно описать CORS через `@CrossOrigin` в MVC. В этом листинге security-цепочка явно использует свой `CorsConfigurationSource`, поэтому preflight оценивается по заданной в нём политике. Подробнее о безопасности веб-приложений – в [вопросах по безопасности приложений](../../security/application-security-interview.md).

В примере настроен `JwtDecoder`, как в Q16. Допустимый preflight для GET с запрашиваемым заголовком `Authorization` получает нужные CORS-заголовки без аутентификации. Затем отдельный GET с отклонённым Bearer-токеном получает отказ аутентификации. Простой кросс-origin запрос может быть отправлен без preflight. При недопустимом origin браузер ограничит чтение ответа, поэтому CORS не заменяет правила прав и CSRF-защиту.

## Q22. (!) Как работает `CSRF`-защита и когда её отключать?

CSRF использует учётные данные, которые браузер прикладывает автоматически, например сессионную cookie или сохранённые HTTP Basic credentials. Spring Security по умолчанию требует CSRF-токен для небезопасных методов, таких как `POST`, `PUT` и `DELETE`.

API ниже принимает только явно выставленный `Authorization: Bearer ...`. Web-часть использует form login и сессионную cookie. `securityMatcher` ограничивает каждую цепочку своим набором запросов, а `@Order` задаёт порядок их проверки. Маршруты примера находятся под `/api/**` и `/web/**`.

```java
@Bean
@Order(1)
SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
    return http
        .securityMatcher("/api/**")
        .csrf(AbstractHttpConfigurer::disable)
        .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        .oauth2ResourceServer(oauth -> oauth.jwt(Customizer.withDefaults()))
        .build();
}

@Bean
@Order(2)
SecurityFilterChain webFilterChain(HttpSecurity http) throws Exception {
    return http
        .securityMatcher("/web/**")
        .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        .formLogin(form -> form.loginPage("/web/login")
            .loginProcessingUrl("/web/login").permitAll())
        .logout(logout -> logout.logoutUrl("/web/logout"))
        .build();
}
```

Приложение предоставляет страницу `GET /web/login`. Если есть маршруты вне этих двух областей, требуется отдельная цепочка для их защиты.

| Сценарий | CSRF |
|----------|------|
| Сессионная аутентификация (cookie) | **Включён** (обязательно) |
| JWT в заголовке Authorization | **Отключён** (токен не отправляется автоматически) |
| OAuth2 client (cookie-based) | **Включён** |
| Public API без аутентификации | **Отключён** |

Отсюда правило: **отключайте CSRF на маршрутах, где браузер не может автоматически предъявить принимаемые сервером учётные данные.** В `Thymeleaf` CSRF-токен подставляется в форму автоматически при использовании `th:action`, поэтому для серверных приложений защита почти бесплатна. Подробнее об атаках — в [OWASP Top 10](../../security/owasp-top10-interview.md).

## Q23. Как управлять сессиями (session management)?

Блок `sessionManagement` управляет тем, когда создаётся HTTP-сессия и как защищаются её жизненный цикл. Три практически важных вещи: политика создания (нужна ли сессия вообще), ограничение числа одновременных сессий на пользователя и защита от **session fixation** — атаки, когда злоумышленник навязывает жертве заранее известный ID сессии.

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    return http
        .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        .formLogin(form -> form.permitAll())
        .sessionManagement(session -> {
            session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED);
            session.sessionFixation(fixation -> fixation.migrateSession());
            session.invalidSessionUrl("/login?invalid");
            session.maximumSessions(1)
                .maxSessionsPreventsLogin(true)
                .expiredUrl("/login?expired");
        })
        .build();
}

@Bean
public HttpSessionEventPublisher httpSessionEventPublisher() {
    return new HttpSessionEventPublisher();
}
```

Это конфигурация для Servlet-приложения Spring Boot с настроенным источником пользователей и стандартным локальным `SessionRegistryImpl`. Boot регистрирует бин listener в Servlet-контейнере. События уничтожения сессии позволяют реестру удалить запись при выходе или таймауте. При активной первой сессии второй вход отклоняется. После уничтожения первой сессии и обработки события лимит снова допускает вход. `expiredUrl` относится к сессии, помеченной истёкшей политикой concurrent sessions; отсутствующий или уже недействительный ID обрабатывается отдельно через `invalidSessionUrl`.

`migrateSession()` при входе выдаёт новый ID сессии и переносит в неё атрибуты — старый навязанный ID становится бесполезным. Это и есть защита от session fixation.

Политики создания сессий:

| Политика | Описание |
|----------|----------|
| `ALWAYS` | Всегда создавать сессию |
| `IF_REQUIRED` | Создавать при необходимости (по умолчанию) |
| `NEVER` | Не создавать, но использовать если есть |
| `STATELESS` | Никогда (для JWT/REST API) |

Для JWT-API ставят `STATELESS` – тогда `Spring Security` не создаёт и не читает сессию вовсе, что и нужно для масштабируемого stateless-сервиса. Сам код приложения при этом всё ещё может создать HTTP-сессию. Таймаут сессии (для сессионных приложений) настраивается в `application.yml`:

```yaml
server:
  servlet:
    session:
      timeout: 30m
```

## Q24. Как настроить `Remember Me`?

`Remember Me` оставляет пользователя залогиненным после закрытия браузера и истечения сессии — за счёт отдельной долгоживущей cookie. При следующем визите `Spring Security` восстанавливает аутентификацию по этой cookie, не спрашивая пароль. Включается блоком `rememberMe`.

Есть два механизма хранения. По умолчанию – **hash-based**: cookie содержит имя, срок и подпись, рассчитанную с учётом хеша пароля и `key`. Смена пароля меняет ожидаемую подпись и инвалидирует такую cookie. Надёжнее – **persistent tokens**: токены хранятся в БД (`JdbcTokenRepositoryImpl`), что позволяет их отзывать и ротировать.

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http, UserDetailsService userDetailsService,
        PersistentTokenRepository tokens, @Value("${app.remember-me.key}") String key) throws Exception {
    return http
        .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        .formLogin(Customizer.withDefaults())
        .rememberMe(remember -> remember
            .key(key)
            .tokenValiditySeconds(604800)  // 7 дней
            .userDetailsService(userDetailsService)
            // Для хранения в БД (persistent tokens):
            .tokenRepository(tokens))
        .build();
}

@Bean
public PersistentTokenRepository persistentTokenRepository(DataSource dataSource) {
    JdbcTokenRepositoryImpl repo = new JdbcTokenRepositoryImpl();
    repo.setDataSource(dataSource);
    return repo;
}
```

Чтобы пользователь мог включить эту опцию, в форме входа нужен чекбокс с `name="remember-me"` — `Spring Security` ищет именно этот параметр. **Подводный камень безопасности:** Remember-Me снижает защиту (украденная cookie = доступ без пароля), поэтому критичные операции стоит требовать переаутентификации, даже если пользователь «запомнен».

Для JDBC заведите таблицу миграцией до запуска приложения. Ниже схема для `JdbcTokenRepositoryImpl` в Security 6.5:

```sql
CREATE TABLE persistent_logins (
    username VARCHAR(64) NOT NULL,
    series VARCHAR(64) PRIMARY KEY,
    token VARCHAR(64) NOT NULL,
    last_used TIMESTAMP NOT NULL
);
```

Храните `app.remember-me.key` в конфигурации секретов. Правило `fullyAuthenticated()` исключает вход через remember-me и анонимную аутентификацию. Если операции нужен свежий парольный вход, отдельно проверяйте возраст или тип подтверждения.

## Q25. Как обеспечить безопасность сессий в кластере?

Проблема кластера: по умолчанию сессия живёт в памяти одного узла. Если балансировщик отправит следующий запрос на другой узел, тот о сессии ничего не знает — пользователя «разлогинит». Два решения: либо вынести сессии в общее внешнее хранилище, либо вовсе отказаться от сессий.

**Решение 1 — общее хранилище сессий через `Spring Session`** (обычно `Redis`). Все узлы читают и пишут сессии в один `Redis`, поэтому любой из них обслужит запрос:

```yaml
# Spring Boot 3.5: spring-session-data-redis и spring-boot-starter-data-redis
spring:
  session:
    timeout: 30m
  data:
    redis:
      host: redis.internal
      port: 6379
```

Boot 3.5 выбирает Redis-хранилище по доступному модулю. Для ручной настройки вместо автонастройки можно использовать `@EnableRedisHttpSession(maxInactiveIntervalInSeconds = 1800)`.

`SecurityContext` сериализуется в `Redis` вместе с сессией, и при запросе на любой узел восстанавливается по cookie `SESSION`. Плюс — привычная сессионная модель работает в кластере прозрачно; минус — внешняя зависимость и сериализация на каждый запрос.

Общий репозиторий сессий сам по себе не делает локальный `SessionRegistryImpl` общим. Для кластерного учёта используйте `SpringSessionBackedSessionRegistry` с индексируемым репозиторием. Если нужен строгий лимит при одновременных входах, проверку и резервирование места надо согласовать между узлами. [Spring Session](spring-session-interview.md)

**Решение 2 — stateless-архитектура с `JWT`.** Сессий нет вообще: каждый запрос несёт самодостаточный токен, проверяемый локально на любом узле. Кластеризация сессий не нужна, но появляется своя цена — отозвать ещё не истёкший токен нельзя, поэтому для этого заводят blacklist (например, в `Redis`).

## Q26. Как обработать ошибки аутентификации и авторизации?

На защищённом HTTP API точка входа `AuthenticationEntryPoint` формирует запрос на аутентификацию. Если подтверждённая личность есть, но прав недостаточно, применяется `AccessDeniedHandler`. Для формы входа могут использоваться редиректы. Для HTTP 401 требуется challenge в `WWW-Authenticate`. [RFC 9110 §15.5.2](https://www.rfc-editor.org/rfc/rfc9110.html#section-15.5.2)

> [!quiz-input]
> ```text
> GET /api/reports/summary в Bearer API требует authority SCOPE_reports.read.
> Контроллер при вызове возвращает 200. Проверки на уровне метода нет.
> Три независимых запроса: без токена, с действительным токеном без нужного
> scope и с действительным токеном, у которого scope содержит reports.read.
> Настроен стандартный маппинг scope в authorities с префиксом SCOPE_.
> Кроме Resource Server других способов входа в этой цепочке нет.
> ```

Пример для Bearer API. Публичный код имеет фиксированное значение. Клиент не получает сообщение исходного исключения.

```java
@Bean
SecurityFilterChain api(HttpSecurity http, ObjectMapper json) throws Exception {
    var bearer = new BearerTokenAuthenticationEntryPoint();
    AuthenticationEntryPoint entryPoint = (request, response, failure) -> {
        // Общий публичный challenge без диагностических данных из failure
        bearer.commence(request, response,
            new InsufficientAuthenticationException("Bearer authentication required"));
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        json.writeValue(response.getOutputStream(), Map.of("code", "UNAUTHENTICATED"));
    };
    AccessDeniedHandler denied = (request, response, failure) -> {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        json.writeValue(response.getOutputStream(), Map.of("code", "ACCESS_DENIED"));
    };

    return http
        .authorizeHttpRequests(auth -> auth
            .requestMatchers(HttpMethod.GET, "/api/reports/summary")
            .hasAuthority("SCOPE_reports.read")
            .anyRequest().authenticated())
        .exceptionHandling(errors -> errors
            .authenticationEntryPoint(entryPoint).accessDeniedHandler(denied))
        .oauth2ResourceServer(oauth -> oauth
            .jwt(Customizer.withDefaults()).authenticationEntryPoint(entryPoint))
        .build();
}
```

`ExceptionTranslationFilter` обрабатывает отказ ниже по цепочке, например при обращении без токена. Штатный Bearer-фильтр может завершить запрос сам при ошибке credentials. Поэтому общий entry point в примере настроен и на цепочку, и на фильтр Resource Server. Для GET без токена ожидаются 401, `WWW-Authenticate: Bearer` и JSON с `UNAUTHENTICATED`. Действительный токен без `reports.read` даёт 403 с `ACCESS_DENIED`. Токен с `reports.read` допускает вызов контроллера и даёт 200. Первые два запроса до контроллера не доходят. Политика примера намеренно выдаёт один публичный код для отказов аутентификации. Если API различает ошибки протокола Bearer, сопоставляйте их с публичным набором кодов и допускайте штатные статусы и поля challenge, например `invalid_token` для отклонённого токена. Приведённый JSON-обработчик 403 использует минимальный контракт приложения. Для стандартного Bearer-ответа с `insufficient_scope` применяют `BearerTokenAccessDeniedHandler`.

## Q27. (!) Как защитить `REST API` с помощью `Spring Security`?

Защита REST API – это сборка из уже разобранных кирпичиков в одну stateless-конфигурацию. Маршруты этой цепочки принимают только явно заданный Bearer-заголовок. Поэтому в ней можно отключить CSRF. `STATELESS` отдельно запрещает сохранять и восстанавливать контекст безопасности через HTTP-сессию. Для ошибок используется контракт Q26. Ниже – типовой каркас, который дальше дополняется деталями под проект.

```java
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class RestSecurityConfig {

    @Bean
    FilterRegistrationBean<JwtAuthenticationFilter> jwtServletRegistration(
            JwtAuthenticationFilter jwtFilter) {
        var registration = new FilterRegistrationBean<>(jwtFilter);
        registration.setEnabled(false);
        return registration;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
            JwtAuthenticationFilter jwtFilter) throws Exception {
        return http
            .securityMatcher("/api/**")
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(corsConfig()))
            .sessionManagement(s -> 
                s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/public/**").permitAll()
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated())
            .addFilterBefore(jwtFilter, 
                UsernamePasswordAuthenticationFilter.class)
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint(customEntryPoint())
                .accessDeniedHandler(customAccessDeniedHandler()))
            .build();
    }
}
```

Чек-лист безопасности REST API:

1. `CSRF` отключён только для цепочки, принимающей явный Bearer-заголовок. Cookie и Basic credentials для этих маршрутов не используются.
2. `CORS` настроен по whitelist origins, а не `*`
3. `STATELESS` задаёт работу Spring Security без сессионного контекста. Прикладное хранилище и состояние refresh grant остаются отдельными.
4. `JWT`-фильтр выполняет аутентификацию на каждом запросе
5. `@PreAuthorize` добавляет авторизацию на уровне методов поверх URL-правил
6. Кастомные `401`/`403` отдаются в JSON, а не HTML
7. Rate limiting — на уровне фильтра или API Gateway (см. Q28)

Цепочка ограничена `/api/**`. В Servlet Boot отключаем контейнерную регистрацию бина фильтра, чтобы он вызывался только при выборе этой цепочки. Сам `securityMatcher` ограничивает вызовы через `FilterChainProxy`. Для web и management нужны свои правила или закрывающая цепочка. Методы `corsConfig`, `customEntryPoint` и `customAccessDeniedHandler` обозначают прикладные настройки из Q21 и Q26. Если применяется собственный фильтр Q12, его точка входа также должна использовать выбранный контракт отказов.

Подробнее о конфигурации [Spring Boot](spring-boot-interview.md) и структуре контроллеров — в [Spring MVC](spring-mvc-interview.md).

## Q28. Как настроить rate limiting?

Rate limiting ограничивает число запросов от одного клиента за интервал — защита от перебора паролей, скрейпинга и DoS. В `Spring Security` его **нет из коробки**, поэтому реализуют через собственный фильтр (обычно поверх библиотеки `Bucket4j` с алгоритмом token bucket) или выносят на уровень API Gateway.

Пример локального token bucket на IP для `POST /api/auth/login`. Ёмкость 20 и непрерывное пополнение 20 разрешений за минуту. При полном bucket возможен начальный всплеск до 20 запросов, затем добавляются новые разрешения. Это лимит ёмкости и скорости, поэтому число допущенных запросов в произвольном минутном интервале может превышать 20.

```java
public class RateLimitFilter extends OncePerRequestFilter {

    // Bucket4j 8.x: ёмкость 20, greedy refill 20 разрешений/мин
    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

    private final RequestMatcher login = PathPatternRequestMatcher.withDefaults()
        .matcher(HttpMethod.POST, "/api/auth/login");

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !login.matches(request);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
            HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        String clientIp = request.getRemoteAddr();
        Bucket bucket = buckets.computeIfAbsent(clientIp, 
            k -> Bucket.builder()
                .addLimit(Bandwidth.classic(20, Refill.greedy(20, Duration.ofMinutes(1))))
                .build());

        if (bucket.tryConsume(1)) {
            chain.doFilter(request, response);
        } else {
            response.setStatus(429);
            response.getWriter().write("""
                {"error": "Too Many Requests"}
                """);
        }
    }
}
```

Регистрация в `SecurityFilterChain`:

```java
http.addFilterBefore(new RateLimitFilter(), UsernamePasswordAuthenticationFilter.class);
```

Этот экземпляр регистрируется один раз в цепочке, обслуживающей login. Не объявляйте тот же фильтр Servlet-бином с автоматической регистрацией Boot. За прокси `getRemoteAddr()` указывает на ближайший сетевой узел; реальный адрес клиента берут из доверенной конфигурации прокси.

**Подводный камень in-memory варианта:** `ConcurrentHashMap` локален для одного узла — в кластере каждый инстанс считает запросы по отдельности, и реальный лимит умножается на число узлов. Плюс карта по IP растёт без очистки (риск утечки памяти). Поэтому для production счётчики выносят в `Redis` (распределённый лимит на весь кластер) либо используют API Gateway — например, `Spring Cloud Gateway` с фильтром `RequestRateLimiter`.

## Q29. (!) Как тестировать защищённые эндпоинты?

**Условие.** Контроллер возвращает 200 при успешной операции. Как собрать четыре запроса `MockMvc` и какие ответы проверить при такой конфигурации?

```java
    // В MockMvc зарегистрированы оба маршрута. При успешном вызове контроллер возвращает 200.
    // DELETE /api/articles/1 | роль ADMIN             | валидный CSRF-токен
    // DELETE /api/articles/1 | анонимный запрос       | валидный CSRF-токен
    // DELETE /api/articles/1 | роль USER              | валидный CSRF-токен
    // GET    /api/profile    | MockMvc jwt() с authority ROLE_USER | без CSRF-токена

    @TestConfiguration
    static class TestSecurity {
        @Bean
        SecurityFilterChain testChain(HttpSecurity http) throws Exception {
            return http
                .csrf(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth
                    .requestMatchers(HttpMethod.DELETE, "/api/articles/*").hasRole("ADMIN")
                    .requestMatchers("/api/profile").hasRole("USER")
                    .anyRequest().denyAll())
                .exceptionHandling(errors -> errors.authenticationEntryPoint(
                    new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .build();
        }
    }
```

**Разбор.** Тестировать безопасность нужно так же, как бизнес-логику: с моком текущего пользователя, без реального логина. Модуль `spring-security-test` даёт два подхода — аннотации (`@WithMockUser` ставит фиктивную аутентификацию в контекст до выполнения теста) и request-post-processors (`.with(jwt())`, `.with(csrf())` — добавляют аутентификацию или CSRF-токен прямо в конкретный `MockMvc`-запрос). В примере DELETE разрешён роли ADMIN, контроллер при успешном удалении возвращает 200, а точка входа для анонимного запроса возвращает 401. Все три DELETE передают CSRF-токен, чтобы проверять именно авторизацию.

```java
@WebMvcTest(ArticleControllerTest.Routes.class)
@Import(ArticleControllerTest.TestSecurity.class)
class ArticleControllerTest {

    @RestController
    static class Routes {
        @DeleteMapping("/api/articles/{id}")
        ResponseEntity<Void> deleteArticle() {
            return ResponseEntity.ok().build();
        }

        @GetMapping("/api/profile")
        Map<String, String> profile() {
            return Map.of("name", "fixture");
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @TestConfiguration
    static class TestSecurity {
        @Bean
        SecurityFilterChain testChain(HttpSecurity http) throws Exception {
            return http
                .csrf(Customizer.withDefaults())
                .authorizeHttpRequests(auth -> auth
                    .requestMatchers(HttpMethod.DELETE, "/api/articles/*").hasRole("ADMIN")
                    .requestMatchers("/api/profile").hasRole("USER")
                    .anyRequest().denyAll())
                .exceptionHandling(errors -> errors.authenticationEntryPoint(
                    new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .build();
        }
    }

    // Тест с мок-пользователем
    @Test
    @WithMockUser(roles = "ADMIN")
    void adminCanDeleteArticle() throws Exception {
        mockMvc.perform(delete("/api/articles/1").with(csrf()))
            .andExpect(status().isOk());
    }

    // Тест без аутентификации — ожидаем 401
    @Test
    void anonymousCannotDeleteArticle() throws Exception {
        mockMvc.perform(delete("/api/articles/1").with(csrf()))
            .andExpect(status().isUnauthorized());
    }

    // Тест с недостаточными правами — ожидаем 403
    @Test
    @WithMockUser(roles = "USER")
    void userCannotDeleteArticle() throws Exception {
        mockMvc.perform(delete("/api/articles/1").with(csrf()))
            .andExpect(status().isForbidden());
    }

    // Кастомный пользователь через SecurityMockMvcRequestPostProcessors
    @Test
    void testWithJwt() throws Exception {
        mockMvc.perform(get("/api/profile")
                .with(jwt().authorities(
                    new SimpleGrantedAuthority("ROLE_USER"))))
            .andExpect(status().isOk());
    }
}
```

Это slice Spring Boot 3.5 с включёнными security filters и зависимостью `spring-security-test`. Два локальных маршрута проверяют HTTP-политику. `.with(jwt())` подставляет `JwtAuthenticationToken` в тестовый контекст. Для проверки декодера нужен отдельный тест с настроенным Resource Server.

Сравнительный запрос к тому же маршруту и на той же цепочке передаёт только заголовок. Bearer-фильтра здесь нет, поэтому контекст остаётся анонимным и GET возвращает 401.

```java
mockMvc.perform(get("/api/profile")
        .header(HttpHeaders.AUTHORIZATION, "Bearer fixture-token"))
    .andExpect(status().isUnauthorized());
```

Ключевые аннотации и утилиты:

| Инструмент | Назначение |
|-----------|-----------|
| `@WithMockUser` | Подставляет мок `Authentication` |
| `@WithUserDetails` | Загружает реального пользователя через `UserDetailsService` |
| `SecurityMockMvcRequestPostProcessors.jwt()` | Мок JWT-токена |
| `SecurityMockMvcRequestPostProcessors.csrf()` | Добавляет CSRF-токен в запрос |

**Частый промах:** для POST/PUT/DELETE в form-based приложении тест без `.with(csrf())` получит `403`, потому что CSRF-токен включён по умолчанию. Для интеграционных тестов с `@SpringBootTest` и `TestRestTemplate`/`WebTestClient` мок-аутентификация не работает — там нужны реальные токены или мок `JwtDecoder`.

## Q30. Как настроить двухфакторную аутентификацию (2FA)?

**В Spring Security 7.0.7**, MFA поддерживается на уровне авторизации: механизм входа добавляет `FactorGrantedAuthority` для пройденного фактора, а правила доступа могут требовать несколько факторов. Для распространённого сценария «пароль + одноразовый токен (OTT)» можно включить требование сразу для всех правил:

```java
@EnableMultiFactorAuthentication(authorities = {
    FactorGrantedAuthority.PASSWORD_AUTHORITY,
    FactorGrantedAuthority.OTT_AUTHORITY
})
@Configuration
class SecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http,
            OneTimeTokenGenerationSuccessHandler deliveryHandler) throws Exception {
        http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
            .formLogin(Customizer.withDefaults())
            .oneTimeTokenLogin(ott -> ott.tokenGenerationSuccessHandler(deliveryHandler));
        return http.build();
    }
}
```

Зарегистрируйте бин `deliveryHandler` для доставки одноразовой ссылки по подтверждённому каналу. Обоим механизмам нужен настроенный источник пользователей. В минимальной локальной фикстуре это `InMemoryUserDetailsManager` и тестовый обработчик, сохраняющий токен для проверки в тесте. Для рабочего приложения источник и доставка подключаются отдельно. Формы login и OTT отправляют CSRF-токены.

Аннотация добавляет к правилам авторизации требование обоих факторов; `formLogin` и `oneTimeTokenLogin` настраивают механизмы, которые могут их предоставить. Для отдельных маршрутов вместо глобального требования используют `AuthorizationManagerFactories.multiFactor()` или `hasAllAuthorities(...)`. **Одна аннотация без механизмов входа не создаёт второй фактор.**

OTT в Spring Security — одноразовый **токен входа**, а не автоматически TOTP из приложения-аутентификатора. Для TOTP, WebAuthn, выдачи и доставки токенов, восстановления доступа и JWT/API-клиентов нужно отдельно проектировать соответствующие механизмы и жизненный цикл факторов. Старые версии Spring Security не имеют этого API; там MFA собирают из собственных механизмов и правил, не выдавая полный доступ после проверки только пароля. [Документация Spring Security 7](https://docs.spring.io/spring-security/reference/7.0/servlet/authentication/mfa.html).

## Q31. (!) Как работает `SecurityContext` в async-методах и `@Async`?

> [!quiz-input]
> ```text
> MODE_THREADLOCAL. Один заранее запущенный worker пула, его контекст пуст.
> В вызывающем потоке submit задачи A происходит с Authentication alice.
> Следующий submit задачи B происходит с другим контекстом, Authentication bob.
> Обе задачи приняты и выполняются последовательно на том же worker.
> Каждая читает SecurityContextHolder. Как сохранить личность каждой задачи?
> ```

Корень проблемы: `SecurityContextHolder` по умолчанию хранит контекст в `ThreadLocal`, то есть привязывает его к потоку, обрабатывающему запрос. Метод с `@Async` выполняется в **другом** потоке из пула, у которого свой `ThreadLocal`. В заданной трассе без переноса обе задачи увидят пустой контекст и `auth == null`. Решений три, с разными компромиссами.

**Решение 1 – стратегия `MODE_INHERITABLETHREADLOCAL`.** Дочерний поток наследует значение при создании:

```java
@Bean
public MethodInvokingFactoryBean securityContextStrategy() {
    MethodInvokingFactoryBean bean = new MethodInvokingFactoryBean();
    bean.setTargetClass(SecurityContextHolder.class);
    bean.setTargetMethod("setStrategyName");
    bean.setArguments("MODE_INHERITABLETHREADLOCAL");
    return bean;
}
```

Подвох: `InheritableThreadLocal` наследует ссылку на значение лишь в **момент создания** дочернего потока. А пул потоков (`ThreadPoolExecutor`) потоки переиспользует, а не создаёт заново на каждую задачу, – поэтому с пулами эта стратегия фактически не работает. Годится только для «сырого» `new Thread()`.

**Решение 2 — `DelegatingSecurityContextAsyncTaskExecutor` (рекомендуется).** Обёртка над executor'ом, которая захватывает контекст в вызывающем потоке и переустанавливает его в рабочем перед каждой задачей — поэтому корректно работает с пулами:

```java
@Configuration
@EnableAsync
public class AsyncConfig implements AsyncConfigurer {

    @Override
    public Executor getAsyncExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5);
        executor.setMaxPoolSize(10);
        executor.setQueueCapacity(25);
        executor.initialize();
        // Обёртка устанавливает захваченный контекст на время задачи
        return new DelegatingSecurityContextAsyncTaskExecutor(executor);
    }
}
```

При обёртке без фиксированного контекста A увидит alice, B увидит bob. Обёртка берёт контекст при submit, устанавливает его на время выполнения и восстанавливает прежний контекст worker в `finally`. Если он был пуст, holder очищается. Глубокой копии объекта эта операция не создаёт. Поэтому в трассе при смене личности установлен отдельный объект контекста для bob.

**Решение 3 — явная передача контекста.** Самый ручной способ: захватить контекст в вызывающем потоке, передать параметром и установить в рабочем (обязательно очистив в `finally`, чтобы не «протёк» в переиспользуемый поток пула). Работает всегда, но добавляет boilerplate:

```java
@Service
public class ReportService {

    @Async
    public CompletableFuture<Report> generateReport(SecurityContext context) {
        SecurityContextHolder.setContext(context);
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String user = auth.getName();
            // ... бизнес-логика
            return CompletableFuture.completedFuture(buildReport(user));
        } finally {
            SecurityContextHolder.clearContext(); // очищаем после использования
        }
    }
}

// Вызывающий код:
SecurityContext ctx = SecurityContextHolder.getContext();
reportService.generateReport(ctx);
```

**Сравнение стратегий:**

| Стратегия | Подходит | Недостатки |
|-----------|----------|------------|
| `MODE_THREADLOCAL` | Синхронный код | Не работает в async |
| `MODE_INHERITABLETHREADLOCAL` | `new Thread()` | Не работает с пулами |
| `DelegatingSecurityContextExecutor` | Пулы потоков | Требует конфигурации |
| Явная передача | Любой сценарий | Boilerplate-код |

## Q32. (!) Как настроить `OAuth2 Resource Server` с `JWT` и кастомными клеймами?

`OAuth2 Resource Server` — приложение, которое само не логинит пользователей, а принимает уже выданные `Bearer`-токены и проверяет их по ключам Authorization Server. `Spring Security` даёт готовую интеграцию: вы указываете, где брать ключи, и опционально — как маппить claim'ы токена в права. Этот вопрос углубляет тему кастомизацией: свой `JwtAuthenticationConverter` (откуда брать роли) и кастомный `JwtDecoder` (дополнительная валидация claim'ов вроде `audience`).

> [!quiz-input]
> ```text
> Resource Server доверяет issuer https://auth-server.example.com.
> API принимает audience my-api. GET /api/admin/reports требует ADMIN.
> Структура claims в примере:
> {"iss":"https://auth-server.example.com","aud":["my-api"],"sub":"u42",
>  "preferred_username":"alice","roles":["ADMIN"],"scope":"read","exp":1893456000}
> Клиент передаёт JWT с корректными подписью и сроком действия.
> Прикладные роли хранятся в roles, а имя в preferred_username.
> ```

**Зависимость:**

```groovy
implementation 'org.springframework.boot:spring-boot-starter-oauth2-resource-server'
```

**Конфигурация через `application.yml`:**

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: https://auth-server.example.com
          jwk-set-uri: https://auth-server.example.com/.well-known/jwks.json
          audiences: my-api
```

**`SecurityFilterChain` для Resource Server:**

```java
@Configuration
@EnableWebSecurity
public class ResourceServerConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/public/**").permitAll()
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .oauth2ResourceServer(oauth2 -> oauth2
                .jwt(jwt -> jwt
                    .jwtAuthenticationConverter(jwtAuthConverter())
                )
            )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .csrf(AbstractHttpConfigurer::disable);
        return http.build();
    }

    @Bean
    public JwtAuthenticationConverter jwtAuthConverter() {
        JwtGrantedAuthoritiesConverter converter = new JwtGrantedAuthoritiesConverter();
        converter.setAuthoritiesClaimName("roles");     // кастомный claim вместо "scope"
        converter.setAuthorityPrefix("ROLE_");          // маппинг на Spring Security roles
        
        JwtAuthenticationConverter jwtConverter = new JwtAuthenticationConverter();
        jwtConverter.setJwtGrantedAuthoritiesConverter(converter);
        jwtConverter.setPrincipalClaimName("preferred_username"); // claim для имени
        return jwtConverter;
    }
}
```

Токен с `roles: ["ADMIN"]` даёт `ROLE_ADMIN` и проходит правило admin. `scope: "admin"` без роли этого права не даёт: converter читает только `roles`. Для использования scopes и ролей вместе объединяют результаты двух конвертеров.

**Кастомный `JwtDecoder` с дополнительной валидацией.** При настроенном `issuer-uri` Boot проверяет подпись, временные ограничения и issuer. Но часто нужно убедиться, что токен предназначен именно вашему API – это claim `audience`. Свой валидатор отклонит чужой токен, даже если он валидно подписан тем же IdP:

```java
@Bean
public JwtDecoder jwtDecoder() {
    NimbusJwtDecoder decoder = NimbusJwtDecoder
        .withJwkSetUri("https://auth-server.example.com/.well-known/jwks.json")
        .build();
    
    // Этот бин заменяет Boot decoder и задаёт свои проверки
    OAuth2TokenValidator<Jwt> audienceValidator = token -> {
        List<String> audiences = token.getAudience();
        if (audiences != null && audiences.contains("my-api")) {
            return OAuth2TokenValidatorResult.success();
        }
        return OAuth2TokenValidatorResult.failure(
            new OAuth2Error("invalid_token", "Wrong audience", null));
    };
    
    OAuth2TokenValidator<Jwt> withIssuer = JwtValidators.createDefaultWithIssuer(
        "https://auth-server.example.com");
    OAuth2TokenValidator<Jwt> combined = new DelegatingOAuth2TokenValidator<>(
        withIssuer, audienceValidator);
    
    decoder.setJwtValidator(combined);
    return decoder;
}
```

**Доступ к claim'ам JWT в контроллере.** После валидации сам токен доступен через `@AuthenticationPrincipal Jwt` — из него можно читать любые claim'ы (subject, email, кастомные поля):

```java
@GetMapping("/api/profile")
public ProfileDto getProfile(@AuthenticationPrincipal Jwt jwt) {
    String userId = jwt.getSubject();
    String email = jwt.getClaimAsString("email");
    List<String> roles = jwt.getClaimAsStringList("roles");
    return new ProfileDto(userId, email, roles);
}
```

## Q33. (!) Как работает `@PreAuthorize` с выражениями `SpEL` и кастомным `Permission Evaluator`?

`@PreAuthorize` принимает `SpEL`-выражение, которое вычисляется **до** вызова метода: вернёт `false` — метод не выполнится, полетит `AccessDeniedException`. Сила в том, что выражению доступны и контекст безопасности, и параметры метода. Встроенные обращения: `authentication` и `principal` (текущий пользователь), `hasRole()`/`hasAuthority()` (проверка прав), `#paramName` (значение аргумента метода), `hasPermission()` (вызов вашего `PermissionEvaluator`).

**Базовые примеры** — от простой проверки роли до сверки параметра с текущим пользователем:

```java
@PreAuthorize("hasRole('ADMIN')")
public void deleteUser(Long id) { ... }

@PreAuthorize("hasAnyAuthority('user:read', 'admin:read')")
public List<User> getUsers() { ... }

// Доступ к параметру метода через #
@PreAuthorize("#username == authentication.name")
public UserProfile getProfile(String username) { ... }

// Проверка владельца по доверенной записи
@PreAuthorize("@orderSecurity.isOwner(#id, authentication)")
public void cancelOrder(Long id) { ... }
```

**Кастомный `PermissionEvaluator` для domain object security.** Когда логика прав сложнее, чем «свой/чужой», её выносят в `PermissionEvaluator` — единую точку, которую вызывает `hasPermission()`. Он реализует две перегрузки: по уже загруженному объекту и по его id с типом (чтобы достать объект самому):

```java
@Component
@RequiredArgsConstructor
public class DocumentPermissionEvaluator implements PermissionEvaluator {

    private final DocumentRepository documentRepository;

    @Override
    public boolean hasPermission(Authentication auth, Object targetDomainObject, Object permission) {
        if (targetDomainObject instanceof Document doc && permission instanceof String action) {
            return switch (action) {
                case "READ"   -> doc.isPublic() || doc.getOwner().equals(auth.getName());
                case "WRITE"  -> doc.getOwner().equals(auth.getName());
                case "DELETE" -> doc.getOwner().equals(auth.getName()) 
                              || auth.getAuthorities().stream()
                                     .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
                default -> false;
            };
        }
        return false;
    }

    @Override
    public boolean hasPermission(Authentication auth, Serializable targetId,
                                  String targetType, Object permission) {
        if ("Document".equals(targetType) && targetId instanceof Long id) {
            Document doc = documentRepository.findById(id).orElse(null);
            return doc != null && hasPermission(auth, doc, permission);
        }
        return false;
    }
}
```

**Регистрация `PermissionEvaluator`.** Чтобы `hasPermission()` в аннотациях заработал, evaluator нужно подсунуть в `MethodSecurityExpressionHandler`:

```java
@Configuration
@EnableMethodSecurity  // Spring Security 6+
public class MethodSecurityConfig {

    @Bean
    public static MethodSecurityExpressionHandler methodSecurityExpressionHandler(
            DocumentPermissionEvaluator evaluator) {
        DefaultMethodSecurityExpressionHandler handler =
            new DefaultMethodSecurityExpressionHandler();
        handler.setPermissionEvaluator(evaluator);
        return handler;
    }
}
```

**Использование `hasPermission()` в аннотациях:**

```java
@PreAuthorize("hasPermission(#docId, 'Document', 'READ')")
public Document getDocument(Long docId) { ... }

@PreAuthorize("hasPermission(#docId, 'Document', 'WRITE')")
public Document updateDocument(Long docId, DocumentChanges changes) { ... }

@PostAuthorize("hasPermission(returnObject, 'READ')")
public Document findDocument(Long id) { ... }
```

Статический `@Bean` публикует handler до инициализации конфигурации method security. Для выражений с `#docId` компилируйте с `-parameters` или укажите имя через `@P("docId")`. Перегрузка по объекту пригодна для уже загруженного доверенного результата. Входной DTO не определяет владельца документа: для записи evaluator загружает запись по ID. При конкурентной смене прав операция обновления сама проверяет текущее условие доступа на уровне хранения.

**`@PostFilter` — фильтрация коллекции после выполнения метода:**

```java
@PostFilter("hasPermission(filterObject, 'READ')")
public List<Document> getAllDocuments() {
    return documentRepository.findAll(); // фильтрует на уровне Spring Security
}
```

## Q34. Как включить `Method Security` и в чём разница между `@PreAuthorize` и `@PostFilter`?

Method security включается одной аннотацией `@EnableMethodSecurity`, у которой есть флаги под разные семейства аннотаций. Ключевое различие между четырьмя аннотациями — **момент** (до или после вызова метода) и **что они делают** с вызовом: `@PreAuthorize`/`@PostAuthorize` решают «пускать или нет», а `@PreFilter`/`@PostFilter` отсеивают элементы коллекции.

**Включение Method Security (Spring Security 6+):**

```java
@Configuration
@EnableMethodSecurity(
    prePostEnabled = true,   // @PreAuthorize, @PostAuthorize, @PreFilter, @PostFilter
    securedEnabled = true,   // @Secured
    jsr250Enabled = true     // @RolesAllowed (JSR-250)
)
public class MethodSecurityConfig { }
```

**Сравнение аннотаций:**

| Аннотация | Момент проверки | Что делает |
|-----------|----------------|------------|
| `@PreAuthorize` | До выполнения | Блокирует вызов если условие `false` |
| `@PostAuthorize` | После выполнения | Блокирует возврат результата (метод уже выполнен) |
| `@PreFilter` | До выполнения | Фильтрует входную коллекцию |
| `@PostFilter` | После выполнения | Фильтрует выходную коллекцию |
| `@Secured` | До выполнения | Только проверка роли, без SpEL |
| `@RolesAllowed` | До выполнения | JSR-250, аналог `@Secured` |

**`@PreFilter` в безопасном примере для чтения:**

```java
// Spring Security 6.5.11, candidates – изменяемый список
@PreFilter("hasPermission(filterObject, 'READ')")
public List<Document> preview(List<Document> candidates) {
    return List.copyOf(candidates);
}
```

Выражение использует evaluator из Q33. Для массовой записи правило хранения из Q19 остаётся обязательным независимо от типа контейнера.

**Важные нюансы:**
- `@PostAuthorize` — метод выполняется, но результат блокируется → побочные эффекты уже произошли
- В 6.5.11 `@PreFilter` отвергает аргумент-массив, а неизменяемая коллекция может дойти до метода неизменённой. `@PostFilter` может вернуть отфильтрованную копию результата, включая новый массив. Для Map `filterObject` представляет пару ключ–значение. См. Q19.
- В `filterObject` — текущий элемент коллекции
- В `returnObject` — возвращаемое значение метода

## Q35. Как одновременно настроить `CORS` и `CSRF` в `SecurityFilterChain`?

CORS определяет, какие origin браузер допускает к кросс-origin взаимодействию с сервером. CSRF защищает операции, для которых браузер автоматически предъявляет учётные данные. В Spring Security 6.5 интеграция через `http.cors(...)` обрабатывает допустимый preflight до аутентификации и отклоняет запросы вне настроенной политики. Общее правило `permitAll` для OPTIONS не требуется.

В примере `/api/**` принимает только Bearer-токен из заголовка. Сессионный контекст используется только для web-цепочки. Если API принимает cookies, HTTP Basic или другие автоматически предъявляемые браузером credentials, исключать эти маршруты из CSRF по одному лишь префиксу нельзя.

**Полная конфигурация CORS + CSRF:**

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    @Order(1)
    SecurityFilterChain apiChain(HttpSecurity http) throws Exception {
        return http
            .securityMatcher("/api/**")
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
            .oauth2ResourceServer(oauth -> oauth.jwt(Customizer.withDefaults()))
            .build();
    }

    @Bean
    @Order(2)
    SecurityFilterChain webChain(HttpSecurity http) throws Exception {
        return http
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .csrf(csrf -> csrf.csrfTokenRepository(new HttpSessionCsrfTokenRepository()))
            .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
            .formLogin(Customizer.withDefaults())
            .build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(List.of(
            "https://*.example.com",
            "http://localhost:3000"      // dev-фронтенд
        ));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
        config.setAllowedHeaders(List.of("Authorization", "Content-Type", "X-CSRF-TOKEN"));
        config.setExposedHeaders(List.of("X-Total-Count"));
        config.setAllowCredentials(true);
        config.setMaxAge(3600L);         // кешировать preflight на 1 час
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
```

В этом примере отключение ограничено API-цепочкой и эквивалентно исключению `/api/**` из области проверки CSRF. Web-цепочка сохраняет CSRF-токен в сессии через `HttpSessionCsrfTokenRepository`. Формы передают `_csrf`, а CORS-конфигурация разрешает стандартный для этого репозитория заголовок `X-CSRF-TOKEN`.

Для UI с серверной сессией можно отдать токен в HTML-форме или в аутентифицированном `GET /csrf`. Контроллер принимает аргумент `CsrfToken` и возвращает клиенту имя заголовка и `getToken()`; вызов материализует отложенный токен. UI сохраняет сессионную cookie и посылает полученное значение в `X-CSRF-TOKEN` при изменяющем запросе. После login или logout нужно заново получить токен подходящим для текущего состояния сессии способом.

**Паттерн `Double Submit Cookie`** — стандартный способ отдать CSRF-токен в SPA. `Spring` кладёт токен в cookie `XSRF-TOKEN` (с `withHttpOnlyFalse`, чтобы JS мог его прочитать), фронтенд читает его и дублирует в заголовок `X-XSRF-TOKEN`. Сервер сверяет cookie и заголовок. Для Spring Security 6.5 настройте обработчик SPA, который читает немаскированное значение из заголовка и обеспечивает выдачу свежего токена после логина и логаута. Фрагмент ниже показывает альтернативный репозиторий для SPA. При таком выборе добавьте `X-XSRF-TOKEN` в разрешённые CORS-заголовки web-цепочки и настройте описанный обработчик. [Spring Security 6.5 — CSRF](https://docs.spring.io/spring-security/reference/6.5/servlet/exploits/csrf.html)

```java
// Frontend отправляет CSRF-токен в заголовке X-XSRF-TOKEN
// Spring Security сравнивает его с cookie XSRF-TOKEN
.csrf(csrf -> csrf.csrfTokenRepository(
    CookieCsrfTokenRepository.withHttpOnlyFalse()
))
```

## Q36. Как ограничить доступ к `Actuator`-эндпоинтам через `SecurityFilterChain`?

Actuator-эндпоинты (`/env`, `/heapdump`, `/loggers`, `/shutdown`) раскрывают конфигурацию, секреты и дают управление приложением – оставить их открытыми в production равносильно дыре в безопасности. Правильный подход: вынести Actuator в **отдельный** `SecurityFilterChain` с более высоким `@Order`, разрешить нужные health-маршруты для проб и ограничить остальное ролью. `info` имеет смысл открывать только после оценки публикуемых данных. Матчинг – через `EndpointRequest`, а не вручную по путям, чтобы не зависеть от base-path.

**Выделенный `SecurityFilterChain` для Actuator:**

```java
@Configuration
public class ActuatorSecurityConfig {

    @Bean
    @Order(1)  // более высокий приоритет, чем основная цепочка
    public SecurityFilterChain actuatorSecurityFilterChain(HttpSecurity http) throws Exception {
        http
            .securityMatcher(EndpointRequest.toAnyEndpoint())
            .authorizeHttpRequests(auth -> auth
                // На выделенном management listener доступны health-маршруты
                .requestMatchers(EndpointRequest.to(HealthEndpoint.class))
                    .permitAll()
                // остальные — только ACTUATOR_ADMIN
                .anyRequest().hasRole("ACTUATOR_ADMIN")
            )
            .httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
```

**Конфигурация в `application.yml`:**

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health, info, metrics, prometheus, loggers
  endpoint:
    health:
      show-details: when-authorized
      show-components: when-authorized
      roles: ACTUATOR_ADMIN
      probes:
        enabled: true
  server:
    port: 8081
    address: 127.0.0.1 # пример для локального proxy или агента
```

**Пользователь для Actuator (In-Memory для простоты):**

```java
@Bean
public UserDetailsService actuatorUsers(PasswordEncoder encoder,
        @Value("${app.actuator.password}") String password) {
    UserDetails actuatorAdmin = User.withUsername("actuator")
        .password(encoder.encode(password))
        .roles("ACTUATOR_ADMIN")
        .build();
    return new InMemoryUserDetailsManager(actuatorAdmin);
}
```

CSRF остаётся включённым, в том числе для изменяющих запросов `loggers` с Basic. Пример пользователя рассчитан на приложение с одним таким сервисом и настроенным `PasswordEncoder`. Если в приложении уже есть отдельный источник пользователей, явно привяжите management-провайдер к этой цепочке. Для остальных маршрутов сохраните свою цепочку.

**Важные практики:**
- Отдельный порт меняет адресацию. Сетевой доступ ограничивают адресом прослушивания, сетевой политикой или proxy. Для примера с loopback внешний kubelet не сможет напрямую вызвать management listener: предоставьте ему нужные `/actuator/health/liveness` и `/actuator/health/readiness` по доступному маршруту либо настройте дополнительные health paths на основном порту.
- Открывать только нужные эндпоинты (`include`), не использовать `include: "*"`
- Эндпоинты `/shutdown`, `/env` (POST) — отключить в production или жёстко ограничить
- Использовать `EndpointRequest.to(...)` вместо ручного матчинга путей — устойчиво к смене base-path

---

## Q37. Чем SecurityFilterChain в Spring Security 6 отличается от WebSecurityConfigurerAdapter?

Главное изменение: `WebSecurityConfigurerAdapter` **удалён** в Spring Security 6 (deprecated с 5.7). Раньше конфигурацию писали, **наследуясь** от адаптера и переопределяя методы `configure(...)`; теперь — **объявляя бины** (`SecurityFilterChain`, `AuthenticationManager`, `PasswordEncoder`). Это переход от наследования к композиции: вместо одного класса-наследника вы собираете конфигурацию из независимых бинов, которые проще тестировать и комбинировать.

### Было (Spring Security 5, устарело):

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .authorizeRequests()
                .antMatchers("/public/**").permitAll()
                .anyRequest().authenticated()
            .and()
            .formLogin();
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
    }
}
```

### Стало (Spring Security 6, актуально):

```java
@Configuration
@EnableWebSecurity
@EnableMethodSecurity          // Включает @PreAuthorize, @PostAuthorize
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/public/**").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(Customizer.withDefaults())
            .build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
```

Правило `/public/**` и требование аутентификации для остальных URL сохраняются. Добавление отдельной роли для `/admin/**` было бы самостоятельным изменением политики.

### Ключевые изменения Spring Security 6:

| Изменение | Было | Стало |
|---|---|---|
| `authorizeRequests()` | `antMatchers` | `authorizeHttpRequests` + `requestMatchers` |
| CSRF | Включён по умолчанию | Включён, но конфиг через лямбды |
| `cors()` | `.cors().and()` | `.cors(cors -> cors.configure...)` |
| `httpBasic()` | `.httpBasic()` | `.httpBasic(Customizer.withDefaults())` |
| Несколько цепочек | Override + `@Order` | Несколько `@Bean SecurityFilterChain` с `@Order` |

---

## Q38. Как настроить OAuth2 Resource Server через spring-security-oauth2-resource-server?

> [!quiz-input]
> ```text
> Spring Boot 3.5.16, Servlet Resource Server. Два отдельных профиля,
> учётные данные передаются только явным Authorization: Bearer.
>
> Профиль JWT: API проверяет подпись имеющимися публичными ключами,
> iss и aud. Проверка активности у AS на каждый запрос не допускается.
> Профиль opaque: активность токена нужно сверять с AS на каждый запрос.
> В AS есть endpoint проверки активности, он принимает оба формата.
> Результат проверки активности в API не кешируется.
> Как настроить проверку в каждом профиле?
> ```

**OAuth2 Resource Server** — режим, когда приложение не логинит пользователей само, а доверяет токенам от внешнего Authorization Server (Keycloak, Auth0, Okta). Стартер делает почти всё за вас: достаточно указать, где брать публичные ключи, и `Spring` сам подключит `BearerTokenAuthenticationFilter`, скачает ключи и будет валидировать подпись токенов. Поддерживаются два типа токенов — самодостаточный JWT (валидация локально по ключам) и opaque-токен (валидация через introspection-запрос к серверу).

### Зависимость:

```groovy
implementation 'org.springframework.boot:spring-boot-starter-oauth2-resource-server'
```

### Конфигурация с JWT (JWKS endpoint):

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: https://keycloak.example.com/realms/my-realm
          jwk-set-uri: https://keycloak.example.com/realms/my-realm/protocol/openid-connect/certs
          audiences: my-api
```

### SecurityFilterChain для Resource Server:

```java
@Bean
public SecurityFilterChain resourceServerChain(HttpSecurity http) throws Exception {
    return http
        .oauth2ResourceServer(oauth2 -> oauth2
            .jwt(jwt -> jwt
                .jwtAuthenticationConverter(jwtAuthenticationConverter())
            )
        )
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/api/public/**").permitAll()
            .requestMatchers("/api/admin/**").hasAuthority("ROLE_ADMIN")
            .anyRequest().authenticated()
        )
        .sessionManagement(session ->
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .csrf(AbstractHttpConfigurer::disable)
        .build();
}

// Маппинг claim-ов JWT в Spring Security GrantedAuthority
@Bean
public JwtAuthenticationConverter jwtAuthenticationConverter() {
    JwtGrantedAuthoritiesConverter converter = new JwtGrantedAuthoritiesConverter();
    converter.setAuthoritiesClaimName("roles");          // Claim с ролями
    converter.setAuthorityPrefix("ROLE_");               // Префикс для hasRole()

    JwtAuthenticationConverter authConverter = new JwtAuthenticationConverter();
    authConverter.setJwtGrantedAuthoritiesConverter(converter);
    return authConverter;
}
```

### Opaque token (introspection):

Opaque-токен здесь служит непрозрачным идентификатором. В профиле opaque Resource Server вызывает introspection endpoint на каждый запрос, а AS возвращает признак активности и данные для авторизации. Отзыв станет виден API после обновления состояния у AS и при отсутствии кеша успешного ответа у API и посредников. Сетевая зависимость влияет на задержку и доступность.

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        opaquetoken:
          introspection-uri: https://auth-server/oauth/introspect
          client-id: my-resource-server
          client-secret: ${INTROSPECTION_SECRET}
```

В JWT-профиле цепочка выбирает `.jwt(...)` и локально проверяет токен с issuer и audience. JWKS может обновляться по сети при загрузке или ротации ключей. В opaque-профиле с собственным бином цепочки используйте `.oauth2ResourceServer(oauth -> oauth.opaqueToken(Customizer.withDefaults()))` вместо JWT DSL. Интроспекция JWT тоже возможна, если AS её поддерживает. Такая проверка нужна, например, когда активность JWT требуется сверять у AS при каждом вызове. В заданном JWT-профиле она нарушила бы ограничение на сетевую проверку активности. [Spring Security 6.5, opaque token](https://docs.spring.io/spring-security/reference/6.5/servlet/oauth2/resource-server/opaque-token.html)

---

## Q39. Как использовать JwtDecoder и BearerTokenAuthenticationFilter?

**Условие.** Resource Server защищает `/api/data` и использует такие настройки. Как распределяются извлечение токена, аутентификация и проверка JWT?

```text
Spring Boot 3.5, штатный JwtDecoder из автонастройки.
Собственный bean JwtDecoder и переопределение decoder в DSL отсутствуют.
GET /api/data
Authorization: Bearer <jwt>

spring.security.oauth2.resourceserver.jwt.issuer-uri=https://auth.example.com
spring.security.oauth2.resourceserver.jwt.audiences[0]=my-api
```

**Разбор.** Это два звена одной цепочки на стороне Resource Server. `BearerTokenAuthenticationFilter` — точка входа: он вызывает `BearerTokenResolver` для извлечения токена и передаёт его в `AuthenticationManager`. Стандартный resolver читает заголовок `Authorization`. `JwtDecoder` — рабочая лошадка проверки: он парсит токен, проверяет подпись и claim'ы, превращая строку в объект `Jwt`. Вы редко трогаете фильтр напрямую, но часто настраиваете `JwtDecoder` — выбираете источник ключей (JWKS, секрет, публичный ключ) и добавляете свои валидаторы.

### Схема работы:

```
HTTP Request
  → BearerTokenAuthenticationFilter
  → BearerTokenResolver (извлечение из Authorization)
  → AuthenticationManager
  → JwtAuthenticationProvider
  → JwtDecoder (валидация подписи + claims)
  → JwtAuthenticationConverter (claims → GrantedAuthority)
  → SecurityContext
```

### Кастомный JwtDecoder:

Источник ключей зависит от того, как подписан токен. **JWKS-endpoint** (асимметричный RSA, ключи раздаёт IdP) — рекомендуемый вариант: ротация ключей подхватывается автоматически. **Секрет** (симметричный HMAC) — когда вы сами и выпускаете, и проверяете токены. **Публичный ключ** (RSA напрямую) — когда JWKS недоступен, а ключ зашит в конфигурацию:

```java
@Bean
public JwtDecoder jwtDecoder() {
    // Из JWKS endpoint (рекомендуется)
    return NimbusJwtDecoder.withJwkSetUri("https://auth.example.com/.well-known/jwks.json")
        .build();
}

// ИЛИ из секрета (HMAC — для симметричных токенов)
@Bean
public JwtDecoder jwtDecoder(@Value("${jwt.secret}") String secret) {
    SecretKeySpec key = new SecretKeySpec(
        secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
    return NimbusJwtDecoder.withSecretKey(key).build();
}

// ИЛИ из публичного ключа (RSA)
@Bean
public JwtDecoder jwtDecoder() throws Exception {
    RSAPublicKey publicKey = (RSAPublicKey) KeyFactory.getInstance("RSA")
        .generatePublic(new X509EncodedKeySpec(
            Base64.getDecoder().decode(publicKeyBase64)));
    return NimbusJwtDecoder.withPublicKey(publicKey).build();
}
```

Каждый приведённый бин декодера заменяет Boot-автонастройку. Сам выбор источника ключей не применяет свойства Boot `issuer-uri` и `audiences`. При любом варианте источника подключите валидаторы своей политики, как в следующем примере.

### Кастомная валидация claims:

```java
@Bean
public JwtDecoder jwtDecoder() {
    NimbusJwtDecoder decoder = NimbusJwtDecoder
        .withJwkSetUri("https://auth.example.com/jwks").build();

    // Добавить дополнительный валидатор
    OAuth2TokenValidator<Jwt> withIssuer =
        JwtValidators.createDefaultWithIssuer("https://auth.example.com");
    OAuth2TokenValidator<Jwt> audienceValidator =
        jwt -> jwt.getAudience() != null && jwt.getAudience().contains("my-api")
            ? OAuth2TokenValidatorResult.success()
            : OAuth2TokenValidatorResult.failure(
                new OAuth2Error("invalid_token", "Wrong audience", null));

    decoder.setJwtValidator(
        new DelegatingOAuth2TokenValidator<>(withIssuer, audienceValidator));
    return decoder;
}
```

---

## Q40. CSRF защита — когда отключать и SameSite cookies как альтернатива?

Защиту CSRF можно отключить для маршрутов, которые принимают только токен, явно выставленный клиентом в `Authorization: Bearer ...`. Такой клиент может работать и в браузере. Проверьте, что маршруты не принимают сессионную cookie, токен из `HttpOnly` cookie или автоматически предъявляемые HTTP Basic credentials. Сама настройка `STATELESS` управляет использованием сессии и ничего не доказывает о способе передачи токена.

```java
// В цепочке, ограниченной API с Bearer-аутентификацией из заголовка
http.csrf(AbstractHttpConfigurer::disable)
    .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
    .oauth2ResourceServer(oauth -> oauth.jwt(Customizer.withDefaults()));
```

### SameSite cookies как дополнительная защита:

```java
@Configuration
public class SessionConfig {

    @Bean
    public CookieSerializer cookieSerializer() {
        DefaultCookieSerializer serializer = new DefaultCookieSerializer();
        serializer.setSameSite("Strict");    // или "Lax"
        serializer.setUseSecureCookie(true); // Только HTTPS
        serializer.setUseHttpOnlyCookie(true);
        return serializer;
    }
}
```

| SameSite значение | Защита от CSRF | Ограничение |
|---|---|---|
| `Strict` | Ограничивает отправку между сайтами | Cookie не отправляется при входной cross-site навигации. Разные origin могут относиться к одному сайту |
| `Lax` | Частичная | При cross-site запросах cookie разрешена для навигации верхнего уровня с безопасным методом, например GET |
| `None` | Нет | Атрибут разрешает cross-site отправку при `Secure`, с учётом политики браузера |

`SameSite` дополняет CSRF-токен. Даже `Strict` допускает same-site запросы с другого origin, например с соседнего поддомена, и влияет на переходы по внешним ссылкам и на возвраты из внешнего входа.

Для SPA на Spring Security 6.5 используйте конфигурацию из раздела [CSRF для JavaScript-приложений](https://docs.spring.io/spring-security/reference/6.5/servlet/exploits/csrf.html#csrf-integration-javascript-spa). Она отдельно обрабатывает маскированный токен для формы и исходное значение из заголовка SPA, а также обновление токена после входа и выхода.

---

## Q41. Как тестировать Spring Security — @WithMockUser и SecurityMockMvcRequestPostProcessors?

Модуль `spring-security-test` даёт два способа подменить текущего пользователя без реального логина, и они дополняют друг друга:

- **Аннотации** (`@WithMockUser`, `@WithUserDetails`) — ставят аутентификацию в `SecurityContext` на весь тестовый метод. `@WithMockUser` создаёт фиктивного пользователя из переданных роли/authorities, `@WithUserDetails` грузит реального через ваш `UserDetailsService`.
- **Request-post-processors** (`.with(jwt())`, `.with(opaqueToken())`, `.with(csrf())`) — добавляют аутентификацию или CSRF-токен в конкретный `MockMvc`-запрос. Незаменимы для тестов Resource Server (JWT/opaque-токены), где контекст задаётся самим токеном.

Примеры ниже используют одну цепочку с включённой CSRF-защитой и точкой входа 401. Маршруты возвращают 200 для чтения, 201 для успешного создания и 204 для удаления. `/api/profile` отдаёт email пользователя из тестового `customUserDetailsService`. Эти маршруты и сервис должны присутствовать в тестовом контексте.

```java
@Bean
SecurityFilterChain testChain(HttpSecurity http) throws Exception {
    return http.authorizeHttpRequests(auth -> auth
            .requestMatchers(HttpMethod.GET, "/api/admin/orders").hasRole("ADMIN")
            .requestMatchers(HttpMethod.DELETE, "/api/orders/*").hasRole("ADMIN")
            .requestMatchers(HttpMethod.POST, "/api/orders").hasAuthority("SCOPE_orders:write")
            .requestMatchers(HttpMethod.GET, "/api/orders").hasRole("USER")
            .requestMatchers("/api/profile").authenticated()
            .anyRequest().denyAll())
        .exceptionHandling(errors -> errors.authenticationEntryPoint(
            new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
        .build();
}
```

### @WithMockUser — имитация аутентифицированного пользователя:

```java
@SpringBootTest
@AutoConfigureMockMvc
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(username = "john", roles = {"USER"})
    void shouldAllowAuthenticatedUser() throws Exception {
        mockMvc.perform(get("/api/orders"))
            .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin",
                  authorities = {"ROLE_USER", "ROLE_ADMIN", "READ_ORDERS"})
    void adminCanAccessAdminPanel() throws Exception {
        mockMvc.perform(get("/api/admin/orders"))
            .andExpect(status().isOk());
    }

    @Test
    void anonymousUserGets401() throws Exception {
        mockMvc.perform(get("/api/orders"))
            .andExpect(status().isUnauthorized());
    }
}
```

### @WithUserDetails — реальный UserDetailsService:

```java
@Test
@WithUserDetails(value = "testuser@example.com",
                 userDetailsServiceBeanName = "customUserDetailsService")
void shouldLoadRealUser() throws Exception {
    mockMvc.perform(get("/api/profile"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.email").value("testuser@example.com"));
}
```

### SecurityMockMvcRequestPostProcessors (для JWT / Bearer):

```java
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;

@Test
void jwtAuthenticatedRequest() throws Exception {
    mockMvc.perform(get("/api/orders")
            .with(jwt()
                .authorities(new SimpleGrantedAuthority("ROLE_USER"))
                .jwt(token -> token
                    .subject("user-123")
                    .claim("email", "user@example.com")
                    .claim("roles", List.of("USER")))))
        .andExpect(status().isOk());
}

@Test
void opaqueTokenRequest() throws Exception {
    mockMvc.perform(post("/api/orders")
            .with(csrf())
            .with(opaqueToken()
                .authorities(new SimpleGrantedAuthority("SCOPE_orders:write")))
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"productId\": 1}"))
        .andExpect(status().isCreated());
}
```

### Кастомная аннотация для повторного использования:

Чтобы не повторять один и тот же `@WithMockUser(...)` в десятках тестов, его оборачивают в собственную мета-аннотацию — получается читаемый и переиспользуемый `@WithAdminUser`:

```java
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@WithMockUser(username = "admin@example.com", roles = "ADMIN")
public @interface WithAdminUser {}

// Использование
@Test
@WithAdminUser
void adminCanDeleteOrder() throws Exception {
    mockMvc.perform(delete("/api/orders/1").with(csrf()))
        .andExpect(status().isNoContent());
}
```

Эти тесты проверяют авторизацию с уже подготовленной аутентификацией. Для проверки Bearer pipeline подключите Resource Server и отправьте заголовок `Authorization`; управляемый `JwtDecoder` или `OpaqueTokenIntrospector` позволяет проверить вызов проверки и дальнейший маппинг. Криптографическую проверку JWT тестируют отдельно с реальным декодером и тестовыми ключами.

---

## Q42. Как передавать SecurityContext между потоками и в реактивном стеке?

Корень всех проблем — `ThreadLocal`: `SecurityContextHolder` привязывает контекст к потоку, поэтому он **не передаётся** в другие потоки автоматически. Это проявляется в трёх ситуациях с разными решениями: `@Async`-методы (другой поток пула), ручные `CompletableFuture` (тоже чужой поток) и реактивный `WebFlux`, где `ThreadLocal` неприменим в принципе и используется `Reactor Context`.

### Контекст в @Async

В примере включён `@EnableAsync`, а бин `taskExecutor` для первого запуска — обычный `ThreadPoolTaskExecutor` без переноса контекста. Аутентифицированный пользователь вызывает метод через Spring-прокси. Какое значение получит вызывающий код при завершении future?

```java
// В конфигурации включён @EnableAsync. Стратегия SecurityContextHolder — MODE_THREADLOCAL.
// Аутентифицированный вызывающий поток вызывает currentUsername() через Spring-прокси.
// taskExecutor — обычный ThreadPoolTaskExecutor без переноса контекста.
// Задача принята и выполняется на рабочем потоке пула.
// В начале задачи SecurityContext worker пуст: Authentication отсутствует.
// Какое значение будет доступно вызывающему коду при завершении future?

@Service
public class ReportService {

    @Async("taskExecutor")
    public CompletableFuture<Optional<String>> currentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return CompletableFuture.completedFuture(
            Optional.ofNullable(auth).map(Authentication::getName));
    }
}
```

При стандартной стратегии `MODE_THREADLOCAL` аутентификация вызывающего потока не переносится в рабочий поток. В описанном запуске future возвращает пустой `Optional`.

### Решение 1 — DelegatingSecurityContextAsyncTaskExecutor:

```java
@Bean
public AsyncTaskExecutor taskExecutor() {
    ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
    executor.setCorePoolSize(5);
    executor.initialize();
    // Делегат устанавливает контекст вызывающего потока на время задачи
    return new DelegatingSecurityContextAsyncTaskExecutor(executor);
}
```

### Решение 2 — MODE_INHERITABLETHREADLOCAL:

```java
// В Application.java или @Configuration
SecurityContextHolder.setStrategyName(
    SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
// Наследует контекст при создании дочернего потока
// Не работает с пулами потоков!
```

### Реактивный стек (WebFlux) — ReactiveSecurityContextHolder:

```java
// В WebFlux НЕТ ThreadLocal — контекст в Reactor Context
@GetMapping("/api/profile")
public Mono<UserProfile> getProfile() {
    return ReactiveSecurityContextHolder.getContext()
        .map(SecurityContext::getAuthentication)
        .map(Authentication::getName)
        .flatMap(username -> userService.findByUsername(username));
}

// Передача SecurityContext в flatMap/map — автоматически через Reactor Context
// НЕ нужно явно передавать, Reactor сам propagates context
```

### Ручная передача в CompletableFuture:

```java
@Service
public class AsyncService {

    public CompletableFuture<String> doWork() {
        SecurityContext context = SecurityContextHolder.getContext(); // Захват в текущем потоке

        return CompletableFuture.supplyAsync(() -> {
            SecurityContextHolder.setContext(context);  // Установить в дочернем
            try {
                return heavyOperation();
            } finally {
                SecurityContextHolder.clearContext();   // Очистить после
            }
        });
    }
}
```

---

## Q43. Что такое @PostAuthorize и @Secured — когда использовать вместо @PreAuthorize?

`@PreAuthorize` — выбор по умолчанию, остальные две аннотации берут в конкретных случаях. `@PostAuthorize` нужен, когда права зависят от **результата**, которого до вызова ещё нет (например, проверить владельца загруженного из БД заказа). `@Secured` — для простейшей проверки роли без SpEL, ради лаконичности. Главный минус `@PostAuthorize`: метод **уже выполнился** (включая запрос к БД) к моменту отказа, поэтому для дорогих операций он хуже `@PreAuthorize`.

### @PreAuthorize vs @PostAuthorize vs @Secured:

| Аннотация | Когда проверяется | Доступ к returnObject | SpEL | Типичный use case |
|---|---|---|---|---|
| `@PreAuthorize` | До выполнения метода | Нет | Да | Проверка прав до дорогой операции |
| `@PostAuthorize` | После выполнения метода | `returnObject` | Да | Проверка что возвращённый объект принадлежит пользователю |
| `@Secured` | До выполнения | Нет | Нет | Простая проверка роли |

### @PostAuthorize — проверка возвращаемого объекта:

```java
@Service
public class OrderService {

    // Выполняет запрос, потом проверяет что заказ принадлежит текущему пользователю
    @PostAuthorize("returnObject.userId == principal.userId or hasRole('ADMIN')")
    public Order getOrder(Long orderId) {
        return orderRepository.findById(orderId)
            .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    // Полезно когда нельзя проверить права без загрузки объекта из БД
    @PostAuthorize("returnObject.department == principal.department")
    public Employee getEmployeeDetails(Long id) {
        return employeeRepository.findById(id).orElseThrow();
    }
}
```

Пример использует тип principal приложения с `getUserId()` и `getDepartment()`. Идентификатор в principal и `Order.userId` имеют один тип и относятся к одному пространству идентификаторов. Стандартный `Authentication.details` в Servlet-стеке содержит данные запроса и сам по себе не даёт бизнес-атрибут department.

**Минус @PostAuthorize:** метод уже выполнился (SQL-запрос уже сделан) перед отказом в доступе. Для дорогих операций предпочтительнее `@PreAuthorize`.

### @Secured — простая проверка ролей:

```java
@Secured("ROLE_ADMIN")  // Только одна роль
public void deleteUser(Long userId) {
    userRepository.deleteById(userId);
}

@Secured({"ROLE_ADMIN", "ROLE_MANAGER"})  // Любая из ролей
public List<User> getAllUsers() {
    return userRepository.findAll();
}
```

**Ограничения @Secured:** нет SpEL, нет проверки параметров метода, нет `authentication.name`. Для сложной логики всегда используйте `@PreAuthorize`.

### Включение аннотаций (Spring Security 6):

```java
@Configuration
@EnableMethodSecurity(
    prePostEnabled = true,    // @PreAuthorize, @PostAuthorize (по умолчанию true)
    securedEnabled = true,    // @Secured (по умолчанию false)
    jsr250Enabled = true      // @RolesAllowed (JSR-250, по умолчанию false)
)
public class MethodSecurityConfig {}
```

---

## Q44. (!) Как настроить вход по passkeys (WebAuthn) в Spring Security?

> [!quiz-input]
> ```text
> Servlet-приложение использует Spring Security 7.0.7 с выровненными
> версиями модулей. Вход доступен на https://example.com, RP ID example.com.
> Требуется подключить passkeys и хранить зарегистрированные credentials
> между перезапусками. Определите зависимости, настройку и роль хранения.
> ```

Поддержка passkeys через `http.webAuthn()` появилась в Spring Security 6.4. При регистрации сервер получает публичный ключ. При входе он проверяет подпись, созданную аутентификатором. Закрытый ключ остаётся на стороне аутентификатора и может синхронизироваться между устройствами через провайдера passkeys.

Главное преимущество — **устойчивость к фишингу**: сервер проверяет origin, RP ID и подпись, поэтому фишинговый origin не сможет выдать себя за настоящий сайт. Протокольные проверки и восстановление доступа разобраны в [WebAuthn Q46](../../security/authentication-authorization-patterns-interview.md#q46-как-работают-регистрация-вход-и-восстановление-доступа-с-webauthn).

```java
http.webAuthn(webAuthn -> webAuthn
    .rpName("My App")
    .rpId("example.com")                         // домен relying party
    .allowedOrigins("https://example.com"));
```

В целевой линии 7.0 на версии 7.0.7 добавьте `org.springframework.security:spring-security-webauthn`. Для 6.4.11 и 6.5.11 документация указывает `org.springframework.security:spring-security-web` и отдельную зависимость `com.webauthn4j:webauthn4j-core`. [6.4.11](https://github.com/spring-projects/spring-security/blob/6.4.11/docs/modules/ROOT/pages/servlet/authentication/passkeys.adoc#required-dependencies) · [6.5.11](https://github.com/spring-projects/spring-security/blob/6.5.11/docs/modules/ROOT/pages/servlet/authentication/passkeys.adoc#required-dependencies) · [7.0.7](https://github.com/spring-projects/spring-security/blob/7.0.7/docs/modules/ROOT/pages/servlet/authentication/passkeys.adoc#required-dependencies)

Для хранения учётных данных нужны два репозитория:

- `PublicKeyCredentialUserEntityRepository` — пользователи (WebAuthn user entity).
- `UserCredentialRepository` – записи credentials с публичными ключами, привязанные к пользователю. Встроенное хранение в памяти подходит для примера; в рабочем приложении нужна постоянная реализация, например `JdbcPublicKeyCredentialUserEntityRepository` и `JdbcUserCredentialRepository` с соответствующей схемой БД.

Учебная проверка после контролируемого перезапуска сравнивает два режима хранения. JDBC сохраняет привязку пользователя и запись credential с публичным ключом. Хранилище в памяти создаётся заново, поэтому зарегистрированный ранее credential серверу неизвестен. Другие входные условия оставьте одинаковыми.

**Граница версий:** при `userVerification = REQUIRED` и распределённом HTTP-хранилище сессий Spring Security 6.4.0–6.4.18, 6.5.0–6.5.11, 7.0.0–7.0.6 и 7.1.0 подвержены [CVE-2026-47841](https://spring.io/security/cve-2026-47841/): после сериализации сессии проверка пользователя могла быть пропущена. Для этого сочетания условий нужны исправленные версии, например 7.0.7/7.1.1; для 6.4/6.5 в advisory указаны enterprise-патчи 6.4.19/6.5.12. Актуальную настройку модуля и репозиториев см. в [Spring Security Passkeys](https://docs.spring.io/spring-security/reference/servlet/authentication/passkeys.html).

---

## Q45. Что такое One-Time Token Login в Spring Security 6.4?

Вход по одноразовому токену (passwordless, «magic link»): пользователь вводит логин, получает одноразовую ссылку/токен (обычно по email), открывает ссылку и подтверждает вход отправкой токена. Сам переход по ссылке открывает форму. Включается через DSL `http.oneTimeTokenLogin()`.

```java
http.oneTimeTokenLogin(ott -> ott
    .tokenGeneratingUrl("/ott/generate")
    .tokenGenerationSuccessHandler(emailSendingHandler)); // доставка токена
```

Ключевые компоненты:

- `OneTimeTokenService` выпускает токен и потребляет его при допустимом входе. Он отвечает за TTL и одноразовость.
- `OneTimeTokenGenerationSuccessHandler` – что сделать с выпущенным токеном (отправить письмо/SMS). Обработчик редиректа только возвращает браузеру переход на страницу. Для доставки письма нужен свой обработчик. Хранилище токенов относится к `OneTimeTokenService`.

При стандартных маршрутах и включённом CSRF последовательность такая:

1. `POST /ott/generate` с именем пользователя и валидным CSRF-токеном вызывает выдачу OTT. Настроенный обработчик доставляет ссылку `/login/ott?token=…`.
2. `GET /login/ott?token=…` открывает форму. Последующий `POST /login/ott` с полем `token` и валидным CSRF-токеном до истечения OTT потребляет его и аутентифицирует пользователя.
3. Повторный POST с тем же OTT и отдельным действительным CSRF-токеном отклоняется, поскольку OTT уже потреблён. Это отдельная проверка от срока и CSRF.

**Итог:** passwordless-вход без хранения паролей на сервере. Безопасность держится на коротком TTL и защищённости канала доставки (email) — если почта скомпрометирована, скомпрометирован и вход.

---

## Q46. (!) Что такое OAuth 2.0 Token Exchange (RFC 8693) и зачем он нужен?

Token Exchange — это grant `urn:ietf:params:oauth:grant-type:token-exchange` из `RFC 8693`: обмен одного токена на другой у Authorization Server.

Сценарий — цепочка микросервисов. Сервис A получил токен пользователя и должен вызвать сервис B **от имени пользователя**, но с другой аудиторией (`audience`) и суженным набором `scope`. Вместо того чтобы слепо пробрасывать исходный токен дальше (плохо: B получает токен с лишними правами и не той аудиторией), A обменивает его на новый, специально выписанный для B.

Протокол поддерживает делегирование и имперсонацию. При делегировании `subject_token` указывает на субъекта, от имени которого совершается вызов. Если AS поддерживает модель действующей стороны, `actor_token` может представить сервис A, а claim `act` в выданном токене может сообщить B, кто действует от имени субъекта. Наличие пользовательского `sub` само по себе не подтверждает наличие `act`. B проверяет свою audience и требуемые scopes. [RFC 8693](https://www.rfc-editor.org/rfc/rfc8693.html)

`Spring Security 6.3` сделал token-exchange first-class в OAuth2 Client: появился соответствующий `OAuth2AuthorizedClientProvider`, токен-обмен подключается в `OAuth2AuthorizedClientManager`.

**Итог:** Token Exchange — корректный способ пробросить identity по цепочке сервисов с сужением прав, вместо раздачи исходного «всемогущего» токена всем подряд.

---

## See also

- [Spring Framework](spring-framework-interview.md) — IoC-контейнер и жизненный цикл бинов Security
- [Spring Boot](spring-boot-interview.md) — автоконфигурация Security-стека
- [Spring MVC](spring-mvc-interview.md) — защита HTTP-эндпоинтов и CORS
- [Spring WebFlux](spring-webflux-interview.md) — SecurityWebFilterChain для реактивного стека
- [Spring Data JPA](spring-data-jpa-interview.md) — интеграция UserDetailsService с базой данных
- [Spring Cloud](spring-cloud-interview.md) — безопасность в микросервисах (Gateway, Oauth2)
- [Spring Boot Actuator](spring-boot-actuator-interview.md) — защита management-эндпоинтов
- [Spring Batch](spring-batch-interview.md) — защита batch-заданий и REST-триггеров
- [OAuth2 и OpenID Connect](../../security/oauth2-interview.md) — протоколы аутентификации и авторизации
- [Распределённые системы](../../architecture/distributed-systems-interview.md) — безопасность в микросервисах

- [Spring AOP](spring-aop-interview.md)
- [Spring Batch](spring-batch-interview.md)
- [Spring Boot Actuator](spring-boot-actuator-interview.md)
- [Spring Boot](spring-boot-interview.md)
- [Spring Cloud](spring-cloud-interview.md)
- [Spring Data JPA](spring-data-jpa-interview.md)
- [Шпаргалка: Spring Security](../../../frameworks/java-frameworks/spring/spring-security.md) — теория
- [Spring Session](spring-session-interview.md) — Redis/JDBC/MongoDB store, sticky sessions, кластеризация, интеграция со…
- [Spring Vault](spring-vault-interview.md) — VaultTemplate, dynamic secrets, transit encryption, PKI, интеграция со Spring…
