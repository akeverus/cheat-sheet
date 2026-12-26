---
title: "Вопросы на собеседовании: Связные списки"
description: "Алгоритмы и приёмы работы со связными списками: реверс, обнаружение цикла (Floyd), middle node, merge two sorted, удаление N-ого с конца, LRU cache, doubly-linked list"
tags:
  - interview
  - algorithms
  - linked-lists-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Связные списки"
  - "Linked lists interview"
  - "Связные списки собеседование"
prerequisites: []
next: []
updated: "2026-11-04"
---
# Вопросы на собеседовании: `Связные списки`

Связные списки — основа классических задач: реверс, обнаружение цикла (Флойд), middle node, слияние, LRU cache. На собеседовании их любят, потому что они проверяют умение работать с указателями, dummy node и edge cases (пустой список, один элемент, цикл).

## Полезные ссылки

### Материалы для изучения

- [Java LinkedList — Baeldung](https://www.baeldung.com/java-linkedlist)
- [Java ArrayList vs LinkedList — Baeldung](https://www.baeldung.com/java-arraylist-linkedlist)
- [Reverse Linked List — Baeldung](https://www.baeldung.com/java-reverse-linked-list)
- [Floyd's Cycle Finding — Wikipedia](https://en.wikipedia.org/wiki/Cycle_detection#Floyd's_tortoise_and_hare)
- [LRU Cache via LinkedHashMap — Baeldung](https://www.baeldung.com/java-lru-cache)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые структуры**
- [Q1. Чем singly-linked отличается от doubly-linked?](#q1)
- [Q2. Чем LinkedList отличается от ArrayList в Java?](#q2)
- [Q3. Что такое sentinel/dummy node и зачем он нужен?](#q3)
- [Q4. Как реализовать circular linked list?](#q4)

**Базовые операции**
- [Q5. Как добавить узел в начало/конец/середину?](#q5)
- [Q6. Как удалить все узлы с заданным значением за один проход?](#q6)
- [Q7. Как убрать значение не-хвостового узла, имея только ссылку на него и не имея head?](#q7)

**Реверс и перестановка**
- [Q8. Реверс связного списка — итеративный и рекурсивный?](#q8)
- [Q9. Как развернуть участок списка между m и n за один проход?](#q9)
- [Q10. Реверс группами по K элементов?](#q10)
- [Q11. Swap pairs — обмен смежных пар?](#q11)

**Two pointers**
- [Q12. Floyd's cycle detection — есть ли цикл?](#q12)
- [Q13. Где начинается цикл?](#q13)
- [Q14. Найти middle node?](#q14)
- [Q15. Удалить N-ый узел с конца?](#q15)
- [Q16. Как найти пересечение двух списков без подсчёта длин и с O(1) памяти?](#q16)

**Слияние и сортировка**
- [Q17. Как слить два отсортированных списка без копирования узлов?](#q17)
- [Q18. Слияние K отсортированных списков?](#q18)
- [Q19. Merge Sort на связном списке?](#q19)
- [Q20. Как сложить числа произвольной длины, если младший разряд в голове списка?](#q20)

**Проверки и преобразования**
- [Q21. Как проверить палиндром односвязного списка с O(1) дополнительной памяти?](#q21)
- [Q22. Удалить дубликаты из отсортированного списка?](#q22)
- [Q23. Как стабильно разделить список вокруг X, сохранив порядок узлов?](#q23)
- [Q24. Копирование списка с random pointer?](#q24)

**Применения**
- [Q25. LRU Cache на основе doubly-linked list?](#q25)
- [Q26. Реализовать стек на linked list?](#q26)
- [Q27. Реализовать очередь на linked list?](#q27)
- [Q28. Skip list — что это и зачем?](#q28)

**Java-специфика и подвохи**
- [Q29. Можно ли использовать Binary Search для LinkedList?](#q29)
- [Q30. Почему LinkedList ест больше памяти, чем ArrayList?](#q30)
- [Q31. Как сравнить LinkedList и ArrayList при локальных правках через итератор?](#q31)
- [Q32. Что такое ConcurrentLinkedQueue?](#q32)

<a id="q1"></a>

## Q1. Чем singly-linked отличается от doubly-linked?

Разница в одной ссылке: у doubly-узла есть и `next`, и `prev`, а у singly — только `next`. Это «лишнее» поле меняет асимптотику ключевых операций.

| Тип | Ссылки в узле | Память | Двунаправленный обход |
|-----|---------------|--------|----------------------|
| **Singly** | `next` | Меньше (1 ссылка) | Нет — только вперёд |
| **Doubly** | `prev` + `next` | Больше (2 ссылки) | Да |

```java
class SinglyNode<T> {
    T value;
    SinglyNode<T> next;
}

class DoublyNode<T> {
    T value;
    DoublyNode<T> prev, next;
}
```

**Почему это важно.** Чтобы удалить узел `x` из цепочки, обычно нужно поправить ссылку предшественника. В односвязном списке поиск предшественника от `head` стоит `O(n)`. В двусвязном списке предшественник доступен через `x.prev`, поэтому удаление по ссылке занимает `O(1)`. За это платим одним дополнительным ссылочным полем на узел. Разница в размере объектов зависит от ширины ссылки и выравнивания. Подробнее в [Q30](#q30).

**Когда нужен doubly:**
- Удаление узла за `O(1)` при наличии ссылки на него (LRU cache, `LinkedHashMap` с `accessOrder=true`)
- Двунаправленный обход (именно поэтому Java `LinkedList` — doubly: он реализует `Deque` и `descendingIterator()`)
- Browser history (переходы back/forward)

**Когда хватает singly:** обход всегда односторонний и важен каждый байт:
- Стек/очередь
- Сложение чисел в порядке цифр
- Цепочки в хеш-таблице (chaining)


<a id="q2"></a>

## Q2. Чем LinkedList отличается от ArrayList в Java?

`ArrayList` хранит ссылки в массиве и читает элемент по индексу за `O(1)`. `LinkedList` хранит цепочку узлов. Доступ по индексу занимает до `O(n)`, вставка в начало занимает `O(1)`. На практике важны стоимость поиска позиции и локальность данных.

| Операция | ArrayList | LinkedList |
|----------|-----------|------------|
| `get(i)` | `O(1)` | `O(n)` (или `O(min(i, n-i))` с оптимизацией) |
| `add(e)` (в конец) | `O(1)` амортиз. | `O(1)` |
| `add(0, e)` (в начало) | `O(n)` | `O(1)` |
| `remove(i)` | `O(n)` | `O(n)` (поиск) + `O(1)` (удаление) |
| Служебная память | Массив ссылок на всю ёмкость | Объект `Node` с тремя ссылками (`prev`, `next`, `item`) на элемент |
| Локальность ссылок при обходе | Ссылки лежат подряд | Зависит от размещения узлов в куче |

```java
LinkedList<Integer> queue = new LinkedList<>();
queue.offer(1);
queue.offer(2);
queue.poll();

Deque<Integer> deque = new ArrayDeque<>();
```

**Подводный камень.** При обходе `LinkedList` адрес следующего узла становится известен после чтения ссылки из текущего. Если узлы разбросаны по куче, зависимые чтения могут давать больше промахов кэша CPU. В массиве ссылок следующая ячейка расположена рядом, хотя сами объекты элементов тоже могут находиться в разных местах.

Для операций на концах полезно сравнить `ArrayDeque` и `LinkedList` с учётом нагрузки и объёма аллокаций. У `LinkedList` позиционированный итератор может удалить текущий узел без сдвига элементов. [OpenJDK 26, LinkedList](https://github.com/openjdk/jdk/blob/jdk-26%2B35/src/java.base/share/classes/java/util/LinkedList.java#L922-L932)

Подробнее — в [Java Collections](../../programming-languages/java/java-collections-interview.md).


<a id="q3"></a>

## Q3. Что такое sentinel/dummy node и зачем он нужен?

```text
Односвязные списки для трёх независимых запусков:
A: 4 → 2 → 4 → 7 → null
B: 2 → 4 → 7 → null
C: пустой список
Удалите все вхождения 4. Как провести одну и ту же операцию у головы и внутри списка?
```

**Dummy/sentinel node** — фиктивный узел перед `head`. Упрощает код, убирая edge case «пустой список или удаление head».

```java
ListNode removeElements(ListNode head, int val) {
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode curr = dummy;

    while (curr.next != null) {
        if (curr.next.val == val) {
            curr.next = curr.next.next;
        } else {
            curr = curr.next;
        }
    }
    return dummy.next; // возвращаем настоящий head
}
```

**В чём польза.** Удаление обычного узла единообразно: `prev.next = curr.next`. Но у `head` нет предшественника, поэтому без dummy его пришлось бы обрабатывать отдельной веткой `if`. Dummy даёт `head` фиктивного предшественника — и весь цикл становится одинаковым для всех узлов, включая первый.

**Эмпирическое правило:** как только в задаче может меняться сам `head` (удаление, вставка в начало, реверс участка), заводи dummy node — это убирает большинство граничных случаев и багов.


<a id="q4"></a>

## Q4. Как реализовать circular linked list?

```text
Исходный порядок обхода кольца: A, B, C. Обход начинается с A.
Добавьте D в конец этого порядка, затем выполните ровно один круг.
Отдельно рассмотрите первое добавление D в пустой список.
```

В **circular** списке последний узел замыкается на первый: `tail.next = head` вместо `null`. Обход никогда не упирается в конец — список зациклен. Применяется там, где элементы перебираются по кругу: round-robin шедулеры, циклическая смена игроков, плееры с repeat.

```java
class CircularList<T> {
    private Node<T> tail; // храним только tail для O(1) добавления

    void add(T value) {
        Node<T> node = new Node<>(value);
        if (tail == null) {
            node.next = node;
        } else {
            node.next = tail.next; // новый указывает на head
            tail.next = node;
        }
        tail = node;
    }

    void traverse() {
        if (tail == null) return;
        Node<T> curr = tail.next; // head
        do {
            System.out.println(curr.value);
            curr = curr.next;
        } while (curr != tail.next);
    }
}
```

**Почему храним `tail`, а не `head`.** В circular-списке `head` всегда доступен как `tail.next`, а вот `tail` через `head` пришлось бы искать за `O(n)`. Поэтому, держа единственный указатель на `tail`, мы получаем `O(1)` и для `addFirst`, и для `addLast` — обе операции вставляют узел в одно и то же место (между `tail` и `head`), отличаясь лишь тем, сдвигаем ли мы `tail`.


<a id="q5"></a>

## Q5. Как добавить узел в начало/конец/середину?

```text
Исходный односвязный список: 10 → 20 → 30 → null.
Доступны head и tail. Для каждого из трёх независимых запусков вставьте 15:
в начало, в конец или по индексу 1 (отсчёт с 0).
```

Стоимость вставки зависит от того, есть ли уже ссылка на нужное место. В начало — всегда `O(1)`. В конец — `O(1)`, если храним `tail`, иначе `O(n)`. По индексу — `O(n)`, потому что до позиции надо дойти пешком.

```java
class SinglyLinkedList<T> {
    Node<T> head, tail;

    // Добавление в начало — O(1)
    void addFirst(T value) {
        Node<T> node = new Node<>(value);
        node.next = head;
        head = node;
        if (tail == null) tail = node;
    }

    // Добавление в конец — O(1) при наличии tail
    void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
    }

    // Добавление по позиции — O(n)
    void addAt(int index, T value) {
        if (index < 0) throw new IndexOutOfBoundsException(index);
        if (index == 0) { addFirst(value); return; }
        Node<T> curr = head;
        for (int i = 0; i < index - 1 && curr != null; i++) {
            curr = curr.next;
        }
        if (curr == null) throw new IndexOutOfBoundsException();
        Node<T> node = new Node<>(value);
        node.next = curr.next;
        curr.next = node;
        if (node.next == null) tail = node;
    }
}
```

**Подводный камень.** Без указателя `tail` каждый `addLast` дегенерирует в `O(n)` — приходится каждый раз пробегать список до конца. Поэтому реальные реализации (включая Java `LinkedList`) хранят оба конца: `head` для вставок в начало, `tail` для вставок в конец.


<a id="q6"></a>

## Q6. Как удалить все узлы с заданным значением за один проход?

```text
Односвязный список: 7 → 7 → 2 → 7 → 7 → 3 → 7 → null.
Удаляемое значение: 7. За один проход нужно убрать все его вхождения.
```

Идём по списку и, найдя узел с нужным значением, перекидываем ссылку через него: `prev.next = curr.next`. Dummy node избавляет от отдельной обработки удаления `head`. Ниже два варианта — удалить только первое вхождение и удалить все.

```java
ListNode removeFirst(ListNode head, int val) {
    ListNode dummy = new ListNode(0, head);
    ListNode curr = dummy;
    while (curr.next != null) {
        if (curr.next.val == val) {
            curr.next = curr.next.next;
            return dummy.next; // удалили первое вхождение
        }
        curr = curr.next;
    }
    return dummy.next;
}

// Удалить ВСЕ вхождения
ListNode removeAll(ListNode head, int val) {
    ListNode dummy = new ListNode(0, head);
    ListNode curr = dummy;
    while (curr.next != null) {
        if (curr.next.val == val) curr.next = curr.next.next;
        else                       curr = curr.next;
    }
    return dummy.next;
}
```

`O(n)` время, `O(1)` память. Ключевая деталь в `removeAll`: при удалении узла мы **не** двигаем `curr` дальше, иначе пропустим подряд идущие дубликаты.


<a id="q7"></a>

## Q7. Как убрать значение не-хвостового узла, имея только ссылку на него и не имея head?

```text
Внешний наблюдатель видит цепочку A(7) → B(7) → C(9) → D(4) → null.
Метод получает только ссылку на объект B. Ссылки на B и C также есть у наблюдателя.
Уберите значение с позиции B из последовательности значений. Что изменится в цепочке и что увидят внешние ссылки?
```

Прямого предшественника здесь нет, поэтому сам переданный объект из цепочки удалить нельзя. Для **не-хвостового** узла можно скопировать значение следующего и удалить следующий узел. Список значений изменится как требуется, но внешняя ссылка на переданный объект увидит новое значение.

```java
void deleteNode(ListNode node) {
    if (node == null || node.next == null) return; // не работает для tail
    node.val = node.next.val;
    node.next = node.next.next;
}
```

**Что увидит наблюдатель.** Убираем одно вхождение `7` на позиции B. В цепочке остаётся A со значением `7`. Объект B остаётся в цепочке, но теперь хранит `9`. Объект C отсоединён от цепочки. Ссылка наблюдателя на C по-прежнему указывает на тот же объект со значением `9`.

**Ограничение:** не работает для последнего узла — у него нет `next`, значение которого можно скопировать. Поэтому в таких задачах обычно явно гарантируется, что удаляемый узел не последний.

`O(1)` время. Без этого трюка пришлось бы искать предшественника с начала — `O(n)`.


<a id="q8"></a>

## Q8. Реверс связного списка — итеративный и рекурсивный?

```text
Исходный список: 1 → 2 → 3 → null. Доступна ссылка на первый узел.
Разверните связи next, переиспользуя существующие узлы.
```

```mermaid
graph LR
    A[1] --> B[2] --> C[3] --> End[null]
```

Реверс — это разворот всех ссылок `next` в обратную сторону за один проход. Идём по списку, держа три указателя: `prev` (уже развёрнутая часть), `curr` (текущий узел) и `next` (чтобы не потерять хвост, пока перевешиваем ссылку). На каждом шаге `curr.next` указываем на `prev`.

```java
// Итеративный — O(n) время, O(1) память
ListNode reverse(ListNode head) {
    ListNode prev = null, curr = head;
    while (curr != null) {
        ListNode next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }
    return prev; // новый head
}

// Рекурсивный — O(n) время и стек
ListNode reverseRecursive(ListNode head) {
    if (head == null || head.next == null) return head;
    ListNode newHead = reverseRecursive(head.next);
    head.next.next = head;  // следующий теперь указывает на нас
    head.next = null;       // обнуляем нашу старую ссылку
    return newHead;
}
```

```mermaid
graph LR
    subgraph "До"
        A1[1] --> A2[2] --> A3[3] --> A4[null]
    end
    subgraph "После"
        B3[3] --> B2[2] --> B1[1] --> B4[null]
    end
```

**Компромисс.** Рекурсия оставляет в стеке до `O(n)` активных вызовов. Если места не хватит, JVM выбросит `StackOverflowError`. Единого порога в узлах нет. Глубина зависит от доступного стека потока и размера кадра вызова. Итеративный вариант использует `O(1)` дополнительной памяти.


<a id="q9"></a>

## Q9. Как развернуть участок списка между m и n за один проход?

```text
Список: 1 → 2 → 3 → 4 → 5 → null, m = 2, n = 4.
Позиции считаются от 1, обе границы включены: 1 ≤ m ≤ n ≤ длина списка.
```

Разворачиваем только участок `[m, n]`, не трогая остальное. Сначала доходим до узла перед началом участка (`prev`), затем `n - m` раз применяем приём «головной вставки»: каждый следующий узел вынимаем и подсовываем сразу после `prev`. Так участок разворачивается за один проход, без отдельного реверса и сшивания.

```java
ListNode reverseBetween(ListNode head, int m, int n) {
    ListNode dummy = new ListNode(0, head);
    ListNode prev = dummy;

    // Шаг 1: дошли до позиции m-1
    for (int i = 0; i < m - 1; i++) prev = prev.next;

    // Шаг 2: реверсим n-m+1 узлов между prev и after
    ListNode curr = prev.next;
    for (int i = 0; i < n - m; i++) {
        ListNode next = curr.next;
        curr.next = next.next;
        next.next = prev.next;
        prev.next = next;
    }
    return dummy.next;
}
```

Один проход, `O(n)` время, `O(1)` память. Dummy node нужен на случай `m = 1` — когда разворачиваемый участок включает сам `head`.


<a id="q10"></a>

## Q10. Реверс группами по K элементов?

```text
Список: 1 → 2 → 3 → 4 → 5 → 6 → 7 → 8 → null. Размер группы k = 3, k > 0.
Группы идут от головы. Если оставшихся узлов меньше k, сохраните их порядок.
```

Разбиваем список на группы по `k` узлов и разворачиваем каждую целиком; неполный «хвост» (меньше `k` узлов) оставляем как есть. Сначала проверяем, что впереди есть `k` узлов, потом разворачиваем их обычным итеративным реверсом, а оставшуюся часть обрабатываем рекурсивно и пришиваем.

```java
ListNode reverseKGroup(ListNode head, int k) {
    // Проверяем, есть ли k элементов
    ListNode curr = head;
    for (int i = 0; i < k; i++) {
        if (curr == null) return head; // меньше k — оставляем как есть
        curr = curr.next;
    }

    // Реверсим первые k
    ListNode prev = null, c = head;
    for (int i = 0; i < k; i++) {
        ListNode next = c.next;
        c.next = prev;
        prev = c;
        c = next;
    }

    // head теперь хвост первой группы — рекурсивно соединяем со следующей
    head.next = reverseKGroup(c, k);
    return prev;
}
```

На этих данных результат `3 → 2 → 1 → 6 → 5 → 4 → 7 → 8`. Последние два узла сохраняют порядок.

**Компромисс.** `O(n)` время; рекурсия добавляет `O(n/k)` стека (по одному фрейму на группу). Полностью итеративная версия даёт `O(1)` памяти, но заметно сложнее — на собеседовании рекурсивная читается легче, и её достаточно, если не оговорено ограничение по памяти.


<a id="q11"></a>

## Q11. Swap pairs — обмен смежных пар?

```text
A(4) → B(4) → C(8) → D(9) → E(2) → null.
Буквы обозначают ID объектов. Меняйте местами узлы в непересекающихся парах от головы.
Значения узлов и позицию непарного последнего узла менять нельзя.
```

Меняем местами соседние узлы: `1→2→3→4` превращается в `2→1→4→3`. Это частный случай `reverseKGroup` при `k = 2`, поэтому достаточно простого итеративного прохода с dummy node, без рекурсии.

```java
ListNode swapPairs(ListNode head) {
    ListNode dummy = new ListNode(0, head);
    ListNode prev = dummy;

    while (prev.next != null && prev.next.next != null) {
        ListNode first = prev.next;
        ListNode second = first.next;
        // меняем местами
        first.next = second.next;
        second.next = first;
        prev.next = second;
        // двигаемся вперёд
        prev = first;
    }
    return dummy.next;
}
```

`O(n)` время, `O(1)` память. На каждой итерации перевешиваем три ссылки и сдвигаем `prev` через оба обменянных узла.


<a id="q12"></a>

## Q12. Floyd's cycle detection — есть ли цикл?

```text
A.next = B, B.next = C, C.next = D, D.next = E, E.next = C.
Оба указателя начинают с A. За шаг первый проходит одно ребро next, второй два.
По каким наблюдениям алгоритм определяет наличие цикла?
```

**Алгоритм Флойда (tortoise and hare):** два указателя, slow двигается на 1, fast на 2. Если есть цикл — они встретятся.

```java
boolean hasCycle(ListNode head) {
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) return true;
    }
    return false;
}
```

**Почему работает.** В цикле длины `L` за полный шаг `fast` проходит на одно ребро больше, чем `slow`. Когда оба внутри цикла, они встретятся не позднее чем через `L` шагов. В примере после полных шагов получаем пары `(B, C)`, `(C, E)`, `(D, D)`. Без цикла обход заканчивается, когда `fast == null` или `fast.next == null`. Для `A → B → C → null` после первого шага `fast` остаётся на `C`, а для `A → B → null` сам `fast` становится `null`.

**Компромисс.** Альтернатива — складывать пройденные узлы в `HashSet<ListNode>` и ловить повтор: тоже `O(n)` время, но `O(n)` память. Преимущество Floyd — `O(1)` память при той же скорости.

`O(n)` время, `O(1)` память.


<a id="q13"></a>

## Q13. Где начинается цикл?

```text
A.next = B, B.next = C, C.next = D, D.next = E, E.next = C.
Указатели Флойда стартовали с A. Сейчас оба находятся в D.
Как из этой точки найти первый узел цикла относительно головы A?
```

Сначала находим точку встречи алгоритмом Флойда (Q12). Затем один указатель возвращаем в `head`, второй оставляем в точке встречи и двигаем оба со скоростью 1 — они встретятся ровно в начале цикла.

```java
ListNode detectCycle(ListNode head) {
    ListNode slow = head, fast = head;

    // Фаза 1: проверка цикла
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) {
            // Фаза 2: ищем начало
            ListNode start = head;
            while (start != slow) {
                start = start.next;
                slow = slow.next;
            }
            return start;
        }
    }
    return null;
}
```

**Почему работает:** пусть `μ` — длина «хвоста» до цикла, `λ` — длина цикла. Когда они встречаются, slow прошёл `t` шагов, где `t ≥ μ` и `(t - μ) mod λ = k`, fast — `2t` шагов. Разница `t` кратна `λ`, потому что оба пришли в один узел цикла. Поэтому `(μ + k) mod λ = 0`. За `μ` шагов указатель из головы дойдёт до начала цикла, а указатель из места встречи сместится по циклу на `μ` и окажется там же.

`O(n)` время, `O(1)` память.


<a id="q14"></a>

## Q14. Найти middle node?

```text
A → B → C → D → E → F → null.
При чётной длине требуется вернуть второй из двух центральных узлов.
Длина заранее неизвестна, доступна только ссылка на голову.
```

Тот же приём «черепаха и заяц», но без цикла: fast идёт вдвое быстрее slow. Когда fast достигнет конца, slow окажется ровно посередине — он прошёл половину пути. Главное преимущество — один проход без предварительного подсчёта длины списка.

```java
ListNode middleNode(ListNode head) {
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
}
```

**Граничный случай.** При чётной длине эта версия возвращает второй центр. Чтобы получить первый, например для разбиения в Merge Sort, используйте `while (fast != null && fast.next != null && fast.next.next != null)`. Проверка `fast != null` позволяет вернуть `null` на пустом входе.

`O(n)` время, `O(1)` память. Тот же приём — основа Merge Sort на linked list (Q19).


<a id="q15"></a>

## Q15. Удалить N-ый узел с конца?

```text
Список: A → B → C → D → null. Удалите n-й узел с конца за один проход.
Проверьте два независимых запуска с n = 2 и n = 4.
Счёт с конца начинается с 1. Гарантируется 1 ≤ n ≤ длина списка.
```

**Один проход с двумя указателями.** Стартуем с `dummy` перед головой. Сначала сдвигаем `fast` на `n+1` шаг, затем двигаем оба указателя, пока `fast` не станет `null`.

```java
ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode dummy = new ListNode(0, head);
    ListNode slow = dummy, fast = dummy;

    // fast уходит на n+1 шагов вперёд
    for (int i = 0; i <= n; i++) fast = fast.next;

    // Двигаем оба, пока fast не дойдёт до конца
    while (fast != null) {
        slow = slow.next;
        fast = fast.next;
    }

    // slow указывает на узел перед удаляемым
    slow.next = slow.next.next;
    return dummy.next;
}
```

**Почему `n+1` шагов.** Между fast и slow держим зазор в `n+1` узлов. Когда fast дойдёт до `null` (за концом), slow остановится на узле **перед** удаляемым — именно его предшественник нужен, чтобы перекинуть ссылку `slow.next = slow.next.next`. Из-за dummy зазор отсчитывается от него, поэтому удаление самого `head` (когда `n` равно длине списка) обрабатывается без отдельной ветки.

Один проход, `O(n)` время, `O(1)` память.


<a id="q16"></a>

## Q16. Как найти пересечение двух списков без подсчёта длин и с O(1) памяти?

```text
Запуск 1. A: A1 → A2 → C1 → C2 → null. B: B1 → B2 → B3 → C1 → C2 → null.
C1 и C2 обозначают одни и те же объекты в обоих списках.
Запуск 2. A: X1 → null. B: Y1 → null. X1 и Y1 являются разными объектами.
Выберите алгоритм, который для любых двух ацикличных списков без подсчёта длин
и с O(1) дополнительной памяти возвращает первый общий по ссылке узел
или null, если общих узлов нет. Укажите результаты обоих запусков.
```

Два указателя идут по своим спискам и после достижения `null` переходят на голову другого списка. Так разница в длинах компенсируется без отдельного подсчёта.

```java
ListNode getIntersection(ListNode a, ListNode b) {
    if (a == null || b == null) return null;
    ListNode pA = a, pB = b;

    while (pA != pB) {
        pA = (pA == null) ? b : pA.next;
        pB = (pB == null) ? a : pB.next;
    }
    return pA; // null если нет пересечения, или узел пересечения
}
```

При равных длинах указатели встречаются на первом общем узле уже за первый проход. Если общих узлов нет, оба одновременно достигают `null` на этом же проходе, как во втором запуске.

При разных длинах непустых списков обозначим длины отдельных префиксов через `a` и `b`, длину общего хвоста через `c`. До встречи каждый проходит свой список и чужой префикс. Это `a + b + c` переходов по `next` и один переход с `null` на другую голову. При `c = 0` оба обходят оба списка и одновременно оказываются на `null`. Пустой вход обрабатывает первая проверка.

Первый запуск возвращает `C1`, второй возвращает `null`. Если перенаправлять указатели сразу с последнего узла на другую голову, во втором запуске они будут бесконечно меняться местами, так и не достигнув `null`.

`O(m + n)` время, `O(1)` память.


<a id="q17"></a>

## Q17. Как слить два отсортированных списка без копирования узлов?

```text
Первый список: 1 → 4 → 8 → null. Второй: 2 → 3 → 6 → 9 → null.
Цепочки не делят узлы. Результат должен идти по неубыванию и состоять из исходных узлов.
```

Идём по обоим спискам сразу и на каждом шаге прицепляем к результату меньший из текущих узлов. Когда один список кончился, остаток второго (уже отсортированный) пришиваем целиком. Узлы не копируем — переиспользуем существующие, поэтому память `O(1)`.

```java
ListNode mergeTwoLists(ListNode l1, ListNode l2) {
    ListNode dummy = new ListNode(0);
    ListNode curr = dummy;

    while (l1 != null && l2 != null) {
        if (l1.val <= l2.val) {
            curr.next = l1;
            l1 = l1.next;
        } else {
            curr.next = l2;
            l2 = l2.next;
        }
        curr = curr.next;
    }
    curr.next = (l1 != null) ? l1 : l2; // прицепляем хвост
    return dummy.next;
}
```

`O(n + m)` время, `O(1)` память. Dummy node избавляет от обработки пустого результата и выбора первого узла.


<a id="q18"></a>

## Q18. Слияние K отсортированных списков?

```text
L1: 1 → 6 → null. L2: пустой. L3: 2 → 4 → 7 → null. L4: 2 → 5 → null.
Цепочки не делят узлы. Слейте их по неубыванию, переиспользуя существующие узлы.
Оба узла со значением 2 входят в результат, их взаимный порядок произвольный.
Выберите способ слияния и назовите границы времени
и дополнительной памяти через k и N. Здесь k ≥ 1 задаёт число слотов,
включая пустые, а N задаёт общее число узлов и может быть равен нулю.
```

Последовательное попарное слияние может занять `O(k + N·k)`, поскольку уже собранная цепочка участвует в нескольких слияниях. С минимальной кучей на каждом шаге берём наименьшую из текущих голов.

**Через PriorityQueue (min-heap).** Время `O(k + N log(k+1))`. Вначале просматриваем все `k` слотов, даже если каждый пуст. Каждый из `N` узлов вставляется и извлекается один раз, а куча удерживает максимум одну голову от списка. Дополнительная память `O(k)`, включая кучу и один служебный узел. [Java SE 26, PriorityQueue](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/PriorityQueue.html)

```java
ListNode mergeKLists(ListNode[] lists) {
    PriorityQueue<ListNode> pq = new PriorityQueue<>(
        Comparator.comparingInt(n -> n.val)
    );
    for (ListNode head : lists) {
        if (head != null) pq.offer(head);
    }

    ListNode dummy = new ListNode(0);
    ListNode curr = dummy;
    while (!pq.isEmpty()) {
        ListNode node = pq.poll();
        curr.next = node;
        curr = node;
        if (node.next != null) pq.offer(node.next);
    }
    return dummy.next;
}
```

**Альтернатива через Divide and Conquer.** Сливаем списки попарно по уровням (`k → k/2 → k/4 → …`), используя `mergeTwoLists` из Q17. При обходе всех слотов работа с ними суммарно занимает `O(k)`, а каждый узел участвует не более чем в `ceil(log₂ k)` слияниях. Получаем ту же верхнюю границу `O(k + N log(k+1))`. Практическая разница зависит от длин списков и стоимости операций с кучей.


<a id="q19"></a>

## Q19. Merge Sort на связном списке?

```text
Вход: A(4) → B(2) → C(4) → D(1) → E(2) → null.
Буквы обозначают ID узлов, в скобках записаны ключи. Нужна сортировка по неубыванию.
Узлы с равными ключами должны сохранить исходный взаимный порядок.
```

Merge Sort на связном списке даёт `O(n log n)` времени при сбалансированном разбиении и `O(log n)` памяти на стек рекурсии. Делим список пополам через slow/fast из Q14, сортируем половины и сливаем их через `mergeTwoLists` из Q17. При равных ключах сначала берём узел из левой половины, чтобы сохранить исходный порядок.

```java
ListNode sortList(ListNode head) {
    if (head == null || head.next == null) return head;

    // 1. Найти середину и разделить
    ListNode slow = head, fast = head, prev = null;
    while (fast != null && fast.next != null) {
        prev = slow;
        slow = slow.next;
        fast = fast.next.next;
    }
    prev.next = null; // разрываем

    // 2. Рекурсивно отсортировать половины
    ListNode left = sortList(head);
    ListNode right = sortList(slow);

    // 3. Слияние
    return mergeTwoLists(left, right);
}
```

Слияние из Q17 при равных ключах берёт узел из левой половины. Она содержит более ранние узлы исходной цепочки, поэтому стабильность сохраняется.

**Quick Sort на списке.** Случайный доступ ему не обязателен. Можно взять первый узел как pivot и одним проходом дописывать узлы в цепочки со значениями `<`, `=` и `>` pivot. Неудачный выбор pivot может давать несбалансированные разбиения и `O(n²)` времени. Merge Sort со сбалансированным разбиением и стабильным слиянием обеспечивает нужный порядок и границу `O(n log n)`.


<a id="q20"></a>

## Q20. Как сложить числа произвольной длины, если младший разряд в голове списка?

```text
L1: 9 → 9 → 9 → null. L2: 1 → null.
В каждом узле одна десятичная цифра. Голова хранит младший разряд.
Верните сумму в том же формате, включая старший разряд, если после последней пары остался перенос.
```

Цифры хранятся в обратном порядке (младший разряд — в `head`), поэтому складывать можно «в столбик» сразу при проходе, аккуратно перенося carry в следующий разряд. Обратный порядок здесь удобен: head обоих списков — это единицы, и идти можно слева направо без реверса.

Пример: `2 → 4 → 3` = 342, `5 → 6 → 4` = 465. Результат: `7 → 0 → 8` = 807.

```java
ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ListNode dummy = new ListNode(0);
    ListNode curr = dummy;
    int carry = 0;

    while (l1 != null || l2 != null || carry != 0) {
        int sum = carry;
        if (l1 != null) { sum += l1.val; l1 = l1.next; }
        if (l2 != null) { sum += l2.val; l2 = l2.next; }
        carry = sum / 10;
        curr.next = new ListNode(sum % 10);
        curr = curr.next;
    }
    return dummy.next;
}
```

`O(max(n, m))` время. Условие цикла `|| carry != 0` важно: оно дописывает финальный перенос (например, `5 + 5 = 0`, carry `1` → новый узел `1`). Если бы цифры шли в **прямом** порядке, пришлось бы сначала реверсировать списки либо складывать через два стека.


<a id="q21"></a>

## Q21. Как проверить палиндром односвязного списка с O(1) дополнительной памяти?

```text
Два независимых входа: 1 → 2 → 3 → 2 → 1 → null и 1 → 2 → 3 → 4 → null.
Проверьте, читаются ли значения одинаково в обе стороны.
Разрешено временно менять next. После любой проверки исходные связи должны быть восстановлены.
```

В односвязном списке нельзя идти назад, поэтому сравнить «с краёв к центру» напрямую не получится. Решение в три шага за `O(1)` памяти: найти середину (slow/fast), развернуть вторую половину и пройти две половины навстречу, сравнивая значения.

```java
boolean isPalindrome(ListNode head) {
    if (head == null || head.next == null) return true;

    // 1. Найти середину
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    // 2. Реверсировать вторую половину
    ListNode reversedHalf = reverse(slow);
    ListNode second = reversedHalf;

    // 3. Сравнить две половины
    ListNode first = head;
    boolean palindrome = true;
    while (second != null) {
        if (first.val != second.val) {
            palindrome = false;
            break;
        }
        first = first.next;
        second = second.next;
    }
    reverse(reversedHalf);
    return palindrome;
}

ListNode reverse(ListNode head) {
    ListNode prev = null, curr = head;
    while (curr != null) {
        ListNode next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }
    return prev;
}
```

**Компромисс.** `O(n)` время, `O(1)` память. Проще скопировать значения в `ArrayList` и сравнить с двух концов — но это уже `O(n)` памяти. Разворот временно меняет связи. Перед возвратом результата код разворачивает половину обратно, даже если обнаружено несовпадение. Связь с узлом `slow` из первой части сохраняется, поэтому отдельное присоединение не нужно.


<a id="q22"></a>

## Q22. Удалить дубликаты из отсортированного списка?

```text
Для двух независимых запусков дан отсортированный список:
1 → 1 → 1 → 2 → 3 → 3 → 4 → null.
A. Оставьте по одному узлу на каждое значение.
B. Оставьте лишь значения, которые встретились ровно один раз.
```

Раз список отсортирован, все дубликаты идут подряд — достаточно одного прохода, сравнивая соседей. Ниже два варианта: оставить по одному экземпляру каждого значения (LeetCode 83) и удалить все значения, у которых были дубликаты, целиком (LeetCode 82).

```java
ListNode deleteDuplicates(ListNode head) {
    ListNode curr = head;
    while (curr != null && curr.next != null) {
        if (curr.val == curr.next.val) {
            curr.next = curr.next.next;
        } else {
            curr = curr.next;
        }
    }
    return head;
}

// Удалить ВСЕ дубликаты (LeetCode 82) — оставить только уникальные
ListNode deleteDuplicatesAll(ListNode head) {
    ListNode dummy = new ListNode(0, head);
    ListNode prev = dummy;
    while (head != null) {
        if (head.next != null && head.val == head.next.val) {
            while (head.next != null && head.val == head.next.val) head = head.next;
            prev.next = head.next;
        } else {
            prev = prev.next;
        }
        head = head.next;
    }
    return dummy.next;
}
```

На этом входе режим A возвращает `1 → 2 → 3 → 4`, режим B возвращает `2 → 4`. Во втором режиме весь блок из трёх единиц удаляется за один проход по серии.

`O(n)` время, `O(1)` память. Первый вариант обходится без dummy (head никогда не удаляется), второму он нужен — там может выпасть и сам `head`.


<a id="q23"></a>

## Q23. Как стабильно разделить список вокруг X, сохранив порядок узлов?

```text
A(3) → B(1) → C(2) → D(3) → F(4) → E(0) → null. X = 3.
Сначала должны идти узлы со значениями < X, затем узлы со значениями ≥ X.
Относительный порядок в каждой группе сохраняется.
```

Перераспределяем узлы так, чтобы все со значением `< x` шли до всех со значением `>= x`, сохраняя их исходный относительный порядок. Приём — два вспомогательных списка (`before` и `after`): раскладываем узлы по ним за один проход, затем сшиваем `before → after`.

```java
ListNode partition(ListNode head, int x) {
    ListNode beforeDummy = new ListNode(0), afterDummy = new ListNode(0);
    ListNode before = beforeDummy, after = afterDummy;

    while (head != null) {
        if (head.val < x) {
            before.next = head;
            before = before.next;
        } else {
            after.next = head;
            after = after.next;
        }
        head = head.next;
    }
    after.next = null;
    before.next = afterDummy.next;
    return beforeDummy.next;
}
```

Два служебных узла упрощают обработку пустой части. На этом входе результат по идентичности узлов: `B → C → E → A → D → F → null`. Без `after.next = null` сохранилась бы старая ссылка `F.next = E` и после сшивания образовался бы цикл. Время `O(n)`, дополнительная память `O(1)`.


<a id="q24"></a>

## Q24. Копирование списка с random pointer?

```text
Узел (значение) | next | random
A (7)           | B    | C
B (7)           | C    | null
C (9)           | null | A
A, B и C обозначают разные объекты. random указывает внутрь списка или равен null.
Нужна независимая копия с той же структурой ссылок.
```

Каждый узел имеет две ссылки — `next` и `random` (указывает на произвольный узел или `null`). Сложность в том, что при копировании `random` оригинала надо указывать на **копию** соответствующего узла, которой в момент клонирования может ещё не быть. Два решения: через `HashMap` (оригинал → копия) за `O(n)` памяти и трюк с interleaving за `O(1)` доп. памяти.

```java
class Node {
    int val;
    Node next, random;
    Node(int val) { this.val = val; }
}

// O(n) время, O(n) память — HashMap
Node copyRandomList(Node head) {
    if (head == null) return null;
    Map<Node, Node> map = new HashMap<>();

    // Первый проход — клонируем узлы
    Node curr = head;
    while (curr != null) {
        map.put(curr, new Node(curr.val));
        curr = curr.next;
    }

    // Второй проход — настраиваем next и random
    curr = head;
    while (curr != null) {
        map.get(curr).next = map.get(curr.next);
        map.get(curr).random = map.get(curr.random);
        curr = curr.next;
    }
    return map.get(head);
}

// O(n) время, O(1) доп. памяти — interleaving
Node copyRandomListO1(Node head) {
    if (head == null) return null;

    // 1. Вставить копии после оригиналов: A → A' → B → B'
    Node curr = head;
    while (curr != null) {
        Node copy = new Node(curr.val);
        copy.next = curr.next;
        curr.next = copy;
        curr = copy.next;
    }

    // 2. Настроить random для копий
    curr = head;
    while (curr != null) {
        if (curr.random != null) curr.next.random = curr.random.next;
        curr = curr.next.next;
    }

    // 3. Разделить два списка
    Node copyHead = head.next;
    curr = head;
    while (curr != null) {
        Node copy = curr.next;
        curr.next = copy.next;
        copy.next = (copy.next != null) ? copy.next.next : null;
        curr = curr.next;
    }
    return copyHead;
}
```

**Идея interleaving-варианта.** Вместо словаря «оригинал → копия» вставляем каждую копию **сразу за её оригиналом** (`A → A' → B → B' → …`). Тогда копия любого узла находится по фиксированному правилу `copy = orig.next`, и `random` копии вычисляется как `orig.random.next` — без всякой `HashMap`. В конце расщепляем переплетённый список на два. Это и даёт `O(1)` дополнительной памяти.


<a id="q25"></a>

## Q25. LRU Cache на основе doubly-linked list?

```text
Два пустых кэша, ёмкость каждого 2. Операции:
put(1, 10), put(2, 20), get(1), put(3, 30).
Один кэш вытесняет по FIFO, другой по LRU. Какой ключ вытеснит каждый?
```

**LRU (Least Recently Used)** при переполнении вытесняет ключ, к которому дольше всего не обращались. `HashMap` хранит ссылки на узлы. Двусвязный список хранит порядок обращений от самого свежего ключа в начале до кандидата на вытеснение в конце.

```java
class LRUCache {
    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(0, 0); // dummy
    private final Node tail = new Node(0, 0); // dummy

    public LRUCache(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be positive");
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;
        Node node = map.get(key);
        moveToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            moveToFront(node);
        } else {
            if (map.size() >= capacity) {
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            Node node = new Node(key, value);
            addToFront(node);
            map.put(key, node);
        }
    }

    private void moveToFront(Node node) { remove(node); addToFront(node); }
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    private void addToFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    private static class Node {
        int key, value;
        Node prev, next;
        Node(int k, int v) { key = k; value = v; }
    }
}
```

В примере FIFO учитывает порядок добавления: чтение ключа `1` не меняет его позиции. При вставке `3` FIFO вытесняет `1`. В LRU чтение обновляет давность обращения к `1`, поэтому вытесняется `2`.

**Стоимость операций.** Если хеши хорошо распределены по корзинам, поиск в `HashMap` занимает в среднем `O(1)`. Вставка нового ключа при таком распределении стоит амортизированно `O(1)`, хотя отдельная вставка может вызвать расширение таблицы за `O(n)`. Перенос уже найденного узла в начало требует постоянного числа изменений `prev` и `next`. В односвязном списке без ссылки на предшественника пришлось бы искать его за `O(n)`. Служебные узлы `head` и `tail` упрощают операции на концах.

**Лайфхак для интервью:** в Java тот же LRU укладывается в **5 строк** через `LinkedHashMap` с `accessOrder = true` и переопределённым `removeEldestEntry` — он внутри устроен ровно так же (hash + doubly-list). См. [Hash Tables](hash-tables-interview.md) и `java.util.LinkedHashMap`.


<a id="q26"></a>

## Q26. Реализовать стек на linked list?

```text
Стек пуст. Выполните push(A), push(B), peek(), pop(), pop(),
затем push(C), peek() и pop(). Какие значения вернут операции чтения
и как выглядит цепочка узлов в промежутках?
```

Стек (LIFO) ложится на singly-list идеально: и `push`, и `pop` работают только с одним концом — вершиной (`top`). Держим указатель на голову списка, вставляем и снимаем узлы только с неё — обе операции `O(1)`, без `tail` и без поиска.

```java
class LinkedStack<T> {
    private Node<T> top;
    private int size;

    void push(T value) {
        Node<T> node = new Node<>(value);
        node.next = top;
        top = node;
        size++;
    }

    T pop() {
        if (top == null) throw new EmptyStackException();
        T value = top.value;
        top = top.next;
        size--;
        return value;
    }

    T peek() {
        if (top == null) throw new EmptyStackException();
        return top.value;
    }

    boolean isEmpty() { return top == null; }
    int size() { return size; }

    private static class Node<T> {
        T value;
        Node<T> next;
        Node(T value) { this.value = value; }
    }
}
```

После двух вставок цепочка имеет вид `B → A`. Вызов `peek()` возвращает `B` без изменения стека. Два `pop()` возвращают `B` и `A`. После `push(C)` оба чтения дают `C`, затем стек пуст.

Здесь операции занимают `O(1)`, а каждый `push` создаёт узел. Для стека без `null` можно выбрать `ArrayDeque`. Он хранит ссылки в массиве и даёт амортизированное `O(1)` для `push` с учётом расширений. При выборе сравните выделение узлов и стоимость роста массива на своей нагрузке.


<a id="q27"></a>

## Q27. Реализовать очередь на linked list?

```text
FIFO-очередь на линейном односвязном списке. У узла есть next, ссылки prev нет.
В пустом состоянии head = tail = null. У последнего узла next = null.
Требуется O(1) на enqueue и dequeue.
Выполните enqueue(A), enqueue(B), dequeue(), dequeue(), enqueue(C), dequeue().
Что вернут извлечения и куда указывают head и tail после каждой операции?
```

В показанной реализации линейного односвязного списка добавляем элементы через `tail` и снимаем через `head`. Обе операции занимают `O(1)`. В кольцевой односвязной очереди достаточно хранить `tail`: у непустой очереди голова доступна как `tail.next`.

```java
class LinkedQueue<T> {
    private Node<T> head, tail;
    private int size;

    void enqueue(T value) {
        Node<T> node = new Node<>(value);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    T dequeue() {
        if (head == null) throw new NoSuchElementException();
        T value = head.value;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return value;
    }

    int size() { return size; }
    boolean isEmpty() { return head == null; }

    private static class Node<T> {
        T value;
        Node<T> next;
        Node(T value) { this.value = value; }
    }
}
```

Без `tail` при вставке в конец линейного односвязного списка пришлось бы искать последний узел за `O(n)`. После снятия последнего узла обнуляем обе ссылки, чтобы следующая вставка заново установила оба конца. Извлечения дают A, B, C. Пары `(head, tail)` после операций: `(A, A)`, `(A, B)`, `(B, B)`, `(null, null)`, `(C, C)`, `(null, null)`.


<a id="q28"></a>

## Q28. Skip list — что это и зачем?

**Skip list** хранит отсортированную цепочку и дополнительные уровни ссылок вперёд. Уровень узла выбирается случайно. Поиск по разреженным верхним уровням занимает ожидаемое `O(log n)` и `O(n)` в худшем случае.

```
Уровень 3: head ─────────────────→ 30 ────────→ null
Уровень 2: head ────→ 10 ────────→ 30 ────────→ null
Уровень 1: head ────→ 10 → 20 ──→ 30 → 40 ──→ null
Уровень 0: head ──→ 5→10→15→20→25→30→35→40 ──→ null
```

**Как работает поиск.** Начинаем с верхнего уровня и идём вправо, пока следующий ключ меньше искомого. Когда двигаться вправо дальше нельзя, спускаемся на уровень ниже с текущей позиции. В типичной реализации уровень нового узла растёт с фиксированной вероятностью, например ½ на каждый следующий уровень. Ожидаемое `O(log n)` для поиска, вставки и удаления следует из вероятностной разреженности уровней. Если все узлы получили только нижний уровень, поиск последнего ключа займёт `O(n)`. [Уильям Пью, Skip Lists](https://15721.courses.cs.cmu.edu/spring2017/papers/07-oltpindexes1/pugh-skiplists-cacm1990.pdf)

**Применение.** В Java есть `ConcurrentSkipListMap`. У Redis `skiplist` используется как одно из представлений sorted set. Небольшие sorted set начиная с Redis 7.0 могут использовать `listpack`. [Redis OBJECT ENCODING](https://redis.io/docs/latest/commands/object-encoding/)

**Сравнение с деревом поиска.** Для ключа `25` на верхнем уровне остаёмся у `head`, на втором доходим до `10`, на первом до `20`. На каждом из этих уровней `30` больше цели. На нулевом уровне проверяем следующую ссылку и находим `25`.

При вставке в skip list обновляют ссылки на уровнях нового узла. В AVL и красно-чёрных деревьях восстановление баланса может потребовать поворотов. Способ синхронизации зависит от реализации. Само наличие поворотов не требует глобальной блокировки.


<a id="q29"></a>

## Q29. Можно ли использовать Binary Search для LinkedList?

```text
В Java SE 26 дан большой LinkedList<Integer>, отсортированный по возрастанию.
Сравните двоичный поиск с вызовом list.get(mid) на каждом шаге и Collections.binarySearch(list, key).
Каковы худшие оценки числа переходов по ссылкам и сравнений ключей?
```

При ручном двоичном поиске через `get(mid)` каждый вызов заново идёт от ближайшего конца списка до индекса `mid`. В худшем случае получается `O(n log n)` переходов и `O(log n)` сравнений. Обычный линейный поиск стоит `O(n)` переходов и до `O(n)` сравнений.

Альтернативы для отсортированных связных списков:
- **Skip List** даёт ожидаемое `O(log n)` для поиска и `O(n)` в худшем случае
- **Tree** — `O(log n)` если сбалансировано
- **Конвертация в массив** — `O(n)` копирование + `O(log n)` поиск

```java
int idx = Collections.binarySearch(linkedList, key);
```

Для большого списка без `RandomAccess` метод `Collections.binarySearch` в Java SE 26 использует поиск с итератором: `O(n)` переходов по ссылкам суммарно и `O(log n)` сравнений. Итератор перемещается от текущей позиции, а расстояния между последовательными серединами уменьшаются по мере сужения диапазона. [Java SE 26 API](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/Collections.html#binarySearch(java.util.List,T))


<a id="q30"></a>

## Q30. Почему LinkedList ест больше памяти, чем ArrayList?

`LinkedList` выделяет отдельный объект `Node` на каждый элемент. В узле три ссылочных поля `item`, `next` и `prev`. `ArrayList` выделяет массив ссылок, и его ёмкость может превышать число элементов.

Для `n` элементов и ёмкости массива `c` сравниваем размер `n` объектов-узлов с размером массива из `c` ссылок. В обоих случаях отдельно учитываем объект коллекции и объекты значений. Если списки указывают на те же `Integer`, стоимость самих объектов одинакова. При подсчёте полного расхода памяти важно, сколько разных объектов значений создано и какие ссылки переиспользуются.

На 64-битном HotSpot размер определяется конфигурацией JVM, в том числе сжатием ссылок, форматом заголовка объекта и выравниванием. Поэтому байты и соотношение размеров имеют смысл для конкретной конфигурации и ёмкости. [OpenJDK 26, поля Node](https://github.com/openjdk/jdk/blob/jdk-26%2B35/src/java.base/share/classes/java/util/LinkedList.java#L922-L932) · [JDK 25, Compact Object Headers](https://www.oracle.com/java/technologies/javase/25all-relnotes.html)

**Локальность.** При обходе массива соседние ссылки лежат рядом. При обходе цепочки чтение следующего узла зависит от ссылки в текущем. Если узлы разбросаны по куче, это может чаще приводить к промахам кэша CPU. Фактическая локальность зависит от размещения объектов и нагрузки.


<a id="q31"></a>

## Q31. Как сравнить LinkedList и ArrayList при локальных правках через итератор?

```text
ArrayList и LinkedList содержат по n элементов. ListIterator в каждом
уже стоит в середине. Через него выполняют серию вставок и удалений
в этой области, без нового поиска позиции. Как сравнить стоимость правок?
```

Для FIFO/LIFO обычно удобен `ArrayDeque`, для случайного доступа — `ArrayList`. `LinkedList` полезен, когда позиция уже найдена итератором и в этом месте часто вставляют или удаляют узлы без сдвига массива. Сравнение зависит от нагрузки и нужного интерфейса.

Реальные случаи для `LinkedList`:
1. **`Iterator.remove()` в середине.** У `LinkedList` итератор уже знает узел и отцепляет его за `O(1)`. У `ArrayList` итератор знает индекс, но удаление сдвигает все последующие элементы, поэтому стоит `O(n)` в середине.
2. **Нужны сразу `List` и `Deque`** — `LinkedList` реализует оба интерфейса, если этого требует контракт
3. **Серия локальных правок через `ListIterator`.** Если позиция уже найдена и между правками достаточно постоянного числа шагов, `r` вставок и удалений в `LinkedList` занимают `Θ(r)`. В `ArrayList` при каждой вставке или удалении сдвигается суффикс. Если его длина при каждой правке равна `Θ(n)`, на сдвиги уйдёт `Θ(rn)`.

```java
// it уже в середине списка из n элементов. Справа есть хотя бы один элемент.
for (int i = 0; i < r; i++) {
    it.add(i);
    it.previous();
    it.remove();
}
```

Здесь `it` имеет тип `ListIterator<Integer>`. После `add` курсор стоит за вставленным элементом. Вызов `previous` возвращает этот элемент, поэтому `remove` удаляет именно его. Каждая итерация восстанавливает исходную позицию и дважды сдвигает одну и ту же половину массива. На конце списка суффикс пуст, и такого преимущества по числу сдвигов у связного списка нет. Начальный поиск середины в `LinkedList` отдельно занимает `Θ(n)`.


<a id="q32"></a>

## Q32. Что такое ConcurrentLinkedQueue?

**`ConcurrentLinkedQueue<T>`** реализует потокобезопасную неблокирующую FIFO-очередь на узлах. OpenJDK использует вариант алгоритма Michael–Scott. В OpenJDK `jdk-26+35` успешный CAS по `next` последнего узла присоединяет новый узел при `offer`. В `poll` успешный CAS по `item` заменяет значение на `null` и логически удаляет элемент. `head` и `tail` помогают начать обход ближе к нужному узлу и могут отставать. [OpenJDK 26, offer и poll](https://github.com/openjdk/jdk/blob/jdk-26%2B35/src/java.base/share/classes/java/util/concurrent/ConcurrentLinkedQueue.java#L337-L388)

```java
// OpenJDK jdk-26+35. Оба потока используют один экземпляр очереди.
ConcurrentLinkedQueue<Integer> queue = new ConcurrentLinkedQueue<>();
// Поток 1:
queue.offer(1);
// Поток 2:
queue.poll();
```

**Плюсы:**
- Для вставки и удаления не требуется захватывать блокировку очереди. При конфликте отдельный поток может повторять попытку несколько раз, пока другие операции продвигаются.

**Минусы:**
- `size()` обходит очередь за `O(n)` и при конкурентных изменениях может вернуть неточный результат. [Java SE 26, ConcurrentLinkedQueue.size](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/util/concurrent/ConcurrentLinkedQueue.html#size())
- Нет блокирующих операций (`take()`, `put()`) — очередь не умеет ждать появления элемента
- Высокое давление на аллокатор: на каждый `offer` создаётся новый узел

**Когда что брать.** Для ожидания элемента используйте блокирующую очередь, например `LinkedBlockingQueue` или `ArrayBlockingQueue`. `ConcurrentLinkedQueue` подходит, если потребитель сам решает, что делать при отсутствии элемента. Пропускная способность зависит от конкуренции, частоты повторных попыток и нагрузки. Подробнее в [Java Concurrency](../../programming-languages/java/java-concurrency-interview.md).


---

## See also

- [Алгоритмы (обзор)](../algorithms-interview.md) — карта алгоритмических тем
- [Массивы и строки](arrays-strings-interview.md) — параллельная категория линейных DS
- [Стеки и очереди](stacks-queues-interview.md) — где linked list — внутренняя реализация
- [Деревья](trees-interview.md) — расширение идеи связной структуры
- [Хеш-таблицы](hash-tables-interview.md) — chained hashing на linked lists
- [Алгоритмы сортировки](../sorting-searching/sorting-algorithms-interview.md) — Merge Sort on linked list
- [Two Pointers](../algorithmic-paradigms/two-pointers-sliding-window-interview.md) — slow/fast применяются здесь
- [Анализ сложности](../complexity/complexity-analysis-interview.md) — амортизированная сложность операций
- [Java Collections](../../programming-languages/java/java-collections-interview.md) — LinkedList vs ArrayList vs ArrayDeque
- [Java Concurrency](../../programming-languages/java/java-concurrency-interview.md) — ConcurrentLinkedQueue, lock-free
- [Графы](graphs-interview.md)
- [Кучи (Heaps)](heaps-interview.md)
