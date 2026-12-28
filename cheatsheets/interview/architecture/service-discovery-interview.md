---
title: "Вопросы на собеседовании: Service Discovery"
description: "Service discovery в микросервисах: Consul, Eureka, etcd, ZooKeeper, Kubernetes DNS; client-side vs server-side; CAP trade-offs."
tags:
  - interview
  - architecture
  - service-discovery
type: "interview"
difficulty: "intermediate"
aliases:
  - "Service Discovery interview"
  - "Service Discovery собеседование"
  - "Consul Eureka etcd"
  - "Сервис-дискавери"
updated: "2026-05-21"
---

# Вопросы на собеседовании: `Service Discovery`

`Service Discovery` — механизм, через который микросервисы находят друг друга в сети с **динамическими IP и портами**. В монолите вызов — это локальный method call; в микросервисах за каждым вызовом стоит вопрос: «где сейчас находится `payments-service` и какой из его инстансов жив?». На собеседованиях по архитектуре ожидают понимание двух моделей (client-side / server-side), сравнения registries (`Consul`, `Eureka`, `etcd`, `ZooKeeper`, Kubernetes DNS), CAP-компромиссов и того, как health-checks и cache защищают от каскадных отказов.

## Полезные ссылки

### Официальная документация

- [HashiCorp Consul Documentation](https://developer.hashicorp.com/consul/docs) — Consul agents, gossip, KV.
- [Netflix Eureka Wiki](https://github.com/Netflix/eureka/wiki) — AP-режим, self-preservation.
- [etcd Documentation](https://etcd.io/docs/) — Raft, watch API, leases.
- [Apache ZooKeeper Documentation](https://zookeeper.apache.org/doc/current/) — ZAB, ephemeral znodes.
- [Kubernetes Service](https://kubernetes.io/docs/concepts/services-networking/service/) — Service, Endpoints, EndpointSlices.
- [CoreDNS Documentation](https://coredns.io/manual/toc/) — DNS в Kubernetes.
- [Spring Cloud DiscoveryClient](https://docs.spring.io/spring-cloud-commons/reference/spring-cloud-commons/common-abstractions.html) — абстракция.
- [Istio Service Discovery](https://istio.io/latest/docs/concepts/traffic-management/#service-discovery-and-load-balancing) — Pilot/istiod + xDS.

### Книги и статьи

- Sam Newman, *Building Microservices* (2nd ed.) — глава Service Discovery.
- Chris Richardson, *Microservices Patterns* — шаблоны Client-side / Server-side Discovery.
- [Netflix Tech Blog: Eureka 2.0](https://netflixtechblog.com/netflix-shares-cloud-load-balancing-and-failover-tool-eureka-c10647ef95e5)
- [microservices.io: Service Discovery](https://microservices.io/patterns/service-registry.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**

- [Q1. (!) Что такое service discovery и зачем он нужен?](#q1--что-такое-service-discovery-и-зачем-он-нужен)
- [Q2. (!) Service registry: что внутри?](#q2--service-registry-что-внутри)
- [Q3. Кто регистрирует инстанс: self-registration или third-party registration?](#q3-кто-регистрирует-инстанс-self-registration-или-third-party-registration)
- [Q4. (!) Типы health checks: TTL, HTTP, TCP, gRPC](#q4--типы-health-checks-ttl-http-tcp-grpc)
- [Q5. Heartbeat, TTL и eviction policy](#q5-heartbeat-ttl-и-eviction-policy)

**Client-side vs Server-side**

- [Q6. (!) Client-side discovery — модель и поток вызова](#q6--client-side-discovery--модель-и-поток-вызова)
- [Q7. (!) Server-side discovery — модель и поток вызова](#q7--server-side-discovery--модель-и-поток-вызова)
- [Q8. (!) Плюсы и минусы: client-side vs server-side](#q8--плюсы-и-минусы-client-side-vs-server-side)
- [Q9. Кеш реестра на клиенте: устаревшие записи и разрыв сети](#q9-кеш-реестра-на-клиенте-устаревшие-записи-и-разрыв-сети)

**Consul**

- [Q10. (!) Архитектура Consul: client / server agents, gossip](#q10--архитектура-consul-client--server-agents-gossip)
- [Q11. Consul: регистрация сервиса и health-check](#q11-consul-регистрация-сервиса-и-health-check)
- [Q12. DNS-интерфейс Consul и HTTP API](#q12-dns-интерфейс-consul-и-http-api)
- [Q13. Дополнительные возможности Consul: KV, multi-datacenter, ACL](#q13-дополнительные-возможности-consul-kv-multi-datacenter-acl)

**Eureka**

- [Q14. (!) Архитектура Eureka и почему она AP](#q14--архитектура-eureka-и-почему-она-ap)
- [Q15. Self-preservation mode — что это и зачем](#q15-self-preservation-mode--что-это-и-зачем)
- [Q16. Eureka client: регистрация и heartbeat](#q16-eureka-client-регистрация-и-heartbeat)

**etcd и ZooKeeper**

- [Q17. (!) Как устроен etcd: Raft, watch API, leases](#q17--как-устроен-etcd-raft-watch-api-leases)
- [Q18. Как устроен ZooKeeper: ZAB, ephemeral znodes, watches](#q18-как-устроен-zookeeper-zab-ephemeral-znodes-watches)
- [Q19. Почему etcd выиграл у ZooKeeper для облачных систем](#q19-почему-etcd-выиграл-у-zookeeper-для-облачных-систем)

**Kubernetes DNS**

- [Q20. (!) Объекты discovery в Kubernetes: Service / Endpoints / EndpointSlices](#q20--объекты-discovery-в-kubernetes-service--endpoints--endpointslices)
- [Q21. (!) CoreDNS — как Service резолвится в IP](#q21--coredns--как-service-резолвится-в-ip)
- [Q22. Headless Service и SRV-записи](#q22-headless-service-и-srv-записи)
- [Q23. Как маршрутизируется трафик Kubernetes Service в режимах iptables и IPVS и при замене kube-proxy на Cilium?](#q23-режимы-kube-proxy-iptables--ipvs--ebpf)

**Service mesh и облака**

- [Q24. Discovery в service mesh: Istio Pilot / istiod, Envoy xDS](#q24-discovery-в-service-mesh-istio-pilot--istiod-envoy-xds)
- [Q25. Managed-реестры в облаке: AWS Cloud Map, GCP Service Directory](#q25-managed-реестры-в-облаке-aws-cloud-map-gcp-service-directory)
- [Q26. Версионирование через метаданные: canary, blue-green, A/B](#q26-версионирование-через-метаданные-canary-blue-green-ab)

**CAP, HA и сравнения**

- [Q27. (!) Что при сетевом разделении происходит с записью и чтением в Eureka, Consul, etcd и ZooKeeper?](#q27--cap-компромиссы-реестров-eureka-ap-vs-consul--etcd--zk-cp)
- [Q28. Discovery как single point of failure — анти-паттерн и защита](#q28-discovery-как-single-point-of-failure--анти-паттерн-и-защита)
- [Q29. Spring Cloud DiscoveryClient — абстракция](#q29-spring-cloud-discoveryclient--абстракция)
- [Q30. Какие гарантии у операций с Consul, Eureka, etcd, ZooKeeper и K8s DNS при сетевом сбое?](#q30-сравнительная-таблица-consul-vs-eureka-vs-etcd-vs-zookeeper-vs-k8s-dns)

---

## Q1. (!) Что такое service discovery и зачем он нужен?

`Service Discovery` — это механизм, через который **клиент находит сетевой адрес (host:port) живого инстанса сервиса**, когда адреса непостоянны. Коротко: клиент знает логическое имя (`payments-service`), а discovery превращает его в адрес конкретного живого инстанса прямо в момент вызова.

**Почему статический config не работает в микросервисах.** В монолите вызов другого модуля — это локальный method call, адреса нет вообще. В микросервисах за каждым вызовом стоит вопрос «а где сейчас этот сервис и какой из его инстансов жив?», и ответ постоянно меняется:

- **Динамические IP.** Контейнер при рестарте получает новый IP (Kubernetes Pod, ECS task, Docker `--rm`). Hard-coded `payments-host=10.0.0.42` ломается каждый деплой.
- **Auto-scaling.** Сервис растёт с 3 до 30 инстансов и обратно — клиент не должен знать заранее их количество.
- **Failover.** Инстанс умер — discovery должен перестать его отдавать в течение секунд, а не минут.
- **Rolling deploy.** Старые инстансы выводятся, новые поднимаются — между ними секунды overlap-а.

**Что даёт discovery:**

- Логическое имя (`payments-service`) вместо IP — код не привязан к конкретной машине.
- Актуальный список живых инстансов с метаданными (zone, version, tags).
- Интеграцию с health-check — мёртвые инстансы автоматически выбывают из выдачи.
- Свободу выбора стратегии балансировки для клиента или LB (round-robin, locality-aware, weighted).

**Минимальный пример.** Вместо `RestTemplate.getForObject("http://10.0.0.42:8080/...", ...)` пишем `RestTemplate.getForObject("http://payments-service/...", ...)`, а под капотом `@LoadBalanced` / `DiscoveryClient` / DNS преобразует имя в адрес живого инстанса.

---

## Q2. (!) Service registry: что внутри?

`Service Registry` — это база данных живых инстансов: единый источник правды о том, кто сейчас доступен и по какому адресу. Discovery без неё невозможен — именно реестр клиент опрашивает, чтобы найти сервис. Минимальная запись об одном инстансе:

| Поле | Пример | Назначение |
|------|--------|-----------|
| `service_id` | `payments-service` | логическое имя |
| `instance_id` | `payments-7f9c-x8h2k` | уникальность |
| `host` | `10.0.4.17` | сетевой адрес |
| `port` | `8080` | порт |
| `metadata` | `zone=eu-west-1a, version=2.3.1, tags=[canary]` | для routing |
| `status` | `UP / DOWN / STARTING / OUT_OF_SERVICE` | для фильтрации |
| `last_heartbeat` | `2026-05-21T12:34:56Z` | для eviction |
| `health_check_url` | `http://10.0.4.17:8080/actuator/health` | для проверки |

**Дополнительно:**

- **Версия записи** (для оптимистичной блокировки / watch).
- **TTL** (через сколько секунд без heartbeat запись считается мёртвой).
- **Сертификаты / SPIFFE ID** в service mesh.

**Где физически живёт реестр** (определяет его CAP-поведение):

- Eureka — in-memory в server-инстансах с peer-to-peer репликацией (отсюда AP).
- Consul — Raft-лог среди server-агентов.
- etcd / ZK — Raft / ZAB-лог соответственно.
- Kubernetes — объекты `Endpoints` / `EndpointSlices`, лежащие в etcd (control plane).

---

## Q3. Кто регистрирует инстанс: self-registration или third-party registration?

Два подхода различаются тем, **кто кладёт запись в реестр** — сам сервис или внешний наблюдатель.

**Self-registration** — инстанс сам регистрирует себя при старте и шлёт heartbeat-ы.

```yaml
# Eureka client (Spring Boot)
spring:
  application:
    name: payments-service
eureka:
  client:
    serviceUrl:
      defaultZone: http://eureka:8761/eureka/
  instance:
    lease-renewal-interval-in-seconds: 30   # heartbeat
    lease-expiration-duration-in-seconds: 90 # TTL
```

- **Плюсы:** просто; инстанс сам знает свои метаданные (версия, билд) и кладёт их в реестр.
- **Минусы:** приложение жёстко связано с конкретной registry-библиотекой и знает её адрес — сменить реестр без правки кода нельзя.

**Third-party registration** — внешний компонент (registrator, Kubernetes controller) следит за жизненным циклом инстансов и сам пишет в реестр; приложение про discovery не знает вовсе.

- В Kubernetes `kubelet` сообщает API-серверу о готовности pod-а, а `EndpointController` обновляет `Endpoints`.
- В Consul отдельный Registrator (sidecar-контейнер) подписывается на Docker events и регистрирует контейнеры.

- **Плюсы:** приложение развязано с discovery — реестр можно сменить без редеплоя сервиса.
- **Минусы:** в архитектуре появляется лишний компонент, а метаданные ограничены тем, что видно снаружи (внешний наблюдатель не знает внутренней версии билда).

В Kubernetes-мире победил **third-party**: приложение публикует только `/health`, всё остальное делает платформа.

---

## Q4. (!) Типы health checks: TTL, HTTP, TCP, gRPC

Если недоступный инстанс остаётся в списке, клиенты продолжают отправлять ему трафик. Проверки ниже различаются инициатором и тем, что именно они подтверждают.

**TTL-based (push).** Инстанс периодически посылает heartbeat. Если продление не пришло в срок, реестр считает аренду истёкшей и применяет свою политику исключения. Интервал heartbeat и срок аренды настраиваются отдельно. Таймеры Eureka 2.0.6 разобраны в Q15 и Q16.
- **Плюс:** реестру не нужен сетевой доступ до инстанса — инициатива у клиента (удобно за NAT).
- **Минус:** факт «поток шлёт ping» не значит «сервис работает» — `/api/order` может быть сломан, а heartbeat идёт. False-positive «жив».

**HTTP (pull).** В Kubernetes 1.37 HTTP-пробу к IP пода выполняет kubelet. Успешный статус лежит в диапазоне от `200` включительно до `400` исключительно, поэтому `204` тоже проходит. В Consul 2.1.0 проверку выполняет агент. Ответ `2xx` даёт `passing`, а `429` даёт `warning`.
- **Плюс:** обработчик может проверять нужную для обслуживания зависимость, например соединение с БД.
- **Минус:** проверки создают нагрузку, а проверяющему нужен сетевой доступ к инстансу.

**TCP.** Проверяющий открывает соединение на порт и сразу закрывает. Годится, когда сервис не HTTP (например, кастомный бинарный протокол).
- **Минус:** «соединение установилось» ≠ «приложение обрабатывает запросы» — проверка ещё слабее HTTP.

**gRPC health checking protocol** (`grpc.health.v1.Health/Check`) — стандарт, реализован в Consul, Envoy, Kubernetes.

```yaml
# Kubernetes readinessProbe
readinessProbe:
  httpGet:
    path: /actuator/health/readiness
    port: 8080
  periodSeconds: 10
  failureThreshold: 3
```

Этот `readinessProbe` проверяет готовность принимать трафик. После трёх последовательных `503` kubelet пометит контейнер неготовым. Liveness отвечает за перезапуск, поэтому зависимость от общей БД в liveness может вызвать каскад рестартов при её сбое.

В Spring Boot 4.2.0 группа Actuator `/actuator/health/readiness` по умолчанию отражает `readinessState`. Проверку БД включают явно через состав группы, если инстанс без этой зависимости не может обслуживать трафик. [Kubernetes, механизмы проб](https://kubernetes.io/docs/concepts/workloads/pods/probes/#check-mechanisms) · [Consul 2.1.0, статусы HTTP-проверки](https://github.com/hashicorp/consul/blob/v2.1.0/agent/checks/check.go#L475) · [Spring Boot 4.2.0, состав health-групп](https://docs.spring.io/spring-boot/reference/actuator/endpoints.html#actuator.endpoints.kubernetes-probes.external-state)

---

## Q5. Heartbeat, TTL и eviction policy

Эти четыре параметра определяют **скорость реакции** реестра на падение инстанса: чем они меньше, тем быстрее мёртвый инстанс исчезает из выдачи — но тем выше риск выкинуть живой инстанс из-за временного сетевого сбоя.

| Параметр | Что | Типичные значения |
|----------|-----|-------------------|
| `heartbeat interval` | как часто инстанс пингует registry | 5-30 сек |
| `TTL / lease` | сколько действует аренда без продления в модели с простым TTL | например, 2–3 интервала heartbeat |
| `eviction interval` | как часто registry удаляет DOWN | 30-60 сек |
| `grace period` | время до полного удаления | 60-300 сек |

**Компромисс:**

- Короткий TTL → быстрая реакция, но больше ложных срабатываний при сетевом сбое (выкинули живой инстанс).
- Длинный TTL → стабильно, но клиенты долго бьют в уже мёртвый инстанс.

TTL выбирают с учётом допустимой паузы процесса, сетевых сбоев и требований к свежести списка адресов. Например, при heartbeat каждые 10 секунд и простом TTL 30 секунд последняя успешная отметка в `t = 0` делает запись кандидатом на исключение в `t = 30`. Если очистка выполняется каждые 10 секунд, а клиент обновляет список каждые 15, эти шаги добавляют свои задержки.

Circuit breaker реагирует на наблюдаемые отказы вызовов в своей области действия. Таймер аренды и цикл обновления списка работают независимо от него. Вместе они сокращают число обращений к сбойным адресам, пока новый список ещё распространяется.

---

## Q6. (!) Client-side discovery — модель и поток вызова

```mermaid
flowchart TD
    A["order-service: известен адрес registry.internal:8500"] --> B["Из сети заказа доступны 10.0.0.1:8080, 10.0.0.2:8080 и 10.0.0.3:8080"]
    B --> C["10.0.0.2 перестал отвечать. Реестр исключил его из выдачи"]
    C --> D["После следующего успешного обновления новые вызовы должны использовать оставшиеся адреса"]
```

При **client-side discovery** список обновляет клиентская библиотека внутри `order-service`. Она же выбирает экземпляр `payments` и вызывает его напрямую. В модели с отдельным сетевым прокси `order-service` отправляет запрос прокси, а тот выбирает экземпляр и пересылает запрос.

```mermaid
sequenceDiagram
    autonumber
    participant C as Client (order-service)
    participant R as Service Registry
    participant S1 as payments #1
    participant S2 as payments #2
    participant S3 as payments #3

    Note over C,R: 1. Первый запрос списка адресов
    C->>R: GET /services/payments
    R-->>C: [#1@10.0.0.1, #2@10.0.0.2, #3@10.0.0.3]
    C->>C: Cache + start refresh timer (30s)

    Note over C: 2. Каждый запрос — локальный LB
    C->>C: pickInstance() — round-robin → #2
    C->>S2: POST /pay
    S2-->>C: 200 OK

    Note over R,S2: 3. #2 умирает
    S2--xR: heartbeat lost
    R->>R: evict #2 after TTL

    Note over C,R: 4. Клиент обновляет cache
    C->>R: GET /services/payments (refresh)
    R-->>C: [#1, #3]
```

**Примеры:**

- **Netflix Eureka + Ribbon / Spring Cloud LoadBalancer** — классика, client держит in-memory snapshot реестра.
- **Consul + Consul Connect client SDK**.
- **gRPC custom resolver.** Resolver возвращает список адресов, а политика балансировки управляет подключениями и выбирает цель для RPC. Например, resolver вернул адреса `10.0.0.1:8080` и `10.0.0.3:8080`. `pick_first` использует первую цель, к которой удалось подключиться. `round_robin` подключается к нескольким целям и отправляет новые RPC по очереди через готовые подключения. [Политики балансировки gRPC](https://grpc.io/docs/guides/custom-load-balancing/)

**Ключевые свойства:**

- Балансировка — на стороне клиента (round-robin, weighted, locality-aware), вся логика в клиентской библиотеке.
- Между клиентом и сервером **нет лишнего hop-а** — прямой TCP, минимальная latency.
- Клиент обязан **периодически обновлять cache** (типично раз в 30 сек) — иначе будет ходить по устаревшему списку.
- При разрыве связи с реестром разрешённые операции могут использовать последний подтверждённый список, пока его возраст с момента последнего подтверждения актуальности меньше заданного лимита. Когда лимит исчерпан, нужен проверенный резервный источник или контролируемый отказ.

Источник: [Client-side Service Discovery](https://microservices.io/patterns/client-side-discovery.html).

---

## Q7. (!) Server-side discovery — модель и поток вызова

```mermaid
flowchart TD
    A["order-service: единственный доступный адрес платежей payments.internal:443"] --> B["За этим адресом работают 10.0.0.1:8080 и 10.0.0.2:8080"]
    B --> C["10.0.0.1 перестал отвечать. Реестр исключил его из выдачи"]
    C --> D["Новые вызовы после обновления списка должны идти на 10.0.0.2 без смены адреса у order-service"]
```

**Server-side discovery** — клиент шлёт запрос на один известный endpoint (LB / proxy), а уже тот опрашивает registry и сам решает, в какой инстанс переслать. Клиент про реестр и инстансы не знает — вся логика discovery вынесена в посредника.

```mermaid
sequenceDiagram
    autonumber
    participant C as Client (order-service)
    participant LB as Load Balancer / Proxy
    participant R as Service Registry
    participant S1 as payments #1
    participant S2 as payments #2

    Note over LB,R: LB подписан на registry (long-polling/watch)
    LB->>R: WATCH /services/payments
    R-->>LB: [#1, #2]

    C->>LB: POST /payments/pay
    LB->>LB: pickInstance() → #1
    LB->>S1: POST /pay
    S1-->>LB: 200 OK
    LB-->>C: 200 OK

    Note over R,S1: #1 умирает
    S1--xR: heartbeat lost
    R-->>LB: WATCH event: remove #1
    LB->>LB: cache without #1
```

**Примеры:**

- **Kubernetes Service** — `ClusterIP` + `kube-proxy` (iptables / IPVS) → endpoints.
- **AWS ELB / ALB / NLB** — managed LB опрашивает target group.
- **Nginx + nginx-resolver** — DNS-based discovery.
- **Service mesh** — Envoy sidecar опрашивает Pilot / istiod.

**Ключевые свойства:**

- Клиент видит **один endpoint** — ему не нужна библиотека discovery, достаточно обычного HTTP. Отсюда polyglot-friendly.
- Балансировка централизованная — логика в одном месте, меняется без редеплоя клиентов.
- Отдельный прокси добавляет сетевой участок и обработку. Вклад в задержку измеряют на реальном пути, включая повторное использование соединений.
- LB сам становится критичной точкой и потенциальным bottleneck → его нужно держать в HA-кластере.

Источник: [Server-side Service Discovery](https://microservices.io/patterns/server-side-discovery.html).

---

## Q8. (!) Плюсы и минусы: client-side vs server-side

При client-side балансировка выполняется в клиенте и обычно требует поддержки в каждом стеке. При server-side выбор адреса делегирован сетевой инфраструктуре.

| Аспект | Client-side | Server-side |
|--------|-------------|-------------|
| **Hops** | 1 hop (client → server) | 2 hops (client → LB → server) |
| **Latency** | прямой путь к backend | зависит от топологии, транспорта и работы прокси |
| **Логика балансировки** | в каждом языке/клиенте | в одном месте (LB) |
| **Sticky / locality-aware** | легко (клиент знает свой AZ) | сложно (нужно передавать hint) |
| **Multi-language** | каждый язык нужна библиотека | прозрачно (HTTP — и достаточно) |
| **Деплой балансировки** | rolling клиентов → долго | один деплой LB |
| **Где CB / retry** | в клиенте | можно в LB (Envoy) |
| **mTLS** | на соединении клиента с backend | можно защитить отдельно участки клиент → прокси и прокси → backend |
| **Когда выбирать** | Netflix-style, JVM-моноязык, low-latency | polyglot, Kubernetes, простота клиента |

**Service mesh с sidecar.** Локальный Envoy выбирает адрес на исходящем пути. Приложению достаточно обычного клиентского стека. Sidecar добавляет обработку, хотя отдельного сетевого перехода на внешний балансировщик может не быть.

---

## Q9. Кеш реестра на клиенте: устаревшие записи и разрыв сети

Клиент почти всегда держит **локальный snapshot** реестра. Иначе каждый запрос превращался бы в round-trip к registry, и под нагрузкой реестр упал бы первым. Цена кеша — записи могут устареть (stale), и это нужно осознанно контролировать.

**Параметры:**

- `refresh interval`: 5-30 сек (push через watch / pull по таймеру).
- `eviction on failure`: количество подряд failed запросов до того, как клиент сам выкинет инстанс из cache.
- `TTL cache`: даже если registry недоступен, использовать cache до N минут.

**Что делать, когда связь с registry потеряна** — два полярных подхода:

1. **Fail-open (stale read)** — продолжать работать со старым cache (так по умолчанию делает Eureka).
   - **Плюс:** сервис не падает каскадно вслед за registry — деградирует мягко.
   - **Минус:** какое-то время можем бить в инстансы, которые на самом деле уже мертвы.
2. **Fail-closed** — если registry недоступна, перестать принимать запросы.
   - Для production почти всегда плохо: отказ реестра кладёт весь сервис. Надёжность правильнее обеспечивать redundancy самого реестра, а не отказом клиента.

На практике для discovery предпочитают **fail-open**: устаревший список вреднее полной остановки сервиса лишь в редких случаях.

**Уроки production:**

- **Холодный старт Eureka 2.0.6.** Клиент начинает с пустого снимка в памяти. После рестарта во время отказа реестра адресов может не быть. Если нужен резервный снимок на диске, отдельно реализуют резервный источник через `BackupRegistry` и задают предел давности данных.
- **Проблема курицы и яйца.** Registry-сервер сам по себе тоже клиент discovery (для health-check между peer-ами). При холодном старте всего кластера получается замкнутый круг — нужен seed-config с явными адресами peer-ов.

[Eureka 2.0.6, инициализация клиента и резервный источник](https://github.com/Netflix/eureka/blob/v2.0.6/eureka-client/src/main/java/com/netflix/discovery/DiscoveryClient.java)

---

## Q10. (!) Архитектура Consul: client / server agents, gossip

`Consul` — distributed service mesh от HashiCorp. Архитектурно это кластер из **agents** двух ролей: server-агенты хранят состояние и обеспечивают consistency, client-агенты стоят рядом с приложениями и проксируют запросы. Связывает их gossip-протокол.

**Server agents (3 или 5 в production):**

- Хранят state в Raft-логе → CP-система.
- Один — leader, остальные — followers.
- Здесь живут registry, KV, ACL.

**Client agents** (по одному на каждой машине / pod):

- Хранят локальные регистрации и состояние проверок. Выполняют проверки и синхронизируют изменения с серверным каталогом.
- В Raft-репликации каталога участвуют server agents. Ответ `GET /v1/agent/services` показывает состояние конкретного агента, которое до синхронизации может отличаться от каталога. Граница подтверждения регистрации разобрана в Q27.
- DNS / HTTP API доступны локально (`127.0.0.1:8600` / `127.0.0.1:8500`).

**Gossip protocol (Serf, основан на SWIM):**

- Все агенты (client + server) знают про friend-list через gossip.
- При падении узла — gossip быстро (секунды) разносит новость по кластеру.
- В LAN gossip участвуют клиенты и серверы одного DC. WAN gossip в классической WAN-федерации образует общий пул серверов федерации.

**Multi-datacenter** — несколько server-кластеров, объединённых через WAN gossip; запросы между DC — через RPC forwarding.

```mermaid
flowchart LR
    subgraph DC1[Datacenter 1]
        S1[(Server 1)] <--> S2[(Server 2)]
        S2 <--> S3[(Server 3 leader)]
        S1 <--> S3
        C1[Client agent host A] -.gossip.- S1
        C2[Client agent host B] -.gossip.- S2
        APP1[App] --> C1
        APP2[App] --> C2
    end
    subgraph DC2[Datacenter 2]
        S4[(Server 4 leader)] <--> S5[(Server 5)]
    end
    WAN["WAN gossip: общий пул server agents"]
    S1 -.- WAN
    S2 -.- WAN
    S3 -.- WAN
    S4 -.- WAN
    S5 -.- WAN
```

[Consul Agent API, локальные регистрации](https://developer.hashicorp.com/consul/api-docs/agent/service#list-services) · [Consul, пулы LAN и WAN gossip](https://developer.hashicorp.com/consul/docs/concept/gossip)

---

## Q11. Consul: регистрация сервиса и health-check

Сервис регистрируется в **локальном агенте** через файл конфигурации или `PUT /v1/agent/service/register`. Агент синхронизирует запись с каталогом серверов. Граница подтверждения API разобрана в Q27.

Пример файла `/etc/consul.d/payments.json` для Consul 2.1.0.

```json
{
  "service": {
    "name": "payments-service",
    "id": "payments-1",
    "address": "10.0.4.17",
    "port": 8080,
    "tags": ["v2.3.1", "canary"],
    "meta": {
      "version": "2.3.1",
      "zone": "eu-west-1a"
    },
    "checks": [
      {
        "name": "HTTP health",
        "http": "http://10.0.4.17:8080/actuator/health",
        "interval": "10s",
        "timeout": "2s",
        "deregister_critical_service_after": "1m"
      }
    ]
  }
}
```

**Health-check выполняет локальный агент.** Например, если HTTP-проверка переходит в `critical`, после синхронизации этого статуса запрос `/v1/health/service/payments-service?passing` перестаёт возвращать инстанс. Сама регистрация в каталоге ещё может сохраняться.

Если проверка непрерывно остаётся в `critical` дольше заданной минуты, агент удаляет регистрацию при очередном проходе очистки и синхронизирует удаление с каталогом. Момент удаления зависит от обоих шагов.

[Consul 2.1.0, чтение JSON](https://github.com/hashicorp/consul/blob/v2.1.0/agent/config/config.go#L38) · [Consul 2.1.0, очистка регистраций](https://github.com/hashicorp/consul/blob/v2.1.0/agent/agent.go#L1985)

---

## Q12. DNS-интерфейс Consul и HTTP API

Consul 2.1.0 публикует адреса через DNS и Health HTTP API. В примере в `dc1` доступен один здоровый инстанс из Q11 с явным адресом `10.0.4.17`, портом `8080` и тегом `canary`. Какие данные и возможности отбора доступны через каждый интерфейс?

```bash
# Consul 2.1.0, dc1. Один здоровый инстанс: 10.0.4.17:8080, тег canary.
dig @127.0.0.1 -p 8600 +short A payments-service.service.consul.
dig @127.0.0.1 -p 8600 +short SRV canary.payments-service.service.consul.
curl --get 'http://127.0.0.1:8500/v1/health/service/payments-service' \
  --data-urlencode 'passing=true' \
  --data-urlencode 'filter="canary" in Service.Tags'
```

**DNS.** Запрос A возвращает `10.0.4.17`. SRV-запрос с тегом `canary` возвращает запись с портом `8080` и целью `0a000411.addr.dc1.consul.`. Consul кодирует явный IPv4-адрес из регистрации в шестнадцатеричном виде. ID `payments-1` относится к записи сервиса и сам по себе не задаёт DNS-имя. Префикс `canary.` отбирает записи по тегу. Для отбора по произвольным метаданным используют HTTP API.

**Health HTTP API.** `passing=true` оставляет инстансы с проходящими проверками, а `filter` отбирает по `Service.Tags`. Ответ содержит адрес, порт, метаданные и статусы проверок. Для длительного наблюдения клиент берёт `X-Consul-Index` из первого ответа и повторяет запрос с `wait=30s&index=X`. После изменения или таймаута он сравнивает новый индекс с предыдущим. Если индекс уменьшился, например после восстановления старого снимка, клиент сбрасывает `index` в `0` и заново читает список. Затем он возобновляет ожидание с индексом нового снимка. Иначе он может ждать изменения относительно индекса, которого сервер ещё долго не достигнет.

[Consul DNS, отбор по тегу и явный адрес](https://developer.hashicorp.com/consul/docs/discover/service/static) · [Health API, фильтры](https://developer.hashicorp.com/consul/api-docs/health#list-nodes-for-service) · [Blocking queries](https://developer.hashicorp.com/consul/api-docs/features/blocking)

---

## Q13. Дополнительные возможности Consul: KV, multi-datacenter, ACL

Помимо discovery, Consul закрывает ещё три задачи — конфигурацию, мультидата-центр и авторизацию.

**KV-store** — встроенная key-value база (Raft-replicated). Применяется как:

- Distributed config (заменяет `application.yml`).
- Distributed locks (`acquire`).
- Leader election (через session + KV).

**Multi-datacenter** — Consul изначально проектировался под несколько DC.

- Каждый DC — независимый Raft-кластер.
- Cross-DC запросы: `payments-service.service.dc2.consul`.
- WAN gossip между DC, RPC forwarding.

**ACL** — token-based authorization. Можно ограничить, кто пишет / читает какие сервисы / KV-пути.

**Consul Connect** (service mesh) — встроенный mTLS + intentions (политики «кто к кому может ходить»), без отдельного service mesh.

---

## Q14. (!) Архитектура Eureka и почему она AP

Eureka принимает регистрации без кворума и асинхронно передаёт их другим серверам. При сетевом разделении клиент, который по-прежнему может обратиться к работающему peer, получает локальный список. Списки на разных peers могут расходиться.

Такой AP-компромисс подходит discovery, когда полезнее попробовать известный адрес и обработать отказ вызова, чем остановить весь поток из-за недоступности актуального списка. Если работающих peers в сегменте нет, дальнейшая работа зависит от клиентского кеша и достижимости backend.

```yaml
# eureka-server (Spring Cloud)
eureka:
  client:
    serviceUrl:
      defaultZone: http://peer1:8761/eureka/,http://peer2:8761/eureka/
    register-with-eureka: true   # сервер также регистрирует себя
    fetch-registry: true
  server:
    enable-self-preservation: true
```

---

## Q15. Self-preservation mode — что это и зачем

**Проблема.** Допустим, между Eureka и большинством клиентов случился network partition. Heartbeat-ы перестают доходить, Eureka делает наивный вывод «все инстансы умерли» и начинает массово их evict-ить. Это **усугубляет аварию**: инстансы-то живы, просто сеть просела — а клиенты, которые пережили бы partition по своему stale cache, теперь получают из реестра пустой список.

**Self-preservation в Eureka 2.0.6** приостанавливает удаление по истечении аренды, когда число продлений за последнюю минуту слишком мало. При включённом режиме такой eviction разрешён только при положительном пороге и числе продлений строго выше него. Например, при 200 ожидаемых продлениях и доле `0.85` порог равен 170. При 169 или 170 удаление по аренде приостановлено, при 171 снова разрешено.

```yaml
# Eureka 2.0.6
eureka:
  server:
    enable-self-preservation: true
    renewal-percent-threshold: 0.85
    eviction-interval-timer-in-ms: 60000
```

В среде с одним или двумя инстансами остановка одного из них легко опускает число продлений до порога или ниже. Тогда self-preservation сохраняет запись об остановленном инстансе.

[Eureka 2.0.6, условие удаления по аренде](https://github.com/Netflix/eureka/blob/v2.0.6/eureka-core/src/main/java/com/netflix/eureka/registry/PeerAwareInstanceRegistryImpl.java#L455)

---

## Q16. Eureka client: регистрация и heartbeat

Eureka-клиент подключается одним стартером Spring Cloud Netflix и дальше работает автоматически: регистрируется на старте, шлёт heartbeat-ы и тянет snapshot реестра. Конфигурация в `application.yml`:

```yaml
spring:
  application:
    name: payments-service
eureka:
  client:
    serviceUrl:
      defaultZone: http://eureka1:8761/eureka/,http://eureka2:8761/eureka/
    registry-fetch-interval-seconds: 30   # как часто клиент тянет snapshot
  instance:
    prefer-ip-address: true
    lease-renewal-interval-in-seconds: 30 # heartbeat
    lease-expiration-duration-in-seconds: 90 # заданная длительность аренды
    metadata-map:
      version: 2.3.1
      zone: eu-west-1a
```

**Жизненный цикл.** Клиент регистрирует инстанс через `POST /eureka/apps/PAYMENTS-SERVICE`, продлевает аренду через `PUT` и пытается снять регистрацию через `DELETE` при штатном завершении. Показанный YAML задаёт heartbeat каждые 30 секунд. Для передачи состояния Actuator в Eureka в Spring Cloud Netflix 5.1.0 отдельно включают `eureka.client.healthcheck.enabled: true` в `application.yml`.

**Когда запись может исчезнуть.** В Eureka 2.0.6 после успешного `renew()` поле `lastUpdateTimestamp` получает `now + duration`. Проверка истечения сравнивает текущее время с `lastUpdateTimestamp + duration + additionalLeaseMs`. При `duration = 90 с` и нулевой поправке проверка после renew срабатывает строго позже 180 секунд. Затем важны допуск self-preservation, проход eviction и обновление снимка клиента.

Клиент загружает полный список, затем может получать delta. Снимок хранится в памяти процесса. После холодного старта при недоступном реестре новый клиент может остаться без адресов, если не настроен отдельный резервный источник.

[Eureka 2.0.6, Lease](https://github.com/Netflix/eureka/blob/v2.0.6/eureka-core/src/main/java/com/netflix/eureka/lease/Lease.java#L52) · [Spring Cloud Netflix 5.1.0, передача состояния Actuator](https://docs.spring.io/spring-cloud-netflix/reference/spring-cloud-netflix.html#eurekas-health-checks)

---

## Q17. (!) Как устроен etcd: Raft, watch API, leases

`etcd` хранит состояние control plane Kubernetes в распределённом хранилище ключей и значений. Для подтверждения записи etcd требует кворум.

**Архитектура:**

- Raft consensus (CP-система): 3 или 5 узлов, запись принимает leader и реплицирует на majority — без кворума запись не подтверждается.
- gRPC API (HTTP-интерфейс из v2 устарел).

**Три механизма, на которых строится discovery:**

**Lease** задаёт время жизни для одного или нескольких прикреплённых ключей. Инстанс берёт lease на 30 сек, привязывает к ней свой ключ `/services/payments/inst-1 → {host, port}` и каждые 10 сек шлёт `KeepAlive`, продлевая срок. Когда продления прекращаются, lease истекает и etcd удаляет ключ. Так мёртвые инстансы исчезают без отдельного eviction-цикла.

**Watch API** открывает gRPC-поток событий для ключа или диапазона, в том числе для префикса.

В примере оба терминала работают с одним кластером etcd v3.6. До опыта ключ отсутствует, сторонних записей под префиксом нет. Для извлечения номера ревизии используется `jq`.

```bash
# Оба терминала: один кластер etcd v3.6 с работающим кворумом.
# История с rev + 1 сохраняется, пока watch начинает получать события.
# Терминал 1. Снимок до записи и watch со следующей ревизии.
rev=$(etcdctl get --prefix /services/payments/ -w json | jq -r '.header.revision')
etcdctl watch --prefix --rev="$((rev + 1))" /services/payments/

# Терминал 2. Тот же кластер, ключ inst-1 изначально отсутствует.
lease_id=$(etcdctl lease grant 30 | awk '{print $2}')
etcdctl put --lease="$lease_id" /services/payments/inst-1 '{"host":"10.0.4.17","port":8080}'
etcdctl lease keep-alive "$lease_id"
# Дождитесь ответа keep-alive, затем нажмите Ctrl+C только в терминале 2.
# Оставьте watch запущенным. Других продлений и записей нет.
```

Отсчёт начинается с ревизии после снимка. Пока эта ревизия доступна в истории, watch получит `PUT` даже при задержке установки подписки. После остановки keep-alive lease действует до истечения оставшегося TTL. Затем etcd удаляет прикреплённый ключ, и терминал 1 получает `DELETE`. Остановка keep-alive сама по себе ключ не удаляет.

- **Плюсы:** линеаризуемые KV-чтения по умолчанию, нативный long-running watch, gRPC + protobuf эффективнее, чем JSON over HTTP.
- **Минусы:** Raft требует кворумной записи на каждый PUT — это оверхед, поэтому etcd не годится для high-write workload-ов.

В Kubernetes etcd хранит ВСЕ объекты (Pod, Service, Endpoint, ConfigMap…), и service discovery строится поверх него косвенно: `EndpointSliceController` → `EndpointSlice` → CoreDNS / kube-proxy. То есть приложения с etcd напрямую не разговаривают.

Источники: [etcd v3.6 Watch API](https://etcd.io/docs/v3.6/dev-guide/interacting_v3/#watching-key-changes), [etcd v3.6 Lease](https://etcd.io/docs/v3.6/tasks/developer/how-to-create-lease/).

---

## Q18. Как устроен ZooKeeper: ZAB, ephemeral znodes, watches

`Apache ZooKeeper` — старейший координационный сервис (от Yahoo, 2010), CP-система на собственном consensus-протоколе. Исторически он был стандартом для координации в больших Java-системах: Hadoop, Kafka (до KRaft), HBase, Solr.

**Архитектура:**

- ZAB (ZooKeeper Atomic Broadcast) — близок к Raft, leader + followers.
- 3 / 5 узлов, кворум.
- Иерархическая ФС (`/services/payments/inst-1`) с метаданными в каждом znode.

**Ephemeral znode** привязан к сессии клиента. При обрыве TCP клиент может переподключиться с той же сессией, и узел сохраняется. ZooKeeper удаляет ephemeral znode при закрытии или истечении сессии.

**Обычный watch** срабатывает один раз. После уведомления клиент заново читает список детей и ставит следующий watch. Так он получает текущий список, даже если между уведомлением и повторным чтением было несколько изменений.

```python
# ZooKeeper 3.9.4, Kazoo 2.11.0 с обработчиком потоков по умолчанию.
# Родитель /services/payments существует и изначально пуст.
# owner и observer используют разные сессии. Других изменений детей нет.
from threading import Event
from time import monotonic
from kazoo.handlers.threading import KazooTimeoutError

parent = "/services/payments"
owner.create(f"{parent}/inst-1", b'{"host":"10.0.4.17"}', ephemeral=True)

deadline = monotonic() + 5.0
observed = False
while (remaining := deadline - monotonic()) > 0:
    changed = Event()
    pending = observer.get_children_async(
        parent, watch=lambda _event, signal=changed: signal.set()
    )
    try:
        children = pending.get(timeout=remaining)
    except KazooTimeoutError:
        break
    if monotonic() >= deadline:
        break
    if children == ["inst-1"]:
        observed = True
        break
    changed.wait(timeout=max(0, min(0.1, deadline - monotonic())))

if not observed:
    raise TimeoutError("Подготовка: observer не увидел inst-1 за 5 с")

# С этого момента учитываем только changed из последнего чтения.
# Теперь owner теряет связь дольше согласованного таймаута сессии.
# observer остаётся подключён к работающему ансамблю.
```

Успешный `owner.create()` ещё не гарантирует, что другая сессия сразу увидит запись. Если `observer` прочитал `[]`, его watch может сообщить о появлении `inst-1`. Это сигнал подготовки. У каждого чтения свой `Event`, поэтому даже запоздавший сигнал подготовки меняет только свой объект. Разрыв начинают после чтения, которое в пределах 5 секунд вернуло `["inst-1"]` и установило watch. Если срок истёк, опыт завершается до разрыва.

После истечения сессии `owner` ZooKeeper удалит `inst-1`. Watch последнего чтения сообщит об изменении списка детей и установит связанный с ним `changed`. Наблюдатель перечитает список с новой подпиской и получит `[]`. [ZooKeeper 3.9.4, гарантии между клиентами](https://zookeeper.apache.org/doc/r3.9.4/zookeeperProgrammers.html#ch_zkGuarantees)

[ZooKeeper 3.9.4, сессии и watches](https://zookeeper.apache.org/doc/r3.9.4/zookeeperProgrammers.html#ch_zkSessions) · [Проверка пути](https://github.com/apache/zookeeper/blob/release-3.9.4/zookeeper-server/src/main/java/org/apache/zookeeper/common/PathUtils.java#L38)

**Где использовался:**

- Kafka brokers и controller (до KRaft в Kafka 3.x).
- HBase master election.
- Hadoop NameNode HA.
- Curator framework — упрощённое API.

---

## Q19. Почему etcd выиграл у ZooKeeper для облачных систем

Оба — CP-системы на consensus-протоколе, решающие одну задачу. Но в облаке и Kubernetes победил etcd, и дело не в алгоритме, а в эксплуатации и экосистеме. По пунктам:

| Аспект | ZooKeeper | etcd |
|--------|-----------|------|
| **Протокол** | custom TCP (Jute) | gRPC + protobuf |
| **API** | Java-centric, getChildren / setData | clean kv API + watch + lease |
| **Watch** | обычные one-shot и persistent watches с 3.6 | поток событий с ревизиями |
| **Установка** | JVM + ensemble config | один Go binary |
| **TLS / mTLS** | сложно настраивается | встроено |
| **Operational story** | heavy для small teams | lightweight |
| **Ecosystem** | Java мир (Kafka, HBase) | Cloud Native (k8s, CoreDNS, …) |
| **JVM-overhead** | + GC pauses | нет JVM |

Показательно, что и Kafka ушла от ZooKeeper к собственному KRaft (Raft внутри Kafka-кластера) — то есть даже в своей родной Java-экосистеме ZK признали legacy и операционной обузой.

**Но ZooKeeper не мёртв.** В уже работающих больших Hadoop / Kafka-инсталляциях он остаётся, а для классических coordination-задач (leader election, distributed lock) связка Curator + ZK — по-прежнему надёжный выбор. Проиграл он именно нишу cloud-native discovery, а не координацию вообще.

[ZooKeeper 3.9.4, persistent watches](https://zookeeper.apache.org/doc/r3.9.4/zookeeperProgrammers.html#sc_Persistent+Recursive+Watches)

---

## Q20. (!) Объекты discovery в Kubernetes: Service / Endpoints / EndpointSlices

Для показанного `ClusterIP` объект `Service` задаёт стабильное имя и виртуальный IP. Адреса backend и их состояние публикуются в объектах `EndpointSlice`. В legacy API эту роль выполнял один объект `Endpoints` на Service.

**Service** — стабильный сетевой identity для набора pod-ов. Какие именно pod-ы входят в Service, определяет селектор по label-ам.

```yaml
apiVersion: v1
kind: Service
metadata:
  name: payments-service
spec:
  selector:
    app: payments       # выбирает pod-ы с label app=payments
  ports:
    - port: 80
      targetPort: 8080
  type: ClusterIP       # стабильный IP внутри кластера
```

**Endpoints** (legacy) и **EndpointSlice** описывают адреса backend. В EndpointSlice адрес может оставаться в списке с `conditions.ready: false`, например когда Pod временно не проходит readiness probe.

```yaml
# kubectl get endpointslices
apiVersion: discovery.k8s.io/v1
kind: EndpointSlice
metadata:
  name: payments-service-abc12
  labels:
    kubernetes.io/service-name: payments-service
addressType: IPv4
endpoints:
  - addresses: ["10.244.1.5"]
    conditions: { ready: true }
    targetRef: { kind: Pod, name: payments-7f9c-x8h2k }
  - addresses: ["10.244.2.7"]
    conditions: { ready: false }
ports:
  - port: 8080
```

**Кто за что отвечает:**

- **EndpointSliceController** обновляет EndpointSlice для Service с селектором, включая признаки готовности endpoints.
- **kube-proxy** наблюдает Service и EndpointSlice и настраивает правила пересылки трафика с ClusterIP на backend.
- **CoreDNS** наблюдает Service и EndpointSlice. Для обычного Service он возвращает ClusterIP, а для headless Service с селектором использует адреса endpoints.

**Зачем EndpointSlices пришли на смену Endpoints.** При изменении готовности одного Pod подписчик watch legacy API получает обновлённый объект `Endpoints` целиком. При числе backend свыше 1000 список в этом объекте усекается. Контроллер EndpointSlice по умолчанию размещает до 100 endpoints в одном срезе. Подписчик получает события об изменившихся срезах. Начальный `LIST` при этом возвращает все срезы по условиям запроса.

[Схема EndpointSlice v1](https://kubernetes.io/docs/reference/kubernetes-api/discovery/endpoint-slice-v1/) · [Условия готовности и рассылка срезов](https://kubernetes.io/docs/concepts/services-networking/endpoint-slices/) · [Ограничение legacy Endpoints](https://kubernetes.io/docs/concepts/services-networking/service/#over-capacity-endpoints)

---

## Q21. (!) CoreDNS — как Service резолвится в IP

`CoreDNS` — DNS-сервер по умолчанию в Kubernetes (раньше эту роль выполнял `kube-dns`). Именно он превращает имя Service в IP, на который дальше pod шлёт трафик.

**Что резолвится:**

- `payments-service.default.svc.cluster.local` → A `10.96.123.45` (ClusterIP Service-а).
- Для порта `http` по TCP запрос SRV к `_http._tcp.payments-service.default.svc.cluster.local` возвращает порт и DNS-имя самого Service. Цели для headless Service показаны в Q22.
- `10-244-1-5.default.pod.cluster.local` → pod-IP (если включено).

**search domains** в `/etc/resolv.conf` pod-а:

```
search default.svc.cluster.local svc.cluster.local cluster.local
nameserver 10.96.0.10   # CoreDNS Service IP
options ndots:5
```

Благодаря этим search-доменам можно писать просто `payments-service` (короткое имя): resolver по очереди подставит `payments-service.default.svc.cluster.local`, `payments-service.svc.cluster.local`, … — и на первом же найдёт ответ.

**TTL.** В CoreDNS 1.14.2 плагин `kubernetes` без директивы `ttl` формирует записи с TTL 5 секунд. `cache 30` настраивает кеш ответов и задаёт максимальную длительность кеширования в 30 секунд.

**Внутри CoreDNS** плагин `kubernetes` получает Service и EndpointSlice через Kubernetes API и отвечает по локальному состоянию в памяти. DNS-запрос не требует отдельного чтения etcd.

```
# Corefile
.:53 {
    kubernetes cluster.local in-addr.arpa ip6.arpa {
        pods insecure
    }
    forward . /etc/resolv.conf   # external DNS
    cache 30
}
```

[CoreDNS 1.14.2, TTL плагина kubernetes](https://github.com/coredns/coredns/blob/v1.14.2/plugin/kubernetes/kubernetes.go#L83)

---

## Q22. Headless Service и SRV-записи

Разница в одном поле — `clusterIP`, но она меняет всю модель балансировки.

**Обычный Service** даёт **ClusterIP** — виртуальный IP, за которым kube-proxy балансирует на pod-ы. Клиент видит один IP и про отдельные инстансы ничего не знает (это server-side discovery).

У **Headless Service** (`clusterIP: None`) нет виртуального IP. Для Service с селектором DNS возвращает адреса готовых endpoints: A для IPv4 и AAAA для IPv6. Выбор конкретного адреса остаётся у клиента или его библиотеки.

```yaml
# Домен кластера: cluster.local. DNS уже получил состояние Service и endpoints.
# В namespace default StatefulSet payments использует serviceName: payments-headless.
# Оба Pod с app: payments готовы: payments-0 (10.244.1.5), payments-1 (10.244.2.7).
# Какие адреса и цели вернут запросы A и SRV для сервиса и его порта http?
apiVersion: v1
kind: Service
metadata:
  name: payments-headless
  namespace: default
spec:
  clusterIP: None
  selector:
    app: payments
  ports:
    - name: http
      protocol: TCP
      port: 8080
```

```bash
dig +short A payments-headless.default.svc.cluster.local.
# 10.244.1.5
# 10.244.2.7
```

**Зачем нужен:**

1. **Client-side load balancing** — клиент видит все IP и сам решает (gRPC, Java reactive).
2. **StatefulSet-ы** — каждый pod имеет stable DNS name (`payments-0.payments-headless...`), для master-replica топологий (Kafka, Cassandra, MongoDB).
3. **SRV-records** — резолвят `host:port`, удобно для не-стандартных портов.

```bash
dig +short SRV _http._tcp.payments-headless.default.svc.cluster.local.
# Пример: в каждой записи порт 8080 и одна из этих целей:
# payments-0.payments-headless.default.svc.cluster.local.
# payments-1.payments-headless.default.svc.cluster.local.
```

Источники: [Kubernetes DNS и SRV](https://kubernetes.io/docs/concepts/services-networking/dns-pod-service/#srv-records), [сетевой идентификатор StatefulSet](https://kubernetes.io/docs/concepts/workloads/controllers/statefulset/#stable-network-id).

---

## Q23. Как маршрутизируется трафик Kubernetes Service в режимах iptables и IPVS и при замене kube-proxy на Cilium?

```text
Linux. Сравните три независимые конфигурации для одного ClusterIP и одного набора endpoints.
1. Kubernetes 1.36, kube-proxy в режиме iptables.
2. Kubernetes 1.36, kube-proxy в режиме IPVS.
3. Kubernetes 1.36, Cilium 1.20.5 с включённым kubeProxyReplacement.
Какие механизмы направляют новое соединение к backend?
```

<a id="q23-режимы-kube-proxy-iptables--ipvs--ebpf"></a>

На Linux `kube-proxy` следит за Service и EndpointSlice и настраивает перенаправление трафика с виртуального IP сервиса на адрес выбранного backend. Способ настройки зависит от режима.

**Режим `iptables`.** `kube-proxy` создаёт правила netfilter. Например, для `10.96.123.45:80` с тремя равноправными endpoints правила случайно выбирают одну цель и применяют DNAT к её адресу, например `10.244.1.5:8080`. Число правил растёт вместе с числом сервисов и endpoints. Начиная с Kubernetes 1.28 обновления в этом режиме затрагивают только изменившиеся Service и EndpointSlice.

**Режим `ipvs`.** `kube-proxy` использует IPVS вместе с iptables. IPVS ищет виртуальный сервис в хеш-таблице ядра и выбирает backend по настроенному алгоритму, например round-robin, least-connection или source hashing. Этот режим устарел с Kubernetes 1.35. Kubernetes рекомендует переход на `nftables`, в том числе из-за ограничений IPVS при реализации семантики Service.

**Режим `nftables`.** `kube-proxy` управляет правилами через API nftables. Режим рассчитан на более эффективное обновление правил и обработку пакетов на больших кластерах. Для него требуется Linux 5.13 или новее. При миграции учитывают отличия поведения NodePort и правила локального firewall.

**Замена на Cilium.** В конфигурации `kubeProxyReplacement: true` виртуальные IP сервисов обслуживает eBPF datapath Cilium. Например, socket load balancer подставляет адрес backend при вызове `connect()`. Если этот путь отключён для pod-ов, Cilium может выполнить выбор через eBPF на интерфейсе. При совместимых конфигурациях приложение по-прежнему обращается к тому же имени Service и порту.

[Матрица совместимости Cilium 1.20.5](https://docs.cilium.io/en/stable/network/kubernetes/requirements/#kubernetes-version) · [План вывода IPVS](https://kubernetes.io/blog/2026/11/16/ipvs-removal/) · [режимы kube-proxy](https://kubernetes.io/docs/reference/networking/virtual-ips/#proxy-modes), [Cilium без kube-proxy](https://docs.cilium.io/en/stable/network/kubernetes/kubeproxy-free/).

---

## Q24. Discovery в service mesh: Istio Pilot / istiod, Envoy xDS

```mermaid
flowchart TD
    A["Istio в sidecar-режиме. Оба сервиса в mesh. order-service вызывает payments по HTTP по имени Service"]
    A --> B["До обновления: в Kubernetes готовы payments-1 и payments-2"]
    B --> C["Во время трафика: payments-1 теряет готовность, payments-3 становится Ready"]
    C --> D["После обновления: новые вызовы доходят до payments-2 и payments-3. Конфигурация order-service та же"]
    D --> E["Кто передаёт новый список адресов и кто выбирает адрес для запроса?"]
```

В показанном sidecar-режиме Istio оба сервиса входят в mesh. Исходящий Envoy перехватывает HTTP-запрос к имени сервиса. Istiod собирает состояние сервисов и распространяет конфигурацию. Исходящий Envoy по этой конфигурации выбирает endpoint для каждого HTTP-запроса. Для трафика, который прокси обрабатывает как TCP, цель выбирается при установлении соединения.

**Архитектура Istio:**

- **istiod** (Pilot + Citadel + Galley в одном) — control plane.
  - Читает Service / Endpoint / EndpointSlice / VirtualService / DestinationRule из k8s.
  - Преобразует в Envoy-конфиг.
- **Envoy sidecar** в каждом pod-е (injection через mutating webhook).
- **xDS API** (gRPC streaming). Istiod передаёт Envoy конфигурацию кластеров (CDS), endpoints (EDS), listeners (LDS) и маршрутов (RDS).
- **SDS** в Istio 1.32. Локальный Istio agent создаёт ключ и запрос на подпись (CSR). CA в istiod подписывает запрос, а агент выдаёт Envoy сертификат и приватный ключ по SDS.

```mermaid
flowchart LR
    K8sAPI[(K8s API server)] -->|watch Service/Endpoint| ISTIOD[istiod]
    ISTIOD -->|xDS push| E1[Envoy sidecar #1]
    ISTIOD -->|xDS push| E2[Envoy sidecar #2]
    APP1[App #1] --> E1
    E1 --> E2
    E2 --> APP2[App #2]
```

**Что меняется по сравнению с «голым» k8s discovery:**

- **Локальная балансировка в sidecar.** В этой схеме исходящий Envoy направляет запрос на IP выбранного endpoint. Задержка зависит в том числе от обработки в обоих прокси.
- **L7 routing.** Веса `95/5` в `VirtualService` задают доли запросов между `v1` и `v2`. Отдельное правило может отправлять в `v2` закреплённую когорту по заголовку `x-user-cohort`. Если на эту когорту приходится 40% запросов, правило направит в `v2` около 40% трафика.
- **mTLS между sidecar-прокси.** Для показанных участников mesh Auto mTLS выбирает исходящий mTLS, если включён и настройки TLS в `DestinationRule` явно не заданы. `DestinationRule` управляет исходящим TLS. `PeerAuthentication` определяет, принимает ли входящий sidecar открытый трафик или требует mTLS. Для аутентификации используются удостоверения workload (SPIFFE).
- **Observability.** Для проходящих через Envoy запросов доступны метрики и, при соответствующей настройке, распределённая трассировка.

**Цена:** +CPU/memory на каждый pod, сложность config.

[Архитектура Istio](https://istio.io/latest/docs/ops/deployment/architecture/) · [VirtualService, условия и веса маршрутов](https://istio.io/latest/docs/reference/config/networking/virtual-service/) · [Istio, выдача сертификатов по SDS](https://istio.io/latest/docs/concepts/security/#pki) · [Маршрутизация HTTP и TCP](https://istio.io/latest/docs/ops/configuration/traffic-management/traffic-routing/) · [Политики TLS и Auto mTLS](https://istio.io/latest/docs/ops/configuration/traffic-management/tls-configuration/#auto-mtls)

---

## Q25. Managed-реестры в облаке: AWS Cloud Map, GCP Service Directory

Это managed-аналоги Consul / Eureka от облачных провайдеров: реестр как сервис, который не нужно эксплуатировать самому.

**AWS Cloud Map:**

- Регистрация инстансов сервиса с метаданными.
- Резолвинг через DNS (Route 53) ИЛИ HTTP API.
- Интеграция с ECS (auto-registration) / EKS / Lambda.
- Route 53 health check недоступен для private DNS namespace. В примере с ECS состояние задач и проверок контейнеров передаётся в Cloud Map через custom health.
- В примере ECS, если все DNS-записи нездоровы, Route 53 может вернуть до восьми таких записей. Наличие адреса в DNS-ответе само по себе не подтверждает доступность задачи.
- Namespace Cloud Map привязан к региону. Для discovery в нескольких регионах создают namespace в каждом регионе и отдельно определяют, где выполнять поиск. AWS Global Accelerator направляет трафик к поддерживаемым сетевым целям, например к региональным ALB. У таких целей остаются собственные региональные настройки discovery.

**GCP Service Directory:**

- Аналогично — namespace → services → endpoints + metadata.
- Resolve через DNS (Cloud DNS) или REST.
- Автоматическая регистрация сервисов через интеграцию с GKE доступна в Preview. Есть также интеграция с Cloud Run.
- Service Directory не проверяет живость endpoint и не удаляет его по факту исчезновения backend. Удаление выполняет приложение, оркестратор или обслуживающая интеграция.

**Зачем managed:**

- Нет своего operational overhead — HA, backup, patching берёт на себя провайдер.
- Из коробки интеграция с IAM и audit log.
- Стоимость зависит от способа регистрации и вызовов discovery. В Google Cloud регистрация через поддерживаемые автоматические интеграции, например GKE, не тарифицируется. Ресурсы, зарегистрированные через API, и вызовы API тарифицируются отдельно. DNS обслуживается по тарифам Cloud DNS.

**Когда выбирать:** когда команда не хочет сама поднимать и обслуживать Consul / etcd, а экосистема уже cloud-native (ECS / Lambda) — тогда managed-реестр интегрируется почти бесплатно по усилиям.

[AWS Cloud Map, health checks](https://docs.aws.amazon.com/cloud-map/latest/dg/services-health-checks.html) · [ECS service discovery](https://docs.aws.amazon.com/AmazonECS/latest/developerguide/service-discovery.html) · [Google Service Directory, живость endpoints](https://docs.cloud.google.com/service-directory/docs/troubleshooting) · [Cloud Map, региональность namespaces](https://docs.aws.amazon.com/cloud-map/latest/dg/working-with-namespaces.html) · [Global Accelerator, сетевые цели](https://docs.aws.amazon.com/global-accelerator/latest/dg/about-endpoints.html) · [Service Directory для GKE](https://docs.cloud.google.com/service-directory/docs/configuring-sd-for-gke) · [Google Network Pricing, Service Directory](https://cloud.google.com/vpc/network-pricing#service-directory)

---

## Q26. Версионирование через метаданные: canary, blue-green, A/B

```text
У payments-service девять stable-инстансов и один canary. Пулы масштабируются независимо.
При выкладке целевая доля canary около 5% запросов даже после изменения размеров пулов.
В отдельном A/B-тесте один пользователь должен оставаться в той же когорте на протяжении нескольких запросов.
Как использовать сведения о версии для этих двух задач?
```

Реестр умеет хранить при каждом инстансе **метаданные** (версия, track, зона) — и это превращает discovery из простого «найди адрес» в основу для управления трафиком. Зная версию инстанса, LB или клиент может направить часть трафика только на нужные инстансы.

**Метаданные:**

```json
{
  "service": "payments-service",
  "metadata": {
    "version": "2.3.1",
    "track": "canary",
    "zone": "eu-west-1a"
  }
}
```

**Canary deployment:**

- 1 инстанс с `track=canary` среди 9 с `track=stable`.
- Маршрут задаёт веса 95/5 для двух subsets, а внутри каждого subset балансировка выбирает инстанс. Изменение количества инстансов в одном пуле само по себе вес маршрута не меняет.
- Monitoring → если canary ОК → постепенно увеличиваем долю.

**Blue-green:**

- Два набора инстансов: `color=blue` (current production) и `color=green` (new version).
- Все запросы идут в `blue`. На момент переключения — Service selector / route переключается на `green`.

**Canary в Istio 1.32.** В примере Service `payments-service` и оба пула находятся в одном namespace. Селектор Service охватывает оба пула. Pod stable имеют метку `track: stable`, Pod canary имеют `track: canary`. `DestinationRule` связывает метки с subsets, а `VirtualService` задаёт веса.

```yaml
apiVersion: networking.istio.io/v1
kind: DestinationRule
metadata:
  name: payments-service
spec:
  host: payments-service
  subsets:
    - name: v1
      labels:
        track: stable
    - name: v2
      labels:
        track: canary
---
apiVersion: networking.istio.io/v1
kind: VirtualService
metadata:
  name: payments-service
spec:
  hosts: [payments-service]
  http:
    - route:
        - destination: { host: payments-service, subset: v1 }
          weight: 95
        - destination: { host: payments-service, subset: v2 }
          weight: 5
```

**A/B testing.** Для отдельного теста назначение когорты сохраняют между запросами, например вычисляют по стабильному ID пользователя. Доверенный компонент передаёт `x-user-cohort`, а маршрут Istio с `match.headers.x-user-cohort.exact: A` отправляет группу A в `v2`. В простом тесте с двумя когортами маршрут по умолчанию отправляет B в `v1`. Subsets остаются теми же, а в показанном VirtualService список `spec.http` заменяется следующим.

```yaml
http:
  - match:
      - headers:
          x-user-cohort: { exact: A }
    route:
      - destination: { host: payments-service, subset: v2 }
  - route:
      - destination: { host: payments-service, subset: v1 }
```

[Istio, настройка DestinationRule и subsets](https://istio.io/latest/docs/reference/config/networking/destination-rule/#Subset) · [Istio, веса маршрутов](https://istio.io/latest/docs/tasks/traffic-management/traffic-shifting/)

---

## Q27. (!) Что при сетевом разделении происходит с записью и чтением в Eureka, Consul, etcd и ZooKeeper?

<a id="q27--cap-компромиссы-реестров-eureka-ap-vs-consul--etcd--zk-cp"></a>

```text
Клиент и обслуживающий узел находятся в одном сегменте. Этот узел изолирован от двух других голосующих, связь между которыми сохранилась. Обходного пути из сегмента нет.
Клиент регистрирует инстанс и читает список. Сравните запись с подтверждённым коммитом и два режима чтения: линеаризуемое и с допустимым локальным снимком.
В Consul 2.1.0 дополнительно сравните коммит каталога с ответом PUT /v1/agent/service/register от агента в этом сегменте.
У доступного peer Eureka есть локальный список. В ZooKeeper 3.9.4 сервер и клиент используют настройки read-only по умолчанию.
```

В CAP рассматривают конкретную операцию при сетевом разделении. Для записи с кворумным подтверждением и чтения, которое должно учитывать все записи, завершённые до его начала, доступная реплика сама по себе не гарантирует успешный ответ.

| Система | Запись и строгие операции | Чтение списка адресов |
|---------|---------------------------|-----------------------|
| **Eureka** | Локальная регистрация на доступном peer с асинхронной репликацией | Доступный peer может вернуть собственный снимок. Копии могут расходиться (AP-подход) |
| **Consul** | Коммит в каталоге и HTTP-чтение `consistent` требуют связи с кворумом | `stale` допускает отставание, `default` имеет окно возможного устаревания при смене лидера |
| **etcd v3.6** | Запись и линеаризуемое KV-чтение по умолчанию зависят от кворума (CP-компромисс) | `serializable` может вернуть локальное состояние, которое отстаёт от кворума |
| **ZooKeeper** | ZAB согласует записи кворумом | Обычное чтение на обслуживающем узле может отставать |
| **Kubernetes** | Подтверждение записи объекта в стандартном control plane зависит от кворума etcd | CoreDNS отвечает по локальному состоянию из Kubernetes API. Уже синхронизированная копия может отстать при разрыве связи |

В сценарии узел без связи с большинством etcd не сможет подтвердить запись или обслужить линеаризуемое чтение. Чтение в режиме `serializable` может пройти, если доступный узел обслуживает запросы. Доступный peer Eureka тоже может ответить по своему снимку. Если клиент потерял связь со всеми peers, AP-подход не спасёт запрос.

В Consul 2.1.0 агент синхронно пытается передать локальную регистрацию в каталог. Если синхронизация не удалась, агент журналирует ошибку и повторяет попытку позже. `PUT /v1/agent/service/register` при этом может вернуть успех для локальной регистрации, хотя каталог ещё не подтвердил запись.

В ZooKeeper 3.9.4 изолированный сервер может обслуживать локальные чтения без кворума только при включённом на сервере read-only mode и согласии клиента на него. Серверный режим по умолчанию отключён. Обычное чтение с обслуживающей реплики может отставать и при работающем кворуме. Вызов `sync` перед чтением сам по себе не даёт строгой гарантии свежести.

Клиентский кеш и фильтрация по наблюдаемому состоянию помогают discovery пережить короткое отставание. Для distributed lock и leader election требуются операции с согласованным порядком, например кворумные записи или транзакции. Решение о владении блокировкой по устаревшему кешу может допустить двух владельцев.

Источники: [Eureka](https://github.com/Netflix/eureka/wiki/Eureka-at-a-glance), [Consul Consistency Modes](https://developer.hashicorp.com/consul/api-docs/features/consistency), [гарантии etcd](https://etcd.io/docs/v3.6/learning/api_guarantees/), [Consul 2.1.0, синхронизация агента](https://github.com/hashicorp/consul/blob/v2.1.0/agent/agent_endpoint.go#L744), [ZooKeeper 3.9.4, гарантии чтения](https://zookeeper.apache.org/doc/r3.9.4/zookeeperInternals.html), [ZooKeeper 3.9.4, read-only mode](https://zookeeper.apache.org/doc/r3.9.4/zookeeperAdmin.html), [CoreDNS Kubernetes Plugin](https://coredns.io/plugins/kubernetes/).

---

## Q28. Discovery как single point of failure — анти-паттерн и защита

Discovery лежит на критическом пути каждого межсервисного вызова, поэтому соблазнительно сделать его обязательным — и тем самым превратить в single point of failure.

**Анти-паттерн:** «реестр недоступен → весь сервис лёг». Особенно опасен, когда:

- Клиент не кеширует — каждый запрос идёт через registry.
- Registry развёрнут в одном инстансе, без HA.
- Регистрация блокирующая — pod не стартует, пока не зарегистрировался в реестре.
- Heartbeat блокирующий — основной поток приложения завис на отправке heartbeat и не делает полезной работы.

**Защита:**

1. **Cluster registry** (3-5 nodes, не один).
2. **Локальный снимок на клиенте.** Eureka 2.0.6 держит его в памяти. Для холодного старта во время отказа нужен отдельно настроенный резервный источник, например снимок на диске с проверяемым сроком давности.
3. **Stale OK.** Разрешённые операции могут использовать последний подтверждённый список, пока его возраст с момента последнего подтверждения актуальности меньше заданного лимита. Когда лимит исчерпан, нужен проверенный резервный источник или контролируемый отказ.
4. **Async heartbeat** — отдельный поток / event-loop, не блокирует основной workflow.
5. **Lazy registration** — pod становится ready после первого успешного health-check, не обязательно после registration.
6. **Multi-registry / fallback DNS.** Если Eureka недоступна, резервом может быть DNS A-запись. Если у операции есть требование к свежести, резерв тоже должен позволять её подтвердить. Новый DNS TTL сам по себе свежесть списка не подтверждает.
7. **Circuit breaker на запросах к registry**.

**Авария Facebook 4 октября 2021 года.** Команда обслуживания отключила глобальную backbone-сеть. Авторитетные DNS-серверы потеряли связь с дата-центрами и отозвали анонсы BGP. Сами DNS-серверы продолжали работать, но стали недостижимы, а потеря DNS затронула внутренние инструменты диагностики и восстановления. Поэтому каналы восстановления проектируют с независимым доступом. [Отчёт Meta](https://engineering.fb.com/2021/10/05/networking-traffic/outage-details/)

---

## Q29. Spring Cloud DiscoveryClient — абстракция

```text
Сервису заказов нужны две операции: получить адреса и метаданные инстансов payments, затем выбрать один адрес для HTTP-вызова.
В тестовом окружении адреса даёт Consul, в другом окружении Eureka. Код приложения должен работать с обоими.
Какая часть Spring Cloud отвечает за каждую операцию?
```

Spring Cloud предоставляет единый интерфейс `DiscoveryClient` для получения списка инстансов. При смене реестра вызов `getInstances` сохраняется. В конфигурации окружения задают соответствующий стартер, адрес реестра или API, права и учётные данные для доступа, а также правила регистрации и проверки здоровья.

```java
@RestController
public class PaymentsResolver {

    private final DiscoveryClient discoveryClient;

    public PaymentsResolver(DiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
    }

    @GetMapping("/instances")
    public List<ServiceInstance> instances() {
        return discoveryClient.getInstances("payments-service");
    }
}
```

`ServiceInstance` даёт `getHost()`, `getPort()`, `getMetadata()`, `getUri()`.

**Включение.** В Spring Cloud Commons `@EnableDiscoveryClient` опциональна уже в 2.2.9. Для обычной автоконфигурации нужна реализация discovery в classpath. Например, для Consul задают адрес агента, ACL-токен при включённых ACL и параметры health check. Для Eureka настраивают `eureka.client.serviceUrl.defaultZone`, доступ к серверу и при необходимости передачу состояния Actuator. [Spring Cloud Commons 2.2.9](https://docs.spring.io/spring-cloud-commons/docs/2.2.9.RELEASE/reference/html/#spring-cloud-discoveryclient) · [Spring Cloud Consul](https://docs.spring.io/spring-cloud-consul/reference/discovery.html) · [Spring Cloud Netflix](https://docs.spring.io/spring-cloud-netflix/reference/spring-cloud-netflix.html)

**Реализации:**

- `spring-cloud-starter-netflix-eureka-client`
- `spring-cloud-starter-consul-discovery`
- `spring-cloud-starter-kubernetes-client`. В Spring Cloud Kubernetes 5.1.0 `DiscoveryClient` по умолчанию использует `Endpoints`. Для чтения `EndpointSlice` включите `spring.cloud.kubernetes.discovery.use-endpoint-slices=true`. Кластер должен поддерживать этот API, а учётной записи приложения нужны права RBAC `get`, `list`, `watch` на `endpointslices` в группе `discovery.k8s.io` в нужных пространствах имён. [Spring Cloud Kubernetes 5.1.0, Endpoint Slices](https://docs.spring.io/spring-cloud-kubernetes/reference/discovery-client.html#endpoint-slices)
- `spring-cloud-starter-zookeeper-discovery`
- `spring-cloud-starter-alibaba-nacos-discovery`

**Интеграция с LoadBalancer.** Для этого примера в classpath должна быть реализация Spring Cloud LoadBalancer, например из `spring-cloud-starter-loadbalancer`. В примере приложение объявляет бин `RestTemplate` и использует его для вызова по имени сервиса. В Spring Framework 7 `RestTemplate` помечен как устаревший. В новом коде используйте `RestClient`, созданный через бин `RestClient.Builder` с `@LoadBalanced`. [Spring Framework, REST Clients](https://docs.spring.io/spring-framework/reference/integration/rest-clients.html#rest-resttemplate) · [Spring Cloud Commons, балансировка RestClient](https://docs.spring.io/spring-cloud-commons/reference/spring-cloud-commons/common-abstractions.html#rest-client-loadbalancer-client)

```java
@Bean
@LoadBalanced
public RestTemplate restTemplate() {
    return new RestTemplate();
}

// В вызывающем компоненте внедрён бин с @LoadBalanced.
String response = restTemplate.getForObject("http://payments-service/pay", String.class);
```

Интерсептор `@LoadBalanced` передаёт имя `payments-service` в `BlockingLoadBalancerClient`. В обычной конфигурации список для выбора приходит из `DiscoveryClient`. LoadBalancer выбирает один инстанс, и запрос уходит на его адрес. [Spring Cloud Commons, балансировка RestTemplate](https://docs.spring.io/spring-cloud-commons/reference/spring-cloud-commons/common-abstractions.html#rest-template-loadbalancer-client)

---

## Q30. Какие гарантии у операций с Consul, Eureka, etcd, ZooKeeper и K8s DNS при сетевом сбое?

<a id="q30-сравнительная-таблица-consul-vs-eureka-vs-etcd-vs-zookeeper-vs-k8s-dns"></a>

```text
Сравните независимые сетевые сбои. Запросы корректны, доступ разрешён.
1. Доступный клиенту узел Consul, etcd или ZooKeeper отрезан от кворума, другого пути к нему нет. Рабочий peer Eureka доступен клиенту, но изолирован от других peers.
2. Сравните подтверждение записи в реестр и чтение списка. Для Consul 2.1.0 рассмотрите коммит каталога, PUT /v1/agent/service/register на локальном агенте того же сегмента и чтения consistent и stale на доступном сервере. Для etcd 3.6 сравните обычное KV-чтение и serializable. Для Eureka возьмите локальный API peer, для ZooKeeper 3.9.4 обычное чтение с настройками read-only по умолчанию.
3. CoreDNS успел получить EndpointSlice headless Service с адресом 10.244.1.5. Затем реплика потеряла связь с Kubernetes API и осталась запущенной. В доступной части control plane удаление адреса подтверждено. Запрос направлен той же DNS-реплике после истечения кешированного DNS-ответа.
Что может подтвердиться, какие чтения могут вернуть данные и от чего зависит свежесть DNS-ответа?
```

Сравним запись в реестр, получение адресов, реакцию на падение инстанса и сложность эксплуатации. В Kubernetes запись объекта в API и DNS-запрос к CoreDNS идут разными путями.

| Критерий | **Consul** | **Eureka** | **etcd** | **ZooKeeper** | **K8s DNS (CoreDNS + Service)** |
|----------|-----------|-----------|---------|---------------|--------------------------------|
| **Запись или строгое чтение** | Коммит каталога и HTTP-режим `consistent` через кворум. Ответ агента о локальной регистрации может предшествовать коммиту | Локальная регистрация, асинхронная репликация | Запись и линеаризуемое KV-чтение через живой кворум | Кворумные записи, обычные чтения с локальной реплики | Запись объекта через Kubernetes API зависит от кворума etcd |
| **Получение списка адресов** | `consistent` проверяет лидерство с кворумом, `stale` допускает ответ отставшего сервера | Снимки peers могут расходиться | `serializable` может отставать | Чтение с обслуживающей реплики может отставать. Без кворума действуют условия read-only из Q27 | DNS-ответ из локального состояния CoreDNS, полученного через Kubernetes API |
| **Репликация записей** | Raft | peer-to-peer async | Raft | ZAB | Raft в etcd для объектов Kubernetes |
| **Interface** | HTTP API + DNS | HTTP REST | gRPC | custom TCP (Jute) | DNS + k8s API |
| **Обновление данных discovery** | blocking query (long-poll) | delta + periodic fetch | streaming gRPC | watch | CoreDNS наблюдает Service и EndpointSlice через Kubernetes API |
| **Признак доступности** | HTTP / TCP / TTL / gRPC / script | TTL (heartbeat) | TTL via lease | ephemeral znode (session) | готовность endpoint, которую публикует control plane |
| **От чего зависит задержка исключения** | Интервалы и пороги health check | Срок lease, eviction и обновление клиентского снимка | Истечение lease и доставка watch | Истечение сессии и доставка watch | Readiness, обновление EndpointSlice, доставка изменений и DNS-кеши |
| **Multi-DC** | нативно (WAN gossip) | через federation, сложно | Один межрегиональный кластер с общим кворумом или перенос данных между независимыми кластерами через `etcdctl make-mirror` | observers / cross-DC ensemble | через cluster federation |
| **KV store** | да | нет | да (primary) | да (через znode data) | через ConfigMap (косвенно) |
| **mTLS / security** | встроено (Consul Connect) | basic auth | TLS / RBAC | SASL / Kerberos | нативно (k8s RBAC + ServiceAccount) |
| **Operational** | средний | низкий | средний | высокий (JVM) | низкий (всё managed platform-ом) |
| **Когда выбирать** | service mesh + secrets + multi-DC | JVM-моноязык, AP важно | k8s, secrets, leader-election | legacy Kafka / HBase | k8s-native стек |
| **Когда НЕ выбирать** | если нужен AP | вне Netflix-style | не для high-write | новые проекты | вне Kubernetes |

В одном межрегиональном кластере etcd запись подтверждает общий кворум. У независимых кластеров кворумы отдельные. В etcd 3.6.0 `etcdctl make-mirror` записывает ключ и значение в целевой кластер через `Put` без исходной аренды. Удаление передаётся отдельным событием. Если связь оборвётся до передачи удаления, копия адреса может остаться в целевом кластере после истечения аренды в исходном. [etcd 3.6, межрегиональный кластер](https://etcd.io/docs/v3.6/faq/#does-etcd-work-in-cross-region-or-cross-data-center-deployments) · [etcd 3.6.0, реализация make-mirror](https://github.com/etcd-io/etcd/blob/v3.6.0/etcdctl/ctlv3/command/make_mirror_command.go#L160-L209)

В заданном меньшинстве Consul, etcd и ZooKeeper не могут подтвердить коммит. Локальный агент Consul может вернуть успех для `PUT /v1/agent/service/register`, хотя каталога изменение ещё не достигло. Чтение Consul `consistent` и линеаризуемое чтение etcd требуют связи с кворумом. Чтения `stale` и `serializable` могут вернуть локальный снимок доступного сервера. Peer Eureka может принять регистрацию локально и вернуть свой список. Обычное чтение ZooKeeper на изолированном сервере при заданных настройках недоступно. При работающем ансамбле чтение с обслуживающей реплики может отставать. [Consul 2.1.0, ответ агента](https://github.com/hashicorp/consul/blob/v2.1.0/agent/agent_endpoint.go#L1238-L1254) · [Режимы Consul](https://developer.hashicorp.com/consul/api-docs/features/consistency) · [Гарантии etcd 3.6](https://etcd.io/docs/v3.6/learning/api_guarantees/) · [ZooKeeper 3.9.4, read-only](https://zookeeper.apache.org/doc/r3.9.4/zookeeperAdmin.html)

В примере CoreDNS может снова вернуть `10.244.1.5` после истечения DNS TTL. Реплика сформирует ответ из своего состояния EndpointSlice, в котором адрес ещё присутствует. При запуске без первичной синхронизации kubernetes-плагин после `startup_timeout` может вернуть `SERVFAIL` для ещё не синхронизированной записи. Свежесть DNS зависит от последнего состояния Service и EndpointSlice, полученного через API, и от кешей на пути ответа. DNS TTL задаёт время кеширования ответа, а возраст исходного снимка может быть больше. [Документация CoreDNS](https://coredns.io/plugins/kubernetes/#startup).

**Эмпирическое правило выбора:**

- **В Kubernetes** → Kubernetes Service + CoreDNS + (опционально service mesh для L7).
- **Гибридное окружение / VM + K8s** → Consul.
- **Чистая JVM, моноязык, нужна максимальная availability** → Eureka.
- **Coordination + leader election + config** → etcd / ZooKeeper.
- **Cloud-native managed** → AWS Cloud Map / GCP Service Directory.

---

## See also

- [`microservices-interview.md`](microservices-interview.md) — общие паттерны микросервисов, контекст для discovery.
- [`distributed-systems-interview.md`](distributed-systems-interview.md) — consensus (Raft, Paxos, ZAB), gossip, CAP.
- [`load-balancing-interview.md`](load-balancing-interview.md) — L4 / L7 LB, round-robin, weighted, locality-aware — что выбирает клиент / sidecar.
- [`api-gateway-interview.md`](api-gateway-interview.md) — gateway тоже использует discovery, чтобы знать downstream-инстансы.
- [`cap-theorem-interview.md`](cap-theorem-interview.md) — теорема CAP, объяснение CP vs AP в контексте registry.
- [`resilience-patterns-interview.md`](resilience-patterns-interview.md) — circuit breaker, retry, fallback — как защищаться от stale entries.
- [`dns-interview.md`](dns-interview.md) — DNS как нижний слой discovery, TTL, SRV-records.
- [`../frameworks/spring/spring-cloud-interview.md`](../frameworks/spring/spring-cloud-interview.md) — Spring Cloud DiscoveryClient, LoadBalancer, Eureka / Consul стартеры.
- [`../system-design/system-design-interview.md`](../system-design/system-design-interview.md) — discovery как часть end-to-end архитектуры в system design.
