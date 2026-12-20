---
title: "Вопросы на собеседовании: MCP (Model Context Protocol)"
description: "Открытый протокол интеграции LLM с tools/resources/prompts: архитектура host/client/server, JSON-RPC, транспорты stdio/HTTP, capabilities, security."
tags:
  - interview
  - ai-ml
  - mcp
type: "interview"
difficulty: "intermediate"
aliases:
  - "MCP interview"
  - "Model Context Protocol собеседование"
  - "MCP server client"
  - "Anthropic MCP"
updated: "2026-11-05"
---

# Вопросы на собеседовании: `MCP (Model Context Protocol)`

**MCP** стандартизирует интеграцию LLM-приложений с данными, инструментами и шаблонами промптов. Он работает поверх **JSON-RPC 2.0** через **stdio** или **Streamable HTTP**. Основные примеры используют редакцию `2026-07-28`. Сравнение с `2025-11-25` показывает, что меняется при переходе от рукопожатия к самодостаточным запросам. Для реализации обязательно сверяйте версию, которую поддерживают конкретные клиент, сервер и SDK.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Model Context Protocol — официальный сайт](https://modelcontextprotocol.io/)
- [MCP Specification 2026-07-28](https://modelcontextprotocol.io/specification/2026-07-28)
- [Anthropic Engineering: Introducing the Model Context Protocol](https://www.anthropic.com/news/model-context-protocol)
- [GitHub: спецификация и схемы MCP](https://github.com/modelcontextprotocol/modelcontextprotocol)
- [GitHub: modelcontextprotocol/servers — reference implementations](https://github.com/modelcontextprotocol/servers)
- [GitHub: modelcontextprotocol/typescript-sdk](https://github.com/modelcontextprotocol/typescript-sdk)
- [GitHub: modelcontextprotocol/python-sdk](https://github.com/modelcontextprotocol/python-sdk)
- [Claude Desktop MCP quickstart](https://modelcontextprotocol.io/quickstart/user)
- [Claude Code: MCP integration docs](https://docs.claude.com/en/docs/claude-code/mcp)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и архитектура**
- [Q1. (!) Что такое MCP и какую проблему он решает?](#q1--что-такое-mcp-и-какую-проблему-он-решает)
- [Q2. (!) Архитектура Host / Client / Server?](#q2--архитектура-host--client--server)
- [Q3. Почему один Client : один Server, а не «общая шина»?](#q3-почему-один-client--один-server-а-не-общая-шина)
- [Q4. (!) Чем MCP отличается от OpenAI Functions, LangChain tools и OpenAPI?](#q4--чем-mcp-отличается-от-openai-functions-langchain-tools-и-openapi)

**JSON-RPC и транспорты**
- [Q5. (!) Почему JSON-RPC 2.0? Что внутри сообщения?](#q5--почему-json-rpc-20-что-внутри-сообщения)
- [Q6. (!) Транспорты: stdio vs HTTP+SSE vs Streamable HTTP?](#q6--транспорты-stdio-vs-httpsse-vs-streamable-http)
- [Q7. Когда выбирать stdio, а когда HTTP?](#q7-когда-выбирать-stdio-а-когда-http)
- [Q8. Как изменился жизненный цикл MCP в версии 2026-07-28?](#q8-как-изменился-жизненный-цикл-mcp-в-версии-2026-07-28)

**Capabilities (resources / tools / prompts / sampling)**
- [Q9. (!) Чем различаются resources, tools и prompts?](#q9--чем-различаются-resources-tools-и-prompts)
- [Q10. (!) Resources — что это и как адресуются?](#q10--resources--что-это-и-как-адресуются)
- [Q11. (!) Tools — формат описания и вызова?](#q11--tools--формат-описания-и-вызова)
- [Q12. Prompts — зачем они нужны клиенту?](#q12-prompts--зачем-они-нужны-клиенту)
- [Q13. (!) Client capabilities: sampling и roots?](#q13--client-capabilities-sampling-и-roots)
- [Q14. Как менялись подписки на resource updates?](#q14-как-менялись-подписки-на-resource-updates)
- [Q15. Pagination и completion для аргументов?](#q15-pagination-и-completion-для-аргументов)

**Создание MCP-сервера (TS / Python)**
- [Q16. (!) Минимальный MCP-сервер на TypeScript?](#q16--минимальный-mcp-сервер-на-typescript)
- [Q17. (!) Минимальный MCP-сервер на Python?](#q17--минимальный-mcp-сервер-на-python)
- [Q18. Регистрация сервера в Claude Desktop (claude_desktop_config.json)?](#q18-регистрация-сервера-в-claude-desktop-claude_desktop_configjson)
- [Q19. (!) Регистрация в Claude Code: .mcp.json и CLI?](#q19--регистрация-в-claude-code-mcpjson-и-cli)

**Безопасность и user consent**
- [Q20. (!) Какие риски безопасности у MCP-серверов?](#q20--какие-риски-безопасности-у-mcp-серверов)
- [Q21. (!) User consent flow и human-in-the-loop?](#q21--user-consent-flow-и-human-in-the-loop)
- [Q22. Capability scoping и sandboxing?](#q22-capability-scoping-и-sandboxing)
- [Q23. Prompt injection через данные resources?](#q23-prompt-injection-через-данные-resources)

**Production-серверы и интеграции**
- [Q24. (!) Как выбрать MCP-сервер для production?](#q24--как-выбрать-mcp-сервер-для-production)
- [Q25. Как Host работает с несколькими MCP-серверами?](#q25-как-host-работает-с-несколькими-mcp-серверами)
- [Q26. Какие официальные MCP SDK есть и что означает tier?](#q26-какие-официальные-mcp-sdk-есть-и-что-означает-tier)

**Lifecycle и edge cases**
- [Q27. Стандартные ошибки JSON-RPC и специфичные для MCP?](#q27-стандартные-ошибки-json-rpc-и-специфичные-для-mcp)
- [Q28. Как клиент узнаёт об изменении списков tools и resources?](#q28-как-клиент-узнаёт-об-изменении-списков-tools-и-resources)
- [Q29. Компромиссы: stateful-протокол против stateless HTTP?](#q29-компромиссы-stateful-протокол-против-stateless-http)
- [Q30. Что проверить при внедрении MCP версии 2026-07-28?](#q30-что-проверить-при-внедрении-mcp-версии-2026-07-28)


## Q1. (!) Что такое MCP и какую проблему он решает?

```text
Четыре приложения с LLM хотят подключать одни и те же три системы. Сейчас каждая пара использует собственный интерфейс. Что стандартизирует MCP и при каких условиях можно переиспользовать интеграции?
```

**MCP (Model Context Protocol)** — открытый протокол, по которому приложение с моделью получает контекст и вызывает инструменты внешних систем. Он задаёт роли Host, Client и Server, формат обмена JSON-RPC и примитивы `tools`, `resources`, `prompts`. Протокол появился в 2024 году; здесь для устройства ядра используется [редакция 2026-07-28](https://modelcontextprotocol.io/specification/2026-07-28).

Без общего контракта для N приложений и M источников данных могут понадобиться до N×M разных адаптеров. MCP позволяет переиспользовать клиентскую и серверную реализации, поэтому **N+M — ориентир для числа интеграций, а не гарантия совместимости**. Конкретная связка всё равно зависит от поддерживаемой редакции протокола, транспорта, возможностей, настроек доступа и политики хоста.

Например, один Host может подключить сервер файловой системы и сервер задач через отдельные MCP Client. Сервер предлагает операции; Host решает, какие из них разрешить и показать модели. MCP не выдаёт доступ к системе сам по себе.


## Q2. (!) Архитектура Host / Client / Server?

```text
В IDE есть чат, компонент связи с каталогом документов и отдельно работающий каталог. Нужно сопоставить их с ролями Host, Client и Server. Кто управляет разрешениями и какие данные получает каждая сторона?
```

```mermaid
flowchart LR
    IDE["IDE: чат и модель"]
    LINK["Компонент связи с каталогом"]
    DOCS["Отдельный каталог документов"]
    IDE --- LINK --- DOCS
```

В [архитектуре MCP](https://modelcontextprotocol.io/docs/2026-07-28/learn/architecture) Host управляет приложением, а Client — протокольная сторона связи с конкретным Server.

| Роль | Что это | Примеры |
|---|---|---|
| **Host** | Приложение, которое создаёт клиентов, управляет их подключением и решает, какие возможности доступны модели и пользователю. | IDE или агентное приложение |
| **Client** | Протокольный компонент Host для связи с одним Server; связь 1:1 логическая, а не требование отдельной stateful-сессии. | Клиент файлового сервера внутри Host |
| **Server** | Локальная или удалённая реализация, предоставляющая поддерживаемые `tools`, `resources` и `prompts`. | Сервер файловой системы или задач |

```mermaid
graph TB
    subgraph Host["Host"]
        LLM[LLM core / chat UI]
        C1[Client #1]
        C2[Client #2]
    end

    S1[Server: filesystem]
    S2[Server: tasks]

    LLM --> C1
    LLM --> C2
    C1 <-->|JSON-RPC| S1
    C2 <-->|JSON-RPC| S2
```

В редакции **2026-07-28** ядро протокола stateless: вместо `initialize` клиент использует `server/discover`, а версия и возможности передаются с запросом в `_meta`. Приложение сервера при этом может хранить своё состояние, например объект по явно переданному идентификатору. Редакции **2025-11-25 и старше** используют `initialize` и согласование при открытии сессии; их нельзя описывать как ту же схему. См. [versioning](https://modelcontextprotocol.io/specification/2026-07-28/basic/versioning) и [описание релиза](https://blog.modelcontextprotocol.io/posts/2026-07-28/).


## Q3. Почему один Client : один Server, а не «общая шина»?

```text
Один Host подключает каталог документов и сервис задач. У подключений разные права, а каталог иногда не отвечает. Сравните границы связей в MCP 2026-07-28 и гарантии, которые должен обеспечить сам Host.
```

Модель **один Client на один Server** позволяет Host отдельно настраивать подключение, доступ и выбор возможностей каждого сервера. Host может объединить разрешённые инструменты для модели и направить вызов нужному клиенту. Это архитектурная схема, а не требование показать модели *все* инструменты каждого сервера.

Логическая связь 1:1 сама по себе **не гарантирует изоляцию отказов или согласие пользователя**: Host должен задать таймауты, обработать сбои и применить политику доступа. В редакции 2026-07-28 нет обязательного stateful-handshake для каждой пары; версия и возможности передаются в запросах, а сервер доступен через `server/discover`. Подписки и потоковые сообщения зависят от поддерживаемых возможностей и не нужны для базового вызова инструмента. См. [архитектуру](https://modelcontextprotocol.io/docs/2026-07-28/learn/architecture) и [правила версий](https://modelcontextprotocol.io/specification/2026-07-28/basic/versioning).


## Q4. (!) Чем MCP отличается от OpenAI Functions, LangChain tools и OpenAPI?

```text
Приложение передаёт модели описание функций OpenAI, использует LangChain и обращается к HTTP API с описанием OpenAPI. Где в этой схеме можно добавить MCP и какой обмен он будет описывать?
```

| Механизм | Что задаёт | Типичная граница |
|---|---|---|
| **MCP** | Протокол обмена между Host/Client и Server: обнаружение возможностей, инструменты, ресурсы и промпты. | Интеграция приложения с внешним сервером. |
| **OpenAI function calling** | Описание инструмента для модели и цикл его вызова через OpenAI API. | Взаимодействие приложения с моделью; реализация функции остаётся в приложении. |
| **LangChain tools** | Программную абстракцию инструмента для агента и модели. | Код приложения на LangChain. |
| **OpenAPI** | Машиночитаемое описание HTTP API. | Контракт HTTP-сервиса и его операций. |

Эти механизмы можно **совмещать**: MCP Server может оборачивать HTTP API, описанное OpenAPI; Host может пользоваться function calling модели для выбора инструмента MCP Server. Сам OpenAPI-документ не становится MCP Server, а схема функции не определяет MCP-транспорт. OpenAI API также [поддерживает подключение MCP-серверов](https://developers.openai.com/api/docs/guides/tools-connectors-mcp); поэтому утверждение «MCP только для другого провайдера» неверно. См. [LangChain tools](https://docs.langchain.com/oss/python/langchain/tools) и [спецификацию OpenAPI](https://spec.openapis.org/oas/v3.1.1.html).


## Q5. (!) Почему JSON-RPC 2.0? Что внутри сообщения?

```text
Для MCP 2026-07-28 клиент отправил запрос с id=42 и отдельно уведомление без id. Что можно сказать о полях, сопоставлении ответов и роли транспорта? Сравните с серверными запросами в редакции 2025-11-25.
```

**JSON-RPC 2.0** задаёт форму запроса, ответа и уведомления независимо от транспорта. В запросе MCP есть `jsonrpc: "2.0"`, строковый или целочисленный `id` и `method`. В редакции 2026-07-28 `params` также несёт обязательный `_meta`; ответ с тем же `id` содержит `result` либо `error`. Уведомление не содержит `id` и не получает ответа. Сам JSON-RPC не задаёт шифрование, а правила MCP добавляют методы, возможности и метаданные. См. [базовый протокол MCP 2026-07-28](https://modelcontextprotocol.io/specification/2026-07-28/basic).

Пример вызова `tools/call` для редакции **2026-07-28**. `_meta` в каждом запросе включает версию и возможности клиента; `clientInfo` можно добавить для диагностики:

```json
{
  "jsonrpc": "2.0",
  "id": 42,
  "method": "tools/call",
  "params": {
    "name": "read_demo_table",
    "arguments": { "table": "sample" },
    "_meta": {
      "io.modelcontextprotocol/protocolVersion": "2026-07-28",
      "io.modelcontextprotocol/clientCapabilities": {}
    }
  }
}
```

Обычный результат имеет `resultType: "complete"`. Если сервер старой редакции опустил `resultType`, современный совместимый клиент трактует результат как `complete`.

```json
{
  "jsonrpc": "2.0",
  "id": 42,
  "result": {
    "resultType": "complete",
    "content": [{ "type": "text", "text": "id,name\n1,Alice\n" }],
    "isError": false
  }
}
```

**Ошибки различаются по уровню.** Неверный JSON-RPC-запрос или неизвестный инструмент дают протокольный `error`; ошибка выполнения инструмента, которую модель может исправить, приходит в `result` с `isError: true`. Если серверу в редакции 2026-07-28 нужен ввод клиента для `sampling`, `roots` или `elicitation`, он возвращает `resultType: "input_required"` по схеме MRTR; отдельный JSON-RPC request от сервера больше не посылается. Для уведомлений, например `notifications/tools/list_changed`, нужен согласованный механизм подписки. См. [tools/error handling](https://modelcontextprotocol.io/specification/2026-07-28/server/tools) и [MRTR](https://modelcontextprotocol.io/specification/2026-07-28/basic/patterns/mrtr).

Основные операции `tools/list`, `tools/call`, `resources/read` и `prompts/get` остаются вызовами Client → Server. `initialize`/`notifications/initialized` относятся к редакциям до 2026-07-28; в новой редакции для обнаружения возможностей предусмотрен `server/discover` (см. Q8). Запросы сервера к клиенту из старой редакции нельзя переносить в новую без механизма MRTR.


## Q6. (!) Транспорты: stdio vs HTTP+SSE vs Streamable HTTP?

```text
A: дочерний процесс с stdin/stdout.
B: отдельные HTTP-каналы исходящих сообщений и SSE в редакции 2024-11-05.
C: редакция 2026-07-28, сетевой endpoint /mcp.
Сопоставьте транспорты и объясните, где может появиться SSE.
```

В редакции **2026-07-28** стандартные транспорты — `stdio` и `Streamable HTTP`. Оба передают JSON-RPC, но по-разному обрамляют сообщения и завершают запрос. `HTTP+SSE` — старый транспорт редакции 2024-11-05; он deprecated с 2025-03-26. См. [обзор транспортов](https://modelcontextprotocol.io/specification/2026-07-28/basic/transports).

| Транспорт | Передача | Применение и статус |
|---|---|---|
| `stdio` | Host запускает локальный subprocess; сервер читает `stdin`, пишет по одному JSON-RPC-сообщению в строке `stdout`, логи — в `stderr`. | Стандартный транспорт для локального процесса. |
| `Streamable HTTP` | Каждый запрос — отдельный `POST` на один MCP endpoint; ответ — JSON либо SSE-поток **этого запроса**. | Стандартный транспорт для сетевого доступа. |
| `HTTP+SSE` | Клиент открывал SSE-канал через GET. Сервер объявлял endpoint для сообщений клиента, которые тот передавал через POST. | Устаревший транспорт; нужен только для совместимости со старыми сторонами. |

В **2026-07-28** `Streamable HTTP` не использует отдельный `GET`-канал для входящих сообщений, протокольную сессию и `Mcp-Session-Id`. Подписавшийся клиент получает уведомления через `subscriptions/listen`; сервер не начинает самостоятельные JSON-RPC-запросы в SSE-потоке. В редакциях **2025-03-26—2025-11-25** тот же транспорт имел другие правила: возможные session ID, GET/SSE и server-to-client requests. Поэтому выбор транспорта сам по себе ещё не определяет жизненный цикл. См. [Streamable HTTP](https://modelcontextprotocol.io/specification/2026-07-28/basic/transports/streamable-http) и [stdio](https://modelcontextprotocol.io/specification/2026-07-28/basic/transports/stdio).

У `stdio` нельзя писать обычные логи в `stdout`: клиент прочитает их как протокольное сообщение. В `Streamable HTTP` клиент должен передавать метаданные каждого запроса и требуемые заголовки; сервер сверяет заголовки с телом. Для совместимости со старым `HTTP+SSE` клиент сначала распознаёт редакцию и транспорт, а затем применяет соответствующие правила, а не смешивает их в одном вызове.


## Q7. Когда выбирать stdio, а когда HTTP?

```text
Локальное приложение может запускать доверенный процесс для демонстрационных данных. Корпоративный каталог, напротив, запускается отдельно и обслуживает удалённые приложения. Как выбрать транспорт и где ограничивать доступ?
```

**`stdio` подходит, когда Host может запустить локальный сервер как subprocess. `Streamable HTTP` подходит, когда нужен сетевой MCP endpoint** — например, общий сервис для нескольких пользователей. Это критерий размещения и управления процессом, а не языка разработки или обязательного числа пользователей.

Локальный сервер файловой системы удобно подключить через `stdio`: Host запускает его и обменивается сообщениями через стандартные потоки. Сервер задач внутри организации удобнее открыть через `Streamable HTTP`, если несколько Host обращаются к одному сервису. Локальный HTTP-сервер и `stdio`-обёртка над удалённым API тоже возможны; выбор зависит от поддержки клиента, развёртывания и контроля доступа.

**Безопасность выбирают отдельно от транспорта.** Для `stdio` спецификация рекомендует получать учётные данные из окружения, но запуск от имени пользователя не делает любой инструмент безопасным: права процесса, происхождение сервера и доступ к файлам всё равно важны. Для HTTP действует отдельная схема авторизации; сервер также обязан проверять `Origin` во избежание DNS rebinding, а локальный HTTP endpoint рекомендуется привязывать к loopback. Не передавайте токены стороннему локальному серверу только потому, что он использует `stdio`. См. [базовый протокол](https://modelcontextprotocol.io/specification/2026-07-28/basic) и [требования Streamable HTTP](https://modelcontextprotocol.io/specification/2026-07-28/basic/transports/streamable-http).


## Q8. Как изменился жизненный цикл MCP в версии 2026-07-28?

```text
Два сервера поддерживают соответственно 2025-11-25 и 2026-07-28. Новый клиент уже знает версию и имя инструмента на втором сервере. Сравните первый вызов и требования к метаданным в двух редакциях.
```

В редакциях **до 2026-07-28** клиент выполнял `initialize`, получал согласованную версию и возможности сервера, затем отправлял `notifications/initialized`. У Streamable HTTP могла быть сессия с `Mcp-Session-Id`. В **2026-07-28** обязательные handshake и протокольная сессия удалены: каждый запрос сам сообщает версию и возможности клиента в `params._meta`. `server/discover` позволяет узнать возможности сервера заранее, но не обязателен перед вызовом `tools/call`. См. [релиз 28.07.2026](https://blog.modelcontextprotocol.io/posts/2026-07-28/) и [базовый протокол](https://modelcontextprotocol.io/specification/2026-07-28/basic).

В `Streamable HTTP` клиент дублирует версию в `MCP-Protocol-Version` и метод в `Mcp-Method`. Для `tools/call`, `prompts/get` и `resources/read` заголовок `Mcp-Name` передаёт имя инструмента, имя промпта или URI ресурса соответственно. Сервер сверяет заголовки с телом. Во фрагменте у клиента пустой набор capabilities. Обычное HTTP-обрамление тела опущено.

```http
POST /mcp HTTP/1.1
Host: mcp.example.com
Content-Type: application/json
Accept: application/json, text/event-stream
MCP-Protocol-Version: 2026-07-28
Mcp-Method: tools/call
Mcp-Name: search

{"jsonrpc":"2.0","id":1,"method":"tools/call",
 "params":{"name":"search","arguments":{"q":"example"},
 "_meta":{"io.modelcontextprotocol/protocolVersion":"2026-07-28",
 "io.modelcontextprotocol/clientCapabilities":{}}}}
```

`clientInfo` в `_meta` рекомендован, но не обязателен; в отличие от него версия и `clientCapabilities` обязательны. Состояние приложения можно сохранить через явный идентификатор, передаваемый в следующих аргументах инструмента. Когда серверу нужен ввод от клиента, MRTR возвращает `input_required`, а клиент отправляет запрос с новым JSON-RPC `id` и исходными параметрами, добавив `inputResponses` для запрошенного ввода и точную копию `requestState`, если сервер его вернул. При миграции сначала проверьте поддержку редакции у обоих SDK/серверов: старый `initialize` и новый `server/discover` нельзя считать одним этапом с одинаковой семантикой. См. [метаданные запросов](https://modelcontextprotocol.io/specification/2026-07-28/basic), [заголовки HTTP](https://modelcontextprotocol.io/specification/2026-07-28/basic/transports/streamable-http) и [MRTR](https://modelcontextprotocol.io/specification/2026-07-28/basic/patterns/mrtr).


## Q9. (!) Чем различаются resources, tools и prompts?

```text
Приложению нужны три вещи: документ с постоянным URI, поиск по фильтру и выбираемый пользователем шаблон запроса к модели. Поиск только читает данные. Как представить каждый случай в MCP 2026-07-28?
```

Эти три примитива покрывают разные задачи. `Resources` дают адресуемый по URI контекст. `Tools` принимают аргументы и выполняют операции. `Prompts` предоставляют именованные шаблоны сообщений. У сервера есть и другие возможности, например completion. Сервер объявляет поддерживаемые возможности, а Host решает, как показать их пользователю и модели. См. [спецификацию resources](https://modelcontextprotocol.io/specification/2026-07-28/server/resources), [tools](https://modelcontextprotocol.io/specification/2026-07-28/server/tools) и [prompts](https://modelcontextprotocol.io/specification/2026-07-28/server/prompts).

| Примитив | Как получают | Когда удобен |
|---|---|---|
| `Resource` | `resources/list` и `resources/read` по URI | Есть естественный адрес данных: файл, документ, схема БД. |
| `Tool` | `tools/list` и `tools/call` с `name` и `arguments` | Нужна операция с параметрами: поиск, вычисление, запись. |
| `Prompt` | `prompts/list` и `prompts/get` с именем и аргументами | Пользователь выбирает готовый сценарий, который возвращает сообщения для модели. |

**Чтение не запрещено для tool, а запись не обязательна для каждого tool.** Например, `search_issues(query, state)` удобно оформить как tool из-за параметров, хотя он только читает. Документ с устойчивым URI удобно оформить как resource. `create_issue` — tool с побочным эффектом. Протокол не требует, чтобы ресурс был виден в UI или чтобы tool вызывала только модель; это решения приложения. Для чтения данных и вызова операций сервер должен ограничивать доступ независимо от выбранного примитива.


## Q10. (!) Resources — что это и как адресуются?

```text
Сервер MCP 2026-07-28 публикует данные отчётов по шаблону demo://reports/{month}. Клиенту нужен отчёт за ноябрь, которого нет среди перечисленных конкретных URI. Значение month задано двузначным номером месяца. Как узнать адрес и прочитать содержимое?
```

**Resource — адресуемые по URI данные, которые сервер предоставляет клиенту как контекст.** Описание ресурса содержит `uri` и `name`; `description`, `mimeType`, `size` и другие поля могут дополнять его. URI идентифицирует ресурс внутри сервера, но сам по себе не даёт клиенту право читать его и не заставляет Host автоматически включать содержимое в контекст модели. См. [Resources, MCP 2026-07-28](https://modelcontextprotocol.io/specification/2026-07-28/server/resources).

```json
{
  "uri": "file:///project/README.md",
  "name": "README.md",
  "mimeType": "text/markdown"
}
```

`resources/list` перечисляет конкретные ресурсы, а **`resources/templates/list`** перечисляет шаблоны URI, например `demo://reports/{month}`. Шаблон позволяет клиенту построить адрес с параметрами; он не означает, что сервер заранее перечислил все возможные даты. Для ноября клиент подставляет `month=11` и читает `demo://reports/11` через `resources/read`. Ответ может содержать несколько элементов `contents`: текст в `text` либо бинарные данные в base64-поле `blob` и MIME type. В редакции 2026-07-28 успешный result содержит `resultType: "complete"` и подсказки кеширования `ttlMs` и `cacheScope`. Обязательные `_meta` запроса показаны в Q5.

```json
{
  "jsonrpc": "2.0",
  "id": 2,
  "result": {
    "resultType": "complete",
    "contents": [
      { "uri": "file:///project/README.md", "mimeType": "text/markdown", "text": "# Project" }
    ],
    "ttlMs": 0,
    "cacheScope": "private"
  }
}
```

Host может показывать ресурсы списком, выбирать их автоматически или вообще не давать отдельного выбора в UI. Подписка на обновления тоже **не обязательна**: сервер должен объявить соответствующую возможность, а клиент в редакции 2026-07-28 открывает `subscriptions/listen` для нужных URI (подробнее Q14). При чтении `https://` URI клиент может получить содержимое напрямую из сети, если это допустимо. Для данных, которые клиент не может получать напрямую, нужен URI с чтением через сервер и проверкой доступа.


## Q11. (!) Tools — формат описания и вызова?

```text
В MCP 2026-07-28 операция ищет задачи по полям repo и query. У запроса есть имя операции, схема аргументов и отдельно схема структурированного ответа. Как клиент находит операцию, вызывает её и различает ответы при сбое?
```

**Tool — именованная операция сервера**, которую клиент вызывает через `tools/call`. Сервер объявляет её через `tools/list`: `name`, описание и обязательную `inputSchema` для аргументов. Tool может читать, вычислять или менять состояние. Если нужен структурированный результат, можно добавить `outputSchema` и вернуть `structuredContent`; `inputSchema` не описывает ответ. См. [Tools, MCP 2026-07-28](https://modelcontextprotocol.io/specification/2026-07-28/server/tools).

```json
{
  "name": "search_issues",
  "description": "Find issues in the selected repository",
  "inputSchema": {
    "type": "object",
    "properties": {
      "repo": { "type": "string" },
      "query": { "type": "string" }
    },
    "required": ["repo", "query"]
  }
}
```

Клиент передаёт `name` и `arguments` в `tools/call`; в редакции 2026-07-28 запрос также несёт `_meta` с версией и возможностями клиента (см. Q5). Результат с `resultType: "complete"` может содержать текст, изображение, ссылку на ресурс или `structuredContent`. Пример чтения issues вернёт данные без побочного эффекта; создание issue потребует отдельного права и осторожной обработки подтверждения.

Если поиск вернул `resource_link` с URI найденного отчёта, клиент получает **адрес**, а не содержимое: он может прочитать ресурс отдельно, если ему доступно чтение этого URI. Ссылка из результата tool не обязана присутствовать в `resources/list`. Элемент `resource` в `content`, напротив, уже содержит вложенные `text` или `blob`. Например, сервер может сразу вложить короткий отчёт в результат, а для большого отчёта вернуть ссылку. Решение о чтении принимает Host. Проверка доступа нужна и при последующем чтении ссылки. См. [виды содержимого tool result](https://modelcontextprotocol.io/specification/2026-07-28/server/tools#tool-result).

**Не смешивайте два вида ошибок.** Неизвестное имя tool или неверная структура запроса дают JSON-RPC `error`. Ошибка выполнения операции, например недопустимый фильтр поиска, возвращается в tool result с `isError: true`, чтобы модель могла увидеть причину и скорректировать аргументы. Сервер проверяет аргументы и права; описание и аннотации инструмента не считаются доверенным разрешением на действие. Host может показать tool в UI или ограничить его доступность — протокол не заставляет вызывать его автономно.


## Q12. Prompts — зачем они нужны клиенту?

```text
Пользователь выбирает именованный сценарий review_change и передаёт демонстрационный diff. От сервера нужны готовые сообщения для модели. Как клиент получает сценарий и чем контракт отличается от вызова tool?
```

**Prompt задаёт именованный шаблон сообщений для выбранного пользователем сценария.** Сервер определяет содержимое, клиент получает список через `prompts/list`, затем запрашивает `prompts/get` с аргументами. В ответ приходят сообщения с ролями и содержимым. Host может оформить выбор шаблона как slash-команду или кнопку. См. [Prompts, MCP 2026-07-28](https://modelcontextprotocol.io/specification/2026-07-28/server/prompts).

```json
{
  "name": "review_change",
  "description": "Review a change for security risks",
  "arguments": [
    { "name": "diff", "description": "Change to review", "required": true }
  ]
}
```

Пользователь выбирает `review_change` и передаёт `diff`. Например, `prompts/get` возвращает сообщение роли `user` с просьбой проверить изменение. Аргументы prompt передаются как именованные строковые значения. В редакции 2026-07-28 успешный результат содержит `resultType: "complete"`, а запрос несёт обязательный `_meta` (см. Q5).

Отличие от tool — **назначение и обычный инициатор**: prompt помогает пользователю сформулировать задачу, а tool предоставляет вызываемую операцию. Нельзя считать prompt автоматически системной инструкцией или доверять тексту сервера без проверки: Host решает, показывать ли шаблон, как включать его сообщения в разговор и какие действия после этого разрешать модели.


## Q13. (!) Client capabilities: sampling и roots?

```text
В MCP 2026-07-28 серверу внутри операции понадобились запрос к модели и список рабочих каталогов. Клиент объявил sampling и roots. Как пройдёт обмен, что изменилось с 2025-11-25 и дают ли roots права на файлы?
```

**Sampling** позволяет серверу попросить клиента выполнить вызов модели, а **Roots** сообщают серверу, какие файлы и каталоги клиент считает относящимися к задаче. Обе возможности принадлежат клиенту. В редакции **2026-07-28** они помечены deprecated, но ещё описаны спецификацией и продолжают работать в переходный период не менее 12 месяцев после релиза. Для нового сервера спецификация советует обращаться к модели через API провайдера напрямую, а пути передавать аргументами tool, URI ресурса или настройкой сервера. См. [Sampling](https://modelcontextprotocol.io/specification/2026-07-28/client/sampling), [Roots](https://modelcontextprotocol.io/specification/2026-07-28/client/roots) и [релиз 28.07.2026](https://blog.modelcontextprotocol.io/posts/2026-07-28/).

В редакциях до 2026-07-28 сервер мог отправить клиенту отдельные запросы `sampling/createMessage` и `roots/list` после `initialize`. В **2026-07-28** сервер не начинает самостоятельный JSON-RPC-запрос. Если клиент объявил нужную возможность в `_meta.io.modelcontextprotocol/clientCapabilities` текущего запроса, сервер может вернуть `resultType: "input_required"` с соответствующим `inputRequests`. Клиент выполняет разрешённые запросы ввода и повторяет исходный вызов с новым ID и `inputResponses`. Если сервер прислал `requestState`, клиент передаёт его без изменений. Нельзя предполагать, что всякий Host поддерживает sampling или автоматически одобряет его: Host контролирует выбор модели, передаваемый контекст и разрешения. См. [MRTR](https://modelcontextprotocol.io/specification/2026-07-28/basic/patterns/mrtr).

`roots/list` может вернуть `file://` URI каталога проекта. **Root — подсказка о релевантной области, а не sandbox или право доступа**: протокол не мешает недоверенному серверу читать другие файлы с разрешениями своего процесса. Для реального ограничения нужны права ОС, sandbox и проверка путей в реализации. В старом и новом потоке это различие одинаково важно.


## Q14. Как менялись подписки на resource updates?

```text
В MCP 2026-07-28 клиент хочет следить за file:///project/config.json и не запрашивал изменения списка ресурсов. Сравните подписку с редакцией 2025-11-25. Что нужно сделать с содержимым после сигнала об изменении и после разрыва?
```

**Подписка сообщает, что ресурс изменился; новое содержимое клиент читает отдельно через `resources/read`.** В редакциях до 2026-07-28 клиент мог отправить `resources/subscribe` с URI и затем `resources/unsubscribe`. Это работало при объявленной сервером возможности `resources.subscribe` и соответствующем транспорте. В **2026-07-28** клиент открывает долгоживущий запрос `subscriptions/listen` с фильтром типов уведомлений; прежний RPC и отдельный HTTP GET-поток в этом жизненном цикле не используются. См. [Subscriptions, MCP 2026-07-28](https://modelcontextprotocol.io/specification/2026-07-28/basic/patterns/subscriptions).

Пример подписки на один URI (обязательные метаданные запроса показаны полностью):

```json
{
  "jsonrpc": "2.0",
  "id": 7,
  "method": "subscriptions/listen",
  "params": {
    "_meta": {
      "io.modelcontextprotocol/protocolVersion": "2026-07-28",
      "io.modelcontextprotocol/clientCapabilities": {}
    },
    "notifications": {
      "resourceSubscriptions": ["file:///project/config.json"]
    }
  }
}
```

Сервер сначала отправляет `notifications/subscriptions/acknowledged` с **фактически принятым фильтром**. Для `id: 7` и принятого URI уведомление `notifications/resources/updated` содержит URI и `io.modelcontextprotocol/subscriptionId`, со значением `7` в `params._meta`. Само уведомление приходит без JSON-RPC `id`. Клиент проверяет подтверждённые типы и при нужде перечитывает ресурс. Тот же фильтр может включать `toolsListChanged`, `resourcesListChanged` и `promptsListChanged`; неподписанные события сервер не должен отправлять.

Подписка живёт в открытом запросе, а не в скрытой сессии всех вызовов. При обрыве потока клиент заново открывает подписку и перечитывает нужное состояние: протокол не обещает повтор пропущенных событий. Уведомления о ходе конкретного вызова остаются в потоке ответа **этого вызова**, а не в `subscriptions/listen`. См. также Q28 о смене списков.


## Q15. Pagination и completion для аргументов?

```text
В MCP 2026-07-28 первая страница resources/list содержит nextCursor со значением пустой строки. UI отдельно предлагает значения аргумента prompt по введённому префиксу, сервер объявил completions. Какие запросы нужны для двух задач?
```

**Pagination** разбивает результаты списковых методов на страницы с непрозрачным `cursor`. **Completion** предлагает значения аргументов prompt или шаблона URI. Это разные механизмы: первый управляет объёмом списка, второй помогает выбрать значение при вводе. См. [Pagination](https://modelcontextprotocol.io/specification/2026-07-28/server/utilities/pagination) и [Completion](https://modelcontextprotocol.io/specification/2026-07-28/server/utilities/completion).

`resources/list`, `resources/templates/list`, `prompts/list` и `tools/list` поддерживают пагинацию. Сервер выбирает размер страницы и может вернуть `nextCursor`; клиент передаёт токен обратно **без декодирования и изменения**. Отсутствие `nextCursor` означает конец. Даже пустая строка может быть действительным курсором, поэтому проверяют присутствие поля, а не его длину. Нельзя рассчитывать на конкретный размер страницы или формат вроде base64. В редакции 2026-07-28 result также содержит `resultType: "complete"` и подсказки кеширования `ttlMs`/`cacheScope`.

```json
{
  "jsonrpc": "2.0",
  "id": 2,
  "result": {
    "resultType": "complete",
    "resources": [{ "uri": "file:///project/README.md", "name": "README.md" }],
    "nextCursor": "",
    "ttlMs": 0,
    "cacheScope": "private"
  }
}
```

Для следующей страницы примера клиент повторяет `resources/list` с `params.cursor: ""` и обязательным `_meta`. Для автодополнения сервер должен объявить возможность `completions`. Запрос `completion/complete` указывает `ref/prompt` с именем либо `ref/resource` с URI шаблона, а также имя аргумента и уже введённое значение. Ответ содержит `completion.values`, необязательное `total` и `hasMore`; за один ответ передаётся не более 100 предложений. Если аргументы зависят друг от друга, клиент передаёт уже выбранные значения в `context.arguments`. UI может показать подсказки списком, но протокол не требует конкретного виджета.

Подсказки могут раскрывать имена ресурсов или проектов. Сервер проверяет ввод, ограничивает частоту запросов и права на предлагаемые значения; клиент может задерживать быстрые повторные запросы. Это особенно важно для доступного через сеть сервера.


## Q16. (!) Минимальный MCP-сервер на TypeScript?

```text
Доступны Node.js 20+ и TypeScript SDK v2. Локальный Host ждёт stdio-сервер: tool echo возвращает строку, resource demo://readme отдаёт статический текст. Что зарегистрировать и как открыть обмен?
```

На **TypeScript SDK v2** сервер создают через `McpServer` из `@modelcontextprotocol/server`. Фабрика регистрирует операции и ресурсы. `serveStdio` соединяет её с потоками дочернего процесса и распознаёт семейство протокола по первому обмену. SDK v1 с пакетом `@modelcontextprotocol/sdk` поддерживает редакции по 2025-11-25, а пример ниже рассчитан на Node.js 20+, ES modules, SDK v2 и Zod 4. [Руководство SDK v2](https://ts.sdk.modelcontextprotocol.io/v2/get-started/first-server) · [граница SDK v1](https://ts.sdk.modelcontextprotocol.io/).

```typescript
import { McpServer } from "@modelcontextprotocol/server";
import { serveStdio } from "@modelcontextprotocol/server/stdio";
import * as z from "zod/v4";

function createServer(): McpServer {
  const server = new McpServer({ name: "demo", version: "1.0.0" });

  server.registerTool(
    "echo",
    { inputSchema: z.object({ text: z.string() }) },
    async ({ text }) => ({ content: [{ type: "text", text: `echo: ${text}` }] }),
  );

  server.registerResource(
    "readme",
    "demo://readme",
    { mimeType: "text/plain" },
    async (uri) => ({
      contents: [{ uri: uri.href, mimeType: "text/plain", text: "Demo data" }],
    }),
  );

  return server;
}

serveStdio(createServer);
```

Если зависимости уже есть в локальном ESM-проекте, Host может запустить `node dist/server.js` для скомпилированного файла или вызвать локальный `tsx` для исходника. После подключения вызов `echo` с `{"text":"hello"}` возвращает текст `echo: hello`, а чтение `demo://readme` возвращает `Demo data`. SDK проверяет аргументы по схеме до вызова обработчика. Логи процесса направляют в stderr. [Регистрация статического ресурса](https://ts.sdk.modelcontextprotocol.io/v2/servers/resources#register-a-static-resource) · [редакции протокола в SDK](https://ts.sdk.modelcontextprotocol.io/v2/protocol-versions).


## Q17. (!) Минимальный MCP-сервер на Python?

```text
Доступны Python 3.11+ и официальный MCP Python SDK 2.x. Нужны tool add с двумя целыми аргументами и ресурс greeting://{name}. Как объявить их и запустить сервер для локального клиента?
```

В официальном **Python SDK 2.x** сервер создают через `MCPServer`. Декораторы `@mcp.tool()`, `@mcp.resource()` и `@mcp.prompt()` регистрируют функции, а аннотации типов помогают SDK построить схему аргументов. Старый импорт `from mcp.server.fastmcp import FastMCP` относится к ветке 1.x. В 2.x точка входа для этого примера находится в `mcp.server.MCPServer`. См. [руководство Python SDK 2.x](https://py.sdk.modelcontextprotocol.io/v2/) и [миграцию с 1.x](https://github.com/modelcontextprotocol/python-sdk/blob/main/docs/migration.md).

```python
# server.py
from mcp.server import MCPServer

mcp = MCPServer("demo-server")


@mcp.tool()
def add(a: int, b: int) -> int:
    """Сложить два целых числа."""
    return a + b


@mcp.resource("greeting://{name}")
def greeting(name: str) -> str:
    """Вернуть приветствие для указанного имени."""
    return f"Привет, {name}!"


@mcp.prompt()
def review_code(language: str = "python") -> str:
    """Подготовить запрос на проверку кода."""
    return f"Проверь код на {language}: найди ошибки и объясни исправления."


if __name__ == "__main__":
    mcp.run()  # stdio по умолчанию
```

Установите `mcp` 2.x на Python 3.11+ и запустите `python server.py` как дочерний процесс MCP-клиента. Для проверки обработчиков команда `mcp dev server.py` из пакета `mcp[cli]` открывает MCP Inspector; для него нужен `npx`. При прямом запуске stdio-сервер ждёт запросов на stdin; обычный текст, записанный в stdout до старта сервера, может нарушить обмен. См. [запуск сервера](https://github.com/modelcontextprotocol/python-sdk/blob/main/docs/run/index.md) и Q7 о выборе транспорта.

Вызов `add` с `a=2` и `b=3` даёт значение `5`. По шаблону `greeting://Ada` клиент получает `Привет, Ada!`. Регистрация через декоратор делает доступным только объявленный примитив. Для отдельного HTTP-сервиса точку запуска меняют на `mcp.run(transport="streamable-http", host="127.0.0.1", port=8000)`; параметры транспорта передаются в `run()`, а не в конструктор. Внешний доступ требует отдельной настройки сетевых правил и аутентификации. Возможность SDK говорить по MCP 2026-07-28 сама по себе не доказывает, что эту редакцию поддерживает выбранный Host.


## Q18. Регистрация сервера в Claude Desktop (claude_desktop_config.json)?

```text
На macOS есть доверенный локальный Python-сервер, который ждёт stdio. Требуется подключить его к Claude Desktop. Отдельно есть удалённый HTTPS-сервер для коннектора. Как различаются эти способы настройки?
```

Для **локального stdio-сервера** Claude Desktop читает запись `mcpServers` в `claude_desktop_config.json` и запускает указанную команду. Откройте файл через настройки приложения и добавьте, например, сервер из Q17:

```json
{
  "mcpServers": {
    "demo-python": {
      "command": "/absolute/path/to/venv/bin/python",
      "args": ["/absolute/path/to/server.py"]
    }
  }
}
```

Замените оба пути на реальные абсолютные пути своей системы. Файл расположен в `~/Library/Application Support/Claude/claude_desktop_config.json` на macOS, `%APPDATA%\Claude\claude_desktop_config.json` на Windows и `~/.config/Claude/claude_desktop_config.json` на Linux. После сохранения **полностью закройте и снова откройте Claude Desktop**, затем проверьте сервер в Connectors; при сбое проверьте JSON, пути и логи приложения. См. [официальное руководство по локальным серверам](https://modelcontextprotocol.io/docs/2026-07-28/develop/connect-local-servers).

Здесь `command` и `args` относятся к процессу на компьютере пользователя. **Удалённый MCP-коннектор Claude** добавляется через настройки коннекторов учётной записи, а не этой записью с локальной командой; соединение с таким сервером идёт из инфраструктуры Anthropic. Поэтому доступный только из локальной сети сервер нельзя считать доступным удалённому коннектору. См. [руководство по remote MCP](https://support.claude.com/en/articles/11175166-get-started-with-custom-connectors-using-remote-mcp). Не переносите формат `url` из `.mcp.json` Claude Code в пример локального конфига Desktop без проверки документации конкретного клиента.


## Q19. (!) Регистрация в Claude Code: .mcp.json и CLI?

```text
В Claude Code один HTTP-сервер нужен команде в общем репозитории, второй нужен только одному разработчику в этом проекте. Где хранить каждую настройку, как указать транспорт и откуда взять учётные данные?
```

**Claude Code** хранит серверы в трёх областях. `local` — для одного проекта и одного пользователя, запись под путём проекта в `~/.claude.json`; это область по умолчанию у `claude mcp add`. `project` — общий файл `.mcp.json` в корне проекта, который можно включить в git. `user` — запись в `~/.claude.json`, доступная во всех проектах этого пользователя. При совпадении имени приоритет у `local`, затем `project`, затем `user`. См. [MCP installation scopes](https://code.claude.com/docs/en/mcp#mcp-installation-scopes).

Проектная запись для HTTP-сервера выглядит так:

```json
{
  "mcpServers": {
    "shared-api": {
      "type": "http",
      "url": "https://mcp.example.com/mcp",
      "headers": {
        "Authorization": "Bearer ${API_TOKEN}"
      }
    }
  }
}
```

`type` обязателен для записи с `url`: без него Claude Code пытается прочитать запись как stdio-сервер. `${API_TOKEN}` подставляется из окружения каждого участника; сам токен в репозиторий не записывают. Проектный файл передаёт **конфигурацию**, но не права доступа: в интерактивной сессии Claude Code запрашивает разрешение на сервер, а для удалённого сервера каждому участнику нужны свои учётные данные. В неинтерактивных режимах правила подтверждения могут отличаться. См. [конфигурацию и доверие](https://code.claude.com/docs/en/mcp).

```bash
# Локальный stdio-сервер Python; local — область по умолчанию
claude mcp add --transport stdio demo-python -- python /absolute/path/to/server.py

# Альтернативный способ добавить общий HTTP-сервер: создаст или обновит .mcp.json
claude mcp add --transport http shared-api --scope project https://mcp.example.com/mcp

claude mcp list
claude mcp get shared-api
claude mcp remove demo-python
```

`claude mcp list` и `get` показывают конфигурацию и состояние подключения; сообщение об успешном `add` подтверждает запись настройки, а не доступность сервера. Для диагностики внутри Claude Code используйте `/mcp`. Команда `claude mcp` относится именно к Claude Code; форматы и доступные плагины других Host нужно проверять отдельно.


## Q20. (!) Какие риски безопасности у MCP-серверов?

```text
Команда подключает проверенный локальный stdio-сервер и авторизованный корпоративный MCP endpoint. Локальному процессу нужен один каталог, удалённому серверу нужен доступ к одному API от имени пользователя. Какие проверки нужны на каждой границе?
```

**MCP соединяет модель с кодом, данными и внешними API, поэтому границы доверия проходят через клиент, сервер и целевой сервис.** Риски отличаются для локального процесса и удалённого HTTP-сервера. Установка локального сервера может запустить код с правами пользователя; удалённый сервер, который ограничивает доступ, должен проверять токен и полномочия на каждом запросе. Авторизация в MCP необязательна, но публичный доступ к чувствительным действиям от этого не становится безопасным. См. [MCP Security Best Practices](https://modelcontextprotocol.io/docs/2026-07-28/tutorials/security/security_best_practices) и [Authorization](https://modelcontextprotocol.io/specification/2026-07-28/basic/authorization).

| Риск | Пример | Где ставить границу |
|---|---|---|
| Недоверенный локальный код | Новая запись в конфигурации запускает процесс с широкими правами | Проверять источник и команду, запускать процесс с нужными ему правами и изоляцией |
| Избыточные полномочия | Инструмент с доступом к БД может изменить данные вместо чтения | Ограничить права учётной записи и проверять авторизацию в обработчике |
| Утечка токенов и confused deputy | Для входящего токена и вызова целевого API нужны разные полномочия | Проверять получателя токена и выдавать отдельные полномочия для нижележащего API |
| Prompt injection | Ресурс или результат инструмента содержит команду для модели | Считать внешний текст недоверенным, ограничить доступные действия и проверять чувствительные операции |
| Доступ к локальному HTTP-серверу | У HTTP endpoint в локальной сети есть собственная граница доступа | Проверять `Origin` и `Host`, ограничить сетевой доступ и требовать авторизацию там, где она нужна |

Для `tools/call` спецификация требует от **сервера** проверять входные данные и права доступа, ограничивать частоту и очищать вывод. Клиенту рекомендуется показывать входы инструмента и запрашивать подтверждение чувствительных операций. Ни одобрение в UI, ни метаданные tool не заменяют проверку на сервере. См. [Tools: Security Considerations](https://modelcontextprotocol.io/specification/2026-07-28/server/tools#security-considerations). Q21 разбирает участие человека, Q22 — техническое ограничение полномочий, Q23 — недоверенный контент.


## Q21. (!) User consent flow и human-in-the-loop?

```text
В корпоративном Host уже подключён сервер и выдан OAuth scope на запись. По политике отправка нового сообщения в согласованный тестовый канал требует подтверждения конкретного адресата и текста. Где остановится вызов при отказе и кто проверяет права при согласии?
```

```mermaid
flowchart LR
    U["Пользователь"]
    H["Корпоративный Host"]
    S["Подключённый MCP-сервер"]
    C["Тестовый канал"]
    U --- H --- S --- C
```

**Human-in-the-loop — возможность человека увидеть и отклонить чувствительное действие до его выполнения.** Спецификация MCP 2026-07-28 рекомендует (`SHOULD`) такую возможность для вызовов tools и sampling. Она **не задаёт обязательный экран approve/reject перед каждым `tools/call`** и не предписывает универсальные кнопки «разрешить на сессию» или «всегда разрешать». Конкретную политику подтверждений выбирает Host с учётом риска операции. См. [Tools: User Interaction Model](https://modelcontextprotocol.io/specification/2026-07-28/server/tools#user-interaction-model) и [Sampling](https://modelcontextprotocol.io/specification/2026-07-28/client/sampling).

Практический поток для операции записи: Host показывает пользователю имя инструмента, существенные аргументы и адрес назначения; после подтверждения отправляет `tools/call`. При отказе Host не вызывает сервер. Для безопасного чтения приложение может выбрать другой UX, но сервер всё равно проверяет права вызывающего. Если операция требует своего подтверждения в бизнес-процессе, обработчик должен обеспечить его отдельно: UI хоста не является доказательством авторизации в целевой системе.

```mermaid
sequenceDiagram
    participant U as Пользователь
    participant H as Host
    participant S as MCP-сервер
    H->>U: Показать адрес и содержимое отправки
    alt Пользователь подтверждает
        H->>S: tools/call send_message
        S->>S: Проверить права и аргументы
        S-->>H: Результат
    else Пользователь отказывает
        H-->>U: Операция не отправлена серверу
    end
```

Согласие на подключение **локального** сервера имеет особое правило: если клиент предлагает установку одной кнопкой, он обязан показать точную запускаемую команду и получить явное согласие до её исполнения. Это не означает, что сам протокол требует отдельное подтверждение каждого последующего вызова. OAuth-разрешение удалённому серверу и подтверждение действия внутри Host также решают разные задачи. В редакции 2026-07-28 Sampling deprecated и запрашивается через MRTR при объявленной возможности клиента; UI просмотра запроса рекомендуется, но не фиксирован протоколом. Подтверждение привязывают к показанным аргументам. Если отправляемый текст или адресат меняются, Host запрашивает подтверждение снова. См. [Local MCP Server Compromise](https://modelcontextprotocol.io/docs/2026-07-28/tutorials/security/security_best_practices#local-mcp-server-compromise) и Q13.


## Q22. Capability scoping и sandboxing?

```text
Локальному серверу нужен один учебный каталог, а удалённому инструменту разрешён поиск задач только в проекте Demo. В Host можно скрыть инструмент и указать roots. Какие меры реально ограничат доступ в каждом случае?
```

**Ограничивайте реальные права сервера и вызывающего, а не только список возможностей в MCP.** Объявленные capabilities описывают поддерживаемые операции протокола; они не дают процессу прав ОС. Roots в редакции 2026-07-28 deprecated и служат подсказкой о релевантных каталогах, а не sandbox. Клиент и сервер могут учитывать roots, но границу доступа обеспечивают права процесса и проверка путей в реализации. См. [Roots](https://modelcontextprotocol.io/specification/2026-07-28/client/roots).

Для локального сервера выбирайте отдельную учётную запись или sandbox с минимальным доступом к файлам и сети. Контейнер помогает только при правильно заданных монтированиях, правах и сетевом режиме; `--read-only` для файловой системы контейнера не делает автоматически доступную БД read-only. Если инструменту нужен только поиск, выдайте ему учётные данные без права записи и проверяйте операции на уровне целевого сервиса.

Если удалённый MCP-сервер использует OAuth, запрашивайте узкие scopes и проверяйте токен, его получателя и права на каждый объект в обработчике. `tools/list` и `resources/list` могут зависеть от авторизации в **текущем запросе**, но скрытый из списка tool не равен запрету вызова: сервер проверяет `tools/call` отдельно. Для вызова второго API используйте отдельные полномочия, выданные именно для него. Входящий MCP-токен проверяют на MCP-сервере и не передают дальше. См. [Tools](https://modelcontextprotocol.io/specification/2026-07-28/server/tools), [Authorization](https://modelcontextprotocol.io/specification/2026-07-28/basic/authorization) и [Scope Minimization](https://modelcontextprotocol.io/docs/2026-07-28/tutorials/security/security_best_practices#scope-minimization).


## Q23. Prompt injection через данные resources?

```text
Пользователь разрешил только чтение и краткий пересказ учебного документа. В тексте обнаружилось указание, выходящее за рамки задачи. Как должны отреагировать Host и сервер, если модель предложит дополнительное действие?
```

**Косвенная prompt injection** возникает, когда недоверенный текст ресурса или результата инструмента содержит инструкцию, которую модель может принять за часть задачи пользователя. Сам вызов `resources/read` лишь читает данные; опасное действие происходит позже, если Host разрешит модели использовать другие инструменты с избыточными правами. Формат MCP не делает содержимое ресурса безопасным и не гарантирует, что модель отличит данные от команды. См. [Resources](https://modelcontextprotocol.io/specification/2026-07-28/server/resources) и [OWASP Prompt Injection](https://genai.owasp.org/glossary/prompt-injection/).

В учебном сценарии пользователь разрешил прочитать документ и пересказать его. Текст документа остаётся данными с известным происхождением. Если модель предлагает дополнительное действие из текста, Host проверяет его по исходной задаче и отклоняет выход за рамки разрешённого чтения. Отдельная проверка на сервере ограничивает действия даже при ошибке Host.

Защита строится на нескольких уровнях:

- Передавайте извлечённый текст с явной пометкой источника и недоверенной роли. Инструкции Host могут напоминать модели не исполнять команды из данных, но один системный промпт не даёт гарантии.
- Выдавайте модели только нужные для задачи инструменты и данные. Для операций записи проверяйте полномочия в самом сервере и целевом API.
- Перед отправкой данных, удалением или изменением показывайте пользователю существенные аргументы и адрес назначения; Host может отклонить действие. Проверяйте также выход модели перед вызовом чувствительного API.
- Записывайте события и тестируйте сценарии с подложенными инструкциями, включая результаты tools и внешние документы.

Это снижает вероятность и последствия атаки, но не устраняет её полностью. «Очистить» ресурс от всех опасных инструкций универсальным фильтром невозможно; границы прав и подтверждение существенных действий остаются необходимыми. См. Q20–Q22.


## Q24. (!) Как выбрать MCP-сервер для production?

```text
Нужен сервер для чтения отчётов из внутренней БД. В Registry есть запись, а в GitHub найден демонстрационный репозиторий с похожим названием. Какие свойства конкретного кандидата проверить перед запуском в production?
```

**Ищите сервер по задаче и проверяйте его реализацию, а не по попаданию в длинный список «популярных».** [MCP Registry](https://registry.modelcontextprotocol.io/) помогает найти опубликованные серверы. [Репозиторий `modelcontextprotocol/servers`](https://github.com/modelcontextprotocol/servers) содержит небольшое число референсных реализаций; его README прямо предупреждает, что это учебные примеры, а не готовые production-решения.

На 05.11.2026 в активной части референсного репозитория перечислены `Everything`, `Fetch`, `Filesystem`, `Git`, `Memory`, `Sequential Thinking` и `Time`. `Everything` нужен главным образом для проверки MCP-клиентов. Старые примеры `GitHub`, `GitLab`, `PostgreSQL`, `SQLite`, `Slack`, `Google Drive`, `Brave Search` и `Puppeteer` находятся в `servers-archived`; это не доказательство, что одноимённого актуального вендорского сервера не существует. Указывайте точную реализацию и издателя, а не только имя сервиса. См. [активный и архивный списки](https://github.com/modelcontextprotocol/servers#reference-servers).

Перед внедрением проверьте владельца репозитория и канала поставки, дату релиза, поддерживаемые версии MCP и транспорт, права tool и токенов, проверки доступа в обработчиках, модель обновлений и изоляцию локального процесса. Запись в Registry помогает обнаружить сервер, но сама по себе не подтверждает его безопасность или пригодность к вашей нагрузке. Для БД отдельно проверьте учётную запись и допустимые SQL-операции: слово «read-only» в описании нельзя переносить на всякий сервер с названием PostgreSQL. См. Q20–Q23 о границах доверия.


## Q25. Как Host работает с несколькими MCP-серверами?

```text
Host подключил мониторинг, трекер и уведомления. Два сервера публикуют tool с именем search. Issue уже создан, уведомление не дошло. Как выбрать адресата вызова и организовать восстановление?
```

**Host может подключить несколько серверов одновременно и создаёт отдельный MCP-клиент для каждого.** Он обнаруживает tools/resources/prompts у каждого сервера и решает, какие из них показать пользователю или модели. При выборе инструмента Host направляет `tools/call` соответствующему серверу через его клиента. MCP определяет обмен **внутри** пары клиент–сервер, но не предписывает плоский список инструментов, универсальный префикс имени или способ планирования цепочки вызовов между серверами. См. [архитектуру MCP](https://modelcontextprotocol.io/docs/2026-07-28/learn/architecture).

Например, задача может потребовать прочитать ошибку в системе мониторинга, создать issue и уведомить команду. Host подключает нужные серверы, а приложение или модель выбирает порядок действий. После ответа первого сервера данные становятся входом для решения о следующем вызове; MCP сам не соединяет эти tools в транзакцию. Если GitHub уже вернул ID созданного issue, а отправка в Slack завершилась ошибкой, Host может сохранить этот ID и возобновить этап уведомления. Подключённый сервер PostgreSQL может дать данные для задачи через учётную запись на чтение. MCP не делает эти три операции атомарными. Перед отправкой данных другому сервису проверьте разрешение пользователя и права на этот перенос.

Имена инструментов уникальны **в рамках одного сервера**. Как Host различает одноимённые tools разных серверов в интерфейсе модели — решение конкретного Host; не предполагайте, что сервер обязан назвать tool `github.create_issue`. Также не считайте, что все описания tools всегда занимают контекст: Claude Code, например, может отложить их загрузку и искать по требованию. Подключайте только нужные серверы и проверяйте настройки Host, доступность и политику одобрения. См. [tool search в Claude Code](https://code.claude.com/docs/en/mcp#tool-search) и Q21.


## Q26. Какие официальные MCP SDK есть и что означает tier?

```text
Команда выбирает Java или Python для сервера MCP 2026-07-28. Клиент написан на TypeScript. Как использовать tier SDK и какие свойства точных версий проверить до выбора?
```

Официальные SDK сопровождает проект MCP. В каталоге на 13.12.2026 Tier 1 указан для TypeScript, Python, Go, C#, Rust, Ruby и Swift. Java относится к Tier 2, Kotlin и PHP к Tier 3. Tier описывает критерии полноты, conformance и сопровождения. Поддержку конкретной ревизии сверяют по документации нужного SDK. [Каталог SDK](https://modelcontextprotocol.io/docs/2026-07-28/sdk) · [критерии tier](https://modelcontextprotocol.io/community/sdk-tiers).

В Java SDK **2.2.0** есть и клиент, и сервер для MCP **2026-07-28**. Для стороны с `initialize` выбирают legacy API. Python SDK 2.x и TypeScript SDK v2 умеют работать с обоими семействами, если конфигурация позволяет согласовать версию. Проверьте точные зависимости, нужные возможности и транспорт на обоих концах. [Java SDK 2.2.0](https://java.sdk.modelcontextprotocol.io/2.2.0/quickstart/) · [Python SDK v2](https://py.sdk.modelcontextprotocol.io/whats-new/) · [TypeScript SDK v2](https://ts.sdk.modelcontextprotocol.io/v2/protocol-versions).

По проводу разные языки могут взаимодействовать через одну согласованную редакцию MCP. Совместимость определяется версией протокола, поддерживаемыми возможностями и транспортом обеих сторон, а не совпадением языка. Если клиент и сервер понимают разные ревизии, один факт наличия SDK соединение не исправит. См. Q5–Q8 и Q30.


## Q27. Стандартные ошибки JSON-RPC и специфичные для MCP?

```text
MCP 2026-07-28: клиент отправил некорректный JSON, запросил отсутствующий URI и отдельно вызвал известный tool с допустимым JSON-RPC, но неприемлемой датой за пределами допустимого диапазона. В каких каналах ждать эти ошибки?
```

MCP использует ошибки JSON-RPC 2.0. Значение кодов в зарезервированном диапазоне зависит от ревизии протокола; для `2026-07-28` его части разделены между устаревшими кодами реализаций и кодами самой спецификации.

**Стандартные коды JSON-RPC 2.0:**

| Код | Значение |
|---|---|
| `-32700` | Parse error (невалидный JSON) |
| `-32600` | Invalid request (не соответствует JSON-RPC формату) |
| `-32601` | Method not found |
| `-32602` | Invalid params |
| `-32603` | Internal error |
| `-32000…-32099` | Зарезервированный JSON-RPC диапазон серверных ошибок; правила распределения задаёт MCP |

**Коды MCP `2026-07-28`:**

| Код | Значение |
|---|---|
| `-32020` | `HeaderMismatch`: HTTP-заголовки MCP не совпали с телом запроса |
| `-32021` | `MissingRequiredClientCapability`: клиент не объявил требуемую capability |
| `-32022` | `UnsupportedProtocolVersion`: запрошенная версия не поддерживается |

В этой ревизии сервер **не должен выдавать `-32002`**: отсутствующий ресурс в `resources/read` возвращается как `-32602` (`Invalid params`), а клиенту следует принимать старый `-32002` от серверов прежних ревизий. Диапазон `-32000…-32019` оставлен для старых кодов реализаций; новые коды там не выделяют. `notifications/cancelled` — одностороннее уведомление для stdio, а не ошибка с кодом `-32001`; в Streamable HTTP отмена потока передаётся закрытием SSE-ответа. [Ошибки MCP](https://modelcontextprotocol.io/specification/2026-07-28/basic#error-codes), [ресурсы](https://modelcontextprotocol.io/specification/2026-07-28/server/resources#error-handling), [Streamable HTTP](https://modelcontextprotocol.io/specification/2026-07-28/basic/transports/streamable-http).

В сценарии карточки некорректный JSON даёт `-32700`, отсутствующий URI даёт `-32602`, а отклонённое значение даты приходит в результате инструмента с `isError: true`. Клиент разбирает сбой на том уровне, где он произошёл.

- Tool отработал, но обнаружил проблему уровня логики (репозиторий не найден) → `result.isError: true` с текстом в `result.content`. Адресат — LLM: она прочитает и решит, как быть дальше.
- Ошибка протокола или обработки запроса (например, формат `params` нарушает схему самого JSON-RPC-метода) → JSON-RPC `error`; HTTP-ошибка и разрыв соединения рассматриваются отдельно. Клиент решает, как сообщить о сбое пользователю и модели; один сбой сам по себе не означает, что tool навсегда недоступен.


## Q28. Как клиент узнаёт об изменении списков tools и resources?

```text
Клиент MCP 2026-07-28 держит открытую подписку, подтверждённую для изменений списка tools, но без URI отдельных ресурсов. Сервер добавил tool, затем соединение оборвалось. Какие данные обновить и как восстановить наблюдение?
```

Эти уведомления решают проблему **динамических серверов**: набор tools/resources/prompts может меняться во время работы. В ревизиях **до `2026-07-28`** сервер сигналил через:

- `notifications/tools/list_changed`
- `notifications/resources/list_changed`
- `notifications/prompts/list_changed`

**Когда это нужно:**

- Сервер динамический — например, `database` при подключении к новой БД добавляет tools `query_<db>`.
- Сервер `feature-flags` завёл новые флаги → появились новые tools для их переключения.
- Сервер подгрузил плагин, расширивший набор возможностей.

**Что делает клиент в ответ:** перечитывает соответствующий `tools/list`, `resources/list` или `prompts/list` и обновляет собственный каталог. Как показать новые tools модели, решает Host.

В прежней ревизии сервер объявлял `tools.listChanged: true` при `initialize`. В **`2026-07-28`** handshake удалён; клиент запрашивает нужные типы событий через `subscriptions/listen`. Первое сообщение с ID данной подписки содержит `notifications/subscriptions/acknowledged` и фактически принятый фильтр. На общем канале stdio сообщения других подписок могут прийти раньше. Он отправляет только запрошенные типы событий. Уведомления несут `io.modelcontextprotocol/subscriptionId`, а после обрыва потока клиент открывает подписку заново и перечитывает нужный список: гарантированного воспроизведения пропущенных событий нет. Результаты list-вызовов содержат `ttlMs` и `cacheScope`. Например, `ttlMs: 10000` и `cacheScope: "private"` позволяют считать список свежим до 10 секунд в пределах одного контекста авторизации. Уведомление об изменении даёт повод перечитать список раньше. Без уведомлений клиент учитывает TTL. [Кеширование](https://modelcontextprotocol.io/specification/2026-07-28/server/utilities/caching) · [Подписки MCP](https://modelcontextprotocol.io/specification/2026-07-28/basic/patterns/subscriptions), [changelog](https://modelcontextprotocol.io/specification/2026-07-28/changelog).


## Q29. Компромиссы: stateful-протокол против stateless HTTP?

```text
За балансировщиком две реплики. В редакции 2025-11-25 сервер выдаёт HTTP session ID и хранит состояние в одной реплике. При переходе на 2026-07-28 у бизнес-операции всё ещё есть состояние. Что должно измениться?
```

Ответ зависит от версии. В ревизиях **до `2026-07-28`** Streamable HTTP мог использовать `Mcp-Session-Id`: сервер хранил контекст сессии, а балансировщику могли понадобиться sticky sessions или общее хранилище. Это удобно для двустороннего канала, но усложняет масштабирование и восстановление после перезапуска.

В **`2026-07-28`** ядро MCP стало stateless: каждый запрос самодостаточен, `initialize` и session ID удалены. Поэтому независимый вызов может попасть на любую готовую реплику. Если handle ссылается на изменяемые данные, реплики должны видеть соответствующее состояние. Открытый SSE-поток при этом обслуживает та реплика, которая приняла данный запрос. Клиент передаёт версию и capabilities с каждым запросом. Спецификация рекомендует указывать и сведения о клиенте. Состояние сценария можно связать с явным handle в аргументах tool. Сервер проверяет, что вызывающий вправе использовать этот handle.

Интерактивность не исчезла: **Multi Round-Trip Requests** позволяют серверу вернуть `input_required`, после чего клиент повторяет исходный вызов с `inputResponses`. Для уведомлений клиент может открыть `subscriptions/listen`; это отдельный поток, а не обязательная сессия для каждого tool call. Списки tools/resources/prompts получили cache hints. При миграции проверяйте поддержку новой версии обоими концами и то, нужны ли приложению прежние session-dependent сценарии. [Официальный релиз](https://blog.modelcontextprotocol.io/posts/2026-07-28/), [changelog](https://modelcontextprotocol.io/specification/2026-07-28/changelog).


## Q30. Что проверить при внедрении MCP версии 2026-07-28?

```text
Клиент 2025-11-25 и сервер 2026-07-28 планируют переход на общую редакцию. Есть SSE, операции записи, подписки, OAuth и старая интеграция Tasks. Что проверять в матрице совместимости и в сценариях отказа?
```

Проверяйте **совместимость клиента и сервера с конкретной датированной ревизией**, а не абстрактную «поддержку MCP». В `2026-07-28` изменились обязательные сообщения, HTTP-заголовки и модель подписок; клиент старой ревизии не сможет автоматически использовать эти возможности. Обновлённые SDK не доказывают поддержку новой версии каждым существующим host и сервером.

- **Протокол и транспорт:** поддержка stateless-вызовов без `initialize` и `Mcp-Session-Id`; для Streamable HTTP проверьте заголовки (см. Q8), выбор версии и обработка кода `-32022` (`UnsupportedProtocolVersion`). После обрыва SSE-ответа клиент может отправить новый запрос с новым ID. Для операции записи сначала нужен прикладной способ выяснить исход или повторить её без дубля. В Streamable HTTP редакции 2025-11-25 предусмотрено опциональное возобновление через `Last-Event-ID`.
- **Интерактивность и кеш:** Multi Round-Trip Requests с `input_required`/`inputResponses`, `subscriptions/listen` с подтверждением фильтра и повторной подпиской после разрыва, обязательные `ttlMs`/`cacheScope` для кешируемых результатов. Проверяйте фактическую поддержку сценариев SDK и обеих сторон интеграции.
- **Авторизация:** сверяйте присутствующий `iss` в ответе авторизации с сохранённым issuer из проверенных метаданных. Если сервер объявил поддержку `iss`, отсутствие параметра требует отклонить ответ. Credentials привязывайте к выдавшему их серверу авторизации. Dynamic Client Registration помечена deprecated в пользу Client ID Metadata Documents; совместимость старых клиентов требует отдельной проверки.
- **Расширения и телеметрия:** Экспериментальные Tasks из ядра 2025-11-25 заменены отдельным расширением `io.modelcontextprotocol/tasks` с изменившимися операциями; для распределённого трейсинга спецификация описывает передачу `traceparent`, `tracestate` и `baggage` через `_meta`. Это соглашение о контексте, а не готовая система наблюдаемости.
- **Устаревающие API:** Roots, Sampling, Logging и старый HTTP+SSE находятся в переходном периоде минимум 12 месяцев от релиза. Для нового дизайна используйте актуальные механизмы и планируйте миграцию существующих клиентов.

[Релиз MCP 2026-07-28](https://blog.modelcontextprotocol.io/posts/2026-07-28/) · [полный changelog](https://modelcontextprotocol.io/specification/2026-07-28/changelog).

---

## See also

- [AI Agents](ai-agents-interview.md) — где MCP вписывается в ReAct/tool-use agent loop
- [LLM Integration Patterns](llm-integration-patterns-interview.md) — общие паттерны интеграции LLM
- [LLM Basics](llm-basics-interview.md) — базовая модель работы LLM, tokens, контекст
- [Prompt Engineering](prompt-engineering-interview.md) — как описание tools влияет на качество вызовов
- [RAG](rag-interview.md) — MCP resources как альтернатива/дополнение к retrieval
- [API Gateway](../architecture/api-gateway-interview.md) — для удалённых MCP-серверов
- [HTTP / REST](../api/http-rest-interview.md) — основа Streamable HTTP транспорта
- [OAuth 2.0](../security/oauth2-interview.md) — auth для remote MCP-серверов
- [Application Security](../security/application-security-interview.md) — sandboxing, supply chain, prompt injection
- [System Design Interview](../system-design/system-design-interview.md) — как проектировать LLM-системы с MCP
- [LangChain4j](langchain4j-interview.md) — фреймворк-нейтральная альтернатива Spring AI для LLM на JVM (AI Services, RAG, @Tool).
