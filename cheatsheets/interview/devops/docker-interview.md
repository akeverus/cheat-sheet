---
title: "Вопросы на собеседовании: Docker"
description: "Вопросы и ответы по Docker: контейнеры, образы, Dockerfile, multi-stage сборка, Compose, тома, сети, безопасность, оптимизация для Java/Spring Boot."
tags:
  - interview
  - devops
  - docker-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Docker"
  - "Docker interview"
  - "Docker собеседование"
prerequisites:
  - "[[docker-basics]]"
next: []
updated: "2026-05-08"
---
# Вопросы на собеседовании: `Docker`

Вопросы и ответы по `Docker`: контейнеры, образы, `Dockerfile`, `multi-stage` сборка, `Compose`, тома, сети, безопасность, оптимизация для `Java` / `Spring Boot`.

**`Docker`** – платформа для разработки, доставки и запуска приложений в контейнерах. Контейнеры изолируют приложения, которые используют ядро среды Docker Engine. На Linux Engine может работать непосредственно на хосте. На macOS Docker Desktop запускает Linux-контейнеры внутри виртуальной машины. `Docker` стал стандартом де-факто для упаковки и доставки приложений в [микросервисной архитектуре](../architecture/microservices-interview.md) и является основой для оркестраторов вроде [Kubernetes](kubernetes-interview.md).

Примеры по умолчанию относятся к Linux-контейнерам на Docker Engine 29.8.2 и командам `docker compose`. В отдельных примерах явно указаны Spring Boot, Docker Desktop или Swarm.

## Полезные ссылки

### Официальная документация

- [Docker Documentation](https://docs.docker.com/) — официальная документация
- [Dockerfile reference](https://docs.docker.com/reference/dockerfile/) – спецификация инструкций `Dockerfile`
- [Docker Compose reference](https://docs.docker.com/reference/compose-file/) – спецификация `docker-compose.yml`
- [Dockerizing a Spring Boot Application](https://www.baeldung.com/dockerizing-spring-boot-application) — контейнеризация `Spring Boot`
- [Creating Docker Images with Spring Boot](https://www.baeldung.com/spring-boot-docker-images) — `Buildpacks` и layered jars
- [Reusing Docker Layers with Spring Boot](https://www.baeldung.com/docker-layers-spring-boot) — оптимизация слоёв

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы Docker**
- [Q1. (!) Что такое контейнер `Docker` и чем он отличается от виртуальной машины?](#q1--что-такое-контейнер-docker-и-чем-он-отличается-от-виртуальной-машины)
- [Q2. (!) Из каких компонентов состоит архитектура `Docker`?](#q2--из-каких-компонентов-состоит-архитектура-docker)
- [Q3. (!) Что такое `Docker Image` и из чего он состоит?](#q3--что-такое-docker-image-и-из-чего-он-состоит)
- [Q4. В чём разница между `Docker Image` и `Docker Layer`?](#q4-в-чём-разница-между-docker-image-и-docker-layer)
- [Q5. (!) Что такое `Docker Namespace` и `Cgroups`?](#q5--что-такое-docker-namespace-и-cgroups)
- [Q6. (!) Опишите жизненный цикл контейнера `Docker`](#q6--опишите-жизненный-цикл-контейнера-docker)

**Dockerfile**
- [Q7. (!) Какие основные инструкции `Dockerfile` вы знаете?](#q7--какие-основные-инструкции-dockerfile-вы-знаете)
- [Q8. (!) В чём разница между `CMD` и `ENTRYPOINT`?](#q8--в-чём-разница-между-cmd-и-entrypoint)
- [Q9. В чём разница между `COPY` и `ADD`?](#q9-в-чём-разница-между-copy-и-add)
- [Q10. (!) Что такое `multi-stage` сборка и зачем она нужна?](#q10--что-такое-multi-stage-сборка-и-зачем-она-нужна)
- [Q11. Как оптимизировать порядок слоёв в `Dockerfile` для кэширования?](#q11-как-оптимизировать-порядок-слоёв-в-dockerfile-для-кэширования)
- [Q12. Что такое `.dockerignore` и зачем он нужен?](#q12-что-такое-dockerignore-и-зачем-он-нужен)

**Docker и Java / Spring Boot**
- [Q13. (!) Как контейнеризировать `Spring Boot` приложение?](#q13--как-контейнеризировать-spring-boot-приложение)
- [Q14. Что такое `Spring Boot Layered Jars` и как они оптимизируют `Docker`-образы?](#q14-что-такое-spring-boot-layered-jars-и-как-они-оптимизируют-docker-образы)
- [Q15. Что такое `Cloud Native Buildpacks` и `Jib`?](#q15-что-такое-cloud-native-buildpacks-и-jib)
- [Q16. Как передать `Spring Profile` при запуске контейнера?](#q16-как-передать-spring-profile-при-запуске-контейнера)

**Команды и Registry**
- [Q17. Какие основные команды `Docker CLI` вы используете?](#q17-какие-основные-команды-docker-cli-вы-используете)
- [Q18. Что такое `Docker Registry` и `Docker Hub`?](#q18-что-такое-docker-registry-и-docker-hub)
- [Q19. Как экспортировать и импортировать `Docker`-образы?](#q19-как-экспортировать-и-импортировать-docker-образы)
- [Q20. Можно ли удалить контейнер в состоянии `PAUSED`?](#q20-можно-ли-удалить-контейнер-в-состоянии-paused)

**Volumes и хранение данных**
- [Q21. (!) Какие типы хранения данных поддерживает `Docker`?](#q21--какие-типы-хранения-данных-поддерживает-docker)
- [Q22. Где физически хранятся `Docker Volumes`?](#q22-где-физически-хранятся-docker-volumes)
- [Q23. При каких обстоятельствах теряются данные контейнера?](#q23-при-каких-обстоятельствах-теряются-данные-контейнера)

**Сети Docker**
- [Q24. (!) Какие сетевые драйверы поддерживает `Docker`?](#q24--какие-сетевые-драйверы-поддерживает-docker)
- [Q25. Как контейнеры общаются между собой и с хостом?](#q25-как-контейнеры-общаются-между-собой-и-с-хостом)
- [Q26. В чём разница между `expose` и `ports` в `Docker Compose`?](#q26-в-чём-разница-между-expose-и-ports-в-docker-compose)

**Docker Compose**
- [Q27. (!) Что такое `Docker Compose` и как он работает?](#q27--что-такое-docker-compose-и-как-он-работает)
- [Q28. В чём разница между `docker compose up`, `run` и `start`?](#q28-в-чём-разница-между-docker-compose-up-run-и-start)
- [Q29. Как управлять порядком запуска сервисов в `Compose`?](#q29-как-управлять-порядком-запуска-сервисов-в-compose)
- [Q30. Что такое `Docker Compose Support` в `Spring Boot 3`?](#q30-что-такое-docker-compose-support-в-spring-boot-3)

**Безопасность**
- [Q31. (!) Какие практики безопасности `Docker` вы знаете?](#q31--какие-практики-безопасности-docker-вы-знаете)
- [Q32. Как запускать контейнеры от непривилегированного пользователя?](#q32-как-запускать-контейнеры-от-непривилегированного-пользователя)
- [Q33. Как управлять секретами в `Docker`?](#q33-как-управлять-секретами-в-docker)

**Политики перезапуска и ресурсы**
- [Q34. (!) Какие политики перезапуска контейнеров существуют?](#q34--какие-политики-перезапуска-контейнеров-существуют)
- [Q35. Как ограничить ресурсы контейнера (`CPU`, память)?](#q35-как-ограничить-ресурсы-контейнера-cpu-память)
- [Q36. Сколько контейнеров можно запустить на одном хосте?](#q36-сколько-контейнеров-можно-запустить-на-одном-хосте)

**Логирование и отладка**
- [Q37. Как работает логирование в `Docker`?](#q37-как-работает-логирование-в-docker)
- [Q38. (!) Как отлаживать проблемы с контейнером?](#q38--как-отлаживать-проблемы-с-контейнером)

**BuildKit и продвинутая сборка**
- [Q39. (!) Что такое `Docker BuildKit` и чем он лучше классического builder?](#q39--что-такое-docker-buildkit-и-чем-он-лучше-классического-builder)
- [Q40. Чем кэш сборки в registry отличается от `RUN --mount=type=cache`?](#q40-как-использовать-кэш-сборки-уровня-registry-cache-mounts)
- [Q41. Как сканировать `Docker`-образ на уязвимости?](#q41-как-сканировать-docker-образ-на-уязвимости)

---

## Q1. (!) Что такое контейнер `Docker` и чем он отличается от виртуальной машины?

```text
Linux-сервер запускает два экземпляра одного приложения. В первом варианте каждый экземпляр работает в отдельной VM со своей гостевой Linux-системой. Во втором оба запущены через Docker Engine на этом сервере. Какие ресурсы изолированы и какое ядро исполняет системные вызовы в каждом варианте?
```

```mermaid
graph TB
    S[Linux-сервер] --> A[Два экземпляра через гипервизор]
    S --> B[Два экземпляра через Docker Engine]
```

**Контейнер Docker** – экземпляр образа со своим состоянием и конфигурацией. При запуске в нём работает один или несколько процессов. Linux-контейнеры используют ядро среды, в которой запущен Docker Engine. У виртуальной машины своё гостевое ядро. Например, на macOS Docker Desktop запускает Linux-контейнеры внутри Linux VM, и они разделяют ядро этой VM.

| Критерий | Контейнер | Виртуальная машина |
|---|---|---|
| Изоляция | Процессы изолируются средствами общего ядра | Гостевая среда изолируется гипервизором |
| Ядро | Общее для контейнеров в одной среде | Собственное гостевое ядро |
| Запуск | Запуск процессов приложения | Запуск гостевой системы и приложения |
| Ресурсы | Зависят от образа, нагрузки и лимитов | Дополнительно нужны ресурсы гостевой системы |

```mermaid
graph TB
    subgraph "Виртуальная машина"
        HW1[Hardware] --> HV[Hypervisor]
        HV --> VM1[Guest OS + App 1]
        HV --> VM2[Guest OS + App 2]
    end
    subgraph "Контейнеры"
        HW2[Hardware] --> OS[Host OS + Docker Engine]
        OS --> C1[App 1 + Libs]
        OS --> C2[App 2 + Libs]
        OS --> C3[App 3 + Libs]
    end
```

**Главный компромисс.** Общее ядро позволяет запускать приложения без отдельной гостевой системы для каждого экземпляра. Уязвимость общего ядра может затронуть несколько контейнеров. Для выполнения недоверенного кода отдельная VM даёт дополнительную границу изоляции. Время запуска и плотность сравнивают на своей нагрузке.

## Q2. (!) Из каких компонентов состоит архитектура `Docker`?

```text
На ноутбуке выбран Docker context, который указывает на Linux-сервер. Образ registry.example.com/demo/web:1.0 есть только в registry. С ноутбука запускают docker run этого образа. Кто принимает команду, скачивает образ и запускает процесс?
```

```mermaid
graph LR
    L[Ноутбук] --- S[Удалённый Linux-сервер]
    S --- R[Registry с образом demo]
```

`Docker` устроен по **клиент-серверной модели**: вы вводите команды в CLI (клиент), а всю работу выполняет фоновый демон (сервер). Это разделение позволяет управлять `Docker` удалённо — клиент и демон могут быть на разных машинах.

Три основных компонента:

```mermaid
graph LR
    CLI[Docker CLI<br/>клиент] -->|REST API| D[Docker Daemon<br/>dockerd]
    D --> IMG[Images]
    D --> CONT[Containers]
    D --> NET[Networks]
    D --> VOL[Volumes]
    D -->|pull/push| REG[Registry<br/>Docker Hub / Harbor]
```

1. **`Docker Client`** (`docker` CLI) — командная строка, отправляет запросы к демону через `REST API` (unix-сокет `/var/run/docker.sock` или TCP).
2. **`Docker Daemon`** (`dockerd`) — серверный процесс, управляет образами, контейнерами, сетями, томами. Использует `containerd` для управления жизненным циклом контейнеров и `runc` для их запуска.
3. **`Docker Registry`** – хранилище образов. Публичный: `Docker Hub`. Приватные: `Harbor`, `ECR`, `Artifact Registry`, `Nexus`, `GitLab Registry`.

**Цепочка запуска контейнера.** При стандартной конфигурации `dockerd` передаёт управление жизненным циклом в `containerd`. Его shim запускает OCI runtime (обычно `runc`) для создания и запуска процесса контейнера. По умолчанию при штатном завершении демон останавливает запущенные контейнеры. Опция `live-restore` позволяет Linux-контейнерам продолжать работу при недоступности демона при соблюдении условий совместимости.

[Docker Engine – live restore](https://docs.docker.com/engine/daemon/live-restore/)

## Q3. (!) Что такое `Docker Image` и из чего он состоит?

```text
Образ demo:v1 собран из alpine:3.22 с COPY app.sh /app.sh и CMD ["sh", "/app.sh"]. Для v2 изменили только CMD. Для v1 отдельно выполнили docker create. Какие данные относятся к слоям образа, конфигурации и экземпляру контейнера?
```

```mermaid
graph LR
    A[alpine:3.22] --> B[demo:v1]
    A --> C[demo:v2 с другим CMD]
    B --> D[docker create demo:v1]
```

**Docker Image** – неизменяемый шаблон для создания контейнеров: код приложения, зависимости, runtime, метаданные. Ссылка по тегу, например `nginx:1.24`, может со временем указывать на другой манифест. Digest фиксирует содержимое манифеста.

Файловая система образа состоит из **слоёв (layers)**. `FROM` начинает стадию со слоями базового образа, а инструкции вроде `COPY` и `RUN` добавляют изменения файловой системы. Слои только для чтения. Образы с общими слоями могут переиспользовать их в локальном хранилище.

```mermaid
graph TB
    L1["Слои базового образа"] --> L2["Слой зависимостей"]
    L2 --> L3["Слой приложения"]
    L3 -.-> CFG["Конфигурация образа: CMD / ENTRYPOINT"]
    L3 --> RW["Writable Container Layer<br/>(создаётся для экземпляра)"]
    style RW fill:#f9f,stroke:#333
```

**Рекомендация для `Java`.** Тег базового образа может указывать на разные версии со временем. Для фиксации содержимого используйте digest. При многостадийной сборке в финальный образ можно перенести только JAR и запустить его на JRE. Экономия зависит от состава обоих образов.

## Q4. В чём разница между `Docker Image` и `Docker Layer`?

Образ содержит конфигурацию запуска и упорядоченный набор слоёв файловой системы. Каждый слой описывает добавленные, изменённые и удалённые файлы относительно предыдущего состояния.

```dockerfile
# В контексте есть читаемый app.sh без бита исполнения.
FROM alpine:3.22
COPY app.sh /app.sh
RUN chmod +x /app.sh
CMD ["/bin/sh", "/app.sh"]
```

`FROM` наследует слои Alpine. `COPY` добавляет файл, а `RUN` меняет его права. `CMD` записывает команду по умолчанию в конфигурацию образа.

При создании контейнера поверх read-only-слоёв образа надстраивается тонкий **writable-слой** контейнера. Работает он по принципу `Copy-on-Write`: пока файл не меняется, контейнер читает его из общего нижнего слоя; при первой записи файл копируется наверх и правится уже в копии. Так десятки контейнеров из одного образа делят неизменные слои и тратят место только на свои изменения.

**Полезная команда:** `docker history <image>` показывает историю образа, включая записи инструкций, изменивших только конфигурацию. Состав слоёв файловой системы можно посмотреть через `docker image inspect --format '{{json .RootFS.Layers}}' <image>`.

## Q5. (!) Что такое `Docker Namespace` и `Cgroups`?

```text
Два Linux-контейнера имеют отдельные PID namespaces. Один запущен с --cpus=2 и --memory=512m. Какой механизм влияет на вывод ps, а какой задаёт квоту CPU и лимит памяти?
```

Это два механизма ядра Linux. **Namespaces** задают, какие представления системных ресурсов видит процесс. **Cgroups** объединяют процессы для учёта и управления ресурсами.

**Namespaces** — изоляция видимости ресурсов (каждый контейнер думает, что он один на машине):

| Namespace | Что изолирует |
|---|---|
| `PID` | Процессы (контейнер видит только свои) |
| `Network` | Сетевой стек (свои интерфейсы, IP, порты) |
| `Mount` | Файловая система |
| `UTS` | Hostname |
| `IPC` | Очереди сообщений, семафоры |
| `User` | UID/GID (маппинг пользователей) |

**Cgroups** (Control Groups) — ограничение потребления ресурсов:
- `CPU` — лимит процессорного времени (`--cpus=2`)
- Память — лимит RAM (`--memory=512m`)
- Disk I/O — ограничение скорости чтения/записи

**Пример.** PID namespace ограничивает видимость процессов, а лимит CPU в cgroup сдерживает потребление процессорного времени. В [Kubernetes](kubernetes-interview.md) планировщик выбирает узел с учётом `requests` из спецификации пода. На Linux runtime обычно использует cgroups для применения `limits`. Запрос CPU при конкуренции также влияет на вес контейнера.

[Управление ресурсами в Kubernetes](https://kubernetes.io/docs/concepts/configuration/manage-resources-containers/)

## Q6. (!) Опишите жизненный цикл контейнера `Docker`

```text
Docker Engine 29.8.2, Linux. Контейнер создан отдельно, restart policy = no. PID 1 получает сигналы напрямую, сигнал остановки по умолчанию. При docker stop -t 5 процесс ещё работает на пятой секунде. Контейнер удаляют отдельно. Какие состояния и сигналы ожидаются?
```

```mermaid
graph LR
    A[docker create] --> B[docker start]
    B --> C[docker stop с ожиданием 5 секунд]
    C --> D[docker rm после остановки]
```

Контейнер может менять состояние при вызове команды и при завершении главного процесса. В состоянии `exited` сохраняются метаданные и writable-слой. После удаления контейнера этого экземпляра в Docker уже нет.

```mermaid
stateDiagram-v2
    [*] --> Created: docker create
    Created --> Running: docker start
    Running --> Paused: docker pause
    Paused --> Running: docker unpause
    Running --> Stopped: docker stop или выход процесса
    Stopped --> Running: docker start
    Stopped --> Deleted: docker rm
    Running --> Deleted: docker rm -f
    Created --> Deleted: docker rm
```

| Состояние | Описание |
|---|---|
| `Created` | Контейнер создан, но не запущен |
| `Running` | Работает со всеми процессами |
| `Paused` | На Linux процессы заморожены через cgroup freezer |
| `Stopped` / `Exited` | Главный процесс завершился (с кодом выхода) |
| `Deleted` | Контейнер удалён вместе со своим writable-слоем |

**Ключевые переходы.** `docker run` создаёт и запускает контейнер. При `docker stop` Docker отправляет сигнал остановки главному процессу. По умолчанию это `SIGTERM`. Сигнал можно выбрать через `STOPSIGNAL`, параметр `--stop-signal` при создании контейнера или `docker stop --signal`. Если контейнер ещё работает по истечении таймаута, Docker отправляет `SIGKILL`. При отсутствии настройки Docker по умолчанию ждёт 10 секунд для Linux-контейнеров и 30 секунд для Windows-контейнеров. [Docker stop](https://docs.docker.com/reference/cli/docker/container/stop/)

**Почему это важно для Java.** При exec-форме `ENTRYPOINT` JVM может получать сигнал напрямую. В Spring Boot 3.5 плавная остановка встроенного веб-сервера включена по умолчанию. Если для фазы остановки задано 20 секунд, а Docker ждёт только 10 секунд, запрос, который ещё выполняется через 10 секунд, может быть прерван. Настройте внешний таймаут с запасом на все фазы остановки. Обработку незавершённых фоновых задач и повторную доставку сообщений проектируйте отдельно. [Spring Boot 3.5 Graceful Shutdown](https://docs.spring.io/spring-boot/3.5/reference/web/graceful-shutdown.html)

## Q7. (!) Какие основные инструкции `Dockerfile` вы знаете?

```dockerfile
# Docker Engine 29.8.2, BuildKit. В базовом образе нет /demo.
# В корне контекста есть app.txt. Аргументы сборки не переопределены.
# Где окажется файл, какие переменные увидит процесс при запуске
# без -e и будет ли опубликован порт при запуске без -p и -P?
FROM alpine:3.22
ARG BUILD_MODE=release
ENV APP_MODE=${BUILD_MODE}
WORKDIR /demo
COPY app.txt payload.txt
EXPOSE 8080
```

`Dockerfile` описывает сборку образа. `FROM` начинает стадию с базового образа или с пустой файловой системы при `FROM scratch`. `RUN`, `COPY` и `ADD` могут менять файловую систему. `WORKDIR` задаёт рабочий каталог и создаёт его при необходимости.

| Инструкция | Назначение | Пример |
|---|---|---|
| `FROM` | Базовый образ | `FROM eclipse-temurin:17-jre-alpine` |
| `WORKDIR` | Рабочий каталог | `WORKDIR /app` |
| `COPY` | Копирование файлов | `COPY target/*.jar app.jar` |
| `ADD` | Копирование + распаковка tar / загрузка URL | `ADD archive.tar.gz /app/` |
| `RUN` | Выполнение команды при сборке | `RUN mkdir -p /app/cache` |
| `ENV` | Переменная окружения | `ENV JAVA_TOOL_OPTIONS="-Xmx512m"` |
| `ARG` | Аргумент сборки (только build-time) | `ARG JAR_FILE=app.jar` |
| `EXPOSE` | Декларация порта (документация) | `EXPOSE 8080` |
| `CMD` | Команда по умолчанию | `CMD ["java", "-jar", "app.jar"]` |
| `ENTRYPOINT` | Точка входа по умолчанию | `ENTRYPOINT ["java", "-jar"]` |
| `USER` | Пользователь для запуска | `USER 1001` |
| `HEALTHCHECK` | Проверка здоровья | `HEALTHCHECK CMD curl -f http://localhost:8080/actuator/health` |
| `LABEL` | Метаданные образа | `LABEL maintainer="team@company.com"` |
| `VOLUME` | Декларация точки монтирования | `VOLUME /data` |

`CMD`, `ENTRYPOINT`, `ENV`, `EXPOSE` и `LABEL` обновляют конфигурацию образа. В примере `WORKDIR` создаёт `/demo`, а `COPY` берёт `app.txt` из корня контекста и пишет в `/demo/payload.txt`. При запуске контейнера рабочим каталогом остаётся `/demo`. В окружении процесса будет `APP_MODE=release`. Сам `BUILD_MODE` доступен при сборке и отдельно в окружение контейнера не попадает. `EXPOSE 8080` записывает сведения о порте. Публикация требует `-p` или `-P`. [Dockerfile reference](https://docs.docker.com/reference/dockerfile/#workdir)

## Q8. (!) В чём разница между `CMD` и `ENTRYPOINT`?

`CMD` задаёт команду по умолчанию, если у образа нет точки входа. С `ENTRYPOINT` в exec-форме удобно задавать через `CMD` аргументы по умолчанию. Аргументы после имени образа в `docker run` заменяют `CMD`, а `--entrypoint` позволяет заменить саму точку входа.

```dockerfile
# Образ myapp содержит Java и app.jar. Точки входа и команды в exec-форме.
# Сравните docker run myapp и docker run myapp --server.port=9090.
ENTRYPOINT ["java", "-jar", "app.jar"]
CMD ["--spring.profiles.active=prod"]
```

При обычном `docker run myapp` приложение получает аргумент `--spring.profiles.active=prod`. При `docker run myapp --server.port=9090` после имени JAR передаётся только новый аргумент приложения. Чтобы сохранить профиль, его нужно указать снова.

Для Linux-контейнера shell-форма `ENTRYPOINT`, например `ENTRYPOINT java -jar app.jar`, выполняется через оболочку и игнорирует `CMD` и аргументы после имени образа. С exec-формой `ENTRYPOINT` обычно сочетают exec-форму `CMD`, чтобы точка входа получила аргументы напрямую. Если для инициализации нужен скрипт-обёртка, завершите его через `exec java -jar app.jar "$@"`. Тогда JVM заменит оболочку и сможет получить сигнал остановки напрямую, если скрипт был PID 1. Настройки и бюджет остановки разобраны в Q6 и Q38.

[Dockerfile reference – CMD и ENTRYPOINT](https://docs.docker.com/reference/dockerfile/#understand-how-cmd-and-entrypoint-interact)

## Q9. В чём разница между `COPY` и `ADD`?

```dockerfile
# Dockerfile frontend 1.x. Сравните две отдельные сборки с пустым /app.
# bundle.tar.gz в контексте содержит файл readme.txt.
# В третьем запуске тот же архив доступен через HTTPS без --unpack.
COPY bundle.tar.gz /app/
# Во второй сборке вместо COPY:
ADD bundle.tar.gz /app/
```

`COPY` переносит файлы как есть. `ADD` дополнительно умеет распаковывать локальные tar-архивы и получать данные из HTTP URL или Git-репозитория.

| Источник | Поведение |
|---|---|
| Файл из контекста сборки | `COPY` и `ADD` копируют его в образ |
| Другой этап сборки, именованный контекст или образ | `COPY --from` копирует выбранный путь |
| Локальный tar-архив | `COPY` копирует архив. `ADD` по умолчанию распаковывает его, если содержимое имеет поддерживаемый формат |
| Tar-архив по HTTP URL | `ADD` по умолчанию сохраняет архив. Для распаковки используйте `ADD --unpack=true` с синтаксисом Dockerfile 1.17+ |

Если приложение само читает локальный архив, выберите `COPY bundle.tar.gz /app/`. Если сборке нужны его файлы, `ADD bundle.tar.gz /app/` извлечёт их. Для артефакта по HTTP можно закрепить ожидаемые байты через `ADD --checksum=sha256:<digest> ...` (синтаксис Dockerfile 1.6+). При несовпадении хеша сборка завершится ошибкой.

[Dockerfile reference – ADD](https://docs.docker.com/reference/dockerfile/#add), [Dockerfile reference – COPY](https://docs.docker.com/reference/dockerfile/#copy)

## Q10. (!) Что такое `multi-stage` сборка и зачем она нужна?

```text
Проект Spring Boot собирается на Java 17. В контексте есть исходники и исполняемый Gradle Wrapper. bootJar выдаёт build/libs/app.jar. Итоговый образ должен запускать JAR на JRE и не требовать Gradle. Что переносится между стадиями, если финальная начинается с отдельного FROM?
```

Каждый `FROM` начинает отдельную стадию. В примере первая стадия собирает Spring Boot JAR с помощью JDK и Gradle, а финальная использует базовый образ с JRE. `COPY --from=builder` переносит только указанный файл. Если же написать `FROM builder` для финальной стадии, она унаследует файловую систему стадии сборки.

В примере приложение собирается на Java 17. В `build.gradle` у задачи `bootJar` задано имя артефакта `app.jar` через `tasks.named('bootJar') { archiveFileName = 'app.jar' }`. Для учебной сборки нужны действующий Wrapper и доступ к репозиториям зависимостей.

```dockerfile
FROM eclipse-temurin:17-jdk-alpine AS builder
WORKDIR /app
COPY . .
RUN ./gradlew --no-daemon bootJar

FROM eclipse-temurin:17-jre-alpine AS runtime
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
WORKDIR /app
COPY --from=builder /app/build/libs/app.jar ./app.jar
USER appuser
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Финальный образ содержит свою базу, JAR и файлы, созданные в стадии runtime. Исходники, Gradle и JDK из стадии сборки остаются вне этого образа. Промежуточные результаты могут храниться в кэше сборщика. В BuildKit при `docker build --target runtime .` обрабатываются стадии, от которых зависит `runtime`. Если тесты вынесены в отдельную стадию и `runtime` от неё не зависит, CI должен запускать её отдельно.

[Docker Docs – многостадийная сборка](https://docs.docker.com/build/building/multi-stage/)

## Q11. Как оптимизировать порядок слоёв в `Dockerfile` для кэширования?

```text
Две последовательные сборки BuildKit на одном builder. Первая успешна и её кэш доступен. Изменился только src/Main.java. Тег базы по-прежнему указывает на тот же digest, Gradle Wrapper и файлы сборки не менялись. Какие шаги повторятся и откуда могут взяться скачанные зависимости?
```

Размещайте редко меняющиеся входы перед часто меняющимися. В линейной стадии изменение файлов, которые читает `COPY`, обычно приводит к промаху для этого шага и его зависимых шагов. У независимой стадии своя цепочка зависимостей.

Пример для простого Gradle-проекта с Groovy DSL и Gradle Wrapper:

```dockerfile
# syntax=docker/dockerfile:1
FROM eclipse-temurin:17-jdk-alpine AS builder
WORKDIR /app
COPY gradlew build.gradle settings.gradle ./
COPY gradle/ gradle/
COPY src/ src/
RUN --mount=type=cache,target=/root/.gradle ./gradlew --no-daemon bootJar
```

После правки файла в `src/` BuildKit может переиспользовать предыдущие шаги копирования, но снова запустит `bootJar`. Gradle сможет взять уже скачанные артефакты из кэшируемого каталога, если кэш сохранился и содержит нужные версии. На новом сборщике кэш может быть пустым, поэтому сборка должна работать и с загрузкой зависимостей с нуля. Для проекта с `gradle.properties`, `buildSrc` или несколькими модулями добавьте соответствующие входы. О переносе кэша между сборщиками см. Q39–Q40.

[Docker Docs – оптимизация кэша](https://docs.docker.com/build/cache/optimize/)

## Q12. Что такое `.dockerignore` и зачем он нужен?

```text
Запуск из корня проекта: docker build -f docker/prod.Dockerfile .
Там же есть .git, .env, build/ и src/. Dockerfile делает COPY . .
Корневой .dockerignore исключает .env. Рядом с Dockerfile есть docker/prod.Dockerfile.dockerignore, который исключает только build/. Какой набор правил применится?
```

`.dockerignore` исключает пути из контекста сборки. Для `docker build -f docker/prod.Dockerfile .` корень контекста – каталог `.`, а файл `docker/prod.Dockerfile.dockerignore`, если он существует, имеет приоритет над корневым `.dockerignore`. BuildKit может передавать только необходимые файлы, поэтому оценка «каждый раз отправляется весь каталог» для него слишком широкая.

Пример для сборки с Gradle из исходников, как в Q10:

```text
.git
.idea
.gradle/
build/
.env
```

В приведённом наборе правил `COPY . .` пропустит `build/` и `.env`. В условии выше действует только файл рядом с Dockerfile, поэтому он исключит `build/` и оставит `.env` доступным для копирования. Проверьте каждый отдельный контекст. Если вариант Q14 для Gradle копирует готовый JAR из `build/libs/`, измените правило для этой сборки или поместите артефакт в разрешённый каталог. Секреты, нужные команде при сборке, передавайте через временные монтирования BuildKit (см. Q39).

[Docker Docs – контекст сборки и .dockerignore](https://docs.docker.com/build/concepts/context/#dockerignore-files)

## Q13. (!) Как контейнеризировать `Spring Boot` приложение?

```text
Команда упаковывает приложение Spring Boot 3.5 на Java 17 для трёх проектов. Первому нужен собственный набор системных пакетов и явный контроль стадий сборки. Второй должен использовать утверждённый Paketo builder, и его агент подключён к Docker daemon. Третий использует обычную Java-сборку. Его агент имеет JDK и авторизованный доступ к registry, Docker daemon недоступен. Какой подход выбрать в каждом случае?
```

Есть три основных подхода, и выбор между ними — это компромисс между контролем и удобством. `Dockerfile` даёт полный контроль, но его надо писать и поддерживать; `Buildpacks` и `Jib` собирают образ без `Dockerfile`, но навязывают свои соглашения.

**1. Dockerfile с multi-stage сборкой** – максимальный контроль над содержимым образа. Имя артефакта `app.jar` задаётся в `bootJar`, как в Q10:
```dockerfile
FROM eclipse-temurin:17-jdk-alpine AS builder
WORKDIR /app
COPY . .
RUN ./gradlew bootJar --no-daemon -x test

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/build/libs/app.jar ./app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

**2. Spring Boot Buildpacks** (без `Dockerfile`, нужен доступ к Docker daemon):
```bash
./gradlew bootBuildImage --imageName=myapp:1.0
# или Maven:
./mvnw spring-boot:build-image -Dspring-boot.build-image.imageName=myapp:1.0
```

**3. Google Jib** (без `Dockerfile`, для публикации напрямую в registry Docker daemon не нужен):
```groovy
// build.gradle
plugins {
    id 'com.google.cloud.tools.jib' version '3.4.0'
}
jib {
    from { image = 'eclipse-temurin:17-jre-alpine' }
    to { image = 'registry.example.com/myapp:1.0' }
}
```

Подробнее о сборке и деплое образов — в [вопросах по CI/CD пайплайнам](../cicd/pipeline-design-interview.md).

## Q14. Что такое `Spring Boot Layered Jars` и как они оптимизируют `Docker`-образы?

```text
Две сборки Spring Boot 3.5 с одинаковой базой. Архив содержит индекс слоёв, подключён модуль tools, встроенного launch script нет. Между версиями изменился только класс приложения. Загрузчик, зависимости без SNAPSHOT и остальные файлы совпадают побайтно. Какие данные пересоберутся и что можно переиспользовать?
```

**Проблема, которую они решают.** Обычный fat-JAR `Spring Boot` – это один монолитный файл, поэтому в `Dockerfile` он ложится одним слоем. При изменении кода меняется JAR и слой с этим файлом, даже если библиотеки внутри прежние. `Layered Jars` (с `Spring Boot 2.3`) разбивают JAR на части по частоте изменения, чтобы каждую можно было положить отдельным Docker-слоем:

| Слой | Содержимое | Частота изменения |
|---|---|---|
| `dependencies` | Внешние библиотеки | Редко |
| `spring-boot-loader` | Загрузчик Spring Boot | Очень редко |
| `snapshot-dependencies` | SNAPSHOT-зависимости | Иногда |
| `application` | Код приложения | Каждый билд |

Пример для Spring Boot 3.5 с включённым индексом слоёв и модулем `spring-boot-jarmode-tools`, без встроенного launch script. Перед сборкой образа подготовьте `target/app.jar` и включите его в контекст.

```dockerfile
FROM eclipse-temurin:17-jre-alpine AS builder
WORKDIR /app
COPY target/app.jar app.jar
RUN java -Djarmode=tools -jar app.jar extract --layers --destination extracted

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /app/extracted/dependencies/ ./
COPY --from=builder /app/extracted/spring-boot-loader/ ./
COPY --from=builder /app/extracted/snapshot-dependencies/ ./
COPY --from=builder /app/extracted/application/ ./
ENTRYPOINT ["java", "-jar", "app.jar"]
```

При правке исходников стадия извлечения обрабатывает новый JAR. В финальном образе неизменившиеся слои могут переиспользоваться. Если получатель уже хранит соответствующие blobs, повторно передавать их при загрузке образа не требуется.

[Spring Boot 3.5 – Dockerfiles](https://docs.spring.io/spring-boot/3.5/reference/packaging/container-images/dockerfiles.html)

## Q15. Что такое `Cloud Native Buildpacks` и `Jib`?

```text
В одном репозитории Java-приложение собирают двумя способами: Spring Boot 3.5 с Paketo builder и Gradle с Jib 3.4.0 в режиме exploded. Зависимости и ресурсы сохранились, изменился один класс. Jib запустили по очереди с задачами jib, jibDockerBuild и jibBuildTar. Доступ к registry и Docker daemon настроен. Кто формирует слои в каждом способе и где искать результат каждой задачи Jib?
```

Оба подхода позволяют собрать образ без `Dockerfile`. Cloud Native Buildpacks (CNB) делегирует упаковку выбранным buildpack’ам. Jib формирует слои Java-приложения из результатов Maven- или Gradle-сборки и добавляет их к базовому образу.

**Cloud Native Buildpacks.** Builder содержит buildpack’и, среду сборки и lifecycle. На этапе detect lifecycle подбирает подходящую группу buildpack’ов. На этапе build они готовят слои и описывают запуск приложения. Lifecycle экспортирует OCI-образ на основе run image. В Spring Boot 3.5 задачи `bootBuildImage` и `spring-boot:build-image` передают архив приложения builder’у и требуют доступа к локальному или удалённому Docker daemon. Выбор JVM и расчёт её памяти зависят от Java buildpack’а, например Paketo.

**Jib.** В типичном режиме `exploded` зависимости, ресурсы и классы упаковываются раздельно. При изменении классов неизменные слои зависимостей можно переиспользовать. Задача Gradle `jib` собирает и отправляет образ напрямую в registry без Docker daemon, `jibBuildTar` сохраняет архив, а `jibDockerBuild` загружает образ в Docker daemon через Docker CLI.

В этом сценарии слои готовят выбранные buildpack’и, а lifecycle CNB экспортирует образ. Gradle-плагин Jib сам раскладывает зависимости, ресурсы и классы. При замене класса меняется слой классов. При неизменных входах и доступном кэше слой зависимостей можно переиспользовать. Результат `jib` ищут в настроенном registry, `jibDockerBuild` загружает его в daemon, выбранный Docker CLI, а `jibBuildTar` по умолчанию пишет `build/jib-image.tar`. Время сборки зависит от кэша, состава слоёв и сети.

Источники: [Cloud Native Buildpacks](https://buildpacks.io/docs/for-app-developers/concepts/), [Spring Boot 3.5 Gradle](https://docs.spring.io/spring-boot/3.5/gradle-plugin/packaging-oci-image.html), [Spring Boot 3.5 Maven](https://docs.spring.io/spring-boot/3.5/maven-plugin/build-image.html), [Jib Gradle](https://raw.githubusercontent.com/GoogleContainerTools/jib/v3.4.0-gradle/jib-gradle-plugin/README.md).

## Q16. Как передать `Spring Profile` при запуске контейнера?

```bash
# Spring Boot 3.5, обработка аргументов приложения включена.
# demo:1.0 имеет ENTRYPOINT ["java", "-jar", "app.jar"].
# Дополнительных источников профиля нет.
docker run -e SPRING_PROFILES_ACTIVE=stage demo:1.0 --spring.profiles.active=prod
```

Профиль задаётся **снаружи, при запуске**, а не зашивается в образ — так один и тот же образ можно гонять в dev, stage и prod. Предпочтительный способ — переменная окружения. Три варианта:

```bash
# 1. Через переменную окружения (рекомендуется)
docker run -e SPRING_PROFILES_ACTIVE=prod myapp:1.0

# 2. Через аргумент приложения при ENTRYPOINT ["java", "-jar", "app.jar"]
docker run myapp:1.0 --spring.profiles.active=prod

# 3. В docker-compose.yml
```

```yaml
services:
  app:
    image: myapp:1.0
    environment:
      - SPRING_PROFILES_ACTIVE=prod
```

Spring Boot читает `SPRING_PROFILES_ACTIVE` как `spring.profiles.active`. Для команды из условия активируется профиль `prod`. При стандартной конфигурации аргумент приложения имеет приоритет над переменной окружения. В примере с `ENTRYPOINT` в exec-форме аргумент после имени образа заменяет `CMD` и добавляется к команде запуска JVM после имени JAR. Если образ запускает приложение через скрипт, скрипт должен передать аргументы приложению. Один и тот же образ можно использовать в разных средах, меняя профиль при запуске. [Spring Boot 3.5 – профили](https://docs.spring.io/spring-boot/3.5/reference/features/profiles.html)

## Q17. Какие основные команды `Docker CLI` вы используете?

```text
Контейнер demo уже работает. Он использует драйвер json-file и в журнале есть как минимум 50 записей stdout/stderr. В образе есть sh. Нужно посмотреть последние 50 записей, запустить команду sh -c 'pwd' в этом экземпляре и затем штатно остановить его. Какие команды решают каждую задачу?
```

```bash
# Управление образами
docker build -t myapp:1.0 .         # сборка образа
docker images                        # список образов
docker rmi myapp:1.0                 # удаление образа
docker pull nginx:1.24               # загрузка из registry
docker push registry.io/myapp:1.0    # публикация в registry

# Управление контейнерами
docker run -d -p 127.0.0.1:8080:8080 myapp:1.0 # запуск в фоне с пробросом порта
docker ps -a                         # все контейнеры
docker logs -f container_id          # логи в реальном времени
docker exec -it container_id sh      # вход в контейнер
docker stop container_id             # остановка (stop signal, затем SIGKILL по таймауту)
docker rm container_id               # удаление

# Информация и очистка
docker inspect container_id          # JSON-метаданные
docker stats                         # использование ресурсов
docker system prune -a               # очистка Docker-хоста, только после проверки списка ресурсов
docker system df                     # использование диска
```

В условии `docker logs --tail 50 demo` показывает последние доступные строки журнала `json-file`. Команда `docker exec demo sh -c 'pwd'` запускает проверку внутри работающего `demo`, после неё `docker stop demo` инициирует штатную остановку. При удалённом драйвере без поддержки чтения и выключенном dual logging команда `docker logs` может вернуть ошибку. Тогда записи ищут в настроенном хранилище. См. Q37. [Docker Engine, dual logging](https://docs.docker.com/engine/logging/dual-logging/)

Флаги `docker ps`: `-a` — все (включая остановленные), `-q` — только ID, `--filter "status=exited"` — фильтр, `--format` — кастомный вывод.

`docker system prune -a` также удаляет остановленные контейнеры, неиспользуемые сети и кэш сборки. Без `--volumes` тома в эту очистку не входят. [Docker – system prune](https://docs.docker.com/reference/cli/docker/system/prune/)

## Q18. Что такое `Docker Registry` и `Docker Hub`?

```text
На сервере есть образ demo:1.0 для linux/amd64. Нужно опубликовать его под тегом registry.example.com/team/demo:1.0. Доступ к registry настроен. Нужно позднее развернуть тот же платформенный образ на другом сервере linux/amd64. Registry позволяет перезаписать тег. После публикации digest манифеста linux/amd64 известен, а сам манифест и указанные в нём blobs остаются доступны. Какие операции и какую ссылку использовать?
```

**Docker Registry** – это сервер для хранения и раздачи образов; команды `docker push` и `docker pull` работают именно с ним. **Docker Hub** – это конкретный публичный registry от `Docker` (используется в обычной конфигурации, если в имени образа не указан хост). Внутри registry образы сгруппированы в репозитории, а версии различаются тегами.

| Тип | Примеры | Использование |
|---|---|---|
| Публичный | `Docker Hub`, `GHCR`, `Quay.io` | Open-source проекты |
| Приватный (облачный) | `ECR`, `Artifact Registry`, `ACR` | Облачные платформы |
| Приватный (self-hosted) | `Harbor`, `Nexus`, `GitLab Registry` | Корпоративная среда |

```bash
# Вход в registry
docker login registry.example.com

# Тегирование и публикация на первом сервере
docker tag demo:1.0 registry.example.com/team/demo:1.0
docker push registry.example.com/team/demo:1.0

# На втором сервере PLATFORM_DIGEST содержит sha256:... манифеста linux/amd64.
docker pull --platform linux/amd64 "registry.example.com/team/demo@${PLATFORM_DIGEST:?set platform manifest digest}"
```

Тег может перейти на новый образ. Digest платформенного манифеста закрепляет манифест и его ссылки на конфигурацию и слои. При развёртывании используйте ту же закреплённую ссылку. Она продолжит работать, пока registry отдаёт манифест и его blobs, а хост поддерживает эту платформу. Если публикация возвращает digest индекса, например для нескольких платформ, получите из индекса digest нужного платформенного манифеста. Один и тот же индекс может дать разные слои на amd64 и arm64. [Docker, pull по digest](https://docs.docker.com/reference/cli/docker/image/pull/#pull-an-image-by-digest-immutable-identifier) · [Различия платформенных и многоплатформенных образов](https://docs.docker.com/build/building/multi-platform/#difference-between-single-platform-and-multi-platform-images)

## Q19. Как экспортировать и импортировать `Docker`-образы?

```text
Два Linux-хоста одной архитектуры без общего registry. На первом есть образ demo:1.0 с несколькими слоями и настроенным ENTRYPOINT. Работающий контейнер demo из этого образа пишет в отдельный том. Что переносится командами save/load и export/import?
```

Образ можно переносить между хостами как обычный файл — через пару `docker save` / `docker load`, без registry. Это удобно для airgap-сред (нет доступа к сети) или быстрой передачи образа на соседнюю машину.

```bash
# Экспорт образа в tar-архив (со всеми слоями и метаданными)
docker save -o myapp.tar myapp:1.0

# Импорт образа из tar-архива
docker load -i myapp.tar
```

| Команда | Что сохраняет | Использование |
|---|---|---|
| `docker save` / `docker load` | Образ со слоями и историей | Перенос между хостами без registry |
| `docker export` / `docker import` | Файловую систему контейнера (flat) | Создание нового образа из снимка контейнера |

Пара `save` / `load` переносит образ со слоями и сохраняет имена и теги из архива. `docker export` создаёт архив файловой системы контейнера, а `docker import` строит из архива новый образ. Исходная история слоёв и конфигурация запуска при этом теряются. Данные подключённых томов в `export` не входят. Если том закрывает каталог контейнера, экспортируется лежащий под точкой монтирования каталог. [Docker – container export](https://docs.docker.com/reference/cli/docker/container/export/)

## Q20. Можно ли удалить контейнер в состоянии `PAUSED`?

```text
Docker Engine 29.8.2, Linux. Одноразовый контейнер demo без внешних томов. docker pause demo уже успешно отработала. Сравните docker rm demo и docker rm -f demo. Для штатного удаления нужно сначала корректно остановить процесс.
```

Нет – обычным `docker rm` контейнер в состоянии `PAUSED` удалить нельзя. На Linux `docker pause` замораживает процессы через cgroup freezer. Paused-контейнер остаётся запущенным, поэтому для штатного удаления его сначала возвращают из паузы и останавливают.

```bash
docker unpause container_id   # снять паузу
docker stop container_id      # остановить (EXITED)
docker rm container_id         # удалить
```

Альтернатива – принудительное удаление: `docker rm -f container_id` – контейнер будет убит (`SIGKILL`) и удалён. Именованный том сохраняется при удалении контейнера, даже если он был его единственным потребителем. Удаление самого тома выполняется отдельно. Например, `docker compose down -v` удаляет именованные тома проекта, кроме внешних. [Docker, удаление контейнера и томов](https://docs.docker.com/reference/cli/docker/container/rm/#remove-a-container-and-its-volumes--v) · [Docker, compose down](https://docs.docker.com/reference/cli/docker/compose/down/)

Для массовой очистки остановленных контейнеров есть `docker container prune`. [Docker – pause](https://docs.docker.com/reference/cli/docker/container/pause/) · [Moby – удаление контейнера](https://github.com/moby/moby/blob/docker-v29.8.2/daemon/delete.go)

## Q21. (!) Какие типы хранения данных поддерживает `Docker`?

```text
На Linux три каталога приложения имеют разные требования. База должна пережить замену контейнера на том же Docker Engine. Файлы конфигурации подготавливаются на хосте. Временные результаты нужны только до остановки. Какие монтирования выбрать?
```

```mermaid
graph LR
    A[Контейнер] --> B[Данные БД должны пережить замену]
    A --> C[Конфигурацию готовят на хосте]
    A --> D[Временные файлы нужны до остановки]
```

Writable-слой контейнера эфемерен – удалили контейнер, потеряли данные. Чтобы пережить пересоздание, данные выносят наружу. Для этого есть три механизма: **named volume** (управляет `Docker`, рекомендуется для персистентных данных), **bind mount** (монтирование произвольного пути хоста, удобно для разработки) и **tmpfs** (временная файловая система в памяти Linux).

```mermaid
graph LR
    subgraph "Docker Host"
        V[Named Volume<br/>путь управляется Docker]
        B[Bind Mount<br/>путь на хосте демона]
        T[tmpfs Mount<br/>временные данные]
    end
    V --> C1[Container]
    B --> C1
    T --> C1
```

| Тип | Источник | Жизненный цикл данных |
|---|---|---|
| **Named Volume** | Том, выбранный по имени | Переживает удаление контейнера и требует отдельного переноса между хостами |
| **Bind Mount** | Путь на хосте Docker daemon | Сохраняется по правилам файловой системы хоста |
| **tmpfs** | Память Linux | Содержимое исчезает при остановке контейнера |

```bash
# Named volume
docker run -v mydata:/var/lib/postgresql/data postgres:16

# Bind mount
docker run -v "$(pwd)/config:/app/config:ro" myapp:1.0

# tmpfs (для временных файлов)
docker run --tmpfs /tmp:rw,size=100m myapp:1.0
```

**Named volumes** – рекомендуемый способ для баз данных и персистентных данных. Переживают удаление контейнера. **Bind mounts** – для конфигов и разработки (изменения на хосте видны в контейнере). **tmpfs** подходит для временных файлов. При включённом swap страницы могут попасть на диск, а занимаемая память учитывается в лимите контейнера. [Docker – tmpfs](https://docs.docker.com/engine/storage/tmpfs/)

В таблице перечислены основные варианты для изменяемых данных. Для чтения файлов другого OCI-образа есть отдельный тип `image` в версиях Engine с поддержкой image mounts. [Docker Storage](https://docs.docker.com/engine/storage/)

## Q22. Где физически хранятся `Docker Volumes`?

```text
Docker Engine на Linux с каталогом данных /var/lib/docker. Том myvolume использует драйвер local без дополнительных опций. Сравните местоположение данных с таким же томом Linux-контейнера в Docker Desktop на macOS. Какая команда покажет фактическую точку монтирования?
```

Для обычного тома драйвера `local` на Linux с типовым каталогом данных Docker Engine путь выглядит так.

```text
/var/lib/docker/volumes/<volume_name>/_data/
```

Проверьте `Driver` и `Mountpoint` через `docker volume inspect`. Путь относится к среде Docker daemon. Для Linux-контейнеров в Docker Desktop это виртуальная машина, а драйвер или опции тома могут использовать внешнее хранилище. В примере вспомогательный контейнер читает локальный том, в который на время копирования остановили запись. Том подключён только для чтения, а архив создаётся в текущем каталоге хоста. Для работающей БД нужен согласованный бэкап средствами СУБД или поддерживаемый ею способ создания снимка.

```bash
docker run --rm \
  -v myvolume:/data:ro \
  -v "$(pwd):/backup" \
  alpine tar czf /backup/myvolume-backup.tar.gz -C /data .
```

Команды управления: `docker volume ls` – список, `docker volume inspect myvolume` – подробности, `docker volume rm myvolume` – удаление, `docker volume prune` – очистка неиспользуемых анонимных томов по умолчанию. Флаг `-a` включает именованные. [Docker – volumes](https://docs.docker.com/engine/storage/volumes/) · [volume prune](https://docs.docker.com/reference/cli/docker/volume/prune/)

## Q23. При каких обстоятельствах теряются данные контейнера?

```text
Проект Compose подключает объявленный именованный том pgdata и внешний том archive. Запись /tmp/note лежит в writable-слое контейнера, а не в томе или tmpfs. Сравните stop/start этого контейнера и compose down -v с последующим up. Что останется?
```

Данные в writable-слое переживают остановку и запуск того же контейнера. При удалении слоя восстановление зависит от того, куда приложение записывало данные.

1. **Удаление контейнера** (`docker rm`) — writable-слой удаляется
2. **Пересоздание контейнера** – новый контейнер получает новый writable-слой. Данные из тома доступны, если подключить тот же том.
3. **`docker compose down -v`** – удаляет контейнеры, объявленные в проекте именованные тома и подключённые к контейнерам анонимные тома. Внешние (`external`) тома сохраняются. [Docker – compose down](https://docs.docker.com/reference/cli/docker/compose/down/)

Способы сохранения данных:
- **Named volumes** для баз данных: `docker run -v pgdata:/var/lib/postgresql/data postgres:16`
- **Bind mounts** для конфигов: `-v ./config:/app/config`
- **Регулярные бэкапы** томов

Перед `docker compose down -v` проверьте состав томов и наличие пригодного для восстановления бэкапа. Для [Kubernetes](kubernetes-interview.md) аналог – `PersistentVolumeClaim`.

## Q24. (!) Какие сетевые драйверы поддерживает `Docker`?

```text
На Linux Docker Engine нужны три режима сети: отдельная сеть для двух приложений на одном хосте, прямая работа в сетевом пространстве хоста и сеть для сервисов на двух узлах одного Swarm. Какие драйверы подходят и что изменится при переносе на Docker Desktop?
```

```mermaid
graph LR
    A[Два приложения на одном узле]
    B[Приложение и сетевое пространство хоста]
    C[Сервисы на двух узлах Swarm]
```

Драйвер определяет, как контейнер подключён к сети. Дефолтный – `bridge` (изолированная виртуальная сеть на одном хосте), для доступа к сети хоста – `host`, для связи контейнеров на разных хостах – `overlay`. Краткая шпаргалка: один хост → `bridge`, много хостов → `overlay`, нужна сеть хоста напрямую → `host`.

```mermaid
graph TB
    subgraph "bridge (default)"
        B[docker0 bridge] --> C1[Container 1<br/>172.17.0.2]
        B --> C2[Container 2<br/>172.17.0.3]
    end
    subgraph "host"
        H[Host Network Stack] --> C3[Container 3<br/>uses host IP]
    end
    subgraph "overlay (Swarm)"
        O[VXLAN Tunnel] --> C4[Container on Host 1]
        O --> C5[Container on Host 2]
    end
```

| Драйвер | Описание | Когда использовать |
|---|---|---|
| `bridge` | Виртуальный мост на хосте (default) | Одиночный хост, изоляция контейнеров |
| `host` | Контейнер использует сетевой стек хоста | Прямой доступ к портам хоста. На Linux разделяется его сетевой namespace |
| `overlay` | Сеть между несколькими хостами (`VXLAN`) | `Docker Swarm`, мульти-хост |
| `macvlan` | Контейнер получает MAC-адрес, виден в LAN | Legacy-приложения, прямой доступ к LAN |
| `ipvlan` | Подключение к внешней сети через родительский интерфейс | Сеть с отдельными IP без отдельного MAC для каждого контейнера |
| `none` | Только loopback внутри контейнера | Процессу не нужна внешняя сеть |

```bash
# Создать пользовательскую bridge-сеть
docker network create --driver bridge my-network

# Запустить контейнер в сети
docker run --network my-network --name app myapp:1.0

# Режим host на Docker Engine под Linux
docker run --network host myapp:1.0
```

**Важный нюанс.** В **пользовательской** `bridge`-сети (созданной через `docker network create`) контейнеры обращаются друг к другу по имени благодаря встроенному `DNS`. А вот в **дефолтной** `bridge`-сети DNS-резолвинга по имени нет – только по `IP`. Для связанных сервисов используйте пользовательскую сеть. В Docker Desktop 4.34+ режим `host` можно включить для Linux-контейнеров. В этой реализации поддерживаются TCP и UDP, а прямой доступ к интерфейсам хоста ограничен. [Docker – сетевые драйверы](https://docs.docker.com/engine/network/drivers/) · [режим host](https://docs.docker.com/engine/network/drivers/host/)

Overlay-сеть требует участия узлов в Swarm. Чтобы к ней могли присоединяться отдельные контейнеры, при создании сети задают `--attachable`. [Docker overlay driver](https://docs.docker.com/engine/network/drivers/overlay/)

## Q25. Как контейнеры общаются между собой и с хостом?

```text
Docker Engine 29.8.2 на Linux, пользовательская bridge-сеть с настройками по умолчанию, без дополнительных фильтров. Контейнеры app и db в одной сети. База слушает на 0.0.0.0:5432, порт не опубликован. Как подключатся app, Linux-хост и процесс на macOS-хосте, если тот же проект перенести в Docker Desktop?
```

В пользовательской bridge-сети контейнеры находят друг друга через встроенный DNS. Подключение идёт к порту, на котором процесс слушает на сетевом интерфейсе контейнера. Например, приложение Spring Boot подключается к PostgreSQL по адресу `jdbc:postgresql://db:5432/mydb`, если оба сервиса входят в общую сеть.

**Контейнер → хост.** В Docker Desktop используйте `host.docker.internal`. В Docker Engine на Linux можно использовать адрес шлюза соответствующей bridge-сети, если служба хоста слушает на доступном адресе. Адрес шлюза сети смотрите в `docker network inspect`. В Docker Engine можно задать имя для обращения к хосту через `--add-host=host.docker.internal:host-gateway`. По умолчанию `host-gateway` указывает на адрес шлюза стандартной bridge-сети. Daemon может задать другой адрес. Служба должна слушать на доступном по этому адресу интерфейсе. [Docker Engine, настройка host-gateway](https://docs.docker.com/reference/cli/dockerd/#configure-host-gateway-ip)

**Хост → контейнер.** На Linux с обычной bridge-сетью Docker Engine хост может обратиться напрямую к IP контейнера и его порту. В Docker Desktop на macOS и Windows bridge находится внутри виртуальной машины. Для доступа с настольного хоста к Linux-контейнеру обычно публикуют порт, например `-p 127.0.0.1:8080:8080`.

При стандартной конфигурации bridge эта публикация использует loopback хоста. В Docker Engine до 28.0.0 опубликованный таким способом порт мог быть доступен соседям в том же сегменте L2.

```bash
docker network ls
docker network inspect bridge
docker port container_id
```

[Публикация портов в Docker Engine](https://docs.docker.com/engine/network/port-publishing/) · [Сетевые возможности Docker Desktop](https://docs.docker.com/desktop/features/networking/networking-how-tos/)

В условии `app` обращается к `db:5432`, а процесс на Linux-хосте может использовать IP контейнера. С macOS-хоста в стандартном режиме Docker Desktop для доступа нужен опубликованный порт, прокси или другой настроенный маршрут.

## Q26. В чём разница между `expose` и `ports` в `Docker Compose`?

```text
Compose, стандартная сеть проекта. API слушает на 0.0.0.0:8080, db слушает на 0.0.0.0:5432. myapp и db в одной сети, правила публикации на Docker Engine 29.8.2 стандартные. Сравните три отдельные конфигурации db: без expose и ports, expose: ["5432"], ports: ["127.0.0.1:15432:5432"]. Что меняется для myapp и локального клиента на хосте?
```

`expose` объявляет порт контейнера без публикации на хосте. Связь между сервисами общей bridge-сети определяется сетью и тем, где слушает процесс. Объявление `expose` для такой связи необязательно. Оно также не ограничивает доступ к остальным портам.

`ports` публикует порт контейнера через адрес и порт хоста. При стандартных настройках Docker Engine запись `"8080:8080"` публикует порт на всех адресах хоста. Для локального запуска можно явно выбрать `127.0.0.1`.

```yaml
services:
  app:
    image: myapp:1.0
    ports:
      - "127.0.0.1:8080:8080"
  db:
    image: postgres:18
    environment:
      POSTGRES_PASSWORD: ${POSTGRES_PASSWORD:?Set a local database password}
```

Оба сервиса входят в сеть Compose по умолчанию. Приложение обращается к `db:5432`, а разработчик открывает API по `http://127.0.0.1:8080`. Для этого API должен слушать на сетевом интерфейсе контейнера, например на `0.0.0.0:8080`. Прослушивание только на loopback внутри контейнера не обслужит запрос, который Docker направит на IP контейнера.

[Спецификация Compose](https://github.com/compose-spec/compose-spec/blob/main/spec.md#expose) · [Публикация портов в Docker Engine](https://docs.docker.com/engine/network/port-publishing/)

В условии доступ `myapp → db:5432` сохраняется во всех трёх вариантах. Только третий вариант создаёт опубликованную точку `127.0.0.1:15432` на хосте. Если хостом Engine является Linux, на самом хосте может также работать прямой доступ к IP контейнера, как в Q25.

## Q27. (!) Что такое `Docker Compose` и как он работает?

```text
Один локальный проект Compose. Приложение должно подключаться к db:5432 с учётной записью app и общим локальным паролем, подставленным в конфигурацию обоих сервисов. API нужно опубликовать на 127.0.0.1:8080, для БД публикации быть не должно. Данные БД должны пережить пересоздание контейнера. Какие ресурсы описать в compose.yaml и что создаст up?
```

**Docker Compose** описывает многоконтейнерное приложение как проект. В `compose.yaml` задают сервисы, сети, тома и зависимости. Конфигурацию можно собрать из нескольких файлов. `docker compose up` создаёт и запускает ресурсы для выбранных сервисов проекта.

```yaml
services:
  app:
    build:
      context: .
      dockerfile: Dockerfile
    ports:
      - "127.0.0.1:8080:8080"
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://db:5432/mydb
      SPRING_DATASOURCE_USERNAME: app
      SPRING_DATASOURCE_PASSWORD: ${POSTGRES_PASSWORD:?Set a local database password}
    depends_on:
      db:
        condition: service_healthy
    networks:
      - backend

  db:
    image: postgres:16-alpine
    environment:
      POSTGRES_DB: mydb
      POSTGRES_USER: app
      POSTGRES_PASSWORD: ${POSTGRES_PASSWORD:?Set a local database password}
    volumes:
      - pgdata:/var/lib/postgresql/data
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -h 127.0.0.1 -U app -d mydb"]
      interval: 5s
      timeout: 3s
      retries: 5
    networks:
      - backend

volumes:
  pgdata:

networks:
  backend:
```

```bash
docker compose up -d       # запуск в фоне
docker compose down        # остановка и удаление контейнеров
docker compose ps          # статус сервисов
docker compose logs -f app # логи сервиса
docker compose exec app sh # вход в контейнер
```

Здесь сервисы подключены к явно заданной сети `backend`. Приложение обращается к `db:5432`. Из портов на хосте опубликован только API на `127.0.0.1:8080`. На обычном Linux Engine сам хост может иметь прямой доступ к IP контейнера БД в bridge-сети, как в Q25. [Docker, публикация портов](https://docs.docker.com/engine/network/port-publishing/)

Если сети не указаны, Compose подключает сервисы к сети проекта по умолчанию. Для примера нужен локальный пароль в `POSTGRES_PASSWORD`. Файл `.env` служит источником подстановки переменных. Для передачи секретов в виде файлов Compose поддерживает `secrets`, если приложение умеет читать их из файла.

[Docker Compose](https://docs.docker.com/compose/intro/compose-application-model/) · [Секреты в Compose](https://docs.docker.com/compose/how-tos/use-secrets/)

Проверка `pg_isready` проверяет готовность сервера PostgreSQL принять подключение по TCP. Она не подтверждает наличие схемы приложения. Значение `POSTGRES_PASSWORD` применяется при инициализации пустого каталога данных образа `postgres:16-alpine`. У существующей базы смена переменной сама по себе пароль не изменит. [Postgres Docker Official Image](https://hub.docker.com/_/postgres) · [pg_isready](https://www.postgresql.org/docs/16/app-pg-isready.html)

## Q28. В чём разница между `docker compose up`, `run` и `start`?

```text
В Compose-проекте app зависит от db. Контейнеры обеих служб уже созданы и остановлены. Образы и конфигурация не менялись. Образ app поддерживает команду ./migrate. Сравните up -d app, run --rm app ./migrate и start app в отдельных попытках с одинаковым исходным состоянием. Какие команды используют существующий контейнер app, а какие создают разовый?
```

- **`up`** создаёт и запускает контейнеры проекта или указанных сервисов с зависимостями. Если образ или конфигурация изменились, Compose обычно пересоздаёт затронутые контейнеры. `--no-deps` ограничивает запуск выбранными сервисами.
- **`run`** создаёт одноразовый контейнер по конфигурации сервиса. Переданная команда заменяет его обычную команду. Зависимости можно пропустить через `--no-deps`. Порты сервиса по умолчанию не публикуются. Для публикации предусмотрен `--service-ports`.
- **`start`** запускает уже созданные остановленные контейнеры. Для применения изменившейся конфигурации используют `up`.

```bash
docker compose up -d
docker compose run --rm app ./migrate  # если образ содержит команду миграции и entrypoint её поддерживает
docker compose start db
```

`up -d` оставляет сервисы работать в фоне. `up --build` собирает образы перед запуском. В данном условии `up -d app` повторно использует существующие контейнеры приложения и его зависимости. `run --rm` удаляет одноразовый контейнер после завершения команды.

[up](https://docs.docker.com/reference/cli/docker/compose/up/) · [run](https://docs.docker.com/reference/cli/docker/compose/run/) · [start](https://docs.docker.com/reference/cli/docker/compose/start/)

## Q29. Как управлять порядком запуска сервисов в `Compose`?

```text
В одном Compose-проекте процесс PostgreSQL уже запущен. По TCP он пока не принимает подключения. Задана проверка готовности этого экземпляра. Приложение должно дождаться её успеха при первоначальном старте. Что указывает Compose, и что произойдёт при более позднем сбое БД?
```

Порядок задаётся через `depends_on`, но здесь кроется классическая ловушка: по умолчанию он гарантирует только **порядок старта контейнеров**, а не готовность сервиса принимать запросы. Контейнер БД уже «запущен», но `PostgreSQL` внутри ещё инициализируется — приложение стартует и падает на первом же подключении. Решение — дождаться healthcheck:

```yaml
services:
  app:
    depends_on:
      db:
        condition: service_healthy   # ждёт healthcheck
      redis:
        condition: service_started   # просто ждёт запуска
```

`service_healthy` ждёт успешной проверки, заданной у зависимости через `healthcheck`. Саму проверку выполняет Docker Engine. `service_completed_successfully` подходит для одноразового сервиса, например миграции схемы. Compose запустит приложение после успешного завершения миграции.

Успех проверки характеризует состояние на момент запуска. Если БД перестанет отвечать позже, приложение должно обработать ошибку подключения. Повторы зависят от пула, клиента и настроек приложения. Для повтора операции с побочными эффектами учитывайте идемпотентность.

[Порядок запуска в Compose](https://docs.docker.com/compose/how-tos/startup-order/)

## Q30. Что такое `Docker Compose Support` в `Spring Boot 3`?

```text
Spring Boot 3.5 запускают на хосте через bootRun, модуль spring-boot-docker-compose подключён. Compose 2.2+ доступен, распознаваемый postgres уже поднят вручную и опубликовал 5432 на порту 49153 хоста. Режим lifecycle-management = start-and-stop. Что произойдёт при старте и выходе приложения?
```

Поддержка появилась в Spring Boot 3.1 для локальной разработки. В примере на Boot 3.5 добавьте `developmentOnly("org.springframework.boot:spring-boot-docker-compose")` в Gradle. На машине нужны Docker и Compose CLI. Минимальная поддерживаемая версия Compose для Boot 3.5 `2.2.0`.

```yaml
spring:
  docker:
    compose:
      file: compose.yml
      lifecycle-management: start-and-stop
```

При запуске через `./gradlew bootRun` Boot находит Compose-файл или берёт путь из настройки. По умолчанию он вызывает `docker compose up`, а при штатном завершении приложения вызывает `docker compose stop` для запущенного им проекта. Если сервисы уже работали, Boot подключается к ним и оставляет их запущенными. Режим `start-only` оставляет запущенные сервисы после выхода приложения, а `none` отключает управление их жизненным циклом.

Для распознанного образа Boot создаёт бин `ConnectionDetails`. Поддерживающая автоконфигурация использует его с приоритетом над свойствами подключения. Например, приложение, запущенное на хосте, подключается к PostgreSQL по опубликованному порту. При `ports: ["5432"]` Boot определяет назначенный порт автоматически. Пример Q27 устроен иначе: приложение внутри проекта подключается прямо к `db:5432`.

[Spring Boot 3.5 – Docker Compose Support](https://docs.spring.io/spring-boot/3.5/reference/features/dev-services.html#features.dev-services.docker-compose)

В условиях карточки приложение получит `ConnectionDetails` с опубликованным портом `49153`. Сервис работал до старта приложения, поэтому Boot не вызывает для него `up` или `stop`.

## Q31. (!) Какие практики безопасности `Docker` вы знаете?

```text
Java API на Linux слушает порт 8080. Политика требует корневую ФС только для чтения, отдельный каталог /tmp для записи, непривилегированный UID и удаление лишних Linux capabilities. Секрет приложение читает из файла только во время работы. Приложению capabilities не нужны. CI сканирует платформенный образ linux/amd64, среда развёртывания тоже linux/amd64. Registry допускает перенос тега :1.0, а проверенный платформенный манифест остаётся доступен. Как ограничить права и гарантировать запуск того артефакта, который проверил CI?
```

Все практики бьют по двум целям: **уменьшить поверхность атаки** (меньше пакетов, меньше прав, меньше доступного снаружи) и **не дать секретам утечь в образ**. С этой рамкой их легко запомнить:

1. **Минимальный базовый образ**: `alpine`, `distroless`, `slim` – меньше лишнего кода и инструментов в runtime-образе
2. **Непривилегированный пользователь**: `USER 1001` в `Dockerfile` (не `root`)
3. **Сканирование образов**: `Trivy`, `Snyk`, `Docker Scout` — на этапе CI
4. **Контроль базового образа**: используйте поддерживаемую версию. Для воспроизводимой сборки закрепляйте digest и обновляйте его при выпуске исправлений
5. **Секреты не в образе**: не `COPY .env`, не `ENV PASSWORD=...`; для сборки используйте BuildKit secret mounts, для запуска – механизм передачи секретов вашей среды
6. **Read-only файловая система**: `--read-only` + `tmpfs` для `/tmp`
7. **Ограничение capabilities**: `--cap-drop=ALL` с возвратом только необходимых приложению capabilities
8. **Многоуровневая сборка**: инструменты сборки не попадают в runtime-образ
9. **`.dockerignore`**: исключите из контекста секреты и ненужные файлы. Артефакты, которые нужны инструкции `COPY`, оставьте в контексте

```dockerfile
# Пример запуска Java от непривилегированного пользователя
FROM eclipse-temurin:17-jre-alpine
RUN addgroup -S app && adduser -S app -G app
WORKDIR /app
COPY target/app.jar app.jar
USER app
EXPOSE 8080
HEALTHCHECK --interval=30s CMD wget -q -O /dev/null http://127.0.0.1:8080/actuator/health || exit 1
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Пример предполагает готовый `target/app.jar`, доступный в образе `wget` и включённый HTTP-эндпоинт Actuator. Проверка обновляет статус здоровья. Реакция на `unhealthy` зависит от среды запуска (см. Q34).

Для условий карточки задайте непривилегированного пользователя, корневую файловую систему только для чтения с отдельным `tmpfs` на `/tmp` и отдельное монтирование секрета только для чтения. Настройте права файла секрета для UID приложения. Поскольку приложению capabilities не нужны, используйте `--cap-drop=ALL`. Сканируйте манифест `linux/amd64` и разворачивайте этот же образ по digest платформенного манифеста. Тогда перемещение тега `:1.0` не меняет артефакт развёртывания. [Docker, runtime privileges](https://docs.docker.com/reference/cli/docker/container/run/#runtime-privilege-and-linux-capabilities) · [Docker, pull по digest](https://docs.docker.com/reference/cli/docker/image/pull/#pull-an-image-by-digest-immutable-identifier)

Подробнее о безопасности приложений — в [вопросах по Application Security](../security/application-security-interview.md).

## Q32. Как запускать контейнеры от непривилегированного пользователя?

```text
Linux Docker Engine в обычном режиме. В базовом образе пользователь не задан. Приложению нужно читать /app/app.jar, а при запуске возможна подстановка UID 1001 через --user. Какие настройки определяют фактического пользователя и доступ к файлам?
```

Пользователь процесса определяется настройкой образа и параметрами запуска. Если он нигде не задан, процесс запускается с UID 0 внутри контейнера. Задайте `USER` в образе или переопределите его через `--user`. При запуске с другим UID проверьте доступ к файлам и подключённым томам.

```dockerfile
# Вариант 1: создать пользователя в Dockerfile
FROM eclipse-temurin:17-jre-alpine
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
WORKDIR /app
COPY target/app.jar app.jar
USER appuser
ENTRYPOINT ["java", "-jar", "app.jar"]
```

```bash
# Вариант 2: задать пользователя при запуске
docker run --user 1001:1001 myapp:1.0
```

На Linux последствия нарушения изоляции зависят от прав процесса, подключённых ресурсов, пространств имён и способа запуска демона. `USER` ограничивает права приложения. В rootless-режиме сам Docker daemon и контейнеры работают в пользовательском пространстве имён без root-прав на хосте. Это уменьшает последствия компрометации, но приложение всё ещё может изменить данные, доступные его пользователю. Управление ресурсами в rootless требует cgroup v2 и systemd.

[Dockerfile USER](https://docs.docker.com/reference/dockerfile/#user) · [Rootless mode](https://docs.docker.com/engine/security/rootless/) · [Ограничения rootless](https://docs.docker.com/engine/security/rootless/tips/)

Для числового `--user 1001:1001` запись в `/etc/passwd` необязательна. Приложению всё равно может понадобиться доступный домашний каталог. Файлы образа или монтирования должны разрешать чтение этому UID/GID.

## Q33. Как управлять секретами в `Docker`?

```text
Spring Boot должен читать локальный демонстрационный секрет из файла при запуске через обычный Compose. При отдельной сборке BuildKit нужен конфигурационный файл Maven. В Git и образе обоих файлов быть не должно. Какой способ доставки подходит для каждого этапа и где граница его гарантий?
```

Храните секреты вне образа. `COPY` может записать файл в слой, и его удаление в следующем слое оставит данные в предыдущем. `ENV` сохраняет значение в конфигурации образа. Если секрет нужен при сборке, передайте его через временный mount BuildKit и проследите, чтобы команда не записала значение в артефакт или лог.

При запуске различайте способы доставки.

- **Переменные окружения.** `env_file` передаёт значения в окружение контейнера. Доступ к Docker API может раскрыть их через `docker inspect`. Файл `.env`, который Compose использует для подстановки, сам по себе не задаёт окружение каждого контейнера.
- **Файлы в Compose.** Сервис получает только явно назначенные секреты в `/run/secrets/`. Для источника `file` защитите исходный файл на хосте. Приложение должно читать секрет по указанному пути.
- **Swarm secrets.** Swarm хранит секреты в зашифрованном Raft-журнале и монтирует выданные секреты в память Linux-контейнера. Это свойства Swarm, у обычного Compose свой механизм доставки.
- **Внешнее хранилище.** Приложение или агент получает значение по выданным правам. Ротация требует поддержки со стороны приложения либо обновления экземпляров.

```yaml
services:
  app:
    image: myapp:1.0
    secrets:
      - db_password
secrets:
  db_password:
    file: ./local-secrets/db_password.txt
```

В этом примере приложение явно читает `/run/secrets/db_password`. Если нужно воспользоваться автоконфигурацией Spring Boot 3.5 без пользовательского чтения файла, задайте секрету имя `spring.datasource.password` и настройте `SPRING_CONFIG_IMPORT=configtree:/run/secrets/`. Исходный файл создают вне Git и исключают из контекста сборки. [Spring Boot 3.5 Config Tree](https://docs.spring.io/spring-boot/3.5/reference/features/external-config.html#features.external-config.files.configtree)

[Build secrets](https://docs.docker.com/build/building/secrets/) · [Секреты в Compose](https://docs.docker.com/compose/how-tos/use-secrets/) · [Swarm secrets](https://docs.docker.com/engine/swarm/secrets/)

## Q34. (!) Какие политики перезапуска контейнеров существуют?

```text
Docker Engine 29.8.2, Linux, обычные контейнеры без live-restore, не Swarm. Сравните три независимых случая после успешного старта: PID 1 вышел с кодом 0, PID 1 работает при статусе unhealthy, оператор выполнил docker stop перед штатным перезапуском демона. Какую роль играет restart policy?
```

В Docker Engine политика определяет, что делать после завершения контейнера, и влияет на запуск при перезапуске демона. `HEALTHCHECK` обновляет отдельный статус здоровья. Контейнер с работающим основным процессом может оставаться `unhealthy` без перезапуска.

| Политика | Поведение |
|---|---|
| `no` | Автоматический перезапуск выключен. Значение по умолчанию. |
| `on-failure[:max-retries]` | Повтор при ненулевом коде выхода, при необходимости с лимитом попыток. Сам рестарт демона контейнер не поднимает. |
| `always` | После завершения Docker перезапускает контейнер. После ручного `docker stop` автоматический запуск возобновится при перезапуске демона. |
| `unless-stopped` | Docker перезапускает контейнер после завершения процесса, в том числе с кодом 0. Контейнер, оставленный остановленным, не запустится автоматически после рестарта демона. |

```bash
docker run -d --restart=unless-stopped myapp:1.0
```

```yaml
services:
  app:
    image: myapp:1.0
    restart: unless-stopped
```

Если короткая задача завершилась с кодом 0, с `unless-stopped` она будет запускаться снова. Для задачи, которой нужен повтор только после ошибки, подходит `on-failure`. Если основной процесс продолжает работать, один лишь статус `unhealthy` не запускает повтор даже с `always`.

Пример показывает запуск обычного контейнера через CLI и Compose. Для развёртывания сервиса в Swarm политику задач задают отдельно через `deploy.restart_policy`. У [Kubernetes](kubernetes-interview.md) свои правила перезапуска контейнеров и обработки проб.

[Политики перезапуска](https://docs.docker.com/engine/containers/start-containers-automatically/) · [Compose restart](https://docs.docker.com/reference/compose-file/services/#restart) · [HEALTHCHECK](https://docs.docker.com/reference/dockerfile/#healthcheck)

Для выхода вскоре после запуска применимы те же условия политики. В Engine 29.8.2 короткий процесс может перезапускаться. Restart manager сбрасывает экспоненциальную задержку после запуска продолжительностью от 10 секунд. Неудача создания или запуска контейнера отличается от выхода уже запущенного процесса. [Реализация restart manager](https://github.com/moby/moby/blob/docker-v29.8.2/daemon/internal/restartmanager/restartmanager.go)

## Q35. Как ограничить ресурсы контейнера (`CPU`, память)?

```bash
# Linux, cgroup v2, доступен swap. Приложение на HotSpot JDK 21.
# JVM запущена с -XX:MaxRAMPercentage=75.0 и без явного -Xmx.
docker run --memory=512m --memory-swap=1g --cpus=1.5 --pids-limit=100 demo:1.0
```

В Linux Docker задаёт ограничения через cgroups. Параметр `--cpus=1.5` ограничивает суммарное процессорное время, а выбор конкретных CPU задаётся отдельно через `--cpuset-cpus`. При доступном swap `--memory=512m --memory-swap=1g` ограничивает память 512 МиБ, а память и swap вместе – 1 ГиБ. В Compose применение `deploy.resources` зависит от платформы развёртывания.

```bash
# CLI
docker run -d \
  --memory=512m \
  --memory-swap=1g \
  --cpus=1.5 \
  --pids-limit=100 \
  myapp:1.0
```

```yaml
# docker-compose.yml
services:
  app:
    image: myapp:1.0
    deploy:
      resources:
        limits:
          cpus: '1.5'
          memory: 512M
        reservations:
          cpus: '0.5'
          memory: 256M
```

В HotSpot JDK 21 для Linux с поддерживаемой конфигурацией cgroups `UseContainerSupport` включён по умолчанию. JVM учитывает распознанные ограничения контейнера при выборе настроек. Для диагностики можно запустить Java с `-Xlog:os+container=trace`.

```dockerfile
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]
```

`MaxRAMPercentage` участвует в расчёте максимального Java heap, если его не задали явно через `-Xmx`. При распознанном лимите 512 МиБ величина для расчёта по 75% составляет 384 МиБ до корректировок JVM. В тот же лимит контейнера входят metaspace, стеки потоков, прямые буферы и другая нативная память. Если их расход превысит оставшийся запас, контейнер может столкнуться с OOM даже при свободном месте в heap. Выбирайте запас по измерениям под нагрузкой.

[Лимиты Docker](https://docs.docker.com/engine/containers/resource_constraints/) · [Параметры Java 21](https://docs.oracle.com/en/java/javase/21/docs/specs/man/java.html)

## Q36. Сколько контейнеров можно запустить на одном хосте?

```text
После резерва на ОС и соседние задачи остаётся 48 ГиБ памяти. Под целевой нагрузкой один экземпляр потребляет 512 МиБ. Узел также ограничен по CPU, диску, числу процессов и соединений. Как оценить верхнюю границу по памяти и проверить рабочую ёмкость?
```

Ёмкость одного хоста зависит от профиля нагрузки и конфигурации. Первым может закончиться вычислительный ресурс, лимит ядра или ресурс сети:

| Фактор | Влияние |
|---|---|
| RAM | Каждый контейнер потребляет память |
| CPU | Конкуренция за процессорное время |
| Disk I/O | Слои образов, writable layer |
| PID limit | Максимум процессов в ядре |
| Сетевые ресурсы | Порты, соединения, file descriptors |

Например, при бюджете 48 ГиБ на приложение и измеренном потреблении 512 МиБ на экземпляр память даёт предварительную оценку в 96 контейнеров. Если при таком числе экземпляров нарушается целевая задержка из-за CPU или диска, рабочая ёмкость ниже. `docker stats` показывает CPU, память, сетевой и блочный I/O и PIDs. Для выбора предела добавьте нагрузочный тест и метрики хоста.

[Метрики docker stats](https://docs.docker.com/reference/cli/docker/container/stats/)

## Q37. Как работает логирование в `Docker`?

```text
Приложение пишет в stdout и stderr. У контейнера уже настроен удалённый драйвер без чтения через Docker API, dual logging включён. Что покажет docker logs и где искать более старые записи? Сравните с локальным json-file без ротации.
```

Базовый принцип: **приложение в контейнере обычно пишет логи в `stdout`/`stderr`** – а `Docker` уже подхватывает этот поток и направляет его дальше. Это даёт два уровня: как читать логи (`docker logs`) и куда их складывать (logging driver).

**Уровень контейнера** — `Docker` перехватывает `stdout` / `stderr` главного процесса; читаются эти логи командой `docker logs`:
```bash
docker logs container_id           # доступные логи
docker logs -f container_id        # follow (как tail -f)
docker logs --since 1h container_id # за последний час
docker logs --tail 100 container_id # последние 100 строк
```

**Logging drivers** — куда `Docker` отправляет перехваченный поток:

| Драйвер | Назначение |
|---|---|
| `json-file` (default) | JSON-файлы на хосте |
| `syslog` | Syslog-демон |
| `fluentd` | Fluentd / Fluent Bit |
| `gelf` | Graylog |
| `awslogs` | AWS CloudWatch |
| `none` | Отключить логи |

```bash
# Настройка драйвера при запуске
docker run --log-driver=json-file --log-opt max-size=10m --log-opt max-file=3 myapp:1.0
```

Для `json-file` без настроенной ротации файлы могут заполнить диск. Драйвер `local` ротирует файлы по умолчанию. Для удалённого драйвера без собственного чтения `docker logs` обычно показывает недавние записи из локального кэша dual logging. При выключенном кэше такие записи ищут в удалённом хранилище.

При блокирующем режиме доставка логов может задерживать запись приложения в stdout. Неблокирующий режим использует ограниченный буфер и может терять новые сообщения при его заполнении. Для production согласуйте ротацию, срок хранения и допустимые потери. Подробнее – в [вопросах по наблюдаемости](../monitoring/observability-interview.md) и [стратегиях логирования](../monitoring/logging-strategies-interview.md).

[Драйверы логирования](https://docs.docker.com/engine/logging/configure/) · [Dual logging](https://docs.docker.com/engine/logging/dual-logging/)

## Q38. (!) Как отлаживать проблемы с контейнером?

```text
# Docker Engine 29.8.2, Linux. Контейнер остановлен.
# Результат docker inspect demo для выбранных полей:
State.Status=exited
State.ExitCode=137
State.OOMKilled=false
# Доступны журналы приложения и событий Docker. Как продолжить диагностику?
```

Логика диагностики идёт от внешнего к внутреннему: сначала смотрим **статус и код выхода** (они помогают сузить круг причин), затем **логи**, потом **ресурсы**, и только если непонятно – **залезаем внутрь** контейнера. Пошаговый алгоритм:

```bash
# 1. Проверить статус и код выхода
docker ps -a --filter "name=myapp"

# Состояние процесса, включая отметку Docker об OOM
docker inspect --format='{{json .State}}' container_id

# 2. Посмотреть логи
docker logs --tail 200 container_id

# 3. Проверить использование ресурсов
docker stats container_id

# 4. Войти в работающий контейнер
docker exec -it container_id sh  # только пока контейнер работает и в образе есть sh

# 5. Посмотреть монтирования и сети
docker inspect --format='{{json .Mounts}}' container_id
docker inspect --format='{{json .NetworkSettings.Networks}}' container_id

# 6. Проверить файловую систему остановленного контейнера
docker cp container_id:/app/logs/ ./debug-logs/

# 7. Проверить сеть
docker network inspect app_network
# Если в образе есть wget, проверить HTTP внутри общей сети
docker exec container_id wget -q -O /dev/null http://another-container:8080/health

# 8. Проверить healthcheck
docker inspect --format='{{json .State.Health}}' container_id
```

Типичные проблемы:
- **Код 137** обычно соответствует `SIGKILL`. Среди причин бывают превышение лимита памяти, принудительная остановка и истечение таймаута `docker stop`. Сверьте `State.OOMKilled`, время завершения и события Docker. Для подтверждения нехватки памяти используйте также метрики или журнал ядра.
- **Код 143** обычно соответствует `SIGTERM`. Он указывает на сигнал, а завершение запросов и фоновых задач проверяют по журналу приложения.
- **Код 1** задаётся завершившейся командой. Причину ищите в логах процесса и ошибке запуска из `State.Error`
- **Контейнер не стартует**: проверить `CMD` / `ENTRYPOINT`, права на файлы, доступность портов

[Коды выхода контейнеров](https://docs.docker.com/reference/cli/docker/container/ls/#filter-by-exit-signal) · [Остановка контейнера](https://docs.docker.com/reference/cli/docker/container/stop/)

В условии Docker не отметил `OOMKilled`. Код `137` совместим с `SIGKILL` по соглашению `128 + 9`, но сам по себе не доказывает ни сигнал, ни причину. Сопоставьте время остановки с событиями Docker, логами приложения и данными хоста о завершении процесса. `docker events` возвращает из истории максимум 256 последних событий. Фильтр по контейнеру и широкий диапазон `--since` не возвращают уже вытесненные события. Для давнего инцидента ищите данные в заранее сохранённом журнале событий, логах хоста и метриках. [Docker, история событий](https://docs.docker.com/reference/cli/docker/system/events/#limiting-filtering-and-formatting-the-output)

## Q39. (!) Что такое `Docker BuildKit` и чем он лучше классического builder?

```text
Docker Engine 29.8.2, Linux, BuildKit. У runtime-стадии есть зависимость от builder через COPY --from. Стадия test от runtime не требуется. Gradle может повторно скачивать зависимости, а Maven нужен закрытый файл настройки только на одном шаге. Какие возможности сборщика подходят?
```

`BuildKit` – современный движок сборки образов, заменивший старый builder и выбранный по умолчанию для сборки Linux-образов в Docker Engine с версии 23.0. Старый builder выполнял `Dockerfile` строго сверху вниз, по одному шагу. `BuildKit` строит **граф зависимостей** инструкций, поэтому умеет независимые стадии собирать параллельно, пропускать неиспользуемые ветки и подключать продвинутые типы монтирования (cache, secret, ssh).

**Ключевые преимущества:**

| Возможность | Классический builder | BuildKit |
|---|---|---|
| Параллельная сборка стадий | Нет | Да (multi-stage параллельно) |
| Внешний кэш BuildKit | Нет | Да, при поддержке выбранного backend |
| Монтирование секретов | Нет | Да (`--mount=type=secret`) |
| Монтирование кэша пакетов | Нет | Да (`--mount=type=cache`) |
| SSH-форвардинг | Нет | Да (`--mount=type=ssh`) |
| Игнорирование неиспользуемых стадий | Нет | Да |

```bash
# Включить BuildKit (если не включён по умолчанию)
export DOCKER_BUILDKIT=1

# Или через docker buildx (расширенный BuildKit)
docker buildx build --platform linux/amd64,linux/arm64 -t registry.example.com/team/myapp:1.0 --push .
```

**`RUN --mount=type=cache`** даёт шагу изменяемую директорию на стороне builder. Если шаг нужно выполнить повторно, Gradle может использовать уже скачанные зависимости. Сборка должна работать и с пустой директорией, поскольку builder может очистить кэш.

```dockerfile
# syntax=docker/dockerfile:1
FROM eclipse-temurin:17-jdk-alpine AS builder
WORKDIR /app
COPY . .
RUN --mount=type=cache,target=/root/.gradle ./gradlew --no-daemon bootJar
```

В примере проект содержит исполняемый Gradle Wrapper. Через `.dockerignore` исключите локальные результаты сборки и файлы, которые не нужны внутри образа.

**`RUN --mount=type=secret`** предоставляет секрет только на время шага. Команда внутри шага всё ещё может скопировать его в итоговый слой или вывести в лог:

```dockerfile
# Фрагмент стадии Maven с подготовленными pom.xml, src/ и инструментами сборки.
# settings.xml доступен только во время этой инструкции RUN
RUN --mount=type=secret,id=maven_settings,target=/root/.m2/settings.xml,required=true \
    mvn package -s /root/.m2/settings.xml
```

```bash
# Передача секрета при сборке
docker buildx build --secret id=maven_settings,src=~/.m2/settings.xml .
```

[Dockerfile RUN mounts](https://docs.docker.com/reference/dockerfile/#run---mount) · [Секреты сборки](https://docs.docker.com/build/building/secrets/)

Пример с `--push` предполагает права записи в учебный registry, явное имя удалённого репозитория и builder, который умеет собрать обе Linux-платформы. [Docker multi-platform builds](https://docs.docker.com/build/building/multi-platform/)

<a id="q40-как-использовать-кэш-сборки-уровня-registry-cache-mounts"></a>

## Q40. Чем кэш сборки в registry отличается от `RUN --mount=type=cache`?

```text
На новом CI-runner новый builder. Доступен успешно опубликованный registry cache предыдущей сборки, mode=max. Изменение src приводит к повторному выполнению RUN с --mount=type=cache,target=/root/.gradle. Образ и кэш публикуются по разным ссылкам. Что сможет импортировать builder?
```

```mermaid
sequenceDiagram
    participant P as Предыдущий builder
    participant R as Registry
    participant N as Новый builder
    P->>R: Публикация registry cache с mode=max
    R-->>N: Кэш доступен для импорта
    Note over N: src изменился, шаг RUN выполняется снова
```

На одноразовом runner результат предыдущих шагов можно переиспользовать из внешнего кэша BuildKit. `type=registry` хранит этот кэш по отдельной ссылке в registry. `type=inline` включает метаданные кэша в публикуемый образ. Содержимое изменяемых директорий `RUN --mount=type=cache` из Q39 хранится на builder отдельно.

```bash
# Импорт inline-кэша из предыдущего образа и экспорт в новый
docker buildx build \
  --cache-from type=registry,ref=registry.example.com/myapp:1.0 \
  --cache-to type=inline \
  --push \
  -t registry.example.com/myapp:1.1 .

# Отдельная ссылка для registry cache
docker buildx build \
  --cache-from type=registry,ref=registry.example.com/myapp:buildcache \
  --cache-to   type=registry,ref=registry.example.com/myapp:buildcache,mode=max \
  --push \
  -t registry.example.com/myapp:1.1 .
```

**Параметр `mode`:**
- `mode=min` – экспортируется кэш слоёв, входящих в результат сборки. Inline поддерживает только этот режим
- `mode=max` – дополнительно экспортируется кэш промежуточных шагов выполненной сборки

**Пример GitLab CI.** Здесь доступный Buildx builder использует драйвер с поддержкой registry cache, CI уже авторизован в registry, а ссылка `buildcache` выделена для этой ветки. Параллельные записи в одну ссылку могут перезаписывать кэш.

```yaml
build:
  stage: build
  script:
    - docker buildx build
        --cache-from type=registry,ref=${CI_REGISTRY_IMAGE}:buildcache
        --cache-to   type=registry,ref=${CI_REGISTRY_IMAGE}:buildcache,mode=max
        --push
        -t ${CI_REGISTRY_IMAGE}:${CI_COMMIT_SHA}
        .
```

```mermaid
sequenceDiagram
    participant CI as CI Runner
    participant REG as Registry

    CI->>REG: Pull buildcache (if exists)
    Note over CI: Подходящие результаты шагов берутся из кэша
    CI->>REG: Push new image + updated buildcache
```

**Что увидим при промахе.** Если на новом runner изменился исходный файл и шаг `bootJar` пришлось выполнить заново, импорт registry cache сам по себе не заполнит `/root/.gradle`. Для сохранения этой директории между запусками нужен постоянный builder или отдельный механизм сохранения и восстановления. Для registry cache подходит драйвер `docker-container`. Встроенный драйвер `docker` поддерживает этот backend при включённом containerd image store.

[Хранилища кэша BuildKit](https://docs.docker.com/build/cache/backends/) · [Registry cache](https://docs.docker.com/build/cache/backends/registry/) · [Inline cache](https://docs.docker.com/build/cache/backends/inline/)

## Q41. Как сканировать `Docker`-образ на уязвимости?

```text
CI выпускает образ только для linux/amd64. Ему доступен опубликованный digest манифеста linux/amd64, и выпуск на этой платформе использует тот же манифест. Политика блокирует выпуск при HIGH или CRITICAL и при ошибке сканирования. Dockerfile проверяется отдельно. У Trivy 0.67.2 актуальная база и настроен доступ к registry. Какие входы, команды и коды выхода нужны?
```

Суть сканирования: образ содержит десятки готовых пакетов (база, библиотеки, JRE), и в любом из них может обнаружиться известная уязвимость (CVE). Сканер сопоставляет обнаруженные версии пакетов с базами известных уязвимостей и бюллетенями поставщиков. Охват зависит от форматов пакетов и актуальности баз. Пустой отчёт означает, что при заданной конфигурации сканер не нашёл совпадений.

**Trivy 0.67.2.** Для образов работает команда `trivy image`. Конфигурацию проверяет `trivy config`.

```bash
# Сканировать образ
trivy image eclipse-temurin:17-jre-alpine

# Только критичные и высокие
trivy image --severity HIGH,CRITICAL myapp:1.0

# Вывод в формате для CI (non-zero exit при уязвимостях)
trivy image --exit-code 1 --severity HIGH,CRITICAL myapp:1.0

# Сканировать Dockerfile на мисконфигурации
trivy config --exit-code 1 --severity HIGH,CRITICAL Dockerfile
```

**`docker scout`** (встроен в Docker Desktop):

```bash
docker scout cves myapp:1.0
docker scout recommendations myapp:1.0
```

**`Snyk`** (интеграция с IDE и CI):

```bash
snyk container test myapp:1.0 --severity-threshold=high
```

В примере GitLab CI образ уже опубликован предыдущей стадией. Runner имеет доступ к registry, а `IMAGE_DIGEST` содержит digest манифеста `linux/amd64` с префиксом `sha256:`. Развёртывание использует ту же ссылку. Код 0 разрешает выпуск по этому критерию. Находки выбранной критичности дают код 1, любой сбой сканера с ненулевым кодом также блокирует задание. Следующая стадия выпуска зависит от успешного завершения проверки.

```yaml
trivy-scan:
  image:
    name: aquasec/trivy:0.67.2
    entrypoint: [""]
  stage: test
  script:
    - trivy image
        --image-src remote
        --scanners vuln
        --platform linux/amd64
        --exit-code 1
        --severity HIGH,CRITICAL
        --no-progress
        "${CI_REGISTRY_IMAGE}@${IMAGE_DIGEST:?set platform manifest digest}"
  allow_failure: false
```

При выпуске индекса для `linux/amd64` и `linux/arm64` стадия сборки передаёт CI два digest платформенных манифестов из этого индекса. Выполните проверку отдельно для каждой пары платформы и digest. Эти команды можно разместить в двух обязательных заданиях. Выпуск индекса разрешён после успеха обоих заданий.

```bash
trivy image --image-src remote --scanners vuln --platform linux/amd64 \
  --severity HIGH,CRITICAL --exit-code 1 \
  "${CI_REGISTRY_IMAGE}@${AMD64_DIGEST:?set amd64 manifest digest}" || exit $?
trivy image --image-src remote --scanners vuln --platform linux/arm64 \
  --severity HIGH,CRITICAL --exit-code 1 \
  "${CI_REGISTRY_IMAGE}@${ARM64_DIGEST:?set arm64 manifest digest}" || exit $?
```

[Trivy 0.67, платформы и источники образов](https://trivy.dev/docs/v0.67/guide/target/container_image/) · [Trivy 0.67, коды выхода](https://trivy.dev/docs/v0.67/guide/configuration/others/#exit-code)

**Стратегия снижения уязвимостей:**
1. Использовать минимальный базовый образ: `alpine`, `distroless`, `slim`
2. Регулярно обновлять базовый образ (`FROM eclipse-temurin:17-jre-alpine` → следить за тегами)
3. Задать порог блокировки в CI. Сверять спорные находки с бюллетенем поставщика, в том числе при backport исправления
4. Сканировать не только при сборке, но и по расписанию (новые CVE выходят постоянно)

[Документация сканера Trivy](https://trivy.dev/latest/docs/scanner/vulnerability/)

---

## See also

- [Kubernetes](kubernetes-interview.md) — оркестрация контейнеров на основе Docker-образов
- [Проектирование CI/CD пайплайнов](../cicd/pipeline-design-interview.md) — сборка и деплой образов
- [Стратегии деплоя](../cicd/deployment-strategies-interview.md) — blue-green, canary с контейнерами
- [Микросервисная архитектура](../architecture/microservices-interview.md) — Docker как основа микросервисов
- [Git](git-interview.md) — версионирование Dockerfile и конфигурационных файлов
- [Gradle и Maven](gradle-maven-interview.md) — Gradle Docker Plugin и Jib для сборки образов
- [Spring Boot](../frameworks/spring/spring-boot-interview.md) — контейнеризация Spring Boot приложений с Buildpacks
- [Наблюдаемость](../monitoring/observability-interview.md) — логирование и мониторинг контейнеров

- [Ansible](ansible-interview.md)
- [ArgoCD и GitOps](argocd-interview.md)
- [HashiCorp Consul](consul-interview.md)
- [Git](git-interview.md)
- [Gradle и Maven](gradle-maven-interview.md)
- [Helm](helm-interview.md)
- [Linux и Bash](linux-interview.md) — файловая система, права, пользователи, процессы и сигналы, shell scripting,…
