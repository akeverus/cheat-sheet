---
title: "Вопросы на собеседовании: GraalVM Native Image"
description: "GraalVM Native Image и Spring Boot AOT: компиляция в нативный бинарник, closed world assumption, reflection hints, сравнение с JVM, ограничения"
tags:
  - interview
  - jvm
  - graalvm-native-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "GraalVM Native Image"
  - "GraalVM Native Image interview"
  - "GraalVM Native собеседование"
prerequisites: []
next: []
updated: "2026-12-12"
---
# Вопросы на собеседовании: `GraalVM Native Image`

GraalVM Native Image компилирует достижимый Java-код в исполняемый файл для выбранной платформы. На примере Spring Boot разберём, какие решения принимает сборщик, какие данные приложение получает при запуске и как проверить путь, который работает на JVM, но ломается в нативной сборке.

## Полезные ссылки

### Официальная документация

- [GraalVM Native Image](https://www.graalvm.org/latest/reference-manual/native-image/basics/)
- [Метаданные достижимости](https://www.graalvm.org/latest/reference-manual/native-image/metadata/)
- [Spring Boot и Native Image](https://docs.spring.io/spring-boot/reference/packaging/native-image/introducing-graalvm-native-images.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. (!) Что такое GraalVM Native Image?](#q1--что-такое-graalvm-native-image)
- [Q2. (!) Чем AOT отличается от JIT компиляции?](#q2--чем-aot-отличается-от-jit-компиляции)
- [Q3. Что такое Closed World Assumption?](#q3-что-такое-closed-world-assumption)
- [Q4. Как GraalVM строит граф достижимости?](#q4-как-graalvm-строит-граф-достижимости)

**Native Image vs JVM**
- [Q5. (!) Чем Native Image отличается от JVM по характеристикам?](#q5--чем-native-image-отличается-от-jvm-по-характеристикам)
- [Q6. В каких сценариях Native Image предпочтительнее JVM?](#q6-в-каких-сценариях-native-image-предпочтительнее-jvm)

**Spring Boot AOT**
- [Q7. (!) Как Spring Boot 3 поддерживает Native Image?](#q7--как-spring-boot-3-поддерживает-native-image)
- [Q8. Что такое AOT-процессинг в Spring Boot?](#q8-что-такое-aot-процессинг-в-spring-boot)
- [Q9. Как собрать Spring Boot приложение как Native Image?](#q9-как-собрать-spring-boot-приложение-как-native-image)

**Ограничения и конфигурация**
- [Q10. (!) Какие ограничения у Native Image?](#q10--какие-ограничения-у-native-image)
- [Q11. Как зарегистрировать рефлексию для Native Image?](#q11-как-зарегистрировать-рефлексию-для-native-image)
- [Q12. Что такое RuntimeHints в Spring?](#q12-что-такое-runtimehints-в-spring)
- [Q13. Как работают JSON-конфигурации для native-image?](#q13-как-работают-json-конфигурации-для-native-image)

**Тестирование и отладка**
- [Q14. Как тестировать Spring Boot Native приложения?](#q14-как-тестировать-spring-boot-native-приложения)
- [Q15. Как тестировать RuntimeHints?](#q15-как-тестировать-runtimehints)

## Q1. (!) Что такое GraalVM Native Image?

Сборщик `native-image` принимает Java-байткод. Результат включает машинный код достижимых методов и компоненты среды выполнения, например сборщик мусора, поддержку потоков и исключений. На целевой машине отдельная JRE для запуска такого файла не нужна.

Например, для класса с методом `main` в текущем каталоге можно сравнить два способа запуска:

```bash
javac Hello.java
java Hello
native-image -cp . -o hello Hello
./hello
```

Команда сборки предполагает установленный Native Image и системный набор инструментов для компиляции и линковки. Файл для Linux ARM64 требует совместимой платформы. По умолчанию у файла могут оставаться зависимости от системных библиотек, поэтому возможность запуска в пустом контейнере проверяют отдельно. [Основы Native Image](https://www.graalvm.org/latest/reference-manual/native-image/basics/)

## Q2. (!) Чем AOT отличается от JIT компиляции?

AOT (ahead-of-time) создаёт машинный код до запуска экземпляра. JIT (just-in-time) может компилировать горячие методы уже работающего приложения. У HotSpot профиль реальных типов аргументов помогает выбрать, например, подходящий метод для встраивания. Если позже появляется другой тип, среда может отменить такую оптимизацию и перекомпилировать код.

У Native Image машинный код готов при старте. Первый HTTP-запрос всё равно может ждать DNS, соединения с базой и заполнения кэша. Время первого ответа и пропускную способность после прогрева измеряют независимо.

Если дистрибутив поддерживает PGO, можно собрать инструментированный файл, выполнить на нём характерную нагрузку и передать записанный профиль в следующую AOT-сборку. Профиль короткой административной команды мало говорит о ветвях, которые проходит обработчик заказов. [Профильная оптимизация GraalVM](https://www.graalvm.org/latest/reference-manual/native-image/optimizations-and-performance/PGO/)

## Q3. Что такое Closed World Assumption?

Допущение замкнутого мира означает, что при построении файла сборщику известен набор исполняемого Java-кода. Выбирать поведение по входным данным по-прежнему можно. Например, значение `"csv"` из конфигурации может выбрать один из двух включённых при сборке экспортёров.

Сложность возникает, когда приложение получает имя класса извне и вызывает его конструктор через reflection. Сборщику нужны возможные типы и сведения о вызываемых конструкторах. Если класс уже входит в зависимости, их можно указать в reachability metadata. JAR с третьим экспортёром, появившийся после выпуска файла, такая запись добавить не сможет. Для нового Java-плагина потребуется новая сборка или отдельный процесс с собственным механизмом загрузки. [Метаданные достижимости](https://www.graalvm.org/latest/reference-manual/native-image/metadata/)

## Q4. Как GraalVM строит граф достижимости?

Сборщик начинает анализ с точек входа, в том числе `main`, и распространяет информацию о достижимых типах и вызовах. Анализ консервативен. Если обе реализации интерфейса могут попасть в переменную, могут понадобиться обе, даже когда на тестовом запуске выбрали только одну.

```java
Exporter exporter = args.length == 0 ? new CsvExporter() : new JsonExporter();
exporter.write(report);
```

Оба конструктора видны в коде. У вызова `Class.forName(args[0])` значение аргумента, напротив, определяется при запуске. Часть вызовов с константами сборщик умеет вычислить сам. Когда нужную операцию вывести нельзя, добавьте метаданные.

Tracing Agent наблюдает динамические операции в обычной JVM. Для сбора начального набора можно выполнить:

```bash
java -agentlib:native-image-agent=config-output-dir=observed -jar app.jar
```

Прогоните каждый поддерживаемый экспортёр и штатно остановите процесс, затем изучите полученные файлы. Агент не наблюдает ветку обработки ошибок, если ни один запрос её не вызвал. [Сбор метаданных агентом](https://www.graalvm.org/latest/reference-manual/native-image/metadata/AutomaticMetadataCollection/)

## Q5. (!) Чем Native Image отличается от JVM по характеристикам?

Native Image переносит часть работы из запуска процесса в сборку. Это часто сокращает время старта и потребление памяти. Масштаб изменения, пиковая пропускная способность, p99 и размер контейнера зависят от приложения и настроек.

Для HTTP-сервиса запустите JVM и нативный файл с одинаковыми лимитами CPU и памяти. Из отдельного процесса измерьте время от запуска до первого успешного бизнес-запроса. После одинаковой нагрузки сравните RSS процессов, число успешных ответов в секунду и p99. Если JVM ещё прогревается, сохраните отдельно результаты прогрева и установившегося режима.

Heap показывает только управляемую память. RSS включает также резидентные страницы кода, стеков и других областей. Сравнение heap одного процесса с RSS другого не позволяет оценить экономию памяти. Размер образа контейнера и время полной сборки измерьте отдельно. [Spring Boot о характеристиках Native Image](https://docs.spring.io/spring-boot/reference/packaging/native-image/introducing-graalvm-native-images.html)

## Q6. В каких сценариях Native Image предпочтительнее JVM?

Native Image стоит рассмотреть для короткоживущей CLI-команды, функции с частыми холодными стартами или сервиса, число реплик которого ограничено доступной памятью. Важна доля затрат, на которую действительно влияет запуск Java-кода.

Например, CLI за 300 мс запускается и за 20 мс форматирует локальный файл. Здесь сокращение старта заметит почти каждый пользователь. Если тот же инструмент после запуска ждёт минутный ответ удалённой системы, выигрыш в общем времени будет гораздо меньше. Эти числа иллюстрируют расчёт, а не характеризуют GraalVM.

В Kubernetes измерьте время от решения масштабировать сервис до первого обслуженного запроса новой репликой. Планирование, скачивание контейнера и готовность зависимостей входят в этот интервал. Для долгоживущего сервиса добавьте измерения пропускной способности и памяти под постоянной нагрузкой. Если сервис загружает пользовательские Java-плагины после выпуска, проверьте совместимость этой модели с замкнутым миром до оптимизации старта.

## Q7. (!) Как Spring Boot 3 поддерживает Native Image?

В Spring Boot 3 поддержка Native Image встроена в сборку. Spring Framework 6 анализирует определения бинов и генерирует средства инициализации контекста. Затем GraalVM компилирует код приложения вместе со сгенерированным кодом и учитывает метаданные динамических операций. Отдельный экспериментальный проект Spring Native для этой схемы не нужен.

Например, для бина, объявленного методом конфигурации, Spring может сгенерировать код регистрации с известным типом и способом создания. GraalVM видит вызовы в этом коде. Настройка адреса сервиса по-прежнему может читаться при запуске, если от неё не зависит состав бинов.

Вопрос относится к ветке 3.x. Документация Spring указывает 4.2.0 как актуальный стабильный выпуск Boot. При сборке проекта 3.x выбирайте документацию и совместимые инструменты его ветки. [Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/reference/packaging/native-image/introducing-graalvm-native-images.html) и [Spring Boot 4.2](https://docs.spring.io/spring-boot/reference/packaging/native-image/introducing-graalvm-native-images.html)

## Q8. Что такое AOT-процессинг в Spring Boot?

На этапе Spring AOT контейнер обрабатывает определения бинов с учётом classpath и окружения сборки. Он подготавливает Java-код инициализации, байткод для поддерживаемых прокси и runtime hints. Это не снимок всех работающих singleton-объектов. Создание обычных экземпляров по подготовленным определениям происходит при запуске.

Предположим, бин клиента определяется только при `@ConditionalOnProperty(name = "mail.enabled", havingValue = "true")`. Если при AOT условие ложно, изменение свойства при запуске не добавит пропущенное определение. Но если бин включён и читает адрес SMTP при создании, адрес можно передать при запуске. Так же при AOT учитываются `@Profile`, определяющие состав контекста. [Spring Framework AOT](https://docs.spring.io/spring-framework/reference/core/aot.html)

## Q9. Как собрать Spring Boot приложение как Native Image?

Для проекта Boot 3.5 со Spring Boot Maven Plugin, родителем `spring-boot-starter-parent` и плагином `org.graalvm.buildtools:native-maven-plugin` доступны два способа:

```bash
./mvnw -Pnative native:compile
./mvnw -Pnative spring-boot:build-image
```

Первая команда использует локальный инструментарий GraalVM и создаёт исполняемый файл в `target/`. Вторая собирает контейнерный образ через buildpacks и требует доступного Docker. Обычная упаковка JAR сама по себе не подтверждает, что нативный файл создан.

В Gradle-проекте с плагинами Spring Boot и `org.graalvm.buildtools.native` локальный файл собирает `./gradlew nativeCompile`. Чтобы проверить результат, запустите именно полученный файл или образ и вызовите маршрут приложения. Справку по требованиям к JDK и инструментам берите из документации версии проекта. [Сборка приложения Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/how-to/native-image/developing-your-first-application.html)

## Q10. (!) Какие ограничения у Native Image?

У динамического доступа есть конкретный объект и операция. Сериализация, вызов конструктора по имени и JDK-прокси с заданным списком интерфейсов требуют разной информации. Для библиотек, генерирующих новые классы во время исполнения, проверьте поддержку выбранной версии и возможность генерации при сборке. То же касается тестовых инструментов с динамическими моками и средств профилирования, рассчитанных на JVMTI обычной JVM.

Отдельно проверьте время инициализации классов. Если класс инициализируется при сборке, значение статического поля может попасть в начальную кучу образа. Например, `static final String REGION = System.getenv("REGION")` способен сохранить регион сборочной машины. Приложение с другим значением переменной тогда выберет прежний регион. По той же причине нельзя полагаться на время сборки или сохранять состояние генератора случайных чисел для будущих запусков. Сборщик может отклонить неподдерживаемый объект в image heap.

Читайте параметры развёртывания при запуске или настройте инициализацию нужного класса через `--initialize-at-run-time=com.example.Region`. Проверьте два запуска одного файла с разными значениями REGION. [Инициализация и image heap](https://www.graalvm.org/latest/reference-manual/native-image/basics/)

## Q11. Как зарегистрировать рефлексию для Native Image?

Сначала установите, какая операция выполняется через reflection. Получение сведений о методе и вызов метода требуют разного доступа. Для Spring DTO, который сериализуется или создаётся через привязку данных, подходит `@RegisterReflectionForBinding(InvoiceDto.class)` на классе конфигурации. Это удобно, например, когда DTO используется косвенно и Spring не смог вывести его из сигнатуры контроллера.

Для собственного механизма создания объектов зарегистрируйте нужные конструкторы через `RuntimeHintsRegistrar`. Если код вызывает публичный конструктор, а подсказка описывает только поля класса, создание объекта всё ещё может завершиться ошибкой. Для библиотеки без зависимости от Spring используйте метаданные GraalVM из Q13. Проверяйте именно ту операцию, которую выполняет приложение, на типе, выбранном из входных данных. [Spring Runtime Hints](https://docs.spring.io/spring-framework/reference/core/aot.html)

## Q12. Что такое RuntimeHints в Spring?

RuntimeHints описывает операции, о которых Spring AOT должен сообщить инструментам сборки. У него есть отдельные API для рефлексии, ресурсов, Java serialization и JDK-прокси. Например, приложение выбирает HTML-шаблон письма по имени из настроек:

```java
final class MailHints implements RuntimeHintsRegistrar {
    @Override
    public void registerHints(RuntimeHints hints, ClassLoader classLoader) {
        hints.resources().registerPattern("mail/*.html");
    }
}

@Configuration(proxyBeanMethods = false)
@ImportRuntimeHints(MailHints.class)
class MailConfiguration {}
```

Шаблон должен присутствовать на classpath сборки. Для resource bundle предусмотрен `registerResourceBundle`. Для интерфейсного прокси регистрируют последовательность интерфейсов через `registerJdkProxy`. Прокси класса и прокси JDK имеют разный механизм создания. Порядок и состав интерфейсов в регистрации должны соответствовать реальному вызову. Библиотека может объявить свой регистратор в `META-INF/spring/aot.factories`. [Регистрация подсказок в Spring Framework](https://docs.spring.io/spring-framework/reference/core/aot.html)

## Q13. Как работают JSON-конфигурации для native-image?

Формат зависит от версии GraalVM. В современной документации используется `reachability-metadata.json`. Файл поставляют на classpath, например в `src/main/resources/META-INF/native-image/com.example/mailer/reachability-metadata.json`. Для шаблона, путь к которому строится по имени из настроек, запись может выглядеть так:

```json
{
  "resources": [
    { "glob": "mail/*.html" }
  ]
}
```

После сборки приложение читает включённый файл как classpath resource. Если потребителю нужен поток, используйте `getResourceAsStream`. Встроенный ресурс не обязан иметь путь в локальной файловой системе.

В проектах на более ранних версиях встречаются отдельные файлы `reflect-config.json`, `resource-config.json` и `proxy-config.json`. При миграции сверяйте схему и синтаксис шаблонов. Переименование старого файла с регулярными выражениями в новый не превращает их в glob. [Схема reachability metadata](https://www.graalvm.org/latest/reference-manual/native-image/metadata/)

## Q14. Как тестировать Spring Boot Native приложения?

Для бизнес-логики оставьте быстрые JVM-тесты. Если подозреваете ошибку генерации контекста, запустите JAR, в который при сборке уже включён AOT-код, командой `java -Dspring.aot.enabled=true -jar app.jar`. Такой запуск помогает проверить конфигурацию Spring, но JVM всё ещё имеет обычный доступ к classpath.

Для выполнения тестов внутри отдельного нативного тестового образа в настроенном проекте Boot 3.5 используйте `./mvnw -PnativeTest test` или `./gradlew nativeTest`. Тестовый образ содержит тесты и JUnit. Он может включать типы и ресурсы, отсутствующие в поставляемом приложении.

Для проверки поставки запустите собранный файл приложения как отдельный процесс. Вызовите маршрут, который по входному параметру выбирает шаблон письма, и проверьте содержимое ответа. Включите редкую ветку, например письмо об отказе. Мок сервиса шаблонов скрыл бы потерянный ресурс. Внешнюю почтовую систему при этом можно заменить тестовым HTTP-сервером. [Тестирование Native Image в Spring Boot 3.5](https://docs.spring.io/spring-boot/3.5/how-to/native-image/testing-native-applications.html)

## Q15. Как тестировать RuntimeHints?

Проверить вклад собственного регистратора можно обычным JVM-тестом. Предикат проверяет, покрывает ли зарегистрированный шаблон конкретный путь:

```java
@Test
void registersReceiptTemplate() {
    var hints = new RuntimeHints();
    new MailHints().registerHints(hints, getClass().getClassLoader());

    assertThat(RuntimeHintsPredicates.resource()
            .forResource("mail/receipt.html")).accepts(hints);
}
```

Здесь `MailHints` взят из Q12, а `assertThat` из AssertJ. Если поменять регистрацию на `sms/*.html`, проверка перестанет проходить. Для рефлексии выберите предикат, соответствующий требуемому полю, конструктору или методу.

Прямой вызов регистратора не проверяет, подключён ли он к конфигурации приложения и существует ли сам `mail/receipt.html`. Чтобы обнаружить ошибку подключения или упаковки, прочитайте шаблон и проверьте его содержимое в поставляемом нативном файле. [Проверка RuntimeHints](https://docs.spring.io/spring-framework/reference/core/aot.html)

## See also

- [JVM](jvm-interview.md). как работает JVM: ClassLoader, JIT, GC, memory model
- [JVM Performance Tuning](../performance/jvm-performance-tuning-interview.md). JIT-оптимизации и настройка GC
- [Spring Boot](../frameworks/spring/spring-boot-interview.md). auto-configuration, Spring Boot 3 features
- [Spring Framework](../frameworks/spring/spring-framework-interview.md). AOT context и BeanFactory в Spring 6
- [Java 17-21](../programming-languages/java/java-17-21-interview.md). Java 17 требование для Spring Boot 3, virtual threads
- [Virtual Threads](../programming-languages/java/java-virtual-threads-interview.md). альтернатива native для снижения resource overhead
- [Kubernetes](../devops/kubernetes-interview.md). развёртывание native контейнеров с fast startup
- [Docker](../devops/docker-interview.md). minimal Docker images для native executables
- [Cloud Native Patterns](../cloud/cloud-native-patterns-interview.md). паттерны для cloud где native image выигрывает
- [Micrometer](../monitoring/micrometer-interview.md). observability в native Spring Boot приложениях
- [CRaC](crac-interview.md). checkpoint/restore JVM для мгновенного старта (снимок прогретого процесса).
