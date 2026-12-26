---
title: "Вопросы на собеседовании: Selenium WebDriver"
description: "Selenium WebDriver: локаторы (By), ожидания (implicit/explicit/fluent), Page Object Model, параллельные тесты, Selenium Grid, альтернативы Playwright/Cypress"
tags:
  - interview
  - testing
  - selenium-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Selenium WebDriver"
  - "Selenium WebDriver interview"
  - "Selenium собеседование"
prerequisites:
  - "[[selenium]]"
next: []
updated: "2026-11-05"
---
# Вопросы на собеседовании: `Selenium WebDriver`

`Selenium WebDriver` — стандартный инструмент для E2E тестирования веб-интерфейсов. Предоставляет API для управления браузером (Chrome, Firefox, Safari). Важная тема для Java-разработчиков, занимающихся автоматизацией UI или поддерживающих legacy тесты.

Дата последнего обновления: 2026-11-05

## Полезные ссылки

### Официальная документация

- [Selenium Docs](https://www.selenium.dev/documentation/) — официальная документация
- [Baeldung: Selenium](https://www.baeldung.com/java-selenium-with-junit-and-testng) — практическое введение

## Содержание

- [Q1. Что такое Selenium WebDriver и как устроена его архитектура?](#q1)
- [Q2. Какие локаторы есть в Selenium и когда какой использовать?](#q2)
- [Q3. В чём разница между implicit, explicit и fluent wait?](#q3)
- [Q4. Почему `Thread.sleep()` — плохая практика в UI-тестах?](#q4)
- [Q5. Что такое Page Object Pattern?](#q5)
- [Q6. Что такое Page Factory и как работают @FindBy?](#q6)
- [Q7. Как работать с alerts, frames и окнами (windows)?](#q7)
- [Q8. Что такое Selenium Grid и когда его использовать?](#q8)
- [Q9. Как запускать UI-тесты параллельно?](#q9)
- [Q10. Как бороться с нестабильными (flaky) тестами?](#q10)
- [Q11. Какие альтернативы Selenium существуют и чем они отличаются?](#q11)
- [Q12. Как организовать Selenium-тесты в CI/CD?](#q12)
- [Q13. Что такое BDD-тесты с Cucumber?](#q13)
- [Q14. Каких анти-паттернов Selenium стоит избегать?](#q14)
- [Q15. Когда использовать UI-тесты, а когда — нет?](#q15)
- [See also](#see-also)

<a id="q1"></a>
## Q1. Что такое Selenium WebDriver и как устроена его архитектура?

```java
// Selenium Java 4.25.0, локальные Chrome и ChromeDriver.
// Сессия использует WebDriver Classic. На стенде есть страница /catalog.
WebDriver driver = new ChromeDriver();
try {
    driver.get("http://localhost:8080/catalog");
    System.out.println(driver.getTitle());
} finally {
    driver.quit();
}
// Какие компоненты участвуют в запуске сессии и навигации?
```

Selenium WebDriver предоставляет программный API управления браузером: навигация, поиск элементов, ввод, действия и чтение состояния. Сам Selenium-клиент не является HTML-движком и не сводится к JavaScript внутри страницы или записи движений мыши.

Для **WebDriver Classic** локальную схему можно представить так:

```text
Код теста → Selenium API → HTTP-команды WebDriver → browser driver → браузер
```

При удалённом запуске RemoteWebDriver обращается к endpoint Grid/провайдера, который направляет команды нужной сессии. Selenium также поддерживает **WebDriver BiDi** с WebSocket и событиями от браузера: этот канал может передавать события приложению без отдельного запроса на каждое событие. [WebDriver Classic](https://www.w3.org/TR/webdriver2/#protocol), [WebDriver BiDi](https://www.w3.org/TR/webdriver-bidi/).

Фрагмент для окружения с совместимыми Chrome и driver:

```java
WebDriver driver = new ChromeDriver();
try {
    driver.get("https://example.com");
    System.out.println(driver.getTitle());
} finally {
    driver.quit();
}
```

Browser driver служит мостом к конкретному браузеру; требуются **совместимые версии**, а не универсальное буквальное совпадение всех номеров версий. Selenium Manager помогает с управлением driver (Q12). Grid предоставляет инфраструктуру удалённых сессий (Q8), Selenium IDE — отдельный инструмент record/playback. Alert API обрабатывает JavaScript-диалоги, а не произвольные нативные окна ОС.

<a id="q2"></a>
## Q2. Какие локаторы есть в Selenium и когда какой использовать?

```html
<!-- Selenium Java 4.25.0. Найдите кнопку оплаты и отдельно ссылку поддержки.
     Стенд переводит подписи и может менять порядок соседей и CSS-классы.
     У ссылки по контракту стабильный уникальный id, у кнопки стабильный уникальный data-testid.
     Текст подписей проверять не требуется. -->
<button class="primary">Сохранить</button>
<button class="primary" data-testid="pay-order">Оплатить</button>
<a id="support-link" href="/help" title="Поддержка">Помощь</a>
```

Локатор описывает, какой элемент нужен тесту. Основной критерий — устойчивый и однозначный контракт с приложением, а не безусловная лестница скорости.

Фрагменты для уже созданного driver:

```java
driver.findElement(By.id("username"));
driver.findElement(By.name("email"));
driver.findElement(By.className("primary-button"));
driver.findElement(By.tagName("button"));
driver.findElement(By.linkText("Sign in"));
driver.findElement(By.partialLinkText("Sign"));
driver.findElement(By.cssSelector("[data-testid='submit-button']"));
driver.findElement(By.xpath("//button[normalize-space()='Submit']"));
```

Стабильный уникальный id обычно удобен; если его нет, используйте компактный CSS или XPath с нужной выразительностью. XPath допустим не только тогда, когда CSS «запрещён»: важны читаемость, область поиска и поддерживаемые признаки. Рекомендации документации предпочитать ID/CSS не являются замером любого селектора на любой странице.

LinkText ищет полный видимый текст ссылки, partialLinkText — его часть; это не поиск по произвольному атрибуту любого DOM-узла. ClassName ожидает один класс, а комбинацию классов можно выразить CSS.

В приведённом DOM `By.cssSelector("[data-testid='pay-order']")` выбирает кнопку по контрактному атрибуту, а `By.id("support-link")` выбирает ссылку. `By.linkText("Помощь")` находит эту ссылку в русской локали. Строка `Поддержка` находится в `title`, поэтому `By.linkText("Поддержка")` её не находит. [Стратегии поиска WebDriver](https://www.w3.org/TR/webdriver2/#locator-strategies).

Переводимый текст меняется при локализации, позиционный XPath зависит от структуры. Data-testid полезен, только если команда поддерживает его как стабильный контракт. Если цель теста — проверить локализованный текст, такая проверка текста, напротив, может быть намеренной.

<a id="q3"></a>
## Q3. В чём разница между implicit, explicit и fluent wait?

```java
// Selenium Java 4.25.0. В текущем документе #result существует с самого начала.
// Первое чтение текста даёт "Loading", затем приложение меняет его на "Ready".
// Узел остаётся тем же. Изменение успевает произойти за время ожидания.
By result = By.id("result");
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
WebElement element = driver.findElement(result);
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
wait.pollingEvery(Duration.ofMillis(200));
// Что ждёт поиск, а что можно ждать через wait.until(...)? Как связаны эти бюджеты?
```

Implicit wait — таймаут **поиска элементов в сессии**, а explicit wait — цикл ожидания выбранного условия. Implicit влияет на findElement/findElements и может быть перенастроен; это не одноразовая настройка только одного элемента.

Explicit-условие может проверять видимость, текст, URL, число окон или другое нужное состояние. В Java **WebDriverWait уже наследует FluentWait<WebDriver>**, поэтому polling и игнорируемые исключения настраиваются у него, а не требуют перехода к иному виду implicit wait.

Фрагмент с явным ожиданием и отключённым implicit:

```java
driver.manage().timeouts().implicitlyWait(Duration.ZERO);
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.pollingEvery(Duration.ofMillis(200));
WebElement result = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.id("result")));
```

Более общий FluentWait позволяет задать свою политику:

```java
Wait<WebDriver> fluent = new FluentWait<>(driver)
    .withTimeout(Duration.ofSeconds(10))
    .pollingEvery(Duration.ofMillis(200))
    .ignoring(org.openqa.selenium.NoSuchElementException.class);
Boolean ready = fluent.until(d ->
    "Ready".equals(d.findElement(By.id("result-status")).getText()));
```

Не смешивайте implicit и explicit без понимания вложенных вызовов: поиск внутри условия сам может ждать implicit timeout. Итоговое время не вычисляется универсально как max или сумма двух значений; длительность команд также влияет на фактическое ожидание.

В Q3 `findElement` возвращает существующий узел и не ждёт текста `Ready`. Его можно ждать через `wait.until(ExpectedConditions.textToBe(result, "Ready"))`. В Java 4.25.0 эта перегрузка ищет узел по `By` при каждой проверке. Если узла временно нет, поиск внутри проверки может занять до implicit timeout. `WebDriverWait` по умолчанию игнорирует `NotFoundException`. [Стратегии ожидания](https://www.selenium.dev/documentation/webdriver/waits/), [WebDriverWait 4.25.0](https://github.com/SeleniumHQ/selenium/blob/selenium-4.25.0/java/src/org/openqa/selenium/support/ui/WebDriverWait.java), [ExpectedConditions 4.25.0](https://github.com/SeleniumHQ/selenium/blob/selenium-4.25.0/java/src/org/openqa/selenium/support/ui/ExpectedConditions.java).

В Selenium Java **4.25.0** elementToBeClickable проверяет visible и enabled. Это не гарантия отсутствия overlay, завершения backend-операции или неизменности DOM после проверки. Выбирайте условие по следующему действию и контракту приложения.

<a id="q4"></a>
## Q4. Почему `Thread.sleep()` — плохая практика в UI-тестах?

```java
// Тест запускает загрузку, затем должен проверить готовый результат.
// Видимый #result-status существует заранее с текстом Loading.
// После загрузки текст меняется на Ready и сохраняется до следующей операции.
// В быстром прогоне это происходит через 1 с после click(), в медленном через 7 с.
// Бюджет ожидания готовности после click() составляет 10 с.
driver.findElement(By.id("load")).click();
Thread.sleep(5000);
assertEquals("Ready", driver.findElement(By.id("result-status")).getText());
// Что произойдёт в двух прогонах и чем заменить паузу?
```

Thread.sleep ждёт время, а не готовность страницы. Фиксированная пауза может оказаться лишней при быстром ответе и недостаточной при медленном. Она не проверяет ни появление данных, ни завершение операции.

В быстром прогоне фиксированная пауза добавляет около 4 с после готовности. В медленном проверка после обычной пятисекундной паузы читает `Loading`. Ожидание текста `Ready` позволяет обоим прогонам завершиться по готовности в пределах заданного бюджета, если проверка успевает её зафиксировать.

Для учебного приложения, где `result-status` показывает `Ready` после загрузки:

```java
driver.findElement(By.id("load")).click();
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.textToBe(By.id("result-status"), "Ready"));
```

Wait вычисляет условие и повторяет его с polling-интервалом, заканчивая при успехе. Polling interval не равен полному timeout. Простой presence проверяет наличие DOM-узла, visibility — видимость; ни одно из этих условий автоматически не означает готовность бизнес-результата. Между успешной проверкой и действием остаётся возможность изменения страницы.

Sleep может завершиться InterruptedException; spurious wakeup из контракта Object.wait не следует переносить на него. Точность планировщика не абсолютна. Универсального правила «sleep около 60 секунд удаляет WebDriver session» нет: Grid/провайдер могут иметь отдельную idle-политику.

Намеренно моделируемая задержка допустима по цели теста, но не заменяет синхронизацию с состоянием UI. Таймаут ожидания ограничивает политику polling; он не отменяет длительность вложенной браузерной команды.

<a id="q5"></a>
## Q5. Что такое Page Object Pattern?

```text
Шесть тестов проверяют разные исходы входа. В каждом повторяются локаторы полей и кнопки.
В успешном сценарии приложение переходит на Dashboard, где тест сверяет приветствие.
В другом сценарии приложение остаётся на форме и показывает ошибку.
Вёрстку формы меняют, пользовательские операции и критерии успешного входа остаются прежними.
Как организовать объекты и проверки для этих двух исходов?
```

Page Object инкапсулирует локаторы и операции страницы или её части. Повторяемые блоки можно выделять в **Page Component**; обязательного соответствия «одна целая страница — ровно один класс» нет. Тест выражает сценарий через операции, а детали DOM остаются локальными для объекта.

Пример классов для учебной формы с username/password, submit и welcome. Driver создаёт и закрывает вызывающий тест; показаны сами объекты страниц:

```java
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

class LoginPage {
    private final WebDriver driver;
    LoginPage(WebDriver driver) {
        this.driver = driver;
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
            ExpectedConditions.visibilityOfElementLocated(By.id("username")));
    }
    DashboardPage login(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        return new DashboardPage(driver);
    }
}

class DashboardPage {
    private final WebDriver driver;
    DashboardPage(WebDriver driver) {
        this.driver = driver;
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(
            ExpectedConditions.visibilityOfElementLocated(By.id("welcome")));
    }
    String getWelcomeMessage() {
        return driver.findElement(By.id("welcome")).getText();
    }
}
```

В тесте результат проверяют отдельно: вызвать login, затем сравнить dashboard.getWelcomeMessage с ожидаемым сообщением. Бизнес-assertions обычно принадлежат тесту; проверка загрузки/готовности нужной страницы при создании Page Object допустима. Возвращаемый объект следующей страницы помогает выразить переход, но не отменяет проверку результата сценария.

Паттерн уменьшает дублирование знаний о DOM и локализует изменения. Он не гарантирует, что любой рефакторинг интерфейса оставит сценарий неизменным, и не требует PageFactory — обычные By/поиск тоже подходят.

В сценарии с ошибкой можно предоставить операцию `loginExpectingError(...)`, которая остаётся на `LoginPage` и даёт тесту прочитать сообщение. Конструирование `DashboardPage` в этом сценарии ожидало бы экран, которого по контракту не будет. [Page Object в документации Selenium](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/).

<a id="q6"></a>
## Q6. Что такое Page Factory и как работают @FindBy?

```java
// Selenium Java 4.25.0, стандартный PageFactory и implicit wait = 0.
class UserPage {
    @FindBy(id = "user-name")
    WebElement current;

    @FindBy(id = "user-name") @CacheLookup
    WebElement cached;
}
// В момент initElements(driver, page) элемента с таким id нет.
// Затем приложение вставляет видимый узел с текстом Alice.
// Тест вызывает getText() на обоих полях. После этих вызовов приложение
// удаляет узел и вставляет новый с тем же id и текстом Bob.
// Тест снова вызывает getText() на обоих полях. Что произойдёт на каждом шаге?
```

PageFactory в стандартной реализации Selenium инициализирует поля Page Object ленивыми proxies. Одна аннотация `@FindBy` сама Java-поле не заполняет: нужна обработка, например PageFactory.initElements. При вызове метода proxy выполняется поиск элемента; без `@CacheLookup` сохранённая ссылка не используется как постоянный cache.

```java
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

class UserPage {
    @FindBy(id = "user-name") WebElement userName;
    @FindBys({@FindBy(className = "list-item"), @FindBy(tagName = "a")})
    List<WebElement> listLinks;
    @FindAll({@FindBy(id = "primary-button"), @FindBy(id = "secondary-button")})
    WebElement anyButton;

    UserPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}
```

В **Selenium Java 4.25.0**:

- `@FindBys` / `ByChained` последовательно ищет следующий уровень внутри результатов предыдущего: в примере ссылки внутри list-item. Это не пересечение признаков одного узла.
- `@FindAll` / `ByAll` задаёт альтернативные локаторы. Метод `findElement` берёт первый доступный результат по порядку локаторов; `findElements` собирает результаты всех локаторов, без гарантии DOM-порядка или удаления повторов.
- `@CacheLookup` меняет cache-поведение. Повторный поиск без него не делает lookup/action атомарными: элемент может устареть между ними, поэтому stale всё ещё возможен.

В видимом примере `initElements` устанавливает оба прокси при пустом DOM. Первые два вызова `getText()` читают `Alice`. Второй вызов через `current` находит новый узел и читает `Bob`. Через `cached` используется ссылка, сохранённая после первого поиска. Удалённый узел вызывает `StaleElementReferenceException`, хотя в документе уже есть новый элемент с тем же id. Кэширование уместно, когда один и тот же узел остаётся действительным между обращениями. [DefaultElementLocator 4.25.0](https://github.com/SeleniumHQ/selenium/blob/selenium-4.25.0/java/src/org/openqa/selenium/support/pagefactory/DefaultElementLocator.java), [PageFactory 4.25.0](https://github.com/SeleniumHQ/selenium/blob/selenium-4.25.0/java/src/org/openqa/selenium/support/PageFactory.java).

PageFactory — способ организации полей, а не механизм ожидания любого нужного состояния. Для динамического UI могут быть понятнее явные By и WebDriverWait. Пользовательские decorators/locators способны менять стандартное поведение, поэтому эти свойства не следует приписывать произвольной интеграции по одному имени аннотации.

<a id="q7"></a>
## Q7. Как работать с alerts, frames и окнами (windows)?

```text
Selenium Java 4.25.0 и Chrome. В окне с handle main WebDriver сейчас внутри iframe payment.
JS prompt уже открыт. Тест должен ввести ответ и подтвердить его.
Затем он должен нажать open-receipt в верхнем документе main.
Кнопка открывает ровно одну новую вкладку. main остаётся открытым, других изменений набора вкладок нет.
У новой вкладки тот же title, что у main. Её handle заранее неизвестен.
Как завершить диалог, прочитать квитанцию в новой вкладке и вернуться в main?
```

Различайте JavaScript-диалоги, вложенные документы и окна. HTML modal остаётся обычной частью DOM. JS alert/confirm/prompt обслуживает Alert API, а не CSS-поиск его кнопок; это не управление произвольным диалогом ОС.

Фрагмент для сценария с JS prompt:

```java
driver.findElement(By.id("trigger-prompt")).click();
Alert prompt = new WebDriverWait(driver, Duration.ofSeconds(10))
    .until(ExpectedConditions.alertIsPresent());
prompt.sendKeys("answer");
prompt.accept(); // либо dismiss по сценарию
```

Сам элемент iframe находится в DOM родителя, но его документ — другой browsing context. Вход возможен по zero-based index, name/id или WebElement. FindElement сам обратно не переключается: parentFrame поднимает на один уровень, defaultContent возвращает к top-level.

```java
driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.payment")));
// команды внутри документа frame
driver.switchTo().defaultContent();
```

Окна/вкладки имеют opaque handle. Java window(nameOrHandle) принимает handle или window name, а не title как контракт идентификации. Порядок Set handles не задаёт порядок открытия. Пример для сценария, ожидающего **ровно одно новое окно**:

```java
String original = driver.getWindowHandle();
Set<String> before = driver.getWindowHandles();
driver.findElement(By.id("open-new")).click();
String opened = new WebDriverWait(driver, Duration.ofSeconds(10)).until(d -> {
    Set<String> added = new HashSet<>(d.getWindowHandles());
    added.removeAll(before);
    return added.size() == 1 ? added.iterator().next() : null;
});
try {
    driver.switchTo().window(opened);
    try {
        // действия и assertions в новом окне
    } finally {
        driver.close();
    }
} finally {
    driver.switchTo().window(original);
}
```

Если ожидается несколько окон, выберите нужное по явному критерию вместо произвольного первого handle. Close закрывает текущее окно; quit завершает сессию. После close нужно явно выбрать оставшееся окно, а исходное окно должно оставаться доступным по контракту сценария.

В Q7 сначала обработайте prompt, затем вызовите `defaultContent()` для возврата из iframe. Перед кликом по `open-receipt` сохраните текущий handle и набор уже известных handle. Разность наборов определяет новую вкладку даже при совпадающих заголовках. Закрытие последнего окна завершает сессию. [Окна и вкладки](https://www.selenium.dev/documentation/webdriver/interactions/windows/), [Фреймы](https://www.selenium.dev/documentation/webdriver/interactions/frames/), [Диалоги](https://www.selenium.dev/documentation/webdriver/interactions/alerts/).

<a id="q8"></a>
## Q8. Что такое Selenium Grid и когда его использовать?

```text
Selenium Grid 4.25.0. Сессия Chrome c1 уже занимает единственный слот Chrome на Node A.
На Node B свободен один слот Firefox. Других слотов нет.
Пока c1 активна, Grid получает от runner команду click(c1) и два независимых запроса
на новые сессии: Firefox и Chrome c2. В обоих запросах указан точный browserName.
После click тест успешно выполняет quit(c1). Слот A освобождается до дедлайна запроса c2.
Как Grid обработает click и оба запроса на создание сессий?
```

Selenium Grid обслуживает удалённые браузерные сессии на доступных Node. Тест использует RemoteWebDriver; параллельное исполнение Java-методов задаёт runner. Несколько потоков теста без свободных совместимых browser slots не дают автоматического линейного ускорения.

В Grid 4 новую сессию Router передаёт в New Session Queue; Distributor подбирает подходящий слот Node и сохраняет соответствие session/Node в Session Map. Для команд **существующей** сессии Router получает её Node из Session Map и направляет команду туда. Distributor не выбирает новый Node для каждого click.

В Q8 Router отправляет `click(c1)` на A по записи в Session Map. Distributor может выделить запросу Firefox подходящий слот B, пока A занят. Запрос `c2` ждёт подходящий слот в очереди. Успешный `quit(c1)` освобождает A, и Distributor может выделить этот слот для `c2` до истечения таймаута. [Компоненты Selenium Grid](https://www.selenium.dev/documentation/grid/components/).

```java
WebDriver driver = new RemoteWebDriver(
    new URL("http://localhost:4444"), new ChromeOptions());
try {
    driver.get("https://example.com");
} finally {
    driver.quit();
}
```

Grid 4 допускает Standalone, Hub/Node и полностью distributed размещение компонентов. Standalone объединяет компоненты в одном процессе; Hub/Node — не единственная обязательная топология. Для уже имеющегося server JAR пример standalone-команды:

```bash
java -jar selenium-server.jar standalone
```

Grid полезен для нескольких браузеров/окружений и независимых конкурентных сессий. Доступность браузера определяется Node и capabilities: например, Safari требует подходящего macOS-узла. Пропускная способность зависит от слотов, очереди, длительности тестов, сети и ресурсов приложения.

Выбор между своим Grid, контейнерной инфраструктурой и облачным провайдером зависит от контроля окружения, затрат и требуемой матрицы. Наличие Grid не заменяет отдельные сессии/данные, ожидания состояния страницы и cleanup в тестах.

<a id="q9"></a>
## Q9. Как запускать UI-тесты параллельно?

```text
JUnit Jupiter 5.11, PER_METHOD. Два метода тестового класса пока идут последовательно.
Есть два свободных слота Chrome. Методы должны идти одновременно и менять корзины разных пользователей.
Сейчас оба используют общий static WebDriver и один аккаунт. Runner может повторно использовать рабочие потоки.
Как настроить запуск, владение браузерной сессией и данными, а также освобождение ресурсов при падении теста?
```

Параллельные тесты должны владеть отдельными браузерными сессиями. Один WebDriver не следует одновременно использовать из нескольких потоков. Кроме driver, изолируйте пользователей, данные, файлы и другие общие ресурсы; Grid распределяет сессии, а параллельность тестовых методов задаёт runner.

В Jupiter параллельное исполнение включают configuration parameters. Например:

```properties
# src/test/resources/junit-platform.properties — один из способов передачи настроек
junit.jupiter.execution.parallel.enabled=true
junit.jupiter.execution.parallel.mode.default=concurrent
junit.jupiter.execution.parallel.config.strategy=fixed
junit.jupiter.execution.parallel.config.fixed.parallelism=4
```

Параметры можно передать и через build/JVM/Launcher. При обычном PER_METHOD новый экземпляр тестового класса позволяет хранить driver в поле: создать в BeforeEach, гарантировать cleanup в AfterEach. При PER_CLASS и concurrent-методах одно поле остаётся общей изменяемой ссылкой; одного BeforeEach недостаточно для изоляции.

В Q9 каждому методу нужна собственная сессия и собственный аккаунт с корзиной. Отдельные браузеры изолируют состояние браузера, а аккаунты разделяют состояние на сервере. `fixed.parallelism` задаёт желаемую параллельность, а не лимит browser slots или безусловный предел числа потоков. Для жёсткого предела в стратегии `fixed` предусмотрен `fixed.max-pool-size`. [Параллельное выполнение JUnit 5.11](https://junit.org/junit5/docs/5.11.0/user-guide/#writing-tests-parallel-execution), [отдельный WebDriver для теста](https://www.selenium.dev/documentation/test_practices/encouraged/avoid_sharing_state/).

Если нужен ThreadLocal, очищайте его **в том же потоке**, даже когда quit бросает:

```java
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        WebDriver current = driver.get();
        if (current == null) {
            current = new ChromeDriver();
            driver.set(current);
        }
        return current;
    }

    public static void quitDriver() {
        WebDriver current = driver.get();
        try {
            if (current != null) current.quit();
        } finally {
            driver.remove();
        }
    }
}
```

Вызывайте quitDriver в AfterEach/finally, включая путь с ошибкой теста. Если создание driver бросило до driver.set, ThreadLocal не получает незавершённое значение. Remove удаляет локальную ссылку, но **не доказывает**, что удалённая сессия или процесс успешно освобождены после ошибки quit; такой сбой нужно диагностировать отдельно.

TestNG также поддерживает параллелизм, например через suite XML:

```xml
<suite name="UI Tests" parallel="methods" thread-count="4">
    <test name="Tests">
        <classes><class name="com.example.LoginTest"/></classes>
    </test>
</suite>
```

<a id="q10"></a>
## Q10. Как бороться с нестабильными (flaky) тестами?

```text
В Selenium Java 4.25.0 тест открывает /results и сразу проверяет текст #result-status.
В успешных прогонах первое чтение возвращает Ready. В падающих оно возвращает Loading,
а журнал UI затем показывает замену узла на новый с тем же id и текстом Ready.
Готовность по контракту означает именно Ready, переход происходит в пределах 10 с.
Id уникален и стабилен, каждый прогон использует свои данные. Тест иногда читает прежний узел во время замены.
Как изменить проверку и что записать, если условие не выполнится?
```

Flaky-тест меняет исход без ожидаемого изменения проверяемого поведения. Сначала выясните причину: гонка отрисовки, неверный локатор, конфликт данных, недоступность сервиса или ресурсная проблема требуют разных исправлений. Большой implicit timeout и фиксированный sleep не решают весь этот набор причин.

- Ожидайте наблюдаемое состояние приложения через WebDriverWait. ElementToBeClickable проверяет visibility/enabled, но само по себе не гарантирует завершения бизнес-операции или отсутствия перекрывающего элемента.
- Выбирайте устойчивый уникальный локатор. Data-testid полезен, если команда поддерживает его как контракт; сам атрибут не гарантирует стабильности.
- Сохраняйте достаточную диагностику исходного сбоя: screenshot, сообщения driver/браузера, данные и время событий. Изолируйте тестовые данные и сессии.
- Ограниченный retry может временно уменьшить ущерб, но должен сохранять видимость первого сбоя. Это отдельная библиотека/интеграция, а не встроенное действие Jupiter @Tag.

Пример для учебного стенда с `/results` и фабрикой driver из Q9. При каждом опросе локатор заново находит текущий узел. Ожидание переживает временное отсутствие элемента и устаревшую ссылку.

В Selenium Java 4.25.0 `textToBe(By, ...)` ловит любой `Exception` при поиске и чтении. Потеря сессии в этом условии может проявиться только как таймаут со старым текстом `Loading`. Здесь `FluentWait` без списка игнорируемых исключений и узкий `catch` дают `NoSuchSessionException` выйти сразу. [ExpectedConditions 4.25.0](https://github.com/SeleniumHQ/selenium/blob/selenium-4.25.0/java/src/org/openqa/selenium/support/ui/ExpectedConditions.java#L819), [FluentWait 4.25.0](https://github.com/SeleniumHQ/selenium/blob/selenium-4.25.0/java/src/org/openqa/selenium/support/ui/FluentWait.java#L178).

```java
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.ui.FluentWait;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

class ResultUiTest {
    @Test
    @Tag("flaky")
    void showsReadyResult() {
        WebDriver driver = DriverFactory.getDriver();
        AtomicReference<String> lastText = new AtomicReference<>("<текст ещё не прочитан>");
        Throwable failure = null;
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            driver.get(System.getProperty("ui.baseUrl", "http://localhost:8080") + "/results");
            By status = By.id("result-status");
            new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(200))
                .withMessage(() -> "Ожидался Ready, последний текст: " + lastText.get())
                .until(d -> {
                    try {
                        String text = d.findElement(status).getText();
                        lastText.set(text);
                        return "Ready".equals(text);
                    } catch (NoSuchElementException | StaleElementReferenceException transientDom) {
                        return false;
                    }
                });
        } catch (RuntimeException | AssertionError primary) {
            failure = primary;
            captureDiagnostics(driver, lastText.get(), primary);
            throw primary;
        } finally {
            try {
                DriverFactory.quitDriver();
            } catch (RuntimeException teardown) {
                if (failure == null) {
                    throw teardown;
                }
                if (failure != teardown) {
                    failure.addSuppressed(teardown);
                }
            }
        }
    }

    private static void captureDiagnostics(WebDriver driver, String lastText, Throwable primary) {
        System.err.println("Последний прочитанный текст: " + lastText);
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path directory = Files.createDirectories(Path.of("screenshots"));
            Path file = directory.resolve("shows-ready-result-" + UUID.randomUUID() + ".png");
            Files.write(file, png, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
        } catch (IOException | RuntimeException captureError) {
            if (primary != captureError) {
                primary.addSuppressed(captureError);
            }
        }
        try {
            driver.manage().logs().get(LogType.BROWSER).forEach(System.err::println);
        } catch (RuntimeException logError) {
            if (primary != logError) {
                primary.addSuppressed(logError);
            }
        }
    }
}
```

Если статус остаётся `Loading`, тест завершается таймаутом с последним прочитанным текстом. При потере сессии исходным исключением остаётся ошибка WebDriver, даже когда снять экран, получить журнал или завершить сессию уже невозможно. Доступность журнала зависит от браузера и конфигурации driver. Пример пишет журнал в вывод теста, а снимок в файл с отдельным именем на каждую попытку.

Здесь `@Test` регистрирует Jupiter-тест, `@Tag` только помечает его. Включение и исключение тега настраивают при запуске. `@Disabled` отключает тест и требует осмысленной причины. Таймаут и условие выбирают по контракту приложения.

<a id="q11"></a>
## Q11. Какие альтернативы Selenium существуют и чем они отличаются?

```text
Команда пишет UI-тесты на Java и уже располагает доступным Selenium Grid.
Узел macOS объявляет свободный слот Apple Safari нужной версии, автоматизация Safari разрешена.
Приёмочный прогон требует реальное приложение Apple Safari. В остальных прогонах нужны Firefox и Chrome.
Коллега предлагает считать результат WebKit-прогона достаточным для Safari.
Как соотносятся браузерные матрицы Selenium, Playwright, Cypress и Puppeteer с этими требованиями?
Какую часть синхронизации берет на себя действие Playwright и что должен проверять тест?
```

Сравнивайте браузерную матрицу, язык, модель ожиданий и инфраструктуру. Универсальный вывод «новый инструмент всегда быстрее и устраняет flaky» без условий и замера неверен.

| Инструмент | Существенные отличия |
|------------|---------------------|
| Selenium | WebDriver Classic/BiDi, разные языки и браузеры; удалённые сессии через RemoteWebDriver/Grid |
| Playwright | Chromium, Firefox и WebKit; locator-действия включают actionability checks и auto-wait |
| Cypress | Chrome-семейство и Firefox; поддержка WebKit отмечена экспериментальной |
| Puppeteer | Поддержка Chrome и Firefox; из неё не следует поддержка Safari |

Матрица зависит от версии и окружения; сверяйте её с официальной документацией. Playwright WebKit не является запуском приложения Apple Safari: для Safari-specific риска это различие существенно.

Для требования Q11 можно запросить Safari через `RemoteWebDriver` с `SafariOptions`. Подготовленный узел macOS предоставляет совместимый слот и запускает Safari через `safaridriver`. Узел macOS без такого слота или с отключённой автоматизацией сам по себе рабочую сессию Safari не обеспечивает. Прогоны Chrome и Firefox дополняют это покрытие. Проверки готовности элемента у Playwright помогают выполнить действие, а результат checkout или другой бизнес-операции проверяется отдельно. [Safari в Selenium](https://www.selenium.dev/documentation/webdriver/browsers/safari/), [браузеры Playwright](https://playwright.dev/java/docs/browsers), [actionability Playwright](https://playwright.dev/java/docs/actionability), [браузеры Cypress](https://docs.cypress.io/app/references/launching-browsers), [браузеры Puppeteer](https://pptr.dev/supported-browsers).

У Playwright click без force обычно проверяет visibility, stable, receives-events и enabled, а не только наличие узла. Эти проверки не заменяют ожидание бизнес-результата после действия. Небольшой Java-фрагмент без внешнего учебного сайта:

```java
try (Playwright playwright = Playwright.create()) {
    Browser browser = playwright.chromium().launch();
    Page page = browser.newPage();
    page.setContent("<button>Submit</button>");
    page.locator("button").click();
    browser.close();
}
```

Выбор инструмента для проекта требует проверить нужные браузеры, ограничения окружения и поддержку команды. Устойчивые локаторы, изоляция и осмысленные assertions остаются нужны при любом auto-wait. Здесь не проводится performance-сравнение или рекомендация мигрировать существующий набор.

<a id="q12"></a>
## Q12. Как организовать Selenium-тесты в CI/CD?

```text
CI на Linux без дисплея. В образе установлен Chrome с поддержкой headless.
Используется локальный ChromeDriver через Selenium Java 4.25.0. Путь к driver не задан,
driver отсутствует в PATH, сеть к репозиторию браузерных артефактов и запись в кэш разрешены.
При падении теста сессия ещё открыта. CI публикует содержимое каталога screenshots/.
Как запустить браузер, получить совместимый driver и обеспечить появление снимка в артефактах?
```

Для CI нужны воспроизводимое окружение, совместимые browser/driver, изолированные тестовые сессии и диагностика. Headless удобен без видимого дисплея; это возможность браузера, а не запрет запускать CI с графическим окружением.

**Selenium Manager** встроен начиная с 4.6 и может подобрать driver без отдельной библиотеки WebDriverManager. Это fallback, а не обещание исправить любой явно закреплённый путь. В Java 4.25.0 заданные service executable/system property могут обойти Manager. Учитывайте доступность браузера, cache/сеть, proxy и права процесса; требуется совместимость версий, а не универсальное полное совпадение их строк.

При указанных в Q12 условиях можно запросить headless и дать Selenium Manager подобрать путь к driver. Для фиксированного CI-образа можно заранее проверить и закрепить совместимую пару. Для Chrome 115+ процедура подбора ChromeDriver зависит от того, используется ли Chrome for Testing или существующий бинарник Chrome. [Selenium Manager](https://www.selenium.dev/documentation/selenium_manager/), [подбор ChromeDriver](https://developer.chrome.com/docs/chromedriver/downloads/version-selection).

Фрагмент создания Chrome для подходящего CI-образа:

```java
ChromeOptions options = new ChromeOptions();
options.addArguments("--headless=new", "--window-size=1920,1080");
WebDriver driver = new ChromeDriver(options);
try {
    // действия и assertions
} finally {
    driver.quit();
}
```

Не добавляйте no-sandbox и другие flags автоматически: настройки зависят от образа, модели прав и ресурсов. Проверьте запуск в целевом окружении. Grid также требует доступных browser slots и совместимых capabilities.

Пример GitHub Actions **для Maven-проекта с wrapper**, а не workflow этого репозитория. Браузер должен быть доступен в образе. Версии actions здесь конкретный пример, не заявление о последних релизах:

```yaml
name: UI Tests
on: [push, pull_request]
jobs:
  selenium-tests:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: temurin
          java-version: '17'
      - name: Run UI tests
        run: ./mvnw test -Dtest="*UITest"
      - name: Upload screenshots
        if: failure()
        uses: actions/upload-artifact@v4
        with:
          name: screenshots
          path: screenshots/
```

Upload не создаёт screenshots: их должен сохранить обработчик падения, например через TakesScreenshot, до cleanup driver. У upload-artifact v4 отсутствие файлов по умолчанию даёт warning, а не доказательство наличия диагностики. Сохраняйте также логи, проверяйте тестовые фильтры и фактически обнаруженные тесты; общий зелёный job не подтверждает, что нужный UI-набор был исполнен.

<a id="q13"></a>
## Q13. Что такое BDD-тесты с Cucumber?

```gherkin
Feature: User Login

  # Cucumber-JVM обнаружил в glue ровно одно выражение для текста
  # "the login page is open": @Given("the login page is open").
  # Для шага входа и шага проверки приветствия реализаций пока нет.
  # Сценарии относятся к браузерному UI.
  # Как Cucumber сопоставит шаги с glue и что должно управлять браузером?
  Scenario: Successful login
    Given the login page is open
    When I log in as "alice" with password "test-only"
    Then I should see welcome message "Welcome, Alice"

  Scenario: Check the login screen
    Then the login page is open
```

BDD — совместная проработка поведения системы на примерах. Cucumber исполняет сценарии Gherkin через step definitions; в UI-сценарии glue может использовать WebDriver. Page Object полезен, но необязателен; Cucumber применим и к API без браузера.

Given/When/Then задают роль и структуру шагов. При поиске step definition сопоставляется **текст после keyword**, поэтому смена Given на Then не создаёт отдельное пространство имён для одинакового текста. `{string}` извлекает строковый параметр выражения.

В Q13 уже найденное выражение `the login page is open` применимо и к строке с `Then` во втором сценарии. Это тот же исполняемый шаг с тем же действием. Чтобы второй сценарий действительно проверял состояние, задайте ему шаг с отдельным текстом. Например, `Then the login form is visible` можно связать с проверкой видимости поля `#username` и кнопки отправки. Для входа и сверки приветствия в первом сценарии нужны свои реализации. [Gherkin Reference](https://cucumber.io/docs/gherkin/reference/), [состояние сценария Cucumber](https://cucumber.io/docs/cucumber/state/).

```gherkin
Feature: User Login

  Scenario: Successful login with valid credentials
    Given I am on the login page
    When I log in as "alice" with password "secret123"
    Then I should see welcome message "Welcome, Alice"
```

Полный glue-класс с явным lifecycle driver. Пример предполагает учебное приложение с полями username/password, submit-кнопкой и элементом welcome. Использованы **Cucumber** Before/After, не одноимённые lifecycle-аннотации другого runner:

```java
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {
    private WebDriver driver;

    @Before
    public void startBrowser() {
        driver = new ChromeDriver();
    }

    @Given("I am on the login page")
    public void onLoginPage() {
        driver.get(System.getProperty("ui.baseUrl", "http://localhost:8080") + "/login");
    }

    @When("I log in as {string} with password {string}")
    public void logIn(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }

    @Then("I should see welcome message {string}")
    public void shouldSeeMessage(String message) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        assertTrue(wait.until(ExpectedConditions.textToBe(By.id("welcome"), message)));
    }

    @After
    public void stopBrowser() {
        WebDriver current = driver;
        driver = null;
        if (current != null) current.quit();
    }
}
```

В обычном JVM glue lifecycle Cucumber создаёт новый экземпляр glue-класса для каждого scenario. При собственном DI-контейнере обеспечьте соответствующий scenario scope; не храните driver в общем static-поле. After должен попытаться закрыть сессию и при сбое сценария; null-проверка учитывает неуспешное создание driver. Если quit не удался, очистка Java-поля не доказывает освобождения удалённой сессии.

Gherkin полезен, когда примеры служат общей проверяемой документацией. Сам по себе текст сценария не создаёт driver, не реализует шаги и не гарантирует ценности BDD-процесса.

<a id="q14"></a>
## Q14. Каких анти-паттернов Selenium стоит избегать?

```text
Набор checkout-тестов запускают в произвольном порядке на Grid.
Один сценарий оформляет заказ, пользуясь корзиной предыдущего. Кнопку выбирают по номеру строки,
хотя у неё есть стабильный уникальный атрибут. Подтверждение иногда приходит после sleep(2000).
Runner регистрирует обычное падение теста, после которого ещё может выполнить teardown.
Сейчас он штатно завершает JVM, пропуская очистку браузерной сессии.
Набор также гоняет 80 вариантов расчёта скидки, доступных через API.
Какие решения исправят причины нестабильности и сохранят проверку сквозного пути?
```

Анти-паттерн определяется тем, что мешает проверяемому риску или делает обратную связь ненадёжной, а не самим наличием UI-сценария.

1. **Фиксированный sleep вместо состояния.** Пауза не проверяет готовность. Намеренная задержка по цели теста — отдельный случай; для синхронизации выбирайте нужное условие и ограниченное ожидание.
2. **Хрупкий локатор.** Позиционный XPath может выбрать другой элемент после перестановки узлов. Это не означает, что любой новый div ломает любой XPath. Поддерживаемый уникальный атрибут обычно даёт более ясный контракт.
3. **Скрытая зависимость между тестами.** Один сценарий не должен незаметно готовить изменяемые данные для следующего. Неизменяемые общие fixtures допустимы, если тесты друг другу не мешают.
4. **Общая конкурентная browser session.** Изолируйте driver, пользователей и данные; ThreadLocal сам по себе не задаёт lifecycle теста.
5. **Забытый cleanup.** Настройте teardown, который попытается вызвать `quit()` для созданной сессии после успеха и обычного падения теста, до завершения runner. Учитывайте ошибку создания и исключение из `quit()`. При аварийной остановке JVM клиентский teardown может вообще не выполниться. Тогда освобождение слота зависит от серверной уборки, например от таймаута неактивной сессии `--session-timeout` на Node Grid. [Настройки Node Grid](https://www.selenium.dev/documentation/grid/configuration/cli_options/).
6. **Лишнее дублирование подробных правил через UI.** Комбинации расчёта скидок обычно дешевле проверять unit/API-тестами. Но сквозное оформление заказа может требовать UI, поскольку проверяет интеграцию интерфейса с сервисами.

Не заменяйте выбор уровня универсальным запретом «бизнес-логику никогда не проверяют через UI». Оставьте репрезентативные пользовательские пути там, где важен браузер, а подробные варианты правил проверяйте ниже. Без замера нельзя обещать конкретное число секунд выигрыша от такой замены.

<a id="q15"></a>
## Q15. Когда использовать UI-тесты, а когда — нет?

```text
Команда должна проверить три риска. В браузере checkout может оставить пользователя
без страницы подтверждения после успешного ответа API. Расчёт скидки имеет 80 граничных комбинаций,
которые можно проверить через API. На ширине 390 px кнопка может перекрывать итоговую сумму.
Как распределить проверки по уровням и по каким результатам судить об успехе каждой?
```

Выбирайте уровень теста по риску и необходимой уверенности. UI-тест полезен, когда нужен настоящий браузерный путь и связь интерфейса с системой; множество независимых комбинаций правил обычно даёт более быструю диагностику на unit/API/integration уровне.

| Проверяемый риск | Разумный выбор |
|-----------------|----------------|
| Критичный login/checkout через реальный интерфейс | Несколько репрезентативных UI-сценариев |
| Комбинации расчёта скидки, валидации и edge cases | Unit/API/integration по границе правила |
| Отображение ответа backend и связность UI-пути | UI плюс более узкие проверки контракта/API |
| Визуальная регрессия и responsive поведение | Явные критерии, размеры viewport, baseline и инструмент сравнения/проверок |

Один screenshot ещё не является visual assertion: нужен проверяемый критерий отличий. Selenium управляет браузером, но сам факт запуска не доказывает качество вёрстки. Аналогично API-проверка не подтверждает работоспособность пользовательского пути через экран.

В Q15 сквозной checkout должен показать подтверждение после принятого заказа. Для 80 комбинаций проверьте ответы API по правилам расчёта скидки. Для ширины 390 px зафиксируйте условие, например отсутствие пересечения видимых областей кнопки и итоговой суммы после загрузки нужного состояния. Выберите измерение геометрии либо сравнение с утверждённой визуальной базой.

```text
        /\     UI: важные браузерные пути
       /  \    Интеграционные проверки границ
      /    \   Быстрые проверки правил и компонентов
     /______\
```

Пирамида — ориентир стоимости обратной связи, а не фиксированные проценты или обязательная форма для любого продукта. Состав набора зависит от архитектуры, рисков, длительности прогона и стоимости поддержки. Подробные правила обычно проверяют ниже, сохраняя нужное покрытие интеграции и критичных бизнес-путей через UI.

## See also

- [REST Assured](rest-assured-interview.md) — API-level тестирование (дополняет UI)
- [Test Automation](test-automation-interview.md) — автоматизация в CI/CD
- [Integration Testing](integration-testing-interview.md) — стратегии интеграционного тестирования
- [Test Strategies](test-strategies-interview.md) — пирамида тестирования
- [JUnit 5](junit-interview.md) — JUnit для запуска Selenium тестов
- [Testcontainers](testcontainers-interview.md) — Selenium в Docker через Testcontainers
- [Mockito](mockito-interview.md) — mocking в unit-тестах сервисов
- [Contract Testing](contract-testing-interview.md) — альтернатива UI-тестам для contract validation
- [Performance Testing](../performance/performance-testing-interview.md) — UI performance через Selenium + Lighthouse
- [Chaos Engineering](chaos-engineering-interview.md) — отдельная область тестирования устойчивости
- [Cucumber и BDD](cucumber-bdd-interview.md) — Gherkin-сценарии, step definitions которых под капотом дёргают `Selenium WebDriver` (см. Q13)
