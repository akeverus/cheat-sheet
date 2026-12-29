---
title: "Вопросы на собеседовании: Эффект-системы в Scala (Cats Effect, ZIO)"
description: "Эффект-системы Scala: IO-монада, fibers, отмена, Resource, typed-errors, конкурентные примитивы, tagless final, Cats Effect vs ZIO"
tags:
  - interview
  - programming-languages
  - scala-effects
type: "interview"
difficulty: "intermediate"
aliases:
  - "Эффект-системы в Scala (Cats Effect, ZIO) interview"
  - "Эффект-системы в Scala (Cats Effect, ZIO) собеседование"
  - "Эффект-системы в Scala (Cats Effect, ZIO) вопросы"
related:
  - "[[scala-effects]]"
updated: "2026-12-13"
---

# Вопросы на собеседовании: `Эффект-системы в Scala (Cats Effect, ZIO)`

Эффект-системы — это библиотеки (`Cats Effect`, `ZIO`), которые позволяют описывать побочные эффекты (ввод-вывод, конкурентность, состояние) как чистые неизменяемые значения, а не выполнять их немедленно. На собеседовании по Scala-бэкенду эта тема проверяет, понимаете ли вы referential transparency, fibers, отмену, безопасное управление ресурсами и различия моделей `Cats Effect` и `ZIO`.

Дата последнего обновления: 2026-12-13

Примеры рассчитаны на Scala 3.3.6 на JVM, Cats Effect 3.6.3, ZIO и ZIO Streams 2.1.21, FS2 3.12.2. Версии закреплены для воспроизводимости. Фрагменты разных вопросов независимы.

## Полезные ссылки

### Официальная документация

- [Cats Effect: Concepts](https://typelevel.org/cats-effect/docs/concepts) — fibers, отмена, structured concurrency
- [Cats Effect: Resource](https://typelevel.org/cats-effect/docs/std/resource) — безопасное управление ресурсами
- [ZIO: Summary](https://zio.dev/overview/summary/) — модель `ZIO[R, E, A]`
- [ZIO: Typed Errors Guarantees](https://zio.dev/reference/error-management/typed-errors-guarantees/) — гарантии типизированных ошибок
- [Baeldung: Эффект-системы в Scala (Cats Effect, ZIO)](https://www.baeldung.com/scala/cats-effects-intro) — туториал

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы: зачем эффект-системы и IO-монада**
- [Q1. (!) Зачем нужны эффект-системы и при чём тут referential transparency?](#q1--зачем-нужны-эффект-системы-и-при-чём-тут-referential-transparency)
- [Q2. (!) Что такое IO-монада и чем `IO[A]` отличается от обычного выполнения?](#q2-placeholder)
- [Q3. В чём разница между `IO.delay`, `IO.pure` и `IO.apply`?](#q3-в-чём-разница-между-iodelay-iopure-и-ioapply)
- [Q4. Как устроен тип `ZIO[R, E, A]` и что значат три параметра?](#q4-placeholder)

**Конкурентность: fibers, отмена, structured concurrency**
- [Q5. (!) Что такое fiber и чем он отличается от потока ОС?](#q5--что-такое-fiber-и-чем-он-отличается-от-потока-ос)
- [Q6. Как работают `fork`/`join` и `start` для fibers?](#q6-как-работают-forkjoin-и-start-для-fibers)
- [Q7. (!) Что такое отмена (cancellation) и structured concurrency?](#q7--что-такое-отмена-cancellation-и-structured-concurrency)
- [Q8. Чем `parMapN`, `race` и `both` отличаются друг от друга?](#q8-чем-parmapn-race-и-both-отличаются-друг-от-друга)

**Ресурсы и обработка ошибок**
- [Q9. (!) Что такое `Resource` и паттерн `bracket`?](#q9--что-такое-resource-и-паттерн-bracket)
- [Q10. Как устроена обработка ошибок в Cats Effect через `MonadError`?](#q10-как-устроена-обработка-ошибок-в-cats-effect-через-monaderror)
- [Q11. Что такое typed errors в ZIO и чем канал `E` лучше исключений?](#q11-что-такое-typed-errors-в-zio-и-чем-канал-e-лучше-исключений)

**Примитивы, абстракции и запуск**
- [Q12. Зачем нужны `Ref`, `Deferred`/`Promise` и `Semaphore`?](#q12-зачем-нужны-ref-deferredpromise-и-semaphore)
- [Q13. (!) Что такое паттерн Tagless Final?](#q13--что-такое-паттерн-tagless-final)
- [Q14. Что такое `IOApp` и `ZIOAppDefault` и зачем нужен runtime?](#q14-что-такое-ioapp-и-zioappdefault-и-зачем-нужен-runtime)
- [Q15. Чем Cats Effect отличается от ZIO?](#q15-чем-cats-effect-отличается-от-zio)
- [Q16. Что такое потоковая обработка через `fs2.Stream` и `ZStream`?](#q16-что-такое-потоковая-обработка-через-fs2stream-и-zstream)

## Q1. (!) Зачем нужны эффект-системы и при чём тут referential transparency?

```scala
import cats.effect.IO

val eager = println("eager")
val pair = (eager, eager)
val step = IO(println("io"))
val run = step *> step
// Scala 3.3.6 на JVM, Cats Effect 3.6.3. Сравните исходный фрагмент
// и вариант, где каждое обращение к eager и step заменено выражением
// из правой части соответствующего объявления. Удалите исходные
// объявления val eager и val step в этом варианте.
// Какие строки появятся при построении и при одном запуске run в каждом варианте?
```

Ссылочная прозрачность позволяет заменить выражение его значением без изменения наблюдаемого поведения. В исходном фрагменте объявление `val eager` печатает «eager» один раз. Кортеж получает два готовых значения `()`. После подстановки с удалением объявления кортеж вычисляет два вызова `println("eager")` и при построении появляются две строки. Если оставить объявление и добавить два вызова в кортеж, при построении появятся три строки. [Scala 3, объявления значений](https://docs.scala-lang.org/scala3/book/taste-vars-data-types.html)

`step` хранит описание печати. В обоих фрагментах построение эффектов и композиция `run` проходят без печати «io». В исходном фрагменте `run` последовательно выполняет одно описание дважды. После подстановки и удаления `val step` он последовательно выполняет два отдельно построенных описания. Один запуск `run` в каждом случае печатает «io» дважды. Кортеж `(step, step)` только хранит два описания. Чтобы выполнить их, нужна композиция эффектов и запуск итогового `IO`.

Ссылочная прозрачность относится к построению и композиции описаний. Произвольный код Scala вне описания по-прежнему может выполнять побочные эффекты. [Cats Effect 3.6.3, IO](https://github.com/typelevel/cats-effect/blob/v3.6.3/core/shared/src/main/scala/cats/effect/IO.scala)

<a id="q2-placeholder"></a>

## Q2. (!) Что такое IO-монада и чем `IO[A]` отличается от обычного выполнения?

```scala
import cats.effect.IO

var count = 0
val next = IO { count += 1; count }
val program = for {
  a <- next
  b <- next.map(_ * 10)
} yield (a, b)
// Один fiber; запустите program дважды подряд при исходном count = 0.
```

`IO[A]` описывает вычисление, которое при интерпретации может вернуть `A`, завершиться ошибкой или быть отменено. Вычисление может также не завершиться. `flatMap` задаёт следующий эффект по результату предыдущего, `map` преобразует успешное значение. В `for` второй шаг зависит от успешного завершения первого.

Построение `program` оставляет `count = 0`. Первый запуск даёт `(1, 20)`, второй даёт `(3, 40)`. Само переиспользование `next` результат не кеширует. При необходимости совместного вычисления отдельно задают область мемоизации, например получают внутренний `IO` из `next.memoize` и переиспользуют его внутри этой области.

Диалог можно описать теми же шагами через `IO.println("Введите имя:")`, `IO.readLine` и `IO.println(s"Привет, $name")`. При запуске через `IOApp` появится приглашение. После ввода «Ada» следующий шаг напечатает «Привет, Ada». [Cats Effect 3.6.3, IO](https://github.com/typelevel/cats-effect/blob/v3.6.3/core/shared/src/main/scala/cats/effect/IO.scala)

## Q3. В чём разница между `IO.delay`, `IO.pure` и `IO.apply`?

```scala
import cats.effect.IO

def read(label: String): Int = { println(label); 7 }
val a = IO.pure(read("A"))
val b = IO.delay(read("B"))
val c = IO(read("C"))
// После построения дважды последовательно запустите a *> b *> c.
// Какие метки появятся на каждом этапе?
```

| Форма | Вычисление аргумента | Применение |
|---|---|---|
| `IO.pure(a)` | Scala вычисляет аргумент до вызова | Поднять готовое значение в `IO` |
| `IO.delay(thunk)` | При запуске, каждый раз заново | Отложить синхронное неблокирующее действие |
| `IO(thunk)` | То же, что `IO.delay` | Короткая форма записи |

При построении печатается A, при каждом запуске B, затем C. Если `read("A")` бросит исключение, оно произойдёт при вызове `pure` снаружи `IO`. Нефатальное исключение в `delay` становится ошибкой эффекта. Для синхронного блокирующего API предназначен `IO.blocking` (Q5).

В ZIO 2.1.21 `ZIO.succeed(expr)` принимает выражение по имени и откладывает вычисление. Оно предназначено для вычисления без ожидаемой ошибки. Выброшенное нефатальное исключение становится дефектом. `ZIO.attempt(expr)` тоже откладывает вычисление и переводит обычное нефатальное исключение в канал `Throwable`. `val value = expr`, вычисленное снаружи, остаётся немедленным в обоих случаях. [Cats Effect 3.6.3, конструкторы IO](https://github.com/typelevel/cats-effect/blob/v3.6.3/core/shared/src/main/scala/cats/effect/IO.scala), [ZIO 2.1.21, конструкторы эффектов](https://github.com/zio/zio/blob/v2.1.21/core/shared/src/main/scala/zio/ZIO.scala)

<a id="q4-placeholder"></a>

## Q4. Как устроен тип `ZIO[R, E, A]` и что значат три параметра?

```scala
import zio.*

trait UserRepo {
  def contains(id: Long): Boolean
}
case class User(id: Long)
case object Missing
def find(id: Long): ZIO[UserRepo, Missing.type, User] =
  ZIO.serviceWithZIO[UserRepo] { repo =>
    if (repo.contains(id)) ZIO.succeed(User(id)) else ZIO.fail(Missing)
  }
// Репозиторий знает только id = 1. Как запустить find(1) и find(2)?
```

`R` задаёт требования к окружению. Здесь `ZIO.serviceWithZIO` берёт `UserRepo` из него. `E` описывает тип ожидаемого отказа, `A` тип успешного значения. `Any` в позиции `R` означает отсутствие требований к окружению. `Nothing` в позиции `E` исключает типизированный отказ, оставляя возможность дефекта и прерывания (Q11).

Например, `val layer: ULayer[UserRepo] = ZLayer.succeed[UserRepo]((id: Long) => id == 1)`. После `provideLayer(layer)` требование `UserRepo` снято. Запуск `find(1).provideLayer(layer).either` даёт `Right(User(1))`, запуск аналогичного эффекта для `2` даёт `Left(Missing)`. Модель `R => Either[E, A]` годится как схема типов. Полный runtime также учитывает состояние выполнения, конкурентность, прерывание и составные причины завершения.

Псевдонимы ZIO: `UIO[A] = ZIO[Any, Nothing, A]`, `Task[A] = ZIO[Any, Throwable, A]`, `RIO[R, A] = ZIO[R, Throwable, A]`, `zio.IO[E, A] = ZIO[Any, E, A]`. Последний отличается от `cats.effect.IO[A]`. [ZIO 2.x, ZIO](https://zio.dev/reference/core/zio/), [ZIO 2.x, ZLayer](https://zio.dev/reference/contextual/zlayer/)

## Q5. (!) Что такое fiber и чем он отличается от потока ОС?

```text
Scala 3/JVM, Cats Effect 3.6.3. Fiber A ждёт пустой Deferred.get.
Fiber B вызывает синхронный JDBC-метод через IO.delay. Драйвер ждёт сокет.
Оба запущены на compute-пуле. Что в каждом случае происходит с потоком
и какое изменение подходит для B?
```

Fiber планируется рантаймом поверх потоков JVM. При ожидании `Deferred.get`, `IO.sleep` или `join` рантайм может припарковать fiber и использовать worker для другой работы. Когда значение готово, fiber становится доступен для исполнения. Поток до и после ожидания может различаться. Вытеснение платформенного потока планировщиком ОС и передача управления между fibers рантаймом находятся на разных уровнях.

Блокирующий JDBC-вызов внутри `IO.delay` удерживает compute-worker до возврата. `IO.blocking` переносит его на пул для блокирующих операций. Там поток всё равно занят, а отмена fiber обычно дожидается возврата вызова. `IO.interruptible` передаёт прерывание потоку, поэтому результат зависит от реакции API. В ZIO 2.x есть `ZIO.attemptBlocking` и варианты с прерыванием или явно указанным действием отмены. `IO.sleep` отличается и от `IO.delay(Thread.sleep(...))`, и от `IO.blocking(Thread.sleep(...))`.

Число fibers, объём памяти и пропускная способность зависят от состояния, нагрузки и runtime. Долгое синхронное вычисление внутри одного шага всё ещё может задержать worker. [Cats Effect 3, модель потоков](https://typelevel.org/cats-effect/docs/thread-model), [Cats Effect 3, блокирующие операции](https://typelevel.org/cats-effect/docs/faq), [ZIO 2.x, импорт эффектов](https://zio.dev/overview/creating-effects/)

## Q6. Как работают `fork`/`join` и `start` для fibers?

```text
Запущены отдельные fibers с одним из трёх исходов: значение 42, ошибка boom
или отмена до результата. Ожидающий fiber сам не отменяется.
Сравните Cats Effect 3.6.3: start, join и joinWithNever.
В ZIO 2.1.21 отдельно сравните fork, await и join.
```

`start` и `fork` возвращают хэндл, не ожидая результата задачи. Это позволяет выполнить другую работу и позже семантически ждать завершения. В Cats Effect `fiber.join` возвращает `IO[OutcomeIO[A]]`. Успех содержит эффект с результатом, ошибка представлена `Errored`, отмена представлена `Canceled`. `joinWithNever` извлекает успешное значение, пробрасывает ошибку, а на отменённой задаче ждёт бесконечно, пока само ожидание не отменят. Для выбора иной реакции есть `joinWith(onCancel)`.

```scala
import cats.effect.IO

val program: IO[Int] =
  IO.pure(42).background.use { join =>
    join.flatMap(_.embedNever)
  }
```

При запуске `program` возвращает 42. `background` даёт `Resource`, удерживающий fiber в пределах `use`. Обычный `start` не связывает время жизни с родителем. Отмена одного `join` не отменяет задачу, которую он ждёт.

В ZIO 2.1.21 `fiber.await` возвращает `Exit[E, A]` внутри эффекта без типизированной ошибки. `fiber.join` возвращает `A` или переносит причину неуспеха в ожидающий эффект, включая прерывание. Обычный `fork` привязан к породившему fiber, а `forkScoped` привязан к `Scope` (Q7). [Cats Effect 3.6.3, Fiber](https://github.com/typelevel/cats-effect/blob/v3.6.3/kernel/shared/src/main/scala/cats/effect/kernel/Fiber.scala), [ZIO 2.x, Joining and Awaiting](https://zio.dev/reference/fiber/joining/)

## Q7. (!) Что такое отмена (cancellation) и structured concurrency?

```text
Родитель и ребёнок работают внутри запущенного приложения.
Родитель является обычным fiber. Runtime работает и после его завершения.
Ребёнок вошёл в use собственного ресурса и ждёт сигнал в пустом Deferred.get
(Cats Effect 3.6.3) или Promise.await (ZIO 2.1.21). Ожидание не маскировано.
Release печатает «release» и успешно завершается.

Шаг 1: родитель выходит из локальной области (background.use или Scope,
если этот вариант её использует). Шаг 2: завершается сам родитель.
Сигнал никто не посылает, других запросов отмены нет.
Когда ребёнок продолжает ждать и когда виден «release» для start,
background.use, fork и forkScoped?
```

```mermaid
flowchart TD
    Start["Родитель запускает задачу"] --> Active["Задача вошла в use"]
    Active --> Wait["Ребёнок ждёт сигнал без маски"]
    Wait --> Boundary["Шаг 1. Родитель выходит из локальной области"]
    Boundary --> End["Шаг 2. Родительский fiber завершается"]
    End --> Runtime["Runtime приложения продолжает работать"]
```

В структурированной конкурентности время жизни задачи ограничено областью владельца. В Cats Effect 3.6.3 ребёнок от `start` продолжит ждать после обоих шагов. Чтобы остановить его, владелец хэндла может вызвать `cancel`. При `background.use` выход из области на шаге 1 отменяет ребёнка и ждёт его финализатор. К моменту выхода уже виден «release».

В ZIO 2.1.21 ребёнок от обычного `fork` продолжает ждать на шаге 1. При завершении родителя на шаге 2 он прерывается, а родитель ждёт очистки. При `forkScoped` прерывание и очистка происходят при закрытии заданного `Scope` на шаге 1. `forkDaemon` привязывает задачу к глобальной области. [Cats Effect 3.6.3, GenSpawn](https://github.com/typelevel/cats-effect/blob/v3.6.3/kernel/shared/src/main/scala/cats/effect/kernel/GenSpawn.scala), [ZIO 2.1.21, fork и forkScoped](https://github.com/zio/zio/blob/v2.1.21/core/shared/src/main/scala/zio/ZIO.scala#L782-L825)

В Cats Effect следующий пример печатает «release», затем «after». Сигнал `entered` исключает гонку, при которой отмена могла бы произойти до регистрации финализатора.

```scala
import cats.effect.{Deferred, IO, Resource}

val scoped: IO[Unit] =
  for {
    entered <- Deferred[IO, Unit]
    signal  <- Deferred[IO, Unit]
    task = Resource.make(IO.unit)(_ => IO.println("release")).use { _ =>
      entered.complete(()).void *> signal.get
    }
    _ <- task.background.use(_ => entered.get)
    _ <- IO.println("after")
  } yield ()
```

`cancel` и `interrupt` ожидают завершения соответствующей отмены. Защищённый участок может отсрочить её на неопределённое время. В Cats Effect `IO.uncancelable` маскирует отмену, а `poll` внутри него восстанавливает прежнее состояние маски для выбранного действия. В ZIO для аналогичного контроля есть `uninterruptibleMask` и `restore`. Отмена кооперативна и не выполняет откат уже отправленного запроса или записанного файла. [Cats Effect 3, Spawn](https://typelevel.org/cats-effect/docs/typeclasses/spawn), [Cats Effect 3, MonadCancel](https://typelevel.org/cats-effect/docs/typeclasses/monadcancel), [ZIO 2.x, interruption](https://zio.dev/reference/fiber/interruption/)

## Q8. Чем `parMapN`, `race` и `both` отличаются друг от друга?

```text
Cats Effect 3.6.3. Для каждой комбинации запустите эффекты A и B заново.
A первым полностью завершается со значением "profile", включая завершение
собственных финализаторов. Когда комбинация получает исход A, B ещё
ждёт в отменяемом участке. Если комбинация запрашивает отмену B, тот всё
ещё ждёт к моменту запроса. Без отмены B позже вернёт 3. Его финализатор
в обоих случаях печатает «release B» и успешно завершается.
Внешней отмены нет.

Сравните результаты (a, b).parMapN((name, n) => s"$name:$n"),
IO.both(a, b) и IO.race(a, b). Может ли вызывающий код получить результат
до «release B»? Повторите сравнение, если A первым полностью завершается
с ошибкой boom. B и внешняя среда ведут себя так же.
```

`(a, b).parMapN(f)` после двух успехов применяет `f`. `IO.both(a, b)` возвращает пару в порядке аргументов. В сценарии `parMapN((name, n) => s"$name:$n")` даёт `"profile:3"`, `both` даёт `("profile", 3)`. В обоих случаях вызывающий код получает результат после «release B». Для `parMapN` нужен `cats.syntax.all.*`. В Cats Effect 3.6.3 параллельный экземпляр для пары использует `both`, затем применяет функцию к результатам. [Cats Effect 3.6.3, GenSpawnInstances](https://github.com/typelevel/cats-effect/blob/v3.6.3/kernel/shared/src/main/scala/cats/effect/kernel/instances/GenSpawnInstances.scala#L46-L64)

`IO.race(a, b)` при первом успехе возвращает `Left` или `Right` по стороне победителя. При первой ошибке поднимает её. В обоих случаях он отменяет ещё работающего конкурента и ждёт его завершения. В сценарии успех даёт `Left("profile")` после финализатора B. Если A первым завершился с `boom`, все три комбинации отменяют ещё работающий B и поднимают ошибку после «release B». Конкурентный старт сам по себе не обещает одновременное исполнение на отдельных ядрах.

Если A первым завершился с `Outcome.Canceled`, реализация `race` в 3.6.3 сначала вызывает `cancel` второго fiber, затем читает его `join`. Если B всё ещё находится в отменяемом ожидании, он завершит очистку с исходом `Canceled`, и гонка тоже отменится. Если B успел завершиться до того, как отмена подействовала, гонка вернёт `Right(3)` при успехе B или поднимет его ошибку. Когда оба исхода `Canceled`, замаскированная гонка может остаться в ожидании навсегда. `both` при первой отмене вызывает `cancel` второго fiber и завершает весь составной эффект отменой при открытой маске. [Cats Effect 3.6.3, GenSpawn](https://github.com/typelevel/cats-effect/blob/v3.6.3/kernel/shared/src/main/scala/cats/effect/kernel/GenSpawn.scala#L370-L503)

`raceOutcome` тоже отменяет второго участника и ждёт очистки, а исход первого, включая `Canceled`, возвращает как данные. `racePair` передаёт хэндл второй задачи вызывающему коду, который отвечает за её дальнейшую жизнь. Если передать в `race` эффекты `a.attempt` и `b.attempt`, ошибки `Throwable` станут значениями `Left` внутри успешных исходов участников. Отмена остаётся отдельным исходом.

`IO.race(fetch, IO.sleep(2.seconds))` даёт отдельную ветку для таймера. Если побеждает таймер, ожидание очистки может растянуть фактическое время до возврата. В ZIO 2 `race` ориентирован на первый успех и позволяет другой стороне успешно завершиться после ошибки конкурента. [Cats Effect 3.6.3, IO](https://github.com/typelevel/cats-effect/blob/v3.6.3/core/shared/src/main/scala/cats/effect/IO.scala), [ZIO 2.1.21, race](https://github.com/zio/zio/blob/v2.1.21/core/shared/src/main/scala/zio/ZIO.scala)

## Q9. (!) Что такое `Resource` и паттерн `bracket`?

```text
Cats Effect 3.6.3. Resource составлен последовательно: сначала файл,
потом соединение. Каждый успешный acquire регистрирует свой release.
Рассмотрите отдельно: use упал; второй acquire упал; fiber отменён
после входа в use. Какие release запустятся и в каком порядке?
```

`bracket(acquire)(use)(release)` связывает освобождение с временем жизни успешно полученного ресурса. Для `IO` можно записать `openFile.bracket(readFile)(closeFile)`. `Resource` хранит acquire/release как составное описание, а `use` открывает область использования. Последовательные ресурсы освобождаются в обратном порядке. Если второй acquire упал, освобождается только первый. При ошибке use или отмене после его начала запускаются оба release: соединение, затем файл.

```scala
import cats.effect.{IO, Resource}

def managed(name: String): Resource[IO, String] =
  Resource.make(IO.println(s"open $name").as(name))(
    value => IO.println(s"close $value")
  )

val combined = for {
  file <- managed("file")
  conn <- managed("conn")
} yield (file, conn)

val failedUse = combined.use { _ =>
  IO.raiseError[Unit](new IllegalStateException("boom"))
}.attempt
```

Запуск `failedUse` печатает `open file`, `open conn`, `close conn`, `close file` и возвращает `Left`. При обычном `Resource.make` acquire и release защищены от отмены. `makeFull` позволяет открыть отменяемый участок acquire через `poll`. Частично выделенные внутри acquire ресурсы требуют собственной очистки. Удобно выделять каждый отдельным `Resource`.

`guarantee` задаёт финализатор для всех исходов, `onCancel` только для отмены. Гарантия охватывает запуск зарегистрированного финализатора при управляемом завершении. Успешное закрытие зависит от самого release, а принудительное завершение процесса прерывает работу runtime. Если вернуть файловый хэндл из `use`, его срок жизни уже закончится до следующего шага. В ZIO 2 этому соответствует `ZIO.acquireRelease` внутри `ZIO.scoped`. [Cats Effect 3.6.3, Resource](https://github.com/typelevel/cats-effect/blob/v3.6.3/kernel/shared/src/main/scala/cats/effect/kernel/Resource.scala), [ZIO 2.x, Scope](https://zio.dev/reference/resource/scope/)

## Q10. Как устроена обработка ошибок в Cats Effect через `MonadError`?

```scala
import cats.effect.IO

val boom = new IllegalArgumentException("bad")
val source: IO[Int] = IO.raiseError(boom)
val a = source.attempt
val b = source.handleErrorWith(_ => IO.pure(0)).attempt

// Что вернут a и b? Отдельно: отмена вместо ошибки источника.
// Попадёт ли отмена в attempt?
```

Для `IO` Cats Effect `MonadError[IO, Throwable]` описывает операции над ошибками, а `MonadThrow[IO]` обозначает ту же специализацию. `raiseError` создаёт неуспешный эффект. Обычный `map` или `flatMap` после отказа пропускает продолжение успешной ветки.

`attempt` превращает ошибку в `Left(boom)` внутри успешного `IO`. Поэтому `a` даёт `Left(boom)`, а `b` даёт `Right(0)` после восстановления. `handleErrorWith` и `recoverWith` выбирают новый эффект, причём `recoverWith` использует частичную функцию. `redeem` и `redeemWith` задают обе ветки, успех и ошибку. Отмена остаётся отдельным исходом. `attempt` её не ловит, состояние наблюдается через `join`, а очистку при отмене задаёт `onCancel`.

Доменные отказы можно передавать как `IO[Either[DomainError, A]]` или компоновать через `EitherT[IO, DomainError, A]`. У базового `IO` по-прежнему есть канал `Throwable` для технических ошибок. [Cats Effect 3.6.3, IO](https://github.com/typelevel/cats-effect/blob/v3.6.3/core/shared/src/main/scala/cats/effect/IO.scala), [Cats, EitherT](https://typelevel.org/cats/datatypes/eithert.html)

## Q11. Что такое typed errors в ZIO и чем канал `E` лучше исключений?

```scala
import zio.*

case object Missing
val expected: IO[Missing.type, Int] = ZIO.fail(Missing)
val broken: UIO[Int] = ZIO.die(new IllegalStateException("boom"))
val interrupted: UIO[Int] = ZIO.interrupt
// Эффекты запускаются независимо. Что увидит обработчик типизированной
// ошибки, а что покажет Exit?
```

`E` отражает ожидаемые отказы, которые можно обработать или оставить в типе вызывающей функции. Для `expected` выражение `expected.catchAll(_ => ZIO.succeed(0))` имеет канал `Nothing` и возвращает 0. Компилятор проверяет совместимость типов при композиции. Сохранить ошибку в сигнатуре и передать её дальше тоже корректно.

- `ZIO.fail(Missing)` даёт типизированный отказ `Cause.Fail`.
- `broken` даёт дефект `Cause.Die`. У него нет значения `E`, которое мог бы обработать `catchAll`.
- `interrupted` завершается с причиной прерывания. И дефект, и прерывание возможны при `E = Nothing`.

Прямой вызов `broken.catchAll(...)` или `interrupted.catchAll(...)` в этом примере не компилируется. Оба эффекта имеют тип `UIO[Int]`, а комбинатор требует `CanFail[E]`. Для `E = Nothing` такого свидетельства нет. [ZIO, проверка CanFail](https://zio.dev/can_fail/)

`exit` позволяет наблюдать `Exit`, где неуспешный результат несёт `Cause[E]`. Причина может объединять последовательные и параллельные сбои, включая ошибку тела и дефект финализатора. Для прикладного fallback обычно выбирают конкретный ожидаемый отказ. Диагностика полного `Cause` служит отдельной цели. [ZIO 2.x, гарантии канала E](https://zio.dev/reference/error-management/typed-errors-guarantees/), [ZIO 2.x, Cause](https://zio.dev/reference/core/cause/)

## Q12. Зачем нужны `Ref`, `Deferred`/`Promise` и `Semaphore`?

```text
Cats Effect 3.6.3. Два вычисления конкурентно прибавляют по 1 к общему
счётчику, который начинается с 0. Его читают после обоих обновлений.
Как обновлять счётчик, чтобы обе прибавки сохранились?

В другом сценарии fiber ждёт значения в пустом Deferred[String].
Эффект complete("A") полностью выполнился до вызова complete("B").
Что вернёт каждая публикация и какое значение получит ожидающий fiber?

У внешнего API один слот. Первый запрос падает, уже заняв слот.
Как ограничить параллелизм и что должно произойти со слотом после сбоя?
```

`Ref[F, A]` хранит текущее значение. Два атомарных `update(_ + 1)` дают 2 после завершения обоих fibers. Отдельный `get`, затем `set` может потерять обновление. Функции `update` и `modify` должны оставаться чистыми, так как при конкуренции рантайм может вычислить их повторно. Наблюдение `get` само по себе не ждёт изменения.

`Deferred[F, A]` начинается пустым. `get` приостанавливает fiber до первого успешного `complete`. Повторное завершение возвращает `false`. В ZIO `Promise[E, A]` также одноразовый, но может передать типизированный отказ через `fail`.

```scala
import cats.effect.{Deferred, IO}

val publication = for {
  ready  <- Deferred[IO, String]
  first  <- ready.complete("A")
  second <- ready.complete("B")
  value  <- ready.get
} yield (first, second, value)
```

`publication` даёт `(true, false, "A")`. При двух конкурентных публикациях порядок начала вызовов сам по себе ничего не гарантирует. Побеждает первое успешное атомарное обновление пустого состояния через CAS. Например, если A начал первым, а B первым перевёл состояние в заполненное, B вернёт `true`, A вернёт `false`, а `get` даст `"B"`. [Cats Effect 3.6.3, Deferred.complete](https://github.com/typelevel/cats-effect/blob/v3.6.3/kernel/shared/src/main/scala/cats/effect/kernel/Deferred.scala#L157-L190)

До публикации можно запустить ожидающий fiber и связать его область жизни с `background.use`. Для ограничения конкуренции `Semaphore[IO](1)` и `sem.permit.use(_ => request)` возвращают разрешение при ошибке или отмене запроса. Следующий запрос сможет войти после освобождения. Связка `Ref` и `Deferred` подходит для set-once-кеша, если владелец вычисления публикует и неуспешный исход или освобождает ожидающих при отмене. [Cats Effect 3, Ref](https://typelevel.org/cats-effect/docs/std/ref), [Deferred](https://typelevel.org/cats-effect/docs/std/deferred), [Semaphore](https://typelevel.org/cats-effect/docs/std/semaphore), [ZIO 2.x, Promise](https://zio.dev/reference/concurrency/promise/)

## Q13. (!) Что такое паттерн Tagless Final?

```text
UserRepo[F[_]] имеет find(id): F[Option[User]] и save(user): F[Unit].
Регистрация вызывает find, а при None сохраняет пользователя.
Рабочий репозиторий использует IO, тестовый ведёт журнал без БД.
Какие операции над F нужны общему коду и как проверить обе ветки?
```

В Tagless Final алгебра задаёт операции над абстрактным конструктором `F[_]`. Интерпретатор выполняет их в конкретном эффекте. `register` требует `Monad[F]` для выбора продолжения по результату `find` и для успешного пустого действия. В рабочей версии репозиторий может возвращать `IO`, в тесте `State` с журналом вызовов. При `register(repo, User(7))` тестовый журнал содержит `find(7), save(7)` при `None` и только `find(7)` при `Some(User(7))`.

```scala
import cats.Monad
import cats.syntax.all.*

case class User(id: Long)
trait UserRepo[F[_]] {
  def find(id: Long): F[Option[User]]
  def save(u: User): F[Unit]
}

def register[F[_]: Monad](repo: UserRepo[F], user: User): F[Unit] =
  repo.find(user.id).flatMap {
    case Some(_) => Monad[F].pure(())
    case None    => repo.save(user)
  }
```

Расширять ограничения стоит по нужным операциям. `Sync[F]` позволяет отложить синхронное действие. Для создания fiber нужны другие возможности, например `Spawn[F]`. В Scala 3 пример использует `F[_]` и context bound. Указание `Monad[F]` ограничивает набор операций над `F`, а прямой вызов побочного действия средствами Scala остаётся возможным. Реализация `find` и `save` двумя вызовами сама по себе не даёт атомарной регистрации при конкуренции. [Cats, Monad](https://typelevel.org/cats/typeclasses/monad.html), [Cats Effect 3, Sync](https://typelevel.org/cats-effect/docs/typeclasses/sync), [Scala 3, context bounds](https://docs.scala-lang.org/scala3/reference/contextual/context-bounds.html)

## Q14. Что такое `IOApp` и `ZIOAppDefault` и зачем нужен runtime?

```text
Два отдельных JVM-приложения. В одном главный эффект типизирован
как IO[ExitCode] (Cats Effect 3.6.3), в другом как
ZIO[Any, Throwable, Unit] (ZIO 2.1.21). Оба должны напечатать «ready».
Кто запускает эти значения, где выполняются fibers и как задаётся
код выхода?
```

В Cats Effect runtime интерпретирует `IO`, планирует fibers, обслуживает таймеры и отмену. `IOApp` передаёт программе аргументы и запускает эффект из `run`. У `IOApp.Simple` достаточно `IO[Unit]` для основного сценария.

```scala
import cats.effect.{ExitCode, IO, IOApp}

object CatsMain extends IOApp {
  def run(args: List[String]): IO[ExitCode] =
    IO.println("ready").as(ExitCode.Success)
}
```

В ZIO `ZIOAppDefault` даёт стандартный runtime и окружение приложения. `run` может вернуть `Unit`. Успешный запуск в примере печатает `ready` и завершается с кодом 0. Для явного кода в ZIO есть `exit` на `ZIOApp`.

```scala
import zio.*

object ZioMain extends ZIOAppDefault {
  def run: ZIO[Any, Throwable, Unit] =
    Console.printLine("ready")
}
```

Обычная библиотечная функция возвращает описание эффекта. Если приложение встраивается в чужой runtime или требует императивной границы, Cats Effect предлагает `Dispatcher` для перехода к внешнему коду, а ZIO предоставляет `Runtime.unsafe`. На JVM shutdown hook Cats Effect 3.6.3 запрашивает отмену главного fiber и ждёт её завершения в пределах настроенного `shutdownHookTimeout`. При бесконечном значении ожидание без тайм-аута. Для очистки отдельно запущенной работы свяжите её с областью владельца, например через `background.use` внутри главного эффекта. [Cats Effect 3.6.3, IOApp](https://github.com/typelevel/cats-effect/blob/v3.6.3/core/jvm/src/main/scala/cats/effect/IOApp.scala#L510-L521), [ZIO 2.x, ZIOApp](https://zio.dev/reference/core/zioapp/)

## Q15. Чем Cats Effect отличается от ZIO?

```text
Один сервис читает пользователя из UserRepo. Бизнес-отказ Missing
должен оставаться видимым в сигнатуре. В тесте нужен репозиторий в памяти.
Сравните Cats Effect 3.6.3 и ZIO 2.1.21 по типу эффекта, передаче
зависимости и границе, на которой подменяется реализация.
```

| Аспект | Cats Effect 3 | ZIO 2 |
|---|---|---|
| Базовый тип | `IO[A]` с каналом `Throwable` | `ZIO[R, E, A]` |
| Доменный отказ `Missing` | `IO[Either[Missing, User]]` или `EitherT[IO, Missing, User]` | `ZIO[UserRepo, Missing, User]` |
| Зависимость `UserRepo` | Например, аргумент функции или конструктора | Например, `R` и `provideLayer` либо обычный конструктор |
| Выбор эффекта для логики | `IO` напрямую либо абстракция `F[_]` с нужными тайпклассами | `ZIO` напрямую либо абстракция при наличии соответствующих экземпляров |
| Вход в программу | `IOApp` | `ZIOAppDefault`, `ZIOApp` |

Например, для Cats Effect сервис `UserRepo[IO]` можно передать в конструктор и заменить реализацию в тесте. В ZIO эффект из Q4 можно запустить с тестовым `ZLayer`, который содержит только пользователя 1. В обоих случаях вызов для пользователя 2 даёт ожидаемый отказ в выбранном представлении независимо от технической ошибки.

`zio-interop-cats` добавляет экземпляры тайпклассов Cats и Cats Effect для поддерживаемых типов ZIO. Это позволяет использовать параметризованные библиотеки при совместимых версиях и подходящих экземплярах. Подпись API, уже зафиксированная на конкретном `cats.effect.IO`, сама по себе от подключения interop не меняется. [Cats Effect 3, тайпклассы](https://typelevel.org/cats-effect/docs/typeclasses), [ZIO 2.x, ZLayer](https://zio.dev/reference/contextual/zlayer/), [ZIO Interop Cats](https://github.com/zio/interop-cats)

## Q16. Что такое потоковая обработка через `fs2.Stream` и `ZStream`?

```text
Scala 3/JVM, FS2 3.12.2 и ZIO Streams 2.1.21. В обоих конвейерах
управляемый ресурс пишет «open» при получении и «close» при освобождении.
Последовательный источник выдаёт по одному элементу 1, 2, 3, …,
потребитель печатает каждый полученный элемент. Без prefetch и буферов.
Что произойдёт при построении и при запуске с take(2)?
```

`fs2.Stream[F, A]` описывает выдачу элементов `A` и вычисления в `F`. `ZStream[R, E, A]` описывает поток с окружением `R`, ожидаемыми ошибками `E` и элементами `A`. Последовательные pull-конвейеры запрашивают данные по мере потребления. `map` преобразует элементы, `evalMap` в FS2 и `mapZIO` в ZIO Streams выполняют для каждого элемента эффект.

```scala
import cats.effect.IO
import fs2.Stream

val fs2Run: IO[Unit] =
  Stream.bracket(IO.println("open"))(_ => IO.println("close"))
    .flatMap(_ => Stream.iterate(1)(_ + 1).covary[IO])
    .take(2)
    .evalMap(n => IO.println(n))
    .compile.drain
```

```scala
import zio.*
import zio.stream.ZStream

val zioRun: Task[Unit] =
  ZStream.acquireReleaseWith(Console.printLine("open"))(
    _ => Console.printLine("close").orDie
  )
    .flatMap(_ => ZStream.iterate(1)(_ + 1))
    .take(2)
    .mapZIO(n => Console.printLine(n))
    .runDrain
```

Построение обоих эффектов не печатает ничего. Каждый запуск печатает `open`, `1`, `2`, `close`. Область владения связана с запуском потока. Ранний выход через `take` закрывает её, как и управляемое завершение при ошибке или отмене. Причина неуспеха самого освобождения обрабатывается по правилам соответствующей эффект-системы.

Backpressure и ограниченная память зависят от границ конвейера. `buffer` или конкурентные операторы могут читать заранее, а `compile.toList` и `runCollect` накапливают весь результат. Для внешнего источника, который сам толкает события, отдельно выбирают ограниченную очередь и политику переполнения. [FS2 3.12.2, Stream](https://github.com/typelevel/fs2/blob/v3.12.2/core/shared/src/main/scala/fs2/Stream.scala), [ZIO Streams 2.x, ресурсные потоки](https://zio.dev/reference/stream/zstream/resourceful-streams/)

---

## See also

- [Собеседование по Scala](scala-interview.md) — базовый язык, ФП-основы, типы, имплиситы
- [Корутины Kotlin](../kotlin/kotlin-coroutines-interview.md) — структурная конкурентность и отмена в Kotlin, аналог fibers
- [Project Reactor](../../reactive/project-reactor-interview.md) — реактивные потоки на JVM, backpressure, операторы
- [Reactive Streams](../../reactive/reactive-streams-interview.md) — стандарт асинхронных потоков с backpressure
- [Конкурентность в Java](../java/java-concurrency-interview.md) — потоки, синхронизация, модель памяти JVM
- [CompletableFuture в Java](../java/java-completable-future-interview.md) — асинхронная композиция эффектов в Java
