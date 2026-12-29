---
title: "Вопросы на собеседовании: Ввод-вывод Java (IO/NIO)"
description: "Комплексное руководство по вопросам собеседования на тему Java IO / NIO / NIO.2 — потоки, каналы, буферы, селекторы, асинхронный ввод-вывод, Path API."
tags:
  - interview
  - programming-languages
  - java-io-nio-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java IO / NIO"
  - "Java IO NIO"
  - "Java NIO interview"
prerequisites:
  - "[[java-io-nio]]"
next: []
updated: "2026-11-07"
---
# Вопросы на собеседовании: Ввод-вывод Java (IO/NIO)

Комплексное руководство по вопросам собеседования на тему `Java IO / NIO / NIO.2` для `Senior Java Developer`. Включает детальные объяснения концепций, примеры кода, диаграммы архитектуры и практические рекомендации.

## Полезные ссылки

### Официальная документация

- [Java Tutorial — Basic I/O](https://docs.oracle.com/javase/tutorial/essential/io/) — официальное руководство Oracle
- [Java NIO (java.nio)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/nio/package-summary.html) — Javadoc пакета `java.nio`
- [HttpClient в JDK 26](https://docs.oracle.com/en/java/javase/26/docs/api/java.net.http/java/net/http/HttpClient.html) — HTTP/3 и ограничения реализации
- [HTTP/3 discovery в JDK 26](https://docs.oracle.com/en/java/javase/26/docs/api/java.net.http/java/net/http/HttpOption.Http3DiscoveryMode.html) — режимы выбора соединения
- [NIO.2 (Path, Files)](https://docs.oracle.com/javase/tutorial/essential/io/fileio.html) — руководство по `NIO.2`
- [Java IO vs NIO — Baeldung](https://www.baeldung.com/java-io-vs-nio) — сравнение IO и NIO
- [Guide to ByteBuffer — Baeldung](https://www.baeldung.com/java-bytebuffer) — руководство по `ByteBuffer`
- [Introduction to the Java NIO Selector — Baeldung](https://www.baeldung.com/java-nio-selector) — селекторы в NIO
- [Java NIO2 Path API — Baeldung](https://www.baeldung.com/java-nio-2-path) — API пути в NIO.2
- [NIO vs NIO.2 — Baeldung](https://www.baeldung.com/java-nio-vs-nio-2) — отличия NIO и NIO.2

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы: `Java IO` и `Java NIO`**
- [Q1. (!) Что такое `Java IO` и `Java NIO` и в чём их ключевое различие?](#q1--что-такое-java-io-и-java-nio-и-в-чём-их-ключевое-различие)
- [Q2. (!) В чём разница между потоково-ориентированным и буферо-ориентированным подходом?](#q2--в-чём-разница-между-потоково-ориентированным-и-буферо-ориентированным-подходом)
- [Q3. Что такое блокирующий и неблокирующий ввод-вывод?](#q3-что-такое-блокирующий-и-неблокирующий-ввод-вывод)
- [Q4. (!) Какие преимущества и недостатки у `Java IO` и `Java NIO`?](#q4--какие-преимущества-и-недостатки-у-java-io-и-java-nio)

**Классы и иерархия `Java IO`**
- [Q5. Какие основные классы и интерфейсы используются в `Java IO`?](#q5-какие-основные-классы-и-интерфейсы-используются-в-java-io)
- [Q6. (!) В чём разница между байтовыми и символьными потоками?](#q6--в-чём-разница-между-байтовыми-и-символьными-потоками)
- [Q7. Как работает паттерн `Decorator` в иерархии `Java IO`?](#q7-как-работает-паттерн-decorator-в-иерархии-java-io)
- [Q8. Какие классы используются для чтения и записи текстовых файлов?](#q8-какие-классы-используются-для-чтения-и-записи-текстовых-файлов)
- [Q9. Какие классы используются для работы с сетевыми соединениями в `Java IO`?](#q9-какие-классы-используются-для-работы-с-сетевыми-соединениями-в-java-io)

**Каналы и буферы `Java NIO`**
- [Q10. (!) Что такое `Channel` и `Buffer` в `Java NIO` и как они связаны?](#q10--что-такое-channel-и-buffer-в-java-nio-и-как-они-связаны)
- [Q11. Какие реализации `Channel` существуют и для чего каждая?](#q11-какие-реализации-channel-существуют-и-для-чего-каждая)
- [Q12. (!) Как устроен `ByteBuffer`: `capacity`, `position`, `limit`, `mark`?](#q12--как-устроен-bytebuffer-capacity-position-limit-mark)
- [Q13. Что делают методы `flip()`, `clear()`, `compact()`, `rewind()` в `ByteBuffer`?](#q13-что-делают-методы-flip-clear-compact-rewind-в-bytebuffer)
- [Q14. (!) В чём разница между `direct buffer` и `heap buffer`?](#q14--в-чём-разница-между-direct-buffer-и-heap-buffer)
- [Q15. Что такое `scatter/gather` операции в `NIO`?](#q15-что-такое-scattergather-операции-в-nio)

**Селекторы и неблокирующий ввод-вывод**
- [Q16. (!) Как работает механизм `Selector` в `Java NIO`?](#q16--как-работает-механизм-selector-в-java-nio)
- [Q17. Что такое `SelectionKey` и какие операции он поддерживает?](#q17-что-такое-selectionkey-и-какие-операции-он-поддерживает)
- [Q18. (!) Как реализовать неблокирующий сервер на `NIO`?](#q18--как-реализовать-неблокирующий-сервер-на-nio)

**`NIO.2` — `Path`, `Files`, `FileSystem`**
- [Q19. (!) Что такое `NIO.2` и чем он отличается от классического `NIO`?](#q19--что-такое-nio2-и-чем-он-отличается-от-классического-nio)
- [Q20. Как работать с `Path` и `Paths`?](#q20-как-работать-с-path-и-paths)
- [Q21. Какие основные операции предоставляет класс `Files`?](#q21-какие-основные-операции-предоставляет-класс-files)
- [Q22. Как копировать, перемещать и удалять файлы через `NIO.2`?](#q22-как-копировать-перемещать-и-удалять-файлы-через-nio2)
- [Q23. Что такое `FileVisitor` и как обходить дерево каталогов?](#q23-что-такое-filevisitor-и-как-обходить-дерево-каталогов)
- [Q24. Что такое `WatchService` и как отслеживать изменения файлов?](#q24-что-такое-watchservice-и-как-отслеживать-изменения-файлов)

**`FileChannel` и работа с файлами**
- [Q25. Как работает `FileChannel` и чем он отличается от потоков?](#q25-как-работает-filechannel-и-чем-он-отличается-от-потоков)
- [Q26. (!) Как использовать `Memory-mapped` files (`MappedByteBuffer`)?](#q26--как-использовать-memory-mapped-files-mappedbytebuffer)
- [Q27. Что такое `transferTo()` / `transferFrom()` в `FileChannel`?](#q27-что-такое-transferto--transferfrom-в-filechannel)
- [Q28. Как обрабатывать большие файлы, не загружая их целиком в память?](#q28-как-обрабатывать-большие-файлы-не-загружая-их-целиком-в-память)

**Асинхронный ввод-вывод**
- [Q29. (!) Что такое `AsynchronousFileChannel` и как он работает?](#q29--что-такое-asynchronousfilechannel-и-как-он-работает)
- [Q30. Что такое `AsynchronousSocketChannel` и `AsynchronousServerSocketChannel`?](#q30-что-такое-asynchronoussocketchannel-и-asynchronousserversocketchannel)
- [Q31. В чём разница между `Future` и `CompletionHandler` в асинхронных каналах?](#q31-в-чём-разница-между-future-и-completionhandler-в-асинхронных-каналах)

**Кодировки, сериализация и архивы**
- [Q32. Как работает кодировка при чтении/записи текста (`Charset`)?](#q32-как-работает-кодировка-при-чтениизаписи-текста-charset)
- [Q33. Какие классы используются для сериализации и десериализации объектов?](#q33-какие-классы-используются-для-сериализации-и-десериализации-объектов)
- [Q34. Какие классы используются для работы с архивами (`ZIP`, `GZIP`)?](#q34-какие-классы-используются-для-работы-с-архивами-zip-gzip)

**Ресурсы, исключения и практика**
- [Q35. (!) Как правильно закрывать ресурсы (`try-with-resources`)?](#q35--как-правильно-закрывать-ресурсы-try-with-resources)
- [Q36. Какие исключения типичны для `Java IO/NIO` и как их обрабатывать?](#q36-какие-исключения-типичны-для-java-ionio-и-как-их-обрабатывать)
- [Q37. В чём разница между `FileInputStream` и `Files.newInputStream`?](#q37-в-чём-разница-между-fileinputstream-и-filesnewinputstream)
- [Q38. (!) Когда предпочесть `InputStream`/`OutputStream`, а когда `Channel`/`ByteBuffer`?](#q38--когда-предпочесть-inputstreamoutputstream-а-когда-channelbytebuffer)
- [Q39. Что такое `Pipe` в `NIO` и для чего он используется?](#q39-что-такое-pipe-в-nio-и-для-чего-он-используется)
- [Q40. Что такое `HttpClient` (`Java` 11+) и когда его использовать?](#q40-что-такое-httpclient-java-11-и-когда-его-использовать)
- [Q41. Как включить HTTP/3 в `HttpClient` JDK 26 и проверить фактически выбранный протокол?](#q41-как-включить-http3-в-httpclient-jdk-26-и-проверить-фактически-выбранный-протокол)

---

## Q1. (!) Что такое `Java IO` и `Java NIO` и в чём их ключевое различие?

Это два разных API ввода-вывода. `java.io` предлагает потоковые абстракции, а `java.nio` добавляет каналы и буферы; выбираемые сетевые каналы можно использовать с `Selector` в неблокирующем режиме. Оба API умеют читать данные порциями.

`Java IO` (`java.io`) — классический API, основанный на **потоковой модели** (stream-oriented). Данные обрабатываются последовательно; методы могут читать как один элемент, так и массив байтов или символов. Обычные методы чтения блокируют вызывающий поток.

`Java NIO` (`java.nio`, появился в Java 1.4) — API на **буферах и каналах** (buffer-oriented). Данные читаются порциями в буфер, затем обрабатываются из него. Свойства канала зависят от его вида: `FileChannel` не становится неблокирующим, а сетевые `SelectableChannel` можно зарегистрировать в `Selector`.

```mermaid
graph LR
    subgraph "Java IO — потоковая модель"
        A[Источник] -->|последовательно| B[InputStream]
        B --> C[Программа]
        C --> D[OutputStream]
        D -->|последовательно| E[Приёмник]
    end
```

```mermaid
graph LR
    subgraph "Java NIO — буферная модель"
        F[Источник] -->|блок данных| G[Channel]
        G -->|read| H[Buffer]
        H --> I[Программа]
        I --> H
        H -->|write| G
        G -->|блок данных| J[Приёмник]
    end
```

| Характеристика | `Java IO` | `Java NIO` |
|---|---|---|
| Модель | Потоково-ориентированная | Буферо-ориентированная |
| Направление | Отдельные потоки чтения и записи | Есть читаемые, записываемые и двунаправленные каналы |
| Блокировка | Обычные методы чтения блокируют | Зависит от вида канала; неблокирующий режим есть у выбираемых каналов |
| Мультиплексирование | Нет встроенного Selector | `Selector` для неблокирующих сетевых каналов |
| Появился | Java 1.0 | Java 1.4 |

## Q2. (!) В чём разница между потоково-ориентированным и буферо-ориентированным подходом?

Разница в том, **где живут данные во время обработки** и можно ли по ним перемещаться.

**Потоково-ориентированный** (`Java IO`): данные читаются/записываются последовательно, прямо из потока. Некоторые потоки поддерживают `mark()`/`reset()` в пределах сохранённых данных, а `RandomAccessFile` умеет позиционное чтение. В общем случае поток читают последовательно; доступ назад зависит от конкретного источника и буферизации.

**Буферо-ориентированный** (`Java NIO`): данные сначала попадают в `Buffer`, и уже там их обрабатывают. По уже полученным данным буфера можно перемещаться через `position`, `mark` и `reset`, пока нужные данные остаются в буфере. Это гибче, но накладывает ответственность: нужно самому проверять, что в буфере накопились все нужные данные (например, целая строка или весь заголовок протокола).

```java
// Java IO — потоковое чтение
try (BufferedReader reader = new BufferedReader(new FileReader("data.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line); // последовательная обработка строк
    }
}

// Java NIO — буферное чтение
try (FileChannel channel = FileChannel.open(Path.of("data.txt"), StandardOpenOption.READ)) {
    ByteBuffer buffer = ByteBuffer.allocate(1024);
    while (channel.read(buffer) != -1) {
        buffer.flip(); // переключаем в режим чтения
        while (buffer.hasRemaining()) {
            byte value = buffer.get(); // байты текста нужно декодировать с Charset
        }
        buffer.clear(); // готовим к следующей записи
    }
}
```

## Q3. Что такое блокирующий и неблокирующий ввод-вывод?

> [!quiz-input]
> ```text
> Два независимых TCP-соединения уже установлены. В первом SocketChannel
> работает в блокирующем режиме, во втором вызван configureBlocking(false).
> В обоих случаях вызывают read(dst) с местом для 256 байтов.
> Сравните чтение при отсутствии данных, при поступлении трёх байтов
> и после закрытия выходной половины соединения отправителем.
> ```

Разница в том, **ждёт ли поток данные или сразу возвращает управление**.

**Блокирующий I/O** приостанавливает вызывающий поток до завершения операции. При модели «поток на соединение» медленный клиент держит поток в ожидании. Цена такого ожидания зависит от того, обслуживает соединение платформенный или виртуальный поток. Выбираемые каналы тоже поддерживают блокирующий режим.

**Неблокирующий I/O** у выбираемых каналов NIO: `read()`/`write()` могут завершиться без передачи данных, если операция сейчас не готова. Результат — индикатор состояния, а не блокировка:

```java
// peer: адрес уже слушающего TCP-сервера.
try (SocketChannel channel = SocketChannel.open(peer)) {
    channel.configureBlocking(false);
    ByteBuffer dst = ByteBuffer.allocate(256);
    int bytesRead = channel.read(dst);
}
```

В одной трассе отправитель пока ничего не передал: блокирующий вызов может ждать, неблокирующий возвращает 0. После отправки трёх байтов успешные чтения доставят три байта суммарно, за один или несколько вызовов. Если потом отправитель вызовет `shutdownOutput()`, на принимающей стороне `read` вернёт `-1` после чтения всех этих байтов. Ноль при заполненном буфере сам по себе ничего не говорит о готовности сокета.

Поскольку вызов больше не блокирует, один поток может опросить много каналов и заняться тем, который готов. Это и есть основа масштабируемости `NIO`: один поток через `Selector` обслуживает тысячи соединений (см. Q16).

**Подводный камень:** `FileChannel` не поддерживает `configureBlocking(false)` и не регистрируется в `Selector`. Неблокирующий режим есть у выбираемых каналов, включая `SocketChannel`, `ServerSocketChannel`, `DatagramChannel` и каналы `Pipe`.

## Q4. (!) Какие преимущества и недостатки у `Java IO` и `Java NIO`?

Коротко: потоки удобны для последовательных операций, а Selector помогает обслуживать множество сетевых каналов ограниченным числом потоков. За эту мощь `NIO` платит сложностью API, где легко допустить ошибку.

| | `Java IO` | `Java NIO` |
|---|---|---|
| **Плюсы** | Простой API, легко читается | Неблокирующий I/O, масштабируемость |
| | Широкая поддержка типов данных | Эффективная работа с буферами |
| | Много готовых обёрток (`Buffered*`, `Data*`) | `Selector` для мультиплексирования |
| | Хорошо для простого файлового I/O | Direct buffers могут сократить копирование при I/O |
| **Минусы** | Блокирующий — поток на соединение | Сложный API, легко допустить ошибку |
| | Плохо масштабируется для серверов | `flip()`/`clear()` — частый источник багов |
| | Нет мультиплексирования | Отладка сложнее |

**Когда что выбирать:**
- **`Java IO`** — простые файловые операции, работа с текстом, небольшое число соединений
- **`Java NIO`** — неблокирующая сеть, позиционный доступ и отображение файлов, когда эти возможности нужны
- **На практике** — часто используют фреймворки поверх NIO: `Netty`, `Spring WebFlux`, которые скрывают сложность API

## Q5. Какие основные классы и интерфейсы используются в `Java IO`?

> [!quiz-input]
> ```text
> Компоненту нужно читать примитивы из двоичного файла, а журнал вести
> в UTF-8 с построчным вводом. Разнесите базовые классы и типизированные
> обёртки Java IO по этим двум задачам.
> ```

Вся иерархия `Java IO` вырастает из четырёх абстрактных базовых классов, по два на каждый вид данных: `InputStream`/`OutputStream` — для байтов, `Reader`/`Writer` — для символов. Всё остальное (`Buffered*`, `Data*`, `File*`, `Object*`) — их конкретные подклассы и декораторы.

```mermaid
graph TD
    subgraph "Байтовые потоки"
        IS[InputStream] --> FIS[FileInputStream]
        IS --> BIS[BufferedInputStream]
        IS --> DIS[DataInputStream]
        IS --> OIS[ObjectInputStream]
        OS[OutputStream] --> FOS[FileOutputStream]
        OS --> BOS[BufferedOutputStream]
        OS --> DOS[DataOutputStream]
        OS --> OOS[ObjectOutputStream]
    end
    subgraph "Символьные потоки"
        R[Reader] --> FR[FileReader]
        R --> BR[BufferedReader]
        R --> ISR[InputStreamReader]
        W[Writer] --> FW[FileWriter]
        W --> BW[BufferedWriter]
        W --> OSW[OutputStreamWriter]
        W --> PW[PrintWriter]
    end
```

Основные классы:

| Класс | Назначение |
|---|---|
| `InputStream` / `OutputStream` | Абстрактные классы для байтовых потоков |
| `Reader` / `Writer` | Абстрактные классы для символьных потоков |
| `FileInputStream` / `FileOutputStream` | Чтение/запись файлов в байтах |
| `BufferedReader` / `BufferedWriter` | Буферизированное чтение/запись символов |
| `InputStreamReader` / `OutputStreamWriter` | Мост байты ↔ символы с указанием кодировки |
| `DataInputStream` / `DataOutputStream` | Чтение/запись примитивных типов |
| `ObjectInputStream` / `ObjectOutputStream` | Сериализация/десериализация объектов |
| `PrintWriter` / `PrintStream` | Форматированный вывод |
| `RandomAccessFile` | Произвольный доступ к файлу |

## Q6. (!) В чём разница между байтовыми и символьными потоками?

Разница в единице данных: байтовые потоки оперируют сырыми байтами, символьные — кодовыми единицами `char`; кодировка нужна при преобразовании байтов в текст. Отсюда правило выбора: бинарные данные — байтовый поток, текст — символьный.

**Байтовые потоки** (`InputStream` / `OutputStream`) работают с сырыми байтами и ничего не знают о кодировке. Подходят для бинарных данных: изображения, архивы, сериализованные объекты.

**Символьные потоки** (`Reader` / `Writer`) работают с кодовыми единицами UTF-16 (`char`). Преобразование байтов выполняют мосты `InputStreamReader` и `OutputStreamWriter` с выбранной кодировкой. Подходят для текста — иначе пришлось бы вручную декодировать байты.

```java
// Байтовый поток — работа с бинарными данными
try (FileInputStream fis = new FileInputStream("image.png");
     FileOutputStream fos = new FileOutputStream("copy.png")) {
    byte[] buffer = new byte[8192];
    int bytesRead;
    while ((bytesRead = fis.read(buffer)) != -1) {
        fos.write(buffer, 0, bytesRead);
    }
}

// Символьный поток — работа с текстом
try (BufferedReader reader = new BufferedReader(
        new InputStreamReader(new FileInputStream("text.txt"), StandardCharsets.UTF_8));
     BufferedWriter writer = new BufferedWriter(
        new OutputStreamWriter(new FileOutputStream("copy.txt"), StandardCharsets.UTF_8))) {
    String line;
    while ((line = reader.readLine()) != null) {
        writer.write(line);
        writer.newLine();
    }
}
```

Мост между ними — `InputStreamReader` и `OutputStreamWriter`, которые преобразуют байты в символы и обратно с указанной кодировкой. Подробнее о кодировках см. [Java Core](java-core-interview.md).

## Q7. Как работает паттерн `Decorator` в иерархии `Java IO`?

Иерархия `Java IO` – хрестоматийный пример паттерна [Decorator](../../design-patterns/design-patterns-interview.md). Идея: базовый поток (например, чтение из файла) оборачивается слоями-обёртками, и каждый слой добавляет одну возможность, не меняя предыдущие. Так комбинируют буферизацию, чтение примитивов и сжатие. Порядок слоёв определяется форматом. Для GZIP-файла с бинарным `int` цепочка `DataInputStream(GZIPInputStream(BufferedInputStream(file)))` сначала распаковывает байты, затем читает число. Если дать `DataInputStream` ещё сжатый поток, `readInt()` прочитает первые четыре байта заголовка GZIP.

```java
// Каждый слой добавляет своё поведение
try (DataInputStream data = new DataInputStream(
        new BufferedInputStream(new FileInputStream("data.bin")))) {
    int value = data.readInt();    // 4 байта как int
    double d = data.readDouble();  // 8 байт как double
}
```

```mermaid
graph LR
    A[FileInputStream] -->|оборачивается| B[BufferedInputStream]
    B -->|оборачивается| C[DataInputStream]
    C --> D[Программа]
    style A fill:#f9f,stroke:#333
    style B fill:#bbf,stroke:#333
    style C fill:#bfb,stroke:#333
```

**Что это даёт:**
- комбинирование поведений без комбинаторного взрыва классов наследования;
- гибкость — слои добавляются и убираются независимо;
- каждый декоратор отвечает за одну задачу (`Single Responsibility`).

## Q8. Какие классы используются для чтения и записи текстовых файлов?

> [!quiz-input]
> ```text
> Все файлы в UTF-8. Маленький справочник нужен целиком как список строк.
> Большой журнал проверяют только до первого совпадения. В третьем
> случае файл преобразуют построчно с записью нового файла.
> ```

В современном коде для текстовых файлов берут `Files` из `NIO.2` — короче и безопаснее. `BufferedReader`/`BufferedWriter` оставляют для построчной обработки, а `Scanner` — для парсинга по токенам. Ниже подходы в порядке предпочтения (от современного к классическому):

```java
// 1. NIO.2 Files; конкретные методы появились в разные версии Java
Path path = Path.of("data.txt");

// Чтение всех строк
List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

// Чтение потоком строк (ленивое, для больших файлов)
try (Stream<String> stream = Files.lines(path, StandardCharsets.UTF_8)) {
    stream.filter(line -> !line.isBlank())
          .forEach(System.out::println);
}

// Запись строк
Files.writeString(path, "содержимое", StandardCharsets.UTF_8);
Files.write(path, lines, StandardCharsets.UTF_8);

// 2. BufferedReader / BufferedWriter (классический Java IO)
try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8);
     BufferedWriter writer = Files.newBufferedWriter(Path.of("out.txt"), StandardCharsets.UTF_8)) {
    String line;
    while ((line = reader.readLine()) != null) {
        writer.write(line);
        writer.newLine();
    }
}

// 3. Scanner (удобен для парсинга)
try (Scanner scanner = new Scanner(path, StandardCharsets.UTF_8)) {
    while (scanner.hasNextLine()) {
        String line = scanner.nextLine();
    }
}
```

Для работы с `Stream<String>` используется [Java Stream API](java-stream-interview.md).

## Q9. Какие классы используются для работы с сетевыми соединениями в `Java IO`?

Сетевой блок `java.io`/`java.net` строится на четырёх классах: пара для TCP (`Socket`, `ServerSocket`) и пара для UDP (`DatagramSocket`, `DatagramPacket`).

| Класс | Протокол | Назначение |
|---|---|---|
| `Socket` | TCP | Клиентское сокетное соединение |
| `ServerSocket` | TCP | Серверный сокет, принимает входящие соединения |
| `DatagramSocket` | UDP | Отправка/приём датаграмм |
| `DatagramPacket` | UDP | Пакет данных для UDP |

```java
// TCP-сервер на Java IO (один поток на соединение)
try (ServerSocket serverSocket = new ServerSocket(8080)) {
    while (true) {
        Socket client = serverSocket.accept(); // блокирующий вызов
        new Thread(() -> {
            try (BufferedReader in = new BufferedReader(
                     new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8));
                 PrintWriter out = new PrintWriter(new OutputStreamWriter(client.getOutputStream(), StandardCharsets.UTF_8), true)) {
                String request = in.readLine();
                out.println("Echo: " + request);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
```

В этом примере каждое соединение получает отдельный платформенный поток. Для большого числа соединений подходят иные модели: `Selector` с неблокирующими каналами или виртуальные потоки с блокирующим кодом.

## Q10. (!) Что такое `Channel` и `Buffer` в `Java NIO` и как они связаны?

> [!quiz-input]
> ```text
> В канале есть данные. У ByteBuffer capacity=8, position=2, limit=6.
> Сравните направление передачи и изменение позиции при read(buffer)
> на исходном канале и write(buffer) на отдельном выходном канале.
> Каждую операцию рассматривайте из заданного начального состояния.
> ```

Канал описывает источник или приёмник данных, а буфер хранит байты для операций `read` и `write`. У отдельных каналов есть и другие операции, например `transferTo`, `lock` и `map`.

**`Channel`** бывает читаемым, записываемым или двунаправленным. Например, у `Pipe` разные каналы для чтения и записи, а `FileChannel` поддерживает направления согласно опциям открытия. Но сам он данные не хранит — обмен идёт через `Buffer`.

**`Buffer`** — контейнер фиксированного размера, посредник между каналом и программой. Канал читает данные в буфер (`channel.read(buffer)`), программа достаёт их из буфера (`buffer.get()`), и наоборот при записи.

```mermaid
graph LR
    A[Файл / Сокет] <-->|"read() / write()"| B[Channel]
    B <-->|"read(buffer) / write(buffer)"| C[Buffer]
    C <-->|"get() / put()"| D[Программа]
```

```java
// Чтение файла через Channel + Buffer
try (FileChannel channel = FileChannel.open(Path.of("data.txt"), StandardOpenOption.READ)) {
    ByteBuffer buffer = ByteBuffer.allocate(1024);

    while (channel.read(buffer) != -1) {  // данные: канал → буфер
        buffer.flip();                     // переключаем буфер в режим чтения
        while (buffer.hasRemaining()) {
            byte b = buffer.get();         // данные: буфер → программа
        }
        buffer.clear();                    // готовим буфер к следующему циклу записи
    }
}
```

Типы буферов: `ByteBuffer`, `CharBuffer`, `ShortBuffer`, `IntBuffer`, `LongBuffer`, `FloatBuffer`, `DoubleBuffer`. Все наследуют абстрактный `Buffer`.

## Q11. Какие реализации `Channel` существуют и для чего каждая?

Каналы делятся по источнику данных (файл / TCP / UDP / межпоточный pipe) и по модели работы (блокирующий, неблокирующий, асинхронный). Главное, что спрашивают: `FileChannel` всегда блокирующий, а перечисленные `SocketChannel`, `ServerSocketChannel` и `DatagramChannel` поддерживают `Selector`. В TCP/UDP-примерах используются интернет-сокеты (`INET` или `INET6`). С JDK 16 первые два класса также поддерживают Unix domain sockets на подходящих платформах. `AsynchronousSocketChannel` сообщает о завершении операции через `Future` или обработчик и не является `SelectableChannel`.

| Канал | Назначение | Блокирующий | Неблокирующий |
|---|---|---|---|
| `FileChannel` | Чтение/запись файлов, memory-mapping | Да | **Нет** |
| `SocketChannel` | TCP-клиент | Да | Да |
| `ServerSocketChannel` | TCP-сервер (accept) | Да | Да |
| `DatagramChannel` | UDP | Да | Да |
| `AsynchronousFileChannel` | Асинхронные файловые операции | — | Асинхронный |
| `AsynchronousSocketChannel` | Асинхронный TCP-клиент | — | Асинхронный |
| `Pipe.SourceChannel` / `Pipe.SinkChannel` | Межпоточная передача данных | Да | Да |

```java
// existingFile существует; loopbackServer уже слушает TCP.
try (FileChannel file = FileChannel.open(existingFile, StandardOpenOption.READ);
     SocketChannel socket = SocketChannel.open(loopbackServer);
     ServerSocketChannel listener = ServerSocketChannel.open();
     DatagramChannel datagram = DatagramChannel.open(StandardProtocolFamily.INET)) {
    // Четыре независимых ресурса для файлового I/O, TCP и UDP.
}
```

## Q12. (!) Как устроен `ByteBuffer`: `capacity`, `position`, `limit`, `mark`?

У `ByteBuffer` нет отдельных режимов «чтение» и «запись» — есть четыре указателя, и операции работают между `position` и `limit`. Понимание этих четырёх чисел снимает почти всю «магию» буферов. Всегда выполняется инвариант для позиции, предела и ёмкости; отметка может быть не задана:

```
Инвариант: 0 <= position <= limit <= capacity; если mark задан, 0 <= mark <= position
```

| Атрибут | Описание |
|---|---|
| `capacity` | Максимальный размер буфера (неизменяем после создания) |
| `position` | Текущая позиция для чтения или записи (следующий элемент) |
| `limit` | Граница, до которой можно читать или писать |
| `mark` | Сохранённая позиция для возврата через `reset()` |

```mermaid
graph LR
    subgraph "ByteBuffer после allocate(10)"
        direction LR
        P1["position=0"] --> L1["limit=10"] --> C1["capacity=10"]
    end
```

```mermaid
graph LR
    subgraph "ByteBuffer после записи 5 байт"
        direction LR
        P2["position=5"] --> L2["limit=10"] --> C2["capacity=10"]
    end
```

```mermaid
graph LR
    subgraph "ByteBuffer после flip()"
        direction LR
        P3["position=0"] --> L3["limit=5"] --> C3["capacity=10"]
    end
```

```java
ByteBuffer buffer = ByteBuffer.allocate(10); // capacity=10, position=0, limit=10

buffer.put((byte) 'H');  // position=1
buffer.put((byte) 'i');  // position=2

buffer.flip();            // position=0, limit=2  — готов к чтению

byte b1 = buffer.get();  // 'H', position=1
byte b2 = buffer.get();  // 'i', position=2

buffer.clear();           // position=0, limit=10 — готов к записи
```

## Q13. Что делают методы `flip()`, `clear()`, `compact()`, `rewind()` в `ByteBuffer`?

> [!quiz-input]
> ```text
> ByteBuffer на 10 байтов содержит Hello в UTF-8. После записи буфер
> переключили на чтение и забрали три байта: position=3, limit=5.
> Нужно дописать !, сохранив непрочитанные данные, а затем прочитать
> результат. Какие переходы выполняют эту задачу?
> ```

`flip()`, `clear()` и `rewind()` меняют состояние буфера без стирания данных. `compact()` переносит непрочитанный остаток в начало, поэтому копирует эти байты. Запомнить проще через сценарии: записал → `flip()` → прочитал → `clear()` (начать заново) или `compact()` (дописать к остатку).

**Самый частый баг:** забыть `flip()` после записи перед чтением — тогда `get()` может читать не ту область буфера или сразу упереться в `limit`.

| Метод | `position` | `limit` | Когда использовать |
|---|---|---|---|
| `flip()` | → 0 | → старый `position` | После записи, перед чтением |
| `clear()` | → 0 | → `capacity` | Перед новой записью (данные не стираются!) |
| `compact()` | → кол-во оставшихся | → `capacity` | Перенести непрочитанные данные в начало, продолжить запись |
| `rewind()` | → 0 | не меняется | Перечитать данные заново |

```java
ByteBuffer buffer = ByteBuffer.allocate(10);

// Запись в буфер
buffer.put("Hello".getBytes(StandardCharsets.UTF_8)); // position=5, limit=10

// Переключение в режим чтения
buffer.flip();                  // position=0, limit=5

// Читаем 3 байта
byte[] dst = new byte[3];
buffer.get(dst);                // position=3, limit=5

// compact(): оставшиеся 2 байта перемещаются в начало, можно дописывать
buffer.compact();               // position=2, limit=10
// буфер содержит: ['l', 'o', ?, ?, ...], position=2

// После compact дописываем данные и снова готовим к чтению
buffer.put((byte) '!');
buffer.flip();                 // position=0, limit=3
buffer.rewind();               // position=0, limit остаётся 3
```

Полученные после `compact()`, добавления `!` и `flip()` байты образуют `lo!`.

## Q14. (!) В чём разница между `direct buffer` и `heap buffer`?

> [!quiz-input]
> ```text
> Две реализации выделяют ByteBuffer по 1024 байта. Одна использует
> allocate, другая allocateDirect. Буферы участвуют в файловом I/O,
> а один из потребителей принимает только массив byte[]. Сравните
> место хранения, цену выделения, доступ к массиву и возможные копии.
> ```

Heap buffer хранит данные в Java heap, direct buffer — вне неё. Direct buffer может сократить копирование при I/O, но создание и доступ к нему могут стоить дороже. Выбор проверяют на конкретной нагрузке.

| Характеристика | `Heap Buffer` | `Direct Buffer` |
|---|---|---|
| Создание | `ByteBuffer.allocate(size)` | `ByteBuffer.allocateDirect(size)` |
| Расположение | В куче JVM | Во вне-кучевой памяти |
| Время жизни | Связано с доступностью объекта и массива | У `allocateDirect` нет API явного освобождения; момент освобождения нативной памяти не гарантирован |
| Скорость I/O | Может требовать промежуточного копирования | Может сократить число копирований; zero-copy не гарантирован |
| Скорость создания | Быстрое | Медленное |
| `isDirect()` | `false` | `true` |

```java
// Heap buffer — данные в куче JVM
ByteBuffer heapBuffer = ByteBuffer.allocate(1024);

// Direct buffer — данные в нативной памяти
ByteBuffer directBuffer = ByteBuffer.allocateDirect(1024);

System.out.println(heapBuffer.isDirect());  // false
System.out.println(directBuffer.isDirect()); // true
```

**Когда использовать `direct buffer`:**
- Долгоживущие буферы для интенсивного I/O (сетевые серверы)
- Передача данных в нативный код (JNI)
- `MappedByteBuffer` (всегда direct)

**Когда использовать `heap buffer`:**
- Короткоживущие операции
- Когда нужен доступ к внутреннему массиву (`array()`)
- Небольшие объёмы данных

Буфер от `allocateDirect` не предоставляет backing array. Для произвольного буфера сначала проверяют `hasArray()`: например, read-only heap view тоже может не давать доступ к массиву.

При частом I/O direct buffer может быть выгоден, но само наличие direct buffer не гарантирует отсутствие копирования или ускорение.

## Q15. Что такое `scatter/gather` операции в `NIO`?

Это чтение/запись через **массив буферов** вместо одного. Канал последовательно «разбрасывает» (scatter) входящие данные по нескольким буферам или «собирает» (gather) их из нескольких буферов в один поток.

**Scatter read** — чтение из одного канала в **несколько** буферов: данные сначала заполняют первый буфер до его `limit`, затем переливаются во второй и т.д.

**Gather write** — обратная операция: запись в один канал из **нескольких** буферов по порядку.

```java
// message.bin содержит одну бинарную запись известного размера:
// 128 байтов заголовка и 4096 байтов тела. out.bin отдельный файл.
ByteBuffer header = ByteBuffer.allocate(128);
ByteBuffer body = ByteBuffer.allocate(4096);
ByteBuffer[] buffers = {header, body};

try (FileChannel in = FileChannel.open(Path.of("message.bin"), StandardOpenOption.READ)) {
    while (header.hasRemaining() || body.hasRemaining()) {
        long count = in.read(buffers);
        if (count < 0) throw new EOFException("Неполная запись");
        if (count == 0) throw new IOException("Чтение без прогресса");
    }
}

header.flip();
body.flip();
try (FileChannel out = FileChannel.open(Path.of("out.bin"), StandardOpenOption.WRITE,
        StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
    while (header.hasRemaining() || body.hasRemaining()) {
        if (out.write(buffers) == 0) throw new IOException("Запись без прогресса");
    }
}
```

**Сценарий применения:** бинарный формат с фиксированным заголовком и размером записи, известным из контракта. Заголовок сразу попадает в свой буфер, тело – в свой, и парсер работает с ними отдельно, без ручной нарезки одного большого буфера.

## Q16. (!) Как работает механизм `Selector` в `Java NIO`?

> [!quiz-input]
> ```text
> Один цикл обслуживает TCP-слушатель и два неблокирующих соединения.
> У слушателя интерес к приёму, у обоих клиентов интерес к чтению.
> За один проход готовы приём нового клиента и чтение второго.
> Как цикл обнаружит и обработает обе готовности?
> ```

`Selector` — это мультиплексор: он позволяет потоку следить за множеством каналов и получать сведения об их готовности к чтению, записи или приёму соединения. Вместо «поток на соединение» получается «ограниченное число потоков на множество соединений» — это и есть паттерн **Reactor** (подробнее в [Design Patterns](../../design-patterns/design-patterns-interview.md)).

```mermaid
graph TD
    S[Selector] -->|мониторит| C1[SocketChannel 1]
    S -->|мониторит| C2[SocketChannel 2]
    S -->|мониторит| C3[SocketChannel 3]
    S -->|мониторит| SC[ServerSocketChannel]
    T[Один поток] --> S
```

Цикл работы (event loop):
1. создать `Selector` через `Selector.open()`;
2. зарегистрировать каналы (в неблокирующем режиме!) с интересующими операциями;
3. в цикле вызывать `selector.select()` — блокируется, пока хотя бы один канал не станет готов;
4. обработать готовые ключи из `selector.selectedKeys()`;
5. **обязательно** удалить обработанный ключ из набора — иначе он останется там и будет обработан повторно на следующей итерации.

```java
Selector selector = Selector.open();

ServerSocketChannel serverChannel = ServerSocketChannel.open();
serverChannel.bind(new InetSocketAddress(8080));
serverChannel.configureBlocking(false); // обязательно неблокирующий!

// Регистрация канала с интересующей операцией
serverChannel.register(selector, SelectionKey.OP_ACCEPT);

while (true) {
    int readyChannels = selector.select(); // блокируется до готовности
    if (readyChannels == 0) continue;

    Set<SelectionKey> selectedKeys = selector.selectedKeys();
    Iterator<SelectionKey> it = selectedKeys.iterator();

    while (it.hasNext()) {
        SelectionKey key = it.next();

        if (key.isAcceptable()) {
            // новое входящее соединение
        } else if (key.isReadable()) {
            // данные готовы для чтения
        } else if (key.isWritable()) {
            // канал готов для записи
        }

        it.remove(); // важно: удалить обработанный ключ!
    }
}
```

## Q17. Что такое `SelectionKey` и какие операции он поддерживает?

`SelectionKey` — это «токен регистрации» канала в селекторе. Он отвечает на два вопроса: какие операции нас интересуют (`interestOps`) и какие из них уже готовы (`readyOps`, проверяется методами `isReadable()`/`isWritable()`/`isAcceptable()`/`isConnectable()`). Дополнительно через `attach()` к ключу можно прицепить произвольный объект — обычно буфер или состояние соединения, чтобы не вести отдельную `Map<Channel, State>`.

Четыре поддерживаемые операции (битовые флаги, комбинируются через `|`):

| Операция | Константа | Для каких каналов |
|---|---|---|
| Accept | `SelectionKey.OP_ACCEPT` | `ServerSocketChannel` |
| Connect | `SelectionKey.OP_CONNECT` | `SocketChannel` |
| Read | `SelectionKey.OP_READ` | `SocketChannel`, `DatagramChannel`, `Pipe.SourceChannel` |
| Write | `SelectionKey.OP_WRITE` | `SocketChannel`, `DatagramChannel`, `Pipe.SinkChannel` |

```java
// Регистрация с несколькими операциями (побитовое ИЛИ)
SelectionKey key = channel.register(selector,
    SelectionKey.OP_READ | SelectionKey.OP_WRITE);

// Проверка готовности
if (key.isReadable()) { /* ... */ }
if (key.isWritable()) { /* ... */ }

// Attachment — хранение состояния для канала
ByteBuffer buffer = ByteBuffer.allocate(256);
key.attach(buffer);
ByteBuffer attached = (ByteBuffer) key.attachment();

// Изменение интересующих операций
key.interestOps(SelectionKey.OP_READ); // теперь только чтение
```

Для неблокирующего подключения `OP_CONNECT` означает, что пора вызвать `finishConnect()` для незавершённого `connect()`. При успехе можно сменить интерес на `OP_READ`. Вызов также может вернуть `false`, пока подключение не завершено, или бросить `IOException` при ошибке подключения.

## Q18. (!) Как реализовать неблокирующий сервер на `NIO`?

> [!quiz-input]
> ```text
> Сервер обслуживает один запрос на TCP-соединение. Кадр имеет длину
> 4 байта. В первом чтении получены 2 байта, во втором ещё 2.
> Клиент закрывает только свою выходную половину и продолжает читать.
> Ответ длиной 4 байта уже сформирован. В первом проходе после этого
> готово и чтение, и запись. Чтение возвращает -1, запись принимает
> 1 байт. Следующие две записи принимают 0 и 3 байта.
> Как обработать эти события, остаток ответа и остановку сервера?
> ```

Базовая схема: перевести `ServerSocketChannel` в неблокирующий режим, зарегистрировать `OP_ACCEPT`, принимать готовые соединения и регистрировать клиентов на `OP_READ`. При чтении `-1` означает конец входящего потока. Для ответа нужно сохранять непрочитанные и недописанные байты между событиями, а `OP_WRITE` включать только при наличии ожидающих данных. Иначе частичная запись в неблокирующий сокет потеряет ответ.

```java
// Члены класса. bound сообщает тестовому клиенту фактический адрес сервера.
private static final int FRAME_SIZE = 4;

private static final class Connection {
    final ByteBuffer input = ByteBuffer.allocate(FRAME_SIZE);
    ByteBuffer output;
    boolean requestRead;
    boolean inputEnded;
}

static void serve(Consumer<SocketAddress> bound) throws IOException {
    try (Selector selector = Selector.open();
         ServerSocketChannel server = ServerSocketChannel.open()) {
        server.bind(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0));
        server.configureBlocking(false);
        server.register(selector, SelectionKey.OP_ACCEPT);
        bound.accept(server.getLocalAddress());

        Set<SocketChannel> clients = new HashSet<>();
        try {
            while (!Thread.currentThread().isInterrupted()) {
                selector.select();
                var keys = selector.selectedKeys().iterator();
                while (keys.hasNext()) {
                    SelectionKey key = keys.next();
                    keys.remove();
                    if (!key.isValid()) continue;

                    if (key.isAcceptable()) {
                        SocketChannel client = server.accept();
                        if (client != null) {
                            clients.add(client);
                            try {
                                client.configureBlocking(false);
                                client.register(selector, SelectionKey.OP_READ, new Connection());
                            } catch (IOException failure) {
                                closeClient(clients, client);
                                System.err.println(failure);
                            }
                        }
                    } else {
                        SocketChannel client = (SocketChannel) key.channel();
                        try {
                            advance(client, key, (Connection) key.attachment());
                        } catch (IOException failure) {
                            closeClient(clients, client);
                            System.err.println(failure);
                            continue;
                        }
                        if (key.interestOps() == 0) closeClient(clients, client);
                    }
                }
            }
        } finally {
            for (SocketChannel client : List.copyOf(clients)) closeClient(clients, client);
        }
    }
}

static void advance(ByteChannel client, SelectionKey key, Connection state) throws IOException {
    if (key.isReadable() && !state.inputEnded) {
        int count = client.read(state.input);
        if (count > 0 && state.requestRead) throw new IOException("Лишние байты");
        if (count < 0) {
            if (!state.requestRead) throw new EOFException("Неполный кадр");
            state.inputEnded = true;
        } else if (!state.requestRead && !state.input.hasRemaining()) {
            state.input.flip();
            int value = state.input.getInt();
            state.input.clear(); // свободное место для проверки EOF или лишних байтов
            state.output = ByteBuffer.allocate(FRAME_SIZE).putInt(value);
            state.output.flip();
            state.requestRead = true;
        }
    }

    if (key.isWritable() && state.output != null) {
        client.write(state.output); // position сохраняется даже при частичной записи
        if (!state.output.hasRemaining()) state.output = null;
    }

    int interest = state.inputEnded ? 0 : SelectionKey.OP_READ;
    if (state.output != null) interest |= SelectionKey.OP_WRITE;
    key.interestOps(interest);
}

static void closeClient(Set<SocketChannel> clients, SocketChannel client) {
    clients.remove(client);
    try {
        client.close();
    } catch (IOException failure) {
        System.err.println(failure);
    }
}
```

Учебный протокол принимает один кадр из четырёх байтов на соединение и возвращает его как эхо. Входной буфер сохраняет позицию между чтениями. После полного кадра он снова доступен для определения EOF или лишних байтов. Для переменной длины сначала проверяют длину против настроенного максимума, затем накапливают кадр. Когда буфер может содержать начало следующего кадра, `compact()` сохраняет этот остаток.

В первом проходе с обеими готовностями чтение даёт EOF, а запись принимает один байт. Сервер снимает `OP_READ` и оставляет `OP_WRITE` для оставшихся трёх байтов. Готовность к чтению и к записи проверяется двумя отдельными условиями. Нулевая запись сохраняет позицию и интерес к записи. После EOF и полного ответа маска становится нулевой, тогда цикл закрывает клиента. EOF внутри неполного кадра завершает соединение с ошибкой протокола. При остановке цикл явно закрывает принятые сокеты: `Selector.close()` только отменяет регистрации. Сигнал остановки в примере подаётся прерыванием потока; для собственного флага понадобится разбудить `select()` через `wakeup()`.

Для постоянного соединения с несколькими запросами нужен ограниченный буфер или очередь ответов и политика backpressure. Например, при достижении лимита ожидающих байтов сервер временно снимает `OP_READ` и возвращает его после освобождения места.

В сложных серверах готовые библиотеки вроде Netty помогают управлять состоянием соединений, частичными операциями и закрытием ресурсов. Подробнее в [Java Concurrency](java-concurrency-interview.md).

## Q19. (!) Что такое `NIO.2` и чем он отличается от классического `NIO`?

> [!quiz-input]
> ```text
> Приложение использует ByteBuffer и Selector. После перехода с Java 6
> на Java 7 ему нужны наблюдение за каталогом, обход дерева с обработкой
> ошибок и файловое чтение с уведомлением о завершении. Какие API
> добавились при переходе, а какие остаются у исходного сетевого кода?
> ```

`NIO.2` появился в Java 7 и добавил файловый API `java.nio.file` и асинхронные каналы из `java.nio.channels`. Он дополняет классический `NIO`. Если оригинальный `NIO` дал низкоуровневые каналы, буферы и селекторы, то `NIO.2` решает другую задачу — удобную работу с файлами и каталогами, предлагая `Path` и `Files` для операций, которые прежде выполняли через `java.io.File`.

| | Классический `NIO` (Java 1.4) | `NIO.2` (Java 7) |
|---|---|---|
| Пакет | `java.nio`, `java.nio.channels` | `java.nio.file` и асинхронные каналы в `java.nio.channels` |
| Фокус | Каналы, буферы, селекторы | Файловые операции |
| Ключевые классы | `Channel`, `Buffer`, `Selector` | `Path`, `Files`, `FileSystem` |
| Пример альтернативы | Сетевые каналы наряду с `java.net.Socket` | `Path` и `Files` наряду с `java.io.File` |
| Асинхронность | Неблокирующий I/O через `Selector` | `AsynchronousFileChannel`, `AsynchronousSocketChannel` |
| Дополнительно | — | `WatchService`, `FileVisitor`, атрибуты файлов |

```java
// NIO.2 предлагает Path и Files для работы с файлами
// Старый способ
File file = new File("/path/to/file.txt");
boolean exists = file.exists();

// Новый способ (NIO.2)
Path path = Path.of("/path/to/file.txt");
boolean exists2 = Files.exists(path);
```

**Что важно сказать на собеседовании:** «NIO» и «NIO.2» — это разные слои, а не версии одного. `NIO.2` не отменяет `Channel`/`Selector`, а добавляет к ним `Path`, `Files`, `WatchService`, `FileVisitor`, атрибуты файлов и асинхронные каналы.

## Q20. Как работать с `Path` и `Paths`?

`Path` – интерфейс, представляющий путь в файловой системе. Он часто удобнее `java.io.File` для новых файловых операций. Важно: `Path` описывает путь. Для чтения и проверки свойств файла обычно используют `Files`. `Paths.get(...)` доступен с Java 7, а `Path.of(...)` – с Java 11; оба создают `Path`.

Методы вроде `resolve()` и `normalize()` работают с компонентами пути. Вызов `toRealPath()` обращается к файловой системе:

```java
// Создание Path
Path p1 = Path.of("/Users/dev/file.txt");         // Java 11+
Path p2 = Path.of("src", "main", "java");          // из частей
Path p3 = Paths.get("/Users/dev/file.txt");         // до Java 11
Path p4 = Path.of(URI.create("file:///tmp/test"));  // из URI

// Основные операции
Path fileName = p1.getFileName();     // file.txt
Path parent = p1.getParent();         // /Users/dev
Path root = p1.getRoot();             // /
int nameCount = p1.getNameCount();    // 3

// Разрешение путей
Path base = Path.of("/Users/dev");
Path resolved = base.resolve("projects/app"); // /Users/dev/projects/app

// Относительный путь
Path from = Path.of("/a/b");
Path to = Path.of("/a/c/d");
Path relative = from.relativize(to); // ../c/d

// Нормализация
Path messy = Path.of("/a/b/../c/./d");
Path clean = messy.normalize(); // /a/c/d

// Реальный путь (разрешение символических ссылок)
Path real = p1.toRealPath(); // требует, чтобы p1 существовал
```

## Q21. Какие основные операции предоставляет класс `Files`?

> [!quiz-input]
> ```text
> Есть исходный UTF-8 файл source.txt. Для обработки журнала нужны строки
> по мере чтения, а для результата нужно создать отсутствующие каталоги
> a/b/c. Затем требуется узнать размер итогового файла. Какие операции
> применить и где закончится владение ресурсом чтения?
> ```

`Files` – утилитный класс, который выполняет все реальные операции с файлами: проверки, чтение, запись, создание, чтение атрибутов. В отличие от `Path` (чисто описание пути) именно `Files` обращается к диску. Большинство операций делегируется связанному провайдеру файловой системы. Ключевые группы методов:

```java
// example.txt существует; created.txt и newDir ещё не созданы.
Path path = Path.of("example.txt");

// Проверки
boolean exists = Files.exists(path);
boolean isDir = Files.isDirectory(path);
boolean isRegular = Files.isRegularFile(path);
boolean isReadable = Files.isReadable(path);

// Чтение
byte[] bytes = Files.readAllBytes(path);
List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
String content = Files.readString(path); // Java 11+
try (Stream<String> lineStream = Files.lines(path)) {
    lineStream.forEach(System.out::println);
}

// Запись
Files.write(path, bytes);
Files.writeString(path, "содержимое"); // Java 11+
Files.write(path, lines, StandardCharsets.UTF_8,
    StandardOpenOption.CREATE, StandardOpenOption.APPEND);

// Создание
Files.createFile(Path.of("created.txt"));
Files.createDirectory(Path.of("newDir"));
Files.createDirectories(Path.of("a/b/c")); // рекурсивно
Path temp = Files.createTempFile("prefix", ".tmp");

// Атрибуты
long size = Files.size(path);
FileTime modified = Files.getLastModifiedTime(path);
```

## Q22. Как копировать, перемещать и удалять файлы через `NIO.2`?

Все три операции — статические методы `Files`: `copy()`, `move()`, `delete()`. Их поведение настраивается опциями: `REPLACE_EXISTING` (перезаписать), `ATOMIC_MOVE` (атомарное перемещение), `COPY_ATTRIBUTES` (сохранить метаданные). Удаление есть в двух вариантах: `delete()` бросает исключение при отсутствии файла, `deleteIfExists()` — нет.

```java
Path src = Path.of("source.txt");
Path dst = Path.of("target.txt");

// Копирование
Files.copy(src, dst);
Files.copy(src, dst, StandardCopyOption.REPLACE_EXISTING);
Files.copy(src, Path.of("target-with-attributes.txt"), StandardCopyOption.COPY_ATTRIBUTES);

// Копирование из/в поток
try (InputStream in = Files.newInputStream(src)) {
    Files.copy(in, dst, StandardCopyOption.REPLACE_EXISTING);
}
try (OutputStream out = Files.newOutputStream(dst)) {
    Files.copy(src, out);
}

// Запрос атомарного перемещения: поддержку определяет FileSystem-провайдер
// config.next и config.yml на одном провайдере; config.yml ещё нет.
Files.move(Path.of("config.next"), Path.of("config.yml"), StandardCopyOption.ATOMIC_MOVE);

// Удаление
Files.delete(dst);              // файл существует после copy
Files.deleteIfExists(dst);      // возвращает false, если файла уже нет

// Рекурсивное удаление каталога
Files.walkFileTree(Path.of("obsolete"), new SimpleFileVisitor<>() {
    @Override
    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
        Files.delete(file);
        return FileVisitResult.CONTINUE;
    }
    @Override
    public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
        if (exc != null) throw exc;
        Files.delete(dir);
        return FileVisitResult.CONTINUE;
    }
});
```

**Подводный камень:** `Files.delete()` удаляет только пустой каталог (иначе `DirectoryNotEmptyException`). Поэтому для рекурсивного удаления каталог обходят через `walkFileTree`, удаляя сначала все файлы (`visitFile`), а сам каталог — после выхода из него (`postVisitDirectory`), когда он уже пуст.

Для примера нужны существующие `source.txt`, `config.next` и каталог `obsolete`. При успешном `ATOMIC_MOVE` готовый файл появляется под новым именем атомарно. При отсутствии поддержки возможен `AtomicMoveNotSupportedException`. Если целевое имя уже существует, поведение при `ATOMIC_MOVE` зависит от реализации: она может заменить файл или отклонить операцию. Пример показывает переключение имени, а гарантии пережить сбой питания требуют отдельного протокола записи.

## Q23. Что такое `FileVisitor` и как обходить дерево каталогов?

`FileVisitor<Path>` — интерфейс-обработчик для рекурсивного обхода дерева каталогов. `Files.walkFileTree()` сам спускается по дереву и вызывает коллбэки visitor'а на каждый файл и каталог — вам остаётся написать только логику обработки. На практике наследуют `SimpleFileVisitor`, переопределяя нужные методы.

Когда не нужен полный контроль над обходом, проще взять стримовые `Files.walk()` / `Files.find()` — они возвращают `Stream<Path>`, который удобно фильтровать.

```java
// Поиск всех .java файлов
List<Path> javaFiles = new ArrayList<>();

Files.walkFileTree(Path.of("src"), new SimpleFileVisitor<>() {
    @Override
    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
        if (file.toString().endsWith(".java")) {
            javaFiles.add(file);
        }
        return FileVisitResult.CONTINUE;
    }
});

// Files.walk доступен с Java 8. Весь пример использует JDK 16+ (Stream.toList).
try (Stream<Path> paths = Files.walk(Path.of("src"))) {
    List<Path> result = paths
        .filter(p -> p.toString().endsWith(".java"))
        .toList();
}

// Files.find() — с фильтрацией по атрибутам
try (Stream<Path> paths = Files.find(Path.of("src"), 10,
        (path, attrs) -> attrs.isRegularFile() && path.toString().endsWith(".java"))) {
    paths.forEach(System.out::println);
}
```

Четыре коллбэка `FileVisitor` (для каждого элемента вызывается подходящий; при ошибке вместо `visitFile` вызывается `visitFileFailed`):
- `preVisitDirectory()` — перед входом в каталог (здесь можно вернуть `SKIP_SUBTREE`, чтобы не заходить внутрь);
- `visitFile()` — на каждый файл внутри;
- `visitFileFailed()` — если файл не удалось прочитать (нет прав, удалён в процессе);
- `postVisitDirectory()` — после выхода из каталога, когда все его файлы уже обработаны.

## Q24. Что такое `WatchService` и как отслеживать изменения файлов?

`WatchService` (NIO.2, Java 7) — встроенный механизм слежения за изменениями в каталоге: создание, удаление, изменение файлов. Конкретный способ получения событий зависит от провайдера и платформы; не стоит предполагать фиксированную задержку или отсутствие polling. Схема использования: зарегистрировать каталог на нужные виды событий, в цикле забирать `WatchKey` через `take()` и после обработки обязательно вызывать `key.reset()`.

```java
// Настроенные каталоги существуют, принадлежат одному провайдеру.
try (WatchService watch = directories.getFirst().getFileSystem().newWatchService()) {
    for (Path dir : directories) {
        dir.register(watch, StandardWatchEventKinds.ENTRY_CREATE,
                StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY);
        reconcileDirectory(dir);
    }

    int activeRegistrations = directories.size(); // без повторяющихся каталогов
    while (activeRegistrations > 0) {
        WatchKey key = watch.take();
        Path dir = (Path) key.watchable();
        for (WatchEvent<?> event : key.pollEvents()) {
            if (event.kind() == StandardWatchEventKinds.OVERFLOW) {
                reconcileDirectory(dir);
            } else {
                reconcileFile(dir.resolve((Path) event.context()));
            }
        }
        if (!key.reset()) activeRegistrations--;
    }
}
```

Листинг использует JDK 21 для `List.getFirst()`. `reconcileDirectory` сравнивает список опубликованных файлов с загруженным состоянием и учитывает удаления; `reconcileFile` перечитывает текущее состояние одного имени. Событие служит сигналом к сверке. Для hot reload договоритесь о публикации: писатель закрывает временный файл, затем атомарно переносит его на финальное имя при поддержке провайдера. Обработчик игнорирует временные имена и активирует только успешно прочитанную и проверенную конфигурацию. При `OVERFLOW` он сверяет весь каталог: список потерянных событий неизвестен.

**Сценарии применения:**
- горячая перезагрузка конфигурации (property reload);
- мониторинг «входящей» папки для обработки появляющихся файлов;
- синхронизация каталогов;
- автоматическая пересборка при изменении исходников (как в IDE).

**Подводный камень:** `WatchService` следит за зарегистрированным каталогом, а не за всем деревом автоматически. Чтобы наблюдать за вложенными папками, нужно регистрировать каждый подкаталог отдельно (и регистрировать новые подкаталоги при их появлении).

## Q25. Как работает `FileChannel` и чем он отличается от потоков?

`FileChannel` — файловый канал NIO с позиционным доступом, отображением участка файла в память, файловыми блокировками и передачей между каналами. Поток (`FileInputStream`) обычно читают последовательно; канал позволяет прыгать по файлу и работает на более низком уровне. При этом `FileChannel` нельзя перевести в неблокирующий режим `SelectableChannel`.

Чем `FileChannel` богаче потоков:

| Возможность | `FileInputStream` | `FileChannel` |
|---|---|---|
| Произвольный доступ | Нет (только последовательный) | Да (`position(long)`) |
| Memory-mapping | Нет | Да (`map()`) |
| Блокировка файла | Нет | Да (`lock()`, `tryLock()`) |
| `transferTo/From` | Нет | Да; оптимизация передачи зависит от реализации |
| Scatter/Gather | Нет | Да |

```java
try (FileChannel channel = FileChannel.open(Path.of("data.bin"),
        StandardOpenOption.READ, StandardOpenOption.WRITE)) {

    // Произвольный доступ
    channel.position(100); // перемещаемся на 100-й байт

    ByteBuffer buffer = ByteBuffer.allocate(256);
    channel.read(buffer);

    // Размер файла
    long size = channel.size();

    // Усечение файла
    channel.truncate(1024);

    // Принудительная запись изменений
    channel.force(true); // включая метаданные

    // Блокировка файла (для координации между процессами)
    try (FileLock lock = channel.lock()) {
        // Операция под блокировкой всей области по общему протоколу процессов.
    }
}
```

`FileLock` относится к диапазону байтов. Вызов `lock()` без аргументов запрашивает эксклюзивную блокировку всей области файла. При advisory locks другой процесс всё ещё может писать в эту область, если игнорирует протокол. Блокировки удерживаются от имени JVM. Для координации потоков одной JVM нужна отдельная синхронизация.

## Q26. (!) Как использовать `Memory-mapped` files (`MappedByteBuffer`)?

`MappedByteBuffer` — это файл (или его участок), **отображённый прямо в адресное пространство процесса**. Работаешь с ним как с обычным `ByteBuffer` в памяти, а операционная система сама подгружает нужные страницы файла с диска по обращению и сбрасывает изменения обратно. Никакого явного `read()`/`write()` — чтение и запись превращаются в обращения к памяти. Такой подход может быть полезен для больших файлов с частым произвольным доступом, но стоимость отображения и освобождения зависит от ОС.

Получают его через `channel.map(mode, offset, size)`:

```java
try (FileChannel channel = FileChannel.open(Path.of("large-file.dat"),
        StandardOpenOption.READ, StandardOpenOption.WRITE)) {

    if (channel.size() == 0) throw new IOException("Пустой файл");

    // Отображение первых максимум 1 МБ файла
    MappedByteBuffer mappedBuffer = channel.map(
        FileChannel.MapMode.READ_WRITE,  // режим
        0,                                // начало (offset)
        Math.min(channel.size(), 1024 * 1024) // размер
    );

    // Чтение — как обычный ByteBuffer
    byte firstByte = mappedBuffer.get(0);

    // Запись
    mappedBuffer.put(0, (byte) 0xFF);

    // Принудительная запись изменений
    mappedBuffer.force();
}
```

Режимы отображения:
- `READ_ONLY` — только чтение, попытка записи → `ReadOnlyBufferException`
- `READ_WRITE` — чтение и запись, изменения отражаются в файле
- `PRIVATE` — copy-on-write, изменения видны только этому буферу

**Когда использовать:**
- Большие файлы с частым произвольным доступом (индексы, базы данных)
- Межпроцессное взаимодействие через общий файл
- Для маленьких файлов маппинг обычно не окупается; проверяйте измерением

Классическая перегрузка возвращает `MappedByteBuffer`. Размер одного такого отображения ограничен `Integer.MAX_VALUE`, а закрытие `FileChannel` не завершает время жизни отображения. При строгом бюджете активных окон в JDK 22+ можно использовать перегрузку с `Arena` и `MemorySegment`. Для произвольной реализации `FileChannel` операция необязательна и может бросить `UnsupportedOperationException`.

```java
// file существует и содержит хотя бы один байт.
try (FileChannel channel = FileChannel.open(file, StandardOpenOption.READ);
     Arena arena = Arena.ofConfined()) {
    long length = Math.min(channel.size(), 1024L * 1024);
    MemorySegment window = channel.map(FileChannel.MapMode.READ_ONLY, 0, length, arena);
    byte first = window.get(ValueLayout.JAVA_BYTE, 0);
} // закрытие arena завершает время жизни window
```

## Q27. Что такое `transferTo()` / `transferFrom()` в `FileChannel`?

Это методы передачи данных между `FileChannel` и другим подходящим каналом. Реализация может использовать оптимизированный путь без промежуточного пользовательского буфера. `transferTo()` шлёт данные из текущего канала в целевой, `transferFrom()` — наоборот. Публичный API не гарантирует конкретный системный вызов и число копирований. Вызов может передать меньше запрошенного, поэтому результат проверяют и при необходимости повторяют.

```java
// Передача файла через transferTo; проверяем частичный результат
try (FileChannel src = FileChannel.open(Path.of("source.dat"), StandardOpenOption.READ);
     FileChannel dst = FileChannel.open(Path.of("target.dat"),
         StandardOpenOption.WRITE, StandardOpenOption.CREATE,
         StandardOpenOption.TRUNCATE_EXISTING)) {

    long position = 0;
    while (position < src.size()) {
        long transferred = src.transferTo(position, src.size() - position, dst);
        if (transferred == 0) throw new IOException("Передача не продвигается");
        position += transferred;
    }
    // Или наоборот:
    // dst.transferFrom(src, 0, src.size());
}
```

```mermaid
graph LR
    subgraph "Обычное копирование"
        A1[Файл] -->|read| B1[Kernel Buffer]
        B1 -->|copy| C1[User Buffer]
        C1 -->|copy| D1[Kernel Buffer]
        D1 -->|write| E1[Файл]
    end
```

```mermaid
graph LR
    subgraph "Zero-copy transferTo"
        A2[Файл] -->|возможная оптимизация ОС| B2[Kernel Buffer]
        B2 -->|передача без user-space буфера| C2[Целевой канал]
    end
```

Диаграмма показывает возможную оптимизацию, а не гарантированный путь `transferTo()` на всех ОС и провайдерах.

## Q28. Как обрабатывать большие файлы, не загружая их целиком в память?

`Files.readAllBytes()` требует один массив для всего файла. Успех зависит от допустимого размера массива и доступной памяти, а для файла, который не помещается в один массив, операция может завершиться `OutOfMemoryError`. Построчное чтение и отображение по окнам ограничивают объём данных одного шага. Память зависит от размера строки или окна и от накопления результатов. Выбор зависит от типа данных:

- **текст построчно** → `Files.lines()` (ленивый стрим) или `BufferedReader`;
- **бинарные данные порциями** → `FileChannel` + переиспользуемый `ByteBuffer`;
- **произвольный доступ к участкам большого файла** → `MappedByteBuffer` по окнам.

```java
Path largePath = Path.of("huge-file.log");

// 1. Ленивое чтение строк без накопления результата
try (Stream<String> lines = Files.lines(largePath, StandardCharsets.UTF_8)) {
    long errorCount = lines
        .filter(line -> line.contains("ERROR"))
        .count();
}

// 2. BufferedReader с буфером (классический подход)
try (BufferedReader reader = Files.newBufferedReader(largePath)) {
    String line;
    while ((line = reader.readLine()) != null) {
        // обработка по строкам
    }
}

// 3. FileChannel с ByteBuffer (бинарные данные)
try (FileChannel channel = FileChannel.open(largePath, StandardOpenOption.READ)) {
    ByteBuffer buffer = ByteBuffer.allocateDirect(64 * 1024); // 64 КБ
    while (channel.read(buffer) != -1) {
        buffer.flip();
        processBuffer(buffer); // обработка порции
        buffer.clear();
    }
}

// 4. MappedByteBuffer с окном (произвольный доступ к частям)
try (FileChannel channel = FileChannel.open(largePath, StandardOpenOption.READ)) {
    long fileSize = channel.size();
    long chunkSize = 64 * 1024 * 1024; // 64 МБ за раз
    for (long offset = 0; offset < fileSize; offset += chunkSize) {
        long size = Math.min(chunkSize, fileSize - offset);
        MappedByteBuffer mapped = channel.map(FileChannel.MapMode.READ_ONLY, offset, size);
        processBuffer(mapped);
    }
}
```

Окна `MappedByteBuffer` могут оставаться отображёнными до сборки мусора, поэтому при строгом лимите адресного пространства учитывают срок их жизни. Для `Stream<String>` см. [Java Stream API](java-stream-interview.md).

## Q29. (!) Что такое `AsynchronousFileChannel` и как он работает?

`AsynchronousFileChannel` (NIO.2, Java 7) — асинхронный канал для файлов: вызов `read()`/`write()` сразу возвращает управление, а выполнение и уведомление о результате организует провайдер канала. Конкретный механизм зависит от реализации. Результат вы получаете одним из двух способов: либо через `Future` (запросить позже методом `get()`), либо через `CompletionHandler` (коллбэк вызовется по завершении). Это отличается от неблокирующего `SocketChannel`: там нужен `Selector` и event loop, а здесь API сообщает о завершении через `Future` или обработчик.

```java
// Future: этот блок владеет каналом и буфером, data.txt существует.
try (AsynchronousFileChannel channel =
        AsynchronousFileChannel.open(Path.of("data.txt"), StandardOpenOption.READ)) {
    ByteBuffer buffer = ByteBuffer.allocate(1024);
    Future<Integer> read = channel.read(buffer, 0);
    Path output = Path.of("output.txt"); // подготовка пути не трогает buffer
    int count = read.get();
    buffer.flip();
    System.out.printf("Результат чтения: %d, путь записи: %s%n", count, output);
}
```

Чтение через обработчик с отдельным буфером показано в Q31. Значение `-1` означает EOF. Результат положительного чтения может покрывать только часть запрошенного диапазона.

Асинхронная запись с последовательным ожиданием результата каждой порции. Листинг явно усекает целевой файл перед записью. Для сохранения старой версии при сбое сначала полностью записывают временный файл и затем публикуют его по правилам целевой файловой системы.

```java
ByteBuffer data = ByteBuffer.wrap("Асинхронная запись".getBytes(StandardCharsets.UTF_8));
try (AsynchronousFileChannel channel = AsynchronousFileChannel.open(Path.of("output.txt"),
        StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
    long offset = 0;
    while (data.hasRemaining()) {
        int written = channel.write(data, offset).get();
        if (written <= 0) throw new IOException("Запись без прогресса");
        offset += written;
    }
}
```

## Q30. Что такое `AsynchronousSocketChannel` и `AsynchronousServerSocketChannel`?

> [!quiz-input]
> ```text
> На серверном канале уже запущен асинхронный accept. Этот запрос приёма
> успешно завершился: приложение получило один клиентский канал.
> Обработка этого клиента может занять несколько сетевых операций.
> Как продолжать принимать новые соединения и независимо обслуживать клиента?
> ```

Это асинхронные аналоги `SocketChannel` и `ServerSocketChannel` из NIO.2. Они позволяют писать сетевые серверы **без ручного `Selector` и event loop**: вместо опроса готовности каналов вы передаёте `CompletionHandler`, и JDK сам вызовет `completed()`, когда соединение принято или данные прочитаны. Обработчики исполняются потоками группы асинхронных каналов; детали I/O зависят от реализации. `AsynchronousServerSocketChannel.accept()` и операции клиентского `AsynchronousSocketChannel` доступны через `Future` или `CompletionHandler`. Типичный приём — в обработчике результата вызвать `server.accept(null, this)`, чтобы продолжить принимать следующие соединения:

```java
// Схема приёма; handleClient запускает обработку принятого канала.
AsynchronousServerSocketChannel server =
    AsynchronousServerSocketChannel.open().bind(new InetSocketAddress(8080));

server.accept(null, new CompletionHandler<AsynchronousSocketChannel, Void>() {
    @Override
    public void completed(AsynchronousSocketChannel client, Void attachment) {
        server.accept(null, this); // следующий accept запускают отдельно
        handleClient(client);       // чтение/запись и закрытие клиента — в обработчике
    }

    @Override
    public void failed(Throwable error, Void attachment) {
        handleAcceptFailure(error); // решение о повторе или остановке сервера
    }
});
```

Здесь `handleClient` и `handleAcceptFailure` обозначают методы приложения. Сам обработчик не должен надолго занимать поток группы асинхронных каналов; запись тоже может завершиться частично и требует проверки результата.

**Компромисс vs `Selector`:** коллбэки избавляют от ручного event loop и читаются проще на старте, но при цепочках операций (принять → прочитать → записать → снова прочитать) превращаются во вложенные обработчики — тот самый callback hell. Поэтому в продакшене высоконагруженные серверы чаще строят на `Netty` поверх `Selector`, а не на голом асинхронном канале.

## Q31. В чём разница между `Future` и `CompletionHandler` в асинхронных каналах?

Это два способа получить результат асинхронной операции. `Future` — модель «спросить позже»: вы запускаете операцию, а потом сами зовёте `get()` (который заблокирует поток) или опрашиваете `isDone()`. `CompletionHandler` — модель «уведомить меня»: операция сама вызовет ваш коллбэк `completed()` или `failed()`, без необходимости вызывать `get()`. Обработчик может выполниться и в инициирующем потоке, если операция завершилась сразу; блокировка внутри самого обработчика остаётся ответственностью приложения.

| | `Future<Integer>` | `CompletionHandler<Integer, A>` |
|---|---|---|
| Стиль | Опрос завершения или ожидание через `get()` | Уведомление через callback |
| Блокировка | `get()` может блокировать | Для получения результата ожидать через `get()` не нужно |
| Обработка ошибок | `ExecutionException` при `get()` | Метод `failed()` |
| Состояние | Можно проверить `isDone()` | Передаётся через attachment |
| Композиция | Нет встроенной | Через вложенные коллбэки |

```java
// Методы класса. readLater создаёт канал и передаёт владение обработчику.
static CompletableFuture<Integer> readLater(Path path) throws IOException {
    ByteBuffer buffer = ByteBuffer.allocate(4096);
    CompletableFuture<Integer> result = new CompletableFuture<>();
    AsynchronousFileChannel channel = AsynchronousFileChannel.open(path, StandardOpenOption.READ);
    try {
        channel.read(buffer, 0, buffer, new CompletionHandler<Integer, ByteBuffer>() {
            @Override
            public void completed(Integer count, ByteBuffer bytes) {
                bytes.flip();
                finishRead(channel, result, count, null);
            }

            @Override
            public void failed(Throwable failure, ByteBuffer bytes) {
                finishRead(channel, result, null, failure);
            }
        });
    } catch (RuntimeException | Error failure) {
        finishRead(channel, result, null, failure);
        throw failure;
    }
    return result;
}

static void finishRead(AsynchronousFileChannel channel, CompletableFuture<Integer> result,
        Integer count, Throwable failure) {
    try {
        channel.close();
    } catch (IOException closeFailure) {
        if (failure == null) failure = closeFailure;
        else if (failure != closeFailure) failure.addSuppressed(closeFailure);
    }
    if (failure == null) result.complete(count);
    else result.completeExceptionally(failure);
}
```

Пример с одним `Future.get()` после независимой работы есть в Q29. В примере с обработчиком канал закрывается до передачи результата вызывающему коду, в том числе если чтение завершилось ошибкой или постановка операции бросила исключение. Когда обработчик передаёт сами данные, их следует читать после завершения операции и в пределах области после `flip()`. Отмена возвращённого `CompletableFuture` в этом адаптере не отменяет операцию канала.

Выбор зависит от продолжения работы: обработчик удобен, когда результат должен запустить следующий шаг без `get()`, а `Future` — когда вызывающий код может позже проверить результат или подождать. Канал и буферы закрывают или переиспользуют только после завершения операции.

## Q32. Как работает кодировка при чтении/записи текста (`Charset`)?

`Charset` — это таблица соответствия между байтами на диске и символами в памяти. На диске и в сети текст всегда живёт байтами, а в Java — `char`'ами; кодировка задаёт, как одно превращается в другое. Если при записи и чтении выбраны разные кодировки, появляются «кракозябры» — байты декодируются по неверной таблице.

```java
// Стандартные кодировки (не бросают исключений)
Charset utf8 = StandardCharsets.UTF_8;
Charset latin1 = StandardCharsets.ISO_8859_1;
Charset utf16 = StandardCharsets.UTF_16;

// По имени (может бросить UnsupportedCharsetException)
Charset windows1251 = Charset.forName("Windows-1251");

// Кодирование / декодирование
String text = "Привет";
byte[] bytes = text.getBytes(utf8);
String decoded = new String(bytes, utf8);

// Чтение файла с кодировкой
List<String> lines = Files.readAllLines(path, utf8);
String content = Files.readString(path, utf8);

// Запись с кодировкой
Files.writeString(path, "текст", utf8);

// Мост байты→символы с явной кодировкой (Java IO)
try (BufferedReader reader = new BufferedReader(
        new InputStreamReader(new FileInputStream("file.txt"), utf8))) {
    // ...
}
```

Важно: **всегда** указывайте кодировку явно. В JDK 18+ стандартная кодировка по умолчанию — UTF-8, но настройки совместимости и старые версии Java могут дать другой результат; формат внешних данных лучше задавать явно. Подробнее о `String` см. [Java String](java-string-interview.md).

## Q33. Какие классы используются для сериализации и десериализации объектов?

> [!quiz-input]
> ```text
> Доверенный объект Java содержит name и transient-поле password.
> Класс реализует Serializable и объявляет serialVersionUID.
> Нужно записать объект в файл и позже прочитать его той же версией
> класса с обычной сериализацией Java. Какие классы участвуют
> и какая информация вернётся после чтения?
> ```

Ядро штатной сериализации — пара `ObjectOutputStream` (объект → байты) и `ObjectInputStream` (байты → объект). Сериализуемый класс обязан реализовать маркерный интерфейс `Serializable`. На практике эти потоки оборачивают в `Buffered*` поверх файлового потока. Подробнее см. [Java Serialization](java-serialization-interview.md).

```java
// Сериализация
public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private transient String password; // не сериализуется
    public User(String name) { this.name = name; }
}

// Запись объекта
try (ObjectOutputStream oos = new ObjectOutputStream(
        new BufferedOutputStream(new FileOutputStream("users.ser")))) {
    oos.writeObject(new User("Alice"));
}

// Чтение объекта
try (ObjectInputStream ois = new ObjectInputStream(
        new BufferedInputStream(new FileInputStream("users.ser")))) {
    User user = (User) ois.readObject();
}
```

Ключевые моменты для собеседования:
- Сериализуемый класс реализует `Serializable` (маркерный интерфейс)
- `serialVersionUID` — версия сериализации, при несовпадении → `InvalidClassException`
- `transient` — поле не сериализуется
- `Externalizable` — полный контроль через `writeExternal()`/`readExternal()`
- Десериализация недоверенных байтов опасна; применяют фильтрацию допустимых классов и проверяют, подходит ли формат с явной схемой для конкретного контракта

## Q34. Какие классы используются для работы с архивами (`ZIP`, `GZIP`)?

Архивы — это потоки-декораторы из `java.util.zip`. `ZipOutputStream`/`ZipInputStream` работают с многофайловым ZIP-контейнером (каждый файл — `ZipEntry`), а `GZIPOutputStream`/`GZIPInputStream` сжимают **один** поток без понятия «файлов внутри». Их надевают поверх обычных файловых потоков. Отдельно стоит NIO.2-подход: ZIP можно открыть как `FileSystem` и работать с его содержимым через привычный `Files`.

```java
// Создание ZIP-архива
try (ZipOutputStream zos = new ZipOutputStream(
        new BufferedOutputStream(new FileOutputStream("archive.zip")))) {
    // Добавление файла в архив
    ZipEntry entry = new ZipEntry("document.txt");
    zos.putNextEntry(entry);
    zos.write("Содержимое файла".getBytes(StandardCharsets.UTF_8));
    zos.closeEntry();
}

// Чтение ZIP-архива
try (ZipInputStream zis = new ZipInputStream(
        new BufferedInputStream(new FileInputStream("archive.zip")))) {
    ZipEntry entry;
    while ((entry = zis.getNextEntry()) != null) {
        System.out.println("Файл: " + entry.getName());
        zis.transferTo(OutputStream.nullOutputStream()); // пример потоковой обработки entry
        zis.closeEntry();
    }
}

// GZIP — сжатие одного файла
try (GZIPOutputStream gos = new GZIPOutputStream(
        new FileOutputStream("data.gz"))) {
    Files.copy(Path.of("data.txt"), gos);
}

// JDK 13+: перегрузка newFileSystem(Path). Требуется установленный ZIP-провайдер.
try (FileSystem zipFs = FileSystems.newFileSystem(Path.of("archive.zip"))) {
    Path pathInZip = zipFs.getPath("/document.txt");
    String content = Files.readString(pathInZip);
    // Можно использовать Files.walk(), Files.copy() и т.д.
}
```

С установленным ZIP-провайдером архив можно открыть через `FileSystem`. Доступность каждой операции `Files` зависит от провайдера. `ZipOutputStream.putNextEntry()` сам закрывает предыдущую открытую запись. Явный `closeEntry()` позволяет закончить её в выбранной точке.

## Q35. (!) Как правильно закрывать ресурсы (`try-with-resources`)?

> [!quiz-input]
> ```text
> В try-with-resources успешно созданы r1 и r2 в таком порядке.
> Тело бросает IOException body. Затем close() у r2 и r1 бросают
> IOException close2 и close1 соответственно. Это три разных объекта,
> у body включено подавление. Что увидит внешний catch?
> ```

Правильный ответ один: `try-with-resources` (Java 7+). Потоки, каналы и сокеты могут держать системные ресурсы, поэтому их нужно своевременно закрывать. `AutoCloseable` также применяется к ресурсам без файлового дескриптора. `try-with-resources` закрывает ресурсы автоматически, в обратном порядке открытия, и корректно работает даже при исключении. Ручной `finally` для этого ненадёжен. Подробнее об обработке ошибок см. [Java Exceptions](java-exceptions-interview.md).

Что важно знать про этот синтаксис:
- ресурсы закрываются в порядке, **обратном** объявлению;
- если тело и `close()` бросают разные исключения и у основной ошибки включено подавление, основной остаётся ошибка тела. Ошибки закрытия доступны через `getSuppressed()` в порядке закрытия;
- с Java 9 в `try (...)` можно указывать уже созданные effectively final переменные, не объявляя их внутри скобок.

```java
// Правильно: try-with-resources
try (InputStream in = Files.newInputStream(path);
     BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
    String line = reader.readLine();
}
// Ресурсы закрываются в обратном порядке: reader → in

// Подавленные исключения
try (FileChannel channel = FileChannel.open(path)) {
    // Если здесь бросается IOException...
    channel.read(buffer);
} // ...и close() тоже бросает IOException,
  // то close-исключение подавляется (suppressed)
  // и доступно через exc.getSuppressed()

// Java 9+: можно использовать effectively final переменные
FileChannel channel = FileChannel.open(path);
try (channel) { // channel — effectively final
    channel.read(buffer);
}

// Антипаттерн: ручное закрытие (легко забыть, или close() бросит исключение)
FileInputStream fis = null;
try {
    fis = new FileInputStream("file.txt");
    // ...
} finally {
    if (fis != null) {
        try { fis.close(); } catch (IOException e) { /* потеря исключения! */ }
    }
}
```

В заданной трассе внешний `catch` получает `body`, а `getSuppressed()` возвращает `[close2, close1]`. Если инициализация `r2` падает, закрывается уже созданный `r1`, и его ошибка может быть подавлена ошибкой инициализации. Если тело успешно, первая ошибка закрытия становится основной. При выключенном подавлении список пуст. Передача того же объекта `Throwable` в его собственный `addSuppressed()` бросает `IllegalArgumentException`.

## Q36. Какие исключения типичны для `Java IO/NIO` и как их обрабатывать?

Многие ошибки ввода-вывода наследуют checked-исключение `IOException`, но ошибки состояния буфера, например `BufferOverflowException`, являются unchecked. Дальше идёт деление по слоям: `java.io` даёт `FileNotFoundException`/`EOFException`, NIO.2 (`java.nio.file`) — более точные `NoSuchFileException`, `AccessDeniedException`, `DirectoryNotEmptyException`, а слой каналов и буферов — `ClosedChannelException`, `BufferOverflowException`/`BufferUnderflowException`. Принцип обработки — ловить **конкретное** исключение раньше общего `IOException`, чтобы реагировать осмысленно (отдельно «нет прав», отдельно «файл уже есть»).

| Исключение | Пакет | Когда возникает |
|---|---|---|
| `IOException` | `java.io` | Базовое исключение ввода-вывода |
| `FileNotFoundException` | `java.io` | Файл не найден |
| `EOFException` | `java.io` | Неожиданный конец файла |
| `NoSuchFileException` | `java.nio.file` | Файл не найден (NIO.2 аналог) |
| `FileAlreadyExistsException` | `java.nio.file` | Файл уже существует |
| `AccessDeniedException` | `java.nio.file` | Нет прав доступа |
| `DirectoryNotEmptyException` | `java.nio.file` | Попытка удалить непустой каталог |
| `ClosedChannelException` | `java.nio.channels` | Операция на закрытом канале |
| `BufferOverflowException` | `java.nio` | Запись за пределы буфера |
| `BufferUnderflowException` | `java.nio` | Чтение за пределы данных буфера |
| `OverlappingFileLockException` | `java.nio.channels` | Перекрывающаяся блокировка файла |

```java
// Обработка конкретных NIO.2 исключений
try {
    Files.copy(src, dst);
} catch (FileAlreadyExistsException e) {
    System.err.println("Файл уже существует: " + e.getFile());
} catch (AccessDeniedException e) {
    System.err.println("Нет прав доступа: " + e.getFile());
} catch (IOException e) {
    System.err.println("Ошибка I/O: " + e.getMessage());
}
```

## Q37. В чём разница между `FileInputStream` и `Files.newInputStream`?

Оба открывают поток чтения файла, но `Files.newInputStream()` — вариант NIO.2, удобный, когда код уже работает с `Path`. Он принимает `Path`, работает через соответствующий `FileSystem`-провайдер и допускает поддерживаемые этим провайдером опции открытия для чтения.

| | `FileInputStream` | `Files.newInputStream()` |
|---|---|---|
| API | `java.io` (Java 1.0) | `java.nio.file` (Java 7) |
| Аргумент | `File` или `String` | `Path` + `OpenOption...` |
| Гибкость | Минимальная | Опции открытия, интеграция с `FileSystem` |
| Провайдер | Обычный путь к файлу | Провайдер указанного `Path` |
| Выбор | Удобен при существующем API с `File`/`String` | Удобен при работе с `Path` и провайдерами |

```java
// Старый способ
InputStream old = new FileInputStream("/path/to/file");

// Новый способ (рекомендуемый)
InputStream modern = Files.newInputStream(Path.of("/path/to/file"), StandardOpenOption.READ);
```

Оба способа требуют закрытия потока. Выбирайте `Files.newInputStream()` для работы с `Path` и файловыми провайдерами; не считайте конкретную реализацию или скорость гарантией API.

## Q38. (!) Когда предпочесть `InputStream`/`OutputStream`, а когда `Channel`/`ByteBuffer`?

> [!quiz-input]
> ```text
> В одном сервисе последовательно читают короткий UTF-8 конфиг.
> В другом требуется обслуживать много TCP-соединений одним циклом
> готовности. Третьему нужен произвольный доступ к диапазонам файла.
> Выберите подход к I/O для каждого случая.
> ```

Эмпирическое правило: **по умолчанию берите `Files` + потоки/`Reader`** — они проще для многих задач. Переходите на `Channel`/`ByteBuffer`, только когда нужна конкретная их возможность: неблокирующий сетевой I/O (`Selector`), zero-copy, memory-mapping или произвольный доступ к большому файлу. Не усложняйте код NIO там, где хватает `Files.readString()`.

```mermaid
graph TD
    A{Что нужно?} -->|Простой файловый I/O| B[Files + InputStream/OutputStream]
    A -->|Работа с текстом| C[BufferedReader/Writer]
    A -->|Неблокирующий сетевой I/O| D[SocketChannel + Selector]
    A -->|Файловый I/O порциями| E[FileChannel + ByteBuffer]
    A -->|Произвольный доступ к большому файлу| F[MappedByteBuffer]
    A -->|Асинхронные операции| G[AsynchronousChannel]
    A -->|HTTP запросы| H[HttpClient Java 11+]
```

| Сценарий | Рекомендуемый API |
|---|---|
| Чтение конфига, маленького файла | `Files.readString()`, `Files.readAllLines()` |
| Обработка большого текстового файла | `Files.lines()` + `Stream` |
| Копирование файлов | `Files.copy()` или `FileChannel.transferTo()` |
| Бинарная обработка порциями | `FileChannel` + `ByteBuffer` |
| TCP-сервер на тысячи соединений | `Selector` + `SocketChannel` (или Netty) |
| Простой TCP-клиент | `Socket` + `InputStream/OutputStream` |
| Асинхронный файловый I/O | `AsynchronousFileChannel` |

## Q39. Что такое `Pipe` в `NIO` и для чего он используется?

> [!quiz-input]
> ```text
> Один писатель и один читатель работают с парой из Pipe.open()
> в блокирующем режиме. Они передают одно UTF-8 сообщение AЯ
> (41 D0 AF), читатель не знает его длину заранее. Запись и чтение
> могут принять только часть запрошенных байтов. Первое чтение дало
> 41 D0. После сообщения писатель прекращает передачу и закрывает
> свой конец. Что могут обещать каналы и как восстановить сообщение?
> ```

`Pipe` — однонаправленный канал для передачи данных **между потоками внутри одного процесса** (не путать с межпроцессным OS pipe). Он состоит из двух концов: в `SinkChannel` пишет производитель, из `SourceChannel` читает потребитель. По сути это связь «писатель → читатель» в терминах каналов NIO.

```java
// Методы класса. Между потоками передаётся одно сообщение до 256 байтов.
static String transmit() throws Exception {
    Pipe pipe = Pipe.open();
    try (Pipe.SourceChannel source = pipe.source();
         Pipe.SinkChannel sink = pipe.sink();
         ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
        Future<Void> producer = executor.submit(() -> {
            try (sink) {
                ByteBuffer bytes = StandardCharsets.UTF_8.encode("AЯ");
                while (bytes.hasRemaining()) sink.write(bytes);
            }
            return null;
        });

        String message;
        // При ошибке чтения source закрывается до ожидания executor.close().
        try (source) {
            message = readMessage(source);
        }
        producer.get(); // пробрасывает ошибку записи, даже если читатель уже увидел EOF
        return message;
    }
}

static String readMessage(ReadableByteChannel source) throws IOException {
    ByteArrayOutputStream message = new ByteArrayOutputStream();
    ByteBuffer chunk = ByteBuffer.allocate(2);
    for (int count; (count = source.read(chunk)) != -1; chunk.clear()) {
        if (message.size() + count > 256) throw new IOException("Сообщение слишком длинное");
        message.write(chunk.array(), 0, count);
    }
    return StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(message.toByteArray())).toString();
}
```

В листинге JDK 21+ оба конца работают в блокирующем режиме. Ёмкость промежуточного буфера трубы не задана, поэтому запись и чтение идут параллельно. Чтение двух байтов `41 D0` даёт только часть символа `Я`. Следующее чтение добавляет `AF`. После EOF декодер видит все три байта и восстанавливает `AЯ`. Если поток оборвётся на `D0`, строгий декодер сообщит об ошибке. Предел в 256 байтов относится к собранному сообщению, а буфер чтения вмещает только два байта за вызов.

`Pipe.SourceChannel` выбираем для `OP_READ`, `Pipe.SinkChannel` для `OP_WRITE`. Для обратного направления нужна вторая пара: у `SourceChannel` нет метода `write()`. Сам `Pipe` сохраняет порядок байтов. Границы сообщения задаёт протокол: здесь это закрытие `sink`, для нескольких сообщений понадобятся длина кадра или другой способ выделения границ. Даже если отдельные операции писателей сериализуются каналом, кадр из нескольких `write()` требует координации писателей.

**Сценарий применения:** связь «производитель–потребитель» без временных файлов, когда читателю удобно работать именно с каналом NIO. **На практике встречается редко:** для обмена объектами между потоками проще и привычнее `BlockingQueue` из [Java Concurrency](java-concurrency-interview.md) — `Pipe` оправдан в основном там, где данные уже в форме `ByteBuffer`.

## Q40. Что такое `HttpClient` (`Java` 11+) и когда его использовать?

`HttpClient` (`java.net.http`, Java 11) — современный встроенный HTTP-клиент, пришедший на смену неудобному `HttpURLConnection`. В отличие от предшественника он сразу умеет HTTP/2, синхронные и асинхронные запросы (через `CompletableFuture`), `WebSocket` и настраиваемые таймауты — без сторонних библиотек. Модель простая: один переиспользуемый `HttpClient` создаёт `HttpRequest` и отправляет его через `send()` (блокирующе) или `sendAsync()` (асинхронно), а тип ответа задаётся через `BodyHandlers`.

```java
// Создание клиента
HttpClient client = HttpClient.newBuilder()
    .version(HttpClient.Version.HTTP_2)
    .connectTimeout(Duration.ofSeconds(10))
    .followRedirects(HttpClient.Redirect.NORMAL)
    .build();

// Синхронный GET-запрос
HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create("https://api.example.com/users"))
    .timeout(Duration.ofSeconds(15))
    .header("Accept", "application/json")
    .GET()
    .build();

HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
System.out.println("Status: " + response.statusCode());
System.out.println("Body: " + response.body());

// Асинхронный POST-запрос
HttpRequest postRequest = HttpRequest.newBuilder()
    .uri(URI.create("https://api.example.com/users"))
    .timeout(Duration.ofSeconds(15))
    .header("Content-Type", "application/json")
    .POST(HttpRequest.BodyPublishers.ofString("{\"name\":\"Alice\"}"))
    .build();

CompletableFuture<HttpResponse<String>> future =
    client.sendAsync(postRequest, HttpResponse.BodyHandlers.ofString());

future.whenComplete((resp, failure) -> {
    if (failure != null) System.err.println("Ошибка запроса: " + failure);
    else if (resp.statusCode() / 100 != 2) System.err.println("HTTP " + resp.statusCode());
    else System.out.println("Async response: " + resp.statusCode());
});

// Скачивание: каталог назначения существует и доступен на запись.
Path target = Path.of("downloaded.zip").toAbsolutePath();
Path temp = Files.createTempFile(target.getParent(), "download-", ".part");
try {
    HttpRequest download = HttpRequest.newBuilder(URI.create("https://example.com/file.zip"))
        .timeout(Duration.ofSeconds(30))
        .build();
    HttpResponse<Path> downloaded = client.send(download, HttpResponse.BodyHandlers.ofFile(temp));
    if (downloaded.statusCode() != 200) throw new IOException("HTTP " + downloaded.statusCode());
    Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
} finally {
    Files.deleteIfExists(temp);
}
```

`connectTimeout` относится к установлению нового соединения. У уже открытого соединения этой фазы нет. `HttpRequest.Builder.timeout()` задаёт таймаут запроса; продолжительность потребления потокового тела после передачи его вызывающему коду зависит от обработчика. `BodyHandlers.ofFile` записывает и тело ошибки, поэтому целевой ZIP меняется только после статуса 200 и завершения загрузки. Листинг проверяет статус и завершение передачи, а проверка формата или контрольной суммы архива относится к контракту загрузчика.

**Возможности:** с Java 11 — HTTP/1.1 и HTTP/2, синхронные и асинхронные вызовы, `WebSocket`, настраиваемые таймауты и редиректы, `BodyHandlers` под разные типы ответов (`String`, `byte[]`, `Path`, `InputStream`). С JDK 26 клиент также поддерживает HTTP/3; его включение и ограничения разобраны в Q41.

**Когда применять:** как современную альтернативу `HttpURLConnection` и лёгкую альтернативу сторонним клиентам, когда хватает базовой функциональности. **В Spring-приложениях** обычно предпочитают `WebClient` или `RestClient` — они лучше интегрированы с экосистемой.

## Q41. Как включить HTTP/3 в `HttpClient` JDK 26 и проверить фактически выбранный протокол?

> [!quiz-input]
> ```text
> Встроенный HttpClient в JDK 26 обращается к HTTPS URI. Для той же
> настройки клиента сначала есть прямой маршрут к серверу с HTTP/3,
> потом ProxySelector выбирает прокси с маршрутом к HTTP/2 серверу.
> Fallback разрешён. Что настроить и что проверить для каждого ответа?
> ```

Начиная с **JDK 26**, стандартный `HttpClient` поддерживает HTTP/3 (JEP 517), но **не выбирает его по умолчанию**. Укажите `HttpClient.Version.HTTP_3` как предпочитаемую версию клиента или отдельного запроса. Это предпочтение, а не гарантия: после вызова проверьте `HttpResponse.version()`.

```java
HttpClient client = HttpClient.newBuilder()
    .version(HttpClient.Version.HTTP_3)
    .build();

HttpRequest request = HttpRequest.newBuilder(URI.create("https://api.example.com/data"))
    .GET()
    .build();

HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
System.out.println(response.version()); // фактически использованная версия
```

Предпочтение можно задать и у одного `HttpRequest` через `version(HTTP_3)` – оно имеет приоритет над настройкой клиента. Встроенная реализация при отсутствии специальной подсказки использует `H3_DISCOVERY=ANY`: она может пробовать QUIC и TLS/TCP, а также использовать известный `Alt-Svc`. Без предпочтения `HTTP_3` режим `H3_DISCOVERY` игнорируется. Другие режимы задаются через `HttpRequest.Builder.setOption(HttpOption.H3_DISCOVERY, mode)`:

| Режим | Поведение |
|---|---|
| `ANY` | Реализация сама выбирает путь; итогом может быть HTTP/1.1, HTTP/2 или HTTP/3. |
| `ALT_SVC` | HTTP/3 выбирается после объявления сервером альтернативного `h3` endpoint; первые запросы могут идти по HTTP/1.1 или HTTP/2. |
| `HTTP_3_URI_ONLY` | Пробует HTTP/3 только на host/port исходного URI; не использует `Alt-Svc` и не допускает обычный fallback. |

Ограничения JDK 26: для URI без `https` HTTP/3 не применяется. Встроенный клиент не использует HTTP/3 через прокси: обычно перейдёт на HTTP/2 или HTTP/1.1, а с `HTTP_3_URI_ONLY` запрос завершится ошибкой. Если конфигурация `SSLContext` или `SSLParameters` несовместима с HTTP/3, `UnsupportedProtocolVersionException` возможен уже при сборке клиента с предпочитаемой версией `HTTP_3`. При задании HTTP/3 на отдельном запросе с `HTTP_3_URI_ONLY` ошибка может возникнуть при отправке. [Javadoc HttpClient для JDK 26](https://docs.oracle.com/en/java/javase/26/docs/api/java.net.http/java/net/http/HttpClient.html).

**Сценарий миграции.** Если прямой запрос к тестовому серверу вернул `HTTP_3`, а запрос из сервиса вернул `HTTP_2`, проверьте, выбрал ли `ProxySelector` прокси именно для этого URI. Отсутствие явно настроенного селектора в коде само по себе не гарантирует прямое соединение: клиент может использовать системный селектор по умолчанию. Сравните `response.version()` при той же сетевой и TLS-конфигурации, что используется в эксплуатации.

**Итог:** включить HTTP/3 недостаточно; для вывода о реально использованном протоколе смотрят `response.version()` и условия соединения.

---

## See also

- [Java Concurrency](java-concurrency-interview.md) — `Selector`, `AsynchronousChannel`, `CompletableFuture` — неблокирующий I/O и многопоточность
- [Java Core](java-core-interview.md) — `try-with-resources`, `AutoCloseable` — идиоматическое закрытие потоков и каналов
- [Java Serialization](java-serialization-interview.md) — сериализация объектов через `ObjectInputStream`/`ObjectOutputStream`
- [Java Stream API](java-stream-interview.md) — `Files.lines()`, `Files.walk()` возвращают `Stream<String>`/`Stream<Path>`
- [Java Exceptions](java-exceptions-interview.md) — иерархия `IOException`: `FileNotFoundException`, `SocketException`, обработка ошибок I/O
- [Java 17-21](java-17-21-interview.md) — `Virtual Threads` и NIO: Project Loom меняет подходы к блокирующему I/O
- [Java 26–27](java-26-27-interview.md) — другие изменения JDK 26 и 27 для серверных приложений
- [Spring Framework](../../frameworks/spring/spring-framework-interview.md) — `ResourceLoader`, `MultipartFile`, `WebClient` — Spring-абстракции над Java NIO

- [Java 17-21](java-17-21-interview.md)
- [Java 8](java-8-interview.md)
- [Java Annotations](java-annotations-interview.md)
- [Java Collections](java-collections-interview.md)
- [Java Concurrency](java-concurrency-interview.md)
- [Java Conditional Statements](java-conditional-statements-interview.md)
- [Шпаргалка: Java IO/NIO: работа с файлами и потоками](../../../languages/java/java-io-nio.md) — теория
