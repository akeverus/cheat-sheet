---
title: "Вопросы на собеседовании: LangChain4j"
description: "Руководство по вопросам собеседования на тему LangChain4j: AI Services, ChatModel, ChatMemory, инструменты (@Tool), RAG, structured output, интеграция со Spring Boot и Quarkus."
tags:
  - interview
  - ai-ml
  - langchain4j-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "LangChain4j interview"
  - "LangChain4j собеседование"
  - "LangChain4j вопросы"
  - "AI на JVM"
prerequisites: []
next: []
updated: "2026-12-13"
---
# Вопросы на собеседовании: `LangChain4j`

`LangChain4j` — это Java-библиотека для построения приложений на больших языковых моделях (`LLM`). Она даёт единый API поверх разных провайдеров (`OpenAI`, `Ollama`, `Anthropic`, `Azure`, `Google` и др.), декларативные `AI Services`, память диалога, вызов инструментов и готовый `RAG`-пайплайн.

`LangChain4j` работает с Java-фреймворками и без них. В Spring Boot можно использовать как его стартеры, так и Spring AI; выбор зависит от нужных интеграций и устройства приложения.

Примеры ядра относятся к Java 17 и LangChain4j 1.23.0. Для зависимостей `dev.langchain4j` используйте BOM 1.23.0. Модули из этой линии выпуска могут иметь суффикс `-beta33`. Версии фреймворков приведены отдельно в Q15.

Дата последнего обновления: 2026-12-13

## Полезные ссылки

### Официальная документация

- [LangChain4j Documentation](https://docs.langchain4j.dev/) — официальная документация
- [Релиз LangChain4j 1.23.0](https://github.com/langchain4j/langchain4j/releases/tag/1.23.0)
- [LangChain4j GitHub](https://github.com/langchain4j/langchain4j) — исходники и примеры
- [Introduction to LangChain (Baeldung)](https://www.baeldung.com/java-langchain-basics) — вводный гайд
- [AI Chatbot with LangChain4j and MongoDB Atlas (Baeldung)](https://www.baeldung.com/java-langchain-mongodb) — RAG-чатбот
- [Quarkus LangChain4j](https://docs.quarkiverse.io/quarkus-langchain4j/dev/) — интеграция с Quarkus

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Обзор**
- [Q1. (!) Что такое LangChain4j и какие задачи он решает?](#q1--что-такое-langchain4j-и-какие-задачи-он-решает)
- [Q2. (!) Чем LangChain4j отличается от Spring AI? Когда выбирать каждый?](#q2--чем-langchain4j-отличается-от-spring-ai-когда-выбирать-каждый)

**Низкоуровневый API: модели**
- [Q3. (!) Что такое ChatModel и StreamingChatModel?](#q3--что-такое-chatmodel-и-streamingchatmodel)
- [Q4. Как LangChain4j абстрагирует разных провайдеров?](#q4-как-langchain4j-абстрагирует-разных-провайдеров)

**Высокоуровневый API: AI Services**
- [Q5. (!) Что такое AI Services и аннотации @SystemMessage/@UserMessage?](#q5--что-такое-ai-services-и-аннотации-systemmessageusermessage)
- [Q6. Как работают prompt-шаблоны и переменные @V?](#q6-как-работают-prompt-шаблоны-и-переменные-v)
- [Q7. (!) Как получить структурированный вывод (POJO) из LLM?](#q7--как-получить-структурированный-вывод-pojo-из-llm)

**Память диалога**
- [Q8. (!) Как устроена ChatMemory и чем отличаются её реализации?](#q8--как-устроена-chatmemory-и-чем-отличаются-её-реализации)
- [Q9. Как изолировать память между пользователями?](#q9-как-изолировать-память-между-пользователями)

**Инструменты и function calling**
- [Q10. (!) Как работает вызов инструментов через @Tool?](#q10--как-работает-вызов-инструментов-через-tool)

**RAG**
- [Q11. (!) Из каких компонентов состоит RAG-пайплайн в LangChain4j?](#q11--из-каких-компонентов-состоит-rag-пайплайн-в-langchain4j)
- [Q12. Как загружать и разбивать документы?](#q12-как-загружать-и-разбивать-документы)
- [Q13. Что такое EmbeddingStore и EmbeddingStoreIngestor?](#q13-что-такое-embeddingstore-и-embeddingstoreingestor)
- [Q14. (!) Что такое ContentRetriever и продвинутый RAG?](#q14--что-такое-contentretriever-и-продвинутый-rag)

**Интеграция и продакшн**
- [Q15. Как LangChain4j интегрируется со Spring Boot и Quarkus?](#q15-как-langchain4j-интегрируется-со-spring-boot-и-quarkus)
- [Q16. Как реализовать стриминг ответов?](#q16-как-реализовать-стриминг-ответов)
- [Q17. (!) Как тестировать и наблюдать за LangChain4j-приложениями?](#q17--как-тестировать-и-наблюдать-за-langchain4j-приложениями)
- [Q18. Что такое guardrails и как их применять?](#q18-что-такое-guardrails-и-как-их-применять)

## Q1. (!) Что такое LangChain4j и какие задачи он решает?

```text
Java 17, LangChain4j 1.23.0. Команда пишет службу поддержки на JVM.
Готовые модели у двух провайдеров уже доступны. Сервису нужна работа
с историей диалога, документами и существующим API заказов.
Какие задачи решает сама библиотека и что остаётся ответственностью приложения?
```

`LangChain4j` — Java-библиотека для разработки приложений поверх `LLM`. Она заимствует идеи LangChain, но имеет собственные Java-интерфейсы и API.

Библиотека закрывает типовые задачи AI-приложения:

- **Унифицированный доступ к моделям** — один интерфейс для `OpenAI`, `Ollama`, `Anthropic`, `Azure OpenAI`, `Google Vertex`, `Hugging Face` и десятков других провайдеров.
- **Декларативные AI Services** — интерфейс на Java, который под капотом превращается в вызовы `LLM` (аналог `Feign`/`Spring Data` для моделей).
- **Память диалога** — хранение истории сообщений между запросами.
- **Инструменты (tools / function calling)** дают модели возможность запросить вызов Java-метода на стороне приложения.
- **RAG** — готовые компоненты для загрузки документов, эмбеддингов, векторного поиска и аугментации промпта.
- **Structured output** — извлечение типизированных Java-объектов из ответа модели.

```java
// Низкоуровневый вызов модели
ChatModel model = OpenAiChatModel.builder()
    .apiKey(System.getenv("OPENAI_API_KEY"))
    .modelName("gpt-4o-mini")
    .build();

String answer = model.chat("Объясни, что такое идемпотентность за одно предложение");
```

**Итог:** `LangChain4j` — это «батарейки в комплекте» для AI на Java: от одного вызова модели до полноценного RAG-чатбота с памятью и инструментами.

## Q2. (!) Чем LangChain4j отличается от Spring AI? Когда выбирать каждый?

```text
Два сервиса на Java 17. Первый работает на Spring Boot 4.1.1 и уже использует
Spring AI ChatClient и advisors. Второй работает на Quarkus 3.33.2 и хочет
инжектировать Java-интерфейс помощника. Требуемая модель доступна в обоих стеках.
Какие критерии определяют выбор интеграции для каждого сервиса?
```

Обе библиотеки подключают модели к Java-приложению и предлагают инструменты, память и RAG. **Spring AI** строится вокруг Spring Boot, `ChatClient` и advisors. **LangChain4j** даёт `ChatModel`, декларативные AI Services и отдельные интеграции со Spring Boot и Quarkus; его можно использовать и без этих фреймворков.

На Spring Boot возможны оба варианта. Сравните поддержку нужной модели, API для tools и structured output, способы настройки и наблюдаемости на своих версиях. Spring AI естественен, когда приложение уже использует его `ChatClient` и advisors. LangChain4j может быть удобнее, если нужный сценарий выражается через AI Services или требуется его конкретная интеграция. Для Quarkus доступно расширение LangChain4j с регистрацией компонентов в CDI.

**Итог:** выбирайте по стеку, совместимости версий и нужным функциям, а качество ответа проверяйте на выбранной модели и своих данных.

[Spring AI, ChatClient](https://docs.spring.io/spring-ai/reference/api/chatclient.html) · [Quarkus, AI Services](https://docs.quarkiverse.io/quarkus-langchain4j/dev/ai-services.html)

## Q3. (!) Что такое ChatModel и StreamingChatModel?

```text
LangChain4j 1.23.0, одна модель доступна через обычный и потоковый адаптеры.
Пакетной задаче нужен полный ChatResponse для отчёта. Чат должен показывать части
ответа до завершения генерации. Какой контракт вызова подходит каждой задаче?
```

Это два базовых низкоуровневых интерфейса для общения с моделью.

- **`ChatModel`** возвращает полный ответ при обычном вызове `chat`.
- **`StreamingChatModel`** передаёт текстовые фрагменты через обработчик. Один фрагмент может содержать несколько токенов.

В 1.23.0 у `ChatModel` также есть `chatAsync`, который при поддержке адаптером завершает future полным ответом. У `StreamingChatModel` есть и реактивный путь, если адаптер его реализует. Асинхронность полного результата и получение частичных ответов решают разные задачи.

```java
ChatModel model = OpenAiChatModel.builder()
    .apiKey(key)
    .modelName("gpt-4o-mini")
    .temperature(0.7)
    .build();

// Полноценный запрос с системным и пользовательским сообщением
ChatResponse response = model.chat(ChatRequest.builder()
    .messages(
        SystemMessage.from("Ты — лаконичный технический ассистент."),
        UserMessage.from("Что такое CAP-теорема?"))
    .build());

System.out.println(response.aiMessage().text());
System.out.println(response.tokenUsage()); // может быть null
```

Стриминг (см. Q16) полезен для UX чатов — пользователь видит ответ по мере печати.

**Итог:** `ChatModel` — фундамент. Высокоуровневый `AI Services` (Q5) строится поверх него, но в простых случаях можно работать с моделью напрямую.

[ChatModel 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j-core/src/main/java/dev/langchain4j/model/chat/ChatModel.java) · [StreamingChatModel 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j-core/src/main/java/dev/langchain4j/model/chat/StreamingChatModel.java)

## Q4. Как LangChain4j абстрагирует разных провайдеров?

```text
Java 17, LangChain4j 1.23.0. Сервис отвечает через OpenAiChatModel,
а локальная установка использует OllamaChatModel. Оба адаптера работают
с текстовым диалогом. Поддержку tools и схемы JSON на локальной модели
ещё не подтвердили. Что можно переиспользовать и какой контракт проверять?
```

Каждый провайдер — это отдельный модуль (`langchain4j-open-ai`, `langchain4j-ollama`, `langchain4j-anthropic` и т.д.), реализующий общий интерфейс `ChatModel`. Код приложения зависит только от интерфейса, а конкретная модель подставляется через builder.

```java
// OpenAI
ChatModel openai = OpenAiChatModel.builder()
    .apiKey(key).modelName("gpt-4o-mini").build();

// Локальная Ollama — тот же интерфейс
ChatModel ollama = OllamaChatModel.builder()
    .baseUrl("http://localhost:11434").modelName("llama3.1").build();
```

Общий интерфейс позволяет заменить реализацию в месте конфигурации. Возможности моделей, формат tools и structured output, ограничения и качество различаются; смену провайдера проверяют интеграционными тестами и оценкой ответов.

**Итог:** прикладной код может зависеть от `ChatModel`, но провайдерские возможности и требования к данным остаются архитектурным выбором.

## Q5. (!) Что такое AI Services и аннотации @SystemMessage/@UserMessage?

```text
LangChain4j 1.23.0, без Spring и Quarkus. Требуется реализовать вызов
assistant.chat("Где мой заказ?") через Java-интерфейс. Модель должна
получить постоянную инструкцию о роли и отдельный текст пользователя.
Какие сообщения уйдут в модель и кто соберёт запрос?
```

`AI Services` — высокоуровневый, декларативный API: вы описываете Java-интерфейс, а `LangChain4j` генерирует реализацию, которая собирает промпт, зовёт модель и парсит ответ. Идея та же, что у `Spring Data` или `Feign`: интерфейс вместо ручного кода.

```java
interface Assistant {
    @SystemMessage("Ты — вежливый ассистент службы поддержки.")
    String chat(String userMessage);
}

Assistant assistant = AiServices.create(Assistant.class, model);
String reply = assistant.chat("Где мой заказ?");
```

- **`@SystemMessage`** — системная инструкция (роль, тон, ограничения).
- **`@UserMessage`** — шаблон пользовательского сообщения (если нужно обернуть аргументы).

`AI Services` используют память, инструменты и RAG после явной настройки компонентов в builder:

```java
Assistant assistant = AiServices.builder(Assistant.class)
    .chatModel(model)
    .chatMemory(MessageWindowChatMemory.withMaxMessages(10)) // для одной беседы
    .tools(new OrderTools())
    .contentRetriever(retriever)
    .build();
```

В первом примере прокси передаёт `SystemMessage` с инструкцией и `UserMessage` с текстом «Где мой заказ?». Возвращаемая строка зависит от модели. Для общего сервиса настройте раздельную память по Q9.

**Итог:** `AI Services` убирают ручную сборку сообщений и преобразование результата. Для тонкого контроля запроса и ответа можно работать с `ChatModel` напрямую.

## Q6. Как работают prompt-шаблоны и переменные @V?

```text
Java 17, LangChain4j 1.23.0, компиляция без -parameters.
Шаблон: «Переведи на {{language}}: {{text}}».
Сигнатура: String translate(String source, String target).
Вызов: translate("Добрый день", "английский").
Как явно связать параметры интерфейса с переменными и какой текст уйдёт в модель?
```

Переменные шаблона записывают как `{{имя}}`. Аннотация `@V("имя")` явно связывает параметр метода с переменной. При компиляции с `-parameters` параметры можно связывать по имени. Явное связывание пригодится и с `-parameters`, когда имена аргументов отличаются от имён переменных.

```java
interface Translator {
    @SystemMessage("Ты — профессиональный переводчик.")
    @UserMessage("Переведи на {{language}}: {{text}}")
    String translate(@V("text") String source, @V("language") String target);
}
```

Вызов из условия создаёт пользовательское сообщение «Переведи на английский: Добрый день». Для отдельного использования есть класс `PromptTemplate`:

```java
PromptTemplate template = PromptTemplate.from("Расскажи факт про {{topic}}");
Prompt prompt = template.apply(Map.of("topic", "Kafka"));
String fact = model.chat(prompt.text());
```

**Итог:** шаблон делает подстановку явной, но сам по себе не защищает от prompt injection. Недоверенные значения проверяют по правилам приложения.

[Связывание переменных в 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j/src/main/java/dev/langchain4j/service/InternalReflectionVariableResolver.java)

## Q7. (!) Как получить структурированный вывод (POJO) из LLM?

```text
Java 17, LangChain4j 1.23.0, синхронный AI Service.
Результат: record Sentiment(String label, double confidence, List<String> keywords).
Адаптер A умеет только текст, адаптер B поддерживает RESPONSE_FORMAT_JSON_SCHEMA.
Приложение принимает confidence только в диапазоне [0, 1].
Как получить Sentiment в обоих случаях и где проверить confidence?
```

AI Service использует тип результата, чтобы описать ожидаемый ответ модели. Для адаптера A он добавляет к запросу текстовую инструкцию о формате и разбирает ответ в Java. Для B можно включить JSON Schema, например через `OpenAiChatModel.builder().supportedCapabilities(RESPONSE_FORMAT_JSON_SCHEMA).strictJsonSchema(true)`. Тогда AI Service передаст схему в запросе. Ни один из этих режимов не выводит интервал `[0, 1]` из типа `double`.

Прямой возврат `Sentiment` подходит, если разборщик отклоняет пропуск обязательного числа и `null` до подстановки значения по умолчанию. Иначе у двух отзывов с одинаковыми `label` и `keywords` пропущенное поле и явное `"confidence": 0` могут дать один и тот же `0.0`. По готовому `Sentiment` восстановить различие уже нельзя.

В обоих режимах можно проверить числовой узел в исходном JSON до преобразования в `Sentiment`. Если разбором занимается AI Service, удобнее вернуть промежуточный объект с `Double`. В этом примере разборщик сохраняет пропуск и `null` как `null` либо сразу отклоняет ответ. По контракту примера метка и каждое ключевое слово должны содержать текст, а список обязателен и может быть пустым.

```java
record Sentiment(String label, double confidence, List<String> keywords) {}

record Draft(String label, Double confidence, List<String> keywords) {
    Sentiment checked() {
        if (confidence == null || !(confidence >= 0 && confidence <= 1)) {
            throw new IllegalArgumentException("confidence");
        }
        if (label == null || label.isBlank() || keywords == null
                || keywords.stream().anyMatch(k -> k == null || k.isBlank())) {
            throw new IllegalArgumentException("label or keywords");
        }
        return new Sentiment(label, confidence, List.copyOf(keywords));
    }
}

interface Analyzer {
    @UserMessage("Проанализируй тональность отзыва: {{it}}")
    Draft analyze(String review);
}

Analyzer analyzer = AiServices.create(Analyzer.class, model);
Sentiment s = analyzer.analyze("Доставка быстрая, но упаковка помятая").checked();
```

Для ответа `{"label":"mixed","confidence":0.7,"keywords":["доставка","упаковка"]}` метод `checked()` создаст `Sentiment` с оценкой `0.7`. Измените только `confidence`. Оба адаптера должны принять оценки `0` и `1`. Удаление поля или замена на `null` оставляет отзыв без оценки, а `1.4` выходит за верхнюю границу. Во всех трёх случаях приложение отклоняет результат, даже если разбор прошёл успешно.

Для классификации удобно возвращать `enum`:

```java
enum Priority { LOW, MEDIUM, HIGH, CRITICAL }

interface Triage {
    @UserMessage("Оцени критичность тикета: {{it}}")
    Priority assess(String ticket);
}
```

**Итог.** Проверьте наличие обязательного числа, пока пропуск ещё отличим от нуля. Затем проверьте диапазон и остальные поля. Только после этих проверок передавайте результат в бизнес-логику.

[Структурированный вывод](https://docs.langchain4j.dev/tutorials/structured-outputs/) · [Реализация AI Services 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j/src/main/java/dev/langchain4j/service/DefaultAiServices.java)

## Q8. (!) Как устроена ChatMemory и чем отличаются её реализации?

```text
LangChain4j 1.23.0, тестовая история без системного сообщения и tools.
В два пустых окна по очереди добавляют U1, A1, U2. Оценщик в фикстуре
даёт им 3, 4 и 3 токена соответственно. Оценка любого списка равна
сумме оценок его сообщений без накладных расходов.
Что вернёт messages() после U2 в окне на 2 сообщения и в окне на 5 токенов?
Где хранить полную историю диалога?
```

`LLM` без состояния — каждый вызов независим. Чтобы модель «помнила» диалог, историю сообщений хранят и подкладывают в каждый запрос. За это отвечает `ChatMemory`.

Две основные реализации:

| Реализация | Стратегия вытеснения | Когда |
|------------|----------------------|-------|
| `MessageWindowChatMemory` | хранит последние N сообщений | просто и предсказуемо |
| `TokenWindowChatMemory` | хранит сообщения в пределах N оценённых токенов | контроль размера передаваемой истории |

```java
// По количеству сообщений
ChatMemory memory = MessageWindowChatMemory.withMaxMessages(10);

// По оценке количества токенов (нужен TokenCountEstimator)
ChatMemory memory = TokenWindowChatMemory.withMaxTokens(2000, tokenCountEstimator);
```

В сценарии окно на два сообщения возвращает `[A1, U2]`. Токенное окно после добавления `A1` оценивает пару в `3 + 4 = 7` и вытесняет `U1`. После добавления `U2` оценка снова выше бюджета (`4 + 3 = 7`), поэтому окно вытесняет `A1` и возвращает `[U2]`.

В 1.23.0 `TokenWindowChatMemory` оценивает список через `estimateTokenCountInMessages` и при вытеснении вычитает оценку сообщения из `estimateTokenCountInMessage`. Условие о сумме связывает эти два метода в фикстуре. Если оценка любого непустого списка включает ещё 3 токена упаковки, оценка списка с одним `U2` будет 6, и он тоже покинет окно.

Окно сохраняет системное сообщение при вытеснении обычных сообщений. В токенном окне одно системное сообщение может превышать бюджет и всё равно остаться. При вытеснении `AiMessage` с запросом инструмента окно удаляет непосредственно следующие за ним сообщения с результатами инструментов. Бюджет окна относится к оценке истории. Полный запрос может включать дополнительные данные, например описания инструментов, а подсчёт провайдера может отличаться. Хранилище по умолчанию находится в процессе. Для сохранения самого окна между перезапусками подключают постоянный `ChatMemoryStore`.

**Итог:** окно по сообщениям проще, окно по токенам лучше контролирует объём истории. Для полного журнала диалога нужна отдельная история.

[TokenCountEstimator 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j-core/src/main/java/dev/langchain4j/model/TokenCountEstimator.java) · [Вытеснение в TokenWindowChatMemory 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j/src/main/java/dev/langchain4j/memory/chat/TokenWindowChatMemory.java#L178-L208)

## Q9. Как изолировать память между пользователями?

```text
LangChain4j 1.23.0, один AI Service на всю службу.
У Алисы и Боба в разных tenant есть беседы с локальным номером 42.
Сервер аутентифицирует пользователя и проверяет владение беседой.
У Алисы возможны два одновременных запроса в одну беседу.
Как выбрать ключ памяти и обработать эти запросы?
```

Один экземпляр `AI Service` обслуживает многих пользователей, поэтому одна общая `ChatMemory` приведёт к утечке чужих диалогов. Решение — `@MemoryId` + `ChatMemoryProvider`: для каждого идентификатора создаётся своя память.

```java
record ConversationKey(String tenant, String user, String conversation) {}

interface Assistant {
    String chat(@MemoryId ConversationKey key, @UserMessage String message);
}

Assistant assistant = AiServices.builder(Assistant.class)
    .chatModel(model)
    .chatMemoryProvider(key -> MessageWindowChatMemory.builder()
        .id(key)
        .maxMessages(20)
        .build())
    .build();

assistant.chat(new ConversationKey("t1", "alice", "42"), "Меня зовут Алиса");
assistant.chat(new ConversationKey("t2", "bob", "42"), "Как меня зовут?");
```

`ChatMemoryProvider` вызывается при первом обращении к данному ключу. Сообщение Алисы отсутствует в истории запроса Боба, хотя содержание его ответа остаётся решением модели. При общем `ChatMemoryStore` указывайте ключ также в `.id(key)`, чтобы окна обращались к разным записям. Сервис проверяет владельца до формирования ключа из серверного контекста. При удалении беседы учитывайте и кэш окон AI Service, и состояние постоянного хранилища.

**Итог:** для совместно используемого AI Service передавайте доверенный `@MemoryId` и выдавайте отдельную память для каждой беседы. Память завершённых бесед удаляйте. Одновременные вызовы с одним ID сериализуйте на уровне приложения.

[Память диалога и постоянное хранилище](https://docs.langchain4j.dev/tutorials/chat-memory/) · [ChatMemoryService 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j/src/main/java/dev/langchain4j/service/memory/ChatMemoryService.java)

## Q10. (!) Как работает вызов инструментов через @Tool?

```text
LangChain4j 1.23.0. Локальная модель дважды отвечает в одной операции.
В первом ответе фикстура запрашивает orderStatus("A-17"), вызов t1.
Сервер уже подтвердил, что заказ A-17 принадлежит текущему пользователю.
Локальный каталог возвращает «Готов к выдаче».
Кто вызывает метод и что должен получить второй запрос к модели?
```

Инструменты (function calling) позволяют модели запросить операцию приложения, например чтение данных через Java-метод. AI Service регистрирует Java-объект и передаёт модели описание его методов с `@Tool`. Модель возвращает запрос на вызов. Метод выполняется на стороне приложения.

```java
record OrderTools(Map<String, String> visibleOrders) {
    @Tool("Возвращает статус заказа по его номеру")
    public String orderStatus(@P(name = "orderId", value = "номер заказа") String orderId) {
        return visibleOrders.getOrDefault(orderId, "Заказ недоступен");
    }
}

// Локальная фикстура: данные заранее ограничены правами текущего пользователя.
Assistant assistant = AiServices.builder(Assistant.class)
    .chatModel(model)
    .tools(new OrderTools(Map.of("A-17", "Готов к выдаче")))
    .build();

String reply = assistant.chat("Каков статус заказа A-17?");
```

Цикл: модель возвращает запрос на вызов инструмента → `LangChain4j` исполняет Java-метод → результат уходит обратно в модель → та формирует финальный ответ. Это происходит внутри одного вызова `AI Service`, если провайдер поддерживает tools и инструмент настроен. Перед выполнением действия Java-код всё равно проверяет права и аргументы.

Явное имя в `@P` закрепляет поле аргумента `orderId` и при сборке без `-parameters`. При указанном запросе `t1` второй вызов получает сообщение результата инструмента со статусом «Готов к выдаче» и идентификатором `t1`. Если заказ отсутствует среди доступных, метод возвращает «Заказ недоступен». Клиент может показать статус из ответа модели, а система учёта остаётся его источником. Ограничение `maxToolCallingRoundTrips` задаёт потолок раундов цикла. Для изменяющих операций отдельно защищают бизнес-эффект от повторов.

**Итог:** `@Tool` описывает доступную модели операцию, а приложение отвечает за её авторизацию, идемпотентность и обработку ошибок.

[Вызов инструментов](https://docs.langchain4j.dev/tutorials/tools/)

## Q11. (!) Из каких компонентов состоит RAG-пайплайн в LangChain4j?

```text
LangChain4j 1.23.0. В базе знаний две статьи о возврате и доставке.
При загрузке нужно подготовить поиск по частям статей. При вопросе
«Можно ли вернуть заказ?» модели передают найденный фрагмент и вопрос.
Какие компоненты работают при загрузке, а какие при ответе?
```

`RAG` (Retrieval-Augmented Generation) добавляет в промпт релевантные фрагменты ваших данных, чтобы модель отвечала по фактам, а не по «памяти». В `LangChain4j` пайплайн собирается из чётких компонентов.

```mermaid
flowchart LR
    A["Статьи о возврате и доставке"] --> B["Подготовка данных"]
    C["Можно ли вернуть заказ?"] --> D["Обработка запроса"]
    B --> D
    D --> E["Ответ по найденному фрагменту"]
```

Два этапа:

1. **Индексация (offline):** документы → разбиение на фрагменты → эмбеддинги → запись в `EmbeddingStore`.
2. **Запрос (online):** вопрос → эмбеддинг → поиск похожих фрагментов (`ContentRetriever`) → подстановка в промпт → ответ модели.

```mermaid
flowchart LR
    A["Документы"] --> B["DocumentSplitter"]
    B --> C["EmbeddingModel"]
    C --> D["EmbeddingStore"]
    E["Вопрос"] --> F["ContentRetriever"]
    D --> F
    F --> G["Аугментированный запрос"]
    G --> H["ChatModel"]
```

В примере поисковый результат может содержать абзац «Возврат в течение 14 дней» из тестовой статьи. Аугментатор добавляет этот текст и исходный вопрос в запрос, после чего `ChatModel` формирует ответ. Ссылка на статью и политика при отсутствии результатов зависят от приложения.

**Итог:** RAG в `LangChain4j` — это не «магия», а явная цепочка компонентов, каждый из которых можно заменить и настроить.

## Q12. Как загружать и разбивать документы?

```text
LangChain4j 1.23.0. В локальном PDF есть извлекаемый текст.
Приложение задаёт бюджеты 300 токенов на сегмент и 30 на перекрытие.
При выгрузке оно требует соблюдения обоих лимитов на готовом тексте.
В черновике после загрузки PDF стоит DocumentSplitters.recursive(300, 30).
Какую единицу использует этот вызов, как задать токенные бюджеты и что
нужно для проверки строгого ограничения?
```

Документы читают через `DocumentLoader` (есть для файлов, URL, S3, Azure Blob и др.) и парсеры (`apache-tika`, `pdf`). Затем `DocumentSplitter` режет их на фрагменты нужного размера с перекрытием.

```java
Document doc = FileSystemDocumentLoader.loadDocument(path, new ApachePdfBoxDocumentParser());

DocumentSplitter splitter = DocumentSplitters.recursive(300, 30, tokenCountEstimator);
List<TextSegment> segments = splitter.split(doc);
```

В 1.23.0 `recursive(300, 30)` использует длину Java-строки (`String.length()`, кодовые единицы UTF-16). Перегрузка с `TokenCountEstimator` использует оценку токенов. В примере `path` указывает на PDF с текстом, а парсер поставляется в `langchain4j-document-parser-apache-pdfbox:1.23.0-beta33`. Для скана без текстового слоя отдельно нужен механизм OCR.

Числа 300 и 30 задают бюджеты, по которым splitter собирает сегмент и перекрытие. Перед склейкой он складывает оценки текущего текста, новой части и разделителя. После склейки он заново измеряет полученный текст. При неаддитивной оценке эти результаты могут различаться. Например, два абзаца с оценками 145 и 150 и разделитель длиной 2 дают 297 при проверке склейки. Оценка готового текста может оказаться 301. Если на этом документ заканчивается, splitter 1.23.0 добавит сегмент без повторной проверки лимита.

Перекрытие набирается из целых предложений и может быть короче заданного бюджета. При его сборке применяется та же проверка суммы оценок перед склейкой, поэтому повторное измерение готового перекрытия тоже может дать превышение. Для строгого контракта приложение измеряет готовые сегменты и фактические общие фрагменты согласованным токенизатором. При превышении оно меняет границы или доразбивает текст с повторной проверкой либо отклоняет результат. Перекрытие помогает сохранить контекст на стыке, но может увеличить число эмбеддингов и повторы в выдаче. Размер и перекрытие подбирают по корпусу и проверяют на поисковых запросах.

**Итог:** загрузчик читает документ, парсер извлекает текст, splitter делает сегменты. Размер и перекрытие выбирают по качеству retrieval, а не по универсальному числу.

[DocumentSplitters в 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j/src/main/java/dev/langchain4j/data/document/splitter/DocumentSplitters.java) · [Сборка сегментов и перекрытия в 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j/src/main/java/dev/langchain4j/data/document/splitter/HierarchicalDocumentSplitter.java#L125-L225) · [SegmentBuilder 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j/src/main/java/dev/langchain4j/data/document/splitter/SegmentBuilder.java#L45-L108) · [PDFBox-модуль 1.23.0-beta33](https://github.com/langchain4j/langchain4j/blob/1.23.0/document-parsers/langchain4j-document-parser-apache-pdfbox/pom.xml)

## Q13. Что такое EmbeddingStore и EmbeddingStoreIngestor?

```text
LangChain4j 1.23.0. Новый InMemoryEmbeddingStore изначально пуст.
В него индексируют два фрагмента: «Возврат» с вектором [1, 0]
и «Доставка» с [0, 1]. Затем в том же экземпляре ищут по [1, 0],
запрашивая один результат без фильтра и без перезапуска процесса.
Как разделены запись, хранение и поиск? Какой фрагмент вернёт поиск?
```

- **`EmbeddingStore`** — векторное хранилище. Реализаций десятки: `pgvector`, `Chroma`, `Milvus`, `Pinecone`, `Elasticsearch`, `Redis`, а также `InMemoryEmbeddingStore` для тестов.
- **`EmbeddingStoreIngestor`** — высокоуровневый помощник, который связывает разбиение, эмбеддинг и запись в одну операцию.

```java
EmbeddingModel embeddingModel = new EmbeddingModel() {
    @Override
    public Response<List<Embedding>> embedAll(List<TextSegment> segments) {
        return Response.from(segments.stream()
            .map(segment -> Embedding.from(segment.text().equals("Возврат")
                ? new float[] {1, 0}
                : new float[] {0, 1}))
            .toList());
    }
};
EmbeddingStore<TextSegment> store = new InMemoryEmbeddingStore<>();

EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
    .documentSplitter(DocumentSplitters.recursive(300, 30))
    .embeddingModel(embeddingModel)
    .embeddingStore(store)
    .build();

ingestor.ingest(Document.from("Возврат"), Document.from("Доставка"));
var result = store.search(EmbeddingSearchRequest.builder()
    .queryEmbedding(Embedding.from(new float[] {1, 0}))
    .maxResults(1)
    .build());
System.out.println(result.matches().get(0).embedded().text()); // Возврат
```

Два коротких документа образуют два сегмента. `ingest` вызывает модель эмбеддингов и записывает векторы вместе с сегментами. `search` сравнивает векторы по косинусному сходству и возвращает «Возврат» из этого экземпляра. При равных оценках из одного сходства порядок вывести нельзя. Для реального поиска используют совместимую модель эмбеддингов при индексации и обработке запроса. Повтор `ingest` сам по себе не обеспечивает обновление старых фрагментов по бизнес-ключу.

**Итог:** `EmbeddingStoreIngestor` объединяет этапы индексации. Хранилище выбирают по требованиям к объёму, фильтрации, обновлению, доступности и размещению данных; `InMemoryEmbeddingStore` полезен для локальных проверок.

[InMemoryEmbeddingStore.search 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j/src/main/java/dev/langchain4j/store/embedding/inmemory/InMemoryEmbeddingStore.java#L165-L194)

## Q14. (!) Что такое ContentRetriever и продвинутый RAG?

```text
LangChain4j 1.23.0. После векторного поиска кандидаты получили оценки
0.82, 0.65 и 0.59. Других фильтров нет. Настройки maxResults=3, minScore=0.60.
Для сложных вопросов источники разделены на инструкции и каталог.
Что вернёт базовый поиск и где добавить маршрутизацию или переранжирование?
```

- **`ContentRetriever`** — абстракция «по вопросу верни релевантные фрагменты». Базовая реализация `EmbeddingStoreContentRetriever` ищет по векторной близости.
- **`RetrievalAugmentor`** — более мощный механизм для продвинутого RAG: переформулировка запроса (`query transformation`), маршрутизация по нескольким источникам (`query routing`), переранжирование и агрегация (`content aggregation`).

```java
ContentRetriever retriever = EmbeddingStoreContentRetriever.builder()
    .embeddingStore(store)
    .embeddingModel(embeddingModel)
    .maxResults(3)
    .minScore(0.60)
    .build();

Assistant assistant = AiServices.builder(Assistant.class)
    .chatModel(model)
    .contentRetriever(retriever)
    .build();
```

В условии порог оставляет кандидатов с оценками 0.82 и 0.65. Если нужны разные источники, `QueryRouter` в составе `DefaultRetrievalAugmentor` направляет запрос нужным retrievers, `ContentAggregator` объединяет или переранжирует результаты, а `ContentInjector` вставляет выбранные фрагменты в сообщение. `minScore` может отсекать слабые совпадения, но подходящий порог зависит от модели эмбеддингов и распределения score. Один порог не гарантирует релевантность и фактическую точность ответа.

**Итог:** простой retriever подходит для базового поиска. Дополнительные шаги `RetrievalAugmentor` подключают, когда измерения показывают пользу для своего корпуса.

[Retrieval Augmented Generation](https://docs.langchain4j.dev/tutorials/rag/)

## Q15. Как LangChain4j интегрируется со Spring Boot и Quarkus?

```text
Сервис на Java 17 использует Spring Boot 4.1.1 с OpenAI.
Другой сервис использует Quarkus 3.33.2 с расширением Quarkiverse LangChain4j 1.13.1.
Для Spring выбран LangChain4j Spring 1.23.0-beta33.
В обоих сервисах помощник объявлен Java-интерфейсом и нужен как DI-компонент.
Какие модули и аннотации относятся к каждому стеку?
```

Помимо ручной сборки builder'ами, есть стартеры с авто-конфигурацией.

**Spring Boot.** Для Boot 4.1.1 подключают `dev.langchain4j:langchain4j-spring-boot4-starter` и `dev.langchain4j:langchain4j-open-ai-spring-boot4-starter` версии 1.23.0-beta33. На Boot 3.5.16 берут соответствующие артефакты с суффиксом `-spring-boot-starter`. Это версии Boot из POM релиза. Автоконфигурация модели читает настройки, а Spring-регистрация `@AiService` создаёт бин для инъекции по интерфейсу. При нескольких подходящих моделях явно выбирают wiring.

```yaml
langchain4j:
  open-ai:
    chat-model:
      api-key: ${OPENAI_API_KEY}
      model-name: gpt-4o-mini
```

**Quarkus.** В сценарии подключают `io.quarkiverse.langchain4j:quarkus-langchain4j-openai:1.13.1` и объявляют `@RegisterAiService`. Интерфейс становится CDI-компонентом. В POM расширения закреплены Quarkus 3.33.2 и ядро LangChain4j 1.19.0. Конфигурация этого адаптера использует свойства `quarkus.langchain4j.openai.*`. Dev mode, наблюдаемость и native image проверяют на выбранном расширении и интеграции.

**Итог:** стартеры упрощают DI, но совместимость версии и набор автонастроек проверяют по выбранной интеграции. Без фреймворка компоненты собирают builder-методами.

[POM Spring 1.23.0-beta33](https://github.com/langchain4j/langchain4j-spring/blob/1.23.0-beta33/pom.xml) · [POM Quarkiverse 1.13.1](https://github.com/quarkiverse/quarkus-langchain4j/blob/1.13.1/pom.xml)

## Q16. Как реализовать стриминг ответов?

```text
LangChain4j 1.23.0, AI Service без output guardrail.
Модель отдаёт фрагмент «Событие», затем падает по тайм-ауту.
Второй тестовый вызов отдаёт фрагменты и полный ChatResponse с tokenUsage.
Как запустить TokenStream и отличить завершённый ответ от частичного?
```

Стриминг передаёт части текста по мере генерации. Для callback-пути AI Service настраивают со `.streamingChatModel(...)` и объявляют возвращаемый тип `TokenStream`. Реактивная интеграция имеет отдельный контракт. `Flux` требует совместимого адаптера, а Quarkus использует собственную интеграцию с Mutiny.

```java
interface Assistant {
    TokenStream chat(String message);
}

Assistant assistant = AiServices.builder(Assistant.class)
    .streamingChatModel(streamingModel)
    .build();

TokenStream stream = assistant.chat("Объясни event sourcing");
stream.onPartialResponse(token -> System.out.print(token))
      .onCompleteResponse(response -> log.info("Готово: {}", response.tokenUsage()))
      .onError(error -> log.warn("Поток прерван: {}", error.getClass().getSimpleName()))
      .start();
```

Для низкоуровневого API используется `StreamingChatModel` с `StreamingChatResponseHandler`. При обрыве в сценарии пользователь видит частичный текст и получает состояние ошибки, итоговый `ChatResponse` отсутствует. При штатном завершении приложение читает `tokenUsage()` из полного ответа, если адаптер предоставил эти данные. Учитывайте отмену на разрыве соединения: callback с контекстом может дать `StreamingHandle`, возможность отмены зависит от реализации. Для результата, который должен целиком пройти проверку, см. Q18.

**Итог:** стриминг уменьшает время до первого фрагмента, но требует обработки отмены, ошибок и неполного usage. Итоговый usage, если он предоставлен, читают в `onCompleteResponse`.

[Стриминг](https://docs.langchain4j.dev/tutorials/response-streaming/)

## Q17. (!) Как тестировать и наблюдать за LangChain4j-приложениями?

```text
LangChain4j 1.23.0. AI Service вызывает ChatModel с ChatRequest
и читает ChatResponse. В CI нет ключа и сети. На стенде требуется отличать
задержку вызова модели от задержки всей операции, видеть ошибки и расход
токенов. Какие проверки и измерения дадут эти данные?
```

**Тестирование.** Детерминированный `ChatModel` или mock позволяет проверить маршрутизацию, права и разбор ответа без платного API. Отдельные интеграционные тесты проверяют реальную модель, tools и retrieval. `InMemoryEmbeddingStore` помогает проверить локальный RAG, но не поведение выбранной внешней БД.

```java
import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.service.AiServices;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class AssistantTest {
    public interface Assistant {
        String chat(String message);
    }

    @Test
    void sendsUserMessageAndReturnsReply() {
        List<ChatRequest> requests = new ArrayList<>();
        ChatModel model = new ChatModel() {
            @Override
            public ChatResponse doChat(ChatRequest request) {
                requests.add(request);
                return ChatResponse.builder()
                    .aiMessage(AiMessage.from("Тестовый ответ"))
                    .build();
            }
        };

        Assistant assistant = AiServices.create(Assistant.class, model);
        String reply = assistant.chat("Покажи статус");

        assertEquals("Тестовый ответ", reply);
        assertEquals(1, requests.size());
        assertEquals(List.of(UserMessage.from("Покажи статус")), requests.get(0).messages());
    }
}
```

Проверки JUnit 5 выполняются и при отключённых JVM assertions. Последняя проверка фиксирует содержимое и тип единственного сообщения в запросе, поэтому тест поймает ошибку сборки промпта даже при неизменном ответе фикстуры.

**Наблюдаемость.** Поддерживаемые реализации моделей принимают `ChatModelListener` для событий запроса, ответа и ошибки. В этой линии есть модуль `langchain4j-micrometer-metrics` с `MicrometerMetricsChatModelListener`. Он работает на уровне вызовов модели. Для задержки всей операции измеряйте вызов AI Service отдельно, включая поиск и инструменты. Listener не раскрывает автоматически всю цепочку AI Service и может содержать чувствительные сообщения, поэтому поля и кардинальность метрик ограничивают.

```java
ChatModelListener listener = new ChatModelListener() {
    public void onResponse(ChatModelResponseContext ctx) {
        TokenUsage usage = ctx.chatResponse().tokenUsage();
        if (usage != null && usage.totalTokenCount() != null) {
            meterRegistry.counter("llm.tokens", "model", modelName)
                .increment(usage.totalTokenCount());
        }
    }
};
```

**Итог:** unit-тесты проверяют код без модели, интеграционные — совместимость компонентов. В проде измеряют ошибки, задержку и usage без записи полного содержимого сообщений в метрики.

[ChatModel 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j-core/src/main/java/dev/langchain4j/model/chat/ChatModel.java#L37-L79) · [Наблюдаемость](https://docs.langchain4j.dev/tutorials/observability/) · [Micrometer в 1.23.0](https://github.com/langchain4j/langchain4j/tree/1.23.0/langchain4j-micrometer-metrics)

## Q18. Что такое guardrails и как их применять?

```text
LangChain4j 1.23.0. AI Service должен вернуть JSON-объект с полем status.
В локальной проверке модель присылает обычный текст, бюджет повтора равен нулю.
Тот же сервис может читать заказ через зарегистрированный Java-инструмент.
Когда остановить публикацию ответа и где проверить право на чтение заказа?
```

В LangChain4j 1.23.0 guardrails предоставляют экспериментальные проверки для **AI Services**. Они первоначально появились в расширении Quarkus и затем были перенесены в ядро. На низкоуровневые `ChatModel` и `StreamingChatModel` этот механизм напрямую не навешивается.

- Input guardrail проверяет пользовательское сообщение перед вызовом модели и может отклонить или преобразовать его. Если нужно отсеять запрос раньше retrieval или обращения к внешним компонентам, добавьте проверку на входе приложения.
- Output guardrail проверяет итоговый ответ. Он может принять, отклонить, переписать ответ или запросить ограниченный retry/reprompt. Это не дообучение модели и не гарантия защиты от всех prompt injection и галлюцинаций.

```java
interface Assistant {
    @OutputGuardrails(value = StatusGuardrail.class, maxRetries = 0)
    String chat(String message);
}

public static class StatusGuardrail implements OutputGuardrail {
    private final ObjectMapper json = new ObjectMapper()
        .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);

    @Override
    public OutputGuardrailResult validate(AiMessage response) {
        if (response.text() == null) {
            return fatal("Ответ пуст");
        }
        try {
            JsonNode value = json.readTree(response.text());
            if (value != null && value.isObject() && value.path("status").isTextual()) {
                return success();
            }
        } catch (JsonProcessingException ignored) {
            return fatal("Ответ не является JSON");
        }
        return fatal("Нет строкового поля status");
    }
}
```

Синхронный вызов с обычным русским текстом из фикстуры завершается `OutputGuardrailException`. Приложение может вернуть свою ошибку без текста модели. `ObjectMapper` здесь относится к Jackson 2. При необходимости проверить исправимый ответ можно задать бюджет `maxRetries` и вернуть `reprompt(...)`. Права на чтение заказа проверяют в коде инструмента до доступа к данным, поскольку tool может выполниться раньше output guardrail.

В примере `{"status":"ready"}` проходит проверку. Если у AI Service включена память между ходами, `fatal(...)` останавливает выдачу, но сам по себе не удаляет отвергнутый `AiMessage` из памяти. Чтобы при отказе убрать эту реплику, в 1.23.0 используйте `fatalWithMessageRemoval(...)` в ветках отказа. Политику полного журнала диалога приложение ведёт отдельно.

Для callback-пути `TokenStream` в 1.23.0 зарегистрируйте `onCompleteResponse`. Ветка проверки output guardrail выполняется при наличии этого обработчика и буферизует текстовые фрагменты. При отклонении ответ попадает в обработку ошибок. При переписывании или reprompt исходный буфер и финальный проверенный `ChatResponse` могут содержать разный текст. Если публикация возможна только после проверки, публикуйте финальный текст из `onCompleteResponse` и не отправляйте клиенту предварительные или промежуточные события.

**Итог:** guardrails помогают применять правила продукта вокруг AI Service. Выбирайте отказ, преобразование или ограниченный повтор по смыслу проверки; не считайте их универсальной гарантией безопасности.

[Guardrails](https://docs.langchain4j.dev/tutorials/guardrails/) · [Отказ с удалением реплики в 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j-core/src/main/java/dev/langchain4j/guardrail/OutputGuardrail.java#L226-L271) · [Обработка полного ответа в 1.23.0](https://github.com/langchain4j/langchain4j/blob/1.23.0/langchain4j/src/main/java/dev/langchain4j/service/AiServiceStreamingResponseHandler.java)

---

## See also

- [Spring AI](../frameworks/spring/spring-ai-interview.md) — AI-фреймворк для экосистемы Spring (главная альтернатива)
- [RAG](rag-interview.md) — Retrieval-Augmented Generation: концепции и паттерны
- [Function Calling](function-calling-interview.md) — вызов инструментов моделью
- [Embeddings](embeddings-interview.md) — векторные представления текста
- [Vector Databases](vector-databases-interview.md) — векторные хранилища для RAG
- [MCP](mcp-interview.md) — Model Context Protocol для подключения инструментов
- [LLM Integration Patterns](llm-integration-patterns-interview.md) — паттерны интеграции LLM
- [Prompt Engineering](prompt-engineering-interview.md) — проектирование промптов
- [AI Application Architecture](ai-application-architecture-interview.md) — архитектура AI-приложений
