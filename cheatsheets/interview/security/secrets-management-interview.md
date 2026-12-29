---
title: "Вопросы на собеседовании: Управление секретами"
description: "Secrets management: tools (Vault, AWS Secrets Manager, GCP Secret Manager, Azure Key Vault, Doppler), rotation, dynamic secrets, K8s integration (External Secrets Operator), GitOps secrets"
tags:
  - interview
  - security
  - secrets-management-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Secrets Management"
  - "Secrets management interview"
  - "Secret rotation interview"
prerequisites:
  - "[[secrets-management]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Управление секретами

Secrets management — безопасная работа с чувствительными учётными данными (пароли, API-ключи, сертификаты). Ключевые понятия: **централизованное хранилище, ротация, динамические секреты, шифрование at rest, аудит, least privilege**. Инструменты: **Vault, AWS Secrets Manager, GCP Secret Manager, Azure Key Vault, Doppler**. Критично для безопасности и compliance.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [HashiCorp Vault](https://developer.hashicorp.com/vault/docs)
- [AWS Secrets Manager](https://docs.aws.amazon.com/secretsmanager/)
- [Azure Key Vault](https://docs.microsoft.com/en-us/azure/key-vault/)
- [GCP Secret Manager](https://cloud.google.com/secret-manager/docs)
- [External Secrets Operator](https://external-secrets.io/)
- [Sealed Secrets (Bitnami)](https://github.com/bitnami-labs/sealed-secrets)
- [SOPS](https://getsops.io/docs/)
- [OWASP Secrets Management Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Secrets_Management_Cheat_Sheet.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое secret и зачем нужно отдельное управление секретами?](#q1--что-такое-secret-и-зачем-нужно-отдельное-управление-секретами)
- [Q2. (!) Какие практики работы с секретами считаются плохими (что НЕ делать)?](#q2--какие-практики-работы-с-секретами-считаются-плохими-что-не-делать)
- [Q3. Чем статические секреты отличаются от динамических?](#q3-чем-статические-секреты-отличаются-от-динамических)

**Tools**
- [Q4. (!) Что такое HashiCorp Vault и что он умеет?](#q4--что-такое-hashicorp-vault-и-что-он-умеет)
- [Q5. (!) Что такое AWS Secrets Manager?](#q5--что-такое-aws-secrets-manager)
- [Q6. Чем AWS Parameter Store отличается от Secrets Manager и что когда выбирать?](#q6-чем-aws-parameter-store-отличается-от-secrets-manager-и-что-когда-выбирать)
- [Q7. Что такое GCP Secret Manager?](#q7-что-такое-gcp-secret-manager)
- [Q8. Что такое Azure Key Vault?](#q8-что-такое-azure-key-vault)
- [Q9. Что такое Doppler, Infisical и 1Password Secrets?](#q9-что-такое-doppler-infisical-и-1password-secrets)

**Kubernetes**
- [Q10. (!) Насколько безопасны нативные K8s Secrets?](#q10--насколько-безопасны-нативные-k8s-secrets)
- [Q11. (!) Что такое External Secrets Operator и какую проблему он решает?](#q11--что-такое-external-secrets-operator-и-какую-проблему-он-решает)
- [Q12. Что такое Sealed Secrets (Bitnami)?](#q12-что-такое-sealed-secrets-bitnami)
- [Q13. Как SOPS помогает хранить зашифрованные секреты в git?](#q13-как-sops-помогает-хранить-зашифрованные-секреты-в-git)

**Lifecycle**
- [Q14. (!) Что такое ротация секретов и как её делают?](#q14--что-такое-ротация-секретов-и-как-её-делают)
- [Q15. Как работают динамические секреты на примере Vault DB engine?](#q15-как-работают-динамические-секреты-на-примере-vault-db-engine)
- [Q16. Что такое отзыв секретов (revocation) и как его делают?](#q16-что-такое-отзыв-секретов-revocation-и-как-его-делают)

**Application integration**
- [Q17. (!) Какими способами приложение получает секреты?](#q17--какими-способами-приложение-получает-секреты)
- [Q18. Что делают Vault Agent и Sidecar Injector?](#q18-что-делают-vault-agent-и-sidecar-injector)
- [Q19. Что такое AWS IRSA (IAM Roles for Service Accounts)?](#q19-что-такое-aws-irsa-iam-roles-for-service-accounts)

**GitOps secrets**
- [Q20. (!) Как работать с секретами в GitOps?](#q20--как-работать-с-секретами-в-gitops)

**Best practices**
- [Q21. (!) Какие best practices в управлении секретами?](#q21--какие-best-practices-в-управлении-секретами)
- [Q22. (!) Какие типичные ошибки допускают в управлении секретами?](#q22--какие-типичные-ошибки-допускают-в-управлении-секретами)

## Q1. (!) Что такое secret и зачем нужно отдельное управление секретами?

```text
Сервису нужны адрес БД, пароль для входа и TLS-комплект из публичного
сертификата и приватного ключа. Какие значения требуют отдельного управления
и что должно происходить с ними при смене доступа?
```

**Секрет** даёт доступ или позволяет выполнять операцию от имени владельца. Примеры включают пароли БД, API-ключи, OAuth-токены, ключи шифрования, приватные SSH- и TLS-ключи. Публичный TLS-сертификат обычно можно распространять, а приватный ключ из того же комплекта требует защиты.

У секрета есть жизненный цикл от выдачи до отзыва. Менеджер централизует хранение, разграничивает доступ, шифрует данные на диске и при передаче, ведёт аудит выдачи и помогает автоматизировать смену значений. Вызывающий сервис получает минимум прав на нужные ему секреты. URL без учётных данных можно обновлять обычным процессом управления конфигурацией.

Менеджер хранит и выдаёт пароль, а БД решает, принимать ли его. При смене или отзыве важно проверить результат в самой БД. Аудит и шифрование помогают выполнять требования безопасности и комплаенса в рамках настроенного процесса.

## Q2. (!) Какие практики работы с секретами считаются плохими (что НЕ делать)?

```text
Тестовый пароль попал в коммит и в слой образа через COPY. В следующем
коммите его убрали, а в следующем слое файл удалили. Старый коммит и образ
по-прежнему доступны. Изменился ли риск и какие действия нужны с паролем?
```

Удаление из текущего файла оставляет предыдущие коммиты. Удаление в новом слое образа оставляет файл в предыдущем слое. В первую очередь ограничьте использование пароля на стороне ресурса. Очищая историю, учитывайте клоны, артефакты и копии образа. Для сборки используйте секреты BuildKit через временное монтирование и следите, чтобы команда не копировала значение в результат. [История Git](https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/removing-sensitive-data-from-a-repository), [Docker Build secrets](https://docs.docker.com/build/building/secrets/).

Хардкод, открытые `.env`-файлы, вывод в логи, сообщения в мессенджере и вложения в почте расширяют круг людей и систем, которым доступно значение. Общие секреты для dev, staging и prod распространяют последствия утечки между окружениями. Долгий срок действия и широкие IAM-права увеличивают ущерб. Без аудита сложнее определить, кто запрашивал значение.

## Q3. Чем статические секреты отличаются от динамических?

```text
Приложение A дважды читает заранее заведённый API-ключ, который меняют
каждый понедельник. Приложение B дважды запрашивает доступ к БД. При каждом
запросе сервис выдачи создаёт в БД отдельный логин и возвращает его с lease
и TTL. Что определяет тип каждого секрета?
```

**Статический секрет** существует независимо от запроса клиента. Чтение возвращает сохранённое значение. Его можно менять вручную или автоматически по расписанию.

**Динамический секрет** система создаёт при выдаче. Vault Database Secrets Engine может создать отдельный логин с lease. Клиент учитывает текущий TTL и условия продления. После истечения Vault запускает отзыв, для которого нужен рабочий доступ к целевой системе. Если ресурс сам проверяет срок действия, он может отклонить новый вход даже при сбое фонового отзыва. Судьба открытой сессии зависит от ресурса и способа отзыва. [Lease в Vault](https://developer.hashicorp.com/vault/docs/concepts/lease), [сбой отзыва](https://developer.hashicorp.com/vault/tutorials/monitoring/troubleshoot-irrevocable-leases).

У роли Vault может быть заранее сохранён шаблон создания логина. При выдаче по этому шаблону появляются новые учётные данные, а lease описывает срок действия и операции с ними. Если брокер берёт разные логины из заранее созданного пула, lease ограничивает срок их выделения. Сами учётные данные в этом случае уже существовали к моменту запроса. [Vault Database Secrets Engine](https://developer.hashicorp.com/vault/docs/secrets/databases).

Уникальные короткоживущие данные ограничивают повторное использование и помогают связать действия с выдачей. Такой подход применяют к БД, облачным API и SSH там, где ресурс поддерживает временный доступ.

## Q4. (!) Что такое HashiCorp Vault и что он умеет?

```text
Сервису нужно хранить готовый ключ партнёра, получать отдельный логин БД
на запрос и шифровать данные без получения ключа шифрования.
Какие из этих задач можно выполнить средствами Vault?
```

**Vault** предоставляет отдельные secrets engines. KV хранит готовые значения, Database выдаёт временные данные БД, PKI выпускает сертификаты, Transit выполняет криптографические операции. В обычном сценарии ключ Transit остаётся в Vault. Возможность экспорта определяется настройкой ключа. Для входа доступны Kubernetes, AWS IAM, LDAP и другие методы. Политики ограничивают конкретные пути, а в Vault Enterprise есть namespaces. [Transit](https://developer.hashicorp.com/vault/docs/secrets/transit), [Namespaces](https://developer.hashicorp.com/vault/docs/enterprise/namespaces).

В изолированном Vault с включённым KV v2 по пути `secret` можно записать учебный файл `demo-db.json` с вымышленным паролем и посмотреть метаданные версии.
```bash
vault kv put -mount=secret myapp/db @demo-db.json
vault kv metadata get -mount=secret myapp/db
```

`vault kv get -mount=secret myapp/db` читает значение, а `vault read database/creds/readonly` выдаёт временные данные при наличии настроенной роли. Оба ответа требуют защиты от попадания в логи. [KV v2](https://developer.hashicorp.com/vault/docs/secrets/kv/kv-v2). Подробнее в [Vault](../devops/vault-interview.md).

## Q5. (!) Что такое AWS Secrets Manager?

```text
AWS-приложение использует пароль главного пользователя RDS, которым
управляет сам RDS, и ключ стороннего API. Для этого API нет готовой интеграции
ротации, но поставщик поддерживает смену ключа. Как менять оба секрета?
```

**AWS Secrets Manager** управляет хранением, версиями и получением секретов. Доступ ограничивают IAM и, при необходимости, политика ресурса. Для чтения секрета с клиентским KMS-ключом нужно также разрешение на расшифрование. Секрет можно реплицировать по регионам, а вызовы API отслеживать через CloudTrail.

Для поддерживаемых секретов, которыми управляет другой AWS-сервис, доступна **managed rotation**. Например, RDS может управлять паролем главного пользователя. Для стороннего API из условия Secrets Manager по расписанию вызывает настроенную Lambda. Функция меняет ключ у поставщика и обновляет версию в хранилище. Команда настраивает права, график и переключение приложения. [Managed rotation](https://docs.aws.amazon.com/secretsmanager/latest/userguide/rotate-secrets_managed.html), [ротация через Lambda](https://docs.aws.amazon.com/secretsmanager/latest/userguide/rotate-secrets_lambda.html).

В тестовом аккаунте `demo-db.json` содержит только вымышленное значение. Вторая команда выводит имя секрета.
```bash
aws secretsmanager create-secret --name demo/orders/db --secret-string file://demo-db.json
aws secretsmanager describe-secret --secret-id demo/orders/db --query Name
```

Приложение с нужными правами читает значение через `GetSecretValue`. По умолчанию возвращается версия `AWSCURRENT`. Ответ держат вне логов. При оценке стоимости учитывают хранение, API-вызовы и связанные услуги. [API чтения](https://docs.aws.amazon.com/secretsmanager/latest/userguide/retrieving-secrets_cli.html), [тарифы](https://aws.amazon.com/secrets-manager/pricing/).

## Q6. Чем AWS Parameter Store отличается от Secrets Manager и что когда выбирать?

```text
AWS-сервису нужны URL без учётных данных, токен размером 1 КиБ с ручной
сменой и пароль БД с автоматической сменой в самой БД. Значение токена
нужно шифровать через KMS, а право на его расшифрование выдавать отдельно
от права чтения записи. Какие возможности хранения нужны для каждого значения?
```

**Systems Manager Parameter Store** хранит именованные параметры. `String` и `StringList` предназначены для открытых значений. Для шифрования через KMS используют `SecureString`. Standard поддерживает до 4 КиБ, Advanced до 8 КиБ. Политики Advanced задают срок хранения и уведомления. Обновление пароля у принимающей стороны должен выполнить внешний процесс.

**Secrets Manager** использует KMS, поддерживает значения до 65 536 байт, версии, настройки ротации и репликацию по регионам. Для URL без учётных данных подходит `String` в Parameter Store. AWS рекомендует Secrets Manager для токенов и других учётных данных. В этом сценарии токен с ручной сменой можно хранить как `SecureString` с управляемым клиентом ключом KMS, если его политика позволяет отдельно выдать чтение параметра и `kms:Decrypt`. IAM-доступ к обычному `String` ограничивает чтение через API, а шифрование самого значения в Parameter Store обеспечивает `SecureString`. Для автоматической смены пароля в БД пригодится Secrets Manager с подходящей интеграцией. [Parameter Store](https://docs.aws.amazon.com/systems-manager/latest/userguide/systems-manager-parameter-store.html), [KMS для SecureString](https://docs.aws.amazon.com/systems-manager/latest/userguide/secure-string-parameter-kms-encryption.html), [квоты Secrets Manager](https://docs.aws.amazon.com/secretsmanager/latest/userguide/reference_limits.html).

При расчёте затрат учитывайте тариф Parameter Store и выбранную пропускную способность. В Secrets Manager тарифицируются хранение и вызовы API.

## Q7. Что такое GCP Secret Manager?

```text
В Google Cloud версии 3 и 4 одного секрета включены. Новый выпуск сервиса
должен продолжить читать версию 3. Право доступа к значению нужно выдать
только его service account. Как настроить чтение?
```

**Google Cloud Secret Manager** хранит версии значений и использует IAM. Приложение обращается к числовой версии `3` и получает роль доступа на нужный секрет. Алиас `latest` может указывать уже на другое значение. Для отката предыдущая версия должна оставаться включённой, а целевой ресурс должен принимать её значение. Шифрование можно настроить с CMEK. Чтение значения относится к Data Access, сбор этих журналов нужно настроить. Расписание ротации публикует событие Pub/Sub. Саму смену выполняет обработчик. [Рекомендации Google Cloud](https://docs.cloud.google.com/secret-manager/docs/best-practices), [аудит](https://cloud.google.com/secret-manager/docs/audit-logging), [ротация](https://cloud.google.com/secret-manager/docs/secret-rotation).

В учебном проекте `demo-token.txt` содержит вымышленное значение. Просмотр списка показывает метаданные версий. Приложение получает значение через `AccessSecretVersion`.
```bash
gcloud secrets create demo-token --replication-policy=automatic --data-file=demo-token.txt
gcloud secrets versions list demo-token
```

При расчёте стоимости учитываются активные версии, обращения и уведомления. [Тарифы Google Cloud](https://cloud.google.com/secret-manager/pricing).

## Q8. Что такое Azure Key Vault?

```text
Приложению в Azure нужны токен партнёра, подпись без экспорта приватного
ключа и управление TLS-сертификатом. Доступ выдаётся через managed identity.
Какие типы объектов Key Vault отвечают за эти задачи?
```

**Azure Key Vault** хранит секреты, криптографические ключи и сертификаты. Токен читается как секрет. Подпись можно выполнять операцией с неэкспортируемым ключом. Уровень Premium поддерживает HSM-защищённые ключи. Отдельный сервис Managed HSM предназначен для ключей. [Обзор Azure Key Vault](https://learn.microsoft.com/en-us/azure/key-vault/general/overview).

Managed identity получает токен Microsoft Entra ID. Разрешения на операции с объектами выдаются отдельно, например через Azure RBAC для плоскости данных. Soft delete позволяет восстановить объект в пределах срока хранения. Purge protection запрещает окончательное удаление до конца этого срока. [Soft delete и purge protection](https://learn.microsoft.com/en-us/azure/key-vault/general/soft-delete-overview).

В учебном vault команда сохраняет вымышленный токен и выводит только его идентификатор. Клиент приложения получает значение отдельно с разрешением на чтение.
```bash
az keyvault secret set --vault-name demo-vault --name demo-token --file demo-token.txt --query id
```

## Q9. Что такое Doppler, Infisical и 1Password Secrets?

```text
Первой команде нужны окружения dev и prod и CLI для CI. Второй нужно
самостоятельное развёртывание. Третья уже хранит записи в 1Password
и хочет дать автоматизации доступ к одному vault. Что сравнить в инструментах?
```

**Doppler** организует секреты по проектам и окружениям. CLI и интеграции доставляют значения приложениям и пайплайнам. [Doppler](https://docs.doppler.com/docs/start).

**Infisical** предлагает облачный сервис и самостоятельное развёртывание. При self-host команда отвечает за эксплуатацию, обновления и резервные копии. [Развёртывание Infisical](https://infisical.com/docs/self-hosting/overview).

**1Password** позволяет автоматизировать доступ к записям в vault. Service Account ограничивают нужными vault и разрешениями. Для интеграций также существует 1Password Connect. [Service Accounts](https://developer.1password.com/docs/service-accounts/), [Connect](https://developer.1password.com/docs/connect/).

Сравнивайте способ развёртывания, контроль доступа, аудит, интеграции и возможности ротации для конкретного тарифа и ресурса.

## Q10. (!) Насколько безопасны нативные K8s Secrets?

```yaml
# Этот Secret записан в Kubernetes 1.37 без шифрования ресурса API server.
# У первого сотрудника есть get на этот Secret. У второго нет доступа к API,
# но ему доступно содержимое снимка etcd, в котором есть эта запись.
# Что каждый может узнать из доступных ему данных?
apiVersion: v1
kind: Secret
metadata:
  name: demo-db
  namespace: orders
type: Opaque
data:
  password: ZGVtby1vbmx5
```

В манифесте и API поле `data` представлено в Base64. Декодирование учебного значения даёт `demo-only`. Base64 не защищает содержание. В Kubernetes 1.37 без отдельной конфигурации шифрования API server хранит данные Secret в etcd без шифрования на уровне ресурса. Представление записи в etcd может отличаться от YAML. В условиях задачи первому сотруднику доступно значение через API, а второму через запись в читаемом снимке. Защита резервной копии действует отдельно. Например, шифрование архива сохраняет конфиденциальность его содержимого для получателя без ключа даже при отсутствии шифрования ресурса на стороне API server.

Шифрование ресурсов на диске, например с KMS-провайдером API server, защищает данные хранилища. Для старых записей нужен отдельный шаг перезаписи после включения шифрования. Клиент с разрешённым `get` по-прежнему получает значение через API. Права `list` и `watch` также раскрывают содержимое. Право создавать Pod в namespace часто даёт косвенный доступ к его секретам. Ограничивайте RBAC, права запуска и доступ к резервным копиям. [Практики Kubernetes](https://kubernetes.io/docs/concepts/security/secrets-good-practices/), [шифрование at rest](https://kubernetes.io/docs/tasks/administer-cluster/encrypt-data/).

Внешний менеджер помогает организовать жизненный цикл. Если ESO или Sealed Secrets создаёт обычный Secret, для этой копии действуют те же меры защиты.

## Q11. (!) Что такое External Secrets Operator и какую проблему он решает?

```yaml
# ESO, API external-secrets.io/v1. SecretStore vault-store в namespace orders
# читает KV v2, смонтированный как secret. Текущая копия уже синхронизирована.
# В Vault меняют password. Что обновится при успешном следующем опросе?
apiVersion: external-secrets.io/v1
kind: ExternalSecret
metadata:
  name: db-credentials
  namespace: orders
spec:
  refreshPolicy: Periodic
  refreshInterval: 5m
  secretStoreRef:
    name: vault-store
    kind: SecretStore
  target:
    name: db-secret
  data:
    - secretKey: password
      remoteRef:
        key: myapp/db
        property: password
```

**External Secrets Operator (ESO)** читает значение у внешнего провайдера и согласует с ним целевой Kubernetes Secret. В примере `secret` задан как путь монтирования в SecretStore, поэтому в `remoteRef.key` указан только `myapp/db`. Контроллер использует настроенную идентичность с правом читать `secret/data/myapp/db`. Под может получать значение штатными средствами Kubernetes без SDK Vault. ESO также поддерживает AWS Secrets Manager, Parameter Store, Google Secret Manager, Azure Key Vault и другие провайдеры.

При успешном обновлении `orders/db-secret` получит новое значение. Правила `Periodic`, `OnChange` и `CreatedOnce` задают, как изменения источника доходят до копии. В уже запущенном контейнере переменная окружения сохранит прежнее значение. Для обычного Secret volume обновление файлов происходит с задержкой, для `subPath` его не будет. Приложению нужно перечитать файл и при необходимости заменить соединения. Ограничивайте создание ExternalSecret и выбор доступных хранилищ, а саму копию защищайте по правилам Q10. [ExternalSecret v1](https://external-secrets.io/latest/api/externalsecret/), [провайдер Vault](https://external-secrets.io/latest/provider/hashicorp-vault/), [Secret volume](https://kubernetes.io/docs/concepts/configuration/secret/).

## Q12. Что такое Sealed Secrets (Bitnami)?

```text
SealedSecret orders/db подготовлен для контроллера кластера A в режиме
strict. Среди доступных контроллеру B ключей нет приватного ключа,
соответствующего открытому ключу, которым зашифрован этот файл.
Что произойдёт при переносе файла в B с теми же именем и namespace
или при переименовании объекта в A? Что в штатном случае получит Pod?
```

**Sealed Secrets** позволяет хранить в Git ресурс `SealedSecret`. `kubeseal` шифрует значения открытым ключом из сертификата контроллера, подлинность которого нужно проверить. Контроллер с соответствующим приватным ключом расшифровывает ресурс и создаёт обычный Kubernetes Secret.

В режиме `strict` защищённое значение связано с именем и namespace. Переименование в A нарушает эту привязку. При переносе в B без соответствующего приватного ключа контроллер не расшифрует файл даже с исходными именем и namespace. Если соответствующий ключ доступен, например после восстановления набора ключей из резервной копии, перенос с теми же именем и namespace возможен. В области `namespace-wide` остаётся привязка только к namespace. В области `cluster-wide` имя и namespace могут отличаться. Для обеих областей нужен соответствующий ключ. [Области действия Sealed Secrets](https://github.com/bitnami/sealed-secrets#scopes).

Штатное обновление sealing key добавляет новую пару к набору ключей контроллера. Пока старый приватный ключ доступен, контроллер продолжает расшифровывать ранее запечатанные файлы. Резервная копия набора нужна для восстановления. Пароли и токены на целевых ресурсах меняют отдельно. [Обновление sealing keys](https://github.com/bitnami/sealed-secrets#sealing-key-renewal).

Команды формируют `SealedSecret` из учебного значения. `cluster-a.pem` получен по доверенному каналу.
```bash
printf %s demo-only | kubectl create secret generic db --namespace orders \
  --dry-run=client --from-file=password=/dev/stdin -o yaml | \
  kubeseal --cert cluster-a.pem --format yaml > sealed-secret.yaml
```

В выходном YAML имя `db` и namespace `orders` остаются читаемыми, а `spec.encryptedData.password` содержит шифротекст. Обычный Secret после расшифрования защищают по правилам Q10.

## Q13. Как SOPS помогает хранить зашифрованные секреты в git?

```text
Команда хранит YAML с полем db.password в Git. Имена полей можно видеть
на ревью, значения должны оставаться закрытыми. Для SOPS настроен ключ
age, приватный ключ доступен только процессу развёртывания. Что увидят
участники ревью и как приложение получит значение?
```

**SOPS** для структурированного YAML оставляет имена полей открытыми и по умолчанию шифрует значения. Правила `encrypted_regex` или `unencrypted_regex` могут ограничить набор полей. Проверяйте итог, если секреты присутствуют в нескольких частях файла. SOPS шифрует документ ключом данных, а этот ключ защищает настроенными получателями, например KMS, age или PGP. [SOPS](https://getsops.io/docs/), [настройки SOPS](https://github.com/getsops/sops).

Для файла с вымышленным значением и настроенным правилом в `.sops.yaml`:
```bash
sops encrypt secrets.yaml > secrets.enc.yaml
```

В `secrets.enc.yaml` видно имя `db.password` и значение формата `ENC[AES256_GCM,...]`. Право на расшифровку получают только доверенные исполнители. `sops decrypt` выдаёт открытый текст. В пайплайне передавайте его потребителю без вывода в журналы и без открытых артефактов. SOPS используют через интеграции Flux, Argo CD, Helm или при развёртывании IaC. Обновление ключа шифрования файла само по себе не инвалидирует хранимый пароль.

## Q14. (!) Что такое ротация секретов и как её делают?

```text
БД допускает два одновременно действующих логина с одинаковыми правами.
Сервис хранит пароль в пуле и создаёт новые подключения под нагрузкой.
Утечки не обнаружено. Как сменить учётные данные без простоя и проверить,
что старое значение перестало давать доступ?
```

**Ротация** заменяет учётные данные. Её можно запускать по расписанию или при событии. При плановой смене с двумя логинами сначала создайте новый и выдайте ему минимальные права. Опубликуйте новое значение в менеджере, переведите клиентов и проверьте новые подключения, затем запретите старый логин и обработайте остаточные сессии.

Если ресурс принимает один пароль, смену пароля и переключение клиентов приходится координировать. Возможность переключиться без простоя зависит от поведения сервера, пула, кэшей и повторных подключений. Обновление секрет-хранилища само по себе не переключает работающий пул. При подтверждённой утечке риск сохранения старого доступа может потребовать немедленного отзыва.

AWS Secrets Manager поддерживает интеграции для managed rotation и Lambda. В варианте с Lambda обычно готовят новую версию, меняют пароль на ресурсе, проверяют и продвигают метку текущей версии. Динамическая выдача Vault создаёт отдельные данные с lease и сокращает потребность в ротации общего пароля. [Стратегии ротации AWS](https://docs.aws.amazon.com/secretsmanager/latest/userguide/rotation-strategy.html), [этапы ротации Lambda](https://docs.aws.amazon.com/secretsmanager/latest/userguide/rotate-secrets_lambda-functions.html).

## Q15. Как работают динамические секреты на примере Vault DB engine?

```text
Vault Database Secrets Engine настроен на PostgreSQL 18, роль readonly
выдаёт данные с TTL 1h и задаёт VALID UNTIL на основе срока действия.
Два экземпляра приложения независимо читают database/creds/readonly.
Что они получат и какие гарантии останутся, если Vault потеряет связь
с БД перед истечением lease? Клиенты используют вход по паролю.
```

При каждом чтении динамической роли Vault создаёт отдельный логин и возвращает пароль и lease. Подготовьте настроенное соединение `postgres` на mount `database` и разрешите в его `allowed_roles` роль `readonly`. Для настройки подключения можно передать защищённый JSON через `vault write database/config/postgres @db-config.json`. Укажите плагин `postgresql-database-plugin`, строку подключения с проверкой TLS, данные учётной записи Vault в БД и `allowed_roles`. Права этой учётной записи должны позволять создание и отзыв логинов и выдачу нужного членства. В тестовой БД заранее создайте роль `app_readonly` без LOGIN с доступом только на чтение нужных таблиц.

```bash
vault write database/roles/readonly db_name=postgres \
  creation_statements="CREATE ROLE \"{{name}}\" WITH LOGIN PASSWORD '{{password}}' VALID UNTIL '{{expiration}}'; GRANT app_readonly TO \"{{name}}\";" \
  default_ttl=1h max_ttl=24h

# Только в изолированной среде. Ответы содержат секреты.
vault read database/creds/readonly
vault read database/creds/readonly
```

Ожидаются разные логины и разные lease ID. За длительность отвечает фактический TTL в результате. При достижении срока Vault пытается выполнить отзыв. Если доступ к БД потерян, запись роли может сохраниться. В этом примере `VALID UNTIL` ограничивает новые входы по паролю даже при недоступности Vault. Уже открытые соединения этот атрибут сам не закрывает. Связывайте журналы выдачи с логинами в БД, чтобы различать экземпляры. [Плагин PostgreSQL для Vault](https://developer.hashicorp.com/vault/docs/secrets/databases/postgresql), [сбой отзыва](https://developer.hashicorp.com/vault/tutorials/monitoring/troubleshoot-irrevocable-leases), [PostgreSQL 18 CREATE ROLE](https://www.postgresql.org/docs/18/sql-createrole.html).

## Q16. Что такое отзыв секретов (revocation) и как его делают?

```text
Пароль роли PostgreSQL утёк. Оператор удалил версию из менеджера,
но роль и открытые соединения всё ещё существуют. Новый вход со старым
паролем в изолированной проверке пока проходит. Что требуется для отзыва?
```

**Отзыв** прекращает действие учётных данных. Для статического пароля отключите логин или смените пароль в БД. Затем проверьте, что новые подключения по старым данным отклоняются. Если требуется прекратить уже открытую активность, завершите соответствующие сессии на БД и обновите пул приложения. Удаление из менеджера ограничивает будущую выдачу значения из менеджера, уже распространённые копии сохраняются.

Для динамических данных Vault принимает запрос на отзыв lease. Успех зависит от выполнения действий на ресурсе. При сбое проверьте результат на целевой стороне и доведите отзыв до конца. Для ранее выданных AWS STS сессий прекращение выдачи новых и прекращение старых сессий требуют отдельных действий. У IAM есть механизм отзыва прав активных сессий роли, выданных до заданного времени. [Сбой отзыва Vault](https://developer.hashicorp.com/vault/tutorials/monitoring/troubleshoot-irrevocable-leases), [отзыв сессий IAM](https://docs.aws.amazon.com/IAM/latest/UserGuide/id_roles_use_revoke-sessions.html).

Операции в журналах менеджера и ресурса помогают оценить последствия. Для проверки защиты дополнительно проверяют отказ нового входа и состояние существующих сеансов.

## Q17. (!) Какими способами приложение получает секреты?

```text
Приложение в Pod читает пароль при создании соединения. Оно умеет
перечитывать файл, его код не использует SDK провайдера. После ротации
нужно обновить пароль без пересоздания Pod. Как сравнить SDK, init-контейнер,
sidecar, оператор и переменную окружения с учётом этого требования?
```

1. **SDK.** Приложение обращается к API менеджера под своей идентичностью. Оно само управляет сроком кэша и обработкой ошибок.
2. **Sidecar.** Соседний контейнер читает секрет и пишет его в общий volume. Приложение перечитывает файл и обновляет потребителей значения.
3. **Init-контейнер.** Готовит данные на старте Pod. Для последующего обновления нужен другой механизм.
4. **Оператор.** ESO согласует внешний источник с Kubernetes Secret. Приложение может читать проецируемый файл из обычного Secret volume. Обновление распространяется с задержкой и не переносится в монтирование через `subPath`.
5. **Переменная окружения.** Kubernetes передаёт значение на старте процесса, для обновления нужен новый запуск контейнера. Vault Agent также поддерживает отдельный режим запуска дочернего процесса с шаблонами окружения.

Для условий задачи подходят sidecar или оператор с обновляемым монтированием и перечитыванием. Следите за правами на файл, раздавайте значение только нужным контейнерам и защищайте логи. Переменные окружения могут наследоваться дочерними процессами. [Secret volume](https://kubernetes.io/docs/concepts/configuration/secret/), [Vault Agent process supervisor](https://developer.hashicorp.com/vault/docs/agent-and-proxy/agent/process-supervisor).

Пример прямого чтения в приложении с настроенной AWS-идентичностью. Возвращённое значение передают только потребителю.
```python
import boto3

client = boto3.client("secretsmanager")
response = client.get_secret_value(SecretId="demo/orders/db")
secret = response["SecretString"]
```

## Q18. Что делают Vault Agent и Sidecar Injector?

```text
К Pod приложения добавили аннотации Vault Agent Injector. Injector
работает, Kubernetes auth настроен, роль myapp привязана к ServiceAccount
приложения. Код читает файл, но загружает его только при старте.
Кто добавит контейнеры, кто получит значение и что увидит работающий процесс
после успешной перезаписи файла?
```

**Vault Agent Injector** использует mutating admission webhook и добавляет настроенные init- и sidecar-контейнеры вместе с общим volume. Внедрение зависит от аннотаций и настроек webhook. Agent аутентифицируется в Vault и рендерит секреты в файлы в `/vault/secrets/`. Для продлеваемых lease он выполняет продление, а для непродлеваемых секретов с lease может запросить новое значение до истечения. Кэширование требует настройки. Статический KV Agent периодически перечитывает согласно настройке шаблонизации. [Аннотации Injector](https://developer.hashicorp.com/vault/docs/deploy/kubernetes/injector/annotations), [шаблоны Vault Agent](https://developer.hashicorp.com/vault/docs/agent-and-proxy/agent/template).

Фрагмент метаданных шаблона Pod при KV v2 на `secret`:
```yaml
metadata:
  annotations:
    vault.hashicorp.com/agent-inject: "true"
    vault.hashicorp.com/role: "myapp"
    vault.hashicorp.com/agent-inject-secret-db: "secret/data/myapp/db"
```

Суффикс `db` задаёт имя файла. Для рендера одного поля настройте шаблон с обращением к `.Data.data.password`. Перезапись файла не обновляет значение, загруженное приложением в память при старте. При необходимости настройте перечитывание и обновление пула.

## Q19. Что такое AWS IRSA (IAM Roles for Service Accounts)?

```text
Pod EKS задан с serviceAccountName: orders. У ServiceAccount orders
в namespace apps есть аннотация eks.amazonaws.com/role-arn. IAM OIDC
provider настроен, trust policy ограничена apps/orders, AWS SDK поддерживает
web identity и использует стандартную цепочку без более ранних credentials.
Какие данные использует SDK и кто их выдаёт?
```

**IAM Roles for Service Accounts (IRSA)** связывает ServiceAccount с IAM-ролью. EKS предоставляет Pod проецируемый OIDC-токен и настройки, включая `AWS_ROLE_ARN` и `AWS_WEB_IDENTITY_TOKEN_FILE`. SDK читает токен и обращается к STS через `AssumeRoleWithWebIdentity`. STS возвращает временные AWS-данные, а поддерживаемый SDK обновляет их до истечения. Нужны корректная trust policy для OIDC issuer, subject и audience, а также политика разрешений роли. [IRSA](https://docs.aws.amazon.com/eks/latest/userguide/iam-roles-for-service-accounts.html), [SDK и приоритет источников](https://docs.aws.amazon.com/eks/latest/userguide/iam-roles-for-service-accounts-minimum-sdk.html).

```yaml
apiVersion: v1
kind: ServiceAccount
metadata:
  name: orders
  namespace: apps
  annotations:
    eks.amazonaws.com/role-arn: arn:aws:iam::123456789012:role/demo-orders
```

Одной аннотации мало. Сценарий предполагает использование аккаунта в Pod и рабочую федерацию. Если процесс получает AWS-данные из более раннего источника цепочки, он может использовать их. Ограничивайте доступ к учётным данным узла через IMDS. Временные данные остаются чувствительными до истечения или ограничения сессии. Схожие подходы предоставляют Workload Identity Federation for GKE и Microsoft Entra Workload ID для AKS.

## Q20. (!) Как работать с секретами в GitOps?

```text
GitOps разворачивает один сервис в двух кластерах. По требованиям пароль
нельзя хранить в Git даже зашифрованным. Оба кластера имеют доступ к своим
путям во внешнем хранилище. Приложение ожидает штатный Kubernetes Secret.
Какие данные остаются в Git и какие компоненты доставляют пароль?
```

Git хранит желаемое состояние доставки и ссылки. ESO создаёт обычный Kubernetes Secret из внешнего значения. В манифесте нет открытого значения и его зашифрованной копии. Существующая копия остаётся в кластере, поэтому нужны RBAC и шифрование at rest. [ExternalSecret v1](https://external-secrets.io/latest/api/externalsecret/).

Фрагмент использует `SecretStore` с настроенными доступом и путём монтирования Vault KV v2 `secret`. Разные окружения могут ссылаться на разные SecretStore и пути.
```yaml
apiVersion: external-secrets.io/v1
kind: ExternalSecret
metadata:
  name: db-creds
  namespace: orders
spec:
  secretStoreRef:
    name: vault-backend
    kind: SecretStore
  target:
    name: db-creds
  data:
    - secretKey: password
      remoteRef:
        key: orders/db
        property: password
```

Если политика допускает зашифрованные значения в Git, подходят Sealed Secrets с ключом и областью контроллера или SOPS с ключами расшифрования у доверенного процесса развёртывания. Secrets Store CSI Driver может монтировать значения из внешнего хранилища в файлы. Синхронизация в Kubernetes Secret и автообновление требуют настройки. [Обновление Secrets Store CSI Driver](https://secrets-store-csi-driver.sigs.k8s.io/topics/secret-auto-rotation.html).

## Q21. (!) Какие best practices в управлении секретами?

```text
Сервисы orders и billing работают в dev и prod. Нужна схема, при которой
каждый экземпляр читает только данные своего сервиса и окружения.
Команда должна расследовать выдачу и уметь заменить скомпрометированный
доступ. Какие меры нужны вместе?
```

1. Храните значения централизованно. Разведите идентичности и политики сервисов и окружений. Например, выдавайте `orders-prod` чтение только его пути. Для людей с административным доступом используйте MFA.
2. Выдавайте короткоживущие данные там, где ресурс это поддерживает. Для долгоживущих настройте ротацию и порядок отзыва на стороне ресурса, включая проверку открытых сессий.
3. Шифруйте данные на диске и при передаче. Выбирайте доставку, которая соответствует модели угроз приложения. Минимизируйте число копий и ограничьте доступ к смонтированным файлам.
4. Записывайте события выдачи и использования без значений секретов. Храните журналы отдельно и проверяйте их полноту для операций чтения.
5. Сканируйте Git, артефакты CI и образы. Проверяйте восстановление менеджера и ключей на учебном окружении.

Cloud IAM и workload identity позволяют выдавать временный доступ без распространения статических ключей. Обслуживание менеджера само по себе не заменяет управление правами потребителей. [Рекомендации Google Cloud](https://docs.cloud.google.com/secret-manager/docs/best-practices), [практики Kubernetes](https://kubernetes.io/docs/concepts/security/secrets-good-practices/).

## Q22. (!) Какие типичные ошибки допускают в управлении секретами?

```text
У job CI сработала маскировка в консоли, но после job опубликован архив
с файлами сборки. Одновременно команда хранит резервную копию Vault.
Что проверить в артефактах и какие материалы нужны для восстановления
Vault при выбранном способе unseal?
```

**Ошибки доставки.** Хардкод, открытые `.env`, файлы в слоях образа, логи и артефакты CI создают дополнительные копии. Маскирование консоли не защищает опубликованный архив. Используйте сканеры секретов, например Gitleaks, GitGuardian или TruffleHog, проверяйте артефакты и включайте соответствующий режим контейнерного сканера. SAST-инструменты помогают находить опасные способы работы с данными.

**Ошибки доступа.** Общий API-ключ для разных приложений или окружений затрудняет точечный отзыв. Широкие политики увеличивают последствия утечки. Отсутствие аудита и процедуры отзыва замедляет проверку и прекращение доступа. Историю переписок и резервные копии учитывайте как возможные места хранения.

**Ошибки восстановления.** Для Vault с Shamir unseal нужен установленный порог долей unseal key. При auto-unseal критична доступность настроенного KMS или HSM и соответствующего ключа. Recovery shares дают доступ к отдельным процедурам восстановления и сами не заменяют ключ механизма auto-unseal. Проверяйте восстановление снимка вместе с конфигурацией и доступом к нужному материалу. [Seal и unseal](https://developer.hashicorp.com/vault/docs/concepts/seal).

---

## See also

- [HashiCorp Vault](../devops/vault-interview.md) — main tool
- [Zero Trust](zero-trust-interview.md) — context
- [mTLS](mtls-interview.md) — alternative auth
- [Supply Chain Security](supply-chain-security-interview.md)
- [Application Security](application-security-interview.md) — общая
- [OAuth2](oauth2-interview.md) — token management
- [JWT](jwt-interview.md) — short-lived tokens
- [AWS](../cloud/aws-interview.md) — Secrets Manager, Parameter Store
- [GCP](../cloud/gcp-interview.md) — Secret Manager
- [Azure](../cloud/azure-interview.md) — Key Vault
- [Kubernetes](../devops/kubernetes-interview.md) — Secrets, ESO
- [Микросервисы](../architecture/microservices-interview.md) — context
- [Cloud-native Patterns](../cloud/cloud-native-patterns-interview.md) — context
- [Git](../devops/git-interview.md) — secret scanning

- [Application Security](application-security-interview.md)
- [Authentication and Authorization Patterns](authentication-authorization-patterns-interview.md)
- [JWT](jwt-interview.md)
- [mTLS (Mutual TLS)](mtls-interview.md)
- [OAuth2](oauth2-interview.md)
- [OWASP Top 10](owasp-top10-interview.md)
- [Шпаргалка по управлению секретами](../../security/data/secrets-management.md)
