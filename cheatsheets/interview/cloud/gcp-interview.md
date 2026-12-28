---
title: "Вопросы на собеседовании: GCP (Google Cloud Platform)"
description: "GCP: Compute Engine, GKE, Cloud Run, Cloud Functions, Cloud Storage, BigQuery, Pub/Sub, Spanner, Firestore, IAM, networking, отличия от AWS, цены"
tags:
  - interview
  - cloud
  - gcp-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "GCP"
  - "Google Cloud Platform"
  - "GCP interview"
prerequisites:
  - "[[gcp-basics]]"
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `GCP (Google Cloud Platform)`

**Google Cloud Platform (GCP)** объединяет вычисления, хранилища, сети и управляемые сервисы. В этой шпаргалке разбираются BigQuery, GKE, Cloud Run, Cloud Functions, IAM и различия с AWS на конкретных сценариях.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [GCP Documentation](https://cloud.google.com/docs)
- [Google Cloud Architecture Framework](https://cloud.google.com/architecture/framework)
- [GCP Pricing](https://cloud.google.com/pricing)
- [GCP Free Tier](https://cloud.google.com/free)
- [Google SRE Book](https://sre.google/books/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое GCP и его ключевые отличия?](#q1--что-такое-gcp-и-его-ключевые-отличия)
- [Q2. (!) Как устроены Regions, Zones и Multi-region в GCP?](#q2--как-устроены-regions-zones-и-multi-region-в-gcp)
- [Q3. Как GCP организует ресурсы: projects и organizations?](#q3-как-gcp-организует-ресурсы-projects-и-organizations)

**Compute**
- [Q4. (!) Что такое Compute Engine (GCE) и его виртуальные машины?](#q4--что-такое-compute-engine-gce-и-его-виртуальные-машины)
- [Q5. (!) Что такое GKE (Google Kubernetes Engine)?](#q5--что-такое-gke-google-kubernetes-engine)
- [Q6. (!) Что такое Cloud Run и управляемые контейнеры?](#q6--что-такое-cloud-run-и-управляемые-контейнеры)
- [Q7. (!) Что такое Cloud Functions (FaaS) в GCP?](#q7--что-такое-cloud-functions-faas-в-gcp)
- [Q8. Что такое App Engine и зачем он нужен?](#q8-что-такое-app-engine-и-зачем-он-нужен)

**Storage**
- [Q9. (!) Что такое Cloud Storage и чем отличается от S3?](#q9--что-такое-cloud-storage-и-чем-отличается-от-s3)
- [Q10. Что такое Persistent Disks (блочное хранилище)?](#q10-что-такое-persistent-disks-блочное-хранилище)
- [Q11. Что такое Filestore (управляемый NFS)?](#q11-что-такое-filestore-управляемый-nfs)

**Databases**
- [Q12. (!) Что такое Cloud SQL?](#q12--что-такое-cloud-sql)
- [Q13. (!) Что такое Cloud Spanner?](#q13--что-такое-cloud-spanner)
- [Q14. Что такое Firestore?](#q14-что-такое-firestore)
- [Q15. Что такое Cloud Bigtable?](#q15-что-такое-cloud-bigtable)
- [Q16. Что такое Memorystore (Redis, Memcached)?](#q16-что-такое-memorystore-redis-memcached)

**Analytics**
- [Q17. (!) BigQuery — что особенного?](#q17--bigquery--что-особенного)
- [Q18. Что такое Dataflow (Apache Beam)?](#q18-что-такое-dataflow-apache-beam)
- [Q19. Чем Pub/Sub отличается от Kafka?](#q19-чем-pubsub-отличается-от-kafka)
- [Q20. Что такое Dataproc (управляемые Hadoop/Spark)?](#q20-что-такое-dataproc-управляемые-hadoopspark)

**Networking и Security**
- [Q21. (!) Как устроены VPC, subnets и firewalls в GCP?](#q21--как-устроены-vpc-subnets-и-firewalls-в-gcp)
- [Q22. Как работают Cloud CDN и Cloud Load Balancing?](#q22-как-работают-cloud-cdn-и-cloud-load-balancing)
- [Q23. (!) IAM в GCP — отличия от AWS?](#q23--iam-в-gcp--отличия-от-aws)
- [Q24. Что такое service accounts и как их использовать?](#q24-что-такое-service-accounts-и-как-их-использовать)

**AI/ML**
- [Q25. (!) Что такое Vertex AI?](#q25--что-такое-vertex-ai)
- [Q26. Что такое Gemini API?](#q26-что-такое-gemini-api)

**Сравнения**
- [Q27. (!) GCP против AWS — сильные и слабые стороны?](#q27--gcp-против-aws--сильные-и-слабые-стороны)
- [Q28. Когда выбирать GCP?](#q28-когда-выбирать-gcp)

## Q1. (!) Что такое GCP и его ключевые отличия?

**GCP (Google Cloud Platform)** объединяет облачные сервисы Google для вычислений, хранения, сетей, аналитики и ML. На практике различия с другими облаками видны в контрактах управляемых сервисов и в том, какую часть работы берёт на себя провайдер.

- **BigQuery** запускает SQL-аналитику без управления кластером. **Pub/Sub**, **Dataflow** и **Bigtable** можно связать в конвейер приёма, обработки и хранения событий.
- **GKE** управляет control plane Kubernetes. Выбор между Standard и Autopilot определяет, сколько контроля над узлами остаётся у команды.
- **AI/ML**. Gemini, Vertex AI (теперь Gemini platform) и TPU дают варианты для обучения и инференса. Выбор зависит от модели, поддерживаемых ускорителей и результатов замеров.
- **Сеть**. Одна VPC может включать подсети разных регионов. Глобальный внешний Application Load Balancer в Premium Tier даёт глобальную точку входа. Стоимость исходящего трафика зависит от региона, назначения и объёма.

При сравнении с AWS и Azure проверьте наличие обязательных сервисов, регионов и интеграций. Для команды с развёрнутым стеком цена переноса зависит от того, какие API и процессы придётся менять. Например, контейнер может работать в обоих облаках, а роли IAM, балансировщики и конвейер аналитики потребуют адаптации. [Сервисы Google Cloud](https://cloud.google.com/products) · [Модель VPC](https://docs.cloud.google.com/vpc/docs/vpc) · [Тарифы сети](https://cloud.google.com/vpc/network-pricing)

## Q2. (!) Как устроены Regions, Zones и Multi-region в GCP?

```
Фрагмент региона us-central1
  ├── Zone us-central1-a
  ├── Zone us-central1-b
  └── Zone us-central1-c

В зонах a и b работают две VM. Балансировщик переводит весь трафик
на оставшуюся VM, её мощности хватает. Каждый запрос читает файл
с единственного экспорта Filestore Zonal в a. Кеша и копий нет.
Что произойдёт при полной потере a? А при потере только b?
```

Регион состоит из нескольких изолированных зон. Multi-region обозначает географию размещения ресурса. Гарантии репликации зависят от сервиса.

- **Region** — географическое расположение (Iowa, Frankfurt, ...).
- **Zone** представляет отдельную область развёртывания внутри региона. Чтобы продолжить обслуживание после потери зоны, проверьте весь путь запроса. Трафик должен попасть на исправные экземпляры с достаточной ёмкостью. Каждая обязательная зависимость должна остаться доступной. Для записи в систему с кворумом должно хватать голосов. [Регионы и зоны Compute Engine](https://docs.cloud.google.com/compute/docs/regions-zones)
- **Multi-region** размещает данные в нескольких географических точках. Cloud Storage и Spanner используют разные протоколы репликации и дают разные гарантии при отказе региона.

При потере `a` балансировщик направит запрос на VM в `b`, но прочитать файл она не сможет. Вместе с `a` недоступен единственный NFS-экспорт. При потере только `b` в `a` остаются и VM, и файлы. Чтобы выдержать потерю любой одной зоны, можно перенести каталог на Filestore Regional и проверить доступ к нему с обеих VM при переключении. Даже тогда обе VM находятся в одном регионе. [Уровни Filestore](https://docs.cloud.google.com/filestore/docs/service-tiers) · [Кворум записи в Spanner](https://docs.cloud.google.com/spanner/docs/replication)

**Multi-region storage** в Cloud Storage даёт одно имя бакета. Успешная запись подтверждает хранение объекта как минимум в двух зонах исходного региона. Межрегиональная репликация идёт асинхронно. Если исходный регион недоступен до её завершения, прямое чтение текущего поколения без кеша может вернуть `500`, после которого запрос можно повторить. Такое чтение не подменяет новое поколение старым. [Репликация](https://docs.cloud.google.com/storage/docs/availability-durability) · [Согласованность](https://docs.cloud.google.com/storage/docs/consistency)

В S3 Multi-Region Access Point даёт общий endpoint поверх отдельных бакетов. Репликацию объектов между ними настраивают отдельно. [Репликация для S3 Multi-Region Access Point](https://docs.aws.amazon.com/AmazonS3/latest/userguide/MultiRegionAccessPointBucketReplication.html)

## Q3. Как GCP организует ресурсы: projects и organizations?

В GCP сервисные ресурсы приложения размещаются в **проектах**. Папки группируют проекты внутри организации.

```
Organization
  ├── Folder: Production
  │   ├── Project: my-app-prod
  │   └── Project: my-app-prod-data
  └── Folder: Development
      └── Project: my-app-dev

Команде поддержки нужен доступ к обычным журналам обоих проектов в
Production без доступа к Development. Других привязок и запретов нет.
Где задать одну IAM-привязку для обоих проектов? Что охватит та же
привязка, если вместо этого задать её на самом my-app-prod?
```

**Project** объединяет сервисные ресурсы, например VM и бакеты. На уровне проекта ведётся учёт потребления и применяются проектные квоты. Организация и папки стоят над проектом в иерархии.

**Зачем такая иерархия.** При проверке доступа учитываются применимые политики самого ресурса и его предков. Безусловная allow-привязка `roles/logging.viewer` на папке `Production` охватывает обычные журналы обоих проектов в этой папке при отсутствии применимого запрета. Та же привязка на `my-app-prod` охватывает его ресурсы. Для `my-app-prod-data` продолжают действовать собственная политика и политики его предков. [Иерархия ресурсов и IAM](https://docs.cloud.google.com/iam/docs/resource-hierarchy-access-control)

В AWS Organizations группирует аккаунты в organizational units. Политики SCP ограничивают доступные разрешения в аккаунтах-участниках. Фактические разрешения задаются соответствующими политиками IAM. [AWS Organizations и SCP](https://docs.aws.amazon.com/organizations/latest/userguide/orgs_manage_policies_scps.html)

## Q4. (!) Что такое Compute Engine (GCE) и его виртуальные машины?

**Compute Engine (GCE)** — это IaaS: виртуальные машины, которыми вы управляете сами (ОС, патчи, масштабирование). Прямой аналог AWS EC2.

```text
Для приложения нужна VM Compute Engine серии N2 с 4 vCPU и 12 GiB RAM.
Команда разворачивает свою гостевую ОС. Как задать нужную конфигурацию
и какие обязанности останутся у команды?
```

**Семейства машин (machine families)** подбирают под профиль нагрузки:
- **General-purpose** включает N1, N2, N2D, E2 и C3. C3 рассчитана в том числе на требовательные к производительности нагрузки. При покупке некоторых обязательств gcloud и REST используют для C3 значение семейства `Compute-optimized`. [Каталог General-purpose](https://docs.cloud.google.com/compute/docs/general-purpose-machines#c3_series) · [Обязательства по ресурсам](https://docs.cloud.google.com/compute/docs/instances/signing-up-committed-use-discounts)
- **Compute-optimized** включает C2 и C2D. Эти серии подходят для вычислительных нагрузок с высокими требованиями к CPU. [Каталог Compute-optimized](https://docs.cloud.google.com/compute/docs/compute-optimized-machines)
- **Memory-optimized** — M1, M2, M3 (много RAM: in-memory БД, SAP HANA).
- **GPU/ускорители** — A2, G2 (NVIDIA), а также TPU для ML.

**Custom machine types** позволяют подобрать число vCPU и объём памяти в поддерживаемых сериях. Серия задаёт допустимые числа vCPU, диапазон памяти на vCPU и шаг размера памяти. Например, `n2-custom-4-12288` задаёт 4 vCPU и 12 GiB RAM. Подбор размера помогает сократить плату за неиспользуемые ресурсы. [Пользовательские типы машин](https://docs.cloud.google.com/compute/docs/instances/creating-instance-with-custom-machine-type)

**Скидки** (три способа платить меньше):
- **Sustained Use Discounts** начисляются **автоматически** для подходящих ресурсов. Размер скидки зависит от серии и использования за месяц. Например, C3 и E2 не получают SUD. [Скидки Compute Engine](https://docs.cloud.google.com/docs/compute-area/vcpus)
- **Committed Use Discounts** — за обязательство использовать ресурсы 1–3 года; глубже, но требуют планирования.
- **Spot VMs** развивают модель Preemptible и используют отдельный provisioning model `SPOT`. Compute Engine может прервать Spot VM в любой момент. Если команда сама не задала предел времени работы, у Spot нет обязательного лимита в 24 часа, который действует у Preemptible. Скидка на подходящие ресурсы может достигать 91%. Такой режим подходит для batch-задач, способных возобновиться после остановки. [Spot VMs](https://docs.cloud.google.com/compute/docs/instances/spot) · [Preemptible VMs](https://docs.cloud.google.com/compute/docs/instances/preemptible)

## Q5. (!) Что такое GKE (Google Kubernetes Engine)?

**GKE** управляет control plane Kubernetes. Режим кластера определяет, кто настраивает узлы и как оплачиваются ресурсы рабочих нагрузок.

- **Standard**. Команда задаёт типы машин и конфигурацию пулов узлов. Обычные пулы тарифицируются по ресурсам Compute Engine. С Autopilot ComputeClass Google может управлять узлами отдельных workloads в Standard-кластере. [Autopilot ComputeClasses](https://docs.cloud.google.com/kubernetes-engine/docs/concepts/about-autopilot-mode-standard-clusters)
- **Autopilot**. Google создаёт и обслуживает узлы. Для рабочих нагрузок общего назначения биллинг учитывает запрошенные ресурсы Pod. Для нагрузок, выбирающих конкретную серию машин или ускоритель, может действовать тарификация за весь узел с надбавкой за управление Autopilot. [Сравнение режимов GKE](https://docs.cloud.google.com/kubernetes-engine/docs/resources/autopilot-standard-feature-comparison) · [Тарификация GKE](https://cloud.google.com/kubernetes-engine/pricing)

GKE поддерживает обновление control plane и узлов. Для автомасштабирования Pod настраивают HPA и метрики, а автомасштабирование узлов выделяет ёмкость под потребности workloads. **Workload Identity Federation for GKE** даёт Pod доступ к Google Cloud API через IAM без файлов с ключами. Для связи сервисов в нескольких кластерах можно использовать Cloud Service Mesh.

Подробнее см. [Kubernetes](../devops/kubernetes-interview.md).

## Q6. (!) Что такое Cloud Run и управляемые контейнеры?

**Cloud Run** запускает контейнеры и масштабирует их по нагрузке. Команда поставляет образ и настраивает сервис. В примере образ уже опубликован в Artifact Registry, а контейнер слушает порт 8080.

```bash
# В проекте my-project ещё нет сервиса my-service в us-central1.
# Образ уже опубликован, контейнер слушает порт 8080.
gcloud run deploy my-service --project=my-project --region=us-central1 \
  --image=us-central1-docker.pkg.dev/my-project/my-repo/my-image \
  --port=8080 --scaling=auto --min=0
```

**Особенности сервиса Cloud Run:**

- При автоматическом масштабировании и минимуме в 0 инстансов сервис может масштабироваться до нуля. Новый запрос запускает инстанс. При минимуме выше нуля сервис сохраняет прогретую ёмкость, за которую может начисляться плата. [Автомасштабирование Cloud Run](https://docs.cloud.google.com/run/docs/about-instance-autoscaling)
- В примере `--min=0` задаёт минимум на уровне сервиса, а старых ревизий ещё нет. У существующего сервиса проверьте также минимум отдельных ревизий. Ревизия с собственным минимумом может оставаться активной, если она участвует в распределении трафика или у неё есть тег. [Минимум инстансов в Cloud Run](https://docs.cloud.google.com/run/docs/configuring/min-instances)
- Запуск по HTTP или через доставку событий на HTTP-эндпоинт. Поддерживаются WebSocket, HTTP/2 и gRPC.
- Таймаут HTTP-запроса настраивается до 60 минут. Для сравнения, с 19 ноября 2026 года AWS Lambda Event Functions on demand в коммерческих регионах поддерживают таймаут до 30 минут. У Lambda Managed Instances предел зависит от способа вызова. [Таймаут Cloud Run](https://docs.cloud.google.com/run/docs/configuring/request-timeout) · [Обновление лимита AWS Lambda](https://aws.amazon.com/about-aws/whats-new/2026/11/aws-lambda-30-minute-ondemand-event-functions/)
- До 32 GiB памяти и 8 vCPU на инстанс. Настраиваемая **concurrency** позволяет обслуживать несколько запросов в одном контейнере. AWS Lambda с типом вычислений `Lambda (default)` выполняет один вызов на окружение одновременно. Lambda Managed Instances допускают несколько вызовов в одном окружении. Для I/O-bound сервиса подбирают concurrency по нагрузочному тесту с учётом задержки и лимитов зависимостей. [Лимиты Cloud Run](https://docs.cloud.google.com/run/quotas) · [Lambda Managed Instances](https://docs.aws.amazon.com/lambda/latest/dg/lambda-managed-instances.html)

**Cloud Run Jobs** запускает контейнеры для batch-задач. Job завершается после выполнения и не обслуживает HTTP-запросы.

## Q7. (!) Что такое Cloud Functions (FaaS) в GCP?

**Cloud Run functions** (прежнее название Cloud Functions) реализует FaaS. Вы пишете обработчик, а Google управляет запуском и масштабированием. Аналог в AWS есть в Lambda.

**Два поколения:**
- **Gen 1** — изначальный FaaS с рядом ограничений (по таймаутам, ресурсам, concurrency).
- **Gen 2** развёртывается на Cloud Run и поддерживает более высокие лимиты ресурсов и несколько одновременных запросов на инстанс. Команда `gcloud functions deploy --gen2` в примере использует Cloud Functions v2 API. Cloud Run также позволяет развёртывать функции через собственный API. [Поколения и API](https://docs.cloud.google.com/run/docs/functions/comparison)

**Триггеры** — что запускает функцию: HTTP, Pub/Sub, Cloud Storage (загрузка файла), Firestore (изменение документа), Eventarc (универсальная шина событий).

```text
main.py
    import functions_framework

    @functions_framework.http
    def hello_http(request):
        return "Hello"

requirements.txt
    functions-framework>=3,<4

Команда из каталога с этими файлами
    gcloud functions deploy hello-http --gen2 --runtime=python311 --trigger-http --source=. --entry-point=hello_http
```

Имя ресурса `hello-http` и имя Python-обработчика `hello_http` различаются. Флаг `--entry-point` связывает ресурс с обработчиком. Без него CLI берёт имя ресурса. [gcloud functions deploy](https://docs.cloud.google.com/sdk/gcloud/reference/functions/deploy) · [Cloud Run functions на Python](https://docs.cloud.google.com/run/docs/write-functions)

Для функции достаточно обработчика и конфигурации триггера. Сервис Cloud Run даёт больше контроля, если нужен собственный контейнер или приложение с несколькими маршрутами.

## Q8. Что такое App Engine и зачем он нужен?

```text
Команда сравнивает App Engine Standard и Flexible для одного сервиса.
Для обеих сред рассматривают автоматическое масштабирование при отсутствии
трафика. В Standard выбран поддерживаемый рантайм и задан нулевой минимум.
Может ли каждая среда оставить ноль работающих инстансов?
```

**App Engine** запускает веб-приложения и сервисы на управляемой платформе. Google обслуживает инфраструктуру, маршрутизацию и балансировку. Команда развёртывает версии приложения и выбирает, как направить на них трафик.

- **Standard** запускает приложение в изолированной среде с поддерживаемым рантаймом. При автоматическом масштабировании и минимуме в 0 инстансов сервис может масштабироваться до нуля.
- **Flexible** запускает Docker-контейнеры на VM Compute Engine. Можно использовать собственный рантайм и системные зависимости. В среде остаётся как минимум один экземпляр, а запуск экземпляра обычно занимает больше времени, чем в Standard.

Например, для существующего сервиса на поддерживаемом рантайме Standard подходит при редком трафике с допустимым холодным стартом. Flexible имеет смысл при зависимости от системной библиотеки, которую нужно включить в собственный образ. Для новых проектов Google рекомендует оценивать **Cloud Run** как альтернативу App Engine. [Среды App Engine](https://docs.cloud.google.com/appengine/docs/the-appengine-environments)

## Q9. (!) Что такое Cloud Storage и чем отличается от S3?

**Cloud Storage** — объектное хранилище GCP, прямой аналог Amazon S3: вы храните файлы (объекты) в бакетах и обращаетесь к ним по API.

**Классы хранения** — это компромисс «цена хранения против частоты доступа»: чем реже читаете, тем дешевле хранение, но выше плата за извлечение.
- **Standard** — горячие данные, частый доступ.
- **Nearline** для данных, которые читают примерно раз в месяц или реже.
- **Coldline** — обращения реже раза в квартал.
- **Archive** для долгосрочного холодного архива.

```text
Изначально в бакете Cloud Storage с локацией multi-region доступна версия v1.
PUT версии v2 завершился успешно. До копирования v2 в другой регион исходный
регион стал недоступен. Клиент делает прямой GET текущего поколения объекта
по прежнему имени бакета, без кеша. Какой результат допускает Cloud Storage?
```

**Чем отличается от S3:**
- **Единое имя бакета в multi-region.** Запись подтверждается после сохранения в нескольких зонах исходного региона. Cloud Storage асинхронно копирует объект в другой регион. S3 Multi-Region Access Point даёт общий endpoint, который направляет запросы в отдельные бакеты, а репликация настраивается отдельно. Если MRAP направит запрос в бакет, где объекта ещё нет, он может вернуть `404`. [Cloud Storage](https://docs.cloud.google.com/storage/docs/availability-durability) · [S3](https://docs.aws.amazon.com/AmazonS3/latest/userguide/MultiRegionAccessPointBucketReplication.html)
- Версионирование объектов и lifecycle-политики (автоматический перевод в холодные классы или удаление по возрасту).
- **Строгая согласованность (strong consistency)** для чтения объектов после записи и для listing. В показанном сбое прямой GET может вернуть `500`, после которого запрос можно повторить. Когда новое поколение доступно, прямой GET возвращает v2. Публичный HTTP-кеш может продолжать выдавать ранее закешированную v1 до истечения её свежести. Изменения IAM распространяются с задержкой. [Согласованность Cloud Storage](https://docs.cloud.google.com/storage/docs/consistency)
- **Доступ к объектам.** Cloud Storage поддерживает IAM и, в режиме fine-grained, объектные ACL. При включённом uniform bucket-level access доступ определяется через IAM, а чтение и изменение ACL возвращают `400 Bad Request`. [Uniform bucket-level access](https://docs.cloud.google.com/storage/docs/uniform-bucket-level-access)
- **Совместимость инструментов.** HMAC-ключи служат для подписи запросов к Cloud Storage XML API. При переносе S3-клиента меняют endpoint и credentials и проверяют используемые операции XML API, в том числе модель доступа. Например, загрузка объекта может пройти, а попытка установить ACL для того же объекта при uniform bucket-level access завершится ошибкой. [Миграция с Amazon S3](https://docs.cloud.google.com/storage/docs/aws-simple-migration)

**Egress (исходящий трафик)** сравнивают по фактическим объёмам и направлениям передачи данных. [Тарифы Cloud Storage](https://cloud.google.com/storage/pricing) · [Тарифы Amazon S3](https://aws.amazon.com/s3/pricing/)

## Q10. Что такое Persistent Disks (блочное хранилище)?

**Persistent Disks** предоставляет сетевое блочное хранилище для VM в Compute Engine (аналог AWS EBS). Диск подключается к VM как сетевой блочный том и сохраняется при остановке VM. При удалении VM настройка `autoDelete` может удалить и том. Для переноса укажите, что диск нужно сохранить, например через `--keep-disks=data` для диска данных, и подключите его к совместимой VM в нужной локации. Для зонального диска это та же зона. [Сохранение диска при удалении VM](https://docs.cloud.google.com/compute/docs/instances/deleting-instance#delete_compute_instances_and_preserve_disks)

```text
На ВМ Compute Engine есть отдельный зональный Persistent Disk с данными.
У тома включён autoDelete. Старую ВМ нужно удалить, а затем запустить
приложение на совместимой ВМ в той же зоне. Как сохранить именно этот
том и переиспользовать его без восстановления из снимка?
```

**Типы** — выбор по соотношению цена/IOPS:
- **pd-standard** — HDD, самый дешёвый, для пропускной способности, а не задержки.
- **pd-balanced** — SSD, сбалансированный по цене и производительности (дефолт для большинства).
- **pd-ssd** — SSD, производительный, для требовательных к IOPS нагрузок.
- **pd-extreme** — максимальный IOPS с настраиваемой производительностью.

**Hyperdisk** (новее) — следующее поколение с ещё более гибкой настройкой под экстремальные нагрузки.

**Снимки и отказ зоны:**
- Встроенное расписание снимает диск автоматически. Снимок работающего приложения без подготовки даёт crash-consistent состояние. При восстановлении могут потребоваться журналы ФС и приложения. Для application-consistent снимка Persistent Disk на Linux сначала остановите приём новых записей и дождитесь завершения текущих транзакций. Затем сбросьте буферы средствами СУБД и синхронизируйте файловую систему. Держите писателей приостановленными до захвата снимка. При `guest-flush` подготовку выполняет pre-скрипт, а post-скрипт после захвата снимает блокировку и возобновляет запись. Поведение при сбое и согласованность проверяйте по процедуре для конкретной ОС и СУБД, включая пробное восстановление. [Application-consistent snapshots на Linux](https://docs.cloud.google.com/compute/docs/disks/creating-linux-application-consistent-pd-snapshots)
- **Региональный Persistent Disk** реплицируется между двумя зонами региона. В состоянии `Fully replicated` обе реплики синхронизированы. Диск подтверждает запись после сохранения в обеих зонах. Если после этого отказывает основная зона, уцелевшая реплика содержит подтверждённые записи до отказа. Для диска данных с одним писателем выполните `force-attach` к совместимой резервной VM в зоне уцелевшей реплики. После успешного подключения Compute Engine блокирует запись старой VM на этот диск. Затем смонтируйте том, восстановите состояние приложения, проверьте готовность и переключите трафик. В режиме multi-writer операция `force-attach` недоступна.
- В состоянии `Degraded` диск может подтвердить запись после сохранения только на актуальной реплике. Если эта зона безвозвратно потеряна до синхронизации второй реплики, могут потеряться и подтверждённые изменения. План восстановления должен учитывать это окно и доступную версию снимка. [Состояния репликации и переключение диска](https://docs.cloud.google.com/compute/docs/disks/repd-failover#failure_scenarios)

## Q11. Что такое Filestore (управляемый NFS)?

```text
Несколько VM в разных зонах одного региона монтируют общий NFS-каталог
медиафайлов. После отказа одной зоны уцелевшим VM нужен доступ к каталогу.
GKE, Filestore CSI и несколько отдельных NFS-экспортов не требуются.
Какое хранилище подходит и какой уровень Google рекомендует для него?
```

**Filestore** даёт нескольким VM доступ к одним и тем же файлам через управляемую файловую систему NFS. Аналог в AWS называется EFS. Persistent Disk в обычном режиме подключается как блочный том к одной VM. У отдельных типов дисков есть режимы совместного блочного доступа, для которых приложение или кластерная ФС координируют работу с данными. [Совместное использование дисков](https://docs.cloud.google.com/compute/docs/disks/sharing-disks-between-vms)

- **Basic HDD** и **Basic SSD** поддерживают объём до 63,9 TiB.
- **Regional** обеспечивает региональную доступность при отказе зоны. Это рекомендуемый уровень для общего NFS-каталога нескольких VM из примера.
- **Enterprise** тоже даёт региональную доступность. Google рекомендует этот уровень для Filestore multishares и создания инстансов через Filestore CSI. [Сравнение уровней](https://docs.cloud.google.com/filestore/docs/service-tiers) · [Уровень Enterprise](https://docs.cloud.google.com/filestore/docs/service-tiers-enterprise)
- **Zonal** размещается в одной зоне и заменяет прежний High Scale SSD. [Ёмкость по уровням](https://docs.cloud.google.com/filestore/docs/creating-instances) · [Уровень Zonal](https://docs.cloud.google.com/filestore/docs/service-tiers-zonal)

Пример нагрузки для Filestore: несколько VM одновременно читают и пишут общие медиафайлы по NFS.

## Q12. (!) Что такое Cloud SQL?

```text
Приложение в VPC переходит на подключение к региональному Cloud SQL for
PostgreSQL (HA) по новому private IP через private services access.
Прежний public IP и разрешённая сеть для внешнего клиента сохранены.
Cloud SQL Data API сейчас выключен. Команда также рассматривает сценарий,
в котором public IP удалят, а Data API включат для авторизованного клиента.
Как Cloud SQL переживает отказ зоны и какие пути подключения доступны
в каждом сценарии?
```

**Cloud SQL** — управляемые реляционные БД: GCP берёт на себя установку, патчи, бэкапы и отказоустойчивость, а вы работаете с привычной СУБД. Аналог AWS RDS.

**Поддерживаемые движки:** PostgreSQL, MySQL, SQL Server.

**Что даёт «управляемость» на практике:**
- Автоматические бэкапы и **PITR** (point-in-time recovery) дают восстановление на выбранный момент в пределах доступной истории. В Cloud SQL for PostgreSQL PITR создаёт отдельный экземпляр. [PostgreSQL PITR](https://docs.cloud.google.com/sql/docs/postgres/backup-recovery/pitr)
- **High Availability**. В современной региональной конфигурации PostgreSQL запись синхронно сохраняется на дисках в основной и резервной зонах до подтверждения коммита. При переключении резервный экземпляр становится основным, а клиенты восстанавливают соединения. [Контракт HA Cloud SQL for PostgreSQL](https://docs.cloud.google.com/sql/docs/postgres/high-availability)
- **Read-реплики** — горизонтальное масштабирование чтения, разгрузка primary.
- PostgreSQL и MySQL поддерживают IAM-аутентификацию для входа в БД. У SQL Server IAM регулирует операции Google Cloud с экземплярами и бэкапами, а для входа в СУБД действует отдельная аутентификация. [Аутентификация Cloud SQL for SQL Server](https://docs.cloud.google.com/sql/docs/sqlserver/built-in-authentication)
- **Сетевой доступ**. Private IP через private services access даёт приложению частный маршрут из VPC. Public IP может оставаться включённым одновременно. В первом сценарии прежний клиент из разрешённой сети по-прежнему может обращаться к публичному адресу при действующих настройках доступа и аутентификации. Удаление public IP закрывает этот путь. **Data API** управляется отдельно и по умолчанию выключен. Если его включить, авторизованный клиент может обращаться через Data API из интернета даже к инстансу с одним private IP. Когда требование состоит в отключении обоих публичных путей из примера, проверяйте отсутствие public IP и состояние Data API отдельно. [Способы подключения](https://docs.cloud.google.com/sql/docs/postgres/connection-options) · [Настройки Cloud SQL и Data API](https://docs.cloud.google.com/sql/docs/postgres/instance-settings#data-api-access)

Для требовательных PostgreSQL-нагрузок в GCP есть **AlloyDB** (с 2022). Это PostgreSQL-совместимая БД с переработанным движком. Её можно сравнить с Cloud SQL и AWS Aurora на своём профиле транзакций и чтений.

## Q13. (!) Что такое Cloud Spanner?

**Cloud Spanner** сочетает горизонтальное распределение данных с SQL и ACID-транзакциями, в том числе в нескольких регионах.

**За счёт чего это работает:**
- **Горизонтальное масштабирование SQL**. Spanner автоматически делит данные на диапазоны ключей и сохраняет ACID-гарантии для транзакций между диапазонами. Добавление узлов может повысить пропускную способность, если работа распределена между ними. Например, при вставке по возрастающей метке времени в начале первичного ключа все новые записи могут попадать в один горячий диапазон. Тогда стоит проверить распределение записей по ключам. [Проектирование ключей Spanner](https://docs.cloud.google.com/spanner/docs/schema-design)
- В режиме **`SERIALIZABLE`** (по умолчанию) Spanner даёт **внешнюю согласованность**. Если одна транзакция завершилась до начала другой, этот порядок сохраняется в наблюдаемой истории. **TrueTime** даёт границы неопределённости времени, которые Spanner использует при выборе времени коммита. [TrueTime и внешняя согласованность](https://docs.cloud.google.com/spanner/docs/true-time-external-consistency)
- SLA **99,999%** для подходящих многорегиональных конфигураций. [SLA Spanner](https://cloud.google.com/spanner/sla)
- ACID-транзакции, работающие даже **между регионами**.
- PostgreSQL-совместимый интерфейс — можно писать привычный SQL.
- В поддерживаемых конфигурациях управляемое автомасштабирование меняет вычислительную ёмкость в заданном диапазоне.

**Сценарии применения:**
- Глобальные финансовые системы (где недопустимо рассогласование).
- Multi-region приложения, которым нужна сильная согласованность.
- Приложения, переросшие один инстанс PostgreSQL по объёму или нагрузке.

Стоимость зависит от редакции, топологии и вычислительной ёмкости. При выборе распределённой SQL-БД можно сравнить Spanner с управляемыми предложениями, например CockroachDB Cloud, по транзакционным гарантиям, задержке между регионами и стоимости нужной топологии. [CockroachDB Cloud](https://www.cockroachlabs.com/cockroachdb/pricing/)

## Q14. Что такое Firestore?

**Firestore** — документная NoSQL-база (аналог DynamoDB / MongoDB), но с уклоном в клиентские приложения. Её главная фишка — реальное время и работа прямо из мобильного/веб-клиента, поэтому Firestore часто берут как бэкенд без бэкенда.

**Что её выделяет:**
- **Синхронизация в реальном времени** — клиент подписывается на данные и получает обновления push-ом, без поллинга.
- SDK для mobile/web с **офлайн-режимом**: приложение работает без сети, а изменения синхронизируются при восстановлении связи.
- Строгая согласованность.
- Иерархическая модель данных: collections → documents → subcollections.
- Автомасштабирование без управления узлами.

**Два режима:**
- **Native mode** — рекомендуемый: реальное время, офлайн, mobile-SDK.
- **Datastore mode** — ради обратной совместимости со старым Datastore (без realtime-фич).

**Сценарии применения:** мобильные приложения, чат в реальном времени, инструменты для совместной работы — всё, где клиентам нужно мгновенно видеть чужие изменения.

## Q15. Что такое Cloud Bigtable?

**Cloud Bigtable** — wide-column NoSQL для огромных объёмов с высокой пропускной способностью (аналог HBase, Cassandra). Это та же технология, на которой работают Search, Maps и Gmail, отданная как сервис.

**Сильные стороны:**
- **Петабайтный масштаб** — миллионы операций чтения/записи в секунду.
- Низкая задержка для доступа по ключу при равномерном распределении нагрузки. Проверяйте хвост задержки на своём профиле запросов.
- **HBase-совместимый API.** Перед миграцией проверьте используемые операции и расширения. Bigtable не поддерживает HBase coprocessors и отбрасывает пользовательские теги ячеек перед записью. Если фильтрация или обогащение зависели от coprocessor, эту обработку придётся реализовать отдельно. [Отличия Bigtable от HBase](https://docs.cloud.google.com/bigtable/docs/hbase-differences)

**Важное ограничение.** Ключ строки определяет данные, которые можно изменить атомарно. В пакетном RPC `MutateRows` каждая запись пакета применяет мутации к своей строке атомарно. Весь пакет может завершиться частично, и результат возвращается по отдельным записям. Например, запись `order#42` может пройти, а `order#43` завершиться ошибкой. [Контракт MutateRows](https://docs.cloud.google.com/bigtable/docs/reference/data/rpc/google.bigtable.v2#google.bigtable.v2.Bigtable.MutateRows)

**Сценарии применения** — нагрузки с огромным потоком записей и предсказуемым доступом по ключу:
- Временные ряды (финансы, IoT, мониторинг).
- AdTech-аналитика.
- Персонализация.
- Раздача ML-фич (feature serving).

**Стоимость** считайте по редакции, региону, числу узлов и объёму хранения с учётом реплик и сетевого трафика. В примере Google один узел Enterprise в Iowa (`us-central1`) за 30 суток даёт `1 × 30 × 24 × $0,65 = $468` только за вычисления. [Тарифы Bigtable](https://cloud.google.com/bigtable/pricing)

## Q16. Что такое Memorystore (Redis, Memcached)?

**Memorystore** объединяет управляемые in-memory-хранилища Google Cloud. Сервис обслуживает серверы и обновления. Клиент использует протокол выбранного движка. Сопоставимый сервис AWS называется ElastiCache.

- **Memorystore for Redis**. Basic Tier даёт один узел без репликации. Standard Tier реплицирует данные асинхронно и переключается на реплику при отказе основного узла. Если основной узел успел подтвердить `SET`, а реплика ещё не получила изменение, после переключения ключ может отсутствовать. В сценарии с кешем приложение перечитывает значение из базы. [Отказоустойчивость Redis](https://docs.cloud.google.com/memorystore/docs/redis/high-availability-for-memorystore-for-redis) [Уровни Redis](https://docs.cloud.google.com/memorystore/docs/redis/redis-tiers)
- **Memorystore for Valkey** использует Redis-совместимый протокол. Для высокой доступности выбирают размещение по нескольким зонам и реплики, которые могут стать основными при отказе. [Реплики Valkey](https://docs.cloud.google.com/memorystore/docs/valkey/ha-and-replicas)
- **Memorystore for Memcached** Google перестал рекомендовать 20 января 2026 года. После 1 февраля 2027 года создание инстансов ограничат проектами, в которых уже есть Memcached. По опубликованному графику пользоваться сервисом можно до 31 января 2029 года включительно. Для миграции Google рекомендует Valkey. [График вывода Memcached](https://docs.cloud.google.com/memorystore/docs/memcached/deprecation/memcached)

## Q17. (!) BigQuery — что особенного?

**BigQuery** представляет собой serverless-хранилище данных (DWH). BigQuery распределяет этапы SQL-запроса по доступным вычислительным ресурсам. Команда проектирует таблицы и запросы, а сервис управляет вычислительной инфраструктурой.

**Что делает его особенным:**
- **Serverless** — никакой инфраструктуры: нет кластеров, которые надо поднимать и масштабировать.
- **Петабайтный масштаб** поддерживается за счёт распределённого выполнения. Задержка конкретного запроса зависит от плана, объёма чтения, доступных слотов и конкуренции за них.
- **On-demand** учитывает объём обработанных байтов. В **capacity pricing** вычисления оплачивают по ёмкости в слотах за время. У reservation может быть постоянный оплачиваемый baseline и дополнительная ёмкость от autoscaling. При пике дополнительная ёмкость влияет на счёт. [Тарификация BigQuery](https://cloud.google.com/bigquery/pricing) · [Слоты и автомасштабирование](https://docs.cloud.google.com/bigquery/docs/slots)
- **GoogleSQL** основан на стандартном SQL и добавляет функции и типы BigQuery.
- **Встроенный ML** (BigQuery ML): модели обучаются прямо в SQL через `CREATE MODEL`, без выгрузки данных в отдельный ML-стек.
- **Multi-cloud из коробки** (BigQuery Omni) — запросы к данным в AWS S3 и Azure без копирования.
- **Streaming-вставки** — данные доступны для запросов почти в реальном времени.
- Геопространственные функции для работы с координатами.

```sql
-- Данные и job находятся в Iowa (us-central1). Проект использует on-demand.
-- Как измеряется объём вычислений для этого CREATE MODEL?
CREATE MODEL `mydataset.mymodel`
OPTIONS(model_type='linear_reg') AS
SELECT label, feature1, feature2 FROM `mydataset.training`;
```

**Стоимость модели в листинге.** Для `CREATE MODEL` с `model_type='linear_reg'` действует отдельная операция тарификации создания модели. В Iowa ставка on-demand на 13 декабря 2026 года составляет 312,50 доллара США за TiB тарифицируемой обработки, с меткой биллинга `bqml_linear_reg_training`. Например, 0,5 TiB тарифицируемой обработки по этой ставке дают 156,25 доллара США до скидок и налогов. Ставку аналитического `SELECT` для этого обучения применять нельзя. При capacity встроенная модель может использовать слоты Enterprise или Enterprise Plus с применимым назначением `QUERY` в локации задания. Standard не включает BigQuery ML. [Тарифы BigQuery ML](https://cloud.google.com/bigquery/pricing#bigquery_ml_pricing) · [Редакции BigQuery](https://docs.cloud.google.com/bigquery/docs/editions-intro) · [Назначения reservation](https://docs.cloud.google.com/bigquery/docs/reservations-workload-management)

**Объём результата и объём чтения.** Пусть `orders` разбита на партиции по `order_date`. `SELECT SUM(amount) FROM orders` и тот же запрос с `WHERE order_date = DATE '2026-12-01'` возвращают по одному значению. При выполнении без кеша первый читает колонки запроса по всей истории, второй исключает остальные партиции. В on-demand оцените байты через dry run, а при capacity сравните план выполнения, использование слотов и задержку. Выбор нужных колонок, партиционирование и кластеризация помогают сократить чтение. [Оценка стоимости запросов](https://docs.cloud.google.com/bigquery/docs/best-practices-costs)

Подробнее — в [Data Warehousing](../data-engineering/data-warehousing-interview.md).

## Q18. Что такое Dataflow (Apache Beam)?

**Dataflow** — управляемый рантайм для конвейеров **Apache Beam**: вы описываете пайплайн обработки данных в Beam-API, а Dataflow запускает его и сам управляет воркерами. GCP снимает с вас эксплуатацию кластера.

**Главная ценность — единая модель для batch и streaming.** Apache Beam позволяет описать обработку один раз, а затем гонять её как над историческими данными (batch), так и над потоком (streaming) — не переписывая логику под два разных движка.

**Что даёт Dataflow:**
- **Один движок для batch + streaming** (через Beam).
- Автомасштабирование воркеров под нагрузку.
- Dataflow в режиме **exactly-once streaming** дедуплицирует результаты повторной обработки. Для записи в BigQuery пример использует `STORAGE_WRITE_API` с семантикой exactly-once. Повторный запуск `DoFn` может повторить внешний HTTP-вызов или другой побочный эффект. Такой эффект требует собственной идемпотентности. [Dataflow exactly-once](https://docs.cloud.google.com/dataflow/docs/concepts/exactly-once) · [Запись в BigQuery](https://docs.cloud.google.com/dataflow/docs/guides/write-to-bigquery)
- Готовая интеграция с BigQuery, Pub/Sub, GCS.

Один запуск читает либо исторический файл из Cloud Storage, либо поток Pub/Sub. В обоих входах полезная нагрузка содержит тип события. Издатель Pub/Sub также ставит время возникновения события в атрибут `event_time` в формате RFC 3339. Для двух запусков задают отдельные выходные таблицы.

```java
// Java Beam 2.78.0, Dataflow в режиме exactly-once для потока.
// file: gs://demo-events/history.txt, topic: projects/demo-project/topics/events.
// В Pub/Sub получены два сообщения с телом view:
// event_time=2026-12-11T10:00:58Z, публикация в 10:01:02 UTC;
// event_time=2026-12-11T10:01:10Z, публикация в 10:01:11 UTC.
// Это два разных события с разными Pub/Sub message ID, по одной доставке.
// Оба сообщения поступили до закрытия их окон по watermark.
// В этой конфигурации withIdAttribute не задан.
// table: project:dataset.table.
PCollection<String> events;
if (streaming) {
    events = pipeline.apply(PubsubIO.readStrings().fromTopic(topic)
            .withTimestampAttribute("event_time"))
        .apply(Window.into(FixedWindows.of(Duration.standardSeconds(60))));
} else {
    events = pipeline.apply(TextIO.read().from(file));
}

TableSchema schema = new TableSchema().setFields(List.of(
    new TableFieldSchema().setName("event_type").setType("STRING"),
    new TableFieldSchema().setName("event_count").setType("INT64"),
    new TableFieldSchema().setName("window_start").setType("TIMESTAMP")
        .setMode("NULLABLE")
));

PCollection<TableRow> rows = events.apply(Count.<String>perElement())
    .apply(ParDo.of(new DoFn<KV<String, Long>, TableRow>() {
        @ProcessElement
        public void process(@Element KV<String, Long> count, BoundedWindow window,
                            OutputReceiver<TableRow> out) {
            TableRow row = new TableRow()
                .set("event_type", count.getKey())
                .set("event_count", count.getValue());
            if (window instanceof IntervalWindow) {
                IntervalWindow interval = (IntervalWindow) window;
                row.set("window_start", interval.start().toString());
            }
            out.output(row);
        }
    }))
    .setCoder(TableRowJsonCoder.of());

BigQueryIO.Write<TableRow> write = BigQueryIO.writeTableRows()
    .to(table)
    .withSchema(schema)
    .withWriteDisposition(BigQueryIO.Write.WriteDisposition.WRITE_APPEND)
    .withMethod(BigQueryIO.Write.Method.STORAGE_WRITE_API);

if (streaming) {
    write = write.withTriggeringFrequency(Duration.standardSeconds(5));
}
rows.apply(write);
```

Для запуска нужны коннекторы Beam для Google Cloud, DataflowRunner и существующий набор данных BigQuery. Для потока включите streaming в режиме exactly-once. После закрытия окон результат для двух сообщений такой:

```text
event_type | event_count | window_start (UTC)
view       | 1           | 2026-12-11T10:00:00Z
view       | 1           | 2026-12-11T10:01:00Z
```

Без `withTimestampAttribute` оба сообщения попали бы в окно с началом 10:01 по времени публикации. В batch счёт идёт по всему файлу и `window_start` остаётся `NULL`. Пятисекундный интервал регулирует запись готовых результатов в BigQuery. Минутные окна закрываются по watermark. Для опоздавших сообщений выберите политику обработки, а ошибки записи разбирайте отдельно. [Метки времени Pub/Sub в Dataflow](https://docs.cloud.google.com/dataflow/docs/concepts/streaming-with-cloud-pubsub#timestamps_and_watermarks) · [Beam 2.78.0, BigQueryIO.Write](https://beam.apache.org/releases/javadoc/2.78.0/org/apache/beam/sdk/io/gcp/bigquery/BigQueryIO.Write.html)

**Повтор доставки и повтор публикации.** В режиме exactly-once коннектор Dataflow по умолчанию дедуплицирует повторную доставку того же Pub/Sub message ID. Чтобы сравнивать прикладные идентификаторы вместо Pub/Sub ID, издатель добавляет стабильный атрибут `business_id`, а конвейер дополняет вызов чтения `.withIdAttribute("business_id")`. Документированное окно для дедупликации по атрибуту составляет 10 минут между публикациями в Pub/Sub. Это окно не связано с `event_time`, watermark или частотой записи в BigQuery. [Дедупликация по атрибуту](https://docs.cloud.google.com/dataflow/docs/concepts/streaming-with-cloud-pubsub#deduplicate_by_message_attribute) · [Beam 2.78.0, PubsubIO.Read](https://beam.apache.org/releases/javadoc/2.78.0/org/apache/beam/sdk/io/gcp/pubsub/PubsubIO.Read.html)

Отдельный сценарий: издатель публикует `business_id=view-42` в 10:00 и повторно в 10:15 UTC. У публикаций разные Pub/Sub message ID. Встроенное десятиминутное окно уже не покрывает эту пару. Если обе записи допущены политикой обработки опозданий, счётчик может учесть событие дважды. Для учёта один раз заведите прикладную дедупликацию по `business_id` до подсчёта и храните обработанные ID на протяжении требуемого горизонта повтора. Для внешнего эффекта используйте тот же смысловой ключ в операции, которая атомарно проверяет его и фиксирует эффект, либо в поддерживаемом получателем идемпотентном запросе.

**Сравнение:** для обработки потока также используют Spark Structured Streaming и Flink, в том числе в управляемых сервисах. Dataflow запускает Beam и берёт на себя управление воркерами.

Подробнее см. [Flink](../data-engineering/apache-flink-interview.md).

## Q19. Чем Pub/Sub отличается от Kafka?

**Pub/Sub** представляет собой управляемый сервис обмена сообщениями (publish/subscribe). Он пересекается по сценариям с AWS SNS/SQS и Kafka. Клиенту Pub/Sub доступны топики и подписки, а физические брокеры и партиции обслуживает платформа.

```text
Потребитель Pub/Sub работает с обычной pull-подпиской.
Exactly-once выключен. Ordering включён, сообщения одного ordering key
публикуются в одном регионе. Для Kafka используется consumer group,
данные ещё хранятся в журнале. Как каждый сервис отслеживает прогресс
потребителя и что определяет возможность повторного получения сообщения?
```

**Возможности:**
- **Глобальный** — единая точка входа, работает в multi-region.
- **At-least-once** действует по умолчанию. Повторная доставка возможна даже после запроса ACK, который завершился успешно. Идемпотентность защищает от повторного внешнего эффекта. Для **exactly-once** нужна pull-подписка с включённым режимом и потребителями в одном регионе. После подтверждённого успешного ACK штатной повторной доставки того же ID сообщения в такой подписке нет. Истечение ACK deadline или NACK до успешного ACK по-прежнему допускают новую доставку. [Exactly-once delivery](https://docs.cloud.google.com/pubsub/docs/exactly-once-delivery) · [Контракт подписок](https://docs.cloud.google.com/pubsub/docs/subscription-overview)
- Подписки **push** (Pub/Sub сам шлёт сообщение в эндпоинт) или **pull** (потребитель забирает сам).
- **Dead letter topics** — сообщения, которые не удалось обработать, уходят в отдельный топик.
- Фильтрация подписок по атрибутам.
- **Ordering keys** задают порядок доставки для одного ключа, когда ordering включён на подписке и все сообщения ключа публикуются в одном регионе. Порядок между разными ключами не гарантируется. В обычной подписке при повторной доставке сообщения могут повториться и следующие сообщения того же ключа, включая подтверждённые. При пересылке в dead-letter topic этот порядок повторов действует с оговоркой best effort. [Порядок доставки Pub/Sub](https://docs.cloud.google.com/pubsub/docs/ordering)
- Валидация схем сообщений.

**Pub/Sub против Kafka.** В Pub/Sub потребитель подтверждает сообщение через ACK в подписке. Повторная публикация того же бизнес-события может создать сообщение с другим ID, в том числе при exactly-once. Для намеренной повторной обработки можно настроить хранение и выполнить `seek` к метке времени или снимку, чтобы восстановить нужное состояние ACK. В Kafka группа потребителей ведёт offset по каждой партиции. Пока данные есть в журнале, группа может заново прочитать нужный диапазон offset. [Повторное чтение в Pub/Sub](https://docs.cloud.google.com/pubsub/docs/replay-overview)

- **Pub/Sub** подходит для управляемого обмена сообщениями с push/pull-подписками без эксплуатации брокеров и партиций.
- **Kafka** подходит, если нужны управление партициями, повторное чтение по offset или инструменты Kafka Streams и Connect.

Для выбора измерьте p99 и пропускную способность при своём размере сообщений, числе потребителей и требованиях к порядку. Учитывайте квоты Pub/Sub и ограничения выбранного кластера Kafka. [Квоты Pub/Sub](https://docs.cloud.google.com/pubsub/quotas)

## Q20. Что такое Dataproc (управляемые Hadoop/Spark)?

**Managed Service for Apache Spark**, ранее Dataproc, поддерживает два способа запуска.

- **Кластерный режим** даёт управляемый кластер для Spark и экосистемы Hadoop, включая Hive. Команда выбирает машины, версию образа и компоненты. Можно использовать автомасштабирование или создавать отдельный кластер под задачу и удалять его после выполнения. Посекундный биллинг с минимумом в одну минуту учитывает время работы кластера, включая запуск, простои и завершение. [Биллинг кластерного режима](https://docs.cloud.google.com/managed-spark/docs/resources/faq)
- **Serverless-режим** запускает Spark-задачи без выделенного командой кластера. Плата за вычисления привязана к ресурсам и времени выполнения задачи. Такой запуск подходит, если задаче достаточно предоставляемой среды исполнения. [Сравнение режимов](https://docs.cloud.google.com/managed-spark/docs/concepts/serverless-spark-compare)

Кластерный режим удобен для переноса существующих Hadoop/Spark-задач с зависимостью от конкретного образа и компонентов. Для конвейеров на Apache Beam подходит Dataflow. Databricks тоже предлагает управляемую среду Spark.

## Q21. (!) Как устроены VPC, subnets и firewalls в GCP?

Главное отличие **GCP VPC** от AWS — она **глобальна**. В AWS VPC привязана к одному региону, и чтобы связать ресурсы в разных регионах, нужны peering или транзитные шлюзы. В GCP одна VPC охватывает все регионы сразу, а ресурсы в разных регионах общаются по приватной сети без дополнительной обвязки.

- **Глобальна по умолчанию** — одна VPC на все регионы (против региональной VPC у AWS).
- **Подсети привязаны к региону** — внутри глобальной VPC вы создаёте subnet в нужном регионе со своим диапазоном IP.
- **VPC firewall rules** привязаны к глобальной VPC и могут применяться к подходящим ресурсам в любом её регионе. Отдельно есть региональные network firewall policies, которые применяются к ресурсам VPC в своём регионе. [VPC firewall rules](https://docs.cloud.google.com/firewall/docs/firewalls) · [Политики firewall](https://docs.cloud.google.com/firewall/docs/firewall-policies-overview)

```
my-vpc (global)
  ├── subnet-us (us-central1, 10.0.0.0/20)
  ├── subnet-eu (europe-west1, 10.1.0.0/20)
  └── subnet-asia (asia-east1, 10.2.0.0/20)
```

**Итог:** один VPC обслуживает все регионы, что упрощает multi-region архитектуру. У AWS пришлось бы заводить отдельную VPC в каждом регионе и связывать их вручную.

## Q22. Как работают Cloud CDN и Cloud Load Balancing?

У **глобального внешнего Application Load Balancer** один глобальный IP в Premium Tier. Anycast доставляет клиентское соединение к точке входа Google. В Cloud Load Balancing также есть региональные варианты и балансировщики L4 для TCP и UDP.

**Cloud CDN** кеширует HTTP-ответы в точках присутствия Google. При свежем HIT запрос обслуживается из кеша. При MISS для примера с группами VM запрос идёт в backend, выбранный балансировщиком с учётом сетевой близости, здоровья и доступной ёмкости. Если ближайший регион исчерпал ёмкость, запрос может уйти в более удалённый. [Cloud CDN](https://docs.cloud.google.com/cdn/docs/overview) · [Распределение запросов балансировщиком](https://docs.cloud.google.com/load-balancing/docs/https/request-distribution)

В AWS Route 53 может выбирать регион для DNS-ответа. **AWS Global Accelerator** даёт статические anycast IP и направляет трафик к поддерживаемым региональным endpoint, например ALB. [AWS Global Accelerator](https://docs.aws.amazon.com/global-accelerator/latest/dg/what-is-global-accelerator.html)

## Q23. (!) IAM в GCP — отличия от AWS?

Модель GCP IAM сводится к простой формуле: **«кто» (member) получает «какую роль» (role) на «каком ресурсе»**. Это и есть привязка (binding). В AWS разрешения описывают политики IAM, а роли IAM служат идентичностями, которые могут принимать доверенные участники.

**Три кита GCP IAM:**
- **Roles (роли)** группируют разрешения под общим именем.
- **Members (участники)** — кому даём доступ: пользователи, группы, service accounts.
- **Bindings (привязки)** — связка `member + role` на конкретном ресурсе.

**Три типа ролей** — от грубых к точным:
- **Basic** — Owner, Editor, Viewer: широкие legacy-роли, удобны, но нарушают принцип наименьших привилегий, поэтому в проде их избегают.
- **Predefined** — гранулярные роли под каждый сервис (`roles/storage.objectViewer`); рекомендуемый выбор.
- **Custom** — своя комбинация разрешений, когда predefined не подходит.

```bash
gcloud projects add-iam-policy-binding PROJECT_ID \
  --member=user:alice@example.com \
  --role=roles/storage.objectViewer \
  --condition=None
```

**Наследование по иерархии** идёт от организации через папку и проект до ресурса. Унаследованная allow-привязка распространяет применимые к ресурсу разрешения роли. Эффективный доступ зависит и от других политик. Например, подходящая deny-политика блокирует разрешение из allow-привязки. [Типы политик IAM](https://docs.cloud.google.com/iam/docs/policy-types)

**Роль AWS IAM** является идентичностью с политикой доверия, которая определяет, кто может её принять. Политики разрешений определяют доступ сессии этой роли. В примере GCP участник остаётся Alice, а команда добавляет безусловную allow-привязку `roles/storage.objectViewer` на проекте. [Роли Google Cloud IAM](https://docs.cloud.google.com/iam/docs/roles-overview) · [Команда gcloud](https://docs.cloud.google.com/sdk/gcloud/reference/projects/add-iam-policy-binding) · [Роли AWS IAM](https://docs.aws.amazon.com/IAM/latest/UserGuide/id_roles.html)

## Q24. Что такое service accounts и как их использовать?

**Service account** — это identity не для человека, а для **сервиса**: приложение, VM или под аутентифицируется в GCP под service account и получает доступ к ресурсам по его ролям. То есть код не использует пользовательские учётки, а действует от своего «технического пользователя».

```bash
gcloud iam service-accounts create my-sa \
  --display-name "My Service Account"

# В активном проекте project и заранее выбранной зоне.
# Приложение вызывает Cloud Storage JSON API objects.insert для нового
# объекта без retention и contexts в учебном бакете demo-bucket.
# У приложения только OAuth 2.0 access token
# прикреплённого my-sa из metadata server. Cloud Storage API включён.
# Какие условия для доступа задают IAM и scope? Что изменится,
# если при том же IAM VM получит только scope devstorage.read_only?
gcloud compute instances create my-vm \
  --service-account=my-sa@project.iam.gserviceaccount.com \
  --scopes=https://www.googleapis.com/auth/cloud-platform

# Отдельная задача о чтении. Два бакета одного проекта, uniform
# bucket-level access. Для обеих VM scope cloud-platform, токены
# выданы их прикреплённым аккаунтам. Других прав и ограничений нет.
# VM отчётов (sa-reports) должна читать только бакет reports.
# VM счетов (sa-bills) должна читать только бакет bills.
# Сначала обеим учётным записям дали roles/storage.objectViewer
# на проекте. Затем эти привязки заменили той же ролью каждой
# записи на своём бакете. Какие объекты может читать каждая VM
# до замены и после вступления изменений в силу?
```

Для указанного `objects.insert` нужны эффективное разрешение `storage.objects.create` на целевом бакете и OAuth scope, допускающий запись. `cloud-platform` подходит для запроса, а разрешение на бакет сервисному аккаунту выдаёт IAM. С токеном из metadata server, ограниченным `devstorage.read_only`, этот OAuth-вызов записи будет отклонён даже при наличии разрешения IAM. Google рекомендует `cloud-platform` для VM в сочетании с минимально необходимыми ролями IAM. Access scopes относятся к этому пути OAuth-аутентификации и не образуют самостоятельной границы полномочий для запросов с другими credentials или с иным способом аутентификации. Если приложение выбирает credentials через Application Default Credentials (ADC), проверяйте их источник. Например, ADC проверяет `GOOGLE_APPLICATION_CREDENTIALS` и локальный файл ADC до обращения к metadata server. [IAM и scopes Compute Engine](https://docs.cloud.google.com/compute/docs/access/service-accounts) · [OAuth scopes Cloud Storage](https://docs.cloud.google.com/storage/docs/oauth-scopes) · [Objects: insert](https://docs.cloud.google.com/storage/docs/json_api/v1/objects/insert) · [Порядок выбора ADC](https://docs.cloud.google.com/docs/authentication/application-default-credentials)

**Проверка доступа к объектам**. Проектная роль наследуется обоими бакетами. Поэтому сначала каждый аккаунт может читать объекты и в `reports`, и в `bills`. Если просто добавить роли на бакетах, проектные разрешения сохранятся. После замены привязок проверьте все четыре сочетания на существующих учебных объектах.

| Аккаунт | Чтение из `reports` | Чтение из `bills` |
|---|---|---|
| `sa-reports` | Разрешено | Отказ |
| `sa-bills` | Отказ | Разрешено |

Отдельный аккаунт позволяет назначить каждой нагрузке свои права. Проверяйте операции и область действия ролей, включая привязки на предках. Например, `roles/storage.objectViewer` разрешает также получать список объектов. Если нужны только чтения по известным именам, проверьте, допустимо ли это дополнительное право. [Наследование в Cloud Storage](https://docs.cloud.google.com/storage/docs/access-control/iam) · [Состав ролей](https://docs.cloud.google.com/storage/docs/access-control/iam-roles)

**Как избежать долгоживущих ключей**

- Для подов GKE используйте [Workload Identity Federation for GKE](https://docs.cloud.google.com/kubernetes-engine/docs/concepts/workload-identity). Хранить JSON-ключ в контейнере не требуется.
- Для нагрузки в другом облаке, например пода AWS EKS, можно настроить [федерацию через OIDC](https://docs.cloud.google.com/iam/docs/workload-identity-federation-with-kubernetes).
- Если пользовательский ключ сервисного аккаунта всё же необходим, за его ротацию отвечает владелец нагрузки. Установите новый ключ, проверьте переход всех потребителей, отключите старый и после проверки удалите его. [Ротация ключей](https://docs.cloud.google.com/iam/docs/key-rotation)

## Q25. (!) Что такое Vertex AI?

**Vertex AI** объединяет инструменты для обучения, оценки и эксплуатации моделей, от экспериментов до production. Это прежнее имя платформы. В актуальной документации Google использует **Gemini platform**, а в переходных материалах также встречается **Gemini Enterprise Agent Platform**. Для сравнения в AWS есть SageMaker. [Таблица переименований Google](https://docs.cloud.google.com/gemini/platform/name-changes)

**Компоненты покрывают этапы MLOps-цикла:**
- **Studio** (ранее Vertex AI Studio) для прототипирования с Gemini.
- **Model Garden** — каталог предобученных моделей (Gemini, Llama, Anthropic и др.) для быстрого старта.
- **Pipelines** — управляемые Kubeflow Pipelines для автоматизации обучения.
- **Model Registry** — версионирование и каталогизация моделей.
- **Feature Store** — централизованное хранилище признаков, общих для обучения и инференса.
- **Workbench** — управляемый Jupyter для разработки.
- **Endpoints** — раздача модели в прод (model serving) с автомасштабированием.
- **AutoML** — обучение модели без написания кода.

Например, зарегистрируйте v2 модели, разверните её на существующем endpoint с небольшой долей трафика и сравните задержку и качество с v1 перед дальнейшим продвижением.

## Q26. Что такое Gemini API?

**Gemini** объединяет модели Google для текста, изображений и других типов входных данных. Семейство доступно через Gemini Developer API и Gemini platform (ранее Vertex AI).

**Линейка моделей** — выбор по компромиссу «скорость/цена против качества»:
- **Flash-уровень** — быстрые и дешёвые модели для высокого потока запросов.
- **Pro-уровень** — сбалансированные по цене и качеству, флагман семейства для сложных задач.
- Google регулярно выпускает новые поколения (Gemini 2.x, 3.x …); конкретные версии и их доступность в Gemini API / Vertex AI стоит сверять с актуальной документацией перед собеседованием.

```python
# Какой API выберет клиент и какой идентификатор уйдёт в запросе?
import os

from google import genai

client = genai.Client(vertexai=False, api_key=os.environ["GEMINI_API_KEY"])
response = client.models.generate_content(
    model="gemini-3.8-flash",
    contents="Hello",
)
print(response.text)
```

Пакет `google-genai` с `vertexai=False` и ключом из `GEMINI_API_KEY` обращается к **Gemini Developer API**. Клиент отправляет ID из `model`.

**Gemini 3.8 Flash** принимает текст, изображения, видео и аудио. Лимит входа составляет 1 048 576 токенов. Модель поддерживает выполнение кода и grounding через Google Search, если подключить соответствующие инструменты и у проекта есть доступ к ним. Показанный запрос генерирует текст без инструментов. [Карточка модели](https://aistudio.google.com/docs/models/gemini-3.8-flash) · [Google Gen AI SDK](https://aistudio.google.com/docs/libraries)

С 1 декабря 2026 года Gemini Developer API перенаправляет запросы с устаревшим ID `gemini-2.5-pro` на `gemini-3.8-flash` на стороне сервиса. В листинге клиент сразу запрашивает `gemini-3.8-flash`. Для перенаправленных вызовов действуют тарифы 3.8 Flash, а при миграции нужно учесть различия в API. [График отключений Gemini](https://aistudio.google.com/docs/deprecations#gemini-2.5-pro-models)

Подробнее — в [LLM Basics](../ai-ml/llm-basics-interview.md).

## Q27. (!) GCP против AWS — сильные и слабые стороны?

**GCP** даёт управляемые инструменты для разных профилей нагрузки. **BigQuery** берёт на себя вычислительную инфраструктуру DWH, а **GKE Autopilot** может снять с команды обслуживание узлов Kubernetes. Для ML доступны Gemini, Gemini platform (Vertex AI) и TPU. Глобальная VPC объединяет региональные подсети, а доступность сервиса между зонами или регионами зависит от выбранной конфигурации.

**AWS** полезен широтой каталога и интеграциями с действующим стеком. Например, если приложение уже использует S3-события, Lambda и IAM-роли AWS, сохранение этого контура позволяет переиспользовать процессы и интеграции. Плюс GCP в другой части системы оценивают с учётом стоимости замены этих зависимостей.

- **DWH.** Сравните BigQuery и Redshift на одном наборе данных и запросов. Измерьте p95 при одинаковом числе одновременных запросов, посчитайте вычисления, хранение и передачу данных за один период. [Тарифы BigQuery](https://cloud.google.com/bigquery/pricing) · [Тарифы Amazon Redshift](https://aws.amazon.com/redshift/pricing/)
- **Kubernetes.** Сравните сопоставимые режимы GKE и EKS по нагрузке на команду, обновлениям, IAM, сети и совместимости нужных контроллеров. Переносимость контейнеров не гарантирует переносимость облачных интеграций. [GKE Autopilot](https://docs.cloud.google.com/kubernetes-engine/docs/concepts/autopilot-overview) · [Amazon EKS Auto Mode](https://docs.aws.amazon.com/eks/latest/userguide/automode.html)
- **TCO.** Проверьте egress по конкретным направлениям, доступность нужных регионов и скидки для выбранного профиля. Например, C3 и E2 не получают Sustained Use Discounts. Одинаковая загрузка двух серий сама по себе не даёт одинакового тарифа. [Тарифы сети Google Cloud](https://cloud.google.com/vpc/network-pricing) · [Скидки Compute Engine](https://docs.cloud.google.com/docs/compute-area/vcpus)

## Q28. Когда выбирать GCP?

**Для нового проекта** сначала проверьте обязательные регионы, размещение данных, требования compliance, доступность сервисов и интеграции. Затем сравните варианты на рабочем профиле. Для аналитики это могут быть задержка и стоимость ежедневных запросов BigQuery и Redshift. Для Kubernetes сравните операции команды в GKE и EKS. Для AI/ML измерьте качество, задержку и стоимость модели с доступными ускорителями. Для глобального сервиса проверьте фактический маршрут и egress, а для Workspace оцените, какие корпоративные интеграции можно переиспользовать.

**Для действующего стека** к будущим расходам на инфраструктуру добавьте перенос данных и интеграций, период параллельной работы, эксплуатацию двух облаков и оставшиеся обязательства. Например, сравните стоимость переноса стабильной VM с учётом цены выбранной серии, её права на скидку и платежей по ещё действующему AWS Savings Plan. [Скидки Compute Engine](https://docs.cloud.google.com/docs/compute-area/vcpus) · [Типы AWS Savings Plans](https://docs.aws.amazon.com/savingsplans/latest/userguide/plan-types.html)

```text
Платёжный контур должен остаться в AWS. Аналитику заказов можно перенести.
Обе схемы прошли пилот на одной выгрузке. p95 запросов укладывается в 4 с,
задержка поступления событий до 10 мин, правила размещения данных соблюдены.
Критерий после выполнения требований: меньший TCO за 12 месяцев.
Неизбежный остаток AWS Savings Plan: 30 000 USD при обоих вариантах.
Отдельные расходы на аналитику в AWS: 84 000 USD за год.
При переносе на GCP: 54 000 USD за год, включая egress AWS → GCP, плюс
12 000 USD на перенос и 7 000 USD на временную параллельную работу.
Прочие расходы и использование оплаченного плана одинаковы.
Что выгоднее на этом горизонте и какую часть системы можно перенести?
```

**Пример частичного переноса.** Сохранение аналитики в AWS стоит `30 000 + 84 000 = 114 000 USD` за 12 месяцев. Перенос только аналитики стоит `30 000 + 54 000 + 12 000 + 7 000 = 103 000 USD`. Платежи остаются в AWS, а перенос аналитики выигрывает `11 000 USD` за заданный горизонт. Общий платёж по Savings Plan входит в оба TCO и сокращается при вычислении разницы. Если перенос освобождает уже оплаченную ёмкость и её можно использовать для другой подходящей нагрузки, учтите соответствующую экономию. Если без переноса аналитика сама использует оплаченную ёмкость, в сравнение включайте только её расходы сверх общего платежа. [AWS Savings Plans](https://docs.aws.amazon.com/savingsplans/latest/userguide/plan-types.html)

## See also

- [AWS](aws-interview.md) — главный конкурент
- [Azure](azure-interview.md) — второй конкурент
- [Serverless](serverless-interview.md) — Cloud Run, Cloud Functions
- [Cloud-native Patterns](cloud-native-patterns-interview.md) — paterns
- [Kubernetes](../devops/kubernetes-interview.md) — GKE
- [Data Warehousing](../data-engineering/data-warehousing-interview.md) — BigQuery deep dive
- [Apache Flink](../data-engineering/apache-flink-interview.md) — vs Dataflow
- [Apache Kafka](../messaging/kafka-interview.md) — vs Pub/Sub
- [PostgreSQL](../databases/postgresql-interview.md) — Cloud SQL
- [Микросервисы](../architecture/microservices-interview.md) — где live на GCP
- [LLM Basics](../ai-ml/llm-basics-interview.md) — Gemini
- [MLOps](../ai-ml/mlops-interview.md) — Vertex AI
- [Application Security](../security/application-security-interview.md) — IAM

- [AWS Lambda](aws-lambda-interview.md)
- [Azure](azure-interview.md)
- [Cloud-native Patterns](cloud-native-patterns-interview.md)
- [Serverless](serverless-interview.md)
- [AI Agents](../ai-ml/ai-agents-interview.md)
