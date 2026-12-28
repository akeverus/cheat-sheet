---
title: "Вопросы на собеседовании: Дизайн пайплайнов"
description: "CI/CD pipeline: этапы, Jenkins, GitHub Actions, GitLab CI, Gradle, Docker, тесты, безопасность, оптимизация"
tags:
  - interview
  - cicd
  - pipeline-design-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Дизайн пайплайнов"
  - "CI/CD pipeline interview"
  - "CI/CD собеседование"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Дизайн пайплайнов

Комплексное руководство по вопросам собеседования на тему дизайна `CI/CD` пайплайнов для Senior Java Developer. Охватывает `Jenkins`, `GitHub Actions`, `GitLab CI`, `Gradle`, `Docker`, стратегии тестирования, безопасность и оптимизацию.

## Полезные ссылки

### Официальная документация

- [Jenkins Pipeline](https://www.jenkins.io/doc/book/pipeline/) – документация по `Jenkins Pipeline`
- [GitLab CI/CD](https://docs.gitlab.com/ee/ci/) – документация `GitLab CI/CD`
- [GitHub Actions](https://docs.github.com/en/actions) – документация `GitHub Actions`
- [Gradle Build Tool](https://docs.gradle.org/current/userguide/userguide.html) – руководство `Gradle`
- [Intro to Jenkins Pipelines (Baeldung)](https://www.baeldung.com/ops/jenkins-pipelines) – обзор `Jenkins Pipeline`
- [CI/CD with Spring Boot (Baeldung)](https://www.baeldung.com/spring-boot-ci-cd) – `CI/CD` для `Spring Boot`
- [Dockerizing Spring Boot (Baeldung)](https://www.baeldung.com/spring-boot-docker-images) – `Docker`-образы `Spring Boot`

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы CI/CD pipeline**
- [Q1. (!) Что такое `CI/CD` pipeline и из каких этапов он состоит?](#q1--что-такое-cicd-pipeline-и-из-каких-этапов-он-состоит)
- [Q2. (!) Чем отличается `CI` от `CD` (`continuous delivery` vs `continuous deployment`)?](#q2--чем-отличается-ci-от-cd-continuous-delivery-vs-continuous-deployment)
- [Q3. Как организовать этапы pipeline: последовательно vs параллельно?](#q3-как-организовать-этапы-pipeline-последовательно-vs-параллельно)
- [Q4. (!) Что такое `pipeline as code` и зачем он нужен?](#q4--что-такое-pipeline-as-code-и-зачем-он-нужен)
- [Q5. (!) Как обеспечить быструю обратную связь в pipeline (`fail fast`)?](#q5--как-обеспечить-быструю-обратную-связь-в-pipeline-fail-fast)
- [Q6. Что такое `quality gates` и как их реализовать в pipeline?](#q6-что-такое-quality-gates-и-как-их-реализовать-в-pipeline)

**Jenkins Pipeline**
- [Q7. (!) Чем отличается `Declarative Pipeline` от `Scripted Pipeline` в `Jenkins`?](#q7--чем-отличается-declarative-pipeline-от-scripted-pipeline-в-jenkins)
- [Q8. Что такое `Jenkins Shared Libraries` и когда их использовать?](#q8-что-такое-jenkins-shared-libraries-и-когда-их-использовать)
- [Q9. Как организовать параллельные стадии в `Jenkins Pipeline`?](#q9-как-организовать-параллельные-стадии-в-jenkins-pipeline)

**GitHub Actions и GitLab CI**
- [Q10. (!) Как устроен `workflow` в `GitHub Actions`?](#q10--как-устроен-workflow-в-github-actions)
- [Q11. Что такое `matrix build` и когда его применять?](#q11-что-такое-matrix-build-и-когда-его-применять)
- [Q12. Как настроить `CI/CD` pipeline в `GitLab CI`?](#q12-как-настроить-cicd-pipeline-в-gitlab-ci)

**Артефакты, версионирование и кэширование**
- [Q13. (!) Что такое артефакты pipeline и как их версионировать?](#q13--что-такое-артефакты-pipeline-и-как-их-версионировать)
- [Q14. Как кэшировать зависимости в pipeline (`Gradle`, `Maven`, `npm`)?](#q14-как-кэшировать-зависимости-в-pipeline-gradle-maven-npm)
- [Q15. Как pipeline интегрируется с артефактным репозиторием (`Nexus`, `Artifactory`)?](#q15-как-pipeline-интегрируется-с-артефактным-репозиторием-nexus-artifactory)
- [Q16. Как обеспечить воспроизводимость сборки в pipeline?](#q16-как-обеспечить-воспроизводимость-сборки-в-pipeline)

**Сборка Java-проектов в pipeline**
- [Q17. (!) Как настроить `Gradle` для `CI/CD` pipeline?](#q17--как-настроить-gradle-для-cicd-pipeline)
- [Q18. Как использовать `Gradle Build Cache` в `CI`?](#q18-как-использовать-gradle-build-cache-в-ci)

**Окружения, approval и ветки**
- [Q19. Как организовать pipeline для нескольких окружений (dev, staging, prod)?](#q19-как-организовать-pipeline-для-нескольких-окружений-dev-staging-prod)
- [Q20. Что такое `manual approval` и когда его использовать?](#q20-что-такое-manual-approval-и-когда-его-использовать)
- [Q21. (!) Как pipeline связан с ветками `Git` (`trunk-based`, `GitFlow`)?](#q21--как-pipeline-связан-с-ветками-git-trunk-based-gitflow)
- [Q22. Что такое pipeline для `pull request` (`PR pipeline`)?](#q22-что-такое-pipeline-для-pull-request-pr-pipeline)

**Тесты в pipeline**
- [Q23. (!) Как организовать тесты в pipeline (`unit`, `integration`, `e2e`)?](#q23--как-организовать-тесты-в-pipeline-unit-integration-e2e)
- [Q24. Что такое `smoke test` после деплоя и когда его запускать?](#q24-что-такое-smoke-test-после-деплоя-и-когда-его-запускать)
- [Q25. Как запускать интеграционные тесты с `Testcontainers` в `CI`?](#q25-как-запускать-интеграционные-тесты-с-testcontainers-в-ci)

**Безопасность pipeline**
- [Q26. (!) Что такое секреты в pipeline и как их хранить?](#q26--что-такое-секреты-в-pipeline-и-как-их-хранить)
- [Q27. Как обеспечить безопасность pipeline (`SAST`, `DAST`, сканирование образов)?](#q27-как-обеспечить-безопасность-pipeline-sast-dast-сканирование-образов)

**Docker и контейнеры в pipeline**
- [Q28. (!) Как организовать сборку `Docker`-образа в pipeline?](#q28--как-организовать-сборку-docker-образа-в-pipeline)
- [Q29. Что такое `multi-stage build` и как он ускоряет pipeline?](#q29-что-такое-multi-stage-build-и-как-он-ускоряет-pipeline)

**Стратегии деплоя в pipeline**
- [Q30. Как реализовать `blue-green` и `canary` деплой в pipeline?](#q30-как-реализовать-blue-green-и-canary-деплой-в-pipeline)
- [Q31. (!) Как организовать откат (`rollback`) в pipeline?](#q31--как-организовать-откат-rollback-в-pipeline)
- [Q32. Как обеспечить идемпотентность этапов pipeline?](#q32-как-обеспечить-идемпотентность-этапов-pipeline)

**Специализированные pipeline**
- [Q33. Что такое pipeline для монолита vs микросервисов?](#q33-что-такое-pipeline-для-монолита-vs-микросервисов)
- [Q34. Как организовать pipeline для монорепозитория?](#q34-как-организовать-pipeline-для-монорепозитория)
- [Q35. Что такое pipeline для инфраструктуры (`IaC`, `Terraform`)?](#q35-что-такое-pipeline-для-инфраструктуры-iac-terraform)

**Мониторинг и оптимизация**
- [Q36. Как мониторить и оптимизировать время выполнения pipeline?](#q36-как-мониторить-и-оптимизировать-время-выполнения-pipeline)

**GitOps pipeline и DORA**
- [Q37. (!) Как выглядит GitOps-pipeline с разделением `app` и `config` репозиториев?](#q37--как-выглядит-gitops-pipeline-с-разделением-app-и-config-репозиториев)
- [Q38. Что такое DORA-метрики и как их улучшить через pipeline?](#q38-что-такое-dora-метрики-и-как-их-улучшить-через-pipeline)

---

## Основы `CI/CD` pipeline

## Q1. (!) Что такое `CI/CD` pipeline и из каких этапов он состоит?

**Условие.** В команде Java-сервиса из Git собирают контейнерный образ. Требуется проверять код до публикации образа, а после развёртывания в staging убедиться, что сервис отвечает. В production допускается только образ, проверенный на staging. Выкат в production допускает отдельное согласование.

```text
В команде Java-сервиса из Git собирают контейнерный образ. Требуется проверять код до публикации образа, а после развёртывания в staging убедиться, что сервис отвечает. В production допускается только образ, проверенный на staging. Выкат в production допускает отдельное согласование.
```

```mermaid
flowchart LR
    C["Изменение Java-кода"]
    I["Контейнерный образ"]
    S["Staging"]
    P["Production"]
```

CI/CD pipeline автоматизирует путь изменения от получения исходников до проверок и доставки. Публикация кандидата и развёртывание могут идти в разных workflow. Ручное согласование допустимо. При сбое блокируются зависящие от успеха этапы, а сбор отчётов и уведомления могут выполняться по отдельным условиям.

Смысл pipeline – заменить ручные операции («собери, прогони тесты, выложи») воспроизводимым процессом, одинаковым для каждого коммита. Этапы выстроены по принципу «дёшево и быстро – раньше»: сначала компиляция и быстрые тесты, в конце – дорогой деплой.

**Типичные этапы:**

```mermaid
graph LR
    A[Checkout] --> B[Build]
    B --> C[Unit Tests]
    C --> D[Integration Tests]
    D --> E[Code Analysis]
    E --> F[Build Image]
    F --> G[Push to Registry]
    G --> H[Deploy Dev]
    H --> I[Deploy Staging]
    I --> J[Deploy Prod]
```

1. **`Checkout`** – получение кода из репозитория
2. **`Build`** – компиляция (`Gradle`, `Maven`)
3. **`Unit Tests`** – быстрые юнит-тесты
4. **`Integration Tests`** – тесты с БД, внешними сервисами (см. [интеграционное тестирование](../testing/integration-testing-interview.md))
5. **`Static Analysis`** – линтеры, `SonarQube`, `Checkstyle`
6. **`Build Image`** – сборка `Docker`-образа (см. [Docker](../devops/docker-interview.md))
7. **`Push to Registry`** – публикация образа в `Harbor`, `ECR`, `Nexus`
8. **`Deploy`** – развёртывание в окружения (dev -> staging -> prod)
9. **`Smoke/Health Check`** – проверка работоспособности после деплоя

Дополнительно подключают: security scan (`Trivy`, `OWASP`), нагрузочные тесты, approval gates перед prod.

**Главная мысль для собеседования:** этапы расположены не случайно – порядок задаёт стоимость ошибки. Чем раньше упадёт сборка, тем дешевле обходится фидбэк разработчику.

## Q2. (!) Чем отличается `CI` от `CD` (`continuous delivery` vs `continuous deployment`)?

**Условие.** Команда A часто сливает небольшие изменения и проверяет сборку и тесты. Команда B дополнительно готовит и проверяет релизный артефакт, но выкат в production запускает дежурный. У команды C успешный кандидат выкатывается автоматически по политике релизов.

```text
Команда A часто сливает небольшие изменения и проверяет сборку и тесты. Команда B дополнительно готовит и проверяет релизный артефакт, но выкат в production запускает дежурный. У команды C успешный кандидат выкатывается автоматически по политике релизов.
```

| Аспект | `CI` | `CD` (Delivery) | `CD` (Deployment) |
|--------|------|-----------------|-------------------|
| Цель | Быстрая обратная связь | Код всегда готов к релизу | Автоматический деплой |
| Деплой в prod | Нет | Ручной / по approval | Автоматический |
| Частота релизов | Зависит от процесса доставки | По решению команды | По автоматической политике выпуска |
| Требования | Тесты, сборка | + staging, quality gates | + полная автоматизация |

Три аббревиатуры описывают три уровня автоматизации, надстроенные друг над другом: каждый следующий включает предыдущий и добавляет автоматизацию ещё одного ручного шага.

- **`CI` (`Continuous Integration`)** – изменения часто интегрируют в общую ветку и проверяют автоматической сборкой и тестами. Решает проблему «у меня всё работало»: интеграционные конфликты между ветками всплывают сразу, а не на этапе релиза.
- **`CD` (`Continuous Delivery`)** – поддерживает проверенный результат в состоянии готовности к выпуску по запросу. В сценарии B момент выката выбирает человек.
- **`CD` (`Continuous Deployment`)** – снимает последний ручной шаг: после зелёного pipeline код уезжает в prod автоматически, без участия человека.

**Ключевое различие, которое любят спрашивать:** `Continuous Delivery` и `Continuous Deployment` отличаются ровно одним – кто нажимает кнопку «в prod». В delivery это человек (approval), в deployment – сам pipeline. В A наблюдается CI, в B подготовка управляемого релиза, в C автоматический выпуск. Конкретные правила могут учитывать пакетирование, окна выката и состояние окружения.

## Q3. Как организовать этапы pipeline: последовательно vs параллельно?

**Условие.** GitHub Actions, в наличии три runner, ошибок и ожидания агентов нет. Длительности заданы в секундах. Ограничения между jobs приведены в YAML.

```yaml
# GitHub Actions. Доступны три runner, ошибок и ожидания агентов нет.
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - run: sleep 60
  unit:
    needs: build
    runs-on: ubuntu-latest
    steps:
      - run: sleep 90
  lint:
    needs: build
    runs-on: ubuntu-latest
    steps:
      - run: sleep 30
  integration:
    needs: [unit, lint]
    runs-on: ubuntu-latest
    steps:
      - run: sleep 120
```

```mermaid
flowchart TD
    B["build · 60 с"] --> U["unit · 90 с"]
    B --> L["lint · 30 с"]
    U --> I["integration · 120 с"]
    L --> I
```

Моделируйте отдельно зависимость по данным и требование получить успешный результат проверки. В видимом примере `needs` задаёт второе. Чтобы передать файлы, нужен отдельный механизм.

- **Последовательное** выполнение – каждый этап стартует после успеха предыдущего. Обязательно там, где есть зависимость по данным: сборка → тесты → образ (тесты нужен скомпилированный код, образ – собранный jar).
- **Параллельное** – независимые проверки идут одновременно. Линтер, юнит-тесты и SpotBugs работают с одним и тем же исходником и не мешают друг другу, поэтому их можно запускать вместе. При достаточном числе runner время одновременного участка определяется самой долгой веткой. В видимом примере критический путь занимает 60 + 90 + 120 = 270 с без накладных расходов.

```mermaid
graph TD
    A[Build] --> B[Unit Tests]
    A --> C[Lint / Checkstyle]
    A --> D[SpotBugs]
    B --> E[Integration Tests]
    C --> E
    D --> E
    E --> F[Build Docker Image]
```

**Пример параллельных этапов в `GitHub Actions`:**

```yaml
# checkout и установка JDK входят в init composite action проекта.
jobs:
  build:
    runs-on: ubuntu-24.04
    steps:
      - uses: actions/checkout@v4
      - uses: ./.github/actions/setup-java-build
      - run: ./gradlew assemble
  unit:
    needs: build
    runs-on: ubuntu-24.04
    steps:
      - uses: actions/checkout@v4
      - uses: ./.github/actions/setup-java-build
      - run: ./gradlew test
  lint:
    needs: build
    runs-on: ubuntu-24.04
    steps:
      - uses: actions/checkout@v4
      - uses: ./.github/actions/setup-java-build
      - run: ./gradlew checkstyleMain
  integration:
    needs: [unit, lint]
    runs-on: ubuntu-24.04
    steps:
      - uses: actions/checkout@v4
      - uses: ./.github/actions/setup-java-build
      - run: ./gradlew integrationTest
```

`needs` задаёт барьер по статусу. Здесь `integration` ждёт успеха обеих проверок. На новой VM задача `test` сама соберёт нужные классы. Если нужны байты из `assemble`, сохраните файл в первой job и скачайте его во второй, как в Q10.

## Q4. (!) Что такое `pipeline as code` и зачем он нужен?

**Условие.** Для одной ветки Jenkins выполняет проверки A и B, для другой только A. Порядок меняли в настройках job. Команде нужна история изменений порядка, ревью и возможность связать версию логики сборки с Git-ревизией приложения.

```text
Для одной ветки Jenkins выполняет проверки A и B, для другой только A. Порядок меняли в настройках job. Команде нужна история изменений порядка, ревью и возможность связать версию логики сборки с Git-ревизией приложения.
```

**`Pipeline as code`** – описание `pipeline` файлом, который лежит рядом с кодом в репозитории, а не настройками, накликанными в `UI` `CI`-системы. Pipeline становится частью кодовой базы и подчиняется тем же правилам: версионируется, ревьюится, откатывается.

| CI-система | Файл |
|------------|------|
| `Jenkins` | `Jenkinsfile` |
| `GitLab CI` | `.gitlab-ci.yml` |
| `GitHub Actions` | `.github/workflows/*.yml` |

**Зачем это нужно (и почему UI-конфиги – антипаттерн):**
- **Версионирование** – изменение `pipeline` проходит через `PR` и `code review`, как любой код; нельзя «по-тихому» поправить сборку в обход команды.
- **Воспроизводимость** – откатили коммит → откатился и pipeline вместе с ним; исторический checkout возвращает Jenkinsfile из той же ревизии. Настройки job, версии плагинов, общие библиотеки и секреты версионируются отдельно.
- **Аудит** – вся история «кто и когда менял сборку» лежит в `Git`, а не теряется в кликах по веб-интерфейсу.
- **Единый источник правды** – многофилиальный job забирает Jenkinsfile из SCM по настроенной ревизии. Права на изменение job и правила protected branch по-прежнему важны.

**Пример `Jenkinsfile` (Declarative):**

```groovy
pipeline {
    agent { label 'java21-docker' }
    stages {
        stage('Build') {
            steps { sh './gradlew assemble' }
        }
        stage('Test') {
            steps { sh './gradlew test' }
        }
        stage('Docker') {
            when { branch 'main' }
            steps {
                sh 'docker build -t registry.example.com/myapp:${GIT_COMMIT} .'
                sh 'docker push registry.example.com/myapp:${GIT_COMMIT}'
            }
        }
    }
    post {
        always { junit '**/build/test-results/**/*.xml' }
        failure { slackSend channel: '#builds', message: "Build failed: ${env.JOB_NAME}" }
    }
}
```

Для этого Multibranch Pipeline agent с меткой `java21-docker` уже настроен на доступ к Docker и ограниченную публикацию из основной ветки.

## Q5. (!) Как обеспечить быструю обратную связь в pipeline (`fail fast`)?

**Условие.** Два runner свободны. Линтер длится 10 с и не требует компиляции. Сборка длится 30 с, а после неё запускаются unit-тесты на 60 с. Интеграционные проверки на 5 мин разрешены только после успеха линтера и unit-тестов. Линтер в этом запуске завершился ошибкой.

```text
Два runner свободны. Линтер длится 10 с и не требует компиляции. Сборка длится 30 с, а после неё запускаются unit-тесты на 60 с. Интеграционные проверки на 5 мин разрешены только после успеха линтера и unit-тестов. Линтер в этом запуске завершился ошибкой.
```

```mermaid
flowchart LR
    L["Линтер · 10 с · ошибка"]
    C["Компиляция · 30 с"] --> U["Unit · 60 с"]
    L --> I["Интеграция · 5 мин"]
    U --> I
```

`Fail fast` – это стратегия «сломайся как можно раньше и дешевле»: pipeline проектируют так, чтобы дефект всплыл на первых секундах, а не после 20 минут прогона. Чем быстрее разработчик узнаёт о поломке, тем дешевле она в починке – контекст ещё в голове.

Принципы `fail fast`:

1. **Быстрые этапы первыми** – `lint`, `compile`, `unit tests` (секунды) ставят перед `integration` и `e2e` (минуты). Опечатка должна валить сборку за 10 секунд на линтере, а не за 15 минут на e2e.
2. **Остановка при первом падении** – если код не компилируется, нет смысла гонять тесты; ресурсы runner-а не тратятся впустую.
3. **Параллельность** – независимые проверки идут одновременно, чтобы суммарное время фидбэка было равно самой долгой из них.
4. **Кэширование** – зависимости не скачиваются заново на каждом запуске, иначе быстрые этапы перестают быть быстрыми.
5. **Инкрементальная сборка** – пересобирается только изменённое, а не весь проект целиком.

```mermaid
graph LR
    A[Lint<br/>10s] --> B[Compile<br/>30s]
    B --> C[Unit Tests<br/>1m]
    C --> D[Integration Tests<br/>5m]
    D --> E[E2E Tests<br/>15m]
    style A fill:#90EE90
    style B fill:#90EE90
    style C fill:#FFFF99
    style D fill:#FFD700
    style E fill:#FFA500
```

**Как это включается в `GitHub Actions`:** `fail-fast: true` в матрице отменяет остальные комбинации при падении одной. Зависимости между jobs (`needs`) гарантируют, что тяжёлые этапы вообще не стартуют при сломанной сборке – движок их пропускает.

В сценарии ошибка видна через 10 с. Интеграция пропускается по обычному условию успеха зависимостей. Уже запущенная независимая компиляция сама по себе из-за `needs` не отменяется. Сравнивайте время до первого сигнала и время до завершения всего прогона.

## Q6. Что такое `quality gates` и как их реализовать в pipeline?

**Условие.** Gradle 8.14.3 и JaCoCo. Тесты прошли. Отчёт показывает 780 покрытых инструкций из 1000 инструкций выбранного набора классов. Порог для того же набора и счётчика INSTRUCTION равен 80%. Публикация зависит от успеха check. Как обеспечить соблюдение порога?

```text
Gradle 8.14.3 и JaCoCo. Тесты прошли. Отчёт показывает 780 покрытых инструкций из 1000 инструкций выбранного набора классов. Порог для того же набора и счётчика INSTRUCTION равен 80%. Публикация зависит от успеха check. Как обеспечить соблюдение порога?
```

**`Quality gate`** – автоматический порог качества: набор критериев, которые код обязан выполнить, чтобы двигаться дальше по pipeline. Не выполнен хотя бы один – pipeline падает, и код не продвигается. Это превращает «договорённости о качестве» в обязательное к исполнению правило, которое нельзя обойти забывчивостью или спешкой.

**Типичные quality gates:**
- Покрытие тестами >= 80% (`JaCoCo`)
- 0 критических/блокирующих issues в `SonarQube`
- Все `unit`/`integration` тесты зелёные
- Нет критических уязвимостей в зависимостях (`OWASP`)
- `Docker`-образ прошёл сканирование (`Trivy`)

**Пример `Gradle` с `JaCoCo` quality gate:**

```groovy
jacocoTestCoverageVerification {
    violationRules {
        rule {
            element = 'BUNDLE'
            limit {
                counter = 'INSTRUCTION'
                value = 'COVEREDRATIO'
                minimum = 0.80
            }
        }
        rule {
            element = 'CLASS'
            excludes = ['*.config.*', '*.dto.*']
            limit {
                counter = 'LINE'
                minimum = 0.70
            }
        }
    }
}

jacocoTestCoverageVerification.dependsOn test
check.dependsOn jacocoTestCoverageVerification
```

В `SonarQube` quality gate настраивается через UI или `API`, а pipeline дожидается вердикта: в `Jenkins` это `waitForQualityGate()`, в `GitHub Actions` – action `sonar-quality-gate-check`. Без этого ожидания pipeline отправит код дальше до того, как SonarQube закончит анализ, и gate станет бесполезным.

**Подводный камень:** слишком строгие gates на старте проекта (например, 90% покрытия на legacy-кодовой базе) приводят к тому, что команда начинает их обходить (`@SuppressWarnings`, исключения в конфиге). Gate должен быть достижимым, иначе его перестают воспринимать всерьёз.

780 / 1000 = 78%. Отчёт показывает нарушение, а `jacocoTestCoverageVerification` делает `check` неуспешным. Второе правило независимо проверяет строки отдельных классов. При пустой области измерения доля не определена. Проверяйте наличие данных отдельно до выпуска. Для Jenkins с SonarQube Server 2026.1 LTA передайте task ID через `withSonarQubeEnv`, настройте webhook и ограничьте время ожидания gate. [JaCoCo в Gradle 8.14.3](https://docs.gradle.org/8.14.3/userguide/jacoco_plugin.html), [SonarQube Pipeline Pause](https://docs.sonarsource.com/sonarqube-server/2026.1/analyzing-source-code/ci-integration/jenkins-integration/pipeline-pause)


---

## `Jenkins Pipeline`

## Q7. (!) Чем отличается `Declarative Pipeline` от `Scripted Pipeline` в `Jenkins`?

**Условие.** В Jenkins с Pipeline: Declarative 2.x проверяют два Jenkinsfile. Первый должен давать унифицированные стадии, условия веток и обработку исхода. Второму нужно формировать набор шагов по данным, доступным только при выполнении. Один проект совмещает обе потребности.

```text
В Jenkins с Pipeline: Declarative 2.x проверяют два Jenkinsfile. Первый должен давать унифицированные стадии, условия веток и обработку исхода. Второму нужно формировать набор шагов по данным, доступным только при выполнении. Один проект совмещает обе потребности.
```

| Аспект | `Declarative` | `Scripted` |
|--------|--------------|-----------|
| Синтаксис | Структурированный (`pipeline {}`) | Произвольный `Groovy` (`node {}`) |
| Валидация | Ранняя проверка модели и синтаксиса, ошибки выполнения остаются | Проверка синтаксиса Groovy и выполнение отдельных веток |
| Гибкость | Директивы модели и блок `script` | Императивный Groovy в рамках Pipeline CPS и настроек sandbox |
| Обработка ошибок | Блок `post {}` | `try/catch/finally` |
| Рекомендация | Для большинства проектов | Для сложной логики |

Оба – способы написать `Jenkinsfile`, но с разным балансом «строгость против свободы». `Declarative` – это DSL с фиксированной структурой (`pipeline { stages { stage {} } }`), которую Jenkins валидирует ещё до запуска. `Scripted` – почти чистый `Groovy` внутри `node {}`, где можно писать императивную логику. Ограничения Pipeline CPS и sandbox применяются к обоим стилям.

Для типовых стадий задайте общую структуру Declarative. Динамические части можно оставить в локальном блоке `script` либо выделить в библиотеку.

**`Declarative Pipeline`** (рекомендуемый по умолчанию):

```groovy
pipeline {
    agent any
    environment {
        REGISTRY = 'registry.example.com'
    }
    stages {
        stage('Build & Test') {
            steps {
                sh './gradlew clean build'
            }
            post {
                always {
                    junit '**/build/test-results/test/*.xml'
                    jacoco execPattern: '**/build/jacoco/*.exec'
                }
            }
        }
        stage('SonarQube') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh './gradlew sonar'
                }
                waitForQualityGate abortPipeline: true
            }
        }
        stage('Docker Build & Push') {
            when { branch 'main' }
            steps {
                sh "docker build -t ${REGISTRY}/myapp:${GIT_COMMIT[0..7]} ."
                sh "docker push ${REGISTRY}/myapp:${GIT_COMMIT[0..7]}"
            }
        }
    }
    post {
        failure {
            slackSend channel: '#ci-alerts', message: "FAILED: ${env.JOB_NAME} #${env.BUILD_NUMBER}"
        }
    }
}
```

**`Scripted Pipeline`** – для сложных сценариев с условной логикой:

```groovy
node {
    try {
        stage('Build') { sh './gradlew assemble' }
        stage('Test')  { sh './gradlew test' }

        if (env.BRANCH_NAME == 'main') {
            stage('Deploy') {
                sh './ci/publish-candidate.sh'
            }
        }
    } catch (e) {
        slackSend message: "Build failed: ${env.JOB_NAME} #${env.BUILD_NUMBER}"
        throw e
    } finally {
        junit testResults: '**/build/test-results/**/*.xml', allowEmptyResults: true
    }
}
```

**Что сказать на собеседовании:** по умолчанию – `Declarative`, структура проверяется до выполнения шагов. К `Scripted` переходят точечно – когда нужна нетривиальная логика (динамическая генерация стадий, сложные циклы), которую декларативный синтаксис не выражает. Распространённый гибрид – `Declarative` с блоком `script {}` внутри `steps`, куда прячут небольшие куски императивного `Groovy`, не теряя структуру всего pipeline.

## Q8. Что такое `Jenkins Shared Libraries` и когда их использовать?

**Условие.** Двенадцать Jenkinsfile копируют одинаковые шаги сборки и публикации. Владельцы приложений хотят обновлять их постепенно и иметь возможность оставить проект на прежней версии. Право менять общий код должно принадлежать отдельной группе.

```text
Двенадцать Jenkinsfile копируют одинаковые шаги сборки и публикации. Владельцы приложений хотят обновлять их постепенно и иметь возможность оставить проект на прежней версии. Право менять общий код должно принадлежать отдельной группе.
```

**`Shared Libraries`** – переиспользуемые `Groovy`-библиотеки в отдельном `Git`-репозитории, которые подключаются к `Jenkinsfile`. Решают проблему копипасты: вместо того чтобы дублировать одинаковую логику сборки и деплоя в сотне `Jenkinsfile`, её описывают один раз в библиотеке, а проекты вызывают готовую функцию. Потребители с плавающей версией получают обновление при очередном разрешении версии. При закреплённой версии проект обновляется отдельным изменением Jenkinsfile.

**Структура:**

```
jenkins-shared-library/
├── vars/
│   ├── buildJavaApp.groovy      # глобальные функции
│   └── deployToK8s.groovy
├── src/
│   └── com/example/pipeline/    # классы Groovy
└── resources/                    # шаблоны, конфиги
```

**Определение (`vars/buildJavaApp.groovy`):**

```groovy
def call(Map config = [:]) {
    pipeline {
        agent { docker { image config.jdkImage ?: 'eclipse-temurin:21-jdk' } }
        stages {
            stage('Build') { steps { sh './gradlew assemble' } }
            stage('Test')  { steps { sh './gradlew test' } }
            stage('Publish') {
                when { branch 'main' }
                steps { sh './gradlew publish' }
            }
        }
    }
}
```

**Использование в `Jenkinsfile`:**

```groovy
@Library('my-shared-lib@v2.4.1') _
buildJavaApp(jdkImage: 'eclipse-temurin:21-jdk')
```

**Когда применять:** когда несколько проектов повторяют один процесс и согласовано, кто сопровождает общую реализацию, когда нужны единые шаги в защищённых job; когда логику работы с секретами и credentials хочется централизовать и не размазывать по проектам.

**Подводный камень:** Trusted global library может вызывать API вне sandbox. Ограничьте запись в её репозиторий и используйте закреплённую ревизию. Untrusted library выполняется в Groovy sandbox. Без `code review` и контроля доступа к её репозиторию любой, кто меняет библиотеку, по сути меняет поведение всех pipeline сразу – это и сила, и риск.

## Q9. Как организовать параллельные стадии в `Jenkins Pipeline`?

**Условие.** Jenkins Declarative Pipeline. У pipeline задан `agent any`, ветки не переопределяют агент и рабочий каталог. Требуется разобрать размещение проверок и поведение при сбое.

```groovy
// Declarative Pipeline. На верхнем уровне pipeline задан agent any.
// Внутри веток собственных agent и dir нет.
stage('Checks') {
    failFast true
    parallel {
        stage('Unit') { steps { sh './gradlew test' } }
        stage('Lint') { steps { sh './gradlew checkstyleMain' } }
    }
}
```

Параллельные стадии в Jenkins описываются директивой `parallel` внутри `stage`: вложенные в неё `stage` выполняются одновременно, а не друг за другом.

```groovy
pipeline {
    agent any
    stages {
        stage('Build') {
            steps { sh './gradlew assemble' }
        }
        stage('Parallel Checks') {
            parallel {
                stage('Unit Tests') {
                    steps { sh './gradlew test' }
                }
                stage('Checkstyle') {
                    steps { sh './gradlew checkstyleMain' }
                }
                stage('SpotBugs') {
                    steps { sh './gradlew spotbugsMain' }
                }
            }
            failFast true  // при падении одного – остановить остальные
        }
        stage('Integration Tests') {
            steps { sh './gradlew integrationTest' }
        }
    }
}
```

`failFast true` останавливает все параллельные ветки, как только падает любая из них, – нет смысла дожидаться SpotBugs, если уже упали тесты. При верхнеуровневом `agent any` и без переопределения ветки используют выделенный агент и workspace. Для отдельных агентов задайте `agent` на уровне параллельных стадий и учтите доступность executor, checkout и передачу артефактов.

**Нюанс:** параллельные стадии на одном агенте делят его ресурсы (CPU, память, рабочую директорию). Если три тяжёлые стадии запустить на слабом агенте, они замедлят друг друга – выигрыша от параллелизма может не быть. Реальное ускорение даёт распределение по нескольким нодам.

---

## `GitHub Actions` и `GitLab CI`

## Q10. (!) Как устроен `workflow` в `GitHub Actions`?

**Условие.** GitHub.com, два стандартных GitHub-hosted Linux runner. `build` записал `build.txt` в рабочую директорию. `test` запускает команду из показанного workflow.

```yaml
# GitHub.com, два стандартных GitHub-hosted Linux runner.
on: [push]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - run: echo candidate > build.txt
  test:
    needs: build
    runs-on: ubuntu-latest
    steps:
      - run: cat build.txt
```

`Workflow` в `GitHub Actions` – это `YAML`-файл в `.github/workflows/`, описывающий, что и при каком событии должно автоматически выполниться. Модель строится из четырёх вложенных уровней, и на собеседовании важно не путать их иерархию.

**Иерархия концепций (от большего к меньшему):**
- **`Workflow`** – весь процесс целиком, запускаемый по триггеру (push, PR, расписание).
- **`Job`** – набор шагов на одном runner; jobs по умолчанию параллельны, а зависимости задаются через `needs`. На стандартном GitHub-hosted runner каждый job получает отдельную VM. Self-hosted runner может сохранять локальное состояние, однако зависимость `needs` не переносит workspace. Для передачи файлов используйте артефакты, а для небольших значений job outputs.
- **`Step`** – атомарный шаг внутри job: либо shell-команда (`run`), либо вызов action (`uses`). Steps внутри job всегда последовательны и делят рабочую директорию.
- **`Action`** – переиспользуемый компонент-«кубик» (аналог `Jenkins Shared Library`), который подключают через `uses`, не дублируя его реализацию.

Добавьте следующие шаги после записи файла в `build` и перед чтением в `test`. [Передача файлов между jobs](https://docs.github.com/en/actions/tutorials/store-and-share-data)

```yaml
# В конце build.steps
- uses: actions/upload-artifact@v4
  with: { name: candidate, path: build.txt, if-no-files-found: error }
# В начале test.steps
- uses: actions/download-artifact@v4
  with: { name: candidate }
```

**Пример для Java и Gradle**

Проект выпускает один `build/libs/app.jar`. Dockerfile копирует `dist/app.jar` без пересборки. Тесты проверяют ревизию, а на staging проверяется сам образ. У каждого окружения свои ограниченные права kubectl и переменная `SMOKE_URL`. Команда исключила параллельные изменения Deployment. Проектный скрипт проверяет по этому адресу экземпляр с указанным digest и успешный ответ ключевого маршрута. При несовпадении или ошибке скрипт завершается с ненулевым кодом.

```yaml
name: CI/CD Pipeline
on:
  push:
    branches: [main, release/*]
  pull_request:
    branches: [main]

permissions:
  contents: read

jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: 21
          cache: gradle
      - run: ./gradlew assemble
      - uses: actions/upload-artifact@v4
        with:
          name: app-jar
          path: build/libs/app.jar
          if-no-files-found: error

  test:
    needs: build
    runs-on: ubuntu-latest
    services:
      postgres:
        image: postgres:16
        env:
          POSTGRES_DB: testdb
          POSTGRES_PASSWORD: test
        ports: ['5432:5432']
        options: >-
          --health-cmd "pg_isready -U postgres -d testdb"
          --health-interval 5s
          --health-timeout 3s
          --health-retries 10
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with: { distribution: temurin, java-version: 21, cache: gradle }
      - run: ./gradlew test integrationTest
        env:
          SPRING_DATASOURCE_URL: jdbc:postgresql://localhost:5432/testdb
          SPRING_DATASOURCE_USERNAME: postgres
          SPRING_DATASOURCE_PASSWORD: test
      - uses: actions/upload-artifact@v4
        if: always()
        with:
          name: test-reports
          path: build/reports/tests/

  docker:
    outputs:
      digest: ${{ steps.image.outputs.digest }}
    permissions:
      contents: read
      packages: write
    needs: test
    if: github.ref == 'refs/heads/main'
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/download-artifact@v4
        with: { name: app-jar, path: dist }
      - uses: docker/login-action@v3
        with:
          registry: ghcr.io
          username: ${{ github.actor }}
          password: ${{ secrets.GITHUB_TOKEN }}
      - uses: docker/build-push-action@v6
        id: image
        with:
          context: .
          push: true
          tags: ghcr.io/${{ github.repository }}:${{ github.sha }}

  deploy-staging:
    needs: docker
    runs-on: ubuntu-latest
    environment: staging
    outputs:
      verified_digest: ${{ steps.verify.outputs.verified_digest }}
    steps:
      - uses: actions/checkout@v4
      - id: verify
        env:
          DIGEST: ${{ needs.docker.outputs.digest }}
          URL: ${{ vars.SMOKE_URL }}
        run: |
          set -eu
          kubectl -n staging set image deployment/myapp myapp=ghcr.io/${{ github.repository }}@$DIGEST
          kubectl -n staging rollout status deployment/myapp --timeout=5m
          ./ci/verify-release.sh "$URL" "$DIGEST"
          echo "verified_digest=$DIGEST" >> "$GITHUB_OUTPUT"

  deploy-prod:
    needs: deploy-staging
    runs-on: ubuntu-latest
    environment:
      name: production
      url: https://myapp.example.com
    steps:
      - uses: actions/checkout@v4
      - id: verify
        env:
          DIGEST: ${{ needs.deploy-staging.outputs.verified_digest }}
          URL: ${{ vars.SMOKE_URL }}
        run: |
          set -eu
          kubectl -n production set image deployment/myapp myapp=ghcr.io/${{ github.repository }}@$DIGEST
          kubectl -n production rollout status deployment/myapp --timeout=5m
          ./ci/verify-release.sh "$URL" "$DIGEST"
```

В задаче для выбора `test` запускается после успешного `build` и не находит `build.txt`. В полном примере локальный контекст `context: .` включает скачанный JAR. Только после rollout и проверки маршрута staging выдаёт `verified_digest`. Production проверяет тот же образ. [Синтаксис GitHub Actions](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax)

## Q11. Что такое `matrix build` и когда его применять?

**Условие.** GitHub Actions. Все комбинации обязательны, исключений нет. Windows с JDK 17 завершился ошибкой первым.

```yaml
# GitHub Actions. Исключений из матрицы нет.
# Все комбинации обязательны. Windows с JDK 17 завершается ошибкой первым.
strategy:
  fail-fast: true
  matrix:
    java: [17, 21]
    os: [ubuntu-24.04, windows-2022]
runs-on: ${{ matrix.os }}
```

**`Matrix build`** – способ прогнать один и тот же job на всех комбинациях заданных параметров (версия `Java`, ОС, БД), не дублируя его описание. Вместо того чтобы копировать job четыре раза под Java 17/21 на Linux/Windows, описывают одну матрицу – движок сам разворачивает её в четыре параллельных job. Это инструмент для проверки совместимости: «работает ли мой код на всех платформах, которые мы обещаем поддерживать».

```yaml
jobs:
  test:
    strategy:
      fail-fast: true
      matrix:
        java: [17, 21]
        os: [ubuntu-latest, windows-latest]
    runs-on: ${{ matrix.os }}
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: ${{ matrix.java }}
          cache: gradle
      - run: ./gradlew test
```

**Когда применять:**
- Библиотеки с поддержкой нескольких версий `Java` (17, 21)
- Кроссплатформенные проекты
- Тестирование с разными СУБД (`PostgreSQL`, `MySQL`)

**Подводный камень:** комбинации перемножаются. Матрица `2 x 2` – это уже 4 job, а `3 x 3 x 3` – 27, и все они едят минуты runner-ов. Раздувать матрицу без необходимости дорого; добавляйте измерение, только если реально обещаете поддержку этой комбинации. `fail-fast: true` отменяет ожидающие и выполняющиеся комбинации при отказе обязательной комбинации. Уже завершённые результаты остаются. `continue-on-error: true` на отдельной комбинации позволяет считать её экспериментальной. `max-parallel` ограничивает число одновременных прогонов. В сценарии четыре комбинации, а для полной диагностики всех четырёх следует отключить отмену при первой ошибке.

## Q12. Как настроить `CI/CD` pipeline в `GitLab CI`?

**Условие.** GitLab 18.x, pipeline ветки main, автоматические проверки прошли. Ручное задание ещё никто не запускал.

```yaml
# GitLab 18.x, pipeline ветки main, все автоматические проверки зелёные.
stages: [test, deploy]
test:
  stage: test
  script: ./gradlew test
deploy:
  stage: deploy
  rules:
    - if: '$CI_COMMIT_BRANCH == "main"'
      when: manual
  script: ./ci/deploy-prod.sh
```

В GitLab CI job находятся в `.gitlab-ci.yml`. По умолчанию стадии образуют барьеры, а jobs одной стадии могут идти параллельно. `needs` задаёт граф и может запускать job до завершения всей предыдущей стадии. `rules` определяет, попадёт ли job в pipeline.

```yaml
stages:
  - build
  - test
  - analyze
  - docker
  - deploy

variables:
  GRADLE_OPTS: "-Dorg.gradle.daemon=false"
  GRADLE_USER_HOME: "$CI_PROJECT_DIR/.gradle"

cache:
  key: ${CI_COMMIT_REF_SLUG}
  paths:
    - .gradle/

build:
  stage: build
  image: eclipse-temurin:21-jdk
  script:
    - ./gradlew assemble
  artifacts:
    paths:
      - build/libs/*.jar
    expire_in: 1 hour

unit-tests:
  stage: test
  image: eclipse-temurin:21-jdk
  script:
    - ./gradlew test
  artifacts:
    reports:
      junit: build/test-results/test/*.xml

integration-tests:
  stage: test
  image: eclipse-temurin:21-jdk
  services:
    - postgres:16
  variables:
    POSTGRES_DB: testdb
    POSTGRES_PASSWORD: test
    SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/testdb
    SPRING_DATASOURCE_USERNAME: postgres
    SPRING_DATASOURCE_PASSWORD: test
  script:
    - ./gradlew integrationTest

sonar:
  stage: analyze
  script:
    - ./gradlew sonar -Dsonar.host.url=$SONAR_URL -Dsonar.token=$SONAR_TOKEN
  rules:
    - if: $CI_PIPELINE_SOURCE == "merge_request_event"

docker-build:
  stage: docker
  image: docker:27
  before_script: ["apk add --no-cache jq"]
  services:
    - docker:27-dind
  script:
    - printf "%s" "$CI_REGISTRY_PASSWORD" | docker login -u "$CI_REGISTRY_USER" --password-stdin "$CI_REGISTRY"
    - docker buildx build --push --metadata-file meta.json -t "$CI_REGISTRY_IMAGE:$CI_COMMIT_SHA" .
    - jq -er '."containerimage.digest" | select(test("^sha256:[0-9a-f]{64}$"))' meta.json > digest.txt
  artifacts:
    paths: [digest.txt]
  rules:
    - if: $CI_COMMIT_BRANCH == "main"

deploy-prod:
  stage: deploy
  dependencies: [docker-build]
  environment: production
  script:
    - digest=$(cat digest.txt)
    - kubectl set image deployment/myapp myapp="$CI_REGISTRY_IMAGE@$digest"
    - kubectl rollout status deployment/myapp --timeout=5m
    - ./ci/verify-release.sh "$SMOKE_URL" "$digest"
  rules:
    - if: $CI_COMMIT_BRANCH == "main"
      when: manual
      allow_failure: false
```

**Чем `GitLab CI` отличается от `GitHub Actions` (полезно для сравнения на собеседовании):**
- Container registry встроен в сам GitLab – переменные `CI_REGISTRY_*` дают адрес и credentials при включённом registry. Для push всё равно нужен `docker login` или эквивалентная авторизация.
- `services` поднимают sidecar-контейнеры (например, `postgres:16`) рядом с job – аналог `services` в Actions.
- Условия запуска описываются через `rules` (а не `if`, как в Actions); `when: manual` превращает job в кнопку для ручного запуска.
- `artifacts:reports:junit` автоматически подтягивает результаты тестов прямо в интерфейс merge request – видно, какой тест упал, без копания в логах.

В видимом GitLab 18.x job `when: manual` внутри `rules` по умолчанию блокирующий (`allow_failure: false`). На уровне job у manual по умолчанию `allow_failure: true`. Полный образец с DinD требует подготовленного runner для доверенных задач, а deploy требует kubeconfig с ограниченными правами. Тег SHA в этом примере служит поисковым указателем. Buildx записывает digest в [метаданные сборки](https://docs.docker.com/reference/cli/docker/buildx/build/#metadata-file). Срок хранения файла должен покрывать ожидание согласования. Задача integrationTest ждёт доступности postgres и использует переменные Spring. На выделенном deploy-runner скрипт из Q10 сверяет ревизию и проверяет ключевой запрос к ней. [Ручные задания GitLab](https://docs.gitlab.com/ci/jobs/job_control/), [Аутентификация registry](https://docs.gitlab.com/user/packages/container_registry/authenticate_with_container_registry/)


---

## Артефакты, версионирование и кэширование

## Q13. (!) Что такое артефакты pipeline и как их версионировать?

**Условие.** Registry хранит образ, успешно прошедший staging. Он опубликован под тегом 1.2.3 и записан в журнале релиза с digest A. По тому же коммиту повторная сборка дала digest B. Политика registry разрешает менять теги. Требуется выкатить уже проверенную сборку.

```text
Registry хранит образ, успешно прошедший staging. Он опубликован под тегом 1.2.3 и записан в журнале релиза с digest A. По тому же коммиту повторная сборка дала digest B. Политика registry разрешает менять теги. Требуется выкатить уже проверенную сборку.
```

Артефакт CI может быть отчётом, логом или файлом сборки. Для выпуска свяжите ревизию кода и запуск сборки с конкретным содержимым JAR или образа. При повторной сборке того же коммита содержимое может измениться.

**Стратегии версионирования:**

| Стратегия | Пример тега | Использование |
|-----------|-------------|---------------|
| `Semver` | `1.2.3` | Релизы, библиотеки |
| Git `SHA` | `abc1234` | Dev/staging образы |
| Semver + build | `1.2.3-rc.5` | Release candidate |
| Branch + SHA | `main-abc1234` | Feature-ветки |

**Правила (и почему они важны):**
- **Один тег – один артефакт навсегда:** опубликованный тег не перезаписывают. Иначе `myapp:1.2.3` сегодня и завтра – разные образы, и теряется смысл версии.
- `latest` является обычным тегом и не гарантирует свежесть. При разрешённой перезаписи даже тег с SHA коммита или версией может сменить цель. Для выката используйте сохранённый digest A.
- **Разделение по типу хранилища:** `jar`/`war` едут в `Nexus`/`Artifactory`, `Docker`-образ – в container registry.
- **Откат – это деплой готового старого артефакта, а не пересборка.** Пересборка из старого коммита может дать другой результат (поменялись зависимости, базовый образ); готовый артефакт гарантированно тот же.

**Пример `Gradle` publishing:**

```groovy
publishing {
    publications {
        maven(MavenPublication) {
            groupId = 'com.example'
            artifactId = 'myapp'
            version = project.version  // из gradle.properties или git tag
            from components.java
        }
    }
    repositories {
        maven {
            url = uri("https://nexus.example.com/repository/maven-releases/")
            credentials {
                username = System.getenv("NEXUS_USER")
                password = System.getenv("NEXUS_PASSWORD")
            }
        }
    }
}
```

В сценарии разверните digest A, если он сохранён и доступен. Тег обычно переназначаем. Правило «одна версия, один артефакт» обеспечивают запретом перезаписи и записью соответствия commit, версия и digest. Для OCI-образов digest указывает на конкретный манифест или индекс; для мультиплатформенного образа сохраняйте согласованный тип digest. [Образы Kubernetes](https://kubernetes.io/docs/concepts/containers/images/)

## Q14. Как кэшировать зависимости в pipeline (`Gradle`, `Maven`, `npm`)?

**Условие.** Для текущей ветки, Linux и этой версии кэша доступна одна запись. Сравните её ключ с вычисленным ключом шага.

```yaml
# GitHub.com, Linux, текущая ветка, одна версия кэша.
# hashFiles для pom.xml дал H2 (хеши условно сокращены).
# Единственная доступная запись имеет ключ Linux-m2-H1.
# Репозиторий Maven доступен, в снимке есть не все зависимости.
- uses: actions/cache@v4
  with:
    path: ~/.m2/repository
    key: ${{ runner.os }}-m2-${{ hashFiles('**/pom.xml') }}
    restore-keys: |
      ${{ runner.os }}-m2-
```

Сначала Actions ищет точный `Linux-m2-H2`, затем ключ, начинающийся с `Linux-m2-H2`. Запись `Linux-m2-H1` не подходит ни в одном случае. Только следующий поиск по `restore-keys` находит её по `Linux-m2-`. При таком восстановлении `cache-hit` равен `false`. Maven разрешает зависимости по текущему POM и догружает недостающее. [Порядок поиска ключей](https://docs.github.com/en/actions/reference/workflows-and-actions/dependency-caching#cache-key-matching)

**`GitHub Actions` (встроенная поддержка `Gradle`):**

```yaml
- uses: actions/setup-java@v4
  with:
    distribution: temurin
    java-version: 21
    cache: gradle   # кэш Gradle, управляемый setup-java
```

**`GitHub Actions` (ручной кэш для `Maven`):**

```yaml
- uses: actions/cache@v4
  with:
    path: ~/.m2/repository
    key: ${{ runner.os }}-m2-${{ hashFiles('**/pom.xml') }}
    restore-keys: |
      ${{ runner.os }}-m2-
```

**`GitLab CI`:**

```yaml
cache:
  key:
    files:
      - build.gradle.kts
      - gradle/wrapper/gradle-wrapper.properties
  paths:
    - .gradle/caches/
    - .gradle/wrapper/
```

Для примера GitLab задайте `GRADLE_USER_HOME: "$CI_PROJECT_DIR/.gradle"`. Пути `cache.paths` относительны рабочему каталогу проекта.

**Ключевые правила:**
- **Ключ кэша** включает OS и файлы, влияющие на зависимости. Для npm это `package-lock.json`, для Gradle можно учитывать `gradle.lockfile` и wrapper, для Maven проверяют POM. Файл сборки и lock-файл решают разные задачи. Совпадение ключа кэша не фиксирует разрешённые версии.
- Если бы существовал ещё и `Linux-m2-H2-old`, поиск по префиксу основного ключа нашёл бы его раньше широкого `restore-keys`. При нескольких частичных совпадениях одного префикса выбирается самый недавно созданный подходящий снимок.
- **`TTL`:** на GitHub.com срок хранения и вытеснение определяются политикой и лимитом кэша репозитория. Для GitLab учитывайте срок жизни в backend runner.
- **Кэшировать только зависимости, а не `build/`.** Содержимое `build/` – это результат текущей сборки; закэшировав его, вы рискуете подсунуть устаревшие классы и получить «призрачные» баги. Для передачи готового файла используйте артефакт, для повторного использования результатов задач по их входам используйте Gradle Build Cache.

## Q15. Как pipeline интегрируется с артефактным репозиторием (`Nexus`, `Artifactory`)?

**Условие.** Gradle публикует com.example:billing:1.4.0-SNAPSHOT из разработки и com.example:billing:1.4.0 из релизной сборки. Nexus обслуживает разные hosted-репозитории для snapshot и release. Для релизов запрещён redeploy. Staging уже проверил бинарник 1.4.0.

```text
Gradle публикует com.example:billing:1.4.0-SNAPSHOT из разработки и com.example:billing:1.4.0 из релизной сборки. Nexus обслуживает разные hosted-репозитории для snapshot и release. Для релизов запрещён redeploy. Staging уже проверил бинарник 1.4.0.
```

Артефактный репозиторий (`Nexus`, `Artifactory`) – централизованное хранилище собранных артефактов с версионированием и контролем доступа. Pipeline кладёт туда `jar`/образ после успешной сборки и тестов, а потребители (другие сборки, деплой) забирают конкретную версию оттуда, а не пересобирают её сами. Это и кэш зависимостей для всей организации, и единая точка, откуда деплоится прод.

**Интеграция `Gradle` с `Nexus` (фрагмент с применённым `maven-publish` и настроенной публикацией):**

```kotlin
// build.gradle.kts
publishing {
    repositories {
        maven {
            val releasesUrl = uri("https://nexus.example.com/repository/maven-releases/")
            val snapshotsUrl = uri("https://nexus.example.com/repository/maven-snapshots/")
            url = if (version.toString().endsWith("-SNAPSHOT")) snapshotsUrl else releasesUrl
            credentials {
                username = System.getenv("NEXUS_USER")
                password = System.getenv("NEXUS_PASSWORD")
            }
        }
    }
}
```

**В `Jenkinsfile`:**

```groovy
stage('Publish') {
    when { branch 'main' }
    steps {
        withCredentials([usernamePassword(credentialsId: 'nexus-creds',
                usernameVariable: 'NEXUS_USER', passwordVariable: 'NEXUS_PASSWORD')]) {
            sh './gradlew publish'
        }
    }
}
```

**Снапшоты vs релизы:** Зависимость с координатами `1.4.0-SNAPSHOT` может со временем разрешиться в другую timestamped сборку. Неизменность релиза зависит от настроенной политики redeploy. Поэтому в конфиге выше URL выбирается по суффиксу `SNAPSHOT`. URL выбирает выражение `if` в проекте. Если настроить оба репозитория отдельно, общая задача `publish` может отправить публикацию в оба. Выдавайте учётные данные только доверенной задаче публикации.

**Promotion (продвижение):** хорошая практика – один и тот же артефакт продвигать между репозиториями, а не пересобирать под каждое окружение. `Artifactory` умеет перемещать артефакт из `dev` в `release` без пересборки нативно. В Nexus конкретный механизм зависит от редакции и конфигурации. При переносе или копировании проверяйте идентичность бинарника и сохранность метаданных. Смысл тот же: в prod уезжает ровно тот бинарник, который прошёл тесты на staging.

## Q16. Как обеспечить воспроизводимость сборки в pipeline?

**Условие.** Два runner собирают один commit через Gradle 8.14 Wrapper. В зависимостях указан диапазон версий. Оба использовали один тег базового образа, но разный digest. В ZIP записываются текущие timestamps. Требуется объяснить разные байты и условия повторяемой сборки.

```text
Два runner собирают один commit через Gradle 8.14 Wrapper. В зависимостях указан диапазон версий. Оба использовали один тег базового образа, но разный digest. В ZIP записываются текущие timestamps. Требуется объяснить разные байты и условия повторяемой сборки.
```

Воспроизводимость означает одинаковый результат при повторении сборки с одинаковыми определёнными входами. Один Git commit задаёт только часть входов.

На байты влияют версии транзитивных зависимостей, toolchain, базовый образ, timestamps, порядок файлов и данные, которые инструменты читают из окружения.

**Меры:**
1. **Фиксированные версии зависимостей** – `Gradle` dependency locking, `Maven` с явными версиями, npm `package-lock.json`. Без локов транзитивная зависимость может подтянуть новую минорную версию и сломать сборку «на ровном месте».
2. **Фиксированный образ сборки** – образ по digest и выбранная платформа. Даже версионный тег может быть переназначен.
3. **`Gradle Wrapper`** – версия `Gradle` зашита в `gradle-wrapper.properties`, поэтому все собирают одной и той же версией, а не той, что стоит на конкретной машине.
4. **Тегирование по коммиту** – артефакт однозначно связан с кодом, из которого собран.

**`Gradle` 8.14 dependency locking:**

```kotlin
// build.gradle.kts
dependencyLocking {
    lockAllConfigurations()
}
```

```bash
# Генерация lock-файла
./gradlew dependencies --write-locks
# Добавить сгенерированные gradle.lockfile проектов в Git
```

В многопроектной сборке разрешите конфигурации, участвующие в нужных задачах каждого проекта, и сохраните их lockfiles. Для архивов Gradle 8.14 явно настройте `isPreserveFileTimestamps = false` и `isReproducibleFileOrder = true` там, где этого требует сборка. Нормализуйте остальные входы и сравните digest двух независимых сборок. Режим daemon сам по себе не фиксирует байты. [Dependency Locking](https://docs.gradle.org/8.14.3/userguide/dependency_locking.html), [Reproducible Archives](https://docs.gradle.org/8.14.3/userguide/working_with_files.html#sec:reproducible_archives)

---

## Сборка `Java`-проектов в pipeline

## Q17. (!) Как настроить `Gradle` для `CI/CD` pipeline?

**Условие.** Gradle 8.14, несколько независимых Java-модулей, JDK 21 установлен, у runner четыре доступных CPU. На CI тесты дают отчёт JaCoCo, но build зелёный при покрытии ниже заданного порога. Команда также хочет сократить время повторных сборок и ограничить параллелизм.

```text
Gradle 8.14, несколько независимых Java-модулей, JDK 21 установлен, у runner четыре доступных CPU. На CI тесты дают отчёт JaCoCo, но build зелёный при покрытии ниже заданного порога. Команда также хочет сократить время повторных сборок и ограничить параллелизм.
```

На CI фиксируют версии Gradle Wrapper и JDK, выделяют проверяемые этапы и подбирают лимиты под runner. В сценарии `build` через `check` должен запускать проверку порога, которая зависит от тестов. Daemon, параллелизм и кэш выбирают по фактическому времени, памяти и профилю задач.

**`build.gradle.kts` для CI:**

```kotlin
plugins {
    java
    jacoco
    id("org.sonarqube") version "5.0.0.4638"
    id("com.github.ben-manes.versions") version "0.51.0"
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

tasks.test {
    useJUnitPlatform()
    maxParallelForks = (Runtime.getRuntime().availableProcessors() / 2).coerceAtLeast(1)
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
    reports {
        xml.required.set(true)  // для SonarQube
        html.required.set(true)
    }
}

tasks.jacocoTestCoverageVerification {
    dependsOn(tasks.test)
    violationRules {
        rule {
            limit { minimum = "0.80".toBigDecimal() }
        }
    }
}

tasks.check {
    dependsOn(tasks.jacocoTestCoverageVerification)
}
```

**Ключевые флаги `Gradle` для CI:**

```bash
./gradlew build \
  --no-daemon \
  --parallel \
  --build-cache \
  --max-workers=4
```

Почему именно эти флаги:
- **`--no-daemon`** – daemon-процесс Gradle полезен локально, где он переживает между запусками и держит JVM прогретой. В CI runner эфемерный: после прогона он умирает, daemon переиспользовать некому, а память он съедает. Для одноразового запуска можно выбрать `--no-daemon`. Для нескольких вызовов на одном агенте переиспользование daemon может быть полезно. Gradle может запустить одноразовый daemon при несовпадающих JVM-аргументах.
- `--parallel` позволяет одновременно выполнять независимые задачи разных модулей. `--max-workers=4` ограничивает общий пул. При четырёх доступных процессорах `maxParallelForks` допускает две тестовые JVM для задачи. Параллельность методов внутри JVM настраивает тестовый движок.
- **`--build-cache`** – переиспользует результаты задач (`compile`, `test`) между сборками, если входные данные не менялись (подробнее в Q18). Для проверки выполните сборку дважды на разных чистых агентах с общим кэшем из Q18. Сравните время и статус `:module:compileJava`. `FROM-CACHE` означает восстановление результата, `UP-TO-DATE` само по себе этого не доказывает.

## Q18. Как использовать `Gradle Build Cache` в `CI`?

**Условие.** На двух чистых runner Gradle 8.14 уже имеет скачанные зависимости. Один runner собрал модуль, второй получает тот же набор объявленных входов и пустой build/. Запуски PR из форков не должны записывать результаты в общий кэш релизной ветки. Gradle запускают с --build-cache. Доверенный runner записал результат кэшируемой задачи в общий HTTP-кэш. Второй runner имеет право чтения.

```text
На двух чистых runner Gradle 8.14 уже имеет скачанные зависимости. Один runner собрал модуль, второй получает тот же набор объявленных входов и пустой build/. Запуски PR из форков не должны записывать результаты в общий кэш релизной ветки. Gradle запускают с --build-cache. Доверенный runner записал результат кэшируемой задачи в общий HTTP-кэш. Второй runner имеет право чтения.
```

`Gradle Build Cache` кэширует не зависимости, а результаты выполнения задач: для каждой задачи Gradle считает хэш её входов (исходники, classpath, флаги) и, если такой хэш уже встречался, берёт готовый результат вместо повторного выполнения. Важно не путать с кэшем зависимостей из Q14 – там кэшируются скачанные `jar`, здесь – результаты компиляции и тестов.

Кэш бывает двух уровней, и для эфемерных runner полезен общий удалённый backend:

- **Локальный backend** (по умолчанию при включённом Build Cache): `~/.gradle/caches/build-cache-*`. Полезен на машине разработчика, но на эфемерном CI-runner-е исчезает вместе с ним.
- **Удалённый кэш** (для `CI`): общее хранилище для всех агентов. Задачу, скомпилированную на одном агенте, переиспользуют все остальные – в том числе и сборка коллеги, который не менял эти файлы. Именно это даёт основной выигрыш в CI.

```kotlin
// settings.gradle.kts
buildCache {
    local {
        isEnabled = true
    }
    remote<HttpBuildCache> {
        url = uri("https://gradle-cache.example.com/cache/")
        isPush = providers.environmentVariable("TRUSTED_CACHE_PUSH").orNull == "true"
        credentials {
            username = System.getenv("CACHE_USER")
            password = System.getenv("CACHE_PASSWORD")
        }
    }
}
```

**В `GitHub Actions`:**

```yaml
- uses: gradle/actions/setup-gradle@v3
  with:
    cache-read-only: ${{ github.ref != 'refs/heads/main' }}
    # PR-ы только читают кэш; main – читает и пишет
```

`cache-read-only` ограничивает запись кэша GitHub Actions через `setup-gradle`. Для HTTP backend Gradle это отдельная политика. Право записи и credential выдаются только доверенному job после проверки события и ветки. Одной переменной `CI` для разграничения доступа недостаточно. Сервер принимает запись только от доверенной роли. `TRUSTED_CACHE_PUSH` управляет клиентом. Разрешайте чтение из форков лишь для проверенных несекретных входов и результатов, без выдачи секретов в PR. Иначе отключите доступ к этому backend для форков.

При небольшом изменении часть задач может восстановить результаты по неизменившимся входам. Проверяйте `FROM-CACHE` и попадания в кэш. Выигрыш зависит от доли кэшируемых задач, корректности их объявленных входов и стоимости передачи результатов. [Gradle Build Cache 8.14.3](https://docs.gradle.org/8.14.3/userguide/build_cache.html), [setup-gradle v3](https://github.com/gradle/actions/tree/v3/setup-gradle)

---

## Окружения, approval и ветки

## Q19. Как организовать pipeline для нескольких окружений (dev, staging, prod)?

**Условие.** Образ с digest A успешно прошёл staging. На dev использовалась другая конфигурация, в prod нужен отдельный Secret. Продакшен требует согласования. По тому же коммиту можно собрать образ B. Требуется определить, что использовать в prod и где хранить отличия окружений.

```text
Образ с digest A успешно прошёл staging. На dev использовалась другая конфигурация, в prod нужен отдельный Secret. Продакшен требует согласования. По тому же коммиту можно собрать образ B. Требуется определить, что использовать в prod и где хранить отличия окружений.
```

```mermaid
flowchart LR
    A["Registry · digest A"]
    B["Возможная пересборка · digest B"]
    S["Staging · проверен A"]
    P["Production · свой Secret · требуется согласование"]
```

**Главный принцип – build once, deploy many:** образ собирается ровно один раз и затем продвигается по окружениям dev → staging → prod как есть, без пересборки. От окружения к окружению меняется только конфигурация (URL баз, секреты, фичефлаги), а сам бинарник один и тот же. Это критично: если под каждое окружение пересобирать заново, то в prod уедет не тот артефакт, который тестировали на staging, – и все проверки теряют смысл.

```mermaid
graph LR
    A[Build & Test] --> B[Build Docker Image<br/>myapp:abc1234]
    B --> C[Deploy Dev<br/>auto]
    C --> D[Integration Tests]
    D --> E[Deploy Staging<br/>auto]
    E --> F[Smoke Tests]
    F --> G[Deploy Prod<br/>manual approval]
```

**Два подхода к организации:**
1. **Один pipeline с цепочкой этапов** – dev деплоится автоматически, staging после прохождения тестов, prod после ручного approval. Деплой выполняет сам pipeline (push-модель).
2. **`GitOps`** – pipeline не деплоит напрямую, а коммитит новый тег образа в Git; `ArgoCD`/`Flux` непрерывно синхронизирует кластер с репозиторием (pull-модель). Коммит меняет желаемое состояние. Результат выката подтверждают по статусам синхронизации и здоровья приложения (см. [Kubernetes](../devops/kubernetes-interview.md)).

**Где живёт конфигурация для каждого окружения:**
- `Kubernetes` – `ConfigMap`/`Secret` в отдельном namespace на окружение.
- `Spring Boot` – `application-{profile}.yml`, профиль выбирается на запуске.
- `CI` – environment-specific variables (хранятся в настройках окружения CI-системы).

**В `GitHub Actions`:**

```yaml
deploy-prod:
  needs: deploy-staging
  runs-on: ubuntu-latest
  environment:
    name: production
    url: https://myapp.example.com
  steps:
    - env:
        IMAGE_DIGEST: ${{ needs.deploy-staging.outputs.verified_digest }}
      run: |
        helm upgrade myapp ./chart \
          --set-string image.digest="$IMAGE_DIGEST" \
          --values values-prod.yaml
```

Фрагмент исходит из того, что job staging публикует `verified_digest`, а chart подставляет его как `repository@digest`. Агент должен получить chart и рабочий доступ к целевому кластеру. В GitHub.com required reviewers настраиваются у environment при поддерживаемых плане и видимости. Поле `environment` лишь связывает job с его политикой.

## Q20. Что такое `manual approval` и когда его использовать?

**Условие.** GitHub.com поддерживает required reviewers для репозитория. Environment production уже настроен с этим правилом и запретом self-review. Проверки зелёные, job ссылается на production, согласования ещё нет. Требуется определить, когда job получит runner и секреты окружения.

```text
GitHub.com поддерживает required reviewers для репозитория. Environment production уже настроен с этим правилом и запретом self-review. Проверки зелёные, job ссылается на production, согласования ещё нет. Требуется определить, когда job получит runner и секреты окружения.
```

**`Manual approval`** – пауза в pipeline, на которой человек должен явно подтвердить переход к следующему этапу (чаще всего – к деплою в prod). Это сознательная вставка ручного контроля в автоматизированный процесс: pipeline технически готов выкатить, но финальное «да» оставляют за человеком, когда цена ошибки слишком высока для полной автоматизации.

| CI-система | Механизм |
|-----------|----------|
| `Jenkins` | `input` step |
| `GitLab CI` | Ручной job с `allow_failure: false`; для правил согласования деплоя используются protected environments |
| `GitHub Actions` | Environment protection rules |

**Когда оправдано:**
- Деплой в prod при `Continuous Delivery` – финальное решение за человеком.
- Необратимые или рискованные операции: изменения схемы БД, `Terraform apply` на prod.
- Регуляторные требования (SOX, PCI DSS), или внутренняя политика, если применимые к команде требования предусматривают разделение полномочий.

**Когда мешает (антипаттерн):**
- Частые деплои – approval превращается в бутылочное горлышко и убивает поток; люди начинают штамповать «ок», не глядя, и контроль становится фикцией.
- Если политика разрешает автоматический выпуск, измеряемые проверки и автоматизированная реакция могут снять ручной этап. Когда согласование требуется, наблюдаемость и откат помогают после него.

**В `Jenkins`:**

```groovy
stage('Approve Prod Deploy') {
    steps {
        input message: 'Deploy to production?', submitter: 'tech-lead,devops'
    }
}
```

В сценарии job ожидает прохождения защиты environment. До этого GitHub не отправляет его на runner и не выдаёт environment secrets. Связь job с environment сама по себе не включает required reviewers. [GitHub Actions environments](https://docs.github.com/en/actions/how-tos/deploy/configure-and-manage-deployments/manage-environments)

## Q21. (!) Как pipeline связан с ветками `Git` (`trunk-based`, `GitFlow`)?

**Условие.** Команда A сливает короткие ветки в main несколько раз в день и часто выкатывает проверенные изменения. Команда B ведёт develop, стабилизирует релиз в release/* и выкатывает после слияния в main. Нужно привязать проверки и публикацию артефактов к обеим моделям.

```text
Команда A сливает короткие ветки в main несколько раз в день и часто выкатывает проверенные изменения. Команда B ведёт develop, стабилизирует релиз в release/* и выкатывает после слияния в main. Нужно привязать проверки и публикацию артефактов к обеим моделям.
```

```mermaid
flowchart LR
    M["Команда A · main"]
    D["Команда B · develop"] --> R["release/*"] --> P["main"]
```

```mermaid
graph TD
    subgraph "Trunk-based Development"
        A[main] --> B[short-lived feature branch]
        B -->|PR + CI| A
        A -->|full pipeline| C[Deploy]
    end

    subgraph "GitFlow"
        D[develop] --> E[feature/*]
        E -->|PR| D
        D --> F[release/*]
        F -->|deploy staging| G[Staging]
        F -->|merge| H[main]
        H -->|deploy prod| I[Prod]
    end
```

| Аспект | `Trunk-based` | `GitFlow` |
|--------|--------------|----------|
| Основная ветка | `main` | `develop` + `main` |
| Feature-ветки | Обычно короткие | Срок зависит от работы над функцией |
| Pipeline на PR | Сборка + unit тесты | Сборка + unit тесты |
| Проверки | В main проверяют кандидата | В develop проверяют интеграцию, в release стабилизируют выпуск |
| Релизы | Из main по политике команды | После слияния release в main |
| Feature flags | Один из способов скрывать незавершённые изменения | Применимы при необходимости |

Перед выпуском сравните состав проверенного на staging кандидата с итогом merge в main, включая входы сборки. Если они совпадают, продвигайте проверенный digest. Если в main добавился ещё один фикс, соберите и проверьте нового кандидата. Имя ветки само по себе не устанавливает тождество сборок.

**`Trunk-based`** – короткоживущие ветки и частые merge в `main` – упрощает CI (мало конфликтов, всегда свежий main) и делает частые деплои естественными. Цена за это – незавершённые изменения нужно держать безопасными для выпуска. В этом помогают `feature flags`, небольшие совместимые изменения и ветвление по абстракции (см. [стратегии деплоя](deployment-strategies-interview.md)). **`GitFlow`** с долгоживущими `develop`/`release`-ветками подходит проектам со строгим релизным циклом и длинными фазами стабилизации, но усложняет CI и замедляет поток изменений.

## Q22. Что такое pipeline для `pull request` (`PR pipeline`)?

**Условие.** GitHub.com, PR открыт из форка в main. Требуется обязательная проверка перед merge. Код PR должен выполняться на изолированном runner с доступом на чтение. Ключ публикации и production-секреты для проверки не требуются. Полный релизный прогон запускается отдельно.

```text
GitHub.com, PR открыт из форка в main. Требуется обязательная проверка перед merge. Код PR должен выполняться на изолированном runner с доступом на чтение. Ключ публикации и production-секреты для проверки не требуются. Полный релизный прогон запускается отдельно.
```

**`PR pipeline`** – облегчённый pipeline, который запускается при создании или обновлении `pull request`, чтобы дать ответ на один вопрос: безопасно ли вливать это изменение в основную ветку. Это «привратник» перед merge – его задача поймать поломку до того, как она попадёт в общий код, а не довести изменение до прода.

Из этой задачи следует его состав. Включают то, что быстро и показывает «ломает / не ломает»; исключают то, что долго или имеет побочные эффекты.

- **Включают:** сборку, `unit`-тесты, линтер, `SonarQube` analysis.
- **Исключают:** деплой, тяжёлые e2e, публикацию артефактов – это побочные эффекты и долгие шаги, которым на непринятом изменении делать нечего.

```yaml
# GitHub Actions – PR pipeline
on:
  pull_request:
    branches: [main]

permissions:
  contents: read

jobs:
  pr-check:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with: { distribution: temurin, java-version: 21, cache: gradle }
      - run: ./gradlew build
```

Результат виден в PR как status check. Настройте требуемый check и область применения ruleset или branch protection, включая политику исключений. В сценарии PR из форка выполняется с read-only токеном и без секретов репозитория. Анализ, требующий секрет, выделяйте в отдельный доверенный процесс. Команда может принять 5 минут как свою цель быстрой обратной связи. Если он идёт 20 минут, автор уходит переключаться на другую задачу, теряет контекст и возвращается к ревью с задержкой – поток замедляется.

---

## Тесты в pipeline

## Q23. (!) Как организовать тесты в pipeline (`unit`, `integration`, `e2e`)?

**Условие.** На PR отведено 5 минут. Unit без внешних сервисов занимают 2 минуты, отдельная интеграция с PostgreSQL занимает 8 минут. Для PR стенд не выделяют. До выпуска обязательны два независимых подтверждения для одного кандидата: успешная интеграционная проверка совместимости с управляемым PostgreSQL и критический E2E на развёрнутом staging. После сбоя повторяют проверку и фиксируют её результат для той же сборки.

```text
На PR отведено 5 минут. Unit без внешних сервисов занимают 2 минуты, отдельная интеграция с PostgreSQL занимает 8 минут. Для PR стенд не выделяют. До выпуска обязательны два независимых подтверждения для одного кандидата: успешная интеграционная проверка совместимости с управляемым PostgreSQL и критический E2E на развёрнутом staging. После сбоя повторяют проверку и фиксируют её результат для той же сборки.
```

```mermaid
flowchart LR
    U["Unit · без внешних сервисов"]
    I["Integration · PostgreSQL"]
    E["E2E · развёрнутое приложение"]
```

Тесты в pipeline располагают по пирамиде тестирования: много быстрых юнит-тестов в основании, меньше интеграционных в середине, совсем немного медленных e2e на вершине (подробнее в [стратегиях тестирования](../testing/test-strategies-interview.md)). В pipeline порядок определяется зависимостями, стоимостью и нужным временем обратной связи. Независимые проверки можно запускать параллельно, когда есть ресурсы.

```mermaid
graph TD
    A[E2E Tests<br/>немного, медленные<br/>5-15 мин] --> B[Integration Tests<br/>средне, умеренные<br/>2-5 мин]
    B --> C[Unit Tests<br/>много, быстрые<br/>< 1 мин]
    style C fill:#90EE90
    style B fill:#FFFF99
    style A fill:#FFA500
```

**Порядок в pipeline и почему именно такой:**

1. **`Unit`** – секунды, без внешних зависимостей; стоят первыми, чтобы тривиальная ошибка в логике уронила сборку сразу (fail fast).
2. **`Integration`** – для локального прогона реальную БД можно поднять через `Testcontainers`. Проверки часто ставят после unit, чтобы при раннем сбое сэкономить время. В этом сценарии допуск к выпуску требует отдельного прогона на тестовой управляемой БД PostgreSQL с конфигурацией, совместимость с которой требуется подтвердить.
3. **`E2E`** – самые медленные, гоняются на уже развёрнутом окружении после деплоя в staging: им нужно запущенное приложение. Это может быть staging или отдельное тестовое окружение.

**`Gradle` – разделение тестов по source sets:**

```kotlin
// build.gradle.kts
sourceSets {
    create("integrationTest") {
        compileClasspath += sourceSets.main.get().output
        runtimeClasspath += sourceSets.main.get().output
    }
}

configurations {
    named("integrationTestImplementation") {
        extendsFrom(testImplementation.get())
    }
    named("integrationTestRuntimeOnly") {
        extendsFrom(testRuntimeOnly.get())
    }
}

tasks.register<Test>("integrationTest") {
    testClassesDirs = sourceSets["integrationTest"].output.classesDirs
    classpath = sourceSets["integrationTest"].runtimeClasspath
    useJUnitPlatform()
    shouldRunAfter(tasks.test)
}

tasks.check {
    dependsOn(tasks.named("integrationTest"))
}
```

**Фрагмент графа GitHub Actions для main**

`build` выдаёт digest образа из проверяемой ревизии. Все jobs используют эту ревизию. Для `integration-tests` runner настраивают на тестовую управляемую БД PostgreSQL, а набор `integrationTest` использует это подключение. Настройка runner и checkout опущены. Команда резервирует staging до конца E2E. Скрипт выкладки ждёт rollout, а E2E сверяет digest на стенде и выполняет пользовательский сценарий.

```yaml
jobs:
  unit-tests:
    needs: build
    steps:
      - run: ./gradlew test
  integration-tests:
    needs: build
    steps:
      - run: ./gradlew integrationTest
  deploy-staging:
    needs: [build, unit-tests, integration-tests]
    steps:
      - run: ./ci/stage.sh "${{ needs.build.outputs.digest }}"
  e2e:
    needs: [build, deploy-staging]
    steps:
      - run: ./ci/e2e.sh "${{ needs.build.outputs.digest }}"
  promote:
    needs: [build, unit-tests, integration-tests, deploy-staging, e2e]
    steps:
      - run: ./ci/promote.sh "${{ needs.build.outputs.digest }}"
```

**Распределение по триггерам:** на `PR` гоняют только `unit` (быстрый фидбэк автору), а полный набор integration + e2e – на push в main. При такой политике интеграционные и E2E проверки защищают дальнейшее продвижение. Чтобы они блокировали merge, включите нужные проверки в обязательный pre-merge набор. `shouldRunAfter` упорядочивает выбранные задачи Gradle и не создаёт зависимость запуска. При потере ответа во время продвижения сначала сверьте фактический digest и состояние выкладки. Подтвердите релиз только после успешной проверки работающего кандидата. [Зависимости jobs](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax#jobsjob_idneeds)

## Q24. Что такое `smoke test` после деплоя и когда его запускать?

**Условие.** Staging выкатывает v24. Через общий маршрут readiness сначала даёт 503, на 20-й секунде 200, отдельный запрос версии возвращает v23. Балансировщик может выбрать разные реплики. У каждой сборки уникальная версия. Доступен прямой адрес, закреплённый за одним экземпляром кандидата на время проверки. На 35-й секунде по этому адресу получены readiness 200 и версия v24. На подтверждение готовности v24 отведено 60 секунд, в это время допускаются повторы.

```text
Staging выкатывает v24. Через общий маршрут readiness сначала даёт 503, на 20-й секунде 200, отдельный запрос версии возвращает v23. Балансировщик может выбрать разные реплики. У каждой сборки уникальная версия. Доступен прямой адрес, закреплённый за одним экземпляром кандидата на время проверки. На 35-й секунде по этому адресу получены readiness 200 и версия v24. На подтверждение готовности v24 отведено 60 секунд, в это время допускаются повторы.
```

**`Smoke test`** – минимальный набор проверок сразу после деплоя, отвечающий на единственный вопрос: «приложение вообще поднялось и живо?». Это не проверка корректности всех фич, а быстрая проверка «дым идёт или нет» (отсюда название – из электроники, где первое включение прибора показывало, не задымился ли он). Цель – поймать очевидно сломанный деплой за секунды и откатиться, пока он не успел навредить пользователям.

**Что проверять:**
- `GET /actuator/health` – 200 и `status: UP`
- `GET /actuator/health/readiness` при включённых probes – готовность принимать трафик
- Один-два критичных `API` (например, главная страница, авторизация)

**Проверка одного экземпляра**

Передайте прямой адрес экземпляра кандидата, закреплённый за одним Pod UID на всё время проверки. При замене Pod прервите проверку. Оба пути обслуживает один процесс без промежуточного кэша. Два запроса через общий балансировщик могли бы получить 200 от v23 и строку v24 от ещё неготовой реплики.

```bash
#!/usr/bin/env bash
set -euo pipefail

BASE_URL="${1:?Usage: smoke-test.sh <single-instance-url> <expected-version>}"
EXPECTED_VERSION="${2:?Expected version is required}"
deadline=$((SECONDS + 60))

read_endpoint() {
  local response remaining=$((deadline - SECONDS))
  (( remaining > 0 )) || return 1
  response=$(curl -sS --max-time "$remaining" -w '\n%{http_code}' "$1") || return 1
  [[ "${response##*$'\n'}" == 200 ]] || return 1
  printf '%s' "${response%$'\n'*}"
}
while (( SECONDS < deadline )); do
  if read_endpoint "$BASE_URL/actuator/health/readiness" >/dev/null &&
      actual_version=$(read_endpoint "$BASE_URL/api/v1/version") &&
      [[ "$actual_version" == "$EXPECTED_VERSION" ]] && (( SECONDS < deadline )); then
    echo "Smoke passed for $EXPECTED_VERSION"
    exit 0
  fi
  if (( SECONDS + 2 < deadline )); then sleep 2; else break; fi
done

echo "Smoke failed for $EXPECTED_VERSION" >&2
exit 1
```

Неудачный smoke блокирует дальнейшее продвижение. По политике выката он запускает уведомление, проверку причины или откат. Smoke подтверждает выбранные признаки работоспособности, E2E проверяет прохождение бизнес-сценария.

Здесь версионный endpoint возвращает простую строку, а readiness probes включены в Spring Boot 3.5. На 20-й секунде ответы через общий маршрут ещё не подтверждают готовность v24. На 35-й секунде readiness 200 и версия v24 с закреплённого адреса подтверждают готовность проверенного экземпляра в пределах 60 секунд. Успех одного экземпляра не подтверждает всю выкладку. Отдельно дождитесь rollout нужной ревизии и проверьте ключевую операцию через целевой маршрут с идентификацией сборки в том же ответе. [Spring Boot Actuator endpoints](https://docs.spring.io/spring-boot/3.5/reference/actuator/endpoints.html#actuator.endpoints.kubernetes-probes)

## Q25. Как запускать интеграционные тесты с `Testcontainers` в `CI`?

**Условие.** Java 21, Testcontainers Java 1.20.x, JUnit Jupiter. Интеграционный тест поднимает PostgreSQL и получает фактический адрес из getJdbcUrl(). На одном Linux runner доступен Docker API, на другом совместимого runtime нет. Порт контейнера пробрасывается динамически.

```text
Java 21, Testcontainers Java 1.20.x, JUnit Jupiter. Интеграционный тест поднимает PostgreSQL и получает фактический адрес из getJdbcUrl(). На одном Linux runner доступен Docker API, на другом совместимого runtime нет. Порт контейнера пробрасывается динамически.
```

`Testcontainers` поднимает реальные зависимости (`PostgreSQL`, `Kafka`, `Redis`) в `Docker`-контейнерах прямо из теста для проверок с реальными типами зависимостей. Сходство с production зависит от версий и конфигурации. В JUnit Jupiter статический `@Container` из примера общий для методов одного класса. Поле экземпляра даёт контейнер на тестовый метод. Жизненным циклом управляет расширение. Агенту нужен доступ к поддерживаемому Docker-совместимому runtime и проброшенным портам. Настройки этого доступа зависят от CI-системы.

**Пример теста:**

```java
@SpringBootTest
@Testcontainers
class OrderRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16")
        .withDatabaseName("testdb")
        .withUsername("test")
        .withPassword("test");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private OrderRepository orderRepository;

    @Test
    void shouldSaveAndFindOrder() {
        var order = new Order("item-1", BigDecimal.TEN);
        orderRepository.save(order);
        assertThat(orderRepository.findById(order.getId())).isPresent();
    }
}
```

**В `GitHub Actions`** `Docker` доступен из коробки на `ubuntu-latest` – Testcontainers работает без дополнительной настройки. Если контейнер один и его не нужно конфигурировать из кода, иногда дешевле взять `services` на уровне workflow (Postgres поднимет сам runner) – это убирает зависимость от Docker-in-Docker.

**В `Jenkins`** Docker не гарантирован. Назначайте тестам подготовленный изолированный агент с доступом к runtime и возможностью достучаться до проброшенных портов. Доступ к сокету демона даёт широкие права на хосте. Предоставляйте его только доверенным задачам на выделенных агентах. [Testcontainers и JUnit Jupiter](https://java.testcontainers.org/test_framework_integration/junit_5/)

Подробнее о `Testcontainers` – в [интеграционном тестировании](../testing/integration-testing-interview.md).

---

## Безопасность pipeline

## Q26. (!) Что такое секреты в pipeline и как их хранить?

**Условие.** Публикация из защищённой ветки требует доступа к registry. PR из форка выполняет сборку и тесты, права публикации ему не нужны. Registry принимает временные credentials от облачной роли. Команда должна выбрать, какие задания получают права и как ограничить доверие роли.

```text
Публикация из защищённой ветки требует доступа к registry. PR из форка выполняет сборку и тесты, права публикации ему не нужны. Registry принимает временные credentials от облачной роли. Команда должна выбрать, какие задания получают права и как ограничить доверие роли.
```

Секреты – пароли, токены, ключи для доступа к registry, БД, облаку, которые pipeline-у нужны для работы, но которые нельзя раскрывать. Железное правило: секрет **никогда** не хранится в коде или открыто в конфиге pipeline. Причина в том, что коммит остаётся в истории Git навсегда – даже удалив секрет следующим коммитом, вы его не убрали; он лежит в прошлом и виден всем, у кого есть доступ к репозиторию. Поэтому секреты держат отдельно от кода и подставляют в runtime.

**Варианты хранения (по нарастанию зрелости):**

| Подход | Примеры | Плюсы | Минусы |
|--------|---------|-------|--------|
| Встроенные в CI | `GitHub Secrets`, `GitLab CI Variables`, `Jenkins Credentials` | Простота | Ограниченная ротация |
| Внешнее хранилище | `HashiCorp Vault`, AWS `Secrets Manager` | Ротация, аудит, централизация | Сложность настройки |
| `OIDC` federation | `GitHub OIDC` → AWS/GCP | Без долгоживущих секретов | Требует настройки provider |

Отдельно стоит выделить `OIDC` federation как современный идеал: вместо того чтобы хранить долгоживущий ключ AWS в CI, pipeline предъявляет облаку короткоживущий токен и получает временные права на время запуска. Выданные токены по-прежнему нужно защищать до истечения срока. Политика доверия роли должна проверять назначение токена и разрешённый репозиторий, ветку или environment по условиям провайдера.

**Правила эксплуатации:**
- **Маскировать секреты в логах** – CI-системы заменяют их на `***` при правильной настройке, но полагаться только на это нельзя.
- **Исключать секреты из вывода:** отключайте трассировку для шагов с credentials, проверяйте отчёты и артефакты перед публикацией.
- **Ограничивать доступ по окружению и ролям** – секрет prod не должен быть доступен из pipeline feature-ветки (принцип наименьших привилегий).
- **Ротация** – регулярно менять секреты, чтобы утёкший токен жил недолго; `Vault` умеет ротировать автоматически, а `OIDC` позволяет убрать постоянный ключ именно из этой интеграции.

**В `Jenkins`:**

```groovy
withCredentials([
    usernamePassword(credentialsId: 'nexus', usernameVariable: 'NEXUS_USER', passwordVariable: 'NEXUS_PASS'),
    string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')
]) {
    sh './gradlew publish sonar'
}
```

В сценарии ограничьте право запрашивать токен и роль публикации защищённым job. Сборка PR получает только доступ, нужный для чтения и тестов. [GitHub OIDC](https://docs.github.com/en/actions/concepts/security/openid-connect)

## Q27. Как обеспечить безопасность pipeline (`SAST`, `DAST`, сканирование образов)?

**Условие.** CI получает исходники, список Java-зависимостей и собранный образ. Изолированный staging отведён для разрешённых проверок. Команда хочет проверять каждый слой и блокировать продвижение конкретного образа по принятой политике. До развёртывания доступного HTTP-приложения нет.

```text
CI получает исходники, список Java-зависимостей и собранный образ. Изолированный staging отведён для разрешённых проверок. Команда хочет проверять каждый слой и блокировать продвижение конкретного образа по принятой политике. До развёртывания доступного HTTP-приложения нет.
```

```mermaid
flowchart LR
    C["Исходный код"]
    J["Java-зависимости"]
    I["Готовый контейнерный образ"]
    S["Изолированный staging"]
```

Безопасность встраивают в pipeline по принципу shift-left – проверки сдвигают как можно левее (раньше), чтобы уязвимость нашлась при сборке, а не на проде. Каждый тип проверки смотрит на свой слой риска, поэтому в зрелом pipeline они дополняют друг друга, а не заменяют: `SAST` читает исходный код, dependency scan – чужие библиотеки, image scan – собранный образ, `DAST` – уже запущенное приложение.

**Security gates в pipeline:**

```mermaid
graph LR
    A[Build] --> B[SAST<br/>SonarQube, SpotBugs]
    B --> C[Dependency Check<br/>OWASP, Snyk]
    C --> D[Build Image]
    D --> E[Image Scan<br/>Trivy, Grype]
    E --> X[Deploy to isolated staging]
    X --> F[DAST<br/>OWASP ZAP]
    F --> G[Promote verified digest]
```

| Тип проверки | Инструмент | Когда |
|-------------|-----------|-------|
| `SAST` | `SonarQube`, `SpotBugs`, `Semgrep` | При сборке |
| Dependency scan | `OWASP Dependency Check`, `Snyk` | При сборке |
| Image scan | `Trivy`, `Grype`, `Clair` | После docker build |
| `DAST` | `OWASP ZAP` | После деплоя в staging |
| Secret scan | `gitleaks`, `trufflehog` | При каждом коммите |

Разница `SAST` vs `DAST`, которую любят спрашивать: `SAST` (статический) анализирует код, не запуская его, – ловит уязвимые паттерны, но даёт ложные срабатывания; `DAST` (динамический) бьёт по уже запущенному приложению снаружи реальными запросами – находит то, что видно только в рантайме (конфиг, аутентификация), но требует развёрнутого стенда. Поэтому DAST и стоит после деплоя в staging.

**`Trivy` в `GitHub Actions`:**

```yaml
- name: Scan Docker image
  uses: aquasecurity/trivy-action@0.33.1
  with:
    image-ref: ${{ env.CANDIDATE_IMAGE }}
    format: table
    exit-code: 1
    severity: CRITICAL,HIGH
```

**`OWASP Dependency Check` в `Gradle`:**

```kotlin
plugins {
    id("org.owasp.dependencycheck") version "12.1.0"
}

dependencyCheck {
    failBuildOnCVSS = 7.0f  // fail при CVSS >= 7 (High)
    formats = listOf("HTML", "JSON")
}
```

В примере для Gradle 8.14.3 используется [Dependency-Check с поддержкой обновлённого NVD API](https://github.com/dependency-check/dependency-check-gradle#compatibility). Политику применяет задача `./gradlew dependencyCheckAnalyze`. Ошибка получения данных тоже блокирует выпуск. Пустой отчёт после сбоя не доказывает прохождение проверки.

```yaml
# Фрагмент графа. Остальные jobs определены в проекте.
dependencies:
  runs-on: ubuntu-24.04
  steps:
    - uses: actions/checkout@v4
    - uses: actions/setup-java@v4
      with: { distribution: temurin, java-version: 21 }
    - run: ./gradlew dependencyCheckAnalyze
promote:
  needs: [dependencies, sast, image, image-scan, dast]
  runs-on: ubuntu-24.04
  steps:
    - uses: actions/checkout@v4
    - run: ./ci/promote.sh "${{ needs.image.outputs.digest }}"
```

В этой политике `image` ждёт успеха `sast` и `dependencies` и публикует образ в закрытое хранилище кандидатов. После успешного Trivy с `exit-code: 1` для HIGH и CRITICAL разрешён изолированный staging. Задача `dast` проверяет именно эту ревизию на стенде. Отказ запрещает дальнейшее продвижение в production, хотя кандидат уже хранится в registry.

Передайте `CANDIDATE_IMAGE` с digest кандидата. Для рабочего workflow закрепляйте внешний action по проверенному полному commit SHA и обеспечьте чтение из registry. Блокировка действует, только если promotion зависит от успешного обязательного gate. [Trivy Action](https://github.com/aquasecurity/trivy-action/tree/0.33.1)


---

## `Docker` и контейнеры в pipeline

## Q28. (!) Как организовать сборку `Docker`-образа в pipeline?

**Условие.** Gradle уже произвёл проверенный orders.jar. Registry принимает контейнерные образы, production должен получать тот же результат, что staging. Runner использует BuildKit. Нужно сократить время сборки и размер runtime-образа, сохранив связь образа с артефактом и коммитом.

```text
Gradle уже произвёл проверенный orders.jar. Registry принимает контейнерные образы, production должен получать тот же результат, что staging. Runner использует BuildKit. Нужно сократить время сборки и размер runtime-образа, сохранив связь образа с артефактом и коммитом.
```

Сборка `Docker`-образа – этап pipeline, который запускают после успешных тестов: упаковывать в образ имеет смысл только проверенный код. Три вещи отличают грамотную CI-сборку образа от наивной: multi-stage (тонкий образ без инструментов сборки), кэширование слоёв (быстрая пересборка) и осмысленное тегирование (трассируемость). Подробнее о `Docker` – в [Docker](../devops/docker-interview.md).

**`Dockerfile` для Spring Boot. Здесь CI уже сохранил проверенный `orders.jar` в контексте сборки:**

```dockerfile
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN addgroup --system appuser && adduser --system --ingroup appuser appuser
COPY --chown=appuser:appuser orders.jar app.jar
USER appuser
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

**В `GitHub Actions`:**

```yaml
- uses: docker/setup-buildx-action@v3
- uses: docker/login-action@v3
  with:
    registry: ghcr.io
    username: ${{ github.actor }}
    password: ${{ secrets.GITHUB_TOKEN }}
- uses: docker/build-push-action@v6
  id: image
  with:
    context: .
    push: true
    tags: |
      ghcr.io/${{ github.repository }}:${{ github.sha }}
    cache-from: type=gha
    cache-to: type=gha,mode=max
```

Отметьте `cache-from`/`cache-to: type=gha` в примере – это переиспользование слоёв образа между запусками через кэш GitHub Actions, что экономит время на повторной сборке неизменившихся слоёв.

**Правила тегирования (тот же принцип трассируемости, что в Q13):**
- Dev/staging: `myapp:main-abc1234` (ветка + SHA) – видно, из какой ветки и коммита собран.
- Release: `myapp:1.2.3` (semver из git tag) – человекочитаемая версия для релизов.
- Prod получает `repository@digest`. При разрешённой перезаписи любой тег, включая `latest`, SHA и semver, может сменить цель. Задайте на уровне job `outputs: { digest: "${{ steps.image.outputs.digest }}" }`. Если job называется `docker`, её прямой потребитель с `needs: docker` получит `${{ needs.docker.outputs.digest }}`.

В примере образ упаковывает уже проверенный JAR. Для сборки внутри multi-stage перенесите сборку и нужные проверки в builder либо проверяйте сам получившийся образ. Опубликуйте образ один раз и передавайте digest из выхода `docker/build-push-action`. Для кэша `type=gha` нужны поддерживаемые Buildx/BuildKit и GitHub Cache API v2; версии окружения сверяйте с документацией. [Docker CI cache](https://docs.docker.com/build/ci/github-actions/cache/)

## Q29. Что такое `multi-stage build` и как он ускоряет pipeline?

**Условие.** Docker BuildKit. При повторной сборке изменился только `app.jar`. Сравните содержимое финального образа и возможность переиспользования слоёв.

```dockerfile
# BuildKit, app.jar из Gradle. Платформа неизменна.
# Повтор использует прежний digest JDK и прежний digest JRE.
# Между сборками меняется только содержимое app.jar.
FROM eclipse-temurin:21-jdk AS builder
WORKDIR /work
COPY app.jar .
FROM eclipse-temurin:21-jre AS runtime
WORKDIR /app
COPY --from=builder /work/app.jar .
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Dockerfile с несколькими FROM позволяет собрать или подготовить артефакт в одной стадии и скопировать выбранные результаты в runtime. Размер образа и скорость повторных сборок оцениваются отдельно.

**Что это даёт:**
- **Размер:** финальный образ включает только выбранную базу и скопированные файлы. Измеряйте передаваемый объём слоёв и время pull отдельно от времени старта приложения.
- **Безопасность:** меньше содержимого – меньше attack surface; в проде нет компилятора и build-инструментов, которыми мог бы воспользоваться атакующий.
- **Кэширование слоёв.** В первом примере изменение JAR затрагивает обе операции COPY. Промежуточная JDK ничего не компилирует и сама по себе ускорения не даёт. В следующем примере отдельные COPY позволяют повторно использовать стабильные слои зависимостей.

**Spring Boot 3.5 layered jar**. У CI уже есть проверенный `app.jar` с индексом слоёв, `jarmode=tools` и без встроенного launch script.

```dockerfile
FROM eclipse-temurin:21-jre AS builder
WORKDIR /builder
COPY app.jar application.jar
RUN java -Djarmode=tools -jar application.jar extract --layers --destination extracted

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=builder /builder/extracted/dependencies/ ./
COPY --from=builder /builder/extracted/spring-boot-loader/ ./
COPY --from=builder /builder/extracted/snapshot-dependencies/ ./
COPY --from=builder /builder/extracted/application/ ./
ENTRYPOINT ["java", "-jar", "application.jar"]
```

Слои `dependencies` и `spring-boot-loader` меняются редко и кэшируются `Docker`; отдельные COPY помогают повторно использовать неизменившиеся runtime-слои. Извлечение в builder при изменении JAR может выполняться заново. Подробнее – в [Reusing Docker Layers with Spring Boot (Baeldung)](https://www.baeldung.com/docker-layers-spring-boot).

В видимом Dockerfile весь JAR копируется одной инструкцией, поэтому его новые байты меняют этот runtime-слой. Наличие нескольких FROM отдельно этого не исправляет. [Dockerfile для Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/packaging/container-images/dockerfiles.html)


---

## Стратегии деплоя в pipeline

## Q30. Как реализовать `blue-green` и `canary` деплой в pipeline?

**Условие.** Argo Rollouts. В видимом canary нет `trafficRouting` и `AnalysisRun`. Стабильная версия уже обслуживает запросы.

```yaml
# Argo Rollouts. Стабильная версия принимает трафик. Всего запланировано 20 реплик.
# Долю запросов за шаг считают от всех запросов к сервису за этот шаг. Замеров пока нет.
# trafficRouting и AnalysisRun не настроены.
strategy:
  canary:
    steps:
      - setWeight: 10
      - pause: { duration: 5m }
      - setWeight: 25
```

```mermaid
flowchart LR
    S["Стабильная версия · принимает трафик"]
    N["Кандидат · setWeight 10, пауза, setWeight 25"]
    C["trafficRouting и анализ не настроены"]
```

Blue-green разворачивает стабильную и новую версии параллельно и затем меняет маршрут. Canary ограничивает долю новой версии и увеличивает её постепенно. Гарантии зависят от готовности, маршрутизации, совместимости данных и условий прерывания выката. Подробнее в [стратегиях деплоя](deployment-strategies-interview.md).

**`Blue-Green`:**

```mermaid
graph LR
    A[Build & Test] --> B[Deploy to Green]
    B --> C[Smoke Test Green]
    C --> D{Passed?}
    D -->|Yes| E[Switch Traffic<br/>Blue → Green]
    D -->|No| F[Rollback]
```

В `Kubernetes` это два `Deployment` (`blue` и `green`), между которыми `Service` переключает selector. Изменение объекта Service записывается отдельно, но маршрутизация и EndpointSlices сходятся асинхронно. Существующие соединения могут продолжить обслуживаться старой версией. Для обратного переключения удерживайте старую среду готовой и совместимой с данными. В pipeline отдельным этапом ставят переключение `Service`, и делают его только после прохождения smoke test на green-среде.

**`Canary`:**

```yaml
# Argo Rollouts – canary strategy
apiVersion: argoproj.io/v1alpha1
kind: Rollout
spec:
  strategy:
    canary:
      steps:
        - setWeight: 5
        - pause: { duration: 5m }
        - setWeight: 25
        - pause: { duration: 10m }
        - setWeight: 75
        - pause: { duration: 10m }
      canaryMetadata:
        labels:
          version: canary
```

Это фрагмент стратегии Rollout. Без `trafficRouting` контроллер приближает выставленный вес пропорцией реплик. Доля запросов может отличаться. С настроенным поддерживаемым маршрутизатором контроллер управляет весом маршрута. Пауза сама не оценивает метрики. Для автоматической остановки подключают `AnalysisTemplate` и условия отказа, а после отказа сверяют состояние трафика и желаемую ревизию. [Argo Rollouts Canary](https://argo-rollouts.readthedocs.io/en/stable/features/canary/), [Analysis](https://argo-rollouts.readthedocs.io/en/stable/features/analysis/) При нуле запросов фактическая доля трафика не определена. Даже если наблюдений пока нет, контроллер может менять число реплик.

## Q31. (!) Как организовать откат (`rollback`) в pipeline?

**Условие.** В GitOps production сейчас использует digest B. Контроллер синхронизирует состояние из Git и восстанавливает расхождения. Предыдущий проверенный digest A хранится в registry, совместим с текущей схемой БД. Возросла частота ошибок. Требуется устойчиво вернуть версию A.

```text
В GitOps production сейчас использует digest B. Контроллер синхронизирует состояние из Git и восстанавливает расхождения. Предыдущий проверенный digest A хранится в registry, совместим с текущей схемой БД. Возросла частота ошибок. Требуется устойчиво вернуть версию A.
```

Откат возвращает известную рабочую версию. Заранее сохраните идентификатор артефакта и конфигурации, проверьте совместимость со схемой и данными, а после выката подтвердите восстановление по статусу и smoke-тесту.

**Стратегии отката и предусловия**

| Подход | Что возвращает | Предусловие |
|--------|----------------|-------------|
| `kubectl rollout undo` | Предыдущий шаблон Pods или указанную ревизию | История Deployment сохранена и целевая ревизия проверена |
| Выкат по digest | Конкретный артефакт | Digest доступен в registry и совместим с конфигурацией |
| Revert в config-репозитории | Желаемое состояние GitOps | Контроллер следит за этой ревизией и может выполнить sync |
| Abort в Argo Rollouts | Трафик к stable при поддерживаемой стратегии | Проверены конфигурация маршрутизации и состояние stable |

**Откат при прямом управлении выкладкой**

В отличие от GitOps выше, здесь один владелец удерживает блокировку до конца операции. Оба образа заданы по digest. Перед запуском нужно подтвердить, что `PREVIOUS_IMAGE` совместим с текущей схемой БД и конфигурацией окружения. Скрипт принимает эту совместимость как предусловие и сам её не устанавливает. Скрипт `verify-release.sh` проверяет через целевой маршрут ключевую операцию и идентификатор обслужившей её сборки. При ошибке записи сначала читаем шаблон Deployment. Если состояние неясно или обнаружена посторонняя версия, останавливаем автоматические записи и передаём проверку дежурному.

```bash
# ci/deploy-or-restore.sh
set -eu
observed() {
  kubectl -n staging get deployment/myapp -o 'jsonpath={.spec.template.spec.containers[?(@.name=="myapp")].image}'
}
verify() {
  kubectl -n staging rollout status deployment/myapp --timeout=5m &&
    current=$(observed) && [ "$current" = "$1" ] &&
    ./ci/verify-release.sh "$STAGING_URL" "${1##*@}"
}
if ! kubectl -n staging set image deployment/myapp myapp="$CANDIDATE_IMAGE"; then
  current=$(observed) || exit 2
  [ "$current" = "$CANDIDATE_IMAGE" ] || exit 2
fi
if verify "$CANDIDATE_IMAGE"; then exit 0; fi
current=$(observed) || exit 2
[ "$current" = "$CANDIDATE_IMAGE" ] || exit 2
kubectl -n staging set image deployment/myapp myapp="$PREVIOUS_IMAGE" || exit 2
verify "$PREVIOUS_IMAGE" || exit 2
exit 1
```

Код 1 оставляет выпуск неуспешным после подтверждённого восстановления. Код 2 требует сверки состояния оператором, включая случай потери ответа при возврате старой версии. Обе системы CI запускают один и тот же скрипт из доверенной ревизии.

```groovy
// Push-модель, один распорядитель deployment/myapp, namespace staging.
stage('Deploy & Verify') {
    steps {
        sh 'bash ci/deploy-or-restore.sh'
    }
}
```

**В `GitHub Actions`:**

```yaml
# Фрагмент job push-модели. CANDIDATE_IMAGE и PREVIOUS_IMAGE заданы по digest.
- name: Deploy and verify or restore
  run: bash ci/deploy-or-restore.sh
```

**Ключевой принцип:** откат – это одна команда или одно нажатие кнопки на уже существующий артефакт, а не «пересобрать предыдущую версию из старого коммита». Пересборка занимает минуты, может дать другой результат (изменились зависимости) и в самый острый момент инцидента способна сама упасть. Поэтому для надёжного отката нужен готовый предыдущий артефакт. При конкурентных выкладках и неопределённом результате команды сначала сверяют наблюдаемую ревизию, затем принимают решение.

**Важный нюанс: миграции БД.** При expand/contract сначала расширяют схему с сохранением совместимости, затем переводят приложение на новый контракт. Старую колонку удаляют только после завершения периода отката на версии, которые её используют. Если колонку уже удалили через `DROP COLUMN`, `rollout undo` приложения её не восстановит. Перед возвратом проверяют совместимость конкретного целевого digest с текущей схемой и конфигурацией. Если старая версия несовместима, используют совместимый выпуск или действуют по утверждённому плану восстановления данных.

В видимом GitOps-сценарии согласуйте возврат A в config и дождитесь sync и проверки здоровья. Ручная правка кластера при `selfHeal` может снова уступить желаемому B. [Kubernetes Deployment rollback](https://kubernetes.io/docs/concepts/workloads/controllers/deployment/#rolling-back-a-deployment), [Argo CD auto-sync](https://argo-cd.readthedocs.io/en/stable/user-guide/auto_sync/)

## Q32. Как обеспечить идемпотентность этапов pipeline?

**Условие.** Runner опубликовал версию 1.4.0, но ответ registry потерялся. Повтор использует ту же версию и ожидаемый digest. Registry запрещает подмену опубликованной версии. Отдельная версионная миграция уже отмечена успешной в Flyway.

```text
Runner опубликовал версию 1.4.0, но ответ registry потерялся. Повтор использует ту же версию и ожидаемый digest. Registry запрещает подмену опубликованной версии. Отдельная версионная миграция уже отмечена успешной в Flyway.
```

**Идемпотентность** – повторный запуск этапа приводит к тому же результату, что и единственный, и не ломает состояние системы. Зачем это нужно: pipeline регулярно перезапускают – из-за flaky-теста, упавшего runner-а, ручного retry. Если этап не идемпотентен, второй запуск может задвоить деплой, перезаписать опубликованный артефакт или повторно применить миграцию – и привести систему в неконсистентное состояние. Идемпотентность делает retry безопасным.

**Меры (и почему они работают):**
1. **Чистая среда** – каждый запуск на новом контейнере/VM (эфемерные runner), чтобы не было «хвостов» от предыдущего прогона.
2. **`./gradlew clean build`** – очистка `build/` перед сборкой убирает влияние старых артефактов.
3. **Версионированные артефакты.** Если ответ потерян, проверьте registry. При совпадении существующего digest с ожидаемым можно признать публикацию завершённой. При несовпадении остановите шаг как конфликт версии. Если артефакта нет, повторите публикацию с запретом перезаписи.
4. **`kubectl apply`** приводит контролируемые поля к желаемой конфигурации. Совпадение полей обычно означает отсутствие нового rollout. Оно не гарантирует отсутствие побочных эффектов admission webhook или сторонних контроллеров.
5. **Миграции БД** (`Flyway`) – учитывают успешные версионные записи таблицы истории. Повторяемые миграции имеют свои правила. При сбое нетранзакционного DDL проверьте фактическое состояние и историю, прежде чем повторять шаг.

**Антипаттерны:**
- Зависимость от глобального состояния между запусками
- Повторный push под изменяемым тегом `latest` без сверки digest
- Повтор опасного DDL после частичного сбоя без сверки схемы и истории миграций

Перезапуск упавшего `pipeline` не должен ломать окружение. Если этап не идемпотентен (например, отправка email) – защитить guard-условием или вынести в отдельный процесс.

---

## Специализированные pipeline

## Q33. Что такое pipeline для монолита vs микросервисов?

**Условие.** У продукта A один развёртываемый бинарник. У продукта B отдельно выпускаются Orders и Billing. Новый Orders меняет HTTP-контракт, старый Billing некоторое время останется в production. Требуется определить, что строить, проверять и выпускать в каждом случае.

```text
У продукта A один развёртываемый бинарник. У продукта B отдельно выпускаются Orders и Billing. Новый Orders меняет HTTP-контракт, старый Billing некоторое время останется в production. Требуется определить, что строить, проверять и выпускать в каждом случае.
```

| Аспект | Монолит | Микросервисы |
|--------|---------|-------------|
| Репозиторий | Один или несколько модулей с общей упаковкой | Отдельные репозитории или monorepo |
| Pipeline | Общий выпуск, проверки можно разделить | У каждого сервиса свой путь выпуска, возможен общий workflow |
| Сборка | Общий бинарник | Затронутые сервисы |
| Тесты | Проверки модулей и общего приложения | Проверки сервисов и контрактов |
| Деплой | Весь артефакт | Только изменённый сервис |
| Объём типового выпуска | Один общий артефакт | Артефакты затронутых сервисов |
| Координация | Простая | Сложная (версии, зависимости) |

Принципиальная разница в том, что у монолита одна единица выпуска (на rolling update старые и новые реплики могут сосуществовать), а для микросервисов он распределён (сервисы выкатываются и версионируются независимо). Из этого вырастают и плюсы, и главная сложность микросервисного CI – координация версий и совместимость между сервисами.

- **Монолит.** Проверки модулей можно разделить и запускать по графу зависимостей. Перед выпуском проверяют собранное приложение как единое целое.
- **Микросервисы (repo per service):** у каждого сервиса свой независимый pipeline. Изменение общей библиотеки распространяется через downstream-триггер или `Dependabot`/`Renovate`, который создаёт PR в каждом потребителе – иначе сервисы разъедутся по версиям незаметно.
- **Микросервисы (monorepo):** все сервисы в одном репозитории, а path filters определяют, какие из них пересобирать при изменении (см. Q34). Поскольку прямого compile-time контроля между сервисами нет, совместимость проверяют контрактными тестами (`Spring Cloud Contract`, `Pact`) прямо в pipeline.

В сценарии Orders проверяет совместимость нового контракта со старым Billing до выката. Успешный unit-прогон самого Orders такой совместимости не устанавливает.

## Q34. Как организовать pipeline для монорепозитория?

**Условие.** В монорепозитории изменился только libs/common. Его напрямую использует Orders, а Billing использует модуль Adapters, который зависит от common. Search независим. Текущий path filter каждого сервиса включает только его собственный каталог.

```text
В монорепозитории изменился только libs/common. Его напрямую использует Orders, а Billing использует модуль Adapters, который зависит от common. Search независим. Текущий path filter каждого сервиса включает только его собственный каталог.
```

В монорепо несколько проектов/сервисов живут в одном репозитории. Центральная задача его pipeline – собирать и тестировать только то, что реально затронуто изменением, а не весь репозиторий. Иначе правка одной строки в одном сервисе запускала бы сборку всех – и при росте монорепо pipeline становится неприемлемо медленным. Поэтому ключевой механизм здесь – определение «затронутого» по изменённым файлам.

**`GitHub Actions` – path filters:**

```yaml
on:
  push:
    paths:
      - 'services/order-service/**'
      - 'libs/common/**'

jobs:
  build-order-service:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - run: ./gradlew :order-service:build
```

**`GitLab CI` – `rules:changes`:**

```yaml
build-order-service:
  rules:
    - changes:
        - services/order-service/**
        - libs/common/**
  script:
    - ./gradlew :order-service:build
```

**Инструменты для монорепо:**
- `Nx` / `Turborepo` – определение затронутых проектов по графу зависимостей
- `Gradle` multi-project – `./gradlew :affected-module:build`
- `Bazel` – инкрементальная сборка с кэшированием

**Важный подводный камень path filters:** они смотрят только на изменённые пути, но не понимают зависимостей. Если правка в `libs/common/**` затрагивает десять сервисов, наивный фильтр по пути сервиса их пропустит. Поэтому правило: при изменении shared-библиотеки пересобирать все зависимые от неё сервисы. Что именно зависит, подсказывает граф зависимостей (`./gradlew dependencies`); инструменты используют объявленные связи и учитываемые входы. Глобальные конфиги, lockfiles и генерацию кода включайте в модель явно.

В сценарии меняется common, поэтому затронуты Orders, Adapters и Billing. Search можно пропустить, если глобальные входы прежние. Для required check в GitHub Actions не пропускайте весь обязательный workflow фильтром: пропущенный из-за path filter workflow может оставить проверку Pending. Подойдёт отдельный всегда выдающий статус job, который учитывает результат определения затронутых модулей. [GitHub workflow filters](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax#onpushpull_requestpull_request_targetpathspaths-ignore)

## Q35. Что такое pipeline для инфраструктуры (`IaC`, `Terraform`)?

**Условие.** Terraform 1.10+, удалённый backend с блокировкой state. Инженер утверждает сохранённый план P для коммита C. Перед apply другая операция сохраняет state с новым serial в том же workspace. Команда обязана применять только утверждённые действия с аудитом ревизии, плана и результата.

```text
Terraform 1.10+, удалённый backend с блокировкой state. Инженер утверждает сохранённый план P для коммита C. Перед apply другая операция сохраняет state с новым serial в том же workspace. Команда обязана применять только утверждённые действия с аудитом ревизии, плана и результата.
```

```mermaid
flowchart LR
    C["Коммит C"] --> P["Сохранённый план P"]
    P --> A["Согласование"]
    S["Другая операция меняет state"]
```

IaC pipeline связывает версию конфигурации, вычисленный план и применение. В production из сценария команда требует ручное согласование. См. также штатные операции [Kubernetes](../devops/kubernetes-interview.md). Для других окружений допускаются автоматические проверки по согласованной политике.

**Этапы:**

```mermaid
graph LR
    A[Checkout] --> B[terraform init]
    B --> C[terraform validate]
    C --> D[terraform plan]
    D --> E[Manual Approval]
    E --> F[terraform apply]
    F --> G[Verify]
```

**Пример GitHub Actions**

Оба runner используют Linux x86_64, одинаковый абсолютный путь, Terraform 1.10.5, закреплённые модули и провайдеры, один lockfile, backend и workspace. Локальных файлов, созданных планированием и нужных при применении, нет. В ином случае переносите защищённый рабочий каталог с зависимостями по [инструкции HashiCorp](https://developer.hashicorp.com/terraform/tutorials/automation/automate-terraform).

```yaml
# GitHub.com. Изолированные runner, настроенные OIDC и backend.
# Секретный plan.tfplan передаёт ограниченное хранилище артефактов команды.
jobs:
  plan:
    runs-on: ubuntu-24.04
    steps:
      - uses: actions/checkout@v4
      - uses: hashicorp/setup-terraform@v3
        with:
          terraform_version: '1.10.5'
      - run: |
          terraform init -lockfile=readonly
          terraform validate
          terraform plan -out=plan.tfplan
          ./ci/store-plan.sh plan.tfplan
  apply:
    needs: plan
    runs-on: ubuntu-24.04
    environment: production
    steps:
      - uses: actions/checkout@v4
      - uses: hashicorp/setup-terraform@v3
        with:
          terraform_version: '1.10.5'
      - run: |
          terraform init -lockfile=readonly
          ./ci/restore-approved-plan.sh plan.tfplan
          terraform apply plan.tfplan
          ./ci/verify-infra.sh
```

`verify-infra.sh` читает фактические параметры ресурсов и проверяет доступность ожидаемого сервиса. При расхождении job завершается ошибкой. Здесь скрипты команды привязывают защищённый файл плана к run, коммиту, backend и workspace, а при восстановлении проверяют идентичность с согласованным планом. План может содержать секреты. Ограничьте чтение, срок хранения и выдачу файла. При изменившемся serial state Terraform отклоняет сохранённый план как устаревший. Сформируйте и согласуйте новый. Блокировка не удерживается всё время между plan и apply и не запрещает внешнее изменение инфраструктуры.

**Безопасность IaC-pipeline:**
- **State в удалённом хранилище** (`S3` с `use_lockfile = true` в Terraform 1.10+, DynamoDB locking объявлен устаревшим), а не локально – иначе состояние инфраструктуры живёт на чьём-то ноутбуке.
- **Блокировка state** при параллельном запуске – два одновременных `apply` без лока могут привести state в нерабочее состояние.
- **Секреты облака через `OIDC` federation** – без долгоживущих ключей: pipeline получает временные права на время прогона (см. Q26).

[Сохранённый Terraform plan](https://developer.hashicorp.com/terraform/cli/commands/plan), [S3 backend](https://developer.hashicorp.com/terraform/language/backend/s3)


---

## Мониторинг и оптимизация

## Q36. Как мониторить и оптимизировать время выполнения pipeline?

**Условие.** У pipeline очередь 150 с, сборка 60 с. Следом одновременно идут unit 120 с и lint 30 с, затем общий деплой 50 с. Ускорение lint на 20 с не меняет время unit. Измерения сняты по одному и тому же запуску, свободные runner для обеих проверок есть. За неделю для этого же PR workflow учитывают только завершённые запуски со статусом success или failure. Доли каждого исхода считают от их общего числа. Для доли повторов из-за нестабильности берут все повторные запуски тестов этой группы.

```text
У pipeline очередь 150 с, сборка 60 с. Следом одновременно идут unit 120 с и lint 30 с, затем общий деплой 50 с. Ускорение lint на 20 с не меняет время unit. Измерения сняты по одному и тому же запуску, свободные runner для обеих проверок есть. За неделю для этого же PR workflow учитывают только завершённые запуски со статусом success или failure. Доли каждого исхода считают от их общего числа. Для доли повторов из-за нестабильности берут все повторные запуски тестов этой группы.
```

Оптимизация pipeline начинается не с угадывания, а с измерения: сначала выделяют ожидание runner и критический путь по графу jobs, потом бьют точно по нему. Оптимизировать «на глаз» бессмысленно – можно неделю ускорять сборку, когда всё время съедают тесты. Поэтому метрики – это в первую очередь инструмент поиска узкого места.

**Что измерять:**
- Время pipeline и его перцентили. Change lead time дополнительно включает время от коммита до успешного production-деплоя.
- Время каждого этапа отдельно – именно это вскрывает bottleneck.
- Доли success и failure среди завершившихся с этими статусами запусков одного workflow. При пустой выборке обе доли не определены.
- Queue time (ожидание свободного runner) – если он велик, проблема не в pipeline, а в нехватке агентов.
- Частота flaky-тестов – нестабильные тесты заставляют делать ненужные retry и подрывают доверие к pipeline.

**Инструменты:**
- `Jenkins` – Pipeline Stage View, Blue Ocean, Prometheus plugin
- `GitHub Actions` – Actions tab, `gh run view RUN_ID --json jobs,startedAt,updatedAt,conclusion`
- `GitLab CI` – CI/CD Analytics, Pipeline Charts
- Внешние – `Datadog CI Visibility`, `Grafana` + `Prometheus`

**Оптимизация по измерениям.** В видимом сценарии до конца деплоя проходит 150 + 60 + max(120, 30) + 50 = 380 с. Экономия на lint не двигает последующий барьер. Сначала изучите очередь и ветку unit. При других данных приоритет может измениться: для скачивания зависимостей помогает кэш, для вычислений нужны ресурсы runner или разбиение задач, для повторяющихся вычислений можно переиспользовать результаты по входам.

Для p95 используйте сопоставимые запуски одного типа. Отдельно считайте отмены. Среди повторных запусков тестов выделяйте подтверждённые повторы из-за нестабильности. Если повторов нет, доля по этой причине не определена.

---

## GitOps pipeline и DORA

## Q37. (!) Как выглядит GitOps-pipeline с разделением `app` и `config` репозиториев?

**Условие.** После merge в app CI проверил и опубликовал образ с digest B. В отслеживаемой ветке config и в кластере пока digest A. Коммиты в config проходят ревью. Argo CD отслеживает эту ветку, auto-sync и self-heal включены. У CI есть право открыть PR в config.

```text
После merge в app CI проверил и опубликовал образ с digest B. В отслеживаемой ветке config и в кластере пока digest A. Коммиты в config проходят ревью. Argo CD отслеживает эту ветку, auto-sync и self-heal включены. У CI есть право открыть PR в config.
```

```mermaid
flowchart LR
    A["app · merge"] --> I["Registry · опубликован B"]
    G["config · отслеживаемая ветка · A"]
    K["Кластер · A"]
    C["Argo CD · auto-sync и self-heal"]
```

В GitOps CI собирает и проверяет артефакт. Предложенное изменение желаемого состояния попадает в config после согласования. Контроллер развёртывания читает config и приводит кластер к нему согласно правилам синхронизации.

**Схема взаимодействия:**

```mermaid
sequenceDiagram
    participant Dev as Developer
    participant AppRepo as App Repo
    participant CI as CI Pipeline
    participant Registry as Container Registry
    participant CfgRepo as Config Repo
    participant ArgoCD as Argo CD
    participant K8s as Kubernetes

    Dev->>AppRepo: merge approved PR
    AppRepo->>CI: webhook trigger
    CI->>CI: build + test + analysis
    CI->>Registry: publish candidate digest B
    CI->>CfgRepo: PR: image digest B
    CfgRepo->>CfgRepo: Review + Merge
    ArgoCD->>CfgRepo: poll / webhook
    ArgoCD->>K8s: sync (apply manifests)
    K8s-->>ArgoCD: resource status
```

**Почему именно два репозитория, а не один?** Это частый уточняющий вопрос. Разделение `app` (код) и `config` (манифесты деплоя) даёт разграничение прав и чистую историю деплоев, отдельную от истории кода.

| Аргумент | Объяснение |
|----------|-----------|
| Разные права | CI-бот пишет в `config`-репо, не имеет доступа к `app`-репо production ветке |
| Аудит деплоев | Git показывает согласованное состояние. Фактическую выкладку подтверждают статус контроллера и события окружения |
| Rollback | Revert в config возвращает предыдущую декларацию. Контроллер применяет её при следующей синхронизации |
| Drift detection | `Argo CD` видит расхождение кластера с `config`-репо |

**Изменение overlay в PR config-репозитория (Kustomize):**

```yaml
# apps/myapp/overlays/staging/kustomization.yaml
resources:
  - ../../base
images:
  - name: myapp
    newName: registry.example.com/team/myapp
    digest: sha256:bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb
```

**Структура `config`-репо с Kustomize:**

```
gitops-config/
├── apps/
│   └── myapp/
│       ├── base/
│       │   ├── deployment.yaml    # image: myapp (без тега)
│       │   ├── service.yaml
│       │   └── kustomization.yaml
│       └── overlays/
│           ├── dev/
│           │   └── kustomization.yaml  # images: digest для dev
│           ├── staging/
│           │   └── kustomization.yaml  # images: digest для staging
│           └── prod/
│               └── kustomization.yaml  # images: digest для prod
└── argocd/
    ├── myapp-dev.yaml     # Application CRD
    ├── myapp-staging.yaml
    └── myapp-prod.yaml
```

До merge в config push образа B не меняет желаемое состояние. После merge `auto-sync` применяет отслеживаемый overlay. `selfHeal` исправляет дрейф в кластере даже без нового коммита. `prune` управляет удалением ресурсов, исчезнувших из декларации; политику включения выбирают отдельно. Для отката согласуйте возврат digest A в config. Flux Image Automation может обновлять декларацию по настроенной политике выбора версии. [Argo CD auto-sync](https://argo-cd.readthedocs.io/en/stable/user-guide/auto_sync/), [Kustomize image customization](https://kubernetes.io/docs/tasks/manage-kubernetes-objects/kustomization/)

## Q38. Что такое DORA-метрики и как их улучшить через pipeline?

**Условие.** За неделю у одного сервиса 20 различных выкладок фактически изменили production. Из них четыре потребовали немедленного вмешательства, три были незапланированными исправлениями инцидентов. Для обеих долей берут все 20 выкладок. Известны времена коммитов, успешной доставки изменений, сбоев выкладки и подтверждённого восстановления.

```text
За неделю у одного сервиса 20 различных выкладок фактически изменили production. Из них четыре потребовали немедленного вмешательства, три были незапланированными исправлениями инцидентов. Для обеих долей берут все 20 выкладок. Известны времена коммитов, успешной доставки изменений, сбоев выкладки и подтверждённого восстановления.
```

```mermaid
flowchart LR
    C["Времена коммитов"]
    D["20 production-деплоев"]
    F["4 выкладки потребовали вмешательства"]
    R["3 выкладки устраняли инциденты"]
    T["Времена подтверждённого восстановления"]
```

Руководство DORA описывает пять метрик производственной доставки. Историческую модель Four Keys можно встретить в старых отчётах и дашбордах. Для сравнения периодов сверяйте определения и источники событий. [Метрики DORA](https://dora.dev/guides/dora-metrics/), [Four Keys в отчёте за 2024 год](https://dora.dev/research/2024/dora-report/2024-dora-accelerate-state-of-devops-report.pdf#page=10)

| Метрика | Что измеряет | Чем может помочь pipeline |
|---------|---------------|----------------------------|
| Change lead time | От коммита до успешной выкладки в production | Уменьшить ожидание проверок и ускорить критический путь |
| Deployment frequency | Число production-деплоев за период или время между ними | Делать поставку небольших изменений регулярной |
| Failed deployment recovery time | Время восстановления после неудачного деплоя, требовавшего вмешательства | Сократить обнаружение проблемы и проверенный откат |
| Change fail rate | Доля деплоев, потребовавших немедленного вмешательства | Блокировать несовместимые изменения до prod, ограничивать риск canary |
| Deployment rework rate | Доля незапланированных деплоев из-за production-инцидентов | Устранять повторяющиеся причины и контролировать качество исправлений |

В сценарии частота составляет 20 деплоев за неделю, доля неудачных деплоев 4 / 20 = 20%, доля незапланированных исправлений 3 / 20 = 15%. Это разные числители. Для lead time нужны пары commit и успешная выкладка, для recovery time нужны времена неудачной выкладки и подтверждённого восстановления. Время запуска CI само по себе эти метрики не определяет.

Свяжите события по идентификатору выкладки и сохраните digest и коммиты. Например, запуск 41 остановился до применения и не попал в выборку. Выкладка 42 изменила production в 10:00 и сразу потребовала вмешательства. В 10:12 отдельная незапланированная выкладка 43 доставила исправление, в 10:15 проверка подтвердила восстановление после сбоя 42. Это две выкладки и 15 минут восстановления. Повтор сообщения о выкладке 43 не добавляет третью операцию. Метаданные `gh run list` помогают найти запуски, но их статусы не заменяют события применения.

Если за неделю подтверждено отсутствие выкладок, частота равна нулю, обе доли не определены. Если были выкладки без сбоев, доля сбоев равна 0%, а для времени восстановления нет наблюдений. При неполном журнале сначала установите полноту данных.

---


## See also

- [Стратегии деплоя](deployment-strategies-interview.md) – `blue-green`, `canary`, `rolling update`
- [Docker](../devops/docker-interview.md) – контейнеризация, `Dockerfile`, `multi-stage build`
- [Kubernetes](../devops/kubernetes-interview.md) – оркестрация, `Helm`, `ArgoCD`
- [Git](../devops/git-interview.md) – ветвление, `trunk-based`, `GitFlow`
- [Стратегии тестирования](../testing/test-strategies-interview.md) – пирамида тестов, `TDD`
- [Test Automation](../testing/test-automation-interview.md) – автоматизация тестирования в CI/CD
- [Практики code review](../leadership/code-review-practices-interview.md) – quality gates и автоматизация проверок
- [AI Agents](../ai-ml/ai-agents-interview.md)
- [Embeddings](../ai-ml/embeddings-interview.md)
- [LLM Basics](../ai-ml/llm-basics-interview.md)
- [LLM Integration Patterns](../ai-ml/llm-integration-patterns-interview.md)
- [MLOps](../ai-ml/mlops-interview.md)
