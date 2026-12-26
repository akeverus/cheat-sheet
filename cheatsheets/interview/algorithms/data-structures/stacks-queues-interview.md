---
title: "Вопросы на собеседовании: Стеки и очереди"
description: "Stack, Queue, Deque, PriorityQueue, Monotonic stack/queue, реализация через массивы и связные списки, классические задачи (parentheses, daily temperatures, sliding window max)"
tags:
  - interview
  - algorithms
  - stacks-queues-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Стеки и очереди"
  - "Stacks and queues interview"
  - "Стеки и очереди собеседование"
prerequisites: []
next: []
updated: "2026-11-04"
---
# Вопросы на собеседовании: `Стеки и очереди`

Стеки и очереди — линейные структуры с дисциплиной доступа: **LIFO** (стек) и **FIFO** (очередь). На их основе строятся обходы графов (BFS/DFS), парсеры, кеши, message brokers. На собеседовании любят спрашивать про **monotonic stack/queue** и реализацию очереди через два стека.

## Полезные ссылки

### Материалы для изучения

- [Java Stack Class — Baeldung](https://www.baeldung.com/java-stack)
- [Java Queue Interface — Baeldung](https://www.baeldung.com/java-queue)
- [ArrayDeque vs Stack — Baeldung](https://www.baeldung.com/java-deque-vs-stack)
- [PriorityQueue — Baeldung](https://www.baeldung.com/java-priorityqueue)
- [BlockingQueue — Baeldung](https://www.baeldung.com/java-blocking-queue)
- [Deque (Java) — Oracle Docs](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Deque.html)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. Что такое Stack и Queue?](#q1)
- [Q2. Чем Deque отличается от Stack и Queue?](#q2)
- [Q3. Почему Deque рекомендуют вместо java.util.Stack?](#q3)
- [Q4. Что такое PriorityQueue?](#q4)

**Реализации**
- [Q5. Реализация Stack на массиве?](#q5)
- [Q6. Реализация Queue на циклическом массиве?](#q6)
- [Q7. Реализация Stack и Queue на связном списке?](#q7)
- [Q8. Как реализовать Queue через два Stack?](#q8)
- [Q9. Как реализовать Stack через две Queue?](#q9)

**Min/Max stack**
- [Q10. Stack с операцией getMin за O(1)?](#q10)
- [Q11. Очередь с операцией getMax за O(1)?](#q11)

**Классические задачи**
- [Q12. Проверка скобочной последовательности?](#q12)
- [Q13. Reverse Polish Notation — вычислить выражение?](#q13)
- [Q14. Задача Daily Temperatures через monotonic stack?](#q14)
- [Q15. Как решить Largest Rectangle in Histogram?](#q15)
- [Q16. Sliding Window Maximum через monotonic deque?](#q16)

**Очереди в concurrent среде**
- [Q17. Как работают put и take у ограниченной BlockingQueue?](#q17)
- [Q18. Чем отличаются ArrayBlockingQueue, LinkedBlockingQueue, SynchronousQueue?](#q18)
- [Q19. ConcurrentLinkedQueue — как работает lock-free?](#q19)
- [Q20. Что такое PriorityBlockingQueue?](#q20)

**Применения и подводные камни**
- [Q21. Где в реальной жизни используется stack?](#q21)
- [Q22. Где используется queue?](#q22)
- [Q23. Как работает кольцевой буфер с перезаписью при заполнении?](#q23)
- [Q24. В чём разница между add() и offer(), peek() и element(), poll() и remove()?](#q24)
- [Q25. Почему ArrayDeque не позволяет null элементы?](#q25)

<a id="q1"></a>

## Q1. Что такое Stack и Queue?

```mermaid
flowchart LR
    S1["Пустой Stack: односвязные узлы, доступна ссылка top"] --> S2["Добавить A, B, C"] --> S3["Извлечь два элемента"]
    Q1["Пустая Queue: односвязные узлы, доступны head и tail"] --> Q2["Добавить A, B, C"] --> Q3["Извлечь два элемента"]
    M["Модель стоимости: выделение узла и работа со ссылкой стоят O(1)"]
```

Это две линейные структуры с разной дисциплиной доступа: стек выдаёт элементы в обратном порядке добавления, очередь — в том же порядке, в каком они пришли.

**Stack (LIFO — Last In, First Out)** — последний добавленный выходит первым. Две операции:
- `push(x)` — добавить на верх
- `pop()` — извлечь верхний

**Queue (FIFO — First In, First Out)** — первый добавленный выходит первым. Две операции:
- `enqueue(x)` / `offer(x)` — добавить в конец
- `dequeue()` / `poll()` — извлечь из начала

Аналогии: стек — стопка тарелок (берём верхнюю), очередь — люди на кассе (обслуживают пришедшего раньше).

```mermaid
graph LR
    subgraph "Stack (LIFO)"
        S1[push] --> S2[top]
        S2 --> S3[pop]
        S3 --> S2
    end
    subgraph "Queue (FIFO)"
        Q1[enqueue] --> Q2[tail]
        Q2 --> Q3[head]
        Q3 --> Q4[dequeue]
    end
```

В показанном сценарии стек выдаёт `C, B`, очередь выдаёт `A, B`.

В Java:
- **Stack** — лучше через `ArrayDeque` (`push/pop/peek`), а не через устаревший `java.util.Stack`
- **Queue** — `ArrayDeque` или `LinkedList` (`offer/poll/peek`)

В заданной модели добавление, извлечение и просмотр верхнего или первого элемента занимают `O(1)` в худшем случае. У `ArrayDeque` операции на концах имеют амортизированную оценку `O(1)`. Отдельная вставка при расширении массива может стоить `O(n)`. [Java SE 25, ArrayDeque](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayDeque.html)

Стек используют для `DFS`, вызовов функций и парсеров. Очередь используют для `BFS` по уровням, планирования задач и буферизации.


<a id="q2"></a>

## Q2. Чем Deque отличается от Stack и Queue?

```java
Deque<Integer> deque = new ArrayDeque<>();
deque.addFirst(1);
deque.addLast(2);
deque.addFirst(3);
int first = deque.removeFirst();
int last = deque.removeLast();

// Два независимых опыта. В каждом дек ёмкости 1 уже содержит 1.
Deque<Integer> a = new LinkedBlockingDeque<>(1);
Deque<Integer> b = new LinkedBlockingDeque<>(1);
a.addLast(1);
b.addLast(1);
// Определите исход a.addFirst(2) и b.offerFirst(2).
```

**Deque (Double-Ended Queue)** обобщает стек и очередь. В нём добавлять и удалять можно с **обоих** концов. В `ArrayDeque` стоимость таких операций амортизированно `O(1)`. У интерфейса `Deque` оценка зависит от реализации. Стек добавляет и извлекает с одного конца. FIFO-очередь добавляет в хвост и извлекает из головы.

| Операция | Stack | Queue | Deque |
|----------|-------|-------|-------|
| Добавить в начало | `push` (в `Deque` эквивалентен `addFirst`) | — | `addFirst` / `offerFirst` |
| Добавить в конец | — | `offer` | `addLast` / `offerLast` |
| Извлечь из начала | `pop` | `poll` | `pollFirst` |
| Извлечь из конца | — | — | `pollLast` |
| Просмотр начала | `peek` | `peek` | `peekFirst` |
| Просмотр конца | — | — | `peekLast` |

В ограниченном деке при заполнении `addFirst` выбрасывает `IllegalStateException`, а `offerFirst` возвращает `false`. В примере `first = 3`, `last = 2`, в деке остаётся `1`. [Контракт `Deque` в Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Deque.html)

`ArrayDeque` реализует `Deque` и может работать и как stack (`push/pop`), и как queue (`offer/poll`). Поэтому это **универсальный** выбор: одна структура закрывает оба сценария без отдельных классов.

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1); stack.push(2);
stack.pop(); // 2

Deque<Integer> queue = new ArrayDeque<>();
queue.offer(1); queue.offer(2);
queue.poll(); // 1
```


<a id="q3"></a>

## Q3. Почему Deque рекомендуют вместо java.util.Stack?

`java.util.Stack` — legacy-класс, но он не помечен `@Deprecated`. Документация Java рекомендует `Deque` как более полный и последовательный интерфейс для LIFO. `Stack` наследуется от `Vector`, поэтому открывает и операции, не свойственные стеку:

1. **Синхронизирован** — каждая операция проходит через `synchronized`. В однопоточном коде это плата за ненужную блокировку.
2. **Наследование вместо композиции** — вместе с `Vector` он получает `add(int index, E)`, `get(int index)`, `set(int index, E)`, то есть доступ по индексу. Это ломает саму идею LIFO: стек должен давать только верх, а не лезть в середину.
3. **Делает выбор синхронизации неявным** — для однопоточного стека обычно удобнее `ArrayDeque`, а потокобезопасность выбирают отдельно по задаче.

```java
Stack<Integer> legacy = new Stack<>();
Deque<Integer> deque = new ArrayDeque<>();
legacy.push(1);
legacy.pop();
deque.push(1);
deque.pop();
```

Вывод: в однопоточном коде — `ArrayDeque`. Если действительно нужен потокобезопасный стек — `ConcurrentLinkedDeque` или `LinkedBlockingDeque`, а не старый `Stack`. Подробнее — в [Java Collections](../../programming-languages/java/java-collections-interview.md).


<a id="q4"></a>

## Q4. Что такое PriorityQueue?

```text
Java SE 25. PriorityQueue<Integer> с естественным порядком.
В очередь по порядку добавили 7, 2 и 5.
Определите результаты peek() и следующего poll().
Для оценки стоимости операций в очереди n элементов,
сравнение стоит O(1), вставка выполняется без расширения массива.
```

**PriorityQueue** — очередь, где порядок извлечения задаёт не время добавления, а **приоритет** элемента (по умолчанию первым выходит минимальный). Внутри это **бинарная куча (heap)** — массив с heap-свойством: родитель всегда не больше потомков, поэтому минимум всегда в корне и доступен мгновенно.

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());

// Произвольный приоритет
PriorityQueue<int[]> pq = new PriorityQueue<>(
    Comparator.comparingInt(a -> a[0]) // первый элемент массива = приоритет
);
```

**Сложности при сравнении за `O(1)`:**
- `offer()`, `poll()` — `O(log n)` (просеивание по высоте кучи)
- `peek()` — `O(1)` (минимум уже в корне)
- `contains()`, `remove(Object)` — `O(n)` (куча не индексирует значения, поэтому это линейный перебор!)

В примере `peek()` и следующий `poll()` дают `2`. `peek()` оставляет элемент в очереди. Если вставка в OpenJDK 25 расширяет массив, копирование занимает `O(n)` для этой операции. [Контракт PriorityQueue](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/PriorityQueue.html) · [Реализация OpenJDK 25](https://raw.githubusercontent.com/openjdk/jdk/jdk-25-ga/src/java.base/share/classes/java/util/PriorityQueue.java)

**Подводный камень:** `PriorityQueue` упорядочена только относительно корня. Итерация по ней **не** даёт отсортированный порядок — за сортировкой нужно последовательно звать `poll()`.

Подробнее о heap — в [Кучи](heaps-interview.md).


<a id="q5"></a>

## Q5. Реализация Stack на массиве?

```text
Стек на расширяемом массиве, начальная ёмкость 3.
Индекс top указывает на последний занятый слот.
Ячейки по индексам 0, 1, 2: [A, B, C], top = 2.
При заполнении ёмкость удваивается, а занятые ячейки копируются.
Вызовы: push(D), затем pop(). Сравните стоимость этой вставки
и амортизированную стоимость push при последовательных добавлениях.
```

Идея простая: массив плюс индекс `top` — позиция верхнего элемента. `push` пишет в `top+1`, `pop` возвращает `top` и сдвигает индекс вниз. Все операции трогают только один конец, поэтому сдвигов нет.

```java
public class ArrayStack<T> {
    private Object[] data;
    private int top = -1;

    public ArrayStack(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be positive");
        data = new Object[capacity];
    }

    public void push(T item) {
        if (top == data.length - 1) {
            // Можно сделать reallocation для динамического роста
            data = Arrays.copyOf(data, data.length * 2);
        }
        data[++top] = item;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (top == -1) throw new EmptyStackException();
        T item = (T) data[top];
        data[top--] = null; // помогаем GC
        return item;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (top == -1) throw new EmptyStackException();
        return (T) data[top];
    }

    public boolean isEmpty() { return top == -1; }
    public int size() { return top + 1; }
}
```

В примере `push(D)` расширяет массив с 3 до 6 ячеек и ставит `D` в ячейку 3. `pop()` возвращает `D` и восстанавливает `top = 2`.
Вставка без роста стоит `O(1)`, а вставка с копированием `n` элементов стоит `O(n)`. Удвоение ёмкости даёт амортизированное `O(1)` на вставку. `pop` и `peek` стоят `O(1)` в худшем случае. Память пропорциональна ёмкости массива. Ёмкость не уменьшается при удалениях.

**Подводный камень:** обнуление ссылки `data[top--] = null` обязательно. Если этого не сделать, массив продолжит держать ссылку на «удалённый» объект, и GC его не соберёт — типичная утечка памяти в долгоживущих коллекциях.


<a id="q6"></a>

## Q6. Реализация Queue на циклическом массиве?

```text
Кольцевая очередь, ёмкость 4.
Ячейки по индексам 0–3: [пусто, пусто, A, B].
front = 2, rear = 3, size = 2.
front указывает на голову, rear на последний записанный элемент.
Вызовы: enqueue(C), enqueue(D), dequeue().
```

Очередь работает с двумя концами: добавляем в хвост (`rear`), извлекаем из головы (`front`). Если двигать индекс головы только вперёд, освобождённые ячейки в начале массива перестают использоваться. Циклический массив решает это: оба индекса «оборачиваются» через `% capacity` и переиспользуют освободившиеся ячейки.

```java
public class CircularQueue<T> {
    private Object[] data;
    private int front = 0, rear = -1, size = 0;

    public CircularQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be positive");
        data = new Object[capacity];
    }

    public void enqueue(T item) {
        if (size == data.length) throw new IllegalStateException("Queue full");
        rear = (rear + 1) % data.length; // кольцевой переход
        data[rear] = item;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (size == 0) throw new NoSuchElementException();
        T item = (T) data[front];
        data[front] = null;
        front = (front + 1) % data.length;
        size--;
        return item;
    }

    public int size() { return size; }
    public boolean isFull() { return size == data.length; }
    public boolean isEmpty() { return size == 0; }
}
```

Все операции выполняются за `O(1)`. В этом коде `rear` хранит индекс последней записи, поэтому в непустой очереди `front == rear` означает один элемент. Пустоту и заполненность проверяем через `size`. При другом соглашении, где хвост указывает на следующую позицию записи и можно использовать все ячейки, равенство индексов возникает и у пустой, и у полной очереди. Счётчик различает эти случаи.

В примере `C` и `D` записываются в ячейки 0 и 1, а `dequeue()` возвращает `A`. Циклическая адресация переиспользует свободные ячейки без сдвигов.

В OpenJDK 25 `ArrayDeque` также использует циклический массив. Шаг роста зависит от текущей ёмкости и требуемого размера. [Исходник `ArrayDeque.grow`](https://raw.githubusercontent.com/openjdk/jdk/jdk-25-ga/src/java.base/share/classes/java/util/ArrayDeque.java)


<a id="q7"></a>

## Q7. Реализация Stack и Queue на связном списке?

```text
Узел содержит value и next. Доступны ссылки top для стека
и head, tail для очереди. Других ссылок на узлы структура не хранит.
В очереди один элемент A. Вызовы: dequeue(), затем enqueue(B).
Для каждой операции стека и очереди требуется O(1) в худшем случае.
```

На связном списке обе структуры строятся без перевыделения памяти и без ограничения вместимости. Ключевой момент — какой конец списка использовать, чтобы все операции остались `O(1)`:
- **Stack** — голова списка. `push`/`pop` всегда работают с `top` (началом), вставка и удаление в голову — `O(1)`.
- **Queue** — два указателя, `head` (извлечение) и `tail` (добавление). Без указателя на хвост `enqueue` стал бы `O(n)`.

```java
class Node<T> {
    final T value;
    Node<T> next;

    Node(T value) { this.value = value; }
}

class LinkedStack<T> {
    private Node<T> top;

    void push(T value) {
        Node<T> node = new Node<>(value);
        node.next = top;
        top = node;
    }

    T pop() {
        if (top == null) throw new EmptyStackException();
        T value = top.value;
        top = top.next;
        return value;
    }
}

class LinkedQueue<T> {
    private Node<T> head, tail;

    void enqueue(T value) {
        Node<T> node = new Node<>(value);
        if (tail == null) head = tail = node;
        else { tail.next = node; tail = node; }
    }

    T dequeue() {
        if (head == null) throw new NoSuchElementException();
        T value = head.value;
        head = head.next;
        if (head == null) tail = null;
        return value;
    }
}
```

Все операции — `O(1)`. **Компромисс против массива:** каждый узел — отдельный объект со ссылкой `next`, поэтому памяти на элемент уходит больше, а из-за разбросанности узлов в куче хуже работает кэш процессора. Зато нет перевыделений и копирования при росте. Подробнее — в [Linked Lists](linked-lists-interview.md).


<a id="q8"></a>

## Q8. Как реализовать Queue через два Stack?

```text
Нужно реализовать изначально пустую FIFO-очередь через два стека.
Для каждого стека доступны push, pop, peek и isEmpty за O(1)
в худшем случае. В этой последовательности все извлечения допустимы.
Вызовы: enqueue(A), enqueue(B), dequeue(), enqueue(C), dequeue(), dequeue().
```

**Идея:** очередь — это FIFO, а стек — LIFO; один разворот порядка превращает одно в другое, два разворота — восстанавливают исходный порядок. Поэтому держим два стека: `in` для добавления, `out` для извлечения. Когда `out` пуст, переливаем в него весь `in` — элементы при этом переворачиваются и встают в правильном для очереди порядке.

```java
class MyQueue<T> {
    private final Deque<T> in = new ArrayDeque<>();
    private final Deque<T> out = new ArrayDeque<>();

    public void enqueue(T x) { in.push(x); }

    public T dequeue() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) out.push(in.pop());
        }
        if (out.isEmpty()) throw new NoSuchElementException();
        return out.pop();
    }

    public T peek() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) out.push(in.pop());
        }
        return out.peek();
    }
}
```

В примере первый `dequeue()` переносит `B` и `A` в `out` и возвращает `A`. При `enqueue(C)` в `out` остаётся `B`, поэтому второй `dequeue()` возвращает `B` без переноса. Третий переносит и возвращает `C`.

**Сложность:** при заданной стоимости примитивов `enqueue` занимает `O(1)` в худшем случае, а `dequeue` занимает амортизированное `O(1)`. В листинге с `ArrayDeque` вставка в стек сама имеет амортизированную оценку из-за расширения массива. Хотя отдельный `dequeue` может вызвать перелив на `O(n)`, на каждый элемент приходится не больше одного переноса из `in` в `out` и одного извлечения из `out`, и эта стоимость размазывается по всем операциям.

**Доказательство амортизации:** `n` enqueue + `n` dequeue дают `n` push в `in`, `n` pop из `in`, `n` push в `out` и `n` pop из `out` — всего `4n` элементарных операций. Делим на `2n` операций пользователя — получаем константу на каждую.


<a id="q9"></a>

## Q9. Как реализовать Stack через две Queue?

```text
Две пустые очереди. Для доступа к элементам доступны только FIFO-операции
добавления, извлечения и просмотра головы. Проверка пустоты и каждый
из этих примитивов стоят O(1) в худшем случае. Вставки проходят успешно.
Можно менять ссылки на очереди за O(1).
Требуется стек с pop() за O(1) в худшем случае.
Вызовы: push(A), push(B), push(C), pop().
```

Перенос всех элементов из одной FIFO-очереди в другую сохраняет их порядок. Рассмотрим две схемы, которые различаются тем, когда новый элемент оказывается доступен для снятия.

**Подход 1 — медленный push:** новый элемент кладём во вспомогательную очередь, затем переливаем туда все старые. Так свежий элемент оказывается впереди, и `pop` забирает именно его. После перелива очереди меняем местами.

```java
class MyStack<T> {
    private Queue<T> q1 = new LinkedList<>();
    private Queue<T> q2 = new LinkedList<>();

    public void push(T x) {
        q2.offer(x);
        while (!q1.isEmpty()) q2.offer(q1.poll());
        Queue<T> tmp = q1; q1 = q2; q2 = tmp;
    }

    public T pop() { return q1.poll(); }
    public T top() { return q1.peek(); }
}
```

При `n` старых элементах `push` делает `n` переносов и одну вставку нового элемента. Серия из `n` вставок в пустой стек требует `0 + 1 + … + (n − 1) = n(n − 1)/2` переносов. После каждой вставки и обмена ролями основная очередь содержит элементы в порядке от головы к хвосту. Состояния после трёх вставок составляют `[A]`, `[B, A]` и `[C, B, A]` соответственно. Один `poll()` возвращает `C` за `O(1)`, остаются `[B, A]`.

**Вторая схема переносит элементы при снятии.** Добавляем в хвост за `O(1)`. При `pop` из `n ≥ 1` элементов переносим первые `n − 1` во вторую очередь, возвращаем последний элемент и меняем очереди ролями. Например, из `[A, B, C]` переносим `A` и `B`, затем снимаем `C`.

В первой схеме линейное время занимает вставка, во второй снятие. Требование постоянного времени `pop` в худшем случае выполняет первая схема. Эти оценки относятся только к двум разобранным способам.


<a id="q10"></a>

## Q10. Stack с операцией getMin за O(1)?

```text
Пустой стек целых чисел. Вызовы: push(5), push(2), push(2), getMin(),
pop(), push(4), top(), getMin().
Для решения доступны стеки с операциями за O(1) в худшем случае.
Требуется getMin() за O(1). На пустом стеке pop(), top() и getMin()
выбрасывают NoSuchElementException.
```

Наивно `getMin` — это `O(n)` (просмотр всех элементов). Чтобы сделать `O(1)`, нужно заранее знать минимум для каждого состояния стека.

**Идея:** держим второй стек `minStack`, синхронный с основным. На его вершине всегда лежит минимум среди элементов, которые сейчас в стеке. При `push` кладём новое значение в `minStack`, только если оно не больше текущего минимума; при `pop` снимаем его, только если снимаемое значение и есть текущий минимум. Так минимум всегда доступен с вершины за `O(1)`.

```java
class MinStack {
    private final Deque<Integer> stack = new ArrayDeque<>();
    private final Deque<Integer> minStack = new ArrayDeque<>();

    public void push(int x) {
        stack.push(x);
        if (minStack.isEmpty() || x <= minStack.peek()) {
            minStack.push(x);
        }
    }

    public void pop() {
        int popped = stack.pop();
        if (popped == minStack.peek()) minStack.pop();
    }

    public int top() { return stack.getFirst(); }
    public int getMin() { return minStack.getFirst(); }
}
```

Первый `getMin()` возвращает `2`. После снятия одного `2` и добавления `4` вершина равна `4`, а минимум всё ещё `2`. Повторный минимум записан отдельно, поэтому снятие одного экземпляра не теряет другой.

При заданных примитивах каждая операция занимает `O(1)` в худшем случае. В реализации на `ArrayDeque` оценка для `push` амортизированная. Дополнительная память достигает `O(n)`, например при вставках по убыванию.

**Оптимизация (без второго стека):** хранить в одном стеке пары (`value`, `currentMin`) — каждый кадр сразу несёт минимум на момент своего добавления. Объём памяти тот же, но проще логика снятия.


<a id="q11"></a>

## Q11. Очередь с операцией getMax за O(1)?

```text
Пустая FIFO-очередь. Вызовы: enqueue(7), enqueue(3), enqueue(7), enqueue(2).
Затем три раза подряд: dequeue(), getMax().
Требуется получать максимум без обхода очереди.
На пустой очереди dequeue() и getMax() выбрасывают NoSuchElementException.
```

С очередью трюк со вторым стеком из Q10 не работает: удаление идёт с другого конца, чем добавление, и «синхронный» стек минимумов рассыпается. Нужен **монотонный дек**.

**Monotonic deque:** вспомогательный дек хранит значения в **невозрастающем** порядке, поэтому максимум всегда лежит в его начале. При добавлении нового элемента выбрасываем с конца дека все, кто меньше него — они уже никогда не станут максимумом (новый элемент моложе и больше). При удалении из очереди убираем элемент из начала дека, только если он совпал с максимумом.

```java
class MaxQueue {
    private final Deque<Integer> data = new ArrayDeque<>();
    private final Deque<Integer> maxDeque = new ArrayDeque<>();

    public void enqueue(int x) {
        data.offer(x);
        // Удаляем все меньшие с конца — они больше не могут быть максимумом
        while (!maxDeque.isEmpty() && maxDeque.peekLast() < x) {
            maxDeque.pollLast();
        }
        maxDeque.offerLast(x);
    }

    public int dequeue() {
        int x = data.removeFirst();
        if (!maxDeque.isEmpty() && maxDeque.peekFirst() == x) {
            maxDeque.pollFirst();
        }
        return x;
    }

    public int getMax() {
        if (maxDeque.isEmpty()) throw new NoSuchElementException();
        return maxDeque.peekFirst();
    }
}
```

Равные максимумы лежат в деке отдельно: при удалении первого `7` второй остаётся кандидатом. После удаления второго `7` максимум равен `2`.

`dequeue` и `getMax` занимают `O(1)`, `enqueue` занимает амортизированное `O(1)`. Внутренний `while` может за один `enqueue` выбросить много элементов, но каждый элемент попадает в `maxDeque` и покидает его не более одного раза за всю жизнь — суммарная работа линейна.


<a id="q12"></a>

## Q12. Проверка скобочной последовательности?

```text
Допустимый алфавит состоит только из (, ), [, ], {, }.
Каждую строку нужно проверить отдельно:
"{[()]}"
"([)]"
"([]"
""
```

Классическая задача на стек. Скобки вложены по принципу LIFO: последняя открытая должна закрыться первой — ровно дисциплина стека. Открывающую скобку кладём в стек; на закрывающей проверяем, что на вершине лежит парная ей открывающая. Если стек пуст или скобка не та — последовательность невалидна. В конце стек должен быть пустым (все скобки закрыты).

```java
boolean isValid(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    Map<Character, Character> pairs = Map.of(')', '(', ']', '[', '}', '{');

    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        if (pairs.containsValue(c)) {
            stack.push(c);
        } else if (pairs.containsKey(c)) {
            if (stack.isEmpty() || !stack.pop().equals(pairs.get(c))) return false;
        }
    }
    return stack.isEmpty();
}
```

`Character.equals` сравнивает символы по значению. Оператор `!=` для двух ссылок `Character` сравнивает их идентичность. [JLS §15.21.3](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.21.3)

Для строки длины `n` проверка занимает `O(n)` времени в худшем случае. Таблица пар имеет постоянный размер. Стек требует `O(d)` дополнительной памяти, где `d` обозначает максимальное число одновременно незакрытых скобок. В худшем случае все `n` скобок открывающие. У миллиона повторов `()` глубина равна единице. Метод `charAt(i)` позволяет читать символы по одному, а [`toCharArray()`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/String.html#toCharArray()) создал бы копию на два миллиона элементов `char`.

В первой строке все пары закрываются в обратном порядке. В `([)]` при чтении `)` на вершине находится `[`. В `([]` остаётся незакрытая `(`. Пустая строка проходит проверку.

**Граничные случаи:**
- Пустая строка — валидна (нечего балансировать, стек пуст)
- `"["` — невалидна: в конце стек не пуст
- `"]["` — невалидна: закрывающая пришла без открывающей (стек пуст в момент проверки)


<a id="q13"></a>

## Q13. Reverse Polish Notation — вычислить выражение?

```text
Токены RPN: ["9", "4", "-", "2", "*"].
На входе одно корректное выражение с бинарными операторами.
Числа и промежуточные результаты помещаются в int. Деления на ноль нет.
Найдите результат первого оператора и всего выражения.
```

**RPN (postfix):** оператор идёт после своих операндов, например `3 4 +` означает `3 + 4 = 7`. Главное достоинство — не нужны скобки и приоритеты: порядок записи однозначно задаёт порядок вычислений.

**Алгоритм на стеке:** число — кладём в стек; оператор — снимаем два верхних числа, применяем операцию, результат возвращаем в стек. В конце в стеке остаётся одно значение — ответ.

```java
int evalRPN(String[] tokens) {
    Deque<Integer> stack = new ArrayDeque<>();
    for (String t : tokens) {
        switch (t) {
            case "+" -> stack.push(stack.pop() + stack.pop());
            case "*" -> stack.push(stack.pop() * stack.pop());
            case "-" -> { int b = stack.pop(), a = stack.pop(); stack.push(a - b); }
            case "/" -> { int b = stack.pop(), a = stack.pop(); stack.push(a / b); }
            default  -> stack.push(Integer.parseInt(t));
        }
    }
    return stack.pop();
}
```

`O(n)` время, `O(n)` память. Листинг предполагает корректный вход. Для произвольных токенов нужно проверять наличие двух операндов перед вычислением и ровно одного значения в стеке после обхода.

**Подводный камень — порядок операндов:** для некоммутативных операций (`-`, `/`) он важен. Первый `pop()` достаёт **правый** операнд (он был добавлен позже), второй — левый. Поэтому в коде сначала берут `b`, затем `a`, и считают `a - b`, а не `b - a`.

В примере `9 4 -` даёт `5`, затем `5 2 *` даёт `10`.

RPN исторически применялся в калькуляторах HP и в форт-подобных языках именно потому, что вычисляется одним проходом по стеку.


<a id="q14"></a>

## Q14. Задача Daily Temperatures через monotonic stack?

```text
Температуры по дням: [73, 73, 71, 74, 70].
Для каждого дня найдите расстояние до первого дня со строго большей
температурой. Если такого дня нет, запишите 0.
```

Задача: для каждого дня найти, через сколько дней температура впервые станет выше. Наивно это `O(n²)` (для каждого дня сканируем вперёд). Монотонный стек убирает повторное сканирование.

**Идея:** в стеке держим индексы дней, для которых ответ ещё не найден; температуры от дна к вершине не возрастают, равные температуры остаются в стеке. Когда приходит более тёплый день `i`, он «закрывает» все более холодные дни на вершине стека: для каждого снимаемого индекса `idx` ответ равен `i - idx`. Так каждый день ждёт в стеке ровно до своего первого более тёплого дня.

```java
int[] dailyTemperatures(int[] T) {
    int[] result = new int[T.length];
    Deque<Integer> stack = new ArrayDeque<>(); // индексы, температуры от дна к вершине не возрастают

    for (int i = 0; i < T.length; i++) {
        while (!stack.isEmpty() && T[i] > T[stack.peek()]) {
            int idx = stack.pop();
            result[idx] = i - idx;
        }
        stack.push(i);
    }
    return result;
}
```

**Monotonic stack** — стек, в котором значения упорядочены (убывают или возрастают). Это рабочая лошадка для задач «найти ближайший больший/меньший элемент» (next greater/smaller element) за `O(n)` амортизированно.

`O(n)` время, `O(n)` память: каждый индекс попадает в стек один раз и снимается не более одного раза, поэтому суммарно операций линейно, несмотря на вложенный `while`.


<a id="q15"></a>

## Q15. Как решить Largest Rectangle in Histogram?

```text
Высоты столбцов: [2, 2, 0, 3, 3].
Все высоты неотрицательны, ширина каждого столбца равна 1.
Найдите максимальную площадь прямоугольника из соседних столбцов.
```

Задача: найти прямоугольник максимальной площади, вписанный в гистограмму из столбцов разной высоты. Ключевая мысль: для каждого столбца можно построить самый широкий прямоугольник, в котором именно этот столбец — самый низкий. Тогда его площадь = `высота столбца × ширина зоны`, где зона ограничена первыми более низкими столбцами слева и справа.

**Монотонный стек** хранит индексы столбцов. При строгом сравнении `h < heights[stack.peek()]` высоты от дна к вершине не убывают. Когда приходит меньшая высота, она ограничивает прямоугольник справа. После снятия вершины новая вершина задаёт исключённую левую границу для этого расчёта. Там может остаться столбец той же высоты, и тогда полный диапазон будет учтён при снятии более раннего равного столбца. Виртуальный ноль в конце (`i == n`) снимает оставшиеся положительные высоты. Нулевые столбцы могут остаться, их площадь равна нулю. Для примера ниже предполагается, что максимальная площадь помещается в `int`.

```java
int largestRectangleArea(int[] heights) {
    Deque<Integer> stack = new ArrayDeque<>(); // индексы, высоты от дна к вершине не убывают
    int maxArea = 0;
    int n = heights.length;

    for (int i = 0; i <= n; i++) {
        int h = (i == n) ? 0 : heights[i];
        while (!stack.isEmpty() && h < heights[stack.peek()]) {
            int top = stack.pop();
            int width = stack.isEmpty() ? i : i - stack.peek() - 1;
            maxArea = Math.max(maxArea, heights[top] * width);
        }
        if (i < n) stack.push(i);
    }
    return maxArea;
}
```

`O(n)` время, `O(n)` память — каждый индекс кладётся в стек один раз и снимается не более одного раза.

**Сценарий применения:** максимальный прямоугольник из единиц в бинарной матрице (LeetCode 85) сводится к этой задаче — для каждой строки строится «гистограмма» из высот столбцов единиц над ней, и считается максимальный прямоугольник.


<a id="q16"></a>

## Q16. Sliding Window Maximum через monotonic deque?

```text
Массив: [5, 5, 1, 2, 4], n = 5, k = 3, 1 ≤ k ≤ n.
Первое окно содержит индексы 0–2. При каждом шаге окно сдвигается
на один индекс вправо. Для каждого окна нужен его максимум.
```

Задача: для окна ширины `k`, скользящего по массиву, выдавать максимум на каждой позиции. Это прямое применение монотонного дека из Q11 — только дополнительно нужно выбрасывать элементы, вышедшие за левую границу окна.

**Дек хранит индексы**, а значения по ним убывают. На каждом шаге: (1) убираем из начала индекс, выпавший из окна; (2) выбрасываем с конца все индексы со значением не больше текущего — они уже не станут максимумом, пока в окне есть более новый элемент с таким же или большим значением; (3) добавляем текущий индекс. Максимум окна — всегда значение по индексу в начале дека.

```java
int[] maxSlidingWindow(int[] nums, int k) {
    int[] result = new int[nums.length - k + 1];
    Deque<Integer> deque = new ArrayDeque<>(); // индексы, значения убывают

    for (int i = 0; i < nums.length; i++) {
        // 1. Убираем из начала индексы вне окна
        if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
            deque.pollFirst();
        }
        // 2. Убираем с конца меньшие или равные значения
        while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
            deque.pollLast();
        }
        deque.offerLast(i);

        // 3. Когда окно полное — записываем максимум
        if (i >= k - 1) result[i - k + 1] = nums[deque.peekFirst()];
    }
    return result;
}
```

**Сложность `O(n)` амортизированно** — каждый индекс попадает в дек и покидает его не более одного раза. Альтернатива за `O(n log(k + 1))` (для `k ≥ 2` это `O(n log k)`) использует структуру с `O(k)` записями, которая удаляет вышедший из окна элемент за `O(log k)`, например индексированную кучу. Обычная `PriorityQueue` с ленивым удалением только из вершины может накопить `O(n)` записей, например на возрастающем массиве.


<a id="q17"></a>

## Q17. Как работают put и take у ограниченной BlockingQueue?

```text
ArrayBlockingQueue<String> ёмкости 1, изначально пуста.
A вызывает put("x") и завершает вызов, затем вызывает put("y").
После начала второго put поток B вызывает take(). Второй take поток B
вызывает после завершения put("y"). Других операций и прерываний нет.
Может ли put("y") завершиться до того, как первый take освободит место?
Что возвращает каждый take?
```

**BlockingQueue** — потокобезопасная очередь с ожидающими операциями. Для очереди с ограниченной вместимостью:
- `put(x)` — блокирует поток, пока в очереди не освободится место (если она полна)
- `take()` — блокирует поток, пока не появится элемент (если она пуста)

Зачем это нужно: в паттерне **producer-consumer** производители и потребители работают с разной скоростью. Ограниченная ёмкость даёт backpressure: `put` ждёт место, когда очередь заполнена. У очереди без такого предела `put` обычно не блокируется из-за заполнения.

```java
BlockingQueue<Task> queue = new ArrayBlockingQueue<>(100);

// Producer
new Thread(() -> {
    try {
        while (!Thread.currentThread().isInterrupted()) {
            queue.put(generateTask()); // ждёт, если очередь заполнена
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}).start();

// Consumer
new Thread(() -> {
    try {
        while (!Thread.currentThread().isInterrupted()) {
            process(queue.take()); // ждёт, если очередь пуста
        }
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}).start();
```

В сценарии второй `put` не завершится до освобождения места первым `take`. Потребитель получает сначала `x`, затем `y`. По условию к началу второго `take` элемент `y` уже в очереди. Планировщик может дать потоку B удалить `x` до того, как поток A проверит вместимость. Гарантия относится к порядку освобождения места и вставки, а конкретное время ожидания зависит от исполнения. [Контракт BlockingQueue.put](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/BlockingQueue.html#put(E))

**Ожидание с таймаутом.** В двух независимых опытах с `BlockingQueue<String>` нет прерываний.
- На полной очереди без извлечений `queue.offer("y", 100, TimeUnit.MILLISECONDS)` вернёт `false` по истечении срока ожидания места.
- На пустой очереди без вставок `queue.poll(100, TimeUnit.MILLISECONDS)` вернёт `null` по истечении срока ожидания элемента.

Если операция успеет выполниться, `offer` вернёт `true`, а `poll` вернёт элемент. Оба метода могут выбросить `InterruptedException` при прерывании ожидания. [Методы BlockingQueue в Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/BlockingQueue.html)


<a id="q18"></a>

## Q18. Чем отличаются ArrayBlockingQueue, LinkedBlockingQueue, SynchronousQueue?

```java
BlockingQueue<String> array = new ArrayBlockingQueue<>(1);
BlockingQueue<String> linked = new LinkedBlockingQueue<>(1);
BlockingQueue<String> sync = new SynchronousQueue<>();
// Каждую очередь проверяем отдельно. Сначала producer вызывает put("A").
// Потребитель вызывает take() позже. Прерываний нет.
```

Блокировки в таблице относятся к реализации OpenJDK 25.

| Реализация | Структура | Размер | Локи | Случай |
|------------|-----------|--------|------|--------|
| `ArrayBlockingQueue` | Циклический массив | Фиксированный | Один lock | Известная вместимость |
| `LinkedBlockingQueue` | Связный список | Опциональный (по умолч. `Integer.MAX_VALUE`) | Два lock (head, tail) | Несколько производителей и потребителей работают одновременно |
| `SynchronousQueue` | Без хранения | 0 | — | Прямая передача между потоками |

```java
// SynchronousQueue — каждое put() ждёт take() и наоборот
BlockingQueue<Task> q = new SynchronousQueue<>();
// Используется в Executors.newCachedThreadPool() как handoff queue
```

Как выбирать:
- `LinkedBlockingQueue` использует отдельные механизмы доступа к голове и хвосту; влияние на пропускную способность проверяют на конкретной нагрузке.
- `ArrayBlockingQueue` предсказуемее по памяти (фиксированный массив, без аллокации узлов) и поддерживает честный (fair) порядок ожидающих потоков.
- `SynchronousQueue` ничего не хранит: `put` напрямую передаёт элемент потоку, который вызвал `take`. Это очередь-«передача из рук в руки». В испытании `put("A")` может завершиться до `take()` у первых двух очередей. В `SynchronousQueue` для завершения передачи нужен потребитель.

Подробнее — в [Java Concurrency](../../programming-languages/java/java-concurrency-interview.md).


<a id="q19"></a>

## Q19. ConcurrentLinkedQueue — как работает lock-free?

`ConcurrentLinkedQueue` в OpenJDK 25 представляет собой неблокирующую потокобезопасную очередь на основе алгоритма Michael & Scott (1996). Вместо локов синхронизация держится на атомарной операции `CAS` (compare-and-swap): в OpenJDK 25 успешный CAS по `next` присоединяет новый узел, а успешный CAS по `item` логически удаляет элемент. Обновления `head` и `tail` помогают следующим обходам и могут отставать от этих операций. При конкуренции поток заново читает состояние и при необходимости повторяет попытку. В примере один `poll()` забирает элемент, другой возвращает `null`. В исходном алгоритме Michael–Scott успешный `dequeue` фиксирует CAS, который передвигает `Head` на следующий узел (шаг D13). [Псевдокод авторов](https://www.cs.rochester.edu/research/synchronization/pseudocode/queues.html) [Исходник `ConcurrentLinkedQueue`](https://raw.githubusercontent.com/openjdk/jdk/jdk-25-ga/src/java.base/share/classes/java/util/concurrent/ConcurrentLinkedQueue.java)

```text
Реализация из OpenJDK 25. ConcurrentLinkedQueue содержит один элемент.
Два потока одновременно вызывают poll(). Других операций нет.
Какое атомарное изменение определяет, что элемент достался одному потоку?
```

**Плюсы:** операции очереди допускают прогресс без ожидания захвата блокировки другим потоком. Пропускная способность зависит от конкуренции и профиля нагрузки.

**Минусы:**
- `size()` — `O(n)`: счётчика нет, приходится обходить весь список, и результат всё равно приблизителен при конкурентных изменениях
- нет блокирующих `put`/`take` — отсюда нет backpressure: переполнение нужно контролировать самому
- каждый элемент — отдельный узел-объект, поэтому больше нагрузка на GC

**Сценарий применения:** высокая пропускная способность, когда backpressure не нужен (или регулируется снаружи).


<a id="q20"></a>

## Q20. Что такое PriorityBlockingQueue?

```text
Java SE 25. PriorityBlockingQueue<Task> создана вызовом
new PriorityBlockingQueue<>(100, Comparator.comparingInt(Task::priority).reversed()).
В очереди 100 задач. Producer вызывает put() для ещё одной задачи.
Потребитель ещё не вызвал take(). Памяти достаточно.
Что означает 100 для этой очереди? Может ли put() завершиться до take()?
```

`PriorityBlockingQueue<E>` наследует `AbstractQueue<E>` и реализует `BlockingQueue<E>`. У неё те же правила приоритета, что у `PriorityQueue`, но присвоить её переменной типа `PriorityQueue<E>` нельзя. Для обеих очередей подходит общий тип `Queue<E>`. Для вызова `take()` нужен тип с этим методом, например `BlockingQueue<E>`.

В голове находится минимальный элемент по заданному порядку. В примере `reversed()` ставит задачу с наибольшим числовым `priority` первой. При равных приоритетах порядок поступления не гарантирован.

```java
PriorityBlockingQueue<Task> queue = new PriorityBlockingQueue<>(
    100,
    Comparator.comparingInt(Task::priority).reversed() // высокий приоритет первым
);
```

**Особенности:**
- Число `100` задаёт начальную ёмкость, а очередь логически не ограничена по вместимости, поэтому `put()` не ждёт свободного места. При исчерпании памяти вставка может завершиться ошибкой. [Контракт `PriorityBlockingQueue`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/PriorityBlockingQueue.html)
- `take()` блокируется, пока очередь пуста
- На просеивание в бинарной куче требуется до `O(log n)` сравнений. Фактическое время операции также зависит от стоимости сравнения, расширения массива и конкуренции за блокировку. [Исходник OpenJDK 25](https://raw.githubusercontent.com/openjdk/jdk/jdk-25-ga/src/java.base/share/classes/java/util/concurrent/PriorityBlockingQueue.java)

**Сценарий применения:** воркеры ждут появления задач и извлекают их по заданному приоритету. Для задач с отложенным временем запуска `ScheduledThreadPoolExecutor` в OpenJDK 25 использует собственную `DelayedWorkQueue`. [Исходник `ScheduledThreadPoolExecutor`](https://raw.githubusercontent.com/openjdk/jdk/jdk-25-ga/src/java.base/share/classes/java/util/concurrent/ScheduledThreadPoolExecutor.java)


<a id="q21"></a>

## Q21. Где в реальной жизни используется stack?

```text
Редактор начинает с пустого документа. Пользователь последовательно
добавляет A, B и C, затем выполняет undo(), undo(), redo().
Нужно восстанавливать изменения по одному, сохраняя возможность
повторить отменённое изменение. Как хранить историю и что будет в документе?
```

Везде, где нужен порядок «последний вошёл — первый вышел» или возврат к предыдущему состоянию:

1. **Call stack** — кадры вызовов функций; глубокая рекурсия переполняет его и даёт `StackOverflowError`
2. **Undo/Redo.** История выполненных действий и история отмен хранятся в двух стеках. `undo` снимает последнее действие, откатывает его и кладёт в стек повторов. `redo` снимает последнее отменённое действие, применяет его и возвращает в историю. В примере состояния после трёх команд имеют вид `AB`, `A`, `AB`. При новой правке после отмены обычный линейный редактор очищает историю повторов.
3. **История браузера** — back/forward, по сути два стека (назад и вперёд)
4. **Парсеры выражений** — вычисление RPN, проверка скобок (Q12–Q13)
5. **DFS** — итеративный обход в глубину как раз заменяет рекурсию явным стеком
6. **Backtracking** — N-Queens, Sudoku: стек хранит частичное решение, откат — снятие верхнего шага
7. **JVM bytecode.** Операнды инструкций лежат в стеке операндов кадра виртуальной машины.




<a id="q22"></a>

## Q22. Где используется queue?

```text
Пул Executors.newFixedThreadPool(2). Оба потока заняты, поступают задачи A и B.
Отдельный сценарий: BFS стартует в S. Соседи S перечислены как U, V.
U ведёт в X, V ведёт в Y. Других рёбер нет.
Вершину отмечают при добавлении в frontier.
Какую роль играет очередь ожидания пула и в каком порядке BFS извлекает вершины?
```

Везде, где важна обработка «по очереди» — в порядке поступления (FIFO) или развязка скоростей producer и consumer:

1. **BFS.** Очередь хранит frontier, то есть уже обнаруженные вершины, которые ещё предстоит обработать. В примере они извлекаются в порядке `S, U, V, X, Y`.
2. **Планирование задач.** `newFixedThreadPool` помещает ожидающие задачи в общую очередь. Когда поток освобождается, он берёт следующую задачу. Порядок завершения задач зависит от длительности работы и планирования потоков. [Java SE 25, Executors.newFixedThreadPool](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/Executors.html#newFixedThreadPool(int))
3. **Буферизация** — развязка между producer и consumer (на распределённом уровне это Kafka, RabbitMQ)
4. **Очередь печати, очередь запросов** — обслуживание строго по порядку поступления
5. **Планировщик ОС** — round-robin процессов, часто на циклической очереди
6. **Streaming** — буфер между источником данных и потребителем

Подробнее о распределённых очередях — в [Kafka](../../messaging/kafka-interview.md) и [RabbitMQ](../../messaging/rabbitmq-interview.md).


<a id="q23"></a>

## Q23. Как работает кольцевой буфер с перезаписью при заполнении?

```text
Кольцевой буфер с перезаписью, ёмкость 3, size = 3.
Ячейки по индексам 0–2: [B, C, A].
head = 2 (следующее чтение), tail = 2 (следующая запись).
Сначала write(D), затем read().
```

**Circular buffer (ring buffer)** — буфер с указателями `head` (чтение) и `tail` (запись), которые «оборачиваются» через начало массива. При фиксированной вместимости поведение на заполнении выбирает реализация: отклонить запись, ждать место или перезаписать старые данные. Ниже показан вариант с перезаписью самых старых записей.

При создании буфера выделяется массив на фиксированное число ссылок. При записи массив не расширяется. Размер объектов, на которые указывают ссылки, может меняться. Вызов `read()` на пустом буфере создаёт исключение `NoSuchElementException`. Фиксированная ёмкость ограничивает память под слоты, но не все выделения памяти в программе.

```java
class RingBuffer<T> {
    private final Object[] data;
    private int head = 0, tail = 0, size = 0;

    public RingBuffer(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be positive");
        data = new Object[capacity];
    }

    public void write(T item) {
        data[tail] = item;
        tail = (tail + 1) % data.length;
        if (size == data.length) head = (head + 1) % data.length; // overwrite
        else size++;
    }

    @SuppressWarnings("unchecked")
    public T read() {
        if (size == 0) throw new NoSuchElementException();
        T item = (T) data[head];
        data[head] = null;
        head = (head + 1) % data.length;
        size--;
        return item;
    }
}
```

В примере `D` заменяет `A` в ячейке 2. Оба индекса переходят в 0, а `size` остаётся равным 3. Чтение возвращает `B` и очищает ячейку 0. Теперь `head = 1`, `tail = 0`, `size = 2`. Остались `C, D`.

**Сценарии применения:**
- Политика перезаписи подходит для окна последних `N` записей диагностического журнала.
- `kfifo` в ядре Linux ограничивает обычную пакетную запись свободной ёмкостью и возвращает число добавленных элементов. В полном FIFO это `0`. [Исходник Linux, `__kfifo_in`](https://linux.googlesource.com/linux/kernel/git/torvalds/linux/+/730d0bb19507b9e19c2fe5343109ac618e2fbce5/lib/kfifo.c#118)
- В LMAX Disruptor зарегистрированные gating sequences защищают ещё не обработанные события. Если слот нельзя переиспользовать, `next()` ждёт, а `tryNext()` сообщает о нехватке места исключением `InsufficientCapacityException`. [LMAX Disruptor User Guide](https://lmax-exchange.github.io/disruptor/user-guide/#_consumer_dependency_graph) · [Контракт Sequenced](https://lmax-exchange.github.io/disruptor/javadoc/com.lmax.disruptor/com/lmax/disruptor/Sequenced.html)


<a id="q24"></a>

## Q24. В чём разница между add() и offer(), peek() и element(), poll() и remove()?

```text
Каждый вызов проверяется на новом ArrayBlockingQueue<Integer> ёмкости 1.
На очереди с одним элементом 1: отдельно add(2) и offer(2).
На пустой очереди: отдельно peek(), element(), poll() и remove().
```

У `Queue` каждая операция представлена двумя методами, которые делают одно и то же, но **по-разному реагируют на сбой**: одна группа бросает исключение, другая возвращает специальное значение (`false` или `null`).

| Операция | Бросает исключение | Возвращает спец. значение |
|----------|--------------------|---------------------------|
| Вставка | `add(e)` (`IllegalStateException`, если полна) | `offer(e)` (`false`) |
| Просмотр | `element()` (`NoSuchElementException`) | `peek()` (`null`) |
| Извлечение | `remove()` (`NoSuchElementException`) | `poll()` (`null`) |

Разница видна на **ограниченных (bounded)** очередях: при переполнении `add()` бросит исключение, а `offer()` вернёт `false`. Выбор зависит от того, как удобнее обрабатывать ситуацию — через `try/catch` или проверкой результата.

У логически неограниченной очереди нет отказа из-за установленного предела вместимости. Ограничения вроде запрета `null` могут действовать для обоих методов. [Контракт `Queue` в Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Queue.html)

```java
Queue<Integer> q = new ArrayDeque<>();
q.offer(1);
q.peek();   // 1
q.poll();   // 1
q.poll();   // null — пусто
q.remove(); // NoSuchElementException — пусто
```


<a id="q25"></a>

## Q25. Почему ArrayDeque не позволяет null элементы?

```text
Java SE 25. ArrayDeque<Integer> пуста. Отдельно вызывают offer(null) и poll().
Для BlockingQueue<Integer> проверьте три независимых опыта:
1. На пустой очереди вызывают poll().
2. На пустой очереди вызывают poll(100, MILLISECONDS). За это время вставок нет.
3. На пустой очереди вызывают take(). Вставок нет, вызывающий поток
   прерывают до появления элемента. Почему важен контракт на null?
```

Потому что `null` уже занят как служебный сигнал. Методы `peek()` и `poll()` возвращают `null`, чтобы сообщить «очередь пуста». Если бы `null` был допустимым элементом, результат `poll() == null` стал бы неоднозначным: то ли очередь пуста, то ли в ней реально лежит `null`. Запрет на `null` снимает эту двусмысленность.

```java
Deque<Integer> deque = new ArrayDeque<>();
deque.offer(null); // NullPointerException
```

`LinkedList` (старая реализация `Queue`) `null` **разрешает**, но это считается недочётом дизайна именно по той же причине неоднозначности — ещё один довод предпочитать `ArrayDeque`.

`BlockingQueue` тоже запрещает `null` как элемент. `poll()` сразу возвращает `null` на пустой очереди, а `poll(timeout, unit)` возвращает `null`, если элемент не появился до истечения таймаута. `take()` ждёт элемент без таймаута и при прерывании во время ожидания выбрасывает `InterruptedException`. При успешном `take()` возвращается полученный элемент. [Контракт BlockingQueue в Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/BlockingQueue.html)

---

## See also

- [Алгоритмы (обзор)](../algorithms-interview.md) — карта алгоритмических тем
- [Массивы и строки](arrays-strings-interview.md) — циклический массив для очереди
- [Связные списки](linked-lists-interview.md) — основа для linked stack/queue
- [Кучи](heaps-interview.md) — реализация PriorityQueue
- [Деревья](trees-interview.md) — BFS использует очередь, DFS — стек
- [Графы](graphs-interview.md) — BFS/DFS обходы
- [Two Pointers и Sliding Window](../algorithmic-paradigms/two-pointers-sliding-window-interview.md) — monotonic deque
- [Рекурсия](../algorithmic-paradigms/recursion-interview.md) — связь со стеком вызовов
- [Java Collections](../../programming-languages/java/java-collections-interview.md) — ArrayDeque vs Stack vs LinkedList
- [Java Concurrency](../../programming-languages/java/java-concurrency-interview.md) — BlockingQueue, ConcurrentLinkedQueue
- [Apache Kafka](../../messaging/kafka-interview.md) — distributed queue
- [RabbitMQ](../../messaging/rabbitmq-interview.md) — message broker queues


---

- [Массивы и строки](arrays-strings-interview.md)
- [Графы](graphs-interview.md)
- [Хеш-таблицы](hash-tables-interview.md)
- [Кучи (Heaps)](heaps-interview.md)
- [Связные списки](linked-lists-interview.md)
- [Деревья](trees-interview.md)
