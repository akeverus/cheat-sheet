# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run

```bash
# Run the application (no API keys needed — see "Источник вопросов" below)
docker compose up -d postgres
./gradlew bootRun

# Build without tests
./gradlew build -x test

# Run all tests
./gradlew test

# Run a single test class
./gradlew :quiz-app:test --tests "com.cheatsheet.quiz.service.SpacedRepetitionServiceTest"

# Run tests with coverage check
./gradlew check

# Generate coverage report
./gradlew jacocoTestReport
```

App runs at http://localhost:8080. Swagger UI at http://localhost:8080/swagger-ui.html.

## Module Structure

Three Gradle modules:
- **`quiz-domain`** — pure domain model (`InterviewQuestion`, `InterviewSession`, `QuestionOption`, etc.). No Spring, no infrastructure dependencies.
- **`quiz-persistence`** — JDBC repositories + Flyway migrations (`src/main/resources/db/migration/`). **PostgreSQL only** (since 2026-05-25); локально стартуется через `docker compose up -d postgres`.
- **`quiz-app`** — Spring Boot application: controllers, services, config.

Тесты обоих модулей крутятся на **Testcontainers PostgreSQL 16-alpine** (нужен Docker daemon). `quiz-persistence` тесты наследуются от `AbstractPostgresRepositoryTest` — один контейнер на JVM, TRUNCATE между тестами. `quiz-app` тесты подхватывают `jdbc:tc:postgresql:16-alpine:///` из `application-test.yml`.

## Architecture & Layer Rules

Enforced by ArchUnit (`LayeredArchitectureTest`):
- `domain` → no dependencies on api/service/persistence/config
- `service` → no dependencies on controllers or security classes
- `persistence` → no dependencies on api layer

Package layout in `quiz-app`:
```
com.cheatsheet.quiz
  feature/           # vertical slices: interview/, export/, admin/, auth/
    interview/       # controller/, dto/, mapper/, service/, usecase/
  service/           # cross-cutting services: admin/, cache/, diagram/, event/, imports/, strategy/
  api/               # REST API wiring: controller/, dto/, mapper/, security/, validation/, constants/
  common/            # exceptions, shared constants
  config/            # Spring configuration: app/, web/, runtime/
  infrastructure/    # bootstrap/, health/, render/, search/
```

## Источник вопросов (AI в проекте нет)

AI/LLM-код вырезан целиком: нет пакета `llm/`, нет `service/ai/`, нет `AIQuestionService`,
`AiQuestionClient`, `QuestionPromptBuilder`, каталога `prompts/`. **Нет и флага, которым
это можно было бы включить** — ни `app.ai.*`, ни `AI_FALLBACK_ENABLED`, ни `app.aiProvider`
в конфигурации не существует. Отсутствие генерации — свойство кода, а не настройки.
API-ключи не нужны ни для чего.

- Текст вопросов импортируется из `cheatsheets/interview/**/*.md` (`service/imports/`).
- MCQ-варианты грузятся из `seed/mcq/<category>/<topic>.json` через `McqJsonLoader` на старте.
- Для редакции MCQ используй `/mcq-quality-fixer` и
  [workflow](docs/mcq-quality/workflow.md): полный JSON, вся парная теория и
  [единый промпт](PROMPT_PLAN_INTERVIEW.md) входят в одну задачу. Модель
  генерирует тему целиком. Для изолированного дефекта
  автор меняет согласованные места опубликованной версии, сохраняя её
  стиль, глубину и форматирование, и возвращает полный файл.
  Координатор переносит готовый JSON
  как есть. Независимое ревью проводится по опубликованной версии.
  Действующий [план тренажёра](docs/trainer-release.md) ведёт один
  координатор с временными исполнителями. Банк 339 тем уже прошёл редакцию.
- `OptionLookupService` ходит только в БД/кэш. Нет сидера → пустой список → MVC форсит
  `flashcardMode=true`, вопрос показывается флешкартой. Это штатное поведение, не деградация.

## Key Configuration (`app.*` prefix in `application.yml`)

| Property | Default |
|----------|---------|
| `app.security.mode` | `local` (одиночный режим; `multi` включает аутентификацию) |
| `app.admin-token` | пусто → `/export` и `/settings/reset-options` закрыты |
| `app.sensitive-rate-limit-per-minute` | `20` |
| `app.scheduling.algorithm` | `sm2` (альтернатива — `fsrs`) |
| `app.interview.default-exam-count` | `20` |
| `app.interview.max-session-count` | `200` |
| `app.cache.option-max-size` / `ttl-hours` | `500` / `1` |
| `app.interview-reset-on-startup` | `false` (TRUNCATE + переимпорт из md/JSON) |

Production profile (`prod`): disables Swagger UI. PostgreSQL is the **default** (base `application.yml`) datastore — there is no separate `postgres` profile. Tests run under the `test` profile (Testcontainers).

## Testing Conventions

- Unit tests alongside their classes (standard Spring Boot test layout)
- `TestQuestionBuilder` — builder for domain test fixtures
- `TestInterviewPath` — helper for resolving test markdown question files
- Integration tests use Testcontainers for PostgreSQL (`PostgresIntegrationTest`)
- Architecture rules in `architecture/LayeredArchitectureTest`

## Proactive Code Edits

When a request is clear, proceed directly with changes — no confirmation needed before edits. Ask only when requirements are ambiguous or the action is destructive/irreversible.

## Навигация и разрешения

Используй поиск по исходникам и локальную документацию по затронутой области. Проверяй итог по риску изменения. Для MCQ применяй отдельный [процесс](docs/mcq-quality/workflow.md); не добавляй проверки скриптами.

Подключай исполнителя только при независимой задаче или отдельной потребности в контексте. Сохраняй штатную песочницу, разрешения и подтверждения.

**Вывод инструментов.** Используй RTK для объёмного вывода, полный вывод оставляй для диагностики и точной проверки. Примеры и исключения: [RTK.md](RTK.md).
