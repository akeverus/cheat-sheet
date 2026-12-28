---
title: "Вопросы на собеседовании: Обратный прокси"
description: "Nginx, HAProxy, Envoy, Traefik как обратный прокси; SSL termination, кеширование, rate limiting, sticky session; разница с load balancer."
tags:
  - interview
  - architecture
  - reverse-proxy
type: "interview"
difficulty: "intermediate"
aliases:
  - "Reverse proxy interview"
  - "Reverse proxy собеседование"
  - "Nginx HAProxy Envoy"
  - "Обратный прокси"
updated: "2026-05-21"
---

# Вопросы на собеседовании: Обратный прокси

`Reverse proxy` — серверный посредник, принимающий запросы от клиентов и проксирующий их к одному или нескольким upstream-backendам, скрывая их топологию. На L7 он становится точкой, где живут `TLS termination`, `caching`, `rate limiting`, `header rewriting`, `routing` по URL/host и `sticky session`. В современных архитектурах reverse proxy — это `Nginx`, `HAProxy`, `Envoy`, `Traefik`, а также `sidecar`-прокси в service mesh.

Дата последнего обновления: 2026-05-21

**Ключевая идея:** клиент видит один публичный endpoint (`https://api.example.com`), за которым может стоять любое количество сервисов на разных портах, языках и стендах. Прокси берёт на себя кросс-функциональные требования (`security`, `observability`, `traffic control`), которые иначе пришлось бы дублировать в каждом сервисе.

## Полезные ссылки

### Официальная документация

- [Nginx — ngx_http_proxy_module](https://nginx.org/en/docs/http/ngx_http_proxy_module.html) — `proxy_pass`, `proxy_cache`, `proxy_set_header`
- [Nginx — ngx_http_upstream_module](https://nginx.org/en/docs/http/ngx_http_upstream_module.html) — `upstream`-блоки, балансировка
- [Nginx — limit_req_module](https://nginx.org/en/docs/http/ngx_http_limit_req_module.html) — rate limiting на leaky bucket
- [HAProxy Configuration Manual](https://docs.haproxy.org/) — `frontend`/`backend`/`acl`/`stick-table`
- [Envoy Proxy Documentation](https://www.envoyproxy.io/docs/envoy/latest/) — `listeners`, `filters`, `xDS`
- [Traefik Documentation](https://doc.traefik.io/traefik/) — провайдеры (`Docker`, `Kubernetes`), labels-based config

- [NGINX release notes](https://nginx.org/en/CHANGES)
- [NGINX real IP](https://nginx.org/en/docs/http/ngx_http_realip_module.html)
- [RFC 7239, Forwarded](https://www.rfc-editor.org/rfc/rfc7239.html)
- [RFC 9111, HTTP Caching](https://www.rfc-editor.org/rfc/rfc9111.html)
- [RFC 9112, HTTP/1.1](https://www.rfc-editor.org/rfc/rfc9112.html)
- [HAProxy 3.2, configuration](https://docs.haproxy.org/3.2/configuration.html)
- [Envoy 1.37, xDS](https://www.envoyproxy.io/docs/envoy/v1.37.0/api-docs/xds_protocol)
- [Envoy 1.37, HTTP local rate limit](https://www.envoyproxy.io/docs/envoy/v1.37.0/configuration/http/http_filters/local_rate_limit_filter)
- [Istio, traffic management](https://istio.io/latest/docs/concepts/traffic-management/)
- [Istio, tracing FAQ](https://istio.io/latest/about/faq/#distributed-tracing)
- [Traefik Proxy 3.6, Docker provider](https://doc.traefik.io/traefik/v3.6/reference/install-configuration/providers/docker/)
- [NGINX HTTP/3](https://nginx.org/en/docs/http/ngx_http_v3_module.html)
- [NGINX WebSocket](https://nginx.org/en/docs/http/websocket.html)
- [gRPC over HTTP/2](https://grpc.github.io/grpc/core/md_doc__p_r_o_t_o_c_o_l-_h_t_t_p2.html)
- [NGINX gRPC module](https://nginx.org/en/docs/http/ngx_http_grpc_module.html)
- [NGINX HTTP core](https://nginx.org/en/docs/http/ngx_http_core_module.html)
- [NGINX limit_conn](https://nginx.org/en/docs/http/ngx_http_limit_conn_module.html)
- [NGINX HTTP SSL](https://nginx.org/en/docs/http/ngx_http_ssl_module.html)
- [ngx_brotli](https://github.com/google/ngx_brotli)
- [NGINX sub_filter](https://nginx.org/en/docs/http/ngx_http_sub_module.html)
- [NGINX access log](https://nginx.org/en/docs/http/ngx_http_log_module.html)
- [W3C Trace Context](https://www.w3.org/TR/trace-context/)

### Статьи и руководства

- [Baeldung — Reverse Proxy Pattern](https://www.baeldung.com/cs/reverse-proxy-vs-load-balancer) — отличие от LB
- [Cloudflare — What is a reverse proxy?](https://www.cloudflare.com/learning/cdn/glossary/reverse-proxy/) — базовое объяснение
- [NGINX Plus — Connection Processing](https://docs.nginx.com/nginx/admin-guide/web-server/connection-processing/) — event loop, worker tuning
- [Envoy — Architecture overview](https://www.envoyproxy.io/docs/envoy/latest/intro/arch_overview/intro/intro) — filter chain, threading
- [HAProxy blog — Stick Tables](https://www.haproxy.com/blog/introduction-to-haproxy-stick-tables) — sticky sessions и rate limiting

## Содержание

### Основы

- [Q1. (!) Что такое reverse proxy и зачем он нужен?](#q1--что-такое-reverse-proxy-и-зачем-он-нужен)
- [Q2. (!) Reverse proxy vs forward proxy — в чём разница?](#q2--reverse-proxy-vs-forward-proxy--в-чём-разница)
- [Q3. (!) Reverse proxy vs Load Balancer — где грань?](#q3--reverse-proxy-vs-load-balancer--где-грань)
- [Q4. Основные функции reverse proxy](#q4-основные-функции-reverse-proxy)
- [Q5. (!) Проброс клиентских заголовков: `X-Forwarded-For`, `X-Real-IP`, `X-Forwarded-Proto`](#q5--проброс-клиентских-заголовков-x-forwarded-for-x-real-ip-x-forwarded-proto)

### Nginx

- [Q6. (!) Nginx как reverse proxy: `upstream` и `proxy_pass`](#q6--nginx-как-reverse-proxy-upstream-и-proxy_pass)
- [Q7. Nginx `proxy_cache` — как работает кеш?](#q7-nginx-proxy_cache--как-работает-кеш)
- [Q8. (!) Nginx `limit_req` — rate limiting на leaky bucket](#q8--nginx-limit_req--rate-limiting-на-leaky-bucket)
- [Q9. Nginx `worker_processes` и `worker_connections` — production-тюнинг](#q9-nginx-worker_processes-и-worker_connections--production-тюнинг)
- [Q10. Trailing slash и `proxy_pass` — известный gotcha](#q10-trailing-slash-и-proxy_pass--известный-gotcha)

### HAProxy

- [Q11. (!) Структура конфига HAProxy: `frontend`, `backend`, `ACL`](#q11--структура-конфига-haproxy-frontend-backend-acl)
- [Q12. (!) HAProxy `stick-table` — sticky sessions и rate limiting](#q12--haproxy-stick-table--sticky-sessions-и-rate-limiting)
- [Q13. Health-проверки backendов: активные vs пассивные](#q13-health-проверки-backendов-активные-vs-пассивные)

### Envoy и Traefik

- [Q14. (!) Envoy: filter chain и xDS API](#q14--envoy-filter-chain-и-xds-api)
- [Q15. Envoy как sidecar в service mesh](#q15-envoy-как-sidecar-в-service-mesh)
- [Q16. Traefik: автодискавери через labels](#q16-traefik-автодискавери-через-labels)
- [Q17. (!) Сравнение: Nginx vs HAProxy vs Envoy vs Traefik](#q17--сравнение-nginx-vs-haproxy-vs-envoy-vs-traefik)

### SSL/TLS

- [Q18. (!) SSL termination vs SSL passthrough — где расшифровывать HTTPS?](#q18--ssl-termination-vs-ssl-passthrough--где-расшифровывать-https)
- [Q19. mTLS на reverse proxy](#q19-mtls-на-reverse-proxy)
- [Q20. (!) Привязка сессии (sticky session): cookie, IP-hash, JWT-based](#q20--привязка-сессии-sticky-session-cookie-ip-hash-jwt-based)

### HTTP-протоколы

- [Q21. (!) HTTP/1.1, HTTP/2, HTTP/3 — поддержка upstream/downstream](#q21--http11-http2-http3--поддержка-upstreamdownstream)
- [Q22. Проксирование WebSocket — заголовок `Upgrade` и long-lived соединения](#q22-проксирование-websocket--заголовок-upgrade-и-long-lived-соединения)
- [Q23. Проксирование gRPC — HTTP/2 от клиента до backendа](#q23-проксирование-grpc--http2-от-клиента-до-backendа)
- [Q24. Connection pooling и keepalive к upstream](#q24-connection-pooling-и-keepalive-к-upstream)

### Кеширование и rate limiting

- [Q25. Кеширование статики и динамики, cache hit ratio](#q25-кеширование-статики-и-динамики-cache-hit-ratio)
- [Q26. Сжатие ответов: gzip vs brotli](#q26-сжатие-ответов-gzip-vs-brotli)
- [Q27. Request/response transformation на L7](#q27-requestresponse-transformation-на-l7)

### Production tuning

- [Q28. (!) Slowloris и slow client — как защититься?](#q28--slowloris-и-slow-client--как-защититься)
- [Q29. Chunked encoding и буферизация ответов](#q29-chunked-encoding-и-буферизация-ответов)
- [Q30. Наблюдаемость прокси: access log, метрики, distributed tracing](#q30-наблюдаемость-прокси-access-log-метрики-distributed-tracing)

---

## Q1. (!) Что такое reverse proxy и зачем он нужен?

```text
Публичный https://api.example.com принимает запросы клиентов. Внутренние API, авторизация и поиск слушают на отдельных адресах, которые недоступны клиентам. Команда хочет менять внутренние адреса без обновления клиентов. Какую роль играет общий вход?
```

```mermaid
flowchart LR
    C["Клиент"] -->|HTTPS| A["api.example.com"]
    A --> B["Внутренний API"]
    A --> D["Внутренняя авторизация"]
    A --> E["Внутренний поиск"]
```

Обратный прокси принимает HTTP-запросы или TCP-соединения от клиентов и передаёт их одному или нескольким backend-сервисам. Для клиента публичной точкой входа служит прокси. В этой схеме клиент подключается к публичному адресу прокси, а доступ к backend ограничивает сеть. Само наличие прокси не закрывает другие сетевые пути.

```mermaid
flowchart LR
    C1[Client A] -->|HTTPS :443| RP[Reverse Proxy<br/>Nginx / HAProxy / Envoy]
    C2[Client B] -->|HTTPS :443| RP
    RP -->|HTTP :8080| B1[Backend service-api]
    RP -->|HTTP :9000| B2[Backend service-auth]
    RP -->|HTTP :3000| B3[Backend service-search]
```

**Зачем нужен:**

- **Скрытие топологии backendов** — клиент знает один URL, а внутренняя структура (порты, языки, K8s-pods) меняется без редеплоя клиентов.
- **TLS termination** — сертификаты живут в одном месте, а backend-ы работают по plain HTTP внутри доверенной сети VPC.
- **Кросс-функциональные требования** — `caching`, `compression`, `rate limiting`, `auth` вынесены из сервисов в прокси, чтобы не дублировать их в каждом языке и фреймворке.
- **Безопасность** — `WAF`, фильтрация атак, ограничение по IP, защита от `Slowloris` и `DDoS` на L7.
- **Наблюдаемость** — единая точка для access-log, метрик и distributed tracing.

Суть в том, что все эти задачи сквозные: без прокси их пришлось бы реализовывать в каждом сервисе. А значит — по-разному, с разным качеством и разными дырами в безопасности. Прокси собирает их в одном месте и применяет единообразно ко всему трафику.

## Q2. (!) Reverse proxy vs forward proxy — в чём разница?

```text
A: браузеры сотрудников отправляют через посредника запросы к разным внешним сайтам. B: участники интернета открывают shop.example.com, за которым посредник передаёт запросы внутренним сервисам. Определите роль посредника в A и B.
```

Оба термина содержат слово «прокси», но направление и цель противоположны.

| Аспект | Forward proxy | Reverse proxy |
|---|---|---|
| **Кого защищает/скрывает** | Клиента от интернета | Сервер от клиентов |
| **Сторона** | Стоит у клиента (или его сети) | Стоит перед серверами |
| **Знание клиента** | Клиент или его сеть направляют исходящий трафик через посредника | Клиент обращается к публичному URL сервиса |
| **Типичные задачи** | Корпоративный фильтр и кеширование исходящего трафика | TLS termination, балансировка, кеш статики, WAF |
| **Примеры** | `Squid`, корпоративный HTTP proxy | `Nginx`, `HAProxy`, `Envoy`, `Cloudflare` |

**Аналогия:** forward proxy — это «секретарь, который звонит за вас наружу». Reverse proxy — это «ресепшн, который принимает посетителей и направляет их в нужный кабинет».

С точки зрения HTTP-протокола они выглядят почти одинаково: TCP-соединение к промежуточному серверу, который дальше открывает соединение к origin. Разница в том, **кто кому что доверяет** и где находится конфигурация маршрутизации.

## Q3. (!) Reverse proxy vs Load Balancer — где грань?

```text
Узел A распределяет TCP-соединения между двумя узлами B. Каждый B завершает HTTPS, читает HTTP, обслуживает /assets из кеша, а /orders направляет в один сервис заказов. Какие роли выполняют A и B?
```

```mermaid
flowchart LR
    C["Клиент"] --> A["A"]
    A --> B1["B, экземпляр 1"]
    A --> B2["B, экземпляр 2"]
    B1 --> S["Сервис заказов"]
    B2 --> S
```

Грань размытая: на практике большинство современных reverse proxy умеют балансировать, а большинство load balancer'ов работают как reverse proxy. Различие — в акценте.

```mermaid
flowchart LR
    subgraph LB[Load Balancer]
        LB1[Распределение трафика<br/>между N серверами<br/>+ health-check]
    end
    subgraph RP[Reverse Proxy]
        RP1[TLS termination<br/>Caching<br/>Routing по URL<br/>Header rewriting<br/>Rate limiting]
    end
    subgraph BOTH[Пересечение]
        BOTH1[Nginx / HAProxy / Envoy<br/>делают и то и другое]
    end
    LB --> BOTH
    RP --> BOTH
```

| Чистый load balancer | Чистый reverse proxy |
|---|---|
| Цель — распределить нагрузку | Цель — добавить функции на L7 |
| Часто L4 (TCP/UDP), не разбирает HTTP | В HTTP-режиме понимает L7, в TCP-режиме может передавать поток |
| Алгоритмы: round-robin, least-conn, hash | Routing по URL/host/header |
| Пример: AWS NLB, IPVS, keepalived | Пример: Nginx с одним backend, кеширующий статику |

NGINX, HAProxy и Envoy могут совмещать HTTP-проксирование с балансировкой. Когда за маршрутом стоит один backend, прокси выполняет посредническую роль. Если один маршрут распределяется по нескольким экземплярам, тот же HTTP-прокси выполняет L7-балансировку. Маршрутизация разных URL в разные сервисы сама по себе ещё не распределяет нагрузку между экземплярами одного сервиса. То есть граница проходит не по продукту, а по конфигурации.

**Когда нужны оба слоя:**

- L4-балансировщик (например, AWS NLB или IPVS) может распределять соединения по входным узлам. Защита от перегрузки определяется отдельными настройками и возможностями провайдера.
- За ним пул L7 reverse proxy (Nginx pods) — они уже делают TLS termination, routing, кеш.
- Дальше application backendы.

См. [load-balancing-interview.md](load-balancing-interview.md) для алгоритмов балансировки и L4/L7 деталей.

## Q4. Основные функции reverse proxy

```text
Внешний API принимает HTTPS. Для /assets нужны кеш и сжатие, для /orders нужен лимит запросов, а запись заказа и расчёт цены обязаны остаться в сервисе. Какие функции можно сосредоточить в одном HTTP-прокси?
```

Список того, что обычно делегируется на reverse proxy в production:

- **TLS termination** завершает клиентское TLS-соединение. К backend можно открыть отдельное HTTP- или HTTPS-соединение.
- **Routing** — выбор backend по `Host`, URL path, header, cookie, geo-IP.
- **Load balancing** — распределение запросов между upstream-серверами (round-robin, least-connections, IP-hash).
- **Caching** — кеш статики и (с оговорками) динамики на основе `Cache-Control`.
- **Compression** — `gzip`/`brotli` на выходе к клиенту.
- **Rate limiting / throttling** — защита backendа от перегрузки и злоупотреблений.
- **Request/response transformation** — переписывание URL, заголовков, тела (rewrite, sub_filter, Lua/Wasm).
- **Authentication / WAF** могут проверять JWT, интегрироваться с OAuth2 и фильтровать HTTP-трафик при наличии подходящего модуля. Валидация заказа и запись остаются задачами сервиса.
- **Header injection** — `X-Forwarded-For`, `X-Request-ID`, trace-headers.
- **Health checks** — active probes к backend-серверам, исключение «упавших».
- **Sticky session** — привязка клиента к одному backendу (cookie, IP-hash).
- **Protocol bridging** — клиент по HTTP/2, backend по HTTP/1.1, или наоборот.
- **Observability** — access log, metrics (Prometheus), distributed tracing (OpenTelemetry).

В Istio sidecar-режиме часть этих функций может выполнять Envoy у pod. Linkerd использует собственный proxy на Rust, а Istio поддерживает и ambient-режим без sidecar на каждом pod.

## Q5. (!) Проброс клиентских заголовков: `X-Forwarded-For`, `X-Real-IP`, `X-Forwarded-Proto`

```text
Клиент с TCP-адресом 203.0.113.42 подключается по HTTPS к публичному edge 10.0.0.10 и присылает X-Forwarded-For: 198.51.100.77 и X-Forwarded-Proto: http.
Далее edge → внутренний прокси 10.0.0.20 → приложение. Оба внутренних участка используют HTTP. У приложения доступ только с 10.0.0.20, у внутреннего прокси только с 10.0.0.10. Адреса обоих прокси известны. Где нормализовать заголовки и какие IP и схема должны дойти до приложения?
```

Forwarded-заголовки описывают исходный HTTP-запрос и цепочку посредников. Приложение видит адрес своего TCP-соседа, поэтому применяет эти данные только за известной границей доверия.

| Заголовок | Назначение в примере |
|---|---|
| `X-Forwarded-For` | Список исходного адреса и адресов уже пройденных прокси |
| `X-Real-IP` | Единственный нормализованный адрес клиента, если прокси задаёт такой контракт |
| `X-Forwarded-Proto` | Схема на публичном участке |
| `X-Forwarded-Host` | Публичное имя, проверенное входным прокси |
| `Forwarded` | Стандартный заголовок RFC 7239 с параметрами `for`, `by`, `proto` и `host` |

На публичном edge NGINX видит исходного TCP-клиента. Для доверенной цепочки он переписывает присланные клиентом поля. Этот фрагмент предполагает отдельный vhost с проверкой публичного имени и прямой вход без внешнего LB.

```nginx
location / {
    proxy_pass http://internal_proxy;
    proxy_set_header Host              $host;
    proxy_set_header X-Forwarded-Host  $host;
    proxy_set_header X-Real-IP         $remote_addr;
    proxy_set_header X-Forwarded-For   $remote_addr;
    proxy_set_header X-Forwarded-Proto $scheme;
    proxy_set_header Forwarded         "";
}
```

Внутренний прокси доступен только с edge. В показанном location модуль real IP не переписывает `$remote_addr`, поэтому `$proxy_add_x_forwarded_for` добавляет фактического TCP-соседа.

```nginx
location / {
    proxy_pass http://app;
    proxy_set_header Host              $host;
    proxy_set_header X-Forwarded-Host  $http_x_forwarded_host;
    proxy_set_header X-Real-IP         $http_x_real_ip;
    proxy_set_header X-Forwarded-For   $proxy_add_x_forwarded_for;
    proxy_set_header X-Forwarded-Proto $http_x_forwarded_proto;
    proxy_set_header Forwarded         "";
}
```

Приложение получает `X-Forwarded-For: 203.0.113.42, 10.0.0.10` и `X-Forwarded-Proto: https`, а TCP-сосед приложения имеет адрес `10.0.0.20`. Схему сохраняют с публичного входа. На внутреннем HTTP-соединении собственная `$scheme` прокси дала бы `http`.

Если перед NGINX уже стоит управляемый прокси, адрес нормализуют по явному списку `set_real_ip_from` и выбранному `real_ip_header`. С `real_ip_recursive on` NGINX берёт последний недоверенный адрес при просмотре цепочки справа. Учитывайте, что после обработки real IP переменная `$remote_addr` уже может содержать восстановленный адрес, а `$realip_remote_addr` хранит исходного TCP-соседа. В приложении обработчик forwarded-заголовков включают вместе с сетевым ограничением входа и политикой доверия. В Spring Boot для поддерживаемых серверов доступны режимы `native` и `framework`, детали доверия зависят от реализации.

## Q6. (!) Nginx как reverse proxy: `upstream` и `proxy_pass`

```text
NGINX OSS 1.30, модули HTTP и TLS. Группа backend содержит два основных сервера и один backup. Выбран prefix location /api/ с proxy_pass http://backend;.
Приходит GET /api/items?limit=2. Запросы к backend идут по HTTP, оба основных сервера доступны. Как связываются location, группа и серверы и что изменится при недоступности одного или обоих основных?
```

Базовый конфиг Nginx как reverse proxy с балансировкой:

```nginx
http {
    upstream backend {
        # Алгоритм: round-robin (default), least_conn, ip_hash, hash <key>
        least_conn;

        server 10.0.1.10:8080 weight=3 max_fails=3 fail_timeout=30s;
        server 10.0.1.11:8080 weight=2 max_fails=3 fail_timeout=30s;
        server 10.0.1.12:8080 backup;  # включится только если основные «упали»

        keepalive 32;  # пул persistent-соединений к upstream
    }

    server {
        listen 443 ssl;
        http2 on;
        server_name api.example.com;

        ssl_certificate     /etc/nginx/certs/api.crt;
        ssl_certificate_key /etc/nginx/certs/api.key;
        ssl_protocols       TLSv1.2 TLSv1.3;

        location /api/ {
            proxy_pass http://backend;
            proxy_http_version 1.1;          # требуется в версиях Nginx до 1.29.7
            proxy_set_header Connection "";  # очистка close
            proxy_set_header Host              $host;
            proxy_set_header X-Real-IP         $remote_addr;
            proxy_set_header X-Forwarded-For   $remote_addr;
            proxy_set_header Forwarded         "";
            proxy_set_header X-Forwarded-Proto $scheme;

            proxy_connect_timeout 5s;
            proxy_send_timeout    60s;
            proxy_read_timeout    60s;
        }
    }
}
```

Фрагмент для прямого публичного входа. Для цепочки прокси см. Q5. `http2 on` требует HTTP/2-модуля на клиентском участке.

**Что здесь важно:**

- `upstream` — пул backend-серверов. Имя (`backend`) используется в `proxy_pass`.
- До Nginx 1.29.7 для HTTP upstream обычно явно задавали `proxy_http_version 1.1` и очищали `Connection`. Начиная с 1.29.7 HTTP/1.1 и upstream keepalive включены по умолчанию; фактическую конфигурацию всё равно проверяют.
- `keepalive 32` задаёт максимум простаивающих соединений на worker, а не предел всех соединений к backend. Начиная с Nginx 1.29.7 значение 32 local действует по умолчанию.
- В примере `GET /api/items?limit=2` сохраняет путь и query. При недоступности одного основного сервера остаётся второй. `backup` используется при недоступности всех основных.
- `fail_timeout=30s` задаёт и окно для `max_fails=3`, и время, в течение которого узел считают недоступным после достижения порога. Критерии неудачной попытки связаны с `proxy_next_upstream`. Без `zone` состояние группы не разделяется между worker-процессами.
- `backup` — резервный сервер, поднимается только когда основные недоступны.

## Q7. Nginx `proxy_cache` — как работает кеш?

```text
NGINX 1.30, общий proxy_cache только для публичных GET. Ключ = схема, метод, host и исходный URI вместе с query, кеш пуст. GET /static/missing.png в t=0 возвращает от origin 404 без Cache-Control, Expires, X-Accel-Expires, Vary и Set-Cookie. proxy_cache_valid 404 1m; inactive=60m. Stale и ревалидация выключены, вытеснения нет.
Что покажет $upstream_cache_status для того же URL в t=0, t=30s и t=70s? Cache bypass и условных запросов нет.
```

Кеш в Nginx устроен так: сами ответы лежат файлами на диске (или tmpfs/SSD), а индекс ключей — в shared memory, общей для всех worker-процессов. При повторном запросе Nginx находит ключ в памяти и отдаёт файл, не трогая backend. Это снимает нагрузку с backendа и режет latency для повторяющихся запросов.

```nginx
http {
    proxy_cache_path /var/cache/nginx
        levels=1:2
        keys_zone=api_cache:100m   # 100MB shared memory для индекса
        max_size=10g               # 10GB на диске
        inactive=60m
        use_temp_path=off;

    server {
        location /static/ {
            proxy_pass http://backend;
            proxy_cache api_cache;
            proxy_cache_key "$scheme$request_method$host$request_uri";
            proxy_cache_valid 200 302 1h;
            proxy_cache_valid 404 1m;
            proxy_cache_use_stale error timeout updating http_500 http_502 http_503 http_504;
            proxy_cache_lock on;          # один запрос на cache miss, остальные ждут
            proxy_cache_revalidate on;    # if-modified-since на revalidation
            add_header X-Cache-Status $upstream_cache_status always;
        }
    }
}
```

**Ключевые директивы:**

- `proxy_cache_key` определяет, какие запросы относятся к одному ключу. Обычный `Vary` разделяет варианты по названным заголовкам без ручного добавления в ключ. При `Vary: *` NGINX по умолчанию не сохраняет ответ.
- `proxy_cache_valid`. TTL по кодам ответа. Приоритет имеют заголовки ответа: сначала `X-Accel-Expires`, а при его отсутствии NGINX учитывает `Expires` и `Cache-Control`. `Set-Cookie` по умолчанию запрещает сохранение ответа.
- `proxy_cache_use_stale` — отдавать stale-копию при ошибках upstream (поведение в духе `stale-if-error`).
- `proxy_cache_lock` сдерживает одновременные обращения к origin при промахе. Один запрос заполняет ключ, другие ждут в пределах `proxy_cache_lock_timeout`. По истечении `proxy_cache_lock_age` может уйти дополнительный запрос.
- `$upstream_cache_status` — `HIT` / `MISS` / `EXPIRED` / `STALE` / `UPDATING` / `BYPASS`.

В сценарии выше статусы в `t=0/30/70s` будут `MISS → HIT → EXPIRED`. `inactive=60m` управляет удалением записей, к которым не обращались, независимо от свежести. Конфигурация выше показывает отдельные политики stale и ревалидации. При ревалидации NGINX использует `If-Modified-Since` и `If-None-Match`, когда есть соответствующий валидатор.

Штатная директива `proxy_cache_purge` относится к коммерческой подписке и поддерживает ключи с завершающим `*`. Инвалидация по прикладному тегу требует отдельной реализации. Для публичной статики часто достаточно менять URL при смене содержимого.

## Q8. (!) Nginx `limit_req` — rate limiting на leaky bucket

```text
Один NGINX 1.30, пустая зона на ключ адреса клиента, rate=10r/s. Действуют limit_req zone=api_per_ip burst=2 nodelay и limit_req_status 429. Четыре запроса с одним ключом учитываются в одну миллисекунду, другие лимиты отсутствуют. Сколько запросов прокси передаст сразу и что получат остальные?
```

`limit_req` ограничивает частоту запросов прямо на прокси — это защищает backend от перегрузки и злоупотреблений ещё до того, как запрос до него дойдёт. В основе лежит алгоритм leaky bucket: запросы «капают» в ведро, утекают с фиксированной скоростью, а переполнение отбрасывается.

```nginx
http {
    # Зона: ключ + размер shared memory + rate
    limit_req_zone $binary_remote_addr zone=api_per_ip:10m rate=10r/s;

    server {
        location /api/ {
            # burst — сколько запросов можно «накопить» поверх rate
            # nodelay — отдавать burst мгновенно, без задержки
            limit_req zone=api_per_ip burst=20 nodelay;
            limit_req_status 429;

            proxy_pass http://backend;
        }
    }
}
```

Для пустой зоны при `burst=2 nodelay` первые три из четырёх запросов проходят сразу, четвёртый получает 429. Без `nodelay` два из принятых запросов ждут, пока освободятся интервалы по 100 мс. В конфиге выше задан более широкий всплеск, `burst=20`.

**Как работает (leaky bucket):**

- Ведро ёмкостью `burst+1` (тут 21 для per-IP).
- Запросы добавляются в ведро, утекают со скоростью `rate` (10/сек).
- При переполнении — HTTP 503 по умолчанию; в примере `limit_req_status 429` меняет ответ на 429.
- `nodelay` — все запросы из burst отдаются сразу, но «накапливаются» в счётчике.

**Подводные камни:**

- **Ключ за вторым прокси.** `$binary_remote_addr` берёт IP клиента так, как его видит Nginx. Если перед Nginx стоит ещё один прокси или LB, все запросы придут с его одного IP — и лимит схлопнет весь трафик в один счётчик. Нужно настроить `real_ip` с доверенными прокси; сырой клиентский `X-Forwarded-For` нельзя брать как доверенный ключ.
- **Память зоны.** Ёмкость зоны `10m` зависит от размера состояния, архитектуры и IPv4/IPv6; документация Nginx приводит ориентиры отдельно для 32- и 64-битных систем. На крупном трафике размер зоны нужно увеличивать, иначе старые записи начнут вытесняться.
- **Лимит локальный, а не глобальный.** Счётчик живёт в памяти одного Nginx. Если за L4 LB стоит несколько независимых инстансов NGINX, суммарный допуск зависит от распределения запросов. Сами зоны не образуют общего строгого счётчика. Для него нужен `Redis`-backed модуль или внешний сервис (`Envoy` + `Ratelimit Service`).

## Q9. Nginx `worker_processes` и `worker_connections` — production-тюнинг

```text
У NGINX 4 worker-процесса по 1024 worker_connections. Для грубой оценки нагрузка распределена поровну, на каждого активного клиента приходится одно занятое upstream-соединение. В расчёте пренебрегите служебными соединениями, FD хватает. Каков ориентир по числу одновременно обслуживаемых клиентов и можно ли из него вывести RPS?
```

Чтобы понимать эти параметры, надо знать архитектуру Nginx: master-процесс + N worker-процессов, и у каждого worker есть основной event loop; на Linux обычно используется epoll. Один поток обслуживает тысячи соединений без блокировки, переключаясь между ними по событиям сокетов. Отсюда два главных параметра: сколько workerов запускать и сколько соединений каждый держит.

```nginx
worker_processes auto;          # число worker выбирается автоматически с учётом CPU
worker_rlimit_nofile 65535;     # ulimit -n на worker

events {
    worker_connections 10240;   # max соединений на worker (clients + upstream)
    use epoll;                  # Linux
    multi_accept on;            # принимать сразу несколько соединений в одном tick
}

http {
    sendfile on;
    tcp_nopush on;
    tcp_nodelay on;

    keepalive_timeout 65s;
    keepalive_requests 1000;

    client_body_timeout   10s;
    client_header_timeout 10s;
    send_timeout          10s;

    # размер буфера на клиента
    client_body_buffer_size 16k;
    client_max_body_size    10m;

    # GZIP
    gzip on;
    gzip_min_length 1024;
    gzip_types text/plain text/css application/json application/javascript;
}
```

**Оценка соединений:** `worker_connections` учитывает и клиентов, и соединения к upstream. Для простой схемы с одним занятым upstream-соединением на клиента оценка близка к `worker_processes × worker_connections / 2`; HTTP/2, keepalive, иная маршрутизация и лимит дескрипторов меняют её. RPS считают отдельно по нагрузочному профилю.

В модели карточки ориентир составляет `4 × 1024 / 2 = 2048` активных клиентов. Это оценка числа соединений. Для RPS нужны частота запросов, время обслуживания и профиль нагрузки.

**Типичные ошибки:**

- `worker_processes 1` на 8-ядерной машине — задействовано одно ядро, остальные простаивают.
- `worker_connections 1024` ограничивает одновременные соединения на worker, а не RPS; реальный предел зависит от времени жизни соединений и upstream.
- Низкий `worker_rlimit_nofile` — новые соединения отвергаются с `EMFILE: Too many open files`, потому что каждое соединение это файловый дескриптор.
- `keepalive_timeout 5s` — клиенты слишком быстро теряют persistent-соединение, и каждый следующий запрос платит за новый TLS handshake.

## Q10. Trailing slash и `proxy_pass` — известный gotcha

```text
Исходный запрос во всех трёх независимых конфигурациях: GET /api/users?active=1.
Выбран обычный prefix location /api/, без rewrite, переменных и других location.
A: proxy_pass http://backend;
B: proxy_pass http://backend/;
C: proxy_pass http://backend/v2/;
Какой путь и query получает upstream в каждом случае?
```

Поведение `proxy_pass` зависит от наличия trailing slash в URL.

```nginx
# Вариант 1: БЕЗ slash после backend — URI передаётся as-is
location /api/ {
    proxy_pass http://backend;
    # Запрос /api/users → http://backend/api/users
}

# Вариант 2: СО slash после backend — префикс location вырезается
location /api/ {
    proxy_pass http://backend/;
    # Запрос /api/users → http://backend/users
}

# Вариант 3: С путём после backend
location /api/ {
    proxy_pass http://backend/v2/;
    # Запрос /api/users → http://backend/v2/users
}
```

Без URI в `proxy_pass` NGINX передаёт исходный URI, если он не был изменён при обработке. С URI в `proxy_pass` он заменяет совпавший префикс нормализованного пути. В карточке результаты A, B и C соответственно `/api/users?active=1`, `/users?active=1` и `/v2/users?active=1`.

**Дополнительно:**

- При переменных в `proxy_pass` правила замены URI отличаются: указанный в директиве URI передаётся как есть. Для таких конфигураций путь проверяют отдельно по документации и тестовым запросом.
- В regex и named location префикс для замены определить нельзя, поэтому используют `proxy_pass` без URI. При `rewrite ... break` в том же проксирующем location дальше передаётся изменённый URI.

## Q11. (!) Структура конфига HAProxy: `frontend`, `backend`, `ACL`

```text
HAProxy 3.2, frontend в mode http, правило для /admin проверяется до правила для gRPC, затем правило для /api/v2. Остальные запросы идут в web_servers.
Запрос имеет path /admin/reports и Content-Type: application/grpc. Обе ACL сработали. Определите, что выбирает первый совпавший use_backend и где задаётся пул серверов.
```

HAProxy — высокопроизводительный L4/L7 прокси, изначально заточенный под балансировку. Его конфиг строится из трёх ключевых блоков: `frontend` принимает трафик, `backend` его обслуживает, `ACL` — именованные условия, которые их связывают.

```haproxy
global
    maxconn 50000
    log /dev/log local0
    daemon

defaults
    mode http
    timeout connect 5s
    timeout client  60s
    timeout server  60s
    option httplog
    option dontlognull

frontend api_https
    bind *:443 ssl crt /etc/haproxy/certs/ alpn h2,http/1.1
    http-request set-header X-Forwarded-Proto https

    # ACL — условия
    acl is_admin path -m reg ^/admin(/|$)
    acl is_api   path -m reg ^/api/v2(/|$)
    acl is_grpc  hdr(content-type) -m reg -i ^application/grpc([+;]|$)

    # use_backend — маршрутизация по ACL
    use_backend admin_servers if is_admin
    use_backend grpc_servers  if is_grpc
    use_backend api_servers   if is_api
    default_backend           web_servers

backend api_servers
    balance leastconn
    option httpchk GET /actuator/health
    http-check expect status 200

    server api1 10.0.1.10:8080 check inter 2s fall 3 rise 2 maxconn 1000
    server api2 10.0.1.11:8080 check inter 2s fall 3 rise 2 maxconn 1000
    server api3 10.0.1.12:8080 check inter 2s fall 3 rise 2 backup

backend admin_servers
    server admin1 10.0.2.10:8080 check

backend grpc_servers
    mode http
    server grpc1 10.0.3.10:50051 check proto h2

backend web_servers
    server web1 10.0.4.10:8080 check
```

В карточке выбирается `admin_servers`: HAProxy берёт первый совпавший `use_backend`. Условия для административного маршрута здесь демонстрируют приоритет. Право доступа к нему проверяется отдельно.

**Ключевые концепции:**

- `frontend` — слушающий endpoint (порт + TLS + ACL + маршрутизация).
- `backend` — пул серверов + алгоритм балансировки + health-check.
- `ACL` — именованное условие на L7 (path, header, cookie, src IP, query).
- `defaults` — настройки, наследуемые всеми frontend/backend (можно переопределить).
- `check`, `inter`, `fall`, `rise` — active health-check: пробить каждые 2 сек, считать «down» после 3 fail, «up» после 2 success.

**Эксплуатация HAProxy:**

- Богаче язык ACL и stick-tables — сложную маршрутизацию и rate limiting описывать удобнее.
- Производительность сравнивают на нужном профиле трафика. В HAProxy есть и кеш, и возможность расширения через Lua.
- Встроенный admin socket с runtime API: `disable server backend/srv1` выводит сервер из ротации без перезагрузки конфига. Для управляемого вывода учитывают состояние длинных соединений и выбранный режим drain.

## Q12. (!) HAProxy `stick-table` — sticky sessions и rate limiting

```text
Два экземпляра HAProxy 3.2, mode http, таблица с ключом src и http_req_rate(10s). stick on src и track-sc0 src настроены, таблицы соединены через peers. Один клиент обращается к обоим прокси. Что хранится для привязки и для лимита и какую гарантию даёт синхронизация счётчиков?
```

`stick-table` — in-memory key-value store, доступный из ACL. Один из самых мощных инструментов HAProxy.

```haproxy
backend app_servers
    # Ключ src IP, до 200k записей, срок бездействия 30 мин, одна метрика частоты
    stick-table type ip size 200k expire 30m store http_req_rate(10s) peers edge_pair

    # Sticky session: запоминаем какой server обслуживал клиента
    stick on src

    # Порог для оценочной частоты запросов за окно 10s
    http-request track-sc0 src
    http-request deny deny_status 429 if { sc_http_req_rate(0) gt 100 }

    server app1 10.0.1.10:8080 check
    server app2 10.0.1.11:8080 check
```

Фрагмент предполагает объявленную секцию `peers edge_pair` и одинаковое соответствие ID серверов адресам на обоих узлах. В примере `stick on src` сохраняет выбор сервера, а `track-sc0 src` привязывает счётчик запросов к записи. Отказ по порогу выполняет отдельное правило. Чтобы считать соединения, `conn_cur` используют с отслеживанием на уровне соединения, как в Q28.

**Что умеет:**

- **Sticky sessions** — привязать клиента к одному backendу по любому ключу (src IP, cookie, header).
- **Rate limiting** — счётчики per-key с временными окнами (`http_req_rate(10s)`).
- **Connection limiting** — `conn_cur` для лимита параллельных соединений.
- **Прикладные счётчики** задаются через general-purpose counters, например `gpc0` и `gpc0_rate`.
- **Репликация** через `peers` передаёт записи между HAProxy при согласованной конфигурации.

**Условия и наблюдаемость:**

- Богаче условия (можно комбинировать с любым ACL).
- `peers` передаёт обновления состояния. В HAProxy 3.2 локальные обновления заменяют удалённые значения без суммирования. По умолчанию `conn_cur` отражает локальные соединения. В сценарии это даёт обмен состоянием, а строгий общий лимит потребовал бы отдельного механизма координации.
- Runtime инспекция: `show table app_servers` в admin socket.

## Q13. Health-проверки backendов: активные vs пассивные

```text
A: HAProxy 3.2 проверяет GET /health каждые 2s, fall 3; три последовательные пробы уже не прошли, клиентских запросов не было.
B: NGINX OSS 1.30, два upstream, без внешних проб; на клиентском запросе первое TCP-соединение к первому upstream завершилось ошибкой до отправки байтов, B доступен, proxy_next_upstream error timeout.
C: тот же NGINX отослал POST без ключа идемпотентности, затем истёк таймаут чтения заголовков ответа; non_idempotent не включён, клиент ответа ещё не видел.
Когда каждый прокси узнаёт об отказе и в каких случаях можно сменить сервер для текущего запроса?
```

Прокси должен знать, какие backend-серверы живы, чтобы не слать им трафик. Есть два подхода: активный — прокси сам периодически проверяет сервер; пассивный — прокси делает выводы из ошибок на реальных клиентских запросах.

| Тип | Active | Passive |
|---|---|---|
| **Кто инициирует** | Прокси сам проверяет backend по расписанию | Прокси анализирует реальные запросы клиентов |
| **Стоимость** | Дополнительные пробы | Не создаёт отдельных проб, но ошибки затрагивают клиентов |
| **Скорость детекта** | Зависит от периода и порога проб | Зависит от трафика и порога ошибок |
| **Точность** | Может пройти даже если backend «полудохлый» | Может ошибочно исключить из-за случайного 5xx |
| **Реакция на «холодный» backend** | Заметит до первого клиентского запроса | Узнаёт только при попытке клиента |

**Nginx (passive):**

```nginx
upstream backend {
    server 10.0.1.10:8080 max_fails=3 fail_timeout=30s;
    server 10.0.1.11:8080 max_fails=3 fail_timeout=30s;
}
```

**Nginx Plus / HAProxy (active):**

```haproxy
backend app
    option httpchk GET /actuator/health
    http-check expect status 200
    server app1 10.0.1.10:8080 check inter 2s fall 3 rise 2
```

В A HAProxy может вывести сервер из ротации до первого запроса клиента. В B NGINX узнаёт о проблеме на клиентской попытке и может обратиться к B: ничего ещё не отправлено upstream и клиенту. В C таймаут после отправки `POST` не говорит, успел ли backend выполнить операцию. По умолчанию NGINX не переводит уже отправленный `POST` на следующий сервер без `non_idempotent`. Без клиентского или прикладного контракта идемпотентности результат остаётся неизвестным. После начала передачи ответа клиенту смена сервера уже не восстановит ответ.

`proxy_connect_timeout` ограничивает установление соединения, а `proxy_send_timeout` и `proxy_read_timeout` измеряют интервалы между операциями записи и чтения. `proxy_next_upstream_tries` и `proxy_next_upstream_timeout` ограничивают повторные попытки, полный пользовательский дедлайн задают отдельно.

**Production-практика:** комбинировать оба. Active даёт быстрый детект «упавшего» pod-а, passive может выявить ошибки, которые не замечает /health, если настроены соответствующие критерии неуспеха.

## Q14. (!) Envoy: filter chain и xDS API

```text
Envoy 1.37, xDS v3 по gRPC. В сетевой цепочке listener установлен HTTP connection manager с HTTP-фильтрами local_ratelimit и router в таком порядке. Лимит допускает запрос GET /v2.
Таблица маршрутов api приходит по отдельной динамической подписке HCM. Кластер service_backend отдельно подписан на список своих endpoint. Оба ресурса поставляются независимо от конфигураций listener и кластера.
Control plane меняет правило /v2 в api и адреса service_backend. Какие фильтры обработают запрос и через какие службы xDS придут изменения?
```

Envoy умеет проксировать TCP и HTTP. В этом примере Envoy 1.37 обрабатывает HTTP на L7 и получает ресурсы через xDS v3.

- **Сетевая цепочка** работает с соединением. HTTP connection manager (HCM) разбирает HTTP и создаёт цепочку HTTP-фильтров для каждого запроса. Два потока одного HTTP/2-соединения проходят лимит отдельно. Если фильтр возвращает локальный отказ, до router запрос не доходит.
- **xDS API** — динамическая конфигурация по gRPC: `LDS` (listeners), `RDS` (routes), `CDS` (clusters), `EDS` (endpoints), `SDS` (secrets).
- **Динамические обновления** применяются без полного рестарта процесса. При изменении listener возможен drain старой конфигурации, а отдельные ресурсы могут обновляться в разное время.
- **HTTP/2 и HTTP/3** настраиваются отдельно на соответствующем участке.
- **Богатая observability** — Prometheus metrics, OpenTelemetry tracing, structured access log из коробки.

```yaml
# Статический аналог listener и cluster для локальной сети
static_resources:
  listeners:
    - name: listener_0
      address:
        socket_address: { address: 127.0.0.1, port_value: 10000 }
      filter_chains:
        - filters:
            - name: envoy.filters.network.http_connection_manager
              typed_config:
                "@type": type.googleapis.com/envoy.extensions.filters.network.http_connection_manager.v3.HttpConnectionManager
                stat_prefix: ingress_http
                http_filters:
                  - name: envoy.filters.http.local_ratelimit
                    typed_config:
                      "@type": type.googleapis.com/envoy.extensions.filters.http.local_ratelimit.v3.LocalRateLimit
                      stat_prefix: http_local_rate_limiter
                      token_bucket:
                        max_tokens: 100
                        tokens_per_fill: 100
                        fill_interval: 1s
                      filter_enabled:
                        default_value: { numerator: 100, denominator: HUNDRED }
                      filter_enforced:
                        default_value: { numerator: 100, denominator: HUNDRED }
                  - name: envoy.filters.http.router
                    typed_config:
                      "@type": type.googleapis.com/envoy.extensions.filters.http.router.v3.Router
                route_config:
                  name: local_route
                  virtual_hosts:
                    - name: backend
                      domains: ["*"]
                      routes:
                        - match: { prefix: "/" }
                          route: { cluster: service_backend }

  clusters:
    - name: service_backend
      connect_timeout: 5s
      type: STRICT_DNS
      lb_policy: LEAST_REQUEST
      typed_extension_protocol_options:
        envoy.extensions.upstreams.http.v3.HttpProtocolOptions:
          "@type": type.googleapis.com/envoy.extensions.upstreams.http.v3.HttpProtocolOptions
          explicit_http_config:
            http2_protocol_options: {}
      load_assignment:
        cluster_name: service_backend
        endpoints:
          - lb_endpoints:
              - endpoint:
                  address:
                    socket_address: { address: backend, port_value: 8080 }
```

В динамической конфигурации HCM поле `rds` с `route_config_name: api` указывает на таблицу маршрутов, а `type: EDS` и `eds_cluster_config` задают источник адресов кластера. Поэтому достаточно обновить `RouteConfiguration` через RDS и `ClusterLoadAssignment` через EDS. Если встроить `route_config` в полученный по LDS listener, менять придётся сам listener. Аналогично встроенный `load_assignment` статического по типу кластера можно обновить вместе с кластером через CDS.

В карточке HTTP-фильтры работают в HTTP connection manager в заданном порядке, сначала локальный лимит, затем router. В приведённом статическом аналоге исчерпание общего для фильтра bucket даёт 429. В примере YAML используется `STRICT_DNS`, поэтому конкретные адреса определяет DNS. xDS-обновления подтверждаются ACK или отклоняются NACK. Единого атомарного переключения всех прокси этот протокол не обещает.

## Q15. Envoy как sidecar в service mesh

```text
Istio в режиме sidecar. Приложение orders успешно вызвало payments по HTTP. Оба pod входят в mesh, оба sidecar перехватывают этот трафик. Для назначения задана PeerAuthentication STRICT, у источника действует DestinationRule с mode: ISTIO_MUTUAL. Приложения сами TLS не устанавливают.
Как проходят HTTP, TLS и обновления конфигурации от control plane? Где разместятся прокси при переходе в ambient?
```

```mermaid
flowchart LR
    subgraph P1["Pod orders"]
        A1["Приложение"]
        P["Контейнер proxy"]
    end
    subgraph P2["Pod payments"]
        R["Контейнер proxy"]
        A2["Приложение"]
    end
    A1 --> P --> R --> A2
    CP["Control plane"] -.-> P
    CP -.-> R
```

В Istio sidecar-режиме выбранные pod получают Envoy-контейнер; настроенный входящий и исходящий трафик проходит через него. Linkerd использует собственный `linkerd2-proxy` на Rust. В Istio ambient-режиме нет Envoy-sidecar у каждого pod.

```mermaid
flowchart LR
    subgraph Pod1[Pod: order-service]
        APP1[App container]
        ENV1[Envoy sidecar]
    end
    subgraph Pod2[Pod: payment-service]
        ENV2[Envoy sidecar]
        APP2[App container]
    end

    APP1 -->|исходящий HTTP| ENV1
    ENV1 -->|mTLS| ENV2
    ENV2 -->|входящий HTTP| APP2

    CP[istiod] -.xDS gRPC.-> ENV1
    CP -.xDS gRPC.-> ENV2
```

**Что даёт sidecar-подход:**

- **mTLS между сервисами** устанавливают прокси при выбранных политиках. `PeerAuthentication` с `STRICT` разрешает на входе только mTLS. Исходящий sidecar инициирует его по `DestinationRule` с `ISTIO_MUTUAL`. Без явной TLS-политики эту роль может выполнить Auto mTLS. Если источник отправит открытый HTTP прямо на вход со `STRICT`, вызов не дойдёт до приложения. TLS заканчивается на принимающем sidecar, который передаёт приложению HTTP. В ambient-режиме роль транспорта выполняет ztunnel на узле, при необходимости L7 обрабатывает waypoint.
- **Retry и timeout** задаются в `VirtualService`, а настройки пула и outlier detection для circuit breaking относятся к `DestinationRule`.
- **Distributed tracing** требует настроенного провайдера телеметрии и передачи контекста приложением между своим входящим и исходящим запросом. Envoy видит оба участка, но связь между ними задаёт приложение.
- **Traffic shifting** позволяет распределять подходящие запросы между версиями по весам или направлять тестовую группу по заголовку.
- **Language-agnostic** — Go-сервис, Java-сервис и Python-сервис получают одинаковый набор фич без изменения кода.

**Цена:** дополнительные RAM/CPU и обработка трафика на каждом pod; величина накладных расходов зависит от нагрузки и настройки. Сложность дебаггинга (`istioctl proxy-config` для просмотра конфига).

См. [microservices-interview.md](microservices-interview.md) для общего контекста service mesh.

## Q16. Traefik: автодискавери через labels

```text
Traefik Proxy 3.6: Docker provider включён, exposedByDefault=false, контейнер доступен в общей сети и слушает 8080. Labels включают traefik.enable=true, Host(api.example.com), порт сервиса 8080 и ссылку на rate-limit middleware, описанный там же. Что приводит к появлению маршрута при запуске контейнера и к его обновлению при замене?
```

`Traefik` — reverse proxy, спроектированный под динамические окружения (Docker, Kubernetes, Consul). Его главная идея: не держать отдельный статический конфиг, а вычитывать маршруты прямо из метаданных платформы (Docker-labels, K8s CRD). Поднял контейнер с нужными labels — маршрут появился сам, без правки конфига и reload.

**Docker labels.** В Traefik Proxy 3.6 включён Docker provider с `exposedByDefault=false`. События Docker приводят к пересборке динамической конфигурации при включённом `watch`. Провайдер читает labels, а Traefik обращается к порту 8080 контейнера по общей сети. Для примера нужны настроенный entry point `websecure` и заранее объявленный ACME resolver `letsencrypt`.

```yaml
# docker-compose.yml
services:
  api:
    image: my-api:1.0
    labels:
      - "traefik.enable=true"
      - "traefik.http.routers.api.rule=Host(`api.example.com`)"
      - "traefik.http.routers.api.entrypoints=websecure"
      - "traefik.http.routers.api.service=api"
      - "traefik.http.routers.api.tls=true"
      - "traefik.http.routers.api.tls.certresolver=letsencrypt"
      - "traefik.http.services.api.loadbalancer.server.port=8080"
      - "traefik.http.middlewares.api-ratelimit.ratelimit.average=100"
      - "traefik.http.routers.api.middlewares=api-ratelimit"
```

**Kubernetes IngressRoute (CRD).** Для этого примера включён Kubernetes CRD provider, установлены CRD и RBAC, а Service `api-service` и Middleware `rate-limit` существуют в том же namespace. Здесь `8080` обозначает порт Service.

```yaml
apiVersion: traefik.io/v1alpha1
kind: IngressRoute
metadata:
  name: api
spec:
  entryPoints: [websecure]
  routes:
    - match: Host(`api.example.com`) && PathPrefix(`/v2`)
      kind: Rule
      services:
        - name: api-service
          port: 8080
      middlewares:
        - name: rate-limit
  tls:
    certResolver: letsencrypt
```

**Сильные стороны:**

- Из коробки — Let's Encrypt с автообновлением.
- Динамическая конфигурация меняется после обработки события провайдером. Labels в Docker задают при создании контейнера.
- Удобный dashboard и метрики Prometheus.
- Middleware-композиция (auth, rate limit, headers, redirect).

**Слабые стороны:**

- Производительность и накладные расходы зависят от маршрутов, middleware, нагрузки и версии; их сравнивают на своём профиле трафика.
- Конфигурация через labels превращается в кашу при сложной маршрутизации.
- Меньше тонких настроек на L4.

## Q17. (!) Сравнение: Nginx vs HAProxy vs Envoy vs Traefik

```text
Четыре независимых входных слоя. A: файловый HTTP-кеш рядом с раздачей статики. B: проверка HTTP-условий и счётчики stick-table. C: обновление маршрутов и endpoint через xDS. D: автообнаружение маршрутов из Docker labels. Как сопоставить требования с NGINX, HAProxy, Envoy и Traefik?
```

| Аспект | Nginx | HAProxy | Envoy | Traefik |
|---|---|---|---|---|
| **Типичные задачи** | HTTP-прокси, статика, proxy_cache | Балансировка L4/L7, ACL, stick-table | Фильтры, xDS, интеграция с mesh | Динамические маршруты из providers |
| **Конфигурация** | Файл и reload | Файл, runtime API для части операций | Статика или xDS | Docker labels, Kubernetes API, файл |
| **Кэш ответов** | Файлы ответов на диске, индекс ключей в общей памяти `keys_zone` | Встроенный cache в памяти | HTTP cache filter с выбранным storage | Middleware зависит от продукта и версии |
| **Протоколы и TLS** | Возможности зависят от версии и модуля | Возможности зависят от версии | Возможности зависят от версии | Возможности зависят от версии |

Сравнивать продукты только по универсальным числам RPS или строке «HTTP/3: да» нельзя: важны версия, сборка и конкретное направление трафика.

**Когда что выбирать:**

- **Nginx** — когда нужны HTTP-прокси, раздача статики и файловый кэш.
- **HAProxy** — когда нужны балансировка L4/L7, ACL, stick-table и конфигурация через runtime API для поддерживаемых операций.
- **Envoy** — service mesh и динамическая конфигурация через control plane.
- **Traefik** — Docker / K8s окружение, важен developer experience и автоконфиг.

## Q18. (!) SSL termination vs SSL passthrough — где расшифровывать HTTPS?

```text
Клиент проверяет цепочку сертификатов и имя api.example.com во всех трёх случаях.
A. Клиентская TLS-сессия заканчивается на прокси. Дальше идёт внутренний HTTP.
B. Прокси пересылает TCP, клиентская TLS-сессия заканчивается на backend.
C. Прокси завершает клиентскую сессию и открывает отдельную TLS-сессию к backend. На прокси для этого соединения включены SNI и проверка цепочки по доверенному внутреннему CA с проверкой имени origin.example.internal.
Где можно выбрать маршрут по HTTP path и кто в каждом случае проверяет серверный сертификат?
```

```mermaid
flowchart LR
    subgraph A["Сценарий A"]
        C1["Клиент"] --> P1["Прокси"] --> B1["Backend"]
    end
    subgraph B["Сценарий B"]
        C2["Клиент"] --> P2["Прокси"] --> B2["Backend"]
    end
    subgraph C["Сценарий C"]
        C3["Клиент"] --> P3["Прокси"] --> B3["Backend"]
    end
```

При **termination** прокси принимает TLS и может разобрать HTTP. При **passthrough** он пересылает байты TCP, а TLS-сессия остаётся между клиентом и backend. Выбранный режим определяет, доступны ли L7-функции прокси.

```mermaid
flowchart LR
    subgraph Term[SSL Termination]
        C1[Client] -->|HTTPS| P1[Proxy]
        P1 -->|HTTP plain| B1[Backend]
    end
    subgraph Pass[SSL Passthrough]
        C2[Client] -->|HTTPS| P2[Proxy<br/>L4 forward]
        P2 -->|HTTPS encrypted| B2[Backend]
    end
```

| Аспект | SSL Termination | SSL Passthrough |
|---|---|---|
| **Где живут сертификаты** | На прокси | На backend |
| **L7-функции прокси** | Доступны: routing, кеш, header rewrite, WAF | Недоступны без завершения TLS; при настроенном TLS preread можно использовать доступные поля ClientHello |
| **CPU-нагрузка** | На прокси (часто это терпимо) | На backend |
| **End-to-end шифрование** | Нет (внутри VPC plain HTTP) | Да |
| **Routing по path** | Возможен | Невозможен (HTTPS opaque, max — SNI) |
| **Когда применять** | Маршрутизация и политики по содержимому HTTP | TLS должен завершаться на backend, который предъявляет сертификат клиенту |

**Гибридный вариант — re-encryption (SSL bridging):** прокси расшифровывает HTTPS (для L7-функций), затем шифрует обратно к backendу:

```nginx
location / {
    proxy_pass https://backend;
    proxy_ssl_server_name on;
    proxy_ssl_name origin.example.internal;
    proxy_ssl_verify on;
    proxy_ssl_trusted_certificate /etc/nginx/ca.crt;
    proxy_set_header Host $host;
}
```

В A клиент проверяет сертификат прокси для `api.example.com`. В B клиент проверяет сертификат backend для того же публичного имени. В C клиент проверяет прокси, а прокси отдельно проверяет цепочку и имя `origin.example.internal` у backend. Директива `proxy_ssl_server_name on` включает передачу имени в SNI для выбора сертификата. За проверку отвечает `proxy_ssl_verify on` с настроенным хранилищем CA и именем `proxy_ssl_name`. По умолчанию NGINX отключает эту проверку даже при HTTPS к upstream. Маршрутизация по path доступна прокси в A и C. В C шифруются оба участка, при этом прокси видит открытый HTTP.

См. [tls-ssl-interview.md](../security/tls-ssl-interview.md) для деталей TLS handshake и cipher suites.

## Q19. mTLS на reverse proxy

```text
Внешний клиент вызывает api.example.com по mTLS. Прокси принимает сертификаты клиентского CA. До origin.example.internal настроен отдельный mTLS с проверкой имени и цепочки по внутреннему CA. Backend разрешает этот маршрут только владельцу служебного сертификата прокси. Клиентский CA выдаёт каждому субъекту уникальный DN.
Кто предъявляет и проверяет сертификаты на каждом участке? Как передать приложению проверенную внешнюю identity, если входным заголовкам клиента доверять нельзя?
```

mTLS означает взаимную аутентификацию на конкретном TLS-участке. В сценарии есть две независимые TLS-сессии. Внешний клиент проверяет серверное имя `api.example.com` и сертификат прокси. Прокси проверяет внешний клиентский сертификат по доверенной клиентской CA. На внутреннем участке прокси проверяет цепочку и имя backend, а backend проверяет отдельный клиентский сертификат прокси.

**NGINX с двумя участками TLS.** Файлы сертификатов, ключей и CA ниже обозначают материалы учебной конфигурации.

```nginx
server {
    listen 443 ssl;
    server_name api.example.com;

    ssl_certificate     /etc/nginx/certs/server.crt;
    ssl_certificate_key /etc/nginx/certs/server.key;
    ssl_client_certificate /etc/nginx/certs/client-ca.crt;
    ssl_verify_client on;

    location / {
        proxy_set_header X-Client-DN     $ssl_client_s_dn;
        proxy_set_header X-Client-Verify $ssl_client_verify;

        proxy_pass https://backend;
        proxy_ssl_certificate     /etc/nginx/certs/proxy-client.crt;
        proxy_ssl_certificate_key /etc/nginx/certs/proxy-client.key;
        proxy_ssl_trusted_certificate /etc/nginx/certs/backend-ca.crt;
        proxy_ssl_server_name on;
        proxy_ssl_name origin.example.internal;
        proxy_ssl_verify on;
    }
}
```

Backend допускает этот маршрут только от аутентифицированного прокси и принимает переданную identity после перезаписи заголовков на входе. Оригинальный внешний сертификат не становится клиентским сертификатом второго TLS-участка. Для авторизации приложение сопоставляет проверенную identity с разрешениями. Здесь привязка к DN корректна благодаря одному клиентскому CA и гарантии уникальности DN. Если один issuer разрешает одинаковые DN разным субъектам, даже пары issuer и DN недостаточно. Нужен проверенный идентификатор с гарантией уникальности, например URI SAN из согласованного профиля выдачи.

**Envoy.** Фрагмент `DownstreamTlsContext` задаёт проверку клиентского сертификата на входном TLS-участке. Сертификат сервера и ключ задаются отдельно в `tls_certificates`.

```yaml
transport_socket:
  name: envoy.transport_sockets.tls
  typed_config:
    "@type": type.googleapis.com/envoy.extensions.transport_sockets.tls.v3.DownstreamTlsContext
    require_client_certificate: true
    common_tls_context:
      tls_certificates:
        - certificate_chain: { filename: /etc/envoy/server.crt }
          private_key: { filename: /etc/envoy/server.key }
      validation_context:
        trusted_ca: { filename: /etc/envoy/client-ca.crt }
```

Типичные применения включают mTLS внутри service mesh, аутентификацию B2B-клиентов и устройств с индивидуальными сертификатами. Прикладные права и отзыв доступа проектируют отдельно.

См. [mtls-interview.md](../security/mtls-interview.md) для подробностей.

## Q20. (!) Привязка сессии (sticky session): cookie, IP-hash, JWT-based

```text
Два backend хранят сессии только локально, без репликации. Браузеры сохраняют cookie прокси, несколько клиентов выходят через один публичный IP за NAT.
Два доверенных issuer ведут независимые пространства имён. У разных пользователей в проверенных JWT указаны (iss="east", sub="42") и (iss="west", sub="42"). Для JWT-привязки нужны разные входные ключи этих пользователей и стабильный ключ при перевыпуске токена с теми же iss и sub.
Как работают cookie, IP-hash и привязка по claims? Что станет с доступом к сессии при отказе выбранного сервера?
```

Affinity повышает вероятность, что последовательные запросы одного клиента попадут на тот же backend, пока он доступен. Это полезно для локальной сессии или кеша пользователя. Способов привязки три, они различаются ключом и надёжностью.

**1. Cookie-based (insertable cookie)**

```nginx
# В NGINX OSS с 1.29.6 при наличии upstream sticky module
upstream backend {
    sticky cookie srv_id expires=1h domain=.example.com path=/;
    server 10.0.1.10:8080;
    server 10.0.1.11:8080;
}
```

```haproxy
backend app_servers
    cookie SERVERID insert indirect nocache
    server app1 10.0.1.10:8080 check cookie app1
    server app2 10.0.1.11:8080 check cookie app2
```

Прокси добавляет в ответ свой cookie со значением «какой server», в последующих запросах смотрит на этот cookie.

**2. IP-hash — простой, но проблемный**

```nginx
upstream backend {
    ip_hash;
    server 10.0.1.10:8080;
    server 10.0.1.11:8080;
}
```

NGINX `ip_hash` использует первые три октета IPv4 или полный IPv6-адрес. Проблемы:

- Корпоративные NAT — все сотрудники компании идут на один backend.
- Mobile-сети с CGNAT — десятки тысяч клиентов с одного IP.
- Изменение состава пула может перераспределить ключи. Отдельный режим `hash ... consistent` уменьшает число переносов.

**3. Hash по проверенному идентификатору пользователя**

После проверки токена используйте стабильный идентификатор. В примере оба значения `sub` равны `"42"`. Если хешировать только это поле, входы совпадут. Однозначно закодированные пары `["east","42"]` и `["west","42"]` различны. Оба ключа всё равно могут попасть на один сервер, поскольку выбор идёт всего из двух целей. При договорённости о глобальной уникальности стабильного `sub` хватило бы одного поля ([RFC 7519, раздел 4.1.2](https://www.rfc-editor.org/rfc/rfc7519.html#section-4.1.2)). Обычный Nginx не создаёт переменную `$jwt_claim_sub` сам по себе: нужны подходящий модуль или внешний компонент. Сначала проверяют подпись токена и доверие к источнику идентификатора.

В карточке cookie разделяет клиентов за общим NAT при условии, что браузер его сохраняет. Смена backend после отказа не переносит локальное состояние. Если сессия должна переживать отказ узла, состояние выносят в общее хранилище или используют подходящую stateless-модель. Уже установленное WebSocket-соединение остаётся на одном backend до закрытия. Привязка при переподключении оформляется отдельно.

См. [load-balancing-interview.md](load-balancing-interview.md) — там подробнее про consistent hashing.

## Q21. (!) HTTP/1.1, HTTP/2, HTTP/3 — поддержка upstream/downstream

```text
NGINX OSS 1.30 собран с HTTP/2 и HTTP/3. На :443 доступны QUIC/UDP с HTTP/3 и TLS/TCP с HTTP/2. Для HTTP API указаны proxy_pass http://backend и proxy_http_version 1.1. Клиент уже обнаружил HTTP/3 через Alt-Svc, upstream умеет только HTTP/1.1.
Какая версия используется на каждом участке и что может сделать клиент при недоступном UDP?
```

Reverse proxy — это часто **протокольный мост**: клиент по HTTP/2, backend по HTTP/1.1 (или наоборот). Версии downstream и upstream могут отличаться.

| Протокол | Downstream (client → proxy) | Upstream (proxy → backend) | Особенности |
|---|---|---|---|
| **HTTP/1.1** | Везде | Везде | Текстовый, head-of-line blocking, keepalive |
| **HTTP/2** | Зависит от продукта и настройки | Nginx поддерживает `grpc_pass`, а с 1.29.4 — HTTP/2 в `proxy_http_version`; другие прокси имеют собственные режимы | Бинарные потоки и HPACK; TLS обычно используется в браузерах |
| **HTTP/3 (QUIC)** | Поддержка зависит от версии продукта | В `proxy_http_version` NGINX 1.30 доступны 1.0, 1.1 и 2; другие реализации проверяют отдельно | QUIC поверх UDP, 0-RTT возможен при возобновлении |

**Nginx — HTTP/2 на downstream, HTTP/1.1 на upstream (типичная схема):**

```nginx
server {
    listen 443 ssl;
    http2 on;
    ssl_certificate     /etc/nginx/certs/server.crt;
    ssl_certificate_key /etc/nginx/certs/server.key;
    location / {
        proxy_pass http://backend;   # H1.1 к backend
        proxy_http_version 1.1;
    }
}
```

**NGINX с HTTP/3.** Модуль появился в 1.25.0 как экспериментальный. Пример для NGINX OSS 1.30, собранного с HTTP/2, HTTP/3 и подходящей TLS-библиотекой.

```nginx
server {
    listen 443 quic reuseport;
    listen 443 ssl;                  # fallback HTTP/2 на TCP
    http2 on;
    http3 on;

    ssl_certificate     /etc/nginx/certs/server.crt;
    ssl_certificate_key /etc/nginx/certs/server.key;

    add_header Alt-Svc 'h3=":443"; ma=86400';

    location / {
        proxy_pass http://backend;
        proxy_http_version 1.1;
    }
}
```

**Подводные камни:**

- HTTP/2 мультиплексирует потоки в одном соединении. Параметры соединений и потоков подбирают по фактической нагрузке и режиму upstream.
- `Alt-Svc` объявляет альтернативный H3 endpoint. Если UDP недоступен, клиент может выбрать обычное TLS/TCP-соединение с HTTP/2 или HTTP/1.1 по ALPN. В примере при любом выборе клиента NGINX обращается к backend по HTTP/1.1.
- Версию HTTP между прокси и backend выбирают по поддержке обоих компонентов и результатам измерений; язык backend сам по себе её не определяет.
- Для L7-маршрутизации обычного gRPC нужна поддержка HTTP/2 и trailers на соответствующих участках — об этом ниже.

## Q22. Проксирование WebSocket — заголовок `Upgrade` и long-lived соединения

```text
NGINX OSS 1.30. На обоих HTTP-участках используется HTTP/1.1. Клиент отправляет GET /ws/ с Upgrade: websocket и Connection: Upgrade. Прямой запрос к backend даёт 101, через обычный proxy_pass без настройки этих заголовков upgrade не происходит. После исправления upgrade backend не шлёт кадры 70s при proxy_read_timeout 60s. Что объясняет оба наблюдения?
```

При классическом HTTP/1.1 handshake WebSocket переключение происходит после ответа `101 Switching Protocols`. В примере upstream должен получить оба hop-by-hop заголовка, которые NGINX сам по себе не пересылает. После успешного переключения отсутствие чтений upstream в течение 60 секунд приведёт к закрытию туннеля. Таймаут увеличивают или задают heartbeat, на который upstream отвечает в пределах выбранного интервала.

```nginx
location /ws/ {
    proxy_pass http://websocket_backend;
    proxy_http_version 1.1;
    proxy_set_header Upgrade $http_upgrade;
    proxy_set_header Connection "upgrade";
    proxy_set_header Host $host;

    # Long-lived: дольше держим соединение
    proxy_read_timeout  3600s;
    proxy_send_timeout  3600s;
}
```

**Особенности:**

- **Для HTTP/1.1 Upgrade нужны заголовки `Upgrade` и `Connection`** — Nginx не передаёт их upstream автоматически. В версиях до 1.29.7 также явно задавали `proxy_http_version 1.1`.
- **Таймаут рвёт idle-соединение.** `proxy_read_timeout` в Nginx по умолчанию 60 секунд между чтениями upstream. Если WebSocket молчит дольше, настройте таймаут или heartbeat с учётом поведения приложения.
- **Привязка к pod.** WebSocket «прибит» к одному backend pod на всё время жизни. При ребалансировке (например, удалении pod) клиенту придётся переподключаться — это нужно закладывать в логику фронтенда.
- **WebSocket поверх HTTP/2** использует Extended CONNECT по RFC 8441 и требует поддержки на нужном HTTP/2-участке.
- **WebSocket поверх HTTP/3** описан в RFC 9220, применимость зависит от реализации клиента и прокси. Рецепт с HTTP/1.1 Upgrade к этим режимам не переносится.

## Q23. Проксирование gRPC — HTTP/2 от клиента до backendа

```text
Нативный gRPC, клиент → прокси по HTTP/2 через TLS, backend принимает HTTP/2 без TLS на 50051. Клиент вызывает несколько RPC по одному HTTP/2-соединению; важен grpc-status в конце потокового ответа. Сравните NGINX 1.30 с grpc_pass и L4-проброс TCP, если нужно распределять RPC. В варианте L4 каждый backend сам завершает TLS и согласует h2.
```

Обычный gRPC использует HTTP/2 и trailers. L7-прокси должен сохранять эту семантику между клиентом и backend. L4-балансировщик может передавать gRPC как TCP и выбирать backend для соединения, но не распределяет отдельные RPC внутри него.

**Nginx — `grpc_pass`:**

```nginx
server {
    listen 443 ssl;
    http2 on;
    ssl_certificate     /etc/nginx/certs/server.crt;
    ssl_certificate_key /etc/nginx/certs/server.key;

    location / {
        grpc_pass grpc://grpc_backend;
        # Для TLS к backend используйте grpcs:// и отдельную проверку сертификата.

        grpc_set_header X-Real-IP $remote_addr;
        grpc_read_timeout  3600s;
        grpc_send_timeout  3600s;
    }
}

upstream grpc_backend {
    server 10.0.1.10:50051;
    server 10.0.1.11:50051;
    keepalive 16;
}
```

**HAProxy 3.2.** Downstream TLS listener согласует `h2` через ALPN. Показанный backend использует cleartext HTTP/2 с `proto h2`. Для отдельного TLS-участка к backend нужен иной конфиг с доверенной CA, проверкой имени и согласованием `h2` через ALPN.

```haproxy
backend grpc_backend
    mode http
    server grpc1 10.0.1.10:50051 proto h2
    server grpc2 10.0.1.11:50051 proto h2
```

**Envoy** поддерживает маршрутизацию gRPC через HTTP/2; нужные маршруты, фильтры и таймауты задают в конфигурации.

**Подводные камни:**

- **Гранулярность L4.** L4-балансировщик может пропускать gRPC как TCP и распределяет соединения. Если в одном HTTP/2-соединении много RPC, все они попадут на выбранный backend. Для распределения отдельных RPC нужен L7-прокси с поддержкой gRPC.
- **Trailers.** Обычный ответ завершает `grpc-status` в trailers. Формат Trailers-Only допускает тот же статус в единственном завершающем HEADERS-блоке без тела. Прокси должен сохранять эту семантику даже при HTTP 200.
- **gRPC-Web.** Браузеры не дают приложению полный контроль над HTTP/2-фреймами, поэтому для них существует `gRPC-Web` со своим форматом, пригодным и для HTTP/1.1. Нужен мост: `Envoy grpc-web filter` или `Improbable grpcwebproxy`.
- **Streaming.** Server/client/bidi-стримы могут оставаться активными долго, поэтому таймаут чтения выбирают по ожидаемой паузе между сообщениями; в Nginx `grpc_read_timeout` измеряется между чтениями, а не как общая длительность RPC.

## Q24. Connection pooling и keepalive к upstream

```text
NGINX 1.29.7+, четыре worker, одна группа с двумя backend и явным keepalive 32. Серверы HTTP/1.1 допускают reuse. Число одновременно выполняемых запросов выросло до 180, далее все завершаются. Что ограничивает keepalive 32 и сколько idle-соединений максимально может остаться у этой группы?
```

При выключенном переиспользовании HTTP/1.x-прокси открывает к backend новое TCP-соединение на запрос. На HTTPS-участке требуется и TLS-рукопожатие. Это добавляет задержку на установление соединения и нагрузку на backend; величина зависит от сети и TLS. Пул persistent-соединений (keepalive) решает это, переиспользуя уже открытые соединения.

**Nginx:**

```nginx
upstream backend {
    server 10.0.1.10:8080;
    server 10.0.1.11:8080;

    keepalive 32;                # max idle persistent connections per worker
    keepalive_requests 1000;     # перед закрытием прогнать N запросов
    keepalive_timeout 60s;       # idle timeout
}

location / {
    proxy_pass http://backend;
    proxy_http_version 1.1;       # нужно явно до Nginx 1.29.7
    proxy_set_header Connection ""; # для старой конфигурации HTTP upstream
}
```

**HAProxy:**

```haproxy
defaults
    option http-server-close   # close после ответа (no keepalive)
    # Альтернатива: option http-keep-alive

backend app
    server app1 10.0.1.10:8080 check maxconn 1000
```

При HTTP/2 одно upstream-соединение может обслуживать несколько потоков. В HAProxy `proto h2` применим для cleartext. Для TLS на серверном участке включают проверку сертификата и согласование `h2` через ALPN. Повторное использование соединений регулирует `http-reuse`.

**Что важно понимать:**

- **Обе стороны должны поддерживать повторное использование соединений.** Таймауты backend и прокси согласуют с учётом повторного открытия закрытого idle-соединения; универсального неравенства с `proxy_read_timeout` нет.
- **Ограничение срока жизни.** `keepalive_requests` закрывает соединение после заданного числа запросов. Старые соединения не существуют бесконечно; распределение после деплоя зависит от балансировки и времени жизни соединений.
- **Пул на каждый worker.** Каждый worker-процесс держит собственный пул, поэтому в показанной группе четырёх worker верхняя граница idle-соединений составляет `4 × 32 = 128` суммарно по её серверам. Параметр не ограничивает 180 активных запросов. Сервер также может первым закрыть уже простаивающее соединение.

## Q25. Кеширование статики и динамики, cache hit ratio

```text
NGINX 1.30. Файл /static/app.a3f2b1.js публичный, при изменении содержимого меняется URL. Для GET /api/catalog?category=books любой непустой Cookie или Authorization, включая строку "0", может менять ответ для пользователя. Пустое значение прокси и origin считают отсутствующим. Общий кеш предназначен только для публичных ответов. Ключ включает схему, host и URI с query. Анонимный каталог возвращает Cache-Control: public, max-age=30 и Vary: Accept-Language.
За минуту у каталога 100 GET, из них 60 HIT, 20 MISS, 10 EXPIRED и 10 BYPASS. Только BYPASS имели непустые учётные данные. Для доли HIT среди допущенных знаменатель включает все анонимные GET каталога, для общей доли все GET каталога за ту же минуту. Пустая группа означает отсутствие наблюдений.
Что разрешить читать и сохранять в общем кеше? Каковы обе доли HIT?
```

Долгий TTL подходит публичной статике с хешем содержимого в URL. После изменения ресурса сборка публикует новый URL. Ниже две location из одного `server`. Зоны `static_cache` и `api_cache` предварительно объявлены через `proxy_cache_path` в контексте `http`.

```nginx
location /static/ {
    proxy_pass http://backend;
    proxy_cache static_cache;
    proxy_cache_valid 200 1y;
    proxy_cache_key "$scheme|$host|$request_uri";
    expires 1y;
    add_header Cache-Control "public, immutable";
}
```

Правило выше подходит маршруту, который всегда отдаёт публичную статику. Приоритет заголовков origin для свежести кеша разобран в Q7. `expires` и `add_header` управляют заголовками, видимыми клиенту. Их политика должна быть согласована с origin.

Для динамического каталога ответ может зависеть от языка или от учётных данных. `Vary: Accept-Language` разделяет публичные варианты. Запросам с учётными данными запрещены и чтение из общего кеша, и запись в него. Обе таблицы `map` превращают любое непустое значение, включая строку `0`, в флаг `1`. Пустое и отсутствующее значения дают `0`. Если origin различает эти случаи, такую политику применять нельзя без согласованной нормализации.

```nginx
# Контекст http.
map $http_authorization $has_auth {
    ""      0;
    default 1;
}

map $http_cookie $has_cookie {
    ""      0;
    default 1;
}

# Контекст server.
location = /api/catalog {
    proxy_pass http://backend;
    proxy_cache api_cache;
    proxy_cache_methods GET HEAD;
    proxy_cache_valid 200 30s;
    proxy_cache_key "$scheme|$host|$request_uri";
    proxy_cache_bypass $has_auth $has_cookie;
    proxy_no_cache $has_auth $has_cookie;
    add_header X-Cache-Status $upstream_cache_status;
}
```

`proxy_cache_bypass` запрещает выдавать ответ из кеша, а `proxy_no_cache` запрещает сохранить ответ. При отсутствии одного из этих правил второе решает только свою половину задачи. У origin сохраняются `Cache-Control: private, no-store` для персональных ответов и подходящие директивы для публичных. Короткий TTL сам по себе не разделяет пользователей.

Точное совпадение `location = /api/catalog` проверяет путь без query. Аргумент `category=books` сохраняется при передаче и входит в ключ через `$request_uri`. Префикс `/api/catalog/` с `proxy_pass` мог бы вернуть 301 для исходного пути без завершающего слеша.

Проверим один URL `/api/catalog?category=books` при пустом кеше. Все запросы последовательны, укладываются в 30 секунд, origin возвращает 200 без `Set-Cookie`. Других причин пропустить кеш нет.

| Запрос | Статус | Что произошло |
|---|---|---|
| Анонимный, `Accept-Language: ru` | MISS | Сохранён публичный вариант ru |
| Повтор первого | HIT | Выдан свежий ru |
| Тот же ru с `Cookie: session=demo` | BYPASS | Запрос ушёл к origin, персональный ответ не записан |
| Повтор первого | HIT | Сохранился исходный публичный ru |
| Анонимный, `Accept-Language: en` | MISS | Для en ещё нет варианта |

В карточке среди пригодных для общего кеша запросов доля HIT составляет `60 / (60 + 20 + 10) ≈ 66,7%`. Среди всех GET каталога за эту минуту доля HIT составляет `60 / 100 = 60%`. При одних BYPASS доля среди допущенных не определена. Если есть хотя бы один MISS и только промахи, она равна нулю. `BYPASS`, `STALE` и `REVALIDATED` полезно видеть раздельно. Для редких исключений NGINX позволяет явно включить POST в `proxy_cache_methods`, но тогда отдельно проектируют безопасную семантику и ключ. В данном маршруте POST не кешируется.

См. [caching-strategies-interview.md](caching-strategies-interview.md) и [cdn-interview.md](cdn-interview.md).

## Q26. Сжатие ответов: gzip vs brotli

```text
На диске лежат app.js, app.js.gz и app.js.br одного публичного ресурса. NGINX собран с gzip_static и подключённым ngx_brotli; клиент отправляет Accept-Encoding: br и поддерживает формат. Отдельный маршрут генерирует JSON на лету. Как не тратить CPU на повторное сжатие файлов и от чего зависит выбор кодирования для JSON?
```

Сжатие на L7-прокси экономит трафик и ускоряет загрузку: текстовые ответы (HTML, JSON, JS, CSS) могут заметно уменьшиться; результат зависит от содержимого и уровня сжатия. Выбор между `gzip` и `brotli` — это компромисс между степенью сжатия и затратами CPU.

| Алгоритм | Свойства | Практика |
|---|---|---|
| `gzip` | Широко поддерживается, обычно требует меньше CPU на кодирование | Подходит для динамических текстовых ответов |
| `brotli` (`br`) | Часто лучше сжимает текст при сопоставимых условиях, особенно при высокой степени | Для статики удобно заранее подготовить `.br`; динамику измеряют по CPU и задержке |

Степень сжатия нельзя сравнивать одной универсальной цифрой: она зависит от содержимого, уровня и реализации.

**Nginx — gzip:**

```nginx
gzip on;
gzip_vary on;
gzip_min_length 1024;
gzip_proxied any;
gzip_comp_level 6;
gzip_types text/plain text/css text/xml
           application/json application/javascript application/xml+rss
           application/atom+xml image/svg+xml;
```

**NGINX и Brotli.** Нужен отдельно подключённый `ngx_brotli`. Для сценария с файлами клиенту с поддержкой `br` можно отдать готовый `.br`. У варианта в ответе указан `Content-Encoding: br`. При разделении ответов в общем кеше учитывают `Vary: Accept-Encoding`.

```nginx
brotli on;
brotli_static on;   # отдавать .br с диска если есть
brotli_comp_level 6;
brotli_types text/plain text/css application/json application/javascript image/svg+xml;
```

**Production-практика:**

- Pre-compressed статика на диск (CI генерит `.gz` и `.br` рядом с `.js`/`.css`) → `gzip_static on; brotli_static on;` — прокси отдаёт уже сжатое, без повторного сжатия на каждый запрос.
- Динамика — уровень gzip/brotli выбирают по замерам CPU, размера и задержки.
- Для JPEG, PNG, MP4 и других уже сжатых форматов дополнительный проход обычно даёт мало пользы и расходует CPU.

## Q27. Request/response transformation на L7

```text
NGINX 1.30 собран с ngx_http_sub_module. Клиент делает GET /old-api/items?limit=2, параметры запроса нужно сохранить. Сервис принимает /api/v2/items и должен получить X-Client-Class: public-edge. Клиенту не нужен ответный X-Powered-By. Origin возвращает несжатое тело с Content-Type: application/json. В нём ровно один раз встречается буквальная ссылка http://internal.example.com/docs, а в публичном ответе нужна https://api.example.com/docs. Какие преобразования относятся к пути, заголовкам запроса, заголовкам ответа и телу?
```

В карточке origin получит `/api/v2/items?limit=2` и установленный прокси `X-Client-Class: public-edge`. `proxy_hide_header X-Powered-By` действует на ответ upstream. `sub_filter` выполняет строковую замену, поэтому пример ограничен несжатым JSON подходящего MIME-типа и контролируемой ссылкой. В собственной сборке NGINX нужен `ngx_http_sub_module`.

**Один маршрут NGINX для всех четырёх преобразований**

```nginx
location /old-api/ {
    rewrite ^/old-api/(.*)$ /api/v2/$1 break;
    proxy_pass http://backend;
    proxy_set_header X-Client-Class public-edge;
    proxy_hide_header X-Powered-By;
    sub_filter_types application/json;
    sub_filter 'http://internal.example.com/docs' 'https://api.example.com/docs';
}
```

`break` оставляет обработку в этом `location`. Замена не задаёт новых аргументов, поэтому `limit=2` сохраняется. У `proxy_pass` нет URI, и сервис получает изменённый путь. Заголовок запроса задаёт `proxy_set_header`, а `add_header` добавлял бы поле ответа клиенту. По умолчанию `sub_filter` заменяет первое совпадение каждой строки. Для нескольких вхождений можно задать `sub_filter_once off`. Экранированные в JSON слеши меняют последовательность байтов, поэтому для преобразования произвольных полей нужен JSON-парсер.

**HAProxy:**

```haproxy
http-request set-header X-Client-Class public-edge
http-request replace-uri ^/old-api/(.*) /api/v2/\1
http-response del-header X-Powered-By
http-response set-header Strict-Transport-Security "max-age=31536000"
```

**Envoy** — `Lua` или `Wasm` фильтры для произвольной трансформации.

**Где применяется:**

- **API versioning** — старый клиент шлёт на `/v1/`, прокси переписывает на `/v2/`.
- **Security headers** задают на подходящих маршрутах. Для `HSTS` проверьте HTTPS и область действия `includeSubDomains`. Если заголовок нужен и на ошибках, у `add_header` есть параметр `always`.
- **Удаление leak-заголовков** — `Server`, `X-Powered-By`, `X-AspNet-Version`.
- **Канонизация URL** возможна там, где публичный контракт допускает такие преобразования.

## Q28. (!) Slowloris и slow client — как защититься?

```text
Изолированная фикстура NGINX 1.30, HTTP/1.1: часть соединений остановилась до получения полных заголовков; у другой части заголовки полные, но наступает пауза чтения тела. Показатели active/reading растут, upstream стабилен. Действуют client_header_timeout 10s, client_body_timeout 10s и limit_conn по адресу, proxy_request_buffering on. Какие ограничения действуют на каждой фазе и когда запрос занимает upstream?
```

При медленном чтении или записи соединение дольше занимает ресурсы прокси. Диагностика начинается с фазы запроса: NGINX отдельно ограничивает чтение заголовков, простой при чтении тела и паузы при отправке ответа клиенту. В примере незавершённые заголовки попадают под `client_header_timeout`, а пауза между чтениями тела под `client_body_timeout`. Оба таймаута могут привести к 408. Таймаут тела не задаёт общий дедлайн загрузки.

```nginx
http {
    client_header_timeout 10s;
    client_body_timeout   10s;
    send_timeout          10s;
    client_max_body_size  10m;
    large_client_header_buffers 4 8k;

    limit_conn_zone $binary_remote_addr zone=conn_per_ip:10m;

    upstream app {
        server 127.0.0.1:8081;
    }

    server {
        listen 127.0.0.1:8080;
        limit_conn conn_per_ip 20;

        location / {
            proxy_request_buffering on;
            proxy_pass http://app;
        }
    }
}
```

`limit_conn` начинает учитывать запрос, когда прочитаны полные заголовки. Поэтому он дополняет таймаут заголовков и не ограничивает все открытые TCP-соединения. Для HTTP/2 и HTTP/3 модуль считает каждый одновременно обрабатываемый запрос как отдельное соединение. При включённой `proxy_request_buffering` обычный HTTP-прокси читает тело целиком перед передачей upstream. При выключении буферизации медленный upload может занимать и backend. Для медленного получателя ответа `send_timeout` задаёт допустимый интервал между операциями записи.

В HAProxy 3.2 защиту заголовков задаёт `timeout http-request`. Если нужен счётчик уже на этапе TCP-соединения, используют `tcp-request connection` перед обработкой HTTP. Ниже loopback-конфигурация для отдельной фикстуры.

```haproxy
defaults
    mode http
    timeout connect       2s
    timeout client       10s
    timeout server       10s
    timeout http-request  5s
    timeout http-keep-alive 15s

frontend api
    bind 127.0.0.1:8080
    stick-table type ip size 200k expire 30m store conn_cur
    tcp-request connection track-sc0 src
    tcp-request connection reject if { sc_conn_cur(0) gt 50 }
    default_backend app

backend app
    server app1 127.0.0.1:8081
```

При диагностике сопоставляйте число сокетов на каждом этапе, количество 408 и занятые upstream-соединения. Порог на IP учитывает общие адреса NAT и доверенные прокси. Внешний L4-посредник не даёт сам по себе гарантии ограничения времени чтения HTTP-заголовков. Для публичного сервиса проверяют возможности входного слоя. Загрузки с допустимыми длинными паузами выделяют в маршрут с подходящими ограничениями.

## Q29. Chunked encoding и буферизация ответов

```text
NGINX 1.30, origin посылает SSE через HTTP/1.1 с Transfer-Encoding: chunked и без Content-Length, события через 5s, клиенту нужно доставлять их с малой задержкой. Между клиентом и прокси согласован HTTP/2. Ответ без X-Accel-Buffering; кеш и сжатие отключены. Что определяет формат тела на двух участках и что можно изменить, чтобы сократить задержку событий?
```

HTTP/1.1 `Transfer-Encoding: chunked` — отправка тела порциями, без заранее известного `Content-Length`. Используется для streaming (Server-Sent Events, large files, real-time API).

**По умолчанию NGINX буферизует ответ upstream.** Он читает его как можно быстрее в буферы и при необходимости пишет часть во временный файл. Отправка клиенту может начаться до завершения чтения. При SSE буферизация может увеличить задержку коротких событий. `proxy_buffering off` передаёт данные по мере чтения, а upstream может выставить `X-Accel-Buffering: no`, если прокси учитывает этот заголовок.

В примере upstream HTTP/1.1 передаёт SSE через chunked, на downstream HTTP/2 тело идёт в DATA frames. `chunked_transfer_encoding on` относится к ответу клиенту HTTP/1.1. Она не задаёт формат ответа origin и не включает chunked в HTTP/2. Границы HTTP-чанков не задают границ SSE. Отключение буферизации сокращает задержку, но на фактическую доставку также влияют flush приложения, сеть и flow control.

```nginx
location /stream/ {
    proxy_pass http://backend;
    proxy_buffering off;             # streaming, без буфера
    proxy_http_version 1.1;
    proxy_set_header Connection "";

    proxy_read_timeout 30s;          # запас над ожидаемой паузой 5s
    # Для клиента HTTP/2 директива chunked_transfer_encoding не нужна.
}
```

**Когда выключать `proxy_buffering`:**

- Server-Sent Events (`text/event-stream`).
- Для gRPC streaming используют профильный модуль и его настройки, а `proxy_buffering` относится к `proxy_pass`.
- Большие файлы при нежелательной записи временных файлов, если приемлема связь скорости upstream с медленным клиентом.
- Real-time API (chat, notifications).

**Когда включать:**

- Защита backendа от медленных клиентов — прокси буферизует, backend быстро освобождается.
- Сглаживание разницы скоростей в пределах настроенных буферов и временных файлов.

В HAProxy 3.2 `option http-buffer-request` относится к **телу запроса** и ждёт его до конца или заполнения буфера. Это отдельный механизм.

## Q30. Наблюдаемость прокси: access log, метрики, distributed tracing

```text
NGINX 1.30, разрешён переход на следующий upstream при http_502. Поля одной строки JSON access log на входе: status=200, request_time=0.280s, upstream_addr="10.0.1.10:8080, 10.0.1.11:8080", upstream_status="502, 200", upstream_response_time="0.040, 0.150", upstream_cache_status="MISS". Приложения передают W3C trace context.
За минуту по одному маршруту долю 5xx считают среди всех завершённых входных запросов по итоговому status, долю HIT среди запросов с HIT, MISS или EXPIRED. При пустой группе наблюдений нет.
Что видно по этому запросу, как измерить распределение задержки и как связать запрос с работой сервисов?
```

Reverse proxy — естественная точка для сбора телеметрии: он видит проходящие через него запросы и измеряет задержку на своём участке; полное клиентское время и обходные маршруты требуют других источников данных. Три уровня наблюдаемости: access log (что произошло с каждым запросом), метрики (агрегаты по времени), distributed tracing (путь запроса сквозь сервисы).

**Access log (Nginx — JSON):**

```nginx
log_format json_combined escape=json
    '{'
    '"time":"$time_iso8601",'
    '"remote_addr":"$remote_addr",'
    '"method":"$request_method",'
    '"uri":"$uri",'
    '"status":$status,'
    '"body_bytes_sent":$body_bytes_sent,'
    '"request_time":$request_time,'
    '"upstream_response_time":"$upstream_response_time",'
    '"upstream_addr":"$upstream_addr",'
    '"upstream_status":"$upstream_status",'
    '"upstream_cache_status":"$upstream_cache_status",'
    '"request_id":"$request_id"'
    '}';

access_log /var/log/nginx/access.log json_combined;
```

В строке из карточки код первой попытки upstream равен 502, второй 200. Клиент тоже получил 200. Времена каждой попытки читаются по позициям вместе с адресами и статусами. `request_time` охватывает обработку на прокси от первых прочитанных байтов до завершения записи лога. Разность `0.280 - 0.040 - 0.150` нельзя однозначно отнести к одному этапу. Из одной строки виден единичный запрос, p95 требует распределения наблюдений.

**Metrics:**

- В `NGINX Plus` метрики доступны через API, с учётом настроенных зон и прав доступа.
- `Nginx OSS` — `ngx_http_stub_status_module` (минимум), `nginx-vts-exporter` или `nginx-prometheus-exporter` для Prometheus.
- В HAProxy 3.2 можно настроить endpoint Prometheus через `http-request use-service prometheus-exporter`, если exporter присутствует в сборке.
- `Envoy` — `/stats/prometheus` нативно.
- `Traefik` — `/metrics` нативно.

**Distributed tracing:**

- Envoy поддерживает провайдеры трассировки. Формат распространения контекста зависит от провайдера и конфигурации.
- `NGINX` может использовать `ngx_otel_module` при наличии совместимого модуля и настроенного экспортера OTLP.
- `HAProxy` — через SPOE-агенты.
- `traceparent` переносит trace ID, идентификатор родительского спана и флаги. Связь спанов видна при инструментировании прокси и приложений. `request_id` полезен для корреляции логов, а для связи с трассой в лог пишут trace ID из настроенного tracing-модуля.

**Что собирать в первую очередь:**

- p50/p95/p99 времени запроса на входе и отдельно задержек попыток upstream. Метрикам дают раздельные определения.
- RPS и долю итоговых 5xx. В примере первая попытка даёт ошибку upstream, но итоговый 200 не увеличивает число входных 5xx. При пустой группе долю не вычисляют.
- Connection count (`active`, `reading`, `writing`).
- Cache hit ratio (`$upstream_cache_status`).
- Per-upstream метрики (какой backend быстрый/медленный).
- Rate-limit denials (настроенный код: Nginx по умолчанию отдаёт 503).

---

## See also

- [load-balancing-interview.md](load-balancing-interview.md) — L4/L7 балансировка, алгоритмы, health checks
- [networking-interview.md](networking-interview.md) — TCP, TLS handshake, HTTP-протоколы
- [api-gateway-interview.md](api-gateway-interview.md) — API gateway vs reverse proxy, BFF
- [bff-pattern-interview.md](bff-pattern-interview.md) — Backend for Frontend
- [microservices-interview.md](microservices-interview.md) — service mesh, Istio, sidecar Envoy
- [dns-interview.md](dns-interview.md) — DNS-based LB, GeoDNS, Anycast
- [cdn-interview.md](cdn-interview.md) — edge caching, TLS на edge, CDN vs reverse proxy
- [caching-strategies-interview.md](caching-strategies-interview.md) — кеширование, invalidation, hit ratio
- [../api/http-rest-interview.md](../api/http-rest-interview.md) — HTTP-семантика, headers, REST
- [../security/tls-ssl-interview.md](../security/tls-ssl-interview.md) — TLS handshake, cipher suites
- [../security/mtls-interview.md](../security/mtls-interview.md) — mutual TLS, клиентские сертификаты
