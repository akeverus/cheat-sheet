---
title: "Вопросы на собеседовании: Spring Vault"
description: "Spring Vault для интеграции с HashiCorp Vault: VaultTemplate, dynamic secrets, transit encryption, PKI, интеграция со Spring Cloud Config"
tags:
  - interview
  - spring
  - spring-vault-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Spring Vault"
  - "Spring Vault interview"
  - "Spring Vault собеседование"
prerequisites:
  - "[[spring-vault]]"
next: []
updated: "2026-05-15"
---
# Вопросы на собеседовании: `Spring Vault`

`Spring Vault` — официальная интеграция с `HashiCorp Vault` для управления секретами. Предоставляет `VaultTemplate`, автоматическое подтягивание секретов в `@Value`, поддержку dynamic secrets и transit encryption. Спрашивается в контексте security-first архитектур.

Дата последнего обновления: 2026-04-20

## Полезные ссылки

### Официальная документация

- [Spring Vault Docs](https://docs.spring.io/spring-vault/docs/current/reference/html/) — официальная документация
- [HashiCorp Vault](https://www.vaultproject.io/docs) — документация Vault
- [Baeldung: Spring Vault](https://www.baeldung.com/spring-vault) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

## Q1. Что такое HashiCorp Vault и зачем его использовать?

**HashiCorp Vault** — централизованное хранилище секретов, которое не просто хранит пароли и ключи, а ещё умеет генерировать учётные данные на лету, шифровать данные как сервис и вести аудит каждого обращения. Идея: секреты живут в одном защищённом месте, а не размазаны по конфигам десятков сервисов.

**Проблема без Vault** — секреты лежат прямо в конфигурации:
- Пароли БД в `application.yml` или env vars → при утечке конфига (Git, дамп образа, лог) утекают и все секреты.
- Ротация пароля превращается в перевыкатку конфигов всех сервисов, которые им пользуются.
- Никто не знает, кто и когда читал секрет — нет аудита, нет возможности расследовать инцидент.

**Как Vault это решает**:
- Приложение аутентифицируется и получает токен → по токену запрашивает секрет → Vault отдаёт статичный секрет или **генерирует динамический** под конкретный запрос.
- Секреты можно ротировать централизованно. Потребители подхватывают значения через настроенное обновление или при следующем запросе, в зависимости от способа чтения.
- После включения audit device Vault записывает запросы и ответы для аудируемых операций. По журналу можно связать запрос с клиентом, временем и путём. По умолчанию большинство строковых значений журналируются в виде HMAC.

**Spring Vault** — это Spring-интеграция, скрывающая работу с HTTP API Vault за привычными абстракциями (`VaultTemplate`, `@Value`, property source), чтобы приложению не приходилось руками дёргать REST.

## Q2. Как настроить Spring Vault?

```text
Spring Boot 3.5.0, Spring Cloud Vault 4.3.0. Legacy bootstrap выключен.
В одном сервисе настройки из Vault нужны в Environment до создания бинов.
Во втором клиенту Vault нужен свой способ входа, а импорт свойств не нужен.
```

Настройка сводится к трём шагам: подключить зависимость, указать адрес Vault и способ аутентификации. Есть два пути — декларативный через `spring-cloud-starter-vault-config` (секреты сами подтягиваются в `Environment` ещё на старте) и программный через `AbstractVaultConfiguration` (полный контроль над эндпоинтом и аутентификацией в коде).

`spring-vault-core` предоставляет клиентские API, в том числе `VaultTemplate`. Cloud-стартер добавляет автоконфигурацию и интеграцию с источниками свойств.

```xml
<dependency>
    <groupId>org.springframework.vault</groupId>
    <artifactId>spring-vault-core</artifactId>
</dependency>
<!-- или для Spring Boot auto-configuration -->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-vault-config</artifactId>
</dependency>
```

```yaml
# application.yml
spring:
  config:
    import: vault://
  cloud:
    vault:
      host: vault.example.com
      port: 8200
      scheme: https
      authentication: APPROLE
      app-role:
        role-id: ${VAULT_ROLE_ID}
        secret-id: ${VAULT_SECRET_ID}
      kv:
        enabled: true
        backend: secret
        application-name: myapp
```

Config Data загружает свойства до создания бинов. Legacy bootstrap выключен по умолчанию. Если проект ещё использует `bootstrap.yml`, bootstrap можно явно включить стартером `spring-cloud-starter-bootstrap` или ранним свойством `spring.cloud.bootstrap.enabled=true`, например через переменную окружения.

Программный вариант нужен, когда декларативной настройки не хватает (нестандартный эндпоинт, кастомная аутентификация). Наследуемся от `AbstractVaultConfiguration` и переопределяем две точки — адрес Vault и способ входа:

```java
// Эскиз: roleId и secretId получены из защищённой конфигурации запуска.
@Configuration
public class VaultConfig extends AbstractVaultConfiguration {

    @Override
    public VaultEndpoint vaultEndpoint() {
        return VaultEndpoint.create("vault.example.com", 8200);
    }

    @Override
    public ClientAuthentication clientAuthentication() {
        AppRoleAuthenticationOptions options = AppRoleAuthenticationOptions.builder()
            .roleId(AppRoleAuthenticationOptions.RoleId.provided(roleId))
            .secretId(AppRoleAuthenticationOptions.SecretId.provided(secretId))
            .build();
        return new AppRoleAuthentication(options, restOperations());
    }
}
```

## Q3. Как читать секреты из Vault?

```text
В Vault на kv-one включён KV v1. Запись myapp/db содержит поле password.
Сравните явное чтение записи во время выполнения с получением db.password
из Environment. Источник свойства уже настроен на чтение этой записи с префиксом db.
```

Есть три способа, и выбор зависит от того, нужен ли контроль над процессом чтения:

- **`VaultTemplate`** — прямое чтение по пути в рантайме. Подходит, когда секрет нужен динамически (например, dynamic credentials), и ты хочешь видеть lease, TTL, метаданные ответа.
- **`@Value` + Spring Cloud Vault** — самый прозрачный вариант: секреты подтянуты в `Environment` на старте, и `@Value` работает с ними как с обычными property. Приложение даже не «знает», что значение пришло из Vault.
- **`@VaultPropertySource`** — добавляет конкретный путь Vault как источник свойств на уровне `@Configuration`, без полноценного Spring Cloud.

```java
@Service
public class SecretService {
    private final VaultTemplate vaultTemplate;

    public SecretService(VaultTemplate vaultTemplate) {
        this.vaultTemplate = vaultTemplate;
    }

    public String getDatabasePassword() {
        VaultResponse response = vaultTemplate.read("kv-one/myapp/db");
        if (response != null && response.getData() != null
                && response.getData().get("password") instanceof String password
                && !password.isBlank()) {
            return password;
        }
        throw new IllegalStateException("Database password is missing");
    }
}
```

Для KV v2 сырой путь и форма ответа меняются (см. Q13). Типизированные KV-операции позволяют передать mount и логический путь отдельно. Сетевые ошибки и отказ в доступе обрабатываются отдельно от отсутствия данных.

```java
// 2. Через @Value при использовании Spring Cloud Vault
@Component
public class DatabaseConfig {

    @Value("${db.password}")  // читается из Vault kv-one/myapp/db.password
    private String dbPassword;

    @Value("${db.username}")
    private String dbUsername;
}
```

```java
// 3. Через @VaultPropertySource
@Configuration
@VaultPropertySource("kv-one/myapp/config")
public class AppConfig {

    @Value("${api.key}")
    private String apiKey;
}
```

## Q4. Что такое Dynamic Secrets и как их использовать?

В Vault настроена роль PostgreSQL `my-role` с TTL аренды по умолчанию один час. Что выдаёт этот вызов и что происходит после истечения аренды?

```java
// В Vault настроена динамическая роль PostgreSQL my-role с default TTL 1 час.
VaultResponse first = vaultTemplate.read("database/creds/my-role");
VaultResponse second = vaultTemplate.read("database/creds/my-role");
```

**Разбор.** При работе с **Dynamic Secrets** Vault создаёт учётные данные по запросу и выдаёт их на ограниченный срок. В этом сценарии два успешных чтения создают две отдельные пары для временных пользователей PostgreSQL и две аренды с разными идентификаторами.

**Как это работает на примере PostgreSQL**: Vault выполняет SQL создания роли и возвращает пару `username` / `password`, идентификатор аренды и её длительность. При истечении аренды Vault запускает отзыв. Будет ли пользователь удалён, зависит от настроенных команд отзыва и результата их выполнения в PostgreSQL.

```java
// Dynamic PostgreSQL credentials
@Service
@RequiredArgsConstructor
public class DynamicDbService {
    private final VaultTemplate vaultTemplate;

    public void readCredentials() {
        VaultResponseSupport<Map<String, Object>> lease =
            vaultTemplate.read("database/creds/my-role");

        String username = (String) lease.getData().get("username");
        String password = (String) lease.getData().get("password");
        String leaseId = lease.getLeaseId();
        long leaseSeconds = lease.getLeaseDuration();  // секунды, тип long

        log.info("Got dynamic credentials, TTL: {}s", leaseSeconds);
    }
}
```

```yaml
# В Vault настройки role:
# vault write database/roles/my-role \
#   db_name=my-postgresql-database \
#   creation_statements="CREATE ROLE \"{{name}}\" INHERIT LOGIN PASSWORD '{{password}}' VALID UNTIL '{{expiration}}';" \
#   default_ttl="1h" \
#   max_ttl="24h"
```

**Зачем это нужно**: радиус поражения при утечке минимален. Отдельная роль позволяет связать действия в журналах БД с конкретной выдачей. В приведённой настройке `VALID UNTIL` ограничивает новые подключения по паролю независимо от успешности удаления роли. Этот срок сам по себе не завершает существующие подключения.

## Q5. Что такое SecretLeaseContainer и зачем он нужен?

Приложение получает учётные данные БД с ограниченным TTL. Пул нужно настроить при первой выдаче и обновлять после получения новой пары. Как связать жизненный цикл секрета с обновлением пула?

```text
Путь: database/creds/my-role
TTL аренды при выдаче: 1 час
Получатель пары: пул соединений с PostgreSQL.
SecretLeaseContainer уже запущен. Запрос ещё не зарегистрирован.
Пул должен получить первую пару и каждую следующую пару при ротации.
```

**Разбор.** `SecretLeaseContainer` — компонент Spring Vault, который отслеживает аренду секрета и продлевает её, когда это поддерживается. Он также может запросить новую пару после истечения аренды.

Порог `expiryThreshold` участвует в расчёте момента продления и определении истечения аренды. Режим `RequestedSecret.rotating` запрашивает новый секрет после истечения. Для выделенного контейнера этого примера зарегистрируйте слушатель до добавления запроса секрета, чтобы получить и первоначальное событие.

```java
@Configuration
public class VaultLeaseConfig {

    @Bean
    public SecretLeaseContainer leaseContainer(VaultOperations vaultOperations,
                                               TaskScheduler scheduler) {
        SecretLeaseContainer container = new SecretLeaseContainer(vaultOperations, scheduler);
        container.setExpiryThreshold(Duration.ofMinutes(1));
        return container;
    }
}

@Service
@RequiredArgsConstructor
public class DatabaseCredentialService {
    private final SecretLeaseContainer leaseContainer;

    @EventListener(ApplicationReadyEvent.class)
    public void requestCredentials() {
        if (!leaseContainer.isRunning()) {
            throw new IllegalStateException("SecretLeaseContainer must be running");
        }
        leaseContainer.addLeaseListener(event -> {
            if (event instanceof SecretLeaseCreatedEvent created) {
                // вызывается при получении или ротации
                Map<String, Object> secrets = created.getSecrets();
                reconfigureDataSource(
                    (String) secrets.get("username"),
                    (String) secrets.get("password")
                );
            }
        });
        leaseContainer.addRequestedSecret(RequestedSecret.rotating("database/creds/my-role"));
    }
}
```

Spring запускает контейнер как `SmartLifecycle` до `ApplicationReadyEvent`. Пример предполагает, что инициализация самого приложения может завершиться до первой выдачи. Операции с БД открываются после установки начальной пары. Контейнер не воспроизводит прошедшие события для нового слушателя.

**Суть**. слушатель из `addLeaseListener` получает `SecretLeaseCreatedEvent` и при первом получении секрета, и при каждой ротации. Обработчик применяет новую пару к пулу. Ошибки выдачи или продления и переход уже открытых соединений требуют отдельной обработки.

## Q6. Как работает Transit Secrets Engine (шифрование как сервис)?

Ключ `my-key` уже существует. Как повлияет ротация на попытку расшифровать ранее полученный шифротекст?

```java
// Все вызовы разрешены. my-key уже существует: aes256-gcm96, версия 1, derived=false.
// Настройки и ограничения версий во время трассы не меняются.
VaultTransitOperations transit = vaultTemplate.opsForTransit();
Ciphertext saved = transit.encrypt("my-key", Plaintext.of("example"));
transit.rotate("my-key");
Ciphertext fresh = transit.encrypt("my-key", Plaintext.of("next"));
Plaintext restored = transit.decrypt("my-key", saved);
```

**Разбор.** Transit Engine предоставляет шифрование как сервис. Приложение отправляет данные в Vault и получает шифротекст. Для обычных операций шифрования и расшифровки ключ остаётся в Vault. Доступ к операции расшифровки регулируется политикой Vault. Движок Transit выполняет операцию и возвращает результат. Хранение прикладного шифротекста остаётся у клиента.

```java
@Service
@RequiredArgsConstructor
public class EncryptionService {
    private final VaultTemplate vaultTemplate;

    public String encrypt(String plaintext) {
        VaultTransitOperations transit = vaultTemplate.opsForTransit();
        Plaintext input = Plaintext.of(plaintext);
        Ciphertext result = transit.encrypt("my-key", input);
        return result.getCiphertext();  // vault:v1:abc123...
    }

    public String decrypt(String ciphertext) {
        VaultTransitOperations transit = vaultTemplate.opsForTransit();
        Ciphertext input = Ciphertext.of(ciphertext);
        Plaintext result = transit.decrypt("my-key", input);
        return result.asString();
    }

    public void rotateKey() {
        vaultTemplate.opsForTransit().rotate("my-key");
    }
}
```

**Зачем версия ключа в шифротексте**: префикс `vault:v1:...` хранит версию ключа прямо в шифротексте. Благодаря этому ротация (`rotate`) безопасна — новые данные шифруются ключом `v2`, но старые `vault:v1:...` по-прежнему расшифровываются, потому что Vault видит версию и берёт нужный ключ. Это работает, пока версия ключа сохранена и разрешена для расшифровки, в частности пока она не ниже `min_decryption_version`. Если старую версию планируют вывести из использования, шифротекст можно заранее обновить через `rewrap`.

## Q7. Какие методы аутентификации поддерживает Spring Vault?

```text
В Vault настроены методы Kubernetes и AppRole. У первого приложения есть JWT
его Kubernetes Service Account. Второе приложение работает вне Kubernetes
и при запуске получает Role ID и Secret ID. Для его роли bind_secret_id=true.
```

Главный вопрос аутентификации в Vault — «курица и яйцо»: чтобы получить секреты, нужен токен, но токен — тоже секрет. Каждый метод решает эту начальную проблему доверия по-своему: где-то опираемся на платформу (Kubernetes Service Account, IAM-роль AWS), где-то на разделение секрета между сборкой и рантаймом (AppRole), где-то на TLS-сертификат.

Имена параметров приведены для Spring Cloud Vault 4.3.0.

| Метод | Применение | Описание |
|-------|-----------|----------|
| `TOKEN` | Development | Прямой статичный токен |
| `APPROLE` | Production (CI/CD, microservices) | Role ID + Secret ID |
| `KUBERNETES` | Kubernetes pods | Service Account JWT |
| `AWS_IAM`, `AWS_EC2` | AWS | IAM identity или EC2 instance identity |
| `GCP_IAM`, `GCP_GCE` | GCP | Service Account или GCE metadata |
| `CERT` | Среды с клиентскими сертификатами | TLS-сертификат клиента |

LDAP, в том числе с Active Directory, доступен на стороне Vault при настройке LDAP auth. В Spring Cloud Vault 4.3.0 соответствующего значения `spring.cloud.vault.authentication` нет. Для такого входа можно подключить собственную реализацию `ClientAuthentication`.

```yaml
# Kubernetes аутентификация
spring:
  cloud:
    vault:
      authentication: KUBERNETES
      kubernetes:
        role: myapp
        kubernetes-path: kubernetes
        service-account-token-file: /var/run/secrets/kubernetes.io/serviceaccount/token
```

**Когда выбирать AppRole.** Role ID идентифицирует роль. Как его хранить и доставлять, зависит от требований к среде и условий входа. При `bind_secret_id=true` к нему нужен Secret ID. Его TTL и число использований задаются настройками роли. Для нагрузки в Kubernetes JWT Service Account служит для входа, а доступ к секретам даёт токен, выданный Vault по привязанной роли.

## Q8. Как использовать Vault PKI для динамических TLS-сертификатов?

Vault PKI превращает Vault в собственный центр сертификации (CA): по запросу он выпускает короткоживущий TLS-сертификат с приватным ключом, не привлекая людей и внешний CA. Приложение указывает common name, SAN-имена и TTL — и сразу получает готовую пару cert + private key:

```java
// Vault PKI настроен с издателем. Роль myapp-role ограничивает имена и TTL.
// В запросе передаются имена и TTL, CSR приложение не передаёт.
@Service
@RequiredArgsConstructor
public class CertificateService {
    private final VaultTemplate vaultTemplate;

    public VaultCertificateResponse generateCertificate(String commonName) {
        VaultCertificateRequest request = VaultCertificateRequest.builder()
            .commonName(commonName)
            .altNames(List.of("myapp.example.com"))
            .ttl(Duration.ofHours(24))
            .build();

        return vaultTemplate.opsForPki().issueCertificate("myapp-role", request);
    }
}
```

**Разбор.** `opsForPki()` использует точку монтирования `pki` по умолчанию. Вызов обращается к `POST /v1/pki/issue/myapp-role`. В данных ответа Vault есть `certificate`, `private_key`, `issuing_ca` и `serial_number`.

**Где это применяют**:
- **mTLS между сервисами** — каждый сервис получает свой сертификат от общего CA, и они аутентифицируют друг друга по нему.
- **Автоматическое обновление** — приложение перевыпускает сертификат само, без тикета в DevOps и ручной замены.
- **Короткий TTL.** Сертификат на часы или дни сокращает оставшийся срок его использования. Для оперативного отзыва нужны отзыв через PKI и проверка статуса клиентом, например через CRL или OCSP.

`issueCertificate` использует операцию `issue` с генерацией приватного ключа в Vault. Если ключ должен оставаться у приложения, оно создаёт пару и отправляет CSR в операцию `sign`. Обе операции подчиняются ограничениям роли.

## Q9. Как Spring Cloud Vault интегрируется с Spring Boot PropertySource?

```yaml
# application.yml. Spring Boot 3.5.0 и Spring Cloud Vault 4.3.0.
# В secret/application задано ui.banner=common.
# В secret/myapp/production задано ui.banner=prod.
# Других значений ui.banner в источниках конфигурации нет.
spring:
  application:
    name: myapp
  profiles:
    active: production
  config:
    import: vault://
  cloud:
    vault:
      kv:
        backend: secret
        profile-separator: /
        default-context: application
```

Адрес Vault и способ входа заданы как в Q2, а токен может читать нужные контексты. Config Data добавляет данные в `Environment`. При данной конфигурации порядок приоритета от высшего к низшему такой.

```text
secret/myapp/production
secret/myapp
secret/application/production
secret/application
```

Поэтому `ui.banner` в примере равен `prod`. Обычный `@Value` читает свойство при создании бина. Для статического значения KV в показанном режиме Config Data вызов `ContextRefresher.refresh()` обновляет источники `Environment` и сбрасывает кэш `RefreshScope`. Если разрешён и настроен Actuator endpoint `refresh`, тот же сценарий можно инициировать через `POST /actuator/refresh`.

```java
@RefreshScope
@Component
public class UiConfig {
    @Value("${ui.banner}")
    private String banner;

    public String banner() {
        return banner;
    }
}
```

Если изменить значение в контексте `secret/myapp/production` на `prod-new` и успешно выполнить refresh, следующее обращение через прокси создаст новый экземпляр бина со значением `prod-new`. Существующий обычный singleton с полем `@Value` не получает такую замену автоматически.

## Q10. Как тестировать приложение с Spring Vault?

```text
SecretService читает password из записи myapp/db в KV v1 на mount kv-one
через прямой вызов VaultTemplate.read. При отсутствующей записи сервис
выбрасывает IllegalStateException.
Нужны две проверки. Первая использует Docker, dev Vault и случайный порт.
Вторая проверяет успешный ответ и отсутствие записи без сети.
```

Контейнерный тест создаёт временный mount KV v1 и записывает фикстуру. Он передаёт адрес и тестовый токен прямо в `VaultTemplate` и проверяет чтение через `SecretService` из Q3.

```java
@Testcontainers
class VaultIntegrationTest {
    @Container
    static VaultContainer<?> vault = new VaultContainer<>("hashicorp/vault:1.19.5")
        .withVaultToken("test-token")
        .withInitCommand(
            "secrets enable -path=kv-one -version=1 kv",
            "kv put kv-one/myapp/db password=test-password"
        );

    @Test
    void readsSeededPassword() {
        URI uri = URI.create(vault.getHttpHostAddress());
        VaultTemplate client = new VaultTemplate(
            VaultEndpoint.from(uri), new TokenAuthentication("test-token"));

        assertEquals("test-password", new SecretService(client).getDatabasePassword());
    }
}
```

Здесь `org.testcontainers:vault:1.21.4` и `org.testcontainers:junit-jupiter:1.21.4`. Mount создаётся только в новом одноразовом dev-контейнере. Root token проверяет соединение и чтение. Права ограниченной роли проверяют отдельным токеном с нужной политикой. Если цель теста именно Config Data, адрес, токен и `spring.config.import` нужно передать до запуска `SpringApplication` и проверить значение в `Environment`. В Boot 3.5.0 `@DynamicPropertySource` удобен для свойств бинов, но вызывается слишком поздно для раннего импорта.

```java
@ExtendWith(MockitoExtension.class)
class SecretServiceTest {
    @Mock
    VaultTemplate vaultTemplate;

    @Test
    void readsPasswordFromResponse() {
        VaultResponse response = new VaultResponse();
        response.setData(Map.of("password", "test-password"));
        when(vaultTemplate.read("kv-one/myapp/db")).thenReturn(response);

        assertEquals("test-password", new SecretService(vaultTemplate).getDatabasePassword());
    }

    @Test
    void rejectsMissingSecret() {
        when(vaultTemplate.read("kv-one/myapp/db")).thenReturn(null);

        assertThrows(IllegalStateException.class,
            () -> new SecretService(vaultTemplate).getDatabasePassword());
    }
}
```

## Q11. Как реализовать автоматическую ротацию секретов?

```text
HikariCP 6.3.0 работает поверх JDBC DataSource и передаёт ему пару при открытии соединения.
Есть свободные и занятые соединения. Новый логин уже проверен в БД.
На момент начала изменения пула до истечения старой аренды остаётся 20 минут.
С этого же момента отведено не более 5 минут на изменение пула и возврат
всех ранее выданных соединений.
На время изменения пула новых выдач и начатых, но ещё не законченных открытий нет.
Новые подключения должны использовать новую пару. Текущие операции должны завершиться.
```

Сначала обновите пару целиком через `setCredentials`, затем вызовите `softEvictConnections()`. Свободные соединения подлежат закрытию. Занятые помечаются на закрытие при возврате. Этот переход опирается на указанные в задаче условия остановки выдачи и открытий.

```java
// Фрагмент для оговорённого режима. jdbcDataSource является источником физических соединений.
try (Connection probe = jdbcDataSource.getConnection(newUsername, newPassword)) {
    if (!probe.isValid(2)) {
        throw new SQLException("Connection with new credentials is not valid");
    }
}

pool.getHikariConfigMXBean().setCredentials(Credentials.of(newUsername, newPassword));
pool.getHikariPoolMXBean().softEvictConnections();
```

Проверка отдельного подключения подтверждает, что БД принимает новую пару. После изменения настроек проверьте выдачу из пула запросом `SELECT current_user` и сопоставьте имя с новым пользователем в памяти. Переход заканчивается после прекращения новых выдач старого поколения и возврата всех ранее выданных старых соединений. У одного проверочного запроса и у завершения дренирования разные критерии успеха.

При работающем пуле фоновое открытие может прочитать старую пару до замены и опубликовать соединение уже после прохода вытеснения. Для строгой границы подготовьте новый пул, проверьте запрос через него и атомарно переключите маршрутизацию новых выдач. Учитывайте уже начатые выдачи в момент переключения. Старый пул обслуживает только взятые ранее соединения до возврата или отдельно определённого предельного срока.

При ротации по расписанию менеджер берёт новую пару из `database/creds/my-role`. Например, если предыдущий вызов закончился при выдаче пары в 12:00, аренда действует до 13:00, а `fixedDelay = 30 * 60 * 1000`, следующий вызов может начаться в 12:30. Если переход заканчивается в 12:35, запас составляет 25 минут. `fixedDelay` отсчитывается после предыдущего вызова. Перед каждым переходом измерьте фактический остаток старой аренды и сравните его с бюджетом проверки, переключения и дренирования. В постановке 20 минут остатка и 5 минут на изменение пула и возврат старых соединений отсчитываются от начала изменения пула. К завершению перехода остаётся не менее 15 минут аренды. При ошибке проверки сохраните работоспособный прежний маршрут, пока аренда действительна, и подайте сигнал об ошибке. Момент отзыва старой пары согласуйте с состоянием старого пула.

## Q12. Что такое Vault Agent и зачем он нужен?

Vault Agent в Kubernetes может работать как sidecar. Он входит в Vault через auto-auth и рендерит секреты в файлы для приложения. Ниже фрагмент аннотаций Pod с уже настроенными Kubernetes auth, Vault-ролью `myapp` и mount `secret` типа KV v2. Политика роли разрешает `read` на `secret/data/myapp/db`.

```yaml
# В Pod включён Injector. Настроены Kubernetes auth, роль myapp
# и mount secret типа KV v2. Роль разрешает read на secret/data/myapp/db.
# Spring Boot при запуске импортирует file:/vault/secrets/db.properties.
annotations:
  vault.hashicorp.com/agent-inject: "true"
  vault.hashicorp.com/role: "myapp"
  vault.hashicorp.com/agent-inject-secret-db.properties: "secret/data/myapp/db"
  vault.hashicorp.com/agent-inject-template-db.properties: |
    {{ with secret "secret/data/myapp/db" -}}
    spring.datasource.username={{ .Data.data.username }}
    spring.datasource.password={{ .Data.data.password }}
    {{ end -}}
```

Шаблон рассчитан на учебные однострочные значения из букв, цифр, точки, дефиса и подчёркивания. Для произвольных строк используйте экранирование по правилам Java Properties или другой согласованный формат. Приложение читает файл при старте через `spring.config.import=file:/vault/secrets/db.properties`. Контейнеру приложения нужен доступ на чтение файла. Права на файл и том ограничивают его потребителем.

Для статических записей KV v2 агент перечитывает исходное значение с заданным интервалом рендера. После изменения тестовой записи сначала наблюдайте изменение файла. Затем отдельно проверьте, что потребитель начал использовать новую пару после предусмотренного переобновления, например после контролируемого перезапуска приложения. Spring Boot сам по себе не превращает изменение импортированного файла в обновление уже созданных соединений.

## Q13. Какова разница между KV v1 и KV v2?

```http
# kv-one смонтирован как KV v1, kv-two как KV v2. В обоих есть запись myapp.
GET /v1/kv-one/myapp
GET /v1/kv-two/data/myapp
```

KV v1 хранит текущее значение. При сыром чтении поля секрета лежат в `data` ответа. KV v2 хранит несколько версий согласно настройкам хранения. Сырой путь чтения для KV v2 содержит сегмент `data/`, поля записи находятся в `data.data`, а у прочитанной версии есть `data.metadata`. Путь `metadata/` нужен для работы с метаданными ключа и истории.

Мягко удалённую версию можно восстановить, пока её данные сохранены. После `destroy` восстановить её из истории KV v2 нельзя. История значений показывает версии секрета, а аудит Vault отдельно отвечает на вопрос, какой клиент и с каким запросом обращался к Vault.

Spring Cloud Vault 4.3.0 использует логические контексты и определяет вид mount при чтении. Он подставляет `data/` для KV v2. Устаревшее свойство `backend-version` не переключает серверный mount. Сырой `VaultTemplate.read` использует переданный путь без такой подстановки. Для работы с логическим путём через Spring Vault можно использовать `opsForKeyValue(mount, KeyValueBackend.KV_2)`.

## Q14. Как обрабатывать ошибки при недоступности Vault?

Сервис читает секрет из Vault. Сейчас обращение завершилось временным сетевым сбоем. Как обработать каждый случай?

```text
В 12:14 и в 12:15 чтение Vault завершилось тем же временным сетевым сбоем.
Политика разрешает читать кэш, пока текущее время строго раньше 12:15.
В 12:14 у одного экземпляра есть значение, у второго пригодного значения нет.
```

**Разбор.** При временном сбое можно использовать последнее успешно прочитанное значение, если оно ещё пригодно и политика приложения допускает такое использование. Без пригодного секрета зависимая операция завершается явной ошибкой. Для обязательного при старте секрета сервис может оставаться неготовым. Пустая строка скрывает причину и передаёт потребителю некорректные учётные данные.

Circuit Breaker ограничивает обращения при повторяющихся временных сбоях. В примере адаптер `vaultReader` различает временную недоступность, отсутствие секрета и отказ в доступе. Последние два исхода передаются вызывающему коду напрямую и исключены из расчёта Circuit Breaker. Кэш хранит значение в памяти с установленной границей допустимого использования. Для арендованного секрета эта граница не должна выходить за срок аренды.

```java
public String getSecret(String path) {
    Supplier<CachedSecret> readFromVault = CircuitBreaker.decorateSupplier(
        circuitBreaker, () -> vaultReader.read(path));

    try {
        CachedSecret fresh = readFromVault.get();
        secretCache.put(path, fresh);
        return fresh.value();
    } catch (VaultTemporarilyUnavailableException | CallNotPermittedException failure) {
        CachedSecret cached = secretCache.get(path);
        if (cached != null && cached.usableUntil().isAfter(clock.instant())) {
            return cached.value();
        }
        throw new SecretUnavailableException(path, failure);
    }
}
```

В 12:14 первый экземпляр может вернуть значение. В 12:15 при том же временном сбое проверка `isAfter` возвращает `false`, и операция завершается ошибкой даже при наличии записи в памяти.

Отслеживайте временные сбои и переходы Circuit Breaker по метрикам и оповещениям. Значения секретов в записи об ошибках не включайте.

## Q15. Какие best practices при работе с Spring Vault?

```text
У staging и production разные Vault-токены для одного сервиса.
Требование: сервис каждой среды должен читать только свою ветку секретов.
В сравниваемой конфигурации с общей статической ACL-политикой оба токена
имеют одинаковый эффективный read сразу на ветки staging и production.
```

1. **Держите секреты вне логов на любом уровне.** Для поиска ошибок используйте технические метаданные, например время и исход операции.
2. **Выбирайте аутентификацию по платформе.** Kubernetes Auth использует удостоверение Service Account, AppRole подходит при отдельной защищённой доставке начальных данных. Права и срок выданного токена задаются политикой и настройками входа.
3. **Подбирайте TTL по времени работы и бюджету ротации.** Короткая аренда ограничивает период использования пары. Истечение аренды запускает отзыв. Способ прекращения новых входов и судьба открытых сессий зависят от БД и настроек отзыва.
4. **Включайте аудит на стороне Vault.** Audit device позволяет сопоставлять запросы и ответы с удостоверением клиента. Например, для подготовленного каталога с защищёнными правами можно применить `vault audit enable file file_path=/var/log/vault_audit.log`.
5. **Проверяйте эффективные права для каждой среды.** Отдельные роли и политики позволяют выдать разный доступ. Общая шаблонная ACL-политика тоже допустима, если выводит путь из доверенных метаданных удостоверенной нагрузки, разрешает только свою ветку и никакая другая политика не добавляет перекрёстный доступ. Проверяйте матрицу прав двумя токенами: чтение своей ветки разрешено, соседней запрещено.
6. **Проверяйте ротацию и дренирование отдельно.** Убедитесь, что новый логин работает, а старые соединения вернулись в пределах запаса аренды (см. Q11).
7. **Настройте мониторинг доступности.** В Spring Cloud Vault 4.3.0 при наличии Actuator и включённой health auto-configuration индикатор Vault может быть опубликован в `/actuator/health`. Он проверяет состояние зависимости. Для критичных секретов отдельно учитывайте, способен ли сервис выполнять операции с текущими данными.

## See also

- [Secrets Management](../../security/secrets-management-interview.md) — общие вопросы по управлению секретами
- [Spring Security](spring-security-interview.md) — безопасность приложений
- [Kubernetes](../../devops/kubernetes-interview.md) — Vault + K8s интеграция через Service Account JWT
- [Spring Cloud](spring-cloud-interview.md) — Spring Cloud Config + Vault backend
- [Spring Boot](spring-boot-interview.md) — auto-configuration для Vault
- [HashiCorp Vault](../../devops/vault-interview.md) — основы Vault (policies, secret engines)
- [Application Security](../../security/application-security-interview.md) — общие паттерны безопасности
- [mTLS](../../security/mtls-interview.md) — взаимная TLS аутентификация
- [TLS/SSL](../../security/tls-ssl-interview.md) — управление сертификатами через Vault PKI
- [OAuth2](../../security/oauth2-interview.md) — Vault как источник OAuth2 client credentials
