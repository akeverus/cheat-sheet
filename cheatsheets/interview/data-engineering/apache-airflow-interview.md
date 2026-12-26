---
title: "Вопросы на собеседовании: Apache Airflow"
description: "Apache Airflow: workflow orchestration, DAG, операторы, executors (Sequential, Local, Celery, Kubernetes), XCom, sensors, hooks, scheduling, deployment в production"
tags:
  - interview
  - data-engineering
  - apache-airflow-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Apache Airflow"
  - "Apache Airflow interview"
  - "Airflow interview"
prerequisites: []
next: []
updated: "2026-05-14"
---
# Вопросы на собеседовании: `Apache Airflow`

`Apache Airflow` оркестрирует workflow в data engineering. Создан в **Airbnb** (2014), Apache top-level с 2019. Workflow описываются как **DAG на Python**. Применяется для ETL, ML-пайплайнов и регулярных задач. Альтернативы: Prefect, Dagster, Argo Workflows, Luigi.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Apache Airflow Documentation](https://airflow.apache.org/docs/)
- [Astronomer Airflow Guides](https://www.astronomer.io/guides/)
- [Airflow vs Prefect vs Dagster](https://www.prefect.io/blog/airflow-vs-prefect-vs-dagster)
- [Best Practices for Apache Airflow](https://airflow.apache.org/docs/apache-airflow/stable/best-practices.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое Apache Airflow?](#q1--что-такое-apache-airflow)
- [Q2. (!) Что такое DAG?](#q2--что-такое-dag)
- [Q3. Архитектура Airflow — компоненты?](#q3-архитектура-airflow--компоненты)
- [Q4. Зачем metadata DB?](#q4-зачем-metadata-db)

**DAG и tasks**
- [Q5. (!) Как написать простейший DAG?](#q5--как-написать-простейший-dag)
- [Q6. (!) Что такое operator?](#q6--что-такое-operator)
- [Q7. (!) Какие операторы выбрать для shell-скрипта, SQL через Connection и запуска Spark job?](#q7--самые-частые-operators)
- [Q8. Что такое TaskFlow API (Airflow 2.0+)?](#q8-что-такое-taskflow-api-airflow-20)
- [Q9. (!) Зависимости между tasks?](#q9--зависимости-между-tasks)
- [Q10. Как генерировать задачи динамически?](#q10-как-генерировать-задачи-динамически)

**Scheduling**
- [Q11. (!) Как работает scheduling в Airflow?](#q11--как-работает-scheduling-в-airflow)
- [Q12. (!) Как работают schedule, start_date и catchup в Airflow 3.4.0 и чем заменить schedule_interval из Airflow 2.x?](#q12--что-задают-schedule_interval-start_date-и-catchup)
- [Q13. Что такое backfill?](#q13-что-такое-backfill)
- [Q14. (!) Чем execution_date отличается от logical_date?](#q14--чем-execution_date-отличается-от-logical_date)

**Executors**
- [Q15. (!) Какие executors бывают?](#q15--какие-executors-бывают)
- [Q16. Чем SequentialExecutor отличается от LocalExecutor?](#q16-чем-sequentialexecutor-отличается-от-localexecutor)
- [Q17. (!) CeleryExecutor — как работает?](#q17--celeryexecutor--как-работает)
- [Q18. (!) KubernetesExecutor — почему его рекомендуют?](#q18--kubernetesexecutor--почему-его-рекомендуют)

**Состояние и связь между tasks**
- [Q19. (!) XCom — что это?](#q19--xcom--что-это)
- [Q20. Что такое Connections и Variables?](#q20-что-такое-connections-и-variables)
- [Q21. Чем hook отличается от operator?](#q21-чем-hook-отличается-от-operator)

**Sensors**
- [Q22. (!) Что такое sensor?](#q22--что-такое-sensor)
- [Q23. Зачем reschedule mode для долгих sensor'ов?](#q23-зачем-reschedule-mode-для-долгих-sensorов)

**Production**
- [Q24. (!) Как развернуть Airflow в production?](#q24--как-развернуть-airflow-в-production)
- [Q25. (!) Сколько DAG'ов и tasks потянет Airflow?](#q25--сколько-dagов-и-tasks-потянет-airflow)
- [Q26. Какие best practices для production-DAG?](#q26-какие-best-practices-для-production-dag)

**Альтернативы и сравнения**
- [Q27. (!) Чем Airflow отличается от Prefect и Dagster?](#q27--чем-airflow-отличается-от-prefect-и-dagster)
- [Q28. Какие минусы у Airflow?](#q28-какие-минусы-у-airflow)

## Q1. (!) Что такое Apache Airflow?

`Apache Airflow` оркестрирует workflow: планирует запуски, проверяет зависимости и повторяет упавшие задачи, если для них настроены retries. Воркеры Airflow могут исполнять пользовательский код. Например, `PythonOperator` вызывает Python-функцию в процессе задачи, а оператор запуска Spark передаёт вычисление внешнему движку. Airflow следит за результатом и решает, когда можно продолжить workflow.

DAG описывают в коде и хранят под контролем версий. Основной интерфейс для Python доступен в `airflow.sdk`. В Airflow 3.4.0 экспериментальный Dag Importer также позволяет загружать определения на TypeScript, Go, Java и YAML при настройке соответствующего импортёра. [Релиз Airflow 3.4.0](https://airflow.apache.org/blog/airflow-3.4.0/)

**Где применяют:**

- **ETL/ELT-пайплайны** с извлечением, преобразованием и загрузкой данных в хранилище
- **Оркестрация data-задач** с запуском Spark или Flink jobs
- **ML-пайплайны** с обучением, оценкой и развёртыванием модели
- **Регулярные операции** вроде бэкапов, отчётов и очистки данных

**Где нужны другие механизмы:**

- **Потоковая обработка в реальном времени.** Для непрерывной обработки сообщений используют Flink или Kafka Streams. Airflow может оркестрировать запуск поточного приложения.
- **Долгоживущие интерактивные workflow.** Модель запуска задач подходит хуже, если процесс регулярно ждёт ввода пользователя.
- **Управление стадиями одной Spark job.** Внутренние стадии планирует сам Spark. Airflow управляет зависимостями между заданиями.

## Q2. (!) Что такое DAG?

**DAG (Directed Acyclic Graph)** задаёт пайплайн как граф из **tasks** с направленными рёбрами и без циклов. Один Python-файл может объявлять несколько DAG. Определение DAG может использовать функции и классы из импортируемых модулей. [Загрузка DAG](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/dags.html#loading-dags)

```mermaid
graph LR
    A[extract_users] --> B[transform_users]
    A --> C[transform_orders]
    B --> D["load_to_warehouse (all_success)"]
    C --> D
    D --> E[send_notification]
```

При `all_success` загрузка становится готовой к планированию после успеха обеих входящих задач. Если `transform_users` завершилась в 00:04, а `transform_orders` в 00:07, загрузка готова после 00:07. Фактический старт зависит от доступной ёмкости. [Trigger rules](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/dags.html#trigger-rules)

- **Directed (направленный).** Стрелка `A → B` объявляет `A` непосредственной upstream-задачей `B`. Условия допуска `B` задаёт её trigger rule. Например, при `one_success` и двух upstream-задачах `B` может стать готовой, когда вторая задача уже успешна, а `A` ещё выполняется.
- **Acyclic (без циклов)** — если бы граф зацикливался (`A → B → A`), порядок выполнения определить было бы невозможно: каждая задача ждала бы саму себя. Запрет циклов — это гарантия, что у пайплайна есть начало и конец.

**Идемпотентность внешних эффектов.** Спроектируй запись так, чтобы повторная обработка того же периода давала тот же результат без дублей. Это важно для retries и backfill. Airflow проверяет структуру графа, а повторяемость записи обеспечивает код задачи. [Рекомендации к задачам](https://airflow.apache.org/docs/apache-airflow/3.4.0/best-practices.html)

## Q3. Архитектура Airflow — компоненты?

```text
Airflow 3.4.0. После обновления файла UI показывает новый граф DAG.
Плановый run появился. Для новой задачи создан worker, но он не может
получить контекст запуска и тело задачи ещё не начало выполняться.
Какие компоненты уже отработали и какой участок проверить дальше?
```

```text
Dag bundle → DAG Processor → Metadata DB ↔ Scheduler → Executor → Workers
                            Metadata DB ↔ API Server ↔ Web UI
                                          API Server ↔ Workers (Execution API)
```

- **DAG Processor** читает определения из Dag bundle и сохраняет сериализованные определения DAG в Metadata DB.
- **Scheduler** использует эти определения и состояние запусков, чтобы создавать DAG runs и передавать готовые task instances Executor'у.
- **Executor** определяет, где и как запустить задачу. Например, LocalExecutor запускает локальные процессы, а KubernetesExecutor запускает задачи в подах.
- **Workers** исполняют задачи. В Airflow 3 воркер запрашивает контекст и отправляет состояние задачи в API Server через Execution API. Коду задачи прямое подключение к Metadata DB для этого не нужно.
- **API Server и Web UI** предоставляют доступ к состоянию DAG и операциям управления, например ручному запуску.
- **Metadata DB** хранит определения и состояние запусков, а также, при стандартной конфигурации, Connections, Variables и XCom.

Отдельные блоки на схеме обозначают роли. В односерверной установке несколько компонентов могут работать на одной машине. В описанном сбое обновление определения и планирование уже прошли. Сначала проверь ответы API Server и доступ воркера к Execution API. [Архитектура Airflow](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/overview.html)

## Q4. Зачем metadata DB?

**Metadata DB** хранит состояние, по которому Scheduler определяет, какие задачи уже выполнены и какие готовы к запуску. В Airflow 3 воркеры запрашивают контекст и передают состояние через Execution API. Его обслуживает API Server, который обращается к Metadata DB.

Что именно хранится:

- **Состояние DAG runs и task instances** — `running`, `success`, `failed`, `up_for_retry` и т.д. (главное содержимое)
- **Connections** хранят параметры подключения к БД и API. При настроенном ключе Fernet Airflow шифрует пароль и дополнительные параметры (`extra`) при сохранении записи в Metadata DB. [Fernet в Airflow 3.4.0](https://airflow.apache.org/docs/apache-airflow/3.4.0/security/secrets/fernet.html)
- **Variables** — значения конфигурации
- **XComs** — небольшие данные, передаваемые между tasks
- **Конфигурации пулов** — лимиты параллелизма для общих ресурсов
- **Логи** — обычно хранятся *отдельно* (S3/файлы), в БД только ссылки и метаданные

Для production используй поддерживаемую версию **PostgreSQL** или **MySQL**. В Airflow 3.4.0 для локальной разработки подходит **SQLite с LocalExecutor** в режиме WAL. Связка SQLite с SequentialExecutor относится к Airflow 2.x. SequentialExecutor удалён в 3.0. [Поддерживаемые базы](https://airflow.apache.org/docs/apache-airflow/3.4.0/howto/set-up-database.html) · [Удаление SequentialExecutor](https://airflow.apache.org/docs/apache-airflow/3.4.0/release_notes.html#sequentialexecutor-has-been-removed)

## Q5. (!) Как написать простейший DAG?

```python
# Airflow 3.4.0 с установленным Standard Provider.
# Как идут задачи при успехе и получит ли transform строку "data"?
from datetime import datetime, timedelta, timezone

from airflow.providers.standard.operators.bash import BashOperator
from airflow.providers.standard.operators.python import PythonOperator
from airflow.sdk import DAG


def extract_data():
    return "data"


with DAG(
    dag_id="my_etl_pipeline",
    description="Daily ETL",
    schedule="@daily",
    start_date=datetime(2025, 1, 1, tzinfo=timezone.utc),
    catchup=False,
    default_args={
        "owner": "airflow",
        "depends_on_past": False,
        "retries": 2,
        "retry_delay": timedelta(minutes=5),
    },
    tags=["etl"],
) as dag:
    extract = PythonOperator(task_id="extract", python_callable=extract_data)
    transform = BashOperator(
        task_id="transform",
        bash_command="echo transforming",
    )
    load = BashOperator(task_id="load", bash_command="echo loading")

    extract >> transform >> load
```

Разбор ключевых частей:

- **`with DAG(...) as dag`** задаёт пайплайн. Экземпляры операторов, созданные в этом контексте, входят в его граф.
- **`default_args`** задаёт общие настройки задач, в том числе владельца, число повторных попыток и задержку между ними.
- **`schedule="@daily"` и `catchup=False`** задают ежедневное расписание без автоматического запуска всей пропущенной истории. Семантика интервала зависит от timetable (Q12).
- **`extract >> transform >> load`** задаёт цепочку зависимостей. При стандартном `all_success` следующая задача ждёт успеха предыдущей. `PythonOperator` публикует возвращённую строку в XCom под ключом `return_value` при стандартном `do_xcom_push`. Bash-команда использует только объявленные ей входы. Для передачи строки можно задать `env={"EXTRACTED": "{{ ti.xcom_pull(task_ids='extract', key='return_value') }}"}` и прочитать `"$EXTRACTED"` в Bash.

Помести файл в настроенный Dag bundle, например в каталог `dags/` при стандартной конфигурации. Его разберёт DAG Processor. [Airflow 3 и Standard Provider](https://airflow.apache.org/docs/apache-airflow/3.4.0/release_notes.html#provider-refactor-standardization) · [BashOperator](https://airflow.apache.org/docs/apache-airflow-providers-standard/stable/operators/bash.html)

## Q6. (!) Что такое operator?

`Operator` — это **шаблон одной операции**: готовый класс, который описывает, *что делает* задача (выполнить bash-команду, вызвать Python-функцию, отправить письмо). Ты не пишешь логику запуска с нуля — берёшь подходящий оператор и параметризуешь его. Один экземпляр оператора = один task в DAG.

```python
# Airflow 3.4.0, Standard Provider. Три задачи одного DAG.
from airflow.providers.standard.operators.bash import BashOperator
from airflow.providers.standard.operators.empty import EmptyOperator
from airflow.providers.standard.operators.python import PythonOperator
from airflow.sdk import DAG


def report():
    return "ready"


with DAG(dag_id="operator_examples", schedule=None) as dag:
    PythonOperator(task_id="report", python_callable=report)
    BashOperator(task_id="list_files", bash_command="ls")
    EmptyOperator(task_id="marker")
```

Экземпляр **operator** в определении DAG описывает задачу. **Task instance** хранит состояние её выполнения в конкретном DAG run. У обычной задачи один task instance на run. У mapped task в одном run может быть несколько экземпляров с разными `map_index` (см. Q10).

**Три категории операторов** (по тому, что они делают):
- **Action** — выполняют действие (`BashOperator`, `PythonOperator`, `EmailOperator`)
- **Transfer** — перекладывают данные из одной системы в другую (`S3ToGCSOperator`, `MySqlToHiveOperator`)
- **Sensor** — особый вид: ждут наступления условия, прежде чем пропустить пайплайн дальше (`FileSensor`, `ExternalTaskSensor`)

## Q7. (!) Какие операторы выбрать для shell-скрипта, SQL через Connection и запуска Spark job?

<a id="q7--самые-частые-operators"></a>

```text
Airflow 3.4.0. Провайдеры установлены, подключения настроены.
Три отдельных шага запускают готовый shell-скрипт, обновляют витрину
двумя командами INSERT и UPDATE через PostgreSQL Connection с одним
commit после успеха обеих команд и отправляют приложение на кластер Spark.
Какие операторы выбрать для этих шагов?
```

| Operator | Назначение |
|----------|------------|
| `PythonOperator` | Вызвать Python функцию |
| `BashOperator` | Выполнить bash команду |
| `SQLExecuteQueryOperator` | Выполнить SQL через Connection к поддерживаемой СУБД |
| `SqlSensor` | Повторять проверку SQL-условия до готовности или таймаута |
| `KubernetesPodOperator` | Запустить под в K8s |
| `SparkSubmitOperator` | Запустить Spark job |
| `S3ToGCSOperator` | S3 → Google Cloud Storage |
| `EmailOperator` | Отправить email |
| `HttpOperator` | HTTP request |
| `BranchPythonOperator` | Условное ветвление |
| `EmptyOperator` (dummy) | Группировка/маркер |
| `TriggerDagRunOperator` | Запустить другой DAG |
| `ExternalTaskSensor` | Дождаться task в другом DAG |

В Airflow 3.4.0 `BashOperator`, `PythonOperator` и `BranchPythonOperator` поставляются в **Standard Provider**. `SQLExecuteQueryOperator` входит в **Common SQL Provider** и использует hook, выбранный по типу Connection. `SparkSubmitOperator` поставляется в **Apache Spark Provider**. Для Snowflake, BigQuery и других интеграций устанавливают нужные `apache-airflow-providers-*`. [Перенос операторов в провайдеры](https://airflow.apache.org/docs/apache-airflow/3.4.0/release_notes.html#provider-refactor-standardization)

Для шага записи в PostgreSQL передай обе команды в `sql` как список, задай `conn_id` и `autocommit=False`. Hook выполнит команды в одном подключении и вызовет commit после успешного выполнения обеих. `SqlSensor` тоже выполняет SQL через Connection. Его контракт подходит для опроса готовности, например через `SELECT EXISTS (...)`. [Common SQL Operator](https://airflow.apache.org/docs/apache-airflow-providers-common-sql/stable/operators.html) · [Реализация SqlSensor.poke](https://airflow.apache.org/docs/apache-airflow-providers-common-sql/stable/_modules/airflow/providers/common/sql/sensors/sql.html#SqlSensor.poke) · [SQLExecuteQueryOperator](https://airflow.apache.org/docs/apache-airflow-providers-postgres/stable/operators.html)

## Q8. Что такое TaskFlow API (Airflow 2.0+)?

```python
# Airflow 3.4.0. Что происходит при разборе файла и что напечатает load при запуске?
from datetime import datetime, timezone

from airflow.sdk import dag, task


@dag(
    schedule="@daily",
    start_date=datetime(2025, 1, 1, tzinfo=timezone.utc),
    catchup=False,
)
def my_pipeline():

    @task
    def extract():
        return {"users": [1, 2, 3]}

    @task
    def transform(data):
        return [u * 2 for u in data["users"]]

    @task
    def load(data):
        print(f"Loading: {data}")

    data = extract()
    transformed = transform(data)
    load(transformed)

my_pipeline()
```

**TaskFlow API** появился в Airflow 2.0. Вызов декорированной функции при построении DAG регистрирует задачу и возвращает ссылку `XComArg`. Тело функции выполняется позже, внутри task instance. В примере `load` выведет `Loading: [2, 4, 6]` после успешного выполнения двух предыдущих задач.

**Что упрощают декораторы:**
- **Композиция вызовов** позволяет записать цепочку как `transform(extract())`
- **Передача результата** идёт через XCom. Обращаться к `xcom_push` и `xcom_pull` вручную не требуется
- **Зависимость по входу** Airflow выводит из вызова `transform(data)`, где `data` ссылается на результат `extract`
- **Декоратор** создаёт оператор для функции.

TaskFlow подходит для собственной логики на Python. Готовые операторы для Kubernetes и Spark можно включать в тот же DAG. [TaskFlow в Airflow 3.4.0](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/taskflow.html)

## Q9. (!) Зависимости между tasks?

```python
# Фрагменты 1–4 относятся к независимым DAG.
# Суффиксы _a и _b обозначают разные задачи. Во фрагменте 4 функции декорированы @task.
# Какие прямые рёбра задаёт каждый фрагмент?
# 1
extract >> transform >> load

# 2
extract >> [transform_a, transform_b] >> load

# 3
transform.set_upstream(extract)
load.set_downstream(notify)

# 4
data = extract()
result = transform(data)
load(result)
```

Зависимость задаёт прямое ребро графа. Trigger rule определяет, при каких состояниях upstream-задач downstream можно планировать.

- **1.** `extract → transform` и `transform → load`. Запись `a >> b` равносильна `b << a`.
- **2.** `extract → transform_a`, `extract → transform_b`, `transform_a → load` и `transform_b → load`. Две ветки могут выполняться параллельно при наличии слотов.
- **3.** `extract → transform` и `load → notify`. Методы задают те же направленные рёбра, что и операторы. Ребро к `notify` есть только в этом фрагменте.
- **4.** `extract → transform` и `transform → load`. TaskFlow выводит зависимости из аргументов `XComArg`.

[Зависимости задач](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/dags.html#task-dependencies)

## Q10. Как генерировать задачи динамически?

```python
# Airflow 3.4.0. Два DAG. Когда определится число задач в каждом?
# Сколько экземпляров process_item выполнится после успеха get_items?
from airflow.sdk import dag, task


@task
def process_static(item):
    return item * 2


@dag(schedule=None)
def fixed_batch():
    for item in range(10):
        process_static.override(task_id=f"task_{item}")(item)


@dag(schedule=None)
def mapped_batch():
    @task
    def get_items():
        return [1, 2, 3, 4, 5]

    @task
    def process_item(item):
        return item * 2

    process_item.expand(item=get_items())


fixed_dag = fixed_batch()
mapped_dag = mapped_batch()
```

Цикл в `fixed_batch` создаёт **десять определений задач** при разборе файла. Так можно построить граф для заранее известного списка регионов.

В `mapped_batch` один mapped task разворачивается в **пять task instances** после того, как выполнится `get_items`. Dynamic Task Mapping доступен с Airflow 2.3. Он подходит, когда число элементов узнаём только во время выполнения, например из списка найденных файлов.

Если список пуст, mapped task получает состояние `skipped`. Если список, возвращённый для mapping, превышает `[core] max_map_length`, задача, которая возвращает вход, завершается ошибкой. [Dynamic Task Mapping](https://airflow.apache.org/docs/apache-airflow/3.4.0/authoring-and-scheduling/dynamic-task-mapping.html)

## Q11. (!) Как работает scheduling в Airflow?

```text
Airflow 3.4.0. Файл DAG обновился. Новое расписание ещё отсутствует
в Metadata DB. Позже оно появляется, создаётся очередной DAG run,
а задача load остаётся в ожидании, пока её предшественник extract не завершится успешно.
Используется trigger rule all_success, свободный слот есть.
Какие компоненты отвечают за эти переходы?
```

В Airflow 3 планирование опирается на сериализованный DAG:

1. **DAG Processor** разбирает файлы из Dag bundles и обновляет сериализованные определения в Metadata DB.
2. **Scheduler** читает определения и состояние запусков. Для временного расписания timetable определяет, какой запуск допустим следующим и когда он может быть создан.
3. **Scheduler** создаёт плановый DAG run, когда наступает срок, и переводит его из очереди в выполнение с учётом лимита активных запусков.
4. **Scheduler** проверяет зависимости, trigger rules, пулы и ограничения параллелизма. Готовые task instances передаёт Executor'у. Код задачи выполняет воркер.
5. **Scheduler** обновляет итоговый статус DAG run по состоянию конечных задач графа. Например, при `all_success` ошибка в `extract` может привести к `upstream_failed` у конечной `load` и к `failed` у всего запуска.

[Сериализация DAG](https://airflow.apache.org/docs/apache-airflow/stable/administration-and-deployment/dag-serialization.html) · [Статусы DAG run](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/dag-run.html)

## Q12. (!) Как работают schedule, start_date и catchup в Airflow 3.4.0 и чем заменить schedule_interval из Airflow 2.x?

<a id="q12--что-задают-schedule_interval-start_date-и-catchup"></a>

```python
# Airflow 3.4.0. DAG активен с 2025-01-01 00:00 UTC, запусков ещё нет.
# Когда планировщик сможет создать первый run и какой период он охватит?
from datetime import datetime, timezone

from airflow.providers.standard.operators.empty import EmptyOperator
from airflow.sdk import CronDataIntervalTimetable, DAG

with DAG(
    dag_id="daily_report",
    schedule=CronDataIntervalTimetable("0 0 * * *", timezone="UTC"),
    start_date=datetime(2025, 1, 1, tzinfo=timezone.utc),
    catchup=False,
) as dag:
    EmptyOperator(task_id="report")
```

- **`schedule`** выбирает расписание или timetable. В Airflow 2.x встречается `schedule_interval`. В поздних версиях 2.x уже есть `schedule`, а с 3.0 прежний параметр удалён.
- **`start_date`** задаёт нижнюю границу, от которой timetable рассматривает плановые срабатывания или интервалы. Конкретную границу определяет расписание.
- **`catchup`** управляет автоматическим планированием пропущенных периодов. С `True` планировщик догоняет пропущенные интервалы по расписанию. С `False` при активации он рассматривает только последний применимый период. Историю можно запустить отдельно через backfill.

В примере первый run становится доступен для планирования **2 января в 00:00 UTC**. Его интервал равен `[2025-01-01 00:00, 2025-01-02 00:00) UTC`, а `logical_date` совпадает с началом интервала. Фактический старт зависит от доступной ёмкости.

Отдельные варианты значения `schedule` для других DAG:

- `schedule="0 2 * * *"` задаёт ежедневное срабатывание в 02:00 по часовому поясу DAG.
- `schedule="@daily"` задаёт ежедневное срабатывание в полночь. При стандартном `[scheduler] create_cron_data_intervals=False` в Airflow 3.4.0 используется `CronTriggerTimetable`. В полночь 1 января он может запланировать запуск с `logical_date` 1 января и точечным интервалом в момент срабатывания.
- `schedule=timedelta(hours=6)` задаёт интервал между срабатываниями в шесть часов. Для шестичасовых окон обработки можно явно задать `DeltaDataIntervalTimetable(timedelta(hours=6))`.

[Timetables в Airflow 3.4.0](https://airflow.apache.org/docs/apache-airflow/3.4.0/authoring-and-scheduling/timetable.html#timetables-comparisons) · [Переход на поле schedule](https://airflow.apache.org/docs/apache-airflow/3.4.0/release_notes.html#unified-scheduling-field)

## Q13. Что такое backfill?

```bash
# Airflow 3.4.0. my_dag непартиционированный, ключи партиций не используются.
# allowed_run_types допускает SCHEDULED и BACKFILL_JOB.
# Расписание: CronDataIntervalTimetable("0 0 * * *", timezone="UTC").
# start_date: 2025-01-01 00:00 UTC, end_date не задана.
# Все пять периодов завершились. На каждую logical_date в 00:00 UTC не более одного run:
# 01.01 success, 02.01 failed, 03.01 run отсутствует, 04.01 running, 05.01 queued.
# Другого активного backfill нет. Состояния не меняются, блокировки свободны.
# Какие даты отберёт команда? Какие записи DAG run изменятся или появятся?
airflow backfill create --dag-id my_dag \
    --from-date 2025-01-01T00:00:00Z \
    --to-date 2025-01-05T00:00:00Z \
    --reprocess-behavior failed
```

**Backfill** запускает или перезапускает обработку исторических периодов по расписанию DAG. Он нужен, например, чтобы рассчитать историю для нового DAG или обработать старые данные обновлённым кодом.

На пересчёт попадут **2 и 3 января**. В Airflow 3.4.0 для этого непартиционированного DAG Airflow переиспользует существующий `failed` run за 2 января. Он сбрасывает состояние задач этого запуска, переводит его в `queued` и связывает с новым backfill через `backfill_id`. Тип запуска меняется на `BACKFILL_JOB`. Новая запись DAG run появится только за 3 января. Число записей вырастет с четырёх до пяти. Общая страница Backfill описывает `failed` как создание нового запуска. В исходниках 3.4.0 маршруты различаются. Для непартиционированного DAG существующий run проходит через `_handle_clear_run` с прежним `run_id`, а партиционированная ветка при допустимом повторе создаёт новый run. `success` пропускается в режиме `failed`. Если последний run ещё `running` или `queued`, эта дата пропускается во всех трёх режимах.

- `none` создаёт только недостающие run. В 3.4.0 запрос с этим режимом отклоняется, если у любой задачи задано `depends_on_past=True`.
- `failed` также позволяет повторить дату с последним `failed`.
- `completed` также позволяет повторить дату с последним `success`.

Если `allowed_run_types` исключает `BACKFILL_JOB`, Airflow 3.4.0 отклоняет команду с `DagRunTypeNotAllowed` до отбора дат. `catchup` управляет автоматической историей, а явный backfill выбирает диапазон и режим отдельно. Сделай запись идемпотентной по интервалу, чтобы повторный расчёт обновлял результат без дублей. [Режимы backfill](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/backfill.html) · [Ветки backfill в 3.4.0](https://github.com/apache/airflow/blob/3.4.0/airflow-core/src/airflow/models/backfill.py#L386) · [Сброс существующего run](https://github.com/apache/airflow/blob/3.4.0/airflow-core/src/airflow/models/backfill.py#L614)

## Q14. (!) Чем execution_date отличается от logical_date?

```python
# Airflow 3.4.0 с Postgres Provider. В my_postgres есть events с event_time типа timestamptz.
# Плановый run: logical_date 2025-01-01 00:00 UTC, старт 2025-01-02 00:04 UTC.
# Какие значения получат параметры start и end?
from datetime import datetime, timezone

from airflow.providers.postgres.hooks.postgres import PostgresHook
from airflow.sdk import CronDataIntervalTimetable, DAG, get_current_context, task

with DAG(
    dag_id="daily_event_count",
    schedule=CronDataIntervalTimetable("0 0 * * *", timezone="UTC"),
    start_date=datetime(2025, 1, 1, tzinfo=timezone.utc),
    catchup=False,
) as dag:
    @task
    def count_events():
        context = get_current_context()
        hook = PostgresHook(postgres_conn_id="my_postgres")
        (count,) = hook.get_first(
            """SELECT count(*) FROM events
               WHERE event_time >= %(start)s AND event_time < %(end)s""",
            parameters={
                "start": context["data_interval_start"],
                "end": context["data_interval_end"],
            },
        )
        print(count)

    count_events()
```

В Airflow 2.x `execution_date` было прежним именем `logical_date` и сохранялось в контексте как устаревший алиас. В контексте задач Airflow 3.x его убрали. `logical_date` идентифицирует запуск. Для отбора данных по времени используются `data_interval_start` и `data_interval_end`.

В примере параметры запроса равны `2025-01-01T00:00:00+00:00` и `2025-01-02T00:00:00+00:00`. Полуоткрытая граница не даёт событию ровно в полночь 2 января попасть сразу в два соседних окна. Сдвиг фактического старта на четыре минуты окно не меняет.

У планового `CronDataIntervalTimetable` логическая дата совпадает с началом окна. Обычный `CronTriggerTimetable` без `interval` даёт точечный интервал, а у asset-triggered DAG в Airflow 3 логической даты может не быть. [Контекст задач Airflow 3.4.0](https://airflow.apache.org/docs/apache-airflow/3.4.0/templates-ref.html#variables) · [Сравнение timetable](https://airflow.apache.org/docs/apache-airflow/3.4.0/authoring-and-scheduling/timetable.html#timetables-comparisons)

## Q15. (!) Какие executors бывают?

Executor определяет, где и как запускаются task instances. От выбора зависят изоляция задач, масштабирование и сопровождение инфраструктуры.

| Executor в Airflow 3.4.0 | Как запускает задачи | Когда подходит |
|----------|----------|----------|
| **LocalExecutor** | Параллельные процессы на хосте каждого Scheduler | Ёмкости локальных хостов хватает и отдельный пул воркеров не нужен |
| **CeleryExecutor** | Долгоживущие воркеры получают задачи через брокер Redis или RabbitMQ | Очередь независимых задач и отдельное масштабирование пула |
| **KubernetesExecutor** | Отдельный pod на task instance | Задачи требуют отдельных образов или ресурсных профилей |

**SequentialExecutor** в Airflow 2.x запускал одну задачу за раз. SequentialExecutor и DebugExecutor удалены в Airflow 3.0. Для локальной установки подходит LocalExecutor, в том числе с SQLite в режиме WAL. DaskExecutor ранее вынесли из ядра в провайдер.

**CeleryKubernetesExecutor** поддерживался в Airflow 2.x. В Airflow 3.4.0 для смешанной нагрузки можно настроить несколько executor, например CeleryExecutor и KubernetesExecutor, и выбрать executor для задачи. [Executors Airflow 3.4.0](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/executor/index.html) · [Переход с CeleryKubernetesExecutor](https://airflow.apache.org/docs/apache-airflow-providers-celery/stable/celery_kubernetes_executor.html)

## Q16. Чем SequentialExecutor отличается от LocalExecutor?

```ini
# Airflow 3.4.0. Два Scheduler на разных хостах используют эту конфигурацию
# и одну Metadata DB. На каких хостах могут выполняться task instances?
[core]
executor = LocalExecutor

[database]
sql_alchemy_conn = postgresql+psycopg2://airflow:example@metadata-db/airflow
```

**SequentialExecutor** исторически запускал по одной задаче за раз. Он позволял использовать SQLite для локальной разработки в Airflow 2.x. В Airflow 3.0 SequentialExecutor и DebugExecutor удалены. Для локальной отладки можно использовать LocalExecutor с SQLite в WAL-режиме.

**LocalExecutor** запускает задачи параллельно в локальных процессах Scheduler. У каждого Scheduler свой экземпляр LocalExecutor, поэтому в показанной установке задачи могут выполняться на обоих хостах. Каждый экземпляр расходует CPU и память своего хоста, а `[core] parallelism` ограничивает его параллелизм.

Для общей Metadata DB в такой конфигурации используют PostgreSQL или MySQL. CeleryExecutor и KubernetesExecutor позволяют масштабировать ёмкость исполнения отдельно от числа Scheduler. [LocalExecutor](https://airflow.apache.org/docs/apache-airflow/stable/core-concepts/executor/local.html) · [Удаление SequentialExecutor](https://airflow.apache.org/docs/apache-airflow/3.4.0/release_notes.html#sequentialexecutor-has-been-removed)

## Q17. (!) CeleryExecutor — как работает?

`CeleryExecutor` распределяет tasks по **нескольким машинам** через очередь: Scheduler кладёт задачи в **брокер сообщений** (RabbitMQ или Redis), а отдельные **Celery-воркеры** разбирают их оттуда. Пул воркеров можно масштабировать отдельно от числа Scheduler. У каждого экземпляра LocalExecutor процессы выполняются на хосте соответствующего Scheduler (Q16).

```mermaid
graph LR
    Scheduler -->|enqueue task| Broker[Redis / RabbitMQ]
    Broker --> Worker1[Celery Worker 1]
    Broker --> Worker2[Celery Worker 2]
    Broker --> Worker3[Celery Worker 3]
```

**Workers** — отдельные долгоживущие процессы (часто на разных машинах), которые забирают tasks из брокера и выполняют. Запускаются командой:

```bash
airflow celery worker
```

**Масштабирование.** Дополнительные воркеры помогают, если в очереди есть готовые независимые задачи, а узкое место в доступных слотах. Три последовательные задачи по минуте всё равно требуют минимум три минуты. До увеличения пула проверь ограничения Scheduler, брокера, пулов и внешних систем. [CeleryExecutor](https://airflow.apache.org/docs/apache-airflow-providers-celery/stable/celery_executor.html)

**Минусы (плата за распределённость):**
- **Сложнее в эксплуатации** — появляется ещё один компонент (брокер), который нужно поднимать, мониторить и держать живым
- **Воркеры долгоживущие** — раз процесс работает постоянно, обновить на нём библиотеки/зависимости тяжелее: нужно пересоздавать воркеры (в отличие от Kubernetes-executor, где окружение задаётся образом пода)

## Q18. (!) KubernetesExecutor — почему его рекомендуют?

`KubernetesExecutor` запускает каждую task instance в отдельном pod. Executor запрашивает pod через Kubernetes API. После выполнения процесс задачи завершается, а очистка pod зависит от настроек executor.

**Что даёт эта модель:**

- **Отдельное окружение задачи.** Образ, requests и limits можно подобрать под workload. Например, задаче обучения выделить больше памяти, чем проверке файла.
- **Ёмкость по нагрузке.** Kubernetes размещает pod на доступной ноде. Добавление нод при нехватке ресурсов требует настроенного autoscaler и подходящей конфигурации нод. Без свободной ёмкости pod может остаться в `Pending`.
- **Нет постоянного пула task workers.** Стоимость зависит от модели оплаты кластера. При оплате нод учитывай их простой, а также постоянные компоненты Airflow и хранилища.

**Компромисс** состоит во времени запуска pod. На задержку влияют планирование, загрузка образа и возможное добавление ноды. Если сама задача длится 2 секунды, а pod в конкретной установке стартует за 20 секунд, постоянный Celery worker может оказаться быстрее. Сравни задержку и стоимость на своём профиле нагрузки. [KubernetesExecutor](https://airflow.apache.org/docs/apache-airflow-providers-cncf-kubernetes/stable/kubernetes_executor.html) · [Масштабирование нод](https://kubernetes.io/docs/concepts/cluster-administration/node-autoscaling/)

## Q19. (!) XCom — что это?

```python
# Airflow 3.4.0. Что получает pull при одном успешном ручном запуске DAG?
from airflow.sdk import dag, task


@dag(schedule=None)
def xcom_taskflow():
    @task(multiple_outputs=False)
    def push():
        return {"key": "value"}

    @task
    def pull(data):
        print(data)

    pull(push())


xcom_taskflow()
```

**XCom (cross-communication)** передаёт небольшие сериализуемые значения между изолированными задачами. В TaskFlow вызов `push()` при построении DAG создаёт ссылку на будущий XCom. Выражение `pull(push())` также задаёт зависимость. Внутри запуска `pull` получает словарь `{"key": "value"}` из XCom `return_value` задачи `push`.

При явной записи и чтении ключа зависимость задаётся отдельно. `task_ids` должен совпадать с ID задачи, которая записала значение:

```python
from airflow.sdk import dag, get_current_context, task


@dag(schedule=None)
def xcom_explicit():
    @task
    def push_xcom():
        get_current_context()["ti"].xcom_push(key="my_key", value="my_value")

    @task
    def pull_xcom():
        value = get_current_context()["ti"].xcom_pull(
            task_ids="push_xcom",
            key="my_key",
        )
        print(value)

    push_xcom() >> pull_xcom()


xcom_explicit()
```

Стандартный backend хранит XCom в Metadata DB. Можно настроить другой backend, например хранить значения в объектном хранилище. Для крупных результатов ETL удобно сохранять данные в S3 или HDFS и передавать через XCom только путь, ID или небольшие метаданные. При повторной попытке Airflow очищает XCom, записанные неуспешной задачей. Для контрольной точки, которую нужно прочитать после retry, используй внешнее хранилище с ключом операции. [XCom в Airflow 3.4.0](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/xcoms.html)

## Q20. Что такое Connections и Variables?

```python
# Airflow 3.4.0 с Postgres Provider 7.1.2.
# В БД есть users. my_postgres и sales_report_name заданы через UI и ничем не переопределены.
# Где изменить адрес БД и где изменить название отчёта, сохранив этот DAG?
from airflow.providers.postgres.hooks.postgres import PostgresHook
from airflow.sdk import Variable, dag, task


@dag(schedule=None)
def configured_report():
    @task
    def print_user_count():
        report_name = Variable.get("sales_report_name")
        hook = PostgresHook(postgres_conn_id="my_postgres")
        (user_count,) = hook.get_first("SELECT count(*) FROM users")
        print(f"{report_name}: {user_count}")

    print_user_count()


configured_report()
```

**Connection** описывает подключение к внешней системе: адрес, порт, имя пользователя, пароль и дополнительные параметры. Hook и оператор разрешают настройку по ID `my_postgres`. Если база переехала, можно сменить параметры подключения, сохранив ID.

**Variable** хранит общую настройку приложения, в данном случае `sales_report_name`. Для JSON есть `Variable.get("config", deserialize_json=True)`. В примере чтение настройки и SQL-запрос происходят при выполнении задачи. Вызов фабрики DAG лишь строит граф.

Connections и Variables можно задать через UI или CLI для Metadata DB, через переменные окружения или через Secrets Backend. Для записей в Metadata DB Airflow поддерживает шифрование чувствительных значений с Fernet. Пароли и ключи удобно получать из внешнего хранилища секретов, например Vault или AWS Secrets Manager. [PostgresHook](https://airflow.apache.org/docs/apache-airflow-providers-postgres/stable/_api/airflow/providers/postgres/hooks/postgres/index.html) · [Secrets Backend](https://airflow.apache.org/docs/apache-airflow/stable/security/secrets/secrets-backend/index.html)

## Q21. Чем hook отличается от operator?

```python
# Airflow 3.4.0 с Postgres Provider 7.1.2. Connection my_postgres настроен.
# В БД есть users с колонкой id. A исполняет готовый SQL, B сравнивает два результата.
# Что планировщик увидит в графе и откуда оба шага возьмут настройки БД?
from airflow.providers.common.sql.operators.sql import SQLExecuteQueryOperator
from airflow.providers.postgres.hooks.postgres import PostgresHook
from airflow.sdk import DAG, task


with DAG(dag_id="postgres_checks", schedule=None) as dag:
    a = SQLExecuteQueryOperator(
        task_id="a",
        conn_id="my_postgres",
        sql="SELECT count(*) FROM users",
    )

    @task
    def b():
        db = PostgresHook(postgres_conn_id="my_postgres")
        (total,) = db.get_first("SELECT count(*) FROM users")
        (identified,) = db.get_first("SELECT count(id) FROM users")
        print(total - identified)

    a >> b()
```

В графе две задачи, `a` и `b`. **Operator** задаёт единицу работы для Scheduler, к которой можно применить зависимости, retries и другие параметры задачи. `SQLExecuteQueryOperator` выбирает подходящий hook по типу Connection и выполняет заданный SQL.

**Hook** предоставляет код для подключения и вызовов внешней системы. `PostgresHook` в `b` даёт доступ к той же настройке `my_postgres`. Оба вызова `get_first` выполняются внутри одной task instance, поэтому при повторе `b` Airflow повторяет тело функции целиком. Готовый SQL удобно объявить оператором. Hook нужен, когда несколько вызовов участвуют в логике одной задачи.

`PostgresOperator` удалили в Postgres Provider 6.0.0. Для выполнения SQL теперь используют `SQLExecuteQueryOperator` и передают ID подключения в `conn_id`. [Postgres Provider 6.0.0](https://airflow.apache.org/docs/apache-airflow-providers-postgres/stable/changelog.html#id14) · [SQLExecuteQueryOperator для PostgreSQL](https://airflow.apache.org/docs/apache-airflow-providers-postgres/stable/operators.html)

## Q22. (!) Что такое sensor?

```python
# Airflow 3.4.0, Standard Provider 1.22.1. File Connection fs_default настроен.
# Каталог /data доступен воркерам.
# Первая проверка начинается в 08:00. Файла ещё нет.
# Готовый input.csv публикуют в 08:00:20. Файл остаётся доступен до завершения DAG.
# Воркеры работают штатно. Что будет с каждой веткой?
from airflow.providers.standard.operators.empty import EmptyOperator
from airflow.providers.standard.sensors.filesystem import FileSensor
from airflow.sdk import DAG

with DAG(dag_id="wait_for_input", schedule=None) as dag:
    wait_for_file = FileSensor(
        task_id="wait_file",
        filepath="/data/input.csv",
        mode="poke",
        deferrable=False,
        soft_fail=False,
        poke_interval=60,
        timeout=3600,
    )
    load = EmptyOperator(task_id="load", trigger_rule="all_success")
    independent = EmptyOperator(task_id="independent")

    wait_for_file >> load
```

**Sensor** ждёт условие, например появление файла, истинный результат SQL-проверки или нужное состояние задачи в другом DAG. `FileSensor` проверяет путь со стороны воркера. При штатной работе следующая проверка примерно в 08:01 увидит файл, и сенсор завершится успешно. `load` ждёт успеха по ребру `wait_file → load`. У `independent` этого ребра нет, и она может стартовать раньше при наличии свободного слота.

Если проверки остаются отрицательными по истечении `timeout`, сенсор с `soft_fail=False` завершится с `AirflowSensorTimeout`. `load` с `all_success` тогда не допускается к выполнению. [Сенсоры Airflow 3.4.0](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/sensors.html)

Появление файла само по себе ничего не говорит о полноте содержимого. Писатель может записать его под временным именем и опубликовать готовый результат переименованием в той же файловой системе, если она поддерживает атомарное переименование.

**Частые сенсоры:**

- `FileSensor` и `S3KeySensor` проверяют файл и ключ объекта соответственно.
- `ExternalTaskSensor` ждёт состояние задачи или запуска другого DAG.
- `SqlSensor` проверяет SQL-условие, `HttpSensor` проверяет HTTP-ответ.

[FileSensor из Standard Provider](https://airflow.apache.org/docs/apache-airflow-providers-standard/stable/_api/airflow/providers/standard/sensors/filesystem/index.html)

## Q23. Зачем reschedule mode для долгих sensor'ов?

```python
# Airflow 3.4.0, Standard Provider 1.22.1. File Connection fs_default настроен.
# Каталог /data доступен воркерам.
# Сенсор занимает последний слот воркера. Первая проверка начинается
# в 09:00 и сразу возвращает отрицательный результат. Ожидание только началось.
# В 09:01 готова независимая задача. Файл появится в 09:02 и останется доступен.
# Что произойдёт со слотом сенсора и кто назначит следующую проверку?
from airflow.providers.standard.sensors.filesystem import FileSensor
from airflow.sdk import DAG

with DAG(dag_id="wait_for_export", schedule=None) as dag:
    sensor = FileSensor(
        task_id="wait",
        filepath="/data/export.csv",
        deferrable=False,
        soft_fail=False,
        mode="reschedule",
        poke_interval=300,
        timeout=3600,
    )
```

После отрицательной проверки в 09:00 сенсор переходит в `up_for_reschedule` и освобождает слот. Его может занять независимая задача. Если перепланирование произошло в 09:00, Scheduler сможет снова поставить сенсор в очередь не раньше 09:05. Воркер проверит файл, когда ему выделят ёмкость.

В режиме `reschedule` в бюджет ожидания входят паузы между проверками. Если очередная проверка снова отрицательная и с сохранённого начала ожидания прошло больше `timeout`, при `soft_fail=False` возникает `AirflowSensorTimeout`. Следующую проверку в этом случае не назначают. [BaseSensorOperator в Airflow 3.4.0](https://github.com/apache/airflow/blob/3.4.0/task-sdk/src/airflow/sdk/bases/sensor.py#L186)

| Режим | Что происходит в ожидании | Что учитывать |
|------|-----------|------|
| `poke` с `deferrable=False` | Воркер сохраняет слот и спит между проверками | Подходит для частых проверок и короткого ожидания при свободной ёмкости |
| `reschedule` с `deferrable=False` | Воркер отдаёт слот, Scheduler планирует следующую проверку | Интервал влияет на задержку обнаружения и нагрузку на Scheduler и Metadata DB |
| `deferrable=True` у поддерживаемого сенсора | После отрицательной проверки задача переходит в `deferred`, условие отслеживает Triggerer | Нужен работающий Triggerer с доступом к данным. Пул может учитывать deferred-задачи отдельно |

У `FileSensor` значение `deferrable` по умолчанию зависит от `[operators] default_deferrable`. Здесь оно задано явно. Для долгого ожидания выбирай режим по допустимой задержке обнаружения, нагрузке на Scheduler и доступности Triggerer. [Ветки FileSensor.execute](https://airflow.apache.org/docs/apache-airflow-providers-standard/stable/_modules/airflow/providers/standard/sensors/filesystem.html#FileSensor.execute) · [FileSensor в Standard Provider 1.22.1](https://github.com/apache/airflow/blob/providers-standard/1.22.1/providers/standard/src/airflow/providers/standard/sensors/filesystem.py#L70) · [default_deferrable](https://airflow.apache.org/docs/apache-airflow/3.4.0/configurations-ref.html#default-deferrable)

## Q24. (!) Как развернуть Airflow в production?

Главный выбор — **управляемый сервис против self-hosted**: managed снимает с команды эксплуатацию (обновления, БД, масштабирование) ценой денег и меньшей гибкости; self-hosted даёт полный контроль, но всю операционку держишь сам.

**Управляемые варианты** (меньше эксплуатации):
1. **Astronomer** предоставляет управляемую платформу на базе Airflow
2. **MWAA** — Amazon Managed Workflows for Apache Airflow (внутри AWS)
3. **Cloud Composer** — управляемый Airflow от Google (внутри GCP)

**Self-hosted** (полный контроль):
4. На своём кластере K8s через [официальный Helm-chart](https://airflow.apache.org/docs/helm-chart/stable/)

**Рекомендуемая production-архитектура** (и зачем каждый кусок):
- **KubernetesExecutor** — эластичность и изоляция задач (см. Q18)
- **Внешний PostgreSQL для metadata** с резервными копиями. Scheduler, DAG Processor и API Server используют общую БД, воркеры передают состояние через Execution API.
- **S3/GCS для логов** — поды эфемерны, локально логи не сохранить, нужно внешнее хранилище
- **Secrets backend** (Vault, AWS Secrets Manager) — секреты вне metadata DB
- **Sentry / DataDog** — мониторинг падений задач и алертинг

После добавления Helm-репозитория `apache-airflow` эта команда выполняет **базовую установку с настройками chart по умолчанию**. Для production подготовь values с выбранным executor, отключи встроенный PostgreSQL, подключи внешнюю Metadata DB через Kubernetes Secret и настрой долговечное хранение логов. [Helm Production Guide](https://airflow.apache.org/docs/helm-chart/stable/production-guide.html)

```bash
# Базовая установка. Helm-репозиторий apache-airflow уже добавлен.
helm install airflow apache-airflow/airflow
```

## Q25. (!) Сколько DAG'ов и tasks потянет Airflow?

Ёмкость зависит от частоты запусков, числа task instances на один run, длительности задач и совпадения пиков. Сравни, например, 700 ежедневных DAG по три короткие задачи со сдвинутыми расписаниями и 30 DAG, каждый из которых создаёт 500 mapped instances в полночь. Оцени конфигурацию под типичной пиковой нагрузкой с целевой задержкой старта.

**Измеряй задержки по отдельным этапам:**

1. **Изменение файла → сериализованное определение.** Если растёт этот интервал, проверь очередь и время разбора в DAG Processor, тяжёлые импорты и запросы на верхнем уровне.
2. **Срок запуска → созданный run и `scheduled → queued`.** Проверь Scheduler, запросы и блокировки Metadata DB, лимиты активных запусков и задач. Pool удерживает задачу от постановки в очередь, пока нет свободного pool slot.
3. **`queued → running`.** Если p95 вырос до восьми минут при стабильных предыдущих этапах, проверь очередь Executor и время запуска. Для Celery посмотри на брокер, сетевые задержки и свободные слоты воркеров. Для Kubernetes проверь события `Pending`, доступные ноды и загрузку образов. Увеличение пула Airflow само по себе этот этап не ускоряет.

Настраивай ёмкость того компонента, который ограничивает поток. Если совместная Metadata DB или конкуренция между командами остаётся узким местом, разделение DAG по независимым установкам изолирует нагрузку. За это придётся сопровождать несколько контуров и их зависимости. [Scheduler Airflow 3.4.0](https://airflow.apache.org/docs/apache-airflow/3.4.0/administration-and-deployment/scheduler.html) · [Проверка пула перед постановкой задач в очередь](https://github.com/apache/airflow/blob/3.4.0/airflow-core/src/airflow/jobs/scheduler_job_runner.py#L675)

## Q26. Какие best practices для production-DAG?

Большинство правил сводятся к одному принципу: DAG должен **переживать перезапуск без вреда**, потому что Airflow по своей природе перезапускает задачи (retries, backfill, ручной rerun).

1. **Идемпотентность** — повторный запуск за тот же период даёт тот же результат без дублей; основа всего остального
2. **Атомарность и область повтора.** Фиксируй связанный набор изменений одной транзакцией или публикуй готовый результат целиком. Границы задачи определяют, какой код запустится снова при retry. Например, commit в БД и отдельный вызов API остаются двумя эффектами, даже если выполняются в одной задаче. После сбоя API повтор может снова затронуть уже зафиксированную запись. [Рекомендации к задачам](https://airflow.apache.org/docs/apache-airflow/3.4.0/best-practices.html)
3. **Не импортируй тяжёлые библиотеки на верхнем уровне DAG.** DAG Processor периодически разбирает файлы. Тяжёлые импорты увеличивают время обновления сериализованного DAG.
4. **Конфигурацию — в Variables/Connections**, а не в код, чтобы менять значения без правки и редеплоя DAG
5. **Pools** — ограничивают параллелизм к общему ресурсу (БД, внешний API), чтобы пайплайн не положил его всплеском запросов
6. **Tags** — для навигации и фильтрации в UI (`tags=['etl', 'critical']`)
7. **Retries** — задавать в `default_args`, чтобы временный сбой (сеть, таймаут) не валил весь run
8. **Алерты по срокам.** Для DAG run можно задать контрольный момент, интервал и callback через Deadline Alerts. Механизм появился в Airflow 3.1 и в 3.4.0 остаётся экспериментальным. Для отслеживания сроков отдельных задач используй метрики и внешний алертинг. [Deadline Alerts](https://airflow.apache.org/docs/apache-airflow/3.4.0/howto/deadline-alerts.html)
9. **Тестируй DAG'и** — `pytest` ловит ошибки парсинга и битые зависимости до деплоя
10. **CI/CD** — деплой DAG'ов через git: версионирование, ревью, откат

Например, задача записала результаты в БД, но воркер потерял связь после commit. Если Airflow повторит задачу за тот же интервал, запись по стабильному ключу или атомарная замена партиции сохранит один набор строк. Обычный append может создать дубли.

## Q27. (!) Чем Airflow отличается от Prefect и Dagster?

Возьмём ежедневную витрину заказов. Пайплайн загружает данные за дату, при необходимости пересчитывает возвраты и публикует таблицу `orders_daily`.

| Что проверяем | Airflow 3.4.0 | Prefect 3 | Dagster 1.x |
|---------------|---------------|-----------|-------------|
| Как задать ход работы | Объявляем задачи и зависимости в DAG. Ветку перерасчёта выбирает отдельная задача ветвления, например `BranchPythonOperator`. | Описываем flow как Python-функцию. Обычная ветка `if` при выполнении flow определяет, вызывать ли задачу перерасчёта для текущего входа. | Описываем исходные и производные данные как assets. Зависимости показывают, какие данные нужны для вычисления `orders_daily`. |
| Где увидеть публикацию витрины | Статус и логи задачи загрузки доступны в конкретном DAG run. Чтобы отдельно отслеживать обновление таблицы, её можно объявить как Airflow Asset и указать в `outlets`. | В flow run видны состояние и логи задачи публикации. Идентификатор опубликованной таблицы или партиции можно записать вместе с результатом выполнения. | Материализация `orders_daily` отражается в каталоге assets вместе с историей материализаций и зависимостями данных. |

Сравнивай типизацию конкретного интерфейса. Например, Airflow проверяет входные значения `Param` по JSON Schema при ручном запуске DAG. [Airflow Params](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/params.html) · [Airflow Dags](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/dags.html) · [Airflow Assets](https://airflow.apache.org/docs/apache-airflow/3.4.0/authoring-and-scheduling/asset-scheduling.html) · [Prefect Flows](https://www.prefect.io/docs/v3/concepts/flows) · [Dagster Assets](https://dagster.io/docs/guides/build/assets)

## Q28. Какие минусы у Airflow?

Большинство недостатков — следствие его тяжеловесной батч-архитектуры: мощно для крупных регулярных пайплайнов, но громоздко для всего остального.

1. **Стоимость локальной проверки.** Чистую функцию можно проверить обычным unit-тестом. Проверка импорта отдельно выявляет ошибки в определении и зависимостях DAG. `dag.test()` выполняет настоящий локальный run. В Airflow 3.4.0 ему нужны инициализированная Metadata DB и файл DAG в настроенном bundle. По умолчанию задачи исполняются локально без отдельного production Scheduler. [Локальный dag.test()](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/debug.html#testing-dags-with-dag-test)
2. **Тяжёлый для мелких задач** — ради простого скрипта приходится держать metadata DB, scheduler, executor и web UI
3. **Связанность кода с Airflow API** — задачи завязаны на контекст Airflow (`context`, XCom), поэтому их трудно покрыть обычными unit-тестами в изоляции
4. **Лимит XCom** — не годится для передачи больших данных между задачами (см. Q19)
5. **Оверхед парсинга DAG.** DAG Processor регулярно перечитывает файлы. Тяжёлые импорты и запросы при разборе задерживают обновление сериализованных определений (см. Q25).
6. **Масштабирование сенсоров** — `poke`-режим занимает воркеры на всё ожидание (см. Q23)
7. **Потоковые задачи.** Airflow может запускать обработчики по расписанию или событиям. Длительную обработку потока выполняет отдельный движок
8. **`execution_date` vs `logical_date`** — историческая двойственность имени стабильно путает (см. Q14)
9. **Болезненные обновления** — мажорные версии меняют API и могут ломать существующие DAG'и

Для выбора платформы проверь, сколько стоит сопровождение компонентов, как команда тестирует DAG и какую задержку запуска допускает её пайплайн. Сравни модели описания одного и того же пайплайна по Q27.

---

## See also

- [Apache Spark](apache-spark-interview.md) — Airflow часто оркестрирует Spark jobs
- [Apache Flink](apache-flink-interview.md) — vs Airflow (streaming vs batch)
- [Kafka Streams](kafka-streams-interview.md) — другой стиль (event-driven)
- [dbt](dbt-interview.md) — часто оркестрируется через Airflow
- [Stream Processing](stream-processing-interview.md) — Airflow для batch, не streaming
- [Data Warehousing](data-warehousing-interview.md) — main use case Airflow
- [Data Lake / Lakehouse](data-lake-lakehouse-interview.md) — pipelines в lake/warehouse
- [Kubernetes](../devops/kubernetes-interview.md) — KubernetesExecutor
- [Микросервисы](../architecture/microservices-interview.md) — Airflow vs scheduled jobs
- [PostgreSQL](../databases/postgresql-interview.md) — metadata DB
- [Docker](../devops/docker-interview.md) — деплой Airflow
- [[python-interview|Python]] — DAG = Python код (когда добавим)
