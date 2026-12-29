---
title: "Вопросы на собеседовании: OAuth2"
description: "Комплексное руководство по OAuth2: flows, токены, JWT, OIDC, Spring Security, безопасность, тестирование. Со схемами и примерами кода."
tags:
  - interview
  - security
  - oauth2-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "OAuth2"
  - "OAuth2 interview"
  - "OAuth2 собеседование"
prerequisites: []
next: []
updated: "2026-12-15"
---
# Вопросы на собеседовании: `OAuth2`

Приложение для поездок должно читать события календаря, а сервис отчётов по расписанию запрашивает собственную статистику. В обоих случаях OAuth 2.0 помогает ограничить доступ к API. Разберём, чьи полномочия используются, кто получает токен и какие проверки нужны получателю.

В примерах используем OAuth 2.0 с рекомендациями RFC 9700. Отличия проекта OAuth 2.1 привязаны к редакции 18. Примеры Spring рассчитаны на Servlet, Spring Boot 4.2 и Spring Security 7.2. Если фрагменты показывают разные роли, это отдельные конфигурации приложений.

## Полезные ссылки

### Официальная документация

- [OAuth 2.0 (oauth.net)](https://oauth.net/2/)
- [OAuth 2.0 RFC 6749](https://datatracker.ietf.org/doc/html/rfc6749)
- [Рекомендации OAuth 2.0, RFC 9700 (BCP 240)](https://www.rfc-editor.org/rfc/rfc9700.html)
- [OAuth 2.1, проект 18](https://datatracker.ietf.org/doc/html/draft-ietf-oauth-v2-1-18)
- [Spring Security OAuth2](https://docs.spring.io/spring-security/reference/servlet/oauth2/index.html)
- [Spring Authorization Server](https://docs.spring.io/spring-security/reference/servlet/oauth2/authorization-server/getting-started.html)
- [OpenID Connect Core 1.0](https://openid.net/specs/openid-connect-core-1_0.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы OAuth2**
- [Q1. (!) Что такое `OAuth2` и зачем он нужен?](#q1--что-такое-oauth2-и-зачем-он-нужен)
- [Q2. (!) Какие роли определены в `OAuth2`?](#q2--какие-роли-определены-в-oauth2)
- [Q3. (!) Чем отличается авторизация от аутентификации в контексте `OAuth2`?](#q3--чем-отличается-авторизация-от-аутентификации-в-контексте-oauth2)
- [Q4. Какие типы клиентов определены в `OAuth2`?](#q4-какие-типы-клиентов-определены-в-oauth2)
- [Q5. Что такое scope в `OAuth2`?](#q5-что-такое-scope-в-oauth2)

**Flows и гранты**
- [Q6. (!) Как работает `Authorization Code Flow`?](#q6--как-работает-authorization-code-flow)
- [Q7. (!) Что такое `PKCE` и как он защищает `Authorization Code Flow`?](#q7--что-такое-pkce-и-как-он-защищает-authorization-code-flow)
- [Q8. (!) Как работает `Client Credentials Flow`?](#q8--как-работает-client-credentials-flow)
- [Q9. Как работает `Device Authorization Flow`?](#q9-как-работает-device-authorization-flow)
- [Q10. (!) Чем `Authorization Code Flow` отличается от `Implicit Flow`?](#q10--чем-authorization-code-flow-отличается-от-implicit-flow)
- [Q11. Какие гранты убраны в `OAuth 2.1`?](#q11-какие-гранты-убраны-в-oauth-21)

**Токены (access, refresh, JWT)**
- [Q12. (!) Что такое `access token` и `refresh token`?](#q12--что-такое-access-token-и-refresh-token)
- [Q13. (!) Какова структура `JWT` токена?](#q13--какова-структура-jwt-токена)
- [Q14. Чем `JWT` отличается от opaque token?](#q14-чем-jwt-отличается-от-opaque-token)
- [Q15. Как ресурсный сервер валидирует `JWT`?](#q15-как-ресурсный-сервер-валидирует-jwt)
- [Q16. Что такое `refresh token rotation`?](#q16-что-такое-refresh-token-rotation)
- [Q17. Как отзывать токены (token revocation)?](#q17-как-отзывать-токены-token-revocation)
- [Q18. Что такое token introspection?](#q18-что-такое-token-introspection)
- [Q19. Что такое token binding и `DPoP`?](#q19-что-такое-token-binding-и-dpop)

**OpenID Connect (OIDC)**
- [Q20. (!) Что такое `OpenID Connect` и чем он отличается от `OAuth2`?](#q20--что-такое-openid-connect-и-чем-он-отличается-от-oauth2)
- [Q21. Какова структура `ID Token` в `OIDC`?](#q21-какова-структура-id-token-в-oidc)
- [Q22. Что такое `OIDC Discovery` и `UserInfo endpoint`?](#q22-что-такое-oidc-discovery-и-userinfo-endpoint)

**Spring Security OAuth2**
- [Q23. (!) Как настроить `OAuth2 Login` в `Spring Security`?](#q23--как-настроить-oauth2-login-в-spring-security)
- [Q24. (!) Как настроить `Resource Server` с JWT в `Spring Security`?](#q24--как-настроить-resource-server-с-jwt-в-spring-security)
- [Q25. Как реализовать `OAuth2` в микросервисной архитектуре?](#q25-как-реализовать-oauth2-в-микросервисной-архитектуре)
- [Q26. Как настроить `Spring Authorization Server`?](#q26-как-настроить-spring-authorization-server)

**Безопасность OAuth2**
- [Q27. (!) Какие основные угрозы существуют для `OAuth2`?](#q27--какие-основные-угрозы-существуют-для-oauth2)
- [Q28. Как работает `state` parameter и зачем он нужен?](#q28-как-работает-state-parameter-и-зачем-он-нужен)
- [Q29. Чеклист безопасности `OAuth2` для production](#q29-чеклист-безопасности-oauth2-для-production)

**Тестирование OAuth2**
- [Q30. Как тестировать `OAuth2` в `Spring Boot`?](#q30-как-тестировать-oauth2-в-spring-boot)

**Продвинутые темы**
- [Q31. (!) Что изменилось в `OAuth 2.1` по сравнению с `OAuth 2.0`?](#q31--что-изменилось-в-oauth-21-по-сравнению-с-oauth-20)
- [Q32. Какие стандартные `JWT claims` обязательны и что они означают?](#q32-какие-стандартные-jwt-claims-обязательны-и-что-они-означают)
- [Q33. (!) Как реализовать `Refresh Token Rotation` в Spring Boot?](#q33--как-реализовать-refresh-token-rotation-в-spring-boot)
- [Q34. Что такое `OAuth2 Backend for Frontend` (`BFF`) и когда его применять?](#q34-что-такое-oauth2-backend-for-frontend-bff-и-когда-его-применять)
- [Q35. Как защитить `OAuth2` от `CSRF` и `Token Leakage`?](#q35-как-защитить-oauth2-от-csrf-и-token-leakage)

**OAuth 2.1, PKCE, Token Introspection и OpenID Connect**
- [Q36. Что изменилось в OAuth 2.1 – детали спецификации?](#q36-что-изменилось-в-oauth-21--детали-спецификации)
- [Q37. Как работает PKCE – генерация code_verifier и code_challenge?](#q37-как-работает-pkce--генерация-code_verifier-и-code_challenge)
- [Q38. Что такое Token Introspection (RFC 7662) и как он работает?](#q38-что-такое-token-introspection-rfc-7662-и-как-он-работает)
- [Q39. Refresh Token Rotation – почему важна и как реализовать?](#q39-refresh-token-rotation--почему-важна-и-как-реализовать)
- [Q40. OAuth 2.0 Device Authorization Grant – для IoT и Smart TV](#q40-oauth-20-device-authorization-grant--для-iot-и-smart-tv)
- [Q41. Как настроить Spring Authorization Server с нуля?](#q41-как-настроить-spring-authorization-server-с-нуля)
- [Q42. OpenID Connect Claims – стандартные, кастомные, UserInfo endpoint](#q42-openid-connect-claims--стандартные-кастомные-userinfo-endpoint)

## Q1. (!) Что такое `OAuth2` и зачем он нужен?

**OAuth 2.0** задаёт правила получения ограниченного доступа к защищённым ресурсам. При делегировании владелец позволяет приложению выполнить определённые действия от его имени. Для работы от собственного имени клиент может получить отдельные полномочия без участия пользователя.

```mermaid
flowchart LR
    U[Владелец календаря] -->|Планирует поездку| C[Планировщик]
    C -->|Нужны свободные даты| R[API календаря]
    U -->|Управляет расписанием| R
```

Планировщику достаточно чтения событий. При использовании Authorization Code пользователь подтверждает доступ у поставщика календаря, а планировщик получает токен с выданными полномочиями. Пароль календаря ему не нужен. API проверяет токен и применяет собственные ограничения к запрошенному календарю.

OAuth сам по себе не задаёт для клиента процедуру входа пользователя. Эту задачу решает [OpenID Connect](#q20--что-такое-openid-connect-и-чем-он-отличается-от-oauth2). См. [RFC 6749](https://www.rfc-editor.org/rfc/rfc6749.html#section-1).

## Q2. (!) Какие роли определены в `OAuth2`?

В примере с календарём участвуют четыре **логические роли**.

| Роль | Кто выполняет | За что отвечает |
|---|---|---|
| Resource Owner | Владелец календаря | Вправе предоставить доступ к ресурсу |
| Client | Планировщик | Запрашивает и использует доступ |
| Authorization Server (AS) | Сервер авторизации | Проверяет основания для выдачи токена и выдаёт его |
| Resource Server (RS) | API календаря | Проверяет токен и обслуживает разрешённые запросы |

AS и RS могут работать в одном процессе. Клиент иногда действует от своего имени. Браузер участвует в перенаправлениях как пользовательский агент и не образует пятую роль. См. [RFC 6749, раздел 1.1](https://www.rfc-editor.org/rfc/rfc6749.html#section-1.1).

## Q3. (!) Чем отличается авторизация от аутентификации в контексте `OAuth2`?

**Аутентификация** устанавливает, кто участвует в обмене. **Авторизация** определяет доступные действия. AS может проверить пользователя через пароль или MFA, а при обращении к token endpoint удостоверить конфиденциального клиента. Способ входа человека базовый OAuth не стандартизирует.

Допустим, API разрешило планировщику читать события. Это результат авторизации. Чтобы создать локальную сессию именно для вошедшего человека, планировщику нужен согласованный протокол входа. В OIDC он проверяет предназначенный ему ID Token, а к API обращается с access token.

См. [OIDC Core](https://openid.net/specs/openid-connect-core-1_0.html#Introduction) и [паттерны аутентификации и авторизации](authentication-authorization-patterns-interview.md).

## Q4. Какие типы клиентов определены в `OAuth2`?

[RFC 6749](https://www.rfc-editor.org/rfc/rfc6749.html#section-2.1) различает **confidential** и **public** по способности защищать клиентские учётные данные или надёжно удостоверять клиента другим способом.

```mermaid
flowchart LR
    P[Одно приложение] --> A[JavaScript в браузере]
    P --> B[Сервер под контролем оператора]
    A --> C[Запросы пользователя]
    B --> D[Ключ в защищённом хранилище]
```

Сервер, который может защищать свой ключ и аутентифицироваться им, подходит для confidential. Общий секрет, встроенный в распространяемый код мобильного, настольного приложения или SPA, не обеспечивает надёжную аутентификацию всех установок. Такого клиента обычно регистрируют как public. Сам `client_id` открыт.

Если компоненты продукта отдельно участвуют в OAuth и имеют разные свойства, их можно зарегистрировать раздельно. При использовании BFF единственным OAuth-клиентом может быть сервер. В потоке кода публичный клиент использует PKCE. Конфиденциальный клиент также может сочетать PKCE с собственной аутентификацией.

## Q5. Что такое scope в `OAuth2`?

**Scope** обозначает область доступа. Параметр `scope` содержит разделённые пробелами строки с учётом регистра. Словарь задаёт конкретный API или профиль. Порядок значений роли не играет.

```text
Клиент запросил: repos:read repos:write
Сервер выдал: repos:read
Чтение требует repos:read, запись требует repos:write.
У пользователя есть оба права, токен действителен для этого API.
```

Для этого токена доступно чтение. AS вправе сузить запрос и должен сообщить изменённую область в ответе. API проверяет фактически выданные полномочия и дополнительно проверяет доступ к конкретному объекту. Клиенту стоит запрашивать минимум необходимых прав.

```java
@PreAuthorize("hasAuthority('SCOPE_repos:read')")
public List<Repository> listVisible() {
    return repositoryService.visibleForCurrentUser();
}
```

Здесь Spring Method Security включена, а стандартный конвертер добавляет префикс `SCOPE_`. В OIDC `openid` включает запрос аутентификации, `profile` и `email` запрашивают группы атрибутов, `offline_access` запрашивает доступ в отсутствие пользователя. Фактическая выдача зависит от политики. См. [RFC 6749](https://www.rfc-editor.org/rfc/rfc6749.html#section-3.3) и [OIDC Core](https://openid.net/specs/openid-connect-core-1_0.html#OfflineAccess).

## Q6. (!) Как работает `Authorization Code Flow`?

В **Authorization Code** через браузер возвращают короткоживущий одноразовый код. В примере его обменивает конфиденциальный серверный клиент. Вариант с публичным клиентом может выполнять обмен из самого приложения.

```mermaid
sequenceDiagram
    participant U as Браузер
    participant C as Сервер планировщика
    participant AS as Сервер авторизации
    U->>C: Подключить календарь
    C-->>U: Перенаправление на authorize
    U->>AS: response_type=code, redirect_uri, state, challenge S256
    AS->>U: Вход и запрос согласия при необходимости
    AS-->>U: Перенаправление на зарегистрированный callback
    U->>C: Ответ на запрос авторизации
    C->>AS: Обращение к token endpoint
```

Клиент заранее сохраняет состояние операции и PKCE verifier. AS сверяет адрес возврата с зарегистрированным. В callback клиент проверяет связь ответа с запросом и ожидаемого издателя. При успехе он передаёт код, `grant_type=authorization_code` и `code_verifier` на token endpoint и проходит клиентскую аутентификацию. В OAuth 2.0 при переданном ранее `redirect_uri` повторяет то же значение.

AS проверяет код, срок, привязку к клиенту, адрес и PKCE. При успешном обмене выдаёт access token и, если разрешено, refresh token. Планировщик использует access token для API. Время жизни кода ограничивает AS, RFC 6749 рекомендует не более десяти минут. Код нельзя обменять второй раз даже до истечения срока.

См. [RFC 6749](https://www.rfc-editor.org/rfc/rfc6749.html#section-4.1), [RFC 9700](https://www.rfc-editor.org/rfc/rfc9700.html#section-2.1.1) и различие версий в Q36.

## Q7. (!) Что такое `PKCE` и как он защищает `Authorization Code Flow`?

**PKCE** (Proof Key for Code Exchange) связывает две стадии одной операции. Клиент создаёт случайный `code_verifier` и передаёт его производное значение `code_challenge` с методом S256 в запросе авторизации. AS связывает параметры с выдаваемым кодом.

```mermaid
sequenceDiagram
    participant C as Клиент
    participant AS as Сервер авторизации
    C->>AS: Запрос авторизации, метод S256
    AS-->>C: Код через браузер
    C->>AS: Запрос обмена кода
    AS->>AS: Проверка связи с первой стадией
```

При обмене клиент передаёт исходный verifier. Сервер заново вычисляет Base64url без заполнения от SHA-256 ASCII-строки verifier и сверяет результат с сохранённым challenge. Одного кода для успешного обмена недостаточно.

Это проверка конкретной операции. Она не присваивает публичному приложению конфиденциальный статус и не отменяет настроенную аутентификацию серверного клиента. Для каждого нового запроса нужна своя пара значений. В Q37 приведён пример на Java. См. [RFC 7636](https://www.rfc-editor.org/rfc/rfc7636.html#section-4).

## Q8. (!) Как работает `Client Credentials Flow`?

**Client Credentials** применяется конфиденциальным клиентом для собственных ресурсов либо доступа, заранее согласованного с их владельцем. В момент выдачи нет интерактивного входа пользователя.

```mermaid
sequenceDiagram
    participant S as Планировщик отчётов
    participant AS as Сервер авторизации
    participant R as API заказов
    Note over S,R: Ночной расчёт по заранее согласованным правам
    S->>AS: Запрос доступа к статистике
    AS-->>S: Результат выдачи
    S->>R: Чтение статистики
```

Сервис аутентифицируется на token endpoint и передаёт `grant_type=client_credentials` и нужный scope. Возможны согласованные способы клиентской аутентификации, включая ключевую пару. В ответ по RFC 6749 обычно не включают refresh token. Для следующего срока сервис заново запрашивает доступ.

```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          stats:
            client-id: reports
            client-secret: ${REPORTS_CLIENT_SECRET}
            authorization-grant-type: client_credentials
            scope: stats:read
        provider:
          stats:
            token-uri: https://auth.example.org/oauth2/token
```

Для фоновой задачи вне HTTP-запроса подходит `AuthorizedClientServiceOAuth2AuthorizedClientManager` с провайдером client credentials. Передают стабильный служебный principal для хранения авторизованного клиента. Для WebClient из servlet-приложения можно указать регистрацию для отдельного вызова при установленном OAuth-фильтре и настроенном менеджере.

```java
return statsClient.get().uri("/stats")
    .attributes(ServletOAuth2AuthorizedClientExchangeFilterFunction
        .clientRegistrationId("stats"))
    .retrieve().bodyToMono(Stats.class);
```

Клиент направляют только к доверенному API. См. [RFC 6749](https://www.rfc-editor.org/rfc/rfc6749.html#section-4.4), [Spring OAuth2 Client](https://docs.spring.io/spring-security/reference/servlet/oauth2/client/core.html) и [микросервисы](../architecture/microservices-interview.md).

## Q9. Как работает `Device Authorization Flow`?

**Device Authorization Grant** позволяет подтвердить доступ для Smart TV, консоли, CLI или устройства IoT через браузер на другом устройстве. Здесь телевизор умеет выполнять HTTPS-запросы, а вводить данные удобнее на телефоне.

```mermaid
sequenceDiagram
    participant D as Телевизор
    participant AS as Сервер авторизации
    participant U as Владелец с телефоном
    D->>AS: Запрос авторизации устройства
    AS-->>D: device_code, user_code, verification_uri, expires_in, interval
    D-->>U: Инструкция на экране
    U->>AS: Подтверждение доступа в браузере
```

Телевизор показывает `user_code` и `verification_uri`. Владелец открывает страницу на телефоне, сверяет устройство и подтверждает доступ. Возможен QR-код с `verification_uri_complete`. Служебный `device_code` остаётся у телевизора. Сам телевизор периодически запрашивает результат на token endpoint, соблюдая интервал и срок. Одобрение не требует передачи пароля на телевизор.

См. [RFC 8628](https://www.rfc-editor.org/rfc/rfc8628.html#section-3). Состояния опроса разобраны в Q40.

## Q10. (!) Чем `Authorization Code Flow` отличается от `Implicit Flow`?

При **Authorization Code** ответ авторизации содержит код. Для токена клиент выполняет отдельный обмен. В историческом **Implicit** (`response_type=token`) токен возвращался в самом ответе авторизации, обычно во фрагменте URI.

```mermaid
flowchart LR
    B[Браузер] --> A[Authorization endpoint]
    A --> C[Ответ при response_type=code]
    A --> I[Ответ при response_type=token]
```

Фрагмент после `#` доступен браузеру и странице. Он не входит в HTTP-запрос к серверу и в стандартный заголовок Referer. Поэтому объяснять отказ от Implicit обязательным попаданием фрагмента в серверные журналы ошибочно. Проблема в доставке самого токена через браузер и отсутствии отдельного защищённого обмена кода. Для Implicit RFC 6749 запрещает выдавать refresh token. Для потока кода выдача возможна по политике.

Для нового интерактивного клиента используют код с PKCE. В SPA без BFF токен всё равно может оказаться в памяти JavaScript после обмена. См. [RFC 9700](https://www.rfc-editor.org/rfc/rfc9700.html#section-2.1.2) и [Referer в RFC 9110](https://www.rfc-editor.org/rfc/rfc9110.html#section-10.1.3).

## Q11. Какие гранты убраны в `OAuth 2.1`?

В [проект OAuth 2.1, редакция 18](https://datatracker.ietf.org/doc/html/draft-ietf-oauth-v2-1-18#section-10) не вошли два гранта из RFC 6749.

```text
Сравните исходный RFC 6749 с проектом OAuth 2.1 редакции 18 (Internet-Draft).
Какие гранты из RFC 6749 отсутствуют в этой редакции?
```

- **Implicit** передавал access token в ответе авторизации. Для веб-приложения используют код с PKCE.
- **Resource Owner Password Credentials (ROPC)** требовал от клиента принимать пароль пользователя. Для интерактивного приложения вход переносят к провайдеру. Для устройства с неудобным вводом рассматривают RFC 8628.

Client Credentials сохраняется для служебного доступа. Он не заменяет делегирование пользователем. Уже в действующем [RFC 9700](https://www.rfc-editor.org/rfc/rfc9700.html#section-2.4) ROPC запрещён, а выдача access token в ответе авторизации не рекомендуется. Статус конкретной редакции OAuth 2.1 проверяют отдельно.

## Q12. (!) Что такое `access token` и `refresh token`?

**Access token** клиент предъявляет защищённому API. **Refresh token** позволяет тому же клиенту получить новый access token у AS в пределах ранее выданного разрешения. Его не посылают бизнес-API вместе с запросом данных.

```mermaid
sequenceDiagram
    participant C as Клиент
    participant AS as Сервер авторизации
    participant RS as API
    AS-->>C: Выданы два токена
    C->>RS: Чтение календаря
    Note over C: Срок доступа подходит к концу
    C->>AS: Запрос обновления
    AS-->>C: Результат обновления
```

Например, приложение получает доступ на десять минут и может обновить его без нового входа. Для этого на token endpoint передают `grant_type=refresh_token` и refresh token, а клиент проходит предусмотренную аутентификацию. Если выдан новый refresh token, старый заменяют. При обновлении можно запросить только scope из исходного разрешения владельца. Текущий access token может содержать меньший набор прав. Например, если владелец разрешил чтение и запись, а текущий токен позволяет только чтение, новый токен может дать запись в пределах исходного разрешения.

Точный срок, формат и само наличие refresh token зависят от политики. Клиенту не нужно ждать ошибки HTTP. При 401 сначала выясняют причину и учитывают безопасность повторного выполнения операции. См. [RFC 6749](https://www.rfc-editor.org/rfc/rfc6749.html#section-6).

## Q13. (!) Какова структура `JWT` токена?

Для **подписанного JWT в компактном формате JWS** используют три сегмента Base64url без заполнения, разделённые точками. Первый содержит защищённый заголовок, второй набор утверждений (claims), третий подпись или MAC. Для компактного зашифрованного JWE предусмотрено пять сегментов.

```text
Формат примера: подписанный JWT, компактная сериализация JWS без шифрования.
Алгоритм издателя: RS256. Идентификатор его ключа: key-1.
```

Так выглядят первые два сегмента после декодирования. Это учебные данные, которые сами по себе ещё не прошли проверку.

```json
{"alg":"RS256","typ":"at+jwt","kid":"key-1"}
```

```json
{
  "iss": "https://auth.example.org",
  "sub": "user-123",
  "aud": "orders",
  "client_id": "planner",
  "iat": 1900000000,
  "exp": 1900000600,
  "jti": "sample-7",
  "scope": "orders:read"
}
```

Вход для подписи составляют из первых двух **закодированных** сегментов с точкой между ними. При RS256 проверяют подпись открытым RSA-ключом, при ES256 применяют ECDSA. В HS256 и создание, и проверка MAC требуют общего секрета. Допустимые алгоритмы и доверенный источник ключей задаёт получатель. Для подписанного access token по RFC 9068 значение `none` неприемлемо.

Подпись не скрывает содержимое. Включают только нужные адресату данные. См. [JWT](https://www.rfc-editor.org/rfc/rfc7519.html), [JWS](https://www.rfc-editor.org/rfc/rfc7515.html#section-3.1), [JWE](https://www.rfc-editor.org/rfc/rfc7516.html#section-3.1) и [безопасность приложений](application-security-interview.md).

## Q14. Чем `JWT` отличается от opaque token?

**JWT** описывает формат. **Opaque** означает, что получатель не интерпретирует внутреннее представление. Даже JWT может быть непрозрачным для приложения-клиента, которое просто передаёт токен API.

```text
API A получает подписанный JWT и имеет доверенные ключи и правила его проверки.
API B получает случайный идентификатор. Сведения о нём доступны B только через introspection.
```

A может локально проверить подпись и утверждения. При этом обновление ключей может требовать сети, а для досрочного отзыва нужен источник актуального состояния. B обращается к AS за сведениями об идентификаторе. Такой подход не раскрывает клиенту профиль через открытые поля токена, но добавляет зависимость от доступности AS.

В другой архитектуре получатель может иметь доступ к общему хранилищу или обращаться за статусом JWT. Время обнаружения отзыва зависит от распространения состояния и кешей. Формат сам по себе не гарантирует ни скорость, ни немедленный отзыв. См. [RFC 7662](https://www.rfc-editor.org/rfc/rfc7662.html) и [профиль access token](https://www.rfc-editor.org/rfc/rfc9068.html).

## Q15. Как ресурсный сервер валидирует `JWT`?

Ресурсный сервер определяет, какие токены предназначены именно ему. Далее приведён пример обычного Bearer API с ответами по RFC 6750 без дополнительного сокрытия ресурсов.

```text
GET /orders/17 требует аудиторию orders и выданный scope orders:read.
API использует рекомендуемые статусы Bearer из RFC 6750 §3.1.
Ресурс существует, API не скрывает его через 404. Остальные права на объект есть.
Определите HTTP-статус и причину отказа для каждого запроса.
Токен X: aud = billing, scope = orders:read.
Токен Y: aud = orders, scope = orders:write. Запись не включает чтение.
Подпись, издатель, тип, время и остальные обязательные поля корректны.
```

```mermaid
flowchart LR
    T[Токен] --> V[Проверка по профилю]
    V --> A[Проверка полномочий]
    A --> R[Доступ к объекту]
```

1. По настройкам API выбирают допустимые типы, алгоритмы, издателя и источник ключей. Для RFC 9068 проверяют тип `at+jwt` или `application/at+jwt`.
2. Из доверенного набора JWKS подбирают совместимый открытый ключ, обычно по `kid`. Проверяют подпись библиотекой. Набор можно кешировать и обновлять при смене ключей.
3. Проверяют обязательные поля профиля, точный `iss`, присутствие идентификатора API в `aud`, срок `exp` и при наличии `nbf` с согласованным допуском часов.
4. Для принятого токена проверяют scope, права субъекта и доступ к запрошенному объекту.

X предназначен другому API, поэтому типичный ответ 401 `invalid_token`. Y принят, но чтение не разрешено, поэтому ответ 403 `insufficient_scope`. Аудитория access token здесь обозначает API. У ID Token аудиторией служит клиент.

См. [RFC 9068](https://www.rfc-editor.org/rfc/rfc9068.html#section-4), [RFC 6750](https://www.rfc-editor.org/rfc/rfc6750.html#section-3.1) и [JWT в Spring Security](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html).

## Q16. Что такое `refresh token rotation`?

При **ротации refresh token** сервер при успешном обновлении выдаёт новый refresh token и прекращает принимать предыдущий. Для обнаружения повторов сохраняют связь между выпусками в рамках одного разрешения (grant).

```mermaid
sequenceDiagram
    participant C as Клиент
    participant AS as Сервер авторизации
    C->>AS: Обновление по R1
    AS-->>C: Новый доступ и R2
    Note over C: Ответ может не дойти до клиента
    C->>AS: Ещё один запрос с R1
```

По [RFC 9700](https://www.rfc-editor.org/rfc/rfc9700.html#section-4.14.2) при распознанном повторе сервер отзывает активный refresh token связанной цепочки. По одному повтору нельзя установить, кто сделал первый запрос. Причиной может оказаться потерянный ответ или параллельное обновление. Независимые входы пользователя не обязательно относятся к этой цепочке.

Для публичных клиентов, которым выдают refresh token, RFC 9700 требует механизм обнаружения повторного предъявления посредством ротации либо привязку к отправителю. Реализация и гонки разобраны в Q33 и Q39.

## Q17. Как отзывать токены (token revocation)?

[RFC 7009](https://www.rfc-editor.org/rfc/rfc7009.html) описывает запрос клиента к AS на прекращение действия токена. Сервер с поддержкой этого стандарта обязан уметь отзывать refresh token и должен по возможности поддерживать отзыв access token.

```text
Клиент выходит из приложения. AS поддерживает отзыв по RFC 7009.
API проверяет подпись и срок JWT локально. События отзыва в API не доставляются.
До окончания действия access token осталось восемь минут.
```

Клиент обращается по HTTPS к адресу отзыва, проходит предусмотренную аутентификацию и передаёт форму с параметром `token`. Необязательный `token_type_hint` помогает поиску. При успешном отзыве и при недействительном токене возможен одинаковый HTTP 200. По этому ответу нельзя узнать, был ли токен ранее активен.

При выходе планировщик отправляет refresh token. Ниже запрос с условным токеном. Клиент аутентифицируется по mTLS согласно [RFC 8705 § 2](https://www.rfc-editor.org/rfc/rfc8705.html#section-2) и передаёт в форме свой `client_id`. Адрес `/oauth2/revoke` задан провайдером.

```http
POST /oauth2/revoke HTTP/1.1
Host: auth.example.org
Content-Type: application/x-www-form-urlencoded

client_id=planner&token=fixture-refresh-R1&token_type_hint=refresh_token
```

В примере отзыв у AS не меняет подпись уже выданного JWT. Если API должно прекратить приём раньше срока, нужно сверять статус, получать события либо проверять список отзыва, например по паре издатель и `jti`. Для списка определяют сроки хранения, задержку доставки и поведение при сбоях. Короткий срок лишь ограничивает ожидание. Завершение локальной сессии и выход у провайдера рассматривают отдельно.

## Q18. Что такое token introspection?

**Introspection** позволяет авторизованному получателю запросить у AS состояние токена и доступные ему метаданные. В [RFC 7662](https://www.rfc-editor.org/rfc/rfc7662.html#section-2.2) обязательным полем успешного ответа является логическое `active`. Остальные поля зависят от разрешений вызывающей стороны и политики AS.

```json
{
  "active": true,
  "scope": "orders:read",
  "client_id": "planner",
  "sub": "user-123",
  "aud": "orders"
}
```

API заказов удостоверяется перед AS собственным способом, передаёт проверяемый токен через защищённый запрос и получает результат. В примере состояние положительное, но из него не следует право изменять заказ. API проверяет назначение, выданную область и доступ к конкретному объекту.

Операция подходит и для ссылочных токенов, и для JWT, если сервер их поддерживает. Она не продлевает доступ. Недоступность AS отличается от ответа `active: false`. В обоих случаях при обязательной онлайн-проверке без запасного источника подтверждения доступ не предоставляют. Кеширование разобрано в Q38.

## Q19. Что такое token binding и `DPoP`?

**Привязка к отправителю** означает, что предъявитель подтверждает владение определённым ключом. Здесь речь о sender-constrained tokens. DPoP (Demonstrating Proof of Possession) делает это на прикладном уровне. Альтернативой служит привязка к клиентскому сертификату в [mTLS](mtls-interview.md).

```mermaid
sequenceDiagram
    participant C as Клиент
    participant AS as Сервер авторизации
    participant R as API
    C->>AS: Запрос токена с DPoP proof
    AS-->>C: Токен типа DPoP
    C->>R: Запрос защищённого ресурса
```

Сервер связывает токен с отпечатком открытого ключа, например через `cnf.jkt`. Для запроса защищённого API клиент применяет схему `Authorization: DPoP <access_token>` и передаёт отдельное доказательство в заголовке `DPoP`. Оно подписано закрытым ключом клиента.

API проверяет сам токен, подпись доказательства и соответствие ключа привязке. Проверки охватывают HTTP-метод (`htm`), целевой URI без query и фрагмента (`htu`), свежесть (`iat`), идентификатор доказательства (`jti`), хеш access token (`ath`) и при необходимости nonce сервера. Для обнаружения повторов нужна соответствующая политика учёта доказательств. Защита содержимого запроса по-прежнему требует TLS. См. [RFC 9449](https://www.rfc-editor.org/rfc/rfc9449.html#section-7).

## Q20. (!) Что такое `OpenID Connect` и чем он отличается от `OAuth2`?

**OpenID Connect** добавляет к OAuth 2.0 стандартный способ сообщить клиенту о результате аутентификации пользователя. Клиент запрашивает `openid`. В потоке кода при успешном обмене он получает ID Token для себя и access token для разрешённых ресурсов.

```mermaid
flowchart LR
    U[Пользователь] --> C[Планировщик]
    C --> L[Войти через провайдера]
    C --> S[Прочитать календарь]
```

Для входа клиент проверяет ID Token и связывает локальную запись с парой `iss` и `sub`. Для чтения календаря требуется access token с нужной аудиторией и правами. Дополнительные профильные данные могут прийти через UserInfo. Метаданные сервера доступны и в OAuth через RFC 8414, поэтому сам факт наличия Discovery не доказывает вход пользователя.

См. [OIDC Core](https://openid.net/specs/openid-connect-core-1_0.html#CodeFlowAuth), [RFC 8414](https://www.rfc-editor.org/rfc/rfc8414.html) и [паттерны входа](authentication-authorization-patterns-interview.md).

## Q21. Какова структура `ID Token` в `OIDC`?

**ID Token** представляет собой JWT с утверждениями об аутентификации. Получатель проверяет его в контексте своей регистрации и исходного запроса.

```text
OIDC Authorization Code. Клиент planner передал nonce n-17.
ID Token получен от token endpoint, подписан доверенным ключом.
Есть iss, sub, aud с единственным значением planner, exp, iat и nonce n-17.
Нет at_hash. Все остальные проверки OIDC и текущего запроса пройдены,
включая проверку срока, издателя и того, что операция ещё не была использована.
Достаточно ли отсутствия at_hash, чтобы отклонить этот ID Token?
```

В [OIDC Core](https://openid.net/specs/openid-connect-core-1_0.html#IDToken) обязательны `iss` (издатель), `sub` (субъект у издателя), `aud` (аудитория с идентификатором клиента), `exp` (окончание действия) и `iat` (время выдачи). Если отправлен `nonce`, он должен вернуться и совпасть. При запросе `max_age` нужен `auth_time`. Для нескольких аудиторий отдельно учитывают `azp` и доверие к дополнительным получателям.

В указанном потоке отсутствие `at_hash` допустимо. Когда поле есть, оно позволяет сверить связь ID Token с полученным access token. В ответе token endpoint потока кода базовый OIDC Core разрешает клиенту выполнить эту проверку. Когда access token выдают вместе с ID Token непосредственно через authorization endpoint, условия для этого хеша другие. В примере нет основания отвергнуть ID Token из-за его отсутствия. Для обращения к API всё равно нужен access token. См. [валидацию ID Token](https://openid.net/specs/openid-connect-core-1_0.html#IDTokenValidation).

## Q22. Что такое `OIDC Discovery` и `UserInfo endpoint`?

**Discovery** сообщает клиенту настройки провайдера. Начиная с доверенного issuer, клиент получает документ `/.well-known/openid-configuration` по правилам OIDC Discovery и сверяет значение issuer. Пример ниже показывает часть метаданных.

```json
{
  "issuer": "https://auth.example.org",
  "authorization_endpoint": "https://auth.example.org/oauth2/authorize",
  "token_endpoint": "https://auth.example.org/oauth2/token",
  "jwks_uri": "https://auth.example.org/oauth2/jwks",
  "userinfo_endpoint": "https://auth.example.org/userinfo"
}
```

**UserInfo** возвращает разрешённые сведения о пользователе по подходящему access token. Запрос на адрес из метаданных выглядит так. Значение токена условное, в рабочем запросе его передают по TLS.

```http
GET /userinfo HTTP/1.1
Host: auth.example.org
Authorization: Bearer fixture-userinfo-access
```

Клиент обязан сверить `sub` ответа с `sub` проверенного ID Token. Если идентификаторы различаются, использовать атрибуты ответа нельзя.

```json
{"sub":"user-123","name":"Иван","email_verified":true}
```

В Spring настройка `issuer-uri` позволяет получить метаданные поддерживаемого провайдера. Конкретные атрибуты зависят от доступных данных и разрешений. См. [OIDC Discovery](https://openid.net/specs/openid-connect-discovery-1_0.html#ProviderConfig) и [UserInfo](https://openid.net/specs/openid-connect-core-1_0.html#UserInfo).

## Q23. (!) Как настроить `OAuth2 Login` в `Spring Security`?

Для входа через провайдера приложение выступает OAuth-клиентом. В Spring Boot подключают поддержку OAuth2 Client, задают регистрацию клиента и параметры провайдера. В этом примере используется OIDC.

```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          planner:
            provider: company
            client-id: planner
            client-secret: ${PLANNER_CLIENT_SECRET}
            authorization-grant-type: authorization_code
            redirect-uri: "{baseUrl}/login/oauth2/code/{registrationId}"
            scope: openid, profile
        provider:
          company:
            issuer-uri: https://auth.example.org
```

При внешнем адресе `https://app.example.org` регистрируют у провайдера `https://app.example.org/login/oauth2/code/planner`. Запуск входа по умолчанию доступен через `/oauth2/authorization/planner`. За обратным прокси проверяют корректность внешнего базового адреса.

```java
@Bean
SecurityFilterChain login(HttpSecurity http) throws Exception {
    return http.authorizeHttpRequests(a -> a
            .requestMatchers("/", "/public/**").permitAll()
            .anyRequest().authenticated())
        .oauth2Login(withDefaults())
        .build();
}
```

Здесь и далее `withDefaults` импортирован статически из `org.springframework.security.config.Customizer`. Используется стандартная страница входа. Для своей страницы надо реализовать доступный маршрут и ссылку начала входа.

При scope `openid` настройку загрузки профиля выполняют через `oidcUserService`. Для обычного OAuth-провайдера используется `userService`. Параметры Google можно взять из встроенного профиля, для Keycloak задают issuer конкретного realm. В Spring Security 7.2.0 стандартный resolver добавляет PKCE для регистрации с методом аутентификации `none` или с `requireProofKey=true`. Builder клиентской регистрации для гранта кода выставляет `requireProofKey=true` по умолчанию. Поэтому стандартная регистрация конфиденциального клиента `planner` из примера тоже отправляет PKCE. Если для совместимости конфиденциальному клиенту явно установили `requireProofKey=false`, стандартный resolver для него PKCE не добавит. Для публичного клиента с методом `none` условие по-прежнему выполняется. Для новой интеграции настройку согласуют с провайдером, поддерживающим S256. См. [ClientRegistration 7.2.0](https://github.com/spring-projects/spring-security/blob/7.2.0/oauth2/oauth2-client/src/main/java/org/springframework/security/oauth2/client/registration/ClientRegistration.java#L733-L757).

См. [OAuth2 Login](https://docs.spring.io/spring-security/reference/servlet/oauth2/login/core.html), [условия PKCE](https://docs.spring.io/spring-security/reference/servlet/oauth2/client/authorization-grants.html) и [Spring Security](../frameworks/spring/spring-security-interview.md).

## Q24. (!) Как настроить `Resource Server` с JWT в `Spring Security`?

В приложении с поддержкой OAuth2 Resource Server и JOSE задают доверенного издателя и аудиторию API. В примере используются собственный профиль JWT и стандартный преобразователь scope вместе с отдельным преобразователем ролей.

```text
Spring Security 7.2. Включена @EnableMethodSecurity.
Проверенный JWT для orders содержит roles=["ADMIN"] и scope="admin:read".
Метод требует hasRole('ADMIN') and hasAuthority('SCOPE_admin:read').
Сейчас единственный JwtGrantedAuthoritiesConverter читает roles с префиксом ROLE_.
```

Текущий конвертер даёт только `ROLE_ADMIN`. Условие метода не выполняется. Оба набора полномочий нужны одновременно.

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: https://auth.example.org
          audiences: [orders]
```

Когда Boot создаёт декодер по настройкам, `issuer-uri` позволяет получить метаданные и проверить издателя. Одно значение `jwk-set-uri` задаёт источник ключей и само по себе не задаёт ожидаемый `iss`. Можно указать оба адреса. Для собственного `JwtDecoder` правила настраивают в нём явно, в том числе обязательность полей выбранного профиля.

```java
static JwtAuthenticationConverter converter() {
    var roles = new JwtGrantedAuthoritiesConverter();
    roles.setAuthoritiesClaimName("roles");
    roles.setAuthorityPrefix("ROLE_");
    var converter = new JwtAuthenticationConverter();
    converter.setJwtGrantedAuthoritiesConverter(
        new DelegatingJwtGrantedAuthoritiesConverter(
            new JwtGrantedAuthoritiesConverter(), roles));
    return converter;
}

@Bean
SecurityFilterChain api(HttpSecurity http) throws Exception {
    return http.authorizeHttpRequests(a -> a.anyRequest().authenticated())
        .oauth2ResourceServer(o -> o.jwt(j ->
            j.jwtAuthenticationConverter(converter())))
        .build();
}
```

В приложении с `@EnableMethodSecurity` защищаем метод контроллера.

```java
@GetMapping("/admin")
@PreAuthorize("hasRole('ADMIN') and hasAuthority('SCOPE_admin:read')")
public String read() {
    return "ok";
}
```

Для чтения субъекта можно принять `@AuthenticationPrincipal Jwt jwt` и вызвать `jwt.getSubject()`. Необязательные поля профиля проверяют на отсутствие. Если аутентификация API не опирается на сессию, можно задать `SessionCreationPolicy.STATELESS`. Необходимость защиты CSRF зависит от автоматически отправляемых браузером данных, одного STATELESS для решения недостаточно.

См. [проверку JWT и преобразование полномочий](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html).

## Q25. Как реализовать `OAuth2` в микросервисной архитектуре?

Сначала определяют, **от чьего имени** вызывается следующий сервис и для какого API выдан токен.

```mermaid
flowchart LR
    U[Пользователь] --> G[Gateway]
    G --> A[Orders]
    A --> B[Billing]
    AS[Общий издатель] -.-> A
    AS -.-> B
```

```text
У Orders есть пользовательский токен с единственной аудиторией orders.
Billing принимает только аудиторию billing и требует контекст пользователя.
Общий AS поддерживает обмен токенов для этого делегирования.
```

Здесь нужен токен для Billing. Orders может запросить у AS обмен по RFC 8693, указав целевой ресурс и минимальные полномочия. AS проверяет право на такое делегирование. Billing самостоятельно проверяет новый токен, аудиторию, полномочия и доступ к объекту. Общий набор JWKS упрощает проверку подписей, но не делает токены взаимозаменяемыми.

- **Token relay** применим, если исходный токен разрешено передавать дальше, он уже предназначен целевому сервису и выполняются требования привязки.
- **Client Credentials** подходит для технического вызова от самого сервиса. Его одного недостаточно для подтверждения прав пользователя.
- **Token exchange** позволяет получить другой токен, если это поддержано политикой. Уменьшение scope нужно обеспечить при выдаче.

Для явной передачи в WebClient заранее проверяют назначение токена и фиксируют доверенный адрес. Для текущей аутентификации ресурсного сервера в servlet-приложении есть `ServletBearerExchangeFilterFunction`. Фильтр предназначают только конкретному получателю. `OAuth2AuthorizedClientManager` решает другую задачу, управляя авторизованными клиентами.

См. [RFC 8693](https://www.rfc-editor.org/rfc/rfc8693.html), [Spring Bearer Tokens](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/bearer-tokens.html) и [микросервисы](../architecture/microservices-interview.md).

## Q26. Как настроить `Spring Authorization Server`?

**Spring Authorization Server** реализует сервер выдачи токенов. В Spring Security 7 поддержка входит в линейку Spring Security. Она нужна, если команда отвечает за регистрацию клиентов, процесс выдачи, ключи и жизненный цикл разрешений. Подключение к готовому провайдеру рассмотрено в Q23.

```text
Организация сама регистрирует клиентов и выдаёт им подписанные токены.
Нужны вход пользователя через форму и метаданные OIDC.
Используется Spring Security 7.2, внешнего провайдера нет.
```

Для этой конфигурации определяют зарегистрированных клиентов, источник пользовательской аутентификации, настройки issuer и ключи. В цепочке фильтров включают протоколы сервера и отдельно OIDC. Для работы UserInfo требуется декодер JWT. Метаданные открытых ключей публикуются при наличии подходящего `JWKSource`.

```java
@Bean
SecurityFilterChain server(HttpSecurity http) throws Exception {
    return http.authorizeHttpRequests(a -> a.anyRequest().authenticated())
        .formLogin(withDefaults())
        .oauth2AuthorizationServer(as -> as.oidc(withDefaults()))
        .build();
}
```

В старых примерах встречается `applyDefaultSecurity`. Для приведённой версии используем DSL из [руководства Spring Security](https://docs.spring.io/spring-security/reference/servlet/oauth2/authorization-server/getting-started.html). Пример остальных компонентов и границы учебной конфигурации приведены в Q41.

## Q27. (!) Какие основные угрозы существуют для `OAuth2`?

Риски различаются по стадии обработки. Для веб-приложения с серверным клиентом рассмотрим три независимых требования.

```text
Сервер авторизации должен вернуть ответ только на зарегистрированный HTTPS-адрес.
Обмен кода должен быть связан с исходным запросом через PKCE.
Клиент выбрал одноразовый state для связи callback с браузером.
Какая сторона выполняет каждую из трёх проверок и на каком шаге?
```

AS точно сопоставляет адрес до ответа, чтобы направить его зарегистрированному получателю. При обмене AS проверяет PKCE, чтобы код мог обменять клиент, предъявивший доказательство для этой операции. Клиент сопоставляет state с сохранённой операцией в этом браузере, чтобы отклонить callback без подходящего начала входа. При работе с несколькими издателями нужно удостовериться, что ответ получен от ожидаемого AS. Сам обработчик возврата не должен перенаправлять пользователя на произвольные адреса.

После выдачи работают другие меры. Для предотвращения раскрытия токенов исключают их из URL и журналов. Для подтверждения отправителя используют DPoP или mTLS. Права ограничивают при выдаче и проверяют в API. Для конфиденциального клиента нужна собственная аутентификация, поскольку `client_id` служит идентификатором. Для refresh token выбирают защиту от повторов.

См. [RFC 9700](https://www.rfc-editor.org/rfc/rfc9700.html), [OWASP Top 10](owasp-top10-interview.md) и [безопасность приложений](application-security-interview.md).

## Q28. Как работает `state` parameter и зачем он нужен?

Если клиент использует **state** для защиты callback от CSRF, он создаёт непредсказуемое одноразовое значение, привязывает его к операции и браузеру и передаёт AS. Сервер возвращает то же значение. Клиент сверяет его до обмена кода.

```mermaid
sequenceDiagram
    participant B as Браузер
    participant C as Клиент
    participant AS as Провайдер
    B->>C: Начат вход в первой вкладке
    C-->>B: Переход к AS со state A
    B->>C: Начат вход во второй вкладке
    C-->>B: Переход к AS со state B
    AS-->>B: Ответ для первой вкладки
    B->>C: Callback со state A
```

Чтобы поддержать обе операции, клиент хранит две записи с ограниченным сроком, ожидаемым провайдером, адресом возврата, verifier и при необходимости nonce. Ответ A должен найти и однократно использовать запись A в этом браузере. Единственный слот, перезаписанный значением B, приведёт к ложному отказу. Если запись отсутствует, истекла или не совпала, обмен не продолжают.

В Servlet Spring Security 7.2.0 стандартный `HttpSessionOAuth2AuthorizationRequestRepository` хранит один запрос в атрибуте сессии. Сохранение B заменяет A. В показанной последовательности A уже нельзя получить. Если приложение обязано поддерживать оба входа, явно подключают другой `AuthorizationRequestRepository` через `oauth2Login(o -> o.authorizationEndpoint(a -> a.authorizationRequestRepository(repository)))`. Хранилище должно выдавать запись только для её браузерной сессии и обеспечивать однократное потребление даже при параллельных callback. [Репозиторий 7.2.0](https://github.com/spring-projects/spring-security/blob/7.2.0/oauth2/oauth2-client/src/main/java/org/springframework/security/oauth2/client/web/HttpSessionOAuth2AuthorizationRequestRepository.java#L45-L79).

В state не помещают токены или произвольный адрес перехода. Роль PKCE или OIDC nonce в защите от CSRF зависит от соблюдения условий [RFC 9700](https://www.rfc-editor.org/rfc/rfc9700.html#section-4.7). Это не защита всех следующих запросов с cookie.

## Q29. Чеклист безопасности `OAuth2` для production

Для выпуска проверяют всю цепочку от регистрации до прекращения доступа.

```text
Серверный веб-клиент и отдельное API. Используется код с PKCE и HTTPS.
API принимает Bearer JWT access token по RFC 9068 напрямую от клиента.
Предварительной проверки токена выше по цепочке нет. У API настроены доверенный
издатель и источник ключей. Права зависят от выданного scope и конкретного заказа.
Какие проверки выполняет API и как отслеживать отказы без записи токена,
сохраняя возможность связать события одного запроса?
```

1. **Клиент.** Зарегистрировать точные адреса, настроить S256, проверку связи callback с запросом и защиту клиентских ключей в хранилище секретов.
2. **Канал и хранение.** Использовать HTTPS на внешних адресах. Передавать bearer в Authorization. В BFF хранить токены на сервере. Для cookie сессии задать Secure, HttpOnly и совместимый с возвратом SameSite, защитить операции изменения от CSRF.
3. **Права.** Запрашивать минимальный scope. В API проверить JWT по RFC 9068. Проверка включает допустимые тип и алгоритм, подпись доверенным ключом, обязательные поля, издателя, аудиторию и время. Затем проверить выданный scope для операции и права субъекта на конкретный заказ. [RFC 9068 §4](https://www.rfc-editor.org/rfc/rfc9068.html#section-4). Срок выбирать по допустимому времени доступа и возможностям отзыва.
4. **Обновление.** Согласовать смену ключей и время доступности старых открытых ключей для проверки действующих выпусков. Определить порядок отзыва, защиты refresh token и повторного входа.
5. **Наблюдаемость.** Считать отказы по этапам и причинам, отслеживать ошибки обновления ключей и статуса. Использовать сгенерированный идентификатор запроса. Исключить значения токенов, их части, коды и заголовки аутентификации из логов, трасс и отчётов об ошибках.

Для приёмки нужны отдельные проверки на искусственных данных. Например, вход в приложение может работать, а API обязано отвергать токен с чужой аудиторией. См. [RFC 9700](https://www.rfc-editor.org/rfc/rfc9700.html#section-2) и [управление секретами](secrets-management-interview.md).

## Q30. Как тестировать `OAuth2` в `Spring Boot`?

Тест выбирают по тому, какую часть обработки он должен проверить.

```text
GET /admin требует роль ADMIN и scope admin:read. Подключены фильтры и Method Security.
Первый тест должен изолировать правило доступа.
Второй должен пройти через настоящий JwtDecoder и преобразование claims из Q24.
Внешний сервер авторизации недоступен.
```

Для первого уровня подходят MockMvc и `spring-security-test`. Два полномочия передаются явно. Негативные случаи с каждым из них по отдельности проверяют обе части выражения.

```java
mvc.perform(get("/admin").with(jwt().authorities(
        new SimpleGrantedAuthority("ROLE_ADMIN"),
        new SimpleGrantedAuthority("SCOPE_admin:read"))))
    .andExpect(status().isOk());

mvc.perform(get("/admin").with(jwt().authorities(
        new SimpleGrantedAuthority("ROLE_ADMIN"))))
    .andExpect(status().isForbidden());
```

`jwt()` задаёт готовую аутентификацию. Он не доказывает корректность подписи или производственного конвертера. `@WithMockUser` задаёт обычного пользователя, а для клиентского входа существуют `oauth2Login()` и `oidcLogin()`. В MVC-срез импортируют рабочую конфигурацию, включая Method Security и нужные зависимости.

Для второго уровня локальный тестовый издатель подписывает JWT одноразовой тестовой парой. В MockMvc передают заголовок Bearer, а декодеру дают соответствующий открытый ключ и валидаторы. Для проверки загрузки JWKS нужен отдельный локальный HTTP-стенд с документом ключей. Полный вход можно проверить на изолированном провайдере, например Keycloak в Testcontainers.

Например, в фикстуре `wrongAudienceJwt` и `missingScopeJwt` подписаны одной тестовой парой, имеют правильного издателя и действующий срок. Первый содержит аудиторию billing, роль ADMIN и scope admin:read. Второй содержит аудиторию orders и роль ADMIN, но лишён scope admin:read. В тестовый контекст устанавливают декодер с открытым ключом этой пары и валидаторы Q32. Запросы проходят тот же конвертер и правило метода, что и Q24.

```java
mvc.perform(get("/admin").header("Authorization", "Bearer " + wrongAudienceJwt))
    .andExpect(status().isUnauthorized());
mvc.perform(get("/admin").header("Authorization", "Bearer " + missingScopeJwt))
    .andExpect(status().isForbidden());
```

На стенде Security 7.2 при действующем токене для orders оба полномочия дали 200, только роль или только scope дали 403. Другая либо отсутствующая аудитория, другой issuer, истёкший срок вне допуска и отсутствие токена дали 401. Внешнего провайдера этот тест не проверяет. См. [Spring Security Test](https://docs.spring.io/spring-security/reference/servlet/test/mockmvc/oauth2.html).

## Q31. (!) Что изменилось в `OAuth 2.1` по сравнению с `OAuth 2.0`?

Сравниваем исходный RFC 6749 и [проект OAuth 2.1 редакции 18](https://datatracker.ietf.org/doc/html/draft-ietf-oauth-v2-1-18#section-10). Действующая практика OAuth 2.0 уже учитывает RFC 9700.

### Ключевые изменения

```text
Публичное веб-приложение переходит с Implicit на поток кода
по проекту OAuth 2.1 редакции 18 (Internet-Draft).
Сервер поддерживает S256, refresh token не выдаётся.
Сервис принимает Bearer в заголовке Authorization.
```

Для такого клиента выбирают код с PKCE S256, регистрируют точный адрес возврата и передают access token в заголовке Authorization. Передача bearer в query исключена. Для публичных клиентов с refresh token предусматривают привязку к отправителю или ротацию. Отдельные правила действуют для динамического порта loopback у нативных приложений.

Для новых интеграций OAuth 2.0 выбор S256 следует рекомендациям [RFC 9700 §2.1.1](https://www.rfc-editor.org/rfc/rfc9700.html#section-2.1.1). В [проекте OAuth 2.1 §7.5.2](https://datatracker.ietf.org/doc/html/draft-ietf-oauth-v2-1-18#section-7.5.2) метод `plain` исключён. Отдельный [RFC 10017 §6.3.2.3](https://www.rfc-editor.org/rfc/rfc10017.html#section-6.3.2.3) задаёт срок refresh token, когда его выдают браузерному клиенту. Если при выдаче установили предел восемь часов, ротация через десять минут оставляет новому экземпляру максимум 7 часов 50 минут. При отсутствии заранее заданного срока допускается истечение по периоду бездействия.

### Почему удалён Implicit Grant

Возврат access token через перенаправление делает его доступным странице в браузере. В кодовом потоке клиент получает токен отдельным запросом, который можно связать с началом операции через PKCE. Ограничение относится к ответу авторизации, а не к наличию браузера вообще.

### Почему удалён Resource Owner Password Credentials

При ROPC приложение получает пароль владельца ресурса. Вход через провайдера позволяет сохранить разделение ответственности и применять многофакторную аутентификацию и WebAuthn без обработки этих данных клиентом. Для ограниченного устройства предусмотрен Device Grant.

### Конфигурация PKCE обязательного режима в Spring Authorization Server

Для публичной регистрации в серверном приложении можно явно потребовать проверку PKCE. В примере нет общего клиентского секрета.

```java
@Bean
RegisteredClientRepository clients() {
    var web = RegisteredClient.withId("sample")
        .clientId("web")
        .clientAuthenticationMethod(ClientAuthenticationMethod.NONE)
        .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
        .scope("openid")
        .redirectUri("https://app.example.org/callback")
        .clientSettings(ClientSettings.builder().requireProofKey(true).build())
        .build();
    return new InMemoryRegisteredClientRepository(web);
}
```

Параметр `requireProofKey` относится к обмену кода. Он не включает выдачу refresh token. В этой регистрации такой грант не запрошен. Для долговременной серверной сессии SPA рассматривают BFF. См. [руководство по публичному клиенту](https://docs.spring.io/spring-authorization-server/reference/guides/how-to-pkce.html).

## Q32. Какие стандартные `JWT claims` обязательны и что они означают?

**Обязательность задаёт профиль.** В RFC 7519 нет универсального набора обязательных зарегистрированных полей. У ID Token и JWT access token по RFC 9068 разные наборы.

### Registered Claims (стандартные)

```text
Сравните безусловно обязательные поля по RFC 7519, OIDC Core для ID Token
и RFC 9068 для JWT access token. Для OIDC нет nonce и max_age
в исходном запросе, aud содержит только ID клиента. Дополнительных требований нет.
Укажите обязательные поля для каждого профиля. Что означают aud, client_id, jti
и чем различаются iat, exp и nbf?
```

- `iss` указывает издателя, `sub` обозначает субъект, `aud` перечисляет предполагаемых получателей строкой или массивом.
- `exp` ограничивает время сверху, `nbf` задаёт начало допустимого использования, `iat` фиксирует момент выпуска. NumericDate измеряется в секундах от эпохи Unix.
- `jti` идентифицирует экземпляр токена. Для контроля одноразового использования нужно хранить и проверять состояние.

По [RFC 9068](https://www.rfc-editor.org/rfc/rfc9068.html#section-2.2) обязательны `iss`, `sub`, `aud`, `exp`, `iat`, `jti` и `client_id`. Последний обозначает OAuth-клиента, которому выдали токен. Значение `sub` при служебном доступе может обозначать сам клиент. См. также [RFC 7519](https://www.rfc-editor.org/rfc/rfc7519.html#section-4.1).

| Документ | Безусловно обязательные поля в базовом профиле |
| --- | --- |
| JWT по RFC 7519 | Общего обязательного набора зарегистрированных полей нет |
| ID Token по OIDC Core | `iss`, `sub`, `aud`, `exp`, `iat` |
| JWT access token по RFC 9068 | `iss`, `sub`, `aud`, `exp`, `iat`, `jti`, `client_id` |

`aud` у ID Token указывает клиента, а у access token указывает API. Поле `client_id` у access token фиксирует, какому клиенту выдан токен. `jti` позволяет связать экземпляр с состоянием на сервере, например с записью об отзыве. Без такого состояния поле не гарантирует одноразовость. `iat` фиксирует выдачу, `exp` задаёт момент окончания действия, а `nbf` при наличии запрещает приём до указанного момента.

### Типичные OIDC claims

Базовый ID Token требует `iss`, `sub`, `aud`, `exp` и `iat`. Дополнительные условия для nonce и времени аутентификации приведены в Q21. Имя и почта (`name`, `email`, `email_verified`) относятся к профилю пользователя. Представление ролей и полномочий нужно согласовывать с издателем.

### Валидация claims в Spring Security

Пример добавляет к стандартным проверкам издателя и времени обязательное присутствие аудитории orders. Декодер уже создан с доверенным ключом. Это часть собственного профиля из Q24, для полного RFC 9068 потребуются также проверка типа и остальных обязательных полей.

```java
decoder.setJwtValidator(new DelegatingOAuth2TokenValidator<>(
    JwtValidators.createDefaultWithIssuer("https://auth.example.org"),
    new JwtClaimValidator<List<String>>("aud",
        a -> a != null && a.contains("orders"))));
```

При отсутствии `aud` валидатор возвращает отказ. Одна лишь успешная подпись не сообщает, какому API разрешено принять токен.

### Пример реального JWT payload

Два набора полей с искусственными значениями. ID Token для клиента planner:

```json
{
  "iss": "https://auth.example.org",
  "sub": "user-123",
  "aud": "planner",
  "exp": 1900000600,
  "iat": 1900000000
}
```

JWT access token для API orders. Заголовок и подпись здесь опущены.

```json
{
  "iss": "https://auth.example.org",
  "sub": "user-123",
  "client_id": "planner",
  "aud": ["orders"],
  "exp": 1900000600,
  "iat": 1900000000,
  "jti": "order-example",
  "roles": ["ADMIN"],
  "scope": "admin:read"
}
```

`roles` отражает договорённость этого API. Решение по сроку зависит от момента проверки.

## Q33. (!) Как реализовать `Refresh Token Rotation` в Spring Boot?

За замену refresh token отвечает сервер авторизации. Клиент Spring Boot сохраняет последнюю полученную пару и согласует параллельные обращения за обновлением.

### Зачем это нужно

```text
Сервер на Spring Security 7.2. Конфиденциальному клиенту разрешён refresh_token.
Требуется выдавать замену и при повторе прежнего экземпляра прекращать
обновление по его активному преемнику. Работают две реплики AS.
```

Выдача нового значения решает первую часть. Для второй нужно связать выпуски с одним разрешением, распознавать прежние экземпляры и согласовывать изменения между репликами.

### Реализация в Spring Authorization Server

```java
var settings = TokenSettings.builder()
    .reuseRefreshTokens(false)
    .accessTokenTimeToLive(Duration.ofMinutes(10))
    .refreshTokenTimeToLive(Duration.ofDays(7))
    .build();
```

Эти настройки передают в `RegisteredClient.Builder.tokenSettings`. Значение false требует выпуска нового refresh token при обновлении. Длительности приведены для примера. Из флага нельзя вывести гарантию хранения истории или атомарности между репликами.

### Кастомная реализация с Token Family

Для собственной модели хранят идентификатор семейства, клиента и разрешения, защищённый идентификатор экземпляра, срок, состояние и связь с преемником. Для случайных значений высокой энтропии можно хранить криптографический отпечаток. Формат встроенного хранилища Spring проверяют отдельно.

1. Проверить аутентификацию клиента и принадлежность разрешения. Начать согласованное изменение состояния семейства с блокировкой или атомарной проверкой версии.
2. Для действующего экземпляра проверить срок и состояние семейства, однократно погасить его и сохранить преемника в той же транзакции. Только после фиксации выдать результат.
3. При распознанном повторе погашенного экземпляра прекратить действие активного преемника, сохранить решение и только затем вернуть ошибку. Для неизвестного значения не выбирать семейство по данным от клиента.

В Spring исключение времени выполнения, выброшенное внутри транзакционного метода, по умолчанию может откатить отзыв. Один вариант решения состоит в возврате результата `REUSED` из транзакции с последующим формированием `invalid_grant` за её границей. Внешняя транзакция не должна отменить это решение. Проверяют конкуренцию на двух узлах, отказ записи и потерю ответа. См. [правила отката Spring](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/rolling-back.html).

### Хранение refresh token на клиенте

Серверный клиент хранит токены в защищённом хранилище с ограничением доступа и согласованной заменой. Для нативного устройства применяют защищённое хранилище платформы. В браузере localStorage и sessionStorage доступны исполняемому коду страницы. При использовании BFF браузер получает идентификатор сессии, а токены остаются на сервере. Cookie требует отдельной защиты запросов от CSRF.

## Q34. Что такое `OAuth2 Backend for Frontend` (`BFF`) и когда его применять?

**Backend for Frontend (BFF)** может взять на себя роль конфиденциального OAuth-клиента для браузерного приложения. Рассмотрим вариант с серверным хранением токенов.

### Проблема без BFF (SPA + OAuth2)

```text
SPA должна вызывать API заказов. Условие проекта запрещает доставлять
access token и refresh token в браузер даже в зашифрованном виде.
Разрешена cookie с непрозрачным идентификатором серверной сессии.
```

Когда SPA сама обменивает код, access token оказывается доступен клиентскому приложению. Хранение в памяти сокращает срок доступности, но не выполняет заданное требование. PKCE защищает обмен кода и не определяет место хранения результата.

### Архитектура BFF

```mermaid
sequenceDiagram
    participant B as Браузер
    participant F as BFF
    participant P as Провайдер
    participant R as API заказов
    B->>F: Начало входа
    F-->>B: Перенаправление к провайдеру
    B->>P: Аутентификация
    P-->>B: Возврат на зарегистрированный адрес
    B->>F: Callback
    B->>F: Получение заказов
    F->>R: Запрос для текущего пользователя
```

BFF обменивает код, сохраняет авторизованного клиента на сервере и передаёт токен только подходящему API. Браузер получает cookie сессии с HttpOnly и Secure. Политику SameSite согласуют со способом возврата провайдера. Для изменяющих запросов приложения нужна отдельная защита от CSRF.

### Реализация BFF с Spring Boot

Вариант для Spring Security 7.2 с поддержкой CSRF для SPA. Клиентское приложение должно передавать CSRF-токен по правилам Spring и обновлять его после входа и выхода.

```java
@Bean
SecurityFilterChain bff(HttpSecurity http) throws Exception {
    return http.authorizeHttpRequests(a -> a
            .requestMatchers("/api/**").authenticated()
            .anyRequest().permitAll())
        .csrf(c -> c.spa())
        .oauth2Login(withDefaults())
        .oauth2Client(withDefaults())
        .build();
}
```

Контроллер получает авторизованного клиента из регистрации planner. Предполагаются внедрённый `ordersClient` с фиксированным доверенным адресом API, подходящая аудитория access token и проверка прав на стороне API.

```java
@GetMapping("/api/orders")
public Mono<List<Order>> orders(
        @RegisteredOAuth2AuthorizedClient("planner") OAuth2AuthorizedClient client) {
    return ordersClient.get().uri("/orders")
        .headers(h -> h.setBearerAuth(client.getAccessToken().getTokenValue()))
        .retrieve().bodyToFlux(Order.class).collectList();
}
```

Механизм хранения `OAuth2AuthorizedClient` и сессий выбирают с учётом нескольких реплик. Обработка ошибок не должна возвращать клиенту отладочные заголовки или токены. См. [CSRF в Spring Security](https://docs.spring.io/spring-security/reference/servlet/exploits/csrf.html).

### BFF vs Token-in-Browser

Прямой браузерный клиент требует меньше серверных компонентов. BFF добавляет сетевой переход, хранилище и управление сессиями, зато позволяет исключить токены из браузера. Исполняемый на странице вредоносный код по-прежнему может инициировать доступные этой странице действия. Нужны защита от XSS и проверка полномочий на каждом запросе независимо от того, внутреннее приложение или публичное.

## Q35. Как защитить `OAuth2` от `CSRF` и `Token Leakage`?

Разделите проверку ответа провайдера, защиту обычных запросов браузера и контроль того, где появляются чувствительные данные.

### CSRF в OAuth2

```text
Клиент связывает ответ провайдера с сессией одноразовым state.
После входа браузер автоматически отправляет cookie сессии BFF.
POST /orders меняет данные. Бизнес-API принимает access token от BFF.
```

Клиент должен найти и однократно использовать ожидаемую запись state. Если её нет или ответ с ней не совпадает, вход прекращают. В Spring стандартный механизм OAuth2 Login хранит запрос авторизации и обрабатывает возврат. При замене репозитория нужно сохранить эту связь.

Для POST после входа state уже израсходован. Используют защиту CSRF приложения, например сверку CSRF-токена в заголовке с ожидаемым значением. HttpOnly ограничивает чтение cookie скриптом, а браузер продолжает отправлять её сам. CORS определяет доступ скрипта к ответу другого источника и не заменяет проверку изменяющих запросов.

### Token Leakage – источники утечек

Bearer передают по HTTPS в заголовке Authorization. Query может попасть в журналы, историю и при определённой политике в Referer. Фрагмент URI не входит в Referer, но доступен браузерному коду. Код авторизации, который возвращается в callback, тоже нужно исключить из журналов и аналитики. См. [RFC 9110](https://www.rfc-editor.org/rfc/rfc9110.html#section-10.1.3).

### Защита Bearer token в Spring Boot логах

Для журналов определяют разрешённый набор полей и исключают значения Authorization, Cookie, параметры callback и тела ответов с токенами. Маскирование выполняют при формировании записи. Если подменить заголовок самого запроса до Bearer-фильтра, декодер получит изменённое значение.

```java
log.info("Завершён запрос к API заказов, requestId={}, status={}",
    requestId, response.getStatus());
```

Здесь requestId сформирован сервером. В тестовой среде проверяют журналы прокси, приложения, трассировки и обработчиков ошибок на синтетических данных. Отсутствие секрета в одном сообщении не гарантирует его отсутствия на всём пути.

### Чеклист защиты токенов

- Связать callback с исходной операцией и ожидаемым провайдером.
- Защитить изменяющие запросы с cookie, проверить Secure, HttpOnly и подходящее значение SameSite.
- Ограничить срок, аудиторию и полномочия. Для одноразовых значений вести состояние использования.
- Исключить токены из URL, журналов, метрик и ответов об ошибках.

---

## Q36. Что изменилось в OAuth 2.1 – детали спецификации?

[Проект OAuth 2.1 редакции 18](https://datatracker.ietf.org/doc/html/draft-ietf-oauth-v2-1-18) объединяет основу OAuth 2.0, PKCE и рекомендации безопасности. Нормативная основа для существующих клиентов OAuth 2.0 включает [RFC 9700, BCP 240](https://www.rfc-editor.org/rfc/rfc9700.html).

### Ключевые изменения

```text
Клиент A использует RFC 6749 и передал redirect_uri при авторизации.
Клиент B следует проекту OAuth 2.1 редакции 18 без режима совместимости.
Оба используют Authorization Code с PKCE. Сравните запросы к token endpoint.
```

A повторяет тот же `redirect_uri` при обмене кода. У B этот параметр удалён из запроса токена. Это не отменяет проверку адреса при авторизации. Сервер, поддерживающий обе версии, должен принимать параметр для совместимости и обеспечивать проверку по правилам OAuth 2.0. См. [раздел 10 проекта](https://datatracker.ietf.org/doc/html/draft-ietf-oauth-v2-1-18#section-10).

Адрес веб-клиента сопоставляют точно. Для нативного приложения, получающего ответ по loopback IP, допускают динамический порт. В потоке кода используют PKCE. [RFC 9700 §2.1.1](https://www.rfc-editor.org/rfc/rfc9700.html#section-2.1.1) даёт рекомендацию в пользу S256 для OAuth 2.0. [Проект OAuth 2.1 редакции 18](https://datatracker.ietf.org/doc/html/draft-ietf-oauth-v2-1-18#section-7.5.2) исключает `plain`. Для refresh token, выдаваемых браузерному клиенту, отдельно действуют ограничения [RFC 10017 §6.3.2.3](https://www.rfc-editor.org/rfc/rfc10017.html#section-6.3.2.3) из Q31. Bearer не передают в query. Для публичных клиентов с refresh token учитывают обе допустимые стратегии из Q16.

### Почему удалён Implicit Flow?

Через перенаправление выдавался сам access token. Отдельного запроса обмена с проверкой verifier не было. Переход на поток кода изменяет и тип ответа, и обработчик возврата. Разница между фрагментом и query разобрана в Q35.

### Почему удалён ROPC?

Грант требовал передачи пароля приложению, затрудняя независимое развитие способов входа у провайдера. При переходе на код с PKCE клиент перенаправляет пользователя к провайдеру. Неинтерактивный доступ самого сервиса проектируют отдельно.

---

## Q37. Как работает PKCE – генерация code_verifier и code_challenge?

В S256 хешируют **ASCII-представление строки verifier**. Это существенно, когда исходной случайной величиной служили байты.

### Проблема без PKCE

Для публичной установки приложения общий секрет из дистрибутива не служит надёжным подтверждением клиента. PKCE добавляет к обмену отдельное доказательство, связанное с конкретной операцией.

### Как работает PKCE

```text
Метод S256. Клиент получил 32 случайных байта и закодировал их
в Base64url без заполнения, получив строку verifier длиной 43 символа.
Для проверки реализации используем вектор RFC 7636, приложение B.
```

Допустимая длина verifier от 43 до 128 символов из набора букв, цифр и `-._~`. Для S256 вычисляют `BASE64URL(SHA256(ASCII(code_verifier)))` без завершающих знаков заполнения. В запросе авторизации передают challenge и название метода. При обмене кода передают исходный verifier, после чего AS повторяет преобразование и сравнивает результат.

### Генерация в Java

```java
static String verifier() {
    byte[] bytes = new byte[32];
    new SecureRandom().nextBytes(bytes);
    return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
}

static String challenge(String verifier) throws NoSuchAlgorithmException {
    byte[] digest = MessageDigest.getInstance("SHA-256")
        .digest(verifier.getBytes(StandardCharsets.US_ASCII));
    return Base64.getUrlEncoder().withoutPadding().encodeToString(digest);
}
```

Для тестовой строки `dBjftJeZ4CVP-mB92K27uhbUJU1p1r_wW1gFWFOEjXk` результат должен быть `E9Melhoa2OwvFrEMTJguCHaoeK1t8URWbuGJSstw-cM`. Эти значения из [приложения B к RFC 7636](https://www.rfc-editor.org/rfc/rfc7636.html#appendix-B) предназначены только для теста.

### Уязвимости без PKCE

Без привязки одного кода может оказаться достаточно для обмена у публичного клиента. При `plain` сам verifier виден уже на первой стадии. Для нового клиента выбирают S256. Независимо от метода проверяют точный адрес и связь ответа с начатой операцией. PKCE не контролирует последующее использование access token.

---

## Q38. Что такое Token Introspection (RFC 7662) и как он работает?

Интроспекция позволяет получить статус и разрешённые метаданные у сервера авторизации. Результат отражает состояние на момент решения с учётом задержки его распространения.

### Когда использовать

```text
API получает ссылочные токены без локального хранилища.
Статус у AS меняется сразу. В 12:00:00 получен active=true, exp через час.
В 12:00:01 произошёл отзыв. Кеш положительного ответа действует 60 секунд.
Дедлайн API: максимум 10 секунд с момента отзыва у AS.
Как изменить кеширование или инвалидацию, чтобы уложиться в этот предел?
```

В примере одного кеша на минуту недостаточно. К 12:00:11 прежняя запись ещё действительна для кеша. Нужно сократить срок с учётом всей задержки либо обеспечить своевременную принудительную инвалидацию. Например, TTL в пять секунд оставляет ещё пять секунд на остальные задержки, если их суммарная верхняя граница известна. При инвалидации по событию проверяйте версию решения при записи в кеш. Если запрос к AS начался до отзыва и вернул прежнее `active=true` уже после инвалидации, старое решение не должно снова стать доступным. Для JWT с требованием актуального статуса применим такой же анализ.

### Как работает

Авторизованный RS передаёт AS проверяемый токен. AS проверяет права самого RS на получение информации, состояние токена и его применимость. RS сопоставляет результат с операцией. Положительное решение нельзя кешировать за пределами известного `exp`. Если ответ зависит от вызывающего API, запись нельзя безусловно разделять между получателями.

### Запрос introspection

Получатель аутентифицируется по mTLS согласно [RFC 8705 § 2](https://www.rfc-editor.org/rfc/rfc8705.html#section-2). В форме он передаёт свой `client_id` и условный токен, статус которого проверяет.

```http
POST /oauth2/introspect HTTP/1.1
Host: auth.example.org
Content-Type: application/x-www-form-urlencoded

client_id=orders-api&token=example-reference&token_type_hint=access_token
```

### Ответ при неактивном токене

```json
{"active": false}
```

Успешный HTTP-ответ с `false` означает отсутствие подтверждённой активности для этого получателя. Это отличается от отказа в аутентификации самого RS или таймаута. Отдельно проверяют, какие сбои учитывать в метриках доступности.

### Spring Security: настройка Introspection

Альтернативный пример для API, которое удостоверяется перед AS по клиентским реквизитам из защищённой конфигурации. Boot предоставляет `OpaqueTokenIntrospector` на основании настроек.

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        opaquetoken:
          introspection-uri: https://auth.example.org/oauth2/introspect
          client-id: orders-api
          client-secret: ${INTROSPECTION_SECRET}
```

```java
@Bean
SecurityFilterChain orders(HttpSecurity http) throws Exception {
    return http.authorizeHttpRequests(a ->
            a.anyRequest().hasAuthority("SCOPE_orders:read"))
        .oauth2ResourceServer(o -> o.opaqueToken(withDefaults()))
        .build();
}
```

### JWT vs Introspection

Локальная проверка подписи JWT не требует запроса статуса на каждый вызов. Интроспекция позволяет учесть состояние у AS ценой дополнительного обращения при отсутствии подходящего кеша. Для выбора оценивают допустимую задержку отзыва, нагрузку и поведение при недоступности сервера. См. [RFC 7662](https://www.rfc-editor.org/rfc/rfc7662.html#section-4) и [Spring Opaque Token](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/opaque-token.html).

---

## Q39. Refresh Token Rotation – почему важна и как реализовать?

Ротация помогает обнаружить второе предъявление уже погашенного экземпляра. Важно различать установленный факт повтора и его причину.

### Почему это важно: Refresh Token Reuse Attack

```text
Семейство F: сервер зафиксировал замену R1 на R2. Ответ потерян.
Сервис повторил запрос с R1. Действует строгая ротация по RFC 9700.
Есть отдельное разрешение G другого устройства. Исключений для повторов нет.
```

Повтор в этом сценарии объясняется потерей ответа. С точки зрения AS, легитимный клиент и посторонний предъявитель прежнего значения могут выглядеть одинаково. При строгой обработке сервер отклоняет повтор и прекращает действие активного R2.

### Семьи токенов (Token Families)

Семейство объединяет последовательные выпуски одного разрешения. Для продолжения по F потребуется новая авторизация. Из повтора R1 не следует обязательный отзыв независимого G. Судьба уже выданных access token зависит от механизма отзыва и проверок API.

### Реализация в Spring Authorization Server

Для конфиденциального клиента с разрешённым обновлением в `TokenSettings` задают `reuseRefreshTokens(false)`. Пример в Q33 показывает, почему нужна согласованная запись состояния и истории. Приёмочный сценарий проверяет итог после фиксации изменений на обеих репликах.

```text
До операции: F активна, текущий экземпляр R1.
После первого обновления: R1 погашен, текущий экземпляр R2.
После распознанного повтора: обновление по F прекращено, G не изменено.
```

Если две реплики независимо прочитали старое состояние и выдали разных преемников, условие одноразовости нарушено. Для команды обновления применяют единый порядок блокировок или атомарное изменение версии. Клиент объединяет параллельные запросы обновления для одного разрешения.

### Хранение refresh token

BFF хранит пару на сервере, заменяет её согласованно и не возвращает браузеру в теле ответа. Для нативного клиента применяют защищённое хранилище платформы. Значения не записывают в журналы. После неопределённого исхода учитывают политику провайдера и необходимость новой авторизации. См. [RFC 9700](https://www.rfc-editor.org/rfc/rfc9700.html#section-4.14).

---

## Q40. OAuth 2.0 Device Authorization Grant – для IoT и Smart TV

В Device Grant пользователь подтверждает доступ через браузер, а статус запрашивает само устройство. В этом вопросе важны время ожидания и условия остановки.

### Поток

```text
Устройство получило interval=5 секунд. Срок device_code ещё не истёк.
Три последовательных ответа: authorization_pending, slow_down, authorization_pending.
Сетевых сбоев нет. Требуется минимальная пауза после каждого ответа.
```

```mermaid
sequenceDiagram
    participant TV as Телевизор
    participant AS as Провайдер
    participant U as Владелец
    TV->>AS: Запрос кодов
    AS-->>TV: Коды и время ожидания
    TV-->>U: Показ инструкций
    loop Пока разрешено продолжать
        TV->>AS: Проверка результата
        AS-->>TV: Текущее состояние
    end
```

### Запрос устройства

В примере публичный клиент запрашивает доступ к библиотеке. Названия путей зависят от сервера.

```http
POST /device_authorization HTTP/1.1
Host: auth.example.org
Content-Type: application/x-www-form-urlencoded

client_id=tv-app&scope=library%3Aread
```

```json
{
  "device_code": "example-device-code",
  "user_code": "ABCD-EFGH",
  "verification_uri": "https://auth.example.org/activate",
  "expires_in": 900,
  "interval": 5
}
```

### Polling токена

```http
POST /token HTTP/1.1
Host: auth.example.org
Content-Type: application/x-www-form-urlencoded

grant_type=urn%3Aietf%3Aparams%3Aoauth%3Agrant-type%3Adevice_code&device_code=example-device-code&client_id=tv-app
```

Если `interval` отсутствует, берут пять секунд. Перед первым запросом также выдерживают интервал. После `authorization_pending` текущую паузу сохраняют. Каждый `slow_down` добавляет пять секунд для следующего и всех дальнейших запросов. В примере получаются 5, 10 и 10 секунд.

При `access_denied`, `expired_token`, другой ошибке протокола или успехе опрос этой операции прекращают. При таймауте соединения снижают частоту запросов, RFC рекомендует экспоненциальное увеличение паузы. См. [RFC 8628](https://www.rfc-editor.org/rfc/rfc8628.html#section-3.5).

### Применение в Java/Spring

Фрагмент первого запроса через WebClient с фиксированным базовым адресом провайдера. В вызывающем коде тип ответа должен сопоставлять имена полей JSON с полями модели.

```java
return client.post().uri("/device_authorization")
    .body(BodyInserters.fromFormData("client_id", "tv-app")
        .with("scope", "library:read"))
    .retrieve()
    .bodyToMono(DeviceAuthorizationResponse.class);
```

Для опроса отдельно обрабатывают тела ответов с ошибками протокола, в том числе HTTP 400. Подходит `exchangeToMono` с разбором статуса и поля `error`. Безусловный `retry` не различает ожидание, отказ и истечение срока.

---

## Q41. Как настроить Spring Authorization Server с нуля?

Соберём учебный OIDC-провайдер на Spring Security 7.2. Чтобы увидеть его метаданные и форму входа, достаточно одной общей цепочки фильтров. Для реального входа нужно также настроить пользователей, для работы после перезапуска сохранить ключи и данные.

### Зависимости

```text
Spring Security 7.2, Servlet. Зарегистрирован клиент web из Q31.
Есть пользовательский UserDetailsService и источник RSA-ключей с закрытым ключом.
Требуются стандартные адреса OIDC Discovery, JWKS, UserInfo и форма входа.
```

Пример зависимостей Gradle с управлением версиями через BOM Spring Boot 4.2.

```groovy
implementation 'org.springframework.boot:spring-boot-starter-webmvc'
implementation 'org.springframework.boot:spring-boot-starter-security'
implementation 'org.springframework.security:spring-security-oauth2-authorization-server'
```

### Минимальная конфигурация

В одном классе с `@Configuration` и `@EnableWebSecurity` объединяют цепочку из Q26, регистрацию из Q31 и следующие бины. В примере `RSAKey` из Nimbus поставляется приложением и содержит пару для подписи с уникальным `kid`. Для фиксированного учебного ключа достаточно декодера с его открытой частью.

```java
@Bean
AuthorizationServerSettings settings() {
    return AuthorizationServerSettings.builder()
        .issuer("https://auth.example.org")
        .build();
}

@Bean
JWKSource<SecurityContext> keys(RSAKey signingKey) {
    return new ImmutableJWKSet<>(new JWKSet(signingKey));
}

@Bean
JwtDecoder jwtDecoder(RSAKey signingKey) throws JOSEException {
    return NimbusJwtDecoder.withPublicKey(signingKey.toRSAPublicKey()).build();
}
```

Здесь `SecurityContext` взят из `com.nimbusds.jose.proc`. Этот декодер служит примером проверки подписи в конфигурации провайдера. Для отдельного бизнес-API добавляют проверки из Q24. При ротации используют согласованный набор ключей для подписи и проверки, включая прежние открытые ключи на переходный срок.

Форма входа использует настроенный источник пользователей. Для демонстрации Discovery и JWKS можно запустить контекст с пустым `InMemoryUserDetailsManager`, но войти в него пользователю не удастся. При разбиении на две цепочки первую ограничивают адресами протокола, а вторую оставляют для входа и приложения. Неограниченная первая цепочка перехватит и запрос страницы входа.

### Хранилище авторизаций (production)

В нескольких репликах нужны общие данные зарегистрированных клиентов, авторизаций и согласий. Для JDBC подготавливают схемы соответствующей версии, настраивают защиту значений и проверяют свойства транзакций. Один из компонентов выглядит так.

```java
@Bean
OAuth2AuthorizationService authorizations(
        JdbcTemplate jdbc, RegisteredClientRepository clients) {
    return new JdbcOAuth2AuthorizationService(jdbc, clients);
}
```

Этот бин не заменяет хранилища клиентов, согласий или ключей. Для постоянной установки нельзя генерировать независимую новую пару при старте каждой реплики.

### OIDC Discovery endpoint

При включённом OIDC стандартный документ `/.well-known/openid-configuration` сообщает issuer и адреса, включая `/oauth2/authorize`, `/oauth2/token` и `/userinfo`. Публикация открытых ключей через `/oauth2/jwks` зависит от конфигурации `JWKSource`. Проверяют соответствие внешнего issuer адресам за прокси.

В изолированном контексте MockMvc для одной цепочки проверены ответы 200 на Discovery, JWKS и `/login`, а также присутствие адреса UserInfo в метаданных. Полная авторизация пользователя и JDBC этим тестом не проверялись. Для отдельной проверки UserInfo завершите учебный OIDC-вход с тестовым пользователем и получите ID Token и access token для UserInfo. Передайте access token в заголовке Bearer на адрес из метаданных, проверьте успешный ответ и точное совпадение `sub` с проверенным ID Token. См. [Spring Authorization Server](https://docs.spring.io/spring-security/reference/servlet/oauth2/authorization-server/getting-started.html).

---

## Q42. OpenID Connect Claims – стандартные, кастомные, UserInfo endpoint

Клиент запрашивает группы атрибутов. Фактически доступные поля зависят от согласия, политики провайдера и имеющихся данных. Перед объединением профилей проверяют, что ответы относятся к одному субъекту.

### Стандартные claim группы (по scope)

```text
Запрошены openid profile email. Проверенный ID Token содержит sub=user-123.
UserInfo того же провайдера вернул sub=user-456 и email_verified=true.
Адрес почты совпадает с записью user-123 в приложении.
Можно ли использовать атрибуты этого ответа UserInfo для профиля user-123?
```

`openid` обозначает запрос OIDC. Через `profile` запрашивают, например, `name`, `given_name`, `family_name`, `picture` и `locale`. Через `email` запрашивают `email` и `email_verified`. Для телефона есть `phone`, для структурированного адреса `address`. Эти поля не обязаны присутствовать в каждом ответе. См. [OIDC Core, Claims](https://openid.net/specs/openid-connect-core-1_0.html#ScopeClaims).

### Стандартные claims ID Token

В этом примере помимо обязательных полей указаны время аутентификации (`auth_time`), её контекст (`acr`), способы (`amr`) и авторизованная сторона (`azp`).

```json
{
  "iss": "https://auth.example.org",
  "sub": "user-123",
  "aud": "planner",
  "exp": 1900000600,
  "iat": 1900000000,
  "auth_time": 1899999990,
  "acr": "urn:example:level:2",
  "amr": ["pwd", "otp"],
  "azp": "planner"
}
```

В пределах одного issuer используют `sub`. Для локального ключа между разными поставщиками учитывают пару `iss` и `sub`. Парные идентификаторы могут отличаться у одного человека для разных клиентов.

### Кастомные claims в Spring Authorization Server

`OAuth2TokenCustomizer<JwtEncodingContext>` настраивает выпускаемый JWT. Предположим, планировщику разрешено получить код отдела при выданном scope `department`. Источник профиля возвращает только разрешённое значение по проверенному субъекту или пустой Optional.

```java
@Bean
OAuth2TokenCustomizer<JwtEncodingContext> customize(ProfileService profiles) {
    return ctx -> {
        if (OidcParameterNames.ID_TOKEN.equals(ctx.getTokenType().getValue())
                && "planner".equals(ctx.getRegisteredClient().getClientId())
                && ctx.getAuthorizedScopes().contains("department")) {
            profiles.departmentFor(ctx.getPrincipal().getName())
                .ifPresent(value -> ctx.getClaims().claim("department", value));
        }
    };
}
```

Здесь `ProfileService` относится к приложению и работает с именем локальной учётной записи. Нельзя без проверки считать principal экземпляром конкретного класса. Для внешних клиентов определяют отдельные правила раскрытия атрибутов.

### UserInfo Endpoint

Клиент обращается к адресу из проверенных метаданных с access token, предназначенным для UserInfo. В нашем примере провайдер вернул такие поля.

```json
{
  "sub": "user-456",
  "email": "person@example.org",
  "email_verified": true
}
```

Значение `sub` отличается от `user-123` в ID Token. Клиент обязан отказаться от использования этого ответа целиком. Совпадение почтового адреса и флаг его проверки не разрешают объединение. См. [OIDC Core, UserInfo Response](https://openid.net/specs/openid-connect-core-1_0.html#UserInfoResponse).

### Кастомный UserInfo в Spring Authorization Server

Для собственного ответа настраивают `userInfoMapper`. Пример предполагает внедрённую функцию `mapper` типа `Function<OidcUserInfoAuthenticationContext, OidcUserInfo>`. Её подключают внутри конфигурации сервера из Q26.

```java
http.oauth2AuthorizationServer(as -> as.oidc(oidc ->
    oidc.userInfoEndpoint(info -> info.userInfoMapper(mapper))));
```

Функция получает контекст разрешения, берёт тот же subject, что и в ID Token, и возвращает разрешённые поля с учётом клиента и выданных scopes. Ветвь с вымышленным типом токена `userinfo` внутри JWT customizer эту функцию не заменяет.

### Claims в Resource Server (Spring Security)

API читает claims своего проверенного **access token**. Наличие поля в UserInfo не означает, что оно попадёт в токен API. Если профиль API требует `sub` и допускает отсутствие отдела, можно явно обработать необязательное значение.

```java
@GetMapping("/api/profile")
public Map<String, String> profile(@AuthenticationPrincipal Jwt jwt) {
    var result = new LinkedHashMap<String, String>();
    result.put("sub", jwt.getSubject());
    String department = jwt.getClaimAsString("department");
    if (department != null) {
        result.put("department", department);
    }
    return result;
}
```

Перед выдачей такого ответа отдельно проверяют право на чтение профиля и допустимость раскрытия отдела.

---

## See also

- [Spring Security](../frameworks/spring/spring-security-interview.md)
- [Паттерны аутентификации и авторизации](authentication-authorization-patterns-interview.md)
- [HTTP и REST](../api/http-rest-interview.md)
- [Безопасность приложений](application-security-interview.md)
- [OWASP Top 10](owasp-top10-interview.md)
- [Микросервисы](../architecture/microservices-interview.md)
- [Распределённые системы](../architecture/distributed-systems-interview.md)
- [Kubernetes](../devops/kubernetes-interview.md)
- [JWT](jwt-interview.md)
- [mTLS (Mutual TLS)](mtls-interview.md)
- [Управление секретами](secrets-management-interview.md)
