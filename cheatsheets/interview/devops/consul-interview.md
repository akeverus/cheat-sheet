---
title: "Вопросы на собеседовании: HashiCorp Consul"
description: "HashiCorp Consul: service discovery, KV store, health checks, DNS interface, Consul Connect (service mesh), multi-DC, integration с K8s, alternatives (etcd, Eureka)"
tags:
  - interview
  - devops
  - consul-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "HashiCorp Consul"
  - "Consul interview"
  - "HashiCorp Consul interview"
prerequisites:
  - "[[consul]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `HashiCorp Consul`

HashiCorp Consul объединяет реестр сервисов, проверки здоровья, KV-хранилище и управление service mesh. В примерах используется Consul Community Edition 1.22.x. Версия Helm chart указана отдельно в Q18. Примеры с локальными DNS и HTTP предполагают изолированный стенд и нужные права, если ACL включены.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Consul Documentation](https://developer.hashicorp.com/consul/docs)
- [Consul Tutorials](https://developer.hashicorp.com/consul/tutorials)
- [Consul Architecture](https://developer.hashicorp.com/consul/docs/architecture)
- [Service Mesh by HashiCorp](https://www.consul.io/use-cases/multi-platform-service-mesh)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое Consul?](#q1--что-такое-consul)
- [Q2. (!) Service discovery — что это и зачем нужно?](#q2--service-discovery--что-это-и-зачем-нужно)
- [Q3. Как устроена архитектура Consul (servers, clients, gossip)?](#q3-как-устроена-архитектура-consul-servers-clients-gossip)

**Обнаружение сервисов**
- [Q4. (!) Как зарегистрировать сервис в Consul?](#q4--как-зарегистрировать-сервис-в-consul)
- [Q5. (!) Как работает DNS-интерфейс Consul?](#q5--как-работает-dns-интерфейс-consul)
- [Q6. Как делать запросы через HTTP API?](#q6-как-делать-запросы-через-http-api)
- [Q7. Что такое теги и метаданные сервиса?](#q7-что-такое-теги-и-метаданные-сервиса)

**Проверки здоровья**
- [Q8. (!) Какие бывают типы health checks?](#q8--какие-бывают-типы-health-checks)
- [Q9. Как Consul автоматически убирает нездоровые сервисы?](#q9-как-consul-автоматически-убирает-нездоровые-сервисы)

**KV-хранилище**
- [Q10. (!) Что такое Consul KV?](#q10--что-такое-consul-kv)
- [Q11. Что такое watches и blocking queries?](#q11-что-такое-watches-и-blocking-queries)
- [Q12. Что делает Consul Template?](#q12-что-делает-consul-template)

**Consul Connect (Service Mesh)**
- [Q13. (!) Что такое Consul Connect?](#q13--что-такое-consul-connect)
- [Q14. Как работают sidecar-прокси (Envoy)?](#q14-как-работают-sidecar-прокси-envoy)
- [Q15. Что такое mTLS и intentions в Consul?](#q15-что-такое-mtls-и-intentions-в-consul)

**Несколько дата-центров**
- [Q16. (!) Как Consul поддерживает несколько дата-центров?](#q16--как-consul-поддерживает-несколько-дата-центров)
- [Q17. Что такое WAN federation?](#q17-что-такое-wan-federation)

**Интеграция**
- [Q18. (!) Как разворачивать Consul в Kubernetes (Helm chart)?](#q18--как-разворачивать-consul-в-kubernetes-helm-chart)
- [Q19. Что такое Consul-Terraform-Sync?](#q19-что-такое-consul-terraform-sync)

**Сравнения**
- [Q20. (!) Чем Consul отличается от etcd и ZooKeeper?](#q20--чем-consul-отличается-от-etcd-и-zookeeper)
- [Q21. Consul или встроенный service discovery Kubernetes?](#q21-consul-или-встроенный-service-discovery-kubernetes)
- [Q22. (!) Чем Consul Connect отличается от Istio и Linkerd?](#q22--чем-consul-connect-отличается-от-istio-и-linkerd)

**Production**
- [Q23. (!) Когда стоит выбирать Consul?](#q23--когда-стоит-выбирать-consul)
- [Q24. Какие частые проблемы у Consul в продакшене?](#q24-какие-частые-проблемы-у-consul-в-продакшене)

## Q1. (!) Что такое Consul?

**Consul** объединяет обнаружение сервисов, проверки здоровья, распределённое KV-хранилище и управление сетью сервисов (Consul Connect). Серверы хранят каталог и KV, а клиенты запрашивают данные по DNS или HTTP API. Connect управляет конфигурацией прокси и удостоверениями сервисов.

- **Discovery и health checking.** Сервисы регистрируют свои адреса, порты и проверки. Клиент или балансировщик получает доступные адреса по имени с учётом правил выбранного интерфейса.
- **KV.** Небольшие значения, например таймауты и feature flags, хранятся под ключами. Sessions и операции KV используются для координации.
- **Service mesh.** Прокси на пути трафика устанавливают mTLS и применяют правила связи между сервисами.
- **Несколько дата-центров.** Consul умеет направлять запросы в соседний дата-центр. У каждого ДЦ свой каталог, KV и кворум.

Например, API может регистрироваться через локальный агент, находить очередь по DNS, читать таймаут из KV и ходить к другому сервису через mesh. Эти возможности можно включать независимо. Для эксплуатации всё равно нужны резервное копирование, контроль доступа и мониторинг самого Consul.

## Q2. (!) Service discovery — что это и зачем нужно?

```text
checkout вызывает inventory по стабильному имени.
До выкладки inventory: 10.0.5.3:8080 и 10.0.5.4:8080.
После выкладки: 10.0.5.4:8080 и 10.0.5.7:8080.
Адреса меняются без выкладки checkout. Клиент открывает новые соединения.
```

**Service discovery** даёт клиенту или балансировщику адреса по устойчивому имени. Вместо того чтобы обновлять конфигурацию `checkout` при каждом переезде, инфраструктура обновляет регистрацию `inventory`, а клиент заново запрашивает адреса. После обновления реестра и кэшей он получает `10.0.5.4:8080` и `10.0.5.7:8080`. Проверки здоровья помогают отсеять недоступные инстансы, а кэш, время синхронизации и уже открытые соединения влияют на скорость переключения.

Consul предоставляет готовый каталог с DNS и HTTP API. Kubernetes Services и AWS Cloud Map тоже дают discovery. etcd и ZooKeeper предоставляют примитивы, из которых приложение или инфраструктура могут построить реестр. Eureka специализируется на реестре сервисов.

## Q3. Как устроена архитектура Consul (servers, clients, gossip)?

```mermaid
graph LR
    subgraph DC["Один дата-центр, пять процессов consul agent"]
        S1["s1: server"]
        S2["s2: server"]
        S3["s3: server"]
        C1["c1: client, VM с api"]
        C2["c2: client, VM с worker"]
    end
    App["api: запись конфигурации и HTTP /health"] --- C1
```

В обычном развёртывании на VM агенты делятся на **servers** и **clients**. Серверы реплицируют каталог и KV через Raft. Лидер принимает изменения, а для подтверждения записи нужно большинство голосующих серверов. У группы из трёх или четырёх голосующих допустима потеря одного, из пяти или шести допустима потеря двух. Поэтому для сравнимой отказоустойчивости обычно выбирают три или пять серверов.

Клиентский агент `c1` форвардит запись на серверы и выполняет настроенную проверку локального API. Он хранит локальные регистрации, но не является репликой Raft. **LAN gossip** на базе Serf распространяет сведения о членстве серверов и клиентов в ДЦ, включая подозрения на отказ узла. **WAN gossip** в классической федерации связывает серверы разных ДЦ. Gossip-статус ноды и HTTP-статус приложения отвечают на разные вопросы. [Архитектура control plane](https://developer.hashicorp.com/consul/docs/architecture/control-plane), [Raft и кворум](https://developer.hashicorp.com/consul/docs/concept/consensus)

## Q4. (!) Как зарегистрировать сервис в Consul?

```hcl
# Consul CE 1.22.0. Агент присоединён к ДЦ и связан с серверами.
# У оператора есть права регистрации. У DNS агента есть права чтения.
# Нода имеет статус passing. У my-api один инстанс и одна проверка из файла.
# Первый GET /health вернёт HTTP 429, следующий GET вернёт HTTP 204.
# Запрос my-api.service.consul A идёт прямо в Consul DNS без кэша.
# Сравните выдачу после синхронизации регистрации и каждого из двух статусов.
# У обслуживающего DNS агента задано dns_config.only_passing = true.
service {
  id      = "my-api-1"
  name    = "my-api"
  address = "10.0.5.3"
  port    = 8080
  tags    = ["v1", "prod"]

  check {
    http     = "http://10.0.5.3:8080/health"
    interval = "10s"
    timeout  = "1s"
  }
}
```

На VM сохраните определение как `service.hcl` и передайте его локальному агенту командой `consul services register service.hcl`. Можно также положить определение в каталог конфигурации агента и загрузить его при запуске или через `consul reload`. Для программной регистрации отправьте `PUT /v1/agent/service/register` с JSON-определением и токеном с нужными правами, если ACL включены. `ID` идентифицирует регистрацию у агента, а `Name` используется для поиска всех инстансов сервиса. Порт и адрес регистрации должны быть достижимы потребителем.

Агент принимает определение локально, запускает проверку и синхронизирует данные с каталогом. У HTTP-проверки без явно заданного `status` начальное состояние `critical`. В этом примере ответ HTTP 429 даёт `warning`, а HTTP 204 даёт `passing`. При `only_passing = true` адрес `10.0.5.3` появится в выдаче после того, как в каталоге будут видны регистрация и `passing`. При штатном `only_passing = false` адрес допустим уже после синхронизации `warning`, если проверки ноды остаются `passing`. DNS применяет фильтр к зарегистрированным состояниям и не опрашивает `/health` при lookup. [Проверка HTTP в Consul 1.22.0](https://github.com/hashicorp/consul/blob/v1.22.0/agent/checks/check.go#L476-L486), [DNS-фильтр](https://developer.hashicorp.com/consul/docs/reference/agent/configuration-file/dns#only_passing)

Если проверку приложения не задать, исправность ноды сама по себе ничего не говорит о состоянии процесса API. Для диагностики расхождения сравните локальный `GET /v1/agent/services` с каталогом и состоянием проверок. [Регистрация на VM](https://developer.hashicorp.com/consul/docs/register/service/vm), [Agent Service API](https://developer.hashicorp.com/consul/api-docs/agent/service), [Начальные состояния проверок](https://developer.hashicorp.com/consul/docs/register/health-check/vm)

## Q5. (!) Как работает DNS-интерфейс Consul?

```bash
# Consul CE 1.22.x, зона consul, dns_config.only_passing = false.
# Запросы идут прямо к локальному DNS-агенту с правом чтения.
# Записи синхронизированы. Все проверки нод passing, IP указаны явно.
# my-api: 10.0.5.3:8080 v1 passing, 10.0.5.4:8081 v1 warning,
#         10.0.5.5:8080 v2 critical. Лимит ответа не достигнут.
dig @127.0.0.1 -p 8600 my-api.service.consul A
dig @127.0.0.1 -p 8600 v1.my-api.service.consul SRV
```

Consul обычно принимает DNS-запросы на порту `8600` по UDP и TCP. Запрос `A` возвращает IPv4-адреса `10.0.5.3` и `10.0.5.4`, порядок записей не задан. `AAAA` нужен для IPv6. `SRV` возвращает цели и порты `8080` и `8081` для инстансов с тегом `v1`. Клиент, которому нужен динамический порт, должен уметь читать SRV. Обычный запрос IP сам по себе порт не даёт.

При `dns_config.only_passing = false` DNS исключает `critical`. Если установить `true`, он исключит и `warning`. Для service lookup учитываются и проверки ноды, и проверки сервиса. Критическая проверка ноды исключит все её сервисы. Результат также ограничивают ACL и настройки ответа. Решение в примере предполагает отсутствие изменений между запросами.

При использовании обычного системного резолвера настройте пересылку запросов для зоны `consul` на Consul DNS. При ACL агенту нужен DNS-токен с подходящими разрешениями `service:read` и `node:read`. Выделенный `acl.tokens.dns` позволяет держать права DNS отдельно от токена по умолчанию для HTTP. [Синтаксис DNS](https://developer.hashicorp.com/consul/docs/reference/dns), [Параметры DNS](https://developer.hashicorp.com/consul/docs/reference/agent/configuration-file/dns), [Параметры ACL](https://developer.hashicorp.com/consul/docs/reference/agent/configuration-file/acl)

## Q6. Как делать запросы через HTTP API?

```bash
# Consul CE 1.22.x, локальный HTTP API учебного агента.
# Есть кворум и права чтения всех записей. Проверки нод passing.
# my-api-1: 10.0.5.3:8080 v1 passing, my-api-2: 10.0.5.4:8081 v1 warning,
# my-api-3: 10.0.5.5:8080 v2 passing.
curl -fsS 'http://127.0.0.1:8500/v1/health/service/my-api?passing=true'
curl -fsS --get --data-urlencode 'filter="v1" in Service.Tags' \
  'http://127.0.0.1:8500/v1/health/service/my-api'
```

`GET /v1/health/service/my-api` возвращает массив JSON с полями `Node`, `Service` и `Checks`. Порт и теги находятся в `Service`. Если `Service.Address` пуст, потребитель использует `Node.Address`. `passing=true` оставляет `my-api-1` и `my-api-3`. Фильтр по тегу во втором запросе оставляет `my-api-1` и `my-api-2`, так как сам по себе не требует `passing`. Если нужны оба ограничения, передайте оба параметра. Старый параметр `tag=v1` помечен как deprecated, для нового клиента используйте `filter`.

HTTP API удобен для фильтров, метаданных и диагностики проверок. DNS удобен, когда приложению нужны только адреса или SRV-записи. За пределами учебного стенда используйте настроенный HTTPS API и токен с минимальными правами. [Health API](https://developer.hashicorp.com/consul/api-docs/health), [Токены HTTP API](https://developer.hashicorp.com/consul/api-docs/api-structure)

## Q7. Что такое теги и метаданные сервиса?

```text
Consul CE 1.22.x. Все три инстанса api в одном ДЦ, проверки passing.
api-1  tags=["v1","prod"]     meta={team="platform"}
api-2  tags=["v1","staging"]  meta={team="checkout"}
api-3  tags=["v2","prod"]     meta={team="platform"}
DNS: v1.api.service.consul
HTTP: GET /v1/health/service/api с условием team=platform.
Права чтения и лимиты выдачи позволяют увидеть все совпадения.
```

`tags` содержат строки, например `v1`, `prod` или `replica`. Это удобный признак принадлежности к группе. `meta` содержит пары строковых ключей и значений, например `version = "1.2.3"` или `team = "platform"`. В приведённых данных первый запрос вернёт адреса `api-1` и `api-2`. Для второго передайте `filter=Service.Meta.team == "platform"` с URL-кодированием, тогда совпадут `api-1` и `api-3`. Для тегов в HTTP используется `Service.Tags`. Стандартное имя DNS допускает тег, произвольного фильтра по `Service.Meta` у него нет. Разделение окружений требует отдельных правил доступа и сетевых границ. [DNS lookup](https://developer.hashicorp.com/consul/docs/discover/service/static), [Селекторы Health API](https://developer.hashicorp.com/consul/api-docs/health)

## Q8. (!) Какие бывают типы health checks?

```text
Consul CE 1.22.x. Для api агент может выполнить GET /health.
Для database достаточно установить TCP-соединение на 5432.
gRPC-сервис реализует стандартную проверку grpc.health.v1.Health.
worker недоступен для входящих проверок, но может посылать отметку каждые 10 с.
У api две проверки: одна passing, другая warning. Проверки ноды passing.
Запрос discovery: GET /v1/health/service/api?passing=true.
```

Проверку выбирают по тому, какой сигнал нужен. HTTP оценивает ответ endpoint, TCP проверяет установление соединения, а gRPC использует стандартный health API. При TTL сервис сам обновляет статус проверки. Если отметка не приходит до истечения TTL, проверка становится `critical`. Для `worker` подходит `ttl = "30s"` с обновлением каждые `10s` через `PUT /v1/agent/check/update/:check_id`. Агенту, выполняющему активную TCP-проверку базы, задайте `tcp = "127.0.0.1:5432"`, если база слушает этот порт на той же VM. Для локальной gRPC-проверки на `50051` задайте `grpc = "127.0.0.1:50051"`. Для обеих активных проверок укажите `interval`. Локальный скрипт можно использовать, когда сигнал проще вычислить на узле. Для такого скрипта включите `enable_local_script_checks` и задайте команду через `args` в доверенном локальном файле.

Фрагмент с двумя проверками одного сервиса для VM, где HTTP и TCP доступны на порту `8080`:

```hcl
service {
  name = "api"
  port = 8080
  checks = [
    { http = "http://127.0.0.1:8080/health", interval = "10s", timeout = "1s" },
    { tcp = "127.0.0.1:8080", interval = "10s", timeout = "1s" }
  ]
}
```

`passing` означает успешную проверку, `warning` деградацию и `critical` критическую ошибку. Для `passing=true` все проверки сервиса и его ноды должны быть `passing`. Поэтому `api` с одной проверкой в `warning` не войдёт в ответ. DNS с `only_passing = false` может его вернуть. Для скрипта код завершения 0 соответствует `passing`, 1 соответствует `warning`, остальные коды соответствуют `critical`. [Типы проверок и состояния](https://developer.hashicorp.com/consul/docs/register/health-check/vm), [Поля проверок](https://developer.hashicorp.com/consul/docs/reference/service/health-check)

## Q9. Как Consul автоматически убирает нездоровые сервисы?

```text
Consul CE 1.22.x. Нода жива. Оператор не снимал api-1 с регистрации.
Проверка api-1 перешла в critical, состояние дошло до каталога.
deregister_critical_service_after не задан, DNS-кэш отсутствует.
Сравните api.service.consul, GET /v1/health/service/api?passing=true
и GET /v1/catalog/service/api. У клиента есть права чтения этих данных.
```

Из DNS service lookup и из Health API с `passing=true` инстанс выпадет. В каталоге он останется, поэтому его видно через `/v1/catalog/service/api`. В `/v1/health/service/api` без `passing=true` можно также увидеть сам `critical`. Имя `api.connect.consul` предназначено для поиска mesh endpoints. Оно не является списком всех регистраций.

За удаление отвечают отдельные операции. При плановом снятии регистрации агент удаляет сервис из своего состояния и синхронизирует каталог. Для длительного `critical` можно задать `deregister_critical_service_after` у проверки. В этом случае удаление выполняется агентом после непрерывного пребывания проверки в критическом состоянии и очередного прохода очистки. Минимальный порог составляет минуту, проход очистки выполняется раз в 30 секунд. Потеря узла по gossip и штатный выход узла тоже различаются: при отказе сначала меняется статус членства и проверки ноды.

Обновление выдачи влияет на новые выборы адреса. Переключение открытых соединений и сброс кэша зависят от клиента или балансировщика. [Контракт удаления в Agent Check API](https://developer.hashicorp.com/consul/api-docs/agent/check), [Health API](https://developer.hashicorp.com/consul/api-docs/health), [Поиск mesh endpoints](https://developer.hashicorp.com/consul/docs/discover/service/static#service-mesh-enabled-service-lookups)

## Q10. (!) Что такое Consul KV?

```bash
# Consul CE 1.22.x. Один ДЦ, три голосующих сервера, кворум есть.
# Клиент имеет права на ключ. Запись 30 подтверждена. Других записей нет.
# Отстающий follower всё ещё хранит прежнее значение 20.
curl -fsS 'http://127.0.0.1:8500/v1/kv/my-app/config/timeout?raw&consistent'
curl -fsS 'http://127.0.0.1:8500/v1/kv/my-app/config/timeout?raw&stale'
```

**Consul KV** хранит небольшие значения под строковыми ключами. Символ `/` организует соглашение о префиксах. Например, `consul kv put my-app/config/timeout 30` записывает настройку, `consul kv get -keys my-app/` перечисляет ближайшие ключи и префиксы под `my-app/`, а `consul kv delete my-app/config/timeout` удаляет один ключ. Для флага подходит `consul kv put my-app/feature-flags/dark-mode true`. Каталог и KV отдельных ДЦ независимы. Sessions и операции `acquire`/`release` позволяют координировать выбор лидера. Блокировки кооперативные. Клиент с правом записи может выполнить обычный PUT без `acquire`. При истечении сессии `Behavior = release` освобождает блокировку с сохранением записи, а `Behavior = delete` удаляет запись. Если устаревший владелец может продолжить работу, прикладной ресурс должен сам проверять, что запрос исходит от текущего владельца. [Sessions и KV](https://developer.hashicorp.com/consul/docs/automate/session#k-v-integration)

Записи подтверждаются через Raft. Чтение `consistent` дополнительно проверяет лидерство через кворум и в этом сценарии вернёт `30`, если запрос завершится успешно. Чтение `stale` может обслужить отстающий сервер и вернуть `20`. Режим `default` читает через считающий себя лидером сервер. При смене лидера есть окно устаревшего результата. Поэтому режим чтения важен даже при одном и том же API. [KV API](https://developer.hashicorp.com/consul/api-docs/kv), [Режимы согласованности](https://developer.hashicorp.com/consul/api-docs/features/consistency)

## Q11. Что такое watches и blocking queries?

```bash
# Consul CE 1.22.x. Предыдущий GET вернул значение и X-Consul-Index: 42.
# Тот же ключ, тот же ДЦ, сеть исправна. Ключ может остаться прежним
# либо измениться до конца ожидания.
curl -sS -i 'http://127.0.0.1:8500/v1/kv/my-app/config/timeout?wait=5m&index=42'
```

**Blocking query** реализует long polling. Клиент передаёт индекс предыдущего ответа. Для этого API берите `X-Consul-Index` из заголовка и используйте для того же запроса. Consul может удерживать запрос, пока результат не станет доступен с более новым индексом или пока не закончится ожидание. Возврат сам по себе не доказывает, что значение поменялось. При таймауте ответ может содержать тот же индекс и значение. К `wait` сервер добавляет небольшой разброс. Следующий запрос использует индекс после обработки ответа.

У одиночного GET отсутствующий ключ даёт HTTP 404, например после удаления настройки. При 200 обработайте значение, при 404 примените заранее заданное поведение для отсутствующей настройки. В обоих случаях прочитайте `X-Consul-Index` из заголовков и проверьте его перед следующим ожиданием. Показанный `curl -i` выводит строку статуса и заголовки для обоих ответов. С флагом `-f` curl завершил бы запрос с 404 ненулевым кодом. Сетевой сбой, отказ ACL и ошибки сервера требуют отдельной обработки. [Чтение одиночного ключа](https://developer.hashicorp.com/consul/api-docs/kv#read-key)

У клиента нужен HTTP-таймаут с запасом на ожидание сервера. Если индекс пошёл назад, например после восстановления snapshot, сбросьте индекс следующего запроса в `0`. Для повторного ожидания без сброса используйте положительный индекс. При ошибках и частых обновлениях ограничивайте частоту запросов. Watch оборачивает наблюдение за поддерживаемыми данными и передаёт результат обработчику, например через `consul watch`. Consul Template использует механизм наблюдения для своих зависимостей. [Блокирующие запросы](https://developer.hashicorp.com/consul/api-docs/features/blocking), [Команда watch](https://developer.hashicorp.com/consul/commands/watch)

## Q12. Что делает Consul Template?

```text
Nginx читает upstream из локального /etc/nginx/conf.d/my-api.conf.
В Consul доступен my-api на 10.0.5.3:8080, затем добавляется 10.0.5.4:8080.
Оба инстанса проходят проверки. Приложение Nginx не читает Consul API.
Также возможна смена метаданных без изменения адресов и портов.
```

**Consul Template** читает каталог и KV, отслеживает зависимости шаблона и рендерит локальный файл. В примере он добавит в upstream директиву `server` для адреса `10.0.5.4:8080`. Если изменилось поле, которое шаблон не использует, и итоговый текст совпал, команда применения не выполняется.

```hcl
template {
  source      = "/etc/consul-template/my-api.conf.tpl"
  destination = "/etc/nginx/conf.d/my-api.conf"
  exec {
    command = ["sh", "-c", "nginx -t && nginx -s reload"]
  }
}
```

```text
upstream my_api {
{{- range service "my-api"}}
    server {{.Address}}:{{.Port}};
{{- end}}
}
```

После записи отличающегося файла команда проверяет конфигурацию и только при успехе посылает Nginx сигнал перезагрузки. Нужны права на файл и на применение конфигурации. Если список может опустеть, определите для него отдельное поведение, например сохранение последней рабочей конфигурации или заранее заданный резервный upstream. Проверка `nginx -t` защищает работающий процесс от применения некорректного файла, но сам файл уже записан. [Параметры шаблона и exec](https://developer.hashicorp.com/consul/docs/reference/consul-template/configuration), [Режимы Consul Template](https://developer.hashicorp.com/consul/docs/automate/consul-template/mode)

## Q13. (!) Что такое Consul Connect?

```text
Consul CE 1.22.x. api и billing зарегистрированы в одном ДЦ.
У обоих запущены Envoy и настроен путь трафика через прокси.
Сертификаты действительны. Связь api → billing разрешена.
В коде api и billing TLS для этого вызова не настраивали.
```

**Consul Connect** добавляет service mesh к реестру Consul. Consul выдаёт идентичности рабочим нагрузкам, управляет их сертификатами и передаёт конфигурацию прокси. Приложение вызывает локальный прокси, локальный Envoy устанавливает mTLS до Envoy получателя, а тот проверяет разрешение и передаёт запрос в `billing`. Шифрование между прокси применимо к трафику, который действительно идёт этим путём. Локальные участки между приложением и его прокси имеют собственные условия защиты.

Для HTTP-сервисов с заданным протоколом Envoy может применять L7-маршруты, повторные попытки и разделение трафика по версиям. Прокси видит измерения проходящего трафика. Для сквозной трассировки нужны соответствующая конфигурация и распространение контекста. На VM и Kubernetes используется одна модель идентичности сервиса, а регистрация, запуск прокси и перенаправление трафика настраиваются по-разному. [Service mesh и его архитектура](https://developer.hashicorp.com/consul/docs/architecture), [Envoy в Consul](https://developer.hashicorp.com/consul/docs/reference/proxy/envoy)

## Q14. Как работают sidecar-прокси (Envoy)?

```hcl
# Consul CE 1.22.x на VM, явный upstream, перенаправления iptables нет.
# Оба Envoy запущены. Сертификаты действительны, связь api → database разрешена.
# У database зарегистрирован свой healthy sidecar. Backend слушает 5432.
service {
  name = "api"
  port = 8080
  connect {
    sidecar_service {
      proxy {
        upstreams = [
          {
            destination_name  = "database"
            local_bind_address = "127.0.0.1"
            local_bind_port   = 15432
          }
        ]
      }
    }
  }
}
```

Приложение `api` открывает соединение к `127.0.0.1:15432`. Этот локальный порт слушает его Envoy. Прокси выбирает доступный mesh endpoint `database`, устанавливает mTLS до прокси получателя, и тот передаёт трафик базе на порту `5432`. Разные номера портов подчёркивают, что `local_bind_port` задаёт локальную точку входа, а порт приложения базы относится к её регистрации.

`sidecar_service` описывает регистрацию прокси. На VM Envoy нужно запустить отдельно, например через `consul connect envoy -sidecar-for api`, если ID родительской регистрации `api`. При явных upstream приложение должно подключаться к локальному listener. В прозрачном режиме сетевые правила перенаправляют подходящий трафик автоматически. Перехват и область защиты зависят от конфигурации. Каждый прокси требует ресурсов и добавляет сетевой этап, поэтому проверьте его вклад в задержку на своей нагрузке. [Команда запуска Envoy](https://developer.hashicorp.com/consul/commands/connect/envoy), [Параметры Envoy](https://developer.hashicorp.com/consul/docs/reference/proxy/envoy)

## Q15. Что такое mTLS и intentions в Consul?

```text
Consul CE 1.22.0, один ДЦ. Оба новых TCP-соединения идут через Envoy.
Upstream настроены, сеть работает, приложения назначения слушают свои порты.
web, api и database предъявляют действительные сервисные сертификаты.
acl.default_policy = "deny", default_intention_policy нигде не задана.
Принимающие Envoy уже применили текущую конфигурацию.
Единственная совпадающая L4 intention для web → api имеет действие allow.
Для web → database совпадающих intentions нет.
```

**mTLS** проверяет подлинность обеих сторон и шифрует соединение между прокси. Удостоверение привязано к идентичности сервиса, поэтому смена его IP сама по себе не требует менять правила доступа. Consul выпускает и ротирует leaf-сертификаты. CA может быть встроенной или использовать Vault PKI. **Intentions** задают авторизацию соединений по идентичности, а для поддерживаемых L7-протоколов допускают правила по свойствам запроса.

Обе пары прокси могут пройти проверку сертификатов. Принимающий Envoy разрешает `web → api` по явному правилу. Для `database` совпадения нет, поэтому применяется политика intentions по умолчанию. В Consul 1.22.0 явно заданная `default_intention_policy` имеет приоритет. В этом примере она отсутствует, и по умолчанию наследуется `deny` из ACL. Поэтому `web → database` отклоняется на проверке авторизации. Если изменить только `default_intention_policy` на `allow` и дождаться применения конфигурации, оба новых соединения будут разрешены. [Вычисление политики в Consul 1.22.0](https://github.com/hashicorp/consul/blob/v1.22.0/agent/agent.go#L735-L765), [RBAC-фильтр принимающего Envoy](https://github.com/hashicorp/consul/blob/v1.22.0/agent/xds/listeners.go#L948-L967)

Правило для `api` задаёт такая запись `service-intentions`.

```hcl
Kind = "service-intentions"
Name = "api"
Sources = [
  {
    Name   = "web"
    Action = "allow"
  }
]
```

Запись применяет оператор с правами на изменение правил назначения. Политики с wildcard тоже поддерживаются, а при пересечении Consul выбирает совпадение по приоритету. ACL для API, mesh intentions и сетевые ограничения выполняют разные задачи. В частности, ограничьте прямую достижимость портов приложений, если ожидаете, что все запросы проходят через проверяющий прокси. [Порядок и поведение intentions](https://developer.hashicorp.com/consul/docs/secure-mesh/intention), [Конфигурация service-intentions](https://developer.hashicorp.com/consul/docs/reference/config-entry/service-intentions)

## Q16. (!) Как Consul поддерживает несколько дата-центров?

```bash
# Consul CE 1.22.x. Агент на 127.0.0.1 находится в eu-west.
# Классическая WAN federation с us-east-1. В обоих ДЦ есть лидеры.
# my-api зарегистрирован только в us-east-1, проверки passing.
# WAN gossip и RPC работают, ACL разрешают чтение, кэша нет.
dig @127.0.0.1 -p 8600 my-api.service.consul A
dig @127.0.0.1 -p 8600 my-api.service.us-east-1.consul A
```

В каждом дата-центре Consul свой набор серверов, Raft и LAN gossip. В WAN federation локальные серверы знают серверы других дата-центров и пересылают им RPC для удалённых запросов. Первое имя ищется в `eu-west` и не даёт адреса `my-api`. Второе задаёт `us-east-1` и позволяет получить оттуда адреса. HTTP-эквивалент явного выбора ДЦ передаёт `dc=us-east-1` в соответствующий endpoint.

Локальный lookup обычно обращается к локальному каталогу. Для автоматического выбора другого ДЦ понадобится отдельная конфигурация, например prepared query с failover. Получение адреса не открывает сетевой маршрут к сервису. Для вызова из другого региона нужна связность data plane, напрямую или через настроенные шлюзы. [Архитектура федерации](https://developer.hashicorp.com/consul/docs/architecture/control-plane), [DNS lookup](https://developer.hashicorp.com/consul/docs/discover/service/static)

## Q17. Что такое WAN federation?

```hcl
# Consul CE 1.22.x. Фрагмент настройки сервера в dc1.
# dc1 и dc2 имеют собственные группы из трёх голосующих серверов.
# WAN gossip и RPC между серверами разрешены и доступны.
# ACL для федерации настроены, у оператора есть права чтения и записи.
# В dc1 записали settings/theme=dark. В dc2 этот ключ не создавали.
retry_join_wan = ["consul-dc2.example.com"]
```

**WAN federation** связывает дата-центры через WAN gossip серверов. `retry_join_wan` задаёт адреса для присоединения к WAN pool. Серверы узнают членство через gossip, а запросы к удалённым данным пересылают через межсерверный RPC. Если связь между ДЦ оборвётся, обычный remote lookup не сможет получить свежие данные из `dc2`. Для локальных операций всё ещё важны свой кворум и доступность зависимостей. В архитектуре с ACL и mesh отдельные операции могут зависеть от primary DC.

Каталоги доступны через запросы к целевому ДЦ. Они не сливаются в общий каталог. Чтение `settings/theme` именно в `dc2` не найдёт ключ, записанный только в `dc1`. В Consul есть репликация отдельных ACL-данных из primary DC, включая политики и роли. Токены требуют соответствующей настройки, включая `enable_token_replication` и права токена репликации. Если приложению нужна копия KV, для неё требуется отдельный процесс. При cluster peering действует модель экспорта сервисов между кластерами, отдельная от WAN federation. [Порядок федерации на VM](https://developer.hashicorp.com/consul/docs/east-west/wan-federation/vms), [Параметры репликации ACL](https://developer.hashicorp.com/consul/docs/reference/agent/configuration-file/acl)

## Q18. (!) Как разворачивать Consul в Kubernetes (Helm chart)?

```yaml
# Consul CE 1.22.0, consul-k8s Helm chart 1.9.0, Kubernetes 1.34.
# Новый тестовый кластер, injector готов. Namespace разрешён для инъекции.
# В метаданных шаблона Pod есть consul.hashicorp.com/connect-inject: "true".
# Kubernetes Service api выбирает Pod по labels.
# ServiceAccount этого Pod также называется api.
global:
  name: consul
server:
  enabled: true
  replicas: 3
connectInject:
  enabled: true
  default: false
syncCatalog:
  enabled: false
```

Для Kubernetes есть официальный Helm chart. После добавления репозитория `helm repo add hashicorp https://helm.releases.hashicorp.com` установку примера можно выполнить командой `helm install consul hashicorp/consul --version 1.9.0 -f values.yaml`. Эти values описывают лабораторный пример. Для рабочего кластера отдельно задайте хранение данных, распределение серверов, ACL и TLS.

Серверы Consul запускаются как StatefulSet. Mutating admission webhook при создании аннотированного Pod добавляет sidecar `consul-dataplane` со встроенным Envoy. При `connectInject.default: false` без разрешающей аннотации под по умолчанию не подключится. В consul-k8s начиная с 1.0 схема mesh на Kubernetes использует Consul Dataplane вместо клиентского агента на каждом узле. `syncCatalog` управляет отдельной синхронизацией Kubernetes Services и каталога Consul. В примере синхронизация выключена. Инъекция и регистрация mesh workloads через Kubernetes-интеграцию работают отдельно. При включённых ACL имя регистрации сервиса должно совпадать с именем ServiceAccount пода.

Наличие sidecar в Pod само по себе не подключает внешние VM. Для смешанной среды настройте регистрацию VM, доступ к control plane и связность между нагрузками с учётом topology и ACL. [Матрица версий](https://developer.hashicorp.com/consul/docs/upgrade/k8s/compatibility), [Values chart 1.9.0](https://github.com/hashicorp/consul-k8s/blob/v1.9.0/charts/consul/values.yaml), [Consul Dataplane](https://developer.hashicorp.com/consul/docs/architecture/control-plane/dataplane), [Инъекция sidecar](https://developer.hashicorp.com/consul/docs/connect/k8s)

## Q19. Что такое Consul-Terraform-Sync?

```text
Для трёх инстансов web уже есть три target в балансировщике.
Эти регистрации и их идентификаторы target сохраняются.
Появились ещё два инстанса. Оба проходят фильтры задачи и модуля,
у каждого свой новый идентификатор target по правилам модуля.
У команды есть права на target group. Изменения нужно объединять в серии.
```

**Consul-Terraform-Sync (CTS)** автоматизирует применение Terraform при изменении наблюдаемых данных Consul. Это пример Network Infrastructure Automation (NIA). В задаче CTS для `web` можно задать следующий фрагмент.

```hcl
condition "services" {
  names               = ["web"]
  use_as_module_input = true
}
```

Условие следит за сервисом `web` и передаёт вход модулю в переменной `services`. Например, модуль для учебной target group сопоставляет каждому выбранному инстансу отдельный target по устойчивому идентификатору. После успешного применения три прежние записи сохраняются и добавляются две новые. Один лишь рост каталога с трёх до пяти не определяет число добавлений. Если при таком росте один из прежних инстансов заменён, подходящий модуль может удалить один target и создать три. Аналогично можно поддерживать настройки DNS или сетевого устройства через подходящие провайдеры.

Некоторые изменения статуса или свойств сервиса могут вызывать повторные запуски. `buffer_period` группирует близкие события. Стоит учитывать время применения Terraform, доступность провайдеров и правила модуля, например включение только `passing`-инстансов. Для трафика, где переключение должно происходить быстрее запуска Terraform, сохраняйте проверки здоровья у самого балансировщика. [Задачи и условия CTS](https://developer.hashicorp.com/consul/docs/reference/cts)

## Q20. (!) Чем Consul отличается от etcd и ZooKeeper?

```text
Команда A ищет реестр с DNS и проверками состояния для сервисов на VM.
Команде B нужно KV для хранения состояния Kubernetes control plane.
Команда C сопровождает систему с иерархическими znodes и сессиями.
Сравните Consul, etcd и ZooKeeper по готовым возможностям и ролям.
```

| Критерий | Consul | etcd | ZooKeeper |
|-----------|--------|------|-----------|
| Основной интерфейс | Каталог, health API, DNS и KV | KV, транзакции, leases и watch | Иерархические znodes, сессии и watches |
| Репликация | Raft | Raft | ZAB |
| Обнаружение сервисов | Каталог, health checks и DNS встроены | Реестр строят поверх KV и leases | Реестр строят, например, на ephemeral znodes |
| Service mesh | Consul Connect с прокси | Отдельный компонент | Отдельный компонент |
| Типичный пример | Реестр для VM и Kubernetes | Хранение состояния Kubernetes | Координация в системах, использующих API ZooKeeper |

Для требований A подходит Consul. Kubernetes использует etcd в роли B. Для C контрактом являются znodes и сессии ZooKeeper. В старых схемах Kafka ZooKeeper хранил метаданные и участвовал в координации. Kafka 4.0 убрала этот режим и работает на KRaft. Multi-DC в Consul означает федерацию со своим Raft в каждом ДЦ. Это отличается от растянутой через регионы группы реплик единого хранилища. [etcd API](https://etcd.io/docs/v3.6/learning/api_guarantees/), [ZooKeeper Programmer’s Guide](https://zookeeper.apache.org/doc/r3.9.4/zookeeperProgrammers.html), [Kafka 4.0](https://kafka.apache.org/blog/2025/03/18/apache-kafka-4.0.0-release-announcement/)

## Q21. Consul или встроенный service discovery Kubernetes?

```text
A: один Kubernetes 1.34, все потребители и поставщики внутри кластера.
Нужно стабильное внутрикластерное имя. Mesh пока не требуется.
B: Kubernetes и VM в двух ДЦ. Адреса инстансов меняются.
Нужны общий реестр и health-aware DNS для клиентов обеих сред.
К Kubernetes подключён только штатный cluster DNS, каталог VM отдельно.
```

Для A достаточно Kubernetes Service и DNS кластера. Обычный Service получает стабильное DNS-имя с адресом `ClusterIP`, а headless Service может публиковать адреса endpoint напрямую. Обновление набора backend связано с контроллерами Kubernetes и состоянием EndpointSlice.

Для B Consul может стать общим реестром, если обе среды регистрируют сервисы, DNS перенаправляет запросы в нужную зону, а клиенты могут достигать полученные адреса. Kubernetes позволяет отдельно настроить внешние имена, EndpointSlice и межкластерные расширения. Сам штатный cluster DNS не обнаруживает VM и сервисы соседнего кластера автоматически. Дополнительный реестр оправдан, если его эксплуатационная стоимость ниже стоимости интеграций и сопровождения раздельных каталогов. [Kubernetes DNS для Service](https://kubernetes.io/docs/concepts/services-networking/dns-pod-service/), [Consul в Kubernetes](https://developer.hashicorp.com/consul/docs/k8s)

## Q22. (!) Чем Consul Connect отличается от Istio и Linkerd?

```text
Сравниваются Consul CE 1.22.x, Istio в sidecar-режиме и Linkerd 2.20.
Площадка A: VM и Kubernetes, уже есть Consul discovery.
Площадка B: Kubernetes, нужны правила HTTP-маршрутизации.
Площадка C: Kubernetes, обязательны mTLS и оценка затрат по своим замерам.
Нужно сравнить поддержку платформ, data plane и критерии выбора.
```

| Критерий | Consul Connect | Istio | Linkerd |
|-----------|---------------|-------|---------|
| Типовое размещение | VM и Kubernetes | Kubernetes с возможностью подключить VM к mesh | Kubernetes |
| Прокси в рассматриваемом режиме | Envoy | Envoy | `linkerd2-proxy` на Rust |
| Что проверить в проекте | Регистрацию сервисов, связность, настройку прокси и федерации | Требуемые L7-политики, способ подключения VM и выбранный режим data plane | Нужные функции маршрутизации, ресурсы прокси и межкластерную схему |

У площадки A есть практический аргумент за Consul: уже настроен discovery и предстоит подключить две среды. Istio тоже поддерживает VM, поэтому сравните требования к control plane и подключению VM. Для B Istio подходит как кандидат из-за возможностей HTTP-маршрутизации. Для C Linkerd также подходит как кандидат: его data plane использует специализированный прокси с mTLS. Linkerd поддерживает межкластерные связи, а у Istio есть режимы помимо sidecar. Сравнивать задержку и стоимость нужно на одинаковых нагрузках и политиках, с измерениями p95/p99 и потребления ресурсов. [Envoy в Consul](https://developer.hashicorp.com/consul/docs/reference/proxy/envoy), [Подключение VM к Istio](https://istio.io/latest/docs/setup/install/virtual-machine/), [Linkerd architecture](https://linkerd.io/docs/reference/architecture/), [Linkerd multicluster](https://linkerd.io/docs/features/multicluster/)

См. также [Istio](istio-service-mesh-interview.md) и [Linkerd](linkerd-interview.md).

## Q23. (!) Когда стоит выбирать Consul?

```text
Есть VM на своей площадке и Kubernetes в облаке, два дата-центра.
Нужны health-aware DNS и общий реестр. У приложений разные циклы релиза.
Есть закрытая маршрутизация между площадками и команда для эксплуатации.
Mesh можно добавлять позже. Секреты уже хранятся отдельно.
```

Consul подходит, если несколько сред действительно нуждаются в одном интерфейсе обнаружения сервисов и команда готова обслуживать серверный кластер. В приведённом случае можно начать с discovery для VM и Kubernetes, а Connect подключить отдельно по мере появления требований mTLS и intentions. Существующая интеграция с Terraform, Nomad или Vault может снизить стоимость внедрения, если поддерживаемые версии подходят. Vault или другой менеджер секретов продолжает отвечать за секреты. KV Consul годится для обычных небольших настроек и координации.

Для одного кластера Kubernetes с базовым DNS обычно достаточно Service. Перед выбором Consul оцените стоимость кворума на каждой площадке, распространения DNS, защиты RPC/API, обновления агентов и восстановления из snapshot. Для выбора mesh оцените нужные L4/L7-функции и измерьте стоимость на типовой нагрузке. Совпадение вендора или обещания скорости сами по себе решение не определяют.

## Q24. Какие частые проблемы у Consul в продакшене?

```text
Consul CE 1.22.x. В одном ДЦ 3 голосующих сервера, состав Raft неизменен.
A: при разделении сети 2 сервера видят друг друга, третий изолирован.
B: позже остался 1 доступный сервер, лидера нет. Сервер уже держит копию KV.
Клиент может обратиться к доступным серверам. У него действующий токен.
Сравните запись KV и чтения consistent / stale.
В B реплика также хранит регистрацию my-api со статусами passing.
Для my-api.service.consul A есть права чтения, кэша нет.
DNS агента использует allow_stale = true и штатный max_stale = "87600h".
У реплики LastContact меньше max_stale.
```

Для записи нужны лидер и большинство голосующих. При трёх серверах это **два**. В сценарии A пара может выбрать лидера и продолжить подтверждать запись после выборов. Изолированный сервер не может подтвердить собственные записи. Разделение само по себе не создаёт две стороны с подтверждёнными записями. В сценарии B запись и гарантированно свежее чтение `consistent` не обслуживаются. Доступный сервер может ответить на чтение KV с `stale`. DNS также может ответить по локальному каталогу реплики и вернуть уже устаревший адрес. Если сервер превышает порог `max_stale`, DNS повторяет чтение без разрешения на устаревший ответ. Без лидера такой lookup может завершиться ошибкой, даже когда отдельное HTTP-чтение KV с `stale` всё ещё возможно. [Кворум Raft](https://developer.hashicorp.com/consul/docs/concept/consensus), [Режимы чтения](https://developer.hashicorp.com/consul/api-docs/features/consistency), [DNS allow_stale](https://developer.hashicorp.com/consul/docs/reference/agent/configuration-file/dns)

Диагностику полезно начать с наблюдаемого сбоя:

- **Запись и выборы лидера.** Сверьте состав голосующих через `consul operator raft list-peers`, если команда доступна, и состояние серверов по журналам и метрикам. Списки `consul members` и `consul members -wan` показывают членство gossip. WAN может флапать при стабильном локальном Raft.
- **Устаревший DNS.** Сравните прямой ответ агента, ответ системного резолвера и актуальное здоровье через HTTP. Проверьте TTL, режим чтения и переиспользование соединений клиентом.
- **Неполная выдача и отказы между сервисами.** Для API и DNS сравните области прав ACL. Для трафика через mesh отдельно проверьте идентичность сертификата, путь через прокси и правило назначения, включая настроенный default deny.
- **Рост нагрузки.** Следите за размером каталога и KV, потреблением памяти, задержкой записи Raft и состоянием gossip. Это помогает отличить перегрузку от проблем маршрутизации.
- **Восстановление и смена версии.** Регулярно делайте `consul snapshot save` со штатными правами, защищайте снимки как чувствительные данные и проверяйте восстановление в отдельной среде. При обновлении сверяйте лицензию релиза и совместимость серверов, агентов и прокси. [Снимки Consul](https://developer.hashicorp.com/consul/commands/snapshot/save), [Лицензия Consul 1.22.0](https://github.com/hashicorp/consul/blob/v1.22.0/LICENSE)

---

## See also

- [HashiCorp Vault](vault-interview.md) — тот же вендор, интеграция
- [Istio](istio-service-mesh-interview.md) — альтернативный service mesh
- [Linkerd](linkerd-interview.md) — альтернативный service mesh
- [Ansible](ansible-interview.md) — управление конфигурацией
- [Kubernetes](kubernetes-interview.md) — встроенный discovery
- [Микросервисы](../architecture/microservices-interview.md) — контекст service discovery
- [Cloud-native Patterns](../cloud/cloud-native-patterns-interview.md) — контекст
- [Распределённые системы](../architecture/distributed-systems-interview.md) — Raft, gossip
- [Networking](../architecture/networking-interview.md) — контекст
- [Application Security](../security/application-security-interview.md) — mTLS, ACL
- [Zero Trust](../security/zero-trust-interview.md) — Connect реализует zero-trust
- [Load Balancing](../architecture/load-balancing-interview.md) — интеграция Consul + балансировщик

- [Ansible](ansible-interview.md)
- [ArgoCD и GitOps](argocd-interview.md)
- [Docker](docker-interview.md)
- [Git](git-interview.md)
- [Gradle и Maven](gradle-maven-interview.md)
- [Helm](helm-interview.md)
- [Шпаргалка: Consul](../../platform/infrastructure-tools/consul.md) — теория
