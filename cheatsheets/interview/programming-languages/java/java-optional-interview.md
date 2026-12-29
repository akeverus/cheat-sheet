---
title: "Вопросы на собеседовании: Optional в Java"
description: "Java Optional: создание, извлечение значений, map/flatMap/filter, anti-patterns, Java 9+ методы"
tags:
  - interview
  - programming-languages
  - java-optional-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Optional"
  - "Java Optional interview"
  - "Java Optional собеседование"
prerequisites: []
next: []
updated: "2026-04-25"
---
# Вопросы на собеседовании: Optional в Java

`Optional<T>` явно выражает возможность отсутствия значения. Доступен с Java 8. Основное применение связано с методами, которые могут завершиться без результата. На собеседованиях проверяют понимание назначения, разницы методов и типичных ошибок использования.

Дата последнего обновления: 2026-04-20

## Полезные ссылки

### Официальная документация

- [Optional JavaDoc](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Optional.html) — полный API Optional
- [Baeldung: Java Optional Guide](https://www.baeldung.com/java-optional) — подробный туториал

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Создание и проверка**
- [Q1. (!) Что такое Optional и зачем он нужен?](#q1--что-такое-optional-и-зачем-он-нужен)
- [Q2. Как создать Optional?](#q2-как-создать-optional)
- [Q3. Чем isPresent() отличается от isEmpty()?](#q3-чем-ispresent-отличается-от-isempty)

**Извлечение значения**
- [Q4. (!) Чем orElse() отличается от orElseGet()?](#q4--чем-orelse-отличается-от-orelseget)
- [Q5. Когда использовать orElseThrow()?](#q5-когда-использовать-orelsethrow)
- [Q6. Почему get() считается плохой практикой?](#q6-почему-get-считается-плохой-практикой)

**Трансформация**
- [Q7. (!) Чем map() отличается от flatMap() в Optional?](#q7--чем-map-отличается-от-flatmap-в-optional)
- [Q8. Как работает filter() в Optional?](#q8-как-работает-filter-в-optional)
- [Q9. Как работают ifPresent() и ifPresentOrElse()?](#q9-как-работают-ifpresent-и-ifpresentorelse)

**Java 9+ методы**
- [Q10. Что делает метод or() в Optional?](#q10-что-делает-метод-or-в-optional)
- [Q11. Для чего нужен Optional.stream()?](#q11-для-чего-нужен-optionalstream)

**Антипаттерны**
- [Q12. (!) Какие антипаттерны использования Optional существуют?](#q12--какие-антипаттерны-использования-optional-существуют)
- [Q13. Почему Optional обычно не рекомендуют как параметр метода?](#q13-почему-optional-обычно-не-рекомендуют-как-параметр-метода)
- [Q14. Можно ли хранить Optional в полях класса?](#q14-можно-ли-хранить-optional-в-полях-класса)
- [Q15. Когда Optional не нужен?](#q15-когда-optional-не-нужен)

---

## Q1. (!) Что такое Optional и зачем он нужен?

```java
// Java 8+. Репозиторий ищет пользователя по email.
// У "missing@example.org" нет записи. Сейчас метод возвращает null.
// В новой версии метод возвращает Optional<User>. Реализация соблюдает
// API-контракт: каждый нормальный возврат даёт экземпляр Optional.
// Что получит клиент при промахе и какие проверки остаются на его стороне?
interface UserDirectory {
    User findByEmail(String email);
}
interface User {
    String getName();
}
```

`Optional<T>` содержит одно значение, отличное от `null`, или остаётся пустым. Возвращаемый тип `Optional<User>` явно сообщает клиенту, что поиск может завершиться без результата.

**Проблема, которую он решает.** Когда метод возвращает `null`, об этом не сказано в типе — компилятор не подскажет, документация может врать, а вызывающий легко забудет проверку. `Optional<T>` в возвращаемом типе — это явный сигнал «значения может не быть, обработай оба случая».

**До Optional:**
```java
// Возвращает null — не видно из сигнатуры
public User findUserByEmail(String email) {
    return db.query(email); // может вернуть null
}

// Вызывающий код забывает проверить:
User user = findUserByEmail("x@y.com");
user.getName(); // NullPointerException
```

**С Optional:**
```java
public Optional<User> findUserByEmail(String email) {
    return Optional.ofNullable(db.query(email));
}

// Вызывающий код явно обрабатывает отсутствие:
findUserByEmail("x@y.com")
    .map(User::getName)
    .orElse("Аноним");
```

**Итог:** `Optional` — это контракт, выраженный в типе, а не комментарий, который можно проигнорировать. Он не убирает `null` из кода полностью, но делает отсутствие заметным в типе. Компилятор при этом не обязывает вызвать безопасный метод: `get()` на пустом контейнере всё ещё бросит исключение.

Переменная типа `Optional<T>` должна ссылаться на экземпляр контейнера. Возврат `null` вместо `Optional.empty()` нарушает этот контракт, хотя Java допускает такое присваивание. [Optional, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Optional.html)

---

## Q2. Как создать Optional?

```java
// Java 8+. Рассмотрите вызовы независимо. Что получит вызывающий код?
// rawEmail пришёл из старого API. В другом вызове он может быть строкой.
String rawEmail = null;
Optional.empty();
Optional.of(rawEmail);
Optional.ofNullable(rawEmail);
Optional.of("ada@example.org");
```

Есть три фабричных метода, и выбор между ними зависит от того, что вы знаете о значении: пусто ли оно гарантированно, не `null` ли оно гарантированно, или может быть и тем и другим.

| Метод | Когда использовать |
|---|---|
| `Optional.empty()` | Явно вернуть пустой Optional |
| `Optional.of(value)` | Значение гарантированно не `null` |
| `Optional.ofNullable(value)` | Значение может быть `null` |

```java
Optional<String> empty = Optional.empty();

Optional<String> nonNull = Optional.of("hello");  // NPE если null

String maybeNull = null;
Optional<String> nullable = Optional.ofNullable(maybeNull); // → empty
```

**Частая ошибка:**
```java
Optional.of(null); // → NullPointerException немедленно
```

`Optional.of(null)` падает сразу, на месте вызова. Это не баг, а задумка: `of()` — для значений, которые точно не `null`, и он быстро ловит нарушение этого контракта (fail-fast), вместо того чтобы прятать проблему внутри пустого `Optional`.

Выбирайте `Optional.of()`, когда `null` означал бы нарушение контракта, например для результата `new Object()` или заранее известной строки. Используйте `ofNullable`, если `null` по контракту источника обозначает допустимое отсутствие значения.

В примере `empty()` даёт пустой контейнер, `of(rawEmail)` выбрасывает `NullPointerException`, `ofNullable(rawEmail)` даёт пустой контейнер, а `of("ada@example.org")` хранит строку. Если источник вернёт строку, `ofNullable` сохранит её.

---

## Q3. Чем isPresent() отличается от isEmpty()?

```java
// Сравните результаты в Java 11. Какие вызовы доступны также в Java 8?
Optional<String> blank = Optional.of("");
Optional<String> missing = Optional.empty();
boolean a = blank.isPresent();
boolean b = blank.isEmpty();
boolean c = missing.isPresent();
boolean d = missing.isEmpty();
```

Оба проверяют, есть ли значение, но возвращают противоположный результат: `isPresent()` даёт `true` для непустого Optional, `isEmpty()` — для пустого. Это полные противоположности (`isEmpty()` == `!isPresent()`), а появились они в разных версиях Java.

| Метод | Версия | Возвращает `true` когда |
|---|---|---|
| `isPresent()` | Java 8 | Значение присутствует |
| `isEmpty()` | Java 11 | Значение отсутствует |

```java
Optional<String> opt = Optional.of("value");
opt.isPresent(); // true
opt.isEmpty();   // false

Optional<String> empty = Optional.empty();
empty.isPresent(); // false
empty.isEmpty();   // true
```

`isEmpty()` проверяет пустоту контейнера. Пустая строка внутри `Optional` остаётся значением, поэтому `a` и `d` равны `true`, а `b` и `c` равны `false`. На Java 8 для проверки отсутствия используйте `!opt.isPresent()`.

```java
// Менее читаемо:
if (!opt.isPresent()) { ... }

// Более читаемо:
if (opt.isEmpty()) { ... }
```

**Замечание:** оба метода — это уже признак того, что код «вытаскивает» значение вручную. Часто `map`/`filter`/`orElse` выражают ту же логику без явной проверки (см. Q6, Q12).

[Optional.isEmpty(), Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Optional.html#isEmpty())

---

## Q4. (!) Чем orElse() отличается от orElseGet()?

```java
// Java 8+. Какие значения получат a и b? В каком вызове будет запись в лог?
static String loadDefault() {
    System.out.println("load");
    return "guest";
}

static void check() {
    Optional<String> cached = Optional.of("Ada");
    String a = cached.orElse(loadDefault());
    String b = cached.orElseGet(() -> loadDefault());
}
```

Оба метода возвращают содержимое контейнера при наличии значения. Для пустого контейнера `orElse(value)` возвращает переданный аргумент, а `orElseGet(supplier)` вызывает `supplier.get()`. Java вычисляет выражения обоих аргументов до входа в метод. Вызов внутри тела лямбды выполняется только при её вызове.

```java
String result1 = Optional.of("value")
    .orElse(expensiveDefault());  // expensiveDefault() ВЫЗЫВАЕТСЯ всегда!

String result2 = Optional.of("value")
    .orElseGet(() -> expensiveDefault());  // expensiveDefault() НЕ вызывается
```

**Когда это важно:**
```java
// Плохо: DB-запрос выполняется даже если Optional не пустой
Optional.ofNullable(cache.get(key))
    .orElse(database.findById(key));  // всегда ходит в базу

// Хорошо: DB-запрос только при cache miss
Optional.ofNullable(cache.get(key))
    .orElseGet(() -> database.findById(key));
```

Ключевой момент: с `orElse(database.findById(key))` аргумент — это выражение, которое Java вычисляет **до** вызова `orElse`, то есть до того, как Optional вообще «посмотрят». Поэтому база опрашивается даже при попадании в кэш. `orElseGet` откладывает вычисление до момента, когда дефолт действительно понадобится.

В первом листинге `a` и `b` равны `"Ada"`. Запись `load` появляется один раз, при вычислении аргумента `orElse`. Если аргументом `orElseGet` сделать вызов `buildSupplier()`, этот вызов выполнится сразу. Отложится только вызов возвращённого поставщика. Для готовой константы достаточно `orElse("default")`. [JLS §15.7.4, порядок вычисления аргументов](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.7.4)

---

## Q5. Когда использовать orElseThrow()?

```text
Java 11. Репозиторий возвращает Optional<User> из findById(long id).
При ID 42 пользователя нет. Сервис должен сообщить об этом доменным
UserNotFoundException с ID и прервать операцию. Обработчик сопоставляет
именно это исключение с HTTP 404. При ID 43 пользователь найден.
Какую перегрузку orElseThrow выбрать? Что изменится при вызове
orElseThrow() без аргументов?
```

`orElseThrow()` возвращает значение, а если Optional пуст — бросает исключение. Применяйте его там, где **отсутствие значения само по себе является ошибкой** и продолжать работу бессмысленно: например, запрашиваем сущность по ID, который обязан существовать.

```java
// Java 10+: бросает NoSuchElementException
User user = userRepository.findById(id)
    .orElseThrow();

// Кастомное исключение:
User user = userRepository.findById(id)
    .orElseThrow(() -> new UserNotFoundException(id));
```

**Две формы:**
- `orElseThrow()` без аргументов (Java 10+) — бросает `NoSuchElementException`. Коротко, но исключение неинформативно.
- `orElseThrow(supplier)` доступен с Java 8. При пустом контейнере он вызывает поставщика и выбрасывает полученное исключение. Если поставщик создаёт проверяемое исключение, вызывающий код должен его перехватить или объявить в `throws`.

Хорошо ложится в слой сервиса, превращая «не нашли» в доменную ошибку, которую дальше поймает обработчик (например, отдаст HTTP 404):
```java
final class UserNotFoundException extends RuntimeException {
    private final long userId;

    UserNotFoundException(long userId) {
        super("User not found: " + userId);
        this.userId = userId;
    }

    public long userId() {
        return userId;
    }
}

public User getUser(long id) {
    return userRepository.findById(id)
        .orElseThrow(() -> new UserNotFoundException(id));
}
```

`UserNotFoundException` наследует `RuntimeException`, поэтому методу сервиса не требуется объявлять его в `throws`. При ID 42 поставщик создаёт исключение с нужным ID, и обработчик возвращает HTTP 404. При ID 43 сервис получает `User` без вызова поставщика. Перегрузка без аргументов при ID 42 выбросит `NoSuchElementException`, для которого в условии такой маппинг не задан. [Optional.orElseThrow(), Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Optional.html#orElseThrow())

---

## Q6. Почему get() считается плохой практикой?

```java
// Java 11+. Рассмотрите три фрагмента с get() независимо.
// Что получит вызывающий код при отсутствии записи? Что даёт проверка?
Optional<String> found = Optional.of("Ada");
Optional<String> missing = Optional.empty();
found.get();
missing.get();
if (missing.isPresent()) {
    missing.get();
}
```

Вызов `get()` предполагает, что значение есть. Компилятор пропустит вызов для любого `Optional<T>`. Если контейнер пуст, метод выбросит `NoSuchElementException`. Явная ветка, запасное значение или доменное исключение лучше выражают ожидаемое поведение при отсутствии.

```java
Optional<String> opt = Optional.empty();
opt.get(); // → NoSuchElementException: No value present
```

**Антипаттерн:**
```java
if (opt.isPresent()) {
    String s = opt.get();  // плохо: дублирование проверки + get()
}

// Лучше:
opt.ifPresent(s -> process(s));
// или:
String s = opt.orElse("default");
```

`found.get()` возвращает `"Ada"`, а `missing.get()` выбрасывает `NoSuchElementException`. Проверка `isPresent()` на том же экземпляре делает вызов в ветке безопасным. Условие проверяется при выполнении. Если пустота должна привести к исключению, `orElseThrow()` без аргументов с Java 10 выражает это намерение прямо и даёт тот же тип исключения. [Optional.get(), Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Optional.html#get())

---

## Q7. (!) Чем map() отличается от flatMap() в Optional?

```java
// Java 11+. Определите типы a, b и содержимое обоих результатов.
// Повторите рассуждение для findEmail, возвращающего Optional.empty().
Optional<String> userId = Optional.of("u-42");
Function<String, Optional<String>> findEmail =
    id -> Optional.of("ada@example.org");
var a = userId.map(findEmail);
var b = userId.flatMap(findEmail);
```

Оба преобразуют значение внутри Optional, а разница — в том, что возвращает ваша функция. `map` берёт функцию `T → R` и сам оборачивает результат в Optional. `flatMap` берёт функцию `T → Optional<R>`, которая возвращает Optional уже готовым, и не оборачивает его повторно. Без `flatMap` во втором случае получился бы вложенный `Optional<Optional<R>>`.

**`map()`** — применяет функцию к значению, результат оборачивает в `Optional`:
```java
Optional<String> name = Optional.of("  hello  ");
Optional<String> trimmed = name.map(String::trim);  // Optional["hello"]
```

**`flatMap()`** — применяет функцию, которая сама возвращает `Optional`, избегая `Optional<Optional<T>>`:
```java
public class User {
    public Optional<String> getEmail() { ... }
}

// map создаёт Optional<Optional<String>>:
Optional<Optional<String>> wrong = Optional.of(user).map(User::getEmail);

// flatMap разворачивает:
Optional<String> email = Optional.of(user).flatMap(User::getEmail);  // Optional<String>
```

**Цепочка с flatMap:**
```java
Optional<String> city = Optional.of(user)
    .flatMap(User::getAddress)     // User → Optional<Address>
    .flatMap(Address::getCity)     // Address → Optional<City>
    .map(City::getName);           // City → String
```

Пустой результат первого преобразования проходит через остальную цепочку без вызова последующих преобразователей. Отдельная проверка `null` на каждом шаге не нужна.

**Итог:** `map` — для обычных функций `T → R` (результат сам обернётся в Optional); `flatMap` — для функций, которые **уже** возвращают `Optional<R>` (чтобы не получить двойную обёртку).

В видимом примере тип `a` равен `Optional<Optional<String>>`, а тип `b` равен `Optional<String>`. Если `findEmail` возвращает `Optional.empty()`, `a` содержит пустой контейнер, а `b` пуст. Обычный `map` превращает результат функции `null` в пустой контейнер. Если вызванный `flatMap`-преобразователь возвращает `null` вместо `Optional`, метод выбрасывает `NullPointerException`. [Optional, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Optional.html)

---

## Q8. Как работает filter() в Optional?

```java
// Java 8+. Каковы x, y, z и какие значения попадут в seen?
List<Integer> seen = new ArrayList<>();
Predicate<Integer> adult = age -> {
    seen.add(age);
    return age >= 18;
};
Optional<Integer> x = Optional.of(25).filter(adult);
Optional<Integer> y = Optional.of(17).filter(adult);
Optional<Integer> z = Optional.<Integer>empty().filter(adult);
```

`filter(predicate)` применяет условие к содержимому `Optional`. При `true` результат сохраняет то же значение. При `false` следующая операция получит пустой контейнер. Если исходный контейнер пуст, предикат не вызывается.

```java
Optional<Integer> age = Optional.of(25);

Optional<Integer> adult = age.filter(a -> a >= 18);  // Optional[25]
Optional<Integer> senior = age.filter(a -> a >= 60); // Optional.empty()
```

Удобно для валидации в цепочке: каждый `filter` отбрасывает значение, не удовлетворившее условию, а итоговый Optional пуст, если хоть одна проверка не прошла. Это читается как «верни пользователя, только если он активный администратор»:
```java
Optional<User> activeAdmin = userRepository.findById(id)
    .filter(User::isActive)
    .filter(u -> u.hasRole(Role.ADMIN));
```

В примере `x` содержит `25`, `y` и `z` пусты. В `seen` попадут `25` и `17` в этом порядке. Для `z` предикат не выполняется.

---

## Q9. Как работают ifPresent() и ifPresentOrElse()?

```java
// Java 9+. В каком порядке изменится log? Можно ли вызвать map после
// ifPresent или ifPresentOrElse как часть той же цепочки?
List<String> log = new ArrayList<>();
Consumer<String> logValue = value -> log.add(value);
Runnable onMissing = () -> log.add("missing");
Optional<String> found = Optional.of("Ada");
Optional<String> missing = Optional.empty();
missing.ifPresent(logValue);
found.ifPresentOrElse(logValue, onMissing);
missing.ifPresentOrElse(logValue, onMissing);
```

Это терминальные методы для **побочных эффектов** — когда из значения ничего не извлекают и не преобразуют, а просто что-то делают (печать, отправка, запись в лог). Оба ничего не возвращают (`void`), поэтому в цепочку `map`/`filter` их не вставить — они её завершают.

**`ifPresent(consumer)`** — выполняет действие, только если значение есть; на пустом Optional не делает ничего:
```java
Optional.of("hello").ifPresent(System.out::println);  // выводит "hello"
Optional.empty().ifPresent(System.out::println);       // ничего
```

**`ifPresentOrElse(consumer, runnable)`** (Java 9+) — обрабатывает оба случая: `consumer` получает значение, если оно есть, иначе выполняется `runnable` (без аргументов, ведь значения нет):
```java
Optional.of("hello")
    .ifPresentOrElse(
        v -> System.out.println("Значение: " + v),
        () -> System.out.println("Значение отсутствует")
    );
```

`ifPresentOrElse` — это декларативная замена связки `if (opt.isPresent()) { ... } else { ... }`: те же две ветки, но без ручного извлечения значения через `get()`.

В видимом сценарии получится `["Ada", "missing"]`. Первый вызов действий не выполняет. Следующие два вызова выбирают по одной ветке. Оба метода объявлены с `void` и завершают цепочку. `ifPresent` доступен с Java 8, `ifPresentOrElse` с Java 9.

---

## Q10. Что делает метод or() в Optional?

```java
// Java 9+. Какие источники будут вызваны и что получит result?
List<String> calls = new ArrayList<>();
Optional<String> cache = Optional.empty();
Supplier<Optional<String>> database = () -> {
    calls.add("db");
    return Optional.of("Ada");
};
Supplier<Optional<String>> remote = () -> {
    calls.add("remote");
    return Optional.of("Grace");
};
Optional<String> result = cache.or(database).or(remote);
```

Если исходный контейнер пуст, `or(supplier)` вызывает поставщика и возвращает его `Optional`. Если значение есть, результат содержит это значение, а поставщик не вызывается. Метод доступен с Java 9.

```java
Optional<String> result = Optional.<String>empty()
    .or(() -> Optional.of("fallback"));
// result = Optional["fallback"]

// Цепочка fallback-ов:
Optional<String> value = tryCache()
    .or(this::tryDatabase)
    .or(this::tryRemoteApi);
```

**Ключевое отличие от `orElse`/`orElseGet`:** те завершают цепочку, разворачивая Optional в голое значение. `or` остаётся «внутри» Optional и возвращает снова `Optional`, поэтому fallback-и можно выстраивать друг за другом (кэш → база → удалённый API), а итог развернуть один раз в конце через `orElse`/`orElseThrow`.

В примере пустой кэш приводит к вызову `database`. В `calls` будет один элемент `"db"`, а `result` содержит `"Ada"`. Поставщик `remote` будет вызван, если `database` вернёт `Optional.empty()`. Возврат `null` из вызванного поставщика приводит к `NullPointerException`. [Optional.or(), Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Optional.html#or(java.util.function.Supplier))

---

## Q11. Для чего нужен Optional.stream()?

```java
// Java 9+. Определите содержимое обоих списков после выполнения.
List<Optional<String>> inputs = List.of(
    Optional.of("a"), Optional.empty(), Optional.of("b")
);
List<String> letters = inputs.stream()
    .flatMap(Optional::stream)
    .collect(Collectors.toList());
List<List<String>> groups = Optional.of(List.of("a", "b")).stream()
    .collect(Collectors.toList());
```

`stream()` (Java 9+) превращает `Optional` в `Stream<T>` ровно с одним элементом, если значение есть, и пустой Stream, если нет. Это мост между Optional и Stream API: пропустив поток контейнеров через `flatMap(Optional::stream)`, вы за один шаг отбрасываете пустые и распаковываете непустые.

```java
// Фильтрация Optional из списка
List<Optional<String>> optionals = List.of(
    Optional.of("a"), Optional.empty(), Optional.of("b")
);

List<String> values = optionals.stream()
    .flatMap(Optional::stream)  // убирает пустые Optional
    .collect(Collectors.toList());
// ["a", "b"]
```

На Java 8 можно сначала отсеять пустые контейнеры, затем вызвать `get()` на прошедших фильтр экземплярах.
```java
.filter(Optional::isPresent).map(Optional::get)
// vs теперь:
.flatMap(Optional::stream)
```

`flatMap(Optional::stream)` короче и не использует `get()` — поэтому это идиоматичный способ собрать значения из коллекции Optional-ов.

В видимом примере `letters` равен `["a", "b"]`, а `groups` содержит один элемент, сам список `["a", "b"]`. Чтобы получить поток строк из `Optional<List<String>>`, после `Optional.stream()` понадобится ещё один шаг `flatMap(List::stream)`.

---

## Q12. (!) Какие антипаттерны использования Optional существуют?

```text
Java 11. На ревью сравнивают пять фрагментов из разных методов.
1. findUser(id) возвращает Optional<User>. Запись по ID может отсутствовать.
   Публичный тип результата должен различать попадание и штатный промах.
   Клиенты продолжают цепочку Optional на результате без адаптации.
   Сбои поиска передаются исключениями.
2. listUsers() возвращает Optional<List<User>>. Клиенту важно только,
   сколько пользователей найдено. Ошибки запроса передаются исключениями.
3. cache.get(id).orElse(db.read(id)). cache.get возвращает Optional<User>.
   User db.read(long id) читает базу и при успехе возвращает пользователя.
   Проверяемых исключений у метода нет. При сбое непроверяемое
   исключение должно дойти до клиента. При попадании в кэш читать БД нельзя.
4. if (name.isPresent()) return name.get(); else return "guest";
   name имеет тип Optional<String>.
5. setName(Optional<String> name). Большинство клиентов имеют String
   и должны также уметь вызывать операцию без имени.
Где контейнер выражает нужное состояние? Где форма API или вызова
добавляет лишнюю работу либо усложняет обработку?
```

Общий принцип: Optional создан как **возвращаемый тип для значения, которого может не быть**. Антипаттерн возникает, когда обёртка не добавляет полезного состояния или противоречит контракту конкретного API. Поля и параметры требуют отдельной оценки, а ручное извлечение значения часто можно заменить более ясным методом.

**1. isPresent() + get() вместо orElse/map:**
```java
// Плохо
if (opt.isPresent()) {
    return opt.get();
} else {
    return "default";
}

// Хорошо
return opt.orElse("default");
```

**2. Optional как параметр без ясного контракта:**
```java
// Плохо — caller может передать null
public void process(Optional<String> name) { }
// Хорошо — перегрузка
public void process(String name) { }
public void process() { }
```

**3. Optional в поле сущности без проверки маппинга:**
```java
// Плохо
class User {
    private Optional<String> phone;  // требует отдельной настройки сериализации и маппинга
}
// Хорошо
class User {
    private String phone;  // null для отсутствия
}
```

**4. orElse с дорогим вычислением:**
```java
// db.read(id) вычисляется до входа в orElse.
User eager = cache.get(id).orElse(db.read(id));

// Тело поставщика выполняется только при промахе кэша.
User lazy = cache.get(id).orElseGet(() -> db.read(id));
```

В сценарии с `orElseGet` непроверяемый сбой базы при промахе дойдёт до клиента.
Если другая версия `db.read` объявляет `throws SQLException`, сама лямбда
не скомпилируется: `Supplier.get()` не объявляет проверяемых исключений,
и внешнее `throws SQLException` этого не меняет. Для явной передачи исключения
используйте ветвление, как в этом независимом примере.

```java
User loadUser(long id) throws SQLException {
    Optional<User> cached = cache.get(id);
    if (cached.isPresent()) {
        return cached.get();
    }
    return db.read(id);
}
```

Другой вариант возможен по контракту сервиса: перехватить исключение внутри
лямбды и преобразовать его в предусмотренную непроверяемую ошибку.
[Supplier.get(), Java SE 11](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/function/Supplier.html#get()) · [JLS §11.2.3, Java SE 11](https://docs.oracle.com/javase/specs/jls/se11/html/jls-11.html#jls-11.2.3)

**5. Оборачивание коллекций без различия двух пустых состояний:**
```java
// Плохо
public Optional<List<User>> getUsers() { ... }
// Хорошо
public List<User> getUsers() { return Collections.emptyList(); }  // пустой список
```

У коллекции уже есть естественное «пустое» состояние — пустой список. Если отсутствие результата и пустая найденная коллекция означают одно и то же, возвращайте пустую коллекцию. `Optional<List<...>>` имеет смысл, когда API действительно различает эти два состояния.

В примере клиенты продолжают цепочку прямо на результате поиска. `Optional<User>` позволяет обработать штатный промах в этой цепочке. В API с другим соглашением `@Nullable User` тоже может обозначать промах, но для той же цепочки понадобится адаптация. Списку пользователей достаточно собственного пустого состояния. Запрос к БД стоит отложить до промаха кэша, а условие с `get()` можно выразить через `orElse("guest")`. Для `setName` перегрузка удобна, если у API два простых сценария. Поля сущностей требуют отдельной проверки механизмов хранения и чтения (Q14).

---

## Q13. Почему Optional обычно не рекомендуют как параметр метода?

```java
// Java 8+, без внешнего анализа nullability. Рассмотрите вызовы независимо.
// Что произойдёт при компиляции и запуске каждого вызова run?
static void notifyUser(Optional<String> email) {
    email.ifPresent(System.out::println);
}
static void run(int choice) {
    switch (choice) {
        case 1: notifyUser(Optional.of("ada@example.org")); break;
        case 2: notifyUser(Optional.empty()); break;
        case 3: notifyUser(null); break;
        default: throw new IllegalArgumentException();
    }
}
```

Java позволяет объявить параметр `Optional<String>` и передать в него `null`. При вызове метода на такой ссылке возникнет `NullPointerException`. Контракт параметра может запрещать `null`. Тогда передача `null` считается ошибкой вызывающего, а `Optional.empty()` обозначает штатное отсутствие адреса.

```java
public void notifyUser(Optional<String> email) {
    email.ifPresent(this::sendEmail);  // NPE, если email == null
}

notifyUser(null);  // Вызов компилируется и падает при выполнении.
```

К тому же Optional-параметр навязывает обёртку каждому вызывающему: чтобы передать обычную строку, её придётся каждый раз заворачивать в `Optional.of(...)`.

**Возможные альтернативы, если они подходят API:**
- **Перегрузка методов.** В альтернативном API можно объявить `notifyUser()` для вызова без адреса и `notifyUser(String email)` для вызова с адресом. Имя `notify()` без параметров занято унаследованным методом `final Object.notify()` для работы с монитором. [Object.notify(), Java SE 8](https://docs.oracle.com/javase/8/docs/api/java/lang/Object.html#notify--)
- **`@Nullable`-аннотация** на параметре плюс null-check внутри — статический анализатор подсветит забытую проверку.
- Явный `null`-параметр с проверкой внутри метода.

Итог: основной сценарий `Optional` — **возвращаемое значение**, когда отсутствие результата нужно показать в типе. Параметр `Optional<T>` технически допустим, но навязывает обёртку вызывающим и не запрещает им передать `null`; выбирайте его только при явном контракте и согласованных правилах вызова.

Все три ветки `run` компилируются. Первая печатает адрес, вторая ничего не печатает, а третья падает на вызове `email.ifPresent(...)`. Такой параметр может быть удобен внутри API, где клиенты уже оперируют `Optional` и соблюдают его контракт.

---

## Q14. Можно ли хранить Optional в полях класса?

```text
Java 17+. Модель хранит необязательный телефон в поле
private Optional<String> phone = Optional.of("555-0100");

Сравните три независимых контекста.
1. Стандартная Java-сериализация. Класс реализует Serializable,
   поле не transient, сериализацию не переопределяли.
2. Jackson. Сравните обычный ObjectMapper 2.x без Jdk8Module
   и Jackson 3.x. В обоих случаях phone доступен как свойство.
3. Jakarta Persistence 3.2. У сущности есть ID и режим FIELD.
   Для phone нет конвертера. Нужен переносимый маппинг в строковую колонку.
Какие границы создаёт тип поля? Зачем может пригодиться вспомогательный
метод чтения, если модель хранит nullable String?
```

Технически — да, компилятор это разрешает. В обычной модели сущности — **не рекомендуется**, и причина в том, что `Optional` не задумывался как часть состояния объекта, поэтому плохо стыкуется с инструментами, которые с этим состоянием работают:

- При стандартной Java-сериализации заполненное поле приводит к `NotSerializableException`, поскольку `Optional` не реализует `Serializable`. Это относится и к полю со значением `Optional.empty()`.
- В Jackson 2.x для поддержки `Optional` как необязательного значения нужен `Jdk8Module`, который может зарегистрировать конфигурация приложения. В Jackson 3.x поддержка встроена в `jackson-databind`. Форму JSON для пустого значения также определяют настройки включения свойств.
- Jakarta Persistence 3.2 поддерживает `String` как базовый тип. `Optional<String>` не входит в список переносимых базовых типов, поэтому маппинг такого поля в строковую колонку требует отдельной поддержки.

```java
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Optional;

@Entity
@Access(AccessType.FIELD)
public class User {
    @Id
    private Long id;
    private String phone;

    protected User() {
    }

    public Optional<String> phone() {
        return Optional.ofNullable(phone);
    }
}
```

При `AccessType.FIELD` провайдер сохраняет поле `String phone`. Метод `phone()` удобно использовать из прикладного кода, чтобы получить `Optional<String>`. При доступе через свойства и при JSON-сериализации отдельно проверьте методы, которые библиотека считает свойствами.

**Итог:** храните обычное поле и, если это подходит контракту класса, предоставляйте метод чтения с `Optional`; проверяйте маппинг и сериализацию конкретной библиотеки.

[Optional, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Optional.html) · [FasterXML, поддержка Optional в Jackson 2.x и 3.x](https://github.com/FasterXML/jackson-modules-java8) · [Jakarta Persistence 3.2, базовые типы и режим доступа](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2)

---

## Q15. Когда Optional не нужен?

```text
У сервиса три метода. Выберите возвращаемый тип по контракту каждого.
1. Поиск пользователя по ID. Запись может отсутствовать.
2. Список активных тегов найденного пользователя. Если тегов нет,
   API должен вернуть коллекцию из нуля элементов.
3. Чтение корзины. Клиенту нужно отличать отсутствующую корзину
   от существующей корзины, в которой пока нет позиций.
Ошибки хранилища во всех трёх случаях передаются исключениями.
```

`Optional` — не универсальная замена `null`. Его главный сценарий — возврат результата, который может отсутствовать. Не добавляйте обёртку там, где уже есть ясное пустое значение или где отсутствие невозможно по контракту.

| Ситуация | Что рассмотреть |
|---|---|
| Нет элементов коллекции | Пустую коллекцию, если «не найдено» и «найдено пустое» эквивалентны |
| Поле сущности | Обычное поле и явный контракт чтения с учётом ORM |
| Необязательный параметр | Перегрузку или `@Nullable`, если это упрощает API |
| Приватный метод | Сравнить читаемость `Optional` и явной проверки `null` |
| Горячий путь | Измерить влияние аллокаций и JIT на своём профиле нагрузки |

**Optional оправдан**, когда выполняется хотя бы одно из:
- метод **возвращает** значение, которого может не быть (поиск по ID, find by criteria) — это его прямое назначение;
- вызывающему коду нужен явный сигнал о двух состояниях результата в сигнатуре;
- строится цепочка `map`/`filter`/`flatMap`, где Optional избавляет от россыпи `null`-проверок.

**Эмпирическое правило:** `Optional` прежде всего подходит для возвращаемого значения, когда отсутствие результата нужно выразить в типе. Для других случаев оценивайте ясность контракта и поддержку библиотек.

Поиск пользователя может вернуть `Optional<User>`. Для списка тегов достаточно `List<String>`. Корзину можно вернуть как `Optional<Cart>`, где существующая корзина хранит собственный список позиций, в том числе пустой. Если метод возвращает только позиции, `Optional<List<LineItem>>` тоже способен различить отсутствие корзины и наличие корзины без позиций.

---

## See also

- [Java Core](java-core-interview.md) — null в Java, NullPointerException
- [Java Stream API](java-stream-interview.md) — Optional.stream(), flatMap с Optional
- [Java 8](java-8-interview.md) — Optional как нововведение Java 8
- [Java Generics](java-generics-interview.md) — Optional<T> и система типов
- [Functional Interfaces](java-functional-interface-interview.md) — Supplier в orElseGet, Consumer в ifPresent
- [Java Exceptions](java-exceptions-interview.md) — orElseThrow и кастомные исключения
- [Spring Data JPA](../../frameworks/spring/spring-data-jpa-interview.md) — Optional в Repository.findById()
- [Java Collections](java-collections-interview.md) — когда пустой список лучше Optional
