---
title: "Вопросы на собеседовании: RxJava"
description: "Комплексное руководство по вопросам собеседования на тему RxJava: Observable, Flowable, операторы, Schedulers, backpressure, тестирование"
tags:
  - interview
  - reactive
  - rxjava-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "RxJava"
  - "RxJava interview"
  - "RxJava собеседование"
prerequisites: []
next: []
updated: "2026-05-08"
---
# Вопросы на собеседовании: `RxJava`

Комплексное руководство по вопросам собеседования на тему `RxJava` для `Senior Java Developer`. Включает детальные
объяснения концепций реактивного программирования, практические примеры кода, marble-диаграммы, best practices и troubleshooting.

**`RxJava`** – реализация `ReactiveX` (Reactive Extensions) для `Java`. Библиотека предоставляет композиционный стиль работы с асинхронными потоками данных через паттерн `Observer`. Широко используется в backend-разработке и Android-приложениях для упрощения работы с конкурентностью, обработкой ошибок и композицией асинхронных операций.

## Полезные ссылки

### Официальная документация

- [ReactiveX/RxJava на GitHub](https://github.com/ReactiveX/RxJava) – исходный код и документация
- [ReactiveX Documentation](http://reactivex.io/documentation) – спецификация операторов и marble-диаграммы
- [Reactive Streams Specification](https://www.reactive-streams.org/) – спецификация реактивных потоков

### Статьи Baeldung

- [Introduction to RxJava](https://www.baeldung.com/rx-java) – введение в RxJava
- [RxJava 2 - Flowable](https://www.baeldung.com/rxjava-2-flowable) – Flowable и backpressure
- [Dealing with Backpressure](https://www.baeldung.com/rxjava-backpressure) – стратегии backpressure
- [How to Test RxJava](https://www.baeldung.com/rxjava-testing) – тестирование реактивных цепочек
- [Schedulers in RxJava](https://www.baeldung.com/rxjava-schedulers) – планировщики
- [Difference Between flatMap and switchMap](https://www.baeldung.com/rxjava-flatmap-switchmap) – flatMap vs switchMap
- [concat() vs merge()](https://www.baeldung.com/java-rxjava-concat-vs-merge) – concat vs merge

Примеры используют RxJava 3.1.12. Отдельно обозначены случаи, где нужны RxAndroid, RxKotlin или RxRelay.

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы RxJava и реактивного программирования**
- [Q1. (!) `RxJava` следует шаблону «push» или «pull»?](#q1--rxjava-следует-шаблону-push-или-pull)
- [Q2. В чем разница между `onNext()`, `onComplete()` и `onError()`?](#q2-в-чем-разница-между-onnext-oncomplete-и-onerror)
- [Q3. Сколько раз можно вызвать `onNext()`, `onComplete()` и `onError()`?](#q3-сколько-раз-можно-вызвать-onnext-oncomplete-и-onerror)
- [Q4. (!) Какие есть конструкции в `RxJava`, кроме `Observable`?](#q4--какие-есть-конструкции-в-rxjava-кроме-observable)
- [Q5. В чём разница между `RxJava 1`, `RxJava 2` и `RxJava 3`?](#q5-в-чём-разница-между-rxjava-1-rxjava-2-и-rxjava-3)
- [Q6. (!) Что такое `Marble Diagram`?](#q6--что-такое-marble-diagram)
- [Q7. Что такое `Pure` функция и почему она важна в `RxJava`?](#q7-что-такое-pure-функция-и-почему-она-важна-в-rxjava)

**Observable: Cold, Hot и ConnectableObservable**
- [Q8. (!) Когда `Observable` начинает испускать элементы?](#q8--когда-observable-начинает-испускать-элементы)
- [Q9. (!) В чём разница между `Cold` и `Hot` `Observable`?](#q9--в-чём-разница-между-cold-и-hot-observable)
- [Q10. (!) Можно ли преобразовать `Cold Observable` в `Hot Observable`?](#q10--можно-ли-преобразовать-cold-observable-в-hot-observable)
- [Q11. Можно ли преобразовать `Hot Observable` в `Cold Observable`?](#q11-можно-ли-преобразовать-hot-observable-в-cold-observable)
- [Q12. Что такое `Observable Chain`?](#q12-что-такое-observable-chain)

**Операторы создания**
- [Q13. (!) Какие операторы создания `Observable` вы знаете?](#q13--какие-операторы-создания-observable-вы-знаете)
- [Q14. В чём разница между `Observable.create()` и `Observable.defer()`?](#q14-в-чём-разница-между-observablecreate-и-observabledefer)

**Операторы трансформации**
- [Q15. В чем разница между `map()` и `flatMap()`?](#q15-в-чем-разница-между-map-и-flatmap)
- [Q16. (!) В чем разница между `flatMap()`, `concatMap()` и `switchMap()`?](#q16--в-чем-разница-между-flatmap-concatmap-и-switchmap)
- [Q17. В чём разница между `concat()` и `merge()`?](#q17-в-чём-разница-между-concat-и-merge)
- [Q18. Можно ли иметь несколько операторов одного типа в одной цепочке?](#q18-можно-ли-иметь-несколько-операторов-одного-типа-в-одной-цепочке)

**Операторы фильтрации и агрегации**
- [Q19. (!) Какие операторы фильтрации есть в `RxJava`?](#q19--какие-операторы-фильтрации-есть-в-rxjava)
- [Q20. Какие операторы агрегации есть в `RxJava`?](#q20-какие-операторы-агрегации-есть-в-rxjava)

**Пользовательские операторы и Transformer**
- [Q21. (!) Можно ли создавать собственные операторы в `RxJava`?](#q21--можно-ли-создавать-собственные-операторы-в-rxjava)
- [Q22. (!) Что такое `Transformer` и оператор `compose()`?](#q22--что-такое-transformer-и-оператор-compose)

**Schedulers и многопоточность**
- [Q23. (!) Что такое `Scheduler`? Какие `Schedulers` есть в `RxJava`?](#q23--что-такое-scheduler-какие-schedulers-есть-в-rxjava)
- [Q24. (!) В чем разница между `observeOn()` и `subscribeOn()`?](#q24--в-чем-разница-между-observeon-и-subscribeon)
- [Q25. (!) Что произойдет, если несколько `subscribeOn()` в цепочке?](#q25--что-произойдет-если-несколько-subscribeon-в-цепочке)
- [Q26. Что произойдет, если несколько `observeOn()` в цепочке?](#q26-что-произойдет-если-несколько-observeon-в-цепочке)
- [Q27. (!) Как данные передаются в `RxJava` по умолчанию — синхронно или асинхронно?](#q27--как-данные-передаются-в-rxjava-по-умолчанию--синхронно-или-асинхронно)
- [Q28. (!) Поддерживает ли `RxJava` параллелизм?](#q28--поддерживает-ли-rxjava-параллелизм)

**Subject и RxRelay**
- [Q29. (!) Что такое `Subject`? Какие типы `Subject` существуют?](#q29--что-такое-subject-какие-типы-subject-существуют)
- [Q30. В чем разница между `Subject` и `RxRelay`?](#q30-в-чем-разница-между-subject-и-rxrelay)

**Backpressure и Flowable**
- [Q31. (!) Что такое `backpressure` (противодавление)?](#q31--что-такое-backpressure-противодавление)
- [Q32. (!) В чём разница между `Observable` и `Flowable`?](#q32--в-чём-разница-между-observable-и-flowable)
- [Q33. (!) Какие стратегии `BackpressureStrategy` существуют?](#q33--какие-стратегии-backpressurestrategy-существуют)
- [Q34. Как решить проблемы с `backpressure`?](#q34-как-решить-проблемы-с-backpressure)

**Обработка ошибок**
- [Q35. (!) Какие операторы обработки ошибок вы знаете в `RxJava`?](#q35--какие-операторы-обработки-ошибок-вы-знаете-в-rxjava)
- [Q36. Что произойдёт, если в цепочке возникнет несколько ошибок?](#q36-что-произойдёт-если-в-цепочке-возникнет-несколько-ошибок)

**Тестирование RxJava**
- [Q37. (!) Как тестировать реактивные цепочки в `RxJava`?](#q37--как-тестировать-реактивные-цепочки-в-rxjava)
- [Q38. Что такое `TestScheduler` и как его использовать?](#q38-что-такое-testscheduler-и-как-его-использовать)

**Утечки памяти и Disposable**
- [Q39. (!) Возникают ли утечки памяти при использовании `RxJava`?](#q39--возникают-ли-утечки-памяти-при-использовании-rxjava)
- [Q40. Что такое `CompositeDisposable` и зачем он нужен?](#q40-что-такое-compositedisposable-и-зачем-он-нужен)

**Практика и интеграция**
- [Q41. Как осуществить вызов `API` типа «`Fire-And-Forget`»?](#q41-как-осуществить-вызов-api-типа-fire-and-forget)
- [Q42. Хорошо ли работает `RxJava` в сочетании с `Kotlin`?](#q42-хорошо-ли-работает-rxjava-в-сочетании-с-kotlin)
- [Q43. (!) Какие альтернативы `RxJava` существуют? Сравните их](#q43--какие-альтернативы-rxjava-существуют-сравните-их)

**Retry, backpressure и обработка ошибок в production**
- [Q44. (!) Как реализовать паттерн retry с exponential backoff в RxJava?](#q44--как-реализовать-паттерн-retry-с-exponential-backoff-в-rxjava)
- [Q45. (!) Какие стратегии BackpressureStrategy и когда их применять?](#q45--какие-стратегии-backpressurestrategy-и-когда-их-применять)
- [Q46. Как обрабатывать ошибки в RxJava цепочках на production?](#q46-как-обрабатывать-ошибки-в-rxjava-цепочках-на-production)

---

## Q1. (!) `RxJava` следует шаблону «push» или «pull»?

```text
RxJava 3.1.12. Один источник задан через Observable.just("A", "B", "C"), другой через Flowable.just("A", "B", "C").
Подписчик Flowable запрашивает один элемент через request(1). Как распределены инициатива доставки и управление спросом?
```

```mermaid
graph LR
    OBS["Observable.just A, B, C"] --- O["Observer"]
    FLOW["Flowable.just A, B, C"] --- R["Subscriber: request 1"]
```

Элементы доставляются вызовом `onNext` со стороны источника. У `Observable` потребитель не задаёт число элементов. У `Flowable` подписчик через `Subscription.request(n)` увеличивает разрешённый объём выдачи. Инициатива доставки и управление спросом здесь независимы.

Почему это важно. Push-модель естественна для асинхронных и событийных источников: котировок, кликов, ответов от сети – данные «приходят, когда приходят», и потребитель не должен сидеть в цикле и опрашивать источник. Технически это паттерн `Observer`: подписчик регистрируется через `subscribe()`, после чего `Observable` сам зовёт `onNext()` на каждый новый элемент.

```java
Observable<String> source = Observable.just("A", "B", "C");

// Push-модель: Observable сам вызывает onNext для каждого элемента
source.subscribe(
    item -> System.out.println("Получен: " + item),  // onNext
    error -> System.err.println("Ошибка: " + error),  // onError
    () -> System.out.println("Завершено")              // onComplete
);
```

```mermaid
sequenceDiagram
    participant O as Observable
    participant S as Observer
    S->>O: subscribe()
    O->>S: onNext("A")
    O->>S: onNext("B")
    O->>S: onNext("C")
    O->>S: onComplete()
```

**Нюанс для собеседования.** Чистый `Observable` – это только push, у потребителя нет рычага сказать «помедленнее». Поэтому `Flowable` добавляет элемент **pull** через механизм `request(n)` из `Reactive Streams`: подписчик заявляет, сколько элементов готов принять. Получается гибридная push-pull модель, и именно она лежит в основе backpressure.

## Q2. В чем разница между `onNext()`, `onComplete()` и `onError()`?

```text
Observable.create последовательно вызывает emitter.onNext("Первый"), emitter.onNext("Второй") и emitter.onComplete().
Подписчик зарегистрировал отдельные колбэки для данных, ошибки и завершения. Что означает каждый из этих сигналов?
```

Это три метода, которыми `Observable` общается с подписчиком – весь «язык» контракта `Observer`:

| Метод | Назначение | Сколько раз вызывается |
|-------|-----------|----------------------|
| `onNext(T)` | Передача очередного элемента | 0..N раз |
| `onComplete()` | Сигнал успешного завершения потока | Максимум 1 раз |
| `onError(Throwable)` | Сигнал ошибки (тоже завершает поток) | Максимум 1 раз |

Главное, что нужно понять: `onComplete()` и `onError()` – **терминальные события**, они взаимоисключающие. После любого из них поток закрыт, и больше ни один сигнал (в том числе новый `onNext`) подписчику не дойдёт. Поэтому ошибка в `RxJava` – это не отдельный «канал», а альтернативный способ завершить поток: либо успешно (`onComplete`), либо аварийно (`onError`).

```java
Observable.<String>create(emitter -> {
    emitter.onNext("Первый");
    emitter.onNext("Второй");
    emitter.onComplete();
    // emitter.onNext("Этот вызов будет проигнорирован")
}).subscribe(
    value -> System.out.println("onNext: " + value),
    error -> System.out.println("onError: " + error.getMessage()),
    () -> System.out.println("onComplete")
);
// Вывод:
// onNext: Первый
// onNext: Второй
// onComplete
```

## Q3. Сколько раз можно вызвать `onNext()`, `onComplete()` и `onError()`?

```text
RxJava 3. Одна подписка Observer на Observable. Рассматриваем допустимые последовательности сигналов.
Источник может быть пустым, бесконечным, успешно завершиться или завершиться с ошибкой.
```

Контракт одной подписки `Observable` записывается как `onSubscribe onNext* (onComplete | onError)?`. Сначала приходит `Disposable`, затем ноль или больше значений, затем возможен один терминальный сигнал.

- `onNext()` – от 0 до бесконечности раз;
- `onComplete()` – максимум 1 раз (терминальное событие);
- `onError()` – максимум 1 раз (терминальное событие);
- `onComplete` и `onError` взаимоисключающие – сработать может только один из них.

После терминального события поток закрыт. Дальнейших сигналов к этому наблюдателю быть не должно. Например, у `Observable.create` поздний `onError` уходит в `RxJavaPlugins.onError`, а `tryOnError` возвращает `false`, если доставить ошибку уже нельзя. Глобальный обработчик может получить `UndeliverableException` с причиной или исходное исключение из отдельно оговорённых классов.

## Q4. (!) Какие есть конструкции в `RxJava`, кроме `Observable`?

```text
Есть четыре контракта: ровно один результат при успехе; необязательный результат; только успешное завершение или ошибка; много событий с учётом спроса.
Как выразить каждый контракт типом RxJava 3?
```

```mermaid
graph TD
    A["Контракт результата"] --> B["Ровно один при успехе"]
    A --> C["Может отсутствовать"]
    A --> D["Только завершение"]
    A --> E["Серия со спросом"]
```

`RxJava 2/3` предоставляет пять базовых типов источников. Они отличаются по **кардинальности** – сколько элементов может проехать через поток, – и именно по ней тип и выбирают: лишний `Observable` там, где значение всегда одно, заставляет писать `.firstOrError()` и проверять «а вдруг пусто».

| Тип | Кол-во элементов | Backpressure | Аналогия |
|-----|-----------------|-------------|----------|
| `Observable<T>` | 0..N | Нет | Поток событий |
| `Flowable<T>` | 0..N | Да | Поток с контролем скорости |
| `Single<T>` | Ровно 1 | Нет | `Future<T>` |
| `Maybe<T>` | 0 или 1 | Нет | `Optional<T>` |
| `Completable` | 0 | Нет | `Runnable` |

Правило выбора простое: ровно одно значение – `Single`, опционально одно – `Maybe`, только факт завершения без значения (запись в БД, отправка письма) – `Completable`. Поток из многих элементов берёт `Observable`, а если источник может захлебнуть потребителя – `Flowable` с backpressure. Тип-источник сам документирует контракт метода: по сигнатуре `Single<User>` видно, что вернётся ровно один пользователь либо ошибка.

```java
Single<String> user = Single.just("Анна");
Maybe<String> cached = Maybe.empty();
Completable saved = Completable.fromAction(() -> System.out.println("Записано"));
Flowable<Integer> events = Flowable.range(1, 3);
```

```mermaid
graph TD
    A[Reactive Types] --> B[Observable<br/>0..N элементов<br/>без backpressure]
    A --> C[Flowable<br/>0..N элементов<br/>с backpressure]
    A --> D[Single<br/>1 элемент]
    A --> E[Maybe<br/>0 или 1 элемент]
    A --> F[Completable<br/>0 элементов]
    B -->|toFlowable| C
    C -->|toObservable| B
    D -->|toMaybe| E
    D -->|toObservable| B
    E -->|toSingle| D
    F -->|toObservable| B
```

Дополнительно есть `ConnectableObservable`. Для холодного источника `publish()` создаёт общий канал, а `connect()` запускает подписку этого канала на источник.

## Q5. В чём разница между `RxJava 1`, `RxJava 2` и `RxJava 3`?

```text
Рассматриваем публичные API RxJava 1.x, 2.x и 3.x.
Сравните пакеты, допустимость null, тип отмены обычного Observable и поддержку Reactive Streams для многоэлементного источника.
```

| Аспект | `RxJava 1` | `RxJava 2` | `RxJava 3` |
|--------|-----------|-----------|-----------|
| Пакет | `rx.*` | `io.reactivex.*` | `io.reactivex.rxjava3.*` |
| Java | 6+ | 6+ | 8+ |
| `Flowable` | Нет | Да | Да |
| `null` в потоке | Допускается | Запрещён | Запрещён |
| `Reactive Streams` | Нет | Да (`Flowable`) | Да (`Flowable`) |
| `Disposable` | `Subscription` | `Disposable` | `Disposable` |
| `Maybe` | Нет | Да | Да |
| Статус | EOL | EOL | Стабильная ветка 3.x |

Главный водораздел – между 1 и 2. Именно в `RxJava 2` библиотека стала совместима со спецификацией `Reactive Streams`, и из этого вытекают почти все изменения:

- появился `Flowable` с поддержкой backpressure (в `RxJava 1` управление давлением было «вшито» прямо в `Observable`, что усложняло API);
- `null` запрещён в потоках – реактивные типы отклоняют `null`; конкретная точка API определяет, выбрасывается ли исключение или передаётся сигнал ошибки (спецификация `Reactive Streams` напрямую запрещает `null` как сигнал);
- `Subscription` переименован в `Disposable` (чтобы не путать со `Subscription` из `Reactive Streams`, который теперь означает другое);
- добавлен тип `Maybe`.

`RxJava 3` – не революция, а аккуратное обновление: подъём базы до Java 8+, переезд в пакет `io.reactivex.rxjava3.*` (чтобы 2 и 3 могли сосуществовать в одном classpath) и мелкие правки API. При миграции проверьте версии адаптеров, импорты и изменившиеся контракты операторов.

## Q6. (!) Что такое `Marble Diagram`?

```text
Вход:  --(1)----(2)----(3)----|
Оператор: map(x -> x * 2)
Выход: --(?)----(?)----(?)----?
Время идёт слева направо; X встречается в альтернативном входе вместо |. Как прочитать дорожки и обозначения?
```

```mermaid
graph LR
    IN["(1) (2) (3) |"] --> MAP["map: x умножить на 2"]
    MAP --> OUT["(?) (?) (?) ?"]
```

`Marble Diagram` – это «язык чертежей» реактивного программирования: визуальная схема того, что оператор делает с потоком. Сверху рисуют входной поток, снизу – выходной, а посередине – сам оператор. Каждый элемент изображён кружком («marble», стеклянный шарик) на временной оси, и сразу видно, как он трансформируется, сдвигается во времени, дублируется или отбрасывается.

Ценность в том, что словами поведение оператора описывать долго и неоднозначно, а одна диаграмма мгновенно показывает порядок, тайминг и судьбу каждого элемента.

```mermaid
graph LR
    subgraph "Marble Diagram: map(x -> x * 2)"
        direction LR
        A["---(1)---(2)---(3)---|"] --> OP["map(x → x * 2)"]
        OP --> B["---(2)---(4)---(6)---|"]
    end
```

Обозначения:
- `---` – временная ось (слева направо)
- `(значение)` – элемент (`onNext`)
- `|` – завершение (`onComplete`)
- `X` – ошибка (`onError`)
- `-->` – поток продолжается

Marble-диаграмма показывает сигналы на временных дорожках. UML-диаграмма последовательности показывает обмен сообщениями между участниками, например вызовы между компонентами.

Marble-диаграммы – стандартный инструмент документации `ReactiveX`. Их можно использовать при объяснении любого оператора на собеседовании.

## Q7. Что такое `Pure` функция и почему она важна в `RxJava`?

```text
Для одинакового входа "ABC" сравниваются два преобразования на JVM. Locale.ROOT задан явно.
Первое вызывает results.add(s), затем s.toLowerCase(Locale.ROOT). Второе вычисляет только s.toLowerCase(Locale.ROOT).
```

**Чистая функция** (pure function) – функция, которая:
1. всегда возвращает одинаковый результат для одинаковых аргументов (детерминирована);
2. не имеет побочных эффектов – не меняет внешнее состояние, не пишет в общие переменные, не дёргает I/O.

Почему это критично именно в `RxJava`. Операторы `map()`, `filter()`, `reduce()` принимают функции-преобразователи, и `RxJava` свободно вызывает их в разных потоках (после `subscribeOn`/`observeOn` или внутри `flatMap`). Если такая функция мутирует общее состояние, несколько потоков начнут писать в него одновременно – получаем data race, потерянные обновления и плавающие баги, которые не воспроизводятся. Чистая функция от этого защищена by design: ей нечего «портить», поэтому её можно гонять параллельно без блокировок.

В примере ниже первый вариант пишет в общий `ArrayList` из колбэка `map` – он мутирует общий список. Гонка возможна, если туда пишут независимые подписки или задачи. Один `observeOn` сериализует сигналы своей цепочки. Правильный путь – собирать результат средствами самого `RxJava` (`toList()`), а не побочным эффектом.

```java
// Плохо – побочный эффект, не потокобезопасно
List<String> results = new ArrayList<>();
Observable.just("A", "B", "C")
    .map(s -> {
        results.add(s); // побочный эффект!
        return s.toLowerCase(Locale.ROOT);
    })
    .subscribe();

// Хорошо – чистая функция
Observable.just("A", "B", "C")
    .map(s -> s.toLowerCase(Locale.ROOT))
    .toList()
    .subscribe(list -> System.out.println(list));
```

## Q8. (!) Когда `Observable` начинает испускать элементы?

```java
Observable<Integer> source = Observable.create(emitter -> {
    System.out.println("source");
    emitter.onNext(1);
    emitter.onComplete();
});
System.out.println("assembled");
source.subscribe(System.out::println);
System.out.println("after");
```

Холодный источник начинает выдачу для конкретной подписки, когда на него подписываются. Работа внутри `create`, `fromCallable` или `defer` запускается при подписке. Вычисление аргументов Java может произойти раньше, например вызов в `Observable.just(load())` выполняется при сборке цепочки.

```java
Observable<Integer> source = Observable.create(emitter -> {
    System.out.println("Начинаю генерацию...");
    emitter.onNext(1);
    emitter.onNext(2);
    emitter.onComplete();
});

System.out.println("Observable создан, но ещё не работает");

// Только здесь начнётся генерация
source.subscribe(v -> System.out.println("Получено: " + v));
// Вывод:
// Observable создан, но ещё не работает
// Начинаю генерацию...
// Получено: 1
// Получено: 2
```

**Hot `Observable`** живёт своей жизнью и испускает элементы независимо от того, есть ли подписчики. У источника без replay опоздавший получает только последующие элементы (классический пример – биржевые котировки: подписался в 12:00 – события до полудня уже «утекли»).

## Q9. (!) В чём разница между `Cold` и `Hot` `Observable`?

```text
A подписывается при t=0, B сразу после t=1 с. Таймер локальной подписки выдаёт 0, 1, 2 с интервалом 1 с.
Сравните две схемы: отдельный таймер на каждую подписку и один таймер через publish().connect() в t=0. История не сохраняется.
```

```mermaid
graph LR
    S["t=0: A подписан"] --> T["t=1 с: первый тик общего таймера"]
    T --> B["B подписывается после тика"]
```

У холодного источника отдельное выполнение на подписку. Горячий источник разделяет уже существующую эмиссию. Внешнее происхождение событий для этого необязательно: холодный таймер после `publish().connect()` тоже может стать общим источником.

| Характеристика | Cold Observable | Hot Observable |
|---------------|----------------|----------------|
| Начало испускания | При подписке | Независимо от подписчиков |
| Данные для подписчика | Полный набор с начала | Будущие без replay, возможна история при replay |
| Подписчики | Каждый получает свою копию | Все разделяют один поток |
| Пример | HTTP-запрос, чтение файла | Клики мыши, WebSocket, биржевые котировки |

Практический вывод: cold – для запросов «дай мне данные» (каждый вызывающий хочет полный результат), hot – для трансляции событий «здесь и сейчас» (новые подписчики и не должны видеть прошлое).

```mermaid
graph TD
    subgraph "Cold Observable"
        CO[Observable] -->|subscribe| S1[Subscriber 1: 1,2,3]
        CO -->|subscribe| S2[Subscriber 2: 1,2,3]
    end
    subgraph "Hot Observable"
        HO[Observable: 1,2,3,4,5] -->|subscribe при 3| S3[Subscriber 1: 3,4,5]
        HO -->|subscribe при 4| S4[Subscriber 2: 4,5]
    end
```

```java
TestScheduler clock = new TestScheduler();
Observable<Long> cold = Observable.interval(1, TimeUnit.SECONDS, clock).take(3);
ConnectableObservable<Long> hot = cold.publish();
var coldA = cold.test();
var hotA = hot.test();
hot.connect();
clock.advanceTimeBy(1, TimeUnit.SECONDS);
var coldB = cold.test();
var hotB = hot.test();
clock.advanceTimeBy(3, TimeUnit.SECONDS);
// coldA и coldB: 0, 1, 2. hotA: 0, 1, 2. hotB: 1, 2.
```

## Q10. (!) Можно ли преобразовать `Cold Observable` в `Hot Observable`?

```java
Observable<Integer> cold = Observable.range(1, 5);
// Требуется один запуск cold. Два наблюдателя должны подписаться до запуска.
// Источник синхронный. Повтор истории следующему наблюдателю не требуется.
```

Да. Базовый способ – оператор `publish()`: он превращает cold-источник в `ConnectableObservable` и вставляет между источником и подписчиками общий «разветвитель». Теперь источник запускается не на каждую подписку, а один раз – по явной команде `connect()`, и все текущие подписчики получают одни и те же элементы одного запуска. Ключевая идея: `connect()` отвязывает старт источника от факта подписки, поэтому сначала подписываются все, кому нужно, и только потом дают `connect()`.

```java
Observable<Integer> cold = Observable.range(1, 5);
ConnectableObservable<Integer> hot = cold.publish();

// Подписываемся ДО connect
hot.subscribe(v -> System.out.println("Sub1: " + v));
hot.subscribe(v -> System.out.println("Sub2: " + v));

// Оба подписчика зарегистрированы до запуска
hot.connect();
```

Ручной `connect()` неудобен – легко забыть вызвать или отключиться. Поэтому чаще берут производные операторы, которые управляют подключением автоматически:

- `share()` = `publish().refCount()` – считает подписчиков: подключается к источнику при первом и отключается, когда уходит последний. Самый частый выбор для расшаривания cold-источника;
- `replay()` – как `publish()`, но ещё и кеширует прошедшие элементы и проигрывает их новым подписчикам (то есть опоздавший всё же увидит историю);
- `replay(n)` – то же, но в кеше только последние `n` элементов (ограничивает память).

```java
// share() – автоматический connect/disconnect
Observable<Long> shared = Observable.interval(1, TimeUnit.SECONDS).share();
```

## Q11. Можно ли преобразовать `Hot Observable` в `Cold Observable`?

```java
PublishSubject<Integer> upstream = PublishSubject.create();
upstream.onNext(0);
var shared = upstream.replay();
shared.connect();
upstream.onNext(1);
upstream.onNext(2);
var late = shared.test();
upstream.onNext(3);
upstream.onComplete();
```

`replay()` даёт новым подписчикам сохранённые события общего источника. История начинается с подключения replay к upstream. Уже пропущенные события без собственного журнала источника восстановить нельзя. Новая подписка читает буфер и подключается к общей выдаче без отдельного запуска upstream.

```java
PublishSubject<Integer> upstream = PublishSubject.create();
upstream.onNext(0);
var replay = upstream.replay();
var connection = replay.connect();
upstream.onNext(1);
upstream.onNext(2);

var late = replay.test();
upstream.onNext(3);
upstream.onComplete();
late.assertResult(1, 2, 3);
connection.dispose();
```

Полностью cold его это не делает (источник всё ещё один и общий), но по поведению для подписчика близко. У `replay()` есть параметры, ограничивающие буфер, – чтобы бесконечный hot-поток не съел память:

- `replay(int bufferSize)` – хранить только последние N элементов;
- `replay(long time, TimeUnit unit)` – хранить элементы только за последний промежуток времени.

## Q12. Что такое `Observable Chain`?

```java
var source = Observable.just("  hello ", " WORLD ", " RxJava ");
var chain = source.map(String::trim)
    .map(s -> s.toLowerCase(Locale.ROOT))
    .filter(s -> s.length() > 4)
    .sorted();
chain.subscribe(System.out::println);
```

```mermaid
graph LR
    S["Три исходные строки"] --> TR["trim"] --> L["lowercase ROOT"] --> F["length больше 4"] --> O["sorted"]
```

`Observable Chain` (цепочка) – это конвейер из операторов поверх исходного `Observable`. Промежуточные операторы вроде `map` и `filter` строят производный `Observable`, поэтому их можно соединять в цепочку через точку и описывать обработку декларативно – «что сделать с потоком», а не «как итерироваться». Читается такая цепочка сверху вниз как пайплайн: источник → трансформации → фильтр → потребитель.

```java
Observable.just("  hello ", " WORLD ", " RxJava ")
    .map(String::trim)           // убираем пробелы
    .map(s -> s.toLowerCase(Locale.ROOT))    // к нижнему регистру
    .filter(s -> s.length() > 4) // только длинные строки
    .sorted()                    // сортировка
    .subscribe(System.out::println);
// Вывод: hello, rxjava, world
```

```mermaid
graph LR
    S["Source<br/>' hello ', ' WORLD ', ' RxJava '"] --> M1["map<br/>trim()"]
    M1 --> M2["map<br/>toLowerCase()"]
    M2 --> F["filter<br/>length > 4"]
    F --> SO["sorted()"]
    SO --> SUB["subscribe<br/>println"]
```

Ключевой принцип: оператор **не мутирует** исходный `Observable`, а оборачивает его в новый. Благодаря этой иммутабельности можно построить несколько цепочек от одного источника. Разделяют ли они эмиссию или состояние, зависит от источника, операторов и захваченных объектов.

## Q13. (!) Какие операторы создания `Observable` вы знаете?

```text
load() увеличивает счётчик и возвращает String. Требуется вызвать его отдельно при каждой подписке.
Другие задачи: выдать готовые значения, прочитать Iterable, сделать один отложенный тик и смостить внешний callback. Какие фабрики подходят?
```

Операторы создания удобно разделить на группы: из готовых данных (`just`, `from*`), из ленивого вычисления (`fromCallable`, `defer`, `create`), по времени (`interval`, `timer`) и «вырожденные» сигналы (`empty`, `never`, `error`).

| Оператор | Описание | Пример |
|----------|---------|--------|
| `just(T, ...)` | Фиксированный набор элементов | `Observable.just(1, 2, 3)` |
| `fromIterable(Iterable)` | Из коллекции | `Observable.fromIterable(list)` |
| `fromArray(T[])` | Из массива | `Observable.fromArray(arr)` |
| `fromCallable(Callable)` | Из вызова (lazy) | `Observable.fromCallable(() -> fetchData())` |
| `create(ObservableOnSubscribe)` | Ручное управление | см. ниже |
| `range(start, count)` | Диапазон чисел | `Observable.range(1, 10)` |
| `interval(period, TimeUnit)` | Периодические тики | `Observable.interval(1, SECONDS)` |
| `timer(delay, TimeUnit)` | Один элемент с задержкой | `Observable.timer(5, SECONDS)` |
| `defer(Supplier)` | Ленивое создание | `Observable.defer(() -> Observable.just(getVal()))` |
| `empty()` | Пустой + complete | `Observable.empty()` |
| `never()` | Ничего не делает | `Observable.never()` |
| `error(Throwable)` | Сразу ошибка | `Observable.error(new Exception())` |

Главная ловушка – разница между `just` и ленивыми операторами. `just(getValue())` вычисляет аргумент **сразу при создании** `Observable`, ещё до подписки, поэтому для побочных эффектов (HTTP-вызов, чтение) нужны `fromCallable`/`defer`, которые откладывают работу до момента подписки. `create()` подходит для адаптации интерфейса с callback – когда нужен полный ручной контроль над `onNext/onComplete/onError`:

```java
// create() – полный контроль над испусканием
Observable<String> custom = Observable.create(emitter -> {
    try {
        List<String> data = loadFromDatabase();
        for (String item : data) {
            if (emitter.isDisposed()) return; // проверяем отписку
            emitter.onNext(item);
        }
        emitter.onComplete();
    } catch (Exception e) {
        emitter.onError(e);
    }
});
```

## Q14. В чём разница между `Observable.create()` и `Observable.defer()`?

```java
AtomicInteger state = new AtomicInteger(10);
var manual = Observable.<Integer>create(e -> {
    e.onNext(state.get());
    e.onComplete();
});
var factory = Observable.defer(() -> Observable.just(state.get()));
state.set(20);
var a = manual.test();
var b = factory.test();
state.set(30);
var c = factory.test();
```

Оба откладывают работу до подписки, но решают разные задачи:

- `create()` – даёт **полный ручной контроль** над эмиссией: вы сами вызываете `onNext/onComplete/onError` внутри колбэка. Используется, когда нужно «вручную» смостить нереактивный источник (callback API, слушатель) в `Observable`.
- `defer()` – это **фабрика**: он не создаёт `Observable` заранее, а откладывает само построение до момента подписки и вызывает фабрику заново для каждого подписчика. Фабрика может создать новый источник или вернуть уже существующий.

Главное отличие на практике – в том, **когда захватывается значение**. Без `defer` всё, что стоит в аргументе `just(...)`, вычисляется один раз при создании цепочки и «замораживается»; с `defer` вычисление происходит при каждой подписке:

```java
AtomicInteger state = new AtomicInteger(10);
Observable<Integer> eager = Observable.just(state.get());
Observable<Integer> lazy = Observable.defer(() -> Observable.just(state.get()));
Observable<Integer> manual = Observable.create(e -> {
    e.onNext(state.get());
    e.onComplete();
});
state.set(20);
eager.test().assertResult(10);
lazy.test().assertResult(20);
manual.test().assertResult(20);
state.set(30);
lazy.test().assertResult(30);
manual.test().assertResult(30);
```

## Q15. В чем разница между `map()` и `flatMap()`?

```java
var source = Observable.just(1, 2, 3);
// В первом выражении требуется Observable<Integer> с n * 10.
// Во втором callback возвращает Observable.just(n, n * 10).
// Все источники синхронные. Сравните, что окажется внутри Observable после map и flatMap.
```

```mermaid
graph LR
    S["Элемент n"] --> A["Функция возвращает n * 10"]
    S --> B["Функция возвращает Observable с n и n * 10"]
```

`map()` преобразует очередной элемент в одно значение. `flatMap()` подписывается на внутренний источник, возвращённый функцией, и передаёт его элементы дальше. Внутренний источник может выдать ноль, одно или несколько значений.

| Характеристика | `map()` | `flatMap()` |
|---------------|---------|------------|
| Возвращает | `T → R` (значение) | `T → Observable<R>` (поток) |
| Порядок | Сохраняет | Не гарантирует |
| Вложенность | 1:1 | 1:N (разворачивает) |
| Планировщик по умолчанию | Собственного нет | Собственного нет |

Почему `flatMap` не сохраняет порядок: результаты активных внутренних источников могут перемежаться. Для синхронных внутренних `just` в примере порядок получается последовательным. Если порядок важен – нужен `concatMap` (см. следующий вопрос).

```java
// map() – синхронная трансформация 1:1
Observable.just(1, 2, 3)
    .map(n -> n * 10)
    .subscribe(System.out::println); // 10, 20, 30

// flatMap() – каждый элемент превращается в поток
Observable.just(1, 2, 3)
    .flatMap(n -> Observable.just(n, n * 10))
    .subscribe(System.out::println); // 1, 10, 2, 20, 3, 30 (порядок не гарантирован)
```

```mermaid
graph LR
    subgraph "map(x → x * 10)"
        A1["1"] --> B1["10"]
        A2["2"] --> B2["20"]
        A3["3"] --> B3["30"]
    end
```

```mermaid
graph LR
    subgraph "flatMap(x → [x, x*10])"
        A1["1"] --> O1["Observable(1, 10)"]
        A2["2"] --> O2["Observable(2, 20)"]
        A3["3"] --> O3["Observable(3, 30)"]
        O1 --> M["merge"]
        O2 --> M
        O3 --> M
        M --> R["1, 10, 2, 20, 3, 30"]
    end
```

**Эмпирическое правило.** Возвращает простое значение → `map()`. Возвращает `Observable` (асинхронный вызов) → один из `*Map`-операторов, иначе получите «поток потоков» `Observable<Observable<R>>`, который надо разворачивать.

## Q16. (!) В чем разница между `flatMap()`, `concatMap()` и `switchMap()`?

```text
На вход сравниваемого оператора поступают поисковые запросы A в t=0 мс и B в t=50 мс. События ввода доходят до оператора сразу. На каждый запрос холодный внутренний источник даёт один ответ и завершается.
От своей подписки A ждёт 200 мс, B ждёт 30 мс. Ошибок нет. Какой оператор оставить, если после ввода B выдача A уже не нужна?
```

```mermaid
graph LR
    A["t=0 мс: запрос A"] --> B["t=50 мс: запрос B"]
    A --- D["A: задержка ответа 200 мс от подписки"]
    B --- E["B: задержка ответа 30 мс от подписки"]
```

Все три превращают элемент в `Observable` и разворачивают его – отличаются они тем, **как обращаются с уже запущенными внутренними потоками**. Это и есть критерий выбора.

| Оператор | Порядок | Параллельность | Поведение при новом элементе |
|----------|---------|---------------|----------------------------|
| `flatMap()` | Не сохраняет | Активные подписки могут перекрываться | Продолжает все |
| `concatMap()` | Сохраняет | Последовательно | Ждёт завершения текущего |
| `switchMap()` | Последний | Только последний | Отменяет предыдущий |

- **`flatMap`** – позволяет перекрывать внутренние подписки. Число активных источников можно ограничить перегрузкой с `maxConcurrency`. Очерёдность результатов разных источников зависит от времени их сигналов. Берут, когда важна скорость, а порядок не важен (например, независимые загрузки).
- **`concatMap`** – гарантия порядка ценой параллелизма: следующий внутренний поток стартует только после завершения предыдущего. Берут, когда порядок критичен (например, последовательность шагов).
- **`switchMap`** – «актуален только последний»: при новом элементе подписка на предыдущий внутренний поток отменяется. Уже доставленные результаты остаются, а остановка внешней работы зависит от поддержки отмены источником. Берут, когда устаревший результат не нужен – канонический случай – поиск-автодополнение, где ответ на старый запрос уже не интересен.

```java
// Перекрывающиеся I/O-вызовы, порядок результатов зависит от времени ответа
Observable.just("user/1", "user/2", "user/3")
    .flatMap(url -> apiClient.get(url).subscribeOn(Schedulers.io()))
    .subscribe(System.out::println);

// concatMap – последовательно, порядок гарантирован
Observable.just("user/1", "user/2", "user/3")
    .concatMap(url -> apiClient.get(url).subscribeOn(Schedulers.io()))
    .subscribe(System.out::println);

// Каждое событие ввода сразу поступает в switchMap.
// searchApi.search возвращает асинхронный Observable с одним ответом.
searchField.textChanges()
    .switchMap(query -> Observable.timer(300, TimeUnit.MILLISECONDS)
        .flatMap(ignored -> searchApi.search(query)))
    .subscribe(this::acceptSearchResult, this::handleSearchError);
```

```mermaid
graph TD
    A["Ввод A в 0 мс"] --> SA["switchMap: подписка на ветвь A"]
    SA -->|через 300 мс| RA["Старт запроса A"]
    B["Ввод B в 350 мс"] --> SB["switchMap: отмена ветви A, подписка на ветвь B"]
    SB -->|через 300 мс| RB["Старт запроса B"]
    RA -.->|Ответ в 500 мс при продолжении внешней работы| DROP["Подписчик его не получает"]
    RB -->|Ответ через 200 мс| RESULT["Подписчик получает B в 850 мс"]
```

В примере автодополнения результат проверяется у подписчика сразу после `switchMap`. Если каждый запрос отвечает через 200 мс, A стартует в 300 мс. Ввод B в 350 мс отменяет ветвь A, и подписчик получает только B в 850 мс. При `debounce(300, ...)` перед `switchMap` переключение произойдёт лишь в 650 мс, поэтому A успеет дойти до подписчика в 500 мс. Если между оператором и UI есть очередь доставки, результат, уже переданный в неё, может потребовать отдельной проверки актуальности при отображении.

В задаче с виртуальным временем `flatMap` выдаст B в 80 мс, затем A в 200 мс. `concatMap` выдаст A в 200 мс, затем B в 230 мс. `switchMap` отменит подписку на A при поступлении B и выдаст B в 80 мс.

## Q17. В чём разница между `concat()` и `merge()`?

```java
TestScheduler clock = new TestScheduler();
var first = Observable.just(1, 2, 3).delay(100, TimeUnit.MILLISECONDS, clock);
var second = Observable.just(4, 5, 6);
var a = Observable.concat(first, second).test();
var b = Observable.merge(first, second).test();
clock.advanceTimeBy(100, TimeUnit.MILLISECONDS);
```

Оба объединяют несколько `Observable` в один, но по-разному управляют подписками. `concat()` подписывается на источники **по очереди**: пока первый не завершился (`onComplete`), ко второму даже не подключается – отсюда строгий порядок. `merge()` не ждёт успешного завершения первого, чтобы подписаться на следующий и пробрасывает элементы по мере поступления – отсюда чередование и потенциально более высокая скорость.

| Оператор | Порядок | Подписка | Когда использовать |
|----------|---------|---------|-------------------|
| `concat()` | Сохраняет | Последовательно (следующий после завершения предыдущего) | Важен порядок |
| `merge()` | Не сохраняет | Активные подписки могут перекрываться | Важна скорость |

Прямое следствие: `concat()` с бесконечным первым источником никогда не дойдёт до второго (первый не завершается) – типичная ошибка; если оба бесконечных потока нужны одновременно, используют `merge()`.

```java
TestScheduler clock = new TestScheduler();
Observable<Integer> source1 = Observable.just(1, 2, 3)
    .delay(100, TimeUnit.MILLISECONDS, clock);
Observable<Integer> source2 = Observable.just(4, 5, 6);

// concat – сначала все из source1, потом из source2
Observable.concat(source1, source2)
    .subscribe(System.out::println); // до продвижения часов ничего не выводится

// merge – элементы чередуются, source2 может прийти раньше
Observable.merge(source1, source2)
    .subscribe(System.out::println); // сначала 4, 5, 6
clock.advanceTimeBy(100, TimeUnit.MILLISECONDS);
// concat затем печатает 1, 2, 3, 4, 5, 6. merge допечатывает 1, 2, 3.
```

Полезные варианты решают типичные проблемы базовых операторов:
- `mergeDelayError()` – не обрывает поток на первой же ошибке, а откладывает её до завершения всех источников (иначе одна упавшая ветка убьёт результаты остальных);
- `concatEager()` – компромисс между скоростью и порядком: может заранее подписываться на последующие источники в пределах `maxConcurrency`, но выдаёт результаты строго по порядку (как `concat`), буферизуя готовые. Полезно, когда хочется параллельной загрузки, но упорядоченного вывода.

## Q18. Можно ли иметь несколько операторов одного типа в одной цепочке?

```java
var source = Observable.just("  Hello, World!  ");
var result = source.map(String::trim)
    .map(s -> s.toUpperCase(Locale.ROOT))
    .map(s -> s + "!!!")
    .map(String::length);
result.subscribe(System.out::println);
```

Да, и это обычная практика. Поскольку каждый оператор возвращает новый `Observable`, на него можно навесить следующий – ограничений по количеству или повторению одного типа нет. Несколько `map` подряд часто читаются яснее, чем один большой с составной лямбдой: каждый шаг делает одно понятное преобразование.

```java
Observable.just("  Hello, World!  ")
    .map(String::trim)
    .map(s -> s.toUpperCase(Locale.ROOT))
    .map(s -> s + "!!!")
    .map(String::length)
    .subscribe(len -> System.out.println("Длина: " + len)); // 16
```

**Подводный камень** – читаемость и стоимость. Каждый оператор добавляет обёртку и небольшой overhead, а длинная цепочка из десятков шагов тяжело читается. Если один и тот же набор операторов повторяется в разных местах кода – его стоит вынести в переиспользуемый блок через `compose()` и [Transformer](#q22-что-такое-transformer-и-оператор-compose).

## Q19. (!) Какие операторы фильтрации есть в `RxJava`?

```text
Конечный поток 1, 1, 2, 2, 3, 1, 1. Для одной задачи нужно убрать только соседние повторы.
Для другой задачи оператор получает поисковый ввод и должен ждать 300 мс тишины; источник не завершается. Сопоставьте нужные операторы с условиями.
```

Фильтрующие операторы делятся на две группы: фильтрация **по содержимому/позиции** (`filter`, `take`, `skip`, `distinct`) и фильтрация **по времени** (`debounce`, `throttle*`, `sample`). Вторая группа особенно важна на собеседовании – именно ей гасят слишком частые события.

| Оператор | Описание |
|----------|---------|
| `filter(Predicate)` | Пропускает элементы по условию |
| `take(n)` | Берёт первые N элементов |
| `takeLast(n)` | Берёт последние N элементов |
| `skip(n)` | Пропускает первые N элементов |
| `distinct()` | Убирает дубликаты |
| `distinctUntilChanged()` | Убирает последовательные дубликаты |
| `debounce(time, unit)` | Выдаёт после паузы, при нормальном завершении выдаёт оставшийся элемент сразу |
| `throttleFirst(time, unit)` | Пропускает элемент и закрывает приём на заданный интервал |
| `throttleLast(time, unit)` | Последний элемент в каждом окне (= `sample()`) |
| `elementAt(index)` | Элемент по индексу |
| `firstElement()` / `lastElement()` | Первый / последний элемент |

Частая путаница – `debounce` против `throttle`. `debounce` ждёт **тишины**: пропускает элемент, только если после него N миллисекунд ничего не приходило (идеально для поиска – реагируем, когда пользователь перестал печатать). `throttleFirst` открывает период подавления после выдачи элемента. `throttleLast` выбирает последнее значение с предыдущего периодического тика (идеально для защиты от дабл-кликов или ограничения частоты).

```java
// distinctUntilChanged – игнорирует повторяющиеся подряд значения
Observable.just(1, 1, 2, 2, 3, 1, 1)
    .distinctUntilChanged()
    .subscribe(System.out::println); // 1, 2, 3, 1

// debounce – типичное применение для поиска
searchInput.textChanges()
    .debounce(300, TimeUnit.MILLISECONDS)
    .distinctUntilChanged()
    .switchMap(query -> searchApi.search(query))
    .subscribe(this::showResults);
```

## Q20. Какие операторы агрегации есть в `RxJava`?

```java
var numbers = Observable.range(1, 5);
var finishedTotal = numbers.reduce(0, Integer::sum);
var runningTotals = numbers.scan(0, Integer::sum);
// Каждая подписка начинается с собственного аккумулятора 0.
// Сравните тип результата и моменты доставки.
```

Агрегирующие операторы сворачивают весь поток в один результат. Большинство из них возвращают `Single`/`Maybe`, а не `Observable`, – потому что результат один. Из этого следует важное свойство: чтобы выдать результат, оператору нужно дождаться `onComplete` источника, поэтому на **бесконечном** потоке `reduce`/`toList`/`count` зависнут навсегда.

| Оператор | Описание | Результат |
|----------|---------|----------|
| `reduce(BiFunction)` / `reduce(seed, BiFunction)` | Свёртка без начального значения / с ним | `Maybe<T>` / `Single<R>` |
| `scan(BiFunction)` | Промежуточные результаты свёртки | `Observable<T>` |
| `count()` | Количество элементов | `Single<Long>` |
| `toList()` | Собирает в `List` | `Single<List<T>>` |
| `toMap(keySelector)` | Собирает в `Map` | `Single<Map<K,V>>` |
| `collect(Supplier, BiConsumer)` | Произвольная аккумуляция | `Single<C>` |

Ключевая пара – `reduce` против `scan`. `reduce` выдаёт **только финал** свёртки (одно значение), а `scan` испускает **каждый промежуточный аккумулятор** – то есть остаётся `Observable` и работает даже на бесконечном потоке (его удобно использовать для «бегущего» состояния: running total, текущий баланс).

```java
// reduce – сумма всех элементов
Observable.range(1, 5)
    .reduce(0, Integer::sum)
    .subscribe(sum -> System.out.println("Сумма: " + sum)); // 15

// scan – промежуточные суммы
Observable.range(1, 5)
    .scan(0, Integer::sum)
    .subscribe(System.out::println); // 0, 1, 3, 6, 10, 15

// toMap
Observable.just("apple", "banana", "cherry")
    .toMap(String::length) // ключ = длина
    .subscribe(System.out::println); // {5=apple, 6=cherry} – banana перезаписан cherry (коллизия ключа 6)
```

## Q21. (!) Можно ли создавать собственные операторы в `RxJava`?

```text
RxJava 3. Для общего преобразования есть две задачи: собрать готовые map и filter в повторно используемую стадию;
перехватить Observer и при этом передать downstream Disposable, данные и терминальный сигнал. Какие точки расширения подходят?
```

Да, и есть два уровня. Важно их различать: один работает с отдельными элементами (`Observer`), другой – со всей цепочкой (`Observable`).

**1. Через `ObservableOperator` + `lift()` (низкоуровневый)** – вы перехватываете уровень `Observer` и вручную пробрасываете каждый `onNext/onError/onComplete`. Даёт максимальный контроль, но требует аккуратности (легко нарушить контракт или потерять disposable):

```java
public class SquareOperator implements ObservableOperator<Integer, Integer> {
    @Override
    public Observer<? super Integer> apply(Observer<? super Integer> observer) {
        return new Observer<Integer>() {
            @Override
            public void onSubscribe(Disposable d) { observer.onSubscribe(d); }
            @Override
            public void onNext(Integer value) {
                observer.onNext(value * value);
            }
            @Override
            public void onError(Throwable e) { observer.onError(e); }
            @Override
            public void onComplete() { observer.onComplete(); }
        };
    }
}

// Использование через lift()
Observable.range(1, 5)
    .lift(new SquareOperator())
    .subscribe(System.out::println); // 1, 4, 9, 16, 25
```

**2. Через `compose()` и `ObservableTransformer` (рекомендуемый)** – вы работаете на уровне готовых операторов, комбинируя их в переиспользуемый блок (подробнее – в следующем вопросе).

**Рекомендация.** `lift()` нужен крайне редко – почти всё, что хочется «своим оператором», на деле собирается из существующих операторов. Для композиции готовых операторов подходит `compose()` + `Transformer`: он проще, безопаснее (не надо вручную соблюдать контракт `Observer`) и легче тестируется.

## Q22. (!) Что такое `Transformer` и оператор `compose()`?

```text
Две цепочки обрабатывают строки разных источников. В каждой нужны trim и отбрасывание пустых значений.
Часть должна собираться один раз на вызов оператора сборки и применяться ко всему Observable. Какой интерфейс и оператор подходят?
```

`ObservableTransformer` – это способ упаковать кусок цепочки операторов в переиспользуемый объект, а `compose()` – оператор, который этот объект вставляет в цепочку. Проблема, которую они решают: одни и те же связки (например, «всё на io-поток, результат на main + retry») копируются по всему коду. `Transformer` выносит такую связку в одно место – получается DRY, а заодно эту логику можно протестировать отдельно.

```java
ObservableTransformer<String, String> normalize =
    upstream -> upstream.map(String::trim).filter(s -> !s.isEmpty());

Observable.just("  Анна ", " ").compose(normalize)
    .test().assertResult("Анна");
Observable.just(" ", " Борис ").compose(normalize)
    .test().assertResult("Борис");
```

Преимущества `compose()` перед `lift()`:
- работает на уровне `Observable`, а не `Observer` – вы просто комбинируете готовые операторы, не трогая низкоуровневый контракт;
- не нужно вручную пробрасывать `onNext/onError/onComplete` – а значит, меньше шансов нарушить контракт или допустить утечку;
- блок логики (retry, переключение потоков) тестируется изолированно, как обычная функция.

**Частая ошибка** – путать `compose()` и `flatMap()`. `compose()` срабатывает при вызове `compose()` во время сборки цепочки и применяется ко всему потоку; `flatMap()` вызывается на **каждый** элемент. Для переиспользуемых блоков нужен именно `compose()`.

## Q23. (!) Что такое `Scheduler`? Какие `Schedulers` есть в `RxJava`?

```text
Цепочка начинается с блокирующего чтения. После него выполняется разбор, который нагружает CPU, затем обновляется Android View.
Какие Scheduler подходят каждому этапу? Для Android доступен RxAndroid 3.x.
```

```mermaid
graph LR
    A["Блокирующее чтение"] --> B["Обработка на CPU"] --> C["Обновление Android View"]
```

`Scheduler` задаёт, где и когда выполнять задачи. Это может быть общий пул, один поток, очередь текущего потока или виртуальный планировщик. Оператор использует его, если он явно указан или если он предусмотрен перегрузкой API.

| Scheduler | Пул потоков | Назначение |
|-----------|-----------|-----------|
| `Schedulers.io()` | Кешированный (растущий) | I/O: сетевые вызовы, БД, файлы |
| `Schedulers.computation()` | Фиксированный. По умолчанию по числу процессоров, доступных JVM | CPU-bound: вычисления, парсинг |
| `Schedulers.newThread()` | Новый поток на каждый Worker | Редко используется |
| `Schedulers.single()` | Один поток | Последовательное выполнение |
| `Schedulers.trampoline()` | Текущий поток (FIFO-очередь) | Тестирование |
| `Schedulers.from(Executor)` | Пользовательский Executor | Кастомный пул |
| `AndroidSchedulers.mainThread()` | UI-поток (Android, RxAndroid 3.x) | Обновление UI |

Главное – правильно выбрать между `io()` и `computation()`, иначе можно положить производительность:

- **`io()`** для операций, которые **ждут** (сеть, диск, БД). Пул кешированный и почти неограниченно растёт, потому что ждущие потоки дёшевы и их может понадобиться много.
- **`computation()`** для операций, которые **грузят CPU** (вычисления, парсинг). В RxJava 3.1.12 размер берётся из `Runtime.availableProcessors()`. Свойство `rx3.computation-threads` позволяет уменьшить его до положительного значения перед инициализацией планировщика.

Типичная ошибка – гонять CPU-bound задачи на `io()`: безграничный пул наплодит сотни потоков, и они начнут конкурировать за ядра.

```mermaid
graph TD
    A["Подписка на цепочку"] -->|subscribeOn io| B["Запуск fromCallable на I/O"]
    B --> C["Блокирующее чтение"]
    C -->|observeOn computation| D["Доставка данных на computation"]
    D --> E["map: разбор данных на CPU"]
    E -->|observeOn mainThread| F["Доставка результата на Android main"]
    F --> G["Обновление View"]
```

```java
Observable.fromCallable(() -> loadDataFromNetwork()) // I/O
    .subscribeOn(Schedulers.io())          // загрузка в io-пуле
    .observeOn(Schedulers.computation())   // парсинг на computation
    .map(data -> parseJson(data))
    .observeOn(AndroidSchedulers.mainThread()) // UI-обновление на main
    .subscribe(result -> textView.setText(result));
```

## Q24. (!) В чем разница между `observeOn()` и `subscribeOn()`?

```java
// trace фиксирует точку вызова и текущий поток.
Observable.fromCallable(() -> {
    trace("source");
    return 1;
})
.subscribeOn(Schedulers.io())
.map(n -> { trace("map1"); return n * 2; })
.observeOn(Schedulers.computation())
.map(n -> { trace("map2"); return n + 1; })
.observeOn(Schedulers.single())
.subscribe(n -> trace("onNext"));
```

```mermaid
graph LR
    S["fromCallable"] --> A["subscribeOn io"] --> M["map1"] --> B["observeOn computation"] --> N["map2"] --> C["observeOn single"] --> Z["onNext"]
```

`subscribeOn` планирует подписку на участок выше себя. У синхронного источника там же выполняется генерация. `observeOn` планирует доставку значений и терминального сигнала ниже себя. Он не переносит подписку на upstream. У источников с собственным планировщиком, например `interval`, место эмиссии задаёт сам источник.

| Аспект | `subscribeOn()` | `observeOn()` |
|--------|-----------------|-----------------|
| Что планирует | Подписку на upstream | Доставку сигналов downstream |
| Наблюдаемый эффект | Синхронная генерация происходит на планировщике подписки | Последующий `map` получает значения на планировщике доставки |
| Несколько операторов | Каждый звеном планирует свой участок подписки | Каждый задаёт новую границу доставки |

Канонический сценарий – «загрузить в фоне, показать на UI»: `subscribeOn(io())` уводит сетевой вызов с главного потока, а `observeOn(mainThread())` возвращает результат на UI-поток для отрисовки.

```java
Observable.just(1, 2, 3)                    // создание цепочки на вызывающем потоке
    .subscribeOn(Schedulers.io())            // всё upstream → io thread
    .map(n -> {
        log("map1: " + Thread.currentThread()); // io thread
        return n * 2;
    })
    .observeOn(Schedulers.computation())     // переключаем на computation
    .map(n -> {
        log("map2: " + Thread.currentThread()); // computation thread
        return n + 1;
    })
    .observeOn(Schedulers.single())          // переключаем на single
    .subscribe(v -> {
        log("subscribe: " + Thread.currentThread()); // single thread
    });
```

```mermaid
graph LR
    S["Source"] -->|"subscribeOn(io)"| M1["map × 2<br/>io thread"]
    M1 -->|"observeOn(computation)"| M2["map + 1<br/>computation thread"]
    M2 -->|"observeOn(single)"| SUB["subscribe<br/>single thread"]
```

## Q25. (!) Что произойдет, если несколько `subscribeOn()` в цепочке?

```java
TestScheduler a = new TestScheduler();
TestScheduler b = new TestScheduler();
// trace добавляет метку в общий список.
var chain = Observable.fromCallable(() -> { trace("source"); return 7; })
    .subscribeOn(a)
    .doOnSubscribe(d -> trace("between"))
    .subscribeOn(b);
var result = chain.test();
b.triggerActions();
a.triggerActions();
```

Оба `subscribeOn` планируют свои участки подписки. Внешний планирует вход в участок между операторами, внутренний затем планирует подписку на источник. У синхронного источника именно ближайший к нему `subscribeOn` определяет поток генерации. Колбэк `doOnSubscribe` между ними может выполниться на внешнем планировщике.

```java
TestScheduler a = new TestScheduler();
TestScheduler b = new TestScheduler();
List<String> trace = new ArrayList<>();
var result = Observable.fromCallable(() -> {
        trace.add("source");
        return 7;
    })
    .subscribeOn(a)
    .doOnSubscribe(d -> trace.add("between"))
    .subscribeOn(b)
    .test();

b.triggerActions();
result.assertNoValues();
a.triggerActions();
result.assertResult(7);
// trace содержит "between", затем "source".
```

## Q26. Что произойдет, если несколько `observeOn()` в цепочке?

```text
Observable.just(1) синхронен. Цепочка: subscribeOn(io), observeOn(computation), map(calc), observeOn(single), subscribe(save).
Стандартные планировщики RxJava 3, глобальные hooks не заданы. Где выполнятся calc и save?
```

Каждый `observeOn()` планирует доставку сигналов ниже своей позиции. В этом примере синхронный `map(calc)` получает значения на `computation`, а `save` получает результат на `single`. Каждый `subscribeOn()` планирует вход в свой участок upstream. Поэтому в Q25 разные границы влияют на `between` и `source`.

```java
Observable.just(1, 2, 3)
    .subscribeOn(Schedulers.io())              // генерация на io
    .observeOn(Schedulers.computation())       // переключаем на computation
    .map(n -> {
        // выполняется на computation thread
        return heavyCalculation(n);
    })
    .observeOn(Schedulers.single())            // переключаем на single
    .subscribe(result -> {
        // выполняется на single thread
        saveToLog(result);
    });
```

**Сценарий применения** – конвейер с разнородными этапами: загрузка (io) → парсинг/вычисления (computation) → сохранение → обновление UI (main). Каждый `observeOn` переводит поток на правильный `Scheduler` для следующего этапа.

## Q27. (!) Как данные передаются в `RxJava` по умолчанию — синхронно или асинхронно?

```java
trace("before");
Observable.just(1, 2, 3)
    .map(n -> { trace("map"); return n * 2; })
    .subscribe(n -> trace("onNext"));
trace("after");
// trace записывает метку и текущий поток. Источник синхронный; Scheduler не задан.
```

`Observable.just(...).map(...)` без границ планирования синхронно вызовет колбэки внутри `subscribe()` на вызывающем потоке. С другой стороны, `PublishSubject` возвращает управление из `subscribe()` и впоследствии доставляет сигнал с потока, вызвавшего `onNext`. У временных фабрик и операторов есть перегрузки со своими планировщиками.

```java
System.out.println("Поток: " + Thread.currentThread().getName()); // main

Observable.just(1, 2, 3)
    .map(n -> {
        System.out.println("map: " + Thread.currentThread().getName()); // main
        return n * 2;
    })
    .subscribe(v ->
        System.out.println("sub: " + Thread.currentThread().getName()) // main
    );
// Всё выполняется синхронно на main thread
```

Это популярное заблуждение на собеседовании: многие думают, что `RxJava` сама раскидывает работу по фоновым потокам. Нет – реактивность и многопоточность это разные вещи. На синхронном источнике тяжёлый `map` тоже исполнится на вызывающем потоке. Если подписка сделана из UI, тяжёлая работа задержит его обновление.

## Q28. (!) Поддерживает ли `RxJava` параллелизм?

```text
Независимо обрабатываем 100 CPU-bound заданий, каждое преобразуется в один результат.
Порядок выдачи не важен. Требуются максимум четыре активные внутренние задачи и сериализованные сигналы итоговому потребителю.
```

Да, поддерживает, но не «из коробки»: по контракту цепочка `Observable` обрабатывает элементы **последовательно** (оператор не получит следующий элемент, пока не отдал предыдущий). Параллелизм надо организовать явно – есть три основных способа.

**1. `flatMap()` + `subscribeOn()` на каждом внутреннем `Observable`.** Идея: завернуть каждый элемент в свой `Observable` и увести его на отдельный поток – тогда `flatMap` запустит их параллельно. Простой и гибкий приём, но без контроля числа потоков можно перегрузить пул:

```java
Observable.range(1, 10)
    .flatMap(num ->
        Observable.just(num)
            .subscribeOn(Schedulers.computation())
            .map(this::heavyCalculation)
    )
    .subscribe(result -> System.out.println(result));
```

**2. `ParallelFlowable` (есть в RxJava 3)** – специальный API для честного параллелизма: `parallel()` разбивает поток на N «рельсов», `runOn()` назначает им `Scheduler`, а `sequential()` собирает результаты обратно в один поток. Подходит для независимых CPU-bound вычислений. `sequential()` объединяет результаты без гарантии исходного порядка:

```java
Flowable.range(1, 10)
    .parallel()                         // разбиваем на параллельные «рельсы»
    .runOn(Schedulers.computation())    // назначаем Scheduler
    .map(this::heavyCalculation)
    .sequential()                       // собираем обратно
    .subscribe(System.out::println);
```

**3. `merge()` нескольких независимых `Observable`, каждый на своём `Scheduler`.** Подходит, когда параллелить нужно не однотипный поток, а несколько разных источников (например, два независимых API-вызова), и затем слить их результаты:

```java
Observable<Data> source1 = api.getData1().subscribeOn(Schedulers.io());
Observable<Data> source2 = api.getData2().subscribeOn(Schedulers.io());
Observable.merge(source1, source2)
    .subscribe(this::process);
```

## Q29. (!) Что такое `Subject`? Какие типы `Subject` существуют?

```text
Наблюдатель подписывается после onNext(1), onNext(2), до onNext(3) и onComplete(). Все действия в одном потоке.
Сравните PublishSubject, незавершённый BehaviorSubject, ReplaySubject без лимита и AsyncSubject.
```

```mermaid
graph LR
    A["onNext 1"] --> B["onNext 2"] --> S["Подписка"] --> C["onNext 3"] --> D["onComplete"]
```

`Subject` – это объект, который одновременно и `Observable`, и `Observer`: в него можно «вручную» класть элементы через `onNext()`, и он раздаёт их подписчикам. Поэтому `Subject` – главный **мост между императивным и реактивным миром**: им оборачивают callback-источники, event bus, ручные триггеры, у которых нет готового `Observable`.

Типы отличаются тем, **что увидит подписчик, пришедший с опозданием** – этот критерий и определяет выбор:

| Тип Subject | Поведение для нового подписчика |
|-------------|-------------------------------|
| `PublishSubject` | Получает только будущие элементы |
| `BehaviorSubject` | Получает последний + будущие |
| `ReplaySubject` | Получает сохранённые прошлые и будущие, с учётом настроенного буфера |
| `AsyncSubject` | Получает только последний элемент (после `onComplete`) |
| `UnicastSubject` | Один подписчик, буферизация до подписки |

Практический ориентир: `PublishSubject` – для событий «здесь и сейчас» (клики); `BehaviorSubject` – для **состояния**, у которого всегда есть «текущее значение» (новый подписчик сразу должен его получить); `ReplaySubject` – когда подписчику нужна полная история (осторожно с памятью).

```java
// BehaviorSubject – хранит последнее значение
BehaviorSubject<String> subject = BehaviorSubject.createDefault("initial");
subject.onNext("A");
subject.onNext("B");

subject.subscribe(v -> System.out.println("Sub1: " + v)); // Sub1: B
subject.onNext("C");
// Sub1: C

subject.subscribe(v -> System.out.println("Sub2: " + v)); // Sub2: C
```

```mermaid
graph LR
    subgraph "PublishSubject"
        PS["onNext: 1,2,3,4,5"]
        PS -->|"subscribe при 3"| S1["Sub: 3,4,5"]
    end
    subgraph "BehaviorSubject"
        BS["onNext: 1,2,3,4,5"]
        BS -->|"subscribe при 3"| S2["Sub: 2,3,4,5"]
    end
    subgraph "ReplaySubject"
        RS["onNext: 1,2,3,4,5"]
        RS -->|"subscribe при 3"| S3["Sub: 1,2,3,4,5"]
    end
```

Вызовы `onNext/onError/onComplete` должны быть сериализованы. Для нескольких производителей используйте `toSerialized()`. После завершения `BehaviorSubject` очищает последнее значение. Поздний подписчик получает только терминальный сигнал.

## Q30. В чем разница между `Subject` и `RxRelay`?

```text
Выберите вход для долгоживущей шины RxJava 3 с RxRelay 3.0.1. Через публичный вход можно передать событие.
Отдельные подписки отменяются. Закрывать общую шину через публичный вход нельзя.
```

`Relay` (библиотека `RxRelay` от Jake Wharton) – это `Subject` без терминальных событий: у него нет методов `onComplete()`/`onError()` вообще, вместо `onNext()` – `accept()`. Зачем это нужно: главная боль `Subject` в роли event bus – его можно случайно «закрыть». Стоит где-то в коде вызвать `onComplete()` (или прилететь `onError`), и шина мертва навсегда – все будущие подписчики не получат ничего. `Relay` подходит для общей шины без собственного терминального сигнала. Отдельная подписка по-прежнему отменяется через `Disposable`, а downstream-оператор может завершить производную цепочку.

| Аспект | `Subject` | `RxRelay` |
|--------|----------|-----------|
| Библиотека | `RxJava` (встроенный) | Отдельная (`com.jakewharton.rxrelay3`) |
| `onComplete()`/`onError()` | Завершает поток | Метода нет (завершить нельзя) |
| Типичное применение | Мост к реактивным потокам | Event bus, UI events |
| Риск случайного завершения | Да | Нет |

```java
// Subject – может быть случайно завершён
PublishSubject<String> subject = PublishSubject.create();
subject.onNext("A");
subject.onComplete(); // новые подписчики получат onComplete
subject.onNext("B");  // игнорируется

// Relay – защита от случайного завершения
PublishRelay<String> relay = PublishRelay.create();
relay.accept("A");
relay.accept("B"); // всегда работает
```

## Q31. (!) Что такое `backpressure` (противодавление)?

```text
Publisher имеет 100 готовых элементов. Subscriber при подписке вызывает request(10), новых запросов пока нет.
Сравните это с callback-источником, у которого нет механизма паузы и который отправляет все 100 значений сам.
```

```mermaid
graph LR
    P["100 готовых элементов"] --- C["Подписчик вызвал request 10 один раз"]
```

Backpressure согласует темп выдачи со спросом. Подписчик `Flowable` увеличивает разрешённое число `onNext` через `request(n)`. Источник с поддержкой спроса не превышает этот объём. Если внешний генератор нельзя приостановить, адаптеру нужна политика для событий сверх спроса.

Если темп не согласован, лишние элементы где-то копятся, и это выливается в одну из бед:
- `MissingBackpressureException` (в `RxJava 2+`) – оператор обнаружил переполнение и аварийно завершился;
- `OutOfMemoryError` – неограниченный буфер рос, пока не съел память;
- потеря данных – если элементы просто отбрасываются.

```mermaid
graph LR
    P["Источник поддерживает спрос"] -->|"до 10 onNext"| C["Подписчик"]
    C -->|"request(10)"| P
    H["Внешний источник без паузы"] --> B["Адаптер с политикой переполнения"]
    B -->|"до 10 onNext для стратегий со спросом"| C2["Подписчик запросил 10"]
```

**Ключевой факт для собеседования.** Из многоэлементных базовых типов RxJava 3 спрос учитывает `Flowable` – у него есть `request(n)`. `Observable` backpressure **не поддерживает** принципиально: для перегрузки при этом нужны другие средства, например ограничение частоты или смена типа с явной политикой. Поэтому выбор `Observable` vs `Flowable` – это в первую очередь вопрос «нужен ли мне backpressure». Подробнее – в [вопросах по Spring WebFlux](../frameworks/spring/spring-webflux-interview.md), где `Reactor` использует тот же протокол спроса.

## Q32. (!) В чём разница между `Observable` и `Flowable`?

```text
Оба конечных источника получают значения 1, 2, 3. Для Flowable.fromIterable подписчик начинает с 0 и затем вызывает request(2).
Для Observable.fromIterable наблюдатель подписывается без отмены. Сравните выдачу и возможность контролировать спрос.
```

Это два класса для потока из 0..N элементов; разница одна, но определяющая – **backpressure**. `Flowable` реализует `Reactive Streams` (`Publisher` с `request(n)`), поэтому потребитель может управлять темпом; `Observable` этого механизма не имеет и просто проталкивает всё подряд.

| Аспект | `Observable` | `Flowable` |
|--------|-------------|-----------|
| Backpressure | Нет | Да (`Reactive Streams`) |
| Дозирование выхода | Отсутствует `request(n)` | Количество элементов учитывается по спросу |
| Когда использовать | Спрос подписчика учитывать не требуется | Источник поддерживает спрос или требуется политика адаптации |
| Базовый интерфейс | `ObservableSource` | `org.reactivestreams.Publisher` |

Выбор зависит от границ очередей, допустимых потерь и способности upstream работать по спросу. Универсального порога по числу элементов нет.

```java
Observable<Integer> events = Observable.just(1, 2, 3);
events.test().assertResult(1, 2, 3);

Flowable<Integer> readings = Flowable.fromIterable(List.of(1, 2, 3));
var subscriber = readings.test(0);
subscriber.assertNoValues();
subscriber.requestMore(2).assertValues(1, 2).assertNotComplete();
subscriber.requestMore(1).assertResult(1, 2, 3);
```

При чтении большого файла источник должен извлекать строки по спросу и закрывать reader при отмене и завершении. Цикл с `Flowable.create(..., BUFFER)` лишь переносит непрочитанный downstream объём в память.

Конвертация возможна в обе стороны, но обратите внимание на асимметрию:
- `Observable.toFlowable(BackpressureStrategy)` → `Flowable`. Параметр обязателен: у `Observable` нет backpressure, поэтому нужно явно указать, что делать при переполнении (буферизовать, дропать и т.д.);
- `Flowable.toObservable()` → `Observable`. Параметр не нужен, но **backpressure теряется** – после конвертации `request(n)` уже не работает.

## Q33. (!) Какие стратегии `BackpressureStrategy` существуют?

```text
Callback-источник выдаёт 1, 2, 3 до первого запроса. Он ещё не завершился. Flowable.create использует одну из стандартных BackpressureStrategy.
У подписчика начальный спрос 0, затем request(1). Сравните данные и ошибки для разных стратегий.
```

`BackpressureStrategy` – это ответ на вопрос «что делать с лишними элементами, когда потребитель не успевает». Стратегии различаются тем, чем они жертвуют: памятью (`BUFFER`), полнотой данных (`DROP`, `LATEST`) или живучестью потока (`ERROR`).

| Стратегия | Поведение при отсутствии спроса |
|-----------|--------------------------|
| `BUFFER` | Буферизует все элементы (может привести к `OOM`) |
| `DROP` | Отбрасывает элементы, которые не могут быть обработаны |
| `LATEST` | Хранит только последний элемент, предыдущие отбрасывает |
| `ERROR` | Передаёт `onError(MissingBackpressureException)` |
| `MISSING` | Без стратегии – вы сами управляете через `onBackpressure*()` |

Как выбрать: терять данные нельзя и всплески короткие → `BUFFER` (но следите за памятью); потеря допустима → `DROP`; важно только самое свежее значение (UI, текущая позиция) → `LATEST`; хотите явно ловить ситуацию переполнения в тестах/протоколах → `ERROR`. Разница `DROP` и `LATEST` тонкая: `DROP` отбрасывает **новые** элементы при нулевом остатке спроса, а `LATEST` всегда держит **самый последний**, выкидывая промежуточные.

```java
// Ограниченная очередь с потерями. BackpressureStrategy.BUFFER хранит все элементы.
Flowable.interval(1, TimeUnit.MILLISECONDS)
    .onBackpressureBuffer(1000, // максимум 1000 элементов в буфере
        () -> System.out.println("Буфер переполнен!"),
        BackpressureOverflowStrategy.DROP_OLDEST)
    .observeOn(Schedulers.computation())
    .subscribe(this::slowProcess);

// DROP – для метрик, где допустима потеря отдельных значений
Flowable.interval(1, TimeUnit.MILLISECONDS)
    .onBackpressureDrop(dropped ->
        System.out.println("Отброшен: " + dropped))
    .observeOn(Schedulers.computation())
    .subscribe(this::process);

// Источник выдаёт три значения сразу при подписке и остаётся открытым.
Flowable<Integer> latest = Flowable.create(emitter -> {
    emitter.onNext(1);
    emitter.onNext(2);
    emitter.onNext(3);
}, BackpressureStrategy.LATEST);

var direct = latest.test(0L);
direct.assertEmpty();
direct.requestMore(1).assertValues(3).assertNotComplete().assertNoErrors();
direct.cancel();

var clock = new TestScheduler();
var requests = new ArrayList<Long>();
var queued = latest.doOnRequest(requests::add).observeOn(clock, false, 4).test(0L);
clock.triggerActions();
queued.assertEmpty();
assertEquals(List.of(4L), requests);
queued.requestMore(1);
clock.triggerActions();
queued.assertValues(1).assertNotComplete().assertNoErrors();
queued.cancel();
```

Слот `LATEST` относится к спросу ближайшего downstream. При прямой подписке с нулевым спросом в слоте остаётся 3. В составной цепочке `observeOn` заранее запрашивает 4 элемента и успевает принять 1, 2 и 3 в свою очередь. На первый запрос конечного подписчика очередь выдаёт 1. Слот адаптера не заменяет элементы, уже принятые следующей стадией.

## Q34. Как решить проблемы с `backpressure`?

```text
Данные терять нельзя, источник умеет приостанавливать выдачу между запросами. Потребитель последовательно обрабатывает пачки по 100.
Долговременный темп источника выше предельной скорости обработки. Где ограничить спрос и что дадут batching и параллелизм?
```

Сначала определите, может ли upstream приостановить выдачу и допустимы ли потери. Источнику, который выдаёт по запросу, достаточно передавать спрос. Неостанавливаемый источник требует ограничения работы, ёмкости очереди и политики отказа или документированной потери.

**1. Перейти с `Observable` на `Flowable`.** Самое прямое решение: это работает при источнике, который учитывает `request(n)`. Адаптер с `BUFFER` не заставляет внешний источник замедлиться:

```java
Flowable<Integer> source = Flowable.range(1, 10);
var subscriber = source.test(0);
subscriber.requestMore(4);
subscriber.assertValues(1, 2, 3, 4).assertNotComplete();
```

**2. Снизить темп: ограничение скорости и группировка.** `sample` уменьшает число доставленных событий за счёт потерь. `buffer` и `window` меняют единицу работы. При длительном превышении пропускной способности нужна отдельная политика ёмкости и перегрузки.

```java
source
    .sample(100, TimeUnit.MILLISECONDS)   // потери допустимы, выборка раз в 100 мс
    .subscribe(this::process);

source
    .buffer(100)                                 // группами по 100
    .subscribe(batch -> processBatch(batch));

source
    .window(1, TimeUnit.SECONDS)                 // окна по 1 секунде
    .flatMapSingle(Flowable::toList)
    .subscribe(batch -> processBatch(batch));
```

В примерах выше `subscribe(Consumer)` автоматически выдаёт неограниченный спрос. Чтобы держать одну пачку на обработке, подписчик запрашивает следующую только после успешного завершения текущей. Для асинхронной обработки следующий запрос делается из колбэка её успешного завершения. При отказе нужна явная политика обработки ошибки.

```java
var requested = new ArrayList<Long>();
var batches = Flowable.range(1, 200)
    .doOnRequest(requested::add)
    .buffer(100)
    .test(0L);

batches.assertEmpty();
assertEquals(List.of(), requested);
batches.requestMore(1);
batches.assertValueCount(1).assertNotComplete().assertNoErrors();
assertEquals(List.of(100L), requested);

// Имитируем завершение обработки первой пачки.
batches.requestMore(1);
batches.assertValueCount(2).assertComplete().assertNoErrors();
assertEquals(List.of(100L, 100L), requested);
```

**3. Ускорить потребителя через параллелизм.** Если узкое место – обработка, разнесём её на несколько «рельсов», чтобы потребитель в сумме успевал за производителем:

```java
source.parallel(4)
    .runOn(Schedulers.computation())
    .map(this::process)
    .sequential()
    .subscribe();
```

**4. Явно задать политику переполнения через `onBackpressure*`.** Когда производителя замедлить нельзя (внешний hot-источник), решаем, чем жертвовать: буфером с ограничением, дропом старых или новых элементов:

```java
source
    // Только если потеря старейших элементов допустима.
    .onBackpressureBuffer(1024, () -> log.warn("buffer full"), BackpressureOverflowStrategy.DROP_OLDEST)
    .subscribe(this::process);
```

## Q35. (!) Какие операторы обработки ошибок вы знаете в `RxJava`?

```text
На каждой подписке источник успевает выдать 1, затем IOException. Есть допустимый дефолт 9 и резервный источник 8, 7.
Сравните подстановку значения, переход на резерв и один повтор подписки без задержки.
```

Операторы обработки ошибок делятся на три стратегии: **подменить** результат (`onErrorReturn*`), **переключиться** на запасной источник (`onErrorResumeNext`) и **повторить** попытку (`retry*`). Отдельно стоит `doOnError` – он только наблюдает (логирование), но саму ошибку не гасит.

| Оператор | Поведение |
|----------|----------|
| `onErrorReturn(Function)` | Заменяет ошибку на значение по умолчанию |
| `onErrorReturnItem(T)` | Заменяет ошибку на конкретное значение |
| `onErrorResumeNext(Function)` | Заменяет ошибку на альтернативный `Observable` |
| `onErrorComplete()` | Превращает ошибку в `onComplete` |
| `retry()` | Повторяет подписку при ошибке |
| `retry(long count)` | Разрешает до N повторных подписок после первой |
| `retryWhen(Function)` | Условная логика повтора с задержкой |
| `doOnError(Consumer)` | Side-effect при ошибке (не перехватывает) |

Как выбирать: есть осмысленное значение по умолчанию (пустой список, кэш) → `onErrorReturn`; есть запасной источник (другой сервис, локальный кэш) → `onErrorResumeNext`; ошибка временная и повтор имеет смысл (сетевой сбой, таймаут) → `retry`/`retryWhen`. Важно помнить: `retry()` без задержки немедленно бомбит сервис повторами, поэтому для production почти всегда нужен `retryWhen` с backoff (см. [Q44](#q44--как-реализовать-паттерн-retry-с-exponential-backoff-в-rxjava)).

```java
Observable<Integer> upstream = Observable.concat(
    Observable.just(1), Observable.error(new IOException("offline")));
upstream.onErrorReturnItem(9).test().assertResult(1, 9);
upstream.onErrorResumeNext(error -> Observable.just(8, 7))
    .test().assertResult(1, 8, 7);
upstream.retry(1).test().assertFailure(IOException.class, 1, 1);
```

Подробнее об обработке ошибок в реактивных системах – в [вопросах по распределённым системам](../architecture/distributed-systems-interview.md).

## Q36. Что произойдёт, если в цепочке возникнет несколько ошибок?

```text
Три холодных ветки соответственно выдают элементы 1, 2, 3 и завершаются; ошибку E1; отдельную ошибку E2.
Сравните обычное объединение, отложенную доставку ошибок и восстановление на уровне отдельных веток.
```

Одна подписка получает максимум один терминальный сигнал. Обычный `merge` завершает объединённую выдачу по первой доставленной ошибке и отменяет другие ветки. Ошибки из уже запущенных веток, которые невозможно доставить, могут попасть в `RxJavaPlugins.onError`. `concat` при ошибке не переходит к следующему источнику.

Чтобы собрать данные из «здоровых» источников несмотря на ошибку в одном:

**1. `mergeDelayError()` – не обрывается на первой ошибке, а откладывает все ошибки до конца:**

```java
Observable<Integer> source1 = Observable.just(1, 2, 3);
Observable<Integer> source2 = Observable.error(new RuntimeException("Ошибка 1"));
Observable<Integer> source3 = Observable.error(new RuntimeException("Ошибка 2"));

Observable.mergeDelayError(source1, source2, source3)
    .subscribe(
        value -> System.out.println("Значение: " + value),
        error -> System.out.println("Ошибка: " + error), // CompositeException
        () -> System.out.println("Завершено")
    );
// Вывод: Значение: 1, Значение: 2, Значение: 3, Ошибка: CompositeException
```

**2. `onErrorResumeNext()` – гасить ошибку каждого источника по отдельности:**

```java
Observable.concat(
    source1,
    source2.onErrorResumeNext(error -> Observable.empty()),
    source3.onErrorResumeNext(error -> Observable.empty())
).test().assertResult(1, 2, 3);
```

Перехватывать ошибки нужно на отдельных ветках, чтобы продолжить подписку на остальные. `onErrorResumeNext` после всего `concat` переключается на резерв только после завершения исходной цепочки с ошибкой. Для накопленных ошибок `mergeDelayError` выдаёт один терминальный `onError`, при нескольких причинах его можно разобрать через `CompositeException.getExceptions()`.

## Q37. (!) Как тестировать реактивные цепочки в `RxJava`?

```text
Нужен тест Observable.interval(1, SECONDS, scheduler).take(5). В тесте нельзя ждать физического времени.
Проверяем отсутствие значений при подписке, значения по секундам и терминальный сигнал после пяти тиков.
```

У `RxJava` есть встроенный тулкит для тестирования, который закрывает две главные сложности реактивного кода – асинхронность и зависимость от времени. Три ключевых инструмента:

**1. `TestObserver` / `TestSubscriber`** – подписчик-«шпион»: метод `.test()` подписывается на поток и собирает все сигналы, а затем их можно проверять fluent-ассертами (`assertValues`, `assertComplete`, `assertNoErrors`). Это основной способ проверить, что цепочка выдала именно то, что ожидалось:

```java
@Test
void shouldFilterEvenNumbers() {
    TestObserver<Integer> testObserver = Observable.just(1, 2, 3, 4, 5)
        .filter(n -> n % 2 == 0)
        .test(); // создаёт TestObserver и подписывается

    testObserver
        .assertComplete()
        .assertNoErrors()
        .assertValueCount(2)
        .assertValues(2, 4);
}
```

**2. `TestScheduler` и виртуальное время.** Передайте этот планировщик оператору с задержкой и запускайте его очередь вручную. Сначала выполните задачи, уже готовые на текущей отметке. Затем проверяйте префикс значений непосредственно перед каждой отсечкой и на ней.

```java
@Test
void shouldEmitFiveTicks() {
    TestScheduler scheduler = new TestScheduler();

    TestObserver<Long> testObserver = Observable.interval(1, TimeUnit.SECONDS, scheduler)
        .take(5)
        .test();

    testObserver.assertEmpty();
    scheduler.triggerActions();
    testObserver.assertEmpty();

    var expected = new ArrayList<Long>();
    for (long tick = 0; tick < 5; tick++) {
        long dueMs = (tick + 1) * 1000;
        scheduler.advanceTimeTo(dueMs - 1, TimeUnit.MILLISECONDS);
        testObserver.assertValueSequence(expected).assertNoErrors().assertNotComplete();

        scheduler.advanceTimeTo(dueMs, TimeUnit.MILLISECONDS);
        expected.add(tick);
        testObserver.assertValueSequence(expected).assertNoErrors();
        if (tick < 4) testObserver.assertNotComplete();
    }
    testObserver.assertResult(0L, 1L, 2L, 3L, 4L);
}
```

В перегрузке `interval(period, unit, scheduler)` первый тик назначен через один период. В перегрузке с явной начальной задержкой 0 первая задача уже готова при t=0, но сразу после подписки ещё может стоять в очереди. Сравните два наблюдения при одной отметке часов.

```java
var clock = new TestScheduler();
var immediate = Observable.interval(0, 1, TimeUnit.SECONDS, clock).take(1).test();
immediate.assertEmpty();
clock.triggerActions();
immediate.assertResult(0L);
assertEquals(0L, clock.now(TimeUnit.MILLISECONDS));
```

**3. `RxJavaPlugins` – подмена `Schedulers` глобально.** Когда production-код жёстко зашивает `Schedulers.io()`/`computation()`, тест не может передать туда `TestScheduler`. Лучше передавать `Scheduler` в код. Если это невозможно, настройте конкретные глобальные hooks только на время изолированного теста. `trampoline()` подходит для части синхронных проверок. Для виртуального времени передайте `TestScheduler`. Сброс затрагивает общие hooks процесса, поэтому такие тесты не запускают параллельно.

```java
@BeforeEach
void setUp() {
    // Подменяем только io и computation в этом тесте.
    RxJavaPlugins.setIoSchedulerHandler(s -> Schedulers.trampoline());
    RxJavaPlugins.setComputationSchedulerHandler(s -> Schedulers.trampoline());
}

@AfterEach
void tearDown() {
    RxJavaPlugins.reset();
}
```

## Q38. Что такое `TestScheduler` и как его использовать?

```java
TestScheduler clock = new TestScheduler();
var observer = Observable.timer(5, TimeUnit.SECONDS, clock).test();
clock.advanceTimeBy(4, TimeUnit.SECONDS);
// Снимок состояния №1.
clock.advanceTimeTo(5, TimeUnit.SECONDS);
// Снимок состояния №2.
```

`TestScheduler` держит задачи в очереди с виртуальными сроками. `advanceTimeBy` и `advanceTimeTo` переводят часы и выполняют задачи до заданной отметки включительно. `triggerActions()` выполняет задачи, срок которых уже наступил, и оставляет часы на той же отметке. Для детерминированного теста все интересующие задержки должны управляться этим планировщиком.

```java
TestScheduler clock = new TestScheduler();
var observer = Observable.timer(5, TimeUnit.SECONDS, clock).test();
observer.assertEmpty();
clock.advanceTimeBy(4, TimeUnit.SECONDS);
observer.assertEmpty();
clock.advanceTimeTo(5, TimeUnit.SECONDS);
observer.assertResult(0L);
```

Ключевые методы `TestScheduler`:
- `advanceTimeBy(time, unit)` – продвинуть виртуальные часы на интервал вперёд (и выполнить всё, что было запланировано на этот период);
- `advanceTimeTo(time, unit)` – продвинуть часы до абсолютной отметки времени;
- `triggerActions()` – выполнить уже «созревшие» задачи, не сдвигая часы.

Проверка сразу после подписки показывает текущее состояние наблюдателя. Чтобы проверить отсутствие сигналов к заданной отметке, сначала выполните задачи, срок которых к ней наступил. Сравнение двух перегрузок `interval` в Q37 показывает, почему это существенно уже при t=0.

## Q39. (!) Возникают ли утечки памяти при использовании `RxJava`?

```text
Общий PublishSubject удерживается живым сервисом. Колбэк подписчика захватывает объект экрана.
Экран закрыт, иных сильных ссылок на него нет, общий источник не завершён. Какую границу жизненного цикла надо обработать?
```

В условии живой сервис удерживает `PublishSubject`, тот удерживает подписчика, а его колбэк удерживает экран. После закрытия экрана активная подписка сохраняет этот путь сильных ссылок. Отмена удаляет подписчика из `PublishSubject`. Экран становится доступен для сборки, если других путей удержания нет.

**Основные причины:**
1. **Забытая отписка** – подписались на бесконечный `Observable` (`interval`, hot-источник) и не сохранили/не освободили `Disposable`.
2. **Захват `Activity`/`Context`/`View`** (Android) – лямбда подписчика удерживает ссылку на экран, и сборщик мусора не может его собрать после закрытия.
3. **Hot Observable** без управления жизненным циклом подписок – он живёт долго, а подписчики накапливаются.

Общий рецепт: на каждую подписку должна быть точка, где её гарантированно освобождают (`dispose`/`clear`), привязанная к жизненному циклу владельца.

**Как избежать:**

```java
// Для Android View нужна доставка на main из RxAndroid 3.x.
Disposable disposable = Observable.interval(1, TimeUnit.SECONDS)
    .observeOn(AndroidSchedulers.mainThread())
    .subscribe(this::updateUI, this::handleUiError);

// При завершении:
disposable.dispose();

// 2. CompositeDisposable для нескольких подписок
CompositeDisposable compositeDisposable = new CompositeDisposable();

compositeDisposable.add(
    api.getUsers()
        .observeOn(AndroidSchedulers.mainThread())
        .subscribe(this::showUsers, this::handleUiError)
);
compositeDisposable.add(
    api.getOrders()
        .observeOn(AndroidSchedulers.mainThread())
        .subscribe(this::showOrders, this::handleUiError)
);

// В onStop, если владелец заново подпишется при следующем onStart.
compositeDisposable.clear();

// 3. takeUntil для автоматической отписки
Observable.interval(1, TimeUnit.SECONDS)
    .observeOn(AndroidSchedulers.mainThread())
    .takeUntil(lifecycle.onDestroy()) // Сигнал уничтожения приходит на Android main.
    .subscribe(this::updateUI, this::handleUiError);

// 4. using связывает ресурс с временем жизни подписки
Observable.using(
    () -> new FileInputStream("data.csv"),  // создание ресурса
    is -> Observable.just(readAll(is)),       // использование
    FileInputStream::close                    // гарантированное освобождение
).subscribe(System.out::println);
```

## Q40. Что такое `CompositeDisposable` и зачем он нужен?

```java
var group = new CompositeDisposable();
var a = Disposable.empty();
var b = Disposable.empty();
var c = Disposable.empty();
group.add(a);
group.clear();
group.add(b);
group.dispose();
group.add(c);
// Сравните состояние a, b, c и возможность повторного использования group.
```

`CompositeDisposable` – контейнер, в который складывают несколько `Disposable`, чтобы освобождать их разом. Проблема, которую он решает: в реальном компоненте подписок много (загрузка пользователей, заказов, обновления), и хранить десяток отдельных полей `Disposable` и не забыть `dispose()` каждое – мучительно и хрупко. С `CompositeDisposable` все подписки складываются в один контейнер, а в точке уничтожения компонента достаточно одного вызова, чтобы отписаться от всех.

```java
public class UserViewModel extends androidx.lifecycle.ViewModel {
    private final CompositeDisposable disposables = new CompositeDisposable();

    public void loadData() {
        disposables.add(
            userRepository.getUsers()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                    users -> usersLiveData.setValue(users),
                    error -> errorLiveData.setValue(error.getMessage())
                )
        );

        disposables.add(
            orderRepository.getOrders()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                    orders -> ordersLiveData.setValue(orders),
                    error -> errorLiveData.setValue(error.getMessage())
                )
        );
    }

    // Вызывается при уничтожении ViewModel
    @Override
    protected void onCleared() {
        disposables.dispose();
    }
}
```

**Граничный случай** – разница между `clear()` и `dispose()`, и на ней часто ловят:
- `clear()` – освобождает все текущие подписки, но контейнер остаётся рабочим: в него можно добавлять новые `Disposable` (нужно при перезагрузке данных в живом компоненте);
- `dispose()` – освобождает все и переводит контейнер в «мёртвое» состояние: любая попытка `add()` после этого приведёт к немедленному `dispose()` добавляемой подписки. Используется при окончательном уничтожении.

Отдельный сценарий `clear()` показан в Q39. Живой экран очищает группу при `onStop` и снова добавляет подписки при `onStart`. Если `subscribe()` синхронно запускает работу, эта работа может произойти ещё до `add()`. Запуски после окончательного закрытия нужно предотвращать на уровне владельца.

## Q41. Как осуществить вызов `API` типа «`Fire-And-Forget`»?

```text
Отправка события аналитики блокирующая и возвращает void. Вызывающий поток должен сразу продолжить работу.
Операция выполняется только по подписке, ошибки логируются, гарантия доставки при остановке процесса не нужна.
```

«Fire-and-forget» – это операция, у которой важен сам факт выполнения, а не возвращаемое значение (отправить аналитику, push, лог). Для неё идеален `Completable`: у него нет элементов, только сигнал `onComplete`/`onError`, – то есть тип сам выражает «результата не будет». Запускают его на фоновом `Scheduler`, чтобы не блокировать вызывающий поток:

```java
// Fire-and-forget: отправляем аналитику
Completable.fromAction(() -> analyticsApi.trackEvent("button_clicked"))
    .subscribeOn(Schedulers.io())
    .subscribe(
        () -> { /* успех – ничего не делаем */ },
        error -> log.warn("Analytics failed: {}", error.getMessage())
    );

// Или через fromRunnable
Completable.fromRunnable(() -> {
    notificationService.send(userId, "Welcome!");
})
.subscribeOn(Schedulers.io())
.subscribe(() -> {}, error -> log.warn("Notification failed", error));
```

> **Подводный камень.** «Forget» относится к результату, но не к ошибкам. Если подписаться без обработчика `onError` (например, голым `.subscribe()`) и операция упадёт – `OnErrorNotImplementedException` с причиной уйдёт в `RxJavaPlugins.onError` и в худшем случае уронит приложение. Поэтому даже у fire-and-forget всегда указывайте обработчик ошибки (хотя бы лог).

`fromAction`, `fromRunnable` и `fromCallable` выполняют переданную функцию при подписке. `defer` пригодится, если при каждой подписке нужно заново выбрать или создать сам источник:

```java
// Вызов будет выполнен только при подписке
Single<Response> deferredCall = Single.defer(() ->
    apiClient.newFetchRequest() // создаёт и возвращает Single<Response>
);
```

## Q42. Хорошо ли работает `RxJava` в сочетании с `Kotlin`?

```text
Kotlin/JVM, RxJava 3 и RxKotlin 3.x. Java API отдаёт Observable<String>, элементы обязаны быть ненулевыми.
Нужны лямбды для колбэков и запись Disposable в CompositeDisposable. Как помогают SAM и расширения?
```

Да, сочетаются хорошо – `Kotlin` снимает часть «острых углов» Java-API `RxJava`:

1. **Null-safety** – не-null типы Kotlin помогают соблюдать контракт RxJava 3. На границе с Java и платформенными типами может потребоваться явная проверка.
2. **Лямбды и SAM-конверсия** – функциональные интерфейсы (`Function`, `Predicate`) превращаются в компактные лямбды без церемоний.
3. **Extension functions** – реактивные типы можно дополнять своими операторами-расширениями, не наследуясь.
4. **`RxKotlin`** – библиотека с удобными расширениями (`subscribeBy` с именованными колбэками, `toObservable()` на коллекциях, `addTo()` для `CompositeDisposable`).

```kotlin
// RxKotlin – более идиоматичный код
Observable.just(1, 2, 3)
    .subscribeBy(
        onNext = { println("Next: $it") },
        onError = { println("Error: ${it.message}") },
        onComplete = { println("Done") }
    )
    .addTo(compositeDisposable) // расширение из RxKotlin
```

**Оговорка.** Для **новых** Kotlin-проектов чаще выбирают [Kotlin Coroutines](../programming-languages/kotlin/kotlin-coroutines-interview.md) + `Flow`: они нативны для языка (структурированная конкурентность, `suspend`-функции, отмена через корутинный scope) с библиотекой `kotlinx.coroutines`. `RxJava` в Kotlin-мире остаётся в основном там, где уже есть legacy-код или богатый набор операторов, которого пока нет во `Flow`.

## Q43. (!) Какие альтернативы `RxJava` существуют? Сравните их

```text
Команда работает со Spring WebFlux, публичный метод должен вернуть нативный для фреймворка многоэлементный тип со спросом.
Сравните библиотеку операторов Reactor, RxJava, Kotlin Flow и интерфейсы java.util.concurrent.Flow из JDK.
```

Все альтернативы реализуют идею реактивных потоков, но различаются экосистемой – и выбор почти всегда диктует именно она (язык и фреймворк проекта), а не теоретические достоинства.

| Библиотека | Язык | Backpressure | Экосистема | Когда использовать |
|-----------|------|-------------|-----------|-------------------|
| `RxJava 3` | Java | Да (`Flowable`) | ReactiveX, Android | Legacy-проекты, Android |
| `Project Reactor` | Java | Да (`Flux`/`Mono`) | Spring WebFlux | Spring-экосистема |
| `Kotlin Coroutines + Flow` | Kotlin | Приостановка выдачи в обычном Flow | Kotlin, Android | Kotlin-проекты |
| `Mutiny` | Java | Да | Quarkus | Quarkus-проекты |
| `Akka Streams` | Scala/Java | Да | Akka | Actor-based системы |
| `Vert.x` | Java/Kotlin | Да | Eclipse | Event-driven, полиглот |
| Java 9 `Flow API` | Java | Да | JDK | Стандартная библиотека (SPI) |

Практический ориентир: Spring-бэкенд → `Project Reactor` (нативная интеграция с WebFlux); Kotlin → Coroutines + `Flow`; Android и существующий ReactiveX-код → `RxJava`. Сам `Java 9 Flow API` – это только набор интерфейсов (SPI) для совместимости, а не полноценная библиотека операторов.

Главное сравнение на собеседовании – `RxJava` против `Project Reactor`, так как идеологически они очень близки (общие авторы спецификации `Reactive Streams`):

| Аспект | RxJava | Reactor |
|--------|--------|---------|
| `Observable` / `Flowable` | Два класса | `Flux` (0..N) и `Mono` (0..1) |
| Интеграция со Spring | Через адаптеры | Нативная ([Spring WebFlux](../frameworks/spring/spring-webflux-interview.md)) |
| Android | Есть интеграция RxAndroid | Нет прямого аналога RxAndroid в Reactor Core |
| Тестирование | `TestObserver` | `StepVerifier` |
| Контекст | Нет | `Context` (reactor-specific) |

## Q44. (!) Как реализовать паттерн retry с exponential backoff в RxJava?

```text
RxJava 3.1.12. Холодный Observable.fromCallable повторяет идемпотентное чтение при каждой подписке.
Каждый вызов немедленно даёт IOException. Разрешено три повтора после первого вызова: задержки 200, 400 и 800 мс.
TestScheduler управляет таймером; при исчерпании бюджета downstream должен получить последнюю ошибку.
```

`retryWhen` повторно подписывается на upstream, когда управляющий поток испускает элемент. Если управляющий поток завершится, downstream может получить `onComplete` вместо исходной ошибки. Поэтому при исчерпании бюджета явно передайте последнюю ошибку через `Observable.error(error)`. Пример с `record` рассчитан на Java 16 или новее.

```java
static <T> Observable<T> retryWithBackoff(Observable<T> source, Scheduler clock) {
    return source.retryWhen(errors -> errors
        .zipWith(Observable.range(1, 4), RetryFailure::new)
        .concatMap(failure -> {
            if (!(failure.error() instanceof IOException) || failure.number() > 3) {
                return Observable.<Long>error(failure.error());
            }
            long delayMs = 200L << (failure.number() - 1);
            return Observable.timer(delayMs, TimeUnit.MILLISECONDS, clock);
        }));
}

record RetryFailure(Throwable error, int number) {}
```

`Observable.fromCallable(() -> client.fetchOrder(id))` заново вызывает функцию при каждой подписке. Три повтора с паузами 200, 400 и 800 мс дают максимум четыре вызова: в моменты 0, 200, 600 и 1400 мс при мгновенном отказе. Четвёртый отказ идёт в downstream без дополнительного ожидания. При `retry` после частичной выдачи уже доставленные значения могут повториться.

Тест сохраняет время каждого вызова и проверяет, что downstream получил тот же объект ошибки, который выбросила последняя попытка.

```java
var clock = new TestScheduler();
var starts = new ArrayList<Long>();
var failures = new ArrayList<IOException>();
Observable<String> read = Observable.fromCallable(() -> {
    starts.add(clock.now(TimeUnit.MILLISECONDS));
    var error = new IOException("attempt " + starts.size());
    failures.add(error);
    throw error;
});

var result = retryWithBackoff(read, clock).test();
assertEquals(List.of(0L), starts);
for (long dueMs : List.of(200L, 600L, 1400L)) {
    int attemptsBefore = starts.size();
    clock.advanceTimeTo(dueMs - 1, TimeUnit.MILLISECONDS);
    assertEquals(attemptsBefore, starts.size());
    result.assertEmpty();
    clock.advanceTimeTo(dueMs, TimeUnit.MILLISECONDS);
    assertEquals(attemptsBefore + 1, starts.size());
}
assertEquals(List.of(0L, 200L, 600L, 1400L), starts);
result.assertFailure(IOException.class).assertError(error -> error == failures.get(3));
```

Выбирайте повторяемые операции или операции с идемпотентным контрактом. Учитывайте окончательный дедлайн и классификацию отказов. В рабочей системе jitter разносит повторы разных клиентов по времени. Для теста с точной шкалой используйте фиксированные паузы и `TestScheduler`. Если retry запускается на планировщике таймера, ставьте `subscribeOn` внутри повторяемой цепочки, чтобы блокирующая работа ушла на планировщик I/O.

## Q45. (!) Какие стратегии BackpressureStrategy и когда их применять?

```text
Горячий датчик выдаёт 1, 2, 3 при нулевом спросе. Downstream просит один элемент после 3.
Датчик нельзя приостановить, терять промежуточные показания можно, нужно последнее значение и не более одного ожидающего элемента.
```

`BackpressureStrategy` задаётся при создании `Flowable` и определяет, что делать с лишними элементами, когда производитель обгоняет потребителя (на `Observable` это не распространяется – у него нет backpressure). Выбор стратегии – это выбор того, **чем жертвовать**: памятью или данными.

| Стратегия | Поведение при отсутствии спроса | Когда использовать |
|-----------|----------------------------------|-------------------|
| `BUFFER` | Ставит элементы в очередь без лимита | Конечная нагрузка с отдельно проверенной границей объёма |
| `DROP` | Отбрасывает новые элементы | Метрики, где потеря приемлема |
| `LATEST` | Хранит только последний элемент | UI-события, последнее значение важнее |
| `ERROR` | Передаёт `onError(MissingBackpressureException)` | Тестирование, протокольные потоки |
| `MISSING` | Передаёт сигналы без политики у адаптера | Сразу после адаптера уместен явный `onBackpressure*` |

Ход рассуждения при выборе: данные терять нельзя и память ограничена → источник со спросом, либо надёжное внешнее хранилище с явной реакцией на заполнение; потеря части данных приемлема → `DROP`; нужно только самое свежее значение → `LATEST`; хочется явно увидеть переполнение → `ERROR`. Ниже – типовые production-сценарии под каждую стратегию.

```java
// Ограниченная очередь для телеметрии, устаревшие элементы можно терять
Flowable.fromPublisher(telemetryPublisher)
    .onBackpressureBuffer(10_000,           // буфер 10K элементов
        () -> log.warn("Buffer overflow!"),  // callback при переполнении
        BackpressureOverflowStrategy.DROP_OLDEST  // отбросить старые
    )
    .observeOn(Schedulers.io(), false, 64)   // 64: начальный запрос upstream (prefetch)
    .subscribe(this::processMessage);

// DROP – для телеметрии (потеря метрик приемлема)
Flowable.create(emitter -> {
    var registration = sensor.onMeasurement(emitter::onNext);
    emitter.setCancellable(registration::close);
}, BackpressureStrategy.DROP)
    .sample(1, TimeUnit.SECONDS)   // сэмплировать 1 раз в секунду
    .subscribe(this::recordMetric);

// LATEST – для UI-состояния (только актуальное значение)
Flowable.create(emitter -> {
    var registration = textInput.onChange(emitter::onNext);
    emitter.setCancellable(registration::close);
}, BackpressureStrategy.LATEST)
    .debounce(300, TimeUnit.MILLISECONDS)
    .subscribe(this::searchFor);
```

**Разница `Observable` vs `Flowable`:**
```java
// Observable: нет backpressure – быстрый, для UI-событий, коллекций
Observable.just(1, 2, 3).subscribe(System.out::println);

// Flowable: Reactive Streams с backpressure – для IO, баз данных, Kafka
Flowable.fromIterable(largeList)
    .flatMap(item -> Flowable.fromCallable(() -> process(item))
        .subscribeOn(Schedulers.io()), 16)  // 16 параллельных запросов max
    .observeOn(Schedulers.single())
    .subscribe(System.out::println);
```

У `sample` и `debounce` собственное поведение. Фикстура с нулевым спросом относится к непосредственному подписчику адаптера, а эти цепочки иллюстрируют комбинацию операторов. Для callback-примеров предполагаются сериализованные вызовы и снятие регистрации через `close()`. Тип источника выбирают по контракту спроса. Асинхронные буферы и операторы отбрасывания имеют отдельные настройки, а `prefetch` не равен размеру каждого следующего запроса.

## Q46. Как обрабатывать ошибки в RxJava цепочках на production?

```text
Холодное идемпотентное чтение может временно падать. Политика допускает ограниченный повтор и затем чтение из кэша.
Если кэш тоже недоступен, подписчик фиксирует ошибку. Поздний сигнал от отменённого источника анализируется отдельно.
```

В production одной «обработки ошибки в конце» мало – нужна стратегия: где вернуть значение по умолчанию, где переключиться на запасной источник, где повторить, а где просто залогировать и пробросить. Ниже – основные приёмы по нарастанию сложности, от подмены значения до конвертации ошибок в данные.

```java
// Полный набор операторов обработки ошибок:

// 1. onErrorReturn – возвращает значение по умолчанию при ошибке
userService.getUser(userId)
    .onErrorReturn(error -> User.anonymous())   // не выбрасываем дальше
    .subscribe(this::processUser);

// 2. onErrorResumeNext – переключается на другой Observable
primaryCache.get(key)
    .onErrorResumeNext(error -> {
        log.warn("Cache read failed, falling back to DB", error);
        return database.get(key);
    })
    .subscribe(this::process, error -> log.error("Fallback failed", error));

// 3. call и get здесь синхронные блокирующие методы, возвращающие значение.
var remote = Observable.fromCallable(() -> externalApi.call())
    .subscribeOn(Schedulers.io());

retryWithBackoff(remote, Schedulers.computation())
    .onErrorResumeNext(remoteError -> {
        log.warn("API failed, reading cache", remoteError);
        return Observable.fromCallable(() -> localCache.get())
            .subscribeOn(Schedulers.io());
    })
    .subscribe(this::process, cacheError -> log.error("Cache read failed", cacheError));

// 4. doOnError наблюдает ошибку, затем её получает onErrorReturn
paymentService.charge(order)
    .doOnError(error -> {
        metrics.increment("payment.errors", "type", error.getClass().getSimpleName());
        alertService.notify("Payment failed: " + error.getMessage());
    })
    .onErrorReturn(error -> PaymentResult.failed(error.getMessage()))
    .subscribe(this::handlePaymentResult);

// 5. materialize/dematerialize – конвертация ошибок в данные
Observable.fromCallable(() -> riskyOperation())
    .materialize()   // ошибки превращаются в Notification<T>
    .filter(notification -> !notification.isOnError()  
        || !(notification.getError() instanceof RecoverableException))
    .dematerialize(n -> n)
    .subscribe(this::handle, error -> log.error("Operation failed", error));
```

В примере 3 таймер работает на `computation`. Планировщик `io` задан внутри повторяемого источника, поэтому на него уходит каждый блокирующий вызов, включая повторы. Чтение кэша имеет собственную границу подписки. Лог при переключении сохраняет причину отказа API, а подписчик отдельно получает ошибку кэша, если тот тоже отказал.

**Глобальный обработчик необработанных ошибок.** Отдельная боль production – `UndeliverableException`: ошибка, которую уже нельзя отправить подписчику, например после `dispose()` или терминала. Доставить её некому, и по умолчанию `RxJava` пробрасывает такую ошибку наверх, что может уронить приложение. Поэтому в точке входа ставят глобальный перехватчик `RxJavaPlugins.setErrorHandler` – последнюю линию защиты, которая логирует «бесхозные» ошибки вместо краша:

```java
// В точке входа приложения
RxJavaPlugins.setErrorHandler(error -> {
    if (error instanceof UndeliverableException) {
        // Проверьте причину по политике приложения.
        log.warn("Undeliverable RxJava error", error.getCause());
    } else {
        log.error("Unhandled RxJava error", error);
        // Опционально: отправить в Sentry/Datadog
    }
});
```

**Антипаттерны.** Два самых частых способа выстрелить себе в ногу – проглотить ошибку пустым обработчиком (баг становится невидимым) и вернуть `null` из `onErrorReturn` (в `RxJava 2+` `null` запрещён, и сам `onErrorReturn` отправит ошибку. В RxJava 3.1.12 для `Observable` возврат `null` даёт `NullPointerException` с исходной ошибкой в причине):

```java
// ПЛОХО: проглатывание ошибок
.subscribe(item -> process(item), error -> {});  // error игнорируется!

// ПЛОХО: onErrorReturn с null
.onErrorReturn(e -> null);  // терминальный onError с NullPointerException

// ХОРОШО: всегда обрабатывать ошибку явно
.subscribe(
    item -> process(item),
    error -> log.error("Processing failed for userId={}", userId, error)
);
```

---

## See also

- [Spring WebFlux](../frameworks/spring/spring-webflux-interview.md) – реактивный веб-фреймворк на базе `Project Reactor`
- [Kotlin Coroutines](../programming-languages/kotlin/kotlin-coroutines-interview.md) – альтернативная модель асинхронности в `Kotlin`
- [Java Concurrency](../programming-languages/java/java-concurrency-interview.md) – многопоточность, Schedulers и thread pools
- [Java Stream API](../programming-languages/java/java-stream-interview.md) – функциональная обработка коллекций
- [Паттерны проектирования](../design-patterns/design-patterns-interview.md) – паттерн `Observer` и `Publisher/Subscriber`
- [Распределённые системы](../architecture/distributed-systems-interview.md) – backpressure и flow control в распределённых системах
- [Apache Kafka](../messaging/kafka-interview.md) – интеграция RxJava с Kafka consumer/producer

- [Project Reactor](project-reactor-interview.md)
- [Reactive Patterns](reactive-patterns-interview.md)
- [Reactive Streams](reactive-streams-interview.md)
- [Тестирование реактивного кода](reactive-testing-interview.md)
- [Spring WebFlux](webflux-interview.md)
- [AI Agents](../ai-ml/ai-agents-interview.md)
