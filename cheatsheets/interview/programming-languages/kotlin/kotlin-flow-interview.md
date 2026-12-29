---
title: "Вопросы на собеседовании: Kotlin Flow"
description: "Kotlin Flow — асинхронные потоки данных: cold vs hot, StateFlow, SharedFlow, операторы flatMap/combine/zip, backpressure, flowOn, тестирование с Turbine"
tags:
  - interview
  - kotlin
  - kotlin-flow-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Kotlin Flow"
  - "Kotlin Flow interview"
  - "Kotlin Flow собеседование"
prerequisites: []
next: []
updated: "2026-12-13"
---
# Вопросы на собеседовании: `Kotlin Flow`

`Flow<T>` описывает асинхронную последовательность значений. Интерфейс объединяет холодные источники, такие как `flow { }`, и горячие `SharedFlow` / `StateFlow`. Примеры рассчитаны на [kotlinx.coroutines 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/releases/tag/1.10.2), если версия отдельно не указана.

Дата последнего обновления: 2026-12-13

## Полезные ссылки

### Официальная документация

- [Kotlin Flow Guide](https://kotlinlang.org/docs/flow.html) — официальная документация
- [Coroutines Flow API](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines.flow/) – API reference
- [Baeldung: Kotlin Flow](https://www.baeldung.com/kotlin/flow) — практическое введение

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. Когда запускается flow { } и как отменяется его сбор?](#q1-когда-запускается-flow---и-как-отменяется-его-сбор)
- [Q2. Чем Cold Flow отличается от Hot Flow?](#q2-чем-cold-flow-отличается-от-hot-flow)
- [Q3. Когда выполняются промежуточные и терминальные операторы Flow?](#q3-когда-выполняются-промежуточные-и-терминальные-операторы-flow)

**Hot Flows**
- [Q4. Что произойдёт при повторной установке равного значения в StateFlow?](#q4-что-произойдёт-при-повторной-установке-равного-значения-в-stateflow)
- [Q5. Что такое SharedFlow и чем отличается от StateFlow?](#q5-что-такое-sharedflow-и-чем-отличается-от-stateflow)

**Обработка ошибок и backpressure**
- [Q6. Как обрабатывать ошибки в Flow?](#q6-как-обрабатывать-ошибки-в-flow)
- [Q7. Как сдерживается производитель в последовательном flow { } без межкорутинного буфера?](#q7-как-сдерживается-производитель-в-последовательном-flow---без-межкорутинного-буфера)
- [Q8. Для чего нужны channelFlow и callbackFlow?](#q8-для-чего-нужны-channelflow-и-callbackflow)

**Тестирование**
- [Q9. Как тестировать Kotlin Flow?](#q9-как-тестировать-kotlin-flow)

**Операторы и контекст**
- [Q10. Чем Flow отличается от RxJava Observable?](#q10-чем-flow-отличается-от-rxjava-observable)
- [Q11. Как использовать flowOn для смены контекста?](#q11-как-использовать-flowon-для-смены-контекста)
- [Q12. Что такое flatMapLatest, flatMapMerge, flatMapConcat?](#q12-что-такое-flatmaplatest-flatmapmerge-flatmapconcat)
- [Q13. Как интегрировать Kotlin Flow со Spring WebFlux?](#q13-как-интегрировать-kotlin-flow-со-spring-webflux)

**Продвинутые темы**
- [Q14. Как избежать memory leak при использовании SharedFlow?](#q14-как-избежать-memory-leak-при-использовании-sharedflow)
- [Q15. Что произойдёт при исключении внутри flow { } без catch?](#q15-что-произойдёт-при-исключении-внутри-flow---без-catch)
- [Q16. Как работают zip и combine?](#q16-как-работают-zip-и-combine)
- [Q17. Что такое scan и runningFold?](#q17-что-такое-scan-и-runningfold)

## Q1. Когда запускается flow { } и как отменяется его сбор?

```text
Kotlin/JVM, kotlinx.coroutines 1.10.2. Один вызов scenario().

suspend fun scenario() {
    val source = flow {
        println("start")
        try {
            emit(1)
            delay(100)
            emit(2)
        } finally {
            println("end")
        }
    }
    println("created")
    println(source.first())
    println(source.toList())
}

В каком порядке появятся строки и какие элементы увидит каждый сбор?
```

Блок `flow { }` выполняется заново для каждого сбора. Создание `Flow` не требует `suspend` у функции, которая его возвращает. Приостановка возможна уже внутри производителя и коллектора.

Связь с корутинами прямая: внутри `flow { }` можно вызывать suspend-функции (`delay`, сетевые запросы), а сам поток собирается в контексте корутины-коллектора. Поэтому Flow не нужен отдельный механизм потоков и отмены — он наследует их у корутин.

```kotlin
// Базовый пример
val numbersFlow: Flow<Int> = flow {
    for (i in 1..5) {
        delay(100)    // неблокирующая пауза
        emit(i)       // отправка элемента в поток
    }
}

// Сбор потока (терминальная операция)
launch {
    numbersFlow.collect { value ->
        println("Received: $value")
    }
}
```

**Почему холодный (cold):** код внутри `flow { }` не выполняется, пока не начнётся сбор через `collect` или другой терминальный оператор. Каждый новый коллектор запускает блок заново и получает собственную независимую последовательность ; локальное состояние блока создаётся заново, а захваченные внешние объекты могут быть общими.

**Ключевые точки:**
- `emit()` — отправка элемента; вызывается только из suspend-контекста производителя.
- `collect()` — терминальная операция, запускающая поток; тоже suspend.
- Отмена корутины завершает её сбор кооперативно. `emit` проверяет отмену, а `delay` реагирует на неё. При длительном CPU-цикле без таких точек нужна явная проверка отмены.

Вывод в карточке состоит из строк `created`, `start`, `end`, `1`, `start`, `end`, `[1, 2]`. `first()` прекращает только текущий сбор после первого элемента и выполняет `finally`. Последующий `toList()` запускает источник с начала. [Flow builders 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/Builders.kt)

## Q2. Чем Cold Flow отличается от Hot Flow?

```text
kotlinx.coroutines 1.10.2. Холодный источник при каждом старте открывает
соединение и пишет start. Он работает до отмены, закрывает соединение
в finally и пишет stop. Ошибок и других подписчиков нет.

Сравните отдельные collect(A) и collect(B) с подписками A и B на
source.shareIn(appScope, SharingStarted.WhileSubscribed(0), replay = 0).
appScope остаётся активным в течение всего опыта.

Запустите A и дождитесь start от источника перед запуском B.
При прямом сборе дождитесь start от сбора B. При shareIn подтвердите
регистрацию B, например в onSubscription. Отмените B и дождитесь
завершения её Job, пока A остаётся в сборе. Дайте задачам отмены
и sharing-корутине обработать работу, доступную на этом шаге.
Затем отмените A, дождитесь её Job и окончания очистки источника.

Сопоставьте число start и stop и момент закрытия соединений.
```

Главное отличие – **как разделяются состояние и эмиссии**. Cold flow запускает блок отдельно для каждого коллектора. Hot flow делит состояние или эмиссии между коллекторами. При `shareIn` и `stateIn` запуск upstream зависит от `SharingStarted`: `Eagerly` начинает сразу, `Lazily` ждёт первого подписчика и затем продолжает сбор, `WhileSubscribed` запускает источник при первой подписке и останавливает после ухода последней с заданной задержкой. У `WhileSubscribed(0)` задержка остановки равна нулю, а срок хранения replay по умолчанию не ограничен.

| Характеристика | Cold Flow | Hot Flow (StateFlow/SharedFlow) |
|----------------|-----------|----------------------------------|
| Производитель | Запускается при `collect` | Зависит от источника и `SharingStarted` |
| Коллекторов | Каждый запускает собственный сбор | Делят эмиссии; прошлое ограничено `replay` |
| Примеры | `flow { }`, `channelFlow` | `StateFlow`, `SharedFlow` |
| Аналог Rx | `Observable` (cold) | `BehaviorSubject`, `PublishSubject` |

```kotlin
// Cold flow — каждый collect запускает заново
val cold = flow { emit(Random.nextInt()) }
cold.collect { println(it) }  // число X
cold.collect { println(it) }  // новая выборка, может совпасть с X

// Hot flow — общее состояние
val hot = MutableStateFlow(0)
hot.value = 42
launch { hot.collect { println(it) } }  // получит 42, затем обновления
```

Практическое следствие: cold flow подходит для **запросов** (каждая подписка = новый сетевой вызов или чтение), hot flow — для **общего состояния и событий**, которые существуют независимо от UI (текущий статус, поток уведомлений). У cold flow поздний подписчик запускает свой сбор с начала; у hot flow он получает текущие или будущие значения и историю в пределах `replay`.

При прямом сборе A и B открывают по соединению. После ухода B журнал содержит два `start` и один `stop` для B, а после ухода A появляются оба `stop`. При `shareIn` после ухода B в журнале один `start` и ни одного `stop`. A остаётся подписан на тот же источник. После ухода A стратегия с нулевой задержкой отдаёт команду остановки. Последний `stop` фиксируется, когда отменённый upstream дошёл до `finally` и закрыл соединение. `cancelAndJoin()` подписчика ждёт его собственный `Job`. Для общей корутины отдельно дождитесь сигнала очистки из источника.

Число подписчиков определяет команды стратегии. Их обработка и фактические `start` и `stop` зависят от запуска sharing-корутины. Для самопроверки уберите ожидание `start` и выполните обе подписки и обе отмены до первого прохода очереди `appScope`. Что будет в журнале? Если сбор счётчика начнётся только после обеих отмен, он увидит 0 подписчиков, поэтому журнал может остаться пустым.

`replay = 0` не отдаёт B прошедшие до его подписки значения. Нормальное завершение upstream само по себе не завершает подписки на `SharedFlow`. [shareIn в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/operators/Share.kt) · [Команды SharingStarted в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/SharingStarted.kt)

## Q3. Когда выполняются промежуточные и терминальные операторы Flow?

```text
kotlinx.coroutines 1.10.2.

val source = flow {
    println("source")
    emit(2)
    emit(3)
}
val pipeline = source.map {
    println("map $it")
    it * 10
}
println("ready")
println(pipeline.first())

Что напечатается при построении цепочки и что при вызове first()?
```

Операторы Flow делятся на **промежуточные** (intermediate) – описывают новую цепочку без запуска сбора (`map`, `filter`, `zip`...), и **терминальные** – запускают сбор и возвращают результат (`collect`, `toList`, `first`, `reduce`). У перечисленных промежуточных операторов преобразование ленивое. В карточке сначала печатается `ready`, затем `source`, `map 2` и `20`. `first()` завершает сбор до второго преобразования. `launchIn(scope)` тоже запускает сбор и возвращает `Job`. У `shareIn` и `stateIn` собственные правила запуска из Q2. Удобно группировать их по назначению:

```kotlin
val flow = flowOf(1, 2, 3, 4, 5)
val flow1 = flowOf(1, 2)
val flow2 = flowOf(10, 20)

// Трансформация
flow.map { it * 2 }                    // [2, 4, 6, 8, 10]
flow.flatMapMerge { v -> flow { emit(v * 2); emit(v * 3) } }  // конкурентная

// Фильтрация
flow.filter { it % 2 == 0 }            // [2, 4]
flow.take(3)                           // [1, 2, 3]
flow.distinctUntilChanged()            // убирает подряд идущие дубли

// Комбинирование
flow1.zip(flow2) { a, b -> a + b }     // попарное объединение (ждёт оба)
flow1.combine(flow2) { a, b -> a + b } // последнее значение каждого потока

// Управление временем
flow.debounce(300)                     // подавляет значение, если следующее пришло в пределах 300 мс
flow.sample(1000)                      // берёт последнее значение за очередной интервал, если оно было
flow.buffer(16)                        // буфер 16 элементов (backpressure)

// Сбор
flow.toList()                          // List<T>
flow.first()                           // первый элемент
flow.reduce { acc, v -> acc + v }      // свёртка
flow.fold(0) { acc, v -> acc + v }     // свёртка с начальным значением
```

В 1.10.2 для `debounce` / `sample` нужен opt-in `FlowPreview`, для `flatMapMerge` нужен `ExperimentalCoroutinesApi`. Листинг показывает отдельные выражения, а комментарии с результатами промежуточных операций описывают значения после сбора. [Flow API](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines.flow/)

## Q4. Что произойдёт при повторной установке равного значения в StateFlow?

```text
kotlinx.coroutines 1.10.2. data class Page(val number: Int).
state = MutableStateFlow(Page(1)). Коллектор уже получил первое значение.
Устанавливаем Page(1) из нового объекта, затем Page(2). После каждой записи
даём коллектору обработать доступные обновления. Что он увидит?
```

`StateFlow` — **hot flow**, который хранит ровно одно «текущее» значение и отдаёт его каждому новому подписчику немедленно. Это наблюдаемое состояние: что бы ни произошло, у потока всегда есть актуальное значение, доступное синхронно через `.value`.

**Когда использовать:** для хранения и наблюдения состояния экрана/компонента – список заказов, флаг загрузки, выбранный фильтр. Классический сценарий – экспонировать состояние из `ViewModel` через доступный только для чтения `StateFlow`, а внутри мутировать приватный `MutableStateFlow`.

```kotlin
class OrderViewModel(private val repo: OrderRepository) : ViewModel() {

    private val _orders = MutableStateFlow<List<Order>>(emptyList())
    val orders: StateFlow<List<Order>> = _orders.asStateFlow()

    fun loadOrders() {
        viewModelScope.launch {
            repo.getOrders()
                .collect { _orders.value = it }
        }
    }
}

// Подписка
viewModel.orders.collect { orders ->
    updateUI(orders)
}
```

**Особенности и подводные камни:**
- Всегда имеет начальное значение — поэтому подписчик никогда не «висит» в ожидании первого элемента, как у `SharedFlow`.
- **Конфляция по равенству:** новое значение публикуется, только если оно `!=` текущему (сравнение через `equals`). Медленный подписчик может пропустить промежуточные разные значения, пока обрабатывает предыдущее. В карточке он увидит `Page(1)` и `Page(2)`. Второй объект `Page(1)` равен текущему по `equals` и ничего не меняет. Из-за этого `StateFlow` не годится для передачи событий: два одинаковых события подряд схлопнутся в одно.
- Концептуально это аналог Android `LiveData`, но без привязки к жизненному циклу (за безопасный сбор отвечает сам коллектор — см. `repeatOnLifecycle`).

Храните состояние в значениях с корректным `equals` и обновляйте его новой копией. Изменение полей прежнего объекта на месте может остаться незаметным. Для атомарного read-modify-write используйте `update` и держите лямбду без побочных эффектов, поскольку при гонке она может выполниться повторно. [StateFlow в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/StateFlow.kt)

## Q5. Что такое SharedFlow и чем отличается от StateFlow?

```text
kotlinx.coroutines 1.10.2. Подписчиков пока нет.
state = MutableStateFlow("A")
events = MutableSharedFlow<String>(replay = 0, extraBufferCapacity = 16)
В state записывают "B", в events отправляют "B" через emit.
Только после этого открывают по одной подписке. Новых отправок пока нет.
Что получит каждая подписка? Что изменится при replay = 1 у events?
```

`SharedFlow` — более общий hot flow: без обязательного начального значения, с настраиваемым буфером воспроизведения (`replay`) и без конфляции по равенству. `StateFlow` фактически является частным случаем `SharedFlow` с `replay = 1` и схлопыванием дубликатов.

Поскольку `SharedFlow` не схлопывает одинаковые значения и может вообще ничего не хранить (`replay = 0`), его часто используют для **событий**. Условия доставки зависят от `replay`, размера буфера, стратегии переполнения и активности подписчиков.

```kotlin
// Горячая рассылка с ограниченным буфером для активных подписчиков
private val _events = MutableSharedFlow<UiEvent>(
    replay = 0,         // коллекторы не видят прошлые события
    extraBufferCapacity = 16,
    onBufferOverflow = BufferOverflow.DROP_OLDEST
)
val events: SharedFlow<UiEvent> = _events.asSharedFlow()

fun sendEvent(event: UiEvent) {
    viewModelScope.launch { _events.emit(event) }
}
```

| Критерий | StateFlow | SharedFlow |
|----------|-----------|------------|
| Начальное значение | Обязательно | Нет |
| replay | Всегда 1 | Настраивается (0..N) |
| Назначение | Состояние (state) | События (events) |
| Новая подписка | Получает текущее значение | Сначала получает доступный replay, если он есть |

`StateFlow` подходит для наблюдаемого состояния. `SharedFlow` подходит для рассылки уведомлений, если допустимы пропуски вне подписки или при настроенном сбросе буфера. В карточке подписка на `state` получает `"B"`, а на `events` при `replay = 0` ждёт новое событие. При `replay = 1` она сразу получит сохранённое `"B"`.

**Подводный камень эмиссии:** при `replay = 0` событие, отправленное без подписчиков, теряется даже при `extraBufferCapacity > 0`: без подписчиков сохраняется только `replay`-кэш. `replay = 1` сохраняет последнее значение, но не всю историю. Если нужна гарантированная доставка каждого события, выбирают другой механизм хранения и подтверждения обработки.

При `DROP_OLDEST` отстающий подписчик может пропустить старый элемент даже во время активной подписки. Успешный `tryEmit` при отсутствии подписчиков с `replay = 0` тоже не подтверждает доставку. [SharedFlow в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/SharedFlow.kt)

## Q6. Как обрабатывать ошибки в Flow?

```text
kotlinx.coroutines 1.10.2. Для каждого запуска используйте новый source.
При первом сборе source бросает IOException до emit; при втором отдаёт 7.
Разместите retry для одной повторной попытки и catch для резерва -1.
В отдельном запуске ошибка IllegalStateException возникает в collect.
Нужны ли повтор или резерв при такой ошибке потребителя?
```

Прозрачность исключений запрещает продолжать эмиссию из производителя после того, как `emit` завершился ошибкой. `try/catch` вокруг отдельного вызова I/O до `emit` подходит для локального восстановления. Ключевое свойство – оператор `catch` ловит исключения только из **upstream** (то, что выше по цепочке), но не из самого блока `collect`. Это разделяет ошибки производителя и ошибки потребителя.

Основные инструменты:
- `catch { }` — перехват upstream-исключений, можно отдать fallback через `emit`.
- `onCompletion { cause -> }` — финальный хук, срабатывает и при успехе, и при ошибке (аналог `finally`).
- `retry` / `retryWhen` — повтор подписки при ошибке, в том числе с задержкой и backoff.

```kotlin
// catch — перехватывает upstream исключения
flow {
    emit(fetchData())  // может выбросить исключение
}.catch { e ->
    emit(emptyList())  // fallback значение
    log.error("Error", e)
}.collect { data -> updateUI(data) }

// onCompletion наблюдает нормальное завершение, ошибку и отмену
flow.onCompletion { cause ->
    if (cause != null) log.error("Flow failed", cause)
    else log.info("Flow completed")
}.collect { ... }

// retry — повторная попытка при ошибке
flow.retry(3) { e -> e is IOException }
    .catch { e -> emit(emptyList()) }
    .collect { ... }

// retryWhen — retry с задержкой
flow.retryWhen { cause, attempt ->
    if (cause is IOException && attempt < 3) {
        delay(1000L * (attempt + 1))  // линейно: 1, 2 и 3 секунды
        true  // повторить
    } else false  // не повторять
}
```

В карточке `source.retry(1) { it is IOException }.catch { if (it is IOException) emit(-1) else throw it }` отдаёт `7` со второй попытки. Если обе попытки завершаются `IOException`, fallback равен `-1`. Повтор начинает upstream заново, включая побочные эффекты и уже выданные элементы. Ошибка `collect` проходит мимо обоих операторов. Отмена сбора распространяется дальше. `onCompletion` получает `null` при нормальном завершении и причину при ошибке или отмене. [Ошибки и повтор в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/operators/Errors.kt)

## Q7. Как сдерживается производитель в последовательном flow { } без межкорутинного буфера?

```text
kotlinx.coroutines 1.10.2. Одна корутина, последовательный flow { }.
Производитель пишет before 1, вызывает emit(1), пишет after 1, затем emit(2).
Коллектор для каждого элемента пишет begin, делает delay(100) и пишет end.
Никаких buffer, flowOn или других межкорутинных операторов.
Когда выводится after 1 относительно end 1?
```

В обычном последовательном Flow без буфера `emit` — suspend-вызов: производитель приостанавливается, пока коллектор обрабатывает значение. Очередь не растёт без явного буфера. Операторы `buffer` и `conflate` меняют эту связь; в RxJava для управления напором выделен тип `Flowable`.

Когда такое жёсткое связывание не нужно, поведение настраивают операторами:

```kotlin
// buffer — буферизует до N элементов, производитель продолжает
flow.buffer(64)
    .collect { slowConsumer(it) }

// conflate — только последнее значение (пропускает промежуточные)
flow.conflate()
    .collect { processLatest(it) }

// collectLatest — отменяет предыдущую обработку при новом элементе
flow.collectLatest { value ->
    delay(100)  // долгая обработка
    process(value)  // если придёт новый элемент до завершения — отменится
}
```

**Как выбрать стратегию:**
- `buffer(N)` с обычной стратегией SUSPEND – когда нужна перекрытие работы производителя и потребителя при нормальном сборе без сброса элементов: при заполнении буфера отправитель приостанавливается. Явный `onBufferOverflow = DROP_OLDEST` или `DROP_LATEST` меняет это поведение.
- `conflate()` – когда важно только **последнее** значение и промежуточные можно отбросить (прогресс загрузки, координаты курсора). Отдельный `conflate()` эквивалентен `buffer(0, onBufferOverflow = DROP_OLDEST)` с эффективным местом для одного ожидающего элемента. Соседние буферизующие операторы могут слиться, поэтому для цепочки ёмкость нужно выводить из всей конфигурации.
- `collectLatest { }` — когда обработку предыдущего элемента нужно **прервать** при появлении нового (живой поиск, перерисовка по последнему состоянию).

В карточке `after 1` выводится после `end 1`. Последовательный `emit` передаёт управление downstream в той же корутине. С `buffer(1)` производитель может продолжить работу, пока потребитель обрабатывает `1`. `collectLatest` отменяет незавершённое и кооперативно отменяемое действие. Уже сделанные записи или внешние вызовы сами не откатываются. [buffer в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/operators/Context.kt)

## Q8. Для чего нужны channelFlow и callbackFlow?

```text
kotlinx.coroutines 1.10.2. Два независимых сценария.
A. Две дочерние корутины читают источники и передают значения в один Flow.
B. Внешний API регистрирует listener и вызывает его с произвольного потока.
При отмене сбора B требуется снять регистрацию. API допускает конкурентные
вызовы listener и снятие регистрации. Какой builder подходит в каждом случае?
```

Обычный `flow { }` запрещает эмитить из другой корутины: `emit` должен вызываться строго в том же контексте, иначе будет ошибка нарушения контекста. `channelFlow` и `callbackFlow` снимают это ограничение — внутри они дают канал, в который можно безопасно писать из нескольких корутин и из callback-ов через `send`/`trySend`.

- **`channelFlow`** — когда поток собирается из нескольких параллельных источников (несколько корутин пишут в один поток). Можно запускать вложенные `launch` и слать элементы конкурентно.
- **`callbackFlow`** — мост между callback-API и Flow: подписываемся на listener, шлём события через `trySend`, а в `awaitClose` отписываемся при отмене коллектора. Для долгоживущей регистрации `awaitClose` нужен, чтобы удерживать блок и освободить listener. Если блок вернётся с открытым каналом, будет `IllegalStateException`; заранее закрытый канал — отдельный допустимый случай.

```kotlin
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

fun <T> mergeSources(first: Flow<T>, second: Flow<T>): Flow<T> = channelFlow {
    launch { first.collect { send(it) } }
    launch { second.collect { send(it) } }
}
```

Для `callbackFlow` используем учебный интерфейс источника. Его реализация допускает конкурентный вызов функции обратного вызова и `unregister`. Снятие регистрации получает тот же экземпляр функции, который был передан в `register`.

```kotlin
import java.util.concurrent.atomic.AtomicLong
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.*

interface ConnectivitySource {
    fun register(listener: (Boolean) -> Unit)
    fun unregister(listener: (Boolean) -> Unit)
}

fun observeConnectivity(
    source: ConnectivitySource,
    rejectedSends: AtomicLong
): Flow<Boolean> = callbackFlow {
    val listener: (Boolean) -> Unit = { connected ->
        if (trySend(connected).isFailure) rejectedSends.incrementAndGet()
    }
    source.register(listener)
    awaitClose { source.unregister(listener) }
}
```

Счётчик учитывает отказы `trySend`, в том числе при заполненном буфере или уже закрытом канале.

`callbackFlow` — стандартный способ оборачивания listener-based API (Android LocationManager, Firebase, WebSocket) в Flow.

Оба builder-а холодные. `channelFlow` завершается после своего блока и всех дочерних корутин. В варианте B `callbackFlow` регистрирует отдельный listener на каждый сбор, а `awaitClose` снимает его при закрытии или отмене. Регистрация и снятие должны быть безопасны при конкурентном обратном вызове. При заполненном буфере с `SUSPEND` вызов `trySend` может сразу завершиться неудачей. Для источника без поддержки замедления отдельно определите политику переполнения. [Callback и channel builders 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/Builders.kt)

## Q9. Как тестировать Kotlin Flow?

```text
kotlinx-coroutines-test 1.10.2, Turbine 1.2.1, JVM.
Конечный источник выдаёт 2 после delay(1000) на тестовом диспетчере.
Отдельный MutableStateFlow(0) меняется на 1 после первой проверки.
Нужно проверить оба случая, включая начальное значение состояния,
и завершить тест без ожидания завершения StateFlow.
```

Для тестов suspend-кода удобно использовать `runTest`: `delay` на тестовом диспетчере идёт по виртуальному времени. Диспетчер вне `TestCoroutineScheduler` может ждать реальные задержки. Дальше выбирают подход по типу потока:

- **Конечный Flow** можно собрать через `flow.toList()` и проверить содержимое. Холодный источник тоже может работать бесконечно.
- **Hot flow** (`StateFlow`/`SharedFlow`) сам не завершится, поэтому неограниченный `toList()` будет ждать. Сбор ограничивают `take`, отменой `Job` или используют **Turbine** для проверки отдельных эмиссий. В конце блока Turbine непрочитанные события потребляют или явно игнорируют.
- `runCurrent()` выполняет задачи текущего виртуального момента, `advanceUntilIdle()` продвигает виртуальное время обычных задач до исчерпания. Для долгоживущего коллектора подходит `backgroundScope` или явный `cancelAndJoin()`. Чтобы увидеть переход из `0` в `1`, дождитесь первого значения до записи `1`.

```kotlin
import app.cash.turbine.test
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.test.runTest

@OptIn(ExperimentalCoroutinesApi::class)
fun main() = runTest {
    val startedAt = testScheduler.currentTime
    val finite = flow {
        delay(1000)
        emit(2)
    }
    check(finite.toList() == listOf(2))
    check(testScheduler.currentTime - startedAt == 1000L)

    val state = MutableStateFlow(0)
    state.test {
        check(awaitItem() == 0)
        state.value = 1
        check(awaitItem() == 1)
        cancelAndIgnoreRemainingEvents()
    }
}
```

```kotlin
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest

@OptIn(ExperimentalCoroutinesApi::class)
fun checkStateWithoutTurbine() = runTest {
    val state = MutableStateFlow(0)
    val seen = mutableListOf<Int>()
    val job = launch { state.take(2).toList(seen) }
    runCurrent()
    state.value = 1
    job.join()
    check(seen == listOf(0, 1))
}
```

В обоих примерах тест завершается. Первый `delay` продвигает виртуальные часы на `1000` мс. `take(2)` ограничивает число элементов, но сам по себе не помогает, если второго отличающегося состояния не будет. [runTest](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-test/kotlinx.coroutines.test/run-test.html), [Turbine 1.2.1](https://github.com/cashapp/turbine/blob/1.2.1/README.md)

## Q10. Чем Flow отличается от RxJava Observable?

```text
kotlinx.coroutines 1.10.2, RxJava 3.1.10.
Источник выдаёт 1000 элементов, а обработка каждого приостанавливается.
Сравните последовательный flow { } без буфера и Observable с observeOn.
Элементы нельзя терять. Как различается управление скоростью и отменой?
Какой контракт RxJava позволяет потребителю запрашивать порции элементов?
```

Концептуально оба — реактивные потоки данных, но Flow построен на корутинах, а RxJava — на собственном рантайме и интерфейсах `Disposable`/`Scheduler`. Главная разница в эргономике: в Flow асинхронность выражается обычным suspend-кодом (без callback-цепочек), отмена и контекст наследуются от корутин, а backpressure встроен без отдельного типа.

| Критерий | Kotlin Flow | RxJava Observable |
|----------|-------------|-------------------|
| Язык | Kotlin (coroutines) | Java/Kotlin |
| Отмена | `cancel()` корутины | `Disposable.dispose()` |
| Контекст | `flowOn(Dispatcher)` | `observeOn()` / `subscribeOn()` |
| Backpressure | В последовательном `flow` следующий `emit` ждёт downstream | `Observable` не использует demand, `Flowable` поддерживает `request(n)` |
| Hot stream | `StateFlow`/`SharedFlow` | `Subject` / `ConnectableObservable` |
| Тестирование | `Turbine` + `runTest` | `TestObserver` |

В карточке последовательный `flow { }` подстраивается под коллектора через приостановку. `Observable.observeOn` переносит уведомления downstream на другой Scheduler и может накапливать очередь при отставании. Для явного спроса используют `Flowable`, но внешний источник и выбранные операторы должны соблюдать нужную политику. `Disposable.dispose()` останавливает подписку RxJava, `Job.cancel()` инициирует кооперативную отмену Flow. [Observable 3.x](https://reactivex.io/RxJava/3.x/javadoc/io/reactivex/rxjava3/core/Observable.html), [Flowable 3.x](https://reactivex.io/RxJava/3.x/javadoc/io/reactivex/rxjava3/core/Flowable.html)

## Q11. Как использовать flowOn для смены контекста?

```text
kotlinx.coroutines 1.10.2. collect выполняется в корутине на Dispatchers.Main;
Main, IO и Default установлены. Какой диспетчер увидит каждый этап?

flow { emit(readFromDisk()) }
    .flowOn(Dispatchers.IO)
    .map { parse(it) }
    .flowOn(Dispatchers.Default)
    .collect { show(it) }
```

`flowOn(dispatcher)` переключает контекст выполнения для всех операторов **выше себя** по цепочке (upstream) — но не трогает то, что ниже, и не меняет контекст `collect`. Это решает типичную задачу: тяжёлую работу (IO, парсинг) увести с главного потока, оставив сбор и обновление UI на нём.

Важная деталь: контекст коллектора задаётся снаружи, той корутиной, в которой вызван `collect`. `flowOn` не может его поменять – отсюда и направление «только вверх». В карточке `readFromDisk` работает на IO, `parse` на Default, `show` на Main. Соседние `flowOn` сливаются, при совпадении ключа контекста выигрывает первый по порядку в цепочке.

```kotlin
// flowOn меняет контекст выполнения UPSTREAM операторов
flow {
    emit(readFromDisk())  // выполняется на IO
}
.map { transform(it) }        // тоже на IO (до flowOn)
.flowOn(Dispatchers.IO)       // ← меняет контекст всего выше
.filter { it.isNotEmpty() }   // выполняется на Main при сборе на Main
.collect { updateUI(it) }     // запускается в текущей корутине

// Несколько flowOn для разных этапов
flow { emit(readFromDisk()) }
    .flowOn(Dispatchers.IO)
    .map { parse(it) }
    .flowOn(Dispatchers.Default)  // CPU-интенсивный парсинг
    .collect { show(it) }          // в контексте вызывающей корутины
```

В 1.10.2 при смене диспетчера `flowOn` использует канал между корутинами. При неизменном диспетчере цепочка остаётся последовательной. При отмене на границе канала возможна потеря уже переданных туда элементов. `SharedFlow` сам по себе не имеет контекста исполнения, поэтому непосредственный `flowOn` его не меняет. Внутри `flow { }` можно вычислить значение в `withContext`, вернуться в исходный контекст и затем вызвать `emit`. [Context.kt в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/operators/Context.kt)

## Q12. Что такое flatMapLatest, flatMapMerge, flatMapConcat?

```text
kotlinx.coroutines 1.10.2. Для каждого оператора отдельный сбор.
Все корутины работают на одном виртуальном планировщике.
Готовые задачи текущего момента выполняются до продвижения времени.
Первый внешний emit вызывается в 0 мс. Коллектор принимает значения
без задержки. Дополнительных операторов, I/O и задержки очистки нет.

val outer = flow {
    emit("A")
    delay(10)
    emit("B")
}
fun inner(id: String): Flow<String> = flow {
    delay(if (id == "A") 100L else 20L)
    emit(id)
}

У всех трёх операторов transform = { id -> inner(id) }.
Вызов inner сразу возвращает холодный Flow, задержка начинается при сборе.
Сравните порядок результатов flatMapLatest, flatMapConcat
и flatMapMerge(concurrency = 2).
```

Это три варианта «плоского» разворачивания: каждый элемент исходного потока превращается во вложенный Flow, а результаты сливаются в один. Различаются они **тем, как обрабатываются перекрывающиеся вложенные потоки**, когда новый элемент пришёл раньше, чем завершился предыдущий вложенный поток:

- **`flatMapLatest`** — отменяет предыдущий вложенный поток при появлении нового элемента. Нужен «только последний» результат.
- `flatMapMerge` собирает вложенные потоки конкурентно и сливает значения по мере готовности. В 1.10.2 значение по умолчанию равно 16, если системное свойство `kotlinx.coroutines.flow.defaultConcurrency` не переопределено на JVM. Порядок результатов не гарантирован.
- **`flatMapConcat`** — строго последовательный: следующий вложенный поток стартует только после полного завершения предыдущего. Порядок сохраняется.

```kotlin
// flatMapLatest — отменяет предыдущую трансформацию при новом элементе
searchQuery.flatMapLatest { query ->
    searchApi.search(query)  // предыдущий запрос отменяется
}

// fetchById(id) здесь suspend-функция с одним результатом
ids.flatMapMerge(concurrency = 4) { id ->
    flow { emit(fetchById(id)) }  // до четырёх запросов в работе
}

// Следующий запрос начнётся после завершения текущего вложенного сбора
ids.flatMapConcat { id ->
    flow { emit(fetchById(id)) }
}
```

| Оператор | Поведение | Применение |
|----------|-----------|------------|
| `flatMapLatest` | Отмена предыдущего | Поисковые запросы |
| `flatMapMerge` | Параллельно | Независимые запросы |
| `flatMapConcat` | Последовательно | Зависимые операции |

В карточке `flatMapLatest` отменяет A при внешнем B в 10 мс и выдаёт B в 30 мс. У `flatMapMerge(2)` первый вложенный сбор стартует в 0 мс, второй в 10 мс. На выходе B в 30 мс и A в 100 мс. В `flatMapConcat` первый внешний `emit` возвращается после завершения сбора A в 100 мс. Только тогда начинается внешний `delay(10)`, поэтому B стартует в 110 мс и выходит в 130 мс.

`flatMapMerge` вызывает `transform` последовательно и конкурентно собирает уже возвращённые Flow. Для самопроверки добавьте `delay(110)` в `transform` только при B, перед вызовом `inner(id)`. В этом случае у `flatMapMerge(2)` новый порядок. B начнёт вложенный сбор в 120 мс и выйдет в 140 мс, после A в 100 мс. По той же причине вызов `fetchById(id)` прямо в `transform` начнёт I/O до возврата Flow и сериализует такие запросы.

`flatMapLatest` по умолчанию буферизует выход. Уже выданные значения остаются у коллектора. В 1.10.2 для всех трёх операторов нужен opt-in `ExperimentalCoroutinesApi`. [Merge.kt в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/operators/Merge.kt)

## Q13. Как интегрировать Kotlin Flow со Spring WebFlux?

```text
Spring WebFlux 6.2.19, Kotlin/JVM, kotlinx-coroutines-reactor 1.10.2.
В classpath есть kotlin-reflect. Клиент принимает text/event-stream.
Сервис orders.events(id) возвращает Flow<String> и выдаёт CREATED, затем PAID.
Как объявить возвращаемый тип и media type контроллера, чтобы клиент
получал отдельное SSE для каждого события по мере их появления?
```

Spring WebFlux 6.2.19 адаптирует `Flow<T>` в реактивный `Publisher` при наличии `kotlinx-coroutines-reactor`. Контроллер объявляет `Flow<T>` напрямую. Обычная `suspend fun` с результатом `T` соответствует асинхронному одиночному значению, а с результатом `T?` допускает пустое завершение. [Spring Coroutines 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/framework-docs/modules/ROOT/pages/languages/kotlin/coroutines.adoc)

Для SSE укажите `produces = [MediaType.TEXT_EVENT_STREAM_VALUE]`. В карточке `Flow<String>` даёт два SSE с данными `CREATED` и `PAID`. Для именованных событий или идентификаторов можно вернуть `Flow<ServerSentEvent<T>>`. Обычный ответ с `application/json` имеет другой контракт представления. Возвращаемый `Flow` не превращает блокирующий JDBC в неблокирующий источник.

Для `Flow<OrderEvent>` из следующего примера WebFlux нужен настроенный SSE encoder, который умеет сериализовать DTO `OrderEvent`, например Jackson JSON encoder. Ветка для строк использует встроенную поддержку `String`. Для объекта при отсутствии подходящего encoder запись SSE завершается `CodecException`. [SSE writer в Spring Framework 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-web/src/main/java/org/springframework/http/codec/ServerSentEventHttpMessageWriter.java)

```kotlin
// Spring WebFlux поддерживает Flow напрямую
@RestController
@RequestMapping("/orders")
class OrderController(private val service: OrderService) {

    @GetMapping
    fun getOrders(): Flow<OrderDto> = service.streamOrders()

    @GetMapping("/{id}/events", produces = [MediaType.TEXT_EVENT_STREAM_VALUE])
    fun streamEvents(@PathVariable("id") id: String): Flow<OrderEvent> =
        service.getOrderEvents(id)
}

// Repository с R2DBC
interface OrderRepository : CoroutineCrudRepository<Order, Long> {
    fun findByStatus(status: OrderStatus): Flow<Order>
}
```

В Spring Data Relational 3.5 `CoroutineCrudRepository` предоставляет `suspend fun findById(id): Order?` и `fun findAll(): Flow<Order>`. Для операций из примера нужен настроенный R2DBC-репозиторий и соответствующий драйвер. [Spring Data Relational 3.5](https://docs.spring.io/spring-data/relational/reference/3.5/kotlin/coroutines.html)

## Q14. Как избежать memory leak при использовании SharedFlow?

```text
AndroidX Lifecycle 2.8.7, Fragment и долгоживущий SharedFlow.
В STARTED нужно обрабатывать события через view текущего фрагмента.
В STOPPED обработка должна прекратиться. View может пересоздаваться
при сохранении экземпляра Fragment, а при возврате в STARTED сбор нужен снова.
Какому владельцу и состоянию жизненного цикла привязать сбор?
```

Коллектор горячего потока обычно остаётся активным, пока живёт его корутина.
Если лямбда удерживает view фрагмента, сбор в слишком долгоживущем scope
может удерживать уже уничтоженное представление или обращаться к нему.
Для UI из карточки владелец подписки совпадает с жизненным циклом view.

```kotlin
override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
    super.onViewCreated(view, savedInstanceState)
    val owner = viewLifecycleOwner
    owner.lifecycleScope.launch {
        owner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.events.collect { event -> render(view, event) }
        }
    }
}
```

В AndroidX Lifecycle `repeatOnLifecycle` доступен с 2.4.0. В 2.8.7 блок
отменяется при уходе ниже `STARTED` и запускается заново при возвращении.
`viewLifecycleOwner.lifecycleScope` окончательно отменяется при разрушении view.
`viewModelScope` подходит для работы модели, которую нужно отменить при её
очистке. Для ручного управления сохраните `Job`, отменяйте его на `onStop`
и запускайте новый на `onStart`. Отдельно настройте хранение событий, если
их нужно доставлять после возвращения экрана. [Lifecycle](https://developer.android.com/reference/kotlin/androidx/lifecycle/Lifecycle)

## Q15. Что произойдёт при исключении внутри flow { } без catch?

```text
kotlinx.coroutines 1.10.2. Один последовательный сбор, без буфера и retry.
Коллектор печатает принятое число и сам не выбрасывает исключений.

val fail = true
val source = flow {
    emit(1)
    if (fail) throw IllegalStateException("source failed")
    emit(2)
}
source.collect { println(it) }
println("done")

Что наблюдает вызывающая корутина до и после collect?
```

Исключение **прекращает поток и распространяется вниз до коллектора** как обычное исключение корутины. В последовательном сценарии карточки `1` уже обработана к моменту ошибки. `2` и `done` не печатаются, `collect` выбрасывает `IllegalStateException("source failed")`. Вызывающий код может обработать её через `try/catch`. При наличии буфера вывод о доставке каждого уже отправленного, но ещё не обработанного значения требует отдельной проверки.

Тонкость, которую часто проверяют на собеседовании: оператор `catch` ловит только **upstream**-исключения (из производителя и операторов выше). Исключение, брошенное **внутри блока `collect`**, считается ошибкой потребителя и оператором `catch` не перехватывается – это прямое следствие прозрачности исключений. Если ошибка обработки восстанавливаема, перехватите её в обработчике или вокруг вызова `collect`. Порядок операторов определяет границу `catch`.

```kotlin
val flow = flow {
    emit(1)
    throw RuntimeException("Oops!")
    emit(2)  // не будет выполнено
}

// Исключение распространяется до коллектора
try {
    flow.collect { println(it) }  // напечатает 1, затем бросит исключение
} catch (e: RuntimeException) {
    println("Caught: ${e.message}")  // Caught: Oops!
}

// catch оператор ловит UPSTREAM исключения, но НЕ exceptions в самом collect
flow.catch { e -> emit(-1) }
    .collect { println(it) }  // 1, -1

// исключения в самом collect НЕ ловятся оператором catch
flow.catch { emit(-1) }
    .collect {
        if (it == 1) throw IllegalStateException("in collect!")  // НЕ перехватывается catch
    }
```

## Q16. Как работают zip и combine?

```text
kotlinx.coroutines 1.10.2. Два конечных источника.
Числа: 1 в 0 мс, 2 в 20 мс. Буквы: A в 10 мс, B в 30 мс, C в 40 мс.
Для combine времена измерены от старта сбора на одном виртуальном
планировщике, обработчик успевает обработать каждую эмиссию.
Для zip сравните пары по порядку, без привязки к времени.
Преобразование в обоих случаях строит строку из числа и буквы.
```

Оба объединяют два потока в один, но по разной логике срабатывания:

- **`zip`** работает **попарно**: ждёт по одному элементу из каждого потока, объединяет их в пару и движется дальше. Если потоки разной длины, результат завершается, как только закончится более короткий — лишние элементы длинного потока отбрасываются. Подходит, когда элементы строго соответствуют друг другу по позиции.
- `combine` пересчитывает результат по последним доступным значениям обоих потоков. Первый результат появляется после того, как оба потока выдали хотя бы по одному значению. При быстрых эмиссиях `combine` может сгруппировать обновления и пропустить промежуточные комбинации. Подходит для комбинирования независимых состояний (например, фильтр + поисковый запрос).

```kotlin
val numbers = flow {
    emit(1)
    delay(20)
    emit(2)
}
val letters = flow {
    delay(10)
    emit("A")
    delay(20)
    emit("B")
    delay(10)
    emit("C")
}

check(numbers.zip(letters) { n, l -> "$n$l" }.toList() == listOf("1A", "2B"))
// При разнесённых во времени обновлениях и быстрой обработке:
check(numbers.combine(letters) { n, l -> "$n$l" }.toList() ==
    listOf("1A", "2A", "2B", "2C"))
```

| Оператор | Поведение | Применение |
|---|---|---|
| `zip` | Попарно, ждёт оба потока | Объединение парных результатов |
| `combine` | Последнее значение обоих | Комбинирование состояний |

При завершении более короткого источника `zip` отменяет оставшийся сбор. У `combine` законченный источник может продолжать участвовать своим последним значением, пока другой ещё эмитирует. Для проверки точного порядка примера используйте виртуальное время. [Zip.kt в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/operators/Zip.kt)

## Q17. Что такое scan и runningFold?

```text
kotlinx.coroutines 1.10.2. Конечный flowOf(2, 3, 5).
Для scan, runningFold и fold начальное значение 10. Для всех операторов
операция одна и та же: acc + value. Что можно собрать из каждого
промежуточного оператора и что вернут fold и reduce?
Что изменится для пустого потока?
```

`scan` и `runningFold` — синонимы. Оба принимают начальное значение и эмитят его, затем накопленный результат после каждого элемента. `fold` тоже принимает начальное значение, но отдаёт только итог. `reduce` начального аргумента не принимает и тоже отдаёт только итог.

Из-за этого `scan` удобен там, где нужна не итоговая сумма, а вся **история накопления**: бегущий итог, прогресс, последовательность состояний.

```kotlin
// scan — эмитирует накопленный результат после каждого элемента
flowOf(1, 2, 3, 4, 5)
    .scan(0) { accumulator, value -> accumulator + value }
    .collect { println(it) }
// 0, 1, 3, 6, 10, 15  (начальное значение + каждый шаг)

// runningFold — псевдоним scan
flowOf(1, 2, 3)
    .runningFold(emptyList<Int>()) { acc, value -> acc + value }
    .collect { println(it) }
// [], [1], [1,2], [1,2,3]
```

**Применение:**
- Накопленная статистика (running total, running average)
- История изменений состояния
- Прогрессивное построение списка

Для `flowOf(2, 3, 5)` в карточке `scan` и `runningFold` дают `[10, 12, 15, 20]` после сбора, `fold` возвращает `20`, `reduce` возвращает `10`. Для пустого потока первые два дают `[10]`, `fold` возвращает `10`, `reduce` выбрасывает `NoSuchElementException`. Создавайте новый аккумулятор на шаг или используйте неизменяемые значения. Начальный объект передаётся по ссылке и может оказаться общим для нескольких сборов, а изменение одного объекта на месте искажает накопленную историю. [Reduce.kt в 1.10.2](https://github.com/Kotlin/kotlinx.coroutines/blob/1.10.2/kotlinx-coroutines-core/common/src/flow/terminal/Reduce.kt)

---

## See also

- [Kotlin Coroutines](kotlin-coroutines-interview.md) — suspend функции, CoroutineScope, Job, Dispatcher
- [Kotlin](kotlin-interview.md) — основы языка, null safety, data classes
- [Spring WebFlux](../../frameworks/spring/spring-webflux-interview.md) — реактивный стек Spring, Mono/Flux vs Flow
- [Reactive Streams](../../reactive/reactive-streams-interview.md) — спецификация backpressure (Publisher/Subscriber/Subscription)
- [Project Reactor](../../reactive/project-reactor-interview.md) — Reactor (Java): Mono, Flux — аналог Flow
- [RxJava](../../reactive/rxjava-interview.md) — сравнение Flow vs Observable/Flowable
- [Kotlin Serialization](kotlin-serialization-interview.md) — сериализация данных в Flow pipeline
- [Spring R2DBC](../../frameworks/spring/spring-r2dbc-interview.md) — реактивная работа с БД, возвращает Flow
