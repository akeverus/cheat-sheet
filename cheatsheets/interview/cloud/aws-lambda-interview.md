---
title: "Вопросы на собеседовании: AWS Lambda"
description: "AWS Lambda: cold start, runtimes, layers, concurrency, reserved/provisioned, integrations (API Gateway, S3, SQS), monitoring, limits, SAM/CDK/Serverless Framework, best practices"
tags:
  - interview
  - cloud
  - aws-lambda-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "AWS Lambda"
  - "AWS Lambda interview"
  - "Lambda interview"
prerequisites: []
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `AWS Lambda`

AWS Lambda запускает код по запросам и событиям без управления серверами со стороны команды. Вопросы про обычные on-demand Lambda Event Functions, если не указан другой режим. Примеры учитывают изменения квот Event Functions и SQS FIFO в ноябре 2026 года.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [AWS Lambda Documentation](https://docs.aws.amazon.com/lambda/)
- [AWS Lambda Best Practices](https://docs.aws.amazon.com/lambda/latest/dg/best-practices.html)
- [AWS SAM Documentation](https://docs.aws.amazon.com/serverless-application-model/)
- [Serverless Framework](https://www.serverless.com/)
- [Lambda Powertools (Python, TS, Java)](https://docs.powertools.aws.dev/)
- [AWS Compute Blog](https://aws.amazon.com/blogs/compute/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое AWS Lambda?](#q1--что-такое-aws-lambda)
- [Q2. (!) Как устроен жизненный цикл вызова Lambda (cold start и warm start)?](#q2--как-устроен-жизненный-цикл-вызова-lambda-cold-start-и-warm-start)
- [Q3. (!) Какие runtime поддерживает Lambda?](#q3--какие-runtime-поддерживает-lambda)
- [Q4. ZIP-деплой против container images – что выбрать?](#q4-zip-деплой-против-container-images--что-выбрать)

**Cold start**
- [Q5. (!) Что такое cold start?](#q5--что-такое-cold-start)
- [Q6. (!) Как уменьшить cold start?](#q6--как-уменьшить-cold-start)
- [Q7. (!) Как работает SnapStart для Java?](#q7--как-работает-snapstart-для-java)
- [Q8. Что такое Provisioned Concurrency?](#q8-что-такое-provisioned-concurrency)

**Конфигурация**
- [Q9. (!) Как задаются память, CPU и timeout?](#q9--как-задаются-память-cpu-и-timeout)
- [Q10. Как работать с переменными окружения (environment variables)?](#q10-как-работать-с-переменными-окружения-environment-variables)
- [Q11. Что такое Lambda Layers?](#q11-что-такое-lambda-layers)
- [Q12. (!) Чем ARM (Graviton2) отличается от x86 в Lambda?](#q12--чем-arm-graviton2-отличается-от-x86-в-lambda)

**Integrations / Triggers**
- [Q13. (!) Как связать API Gateway и Lambda?](#q13--как-связать-api-gateway-и-lambda)
- [Q14. Что такое Lambda Function URLs?](#q14-что-такое-lambda-function-urls)
- [Q15. (!) Как Lambda обрабатывает события из S3, DynamoDB Streams и Kinesis?](#q15--как-lambda-обрабатывает-события-из-s3-dynamodb-streams-и-kinesis)
- [Q16. (!) Как использовать SQS в качестве триггера?](#q16--как-использовать-sqs-в-качестве-триггера)
- [Q17. Что такое EventBridge и зачем он нужен?](#q17-что-такое-eventbridge-и-зачем-он-нужен)
- [Q18. Зачем нужны Step Functions для оркестрации?](#q18-зачем-нужны-step-functions-для-оркестрации)

**Concurrency**
- [Q19. (!) Что такое concurrent executions?](#q19--что-такое-concurrent-executions)
- [Q20. Чем reserved concurrency отличается от provisioned?](#q20-чем-reserved-concurrency-отличается-от-provisioned)
- [Q21. (!) Что происходит при превышении лимита concurrency?](#q21--что-происходит-при-превышении-лимита-concurrency)

**Limits**
- [Q22. (!) Какие лимиты у Lambda?](#q22--какие-лимиты-у-lambda)
- [Q23. Что делать, если задача не помещается в один вызов Lambda?](#q23-что-делать-если-задача-не-помещается-в-один-вызов-lambda)

**Networking**
- [Q24. (!) Как и зачем запускать Lambda в VPC?](#q24--как-и-зачем-запускать-lambda-в-vpc)
- [Q25. Был ли cold start в VPC проблемой и актуально ли это сейчас?](#q25-был-ли-cold-start-в-vpc-проблемой-и-актуально-ли-это-сейчас)

**Deployment**
- [Q26. (!) Чем отличаются SAM, CDK и Serverless Framework?](#q26--чем-отличаются-sam-cdk-и-serverless-framework)
- [Q27. Как работают versions, aliases и traffic shifting в Lambda?](#q27-как-работают-versions-aliases-и-traffic-shifting-в-lambda)

**Monitoring**
- [Q28. (!) Как наблюдать за Lambda через CloudWatch Logs и X-Ray?](#q28--как-наблюдать-за-lambda-через-cloudwatch-logs-и-x-ray)
- [Q29. Из чего складывается стоимость Lambda?](#q29-из-чего-складывается-стоимость-lambda)

**Production**
- [Q30. (!) Когда стоит использовать Lambda, а когда нет?](#q30--когда-стоит-использовать-lambda-а-когда-нет)
- [Q31. Какие best practices для Lambda?](#q31-какие-best-practices-для-lambda)
- [Q32. (!) Какие частые ошибки при работе с Lambda?](#q32--какие-частые-ошибки-при-работе-с-lambda)

## Q1. (!) Что такое AWS Lambda?

```text
В бакет S3 нерегулярно загружают фотографии. На каждый новый объект в префиксе uploads/ нужно запускать короткое преобразование. Дежурный процесс на своей ВМ держать не хотят. Результат сохраняют под другим префиксом.
```

**AWS Lambda** запускает пользовательский код по событию и управляет средой выполнения и её масштабированием. Вызов получает событие и контекст, а долговечный результат сохраняется во внешнем хранилище. Для примера S3 вызывает функцию при загрузке в `uploads/`, а миниатюра записывается в `thumbnails/` вне фильтра уведомления.

Подход подходит для API, вебхуков, задач по расписанию, коротких ETL-операций и реакции на изменения данных. Обычный on-demand режим тарифицируется по запросам и оплачиваемой длительности. Дополнительные режимы и хранилище имеют свои ставки. Масштабирование ограничено квотами и скоростью выделения новых окружений. [Модель Event Functions](https://docs.aws.amazon.com/lambda/latest/dg/lambda-functions-chapter.html).

## Q2. (!) Как устроен жизненный цикл вызова Lambda (cold start и warm start)?

```text
Обычная on-demand Event Function на Python без SnapStart и Provisioned Concurrency. В новой среде A первым выполняется r1 и завершается штатно. Та же среда A без сброса принимает r2. Пока r2 выполняется, в новой среде B начинается первый вызов этой среды r3.
```

Init может начаться ещё до первого Invoke. Lambda готовит окружение в фазе **Init**: запускает расширения, runtime и код функции вне обработчика. В фазе **Invoke** выполняется обработчик. После вызова Lambda может заморозить среду и затем переиспользовать её. В примере у `r1` и `r3` новая среда, а `r2` переиспользует `A`. При удалении окружения у расширений есть фаза **Shutdown**.

SDK-клиент можно создать при загрузке модуля, например `s3 = boto3.client("s3")`. Повторное использование окружения позволяет повторно использовать клиент, но его соединения могут закрыться за время простоя. Lambda не обещает определённое время жизни окружения. Если бы r1 завершился таймаутом, Lambda могла бы сбросить A и повторить Init перед r2. Такой suppressed init может не выделяться в логах отдельной фазой. Одного совпадения идентификатора среды для вывода о прогреве мало. [Жизненный цикл окружения](https://docs.aws.amazon.com/lambda/latest/dg/lambda-runtime-environment.html).

## Q3. (!) Какие runtime поддерживает Lambda?

```text
Нужно развернуть три Event Functions: обычный обработчик Python 3.13, скомпилированный Go-бинарник с собственным bootstrap и обработчик с системными зависимостями из Linux-образа. Для всех требуется совместимость с Lambda Runtime API.
```

**Managed runtime** предоставляет подготовленную языковую среду, например Python 3.13, Node.js 22 или Java 21. AWS публикует отдельный календарь поддержки для каждого идентификатора runtime. Проверяй его при выборе версии.

Для Go подойдёт ZIP с исполняемым `bootstrap` и OS-only runtime `provided.al2023`. Код использует Runtime API сам или через адаптер языка, например `aws-lambda-go`. Отдельный старый `go1.x` снят с поддержки. У образа есть AWS base images с готовым runtime и OS-only или сторонние образы, в которых нужен совместимый runtime interface client. Образ и нативные библиотеки собирают под целевую архитектуру. [Список runtimes](https://docs.aws.amazon.com/lambda/latest/dg/lambda-runtimes.html).

## Q4. ZIP-деплой против container images – что выбрать?

```text
Новый обработчик Event Function должен разворачиваться одним артефактом. При старте он не может скачать модель из внешнего хранилища. Модель и нативные зависимости занимают 420 MB в распакованном виде. Совместимый Linux-образ для одной архитектуры занимает 1,2 GB в распакованном виде.
```

В этих условиях подходит **container image**. Распакованный ZIP вместе со слоями и custom runtime ограничен 250 MB. При прямой загрузке ZIP лимит сжатого архива составляет 50 MB, для более крупного архива используют S3 в рамках того же распакованного лимита. Максимальный распакованный образ, включая все слои, составляет 10 GB.

Образ хранится в ECR, поддерживает один целевой набор инструкций и должен отвечать контракту Lambda. У Event Function runtime получает события через Runtime API. Одного HTTP-сервера на открытом порту недостаточно. Для Lambda Web Functions действует отдельный контракт веб-сервера. Корневая файловая система доступна для чтения, для временных файлов используют `/tmp`. ZIP тоже поддерживает custom runtime. Тип пакета уже созданной функции сменить нельзя, для перехода создают другую функцию. Скорость старта зависит от артефакта и Init, поэтому сравнивать варианты следует по замерам одной нагрузки. [Образы Lambda](https://docs.aws.amazon.com/lambda/latest/dg/images-create.html).

## Q5. (!) Что такое cold start?

```text
В двух вызовах on-demand функции без SnapStart обработчик занял по 40 мс. Для r1 Lambda создала новую среду и в отчёте указала Init Duration: 620 ms. Для r2 среда использована повторно, Init в этом сценарии не выполнялся.
```

**Cold start** возникает, когда вызову требуется подготовить новое окружение. Задержку могут добавить подготовка пакета, запуск runtime и расширений, импорты и инициализация приложения. `r1` холодный даже при той же длительности обработчика, что у `r2`. Новый экземпляр может понадобиться при росте нагрузки или после обновления, а таймер простоя для прогнозирования этого момента AWS не гарантирует.

Отдельно измеряй задержку, которую видит клиент. Поле `Init Duration` помогает локализовать часть этой задержки. После сбоя возможен **suppressed init** без отдельной строки Init между вызовами. За ориентир бери наблюдаемое распределение конкретной функции. [Отчёты Init и Invoke](https://docs.aws.amazon.com/lambda/latest/dg/lambda-runtime-environment.html).

## Q6. (!) Как уменьшить cold start?

```text
Java 21, ZIP, on-demand. При росте concurrency p99 составляет 1,2 с. В холодном вызове Init занимает около 900 мс, Invoke около 80 мс. Часть библиотек нужна одному редкому маршруту. Увеличивать постоянные расходы без замеров команда не готова.
```

Сначала измерь вклад зависимостей и статической инициализации. Убери лишние библиотеки. Ленивую загрузку применяй выборочно, поскольку она переносит затраты на первый запрос, которому нужна библиотека. Дополнительная память увеличивает долю CPU и может сократить CPU-зависимый Init. Сравни p99 и цену на нескольких настройках, при смене архитектуры пересобери нативные зависимости.

Для совместимых опубликованных Java-версий попробуй **SnapStart** и сравни Restore с прежней инициализацией. **Provisioned Concurrency** стоит оценить отдельно, если нужна заранее выделенная ёмкость и понятна цена простоя. Периодический тестовый вызов не гарантирует прогрев всех сред при всплеске. [Рекомендации AWS](https://docs.aws.amazon.com/lambda/latest/dg/best-practices.html).

## Q7. (!) Как работает SnapStart для Java?

```text
Java 21, ZIP, /tmp 512 MB, SnapStart применяется к опубликованной версии 4. Алиас prod указывает на 4. Provisioned Concurrency выключена. Приложение при инициализации вычисляет идентификатор, который должен быть разным в каждой среде. Понадобились два новых окружения версии 4.
```

При публикации версии с включённым **SnapStart** Lambda инициализирует её и сохраняет снимок памяти и диска. При создании новой среды Lambda восстанавливает этот снимок. В прогретой среде следующие вызовы могут выполняться без нового восстановления. `$LATEST` этой настройкой не покрывается.

Значение, вычисленное до снимка, может повториться после восстановления. Для идентификатора среды подходит генерация после Restore, например в `afterRestore`. Идентификатор вызова создают на каждый вызов. Сетевые соединения и временные данные из снимка требуют проверки актуальности.

AWS указывает поддержку управляемых Java 11+, Python 3.12+ и .NET 8+ в совместимых версиях. С 2 сентября 2026 года SnapStart также поддерживает совместимые container images. Provisioned Concurrency, EFS, S3 Files и `/tmp` больше 512 MB с SnapStart несовместимы. Список runtime и регионов сверяй перед внедрением. [SnapStart и ограничения](https://docs.aws.amazon.com/lambda/latest/dg/snapstart.html), [поддержка образов](https://aws.amazon.com/about-aws/whats-new/2026/07/aws-lambda-snapstart-container/).

## Q8. Что такое Provisioned Concurrency?

```text
Алиас prod критичного API имеет 10 заранее выделенных окружений в статусе READY. Reserved concurrency функции равна 30. Свободной on-demand ёмкости и темпа масштабирования хватает. В алиас одновременно приходят 14 вызовов, других вызовов нет, SnapStart выключен.
```

**Provisioned Concurrency** заранее инициализирует число сред для конкретной версии или алиаса. Если все десять свободны, они могут обслужить десять вызовов примера. Четыре сверх них используют on-demand ёмкость и могут попасть на холодный старт. Если доступная ёмкость исчерпана, возможен throttling. Готовая среда сокращает задержку Init, а задержку handler и запросов к зависимостям измеряют отдельно.

Настройку применяют к алиасу, например через `put-provisioned-concurrency-config` с `--qualifier prod` и `--provisioned-concurrent-executions 10`. Вызывающая интеграция должна обращаться к этому алиасу. Оплата за выделенную ёмкость идёт и в простое. Число сред можно менять по расписанию или по метрикам через Application Auto Scaling. [Provisioned Concurrency](https://docs.aws.amazon.com/lambda/latest/dg/provisioned-concurrency.html).

## Q9. (!) Как задаются память, CPU и timeout?

```text
За базу для сравнения вычислительных затрат на один вызов возьми конфигурацию 1024 MB. Одна и та же CPU-bound операция обработана в двух конфигурациях on-demand. При 1024 MB оплачиваемая длительность 300 мс, при 2048 MB 110 мс. Архитектура и ставка за GB-секунду одинаковы. Timeout задан в 2 секунды, обе попытки завершились штатно.
```

Память настраивается от 128 до 10 240 MB с шагом 1 MB. CPU выделяется пропорционально памяти, отдельной настройки vCPU нет. При 1769 MB доступна доля CPU, эквивалентная одному vCPU. Timeout задаётся отдельно, по умолчанию 3 секунды. Это предельное время одного вызова функции, а у клиента и интеграции могут быть собственные пределы.

Расход вычислительных ресурсов равен 0,300 против 0,220 GB·с на вызов, то есть снижение на `(0,300 − 0,220) / 0,300 ≈ 27%` при большей памяти. За запрос платят по той же ставке. Для I/O-bound функции прирост CPU может почти не менять длительность. Проверяй память, p95/p99 и стоимость на репрезентативной нагрузке, например через Lambda Power Tuning. [Квоты памяти](https://docs.aws.amazon.com/lambda/latest/dg/gettingstarted-limits.html), [настройка timeout](https://docs.aws.amazon.com/lambda/latest/dg/configuration-timeout.html).

## Q10. Как работать с переменными окружения (environment variables)?

```text
Опубликованная функция Python 3.13 должна читать имя таблицы и имя параметра из настройки окружения. Пароль базы должен меняться без публикации версии. Запущенные среды могут жить дольше интервала ротации. Роль функции можно ограничить конкретным параметром.
```

Переменные окружения представляют строки, доступны через `os.environ` и входят в конфигурацию опубликованной версии. Их суммарный лимит равен 4 KB. Помести в них имя таблицы и `DB_PASSWORD_PARAM`. Храни значение отдельно в Secrets Manager или как `SecureString` в Parameter Store.

```python
import os

import boto3

ssm = boto3.client("ssm")

def load_db_password():
    response = ssm.get_parameter(
        Name=os.environ["DB_PASSWORD_PARAM"],
        WithDecryption=True,
    )
    return response["Parameter"]["Value"]
```

Вызывающий код передаёт значение драйверу и не пишет его в логи. Execution role получает право `ssm:GetParameter` на нужный ресурс и при необходимости `kms:Decrypt` на используемый ключ. Для кэша задай срок, согласованный с ротацией. Шифрование ENV при хранении не меняет того, что код видит значение в процессе. [Переменные окружения](https://docs.aws.amazon.com/lambda/latest/dg/configuration-envvars.html).

## Q11. Что такое Lambda Layers?

```text
Две ZIP-функции Python 3.13 arm64 ссылаются на ARN одного слоя с суффиксом :7. Опубликовали :8. Релиз согласован только для первой функции. У каждой код и все зависимости в сумме занимают меньше 250 MB.
```

**Lambda Layer** отделяет общие зависимости от ZIP функции. Lambda распаковывает слои в `/opt`, а runtime ищет библиотеки по каталогам принятой структуры. Для Python это, например, каталог `python/` в корне архива. Бинарные пакеты собирают для Linux, версии Python и архитектуры функции.

Ссылка включает номер версии. Публикация `:8` не меняет ни одну ссылку на `:7`. У первой функции обновляют конфигурацию и при использовании алиаса выпускают новую версию. Вторая продолжает использовать `:7`. Можно подключить до пяти слоёв. Их распакованный объём входит в лимит 250 MB вместе с кодом. Для image deployment зависимости включают в образ. [Lambda Layers](https://docs.aws.amazon.com/lambda/latest/dg/chapter-layers.html).

## Q12. (!) Чем ARM (Graviton2) отличается от x86 в Lambda?

```text
Функцию Python 3.13 планируют перенести с x86_64 на arm64 в том же регионе. В ZIP есть чистый Python-код и нативное расширение, собранное только для x86_64. Есть возможность собрать arm64-вариант и провести нагрузочную проверку.
```

На `arm64` Lambda использует AWS Graviton. Чистый Python-код обычно переносится без изменений, но версия нативного расширения должна соответствовать архитектуре и runtime. То же относится к слоям, расширениям Lambda, внешним бинарникам Go/Rust и образам. В SAM целевую архитектуру задают через `Architectures: [arm64]`. Если оставить зависимость из примера в старой сборке, импорт модуля может завершиться ошибкой.

Сравни стоимость GB·с по тарифу региона и измерь длительность и p99 после пересборки. Меньшая ставка не гарантирует пропорциональную экономию за обработанную операцию. [Архитектуры Lambda](https://docs.aws.amazon.com/lambda/latest/dg/foundation-arch.html).

## Q13. (!) Как связать API Gateway и Lambda?

```text
Маршрут POST /orders вызывает Lambda синхронно через proxy integration. Клиенту нужна серверная валидация тела JSON на стороне шлюза до вызова функции. При миграции другой маршрут POST /orders на HTTP API настроен с payloadFormatVersion 2.0. Нужно сравнить возможности шлюзов и поля события Lambda.
```

```mermaid
flowchart LR
    C["HTTP-клиент"] --> G["API Gateway, proxy integration"]
    G --> L["Lambda"]
    L --> G
    G --> C
```

При proxy-интеграции клиент общается с API Gateway. Шлюз вызывает Lambda и преобразует её ответ в HTTP-ответ клиенту. Для валидации по модели в самом шлюзе выбирают **REST API** и настраивают validator, модель и соответствующий Content-Type. **HTTP API** подходит для маршрутов, которым хватает его возможностей, например JWT-авторизации и валидации в приложении.

REST API proxy передаёт метод в `event["httpMethod"]`. У HTTP API с форматом 2.0 это `event["requestContext"]["http"]["method"]`. Формат 2.0 также содержит `rawPath`. Для пользовательского домена учитывай особенности API mapping. Тело обычно строка, бинарный ввод отмечается `isBase64Encoded`.

Для одного POST сравни сокращённые события. В первом случае метод и путь лежат на верхнем уровне, во втором метод вложен в контекст.

```python
rest = {"httpMethod": "POST", "path": "/orders"}
http = {"version": "2.0", "rawPath": "/orders", "requestContext": {"http": {"method": "POST"}}}
```

```python
import json

def handler(event, context):
    method = event["requestContext"]["http"]["method"]
    return {
        "statusCode": 200,
        "headers": {"content-type": "application/json"},
        "body": json.dumps({"method": method}),
    }
```

Для маршрута с HTTP API 2.0 этот обработчик вернёт `200` и JSON с методом `POST`. Разрешение API Gateway на вызов функции задаётся отдельно. [Сравнение REST и HTTP API](https://docs.aws.amazon.com/apigateway/latest/developerguide/http-api-vs-rest.html), [форматы proxy](https://docs.aws.amazon.com/apigateway/latest/developerguide/http-api-develop-integrations-lambda.html).

## Q14. Что такое Lambda Function URLs?

```text
В одном аккаунте нужно дать сервисной IAM-роли доступ по HTTPS к алиасу Lambda prod. Клиент умеет подписывать запросы SigV4. Шлюз, его кэш и ключи API не нужны. HTTPS-адрес может быть доступен из публичного интернета при условии IAM-авторизации. URL создаётся после октября 2025 года.
```

**Function URL** даёт встроенный HTTPS-адрес для `$LATEST` или алиаса, например `https://abc123.lambda-url.us-east-1.on.aws/`. Он доступен через публичный интернет. Для примера выбери `AWS_IAM` и выдай вызывающей роли права `lambda:InvokeFunctionUrl` и `lambda:InvokeFunction` на соответствующий ресурс. Для нового URL AWS требует оба действия с октября 2025 года. Политики должны ограничивать вызов ожидаемым способом. При межаккаунтном доступе нужны разрешения и в политике ресурса.

Тип `NONE` отключает IAM-аутентификацию HTTP-запросов и при открытой политике делает URL общедоступным. URL поддерживает CORS. Ограничивать нагрузку функции можно reserved concurrency, при превышении URL может вернуть `429`. Возможностей API Gateway для проверки схемы тела и маршрутизации по разным интеграциям у URL нет. Отдельной платы за URL нет, применяются тарифы Lambda и передачи данных. [Доступ к Function URL](https://docs.aws.amazon.com/lambda/latest/dg/urls-auth.html), [конфигурация URL](https://docs.aws.amazon.com/lambda/latest/dg/urls-configuration.html).

## Q15. (!) Как Lambda обрабатывает события из S3, DynamoDB Streams и Kinesis?

```text
Объект в uploads/ вызывает Lambda через прямое уведомление S3. Другие две функции читают DynamoDB Streams и Kinesis через отдельные event source mappings. На каждый шард потока приходится не более одного батча в обработке, ParallelizationFactor=1. Частичный ответ и деление батча при ошибке отключены. Батч потока завершился ошибкой, число повторов ещё не исчерпано, запись моложе MaximumRecordAgeInSeconds и доступна в потоке.
```

S3 передаёт уведомление **асинхронно**. Принятое событие находится во внутренней очереди Lambda и подчиняется её политике асинхронного вызова. В обычном уведомлении структура `Records` содержит `record["s3"]["bucket"]["name"]` и URL-кодированный `record["s3"]["object"]["key"]`. Например, `uploads/red+bag.jpg` декодируется через `urllib.parse.unquote_plus` в `uploads/red bag.jpg`.

**DynamoDB Streams и Kinesis** читаются сервисом Lambda через ESM. `BatchSize` задаёт число записей, `MaximumBatchingWindowInSeconds` ограничивает ожидание накопления, а `MaximumRetryAttempts` и `MaximumRecordAgeInSeconds` влияют на повторы и пропуск. Неуспешный батч в примере повторяется, последующие записи этого шарда ждут. Сбой в одном шарде сам по себе не останавливает другие шарды. При включённом частичном отчёте чекпойнт ставится на наименьший номер неудачной записи, поэтому более поздняя уже обработанная запись может прийти снова. Например, у Kinesis при ошибке на 33 в батче 31–35 и включённом частичном ответе без деления повтор начинается с 33 и захватывает 34 и 35.

Все три обработчика должны выдерживать дубли. S3-обработчик не должен записывать выход под префикс, который подписан на его же уведомление. [S3](https://docs.aws.amazon.com/lambda/latest/dg/with-s3.html), [DynamoDB Streams](https://docs.aws.amazon.com/lambda/latest/dg/with-ddb.html), [Kinesis](https://docs.aws.amazon.com/lambda/latest/dg/with-kinesis.html), [частичный отчёт потока](https://docs.aws.amazon.com/lambda/latest/dg/services-kinesis-batchfailurereporting.html).

## Q16. (!) Как использовать SQS в качестве триггера?

```text
Standard SQS, Lambda event source mapping, ReportBatchItemFailures включён. Батч содержит m1, m2, m3. Эффекты для m1 и m3 зафиксированы. Для m2 обработчик поймал ошибку и штатно вернул единственный itemIdentifier=m2. Visibility timeout ещё действует, удаление доступно, redrive policy пока не переводит сообщение в DLQ.
```

Lambda опрашивает очередь через **event source mapping** и вызывает функцию с батчем. При штатном частичном ответе из примера сервис удаляет `m1` и `m3`. Для `m2` после окна невидимости возможна повторная доставка. Если обработчик завершится исключением или таймаутом без корректного частичного ответа, весь батч считается неуспешным. Доставка допускает дубли, поэтому проверь идемпотентность и для ранее успешного сообщения.

```python
def handler(event, context):
    return handle_standard_batch(event, process_message)

def handle_standard_batch(event, process):
    failures = []
    for record in event["Records"]:
        try:
            process(record["body"])
        except Exception:
            failures.append({"itemIdentifier": record["messageId"]})
    return {"batchItemFailures": failures}
```

`process_message` здесь прикладная функция. В тесте можно подставить обработчик, который падает только для тела `m2`, и проверить ответ без AWS. Для FIFO после первого сбоя завершай обработку и включай в ответ сбойные и необработанные сообщения, чтобы сохранить порядок. Для Standard ответ `{"batchItemFailures":[]}` или `null` означает успех всего батча. Ответ `{"batchItemFailures":[{"itemIdentifier":""}]}` некорректен, поэтому весь батч считается неуспешным.

У Standard предел `BatchSize` равен 10 000. У FIFO обычный ESM допускает до 10 сообщений, а ESM с provisioned mode с 20 ноября 2026 года допускает до 10 000, по 10 максимум из каждой группы. Например, из двух групп в один батч попадёт не более 20 сообщений даже при `BatchSize=100`. При `BatchSize > 10` задай `MaximumBatchingWindowInSeconds` не меньше 1. Событие вместе с метаданными должно уложиться в 6 MB синхронного вызова. [Пределы ESM](https://docs.aws.amazon.com/lambda/latest/dg/services-sqs-parameters.html), [группы FIFO](https://docs.aws.amazon.com/lambda/latest/dg/with-sqs.html).

 AWS рекомендует visibility timeout не меньше шести таймаутов функции плюс окно батча, если оно задано. Порядок передачи в DLQ задаёт redrive policy **исходной SQS**. [Настройка SQS](https://docs.aws.amazon.com/lambda/latest/dg/services-sqs-configure.html), [частичные батчи](https://docs.aws.amazon.com/lambda/latest/dg/services-sqs-errorhandling.html).

## Q17. Что такое EventBridge и зачем он нужен?

```text
S3 отправляет Object Created в шину EventBridge по умолчанию. Нужны два независимо настраиваемых получателя для PDF в uploads/: Lambda для индексации и SNS для уведомлений. Архив уже содержит события нужного интервала. После исправления индексатора допустимо повторить доставку обоим получателям.
```

**EventBridge** сопоставляет события с правилами и отправляет подходящие события целевым ресурсам. В примере включи отправку событий бакета в EventBridge, добавь фильтр и две цели правила с нужными разрешениями. Архив захватывает настроенные события. Replay возвращает выбранный временной диапазон на шину и может привести к повторной обработке, поэтому получатели должны выдерживать дубли. Исходный порядок не гарантирован. Если уведомлять повторно нельзя, заранее раздели цели на два правила с одинаковым фильтром. В `StartReplay` укажи в `Destination.FilterArns` только ARN правила индексатора. Фильтр выбирает [правила](https://docs.aws.amazon.com/eventbridge/latest/APIReference/API_ReplayDestination.html), выбрать одну цель общего правила так нельзя.

```json
{
  "source": ["aws.s3"],
  "detail-type": ["Object Created"],
  "detail": {
    "bucket": {"name": ["demo-docs"]},
    "object": {"key": [{"wildcard": "uploads/*.pdf"}]}
  }
}
```

Политика повтора и DLQ цели EventBridge относятся к доставке **до принятия** вызова целевым сервисом. Если Lambda приняла асинхронный вызов и её обработчик позже упал, действует политика асинхронного вызова Lambda. Для простой связи можно использовать прямые уведомления S3. EventBridge даёт общий механизм фильтров, fan-out, архивов и маршрутов между аккаунтами при подходящей конфигурации. [Политика доставки EventBridge](https://docs.aws.amazon.com/eventbridge/latest/userguide/eb-rule-retry-policy.html), [архив и replay](https://docs.aws.amazon.com/eventbridge/latest/userguide/eb-archive.html).

## Q18. Зачем нужны Step Functions для оркестрации?

```text
Заказ проходит проверку, обработку и уведомление. При временном сбое шаг Process завершается с ошибкой TransientOrderError. При постоянном отказе он завершается с InvalidOrder. Нужно повторять этот шаг по заданной политике и сохранять историю выполнения. Цикл с ожиданиями может занять 40 минут. Повтор записи результата по тому же orderId должен быть безопасен.
```

**Step Functions** хранит переходы и состояние workflow отдельно от обработчиков. Для сценария подходит **Standard**: состояние выполнения долговечно, срок workflow до года, доступны обработка ошибок и выборочные повторы. `Retry` задаётся у нужного шага. `Catch` может вести в отдельную ветку, в том числе к явно описанной компенсации.

```json
{
  "StartAt": "Validate",
  "States": {
    "Validate": {
      "Type": "Task",
      "Resource": "arn:aws:lambda:us-east-1:111122223333:function:validate",
      "ResultPath": null,
      "Next": "Process"
    },
    "Process": {
      "Type": "Task",
      "Resource": "arn:aws:lambda:us-east-1:111122223333:function:process",
      "Retry": [{
        "ErrorEquals": ["TransientOrderError"],
        "IntervalSeconds": 2,
        "BackoffRate": 2,
        "MaxAttempts": 2
      }],
      "ResultPath": null,
      "Next": "Notify"
    },
    "Notify": {
      "Type": "Task",
      "Resource": "arn:aws:lambda:us-east-1:111122223333:function:notify",
      "End": true
    }
  }
}
```

ARN условные. По контракту обработчик выбрасывает исключение, которое Step Functions получает с именем `TransientOrderError`. Повтор возможен через 2 секунды, затем ещё через 4. При `InvalidOrder` выполнение сразу завершается ошибкой без уведомления. Если вернуть объект ошибки как обычный успешный результат, переход пойдёт к `Notify`. Для разбора такого результата нужно сохранить его и добавить `Choice`. Широкий шаблон `States.TaskFailed` захватил бы также постоянный отказ, но исключил бы `States.Timeout`. При одном временном сбое и успешном повторе поток будет `Validate → Process → Process → Notify`. `ResultPath: null` сохраняет исходный ввод для следующего шага. После исчерпания повторов без `Catch` workflow завершится ошибкой. Exactly-once у Standard описывает выполнение workflow, а явные повторы Task могут повторить внешний эффект. **Express** ограничен пятью минутами: асинхронный режим имеет семантику at-least-once, синхронный at-most-once. [Выбор типа workflow](https://docs.aws.amazon.com/step-functions/latest/dg/choosing-workflow-type.html), [обработка ошибок](https://docs.aws.amazon.com/step-functions/latest/dg/concepts-error-handling.html).

## Q19. (!) Что такое concurrent executions?

```text
Обычная on-demand функция без Lambda Managed Instances. На участке устойчивого потока стартуют 100 синхронных вызовов в секунду, среднее время исполнения 50 мс. Отказов и очереди в измерении нет. Нужно оценить среднюю занятую concurrency и понять, достаточно ли оценки для пиков.
```

**Concurrency** показывает число вызовов, которые исполняются одновременно. При устойчивом потоке среднюю оценивают как частоту стартов, умноженную на среднюю длительность в секундах. Здесь `100 × 0,05 = 5`. Короткий всплеск может потребовать больше, поэтому проверь `Maximum` метрики `ConcurrentExecutions`. Минутный график не восстановит профиль всплеска, например 20 стартов за 50 мс. Для 100 синхронных запросов в секунду при лимите 10 RPS на среду нужно учитывать минимум 10 единиц ёмкости даже при средней занятости 5. [Квоты запросов](https://docs.aws.amazon.com/lambda/latest/dg/gettingstarted-limits.html).

Функции по умолчанию делят региональный пул аккаунта. 1000 является типовым значением, у нового аккаунта может быть меньше. Кроме выделенной квоты есть скорость роста и ограничения синхронного RPS. Даже при низкой средней concurrency короткие вызовы могут достичь лимита по запросам. [Масштабирование Lambda](https://docs.aws.amazon.com/lambda/latest/dg/lambda-concurrency.html).

## Q20. Чем reserved concurrency отличается от provisioned?

```text
Функция обрабатывает API через алиас prod. Требуется не более 100 одновременных вызовов всей функции из-за ограничения базы, а первые 10 рабочих сред prod нужно подготовить заранее. Другие версии также могут вызываться, региональная квота допускает обе настройки.
```

**Reserved concurrency** выделяет функции долю регионального пула и задаёт верхнюю границу для всех её версий и алиасов. Сам резерв бесплатен и не создаёт тёплые среды. **Provisioned Concurrency** заранее инициализирует среды конкретной версии или алиаса и тарифицируется даже в простое.

После установки резерва `100` и provisioned `10` для `prod` общий потолок остаётся 100. Эти десять входят в резерв. Вызов через другой qualifier не пользуется средами `prod`. При распределении резерва учти долю пула, которую AWS сохраняет для функций без reserved concurrency. [Настройка reserved concurrency](https://docs.aws.amazon.com/lambda/latest/dg/configuration-concurrency.html), [PC для версий и алиасов](https://docs.aws.amazon.com/lambda/latest/dg/provisioned-concurrency.html).

## Q21. (!) Что происходит при превышении лимита concurrency?

```text
Один и тот же предел concurrency уже занят. Сравни четыре независимых случая: прямой Invoke с RequestResponse, прямой Invoke с Event с уже полученным 202 и настройками повтора по умолчанию, Standard SQS через ESM без достижения порога redrive, Kinesis через ESM с ParallelizationFactor=1 и записью, которая ещё доступна в потоке и моложе MaximumRecordAgeInSeconds. Lambda встретила throttling до запуска handler.
```

Поведение определяется тем, кто принял событие до отказа и кто отвечает за следующую попытку.

| Путь вызова | Результат при исчерпанной concurrency |
|---|---|
| Прямой синхронный `Invoke` | API отвечает `TooManyRequestsException` / HTTP 429. Дальнейшая попытка зависит от вызывающей стороны и политики SDK. |
| Уже принятый асинхронный `Invoke` | Внутренняя очередь Lambda удерживает событие и повторяет при throttling с backoff, по умолчанию до шести часов. `202` подтверждает приём, а не результат handler. |
| SQS через ESM | Успешного подтверждения обработки нет. После visibility timeout сообщение может быть получено снова, пока позволяют срок хранения и политика исходной очереди. |
| Kinesis через ESM | ESM повторяет попытку вызова, следующий батч шарда ждёт. Если до успеха истечёт срок хранения или будет превышен максимальный возраст записи, ESM пропустит её и продолжит чтение. |

До запуска обработчика throttling не расходует `MaximumRetryAttempts`. После запуска при ошибке функции действует и этот предел. [Ошибки Kinesis ESM](https://docs.aws.amazon.com/lambda/latest/dg/kinesis-on-failure-destination.html).

Обычная ошибка handler в принятом async-вызове имеет другой режим: по умолчанию до двух дополнительных попыток. Для истёкших или исчерпавших попытки событий настрой обработку отказов. DLQ и on-failure destination требуют разрешений и контроля доставки. Для API Gateway код ответа клиенту определяется шлюзом: в штатном отображении отказ Lambda API даёт 500, ошибка выполнявшейся функции или неверный proxy-ответ даёт 502. Здесь `429` относится именно к прямому `Invoke`, независимо от 429 самого шлюза. [Invoke API](https://docs.aws.amazon.com/lambda/latest/api/API_Invoke.html), [асинхронные повторы](https://docs.aws.amazon.com/lambda/latest/dg/invocation-async-error-handling.html), [ошибки API Gateway](https://docs.aws.amazon.com/lambda/latest/dg/services-apigateway-errors.html).

## Q22. (!) Какие лимиты у Lambda?

```text
On-demand Lambda Event Functions в us-east-1. Один клиент передаёт JSON размером 2 MB через прямой Invoke с Event, второй отправляет те же 2 MB через RequestResponse. Это размер всего запроса, ответ меньше 6 MB. IAM и квоты нагрузки позволяют вызовы, потоковый ответ не используется.
```

Два вызова отличаются ограничением входного payload. `RequestResponse` укладывается в 6 MB, а `Event` превышает 1 MB и не принимается. Для крупного объекта передавай идентификатор или ключ S3, а права на чтение выдавай отдельно.

| Параметр | Граница для описанного режима |
|---|---|
| Память | 128–10 240 MB |
| Timeout одного вызова | 1800 секунд, с 19 ноября 2026 года в коммерческих регионах |
| ZIP | 250 MB распакованным вместе со слоями и custom runtime |
| Image | 10 GB распакованным вместе со слоями образа |
| `/tmp` | 512–10 240 MB |
| Переменные окружения и Lambda Layers | 4 KB суммарно и до 5 слоёв |
| Concurrency аккаунта в регионе | Типовая квота 1000, проверяй свою через Service Quotas |
| Прямой синхронный вызов | 6 MB запрос и 6 MB обычный ответ, у поддерживаемого streaming-ответа отдельный предел 200 MB |
| Прямой асинхронный вызов | Запрос до 1 MB |

У вызывающих сервисов собственные ограничения. Для ESM Amazon MQ и Amazon DocumentDB действует предел 840 секунд. То же ограничение сохраняется у Kafka ESM, созданных до 19 ноября 2026 года и работающих без provisioned mode. 1 MB заменил старые 256 KB для async-вызова. [Квоты](https://docs.aws.amazon.com/lambda/latest/dg/gettingstarted-limits.html), [анонс 30 минут](https://aws.amazon.com/blogs/compute/announcing-30-minute-timeout-for-on-demand-aws-lambda-event-functions/), [переход на 1 MB](https://aws.amazon.com/blogs/compute/more-room-to-build-serverless-services-now-support-payloads-up-to-1-mb/).

<a id="q23-как-обойти-лимит-timeout-в-15-минут"></a>

## Q23. Что делать, если задача не помещается в один вызов Lambda?

```text
У текущей on-demand Event Function timeout настроен на 15 минут. В us-east-1 задача требует 70 минут непрерывной работы одного процесса, контрольных точек в алгоритме нет. Переход на Lambda Managed Instances исключён. Клиент может получить ID задачи и забрать результат позже.
```

Подними timeout только для задач, которые укладываются в максимальный срок одного вызова. С 19 ноября 2026 года прежний потолок 15 минут для обычных on-demand Event Functions вырос до 30 минут в коммерческих регионах. Для асинхронных вызовов и ESM на Managed Instances доступно до 90 минут, но этот режим исключён условием. В примере и новый предел меньше требуемых 70 минут. Выполняй неделимую задачу в AWS Batch или ECS/Fargate, а Lambda может проверить вход, запустить задачу и вернуть её ID. Учитывай отдельные ограничения платформы, маршрута вызова и сетевого клиента.

Если вычисление допускает разбиение, сохраняй прогресс во внешнем хранилище и запускай независимые короткие шаги через Step Functions Standard. У Lambda durable functions также есть checkpoints и отдельный общий срок для асинхронного исполнения до года. Каждый отдельный вызов проверяется по своему timeout. [Обновление функции и durable execution](https://aws.amazon.com/blogs/compute/announcing-30-minute-timeout-for-on-demand-aws-lambda-event-functions/).

## Q24. (!) Как и зачем запускать Lambda в VPC?

```text
Lambda должна открывать соединения к частной RDS на TCP 5432 и к публичному IPv4 HTTPS API. Для исходящего интернета используются приватные подсети с маршрутом по умолчанию к NAT Gateway, который размещён в публичной подсети с маршрутом к Internet Gateway. RDS не имеет публичного адреса.
```

Подключи функцию к VPC через `VpcConfig`. Выбери частные подсети с нужными маршрутами и security group функции. Security group базы разрешает вход на TCP 5432 от security group Lambda. Lambda использует управляемые **Hyperplane ENI** в выбранном сетевом контексте для доступа к ресурсам VPC.

```yaml
VpcConfig:
  SubnetIds: [subnet-0a123456789abcdef, subnet-0b123456789abcdef]
  SecurityGroupIds: [sg-0a123456789abcdef]
```

Это фрагмент свойства функции с учебными ID. Для публичного IPv4 вызов идёт по частному маршруту через NAT. Выбор публичной подсети для Lambda сам по себе не выдаст среде публичный IP. Для поддерживаемых AWS API может хватить VPC endpoint, для dual-stack есть отдельный вариант IPv6-маршрута. Execution role и конфигурация ENI требуют штатных разрешений AWS, доступ к БД проверяется отдельно. [Lambda в VPC](https://docs.aws.amazon.com/lambda/latest/dg/configuration-vpc.html).

## Q25. Был ли cold start в VPC проблемой и актуально ли это сейчас?

```text
Сравни прежнюю VPC-реализацию до внедрения Hyperplane в 2019 году и текущую. У двух современных функций совпадает комбинация подсети и security groups, подходящий ENI уже готов. Одна функция масштабируется после всплеска, другая впервые вызывается после 14 дней простоя и перешла в Inactive.
```

В прежней реализации подключение к VPC зависело от выделения и настройки сетевого интерфейса при создании окружения. Это добавляло задержку старта. После перехода на **Hyperplane ENI** интерфейс можно переиспользовать для окружений и функций с одинаковой комбинацией подсети и security groups. Для всплеска в примере сетевой интерфейс уже существует. Подготовка runtime и приложения по-прежнему может увеличить задержку.

При создании новой сетевой конфигурации ENI может готовиться несколько минут и новая функция остаётся в `Pending`. После 14 дней простоя AWS может забрать неиспользуемые интерфейсы. Для приведённого `Inactive` первый вызов завершится ошибкой, пока функция возвращается через `Pending` к `Active`. Это отдельный случай от обычного cold start. Измеряй реальную задержку, универсальной прибавки в миллисекундах нет. [Изменение 2019 года](https://aws.amazon.com/blogs/compute/announcing-improved-vpc-networking-for-aws-lambda-functions/), [жизненный цикл Hyperplane ENI](https://docs.aws.amazon.com/lambda/latest/dg/configuration-vpc.html).

## Q26. (!) Чем отличаются SAM, CDK и Serverless Framework?

```text
Три команды развёртывают одну Python 3.13 Lambda в AWS. Первая хочет шаблон YAML с AWS serverless-ресурсом. Вторая создаёт повторяемые стеки из Python-кода и проверяет сгенерированный шаблон CloudFormation. Третья уже ведёт serverless.yml на Serverless Framework v4.
```

**AWS SAM** расширяет CloudFormation специальными ресурсами. Например, файл `template.yaml` описывает функцию, а SAM CLI собирает артефакт и развёртывает стек.

```yaml
AWSTemplateFormatVersion: '2010-09-09'
Transform: AWS::Serverless-2016-10-31
Resources:
  HelloFunction:
    Type: AWS::Serverless::Function
    Properties:
      CodeUri: src/
      Handler: app.handler
      Runtime: python3.13
      Events:
        Api:
          Type: HttpApi
          Properties:
            Path: /hello
            Method: GET
```

Шаблон предполагает `src/app.py` с совместимым proxy-обработчиком. Для сборки используется `sam build`, для управляемого развёртывания `sam deploy --guided`. В этом примере создаётся маршрут `GET /hello` к Lambda.

**AWS CDK v2** описывает инфраструктуру через constructs. Внутри Stack можно объявить `lambda_.Function` с `Runtime.PYTHON_3_13`, `handler="app.handler"` и `Code.from_asset("src/")`, затем проверить выход `cdk synth`. Маршрут задаётся отдельным construct.

**Serverless Framework v4** описывает функции и события в `serverless.yml`: `provider.name: aws`, `provider.runtime: python3.13`, для маршрута событие `httpApi: 'GET /hello'`. AWS является поддерживаемым провайдером v4. За переносимость ресурсов между облаками отвечают отдельные определения, а у Terraform для этого есть провайдеры и своя модель состояния. [SAM](https://docs.aws.amazon.com/serverless-application-model/latest/developerguide/sam-specification-template-anatomy.html), [CDK v2](https://docs.aws.amazon.com/cdk/v2/guide/configure-synth.html), [Serverless Framework v4](https://www.serverless.com/framework/docs/providers/aws).

## Q27. Как работают versions, aliases и traffic shifting в Lambda?

```text
Все клиенты вызывают Lambda по алиасу prod. Опубликованы версии 2 и 3 той же функции с одной execution role и одинаковой конфигурацией DLQ. Сейчас prod обслуживает версию 2. Нужно направить около 10% всех вызовов через prod за период эксперимента на версию 3, затем при росте ошибок вернуть весь поток на версию 2. Частоту ошибок считай отдельно для каждой версии среди всех её вызовов через prod за тот же интервал. При отсутствии вызовов наблюдений нет.
```

Опубликованная **версия** фиксирует код и большинство настроек, включая память и слои. Триггеры, destinations, настройки асинхронных вызовов и Provisioned Concurrency управляются отдельно. В режиме Auto AWS может обновлять runtime опубликованной версии. Возврат алиаса не откатывает эти изменения. [Версии Lambda](https://docs.aws.amazon.com/lambda/latest/dg/configuration-versions.html). `$LATEST` остаётся изменяемым. **Алиас** даёт стабильный qualifier для клиентов и может распределять вызовы между двумя опубликованными версиями с совместимыми role и DLQ.

```bash
aws lambda update-alias --function-name my-fn --name prod \
  --function-version 2 --routing-config '{"AdditionalVersionWeights":{"3":0.1}}'
```

В примере основной остаётся версия 2, версия 3 получает вес 0,1. Распределение вероятностное, на десяти вызовах ровно один новый не гарантирован. Для каждой версии дели число вызовов с ошибкой на все её вызовы через prod за тот же интервал. При отсутствии вызовов данных о частоте ошибок нет. Ошибки и задержку оценивай с измерением `ExecutedVersion`. Для отката оставь версию 2 основной и очисти веса через `--routing-config '{"AdditionalVersionWeights":{}}'`. Вызовы напрямую по версии или через другой алиас под эту настройку не попадают. [Weighted alias](https://docs.aws.amazon.com/lambda/latest/dg/configuring-alias-routing.html).

## Q28. (!) Как наблюдать за Lambda через CloudWatch Logs и X-Ray?

```text
У Python-функции растёт клиентский p99 времени от отправки запроса до ответа за пятиминутные интервалы. Роль разрешает только запись логов в стандартную группу. Трассировка и Lambda Insights пока не настроены. Можно добавить расширения и права. Нужно связать логи одной попытки, измерить длительность одного синхронного HTTP-запроса относительно времени обработчика в той же трассе и проверить память окружения. Для расчёта после настройки дана одна учебная трасса с интервалами от начала вызова в мс. Обработчик [0, 600], HTTP [80, 500].
```

CloudWatch Logs собирает платформенные записи и вывод приложения при наличии разрешений на запись. Типовая группа называется `/aws/lambda/<function-name>`. Для сопоставления используй `aws_request_id`, а для связи попыток одного задания добавь безопасный бизнес-идентификатор. По умолчанию новая группа без политики хранит записи бессрочно. Задай срок хранения и исключи чувствительные данные из логов.

Включи **Active tracing** и разреши экспорт в X-Ray (`xray:PutTraceSegments` и `xray:PutTelemetryRecords`). Для прикладных span подключи OpenTelemetry, инструментируй HTTP-клиент и настрой экспорт через совместимый коллектор в X-Ray с передачей контекста трассы. Частоту встроенной выборки X-Ray в Lambda изменить нельзя. Настройка выборки в прикладном SDK действует на его собственные span. Для **Lambda Insights** добавь совместимое расширение и права из политики `CloudWatchLambdaInsightsExecutionRolePolicy`. [Настройка Insights](https://docs.aws.amazon.com/AmazonCloudWatch/latest/monitoring/Lambda-Insights-Getting-Started.html).

В учебном логе `request_id=r7 trace_id=t9`. В трассе `t9` обработчик выполнялся с 0 до 600 мс, дочерний HTTP-запрос с 80 до 500 мс. В этой попытке запрос занял `(500 − 80) / 600 = 70%` времени обработчика. Если трасса не попала в выборку или длительность обработчика равна нулю, долю вычислить нельзя. Один пример не объясняет p99 всех запросов. Клиент видит ещё и сетевые задержки, а [метрика Duration](https://docs.aws.amazon.com/lambda/latest/dg/monitoring-metrics-types.html) исключает холодный старт.

```python
from aws_lambda_powertools import Logger, Metrics
from aws_lambda_powertools.metrics import MetricUnit

logger = Logger()
metrics = Metrics(namespace="Orders", service="validate")

@logger.inject_lambda_context
@metrics.log_metrics
def handler(event, context):
    logger.info("Order event received")
    metrics.add_metric(name="Received", unit=MetricUnit.Count, value=1)
    return {"received": True}
```

Пример добавляет структурированный лог и метрику `Received`. Трассировка настраивается отдельно. SDK и daemon X-Ray находятся в режиме поддержки с февраля 2026 года. Для нового прикладного инструментирования AWS рекомендует OpenTelemetry. [Логи Lambda](https://docs.aws.amazon.com/lambda/latest/dg/monitoring-cloudwatchlogs.html), [X-Ray для Lambda](https://docs.aws.amazon.com/lambda/latest/dg/services-xray.html), [поддержка SDK и daemon](https://docs.aws.amazon.com/xray/latest/devguide/xray-services-lambda.html).

## Q29. Из чего складывается стоимость Lambda?

```text
За месяц выполнен 1 млн прямых синхронных on-demand вызовов x86 в us-east-1. Память 512 MB, оплачиваемая длительность ровно 100 мс на вызов. Учебные ставки $0,20 за миллион запросов и $0,0000166667 за GB·с. /tmp 512 MB, нет PC и SnapStart. Free Tier, скидки, логи и передача данных исключены.
```

Базовый расчёт суммирует плату за запросы и вычислительную длительность. Получаем `1 000 000 × 0,1 × 0,5 = 50 000 GB·с`, то есть около `$0,83` за вычисления и около `$1,03` всего в условиях примера. Для оценки бери `Billed Duration`, в который может входить инициализация, вместо одной длительности handler.

В полной смете учитывай скидки и тарификацию по региону и архитектуре, временное хранилище сверх 512 MB, выделенную ёмкость PC, применимые ставки SnapStart, логи, трассировку, NAT, API Gateway и передачу данных. При сравнении памяти и ARM измеряй оплачиваемую длительность. Сам интерфейс ENI не следует автоматически считать отдельной платой Lambda. [AWS Lambda Pricing](https://aws.amazon.com/lambda/pricing/), [оплата Init](https://aws.amazon.com/blogs/compute/aws-lambda-standardizes-billing-for-init-phase/).

## Q30. (!) Когда стоит использовать Lambda, а когда нет?

```text
Две нагрузки в одном регионе. Первая: редкие вебхуки со всплесками, handler выполняет короткие независимые операции, состояние внешнее. Вторая: непрерывная двухчасовая обработка одной задачи одним процессом, без точки возобновления. Сравни выбор вычислительной платформы. Для оценки постоянного API известны длительность и цена альтернативы, заданного порога RPS нет.
```

Первую нагрузку удобно обрабатывать Lambda: короткие вызовы, масштабирование по входному потоку и внешнее состояние. Для двухчасового непрерывного процесса в этом сценарии лучше ECS/Fargate или AWS Batch. Если работу можно разбить и сохранять состояние, рассмотрение Lambda для отдельных шагов снова имеет смысл.

Lambda также подходит для задач по расписанию, обработки очередей и потоков, преобразования данных и интеграций. Длинное WebSocket-соединение держит API Gateway WebSocket или сервер за подходящим балансировщиком, а Lambda может обрабатывать события маршрутов. Для модели ML сравни память, размер пакета, время инициализации и требования к ускорителям. Для постоянного потока посчитай стоимость за тот же объём работы с нужным SLO и отказоустойчивостью: универсальной точки безубыточности в запросах на день нет. [Модель продукта](https://docs.aws.amazon.com/lambda/latest/dg/lambda-functions-chapter.html), [тарификация](https://aws.amazon.com/lambda/pricing/).

## Q31. Какие best practices для Lambda?

```text
Обработчик читает события Standard SQS через обычный ESM. Одновременно работают до 30 сред, пул каждой допускает два подключения. Сведения о заказе должны пережить смену окружения. Повтор того же orderId возможен. Один SDK-клиент используется всеми вызовами в одном окружении, а объём подключений к базе ограничен. Выкатывать и откатывать код нужно без смены адреса вызова.
```

Делай обработчик небольшим и отделяй прикладную операцию от транспорта. SDK-клиенты и подходящие пулы можно создавать вне handler и использовать повторно. Проверяй устаревшие соединения и учитывай общий размер пула по всем окружениям. Для БД с малым пределом подключений подбери предел concurrency и при необходимости прокси для соединений.

Тридцать активных сред могут занять до 60 подключений своих пулов. Прогретые простаивающие среды тоже могут держать сокеты. Сверяй `DatabaseConnections` RDS и число сеансов по `pg_stat_activity` с пределом БД и резервом для других клиентов. Для обычных SQS ESM ограничивай `MaximumConcurrency` каждого источника. Если задана reserved concurrency, сумма этих пределов должна укладываться в резерв с запасом для остальных вызовов. В provisioned mode регулируй `MaximumPollers`, совместить этот режим с `MaximumConcurrency` нельзя. [Масштабирование SQS](https://docs.aws.amazon.com/lambda/latest/dg/services-sqs-scaling.html).

`/tmp` позволяет кэшировать данные внутри одной среды. При смене среды кэш может быть пуст, поэтому заказ и ключ идемпотентности храни долговечно. Настрой обработку неуспеха у источника: SQS redrive, обработку ошибок ESM для потока или async destination для асинхронного Invoke. В этом примере SQS-источник настраивается отдельно от функции.

Пакуй общие зависимости слоями для ZIP, если их версии удобно поддерживать отдельно. Для релиза используй опубликованные версии и алиас, переводи привязанный ESM на согласованную цель и проверяй, какой qualifier он вызывает. Измеряй память и время, задавай срок хранения логов и добавляй метрики, по которым можно увидеть повторы и задержку. [Практики AWS Lambda](https://docs.aws.amazon.com/lambda/latest/dg/best-practices.html).

## Q32. (!) Какие частые ошибки при работе с Lambda?

```text
Standard SQS, PostgreSQL Read Committed, чтение и запись на primary. Для каждого orderId нужен один неизменяемый результат. Строки не удаляют. Сейчас orderId обязателен, но может повторяться. Проверь два независимых случая для orderId=83.
1. Первый обработчик записал результат и выполнил commit, но завершился по timeout до ответа ESM. Пришёл повтор.
2. Таблица пуста. Два получателя одного заказа одновременно прочитали её обычным SELECT без блокировки. Оба могут начать INSERT до первого commit.
Решение должно работать в обоих случаях, в том числе при откате первой конкурентной вставки.
```

После потерянного подтверждения обычный `SELECT` увидит строку. При конкурентной доставке обе проверки могут увидеть пустой результат. Без ограничения уникальности обе вставки тогда пройдут. Перед миграцией останови записи, найди группы через `GROUP BY order_id HAVING count(*) > 1`, сравни результаты с журналом операций и сохрани по одному подтверждённому результату. Разногласия разбери до включения `UNIQUE (order_id)`.

Для таблицы `results` с обязательным уникальным `order_id` выполни в транзакции две отдельные команды на primary. В примере ожидается результат `ok`.

```sql
INSERT INTO results (order_id, outcome) VALUES (83, 'ok')
ON CONFLICT (order_id) DO NOTHING RETURNING outcome;

SELECT outcome FROM results WHERE order_id = 83;
```

Если первая транзакция ещё открыта, конкурирующая вставка ждёт её исхода. После commit победителя у второй вставки пустой `RETURNING`. В Read Committed отдельный `SELECT` получает свежий снимок и видит сохранённое значение. После rollback первой транзакции вторая может сама вставить строку. Проверь совпадение результата и подтверди обработку только после успешного commit. Расхождение требует разбора. Отдельный маркер записывай в транзакции с результатом. При ошибке сериализации повторяй транзакцию целиком. [Изоляция PostgreSQL](https://www.postgresql.org/docs/current/transaction-iso.html).

Проверь оба сценария на пустой таблице по отдельности. После потери ответа и повторной доставки должна остаться одна строка `(83, ok)`. При двух конкурентных попытках с одинаковыми данными ровно одна вставка фиксируется, итоговая строка та же. Для неуспешных сообщений настрой redrive policy и следи за возрастом очереди.

Другие частые проблемы: превышение timeout интеграции во время Init, нехватка concurrency и подключений, секреты в коде или выводе, неверная маршрутизация VPC, отсутствие алерта на отказы доставки, дорогие логи и память, подобранная без замеров. Симптомы нужно связывать с источником вызова. Например, потеря ответа прямого sync-клиента и повтор доставки Standard SQS требуют договорённости об идемпотентности на разных границах. [Обработка SQS](https://docs.aws.amazon.com/lambda/latest/dg/with-sqs.html), [рекомендации AWS](https://docs.aws.amazon.com/lambda/latest/dg/best-practices.html).

## See also

- [AWS](aws-interview.md). общие основы
- [Serverless](serverless-interview.md). концепции
- [GCP](gcp-interview.md). Cloud Functions сравнение
- [Azure](azure-interview.md). Functions сравнение
- [Cloud-native Patterns](cloud-native-patterns-interview.md). patterns
- [Микросервисы](../architecture/microservices-interview.md). Lambda как microservice
- [Event-driven](../architecture/event-driven-patterns-interview.md). Lambda triggers
- [API Gateway](../architecture/api-gateway-interview.md). front для Lambda
- [Saga Pattern](../architecture/saga-pattern-interview.md). Step Functions
- [Caching](../architecture/caching-strategies-interview.md). для Lambda
- [Observability](../monitoring/observability-interview.md). Powertools, X-Ray
- [Application Security](../security/application-security-interview.md). IAM roles
- [JVM](../jvm/jvm-interview.md). для Java на Lambda

- [Azure](azure-interview.md)
- [Cloud-native Patterns](cloud-native-patterns-interview.md)
- [GCP (Google Cloud Platform)](gcp-interview.md)
- [Serverless](serverless-interview.md)
- [AI Agents](../ai-ml/ai-agents-interview.md)
- [CRaC](../jvm/crac-interview.md). checkpoint/restore JVM для мгновенного старта (снимок прогретого процесса).
