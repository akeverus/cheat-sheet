---
title: "Вопросы на собеседовании: TypeScript"
description: "Базовый TypeScript: система типов, structural typing, any/unknown/never, вывод типов, interface vs type, union/intersection, narrowing и type guards, generics, utility и conditional types, tsconfig strict, type erasure, основные отличия от JavaScript"
tags:
  - interview
  - programming-languages
  - typescript-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "TypeScript"
  - "TypeScript interview"
  - "TypeScript собеседование"
prerequisites:
  - "[[javascript-basics]]"
next: []
updated: "2026-06-16"
---
# Вопросы на собеседовании: `TypeScript`

`TypeScript` – статически типизированная надстройка над `JavaScript` от Microsoft (с 2012). Добавляет к `JS` систему типов, проверяемую на этапе компиляции, а на выходе даёт обычный `JavaScript`. Главные применения: крупные фронтенд-приложения, `Node.js`-бэкенды, библиотеки и любые кодовые базы, где важна надёжность при росте команды.

Примеры рассчитаны на TypeScript 6.0.3. Каждый фрагмент рассматривается отдельно. Если нужна проверка типов, используйте `tsc --noEmit`; если нужен выпуск JavaScript, выбирайте параметры по вводной конкретного вопроса.

## Полезные ссылки

### Официальная документация и авторитетные источники

- [TypeScript Handbook](https://www.typescriptlang.org/docs/handbook/intro.html)
- [TypeScript Documentation](https://www.typescriptlang.org/docs/)
- [tsconfig Reference](https://www.typescriptlang.org/tsconfig)
- [TypeScript Playground](https://www.typescriptlang.org/play)
- [Type Challenges](https://github.com/type-challenges/type-challenges)
- [DefinitelyTyped](https://github.com/DefinitelyTyped/DefinitelyTyped)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. (!) Что такое TypeScript и зачем он нужен?](#q1--что-такое-typescript-и-зачем-он-нужен)
- [Q2. (!) Чем TypeScript отличается от JavaScript?](#q2--чем-typescript-отличается-от-javascript)
- [Q3. (!) Как происходит компиляция и что такое type erasure?](#q3--как-происходит-компиляция-и-что-такое-type-erasure)
- [Q4. (!) Что такое structural typing?](#q4--что-такое-structural-typing)

**Базовые типы**
- [Q5. (!) Какие базовые типы есть в TypeScript?](#q5--какие-базовые-типы-есть-в-typescript)
- [Q6. (!) any, unknown и never — в чём разница?](#q6--any-unknown-и-never--в-чём-разница)
- [Q7. void и чем он отличается от undefined?](#q7-void-и-чем-он-отличается-от-undefined)
- [Q8. Что такое literal types?](#q8-что-такое-literal-types)
- [Q9. Кортежи и чем они отличаются от массивов?](#q9-кортежи-и-чем-они-отличаются-от-массивов)
- [Q10. enum — какие бывают и в чём подвох?](#q10-enum--какие-бывают-и-в-чём-подвох)

**Вывод типов и утверждения**
- [Q11. (!) Как работает вывод типов?](#q11--как-работает-вывод-типов)
- [Q12. (!) Что такое type assertion и чем оно опасно?](#q12--что-такое-type-assertion-и-чем-оно-опасно)
- [Q13. (!) Что делает const assertion?](#q13--что-делает-const-assertion)

**Интерфейсы и псевдонимы типов**
- [Q14. (!) interface или type — что выбрать?](#q14--interface-или-type--что-выбрать)
- [Q15. Declaration merging и расширение интерфейсов?](#q15-declaration-merging-и-расширение-интерфейсов)
- [Q16. Опциональные, readonly свойства и index signatures?](#q16-опциональные-readonly-свойства-и-index-signatures)

**Объединения, пересечения, сужение**
- [Q17. (!) Union и intersection типы?](#q17--union-и-intersection-типы)
- [Q18. (!) Что такое narrowing и встроенные type guards?](#q18--что-такое-narrowing-и-встроенные-type-guards)
- [Q19. (!) Что такое discriminated unions?](#q19--что-такое-discriminated-unions)
- [Q20. (!) Пользовательские type guards и предикаты is?](#q20--пользовательские-type-guards-и-предикаты-is)

**Дженерики**
- [Q21. (!) Что такое generics и зачем они?](#q21--что-такое-generics-и-зачем-они)
- [Q22. Generic constraints через extends?](#q22-generic-constraints-через-extends)
- [Q23. (!) keyof и indexed access types?](#q23--keyof-и-indexed-access-types)

**Продвинутые типы**
- [Q24. (!) Какие есть utility types?](#q24--какие-есть-utility-types)
- [Q25. (!) Что такое conditional types?](#q25--что-такое-conditional-types)
- [Q26. Что такое mapped types?](#q26-что-такое-mapped-types)
- [Q27. Для чего нужен infer?](#q27-для-чего-нужен-infer)

**Функции и классы**
- [Q28. Как работает перегрузка функций?](#q28-как-работает-перегрузка-функций)
- [Q29. Модификаторы доступа и parameter properties?](#q29-модификаторы-доступа-и-parameter-properties)

**Конфигурация и экосистема**
- [Q30. (!) Что такое strict mode в tsconfig?](#q30--что-такое-strict-mode-в-tsconfig)
- [Q31. Что такое .d.ts и DefinitelyTyped?](#q31-что-такое-dts-и-definitelytyped)
- [Q32. (!) Почему типы нельзя проверять в рантайме?](#q32--почему-типы-нельзя-проверять-в-рантайме)
- [Q33. (!) Какие минусы и подводные камни у TypeScript?](#q33--какие-минусы-и-подводные-камни-у-typescript)

## Q1. (!) Что такое TypeScript и зачем он нужен?

```ts
// tsc 6.0.3, strict: true, target: ES2022. Запускать сгенерированный JS.
function formatId(id: number) {
  return id.toFixed(0);
}
console.log(formatId(7));
```

`TypeScript` – это язык-надстройка над `JavaScript`, добавляющий статическую систему типов. Синтаксис JavaScript служит основой TypeScript. При этом корректная для JS программа может получить типовую диагностику. `tsc` по умолчанию может выпустить JavaScript даже при такой диагностике. Чтобы запретить выпуск при ошибках, задают `noEmitOnError: true`; `noEmit: true` отключает выпуск независимо от результата проверки. На выходе получается обычный `JavaScript`, который выполняется в браузере или `Node.js`.

Зачем он нужен:

- **Ошибки ловятся на этапе компиляции**, а не в проде – опечатка в имени поля или передача `string` вместо `number` видна сразу в редакторе.
- **Автодополнение и навигация** – IDE знает форму данных, поэтому даёт точные подсказки, refactor-rename и переход к определению.
- **Самодокументируемый код** – сигнатуры функций и типы описывают контракт без отдельной документации.
- **Безопасный рефакторинг** – при изменении типа компилятор показывает все места, которые нужно поправить.
- **Масштабируемость** – на больших кодовых базах и в больших командах типы удерживают сложность под контролем.

**Где применяют:** почти весь современный фронтенд (`Angular` – на `TS` по умолчанию, `React`/`Vue` – массово), `Node.js`-бэкенды (`NestJS`), библиотеки и SDK, которые поставляют типы для удобства потребителей.

В примере `tsc` проверяет контракт параметра, а Node.js исполняет полученный JavaScript и печатает `7`. Синтаксическая совместимость с JS сама по себе не гарантирует прохождение проверки типов. [Проверка типов и выпуск JS](https://www.typescriptlang.org/docs/handbook/2/basic-types.html)

## Q2. (!) Чем TypeScript отличается от JavaScript?

```ts
// tsc 6.0.3, strict: true, target: ES2022, noEmitOnError: false.
// Сравните два исходника и отдельно учтите диагностику компилятора.
// app.js: выполняется напрямую в Node.js 20.
console.log("7" + 1);
// app.ts: та же операция внутри функции с аннотацией.
function addOne(value: number) { return value + 1; }
console.log(addOne("7"));
```

`JavaScript` – динамически типизированный язык: операции работают с фактическими значениями и могут выполнять неявные преобразования. `TypeScript` добавляет слой статической проверки **до** запуска.

| Аспект | JavaScript | TypeScript |
|---|---|---|
| Типизация | динамическая, в рантайме | статическая, на этапе компиляции |
| Когда видны ошибки типов | во время выполнения | при компиляции / в редакторе |
| Запуск | среда исполняет JavaScript | в этом примере `tsc` выпускает JS, который исполняет Node.js |
| Аннотации типов | нет | `interface`, `type`, generics, и т.д. |


Аннотации типов не добавляют автоматической проверки в рантайме. При выпуске JS настройки `target` и `module` могут менять форму кода, а `enum` и parameter properties могут порождать код. После сборки остаётся `JavaScript`, где работают только проверки, выраженные исполняемым кодом. Поэтому `TS` защищает от ошибок согласованности кода, но не заменяет валидацию данных, пришедших извне (см. [[typescript-interview#Q32]]).

В JavaScript `"7" + 1` даёт строку `"71"`. В TypeScript вызов `addOne("7")` вызывает диагностику. Если запустить JS, выпущенный с `noEmitOnError: false`, его вызов также выведет `71`. Типовая аннотация не преобразует значение. Новые версии Node.js могут удалять поддерживаемый синтаксис типов при запуске `.ts`, без проверки типов. [TypeScript в Node.js](https://nodejs.org/api/typescript.html)

## Q3. (!) Как происходит компиляция и что такое type erasure?

```ts
// tsc 6.0.3, strict: true, target: ES2022, noEmit: false.
interface Named { name: string }
function label<T extends Named>(value: T): string {
  return value.name;
}
enum Status { Ready }
console.log(label({ name: "Ann" }), Status.Ready);
```

При обычной сборке `tsc` проверяет типы и выпускает `.js`. В процессе **type erasure** исчезают аннотации типов, `interface`, `type` и параметры типов. Транспиляторы `esbuild`, `swc` и Babel с поддержкой TypeScript могут выпускать JS по отдельным файлам без полноценной проверки типов всего проекта.

Практические следствия:

- В рантайме **нельзя** спросить «какого типа эта переменная по интерфейсу» – интерфейса уже нет. Доступны только нативные проверки `typeof`, `instanceof`, наличие свойств.
- Большинство транспиляторов (`babel`, `esbuild`) вообще **не проверяют типы**, а только вырезают их – это быстро, но проверку (`tsc --noEmit`) приходится запускать отдельно, например в CI.
- Исключения, которые **оставляют** код в рантайме: `enum` (генерирует объект), `namespace` с кодом и parameter properties в классах. `const enum` зависит от настроек, см. [[typescript-interview#Q10]].

В первой вставке останутся функция `label`, обращение `value.name`, вызов и рантайм-реализация обычного `enum`. `Named`, ограничение `T extends Named` и тип результата исчезнут. Вывод JS: `Ann 0`. [Основы компиляции](https://www.typescriptlang.org/docs/handbook/2/basic-types.html)

## Q4. (!) Что такое structural typing?

```ts
// tsc 6.0.3, strict: true. Проверяйте вызовы независимо.
interface Point { x: number; y: number }
function printPoint(p: Point) { console.log(p.x, p.y); }
const vec = { x: 1, y: 2, z: 3 };
printPoint(vec);
printPoint({ x: 1, y: 2, z: 3 });
```

`TypeScript` использует **структурную типизацию**: совместимость типов определяется их *формой* (набором свойств), а не именем. Если объект имеет все нужные свойства подходящих типов – он подходит, даже если объявлен как другой тип. В номинальной модели, типичной для классов и интерфейсов `Java` и `C#`, совместимость обычно опирается на явно объявленные отношения между типами.

```ts
interface Point {
  x: number;
  y: number;
}

function printPoint(p: Point) {
  console.log(p.x, p.y);
}

const vec = { x: 1, y: 2, z: 3 }; // тип выведен, Point нигде не указан
printPoint(vec); // OK: форма совместима (лишнее поле z не мешает)
```

Это часто называют «duck typing»: «если что-то крякает как утка – это утка». Удобно и гибко, но иногда удивляет: два разных по смыслу типа с одинаковой формой считаются взаимозаменяемыми. Когда нужна номинальность (например, отличать `UserId` от `OrderId`, хоть оба `string`), применяют приём **branding** – добавляют фантомное поле-маркер.

Переменная `vec` подходит: `x` и `y` числовые. Свежий литерал непосредственно в аргументе получает диагностику лишнего свойства `z` (excess property check). У классов с `private` или `protected` членами совместимость дополнительно зависит от происхождения закрытого члена. [Совместимость типов](https://www.typescriptlang.org/docs/handbook/type-compatibility.html), [проверка лишних свойств](https://www.typescriptlang.org/docs/handbook/2/objects.html#excess-property-checks)

## Q5. (!) Какие базовые типы есть в TypeScript?

```ts
// tsc 6.0.3, strict: true; меняется только strictNullChecks.
let displayName: string = "Ann";
let optional: string | null = "Ann";
displayName = null;
optional = null;
```

- **Примитивы:** `string`, `number`, `boolean`, `bigint`, `symbol`, `null`, `undefined`.
- **Специальные:** `any` (отключает проверку), `unknown` (безопасный «любой»), `never` (нет значений), `void` (отсутствие возвращаемого значения).
- **Объектные:** `object`, массивы (`number[]` или `Array<number>`), кортежи (`[string, number]`), функции.
- **Литеральные:** конкретные значения как тип – `"GET"`, `42`, `true` (см. [[typescript-interview#Q8]]).
- **Композитные:** union (`A | B`), intersection (`A & B`).

```ts
let id: number = 1;
let displayName: string = "Ann";
let tags: string[] = ["a", "b"];
let pair: [string, number] = ["age", 30]; // кортеж
let flag: boolean = true;
```

Важная деталь: при `strictNullChecks` (см. [[typescript-interview#Q30]]) `null` и `undefined` **не** входят в другие типы автоматически – `string` не может быть `null`, пока вы явно не напишете `string | null`. Это главный механизм защиты от ошибок «обращение к свойству у null».

С включённым `strictNullChecks` присваивание `displayName = null` даёт диагностику, а `optional = null` проходит. При выключенном флаге оба присваивания проходят. [strictNullChecks](https://www.typescriptlang.org/tsconfig/strictNullChecks.html)

## Q6. (!) any, unknown и never — в чём разница?

```ts
// tsc 6.0.3, strict: true. Проверяйте тела функций независимо.
function fromAny(x: any) { return x.toFixed(); }
function fromUnknown(x: unknown) { return x.toFixed(); }
function checked(x: unknown) {
  return typeof x === "number" ? x.toFixed() : undefined;
}
function fail(message: string): never { throw new Error(message); }
```

Это три «крайних» типа, и их путают чаще всего.

- **`any`** ослабляет статическую проверку операций с этим значением. Значение `any` допускает большинство присваиваний и операций без проверки формы. Удобно как лазейка, но «заражает» код: ошибки перестают ловиться. Использовать по минимуму.
- **`unknown`** – безопасный верхний тип. В `unknown` можно положить что угодно, но **использовать** значение нельзя, пока не сузишь его тип проверкой. Это заставляет писать безопасный код.
- **`never`** – нижний тип, «значений не бывает». Возникает как результат невозможной ветки или у функции, которая никогда не возвращает управление (бросает исключение или вечный цикл). Полезен для проверки исчерпываемости.

```ts
let a: any = 5;
a.foo.bar;          // компилируется, упадёт в рантайме

let u: unknown = 5;
// u.toFixed();      // ОШИБКА: сначала сузь тип
if (typeof u === "number") u.toFixed(); // OK

function fail(msg: string): never {
  throw new Error(msg); // не возвращает значение
}
```

Кратко: `any` – «доверяю, не проверяй»; `unknown` – «проверь, прежде чем использовать»; `never` – «сюда исполнение не дойдёт».

`fromAny` проходит проверку, но при входе `"5"` выбрасывает `TypeError`. Тело `fromUnknown` вызывает диагностику. `checked(5)` возвращает строку `"5"`. `any` можно присвоить многим типам, но даже `any` нельзя присвоить `never`. [Специальные типы в сигнатурах](https://www.typescriptlang.org/docs/handbook/2/functions.html#other-types-to-know-about)

## Q7. void и чем он отличается от undefined?

```ts
// tsc 6.0.3, strict: true. Проверяйте объявления независимо.
const callback: () => void = () => 7;
const result = callback();
function explicitVoid(): void { return 7; }
function explicitUndefined(): undefined {}
```

`void` – тип возвращаемого значения функции, которая **ничего осмысленного не возвращает**. `undefined` – конкретное значение (и одноимённый тип).

Главная тонкость: тип `void` для callback означает «возвращаемое значение игнорируется», поэтому функцию, которая *что-то* возвращает, можно передать туда, где ждут `() => void`:

```ts
type Logger = () => void;

const log: Logger = () => "ignored"; // OK: возвращаемое значение просто не используется

// Это важно для методов вроде forEach:
const arr: number[] = [];
[1, 2, 3].forEach(x => arr.push(x)); // push возвращает number, но callback ждёт void – ОК
```

При `strictNullChecks` значение `undefined` присваивается `void`, а значение статического типа `void` нельзя использовать как `undefined` без дополнительного уточнения. На практике `void` используют именно как тип возврата, а `undefined` – как реальное значение «ничего нет».

`callback` проходит проверку. У `result` статический тип `void`, а фактическое значение равно `7`. Явный `explicitVoid(): void` с `return 7` получает диагностику. С TypeScript 5.1 `explicitUndefined(): undefined` может завершиться без `return`. [Возврат void](https://www.typescriptlang.org/docs/handbook/2/functions.html#return-type-void), [TypeScript 5.1](https://www.typescriptlang.org/docs/handbook/release-notes/typescript-5-1.html#easier-implicit-returns-for-undefined-returning-functions)

## Q8. Что такое literal types?

```ts
// tsc 6.0.3, strict: true. Проверяйте вызовы независимо.
type HttpMethod = "GET" | "POST";
function request(method: HttpMethod, url: string) {}
let method = "GET";
const fixed = "GET";
request(method, "/api");
request(fixed, "/api");
```

**Литеральный тип** – это тип, состоящий из одного конкретного значения: не «любая строка», а именно `"GET"`. В сочетании с union это даёт компактные и безопасные перечисления допустимых значений.

```ts
type HttpMethod = "GET" | "POST" | "PUT" | "DELETE";

function request(method: HttpMethod, url: string) { /* ... */ }

request("GET", "/api");   // OK
request("FETCH", "/api"); // ОШИБКА: "FETCH" не входит в union
```

Тонкость с выводом: переменная, объявленная через `let`, расширяется до базового типа (`"GET"` → `string`), а через `const` – остаётся литералом. Чтобы зафиксировать литералы в объектах и массивах, применяют `as const` (см. [[typescript-interview#Q13]]).

`request(method, ...)` отвергается: у `method` тип `string`. Вызов с `fixed` проходит: тип `"GET"` входит в `HttpMethod`. [Литеральные типы](https://www.typescriptlang.org/docs/handbook/2/everyday-types.html#literal-types)

## Q9. Кортежи и чем они отличаются от массивов?

```ts
// tsc 6.0.3, strict: true. Проверяйте операции независимо.
const entry: [string, number] = ["age", 30];
const fixed: readonly [string, number] = ["age", 30];
entry[2];
entry.push(40);
fixed.push(40);
const scores: number[] = [30, 40];
```

Массив (`number[]`) – это произвольное количество элементов одного типа. **Кортеж** (`[string, number]`) описывает допустимую длину и тип каждой позиции на этапе проверки типов. В JavaScript кортеж остаётся массивом.

```ts
let scores: number[] = [1, 2, 3];          // массив: сколько угодно number
let entry: [string, number] = ["age", 30]; // кортеж: ровно string, потом number

// entry = [30, "age"]; // ОШИБКА: порядок типов не тот
```

Кортежи поддерживают опциональные и rest-элементы: `[string, number?]`, `[string, ...number[]]`. Их используют для возврата нескольких значений и в типизации React-хуков (`useState` возвращает `[value, setValue]`). С `as const` кортеж становится `readonly`, что защищает от случайной мутации.

`entry[2]` вызывает диагностику по статической форме кортежа. `entry.push(40)` разрешён и увеличит длину массива в рантайме. У `fixed` метод `push` недоступен в типе. [Кортежи](https://www.typescriptlang.org/docs/handbook/2/objects.html#tuple-types)

## Q10. enum — какие бывают и в чём подвох?

```ts
// tsc 6.0.3, target: ES2022, strict: true. Каждый случай отдельно.
// noEmit: false, noEmitOnError: true, isolatedModules: false,
// preserveConstEnums: false, erasableSyntaxOnly: false.
enum Direction { Up, Down }
enum Status { Active = "ACTIVE" }
const enum Mode { On = 1 }
console.log(Direction[0], Status.Active, Mode.On);
// Проверяйте это объявление отдельно от запуска JS.
const invalid: Direction = 42;
function fromNumber(n: number): Direction { return n; }
```

`enum` – именованный набор констант. Бывают числовые и строковые.

```ts
enum Direction { Up, Down }        // числовой: Up=0, Down=1
enum Status { Active = "ACTIVE", Closed = "CLOSED" } // строковый
```

Подводные камни:

- **Числовой `enum` генерирует объект в рантайме** и делает обратное отображение (`Direction[0] === "Up"`). Сгенерированный объект доступен программе в рантайме.
- **`const enum`** при обычной сборке `tsc` может подставлять значения в места использования. `preserveConstEnums: true` сохраняет также объявление рантайм-объекта. С `isolatedModules: true` важное ограничение касается ссылок на ambient `const enum` из деклараций.
- Начиная с TypeScript 5.0 все enum являются union enum. В современном компиляторе неподходящий числовой литерал отвергается, а совместимость с широким `number` сохраняется.

Поэтому многие предпочитают **union литеральных типов** (`type Status = "ACTIVE" | "CLOSED"`) или объект с `as const`: union стирается, а объект остаётся обычным объектом без автоматического обратного отображения. `enum` оправдан, когда нужна именно рантайм-сущность с обратным отображением.

Для запуска первого вызова исключите строку с `invalid` из файла. Эта строка вызывает диагностику, и при `noEmitOnError: true` компилятор не выпускает JS. Без этой строки вызов выведет `Up ACTIVE 1`. В обратном отображении участвует числовой `Direction`; у строкового `Status` есть только отображение имени в значение. При указанных флагах `Mode.On` подставляется как `1`, объект `Mode` отсутствует. `Direction = 42` отвергается, а параметр широкого типа `number` проходит проверку совместимости. [Enums](https://www.typescriptlang.org/docs/handbook/enums.html), [TypeScript 5.0](https://www.typescriptlang.org/docs/handbook/release-notes/typescript-5-0.html#all-enums-are-union-enums), [preserveConstEnums](https://www.typescriptlang.org/tsconfig/preserveConstEnums.html)

## Q11. (!) Как работает вывод типов?

```ts
// tsc 6.0.3, strict: true. Аннотаций и контекста извне нет.
let n = 42;
const s = "hi";
const obj = { kind: "hi" };
const doubles = [1, 2, 3].map(x => x * 2);
```

`TypeScript` старается вывести типы сам, чтобы не приходилось аннотировать всё подряд. Источники вывода:

- **Инициализатор переменной:** `let x = 3` → `x: number`.
- **Возвращаемое значение функции:** выводится из `return`.
- **Контекстная типизация:** тип ожидаемого callback подсказывает типы его параметров.

```ts
let n = 42;            // number (по значению)
const s = "hi";        // "hi" (const → литеральный тип)

[1, 2, 3].map(x => x * 2); // x выведен как number из типа массива
```

Важное различие **let vs const**: `const` сохраняет узкий литеральный тип, `let` расширяет до базового (`"hi"` → `string`), потому что `let`-переменную можно переприсвоить. Хорошая практика – полагаться на вывод для локальных значений, но **явно аннотировать** публичные сигнатуры функций и границы модулей: так контракт зафиксирован и ошибки локализуются.

Здесь `n: number`, `s: "hi"`, `obj.kind: string`, `x: number` и `doubles: number[]`. `const` фиксирует привязку `obj`, но его свойство остаётся изменяемым. [Вывод типов](https://www.typescriptlang.org/docs/handbook/type-inference.html)

## Q12. (!) Что такое type assertion и чем оно опасно?

```ts
// tsc 6.0.3, strict: true, target: ES2022. Node.js 20.
type User = { name: string };
const raw = '{"name":42}';
const value: unknown = JSON.parse(raw);
const user = value as User;
console.log(user.name.toUpperCase());
```

**Type assertion** (`value as Type`) – это указание компилятору «доверься мне, тип именно такой». Проверки при этом не происходит: вы берёте ответственность на себя.

```ts
const el = document.getElementById("app") as HTMLInputElement;
el.value = "x"; // компилятор верит, что это input

const data = JSON.parse(raw) as User; // НИКТО не проверил, что raw действительно User
```

Опасность: assertion **не делает рантайм-проверку**. Если реальная форма данных не совпала (синтаксически корректный JSON с неверной формой, элемент оказался `div`), ошибка вылезет позже и в другом месте. Поэтому:

- Не используйте `as` для «починки» ошибок типов – обычно это сигнал, что тип описан неверно.
- Для внешних данных вместо `as` делайте настоящую валидацию (type guard или схема, см. [[typescript-interview#Q32]]).
- `as any` и двойное `as unknown as T` – крайняя мера, маркер технического долга.

Утверждение проходит статическую проверку, но при вызове `toUpperCase()` возникает `TypeError`: в JSON поле `name` числовое. Сам `as` стирается, компилятор допускает утверждения между достаточно связанными типами, включая утверждение из `unknown`. [Type assertions](https://www.typescriptlang.org/docs/handbook/2/everyday-types.html#type-assertions)

## Q13. (!) Что делает const assertion?

```ts
// tsc 6.0.3, strict: true. Проверьте присваивания независимо.
const path = ["/home"];
const ordinary = { method: "GET" };
const config = { method: "GET", path, retry: [1, 2] } as const;
config.method = "POST";
config.path.push("/profile");
config.retry.push(3);
```

`as const` препятствует расширению литеральных типов в выражении. Свойства объектных литералов получают `readonly`, литералы массивов становятся `readonly`-кортежами.

```ts
const a = { method: "GET" };          // { method: string }
const b = { method: "GET" } as const; // { readonly method: "GET" }

const arr1 = [1, 2];           // number[]
const arr2 = [1, 2] as const;  // readonly [1, 2] (кортеж)
```

Зачем это нужно:

- Зафиксировать допустимые значения как литеральный union (`typeof arr2[number]` → `1 | 2`).
- Передать конфиг туда, где ждут конкретные литералы, а не расширенные `string`/`number`.
- Защитить константы от мутации на уровне типов.

`as const` – частый приём, чтобы из обычного объекта получить «таблицу констант», по которой строят union типов без отдельного `enum`.

У `ordinary.method` тип `string`, у `config.method` тип `"GET"` и модификатор `readonly`. Присваивание `config.method` и вызов `config.retry.push` получают диагностику. Ссылка `path` сохраняет тип `string[]`, поэтому `config.path.push` проходит и меняет общий массив. `as const` не вызывает `Object.freeze`. [Const assertions](https://www.typescriptlang.org/docs/handbook/release-notes/typescript-3-4.html#const-assertions)

## Q14. (!) interface или type — что выбрать?

```ts
// tsc 6.0.3, strict: true. Обе пары объявлений в одном модуле.
interface Options { url: string }
interface Options { retries: number }
type Id = string;
type Id = number;
type RequestId = string | number;
export {};
```

Обе конструкции описывают форму данных, и для объектов почти взаимозаменяемы. Различия:

| Возможность | `interface` | `type` |
|---|---|---|
| Описать объект/контракт класса | да | да |
| Union / intersection | нет | да (`A \| B`, `A & B`) |
| Кортежи, примитивы, mapped/conditional | нет | да |
| Declaration merging (доп. объявления) | да | нет |
| Композиция объекта | `interface B extends A` | `type B = A & {...}` |

Практическое правило:

- **`interface`** – для публичных контрактов объектов и классов, особенно если их могут расширять (в т.ч. через declaration merging для библиотек).
- **`type`** – когда нужны union, intersection, кортежи, утилитные и условные типы, алиасы примитивов.

```ts
interface User { id: number; name: string; }
type Id = string | number;                 // union – только через type
type Admin = User & { role: "admin" };     // intersection
```

На практике команды часто берут `interface` по умолчанию для объектов и `type` – для всего остального.

Два объявления `Options` сливаются. Два объявления `Id` дают ошибку повторного идентификатора, а `RequestId` описывает union. Интерфейс может расширить объектный алиас со статически известными членами. Класс может реализовать такой алиас через `implements`. [Interfaces and type aliases](https://www.typescriptlang.org/docs/handbook/2/everyday-types.html#differences-between-type-aliases-and-interfaces)

## Q15. Declaration merging и расширение интерфейсов?

```ts
// tsc 6.0.3, strict: true. Все объявления внутри одного модуля.
interface Options { url: string }
interface Options { retries: number }
interface HttpOptions extends Options { timeoutMs: number }
const base: Options = { url: "/api", retries: 2 };
const request: HttpOptions = { ...base };
export {};
```

**Declaration merging** позволяет совместимым объявлениям одного интерфейса в одной области слиться. Именованные namespace, функции, классы и enum поддерживают отдельные формы слияния.

```ts
interface Window {
  myGlobal: string;
}
// где-то ещё:
interface Window {
  anotherGlobal: number;
}
// Итог: Window содержит оба поля
```

Это активно используют для **расширения типов библиотек** – например, добавить поле в `Express.Request` или глобальный `Window`, не редактируя чужой код. `type`-алиасы так не умеют: повторное объявление с тем же именем – ошибка.

Обычное наследование интерфейсов делается через `extends`:

```ts
interface Animal { name: string; }
interface Dog extends Animal { breed: string; }
```

`base` соответствует слитому `Options`, а `request` не хватает `timeoutMs`. При расширении экспортируемого интерфейса другого модуля нужно попасть в его область через module augmentation и отдельно обеспечить реальное появление нового свойства. [Declaration merging](https://www.typescriptlang.org/docs/handbook/declaration-merging.html)

## Q16. Опциональные, readonly свойства и index signatures?

```ts
// tsc 6.0.3, strict: true, exactOptionalPropertyTypes: true,
// noUncheckedIndexedAccess: true. Проверяйте операции независимо.
interface Config {
  readonly id: number;
  name?: string;
  [key: string]: string | number;
}
const cfg: Config = { id: 1 };
cfg.id = 2;
cfg.name = undefined;
const value = cfg["region"];
```

- **Опциональные** (`?`) – свойство может отсутствовать. При `strictNullChecks` чтение даёт `T | undefined`, а допустимость явной записи `undefined` зависит от `exactOptionalPropertyTypes`.
- **`readonly`** запрещает запись при обращении через тип, в котором свойство объявлено только для чтения. Эта проверка действует при компиляции.
- **Index signature** – описывает объект с заранее неизвестными ключами.

```ts
interface Config {
  readonly id: number;     // только чтение
  name?: string;           // может отсутствовать
  [key: string]: unknown;  // тип всех значений строковых ключей
}
```

Тонкости: `readonly` – «поверхностный» (вложенные объекты всё ещё мутабельны). Index signature ослабляет проверку (любой ключ становится допустимым), поэтому злоупотреблять им не стоит – часто лучше `Record<K, V>` или `Map`.

Записи в `cfg.id` и `cfg.name` отвергаются по разным причинам. Чтобы разрешить явное `undefined` в этом объекте, нужно учесть и свойство, и индекс. С `exactOptionalPropertyTypes: true` добавьте `undefined` к обоим типам. При `exactOptionalPropertyTypes: false` достаточно добавить `undefined` к index signature, иначе объявление `name?` конфликтует с ней. У чтения `cfg["region"]` здесь тип `string | number | undefined`. Сигнатура индекса описывает тип значений и сама по себе не создаёт ключей.

При обращении по известному ключу `cfg["id"]` запись также запрещена. Если ключ имеет широкий тип `string`, компилятор проверяет запись по изменяемой индексной сигнатуре. Следующий фрагмент можно добавить после объявления `cfg`, исключив две отклонённые строки из вводной.

```ts
function set(k: string) {
  cfg[k] = "eu";
}

set("id");
console.log(cfg.id, typeof cfg.id);
```

Код компилируется с обоими флагами из вводной и печатает `eu string`. Статический тип `cfg.id` остаётся `number`. Чтобы динамическая запись сохраняла числовой `id`, держите его отдельно, а дополнительные поля записывайте в отдельный словарь `extras`. Если плоская форма обязательна, ограничьте запись через индекс. [Индексные сигнатуры](https://www.typescriptlang.org/docs/handbook/2/objects.html#index-signatures), [exactOptionalPropertyTypes](https://www.typescriptlang.org/tsconfig/exactOptionalPropertyTypes.html), [noUncheckedIndexedAccess](https://www.typescriptlang.org/tsconfig/noUncheckedIndexedAccess.html)

## Q17. (!) Union и intersection типы?

```ts
// tsc 6.0.3, strict: true.
type Named = { name: string };
type Aged = { age: number };
function readUnion(item: Named | Aged) { return item.age; }
function readIntersection(item: Named & Aged) { return item.age; }
```

- **Union (`A | B`)** – «или»: значение одного из типов. Доступны только **общие** для всех членов свойства, пока тип не сужен.
- **Intersection (`A & B`)** – «и»: значение, удовлетворяющее **обоим** типам одновременно (объединение всех свойств).

```ts
type Id = string | number;        // union: либо строка, либо число

interface Named { name: string; }
interface Aged { age: number; }
type Person = Named & Aged;       // intersection: и name, и age

const p: Person = { name: "Ann", age: 30 };
```

Интуиция, которая многих путает: union *расширяет* множество значений, но *сужает* доступный набор операций (только общее); intersection *сужает* множество значений, но *расширяет* набор свойств. Union – основа моделирования «одно из» (см. discriminated unions, [[typescript-interview#Q19]]).

Для чтения в `readUnion` нужно сначала сузить тип. Оператор `"age" in item` проверяет наличие поля. У структурного типа `Named` допустимы дополнительные поля. Например, переменная `const legacy = { name: "Ann", age: "old" }` подходит как `Named`. Аксессор, проверяющий только наличие `age`, вернёт для неё строку, хотя TypeScript выведет результат `number | undefined`. Для общего аксессора проверьте и тип значения. Следующий пример использует `Named` и `Aged` из вводной. [Структурная совместимость](https://www.typescriptlang.org/docs/handbook/type-compatibility.html), [сужение через in](https://www.typescriptlang.org/docs/handbook/2/narrowing.html#the-in-operator-narrowing).

```ts
function maybeAge(item: Named | Aged): number | undefined {
  if ("age" in item) {
    const age = item.age;
    if (typeof age === "number") return age;
  }
  return undefined;
}

const legacy = { name: "Ann", age: "old" };
console.log(maybeAge(legacy), maybeAge({ age: 30 }));
```

Вывод `undefined 30`. Для внешних данных сначала проверьте форму объекта на границе. Внутренние варианты с разным смыслом удобно различать по дискриминанту (см. [[typescript-interview#Q19]]).

`readIntersection` проходит: оба свойства обязательны. При пересечении несовместимых типов одноимённого поля, например `string & number`, его тип становится `never`. [Intersection types](https://www.typescriptlang.org/docs/handbook/2/objects.html#intersection-types)

## Q18. (!) Что такое narrowing и встроенные type guards?

```ts
// tsc 6.0.3, strict: true. Входы "", "ok", 0 и null.
function format(x: string | number | null) {
  if (typeof x === "string") return x.toUpperCase();
  if (x === null) return "missing";
  return x.toFixed(2);
}
```

**Narrowing** – это сужение типа внутри ветки кода на основе проверок. Компилятор анализирует поток управления и в каждой ветке знает более точный тип. Встроенные «охранники»:

- **`typeof`** – например, для распознавания строки или числа: `typeof x === "string"`.
- **`instanceof`** – для классов: `x instanceof Date`.
- **`in`** – наличие свойства: `"role" in user`.
- **проверка на `null`/`undefined`**, truthiness, сравнение с литералом.

```ts
function format(x: string | number) {
  if (typeof x === "string") {
    return x.toUpperCase(); // здесь x: string
  }
  return x.toFixed(2);      // здесь x: number
}
```

Narrowing – то, что делает union-типы удобными: вы описываете «одно из нескольких», а в коде компилятор сам подсказывает, какие операции доступны после проверки.

Результаты в порядке входов: `""`, `"OK"`, `"0.00"`, `"missing"`. Проверка `typeof x === "string"` сохраняет пустую строку в строковой ветке. Проверка на истинность поместила бы её и ноль в ложную ветку. Оператор `in` учитывает цепочку прототипов, а опциональный член может остаться в обеих ветках сужения. [Narrowing](https://www.typescriptlang.org/docs/handbook/2/narrowing.html)

## Q19. (!) Что такое discriminated unions?

```ts
// tsc 6.0.3, strict: true. Что изменится, если добавить
// { kind: "triangle"; base: number; height: number } к Shape?
type Shape =
  | { kind: "circle"; radius: number }
  | { kind: "square"; side: number };
function area(s: Shape): number {
  switch (s.kind) {
    case "circle": return Math.PI * s.radius ** 2;
    case "square": return s.side ** 2;
    default: { const rest: never = s; return rest; }
  }
}
```

**Discriminated (tagged) union** – паттерн моделирования «одно из нескольких состояний»: каждый член union имеет общее свойство-**дискриминант** с уникальным литеральным значением. По нему компилятор однозначно сужает тип.

```ts
type Shape =
  | { kind: "circle"; radius: number }
  | { kind: "square"; side: number };

function area(s: Shape): number {
  switch (s.kind) {
    case "circle": return Math.PI * s.radius ** 2; // s сужен до circle
    case "square": return s.side ** 2;             // s сужен до square
    default:
      const _exhaustive: never = s; // проверка исчерпываемости
      return _exhaustive;
  }
}
```

Бонус – **проверка исчерпываемости**: если позже добавить новый `kind`, присваивание оставшегося значения в `never` перестанет компилироваться, и компилятор укажет на необработанный случай. Это один из самых сильных приёмов `TS` для надёжных state-моделей.

Исходный `switch` исчерпывающий. При добавлении `triangle` тип `s` в `default` соответствует новой ветви, поэтому присваивание `rest: never` даёт диагностику. Это статическая гарантия для значения, уже соответствующего `Shape`. [Exhaustiveness checking](https://www.typescriptlang.org/docs/handbook/2/narrowing.html#exhaustiveness-checking)

## Q20. (!) Пользовательские type guards и предикаты is?

```ts
// tsc 6.0.3, strict: true. Сравните вызовы на { name: "Ann" },
// { name: 42 } и null. Каждый передан как unknown.
type User = { name: string };
function isUser(value: unknown): value is User {
  return typeof value === "object" && value !== null
    && "name" in value && typeof value.name === "string";
}
function show(value: unknown) {
  return isUser(value) ? value.name.toUpperCase() : "invalid";
}
function assertUser(value: unknown): asserts value is User {
  if (!isUser(value)) throw new Error("invalid user");
}
function requireName(value: unknown) {
  assertUser(value);
  return value.name;
}
```

Когда встроенных проверок мало, пишут **пользовательский type guard** – функцию с возвращаемым типом-предикатом `параметр is Тип`. Если она вернула `true`, компилятор сужает тип в вызывающем коде.

```ts
interface Cat { meow(): void; }
interface Dog { bark(): void; }

function isCat(pet: Cat | Dog): pet is Cat {
  return "meow" in pet;
}

function speak(pet: Cat | Dog) {
  if (isCat(pet)) pet.meow(); // pet сужен до Cat
  else pet.bark();            // pet сужен до Dog
}
```

Этот простой guard предполагает, что наличие `meow` надёжно различает варианты. Проверка наличия свойства сама по себе не проверяет его тип и не подходит для произвольного внешнего объекта.

Родственная конструкция – **assertion functions** (`asserts x is T`): они обещают, что после нормального завершения вызова условие выполнено. Обычно при провале проверки реализация бросает исключение.

```ts
function assertString(v: unknown): asserts v is string {
  if (typeof v !== "string") throw new Error("not a string");
}
```

Пользовательские guard-ы – стандартный способ безопасно работать с `unknown` и внешними данными.

`show` возвращает `"ANN"`, `"invalid"` и `"invalid"` соответственно. `requireName` возвращает `"Ann"` для первого входа и выбрасывает исключение для двух остальных. Явный предикат сообщает компилятору контракт обеих ветвей. Компилятор проверяет его типовую форму, но соответствие проверки заявленному типу зависит от автора. С TypeScript 5.5 предикат может выводиться автоматически для ряда простых функций, например `const isString = (x: unknown) => typeof x === "string"`. [Type predicates](https://www.typescriptlang.org/docs/handbook/2/narrowing.html#using-type-predicates), [TypeScript 5.5](https://www.typescriptlang.org/docs/handbook/release-notes/typescript-5-5.html#inferred-type-predicates)

## Q21. (!) Что такое generics и зачем они?

```ts
// tsc 6.0.3, strict: true. Какие типы выведены у a и b?
function identity<T>(value: T): T { return value; }
const a = identity<string>("hi");
const b = identity(42);
```

**Generics** – параметризация типом: код пишется один раз для «любого `T`», но типобезопасность сохраняется для каждого конкретного применения. Без них пришлось бы либо дублировать код, либо терять типы через `any`.

```ts
function identity<T>(value: T): T {
  return value;
}

const a = identity<string>("hi"); // T = string
const b = identity(42);            // T выведен как 42

interface Box<T> { value: T; }
const box: Box<number> = { value: 1 };
```

Зачем: контейнеры (`Array<T>`, `Promise<T>`, `Map<K, V>`), функции-утилиты, которые сохраняют связь между входным и выходным типом. Ключевое отличие от `any`: generic **запоминает** конкретный тип и проносит его через вызов, поэтому результат остаётся типизированным.

`a` имеет тип `string` из явного аргумента типа. `b` имеет литеральный тип `42`, поскольку `identity(42)` сохраняет литерал в этой позиции. В JavaScript эти вызовы используют одну функцию. [Generics](https://www.typescriptlang.org/docs/handbook/2/generics.html)

## Q22. Generic constraints через extends?

```ts
// tsc 6.0.3, strict: true. Проверяйте вызовы независимо.
function longest<T extends { length: number }>(a: T, b: T): T {
  return a.length >= b.length ? a : b;
}
const text = longest("abc", "de");
const list = longest([1, 2], [3]);
const invalid = longest(1, 2);
```

По умолчанию внутри generic-функции о `T` ничего не известно – нельзя обращаться к его свойствам. **Constraint** (`T extends X`) ограничивает `T` подходящими типами и открывает доступ к их членам.

```ts
function longest<T extends { length: number }>(a: T, b: T): T {
  return a.length >= b.length ? a : b;
}

longest("abc", "de");     // OK: у строк есть length
longest([1, 2], [3]);     // OK: у массивов есть length
// longest(1, 2);         // ОШИБКА: у number нет length
```

Частый приём – связать два параметра: `function pick<T, K extends keyof T>(obj: T, key: K): T[K]`. Здесь `K` ограничен ключами `T`, а возвращаемый тип – точный тип значения по этому ключу (см. [[typescript-interview#Q23]]).

Первые два вызова возвращают `"abc"` и `[1, 2]`. Третий получает диагностику: у `number` отсутствует `length`. Ограничение даёт право читать `length`, но создать произвольный `T` из объекта вида `{ length: 1 }` нельзя: у конкретного `T` могут быть дополнительные обязательные поля. [Generic constraints](https://www.typescriptlang.org/docs/handbook/2/generics.html#generic-constraints)

## Q23. (!) keyof и indexed access types?

```ts
// tsc 6.0.3, strict: true. Проверяйте вызовы независимо.
interface User { id: number; name: string }
function get<T, K extends keyof T>(obj: T, key: K): T[K] {
  return obj[key];
}
const user: User = { id: 1, name: "Ann" };
const value = get(user, "name");
get(user, "email");
```

- **`keyof T`** даёт union всех ключей типа `T`.
- **Indexed access** `T[K]` – тип значения по ключу `K`.

```ts
interface User { id: number; name: string; }

type Keys = keyof User;       // "id" | "name"
type NameType = User["name"]; // string

function get<T, K extends keyof T>(obj: T, key: K): T[K] {
  return obj[key];
}

const u: User = { id: 1, name: "Ann" };
const n = get(u, "name"); // тип string, не any
get(u, "email");          // ОШИБКА: нет такого ключа
```

Эта пара – фундамент «типобезопасного доступа по ключу» и большинства утилитных типов: `keyof` перечисляет ключи, `T[K]` достаёт типы значений, а вместе они позволяют писать обобщённый код, не теряя точные типы.

`keyof User` здесь равен `"id" | "name"`. Первый вызов даёт `string`, второй отвергается. При строковой index signature `keyof` включает `string | number`, поскольку ключи вида `0` и `"0"` обращаются к одному свойству. [keyof](https://www.typescriptlang.org/docs/handbook/2/keyof-types.html), [indexed access](https://www.typescriptlang.org/docs/handbook/2/indexed-access-types.html)

## Q24. (!) Какие есть utility types?

```ts
// tsc 6.0.3, strict: true. Проверьте тип view и результат Object.keys.
interface User { id: number; name: string; email: string }
const user = { id: 1, name: "Ann", email: "ann@example.test" };
const view: Omit<User, "email"> = user;
console.log(Object.keys(view));
```

Встроенные **utility types** – готовые трансформации типов. Самые ходовые:

- **`Partial<T>`** – все поля опциональны; **`Required<T>`** – все обязательны.
- **`Readonly<T>`** – все поля только для чтения.
- **`Pick<T, K>`** – выбрать подмножество ключей; **`Omit<T, K>`** – исключить ключи.
- **`Record<K, V>`** – объект с ключами `K` и значениями `V`.
- **`Exclude<U, X>` / `Extract<U, X>`** – фильтрация union.
- **`NonNullable<T>`** – убрать `null`/`undefined`.
- **`ReturnType<F>` / `Parameters<F>`** – тип результата и кортеж аргументов функции.
- **`Awaited<T>`** – тип, к которому разрешается `Promise`.

```ts
interface User { id: number; name: string; email: string; }

type UserPatch = Partial<User>;          // все поля опциональны
type PublicUser = Omit<User, "email">;   // без email
type UsersById = Record<number, User>;   // словарь
```

Многие из этих типов выражены через mapped и conditional types (см. [[typescript-interview#Q25]], [[typescript-interview#Q26]]) – их полезно понимать, чтобы при необходимости писать свои.

`view.email` недоступно через статический тип `view`, но `Object.keys(view)` выводит `["id", "name", "email"]`: `Omit` не создаёт новый объект и не удаляет поля. Для исключения поля из результата сериализации его нужно убрать на уровне значения. [Utility types](https://www.typescriptlang.org/docs/handbook/utility-types.html)

## Q25. (!) Что такое conditional types?

```ts
// tsc 6.0.3, strict: true. Сравните получившиеся типы A и B.
type ToArray<T> = T extends unknown ? T[] : never;
type ToSingleArray<T> = [T] extends [unknown] ? T[] : never;
type A = ToArray<string | number>;
type B = ToSingleArray<string | number>;
```

**Conditional type** выбирает один из двух типов по условию совместимости: `T extends U ? X : Y` – «если `T` присваиваем к `U`, то `X`, иначе `Y`».

```ts
type IsString<T> = T extends string ? "yes" : "no";
type A = IsString<string>; // "yes"
type B = IsString<number>; // "no"
```

Дистрибутивность по union зависит от формы условия. Если проверяемое выражение слева от `extends` является параметром типа `T` и ему передан union, условие применяется к каждому члену по отдельности.

```ts
type ToArray<T> = T extends any ? T[] : never;
type R = ToArray<string | number>; // string[] | number[]
```

Условные типы – основа многих утилитных (`Exclude`, `Extract`, `ReturnType`) и способ выражать сложные типовые правила. В паре с `infer` (см. [[typescript-interview#Q27]]) они умеют «вытаскивать» типы из других типов.

`A` равен `string[] | number[]`, `B` равен `(string | number)[]`. Дистрибуция происходит, когда слева от `extends` стоит сам параметр типа. Обёртка в кортеж проверяет union целиком. `NonNullable<T>` в стандартной библиотеке TypeScript 6.0.3 реализован пересечением `T & {}`. [Distributive conditional types](https://www.typescriptlang.org/docs/handbook/2/conditional-types.html#distributive-conditional-types)

## Q26. Что такое mapped types?

```ts
// tsc 6.0.3, strict: true. Выведите ключи и типы их значений.
type Getters<T> = {
  [K in keyof T as `get${Capitalize<string & K>}`]: () => T[K];
};
interface User { id: number; name: string }
type Result = Getters<User>;
```

**Mapped type** строит новый тип, проходя по ключам существующего: `{ [K in keyof T]: ... }`. На этом построены `Partial`, `Readonly`, `Record`.

```ts
type MyPartial<T> = { [K in keyof T]?: T[K] };
type MyReadonly<T> = { readonly [K in keyof T]: T[K] };

interface User { id: number; name: string; }
type OptionalUser = MyPartial<User>; // { id?: number; name?: string }
```

Можно добавлять и снимать модификаторы через `+`/`-` (`-readonly`, `-?`) и переименовывать ключи через `as`:

```ts
type Getters<T> = {
  [K in keyof T as `get${Capitalize<string & K>}`]: () => T[K];
};
// Getters<User> = { getId: () => number; getName: () => string }
```

Mapped types вместе с template literal types дают мощные трансформации форм данных без дублирования.

`Result` содержит `getId: () => number` и `getName: () => string`. `as` в mapped type переименовывает ключи (TypeScript 4.1+). Такой тип требует функции в присваиваемом значении, но сам их не создаёт. [Mapped types](https://www.typescriptlang.org/docs/handbook/2/mapped-types.html)

## Q27. Для чего нужен infer?

```ts
// tsc 6.0.3, strict: true. Сравните типы A, B и C.
type ElementType<T> = T extends readonly (infer U)[] ? U : T;
type A = ElementType<string[]>;
type B = ElementType<number>;
type C = ElementType<readonly ["id", 5]>;
```

`infer` объявляет «типовую переменную» внутри conditional type, чтобы **захватить** часть типа. Компилятор сам подставит в неё подходящий тип.

```ts
type ElementType<T> = T extends (infer U)[] ? U : T;
type A = ElementType<string[]>; // string
type B = ElementType<number>;   // number (не массив – вернулся сам тип)

// Упрощённая модель ReturnType для функции:
type MyReturnType<F> = F extends (...args: any[]) => infer R ? R : never;
type R = MyReturnType<() => { id: number }>; // { id: number }
```

`infer` – способ «распаковать» тип: достать тип элемента массива, тип результата функции, тип, к которому разрешается `Promise`, и т.д. Это основной инструмент метапрограммирования на типах.

В видимом примере `A = string`, `B = number`, `C = "id" | 5`. Для `ReturnType` перегруженной функции вывод идёт из последней доступной сигнатуры, без выбора перегрузки по аргументам. [Inferring within conditional types](https://www.typescriptlang.org/docs/handbook/2/conditional-types.html#inferring-within-conditional-types)

## Q28. Как работает перегрузка функций?

```ts
// tsc 6.0.3, strict: true. Проверяйте три вызова независимо.
function parse(value: string): string[];
function parse(value: number): number[];
function parse(value: string | number): string[] | number[] {
  return typeof value === "string" ? value.split("") : [value];
}
function calls(input: string | number) {
  const a = parse("ab");
  const b = parse(42);
  const c = parse(input);
}
```

`TypeScript` позволяет описать несколько **сигнатур** одной функции (overloads), а затем – одну реализацию, совместимую со всеми ними. Вызывающий код видит только сигнатуры-перегрузки, не реализацию.

```ts
function parse(value: string): string[];
function parse(value: number): number[];
function parse(value: string | number): string[] | number[] {
  return typeof value === "string" ? value.split("") : [value];
}

const a = parse("ab"); // string[]
const b = parse(42);   // number[]
```

Тонкости: сигнатура реализации не видна снаружи и должна быть достаточно общей, чтобы покрыть все перегрузки. Часто вместо overloads проще и читаемее обойтись union-типами или generics – перегрузки оправданы, когда связь вход→выход нельзя выразить иначе.

Первые два вызова дают `string[]` и `number[]`, результаты `["a", "b"]` и `[42]`. Третий получает диагностику: аргумент `string | number` не подходит целиком ни к одной видимой сигнатуре. Чтобы принять union, добавьте явную перегрузку с таким аргументом или опишите один подходящий публичный контракт. В JS останется одно тело с проверкой `typeof`. [Function overloads](https://www.typescriptlang.org/docs/handbook/2/functions.html#function-overloads)

## Q29. Модификаторы доступа и parameter properties?

```ts
// tsc 6.0.3, strict: true, target: ES2022, erasableSyntaxOnly: false.
// Сопоставьте диагностику TS и форму экземпляра в выпущенном JS.
// Для просмотра JS при диагностике: noEmitOnError: false.
class User {
  #quota = 3;
  constructor(public readonly id: number, private name: string) {}
}
const u = new User(1, "Ann");
console.log(u.name, Object.hasOwn(u, "id"), Object.hasOwn(u, "#quota"));
```

Классы в `TS` поддерживают модификаторы:

- **`public`** (по умолчанию) – доступно везде.
- **`private`** ограничивает доступ через точку за пределами класса при проверке типов. TypeScript допускает доступ к такому члену через строковый литерал в скобках, например `u["name"]`. В JavaScript это обычное свойство. [Мягкая приватность](https://www.typescriptlang.org/docs/handbook/2/classes.html#private).
- **`protected`** – внутри класса и наследников.
- **`readonly`** – на уровне типов ограничивает запись объявлением поля и конструктором.

Для настоящей приватности в рантайме есть нативные `#private`-поля (нативные при `target: ES2022`), которые недоступны извне даже в скомпилированном `JS`.

**Parameter properties** – сокращение: модификатор в параметре конструктора сразу объявляет и инициализирует поле.

```ts
class User {
  constructor(
    public readonly id: number,
    private name: string,
  ) {}
  // эквивалент объявления полей + this.id = id; this.name = name;
}
```

Это одна из немногих конструкций, которые **генерируют код** в рантайме (присваивание полей), а не стираются.

`u.name` даёт диагностику `private`. Если всё же выпустить JS с указанными флагами, строка выведет `Ann true false`: `name` и `id` обычные свойства, а `#quota` хранится как приватный элемент JS. `readonly` допускает инициализацию при объявлении или в конструкторе. Parameter properties отвергаются при `erasableSyntaxOnly: true`. [Classes](https://www.typescriptlang.org/docs/handbook/2/classes.html), [erasableSyntaxOnly](https://www.typescriptlang.org/tsconfig/erasableSyntaxOnly.html)

## Q30. (!) Что такое strict mode в tsconfig?

```ts
// tsc 6.0.3. Сравните strict: true и strict: true с
// strictNullChecks: false. Остальные параметры те же.
// noUncheckedIndexedAccess и exactOptionalPropertyTypes не заданы.
const title: string = undefined;
const input: any = 5;
const labels: string[] = [];
const first = labels[0];
```

Флаг `"strict": true` в `tsconfig.json` включает набор настроек компилятора TypeScript. JavaScript strict mode регулирует семантику выполнения JS. За его применение со стороны компилятора отвечает `alwaysStrict`, один из флагов семейства `strict`. Самые важные из них:

- **`strictNullChecks`** – `null`/`undefined` не входят в другие типы автоматически; их нужно учитывать явно. Это главный защитник от ошибок «cannot read property of undefined».
- **`noImplicitAny`** – запрещает неявный `any`: даёт диагностику там, где компилятор иначе неявно использовал бы `any`, например у параметра функции без аннотации и контекстного типа.
- **`strictFunctionTypes`** – контравариантная проверка параметров типов функций, с исключением для объявлений методов и конструкторов.
- **`strictPropertyInitialization`** – проверяет инициализацию полей класса, чьи типы не допускают `undefined`.
- **`strictBindCallApply`**, **`noImplicitThis`**, **`alwaysStrict`**, **`useUnknownInCatchVariables`**.

```jsonc
{
  "compilerOptions": {
    "strict": true,        // включает весь набор
    "target": "ES2022",
    "module": "ESNext"
  }
}
```

Явное `strict: true` фиксирует настройку при смене версии компилятора. `noUncheckedIndexedAccess` добавляет `undefined` к результатам чтения неизвестных ключей по сигнатуре индекса и элементов массива по индексу.

С первым набором параметров `title` получает диагностику; индивидуальный `strictNullChecks: false` её снимает. Явный `any` допускается в обоих случаях, а у `first` статический тип `string`; фактически пустой массив даёт `undefined`. С TypeScript 6.0 `strict` включён по умолчанию, в 5.9 по умолчанию выключен. `strictBuiltinIteratorReturn` также входит в семейство строгих проверок. `exactOptionalPropertyTypes` и `noUncheckedIndexedAccess` включаются отдельно. [TypeScript 6.0](https://www.typescriptlang.org/docs/handbook/release-notes/typescript-6-0.html#simple-default-value-changes), [TSConfig strict](https://www.typescriptlang.org/tsconfig/strict.html)

## Q31. Что такое .d.ts и DefinitelyTyped?

```ts
// tsc 6.0.3, strict: true, module: NodeNext, target: ES2022.
// verbatimModuleSyntax: false, noEmit: false. Node.js 20.
// Файлы лежат рядом. В каталоге и его родителях нет package.json.
// math.d.ts:
export declare function add(a: number, b: number): number;
// main.ts, отдельный файл:
import { add } from "./math.js";
console.log(add(2, 3));
// Файла math.js нет ни в исходниках, ни в каталоге сборки.
```

**`.d.ts`** (declaration file) – файл деклараций без реализации. Он может объявлять типы, а также типы значений, функций и классов, которые должны существовать в рантайме. Он описывает форму существующего `JavaScript`-кода, чтобы `TS` знал его типы.

```ts
// math.d.ts
export declare function add(a: number, b: number): number;
```

Зачем нужны:

- Библиотеки на `TS` поставляют `.d.ts` рядом со скомпилированным `JS` – потребитель получает типы из коробки.
- Для библиотек на чистом `JS` типы публикуются отдельно в **DefinitelyTyped** – огромном репозитории, откуда они ставятся как пакеты `@types/имя-пакета` (например, `@types/node`, `@types/lodash`).
- Компилятор сам генерирует `.d.ts` при `"declaration": true`.

Если для пакета нет типов и нет `@types/...`, можно написать локальный `.d.ts` с минимальными объявлениями или временно объявить модуль через `declare module`.

TypeScript подставляет расширение при разрешении импорта `./math.js` и находит `math.d.ts`. В этом каталоге NodeNext выпускает `main.js` в формате CommonJS. При запуске `require("./math.js")` даёт `MODULE_NOT_FOUND`. С `verbatimModuleSyntax: true` показанный импорт вызвал бы диагностику уже при проверке TypeScript в CommonJS. [Подстановка расширений](https://www.typescriptlang.org/docs/handbook/modules/reference.html#file-extension-substitution), [verbatimModuleSyntax](https://www.typescriptlang.org/tsconfig/verbatimModuleSyntax.html).

Файл деклараций сообщает компилятору типы экспортов. Реализацию должен поставлять сам пакет или проект. `declare module "name";` без описания экспортов даёт временную заглушку с `any`. [Declaration files](https://www.typescriptlang.org/docs/handbook/declaration-files/introduction.html)

## Q32. (!) Почему типы нельзя проверять в рантайме?

```ts
// tsc 6.0.3, strict: true, target: ES2022. Вход задан строкой.
interface User { id: number; name: string }
const body = '{"id":"7","name":"Ann"}';
const user = JSON.parse(body) as User;
console.log(typeof user.id, user.id === 7);
```

Потому что типы **стираются** при компиляции (type erasure, см. [[typescript-interview#Q3]]): в готовом `JavaScript` нет ни `interface`, ни generic-параметров. Значит, данные, пришедшие извне (HTTP-ответ, `localStorage`, ввод пользователя), `TypeScript` сам по себе **не валидирует** – он лишь верит аннотации.

```ts
type User = { id: number; name: string };
const user = JSON.parse('{"id":"7","name":"Ann"}') as User; // компилятор поверил, проверки НЕТ
// Несоответствие может проявиться при дальнейшем использовании значения.
```

Как с этим жить:

- **Валидировать на границе** с помощью схемных библиотек (`zod`, `io-ts`, `valibot`): они проверяют данные в рантайме и одновременно выводят `TS`-тип.
- Писать **пользовательские type guards** (см. [[typescript-interview#Q20]]) для ручной проверки.
- Не подменять валидацию `as`-утверждением – оно лишь подавляет ошибку компиляции, но не защищает в рантайме.

```ts
import { z } from "zod";
const UserSchema = z.object({ id: z.number(), name: z.string() });
const user = UserSchema.parse(JSON.parse('{"id":"7","name":"Ann"}')); // упадёт, если форма не та
```

Правило: типы защищают *внутреннюю* согласованность кода; *внешние* данные нужно валидировать явно.

Вводная выведет `string false` даже при `strict: true`. JSON синтаксически корректен, но поле `id` строковое. Схема из разбора отвергнет такой объект по типу `id`. [Type assertions](https://www.typescriptlang.org/docs/handbook/2/everyday-types.html#type-assertions), [Zod: parsing data](https://zod.dev/basics#parsing-data)

## Q33. (!) Какие минусы и подводные камни у TypeScript?

```ts
// tsc 6.0.3, strict: true, target: ES2022. Локальный адаптер
// вернул объект с numeric id, а потребитель ожидает строку.
function load(): any { return { id: 7 }; }
const id: string = load().id;
console.log(id.toUpperCase());
```

- **Шаг сборки и инструментарий.** Нужно определить, где выпускается JavaScript, где проверяются типы и какие параметры `tsconfig` использует CI. На больших проектах `tsc` может быть медленным.
- **Сложность системы типов.** Conditional/mapped/template-типы мощные, но трудночитаемые; легко переусложнить и получить «type-астрономию», которую никто в команде не понимает.
- **Типы стираются.** Нет рантайм-защиты внешних данных (см. [[typescript-interview#Q32]]) – нужна отдельная валидация.
- **Лазейки `any`.** Один `any` (часто из нетипизированной библиотеки) тихо «разъедает» типобезопасность вокруг.
- **Качество сторонних типов.** `@types/...` могут отставать от версии библиотеки, быть неполными или неверными.
- **Структурная типизация удивляет.** Совместимость по форме иногда пропускает логически разные типы (нужен branding для номинальности).
- **Ложное чувство безопасности.** «Компилируется» не значит «корректно»: типы не ловят логические ошибки и не заменяют тесты.

Вызов проходит статическую проверку, но падает с `TypeError`. Объявление результата `load(): unknown` заставило бы явно проверить наличие и тип `id` до передачи значения дальше. Даже корректный контракт библиотеки полезно дополнять тестом, если код зависит от поведения на конкретных данных. [unknown](https://www.typescriptlang.org/docs/handbook/2/functions.html#unknown)

## See also

- [JavaScript](https://developer.mozilla.org/ru/docs/Web/JavaScript) – базовый язык, над которым строится TypeScript
- [Java Generics](../java/java-generics-interview.md) – дженерики в номинально типизированном языке для сравнения
- [Kotlin](../kotlin/kotlin-interview.md) – другой статически типизированный язык с выводом типов
- [Go](../go/go-interview.md) – структурная типизация интерфейсов в другом языке
- [REST API](../../api/http-rest-interview.md) – где особенно важна валидация внешних данных
- [Unit Testing](../../testing/unit-testing-interview.md) – типы не заменяют тесты
