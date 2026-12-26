---
title: "Вопросы на собеседовании: Алгоритмы (обзор)"
description: "Карта раздела `algorithms/`: обзор тем, шаблон ответа на алгоритмические вопросы, выбор Java Collections, ссылки на детальные шпаргалки по структурам данных, парадигмам, сортировкам и поиску"
tags:
  - interview
  - algorithms
  - algorithms-interview
  - overview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Алгоритмы"
  - "обзор"
  - "Algorithms interview overview"
prerequisites: []
next: []
updated: "2026-12-26"
---
# Вопросы на собеседовании: `Алгоритмы (обзор)`

Обзор связывает задачи интервью с четырьмя подразделами. Выбирайте метод по операциям и ограничениям, затем проверяйте его на примере, который отличает его от альтернативы.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Java Collections Framework (Oracle)](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/package-summary.html)
- [Java SE 27. PriorityQueue](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/PriorityQueue.html)
- [Java SE 27. LinkedHashMap](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/LinkedHashMap.html)
- [Java SE 27. ArrayList](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/ArrayList.html)
- [Java SE 27. ArrayDeque](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/ArrayDeque.html)
- [Java SE 27. HashMap](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/HashMap.html)
- [Java SE 27. TreeMap](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/TreeMap.html)
- [Java SE 27. Arrays](https://docs.oracle.com/en/java/javase/27/docs/api/java.base/java/util/Arrays.html)
- [Introduction to Algorithms (Cormen, CLRS)](https://mitpress.mit.edu/9780262046305/introduction-to-algorithms/)
- [Time Complexity of Java Collections – Baeldung](https://www.baeldung.com/java-collections-complexity)
- [LeetCode](https://leetcode.com/) – практика
- [Visualgo](https://visualgo.net/) – визуализация
- [Big O Cheat Sheet](https://www.bigocheatsheet.com/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые принципы**
- [Q1. (!) Какой план ответа на интервью закроет все требования к поиску пары?](#q1)
- [Q2. (!) Что нужно уточнить, чтобы однозначно определить результат для дубликатов?](#q2)
- [Q3. (!) Какой приём найдёт минимальную подходящую скорость за логарифмическое число проверок?](#q3)
- [Q4. (!) Какую структуру описывает массив с отношением родитель–ребёнок?](#q4)

**Сложности на одном экране**
- [Q5. (!) Каковы затраты на peek, poll и contains для двоичной кучи в Java?](#q5)
- [Q6. (!) Какая настройка Java-коллекции реализует вытеснение LRU в этом сценарии?](#q6)
- [Q7. Как изменится объём работы при удвоении размера входа?](#q7)

**Карта раздела**
- [Q8. (!) Какие подразделы карты алгоритмов нужны для двух разных вопросов о сортировке слиянием?](#q8)
- [Q9. Как выстроить первые три занятия под задачу сравнения двух решений Two Sum?](#q9)

**Навигация по шпаргалкам**
- [Q10. (!) Какое понятие из complexity/ объясняет стоимость добавления в конец ArrayList?](#q10)
- [Q11. (!) Какие две структуры из data-structures/ соответствуют этим операциям?](#q11)
- [Q12. (!) Какие свойства из sorting-searching/ нужны для сортировки и поиска границы?](#q12)
- [Q13. (!) Какой приём из algorithmic-paradigms/ поддержит сумму непрерывного окна?](#q13)

**Метатемы**
- [Q14. (!) Чем различаются четыре стратегии решения в этих примерах?](#q14)
- [Q15. Как выбрать алгоритм кратчайших путей при отрицательных весах?](#q15)
- [Q16. (!) Как проверить готовность переносить знакомый алгоритм на новое условие интервью?](#q16)

<a id="q1"></a>

## Q1. (!) Какой план ответа на интервью закроет все требования к поиску пары?

```text
Дан неубывающий массив int, нужна любая пара разных индексов с суммой 10 или
сообщение об отсутствии пары. Интервьюер просит сравнить перебор с линейным решением
при O(1) дополнительной памяти и показать тест, который выявит повторное
использование одной позиции.
```

Уточните контракт и размеры, покажите исходное решение, обоснуйте улучшение и оцените время с памятью. После реализации пройдите обычные и граничные примеры. Здесь перебор пар i < j занимает O(n²). Два указателя на концах дают O(n) без дополнительного массива.

Если сумма мала, с текущим левым элементом не хватит ни одного меньшего правого. Если велика, исключите правый. Сравнивайте пока left < right, складывайте в long. На [5] пары нет, на [5,5] подходят индексы 0 и 1.

<a id="q2"></a>

## Q2. (!) Что нужно уточнить, чтобы однозначно определить результат для дубликатов?

```text
Задача звучит как «верните все пары с суммой 6». На входе [3,3,3]. Перестановка пары
не создаёт новый ответ, использовать один индекс дважды запрещено. Не определено, что
считать разными ответами.
```

По значениям существует одна пара (3,3). По индексам существуют три пары (0,1), (0,2), (1,2). При n тройках только вывод всех индексных пар потребует Θ(n²) времени. Эта разница влияет и на выбор алгоритма.

До реализации проверьте и другие свойства входа.

| Вопрос | Зачем |
|--------|-------|
| Каков размер входа? | Влияет на допустимую сложность. При малом `n` перебор может быть достаточным, при большом нужны более эффективные подходы. Порог зависит от лимита времени |
| Может ли вход быть пустым? | Граничный случай, который чаще всего роняет наивное решение |
| Дубликаты возможны? | Меняет логику (Set vs список, уникальность ответа) |
| Можно ли модифицировать вход? | Выбор между in-place (экономит память) и out-of-place |
| Отсортирован ли? | Может позволить Binary Search или Two Pointers, если условие задачи подходит |
| Тип данных? | `int`, `long`, `float`, объекты с кастомным `equals` – риск переполнения и неверного сравнения |
| Один ответ или все? | Первое совпадение vs полный перебор всех перестановок – разная сложность |
| Худший или средний случай важен? | Меняет выбор алгоритма: Quick Sort быстр в среднем, но время Heap Sort ограничено O(n log n) и в худшем случае |

<a id="q3"></a>

## Q3. (!) Какой приём найдёт минимальную подходящую скорость за логарифмическое число проверок?

```text
Скорости целые от 1 до M включительно. Проверка сообщает только да или нет. Если
скорость подходит, подходят и все большие. Известно, что M подходит. Нужна гарантия
O(log M) проверок в худшем случае при росте M.
```

Бинарный поиск по ответу сохраняет первый подходящий вариант в закрытом диапазоне. При успехе опустите правую границу до mid, иначе поднимите левую до mid+1. Для диапазона 1…8 с порогом 6 проверяются 4, 6 и 5. При совпавших границах получаем 6.

Перебор полезен как контрольная версия. Для ускорения проверьте условие применимости каждого приёма.

| Подход или техника | Когда применять | См. |
|-----------|-----------------|------|
| **Brute force** | Старт для понимания | – |
| **Two Pointers / Sliding Window** | Подмассивы, пары | [Two Pointers](algorithmic-paradigms/two-pointers-sliding-window-interview.md) |
| **Binary Search** | Отсортированное или монотонное | [Searching](sorting-searching/searching-algorithms-interview.md) |
| **DFS / BFS** | Графы, деревья | [Графы](data-structures/graphs-interview.md), [Деревья](data-structures/trees-interview.md) |
| **Recursion / Backtracking** | Перебор вариантов | [Рекурсия](algorithmic-paradigms/recursion-interview.md), [Backtracking](algorithmic-paradigms/backtracking-interview.md) |
| **Divide and Conquer** | Разбиение на подзадачи | [D&C](algorithmic-paradigms/divide-and-conquer-interview.md) |
| **Dynamic Programming** | Перекрывающиеся подзадачи + оптимум | [DP](algorithmic-paradigms/dynamic-programming-interview.md) |
| **Greedy** | Доказана безопасность локального выбора | [Greedy](algorithmic-paradigms/greedy-algorithms-interview.md) |
| **Hashing** | Быстрый lookup | [Хеш-таблицы](data-structures/hash-tables-interview.md) |
| **Heap / PriorityQueue** | Top-K, scheduling | [Кучи](data-structures/heaps-interview.md) |

<a id="q4"></a>

## Q4. (!) Какую структуру описывает массив с отношением родитель–ребёнок?

```text
В массиве [2,5,3,9,6] у позиции i дети находятся по индексам 2i+1 и 2i+2, если они
существуют. После каждого изменения алгоритм восстанавливает условие «родитель не
больше каждого ребёнка». Других требований к порядку нет. Что гарантирует это
правило?
```

Позиции задают полное по уровням бинарное дерево с заполнением последнего уровня слева. В min-heap каждый предок не превосходит потомков, поэтому минимум в корне. Соседи 5 и 3 показывают, что массив целиком не отсортирован.

Массивы, списки, стек и очередь описывают последовательность. В деревьях, графах и префиксном дереве Trie существенны связи. Для доступа по ключу подходят хеш-таблицы. В [Java Collections](../programming-languages/java/java-collections-interview.md) есть ArrayList, LinkedList, ArrayDeque, HashMap, TreeMap и PriorityQueue. Для графа можно собрать списки смежности из коллекций.

<a id="q5"></a>

## Q5. (!) Каковы затраты на peek, poll и contains для двоичной кучи в Java?

```text
OpenJDK 27, PriorityQueue из n разных Integer с естественным порядком, n ≥ 2.
Оцениваем худший случай по числу элементарных действий стандартной реализации.
contains ищет отсутствующий Integer, отличный от null. Сравнение стоит Θ(1). Нужны точные
порядки роста в указанном порядке.
```

Чтение головы через peek занимает Θ(1). При poll последний элемент может спуститься на всю высоту, поэтому худший случай Θ(log n). Для отсутствующего значения contains проходит массив за Θ(n). Перегрузка remove(Object) также требует поиска.

Стоимость основных операций при постоянной цене сравнения или хеширования

| Структура | Доступ | Поиск | Вставка | Удаление | Память |
|-----------|--------|-------|---------|----------|--------|
| `Array` | `O(1)` | `O(n)` | `O(n)` | `O(n)` | `O(n)` |
| `ArrayList` | `O(1)` | `O(n)` | `O(1)` амортиз. в конец | `O(n)` | `O(n)` |
| `LinkedList` | `O(n)` | `O(n)` | `O(1)` при известной позиции итератора | `O(1)` при известной позиции итератора | `O(n)` |
| `ArrayDeque` | – | `O(n)` для contains | `O(1)` амортиз. на краях | `O(1)` с края | `O(n)` |
| `HashMap` | – | `O(1)` в среднем | `O(1)` в среднем | `O(1)` в среднем | `O(n)` |
| `TreeMap` | – | `O(log n)` по ключу | `O(log n)` | `O(log n)` | `O(n)` |
| `PriorityQueue` | – | `O(n)` для произвольного элемента, `peek` – `O(1)` | `O(log n)` амортизированно, `Θ(n)` при расширении | `poll` – `O(log n)` | `O(n)` |
| `Trie` | – | `O(L)` | `O(L)` | `O(L)` | `O(N · L)` |
| `Union-Find` (DSU) | – | `O(α(n))` амортиз. | – | – | `O(n)` |

При вставке в `PriorityQueue` подъём нового элемента занимает `O(log n)`. Если массив заполнен, [OpenJDK 27 сначала расширяет его](https://github.com/openjdk/jdk/blob/jdk-27%2B27/src/java.base/share/classes/java/util/PriorityQueue.java#L274-L313) и копирует `n` ссылок. Например, в очередь вместимостью 3 со значениями `[1, 2, 3]` добавляем `4`. Элемент остаётся на последнем месте, но все три ссылки уже скопированы. Из-за геометрического роста массива на серию из `n` вставок с пустой очереди приходится всего `O(n)` копирований при расширениях. Поэтому `O(log n)` на вставку амортизированно совместимо с `Θ(n)` для отдельного вызова `offer`.

У массива сдвиги предполагают сохранение порядка и свободное место либо копирование. Для LinkedList отдельно учтите поиск позиции. У HashMap нужны хорошее распределение и дешёвые операции с ключом. Расширение таблицы может затронуть все записи. У Trie длина ключа L, число ключей N, переход к ребёнку занимает постоянное время. Для DSU оценка предполагает сжатие путей и объединение по рангу.

<a id="q6"></a>

## Q6. (!) Какая настройка Java-коллекции реализует вытеснение LRU в этом сценарии?

```text
Однопоточный кеш Java SE 27 вмещает два ключа. Используются только put и get. При
добавлении третьего ключа нужно удалить тот, к которому дольше всего не обращались.
Сценарий put(A,1), put(B,2), get(A), put(C,3). Нужны механизм для любой такой
последовательности и удалённый ключ в примере.
```

LinkedHashMap с accessOrder = true переносит успешно прочитанную запись в конец порядка доступа. После чтения A порядок B, A. Вставка C делает B самой старой записью. Переопределите removeEldestEntry с условием size() > 2. Начальная ёмкость сама по себе размер кеша не ограничивает.

```java
Map<String, Integer> cache = new LinkedHashMap<>(4, 0.75f, true) {
    @Override
    protected boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
        return size() > 2;
    }
};
```

| Задача | Коллекция | Причина |
|--------|-----------|---------|
| BFS | `ArrayDeque` как Queue | `O(1)` амортизированно для offer/poll |
| DFS итеративный | `ArrayDeque` как Stack | `O(1)` амортизированно для push/pop |
| Dijkstra, Top-K | `PriorityQueue` | min-heap |
| Подсчёт частот | `HashMap<T, Integer>` | `O(1)` в среднем при хорошем распределении |
| Уникальные элементы | `HashSet` | `O(1)` в среднем при хорошем распределении |
| Sliding window max | `ArrayDeque` как Monotonic Deque | `O(1)` амортизированно для каждого края |
| LRU Cache | `LinkedHashMap(cap, .75f, true)` | порядок доступа и явное вытеснение |
| Range queries (floor, ceiling) | `TreeMap` | `O(log n)` |

Для однопоточных очередей и стеков без null удобен ArrayDeque. LinkedList тоже реализует Deque. Класс Stack наследует Vector. HashMap не гарантирует порядок обхода. Для порядка вставки у LinkedHashMap оставьте обычный режим.

<a id="q7"></a>

## Q7. Как изменится объём работы при удвоении размера входа?

```text
В учебной модели первый алгоритм делает ровно n log₂ n операций, второй ровно n².
Переходим от n = 1024 к n = 2048. Реальная длительность операции неизвестна.
Требуются коэффициенты роста в том же порядке.
```

У первого отношение равно 2048 × 11 / (1024 × 10) = 2,2. У второго квадрат удвоенного размера даёт множитель 4. Это коэффициенты для заданных формул. Одна асимптотическая граница O не определяет точное отношение времён на двух размерах.

Значения в таблице иллюстрируют масштаб функции роста. Для прогноза времени измерьте реализацию на целевых данных и оборудовании.

| Сложность | Название | Пример | Значение функции при n = 1000 |
|-----------|----------|--------|------------------|
| `O(1)` | Константная | `arr[i]`, `HashMap.get()` в среднем | условная единица |
| `O(log n)` | Логарифмическая | `Binary Search`, `TreeMap.get()` | 10 |
| `O(n)` | Линейная | Один проход | 1000 |
| `O(n log n)` | Линейно-логарифмическая | `Merge Sort`, `Quick Sort` в среднем | около 10 000 |
| `O(n²)` | Квадратичная | Перебор всех пар индексов | 1 000 000 |
| `O(2ⁿ)` | Экспоненциальная | Число подмножеств | 10³⁰¹ |
| `O(n!)` | Факториальная | Число перестановок | непригодно |

<a id="q8"></a>

## Q8. (!) Какие подразделы карты алгоритмов нужны для двух разных вопросов о сортировке слиянием?

```text
Время сортировки задано соотношением T(n) = 2T(n/2) + Θ(n), T(1) = Θ(1).
Размер n равен степени двойки. Две соседние половины массива уже стабильно
отсортированы по ключу. В левой половине есть запись A(2), в правой C(2).
При слиянии результат заполняют с начала и сохраняют исходный порядок
записей с одинаковым ключом.
Выберите маршрут по двум подразделам, в котором верны оба вывода.
Первый даёт точную асимптотику T(n), второй указывает порядок A и C после слияния.
```

В complexity/ изучают оценку рекуррентных соотношений. В sorting-searching/ разбирают стабильность сортировок. При равных ключах исходная левая половина предшествовала правой. Выбор слева сохраняет это отношение при стабильной сортировке половин.

Два других подраздела посвящены структурам данных и стратегиям решения. Обзор algorithms-interview.md связывает все четыре части.

```text
algorithms/
├── algorithms-interview.md          ← этот файл (обзор)
├── complexity/
│   └── complexity-analysis-interview.md
├── data-structures/
│   ├── arrays-strings-interview.md
│   ├── linked-lists-interview.md
│   ├── stacks-queues-interview.md
│   ├── trees-interview.md
│   ├── heaps-interview.md
│   ├── hash-tables-interview.md
│   ├── graphs-interview.md
│   └── tries-interview.md
├── sorting-searching/
│   ├── sorting-algorithms-interview.md
│   └── searching-algorithms-interview.md
└── algorithmic-paradigms/
    ├── recursion-interview.md
    ├── divide-and-conquer-interview.md
    ├── dynamic-programming-interview.md
    ├── greedy-algorithms-interview.md
    ├── backtracking-interview.md
    └── two-pointers-sliding-window-interview.md
```

<a id="q9"></a>

## Q9. Как выстроить первые три занятия под задачу сравнения двух решений Two Sum?

```text
К третьему занятию ученик должен сравнить полный перебор на массиве с поиском
дополнения через хеш-таблицу. Выделено по занятию на анализ роста затрат, базовую
реализацию и оптимизацию. Оценки нужно применять уже при написании первой версии,
улучшение должно опираться на готовую базовую версию.
```

Начните с времени и памяти, затем переберите пары разных индексов в массиве. На третьем занятии храните уже встреченные значения и проверяйте дополнение до записи текущего элемента. При хорошем распределении хешей это ожидаемое линейное время и O(n) памяти вместо квадратичного времени и O(1) памяти.

Дальнейший маршрут можно менять по результатам практики.

1. **[Анализ сложности](complexity/complexity-analysis-interview.md)** – оценка роста затрат
2. **[Массивы и строки](data-structures/arrays-strings-interview.md)** – основа большинства задач
3. **[Хеш-таблицы](data-structures/hash-tables-interview.md)** – поиск по ключу
4. **[Two Pointers и Sliding Window](algorithmic-paradigms/two-pointers-sliding-window-interview.md)** – иногда снижают `O(n²)` до `O(n)`, если выполняются условия применения
5. **[Поиск](sorting-searching/searching-algorithms-interview.md)** + **[Сортировка](sorting-searching/sorting-algorithms-interview.md)** – Binary Search
6. **[Рекурсия](algorithmic-paradigms/recursion-interview.md)** – фундамент DFS, DP, Backtracking
7. **[Деревья](data-structures/trees-interview.md)** + **[Графы](data-structures/graphs-interview.md)** – обходы
8. **[Стеки и очереди](data-structures/stacks-queues-interview.md)** + **[Кучи](data-structures/heaps-interview.md)** – поддерживают обходы
9. **[Divide and Conquer](algorithmic-paradigms/divide-and-conquer-interview.md)** + **[DP](algorithmic-paradigms/dynamic-programming-interview.md)** – оптимизация
10. **[Greedy](algorithmic-paradigms/greedy-algorithms-interview.md)** + **[Backtracking](algorithmic-paradigms/backtracking-interview.md)** – выбор стратегии
11. **[Trie и Union-Find](data-structures/tries-interview.md)** – специальные структуры

<a id="q10"></a>

## Q10. (!) Какое понятие из complexity/ объясняет стоимость добавления в конец ArrayList?

```text
Java SE 27. В изначально пустой ArrayList последовательно добавляют n элементов
только в конец. Рост массива иногда требует копировать все прежние ссылки. Для всей
серии API гарантирует O(n) времени. Как назвать оценку одной операции, выведенную из
этой гарантии?
```

Амортизированная стоимость равна O(1). Суммарную верхнюю границу O(n) делят на n операций одной серии. Случайное распределение входов здесь не требуется. Одиночное расширение при размере k может стоить Θ(k).

[Анализ сложности](complexity/complexity-analysis-interview.md) различает верхнюю O, нижнюю Ω и двустороннюю Θ границы. В нём также разбираются пространственная сложность, дерево рекурсии, основная теорема, стоимость Java Collections и влияние коллизий. Поведение конкретного бакета HashMap зависит от реализации и ключей.

<a id="q11"></a>

## Q11. (!) Какие две структуры из data-structures/ соответствуют этим операциям?

```text
Словарь должен проходить по одному ребру на букву общего префикса, не просматривая
все слова. Отдельно нужно объединять группы вершин и проверять равенство их
представителей без удаления связей. Нужны структуры в порядке задач.
```

Для префикса подойдёт Trie. Например, слова cat и car имеют общий путь ca. Для групп используйте Union-Find (DSU). После объединений 1 с 2 и 2 с 3 представители 1 и 3 совпадают. Структура поддерживает связность, а конкретный путь по рёбрам можно найти обходом исходного графа.

Восемь профильных шпаргалок

| Файл | Темы |
|------|------|
| **[Массивы и строки](data-structures/arrays-strings-interview.md)** | Реверс, сдвиг, Kadane, Two Sum, Three Sum, prefix sum, матрица rotate, Dutch National Flag, Move Zeroes, Next Permutation, KMP, Rabin-Karp, palindrome, anagram, immutable String |
| **[Связные списки](data-structures/linked-lists-interview.md)** | Singly/doubly, dummy node, реверс (итер./рек.), Floyd cycle detection, middle node, K-group, merge K sorted, LRU Cache, Skip List, ConcurrentLinkedQueue |
| **[Стеки и очереди](data-structures/stacks-queues-interview.md)** | Stack/Queue/Deque, циклический массив, очередь через 2 стека, MinStack, MaxQueue, monotonic stack/queue, parentheses, RPN, BlockingQueue, ConcurrentLinkedQueue |
| **[Деревья](data-structures/trees-interview.md)** | Binary tree, BST, AVL, Red-Black, B-Tree/B+Tree, обходы (preorder/inorder/postorder/level-order), Morris traversal, LCA, diameter, validate BST, serialize, segment tree, Fenwick |
| **[Кучи](data-structures/heaps-interview.md)** | Min/max-heap, siftUp/siftDown, buildHeap O(n), PriorityQueue, top-K, median in stream, merge K lists, heap sort, Fibonacci heap |
| **[Хеш-таблицы](data-structures/hash-tables-interview.md)** | HashMap внутри, hashCode/equals, load factor, rehashing, treeify, chaining vs open addressing, ConcurrentHashMap, LinkedHashMap, WeakHashMap, consistent hashing, Bloom filter, HashDoS |
| **[Графы](data-structures/graphs-interview.md)** | Adjacency matrix/list, BFS, DFS, Dijkstra, Bellman-Ford, Floyd-Warshall, Kruskal, Prim, topological sort, SCC, bipartite, Number of Islands, PageRank |
| **[Префиксные деревья и Union-Find](data-structures/tries-interview.md)** | Trie, Compressed trie (Radix tree), Suffix tree/array, Aho-Corasick, autocomplete, Word Search II, Union-Find (DSU), path compression, union by rank, Number of Islands через UF |

<a id="q12"></a>

## Q12. (!) Какие свойства из sorting-searching/ нужны для сортировки и поиска границы?

```text
Записи A(2), B(1), C(2) сортируются по числовому ключу по возрастанию. При равенстве
нужно сохранить исходный порядок без дополнительного поля. В отсортированном массиве
с произвольными повторами требуется за O(log n) найти первый индекс с ключом ≥ 2 или
n при его отсутствии. Индексы с нуля.
```

Стабильная сортировка даёт B, A, C. Нижняя граница (lower bound) равна 1. При равенстве оставляйте середину кандидатом и продолжайте поиск слева. Для диапазона [lo, hi) с неотрицательными индексами вычисляйте середину как lo + (hi−lo)/2.

В Java SE 27 Arrays.sort для объектов с компаратором гарантирует стабильность. Детали конкретной реализации сверяйте по перегрузке и версии JDK.

| Файл | Темы |
|------|------|
| **[Алгоритмы сортировки](sorting-searching/sorting-algorithms-interview.md)** | Bubble, Insertion, Selection, Merge, Quick, Heap, Tim, Counting, Radix, Bucket, Dual-Pivot Quicksort, Introsort, stability, in-place, Java Arrays.sort внутри, parallel sort, external sort |
| **[Алгоритмы поиска](sorting-searching/searching-algorithms-interview.md)** | Linear, Binary, Exponential, Interpolation, Jump, Ternary, поиск в отсортированном/повёрнутом массиве, Median of Two Sorted Arrays, Binary Search на ответе (Koko, Capacity), BFS/DFS как поиск, подводные камни overflow |

<a id="q13"></a>

## Q13. (!) Какой приём из algorithmic-paradigms/ поддержит сумму непрерывного окна?

```text
Целые числа поступают по одному. Повторно прочитать поток нельзя.
Ширина k ≥ 2 известна до начала потока и может быть разной в разных запусках.
Первую сумму последних k чисел выдайте при получении k-го элемента.
Затем выдавайте новую сумму при каждом поступлении. Число действий на каждое
такое обновление должно иметь одну и ту же верхнюю границу для всех k.
Доступно O(k) памяти. Все суммы и промежуточные результаты помещаются в long.
Для проверки возьмите k = 3 и поток [4, −2, 5, 1].
```

Скользящее окно хранит последние `k` значений в кольцевом буфере и их сумму. Начните с нуля. Пока буфер заполняется, записывайте каждое число и прибавляйте его к сумме. Первое окно требует `Θ(k)` действий суммарно. При `k = 3` после чтения `4, −2, 5` впервые выдаём `7`.

Дальше вычитайте самое старое значение, записывайте на его место новое, прибавляйте его и сдвигайте указатель по кругу. При поступлении `1` из окна выходит `4`. Получаем `7 − 4 + 1 = 4`, что совпадает с суммой `[−2, 5, 1]`. Каждый сдвиг занимает `Θ(1)` даже при отрицательных числах.

Повторное суммирование тоже даст верный результат, но потребует `k − 1` сложений на сдвиг. Для ширины 3 это два сложения, для 1000 уже 999. Такая стоимость `Θ(k)` нарушает требование общей границы.

В подразделе шесть тематических файлов. Два указателя и скользящее окно собраны вместе.

| Файл | Темы |
|------|------|
| **[Рекурсия](algorithmic-paradigms/recursion-interview.md)** | Base case + recursive step, call stack, tail recursion, границы гарантий TCO, factorial, Fibonacci, Hanoi, fast power, обходы деревьев |
| **[Divide and Conquer](algorithmic-paradigms/divide-and-conquer-interview.md)** | Three-step pattern, master theorem, recursion tree, Merge Sort, Quick Sort, Binary Search, Strassen, Karatsuba, Closest Pair, Inversion count |
| **[DP](algorithmic-paradigms/dynamic-programming-interview.md)** | Optimal substructure, overlapping subproblems, memoization vs tabulation, 0/1 Knapsack, LCS, LIS, Edit Distance, Coin Change, Stock series, bitmask DP, state compression |
| **[Greedy](algorithmic-paradigms/greedy-algorithms-interview.md)** | Greedy choice property, exchange argument, Activity Selection, Fractional Knapsack, Huffman, Dijkstra, Kruskal, Job Sequencing, intervals, Jump Game, Gas Station |
| **[Backtracking](algorithmic-paradigms/backtracking-interview.md)** | DFS с откатом, шаблон, subsets, permutations, combinations, N-Queens, Sudoku, Word Search, Generate Parentheses, Palindrome Partitioning, pruning, Branch and Bound |
| **[Two Pointers и Sliding Window](algorithmic-paradigms/two-pointers-sliding-window-interview.md)** | Встречные/fast-slow/на двух массивах, Container with Most Water, Trapping Rain Water, Floyd cycle, Longest Substring Without Repeating, Minimum Window Substring, monotonic deque |

<a id="q14"></a>

## Q14. (!) Чем различаются четыре стратегии решения в этих примерах?

```text
I. В расписании без весов выбираем совместимую встречу с самым ранним концом и
фиксируем её.
II. Для каждой суммы сохраняем минимум числа монет, сравнивая все допустимые
последние монеты.
III. Независимо сортируем половины и сливаем результат.
IV. Расставляем ферзей и после возврата снимаем очередного, чтобы попробовать другие
позиции.
Назовите основную стратегию каждого описанного шага в порядке I–IV.
```

I использует жадный выбор. Заменив первую встречу на заканчивающуюся раньше, сохраним место для остальных. II использует динамическое программирование с повторным использованием результатов. III делит задачу и объединяет ответы. IV перебирает альтернативы с откатом.

Эти способы можно сочетать. Время DP определяется числом состояний и переходов, которое может расти экспоненциально. В поиске с возвратом учитывайте число посещённых ветвей и стоимость выдачи результатов.

| Парадигма | Подзадачи перекрываются | Memoization | Основной приём | Сложность |
|-----------|-------------------------|-------------|------------|-----------|
| **Greedy** | Не обязаны перекрываться | Обычно нет | Локальный выбор при доказанной корректности | Зависит от алгоритма |
| **DP** | Обычно да | Мемоизация или табуляция | Решение через состояния и переходы | Зависит от состояний и переходов |
| **D&C** | Обычно независимы | Обычно нет | Разбиение и объединение подрешений | Зависит от рекурсии |
| **Backtracking** | Возможны | Не обязательно | Поиск с возвратом и отсечением | В худшем случае часто экспоненциальная |

<a id="q15"></a>

## Q15. Как выбрать алгоритм кратчайших путей при отрицательных весах?

```text
Дан ориентированный граф с целыми весами и источником S. Допустимы циклы
и отрицательные рёбра. В маршруте можно повторять вершины и рёбра.
Если из S достижим цикл отрицательного суммарного веса, верните только
сообщение о его наличии. Иначе выдайте минимальную стоимость маршрута
от S до каждой достижимой вершины. Арифметика точная.
Первый пример содержит только S→A за 2, S→B за 5, B→A за −6.
Второй содержит только S→X за 0, X→Y за −2, Y→X за 1, Y→T за 0, S→U за 7.
```

Алгоритм Беллмана–Форда начинает с нуля в `S` и бесконечности в остальных вершинах. Для каждого ребра `u→v` с конечным `d[u]` замените `d[v]` на `d[u] + w(u,v)`, если это уменьшает оценку. В первом примере получаем `S = 0`, `B = 5` и `A = −1`. Если окончательно зафиксировать `A` со стоимостью 2 до обработки `B`, улучшение потеряется.

Без достижимого отрицательного цикла достаточно простых путей длиной до `V − 1` рёбер. После `V − 1` полных проходов проверьте рёбра ещё раз. Если хотя бы одна оценка из достижимой вершины всё ещё улучшается, сообщите о цикле. Проверка конечности `d[u]` исключает циклы в недостижимой части графа. Инициализация занимает `O(V)`, проходы по рёбрам занимают `O(VE)`. В реализации следите за переполнением.

Во втором примере каждый оборот `X→Y→X` уменьшает стоимость на 1. Конечного минимума нет для `X`, `Y` и `T`, куда можно уйти после любого числа оборотов. До `U` из цикла пути нет, поэтому минимум для `U` остаётся 7. По условию возвращаем только сообщение о цикле. Если нужны [оценки для каждой вершины](https://ocw.mit.edu/courses/6-006-introduction-to-algorithms-spring-2020/2430d7903a5529451d80c17f89a41fe8_MIT6_006S20_lec12.pdf), соберите концы всех ещё улучшаемых рёбер из достижимых вершин и обходом по исходящим рёбрам пометьте их и всех их потомков значением `−∞`.

| Задача | Алгоритм |
|--------|----------|
| Поиск в отсортированном | Binary Search |
| Подмассив с монотонным условием при движении границ | Sliding Window |
| Пара/тройка с условием | Two Pointers (sorted) или HashMap |
| Подсчёт инверсий | Merge Sort modified |
| Top K | Heap |
| Кратчайший путь невзвешенный | BFS |
| Кратчайший путь взвешенный | Dijkstra при неотрицательных весах. Bellman-Ford допускает отрицательные рёбра при проверке циклов |
| Кратчайшие пути между всеми парами | Floyd-Warshall |
| MST | Kruskal или Prim |
| Топологический порядок | Kahn (BFS) или DFS |
| Все перестановки/подмножества | Backtracking |
| Оптимум + перекрытия | DP |
| Поиск с префиксом | Trie |

<a id="q16"></a>

## Q16. (!) Как проверить готовность переносить знакомый алгоритм на новое условие интервью?

```text
На тренировке кандидат находит кратчайший путь по числу рёбер через BFS. На интервью
предстоит без IDE решить незнакомый вариант, объяснить корректность, оценить время и
память и проверить границы. В новом варианте минимизируется сумма положительных, но
не обязательно равных весов.
```

Смоделируйте условия интервью. Найдите контрпример для старого решения, объясните выбор новой структуры данных, напишите код в простом редакторе и проверьте ответ. Например, прямое ребро веса 9 проигрывает двум рёбрам по 2. Для неотрицательных весов подходит алгоритм Дейкстры.

В версии с индексированной двоичной кучей и списками смежности оценка времени O((V+E) log V) при V ≥ 2, дополнительная память O(V). При добавлении повторных записей в PriorityQueue оцените также их число и пропускайте устаревшие записи. Проверьте единственную вершину, недостижимую цель и несколько равных путей. Фиксированного числа тренировочных задач для этого нет.

Дополнительно отработайте Two Pointers, Sliding Window, бинарный поиск, DFS, DP для строк и интервалов и перебор перестановок. Сверяйте доступные операции в [Java Collections](../programming-languages/java/java-collections-interview.md). Для пробного интервью используйте [план подготовки](../preparation/interview-preparation.md).

---

## See also

**Подразделы**

- [Анализ сложности](complexity/complexity-analysis-interview.md) – Big O, master theorem, амортизация
- [Массивы и строки](data-structures/arrays-strings-interview.md) – Two Sum, Kadane, KMP
- [Связные списки](data-structures/linked-lists-interview.md) – Floyd, LRU, K-group
- [Стеки и очереди](data-structures/stacks-queues-interview.md) – monotonic, BlockingQueue
- [Деревья](data-structures/trees-interview.md) – BST, AVL, RB, B-Tree, обходы
- [Кучи](data-structures/heaps-interview.md) – PriorityQueue, top-K, median stream
- [Хеш-таблицы](data-structures/hash-tables-interview.md) – HashMap внутри, ConcurrentHashMap
- [Графы](data-structures/graphs-interview.md) – BFS, DFS, Dijkstra, MST, topological
- [Trie и Union-Find](data-structures/tries-interview.md) – autocomplete, Number of Islands
- [Алгоритмы сортировки](sorting-searching/sorting-algorithms-interview.md) – TimSort, Dual-Pivot
- [Алгоритмы поиска](sorting-searching/searching-algorithms-interview.md) – Binary Search, Search Rotated
- [Рекурсия](algorithmic-paradigms/recursion-interview.md) – call stack, tail recursion, TCO
- [Divide and Conquer](algorithmic-paradigms/divide-and-conquer-interview.md) – master theorem, Strassen
- [DP](algorithmic-paradigms/dynamic-programming-interview.md) – Knapsack, LCS, LIS, Edit Distance
- [Greedy](algorithmic-paradigms/greedy-algorithms-interview.md) – Activity Selection, Huffman, Dijkstra
- [Backtracking](algorithmic-paradigms/backtracking-interview.md) – N-Queens, Sudoku, Word Search
- [Two Pointers / Sliding Window](algorithmic-paradigms/two-pointers-sliding-window-interview.md) – все паттерны окон

**Связанные разделы**

- [Java Collections](../programming-languages/java/java-collections-interview.md) – структуры данных в Java
- [Java Stream API](../programming-languages/java/java-stream-interview.md) – функциональные операции
- [Java Concurrency](../programming-languages/java/java-concurrency-interview.md) – concurrent collections
- [JVM](../jvm/jvm-interview.md) – стек, GC, JIT
- [Паттерны проектирования](../design-patterns/design-patterns-interview.md) – связь с алгоритмами
- [System Design](../system-design/system-design-interview.md) – алгоритмы в проектировании
- [Подготовка к собеседованию](../preparation/interview-preparation.md) – стратегия
- [PostgreSQL](../databases/postgresql-interview.md) – B-Tree индексы
- [Redis](../databases/redis-interview.md) – hash table, skip list
- [Application Security](../security/application-security-interview.md) – HashDoS, ReDoS

- [AI Agents](../ai-ml/ai-agents-interview.md)
- [Embeddings](../ai-ml/embeddings-interview.md)
- [LLM Basics](../ai-ml/llm-basics-interview.md)
- [LLM Integration Patterns](../ai-ml/llm-integration-patterns-interview.md)
- [MLOps](../ai-ml/mlops-interview.md)
- [Model Serving](../ai-ml/model-serving-interview.md)
- [Хеширование и хеш-функции](../../algorithms/problems/algorithms.md) – теория
