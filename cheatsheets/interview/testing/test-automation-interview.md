---
title: "Вопросы на собеседовании: Автоматизация тестирования"
description: "Комплексные ответы по автоматизации тестирования: пирамида тестов, Selenium, REST Assured, CI/CD интеграция, flaky-тесты, Testcontainers, Page Object, BDD и best practices."
tags:
  - interview
  - testing
  - test-automation-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Test Automation"
  - "Test Automation interview"
  - "Selenium interview"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Автоматизация тестирования

Комплексные ответы по автоматизации тестирования: как строить устойчивый набор автотестов, выбирать инструменты, интегрировать тесты в `CI/CD` и контролировать стоимость поддержки.

**Автоматизация тестирования** -- ключевая дисциплина современной разработки. Этот документ покрывает инструменты (`Selenium`, `REST Assured`, `Testcontainers`, `Playwright`), паттерны (`Page Object`, `BDD`, `Data-Driven`), интеграцию с `CI/CD` и стратегию управления тестовым набором.

## Роль документа в связке testing

- Этот файл отвечает за **automation-уровень**: инструменты, framework, flaky management, CI/CD orchestration.
- За принципы unit-тестов и качество локальных проверок отвечает [Unit Testing](unit-testing-interview.md).
- За проверку реальных интеграций и окружений отвечает [Integration Testing](integration-testing-interview.md).
- За стратегию "что и почему автоматизируем" отвечает [Стратегии тестирования](test-strategies-interview.md).

## Полезные ссылки

### Официальная документация

- [Selenium WebDriver](https://www.selenium.dev/documentation/webdriver/) -- официальная документация Selenium
- [REST Assured](https://rest-assured.io/) -- фреймворк для API-тестирования
- [Testcontainers](https://testcontainers.com/) -- интеграционные тесты с Docker-контейнерами
- [Cucumber](https://cucumber.io/docs/) -- BDD-фреймворк
- [Playwright for Java](https://playwright.dev/java/) -- современный фреймворк для UI-тестирования
- [A Guide to REST-assured (Baeldung)](https://www.baeldung.com/rest-assured-tutorial) -- подробный гайд по REST Assured
- [Selenium with JUnit/TestNG (Baeldung)](https://www.baeldung.com/java-selenium-with-junit-and-testng) -- интеграция Selenium с тестовыми фреймворками
- [Page Object Pattern (Baeldung)](https://www.baeldung.com/selenium-webdriver-page-object) -- паттерн Page Object
- [Testcontainers + Spring Boot (Baeldung)](https://www.baeldung.com/spring-boot-testcontainers-integration-test) -- Testcontainers в Spring Boot

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы и стратегия автоматизации**
- [Q1. (!) Что такое автоматизация тестирования и зачем она нужна?](#q1--что-такое-автоматизация-тестирования-и-зачем-она-нужна)
- [Q2. (!) Что такое пирамида тестирования?](#q2--что-такое-пирамида-тестирования)
- [Q3. Какие инструменты используются для автоматизации тестирования в Java?](#q3-какие-инструменты-используются-для-автоматизации-тестирования-в-java)
- [Q4. Как выбрать тесты для автоматизации?](#q4-как-выбрать-тесты-для-автоматизации)
- [Q5. Как измерить ROI автоматизации тестирования?](#q5-как-измерить-roi-автоматизации-тестирования)
- [Q6. (!) Какие паттерны используются в автоматизации тестирования?](#q6--какие-паттерны-используются-в-автоматизации-тестирования)

**Selenium и UI-автоматизация**
- [Q7. (!) Как работает Selenium WebDriver?](#q7--как-работает-selenium-webdriver)
- [Q8. Какие стратегии поиска элементов есть в Selenium?](#q8-какие-стратегии-поиска-элементов-есть-в-selenium)
- [Q9. (!) Что такое Page Object Model?](#q9--что-такое-page-object-model)
- [Q10. Чем отличаются implicit, explicit и fluent waits в Selenium?](#q10-чем-отличаются-implicit-explicit-и-fluent-waits-в-selenium)
- [Q11. Что такое Selenium Grid и как он работает?](#q11-что-такое-selenium-grid-и-как-он-работает)
- [Q12. Чем Playwright отличается от Selenium?](#q12-чем-playwright-отличается-от-selenium)
- [Q13. Как работать с JavaScript-алертами и iframe в Selenium?](#q13-как-работать-с-javascript-алертами-и-iframe-в-selenium)

**API-тестирование**
- [Q14. (!) Как автоматизировать API-тестирование с REST Assured?](#q14--как-автоматизировать-api-тестирование-с-rest-assured)
- [Q15. Как валидировать JSON Schema в API-тестах?](#q15-как-валидировать-json-schema-в-api-тестах)
- [Q16. Что такое Contract Testing и зачем он нужен?](#q16-что-такое-contract-testing-и-зачем-он-нужен)
- [Q17. Как тестировать аутентификацию и авторизацию в API?](#q17-как-тестировать-аутентификацию-и-авторизацию-в-api)

**Testcontainers и тестовая инфраструктура**
- [Q18. (!) Что такое Testcontainers и как их использовать?](#q18--что-такое-testcontainers-и-как-их-использовать)
- [Q19. Как организовать тестовые данные?](#q19-как-организовать-тестовые-данные)
- [Q20. Что такое WireMock и когда его использовать?](#q20-что-такое-wiremock-и-когда-его-использовать)

**Data-Driven, BDD и параметризация**
- [Q21. Что такое Data-Driven Testing?](#q21-что-такое-data-driven-testing)
- [Q22. (!) Что такое BDD и как работает Cucumber?](#q22--что-такое-bdd-и-как-работает-cucumber)
- [Q23. Что такое Keyword-Driven Testing?](#q23-что-такое-keyword-driven-testing)

**CI/CD и Continuous Testing**
- [Q24. (!) Как интегрировать автотесты в CI/CD?](#q24--как-интегрировать-автотесты-в-cicd)
- [Q25. (!) Что такое Continuous Testing?](#q25--что-такое-continuous-testing)
- [Q26. Как организовать параллельное выполнение тестов?](#q26-как-организовать-параллельное-выполнение-тестов)
- [Q27. Что такое Test Orchestration?](#q27-что-такое-test-orchestration)

**Flaky-тесты и стабильность**
- [Q28. (!) Что такое flaky-тесты и как с ними бороться?](#q28--что-такое-flaky-тесты-и-как-с-ними-бороться)
- [Q29. Как диагностировать причины нестабильности тестов?](#q29-как-диагностировать-причины-нестабильности-тестов)

**Специализированное тестирование**
- [Q30. Как автоматизировать Performance Testing?](#q30-как-автоматизировать-performance-testing)
- [Q31. Что такое Visual Regression Testing?](#q31-что-такое-visual-regression-testing)
- [Q32. Как автоматизировать Accessibility Testing?](#q32-как-автоматизировать-accessibility-testing)
- [Q33. Как автоматизировать Security Testing?](#q33-как-автоматизировать-security-testing)
- [Q34. Как автоматизировать тестирование мобильных приложений?](#q34-как-автоматизировать-тестирование-мобильных-приложений)

**Reporting, метрики и управление**
- [Q35. (!) Что такое Test Reporting и какие метрики отслеживать?](#q35--что-такое-test-reporting-и-какие-метрики-отслеживать)
- [Q36. Что такое Test Environment Management?](#q36-что-такое-test-environment-management)
- [Q37. Как автоматизировать Smoke Testing?](#q37-как-автоматизировать-smoke-testing)
- [Q38. Как автоматизировать Regression Testing?](#q38-как-автоматизировать-regression-testing)

**Mutation Testing и качество тестов**
- [Q39. (!) Что такое Mutation Testing?](#q39--что-такое-mutation-testing)
- [Q40. Как оценить качество тестового покрытия?](#q40-как-оценить-качество-тестового-покрытия)

**Архитектура тестового фреймворка**
- [Q41. Как спроектировать архитектуру тестового фреймворка?](#q41-как-спроектировать-архитектуру-тестового-фреймворка)
- [Q42. (!) Что такое Test Maintenance Strategy?](#q42--что-такое-test-maintenance-strategy)
- [Q43. Как организовать тестирование микросервисов?](#q43-как-организовать-тестирование-микросервисов)
- [Q44. Что такое Test Doubles и какие виды бывают?](#q44-что-такое-test-doubles-и-какие-виды-бывают)
- [Q45. Best practices для автоматизации тестирования?](#q45-best-practices-для-автоматизации-тестирования)

**Дополнительные темы**
- [Q46. (!) Как реализовать Page Object Model с Playwright для Java?](#q46--как-реализовать-page-object-model-с-playwright-для-java)
- [Q47. Как писать Gherkin-сценарии и шаговые определения в Cucumber?](#q47-как-писать-gherkin-сценарии-и-шаговые-определения-в-cucumber)
- [Q48. Как организовать TestNG Suite для параллельного запуска?](#q48-как-организовать-testng-suite-для-параллельного-запуска)
- [Q49. (!) Как применять паттерн Screenplay в автоматизации?](#q49--как-применять-паттерн-screenplay-в-автоматизации)
- [Q50. Как тестировать GraphQL API?](#q50-как-тестировать-graphql-api)

---

## Q1. (!) Что такое автоматизация тестирования и зачем она нужна?

```text
На каждом релизе команда вручную сверяет 30 стабильных правил расчёта доставки. Для каждого правила известен ожидаемый результат. При изменении дизайна исследователь проверяет, насколько понятен выбор доставки. Что поручить автотестам и какой результат они должны выдавать после прогона?
```

**Автоматизация тестирования** передаёт исполнение повторяемого сценария программе. Программа задаёт исходное состояние, выполняет шаги, сравнивает результат с ожиданием и сохраняет отчёт. Освободившееся время можно направить на исследовательские проверки.

**Зачем она нужна.** Быстрая повторяемая обратная связь помогает обнаружить регрессию близко к изменению. Результат зависит от управляемых данных и окружения. В стоимость входят ресурсы CI, анализ падений и поддержка сценариев.


**Когда автоматизировать** -- если выигрыш от повторных прогонов перекроет цену написания и поддержки:
- сценарий выполняется регулярно (регрессия);
- он стабилен и редко меняется -- иначе тест придётся переписывать чаще, чем запускать;
- он критичен для бизнеса (оплата, авторизация) -- цена пропущенного бага высока;
- он требует большого объёма данных (`Data-Driven`);
- его нужно гонять на нескольких окружениях или браузерах.

**Когда НЕ автоматизировать** -- если человек делает это дешевле или машина в принципе не справляется:
- exploratory testing (исследовательское) -- ценность в импровизации, её не запрограммировать;
- одноразовые проверки -- автотест не успеет окупиться;
- UX и юзабилити -- «удобно ли это» машина не оценит;
- функциональность, которая меняется каждый спринт -- поддержка съест всю выгоду.

## Q2. (!) Что такое пирамида тестирования?

```text
В checkout нужно проверить 40 комбинаций расчёта скидки, запись заказа и миграции в PostgreSQL, а также один путь покупки в браузере до подтверждения. Цель PR-проверки: быстрый сигнал с понятной причиной падения при сохранении сквозной проверки. Где разместить каждый набор?
```

```mermaid
flowchart LR
    A[40 комбинаций скидки] ~~~ B[Запись заказа и миграции PostgreSQL] ~~~ C[Одна покупка в браузере]
```

**Пирамида тестирования** (Test Pyramid, ввёл Майк Кон) -- модель, которая подсказывает, как распределять тесты по уровням: широкое основание из быстрых дешёвых unit-тестов и узкая верхушка из медленных дорогих E2E. Логика простая: чем выше уровень, тем дороже написать и поддержать тест и тем он медленнее, поэтому таких тестов держат мало -- ровно столько, сколько нужно для проверки сквозных сценариев, а остальное закрывают уровнями ниже.

**Почему именно так.** Низкий уровень даёт точную локализацию (упал unit -- сразу видно, какой метод сломан) и мгновенный прогон, поэтому им покрывают логику массово. Высокий уровень проверяет систему целиком, но падает по куче причин и долго гоняется -- значит, его берут точечно, для критичных пользовательских путей.

```mermaid
graph TB
    subgraph Пирамида тестирования
        E2E["🔺 E2E / UI тесты<br/>Критичные сквозные пути"]
        INT["🔶 Интеграционные тесты<br/>Реальные границы"]
        UNIT["🟩 Unit-тесты<br/>Изолированная логика"]
    end

    UNIT --> INT --> E2E

    style E2E fill:#ff6b6b,color:#fff
    style INT fill:#ffa726,color:#fff
    style UNIT fill:#66bb6a,color:#fff
```

| Уровень | Распределение | Скорость | Стоимость поддержки | Примеры |
|---------|-----------|----------|--------------------| --------|
| `Unit` | Много | мс | Низкая | `JUnit 5`, `Mockito` |
| `Integration` | По значимым границам | секунды | Средняя | `Testcontainers`, `@SpringBootTest` |
| `E2E / UI` | Критичные пути | минуты | Высокая | `Selenium`, `Playwright` |

**Антипаттерн -- «перевёрнутая пирамида» (Ice Cream Cone):** много E2E-тестов и мало unit. Команда тестирует «как пользователь», но за это расплачивается медленным CI, постоянными flaky-падениями и дорогой поддержкой -- падающий E2E не говорит, что именно сломалось, и разбор каждого занимает время. По сути это обратная сторона той же логики: чем выше центр тяжести набора, тем дороже и нестабильнее он в эксплуатации.

Подробнее о каждом уровне -- в [вопросах по Unit Testing](unit-testing-interview.md) и [вопросах по Integration Testing](integration-testing-interview.md).

Пирамида подсказывает, на каком уровне дешевле получить нужный сигнал. Универсальных процентов для уровней нет. [Practical Test Pyramid](https://martinfowler.com/articles/practical-test-pyramid.html)

## Q3. Какие инструменты используются для автоматизации тестирования в Java?

```text
Java 21, раннер JUnit Jupiter уже настроен. Требуется подменить Java-интерфейс в unit-тесте, проверить HTTP-ответ запущенного API и повторить оплату в реальном браузере. Как распределить инструменты между тремя задачами?
```

В Java-экосистеме под каждый уровень тестирования и каждую задачу есть устоявшийся инструмент. Знать их полезно не как список, а как карту: что чем закрывается.

| Категория | Инструмент | Назначение |
|-----------|-----------|------------|
| Unit-тесты | `JUnit 5`, `TestNG` | Фреймворк для запуска тестов |
| Моки | `Mockito`, `WireMock` | Подмена зависимостей |
| API-тесты | `REST Assured` | HTTP-запросы и утверждения об ответе. `WebClient` может отправить запрос, а утверждения задаёт тест. |
| UI-тесты | `Selenium`, `Playwright` | Браузерная автоматизация |
| BDD | `Cucumber`, `JBehave` | Behaviour-Driven Development |
| Контейнеры | `Testcontainers` | Docker-контейнеры для тестов |
| Нагрузка | `JMeter`, `Gatling` | Performance testing |
| Contract | `Pact`, `Spring Cloud Contract` | Контрактное тестирование |
| Mutation | `PIT (pitest)` | Мутационное тестирование |
| Покрытие | `JaCoCo` | Code coverage |

```java
// build.gradle -- типичные зависимости для автоматизации
dependencies {
    // Unit и интеграционные тесты
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
    testImplementation 'org.testcontainers:junit-jupiter'
    testImplementation 'org.testcontainers:postgresql'

    // API-тестирование
    testImplementation 'io.rest-assured:rest-assured'
    testImplementation 'io.rest-assured:json-schema-validator'

    // UI-тестирование
    testImplementation 'org.seleniumhq.selenium:selenium-java'
    testImplementation 'io.github.bonigarcia:webdrivermanager'

    // BDD
    testImplementation 'io.cucumber:cucumber-java'
    testImplementation 'io.cucumber:cucumber-spring'

    // Мутационное тестирование
    pitest 'org.pitest:pitest-junit5-plugin'
}
```

## Q4. Как выбрать тесты для автоматизации?

```text
На первую итерацию хватает 6 часов. Проверка оплаты выполняется 5 раз в неделю по 12 минут, контракт стабилен, разработка теста занимает 4 часа. Оценка удобства нового макета нужна один раз и опирается на наблюдение за человеком. Какую проверку выбрать первой и по каким признакам?
```

Автоматизировать всё подряд -- ловушка: поддержка съест больше, чем сэкономит прогон. Выбор делают по нескольким критериям с весами -- так субъективное «давайте автоматизируем вот это» превращается в воспроизводимое решение.

| Критерий | Вес | Высокий приоритет | Низкий приоритет |
|----------|-----|-------------------|------------------|
| Частота выполнения | 30% | Каждый коммит | Раз в квартал |
| Бизнес-критичность | 25% | Оплата, авторизация | Настройки UI |
| Стабильность требований | 20% | Ядро системы | Экспериментальные фичи |
| Техническая сложность | 15% | Автоматизируемо | Нужен человек (UX) |
| Время ручного теста | 10% | > 10 мин | < 1 мин |

Веса в таблице иллюстративные. Частый запуск даёт больше возможностей сэкономить, но при выборе учитывают стоимость поддержки и цену пропущенного дефекта. В примере оплата экономит до часа ручного времени в неделю до учёта поддержки.

**Эмпирическое правило:** начинать с `happy path` критичных сценариев (максимум пользы при минимуме хрупкости), а граничные случаи добавлять потом, когда каркас уже стабилен. Подробнее о стратегии выбора -- в [Стратегии тестирования](test-strategies-interview.md).

## Q5. Как измерить ROI автоматизации тестирования?

```text
Период 12 недель, 10 прогонов в неделю. Ручной прогон занимает 15 минут, час работы стоит 2 000 ₽. Автоматизация требует 12 часов разработки и 6 часов поддержки за период. Каждый автопрогон стоит 50 ₽. Других расходов нет. База ROI за период равна всем расходам на автоматизацию. Каковы чистая экономия и ROI за 12 недель?
```

ROI сравнивает экономию и затраты за один период. Точка окупаемости отвечает на отдельный вопрос: когда накопленная экономия впервые покроет накопленные затраты.

**Формула ROI:**

```
ROI = (Экономия - Затраты) / Затраты × 100%

Экономия = Время_ручного_прогона_в_часах × Число_прогонов × Стоимость_часа
Затраты = Разработка + Поддержка + Инструменты + Число_прогонов × Цена_автопрогона
```

В примере 120 прогонов стоят вручную 60 000 ₽. Автоматизация обходится в 24 000 ₽ разработки, 12 000 ₽ поддержки и 6 000 ₽ прогонов. Чистая экономия за период равна 18 000 ₽, ROI около 42,9%. Неделю окупаемости нельзя точно вывести без графика расходов на поддержку. Дополнительно полезно следить за четырьмя метриками:
При нулевой стоимости автоматизации ROI по этой формуле не определён. Денежную экономию по-прежнему можно посчитать.

- **Test Automation Rate** -- доля автоматизированных тестов от всего набора; показывает, насколько вы ушли от ручной регрессии.
- **Defect Detection Rate** -- доля дефектов, пойманных автотестами; отвечает на вопрос, реально ли тесты ловят баги, а не просто «зеленеют».
- **Execution Time Savings** -- насколько сократилось время регрессии; прямой денежный выигрыш.
- **Cost per Defect** -- сколько стоит найти один баг; помогает сравнить эффективность автоматизации с ручным поиском.

## Q6. (!) Какие паттерны используются в автоматизации тестирования?

```text
Тесты checkout дублируют локаторы формы. Одна и та же шапка есть на трёх страницах. Проверка цены выполняется по 20 строкам входов с одинаковыми шагами. Какие паттерны использовать для каждой из трёх задач?
```

```mermaid
flowchart LR
    A[Дубли локаторов формы] ~~~ B[Общая шапка трёх страниц] ~~~ C[20 строк входов для расчёта]
```

Паттерны автоматизации решают одну общую проблему -- хрупкость и дублирование. Без них тест напрямую дёргает локаторы и данные, и при любом изменении UI или схемы приходится править десятки тестов. Паттерны вводят слой абстракции: тест говорит «что сделать», а как именно -- скрыто в отдельном объекте.

| Паттерн | Описание | Когда использовать |
|---------|---------|-------------------|
| `Page Object Model` | Инкапсуляция UI-страницы в объект | UI-тесты |
| `Page Factory` | Инициализация элементов через аннотации | `Selenium` с `@FindBy` |
| `Screenplay` | Actor-centric модель | Сложные user journey |
| `Builder` | Создание тестовых данных | Любые тесты |
| `Data-Driven` | Параметризация тестов данными | Много входных комбинаций |
| `Keyword-Driven` | Действия как ключевые слова | BDD, нетехнические стейкхолдеры |
| `Component Object` | Переиспользуемые UI-компоненты | Header, footer, навигация |

```mermaid
graph LR
    subgraph Архитектура тестового фреймворка
        TEST[Тестовый класс] --> PO[Page Objects]
        TEST --> API[API Client]
        TEST --> DATA[Test Data Builder]
        PO --> DRIVER[WebDriver]
        API --> REST[REST Assured]
        DATA --> DB[(БД / Fixtures)]
        DRIVER --> BROWSER[Браузер]
    end
```

## Q7. (!) Как работает Selenium WebDriver?

```text
Selenium Java 4.25, локальный ChromeDriver, W3C WebDriver Classic.
Сессия s1 уже создана, кнопка login присутствует в DOM. Тест выполняет findElement(By.id("login")), затем вызывает click() на возвращённом объекте. Кто находит элемент, что возвращается в Java и как следующий вызов указывает на тот же элемент?
```

```mermaid
sequenceDiagram
    participant T as Java-тест
    participant D as ChromeDriver
    participant B as Chrome
    Note over T,B: Сессия s1, кнопка login уже в DOM
    Note over T: findElement, затем click на результате
```

`Selenium WebDriver` управляет реальным браузером так, будто это делает человек: открывает страницы, ищет элементы, кликает, вводит текст. Ключевая идея -- он не лезет в браузер напрямую, а общается с ним через **нативный драйвер** (`ChromeDriver`, `GeckoDriver`) по стандартному протоколу `W3C WebDriver`.

**Почему через драйвер, а не напрямую.** Каждый браузер устроен по-своему, но протокол `W3C WebDriver` един для всех. Ваш Java-код шлёт драйверу обычные HTTP-команды («найди элемент по id», «кликни»), драйвер переводит их в команды конкретного браузера и возвращает результат в JSON. Благодаря этому один и тот же тест работает в Chrome, Firefox и Edge -- меняется только драйвер. Платой за такую развязку становится сетевой round-trip на каждое действие, отсюда и относительная медлительность Selenium.

```mermaid
sequenceDiagram
    participant Test as Тест (Java)
    participant Driver as WebDriver API
    participant Browser as ChromeDriver
    participant Page as Браузер

    Test->>Driver: findElement(By.id("login"))
    Driver->>Browser: HTTP POST /session/{sessionId}/element
    Browser->>Page: Найти элемент в DOM
    Page-->>Browser: Element ID
    Browser-->>Driver: JSON Response
    Driver-->>Test: WebElement
    Test->>Driver: element.click()
    Driver->>Browser: HTTP POST /session/{sessionId}/element/{elementId}/click
    Browser->>Page: Клик по элементу
    Browser-->>Driver: Ответ команды
```

```java
// Базовый пример Selenium-теста с JUnit 5
class LoginSeleniumTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    void shouldLoginSuccessfully() {
        driver.get("http://localhost:8080/login");

        driver.findElement(By.id("email")).sendKeys("user@example.com");
        driver.findElement(By.id("password")).sendKeys("secret");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlContains("/dashboard"));

        String welcome = driver.findElement(By.className("welcome")).getText();
        assertEquals("Welcome, User!", welcome);
    }
}
```

В примере Selenium Manager может найти драйвер, если он явно не задан. В протоколе Classic результат поиска содержит ссылку на элемент в текущей сессии. `WebElement` хранит её для следующей команды. WebDriver BiDi использует отдельный транспорт. [W3C WebDriver](https://www.w3.org/TR/webdriver2/#elements) · [Selenium Manager](https://www.selenium.dev/documentation/selenium_manager/)

## Q8. Какие стратегии поиска элементов есть в Selenium?

```text
Selenium 4.25. На странице есть ссылка <a class="cta">Продолжить</a> и кнопка <button class="cta" data-testid="checkout-next">Продолжить</button>. Тесту нужна кнопка. Текст, классы и вложенность могут измениться, data-testid закреплён в контракте UI. Как найти кнопку?
```

Тест общается со страницей через локаторы -- способы указать, какой именно элемент нужен. От выбора локатора напрямую зависит, переживёт ли тест редизайн: завязка на структуру вёрстки ломается при любом изменении DOM, а завязка на стабильный идентификатор -- нет.

| Локатор | Пример | От чего зависит устойчивость |
|---------|--------|-----------------------------|
| By.id() | By.id("login-btn") | Стабильный уникальный id |
| By.name() | By.name("email") | Стабильное имя, уникальное в области поиска |
| By.cssSelector() | By.cssSelector("[data-testid='submit']") | Контракт атрибута или структуры |
| By.xpath() | By.xpath("//div[@class='msg']") | Зависимости выражения от DOM |
| By.linkText() | By.linkText("Sign Up") | Текст ссылки и локализация |
| By.className() | By.className("error") | Отдельный стабильный токен класса |

**Рекомендации по локаторам** (от самого устойчивого к самому хрупкому):
1. Предпочитать `id` и `data-testid` -- это явные «якоря для тестов», их редактор вёрстки не трогает при рефакторинге.
2. Избегать XPath с абсолютными путями (`/html/body/div[2]/...`) -- они ломаются от вставки одного лишнего `<div>`.
3. Где можно, использовать CSS-селекторы для простых выражений. Их устойчивость зависит от того, какие признаки они используют.
4. Если стабильных идентификаторов нет, договориться с фронтендом добавить `data-testid` специально для тестов -- это дешевле, чем чинить локаторы после каждого релиза.

```java
// Четыре способа адресации в учебном DOM
WebElement byId       = driver.findElement(By.id("submit-btn"));
WebElement byTestId   = driver.findElement(By.cssSelector("[data-testid='submit']")); // 2. data-testid
WebElement byCss      = driver.findElement(By.cssSelector("form .btn-primary"));
WebElement byXpath    = driver.findElement(By.xpath("//button[text()='Submit']"));
```

## Q9. (!) Что такое Page Object Model?

```text
В 12 Selenium-тестах продублированы локаторы формы входа. После изменения DOM требуется обновить их в одном месте. Успешный сценарий проверяет приветствие на dashboard, негативный проверяет ошибку на странице логина. Где разместить действия формы и проверки результата?
```

`Page Object Model` (`POM`) -- паттерн, где каждая страница (или её логическая часть) -- это отдельный класс. Локаторы и низкоуровневые действия спрятаны внутри, а тест дёргает осмысленные методы вроде `loginAs(email, password)`, а не `findElement(...).click()`.

**В чём смысл.** Локатор кнопки логина живёт ровно в одном месте. Поменяли вёрстку -- правите один Page Object, и все тесты, что им пользуются, продолжают работать без изменений. Это разделение ответственности: тест описывает *что* проверяем, Page Object знает *как* это сделать на конкретной странице.

**Плюсы:** меньше дублирования, дешевле поддержка (UI поменялся -- правим один класс, а не десятки тестов), тест читается как сценарий.

```java
// BasePage -- общие методы для всех страниц
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.clear();
        el.sendKeys(text);
    }

    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
}

// LoginPage -- Page Object для страницы логина
public class LoginPage extends BasePage {
    private static final By EMAIL    = By.id("email");
    private static final By PASSWORD = By.id("password");
    private static final By SUBMIT   = By.id("login-button");
    private static final By ERROR    = By.className("error-message");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void submit(String email, String password) {
        type(EMAIL, email);
        type(PASSWORD, password);
        click(SUBMIT);
    }

    public DashboardPage loginAs(String email, String password) {
        submit(email, password);
        return new DashboardPage(driver);
    }

    public String getError() {
        return getText(ERROR);
    }
}

// Тест -- чистый и читаемый
@Test
void shouldLoginSuccessfully() {
    LoginPage loginPage = new LoginPage(driver);
    DashboardPage dashboard = loginPage.loginAs("user@example.com", "secret");
    assertTrue(dashboard.isWelcomeDisplayed());
}

@Test
void shouldRejectWrongPassword() {
    LoginPage login = new LoginPage(driver);
    login.submit("user@example.com", "wrong");
    assertEquals("Неверный пароль", login.getError());
}
```

В Selenium 4.25 `PageFactory` может создавать прокси полей `WebElement`. По умолчанию элемент ищется при обращении к прокси. С `@CacheLookup` сохраняется ссылка, которая станет stale после замены узла. Явное ожидание можно задать отдельно, в том числе по `By`. [PageFactory, Selenium 4.25](https://github.com/SeleniumHQ/selenium/blob/selenium-4.25.0/java/src/org/openqa/selenium/support/PageFactory.java)

## Q10. Чем отличаются implicit, explicit и fluent waits в Selenium?

```text
Selenium Java 4.25. В текущем документе кнопка #submit появляется через 1 с, видима сразу и получает enabled через 4 с. Клику нужен видимый активный элемент. Сравните implicit wait 8 с с отдельным ожиданием готовности 8 с при implicit = 0. Где можно задать период опроса и перечень игнорируемых исключений?
```

Главная причина flaky UI-тестов -- тест проверяет элемент раньше, чем браузер успел его отрисовать. Ожидания (waits) решают эту проблему: вместо «проверить прямо сейчас» тест говорит «дождись нужного состояния, потом проверяй». Implicit wait задаёт таймаут поиска в сессии. Explicit wait опрашивает выбранное условие. В Java `WebDriverWait` наследуется от `FluentWait<WebDriver>`.

| Тип | Scope | Поведение | Когда использовать |
|-----|-------|----------|-------------------|
| `Implicit Wait` | Глобальный | Ждёт появления элемента в DOM | Простые случаи |
| `Explicit Wait` | Точечный | Ждёт конкретного условия | Динамический контент |
| `FluentWait<T>` | Точечный | Реализация explicit wait с настраиваемыми polling и исключениями | Сложные условия |

```java
// Implicit wait -- устанавливается один раз
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

// Отдельный пример: отключаем implicit и ждём выбранного условия
driver.manage().timeouts().implicitlyWait(Duration.ZERO);
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));

// Fluent wait -- полная настройка
Wait<WebDriver> fluentWait = new FluentWait<>(driver)
    .withTimeout(Duration.ofSeconds(30))
    .pollingEvery(Duration.ofMillis(500))
    .ignoring(NoSuchElementException.class)
    .ignoring(StaleElementReferenceException.class);

WebElement element = fluentWait.until(d -> d.findElement(By.id("dynamic-content")));
```

В сценарии поиск вернёт видимую кнопку примерно через 1 с, когда она ещё выключена. `elementToBeClickable` продолжит опрос до видимости и enabled, примерно до 4 с. Это условие само по себе не гарантирует отсутствие перекрывающего элемента. Смешивание ожиданий затрудняет прогноз таймаута: каждый вызов поиска внутри условия может ждать отдельно. [Selenium Waiting Strategies](https://www.selenium.dev/documentation/webdriver/waits/)

## Q11. Что такое Selenium Grid и как он работает?

```text
В Selenium Grid 4 единственный слот Chrome занят, у Firefox есть свободный слот. Новый RemoteWebDriver запрашивает Chrome, очередь по времени ещё не истекла. Что произойдёт с запросом создания сессии и куда идут команды уже открытой сессии?
```

```mermaid
flowchart LR
    R[Новый запрос Chrome] ~~~ C[Chrome: единственный слот занят] ~~~ F[Firefox: слот свободен]
```

Selenium Grid 4 размещает браузерные сессии на Nodes. В режиме Hub + Node Hub объединяет Router, Distributor, Session Map, New Session Queue и Event Bus. Запрос на новую сессию ждёт совместимого слота в пределах таймаута очереди. Router направляет команды имеющейся сессии к Node через Session Map. Параллельные запросы на создание сессий должен отправить тестовый раннер. [Grid Components](https://www.selenium.dev/documentation/grid/components/)

```mermaid
graph LR
    subgraph Selenium Grid 4
        HUB[Router / Hub]
        N1[Node: Chrome]
        N2[Node: Firefox]
        N3[Node: Edge]
    end

    TEST1[Тест 1] --> HUB
    TEST2[Тест 2] --> HUB
    TEST3[Тест 3] --> HUB
    HUB --> N1
    HUB --> N2
    HUB --> N3
```

```java
// Подключение к Selenium Grid
ChromeOptions options = new ChromeOptions();
options.addArguments("--headless");

WebDriver driver = new RemoteWebDriver(
    URI.create("http://selenium-hub:4444").toURL(), options);
```

```yaml
# docker-compose.yml для Selenium Grid
services:
  selenium-hub:
    image: selenium/hub:4.25.0-20240922
    ports: ["4444:4444"]

  chrome-node:
    image: selenium/node-chrome:4.25.0-20240922
    depends_on: [selenium-hub]
    environment:
      - SE_EVENT_BUS_HOST=selenium-hub
      - SE_EVENT_BUS_PUBLISH_PORT=4442
      - SE_EVENT_BUS_SUBSCRIBE_PORT=4443
      - SE_NODE_MAX_SESSIONS=1
```

## Q12. Чем Playwright отличается от Selenium?

```text
Selenium Java 4.25 и Playwright Java 1.48. В стандартной конфигурации кнопка в DOM видима и активна, но перекрыта баннером до окончания анимации. Тест вызывает click() без явных ожиданий. Какие гарантии даёт каждый инструмент и кто обеспечивает отдельное ожидание конечного текста заказа?
```

Selenium 4 использует WebDriver Classic для стандартных команд и может использовать BiDi для поддерживаемых возможностей. В Java Playwright клиент работает через драйвер Playwright; actionability зависит от конкретного действия. Например, обычный `Locator.click()` ждёт видимость, стабильность, enabled и возможность получить события. Для конечного текста используют повторяемый assert. [Playwright Java Actionability](https://playwright.dev/java/docs/actionability)

| Аспект | `Selenium` | `Playwright` |
|--------|-----------|-------------|
| Протокол | WebDriver Classic / BiDi | Протокол Playwright между клиентом и драйвером |
| Auto-wait | Для готовности приложения задают условие явно | Проверки действий и повторяемые web assertions |
| Параллелизм | Раннер и отдельные сессии, Grid размещает браузеры | Раннер и отдельные `BrowserContext`; Java API требует ограничения доступа между потоками |
| Скриншоты/видео | Ручная настройка | Из коробки |
| Network Interception | Зависит от поддержки WebDriver BiDi / CDP | `Page.route()` с ограничениями API |
| Браузеры | Chrome, Firefox, Edge, Safari при подходящем драйвере | Chromium, Firefox, WebKit; WebKit здесь не установленный Safari |

```java
// Playwright Java 1.48
try (Playwright pw = Playwright.create()) {
    Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
    Page page = browser.newPage();

    page.navigate("http://localhost:8080/login");
    page.fill("#email", "user@example.com");
    page.fill("#password", "secret");
    page.click("button[type='submit']");

    // Auto-wait: Playwright ждёт сам
    assertThat(page.locator(".welcome")).hasText("Welcome, User!");
}
```

В условии Playwright ждёт, пока баннер перестанет перехватывать события, в пределах таймаута. Команда Selenium Classic может вернуть `ElementClickInterceptedException`, если центр кнопки всё ещё перекрыт. В обоих тестах итоговый текст заказа нужно проверять отдельным ожидающим условием или утверждением. [WebDriver Element Click](https://www.w3.org/TR/webdriver2/#element-click)

## Q13. Как работать с JavaScript-алертами и iframe в Selenium?

```text
Selenium 4.25. В верхнем документе есть iframe id=payment. В нём кнопка id=confirm, которая открывает JS confirm. После принятия диалога нужен #receipt в верхнем документе. Других кадров и окон нет. В каком порядке выполнить действия и переключения?
```

Алерты, iframe и новые окна -- это контексты вне обычного DOM текущей страницы, поэтому `findElement` их «не видит». С ними работают через явное переключение контекста (`switchTo()`): сначала переходим в нужный контекст, делаем действие, затем обязательно возвращаемся обратно -- иначе следующие шаги теста будут искать элементы не там.

- **Алерт** -- браузерное модальное окно поверх страницы; перехватывается через `switchTo().alert()`.
- **iframe** -- вложенный документ со своим DOM; пока не переключились внутрь, его элементы недоступны.
- **Новое окно/вкладка** -- отдельный контекст; идентифицируется по window handle.

```java
// Работа с алертами
driver.findElement(By.id("alert-trigger")).click();
Alert alert = driver.switchTo().alert();
String text = alert.getText();    // Прочитать текст
alert.accept();                    // Нажать OK
// alert.dismiss();                // Нажать Cancel
// alert.sendKeys("input");       // Ввести текст (prompt)

// Работа с iframe
driver.switchTo().frame(driver.findElement(By.id("my-iframe")));
// Альтернативы для того же кадра: frame("frame-name") или frame(0)
// из родительского документа. Эти три варианта не выполняют подряд.
// Действия внутри iframe...
driver.switchTo().defaultContent();               // Вернуться в основной документ

// Работа с несколькими окнами/вкладками
String mainWindow = driver.getWindowHandle();
driver.findElement(By.linkText("Open new tab")).click();
for (String handle : driver.getWindowHandles()) {
    if (!handle.equals(mainWindow)) {
        driver.switchTo().window(handle);
        break;
    }
}
```

Для условия сначала выбирают кадр `payment`, затем кликают его кнопку. При асинхронном появлении диалога дожидаются `alertIsPresent()`, принимают его, возвращаются через `defaultContent()` и проверяют `receipt`. [Selenium Frames](https://www.selenium.dev/documentation/webdriver/interactions/frames/) · [Alerts](https://www.selenium.dev/documentation/webdriver/interactions/alerts/)

## Q14. (!) Как автоматизировать API-тестирование с REST Assured?

```text
Локальный REST API принимает POST /api/users. Для уникального email договор требует 201, id в виде непустой строки и тот же email в JSON. Для неправильного формата email договор требует 400 и единственную запись в errors с code = INVALID_EMAIL. Каждый тест получает чистую фикстуру, имя John Doe допустимо. Как построить два теста REST Assured и какие наблюдения нужны?
```

`REST Assured` -- Java-библиотека для тестирования REST API. Её сила -- читаемый fluent-синтаксис в стиле `Given-When-Then`: `given` описывает запрос (заголовки, тело), `when` -- действие (HTTP-метод и путь), `then` -- проверки ответа (статус, поля JSON). Тест читается почти как обычная спецификация, без ручной возни с `HttpClient` и парсингом JSON.

**Зачем API-тесты вообще.** Они находятся посередине пирамиды: дешевле и стабильнее E2E (нет браузера), но проверяют реальный сетевой контракт, а не изолированный метод. Если бизнес-логика живёт за HTTP, API-тесты дают максимум уверенности на единицу затрат.

```java
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class UserApiTest {

    @LocalServerPort
    int port;

    private RequestSpecification request() {
        return given().baseUri("http://localhost").port(port).basePath("/api");
    }

    @Test
    void shouldCreateUser() {
        request()
            .contentType(ContentType.JSON)
            .body("""
                {"email": "john@example.com", "name": "John Doe"}
            """)
        .when()
            .post("/users")
        .then()
            .statusCode(201)
            .body("id", isA(String.class))
            .body("id", not(emptyString()))
            .body("email", equalTo("john@example.com"));
    }

    @Test
    void shouldReturnValidationError() {
        request()
            .contentType(ContentType.JSON)
            .body("""
                {"email": "invalid", "name": "John Doe"}
            """)
        .when()
            .post("/users")
        .then()
            .statusCode(400)
            .body("errors.code", contains("INVALID_EMAIL"));
    }

    @Test
    void shouldAuthenticateAndAccessProtected() {
        // Получаем токен
        String token = request()
            .contentType(ContentType.JSON)
            .body("""
                {"username": "admin", "password": "admin123"}
            """)
        .when()
            .post("/auth/login")
        .then()
            .statusCode(200)
            .extract().path("token");

        // Используем токен
        request()
            .header("Authorization", "Bearer " + token)
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .body("size()", greaterThan(0));
    }
}
```

В REST Assured 5.5.0 здесь использованы матчеры Hamcrest. Проверка типа вместе с `not(emptyString())` отсекает `null`, число и пустую строку. Список кодов должен совпасть целиком. Ответ 400 с `DUPLICATE_EMAIL` провалит тест. Для отдельного теста авторизации локальная фикстура заранее создаёт тестовую учётную запись и непустой список пользователей.

Также можно использовать `RestAssuredMockMvc` для тестирования контроллеров без запуска сервера -- подробнее на [Baeldung](https://www.baeldung.com/spring-mock-mvc-rest-assured).

## Q15. Как валидировать JSON Schema в API-тестах?

```text
REST Assured 5.5.0 с json-schema-validator, схема Draft 4. Ответ 200: {"id":7,"email":"alice@example.test","debug":true}. Обязательны integer id и string email; дополнительные поля запрещены. Бизнес-правило требует, чтобы id пользователя совпал с id из запроса GET /api/users/8. Что установит проверка схемы и что надо проверить отдельно?
```

Проверять каждое поле ответа по отдельности (`body("id", ...).body("email", ...)`) утомительно и неполно: легко забыть поле или пропустить, что сервис вернул лишнее. `JSON Schema Validation` проверяет структуру ответа целиком против одного объявленного контракта -- какие поля обязательны, каких типов, в каком формате. Это превращает «проверю пару полей» в «гарантирую, что весь ответ соответствует схеме».

```java
// Файл: src/test/resources/schemas/user-schema.json
/*
{
  "$schema": "http://json-schema.org/draft-04/schema#",
  "type": "object",
  "required": ["id", "email", "name"],
  "additionalProperties": false,
  "properties": {
    "id":    { "type": "integer" },
    "email": { "type": "string", "format": "email" },
    "name":  { "type": "string", "minLength": 1 }
  }
}
*/

@Test
void shouldMatchUserSchema() {
    given()
        .header("Authorization", "Bearer " + token)
    .when()
        .get("/api/users/1")
    .then()
        .statusCode(200)
        .body(matchesJsonSchemaInClasspath("schemas/user-schema.json"));
}
```

Это особенно важно в [микросервисной архитектуре](../architecture/microservices-interview.md), где API-контракты являются границами между сервисами.

Для условия с `debug` достаточно запрета дополнительных свойств, чтобы схема отклонила тело. В листинге разбора договор также требует `name`. Проверку значения идентификатора и HTTP-статуса задают отдельно. Семантика `format` зависит от валидатора и настройки. REST Assured 5.5.0 использует библиотеку fge с поддержкой Draft 4. [REST Assured JSON Schema Validation](https://github.com/rest-assured/rest-assured/wiki/Usage#json-schema-validation)

## Q16. Что такое Contract Testing и зачем он нужен?

```text
Pact JVM 4.6. OrderService читает числовой id и строковый name из ответа UserService. Consumer-тест с прежним pact зелёный, кандидат provider вернул fullName вместо name. На каком этапе обнаружится проблема и какой результат нужен для допуска этой пары версий?
```

```mermaid
flowchart LR
    C[Consumer читает id и name] --- P[Кандидат provider вернул id и fullName]
    G[Consumer-тест с прежним pact зелёный] ~~~ C
```

`Contract Testing` проверяет, что два сервиса -- **consumer** (кто зовёт API) и **provider** (кто его предоставляет) -- по-прежнему понимают друг друга. Проблема, которую он решает: provider молча меняет ответ (переименовал поле, поменял тип), consumer об этом не знает, и всё ломается уже в проде. Полноценный E2E поймал бы это, но он медленный и требует поднимать оба сервиса сразу.

**Как это обходится.** Consumer записывает свои ожидания в pact-файл («когда я запрошу `/users/123`, жду такой-то ответ»), а provider потом отдельно проверяет, что реально умеет так отвечать. Consumer-тест проверяет потребителя на тестовом взаимодействии. Верификация проверяет реализацию provider против опубликованных взаимодействий. Для выпуска нужен результат проверки конкретной пары версий. Контракт покрывает только объявленные взаимодействия. Основные инструменты -- `Pact` и `Spring Cloud Contract`.

```mermaid
graph LR
    subgraph Contract Testing Flow
        CONSUMER[Consumer<br/>Order Service] -->|Генерирует pact-файл| PACT[(Pact Broker)]
        PACT -->|Верифицирует контракт| PROVIDER[Provider<br/>User Service]
    end
```

```java
// Consumer-тест (Order Service) -- определяет ожидания
@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "UserService")
class OrderServiceContractTest {

    @Pact(consumer = "OrderService")
    RequestResponsePact getUserPact(PactDslWithProvider builder) {
        return builder
            .given("User 123 exists")
            .uponReceiving("get user by id")
                .path("/api/users/123").method("GET")
            .willRespondWith()
                .status(200)
                .body(new PactDslJsonBody()
                    .integerType("id", 123)
                    .stringType("name", "John"))
            .toPact();
    }

    @Test
    @PactTestFor(pactMethod = "getUserPact")
    void shouldGetUser(MockServer mockServer) {
        UserClient client = new UserClient(mockServer.getUrl());
        User user = client.getUser(123L);
        assertEquals("John", user.getName());
    }
}
```

В примере provider verification отклонит кандидата, если обязательный `name` исчез из ответа. Consumer-тест с мок-сервером на старом pact не проверяет новую версию provider. [Pact JVM, JUnit 5 Consumer](https://docs.pact.io/implementation_guides/jvm/consumer/junit5)

## Q17. Как тестировать аутентификацию и авторизацию в API?

```text
Изолированный HTTP fixture, тестовый issuer и синтетические данные. Один GET /reports/demo требует scope reports:read. Клиенты: без токена, с истёкшим токеном, с действительным токеном без scope и с действительным токеном с нужным scope. Контракт OAuth Bearer по RFC 6750. Как отличить отказы аутентификации и авторизации и проверить разрешённый случай?
```

Фикстура проверяет контракт защищённого ресурса. Для OAuth Bearer отсутствие токена и недействительный токен приводят к `401` с Bearer challenge; для истёкшего токена ожидается `invalid_token`. Недостаточный scope у действительного токена приводит к `403`, в описанном контракте с `insufficient_scope`. Для правил доступа к конкретному объекту код отказа задаёт API: например, политика может скрывать существование записи ответом `404`. [RFC 6750, §3.1](https://www.rfc-editor.org/rfc/rfc6750#section-3.1)

```java
// BaseApiFixture запускает локальный сервер с тестовым issuer и часами.
class ReportsAuthTest extends BaseApiFixture {
    @Test
    void enforcesReadScope() {
        var expired = fixture.expiredReadToken();
        var missingScope = fixture.validTokenWithoutReadScope();
        var permitted = fixture.validReadToken();

        given().baseUri(fixture.baseUrl())
            .get("/reports/demo").then().statusCode(401)
            .header("WWW-Authenticate", startsWith("Bearer"));

        given().baseUri(fixture.baseUrl()).auth().oauth2(expired)
            .get("/reports/demo").then().statusCode(401)
            .header("WWW-Authenticate", containsString("invalid_token"));

        given().baseUri(fixture.baseUrl()).auth().oauth2(missingScope)
            .get("/reports/demo").then().statusCode(403)
            .header("WWW-Authenticate", containsString("insufficient_scope"));

        given().baseUri(fixture.baseUrl()).auth().oauth2(permitted)
            .get("/reports/demo").then().statusCode(200)
            .body("id", equalTo("demo"));
    }
}
```

Подробнее об OAuth2/JWT -- в [Паттерны аутентификации и авторизации](../security/authentication-authorization-patterns-interview.md).

## Q18. (!) Что такое Testcontainers и как их использовать?

```text
JUnit Jupiter, Testcontainers Java 1.20 и PostgreSQL 16. Два последовательных метода одного класса используют один static @Container; первый сохраняет строку. Spring Boot 3.3 подключается по динамическому адресу. Когда живёт контейнер и какие условия нужны, чтобы второй метод стартовал с чистыми данными?
```

`Testcontainers` поднимает настоящие зависимости (PostgreSQL, Kafka, Redis) в Docker-контейнерах прямо из теста и гасит их по завершении. Проблема, которую он закрывает: раньше интеграционные тесты гоняли на встроенной H2 или ручном локальном Postgres. H2 ведёт себя не как боевая БД (другой SQL-диалект, нет нужных типов), а ручная установка порождает «works on my machine» -- у разработчика тест зелёный, в CI красный.

**Почему это лучше.** Реальный движок выявляет различия диалекта и миграций. Нужна доступная Docker-совместимая среда. С JUnit Jupiter статическое поле `@Container` живёт на уровне класса, нестатическое поле обрабатывается для каждого метода. Общий контейнер сохраняет данные между методами, поэтому очистка, отдельные данные или надлежащий откат нужны отдельно. Расширение JUnit документирует поддержку последовательного исполнения. [Testcontainers Jupiter](https://java.testcontainers.org/test_framework_integration/junit_5/)

```java
@SpringBootTest
@Testcontainers
class UserRepositoryIntegrationTest {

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
    private UserRepository userRepository;

    @Test
    void shouldSaveAndFindUser() {
        User user = new User("john@example.com", "John Doe");
        userRepository.save(user);

        Optional<User> found = userRepository.findByEmail("john@example.com");
        assertTrue(found.isPresent());
        assertEquals("John Doe", found.get().getName());
    }
}
```

**Spring Boot 3.1+** упрощает подключение через `@ServiceConnection`: с зависимостью `spring-boot-testcontainers` аннотация создаёт connection details для поддерживаемого типа контейнера. Для примера PostgreSQL они заменяют ручную настройку свойств datasource. [Spring Boot 3.3 Testcontainers](https://docs.spring.io/spring-boot/3.3/reference/testing/testcontainers.html)

```java
@Container
@ServiceConnection
static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16");
// @DynamicPropertySource больше не нужен!
```

Подробнее об интеграционном тестировании -- в [Integration Testing](integration-testing-interview.md).

## Q19. Как организовать тестовые данные?

```text
Два CI-воркера используют общую PostgreSQL БД. Оба создают пользователя с уникальным email и затем меняют его роль. Тесты должны проходить в любом порядке, значения для расследования падения должны быть воспроизводимы. Как создавать и удалять данные?
```

Откуда тест берёт данные -- вопрос его читаемости и устойчивости. Хардкод объектов прямо в тесте раздувает его и прячет смысл за шумом; общая «золотая» БД на все тесты создаёт скрытые зависимости между ними. Поэтому выбирают стратегию под тип теста.

| Стратегия | Описание | Когда использовать |
|-----------|---------|-------------------|
| `Builder` | Программное создание объектов | Unit-тесты, фикстуры |
| `@Sql` | SQL-скрипты перед тестом | Интеграционные тесты с БД |
| `Faker` | Генерация случайных данных | Нагрузочные тесты, fuzzing |
| `Fixtures` (JSON/YAML) | Фиксированные наборы | Стабильные сценарии |

```java
// Test Data Builder -- чистый и гибкий
public class TestUserBuilder {
    private String email = "user@example.com";
    private String name = "John Doe";
    private Role role = Role.USER;

    public static TestUserBuilder aUser() { return new TestUserBuilder(); }

    public TestUserBuilder withEmail(String email) { this.email = email; return this; }
    public TestUserBuilder admin() { this.role = Role.ADMIN; return this; }

    public User build() { return new User(email, name, role); }
}

// Использование в тесте
@Test
void shouldAllowAdminAccess() {
    User admin = TestUserBuilder.aUser().admin().withEmail("admin@example.com").build();
    userRepository.save(admin);
    // ...
}
```

```java
// @Sql -- загрузка данных из файла
@SpringBootTest
@Sql(scripts = "/test-data/users.sql", executionPhase = BEFORE_TEST_METHOD)
@Sql(scripts = "/test-data/cleanup.sql", executionPhase = AFTER_TEST_METHOD)
class UserServiceIntegrationTest {
    // тестовые данные загружены из SQL-файлов
}
```

При общей БД используйте идентификатор прогона и теста в email. В отчёте сохраняйте этот идентификатор или seed генератора. Очистка должна затрагивать только данные своего запуска. Откат транзакции теста применим, когда записи действительно сделаны в этой транзакции.

## Q20. Что такое WireMock и когда его использовать?

```text
WireMock 3 запускается локально. Java HTTP-клиент обращается к платёжному endpoint, read timeout 250 мс, по контракту клиент делает один POST /api/payments без повторов, а таймаут чтения преобразует в PaymentTimeoutException. В одном тесте сервер должен ответить 200 с идентификатором платежа, в другом первые байты задержаны на 800 мс. Что проверить на каждом прогоне?
```

`WireMock` -- это HTTP-сервер-заглушка: он поднимается на локальном порту и отвечает на запросы так, как вы запрограммировали. Нужен, когда тест зависит от внешнего API (платёжный шлюз, SMS-сервис, сторонний REST), который дёргать в тестах нельзя -- он платный, нестабильный или просто недоступен в CI.

**Чем отличается от Mockito.** Mockito подменяет Java-объект внутри JVM, а WireMock подменяет настоящий сетевой endpoint. Это даёт честную проверку всего HTTP-слоя вашего клиента -- сериализацию, заголовки, обработку таймаутов и кодов ошибок. Главная польза -- именно моделирование «плохой погоды»: таймаут, `500`, битый JSON. Такие сценарии в реальном внешнем API воспроизвести почти невозможно, а в WireMock это пара строк.

```java
// Свойства клиента: endpoint http://localhost:8089, read timeout 250 мс,
// один изолированный тестовый процесс, повторы отключены.
@SpringBootTest
@WireMockTest(httpPort = 8089)
class PaymentServiceTest {

    @Autowired
    private PaymentService paymentService;

    @Test
    void shouldProcessPaymentSuccessfully() {
        // Настраиваем заглушку внешнего API
        stubFor(post(urlPathEqualTo("/api/payments"))
            .withRequestBody(matchingJsonPath("$.amount"))
            .willReturn(aResponse()
                .withStatus(200)
                .withHeader("Content-Type", "application/json")
                .withBody("""
                    {"transactionId": "TX-123", "status": "SUCCESS"}
                """)));

        PaymentResult result = paymentService.processPayment(new BigDecimal("99.99"), "USD");

        assertEquals("TX-123", result.getTransactionId());
        assertEquals("SUCCESS", result.getStatus());
        verify(exactly(1), postRequestedFor(urlPathEqualTo("/api/payments")));
    }

    @Test
    void shouldHandlePaymentGatewayTimeout() {
        stubFor(post(urlPathEqualTo("/api/payments"))
            .willReturn(aResponse()
                .withFixedDelay(800)
                .withStatus(200)));

        assertThrows(PaymentTimeoutException.class,
            () -> paymentService.processPayment(new BigDecimal("99.99"), "USD"));
        verify(exactly(1), postRequestedFor(urlPathEqualTo("/api/payments")));
    }
}
```

Фиксированная задержка WireMock моделирует медленный ответ. Клиентское исключение зависит от настроенного таймаута и преобразования ошибок в `PaymentService`. При параллельном запуске используйте отдельный порт и передавайте фактический base URL клиенту. [WireMock Jupiter](https://wiremock.org/docs/junit-jupiter/) · [Simulating Faults](https://wiremock.org/docs/simulating-faults/)

Журнал WireMock включён и очищается между тестами. Все попытки завершаются до возврата из клиента. Два запроса с одинаковым таймаутом дали бы то же исключение, но нарушили бы проверку числа POST. Время выполнения всего теста на CI может превышать 250 мс.

## Q21. Что такое Data-Driven Testing?

```text
JUnit Jupiter 5.11. Проверка email использует один и тот же вызов и одно утверждение для трёх независимых строк: alice@example.test → true, bad → false, пустая строка → false. Как подать данные и получить отдельный результат для каждой строки?
```

`Data-Driven Testing` -- подход, где логика теста написана один раз, а прогоняется на множестве наборов данных. Вместо того чтобы копировать один и тот же метод под каждый входной случай (валидный email, невалидный, пустой), вы описываете проверку однажды и подаёте в неё таблицу входов и ожиданий. Меньше дублирования, и добавить новый случай -- это добавить строку, а не метод.

В `JUnit 5` это `@ParameterizedTest`, а данные берутся из трёх источников в порядке роста сложности: `@CsvSource` (инлайн в коде), `@CsvFileSource` (внешний CSV) и `@MethodSource` (метод, возвращающий объекты любой сложности).

```java
@ParameterizedTest(name = "email={0}, valid={1}")
@CsvSource({
    "john@example.com,   true",
    "jane@test.org,      true",
    "invalid-email,      false",
    "'',                 false",
    "@no-local-part.com, false"
})
void shouldValidateEmail(String email, boolean expected) {
    assertEquals(expected, emailValidator.isValid(email));
}

// Данные из CSV-файла
@ParameterizedTest
@CsvFileSource(resources = "/test-data/login-scenarios.csv", numLinesToSkip = 1)
void shouldHandleLoginScenarios(String email, String password, int expectedStatus) {
    given()
        .contentType(ContentType.JSON)
        .body("""
            {"email": "%s", "password": "%s"}
        """.formatted(email, password))
    .when()
        .post("/api/auth/login")
    .then()
        .statusCode(expectedStatus);
}

// Данные через @MethodSource
@ParameterizedTest
@MethodSource("orderTestCases")
void shouldCalculateOrderTotal(List<Item> items, BigDecimal expectedTotal) {
    Order order = new Order(items);
    assertEquals(expectedTotal, order.calculateTotal());
}

static Stream<Arguments> orderTestCases() {
    return Stream.of(
        Arguments.of(List.of(new Item("A", 10.0)), new BigDecimal("10.00")),
        Arguments.of(List.of(new Item("A", 10.0), new Item("B", 20.0)), new BigDecimal("30.00")),
        Arguments.of(List.of(), BigDecimal.ZERO)
    );
}
```

## Q22. (!) Что такое BDD и как работает Cucumber?

```text
Аналитик и разработчик согласовали два примера входа: с действительными данными появляется dashboard, с неверным паролем остаётся форма и видна ошибка. Шаги должны запускаться в Cucumber JVM, состояние сценариев независимое. Что записать в feature и какую роль играет Java glue?
```

`BDD` (Behaviour-Driven Development) -- подход, где поведение системы описывают на почти естественном языке в формате `Gherkin` (Given-When-Then), и это описание одновременно служит и спецификацией, и исполняемым тестом. Цель -- общий язык: аналитик, тестировщик и разработчик читают один и тот же сценарий и одинаково его понимают, а не пересказывают требования друг другу.

**Как это работает в Cucumber.** Feature-файл содержит примеры поведения. Cucumber сопоставляет текст шага с Cucumber Expression или регулярным выражением в step definition, подставляет аргументы и вызывает метод. Ключевое слово `Given`/`When`/`Then` при выборе выражения не учитывается. [Gherkin Reference](https://cucumber.io/docs/gherkin/reference/)

```gherkin
# src/test/resources/features/login.feature
Feature: Авторизация пользователя

  Scenario: Успешный вход
    Given пользователь находится на странице логина
    When он вводит email "user@example.com" и пароль "secret"
    And нажимает кнопку "Войти"
    Then он видит приветствие "Welcome, User!"

  Scenario: Неверный пароль
    Given пользователь находится на странице логина
    When он вводит email "user@example.com" и пароль "wrong"
    And нажимает кнопку "Войти"
    Then он видит сообщение об ошибке "Invalid credentials"
```

```java
// Step definitions
public class LoginSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("пользователь находится на странице логина")
    public void userOnLoginPage() {
        loginPage = new LoginPage(driver);
    }

    @When("он вводит email {string} и пароль {string}")
    public void enterCredentials(String email, String password) {
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
    }

    @When("нажимает кнопку {string}")
    public void clickButton(String buttonText) {
        dashboardPage = loginPage.clickLogin();
    }

    @Then("он видит приветствие {string}")
    public void verifyWelcome(String expected) {
        assertEquals(expected, dashboardPage.getWelcome());
    }
}
```

Листинг glue показывает путь успешного входа. Для второго сценария нужна отдельная реализация шага проверки ошибки на форме, а браузер и состояние предоставляются фикстурой на один сценарий.

## Q23. Что такое Keyword-Driven Testing?

```text
Внешний редактор может менять CSV, но не Java-код. В сценарии требуется открыть /login, ввести два значения, отправить форму и проверить .welcome. У команды уже есть повторяемые операции OPEN, TYPE, CLICK и VERIFY_TEXT. Как связать строки CSV с выполнением сценария?
```

`Keyword-Driven Testing` -- подход, где тест собирается из ключевых слов-действий (`OPEN`, `TYPE`, `CLICK`, `VERIFY_TEXT`), а конкретные цели, данные и ожидания вынесены в таблицу. Идея в разделении труда: инженер один раз реализует ключевые слова в коде, а сами тесты после этого может составлять и редактировать нетехнический специалист, просто заполняя таблицу -- без программирования.

**Чем отличается от BDD.** Оба выносят сценарий из кода, но BDD говорит на языке *поведения* («пользователь видит ошибку»), а keyword-driven собирает сценарий из именованных действий с аргументами, таких как «открой» и «введи». Ключевые слова могут описывать и бизнес-действия. `Robot Framework` поддерживает такой способ построения сценариев.

| Keyword | Target | Data | Expected |
|---------|--------|------|----------|
| OPEN | /login | | |
| TYPE | #email | user@example.com | |
| TYPE | #password | secret | |
| CLICK | #submit | | |
| VERIFY_TEXT | .welcome | | Welcome! |

Такую таблицу исполняет либо готовый фреймворк (`Robot Framework`), либо собственный парсер, который читает строки и вызывает соответствующие действия.

## Q24. (!) Как интегрировать автотесты в CI/CD?

```text
PR должен получить сигнал не позднее 8 минут. Время подготовки и отчётов суммарно не превышает минуты. Unit-проверки занимают 2 минуты, интеграционные 5, полные E2E 25. Релиз без зелёного обязательного E2E на staging запрещён, отчёты нужны и при падении. Какие задачи входят в путь PR и релиза и где поставить зависимости и gates?
```

```mermaid
flowchart LR
    U[Unit: 2 минуты] ~~~ I[Integration: 5 минут] ~~~ E[E2E: 25 минут]
    P[PR: до 8 минут] ~~~ R[Релиз: обязательный E2E на staging]
```

В PR последовательность unit и integration занимает 7 минут плюс накладные расходы. При падении unit экономим время на integration. Даже параллельный запуск полного E2E оставил бы PR ждать 25 минут. У релиза свой критерий допуска. Он относится к конкретному артефакту на staging.

```mermaid
flowchart LR
    P[PR] --> U[Unit] -->|успех| I[Integration]
    U -->|любой исход| X[XML unit]
    I -->|любой исход| Y[XML integration]
    S[Кандидат на staging] --> E[E2E по адресу кандидата]
    E -->|успех| R[Допуск того же артефакта]
    E -->|любой исход| D[Диагностика]
```

### `GitHub Actions` Pipeline

```yaml
# .github/workflows/tests.yml
name: Test Pipeline

on:
  pull_request:
    branches: [main]
  workflow_dispatch:
    inputs:
      digest:
        description: 'SHA-256 развёрнутого кандидата, 64 hex-цифры'
        type: string
        required: true
permissions:
  contents: read


jobs:
  unit-tests:
    if: github.event_name == 'pull_request'
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with: { java-version: '21', distribution: 'temurin', cache: 'gradle' }
      - run: ./gradlew test
      - uses: actions/upload-artifact@v4
        if: always()
        with: { name: unit, path: '**/build/test-results/test/*.xml' }

  integration-tests:
    runs-on: ubuntu-latest
    needs: unit-tests
    services:
      postgres:
        image: postgres:16
        env: { POSTGRES_DB: testdb, POSTGRES_USER: test, POSTGRES_PASSWORD: test }
        ports: ['5432:5432']
        options: --health-cmd pg_isready --health-interval 10s --health-timeout 5s --health-retries 5
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with: { java-version: '21', distribution: 'temurin', cache: 'gradle' }
      - run: ./gradlew integrationTest
        env:
          SPRING_DATASOURCE_URL: jdbc:postgresql://localhost:5432/testdb
          SPRING_DATASOURCE_USERNAME: test
          SPRING_DATASOURCE_PASSWORD: test
      - uses: actions/upload-artifact@v4
        if: always()
        with: { name: integration, path: '**/build/test-results/integrationTest/*.xml' }

  e2e-tests:
    runs-on: ubuntu-latest
    if: github.event_name == 'workflow_dispatch'
    env:
      CANDIDATE: ${{ inputs.digest }}
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with: { java-version: '21', distribution: 'temurin', cache: 'gradle' }
      - shell: bash
        run: |
          [[ "$CANDIDATE" =~ ^[a-f0-9]{64}$ ]] || exit 1
          export BASE_URL="https://staging.example.test/builds/$CANDIDATE"
          ./gradlew e2eTest --rerun-tasks --no-build-cache
      - uses: actions/upload-artifact@v4
        if: always()
        with:
          name: e2e-diagnostics
          path: |
            **/build/test-results/e2eTest/*.xml
            **/build/reports/tests/e2eTest/

  admit:
    needs: e2e-tests
    runs-on: ubuntu-latest
    env:
      CANDIDATE: ${{ inputs.digest }}
    steps:
      - run: echo "Approved $CANDIDATE"
```

### `Jenkinsfile`

Отдельный пример fail-fast в Jenkins показывает последовательность стадий и сбор JUnit XML в `post`. Для него не задан маршрут допуска из GitHub Actions.

```groovy
pipeline {
    agent any
    stages {
        stage('Unit Tests')       { steps { sh './gradlew test' } }
        stage('Integration Tests') { steps { sh './gradlew integrationTest' } }
        stage('API Tests')         { steps { sh './gradlew apiTest' } }
        stage('E2E Tests')         { steps { sh './gradlew e2eTest' } }
    }
    post {
        always { junit '**/build/test-results/**/*.xml' }
        failure {
            slackSend channel: '#ci', color: 'danger',
                message: "Tests failed: ${env.JOB_NAME} #${env.BUILD_NUMBER}"
        }
    }
}
```

Подробнее о проектировании пайплайнов -- в [Проектирование пайплайнов](../cicd/pipeline-design-interview.md).

В листингах задачи `integrationTest`/`apiTest`/`e2eTest` объявляет проект. В учебном workflow доверенный релизный процесс запускает `workflow_dispatch` после выкладки. Runner имеет доступ к тестовому домену. Маршрут по digest закреплён за одной версией. Задача `e2eTest` читает `BASE_URL`, проверяет идентификатор ответившей сборки и падает при несовпадении или отсутствии обязательных тестов. Задача `admit` иллюстрирует сигнал допуска. Контроллер релиза требует успешный `admit` именно для этого digest. Сбор доступных отчётов через `always()` сохраняет ошибку предыдущего шага. PR и release могут использовать разные наборы. Обязательная проверка PR задаётся настройкой защищённой ветки, условие релиза задаётся отдельно. [GitHub Actions, needs](https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax#jobsjob_idneeds)

## Q25. (!) Что такое Continuous Testing?

```text
Один артефакт движется от PR через staging к canary. В PR нужен сигнал за 5 минут, на staging надо проверить HTTP-контракт и основной путь, на canary разрешена только безопасная синтетическая проверка чтения. Её результат обязателен для расширения трафика. Красный сигнал дают три отказа подряд, успех обнуляет серию. Как организовать обратную связь и действия при красном сигнале на каждом этапе?
```

```mermaid
flowchart LR
    P[PR: сигнал до 5 минут] --> S[Staging: HTTP-контракт и основной путь] --> C[Canary: безопасная проверка чтения]
```

`Continuous Testing` -- практика, при которой тесты прогоняются автоматически на каждом этапе delivery pipeline, от коммита до прода, давая непрерывную обратную связь о качестве. Это шире, чем «тесты в CI»: проверка не заканчивается на сборке, а сопровождает изменение на всём пути, включая synthetic-мониторинг уже в продакшене.

**Зачем так.** Чем позже найден дефект, тем дороже его починка. Continuous Testing встраивает контроль качества в каждый шаг, поэтому баг ловится близко к моменту, когда его внесли, а не на демо за день до релиза. На каждом этапе свой набор тестов. Обязательные проверки блокируют продвижение, а наблюдение после выкладки может открыть инцидент или остановить расширение canary по заранее заданному критерию.

```mermaid
graph LR
    DEV[Разработка] -->|pre-commit hooks<br/>unit-тесты| COMMIT[Commit]
    COMMIT -->|CI<br/>unit + integration| BUILD[Build]
    BUILD -->|CD<br/>API + E2E| STAGING[Staging]
    STAGING -->|smoke + canary| PROD[Production]
    PROD -->|мониторинг<br/>synthetic tests| FEEDBACK[Feedback]
    FEEDBACK --> DEV
```

**Уровни Continuous Testing:**

| Этап | Что запускается | Время | Gate (критерий прохода) |
|------|----------------|-------|------------------------|
| Pre-commit | Линтеры, быстрые unit-тесты | < 30 сек | Все обязательные тесты этапа прошли |
| CI (commit) | Unit-тесты | Пример: < 5 мин | Все обязательные тесты проходят |
| CI (merge) | Интеграционные, API-тесты | < 15 мин | Все обязательные тесты этапа прошли |
| CD (staging) | E2E, smoke | Пример: < 30 мин | Все обязательные сценарии проходят |
| Production | Synthetic monitoring | Постоянно | SLA метрики |

Для canary два отказа, успех и ещё один отказ дают серию длиной один. Третий подряд отказ останавливает расширение. До завершения обязательной проверки допуска нет. На остальных стадиях требование полного успеха относится ко всем запланированным обязательным тестам этапа. Пустой набор не подтверждает прохождение.

## Q26. Как организовать параллельное выполнение тестов?

```text
JUnit Jupiter 5.11, Gradle, два одновременно работающих JVM-воркера. В каждом Jupiter выполняет два метода одновременно (CONCURRENT). У методов отдельные объекты теста и каталоги, но БД одна, а каждый метод очищает всю таблицу. Методы также меняют одно и то же системное свойство JVM без синхронизации. Какие ресурсы конфликтуют на каждом из двух уровней параллельности?
```

Параллельный запуск может сократить время регрессии. Выигрыш зависит от очередей, общих ресурсов и стоимости запуска воркеров. У каждой JVM свои статические поля и системные свойства. Разные процессы изолированы по памяти, но могут работать с одной БД и файловой системой. Параллельные методы внутри JVM делят память и свойства JVM.

```java
// JUnit 5 -- параллельное выполнение (junit-platform.properties)
// junit.jupiter.execution.parallel.enabled = true
// junit.jupiter.execution.parallel.mode.default = concurrent
// junit.jupiter.execution.parallel.config.strategy = fixed
// junit.jupiter.execution.parallel.config.fixed.parallelism = 4

// Gradle -- параллельный запуск
// test {
//     maxParallelForks = 2
//     forkEvery = 100  // новый JVM-процесс после 100 тестовых классов
// }
```

**Условия безопасной параллельности:**
- тесты не зависят друг от друга -- нет общего состояния, которое один меняет, а другой читает;
- у каждого теста свои тестовые данные (свой пользователь, свой заказ);
- нет гонок при записи в общие ресурсы (БД, файлы, статические поля);
- `@Isolated` -- для тестов, которые принципиально нельзя гнать параллельно (например, меняют глобальный конфиг); они выполняются в одиночку.

`@ResourceLock` и `@Isolated` координируют тесты Jupiter в рамках исполнения движка, поэтому нельзя полагаться на них для общей БД между Gradle JVM. В условии нужна изоляция записей или схем между воркерами и внутренняя координация свойства JVM либо передача настройки без его мутации. [JUnit Jupiter 5.11](https://docs.junit.org/5.11.1/user-guide/index.html#writing-tests-parallel-execution) · [Gradle Java Testing](https://docs.gradle.org/current/userguide/java_testing.html#sec:test_execution)

Если метод A записал значение свойства, а B сменил его до чтения A, результат зависит от порядка исполнения. При последовательном запуске остаётся риск утечки значения в следующий тест. Восстанавливайте исходное значение в `finally` под общей блокировкой. Отдельный ID не спасает от `TRUNCATE` во втором воркере. Очищайте только свои строки или выделите отдельную схему каждому конкурентному тесту.

## Q27. Что такое Test Orchestration?

```text
Четыре CI-раннера должны выполнить 400 тестов по одному разу за прогон. Список тестов стабилен для одного commit, сценарии разной длительности, браузерные сценарии требуют отдельного окружения. Как назначать shard и окружение и как проверить, что выполнен весь набор?
```

`Test Orchestration` -- это «дирижирование» прогоном: управление тем, в каком порядке, с каким приоритетом и на каких окружениях запускаются тесты. Когда тестов тысячи, недостаточно просто «запустить всё» -- нужно решить, что важнее гнать первым, как разложить нагрузку по машинам и что делать с упавшими.

**Ключевые механизмы:**
- **Приоритизация** -- критичные тесты идут первыми, чтобы важная поломка всплыла раньше всего.
- **Sharding** -- тест-сьют делится на группы, которые гонятся параллельно на разных раннерах (это ускорение прогона).
- **Retry Policy** -- автоматический перезапуск упавших тестов, чтобы единичный flaky не валил весь пайплайн.
- **Environment Routing** -- направление определённых тестов на нужное окружение (например, нагрузочные -- только на выделенный стенд).

```yaml
# Пример: sharding тестов в GitHub Actions
jobs:
  test:
    runs-on: ubuntu-latest
    strategy:
      matrix:
        shard: [1, 2, 3, 4]
    steps:
      - uses: actions/checkout@v4
      # Проект заранее генерирует четыре непересекающихся Gradle-фильтра.
      # Скрипт применяет фильтр по списку ID и сохраняет отчёт своего shard.
      - run: ./ci/run-test-shard.sh "${{ matrix.shard }}" 4
```

Параметры matrix лишь запускают четыре job. Разбиение делает код проекта или раннер с поддержкой sharding. Для проверки полноты сравните объединение выполненных ID с планом и проверьте пересечения первичных попыток. Retry учитывайте отдельной попыткой того же ID.

## Q28. (!) Что такое flaky-тесты и как с ними бороться?

```text
На одном SHA кнопка появляется через 1–5 с, но результат заказа считается готовым только при тексте PAID в #result. На результат отведено 10 с с момента отправки заказа. Сейчас тест спит 2 с и сразу читает текст; на CI иногда видит PENDING, повтор проходит. Как устранить причину и как учитывать retry в отчёте?
```

`Flaky test` -- тест, который на одном и том же коде то проходит, то падает, без всяких изменений. Опасность не в самом падении, а в подрыве доверия: когда красный билд может быть и реальным багом, и «ну он опять моргнул», команда перестаёт верить тестам и начинает перезапускать пайплайн вслепую -- а это путь к пропущенным дефектам.

**Почему они возникают.** Почти всегда корень -- недетерминированность: тест полагается на что-то, что не гарантировано одинаковым от запуска к запуску (время отклика, порядок выполнения, общее состояние, внешний сервис).

| Причина | Пример | Решение |
|---------|--------|---------|
| Timing / Race conditions | Не дождались загрузки элемента | `Explicit waits`, не `Thread.sleep()` |
| Зависимость от порядка | Тест B зависит от данных теста A | Изоляция тестовых данных |
| Shared state | Общий синглтон/кэш | `@DirtiesContext`, отдельные контексты |
| Внешние зависимости | Нестабильный внешний API | `WireMock`, `Testcontainers` |
| Время / даты | `LocalDate.now()` в тесте | Инжекция `Clock` |
| Случайные порты | Порт уже занят | `@SpringBootTest(webEnvironment = RANDOM_PORT)` |

**Как бороться.** Главное -- убрать недетерминированность в корне, а не маскировать её. Чаще всего виноват `Thread.sleep()`: он либо ждёт слишком мало (тест падает), либо слишком много (тест тормозит). Замена -- ожидание *условия*, а не времени: explicit wait для UI и `Awaitility` для асинхронных операций ждут ровно до момента готовности.

```java
// Selenium 4.25, implicit wait отключён. Начинаем сразу после отправки.
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.textToBe(By.id("result"), "PAID"));

// Отдельный интеграционный тест с тем же бюджетом от отправки
await()
    .atMost(Duration.ofSeconds(10))
    .pollInterval(Duration.ofMillis(500))
    .until(() -> orderRepository.findById(orderId)
        .map(order -> order.getStatus() == OrderStatus.PAID).orElse(false));


```

Видимый `PENDING` ещё не подтверждает оплату. Awaitility проверяет состояние заказа в хранилище при свежем чтении на каждом опросе. UI проверяется отдельно. Для временного повтора через `@RetryingTest(3)` из JUnit Pioneer сохраняйте исход первой попытки и диагностику каждого повтора.

Важная оговорка про `@RetryingTest`: повтор -- это лечение симптома, а не причины. Он годится как временная мера, чтобы flaky-тест не блокировал команду, но оставлять его насовсем -- значит прятать реальную проблему. Альтернатива -- **quarantine-подход:** вынести flaky-тесты в отдельный suite, который не валит пайплайн, но за которым следят и чинят, а не забывают.

## Q29. Как диагностировать причины нестабильности тестов?

```text
На том же SHA тест B проходит 20/20 в одиночку и падает после A. Лог B: id=demo уже существует; A оставляет запись demo. Версия БД и конфигурация одинаковы. Как подтвердить причину и измерить результат правки при реальных повторных запусках?
```

Бороться с flaky вслепую бесполезно -- сначала надо локализовать причину. Удобно идти от внешних симптомов к корню по чек-листу, отсекая гипотезы:

1. **Прочитать логи** -- ищем характерные сигнатуры: `timeout`, `connection refused`, `stale element`; они сразу указывают на класс проблемы.
2. **Запустить тест изолированно** -- если в одиночку он зелёный, а в наборе падает, проблема в зависимости от других тестов (общее состояние).
3. **Прогнать много раз подряд** -- так измеряют частоту падений и понимают, поправило ли исправление ситуацию.
4. **Проверить shared state** -- статические поля, кэши, общие записи в БД, которые один тест оставляет другому.
5. **Проверить timing** -- заменить `sleep()` на explicit waits; гонки -- самая частая причина.
6. **Сравнить окружения** -- CI против локали; на раннере меньше ресурсов, другой DNS и сеть, и тест, зелёный на ноутбуке, моргает в CI.

```bash
# Запуск теста N раз для выявления flakiness
for i in $(seq 1 20); do
    ./gradlew test --rerun --tests "com.example.SuspiciousTest" >"run-$i.log" 2>&1
    printf "exit=%s\n" "$?"
done | sort | uniq -c
```

`--rerun` форсирует задачу `test`, иначе Gradle может показать `UP-TO-DATE`. Для сравнения вариантов A→B и B изолированно обеспечьте фактический порядок и начальное состояние фикстуры. Отдельно считайте тестовые падения, ошибки сборки и прогоны без обнаруженных тестов.

## Q30. Как автоматизировать Performance Testing?

```text
Gatling Java DSL 3.x, профиль: разгон 1→50 новых пользователей/с за 2 мин, плато 50/с 5 мин. По всем запросам обеих фаз требуется p95 < 1000 мс и доля успешных запросов более 99% от всех отправленных за обе фазы. Отчёт: p95 = 1010 мс, success = 99,5%. Как оценить результат и чем arrivals отличаются от запросов/с?
```

При отсутствии запросов нет наблюдений для p95 и доли успеха. Такой прогон не подтверждает выполнение требований.

Нагрузочный тест измеряет задержку, пропускную способность и успешность типовых операций под заданным профилем. Проверка полезна, когда Gatling считает ошибкой и нарушение бизнес-контракта ответа. В примере p95 превышает порог, поэтому общий gate не проходит даже при достаточной успешности. Поток новых виртуальных пользователей описывает вход в сценарий. Каждый пользователь может сделать несколько HTTP-запросов.

Основные инструменты: `JMeter`, `Gatling`, `k6`. В Java-проектах удобен `Gatling` -- он интегрируется через Gradle/Maven и позволяет описывать профиль нагрузки (плавный разгон, плато) и assertions прямо в коде.

```java
// Gatling Java DSL, JDK 21
public class LoadSimulation extends Simulation {

    HttpProtocolBuilder httpProtocol = http
        .baseUrl("http://localhost:8080")
        .acceptHeader("application/json");

    // Локальная фикстура: CSV содержит уникальный email для каждого пользователя.
    ScenarioBuilder scenario = scenario("Load Test")
        .feed(csv("users.csv").queue())
        .exec(http("Get Users").get("/api/users"))
        .pause(1)
        .exec(http("Create User").post("/api/users")
            .header("Content-Type", "application/json")
            .body(StringBody("""
                {"email": "#{email}", "name": "Test"}
            """)));

    { setUp(
        scenario.injectOpen(
            rampUsersPerSec(1).to(50).during(Duration.ofMinutes(2)),
            constantUsersPerSec(50).during(Duration.ofMinutes(5))
        )
    ).protocols(httpProtocol)
     .assertions(
         global().responseTime().percentile(95.0).lt(1000),  // P95 < 1s
         global().successfulRequests().percent().gt(99.0)  // > 99% success
     ); }
}
```

CSV должен содержать строки на весь профиль без исчерпания. X запросов в сценарии не превращают автоматически X × arrivals в измеренную нагрузку в каждую секунду: есть паузы, задержки и ошибки. [Gatling Assertions](https://docs.gatling.io/concepts/assertions/)

## Q31. Что такое Visual Regression Testing?

```text
Playwright Java 1.48 снимает PNG. Эталон принят на том же браузере, viewport, масштабе и шрифтах. Экран содержит динамическую дату; её положение вне проверяемой кнопки. Договор для стабильной области: доля отличающихся пикселей среди всех пикселей этой области до 0,5% включительно, после стабилизации обнаружено 0,7%. Как организовать сравнение и трактовать этот прогон?
```

`Visual Regression Testing` ловит то, что функциональные тесты пропускают: визуальные поломки. Кнопка по-прежнему кликается, API отвечает `200`, все assert'ы зелёные -- но текст наехал на картинку, пропал отступ или цвет уехал. Метод простой: при первом прогоне сохраняется эталонный скриншот, при последующих новый снимок попиксельно сравнивается с ним, и тест падает при расхождении.

Сравнение воспроизводимо при закреплённых браузере, шрифтах, viewport, масштабе и данных. Динамическую дату фиксируют или маскируют вне проверяемой области. Порог 0,5% в условии даёт падение при 0,7%. Новый эталон принимают после ревью ожидаемых изменений.
Если сравниваемая область пуста, доля не определена. Проверьте размеры и маску до расчёта.

Java Playwright снимает PNG. Сравнение выполняет отдельный компаратор. Встроенный `toHaveScreenshot` с `maxDiffPixelRatio` относится к раннеру Playwright Test для Node.js. [Playwright Java Screenshots](https://playwright.dev/java/docs/screenshots) · [Playwright Test Visual Comparisons](https://playwright.dev/docs/test-snapshots)

```java
// Playwright Java 1.48. Страница в локальной фикстуре готова, дата зафиксирована. Сравниваем весь снимок.
byte[] actualBytes = page.screenshot();
var actual = ImageIO.read(new ByteArrayInputStream(actualBytes));
var expected = ImageIO.read(Path.of("snapshots/login.png").toFile());
assertEquals(expected.getWidth(), actual.getWidth());
assertEquals(expected.getHeight(), actual.getHeight());
long different = 0;
for (int y = 0; y < actual.getHeight(); y++) {
    for (int x = 0; x < actual.getWidth(); x++) {
        if (expected.getRGB(x, y) != actual.getRGB(x, y)) {
            different++;
        }
    }
}
double ratio = different / ((double) actual.getWidth() * actual.getHeight());
assertTrue(ratio <= 0.005, "Different pixel ratio: " + ratio);
```

## Q32. Как автоматизировать Accessibility Testing?

```text
В браузере отрисована форма входа. Автоматический axe-анализ на выбранном наборе правил не нашёл violations. При проходе клавиатурой в открытом модальном диалоге Tab с последнего и Shift+Tab с первого элемента переводят фокус на недоступную подложку. По контракту после закрытия фокус должен вернуться на сохранившуюся кнопку «Войти», которая открыла диалог. Как оценить вывод автопроверки и какую проверку добавить?
```

Автоматический анализ проверяет выбранные правила для текущего состояния страницы. Пустой список нарушений означает, что этот прогон их не обнаружил. Проверки фокуса, осмысленности подписей и полного использования сценария с клавиатурой и скринридером дополняют анализ. В условии клавиатурная проверка уже обнаружила проблему с удержанием фокуса. [W3C WAI, границы автоматизации](https://www.w3.org/WAI/test-evaluate/tools/selecting/#what-evaluation-tools-can-and-can-not-do)

Проверьте активный элемент после открытия, переход с последнего элемента на первый и обратно, затем закрытие по Escape и фокус на «Войти». В другом сценарии, например после удаления открывавшей кнопки, выбирают доступный элемент следующего логического шага. [WAI-ARIA APG, модальные диалоги](https://www.w3.org/WAI/ARIA/apg/patterns/dialog-modal/)

```java
// axe-core через Selenium
@Test
void shouldHaveNoAccessibilityViolations() {
    driver.get("http://localhost:8080/login");

    AxeBuilder axeBuilder = new AxeBuilder()
        .withTags(List.of("wcag2a", "wcag2aa"));  // Уровни WCAG

    Results results = axeBuilder.analyze(driver);

    assertTrue(results.getViolations().isEmpty(),
        "Accessibility violations found: " +
        results.getViolations().stream()
            .map(v -> v.getId() + ": " + v.getDescription())
            .collect(Collectors.joining("\n")));
}
```

## Q33. Как автоматизировать Security Testing?

```text
Изолированная локальная сборка с вымышленными данными. Политика требует HTTP 403 для обычной роли на закрытом маршруте и выключенный debug у работающего процесса. В базовом файле флага нет. В Spring Boot 3.3 переменная окружения может переопределить значение после чтения файла. В отчётной SCA-фикстуре есть запись с CVSS 7,2; политика блокирует от 7,0 включительно. Какие независимые защитные проверки выполнить и что блокирует релиз?
```

Автоматические защитные проверки покрывают разные свойства: правила доступа, параметры сборки, состав зависимостей и обработку секретов. В сценарии используются локальные фикстуры с синтетическими данными. Политика релиза задаёт отдельное обязательное условие для каждого сигнала.
Значение из файла не исключает включения debug при запуске. Тестовый адаптер читает итоговую настройку внутри процесса без вывода конфигурации в журнал. [Spring Boot 3.3](https://docs.spring.io/spring-boot/3.3/reference/features/external-config.html)

| Тип | Инструмент | Что проверяет |
|-----|-----------|--------------|
| `SAST` | `SonarQube`, `SpotBugs` | Уязвимости в коде |
| `DAST` | Пассивный анализ ответов локальной фикстуры | Наблюдаемые свойства работающего приложения, например защитные HTTP-заголовки |
| `SCA` | `OWASP Dependency-Check` | Уязвимости в зависимостях |
| `Secret Scanning` | `Gitleaks`, `TruffleHog` | Секреты в коде |

```java
// Защитные проверки локального fixture и синтетического отчёта SCA.
@Test
void meetsReleasePolicy() {
    assertEquals(403, fixture.readWithOrdinaryRole().statusCode());
    assertFalse(fixture.effectiveConfiguration().debugEnabled());

    // Число берётся из фиктивного отчёта, сетевой скан не запускается.
    BigDecimal threshold = new BigDecimal("7.0");
    assertTrue(fixture.scaScores().stream()
        .noneMatch(score -> score.compareTo(threshold) >= 0));
}
```

Подробнее о безопасности -- в [Application Security](../security/application-security-interview.md) и [OWASP Top 10](../security/owasp-top10-interview.md).

Для записи 7,2 последняя проверка нарушает gate. Для реального SCA-процесса Dependency-Check позволяет задать `failBuildOnCVSS` и отслеживаемые исключения. Порог является политикой команды. [Dependency-Check Gradle](https://dependency-check.github.io/DependencyCheck/dependency-check-gradle/configuration.html)

## Q34. Как автоматизировать тестирование мобильных приложений?

```text
Один flow входа нужен на Android и iOS; ID нативных контролов различаются, а поведение совпадает. Отдельно нужен глубокий набор быстрой проверки только Android. Какую часть переиспользовать, где держать платформенные различия и как выбрать runner?
```

Мобильные тесты концептуально те же UI-тесты (найти элемент -- сделать действие -- проверить), но запускаются на эмуляторе или реальном устройстве и работают с нативными контролами вместо DOM. Главная развилка -- кроссплатформенность против скорости:

- `Appium` -- кроссплатформенный, говорит с устройством по протоколу WebDriver, поэтому код теста почти как в Selenium. Можно переиспользовать сценарий и часть инфраструктуры. Драйверы платформ и локаторы нативных элементов различаются.
- `Espresso` (Android) и `XCUITest` (iOS) -- нативные фреймворки: работают со средствами своей платформы. Скорость и устойчивость нужно измерить на своём наборе.

**Эмпирическое правило:** `Appium` -- когда важно переиспользовать тесты между платформами; нативные фреймворки -- когда нужна максимальная скорость и стабильность под одну ОС.

```java
// Appium -- кроссплатформенный тест
public class MobileLoginTest {

    private AndroidDriver driver;

    @BeforeEach
    void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
            .setDeviceName("emulator-5554")
            .setApp("/path/to/app.apk");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test
    void shouldLoginOnMobile() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(AppiumBy.id("email_input")).sendKeys("user@example.com");
        driver.findElement(AppiumBy.id("password_input")).sendKeys("secret");
        driver.findElement(AppiumBy.id("login_button")).click();

        WebElement welcome = wait.until(
            ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("welcome")));
        assertEquals("Welcome!", welcome.getText());
    }
}
```

## Q35. (!) Что такое Test Reporting и какие метрики отслеживать?

```text
За неделю запускалось 100 разных test ID. Ровно у 8 из них были и pass, и fail на сопоставимых попытках. После retry финальный pass у 98 ID. Команда считает итоговый pass rate и flaky rate по всем уникальным выполненным ID недели. Что показать в отчёте и почему итоговый pass rate скрывает нестабильность?
```

Отчётность превращает «1247 тестов прошло» в осмысленную картину здоровья набора: что упало, почему, как меняется во времени. Без неё красный билд -- чёрный ящик, и команда тратит время на ручной разбор. Хороший отчёт показывает шаги, скриншоты и логи падения, а метрики поверх него отвечают на вопрос «можно ли вообще доверять этим тестам».

**Ключевые метрики автоматизации:**

| Метрика | Формула или наблюдение |
|---------|-----------------------|
| Pass Rate | Доля test ID с итоговым pass; отдельно доля pass с первой попытки |
| Flaky Rate | Доля test ID с pass и fail в сопоставимых попытках за период |
| Execution Time | Длительность прогона, отдельно очередь и исполнение |
| Defect Detection | Число подтверждённых дефектов, найденных автотестами, и оговорённый знаменатель |
| Test Coverage | Покрытие строк или ветвей с указанием области и инструмента |
| MTTR | Среднее время от выявления до исправления по принятой процедуре |

Из этих метрик ключевая для доверия -- **Flaky Rate:** даже при отличном Pass Rate высокий процент моргающих тестов обесценивает весь набор. **MTTR** показывает дисциплину команды -- быстро ли чинят красное.

**Инструменты отчётности** (от детального к агрегированному):
- `Allure Report` -- подробные отчёты по конкретному прогону: шаги, скриншоты, вложения; нужен, чтобы разобрать падение.
- `JUnit XML` + `dorny/test-reporter` -- встраивает результаты прямо в PR на GitHub.
- `Grafana` + `Prometheus` -- дашборды трендов: как pass rate, время прогона и flaky rate меняются от релиза к релизу.

```java
// Allure-аннотации для отчётов
@Test
@Epic("Авторизация")
@Feature("Логин")
@Story("Успешный вход")
@Severity(SeverityLevel.CRITICAL)
void shouldLoginSuccessfully() {
    Allure.step("Открыть страницу логина", () -> loginPage.open());
    Allure.step("Ввести credentials", () -> loginPage.loginAs("user@example.com", "secret"));
    Allure.step("Проверить dashboard", () -> assertTrue(dashboardPage.isDisplayed()));
}
```

В условии итоговый pass rate равен 98%, а flaky rate равен 8%. Долю pass с первой попытки по этим двум числам вывести нельзя: нужны результаты самих первых попыток.
Если за неделю нет выполненных ID, обе доли остаются без значения. Ноль нестабильных ID из ста даёт 0%, ноль из нуля означает отсутствие наблюдений. Сохраните лог первой неудачной попытки как вложение Allure именно к этой попытке.

## Q36. Что такое Test Environment Management?

```text
Два PR одновременно гоняют один образ приложения. Они разделяют staging-БД и обе миграции очищают общую схему. Нужна воспроизводимость по SHA и возможность удалить окружение после job. Что закреплять и что изолировать между PR?
```

Test Environment Management -- это про то, как поддерживать стабильные и воспроизводимые окружения для каждого типа тестов. Проблема, которую оно решает: «плавающее» окружение -- частая причина flaky и ложных падений. Тест упал не потому, что код сломан, а потому что в общей staging-БД кто-то поменял данные или сервис был недоступен. Поэтому окружения подбирают под уровень теста: дешёвые и эфемерные внизу пирамиды, приближенные к проду -- наверху.

| Окружение | Назначение | Данные | Управление |
|-----------|-----------|--------|-----------|
| Local | Разработка | In-memory / H2 | Docker Compose |
| CI | Автотесты | `Testcontainers` | Ephemeral |
| Staging | Pre-production | Копия prod (обезличенная) | `Kubernetes` / `ArgoCD` |
| Production | Synthetic tests | Реальные | Мониторинг |

```yaml
# docker-compose.test.yml -- тестовое окружение
services:
  app:
    build: .
    environment:
      SPRING_PROFILES_ACTIVE: test
      SPRING_DATASOURCE_URL: jdbc:postgresql://db:5432/testdb
      SPRING_DATASOURCE_USERNAME: test
      SPRING_DATASOURCE_PASSWORD: test
    depends_on:
      db: { condition: service_healthy }
    ports: ['8080:8080']

  db:
    image: postgres:16
    environment: { POSTGRES_DB: testdb, POSTGRES_USER: test, POSTGRES_PASSWORD: test }
    healthcheck:
      test: pg_isready -U test
      interval: 5s
      retries: 5
```

Подробнее о контейнеризации -- в [Docker](../devops/docker-interview.md) и [Kubernetes](../devops/kubernetes-interview.md).

В CI каждому PR можно дать отдельный Compose project, собственную БД и уникальный или выделенный динамически host port. Закрепляйте образ сервиса и зависимостей, миграции, seed и конфигурацию. Пример с фиксированным портом 8080 рассчитан на один запуск на хосте.

## Q37. Как автоматизировать Smoke Testing?

```text
После деплоя доступно 3 минуты до допуска трафика. Readiness отвечает UP, но маршрут чтения каталога через внешний ingress не проверяли. У кандидата отдельный адрес ingress и известный идентификатор сборки в X-Build-Id. Полный браузерный набор занимает 20 минут. Что включить в smoke именно развернутого артефакта и как трактовать отказ одного обязательного шага?
```

`Smoke Test` отвечает на один вопрос: «приложение вообще живо после деплоя?» Это не подробная проверка фич, а быстрый чек самых базовых функций -- поднялся ли сервис, отвечает ли health-check, грузится ли главная страница, жив ли API. Цель состоит в раннем обнаружении блокирующей проблемы. Бюджет задаёт команда. Для развёрнутого артефакта smoke должен обращаться именно к его адресу через границу, которую надо проверить. Если дым пошёл, регрессию запускать смысла нет -- сначала чинят базовую работоспособность.

**Аналогия:** как проверить, что машина заводится, перед тем как тестировать кондиционер и стеклоподъёмники.

**Локальная проверка до выкладки**

```java
@Tag("smoke")
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class SmokeTest {

    @LocalServerPort
    int port;

    @Test
    void healthCheckShouldReturnUp() {
        given().port(port)
        .when().get("/actuator/health")
        .then().statusCode(200).body("status", equalTo("UP"));
    }

    @Test
    void mainPageShouldLoad() {
        given().port(port)
        .when().get("/")
        .then().statusCode(200);
    }

    @Test
    void apiShouldRespond() {
        given().port(port)
        .when().get("/api/version")
        .then().statusCode(200).body("version", notNullValue());
    }
}
```

```bash
# Запуск только smoke-тестов, если build.gradle считывает includeTags
./gradlew test -PincludeTags=smoke
```

Листинг с `RANDOM_PORT` проверяет приложение, поднятое тестом, до деплоя. После деплоя runner получает base URL конкретного ingress и проверяет readiness и критичное чтение каталога через него. Обязательная неудачная проверка блокирует допуск трафика по политике релиза.

**Проверка после выкладки**. В изолированном стенде `candidateIngress` ведёт к кандидату, `expectedBuild` приходит из задания релиза. Фикстура содержит товар `demo`. Заголовок выставляет обслужившая реплика. Общий дедлайн задаёт runner.

```java
given().baseUri(candidateIngress).when().get("/actuator/health/readiness")
    .then().statusCode(200).body("status", equalTo("UP"));
given().baseUri(candidateIngress).when().get("/api/catalog/demo")
    .then().statusCode(200).header("X-Build-Id", equalTo(expectedBuild))
    .body("id", equalTo("demo"));
```

Если старая реплика вернёт 200 с другим идентификатором, проверка версии остановит допуск.

## Q38. Как автоматизировать Regression Testing?

```text
PR изменил общий расчёт скидок, которым пользуются checkout и возвраты. Бюджет PR 10 минут, полный набор занимает 45 минут. Есть карта зависимостей и ночной runner. Как выбрать срез для PR и где проверить области, которые карта могла не учесть?
```

`Regression Testing` -- повторный прогон существующих тестов, чтобы убедиться, что новое изменение не сломало то, что раньше работало. Это страховка от регрессий: добавили фичу A и нечаянно задели фичу B. Проблема в том, что со временем набор разрастается до тысяч тестов и гонять его целиком на каждый коммит становится слишком долго. Поэтому регрессию оптимизируют -- запускают не всё подряд, а с умом:

- **Risk-based** -- приоритизировать тесты по зоне риска: то, что менялось и критично, проверяем в первую очередь.
- **Impact Analysis** -- запускать только тесты, которые затрагивают изменённые файлы; экономит время на нерелевантном.
- **Tiered Execution** -- быстрые тесты на каждый коммит, тяжёлый полный прогон -- ночью (nightly), когда никто не ждёт фидбэк.

```groovy
// Gradle task для regression-тестов
tasks.register('regressionTest', Test) {
    testClassesDirs = sourceSets.test.output.classesDirs
    classpath = sourceSets.test.runtimeClasspath
    useJUnitPlatform { includeTags 'regression' }
    maxParallelForks = 4
    failFast = false  // прогнать все, даже при падении
    reports.html.required = true
}
```

Для общего расчёта в PR берут быстрые проверки границы и затронутых checkout и возвратов. Полный независимый прогон обнаруживает ошибки карты зависимостей и побочные эффекты, которые срез пропустил.

## Q39. (!) Что такое Mutation Testing?

```text
JDK 21. Правило скидки discount = total >= 100. PIT предлагает заменить >= на >, текущие тесты проверяют только 99 и 101 и проходят и на оригинале, и на мутанте. Какая фикстура различает реализации и что означает статус мутанта до её добавления?
```

`Mutation Testing` отвечает на вопрос, который покрытие обойти не может: «а ваши тесты вообще что-нибудь проверяют?» Высокий coverage показывает лишь, что строка *выполнилась*, а не что её поведение *проверено* -- тест мог пройти строку и не сделать ни одного значимого assert. Мутационное тестирование ломает это притворство: инструмент намеренно вносит в код мелкие баги (мутации) и смотрит, заметят ли их тесты.

Сначала нужен зелёный базовый прогон. `KILLED` означает, что тест обнаружил эффект мутации. `SURVIVED` означает, что исполнившиеся на мутанте тесты его не убили. `NO_COVERAGE` означает отсутствие покрытия мутации. Эквивалентный мутант может выжить при любых наблюдаемых входах. В условии мутант не эквивалентен: при `total = 100` результат меняется. Типичные мутации:
- замена `>` на `>=` (off-by-one в граничных условиях);
- замена `true` на `false`;
- удаление вызова метода;
- замена `+` на `-`;
- замена возвращаемого значения на `null`.

```groovy
// build.gradle -- PIT (pitest)
plugins {
    id 'info.solidsoft.pitest' version '1.15.0'
}

pitest {
    targetClasses = ['com.example.service.*']
    targetTests = ['com.example.service.*Test']
    mutators = ['DEFAULTS']       // Стандартный набор мутаций
    timestampedReports = false
    outputFormats = ['HTML', 'XML']
    mutationThreshold = 80        // Порог проекта для mutation coverage
}
```

```bash
./gradlew pitest
# Отчёт: build/reports/pitest/index.html
```

Порог 80% здесь иллюстрирует настройку проекта. PIT различает распространённый показатель mutation coverage и процент обнаруженных среди покрытых мутантов (test strength). При сравнении прогонов фиксируйте выбранные mutators, область и правила учёта статусов. Для Jupiter подключают совместимый `pitest-junit5-plugin`. [PIT Quick Start](https://pitest.org/quickstart/maven/) · [PIT Basic Concepts](https://pitest.org/quickstart/basic_concepts/)

## Q40. Как оценить качество тестового покрытия?

```text
На JDK 21 JaCoCo показал 100% всех исполняемых строк метода if (total >= 100) return 10; else return 0; покрыты обе ветви значениями 99 и 101. Условие >= заменили на >, оба теста остались зелёными. Что говорят три сигнала о проверке границы?
```

Ключевая мысль: `Code Coverage` -- метрика *необходимая, но недостаточная*. 100% покрытия легко набить тестами без единого осмысленного assert -- код выполнился, но ничего не проверено. Поэтому смотрят не на одно число, а на разные виды покрытия, и подкрепляют их мутационным тестированием.

**Почему виды покрытия различаются.** Line coverage считает строки и легко обманывается: одна строка `if (a && b)` засчитывается выполненной, даже если вы не проверили ветку, где `b == false`. Branch coverage честнее -- требует пройти оба исхода ветвления. А mutation coverage идёт ещё дальше: проверяет, что тесты не просто *прошли* код, но и *поймали бы* в нём ошибку.

| Тип покрытия | Что измеряет | Инструмент |
|-------------|-------------|-----------|
| Line Coverage | % выполненных строк | `JaCoCo` |
| Branch Coverage | % покрытых ветвлений (if/else) | `JaCoCo` |
| Mutation Coverage | % обнаруженных мутаций | `PIT` |
| Path Coverage | % пройденных путей | Теоретическая метрика |

```groovy
// build.gradle -- JaCoCo с порогами
jacocoTestCoverageVerification {
    violationRules {
        rule {
            limit {
                counter = 'LINE'
                value = 'COVEREDRATIO'
                minimum = 0.80  // 80% line coverage
            }
        }
        rule {
            limit {
                counter = 'BRANCH'
                value = 'COVEREDRATIO'
                minimum = 0.70  // 70% branch coverage
            }
        }
    }
}

jacocoTestCoverageVerification.dependsOn test
check.dependsOn jacocoTestCoverageVerification
```

Пороги покрытия задаёт команда по риску и области кода. Обе ветви и все строки в примере исполнились, но тесты пропускают ошибку ровно на границе. Добавьте `total = 100` и проверку ожидаемого значения. JaCoCo считает ветви для `if` и `switch` по байткоду; обработку исключений этот счётчик как ветви не учитывает. [JaCoCo Coverage Counters](https://www.jacoco.org/jacoco/trunk/doc/counters.html)

## Q41. Как спроектировать архитектуру тестового фреймворка?

```text
В 25 тестах дублируются URL и токен фикстуры, DOM-локаторы и бизнес-шаги оформления. Предстоит заменить WebDriver на Playwright, сценарий и контракт тестовых данных сохраняются. Куда вынести каждый вид деталей и где оставить утверждения о поведении?
```

```mermaid
flowchart LR
    A[25 тестов] --> B[Дубли URL, токена, локаторов и шагов]
    C[Замена WebDriver на Playwright] ~~~ B
```

Тестовый код -- такой же продукт, как и боевой, и без архитектуры он быстро превращается в копипасту, которую больно поддерживать. Решение -- слои с чёткой ответственностью: тест описывает сценарий, шаги собирают его из действий, Page Object'ы и API-клиенты знают «как», а инфраструктура (WebDriver, RestAssured, Testcontainers) спрятана в самом низу. Зависимости идут только сверху вниз: при смене инструмента правится один слой, а тесты остаются нетронутыми.

```mermaid
graph TB
    subgraph Слои тестового фреймворка
        TESTS[Тесты<br/>LoginTest, OrderApiTest]
        STEPS[Step Library<br/>LoginSteps, OrderSteps]
        PAGES[Page Objects / API Clients<br/>LoginPage, OrderApi]
        UTILS[Утилиты<br/>TestDataBuilder, WaitHelper]
        CONFIG[Конфигурация<br/>BaseTest, TestConfig]
        INFRA[Инфраструктура<br/>WebDriver, RestAssured, Testcontainers]
    end

    TESTS --> STEPS --> PAGES --> INFRA
    TESTS --> UTILS
    TESTS --> CONFIG
    PAGES --> UTILS
    CONFIG --> INFRA
```

**Принципы хорошего фреймворка:**
1. **DRY** -- общие действия в базовых классах и утилитах
2. **Separation of Concerns** -- тесты не знают о деталях реализации
3. **Configuration over Code** -- окружение, таймауты, URL в конфигах
4. **Self-documenting** -- тест читается как спецификация
5. **Fast Feedback** -- быстрые тесты запускаются первыми

## Q42. (!) Что такое Test Maintenance Strategy?

```text
За месяц 15 падений одного критичного теста вызваны заменой локатора, два теста дублируют одну и ту же проверку, ответственного нет. Политика временного карантина требует владельца, срок и отдельный отчёт. Как восстановить сигнал и уменьшить стоимость сопровождения?
```

Тест пишут один раз, а поддерживают годами -- и суммарная стоимость поддержки обычно превышает стоимость написания. Стратегия maintenance -- это осознанное управление тестовым набором, чтобы он не превратился в обузу, которую все боятся трогать. Без неё набор деградирует: тесты накапливаются, дублируются, ломаются от каждого рефакторинга, и в какой-то момент команда начинает отключать «мешающие» проверки.

**Признаки, что пора вмешаться:**
- тесты ломаются при рефакторинге, хотя поведение не менялось (хрупкие тесты -- завязка на детали реализации);
- время прогона растёт из-за дублирования;
- никто в команде не может объяснить, что именно проверяет тест;
- рост flaky rate относительно привычного уровня и критичности сценария.

**Практики поддержки:**
- **Ревью тестов наравне с боевым кодом** -- тестовый код тоже проходит код-ревью, иначе качество поплывёт.
- **Удаление устаревших тестов** -- мёртвый или дублирующий тест хуже его отсутствия: он замедляет прогон и создаёт ложное чувство покрытия.
- **Мониторинг test health** -- дашборд с pass rate, временем прогона и flaky rate, чтобы видеть деградацию заранее.
- **Ownership** -- у каждого теста есть команда-владелец, иначе чинить красное некому.

## Q43. Как организовать тестирование микросервисов?

```text
OrderService хранит заказ в PostgreSQL, читает профиль из UserService и публикует событие подтверждения. Требуется проверить бизнес-правило, миграцию и запись, совместимость формата ответа профиля и один реальный путь до доставки события. Как распределить проверки по уровням?
```

```mermaid
flowchart LR
    O[OrderService] --> P[(PostgreSQL)]
    O --> U[UserService]
    O --> E[Событие подтверждения]
```

В микросервисах E2E-тесты особенно дороги и хрупки: чтобы прогнать один сценарий, нужно поднять десяток сервисов, и падение может случиться по любой из множества причин. Поэтому пирамиду адаптируют -- основную проверку смещают вниз, а сквозной слой делают тонким. Ключевую роль играет contract testing: он проверяет объявленные взаимодействия пары сервисов без поднятия всей системы. Исполнимый сквозной путь остаётся нужен для проверки доставки сообщения и конфигурации нескольких сервисов вместе.

```mermaid
graph TB
    subgraph Стратегия тестирования микросервисов
        UNIT[Unit-тесты<br/>Внутри каждого сервиса]
        COMPONENT[Component-тесты<br/>Один сервис + Testcontainers]
        CONTRACT[Contract-тесты<br/>Pact / Spring Cloud Contract]
        E2E[E2E-тесты<br/>Все сервисы + staging]
    end

    UNIT --> COMPONENT --> CONTRACT --> E2E
```

| Уровень | Что тестирует | Инструменты | Кто владеет |
|---------|-------------|------------|-------------|
| Unit | Бизнес-логика изолированно | `JUnit`, `Mockito` | Команда сервиса |
| Component | Один сервис целиком | `Testcontainers`, `WireMock` | Команда сервиса |
| Contract | API-совместимость | `Pact`, `Spring Cloud Contract` | Обе команды |
| E2E | End-to-end сценарии | `REST Assured`, `Selenium` | QA-команда |

## Q44. Что такое Test Doubles и какие виды бывают?

```text
Тесту расчёта цены зависимость должна вернуть заранее заданный курс. Второй тест должен подтвердить одну отправку уведомления с id заказа. Третий хранит несколько заказов в памяти и реально читает их по id. Что обозначают эти три роли тестовых дублей?
```

`Test Double` (термин ввёл Джерард Месарош, по аналогии с дублёром в кино) -- зонтичное название для любого объекта, который подставляют вместо настоящей зависимости в тесте. Это нужно, чтобы изолировать проверяемый код: убрать медленную БД, недоступный внешний сервис или непредсказуемое поведение и сделать тест быстрым и детерминированным.

Часто все дубли называют «моками», но это пять разных вещей. Главное различие -- что именно они умеют и проверяют:

| Вид | Описание | Пример |
|-----|---------|--------|
| `Dummy` | Передаётся, но не используется | `new DummyLogger()` |
| `Stub` | Возвращает заранее заданные значения | `when(repo.findById(1)).thenReturn(user)` |
| `Spy` | Записывает вызовы для последующей проверки | Дубль, сохраняющий полученные события; у Mockito `@Spy` также вызывает реальные методы по умолчанию |
| `Mock` | Программируемый объект с проверкой вызовов | `verify(repo).save(any())` |
| `Fake` | Рабочая, но упрощённая реализация | In-memory repository |

**Ключевое различие -- Stub против Mock.** Stub отвечает на вопрос «что вернёт зависимость» (проверяем *состояние*: с такими данными метод вернул то-то). Mock отвечает на вопрос «как мы с зависимостью взаимодействовали» (проверяем *поведение*: метод был вызван, нужное число раз, с нужными аргументами). Fake же -- не заглушка, а полноценная, но облегчённая реализация (in-memory вместо настоящей БД), которую можно использовать и в нескольких тестах сразу.

```java
// Stub -- возвращает заданное значение
when(userRepository.findByEmail("john@example.com"))
    .thenReturn(Optional.of(new User("john@example.com", "John")));

// Mock -- проверяем, что метод был вызван
userService.deleteUser(1L);
verify(userRepository).deleteById(1L);

// Spy -- частичный мок
@Spy
UserService userService;
// Реальные методы работают, но можно переопределить отдельные
doReturn(cachedUser).when(userService).loadFromCache(1L);

// Fake -- упрощённая реализация
class InMemoryUserRepository implements UserRepository {
    private final Map<Long, User> store = new ConcurrentHashMap<>();

    @Override
    public Optional<User> findById(Long id) { return Optional.ofNullable(store.get(id)); }

    @Override
    public User save(User user) { store.put(user.getId(), user); return user; }
}
```

Подробнее о моках и стабах -- в [Unit Testing](unit-testing-interview.md).

## Q45. Best practices для автоматизации тестирования?

```text
Первый UI-тест создаёт открытый заказ и передаёт его id двум другим тестам. Оба должны начинаться с открытого заказа. Один отменяет его, второй проверяет, что заказ можно изменить, и заодно проверяет другую независимую операцию. После отмены изменение недоступно, между тестами статус не восстанавливают. На CI безусловный retry скрывает сбои. Команде нужны запуск каждого сценария отдельно и в любом порядке, обязательные критичные проверки и видимые в отчёте сбои даже после успешного повтора. Что изменить в тестах и в отчёте?
```

Эти правила объединяет одна цель -- сделать тесты быстрыми, надёжными и дешёвыми в поддержке. Тест, которому не доверяют (flaky) или который долго гоняется, рано или поздно перестают запускать, и его ценность падает до нуля.

1. **Следуйте пирамиде тестирования** -- больше unit, меньше E2E
2. **Тесты должны быть изолированы** -- каждый тест независим
3. **Тесты должны быть быстрыми** -- медленные тесты не запускают
4. **Имена тестов -- это документация** -- `shouldReturn404WhenUserNotFound()`, не `test1()`
5. **AAA / Given-When-Then** -- чёткая структура каждого теста
6. **Не тестируйте фреймворк** -- не проверяйте, что `Spring` работает
7. **Один сценарий поведения**: несколько утверждений могут описывать один результат, например код HTTP и содержимое одного ответа
8. **CI/CD gate** -- тесты блокируют деплой при падении
9. **Flaky под наблюдением**: сохраняйте все попытки, назначайте владельца и срок устранения причины
10. **Test data as code** -- тестовые данные версионируются вместе с кодом
11. **Мониторьте тестовый health** -- pass rate, execution time, coverage тренды

## Q46. (!) Как реализовать Page Object Model с Playwright для Java?

```text
Playwright Java 1.48 и JUnit Jupiter 5.11. На login есть Email, Password и кнопка Sign in. При успехе появляется welcome-message, при отказе остаётся login с role=alert. Сообщения загружаются асинхронно. У каждого теста отдельный BrowserContext, доступ к Playwright идёт из одного потока. Как устроить объекты страниц и дождаться нужного текста?
```

В Playwright Java `Locator` повторно разрешает элемент при действиях. Auto-wait проверяет применимые условия действия, а повторяемый web assert ждёт наблюдаемый результат приложения. `getByRole` и `getByLabel` используют доступное представление страницы, но отдельная проверка доступности всё равно нужна. [Playwright Java Locators](https://playwright.dev/java/docs/locators) · [Assertions](https://playwright.dev/java/docs/test-assertions)

```java
// Страница: LoginPage.java
public class LoginPage {

    private final Page page;

    // Локаторы – рекомендуется использовать роли и текст вместо CSS
    private final Locator emailInput;
    private final Locator passwordInput;
    private final Locator submitButton;
    private final Locator errorMessage;

    public LoginPage(Page page) {
        this.page = page;
        this.emailInput = page.getByLabel("Email");
        this.passwordInput = page.getByLabel("Password");
        this.submitButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in"));
        this.errorMessage = page.getByRole(AriaRole.ALERT);
    }

    public LoginPage navigate() {
        page.navigate("https://app.example.com/login");
        return this;
    }

    public DashboardPage loginAs(String email, String password) {
        emailInput.fill(email);
        passwordInput.fill(password);
        submitButton.click();
        return new DashboardPage(page);
    }

    public LoginPage loginWithInvalidCredentials(String email, String password) {
        emailInput.fill(email);
        passwordInput.fill(password);
        submitButton.click();
        return this;
    }

    public Locator errorMessage() {
        return errorMessage;
    }
}

// Страница: DashboardPage.java
public class DashboardPage {
    private final Locator welcomeMessage;

    public DashboardPage(Page page) {
        this.welcomeMessage = page.getByTestId("welcome-message");
    }

    public Locator welcomeMessage() {
        return welcomeMessage;
    }
}

// Тест с Playwright + JUnit 5
@Execution(ExecutionMode.SAME_THREAD)
@ExtendWith(PlaywrightExtension.class)  // кастомный extension
class LoginFlowTest {

    @Test
    void shouldLoginSuccessfully(Page page) {
        DashboardPage dashboard = new LoginPage(page)
            .navigate()
            .loginAs("alice@example.com", "secret123");

        assertThat(dashboard.welcomeMessage()).containsText("Welcome, Alice");
    }

    @Test
    void shouldShowErrorOnInvalidCredentials(Page page) {
        LoginPage login = new LoginPage(page)
            .navigate()
            .loginWithInvalidCredentials("wrong@example.com", "bad-password");

        assertThat(login.errorMessage()).hasText("Invalid email or password");
    }
}

// PlaywrightExtension.java
public class PlaywrightExtension implements BeforeAllCallback, AfterAllCallback,
                                            BeforeEachCallback, AfterEachCallback,
                                            ParameterResolver {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    @Override
    public void beforeAll(ExtensionContext ctx) {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(true));
    }

    @Override
    public void beforeEach(ExtensionContext ctx) {
        context = browser.newContext();
        page = context.newPage();
    }

    @Override
    public void afterEach(ExtensionContext ctx) {
        if (context != null) context.close();
    }

    @Override
    public void afterAll(ExtensionContext ctx) {
        try {
            if (browser != null) browser.close();
        } finally {
            if (playwright != null) playwright.close();
        }
    }

    @Override
    public boolean supportsParameter(ParameterContext param, ExtensionContext ctx) {
        return param.getParameter().getType().equals(Page.class);
    }

    @Override
    public Object resolveParameter(ParameterContext param, ExtensionContext ctx) {
        return page;
    }
}
```

### Playwright vs Selenium

| Критерий | Playwright | Selenium |
|----------|-----------|---------|
| Авто-ожидание | Встроено | `WebDriverWait` вручную |
| Браузерные контексты | Изолированные (инкогнито) | Один сеанс |
| Скорость | Зависит от профиля и окружения | Зависит от профиля и окружения |
| API | Синхронный (Java) | Синхронный |
| Скриншоты/видео | Скриншоты и запись видео через Java API | Скриншоты через `TakesScreenshot`, запись зависит от окружения |
| Сетевые перехваты | `page.route()` | Дополнительные библиотеки |

Учебный URL заменяют адресом локальной фикстуры. Статический импорт `assertThat` берут из `PlaywrightAssertions`. Для параллельных тестов не разделяйте такой экземпляр Playwright между потоками: выделите отдельного владельца или обеспечьте корректную сериализацию вызовов. Контекст на тест изолирует браузерное состояние, а не записи серверной БД. [Playwright Java Multithreading](https://playwright.dev/java/docs/multithreading)

## Q47. Как писать Gherkin-сценарии и шаговые определения в Cucumber?

```text
Cucumber JVM 7, Gherkin с Background из одного шага и одним Scenario Outline с тремя строками Examples. Запускают только Outline, без повторов и фильтрации строк. Подготовка успешна.
Given пользователь пытается заказать товар на <amount> USD
When заказ отправляется на обработку
Then код "<error>"
Строки amount и error равны (0, ZERO), (-10, NEGATIVE), (1000000, LIMIT). Сколько запусков, сколько раз выполнится Background и как связать значения со step definition?
```

Сценарий на Gherkin строится по структуре Given-When-Then: **Given** -- предусловие (что уже есть), **When** -- действие пользователя, **Then** -- ожидаемый результат. Несколько полезных приёмов делают `.feature`-файл выразительнее:

- **Background** выполняется перед каждым сценарием и каждой строкой `Examples` в своей области, после `Before` hooks.
- **Scenario Outline** + **Examples** -- параметризация: один сценарий прогоняется на таблице входов (это BDD-аналог data-driven-тестов).

Текст сценария связывается с кодом через step definitions -- методы с аннотациями `@Given`/`@When`/`@Then`, где `{string}` и `{double}` захватывают значения из строки сценария и передают их в метод.

```gherkin
# src/test/resources/features/order.feature
Feature: Управление заказами
  Как зарегистрированный пользователь
  Я хочу создавать и отслеживать заказы
  Чтобы получать товары

  Background:
    Given пользователь "alice@example.com" авторизован

  Scenario: Успешное создание заказа
    Given товар "Spring Boot in Action" стоит 29.99 и есть в наличии
    When пользователь добавляет товар в корзину и оформляет заказ
    Then заказ создан со статусом "PENDING"
    And пользователь получает email-подтверждение

  Scenario Outline: Отклонение заказа с некорректной суммой
    Given пользователь пытается заказать товар на <amount> USD
    When заказ отправляется на обработку
    Then код "<error>"

    Examples:
      | amount  | error    |
      | -10     | NEGATIVE |
      | 0       | ZERO     |
      | 1000000 | LIMIT    |
```

```java
// OrderFixture предоставляет локальные данные, отправку заказа и приёмник писем.
@CucumberContextConfiguration
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class OrderStepDefinitions {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private OrderFixture fixture;
    private int amount;
    private ResponseEntity<ErrorDto> refusal;

    private ResponseEntity<OrderDto> lastResponse;
    private String authToken;

    @Given("пользователь {string} авторизован")
    public void userIsAuthenticated(String email) {
        // Получаем JWT-токен для тестового пользователя
        this.authToken = fixture.tokenFor(email);
    }

    @Given("товар {string} стоит {double} и есть в наличии")
    public void productIsAvailable(String name, double price) {
        fixture.assertAvailable(name, price);
    }

    @When("пользователь добавляет товар в корзину и оформляет заказ")
    public void userPlacesOrder() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(authToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        CreateOrderRequest request = new CreateOrderRequest("Spring Boot in Action", 1);
        lastResponse = restTemplate.exchange(
            "/api/v1/orders",
            HttpMethod.POST,
            new HttpEntity<>(request, headers),
            OrderDto.class
        );
    }

    @Then("заказ создан со статусом {string}")
    public void orderHasStatus(String expectedStatus) {
        assertThat(lastResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(lastResponse.getBody().getStatus()).isEqualTo(expectedStatus);
    }

    @Then("пользователь получает email-подтверждение")
    public void userReceivesConfirmationEmail() {
        assertThat(fixture.receivedConfirmationFor(lastResponse.getBody().getId()))
            .isTrue();
    }

    @Given("пользователь пытается заказать товар на {int} USD")
    public void specifyAmount(int value) {
        amount = value;
    }

    @When("заказ отправляется на обработку")
    public void submit() {
        refusal = fixture.submitUsd(authToken, amount);
    }

    @Then("код {string}")
    public void verifyCode(String expected) {
        assertThat(refusal.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(refusal.getBody().getCode()).isEqualTo(expected);
    }
}

// Запуск Cucumber с JUnit 5
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.example.steps")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-report.html")
class CucumberTestSuite { }
```

Для выбранного Outline получатся три запуска и три выполнения Background. При запуске всего файла добавляется отдельный успешный сценарий со своим Background. После подстановки `Then код "NEGATIVE"` кавычки позволяют `{string}` извлечь `NEGATIVE`. Сумму без кавычек принимает `{int}`. Поля glue принадлежат сценарию. Локальная фикстура возвращает ответ 400 с DTO ошибки и проверяет доставку письма по ID заказа в пределах таймаута. [Gherkin Reference](https://cucumber.io/docs/gherkin/reference/)

## Q48. Как организовать TestNG Suite для параллельного запуска?

```text
TestNG 7.9.0, один блок <test>, parallel="classes" и thread-count="2". В нём два класса по два обычных метода, плюс один метод первого класса с @DataProvider(parallel = true) на трёх строках. Общего пула провайдера и обычных тестов не включали. Где возможна одновременная работа и какие данные нельзя разделять?
```

В TestNG конфигурация запуска вынесена в XML-файл `testng.xml` -- это удобно тем, что менять стратегию параллелизма можно без перекомпиляции кода. Ключевые ручки:

- **`parallel`** задаёт уровень распараллеливания. В `methods` обычные методы могут идти одновременно. В `classes` обычные методы одного класса идут в одном потоке, классы могут выполняться одновременно. В `tests` единица параллелизма соответствует блоку `<test>`. `thread-count` задаёт размер обычного пула.
- **`groups`** позволяют тегировать тесты (`smoke`, `functional`) и запускать только нужный срез -- например, smoke на каждый коммит, полную регрессию ночью.
- **`DataProvider`** с `parallel = true` распараллеливает прогон одного теста по набору данных.
- **`RetryAnalyzer`** -- механизм автоперезапуска упавших тестов (та же временная мера для flaky, что и `@RetryingTest` в JUnit).

```xml
<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">
<suite name="OrderTests" parallel="classes" thread-count="2">
    <test name="API Tests">
        <classes>
            <class name="com.example.tests.OrdersTest"/>
            <class name="com.example.tests.UsersTest"/>
        </classes>
    </test>
</suite>
```

В этом `testng.xml` нет фильтра групп. Чтобы увидеть распределение работы без внешнего API, запишите в журнал имя метода, метку строки и поток. Сохраните каждый класс в отдельном файле.

```java
// OrdersTest.java
package com.example.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class OrdersTest {
    @Test(groups = "smoke")
    public void cancel() {
        log("OrdersTest.cancel");
    }

    @Test(groups = "functional")
    public void read() {
        log("OrdersTest.read");
    }

    @DataProvider(name = "orders", parallel = true)
    public Object[][] orders() {
        return new Object[][] {{"A"}, {"B"}, {"C"}};
    }

    @Test(groups = "functional", dataProvider = "orders")
    public void create(String row) {
        log("OrdersTest.create row=" + row);
    }

    static void log(String operation) {
        System.out.printf("%s thread=%s%n", operation, Thread.currentThread().getName());
    }
}
```

```java
// UsersTest.java
package com.example.tests;

import org.testng.annotations.Test;

public class UsersTest {
    @Test(groups = "smoke")
    public void rename() {
        OrdersTest.log("UsersTest.rename");
    }

    @Test(groups = "functional")
    public void read() {
        OrdersTest.log("UsersTest.read");
    }
}
```

Проверьте в журнале семь вызовов. У каждого класса два обычных метода выполняются на одном потоке. Для `create` должны появиться все три метки `A`, `B`, `C` в произвольном порядке. Если в `<test>` перед `<classes>` добавить `<groups><run><include name="smoke"/></run></groups>`, останутся только `cancel` и `rename`. Метод `create` входит в `functional`, поэтому при таком отборе строки провайдера в журнал не попадут.

Отдельно можно подключить повтор к одному обычному методу через `@Test(groups = "smoke", retryAnalyzer = RetryAnalyzer.class)`.

```java
package com.example.tests;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

// RetryAnalyzer для временного повтора одного непараметризованного теста
public class RetryAnalyzer implements IRetryAnalyzer {
    // Этот минимальный analyzer рассчитан на один непараметризованный метод.
    private int retryCount;
    private static final int MAX_RETRIES = 2;

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < MAX_RETRIES) {
            retryCount++;
            return true;
        }
        return false;
    }
}
```

В TestNG 7.9.0 `@DataProvider(parallel = true)` при стандартной конфигурации использует отдельный пул, которым управляет `data-provider-thread-count`. Поэтому `thread-count=2` не ограничивает общее число одновременно выполняемых случаев. Не храните изменяемый результат вызова, заказ или сессию в общем поле экземпляра теста. `IRetryAnalyzer` подключают через `@Test(retryAnalyzer = ...)` или назначают аннотации через transformer. Для параллельных параметризованных retry нужен независимый учёт попыток каждого случая. [TestNG 7.9.0, Parallelism and Retries](https://testng.org/) · [Data Providers](https://testng.org/parameters.html)

## Q49. (!) Как применять паттерн Screenplay в автоматизации?

```text
Serenity Screenplay 4.2.34 и Playwright Java 1.48. Алиса входит через UI, создаёт заказ через локальный API и проверяет текущий статус отдельным GET по ID из ответа POST. Тесты используют один BrowserContext на сценарий и отдельные данные на актора. В терминах Screenplay куда вынести доступ к браузеру и API, действие оформления и чтение статуса?
```

**Screenplay Pattern** -- объектно-ориентированная альтернатива Page Object Model. Он возникает там, где POM упирается в потолок: на больших проектах Page Object'ы разрастаются и нарушают single responsibility -- один класс знает и про локаторы, и про бизнес-действия, и про ожидания. Screenplay меняет точку зрения: в центре не *страница*, а *актор* -- пользователь, который чего-то добивается. Это естественнее ложится на язык сценариев и лучше масштабируется на многоканальные тесты (UI + API в одном потоке).

Модель состоит из четырёх понятий:
- **Actor** (актор) -- кто действует, например «Алиса».
- **Abilities** (способности) -- чем актор умеет пользоваться: браузером, API, базой.
- **Tasks** (задачи) -- что он делает: залогиниться, оформить заказ; задачи композируются из других задач.
- **Questions** (вопросы) -- что проверяем: какой статус у заказа, какая сумма в корзине.

```
Actor "Alice"
  ├── Abilities: UsePage, CallAnApi, InteractWithDatabase
  ├── Tasks (что сделать): PlaceOrder, Login, AddItemToCart
  └── Questions (что проверить): TheOrderStatus, TheCartTotal
```

```java
// Собственные адаптеры. Каждый публичный тип находится в своём файле.
public record UsePage(com.microsoft.playwright.Page page) implements Ability {}

public class CallAnApi implements Ability {
    private final String baseUrl;

    private CallAnApi(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public static CallAnApi at(String baseUrl) {
        return new CallAnApi(baseUrl);
    }

    public static CallAnApi as(Actor actor) {
        return actor.abilityTo(CallAnApi.class);
    }

    public <T> T get(String path, Class<T> responseType) {
        return RestAssured.given().baseUri(baseUrl).get(path)
            .then().statusCode(200).extract().as(responseType);
    }

    public <T> T post(String path, Object body, Class<T> responseType) {
        return RestAssured.given().baseUri(baseUrl).contentType("application/json")
            .body(body).post(path).then().statusCode(201).extract().as(responseType);
    }
}

// Tasks
public class PlaceOrder implements Task {
    private final CreateOrderRequest request;

    public PlaceOrder(CreateOrderRequest request) {
        this.request = request;
    }

    public static PlaceOrder with(CreateOrderRequest request) {
        return new PlaceOrder(request);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        CallAnApi api = CallAnApi.as(actor);
        OrderDto order = api.post("/orders", request, OrderDto.class);
        actor.remember("lastOrderId", order.getId());
    }
}

// Questions
public class TheOrderStatus implements Question<String> {
    public static TheOrderStatus forLastOrder() {
        return new TheOrderStatus();
    }

    @Override
    public String answeredBy(Actor actor) {
        Long id = actor.recall("lastOrderId");
        return CallAnApi.as(actor).get("/orders/" + id, OrderDto.class).getStatus();
    }
}

// Тест с паттерном Screenplay
@Test
void aliceShouldPlaceOrderSuccessfully() {
    Actor alice = Actor.named("Alice")
        .whoCan(CallAnApi.at("http://localhost:8080"))
        .whoCan(new UsePage(page));

    alice.attemptsTo(
        Login.withCredentials("alice@example.com", "secret"),
        PlaceOrder.with(new CreateOrderRequest("Book", 1))
    );

    assertThat(alice.asksFor(TheOrderStatus.forLastOrder()))
        .isEqualTo("PENDING");
}
```

В примере `Login` получает страницу через `actor.abilityTo(UsePage.class).page()`. Локальная API-фикстура выделена Алисе и не требует переноса cookies из браузера. Если API требует авторизацию, его клиент получает сеанс того же актора явно. `OrderDto.getId()` возвращает `Long`. В успешной фикстуре состояние остаётся `PENDING` до чтения. Если после POST оно сменилось на `FAILED`, проверка GET упадёт, хотя сохранённый ответ POST по-прежнему содержал бы `PENDING`. Повторное чтение не создаёт второй заказ.

### Screenplay vs Page Object

| Критерий | Page Object | Screenplay |
|----------|------------|----------|
| Фокус | Страница/компонент | Действие актора |
| Переиспользование | Через объекты страниц и компонентов | Через композицию задач и способностей |
| Читаемость | Хорошая | Отличная (близко к Gherkin) |
| Сложность | Низкая | Выше (нужно освоить концепцию) |
| Рекомендуется | Простые UI-проекты | Сложные, многоканальные тесты |

## Q50. Как тестировать GraphQL API?

```text
POST /graphql, Content-Type ответа application/graphql-response+json. Сервер вернул HTTP 200 и {"data":{"order":{"id":"42","eta":null}},"errors":[{"message":"ETA unavailable","path":["order","eta"]}]}. SDL: order: Order, id: ID!, eta: String. Как проверить частичный результат и чем он отличается от ошибки валидации запроса?
```

Для примеров приложение предоставляет `POST /graphql`. Транспортный статус, валидация документа и результат выполнения операции проверяются раздельно. Ошибка поля может сопровождать частичные `data` и содержать `errors[].path`. Если ошибка случилась до выполнения, например при валидации документа, поля `data` в GraphQL-ответе нет. HTTP-статус зависит от типа ответа и контракта сервера. Проект GraphQL over HTTP различает `application/json` и `application/graphql-response+json`. [GraphQL Response, September 2025](https://spec.graphql.org/September2025/#sec-Response) · [GraphQL over HTTP](https://graphql.github.io/graphql-over-http/draft/#sec-Status-Codes)

В Spring для этого есть `GraphQlTester` -- он умеет навигировать по ответу через `path(...)` и удобно проверять и данные, и ошибки. Альтернатива -- слать сырой JSON через REST Assured, когда тестируете GraphQL «снаружи», как обычный HTTP-сервис.

```java
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureHttpGraphQlTester
class GraphQLOrderApiTest {

    @Autowired
    private HttpGraphQlTester graphQlTester;  // Spring Boot 3.3, Spring for GraphQL 1.3

    @MockBean
    private OrderService orderService;

    @Test
    void shouldQueryOrder() {
        when(orderService.findById(1L))
            .thenReturn(new Order(1L, "Alice", BigDecimal.valueOf(99.99), "PENDING"));

        graphQlTester.documentName("getOrder")  // из src/test/resources/graphql-test/getOrder.graphql
            .variable("id", 1)
            .execute()
            .path("order.id").entity(String.class).isEqualTo("1")
            .path("order.customerName").entity(String.class).isEqualTo("Alice")
            .path("order.status").entity(String.class).isEqualTo("PENDING");
    }

    @Test
    void shouldCreateOrderMutation() {
        Order created = new Order(42L, "Bob", BigDecimal.TEN, "PENDING");
        when(orderService.create(any())).thenReturn(created);

        graphQlTester.document("""
            mutation {
              createOrder(input: {customerId: 1, amount: 10.00}) {
                id
                status
              }
            }
            """)
            .execute()
            .path("createOrder.id").entity(String.class).isEqualTo("42")
            .path("createOrder.status").entity(String.class).isEqualTo("PENDING");
    }

    @Test
    void shouldHandleApplicationValidationError() {
        graphQlTester.document("""
            mutation {
              createOrder(input: {customerId: -1, amount: -100}) {
                id
              }
            }
            """)
            .execute()
            .errors()
            .satisfy(errors -> {
                assertThat(errors).hasSize(1);
                assertThat(errors.get(0).getErrorType()).isEqualTo(ErrorType.BAD_REQUEST);
            });
    }
}

// Для REST Assured с GraphQL
@Test
void shouldQueryGraphQLWithRestAssured() {
    // baseUrl указывает на отдельную HTTP-фикстуру, где order 1 существует.
    String query = """
        {
          "query": "{ order(id: 1) { id status customerName } }"
        }
        """;

    given()
        .baseUri(baseUrl)
        .contentType(ContentType.JSON)
        .accept("application/graphql-response+json")
        .body(query)
    .when()
        .post("/graphql")
    .then()
        .statusCode(200)
        .body("data.order.id", equalTo("1"))
        .body("data.order.status", equalTo("PENDING"))
        .body("$", not(hasKey("errors")));  // У этого успешного ответа ошибок нет
}
```

В сценарии частичного ответа следует проверить `data.order.id == "42"`, присутствующее `eta: null` и путь ошибки `["order", "eta"]`. Отдельный запрос с неизвестным полем проверяет ошибку валидации до вызова resolver. Для примеров предполагается GraphQL `ID` в SDL и отображение прикладной ошибки в `BAD_REQUEST` резолвером. `documentName` ищет документ в `graphql-test/` по умолчанию. [Spring Boot 3.3, тестирование GraphQL](https://docs.spring.io/spring-boot/3.3/reference/testing/spring-boot-applications.html#testing.spring-boot-applications.autoconfigured-spring-graphql-tests) · [Исходник GraphQlTester 1.3.6](https://github.com/spring-projects/spring-graphql/blob/v1.3.6/spring-graphql-test/src/main/java/org/springframework/graphql/test/tester/GraphQlTester.java)

## See also

- [Unit Testing](unit-testing-interview.md) – модульное тестирование, моки и стабы
- [Integration Testing](integration-testing-interview.md) – интеграционное тестирование Spring Boot
- [Стратегии тестирования](test-strategies-interview.md) – стратегии тестирования, пирамида, TDD/BDD
- [Testcontainers](testcontainers-interview.md) – Docker-контейнеры для интеграционных тестов
- [Kubernetes](../devops/kubernetes-interview.md) – запуск автотестов в Kubernetes pods и CI/CD
- [Проектирование пайплайнов](../cicd/pipeline-design-interview.md) – CI/CD пайплайны
- [Стратегии деплоя](../cicd/deployment-strategies-interview.md) – деплой и тестирование в CI/CD
- [Docker](../devops/docker-interview.md) – контейнеризация для тестовых окружений
- [Code Review](../code-quality/code-review-interview.md) – код-ревью и качество кода

- [Contract Testing](contract-testing-interview.md)
- [Integration Testing](integration-testing-interview.md)
- [Load Testing](load-testing-interview.md)
- [Mockito](mockito-interview.md)
- [Mutation Testing](mutation-testing-interview.md)
- [Selenium WebDriver](selenium-interview.md) – локаторы (By), ожидания (implicit/explicit/fluent), Page Object Model,…
