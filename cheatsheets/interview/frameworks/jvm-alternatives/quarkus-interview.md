---
title: "Вопросы на собеседовании: Quarkus"
description: "Quarkus для Java-сервисов. Сборка приложения, CDI, Native Image, Quarkus REST, Mutiny и Hibernate ORM with Panache."
tags:
  - interview
  - frameworks
  - quarkus-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Quarkus"
  - "Quarkus interview"
  - "Quarkus собеседование"
prerequisites:
  - "[[quarkus-basics]]"
next: []
updated: "2026-12-12"
---
# Вопросы на собеседовании: `Quarkus`

Quarkus переносит часть работы расширений на этап сборки. Один и тот же HTTP-сервис можно упаковать для JVM или собрать как нативный исполняемый файл. Выбор зависит от требований к запуску, памяти и работе под нагрузкой.

Примеры ориентированы на руководство Quarkus 4.0. Для приложений на 3.x учитывайте версию платформы, в частности изменение выбора потока в Quarkus REST с 3.35 (Q13).

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Quarkus Official Documentation](https://quarkus.io/guides/)
- [Quarkus GitHub](https://github.com/quarkusio/quarkus)
- [Quarkus Performance — Red Hat](https://www.redhat.com/en/blog/why-quarkus-best-cloud-native-java-framework)
- [Quarkus vs Spring Boot — Baeldung](https://www.baeldung.com/spring-boot-vs-quarkus)
- [GraalVM Native Image](https://www.graalvm.org/native-image/)
- [Mutiny Reactive Programming](https://smallrye.io/smallrye-mutiny/)
- [MicroProfile Specification](https://microprofile.io/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) Что такое Quarkus и зачем он нужен?](#q1--что-такое-quarkus-и-зачем-он-нужен)
- [Q2. (!) Чем Quarkus отличается от Spring Boot?](#q2--чем-quarkus-отличается-от-spring-boot)
- [Q3. (!) Что такое supersonic subatomic Java?](#q3--что-такое-supersonic-subatomic-java)
- [Q4. Что такое extensions в Quarkus?](#q4-что-такое-extensions-в-quarkus)

**Build-time архитектура**
- [Q5. (!) Что такое build-time DI и почему это важно?](#q5--что-такое-build-time-di-и-почему-это-важно)
- [Q6. (!) Как Quarkus генерирует код во время сборки?](#q6--как-quarkus-генерирует-код-во-время-сборки)
- [Q7. Что такое recorder и BuildItem?](#q7-что-такое-recorder-и-builditem)

**GraalVM Native Image**
- [Q8. (!) Что такое GraalVM Native Image?](#q8--что-такое-graalvm-native-image)
- [Q9. (!) Как Quarkus собирает native binary?](#q9--как-quarkus-собирает-native-binary)
- [Q10. (!) Какие преимущества и недостатки у native image?](#q10--какие-преимущества-и-недостатки-у-native-image)
- [Q11. Что такое closed-world assumption?](#q11-что-такое-closed-world-assumption)
- [Q12. Как работает reflection в native image?](#q12-как-работает-reflection-в-native-image)

**REST и MicroProfile**
- [Q13. (!) Чем отличаются RESTEasy Reactive и RESTEasy Classic?](#q13--чем-отличаются-resteasy-reactive-и-resteasy-classic)
- [Q14. (!) Какие части MicroProfile поддерживает Quarkus?](#q14--какие-части-microprofile-поддерживает-quarkus)
- [Q15. Как устроен config через MicroProfile Config?](#q15-как-устроен-config-через-microprofile-config)
- [Q16. Health, Metrics, OpenAPI — они встроенные?](#q16-health-metrics-openapi--они-встроенные)

**Реактивный стек**
- [Q17. (!) Что такое Mutiny?](#q17--что-такое-mutiny)
- [Q18. Чем Mutiny отличается от Reactor и RxJava?](#q18-чем-mutiny-отличается-от-reactor-и-rxjava)
- [Q19. Что такое Uni и Multi в Mutiny?](#q19-что-такое-uni-и-multi-в-mutiny)
- [Q20. (!) Как работает Vert.x под капотом?](#q20--как-работает-vertx-под-капотом)

**Persistence**
- [Q21. (!) Что такое Hibernate ORM with Panache?](#q21--что-такое-hibernate-orm-with-panache)
- [Q22. Чем различаются Active Record и Repository в Panache?](#q22-чем-различаются-active-record-и-repository-в-panache)
- [Q23. Что такое Hibernate Reactive?](#q23-что-такое-hibernate-reactive)

**Dev experience**
- [Q24. (!) Что такое dev mode и live reload?](#q24--что-такое-dev-mode-и-live-reload)
- [Q25. Что такое continuous testing?](#q25-что-такое-continuous-testing)
- [Q26. Что такое Dev Services в Quarkus?](#q26-что-такое-dev-services-в-quarkus)

**Тестирование**
- [Q27. (!) Что такое @QuarkusTest и в чём его особенности?](#q27--что-такое-quarkustest-и-в-чём-его-особенности)
- [Q28. Как устроена интеграция с RestAssured?](#q28-как-устроена-интеграция-с-restassured)

**Production**
- [Q29. (!) Как Quarkus интегрируется с Kubernetes?](#q29--как-quarkus-интегрируется-с-kubernetes)
- [Q30. (!) Когда выбирать Quarkus вместо Spring Boot?](#q30--когда-выбирать-quarkus-вместо-spring-boot)
- [Q31. (!) Какие минусы у Quarkus?](#q31--какие-минусы-у-quarkus)

## Q1. (!) Что такое Quarkus и зачем он нужен?

Quarkus объединяет библиотеки Java с расширениями, которые готовят приложение к запуску при сборке. Например, расширение Quarkus REST находит методы Jakarta REST и подготавливает обработчики запросов. При обращении к сервису обработчик читает параметры конкретного запроса и вызывает метод ресурса.

Такой подход применим и на обычной JVM. Для функции, которая часто стартует с нуля, отдельно стоит измерить native-сборку. Для постоянно работающего сервиса важны также пропускная способность после прогрева и задержка под нагрузкой. [Руководство по измерениям](https://quarkus.io/guides/performance-measure/)

## Q2. (!) Чем Quarkus отличается от Spring Boot?

В Quarkus расширения участвуют в сборке приложения. Контейнер ArC заранее разрешает зависимости в точках внедрения и генерирует вспомогательные классы CDI. Spring Boot при обычном запуске на JVM создаёт контекст Spring и регистрирует бины при старте. В режиме AOT Spring также заранее обрабатывает определения бинов. Оба фреймворка поддерживают Native Image.

Например, при переносе REST-сервиса нужно сопоставить области жизни бинов, условия их регистрации и модель исполнения обработчиков. Для сравнения стоимости двух реализаций задают одинаковые нагрузку, лимиты контейнера и критерий готовности. [Spring Boot AOT](https://docs.spring.io/spring-boot/reference/packaging/aot.html)

## Q3. (!) Что такое supersonic subatomic Java?

Supersonic Subatomic Java обозначает две цели Quarkus: быстрый запуск и небольшой объём памяти процесса. Предварительная обработка метаданных сокращает работу при старте. Сборка Native Image дополнительно компилирует достижимый код заранее.

Например, для сервиса заказов измеряют время от запуска процесса до первого успешного запроса к сервису и RSS после прогрева. Тест должен использовать одинаковую базу, набор расширений и профиль нагрузки. Размер Java heap описывает лишь часть памяти процесса. [Методика измерений Quarkus](https://quarkus.io/guides/performance-measure/)

## Q4. Что такое extensions в Quarkus?

Расширение интегрирует библиотеку или API с механизмами сборки и запуска Quarkus. Приложение подключает runtime-артефакт. Инструменты сборки находят соответствующий deployment-артефакт и выполняют его шаги во время augmentation.

Например, проект с импортированным Quarkus BOM подключает REST с JSON через Maven:

```xml
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-rest-jackson</artifactId>
</dependency>
```

Расширение может зарегистрировать метаданные для известных ему типов. Если приложение выбирает класс по строке из внешней конфигурации, достижимость такого класса в native-сборке нужно проверить отдельно. [Quarkus REST](https://quarkus.io/guides/rest/)

## Q5. (!) Что такое build-time DI и почему это важно?

ArC при сборке обнаруживает CDI-бины, разрешает точки внедрения и генерирует классы для создания экземпляров и клиентские прокси. Если конструктору нужен PaymentGateway и среди зарегистрированных бинов нет подходящего по типу и квалификаторам, сборка приложения завершится ошибкой.

Экземпляры создаются при работе приложения с учётом области жизни. Например, бин с областью запроса получает состояние текущего запроса только после его поступления. Успешная проверка внедрения клиента базы также ничего не говорит о доступности сервера по сети. [Интеграция CDI в Quarkus](https://quarkus.io/guides/cdi-integration/)

## Q6. (!) Как Quarkus генерирует код во время сборки?

При сборке приложения Quarkus выполняет шаги расширений (augmentation). Например, шаг расширения находит классы с нужной аннотацией в индексе Jandex. По результату он может сгенерировать байткод или передать данные следующему шагу.

Момент исполнения сгенерированного кода зависит от фазы и способа упаковки.

| Фаза | JVM | Native Image |
|---|---|---|
| Augmentation | Во время сборки приложения | Во время сборки приложения |
| Static init | В начале запуска процесса | Во время создания образа, с сохранением подготовленного состояния |
| Runtime init | При запуске приложения | При запуске исполняемого файла |

Например, список поддерживаемых форматов можно вычислить заранее. Подключение к брокеру открывают в runtime init, когда известен адрес в окружении и процесс может владеть соединением. [Разработка расширений](https://quarkus.io/guides/writing-extensions/)

## Q7. Что такое recorder и BuildItem?

BuildItem переносит типизированный результат между шагами сборки. Если один шаг читает индекс и выдаёт список обработчиков, другой может принять этот результат и сгенерировать таблицу маршрутизации. Зависимость между производителем и потребителем определяет порядок выполнения шагов.

Recorder позволяет при сборке записать вызов, который выполнится в выбранной фазе инициализации. Например, шаг с `@Record(RUNTIME_INIT)` может записать создание клиента брокера. Во время augmentation Quarkus формирует код вызова. Соединение открывается после запуска приложения. В руководстве Quarkus 4.0 этот API описан как legacy. Для нового расширения стоит также изучить startup services. [Инициализация расширений](https://quarkus.io/guides/writing-extensions/)

## Q8. (!) Что такое GraalVM Native Image?

Native Image анализирует достижимый Java-код и заранее компилирует его для целевой ОС и архитектуры. Исполняемый файл включает среду выполнения, в том числе сборщик мусора. Для запуска отдельная установка JDK не нужна. Зависимости от системных библиотек определяются способом линковки.

Например, Linux-бинарник для x86-64 можно запустить в совместимом образе без JRE. Для Linux на ARM64 потребуется сборка под другую архитектуру. [Сборка native-приложения](https://quarkus.io/guides/building-native-image/)

## Q9. (!) Как Quarkus собирает native binary?

В Maven-проекте, сгенерированном Quarkus, свойство `native` активирует профиль нативной сборки. Для получения Linux-бинарника на машине с Docker или Podman можно запустить компилятор в контейнере.

```bash
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

Для Gradle соответствующая команда использует параметр плагина:

```bash
./gradlew build -Dquarkus.native.enabled=true -Dquarkus.native.container-build=true
```

Quarkus сначала обрабатывает приложение и расширения, затем запускает Native Image. Maven помещает исполняемый файл с суффиксом `-runner` в `target/`. Для запуска проверьте архитектуру и совместимость системных библиотек образа. Например, созданный в Linux-контейнере бинарник на macOS запускают внутри совместимого Linux-контейнера. [Параметры native-сборки](https://quarkus.io/guides/building-native-image/)

## Q10. (!) Какие преимущества и недостатки у native image?

Native Image переносит компиляцию в CI и сокращает объём работы при старте процесса. Это особенно интересно сервису, который масштабируется с нуля. Цена включает время и память сборщика, отдельные артефакты для целевых платформ и проверку динамических путей приложения.

Для выбора формата соберите JVM- и native-варианты одной версии сервиса. На одинаковых лимитах отдельно измерьте время до первого успешного бизнес-запроса, RSS процесса после прогрева и p99 при заданной интенсивности запросов. Если большую часть холодного старта занимает подключение к удалённой базе, ускорение инициализации Java может мало изменить задержку пользователя. [Измерение производительности](https://quarkus.io/guides/performance-measure/)

## Q11. Что такое closed-world assumption?

Гипотеза закрытого мира означает, что набор классов и вызываемого кода для исполняемого файла определяется во время его сборки. Значения входных данных по-прежнему могут меняться. Например, имя формата из запроса может выбирать один из двух обработчиков, известных сборщику.

Если библиотека находит обработчики по именам классов и использует рефлексию, сборщику могут понадобиться дополнительные метаданные. Их можно предоставить для заранее известного набора типов. Плагин, поставленный новым JAR после выпуска бинарника, в этот набор не входит. Для его исполнения понадобится новый бинарник или отдельный процесс, который умеет загружать такие плагины. [Native Image в Quarkus](https://quarkus.io/guides/writing-native-applications-tips/)

## Q12. Как работает reflection в native image?

Native Image может вывести некоторые обращения к классам и членам из констант в коде. Метаданные также могут поставить расширения или сами библиотеки. Для динамического обращения, которого сборщик не видит, разработчик регистрирует нужные типы и операции.

Например, сторонний десериализатор читает имя DTO из конфигурации и вызывает его конструктор. Когда исходник DTO чужой, регистрацию можно расположить в собственном классе:

```java
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection(targets = PartnerOrder.class)
final class PartnerReflectionConfig {}
```

Проверяют именно ветку десериализации в собранном бинарнике. Tracing agent может собрать начальные метаданные при запуске тестов на JVM. Если тесты обработали только заказ, агент не узнает о рефлексивном создании возврата. [Регистрация типов для рефлексии](https://quarkus.io/guides/writing-native-applications-tips/)

## Q13. (!) Чем отличаются RESTEasy Reactive и RESTEasy Classic?

Quarkus REST, ранее RESTEasy Reactive, реализует Jakarta REST поверх Vert.x и поддерживает синхронные и реактивные методы. RESTEasy Classic использует другой набор расширений и провайдеров. При миграции ресурса проверьте его фильтры, обработчики ошибок и сериализацию. Одного совпадения аннотаций Jakarta REST недостаточно для проверки совместимости.

В стандартной конфигурации Quarkus REST синхронный обработчик с результатом `Order` выполняется на worker thread. Метод с результатом `Uni<Order>` обычно начинает работу на I/O thread. Если такой метод сперва синхронно читает заказ через JDBC, поток уже заблокирован к моменту возврата `Uni`. Для этого пути подходят синхронная сигнатура или явная аннотация `@Blocking`. Для сквозного неблокирующего пути нужен асинхронный драйвер.

Начиная с Quarkus 3.35 аннотация `@Transactional` сама по себе больше не переводит метод с реактивным результатом на worker thread. Это важно при обновлении приложения с блокирующим доступом к данным. [Выбор потока в Quarkus REST](https://quarkus.io/guides/rest/)

## Q14. (!) Какие части MicroProfile поддерживает Quarkus?

MicroProfile определяет API для отдельных задач. Например, `@ConfigProperty` читает конфигурацию, а `@RegisterRestClient` объявляет типизированный HTTP-клиент. Для клиента с JSON через Jackson в приложении используют расширение `quarkus-rest-client-jackson`. Аннотацией `@RestClient` помечают точку внедрения клиента.

| Задача | Расширение |
|---|---|
| Проверки здоровья | `quarkus-smallrye-health` |
| Описание REST API | `quarkus-smallrye-openapi` |
| Политики повторов и circuit breaker | `quarkus-smallrye-fault-tolerance` |
| Проверка JWT и доступ к claims | `quarkus-smallrye-jwt` |

Для метрик приложение может использовать API Micrometer, для трассировки вызовов между сервисами подходит OpenTelemetry. Это самостоятельные API со своими расширениями. Например, аннотации MicroProfile Metrics нельзя механически перенести в проект, подключив только реестр Prometheus для Micrometer. [REST Client](https://quarkus.io/guides/rest-client/) · [Micrometer](https://quarkus.io/guides/telemetry-micrometer/)

## Q15. Как устроен config через MicroProfile Config?

SmallRye Config выбирает значение по приоритету источника и преобразует его к типу получателя. Например, в упакованном `application.properties` задано `orders.timeout=PT2S`, в окружении задано `ORDERS_TIMEOUT=PT5S`, а процесс запущен с `-Dorders.timeout=PT1S`. При стандартных приоритетах приложение получит одну секунду.

Для одного значения подходит `@ConfigProperty(name = "orders.timeout")`. Группу связанных параметров удобно описать интерфейсом SmallRye Config:

```java
@ConfigMapping(prefix = "orders")
public interface OrdersConfig {
    Duration timeout();
    Optional<String> region();
}
```

Отсутствие обязательного тайм-аута или ошибка преобразования помешает создать mapping. Параметр окружения для runtime-конфигурации может стать известен только при старте процесса. Отдельно в документации расширений отмечены настройки, которые фиксируются при сборке. [Справочник конфигурации](https://quarkus.io/guides/config-reference/)

## Q16. Health, Metrics, OpenAPI — они встроенные?

Каждую возможность подключает своё расширение. При стандартных путях SmallRye Health предоставляет `/q/health/live` и `/q/health/ready`, Micrometer с реестром Prometheus публикует `/q/metrics`, а SmallRye OpenAPI формирует описание API на `/q/openapi`. Swagger UI обычно доступен в dev и test. Для поставки UI в production его включают явно.

Например, при потере обязательной БД readiness может вернуть DOWN, чтобы Kubernetes перестал направлять новые запросы на реплику. Если процесс способен восстановить соединение, включение этой же зависимости в liveness может вызвать лишние перезапуски при общей аварии БД. Проверку readiness реализуют как CDI-бин `HealthCheck` с `@Readiness` и ограничивают время обращения к зависимости. [SmallRye Health](https://quarkus.io/guides/smallrye-health/) · [OpenAPI и Swagger UI](https://quarkus.io/guides/openapi-swaggerui/)

## Q17. (!) Что такое Mutiny?

Mutiny описывает асинхронную работу через события. Оператор `onItem().transform` синхронно преобразует полученное значение, а `onItem().transformToUni` связывает его со следующей асинхронной операцией. Ошибку можно обработать в той же цепочке.

Например, клиент возвращает `Uni<Order>` и гарантирует ошибку при отсутствии заказа. REST-ресурс может вернуть результат преобразования без отдельной подписки:

```java
return client.getOrder(id)
        .onItem().transform(order -> order.status());
```

Quarkus REST подпишется на возвращённый результат. Вторая ручная подписка на холодный источник может повторить HTTP-вызов. [Работа с Mutiny](https://quarkus.io/guides/mutiny-primer/)

## Q18. Чем Mutiny отличается от Reactor и RxJava?

Выбирая тип, проверьте, как он кодирует отсутствие значения и умеет ли потребитель регулировать поток. Mutiny Uni допускает успешное событие с null. Reactor Mono и RxJava Maybe могут завершиться без элемента. RxJava Single при успехе выдаёт ровно один ненулевой элемент.

Для потока элементов с управлением спросом подходят Mutiny Multi, Reactor Flux и RxJava Flowable. У RxJava Observable такого протокола нет. Например, при адаптации быстрого Observable к медленному потребителю нужно явно решить, можно ли терять элементы, накапливать их в пределах лимита или завершать обработку ошибкой. [Модель событий Mutiny](https://smallrye.io/smallrye-mutiny/latest/reference/what-makes-mutiny-different/)

## Q19. Что такое Uni и Multi в Mutiny?

Uni моделирует один результат или ошибку. Multi может передать несколько элементов, завершиться без элементов или завершиться ошибкой. В Multi значение null недопустимо. Например, загрузка одной страницы заказов может вернуть `Uni<List<Order>>`. Подписчик получит весь список одним событием. Для последовательной передачи заказов потребителю нужен `Multi<Order>` и источник, способный выдавать их постепенно.

Подписка запускает работу холодного источника. Уже созданный CompletionStage может выполнять запрос до подписки. Если каждый подписчик должен запустить отдельный вызов, передайте поставщик:

```java
Uni<Order> load = Uni.createFrom().completionStage(() -> client.fetch(id));
```

Здесь `client.fetch(id)` создаёт новый CompletionStage при каждом вызове. Повторная подписка заново обратится к клиенту, что важно для операций с побочными эффектами. [Руководство Mutiny](https://quarkus.io/guides/mutiny-primer/)

## Q20. (!) Как работает Vert.x под капотом?

Vert.x обслуживает события небольшим числом потоков event loop. Когда асинхронный SQL-клиент ждёт ответа БД, поток может обрабатывать другие запросы. После поступления результата выполняется обработчик продолжения. Mutiny задаёт форму этой цепочки и может работать с источниками, которые вообще не используют Vert.x.

Если обработчик на event loop синхронно ждёт JDBC, файлового ввода или долго вычисляет результат, задержатся и другие запросы на этом потоке. Для блокирующего HTTP-обработчика можно выбрать worker thread через `@Blocking`. Увеличение пула ограничено числом соединений с БД и доступным CPU. [Архитектура реактивных приложений](https://quarkus.io/guides/quarkus-reactive-architecture/)

## Q21. (!) Что такое Hibernate ORM with Panache?

Hibernate ORM with Panache добавляет к Hibernate операции поиска, сохранения и удаления. В стиле Active Record сущность может наследовать PanacheEntity, которая предоставляет сгенерированный идентификатор Long. Методы поиска принимают параметры запросов.

```java
@Entity
public class Person extends PanacheEntity {
    public String name;

    public static List<Person> named(String name) {
        return list("name", name);
    }
}
```

При записи сервис открывает транзакцию, например через `@Transactional` на CDI-методе, создаёт Person и вызывает `persist()`. SQL может уйти в БД при flush. Успешный flush ещё допускает последующий откат транзакции. [Hibernate ORM with Panache](https://quarkus.io/guides/hibernate-orm-panache/)

## Q22. Чем различаются Active Record и Repository в Panache?

В Active Record вызывающий код обращается к методам сущности, например `Person.named("Анна")`. В стиле Repository запросы находятся в CDI-компоненте, который можно передать сервису как зависимость:

```java
@ApplicationScoped
public class People implements PanacheRepository<Person> {
    public List<Person> named(String name) {
        return list("name", name);
    }
}
```

Второй стиль удобен, когда один сервис нужно проверить с заранее заданными ответами репозитория, а SQL-запросы проверить отдельно на БД. Оба стиля используют Hibernate. Перенос запроса в репозиторий сам по себе не меняет момент загрузки связей и границы транзакции. [Два стиля Panache](https://quarkus.io/guides/hibernate-orm-panache/)

## Q23. Что такое Hibernate Reactive?

Hibernate Reactive выполняет запросы через реактивный SQL-клиент. Для PostgreSQL нужны расширения Hibernate Reactive и реактивного драйвера. Операции связывают в одну цепочку, чтобы завершение HTTP-запроса учитывало результат записи и транзакции.

Например, Person наследует PanacheEntity из пакета `io.quarkus.hibernate.reactive.panache`. CDI-сервис открывает транзакцию для подписки на возвращённый Uni:

```java
@WithTransaction
public Uni<Void> create(String name) {
    Person person = new Person();
    person.name = name;
    return person.persist().replaceWithVoid();
}
```

Ошибка записи доходит до подписчика. Принудительный flush позволяет раньше обнаружить нарушение ограничения БД, но фиксация по-прежнему происходит при завершении транзакции. Реактивную сессию нельзя произвольно разделять между параллельными цепочками. [Hibernate Reactive with Panache](https://quarkus.io/guides/hibernate-reactive-panache/)

## Q24. (!) Что такое dev mode и live reload?

Команда `./mvnw quarkus:dev` запускает среду разработки. После правки обработчика повторный HTTP-запрос может инициировать перекомпиляцию и перезагрузку приложения в той же JVM. Так можно сразу проверить новый ответ. Состояние CDI-бина в памяти при перезагрузке может быть потеряно, а строка во внешней БД сохранится.

Dev UI доступен по стандартному пути `/q/dev-ui`. Наличие инструмента в dev mode ничего не говорит о составе упакованного приложения. [Dev mode](https://quarkus.io/guides/dev-mode-differences/)

## Q25. Что такое continuous testing?

Continuous testing отслеживает изменения и повторно запускает тесты, которые Quarkus считает затронутыми. Например, после изменения форматтера можно получить результат его теста прямо в консоли dev mode. Выбор зависит от сведений о выполнении тестов. Если менялся общий конфигурационный файл или внешняя система, для проверки всего сценария стоит запустить полный набор.

По умолчанию тестирование в dev mode доступно в состоянии paused. Его можно запустить из консоли или Dev UI. Чтобы запускать автоматически при старте, задайте `quarkus.test.continuous-testing=enabled`. [Continuous testing](https://quarkus.io/guides/continuous-testing/)

## Q26. Что такое Dev Services в Quarkus?

В dev и test расширения могут сами предоставить зависимость и передать приложению параметры подключения. Например, проект с JDBC-драйвером PostgreSQL и `quarkus.datasource.db-kind=postgresql` может получить тестовую БД в контейнере, если URL не настроен, Dev Services включены и доступен контейнерный runtime.

Если тест должен использовать подготовленную БД с конкретной схемой, задайте URL и учётные данные в тестовом профиле. У разных расширений свои условия запуска и повторного использования ресурсов. В production адрес внешнего сервиса задают отдельно. [Dev Services](https://quarkus.io/guides/dev-services/)

## Q27. (!) Что такое @QuarkusTest и в чём его особенности?

Аннотация `@QuarkusTest` запускает приложение для тестов на JVM. В тест можно внедрить CDI-сервис через `@Inject` или обратиться к ресурсу через HTTP. Для подмены подходящего бина нормальной области видимости доступен `@InjectMock` при подключённой тестовой интеграции Mockito.

Выбор зависит от границы проверки. Вызов внедрённого сервиса проверит бизнес-правило, а HTTP-запрос дополнительно проверит маршрутизацию и сериализацию. Запись через HTTP может зафиксироваться в собственной транзакции обработчика, даже если тест откатывает свою транзакцию.

Для проверки собранного JAR или native executable используется `@QuarkusIntegrationTest`. Приложение запускается отдельно. Например, проверять динамическую десериализацию в native нужно запросом к собранному native-артефакту. [Тестирование приложений](https://quarkus.io/guides/getting-started-testing/)

## Q28. Как устроена интеграция с RestAssured?

При подключённой тестовой зависимости REST Assured интеграция Quarkus настраивает адрес и порт тестового приложения. Пусть в фикстуре присутствует только заказ 42 и контракт ответа содержит ровно два поля. Тест проверит статус, тип содержимого и весь JSON-объект независимо от порядка ключей:

```java
given().when().get("/orders/42")
    .then().statusCode(200)
    .contentType(ContentType.JSON)
    .body("$", equalTo(Map.of("id", 42, "status", "NEW")));
```

Ответ с лишним полем или другим типом id нарушит эту проверку. Для сценария отсутствующего заказа нужен отдельный запрос с идентификатором, которого нет в фикстуре. [HTTP-тесты в Quarkus](https://quarkus.io/guides/getting-started-testing/)

## Q29. (!) Как Quarkus интегрируется с Kubernetes?

Расширение `quarkus-kubernetes` при упаковке приложения генерирует ресурсы Kubernetes. Например, для Maven-проекта с этим расширением можно задать число реплик и запрос ресурсов:

```properties
quarkus.kubernetes.replicas=3
quarkus.kubernetes.resources.requests.memory=128Mi
```

После `./mvnw package` результат можно прочитать в каталоге `target/kubernetes/` в форматах YAML и JSON. Проверьте в Deployment число реплик и запрос памяти контейнера. Генерация файлов сама по себе не создаёт реплики в кластере. Для фактического запуска нужны доступный образ и применение манифеста средствами доставки. [Интеграция с Kubernetes](https://quarkus.io/guides/deploying-to-kubernetes/)

## Q30. (!) Когда выбирать Quarkus вместо Spring Boot?

Решение зависит от ограничений сервиса. Для функции, которая масштабируется с нуля, сравните время до первого успешного бизнес-запроса, включая соединения с зависимостями. Для постоянно работающего API измерьте RSS и задержки при одинаковом потоке запросов после прогрева. Сравнение имеет смысл для одинаковых функций, лимитов, версий библиотек и целевой платформы.

Например, перед переносом сервиса со Spring Boot проверьте на небольшом сценарии поддержку обязательного SDK, транзакции и трассировку. Затем сопоставьте измеренный выигрыш со стоимостью переноса и поддержки. Использование Kubernetes само по себе не определяет выбор фреймворка. [Методика измерений](https://quarkus.io/guides/performance-measure/)

## Q31. (!) Какие минусы у Quarkus?

Ограничения зависят от способа поставки. Build-time настройки требуют пересборки при изменении. Например, если разные среды должны получать один артефакт, заранее выясните, какие параметры расширений допускают переопределение при старте.

Native-сборка добавляет в CI компилятор, ресурсы для анализа достижимости и проверку на целевой платформе. Если сторонняя библиотека выбирает обработчик по конфигурации, воспроизведите именно этот путь в упакованном бинарнике. Для обычной JVM-сборки эти затраты на Native Image отсутствуют.

Реактивная модель также влияет на эксплуатацию. Команде, использующей блокирующий SDK, нужно явно выбрать место выполнения вызова и ограничить конкуренцию. Применимость Quarkus оценивают по этим конкретным ограничениям и результатам тестов приложения. [Различия dev и production](https://quarkus.io/guides/dev-mode-differences/) · [Подготовка native-приложений](https://quarkus.io/guides/writing-native-applications-tips/)

## See also

- [Spring Boot](../spring/spring-boot-interview.md) — главный конкурент
- [Ktor](ktor-interview.md) — другой lightweight JVM фреймворк
- [Micronaut](micronaut-interview.md) — ещё один build-time DI фреймворк
- [Vert.x](vertx-interview.md) — основа реактивного стека Quarkus
- [Spring WebFlux](../spring/spring-webflux-interview.md) — реактивный аналог
- [Hibernate](../../databases/hibernate-interview.md) — основа Panache
- [Spring Data JPA](../spring/spring-data-jpa-interview.md) — аналог Repository в Spring
- [Микросервисы](../../architecture/microservices-interview.md) — основное применение Quarkus
- [Kubernetes](../../devops/kubernetes-interview.md) — нативная интеграция
- [Docker](../../devops/docker-interview.md) — для native image
- [JVM](../../jvm/jvm-interview.md) — JIT vs AOT компиляция
- [JVM Performance Tuning](../../performance/jvm-performance-tuning-interview.md) — startup и memory
- [Memory Management](../../performance/memory-management-interview.md) — почему native жрёт меньше
- [Integration Testing](../../testing/integration-testing-interview.md) — RestAssured

- [Micronaut](micronaut-interview.md)
- [Vert.x](vertx-interview.md)
- [Spring AOP](../spring/spring-aop-interview.md)
- [Spring Batch](../spring/spring-batch-interview.md)
- [Spring Boot Actuator](../spring/spring-boot-actuator-interview.md)
