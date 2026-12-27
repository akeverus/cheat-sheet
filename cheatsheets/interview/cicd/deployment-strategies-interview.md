---
title: "Вопросы на собеседовании: Стратегии деплоя"
description: "Полное руководство по стратегиям деплоя: Blue-Green, Canary, Rolling Update, Recreate, GitOps, Argo Rollouts, Helm, CI/CD пайплайны"
tags:
  - interview
  - cicd
  - deployment-strategies-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Стратегии деплоя"
  - "Стратегии деплоя собеседование"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `Стратегии деплоя`

Комплексное руководство по вопросам собеседования на тему стратегий деплоя для Senior Java Developer. Охватывает основные стратегии (`Blue-Green`, `Canary`, `Rolling Update`, `Recreate`), инструменты (`Argo Rollouts`, `Helm`, `Istio`), CI/CD пайплайны и best practices.

## Полезные ссылки

### Официальная документация

- [Kubernetes Deployment](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/) — стратегии обновления подов
- [Argo Rollouts](https://argoproj.github.io/argo-rollouts/) — прогрессивный деплой в Kubernetes
- [Argo CD](https://argo-cd.readthedocs.io/) — GitOps для Kubernetes
- [Helm](https://helm.sh/docs/) — менеджер пакетов Kubernetes
- [Istio Traffic Management](https://istio.io/latest/docs/concepts/traffic-management/) — управление трафиком
- [Flagger](https://docs.flagger.app/) — автоматизация Canary/Blue-Green
- [Deployment Strategies (Martin Fowler)](https://martinfowler.com/bliki/BlueGreenDeployment.html) — Blue-Green паттерн
- [Canary Deployments (Martin Fowler)](https://martinfowler.com/bliki/CanaryRelease.html) — Canary паттерн
- [Deployment Strategies](https://www.baeldung.com/ops/deployment-strategies) — обзор всех стратегий деплоя на Baeldung

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основные стратегии деплоя**
- [Q1. (!) Как переключить Blue-Green трафик на проверенную версию в Kubernetes?](#q1--что-такое-blue-green-деплой-и-когда-его-использовать)
- [Q2. (!) Какую величину задают веса 95 и 5 в этом HTTP-маршруте Istio?](#q2--что-такое-canary-деплой-и-чем-он-отличается-от-blue-green)
- [Q3. (!) Что такое Rolling Update и как он работает в Kubernetes?](#q3--что-такое-rolling-update-и-как-он-работает-в-kubernetes)
- [Q4. Что такое Recreate стратегия и когда её применять?](#q4-что-такое-recreate-стратегия-и-когда-её-применять)
- [Q8. Что такое A/B деплой и когда его использовать?](#q8-что-такое-ab-деплой-и-когда-его-использовать)
- [Q11. Что такое immutable deployment и чем он лучше in-place update?](#q11-что-такое-immutable-deployment-и-чем-он-лучше-in-place-update)
- [Q16. Что такое dark launch и когда его применять?](#q16-что-такое-dark-launch-и-когда-его-применять)

**Zero-downtime и Rollback**
- [Q5. (!) Как обеспечить zero-downtime при деплое?](#q5--как-обеспечить-zero-downtime-при-деплое)
- [Q6. Что такое rollback и как его выполнить в Kubernetes?](#q6-что-такое-rollback-и-как-его-выполнить-в-kubernetes)
- [Q15. Как обеспечить откат (rollback) при проблемах после деплоя?](#q15-как-обеспечить-откат-rollback-при-проблемах-после-деплоя)
- [Q27. Как организовать деплой с нулевым даунтаймом для stateful приложений?](#q27-как-организовать-деплой-с-нулевым-даунтаймом-для-stateful-приложений)

**Pipeline, окружения и тестирование**
- [Q10. (!) Что такое deployment pipeline и какие этапы в него входят?](#q10--что-такое-deployment-pipeline-и-какие-этапы-в-него-входят)
- [Q12. Как организовать деплой в несколько окружений (dev, staging, prod)?](#q12-как-организовать-деплой-в-несколько-окружений-dev-staging-prod)
- [Q14. Что такое smoke test и когда его запускать при деплое?](#q14-что-такое-smoke-test-и-когда-его-запускать-при-деплое)
- [Q17. Как деплой связан с версионированием артефактов (semantic versioning)?](#q17-как-деплой-связан-с-версионированием-артефактов-semantic-versioning)
- [Q18. Что такое deployment approval и когда его требовать?](#q18-что-такое-deployment-approval-и-когда-его-требовать)

**Kubernetes и инфраструктура**
- [Q9. (!) Как настроить readiness и liveness probe для безопасного деплоя?](#q9--как-настроить-readiness-и-liveness-probe-для-безопасного-деплоя)
- [Q21. Как настроить постепенный Canary в Kubernetes (Istio, Flagger)?](#q21-как-настроить-постепенный-canary-в-kubernetes-istio-flagger)
- [Q22. Что такое deployment slots (Azure) и аналог в Kubernetes?](#q22-что-такое-deployment-slots-azure-и-аналог-в-kubernetes)
- [Q23. Как обеспечить консистентность конфигурации при деплое?](#q23-как-обеспечить-консистентность-конфигурации-при-деплое)
- [Q24. (!) Что такое deployment strategies в GitOps (Argo CD, Flux)?](#q24--что-такое-deployment-strategies-в-gitops-argo-cd-flux)

**Feature flags и эксперименты**
- [Q7. Что такое feature flags и как они связаны с деплоем?](#q7-что-такое-feature-flags-и-как-они-связаны-с-деплоем)
- [Q29. Как деплой связан с feature toggles и экспериментированием?](#q29-как-деплой-связан-с-feature-toggles-и-экспериментированием)

**База данных и зависимости**
- [Q13. Что такое database migration при деплое и как её выполнять?](#q13-что-такое-database-migration-при-деплое-и-как-её-выполнять)
- [Q19. Как деплоить приложение с зависимостями от внешних сервисов?](#q19-как-деплоить-приложение-с-зависимостями-от-внешних-сервисов)
- [Q20. Что такое blue-green для баз данных и в чём сложность?](#q20-что-такое-blue-green-для-баз-данных-и-в-чём-сложность)
- [Q28. Что такое backward/forward compatibility при деплое API?](#q28-что-такое-backwardforward-compatibility-при-деплое-api)

**Мониторинг, планирование и best practices**
- [Q25. Как мониторить успешность деплоя и когда считать деплой неудачным?](#q25-как-мониторить-успешность-деплоя-и-когда-считать-деплой-неудачным)
- [Q26. Что такое deployment window и как планировать деплой в production?](#q26-что-такое-deployment-window-и-как-планировать-деплой-в-production)
- [Q30. Как обеспечить идемпотентность и повторяемость деплоя?](#q30-как-обеспечить-идемпотентность-и-повторяемость-деплоя)

**Argo Rollouts и Helm**
- [Q31. (!) Как настроить Canary-деплой через Argo Rollouts?](#q31--как-настроить-canary-деплой-через-argo-rollouts)
- [Q32. (!) Как настроить Blue-Green деплой через Argo Rollouts?](#q32--как-настроить-blue-green-деплой-через-argo-rollouts)
- [Q33. (!) Как использовать Helm для управления деплоями?](#q33--как-использовать-helm-для-управления-деплоями)
- [Q34. Как настроить деплой через GitHub Actions в Kubernetes?](#q34-как-настроить-деплой-через-github-actions-в-kubernetes)
- [Q35. Как настроить деплой через GitLab CI в Kubernetes?](#q35-как-настроить-деплой-через-gitlab-ci-в-kubernetes)

**Feature flags, GitOps и Jenkins**
- [Q36. (!) Как реализовать feature flags с помощью Unleash или LaunchDarkly?](#q36--как-реализовать-feature-flags-с-помощью-unleash-или-launchdarkly)
- [Q37. Как работает GitOps-деплой через Argo CD на практике?](#q37-как-работает-gitops-деплой-через-argo-cd-на-практике)
- [Q38. Как настроить деплой через Jenkins Pipeline (Declarative)?](#q38-как-настроить-деплой-через-jenkins-pipeline-declarative)
- [Q39. Как реализовать DORA-метрики для оценки процесса деплоя?](#q39-как-реализовать-dora-метрики-для-оценки-процесса-деплоя)

**Стратегии деплоя** определяют, как новая версия вводится в эксплуатацию с минимальным риском и простоем. На собеседовании ожидают понимание: Blue-Green, Canary, Rolling Update, Recreate; zero-downtime и rollback; связь с [Kubernetes](../devops/kubernetes-interview.md), CI/CD, feature flags; миграции БД и [мониторинг деплоя](../monitoring/metrics-tracing-interview.md).

## Q1. (!) Как переключить Blue-Green трафик на проверенную версию в Kubernetes?

<a id="q1--что-такое-blue-green-деплой-и-когда-его-использовать"></a>

**Blue-Green** использует два одинаково устроенных окружения. Пользовательский трафик обслуживает активное окружение, например blue, пока green работает в резерве. Новую версию полностью разворачивают и прогревают на резервном окружении, проверяют его в изоляции, и только потом меняют маршрут пользовательского трафика на green. При проблеме маршрут можно вернуть на готовый blue. Изменение правила и его распространение по пути трафика занимают разное время.

Ключевая идея: **деплой и переключение трафика разнесены во времени**. Пока вы устанавливаете и проверяете green, ни один реальный запрос на него не идёт — поэтому ошибки сборки или конфигурации не задевают пользователей. Решение «переключать или нет» принимается по готовому, прогретому окружению.

```mermaid
graph LR
    U[Пользователи] --> LB[Load Balancer]
    LB -->|"текущий selector: blue"| B["Blue (v1.0)"]
    G["Green (v1.1), readiness и smoke пройдены"]
    
    style B fill:#4a90d9,color:#fff
    style G fill:#7bc67e,color:#fff
    style LB fill:#f5a623,color:#fff
```

Новая версия изолирована от пользовательского трафика до переключения. Пока blue готов, маршрут можно быстро вернуть одним изменением.

**Минусы:** нужны двойные ресурсы (два полных окружения работают одновременно); переключение по принципу «всё или ничего» — нельзя выкатить версию на 5% аудитории и понаблюдать; разделяемое состояние (БД, кэш) усложняет картину, потому что обе версии работают с одними данными.

**Когда применять:** когда допустимы двойные ресурсы и критичен быстрый, предсказуемый откат — например, для платёжных и других бизнес-критичных сервисов, где постепенная выкатка по метрикам не нужна, а цена ошибки высока.

**Как переключают трафик:** на уровне балансировщика (смена upstream), через `Ingress` (смена `backend Service`) или через DNS. Перед переключением на green обязательно прогоняют smoke-тесты, а при необходимости — ручную проверку. После переключения blue не удаляют: он остаётся развёрнутым с предыдущей версией, чтобы при инциденте вернуть на него трафик одной командой.

**Реализация в Kubernetes** — два `Deployment` с разными версиями образа и переключение selector у `Service`:

```yaml
# deployment-blue.yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: myapp-blue
  labels:
    app: myapp
    version: blue
spec:
  replicas: 3
  selector:
    matchLabels:
      app: myapp
      version: blue
  template:
    metadata:
      labels:
        app: myapp
        version: blue
    spec:
      containers:
        - name: myapp
          image: registry.example.com/myapp:1.0.0
          ports:
            - containerPort: 8080
          readinessProbe:
            httpGet:
              path: /ready
              port: 8080
            initialDelaySeconds: 10
            periodSeconds: 5
---
# deployment-green.yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: myapp-green
  labels:
    app: myapp
    version: green
spec:
  replicas: 3
  selector:
    matchLabels:
      app: myapp
      version: green
  template:
    metadata:
      labels:
        app: myapp
        version: green
    spec:
      containers:
        - name: myapp
          image: registry.example.com/myapp:1.1.0
          ports:
            - containerPort: 8080
          readinessProbe:
            httpGet:
              path: /ready
              port: 8080
            initialDelaySeconds: 10
            periodSeconds: 5
---
# service.yaml — переключение selector
apiVersion: v1
kind: Service
metadata:
  name: myapp
spec:
  selector:
    app: myapp
    version: blue
  ports:
    - port: 80
      targetPort: 8080
```

**Практика:** образ тегировать по версии (`myapp:1.2.3`); перед переключением проверить readiness всех подов green и smoke-тесты. Для продвижения установите в selector Service значение green. Если blue всё ещё готов и совместим с текущими данными, для возврата маршрута используйте `kubectl patch svc myapp -p '{"spec":{"selector":{"version":"blue"}}}'`; не удалять blue до стабилизации green.

## Q2. (!) Какую величину задают веса 95 и 5 в этом HTTP-маршруте Istio?

<a id="q2--что-такое-canary-деплой-и-чем-он-отличается-от-blue-green"></a>

**Canary** — это стратегия постепенной выкатки: новую версию запускают рядом со старой и направляют на неё небольшую долю трафика (например, 5%), а остальное по-прежнему идёт на стабильную версию. Если метрики новой версии в норме (ошибки, latency), долю шаг за шагом увеличивают (5% → 25% → 50% → 100%); при первых признаках деградации — трафик возвращают на старую.

Малая доля реальных запросов позволяет обнаружить проблему до полной раскатки. При весе 5 ожидаемая доля запросов к кандидату составляет 5%. Количество пользователей, которые увидят кандидата хотя бы раз, зависит от их активности.

```mermaid
graph LR
    U["HTTP-запросы к myapp"] --- R["Один маршрут VirtualService"]
    R --- V1["subset stable, v1"]
    R --- V2["subset canary, v2"]
```

Blue-Green переводит весь пользовательский трафик одним изменением маршрута после проверки резервного окружения. Canary проверяет новую версию на реальных запросах и увеличивает долю по метрикам. Для первых шагов обычно хватает нескольких реплик кандидата, но нужно управлять весами или когортами и отдельно измерять работу версий.

| Характеристика | Blue-Green | Canary |
|---|---|---|
| Переключение трафика | Всё сразу (100%) | Постепенно (5% → 25% → 100%) |
| Ресурсы | Двойные | Минимальные (1-2 canary-пода) |
| Откат | Вернуть маршрут на готовую версию | Вернуть вес кандидата к 0 |
| Сложность | Низкая | Высокая (нужен traffic splitting) |
| Валидация | До переключения | В процессе, по метрикам |

Реализация в [Kubernetes](../devops/kubernetes-interview.md): два `Deployment` (старая и новая версия) и `Service / Ingress` с правилами веса. С `Istio VirtualService`:

```yaml
apiVersion: networking.istio.io/v1beta1
kind: VirtualService
metadata:
  name: myapp
spec:
  hosts:
    - myapp
  http:
    - route:
        - destination:
            host: myapp
            subset: stable
          weight: 95
        - destination:
            host: myapp
            subset: canary
          weight: 5
---
apiVersion: networking.istio.io/v1beta1
kind: DestinationRule
metadata:
  name: myapp
spec:
  host: myapp
  subsets:
    - name: stable
      labels:
        version: v1
    - name: canary
      labels:
        version: v2
```

Оба ресурса и Service myapp находятся в одном namespace. Правило не закрепляет пользователя за версией. Ожидаемая доля HTTP-запросов к canary равна 5 из 100. В малой выборке фактическая доля может отклониться, а два запроса одного пользователя могут попасть в разные версии. В отдельной схеме canary можно закреплять за когортой и расширять именно её. [Istio, взвешенная маршрутизация](https://istio.io/latest/docs/tasks/traffic-management/traffic-shifting/).

```mermaid
graph LR
    U[Пользователи] --> LB[Load Balancer / Ingress]
    LB -->|"95% запросов"| V1["v1.0 (stable)"]
    LB -->|"5% запросов"| V2["v1.1 (canary)"]
    V2 --> M["Prometheus метрики"]
    M -->|"ОК → увеличить %"| LB
    M -->|"ошибки → откат"| V1

    style V1 fill:#4a90d9,color:#fff
    style V2 fill:#e6a817,color:#000
    style M fill:#e74c3c,color:#fff
```

При стабильных метриках долю v2 увеличивают до 50%, затем до 100%; при росте ошибок или latency трафик возвращают на v1. Вручную следить за метриками на каждом шаге неудобно, поэтому процесс автоматизируют: `Flagger` и `Argo Rollouts` сами читают метрики из [Prometheus](../monitoring/metrics-tracing-interview.md), сравнивают их с заданными порогами и либо продвигают версию на следующий шаг, либо автоматически откатывают её — без участия человека.

## Q3. (!) Что такое Rolling Update и как он работает в Kubernetes?

```text
Deployment: replicas=3, maxSurge=1, maxUnavailable=0, minReadySeconds=0. В начале все три пода v1 доступны. Планировщик разместил первый под v2, и его readiness пока не прошла. Можно ли убрать один доступный под v1? Что меняется после готовности пода v2?
```

```mermaid
flowchart LR
    Old["v1: 3 доступные реплики"]
    New["v2: первый под NotReady"]
    Config["Желаемых реплик: 3<br/>maxSurge: 1<br/>maxUnavailable: 0"]
    Config --- Old
    Config --- New
```


`RollingUpdate` постепенно заменяет реплики старого ReplicaSet новыми. Для примера ниже контроллер может создать ещё одну реплику. Пока она не станет доступной, удаление доступной старой реплики опустило бы число доступных ниже заданного минимума. Доступность для Deployment зависит от readiness и `minReadySeconds` (здесь 0).

```mermaid
sequenceDiagram
    participant K as Kubernetes
    participant Old as Поды v1
    participant New as Поды v2
    participant S as Service
    
    K->>New: Создать под v2 #1
    New-->>S: readinessProbe OK
    S->>New: Направить трафик
    K->>Old: Завершить под v1 #1 (graceful)
    K->>New: Создать под v2 #2
    New-->>S: readinessProbe OK
    S->>New: Направить трафик
    K->>Old: Завершить под v1 #2 (graceful)
    K->>New: Создать под v2 #3
    New-->>S: readinessProbe OK
    K->>Old: Завершить под v1 #3 (graceful)
    Note over K,S: Обновление завершено: все поды v2
```

Темп выкатки регулируют два параметра — они задают компромисс между скоростью и доступностью:

- **`maxSurge`** — сколько подов разрешено создать *сверх* желаемого числа реплик. Чем больше, тем быстрее идёт обновление (можно поднимать новые поды, не дожидаясь удаления старых).
- **`maxUnavailable`** задаёт допустимый дефицит доступных реплик при выкатке. `maxUnavailable: 0` ограничивает плановое уменьшение доступных реплик контроллером. Сбои подов и узлов, ошибки readiness и задержка обновления маршрутов по-прежнему могут привести к потерям запросов.

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: myapp
spec:
  replicas: 3
  strategy:
    type: RollingUpdate
    rollingUpdate:
      maxSurge: 1        # до 4 реплик с учётом surge; завершающиеся поды могут жить дольше
      maxUnavailable: 0   # минимум 3 доступных при плановом уменьшении ReplicaSet
  selector:
    matchLabels:
      app: myapp
  template:
    metadata:
      labels:
        app: myapp
    spec:
      containers:
        - name: myapp
          image: registry.example.com/myapp:1.1.0
          ports:
            - containerPort: 8080
          readinessProbe:
            httpGet:
              path: /ready
              port: 8080
            initialDelaySeconds: 10
            periodSeconds: 5
          livenessProbe:
            httpGet:
              path: /health
              port: 8080
            initialDelaySeconds: 30
            periodSeconds: 10
      terminationGracePeriodSeconds: 30
```

**Плюсы:** не нужны двойные ресурсы (в отличие от Blue-Green); обновление постепенное и безопасное за счёт readiness-проверок.

**Минусы:** во время выкатки старая и новая версии работают одновременно — приложение и схема БД должны быть к этому готовы (обратная совместимость); откат — это не мгновенное переключение, а такой же постепенный rolling обратно к предыдущей версии.

**Компромисс скорость/доступность:** при `maxUnavailable: 0` и `maxSurge: 1` контроллер заменяет реплики с запасом в одну и может ждать её готовности. При значениях по умолчанию (`maxSurge: 25%`, `maxUnavailable: 25%`) выкатка быстрее, но часть подов может быть временно недоступна.

[Kubernetes Deployment: стратегия RollingUpdate](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/#rolling-update-deployment).

## Q4. Что такое Recreate стратегия и когда её применять?

```text
Deployment обслуживают три пода v1. Контроллер получает изменение образа на v2 со стратегией Recreate. Как изменится доступность при смене версии, если v2 требуется время на запуск?
```

При обновлении шаблона **Recreate** сначала завершает поды предыдущей ревизии Deployment и лишь затем создаёт новые. Если эти поды обслуживают все запросы, между версиями возникает окно без доступных реплик.

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: myapp
spec:
  replicas: 3
  strategy:
    type: Recreate
  selector:
    matchLabels:
      app: myapp
  template:
    metadata:
      labels:
        app: myapp
    spec:
      containers:
        - name: myapp
          image: registry.example.com/myapp:2.0.0
          ports:
            - containerPort: 8080
```

**Когда применять.** Если две версии не могут работать одновременно и допустимо окно простоя. При обновлении шаблона Deployment контроллер ждёт завершения подов прежней ревизии. При ручном удалении отдельного пода ReplicaSet может сразу создать замену.

**Несовместимая миграция.** Сначала остановите приём записей и завершите операции v1. Подтвердите остановку её подов и фоновых писателей, выполните и проверьте миграцию в окне обслуживания, затем разрешите запуск v2. Например, оркестратор держит Deployment в нуле реплик до окончания миграции. Recreate сам не запускает миграцию и не ждёт её успеха. Для StatefulSet отдельная стратегия `.spec.updateStrategy.type: Recreate` появилась в Kubernetes 1.37 как alpha и выключена по умолчанию. [Deployment Recreate](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/#recreate-deployment) · [StatefulSet Recreate](https://kubernetes.io/docs/concepts/workloads/controllers/statefulset/#recreate).

## Q5. (!) Как обеспечить zero-downtime при деплое?

```text
Перед RollingUpdate доступны три реплики v1. Параметры: maxSurge=1, maxUnavailable=0. К началу удаления пода v1 его замена уже доступна. При удалении t=0 стартует preStop, через 5 с приложение получает SIGTERM. После SIGTERM приложение дослуживает активные запросы в режиме graceful shutdown. Его собственный таймаут на эту фазу равен 30 с с момента получения сигнала. Запросу в этот момент ещё нужно 28 с, общий бюджет завершения пода равен 30 с с начала удаления. Успеет ли запрос завершиться?
```

```mermaid
timeline
    title Завершение запроса при RollingUpdate
    t=0 с : Первая реплика v2 уже доступна
          : Удаление пода v1, старт preStop
    t=5 с : preStop закончен, процесс получает SIGTERM
          : Активному запросу нужны ещё 28 с
    t=30 с : Истекает terminationGracePeriodSeconds
```


При деплое без простоя пользователи продолжают получать ответы. Новые поды получают трафик после проверки готовности. Выводимый под прекращает принимать новые запросы и завершает начатые в пределах доступного бюджета. Распространение маршрутов и остановку приложения проверяют отдельно.

1. **`Rolling Update` с `maxUnavailable: 0`** и readiness probe — новые поды получают трафик только когда готовы, и старые не выводятся, пока нет замены.
2. **`Blue-Green`** — трафик переключают только после того, как новое окружение полностью прогрето и проверено.
3. **`Canary`** — трафик переводят постепенно, наблюдая за метриками.

```mermaid
graph TD
    ZD["Zero-Downtime деплой"]
    ZD --> RU["Rolling Update<br/>maxUnavailable: 0"]
    ZD --> BG["Blue-Green<br/>мгновенное переключение"]
    ZD --> CN["Canary<br/>постепенный трафик"]
    
    RU --> RP["readinessProbe"]
    RU --> GS["graceful shutdown"]
    RU --> CD["connection draining"]
    
    BG --> RP
    BG --> ST["smoke tests"]
    
    CN --> RP
    CN --> MA["анализ метрик"]
    
    style ZD fill:#2ecc71,color:#fff
    style RU fill:#3498db,color:#fff
    style BG fill:#9b59b6,color:#fff
    style CN fill:#e67e22,color:#fff
```

За готовность новых подов, отвод трафика и завершение старых отвечают разные механизмы.

- **readiness probe** — под не включается в `Service` (не получает трафик), пока не отрапортует о готовности; так клиенты не попадают на ещё не прогретый под.
- **graceful shutdown** — при остановке под дослуживает уже начатые запросы и только потом завершается (`terminationGracePeriodSeconds`); иначе активные соединения оборвутся.
- **connection draining** — балансировщик перестаёт слать новые запросы на выводимый под, но даёт завершиться текущим.
- **preStop hook** может дать балансировщику время обновить маршруты. Фиксированный `sleep` сам по себе не подтверждает, что обновились все потребители списка endpoints.

```yaml
# Фрагмент шаблона пода с увеличенным бюджетом
spec:
  terminationGracePeriodSeconds: 40
  containers:
    - name: myapp
      lifecycle:
        preStop:
          exec:
            command: ["sh", "-c", "sleep 5"]  # даём время на де-регистрацию
      readinessProbe:
        httpGet:
          path: /ready
          port: 8080
        initialDelaySeconds: 10
        periodSeconds: 5
        failureThreshold: 3
```

Для Spring Boot приложения — включить graceful shutdown:

```yaml
# application.yml
server:
  shutdown: graceful
spring:
  lifecycle:
    timeout-per-shutdown-phase: 30s
```

На шкале приложению остаётся 25 с после `SIGTERM`, а запросу нужно 28 с. При заданных условиях приложению хватило бы собственного таймаута, но бюджет пода истекает в t=30 с, за 3 с до расчётного завершения запроса. В исправленном примере у пода 40 с, из которых 5 с занимает hook. На одну фазу Spring Boot отводится до 30 с. Оставшиеся 5 с служат запасом в этой модели. Если приложение имеет другие фазы остановки, учитывайте их в общем бюджете. Отдельно измеряйте, когда прокси перестаёт отправлять новые запросы на выводимый под. [Kubernetes: завершение Pod](https://kubernetes.io/docs/concepts/workloads/pods/pod-lifecycle/#pod-termination) · [Kubernetes: PreStop](https://kubernetes.io/docs/concepts/containers/container-lifecycle-hooks/) · [Spring Boot 3.5: Graceful Shutdown](https://docs.spring.io/spring-boot/3.5/reference/web/graceful-shutdown.html).

## Q6. Что такое rollback и как его выполнить в Kubernetes?

```text
Deployment myapp сейчас использует RollingUpdate и не приостановлен (spec.paused: false). Текущая ревизия 4 содержит неудачный образ; шаблон пода ревизии 3 сохранён. База данных совместима с обоими образами. Нужно вернуть шаблон ревизии 3.
```

**Rollback** — это возврат приложения к предыдущей (или конкретно заданной) рабочей версии после неудачного деплоя. В Kubernetes для этого не нужно пересобирать или передеплоивать вручную: контроллер хранит историю ревизий `Deployment`, и откат — это переход на одну из них.

```bash
# Посмотреть историю ревизий
kubectl rollout history deployment/myapp

# Откат к предыдущей сохранённой ревизии без явного номера:
# kubectl rollout undo deployment/myapp

# В примере нужна конкретная ревизия 3
kubectl rollout undo deployment/myapp --to-revision=3

# Дождаться завершения
kubectl rollout status deployment/myapp
```

Сколько ревизий хранить, задаёт `revisionHistoryLimit` (по умолчанию 10). `rollout undo` восстанавливает шаблон пода. Контроллер применяет действующую стратегию Deployment. В этом примере замена постепенная, поскольку выбран `RollingUpdate`. При `Recreate` контроллер может сначала остановить старые поды и создать промежуток без доступных реплик.

Если Deployment приостановлен, сначала нужно возобновить его через `kubectl rollout resume deployment/myapp`. Контроллер может продолжить отложенное обновление, поэтому проверьте текущий шаблон и историю перед откатом. [Kubernetes: пауза и возобновление](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/#pausing-and-resuming-a-rollout-of-a-deployment).

**База данных сохраняет схему и данные после отката шаблона пода.** Если перед инцидентом вы выполнили миграцию схемы, то после `rollout undo` старая версия приложения встретит уже изменённую БД. Поэтому либо миграции делают обратно совместимыми (старая версия работает с новой схемой), либо заранее готовят отдельную проверенную процедуру восстановления данных и схемы. Команда `rollout undo` её не запускает.

**Практика:** `revisionHistoryLimit` держать достаточным (например, 10); образы предыдущих версий не удалять из registry до истечения политики хранения.

[Kubernetes: rollback и ревизии Deployment](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/#rolling-back-a-deployment).

## Q7. Что такое feature flags и как они связаны с деплоем?

```text
Один и тот же под обрабатывает два одинаковых запроса /checkout для одного пользователя. Обе ветки уже развёрнуты. Обработчик оценивает флаг через SDK при каждом запросе и по возвращённому значению выбирает ветку. SDK хранит актуальное локальное значение флага new-checkout: перед первым запросом false, перед вторым уже получил true. Образ и процесс между запросами не менялись.
```

**Feature flags** — это переключатели в коде или конфигурации, включающие и выключающие функциональность без нового деплоя. Их главная ценность для деплоя — они **разделяют деплой и релиз**: код можно вывести в прод с выключенной фичей (никто её не видит), а включить позже и независимо — одним щелчком флага. Это снижает риск: вы развёртываете код в спокойный момент, а «релизите» функцию контролируемо. И откат становится дешевле — вместо rollback всего деплоя достаточно выключить флаг.

В учебном примере Spring внедряет обёртку над SDK и два обработчика. SDK получает обновления от провайдера и возвращает текущее локальное значение для контекста запроса.

```java
@RestController
@RequiredArgsConstructor
public class CheckoutController {
    private final FeatureFlags featureFlags;
    private final NewCheckoutService newCheckoutService;
    private final LegacyCheckoutService legacyCheckoutService;

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestBody CheckoutRequest request) {
        if (featureFlags.enabled("new-checkout", request.userId())) {
            return newCheckoutService.process(request);
        }
        return legacyCheckoutService.process(request);
    }
}
```

Первый запрос проходит через старый обработчик, второй через новый. При `@Value` на обычном singleton поле заполняется при создании бина. Для варианта со Spring Cloud Config задайте `@RefreshScope` на нужном бине и доставляйте явное событие обновления; одно изменение значения в Config Server бин не пересоздаёт. [Spring Cloud: Refresh Scope](https://docs.spring.io/spring-cloud-commons/reference/spring-cloud-commons/application-context-services.html#refresh-scope).

**Типичный поток:** деплой новой версии с фичей за флагом (off) → smoke test → включение флага для части пользователей → мониторинг → полное включение либо откат флага. При инциденте флаг отключают, деплой при этом трогать не нужно.

**Инструменты:** `LaunchDarkly`, `Unleash`, `Spring Cloud Config`, кастомные флаги в БД или конфиге. Для аварийного отключения важна скорость распространения флага: измеряйте интервал от смены значения до применения на всех репликах. При потере связи результат зависит от политики SDK, например от использования последнего известного значения.

## Q8. Что такое A/B деплой и когда его использовать?

**A/B деплой** — это одновременная работа двух вариантов: часть пользователей получает версию A, часть — версию B, а решение принимают по сравнению бизнес-метрик (конверсия, ошибки, latency).

Canary проверяет безопасность выкатки по эксплуатационным метрикам. A/B проверяет продуктовую гипотезу по результатам двух групп. Для эксперимента на конверсию сначала определяют допустимую аудиторию, затем случайно назначают пользователей в A и B с сохранением назначения между запросами. Например, вычисляют бакет по хешу идентификатора пользователя и эксперимента. Если весь регион A получает версию A, а весь регион B получает версию B, разницу вариантов нельзя отделить от различий регионов. При необходимости распределяйте пользователей между вариантами внутри каждого региона. Реализуют это через feature flags или маршрутизацию по метке, которую ставит сервис назначения.

В существующей установке community Ingress NGINX доверенный прокси удаляет входящий `X-Experiment` и выставляет метку по сохранённому назначению. Основной Ingress для того же host и path ведёт в A, а дополнительное правило отправляет `variant-b` в B. Сопровождение community Ingress NGINX завершилось в марте 2026 года. [Kubernetes, статус Ingress NGINX](https://kubernetes.io/blog/2026/03/30/kubernetes-v1-36-sneak-peek/).

```yaml
apiVersion: networking.k8s.io/v1
kind: Ingress
metadata:
  name: myapp-canary
  annotations:
    nginx.ingress.kubernetes.io/canary: "true"
    nginx.ingress.kubernetes.io/canary-by-header: "X-Experiment"
    nginx.ingress.kubernetes.io/canary-by-header-value: "variant-b"
spec:
  ingressClassName: nginx
  rules:
    - host: myapp.example.com
      http:
        paths:
          - path: /
            pathType: Prefix
            backend:
              service:
                name: myapp-variant-b
                port:
                  number: 80
```

**Практика.** Фиксируйте экспозицию для A и B и связывайте исходы, включая отсутствие конверсии, с тем же назначением. Для обеих групп используйте одинаковое окно наблюдения и определение конверсии. Заранее задайте размер выборки и критерий решения, отдельно следите за ошибками и latency как ограничениями безопасности.

## Q9. (!) Как настроить readiness и liveness probe для безопасного деплоя?

```text
Spring Boot 3.5 с Actuator на порту 8080. Во время медленного старта порт ещё закрыт. После прогрева зависимость временно недоступна, и под должен выйти из балансировки без перезапуска. При зависании самого процесса контейнер нужно перезапустить. Какими проверками различить эти ситуации?
```

У трёх probe — три разные роли, и для безопасного деплоя важно их не путать:

- **`readinessProbe`** отвечает на вопрос «можно ли слать на под трафик». Пока проверка не проходит, соответствующий endpoint не готов для обычной маршрутизации Service. Это позволяет дождаться прогрева нового пода при сохранении доступных реплик.
- **`livenessProbe`** отвечает на вопрос «жив ли контейнер». Если probe стабильно падает (приложение зависло, дедлок), Kubernetes перезапускает контейнер.
- **`startupProbe`** прикрывает медленный старт: пока он не прошёл, readiness и liveness не запускаются, и приложение не убивают за то, что оно «слишком долго» поднимается.

Опасная ошибка — повесить liveness на тот же тяжёлый эндпоинт, что и readiness: при временной перегрузке БД liveness начнёт валиться и Kubernetes устроит каскад перезапусков вместо того, чтобы просто на время убрать под из ротации.

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: myapp
spec:
  selector:
    matchLabels:
      app: myapp
  template:
    metadata:
      labels:
        app: myapp
    spec:
      containers:
        - name: myapp
          image: registry.example.com/myapp:1.0.0
          ports:
            - containerPort: 8080
          env:
            - name: MANAGEMENT_ENDPOINT_HEALTH_PROBES_ENABLED
              value: "true"
            - name: MANAGEMENT_ENDPOINT_HEALTH_GROUP_READINESS_INCLUDE
              value: "readinessState,db"
          readinessProbe:
            httpGet:
              path: /actuator/health/readiness
              port: 8080
            initialDelaySeconds: 15
            periodSeconds: 5
            timeoutSeconds: 3
            failureThreshold: 3
            successThreshold: 1
          livenessProbe:
            httpGet:
              path: /actuator/health/liveness
              port: 8080
            initialDelaySeconds: 30
            periodSeconds: 10
            timeoutSeconds: 5
            failureThreshold: 3
          startupProbe:
            httpGet:
              path: /actuator/health/liveness
              port: 8080
            initialDelaySeconds: 5
            periodSeconds: 5
            failureThreshold: 30
```

В примере образ содержит Spring Boot 3.5 с Actuator и настроенной БД, индикатор которой доступен под именем `db`. Пробы доступны kubelet на основном HTTP-порту. В readiness явно включена зависимость, без которой этот под не может обслуживать запросы. По умолчанию Actuator не включает БД в readiness. Для startup используется группа liveness с локальным состоянием процесса. Пока startup не прошёл, kubelet не запускает остальные проверки. Период 5 с и порог 30 задают ориентир около 150 с на попытки старта. [Spring Boot 3.5, Actuator probes](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html#actuator.endpoints.kubernetes-probes).

## Q10. (!) Что такое deployment pipeline и какие этапы в него входят?

**Deployment pipeline** проводит изменение от коммита до продакшена через сборку и проверки. Принцип **build once, deploy many** означает, что CI один раз публикует образ, фиксирует digest и продвигает этот же digest через окружения. Тег с Git SHA или SemVer подходит как идентификатор образа, если реестр технически запрещает переназначать его. Сама схема именования такой защиты не даёт.

```mermaid
graph LR
    C[Коммит] --> B[Build]
    B --> UT[Unit Tests]
    UT --> DI[Docker Build]
    DI --> PR[Push Registry]
    PR --> DD[Deploy Dev]
    DD --> IT[Integration Tests]
    IT --> DS[Deploy Staging]
    DS --> E2E[E2E Tests]
    E2E --> AP{Approval}
    AP -->|"ОК"| DP[Deploy Prod]
    DP --> SM[Smoke Tests]
    SM --> MN[Мониторинг]
    MN -->|"ошибки"| RB[Rollback]
    
    style C fill:#2ecc71,color:#fff
    style AP fill:#e67e22,color:#fff
    style RB fill:#e74c3c,color:#fff
    style DP fill:#3498db,color:#fff
```

Окружение подставляет свои параметры, секреты и адреса хранилищ. Общий образ фиксирует состав поставки, а конфигурация и данные остаются самостоятельными входами. По принципу **fail fast** быстрые unit-тесты идут первыми, а дорогие E2E-проверки и ручной approval ближе к проду. Подробнее в [вопросах по CI/CD пайплайнам](pipeline-design-interview.md).

**Практика.** Запишите `registry.example.com/myapp@sha256:…` в манифесты staging и prod. Храните настройки окружения в своих ConfigMap и Secrets и отдельно учитывайте состояние данных при проверке и откате. После production-деплоя проверьте долю ошибок и latency. При деградации настройте алерт или автоматический откат через Flagger либо Argo Rollouts. [Kubernetes: имена образов, теги и digest](https://kubernetes.io/docs/concepts/containers/images/#image-names).

## Q11. Что такое immutable deployment и чем он лучше in-place update?

При **immutable deployment** новую версию выкатывают заменой экземпляров. При **in-place update** код или настройки обновляют на действующем экземпляре, например подменяют JAR и перезапускают процесс.

Digest позволяет воспроизвести содержимое образа. Ссылка по тегу даёт ту же гарантию, когда реестр запрещает переназначение тега. Согласованная замена экземпляров уменьшает дрейф от ручных правок. Состояние работающего сервиса также зависит от ConfigMap, Secrets, переменных окружения, томов и внешних данных. Например, два пода с одним digest и разными ConfigMap могут обращаться к разным БД.

| Характеристика | Immutable | In-place |
|---|---|---|
| Предсказуемость | Образ и конфигурацию можно закрепить отдельно | Результат зависит от предыдущего состояния экземпляра |
| Откат | Вернуть проверенный образ и совместимую конфигурацию | Восстановить изменённые файлы и настройки |
| Одинаковость инстансов | Один digest фиксирует содержимое образа | Локальные модификации могут расходиться |
| Скорость деплоя | Зависит от загрузки образа и запуска | Зависит от обновления файлов и перезапуска |
| Аудит | Digest можно связать со сборкой, конфигурацию с её ревизией | Нужен учёт изменений на каждом экземпляре |

В [Kubernetes](../devops/kubernetes-interview.md) обновление образа в шаблоне Deployment создаёт новые поды. `kubectl rollout undo` возвращает прежнюю ревизию шаблона, а содержимое ConfigMap, томов и БД управляется отдельно. Для воспроизводимого возврата закрепляйте версии конфигурации и проверяйте совместимость с текущими данными. [Kubernetes: образы](https://kubernetes.io/docs/concepts/containers/images/#image-names) · [Kubernetes: откат Deployment](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/#rolling-back-a-deployment).

## Q12. Как организовать деплой в несколько окружений (dev, staging, prod)?

Базовая идея — **один артефакт, разная конфигурация**: образ собирается один раз и проходит через окружения, а отличается между ними только конфигурация (URL БД, лимиты ресурсов, feature flags). Окружения образуют «лестницу» уверенности: чем ближе к проду, тем строже допуск. На практике это собирают так:

1. **Один pipeline с этапами по окружениям** — в dev катит автоматически, в staging после прохождения тестов, в prod после ручного approval.
2. **Промоушен одного и того же образа** по окружениям (а не пересборка под каждое).
3. **GitOps** — отдельные каталоги (overlays) под dev, staging, prod, где хранятся различия конфигурации.

**Структура Kustomize overlays для GitOps:**

```
manifests/
├── base/
│   ├── deployment.yaml
│   ├── service.yaml
│   └── kustomization.yaml
├── overlays/
│   ├── dev/
│   │   ├── kustomization.yaml
│   │   ├── configmap.yaml
│   │   └── replicas-patch.yaml
│   ├── staging/
│   │   ├── kustomization.yaml
│   │   └── configmap.yaml
│   └── prod/
│       ├── kustomization.yaml
│       └── hpa.yaml
```

```yaml
# overlays/prod/kustomization.yaml
apiVersion: kustomize.config.k8s.io/v1beta1
kind: Kustomization
resources:
  - ../../base
  - hpa.yaml
configMapGenerator:
  - name: myapp-config
    literals:
      - SPRING_PROFILES_ACTIVE=prod
      - LOG_LEVEL=WARN
images:
  - name: registry.example.com/myapp
    digest: sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa
```

**Практика.** Образ из base имеет имя `registry.example.com/myapp`. Один опубликованный digest переносят через dev, staging и prod. Production overlay добавляет свой HPA для Deployment `myapp` из base. Базовый Deployment ссылается на `myapp-config`, Kustomize подставит сгенерированное имя. В каждом окружении свои ConfigMap и Secrets. [Kustomize, базы и overlays](https://kubernetes.io/docs/tasks/manage-kubernetes-objects/kustomization/).

## Q13. Что такое database migration при деплое и как её выполнять?

```text
При Rolling Update v1 продолжает читать old_col, а v2 должна использовать new_col. Как провести изменение схемы, сохранив работу обеих версий в период перекрытия?
```

```mermaid
flowchart LR
    V1["v1 работает с old_col"] --- DB["Таблица: пока только old_col"]
    V2["v2 использует new_col"] --- DB
    V1 --- R["При Rolling Update версии пересекаются"]
    V2 --- R
```

Миграция БД — это изменение схемы или данных, которое сопровождает выход новой версии приложения; версионируют и применяют такие изменения инструментами `Flyway` или `Liquibase`.

Сложность в том, что при Rolling Update схема меняется, **пока старая и новая версии работают одновременно**. Значит, миграция не должна ломать ни одну из них. Отсюда главное правило — менять схему обратно совместимыми шагами, а не «одним махом».

**Безопасная последовательность при Rolling Update:**

```mermaid
sequenceDiagram
    participant CI as Пайплайн
    participant DB as База данных
    participant V1 as Приложение v1
    participant V2 as Приложение v2

    CI->>DB: Expand: добавить nullable new_col
    CI->>DB: Включить синхронизацию колонок при записи
    V1->>DB: Запись old_col, БД заполняет new_col в той же транзакции
    CI->>DB: Backfill из текущего old_col под блокировками строк
    CI->>DB: Сверить заполнение и эквивалентность колонок
    CI->>V2: Переключить чтение на new_col
    Note over V1,V2: В период перекрытия обе версии сохраняют совместимую запись
    Note over CI,DB: Дождаться ухода старых читателей и окончания окна возврата
    CI->>DB: Перевести запись на new_col через совместимый переход
    CI->>DB: Удалить old_col после ухода всех обращений к ней
```

**Подходы:**
1. **Backward-compatible миграции** — изменение схемы устроено так, что и старая, и новая версия приложения работают с ней; сначала применяют миграцию, потом катят код. Самый безопасный вариант.
2. **Миграция в момент деплоя** (на старте приложения) — проще, но рискованнее: при откате кода схема уже изменена, и нужны обратные миграции.

**Expand-contract.** Пока действует окно возврата, `old_col` остаётся источником значения при записи. В этом примере обе версии пишут в неё, а триггер БД вычисляет `new_col` при каждой вставке и изменении `old_col` в той же транзакции. Так покрываются и старые экземпляры v1. Backfill читает текущую версию каждой строки под блокировкой и применяет то же преобразование. Если v1 меняет 7 на 9 до backfill, заполняется 9. Если запись пришла после backfill, триггер тоже приводит обе колонки к 9.

Добавление колонки само по себе оставит прежнюю строку в состоянии `old_col=7, new_col=NULL`. Сверьте заполнение и эквивалентность до переключения чтения. Поддерживайте совместимую запись после переключения, пока могут оставаться старые читатели или понадобиться откат к v1. Для перехода без паузы записи в этом примере значения эквивалентны. Когда возврат к v1 больше не нужен, триггер временно принимает изменения из любой одной колонки и заполняет другую в той же транзакции. Это позволяет поочерёдно переключить писателей на `new_col` и соблюдать старые ограничения до их удаления. Когда все обращения к `old_col` исчезли, удалите её и триггер одной миграцией. [PostgreSQL 18: блокировки строк](https://www.postgresql.org/docs/18/explicit-locking.html#LOCKING-ROWS) · [PostgreSQL 18: поведение триггеров](https://www.postgresql.org/docs/18/trigger-definition.html).

**Рекомендация:** миграции писать идемпотентными (`IF NOT EXISTS`) и отдельно тестировать откат схемы, а не только накат.

## Q14. Что такое smoke test и когда его запускать при деплое?

```text
Деплой завершён. Smoke допускает пять попыток проверки /actuator/health и требует HTTP 200 от health и /api/v1/status. Health вернул 503 на всех пяти попытках. Независимая запись мониторинга показывает 200 от /api/v1/status.
```

**Smoke test** проверяет приложение сразу после выкатки. Быстро проверьте состояние процесса и один или два критичных запроса, чтобы заметить грубую поломку до продвижения. Результат получает pipeline или контроллер выкатки.

Название из инженерной практики: «включить устройство и посмотреть, не пошёл ли дым». Smoke test проверяет «работает ли вообще», а не «работает ли правильно во всех сценариях».

```bash
#!/usr/bin/env bash
set -eu

APP_URL="${1:?Укажите URL окружения}"
EXPECTED_BUILD_ID="${2:-}"
http_code() {
  curl --silent --show-error --connect-timeout 2 --max-time 3 \
    --output /dev/null --write-out '%{http_code}' "$APP_URL$1"
}

health_passed=false
for attempt in 1 2 3 4 5; do
  if code=$(http_code /actuator/health) && [ "$code" = 200 ]; then
    health_passed=true
    break
  fi
  if [ "$attempt" -lt 5 ]; then
    sleep 2
  fi
done

if [ "$health_passed" != true ]; then
  echo 'FAIL: /actuator/health did not return 200 after five attempts' >&2
  exit 1
fi

if [ -n "$EXPECTED_BUILD_ID" ]; then
  if ! response=$(curl --silent --show-error --connect-timeout 2 --max-time 3 \
      --write-out $'\n%{http_code}' "$APP_URL/api/v1/status") ||
      [ "${response##*$'\n'}" != 200 ]; then
    echo 'FAIL: /api/v1/status did not return 200' >&2
    exit 1
  fi
  if ! printf '%s\n' "${response%$'\n'*}" |
      jq -es --arg expected "$EXPECTED_BUILD_ID" \
        'length == 1 and (.[0].buildId == $expected)' >/dev/null; then
    echo 'FAIL: /api/v1/status did not identify the expected build' >&2
    exit 1
  fi
elif ! code=$(http_code /api/v1/status) || [ "$code" != 200 ]; then
  echo 'FAIL: /api/v1/status did not return 200' >&2
  exit 1
fi

echo 'All smoke tests passed'
```

После пяти ответов `503` проверка завершается с кодом 1. Дальнейшее действие задаёт pipeline: например, блокирует promotion и уведомляет дежурного. Автоматический откат применяют по отдельной политике с известной целью. [curl: таймауты и HTTP-статусы](https://curl.se/docs/manpage.html).

**Что проверять:** health endpoint (200) и один-два критичных для бизнеса API. Время выполнения — секунды, не минуты. Базовый запуск проверяет здоровье маршрута и статус API. Для продвижения передавайте вторым аргументом обязательный для выпуска ID сборки. В режиме с ID нужны Bash, curl и jq. Проверяются HTTP 200 и JSON с точным `buildId` в одном ответе `/api/v1/status`. Прикладной маршрут отдаёт ID из содержимого образа, без кэша на пути smoke. Такой прогон подтверждает конкретный ответ кандидата на проверяемом маршруте. Он не доказывает, что все запросы во всём окружении уже обслуживает этот образ, и не заменяет интеграционные тесты.

## Q15. Как обеспечить откат (rollback) при проблемах после деплоя?

Готовность к откату — это не одна команда, а несколько уровней защиты, выстроенных заранее. Чем больше из них на месте, тем быстрее и спокойнее проходит инцидент:

1. **Хранить предыдущие ревизии и образы** — без истории откатывать не к чему (Kubernetes rollout history, образы в registry).
2. **Автоматический rollback по [метрикам](../monitoring/metrics-tracing-interview.md)** (ошибки, latency) — `Argo Rollouts`, `Flagger` откатывают без участия человека, что критично для скорости реакции.
3. **Ручной rollback одной командой** (`kubectl rollout undo`) — на случай, когда автоматика порог не поймала.
4. **Feature flags** — самый дешёвый откат: выключить фичу, не трогая деплой.
5. **Документированная процедура и права на откат** без долгого согласования — иначе техническая возможность есть, а откатить в три ночи некому.

**Практика:** образы предыдущих версий не удалять из registry до истечения политики хранения; `revisionHistoryLimit` в `Deployment` держать достаточным (например, 10). `Flagger / Argo Rollouts` при Canary анализируют метрики (error rate, latency) из Prometheus; при превышении порога откатывают трафик на старую версию.

Команды: `kubectl rollout undo` — откат на предыдущую ревизию; `kubectl rollout undo --to-revision=3` — к конкретной ревизии; `kubectl rollout status` — дождаться завершения. После отката проверить readiness и smoke; при миграциях БД убедиться, что старая версия приложения совместима с текущей схемой.

## Q16. Что такое dark launch и когда его применять?

> [!quiz-input]
> ```text
> Сервис сначала вычисляет рекомендации legacy для реального запроса. При включённом флаге в выборку попадает 1% запросов. Для кандидата доступны отдельные два рабочих потока и очередь на 32 задачи. Executor принимает постановку через execute; когда оба потока заняты и очередь заполнена, AbortPolicy выбрасывает RejectedExecutionException. Входная запись неизменяема, кандидат работает на изолированных данных и может отвечать 200 мс или завершаться с ошибкой.
> Как подключить кандидата для dark launch? Как должен вести себя основной запрос при свободной очереди и при отказе постановки?
> ```

**Dark launch** — это выкатка новой функциональности, которая уже развёрнута и обрабатывает реальный трафик, но её результат пользователю не показывается (или показывается лишь частично). Близкий приём — **shadow traffic** (теневой трафик): копия боевых запросов зеркалируется на новую версию, но клиент всегда получает ответ от старой.

Dark launch позволяет измерить задержки и ошибки кандидата на реальных входах. Выделенный пул и изоляция данных снижают риск, но конкуренция за CPU, память или сеть всё ещё может повлиять на основной путь.

```mermaid
graph LR
    U[Пользователи] --> P[Proxy / Ingress]
    P -->|"основной запрос"| V1["v1 (production)"]
    P -.->|"shadow copy"| V2["v2 (dark launch)"]
    V1 -->|"ответ"| U
    V2 -->|"только логи и метрики"| M[Мониторинг]
    
    style V1 fill:#4a90d9,color:#fff
    style V2 fill:#95a5a6,color:#fff
    style M fill:#e74c3c,color:#fff
```

**Сценарий применения:** проверка нагрузки, ошибок и метрик новой версии без изменения пользовательского опыта — особенно когда переписан критичный путь (рекомендации, расчёт цены) и нужна уверенность под боевым трафиком. **Реализация:** feature flag «выполнить новый путь, но не показывать результат» либо зеркалирование запросов на уровне прокси (двойной вызов в коде или mirror в service mesh).

**Подводный камень:** теневой код всё равно ходит в БД и внешние сервисы. Если он пишет данные, отправляет письма или дёргает платёжный шлюз, такие побочные эффекты надо отключать — иначе «тень» начнёт менять реальное состояние.

```java
// Асинхронный запуск кандидата для части запросов
@Service
public class RecommendationService {

    private final LegacyRecommendationEngine legacy;
    private final NewRecommendationEngine newEngine;
    private final MeterRegistry meterRegistry;
    private final Executor shadowExecutor;

    public RecommendationService(LegacyRecommendationEngine legacy,
                                 NewRecommendationEngine newEngine,
                                 MeterRegistry meterRegistry,
                                 @Qualifier("shadowExecutor") Executor shadowExecutor) {
        this.legacy = legacy;
        this.newEngine = newEngine;
        this.meterRegistry = meterRegistry;
        this.shadowExecutor = shadowExecutor;
    }

    @Value("${feature.dark-launch-recommendations:false}")
    private boolean darkLaunchEnabled;

    public List<Product> getRecommendations(User user) {
        List<Product> result = legacy.recommend(user);

        if (darkLaunchEnabled && ThreadLocalRandom.current().nextInt(100) == 0) {
            try {
                shadowExecutor.execute(() -> {
                    Timer.Sample sample = Timer.start(meterRegistry);
                    try {
                        newEngine.recommend(user);
                    } catch (RuntimeException e) {
                        meterRegistry.counter("recommendations.dark_launch.errors").increment();
                    } finally {
                        sample.stop(meterRegistry.timer("recommendations.dark_launch"));
                    }
                });
            } catch (RejectedExecutionException e) {
                meterRegistry.counter("recommendations.dark_launch.rejected").increment();
            }
        }

        return result;
    }
}
```

После завершения legacy код передаёт выбранный вход пулу и возвращает уже вычисленные рекомендации. При свободном worker задача может начаться сразу в его потоке, а при занятых workers ждёт в очереди. Когда заняты оба потока и заполнена очередь, обработчик фиксирует отказ постановки и возвращает тот же результат legacy. Основной поток тратит время на выборку, постановку и учёт отказа, но не ждёт вычисления кандидата. `User` в этом примере неизменяемый. Кандидат работает с изолированной копией данных, отдельным пулом подключений и без боевых внешних эффектов. Выборка в 1% снижает нагрузку, а ошибки и отказы постановки измеряются отдельно.

```java
@Configuration(proxyBeanMethods = false)
class ShadowExecutorConfig {
    @Bean(destroyMethod = "shutdown")
    ExecutorService shadowExecutor() {
        return new ThreadPoolExecutor(2, 2, 0, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(32), new ThreadPoolExecutor.AbortPolicy());
    }
}
```

**Shadow traffic через Istio:**

```yaml
apiVersion: networking.istio.io/v1beta1
kind: VirtualService
metadata:
  name: myapp
spec:
  hosts:
    - myapp.example.com
  http:
    - route:
        - destination:
            host: myapp-v1
      mirror:
        host: myapp-v2
      mirrorPercentage:
        value: 1.0
```

## Q17. Как деплой связан с версионированием артефактов (semantic versioning)?

**Semantic versioning** (`MAJOR.MINOR.PATCH`) присваивает артефакту (образу, jar) осмысленную версию, по которой можно понять характер изменений. `MAJOR` повышают при несовместимых изменениях, `MINOR` при обратно совместимом расширении, `PATCH` при исправлениях. В деплое SemVer помогает объяснить совместимость и найти релиз. Фактическое содержимое образа фиксирует digest. Он делает раскатку воспроизводимой, даже если человекочитаемый тег переназначили.

**Практика.** Используйте digest в `image` и храните SemVer и commit в метаданных шаблона пода. Для отката выбирайте сохранённый digest рабочей версии. [Kubernetes, теги и digest](https://kubernetes.io/docs/concepts/containers/images/#image-names).

```yaml
# Пример с версией в аннотациях
apiVersion: apps/v1
kind: Deployment
metadata:
  name: myapp
  annotations:
    app.kubernetes.io/version: "1.2.3"
    deploy.source/commit: "abc1234"
spec:
  selector:
    matchLabels:
      app: myapp
  template:
    metadata:
      labels:
        app: myapp
        app.kubernetes.io/version: "1.2.3"
      annotations:
        deploy.source/commit: "abc1234"
    spec:
      containers:
        - name: myapp
          image: registry.example.com/myapp@sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa
```

## Q18. Что такое deployment approval и когда его требовать?

**Deployment approval** — это ручное (или управляемое правилами) подтверждение перехода к следующему этапу пайплайна, чаще всего перед деплоем в prod. Это сознательный «человеческий gate» в автоматизированном процессе: его ставят, когда политика компании или регуляторика требуют, чтобы выкатку в продакшен явно одобрил уполномоченный человек.

**Где настраивается:** в `GitLab` — protected environments с required approvals; в `GitHub Actions` — environment с reviewers; в `Jenkins` — `input` step.

**Компромисс.** Approval повышает контроль, но замедляет доставку. При высокой частоте деплоев (несколько раз в день) ручное подтверждение на *каждый* выкат превращается в узкое место и бьёт по DORA-метрикам. Поэтому approval сужают до по-настоящему рискованных изменений (схема БД, инфраструктура), а остальное катят автоматически — но с жёсткими проверками в [pipeline](pipeline-design-interview.md) и автоматическим откатом по метрикам, который заменяет ручной контроль.

## Q19. Как деплоить приложение с зависимостями от внешних сервисов?

> [!quiz-input]
> ```text
> Клиент и сервис-провайдер выкатываются независимо. Часть запросов ещё попадает на v1, где обязателен old_field. Сервер v2 принимает old_field и new_field. В новой сборке клиента есть поддержка new_field. В одном прогоне новый клиент попадает на v1, в другом зависимость отвечает дольше дедлайна запроса.
> Что нужно проверить до выкладки и как ограничить последствия отказа зависимости?
> ```

Корень проблемы: в распределённой системе вы не деплоите всё одновременно, поэтому в момент выкатки сервисы временно оказываются на *разных* версиях. Значит, релиз должен быть безопасен при любой комбинации версий, которая может встретиться. Отсюда подходы:

1. **Контракты и совместимость API** — новая версия обязана работать со старыми версиями зависимостей (backward compatibility), чтобы рассинхрон во время выкатки не ломал систему.
2. **Feature flags или Canary** — включать вызовы нового сервиса постепенно, а не разом.
3. **Версионирование API зависимостей** — деплоить в порядке совместимости.
4. **Интеграционные тесты в pipeline** — на моках или тестовых инстансах зависимостей, чтобы поймать несовместимость до прода.

**Практика:** contract testing (`Pact`) проверяет совместимость *до* деплоя — потребитель и провайдер согласуют контракт, и pipeline падает, если новая версия его нарушает. При breaking change порядок строгий: сначала провайдер с поддержкой обеих версий API, потом потребители.

В примере новый клиент можно выложить первым, если он продолжает посылать запрос с `old_field` на общий маршрут. Этот запрос принимают v1 и v2. Переход на запрос только с `new_field` выполняйте после вывода v1 с этого маршрута либо направляйте его на подтверждённо совместимый маршрут. Свободный порядок выкладки требует, чтобы обе версии клиента работали с каждым сервером, на который могут попасть. При несовместимом изменении сначала расширьте контракт провайдера, затем переключите потребителей и после этого удалите прежний контракт.

В contract tests отдельно проверьте новый клиент с v1 и старый клиент с v2. На вызов зависимости выделяйте время из оставшегося дедлайна основного запроса. Для безопасных повторов ограничьте число попыток и общий бюджет. Повтор того же несовместимого запроса не исправляет контракт.

## Q20. Что такое blue-green для баз данных и в чём сложность?

**Blue-Green для БД** — это перенос идеи двух окружений на базу данных: поднимают вторую БД (green), применяют к ней миграции, а затем переключают на неё приложение. Звучит так же просто, как Blue-Green для stateless-сервисов, но **на деле гораздо сложнее, потому что у БД есть состояние, которое непрерывно меняется**.

Откуда сложность:

- **Синхронизация данных** — пока приложение пишет в blue, green должна получать те же изменения, иначе после переключения часть данных потеряется.
- **Миграции схемы на green** должны быть совместимы с потоком репликации из blue.
- **Переключение соединений** без потери незавершённых транзакций.
- **Откат не симметричен переключению вперёд:** если на green уже успели записать, простым возвратом на blue эти данные не вернуть — нужен обратный перенос.

```mermaid
graph TD
    APP["Приложение"] --> PX["DB Proxy / PgBouncer"]
    PX -->|"активна"| BDB["Blue DB (v1 schema)"]
    PX -.->|"реплика + миграция"| GDB["Green DB (v2 schema)"]
    BDB -->|"логическая репликация"| GDB
    
    style BDB fill:#4a90d9,color:#fff
    style GDB fill:#7bc67e,color:#fff
    style PX fill:#f5a623,color:#fff
```

Для PostgreSQL 18 подготовьте схему green и завершите начальное копирование. Пока blue принимает записи, green применяет изменения через логическую репликацию. В момент переключения:

1. Оградите запись на blue, включая фоновые задачи и старые соединения. Дождитесь коммита или отката уже открытых пишущих транзакций.
2. Зафиксируйте конечную позицию после их завершения. Убедитесь, что green **применила** изменения до этой границы. Например, проведите контрольную запись в реплицируемой таблице через отдельное соединение после ограждения всех прикладных писателей и дождитесь её видимости для чтения на green в той же подписке.
3. Перед первой записью на green синхронизируйте sequence. Логическая репликация переносит значения в строках, но не состояние последовательностей. Значение для следующего вызова должно исключать коллизию с уже выданными ID.
4. Переключите пул на green, закройте старые подключения и только после проверки маршрута откройте запись. После появления новых записей на green возврат требует переноса этих изменений или отдельного восстановления.

Репликация сокращает паузу в записи до финальной синхронизации и переключения. [PostgreSQL 18, ограничения логической репликации](https://www.postgresql.org/docs/18/logical-replication-restrictions.html).

## Q21. Как настроить постепенный Canary в Kubernetes (Istio, Flagger)?

```text
Istio управляет долями запросов stable/canary. Flagger запускает pre-rollout smoke до увеличения доли canary. Проверка должна считать HTTP 500 ошибкой даже при успешном TCP-соединении. Кто выполняет проверку и кто решает, можно ли увеличивать долю?
```

**Istio** распределяет трафик по весам из `VirtualService`. **Flagger** меняет веса при продвижении кандидата. Контроллер создаёт `myapp-primary` для стабильной версии. После изменения исходного target `myapp` он становится кандидатом на время анализа. Flagger проверяет вебхуки и метрики, увеличивает вес кандидата и при исчерпании бюджета ошибок возвращает трафик на primary. [Flagger, роли target и primary](https://docs.flagger.app/usage/how-it-works).

Для примера Flagger и интеграция с Istio уже установлены. Load tester установлен в `flagger-system`, а canary Service находится в `production`.

**Настройка Flagger:**

```yaml
apiVersion: flagger.app/v1beta1
kind: Canary
metadata:
  name: myapp
  namespace: production
spec:
  targetRef:
    apiVersion: apps/v1
    kind: Deployment
    name: myapp
  service:
    port: 80
    targetPort: 8080
  analysis:
    interval: 30s           # интервал проверки метрик
    threshold: 5             # макс неудачных проверок до отката
    maxWeight: 50            # макс % трафика на canary
    stepWeight: 10           # шаг увеличения (10% → 20% → ... → 50%)
    metrics:
      - name: request-success-rate
        thresholdRange:
          min: 99            # минимум 99% успешных запросов
        interval: 1m
      - name: request-duration
        thresholdRange:
          max: 500           # макс latency p99 = 500ms
        interval: 1m
    webhooks:
      - name: smoke-test
        type: pre-rollout
        url: http://flagger-loadtester.flagger-system/
        metadata:
          cmd: "curl --fail --silent --show-error --max-time 5 http://myapp-canary.production/health"
```

**Практика:** шаги (10% → 20% → 50% → 100%) и интервалы между шагами; пороги (допустимый рост error rate, p99). При превышении порога Flagger откатывает трафик на старую версию автоматически.

При HTTP `500` команда завершается с ненулевым кодом. Load tester возвращает ошибку вебхука Flagger. Flagger задерживает продвижение и учитывает сбой по своей политике анализа, а Istio применяет веса маршрута. [Flagger: pre-rollout webhooks](https://docs.flagger.app/usage/webhooks) · [curl: --fail](https://curl.se/docs/manpage.html#-f).

## Q22. Что такое deployment slots (Azure) и аналог в Kubernetes?

**Deployment slots** в Azure App Service — это отдельные слоты приложения (например, staging и production), между которыми можно сделать **swap** — мгновенно поменять их местами. По сути это управляемый Blue-Green «из коробки»: новую версию выкатывают и прогревают в staging-слоте, а затем одной операцией swap делают его продакшеном.

В Kubernetes прямого аналога нет, но идея воспроизводится через Blue-Green: два `Deployment` и переключение `Service` (через selector) либо трафика через `Ingress` / Istio. То есть «swap» в Kubernetes — это смена того, на какие поды указывает `Service`.

**Практика:** в Kubernetes два `Deployment` — `myapp-staging` и `myapp-prod`; один `Service` с selector по label `version: prod`. Для «swap» меняют selector на `version: staging` (теперь трафик идёт на staging-поды).

## Q23. Как обеспечить консистентность конфигурации при деплое?

Враг консистентности — конфигурация, размазанная по местам и правленная вручную: со временем окружения расходятся, и поведение становится непредсказуемым. Лекарство — **единый источник правды на каждое окружение и никакого ручного копирования.** Подходы:

1. **Конфигурация в репозитории** (GitOps) или в едином хранилище (`ConfigMap`, `Vault`, `Spring Cloud Config`) — один источник вместо разрозненных файлов.
2. **Один набор конфигов на окружение**, а не копипаст между серверами.
3. **Секреты вне кода и образа** — инжектируются при старте (`Kubernetes Secrets`, `Vault`); это и безопасность, и тот же принцип единого источника.
4. **Проверка конфигурации в pipeline** — валидация до выката, чтобы битый конфиг не доехал до прода.

```yaml
# Sealed Secrets для безопасного хранения секретов в Git
apiVersion: bitnami.com/v1alpha1
kind: SealedSecret
metadata:
  name: myapp-secrets
  namespace: production
spec:
  encryptedData:
    DB_PASSWORD: AgBy3i4OJSWK+PiTySYZZA9...  # зашифровано публичным ключом
    API_KEY: AgCtr84KLQWP+QiSzZRRA7...
```

**Практика:** в GitOps (Argo CD, Flux) конфигурация хранится в [Git](../devops/git-interview.md); смена коммита триггерит синхронизацию. Один источник правды на окружение (каталог `overlays/prod/`) устраняет расхождения.

## Q24. (!) Что такое deployment strategies в GitOps (Argo CD, Flux)?

В GitOps желаемое состояние кластера целиком описано в Git, а инструмент (Argo CD, Flux) непрерывно подтягивает кластер к этому описанию. Принципиально важно: **GitOps — это не ещё одна стратегия деплоя, а способ доставки**. Сами стратегии (Rolling, Blue-Green, Canary) остаются прежними, меняется лишь то, *как* они запускаются — не командой `kubectl apply` от человека или CI, а коммитом в Git, который контроллер применяет сам.

Из этого вытекает ключевое свойство: раз источник правды — Git, то **деплой = коммит, а откат = `git revert`**, и вся история изменений кластера лежит в репозитории.

```mermaid
graph LR
    DEV[Разработчик] -->|"push"| GIT[Git Repo]
    GIT -->|"sync"| ARGO[Argo CD]
    ARGO -->|"apply"| K8S[Kubernetes Cluster]
    K8S -->|"status"| ARGO
    ARGO -->|"diff / status"| GIT
    
    style GIT fill:#f5a623,color:#fff
    style ARGO fill:#e74c3c,color:#fff
    style K8S fill:#3498db,color:#fff
```

**Argo CD Application:**

```yaml
apiVersion: argoproj.io/v1alpha1
kind: Application
metadata:
  name: myapp-prod
  namespace: argocd
spec:
  project: default
  source:
    repoURL: https://gitlab.example.com/team/manifests.git
    targetRevision: main
    path: overlays/prod
  destination:
    server: https://kubernetes.default.svc
    namespace: production
  ignoreDifferences:
    - group: networking.istio.io
      kind: VirtualService
      name: myapp-vsvc
      namespace: production
      jqPathExpressions:
        - '.spec.http[] | select(.name == "primary") | .route[].weight'
  syncPolicy:
    automated:
      prune: true
      selfHeal: true
    syncOptions:
      - CreateNamespace=true
      - RespectIgnoreDifferences=true
```

В примере для маршрута `primary` из Q31 Git задаёт начальные веса 100/0, а Argo Rollouts управляет ими после создания VirtualService. Если оба контроллера применяют свои веса, Argo CD с `selfHeal` может вернуть 100/0 во время измерения на 90/10. `ignoreDifferences` исключает веса этого маршрута из сравнения, а `RespectIgnoreDifferences=true` сохраняет текущие веса при следующем sync существующего ресурса. Остальные поля остаются под управлением Git. При первом создании применяется манифест из Git. [Argo Rollouts, Istio и GitOps](https://argo-rollouts.readthedocs.io/en/stable/features/traffic-management/istio/#integrating-with-gitops) · [Argo CD, RespectIgnoreDifferences](https://argo-cd.readthedocs.io/en/stable/user-guide/sync-options/#respect-ignore-differences-configs).

Для Canary / Blue-Green используют `Argo Rollouts` — отдельный CRD `Rollout` вместо `Deployment`; в Git хранят `Rollout` с шагами Canary. Flux использует `Kustomization` с указанием на репо и путь; при изменении образа в репо Flux обновляет `Deployment`.

## Q25. Как мониторить успешность деплоя и когда считать деплой неудачным?

Ключевая мысль: «деплой прошёл» не значит «деплой успешен». Под завёлся и smoke зелёный — это только старт; реальный критерий успеха — **поведение под боевым трафиком относительно того, что было до выката**. Поэтому смотрят на error rate, latency (p50, p99) и throughput и сравнивают их с периодом до деплоя или с baseline. Деплой признают неудачным, когда:

- упал smoke test;
- в окне наблюдения после деплоя (5–15 минут) превышен порог по ошибкам или latency;
- поступил ручной репорт об инциденте.

Инструменты: [Prometheus + Grafana](../monitoring/observability-interview.md), Datadog, Argo Rollouts / Flagger с автоматическим rollback. Дополнительно: [трассировка запросов](../monitoring/metrics-tracing-interview.md) (`Jaeger`, `Zipkin`) — сравнить latency до и после; логи ошибок — новые стектрейсы после деплоя.

В pipeline — этап «мониторинг после деплоя» (5-10 минут) с автоматическим откатом при нарушении условий. Окно наблюдения задают по опыту; слишком короткое может пропустить постепенную деградацию, слишком длинное — задержать откат.

## Q26. Что такое deployment window и как планировать деплой в production?

**Deployment window** — это заранее согласованное временное окно (например, ночь или выходные), в которое разрешён деплой в production. Логика проста: если выкатка несёт риск простоя, её планируют на время минимальной нагрузки, чтобы при инциденте задеть как можно меньше пользователей.

**Планирование сводится к подготовке к худшему сценарию:** выбрать окно по графику нагрузки и доступности дежурных; уведомить стейкхолдеров; заранее иметь готовый rollback-план; при необходимости автоматизировать выкат внутри окна.

Стоит понимать: deployment window — это **признак того, что деплой ещё рискован**. Команды, инвестировавшие в zero-downtime, Canary и автооткат, стремятся избавиться от окон вовсе — перейти на continuous deployment, где безопасный выкат возможен в любое время, потому что риск снят технически, а не календарём.

**Практика:** зафиксировать окно в runbook (например, «вторник/четверг 02:00-04:00 UTC»); перед окном — чек-лист (образ собран, тесты зелёные, rollback-план готов). При CD без окон — деплой в любое время с Canary + [Prometheus](../monitoring/metrics-tracing-interview.md).

## Q27. Как организовать деплой с нулевым даунтаймом для stateful приложений?

```text
У клиента есть действующая HTTP-сессия, созданная на pod A. Во время RollingUpdate pod A завершается. Следующий запрос с тем же cookie попадает на pod B новой версии. Требование: пользователь остаётся в той же сессии, а активный запрос на pod A успевает завершиться.
```

При удалении пода пропадают его локальные HTTP-сессии. Для веб-слоя подходит Rolling Update с общим хранилищем сессий. В примере обе версии используют одинаковый Redis, namespace сессий, cookie и совместимое представление данных сессии.

1. **Вынести состояние во внешнее хранилище** (`Redis`, БД) — после этого потеря пода не означает потерю данных, и поды становятся взаимозаменяемыми.
2. **Graceful shutdown** — под перестаёт принимать новый трафик и дослуживает текущие запросы перед остановкой, чтобы не оборвать активные операции.
3. **Rolling Update с достаточным числом реплик и readiness probe** — чтобы во время выкатки оставалась рабочая ёмкость.

```yaml
# Образ Spring Boot 3.5 включает spring-session-data-redis и spring-boot-starter-data-redis
apiVersion: apps/v1
kind: Deployment
metadata:
  name: myapp
spec:
  replicas: 3
  strategy:
    type: RollingUpdate
    rollingUpdate:
      maxSurge: 1
      maxUnavailable: 0
  selector:
    matchLabels:
      app: myapp
  template:
    metadata:
      labels:
        app: myapp
    spec:
      terminationGracePeriodSeconds: 60
      containers:
        - name: myapp
          image: registry.example.com/myapp:1.0.0
          env:
            - name: SPRING_DATA_REDIS_HOST
              value: redis
            - name: SERVER_SHUTDOWN
              value: graceful
            - name: SPRING_LIFECYCLE_TIMEOUT_PER_SHUTDOWN_PHASE
              value: 30s
          readinessProbe:
            httpGet:
              path: /actuator/health/readiness
              port: 8080
```

В namespace уже есть Service `redis`. Образ также включает Actuator и публикует readiness на указанном пути. Pod B загружает действующую сессию из Redis по ID из cookie. При завершении kubelet доставляет `SIGTERM` процессу приложения, который должен получать сигналы напрямую или через корректный entrypoint. Spring Boot дослуживает активные запросы в пределах настроенной фазы, а общий бюджет пода остаётся отдельной границей. [Kubernetes Deployment API](https://kubernetes.io/docs/reference/kubernetes-api/apps/deployment-v1/) · [Spring Boot 3.5: Spring Session](https://docs.spring.io/spring-boot/3.5/reference/web/spring-session.html) · [Spring Boot 3.5: Graceful Shutdown](https://docs.spring.io/spring-boot/3.5/reference/web/graceful-shutdown.html).

При **leader election** уходящий экземпляр перестаёт работать лидером и освобождает лидерство согласно протоколу приложения. Для **Kafka consumer group** при `SIGTERM` отключите выдачу новых записей обработчикам, например через `pause` назначенных партиций. С отключённым auto commit дождитесь обработки в пределах бюджета остановки и поддерживайте `poll` на потоке consumer, чтобы соблюдать интервал опроса. Если в это время назначились новые партиции, обработку для них тоже не начинайте. Пока партиция ещё принадлежит этому consumer, сохраните через `commitSync` позицию следующей записи после непрерывно обработанного префикса. Затем вызовите `close`.

Например, если для партиции обработано всё по offset 41 включительно, а 42 ещё в работе, сохраните 42. При потере партиции или ошибке commit новый владелец начнёт с последней сохранённой позиции. Авария между внешним эффектом записи 41 и успешным commit может привести к повтору эффекта. Обработчику с внешней записью нужен идемпотентный эффект, например уникальный ID события в той же транзакции, что и изменение данных. [Kafka 3.9: KafkaConsumer и ручной commit](https://kafka.apache.org/39/javadoc/org/apache/kafka/clients/consumer/KafkaConsumer.html) · [Kafka 3.9: CommitFailedException](https://kafka.apache.org/39/javadoc/org/apache/kafka/clients/consumer/CommitFailedException.html).

## Q28. Что такое backward/forward compatibility при деплое API?

```text
При независимой выкладке общий маршрут ведёт на v1 и v2. Текущий запрос клиента содержит old_field. Сервер v1 требует old_field и игнорирует неизвестные поля. Сервер v2 может принять оба формата. Новая сборка клиента уже умеет сформировать запрос только с new_field, переключение формата ещё не включено. Как выкатить изменение и когда убрать поддержку old_field?
```

```mermaid
flowchart LR
    C1["Клиент v1 использует поле old_field"] --- API["Один API, версии обновляются независимо"]
    C2["Клиент v2 подготовил new_field, переключение формата ещё выключено"] --- API
    API --- S1["Часть запросов обслуживает v1, где обязателен old_field"]
    API --- S2["Сервер v2 рядом, принимает оба формата"]
```

Эти два свойства описывают, выдержит ли API рассинхрон версий, который неизбежен во время деплоя (клиенты и серверы обновляются не одновременно):

- **Backward compatibility** — новая версия сервера понимает запросы старых клиентов: новые поля делают опциональными, старые не удаляют сразу. То есть «новый код дружит со старыми запросами».
- **Forward compatibility** — старый сервер не падает на неизвестных полях, а игнорирует лишнее. То есть «старый код переживает запросы из будущего».

Почему это важно для деплоя: при Rolling Update в один момент в проде есть и старая, и новая версия, и трафик ходит между ними в обе стороны. Совместимость в обе стороны — это то, что позволяет выкатывать сервисы по очереди, не координируя «big bang».

Оставьте `{"old_field":7}` на смешанном маршруте. Вариант `{"new_field":7}` не проходит валидацию на v1, даже если тот игнорирует незнакомое поле. Развёртывание клиента с поддержкой нового формата можно провести отдельно от переключения. Запрос только с `new_field` отправляйте после удаления v1 с общего маршрута или по отдельному маршруту, который гарантирует совместимость. Перед удалением `old_field` проверьте, что по старому формату больше нет вызовов и его не вернёт согласованный откат клиента.

```mermaid
sequenceDiagram
    participant T1 as Этап 1
    participant T2 as Этап 2
    participant T3 as Этап 3
    
    Note over T1: Деплой сервера v2<br/>(поддержка v1 + v2 контракта)
    Note over T2: Клиенты готовы, пока шлют old_field<br/>После вывода v1 с маршрута включают new_field
    Note over T3: После ухода старых запросов<br/>Удаление старого формата
```

Нарушение совместимости требует версионирования API или координации «big bang» деплоя. Contract testing (`Pact`) проверяет совместимость до деплоя.

## Q29. Как деплой связан с feature toggles и экспериментированием?

**Feature toggles** позволяют управлять доступностью функции без нового деплоя. Код можно выкатить с выключенным флагом, а затем открыть новую ветку для части пользователей. Возврат к старой ветке вступает в силу после обновления конфигурации флага в SDK.

В исходном контроллере найдите событие, которое пишется до вызова обработчика, и проследите, что произойдёт при исключении из `process`.

```java
// Интеграция с Unleash (open-source feature toggle)
@Component
@RequiredArgsConstructor
public class FeatureToggleService {

    private final Unleash unleash;

    public boolean isEnabled(String featureName) {
        return unleash.isEnabled(featureName);
    }

    public boolean isEnabled(String featureName, UnleashContext context) {
        return unleash.isEnabled(featureName, context);
    }
}

// Использование в контроллере
@PostMapping("/checkout")
public ResponseEntity<?> checkout(@RequestBody CheckoutRequest request,
                                  @AuthenticationPrincipal AccountPrincipal principal) {
    UnleashContext context = UnleashContext.builder()
        .userId(principal.accountId())
        .build();

    boolean variantB = featureToggleService.isEnabled("new-checkout", context);
    experimentMetrics.recordExposure("new-checkout", principal.accountId(), variantB ? "B" : "A");
    if (variantB) {
        return newCheckoutService.process(request);
    }
    return legacyCheckoutService.process(request);
}
```

Если `process` бросит исключение до выдачи, вызов `recordExposure` уже записан. В исправленном контроллере это событие называется назначением. Сервис оценки флага остаётся тем же.

```java
@PostMapping("/checkout")
public ResponseEntity<?> checkout(@RequestBody CheckoutRequest request,
                                  @AuthenticationPrincipal AccountPrincipal principal) {
    String accountId = principal.accountId();
    UnleashContext context = UnleashContext.builder().userId(accountId).build();
    boolean variantB = featureToggleService.isEnabled("new-checkout", context);
    experimentMetrics.recordAssignment("new-checkout", accountId, variantB ? "B" : "A");

    if (variantB) {
        return newCheckoutService.process(request);
    }
    return legacyCheckoutService.process(request);
}
```

Эндпоинт доступен авторизованным аккаунтам допустимой аудитории. В фиксированном эксперименте вариант назначается по стабильному ID аккаунта из контекста аутентификации. Для метрики показа клиент отдельно отправляет `checkout_shown` после фактического отображения варианта. Событие связывают с назначением по ID эксперимента и аккаунта. Возврат `ResponseEntity` сам по себе подтверждает только работу контроллера, поскольку клиент ещё может не получить или не отобразить результат.

Для конверсии **по назначению** знаменатель каждой ветки включает все уникальные назначенные аккаунты с полным окном наблюдения. Аккаунт с ранней ошибкой остаётся в этой группе. Числитель включает аккаунты из той же группы с подтверждённым успешным checkout в окне. Для метрики **по показу** знаменатель включает аккаунты с подтверждённым показом в этой ветке, а числитель учитывает их успешные checkout после показа в заданном окне. Повторы показов одного аккаунта дедуплицируют. Если у ветки нет наблюдений для выбранного знаменателя, конверсия не определена. При инциденте флаг можно выключить, когда SDK получит обновление. [Unleash: stickiness](https://docs.getunleash.io/concepts/stickiness).

## Q30. Как обеспечить идемпотентность и повторяемость деплоя?

```text
Два запуска используют один Helm-чарт и один digest образа. Первый установил релиз, второй повторяет ту же команду с теми же values. Какие условия нужны, чтобы итоговые ресурсы сошлись к одному состоянию, и что может повториться при втором запуске?
```

Повторяемость деплоя означает, что при одинаковых входах получаем одинаковое желаемое состояние. Декларативный инструмент приводит ресурсы к этому состоянию. Чтобы повторный запуск был безопасен, закрепите версию чарта, его зависимости, values и digest образа. Рендер должен выдавать одни и те же манифесты для этих входов.

- `kubectl apply` сводит заявленные поля ресурсов к манифесту. Учитывайте изменения со стороны других контроллеров.
- Terraform сверяет конфигурацию с состоянием и удалёнными ресурсами. Изменения входов, провайдеров или инфраструктуры могут изменить план.
- `helm upgrade --install` устанавливает отсутствующий релиз и обновляет существующий. Даже если манифест совпал, успешный upgrade создаёт новую ревизию Helm.
- Миграции БД и hooks требуют собственных правил безопасного повтора. Например, журнал миграций учитывает выполненные версии, а внешняя операция использует постоянный идентификатор для дедупликации.

```bash
helm upgrade --install myapp ./charts/myapp \
  --namespace production \
  --set-string image.digest=sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa \
  --wait --timeout 5m
```

Например, `randAlphaNum` в аннотации шаблона пода меняет манифест при повторном рендере с теми же values и запускает ещё один rollout. Hook upgrade может повторить внешний эффект даже при одинаковом шаблоне пода. Сравнивайте рендеры и проверяйте повтор после частичного сбоя отдельно. [Helm, генерация случайных строк](https://helm.sh/docs/chart_template_guide/function_list/#randalphanum-randalpha-randnumeric-and-randascii).

## Q31. (!) Как настроить Canary-деплой через Argo Rollouts?

```text
Цель: 10%, затем 30% и 60% трафика на canary. Перед каждым переходом с 10% и 30% нужно проверить success rate именно myapp-canary через один AnalysisTemplate с обязательным аргументом service-name. Пустая выборка считается провалом проверки; повышать долю без измерения нельзя.
```

```mermaid
flowchart LR
    W10["Текущий вес: 10%"] --- W30["Планируемый вес: 30%"] --- W60["Планируемый вес: 60%"]
    Metric["Порог success rate: 99%"] --- W10
    Metric --- W30
```

**Argo Rollouts** — это Kubernetes-контроллер для прогрессивного деплоя. Идея в том, что встроенный `Deployment` умеет только Rolling Update и Recreate, а полноценные Canary и Blue-Green с автоматическим анализом метрик в нём не выразить. Argo Rollouts решает это, заменяя `Deployment` на свой CRD `Rollout`: в нём прямо в манифесте описываются шаги выкатки (`setWeight`, `pause`, `analysis`), а контроллер сам ведёт версию по этим шагам, сверяясь с метриками из Prometheus.

```yaml
apiVersion: argoproj.io/v1alpha1
kind: Rollout
metadata:
  name: myapp
  namespace: production
spec:
  replicas: 5
  revisionHistoryLimit: 3
  selector:
    matchLabels:
      app: myapp
  template:
    metadata:
      labels:
        app: myapp
    spec:
      containers:
        - name: myapp
          image: registry.example.com/myapp:1.2.0
          ports:
            - containerPort: 8080
          readinessProbe:
            httpGet:
              path: /actuator/health/readiness
              port: 8080
            initialDelaySeconds: 10
            periodSeconds: 5
  strategy:
    canary:
      canaryService: myapp-canary    # Service для canary-подов
      stableService: myapp-stable    # Service для stable-подов
      trafficRouting:
        istio:
          virtualServices:
            - name: myapp-vsvc
              routes:
                - primary
      steps:
        - setWeight: 10              # 10% трафика на canary
        - pause: { duration: 2m }    # ждём 2 минуты
        - analysis:                   # анализ метрик
            templates:
              - templateName: canary-success-rate
            args:
              - name: service-name
                value: myapp-canary
        - setWeight: 30
        - pause: { duration: 2m }
        - analysis:
            templates:
              - templateName: canary-success-rate
            args:
              - name: service-name
                value: myapp-canary
        - setWeight: 60
        - pause: { duration: 5m }
        - analysis:
            templates:
              - templateName: canary-success-rate
            args:
              - name: service-name
                value: myapp-canary
        - setWeight: 100              # полное переключение
---
# AnalysisTemplate для метрик Prometheus
apiVersion: argoproj.io/v1alpha1
kind: AnalysisTemplate
metadata:
  name: canary-success-rate
  namespace: production
spec:
  args:
    - name: service-name
  metrics:
    - name: success-rate
      interval: 30s
      count: 3
      successCondition: len(result) > 0 && result[0] >= 0.99
      failureCondition: len(result) == 0 || result[0] < 0.99
      failureLimit: 0
      provider:
        prometheus:
          address: http://prometheus.monitoring:9090
          query: |
            (
              sum(rate(http_server_requests_seconds_count{
                service="{{args.service-name}}", status!~"5.*"
              }[2m])) or vector(0)
            ) /
            (sum(rate(http_server_requests_seconds_count{
              service="{{args.service-name}}"
            }[2m])) > 0)
```

```mermaid
graph LR
    R[Rollout обновлён] --> S1["10% canary"]
    S1 -->|"2 мин"| A1{Анализ метрик}
    A1 -->|"OK"| S2["30% canary"]
    A1 -->|"FAIL"| RB[Откат]
    S2 -->|"2 мин"| A2{Анализ метрик}
    A2 -->|"OK"| S3["60% canary"]
    A2 -->|"FAIL"| RB
    S3 -->|"5 мин"| A3{Анализ метрик}
    A3 -->|"OK"| S4["100% canary"]
    A3 -->|"FAIL"| RB
    
    style RB fill:#e74c3c,color:#fff
    style S4 fill:#2ecc71,color:#fff
```

В `production` уже есть оба Service и Istio `VirtualService` `myapp-vsvc` с маршрутом `primary` к этим сервисам. Argo Rollouts управляет весами маршрута `primary`. Если этот VirtualService синхронизирует Argo CD, настройте исключение именно для полей веса, как в Q24. Метрика делит скорость запросов без HTTP 5xx к myapp-canary за последние две минуты на скорость всех запросов к этому же сервису за то же окно. Ошибки 4xx здесь входят в числитель согласно выбранному правилу. Все три шага передают `service-name: myapp-canary` в один шаблон в своём namespace. Каждый inline AnalysisRun блокирует следующий шаг до успеха. При 60% пауза даёт накопить выборку, после неё анализ решает, допустимы ли 100%. При отсутствии запросов знаменатель отфильтровывается. Пустой результат проваливает измерение, а `failureLimit: 0` приводит к провалу анализа и abort выкатки. Ошибка запроса к Prometheus также не разрешает продвижение. [Argo Rollouts: анализ и аргументы шаблона](https://argo-rollouts.readthedocs.io/en/stable/features/analysis/).

Управление в namespace `production`:

```bash
# Просмотр статуса
kubectl argo rollouts get rollout myapp -n production -w

# Ручное продвижение (если pause без duration)
kubectl argo rollouts promote myapp -n production

# Принудительный откат
kubectl argo rollouts abort myapp -n production

# Повторная попытка после отката
kubectl argo rollouts retry rollout myapp -n production
```

## Q32. (!) Как настроить Blue-Green деплой через Argo Rollouts?

```text
Rollout и два Service находятся в production. В начале v1 принимает пользовательские запросы, v2 готова на отдельном адресе для проверок. Требуются проверка v2 до переключения, ручное подтверждение и проверка пользовательских метрик после переключения. Старый ReplicaSet требуется сохранить на время post-анализа. От переключения active Service до завершения анализа проходит не больше 240 с с учётом запуска и сбора результатов. Для старого ReplicaSet задан scaleDownDelaySeconds: 300.
```

`Argo Rollouts` реализует Blue-Green через тот же CRD `Rollout`, но с двумя сервисами: `activeService` получает боевой трафик, `previewService` указывает на новую версию. При обновлении контроллер поднимает новые (preview) поды рядом со старыми, не переключая на них трафик; вы проверяете их через preview-сервис, и только потом — вручную (`promote`) или автоматически — `activeService` переключается на новую версию.

`prePromotionAnalysis` проверяет preview до переключения, `postPromotionAnalysis` проверяет метрики после, а `scaleDownDelaySeconds` задаёт задержку уменьшения старого ReplicaSet после переключения маршрута. Она помогает пережить распространение обновления Service.

В `production` заранее установлены два `AnalysisTemplate`. `smoke-tests` принимает `service-url`, а `active-success-rate` проверяет метрики `myapp-active` и не требует аргументов. При верхней границе 240 с анализ укладывается в заданные 300 с после переключения.

```yaml
apiVersion: argoproj.io/v1alpha1
kind: Rollout
metadata:
  name: myapp
  namespace: production
spec:
  replicas: 3
  revisionHistoryLimit: 3
  selector:
    matchLabels:
      app: myapp
  template:
    metadata:
      labels:
        app: myapp
    spec:
      containers:
        - name: myapp
          image: registry.example.com/myapp:2.0.0
          ports:
            - containerPort: 8080
          readinessProbe:
            httpGet:
              path: /actuator/health/readiness
              port: 8080
  strategy:
    blueGreen:
      activeService: myapp-active      # Service, который получает prod-трафик
      previewService: myapp-preview    # Service для preview (новая версия)
      autoPromotionEnabled: false      # ручное подтверждение перед switch
      previewReplicaCount: 3           # число реплик preview
      scaleDownDelaySeconds: 300       # задержка уменьшения старого ReplicaSet
      prePromotionAnalysis:            # анализ ДО переключения
        templates:
          - templateName: smoke-tests
        args:
          - name: service-url
            value: http://myapp-preview.production
      postPromotionAnalysis:           # анализ ПОСЛЕ переключения
        templates:
          - templateName: active-success-rate
---
apiVersion: v1
kind: Service
metadata:
  name: myapp-active
  namespace: production
spec:
  selector:
    app: myapp  # Argo Rollouts автоматически управляет selector
  ports:
    - port: 80
      targetPort: 8080
---
apiVersion: v1
kind: Service
metadata:
  name: myapp-preview
  namespace: production
spec:
  selector:
    app: myapp
  ports:
    - port: 80
      targetPort: 8080
```

Сначала контроллер поднимает preview-поды и запускает smoke на `myapp-preview`. После успешной проверки оператор подтверждает переключение командой `kubectl argo rollouts promote myapp -n production`. Контроллер меняет selector `myapp-active` и запускает post-promotion анализ. Успешный анализ подтверждает новую стабильную версию. Задержка уменьшения старого ReplicaSet отсчитывается от переключения Service. При провале post-promotion анализа контроллер возвращает активный трафик на прежнюю стабильную версию. Если заданная задержка истекла раньше окончания анализа, контроллер отменяет незавершённый анализ, чтобы уменьшить старый ReplicaSet. В Argo Rollouts 1.11.0 при отсутствии явно заданной задержки и наличии post-анализа контроллер ждёт его завершения перед уменьшением, с минимальной задержкой 30 с. [Argo Rollouts: BlueGreen](https://argo-rollouts.readthedocs.io/en/stable/features/bluegreen/#postpromotionanalysis).

## Q33. (!) Как использовать Helm для управления деплоями?

**Helm** — это менеджер пакетов для Kubernetes, решающий три задачи разом. **Шаблонизация:** вместо копирования почти одинаковых YAML под dev/staging/prod вы держите один набор шаблонов и подставляете значения через `values.yaml`. **Версионирование релизов:** Helm помнит историю установок чарта, поэтому видно, что и когда выкатывалось. **Откат:** `helm rollback` повторно применяет содержимое выбранной ревизии. Релиз представляет собой установленный в кластер экземпляр чарта.

**Структура Helm chart:**

```
charts/myapp/
├── Chart.yaml
├── values.yaml
├── values-dev.yaml
├── values-prod.yaml
├── values-staging.yaml
└── templates/
    ├── deployment.yaml
    ├── service.yaml
    ├── ingress.yaml
    ├── configmap.yaml
    ├── hpa.yaml
    └── _helpers.tpl
```

```yaml
# Chart.yaml
apiVersion: v2
name: myapp
description: My Spring Boot application
version: 0.1.0
appVersion: "1.2.3"
```

```yaml
# values.yaml, значения по умолчанию
replicaCount: 2
image:
  repository: registry.example.com/myapp
  tag: "1.2.3"
  digest: ""
  pullPolicy: IfNotPresent
service:
  type: ClusterIP
  port: 80
ingress:
  enabled: true
  host: myapp.example.com
resources:
  requests:
    cpu: 250m
    memory: 512Mi
  limits:
    cpu: 500m
    memory: 1Gi
readinessProbe:
  path: /actuator/health/readiness
  initialDelaySeconds: 15
livenessProbe:
  path: /actuator/health/liveness
  initialDelaySeconds: 30
strategy:
  type: RollingUpdate
  rollingUpdate:
    maxSurge: 1
    maxUnavailable: 0
```

```yaml
# templates/deployment.yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: {{ include "myapp.fullname" . }}
  labels:
    {{- include "myapp.labels" . | nindent 4 }}
spec:
  replicas: {{ .Values.replicaCount }}
  strategy:
    type: {{ .Values.strategy.type }}
    {{- if eq .Values.strategy.type "RollingUpdate" }}
    rollingUpdate:
      maxSurge: {{ .Values.strategy.rollingUpdate.maxSurge }}
      maxUnavailable: {{ .Values.strategy.rollingUpdate.maxUnavailable }}
    {{- end }}
  selector:
    matchLabels:
      {{- include "myapp.selectorLabels" . | nindent 6 }}
  template:
    metadata:
      labels:
        {{- include "myapp.selectorLabels" . | nindent 8 }}
    spec:
      containers:
        - name: {{ .Chart.Name }}
          image: {{ if .Values.image.digest }}{{ printf "%s@%s" .Values.image.repository .Values.image.digest | quote }}{{ else }}{{ printf "%s:%s" .Values.image.repository .Values.image.tag | quote }}{{ end }}
          ports:
            - containerPort: 8080
          readinessProbe:
            httpGet:
              path: {{ .Values.readinessProbe.path }}
              port: 8080
            initialDelaySeconds: {{ .Values.readinessProbe.initialDelaySeconds }}
          resources:
            {{- toYaml .Values.resources | nindent 12 }}
```

**Команды деплоя и отката:**

```bash
# Сначала проверьте image после рендера с теми же values и аргументами
helm template myapp ./charts/myapp -f charts/myapp/values-prod.yaml \
  --namespace production --set-string image.tag=1.2.3 |
  yq e 'select(.kind == "Deployment") | .spec.template.spec.containers[].image' -

helm upgrade --install myapp ./charts/myapp \
  -f charts/myapp/values-prod.yaml --namespace production \
  --set-string image.tag=1.2.3 --wait --timeout 5m

# Dry-run с теми же настройками окружения
helm upgrade --install myapp ./charts/myapp \
  -f charts/myapp/values-prod.yaml --namespace production \
  --set-string image.tag=1.2.3 --dry-run --debug
```

При пустом `image.digest` итоговый `image` будет `registry.example.com/myapp:1.2.3`. Если production values задают непустой digest, шаблон выдаст `registry.example.com/myapp@sha256:…` даже при передаче `image.tag=1.2.3`. Перед обновлением сравните итог с ожидаемым кандидатом.

```bash
helm history myapp --namespace production

# Для этого сценария по истории и результатам проверки выбрана ревизия 17
helm get manifest myapp --revision 17 --namespace production |
  yq e 'select(.kind == "Deployment") | .spec.template.spec.containers[].image' -

# Выполняйте после проверки образа ревизии 17 и совместимости конфигурации и данных
helm rollback myapp 17 --namespace production --wait --timeout 5m
```

В этом примере по журналу выкладки ревизия 17 прошла production smoke, а 18 и 19 его провалили. При текущей 19 команда `helm rollback myapp 0` выберет предыдущую 18. История и сохранённый манифест позволяют установить, какой образ вернётся. После отката заново проверьте отвечающую сборку на production-маршруте. [Helm 3: history](https://helm.sh/docs/v3/helm/helm_history/) · [Helm 3: get manifest](https://helm.sh/docs/v3/helm/helm_get_manifest/) · [Helm 3: rollback](https://helm.sh/docs/v3/helm/helm_rollback/).

## Q34. Как настроить деплой через GitHub Actions в Kubernetes?

```text
Workflow запускается на pull_request к main и на push в защищённую main. PR проходит сборку и тесты без публикации образа. Публикация сохраняет digest и уникальный ID сборки, встроенный в образ. В staging общий URL может кратковременно вернуть ответ прежней версии даже после успешного rollout status. Для продвижения требуется подтверждение кандидата на /api/v1/status и прохождение правил production environment.
```

В GitHub Actions один job собирает и публикует образ. Следующие jobs по очереди проводят этот же digest через staging и production. Staging job держит одну группу `concurrency` от начала установки до конца smoke. Других писателей у этого staging нет. Если в том же репозитории есть ещё workflow с доступом на запись, их staging jobs используют ту же группу. Группа действует в пределах репозитория и не защищает от ручного деплоя или записи из другой системы. Helm-чарт из Q33 выводит ссылку `repository@digest`. Dockerfile принимает `BUILD_ID` как build arg и сохраняет его в конечном образе, откуда приложение читает ID для `/api/v1/status`. Build job сохраняет пару `digest → build ID` из одной публикации. Помечать ответ ID через прокси или переменную выкладки нельзя: ID должен прийти из ответившего приложения. Ниже шаг аутентификации к кластеру оставлен за пределами листинга. Добавьте его после checkout в каждом deploy job. Он должен выдать kubeconfig нужного кластера и выбрать контекст до первого вызова Helm. Правила и секреты GitHub Environment сами контекст не создают. В примерах Q34, Q35 и Q38 staging URL ведёт на Service для Deployment `myapp`. Smoke обращается к этому URL без кэша и сверяет build ID по контракту Q14. [GitHub: environments](https://docs.github.com/en/actions/reference/workflows-and-actions/deployments-and-environments) · [Kubernetes: kubeconfig](https://kubernetes.io/docs/concepts/configuration/organize-cluster-access-kubeconfig/).

```yaml
# .github/workflows/deploy.yml
name: Build and Deploy

on:
  push:
    branches: [main]
  pull_request:
    branches: [main]

env:
  REGISTRY: registry.example.com
  IMAGE_NAME: myapp

jobs:
  build:
    runs-on: ubuntu-latest
    outputs:
      image-digest: ${{ steps.publish.outputs.digest }}
      build-id: gha-${{ github.run_id }}-${{ github.run_attempt }}
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-java@v4
        with:
          java-version: '21'
          distribution: 'temurin'

      - name: Build with Gradle
        run: ./gradlew build -x test

      - name: Run tests
        run: ./gradlew test

      - name: Docker meta
        id: meta
        uses: docker/metadata-action@v5
        with:
          images: ${{ env.REGISTRY }}/${{ env.IMAGE_NAME }}
          tags: |
            type=sha,prefix=
            type=semver,pattern={{version}}

      - name: Log in to the registry
        if: github.event_name == 'push' && github.ref == 'refs/heads/main'
        uses: docker/login-action@v3
        with:
          registry: ${{ env.REGISTRY }}
          username: ${{ secrets.REGISTRY_USERNAME }}
          password: ${{ secrets.REGISTRY_PASSWORD }}

      - name: Build and push Docker image
        id: publish
        uses: docker/build-push-action@v5
        with:
          context: .
          push: ${{ github.event_name == 'push' && github.ref == 'refs/heads/main' }}
          tags: ${{ steps.meta.outputs.tags }}
          build-args: BUILD_ID=gha-${{ github.run_id }}-${{ github.run_attempt }}

  deploy-staging:
    concurrency:
      group: myapp-staging
      cancel-in-progress: false
    if: github.event_name == 'push' && github.ref == 'refs/heads/main'
    needs: build
    runs-on: ubuntu-latest
    environment: staging
    steps:
      - uses: actions/checkout@v4

      # Внешний шаг: получить kubeconfig и выбрать контекст staging.
      - name: Deploy to staging
        env:
          IMAGE_DIGEST: ${{ needs.build.outputs.image-digest }}
        run: |
          helm upgrade --install myapp ./charts/myapp \
            -f charts/myapp/values-staging.yaml \
            --set-string "image.digest=${IMAGE_DIGEST:?Нет digest}" \
            --namespace staging \
            --wait --timeout 5m

      - name: Smoke test
        env:
          EXPECTED_BUILD_ID: ${{ needs.build.outputs.build-id }}
        run: |
          kubectl rollout status deployment/myapp -n staging --timeout=5m
          bash ./scripts/smoke-test.sh https://myapp-staging.example.com \
            "${EXPECTED_BUILD_ID:?Нет ID сборки}"

  deploy-prod:
    if: github.event_name == 'push' && github.ref == 'refs/heads/main'
    needs: [build, deploy-staging]
    runs-on: ubuntu-latest
    environment: production
    steps:
      - uses: actions/checkout@v4

      # Внешний шаг: получить kubeconfig и выбрать контекст production.
      - name: Deploy to production
        env:
          IMAGE_DIGEST: ${{ needs.build.outputs.image-digest }}
        run: |
          helm upgrade --install myapp ./charts/myapp \
            -f charts/myapp/values-prod.yaml \
            --set-string "image.digest=${IMAGE_DIGEST:?Нет digest}" \
            --namespace production \
            --atomic --timeout 5m

      - name: Smoke test production
        env:
          EXPECTED_BUILD_ID: ${{ needs.build.outputs.build-id }}
        run: |
          bash ./scripts/smoke-test.sh https://myapp.example.com \
            "${EXPECTED_BUILD_ID:?Нет ID сборки}"

```

На `pull_request` оба deploy job пропускаются. На `push` в `main` оба получают один digest от шага публикации. Успешный `rollout status` подтверждает состояние Deployment. Даже при HTTP 200 от прежнего pod smoke завершится ошибкой, если его build ID отличается от ожидаемого. Production ждёт успешного staging job вместе со smoke этого запуска и отдельно ждёт required reviewers, заданных в настройках GitHub Environment `production`. Правила окружения должны разрешать деплой из защищённой `main`. Флаг Helm 3 `--atomic` покрывает сбой самого upgrade. Smoke после upgrade выполняется отдельно, и его провал требует отдельной политики с известной рабочей ревизией, как в Q35. [GitHub: условия jobs](https://docs.github.com/en/actions/how-tos/write-workflows/choose-when-workflows-run/control-jobs-with-conditions) · [GitHub: deployment approvals](https://docs.github.com/en/actions/how-tos/deploy/configure-and-manage-deployments/review-deployments) · [GitHub: concurrency](https://docs.github.com/en/actions/concepts/workflows-and-actions/concurrency) · [Docker: выход digest](https://github.com/docker/build-push-action#outputs) · [Helm 3: upgrade](https://helm.sh/docs/v3/helm/helm_upgrade/).

## Q35. Как настроить деплой через GitLab CI в Kubernetes?

```text
После успешного staging pipeline должен обновить уже работающий production-релиз. Запуск разрешён группе эксплуатации, согласование выдаёт отдельная группа. Перед запуском рабочая ревизия Helm 17. Рассмотрите два сбоя: тот же запуск завершается ошибкой до изменения релиза или создаёт ревизию 18 и затем проваливает smoke.
```

В GitLab CI один образ проходит dev, staging и production. Для `myapp` registry запрещает переназначать опубликованные теги. Job публикации создаёт тег из commit SHA и уникального ID job, затем передаёт его через dotenv. Повторная сборка того же коммита получит другой тег. Dockerfile сохраняет этот тег в образе как `BUILD_ID` по контракту Q34. Dev, staging и production явно очищают `image.digest`, потому что непустой digest имеет приоритет над тегом в Q33. `when: manual` требует явного запуска job. Право запуска и обязательные approvals задаются в настройках protected environment `production`: группа эксплуатации входит в Allowed to deploy, а для отдельной группы настроено обязательное deployment approval. После согласования уполномоченный оператор запускает job.

Пример предполагает, что защищённые runners уже имеют доступ к registry и нужным кластерам, а образ deploy jobs содержит Bash, Helm 3, kubectl, jq и curl. Job сборки образа использует выделенный Docker runner с настроенным DinD по TLS и общим томом клиентских сертификатов. Учётные данные registry берутся из защищённых переменных. Job staging удерживает `resource_group: myapp-staging` на время установки и smoke. Все записи в это окружение выполняются jobs той же группы в одном проекте. Staging job сравнивает build ID в ответе `/api/v1/status` с тегом из job публикации. Следующие стадии получают тот же тег. Раздельные проверки rollout и ответа нужны даже под `resource_group`: блокировка сериализует писателей, но сеть может ещё направлять запросы к предыдущей версии. Подтверждение production должно уложиться в срок хранения артефакта, в примере 7 дней.

```yaml
# .gitlab-ci.yml
stages:
  - build
  - test
  - docker
  - deploy-dev
  - deploy-staging
  - deploy-prod

variables:
  REGISTRY: registry.example.com
  IMAGE_NAME: myapp

build:
  stage: build
  image: gradle:8-jdk21
  script:
    - gradle build -x test
  artifacts:
    paths:
      - build/libs/*.jar

test:
  stage: test
  image: gradle:8-jdk21
  script:
    - gradle test
  artifacts:
    reports:
      junit: build/test-results/test/*.xml

docker:
  stage: docker
  image: docker:24
  services:
    - name: docker:24-dind
      alias: docker
  variables:
    DOCKER_HOST: tcp://docker:2376
    DOCKER_TLS_CERTDIR: /certs
    DOCKER_TLS_VERIFY: "1"
    DOCKER_CERT_PATH: /certs/client
  script:
    - printf '%s' "$REGISTRY_PASSWORD" | docker login "$REGISTRY" --username "$REGISTRY_USERNAME" --password-stdin
    - IMAGE_TAG="gitlab-${CI_COMMIT_SHORT_SHA}-${CI_JOB_ID}"
    - docker build --build-arg "BUILD_ID=$IMAGE_TAG" -t "$REGISTRY/$IMAGE_NAME:$IMAGE_TAG" .
    - docker push "$REGISTRY/$IMAGE_NAME:$IMAGE_TAG"
    - printf 'IMAGE_TAG=%s\n' "$IMAGE_TAG" > image.env
  artifacts:
    expire_in: 7 days
    reports:
      dotenv: image.env
  only:
    - main

deploy-dev:
  stage: deploy-dev
  image: registry.example.com/ci/helm-tools:3.14
  script:
    - helm upgrade --install $IMAGE_NAME ./charts/myapp
        -f charts/myapp/values-dev.yaml
        --set-string "image.tag=$IMAGE_TAG" --set-string "image.digest="
        --namespace dev
        --wait --timeout 5m
  environment:
    name: dev
    url: https://myapp-dev.example.com
  only:
    - main

deploy-staging:
  stage: deploy-staging
  resource_group: myapp-staging
  image: registry.example.com/ci/helm-tools:3.14
  script:
    - helm upgrade --install $IMAGE_NAME ./charts/myapp
        -f charts/myapp/values-staging.yaml
        --set-string "image.tag=$IMAGE_TAG" --set-string "image.digest="
        --namespace staging
        --wait --timeout 5m
    - kubectl rollout status deployment/myapp -n staging --timeout=5m
    - bash ./scripts/smoke-test.sh https://myapp-staging.example.com "${IMAGE_TAG:?Нет ID сборки}"
  environment:
    name: staging
    url: https://myapp-staging.example.com
  only:
    - main

deploy-prod:
  stage: deploy-prod
  image: registry.example.com/ci/helm-tools:3.14
  resource_group: myapp-production
  script:
    - bash ./scripts/deploy-prod.sh "$CI_JOB_ID" "${IMAGE_TAG:?Нет тега}"
  environment:
    name: production
    url: https://myapp.example.com
  when: manual
  allow_failure: false
  only:
    - main
```

В учебном скрипте production-релиз уже существует и перед запуском проверен. Механизм сериализации должен охватывать всех писателей релиза. В этом примере единственный писатель проходит через `resource_group`. Скрипт сохраняет номер работающей ревизии и помечает upgrade уникальным идентификатором запуска. Автоматический rollback разрешён, когда Helm подтверждает, что последняя ревизия создана именно этим запуском и её номер больше сохранённого. При недоступной истории или владении другой ревизией job завершается ошибкой, состояние релиза проверяет оператор.

```bash
#!/usr/bin/env bash
# scripts/deploy-prod.sh
set -euo pipefail

run_id="${1:?Укажите ID запуска}"
image_tag="${2:?Укажите неизменяемый тег образа}"
release=myapp
namespace=production
description="deploy $run_id"

prior=$(helm status "$release" -n "$namespace" -o json |
  jq -er 'select(.info.status == "deployed") | .version')

if helm upgrade "$release" ./charts/myapp -n "$namespace" \
    -f charts/myapp/values-prod.yaml \
    --set-string "image.tag=$image_tag" --set-string "image.digest=" \
    --description "$description" --wait --timeout 5m &&
    bash ./scripts/smoke-test.sh https://myapp.example.com "$image_tag"; then
  exit 0
fi

if ! current=$(helm status "$release" -n "$namespace" -o json); then
  echo 'Состояние релиза неизвестно; нужна сверка' >&2
  exit 1
fi

if jq -e --arg description "$description" --argjson prior "$prior" \
    '.version > $prior and .info.description == $description' \
    <<< "$current" >/dev/null; then
  helm rollback "$release" "$prior" -n "$namespace" --wait --timeout 5m
else
  echo 'Нет подтверждения изменения релиза этим запуском; проверьте историю' >&2
fi
exit 1
```

В Helm 3.14 описание из `--description` доступно для успешного upgrade. При некоторых ошибках Helm заменяет описание текстом сбоя, поэтому такой случай требует ручной сверки. Ошибка до появления новой ревизии оставляет 17 активной. Если upgrade создал и пометил 18, а smoke провалился, скрипт восстанавливает содержимое 17 через новую ревизию. Исходная job при этом остаётся неуспешной. [GitLab: deployment approvals](https://docs.gitlab.com/ci/environments/deployment_approvals/) · [GitLab: dotenv](https://docs.gitlab.com/ci/yaml/artifacts_reports/#artifactsreportsdotenv) · [GitLab: resource groups](https://docs.gitlab.com/ci/resource_groups/) · [Helm 3: upgrade](https://helm.sh/docs/v3/helm/helm_upgrade/) · [Helm 3: rollback](https://helm.sh/docs/v3/helm/helm_rollback/).

## Q36. (!) Как реализовать feature flags с помощью Unleash или LaunchDarkly?

**Feature flags** (feature toggles) — переключатели функциональности, которыми управляют отдельно от деплоя: код можно вывести в прод неактивным, а включить и выключить фичу без rollback деплоя. Простой флаг можно сделать и через конфиг (`@ConditionalOnProperty`), но специализированные платформы вроде `Unleash` и `LaunchDarkly` дают то, чего конфиг не умеет: **изменение флага без рестарта, таргетинг по сегментам и процентам, аудит и единый UI управления**. Это превращает флаг из булевой настройки в инструмент постепенного rollout и аварийного отключения.

**Типы feature flags:**

| Тип | Назначение | Жизненный цикл |
|-----|-----------|----------------|
| `Release toggle` | Скрыть незавершённую фичу | Удалить после GA |
| `Ops toggle` | Аварийное отключение | Долгосрочный |
| `Experiment toggle` | A/B тест | На время эксперимента |
| `Permission toggle` | Доступ для отдельных пользователей | Зависит от бизнеса |

**Пример с Unleash Java SDK 11.0.0 (Java 11+).** В Gradle закреплена версия SDK. Spring внедряет общий клиент. [Unleash Java SDK](https://github.com/Unleash/unleash-java-sdk/tree/v11.0.0).

```java
// build.gradle.kts
implementation("io.getunleash:unleash-client-java:11.0.0")

// UnleashConfig
@Configuration
public class UnleashConfiguration {

    @Bean
    public Unleash unleash(
            @Value("${unleash.url}") String url,
            @Value("${unleash.token}") String token,
            @Value("${spring.application.name}") String appName) {
        UnleashConfig config = UnleashConfig.builder()
            .appName(appName)
            .instanceId(UUID.randomUUID().toString())
            .unleashAPI(url)
            .apiKey(token)
            .build();
        return new DefaultUnleash(config);
    }
}

// Использование в сервисе
@Service
@RequiredArgsConstructor
public class CheckoutService {

    private final Unleash unleash;
    private final LegacyCheckout legacyCheckout;
    private final NewCheckout newCheckout;

    public CheckoutResult process(CheckoutRequest request, String userId) {
        // Контекст: можно включить флаг для конкретного userId
        UnleashContext ctx = UnleashContext.builder()
            .userId(userId)
            .build();

        if (unleash.isEnabled("new-checkout", ctx)) {
            return newCheckout.process(request);
        }
        return legacyCheckout.process(request);
    }
}
```

**Локальная оценка флага SDK.** Приложение получает правила из Unleash и само выполняет checkout. На схеме для примера настроена доля 10% по стабильному ID пользователя.

```mermaid
flowchart LR
    R["Checkout в приложении"] --> U{"Локальная оценка SDK"}
    F["Unleash API, конфигурация флагов"] -.-> U
    U -->|"выбранная группа, 10%"| N["Новая ветка приложения"]
    U -->|"остальные пользователи"| O["Старая ветка приложения"]
    N --> M["Мониторинг ошибок и метрик"]
    O --> M
```

**Пример с `@ConditionalOnProperty` (простой вариант без Unleash):**

```yaml
# application-prod.yml
feature:
  new-checkout: false  # Включить после валидации на staging
  new-payment: true
```

```java
@RestController
@ConditionalOnProperty(name = "feature.new-checkout", havingValue = "true")
public class NewCheckoutController { ... }

@RestController
@ConditionalOnProperty(name = "feature.new-checkout",
    havingValue = "false", matchIfMissing = true)
public class LegacyCheckoutController { ... }
```

**Правила работы с feature flags:**
- Флаги — временные; создавать тикет на удаление сразу
- Тестировать оба пути (flag on / flag off)
- Не вкладывать флаги друг в друга — exponential complexity
- Документировать: имя, цель, ответственный, дата удаления

## Q37. Как работает GitOps-деплой через Argo CD на практике?

```mermaid
flowchart LR
    A["App CI собрал и опубликовал образ"] --- C["Config repo: main защищена, нужен review"]
    C --- S["Application staging: apps/myapp/overlays/staging"]
    C --- P["Application prod: apps/myapp/overlays/prod"]
```

```text
Образ успешно опубликован. Сначала его нужно проверить в staging. Argo CD следит за main в config-репозитории, а runner CI не имеет доступа к Kubernetes. Как изменить желаемое состояние staging и затем продвинуть тот же образ в prod?
```

В GitOps репозиторий с манифестами хранит желаемое состояние кластера. В примере CI репозитория приложения тестирует код, публикует образ и открывает PR в репозиторий конфигурации. После ревью и merge Argo CD применяет изменения staging overlay. Для production открывают отдельный PR, когда проверка staging связала ревизию конфигурации и неизменяемый образ с фактически ответившей сборкой.

**Архитектура GitOps-деплоя:**

```mermaid
sequenceDiagram
    participant Dev as Developer
    participant App as App Repo (CI)
    participant Conf as Config Repo
    participant Argo as Argo CD
    participant K8s as Kubernetes
    participant Stage as Staging ingress и приложение

    Dev->>App: git push feature
    App->>App: CI: build + test
    App->>App: CI: docker build + push
    App->>Conf: PR: обновить images в staging kustomization.yaml
    Conf->>Conf: Review + Merge
    Argo->>Conf: Опрос или Webhook
    Argo->>K8s: Apply изменений (sync)
    K8s->>Argo: Статус ресурсов
    Argo-->>Dev: Уведомление о статусе
    App->>Argo: Проверить ожидаемую ревизию staging и Synced/Healthy
    App->>Stage: Smoke по закреплённому HTTP-маршруту
    Stage-->>App: Результат проверки и ID ответившей сборки
    alt Ревизия, образ и сборка совпали
        App->>Conf: PR: продвинуть тот же образ в prod overlay
    else Проверка не пройдена
        Note over App: Production PR для этого кандидата не создаётся
    end
```

**Структура config-репозитория:**

```
gitops-config/
├── apps/
│   ├── myapp/
│   │   ├── base/
│   │   │   ├── deployment.yaml
│   │   │   ├── service.yaml
│   │   │   └── kustomization.yaml
│   │   └── overlays/
│   │       ├── dev/
│   │       │   └── kustomization.yaml  # тег образа: dev-abc123
│   │       ├── staging/
│   │       │   └── kustomization.yaml  # тег образа: 1.5.0-rc1
│   │       └── prod/
│   │           └── kustomization.yaml  # тег образа: 1.4.9
```

Базовый `kustomization.yaml` перечисляет `deployment.yaml` и `service.yaml` в `resources`. Overlay staging и prod подключают базу через `resources: [../../base]`.

**Пример Application в Argo CD:**

```yaml
apiVersion: argoproj.io/v1alpha1
kind: Application
metadata:
  name: myapp-staging
  namespace: argocd
spec:
  project: default
  source:
    repoURL: https://github.com/org/gitops-config
    targetRevision: main
    path: apps/myapp/overlays/staging
  destination:
    server: https://kubernetes.default.svc
    namespace: staging
  syncPolicy:
    automated:          # Автосинхронизация
      prune: true       # Удалять ресурсы без манифеста
      selfHeal: true    # Восстанавливать drift
    syncOptions:
      - CreateNamespace=true
```

У production отдельный Application с `path: apps/myapp/overlays/prod` и `destination.namespace: production`.

**CI готовит PR в staging:**

```bash
# CI после публикации образа по digest
set -eu
DIGEST="${IMAGE_DIGEST:?Укажите digest опубликованного образа}"
BRANCH="ci/myapp-staging-${CI_PIPELINE_ID:?Укажите ID pipeline}"

git clone https://github.com/org/gitops-config
cd gitops-config
git switch -c "$BRANCH" origin/main
(
  cd apps/myapp/overlays/staging
  kustomize edit set image "myapp=registry.example.com/myapp@$DIGEST"
)
git add apps/myapp/overlays/staging/kustomization.yaml
git commit -m "ci: stage myapp $DIGEST"
git push origin "$BRANCH"
gh pr create --repo org/gitops-config --base main --head "$BRANCH" \
  --title "Stage myapp $DIGEST" --body "Обновление образа в staging."
```

CI должен иметь доступ на запись в ветку и создание PR. Базовый манифест ссылается на образ с именем `myapp`. Для production pipeline закрепляет три значения: SHA merge staging PR, digest опубликованного образа и ID сборки, который связан с этим digest при публикации. Runner обращается к Argo CD через API с правом чтения и к приложению по HTTP через staging ingress. Прямой доступ к Kubernetes ему не требуется.

1. Дождитесь `Synced/Healthy` именно для закреплённой ревизии staging. Например, при одном Argo CD source проверьте `.status.sync.revision`, `.status.sync.status` и `.status.health.status` из `argocd app get myapp-staging -o json`. Сверьте image в манифесте этой ревизии с ожидаемым `registry.example.com/myapp@<digest>`.
2. Удерживайте общий staging-слот от применения кандидата A до завершения проверки и повторной сверки ревизии. Все пайплайны, способные менять этот overlay или маршрут, используют тот же механизм сериализации. Другой допустимый вариант для многозапросного smoke: выделенный staging Application и маршрут, закреплённые за A на всё время проверки.
3. Выполните smoke по этому маршруту. Пусть каждый проверяемый ответ содержит ID из запущенной сборки, например `X-Build-Id`, а smoke проверяет также статус и результат операции. Любой пропущенный или чужой ID останавливает продвижение. Один HTTP 200 с ID B показывает только ответ B и не разрешает создать production PR для A.
4. После всех проверок откройте отдельный PR, перенося в prod overlay тот же digest, и приложите результаты staging. [Kustomize: set image](https://github.com/kubernetes-sigs/kustomize/blob/master/kustomize/commands/edit/set/setimage.go) · [Argo CD: automated sync](https://argo-cd.readthedocs.io/en/stable/user-guide/auto_sync/) · [Argo CD: app get](https://argo-cd.readthedocs.io/en/stable/user-guide/commands/argocd_app_get/).

**Преимущества GitOps:**
- Полная история изменений состояния кластера в Git
- Rollback = `git revert` в config-репо
- Drift detection: Argo CD видит расхождение cluster vs Git
- Ревью изменений через PR в config-репо

## Q38. Как настроить деплой через Jenkins Pipeline (Declarative)?

```text
Jenkins Multibranch Pipeline запускается на main и feature-ветках. После успешного staging smoke только main должна запрашивать подтверждение production. В production уже есть рабочая ревизия Helm 17. Нужно различать отказ до изменения релиза и сбой после создания этим запуском новой ревизии.
```

Jenkins Declarative Pipeline делит доставку на этапы. `input` с `submitter` запрашивает подтверждение у указанных пользователей или групп. Администраторы Jenkins сохраняют право подтверждения. `beforeInput true` проверяет условие ветки до показа запроса, а `withKubeConfig` выдаёт доступ к нужному кластеру внутри блока.

Пример использует тот же `scripts/deploy-prod.sh` из Q35. Агенту нужны Bash, Helm 3, kubectl, jq и curl. Для staging и production используются отдельные блокировки. Каждый писатель окружения работает на том же Jenkins controller и использует соответствующий lock. Staging lock охватывает установку и smoke. В примере registry запрещает переназначать опубликованные теги, а единственный job публикации на main формирует отдельный тег для каждого BUILD_NUMBER. Dockerfile сохраняет тег как `BUILD_ID`. Как в Q35, непустой digest переопределил бы тег, поэтому в каждом deploy передаётся пустой `image.digest`. Smoke под staging lock сверяет HTTP 200 и ID сборки в ответе проверяемого API.

```groovy
pipeline {
    agent any

    environment {
        REGISTRY = 'registry.example.com'
        IMAGE_NAME = 'myapp'
    }

    stages {
        stage('Build & Test') {
            steps {
                sh './gradlew clean build'
            }
            post {
                always {
                    junit 'build/test-results/**/*.xml'
                    jacoco(
                        execPattern: 'build/jacoco/*.exec',
                        minimumLineCoverage: '80'
                    )
                }
            }
        }

        stage('Docker Build & Push') {
            when { branch 'main' }
            steps {
                script {
                    def tag = "jenkins-${env.GIT_COMMIT[0..7]}-${env.BUILD_NUMBER}"
                    docker.withRegistry("https://${REGISTRY}", 'registry-creds') {
                        def img = docker.build("${REGISTRY}/${IMAGE_NAME}:${tag}", "--build-arg BUILD_ID=${tag} .")
                        img.push()
                    }
                    env.IMAGE_TAG = tag
                }
            }
        }

        stage('Deploy and Smoke Test Staging') {
            when { branch 'main' }
            steps {
                lock(resource: 'myapp-staging') {
                    withKubeConfig([credentialsId: 'kubeconfig-staging']) {
                        sh '''
                            set -eu
                            helm upgrade --install "$IMAGE_NAME" "./charts/$IMAGE_NAME" \\
                              -f charts/myapp/values-staging.yaml \\
                              --set-string "image.tag=$IMAGE_TAG" --set-string "image.digest=" \\
                              --namespace staging --wait --timeout 5m
                            kubectl rollout status deployment/myapp -n staging --timeout=5m
                            bash ./scripts/smoke-test.sh https://myapp-staging.example.com "${IMAGE_TAG:?Нет ID сборки}"
                        '''
                    }
                }
            }
        }

        stage('Deploy to Production') {
            when {
                beforeInput true
                branch 'main'
            }
            input {
                message 'Деплой в production?'
                ok 'Да, деплоить'
                submitter 'admin,teamlead'
            }
            steps {
                lock(resource: 'myapp-production') {
                    withKubeConfig([credentialsId: 'kubeconfig-prod']) {
                        sh 'bash ./scripts/deploy-prod.sh "$BUILD_TAG" "${IMAGE_TAG:?Нет тега}"'
                    }
                }
            }
        }
    }

    post {
        always {
            cleanWs()
        }
        success {
            slackSend(color: 'good',
                message: "Pipeline ${env.JOB_NAME} #${env.BUILD_NUMBER}: SUCCESS")
        }
        failure {
            slackSend(color: 'danger',
                message: "Pipeline ${env.JOB_NAME} #${env.BUILD_NUMBER}: FAILED")
        }
    }
}
```

На feature-ветке production stage пропускается до запроса подтверждения. На `main` она открывается после staging smoke. Скрипт после подтверждения запоминает рабочую ревизию. При сбое он откатывает на неё только подтверждённое изменение текущего запуска. Общий `post` сообщает результат pipeline и очищает workspace. [Jenkins: beforeInput](https://www.jenkins.io/doc/book/pipeline/syntax/#evaluating-when-before-the-input-directive) · [Jenkins: lock](https://www.jenkins.io/doc/pipeline/steps/lockable-resources/).

## Q39. Как реализовать DORA-метрики для оценки процесса деплоя?

```mermaid
flowchart LR
    D103["ср 12:00 · d103 вышел в production"] --> I7["ср 12:00 · I7"]
    I7 --> D104["ср 12:35 · d104 вышел в production"]
    D104 --> R["ср 12:40 · сервис восстановлен"]
```

```text
Модель DORA из пяти метрик. Период: одна неделя UTC, с понедельника 00:00 до следующего понедельника 00:00. Ниже все попытки production за эту неделю. Успешный rollout означает, что версия вышла к пользователям. Время указано в UTC.

ID    Статус         Коммит          Версия в production   Причина
d101  success       пн 08:00        пн 10:00              плановый релиз
d102  failure       вт 09:00        не вышла              сборка остановлена до изменения production
d103  success       ср 08:00        ср 12:00              плановый релиз
d104  success       ср 12:10        ср 12:35              внеплановый hotfix инцидента I7
d105  success       пт 08:00        пт 09:00              плановый релиз

I7 возник сразу после d103 в ср 12:00; сервис восстановлен после d104 в ср 12:40. Прочие развёрнутые версии не требовали немедленного вмешательства. Для change lead time используйте медиану по вышедшим в production изменениям.
Какие значения получатся для пяти метрик?
```

Современная модель DORA включает пять метрик. Для исторических отчётов встречается модель Four Keys с общим Time to Restore Service. Современная метрика восстановления относится к сбоям, вызванным деплоями. [DORA: пять метрик и история модели](https://dora.dev/guides/dora-metrics/).

| Метрика | Как считать в этом примере |
|---|---|
| Deployment frequency | Четыре вышедших к пользователям деплоя за неделю. Попытка d102 остановлена до изменения production. |
| Change lead time | От коммита до появления в production. Интервалы 120, 240, 25 и 60 минут, медиана 90 минут. |
| Failed deployment recovery time | Время от сбоя, вызванного релизом, до восстановления сервиса. Для d103 это 40 минут, хотя hotfix выложен через 35 минут. |
| Change fail rate | Доля вышедших деплоев, потребовавших немедленного вмешательства. Здесь d103, то есть 1/4 = 25%. |
| Deployment rework rate | Доля внеплановых production-деплоев, сделанных из-за инцидента. Здесь d104, то есть 1/4 = 25%. |

```mermaid
flowchart LR
    Commit["Коммит и его время"] --> Deploy["Появление версии в production"]
    Deploy --> Monitor["Мониторинг воздействия"]
    Monitor -->|"Деплой вызвал сбой"| Incident["Инцидент с deployment ID"]
    Incident --> Restore["Время восстановления"]
    Incident --> Hotfix["Связанный внеплановый деплой"]
```

Диаграмма показывает, какие события связать при сборе метрик. `createDeployment` регистрирует попытку. Перед подсчётом нужно дождаться подтверждения от CD-системы и записать статус и время выхода версии. GitHub API позволяет публиковать переходы `in_progress`, `success` и `failure` для одного deployment ID. `success` отражает успешный rollout. Инцидент, который обнаружится позже, учитывается отдельно и связывается с ID причины. Для восстановления истории сохраняют время фактического изменения production и связи с инцидентами. Если rollout изменил production и затем провалился, одного фильтра по финальному `success` для оценки стабильности недостаточно. [GitHub: Deployment Statuses API](https://docs.github.com/en/rest/deployments/statuses).

```sql
-- Одна запись на deployment_id, live_at = время появления версии в production.
SELECT COUNT(*) AS deployments_count
FROM deployments
WHERE environment = 'production'
  AND live_at >= :period_start
  AND live_at < :period_end;
```

Для lead time храните связь версии с вошедшими коммитами. Для change fail rate фиксируйте деплой, потребовавший вмешательства. Для rework rate помечайте внеплановую выкатку и связывайте её с инцидентом. Согласуйте правило о повторных попытках, частичных выкатках и rollback и применяйте его ко всему ряду одного сервиса. Собирать события можно через Four Keys, Faros CE или другое хранилище событий. При использовании исторических дашбордов проверьте, какие определения метрик они реализуют. Используйте метрики для улучшения процесса команды.

---

## See also

- [Проектирование CI/CD пайплайнов](pipeline-design-interview.md) — этапы, инструменты, fail fast
- [Kubernetes](../devops/kubernetes-interview.md) — Deployment, rollout, HPA и ArgoCD
- [Docker](../devops/docker-interview.md) — образы, multi-stage build, registry
- [Observability](../monitoring/observability-interview.md) — мониторинг canary и метрики деплоя
- [Метрики и трассировка](../monitoring/metrics-tracing-interview.md) — health checks и алерты при деплое
- [Git](../devops/git-interview.md) — trunk-based development и feature flags
- [Test Automation](../testing/test-automation-interview.md) — smoke-тесты и acceptance-тесты после деплоя
- [AI Agents](../ai-ml/ai-agents-interview.md)
- [Embeddings](../ai-ml/embeddings-interview.md)
- [LLM Basics](../ai-ml/llm-basics-interview.md)
- [LLM Integration Patterns](../ai-ml/llm-integration-patterns-interview.md)
- [MLOps](../ai-ml/mlops-interview.md)
