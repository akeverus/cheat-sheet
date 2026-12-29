---
title: "Вопросы на собеседовании: Istio Service Mesh"
description: "Istio: service mesh для K8s, sidecar Envoy, traffic management (VirtualService, DestinationRule), security (mTLS, authz), observability, ambient mode (sidecar-less)"
tags:
  - interview
  - devops
  - istio-service-mesh-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Istio Service Mesh"
  - "Istio interview"
  - "Istio собеседование"
prerequisites: []
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `Istio Service Mesh`

Istio добавляет общие сетевые политики и телеметрию для подключённых сервисов. В примерах используется Istio 1.32.1. Режим data plane указан там, где он влияет на поведение. [Релизы Istio 1.32](https://istio.io/latest/news/releases/1.32.x/)

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Istio Documentation](https://istio.io/latest/docs/)
- [Envoy Proxy Documentation](https://www.envoyproxy.io/docs)
- [Istio Architecture](https://istio.io/latest/docs/ops/deployment/architecture/)
- [Istio Ambient Mode](https://istio.io/latest/docs/ambient/)
- [CNCF Service Mesh Landscape](https://landscape.cncf.io/category=service-mesh)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое service mesh?](#q1--что-такое-service-mesh)
- [Q2. (!) Что такое Istio?](#q2--что-такое-istio)
- [Q3. Как устроена архитектура Istio (control plane vs data plane)?](#q3-как-устроена-архитектура-istio-control-plane-vs-data-plane)
- [Q4. Что такое sidecar-паттерн и зачем тут Envoy?](#q4-что-такое-sidecar-паттерн-и-зачем-тут-envoy)

**Installation**
- [Q5. (!) Какие профили установки есть у Istio?](#q5--какие-профили-установки-есть-у-istio)
- [Q6. Чем отличается авто-инъекция sidecar от ручной?](#q6-чем-отличается-авто-инъекция-sidecar-от-ручной)

**Traffic management**
- [Q7. (!) Что такое VirtualService?](#q7--что-такое-virtualservice)
- [Q8. (!) Что такое DestinationRule?](#q8--что-такое-destinationrule)
- [Q9. Зачем нужен Gateway?](#q9-зачем-нужен-gateway)
- [Q10. (!) Как делать canary и blue-green через traffic splitting?](#q10--как-делать-canary-и-blue-green-через-traffic-splitting)
- [Q11. Как настроить retries, timeouts и circuit breaking?](#q11-как-настроить-retries-timeouts-и-circuit-breaking)
- [Q12. Что такое fault injection и зачем он нужен?](#q12-что-такое-fault-injection-и-зачем-он-нужен)
- [Q13. Что такое mirroring (shadow traffic)?](#q13-что-такое-mirroring-shadow-traffic)

**Security**
- [Q14. (!) Как работает mutual TLS (mTLS) в Istio?](#q14--как-работает-mutual-tls-mtls-в-istio)
- [Q15. (!) Что такое Authorization Policies?](#q15--что-такое-authorization-policies)
- [Q16. Чем различаются PeerAuthentication и RequestAuthentication?](#q16-чем-различаются-peerauthentication-и-requestauthentication)
- [Q17. Как Istio валидирует JWT-токены?](#q17-как-istio-валидирует-jwt-токены)

**Observability**
- [Q18. (!) Какие метрики Istio отдаёт в Prometheus?](#q18--какие-метрики-istio-отдаёт-в-prometheus)
- [Q19. Как устроен distributed tracing (Jaeger, Tempo)?](#q19-как-устроен-distributed-tracing-jaeger-tempo)
- [Q20. Что такое access logs в Istio и чем за них платят?](#q20-что-такое-access-logs-в-istio-и-чем-за-них-платят)
- [Q21. Зачем нужен Kiali?](#q21-зачем-нужен-kiali)

**Ambient mode**
- [Q22. (!) Что такое ambient mode и почему он без sidecar?](#q22--что-такое-ambient-mode-и-почему-он-без-sidecar)
- [Q23. Что делают ztunnel и waypoint proxy?](#q23-что-делают-ztunnel-и-waypoint-proxy)

**Production**
- [Q24. (!) Чем Istio отличается от Linkerd и Consul Connect?](#q24--чем-istio-отличается-от-linkerd-и-consul-connect)
- [Q25. Какие у Istio минусы?](#q25-какие-у-istio-минусы)
- [Q26. Когда стоит и когда не стоит использовать service mesh?](#q26-когда-стоит-и-когда-не-стоит-использовать-service-mesh)

## Q1. (!) Что такое service mesh?

```text
Istio 1.32.1, sidecar. Заказы и каталог работают в Kubernetes.
Три команды хотят общие правила mTLS, маршрутизации и метрик
для вызовов между сервисами. Бизнес-проверки остаются в приложениях.
Какие задачи можно вынести в общий слой связи?
```

```mermaid
flowchart LR
    A[orders] --- PA[Прокси в pod orders]
    PA --- PB[Прокси в pod catalog]
    PB --- B[catalog]
```

**Service mesh** централизует сетевые функции для включённого в него трафика. Прокси применяют общие правила маршрутизации, балансировки, mTLS, авторизации и собирают сетевую телеметрию. Приложение по-прежнему отвечает за бизнес-авторизацию, идемпотентность и передачу trace context между своими вызовами.

В sidecar-режиме прокси размещён рядом с приложением. В ambient базовый транспорт вынесен в ztunnel, а HTTP может проходить через waypoint. Control plane раздаёт конфигурацию, которой руководствуется каждый прокси. За общий слой платят ресурсами, задержкой и дополнительной эксплуатацией.

## Q2. (!) Что такое Istio?

```text
Istio 1.32.1, Kubernetes. Для одного namespace выбран sidecar,
для другого рассматривают ambient без waypoint.
Какие компоненты Istio нужны для каждого режима и кто задаёт политики?
```

Istio реализует service mesh. В sidecar-режиме Envoy в pod обрабатывает L4 и распознанный L7-трафик. В ambient ztunnel обеспечивает L4, а waypoint добавляет возможность применять L7-политики. В обоих случаях Istiod получает сведения о сервисах и политиках и программирует прокси.

Практические задачи включают canary, аутентификацию и авторизацию workload, метрики и управление повторами. Набор функций зависит от режима и от того, через какие прокси проходит вызов.

## Q3. Как устроена архитектура Istio (control plane vs data plane)?

```text
Istio 1.32.1, sidecar. Два готовых Envoy уже получили маршруты,
видят доступные endpoints и имеют действующие сертификаты.
Istiod временно недоступен. Затем создаётся новый pod.
Что это меняет для существующих вызовов и нового pod?
```

```mermaid
flowchart LR
    A[orders] --- E1[Envoy orders]
    E1 --- E2[Envoy reviews]
    E2 --- B[reviews]
    I[Istiod временно недоступен] -.-> E1
    I -.-> E2
    N[Новый pod]
```

Control plane не пересылает прикладные запросы. Готовые Envoy могут обслуживать трафик по последней принятой конфигурации, пока доступны endpoints и действуют сертификаты. Длительный отказ затрудняет доставку новых маршрутов и endpoints, инъекцию новых pod и обновление идентичности.

Istiod получает сведения из Kubernetes API, преобразует CRD в конфигурацию прокси и участвует в выдаче workload-сертификатов. Data plane в sidecar включает Envoy, в ambient базовый путь обслуживает ztunnel и при необходимости waypoint. Начиная с Istio 1.5 функции Pilot, Citadel и Galley объединены в Istiod.

## Q4. Что такое sidecar-паттерн и зачем тут Envoy?

```yaml
# Istio 1.32.1, sidecar, mesh CNI выключен.
# Pod содержит контейнер app, istio-proxy и init-контейнер istio-init.
# Приложение слушает HTTP на 8080, порт не исключён из перехвата.
# Как входящий запрос доходит до app и где применяются политики?

containers:
  - name: app
    image: example.test/demo/app:1.0
  - name: istio-proxy
    image: docker.io/istio/proxyv2:1.32.1
```

Sidecar делит сетевой namespace pod с приложением. Без Istio CNI init-контейнер настраивает перенаправление выбранного трафика, а Envoy применяет политики по мере обработки соединений и HTTP-запросов. Входящий запрос к порту pod сначала попадает в Envoy, затем в приложение. Исходящие соединения перехватывает тот же sidecar. С Istio CNI настройку перехвата выполняет CNI-плагин. Исключённые порты и направления, а также трафик вне поддерживаемого перехвата следует учитывать отдельно.

Pod получает дополнительный контейнер и затраты на обработку запросов. Измеряют CPU, память и задержку на своей нагрузке с нужными фильтрами и телеметрией.

## Q5. (!) Какие профили установки есть у Istio?

```text
Istio 1.32.1, istioctl. Для тестового стенда нужны istiod,
входной и выходной шлюзы. Для другого стенда нужны только
компоненты control plane, а шлюзы поставляются отдельно.
Какие профили подходят для этих двух конфигураций?
```

Профиль задаёт набор компонентов и значения параметров установки. У `istioctl` профиль `default` включает istiod и ingress gateway. `demo` добавляет egress gateway и задаёт повышенные уровни трассировки и логирования. `minimal` оставляет компоненты control plane, а `empty` отключает компоненты и служит основой для явного выбора. `remote` рассчитан на кластер с внешним control plane, `preview` включает предварительные возможности, `ambient` добавляет CNI и ztunnel к своему набору компонентов. Включение workloads в ambient выполняется отдельно.

Данные о профилях относятся к способу установки. В Helm профиль задаёт значения для выбранных chart, а сами chart устанавливаются отдельно. Входной файл `IstioOperator` можно передать в `istioctl install -f` как конфигурацию установщика. Для локального просмотра состава пригодна команда `istioctl manifest generate --set profile=minimal`.

[Профили установки](https://istio.io/latest/docs/setup/additional-setup/config-profiles/)

## Q6. Чем отличается авто-инъекция sidecar от ручной?

```text
Istio 1.32.1, обычная автоинъекция без ревизий.
В demo уже запущен pod без sidecar. На namespace добавили
istio-injection=enabled. Отключающих меток pod нет, webhook доступен.
Затем создали второй pod из того же шаблона. Чем они отличаются
и на каком этапе изменится манифест при ручной инъекции?
```

Webhook изменяет новый объект Pod при admission. Уже работающий pod сохранит прежний состав контейнеров, а следующий получит прокси при выполнении условий инъекции. Для существующего Deployment требуется пересоздание pod по управляемой раскатке. Для точечного отключения используют метку `sidecar.istio.io/inject: "false"` в `spec.template.metadata.labels`.

Ручная инъекция заранее преобразует входной манифест. Например, `istioctl kube-inject -f deploy.yaml -o deploy-injected.yaml` записывает результат для просмотра. При ревизионной установке отдельно проверяют выбор webhook по `istio.io/rev`. Istio CNI меняет способ настройки перенаправления, сам Envoy остаётся в pod.

[Инъекция sidecar](https://istio.io/latest/docs/setup/additional-setup/sidecar-injection/)

## Q7. (!) Что такое VirtualService?

```yaml
# Istio 1.32.1, sidecar. Обе версии reviews готовы, Service
# и DestinationRule из Q8 в demo. Запросы идут из mesh по HTTP.
# Какой subset выберется с User-Agent: Chrome/120 и без заголовка?

apiVersion: networking.istio.io/v1
kind: VirtualService
metadata:
  name: reviews
  namespace: demo
spec:
  hosts:
    - reviews
  http:
    - match:
        - headers:
            user-agent:
              regex: ".*Chrome.*"
      route:
        - destination:
            host: reviews
            subset: v2
    - route:
        - destination:
            host: reviews
            subset: v1
```

**VirtualService** задаёт правила маршрутизации. Для HTTP применяется первое совпавшее правило в списке. В примере заголовок с `Chrome` ведёт на v2, запрос без заголовка попадает в последнее правило и идёт на v1. Поставьте безусловное правило в конец, чтобы оно не поглотило следующие правила.

В одном объекте `match` условия объединяются через AND, объекты в списке `match` через OR. Для HTTP можно проверять путь, метод и заголовки. Для непрозрачного TCP и TLS без терминации работают отдельные списки правил, без разбора HTTP-заголовков. В примере `reviews` разрешается относительно namespace ресурса, для межпространственных ссылок используйте полное имя. Метки subset задаются в Q8.

[VirtualService](https://istio.io/latest/docs/reference/config/networking/virtual-service/)

## Q8. (!) Что такое DestinationRule?

```yaml
# Istio 1.32.1, sidecar. У Service reviews три готовых endpoint:
# a и b с version=v1, c с version=v2. VirtualService выбрал v1.
# Из какого набора прокси выберет endpoint и откуда возьмёт политику?

apiVersion: networking.istio.io/v1
kind: DestinationRule
metadata:
  name: reviews
  namespace: demo
spec:
  host: reviews
  trafficPolicy:
    loadBalancer:
      simple: LEAST_REQUEST
    connectionPool:
      tcp:
        maxConnections: 100
      http:
        http1MaxPendingRequests: 50
    outlierDetection:
      consecutive5xxErrors: 5
      interval: 30s
      baseEjectionTime: 30s
  subsets:
    - name: v1
      labels:
        version: v1
    - name: v2
      labels:
        version: v2
```

**DestinationRule** задаёт политику трафика к назначению и именованные subsets. После выбора v1 в Q7 в пуле остаются endpoints a и b, а c относится к v2. Без явного выбора subset маршрутизация к сервису может пользоваться общим набором его endpoints. Политика subset применяется к трафику этого subset.

Помимо выбора endpoints правило управляет стратегией балансировки, настройками пула, пассивным исключением проблемных endpoints и исходящим TLS. Outlier detection и лимиты пула работают на прокси, обслуживающем upstream. Это разные механизмы ограничения сбоев, см. Q11.

[DestinationRule](https://istio.io/latest/docs/reference/config/networking/destination-rule/)

## Q9. Зачем нужен Gateway?

```yaml
# Istio 1.32.1. В demo уже работают ingress proxy и его Service
# с портом 443, TLS Secret demo-api-tls доступен прокси.
# У pod этого прокси метка istio=demo-ingressgateway.
# В demo доступен Service reviews с единственным портом HTTP 8080.
# Для api.example.test нет VirtualService или других маршрутов.
# Какую часть обработки задаёт Gateway и что ещё нужно для /reviews?

apiVersion: networking.istio.io/v1
kind: Gateway
metadata:
  name: my-gateway
  namespace: demo
spec:
  selector:
    istio: demo-ingressgateway
  servers:
    - port:
        number: 443
        name: https
        protocol: HTTPS
      tls:
        mode: SIMPLE
        credentialName: demo-api-tls
      hosts:
        - api.example.test
```

`Gateway` с API `networking.istio.io` конфигурирует listener на выбранном gateway workload. В данном примере он обрабатывает входящий HTTPS для `api.example.test` и терминирует TLS. Ресурс сам по себе не создаёт Deployment, Kubernetes Service или маршрут. Для передачи запроса в reviews нужен `VirtualService` в `demo` с `hosts: [api.example.test]` и `gateways: [my-gateway]`. В правиле HTTP для префикса `/reviews` укажите `destination.host: reviews.demo.svc.cluster.local`. Gateway в режиме TLS passthrough передаёт TLS дальше, и HTTP-путь в нём недоступен.

Это Istio CRD. Одноимённый объект `Gateway` из Kubernetes Gateway API работает в паре с объектами вроде `HTTPRoute` и использует свою модель listener и развёртывания.

[Gateway](https://istio.io/latest/docs/reference/config/networking/gateway/)

## Q10. (!) Как делать canary и blue-green через traffic splitting?

```yaml
# Istio 1.32.1, sidecar. Subsets v1 и v2 здоровы, оба развёрнуты.
# На каждом этапе считаем все новые HTTP-запросы этого маршрута
# без повторов. Сначала на v2 должно идти около 10% из них.
# Затем нужно целиком перевести новые запросы на v2 и оставить v1
# готовой к возврату. Как изменятся правила и что показывает выборка?

# Фрагмент spec VirtualService для reviews.demo.svc.cluster.local
http:
  - route:
      - destination:
          host: reviews
          subset: v1
        weight: 100
      - destination:
          host: reviews
          subset: v2
        weight: 0
```

При canary веса задают относительную долю новых подходящих запросов. При 90/10 около 10% направляются на v2. Если из 80 запросов на v2 ушло 6, наблюдаемая доля равна 7,5%. При отсутствии запросов долю определить нельзя. Небольшая выборка или смещение из-за ошибок и повторов могут изменить долю ответов. Длительные уже открытые потоки могут продолжить работу по старому маршруту.

При blue-green обе версии готовы, а веса меняют с 100/0 на 0/100. Поддерживайте совместимость схемы и состояния на обеих версиях: возврат маршрута сам по себе не отменяет изменений данных. Можно также выделить тестовую группу надёжным заголовком, выставляемым доверенным компонентом, с безусловной веткой для остальных. Argo Rollouts и Flagger могут автоматизировать шаги и проверку метрик.

```yaml
http:
  - match:
      - headers:
          x-canary:
            exact: "true"
    route:
      - destination:
          host: reviews
          subset: v2
  - route:
      - destination:
          host: reviews
          subset: v1
```

[VirtualService](https://istio.io/latest/docs/reference/config/networking/virtual-service/)

## Q11. Как настроить retries, timeouts и circuit breaking?

```yaml
# Istio 1.32.1, sidecar. Идемпотентный GET, повторы есть только
# в Envoy. Маршрут допускает до трёх повторов, 2 с на попытку,
# 5 с на запрос. Upstream каждый раз отвечает HTTP 503 почти через
# 2 с. Какой бюджет ограничит число попыток и где задать лимиты пула?

# Элемент spec.http в VirtualService
timeout: 5s
retries:
  attempts: 3
  perTryTimeout: 2s
  retryOn: "503"
route:
  - destination:
      host: reviews.demo.svc.cluster.local
```

`timeout` ограничивает общий бюджет маршрута с учётом начальной попытки, повторов и задержек между ними. `perTryTimeout` ограничивает каждую попытку, а `attempts` задаёт верхнюю границу числа повторов. В примере максимум четыре попытки по числу, но третья получит только остаток общего бюджета, если первые две заняли почти по 2 с. Учитывайте deadline клиента и propagation бюджета дальше по цепочке. Повторы на нескольких уровнях умножают нагрузку. Для операций с эффектом нужна осознанная стратегия идемпотентности.

Лимиты пула в `DestinationRule.trafficPolicy.connectionPool` ограничивают число соединений или ожидающих/активных запросов с учётом протокола. `outlierDetection` временно исключает проблемные endpoints по наблюдаемым сбоям, с учётом `maxEjectionPercent` и других порогов. Срабатывание этих механизмов зависит от локального состояния прокси и не гарантирует здоровье всего сервиса.

[VirtualService](https://istio.io/latest/docs/reference/config/networking/virtual-service/) · [DestinationRule](https://istio.io/latest/docs/reference/config/networking/destination-rule/)

## Q12. Что такое fault injection и зачем он нужен?

```yaml
# Istio 1.32.1, sidecar. В изолированном namespace один тестовый
# клиент обращается по HTTP к заглушке. Для маршрута заданы fault:
# задержка для 10% и HTTP 500 для 5% запросов этого маршрута.
# Клиент дожидается завершения задержки. Как читать эти доли,
# где возникнет сбой и чей deadline можно проверить?

# Фрагмент spec VirtualService для reviews.demo.svc.cluster.local
http:
  - fault:
      delay:
        percentage:
          value: 10
        fixedDelay: 5s
      abort:
        percentage:
          value: 5
        httpStatus: 500
    route:
      - destination: { host: reviews }
```

Envoy на стороне тестового клиента может задержать запрос и может вернуть синтетический HTTP-ответ согласно настройкам маршрута. Проценты относятся к своим действиям, их нельзя складывать как доли взаимоисключающих исходов. Один запрос может получить оба воздействия. При abort прокси сам отвечает клиенту. Без запросов нет выборки для оценки фактических долей. При включённом на клиенте fault Istio не включает для этого маршрута обычные route timeout и retries. Таким тестом проверяют deadline самого HTTP-клиента или обработку ошибки на другом участке с отдельной политикой.

[VirtualService](https://istio.io/latest/docs/reference/config/networking/virtual-service/)

## Q13. Что такое mirroring (shadow traffic)?

```yaml
# Istio 1.32.1, sidecar. GET на reviews направляется в v1, ответ 200.
# v2 с фиктивным хранилищем принимает зеркальные запросы, отвечает 503.
# Зеркалируем 100% исходных GET этого маршрута. В Istiod задано
# DISABLE_SHADOW_HOST_SUFFIX=false. Какой ответ получит клиент и к какой
# версии отнесутся дополнительные вызовы и их метрики?

# Фрагмент spec VirtualService для reviews.demo.svc.cluster.local
http:
  - route:
      - destination:
          host: reviews
          subset: v1
    mirror:
      host: reviews
      subset: v2
    mirrorPercentage:
      value: 100.0
```

Клиент получает 200 от v1. Основной прокси не ждёт ответа v2, а зеркальная отправка работает по принципу best effort. Ошибки v2 наблюдаемы отдельно и не подменяют ответ основного маршрута. Не ожидайте строгой гарантии доставки каждой копии.

В этой конфигурации Envoy добавляет `-shadow` к имени хоста в `Host` или `:authority`. Например, вместо `reviews` копия получает `reviews-shadow`. Если v2 проверяет имя хоста, сравните его в логах с ожидаемым, прежде чем связывать 503 с изменением кода. В Istio 1.32.1 при `DISABLE_SHADOW_HOST_SUFFIX=true` суффикс отключён. Когда исходных GET нет, доля доставленных копий не определена.

Выделите тестовой версии отдельное состояние и проверьте допустимость передаваемых данных. Копия запроса способна повторить побочный эффект. В сравнении с canary результат зеркального вызова клиенту не возвращается.

[VirtualService](https://istio.io/latest/docs/reference/config/networking/virtual-service/)

## Q14. (!) Как работает mutual TLS (mTLS) в Istio?

```yaml
# Istio 1.32.1, sidecar. В demo у reviews метка app=reviews.
# orders и reviews подключены к mesh,
# оба приложения обмениваются с локальными прокси по HTTP.
# У orders нет явной настройки TLS для reviews, Auto mTLS включён.
# Где установится mTLS и что будет с прямым plaintext без mesh?

apiVersion: security.istio.io/v1
kind: PeerAuthentication
metadata:
  name: reviews-strict
  namespace: demo
spec:
  selector:
    matchLabels:
      app: reviews
  mtls:
    mode: STRICT
```

При взаимном TLS клиент и сервер предъявляют сертификаты и проверяют друг друга.

В этом примере исходящий Envoy установит соединение с входящим Envoy по mTLS благодаря Auto mTLS, а приложения используют HTTP на своих участках. Стороны проверяют workload-сертификаты. Istio выдаёт и ротирует сертификаты, идентичность привязана к trust domain, namespace и service account. Если приложение само использует HTTPS, его TLS имеет отдельные границы и может передаваться сквозь mesh как непрозрачный трафик.

`PeerAuthentication` задаёт требования к входу. `STRICT` отклоняет вход без mesh mTLS, `PERMISSIVE` принимает два вида трафика для миграции, `DISABLE` отключает mesh mTLS на данном входе в sidecar-режиме. В ambient HBONE использует mTLS, `DISABLE` там не поддерживается. Исходящий TLS Envoy можно явно указать в `DestinationRule` (`ISTIO_MUTUAL` для сертификатов Istio). При отсутствии явной политики Auto mTLS выбирает его для подходящих mesh endpoints. Проверка identity отделена от решения о доступе, см. Q15.

[PeerAuthentication](https://istio.io/latest/docs/reference/config/security/peer_authentication/) · [Границы TLS](https://istio.io/latest/docs/ops/configuration/traffic-management/tls-configuration/)

## Q15. (!) Что такое Authorization Policies?

```yaml
# Istio 1.32.1, sidecar. У app=api в demo режим STRICT.
# Оба клиента используют mesh mTLS в trust domain cluster.local.
# Service accounts клиентов (namespace/имя) указаны как demo/web и demo/batch.
# Входящий Envoy распознаёт HTTP. Других политик авторизации нет.
# Сравните GET /api/items от SA web, POST туда же от SA web
# и GET /api/items от SA batch. Какое решение примет входящий прокси?

apiVersion: security.istio.io/v1
kind: AuthorizationPolicy
metadata:
  name: web-only
  namespace: demo
spec:
  selector:
    matchLabels:
      app: api
  action: ALLOW
  rules:
    - from:
        - source:
            principals: ["cluster.local/ns/demo/sa/web"]
      to:
        - operation:
            methods: ["GET"]
            paths: ["/api/*"]
```

`AuthorizationPolicy` принимает решение о доступе. При отсутствии совпадающих запретов и наличии правила ALLOW нужен хотя бы один совпадающий ALLOW для workload. Для `GET /api/items` от `demo/web` совпадают и `cluster.local/ns/demo/sa/web`, и метод, и путь. Запрос проходит к приложению. Для POST от того же клиента не совпадает метод, а для GET от `demo/batch` не совпадает principal. Оба получают 403. Даже `web` из namespace `test` с действующим сертификатом получил бы 403, поскольку в principal входит namespace. Identity источника берётся из mTLS. HTTP-метод и путь имеют смысл на прокси, который видит HTTP.

Политики оцениваются в порядке CUSTOM, DENY, ALLOW. При отсутствии ALLOW запрос разрешается, если другие проверки его не отклонили. Пустой `spec: {}` для ALLOW без правил сам ничего не разрешает и даёт default-deny при отсутствии других совпадающих ALLOW. В отличие от него, `rules: [{}]` совпадает с любым запросом. Для ambient L4-политику с селектором исполняет ztunnel, а HTTP-правило прикрепляют через `targetRefs` к Service с waypoint или к waypoint Gateway.

[AuthorizationPolicy](https://istio.io/latest/docs/reference/config/security/authorization-policy/)

## Q16. Чем различаются PeerAuthentication и RequestAuthentication?

```yaml
# Istio 1.32.1, sidecar. Клиент вызывает app=api в demo
# по HTTP поверх mesh mTLS. На api действует указанная политика,
# политик авторизации нет. Отдельно проверяем запрос без токена
# и запрос с недействительной подписью. Что проверит каждый слой?

apiVersion: security.istio.io/v1
kind: RequestAuthentication
metadata:
  name: jwt-auth
  namespace: demo
spec:
  selector:
    matchLabels:
      app: api
  jwtRules:
    - issuer: https://auth.example.test
      audiences: [demo-api]
      jwksUri: https://auth.example.test/.well-known/jwks.json
      presence: OPTIONAL
```

`PeerAuthentication` задаёт требования к входящему транспортному mTLS. При mTLS из workload-сертификата можно получить идентичность непосредственного отправителя.

`RequestAuthentication` действует на HTTP-уровне и определяет, как проверить JWT запроса, выданный пользователю или сервису. В примере с `OPTIONAL` запрос без токена проходит этот фильтр, а запрос с неверной подписью отклоняется. В Istio 1.32.1 у правила JWT можно выставить `presence: REQUIRED` для отклонения запроса без этого токена. Разрешение действий по claims задаётся отдельно через `AuthorizationPolicy`. В ambient базовый ztunnel применяет L4-политику, проверку JWT выполняет waypoint на пути HTTP-запроса при корректном `targetRefs`.

[PeerAuthentication](https://istio.io/latest/docs/reference/config/security/peer_authentication/) · [RequestAuthentication](https://istio.io/latest/docs/reference/config/security/request_authentication/)

## Q17. Как Istio валидирует JWT-токены?

```yaml
# Istio 1.32.1, sidecar. В demo для app=api действуют только политики ниже.
# Четыре обычных HTTP GET. Ключи JWKS доступны. Первый GET без JWT,
# у остальных по одному Bearer JWT в Authorization. У второго неверная подпись.
# У третьего и четвёртого JWT валидны, iss=https://auth.example.test,
# aud=demo-api, одинаковый срок действия и строковый sub="user-42".
# У третьего role="viewer", у четвёртого role="admin".
# На каком этапе решается судьба каждого запроса?

apiVersion: security.istio.io/v1
kind: RequestAuthentication
metadata:
  name: jwt-auth
  namespace: demo
spec:
  selector:
    matchLabels:
      app: api
  jwtRules:
    - issuer: https://auth.example.test
      audiences: [demo-api]
      jwksUri: https://auth.example.test/.well-known/jwks.json
      presence: OPTIONAL
---
apiVersion: security.istio.io/v1
kind: AuthorizationPolicy
metadata:
  name: role-admin
  namespace: demo
spec:
  selector:
    matchLabels:
      app: api
  action: ALLOW
  rules:
    - from:
        - source:
            requestPrincipals: ["*"]
      when:
        - key: request.auth.claims[role]
          values: ["admin"]
```

JWT-фильтр проверяет издателя, подпись по JWKS, срок действия и аудиторию. При `presence: OPTIONAL` можно пройти эту проверку без токена. Дальше политика ALLOW требует одновременно подходящий request principal и роль `admin`.

| GET | JWT-фильтр | Проверка ALLOW | Итог |
|---|---|---|---|
| Без JWT | Пропускает | Нет principal | 403 |
| Неверная подпись | Отклоняет | Не выполняется | 401 |
| Валидный viewer | Пропускает | Не совпала роль | 403 |
| Валидный admin | Пропускает | Оба условия выполнены | Запрос передан приложению |

В Istio 1.32.1 для `requestPrincipals: ["*"]` нужны непустые строковые `iss` и `sub`. [RFC 7519](https://www.rfc-editor.org/rfc/rfc7519.html#section-4.1.2) допускает отсутствие `sub`. Валидный токен администратора без `sub` прошёл бы JWT-фильтр, но получил бы 403 на этапе авторизации.

При `presence: REQUIRED` отсутствие токена отклонял бы JWT-фильтр. JWT и peer identity отвечают за разные стороны доступа. Проверки объектов и бизнес-правила остаются на уровне приложения.

[RequestAuthentication](https://istio.io/latest/docs/reference/config/security/request_authentication/) · [AuthorizationPolicy](https://istio.io/latest/docs/reference/config/security/authorization-policy/)

## Q18. (!) Какие метрики Istio отдаёт в Prometheus?

```text
Istio 1.32.1, sidecar. Prometheus собирает HTTP-метрики обоих
прокси для orders → reviews. Оба наблюдают один успешный GET.
За последние 5 минут нужны RPS, доля ответов 500–599 среди всех
HTTP-запросов к workload reviews в namespace demo и p95 задержки
тех же запросов на стороне получателя. Гистограмма классическая.
Сбор исправен, для rate хватает отсчётов. Других кластеров нет.
Какие серии и метки подходят? Что останется для непрозрачного TCP?
```

Envoy публикует стандартные метрики для распознанного протокола. Prometheus должен собирать их с нужных прокси. Для HTTP используются счётчик `istio_requests_total`, гистограммы `istio_request_duration_milliseconds`, `istio_request_bytes` и `istio_response_bytes`. Для TCP доступны показатели открытых и закрытых соединений и счётчики байтов `istio_tcp_*`.

Для обзора со стороны назначения фильтруют `reporter="destination"` и целевой workload, иначе одна операция может попасть в подсчёт с обеих сторон. Частоту берут через `rate`, долю 5xx считают по `response_code`, для p95 применяют `histogram_quantile` к скорости роста бакетов с сохранением метки `le`. Измерения описывают прокси, приложение добавляет свои бизнес-метрики. У ambient без waypoint наблюдаемость этого пути ограничена L4. На агрегатах Prometheus строят дашборды и алерты. При подходящем сигнале их можно использовать как вход для KEDA.

Один GET увеличивает счётчик получателя один раз. Для RPS используйте знаменатель дроби ниже. Обе суммы охватывают один workload в одном namespace. В числителе оставляем только ответы 5xx.

```promql
(
  sum(rate(istio_requests_total{
    reporter="destination", destination_workload_namespace="demo",
    destination_workload="reviews", response_code=~"5[0-9][0-9]"
  }[5m])) or vector(0)
)
/
(
  sum(rate(istio_requests_total{
    reporter="destination", destination_workload_namespace="demo",
    destination_workload="reviews"
  }[5m])) > 0
)
```

После `sum` нет меток группировки. Поэтому `or vector(0)` подставляет ноль, если при исправном сборе за окно нет ряда 5xx. Сравнение `> 0` без `bool` сохраняет положительный RPS как делитель. При 2 ошибках в секунду из 80 запросов в секунду доля равна 0,025, или 2,5%. Если трафик есть, а ошибок нет, доля равна нулю. При нулевом или отсутствующем знаменателе результат пуст. Отличить простой от сбоя сбора поможет проверка доступности источников метрик.

```promql
histogram_quantile(0.95, sum by (le) (
  rate(istio_request_duration_milliseconds_bucket{
    reporter="destination", destination_workload_namespace="demo",
    destination_workload="reviews"
  }[5m])
))
```

Результат оценивает p95 в миллисекундах. При нуле наблюдений квантиль не определён. Для нативной гистограммы используют саму метрику без суффикса `_bucket` и без группировки по `le`.

[Стандартные метрики](https://istio.io/latest/docs/reference/config/metrics/)

## Q19. Как устроен distributed tracing (Jaeger, Tempo)?

```text
Istio 1.32.1, sidecar. Оба Envoy экспортируют span в OTel Collector,
на входе запрос выбран для трассировки. A при обработке входящего
HTTP создаёт новый HTTP-запрос к B без входного trace context.
Станут ли наблюдения одним trace, если выбрать 100% запросов,
для которых прокси принимает новое решение о трассировке?
```

Envoy создаёт и экспортирует span в соответствии с настройкой tracing. Увеличение sampling влияет на вероятность записи, а для объединения соседних span нужен общий trace context. При построении нового исходящего запроса приложение переносит контекст (например W3C Trace Context при выбранном OTel-провайдере) через инструментацию или свой middleware. Иначе следующий прокси может начать независимый trace либо не записать его по правилам выборки.

Пример предполагает зарегистрированный в `MeshConfig.extensionProviders` провайдер `otel-demo` с OTel Collector и доступную цепочку экспорта из Collector в Jaeger или Tempo. `randomSamplingPercentage` относится к новым решениям о выборке при отсутствии уже принятого решения в контексте. То, что экспортируется в Collector, также зависит от его настроек.

```yaml
apiVersion: telemetry.istio.io/v1
kind: Telemetry
metadata:
  name: tracing
  namespace: demo
spec:
  tracing:
    - providers:
        - name: otel-demo
      randomSamplingPercentage: 10
```

Подробнее см. в [OpenTelemetry](../monitoring/opentelemetry-interview.md).

[Выборка трасс](https://istio.io/latest/docs/tasks/observability/distributed-tracing/sampling/) · [Экспорт OpenTelemetry](https://istio.io/latest/docs/tasks/observability/distributed-tracing/opentelemetry/)

## Q20. Что такое access logs в Istio и чем за них платят?

```text
Istio 1.32.1, sidecar. Один HTTP-прокси пишет запись размером
около 800 байт на запрос. На нём 2000 запросов/с.
Все запросы логируются. Как оценить объём до сжатия и чем
ограничить поток, сохранив диагностику ответов 5xx?
```

HTTP access log записывает наблюдение прокси о запросе, например код, флаги ответа и объём данных. В данном расчёте один прокси даёт около 1,6 МБ/с или 138,24 ГБ за сутки в десятичных единицах, до сжатия, индексации и ротации. Если логируют оба прокси, нужно считать нагрузку и записи каждого.

Через Telemetry можно выбрать область логирования и фильтр CEL. Для хранения и разбора сочетайте фильтры, разумный срок хранения и маскирование чувствительных полей. Общее число успешных запросов и долю ошибок удобнее отслеживать метриками. При отдельном сборе логов несколько прокси могут дать несколько записей на один вызов.

Фикстура ниже сохраняет записи об HTTP-ответах 5xx выбранного workload. Она предполагает провайдер stdout `envoy`. Логирование TCP-соединений требует отдельного условия, поскольку для них отсутствует `response.code`. Поле может отсутствовать и при сбое до получения HTTP-ответа. [Фильтры Telemetry](https://istio.io/latest/docs/tasks/observability/logs/telemetry-api/)

```yaml
apiVersion: telemetry.istio.io/v1
kind: Telemetry
metadata:
  name: review-errors
  namespace: demo
spec:
  selector:
    matchLabels:
      app: reviews
  accessLogging:
    - providers:
        - name: envoy
      filter:
        expression: "has(response.code) && response.code >= 500 && response.code < 600"
```

Формат записи настраивается у провайдера. Базовая настройка через MeshConfig использует `accessLogFile: /dev/stdout` и `accessLogFormat` с полями `%START_TIME%`, `%RESPONSE_CODE%` и `%BYTES_SENT%`. Добавьте `%RESPONSE_FLAGS%`, чтобы различить два случая с кодом 503. При `UO` (upstream overflow) проверьте лимиты пула и очередь, при `UF` (upstream connection failure) проверьте установку соединения с upstream.

[Access logs](https://istio.io/latest/docs/tasks/observability/logs/access-log/)

## Q21. Зачем нужен Kiali?

```text
Istio 1.32.1. В Kiali открыто окно за последние 5 минут.
Prometheus подключён, tracing backend не настроен.
В YAML есть маршрут к reviews-v2, вызовов за это окно нет.
Что показывает граф и откуда брать данные для диагностики?
```

Kiali строит граф по телеметрии Prometheus за выбранный промежуток, проверяет конфигурацию и показывает состояние workloads. Пустое ребро может означать отсутствие наблюдаемого трафика в выбранном окне, недоступность метрик или неподходящие фильтры. Наличие маршрута в YAML проверяют в разделе конфигурации, факт его доставки на прокси при необходимости уточняют через `istioctl proxy-config`. Ссылки на трейсы требуют подключённого tracing backend.

Команда `istioctl dashboard kiali` открывает уже установленный Kiali. Установка демонстрационного дополнения и эксплуатационная настройка доступа и хранения данных решаются отдельно. [Возможности Kiali](https://kiali.io/docs/features/)

## Q22. (!) Что такое ambient mode и почему он без sidecar?

```text
Istio 1.32.1, ambient. Istio CNI и ztunnel работают на обеих нодах.
Namespace demo подключён, pod-ы без sidecar. Waypoint отсутствует.
orders вызывает reviews по Service. Требуются mTLS, правило по
методу HTTP и HTTP-метрики. Что доступно на этом пути сейчас?
```

```mermaid
flowchart LR
    A[orders без sidecar] --> Z1[ztunnel ноды A]
    Z1 --> Z2[ztunnel ноды B]
    Z2 --> B[reviews без sidecar]
```

Ambient стал общедоступен в Istio 1.24. В этом режиме нет прокси на каждый pod. Istio CNI подключает workload к ztunnel на ноде после opt-in `istio.io/dataplane-mode=ambient`, для штатного подключения существующих pod без sidecar пересоздание обычно не требуется. Для перехода с sidecar надо отдельно убрать инъекцию и заменить pod с прежним прокси.

Ztunnel обеспечивает L4-соединения с mTLS через HBONE и поддерживает аутентификацию и авторизацию по сетевым атрибутам и identity. В заданном пути без waypoint он не применяет GET-политику и не даёт HTTP-метрики. Для этих функций нужен L7-прокси и подключение назначения к нему. Экономия зависит от числа нод, размещения waypoint, фильтров и распределения нагрузки.

[Выпуск ambient GA](https://istio.io/latest/blog/2024/ambient-reaches-ga/) · [Обзор ambient](https://istio.io/latest/docs/ambient/overview/)

## Q23. Что делают ztunnel и waypoint proxy?

```text
Istio 1.32.1. В demo оба клиента и pod reviews работают в ambient
без sidecar. Оба отправляют HTTP GET. Первый использует ClusterIP
Service reviews, второй обращается к IP того же pod напрямую.
У Service задана метка istio.io/use-waypoint=reviews-waypoint.
Этот waypoint в demo готов, тип трафика service. Других waypoint нет.
AuthorizationPolicy с targetRefs на Service reviews разрешает только GET.
На pod reviews действует L4-политика, допускающая обоих клиентов
и reviews-waypoint. Других ограничений нет.
Где будут действовать L4-политика и правило GET для Service?
```

Ztunnel написан на Rust, работает как DaemonSet и отвечает за транспорт, workload identity, L4-политику на стороне назначения и TCP-телеметрию. Waypoint разворачивается отдельно. В стандартном классе `istio-waypoint` это Envoy. Waypoint можно подключить к namespace, Service или workload с учётом настроенного типа трафика.

При обращении к Service трафик указанной пары проходит через готовый waypoint, при обращении к IP pod Service-only waypoint не выбирается. L4-политика для workload действует на ztunnel, а L7-правило `AuthorizationPolicy` с `targetRefs` на Service применяется на waypoint только для проходящего через него трафика. На последнем участке ztunnel проверяет удостоверение непосредственного отправителя. Для первого GET это service account waypoint, для второго это service account второго клиента. Оба проходят L4-проверку по условиям примера. Если заменить первый GET на POST, waypoint вернёт 403 ещё до передачи запроса получателю.

При миграции проверьте и режим источника. В Istio 1.32 клиент с sidecar может обращаться к ambient-назначению без waypoint, и тогда ztunnel видит identity клиента. Если путь через waypoint обязателен, добавляют L4-политику на назначении, разрешающую вход только от identity waypoint, с учётом разрешённых путей ingress и служебного трафика.

Для маршрутов waypoint используют Gateway API с `parentRefs`. `VirtualService` в ambient имеет статус Alpha. Смешивать его с настройкой Gateway API для этого трафика документация не поддерживает.

[L7 в ambient](https://istio.io/latest/docs/ambient/usage/l7-features/) · [Настройка waypoint](https://istio.io/latest/docs/ambient/usage/waypoint/)

## Q24. (!) Чем Istio отличается от Linkerd и Consul Connect?

```text
Команда сравнивает Istio 1.32.1, Linkerd и Consul service mesh.
Сценарий A: Kubernetes, требуется режим без sidecar в каждом pod.
Сценарий B: Kubernetes, подходит специализированный sidecar.
Сценарий C: часть сервисов работает на VM, уже используется Consul.
Какие различия в размещении прокси и интеграции стоит проверить?
```

Istio даёт выбор между Envoy-sidecar и ambient с ztunnel и опциональным waypoint. Для HTTP-политики в ambient нужно проверить, через какой waypoint идёт трафик и поддерживается ли нужная функция. Linkerd использует специализированный прокси на Rust в pod и ориентирован на Kubernetes. Consul service mesh интегрируется одновременно с Kubernetes и workloads вне него, включая VM. Для Consul учитывают размещение прокси, регистрацию сервисов и существующий control plane.

Выбор зависит от платформы, необходимых политик, наличия команды поддержки и результатов измерения на своём трафике. Задержка, память и операционная сложность зависят от конфигурации.

[Linkerd Architecture](https://linkerd.io/2-edge/reference/architecture/) · [Consul service mesh](https://developer.hashicorp.com/consul/docs/connect)

## Q25. Какие у Istio минусы?

```text
Две нагрузки на Istio 1.32.1: 400 pod с sidecar и тот же парк
в ambient, где L7 требуется для двух Service. Нагрузка, ресурсы
и SLO заданы одинаково. Какие затраты измерить при сравнении,
включая сопровождение и обновление mesh?
```

У sidecar-режима есть затраты CPU и памяти на прокси каждого pod. Ambient переносит базовую обработку на ztunnel каждой участвующей ноды и добавляет затраты waypoint там, где нужен L7. Сравнивают p95/p99, пропускную способность и ресурсы на том же профиле соединений, размере сообщений и наборе телеметрии.

В обоих режимах нужно обслуживать Istiod, прокси и политики, проводить обновления, следить за совместимостью и уметь отличать конфигурационную проблему от сетевой или прикладной. Дополнительный L7-хоп и отказ общего waypoint стоит включить в замеры и сценарии восстановления.

[Измерение накладных расходов](https://istio.io/latest/docs/ops/deployment/performance-and-scalability/)

## Q26. Когда стоит и когда не стоит использовать service mesh?

```text
Команда A ведёт четыре сервиса. Нужны DNS, L4-изоляция и метрики
приложений, они уже работают. Команда B ведёт 25 сервисов,
нужны mTLS по identity, авторизация, canary и есть дежурная команда.
По каким требованиям и затратам решать вопрос о сервисной сетке?
```

Команда A уже закрывает заявленные требования средствами Kubernetes и приложений. Для команды B mesh может уменьшить дублирование транспортных политик и стандартизировать canary, но нужны проверка совместимости, владелец эксплуатации, наблюдаемость и план миграции. Количество сервисов само по себе ничего не гарантирует.

Сравните ближайшие варианты. Kubernetes Services и NetworkPolicy помогают с обнаружением и L3/L4-изоляцией при поддержке CNI. Связка сертификатов и инструментирования приложения может дать нужную часть mTLS и телеметрии, если команда управляет жизненным циклом и проверкой сертификатов. Linkerd и Cilium предлагают другие компромиссы. Проверьте их по реальным требованиям к L7, модели доступа и бюджету задержки.

---

## See also

- [Linkerd](linkerd-interview.md) · main alternative
- [Consul Connect](consul-interview.md) · multi-platform alternative
- [Kubernetes](kubernetes-interview.md) · required platform
- [Микросервисы](../architecture/microservices-interview.md) · main use case
- [Cloud-native Patterns](../cloud/cloud-native-patterns-interview.md) · context
- [Zero Trust](../security/zero-trust-interview.md) · Istio enables
- [mTLS](../security/mtls-interview.md) · automatic via Istio
- [Application Security](../security/application-security-interview.md) · authz
- [OpenTelemetry](../monitoring/opentelemetry-interview.md) · Istio integrates
- [Observability](../monitoring/observability-interview.md) · context
- [Deployment Strategies](../cicd/deployment-strategies-interview.md) · canary через Istio
- [Resilience Patterns](../architecture/resilience-patterns-interview.md) · retries, circuit breaker
- [Networking](../architecture/networking-interview.md) · L4/L7 concepts

- [Ansible](ansible-interview.md)
- [ArgoCD и GitOps](argocd-interview.md)
- [HashiCorp Consul](consul-interview.md)
- [Docker](docker-interview.md)
- [Git](git-interview.md)
- [Gradle и Maven](gradle-maven-interview.md)
