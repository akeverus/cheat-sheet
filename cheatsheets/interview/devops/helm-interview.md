---
title: "Вопросы на собеседовании: Helm"
description: "Вопросы и ответы по Helm: chart структура, Go templates, values, dependencies, hooks, release management, Helm 3 vs 2, secrets, GitOps интеграция, best practices."
tags:
  - interview
  - devops
  - helm-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Helm"
  - "Helm interview"
  - "Helm собеседование"
prerequisites:
  - "[[helm]]"
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: `Helm`

Вопросы и ответы по `Helm`: архитектура chart-ов, `Go templates`, управление values, зависимости, хуки, управление релизами, `Helm 3` vs `Helm 2`, секреты, интеграция с `ArgoCD`/`GitOps` и best practices.

**`Helm`** — пакетный менеджер для [Kubernetes](kubernetes-interview.md), де-факто стандарт для упаковки, конфигурирования и деплоя приложений в кластер. `Chart` — это пакет шаблонов Kubernetes-манифестов с параметризацией через `values.yaml`. `Helm` позволяет версионировать деплои, откатываться на предыдущую версию и управлять зависимостями между приложениями.

В сценариях с Helm 4 используется стабильный Helm 4.3.3 и формат chart `apiVersion: v2`. Сценарии с Helm 2 и Helm 3 обозначены отдельно. Все имена реестров, пользователей и значения в примерах учебные.

## Полезные ссылки

### Официальная документация

- [Helm 4.3.3](https://github.com/helm/helm/releases/tag/v4.3.3)
- [Отличия Helm 4 от Helm 3](https://helm.sh/docs/overview/)
- [Helm upgrade и flags ожидания](https://helm.sh/docs/helm/helm_upgrade/)
- [Формат chart и зависимости](https://helm.sh/docs/topics/charts/)
- [Helm template и lookup](https://helm.sh/docs/chart_template_guide/functions_and_pipelines/#using-the-lookup-function)
- [Helm OCI](https://helm.sh/docs/topics/registries/)
- [Helm provenance](https://helm.sh/docs/topics/provenance/)

- [Helm Documentation](https://helm.sh/docs/) — официальная документация
- [Helm Chart Template Guide](https://helm.sh/docs/chart_template_guide/) — руководство по Go templates
- [Helm Best Practices](https://helm.sh/docs/chart_best_practices/) — лучшие практики
- [Artifact Hub](https://artifacthub.io/) — репозиторий публичных Helm chart-ов
- [Using Helm and Kubernetes (Baeldung)](https://www.baeldung.com/ops/kubernetes-helm) — Helm для управления Kubernetes-приложениями
- [Helm Chart Hook Documentation](https://helm.sh/docs/topics/charts_hooks/) — документация по hooks

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы Helm**
- [Q1. (!) Почему helm list не показывает release из другого namespace?](#q1--что-такое-helm-и-какие-задачи-он-решает)
- [Q2. (!) Почему установка chart останавливается после добавления зависимости в Chart.yaml?](#q2--что-такое-helm-chart)
- [Q3. Почему установка, работавшая с Helm 2, получает Forbidden в Helm 3?](#q3-чем-helm-3-отличается-от-helm-2)
- [Q4. Почему Helm не может откатить release на старую ревизию?](#q4-что-такое-release-в-контексте-helm)

**Структура Chart**
- [Q5. (!) Почему YAML внутри chart не стал ресурсом Kubernetes?](#q5--какова-структура-директорий-helm-chart)
- [Q6. (!) Почему изменение appVersion в Chart.yaml не сменило образ?](#q6--что-содержит-файл-chartyaml)
- [Q7. Как Helm сливает вложенные словари и списки из values?](#q7-что-такое-файл-valuesyaml-и-как-он-используется)
- [Q8. Почему после переноса helper в templates/helper.yaml появился лишний ресурс?](#q8-что-такое-файл-_helperstpl)
- [Q9. Почему изменение NOTES.txt сорвало рендер chart?](#q9-что-такое-notestxt-в-helm-chart)

**Основные команды**
- [Q10. (!) Почему helm upgrade завершился до готовности Pod?](#q10--какие-основные-команды-helm-cli-вы-знаете)
- [Q11. (!) Почему после прерванного helm upgrade новый upgrade отклоняется?](#q11--как-установить-обновить-и-откатить-релиз)
- [Q12. Почему lookup не видит ConfigMap при локальном рендере?](#q12-как-просмотреть-сгенерированные-манифесты-перед-установкой)
- [Q13. Почему helm diff upgrade показывает пустой diff после ручной правки?](#q13-как-работает-команда-helm-diff)

**Go Templates**
- [Q14. (!) Почему после рендера две строки YAML слились?](#q14--какой-синтаксис-используется-в-helm-templates)
- [Q15. (!) Почему второй release того же chart конфликтует с первым?](#q15--как-использовать-встроенные-объекты-values-release-chart)
- [Q16. Почему .Values внутри range перестало давать значение из корня?](#q16-как-использовать-управляющие-конструкции-if-range-with)
- [Q17. (!) Почему helper родительского chart изменил вывод subchart?](#q17--что-такое-named-templates-и-функция-include)
- [Q18. Почему template с nindent не выровнял YAML?](#q18-в-чём-разница-между-include-и-template)
- [Q19. Почему default заменил значение 0 в шаблоне?](#q19-какие-встроенные-функции-helm-templates-часто-используются)

**Values и конфигурация**
- [Q20. (!) Как --set разобрал запятую в значении и точку в ключе?](#q20--как-переопределить-values-при-установке-chart)
- [Q21. Какой источник values побеждает при конфликте -f и --set?](#q21-какой-приоритет-у-разных-источников-values)
- [Q22. Почему subchart не видит настройку соседнего subchart?](#q22-что-такое-глобальные-values-global)

**Chart Dependencies**
- [Q23. (!) Почему condition не отключил зависимость chart?](#q23--как-управлять-зависимостями-между-chart-ами)
- [Q24. Почему после helm dependency update в charts/ осталась распакованная копия?](#q24-что-делает-команда-helm-dependency-update)
- [Q25. По какому имени Helm ищет values для зависимости с alias?](#q25-как-передать-values-дочернему-chart)

**Helm Hooks**
- [Q26. (!) Почему ресурс с аннотацией hook исчез из helm get manifest?](#q26--что-такое-helm-hooks-и-зачем-они-нужны)
- [Q27. (!) Почему hook pre-upgrade не запустился при первом upgrade --install?](#q27--какие-типы-хуков-существуют-в-helm)
- [Q28. Что определяет порядок двух hooks с одинаковым весом?](#q28-что-такое-hook-weight-и-hook-delete-policy)

**Репозитории и Registry**
- [Q29. Почему helm search repo не видит новую версию chart?](#q29-как-работать-с-helm-repository)
- [Q30. (!) Почему обычный ресурс остался после helm uninstall?](#q30--что-такое-oci-registry-для-helm)

**Типы chart-ов**
- [Q31. (!) Почему helm install не принимает chart с type: library?](#q31--в-чём-разница-между-application-chart-и-library-chart)

**Тестирование**
- [Q32. (!) Почему helm lint --strict прошёл, а API Kubernetes отклонил ресурс?](#q32--как-тестировать-helm-charts)
- [Q33. Почему helm upgrade не обновил CRD из каталога crds/?](#q33-что-такое-helm-lint-и-когда-его-применять)

**Секреты**
- [Q34. (!) Почему --reuse-values не применил новые defaults chart?](#q34--как-управлять-секретами-в-helm)

**GitOps и интеграции**
- [Q35. (!) Почему Pod читают старое значение после обновления ConfigMap?](#q35--как-helm-интегрируется-с-argocd-и-gitops)

**Best Practices**
- [Q36. (!) Почему Kubernetes отклонил label, составленный из имени release и chart?](#q36--какие-best-practices-применяются-при-разработке-helm-charts)

**OCI Registry и хранение чартов**
- [Q37. Почему путь для helm push не совпал с путём для установки?](#q37-что-такое-oci-registry-для-helm-и-как-с-ним-работать)
- [Q38. Почему helm package включил в архив лишние файлы?](#q38-chart-museum-vs-oci-registry--в-чём-разница-подходов)

**GitOps и интеграции**
- [Q39. Почему Helm вернул вручную изменённое поле к значению chart?](#q39-как-использовать-helm-в-gitops-с-argocd-и-applicationset)
- [Q40. Почему тестовое значение осталось в записи release после передачи через --set?](#q40-как-управлять-секретами-через-helm-secrets-плагин-с-sops)
- [Q41. Почему успешный post-renderer убрал Service из результата установки?](#q41-как-совместно-использовать-helm-и-kustomize)

**Тестирование и безопасность**
- [Q42. Почему ожидаемое изменение YAML сломало snapshot-тест chart?](#q42-как-писать-unit-тесты-для-helm-charts-с-helm-unittest)
- [Q43. Почему helm install --verify не прошёл с доверенным ключом издателя?](#q43-что-такое-helm-provenance-и-как-подписывать-чарты)

---

## Q1. (!) Почему `helm list` не показывает release из другого namespace?

<a id="q1--что-такое-helm-и-какие-задачи-он-решает"></a>

```bash
# Helm 4.3.3, стандартное хранилище release. Обе команды используют один kube-context и авторизованы.

helm install demo ./demo -n team-a
helm list -n team-b
# Команда вернула пустой список. Deployment demo в team-a доступен.
```

По умолчанию `helm list` ищет записи release в namespace команды. Используйте `helm list -n team-a` для этого release или `helm list -A` для поиска по всем namespace, если хватает прав. При стандартном storage driver запись release хранится в Secret его namespace. Helm считывает эту запись отдельно от ресурсов приложения.

**`Helm`** — пакетный менеджер для Kubernetes: то же, чем `apt`/`yum` являются для Linux или `npm` для Node.js, но для кластера. Без Helm типичное приложение — это десяток разрозненных YAML-файлов (Deployment, Service, Ingress, ConfigMap, HPA…), которые нужно вручную редактировать под каждое окружение и применять по одному. Helm превращает их в один параметризуемый, версионируемый пакет.

**Какие проблемы это снимает:**

- **Упаковка** — собирает множество разрозненных Kubernetes-манифестов в единый артефакт (`chart`), который ставится одной командой.
- **Параметризация** — одни и те же шаблоны под разные окружения настраиваются через `values.yaml`, без правки самих манифестов.
- **Версионирование.** Установка и обновления создают ревизии. Предел хранения задаёт `--history-max`.
- **Откат.** `helm rollback` использует сохранённую ревизию и пытается вернуть состояние ресурсов, которыми управляет Helm.
- **Управление зависимостями** — chart может тянуть за собой другие chart-ы (PostgreSQL, Redis и т.д.), как пакет тянет свои библиотеки.
- **Воспроизводимость.** Фиксируйте версии chart и зависимостей, values и входы рендера. Результат может зависеть от возможностей кластера и вызовов `lookup`.

```bash
# Установить chart из репозитория
helm install my-app bitnami/nginx --values prod-values.yaml

# Обновить
helm upgrade my-app bitnami/nginx --values prod-values.yaml

# Откатить
helm rollback my-app 2
```

---

## Q2. (!) Почему установка chart останавливается после добавления зависимости в `Chart.yaml`?

<a id="q2--что-такое-helm-chart"></a>

```text
Helm 4.3.3. Валидный application chart worker версии 1.0.0 находится рядом с родительским chart.

app/Chart.yaml → dependencies: worker 1.0.0, repository: file://../worker
app/charts/ → пусто; condition и tags отсутствуют
helm install app ./app → found in Chart.yaml, but missing in charts/ directory
```

`Chart.yaml` объявляет зависимость. Helm проверяет, что её содержимое доступно в `charts/`, и прерывает эту установку до применения манифестов. Для сценария подойдёт `helm dependency update ./app`, затем повторная установка. С `Chart.lock` используют `helm dependency build ./app`, чтобы восстановить закреплённые версии. Когда нужно скачать зависимости прямо перед install, есть `--dependency-update`.

**`Chart`** — пакет приложения для Kubernetes: директория (или `.tgz` архив) с фиксированной структурой, где лежат шаблоны манифестов и метаданные. По сути chart — это не сами манифесты, а «рецепт» того, как их собрать.

Ключевая идея — **разделение шаблона и данных**: шаблоны (`templates/`) описывают форму манифестов с «дырками», а `values.yaml` заполняет эти дырки конкретными значениями. При рендеринге Helm подставляет values в Go-шаблоны и получает финальные YAML-манифесты, которые и уходят в кластер.

**Жизненный цикл chart:**
1. Разработчик создаёт chart с шаблонами.
2. Chart публикуется в репозиторий (HTTP-репозиторий или OCI-реестр).
3. `helm install` рендерит шаблоны и применяет результат к кластеру → возникает `Release` (установленный экземпляр).
4. `helm upgrade` обновляет release и инкрементирует `revision`.
5. История каждой ревизии хранится прямо в кластере — как Kubernetes Secret в namespace релиза, поэтому откат не требует доступа к исходному chart.

---

## Q3. Почему установка, работавшая с Helm 2, получает `Forbidden` в Helm 3?

<a id="q3-чем-helm-3-отличается-от-helm-2"></a>

```text
Миграция на Helm 3. Namespace уже существует, chart создаёт Deployment. Права не менялись.

Helm 2: у service account Tiller есть create deployments в namespace demo.
Helm 3: kubeconfig указывает на пользователя dev. Он может читать Deployment, но не создавать.
API возвращает: deployments.apps is forbidden: User "dev" cannot create resource "deployments".
```

Начиная с Helm 3 клиент напрямую обращается к Kubernetes API. В Helm 2 этим занимался серверный компонент Tiller.

| Аспект | Helm 2 | Helm 3 |
|---|---|---|
| **Серверный компонент** | `Tiller` (pod в кластере) | Нет — только client |
| **Безопасность** | Tiller имел широкие права RBAC | Права ограничены правами пользователя |
| **Хранение state** | ConfigMap в `kube-system` | Secret в namespace релиза |
| **CRD** | Устанавливались вместе с chart | Отдельный lifecycle через `crds/` директорию |
| **Namespace scope** | Release глобальный | Release привязан к namespace |
| **Схема values** | Нет валидации | `values.schema.json` — JSON Schema валидация |
| **Команды** | `helm delete`, `helm fetch` | `helm uninstall`, `helm pull` |

В Helm 2 объекты создавал Tiller с правами своего service account. В Helm 3 и 4 к API напрямую обращается клиент с правами из kubeconfig. В сценарии этих прав не хватает для создания Deployment. Стандартный драйвер хранения поменял ConfigMap Tiller на Secret в namespace release. Для диагностики сопоставьте права обеих учётных записей и дайте установщику минимальный набор нужных прав. [Миграция с Helm 2](https://helm.sh/docs/v3/topics/v2_v3_migration/)

---

## Q4. Почему Helm не может откатить release на старую ревизию?

<a id="q4-что-такое-release-в-контексте-helm"></a>

```text
Helm 4.3.3. Успешные обновления шли последовательно, история вручную не редактировалась.

helm upgrade demo ./chart -n demo --history-max 3   # на каждом upgrade
helm history demo -n demo                         # ревизии 5, 6, 7
helm rollback demo 4 -n demo                       # release has no 4 version
```

При сохранении новой ревизии Helm ограничивает историю через `--history-max`. В этом сценарии ревизия 4 уже удалена. `helm history --max` ограничивает только вывод, а `--history-max 0` отключает ограничение хранения на операции. Успешный rollback создаёт новую ревизию на основе сохранённой, поэтому номер ревизии продолжает расти.

**`Release`** — это конкретный установленный экземпляр chart в кластере. Разница важна: **chart** — это шаблон («рецепт»), а **release** — то, что реально развёрнуто из этого рецепта с конкретными values. Один chart порождает столько releases, сколько раз вы его установили.

- Один chart можно установить много раз под разными именами — это будут независимые releases (например, два инстанса Redis в одном namespace).
- Каждый `helm upgrade` не перезаписывает release «на месте», а добавляет новую `revision` поверх предыдущих — отсюда и возможность отката.
- При стандартном storage driver данные каждой ревизии хранятся как Kubernetes `Secret` типа `helm.sh/release.v1` в namespace релиза. Запись отражает историю Helm. Состояние живых объектов может отличаться от сохранённого рендера.
- Чтобы история не росла бесконечно, число хранимых ревизий ограничено флагом `--history-max` (по умолчанию 10).

```bash
helm list                    # Список releases в текущем namespace
helm list -A                 # Все releases во всех namespaces
helm history my-app          # История ревизий release
helm status my-app           # Текущий статус release
```

---

## Q5. (!) Почему YAML внутри chart не стал ресурсом Kubernetes?

<a id="q5--какова-структура-директорий-helm-chart"></a>

```text
Helm 4.3.3. YAML корректен, файлы не исключены через .helmignore. Сценарий ниже относится к обычному
ConfigMap.

demo/
├── Chart.yaml
├── extras/config.yaml            # ConfigMap с именем extra
└── templates/deployment.yaml
helm install demo ./demo → success
helm get manifest demo → только Deployment
```

Helm упаковывает `extras/config.yaml` как обычный файл chart. Чтобы получить обычный ресурс release, поместите манифест в `templates/` или явно сформируйте его из файла через шаблон. У `crds/`, зависимостей и hooks свои правила.

```
my-chart/
├── Chart.yaml          # Метаданные chart (имя, версия, описание)
├── values.yaml         # Значения по умолчанию
├── values.schema.json  # JSON Schema для валидации values (опционально)
├── charts/             # Зависимые chart-ы (subcharts)
├── crds/               # Custom Resource Definitions (Helm 3 и 4)
├── templates/          # Шаблоны Kubernetes-манифестов
│   ├── _helpers.tpl    # Named templates (вспомогательные функции)
│   ├── NOTES.txt       # Сообщение после установки
│   ├── deployment.yaml
│   ├── service.yaml
│   ├── ingress.yaml
│   ├── configmap.yaml
│   └── hpa.yaml
└── .helmignore         # Паттерны файлов, исключаемых из packaging
```

**Как Helm читает эту структуру:**
- `templates/` — единственная директория, содержимое которой рендерится в манифесты и применяется к кластеру.
- Файлы в `templates/`, начинающиеся с `_` (например, `_helpers.tpl`), Helm НЕ превращает в манифесты — это библиотека вспомогательных named templates, которую подключают остальные шаблоны.
- `charts/` и `crds/` обрабатываются особо: subcharts из `charts/` ставятся как зависимости, а CRD из `crds/` применяются раньше всего остального и без шаблонизации (чтобы кластер «узнал» новые ресурсы до того, как chart начнёт их создавать).
- `.helmignore` работает при чтении chart из директории. Исключённые файлы не попадают в `.tgz` при упаковке.

---

## Q6. (!) Почему изменение `appVersion` в `Chart.yaml` не сменило образ?

<a id="q6--что-содержит-файл-chartyaml"></a>

```text
Helm 4.3.3. Обычное обновление с теми же values. Pod template больше ни от каких метаданных chart не
зависит.

Chart.yaml: appVersion изменилось с "1.0.0" на "2.0.0".
values.yaml: image.tag осталось "1.0.0".
templates/deployment.yaml: image: "registry.example/demo:{{ .Values.image.tag }}"
helm list показывает APP VERSION 2.0.0.
```

Тег в манифесте берётся из `.Values.image.tag` и остаётся прежним. Чтобы `appVersion` повлиял на поле `image`, шаблон должен явно использовать `.Chart.AppVersion` при построении этого поля. `helm list` показывает новое значение `APP VERSION` из метаданных chart независимо от шаблона. [Поле appVersion](https://helm.sh/docs/topics/charts/#the-appversion-field)

`Chart.yaml` — обязательный «паспорт» chart: его метаданные, версия и список зависимостей. Без него директория не считается chart-ом.

```yaml
apiVersion: v2                    # v2 для Helm 3 и 4
name: my-app                      # Имя chart
description: My application       # Описание
type: application                 # application или library
version: 1.2.3                    # Версия самого chart (SemVer)
appVersion: "2.0.0"               # Версия приложения (информационно)
keywords:
  - java
  - spring-boot
home: https://example.com
sources:
  - https://github.com/org/my-app
maintainers:
  - name: Team Name
    email: team@example.com
dependencies:
  - name: postgresql
    version: "13.x.x"
    repository: "https://charts.bitnami.com/bitnami"
    condition: postgresql.enabled
```

**Главное, что путают на собеседовании, — две версии:**
- `version` — версия **самого chart** (его шаблонов и логики). Её бампают, когда меняется устройство chart, и именно по ней Helm разрешает зависимости (SemVer).
- `appVersion` обозначает версию приложения внутри chart. Это метаданные об упакованном приложении. Связь с образом возникает только по правилам самого шаблона.
- `type: library` — chart без собственных манифестов, только набор named templates; такой chart нельзя установить, его лишь подключают как зависимость.

---

## Q7. Как Helm сливает вложенные словари и списки из values?

<a id="q7-что-такое-файл-valuesyaml-и-как-он-используется"></a>

```yaml
# Helm 4.3.3. Шаблон печатает toYaml .Values.config. Рендер выполняют с -f override.yaml.

# values.yaml
config:
  limits: {cpu: "100m", memory: "128Mi"}
  endpoints: [api, health]
# override.yaml (отдельный файл)
config:
  limits: {cpu: "200m"}
  endpoints: [metrics]
```

Итоговый `config.limits` содержит `cpu: "200m"` и `memory: "128Mi"`. Словари объединяются по ключам, список `endpoints` целиком заменяется на `[metrics]`. Это касается обычного coalescing Helm. Поэлементное объединение списка нужно проектировать явно, например хранить настройки как map по имени.

`values.yaml` — набор значений **по умолчанию**, которыми заполняются шаблоны. Это «панель настроек» chart: всё, что пользователь должен иметь возможность поменять, выносится сюда, а в шаблонах подставляется через объект `.Values`. При установке эти дефолты можно переопределить (см. Q20), но без переопределения chart должен корректно ставиться как есть.

```yaml
# values.yaml
replicaCount: 2

image:
  repository: myregistry/my-app
  tag: "1.0.0"
  pullPolicy: IfNotPresent

service:
  type: ClusterIP
  port: 8080

resources:
  requests:
    cpu: 100m
    memory: 256Mi
  limits:
    cpu: 500m
    memory: 512Mi

ingress:
  enabled: false
  host: ""
```

В шаблоне:
```yaml
# templates/deployment.yaml
spec:
  replicas: {{ .Values.replicaCount }}
  template:
    spec:
      containers:
        - image: "{{ .Values.image.repository }}:{{ .Values.image.tag }}"
```

---

## Q8. Почему после переноса helper в `templates/helper.yaml` появился лишний ресурс?

<a id="q8-что-такое-файл-_helperstpl"></a>

```yaml
# В Helm 4.3.3 файл переименовали из templates/_helpers.tpl, содержимое не меняли. Остальные шаблоны
# по-прежнему вызывают demo.shortName.

{{- define "demo.shortName" -}}demo{{- end }}
---
apiVersion: v1
kind: ConfigMap
metadata:
  name: helper-preview
data: {}
```

Текст вне `define` стал выводом обычного файла `templates/helper.yaml`, поэтому Kubernetes получил отдельный ConfigMap. Пустой `data` допустим. Если файл содержит одни `define` и пробельные символы, само отсутствие `_` ресурс не создаёт.

`_helpers.tpl` — место для **named templates**: переиспользуемых кусков шаблона, которые объявляются один раз и вызываются из разных манифестов. Это аналог функций — чтобы не дублировать одну и ту же логику генерации имён и labels по всем `*.yaml`. Имя файла начинается с `_`, поэтому Helm не рендерит из него отдельный манифест, а трактует как библиотеку.

Классический пример ниже: хелперы для имени chart, полного имени ресурса и общего набора labels.

```yaml
{{/*
Expand the name of the chart.
*/}}
{{- define "my-app.name" -}}
{{- default .Chart.Name .Values.nameOverride | trunc 63 | trimSuffix "-" }}
{{- end }}

{{/*
Create a default fully qualified app name.
*/}}
{{- define "my-app.fullname" -}}
{{- if .Values.fullnameOverride }}
{{- .Values.fullnameOverride | trunc 63 | trimSuffix "-" }}
{{- else }}
{{- $name := default .Chart.Name .Values.nameOverride }}
{{- printf "%s-%s" .Release.Name $name | trunc 63 | trimSuffix "-" }}
{{- end }}
{{- end }}

{{/*
Common labels
*/}}
{{- define "my-app.labels" -}}
helm.sh/chart: {{ printf "%s-%s" .Chart.Name .Chart.Version | replace "+" "_" | trunc 63 | trimAll "-_." | quote }}
app.kubernetes.io/name: {{ include "my-app.name" . }}
app.kubernetes.io/instance: {{ .Release.Name }}
app.kubernetes.io/managed-by: {{ .Release.Service }}
{{- end }}
```

Использование в шаблоне:
```yaml
metadata:
  name: {{ include "my-app.fullname" . }}
  labels:
    {{- include "my-app.labels" . | nindent 4 }}
```

---

## Q9. Почему изменение `NOTES.txt` сорвало рендер chart?

<a id="q9-что-такое-notestxt-в-helm-chart"></a>

```gotemplate
{{/* Helm 4.3.3. Изменение ограничено строкой ниже. В chart нет ни одного объявления с именем demo.missing. */}}

# templates/NOTES.txt
Проверить приложение: kubectl get svc {{ include "demo.missing" . }}
```

Helm разбирает и исполняет `NOTES.txt` вместе с шаблонами. `include` с отсутствующим именем приводит к ошибке рендера. В сценарии обычные ресурсы ещё не созданы. Установку CRD из `crds/` надо учитывать отдельно, поскольку она может предшествовать рендеру.

`NOTES.txt` — шаблон сообщения, которое Helm печатает в консоль после успешного `install`/`upgrade`. Это «инструкция на выходе»: как достучаться до только что развёрнутого приложения. Файл шаблонизируется так же, как манифесты (имеет доступ к `.Values`, `.Release` и хелперам), поэтому подсказку можно подстроить под реально применённую конфигурацию — например, показать публичный URL, если включён Ingress, и команду `port-forward`, если нет.

```
{{- if .Values.ingress.enabled }}
Приложение доступно по адресу: https://{{ .Values.ingress.host }}
{{- else }}
Для доступа к приложению выполните:
  kubectl port-forward svc/{{ include "my-app.fullname" . }} 8080:{{ .Values.service.port }}
  Затем откройте: http://localhost:8080
{{- end }}
```

---

## Q10. (!) Почему `helm upgrade` завершился до готовности Pod?

<a id="q10--какие-основные-команды-helm-cli-вы-знаете"></a>

```bash
# Helm 4.3.3. В chart один Deployment, hooks отсутствуют. Переменные окружения и конфигурация Helm
# стандартные.

helm upgrade demo ./demo -n demo
# Exit 0. Сразу после этого Deployment имеет 0 из 2 готовых реплик.
```

В Helm 4.3.3 обычное обновление без `--wait` использует `hookOnly`. Helm ждёт hooks, если они есть, и может ждать установления CRD при install. Готовность обычного Deployment по этому пути не проверяется. `--wait` выбирает `watcher`, `--wait=legacy` включает прежнюю реализацию ожидания. Для обычных Job при ожидании нужен `--wait-for-jobs`. В Helm 3 `--wait` был булевым флагом. Успех ожидания говорит о проверяемой готовности ресурсов Kubernetes, проверку сценария приложения проводят отдельно.

Удобно держать в голове по группам — команды делятся ровно на то, с чем работают: **релизы** в кластере, **chart-ы** локально и **репозитории/реестры** как источники chart-ов.

```bash
# Управление релизами
helm install <name> <chart>        # Установить
helm upgrade <name> <chart>        # Обновить (или установить с --install)
helm rollback <name> [revision]    # Откатить
helm uninstall <name>              # Удалить
helm list [-A]                     # Список релизов
helm status <name>                 # Статус релиза
helm history <name>                # История ревизий

# Работа с chart-ами
helm create <name>                 # Создать scaffold chart
helm package <dir>                 # Упаковать в .tgz
helm lint <dir>                    # Проверить синтаксис
helm template <name> <chart>       # Рендер шаблонов без установки
helm show values <chart>           # Показать values chart
helm show chart <chart>            # Показать Chart.yaml

# Репозитории
helm repo add <name> <url>         # Добавить репозиторий
helm repo update                   # Обновить индекс репозиториев
helm repo list                     # Список репозиториев
helm search repo <keyword>         # Поиск по репозиториям
helm search hub <keyword>          # Поиск на Artifact Hub

# OCI / pull
helm pull <chart>                  # Скачать chart архив
helm push <chart.tgz> oci://...    # Публикация в OCI registry
```

---

## Q11. (!) Почему после прерванного `helm upgrade` новый upgrade отклоняется?

<a id="q11--как-установить-обновить-и-откатить-релиз"></a>

```text
Helm 4.3.3. Первый клиент принудительно завершился в процессе ожидания. Параллельного процесса обновления
сейчас нет.

helm history demo -n demo → 5 deployed, 6 pending-upgrade
helm upgrade demo ./demo -n demo
Error: UPGRADE FAILED: another operation (install/upgrade/rollback) is in progress
Старые Pod продолжают обслуживать запросы.
```

Helm сохраняет новую ревизию со статусом `pending-upgrade` до завершения применения. Если клиент оборвался, запись может остаться в этом статусе. Следующий upgrade её видит и прекращает работу. Работающие Pod показывают только состояние приложения. Сначала проверьте `helm status`, `helm history` и фактически применённые ресурсы. Когда активной операции точно нет и рабочая ревизия сохранилась, рассмотрите `helm rollback` на неё с ожиданием готовности. Результат зависит от уже применённых изменений.

```bash
# Установка
helm install my-app ./my-chart \
  --namespace production \
  --create-namespace \
  --values prod-values.yaml \
  --set image.tag=1.2.3

# Helm 4.3.3. Установить при отсутствии release, иначе обновить
helm upgrade --install my-app ./my-chart \
  --namespace production \
  --values prod-values.yaml \
  --set image.tag=1.3.0 \
  --rollback-on-failure \
  --timeout 5m

# Просмотр истории
helm history my-app -n production

# Откат на конкретную ревизию
helm rollback my-app 3 -n production --wait --timeout 5m

# Откат на предыдущую ревизию
helm rollback my-app -n production
```

- `upgrade --install` выбирает install или upgrade. Повтор с теми же входами может создать новую ревизию, повторно выполнить hooks или заново вычислить шаблон. Идемпотентность внешних эффектов обеспечивают сами операции.
- Для upgrade в Helm 4 используется `--rollback-on-failure`. В Helm 3 эквивалентный флаг `--atomic`. В Helm 4 при первоначальном install тот же флаг запускает удаление неудачной установки. При upgrade с ним по умолчанию включается стратегия ожидания `watcher`, если стратегию явно не задали.
- Без автоматического отката завершившийся ошибкой upgrade может оставить часть ресурсов обновлёнными. Helm пытается зафиксировать статус `failed`. При внезапном прерывании возможен `pending-upgrade`. Откат тоже может завершиться ошибкой, а миграции, изменения данных, CRD и побочные эффекты hooks автоматически не обращаются.
- Откат берёт манифест из сохранённой ревизии, доступ к исходному chart для этого не требуется. Без номера выбирается предыдущая ревизия. При разборе сбоя укажите конкретную проверенную ревизию явно. [Helm upgrade](https://helm.sh/docs/helm/helm_upgrade/) и [Helm rollback](https://helm.sh/docs/helm/helm_rollback/).

---

## Q12. Почему `lookup` не видит ConfigMap при локальном рендере?

<a id="q12-как-просмотреть-сгенерированные-манифесты-перед-установкой"></a>

```gotemplate
{{/* В namespace demo ConfigMap settings содержит region: eu. У пользователя есть право читать его, но
команда запущена в клиентском режиме Helm 4.3.3. */}}

{{- $cm := lookup "v1" "ConfigMap" "demo" "settings" }}
{{- with $cm }}
region: {{ .data.region | quote }}
{{- end }}
{{/* Запуск: helm template demo ./demo -n demo --dry-run=client */}}
```

При `--dry-run=client` вызов `lookup` не читает API, и `with` пропускает пустой результат. Для чтения реального ConfigMap используйте `--dry-run=server` с подходящим kube-context и RBAC. Отсутствующий объект возвращает пустой результат, ошибка доступа при онлайн-рендере прерывает шаблонизацию.

Обычный `helm template` выполняет клиентский рендер с локальными capabilities. `--dry-run=server` разрешает обращение к кластеру, включая `lookup`. Такой режим не применяет ресурсы и сам по себе не равен прогону манифестов через admission. Для этой проверки используйте отдельный серверный dry-run Kubernetes (Q32).

```bash
# Рендер шаблонов без установки в кластер
helm template my-app ./my-chart \
  --values prod-values.yaml \
  --set image.tag=1.2.3

# Онлайн-рендер с доступом к API, без сохранения release
helm install my-app ./my-chart \
  --dry-run=server \
  --values prod-values.yaml

# Дополнительная диагностика CLI
helm install my-app ./my-chart --debug --dry-run

# Посмотреть values конкретного релиза
helm get values my-app
helm get values my-app --all    # Включая значения по умолчанию
helm get manifest my-app        # Финальные манифесты установленного релиза
```

---

## Q13. Почему `helm diff upgrade` показывает пустой diff после ручной правки?

<a id="q13-как-работает-команда-helm-diff"></a>

```text
Установлен плагин helm-diff. Сравнение выполняют в обычном двухстороннем режиме, без --three-way-merge и
без соответствующей переменной окружения.

Ревизия 7: Deployment demo, replicas: 2.
Изменение вручную: replicas: 3. HPA и другие писатели отсутствуют.
Предлагаемый рендер: replicas: 2, совпадает с сохранённым манифестом.
helm diff upgrade demo ./demo -n demo → пустой diff.
```

Обычный diff использует сохранённый рендер release и новый рендер. Оба содержат `replicas: 2`. Для учёта live-состояния в расчёте предусмотрен `--three-way-merge`. Доступ к API для чтения записи release сам по себе не делает сравнение трёхсторонним.

`helm diff` является отдельным плагином. Кроме `upgrade` у него есть сравнение ревизий, а вывод можно использовать при ревью запланированных изменений. [Документация helm-diff](https://github.com/databus23/helm-diff)

```bash
# Diff между текущим релизом и новыми values/chart
helm diff upgrade my-app ./my-chart \
  --values prod-values.yaml \
  --set image.tag=1.3.0

# Diff между ревизиями
helm diff revision my-app 3 4
```

Принимайте diff как прогноз для указанных chart, values и режима сравнения. Для Argo CD смотрите также его собственное сравнение desired и live.

---

## Q14. (!) Почему после рендера две строки YAML слились?

<a id="q14--какой-синтаксис-используется-в-helm-templates"></a>

```gotemplate
{{/* .Values.enabled равно true. Ниже весь фрагмент data из шаблона ConfigMap. */}}

data:
  mode: "demo"
  {{- if .Values.enabled -}}
  region: "eu"
  {{- end }}
```

Дефис слева у `if` удаляет перевод строки после `mode`. Дефис справа удаляет перевод строки и отступ перед `region`. При истинном условии получится `mode: "demo"region: "eu"`. Для этого примера оставьте `{{- if .Values.enabled }}` без правой обрезки.

Helm рендерит шаблоны на движке **Go `text/template`**, расширенном библиотекой функций `Sprig`. Конструкции пишутся внутри `{{ }}`: всё, что снаружи, остаётся текстом как есть, а внутри — выполняется логика и подстановка значений. Это важно понимать: Helm работает с YAML как с обычным текстом, он не «понимает» структуру YAML, поэтому за корректность отступов отвечаете вы (отсюда `nindent` и аккуратность с `-`).

Минимальный набор, который надо знать наизусть:

```yaml
# Подстановка значения
{{ .Values.replicaCount }}

# Убрать лишние пробелы/переносы строк
{{- .Values.replicaCount -}}

# Условие
{{- if .Values.ingress.enabled }}
# yaml блок
{{- end }}

# Цикл по списку
{{- range .Values.env }}
- name: {{ .name }}
  value: {{ .value | quote }}
{{- end }}

# Цикл по map (ключ-значение)
{{- range $key, $value := .Values.annotations }}
{{ $key }}: {{ $value | quote }}
{{- end }}

# Область видимости with
{{- with .Values.resources }}
resources:
  {{- toYaml . | nindent 2 }}
{{- end }}

# Вызов named template
{{- include "my-app.labels" . | nindent 4 }}

# Переменная
{{- $name := include "my-app.fullname" . }}
```

Пустые строки между ключами YAML обычно допустимы. Используйте обрезку с учётом соседних строк и проверяйте итоговый отступ через `helm template`. [Управляющие конструкции Helm](https://helm.sh/docs/chart_template_guide/control_structures/)

---

## Q15. (!) Почему второй release того же chart конфликтует с первым?

<a id="q15--как-использовать-встроенные-объекты-values-release-chart"></a>

```text
Helm 4.3.3. Оба release ставятся в один namespace demo, первый уже успешно установлен. Флаг
--take-ownership не задан.

helm install blue ./demo -n demo
helm install green ./demo -n demo
Оба рендера содержат Service: metadata.name = "backend".
В шаблоне name: backend. Других конфликтующих ресурсов нет.
```

Объект с теми же kind, namespace и именем уже принадлежит release `blue`. Используйте имя, зависящее от `.Release.Name`, для ресурсов каждого release и согласуйте ссылки на него. У ресурсов уровня кластера namespace в идентичности отсутствует.

| Объект | Поля | Пример |
|---|---|---|
| `.Values` | Итоговые merged values | `.Values.image.tag` |
| `.Release` | Метаданные релиза | `.Release.Name`, `.Release.Namespace`, `.Release.Revision` |
| `.Chart` | Содержимое Chart.yaml | `.Chart.Name`, `.Chart.Version`, `.Chart.AppVersion` |
| `.Files` | Доступ к файлам в chart | `.Files.Get "config.ini"` |
| `.Capabilities` | Возможности кластера | `.Capabilities.KubeVersion.Major` |
| `.Template` | Текущий шаблон | `.Template.Name`, `.Template.BasePath` |

Все они — это «контекст рендеринга», доступный через корневую точку `.`. Делятся по источнику данных: `.Values` приходит из values-файлов и `--set`, `.Release` и `.Chart` — это рантайм-факты о текущей установке (имя, namespace, номер ревизии, версия chart). Частая ловушка: внутри `range`/`with` точка `.` меняет смысл на элемент цикла, и чтобы добраться до глобальных объектов, используют корневой контекст `$` (например, `$.Release.Name`).

```yaml
metadata:
  name: {{ .Release.Name }}-{{ .Chart.Name }}
  namespace: {{ .Release.Namespace }}
  labels:
    app.kubernetes.io/version: {{ .Chart.AppVersion | quote }}
    helm.sh/chart: {{ printf "%s-%s" .Chart.Name .Chart.Version | replace "+" "_" | trunc 63 | trimAll "-_." | quote }}
```

---

## Q16. Почему `.Values` внутри `range` перестало давать значение из корня?

<a id="q16-как-использовать-управляющие-конструкции-if-range-with"></a>

```gotemplate
{{/* В корне .Values.region равно eu. Каждый элемент .Values.items содержит собственный вложенный Values, в
котором region равен пустой строке. */}}

# items: [{name: worker, Values: {region: ""}}]
outside: {{ .Values.region | quote }}
{{- range .Values.items }}
inside: {{ .Values.region | quote }}
{{- end }}
```

Вне `range` точка указывает на контекст chart, внутри на текущий элемент. Поэтому `outside` получает `eu`, а `inside` читает пустой `region` из `Values` элемента. Для доступа к корню в этом шаблоне используйте `$.Values.region`.

Три рабочие лошадки шаблонов, и у каждой своя роль:

- **`if`** — условный вывод блока (плюс `else if`/`else`). Решает, попадёт ли кусок манифеста в результат.
- **`range`** — цикл по списку или map; генерирует повторяющиеся куски (env-переменные, тома, правила Ingress).
- **`with`** — сужает scope: внутри блока точка `.` указывает на переданный объект, поэтому не нужно каждый раз писать длинный путь. Бонус: `with` пропускает блок целиком, если значение пустое/`nil` — удобно для опциональных секций.

```yaml
# if / else if / else
{{- if eq .Values.service.type "LoadBalancer" }}
  loadBalancerIP: {{ .Values.service.loadBalancerIP }}
{{- else if eq .Values.service.type "NodePort" }}
  nodePort: {{ .Values.service.nodePort }}
{{- else }}
  # ClusterIP — ничего дополнительного
{{- end }}

# Логические операторы: and, or, not
{{- if and .Values.ingress.enabled .Values.ingress.tls }}
  # TLS настроен
{{- end }}

# range по списку
env:
{{- range .Values.extraEnv }}
  - name: {{ .name }}
    value: {{ .value | quote }}
{{- end }}

# with — изменяет scope на указанный объект, пропускает блок если nil/empty
{{- with .Values.nodeSelector }}
nodeSelector:
  {{- toYaml . | nindent 2 }}
{{- end }}
```

---

## Q17. (!) Почему helper родительского chart изменил вывод subchart?

<a id="q17--что-такое-named-templates-и-функция-include"></a>

```gotemplate
{{/* Helm 4.3.3. До добавления родительского определения worker выводил child. После него тот же вызов в
worker выдаёт parent. */}}

{{/* charts/worker/templates/_helpers.tpl */}}
{{ define "labels.owner" }}child{{ end }}
{{/* templates/_helpers.tpl родителя, добавлен при обновлении */}}
{{ define "labels.owner" }}parent{{ end }}
{{/* шаблон ConfigMap в worker */}}
owner: {{ include "labels.owner" . | quote }}
```

Имена named templates глобальны для родителя и его зависимостей. Helm 4.3.3 сортирует пути шаблонов перед разбором. В этой конфигурации определение родителя разобрано после определения `worker` и заменяет его. Не полагайтесь на порядок при проектировании reusable chart. Дайте helper уникальный префикс, например `worker.v1.labels`. [Движок Helm 4.3.3](https://github.com/helm/helm/blob/v4.3.3/pkg/engine/engine.go)

**Named template** — это «функция» в мире Helm-шаблонов: именованный блок, объявленный через `define`, который потом вызывают из разных мест. Их выносят в `_helpers.tpl`, чтобы не копипастить одну и ту же генерацию имён и labels. Вызывают named template двумя способами — `include` или `template`, и здесь кроется частый вопрос на собеседовании (см. Q18): **на практике почти всегда используют `include`**.

Причина — в том, что named template принимает **контекст** вторым аргументом (обычно `.`), и `include` возвращает результат как **строку**, к которой можно применить pipe-функции. Именно это позволяет писать `include "..." . | nindent 4` и корректно расставлять отступы при вставке блока в YAML.

```yaml
# В _helpers.tpl
{{- define "my-app.selectorLabels" -}}
app.kubernetes.io/name: {{ include "my-app.name" . }}
app.kubernetes.io/instance: {{ .Release.Name }}
{{- end }}

# Фрагмент spec в Deployment
spec:
  selector:
    matchLabels:
      {{- include "my-app.selectorLabels" . | nindent 6 }}
  template:
    metadata:
      labels:
        {{- include "my-app.selectorLabels" . | nindent 8 }}
```

Один helper используется с отступами в 6 и 8 пробелов. `include` возвращает строку, и `nindent` добавляет в неё перевод строки и нужный отступ.

---

## Q18. Почему `template` с `nindent` не выровнял YAML?

<a id="q18-в-чём-разница-между-include-и-template"></a>

```gotemplate
{{/* Helper выводит две строки без отступа и не читает переданный контекст. Вставка находится под metadata. */}}

{{ define "demo.labels" }}team: platform
component: api{{ end }}
metadata:
  labels: {{ template "demo.labels" . | nindent 4 }}
```

`template` пишет сразу в поток, а пайплайн после имени вычисляет аргумент контекста. В этом фрагменте `nindent 4` получает `.` вместо текста helper, что приводит к ошибке типа до разбора YAML. С `include` пайплайн получает отрендеренную строку. Для двух строк нужен `{{- include "demo.labels" . | nindent 4 }}` после `labels:`.

Обе вызывают один named template, но `template` — это встроенная конструкция Go-шаблонов, которая печатает результат прямо в поток, а `include` — добавленная Helm обёртка, которая тот же результат **возвращает строкой**. Отсюда вся разница:

| Функция | Возвращает значение | Pipe | Рекомендуется |
|---|---|---|---|
| `template "name" .` | Нет (выводит напрямую) | Вычисляет контекст вызова | Когда готовый вывод можно вставить напрямую |
| `include "name" .` | Да (строка) | Да | Да |

```yaml
# template — нельзя применить nindent, trim и т.д.
labels:
  {{ template "my-app.labels" . }}   # Проблема с отступами

# include — pipe позволяет корректно форматировать YAML
labels:
  {{- include "my-app.labels" . | nindent 2 }}
```

Для многострочного YAML используйте `include` и подбирайте отступ по месту вставки. [Named templates](https://helm.sh/docs/chart_template_guide/named_templates/)

---

## Q19. Почему `default` заменил значение `0` в шаблоне?

<a id="q19-какие-встроенные-функции-helm-templates-часто-используются"></a>

```gotemplate
{{/* timeout в values задан именно числом. Schema разрешает 0, чтобы отключить таймаут. */}}

{{/* values.yaml: timeout: 0 */}}
data:
  timeout: {{ .Values.timeout | default 30 | quote }}
```

`default` считает числовой `0` пустым, как и `false`, пустую строку и пустые коллекции. В этом случае получится строка `"30"`. Если ноль является допустимым значением, проверяйте наличие ключа через `hasKey` или задайте fallback в `values.yaml` и проверяйте тип через schema.

Функции применяются через pipe (`|`) — слева значение, справа функция, результат можно гонять по цепочке. Большинство приходит из библиотеки `Sprig`, несколько (`toYaml`, `include`, `tpl`) добавляет сам Helm. Сгруппировать стоит так: **форматирование строк** (`quote`, `trunc`), **сериализация структур** (`toYaml`, `toJson`), **подстановка дефолтов** (`default`) и **отступы** (`indent`/`nindent`). Самые ходовые из них:

```yaml
# Строковые
{{ .Values.name | upper }}             # MY-APP
{{ .Values.name | lower }}             # my-app
{{ .Values.name | trim }}              # убрать пробелы
{{ .Values.name | quote }}             # "my-app" (кавычки)
{{ .Values.name | trunc 63 }}          # Обрезать до 63 символов
{{ printf "%s-%s" .Release.Name .Chart.Name }}

# YAML
{{- toYaml .Values.resources | nindent 10 }}   # Конвертировать в YAML с отступами
{{- toJson .Values.config | quote }}            # Конвертировать в JSON

# Значение по умолчанию
{{ .Values.timeout | default 30 }}
{{ .Values.name | default .Chart.Name }}

# Условная логика
{{ ternary "yes" "no" .Values.enabled }}       # Тернарный оператор

# Base64
{{ "fixture-only" | b64enc }}
{{ .Values.encoded | b64dec }}

# Indent
{{ include "my-app.labels" . | indent 4 }}     # Добавить 4 пробела
{{ include "my-app.labels" . | nindent 4 }}    # + перенос строки перед
```

---

## Q20. (!) Как `--set` разобрал запятую в значении и точку в ключе?

<a id="q20--как-переопределить-values-при-установке-chart"></a>

```bash
# Команда передаёт выражение Helm одним аргументом благодаря одинарным кавычкам shell. .Values затем
# выводят через toYaml.

helm template demo ./demo --set 'message=red,extra.mode=blue'
# Ожидали значение message "red,extra.mode=blue".
```

Кавычки shell сохраняют один аргумент, а Helm всё равно разбирает его по грамматике `--set`. Запятая разделяет присваивания, точка в ключе создаёт вложенный путь. Результат соответствует `message: red` и `extra: {mode: blue}`. Используйте YAML values или `--set-literal 'message=red,extra.mode=blue'` в Helm 4.3.3. `--set-string` сохраняет строковый тип, но также разбирает запятые.

Дефолты из `values.yaml` переопределяют двумя путями, и выбор зависит от объёма и происхождения данных:

- **Файлами (`-f` / `--values`)** — для крупных, постоянных наборов настроек окружения (отдельный файл на dev/staging/prod). Хранятся в git, версионируются, читаемы.
- **Флагами (`--set` и его варианты)** — для точечных, динамических значений, которые приходят из пайплайна (чаще всего `image.tag=$COMMIT_SHA`).

```bash
# --set — одиночное значение (через точку для вложенных)
helm install my-app ./my-chart \
  --set image.tag=2.0.0 \
  --set replicaCount=3

# --set-string — принудительно строка (полезно для числоподобных значений)
helm install my-app ./my-chart \
  --set-string image.tag=1234567890ab

# --set-json — JSON-значение
helm install my-app ./my-chart \
  --set-json 'resources={"limits":{"cpu":"500m"}}'

# --values / -f — файл values (можно несколько)
helm install my-app ./my-chart \
  --values base-values.yaml \
  --values prod-override.yaml

# Список через запятую
helm install my-app ./my-chart \
  --set 'tolerations[0].key=dedicated,tolerations[0].value=gpu'
```

---

## Q21. Какой источник values побеждает при конфликте `-f` и `--set`?

<a id="q21-какой-приоритет-у-разных-источников-values"></a>

```bash
# Helm 4.3.3, первоначальный рендер без истории release. Все три источника задают строку по одному пути.

# values.yaml: image.tag = "base"
# prod.yaml:   image.tag = "prod"
helm template demo ./demo --set image.tag=ci -f prod.yaml
```

Итоговый тег `ci`: Helm сначала сливает values-файлы, потом обрабатывает флаги присваивания. Позиция `--set` относительно `-f` этого порядка не меняет.

Когда одно и то же значение задано в нескольких местах, побеждает источник «ближе к команде запуска». Порядок от низшего приоритета к высшему:

1. `values.yaml` внутри chart — базовые значения по умолчанию.
2. `values.yaml` родительского chart — перекрывает дефолты subchart (родитель «знает лучше»).
3. Файлы `--values`/`-f` — в порядке передачи, причём **каждый следующий файл перекрывает предыдущий**.
4. `--set` / `--set-string` / `--set-json` — самый высокий приоритет, бьёт всё остальное.

Внутри одного вида флага при конфликте побеждает последнее присваивание. Для разных семейств `--set*` порядок задаёт реализация CLI. В Helm 4.3.3 после файлов идут `--set-json`, `--set`, `--set-string`, `--set-file`, `--set-literal`. Избегайте смешанных присваиваний одному ключу. При upgrade отдельно учитывайте историю values (Q34). [Порядок слияния в Helm 4.3.3](https://github.com/helm/helm/blob/v4.3.3/pkg/cli/values/options.go)

---

## Q22. Почему subchart не видит настройку соседнего subchart?

<a id="q22-что-такое-глобальные-values-global"></a>

```yaml
# worker и api объявлены как application-зависимости без alias и import-values. В шаблоне api читают
# .Values.imageRegistry, default равен registry.example/api.

# values.yaml родителя
worker:
  imageRegistry: registry.example/shared
api:
  replicaCount: 2
```

Секция `worker` задаёт `.Values` этой зависимости. В `api` она не появляется, поэтому рендер использует свой default. Если обе зависимости должны читать общий реестр, договоритесь о `global.imageRegistry` в родительских values и используйте `.Values.global.imageRegistry` в обоих шаблонах.

**Проблема, которую решает `global`.** Обычно values subchart изолированы: родитель прокидывает их в одноимённую секцию, и каждый subchart видит только своё. Но есть настройки, общие для всех (реестр образов, imagePullSecrets, storageClass), — дублировать их в секции каждого subchart неудобно и легко рассинхронизировать. Секция `global` в `values.yaml` родителя автоматически видна **всем** subcharts через `.Values.global` — это единственный «общий канал» сверху вниз без явной переадресации.

```yaml
# Родительский values.yaml
global:
  imageRegistry: registry.company.com
  imagePullSecrets:
    - name: regcred
  storageClass: fast-ssd

postgresql:
  enabled: true
```

В subchart шаблоне:
```yaml
image: "{{ .Values.global.imageRegistry }}/{{ .Values.image.repository }}"
```

`global` передаётся сверху вниз. Запись `worker.global` относится к ветке `worker` и не делает настройку общей для его соседей. [Subcharts and Global Values](https://helm.sh/docs/chart_template_guide/subcharts_and_globals/)

---

## Q23. (!) Почему `condition` не отключил зависимость chart?

<a id="q23--как-управлять-зависимостями-между-chart-ами"></a>

```yaml
# Helm 4.3.3. В зависимом chart одноимённых флагов нет, CLI values не передали, tags не заданы.

# Chart.yaml
dependencies:
  - name: worker
    version: "1.0.0"
    repository: "file://../worker"
    condition: worker.enabled
# values.yaml (отдельный файл)
worker:
  enable: false
```

Helm ищет булево `worker.enabled`, а передали `worker.enable`. Отсутствующий путь не меняет состояние зависимости, и здесь она остаётся включённой. `worker.enabled: false` отключит её.

Зависимости (subcharts) позволяют не упаковывать инфраструктуру руками, а переиспользовать готовые chart-ы: вместо того чтобы писать свой Deployment для PostgreSQL, вы объявляете его зависимостью, и Helm разворачивает базу вместе с вашим приложением. Объявляются они списком `dependencies` в `Chart.yaml`:

```yaml
dependencies:
  - name: postgresql
    version: "13.2.x"
    repository: "https://charts.bitnami.com/bitnami"
    condition: postgresql.enabled      # Булев путь в родительских values
    tags:
      - database

  - name: redis
    version: "18.x.x"
    repository: "oci://registry-1.docker.io/bitnamicharts"
    condition: redis.enabled

  - name: common
    version: "2.x.x"
    repository: "https://charts.bitnami.com/bitnami"
```

```bash
# Скачать зависимости в charts/
helm dependency update ./my-chart

# Список зависимостей
helm dependency list ./my-chart
```

**Управление поведением зависимостей:**
- `condition` проверяет первый пригодный булев путь из списка. Валидное условие имеет приоритет над tags. При отсутствии пригодного пути действуют tags, а без выключающих настроек зависимость включена. [Chart dependencies](https://helm.sh/docs/topics/charts/#chart-dependencies)
- `tags` — групповой переключатель: можно включить/выключить сразу несколько зависимостей по общему тегу (например, `database`).
- `version` поддерживает диапазоны SemVer (`13.2.x`), а конкретные подтянутые версии фиксируются в `Chart.lock`.

После `helm dependency update` зависимые chart-ы скачиваются как `.tgz` в `charts/`, а их точные версии записываются в `Chart.lock` — аналог `package-lock.json`, который коммитят в git ради воспроизводимости сборки.

---

## Q24. Почему после `helm dependency update` в `charts/` осталась распакованная копия?

<a id="q24-что-делает-команда-helm-dependency-update"></a>

```text
Helm 4.3.3. В demo/Chart.yaml объявлена одна зависимость worker 1.0.0 с repository: file://../worker.
Рядом с demo находится исходный распакованный chart ../worker версии 1.0.0. Alias и условий нет.

До update: в demo/charts/worker/ лежит отдельная ручная копия worker 1.0.0.
После helm dependency update ./demo: в demo/charts/ остались worker/ и worker-1.0.0.tgz.
helm template demo ./demo выводит один комплект ресурсов worker.
```

`helm dependency update` разрешает версии из `Chart.yaml`, загружает архивы и обновляет `Chart.lock`. Это не очистка всех файлов каталога. Для `file://../worker` Helm упаковывает исходную директорию в архив и оставляет ручную копию. При пустом `repository` Helm проверяет имеющийся `charts/worker/`, и второй архив из этой директории не создаётся. В показанном рендере выбран один подходящий chart. По одному комплекту ресурсов нельзя определить, из какой копии взяли содержимое. [Обработка локальных зависимостей в Helm 4.3.3](https://github.com/helm/helm/blob/v4.3.3/pkg/downloader/manager.go) Наличие двух файлов само по себе не доказывает, что применятся два комплекта ресурсов. Для воспроизводимого рендера держите одну копию каждой зависимости и собирайте chart в чистом каталоге. [Обновление зависимостей](https://helm.sh/docs/helm/helm_dependency_update/) и [выбор зависимого chart](https://github.com/helm/helm/blob/v4.3.3/pkg/chart/v2/util/dependencies.go).

`helm dependency update` (синоним `helm dep update`) выполняет:

1. Читает `dependencies` из `Chart.yaml`
2. Загружает chart из удалённого репозитория, упаковывает источник `file://` или проверяет распакованную зависимость с пустым `repository`
3. Сохраняет полученные `.tgz` архивы в `charts/`
4. Создаёт/обновляет `Chart.lock` с точными версиями (аналог `package-lock.json`)

`Chart.lock` следует коммитить в git для воспроизводимых сборок. При CI/CD используют `helm dependency build` (использует версии из `Chart.lock`, а без него ведёт себя как update).

---

## Q25. По какому имени Helm ищет values для зависимости с alias?

<a id="q25-как-передать-values-дочернему-chart"></a>

```yaml
# Helm 4.3.3. Команда: helm template demo ./demo. Дополнительных values нет.
# В demo/charts/ лежит ровно один валидный распакованный chart.
# demo/charts/worker/Chart.yaml
apiVersion: v2
name: worker
version: "1.0.0"
---
# demo/charts/worker/values.yaml
replicaCount: 1
---
# demo/Chart.yaml
apiVersion: v2
name: demo
version: "1.0.0"
dependencies:
  - name: worker
    alias: background
    version: "1.0.0"
---
# demo/values.yaml
worker:
  replicaCount: 3
# Шаблон дочернего Deployment: replicas: {{ .Values.replicaCount }}
```

Helm 4.3.3 подбирает загруженный chart по `name` и ограничению `version`. Здесь `worker` версии `1.0.0` подходит, поэтому область дочерних values получает эффективное имя `background`. При `worker.replicaCount: 3` шаблон по-прежнему получает `1`. Чтобы он получил `3`, задайте `background.replicaCount: 3`.

Если в этой же фикстуре заменить версию единственного вложенного chart на `2.0.0` и снова запустить `helm template`, предварительная проверка наличия по имени пройдёт. Подходящего кандидата для `background` уже не будет. Helm оставит вложенный `worker` дополнительным chart под его исходным именем, и тот получит `worker.replicaCount: 3`. Для восстановления объявленной зависимости сначала верните совместимую версию в `charts/`. [Подбор кандидата в Helm 4.3.3](https://github.com/helm/helm/blob/v4.3.3/pkg/chart/v2/util/dependencies.go#L100-L178)

Дочерний chart не видит родительские values напрямую — родитель кладёт настройки для него в **секцию с именем зависимости**, и всё, что лежит под этим ключом, становится для subchart его собственным `.Values`. То есть `postgresql:` в родителе превращается в `.Values` внутри subchart `postgresql`:

```yaml
# Родительский values.yaml
postgresql:
  enabled: true
  auth:
    username: myuser
    database: mydb
  primary:
    persistence:
      size: 10Gi

redis:
  enabled: false
  auth:
    enabled: true
```

Главное правило: **ключ секции задаётся эффективным именем загруженного дочернего chart**. Для настроек, общих сразу для всех subcharts, вместо одноимённых секций используют `global` (см. Q22).

---

## Q26. (!) Почему ресурс с аннотацией hook исчез из `helm get manifest`?

<a id="q26--что-такое-helm-hooks-и-зачем-они-нужны"></a>

```yaml
# Helm 4.3.3. В конфигурации изменили только аннотацию Job. Установка успешна, запрос относится к
# обычному манифесту release.

kind: Job
metadata:
  name: demo-init
  annotations:
    helm.sh/hook: post-install
# helm get manifest demo -n demo показывает Deployment, но не этот Job.
```

Helm хранит hooks отдельно от обычного манифеста release. Аннотация отправляет Job в фазу `post-install`, а читать его нужно через `helm get hooks demo -n demo`. Живой Job может быть удалён политикой очистки или TTL.

**`Helm Hooks`** позволяют вклиниться в жизненный цикл релиза и выполнить произвольный Kubernetes-ресурс (обычно `Job` или `Pod`) в строго определённый момент — до или после установки, обновления, отката, удаления.

Hook даёт точку синхронизации. Например, Helm ждёт успешного завершения hook Job перед продолжением upgrade. Для большинства других видов ресурсов достаточно создать или обновить объект. Миграции проектируйте совместимыми с версиями приложения, которые могут одновременно работать при rollout или после rollback. [Chart hooks](https://helm.sh/docs/topics/charts_hooks/)

Типичные сценарии:
- Миграция БД **перед** обновлением приложения — `pre-upgrade`.
- Первичная инициализация данных при установке — `post-install`.
- Очистка ресурсов при удалении релиза — `pre-delete`.
- Прогрев кэша или smoke-проверка после деплоя — `post-upgrade`.

Hook — это обычный манифест, помеченный специальной аннотацией. Helm видит аннотацию `helm.sh/hook` и исключает ресурс из «обычного» применения, запуская его отдельно в указанной фазе:

```yaml
apiVersion: batch/v1
kind: Job
metadata:
  name: {{ include "my-app.fullname" . }}-db-migrate
  annotations:
    "helm.sh/hook": pre-upgrade,pre-install
    "helm.sh/hook-weight": "-5"
    "helm.sh/hook-delete-policy": before-hook-creation,hook-succeeded
spec:
  template:
    spec:
      restartPolicy: Never
      containers:
        - name: migrate
          image: "{{ .Values.image.repository }}:{{ .Values.image.tag }}"
          command: ["java", "-jar", "app.jar", "--migrate-only"]
```

---

## Q27. (!) Почему hook `pre-upgrade` не запустился при первом `upgrade --install`?

<a id="q27--какие-типы-хуков-существуют-в-helm"></a>

```text
Helm 4.3.3. До запуска release demo никогда не устанавливался. В chart есть валидный Job с единственной
фазой ниже.

metadata.annotations["helm.sh/hook"] = "pre-upgrade"
helm upgrade --install demo ./demo -n demo
Команда успешна, Job demo-migrate не создавался.
```

В отсутствие release `upgrade --install` идёт по ветке install. Поэтому `pre-upgrade` не запускается. Если Job полезен в обеих фазах, перечислите `pre-install,pre-upgrade` и сделайте сам Job безопасным при повторе.

| Hook | Момент выполнения |
|---|---|
| `pre-install` | До создания ресурсов при `helm install` |
| `post-install` | После создания ресурсов при install и, если включено, ожидания их готовности |
| `pre-delete` | До удаления ресурсов при `helm uninstall` |
| `post-delete` | После удаления всех ресурсов при `helm uninstall` |
| `pre-upgrade` | До обновления ресурсов при `helm upgrade` |
| `post-upgrade` | После обновления ресурсов при upgrade и, если включено, ожидания их готовности |
| `pre-rollback` | До отката ресурсов при `helm rollback` |
| `post-rollback` | После отката всех ресурсов при `helm rollback` |
| `test` | Запускается командой `helm test` |

Закономерность очевидна: фазы парные (`pre-`/`post-`) и привязаны к командам (`install`/`upgrade`/`rollback`/`delete`), плюс особняком стоит `test` — он не часть деплоя, а запускается вручную через `helm test`.

Один ресурс часто вешают сразу на несколько фаз через запятую — `"helm.sh/hook": pre-install,pre-upgrade`. Это удобно для миграций БД: один и тот же Job должен отработать и при первой установке, и при каждом обновлении.

---

## Q28. Что определяет порядок двух hooks с одинаковым весом?

<a id="q28-что-такое-hook-weight-и-hook-delete-policy"></a>

```text
Helm 4.3.3. Оба hook являются Job одной фазы, каждый завершается успешно. Они находятся в одном файле, в
порядке ниже.

1. Job z-prepare: helm.sh/hook=pre-upgrade, helm.sh/hook-weight="0"
2. Job a-prepare: helm.sh/hook=pre-upgrade, helm.sh/hook-weight="0"
Helm первым запустил a-prepare.
```

В Helm 4.3.3 исполнитель hooks сначала сравнивает числовой вес, а при равном весе у этих Job сравнивает имена. Из двух указанных Job `a-prepare` запускается первым. Когда важна последовательность операций, закрепляйте её разными весами.

Это две аннотации, которые отвечают за **порядок** и **уборку** хуков. Вес по умолчанию равен 0. Когда политика удаления не указана, действует `before-hook-creation`.

**`hook-weight`** задаёт порядок выполнения хуков **одной фазы**: Helm сортирует их по весу и идёт от меньшего к большему (числа целые, допустимы отрицательные). Например, на `pre-upgrade` сначала должен отработать backup БД, потом миграция — backup помечают меньшим весом.

```yaml
annotations:
  "helm.sh/hook": pre-upgrade
  "helm.sh/hook-weight": "-10"    # Выполнится раньше хука с весом 0
```

**`hook-delete-policy`** решает, **когда подчищать** hook-ресурс. Это важно, потому что `Job` с одинаковым именем нельзя создать дважды — без правильной политики повторный деплой упадёт с конфликтом имени, либо namespace зарастёт завершёнными Job-ами.

| Политика | Поведение |
|---|---|
| `before-hook-creation` | Удалить старый hook-ресурс перед созданием нового (default) |
| `hook-succeeded` | Удалить если hook завершился успешно |
| `hook-failed` | Удалить если hook завершился с ошибкой |

```yaml
annotations:
  "helm.sh/hook-delete-policy": before-hook-creation,hook-succeeded
```

При `before-hook-creation,hook-succeeded` Helm удаляет старый Job перед повтором и убирает новый после успешной фазы. При ошибке Job может сохраниться в кластере, если нет другого правила очистки. [Сортировка hooks в Helm 4.3.3](https://github.com/helm/helm/blob/v4.3.3/pkg/action/hooks.go)

---

## Q29. Почему `helm search repo` не видит новую версию chart?

<a id="q29-как-работать-с-helm-repository"></a>

```text
Классический HTTP-репозиторий. Обе версии стабильные, alias настроен на нужный URL. После публикации
локальный индекс не обновляли.

HTTP index.yaml: demo 1.1.0, 1.0.0
Локальный index.yaml: demo 1.0.0
helm search repo example/demo --versions → только 1.0.0.
```

Поиск идёт по локальной копии `index.yaml`. `helm repo update example` обновит её. Если индекс уже свежий, проверяйте alias, фильтр версии и наличие prerelease. Прямой OCI ref работает иначе.

```bash
# Добавить репозиторий
helm repo add bitnami https://charts.bitnami.com/bitnami

# Обновить индексы всех репозиториев
helm repo update

# Список репозиториев
helm repo list

# Поиск chart в репозиториях
helm search repo nginx
helm search repo bitnami/postgresql --versions

# Удалить репозиторий
helm repo remove bitnami

# Показать values chart из репозитория
helm show values bitnami/postgresql

# Скачать chart локально
helm pull bitnami/postgresql --version 13.2.0
helm pull bitnami/postgresql --untar  # Распаковать после скачивания
```

Под капотом классический Helm-репозиторий — это просто HTTP-сервер (или статичный бакет) с файлом `index.yaml` в корне. `index.yaml` — это каталог: он перечисляет все доступные chart-ы, их версии и URL архивов. Поэтому `helm repo update` не качает chart-ы, а лишь обновляет этот локальный индекс, по которому затем работают `search` и `install`.

---

## Q30. (!) Почему обычный ресурс остался после `helm uninstall`?

<a id="q30--что-такое-oci-registry-для-helm"></a>

```yaml
# Helm 4.3.3. ConfigMap входит в сохранённый манифест release, расположен в templates/, без hook и без
# внешнего контроллера. Удаление release успешно.

kind: ConfigMap
metadata:
  name: demo-settings
  annotations:
    helm.sh/resource-policy: keep
# После uninstall этот ConfigMap остался в namespace demo.
```

Аннотация `helm.sh/resource-policy: keep` предписывает Helm оставить объект при удалении release. Такой объект живёт отдельно, следующая установка может встретить конфликт владения или имени. Hooks и CRD из `crds/` тоже могут остаться, у них отдельные правила жизненного цикла.

Начиная с Helm 3.8, chart-ы можно хранить не только в HTTP-репозитории, но и в `OCI`-реестре (Open Container Initiative) — том же, где лежат Docker-образы. Стандарт OCI достаточно общий, чтобы хранить любые артефакты, и Helm-chart упаковывается в него как ещё один тип артефакта. Смысл — перестать держать отдельную инфраструктуру под chart-ы: один реестр (Harbor, ECR, GHCR, Nexus) обслуживает и образы, и chart-ы, с единой аутентификацией и RBAC.

```bash
# Аутентификация в OCI registry
helm registry login registry.company.com \
  --username demo-user --password-stdin < ./fixture-token.txt

# Упаковать chart
helm package ./my-chart

# Загрузить в OCI registry
helm push my-chart-1.0.0.tgz oci://registry.company.com/helm-charts

# Установить из OCI registry
helm install my-app oci://registry.company.com/helm-charts/my-chart \
  --version 1.0.0

# Скачать chart из OCI
helm pull oci://registry.company.com/helm-charts/my-chart --version 1.0.0

# OCI не требует helm repo add — работает как pull с полным URL
```

**Ключевое отличие от HTTP-репозитория:** у OCI нет `index.yaml`. Вместо общего каталога каждый chart адресуется напрямую по URL и тегу версии (`oci://.../my-chart` + `--version`), поэтому `helm repo add` не нужен — указываете полный ref и сразу ставите. Минус той же медали — нет глобального поиска по реестру: чтобы поставить chart, надо заранее знать его путь и версию.

**Преимущества OCI registry:**
- Единый реестр для Docker-образов и Helm-chart-ов — меньше инфраструктуры на поддержке.
- Нативная аутентификация и RBAC того же реестра, что и для образов.
- Надёжное хранение и версионирование через content-addressable digest.

---

## Q31. (!) Почему `helm install` не принимает chart с `type: library`?

<a id="q31--в-чём-разница-между-application-chart-и-library-chart"></a>

```text
Helm 4.3.3. Chart валиден, содержит только helpers и нет ошибки зависимости.

./common/Chart.yaml: apiVersion: v2, name: common, type: library, version: 1.0.0
helm install common ./common -n demo
Error: library charts are not installable
```

Library chart предоставляет named templates другим chart. Helm загружает его как зависимость и отклоняет прямую установку. Это решение определяется `type`, даже application chart с пустым рендером остаётся application chart.

| Тип | `type:` в Chart.yaml | Содержит манифесты | Можно устанавливать |
|---|---|---|---|
| **Application** | `application` (default) | Может содержать | Да |
| **Library** | `library` | Собственный вывод ресурсов отсутствует | Нет (только как dependency) |

Режим определяется полем `type` в `Chart.yaml`. Для library chart Helm 4.3.3 разбирает в `templates/` только файлы, чьи имена начинаются с `_`. В `templates/_helpers.tpl` можно объявить named templates и вызвать их из application chart. Сам library chart не выдаёт ресурсы. Application chart может дать пустой результат, например если его шаблоны отключены через values. Его тип и возможность прямой установки от этого не меняются. [Library charts](https://helm.sh/docs/topics/library_charts/) · [Фильтр шаблонов Helm 4.3.3](https://github.com/helm/helm/blob/v4.3.3/pkg/engine/engine.go#L599-L623)

```yaml
# library chart: Chart.yaml
apiVersion: v2
name: common
type: library
version: 1.0.0
```

```yaml
# В _helpers.tpl library chart
{{- define "common.labels" -}}
app.kubernetes.io/managed-by: {{ .Release.Service }}
helm.sh/chart: {{ .Chart.Name }}-{{ .Chart.Version }}
{{- end }}
```

Другой chart подключает library как dependency и использует её templates:
```yaml
{{- include "common.labels" . | nindent 4 }}
```

Library chart позволяет переиспользовать общие labels, tolerations, affinity или securityContext в нескольких application charts. Изменение helper попадает к потребителям после обновления версии зависимости и нового развёртывания.

---

## Q32. (!) Почему `helm lint --strict` прошёл, а API Kubernetes отклонил ресурс?

<a id="q32--как-тестировать-helm-charts"></a>

```text
Kubernetes 1.35. На namespace demo действует политика admission: обязательна непустая метка team. Chart
рендерит синтаксически корректный ConfigMap без metadata.namespace. Запрос отправлен в namespace demo.

Рендер: kind = ConfigMap, metadata.name = demo, metadata.labels = {}.
helm lint ./demo --strict → exit 0
API Kubernetes → admission policy denied: label "team" is required.
```

Lint проверяет локальную форму chart и его рендер. Политика admission конкретного кластера срабатывает только при обращении к API. Для неё нужен серверный dry-run на тестовом кластере с такой же политикой или тестовая установка.

Тестирование chart выстраивают по уровням — от самого дешёвого и быстрого к самому близкому к реальности. Идёте сверху вниз: каждый следующий уровень дороже, но ловит то, что не видит предыдущий.

**1. `helm lint`** проверяет структуру и синтаксис и выполняет локальный рендер.
```bash
helm lint ./my-chart --values test-values.yaml --strict
```

**2. `helm template` + `kubectl apply --dry-run=server`** проверяет итоговые манифесты через API. В примере `helm-fixture` указывает на тестовый кластер, где в namespace `demo` действует правило метки `team`. Команда отправляет туда ConfigMap даже при другом namespace в текущем контексте. API выполняет валидацию и admission без сохранения объекта. [Серверный dry-run Kubernetes](https://kubernetes.io/docs/reference/using-api/api-concepts/#dry-run)
```bash
helm template demo ./demo --namespace demo | \
  kubectl --context helm-fixture --namespace demo apply --dry-run=server -f -
```

**3. `helm test`** — функциональная проверка **уже установленного** релиза. Это test-хуки (Pod с аннотацией `helm.sh/hook: test`), которые реально дёргают развёрнутое приложение — например, стучатся в его health-эндпоинт:
```yaml
# templates/tests/test-connection.yaml
apiVersion: v1
kind: Pod
metadata:
  name: {{ include "my-app.fullname" . }}-test
  annotations:
    "helm.sh/hook": test
spec:
  restartPolicy: Never
  containers:
    - name: wget
      image: busybox
      command: ['wget', '--spider', 'http://{{ include "my-app.fullname" . }}:{{ .Values.service.port }}/actuator/health']
```
```bash
helm test my-app
```

**4. `ct` (chart-testing)** — обёртка для CI/CD, которая связывает всё вместе:
```bash
# Lint и test изменённых chart-ов
ct lint --target-branch main
ct install --target-branch main
```

`ct` сам определяет, какие chart-ы изменились относительно целевой ветки (чтобы не гонять весь репозиторий), ставит их в заранее подготовленный тестовый кластер и прогоняет `helm test` против реально установленного релиза. Покрытие зависит от test hooks и подготовленного окружения. [Chart Testing](https://github.com/helm/chart-testing)

---

## Q33. Почему `helm upgrade` не обновил CRD из каталога `crds/`?

<a id="q33-что-такое-helm-lint-и-когда-его-применять"></a>

```text
Helm 4.3.3. Chart поставил CRD на первом install. Следующий запуск обновляет существующий release, а
других менеджеров этого CRD нет.

demo/crds/widgets.example.com.yaml → поправили схему spec.versions[0].schema.
helm upgrade demo ./demo -n demo → success
kubectl get crd widgets.example.com -o yaml → сохранена прежняя схема.
```

Helm устанавливает CRD из `crds/` при install и пропускает уже существующие. Обычный upgrade не обновляет такие CRD, uninstall их не удаляет. Обновление схемы, совместимость сохранённых объектов и возможную конверсию версий планируют отдельно. Ресурсы в `templates/` имеют другой жизненный цикл.

`helm lint` — это статический анализатор chart: он проверяет «форму» (структуру, метаданные, синтаксис шаблонов) без обращения к кластеру, поэтому работает мгновенно и офлайн. Его задача — отловить грубые ошибки до того, как chart дойдёт до `install`.

```bash
helm lint ./my-chart
helm lint ./my-chart --values custom-values.yaml
helm lint ./my-chart --strict    # Предупреждения трактуются как ошибки
```

**Что проверяет:**
- Корректность `Chart.yaml` (обязательные поля)
- Синтаксис Go templates
- Базовую валидность YAML
- Структуру директорий

**Что не проверяет (и за чем нужны другие инструменты):**
- Правила API и admission целевого кластера. Для этой проверки используйте `kubectl apply --dry-run=server` на подходящем стенде.
- Корректность бизнес-значений values за пределами ограничений, описанных в `values.schema.json`. При наличии schema lint включает проверку values.

**Где применять:** первой ступенью в CI — на каждый commit / Pull Request, ещё до любых `template` и `upgrade`. Дёшево, быстро, отсекает очевидные поломки.

---

## Q34. (!) Почему `--reuse-values` не применил новые defaults chart?

<a id="q34--как-управлять-секретами-в-helm"></a>

```text
Helm 4.3.3. Старый release был установлен без overrides. Обновление тоже не передаёт новые overrides.

Установленный chart: values.yaml → timeout: 30
Новый chart: values.yaml → timeout: 60, retries: 2
helm upgrade demo ./demo -n demo --reuse-values
Шаблон читает .Values.timeout. В ConfigMap по-прежнему записано "30".
```

`--reuse-values` восстанавливает вычисленные values старого chart и использует их как базу для нового. Поэтому `timeout` остаётся `30`, новый default `retries` в этом примере отсутствует. `--reset-then-reuse-values` берёт defaults нового chart, добавляет прежде переданные пользователем values и затем новые overrides. `--reset-values` игнорирует прежние пользовательские values. Без этих флагов наличие новых overrides влияет на перенос старых пользовательских values.

Для работы с секретами отделяйте входы рендера от ссылок на секреты. Base64 в Kubernetes Secret является кодированием. За шифрование при хранении отвечает конфигурация Kubernetes. [Kubernetes Secret](https://kubernetes.io/docs/concepts/configuration/secret/)

**Подходы:**

**1. `helm-secrets` плагин (SOPS):**
```bash
helm secrets --help  # Совместимый helm-secrets уже установлен
# secrets.yaml шифруется через SOPS (AWS KMS, GCP KMS, PGP)
helm secrets upgrade my-app ./my-chart -f secrets://secrets.enc.yaml
```

**2. Sealed Secrets (Bitnami):**
```bash
# SealedSecret шифруется публичным ключом контроллера в кластере
kubeseal -f secret.yaml -w sealed-secret.yaml
# Публикуйте только SealedSecret, исходный Secret храните вне Git
```

**3. External Secrets Operator:**
- Secrets хранятся в Vault, AWS Secrets Manager, GCP Secret Manager
- `ExternalSecret` CRD синхронизирует их в Kubernetes `Secret`
- В Helm chart деплоим только `ExternalSecret`, не сам секрет

**4. HashiCorp Vault + Vault Agent:**
- Vault Agent Injector добавляет sidecar, который монтирует секреты в файлы
- Chart содержит только аннотации для Vault Agent

**Как выбрать:**
- Подходы 1–2 (`helm-secrets`/SOPS, Sealed Secrets) держат **зашифрованный** секрет прямо в git — просто и GitOps-дружелюбно, ключ шифрования при этом снаружи.
- Подходы 3–4 (External Secrets Operator, Vault) **вообще не держат секрет в git** — он живёт в Vault/Secrets Manager, а в кластер попадает в рантайме. Безопаснее и предпочтительнее для enterprise, но требует отдельной инфраструктуры хранения секретов.

Не коммитьте открытые секреты. SOPS защищает файл, а после расшифровки данные нужно защищать на пути рендера и в записи release (Q40). [Логика reuseValues в Helm 4.3.3](https://github.com/helm/helm/blob/v4.3.3/pkg/action/upgrade.go)

---

## Q35. (!) Почему Pod читают старое значение после обновления ConfigMap?

<a id="q35--как-helm-интегрируется-с-argocd-и-gitops"></a>

```yaml
# ConfigMap и Deployment принадлежат одному приложению. Chart обновил ConfigMap, а
# Deployment.spec.template не изменился. Новые Pod не создавались.

env:
  - name: MODE
    valueFrom:
      configMapKeyRef:
        name: demo-config
        key: mode
# Значение mode в ConfigMap сменилось с "old" на "new".
```

Значения `env` читаются при запуске контейнера. Изменение ConfigMap не меняет `spec.template` и Deployment не запускает rollout. Когда rollout нужен автоматически, добавьте checksum ConfigMap в аннотации Pod template и проверьте его изменение. Проекция ConfigMap обычным volume обновляется с задержкой, а `subPath` обновлений не получает. Приложение само должно перечитать смонтированный файл.

**`ArgoCD`** — GitOps-контроллер, который непрерывно сверяет состояние кластера с тем, что описано в git, и подтягивает кластер к git-состоянию. Helm-chart для него — один из поддерживаемых типов источника.

**Важный нюанс реализации:** ArgoCD НЕ запускает `helm install`/`upgrade` и не создаёт Helm-релизы. Он вызывает только `helm template` (рендерит манифесты), а применяет их сам и сам же отслеживает diff. Практическое следствие — в кластере не будет helm-release secrets, и `helm rollback` тут не работает: откат делается через revert коммита в git, после чего ArgoCD синхронизирует кластер обратно.

```yaml
# ArgoCD Application manifest
apiVersion: argoproj.io/v1alpha1
kind: Application
metadata:
  name: my-app
  namespace: argocd
spec:
  project: default
  source:
    repoURL: https://github.com/org/my-charts
    targetRevision: HEAD
    path: charts/my-app
    helm:
      releaseName: my-app
      valueFiles:
        - values-prod.yaml
      parameters:
        - name: image.tag
          value: "1.2.3"
  destination:
    server: https://kubernetes.default.svc
    namespace: production
  syncPolicy:
    automated:
      prune: true
      selfHeal: true
```

**GitOps workflow с Helm:**
1. Chart и values хранятся в git
2. CI pipeline запускает `helm lint`, `ct lint`, unit tests
3. При merge в main — ArgoCD обнаруживает изменения и синхронизирует
4. ArgoCD рендерит chart через `helm template` и синхронизирует ресурсы
5. Rollback = revert коммита в git → ArgoCD синхронизирует

**Flux Helm Controller.** Пример предполагает существующий `HelmRepository` `my-charts` в том же namespace.
```yaml
apiVersion: helm.toolkit.fluxcd.io/v2
kind: HelmRelease
metadata:
  name: my-app
spec:
  interval: 5m
  chart:
    spec:
      chart: my-app
      sourceRef:
        kind: HelmRepository
        name: my-charts
  values:
    image:
      tag: "1.2.3"
```

---

## Q36. (!) Почему Kubernetes отклонил label, составленный из имени release и chart?

<a id="q36--какие-best-practices-применяются-при-разработке-helm-charts"></a>

```text
Имя release и имя ресурса по отдельности валидны. Все символы собранного label разрешены, но API отказал
именно по длине значения.

len(.Release.Name) = 50; len(.Chart.Name) = 20
metadata.labels["app.kubernetes.io/instance"] = "<release>-<chart>" (71 символ)
Kubernetes: metadata.labels: Invalid value: must be no more than 63 characters.
```

Предел одного значения label равен 63 символам. Проверяйте окончательное значение после конкатенации. Если важна уникальность длинных имён, зарезервируйте место под стабильный суффикс или используйте короткое отдельное значение. Усечение двух близких имён может дать коллизию.

Хорошие практики сводятся к четырём целям: chart должен быть **предсказуемым** (имена не конфликтуют), **гибким** (настраивается через values), **поддерживаемым** (без копипасты) и **безопасным**. Ниже — конкретика по каждому направлению.

**Именование** (чтобы ресурсы разных релизов не конфликтовали):
- Имя release включать во все ресурсы: `{{ include "my-app.fullname" . }}`
- Использовать стандартные labels `app.kubernetes.io/*`
- Ограничивать длину имён: `trunc 63 | trimSuffix "-"` для DNS labels там, где этого требует тип ресурса

**Values:**
- Документировать все values через комментарии
- Использовать `values.schema.json` для валидации типов
- Значения по умолчанию должны работать для базового случая
- Не хранить секреты в `values.yaml`

**Шаблоны:**
- Выносить переиспользуемые блоки в `_helpers.tpl`
- Использовать `include` вместо `template`
- `toYaml | nindent N` для вложенных структур (resources, affinity)
- Проверять пустые значения через `with` или `if`

**Версионирование (SemVer):**
- `version` — версия chart (меняется при изменении шаблонов/логики)
- `appVersion` — версия приложения (образа); часто передаётся через `image.tag`
- Бампать `version` при каждом изменении chart

**Безопасность:**
- `securityContext` с `runAsNonRoot: true`
- `readOnlyRootFilesystem: true` где возможно
- Resource limits для всех контейнеров
- Не использовать `latest` тег

**Тестирование и CI:**
```bash
helm lint ./my-chart --strict
helm template my-app ./my-chart | kubectl apply --dry-run=server -f -
ct lint --target-branch main                    # Для изменённых chart-ов
```

---

## Q37. Почему путь для `helm push` не совпал с путём для установки?

<a id="q37-что-такое-oci-registry-для-helm-и-как-с-ним-работать"></a>

```bash
# Helm 4.3.3. Учебный OCI registry принимает публикацию. Архив demo-1.2.3.tgz имеет name: demo, version:
# 1.2.3.

helm push demo-1.2.3.tgz oci://registry.example/charts/demo
helm install demo oci://registry.example/charts/demo --version 1.2.3
# Push успешен, но по адресу из install нет указанной версии.
```

В `helm push` передают префикс без basename и тега. Helm берёт оба из метаданных архива. В сценарии опубликован `charts/demo/demo:1.2.3`. Чтобы получить `charts/demo:1.2.3`, при публикации укажите `oci://registry.example/charts`.

Начиная с `Helm 3.8` (stable) чарты можно хранить в **OCI-совместимых реестрах** (Docker Hub, GitHub Container Registry, AWS ECR, Harbor, Nexus) как OCI-артефакты — тот же реестр обслуживает и Docker-образы, и chart-ы. (Концепция разбиралась в Q30; здесь — полный набор команд для повседневной работы и точки, на которых спотыкаются.)

### Основные команды:

```bash
# Логин в OCI registry
helm registry login registry.example.com \
  --username demo-user --password-stdin < ./fixture-token.txt

# Упаковать чарт в .tgz
helm package ./my-chart

# Загрузить чарт в OCI registry
helm push my-chart-1.0.0.tgz oci://registry.example.com/charts

# Установить чарт из OCI registry
helm install my-app oci://registry.example.com/charts/my-chart \
  --version 1.0.0 \
  --values prod-values.yaml

# Посмотреть метаданные
helm show chart oci://registry.example.com/charts/my-chart --version 1.0.0

# Скачать чарт локально
helm pull oci://registry.example.com/charts/my-chart --version 1.0.0

# Выйти из registry
helm registry logout registry.example.com
```

### Чем это отличается от классических HTTP-репозиториев:

- **Нет `index.yaml`** — нет общего каталога, каждый чарт адресуется напрямую по ref и тегу версии. Минус: пропадает глобальный поиск по реестру.
- **Аутентификация переиспользуется** — тот же `docker login`/credentials, что и для образов, отдельной системы доступов заводить не нужно.
- **Подпись артефакта.** OCI поддерживает Helm provenance отдельным слоем. Подпись Sigstore проверяют отдельно своим инструментом и политикой (Q43).
- **Argo CD** поддерживает OCI Helm charts. Проверьте формат `repoURL` и настройку credentials для вашей версии. [Helm в Argo CD](https://argo-cd.readthedocs.io/en/stable/user-guide/helm/)

---

## Q38. Почему `helm package` включил в архив лишние файлы?

<a id="q38-chart-museum-vs-oci-registry--в-чём-разница-подходов"></a>

```text
Helm 4.3.3. У chart отсутствует .helmignore. Архив публиковать ещё не начали.

demo/
├── Chart.yaml
├── templates/config.yaml
└── fixtures/sample-dump.bin   # 80 MiB, ни один шаблон его не читает
helm package ./demo
tar -tzf demo-1.0.0.tgz → demo/fixtures/sample-dump.bin
```

`helm package` включает файлы каталога независимо от того, читает ли их шаблон. Для этой фикстуры добавьте в `.helmignore` правило `fixtures/` или вынесите её из chart. Содержимое полученного архива проверяйте перед публикацией.

Это два способа хранить chart-ы, и выбор сводится к одному вопросу: **держать отдельный сервис под chart-ы или переиспользовать уже имеющийся container-registry**. `Chart Museum` — классический HTTP-репозиторий с `index.yaml` как отдельно стоящий сервис; `OCI Registry` — тот же реестр, где лежат образы.

| Характеристика | Chart Museum | OCI Registry |
|---|---|---|
| **Протокол** | Helm HTTP API (index.yaml) | OCI Distribution Spec |
| **Инфраструктура** | Отдельный сервис | Существующий container registry |
| **Команды** | `helm repo add/update/install` | `helm push/pull/install oci://` |
| **Версия Helm** | Все версии | 3.8+ (стабильный) |
| **Поиск чартов** | Через index.yaml | Только по точному ref |
| **Авторизация** | Basic auth / token | Docker credentials |
| **Подпись** | Отдельный файл provenance | Слой Helm provenance или отдельная OCI-подпись |
| **Argo CD** | Helm source с HTTP `repoURL` | OCI Helm source с настроенным доступом к реестру |
| **Сложность** | Доп. сервис на поддержке | Использует готовую инфраструктуру |

**Когда Chart Museum:** команда уже использует его, нужна совместимость со старыми инструментами, или требуется публичный индекс.

**Когда OCI:** новые проекты, уже есть Harbor/ECR/GHCR, хочется единой инфраструктуры для образов и чартов.

---

## Q39. Почему Helm вернул вручную изменённое поле к значению chart?

<a id="q39-как-использовать-helm-в-gitops-с-argocd-и-applicationset"></a>

```text
Release установлен Helm 3 и обновляется Helm 4.3.3 с --server-side=false. HPA, Argo CD и другие писатели
отсутствуют.

Прошлый манифест Helm: Deployment demo, replicas: 2.
После ручного scale: live replicas: 4.
Новый рендер из chart: replicas: 2.
helm upgrade demo ./demo -n demo --server-side=false → live replicas: 2.
```

При client-side apply Helm использует старый сохранённый, новый отрендеренный и живой манифесты. В сценарии `replicas` всё это время задано chart, поэтому новый apply возвращает `2`. При server-side apply в Helm 4 результат зависит от заявленных полей и их владельцев, возможен конфликт. Новая установка Helm 4 по умолчанию использует SSA, upgrade и rollback по умолчанию наследуют метод release.

Argo CD синхронизирует ресурсы Kubernetes с объявленными источниками. Объект `Application` задаёт chart, values и назначение синхронизации. Для нескольких окружений или кластеров `ApplicationSet` генерирует такие объекты по общему шаблону.

### Базовое Application с Helm:

```yaml
apiVersion: argoproj.io/v1alpha1
kind: Application
metadata:
  name: my-app
  namespace: argocd
spec:
  project: default
  source:
    repoURL: https://charts.example.com
    chart: my-app
    targetRevision: 1.2.3
    helm:
      valueFiles:
        - values-prod.yaml
      parameters:
        - name: image.tag
          value: "abc123"    # Override из pipeline
      releaseName: my-app
  destination:
    server: https://kubernetes.default.svc
    namespace: production
  syncPolicy:
    automated:
      prune: true
      selfHeal: true
```

### ApplicationSet — деплой на несколько окружений из одного шаблона:

Здесь `generators` задаёт список окружений (dev/staging/prod), а `template` — форму `Application` с подстановками `{{env}}`, `{{namespace}}`, `{{valuesFile}}`. ApplicationSet разворачивает список в три полноценных `Application`, каждый со своим values-файлом:

```yaml
apiVersion: argoproj.io/v1alpha1
kind: ApplicationSet
metadata:
  name: my-app-environments
spec:
  generators:
    - list:
        elements:
          - env: dev
            namespace: my-app-dev
            valuesFile: values-dev.yaml
          - env: staging
            namespace: my-app-staging
            valuesFile: values-staging.yaml
          - env: prod
            namespace: my-app-prod
            valuesFile: values-prod.yaml
  template:
    metadata:
      name: "my-app-{{env}}"
    spec:
      project: default
      source:
        repoURL: https://git.example/charts/deployments.git
        targetRevision: main
        path: charts/my-app
        helm:
          valueFiles:
            - "{{valuesFile}}"
      destination:
        server: https://kubernetes.default.svc
        namespace: "{{namespace}}"
```

### Values override из pipeline (CI/CD → ArgoCD):

В примере с ApplicationSet pipeline записывает новый тег в `charts/my-app/values-prod.yaml` в Git-репозитории из `repoURL`. После принятия изменения в `main` Argo CD читает это значение при синхронизации. Ручная правка сгенерированного `my-app-prod` может быть перезаписана при сверке с шаблоном ApplicationSet. [Управление сгенерированными Application](https://argo-cd.readthedocs.io/en/stable/operator-manual/applicationset/Controlling-Resource-Modification/)

```yaml
# charts/my-app/values-prod.yaml. Шаблон Deployment читает .Values.image.tag.
image:
  tag: "abc123"
```

Если `my-app` из первого примера управляется вручную и у него нет контроллера или декларативного источника, который восстанавливает его spec, тег можно обновить через CLI.

```bash
argocd app set my-app --helm-set "image.tag=$COMMIT_SHA"
```

**Паттерн "image updater":** `argocd-image-updater` следит за новыми тегами образов в registry и обновляет параметры приложения или пишет изменения в Git, в зависимости от настроенного метода. Для ApplicationSet учтите, кто владеет конечным полем. [Argo CD ApplicationSet](https://argo-cd.readthedocs.io/en/stable/operator-manual/applicationset/)

---

## Q40. Почему тестовое значение осталось в записи release после передачи через `--set`?

<a id="q40-как-управлять-секретами-через-helm-secrets-плагин-с-sops"></a>

```bash
# Локальный учебный пример, значение вымышлено. Оператор вправе читать данные release в этом namespace.

helm install demo ./demo -n demo --set-string db.password=fixture-only
helm get values demo -n demo
# В выводе снова видно fixture-only.
```

Helm сохраняет переданные values в записи release. Если шаблон выводит секрет в манифест, копия попадает ещё и в сохранённый манифест. Стандартный storage driver хранит release в Kubernetes Secret. Ограничивайте чтение этих объектов и включайте шифрование API-данных при хранении, если это требует ваша модель угроз. Если открытое значение нельзя хранить в записи release, передавайте ссылку на внешний секрет.

Плагин `helm-secrets` может расшифровать защищённый SOPS файл и передать расшифрованные values в Helm. В Git хранится зашифрованный файл. Ключ или доступ к KMS хранится отдельно. Установите совместимую версию плагина из доверенного источника. [helm-secrets](https://github.com/jkroepke/helm-secrets/wiki/Usage)

### Установка:

```bash
helm secrets --help  # Совместимый helm-secrets уже установлен
```

### Шифрование secrets.yaml:

```yaml
# secrets.yaml (до шифрования)
db:
  password: "fixture-only-password"
api:
  key: "fixture-only-api-key"
```

```bash
# Зашифровать через AWS KMS
sops --kms arn:aws:kms:us-east-1:123456789:key/my-key-id \
  --encrypt secrets.yaml > secrets.enc.yaml

# Зашифровать через age (локально)
sops --age age1... --encrypt secrets.yaml > secrets.enc.yaml

# Проверить, что файл распознаётся как зашифрованный SOPS
sops filestatus secrets.enc.yaml
```

### Использование при деплое:

```bash
# Установка с зашифрованным файлом (расшифровывается автоматически)
helm secrets upgrade --install my-app ./my-chart \
  --values values.yaml \
  --values secrets.enc.yaml

```

### .sops.yaml для автоматического выбора ключа:

```yaml
# .sops.yaml в корне репозитория
creation_rules:
  - path_regex: '^dev/.*secrets.*\.yaml$'
    age: "age1qqjqqzqq..."
  - path_regex: '.*secrets.*\.yaml$'
    kms: "arn:aws:kms:us-east-1:123456789:key/my-key-id"
```

**Где проходит граница с альтернативами.** `helm-secrets`/SOPS держит зашифрованный секрет **в git** — просто и удобно, но git остаётся точкой хранения. `External Secrets Operator` (ESO) + `Vault`/`AWS Secrets Manager` идут дальше: секрет вообще не попадает в git, он живёт в централизованном хранилище и подтягивается в кластер в рантайме. Для enterprise это безопаснее (ротация, аудит, единая точка доступа), ценой отдельной инфраструктуры.

---

## Q41. Почему успешный post-renderer убрал Service из результата установки?

<a id="q41-как-совместно-использовать-helm-и-kustomize"></a>

```text
Helm 4.3.3, установлен доверенный post-renderer plugin demo-filter. Первый install в пустом namespace,
hooks и CRD отсутствуют.

Рендер chart: Deployment demo, Service demo.
STDIN плагина: оба ресурса.
STDOUT плагина: валидный YAML только с Deployment. Exit code: 0.
helm install demo ./demo -n demo --post-renderer demo-filter → появился только Deployment.
```

Helm передаёт отрендеренные манифесты post-renderer и использует его вывод. Валидный поток без Service для Helm является результатом успешной обработки. Проверяйте итоговый список ресурсов и используйте одну согласованную версию post-renderer при всех install/upgrade и предварительных проверках.

Они решают одну задачу — получить конечные манифесты — но разными парадигмами: Helm **шаблонизирует** (подставляет values в «дырки»), Kustomize **патчит** (берёт готовый YAML и накладывает оверлеи без шаблонов). Совмещают их обычно в одном случае: есть **сторонний chart**, который менять нельзя (форкать не хочется), а подкрутить пару полей надо. Тогда Helm генерирует базу, а Kustomize точечно её правит. Способов стыковки три.

### Паттерн 1: Kustomize поверх Helm (helm post-renderer)

В Helm 3 можно указать исполняемый файл. Он читает YAML из stdin, пишет итоговый YAML в stdout и возвращает ненулевой код при ошибке. Helm 4 использует post-renderer plugin. По умолчанию Helm 4 передаёт ему обычные шаблоны и hooks одним потоком. В Helm 3 hooks через post-renderer не проходили. CRD из `crds/` устанавливаются отдельно при install.

Пример программы для Helm 3. Kustomize собирает временный каталог с входом Helm и собственной конфигурацией. Исходный chart программа повторно не рендерит.

```bash
#!/usr/bin/env bash
set -eu
tmp=$(mktemp -d)
trap 'rm -rf -- "$tmp"' EXIT
cat > "$tmp/rendered.yaml"
cat > "$tmp/kustomization.yaml" <<'YAML'
apiVersion: kustomize.config.k8s.io/v1beta1
kind: Kustomization
resources:
  - rendered.yaml
commonAnnotations:
  example.com/rendered-for: "demo"
YAML
kustomize build "$tmp"
```

```bash
helm template demo ./demo --post-renderer ./kustomize-post-renderer.sh # Helm 3
helm template demo ./demo --post-renderer demo-kustomize              # Helm 4, plugin установлен
```

[Post-render в Helm](https://helm.sh/docs/topics/advanced/#post-rendering)

### Паттерн 2: Kustomize вызывает Helm через helmCharts

`Kustomize 4.1+` умеет генерировать манифесты из Helm chart:

```yaml
# kustomization.yaml
helmCharts:
  - name: my-app
    repo: https://charts.example.com
    version: 1.2.3
    releaseName: my-app
    namespace: production
    valuesFile: values-prod.yaml
    includeCRDs: true

patches:
  - target:
      kind: Deployment
      name: my-app
    patch: |
      - op: add
        path: /spec/template/spec/tolerations
        value:
          - key: "spot"
            operator: "Exists"
```

### Несколько источников в Argo CD

При `spec.sources` Argo CD генерирует источники отдельно. Это удобно для внешнего values-файла или независимых манифестов. Если два источника генерируют один ресурс, применяется объект из последнего источника целиком. Чтобы патчить вывод Helm с помощью Kustomize, организуйте одну цепочку рендера, например `helmCharts` с разрешённым `--enable-helm` или доверенный Config Management Plugin. `ignoreDifferences` управляет сравнением и сам патчи не применяет. [Argo CD Multiple Sources](https://argo-cd.readthedocs.io/en/stable/user-guide/multiple_sources/)

**Как выбрать:**
- **Только Helm** — chart полностью ваш, и всё, что нужно настраивать, удобно вынести в values.
- **Helm + Kustomize** — берёте сторонний chart и нужны точечные правки, которых не предусмотрели его values; патч через Kustomize избавляет от форка.
- **Только Kustomize** — манифесты простые, без условной логики и циклов; шаблонизатор Helm тут лишний overhead.

---

## Q42. Почему ожидаемое изменение YAML сломало snapshot-тест chart?

<a id="q42-как-писать-unit-тесты-для-helm-charts-с-helm-unittest"></a>

```yaml
# Локальный helm-unittest с совместимой версией Helm. Меняли один шаблон, values и настройки теста
# прежние.

# сохранённый snapshot: spec.replicas: 1
# документ после намеренной правки: spec.replicas: 2
asserts:
  - matchSnapshot:
      path: spec.replicas
```

Снапшот зафиксировал `spec.replicas: 1`, тест получил `2`. Посмотрите diff и после подтверждения намеренной правки обновите snapshot. Для важных инвариантов используйте отдельные assertions, чтобы обновление snapshot не скрывало нарушение.

Плагин `helm-unittest` локально рендерит chart с заданными values и проверяет итоговый YAML. Например, при `autoscaling.enabled: false` шаблон HPA должен дать ноль документов. Команда `helm test` запускает test hooks установленного release (Q32). [helm-unittest](https://github.com/helm-unittest/helm-unittest)

### Проверка доступности плагина

```bash
helm unittest --help  # Ожидается совместимый helm-unittest из доверенного источника
```

### Структура тест-файла:

```yaml
# tests/deployment_test.yaml
suite: "Deployment tests"
templates:
  - templates/deployment.yaml

tests:
  - it: "should have correct replicas by default"
    asserts:
      - equal:
          path: spec.replicas
          value: 1

  - it: "should override replicas via values"
    set:
      replicaCount: 3
    asserts:
      - equal:
          path: spec.replicas
          value: 3

  - it: "should set image tag from values"
    set:
      image.tag: "1.5.0"
    asserts:
      - equal:
          path: spec.template.spec.containers[0].image
          value: "my-registry/my-app:1.5.0"

  - it: "should have liveness probe configured"
    asserts:
      - isNotNull:
          path: spec.template.spec.containers[0].livenessProbe

  - it: "should not create HPA when disabled"
    templates:
      - templates/hpa.yaml
    set:
      autoscaling.enabled: false
    asserts:
      - hasDocuments:
          count: 0
```

### Snapshot-тесты:

Snapshot фиксирует отрендеренный документ или значение по указанному YAML-пути. При расхождении проверяйте diff, затем отдельно подтверждайте новый результат.

```yaml
  - it: "should match snapshot"
    asserts:
      - matchSnapshot: {}  # Сравнить с сохранённым снапшотом
```

```bash
# Запустить тесты
helm unittest ./my-chart

# Обновить снапшоты
helm unittest ./my-chart --update-snapshot

# В CI
helm unittest ./my-chart --output-type JUnit --output-file test-results.xml
```

**Что тестировать:** имена ресурсов, labels, количество реплик, env-переменные, health probes, условные ресурсы (HPA, Ingress), RBAC-правила.

---

## Q43. Почему `helm install --verify` не прошёл с доверенным ключом издателя?

<a id="q43-что-такое-helm-provenance-и-как-подписывать-чарты"></a>

```bash
# Helm 4.3.3. Архив не меняли после подписи. Публичный ключ в переданном keyring соответствует издателю.
# Из OCI registry успешно получен chart, но provenance-слой для этой публикации отсутствует.
# В локальном кэше Helm нет provenance для digest архива. Запрос provenance к реестру его тоже не находит.

helm push demo-1.2.3.tgz oci://registry.example/charts
# При push рядом с архивом не было demo-1.2.3.tgz.prov.
helm install demo oci://registry.example/charts/demo --version 1.2.3 --verify --keyring ./publisher.gpg
```

Для `--verify` Helm нужен provenance, который привязывает имя и контрольную сумму пакета к подписи издателя. В этом запуске Helm 4.3.3 не нашёл provenance в кэше по digest архива и не смог получить его из реестра. Операция останавливается при получении provenance. Чтобы публикация содержала этот слой, положите `.tgz.prov` рядом с `.tgz` перед `helm push`. Для локального архива укажите доверенный публичный keyring и положите `.prov` рядом с пакетом. [OCI и provenance](https://helm.sh/docs/topics/registries/)

В отдельном сценарии клиент уже может иметь в кэше действительный provenance для тех же байтов и имени пакета. Helm 4.3.3 использует эту запись до обращения за слоем и всё равно сверяет имя, хеш и подпись с переданным keyring. Тогда проверка пакета может пройти при отсутствии слоя у текущей OCI-публикации. Наличие слоя проверяется отдельно по манифесту OCI. [Загрузка и проверка из кэша в Helm 4.3.3](https://github.com/helm/helm/blob/v4.3.3/pkg/downloader/chart_downloader.go#L289-L343)

**Helm Provenance** отвечает на два вопроса supply-chain-безопасности: **не подменили ли chart** (целостность) и **тот ли это издатель** (подлинность). Механизм — криптографическая подпись пакета на `GPG`: при упаковке рядом с `.tgz` кладётся файл `.prov` с контрольной суммой архива и PGP-подписью, а при установке Helm пересчитывает хеш и сверяет подпись с публичным ключом издателя. Если архив подменили или подписал не тот ключ — установка с `--verify` падает.

### Процесс подписания:

```bash
# 1. Создать GPG ключ
gpg --gen-key

# 2. Экспортировать публичный ключ для распространения
gpg --export --armor "My Helm Publisher" > pubkey.asc

# 3. Упаковать chart с подписью
helm package --sign \
  --key "My Helm Publisher" \
  --keyring ./fixture-secret-keyring.gpg \
  ./my-chart

# Результат: my-chart-1.0.0.tgz + my-chart-1.0.0.tgz.prov
```

### Верификация при установке:

```bash
# Подготовить отдельный legacy keyring из проверенного публичного ключа
gpg --dearmor < pubkey.asc > publisher.gpg

# Установить с верификацией
helm install my-app ./my-chart-1.0.0.tgz \
  --verify \
  --keyring ./publisher.gpg

# Только верификация без установки
helm verify my-chart-1.0.0.tgz --keyring ./publisher.gpg
```

### Файл .prov:

```
-----BEGIN PGP SIGNED MESSAGE-----
Hash: SHA512

name: my-chart
description: My application chart
version: 1.0.0
...

files:
  my-chart-1.0.0.tgz: sha256:abc123...
-----BEGIN PGP SIGNATURE-----
...
-----END PGP SIGNATURE-----
```

### Sigstore для OCI

OCI-артефакт можно проверять и внешней системой подписи. Например, в Cosign 3 проверяйте неизменяемый digest и точную identity издателя вместе с ожидаемым OIDC issuer. Угловые скобки ниже обозначают значения вашей политики поставки. Проверка OCI-подписи и встроенная проверка Helm provenance выполняются разными инструментами.

```bash
cosign verify \
  --certificate-identity '<expected-publisher-identity>' \
  --certificate-oidc-issuer '<trusted-oidc-issuer>' \
  'registry.example/charts/demo@sha256:<verified-digest>'
```

Для подписания Helm через GnuPG 2 экспортируйте ключ в legacy-формат, который умеет читать Helm, и защищайте временный секретный keyring. Документы о происхождении подтверждают целостность пакета и соответствие доверенному ключу. Политики допуска и проверка содержимого chart остаются отдельными этапами. [Helm provenance](https://helm.sh/docs/topics/provenance/) и [Cosign verification](https://docs.sigstore.dev/cosign/verifying/verify/).

---

## See also

- [Kubernetes](kubernetes-interview.md)
- [Docker](docker-interview.md)
- [Terraform](terraform-interview.md)
- [Стратегии деплоя](../cicd/deployment-strategies-interview.md)
- [CI/CD пайплайны](../cicd/pipeline-design-interview.md)
- [Git](git-interview.md)
- [Ansible](ansible-interview.md)
- [ArgoCD и GitOps](argocd-interview.md)
- [HashiCorp Consul](consul-interview.md)
- [Gradle и Maven](gradle-maven-interview.md)
