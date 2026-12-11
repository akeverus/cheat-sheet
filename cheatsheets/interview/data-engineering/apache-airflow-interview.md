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

`Apache Airflow` — самый популярный оркестратор workflow в data engineering. Создан в **Airbnb** (2014), Apache top-level с 2019. Workflow описываются как **DAG на Python**. Применяется для ETL, ML-пайплайнов и регулярных задач. Альтернативы: Prefect, Dagster, Argo Workflows, Luigi.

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
- [Q7. (!) Самые частые operators?](#q7--самые-частые-operators)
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

`Apache Airflow` — это **платформа оркестрации workflow**: она запускает задачи по расписанию, в правильном порядке, следит за их зависимостями и перезапускает упавшие. Сам код задач Airflow не выполняет — он дирижирует тем, *когда* и *в каком порядке* их запускать. Workflow описываются как **DAG (направленный ациклический граф)** обычным Python-кодом, поэтому пайплайн — это версионируемая программа, а не конфиг в UI.

Ключевая идея: Airflow отвечает на вопрос «что за чем и когда», а саму обработку данных делают внешние системы (Spark, БД, скрипты), которые он дёргает.

**Где применяют:**
- **ETL/ELT-пайплайны** — извлечь данные, преобразовать, загрузить в хранилище
- **Оркестрация data-задач** — последовательно запускать Spark/Flink-джобы
- **ML-пайплайны** — обучение → оценка → деплой модели
- **Регулярные операции** — бэкапы, отчёты, очистка данных по расписанию

**Где не подходит** (и почему):
- **Потоковая обработка в реальном времени** — Airflow планирует *батчи* по расписанию, у него нет модели непрерывного потока событий (бери Kafka Streams, Flink)
- **Долгоживущие интерактивные workflow** — модель «запустил задачу → дождался завершения» плохо ложится на сценарии с ожиданием ввода пользователя
- **Оркестрация внутри одной Spark-джобы** — управление стадиями внутри Spark — работа Spark scheduler, Airflow живёт уровнем выше

## Q2. (!) Что такое DAG?

**DAG (Directed Acyclic Graph)** — это сам пайплайн: граф из **tasks**, связанных **направленными** рёбрами и **без циклов**. В Airflow один DAG = один Python-файл, который описывает задачи и порядок их выполнения.

```mermaid
graph LR
    A[extract_users] --> B[transform_users]
    A --> C[transform_orders]
    B --> D[load_to_warehouse]
    C --> D
    D --> E[send_notification]
```

Почему именно такая структура:

- **Directed (направленный)** — стрелка `A → B` означает «B не стартует, пока не завершится A». Так задаётся порядок и зависимости.
- **Acyclic (без циклов)** — если бы граф зацикливался (`A → B → A`), порядок выполнения определить было бы невозможно: каждая задача ждала бы саму себя. Запрет циклов — это гарантия, что у пайплайна есть начало и конец.

**Важное требование на практике:** DAG должен быть **идемпотентным** — повторный запуск за тот же период должен давать тот же результат, не создавая дублей. Это нужно, потому что Airflow перезапускает упавшие задачи и backfill-ит исторические периоды; без идемпотентности перезапуск ломает данные.

## Q3. Архитектура Airflow — компоненты?

```mermaid
flowchart LR
    Bundle["Dag bundle · Airflow 3.4.0"] --> Processor[DAG Processor]
    Processor --> DB[(Metadata DB)]
    Scheduler <--> DB
    Scheduler --> Executor
    Executor -.-> Workers
    Workers <-->|Execution API| API[API Server]
    API <--> DB
    UI[Web UI] <--> API
```

- **DAG Processor** читает Python-файлы из Dag bundle и сохраняет сериализованные определения DAG в Metadata DB.
- **Scheduler** использует эти определения и состояние запусков, чтобы создавать DAG runs и передавать готовые task instances Executor'у.
- **Executor** определяет, где и как запустить задачу. Например, LocalExecutor запускает локальные процессы, а KubernetesExecutor запускает задачи в подах.
- **Workers** исполняют задачи. В Airflow 3 воркер запрашивает контекст и отправляет состояние задачи в API Server через Execution API. Коду задачи прямое подключение к Metadata DB для этого не нужно.
- **API Server и Web UI** предоставляют доступ к состоянию DAG и операциям управления, например ручному запуску.
- **Metadata DB** хранит определения и состояние запусков, а также, при стандартной конфигурации, Connections, Variables и XCom.

Отдельные блоки на схеме обозначают роли. В односерверной установке несколько компонентов могут работать на одной машине. [Архитектура Airflow](https://airflow.apache.org/docs/apache-airflow/stable/core-concepts/overview.html)

## Q4. Зачем metadata DB?

Metadata DB — это **общая память Airflow**: в ней хранится всё состояние, через которое Scheduler, Executor, Workers и Web UI согласуют свою работу. Без неё компоненты не знали бы, какие задачи уже выполнены, а какие ждут запуска.

Что именно хранится:

- **Состояние DAG runs и task instances** — `running`, `success`, `failed`, `up_for_retry` и т.д. (главное содержимое)
- **Connections** — учётные данные к внешним системам (БД, API), в зашифрованном виде
- **Variables** — значения конфигурации
- **XComs** — небольшие данные, передаваемые между tasks
- **Конфигурации пулов** — лимиты параллелизма для общих ресурсов
- **Логи** — обычно хранятся *отдельно* (S3/файлы), в БД только ссылки и метаданные

В production — **PostgreSQL** (рекомендуется) или MySQL: они держат конкурентные запросы от Scheduler и воркеров. **SQLite** — только для локальной разработки, так как не поддерживает параллельный доступ и работает лишь с SequentialExecutor.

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
PythonOperator(task_id='my_task', python_callable=func)
BashOperator(task_id='my_task', bash_command='ls')
EmptyOperator(task_id='dummy')
```

Важно различать два понятия: **operator** — это описание (определение в коде DAG), а при каждом запуске за конкретный период он порождает **task instance** — реальное выполнение этой задачи. Один оператор → много task instances (по одному на каждый run).

**Три категории операторов** (по тому, что они делают):
- **Action** — выполняют действие (`BashOperator`, `PythonOperator`, `EmailOperator`)
- **Transfer** — перекладывают данные из одной системы в другую (`S3ToGCSOperator`, `MySqlToHiveOperator`)
- **Sensor** — особый вид: ждут наступления условия, прежде чем пропустить пайплайн дальше (`FileSensor`, `ExternalTaskSensor`)

## Q7. (!) Самые частые operators?

| Operator | Назначение |
|----------|------------|
| `PythonOperator` | Вызвать Python функцию |
| `BashOperator` | Выполнить bash команду |
| `SqlOperator` (DB-specific) | SQL query |
| `KubernetesPodOperator` | Запустить под в K8s |
| `SparkSubmitOperator` | Запустить Spark job |
| `S3ToGCSOperator` | S3 → Google Cloud Storage |
| `EmailOperator` | Отправить email |
| `HttpOperator` | HTTP request |
| `BranchPythonOperator` | Условное ветвление |
| `EmptyOperator` (dummy) | Группировка/маркер |
| `TriggerDagRunOperator` | Запустить другой DAG |
| `ExternalTaskSensor` | Дождаться task в другом DAG |

Ядро Airflow содержит лишь базовые операторы (Python, Bash, Email, ветвление). Интеграции с внешними системами вынесены в **provider-пакеты** (`apache-airflow-providers-*`) — отдельно ставишь пакет для Snowflake, BigQuery, Redshift и т.д. и получаешь его операторы и hooks. Так ядро остаётся лёгким, а ставится только то, что нужно проекту.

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
# Через bitshift operators (классический)
extract >> transform >> load

# Несколько tasks
extract >> [transform_a, transform_b] >> load

# Эквивалентно
transform.set_upstream(extract)
load.set_downstream(notify)

# В TaskFlow API — через вызовы
data = extract()
result = transform(data)  # неявная зависимость
load(result)
```

Зависимости — это рёбра графа: они говорят Airflow, что одна задача должна завершиться раньше другой. Способы задать их эквивалентны, выбирай по читаемости:

- **Bitshift-операторы `>>` / `<<`** — основной идиоматичный способ. `a >> b` читается «a, затем b» (`a << b` — то же наоборот). Список `[t1, t2]` означает параллельные ветки.
- **`set_upstream` / `set_downstream`** — те же связи методами, многословнее.
- **TaskFlow** — зависимость возникает *неявно* из передачи результата: раз `transform(data)` использует выход `extract()`, порядок выводится сам.

## Q10. Как генерировать задачи динамически?

Иногда число task'ов заранее неизвестно — например, нужно обработать по задаче на каждый файл, а их количество выясняется только в рантайме. Есть два подхода: цикл при парсинге DAG (число задач фиксируется на момент сканирования файла) и Dynamic Task Mapping (число задач определяется во время выполнения).

```python
# Статически
for i in range(10):
    task = PythonOperator(
        task_id=f'task_{i}',
        python_callable=process,
        op_args=[i],
    )

# Dynamic Task Mapping (Airflow 2.3+)
@task
def process_item(item):
    return item * 2

@task
def get_items():
    return [1, 2, 3, 4, 5]

@dag(...)
def my_dag():
    items = get_items()
    process_item.expand(item=items)  # создаст N tasks динамически
```

**Разница между подходами:**
- **Цикл `for` при парсинге** — Scheduler фиксирует число задач в момент чтения DAG-файла. Подходит, когда количество известно на этапе парсинга (например, фиксированный список регионов).
- **Dynamic Task Mapping** (`.expand()`, Airflow 2.3+) — задачи разворачиваются *во время выполнения* из значения, которое вернула предыдущая task. Подходит, когда **число задач неизвестно** до рантайма (например, столько задач, сколько файлов нашлось).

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
# Airflow 3.4.0. Для my_dag задан CronDataIntervalTimetable("0 0 * * *", timezone="UTC").
# start_date: 2025-01-01 00:00 UTC, end_date не задана.
# Все пять периодов завершились. На каждую logical_date в 00:00 UTC не более одного run:
# 01.01 success, 02.01 failed, 03.01 run отсутствует, 04.01 running, 05.01 queued.
# Другого активного backfill нет. Состояния не меняются, блокировки свободны.
# За какие даты пойдёт пересчёт и для каких дат появится новый DAG run?
airflow backfill create --dag-id my_dag \
    --from-date 2025-01-01T00:00:00Z \
    --to-date 2025-01-05T00:00:00Z \
    --reprocess-behavior failed
```

**Backfill** запускает или перезапускает обработку исторических периодов по расписанию DAG. Он нужен, например, чтобы рассчитать историю для нового DAG или обработать старые данные обновлённым кодом.

На пересчёт попадут **2 и 3 января**. В Airflow 3.4.0 для этого непартиционированного DAG существующий `failed` run за 2 января переиспользуется: Airflow сбрасывает состояние его задач и ставит run в очередь backfill. Новая запись DAG run появится только за 3 января. `success` пропускается в режиме `failed`. Если последний run ещё `running` или `queued`, эта дата пропускается во всех трёх режимах.

- `none` создаёт только недостающие run.
- `failed` также позволяет повторить дату с последним `failed`.
- `completed` также позволяет повторить дату с последним `success`.

`catchup` управляет автоматической историей, а явный backfill выбирает диапазон и режим отдельно. Сделай запись идемпотентной по интервалу, чтобы повторный расчёт обновлял результат без дублей. [Режимы backfill](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/backfill.html) · [Реализация повторного запуска в Airflow 3.4.0](https://github.com/apache/airflow/blob/3.4.0/airflow-core/src/airflow/models/backfill.py)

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

Executor — это стратегия, *где и как* физически запускаются tasks. Выбор executor'а — главное архитектурное решение при деплое: от него зависит масштабируемость и изоляция задач. Линейка идёт от «всё на одной машине, по очереди» до «каждая задача — отдельный pod в кластере».

| Executor | Как запускает tasks | Когда использовать |
|----------|----------|----------|
| **SequentialExecutor** | Один task за раз, без параллелизма | Только локальная отладка (с SQLite) |
| **LocalExecutor** | Параллельно процессами на одной машине | Небольшие инсталляции |
| **CeleryExecutor** | Распределённо: воркеры забирают tasks из брокера (Redis/RabbitMQ) | Средний и крупный масштаб |
| **KubernetesExecutor** | Каждый task — отдельный pod в K8s | Cloud-native деплои |
| **CeleryKubernetesExecutor** | Гибрид Celery + K8s | Смешанные нагрузки |

**Изменения в Airflow 3.0:** SequentialExecutor и DebugExecutor **удалены** — дефолтным локальным executor'ом стал LocalExecutor (он же работает с SQLite через WAL-режим). DaskExecutor вынесен из ядра ещё раньше. То есть в актуальной 3.x ветке дефолт — LocalExecutor, а SequentialExecutor больше не существует.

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

`CeleryExecutor` распределяет tasks по **нескольким машинам** через очередь: Scheduler кладёт задачи в **брокер сообщений** (RabbitMQ или Redis), а отдельные **Celery-воркеры** разбирают их оттуда. Это снимает ограничение «одна машина» у LocalExecutor.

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

**Масштабирование** — линейное и простое: нужно больше пропускной способности — добавляешь воркеров.

**Минусы (плата за распределённость):**
- **Сложнее в эксплуатации** — появляется ещё один компонент (брокер), который нужно поднимать, мониторить и держать живым
- **Воркеры долгоживущие** — раз процесс работает постоянно, обновить на нём библиотеки/зависимости тяжелее: нужно пересоздавать воркеры (в отличие от Kubernetes-executor, где окружение задаётся образом пода)

## Q18. (!) KubernetesExecutor — почему его рекомендуют?

`KubernetesExecutor` запускает **каждый task** как **отдельный pod** в Kubernetes — под создаётся под задачу и уничтожается после её завершения. Из этой модели «один pod на task» вытекают все его плюсы и минусы.

**Преимущества:**
- **Полная изоляция между tasks** — у каждого пода свой образ, свои зависимости и лимиты CPU/памяти. Задачи не конфликтуют за библиотеки и не «отъедают» ресурсы друг у друга (в отличие от общих Celery-воркеров)
- **Автомасштабирование** — кластер K8s сам поднимает ноды под пики нагрузки и убирает их в простое
- **Нет постоянных воркеров** — поды живут только во время выполнения задачи, поэтому платишь ровно за используемые ресурсы, а не за простаивающий пул
- **Cloud-native деплой** — естественно ложится на инфраструктуру в облаке

**Недостатки** (обратная сторона создания пода под каждую задачу):
- **Накладные расходы на старт пода** — поднять под занимает ~5–30 секунд
- **Невыгоден для очень коротких tasks** — если задача работает 2 секунды, а запуск пода — 20, оверхед превышает полезную работу (для таких сценариев берут Celery или гибрид)

**Итог:** для облачных production-деплоев это рекомендуемый выбор — изоляция и эластичность перевешивают оверхед старта пода.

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

Стандартный backend хранит XCom в Metadata DB. Можно настроить другой backend, например хранить значения в объектном хранилище. Для крупных результатов ETL удобно сохранять данные в S3 или HDFS и передавать через XCom только путь, ID или небольшие метаданные. [XCom в Airflow 3.4.0](https://airflow.apache.org/docs/apache-airflow/3.4.0/core-concepts/xcoms.html)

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

**Sensor** — это специальный task, который **блокирует пайплайн, пока не выполнится условие**: периодически проверяет «готово ли?» (появился ли файл, обновилась ли таблица, отработала ли задача в другом DAG) и пропускает дальше только когда условие истинно. Так пайплайн дожидается внешних событий, прежде чем продолжить.

```python
from airflow.sensors.filesystem import FileSensor

wait_for_file = FileSensor(
    task_id='wait_file',
    filepath='/data/input.csv',
    poke_interval=60,    # проверять каждую минуту
    timeout=3600,         # максимум 1 час
)
```

**Частые сенсоры:**
- `FileSensor`, `S3KeySensor` — ждут появления файла
- `ExternalTaskSensor` — ждёт task в другом DAG
- `SqlSensor` — ждёт выполнения SQL-условия
- `HttpSensor` — ждёт HTTP-ответ

## Q23. Зачем reschedule mode для долгих sensor'ов?

Проблема: по умолчанию сенсор в режиме `poke` **держит worker-слот занятым всё время ожидания**, даже когда просто спит между проверками. Если ждать нужно часами, такие сенсоры выедают все слоты — настоящим задачам выполняться негде. Режим `reschedule` решает это, освобождая слот между проверками.

```python
sensor = FileSensor(
    task_id='wait',
    mode='reschedule',  # вместо 'poke' (default)
    poke_interval=300,
)
```

| Режим | Поведение | Цена |
|------|-----------|------|
| `poke` (default) | Слот воркера занят всё ожидание | Реакция мгновенная, но слот простаивает |
| `reschedule` | Между проверками слот освобождается, задача «засыпает» до следующего poke | Слот свободен, но небольшой оверхед на перепланирование |

**Рекомендация:** для долгих ожиданий (часы/дни) — всегда `reschedule`, иначе сенсоры заблокируют воркеры. Для коротких проверок (секунды) подойдёт и `poke`.

## Q24. (!) Как развернуть Airflow в production?

Главный выбор — **управляемый сервис против self-hosted**: managed снимает с команды эксплуатацию (обновления, БД, масштабирование) ценой денег и меньшей гибкости; self-hosted даёт полный контроль, но всю операционку держишь сам.

**Управляемые варианты** (меньше эксплуатации):
1. **Astronomer** — самый популярный SaaS поверх Airflow, кросс-облачный
2. **MWAA** — Amazon Managed Workflows for Apache Airflow (внутри AWS)
3. **Cloud Composer** — управляемый Airflow от Google (внутри GCP)

**Self-hosted** (полный контроль):
4. На своём кластере K8s через [официальный Helm-chart](https://airflow.apache.org/docs/helm-chart/stable/)

**Рекомендуемая production-архитектура** (и зачем каждый кусок):
- **KubernetesExecutor** — эластичность и изоляция задач (см. Q18)
- **PostgreSQL для metadata** — выдерживает конкурентную нагрузку от Scheduler и воркеров
- **S3/GCS для логов** — поды эфемерны, локально логи не сохранить, нужно внешнее хранилище
- **Secrets backend** (Vault, AWS Secrets Manager) — секреты вне metadata DB
- **Sentry / DataDog** — мониторинг падений задач и алертинг

```bash
helm install airflow apache-airflow/airflow
```

## Q25. (!) Сколько DAG'ов и tasks потянет Airflow?

Жёсткого предела нет — масштаб упирается в выбранный executor и в три узких места ниже. Ориентиры по executor'у:

- **LocalExecutor:** 50–200 DAG'ов, ~100 параллельных tasks (одна машина)
- **CeleryExecutor:** 1000+ DAG'ов, тысячи параллельных tasks (горизонтальное масштабирование воркеров)
- **KubernetesExecutor:** ограничено только ресурсами кластера K8s

**Где обычно упирается** (и почему):
1. **Scheduler** — при тысячах DAG'ов он медленно перечитывает и парсит все файлы, и интервал между сканированиями растёт; запуски начинают опаздывать
2. **Metadata DB** — все компоненты бьют в неё запросами; без индексов и регулярного vacuum она становится бутылочным горлышком
3. **Сеть** — для распределённых executor'ов трафик между Scheduler, брокером и воркерами

**Решение на больших масштабах:** DAG'и **шардируют по нескольким инстансам Airflow** — каждый инстанс со своим Scheduler и БД обслуживает часть пайплайнов, снимая нагрузку с единого Scheduler.

## Q26. Какие best practices для production-DAG?

Большинство правил сводятся к одному принципу: DAG должен **переживать перезапуск без вреда**, потому что Airflow по своей природе перезапускает задачи (retries, backfill, ручной rerun).

1. **Идемпотентность** — повторный запуск за тот же период даёт тот же результат без дублей; основа всего остального
2. **Атомарность** — task делает ровно одну вещь, чтобы при падении перезапустить только её, а не весь пайплайн
3. **Не импортируй тяжёлые библиотеки на верхнем уровне DAG** — Scheduler парсит файл при каждом сканировании, и тяжёлые импорты замедляют весь scheduling
4. **Конфигурацию — в Variables/Connections**, а не в код, чтобы менять значения без правки и редеплоя DAG
5. **Pools** — ограничивают параллелизм к общему ресурсу (БД, внешний API), чтобы пайплайн не положил его всплеском запросов
6. **Tags** — для навигации и фильтрации в UI (`tags=['etl', 'critical']`)
7. **Retries** — задавать в `default_args`, чтобы временный сбой (сеть, таймаут) не валил весь run
8. **SLA** — алерт, если task не уложился в срок (раннее обнаружение проблем)
9. **Тестируй DAG'и** — `pytest` ловит ошибки парсинга и битые зависимости до деплоя
10. **CI/CD** — деплой DAG'ов через git: версионирование, ревью, откат

## Q27. (!) Чем Airflow отличается от Prefect и Dagster?

| Критерий | Airflow | Prefect | Dagster |
|----------|---------|---------|---------|
| Возраст | 2014 | 2018 | 2018 |
| Статус | Apache top-level | Open-source | Open-source |
| Описание workflow | DAG в Python | Tasks + Flows | Assets |
| Система типов | Нет | Есть | Сильная (PEP 484) |
| Локальная разработка | Сложная | Простая | Простая |
| UI | Хороший | Современный | Современный |
| Распространённость | Доминирует | Растёт | Растёт |

Главное различие — в **модели описания пайплайна**: Airflow мыслит задачами в DAG (императивно: «выполни шаги в таком порядке»), Dagster — *ассетами* (декларативно: «какие данные должны существовать»), Prefect — гибкими flow с акцентом на удобство разработки и динамику.

**Итог:**
- **Airflow** — стандарт де-факто, огромное сообщество и экосистема провайдеров, но тяжелее в локальной разработке
- **Prefect / Dagster** — моложе и удобнее локально (проще писать и тестировать), но меньше экосистема

**Эмпирическое правило:** для нового проекта Prefect/Dagster часто берут ради скорости разработки; в enterprise по-прежнему доминирует Airflow — из-за зрелости, поддержки и широкой совместимости.

## Q28. Какие минусы у Airflow?

Большинство недостатков — следствие его тяжеловесной батч-архитектуры: мощно для крупных регулярных пайплайнов, но громоздко для всего остального.

1. **Медленная локальная разработка** — чтобы протестировать DAG, нужно поднять весь Airflow (БД, scheduler, executor); цикл правка→проверка долгий
2. **Тяжёлый для мелких задач** — ради простого скрипта приходится держать metadata DB, scheduler, executor и web UI
3. **Связанность кода с Airflow API** — задачи завязаны на контекст Airflow (`context`, XCom), поэтому их трудно покрыть обычными unit-тестами в изоляции
4. **Лимит XCom** — не годится для передачи больших данных между задачами (см. Q19)
5. **Оверхед парсинга DAG** — Scheduler перечитывает все файлы, и при сотнях DAG'ов scheduling замедляется (см. Q25)
6. **Масштабирование сенсоров** — `poke`-режим занимает воркеры на всё ожидание (см. Q23)
7. **Только batch** — нет модели потоковой обработки в реальном времени
8. **`execution_date` vs `logical_date`** — историческая двойственность имени стабильно путает (см. Q14)
9. **Болезненные обновления** — мажорные версии меняют API и могут ломать существующие DAG'и

**Итог:** именно из-за этих минусов (особенно неудобной разработки) для новых проектов часто выбирают Prefect или Dagster; Airflow при этом остаётся стандартом в enterprise.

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
