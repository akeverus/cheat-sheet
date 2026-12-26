---
title: "Вопросы на собеседовании: Перебор с возвратом"
description: "Backtracking как DFS с возвратом, классические задачи (N-Queens, Sudoku, permutations, combinations, subsets, word search), pruning, разница с brute force и DP"
tags:
  - interview
  - algorithms
  - backtracking-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Backtracking"
  - "Backtracking interview"
  - "Backtracking собеседование"
prerequisites:
  - "[[backtracking]]"
next: []
updated: "2026-12-21"
---
# Вопросы на собеседовании: Перебор с возвратом

Backtracking строит ответ по одному выбору и возвращается к альтернативам после завершения ветви. В примерах на Java 21 используются типы из `java.util`. Каждый раздел самостоятелен. Абстрактные операции над `State` приведены как псевдокод.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [Combination Sum – LeetCode, условия для положительных различных кандидатов](https://leetcode.com/problems/combination-sum/)
- [Word Search – LeetCode, правила соседства и алфавит](https://leetcode.com/problems/word-search/)
- [Glucose – SAT-солвер авторов проекта](https://github.com/audemard/glucose)
- [Z3 – документация SMT-солвера](https://github.com/Z3Prover/z3/wiki)
- [OR-Tools CP-SAT – поиск решений ограничений](https://developers.google.com/optimization/cp/cp_solver/)
- [Gurobi Optimizer – ветвление и границы в MIP](https://docs.gurobi.com/_/downloads/optimizer/en/13.0/pdf/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Базовые понятия**
- [Q1. (!) К какому состоянию вернуться после тупика в переборе с возвратом?](#q1--что-такое-backtracking)
- [Q2. (!) Что сохранится в result после отката в этом фрагменте Java?](#q2--шаблон-backtracking)
- [Q3. (!) Сколько полных кандидатов пропустит одно раннее отсечение?](#q3--чем-backtracking-отличается-от-brute-force)
- [Q4. (!) Когда снять метку X при перечислении простых путей через общую вершину?](#q4--чем-backtracking-отличается-от-dfs)
- [Q5. (!) Что можно переиспользовать в нисходящем динамическом программировании?](#q5--чем-backtracking-отличается-от-dp)

**Subsets, Permutations, Combinations**
- [Q6. (!) Какие подмножества останутся при записи только в вызовах со start == n?](#q6--все-подмножества-subsets)
- [Q7. Как пропускать дубликаты на одном уровне в Subsets II?](#q7-subsets-с-дубликатами)
- [Q8. (!) Какие элементы можно поставить следующими в перестановке?](#q8--permutations--все-перестановки)
- [Q9. Какой индекс единицы разрешён на этих двух шагах Permutations II?](#q9-permutations-с-дубликатами)
- [Q10. (!) Какое максимальное следующее число оставляет возможность достроить сочетание?](#q10--как-сгенерировать-все-сочетания-combinations-cn-k)
- [Q11. С какого индекса продолжать Combination Sum после выбора кандидата?](#q11-combination-sum--комбинации-с-заданной-суммой)

**Задачи на сетке**
- [Q12. (!) Какую колонку можно выбрать для третьего ферзя в N-Queens?](#q12--как-решить-задачу-n-queens)
- [Q13. (!) Когда откатить пробную цифру в Sudoku Solver?](#q13--как-написать-sudoku-solver)
- [Q14. (!) Когда восстановить букву в Word Search при успешном поиске?](#q14--как-решить-задачу-word-search)
- [Q15. Сколько простых маршрутов из старта в выход есть в лабиринте?](#q15-как-решить-задачу-rat-in-a-maze-крыса-в-лабиринте)

**Графы и скобочные последовательности**
- [Q16. (!) Что доказывает найденный гамильтонов путь о наличии цикла в этом графе?](#q16--как-найти-hamiltonian-path--cycle)
- [Q17. Какое назначение завершает правильную раскраску графа?](#q17-как-решить-задачу-graph-coloring-раскраска-графа)
- [Q18. (!) Какие символы допустимы следующими при генерации правильных скобок?](#q18--как-решить-задачу-generate-parentheses)

**Строки**
- [Q19. (!) Сколько строк даёт телефонная комбинация 272?](#q19--как-решить-задачу-letter-combinations-of-a-phone-number)
- [Q20. (!) С какого индекса продолжать разбиение на палиндромы?](#q20--как-решить-задачу-palindrome-partitioning)
- [Q21. Какой IPv4 можно получить из строки 010010 расстановкой трёх точек?](#q21-как-решить-задачу-restore-ip-addresses)

**Pruning и оптимизации**
- [Q22. (!) Какое отсечение сохраняет все решения при поиске подмножеств с заданной суммой?](#q22--что-такое-pruning-и-зачем)
- [Q23. (!) Какие ветви можно отсечь в Branch and Bound при поиске всех оптимальных решений?](#q23--branch-and-bound--что-это)
- [Q24. Когда достаточно ключа start для мемоизации Word Break?](#q24-memoization-в-backtracking)

**Применения и подводные камни**
- [Q25. (!) Сколько элементов запишет генератор всех подмножеств в отдельные списки?](#q25--какова-сложность-backtracking)
- [Q26. (!) Как исправить тупик при составлении расписания методом возврата?](#q26--где-backtracking-в-production)
- [Q27. В каком порядке положить состояния в стек для сохранения порядка рекурсивного DFS?](#q27-iterative-backtracking--реально)

<a id="q1--что-такое-backtracking"></a>
<a id="q1"></a>

## Q1. (!) К какому состоянию вернуться после тупика в переборе с возвратом?

```text
Поиск идёт в глубину. Общий путь сейчас [A, B, C]. Из него продолжения нет.
У [A, B] осталась непроверенная альтернатива D вместо C. Нужны все решения.
```

**Backtracking** строит решение последовательными выборами. Закончив поддерево, поиск восстанавливает состояние ближайшего предка с оставшимися вариантами. При общем пути удалите C, сохраните [A, B] и попробуйте D.

Если решения перечисляют, возвращаться к альтернативам нужно и после успеха. При поиске одного решения можно закончить раньше. Отсечение бесперспективных ветвей сокращает работу, когда тупик удаётся доказать заранее.

<a id="q2--шаблон-backtracking"></a>
<a id="q2"></a>

## Q2. (!) Что сохранится в result после отката в этом фрагменте Java?

```java
List<Integer> path = new ArrayList<>(List.of(1));
List<List<Integer>> result = new ArrayList<>();
path.add(2);
result.add(path);
path.remove(path.size() - 1);
// Других изменений нет.
```

В Java метод `add` сохраняет ссылку на список. После удаления двойки результат содержит один список [1]. Для фиксации полного решения из целых чисел используйте `result.add(new ArrayList<>(path))`. Для изменяемых элементов может понадобиться более глубокая копия.

Шаблон ниже показывает псевдокод перебора до законченного решения. Операция `undo` возвращает общий объект к состоянию перед `apply`. Если для каждой ветви создаётся независимая копия, отдельный откат может быть лишним.

Псевдокод на основе Java

```java
void backtrack(State state, Result result) {
    if (isComplete(state)) {
        result.add(makeCopy(state));
        return;
    }

    for (Choice choice : getValidChoices(state)) {
        state.apply(choice);
        backtrack(state, result);
        state.undo(choice);
    }
}
```

<a id="q3--чем-backtracking-отличается-от-brute-force"></a>
<a id="q3"></a>

## Q3. (!) Сколько полных кандидатов пропустит одно раннее отсечение?

```text
Строим строки из шести битов, допустимо не более одной единицы.
Префикс 11 отклонён до выбора остальных битов. Для сравнения полный перебор проверял
бы все строки длины шесть.
```

Никакое дописывание суффикса не уменьшит число единиц. Для четырёх свободных позиций существует `2^4 = 16` продолжений, и каждое нарушает ограничение. Отсечение исключает сразу всё поддерево.

Полный перебор (brute force) годится для сверки на малом входе. Если подходят все варианты и каждый надо выдать, раннему отказу негде сработать. И полный перебор, и поиск с возвратом допускают рекурсивную либо итеративную запись.

<a id="q4--чем-backtracking-отличается-от-dfs"></a>
<a id="q4"></a>

## Q4. (!) Когда снять метку X при перечислении простых путей через общую вершину?

```text
Ориентированные рёбра S→A, S→B, A→X, B→X, X→A, X→T. Других рёбер нет.
DFS перебирает все пути S→T без повторения вершин внутри пути. Первым пройден
S→A→X→T. Метка означает присутствие в текущем пути.
```

DFS задаёт порядок обхода в глубину. При проверке достижимости часто достаточно постоянной метки посещения. Для перечисления путей у вершины X есть разные допустимые префиксы.

Оставьте X занятой во время обхода её потомков и освободите при выходе из вызова для X. Тогда получится и S→B→X→T. Внутри этой ветви возврат через A в занятую X запрещён.

<a id="q5--чем-backtracking-отличается-от-dp"></a>
<a id="q5"></a>

## Q5. (!) Что можно переиспользовать в нисходящем динамическом программировании?

```text
До вершины X ведут два разных префикса в ориентированном ациклическом графе. Из X в T
есть три продолжения. Нужен только счёт путей через X, дополнительных ограничений на
историю нет.
```

Поиск с возвратом может пройти каждую комбинацию префикса и суффикса. Нисходящее DP сохраняет число продолжений от X и использует его для обоих префиксов. Получается `2 × 3 = 6` путей. Восходящее DP может считать те же значения в обратном топологическом порядке.

Если нужен вывод маршрутов, придётся соединить каждый префикс с соответствующими продолжениями. Если разрешённые переходы зависят от истории, добавьте её существенную часть в ключ.

<a id="q6--все-подмножества-subsets"></a>
<a id="q6"></a>

## Q6. (!) Какие подмножества останутся при записи только в вызовах со start == n?

```text
Для массива [1, 2, 3] начинаем с пустого пути и start = 0, n = 3.
В цикле выбираем i от start до n − 1, добавляем элемент, вызываем поиск с i + 1 и
откатываем выбор. Других переходов нет.
```

В описанном варианте `start == n` наступает после выбора последнего элемента. Останутся [3], [1,3], [2,3], [1,2,3]. Пример ниже показывает исправление для перечисления всех подмножеств. Запишите копию при каждом входе, в том числе при пустом пути.

Для n различных элементов есть `2^n` подмножеств. При n ≥ 1 суммарная длина копий равна `n · 2^(n−1)`. В другой схеме с двумя ветвями «взять» и «пропустить» запись только на глубине n уже охватывает все варианты.

```java
List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    backtrack(nums, 0, new ArrayList<>(), result);
    return result;
}

void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
    result.add(new ArrayList<>(current));
    for (int i = start; i < nums.length; i++) {
        current.add(nums[i]);
        backtrack(nums, i + 1, current, result);
        current.remove(current.size() - 1);
    }
}
```

<a id="q7-subsets-с-дубликатами"></a>
<a id="q7"></a>

## Q7. Как пропускать дубликаты на одном уровне в Subsets II?

```text
Массив nums = [1, 2, 2] уже отсортирован. На каждом уровне i идёт от start до конца.
После выбора продолжение начинается с i + 1. Требуется выдать каждое подмножество по
значениям один раз, включая [2, 2].
```

Группировка равных значений позволяет пропускать повторный выбор внутри одного цикла. На глубине с `start = 2` вторая двойка становится первой доступной и может продолжить [2]. В корне запускать вторую одинаковую ветвь уже не требуется.

В коде `Arrays.sort` меняет входной массив. Если порядок исходных данных важен, передайте копию.

```java
List<List<Integer>> subsetsWithDup(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> result = new ArrayList<>();
    backtrack(nums, 0, new ArrayList<>(), result);
    return result;
}

void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> result) {
    result.add(new ArrayList<>(current));
    for (int i = start; i < nums.length; i++) {
        if (i > start && nums[i] == nums[i - 1]) continue;
        current.add(nums[i]);
        backtrack(nums, i + 1, current, result);
        current.remove(current.size() - 1);
    }
}
```

<a id="q8--permutations--все-перестановки"></a>
<a id="q8"></a>

## Q8. (!) Какие элементы можно поставить следующими в перестановке?

```text
Даны разные значения [1, 2, 3, 4]. Уже выбран префикс [3, 1].
Нужно перечислить все перестановки четырёх значений с однократным использованием
каждого исходного индекса. Назовите полный набор следующих значений.
```

Перестановка учитывает порядок. После [3, 1] свободны индексы 1 и 3, то есть значения 2 и 4. Отметьте индекс на время спуска и при возврате восстановите и `used`, и путь. Сохраняйте только полные перестановки.

Альтернативный пример переставляет значения на месте и отменяет обмен после возврата. Для n различных элементов копирование всех результатов занимает `Θ(n · n!)` времени.

```java
List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    backtrack(nums, new ArrayList<>(), new boolean[nums.length], result);
    return result;
}

void backtrack(int[] nums, List<Integer> current, boolean[] used, List<List<Integer>> result) {
    if (current.size() == nums.length) {
        result.add(new ArrayList<>(current));
        return;
    }
    for (int i = 0; i < nums.length; i++) {
        if (used[i]) continue;
        current.add(nums[i]);
        used[i] = true;
        backtrack(nums, current, used, result);
        used[i] = false;
        current.remove(current.size() - 1);
    }
}

void permuteSwap(int[] nums, int start, List<List<Integer>> result) {
    if (start == nums.length) {
        result.add(Arrays.stream(nums).boxed().toList());
        return;
    }
    for (int i = start; i < nums.length; i++) {
        swap(nums, start, i);
        permuteSwap(nums, start + 1, result);
        swap(nums, start, i);
    }
}

void swap(int[] a, int i, int j) {
    int value = a[i];
    a[i] = a[j];
    a[j] = value;
}
```

<a id="q9-permutations-с-дубликатами"></a>
<a id="q9"></a>

## Q9. Какой индекс единицы разрешён на этих двух шагах Permutations II?

```text
nums = [1, 1, 2], индексы с нуля. Равные значения обязаны входить в путь слева
направо по исходным индексам. Сначала путь пуст, затем уже выбрана единица с индексом
0. На каждом шаге укажите разрешённый индекс следующей единицы.
```

В пустом пути доступна первая единица. После её выбора доступна вторая. Проверка `!used[i - 1]` пропускает правую копию, пока равная левая свободна. Проверка `used[i]` отдельно запрещает повтор самого индекса.

Для [1, 1, 2] остаются три последовательности значений. Сортировка нужна именно для сравнения соседей в этой реализации. Другой вариант хранит частоты каждого значения.

Если заменить `!used[i - 1]` на `used[i - 1]`, то после выбора левой единицы правая останется заблокированной до отката. Эта ветвь оборвётся. В полных перестановках индексы равных значений пойдут справа налево. Набор последовательностей значений сохранится, но появятся лишние тупики и нарушится заданный порядок индексов.

```java
List<List<Integer>> permuteUnique(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> result = new ArrayList<>();
    backtrack(nums, new ArrayList<>(), new boolean[nums.length], result);
    return result;
}

void backtrack(int[] nums, List<Integer> current, boolean[] used, List<List<Integer>> result) {
    if (current.size() == nums.length) {
        result.add(new ArrayList<>(current));
        return;
    }
    for (int i = 0; i < nums.length; i++) {
        if (used[i]) continue;

        if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
        used[i] = true;
        current.add(nums[i]);
        backtrack(nums, current, used, result);
        used[i] = false;
        current.remove(current.size() - 1);
    }
}
```

<a id="q10--как-сгенерировать-все-сочетания-combinations-cn-k"></a>
<a id="q10"></a>

## Q10. (!) Какое максимальное следующее число оставляет возможность достроить сочетание?

```text
Из чисел 1…8 выбирают строго возрастающее сочетание длины 5. Префикс [1, 3] уже
выбран. Повторять числа нельзя. Следующее число входит в пятёрку.
```

Если осталось выбрать r чисел, вместе с кандидатом i доступны `n − i + 1` чисел. Требуется `i ≤ n − r + 1`. При n = 8 и r = 3 граница равна 6. Завершение [6,7,8] использует весь остаток.

Передача `i + 1` исключает повтор и перестановочные дубликаты. При k = 0 допустимо ровно одно пустое сочетание.

```java
List<List<Integer>> combine(int n, int k) {
    List<List<Integer>> result = new ArrayList<>();
    backtrack(1, n, k, new ArrayList<>(), result);
    return result;
}

void backtrack(int start, int n, int k, List<Integer> current, List<List<Integer>> result) {
    if (current.size() == k) {
        result.add(new ArrayList<>(current));
        return;
    }

    for (int i = start; i <= n - (k - current.size()) + 1; i++) {
        current.add(i);
        backtrack(i + 1, n, k, current, result);
        current.remove(current.size() - 1);
    }
}
```

<a id="q11-combination-sum--комбинации-с-заданной-суммой"></a>
<a id="q11"></a>

## Q11. С какого индекса продолжать Combination Sum после выбора кандидата?

```text
Кандидаты [2, 3, 7] различны, положительны и отсортированы. Целевая сумма 8.
Каждое число можно брать многократно. Путь [2, 3], последний индекс i = 1 (с нуля).
Каждый вызов перебирает все числа суффикса от индекса start включительно.
Для каждого числа, не превышающего остаток, он строит отдельную ветвь.
Отдельного фильтра порядка нет. Нельзя переходить к меньшему числу.
Нужно выдать все неубывающие комбинации по одному разу.
```

Осталось 3. Продолжение с i разрешает повтор тройки и даёт [2,3,3]. При старте с `i + 1` осталась бы только семёрка, и решение потерялось бы. При старте с нуля после каждого выбора из корня получатся и [2,3,3], и [3,2,3]. Это один набор слагаемых. В текущем пути [2,3] двойка тоже прошла бы проверку суммы, хотя после неё осталась бы недостижимая единица.

Для сохранения порядка передайте `i` без сдвига. Результат фиксируют при нулевом остатке. На отсортированном входе можно выйти из цикла при первом превышении остатка.

Положительность кандидатов гарантирует уменьшение остатка. Ноль при неограниченном повторе нарушает это свойство. В Combination Sum II каждый индекс доступен единожды, в Combination Sum III дополнительно задано число слагаемых.

```java
List<List<Integer>> combinationSum(int[] candidates, int target) {
    List<List<Integer>> result = new ArrayList<>();
    Arrays.sort(candidates);
    backtrack(candidates, 0, target, new ArrayList<>(), result);
    return result;
}

void backtrack(int[] candidates, int start, int remaining,
               List<Integer> current, List<List<Integer>> result) {
    if (remaining == 0) {
        result.add(new ArrayList<>(current));
        return;
    }
    for (int i = start; i < candidates.length; i++) {
        if (candidates[i] > remaining) break;
        current.add(candidates[i]);
        backtrack(candidates, i, remaining - candidates[i], current, result);
        current.remove(current.size() - 1);
    }
}
```

<a id="q12--как-решить-задачу-n-queens"></a>
<a id="q12"></a>

## Q12. (!) Какую колонку можно выбрать для третьего ферзя в N-Queens?

```text
Доска 4×4 с индексами 0…3. В строке 0 ферзь в колонке 1, в строке 1 в колонке 3. В
строке 2 нужен ферзь без конфликта по колонке и обеим диагоналям.
```

Колонки 1 и 3 заняты. Клетка (2,2) лежит на диагонали с (1,3). В пустой строке 2 клетка (2,3) тоже кажется свободной, но у неё общая колонка с (1,3) и общая диагональ с (0,1). Обе координаты относительно (0,1) увеличились на 2. Остаётся (2,0). Полная расстановка по колонкам имеет вид [1,3,0,2].

В массиве `queens` проверяются только строки до текущей. Значение в текущей строке перезаписывается при выборе, поэтому очищать хвост массива не требуется. Для быстрой проверки можно отмечать колонку и диагонали с постоянными `row − col` и `row + col` в битовых масках. Изменяемые маски при выходе восстанавливают.

```java
List<List<String>> solveNQueens(int n) {
    List<List<String>> result = new ArrayList<>();
    int[] queens = new int[n];
    backtrack(0, n, queens, result);
    return result;
}

void backtrack(int row, int n, int[] queens, List<List<String>> result) {
    if (row == n) {
        result.add(buildBoard(queens, n));
        return;
    }
    for (int col = 0; col < n; col++) {
        if (isSafe(queens, row, col)) {
            queens[row] = col;
            backtrack(row + 1, n, queens, result);

        }
    }
}

boolean isSafe(int[] queens, int row, int col) {
    for (int i = 0; i < row; i++) {
        if (queens[i] == col) return false;
        if (Math.abs(queens[i] - col) == row - i) return false;
    }
    return true;
}

List<String> buildBoard(int[] queens, int n) {
    List<String> rows = new ArrayList<>();
    for (int col : queens) {
        rows.add(".".repeat(col) + "Q" + ".".repeat(n - col - 1));
    }
    return rows;
}
```

<a id="q13--как-написать-sudoku-solver"></a>
<a id="q13"></a>

## Q13. (!) Когда откатить пробную цифру в Sudoku Solver?

```text
Корректная исходная доска 9×9 изменяется на месте. Метод должен оставить первое
решение в массиве и вернуть true. При неудаче он должен восстановить вход и вернуть
false. Пустая клетка обозначена точкой.
```

Проверяйте строку, столбец и блок 3×3 перед постановкой. После неудачного спуска восстановите точку и пробуйте следующую цифру. При успехе немедленно верните true. Если кандидатов нет, верните false. Для полностью заполненной доски код полагается на предварительную проверку исходных данных.

MRV выбирает клетку с наименьшим числом кандидатов. Битовые маски ускоряют проверки занятых цифр. Распространение ограничений позволяет поставить вынужденные значения, но при возврате их тоже нужно отменять.

```java
boolean solveSudoku(char[][] board) {
    for (int r = 0; r < 9; r++) {
        for (int c = 0; c < 9; c++) {
            if (board[r][c] != '.') continue;
            for (char d = '1'; d <= '9'; d++) {
                if (isValid(board, r, c, d)) {
                    board[r][c] = d;
                    if (solveSudoku(board)) return true;
                    board[r][c] = '.';
                }
            }
            return false;
        }
    }
    return true;
}

boolean isValid(char[][] board, int row, int col, char digit) {
    for (int i = 0; i < 9; i++) {
        if (board[row][i] == digit) return false;
        if (board[i][col] == digit) return false;
        int br = 3 * (row / 3) + i / 3;
        int bc = 3 * (col / 3) + i % 3;
        if (board[br][bc] == digit) return false;
    }
    return true;
}
```

<a id="q14--как-решить-задачу-word-search"></a>
<a id="q14"></a>

## Q14. (!) Когда восстановить букву в Word Search при успешном поиске?

```text
Прямоугольная доска и искомое слово содержат только буквы A…Z и a…z.
После поиска доска должна совпадать с исходной при любом результате.
Ходить можно по четырём сторонам без повторения клетки в пути. Текущую букву
временно заменили символом #. Один из рекурсивных вызовов вернул true.
```

Сохраните результат обхода соседей, верните букву и только потом верните результат. Для доски AB и слова AB после успеха обе клетки должны снова содержать исходные буквы. Метка `#` не совпадёт ни с одной буквой слова. Если разрешить слово `AB#`, поиск на доске `AB` сможет вернуться с B на помеченную A и ошибочно сообщить об успехе.

Для слова длины L ≥ 1 из каждой стартовой клетки есть до четырёх первых шагов и до трёх последующих без немедленного возврата. Верхняя оценка времени `O(R · C · 3^(L−1))`, стек `O(L)`. Для множества слов общий [Trie](../data-structures/tries-interview.md) позволяет отсекать неподходящие префиксы.

```java
boolean exist(char[][] board, String word) {
    if (word.isEmpty()) return true;
    if (board.length == 0 || board[0].length == 0) return false;
    int rows = board.length, cols = board[0].length;
    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            if (dfs(board, r, c, word, 0)) return true;
        }
    }
    return false;
}

boolean dfs(char[][] board, int r, int c, String word, int i) {
    if (i == word.length()) return true;
    if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
        || board[r][c] != word.charAt(i)) return false;

    char tmp = board[r][c];
    board[r][c] = '#';
    boolean found = dfs(board, r + 1, c, word, i + 1)
                 || dfs(board, r - 1, c, word, i + 1)
                 || dfs(board, r, c + 1, word, i + 1)
                 || dfs(board, r, c - 1, word, i + 1);
    board[r][c] = tmp;
    return found;
}
```

Для произвольных символов `char` передайте в обход отдельную матрицу `boolean[][] visited = new boolean[rows][cols]`. При переходе от одной стартовой клетки к другой её можно использовать повторно, поскольку каждый вызов снимает свою метку. Такая матрица занимает `O(R · C)` дополнительной памяти.

```java
boolean dfs(char[][] board, int r, int c, String word, int i, boolean[][] visited) {
    if (i == word.length()) return true;
    if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
        || visited[r][c] || board[r][c] != word.charAt(i)) return false;

    visited[r][c] = true;
    boolean found = dfs(board, r + 1, c, word, i + 1, visited)
                 || dfs(board, r - 1, c, word, i + 1, visited)
                 || dfs(board, r, c + 1, word, i + 1, visited)
                 || dfs(board, r, c - 1, word, i + 1, visited);
    visited[r][c] = false;
    return found;
}
```

<a id="q15-как-решить-задачу-rat-in-a-maze-крыса-в-лабиринте"></a>
<a id="q15"></a>

## Q15. Сколько простых маршрутов из старта в выход есть в лабиринте?

```text
S 1 0
1 1 1
0 1 T
Квадратная сетка 3×3. Нули обозначают стены. S, T и единицы проходимы.
Движение по четырём сторонам. В одном маршруте клетка посещается максимум
один раз. При достижении T путь заканчивается.
```

В центре встречаются два варианта подхода от S. Из центра есть два способа прийти к T. Выход через другую клетку стартовой части приводит обратно к уже занятому S. Итого четыре маршрута.

Метод `findPaths` рассчитан на квадратную матрицу `n × n` из нулей и единиц. Для примера замените S и T единицами. Старт находится в (0,0), выход в (n−1,n−1). Для прямоугольника нужны отдельные границы строк и столбцов и выход в (rows−1,cols−1).

В точке T сохраняйте снимок пути. При выходе снимите метку и уберите последнюю координату, чтобы продолжить соседние ветви. Копии списка достаточно, пока массивы координат после создания не меняются.

```java
List<List<int[]>> findPaths(int[][] maze) {
    List<List<int[]>> paths = new ArrayList<>();
    int n = maze.length;
    if (n == 0) return paths;
    boolean[][] visited = new boolean[n][n];
    dfs(maze, 0, 0, n, visited, new ArrayList<>(), paths);
    return paths;
}

void dfs(int[][] maze, int r, int c, int n, boolean[][] visited,
         List<int[]> path, List<List<int[]>> paths) {
    if (r < 0 || r >= n || c < 0 || c >= n
        || maze[r][c] == 0 || visited[r][c]) return;

    path.add(new int[]{r, c});
    visited[r][c] = true;

    if (r == n - 1 && c == n - 1) {
        paths.add(new ArrayList<>(path));
    } else {
        dfs(maze, r + 1, c, n, visited, path, paths);
        dfs(maze, r, c + 1, n, visited, path, paths);
        dfs(maze, r - 1, c, n, visited, path, paths);
        dfs(maze, r, c - 1, n, visited, path, paths);
    }

    visited[r][c] = false;
    path.remove(path.size() - 1);
}
```

<a id="q16--как-найти-hamiltonian-path--cycle"></a>
<a id="q16"></a>

## Q16. (!) Что доказывает найденный гамильтонов путь о наличии цикла в этом графе?

```text
Неориентированный граф имеет ровно четыре вершины A, B, C, D и три ребра A–B, B–C,
C–D. Маршрут A, B, C, D построен. Цикл должен пройти через каждую вершину ровно один
раз и вернуться в старт.
```

У пути A, B, C, D есть все необходимые переходы, но ребра D–A нет. Более того, у A и D степень один, так что никакой другой порядок не даст цикла. Для гамильтонова пути важны вершины, для эйлерова обхода учитывают рёбра.

Пример ищет путь от заданного старта в непустом графе. Для произвольного старта попробуйте все вершины. Для цикла при полном пути проверьте ребро к началу. Число возможных порядков при фиксированном старте достигает `(n−1)!`. Учитывайте отдельно перебор кандидатов и линейную проверку занятости.

```java
boolean hamiltonianPath(int[][] graph, int start) {
    int n = graph.length;
    int[] path = new int[n];
    Arrays.fill(path, -1);
    path[0] = start;
    return findHamilton(graph, path, 1);
}

boolean findHamilton(int[][] graph, int[] path, int pos) {
    if (pos == graph.length) return true;
    for (int v = 0; v < graph.length; v++) {
        if (isSafeHamilton(graph, path, pos, v)) {
            path[pos] = v;
            if (findHamilton(graph, path, pos + 1)) return true;
            path[pos] = -1;
        }
    }
    return false;
}

boolean isSafeHamilton(int[][] graph, int[] path, int pos, int v) {
    if (graph[path[pos - 1]][v] == 0) return false;
    for (int i = 0; i < pos; i++) if (path[i] == v) return false;
    return true;
}
```

<a id="q17-как-решить-задачу-graph-coloring-раскраска-графа"></a>
<a id="q17"></a>

## Q17. Какое назначение завершает правильную раскраску графа?

```text
Неориентированный граф без петель имеет рёбра A–B, B–C, C–D и только их. Цвета A = 1,
B = 2, C = 1 фиксированы. Доступны цвета 1, 2, 3. Использовать все цвета не
требуется. Назовите полный набор вариантов для D.
```

У D один сосед C цвета 1. Можно выбрать 2 или 3. Параметр m ограничивает число доступных цветов сверху, хроматическое число задаёт минимально достаточное количество.

При полном поиске пробуйте цвета по очереди. Если продолжение невозможно, сбрасывайте цвет в 0 перед возвратом. Иначе проверка всех соседей может увидеть выбор из завершённой ветви.

```java
boolean graphColoring(int[][] graph, int m) {
    int n = graph.length;
    int[] color = new int[n];
    return tryColor(graph, m, color, 0);
}

boolean tryColor(int[][] graph, int m, int[] color, int v) {
    if (v == graph.length) return true;
    for (int c = 1; c <= m; c++) {
        if (isSafeColor(graph, color, v, c)) {
            color[v] = c;
            if (tryColor(graph, m, color, v + 1)) return true;
            color[v] = 0;
        }
    }
    return false;
}

boolean isSafeColor(int[][] graph, int[] color, int v, int candidate) {
    for (int u = 0; u < graph.length; u++) {
        if (graph[v][u] != 0 && color[u] == candidate) return false;
    }
    return true;
}
```

<a id="q18--как-решить-задачу-generate-parentheses"></a>
<a id="q18"></a>

## Q18. (!) Какие символы допустимы следующими при генерации правильных скобок?

```text
Требуются ровно три пары круглых скобок. Уже построен префикс (()).
В каждом префиксе закрывающих не больше, чем открывающих. Назовите все разрешённые
следующие символы.
```

Открывающих и закрывающих сейчас по две. Закрытие нарушит баланс, а открыть ещё одну пару можно. Завершение даёт `(())()`.

Генератор проверяет `open < n` и `close < open` до добавления соответствующей скобки. После рекурсии он сокращает StringBuilder на один символ. Для трёх пар существует пять строк. Для n пар число строк равно `C(2n,n)/(n+1)`, числу Каталана. Запись каждой строки занимает время порядка n.

```java
List<String> generateParenthesis(int n) {
    List<String> result = new ArrayList<>();
    backtrack(result, new StringBuilder(), 0, 0, n);
    return result;
}

void backtrack(List<String> result, StringBuilder current, int open, int close, int n) {
    if (current.length() == n * 2) {
        result.add(current.toString());
        return;
    }
    if (open < n) {
        current.append('(');
        backtrack(result, current, open + 1, close, n);
        current.deleteCharAt(current.length() - 1);
    }
    if (close < open) {
        current.append(')');
        backtrack(result, current, open, close + 1, n);
        current.deleteCharAt(current.length() - 1);
    }
}
```

<a id="q19--как-решить-задачу-letter-combinations-of-a-phone-number"></a>
<a id="q19"></a>

## Q19. (!) Сколько строк даёт телефонная комбинация 272?

```text
Цифра 2 соответствует abc, цифра 7 соответствует pqrs. Каждая позиция даёт ровно одну
букву, выборы независимы. Одинаковую букву можно выбрать повторно.
```

Это декартово произведение трёх наборов. Для каждой из трёх начальных букв есть четыре средние и три последние. Получается 36 строк, включая apa. Каждая глубина соответствует одной цифре.

В коде разрешены цифры от 2 до 9. Для пустого ввода договоримся возвращать пустой список. Для n цифр получается не более `4^n` строк, на запись каждой требуется n символов.

```java
List<String> letterCombinations(String digits) {
    if (digits.isEmpty()) return List.of();
    String[] map = {"", "", "abc", "def", "ghi", "jkl",
                    "mno", "pqrs", "tuv", "wxyz"};
    List<String> result = new ArrayList<>();
    backtrack(digits, 0, new StringBuilder(), map, result);
    return result;
}

void backtrack(String digits, int idx, StringBuilder current,
               String[] map, List<String> result) {
    if (idx == digits.length()) {
        result.add(current.toString());
        return;
    }
    String letters = map[digits.charAt(idx) - '0'];
    for (char c : letters.toCharArray()) {
        current.append(c);
        backtrack(digits, idx + 1, current, map, result);
        current.deleteCharAt(current.length() - 1);
    }
}
```

<a id="q20--как-решить-задачу-palindrome-partitioning"></a>
<a id="q20"></a>

## Q20. (!) С какого индекса продолжать разбиение на палиндромы?

```text
Строка aabbaa индексируется с нуля. Уже выбрана первая часть a на позиции 0. Текущий
палиндром abba занимает позиции с 1 по 4 включительно. Каждая позиция должна войти
ровно в одну часть.
```

Продолжение начинается в `end + 1`, здесь это индекс 5. Оставшаяся a завершает разбиение [a, abba, a]. В Java правая граница `substring` исключается, поэтому в метод тоже передают `end + 1`.

Проверка двумя указателями занимает линейное время по длине части. Таблица палиндромов требует `O(n²)` времени и памяти для подготовки и даёт проверку за `O(1)`. Число самих разбиений всё равно может быть экспоненциальным.

```java
List<List<String>> partition(String s) {
    List<List<String>> result = new ArrayList<>();
    backtrack(s, 0, new ArrayList<>(), result);
    return result;
}

void backtrack(String s, int start, List<String> current, List<List<String>> result) {
    if (start == s.length()) {
        result.add(new ArrayList<>(current));
        return;
    }
    for (int end = start; end < s.length(); end++) {
        if (isPalindrome(s, start, end)) {
            current.add(s.substring(start, end + 1));
            backtrack(s, end + 1, current, result);
            current.remove(current.size() - 1);
        }
    }
}

boolean isPalindrome(String s, int l, int r) {
    while (l < r) {
        if (s.charAt(l++) != s.charAt(r--)) return false;
    }
    return true;
}
```

<a id="q21-как-решить-задачу-restore-ip-addresses"></a>
<a id="q21"></a>

## Q21. Какой IPv4 можно получить из строки 010010 расстановкой трёх точек?

```text
Нужны четыре непустых десятичных октета от 0 до 255. Ведущие нули в многозначных
октетах запрещены. Все исходные цифры должны остаться на месте и в том же порядке.
```

В начале подходит только одиночный 0. Один вариант продолжения даёт 0.10.0.10, другой даёт 0.100.1.0. Проверяйте длину от одной до трёх цифр, числовую границу и ведущий ноль до спуска.

Готовый адрес требует четырёх частей и полного расходования строки. Если осталось r частей, то число оставшихся цифр должно лежать между r и 3r включительно.

```java
List<String> restoreIpAddresses(String s) {
    List<String> result = new ArrayList<>();
    backtrack(s, 0, 0, "", result);
    return result;
}

void backtrack(String s, int start, int parts, String current, List<String> result) {
    if (parts == 4 && start == s.length()) {
        result.add(current.substring(0, current.length() - 1));
        return;
    }
    if (parts == 4 || start == s.length()) return;

    for (int len = 1; len <= 3 && start + len <= s.length(); len++) {
        String part = s.substring(start, start + len);
        if ((part.startsWith("0") && part.length() > 1) || Integer.parseInt(part) > 255) continue;
        backtrack(s, start + len, parts + 1, current + part + ".", result);
    }
}
```

<a id="q22--что-такое-pruning-и-зачем"></a>
<a id="q22"></a>

## Q22. (!) Какое отсечение сохраняет все решения при поиске подмножеств с заданной суммой?

```text
Массив содержит произвольные целые числа, в том числе отрицательные. Каждый индекс
можно выбрать один раз. Сейчас сумма s, цель t. L означает сумму всех отрицательных
оставшихся чисел, U означает сумму всех положительных оставшихся чисел. Нулевой выбор
разрешён.
```

Для любого подмножества остатка добавка не меньше L и не больше U. Если t лежит вне [s + L, s + U], поддерево можно пропустить. Внутри интервала решение может отсутствовать. Для [2,4] нельзя набрать 3.

**Pruning** требует доказательства, что нужный ответ не потеряется. Проверяйте ограничения до спуска и отслеживайте пустые множества допустимых ходов. Симметричные ветви можно объединять, когда они эквивалентны по условию или их результаты будут восстановлены.

<a id="q23--branch-and-bound--что-это"></a>
<a id="q23"></a>

## Q23. (!) Какие ветви можно отсечь в Branch and Bound при поиске всех оптимальных решений?

```text
Минимизируем стоимость. Найдено допустимое решение за 20. У независимых ветвей P, R,
S доказанные нижние границы 18, 20, 21 соответственно. Других сведений нет. Требуются
все решения с минимальной стоимостью.
```

Нижняя граница не превосходит стоимость любого завершения ветви. Отсекайте S, где даже 21 хуже достигнутых 20. В R может быть ещё одно решение за 20. Для всех оптимумов сохраняйте равные результаты и сбрасывайте их при улучшении рекорда.

Если требуется только значение минимума, допустимо `lowerBound >= best`, как в псевдокоде ниже. Для максимума используйте верхнюю границу. Порядок обхода может зависеть от глубины или оценки. Метод применяют в задачах коммивояжёра, рюкзака и целочисленного программирования.

Псевдокод на основе Java

```java
int best = Integer.MAX_VALUE;

void bnb(State state) {
    if (isComplete(state)) {
        best = Math.min(best, state.cost());
        return;
    }
    if (state.lowerBound() >= best) return;
    for (Choice c : choices(state)) {
        state.apply(c);
        bnb(state);
        state.undo(c);
    }
}
```

<a id="q24-memoization-в-backtracking"></a>
<a id="q24"></a>

## Q24. Когда достаточно ключа start для мемоизации Word Break?

```text
Нужно определить, разбивается ли строка на слова. Слова можно повторять. В первом
вызове строка ab и словарь {a, b}, во втором та же строка и словарь {a}. Внутри
каждого вызова строка и словарь постоянны. Поиск начинается с позиции 0.
```

В одном запуске ответ для суффикса зависит только от позиции. Подготовьте новый кеш для каждого входа. Иначе сохранённое true для позиции 0 в первом запуске попадёт во второй, где b отсутствует. При общем кеше включите в ключ строку и неизменяемую версию словаря.

Для длины n есть `O(n)` позиций и `O(n²)` пар границ. В Java создание и хеширование подстрок может дать до `O(n³)` суммарной работы при обычной стоимости поиска в хеш-таблице.

```java
boolean wordBreak(String s, Set<String> dict) {
    return wordBreak(s, 0, dict, new HashMap<>());
}

boolean wordBreak(String s, int start, Set<String> dict, Map<Integer, Boolean> memo) {
    if (start == s.length()) return true;
    if (memo.containsKey(start)) return memo.get(start);

    for (int end = start + 1; end <= s.length(); end++) {
        if (dict.contains(s.substring(start, end)) && wordBreak(s, end, dict, memo)) {
            memo.put(start, true);
            return true;
        }
    }
    memo.put(start, false);
    return false;
}
```

<a id="q25--какова-сложность-backtracking"></a>
<a id="q25"></a>

## Q25. (!) Сколько элементов запишет генератор всех подмножеств в отдельные списки?

```text
Вход содержит n различных элементов, n ≥ 1. Каждое подмножество, включая пустое,
сохраняют один раз отдельным списком без совместного хранения частей. Считаем только
суммарное число позиций внутри списков. Какая формула даёт точное число таких
позиций для каждого целого n ≥ 1?
```

Каждый элемент входит ровно в половину из `2^n` подмножеств. Итого `n · 2^(n−1)` позиций. При n = 3 есть один пустой список, три одноэлементных, три двухэлементных и один трёхэлементный. Сумма длин равна `0 + 3 · 1 + 3 · 2 + 1 · 3 = 12`. При генерации перестановок получается `n · n!` позиций.

Для оценки времени сложите работу в посещённых узлах и стоимость вывода. При ветвлении b > 1 и глубине d в дереве не более `1 + b + … + b^d` узлов. Для судоку с e пустыми клетками есть не более `9^e` полных заполнений. Для N-Queens число префиксов ограничено суммой размещений, то есть `O(n!)`. При переборе n колонок с линейной проверкой безопасная верхняя оценка показанного кода равна `O(n² · n! + S · n²)` для S построенных досок.

<a id="q26--где-backtracking-в-production"></a>
<a id="q26"></a>

## Q26. (!) Как исправить тупик при составлении расписания методом возврата?

```text
Два занятия A и B требуют одну аудиторию на целый слот. A можно поставить в слот 1
или 2, B только в 1. Сначала назначили A в 1. Нужно разместить оба занятия без
пересечения и без изменения ограничений.
```

Отмените назначение A в первый слот, освободите ресурс и попробуйте A во втором. Теперь B помещается в первый. При выборе сначала занятия с меньшим числом вариантов этот тупик можно было избежать.

Поиск с ограничениями встречается в планировании, упаковке, генерации кроссвордов и трассировке схем. Решатели SAT и SMT могут использовать возврат при конфликте и запоминание причин. В игровых деревьях alpha-beta отсекает ходы по границам оценок. Распределение регистров можно моделировать раскраской графа, но конкретный компилятор может выбрать эвристику.

<a id="q27-iterative-backtracking--реально"></a>
<a id="q27"></a>

## Q27. В каком порядке положить состояния в стек для сохранения порядка рекурсивного DFS?

```text
Рекурсивная версия полностью обходит поддеревья A, затем B, затем C. Итеративная
версия сразу добавляет три независимые копии через Deque.push и затем извлекает их
через pop. Те же правила действуют на каждом уровне.
```

Стек извлекает последний добавленный элемент первым. Добавьте C, B, A, чтобы сначала обработать A. Новые потомки A окажутся выше ожидающих B и C. В псевдокоде `choices` перечисляет варианты в желаемом порядке, `reversed` обходит их в обратном.

Явный стек снимает зависимость глубины от стека вызовов JVM. При общем изменяемом состоянии храните в кадре следующий выбор и сведения для отката. При независимых копиях расход памяти зависит от числа ожидающих состояний и размера каждой копии.

Псевдокод на основе Java

```java
void iterativeBacktrack(State initial) {
    Deque<State> stack = new ArrayDeque<>();
    stack.push(initial);

    while (!stack.isEmpty()) {
        State curr = stack.pop();
        if (isComplete(curr)) {
            handleSolution(curr);
            continue;
        }
        for (Choice c : reversed(choices(curr))) {
            if (isValid(curr, c)) {
                stack.push(applyCopy(curr, c));
            }
        }
    }
}
```

---

## See also


- [Рекурсия](recursion-interview.md) – основа backtracking
- [Графы](../data-structures/graphs-interview.md) – обход в глубину
- [DP](dynamic-programming-interview.md) – backtracking + memoization
- [Divide and Conquer](divide-and-conquer-interview.md) – другая парадигма
- [Деревья](../data-structures/trees-interview.md) – обходы через DFS
- [Массивы и строки](../data-structures/arrays-strings-interview.md) – Word Search, Palindrome Partition
- [Trie](../data-structures/tries-interview.md) – Word Search II через Trie + backtracking
- [Хеш-таблицы](../data-structures/hash-tables-interview.md) – used set для permutations
- [Анализ сложности](../complexity/complexity-analysis-interview.md) – экспоненциальная vs полиномиальная
- [Поиск с возвратом (Backtracking)](../../../algorithms/algorithmic-paradigms/backtracking.md) – теория
