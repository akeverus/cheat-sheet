---
title: "Вопросы на собеседовании: Коллекции Java"
description: "Комплексное руководство по вопросам собеседования на тему Java Collections Framework для Senior Java Developer. Включает детальные объяснения концепций, практические примеры на Java, схемы, best practices и troubleshooting."
tags:
  - interview
  - programming-languages
  - java-collections-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Collections"
  - "Java Collections Framework"
  - "Java Collections собеседование"
prerequisites: []
next: []
updated: "2026-11-05"
---
# Вопросы на собеседовании: Коллекции Java

Комплексное руководство по вопросам собеседования на тему `Java Collections Framework` для `Senior Java Developer`. Включает детальные объяснения концепций, практические примеры на `Java`, схемы, best practices и troubleshooting.

## Полезные ссылки

### Официальная документация

- [Java Collections Framework Documentation](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/package-summary.html)
- [Java API Documentation](https://docs.oracle.com/en/java/javase/17/docs/api/)
- [Java Collections Interview Questions — Baeldung](https://www.baeldung.com/java-collections-interview-questions) — вопросы с ответами по Collections Framework
- [The Java HashMap Under the Hood — Baeldung](https://www.baeldung.com/java-hashmap-advanced) — внутреннее устройство HashMap
- [Java HashMap Load Factor — Baeldung](https://www.baeldung.com/java-hashmap-load-factor) — load factor и rehashing
- [Guide to the Java Queue Interface — Baeldung](https://www.baeldung.com/java-queue) — очереди: PriorityQueue, ArrayDeque, BlockingQueue

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Иерархия и основные интерфейсы**
- [Q1. (!) Опишите иерархию типов `Collection`](#q1--опишите-иерархию-типов-collection)
- [Q2. (!) Реализации `Collection` и оценка их быстродействия](#q2--реализации-collection-и-оценка-их-быстродействия)
- [Q3. (!) Что такое `Map` и чем отличается от `Collection`?](#q3--что-такое-map-и-чем-отличается-от-collection)
- [Q4. Как выбрать между `List`, `Set` и `Map`?](#q4-как-выбрать-между-list-set-и-map)
- [Q5. Что такое интерфейс `Iterable` и как он связан с `Collection`?](#q5-что-такое-интерфейс-iterable-и-как-он-связан-с-collection)

**List (ArrayList, LinkedList)**
- [Q6. (!) В чем разница между `LinkedList` и `ArrayList`?](#q6--в-чем-разница-между-linkedlist-и-arraylist)
- [Q7. Как работает автоматическое расширение `ArrayList`?](#q7-как-работает-автоматическое-расширение-arraylist)
- [Q8. Что такое `CopyOnWriteArrayList`?](#q8-что-такое-copyonwritearraylist)
- [Q9. В чём разница между `List.of()` и `Arrays.asList()`?](#q9-в-чём-разница-между-listof-и-arraysaslist)

**Set (HashSet, TreeSet, LinkedHashSet)**
- [Q10. (!) В чем разница между `HashSet` и `TreeSet`?](#q10--в-чем-разница-между-hashset-и-treeset)
- [Q11. Что такое `LinkedHashSet` и когда его использовать?](#q11-что-такое-linkedhashset-и-когда-его-использовать)

**Map (HashMap, TreeMap, LinkedHashMap)**
- [Q12. (!) Что такое `HashMap` и как он устроен внутри?](#q12--что-такое-hashmap-и-как-он-устроен-внутри)
- [Q13. (!) Что происходит при коллизиях в `HashMap` и как работает treeification?](#q13--что-происходит-при-коллизиях-в-hashmap-и-как-работает-treeification)
- [Q14. (!) Какова цель параметров `initialCapacity` и `loadFactor`?](#q14--какова-цель-параметров-initialcapacity-и-loadfactor)
- [Q15. (!) Что такое `ConcurrentHashMap` и чем отличается от `HashMap`?](#q15--что-такое-concurrenthashmap-и-чем-отличается-от-hashmap)
- [Q16. (!) Контракт `equals` и `hashCode` для ключей `Map`](#q16--контракт-equals-и-hashcode-для-ключей-map)
- [Q17. Что такое `TreeMap` и какая сложность операций?](#q17-что-такое-treemap-и-какая-сложность-операций)
- [Q18. В чём разница между `HashMap` и `LinkedHashMap`?](#q18-в-чём-разница-между-hashmap-и-linkedhashmap)
- [Q19. Как реализовать `LRU`-кэш на `LinkedHashMap`?](#q19-как-реализовать-lru-кэш-на-linkedhashmap)
- [Q20. Что такое `WeakHashMap`?](#q20-что-такое-weakhashmap)
- [Q21. Что такое `IdentityHashMap`?](#q21-что-такое-identityhashmap)
- [Q22. В чём разница между `Collections.synchronizedMap` и `ConcurrentHashMap`?](#q22-в-чём-разница-между-collectionssynchronizedmap-и-concurrenthashmap)
- [Q23. Какие методы `Java 8+` добавлены в `Map`?](#q23-какие-методы-java-8-добавлены-в-map)

**Queue и Deque**
- [Q24. Что такое `Queue` и какие реализации?](#q24-что-такое-queue-и-какие-реализации)
- [Q25. Что такое `Deque` и когда использовать?](#q25-что-такое-deque-и-когда-использовать)
- [Q26. (!) Что такое `BlockingQueue` и паттерн `producer-consumer`?](#q26--что-такое-blockingqueue-и-паттерн-producer-consumer)
- [Q27. В чём разница между `ArrayDeque` и `LinkedList`?](#q27-в-чём-разница-между-arraydeque-и-linkedlist)

**Enum коллекции**
- [Q28. Что такое `EnumSet` и `EnumMap`?](#q28-что-такое-enumset-и-enummap)

**Итераторы и модификация**
- [Q29. (!) В чем разница между `fail-fast` и `fail-safe` итераторами?](#q29--в-чем-разница-между-fail-fast-и-fail-safe-итераторами)
- [Q30. Как итерировать и удалять элементы?](#q30-как-итерировать-и-удалять-элементы)
- [Q31. Что такое `Spliterator`?](#q31-что-такое-spliterator)
- [Q32. Что такое `ConcurrentModificationException`?](#q32-что-такое-concurrentmodificationexception)

**Сортировка и сравнение**
- [Q33. (!) Как использовать `Comparable` и `Comparator`?](#q33--как-использовать-comparable-и-comparator)
- [Q34. Какие алгоритмы сортировки используются в `Java`?](#q34-какие-алгоритмы-сортировки-используются-в-java)

**Immutable коллекции и утилиты**
- [Q35. Что такое `Collections.unmodifiableList`?](#q35-что-такое-collectionsunmodifiablelist)
- [Q36. (!) Что такое Immutable коллекции в `Java 9+`?](#q36--что-такое-immutable-коллекции-в-java-9)
- [Q37. Какие утилитные методы предоставляет класс `Collections`?](#q37-какие-утилитные-методы-предоставляет-класс-collections)

**Практические вопросы**
- [Q38. Почему нельзя использовать мутабельные объекты как ключи `HashMap`?](#q38-почему-нельзя-использовать-мутабельные-объекты-как-ключи-hashmap)
- [Q39. Как выбрать правильную коллекцию для конкретной задачи?](#q39-как-выбрать-правильную-коллекцию-для-конкретной-задачи)
- [Q40. Какие коллекции из сторонних библиотек стоит знать?](#q40-какие-коллекции-из-сторонних-библиотек-стоит-знать)
- [Q41. (!) Что такое `SequencedCollection`, `SequencedSet`, `SequencedMap` (Java 21)?](#q41--что-такое-sequencedcollection-sequencedset-sequencedmap-java-21)

**Продвинутые коллекции**
- [Q42. (!) Как устроен `ConcurrentHashMap` изнутри и почему он быстрее `Hashtable`?](#q42--как-устроен-concurrenthashmap-изнутри-и-почему-он-быстрее-hashtable)
- [Q43. (!) Какие ограничения у LRU-кэша на `LinkedHashMap` при конкурентном доступе?](#q43--какие-ограничения-у-lru-кэша-на-linkedhashmap-при-конкурентном-доступе)
- [Q44. Что такое `NavigableMap` и как использовать методы навигации `TreeMap`?](#q44-что-такое-navigablemap-и-как-использовать-методы-навигации-treemap)
- [Q45. Что такое `PriorityQueue` и как реализовать кастомный порядок?](#q45-что-такое-priorityqueue-и-как-реализовать-кастомный-порядок)
- [Q46. Когда `WeakHashMap` не удалит запись и почему это не обычный кэш?](#q46-когда-weakhashmap-не-удалит-запись-и-почему-это-не-обычный-кэш)

---

## Q1. (!) Опишите иерархию типов `Collection`

```text
Java 21+. Объявлены accept(Iterable<String> x) и inspect(SequencedCollection<String> x).
Есть List<String> list = new ArrayList<>(), Queue<String> queue = new ArrayDeque<>()
и Map<String, String> map = new HashMap<>().
Какие вызовы с этими переменными компилируются без приведения типа?
Отдельно рассмотрите map.values(). Учитывайте объявленный тип каждой переменной.
```

Иерархия типов `Collection` в `Java` центрируется вокруг интерфейса `Iterable`, от которого наследуется `Collection` — базовый интерфейс, описывающий основные операции: добавление, удаление, проверка наличия элемента и перебор.

Схема показывает основные отношения Java 21+. Промежуточные типы и часть рёбер опущены.

```mermaid
graph TD
    Iterable["Iterable&lt;T&gt;"]
    Collection["Collection&lt;T&gt;"]
    List["List&lt;T&gt;"]
    Set["Set&lt;T&gt;"]
    Queue["Queue&lt;T&gt;"]
    SortedSet["SortedSet&lt;T&gt;"]
    NavigableSet["NavigableSet&lt;T&gt;"]
    Deque["Deque&lt;T&gt;"]
    Map["Map&lt;K,V&gt;"]
    SortedMap["SortedMap&lt;K,V&gt;"]
    NavigableMap["NavigableMap&lt;K,V&gt;"]

    Iterable --> Collection
    Collection --> SC["SequencedCollection&lt;T&gt;"]
    SC --> List
    SC --> Deque
    Collection --> Set
    Collection --> Queue
    Set --> SortedSet
    SortedSet --> NavigableSet
    Queue --> Deque
    Map --> SortedMap
    SortedMap --> NavigableMap

    List -.-> AL["ArrayList"]
    List -.-> LL["LinkedList"]
    List -.-> COWAL["CopyOnWriteArrayList"]
    Set -.-> HS["HashSet"]
    Set -.-> LHS["LinkedHashSet"]
    NavigableSet -.-> TS["TreeSet"]
    Queue -.-> PQ["PriorityQueue"]
    Deque -.-> AD["ArrayDeque"]
    Deque -.-> LL
    Map -.-> HM["HashMap"]
    Map -.-> LHM["LinkedHashMap"]
    Map -.-> CHM["ConcurrentHashMap"]
    NavigableMap -.-> TM["TreeMap"]

    style Map fill:#f9e79f
    style Collection fill:#aed6f1
```

Основные ветви:

- **`List`** — упорядоченная последовательность с дубликатами и индексированным доступом
- **`Set`** — хранит только уникальные элементы
- **`Queue`** задаёт операции с головой очереди. Порядок определяет реализация. **`Deque`** добавляет операции с обоими концами
- **`Map`** — пары ключ-значение; **не** наследуется от `Collection`

| Интерфейс | Порядок элементов | Дубликаты | Индекс/ключ | Основное применение |
|-----------|-------------------|-----------|-------------|---------------------|
| `List` | Порядок позиций | Да | По индексу | Упорядоченные данные |
| `Set` | Нет (кроме `LinkedHashSet`, `TreeSet`) | Нет | Нет | Уникальные элементы |
| `Queue` | Зависит от реализации | Зависит от реализации | Нет | Очереди задач |
| `Deque` | Двунаправленный | Да | Нет | Стеки и двусторонние очереди |
| `Map` | Зависит от реализации | Ключи уникальны | По ключу | Пары ключ-значение |

`accept` принимает `list`, `queue` и `map.values()`. `inspect` из этих выражений принимает только `list`. Контракт `Queue` не включает `SequencedCollection`, хотя конкретная `ArrayDeque` реализует `Deque`. `map.values()` объявлен как `Collection<String>`, а сама карта находится за пределами иерархии `Collection`.

## Q2. (!) Реализации `Collection` и оценка их быстродействия

Оценка зависит от операции и от того, нужно ли сначала искать позицию. Пусть `n` обозначает число записей, `c` означает ёмкость таблицы. Средние оценки хеш-операций предполагают хорошее распределение хешей. Вставки иногда требуют расширения.

| Реализация | Поиск или доступ | Добавление и удаление | Полный обход |
|---|---|---|---|
| `ArrayList` | `get(i)` O(1), `contains` O(n) | В конец амортизированно O(1), сдвиг в середине O(n) | O(n) |
| `LinkedList` | `get(i)` и `contains` O(n) в худшем случае | По концам O(1), `add(i,e)` с поиском позиции O(n) | O(n) |
| `HashSet`, `HashMap` | `contains` элемента или поиск по ключу в среднем O(1) | В среднем O(1) с учётом амортизации роста | O(n + c) |
| `TreeSet`, `TreeMap` | O(log n) для элемента или ключа | O(log n) | O(n) |
| `LinkedHashSet` | `contains` в среднем O(1) | В среднем O(1) с учётом амортизации роста | O(n), обход по связям порядка |
| `PriorityQueue` | `peek` O(1), `contains` O(n) | `offer` и `poll` O(log n) для операций кучи, вставка может расширить массив. `remove(Object)` O(n) | O(n), порядок обхода не задан |
| `ArrayDeque` | `peekFirst` и `peekLast` O(1), `contains` O(n) | Вставки по концам амортизированно O(1), удаление по значению O(n) | O(n) |
| `EnumSet` | `contains` одной константы O(1) | Установка или сброс одного бита O(1) | Зависит от представления и числа констант, см. Q28 |

Массив даёт индексный доступ, список платит за поиск узла, дерево сохраняет порядок ключей. Для `HashSet` и `HashMap` чрезмерный запас ёмкости удорожает полный обход.

## Q3. (!) Что такое `Map` и чем отличается от `Collection`?

Интерфейс `Map` представляет отображение ключ-значение. Каждый ключ уникален, значения могут повторяться. `Map` **не наследуется** от `Collection`, потому что у них несовместимые контракты: методы `Collection` (`add(e)`, `iterator()` по элементам) оперируют одиночными элементами, а `Map` — парами. Связь с миром коллекций даётся через **представления** (views): `keySet()`, `values()`, `entrySet()` возвращают `Set`/`Collection`, через которые Map можно итерировать.

```java
Map<String, Integer> scores = new HashMap<>();
scores.put("Alice", 95);
scores.put("Bob", 87);
scores.putIfAbsent("Alice", 100);
var names = scores.keySet();
var points = scores.values();
var rows = scores.entrySet();
scores.put("Cara", 95);
names.remove("Bob");
```

| Реализация | Порядок | Производительность | `null` ключи | Потокобезопасность |
|------------|---------|-------------------|-------------|-------------------|
| `HashMap` | Не гарантирован | `O(1)` | Да (один) | Нет |
| `TreeMap` | Отсортированный | `O(log n)` для поиска по ключу | Естественный порядок отвергает `null`. Компаратор может разрешить | Нет |
| `LinkedHashMap` | По вставке или доступу согласно режиму | `O(1)` | Да | Нет |
| `ConcurrentHashMap` | Не гарантирован | Обычно `O(1)` для поиска по ключу | **Нет** | Да |

Представления связаны с картой по контракту. В примере после двух последних операций в `rows` видны Alice и Cara, а в `points` два значения 95. Удаление через `names` удаляет запись Bob из карты. Допустимые мутации зависят от поддержки исходной картой. Добавление через эти три представления не поддерживается.

## Q4. Как выбрать между `List`, `Set` и `Map`?

Выбор коллекции определяется семантикой данных:

- **`List`** — важен порядок, допускаются дубликаты, нужен индексированный доступ: история событий, очередь сообщений, результаты запроса
- **`Set`** — нужна уникальность и быстрая проверка наличия: уникальные ID, фильтрация дубликатов, теги
- **`Map`** — пары ключ-значение с быстрым поиском по ключу: кэши, словари, индексы

```text
Журнал хранит все события в порядке регистрации, включая повторы, и выдаёт событие по позиции.
Список допущенных ID отвечает на вопрос «входит ли ID» и хранит каждый ID один раз.
Каталог по ID возвращает текущее состояние пользователя, запись с тем же ID заменяет предыдущую.
Какие интерфейсы подходят для трёх задач?
```

```java
List<String> history = new ArrayList<>();
Set<String> uniqueIds = new HashSet<>();
Map<String, User> userCache = new HashMap<>();
```

Дополнительно учитывайте: нужен ли порядок (`LinkedHashSet` vs `HashSet`), нужна ли сортировка (`TreeSet`/`TreeMap`), нужна ли потокобезопасность (`ConcurrentHashMap`, `CopyOnWriteArrayList`).

## Q5. Что такое интерфейс `Iterable` и как он связан с `Collection`?

`Iterable<T>` задаёт контракт получения итератора и находится в корне иерархии коллекций. Его единственный абстрактный метод `iterator()` возвращает `Iterator<T>`, и именно на него опирается enhanced `for-loop`: цикл `for (T x : obj)` компилируется в вызов `obj.iterator()` с последующими `hasNext()`/`next()`. Поэтому в `for-each` можно подставить любой свой класс, реализовав `Iterable`:

```java
public interface Iterable<T> {
    Iterator<T> iterator();

    // default-методы (Java 8+)
    default void forEach(Consumer<? super T> action) { ... }
    default Spliterator<T> spliterator() { ... }
}
```

`Collection` расширяет `Iterable` и добавляет методы работы с группами элементов: `size()`, `add()`, `remove()`, `contains()`, `stream()` и др. Подробнее о стримах — в [вопросах по Java Stream API](java-stream-interview.md).

## Q6. (!) В чем разница между `LinkedList` и `ArrayList`?

Главное различие — структура данных под капотом, и из неё следует всё остальное. `ArrayList` — это динамический массив (быстрый доступ по индексу, дорогая вставка в середину), `LinkedList` — двусвязный список (дешёвые вставки/удаления по концам, но `O(n)` доступ по индексу и большой overhead на каждый элемент).

| Операция | `ArrayList` | `LinkedList` |
|----------|-----------|------------|
| Доступ по индексу (`get`) | `O(1)` | `O(n)` |
| Вставка в конец (`add`) | `O(1)` амортизированно | `O(1)` |
| Вставка в начало (`addFirst`) | `O(n)` | `O(1)` |
| Вставка в середину | `O(n)` | `O(n)` |
| Удаление из начала | `O(n)` | `O(1)` |
| Удаление из середины | `O(n)` | `O(n)` |
| Дополнительная память | Массив ссылок и запас ёмкости | Отдельный узел со ссылками на элемент и соседей |

`ArrayList` основан на **динамическом массиве**. Ссылки на элементы лежат последовательно в памяти, что обеспечивает отличную локальность данных и эффективное использование CPU-кэша. У `LinkedList` узлы **двусвязного списка** могут быть разбросаны по памяти, и переходы по ссылкам могут давать промахи кэша.

При вставке по индексу `LinkedList` сначала ищет узел, что в худшем случае занимает O(n). У `ArrayList` такой поиск не нужен, но вставка сдвигает хвост массива. Даже при одинаковом порядке роста время зависит от локальности, числа сдвигов и размера списка.

```java
// ArrayList — быстрый произвольный доступ
List<String> arrayList = new ArrayList<>();
arrayList.add("First");
arrayList.add("Second");
String first = arrayList.get(0); // O(1)

// LinkedList — быстрые операции в начале/конце
LinkedList<String> linkedList = new LinkedList<>();
linkedList.addFirst("Zero"); // O(1)
linkedList.removeLast();     // O(1)
```

Для обычного индексного списка начните с `ArrayList`. Размер обеих структур зависит от JVM, сжатия ссылок, выравнивания, запаса массива и того, учитываются ли сами элементы. Вставка или удаление через уже позиционированный `ListIterator` у `LinkedList` обходится без нового поиска узла.

## Q7. Как работает автоматическое расширение `ArrayList`?

```text
OpenJDK 26. Список создан как new ArrayList<Integer>(1).
Выполняются add(10), add(20), затем addAll(List.of(30, 40, 50)).
Рассмотрите минимально необходимую ёмкость на каждом шаге.
Что произойдёт, когда предпочтительный прирост окажется меньше запроса?
```

`ArrayList` хранит ссылки в массиве `Object[]`. Для конструктора без аргументов в OpenJDK 26 обычное первое добавление выделяет массив ёмкостью 10. Для уже выделенного массива вне предельных размеров расчёт можно записать так:

```java
int minimumGrowth = minimumCapacity - oldCapacity;
int preferredGrowth = oldCapacity >> 1;
int newCapacity = oldCapacity + Math.max(minimumGrowth, preferredGrowth);
```

После первого добавления ёмкость равна 1. Для второго элемента нужно вырасти минимум на 1, хотя предпочтительный прирост равен 0. После второго ёмкость равна 2. Для пакетного добавления требуется ёмкость 5, и минимальный прирост 3 снова больше предпочтительного. Порог максимальной длины массива обрабатывается отдельно. Конкретный коэффициент роста относится к реализации.

Расширение копирует ссылки за O(n). Серия одиночных добавлений в конец амортизированно стоит O(1) на добавление. Конструктор `new ArrayList<User>(1000)` заранее резервирует место. `trimToSize()` позволяет уменьшить запас массива до фактического размера.

## Q8. Что такое `CopyOnWriteArrayList`?

`CopyOnWriteArrayList` — потокобезопасная реализация `List` из пакета `java.util.concurrent`. При любой модификации (`add`, `set`, `remove`) создаётся **полная копия** внутреннего массива. Итератор работает со снимком на момент создания и **не выбрасывает** `ConcurrentModificationException`.

```java
List<EventListener> listeners = new CopyOnWriteArrayList<>();
listeners.add(new EventListener());

// Итерация безопасна даже при модификации из другого потока
for (EventListener listener : listeners) {
    listener.onEvent(event); // Другой поток может вызвать listeners.add(...)
}
```

**Когда использовать:** редкие записи и частое чтение — списки слушателей, конфигурации, белые списки. **Не использовать:** при частых модификациях или больших коллекциях (каждая запись — `O(n)` копирование). Подробнее о потокобезопасных коллекциях — в [вопросах по Java Concurrency](java-concurrency-interview.md).

## Q9. В чём разница между `List.of()` и `Arrays.asList()`?

`List.of()` (Java 9) возвращает **полностью неизменяемый** список: любая попытка модификации — `UnsupportedOperationException`, `null` запрещены. `Arrays.asList()` создаёт список **фиксированного размера, связанный с исходным массивом**: `set()` работает (и меняет массив), но `add()`/`remove()` запрещены. Это частая ловушка на собеседовании — `asList` лишь выглядит как обычный изменяемый список.

| Характеристика | `List.of()` (Java 9+) | `Arrays.asList()` |
|---------------|----------------------|-------------------|
| Изменяемость | Структурно неизменяемый | `set()` работает, `add()`/`remove()` — нет |
| `null` элементы | Запрещены (`NPE`) | Разрешены |
| Связь с массивом | Без связи с массивом аргументов | Да (`backed` массивом) |
| Память | Зависит от реализации | Обёртка над массивом |

```java
String[] arr = {"a", "b", "c"};
List<String> immutable = List.of("a", "b", "c");
List<String> backed = Arrays.asList(arr);

Runnable first = () -> immutable.set(0, "x");
Runnable second = () -> immutable.add("d");
Runnable third = () -> backed.set(0, "x");
Runnable fourth = () -> backed.add("d");
```

Запустите каждый сценарий отдельно. Первый, второй и четвёртый выбрасывают `UnsupportedOperationException`. Третий заменяет элемент списка и записывает `"x"` в `arr[0]`. Изменение `arr[1] = "y"` после этого видно как `backed.get(1) == "y"` по содержимому. При `Number[] numbers = new Integer[]{1, 2}` вызов `Arrays.asList(numbers).set(0, 2.5)` проходит компиляцию и выбрасывает `ArrayStoreException`: фактический массив принимает только `Integer`. Неизменяемость списка относится к его структуре и ссылкам на элементы. Состояние изменяемых элементов может меняться.

## Q10. (!) В чем разница между `HashSet` и `TreeSet`?

Это классический компромисс «скорость против порядка». `HashSet` построен на хэш-таблице — операции `O(1)` в среднем, но порядок итерации непредсказуем. `TreeSet` построен на красно-чёрном дереве — операции `O(log n)`, зато элементы всегда отсортированы и доступна навигация (ближайший больший/меньший, диапазоны). Берите `HashSet` по умолчанию; `TreeSet` — когда нужен порядок или диапазонные запросы.

| Операция | `HashSet` | `TreeSet` |
|----------|---------|---------|
| `add` / `remove` / `contains` | `O(1)` в среднем | `O(log n)` |
| Порядок итерации | Не гарантирован | Отсортированный |
| `null` элементы | Один `null` допустим | Естественный порядок отвергает. Компаратор может разрешить |
| Навигация | Нет | `first()`, `last()`, `lower()`, `higher()`, `subSet()` |
| Внутренняя реализация | `HashMap` | `TreeMap` (красно-чёрное дерево) |

```java
Set<String> hash = new HashSet<>(List.of("Charlie", "Alice", "Bob"));
NavigableSet<String> tree = new TreeSet<>(hash);
boolean exists = hash.contains("Bob");
String before = tree.lower("Bob");
Set<String> range = tree.subSet("Alice", "Charlie");
System.out.println(List.of(exists, before, range));
```

В примере поиск подтверждает наличие Bob, `lower` возвращает Alice, диапазон содержит Alice и Bob. У `HashSet` контракт не задаёт порядок вывода.

`HashSet` внутри — это `HashMap`, где значение — фиктивный объект `PRESENT`. Поэтому требования к `hashCode()`/`equals()` ключей применимы и к элементам `HashSet` — подробнее в [вопросах по Java Core](java-core-interview.md).

## Q11. Что такое `LinkedHashSet` и когда его использовать?

`LinkedHashSet` — гибрид `HashSet` с сохранением порядка вставки. Внутри — `LinkedHashMap`, где каждая запись содержит ссылки на предыдущий и следующий элемент.

```java
List<String> received = List.of("Charlie", "Alice", "Charlie", "Bob");
Set<String> linked = new LinkedHashSet<>(received);
Set<String> hash = new HashSet<>(received);
System.out.println(new ArrayList<>(linked));
System.out.println(new ArrayList<>(hash));
```

Первая строка имеет вид `[Charlie, Alice, Bob]`. Обычное повторное добавление через `add` сохраняет позицию первого появления. Для второй строки гарантирован состав из трёх элементов, порядок не задан.

**Когда использовать:** когда нужна уникальность **и** сохранение порядка вставки — например, результат обработки с удалением дубликатов, но сохранением исходного порядка.

## Q12. (!) Что такое `HashMap` и как он устроен внутри?

`HashMap` — основная реализация `Map`, хранящая пары через **хэширование**: позиция элемента вычисляется из `hashCode()` ключа, поэтому средняя сложность `get`/`put` — `O(1)`. Внутри это массив bucket'ов (ячеек); каждый bucket может содержать связанный список или красно-чёрное дерево узлов, попавших в одну ячейку из-за коллизий.

```mermaid
graph TD
    subgraph "HashMap (capacity=8, size=5)"
        B0["Bucket 0: null"]
        B1["Bucket 1: Entry(K1,V1)"]
        B2["Bucket 2: null"]
        B3["Bucket 3: Entry(K2,V2) → Entry(K5,V5)"]
        B4["Bucket 4: null"]
        B5["Bucket 5: Entry(K3,V3)"]
        B6["Bucket 6: null"]
        B7["Bucket 7: Entry(K4,V4)"]
    end

    style B3 fill:#f9e79f
```

**Путь `put(key, value)` в OpenJDK 26:**

1. Для `null` использовать хеш 0. Для ненулевого ключа получить `h = key.hashCode()` и смешать биты как `h ^ (h >>> 16)`.
2. Если таблицы ещё нет, выделить её. Затем взять индекс `hash & (capacity - 1)`.
3. В списке бакета сначала сравнить сохранённый смешанный хеш. Для кандидата с таким же хешем проверить идентичность ключей или `equals`. Для бакета-дерева использовать поиск в дереве.
4. Заменить значение найденной записи или добавить новый узел. Длинный список может инициировать преобразование бакета, см. Q13.

```java
Map<String, Integer> map = new HashMap<>(16, 0.75f);
map.put("Aa", 25);
map.put("BB", 30);
int first = map.get("Aa");
int second = map.get("BB");
```

У строк `Aa` и `BB` одинаковый хеш, но разные значения по `equals`. Карта хранит две записи, и чтения возвращают 25 и 30.

> Ёмкость уже выделенной таблицы в OpenJDK 26 представляет собой степень двойки (16, 32, 64...), что позволяет использовать быструю побитовую операцию `& (capacity - 1)` вместо `% capacity`.

## Q13. (!) Что происходит при коллизиях в `HashMap` и как работает treeification?

```text
OpenJDK 26. У двух HashMap ёмкости 32 и 64, load factor 0.75.
В каждой всего восемь BadKey с разными id в одном бакете-списке.
BadKey не реализует Comparable. У всех BadKey hashCode() возвращает 42, equals сравнивает id.
В каждую карту отдельно вызывают put с девятым, ранее отсутствовавшим id.
Что произойдёт в каждой карте и какова граница стоимости поиска отсутствующего BadKey?
```

В OpenJDK 26 коллизии могут образовывать цепочку узлов в бакете. Ниже две независимые карты в состоянии непосредственно перед сравнением результатов `put`.

```java
class BadKey {
    private final int id;
    BadKey(int id) { this.id = id; }

    @Override
    public int hashCode() { return 42; }

    @Override
    public boolean equals(Object o) {
        return o instanceof BadKey bk && bk.id == this.id;
    }
}
```

```mermaid
graph TD
    A["Карта A: ёмкость 32, один список из 8 BadKey"] --> X["Новый ID через put"]
    B["Карта B: ёмкость 64, один список из 8 BadKey"] --> Y["Новый ID через put"]
```

**Ключевые константы:**

| Константа | Значение | Описание |
|-----------|----------|----------|
| `TREEIFY_THRESHOLD` | **8** | Число уже имеющихся узлов цепочки, при котором новая вставка через `put` вызывает попытку преобразования |
| `UNTREEIFY_THRESHOLD` | **6** | Максимальный размер группы при разбиении дерева во время расширения, при котором она превращается в цепочку |
| `MIN_TREEIFY_CAPACITY` | **64** | Минимальная ёмкость таблицы для treeification |

На новой вставке через `put` первая карта расширится до 64, а во второй цепочка станет деревом. Обновление существующего ключа не добавляет узел. Путь `computeIfAbsent` проверяет свой счётчик иначе. При ёмкости 64 и семи узлах в бакете он может преобразовать список уже на добавлении восьмого узла.

У `BadKey` все хеши одинаковы и нет порядка `Comparable`. Поиск по сбалансированному дереву бакета может просматривать обе ветви, если одинаковый хеш и сравнение ключей не позволяют выбрать одну. Поэтому для произвольных ключей возможен линейный поиск даже после treeification. [Исходный код HashMap в OpenJDK 26](https://github.com/openjdk/jdk/blob/jdk-26%2B35/src/java.base/share/classes/java/util/HashMap.java).

## Q14. (!) Какова цель параметров `initialCapacity` и `loadFactor`?

```text
OpenJDK 26. Две HashMap созданы с initialCapacity = 16.
Коэффициенты загрузки равны 0.5 и 1.0. В каждую добавляются
различные ключи через put, без длинных цепочек коллизий.
На какой по счёту вставке после выделения таблицы каждая карта вырастет?
Вызывает ли перенос существующих узлов их key.hashCode() повторно?
```

`initialCapacity` задаёт запрос начальной ёмкости. В OpenJDK выделение таблицы отложено до первой записи, обычная ёмкость по умолчанию равна 16, запрос округляется до степени двойки в пределах реализации. `loadFactor` по умолчанию равен 0.75. При обычном росте `put` проверяет превышение порога после добавления новой записи. Попытка treeification при малой ёмкости тоже может привести к росту.

| Коэффициент | Первый порог при ёмкости 16 | Первая вставка с ростом по порогу |
|---|---|---|
| 0.5 | 8 | 9 |
| 0.75 | 12 | 13 |
| 1.0 | 16 | 17 |

Меньший коэффициент при одинаковой ёмкости даёт более ранний рост и обычно оставляет больше места на запись. При удвоении OpenJDK распределяет существующие узлы по дополнительному биту сохранённого смешанного хеша: индекс остаётся прежним или увеличивается на старую ёмкость. Вызов `key.hashCode()` для каждого переносимого ключа не нужен. Перенос требует работы над старой таблицей и её записями.

```java
int expectedSize = 1000;
Map<String, User> map = new HashMap<>(expectedSize * 4 / 3 + 1);
Map<String, User> map2 = HashMap.newHashMap(expectedSize); // Java 19+
```

Здесь `newHashMap` принимает ожидаемое число записей. Аргумент конструктора `HashMap` задаёт ёмкость таблицы. Расчёт через `4 / 3` в примере относится к данному небольшому размеру и коэффициенту 0.75.

## Q15. (!) Что такое `ConcurrentHashMap` и чем отличается от `HashMap`?

`ConcurrentHashMap` — потокобезопасная реализация `Map` из `java.util.concurrent`, оптимизированная для многопоточного доступа. В отличие от `Collections.synchronizedMap`, не блокирует всю таблицу целиком.

**Механизм в Java 8+:**
- Операции чтения (`get`) — **без блокировок** (через `volatile` переменные)
- Операции записи — **блокировка на уровне отдельного bucket'а** (через `synchronized` на первый узел bucket'а) или `CAS` (`Compare-And-Swap`) для пустых bucket'ов
- Множество потоков могут одновременно читать и писать в **разные** bucket'ы

```java
ConcurrentHashMap<String, Integer> counters = new ConcurrentHashMap<>();
counters.merge("hits", 1, Integer::sum);
counters.merge("hits", 1, Integer::sum);
counters.merge("errors", 1, Integer::sum);
long sum = counters.reduceValuesToLong(1L, Integer::longValue, 0L, Long::sum);
```

**Ключевые отличия от `HashMap`:**

| Характеристика | `HashMap` | `ConcurrentHashMap` |
|---------------|----------|-------------------|
| `null` ключи/значения | Допускает | **Запрещает** (`NPE`) |
| Потокобезопасность | Нет | Да |
| Итератор | `fail-fast` | `weakly consistent` |
| Атомарные операции | Нет | `compute`, `merge`, `putIfAbsent` |
| Блокировка | — | На уровне bucket'а |

`merge` атомарно обновляет отображение для одного ключа. В однопоточном примере сумма равна 3. При одновременных записях редукция не фиксирует снимок всей карты. Схема `computeIfAbsent(k, key -> new AtomicInteger()).incrementAndGet()` обновляет полученный объект уже после вызова карты. Такой счётчик отражает приращение в карте, пока привязка остаётся стабильной. При удалении или замене можно увеличить уже отсоединённый объект.

Подробнее о многопоточности — в [вопросах по Java Concurrency](java-concurrency-interview.md).

## Q16. (!) Контракт `equals` и `hashCode` для ключей `Map`

Правильная реализация `equals()` и `hashCode()` критически важна для корректной работы `HashMap`, `HashSet` и других hash-based коллекций.

**Контракт:**
1. Если `a.equals(b) == true`, то `a.hashCode() == b.hashCode()` — **обязательно**
2. Если `a.hashCode() == b.hashCode()`, это **не означает** `a.equals(b)` (коллизия допустима)
3. Если `a.hashCode() != b.hashCode()`, то `a.equals(b) == false` — **гарантировано**

```java
public class Employee {
    private final Long id;
    private final String name;

    public Employee(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee that = (Employee) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name); // Те же поля, что в equals!
    }
}
```

**Что произойдёт при нарушении контракта:**
- Если логически равные ключи возвращают разные `hashCode`, смешанные хеши тоже могут различаться. Даже в одном бакете OpenJDK отфильтрует запись по хешу до проверки `equals`. Например, при ёмкости 16 смешанные хеши 1 и 17 оба дают индекс 1
- Если `hashCode` совпадает, но `equals` не реализован — в одном bucket'е будут дубликаты логически одинаковых ключей

## Q17. Что такое `TreeMap` и какая сложность операций?

`TreeMap` — реализация `NavigableMap` на основе красно-чёрного дерева. Ключи всегда отсортированы — по `Comparable` или заданному `Comparator`.

```java
TreeMap<Integer, String> map = new TreeMap<>();
map.put(3, "Three");
map.put(1, "One");
map.put(5, "Five");
map.put(2, "Two");

// Навигационные методы
map.firstKey();              // 1
map.lastKey();               // 5
map.lowerKey(3);             // 2 (строго меньше)
map.floorKey(3);             // 3 (меньше или равно)
map.subMap(2, 5);            // {2=Two, 3=Three} — [2, 5)
map.headMap(3);              // {1=One, 2=Two}
map.tailMap(3);              // {3=Three, 5=Five}
map.descendingMap();         // {5=Five, 3=Three, 2=Two, 1=One}
```

Все основные операции — `O(log n)`. Используйте `TreeMap`, когда нужна сортировка ключей, диапазонные запросы или навигация. Для максимальной производительности без требований к порядку — `HashMap`.

## Q18. В чём разница между `HashMap` и `LinkedHashMap`?

`LinkedHashMap` расширяет `HashMap` и добавляет **двусвязный список** записей поверх хэш-таблицы, сохраняя порядок вставки (или порядок доступа при `accessOrder = true`).

```java
Map<String, Integer> plain = new HashMap<>();
Map<String, Integer> ordered = new LinkedHashMap<>();
for (Map<String, Integer> map : List.of(plain, ordered)) {
    map.put("C", 3);
    map.put("A", 1);
    map.put("B", 2);
    map.put("A", 10);
}
System.out.println(plain.keySet());
System.out.println(ordered.keySet());
```

У карты с порядком вставки набор ключей обходится как `[C, A, B]`, замена значения A сохраняет его позицию. Для `HashMap` порядок не гарантирован. У `LinkedHashMap` в режиме access-order обновление через `put` считается доступом.

Дополнительная память: **две ссылки на запись** (before/after) для поддержания двусвязного списка. Производительность операций такая же — `O(1)` в среднем.

## Q19. Как реализовать `LRU`-кэш на `LinkedHashMap`?

```text
Однопоточный LRU-кэш с пределом две записи. Клиенту доступны get и put.
Успешное чтение и обновление через put считаются обращениями к записи.
Из пустого состояния выполняются put("a", 1), put("b", 2), get("a"), put("c", 3).
Какой порядок от наименее к наиболее свежей записи будет после каждой операции?
Что должен ограничивать публичный API реализации?
```

`LinkedHashMap` в режиме access-order переставляет прочитанную или обновлённую запись в конец порядка обхода. `removeEldestEntry` вызывается при добавлении новой записи. Если размер превышает лимит, удаляется запись в начале порядка.

```java
public final class LRUCache<K, V> {
    private final Map<K, V> entries;

    public LRUCache(int maxSize) {
        if (maxSize < 1) {
            throw new IllegalArgumentException("maxSize must be positive");
        }
        entries = new LinkedHashMap<K, V>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > maxSize;
            }
        };
    }

    public V get(K key) {
        return entries.get(key);
    }

    public void put(K key, V value) {
        entries.put(key, value);
    }
}
```

После первой вставки порядок `[a]`, после второй `[a, b]`. Чтение a даёт `[b, a]`. Последняя вставка вытесняет b и оставляет `[a, c]`. Начальная ёмкость 16 влияет на ёмкость таблицы. Предел числа записей задаёт условие в `removeEldestEntry`.

Открытое наследование от `LinkedHashMap` с Java 21 отдаёт клиенту `putFirst` и `putLast`. В OpenJDK 26 после двух вставок a, b вызов `putFirst("c", 3)` помещает c в голову, и проверка лимита вытесняет саму c. Композиция ограничивает операции кэша методами `get` и `put`. Для конкуренции, обхода и TTL см. [Q43](#q43--какие-ограничения-у-lru-кэша-на-linkedhashmap-при-конкурентном-доступе). [LinkedHashMap API](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/LinkedHashMap.html).

## Q20. Что такое `WeakHashMap`?

`WeakHashMap` хранит обычные ключи через слабые ссылки. Когда ключ становится слабо достижимым, GC может очистить ссылку, и карта затем уберёт запись. Одного исчезновения сильных ссылок недостаточно, если ключ всё ещё достижим через мягкую ссылку. Значения при этом удерживаются сильно; ключ `null` тоже поддерживается и не зависит от слабой ссылки.

```java
WeakHashMap<Object, String> metadata = new WeakHashMap<>();
Object key = new Object();
metadata.put(key, "some metadata");
System.out.println(metadata.get(key)); // some metadata

key = null; // Больше не держим ключ в этой переменной
System.gc(); // Подсказка GC, а не команда удалить запись
// При последующем обращении metadata может оказаться пустой
```

**Применение:** метаданные, жизненный цикл которых должен следовать за объектом-ключом. Момент очистки зависит от GC, поэтому на `System.gc()` и немедленное уменьшение `size()` рассчитывать нельзя. [Уровни достижимости в Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/ref/package-summary.html#reachability). Карта не потокобезопасна. Ловушки сильных значений и отличие от обычного кэша — в [Q46](#q46-когда-weakhashmap-не-удалит-запись-и-почему-это-не-обычный-кэш). Подробнее о типах ссылок — в [вопросах по управлению памятью](../../performance/memory-management-interview.md). [WeakHashMap API](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/WeakHashMap.html).

## Q21. Что такое `IdentityHashMap`?

`IdentityHashMap` сравнивает ключи по **ссылочному равенству** (`==`) вместо `equals()`, и использует `System.identityHashCode()` вместо `hashCode()`.

```java
IdentityHashMap<String, Integer> map = new IdentityHashMap<>();
String key1 = new String("key");
String key2 = new String("key");

map.put(key1, 1);
map.put(key2, 2);
map.size(); // 2! В HashMap было бы 1

map.put(key1, 3);
map.size(); // 2 — key1 найден по ==
```

Внутри использует **линейное пробирование** (`linear probing`) вместо цепочек. Используется в сериализации, глубоком копировании, отслеживании топологии объектов — когда важна идентичность экземпляра, а не логическое равенство.

## Q22. В чём разница между `Collections.synchronizedMap` и `ConcurrentHashMap`?

`Collections.synchronizedMap` защищает операции через обёртку одним монитором. В OpenJDK 26 этот монитор охватывает одиночные вызовы `putIfAbsent`, `compute`, `computeIfAbsent` и `merge`. `ConcurrentHashMap` использует внутреннюю координацию обновлений и обычно выполняет `get` без захвата монитора.

| Характеристика | `synchronizedMap(new HashMap<>())` | `ConcurrentHashMap` |
|---|---|---|
| Координация | Общий монитор обёртки | Зависит от операции и состояния бакета |
| `null` | По контракту исходной карты | Ключи и значения запрещены |
| Обход | Контракт исходной карты. Для обхода нужен монитор обёртки | Weakly consistent, общий снимок не гарантирован |
| Составные обновления | Одиночный `merge` атомарен. Цепочка вызовов требует общего блока | Одиночный `merge` атомарен для ключа. Цепочка обычно требует отдельной координации |

```java
// OpenJDK 26. Обе карты пусты, других записей в них нет.
Map<String, Integer> sync = Collections.synchronizedMap(new HashMap<>());
Map<String, Integer> concurrent = new ConcurrentHashMap<>();
Runnable hitSync = () -> sync.merge("hits", 1, Integer::sum);
Runnable hitConcurrent = () -> concurrent.merge("hits", 1, Integer::sum);

// Каждый поток вызывает свою задачу один раз.
// Два вызова каждой задачи используют один экземпляр соответствующей карты.
Thread[] workers = {
    new Thread(hitSync), new Thread(hitSync),
    new Thread(hitConcurrent), new Thread(hitConcurrent)
};
for (Thread worker : workers) {
    worker.start();
}
for (Thread worker : workers) {
    worker.join();
}

System.out.println(sync.get("hits"));
System.out.println(concurrent.get("hits"));
```

После завершения всех четырёх потоков программа печатает 2 для каждой карты. На каждой карте первый вызов вставляет `hits = 1`, второй прибавляет 1. Обёртка удерживает общий монитор на протяжении всего `merge`. У конкурентной карты атомарно выполняется отдельный вызов `merge` для ключа `hits`. В варианте из отдельных `getOrDefault` и `put` два потока могут оба прочитать 0 и затем оба записать 1. Для обхода `sync.entrySet()` удерживайте монитор `sync` на протяжении всего чтения. Все вызовы должны идти через обёртку.

Обёртка подходит, если важны порядок, семантика `null` исходной карты или возможность скоординировать составную операцию одним монитором. При частых независимых обновлениях `ConcurrentHashMap` позволяет уменьшить конкуренцию за общий монитор.

## Q23. Какие методы `Java 8+` добавлены в `Map`?

`Java 8` добавила в `Map` набор default-методов, которые заменяют громоздкий шаблон «проверь наличие ключа → достань → измени → положи обратно» одним вызовом. Default-реализации `Map` сами по себе не дают гарантию атомарности. Например, `ConcurrentHashMap.merge` выполняет обновление одного ключа атомарно.

```java
Map<String, Integer> map = new HashMap<>();
map.put("a", 1);

int val = map.getOrDefault("b", 0);

map.putIfAbsent("a", 99);

map.computeIfAbsent("b", k -> k.length());

map.computeIfPresent("a", (k, v) -> v + 10);

map.compute("a", (k, v) -> v == null ? 1 : v + 1);

map.merge("a", 5, Integer::sum);

map.replaceAll((k, v) -> v * 2);

map.forEach((k, v) -> System.out.println(k + "=" + v));
```

Эти методы особенно полезны для подсчёта частот и группировок. Подробнее о `Stream API` и `Collectors` — в [вопросах по Stream API](java-stream-interview.md).

В этом примере `getOrDefault` возвращает 0 для отсутствующего ключа, `putIfAbsent` сохраняет исходное значение `a`, а `computeIfAbsent` добавляет `b = 1`. Для `a` последовательность после `computeIfPresent`, `compute` и `merge` равна 11 → 12 → 17. После `replaceAll` получаются `a = 34` и `b = 2`. Порядок обхода `HashMap` не гарантирован. Если отдельный ключ отображён в `null`, то `getOrDefault` возвращает сохранённый `null`, а `computeIfAbsent` пробует вычислить новое значение.

## Q24. Что такое `Queue` и какие реализации?

```java
// Запустите run(new ArrayDeque<>()) и run(new PriorityQueue<>()) отдельно.
// Что напечатает каждый запуск и на каком вызове закончится?
static void run(Queue<Integer> queue) {
    queue.offer(30);
    queue.offer(10);
    System.out.println(queue.poll());
    System.out.println(queue.poll());
    System.out.println(queue.poll());
    System.out.println(queue.remove());
}
```

Каждый вызов `run` получает отдельную пустую очередь. `ArrayDeque` при вставке через `offer` и извлечении через `poll` работает как FIFO и выдаёт 30, затем 10. `PriorityQueue` с естественным порядком сначала выдаёт 10, затем 30. В обеих пустых очередях следующий `poll` даёт `null`, а `remove()` выбрасывает `NoSuchElementException`.

| Операция | Сигнал через исключение | Сигнал через результат |
|---|---|---|
| Вставка при ограничении ёмкости | `add(e)`: `IllegalStateException` | `offer(e)`: `false` |
| Извлечение из пустой очереди | `remove()`: `NoSuchElementException` | `poll()`: `null` |
| Просмотр головы пустой очереди | `element()`: `NoSuchElementException` | `peek()`: `null` |

У `Queue` порядок определяется реализацией. `LinkedList` тоже реализует `Queue` и `Deque`. У `PriorityQueue` на двоичной куче можно задать `Comparator.reverseOrder()`. Вызов `run(new PriorityQueue<>(Comparator.reverseOrder()))` сначала извлечёт 30. `offer` и `poll` в этой реализации имеют логарифмическую стоимость операций кучи, при росте массива вставка может выполнить копирование.

## Q25. Что такое `Deque` и когда использовать?

`Deque` (`double-ended queue`) позволяет добавлять и удалять элементы с обоих концов. `ArrayDeque` — рекомендуемая реализация для стека и очереди (быстрее устаревшего `Stack` и `LinkedList`):

```java
Deque<String> work = new ArrayDeque<>();
work.offerLast("A");
work.push("B");
work.offerLast("C");
String first = work.pollFirst();
String second = work.pollLast();
String remaining = work.peek();
System.out.println(List.of(first, second, remaining));
```

`push` добавляет в начало, поэтому результат `[B, C, A]`. Для стека используются `push/pop`. Для FIFO подходят `offerLast/pollFirst`. Циклический массив `ArrayDeque` даёт амортизированное O(1) на вставку по концам и O(1) на обычное извлечение с концов. Поиск `contains` и удаление по значению требуют линейного просмотра. Для совместного доступа требуется подходящая синхронизация или конкурентная реализация.

## Q26. (!) Что такое `BlockingQueue` и паттерн `producer-consumer`?

`BlockingQueue` — интерфейс очереди с **блокирующими** операциями для координации потоков. `put()` блокирует при полной очереди, `take()` — при пустой.

```java
BlockingQueue<Task> queue = new ArrayBlockingQueue<>(100);

Runnable producer = () -> {
    try {
        while (!Thread.currentThread().isInterrupted()) {
            queue.put(generateTask());
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
};

Runnable consumer = () -> {
    try {
        while (!Thread.currentThread().isInterrupted()) {
            process(queue.take());
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
};
```

| Реализация | Ёмкость | Особенности |
|-----------|---------|-------------|
| `ArrayBlockingQueue` | Фиксированная | Циклический массив, `fair`/`unfair` блокировка |
| `LinkedBlockingQueue` | Настраиваемая (по умолчанию `Integer.MAX_VALUE`) | Два отдельных lock'а для `put`/`take` |
| `SynchronousQueue` | **0** | Каждый `put` ждёт `take` |
| `PriorityBlockingQueue` | Безграничная | Приоритетная очередь |

`ThreadPoolExecutor` использует `BlockingQueue` для очереди задач — подробнее в [вопросах по Java Concurrency](java-concurrency-interview.md).

При заполнении очереди `put()` ждёт свободного места. При пустой очереди `take()` ждёт элемент. Если ожидание прервано, задача восстанавливает флаг прерывания и завершается. Действия производителя до помещения задачи в очередь happen-before действиям потребителя после доступа к этой задаче или её извлечения. Для корректного завершения с обработкой остатка нужен отдельный протокол: завершить приём новых задач, затем дать потребителям обработать принятые задачи. Прерывание из примера может оставить очередь непустой.

## Q27. В чём разница между `ArrayDeque` и `LinkedList`?

Обе коллекции реализуют `Deque`. `ArrayDeque` хранит ссылки в циклическом массиве и добавляет по концам за амортизированное O(1). `LinkedList` добавляет по концам за O(1) и выделяет отдельный узел со ссылками на элемент и соседей. Массив обычно выигрывает по локальности. Выбор зависит от операций и профиля нагрузки.

| Характеристика | `ArrayDeque` | `LinkedList` |
|---------------|-------------|-------------|
| Внутренняя структура | Циклический массив | Двусвязный список |
| Дополнительная память | Массив ссылок и резерв ёмкости | Узел со ссылками на элемент и соседей |
| CPU-кэш | Отличная локальность | Плохая (узлы разбросаны) |
| `null` элементы | Запрещены | Допускаются |
| Реализует `List` | Нет | Да |
| Поиск значения или удаление по значению | O(n) | O(n) |

```java
// Предпочтительно — ArrayDeque
Deque<String> stack = new ArrayDeque<>();

// Реализация Deque, которая также поддерживает List
Deque<String> deque = new LinkedList<>();
```

Для типовой очереди `ArrayDeque` даёт хороший исходный выбор. `LinkedList` допускает `null`, но при использовании `poll` он совпадает с сигналом пустой очереди. Число байтов зависит от JVM, выравнивания, сжатия ссылок, заполнения и учёта самих элементов.

## Q28. Что такое `EnumSet` и `EnumMap`?

Специализированные коллекции для `enum`, оптимизированные по памяти и производительности:

- **`EnumSet`** хранит множество enum-констант как **битовую маску**. Для enum с ≤64 константами используется один `long` (`RegularEnumSet`), для больших используется массив `long[]` (`JumboEnumSet`). Проверка, добавление и удаление одной константы используют один бит. Групповые операции с `JumboEnumSet` могут проходить несколько машинных слов.

- **`EnumMap`** хранит значения enum-ключей в **массиве**. Индекс = `ordinal()` значения enum. Доступ по допустимому ключу использует индекс за O(1). `containsValue` просматривает массив. Итерация идёт в порядке объявления констант.

```java
enum Permission { READ, WRITE, EXECUTE, DELETE }

// EnumSet — компактнее и быстрее HashSet
EnumSet<Permission> readOnly = EnumSet.of(Permission.READ);
EnumSet<Permission> all = EnumSet.allOf(Permission.class);
EnumSet<Permission> rwx = EnumSet.range(Permission.READ, Permission.EXECUTE);

// EnumMap — компактнее и быстрее HashMap
EnumMap<Permission, String> descriptions = new EnumMap<>(Permission.class);
descriptions.put(Permission.READ, "Чтение файлов");
descriptions.put(Permission.WRITE, "Запись файлов");
```

Один `long` в `RegularEnumSet` означает восемь байтов полезного поля. Размер всего объекта зависит от заголовка, других полей, выравнивания и JVM. У `EnumMap` размер массива зависит от числа констант данного типа даже при малом числе записей.

## Q29. (!) В чем разница между `fail-fast` и `fail-safe` итераторами?

Fail-fast итератор обнаруживает неподдерживаемую структурную модификацию на основе best effort. Использовать `ConcurrentModificationException` как гарантию корректности нельзя.

| Пример | Что видит итератор | Правило изменения |
|---|---|---|
| `ArrayList`, `HashMap`, `TreeMap` | Обычный обход с проверкой структурных изменений | Поддерживаемый `Iterator.remove()` обновляет состояние итератора |
| `CopyOnWriteArrayList` | Снимок массива на момент создания итератора | Изменения списка не попадают в этот снимок. `Iterator.remove()` запрещён |
| `ConcurrentHashMap` | Weakly consistent обход, который может видеть часть последующих изменений | Обход допустим при параллельных обновлениях и не выбрасывает `ConcurrentModificationException` |

```java
List<String> first = new ArrayList<>(List.of("a", "b", "c"));
List<String> second = new CopyOnWriteArrayList<>(first);
Iterator<String> left = first.iterator();
Iterator<String> right = second.iterator();
first.remove("a");
second.remove("a");
String a = left.next();
```

В OpenJDK 26 вызов `left.next()` выбрасывает `ConcurrentModificationException`. Отдельный вызов `right.next()` вернул бы `"a"` из снимка. Weakly consistent обход `ConcurrentHashMap` не фиксирует состояние всей карты на момент создания итератора. Термин fail-safe часто используют неформально для обоих контрактов.

## Q30. Как итерировать и удалять элементы?

Три безопасных способа удаления элементов при итерации:

```java
List<String> list = new ArrayList<>(List.of("a", "b", "c", "d"));
Iterator<String> it = list.iterator();
while (it.hasNext()) {
    if (it.next().startsWith("b")) {
        it.remove();
    }
}

list.removeIf(s -> s.startsWith("c"));
List<String> filtered = list.stream()
    .filter(s -> !s.startsWith("a"))
    .collect(Collectors.toList());
System.out.println(list);
System.out.println(filtered);
```

Первый обход удаляет b через текущий итератор. `removeIf` удаляет c, оставляя исходный список `[a, d]`. Стрим строит отдельный список `[d]`. Для `Map` аналогичные операции доступны при поддержке удаления через `entrySet().iterator()` или `Map.entrySet().removeIf()`.

## Q31. Что такое `Spliterator`?

`Spliterator` (`splittable iterator`) — итератор для разбиения данных на части, используется внутри `Stream API` для параллельной обработки. Ключевой метод `trySplit()` отделяет часть оставшихся элементов в новый `Spliterator` или возвращает `null`, если разделить обход не удалось. Выполнение в отдельных потоках организует вызывающий код.

```java
// OpenJDK 26. Рассмотрите флаги и размеры после trySplit().
List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8);
Spliterator<Integer> full = numbers.spliterator();
Spliterator<Integer> half = full.trySplit();

full.characteristics();
full.estimateSize();
```

**Характеристики** (`characteristics`): `SIZED`, `ORDERED`, `SORTED`, `DISTINCT`, `NONNULL`, `IMMUTABLE`, `CONCURRENT`, `SUBSIZED`. Они влияют на оптимизации в `Stream API` — подробнее в [вопросах по Stream API](java-stream-interview.md).

В OpenJDK 26 сплитератор из примера сообщает `ORDERED | SIZED | SUBSIZED`. Признак `IMMUTABLE` у него отсутствует, хотя сам список из `List.of` структурно неизменяемый. Проверяйте флаги конкретного сплитератора.

## Q32. Что такое `ConcurrentModificationException`?

Fail-fast итераторы могут выбросить `ConcurrentModificationException`, если заметят структурное изменение коллекции в обход поддерживаемых операций итератора. Например, `ArrayList.Itr` сравнивает `expectedModCount` с `modCount` в `next()`. Это проверка best effort: она применима и в одном потоке.

```java
// OpenJDK 26. Что напечатает цикл и где итератор проверяет модификацию?
List<String> list = new ArrayList<>(List.of("a", "b", "c"));
for (String s : list) {
    System.out.println(s);
    if (s.equals("b")) {
        list.remove(s);
    }
}
```

В OpenJDK 26 после чтения и удаления `"b"` курсор и новый размер списка равны 2. Метод `hasNext()` возвращает `false`. Цикл пропускает `"c"` и завершается без исключения. Если заменить условие на `s.equals("a")` и запустить цикл на новом таком же списке, он напечатает только a. После удаления курсор 1 отличается от размера 2, поэтому цикл вызовет `next()`, который обнаружит расхождение счётчиков и выбросит исключение. Для удаления используйте поддерживаемый `Iterator.remove()` или отдельный вызов `list.removeIf(...)`. При конкурентной работе выбирайте структуру с подходящим контрактом обхода (Q29). [Исходный код ArrayList в OpenJDK 26](https://github.com/openjdk/jdk/blob/jdk-26%2B35/src/java.base/share/classes/java/util/ArrayList.java).

## Q33. (!) Как использовать `Comparable` и `Comparator`?

`Comparable` задаёт один **естественный порядок** для класса. `Comparator` позволяет задать альтернативный порядок независимо от класса. Оба механизма могут сравнивать по нескольким полям.

| Характеристика | `Comparable<T>` | `Comparator<T>` |
|---------------|----------------|-----------------|
| Метод | `compareTo(T o)` | `compare(T o1, T o2)` |
| Реализация | В самом классе | Отдельный объект / лямбда |
| Количество порядков | Один естественный порядок, возможны несколько полей | Несколько независимых стратегий |
| Модификация класса | Нужна | Не нужна |

```java
record Employee(String name, int salary) implements Comparable<Employee> {
    @Override
    public int compareTo(Employee other) {
        return Integer.compare(salary, other.salary);
    }
}

var alice = new Employee("Alice", 100);
var bob = new Employee("Bob", 100);
var employees = new ArrayList<>(List.of(bob, alice));
Collections.sort(employees);
var sortedSet = new TreeSet<>(employees);

employees.sort(Comparator.comparing(Employee::name));
employees.sort(Comparator.comparingInt(Employee::salary)
    .reversed().thenComparing(Employee::name));
employees.sort(Comparator.nullsLast(Comparator.comparing(Employee::name)));
```

Для Alice и Bob результат `compareTo` равен нулю. Стабильная сортировка списка сохраняет обоих сотрудников, при равной зарплате Bob остаётся первым. `TreeSet` хранит один элемент, потому что определяет эквивалентность через сравнение. Чтобы дерево соблюдало обычный контракт `Set` или `Map`, согласуйте порядок с `equals`. Для этого record к сравнению зарплаты можно добавить имя.

## Q34. Какие алгоритмы сортировки используются в `Java`?

```java
// OpenJDK 26. Что гарантирует API для равных по компаратору объектов?
// Какой путь реализации используется для данного короткого int[]?
record Job(String name, int priority) {}
int[] numbers = {5, 3, 1, 4, 2};
Job[] jobs = {new Job("A", 2), new Job("B", 1), new Job("C", 2)};
Arrays.sort(numbers);
Arrays.sort(jobs, Comparator.comparingInt(Job::priority));
```

`Arrays.sort` для объектов гарантирует стабильность, поэтому порядок заданий после сортировки B, A, C. `List.sort` и `Collections.sort` также гарантируют стабильность. TimSort относится к реализации объектной сортировки OpenJDK. Он адаптивен к уже упорядоченным сериям. `Collections.sort` делегирует в `List.sort`, поэтому собственная реализация списка может выбрать другой стабильный алгоритм.

Для `int[]` в OpenJDK 26 точка входа ведёт в `DualPivotQuicksort`. Короткий исходный диапазон из пяти элементов идёт через сортировку вставками. Для больших диапазонов алгоритм включает несколько путей, а ограничение глубины может переключить обработку на heapsort. Оценку O(n²) для обычного quicksort нельзя переносить на эту реализацию целиком.

`Arrays.parallelSort` может делить большие диапазоны между задачами ForkJoin. Реальный выбор зависит от типа, размера и доступного параллелизма. Стабильность объектной перегрузки сохраняется.

## Q35. Что такое `Collections.unmodifiableList`?

`Collections.unmodifiableList(list)` создаёт **обёртку** (не копию!) над существующим списком. Методы изменения бросают `UnsupportedOperationException`, но изменения через **исходный** список будут видны:

```java
List<String> original = new ArrayList<>(List.of("a", "b"));
List<String> readOnly = Collections.unmodifiableList(original);
original.add("c");
System.out.println(readOnly);
```

Будет выведено `[a, b, c]`. Отдельный вызов `readOnly.add("d")` выбросит `UnsupportedOperationException`.

Для структурно неизменяемой копии используйте `List.copyOf()` (Java 10+) или `Collections.unmodifiableList(new ArrayList<>(original))`.

## Q36. (!) Что такое Immutable коллекции в `Java 9+`?

Методы `List.of()`, `Set.of()`, `Map.of()` с Java 9 и фабрики `copyOf()` с Java 10 дают структурно неизменяемые коллекции. `copyOf()` фиксирует состав независимо от последующих изменений исходной коллекции. `Collections.unmodifiableList()` оставляет живое представление исходного списка. Ни один из этих API не копирует изменяемые элементы рекурсивно.

```java
// Java 9 — фабричные методы
List<String> list = List.of("a", "b", "c");
Set<String> set = Set.of("x", "y", "z");
Map<String, Integer> map = Map.of("a", 1, "b", 2);
Map<String, Integer> bigMap = Map.ofEntries(
    Map.entry("a", 1),
    Map.entry("b", 2),
    Map.entry("c", 3)
);

var mutableList = new ArrayList<>(list);
var mutableSet = new HashSet<>(set);
List<String> copy = List.copyOf(mutableList);
Set<String> setCopy = Set.copyOf(mutableSet);

Runnable add = () -> list.add("d");
Runnable replace = () -> list.set(0, "x");

StringBuilder text = new StringBuilder("a");
List<StringBuilder> builders = List.of(text);
text.append("b");
System.out.println(builders.get(0));
```

Запустите `add` и `replace` независимо. Обе операции выбрасывают `UnsupportedOperationException`. Пример с `StringBuilder` печатает `ab`. При передаче списка между потоками состояние изменяемого элемента требует собственной координации.

**Ключевые ограничения:**
- `null` элементы **запрещены** — `NullPointerException`
- `Set.of()` и `Map.of()` не допускают дубликатов — `IllegalArgumentException`
- Порядок итерации `Set.of()` **не определён** и может меняться между запусками JVM

Более детально о `Java 8+` возможностях — в [вопросах по Java 8+](java-8-interview.md).

## Q37. Какие утилитные методы предоставляет класс `Collections`?

Класс `Collections` (не путать с интерфейсом `Collection`) — это набор статических утилит, которые делятся на три группы: **алгоритмы** (сортировка, поиск, перемешивание), **обёртки** (синхронизированные, неизменяемые, типобезопасные views поверх существующей коллекции) и **фабрики** (пустые/одноэлементные коллекции).

```java
List<Integer> list = new ArrayList<>(List.of(3, 1, 4, 1, 5));

Collections.sort(list);
Collections.sort(list, Comparator.reverseOrder());

int index = Collections.binarySearch(list, 4, Comparator.reverseOrder());

Collections.reverse(list);
Collections.shuffle(list);
Collections.swap(list, 0, 1);
Collections.rotate(list, 2);
Collections.fill(list, 0);

int min = Collections.min(list);
int max = Collections.max(list);
int freq = Collections.frequency(list, 1);

List<Integer> synced = Collections.synchronizedList(list);
List<Integer> unmod = Collections.unmodifiableList(list);
List<Integer> checked = Collections.checkedList(list, Integer.class);

List<String> empty = Collections.emptyList();
Set<String> single = Collections.singleton("only");
List<String> nCopies = Collections.nCopies(10, "default");
```

Поиск использует тот же порядок, в котором отсортирован список. Для поиска по естественному порядку предварительно отсортируйте список по естественному порядку. При нарушении порядка результат не определён. Если ключ не найден, результат равен `-(insertionPoint) - 1`, где `insertionPoint` определяется тем же компаратором.

## Q38. Почему нельзя использовать мутабельные объекты как ключи `HashMap`?

Изменение поля, участвующего в равенстве или хешировании ключа, нарушает предпосылку корректного поиска. Ниже пример для OpenJDK 26.

```java
List<String> key = new ArrayList<>(List.of("a", "b"));
Map<List<String>, String> map = new HashMap<>();
map.put(key, "value");
System.out.println(map.get(key));
key.add("c");
System.out.println(map.get(key));
System.out.println(map.size());
```

Пример печатает `value`, `null` и `1`. Узел остался в карте со старым хешем. Даже при совпадении индекса бакета разные полные смешанные хеши помешают сравнению ключей. Переносимость такого результата за пределы указанной реализации не гарантируется.

**Правило:** ключи `HashMap`/`HashSet` должны быть **immutable** или, как минимум, поля, участвующие в `hashCode()`/`equals()`, не должны изменяться после вставки. Идеальные ключи: `String`, `Integer` и `enum`. У record с изменяемым списком-компонентом хеш может меняться. Для списка строк можно зафиксировать состав через `List.copyOf` в конструкторе record. См. также [вопросы по Java Core](java-core-interview.md).

## Q39. Как выбрать правильную коллекцию для конкретной задачи?

```mermaid
graph TD
    S["Три независимых компонента"] --> A["A: поиск по ключу, диапазоны, параллельные записи"]
    S --> B["B: ограниченный стек работ, ожидание на полном и пустом"]
    S --> C["C: история с повторами, добавление в конец и полный обход"]
```

Подберите коллекцию для каждого компонента. Для A важны сразу сортировка и конкурентные обновления. `ConcurrentSkipListMap` совмещает конкурентную карту и навигацию по ключам. Для B можно взять ограниченную `LinkedBlockingDeque` и делать `putFirst/takeFirst` для LIFO. При обычном FIFO достаточно подходящей `BlockingQueue`. Для C подходит `ArrayList`. Отсутствие произвольного доступа само по себе не создаёт потребности в `LinkedList`.

Для однопоточной сортировки ключей подходит `TreeMap`, для совместных записей без требования порядка обычно подойдёт `ConcurrentHashMap`. Для обхода в порядке вставки используйте `LinkedHashMap`; когда порядок не нужен, подходит `HashMap`. Для множеств выбирайте между `TreeSet` (порядок сравнения), `LinkedHashSet` (порядок вставки) и `HashSet` (порядок не задан). Для однопоточного стека или FIFO подойдёт `ArrayDeque`.

## Q40. Какие коллекции из сторонних библиотек стоит знать?

```text
Выберите три структуры Guava для трёх задач.
1. Один жанр связывается со многими книгами.
2. Уникальные логины взаимно однозначно связаны с уникальными ID, нужен поиск в обе стороны.
3. Ячейка тарифной сетки определяется парой «регион, услуга».
```

Стандартная библиотека не покрывает все потребности. Популярные расширения:

**Guava (Google):**
- `ImmutableList`, `ImmutableSet`, `ImmutableMap` — настоящие immutable коллекции (до Java 9)
- `Multimap` — Map с несколькими значениями на ключ
- `BiMap` поддерживает поиск в обе стороны благодаря уникальности как ключей, так и значений
- `Table<R, C, V>` — двумерная Map (строка, столбец → значение)
- `RangeSet`, `RangeMap` — работа с диапазонами

**Eclipse Collections:**
- Примитивные коллекции (`IntList`, `LongSet`) — без autoboxing
- `Bag` — коллекция с подсчётом элементов
- `MutableList`, `ImmutableList` с богатым fluent API

**Apache Commons Collections:**
- `MultiValuedMap` — аналог `Multimap`
- `BidiMap` — двунаправленная Map

```java
// Guava Multimap — несколько значений на ключ
Multimap<String, String> multimap = ArrayListMultimap.create();
multimap.put("fruits", "apple");
multimap.put("fruits", "banana");
Collection<String> fruits = multimap.get("fruits"); // [apple, banana]

// Eclipse Collections — примитивные коллекции (без boxing)
IntList ints = IntLists.mutable.of(1, 2, 3);
long sum = ints.sum(); // Без autoboxing
```

Для задач из вводной подходят соответственно `Multimap`, `BiMap` и `Table`. Примитивный `IntList` в примере Eclipse Collections полезен, когда хранят последовательность `int` без упаковки каждого элемента.

> На собеседовании достаточно **знать о существовании** этих библиотек и уметь объяснить, когда стандартных коллекций недостаточно.

## Q41. (!) Что такое `SequencedCollection`, `SequencedSet`, `SequencedMap` (Java 21)?

`Java 21` ввёл три новых интерфейса в иерархию `Collections Framework` (см. [Java 17-21](java-17-21-interview.md)):

```
java.util.SequencedCollection  → List, Deque, LinkedHashSet
java.util.SequencedSet         → SortedSet, LinkedHashSet
java.util.SequencedMap         → SortedMap, LinkedHashMap
```

**Проблема до Java 21:** не было единого API для доступа к первому/последнему элементу:
```java
// Разные способы для разных коллекций — до Java 21
list.get(0);
list.get(list.size() - 1);
deque.peekFirst();
sortedSet.first();
linkedHashSet.iterator().next();
```

**Единый API после Java 21:**
```java
// SequencedCollection — единый интерфейс
List<String> list = new ArrayList<>(List.of("a", "b", "c"));
LinkedHashSet<String> set = new LinkedHashSet<>(List.of("x", "y", "z"));
LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
map.put("one", 1); map.put("two", 2);

// Первый/последний элемент (унифицировано)
list.getFirst();   // "a"
list.getLast();    // "c"
set.getFirst();    // "x"
set.getLast();     // "z"

// Добавление к началу/концу
list.addFirst("z");
list.addLast("d");

// Удаление
list.removeFirst();
list.removeLast();

// Обратный порядок — возвращает view, не копию!
SequencedCollection<String> reversed = list.reversed();

// SequencedMap — дополнительные методы
Map.Entry<String, Integer> first = map.firstEntry();
Map.Entry<String, Integer> last = map.lastEntry();
Map.Entry<String, Integer> poll = map.pollFirstEntry(); // удаляет и возвращает
SequencedMap<String, Integer> rev = map.reversed();
```

**Ключевые особенности:**
- `reversed()` возвращает обратное представление. Поддерживаемая запись через него проходит в исходную коллекцию или карту. Видимость прямых изменений исходника в представлении зависит от реализации
- `getFirst()`/`getLast()` бросают `NoSuchElementException` для пустых коллекций
- `SequencedSet.reversed()` тоже возвращает `SequencedSet`
- `LinkedHashSet` открывает операции с концами порядка напрямую

```java
var ordered = new LinkedHashMap<String, Integer>();
ordered.put("a", 1);
ordered.put("b", 2);
var reverseView = ordered.reversed();
ordered.putLast("c", 3);
System.out.println(reverseView.sequencedKeySet()); // [c, b, a]
reverseView.putFirst("d", 4);
System.out.println(ordered.sequencedKeySet()); // [a, b, c, d]
```

Эта двусторонняя трасса относится к `LinkedHashMap`. `TreeMap.putFirst` и `putLast` выбрасывают `UnsupportedOperationException`, потому что позицию задаёт сравнение ключей.

## Q42. (!) Как устроен `ConcurrentHashMap` изнутри и почему он быстрее `Hashtable`?

`ConcurrentHashMap` (Java 8+) может обновлять разные бакеты независимо, тогда как операции `Hashtable` синхронизируются на общей карте. Выигрыш зависит от нагрузки.

**Внутренняя структура (Java 8+):**
- Массив нод (`Node<K,V>[]`) — аналогично `HashMap`
- В пустом бакете вставка может использовать CAS. Для ряда обновлений занятого бакета реализация синхронизируется на его головном узле
- Операции чтения, например `get`, обычно выполняются без захвата монитора
- Длинная цепочка узлов может перейти в `TreeBin`. Решение зависит от пути обновления и ёмкости таблицы

```java
ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
AtomicInteger loads = new AtomicInteger();

int first = map.computeIfAbsent("key", k -> loads.incrementAndGet());
int cached = map.computeIfAbsent("key", k -> loads.incrementAndGet());
map.merge("counter", 1, Integer::sum);
map.compute("key", (k, v) -> v == null ? 1 : v + 1);

map.forEach(Long.MAX_VALUE, (k, v) -> System.out.println(k + "=" + v));
long sum = map.reduceValuesToLong(Long.MAX_VALUE, Integer::longValue, 0L, Long::sum);
```

В примере `first`, `cached` и `loads.get()` равны 1. После обновлений `key=2`, `counter=1`, итоговая сумма 3. `Long.MAX_VALUE` задаёт последовательную bulk-обработку. Порог 1 разрешил бы разбиение на параллельные задачи, фактическая степень параллелизма зависит от выполнения. При конкурентных обновлениях bulk-операции не дают снимок всей карты.

В OpenJDK 7u сегменты координировали обновления. Чтение `get` и там опиралось на опубликованные ссылки без захвата замка сегмента.

**Ключевые отличия от конкурентов:**

| Характеристика | `Hashtable` | `synchronizedMap` | `ConcurrentHashMap` |
|---|---|---|---|
| Блокировка | Монитор карты | Монитор обёртки | Зависит от операции и бакета |
| Чтение | Синхронизировано | Синхронизировано | `get` обычно без блокировки |
| `null` ключи/значения | Нет | По контракту исходной карты | **Нет** |
| `size()` точность | Точно на момент вызова | Точно на момент вызова через обёртку | При обновлениях отражает переходное состояние |
| Итератор | Fail-fast для представлений | По контракту исходной карты | **Weakly consistent** |

**Почему нет `null`:** при `get()` невозможно различить "ключ отсутствует" и "значение равно `null`" в конкурентном контексте без дополнительной синхронизации.

Обёртка `synchronizedMap(new HashMap<>())` допускает `null` по правилам исходной карты. При обходе через её представления нужно синхронизироваться на обёртке. Если повторить примитивную редукцию с теми же аргументами на пустой карте, она вернёт переданное начальное значение 0. Обобщённый `reduceValues` на пустой карте вернул бы `null`, и распаковка результата в `long` вызвала бы `NullPointerException`.

## Q43. (!) Какие ограничения у LRU-кэша на `LinkedHashMap` при конкурентном доступе?

Рецепт создания кэша — в [Q19](#q19-как-реализовать-lru-кэш-на-linkedhashmap). Его важно ограничить условиями использования: `LinkedHashMap` не синхронизирована, а в режиме access-order даже `get()` может изменить порядок записей. Поэтому одновременные чтения такого кэша нельзя считать безопасными только потому, что они не меняют значения.

`Collections.synchronizedMap` синхронизирует отдельные вызовы через возвращённую обёртку. При обходе её представлений (`keySet()`, `entrySet()`, `values()`) нужно удерживать монитор этой обёртки на протяжении **всего** цикла. Иначе другой поток может вызвать `get()`, изменить порядок и нарушить итерацию. Fail-fast `ConcurrentModificationException` — диагностический сигнал, а не гарантия обнаружения гонки.

```java
Map<String, String> cache = Collections.synchronizedMap(
    new LinkedHashMap<String, String>(16, 0.75f, true) {
        @Override
        protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
            return size() > 100;
        }
    });

List<Map.Entry<String, String>> snapshot = new ArrayList<>();
synchronized (cache) {
    for (Map.Entry<String, String> entry : cache.entrySet()) {
        snapshot.add(new AbstractMap.SimpleImmutableEntry<>(entry));
    }
}
snapshot.forEach(entry -> process(entry));
```

Обработчик запускается после снимка. Если вызвать его прямо в цикле под монитором, он может в том же потоке вызвать `cache.get`. Реентерабельный монитор это разрешит, а перестановка узла может инвалидировать текущий итератор. `SimpleImmutableEntry` копирует пару ключа и значения с поддержкой `null`. Содержимое изменяемых ключей и значений такая копия не фиксирует. Обёртку держите внутри реализации кэша и выдавайте клиенту узкий API как в Q19. Кроме того, `removeEldestEntry()` вызывается после вставки новой записи, поэтому сам по себе не даёт TTL или вытеснения по времени без записи. Для кэша с конкурентным доступом, истечением по времени и статистикой можно выбрать [Caffeine](https://github.com/ben-manes/caffeine/wiki/Eviction) с подходящими политиками. [LinkedHashMap API](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/LinkedHashMap.html), [Collections.synchronizedMap API](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Collections.html#synchronizedMap(java.util.Map)).

## Q44. Что такое `NavigableMap` и как использовать методы навигации `TreeMap`?

`NavigableMap<K,V>` расширяет `SortedMap` методами навигации — поиском ближайших ключей по критерию "больше/меньше/включительно".

```java
TreeMap<Integer, String> map = new TreeMap<>();
for (int key : List.of(1, 3, 5, 7, 9)) {
    map.put(key, "task-" + key);
}
System.out.println(List.of(map.floorKey(5), map.ceilingKey(5),
    map.lowerKey(5), map.higherKey(5)));
System.out.println(map.subMap(3, true, 7, true).keySet());
```

На существующем ключе вызовы дают `[5, 5, 3, 7]`. Поддиапазон выдаёт `[3, 5, 7]`. Для отсутствующего 4 методы `floorKey` и `ceilingKey` возвращают 3 и 5. `headMap(5, false)` видит ключи 1 и 3, `tailMap(5, true)` видит 5, 7 и 9. `descendingMap` разворачивает порядок. Представления диапазонов связаны с исходной картой.

В однопоточном планировщике можно хранить несколько задач на один срок. В примере `now` фиксируется один раз. Сбой представлен исключением `RuntimeException`: задача остаётся в журнале ожидающих и повторяется при следующем тике, а успешная удаляется отдельно.

```java
record Task(String id, Runnable execute) {}

TreeMap<Instant, List<Task>> pending = new TreeMap<>();
Instant now = Instant.parse("2026-06-01T12:00:00Z");
Task first = new Task("first", () -> System.out.println("done"));
Task second = new Task("second", () -> { throw new IllegalStateException("retry"); });
pending.computeIfAbsent(now, t -> new ArrayList<>()).add(first);
pending.computeIfAbsent(now, t -> new ArrayList<>()).add(second);

var due = pending.headMap(now, true);
var buckets = due.entrySet().iterator();
while (buckets.hasNext()) {
    List<Task> group = buckets.next().getValue();
    var jobs = group.iterator();
    while (jobs.hasNext()) {
        Task task = jobs.next();
        try {
            task.execute().run();
            jobs.remove();
        } catch (RuntimeException failure) {
            System.err.println("Оставлена для повтора: " + task.id());
        }
    }
    if (group.isEmpty()) {
        buckets.remove();
    }
}
```

Обработчики в примере не меняют планировщик. В памяти остаётся только `second`. Для сохранения после падения процесса нужны долговечное состояние и отдельная политика подтверждения. Если задача успела выполнить внешний эффект перед ошибкой, для повтора нужна защита от дублирования.

## Q45. Что такое `PriorityQueue` и как реализовать кастомный порядок?

`PriorityQueue<E>` — очередь с приоритетом, реализованная на основе **двоичной min-кучи**. Элементы извлекаются в порядке, определённом `Comparable` или `Comparator`.

```text
Из массива [5, 1, 3, 2, 4, 1] нужно получить k наименьших чисел
с учётом повторов, в возрастающем порядке. Массив ненулевой, 0 <= k <= 6.
Размер рабочей кучи не должен превышать k. Проверьте случаи k = 0 и k = 3.
```

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>(List.of(5, 1, 3, 2, 4));
while (!minHeap.isEmpty()) {
    System.out.print(minHeap.poll() + " ");
}

record Task(String name, int priority, long arrival) {}
PriorityQueue<Task> taskQueue = new PriorityQueue<>(
    Comparator.comparingInt(Task::priority).reversed()
        .thenComparingLong(Task::arrival)
);
taskQueue.add(new Task("A", 10, 1));
taskQueue.add(new Task("B", 10, 2));
taskQueue.add(new Task("C", 5, 3));

static List<Integer> kSmallest(int[] nums, int k) {
    Objects.requireNonNull(nums);
    if (k < 0 || k > nums.length) {
        throw new IllegalArgumentException("k outside 0..length");
    }
    if (k == 0) {
        return List.of();
    }
    PriorityQueue<Integer> heap = new PriorityQueue<>(k, Comparator.reverseOrder());
    for (int n : nums) {
        if (heap.size() < k) {
            heap.offer(n);
        } else if (n < heap.element()) {
            heap.poll();
            heap.offer(n);
        }
    }
    List<Integer> result = new ArrayList<>(heap);
    result.sort(Comparator.naturalOrder());
    return result;
}
```

При `k = 0` возвращается пустой список, при `k = 3` результат `[1, 1, 2]`. В куче максимум k записей, сортировка результата нужна отдельно. Очередь задач выдаёт A, B, C. FIFO внутри равного приоритета обеспечивается возрастающим уникальным номером поступления `arrival` в компараторе. Сама `PriorityQueue` порядок равных элементов не гарантирует.

**Сложность операций:**
- `offer()`/`add()`: O(log n)
- `poll()`/`remove()`: O(log n)
- `peek()`: O(1)
- Итерация: **не гарантирует порядок** (только при poll)
- `contains()`/`remove(Object)`: O(n) — линейный поиск

`PriorityQueue` **не потокобезопасна**. Для конкурентного использования — `PriorityBlockingQueue`.

## Q46. Когда `WeakHashMap` не удалит запись и почему это не обычный кэш?

Базовый механизм слабых ключей — в [Q20](#q20-что-такое-weakhashmap). `WeakHashMap` не освобождает ключ, пока к нему ведёт сильная ссылка. Частая ловушка: значение хранится в карте **сильно** и само ссылается на свой ключ. Получается путь `карта → значение → ключ`; слабая ссылка на ключ уже ничего не меняет.

```java
Map<Object, Object> metadata = new WeakHashMap<>();
Object key = new Object();
metadata.put(key, key);
key = null;
System.out.println(metadata.size());
```

Пока программа удерживает `metadata`, размер в этом сценарии равен 1. Ссылка из значения может быть и косвенной. Перед использованием такой карты проверьте весь граф объектов. Исходный ключ может исчезнуть даже тогда, когда можно создать новый ключ с тем же содержимым. `WeakHashMap` ищет его по `equals`, но прежняя запись могла исчезнуть вместе с исходным экземпляром; новый равный ключ не гарантирует попадания в карту.

Удаление зависит от GC, а не от размера, TTL или времени простоя. Поэтому `WeakHashMap` подходит для метаданных, привязанных к жизни объекта, но не заменяет кэш с предсказуемой вместимостью и политикой истечения. Для слушателей слабый ключ уместен только если владелец сохраняет сильную ссылку на слушателя столько, сколько нужна подписка. Для доступа из нескольких потоков можно использовать `Collections.synchronizedMap`. Даже внутри синхронизированного блока последовательные вызовы `size()` могут дать разные результаты из-за автоматической очистки слабых ключей. У [Caffeine `weakKeys()`](https://github.com/ben-manes/caffeine/wiki/Eviction#reference-based) поиск по идентичности (`==`), поэтому это не прямая замена карте с `equals`-ключами. [WeakHashMap API](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/WeakHashMap.html).

Более подробно о новых возможностях Java 21 — в [вопросах по Java 17-21](java-17-21-interview.md), а о Stream API — в [вопросах по Stream API](java-stream-interview.md).

---

## See also

- [Java Stream API](java-stream-interview.md) — вопросы по `Stream API`, тесно связаны с коллекциями
- [Java Concurrency](java-concurrency-interview.md) — потокобезопасные коллекции и синхронизация
- [Java Core](java-core-interview.md) — основы языка, контракт `equals`/`hashCode`, иммутабельность
- [Java Generics](java-generics-interview.md) — параметризация коллекций, `PECS`, wildcards
- [Java 8+](java-8-interview.md) — новые методы коллекций, `Stream API`, фабричные методы `List.of()`
- [OOP & Java](java-oop-interview.md) — `Comparable`, `Comparator`, отношение is-a / has-a
- [Система типов Java](java-types-interview.md) — `autoboxing` в коллекциях, производительность
- [Java 17-21](java-17-21-interview.md) — `SequencedCollection`, улучшения в `Collections API`
- [Алгоритмы и структуры данных](../../algorithms/algorithms-interview.md) — сложность операций, выбор структуры данных
- [Design Patterns](../../design-patterns/design-patterns-interview.md) — Iterator, Composite, Decorator в контексте коллекций

- [Java 17-21](java-17-21-interview.md)
- [Java 8](java-8-interview.md)
- [Java Annotations](java-annotations-interview.md)
- [Java Concurrency](java-concurrency-interview.md)
- [Java Conditional Statements](java-conditional-statements-interview.md)
- [Java Core](java-core-interview.md)
