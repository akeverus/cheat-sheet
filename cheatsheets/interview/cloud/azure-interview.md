---
title: "Вопросы на собеседовании: Azure"
description: "Microsoft Azure: VMs, AKS, App Service, Functions, Cosmos DB, Storage, Synapse Analytics, Service Bus, Entra ID (Azure AD), отличия от AWS, enterprise integration"
tags:
  - interview
  - cloud
  - azure-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Azure"
  - "Azure interview"
  - "Microsoft Azure interview"
prerequisites:
  - "[[azure-basics]]"
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `Azure`

Вопросы охватывают вычисления, данные, сети и идентичность в Microsoft Azure. В каждом сценарии условия относятся к названному сервису и режиму. Доступность конкретных SKU и функций зависит от региона.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Azure Documentation](https://learn.microsoft.com/azure/)
- [Azure Architecture Center](https://learn.microsoft.com/azure/architecture/)
- [Microsoft Cloud Adoption Framework](https://learn.microsoft.com/azure/cloud-adoption-framework/)
- [Azure Pricing Calculator](https://azure.microsoft.com/pricing/calculator/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое Azure?](#q1--что-такое-azure)
- [Q2. (!) Как устроены Subscriptions и Resource Groups?](#q2--как-устроены-subscriptions-и-resource-groups)
- [Q3. Regions и Availability Zones?](#q3-regions-и-availability-zones)

**Compute**
- [Q4. (!) Что такое Azure VMs и как выбирать серию?](#q4--что-такое-azure-vms-и-как-выбирать-серию)
- [Q5. (!) Что даёт AKS (Azure Kubernetes Service)?](#q5--что-даёт-aks-azure-kubernetes-service)
- [Q6. (!) Как работают Azure Functions?](#q6--как-работают-azure-functions)
- [Q7. (!) Что такое App Service?](#q7--что-такое-app-service)
- [Q8. Чем различаются Container Instances и Container Apps?](#q8-чем-различаются-container-instances-и-container-apps)

**Storage**
- [Q9. (!) Какие бывают типы Azure Storage account?](#q9--какие-бывают-типы-azure-storage-account)
- [Q10. Какие есть уровни (tiers) Blob Storage?](#q10-какие-есть-уровни-tiers-blob-storage)

**Databases**
- [Q11. (!) Что такое Azure SQL Database?](#q11--что-такое-azure-sql-database)
- [Q12. (!) Что такое Cosmos DB?](#q12--что-такое-cosmos-db)
- [Q13. Что такое Database for PostgreSQL/MySQL?](#q13-что-такое-database-for-postgresqlmysql)
- [Q14. Azure Cache для Redis?](#q14-azure-cache-для-redis)

**Networking**
- [Q15. (!) Что такое VNet и NSG?](#q15--что-такое-vnet-и-nsg)
- [Q16. Чем различаются Application Gateway и Front Door?](#q16-чем-различаются-application-gateway-и-front-door)

**Identity**
- [Q17. (!) Entra ID (бывший Azure AD)?](#q17--entra-id-бывший-azure-ad)
- [Q18. Что такое Managed Identities?](#q18-что-такое-managed-identities)

**Analytics**
- [Q19. (!) Что такое Synapse Analytics?](#q19--что-такое-synapse-analytics)
- [Q20. Что такое Azure Data Factory?](#q20-что-такое-azure-data-factory)
- [Q21. Чем различаются Event Hubs и Service Bus?](#q21-чем-различаются-event-hubs-и-service-bus)

**AI/ML**
- [Q22. (!) Что такое Azure OpenAI Service?](#q22--что-такое-azure-openai-service)
- [Q23. Что такое Azure Machine Learning?](#q23-что-такое-azure-machine-learning)

**Сравнения**
- [Q24. (!) В чём сильные и слабые стороны Azure по сравнению с AWS?](#q24--в-чём-сильные-и-слабые-стороны-azure-по-сравнению-с-aws)
- [Q25. (!) Когда выбирать Azure?](#q25--когда-выбирать-azure)

## Q1. (!) Что такое Azure?

```text
У компании есть локальный Windows Server AD и Microsoft 365. Часть серверов останется в дата-центре, для нового API нужны управляемые вычисления, сеть и хранилище. Какие возможности относятся к облачной платформе и как они дополняют существующий стек?
```

**Microsoft Azure** предоставляет вычисления, сеть, хранение данных и управляемые сервисы. Azure VM даёт контроль над гостевой ОС, а App Service принимает на себя обслуживание хоста веб-приложения. Microsoft 365 предоставляет готовые приложения по модели SaaS. Обе платформы могут использовать один каталог Microsoft Entra ID.

В сценарии Entra Connect Sync или Cloud Sync помогает связать локальный AD с облачной идентичностью. Azure Arc включает подходящие локальные серверы в контур управления Azure, оставляя их на месте. Azure Local (прежнее название Azure Stack HCI) относится к гибридной инфраструктуре и решает другую задачу: запуск рабочих нагрузок на локальной инфраструктуре. Для .NET и SQL Server полезны привычные инструменты и управляемые сервисы. Применимость лицензий, требования к данным и конкретные сервисы проверяют отдельно.

[Azure Architecture Center](https://learn.microsoft.com/azure/architecture/), [Azure Arc-enabled servers](https://learn.microsoft.com/azure/azure-arc/servers/overview).

## Q2. (!) Как устроены Subscriptions и Resource Groups?

```text
В одном каталоге Entra ID находятся подписки app-prod, data-prod и app-dev. Одно правило размещения должно действовать сразу в обеих production-подписках. Все ресурсы временного стенда должны удаляться вместе. На каких уровнях задать эти две границы?
```

**Management Group** объединяет подписки и дочерние группы управления. Назначение Azure Policy на группе `Production` наследуется обеими подписками, с учётом исключений политики. Подписка задаёт границы управления, учёта затрат и многих квот. Один каталог Entra ID может обслуживать несколько подписок.

**Resource Group** объединяет ресурсы с общим жизненным циклом. Временный стенд удобно создать в отдельной группе `sandbox-rg` внутри `app-dev`. При удалении группы Resource Manager удаляет её ресурсы. Блокировки и зависимости могут помешать операции. Регион группы определяет расположение её метаданных и может отличаться от региона ресурсов. Есть и объекты других областей действия, например назначение политики на подписке создаётся на уровне подписки. Теги группы сами по себе на дочерние ресурсы не переносятся.

[Области Azure Resource Manager](https://learn.microsoft.com/azure/reliability/reliability-resource-manager), [управление группами ресурсов](https://learn.microsoft.com/azure/azure-resource-manager/management/manage-resource-groups-portal).

## Q3. Regions и Availability Zones?

```text
Основной регион приложения West Europe. Сбой одной зоны и потеря всего региона рассматриваются отдельно. Для регионального сбоя допустим RPO до 5 минут. North Europe указан как парный регион. Что нужно проверить в схеме размещения и восстановления?
```

```mermaid
flowchart LR
    subgraph west["West Europe"]
        az1["Зона 1"]
        az2["Зона 2"]
        az3["Зона 3"]
    end
    north["North Europe"]
    west -. "Пара регионов Azure" .-> north
```

**Регион** задаёт географию размещения, каталог доступных SKU и условия резидентности. **Availability Zone** представляет физически обособленную группу дата-центров в регионе. Для отказа одной зоны размещают экземпляры в разных зонах, проверяют маршрутизацию, запас мощности и устойчивость зависимостей. У зонального ресурса размещение привязано к выбранной зоне, а у зонально-избыточного сервиса распределением управляет Azure по контракту конкретного SKU.

**Region pair** используется некоторыми сервисами для георепликации или восстановления. Сама пара сохраняет топологию Azure, а репликацию, переключение и допустимую потерю данных определяет сервис. Есть и непарные регионы, где можно строить межрегиональную архитектуру. В сценарии команда должна измерять отставание реплики и проверить восстановление при потере West Europe. Если асинхронная репликация отстаёт на 7 минут, цель RPO в 5 минут под угрозой независимо от статуса региональной пары.

[Зоны доступности](https://learn.microsoft.com/azure/reliability/availability-zones-overview), [парные и непарные регионы](https://learn.microsoft.com/azure/reliability/regions-paired).

## Q4. (!) Что такое Azure VMs и как выбирать серию?

```text
В West Europe доступны нужные размеры виртуальных машин. База постоянно держит рабочий набор 192 ГиБ RAM и в этот профиль укладывается при 16 vCPU. Для ОС и служебных процессов нужны ещё 32 ГиБ. База работает на одной VM. Вытеснение при нехватке свободной ёмкости или из-за цены запрещено. При плановом обслуживании хоста допустимы перезапуск и простой базы. Пакетная задача допускает вытеснение и возобновляется с внешней контрольной точки. Как отдельно выбрать профиль VM и условия оплаты для обеих нагрузок?
```

**Azure VM** предоставляет виртуальную машину по модели IaaS. Команда настраивает гостевую ОС, патчи, приложение и диски. Для базы из сценария сначала отбирают memory-optimized размеры семейства E, которые дают достаточно памяти, затем сверяют характеристики дисков, сети и доступность в нужных зонах. Для пакетной задачи размер определяют измерениями, а Spot рассматривают отдельно, поскольку эту задачу можно возобновить.

Например, у `Standard_E32-16s_v5` 16 активных vCPU и 256 ГиБ памяти. После выделения 192 ГиБ базе и 32 ГиБ системе остаётся 32 ГиБ. Обычная VM исключает вытеснение Spot, но обновление хоста может потребовать перезапуска. Если база должна отвечать и в это время, нужны реплики в независимых доменах отказа и проверка переключения под нагрузкой.

- **B** допускает всплески CPU за счёт кредитов. **D** подходит для сбалансированных нагрузок. **F** ориентировано на вычисления, **E** на память.
- **L** даёт размеры с быстрым локальным хранилищем. Локальный диск нельзя считать долговечным томом базы. **N** объединяет ускоренные GPU-семейства, **H** предназначено для HPC.
- **Pay-as-you-go** подходит для переменного объёма или периода измерений. **Reservation** снижает стоимость подходящего вычисления при обязательстве на срок. **On-demand Capacity Reservation** резервирует ёмкость для размещения VM нужного размера в регионе или зоне. Скидка за срок сама по себе такого места не гарантирует. Ни один из этих механизмов не переключает базу на реплику. **Spot** использует свободные мощности, допускает вытеснение и не даёт SLA доступности.
- **Azure Hybrid Benefit** меняет лицензионную составляющую для подходящих лицензий Windows Server и SQL Server. Проверяют условия лицензии и сравнивают полную стоимость вместе с хранилищем, сетью и резервированием.

[Размеры с ограничением vCPU](https://learn.microsoft.com/azure/virtual-machines/constrained-vcpu), [обслуживание VM](https://learn.microsoft.com/azure/virtual-machines/maintenance-and-updates), [резервирование ёмкости](https://learn.microsoft.com/azure/virtual-machines/capacity-reservation-overview), [Размеры VM](https://learn.microsoft.com/azure/virtual-machines/sizes/overview), [Spot VMs](https://learn.microsoft.com/azure/virtual-machines/spot-vms), [Azure Hybrid Benefit](https://azure.microsoft.com/pricing/hybrid-benefit/).

## Q5. (!) Что даёт AKS (Azure Kubernetes Service)?

```text
Новый кластер в East US. Команде нужны Kubernetes API для своих CRD, договорной SLA API-сервера и узлы в нескольких зонах. Длительная поддержка версий сверх обычного цикла не нужна. Какой сервис и параметры покрывают требования?
```

**AKS** предоставляет Kubernetes API, control plane которого обслуживает Azure. Команда управляет рабочими нагрузками, пулами узлов и параметрами сетевого подключения. В заданном сценарии подойдёт AKS в режиме, допускающем нужные настройки, с тарифом **Standard** и зонально распределёнными node pools. Standard и Premium включают SLA доступности API-сервера. Free не включает финансово обеспеченный uptime SLA. Premium добавляет возможность использовать расширенную поддержку версий. Ноды, диски, сеть и другие потребляемые ресурсы тарифицируются отдельно.

Зоны control plane и зоны пулов узлов имеют разные настройки. Раскладку реплик по зонам, readiness и восстановление приложения проектируют отдельно. Cluster Autoscaler меняет число узлов, а HPA меняет число реплик приложения. Entra ID может аутентифицировать операторов, а права доступа к Kubernetes определяет настроенный режим авторизации. Для совместимых Windows-контейнеров предусмотрены Windows-пулы.

Azure CNI включает несколько сетевых моделей. В Azure CNI Overlay поды получают адреса из отдельного CIDR, а адресное пространство VNet используется для узлов. Поддержка старого kubenet заканчивается 31 марта 2028 года.

[Тарифы и SLA AKS](https://learn.microsoft.com/azure/aks/free-standard-pricing-tiers), [Azure CNI Overlay](https://learn.microsoft.com/azure/aks/concepts-network-azure-cni-overlay), [пулы и рабочие нагрузки AKS](https://learn.microsoft.com/azure/aks/concepts-clusters-workloads).

## Q6. (!) Как работают Azure Functions?

```text
Новая Linux Function App на .NET 10 isolated, регион с поддержкой искомых планов. Триггеры простаивают часами. В простое команда не хочет оплачивать прогретый экземпляр. Холодный старт допустим. Один HTTP-запрос запускает работу, результат которой может появиться через 4 минуты. Как выбрать план и построить ответ клиенту?
```

Azure Functions запускает обработчики по триггерам. HTTP, Timer, Blob, Queue Storage, Service Bus, Event Hubs и Cosmos DB покрывают разные входы. Bindings подключают входные и выходные ресурсы, а подходящий план определяет масштабирование хоста и оплату.

- **Flex Consumption** подходит для нового Linux-приложения с оплатой выполнения в on-demand режиме. `always ready` сокращает задержку старта за счёт платной базовой ёмкости. Классический **Consumption** имеет другой контракт и лимиты. Контейнерные Function Apps имеют отдельную матрицу вариантов развёртывания, в том числе на **Azure Container Apps**.
- **Premium** поддерживает готовые экземпляры за плату и помогает сократить холодный старт. **Dedicated** использует оплачиваемые экземпляры App Service Plan. Выбор зависит от триггеров, платформы, требований сети и профиля задержек.

Четыре минуты превышают предел HTTP-ответа в 230 секунд из документации Functions. Повышение `functionTimeout` не продлевает ожидание HTTP-ответа. В Flex Consumption максимальная длительность выполнения не ограничена фиксированным потолком, но при масштабировании вниз и обновлении платформы время на завершение ограничено. Сначала зарегистрируйте оркестрацию или дождитесь подтверждения записи задания в очередь. Затем верните HTTP 202 с устойчивым идентификатором задания и URL проверки состояния. Durable Functions хранит состояние оркестрации между запусками, позволяет ожидать длительные шаги и выполнять fan-out/fan-in. Для внешнего эффекта в повторяемой activity всё равно нужна идемпотентность. Для .NET нового проекта пример строится на isolated worker. Для Blob trigger в Flex Consumption источником событий служит Event Grid.

[Планы и предел HTTP](https://learn.microsoft.com/azure/azure-functions/functions-scale), [Flex Consumption](https://learn.microsoft.com/azure/azure-functions/flex-consumption-plan), [асинхронный HTTP API Durable Functions](https://learn.microsoft.com/azure/azure-functions/durable/durable-functions-http-features).

## Q7. (!) Что такое App Service?

```text
Команда обслуживает веб-API в App Service на Standard S1. У production стабильный hostname, staging содержит новую версию, а параметры доступа к данным отмечены как настройки слота. Перед переключением нужно прогреть staging и выполнить smoke-тест. Что даёт план и как провести выпуск?
```

**App Service** обслуживает веб-приложения и API из кода или контейнера. На платформе доступны собственные домены, TLS, встроенная аутентификация через Entra ID, интеграция с GitHub Actions или Azure DevOps и масштабирование по возможностям тарифа. Несколько приложений и их слоты на одном выделенном App Service Plan используют общий compute, поэтому нагрузка staging может влиять на production.

**Deployment slots** есть на Standard, Premium и Isolated. Перед swap готовят новую версию в staging и проверяют прогрев под целевой конфигурацией. Для содержательной проверки команда выполняет smoke-тест без записи в production. При swap настраивают путь прогрева и принимаемые коды ответа, например `WEBSITE_SWAP_WARMUP_PING_PATH=/ready` и `WEBSITE_SWAP_WARMUP_PING_STATUSES=200`. Если приложение готово, swap переводит production hostname на новый код. Настройки, отмеченные как slot settings, остаются привязаны к своим слотам после обмена. Обратный swap возвращает код, а миграцию БД или отправленные сообщения приходится учитывать отдельно.

[Тарифы App Service Plan](https://learn.microsoft.com/azure/app-service/overview-hosting-plans), [слоты и фазы swap](https://learn.microsoft.com/azure/app-service/deploy-staging-slots).

## Q8. Чем различаются Container Instances и Container Apps?

```text
В регионе доступны ACI, Container Apps и AKS. Один Linux-контейнер запускают вручную для одноразовой проверки. Отдельному HTTP-сервису нужны ingress, переключение трафика между ревизиями и масштабирование от нуля. Третья команда должна устанавливать Kubernetes-операторы. Как разделить три нагрузки?
```

**Azure Container Instances (ACI)** запускает контейнерную группу по запросу. Linux-группа может включать несколько контейнеров с общим жизненным циклом, сетью и доступными томами. Для ручной одноразовой проверки подходит политика перезапуска `Never`. Полноценный контур оркестрации приложения, балансировка между ревизиями и автомасштабирование не входят в модель ACI.

**Azure Container Apps** даёт HTTP ingress, ревизии, распределение трафика и правила масштабирования, в том числе возможность нулевого минимума при подходящей конфигурации. KEDA используется для событийных правил, Dapr подключается по необходимости. API приложения размещают в Container App, а периодические или событийные задачи могут работать в Container Apps Jobs. Нулевой минимум допускает холодный старт.

**AKS** нужен третьей команде, если требуется Kubernetes API и установка собственных операторов. При этом остаются эксплуатация рабочих нагрузок и настройки узлов, версий и сети.

[ACI container groups](https://learn.microsoft.com/azure/container-instances/container-instances-container-groups), [ревизии Container Apps](https://learn.microsoft.com/azure/container-apps/revisions), [Container Apps Jobs](https://learn.microsoft.com/azure/container-apps/jobs).

## Q9. (!) Какие бывают типы Azure Storage account?

```text
В East US приложение хранит загруженные файлы, общую SMB-шару, простую очередь задач и таблицу ключей. Остальные условия позволяют выбрать один аккаунт с зональной избыточностью. Нужен также постоянный диск VM. Какие ресурсы можно разместить в аккаунте и что проверять отдельно?
```

**Storage account** задаёт имя и общие настройки шифрования, сети и избыточности. У поддерживаемых сервисов разные endpoints и права. **Standard general-purpose v2 (GPv2)** поддерживает Blob для объектов, Azure Files для файловых шар, Queue для простых сообщений и Table для NoSQL-таблиц. Подходящий Standard GPv2 с ZRS может покрыть первые четыре требования. Azure Managed Disk создают как отдельный управляемый ресурс. Page blobs и управляемые диски принадлежат разным моделям управления.

Premium Block Blob, Premium File Shares и Premium Page Blob обслуживают разные виды данных. Для Azure Files протокол SMB или NFS и доступная избыточность зависят от типа и настроек шары. Azure Table Storage остаётся отдельным предложением от Azure Cosmos DB for Table с другой моделью производительности и географии.

| Избыточность | Как хранятся копии |
|---|---|
| LRS | Синхронно в одном дата-центре основного региона |
| ZRS | Синхронно по зонам основного региона |
| GRS / RA-GRS | LRS в основном регионе и асинхронная копия в парном. RA разрешает читать вторичную копию |
| GZRS / RA-GZRS | ZRS в основном регионе плюс асинхронная копия в парном. RA даёт вторичный endpoint для чтения |

При географическом failover последние операции могут не попасть во вторичный регион. Совместимость сочетания типа аккаунта, сервиса, SKU и региона проверяют до проектирования failover.

[Типы Storage account](https://learn.microsoft.com/azure/storage/common/storage-account-overview), [избыточность Azure Storage](https://learn.microsoft.com/azure/storage/common/storage-redundancy).

## Q10. Какие есть уровни (tiers) Blob Storage?

```text
В Standard GPv2 с LRS отчёты хранятся как block blobs в контейнере reports. После создания их не изменяют. Первые 30 дней отчёты читают часто. Далее отчёты читают примерно раз в квартал, но открывать их нужно без предварительного восстановления. Удаление запланировано на 365-й день. Как сравнить уровни и настроить переход после 30-го дня?
```

Уровни **Hot**, **Cool** и **Cold** обеспечивают онлайн-доступ. С каждым шагом снижается цена хранения и меняются тарифы на операции и извлечение. **Archive** хранит блоковый blob офлайн. Для чтения его сначала восстанавливают на онлайн-уровень, что может занять часы. Поэтому Archive не подходит для прямого чтения отчётов. Cold остаётся кандидатом наряду с Cool. Окончательная стоимость зависит от объёма, частоты, размера объектов и тарифа региона.

Для показанного аккаунта расчётные сроки хранения на Cool, Cold и Archive составляют соответственно 30, 90 и 180 дней. Это пороги оплаты досрочного удаления или перевода, а не запрет изменения уровня. При переходе на Cold после 30 дней и удалении на 365-й день объект проводит на Cold примерно 335 дней.

Фрагмент политики Lifecycle Management для перевода на Cold. Указанный префикс начинается с имени контейнера. Срок отсчитывается от последнего изменения. Правила исполняются периодически. У неизменяемого отчёта возраст отсчитывается с момента загрузки. Если перезаписать его на 25-й день, условие `> 30` выполнится лишь после 55 полных дней с первой загрузки. Переход произойдёт при обработке объекта политикой.

```json
{
  "rules": [{
    "enabled": true,
    "name": "reports-to-cold",
    "type": "Lifecycle",
    "definition": {
      "filters": {"blobTypes": ["blockBlob"], "prefixMatch": ["reports/"]},
      "actions": {"baseBlob": {"tierToCold": {"daysAfterModificationGreaterThan": 30}}}
    }
  }]
}
```

Вынос в Archive допускают поддерживаемые LRS, GRS и RA-GRS, а ZRS и семейство GZRS его не поддерживают. Premium Block Blob не переключается на эти уровни через Set Blob Tier или lifecycle rules. Автоматическое восстановление из Archive требует отдельного механизма.

[Уровни доступа и ограничения](https://learn.microsoft.com/azure/storage/blobs/access-tiers-overview), [формат политики lifecycle](https://learn.microsoft.com/azure/storage/blobs/lifecycle-management-policy-structure).

## Q11. (!) Что такое Azure SQL Database?

```text
Нужно перенести несколько баз SQL Server в управляемый PaaS в одном регионе. Приложение использует SQL Agent и запросы между базами одного экземпляра. Переписывать эти части нельзя. Как сравнить Azure SQL Database и соседние варианты Azure SQL?
```

**Azure SQL** объединяет Azure SQL Database, Azure SQL Managed Instance и SQL Server на Azure VM. Первые два являются PaaS. В **Azure SQL Database** Single Database выделяет ресурсы отдельной базе, а Elastic Pool делит мощность между базами с несовпадающими пиками. Например, две базы поочерёдно используют 8 и 2 vCore днём и 2 и 8 ночью. Если пики не пересекаются, общий спрос составляет 10 vCore вместо 16 при раздельном выделении по пику. До выбора пула проверяют доступные размеры, лимиты каждой базы и ввод-вывод. Пул остаётся набором самостоятельных БД.

Для заданной миграции кандидатом служит **Azure SQL Managed Instance**, отдельный продукт с областью экземпляра, SQL Agent и запросами между его базами. Совместимость нужных функций сверяют до миграции. SQL Server на Azure VM оставляет полный контроль над ОС и экземпляром, а также более широкую ответственность за обслуживание.

В Azure SQL Database **DTU** объединяет оценку CPU, памяти и ввода-вывода. **vCore** позволяет выбирать вычисления и хранилище по модели сервиса и при подходящих условиях применять Azure Hybrid Benefit. General Purpose, Business Critical и Hyperscale представляют уровни обслуживания vCore для SQL Database. Hyperscale отделяет масштабирование хранилища от вычислений. Поддержку уровня, выбранной модели оплаты и зональной избыточности проверяют для конкретного региона и конфигурации.

[Семейство Azure SQL](https://learn.microsoft.com/azure/azure-sql/azure-sql-iaas-vs-paas-what-is-overview), [варианты покупки Azure SQL Database](https://learn.microsoft.com/azure/azure-sql/database/purchasing-models).

## Q12. (!) Что такое Cosmos DB?

```text
Azure Cosmos DB for NoSQL, manual provisioned throughput, без burst capacity и перераспределения RU между физическими партициями. У контейнера четыре физические партиции и лимит 8 000 RU/s. Ключ /day, в течение текущего дня один его ключ требует 3 000 RU/s. Другой нагрузки на его партиции нет. На каждой из трёх остальных спрос составляет 1 500 RU/s. Большинство запросов приложения читают события конкретного устройства. Откуда возьмутся 429 и что проверять у нового ключа?
```

**Azure Cosmos DB** предоставляет распределённые базы с репликацией между регионами и несколькими API, в том числе NoSQL, MongoDB, Cassandra, Gremlin и Table. Совместимость существующего клиента зависит от выбранного API и поддерживаемых команд. Для Cosmos DB for NoSQL доступны Strong, Bounded Staleness, Session, Consistent Prefix и Eventual. Strong несовместим с несколькими регионами записи. Serverless и provisioned throughput имеют разные границы, в частности режим serverless ограничен одним регионом. SLA доступности и задержки применяется к указанной конфигурации и классу операций, а задержку приложения измеряют от клиента.

**RU** оценивает ресурсы операции, а **RU/s** задаёт бюджет пропускной способности. При Session точечное чтение элемента размером 1 КБ через SDK по `id` и partition key стоит около 1 RU. При Strong или Bounded Staleness цена такого чтения удваивается. При manual provisioned оплачивают выделенную пропускную способность за время работы, при serverless платят за фактически потреблённые RU. Хранение учитывают отдельно. В заданном режиме каждая из четырёх физических партиций имеет 2 000 RU/s. Ключ текущего дня находится на одной партиции. Спрос в 3 000 RU/s превышает её бюджет, хотя общий спрос равен `3 000 + 3 × 1 500 = 7 500 RU/s`.

В Azure Monitor сопоставьте ответы 429 с загрузкой по диапазонам ключей (`PartitionKeyRangeId`). SDK может успешно повторить запрос, поэтому приложение заметит рост задержки без итоговой ошибки. Сверьте диагностику повторов SDK с тем же интервалом метрик.

Обычная логическая партиция для одного значения ключа имеет лимит 20 ГБ. Ключ `/deviceId` стоит проверить по перекосу нагрузки, максимальному объёму на устройство и частым запросам. Для крупных логических групп проверяют иерархический ключ. Смена ключа требует переноса данных в контейнер с новым ключом. Добавление общего RU/s может временно снять ограничение, но расходует бюджет на другие партиции.

[Диагностика 429](https://learn.microsoft.com/azure/cosmos-db/troubleshoot-request-rate-too-large), [стоимость чтения](https://learn.microsoft.com/azure/cosmos-db/optimize-cost-reads-writes), [Партиционирование](https://learn.microsoft.com/azure/cosmos-db/partitioning), [уровни согласованности](https://learn.microsoft.com/azure/cosmos-db/consistency-levels), [burst capacity](https://learn.microsoft.com/azure/cosmos-db/burst-capacity), [стоимость операций](https://learn.microsoft.com/azure/cosmos-db/request-units/), [доступность и восстановление](https://learn.microsoft.com/azure/reliability/reliability-cosmos-db).

## Q13. Что такое Database for PostgreSQL/MySQL?

```text
Мигрирует приложение PostgreSQL 17. Оно использует обычный протокол PostgreSQL и одно конкретное расширение. Запросы на запись поступают постоянно. При потере зоны нужен автоматический failover, на время переключения допустима пауза записи. Выбранный регион и подходящий SKU поддерживают zone-redundant HA. Что взять за основу и что отдельно проверить до миграции?
```

**Azure Database for PostgreSQL Flexible Server** и **Azure Database for MySQL Flexible Server** управляют инфраструктурой, резервным копированием и обслуживанием движка. Приложение продолжает использовать PostgreSQL или MySQL с обычным драйвером. Список расширений, права администратора, сеть, совместимость версий и окно обслуживания проверяют отдельно.

Для непрерывной PostgreSQL-нагрузки выбирают подходящий **General Purpose** или **Memory Optimized** SKU и включают **zone-redundant HA**. Поддерживаемое расширение проверяют для версии 17 и заранее включают там, где требуется разрешение сервера. Burstable подходит для небольшой нагрузки со всплесками CPU. HA с автоматическим переключением в регионе и резервное копирование для восстановления после потери региона имеют разные цели. Приложение должно переподключаться и безопасно обрабатывать неопределённый исход транзакции при обрыве.

При потере зоны переключение PostgreSQL обычно занимает 60–120 секунд. Это ориентир, верхнюю границу он не гарантирует. Если соединение оборвалось после отправки `COMMIT`, проверьте запись по уникальному идентификатору операции перед повтором. Повтор с тем же ключом должен исключать второе применение операции.

У MySQL Flexible Server уровень Burstable не поддерживает HA. Старое название **Hyperscale (Citus)** относится к предшественнику Azure Cosmos DB for PostgreSQL. Этот продукт находится на пути вывода из эксплуатации. Для Citus-шардирования Microsoft направляет к elastic clusters в Azure Database for PostgreSQL. Это отдельная топология с выбором ключа распределения, а не обычный compute tier Flexible Server.

[Переключение PostgreSQL](https://learn.microsoft.com/azure/reliability/reliability-database-postgresql), [HA MySQL](https://learn.microsoft.com/azure/mysql/flexible-server/concepts-high-availability), [PostgreSQL Flexible Server](https://learn.microsoft.com/azure/postgresql/flexible-server/overview), [MySQL Flexible Server](https://learn.microsoft.com/azure/mysql/flexible-server/overview), [elastic clusters](https://learn.microsoft.com/azure/postgresql/elastic-clusters/concepts-elastic-clusters), [путь миграции с Cosmos DB for PostgreSQL](https://learn.microsoft.com/azure/cosmos-db/postgresql/introduction).

## Q14. Azure Cache для Redis?

```text
В коммерческом Azure работает существующий Azure Cache for Redis Enterprise Flash. Он ускоряет чтение, исходные данные хранятся в PostgreSQL. Новый кэш должен работать и после марта 2027 года. Требуются совместимые команды клиента и проверка переключения без длительного скачка нагрузки на БД. Как планировать переход?
```

**Azure Cache for Redis** предоставляет управляемый кэш. У старой линейки Basic один узел без SLA, Standard добавляет репликацию, Premium поддерживает дополнительные функции, в том числе кластеризацию и persistence. Enterprise и Enterprise Flash имеют собственные характеристики, включая доступные модули и георепликацию в поддерживаемой конфигурации.

Microsoft переводит пользователей на **Azure Managed Redis**. В коммерческом Azure Enterprise и Enterprise Flash выводятся из эксплуатации 31 марта 2027 года, а Basic, Standard и Premium 30 сентября 2028 года. Для суверенных облаков сроки проверяют отдельно.

В сценарии создают Azure Managed Redis подходящего размера, проверяют TLS, аутентификацию, команды, модули и режим кластеризации в тестовом окружении. Кэш можно прогреть из PostgreSQL с ограничением скорости запросов. Сначала переведите на новый endpoint один экземпляр приложения. Сравните задержку чтения и число запросов в БД в секунду при одинаковой нагрузке. При перегрузке верните экземпляр на прежний endpoint. Если приложения используют Redis для сессий, смена endpoint требует отдельного плана непрерывности этих данных. Репликация, persistence и SLA кэша сами по себе не заменяют источник истины и его восстановление.

[FAQ о выводе Azure Cache for Redis](https://learn.microsoft.com/azure/azure-cache-for-redis/retirement-faq), [Azure Managed Redis](https://learn.microsoft.com/azure/azure-cache-for-redis/managed-redis/managed-redis-overview).

## Q15. (!) Что такое VNet и NSG?

```text
Одна VNet 10.0.0.0/16. Подсеть app 10.0.2.0/24, подсеть data 10.0.3.0/24. К data применён inbound NSG: 100 Allow из app на TCP/5432, 200 Deny из VirtualNetwork на TCP/5432. Маршрут есть, на NIC дополнительных NSG нет, исходящий трафик app разрешён. Что произойдёт с новым TCP-соединением из app и с ответом сервера?
```

**VNet** задаёт диапазоны и подсети. Таблица маршрутов определяет путь, а **NSG** фильтрует поток по адресам, протоколу и портам. Правила обрабатываются по приоритету, начиная с меньшего числа. В примере первый SYN из `app` попадает в правило 100. NSG ведёт состояние потока, поэтому ответ проходит в рамках разрешённого соединения. Новое соединение из другой подсети VNet к TCP/5432 попадёт в правило 200.

NSG прикрепляют к подсети или сетевому интерфейсу. При двух назначениях трафик должен пройти оба набора правил. **Application Security Groups** позволяют указывать назначение VM в правилах через членство в логической группе, например `app`, вместо перечисления адресов. Правка правила влияет прежде всего на новые соединения, существующие могут продолжить работу. Для доступа наружу различают разрешение NSG и наличие исходящего маршрута с явным способом выхода, например NAT Gateway. Для новых VNet на API после 31 марта 2026 года подсети по умолчанию приватные, существующие VNet сохраняют прежнюю конфигурацию.

Допустим, соседняя VNet использует `10.0.4.0/24`. Эта сеть не пересекается с подсетями `app` и `data`, но входит в `10.0.0.0/16`. Для [обычного peering двух VNet](https://learn.microsoft.com/azure/virtual-network/virtual-network-manage-peering) придётся развести адресные пространства целиком. Изменение NSG не устранит пересечение.

[Приоритеты и состояние NSG](https://learn.microsoft.com/azure/virtual-network/network-security-groups-overview), [исходящий доступ VNet](https://learn.microsoft.com/azure/virtual-network/ip-services/default-outbound-access).

## Q16. Чем различаются Application Gateway и Front Door?

```text
Один публичный HTTPS hostname обслуживает пользователей в двух географиях. Нужны HTTP-маршрутизация на edge и переключение между двумя здоровыми origin по probes без смены DNS-записи приложения. У обоих origin есть доступный для глобального прокси HTTPS-вход. В каждом регионе нужен отдельный приватный L7-вход с маршрутом /api только для клиентов VNet. Какие уровни балансировки подходят?
```

**Azure Front Door Standard/Premium** работает на глобальном edge как HTTP(S) reverse proxy. Он терминирует TLS, выбирает доступный origin из группы по настройкам маршрутизации и health probes. Поддерживает CDN и WAF, чьи функции зависят от SKU. Private Link к поддерживаемому origin относится к Premium. Быстрота переключения зависит от настроек probes и состояния origin.

**Application Gateway v2** работает на региональном уровне L7 и поддерживает URL-маршрутизацию, TLS и приватный frontend в соответствующей конфигурации. WAF доступен в WAF_v2. В сценарии глобальный и региональный входы решают разные задачи. Публичный клиент идёт через Front Door к здоровому HTTPS origin. Клиент VNet обращается по внутреннему DNS-имени к приватному frontend Application Gateway, где правило для `/api` выбирает региональный пул. Этот путь не проходит через Front Door. Приватный адрес внутри VNet сам по себе недоступен произвольному глобальному прокси.

Для TCP/UDP применяют Azure Load Balancer на L4, в том числе отдельный cross-region вариант для поддерживаемых сценариев. **Traffic Manager** выбирает endpoint через DNS, а клиент подключается к endpoint напрямую. Кэширование DNS и действующие соединения влияют на время переключения.

[Сравнение средств балансировки Azure](https://learn.microsoft.com/azure/architecture/guide/technology-choices/load-balancing-overview), [маршрутизация Front Door](https://learn.microsoft.com/azure/frontdoor/routing-methods), [Private Link для Front Door](https://learn.microsoft.com/azure/frontdoor/private-link).

## Q17. (!) Entra ID (бывший Azure AD)?

```text
Сотрудник вошёл корпоративной учётной записью с MFA. Он должен читать содержимое известного файла sample.txt в одном закрытом контейнере через CLI с Entra-аутентификацией. Сеть работает, ключи аккаунта и SAS использовать нельзя. Какие две проверки определяют успешность доступа?
```

**Microsoft Entra ID**, прежнее название Azure AD, выдаёт идентичность и токены пользователям и приложениям. SSO связывает вход в приложения, MFA усиливает аутентификацию, Conditional Access учитывает контекст входа в рамках подходящей лицензии, а Identity Governance помогает управлять сроками и ревизиями доступа. Для внешних партнёров есть B2B collaboration. Для клиентской идентичности новых проектов рассматривают Entra External ID. Azure AD B2C перестал продаваться новым клиентам 1 мая 2025 года.

Успешный вход подтверждает идентичность. Разрешение прочитать blob проверяет Azure Storage через Azure RBAC и область назначения. В лаборатории администратор с правом назначать роли назначает роль пользователю на уровне контейнера. `SUB_ID`, `RG`, `ACCOUNT`, `CONTAINER` и `READER_OBJECT_ID` здесь переменные фикстуры.

```bash
scope="/subscriptions/$SUB_ID/resourceGroups/$RG/providers/Microsoft.Storage/storageAccounts/$ACCOUNT/blobServices/default/containers/$CONTAINER"
az role assignment create --assignee-object-id "$READER_OBJECT_ID" \
  --assignee-principal-type User --role "Storage Blob Data Reader" --scope "$scope"
```

После распространения роли сотрудник в своей сессии CLI скачивает тестовый объект в новый локальный файл. При `--auth-mode login` CLI получает OAuth-токен для Azure Storage. Команда `show` проверила бы лишь возможность получить свойства объекта.

```bash
az storage blob download --account-name "$ACCOUNT" --container-name "$CONTAINER" \
  --name sample.txt --file sample-local.txt --auth-mode login
```

Аварийный административный доступ проверяют отдельно. Например, в ходе согласованного учебного входа проверяют, что дежурный получил оповещение и нашёл событие в журнале входов.

Обычная роль Reader на management plane не даёт доступа к его содержимому. В портале для навигации дополнительно нужны права чтения ARM.

[Entra External ID](https://learn.microsoft.com/azure/active-directory/external-identities/customers/faq-customers), [роль для blob data](https://learn.microsoft.com/azure/storage/blobs/assign-azure-role-data-access), [Azure CLI и Entra-аутентификация](https://learn.microsoft.com/azure/storage/blobs/authorize-data-operations-cli).

## Q18. Что такое Managed Identities?

```text
App Service регулярно пересоздаётся, но субъект доступа должен сохранять свои назначения. Доступ нужен только к одному закрытому контейнеру Azure Blob Storage. Приложению разрешён сетевой доступ, хранить секрет и передавать ключ аккаунта нельзя. Как связать идентичность, токен и разрешение?
```

**Managed identity** позволяет совместимому ресурсу получить токен Entra ID без прикладного секрета. **System-assigned** identity привязана к конкретному ресурсу и удаляется вместе с ним. **User-assigned** identity создаётся отдельно, переживает пересоздание ресурса и может подключаться к нескольким поддерживаемым ресурсам. В сценарии назначают роль `Storage Blob Data Reader` на нужном контейнере для principal ID user-assigned identity. При создании App Service эту identity подключают снова.

Пример .NET с `Azure.Identity` 1.15+ и `Azure.Storage.Blobs` 12.x. Учебный пример использует client ID уже подключённой identity и существующий тестовый blob. Для создания назначения используют principal ID, а при выборе identity в SDK используют client ID.

```csharp
using Azure.Identity;
using Azure.Storage.Blobs;

var identity = new ManagedIdentityCredential(
    ManagedIdentityId.FromUserAssignedClientId(clientId));
var blob = new BlobClient(blobUri, identity);
var download = await blob.DownloadContentAsync();
```

SDK получает токен с нужной областью. Успех чтения также зависит от роли и сети. `DefaultAzureCredential` умеет выбирать из нескольких источников, включая локальную сессию разработчика. Явный выбор credential удобен, когда требуется однозначно определить используемую identity. В AKS доступ конкретного Pod обычно настраивают через Microsoft Entra Workload ID с федерацией учётной записи Kubernetes.

[Managed identities](https://learn.microsoft.com/entra/identity/managed-identities-azure-resources/overview), [user-assigned identity для .NET](https://learn.microsoft.com/dotnet/azure/sdk/authentication/user-assigned-managed-identity).

## Q19. (!) Что такое Synapse Analytics?

```text
В Azure Synapse Analytics аналитик раз в неделю исследует Parquet в ADLS Gen2 обычным SQL. Предварительная загрузка таблиц запрещена и выделенные вычисления в простое не нужны. Другая команда готовит данные в Spark. Как распределить работу в Synapse?
```

**Azure Synapse Analytics** объединяет SQL, Spark и конвейеры интеграции данных в рабочей области. **Serverless SQL pool** подходит для нерегулярного запроса к данным в озере. Его стоимость привязана к обработанному объёму. Партиционирование, проекция нужных колонок и подходящий формат уменьшают чтение. Spark pool выполняет распределённые преобразования, а Synapse Pipelines могут оркестрировать оба шага.

Пример запроса в serverless pool после создания внешнего источника `Lake` с нужными правами. Файлы под указанным путём содержат строки за ноябрь 2026 года и поле `amount` типа DECIMAL. Результат содержит одну агрегированную сумму для этих файлов.

```sql
SELECT SUM(amount) AS total_amount
FROM OPENROWSET(
    BULK 'orders/year=2026/month=11/*.parquet',
    DATA_SOURCE = 'Lake',
    FORMAT = 'PARQUET'
) WITH (amount DECIMAL(18, 2)) AS orders;
```

**Dedicated SQL pool** даёт выделяемую вычислительную мощность для DWH и постоянной нагрузки. Когда вычисления приостановлены, хранение продолжает тарифицироваться. Пулы **Synapse Data Explorer (Preview)** выведены из эксплуатации 7 октября 2025 года. Для аналитики логов Microsoft описывает переход на Real-Time Intelligence в Fabric. Synapse SQL и Spark остаются отдельными компонентами.

[Обзор Synapse](https://learn.microsoft.com/azure/synapse-analytics/overview-what-is), [OPENROWSET](https://learn.microsoft.com/azure/synapse-analytics/sql/develop-openrowset), [миграция с Synapse Data Explorer](https://learn.microsoft.com/fabric/real-time-intelligence/migrate-synapse-data-explorer).

## Q20. Что такое Azure Data Factory?

```text
Каждую ночь требуется скопировать данные локального SQL Server в ADLS Gen2, преобразовать их и загрузить результат в Synapse. Входящие подключения в локальную сеть запрещены, разрешены исходящие соединения runtime. Порция определяется источником orders и окном UTC [2026-12-14T00:00Z, 2026-12-15T00:00Z). После закрытия окна данные неизменны. Запуски для этой порции не пересекаются. Приёмник допускает замену порции в одной транзакции.
Первый запуск мог зафиксировать результат и потерять подтверждение. При повторе меняется RunId. Нужны история обеих попыток и один экземпляр каждой строки в результате. Как выбрать среду каждого шага и безопасно повторить загрузку?
```

**Azure Data Factory** оркестрирует ETL и ELT. Trigger запускает pipeline, activities исполняют шаги, linked services описывают подключения, а Integration Runtime предоставляет сетевой и вычислительный контекст. Источники и назначения выбирают по поддерживаемым коннекторам.

В этом сценарии **Copy Activity** читает локальный SQL Server через self-hosted Integration Runtime с доступом к источнику и ADLS. **Mapping Data Flow** обрабатывает уже выгруженные файлы на управляемом Spark через Azure Integration Runtime. Затем результат загружают в Synapse. Если преобразование выполняется после загрузки в целевом хранилище, это ELT.

Разделите идентификатор порции и идентификатор попытки. В ключ порции входят `orders` и обе границы окна UTC. Начало включают, конец исключают. Значение `@pipeline().RunId` сохраняют в истории выполнения. Если использовать его для поиска уже загруженных строк, новый запуск не найдёт результат первой попытки.

1. Подготовьте полную порцию в отдельной staging-области попытки. Сверьте состав и уникальность ключей с закрытым источником. Частичную выгрузку соберите заново.
2. В одной транзакции приёмника замените только строки этой порции проверенным набором и запишите отметку о публикации по ключу порции.
3. После потери подтверждения дождитесь определённого исхода транзакции и проверьте отметку и целевые строки. При подтверждённом успехе пропустите публикацию. После отката повторите замену. Даже повторная замена тем же набором сохранит состав строк.

В Monitor откройте запуск и список Activity runs. Команда `Rerun from failed activity` позволяет возобновить выполнение со сбойного шага. Если просто дописать две строки после уже успешной записи тех же двух строк, в результате окажутся четыре. Само наличие staging и истории запусков от этого не защищает.

ADF поддерживает визуальное проектирование, Git и CI/CD, а также вызов внешних вычислений для специализированных задач. Synapse Pipelines основаны на возможностях ADF, но набор функций различается. Data Factory в Microsoft Fabric имеет собственные границы миграции и поддержки.

[Переменные запуска](https://learn.microsoft.com/azure/data-factory/control-flow-system-variables), [повтор в Monitor](https://learn.microsoft.com/azure/data-factory/monitor-visually), [Возможности ADF](https://learn.microsoft.com/azure/data-factory/introduction), [Integration Runtime](https://learn.microsoft.com/azure/data-factory/concepts-integration-runtime), [отличия Synapse Pipelines](https://learn.microsoft.com/azure/synapse-analytics/data-integration/concepts-data-factory-differences).

## Q21. Чем различаются Event Hubs и Service Bus?

```text
Поток A: два приложения независимо читают телеметрию, повтор чтения нужен за последние 48 часов, клиенты используют Kafka protocol. Поток B: один отправитель ставит команды каждого orderId в нужном порядке. Для одного заказа обработчик берёт по одной команде в порядке очереди, подтверждает её после фиксации в БД. У каждой команды есть постоянный commandId. После исчерпания доставок команду откладывают в DLQ для отдельного разбора.
Если 41 попала в DLQ, бизнес разрешает применить 42 до исправления 41. Исправленную 41 отправляют заново с тем же commandId и новым транспортным MessageId. Какие сервисы и настройки нужны и какой порядок сохранится?
```

```mermaid
flowchart LR
    telemetry["Телеметрия"] --> brokerA["Транспорт A"]
    brokerA --> analytics["Аналитика"]
    brokerA --> audit["Аудит"]
    orders["Команды заказов"] --> brokerB["Транспорт B"]
    brokerB --> worker["Обработчик заказов"]
```

**Event Hubs** хранит партиционированный поток в пределах retention. Consumer groups независимо читают телеметрию и сохраняют свои позиции. Подтверждение позиции одного потребителя не удаляет событие для остальных. Для потока A подходит Standard при достаточной пропускной способности и явно настроенном retention не менее 48 часов. В Standard можно задать до семи дней хранения. Kafka endpoint доступен начиная со Standard. При переносе клиента сверяют настройки протокола, аутентификацию и поддерживаемые возможности Kafka.

**Service Bus** предоставляет очереди и топики с подписками. Для потока B нужны сессии с `SessionId=orderId`, приём в `PeekLock` и подтверждение `Complete` после фиксации результата. Вариант для одного обработчика команд реализуется через очередь Standard или Premium с включёнными sessions. Если обработчик зафиксировал изменение, но потерял lock до `Complete`, сообщение может прийти снова. Обработчик записывает `commandId` под уникальным ограничением и меняет заказ в одной транзакции БД. При повторной доставке уже зафиксированной команды он подтверждает сообщение без второго изменения заказа. После исчерпания допустимых доставок сообщение переходит в DLQ. Транзакции брокера покрывают поддерживаемые операции Service Bus. Запись в прикладную БД требует собственной границы атомарности.

Для `Azure.Messaging.ServiceBus` 7.x задайте параметры `CreateSessionProcessor`. Обработчик ждёт завершения транзакции, затем вызывает `await args.CompleteMessageAsync(args.Message)`. При потере блокировки после коммита повторная доставка проверит уже сохранённый `commandId`.

```csharp
var options = new ServiceBusSessionProcessorOptions
{
    ReceiveMode = ServiceBusReceiveMode.PeekLock,
    MaxConcurrentCallsPerSession = 1,
    AutoCompleteMessages = false
};
```

Если команда 41 ушла в DLQ, обработчик может завершить 42. При повторной постановке 41 брокер назначит ей новое время и новый `SequenceNumber`. Прежнее место в сессии не восстановится. Для сценария допустим порядок эффектов 42, затем 41.

Если по правилам заказа 42 обязана ждать 41, добавьте прикладной номер и храните следующий ожидаемый номер вместе с заказом. При пропуске сохраните 42 в устойчивом буфере и подтвердите её только после записи в буфер. После успешной обработки 41 примените отложенную 42 с проверкой номера и защитой от повторов. Сессия и дедупликация по `commandId` сами по себе пропуск не выявляют.

[Параметры обработчика сессии .NET](https://learn.microsoft.com/dotnet/api/azure.messaging.servicebus.servicebussessionprocessoroptions?view=azure-dotnet), [Тарифы и retention Event Hubs](https://learn.microsoft.com/azure/event-hubs/compare-tiers), [настройки Kafka-клиента](https://learn.microsoft.com/azure/event-hubs/apache-kafka-configurations), [сессии Service Bus](https://learn.microsoft.com/azure/service-bus-messaging/message-sessions), [блокировка и подтверждение](https://learn.microsoft.com/azure/service-bus-messaging/message-transfers-locks-settlement).

## Q22. (!) Что такое Azure OpenAI Service?

```text
У тестового приложения есть согласованная модель OpenAI, доступная в нескольких вариантах deployment Microsoft Foundry. Доступ к API нужен по private endpoint. Обработка запросов за пределами выбранной Azure geography запрещена. Как проверить сетевую изоляцию и место инференса по отдельности?
```

**Azure OpenAI** предоставляет модели OpenAI в Azure в составе Microsoft Foundry. Для приложения настраивают private endpoint, резолвинг имени внутри VNet, отключают публичный доступ и выдают вызывающей identity минимальные права. Маршрут до API определяет доступ к ресурсу. Место обработки промптов задаёт отдельно выбранный тип deployment.

Для указанной географии выбирают доступный региональный deployment, например Standard, если документация модели и режима подтверждает нужную географию обработки. **Global** может обработать запрос в другой поддерживаемой географии. **Data Zone** ограничивает обработку рамками выбранной зоны данных, которая может быть шире требуемой географии. Место хранения сохранённых данных проверяют отдельно от инференса. Private Link не меняет режим размещения модели.

Промпты и ответы не используются для обучения базовых моделей по условиям сервиса. Требования хранения следует проверять для выбранного API, функций с состоянием и режима abuse monitoring. Customer-managed keys доступны в поддерживаемых конфигурациях. Комплаенс системы определяется настройками, данными, применимыми обязательствами и проверкой организации. У публичного API OpenAI свои условия, сеть, квоты и перечень моделей.

[Данные и география обработки](https://learn.microsoft.com/azure/foundry/responsible-ai/openai/data-privacy), [сетевая изоляция Foundry](https://learn.microsoft.com/azure/ai-foundry/how-to/configure-private-link?view=foundry), [типы deployment](https://learn.microsoft.com/azure/foundry/foundry-models/concepts/deployment-types).

## Q23. Что такое Azure Machine Learning?

```text
Команда обучает свою модель прогноза на версионированном наборе данных. Приложение ожидает ответ на единичный запрос в своём HTTP-дедлайне, а каждую ночь требуется оценить миллион записей с выгрузкой результатов в хранилище. Результат ночного расчёта может появиться позже вызова. Как разделить способы публикации Azure ML?
```

**Azure Machine Learning** поддерживает цикл от эксперимента до развёртывания своей модели. Workspace хранит ссылки на данные, эксперименты, окружения и модели. Обучение запускается на выбранных CPU/GPU compute clusters, MLflow фиксирует параметры и метрики, Model Registry помогает закрепить конкретный артефакт. AutoML подбирает варианты модели и параметры, а Designer позволяет собирать рабочие процессы визуально.

В Azure ML CLI/SDK v2 **online endpoint** обслуживает запросы с ответом в реальном времени. В тесте прогноз одной записи должен прийти в пределах измеренного дедлайна. **Batch endpoint** запускает асинхронную задачу, которая читает набор данных и оставляет результат в хранилище. Клиент получает идентификатор job, а завершение проверяет отдельно. Training compute можно масштабировать до нуля в простое, тогда как для online endpoint считают базовую ёмкость и отдельно проверяют задержку при масштабировании.

Для продвижения версии через CI/CD закрепляют версию зарегистрированной модели, окружение и конфигурацию deployment. Механизм Azure OpenAI из Q22 предназначен для доступа к готовой модели и имеет свою модель размещения.

[Endpoints Azure ML](https://learn.microsoft.com/azure/machine-learning/concept-endpoints?view=azureml-api-2), [Batch endpoints](https://learn.microsoft.com/azure/machine-learning/concept-endpoints-batch?view=azureml-api-2).

## Q24. (!) В чём сильные и слабые стороны Azure по сравнению с AWS?

```text
У компании есть Windows Server и SQL Server с лицензиями, для которых подтверждена применимость Azure Hybrid Benefit. Узлы в дата-центре нужно оставить, но включить в централизованный учёт. У команды уже есть поддержка AWS. Кандидаты удовлетворяют обязательным требованиям по региону и доступности. Как сравнить платформы по этому сценарию?
```

В Azure у этого проекта есть измеримые преимущества. **Azure Hybrid Benefit** может снизить конкретную лицензионную статью. **Azure Arc** даёт способ включить подходящие локальные узлы в управление через Azure Resource Manager. **Entra ID** может использовать существующую корпоративную идентичность. Закупочные условия имеют силу, если подтверждены конкретным договором. Azure OpenAI полезен при требованиях к его deployment, квотам и сети.

Сравнивают одну и ту же схему доступности и одинаковую нагрузку. В расчёт включают вычисления, сеть, хранение, лицензии, миграцию и сопровождение. AWS может дать преимущество за счёт готовых навыков, автоматизации и поддержки, а также подходящих лицензионных условий. DTU, RU/s и другие специфичные единицы Azure требуют измерения нагрузки для прогноза счёта. Отказы идентичности, DNS и региона проверяют у обеих архитектур по реальным зависимостям, SLA и тестам восстановления.

[Azure Hybrid Benefit](https://azure.microsoft.com/pricing/hybrid-benefit/), [Azure Arc](https://learn.microsoft.com/azure/azure-arc/servers/overview), [Azure Pricing Calculator](https://azure.microsoft.com/pricing/calculator/).

## Q25. (!) Когда выбирать Azure?

```text
Два кандидата закрывают функциональные требования Linux API. Обязательное условие: данные и резервные копии в разрешённых регионах, RTO до 30 минут при отказе региона. Оба подтвердили размещение данных и копий в разрешённых регионах. На пилоте Azure подтвердил 22 минуты и полную годовую стоимость 120 тыс. условных единиц. Другой провайдер показал 45 минут и 100 тыс. Что учитывается при выборе и при каком изменении сравнение пересматривают?
```

Сначала проверяют обязательные требования, затем сопоставляют стоимость и эксплуатацию среди прошедших вариантов. При указанных данных Azure укладывается в RTO, второй пилот пока превышает предел. Если второй вариант после подтверждённой доработки уложится в 30 минут, сравнение открывается снова. Результат пилота относится к проверенному масштабу и сценарию отказа. Для готовности к эксплуатации надо проверить масштаб, RPO, восстановление зависимостей и соблюдение резидентности по каждому сервису.

В другой задаче важными факторами могут оказаться права на Hybrid Benefit, использование Entra ID, Azure Arc, конкретная модель Azure OpenAI или контракт на поддержку. Для нового Linux/ML-проекта применяют те же критерии пригодности, включая доступность SKU в регионе, эксплуатационные навыки, стоимость миграции и наблюдаемые SLO. Требования аудита сверяют с областью конкретного сервиса и своей конфигурацией.

[Выбор регионов Azure](https://learn.microsoft.com/azure/reliability/regions-overview), [Azure Well-Architected Framework](https://learn.microsoft.com/azure/well-architected/).

---

## See also

- [AWS](aws-interview.md) • главный конкурент
- [GCP](gcp-interview.md) • другой конкурент
- [Serverless](serverless-interview.md) • Functions, Container Apps
- [Cloud-native Patterns](cloud-native-patterns-interview.md) • patterns
- [Kubernetes](../devops/kubernetes-interview.md) • AKS
- [Микросервисы](../architecture/microservices-interview.md) • на Azure
- [PostgreSQL](../databases/postgresql-interview.md) • Database for PostgreSQL
- [Redis](../databases/redis-interview.md) • Azure Cache for Redis
- [Apache Kafka](../messaging/kafka-interview.md) • Event Hubs
- [RabbitMQ](../messaging/rabbitmq-interview.md) • Service Bus
- [Application Security](../security/application-security-interview.md) • Entra ID
- [LLM Basics](../ai-ml/llm-basics-interview.md) • Azure OpenAI
- [MLOps](../ai-ml/mlops-interview.md) • Azure ML
- [OAuth2](../security/oauth2-interview.md) • Entra ID identity

