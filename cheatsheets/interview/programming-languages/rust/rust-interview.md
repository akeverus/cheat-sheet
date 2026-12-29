---
title: "Вопросы на собеседовании: Rust"
description: "Базовый Rust: ownership и borrowing, lifetimes, move/Copy/Clone, типы, struct и enum, pattern matching, Option и Result, обработка ошибок, traits и generics, trait objects, slices, String vs &str, итераторы, замыкания, умные указатели Box/Rc/Arc, внутренняя мутабельность, Send/Sync, unsafe, отличия от C++ и Go"
tags:
  - interview
  - programming-languages
  - rust-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Rust"
  - "Rust interview"
  - "Rust собеседование"
prerequisites:
  - "[[systems-programming-basics]]"
next: []
updated: "2026-06-16"
---
# Вопросы на собеседовании: `Rust`

Rust подходит для системных компонентов, CLI, встроенных устройств, WebAssembly и серверного ПО. Safe Rust опирается на владение и заимствования, а ресурсы обычно освобождаются через RAII. Примеры рассчитаны на стабильный Rust 1.100.1 и edition 2024, если в условии не указан другой режим.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [The Rust Programming Language (книга)](https://doc.rust-lang.org/book/)
- [Rust Documentation](https://doc.rust-lang.org/std/)
- [Rust by Example](https://doc.rust-lang.org/rust-by-example/)
- [The Rustonomicon (unsafe)](https://doc.rust-lang.org/nomicon/)
- [Rust Reference](https://doc.rust-lang.org/reference/)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. (!) Что такое Rust и зачем он нужен?](#q1--что-такое-rust-и-зачем-он-нужен)
- [Q2. (!) Чем Rust отличается от C++ и от Go?](#q2--чем-rust-отличается-от-c-и-от-go)
- [Q3. Что такое zero-cost abstractions?](#q3-что-такое-zero-cost-abstractions)

**Ownership и borrowing**
- [Q4. (!) Что такое ownership?](#q4--что-такое-ownership)
- [Q5. (!) Что такое move-семантика?](#q5--что-такое-move-семантика)
- [Q6. (!) Copy и Clone — в чём разница?](#q6--copy-и-clone--в-чём-разница)
- [Q7. (!) Что такое borrowing и ссылки?](#q7--что-такое-borrowing-и-ссылки)
- [Q8. (!) Каковы правила borrow checker?](#q8--каковы-правила-borrow-checker)
- [Q9. (!) Что такое lifetimes и зачем аннотации?](#q9--что-такое-lifetimes-и-зачем-аннотации)

**Типы и данные**
- [Q10. Какие базовые типы в Rust?](#q10-какие-базовые-типы-в-rust)
- [Q11. Какие бывают struct?](#q11-какие-бывают-struct)
- [Q12. (!) enum и pattern matching?](#q12--enum-и-pattern-matching)
- [Q13. (!) Option — как Rust заменяет null?](#q13--option--как-rust-заменяет-null)
- [Q14. (!) Result и обработка ошибок?](#q14--result-и-обработка-ошибок)
- [Q15. (!) Как работает оператор вопроса для проброса ошибок?](#q15--как-работает-оператор-вопроса-для-проброса-ошибок)
- [Q16. panic или Result — когда что?](#q16-panic-или-result--когда-что)

**Traits и generics**
- [Q17. (!) Что такое trait?](#q17--что-такое-trait)
- [Q18. (!) Static vs dynamic dispatch и trait objects?](#q18--static-vs-dynamic-dispatch-и-trait-objects)
- [Q19. (!) Generics и trait bounds?](#q19--generics-и-trait-bounds)
- [Q20. Что делает derive?](#q20-что-делает-derive)

**Коллекции, строки, итераторы**
- [Q21. Какие основные коллекции в стандартной библиотеке?](#q21-какие-основные-коллекции-в-стандартной-библиотеке)
- [Q22. (!) String и str — в чём разница?](#q22--string-и-str--в-чём-разница)
- [Q23. (!) Что такое slices?](#q23--что-такое-slices)
- [Q24. (!) Как устроены итераторы и их ленивость?](#q24--как-устроены-итераторы-и-их-ленивость)
- [Q25. Замыкания и трейты Fn, FnMut, FnOnce?](#q25-замыкания-и-трейты-fn-fnmut-fnonce)

**Умные указатели и память**
- [Q26. (!) Box, Rc и Arc — для чего?](#q26--box-rc-и-arc--для-чего)
- [Q27. (!) Что такое внутренняя мутабельность?](#q27--что-такое-внутренняя-мутабельность)
- [Q28. (!) Как Rust управляет памятью без GC?](#q28--как-rust-управляет-памятью-без-gc)

**Конкурентность и unsafe**
- [Q29. (!) Как Rust обеспечивает безопасную многопоточность?](#q29--как-rust-обеспечивает-безопасную-многопоточность)
- [Q30. Что такое fearless concurrency?](#q30-что-такое-fearless-concurrency)
- [Q31. (!) Что такое unsafe и когда он нужен?](#q31--что-такое-unsafe-и-когда-он-нужен)

**Итоги**
- [Q32. Что такое cargo и crates?](#q32-что-такое-cargo-и-crates)
- [Q33. (!) Какие минусы у Rust?](#q33--какие-минусы-у-rust)

## Q1. (!) Что такое Rust и зачем он нужен?

```text
Команда пишет системную утилиту. Ей важны доступ к низкоуровневым API, безопасность памяти и отсутствие обязательного трассирующего GC. Сторонние библиотеки должны предоставлять корректные безопасные интерфейсы.
```

Rust подходит для системной утилиты: управление ресурсами основано на владении и RAII, обязательного GC нет. В safe Rust недействительное заимствование и перенос владения проверяются компилятором. Некоторые проверки выполняются во время работы программы, например проверка границ среза. Гарантия безопасности памяти и отсутствия гонок данных зависит от корректности используемых unsafe-абстракций.

Язык используют для встроенных систем, CLI вроде ripgrep и fd, WebAssembly, серверных компонентов, браузеров и ядра Linux. Производительность зависит от задачи и реализации. Cargo объединяет сборку, зависимости и тесты. Типы Option и Result позволяют явно показать отсутствие значения и ошибку в API.

[The Rust Programming Language](https://doc.rust-lang.org/book/)

Связанные вопросы: [[rust-interview#Q29]].

## Q2. (!) Чем Rust отличается от C++ и от Go?

```text
Сравните стандартные модели C++, Go и safe Rust. Дополнительных сборщиков мусора для C++ и Rust, сторонних анализаторов и специальных режимов Go нет. Сравниваются гарантии доступа к памяти и способ освобождения ресурсов. Бенчмарка нет.
```

В C++ RAII и умные указатели помогают управлять ресурсами, но язык допускает ручное управление, и компилятор в общем случае не проверяет время жизни ссылок как Rust. В Go трассирующий GC управляет памятью достижимых объектов. В Rust типы, владение и заимствования задают безопасные пути доступа, а ресурсы обычно освобождаются через Drop. Для всех трёх языков остаются свои требования к синхронизации. Сами модели не задают сравнительную скорость, использование памяти или задержку конкретной программы.

[Go GC Guide](https://go.dev/doc/gc-guide)

## Q3. Что такое zero-cost abstractions?

```rust
// Rust 1.100.1, edition 2024.
use std::mem::size_of;

fn main() {
    let values = [1_u32, 2, 3];
    let via_iter: u32 = values.iter().copied().sum();
    let mut via_loop = 0;
    for &value in &values {
        via_loop += value;
    }
    println!("{via_iter} {via_loop}");
    println!("{} {}", size_of::<Option<&i32>>(), size_of::<&i32>());
}
```

Zero-cost abstraction означает, что абстракция может выразить операцию без обязательной надбавки к стоимости эквивалентной ручной реализации. Итератор и цикл здесь выполняют одну работу и печатают 6. При оптимизации компилятор может убрать промежуточные вызовы. Чтобы сравнить машинный код, отдельно соберите обе реализации для одного профиля и одной целевой платформы и посмотрите ассемблер. Скорость измеряйте на одинаковых входах с использованием результата, чтобы оптимизатор не устранил вычисление. Контракт `Iterator` не обещает совпадения машинного кода или времени работы. Мономорфизация generics позволяет разрешить вызов по конкретному типу, но может увеличить объём кода. Для Option<&i32> стандартная библиотека гарантирует тот же размер, что для &i32, используя недопустимое для ссылки нулевое представление для None. На других `Option<T>` и Result<T, E> эту гарантию без проверки типа переносить нельзя.

[Гарантии представления Option](https://doc.rust-lang.org/std/option/index.html#representation)

Связанные вопросы: [[rust-interview#Q24]].

## Q4. (!) Что такое ownership?

```rust
// Rust 1.100.1, edition 2024.
struct Session(String);

impl Drop for Session {
    fn drop(&mut self) {
        println!("close {}", self.0);
    }
}

fn consume(session: Session) {
    println!("use {}", session.0);
}

fn main() {
    let session = Session(String::from("demo"));
    consume(session);
    println!("back");
    // Обычный выход из функций, без паники и явной утечки.
}
```

Session перемещается в аргумент consume. При нормальном выходе из consume владелец уничтожается. Вывод по порядку: use demo, close demo, back. После Drop уничтожаются поля, включая String. Владельцем может быть локальная переменная, поле или контейнер. Разделяемое владение организуют через Rc и Arc. Type system предотвращает двойное освобождение вследствие копирования владельца и не даёт использовать висячую ссылку в safe Rust. Утечки возможны, например при цикле из сильных Rc.

[Правила уничтожения](https://doc.rust-lang.org/reference/destructors.html)

Связанные вопросы: [[rust-interview#Q5]].

## Q5. (!) Что такое move-семантика?

```rust
// Rust 1.100.1, edition 2024.
fn main() {
    let first: String = String::from("hi");
    let second = first;
    println!("{second}");
    println!("{first}");
    // Рассмотрите программу целиком, включая вторую печать.
}
```

Компилятор отклоняет вторую печать. String не реализует Copy, поэтому присваивание переносит владение буфером в second. В первой строке печати форматирование заимствует second. Удаление обращения к first даёт вывод hi. Move не копирует содержимое буфера и не обещает физического перемещения данных между конкретными областями памяти. Старую переменную можно заново инициализировать, если это допускает её объявление. Для Copy-типов то же присваивание оставляет оба значения доступными.

[Копирование и перемещение](https://doc.rust-lang.org/reference/expressions.html#moved-and-copied-types)

Связанные вопросы: [[rust-interview#Q6]].

## Q6. (!) Copy и Clone — в чём разница?

```rust
// Rust 1.100.1, edition 2024.
use std::rc::Rc;

fn main() {
    let number: i32 = 5;
    let other_number = number;
    let first = Rc::new(String::from("hi"));
    let second = Rc::clone(&first);
    println!("{number} {other_number} {}", Rc::ptr_eq(&first, &second));
}
```

Вывод 5 5 true. Copy даёт неявное дублирование значения, а Clone описывает явную операцию, семантика которой зависит от типа. У Rc::clone увеличивается счётчик владельцев той же аллокации. String::clone копирует содержимое строки. Copy требует Clone, не допускается для типов с собственным Drop и доступен составному типу, только если все его поля Copy. Размер значения и место его хранения не определяют Copy. Длинный массив из Copy-элементов тоже Copy, и копирование такого массива может стоить заметного времени.

[Copy](https://doc.rust-lang.org/std/marker/trait.Copy.html)

## Q7. (!) Что такое borrowing и ссылки?

```rust
// Rust 1.100.1, edition 2024.
fn byte_len(text: &str) -> usize {
    text.len()
}

fn main() {
    let mut name = String::from("hello");
    let len = byte_len(&name);
    name.push('!');
    println!("{name} {len}");
}
```

Вывод hello! 5. Вызов byte_len заимствует содержимое String через &str. Ссылка действует на протяжении вызова, а результат usize не содержит ссылки. Поэтому затем можно изменить строку. &T позволяет разделять доступ, а &mut T даёт эксклюзивный доступ на время заимствования. Типы с внутренней мутабельностью, например Cell, предоставляют операции записи через &T по собственным правилам.

[Заимствования](https://doc.rust-lang.org/reference/expressions/operator-expr.html#borrow-operators)

Связанные вопросы: [[rust-interview#Q8]].

## Q8. (!) Каковы правила borrow checker?

```rust
// Rust 1.100.1, edition 2024.
fn main() {
    let mut text = String::from("hi");
    let first: &String = &text;
    let second: &String = &text;
    println!("{first} {second}");
    let writer: &mut String = &mut text;
    writer.push('!');
    // Сравните исходный код и вариант, где println! переносится сюда.
}
```

Исходный блок компилируется: оба shared-заимствования заканчиваются после последнего использования ссылок в println!. Если перенести печать ниже push, то обе ссылки снова нужны после создания writer, и компилятор выявит конфликт. Это пример non-lexical lifetimes. Правило применяется к перекрывающимся участкам памяти и действующим заимствованиям. Разные поля структуры могут заимствоваться раздельно. Безопасная ссылка не может пережить данные, а внутренняя мутабельность отдельно регулирует доступ к содержимому.

## Q9. (!) Что такое lifetimes и зачем аннотации?

```rust
// Rust 1.100.1, edition 2024.
fn longest<'a>(x: &'a str, y: &'a str) -> &'a str {
    if x.len() > y.len() { x } else { y }
}

fn main() {
    let long = String::from("hello");
    let result;
    {
        let short = String::from("hi");
        result = longest(&long, &short);
    }
    println!("{result}");
}
```

Компилятор сообщает E0597 на `&short` в вызове `longest`. Внешний `println!` отмечен как последующее использование результата, для которого `short` уже уничтожена. Вызов должен подобрать `'a`, на протяжении которого действительны обе входные ссылки. Через эту сигнатуру результат доступен в пределах `'a`. Если перенести печать внутрь блока, заимствование укладывается в срок жизни `short`, и программа печатает `hello`.

Происхождение результата задаёт тело функции. В `longest` ветка выбирает одну из входных ссылок. Контракт с общим `'a` допускает и строковый литерал с более долгим временем жизни. Например, `fn label<'a>(_: &'a str, _: &'a str) -> &'a str { "fixed" }` сокращает `'static` до `'a` при возврате. Аннотация связывает сроки доступности, сохраняя срок жизни самих данных. Если результат всегда берётся из x, можно отдельно связать с ним выход и не связывать его с y. При одном входном lifetime правила elision обычно связывают с ним выход, а у метода с &self применяют отдельное правило для receiver. Времена жизни ссылок и области уничтожения значений описывают разные вещи.

[Lifetime elision](https://doc.rust-lang.org/reference/lifetime-elision.html) · [Подтипы и времена жизни](https://doc.rust-lang.org/reference/subtyping.html)

## Q10. Какие базовые типы в Rust?

```rust
// Rust 1.100.1, edition 2024.
fn main() {
    let integer = 42;
    let decimal = 2.5;
    let flag: bool = true;
    let symbol: char = 'é';
    let tuple = (flag, symbol);
    let bytes: [u8; 3] = [1, 2, 3];
    // Для integer и decimal нет иных ограничений на тип.
    println!("{} {}", std::any::type_name_of_val(&integer), std::any::type_name_of_val(&decimal));
    let _ = (tuple, bytes);
}
```

При отсутствии иных ограничений `integer` получает тип `i32`, а `decimal` получает `f64`. На указанной сборке `type_name_of_val` печатает `i32 f64`. Вывод предназначен для диагностики, его текстовый формат может меняться между версиями. Целые бывают знаковыми i8…i128 и беззнаковыми u8…u128. isize и usize имеют разрядность указателя целевой платформы. f32 и f64 различаются точностью. char занимает 4 байта и хранит скалярное значение Unicode, а bool хранит логическое значение. У кортежа поля могут иметь разные типы. Массив [u8; 3] имеет длину как часть типа, тогда как Vec изменяет длину. Числовые преобразования обычно явные. TryFrom или try_into подходят для проверяемого преобразования. Приведение через as имеет свои правила, включая усечение при сужении целого.

[Представление типов](https://doc.rust-lang.org/reference/type-layout.html) · [Числовые литералы](https://doc.rust-lang.org/reference/expressions/literal-expr.html) · [Диагностический формат имён типов](https://doc.rust-lang.org/std/any/fn.type_name_of_val.html)

Связанные вопросы: [[rust-interview#Q22]].

## Q11. Какие бывают struct?

```rust
// Rust 1.100.1, edition 2024.
struct User { name: String, age: u32 }
struct Point(i32, i32);
struct Marker;

impl User {
    fn new(name: String, age: u32) -> Self { Self { name, age } }
    fn greet(&self) -> String { format!("Hi, {}", self.name) }
}

fn main() {
    let user = User::new(String::from("Ann"), 30);
    let point = Point(2, 3);
    let _marker = Marker;
    println!("{} {} {}", user.greet(), user.age, point.0 + point.1);
}
```

User имеет именованные поля, Point обращается к полям по позиции, Marker не содержит полей. Вывод Hi, Ann 30 5. User::new представляет ассоциированную функцию, а greet через &self заимствует конкретный User. Для повторного использования поведения Rust предлагает композицию и трейты.

[Формы struct](https://doc.rust-lang.org/reference/items/structs.html)

Связанные вопросы: [[rust-interview#Q17]].

## Q12. (!) enum и pattern matching?

```rust
// Rust 1.100.1, edition 2024.
enum Shape {
    Circle(f64),
    Rectangle(f64, f64),
    Nothing,
}

fn area(shape: &Shape) -> f64 {
    match shape {
        Shape::Circle(r) => std::f64::consts::PI * r * r,
        Shape::Rectangle(w, h) => w * h,
        Shape::Nothing => 0.0,
    }
}

fn main() {
    println!("{}", area(&Shape::Rectangle(2.0, 3.0)));
    // Что изменится при удалении одной ветви match без добавления _?
}
```

Площадь прямоугольника равна 6. После удаления любой ветви без подходящего шаблона компилятор отклонит match, даже если все показанные вызовы используют только Rectangle. Enum выражает один из вариантов с данными или без. Match проверяет исчерпываемость и умеет связывать содержимое варианта, а _ покрывает оставшиеся случаи. Здесь match получает &Shape, поэтому параметры фигур заимствуются. Простые шаблоны из примера работают в edition 2021 и 2024. В 2024 явные модификаторы связывания ref, ref mut и mut ограничены, когда режим связывания уже изменился при сопоставлении ссылки.

[Match ergonomics в edition 2024](https://doc.rust-lang.org/edition-guide/rust-2024/match-ergonomics.html)

## Q13. (!) Option — как Rust заменяет null?

```rust
// Rust 1.100.1, edition 2024.
fn find(values: &[i32], target: i32) -> Option<usize> {
    values.iter().position(|&value| value == target)
}

fn main() {
    let values = [1, 2, 3];
    let found = find(&values, 2);
    let missing = find(&values, 9);
    println!("{found:?} {missing:?}");
    // Как изменится поведение, если отдельно вызвать missing.unwrap()?
}
```

Вывод Some(1) None. `Option<T>` требует извлечь T явной операцией. Исчерпывающий match обрабатывает оба варианта, а if let может обработать только интересующий. Методы map, and_then и unwrap_or дают другие способы работы с отсутствием значения. В отдельном запуске missing.unwrap() компилируется и паникует. Ссылки `&T` не допускают null, а сырые указатели могут быть нулевыми.

[Option](https://doc.rust-lang.org/std/option/)

## Q14. (!) Result и обработка ошибок?

```rust
// Rust 1.100.1, edition 2024.
use std::num::ParseIntError;

fn parse(value: &str) -> Result<i32, ParseIntError> {
    value.parse::<i32>()
}

fn main() {
    for input in ["42", "bad"] {
        println!("{:?}", parse(input));
    }
    // Сравните с отдельным вызовом parse("bad"); без использования результата.
    // Стандартные уровни lint, без -D warnings.
}
```

Для "42" получается Ok(42), для "bad" получается Err с ParseIntError. Результат можно передать дальше, разобрать через match, преобразовать либо обработать на границе приложения. Result помечен must_use. Отброшенный вызов со стандартными lint даёт предупреждение, а let _ = parse("bad"); явно игнорирует значение. При повышении unused_must_use до ошибки сборка такого вызова меняет статус.

[Result и must_use](https://doc.rust-lang.org/std/result/index.html#results-must-be-used)

Связанные вопросы: [[rust-interview#Q15]], [[rust-interview#Q16]].

## Q15. (!) Как работает оператор вопроса для проброса ошибок?

```rust
// Rust 1.100.1, edition 2024.
use std::num::ParseIntError;

#[derive(Debug)]
struct InputError(ParseIntError);

impl From<ParseIntError> for InputError {
    fn from(error: ParseIntError) -> Self { Self(error) }
}

fn double(input: &str) -> Result<i32, InputError> {
    let n = input.parse::<i32>()?;
    println!("multiply");
    Ok(n * 2)
}

fn main() {
    println!("first: {:?}", double("21"));
    println!("second: {:?}", double("bad"));
}
```

Для "21" выполняется println!("multiply"), затем double возвращает Ok(42). Для "bad" оператор ? завершает double до печати и возвращает Err(InputError(...)). Для Result эквивалентная идея состоит в match, извлекающем Ok(v) и делающем return Err(From::from(e)) на Err. В Option оператор извлекает Some либо возвращает None из совместимого контекста. Между Option и Result нужен явный переход, например ok_or или ok_or_else. На stable Rust собственная реализация Try для пользовательского типа не является стабильным API.

В `double` оператор `?` обрабатывает ошибку парсинга. При входе `"2147483647"` парсинг успешен и программа успевает напечатать `multiply`. При включённых проверках переполнения `n * 2` затем паникует. Чтобы удваивать произвольный `i32` с явной ошибкой, можно использовать `checked_mul(2)` и преобразовать его `None` в отдельную ошибку переполнения.

[Оператор ?](https://doc.rust-lang.org/reference/expressions/operator-expr.html#the-try-propagation-expression) · [Переполнение](https://doc.rust-lang.org/reference/expressions/operator-expr.html#overflow) · [checked_mul](https://doc.rust-lang.org/std/primitive.i32.html#method.checked_mul)

## Q16. panic или Result — когда что?

```rust
// Rust 1.100.1, edition 2024.
fn main() {
    let values = vec![1, 2, 3];
    let index: usize = 10; // пришёл от пользователя
    println!("{:?}", values.get(index));
    // Рассмотрите отдельный запуск с values[index] вместо values.get(index).
    // Нет catch_unwind. Стратегия паники задана флагом -C panic=unwind.
}
```

В первом запуске вывод None. Во втором индексирование компилируется и паникует. При выбранной стратегии начинается раскрутка стека, а необработанная паника завершает главный поток. Стратегия abort завершает процесс без раскрутки. Если отсутствие элемента ожидаемо, интерфейсу подходит Option. Для ожидаемой ошибки с причиной, например некорректного ввода, подходит Result. Паника может сигнализировать о нарушении внутреннего инварианта. unwrap и expect паникуют на None или Err.

[Паника и стратегия обработки](https://doc.rust-lang.org/reference/panic.html)

## Q17. (!) Что такое trait?

```rust
// Rust 1.100.1, edition 2024.
trait Animal {
    fn name(&self) -> &str;
    fn sound(&self) -> &str;
    fn describe(&self) -> String {
        format!("{} говорит {}", self.name(), self.sound())
    }
}

struct Dog;

impl Animal for Dog {
    fn name(&self) -> &str { "Пёс" }
    fn sound(&self) -> &str { "гав" }
}

fn main() {
    println!("{}", Dog.describe());
}
```

Dog.describe() печатает «Пёс говорит гав». Реализация Dog предоставляет name и sound, а describe наследует тело по умолчанию. Трейты могут включать ассоциированные типы и константы. Для обычной реализации непараметризованного трейта orphan rules требуют локальный трейт либо допустимый локальный тип. Для параметризованных реализаций важны порядок локального типа и покрытие параметров. Когерентность также запрещает перекрывающиеся реализации. Трейты применяют в ограничениях generics и, если интерфейс dyn-совместим, как trait objects.

[Когерентность реализаций](https://doc.rust-lang.org/reference/items/implementations.html#trait-implementation-coherence)

Связанные вопросы: [[rust-interview#Q18]].

## Q18. (!) Static vs dynamic dispatch и trait objects?

```rust
// Rust 1.100.1, edition 2024.
trait Animal {
    fn sound(&self) -> &'static str;
}
struct Dog;
struct Cat;

impl Animal for Dog { fn sound(&self) -> &'static str { "гав" } }
impl Animal for Cat { fn sound(&self) -> &'static str { "мяу" } }

fn via_generic<T: Animal>(animal: &T) -> &'static str { animal.sound() }
fn via_object(animal: &dyn Animal) -> &'static str { animal.sound() }

fn main() {
    println!("{}", via_generic(&Dog));
    let zoo: Vec<Box<dyn Animal>> = vec![Box::new(Dog), Box::new(Cat)];
    for animal in zoo {
        println!("{}", via_object(animal.as_ref()));
    }
}
```

Вывод гав, гав, мяу, по строке на вызов. via_generic специализируется по T, а вызов через &dyn Animal использует таблицу методов конкретного объекта. Trait object допускает разные реализации за одним типом ссылки. Ссылка `&dyn Animal` сама по себе обходится без аллокации. У `Dog` и `Cat` нет полей, их размер равен нулю. Поэтому оба вызова `Box::new` обходятся без выделения памяти под значения, как и в оговорке Q26. `Vec` выделяет буфер для двух `Box<dyn Animal>`. Каждый элемент содержит указатель и метаданные для динамического вызова. Динамический вызов может помешать инлайнингу, но оптимизатор иногда определяет конкретную реализацию. Аналогично мономорфизация может увеличить размер бинарника, но точный размер зависит от сборки. Метод с собственными параметрами типа может находиться в dyn-совместимом трейте, если исключён из динамического вызова посредством Self: Sized.

[Trait objects](https://doc.rust-lang.org/reference/types/trait-object.html) · [Box::new](https://doc.rust-lang.org/std/boxed/struct.Box.html#method.new)

## Q19. (!) Generics и trait bounds?

```rust
// Rust 1.100.1, edition 2024.
fn largest<T: PartialOrd>(values: &[T]) -> Option<&T> {
    let (first, rest) = values.split_first()?;
    let mut largest = first;
    for value in rest {
        if value > largest { largest = value; }
    }
    Some(largest)
}

fn main() {
    println!("{:?}", largest(&[3_i32, 1, 8]));
    println!("{:?}", largest::<i32>(&[]));
    // Сравните с той же функцией после удаления : PartialOrd.
}
```

Вывод Some(8) и None. PartialOrd разрешает оператор > для элементов. Без ограничения обобщённое тело не имеет основания использовать это сравнение и отклоняется компилятором. Для f64 реализация PartialOrd допускает несравнимость с NaN. Поэтому для общей сигнатуры результат алгоритма представляет кандидата по указанному правилу, а гарантированный максимум требует полного порядка или явной политики для несравнимых значений. Ограничения можно комбинировать через + и выносить в where, например в `fn process<T>(item: T) where T: Clone + std::fmt::Debug`. Generics также применяются к структурам и трейтам.

[Trait bounds](https://doc.rust-lang.org/reference/trait-bounds.html)

## Q20. Что делает derive?

```rust
// Rust 1.100.1, edition 2024.
#[derive(Debug, Clone, PartialEq)]
struct Point { x: i32, y: i32 }

fn main() {
    let point = Point { x: 1, y: 2 };
    let second = point.clone();
    println!("{point:?}");
    assert_eq!(point, second);
    // Других impl для Point в крейте нет.
}
```

derive запускает макросы, создающие реализации Debug, Clone и PartialEq для Point. Сравнение проходит, а форматирование показывает Point и значения полей. Встроенные derive обычно накладывают соответствующие ограничения на составляющие типы. Для generic-структуры автоматически полученные bounds иногда строже, чем нужно ручной реализации. Среди других встроенных derive есть Copy, Eq, PartialOrd, Ord, Hash и Default. Существуют пользовательские derive, например в serde для сериализации.

[Атрибут derive](https://doc.rust-lang.org/reference/attributes/derive.html)

## Q21. Какие основные коллекции в стандартной библиотеке?

```text
У сервиса четыре независимые задачи. Записи читаются обходом в порядке ключей. Для обработанных ID нужна проверка принадлежности. Задачи добавляют с одного конца очереди и забирают с другого. Пользователь может запросить отсутствующую позицию динамического массива.
```

Для упорядоченного обхода по ключам подходит BTreeMap. Если порядок не требуется, можно выбрать HashMap. Для проверки принадлежности подходят HashSet или BTreeSet в зависимости от нужного порядка. VecDeque поддерживает работу с обоими концами. `Vec<T>` хранит элементы последовательно, а String хранит валидный UTF-8. Доступ через v.get(i) возвращает Option<&T>, тогда как v[i] паникует за границами. Пока вектор заимствован итератором и это заимствование ещё используется, менять вектор через &mut нельзя.

```rust
use std::collections::{BTreeMap, HashMap, HashSet, VecDeque};

fn main() {
    let mut sorted = BTreeMap::new();
    sorted.insert("b", 2);
    sorted.insert("a", 1);
    assert_eq!(sorted.keys().copied().collect::<Vec<_>>(), ["a", "b"]);

    let mut seen = HashSet::new();
    seen.insert(42);
    assert!(seen.contains(&42));

    let mut queue = VecDeque::new();
    queue.push_back(1);
    queue.push_back(2);
    assert_eq!(queue.pop_front(), Some(1));

    let mut values = vec![1, 2, 3];
    values.push(4);
    assert_eq!(values.get(4), None);

    let mut scores = HashMap::new();
    scores.insert("Ann", 10);
    if let Some(score) = scores.get("Ann") { println!("{score}"); }
}
```

[Стандартные коллекции](https://doc.rust-lang.org/std/collections/)

## Q22. (!) String и str — в чём разница?

```rust
// Rust 1.100.1, edition 2024.
fn show(text: &str) { println!("{text}"); }

fn main() {
    let mut owned: String = String::from("écho");
    let literal: &'static str = "world";
    let part: &str = &owned[0..2];
    show(part);
    show(literal);
    owned.push('!');
    show(&owned);
    // Сравните 0..2 и 0..1 на исходном тексте «écho».
}
```

Вывод по строкам: é, world, écho!. String владеет растущим буфером UTF-8, &str заимствует диапазон байтов. Литерал имеет тип &'static str, а часть owned живёт не дольше соответствующего заимствования. Диапазон 0..2 заканчивается на границе кодовой точки é. Диапазон 0..1 при индексировании паникует, а get(0..1) возвращает None. Индексация `s[i]` целым числом для `str` недоступна. Индексация диапазоном `s[a..b]` принимает байтовые границы. Допустим и диапазон длиной в один байт, если обе его границы совпадают с границами кодовых точек, например `&"écho"[2..3]` даёт `"c"`. Для обхода скалярных значений Unicode подходит chars(), а кластеры графем требуют отдельной сегментации. &String приводится к &str при передаче в show.

[Контракт str](https://doc.rust-lang.org/std/primitive.str.html)

Связанные вопросы: [[rust-interview#Q23]].

## Q23. (!) Что такое slices?

```rust
// Rust 1.100.1, edition 2024.
fn report(values: &[i32]) { println!("{values:?}"); }

fn main() {
    let values: Vec<i32> = vec![1, 2, 3, 4, 5];
    let middle: &[i32] = &values[1..4];
    report(middle);
    report(&[7, 8]);
    let text = String::from("hello");
    println!("{}", &text[0..2]);
}
```

Вывод [2, 3, 4], [7, 8], he. Не имеющий известного статического размера тип [T] представляет последовательность элементов. Ссылка &[T] хранит адрес и длину и заимствует непрерывный участок без копирования элементов. Пример использует два источника: Vec и массив. Ссылка &str дополнительно требует валидного UTF-8, а её длина выражена в байтах. Доступность ссылки ограничена временем заимствования источника. Операция индексирования диапазоном может выполнить проверки границ.

[Тип slice](https://doc.rust-lang.org/reference/types/slice.html)

## Q24. (!) Как устроены итераторы и их ленивость?

```rust
// Rust 1.100.1, edition 2024.
fn main() {
    let values = vec![1, 2, 3, 4, 5];
    let iter = values.iter()
        .filter(|&&value| value % 2 == 0)
        .map(|&value| {
            println!("map {value}");
            value * 10
        });
    println!("start");
    let collected: Vec<i32> = iter.collect();
    println!("{collected:?}");
}
```

Сначала печатается start, затем map 2, map 4 и [20, 40]. Создание filter и map не запускает их тела. Получение элементов через next либо потребитель collect приводит цепочку в действие. Iterator::next возвращает `Option<Self::Item>`. Для `Vec<T>` iter даёт &T, iter_mut даёт &mut T, а into_iter для самого Vec потребляет его и даёт T. Вызов into_iter на &Vec даёт ссылки. У цепочки и ручного цикла может быть сравнимый оптимизированный код. Цена collect включает создание результата.

[Iterator](https://doc.rust-lang.org/std/iter/trait.Iterator.html)

## Q25. Замыкания и трейты Fn, FnMut, FnOnce?

```rust
// Rust 1.100.1, edition 2024.
fn inspect<F: Fn() -> usize>(f: F) { println!("{} {}", f(), f()); }
fn twice<F: FnMut()>(mut f: F) { f(); f(); }
fn consume<F: FnOnce() -> String>(f: F) { println!("{}", f()); }

fn main() {
    let name = String::from("demo");
    inspect(move || name.len());
    let mut count = 0;
    twice(|| count += 1);
    println!("{count}");
    let payload = String::from("payload");
    consume(move || payload);
}
```

Вывод: 4 4, затем 2, затем payload. Все замыкания реализуют FnOnce. Замыкание, которое не перемещает захваченное из окружения, может реализовать FnMut, а если оно также не меняет окружение через &mut, то и Fn. Fn принимает &self, FnMut принимает &mut self, FnOnce принимает self. Ключевое слово move задаёт захват по значению. Оно совместимо с Fn, пока тело лишь читает сохранённое значение, как в inspect. Последнее замыкание возвращает захваченный String по значению, поэтому ему нужен FnOnce. Использование внутренней мутабельности через shared-ссылку само по себе не делает замыкание FnMut.

[Захват и трейты вызова](https://doc.rust-lang.org/reference/types/closure.html#call-traits-and-coercions)

## Q26. (!) Box, Rc и Arc — для чего?

```text
Три независимых случая. Рекурсивный узел единолично владеет следующим узлом. Два обработчика в одном потоке владеют одной строкой без копирования буфера. Два системных потока должны владеть общей строкой и только читать её. Ни один случай не требует изменения общего содержимого.
```

Для рекурсивного узла подходит `Box<Node>`, поскольку фиксирован размер самого указателя. Для однопоточного совместного владения подходит `Rc<String>`. Для разделяемой между потоками строки подходит `Arc<String>`, у которого подсчёт владельцев атомарный. Clone у Rc и Arc добавляет владельца, сохраняя ту же аллокацию. При обнулении сильного счётчика уничтожается содержимое, а Weak может ещё удерживать служебную аллокацию. Weak также позволяет разорвать циклы сильного владения. `Arc<T>` допускает безопасную передачу и разделение между потоками, если T удовлетворяет нужным Send и Sync. Для совместных изменений нужен механизм вроде `Arc<Mutex<T>>`. У Box значение лежит в отдельной аллокации, когда она нужна. Например, для типа нулевого размера дополнительная аллокация не требуется.

В этом однопоточном примере обе ручки указывают на одну строку. Сильный счётчик равен 2.

```rust
use std::rc::Rc;

fn main() {
    let first = Rc::new(String::from("demo"));
    let second = Rc::clone(&first);
    println!("{} {}", Rc::strong_count(&first), Rc::ptr_eq(&first, &second));
}
```

[Потокобезопасность Arc](https://doc.rust-lang.org/std/sync/struct.Arc.html#thread-safety)

## Q27. (!) Что такое внутренняя мутабельность?

```rust
// Rust 1.100.1, edition 2024.
use std::cell::{Cell, RefCell};

fn main() {
    let slot: &Cell<String> = &Cell::new(String::from("old"));
    println!("{}", slot.replace(String::from("new")));

    let counter: &RefCell<i32> = &RefCell::new(5);
    let mut first = counter.borrow_mut();
    *first += 1;
    let second = counter.borrow_mut();
    println!("{} {}", *first, *second);
    // Для отдельного запуска замените две предыдущие строки на:
    // println!("{}", counter.try_borrow_mut().is_err());
}
```

Cell::replace принимает новое значение и возвращает old без Copy. У Cell::get есть требование T: Copy. Cell не выдаёт обычных заимствованных ссылок на содержимое через `&Cell<T>`. RefCell::borrow_mut проверяет активные guard во время работы. Первый RefMut ещё удерживается, поэтому второй borrow_mut компилируется, но паникует. try_borrow_mut в той же точке возвращает Err. В альтернативном запуске печать is_err() даёт true. `Rc<RefCell<T>>` сочетает разделяемое владение и внутреннюю мутабельность в одном потоке.

[Cell и RefCell](https://doc.rust-lang.org/std/cell/)

## Q28. (!) Как Rust управляет памятью без GC?

```rust
// Rust 1.100.1, edition 2024.
struct Resource(&'static str);

impl Drop for Resource {
    fn drop(&mut self) { println!("drop {}", self.0); }
}

fn main() {
    let outer = Resource("outer");
    {
        let _inner = Resource("inner");
        println!("inside");
    }
    drop(outer);
    println!("after");
    // Обычный выход. У каждого объекта один владелец.
}
```

Вывод по строкам: inside, drop inner, drop outer, after. Drop вызывается при обычном выходе из области уничтожения, а std::mem::drop явно завершает владение. Этот паттерн RAII применим к файлам, сокетам и guard блокировки. У Rc и Arc момент уничтожения содержимого определяется последним сильным владельцем. Rust не обещает вызов всех деструкторов при abort, process::exit, явной утечке или цикле сильных ссылок. Момент вызова Drop и время, когда аллокатор вернёт страницу ОС, представляют разные события.

[Правила уничтожения](https://doc.rust-lang.org/reference/destructors.html)

## Q29. (!) Как Rust обеспечивает безопасную многопоточность?

```rust
// Rust 1.100.1, edition 2024.
use std::sync::{Arc, Mutex};
use std::thread;

fn main() {
    let counter: Arc<Mutex<i32>> = Arc::new(Mutex::new(0));
    let handles: Vec<_> = (0..10).map(|_| {
        let local = Arc::clone(&counter);
        thread::spawn(move || *local.lock().unwrap() += 1)
    }).collect();
    for handle in handles { handle.join().unwrap(); }
    println!("{}", *counter.lock().unwrap());
    // Сравните вариант с Rc<Mutex<i32>>. Для Arc<RefCell<i32>>
    // замените захват guard через lock().unwrap() на borrow_mut(),
    // а последнее считывание через lock().unwrap() на borrow().
}
```

Исходный код печатает 10. Mutex даёт один эксклюзивный guard для записи, Arc позволяет передать отдельного владельца в каждое замыкание, join дожидается десяти обновлений. `Rc<Mutex<i32>>` не удовлетворяет Send. `Arc<RefCell<i32>>` не удовлетворяет Send для передачи клона, потому что содержимое не Sync. T: Send позволяет передать T между потоками, а T: Sync позволяет передать &T. Обычный thread::spawn дополнительно требует 'static для замыкания и результата. Это ограничение на заимствования типа, а значение, переданное по владению, может быть уничтожено гораздо раньше завершения программы. Для ограниченного по времени заимствования подходит thread::scope.

[Границы thread::spawn](https://doc.rust-lang.org/std/thread/fn.spawn.html)

## Q30. Что такое fearless concurrency?

```text
Два системных потока делят два Mutex с типом i32. Первый держит A и ждёт B. Второй держит B и ждёт A. Оба сохраняют первый guard до получения второго. Рассмотрите этот конкретный порядок событий. Другие потоки и механизмы прерывания ожидания отсутствуют.
```

```mermaid
flowchart LR
    P["Поток 1 держит guard A"] -->|"ждёт"| B["Mutex B"]
    Q["Поток 2 держит guard B"] -->|"ждёт"| A["Mutex A"]
    A -->|"занят"| P
    B -->|"занят"| Q
```

В данном порядке оба потока ждут друг друга. Это deadlock, и код с таким порядком взятия Mutex может компилироваться. Safe Rust с корректными реализациями используемых абстракций запрещает гонки данных. При этом взаимные блокировки, неверный порядок сообщений и логические гонки остаются возможными. Например, единый порядок захвата A, затем B устраняет цикл ожидания в данном сценарии. Проверка Send и Sync не заменяет рассуждение о протоколе взаимодействия.

[Гонки данных и логические гонки](https://doc.rust-lang.org/nomicon/races.html)

Связанные вопросы: [[rust-interview#Q29]].

## Q31. (!) Что такое unsafe и когда он нужен?

```rust
// Rust 1.100.1, edition 2024.
fn main() {
    let mut value: i32 = 5;
    let ptr: *mut i32 = &raw mut value;
    // value инициализирована и остаётся на месте.
    // До записи никто другой не читает и не меняет её через ссылку или указатель.
    unsafe {
        *ptr = 10;
    }
    println!("{value}");
    // Сравните с удалением только блока unsafe вокруг той же записи.
}
```

Запись печатает 10. Синтаксис &raw mut стабилен с Rust 1.82. Пример рассчитан на Rust 1.100.1, edition 2024. Допустимость разыменования опирается на живой и выровненный объект i32, действительный указатель на его хранилище и отсутствие конфликтующего доступа. При удалении unsafe компилятор отклоняет разыменование. С блоком компилятор проверяет типы и обычные заимствования, а автор обосновывает безопасность конкретной операции.

Другие случаи включают вызов unsafe-функций, в том числе многих функций FFI, доступ к изменяемой статике, чтение полей union и unsafe impl. В unsafe fn вызывающий отвечает за объявленные предусловия, а явный unsafe-блок внутри показывает, какая операция на них опирается. В edition 2024 lint unsafe_op_in_unsafe_fn по умолчанию предупреждает об unsafe-операции вне явного блока unsafe. Безопасная обёртка обязана соблюдать инварианты для всех входов, которые допускает её safe API. Нарушение этих требований может привести к UB. Это отдельный случай от паники и ошибки компиляции.

[Правила unsafe](https://doc.rust-lang.org/reference/unsafe-keyword.html) · [Rust 1.82 и raw borrow](https://blog.rust-lang.org/2024/10/17/Rust-1.82.0/) · [Unsafe в edition 2024](https://doc.rust-lang.org/edition-guide/rust-2024/unsafe-op-in-unsafe-fn.html)

## Q32. Что такое cargo и crates?

```text
Cargo 1.100.1. Полный список файлов исходного пакета:
- Cargo.toml
- src/lib.rs
- src/main.rs

В Cargo.toml одна секция [package], name = "myapp" и edition = "2024". Автообнаружение целей включено. Явных объявлений целей и переопределений имён или путей нет. Рассматриваются цели самого пакета. Вопрос касается единиц компиляции и роли Cargo.lock.
```

В этом пакете Cargo находит одну библиотечную и одну бинарную цель. Каждая компилируется как отдельный crate. Package задаётся Cargo.toml и может содержать несколько целей. Манифест объявляет диапазоны версий, источник зависимости и features, например serde = { version = "1", features = ["derive"] }. Cargo.lock фиксирует полученное разрешение зависимостей, включая конкретные версии и источники. Для повторения разрешения подходит --locked, а одинаковые артефакты дополнительно зависят от тулчейна, платформы и окружения. cargo check проверяет проект, cargo build собирает его, cargo run запускает бинарную цель, а cargo test запускает тесты. Публикуют пакет, а crates.io служит реестром по умолчанию.

```toml
[package]
name = "myapp"
version = "0.1.0"
edition = "2024"

[dependencies]
serde = { version = "1", features = ["derive"] }
```

Для проверки создайте такое дерево без внешних зависимостей. В `src/lib.rs` достаточно одной публичной функции, в `src/main.rs` достаточно `fn main() {}`. Команда `cargo metadata --format-version 1 --no-deps --offline` показывает имена и виды целей в `packages[0].targets`. Базовое дерево даёт `myapp` вида `lib` и `myapp` вида `bin`. Если добавить только `src/bin/admin.rs` с `fn main() {}`, пакет останется один, а в метаданных добавится `admin` вида `bin`. Cargo также обнаруживает примеры, интеграционные тесты и бенчмарки по стандартным путям. Корневой `build.rs` может добавить цель сборочного скрипта.

[Цели Cargo](https://doc.rust-lang.org/cargo/reference/cargo-targets.html#target-auto-discovery) · [Сборочные скрипты](https://doc.rust-lang.org/cargo/reference/build-scripts.html) · [cargo metadata](https://doc.rust-lang.org/cargo/commands/cargo-metadata.html) · [Cargo.toml и Cargo.lock](https://doc.rust-lang.org/cargo/guide/cargo-toml-vs-cargo-lock.html)

## Q33. (!) Какие минусы у Rust?

```text
Команда сравнивает две задачи. Небольшой внутренний CRUD нужен через две недели, готовые библиотеки и опыт есть для текущего стека. Для долгоживущего системного компонента важны контроль ресурсов и отсутствие GC, а команда готова вложиться в обучение. Замеров времени сборки и производительности пока нет.
```

Для короткого CRUD главный риск связан со сроком и зрелостью нужных библиотек у команды. Для системного компонента польза владения и управления ресурсами может оправдать обучение. На практике учитывают кривую освоения ownership и lifetimes, стоимость сборок (в том числе специализированного generic-кода), объём явной обработки ошибок и выбор async-рантайма. Наличие библиотек оценивают по конкретному домену. Скорость разработки, время сборки и производительность сравнивают на проекте с согласованным объёмом работы.

## See also

- [Go](../go/go-interview.md) — другой современный системный язык, но с GC
- [Java Concurrency](../java/java-concurrency-interview.md) — модель многопоточности с GC для сравнения
- [C++ (общее)](https://isocpp.org/) — язык, на смену которому Rust часто предлагают
- [Kotlin](../kotlin/kotlin-interview.md) — null-безопасность в другом исполнении
- [TypeScript](../typescript/typescript-interview.md) — алгебраические типы и сужение в прикладном языке
- [Микросервисы](../../architecture/microservices-interview.md) — где Rust применяют для нагруженных компонентов
- [Performance Testing](../../performance/performance-testing-interview.md) — производительность как причина выбора Rust
