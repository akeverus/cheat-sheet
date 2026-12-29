---
title: "Вопросы на собеседовании: Сериализация в Java"
description: "Полное руководство по вопросам собеседования на тему сериализации в Java: Serializable, Externalizable, serialVersionUID, transient, custom serialization, serialization proxy pattern, безопасность десериализации, ObjectInputFilter, Jackson, Gson, Protobuf, Avro, Kryo, records, sealed classes."
tags:
  - interview
  - programming-languages
  - java-serialization-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Serialization"
  - "Java Serialization interview"
  - "сериализация Java"
prerequisites: []
next: []
updated: "2026-05-14"
---
# Вопросы на собеседовании: Сериализация в Java

Полное руководство по вопросам собеседования на тему сериализации в `Java`. Охватывает стандартный механизм (`Serializable`, `Externalizable`), управление совместимостью (`serialVersionUID`), кастомную сериализацию, паттерн `Serialization Proxy`, безопасность десериализации, `ObjectInputFilter`, JSON-сериализацию (`Jackson`, `Gson`), сериализацию `record` и `sealed` классов, а также альтернативные форматы (`Protobuf`, `Avro`, `Kryo`).

Примеры стандартной сериализации ориентированы на JDK 21. Для библиотек и Spring версия указана в соответствующем вопросе.

## Полезные ссылки

### Официальная документация

- [Java Object Serialization Specification](https://docs.oracle.com/en/java/javase/17/docs/specs/serialization/index.html) — спецификация механизма сериализации
- [Serializable (Javadoc)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/io/Serializable.html) — документация маркерного интерфейса
- [ObjectInputFilter (Javadoc)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/io/ObjectInputFilter.html) — фильтрация при десериализации
- [Jackson Documentation](https://github.com/FasterXML/jackson-docs) — документация Jackson
- [Protocol Buffers Language Guide](https://protobuf.dev/programming-guides/proto3/) — руководство по Protobuf

- [Oracle, фильтрация при десериализации](https://docs.oracle.com/en/java/javase/21/core/serialization-filtering1.html)

### Baeldung

- [Introduction to Java Serialization — Baeldung](https://www.baeldung.com/java-serialization) — основы сериализации: ObjectOutputStream, ObjectInputStream
- [Intro to the Jackson ObjectMapper — Baeldung](https://www.baeldung.com/jackson-object-mapper-tutorial) — сериализация/десериализация JSON через Jackson
- [Different Serialization Approaches for Java — Baeldung](https://www.baeldung.com/java-serialization-approaches) — сравнение подходов: Java, JSON, Protobuf, Kryo

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы: `Serializable`, `serialVersionUID`, `transient`**
- [Q1. (!) Что такое сериализация и зачем она нужна?](#q1--что-такое-сериализация-и-зачем-она-нужна)
- [Q2. (!) Что такое маркерный интерфейс `Serializable`?](#q2--что-такое-маркерный-интерфейс-serializable)
- [Q3. (!) Что такое `serialVersionUID` и когда его задавать?](#q3--что-такое-serialversionuid-и-когда-его-задавать)
- [Q4. Какие поля не сериализуются (`transient`, `static`)?](#q4-какие-поля-не-сериализуются-transient-static)
- [Q5. Что происходит с совместимостью при изменении класса между версиями?](#q5-что-происходит-с-совместимостью-при-изменении-класса-между-версиями)

**`Externalizable`, наследование, специальные методы**
- [Q6. (!) Что такое `Externalizable` и чем отличается от `Serializable`?](#q6--что-такое-externalizable-и-чем-отличается-от-serializable)
- [Q7. Как сериализуется наследование (родитель не `Serializable`)?](#q7-как-сериализуется-наследование-родитель-не-serializable)
- [Q8. Как сериализовать объект в файл и обратно?](#q8-как-сериализовать-объект-в-файл-и-обратно)
- [Q9. (!) Что такое `writeReplace` и `readResolve`?](#q9--что-такое-writereplace-и-readresolve)

**Кастомная сериализация: `writeObject`/`readObject`**
- [Q10. (!) Как использовать custom `writeObject`/`readObject`?](#q10--как-использовать-custom-writeobjectreadobject)
- [Q11. Как правильно валидировать данные в `readObject`?](#q11-как-правильно-валидировать-данные-в-readobject)
- [Q12. Как сериализовать `enum` в `Java`?](#q12-как-сериализовать-enum-в-java)

**Serialization Proxy Pattern**
- [Q13. (!) Что такое `Serialization Proxy Pattern` и зачем он нужен?](#q13--что-такое-serialization-proxy-pattern-и-зачем-он-нужен)
- [Q14. Какие плюсы и минусы у `Serialization Proxy Pattern`?](#q14-какие-плюсы-и-минусы-у-serialization-proxy-pattern)

**Безопасность десериализации**
- [Q15. (!) Какие риски безопасности у `Java Serialization`?](#q15--какие-риски-безопасности-у-java-serialization)
- [Q16. (!) Что такое gadget chain и как работают атаки десериализации?](#q16--что-такое-gadget-chain-и-как-работают-атаки-десериализации)
- [Q17. (!) Что такое `ObjectInputFilter` и как его настроить?](#q17--что-такое-objectinputfilter-и-как-его-настроить)
- [Q18. Как защитить приложение от атак десериализации?](#q18-как-защитить-приложение-от-атак-десериализации)

**Сериализация `record` и `sealed` классов**
- [Q19. (!) Как сериализуются `record` классы в `Java`?](#q19--как-сериализуются-record-классы-в-java)
- [Q20. Как работает сериализация с `sealed` классами?](#q20-как-работает-сериализация-с-sealed-классами)

**JSON-сериализация: `Jackson`, `Gson`**
- [Q21. (!) Как работает `Jackson` и его основные аннотации?](#q21--как-работает-jackson-и-его-основные-аннотации)
- [Q22. Чем `Jackson` отличается от `Gson`?](#q22-чем-jackson-отличается-от-gson)
- [Q23. Как обрабатывать полиморфизм при JSON-сериализации в `Jackson`?](#q23-как-обрабатывать-полиморфизм-при-json-сериализации-в-jackson)
- [Q24. Как настроить кастомный сериализатор/десериализатор в `Jackson`?](#q24-как-настроить-кастомный-сериализатордесериализатор-в-jackson)
- [Q25. Какие проблемы безопасности есть у JSON-десериализации?](#q25-какие-проблемы-безопасности-есть-у-json-десериализации)

**Альтернативные форматы: `Protobuf`, `Avro`, `Kryo`**
- [Q26. (!) Что такое `Protocol Buffers` и когда их использовать?](#q26--что-такое-protocol-buffers-и-когда-их-использовать)
- [Q27. Что такое `Apache Avro` и чем он отличается от `Protobuf`?](#q27-что-такое-apache-avro-и-чем-он-отличается-от-protobuf)
- [Q28. Что такое `Kryo` и когда его выбирают?](#q28-что-такое-kryo-и-когда-его-выбирают)
- [Q29. (!) Как выбрать формат сериализации для проекта?](#q29--как-выбрать-формат-сериализации-для-проекта)

**Сериализация в микросервисах**
- [Q30. (!) Почему в микросервисах обычно избегают `Java Serialization`?](#q30--почему-в-микросервисах-обычно-избегают-java-serialization)
- [Q31. Как организовать версионирование схем в микросервисной архитектуре?](#q31-как-организовать-версионирование-схем-в-микросервисной-архитектуре)
- [Q32. Как сериализация связана с паттернами обмена сообщениями?](#q32-как-сериализация-связана-с-паттернами-обмена-сообщениями)

**Безопасность и продвинутые механизмы**
- [Q33. (!) Десериализация как вектор атаки — OWASP и реальные эксплойты](#q33--десериализация-как-вектор-атаки--owasp-и-реальные-эксплойты)
- [Q34. (!) Как `readResolve()` обеспечивает Singleton при десериализации?](#q34--как-readresolve-обеспечивает-singleton-при-десериализации)
- [Q35. Что такое `serialPersistentFields` и когда его использовать?](#q35-что-такое-serialpersistentfields-и-когда-его-использовать)
- [Q36. Как сериализация работает с наследованием и `abstract class`?](#q36-как-сериализация-работает-с-наследованием-и-abstract-class)

**Сериализация в Spring и альтернативные фреймворки**
- [Q37. (!) Как Spring обрабатывает сериализацию через `HttpMessageConverter`?](#q37--как-spring-обрабатывает-сериализацию-через-httpmessageconverter)
- [Q38. (!) Jackson vs Gson — углублённое сравнение для Spring-проектов](#q38--jackson-vs-gson--углублённое-сравнение-для-spring-проектов)
- [Q39. FST — быстрый аналог Java Serialization](#q39-fst--быстрый-аналог-java-serialization)
- [Q40. Как JVM восстанавливает `record` при десериализации?](#q40-как-jvm-восстанавливает-record-при-десериализации)

---

## Q1. (!) Что такое сериализация и зачем она нужна?

```text
Сервис записал локальный снимок настроек и завершился. После перезапуска доступен только файл.
Что именно можно перенести между двумя запусками и что потребуется для восстановления?
```

```mermaid
flowchart LR
    A["Первый запуск"] --> S["Локальный файл"]
    S --> B["Новый запуск"]
```

**Сериализация** – это преобразование объекта в поток байтов (или в другой формат), чтобы его можно было сохранить на диск, передать по сети или положить в кэш. Обратный процесс восстановления объекта из потока называется **десериализацией**. В `Java` стандартный механизм – классы `ObjectOutputStream` и `ObjectInputStream`, работающие с бинарным форматом, описанным в Java Object Serialization Specification.

```mermaid
graph LR
    A[Java Object] -->|ObjectOutputStream| B[Byte Stream]
    B -->|Файл / Сеть / Кэш| C[Хранилище]
    C -->|ObjectInputStream| D[Java Object]
    style A fill:#e1f5fe
    style D fill:#e1f5fe
    style B fill:#fff3e0
    style C fill:#f3e5f5
```

Смысл прост: объект живёт в heap конкретной JVM, а байты можно положить куда угодно и восстановить позже. **Зачем это нужно:**
- **Персистентность** — сохранение состояния приложения (сессии, чекпоинты)
- **RMI** — удалённый вызов методов между JVM
- **Кэширование** — сохранение объектов в распределённых кэшах (`Redis`, `Hazelcast`)
- **Очереди сообщений** — передача объектов через [Kafka](../../messaging/kafka-interview.md), `RabbitMQ`

**Ключевой нюанс:** бинарная Java-сериализация привязана к платформе и к версии класса — её читают JVM с совместимым описанием класса. Поэтому для межсистемного обмена и современных сервисов чаще берут `JSON`, `XML` или `Protocol Buffers`: они кроссязычны, читаемы (кроме Protobuf) и не запускают Java `readObject`, хотя их парсеры и полиморфные настройки тоже требуют защиты.

## Q2. (!) Что такое маркерный интерфейс `Serializable`?

```text
JDK 21. Обычный класс Order реализует Serializable и использует стандартную
форму полей. Хуков сериализации, подмены объекта и serialPersistentFields нет.
Поле Object metadata входит в эту форму. Остальные значения в графе сериализуемы.
Сравните metadata = "draft" и metadata = new Object() при записи Order.
У каждой попытки свой стандартный ObjectOutputStream.
```

`Serializable` — маркерный интерфейс из `java.io` без единого метода: он только помечает класс как разрешённый к сериализации. Без него `ObjectOutputStream.writeObject()` бросит `NotSerializableException`. То есть интерфейс работает как «флаг разрешения», а не как контракт с методами.

**Что следует из этого правила:**
- Все подклассы сериализуемого класса автоматически тоже сериализуемы — флаг наследуется.
- При обходе графа важны фактические значения сохраняемых ссылок. В условии запись с `"draft"` проходит. Во второй попытке запись доходит до `metadata` и завершается `NotSerializableException`, поскольку значение имеет тип `Object`. `null` можно записать. [Java SE 21, ObjectOutputStream](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/output.html#the-objectoutputstream-class)
- Несериализуемое поле либо помечают `transient` (его пропустят), затем при необходимости восстанавливают вручную в `readObject` / `readResolve`.

```java
import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String name;
    private final int age;
    private transient int cacheHits;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
// Без Serializable при writeObject(obj) — NotSerializableException
```

**Частый вопрос на собеседовании:** *«Почему `Serializable` — маркерный, без методов?»* Потому что стандартный механизм читает поля через рефлексию — ему не нужно, чтобы класс реализовывал какой-либо метод. Когда же нужен контроль над форматом, его добавляют точечно: приватными методами `writeObject`/`readObject` либо интерфейсом `Externalizable`.

## Q3. (!) Что такое `serialVersionUID` и когда его задавать?

```text
JDK 21. Два запуска обычного Serializable-класса с одинаковым полным именем.
У писателя serialVersionUID = 1L, у читателя = 2L. Поля совпадают.
Что произойдёт при чтении и как управлять совместимостью между выпусками?
```

`serialVersionUID` – это `long`-идентификатор версии сериализуемого класса, который записывается в поток. При десериализации JVM сверяет UID из потока с UID класса в текущей `JVM`; если они не совпадают – бросается `InvalidClassException`. UID служит идентификатором совместимости обычного класса. У `enum` и `record` отдельные правила (Q12 и Q40).

**В чём подвох автоматического UID.** Если не задать `serialVersionUID` явно, `JVM` вычислит его сама – по алгоритму, учитывающему имя класса, модификаторы, интерфейсы и выбранные объявления полей, конструкторов и методов. Тогда изменения элементов, участвующих в вычислении UID, могут менять его; приватные методы в вычислении не участвуют, и ранее сохранённые данные внезапно перестают читаться. Явный UID отвязывает совместимость от случайных правок и оставляет её под вашим контролем.

```java
// Рекомендация: всегда задавать явно
private static final long serialVersionUID = 1L;
```

**Стратегия управления:**

| Изменение | Действие с `serialVersionUID` |
|-----------|-------------------------------|
| Добавление поля с default-значением | Оставить тем же |
| Добавление `transient` поля | Оставить тем же |
| Удаление поля | Осторожно — можно оставить, но данные потеряются |
| Смена типа примитивного поля | Нужна миграция, если требуется прочитать старый поток |
| Переименование поля | Старое значение не сопоставится с новым именем без явной миграции |

Для обычных сериализуемых классов с долговечным форматом задавайте UID явно. Если первая версия уже записывала данные без явного UID, перед введением поля получите значение UID из старого класса через `ObjectStreamClass.lookup(OldClass.class).getSerialVersionUID()`. Затем отдельно проверьте совместимость формы.

## Q4. Какие поля не сериализуются (`transient`, `static`)?

```text
JDK 21. Все три поля объявлены в одном обычном классе Settings,
который реализует Serializable: int value = 7, transient int cache = 9
и static int count = 4. После записи и перед чтением в той же JVM
Settings.count меняют на 12. Используется тот же класс со стандартным
набором полей, без serialPersistentFields и собственных хуков.
Какие значения увидит читатель?
```

При сериализации обычного класса по умолчанию из формы исключаются два вида полей.
- **`transient`** — явно исключаются из сериализации. После десериализации получают значение по умолчанию: `null` для ссылок, `0` для чисел, `false` для `boolean`.
- **`static`** — не сериализуются потому, что принадлежат классу, а не экземпляру; в поток пишется состояние конкретного объекта, а не класса.

**Типичные кандидаты на `transient`** — то, что нельзя или незачем сохранять:
- Логгеры (`Logger`) — пересоздаются после загрузки
- Кэши и вычисляемые поля — легко пересчитать из основных данных
- Ресурсы (`Connection`, `Socket`, `InputStream`) — привязаны к текущему процессу, переносить бессмысленно
- Пароли и чувствительные данные — чтобы не утекли в файл/сеть

```java
public class CachedResult implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String data;
    private transient volatile Object cache;       // не сериализуется → null
    private transient Logger log;                   // не сериализуется → null
    private static int instanceCount;               // не сериализуется (static)

    // восстанавливаем transient-поля после десериализации
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        ois.defaultReadObject();
        this.cache = compute(data);
        this.log = LoggerFactory.getLogger(CachedResult.class);
    }
}
```

В сценарии `value` восстанавливается как `7`. Поле `cache` у прочитанного объекта равно `0`: оно отсутствует в потоке, а инициализатор поля сериализуемого `Settings` при чтении пропускается. Поле класса `count` остаётся равным `12`. Если бы `cache` был объявлен в первом несериализуемом предке, его мог бы инициализировать конструктор этого предка (Q7). Явная запись в пользовательском хуке меняет состав потока. `transient` в Java Serialization сам по себе не задаёт универсальное правило для JSON-библиотек. [Java SE 21, стандартная форма полей](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/serial-arch.html#defining-serializable-fields-for-a-class) · [Java SE 21, чтение объектов](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/input.html#the-objectinputstream-class)

## Q5. Что происходит с совместимостью при изменении класса между версиями?

```text
JDK 21. Сохранён объект v1: int count = 7. У того же класса v2 в двух
независимых экспериментах либо добавили int retries = 3, либо заменили
int count на long count. Во всех версиях задан serialVersionUID = 1L.
Все версии используют стандартную форму обычного класса Serializable,
без хуков сериализации и десериализации и без serialPersistentFields.
Что произойдёт при чтении v1 каждой версией v2?
```

```mermaid
flowchart LR
    V["Поток v1 · int count"] --> A["Читатель v2 · добавлен int retries"]
    V --> B["Читатель v2 · long count"]
```

Совпадение `serialVersionUID` само по себе не гарантирует чтение: важна совместимость сериализуемой формы и логики класса. Для несовместимых изменений нужна миграция данных или новый формат; смена UID лишь отклонит старый поток.

**Совместимые изменения** (старые данные читаются при том же UID):
- Добавление нового поля — при чтении старых данных оно получит значение по умолчанию
- Добавление `writeObject`/`readObject` при сохранении прежней обязательной формы и согласованной обработке дополнительных данных
- Изменение модификатора доступа поля
- Снятие `transient` с обычного поля эквивалентно добавлению поля. Установка `transient` эквивалентна его удалению из формы.

**Изменения, требующие отдельной проверки или миграции:**
- Удаление поля (старое значение больше не попадает в объект, хотя чтение может пройти)
- Перемещение класса по иерархии наследования
- Смена типа примитивного поля (например, `int` → `long`)
- Замена `Serializable` на `Externalizable` и наоборот

```mermaid
graph TD
    A[Класс v1<br/>serialVersionUID = 1L] -->|Добавление поля| B[Класс v2<br/>serialVersionUID = 1L<br/>✅ совместимо]
    A -->|Смена типа поля| C[Класс v2<br/>serialVersionUID = 1L<br/>long count]
    B -->|Десериализация v1 данных| D[Новое поле = default]
    C -->|Десериализация v1 данных| E[InvalidClassException]
    style B fill:#c8e6c9
    style C fill:#ffcdd2
```

Для долгоживущих форматов рекомендуется переходить на форматы с явным версионированием схем (`Protobuf`, `Avro`), где эволюция модели управляется через схемы, а не через поведение `JVM`.

При чтении стандартной формы в первом эксперименте `count` восстанавливается со значением `7`. Поля `retries` в потоке v1 нет, поэтому оно получает значение по умолчанию для `int`, то есть `0`. Инициализатор `= 3` сериализуемого класса при чтении не выполняется. Во втором эксперименте поток содержит `int count`, а класс читателя объявляет `long count`. Стандартная десериализация не преобразует тип существующего примитивного поля и выбрасывает `InvalidClassException` при совпадающем UID. Повышение UID позволяет намеренно отклонить старые данные. Для их чтения нужен совместимый формат или миграция. [Правила эволюции Java SE 21](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/version.html#type-changes-affecting-serialization)

## Q6. (!) Что такое `Externalizable` и чем отличается от `Serializable`?

```text
JDK 21. Конкретный Externalizable-класс записывает имя через writeUTF
и ID через writeInt. У класса есть только конструктор Entry(String, int).
Что нужно для чтения и от чего зависит совместимость формата?
```

`Externalizable` – это `Serializable` с полным ручным контролем: вы расширяете его и реализуете `writeExternal(ObjectOutput out)` / `readExternal(ObjectInput in)`, где сами решаете, какие поля и в каком порядке писать и читать. Класс контролирует содержимое своего блока данных. Поток сохраняет служебную информацию, включая дескриптор класса. Порядок, типы и совместимость данных поддерживает автор класса. Выигрыш размера и скорости проверяют на своей нагрузке.

| Характеристика | `Serializable` | `Externalizable` |
|----------------|----------------|-------------------|
| Контроль | Автоматический (рефлексия) | Полный (ручной) |
| No-arg конструктор | Нужен доступный у первого несериализуемого предка обычного класса | **Обязателен** (public) у конкретного класса |
| Производительность и размер | Зависят от структуры графа | Зависят от собственного формата и реализации |
| `transient` | Учитывается | Игнорируется (управление вручную) |
| Сложность | Низкая | Высокая |

```java
public class CompactDto implements Externalizable {
    private String name;
    private int id;

    public CompactDto() {}  // обязателен для десериализации

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(name);
        out.writeInt(id);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException {
        name = in.readUTF();
        id = in.readInt();
    }
}
```

Из-за ручного поддержания совместимости `Externalizable` используют реже. В современных проектах для оптимизации размера и скорости обычно выбирают `Protobuf` или `Kryo`, а не `Externalizable`.

Запись сценария возможна, но при чтении без публичного конструктора без аргументов возникнет `InvalidClassException`. В примере `readExternal` читает поля в том же порядке и теми же типами, что `writeExternal`. [Java SE 21, Externalizable](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/Externalizable.html)

## Q7. Как сериализуется наследование (родитель не `Serializable`)?

```text
JDK 21. User extends Base implements Serializable. Base не реализует
Serializable. У него есть поле int baseCode и доступный конструктор
protected Base(), который задаёт baseCode = 1.
User объявляет нестатическое поле int userCode без transient.
Перед записью baseCode = 9, userCode = 7. Писатель и читатель используют
те же версии классов и стандартный набор полей, без serialPersistentFields
и собственных хуков. Какие значения увидит читатель?
```

```mermaid
flowchart TB
    A["Base · baseCode"] -->|суперкласс| B["User · userCode"]
```

Стандартная форма `User` сохраняет его обычные поля. `Base` не участвует в этой форме. При чтении нужен конструктор без аргументов первого несериализуемого предка, доступный сериализуемому потомку. Например, `protected Base()` подходит, а `private Base()` у отдельного класса `Base` приводит к `InvalidClassException` при чтении, даже если объект удалось создать и записать через другой конструктор. [Java SE 21, Serializable](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/Serializable.html)

```mermaid
graph TB
    A[Object] -->|no-arg конструктор| B[Parent<br/>❌ не Serializable<br/>поля НЕ сохраняются]
    B -->|extends| C[Child implements Serializable<br/>✅ поля сохраняются]
    style B fill:#ffcdd2
    style C fill:#c8e6c9
```

В цепочке обычных `Serializable`-классов стандартная форма охватывает сохраняемые поля каждого сериализуемого уровня. Конструкторы этих уровней пропускаются. Вызывается доступный конструктор без аргументов первого несериализуемого предка, который выполняет обычную цепочку вызовов своих предков. В сценарии получится `baseCode = 1` и `userCode = 7`. Если бы `User` объявлял `transient int userCode` при тех же остальных условиях, поле получило бы `0`.

```java
class Animal {
    String species;
    protected Animal() { this.species = "unknown"; }
}

class Dog extends Animal implements Serializable {
    private static final long serialVersionUID = 1L;
    String name;
    // species НЕ сохранится при сериализации
    // после десериализации species = "unknown" (из конструктора Animal)
}
```

## Q8. Как сериализовать объект в файл и обратно?

```text
JDK 21. Программа сохраняет два DTO в один локальный файл и читает их
после перезапуска. Файл принадлежит приложению, классы доступны.
Как организовать запись, чтение и обработку ошибок?
```

Для записи откройте `FileOutputStream` и оберните его в `ObjectOutputStream`. Для чтения используйте `FileInputStream` и `ObjectInputStream`. Объявите файловый поток отдельным ресурсом в каждой ветви. Если конструктор обёртки завершится ошибкой, например при чтении заголовка из пустого файла, `try-with-resources` закроет уже открытый файловый поток. Для защиты от сбоя питания нужны отдельные меры долговечной записи. [JLS 21, порядок закрытия ресурсов](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.20.3)

```java
// Запись
try (var fos = new FileOutputStream("data.ser");
     var oos = new ObjectOutputStream(fos)) {
    oos.writeObject(firstUser);
    oos.writeObject(secondUser);
}

// Чтение файла, созданного и контролируемого этим приложением
try (var fis = new FileInputStream("data.ser");
     var ois = new ObjectInputStream(fis)) {
    User first = (User) ois.readObject();
    User second = (User) ois.readObject();
}
```

**Подводные камни:**
- `readObject()` возвращает `Object` — нужно приведение типа
- Обрабатывать `IOException` и `ClassNotFoundException` (класс может отсутствовать на стороне чтения)
- При записи нескольких объектов читать их строго в том же порядке — поток последовательный
- Большие графы объектов могут потребовать заметный объём памяти — весь граф материализуется целиком

Приведение результата определяет тип для вызывающего кода после чтения. Границу доверия проверяют до открытия объектного потока. Для архивов с известным типом см. ограничение графа в Q17.

## Q9. (!) Что такое `writeReplace` и `readResolve`?

```text
JDK 21. Первый тип должен записывать компактное представление вместо себя.
Для второго типа вызывающий код должен получить существующий экземпляр
после чтения. На каких этапах потока выполняются эти подстановки?
```

```mermaid
sequenceDiagram
    participant App
    participant Output as ObjectOutputStream
    participant Input as ObjectInputStream
    App->>Output: записать объект
    Output-->>Input: поток
    Input-->>App: результат чтения
```

Это парные хук-методы, которые позволяют подменить объект на границах сериализации — один на входе в поток, другой на выходе.

- **`writeReplace()`** вызывается **перед** записью: то, что он вернёт, сериализуется вместо исходного объекта. Так подменяют объект на прокси или компактный маркер.
- `readResolve()` вызывается **после** восстановления: его результат заменяет только что десериализованный объект. Классический случай – **синглтоны**: обычный объект сначала восстанавливается, затем `readResolve()` может вернуть экземпляр, который уже существует в текущем загрузчике классов.

```mermaid
sequenceDiagram
    participant App
    participant OOS as ObjectOutputStream
    participant Stream as Byte Stream
    participant OIS as ObjectInputStream

    App->>OOS: writeObject(obj)
    OOS->>OOS: obj.writeReplace() → proxy
    OOS->>Stream: serialize(proxy)
    Stream->>OIS: readObject()
    OIS->>OIS: deserialize → proxy
    OIS->>OIS: proxy.readResolve() → obj
    OIS->>App: return obj
```

```java
public class Singleton implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final Singleton INSTANCE = new Singleton();

    private Singleton() {}

    // при десериализации вернуть единственный экземпляр
    private Object readResolve() {
        return INSTANCE;
    }
}
```

Без `readResolve` десериализация синглтона создаст **второй экземпляр**, нарушив контракт единственности. Это одна из причин, почему `enum`-синглтоны считаются более надёжным подходом (см. [паттерны проектирования](../../design-patterns/design-patterns-interview.md)).

Подмена влияет на результат и последующие ссылки потока на этот объект. Ссылка, уже установленная при восстановлении цикла, может сохранить первоначальный объект. [Java SE 21, readResolve](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/input.html#the-readresolve-method)

## Q10. (!) Как использовать custom `writeObject`/`readObject`?

```text
JDK 21. Формат DTO должен сохранять обычные поля и дополнительно int revision,
который хранится в transient-поле и не входит в список сериализуемых полей.
Как согласовать хуки, стандартные поля и дополнительные данные в потоке?
```

`writeObject` и `readObject` вызываются для обычного `Serializable`-класса, если объявлены с нужной сигнатурой. Класс управляет своим блоком данных. Для стандартной части в этом примере используются `defaultWriteObject` и `defaultReadObject`. Собственные значения читаются теми же операциями и в том же порядке, что при записи.

```java
import java.io.*;

final class VersionedDto implements Serializable {
    @Serial private static final long serialVersionUID = 1L;
    private String name;
    private transient int revision;

    VersionedDto(String name, int revision) {
        this.name = name;
        this.revision = revision;
    }

    @Serial
    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeInt(revision);
    }

    @Serial
    private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        int storedRevision = in.readInt();
        if (name == null || storedRevision < 0) {
            throw new InvalidObjectException("Invalid DTO");
        }
        revision = storedRevision;
    }
}
```

В этом формате обязательные поля записываются первыми, перед дополнительным значением. Если новый формат должен начинаться с числа, отдельно задайте запись и чтение всего контракта, например через `Externalizable`. Если вместо неё объявлен собственный контракт полей, можно использовать `putFields`/`readFields` (Q35). Ввод дополнительных данных в уже существующий формат требует отдельного правила чтения старых записей. `@Serial` доступна с Java 14 и помогает инструментам проверить объявление. [Java SE 21, хуки потока](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/output.html#the-writeobject-method)

## Q11. Как правильно валидировать данные в `readObject`?

```text
JDK 21. У обычного Serializable-класса Period две изменяемые java.util.Date.
Конструктор запрещает null и start > end. После чтения из старого локального
архива объект должен сохранить и порядок дат, и владение своими копиями.
```

Проверки конструктора обычного `Serializable`-класса нужно выполнить и на пути чтения. Для мутабельных данных сначала сделайте копии, проверьте именно их и только затем присвойте полям. `readFields` даёт доступ к восстановленным значениям без их назначения полям класса.

```java
import java.io.*;
import java.util.Date;

final class Period implements Serializable {
    @Serial private static final long serialVersionUID = 1L;
    private Date start;
    private Date end;

    Period(Date start, Date end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("Missing bounds");
        }
        assignCopies(start, end);
    }

    private void assignCopies(Date first, Date last) {
        Date startCopy = new Date(first.getTime());
        Date endCopy = new Date(last.getTime());
        if (startCopy.after(endCopy)) {
            throw new IllegalArgumentException("start > end");
        }
        start = startCopy;
        end = endCopy;
    }

    @Serial
    private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = in.readFields();
        if (!(fields.get("start", null) instanceof Date first)
                || !(fields.get("end", null) instanceof Date last)) {
            throw new InvalidObjectException("Missing or invalid bounds");
        }
        try {
            assignCopies(first, last);
        } catch (IllegalArgumentException ex) {
            InvalidObjectException invalid = new InvalidObjectException(ex.getMessage());
            invalid.initCause(ex);
            throw invalid;
        }
    }
}
```

Пример рассчитан на доверенный архив с обычными значениями `java.util.Date`. Не вызывайте переопределяемые методы самого восстанавливаемого объекта. Для `final`-полей удобно восстанавливать объект через конструктор с прокси из Q13. Проверка состояния объекта дополняет ограничения источника и фильтра из Q17–Q18. [Java SE 21, восстановление и валидация](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/input.html)

## Q12. Как сериализовать `enum` в `Java`?

```text
JDK 21. В архив записали Status.ACTIVE, у которой был код 1.
В новом запуске имя ACTIVE сохранено, а код в объявлении изменён на 2.
Что вернёт чтение и что изменится, если переименовать константу?
```

Никак специально – `enum` сериализуется **по имени константы**, а значения полей константы берутся из класса у читателя. В поток уходит только строка-имя, а при чтении JVM вызывает `Enum.valueOf(класс, имя)` и возвращает ту же самую константу из класса. Поэтому идентичность сохраняется автоматически: `Status.ACTIVE` после round-trip остаётся тем же объектом.

```java
public enum Status { ACTIVE, INACTIVE }
// сериализуется как "ACTIVE" или "INACTIVE"
```

**Что отсюда следует:**
- Дополнительные поля константы **не записываются** — восстановится только то значение поля, что прописано в классе на стороне чтения
- Кастомная сериализация запрещена — `writeObject`/`readObject` у `enum` игнорируются
- Идентичность экземпляров гарантирована — в отличие от обычных классов, дубликата константы не возникнет
- Именно из-за этой гарантии `enum` — **лучший способ реализации синглтона** в `Java` (Effective Java, Item 3): защита от дублирования встроена в язык, `readResolve` писать не нужно

В сценарии вернётся `Status.ACTIVE` с кодом `2`. Если эквивалентного имени в новой версии нет, чтение завершится `InvalidObjectException`. `serialVersionUID` у `enum` фиксирован на `0L`, пользовательские хуки подмены игнорируются. [Java SE 21, enum в потоке](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/serial-arch.html#serialization-of-enum-constants)

## Q13. (!) Что такое `Serialization Proxy Pattern` и зачем он нужен?

```text
JDK 21. У final Serializable-класса Period два final-поля. При чтении нужно
вызвать его обычный конструктор и принимать только формат из двух чисел.
Как организовать запись и восстановление?
```

```mermaid
flowchart LR
    A["Period · два final-поля"] --> F["Доверенный архив"]
    F --> B["Чтение Period"]
```

`Serialization Proxy Pattern` (Effective Java, Item 90) сериализует не сам объект, а маленький **приватный вложенный класс-прокси** с минимумом данных для восстановления. Идея: не пускать байты потока напрямую в объект, а заставить их пройти через обычный конструктор. Конструктор проверяет инварианты и присваивает `final`-поля. Прокси ограничивает путь восстановления этого типа. Доверие к источнику и ограничения всего графа проверяются отдельно.

**Как устроено (4 шага в коде ниже):** `writeReplace()` отдаёт в поток прокси вместо объекта → `readObject()` основного класса запрещает прямую десериализацию → прокси хранит сырые данные → `readResolve()` прокси вызывает настоящий конструктор, где срабатывают валидация и defensive copy.

```java
import java.io.*;
import java.util.Date;

public final class Period implements Serializable {
    @java.io.Serial
    private static final long serialVersionUID = 1L;
    private final Date start;
    private final Date end;

    public Period(Date start, Date end) {
        this.start = new Date(start.getTime());
        this.end = new Date(end.getTime());
        if (this.start.after(this.end)) {
            throw new IllegalArgumentException("start > end");
        }
    }

    // 1. Подменяем объект на прокси перед сериализацией
    private Object writeReplace() {
        return new SerializationProxy(this);
    }

    // 2. Запрещаем прямую десериализацию основного класса
    private void readObject(ObjectInputStream stream)
            throws InvalidObjectException {
        throw new InvalidObjectException("Proxy required");
    }

    // 3. Приватный прокси с данными
    private static class SerializationProxy implements Serializable {
        private static final long serialVersionUID = 1L;
        private final long startMillis;
        private final long endMillis;

        SerializationProxy(Period p) {
            startMillis = p.start.getTime();
            endMillis = p.end.getTime();
        }

        // 4. Восстановление через обычный конструктор
        private Object readResolve() {
            return new Period(new Date(startMillis), new Date(endMillis));
        }
    }
}
```

```mermaid
sequenceDiagram
    participant Obj as Period
    participant Proxy as SerializationProxy
    participant Stream as Byte Stream

    Note over Obj: writeReplace()
    Obj->>Proxy: создать прокси с данными
    Proxy->>Stream: сериализация прокси

    Note over Stream: десериализация
    Stream->>Proxy: восстановить прокси
    Note over Proxy: readResolve()
    Proxy->>Obj: new Period(даты из миллисекунд)
    Note over Obj: Валидация в конструкторе!
```

## Q14. Какие плюсы и минусы у `Serialization Proxy Pattern`?

```text
JDK 21. Для immutable Period рассматривают serialization proxy. У первого
варианта модели класс final и содержит две даты. У второго экземпляр должен
сохранить цикл, который проходит через ссылку на него самого.
```

**Плюсы:**
- Объект восстанавливается через **обычный конструктор** — значит, проверяются все инварианты, бесплатно и без дублирования логики
- Работает с `final`-полями — конструктор присваивает их штатно, чего не умеет кастомный `readObject`
- Прямое восстановление основного класса отклоняется, а путь через прокси повторно проверяет инварианты
- Не зависит от внутренней структуры класса — поля можно менять, не ломая формат

**Минусы:**
- Простой прокси для базового класса восстанавливает только этот тип. Открытая иерархия требует отдельного контракта для подтипов.
- Дополнительный объект и вызов конструктора дают накладные расходы, величина зависит от нагрузки
- Прямой перенос циклического графа через такую подмену ненадёжен. Ссылку на исходный объект могут восстанавливать до завершения подмены. Для циклов нужен отдельный формат, например ссылки по ID с последующей сборкой графа.

**На собеседовании** упоминание этого паттерна — сильный сигнал: кандидат читал *Effective Java* и понимает компромиссы стандартной сериализации, а не просто помнит `implements Serializable`.

## Q15. (!) Какие риски безопасности у `Java Serialization`?

```text
Сервис Java 21 принимает файлы от пользователей. После readObject()
он проверяет тип результата и инварианты. Какие риски остаются до проверки
и какие защитные меры меняют границу доверия?
```

`ObjectInputStream.readObject()` начинает восстанавливать граф до того, как вызывающий код получает результат. Уже при чтении могут выполняться код классов и хуки восстановления. Проверка типа готового объекта полезна для контракта приложения, но к этому моменту она уже не может предотвратить работу, выполненную при чтении.

- **Выполнение нежелательного кода.** Состав графа и классы среды влияют на то, что будет вызвано при восстановлении.
- **Исчерпание ресурсов.** Вход может потребовать слишком много памяти или времени ещё до возвращения результата.
- **Нарушение инвариантов.** Обычный `Serializable`-объект восстанавливается в обход собственного конструктора. При необходимости проверку выполняют в хуке чтения, как в Q11.

Для публичной загрузки используйте формат с явно заданной моделью и бюджетами разбора. Для доверенного локального архива ограничьте классы и параметры графа, а после чтения проверьте данные на уровне приложения. [Java SE 21, сериализация и безопасность](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/ObjectInputStream.html)

## Q16. (!) Что такое gadget chain и как работают атаки десериализации?

```text
При ревью сервиса выяснилось, что проверка типа результата выполняется
после ObjectInputStream.readObject(). Объясните, почему этот момент
проверки важен для безопасности и что проверять в самом сервисе.
```

```mermaid
sequenceDiagram
    participant Client as Вход сервиса
    participant Reader as Читатель
    participant App as Прикладной код
    Client->>Reader: входные данные
    Reader-->>App: результат
    App->>App: проверка типа
```

**Gadget chain** называют последовательность вызовов уже присутствующего кода, которая может выполниться как побочный эффект восстановления графа. С точки зрения диагностики важны две границы. Недоверенные байты попадают в универсальный механизм восстановления, а проверка возвращённого типа выполняется только после его работы. Приведение к ожидаемому DTO прикладной контракт уточняет, но работу, выполненную внутри `readObject()`, не отменяет.

На ревью проследите путь от каждого входа до вызова десериализатора. Закройте путь недоверенного ввода к Java Serialization, обновляйте зависимости и задавайте отдельную политику фильтрации для неизбежных доверенных архивов. Проверьте тестами, что допустимый файл читается, а неподдерживаемый тип отклоняется без перехода к прикладной обработке. Для отрицательного теста достаточно экземпляра безвредного класса вне списка. [Oracle, фильтрация при десериализации](https://docs.oracle.com/en/java/javase/21/core/serialization-filtering1.html)

## Q17. (!) Что такое `ObjectInputFilter` и как его настроить?

```text
JDK 21. Один внутренний архив содержит только Snapshot с двумя int.
Для чтения нужен собственный список классов, лимиты глубины, ссылок,
массивов и объёма. JVM-wide фильтр в приложении тоже может быть задан.
```

`ObjectInputFilter` проверяет типы, длину массивов и метрики графа во время чтения. Публичный API `java.io` доступен с Java 9, механизм фильтрации был перенесён в Oracle JDK 8u121 с другим API. Начиная с Java 17 JVM-wide фабрика может выбирать или объединять фильтры для конкретного потока. Наличие глобального фильтра само по себе не означает, что он автоматически объединяется с локальным. Поведение задаёт фабрика. [Java SE 21, ObjectInputFilter](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/ObjectInputFilter.html) · [JDK 8u121](https://www.oracle.com/java/technologies/javase/8u121-relnotes.html)

Пример показывает композицию фильтров для доверенного снимка `archive.Snapshot` с двумя `int`. `readTrusted` получает путь к локальному файлу, чей размер уже ограничен внешним этапом приёма. Метод показывает политику графа и отдельно открывает файловый поток, чтобы закрыть его и при ошибке чтения заголовка.

При встроенной фабрике установка фильтра потока заменяет исходный глобальный фильтр. Поэтому пример явно объединяет оба правила. Отклонение любым из них отклоняет проверку. Если приложение устанавливает свою фабрику, проверьте, какой фильтр она возвращает при создании потока и при установке локальной политики.

```java
package archive;

import java.io.*;
import java.nio.file.*;

record Snapshot(int total, int revision) implements Serializable {}

final class ArchiveReader {
    private static final String POLICY =
            "maxdepth=5;maxrefs=20;maxarray=16;maxbytes=4096;archive.Snapshot;!*";

    static Snapshot readTrusted(Path path) throws IOException, ClassNotFoundException {
        ObjectInputFilter local = ObjectInputFilter.Config.createFilter(POLICY);
        ObjectInputFilter global = ObjectInputFilter.Config.getSerialFilter();
        ObjectInputFilter effective =
                global == null ? local : ObjectInputFilter.merge(global, local);

        try (var file = Files.newInputStream(path);
             var in = new ObjectInputStream(file)) {
            in.setObjectInputFilter(effective);
            if (in.readObject() instanceof Snapshot snapshot) {
                return snapshot;
            }
            throw new InvalidObjectException("Expected Snapshot");
        }
    }
}
```

| Параметр | Что проверяет |
|----------|---------------|
| `maxdepth` | Глубину текущего участка графа |
| `maxrefs` | Число ссылок, обработанных потоком |
| `maxbytes` | Число прочитанных байтов на момент вызова фильтра |
| `maxarray` | Длину отдельного массива |

Для паттерна важен завершающий `!*`. Он отклоняет классы, которые правила до него не разрешили. Проверки массива опираются на его тип элемента и длину. Сам фильтр не получает отдельного вызова для каждого примитива или обычной строки из потока, а `serialClass()` может быть `null` при проверке ссылки. Поэтому жёсткий предел входа задают также снаружи потока. При нарушении условия фильтра чтение завершается `InvalidClassException`. Глобальный паттерн можно задать свойством `jdk.serialFilter`, а контекстную фабрику нужно установить до создания первого `ObjectInputStream`. Для проверки политики запишите в два отдельных локальных файла `Snapshot(8, 1)` и безвредный сериализуемый `OtherSnapshot(8)`. Без дополнительных глобальных запретов первый файл читается, а второй фильтр отклоняет. [Java SE 21, Config](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/ObjectInputFilter.Config.html)

## Q18. Как защитить приложение от атак десериализации?

```text
Сервис на Java 21 принимает пользовательские загрузки и читает старый
локальный архив. Формат загрузок можно изменить, формат архива пока задан.
Какие меры нужны на каждом из двух путей чтения?
```

```mermaid
flowchart LR
    U["Пользовательская загрузка"] --> A["Публичный обработчик"]
    F["Локальный архив"] --> B["Внутренний читатель"]
```

Для **пользовательской загрузки** выбирайте формат с явной схемой или фиксированными DTO. До разбора ограничьте объём тела, настройте допустимую вложенность и размеры элементов, затем проверьте прикладные ограничения. Типы данных задаёт API приложения.

Для **локального legacy-архива** проверяйте происхождение и целостность до создания объектного потока. Сузьте разрешённые классы и лимиты графа до контракта архива. Проверьте инварианты восстановленного DTO. Прокси из Q13 защищает форму конкретного типа. Обновления JDK и зависимостей, изоляция читателя и наблюдение за отказами фильтра снижают последствия ошибок конфигурации.

Проверка политики состоит из двух независимых случаев. Пользовательская загрузка обслуживается новым декодером. Локальный читатель принимает известный снимок и отклоняет безвредный объект вне списка или данные сверх установленного бюджета. [Oracle, фильтрация Java Serialization](https://docs.oracle.com/en/java/javase/21/core/serialization-filtering1.html)

## Q19. (!) Как сериализуются `record` классы в `Java`?

```text
JDK 21. record Point(int x, int y) implements Serializable имеет компактный
конструктор с проверкой координат. Сравните его чтение с обычным
Serializable-классом и учтите объявленный приватный readObject.
```

Объявление `record` (финальная возможность с Java 16) само по себе не даёт маркер `Serializable`. Record может реализовать его напрямую, как `Point`, или через подынтерфейс, как `Circle` в Q20. При чтении сериализуемого record значения компонентов передаются каноническому конструктору.

1. Сериализуются **только компоненты** record (поля из заголовка)
2. При десериализации вызывается **канонический конструктор** — а не запись в поля рефлексией
3. Кастомные `writeObject`/`readObject` **игнорируются** — формат фиксирован компонентами
4. `writeReplace`/`readResolve` при этом работают как обычно

```java
import java.io.Serializable;

record Point(int x, int y) implements Serializable {
    Point {
        if (x < 0 || y < 0) throw new IllegalArgumentException("negative");
    }
}
```

**Преимущества record для сериализации:**
- Валидация в каноническом конструкторе выполняется и при десериализации (в отличие от обычных классов!)
- Нет проблем с `final` полями
- Аннотация `@java.io.Serial` (Java 14+) помогает проверить поддерживаемые объявления, например `serialVersionUID`. Она не включает игнорируемые хуки.

Это даёт естественное место для проверки инвариантов при чтении доверенных данных. Типы компонентов и объём входа требуют своей политики. Подробнее о компонентах, UID и циклических ссылках в Q40. [Java SE 21, serialization of records](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/serial-arch.html#serialization-of-records)

## Q20. Как работает сериализация с `sealed` классами?

```text
JDK 21. sealed interface Shape extends Serializable permits Circle, Custom.
Circle является record. Custom объявлен non-sealed. Нужно настроить
политику чтения для доверенного архива фигур с явно известными типами.
```

`sealed` (финальная возможность с Java 17) ограничивает прямых наследников. `non-sealed` ветвь допускает дальнейшее расширение. При работе с потоком к каждому типу применяются его собственные правила сериализации, в том числе правила `record` для `Circle`. Политику чтения настраивают отдельно.

```java
import java.io.Serializable;

sealed interface Shape extends Serializable permits Circle, Custom {
}

record Circle(double radius) implements Shape {}
non-sealed interface Custom extends Shape {}
```

**Что это даёт сериализации:**
- Для закрытой иерархии список конкретных типов проще собрать. В фильтр включают также нужные типы полей и элементов графа. Для `non-sealed` ветви доверенные реализации перечисляют отдельно.
- Новый прямой подтип `Shape` требует обновить его явный список `permits`. Новую реализацию `Custom` можно добавить без правки `Shape`. Разрешение читать новый тип из архива в обоих случаях задают отдельно в политике фильтра.
- Разрешённые `record`-подтипы могут проверять инварианты каноническим конструктором; сам `record` не объявляется `sealed`

**Нюанс JSON.** При чтении в абстрактный `Shape` нужно определить правило выбора реализации. Один вариант для Jackson использует логический дискриминатор и явную таблицу типов (Q23). При чтении сразу в `Circle` выбор типа уже сделан вызывающим кодом.

[JLS 21, sealed-классы](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.1.6) · [JLS 21, sealed-интерфейсы](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.1.1.4)

## Q21. (!) Как работает `Jackson` и его основные аннотации?

```text
Jackson 2.19, отдельный mapper. Старая интеграция присылает user_name,
birthDate = "1990-04-12" и лишнее поле source. DTO использует LocalDate,
проверяет обязательность имени и должен опускать null при записи.
```

`Jackson` – распространённая библиотека JSON-сериализации в Java-экосистеме; в типовой конфигурации Spring Boot она доступна через web starter. Вся работа идёт через `ObjectMapper`: он хранит конфигурацию и сопоставляет логические свойства Java с ключами JSON. Свойства могут происходить из полей, методов доступа или параметров конструктора. Поведение настраивают как аннотациями DTO, так и конфигурацией `ObjectMapper`.

```java
ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());

// Сериализация
String json = mapper.writeValueAsString(sourceUser);

// Десериализация
User user = mapper.readValue(json, User.class);
```

Ключевые аннотации:

| Аннотация | Назначение |
|-----------|-----------|
| `@JsonProperty("name")` | Задаёт имя поля в JSON |
| `@JsonIgnore` | Исключить поле |
| `@JsonIgnoreProperties` | Игнорировать неизвестные поля |
| `@JsonInclude(NON_NULL)` | Не включать null-поля |
| `@JsonCreator` | Пометить конструктор/фабричный метод для десериализации |
| `@JsonFormat` | Формат даты/числа |
| `@JsonSerialize` / `@JsonDeserialize` | Кастомные сериализаторы |
| `@JsonTypeInfo` | Полиморфная десериализация |
| `@JsonSubTypes` | Перечисление подтипов |

```java
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDto {
    @JsonProperty("user_name")
    private String name;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @JsonProperty
    private LocalDate birthDate;

    @JsonProperty
    private String middleName;

    @JsonCreator
    public UserDto(@JsonProperty("user_name") String name) {
        this.name = Objects.requireNonNull(name);
    }
}
```

Для этого примера в Jackson 2.19 добавьте `jackson-datatype-jsr310` и зарегистрируйте `new JavaTimeModule()` в отдельном mapper. `@JsonFormat` задаёт представление даты при уже доступном обработчике `LocalDate`. Настройка `NON_NULL` на типе опускает при записи все его свойства со значением `null`. Например, для входа `{"user_name":"Ada","source":"old"}` результатом будет `{"user_name":"Ada"}`. [Jackson Annotations 2.19.0, JsonInclude](https://github.com/FasterXML/jackson-annotations/blob/jackson-annotations-2.19.0/src/main/java/com/fasterxml/jackson/annotation/JsonInclude.java)

В Spring Boot 3.5 настройку автонастроенного mapper рассматривайте отдельно от простого `new ObjectMapper()`. [Jackson Java 8 modules](https://github.com/FasterXML/jackson-modules-java8) · [Spring Boot 3.5, JSON](https://docs.spring.io/spring-boot/3.5/reference/features/json.html)

## Q22. Чем `Jackson` отличается от `Gson`?

```text
Java 21. Один сервис на Boot 3.5 публикует JSON и XML из общей модели.
Отдельный клиент читает только JSON и использует List<User>.
Какие возможности библиотек важны и что нужно измерить?
```

| Характеристика | `Jackson` | `Gson` |
|----------------|-----------|--------|
| Производительность | Зависит от режима и нагрузки | Зависит от режима и нагрузки |
| Экосистема | Огромная (XML, YAML, CBOR, Avro...) | Только JSON |
| Spring Boot 3.5 | Предпочитается Jackson 2 | Нужны зависимость и выбор Gson для MVC |
| Аннотации | Богатый набор (`@JsonTypeInfo`, `@JsonView`...) | Минимальный |
| Immutable объекты | Конструкторы и аннотации | Поддержка зависит от типа и версии; доступен `TypeAdapter` |
| `record` поддержка | С 2.12 | С 2.10 на Java 16+ |
| Размер | Зависит от версии и модулей | Зависит от версии |
| Обработка дженериков | `TypeReference<List<User>>()` | `TypeToken<List<User>>()` |
| Null handling | Гибкий (`@JsonInclude`) | `serializeNulls()` |

Если коротко: `Jackson` — мощный «комбайн» для backend, `Gson` — лёгкий и простой инструмент строго под JSON.

```java
// Jackson
ObjectMapper mapper = new ObjectMapper();
List<User> users = mapper.readValue(json, new TypeReference<List<User>>() {});

// Gson
Gson gson = new Gson();
List<User> users = gson.fromJson(json, new TypeToken<List<User>>() {}.getType());
```

**Когда выбрать `Gson`:** маленький проект без Spring, нужна простая JSON-сериализация, важен размер зависимости (мобильные приложения, Android).

**Когда выбрать `Jackson`:** Spring Boot проект, нужна работа с XML/YAML, полиморфизм, streaming API, высокая производительность.

У Jackson поддержка `record` заявлена с 2.12, у Gson с 2.10 на Java 16+. Обе библиотеки умеют потоково читать JSON. Для сравнения скорости и памяти используйте свои DTO, размер входа и одинаковый режим чтения. [Jackson 2.12](https://github.com/FasterXML/jackson/wiki/Jackson-Release-2.12) · [Gson 2.10](https://github.com/google/gson/releases/tag/gson-parent-2.10)

## Q23. Как обрабатывать полиморфизм при JSON-сериализации в `Jackson`?

```text
Jackson 2.19. API принимает Shape по полю type. Допустимые значения
circle и rectangle. Другие значения следует отклонять. Клиент отправляет
{"type":"circle","radius":5}. Тип Java выбирается по контракту приложения.
```

Проблема полиморфизма в том, что JSON – это просто набор полей без типа: при чтении в `Shape` одного набора полей недостаточно, чтобы определить выбранный контрактом подтип. Для этого API используйте логические значения `circle` и `rectangle` из `@JsonTypeInfo` и `@JsonSubTypes`. Оставьте стандартный отказ при неизвестном идентификаторе и не задавайте fallback-тип. При другом контракте выбор можно сделать заранее или через собственный десериализатор.

```java
import com.fasterxml.jackson.annotation.*;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "type"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Circle.class, name = "circle"),
    @JsonSubTypes.Type(value = Rectangle.class, name = "rectangle")
})
abstract class Shape {
    public abstract double area();
}

final class Circle extends Shape {
    public double radius;
    public double area() { return Math.PI * radius * radius; }
}

final class Rectangle extends Shape {
    public double width, height;
    public double area() { return width * height; }
}
```

Результат JSON:
```json
{"type": "circle", "radius": 5.0}
{"type": "rectangle", "width": 3.0, "height": 4.0}
```

Стратегии включения типа (`JsonTypeInfo.As`):
- `PROPERTY` — отдельное поле в JSON (`"type": "circle"`)
- `WRAPPER_OBJECT` — объект обёрнут: `{"circle": {"radius": 5}}`
- `WRAPPER_ARRAY` — массив: `["circle", {"radius": 5}]`
- `EXISTING_PROPERTY` — использовать существующее поле класса

## Q24. Как настроить кастомный сериализатор/десериализатор в `Jackson`?

```text
Jackson 2.19.0. Сторонний Money изменить нельзя. Интеграция использует
свой ObjectMapper, отдельный от общего ObjectMapper приложения.
Выделенный экземпляр должен читать и писать {"amount":12.50,"currency":"EUR"}.
Штатное связывание Money использует поля value и currencyCode и не читает
вход с amount и currency. Общий mapper и остальные экземпляры должны
сохранить штатное поведение. Как настроить чтение и запись?
```

Для своего класса можно привязать обработчики через `@JsonSerialize` и `@JsonDeserialize`. Для стороннего `Money` зарегистрируйте `JsonSerializer<Money>` и `JsonDeserializer<Money>` через `SimpleModule` только на выделенном mapper до его первого использования. Mix-in позволяет назначить обработчики через аннотации без изменения самого типа. Если на типе или свойстве уже указан обработчик аннотацией, он имеет приоритет над обработчиком из модуля. [Jackson Databind 2.19.0, SimpleModule](https://javadoc.io/static/com.fasterxml.jackson.core/jackson-databind/2.19.0/com/fasterxml/jackson/databind/module/SimpleModule.html)

Локальный пример моделирует сторонний DTO с обычными свойствами record. Один и тот же объект проходит через два независимых экземпляра.

```java
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.module.SimpleModule;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

public class MoneyExample {
    public record Money(BigDecimal value, String currencyCode) {
        public Money {
            Objects.requireNonNull(value);
            Currency.getInstance(currencyCode);
        }
    }

    static final class MoneySerializer extends JsonSerializer<Money> {
        @Override
        public void serialize(Money value, JsonGenerator out,
                              SerializerProvider provider) throws IOException {
            out.writeStartObject();
            out.writeNumberField("amount", value.value());
            out.writeStringField("currency", value.currencyCode());
            out.writeEndObject();
        }
    }

    static final class MoneyDeserializer extends JsonDeserializer<Money> {
        @Override
        public Money deserialize(JsonParser in, DeserializationContext context)
                throws IOException {
            JsonNode data = in.getCodec().readTree(in);
            JsonNode amount = data.path("amount");
            JsonNode currency = data.path("currency");
            if (!amount.isNumber() || !currency.isTextual()) {
                return context.reportInputMismatch(Money.class,
                        "Expected numeric amount and currency code");
            }
            try {
                return new Money(amount.decimalValue(), currency.textValue());
            } catch (IllegalArgumentException ex) {
                return context.reportInputMismatch(Money.class,
                        "Invalid currency code: %s", currency.textValue());
            }
        }
    }

    public static void main(String[] args) throws IOException {
        ObjectMapper common = new ObjectMapper();
        SimpleModule module = new SimpleModule();
        module.addSerializer(Money.class, new MoneySerializer());
        module.addDeserializer(Money.class, new MoneyDeserializer());
        ObjectMapper integration = new ObjectMapper()
                .registerModule(module)
                .enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS);

        Money original = new Money(new BigDecimal("12.50"), "EUR");
        String standard = common.writeValueAsString(original);
        String partner = integration.writeValueAsString(original);
        System.out.println(standard); // {"value":12.50,"currencyCode":"EUR"}
        System.out.println(partner);  // {"amount":12.50,"currency":"EUR"}

        Money defaultCopy = common.readValue(standard, Money.class);
        Money partnerCopy = integration.readValue(partner, Money.class);
        assert original.equals(defaultCopy);
        assert original.value().compareTo(partnerCopy.value()) == 0;
        assert original.currencyCode().equals(partnerCopy.currencyCode());
    }
}
```

Запустите пример с `-ea`, чтобы проверить оба цикла записи и чтения. Попытка прочитать `partner` общим mapper завершается ошибкой связывания. Модуль на общем экземпляре изменил бы и стандартный формат записи.

`USE_BIG_DECIMAL_FOR_FLOATS` здесь сохраняет десятичное значение при чтении дерева выделенным mapper. Масштаб может отличаться, поэтому пример сравнивает денежные значения через `compareTo`. Если контракт требует фиксированного масштаба, задайте и проверьте его отдельно.

## Q25. Какие проблемы безопасности есть у JSON-десериализации?

```text
Jackson 2.19. Публичный API принимает два заранее известных DTO.
Клиент присылает произвольный JSON. Нужно ограничить выбор типов,
размер тела, вложенность и проверить бизнес-правила после разбора.
```

Для публичного API привяжите вход к конкретному DTO или к небольшому набору типов, которые сервер выбирает по логическим идентификаторам (`Id.NAME`, Q23). Глобальный Default Typing в Jackson 2 по умолчанию отключён. Если в отдельной доверенной интеграции он нужен, современный API принимает `PolymorphicTypeValidator`. Политика должна разрешать только типы контракта.

Независимо от проверки типа задайте предел объёма тела на транспортном уровне. В Jackson 2.19 можно дополнительно ограничить глубину, длину строк и чисел в `JsonFactory`. Размер коллекций и допустимые значения полей проверяйте по контракту DTO. Для XML правила безопасности парсера проверяются отдельно.

```java
var constraints = StreamReadConstraints.builder()
    .maxNestingDepth(20)
    .maxStringLength(4096)
    .maxNumberLength(64)
    .build();

var factory = JsonFactory.builder().streamReadConstraints(constraints).build();
var mapper = new ObjectMapper(factory);
PaymentDto payment = mapper.readValue(body, PaymentDto.class);
```

`StreamReadConstraints` появился в Jackson 2.15. Допустимые лимиты и доступные параметры зависят от версии `jackson-core` и требований API. [Jackson 2.15, ограничения чтения](https://github.com/FasterXML/jackson/wiki/Jackson-Release-2.15#processing-limits)

## Q26. (!) Что такое `Protocol Buffers` и когда их использовать?

```text
Существующие клиенты читают бинарный proto3, поле string name имеет номер 1.
В новой версии поле хотят назвать display_name, сохранив тип и номер.
Что меняется для бинарного чтения и для клиентов ProtoJSON или исходного API?
```

`Protocol Buffers` (`Protobuf`) – компактный бинарный формат от Google со строго заданной схемой. Контракт описывают в `.proto`-файле, а кодогенератор делает из него классы для нужного языка. Ключевая идея – поля идентифицируются **числовыми тегами**, а не именами: имя поля в байты не попадает, поэтому при прежнем номере и типе переименование сохраняет бинарную читаемость. Имя остаётся частью исходного API и ProtoJSON.

```protobuf
syntax = "proto3";

message User {
  string name = 1;    // числовые теги, а не имена
  int32 age = 2;
  repeated string roles = 3;

  enum Status {
    ACTIVE = 0;
    INACTIVE = 1;
  }
  Status status = 4;
}
```

```java
// Сгенерированный код (автоматически)
User user = User.newBuilder()
    .setName("Alice")
    .setAge(30)
    .addRoles("admin")
    .setStatus(User.Status.ACTIVE)
    .build();

byte[] bytes = user.toByteArray();         // сериализация
User parsed = User.parseFrom(bytes);       // десериализация
```

| Характеристика | Protobuf | Java Serialization | JSON |
|----------------|----------|-------------------|------|
| Размер и скорость | Измеряются на данных | Измеряются на данных | Измеряются на данных |
| Межъязыковость | Да (10+ языков) | Нет (только JVM) | Да |
| Человекочитаемость | Нет | Нет | Да |
| Схема | Обязательна (.proto) | Нет (класс = схема) | Опциональна (JSON Schema) |
| Эволюция | Правила номеров и типов полей | UID и правила формы класса | Правила контракта приложения |

Используется в [Kafka](../../messaging/kafka-interview.md), `gRPC`, внутренних API между микросервисами.

Удалённые номера резервируют, чтобы старые байты не стали данными другого поля. Сохранение бинарной читаемости не гарантирует неизменность смысла поля. [Proto3, обновление типов](https://protobuf.dev/programming-guides/proto3/#updating)

## Q27. Что такое `Apache Avro` и чем он отличается от `Protobuf`?

```text
Avro 1.12.0. Событие записано по схеме User(name:string, age:int).
Новый читатель добавляет email с union ["null","string"] и default null.
Как он прочтёт старое сообщение и какую схему должен иметь?
```

`Apache Avro` — бинарный формат, заточенный под `Hadoop`-экосистему и потоковую обработку. В отличие от тегов полей Protobuf, Avro читает данные по схеме записи: её передают отдельно, берут из реестра или хранят в заголовке контейнерного файла. Из-за этого Avro не требует обязательной кодогенерации: читать данные можно динамически, зная схему, и поля не нужно метить тегами — порядок и типы задаёт сама схема.

```json
{
  "type": "record",
  "name": "User",
  "fields": [
    {"name": "name", "type": "string"},
    {"name": "age", "type": "int"},
    {"name": "email", "type": ["null", "string"], "default": null}
  ]
}
```

| Характеристика | Avro | Protobuf |
|----------------|------|----------|
| Схема | JSON; передаётся отдельно либо хранится в контейнере/реестре | `.proto`; потребителю нужно знать схему |
| Кодогенерация | Опциональна (динамическая схема) | Обычно используют сгенерированные типы; доступно и динамическое чтение |
| Эволюция схемы | Reader/Writer schema negotiation | Backward/Forward compatible |
| Экосистема | Hadoop, Kafka, Schema Registry | gRPC, Google Cloud |
| Размер сообщения | Компактный (без тегов полей) | Компактный (с тегами) |
| Лучший сценарий | Потоковая обработка, Data Lake | RPC, API между сервисами |

`Avro` особенно популярен в связке с `Confluent Schema Registry` и [Apache Kafka](../../messaging/kafka-interview.md) для эволюции схем событий.

При чтении примера Avro сопоставляет схему записи с новой схемой чтения. Старое событие даёт `email = null` из reader default. Этот default применяется при чтении отсутствующего поля. При записи по новой схеме поле всё равно кодируется. [Avro 1.12, разрешение схем](https://avro.apache.org/docs/1.12.0/specification/#schema-resolution)

## Q28. Что такое `Kryo` и когда его выбирают?

```text
Kryo 5.6.2. Два JVM-процесса сохраняют доверенные значения одного DTO
в короткоживущий кэш. Воркеров несколько, обе стороны контролируют версии.
Что должно совпадать у писателя и читателя и как обращаться с Kryo?
```

`Kryo` сериализует графы объектов в бинарный формат для JVM. Маркер `Serializable` обычному POJO не нужен. Пригодность конкретного типа зависит от сериализатора, доступности полей и способа создания экземпляров. Скорость, размер и совместимость измеряйте на реальной модели.

```java
Kryo writer = new Kryo();
writer.register(User.class, 100);
Kryo reader = new Kryo();
reader.register(User.class, 100);

try (Output out = new Output(new FileOutputStream("data.kryo"))) {
    writer.writeObject(out, user);
}
try (Input in = new Input(new FileInputStream("data.kryo"))) {
    User restored = reader.readObject(in, User.class);
}
```

**Плюсы:**
- Производительность зависит от набора типов и настроек; её проверяют на своих данных
- Компактный формат
- Для обычных DTO доступен `FieldSerializer`. Для других типов можно зарегистрировать выбранный сериализатор.
- Применяется во внутренних JVM-сценариях, где важны размер и скорость

**Ограничения:**
- Привязана к JVM — межъязыковой совместимости нет
- Экземпляр `Kryo` не thread-safe — нужен `ThreadLocal<Kryo>` или пул
- Нет явной схемы — изменение класса легко ломает чтение старых данных
- Не годится для внешних API и долгого хранения

**Сценарий применения:** внутренний обмен между JVM-процессами, кэширование, распределённые вычисления — там, где обе стороны под вашим контролем и важна скорость.

В Kryo 5 регистрация классов по умолчанию обязательна для типов вне предустановленного набора. В этом примере читающий код знает корневой тип `User`. Пара `writeObject` и `readObject(..., User.class)` не записывает ID корневого класса. Числовой ID корня можно проверить отдельно, если тип выбирается из потока.

```java
// writer, reader и user те же. Оба Kryo регистрируют User с ID 100.
byte[] bytes;
try (Output out = new Output(64, -1)) {
    writer.writeClassAndObject(out, user);
    bytes = out.toBytes();
}
try (Input in = new Input(bytes)) {
    Object restored = reader.readClassAndObject(in);
    System.out.println(restored.getClass() == User.class); // true
}
```

Второй формат записывает ID корневого класса. Например, если у отдельного читателя `User` зарегистрирован только с ID 101 и ID 100 свободен, чтение этих байтов завершится ошибкой регистрации. Сверяйте настройки сериализаторов наряду с регистрацией и версией. Для каждого потока нужен свой экземпляр либо эксклюзивно взятый экземпляр из пула. [Kryo, переход на v5](https://github.com/EsotericSoftware/kryo/wiki/Migration-to-v5) · [Kryo, совместимость и регистрация](https://github.com/EsotericSoftware/kryo#registration)

## Q29. (!) Как выбрать формат сериализации для проекта?

```text
Команда выбирает форматы для публичного HTTP API с ручной отладкой,
межъязычного RPC на gRPC и долгоживущего журнала событий с reader/writer
схемами. Какие условия различают эти три выбора?
```

```mermaid
flowchart TB
    A["Сервисы разных команд"] --> B["HTTP API для ручной отладки"]
    A --> C["Межъязычный gRPC"]
    A --> D["Архив с двумя схемами"]
```

Сначала определите требования к контракту, инструментам, эволюции и границе доверия. В сценарии JSON подходит для публичного HTTP API с ручной отладкой, Protobuf для типичного gRPC-контракта, Avro для журнала с отдельными схемами записи и чтения. Реестр схем может хранить несколько форматов, включая Avro, Protobuf и JSON Schema.



| Сценарий | Подходящий выбор и условие |
|----------|---------------------------|
| Публичный HTTP API | JSON, если важны инструменты клиентов и читаемость |
| Межъязычный gRPC | Protobuf со схемами и согласованной эволюцией тегов |
| Журнал Kafka | Avro, Protobuf или JSON Schema с проверяемым контрактом |
| Внутренний кэш JVM | Kryo, если стороны контролируют классы и настройки |
| Legacy RMI | Java Serialization при контролируемой границе и фильтрации |

## Q30. (!) Почему в микросервисах обычно избегают `Java Serialization`?

```text
Сервис на Java пишет User v2, независимые потребители на Java и Go
должны продолжить чтение событий во время rolling deploy. Как выбранный
формат влияет на совместимость и владение контрактом?
```

```mermaid
flowchart LR
    A["Писатель · Java User v2"] --> B["Потребитель · Java User v1"]
    A --> C["Потребитель · Go"]
```

Микросервисы строятся на независимом деплое и языковой неоднородности — а Java Serialization противоречит обоим принципам. Конкретно:

1. **Сильная связность** — обе стороны должны иметь совместимые версии классов; при rolling deploy изменения классов нужно проверять на совместимость
2. **Привязка к JVM** – сервис на `Python`, `Go` или `Node.js` такой поток не прочитает средствами обычной модели и стандартного межъязыкового контракта
3. **Безопасность** — gadget chains делают приём недоверенных данных крайне опасным (см. Q16)
4. **Наблюдаемость** – для просмотра полей нужны средства декодирования и совместимый контракт
5. **Производительность** зависит от объёма метаданных, графа и нагрузки. Сравнение требует измерений
6. **Эволюция контрактов** – формат по умолчанию связан с классами. Независимую схему и контроль её эволюции нужно вводить на уровне приложения



В микросервисах используют: `JSON` (для REST API), `Protobuf` (для gRPC), `Avro` (для event streaming с [Kafka](../../messaging/kafka-interview.md)). Подробнее о сериализации в контексте обмена сообщениями: [Apache Kafka](../../messaging/kafka-interview.md).

## Q31. Как организовать версионирование схем в микросервисной архитектуре?

```text
Сервис v3 должен перечитывать непрерывный архив, в котором есть события
схем v1 и v2. Во время выката часть читателей ещё на v2.
Какие направления совместимости нужны и с какими версиями их проверять?
```

Цель версионирования — менять контракт так, чтобы старые и новые сервисы продолжали понимать друг друга во время постепенного выката. Каждый формат решает это по-своему:

**1. Protobuf — версионирование через правила совместимости:**
```protobuf
message User {
  string name = 1;
  int32 age = 2;
  // v2: добавлено новое поле (backward compatible)
  string email = 3;
  // Проверьте правила wire compatibility для смены типа.
  reserved 5, 6;        // зарезервировать удалённые номера
  reserved "old_field"; // зарезервировать удалённые имена
}
```

**2. Avro + Schema Registry:**
```text
Producer ── запись с ID схемы ──→ Broker ──→ Consumer
   │                                            │
   └─ writer schema ↔ Schema Registry ↔ writer schema
                                                │
                                         reader schema
```

Режимы совместимости в Schema Registry:
- **BACKWARD** — новый код читает старые данные (добавление полей с default)
- **FORWARD** — старый код читает новые данные (удаление полей с default)
- **FULL** — оба направления
- **NONE** — без проверок (опасно)

**3. JSON — версионирование через URL или заголовки:**
```
GET /api/v1/users   → UserDto v1
GET /api/v2/users   → UserDto v2
Accept: application/vnd.api.v2+json
```

В Confluent Schema Registry режим без `_TRANSITIVE` сравнивает новую схему с последней зарегистрированной. Для чтения архива v1 и v2 новым потребителем проверьте `BACKWARD_TRANSITIVE` или выполните эквивалентную проверку всех нужных пар. Если старый читатель должен прочитать новые записи, отдельно проверьте направление `FORWARD`. При требовании обеих гарантий по всей истории подходит `FULL_TRANSITIVE`. [Confluent, режимы совместимости](https://docs.confluent.io/platform/current/schema-registry/fundamentals/schema-evolution.html#compatibility-types)

## Q32. Как сериализация связана с паттернами обмена сообщениями?

```text
При восстановлении read model нужно прочитать три года событий.
Те же команды принимаются через HTTP API, а компенсация саги может
прийти от сервиса предыдущей версии. Какие контракты тестировать?
```

```mermaid
flowchart LR
    J["Архив событий за три года"] --> P["Восстановление read model"]
    H["HTTP"] --> C["Обработка команд"]
    S["Предыдущая версия сервиса"] --> K["Компенсация саги"]
```

Выбор формата — не деталь, а архитектурное решение: в messaging-системах от него зависит, переживёт ли система эволюцию схем. По паттернам это видно особенно ясно:

- **Event Sourcing** – события хранят по требованиям системы и должны читать при восстановлении за весь доступный период. Проверьте новые читатели на старых событиях или задайте преобразование старых версий. Старые читатели новых событий нужны отдельно, например при одновременной работе версий.
- **CQRS** – у команд и запросов разные требования, поэтому форматы можно разделить: `JSON` для HTTP-команд, `Protobuf` для внутренних событий.
- **Saga Pattern** — компенсирующие транзакции опираются на надёжную десериализацию сообщений между сервисами; несовместимость схем способна «подвесить» сагу на середине.



Подробнее о [паттернах обмена сообщениями в Kafka](../../messaging/kafka-interview.md) и [паттернах проектирования](../../design-patterns/design-patterns-interview.md).

## Q33. (!) Десериализация как вектор атаки — OWASP и реальные эксплойты

```text
Аудит выявил сервис, который передаёт пользовательский файл в Java
ObjectInputStream, а после чтения проверяет ожидаемый класс. Публичные
загрузки можно перевести на другой формат. Как устранить причину риска
и как проверить исправление без эксплуатации?
```

OWASP выделял небезопасную десериализацию как A8:2017. В OWASP Top 10:2025 она входит в A08 Software or Data Integrity Failures. Исторический пример для анализа последствий и исправления даёт бюллетень Oracle по WebLogic CVE-2015-4852. [OWASP Top 10:2025, A08](https://owasp.org/Top10/2025/A08_2025-Software_or_Data_Integrity_Failures/) · [Бюллетень Oracle](https://www.oracle.com/security-alerts/alert-cve-2015-4852.html)

Для публичного входа из сценария замените универсальное восстановление графа декодированием фиксированной модели. Ограничьте вход и проверьте инварианты. Для изолированного пути старых архивов выясните происхождение файла перед чтением, настройте разрешённые классы и бюджеты, проверяйте работу фильтра и своевременно обновляйте зависимости.

Подтвердите результат обычными контрактными тестами. Корректная публичная загрузка проходит через новый декодер. Неподдерживаемые форматы отклоняются до вызова объектного потока. Тест локального читателя с безвредным известным типом вне списка подтверждает отказ фильтра, а разрешённый снимок по-прежнему читается.

## Q34. (!) Как `readResolve()` обеспечивает Singleton при десериализации?

```text
JDK 21. Один ClassLoader, final Serializable-класс с private конструктором
и static INSTANCE. Сравниваем INSTANCE == restored после независимого
доверенного round-trip. Что будет с обычной формой и как сохранить идентичность?
```

При независимом чтении обычной сериализуемой формы создаётся новый объект в обход приватного конструктора сериализуемого класса. `static INSTANCE` принадлежит классу текущего загрузчика. Поэтому наивный сериализуемый Singleton после round-trip даёт второй экземпляр и инвариант ломается:

```java
// Сломанный Singleton
public class BrokenSingleton implements Serializable {
    private static final BrokenSingleton INSTANCE = new BrokenSingleton();
    private BrokenSingleton() {}
    public static BrokenSingleton getInstance() { return INSTANCE; }
}

// После сериализации/десериализации — два разных объекта!
BrokenSingleton s1 = BrokenSingleton.getInstance();
byte[] bytes = serialize(s1);
BrokenSingleton s2 = deserialize(bytes);
System.out.println(s1 == s2); // false! Singleton нарушен
```

**Решение – `readResolve()`.** JVM вызывает его сразу после десериализации и подставляет то, что он вернёт; временный экземпляр может быть освобождён, когда на него не остаётся ссылок. Возвращаем из него единственный `INSTANCE` – и Singleton снова цел:

```java
public class Singleton implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Singleton INSTANCE = new Singleton();

    private Singleton() {}

    public static Singleton getInstance() { return INSTANCE; }

    // Вызывается ПОСЛЕ десериализации — возвращаем единственный экземпляр
    @java.io.Serial
    private Object readResolve() {
        return INSTANCE; // десериализованный объект будет собран GC
    }
}

// Теперь Singleton работает корректно
Singleton s1 = Singleton.getInstance();
Singleton s2 = deserialize(serialize(s1));
System.out.println(s1 == s2); // true!
```

**Аналог `writeReplace()`:** позволяет заменить объект перед сериализацией — используется в Serialization Proxy Pattern:

```java
private Object writeReplace() {
    return new SerializationProxy(this); // сериализуем прокси вместо себя
}
```

**Лучшая альтернатива для Singleton** — использовать `enum`:

```java
public enum EnumSingleton {
    INSTANCE;
    // enum гарантированно защищён от дублирования при десериализации!
}
```

JVM гарантирует, что `enum`-константы десериализуются в единственный экземпляр — без `readResolve()`.

В этом примере выполняется `INSTANCE == restored` в одном загрузчике классов. Подмена не исправляет ссылки, которые уже установлены при десериализации циклического графа (Q9). Константа `enum` представляет единственный экземпляр на свой загруженный тип (Q12).

## Q35. Что такое `serialPersistentFields` и когда его использовать?

```text
JDK 21. В доверенном архиве сохранялось поле String name.
В новой версии физическое поле называется fullName, старый поток должен
прочитаться, а прежний читатель должен понимать новые записи.
```

`serialPersistentFields` объявляет сериализованную форму класса как явный контракт — список «виртуальных» полей с именами и типами, отвязанный от реальных полей. По умолчанию сериализованный формат определяется именами полей класса, поэтому переименование поля ломает совместимость. `serialPersistentFields` разрывает эту связь: формат остаётся стабильным, а физические поля можно переименовывать и рефакторить, лишь бы `writeObject`/`readObject` правильно мапили их на имена из контракта.

```java
import java.io.*;

public class FlexibleClass implements Serializable {
    @java.io.Serial
    private static final long serialVersionUID = 1L;
    // Список сериализуемых "виртуальных" полей
    @java.io.Serial
    private static final ObjectStreamField[] serialPersistentFields = {
        new ObjectStreamField("name", String.class),
        new ObjectStreamField("age", int.class),
        new ObjectStreamField("email", String.class)
    };

    // Реальные поля могут отличаться!
    private String fullName;  // "name" в сериализованной форме
    private int yearsOld;     // "age" в сериализованной форме
    private String contactEmail;

    @java.io.Serial
    private void writeObject(ObjectOutputStream out) throws IOException {
        ObjectOutputStream.PutField fields = out.putFields();
        fields.put("name", fullName);
        fields.put("age", yearsOld);
        fields.put("email", contactEmail);
        out.writeFields();
    }

    @java.io.Serial
    private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = in.readFields();
        fullName = (String) fields.get("name", null);
        yearsOld = fields.get("age", 0);
        contactEmail = (String) fields.get("email", null);
    }
}
```

**Когда применять:**
- При рефакторинге полей класса без потери обратной совместимости (можно переименовать поля, не меняя сериализованный формат)
- Для маппинга между логическими именами формата и физическими именами полей
- При реализации строгого контракта сериализованной формы (защита от случайного изменения)

**Важно:** `serialPersistentFields` должно быть `private static final` с точно таким именем — иначе JVM игнорирует его.

В сценарии `1L` должен совпадать с UID прежней версии. Сохраните прежний тип поля `name` и проверьте оба направления чтения отдельными сборками. `GetField.defaulted("name")` позволяет отличить отсутствующее поле от сохранённого `null`. [Java SE 21, сериализуемые поля](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/serial-arch.html#defining-serializable-fields-for-a-class)

## Q36. Как сериализация работает с наследованием и `abstract class`?

```text
JDK 21. Concrete наследует абстрактный класс Ledger, а Ledger наследует Root.
В объявлениях Concrete и Ledger есть implements Serializable.
Root не сериализуем, у него есть доступный конструктор без аргументов.
У каждого уровня своё обычное поле int. Перед записью значения полей
Root, Ledger и Concrete равны 9, 7 и 5 соответственно. Root() задаёт 1.
Писатель и читатель используют одинаковые версии всех классов иерархии.
Форма полей стандартная, без serialPersistentFields и собственных хуков.
Что восстановится из потока и какие конструкторы выполнятся?
```

Поведение зависит от того, где в иерархии стоит `Serializable`. Главное правило простое: поля сериализуются ровно до того уровня иерархии, который сериализуем, а всё, что выше несериализуемого предка, восстанавливается через его no-arg конструктор. Разберём три типичных случая.

**1. Родительский класс `Serializable` — все подклассы тоже `Serializable`:**

```java
// Serializable распространяется на подклассы
class Animal implements Serializable {
    private String name;
}

class Dog extends Animal {
    private String breed;
    // Dog автоматически Serializable, breed тоже сериализуется
}
```

**2. Родительский класс НЕ `Serializable`:**

```java
class Base { // не Serializable
    private int baseField = 42; // НЕ сериализуется
    // Доступный конструктор без аргументов
    public Base() { baseField = 0; } // вызовется при десериализации Child
}

class Child extends Base implements Serializable {
    private int childField = 10; // сериализуется

    // При десериализации:
    // 1. Вызывается Base() — baseField = 0 (не восстанавливается из потока!)
    // 2. childField восстанавливается из потока = 10
}
```

**3. Abstract class и сериализация:**

```java
// Абстрактный класс может быть Serializable
abstract class AbstractEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;

    // UID задаётся отдельно для каждого класса
}

class UserEntity extends AbstractEntity {
    private static final long serialVersionUID = 2L; // свой UID!
    private String username;
}
```

**Правила для безопасной сериализации иерархий:**

| Ситуация | Что происходит | Что нужно |
|----------|----------------|-----------|
| Parent `Serializable`, Child нет | Child тоже сериализуется | Пометить нужные поля `transient` |
| Первый предок без `Serializable` | Его поля не входят в стандартную форму | Нужен доступный no-arg конструктор, в том числе package-private при доступе из того же пакета |
| Abstract class `Serializable` | Потомки наследуют Serializable, сохраняются поля обоих уровней | Для каждого обычного класса с долговечной формой отдельно задайте `serialVersionUID` |
| Интерфейс `Serializable` | Все реализации должны поддерживать сериализацию | Документировать контракт |

В условии `Concrete` уже наследует `Serializable` у `Ledger`. Чтение вызывает `Root()`, а состояние двух сериализуемых уровней восстанавливает из потока без вызова их конструкторов и инициализаторов. Значения полей `Root`, `Ledger` и `Concrete` после чтения равны `(1, 7, 5)`. [Java SE 21, чтение объектов](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/input.html#the-objectinputstream-class)

При чтении другой версией классов проверяется дескриптор каждого сериализуемого уровня. Например, смена `Ledger.serialVersionUID` с `1L` на `2L` приводит к `InvalidClassException`, даже если UID и поля `Concrete` совпадают. Этот случай требует отдельной проверки совместимости. [Java SE 21, версионирование сериализуемых объектов](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/version.html#compatible-java-type-evolution)

## Q37. (!) Как Spring обрабатывает сериализацию через `HttpMessageConverter`?

```text
Boot 3.5, Spring MVC 6.2. REST-обработчик POST /users читает UserDto
через @RequestBody и возвращает его как ненулевое тело ответа.
Маршрут принимает application/json и поддерживает ответы
application/json и application/xml. Для UserDto настроены оба конвертера.
Content-Type запроса: application/json. Accept: application/xml.
Content-Type ответа заранее не задан. Какие конвертеры сработают?
```

```mermaid
sequenceDiagram
    participant C as Клиент
    participant M as Spring MVC
    C->>M: POST JSON, Accept XML
    M-->>C: ответ
```

В Servlet-стеке Spring MVC 6.2 `HttpMessageConverter` читает тело запроса и пишет тело ответа. Для `@RequestBody` учитываются тип аргумента, `Content-Type` и `canRead` конвертера. Для ответа согласуются `Accept`, `produces`, тип результата и `canWrite`. В заданном сценарии запрос читает JSON-конвертер, а ответ пишет XML-конвертер. У WebFlux отдельные реактивные контракты `HttpMessageReader` и `HttpMessageWriter`.

```mermaid
graph LR
    A[Java Object] -->|write| B[HttpMessageConverter] -->|serialize| C[HTTP Body]
    C -->|deserialize| B -->|read| A
    style B fill:#c8e6c9
```

**Основные конвертеры:**

| Конвертер | Media Type | Описание |
|-----------|-----------|---------|
| `MappingJackson2HttpMessageConverter` | `application/json` | Jackson 2 ObjectMapper (по умолчанию в Boot 3.5) |
| `GsonHttpMessageConverter` | `application/json` | Gson (нужно подключать) |
| `StringHttpMessageConverter` | `text/plain`, `text/*` | Строки без преобразования |
| `ByteArrayHttpMessageConverter` | `application/octet-stream` | Сырые байты |
| `MappingJackson2XmlHttpMessageConverter` | `application/xml` | Jackson XML |
| `ProtobufHttpMessageConverter` | `application/x-protobuf` | Protocol Buffers |
| `FormHttpMessageConverter` | `application/x-www-form-urlencoded` | HTML-формы |

**Настройка Jackson через Spring Boot:**

```java
@Configuration
public class JacksonConfig {

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer customizer() {
        return builder -> builder
            .featuresToDisable(
                SerializationFeature.WRITE_DATES_AS_TIMESTAMPS,
                DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES
            )
            .featuresToEnable(MapperFeature.DEFAULT_VIEW_INCLUSION)
            .modulesToInstall(new JavaTimeModule())
            .serializationInclusion(JsonInclude.Include.NON_NULL);
    }
}
```

**Согласование формата ответа для `POST /users`**

```java
@RestController
class UserController {
    record UserDto(String name) {}

    @PostMapping(
        path = "/users",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    UserDto echo(@RequestBody UserDto user) {
        return user;
    }
}
```

С телом `{"name":"Ada"}` и заголовками из условия обработчик получает `UserDto("Ada")`, а клиент получает XML с именем `Ada`. Если оставить только `produces = "application/json"`, запрос с `Accept: application/xml` может получить `406 Not Acceptable` ещё на этапе выбора маршрута. Когда маршрут уже выбран, конкретный `Content-Type`, заданный самим обработчиком в заголовках ответа, используется для выбора записывающего конвертера без нового согласования по `Accept`. [Spring Framework 6.2.7, RequestMapping.produces](https://docs.spring.io/spring-framework/docs/6.2.7/javadoc-api/org/springframework/web/bind/annotation/RequestMapping.html#produces()) · [Spring MVC 6.2.7, выбор типа ответа](https://github.com/spring-projects/spring-framework/blob/v6.2.7/spring-webmvc/src/main/java/org/springframework/web/servlet/mvc/method/annotation/AbstractMessageConverterMethodProcessor.java#L228)

**Кастомный `HttpMessageConverter`:**

```java
@Bean
public HttpMessageConverter<MyFormat> myConverter() {
    return new AbstractHttpMessageConverter<>(MediaType.parseMediaType("application/x-myformat")) {
        @Override
        protected boolean supports(Class<?> clazz) { return MyFormat.class.isAssignableFrom(clazz); }

        @Override
        protected MyFormat readInternal(Class<? extends MyFormat> clazz, HttpInputMessage msg) throws IOException {
            return MyFormat.parse(msg.getBody());
        }

        @Override
        protected void writeInternal(MyFormat t, HttpOutputMessage msg) throws IOException {
            t.writeTo(msg.getBody());
        }
    };
}
```

Один `produces` не добавляет кодек для произвольного DTO. Например, `ProtobufHttpMessageConverter` пишет подходящие типы Protobuf, а не любой Java-объект. Пример customizer рассчитан на Boot 3.5 и Jackson 2. Boot 4.0 по умолчанию предпочитает Jackson 3. [Spring Boot 3.5, Servlet](https://docs.spring.io/spring-boot/3.5/reference/web/servlet.html#web.servlet.spring-mvc.message-converters) · [Spring Boot 4.0, JSON](https://docs.spring.io/spring-boot/4.0/reference/features/json.html)

## Q38. (!) Jackson vs Gson — углублённое сравнение для Spring-проектов

```text
Java 21. В Spring MVC на Boot 3.5 требуется JSON round-trip для
record UserDto(String name, int age), а для большого ответа хотят читать
записи по одной. Сравните Jackson 2.19 и Gson 2.10+.
```

Базовое сравнение уже в Q22. Здесь — детали, критичные для production Spring-проектов:

**Поддержка Java современных конструкций:**

```java
// Пример для Jackson 2.19, поддержка record появилась в 2.12.
public record UserDto(String name, int age) {}

ObjectMapper mapper = new ObjectMapper();
String json = mapper.writeValueAsString(new UserDto("Alice", 30));
// {"name":"Alice","age":30}
UserDto user = mapper.readValue(json, UserDto.class);
// Работает через конструктор record

// Gson с record — ограничения
Gson gson = new Gson();
// До Gson 2.10 - не работал с record компонентами (использовал рефлексию полей)
// С Gson 2.10+ - базовая поддержка
```

**Производительность потоковой обработки:**

```java
// mapper и UserDto из предыдущего примера. Здесь два независимых Reader.
String payload = """
    [{"name":"Alice","age":30},{"name":"Bob","age":41}]
    """;
Consumer<UserDto> consume = System.out::println;

ObjectReader jacksonReader = mapper.readerFor(UserDto.class);
try (Reader input = new StringReader(payload);
     JsonParser parser = mapper.getFactory().createParser(input)) {
    if (parser.nextToken() != JsonToken.START_ARRAY) {
        throw new IOException("Expected array");
    }
    for (JsonToken token = parser.nextToken(); token != JsonToken.END_ARRAY;
         token = parser.nextToken()) {
        if (token != JsonToken.START_OBJECT) {
            throw new IOException("Expected UserDto object");
        }
        consume.accept(jacksonReader.readValue(parser));
    }
}

TypeAdapter<UserDto> gsonReader = new Gson().getAdapter(UserDto.class);
try (Reader input = new StringReader(payload);
     JsonReader parser = new JsonReader(input)) {
    parser.beginArray();
    while (parser.hasNext()) {
        consume.accept(gsonReader.read(parser));
    }
    parser.endArray();
}
```

Каждый цикл отдельно передаёт потребителю сначала `UserDto[name=Alice, age=30]`, затем `UserDto[name=Bob, age=41]`. `StringReader` задаёт одинаковый локальный вход. При чтении большого ответа передайте открытый `Reader` тела напрямую, чтобы не собирать весь JSON в строку.

**Обработка null и defaults:**

```java
// Jackson — гибкая настройка
@JsonInclude(JsonInclude.Include.NON_NULL)         // пропустить null
@JsonInclude(JsonInclude.Include.NON_EMPTY)         // пропустить null и пустые
@JsonInclude(JsonInclude.Include.NON_DEFAULT)       // пропустить значения по умолчанию

// Gson — глобально или через TypeAdapter
Gson gson = new GsonBuilder()
    .serializeNulls()   // включить сериализацию null (по умолчанию выключено)
    .create();
```

**Рекомендация для Spring Boot:**
- По умолчанию — Jackson: он уже в `spring-boot-starter-web`, дополнительных зависимостей не нужно, а интеграция (конвертеры, поддержка `record`) идёт из коробки
- Gson выбирают, если его возможностей и интеграции достаточно для требований проекта
- Для Android сравнивают размер, совместимость и возможности конкретных версий библиотек

Для массива DTO читайте границы массива токенами и передавайте по одному объекту в `ObjectReader` или `TypeAdapter`. Для выбора Gson в автонастроенном MVC Boot 3.5 добавьте зависимость и укажите `spring.http.converters.preferred-json-mapper=gson`. Конкретный mapper и его правила проверяйте на контексте приложения. [Spring Boot 3.5, JSON](https://docs.spring.io/spring-boot/3.5/reference/features/json.html)

## Q39. FST — быстрый аналог Java Serialization

```text
В кэше лежат старые записи ObjectOutputStream. Команда рассматривает
FST 2.57 для нового JVM-кэша. Нужно понять, сохранится ли чтение старых
байтов, и проверить пригодность версии на целевой JDK.
```

**FST** (Fast Serialization) — альтернативная бинарная библиотека для JVM. Она может работать с существующими моделями, но пишет собственный формат: замена вызовов не делает её поток совместимым с `ObjectInputStream`. Применимость и скорость нужно проверять на конкретных типах и версии библиотеки.

```xml
<dependency>
    <groupId>de.ruedigermoeller</groupId>
    <artifactId>fst</artifactId>
    <version>2.57</version>
</dependency>
```

```java
// Использование FST
FSTConfiguration conf = FSTConfiguration.createDefaultConfiguration();
conf.registerClass(User.class); // опционально — ускоряет

// Сериализация
byte[] bytes = conf.asByteArray(user);

// Десериализация
User restored = (User) conf.asObject(bytes);
```

**Сравнение с Kryo и стандартной сериализацией:**

| Характеристика | Java Serialization | FST | Kryo |
|----------------|-------------------|-----|------|
| Обычный DTO | `Serializable` | В 2.57 по умолчанию `Serializable`, с исключениями для специальных типов и сериализаторов | Маркер не требуется |
| Скорость | Зависит от нагрузки | Зависит от нагрузки | Зависит от нагрузки |
| Размер | Зависит от графа | Зависит от графа | Зависит от графа |
| Совместное использование | Потоками управляют отдельно | Настройте общую конфигурацию до работы, потоки используйте отдельно | По экземпляру на поток или эксклюзивно из пула |
| Межъязыковость | Нет | Нет | Нет |
| Чтение старого потока JDK | Штатный читатель при совместимом классе | Отдельный кодек | Отдельный кодек |

**FST и Kryo:** оба требуют проверки на реальной модели; ни один не следует считать заменой стандартного формата потока без миграции.

**Ограничения FST:**
- Привязан к JVM
- Актуальность релизов и поддержку версии Java нужно проверить перед выбором
- Не подходит для межъязыковой коммуникации
- В проверенном запуске на Microsoft OpenJDK 21.0.10 без дополнительных JVM-флагов `FSTConfiguration.createDefaultConfiguration()` выбросил `InaccessibleObjectException`. Поддержку целевой JDK и используемых типов, включая `record`, проверяйте до миграции.

**Типичный use case:** кэширование объектов в Redis внутри JVM-приложения, где нужна скорость, но классы уже `Serializable`.

При смене кодека пометьте новые записи версией формата или смените namespace кэша. Для долговечных данных предусмотрите миграцию через прежний доверенный читатель. [Исходники артефакта FST 2.57](https://repo.maven.apache.org/maven2/de/ruedigermoeller/fst/2.57/fst-2.57-sources.jar) · [Репозиторий FST](https://github.com/RuedigerMoeller/fast-serialization)

## Q40. Как JVM восстанавливает `record` при десериализации?

```text
JDK 21. В доверенном потоке v1 записан сериализуемый
record PositiveRange(int min, int max) со значениями (2, 5) и UID 1L.
Читатель v2 использует то же полное имя класса и UID 2L.
У обеих версий обычная форма record, без хуков подмены.

public record PositiveRange(int min, int max, int step)
        implements java.io.Serializable {
    private static final long serialVersionUID = 2L;

    public PositiveRange {
        if (min < 0 || max < 0 || min > max || step <= 0) {
            throw new IllegalArgumentException("invalid range");
        }
    }
}

Чем завершится чтение записи v1 с классом v2?
```

Это углубление Q19: важен путь восстановления компонентов и место проверки инвариантов.

При записи сериализуемого `record` JVM сохраняет значения его компонентов. При чтении она сопоставляет компоненты потока с компонентами текущего класса и передаёт их **каноническому конструктору**. Если компонента в старом потоке нет, конструктор получает значение по умолчанию для её типа. Проверки конструктора выполняются и при таком чтении.

```java
public record PositiveRange(int min, int max, int step) implements Serializable {
    @java.io.Serial
    private static final long serialVersionUID = 2L;

    public PositiveRange {
        if (min < 0 || max < 0 || min > max || step <= 0) {
            throw new IllegalArgumentException("invalid range");
        }
    }
}
```

В сценарии `step` отсутствует в доверенной записи v1 и становится `0`. Канонический конструктор v2 выбрасывает `IllegalArgumentException`. Читатель получает `InvalidObjectException` с исходной ошибкой в причине. Различие UID для record само по себе чтение не блокирует. Для совместимого перехода можно заранее выбрать значение для старых записей и преобразовать их при миграции. Отдельное правило в конструкторе, например замена нулевого шага на единицу, сработает также при явно переданном нуле. По одному аргументу `step` конструктор не различает отсутствующий компонент и сохранённый `0`. [Java SE 21, ObjectInputStream, шаг 11](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/input.html#the-objectinputstream-class)

У `record` собственные `writeObject`, `readObject` и `readObjectNoData` не участвуют в механизме. Объявление `serialPersistentFields` тоже игнорируется. Методы `writeReplace` и `readResolve` могут заменять объект. `serialVersionUID` по умолчанию равен `0L`, а требование совпадения UID при чтении `record` не действует. `ObjectInputFilter` можно применять при чтении потока, но он не заменяет проверку доверия к данным.

Цикл, проходящий от компонента к содержащему его record, не сохраняется. Компоненты читаются до создания экземпляра. [Java SE 21, сериализация record](https://docs.oracle.com/en/java/javase/21/docs/specs/serialization/serial-arch.html#serialization-of-records)

---

## See also

- [Java IO / NIO](java-io-nio-interview.md) — `ObjectInputStream`/`ObjectOutputStream`, потоки байт и объекты
- [Java Core](java-core-interview.md) — контракт `equals`/`hashCode` и его роль при десериализации объектов
- [Java Exceptions](java-exceptions-interview.md) — `InvalidClassException`, `StreamCorruptedException` — типичные ошибки сериализации
- [ООП в Java](java-oop-interview.md) — `Serialization Proxy Pattern`, `readResolve()`, инварианты классов
- [Java Types](java-types-interview.md) — как `records` и `sealed classes` (Java 16-17) влияют на сериализацию
- [Java 17-21](java-17-21-interview.md) — сериализация `records` и `sealed classes` — новые подходы
- [Паттерны проектирования](../../design-patterns/design-patterns-interview.md) — `Serialization Proxy`, `Builder` для безопасной десериализации
- [Spring Framework](../../frameworks/spring/spring-framework-interview.md) — `@JsonIgnore`, `@JsonProperty`, Jackson-интеграция в Spring

- [Java 17-21](java-17-21-interview.md)
- [Java 8](java-8-interview.md)
- [Java Annotations](java-annotations-interview.md)
- [Java Collections](java-collections-interview.md)
- [Java Concurrency](java-concurrency-interview.md)
- [Java Conditional Statements](java-conditional-statements-interview.md)
