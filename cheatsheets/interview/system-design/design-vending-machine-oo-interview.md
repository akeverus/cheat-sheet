---
title: "OO Design: Дизайн торгового автомата"
description: "Низкоуровневый дизайн автомата продаж: State pattern, payment processing, change-making, inventory, thread safety, edge cases."
tags:
  - interview
  - system-design
  - design-vending-machine
  - oo-design
type: "interview"
difficulty: "intermediate"
aliases:
  - "Design Vending Machine interview"
  - "Vending Machine OO design"
  - "Дизайн автомата продаж собеседование"
  - "LLD Vending Machine"
updated: "2026-05-22"
---
# Вопросы на собеседовании: `OO Design — Vending Machine`

`Vending Machine` — **классическая задача на State pattern**. Главный фокус: state machine с явными переходами, no `if-else` на состояние, точная работа с деньгами (BigDecimal!), change-making algorithm, thread safety при concurrent restocking. Это **LLD-задача 30-45 мин**: показать чистый OO-дизайн, паттерны GoF и понимание edge cases (jam, out-of-change, power failure).

## Полезные ссылки

- [Refactoring Guru — State pattern](https://refactoring.guru/design-patterns/state)
- [Refactoring Guru — Strategy pattern](https://refactoring.guru/design-patterns/strategy)
- [GoF Design Patterns (книга)](https://en.wikipedia.org/wiki/Design_Patterns)
- [Java BigDecimal — почему не float для денег](https://docs.oracle.com/javase/8/docs/api/java/math/BigDecimal.html)
- [Change-making problem (Wikipedia)](https://en.wikipedia.org/wiki/Change-making_problem)
- [Canonical coin systems (Xuan Cai)](https://arxiv.org/abs/0809.0400)

## Содержание

**Requirements**
- [Q1. Функциональные и нефункциональные требования (!)](#q1-функциональные-и-нефункциональные-требования-)
- [Q2. Действующие лица и сценарии использования](#q2-действующие-лица-и-сценарии-использования)

**Классы и responsibilities**
- [Q3. Ключевые сущности: VendingMachine, Product, Inventory, Slot](#q3-ключевые-сущности-vendingmachine-product-inventory-slot)
- [Q4. Деньги: Coin, Note, способ оплаты (!)](#q4-деньги-coin-note-способ-оплаты-)
- [Q5. Почему деньги — это BigDecimal/центы, а не float (!)](#q5-почему-деньги--это-bigdecimalценты-а-не-float-)

**UML class diagram**
- [Q6. UML-диаграмма классов](#q6-uml-диаграмма-классов)

**State machine**
- [Q7. Состояния и переходы (Idle → ProductSelected → ...) (!)](#q7-состояния-и-переходы-idle--productselected---)
- [Q8. State pattern: интерфейс + 6 конкретных классов (!)](#q8-state-pattern-интерфейс--6-конкретных-классов-)
- [Q9. Защита от недопустимых действий: что блокировать в каждом состоянии](#q9-защита-от-недопустимых-действий-что-блокировать-в-каждом-состоянии)

**Sequence flows**
- [Q10. Основной сценарий: выбор → оплата → выдача → сдача](#q10-основной-сценарий-выбор--оплата--выдача--сдача)
- [Q11. Отмена в середине оплаты — возврат денег](#q11-отмена-в-середине-оплаты--возврат-денег)
- [Q12. Нет товара и недостаточно денег](#q12-нет-товара-и-недостаточно-денег)

**Паттерны GoF**
- [Q13. Паттерны GoF (!)](#q13-паттерны-gof-)
- [Q14. Почему State, а не switch-case (!)](#q14-почему-state-а-не-switch-case-)

**Change-making algorithm**
- [Q15. Жадный алгоритм для канонических систем монет (US/EUR) (!)](#q15-жадный-алгоритм-для-канонических-систем-монет-useur-)
- [Q16. Алгоритм DP для произвольных номиналов](#q16-алгоритм-dp-для-произвольных-номиналов)
- [Q17. Режим «только без сдачи» и граничные случаи](#q17-режим-только-без-сдачи-и-граничные-случаи)

**SOLID применение**
- [Q18. Применение принципов SOLID](#q18-применение-принципов-solid)

**Thread safety и edge cases**
- [Q19. Параллельное пополнение и покупка: synchronized / ReentrantLock (!)](#q19-параллельное-пополнение-и-покупка-synchronized--reentrantlock-)
- [Q20. Сбой питания при выдаче, замятие монет, мошенничество](#q20-сбой-питания-при-выдаче-замятие-монет-мошенничество)
- [Q21. Журнал транзакций (audit log)](#q21-журнал-транзакций-audit-log)

**Extensions**
- [Q22. Расширения: безналичная оплата, лояльность, корзина, динамическое ценообразование](#q22-расширения-безналичная-оплата-лояльность-корзина-динамическое-ценообразование)
- [Q23. Подход к тестированию: переходы состояний + property-based](#q23-подход-к-тестированию-переходы-состояний--property-based)
- [Q24. Антипаттерны: гигантский switch, деньги во float, открытое изменяемое состояние](#q24-антипаттерны-гигантский-switch-деньги-во-float-открытое-изменяемое-состояние)

---

## Q1. Функциональные и нефункциональные требования (!)

```text
Для автомата договорились о трёх условиях: он продаёт товары за наличные и по карте, подтверждает ввод на панели за 1 секунду, а для онлайн-авторизации отводит 5 секунд. Ответ шлюза может опоздать.
Какие условия описывают возможности автомата, какие задают качество, и что должен увидеть покупатель, пока шлюз отвечает?
```

Сначала фиксируем границы задачи. Это запускает любое LLD-собеседование: показать, что вы отделяете *что* система делает (функции) от того, *насколько хорошо* она это делает (нефункциональные ограничения). У автомата продаж эти ограничения непривычно жёсткие — он работает с реальными деньгами и физическим товаром, поэтому ошибка стоит денег, а не просто 500-й ответ.

**Функциональные требования (что машина делает):**

| Сценарий | Описание |
|---|---|
| Select product | Покупатель выбирает слот (например, `A3`) |
| Insert coins/notes | Принимать монеты/банкноты, считать баланс |
| Insert card (NFC) | Безналичная оплата через payment gateway |
| Dispense product | Выдать товар после успешной оплаты |
| Return change | Точно посчитать и выдать сдачу |
| Cancel | Вернуть деньги, пока машина принимает оплату и выдача ещё не началась |
| Restock (admin) | Авторизованный персонал пополняет товар |
| Maintenance mode | Перевод в `OutOfService` (для ремонта) |

**Нефункциональные требования** — здесь и проявляется специфика именно автомата:

- **Отклик в реальном времени.** В примере панель подтверждает ввод в течение 1 секунды. Это бюджет отклика интерфейса. Для онлайн-авторизации отведено 5 секунд. До этого машина показывает прогресс. После таймаута она закрывает ожидание покупателя и сверяет исход по идентификатору операции. Позднюю авторизацию уже отменённой покупки снимают. Сам таймаут исход оплаты не устанавливает.
- **Не отдавать товар без оплаты в покупательском режиме** — главный инвариант. Его нарушение = прямой убыток, поэтому проверяется на доменном уровне, а не только в UI. Выдача без платежа существует только в явно выделенных режимах (free-vend, сервисная тестовая выдача, компенсация сбоя) — под аутентификацией и с отдельной записью в журнале.
- **Точная сдача** — арифметика с float запрещена: ошибка округления на копейку при тысячах транзакций превращается в недостачу кассы.
- **Журнал транзакций** — нужен для сверки кассы (reconciliation) и выявления мошенничества (fraud detection).
- **Честная недоступность** — состояние `OutOfService` явное и видимое, а не молчаливый отказ: пользователь сразу понимает, что машина не работает.
- **Безопасность** — admin-доступ только через аутентификацию (ключ / RFID / passcode), чтобы никто чужой не пополнял кассу и не менял цены.

---

## Q2. Действующие лица и сценарии использования

```text
Покупатель и сотрудник сервиса могут запросить выдачу товара. У покупателя это обычная продажа с оплатой. Сотруднику нужен тест механизма без оплаты. Пополнение выполняет сотрудник сервиса, цены меняет администратор.
Как разделить эти вызовы и права на них?
```

```mermaid
flowchart LR
    C[Покупатель] --> P[Лицевая панель]
    S[Сотрудник сервиса] --> M[Локальный сервисный вход]
    A[Администратор] --> R[Удалённый служебный вход]
    P --> V[Торговый автомат]
    M --> V
    R --> V
```

С системой работают три разных типа пользователей, и наборы операций у них почти не пересекаются. Развести их важно: наборы действий пересекаются только в сервисных сценариях (test vend, проверка монетоприёмника), а разводятся не сами операции, а канал вызова и права на них — это и задаёт границу между публичным и admin-API.

```mermaid
flowchart LR
    Customer((Customer)) --> SelectProduct[Select Product]
    Customer --> InsertMoney[Insert Money]
    Customer --> Cancel[Cancel]
    Restocker((Restocker)) --> Refill[Refill Inventory]
    Restocker --> CollectCash[Collect Cash]
    Admin((Admin)) --> Maintain[Enter Maintenance]
    Admin --> Audit[View Audit Log]
    Admin --> SetPrice[Update Prices]
```

- **Customer** — основной актёр; у лицевой панели он один за раз, поэтому покупательская сессия строго последовательна. Параллельно с ней идут операции Admin (удалённый защищённый канал) и Restocker (сервисный доступ у самого автомата) — и вот они уже конкурируют с покупкой за общее состояние (см. Q19).
- **Restocker** — пополняет товар, забирает наличность из кассы.
- **Admin** — конфигурация, отчёты, управление ценами; работает через защищённый канал, а не через лицевую панель.

---

## Q3. Ключевые сущности: VendingMachine, Product, Inventory, Slot

```text
В ячейках A3 и B2 лежит товар с SKU COKE. В A3 осталась одна банка, в B2 пять. Покупатель выбрал A3 и получил банку именно из A3. Нужно сохранить единое название товара и раздельные остатки.
Как распределить данные и изменение остатков между четырьмя сущностями?
```

Скелет дизайна — четыре класса с чётко разведёнными зонами ответственности. `VendingMachine` играет роль Context в паттерне State: он не содержит логики переходов, а делегирует каждое событие текущему состоянию. Состояние одной покупки (выбранный товар, накопленный баланс, выбранная стратегия оплаты) живёт прямо в Context, потому что оно общее для всех состояний и переживает их смену.

Обратите внимание на разделение `Product` и `Slot`. Это типичная ошибка — слить их в одно. Но `Product` (SKU, имя, цена) — это *что* продаётся, а `Slot` (`"A3"`, количество) — это *где физически лежит* товар: один и тот же `Product` может занимать несколько слотов, а слот привязан к конкретной ячейке автомата.

```java
public class VendingMachine {                    // Context (State pattern)
    private State currentState;                  // current state object
    private final Inventory inventory;
    private final ChangeDispenser changeDispenser;
    private final AuditLog auditLog;
    private final List<InventoryObserver> observers = new ArrayList<>();

    // Транзакционный контекст текущей покупки
    private String selectedSlotId;               // из какого слота выдаём
    private Product selectedProduct;
    private BigDecimal currentBalance = BigDecimal.ZERO;
    private PaymentStrategy paymentStrategy;

    public VendingMachine(Inventory inventory, ChangeDispenser cd, AuditLog log) {
        this.inventory = inventory;
        this.changeDispenser = cd;
        this.auditLog = log;
        this.currentState = new IdleState(this);  // Новая покупка начинается после сверки при запуске
    }

    // Делегирование событий текущему состоянию
    public void selectProduct(String slotId) { currentState.onSelectProduct(slotId); }
    public void insertMoney(Money m)         { currentState.onInsertMoney(m); }
    public void cancel()                     { currentState.onCancel(); }
    // Запуск мотора и обработка датчика доступны внутреннему координатору.

    void setState(State next) { this.currentState = next; }
    // ... getters для состояний
}

public record Product(
    String id,                      // SKU
    String name,
    BigDecimal price                // в той же валюте, что Money
) {}

public final class Slot {           // физический слот в автомате
    private final String slotId;    // "A3"
    private final Product product;
    private int quantity;           // текущее количество в слоте

    public Slot(String slotId, Product product, int quantity) {
        this.slotId = slotId; this.product = product; this.quantity = quantity;
    }
    // Внутренние операции Inventory. Внешний API возвращает снимок.
}

public class Inventory {
    private final Map<String, Slot> slots;  // slotId → Slot

    // slots создаётся и остаётся внутри Inventory.

    public Optional<SlotSnapshot> getSlot(String id)   { ... }
    public boolean isAvailable(String id)      { ... }
    public synchronized boolean tryReserve(String id) { ... }
    public synchronized void refill(String id, int qty) { ... }
}
```

---

## Q4. Деньги: Coin, Note, способ оплаты (!)

```text
В Java 21 автомат принимает монеты и банкноты только из фиксированных списков. В карту и NFC не поступают физические деньги. Валидатор сообщает о принятой наличности, а платёжный шлюз сообщает об исходе операции.
Как описать номиналы, платёжные средства и поведение способов оплаты?
```

Допустимые номиналы фиксируют в `enum Coin` и `enum Note`. Физический валидатор проверяет номинал до приёма денег. `sealed interface Money` объединяет данные о монете, банкноте и карточной операции. Для показанных конечных реализаций компилятор может проверить полноту pattern `switch`. Sealed-типы доступны без preview с Java 17, а pattern matching для `switch` стал финальным в Java 21. `CardCharge` описывает данные. Исход операции приходит от шлюза. [JLS 21, полнота switch](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.1)

Способ оплаты вынесен в отдельную ось — паттерн **Strategy**. Это разводит два независимых вопроса: *чем* платят (кэш / карта / NFC) и *что* при этом происходит с балансом. Добавить новый способ оплаты можно, не трогая `VendingMachine` (см. Q13, Q18).

```java
public enum Coin {
    PENNY(new BigDecimal("0.01")),
    NICKEL(new BigDecimal("0.05")),
    DIME(new BigDecimal("0.10")),
    QUARTER(new BigDecimal("0.25"));
    private final BigDecimal value;
    Coin(BigDecimal v) { this.value = v; }
    public BigDecimal getValue() { return value; }
}

public enum Note {
    ONE(new BigDecimal("1")),
    TWO(new BigDecimal("2")),
    FIVE(new BigDecimal("5")),
    TEN(new BigDecimal("10")),
    TWENTY(new BigDecimal("20"));
    // ...
}

public sealed interface Money permits CoinMoney, NoteMoney, CardCharge {
    BigDecimal amount();
}
public record CoinMoney(Coin coin) implements Money {
    public BigDecimal amount() { return coin.getValue(); }
}
public record NoteMoney(Note note) implements Money { ... }
public record CardCharge(BigDecimal amount, String tokenizedCard) implements Money { ... }
```

**Payment method (Strategy)**

Фрагмент показывает границу адаптера. Для авторизации с отдельным capture интерфейсу нужны соответствующие операции, а для отмены до capture нужна операция снятия авторизации. NFC описывает взаимодействие с терминалом и может пользоваться той же стратегией, что и контактная карта.

```java
public interface PaymentStrategy {
    PaymentResult charge(BigDecimal amount);
    void refund(BigDecimal amount);
}

public class CashPaymentStrategy implements PaymentStrategy { ... }
public class CardPaymentStrategy implements PaymentStrategy {
    private final PaymentGateway gateway;        // Stripe/Adyen
    private final String tokenizedCard;          // токен, а не PAN (см. Q20)

    public CardPaymentStrategy(PaymentGateway gateway, String tokenizedCard) {
        this.gateway = gateway; this.tokenizedCard = tokenizedCard;
    }

    @Override public PaymentResult charge(BigDecimal amount) {
        return gateway.charge(amount, tokenizedCard);
    }

    @Override public void refund(BigDecimal amount) {
        gateway.refund(amount, tokenizedCard);
    }
}
public class NfcPaymentStrategy implements PaymentStrategy { ... }
```

---

## Q5. Почему деньги — это BigDecimal/центы, а не float (!)

```java
import java.math.BigDecimal;

class PriceCheck {
    public static void main(String[] args) {
        double paid = 0.70 + 0.10;
        var exact = new BigDecimal("0.70").add(new BigDecimal("0.10"));
        System.out.println(paid >= 0.80);
        System.out.println(exact.compareTo(new BigDecimal("0.80")) >= 0);
    }
}
```

Конечное точное двоичное представление имеет дробь, знаменатель которой после сокращения является степенью двойки. Для конкретного типа также должны хватить точности и диапазона. Например, 0.25 представимо точно, а 0.1, 0.2 и 0.01 записываются с округлением. В двоичном представлении IEEE 754 число `0.1` округляется, поскольку соответствующая дробь бесконечна и периодична.

```java
double a = 0.1 + 0.2;          // 0.30000000000000004 ❗
BigDecimal b = new BigDecimal("0.1").add(new BigDecimal("0.2"));  // 0.3 ✓
```

В автомате ломается не бухгалтерия по копейке, а логика. Покупатель внёс 0.7 и 0.1 при цене 0.8 — в `double` баланс равен `0.7999999999999999`, и проверка `balance >= price` даёт false: машина не отдаёт товар, хотя внесено ровно. А сдача, посчитанная вычитанием, выходит вида `0.09999999999999998` (это `0.3 - 0.2`), и уже её округление расходится с кассой.

**Чем считать деньги — варианты:**

| Подход | Плюсы | Минусы |
|---|---|---|
| `BigDecimal` со scale=2 | Точно, читабельно, есть MathContext | Масштаб зависит от валюты. Для USD лишние дробные знаки можно отклонить через `setScale(2, RoundingMode.UNNECESSARY)` |
| `long cents` (целые центы) | Быстро, ложится в БД нативно | Нет защиты от смешения валют, ручное форматирование |
| `Money` value-object (Joda Money / Moneta) | Типобезопасно, валюта внутри типа | Внешняя зависимость |
| `double` / `float` | — | **Для сумм к оплате, сдачи и остатков — никогда.** Допустимы разве что аналитические агрегаты, где цент не единица учёта |

В коде карточки выводятся `false` и `true` соответственно. Точные суммы передавайте строкой или в минорных единицах. `compareTo` считает 0.8 и 0.80 равными по величине. Правило округления задаёт платёжный или расчётный контракт. Для целых центов учитывайте диапазон `long` и проверяйте переполнение. [Java SE 21, BigDecimal](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html)


---

## Q6. UML-диаграмма классов

```text
Inventory и ChangeDispenser принадлежат одному аппарату, и их жизненный цикл совпадает с его жизненным циклом. Стратегия оплаты передаётся извне. Слот принадлежит одному Inventory, а две ячейки могут ссылаться на одну карточку Product.
Как выразить эти отношения и реализацию интерфейсов на диаграмме классов?
```

```mermaid
classDiagram
    class VendingMachine
    class State {
        <<interface>>
    }
    class IdleState
    class Inventory
    class Slot
    class Product
    class ChangeDispenser
    class PaymentStrategy {
        <<interface>>
    }
```

Диаграмма собирает воедино всё, что обсуждалось выше. Главное, на что смотреть при чтении, — тип связей:

- **Композиция** (закрашенный ромб) обозначает владение частью с тем же жизненным циклом. В этом примере Inventory и ChangeDispenser принадлежат VendingMachine, а Slot принадлежит Inventory.
- **Ассоциация** подходит для ссылки Slot на Product, который переиспользуется другими слотами. AuditLog также показан ссылкой на отдельный журнал, чьи записи переживают замену контроллера.
- **Агрегация** (пустой ромб) в схеме отмечает подключаемые объекты. Возможность заменить ссылку сама по себе ещё не определяет вид связи.
- **Реализация** показывает, какие классы реализуют State и PaymentStrategy.

Именно эти связи позволяют расширять систему через новые классы, а не правки существующих (см. OCP в Q18).

```mermaid
classDiagram
    class VendingMachine {
        -State currentState
        -Inventory inventory
        -ChangeDispenser changeDispenser
        -BigDecimal currentBalance
        -Product selectedProduct
        +selectProduct(slotId)
        +insertMoney(Money)
        +cancel()
        ~setState(State)
    }

    class State {
        <<interface>>
        +onSelectProduct(slotId)
        +onInsertMoney(Money)
        +onCancel()
        +onDispenseResult(result)
    }

    class IdleState
    class ProductSelectedState
    class AcceptingPaymentState
    class DispensingState
    class ReturningChangeState
    class OutOfServiceState

    class Product {
        -id
        -name
        -BigDecimal price
    }

    class Slot {
        -slotId
        -quantity
    }

    class Inventory {
        -Map slots
        +getSlot(id)
        +decrement(id)
        +refill(id, qty)
    }

    class PaymentStrategy {
        <<interface>>
        +charge(amount) PaymentResult
        +refund(amount)
    }

    class CashPaymentStrategy
    class CardPaymentStrategy
    class NfcPaymentStrategy

    class ChangeDispenser {
        -Map coinStock
        +computeChange(amount) List~Coin~
        +dispense(coins)
    }

    class InventoryObserver {
        <<interface>>
        +onLowStock(slotId)
    }

    class AuditLog {
        +record(TransactionRecord)
    }

    VendingMachine o-- State : currentState
    State <|.. IdleState
    State <|.. ProductSelectedState
    State <|.. AcceptingPaymentState
    State <|.. DispensingState
    State <|.. ReturningChangeState
    State <|.. OutOfServiceState
    VendingMachine *-- Inventory
    VendingMachine *-- ChangeDispenser
    VendingMachine --> AuditLog
    VendingMachine o-- PaymentStrategy
    Inventory *-- Slot
    Slot --> Product
    PaymentStrategy <|.. CashPaymentStrategy
    PaymentStrategy <|.. CardPaymentStrategy
    PaymentStrategy <|.. NfcPaymentStrategy
    VendingMachine o-- "*" InventoryObserver
```

---

## Q7. Состояния и переходы (Idle → ProductSelected → ...) (!)

```text
A3 стоит 125 центов. Слот доступен, обычная продажа, наличные держатся до начала выдачи. После выбора покупатель вносит 100, затем 25 центов. При первых 100 он ещё может отменить покупку, а после запуска выдачи отмена закрыта.
Какие состояния и эффекты следуют за событиями, если датчик подтвердил выдачу?
```

```mermaid
flowchart LR
    A["Idle, A3 доступен, цена 125"] --> B["Выбор A3"]
    B --> C["Внесено 100 центов"]
    C --> D["Внесено ещё 25 центов"]
    D --> E["Датчик подтвердил выдачу"]
```

Состояние определяет, какие события обрабатывает автомат. В базовой модели шесть состояний. Операции с неизвестным исходом и ошибки оборудования блокируют новые продажи через `OutOfService`. Незавершённая покупка при этом остаётся в журнале.

```mermaid
stateDiagram-v2
    [*] --> Idle: восстановление закончено
    Idle --> ProductSelected: доступный слот
    Idle --> OutOfService: переход в обслуживание
    ProductSelected --> AcceptingPayment: частичная оплата
    ProductSelected --> Dispensing: покупка готова к выдаче
    AcceptingPayment --> AcceptingPayment: сумма меньше цены
    AcceptingPayment --> Dispensing: покупка готова к выдаче
    ProductSelected --> Idle: отмена или таймаут
    AcceptingPayment --> Idle: возврат подтверждён
    AcceptingPayment --> OutOfService: исход возврата неизвестен
    Dispensing --> ReturningChange: товар выдан, сдача нужна
    Dispensing --> Idle: товар выдан, расчёт точный
    Dispensing --> OutOfService: сбой или неизвестный результат
    ReturningChange --> Idle: сдача выдана
    ReturningChange --> OutOfService: сбой или неизвестный результат
    OutOfService --> Idle: сервис и сверка завершены
```

Вход в `Dispensing` разрешён после подтверждения оплаты, резерва товара и, если требуется, резерва точной сдачи. Одна первая монета тоже может покрыть цену. Состояния описывают режим приёма команд, а внутри операции могут ждать подтверждения терминала или механизма. При ожидании отмена и запуск выдачи должны пройти через одного координатора, чтобы решение о каждом шаге принималось один раз.

В карточке после выбора устанавливается `ProductSelected`. На 100 центах машина переходит в `AcceptingPayment`. Последние 25 позволяют запустить выдачу, после подтверждения уменьшается остаток A3, покупка закрывается и автомат возвращается в `Idle`. Сдача равна нулю. Если покупатель отменит на 100 центах, автомат возвращает принятую сумму, снимает резерв и завершает сессию сразу после подтверждения возврата.

Повтор отмены в `Idle` в этой модели отклоняется как недопустимая команда. Повтор сообщения от устройства с тем же идентификатором обрабатывается идемпотентно.

---

## Q8. State pattern: интерфейс + 6 конкретных классов (!)

```text
Автомат на Java 21 должен поддержать шесть режимов. В Idle разрешён выбор товара, в AcceptingPayment разрешены внесение денег и отмена, а в Dispensing покупательские команды запрещены. У контекста одна точка входа на каждую покупательскую команду.
Где разместить разрешения, реакции на событие и запуск физических операций?
```

Каждый класс `State` реализует реакции на события своего режима. Контекст передаёт ему событие и координирует эффекты через склад, платёжный адаптер и устройство выдачи. Публичные команды отделены от подтверждений оборудования. В примере имена и типы доменные, код показывает контракт диспетчеризации.

```java
interface State {
    default void select(String slotId) { throw new IllegalStateException(); }
    default void moneyAccepted(Money money) { throw new IllegalStateException(); }
    default void cancel() { throw new IllegalStateException(); }
    default void timeout(long sessionId) { throw new IllegalStateException(); }
    default void productResult(DeviceResult result) { throw new IllegalStateException(); }
    default void changeResult(DeviceResult result) { throw new IllegalStateException(); }
}

final class AcceptingPaymentState implements State {
    private final PurchaseCoordinator purchase;

    AcceptingPaymentState(PurchaseCoordinator purchase) {
        this.purchase = purchase;
    }

    @Override public void moneyAccepted(Money money) {
        purchase.acceptAndAdvanceIfReady(money);
    }

    @Override public void cancel() {
        purchase.cancelAndReturnFunds();
    }

    @Override public void timeout(long sessionId) {
        purchase.cancelIfInactive(sessionId);
    }
}
```

| Класс | Реакция |
|---|---|
| `IdleState` | Выбор доступного слота создаёт сессию. При пустом слоте показывает сообщение. |
| `ProductSelectedState` | Первый взнос запускает проверку готовности к выдаче. Отмена до внесения денег освобождает выбранный товар. |
| `AcceptingPaymentState` | Принимает подтверждённые взносы, отмену или действующий таймаут. |
| `DispensingState` | Принимает подтверждение результата текущей команды мотору. На успехе завершает продажу или переходит к выдаче сдачи. |
| `ReturningChangeState` | Учитывает фактический результат размена по резерву, созданному перед запуском мотора. |
| `OutOfServiceState` | Сообщает о недоступности. Сервисный вход разрешает новые покупки после сверки. |

Общий метод готовности используют первое и последующие внесения. Он проверяет оплату и резервы, долговечно запоминает команду, затем инициирует физическое действие. Если кассета откажет при выдаче уже зарезервированной сдачи, сохраняется обязательство вернуть остаток. Успех возврата фиксируется по факту. Перед диспетчеризацией обратного вызова координатор сверяет идентификатор покупки и команды.

---

## Q9. Защита от недопустимых действий: что блокировать в каждом состоянии

```text
В AcceptingPayment внесено 100 центов из 125. Покупатель успел отправить команду выбора другого слота через старый экран. Во время Dispensing поступила команда отмены. Предусмотрен также внутренний callback датчика выдачи.
Как должны отработать домен и интерфейс в каждом случае?
```

Домен проверяет допустимость команды в текущем состоянии. Панель делает те же ограничения видимыми для покупателя. У мотора нет покупательской кнопки запуска, а подтверждения приходят со стороны оборудования.

| Состояние | Выбор | Приём денег | Отмена | Событие оборудования |
|---|---|---|---|---|
| `Idle` | Доступный слот | Закрыт | Запрещена | Нет ожидаемого результата выдачи |
| `ProductSelected` | Сначала отменить текущий выбор | Открыт по правилам оплаты | Разрешена | Подтверждённый взнос |
| `AcceptingPayment` | Запрещён | Открыт по правилам оплаты | Разрешена до запуска выдачи | Подтверждённый взнос или возврат |
| `Dispensing` | Запрещён | Закрыт | Запрещена | Результат команды мотору |
| `ReturningChange` | Запрещён | Закрыт | Запрещена | Результат выдачи сдачи |
| `OutOfService` | Сообщение о недоступности | Закрыт | Новых покупательских отмен нет | Результаты незавершённых эффектов для сверки |

В сценарии карточки домен отклоняет выбор нового слота и сохраняет 100 центов в текущей покупке. Отмена после старта мотора тоже отклоняется. Подтверждение от датчика принимается для ожидаемой команды этой покупки. Запрещённое действие в Java API может давать `IllegalStateException`. На панели это превращается в понятное сообщение. Монетоприёмнику отдельно запрещают физически принимать монеты, когда внесение денег закрыто.

---

## Q10. Основной сценарий: выбор → оплата → выдача → сдача

```text
Контракт наличной продажи: перед запуском мотора должна быть подтверждена оплата и доступность точной сдачи. A3 стоит 125 центов, остаток 5. Сначала покупатель вносит 25 центов, затем 100. Во втором прогоне вместо 100 он вносит 200 одной банкнотой. Автомат принимает оба номинала банкнот, в кассетах есть 4 монеты по 25 центов. Выдача исправна.
Что должны сделать контекст, состояние, склад и разменник, и сколько получит покупатель во втором прогоне?
```

```mermaid
sequenceDiagram
    actor Buyer as Покупатель
    participant VM as Автомат
    Buyer->>VM: Выбор A3
    Buyer->>VM: Внесено 25 центов
    alt Прогон 1
        Buyer->>VM: Внесено 100 центов
    else Прогон 2
        Buyer->>VM: Внесено 200 центов
    end
```

Контекст передаёт команды объекту текущего состояния. Покупка резервирует товар и план сдачи до команды мотору. Списание складского остатка происходит после подтверждения фактической выдачи, а резерв становится недоступен другим операциям сразу.

```mermaid
sequenceDiagram
    actor C as Покупатель
    participant VM as VendingMachine
    participant S as Текущее State
    participant Inv as Inventory
    participant CD as ChangeDispenser
    participant Log as AuditLog
    C->>VM: selectProduct(A3)
    VM->>S: select(A3)
    S->>Inv: резерв A3 и цена 125
    C->>VM: принято 25 центов
    VM->>S: moneyAccepted(25)
    C->>VM: принят следующий взнос
    VM->>S: moneyAccepted(100 или 200)
    S->>CD: зарезервировать 0 или 100 центов
    S->>Log: долговечно записать намерение выдачи
    S->>VM: запустить выдачу A3
    VM-->>S: результат: товар выдан
    S->>Inv: подтвердить списание A3
    alt Сдача 100 центов
        S->>CD: выдать 4 монеты по 25
        CD-->>S: подтверждение выдачи сдачи
    end
    S->>Log: завершить продажу
    VM-->>C: покупка завершена
```

В обоих прогонах остаток уменьшается с 5 до 4. При `25 + 100 = 125` результат проходит из `Dispensing` в `Idle`. Во втором прогоне принято `25 + 200 = 225` и машина выдаёт `225 − 125 = 100` центов сдачи через `ReturningChange`. Журнал связывает входную сумму, товар и подтверждённую сдачу с одной покупкой.

---

## Q11. Отмена в середине оплаты — возврат денег

```text
Отмена принята до запуска мотора. В наличной сессии внесено 125 центов. Монета 25 в возвратном escrow, а банкнота 100 уже в стекере. Автомат при её приёме зарезервировал 4 монеты по 25 для компенсации. В отдельной карточной сессии получена авторизация с ручным capture, но capture ещё не запускался.
Что и каким способом нужно вернуть до закрытия каждой сессии?
```

Покупательская отмена разрешена до начала выдачи. Координатор блокирует новые взносы, фиксирует намерение отмены и удерживает состояние покупки до подтверждения возврата. В наличной сессии `cancel` опирается на реально принятые деньги и место их хранения. В карточной сессии он опирается на статус операции шлюза.

```text
CASH: escrow вернуть 25 центов, дождаться подтверждения
CASH: выдать из зарезервированного фонда 4 × 25 центов
CARD: отменить подтверждённую авторизацию с ручным capture
SUCCESS: зафиксировать результат, освободить товар, перейти в Idle
UNKNOWN: сохранить незавершённый возврат, сверить исход
```

Для наличных покупатель получает 125 центов. Банкнота в стекере остаётся внутри, её сумма компенсируется из фонда. Если устройство не умеет вернуть деньги из отдельного приёмника, возможность такой компенсации проверяют до окончательного приёма банкноты. В карточном примере снимают холд. Если после захваченного платежа сорвалась выдача, нужна отдельная операция возврата по исходному платежу. [Stripe PaymentIntent, статусы](https://docs.stripe.com/payments/paymentintents/lifecycle)

Локальная запись о намерении помогает восстановиться после сбоя. При потерянном ответе от оборудования или шлюза повторяют проверку по идентификатору эффекта. Возврат фиксируют по подтверждённой сумме.

---

## Q12. Нет товара и недостаточно денег

```text
Сценарий 1: Idle, A3 пуст, покупатель выбирает A3.
Сценарий 2: другая покупка, в B2 есть товар за 125 центов. Покупатель внёс 25 центов, возврат исправен. От последнего принятого события отсчитано 30 секунд бездействия.
Что меняется в состоянии, балансе, остатке и сообщении в каждом случае?
```

Если A3 пуст, выбор из `Idle` оставляет машину в `Idle`: товар не резервируется, баланс остаётся нулевым. Панель показывает «Товар закончился». При 25 центах из 125 в B2 машина остаётся в режиме приёма оплаты. По истечении 30 секунд бездействия она возвращает 25 центов и освобождает резерв B2. Остаток товара не меняется в обоих сценариях.

Таймер привязывают к покупке и последнему принятому событию. Его callback обрабатывается тем же координатором, что и платёж. Опоздавший таймер старой сессии и таймер, уже заменённый новым после взноса, игнорируются.

```java
// Фрагмент координатора. Вызывается в той же очереди, что и взносы.
void onUserInactive(long sessionId, long timerVersion) {
    if (currentPurchase != null
            && currentPurchase.id() == sessionId
            && currentPurchase.timerVersion() == timerVersion) {
        currentState.timeout(sessionId);
    }
}
```

Взнос на границе срока проверяется по правилам переходов. После запуска выдачи таймер покупательской отмены уже не применяется. Резерв последней единицы делают атомарным вместе с проверкой доступности (Q19).

---

## Q13. Паттерны GoF (!)

```text
Режимы меняют допустимые команды. Автомат выбирает наличный или карточный способ расчёта для продажи. Администратору нужен сигнал о низком остатке, а часть сервисных операций требуется ставить в очередь и журналировать.
Какие паттерны помогают выполнить каждое требование и какие здесь необязательны?
```

Сильный ответ — не просто перечислить паттерны, а привязать каждый к конкретной проблеме в этом дизайне. State и Strategy здесь несущие, остальные — опциональные расширения, которые стоит назвать, чтобы показать кругозор, но не тащить в базовое решение без необходимости.

| Паттерн | Где | Зачем |
|---|---|---|
| **State** (главный) | `VendingMachine` + `State` интерфейс + 6 конкретных классов | Убрать `switch/if` по состоянию, добавлять состояния без правки Context |
| **Strategy** | `PaymentStrategy` (Cash/Card/NFC) | Подменять способ оплаты, добавлять новые без правки VM |
| **Observer** | `InventoryObserver` слушает `Inventory.decrement` | Low-stock алерт админу, dashboard updates |
| **Command** | `AdminCommand`: `RefillCommand`, `SetPriceCommand`, `EnterMaintenanceCommand` | Очередь admin-действий и их запись в audit log; для undo интерфейсу нужен ещё `undo()` и снимок состояния |
| **Singleton** | `VendingMachine` (один на физический автомат) | Один контроллер на физическое устройство задаёт область жизни объекта. Глобальный Singleton для этого не нужен. |
| **Factory Method** | `StateFactory.create(StateType, vm)` | Если состояний много и они с зависимостями. Статический `create` со switch — это Simple Factory, идиома, а не паттерн из каталога GoF |
| **Template Method** | `AbstractPaymentStrategy.process()` = validate → charge → log | Общий каркас для всех payment-стратегий |

**Observer — пример:**

```java
interface InventoryObserver {
    void onLowStock(String slotId, int remaining);
    default void onOutOfStock(String slotId) {}
}

// Операция изменения остатков возвращает неизменяемый снимок.
// Вызовы observer происходят после выхода из блокировки Inventory.
void notifyStock(InventoryObserver observer, SlotSnapshot slot) {
    if (slot.quantity() == 0) {
        observer.onOutOfStock(slot.id());
    } else if (slot.quantity() <= LOW_THRESHOLD) {
        observer.onLowStock(slot.id(), slot.quantity());
    }
}
```

**Command — для admin restocking:**

```java
public sealed interface AdminCommand
        permits RefillCommand, SetPriceCommand, EnterMaintenanceCommand {
    void execute(VendingMachine vm);
}
public record RefillCommand(String slotId, int qty) implements AdminCommand {
    public void execute(VendingMachine vm) {
        vm.getInventory().refill(slotId, qty);
    }
}
public record SetPriceCommand(String slotId, BigDecimal price) implements AdminCommand { ... }
public record EnterMaintenanceCommand() implements AdminCommand { ... }
```

---

## Q14. Почему State, а не switch-case (!)

```text
У автомата несколько команд и шесть состояний. У каждой команды свой switch по одному и тому же состоянию. Добавляется калибровка: в неё можно войти из режима обслуживания, покупательские команды в ней запрещены.
Какие места меняются в двух дизайнах и когда достаточно одного switch по переходам?
```

В показанном дизайне `switch` по состоянию повторяется в каждом обработчике. Чтобы прочитать поведение одного режима, приходится сопоставлять ветки разных методов.

**Антипаттерн (наивный подход):**

```java
public void insertMoney(Money m) {
    switch (state) {
        case IDLE:
            throw new IllegalStateException();
        case PRODUCT_SELECTED:
        case ACCEPTING_PAYMENT:
            balance = balance.add(m.amount());
            if (balance.compareTo(price) >= 0) {
                state = StateType.DISPENSING;
                dispense();
            } else {
                state = StateType.ACCEPTING_PAYMENT;
            }
            break;
        case DISPENSING:
            throw new IllegalStateException();
        // ...
    }
}
// и такой же switch в каждом методе onSelectProduct, onCancel, onDispense
```

**Чем плохо:**

- **Дублирование** — один и тот же `switch` по состоянию в каждом из ~5 методов.
- **Нарушение OCP** — новое состояние требует правок во *всех* методах сразу, легко что-то забыть.
- **Состояние трудно протестировать изолированно** — сначала надо привести весь объект в нужное состояние, и тест тянет за собой всю логику класса, а не одну ветку.
- Правила одного режима приходится искать в нескольких обработчиках.

**Как State это лечит:**

- Каждое состояние — отдельный класс, всё его поведение собрано в одном месте.
- Добавление состояния = новый класс; править приходится только те состояния, из которых в новое есть переход (или фабрику состояний), а не все методы сразу (OCP).
- Реакцию отдельного состояния можно проверить с тестовым координатором. Сквозные переходы и эффекты всё равно требуют тестов всей машины.

Для небольшой стабильной FSM достаточно одной таблицы переходов или одного `switch` над состоянием и событием. Выигрыш State в примере появляется, когда ветки размножаются по разным обработчикам. Добавление калибровки требует изменить также точку входа из обслуживания и выход из нового режима.

---

## Q15. Жадный алгоритм для канонических систем монет (US/EUR) (!)

```text
Требуется выдать 30 центов минимальным числом монет. Номиналы 1, 5, 10 и 25. Сравните два фонда: неограниченный, и кассеты с одной монетой 25, тремя по 10 и без монет по 1 и 5.
Что даст жадный выбор в каждой кассе и существует ли допустимая выдача?
```

Если нужно выдать минимум монет, greedy последовательно выбирает самый крупный номинал, который помещается в остаток. Каноничность набора даёт гарантию оптимума при неограниченном запасе. Для конечных кассет это эвристика, которая может не найти существующий размен или выдать больше монет (Q17). В эскизе `availableInDraft` и `reserveInDraft` работают с временным планом.

```java
public List<Coin> computeChangeGreedy(BigDecimal amount) {
    BigDecimal remaining = amount;
    var result = new ArrayList<Coin>();
    // По убыванию номинала
    var coins = List.of(Coin.QUARTER, Coin.DIME, Coin.NICKEL, Coin.PENNY);
    for (var c : coins) {
        // считаем по копии остатков: реальный склад трогаем только при успехе
        while (remaining.compareTo(c.getValue()) >= 0 && availableInDraft(c)) {
            result.add(c);
            remaining = remaining.subtract(c.getValue());
            reserveInDraft(c);
        }
    }
    if (remaining.compareTo(BigDecimal.ZERO) > 0) {
        throw new InsufficientCoinsException(amount, remaining);   // склад не тронут
    }
    // Вернуть план. Резерв создаётся отдельно по актуальному состоянию кассет.
    return result;
}
```

**Почему greedy корректен для US/EUR:**

- **Каноническая система монет** — это система, в которой жадный алгоритм всегда выдаёт оптимум.
- US (1, 5, 10, 25 центов) — каноническая.
- EUR (1, 2, 5, 10, 20, 50 центов) — каноническая.
- **Контрпример** (неканоническая система): номиналы {1, 3, 4} и сдача 6 — жадный возьмёт `4+1+1 = 3 монеты`, а оптимум `3+3 = 2 монеты`. Именно из-за таких систем жадность нельзя применять вслепую.

В карточке при неограниченном запасе получается `25 + 5`. В ограниченных кассетах greedy берёт 25 и не может набрать ещё 5. Точное решение `10 + 10 + 10` существует. Даже успешный greedy на ограниченном фонде может использовать больше монет, чем оптимум. Например, для 30 центов при одной монете 25, трёх по 10, пяти по 1 и без монет по 5 он выдаёт шесть монет. Если требуется минимум, проверяйте ответ точным алгоритмом. [Исследование канонических систем, Xuan Cai](https://arxiv.org/abs/0809.0400)

**Сложность:** `O(n + k)`, где `n` — число номиналов (внешний цикл), `k` — число выданных монет: внутренние `while` суммарно дают ровно `k` итераций. На практике выполняется мгновенно.

---

## Q16. Алгоритм DP для произвольных номиналов

```text
Номиналы 1, 3 и 4 цента, запас каждого не ограничен, целевая сумма 6. Требуется вернуть минимальное число монет и сами номиналы. Для другой кассы есть только номиналы 5 и 10, целевая сумма 3.
Как таблица DP и восстановление ответа работают на этих двух входах?
```

Если система монет неканоническая (или нужна гарантия оптимума при любом наборе номиналов), на смену жадности приходит динамическое программирование. Идея: `dp[i]` — минимальное число монет, чтобы набрать сумму `i`; считаем снизу вверх от 0 до целевой суммы, перебирая для каждой суммы все номиналы. Массив `prev` хранит, какой монетой пришли в каждую сумму, — по нему потом восстанавливается сам набор монет. Считать удобнее в целых центах, чтобы уйти от дробей.

```java
// Фрагмент для положительных номиналов и небольшого target >= 0.
static Optional<List<Integer>> minimumCoins(int target, int[] coins) {
    int[] dp = new int[target + 1];
    int[] prev = new int[target + 1];
    Arrays.fill(dp, Integer.MAX_VALUE);
    dp[0] = 0;
    for (int i = 1; i <= target; i++) {
        for (int coin : coins) {
            if (coin <= i && dp[i - coin] != Integer.MAX_VALUE
                    && dp[i - coin] + 1 < dp[i]) {
                dp[i] = dp[i - coin] + 1;
                prev[i] = coin;
            }
        }
    }
    if (dp[target] == Integer.MAX_VALUE) return Optional.empty();

    var result = new ArrayList<Integer>();
    for (int i = target; i > 0; i -= prev[i]) {
        result.add(prev[i]);
    }
    return Optional.of(result);
}
```

Для `{1, 3, 4}` при цели 6 получаем `dp[6] = 2` и путь `6 → 3 → 0`, то есть две монеты по 3. Для `{5, 10}` при цели 3 остаётся маркер недостижимости. Нулевой цели соответствует успешный пустой список. Неограниченный DP работает за `O(target × n)` времени и хранит `O(target)` чисел. Верхнюю границу суммы задают на входе: расход памяти зависит от величины суммы в центах.

**Сравнение:**

| Алгоритм | Сложность | Когда |
|---|---|---|
| **Greedy** | `O(n + k)` | Canonical coin system (US, EUR) в модели неограниченного запаса |
| **DP unbounded knapsack** | `O(target × n)` | Произвольные положительные номиналы с неограниченным запасом |
| **DP bounded (limited stock)** | `O(target × n × max_stock)` | Учёт реального запаса монет каждого номинала |

**Эмпирическое правило для реального автомата:** жадный алгоритм с проверкой остатка монет, а запасной вариант — **bounded**-DP из третьей строки таблицы, который учитывает реальный запас каждого номинала. Листинг выше решает соседнюю задачу — произвольные номиналы при неограниченном запасе, — поэтому подставлять его как фолбэк при нехватке монет нельзя: он вернёт набор, которого в кассетах физически нет.

---

## Q17. Режим «только без сдачи» и граничные случаи

```text
Автомат в режиме «только без сдачи», товар стоит 125 центов. Уже приняты 100 центов, они доступны к возврату. Последнюю монету валидатор пока держит до решения. Рассмотрите предложения по 25 и 50 центов. В кассетах нет способа выдать остаток 25 центов.
Как меняются баланс и доступность выдачи в обоих случаях?
```

Режим «только без сдачи» ограничивает допустимые итоговые взносы. Он зависит от цены и фактического набора кассет. Самый крупный принимаемый номинал минус самая дешёвая цена не описывает все суммы, достижимые несколькими взносами.

В карточке монета в 25 центов даёт ровно 125, сдача нулевая, автомат может начать выдачу при выполнении остальных условий. Монета в 50 центов дала бы 150 и потребовала бы 25 сдачи. Валидатор возвращает эту монету до подтверждения приёма, баланс остаётся 100. Покупатель может внести подходящий номинал или отменить покупку и получить ранее внесённые деньги.

```java
// Фрагмент правила для монеты, которую валидатор ещё может вернуть.
long proposedBalance = Math.addExact(acceptedBalance, offeredCoin);
long change = proposedBalance - price;
if (change > 0 && !changeDispenser.tryReserveExact(change, purchaseId)) {
    coinValidator.rejectOfferedCoin();
} else {
    coinValidator.acceptOfferedCoin();
}
```

Реализация резервирует сдачу с учётом конечных остатков. Для проверки выполнимости подходит bounded DP. Greedy можно использовать как быстрый путь к допустимому набору с проверкой результата. После отказа greedy поиск продолжают, чтобы не исключить размен из трёх монет по 10 в примере Q15. Резерв по идентификатору покупки защищает от одновременной инкассации или другого расходования монет. При неуспехе приёма текущей монеты резерв освобождают после установления исхода.

Если оборудование уже переместило деньги туда, откуда их нельзя выдать, автомату нужен заранее обеспеченный способ возврата. Сбой при возврате или выдаче уже зарезервированной сдачи оставляет незавершённое денежное обязательство в журнале. Режим обслуживания нужен при неисправности или невозможности корректно продолжать продажи.

---

## Q18. Применение принципов SOLID

```text
VendingMachine напрямую создаёт StripeClient. Для локального теста нужно воспроизвести успешную оплату и отказ без сети. Наличные при этом должны оставаться отдельным способом оплаты. Административные команды приходят через отдельный вход.
Как провести границу зависимостей и какие принципы SOLID задействованы?
```

State и Strategy в этом дизайне — не самоцель, а способ выполнить SOLID. Полезно уметь явно показать, какой принцип закрывает каждое решение: интервьюер часто спрашивает «а где здесь SOLID?», и ответ «вот эти классы дают вот эти свойства» звучит куда сильнее общих слов.

**SRP (единственная ответственность)** — каждый класс делает одну вещь:
- `VendingMachine` — координация (Context) и тонкая точка входа для admin-команд.
- Каждый `State` — поведение в одном режиме.
- `Inventory` — управление товаром.
- `ChangeDispenser` — выдача сдачи.
- `AuditLog` — логирование.

**OCP (открытость/закрытость).** Для `MaintenanceCalibrationState` добавляют класс и меняют правила входа и выхода из этого режима. Обработчики `VendingMachine` продолжают делегировать события через общий интерфейс.

**LSP (подстановка Лисков)** — все реализации `State` взаимозаменяемы, потому что контракт объявлен явно: операция, недопустимая в текущем режиме, завершается `IllegalStateException`. Раз это часть контракта супертипа, а не сюрприз конкретной реализации, вызывающий код одинаково работает с любым состоянием. Default-метод при этом лишь задаёт поведение по умолчанию — переопределить его реализация вправе.

**ISP (разделение интерфейсов).** `State` ограничен событиями покупки. У административных операций есть отдельный вход с проверкой прав, поэтому состояния покупки не зависят от интерфейса администрирования.

**DIP (инверсия зависимостей)** — `VendingMachine` зависит от абстракции `PaymentStrategy`, а не от конкретного `StripeClient`. Благодаря этому тесты подставляют `FakePaymentStrategy` без сети и реального платёжного шлюза.

---

## Q19. Параллельное пополнение и покупка: synchronized / ReentrantLock (!)

```text
В Java 21 покупка и пополнение используют один объект Inventory. У A3 остаток 1. Одна подтверждённая продажа уменьшает остаток на 1, одно пополнение добавляет 10. В обеих операциях изменение состоит из чтения и записи.
Как защитить инвариант, и каким будет итог при любом порядке двух успешных операций?
```

Опасность в том, что чтение и запись счётчика остатка — не атомарная операция. Если покупка (`decrement`) и пополнение (`refill`) выполнятся вперемешку, одно из обновлений потеряется (lost update), и физический остаток разойдётся с учётным. Лечится сериализацией доступа к слоту: под одним монитором должны быть все мутирующие операции — и `decrement`, и `refill`, — иначе взаимного исключения между ними не возникает. Ниже три уровня решения — от простого к тонкому.

**Сценарий:** покупатель берёт Coke (`A3`, qty=1), и в тот же момент админ вызывает `refill("A3", 10)`.

```java
public class Inventory {
    private final Map<String, Slot> slots = new HashMap<>();

    public synchronized boolean decrement(String slotId) {
        var slot = slots.get(slotId);
        if (slot == null || slot.getQuantity() == 0) return false;
        slot.setQuantity(slot.getQuantity() - 1);
        return true;
    }

    public synchronized void refill(String slotId, int qty) {
        slots.compute(slotId, (k, s) -> {
            if (s == null) return new Slot(slotId, defaultProduct(slotId), qty);
            s.setQuantity(s.getQuantity() + qty);
            return s;
        });
    }
}
```

Обе операции над одним объектом дают итог `1 − 1 + 10 = 10` при любом порядке. Для второго этапа продажи атомарно резервируют доступную единицу и отдельно учитывают подтверждение датчика. Чтение снимков остатка защищают тем же монитором. Вызовы внешних обработчиков и механики выполняют за пределами монитора.

**Альтернатива с `ReentrantLock`** даёт более тонкий контроль (таймаут, `tryLock`): можно не блокироваться навечно, а отказать, если слот занят дольше заданного времени.

```java
private final ReentrantLock lock = new ReentrantLock();

public boolean decrement(String slotId) throws InterruptedException {
    if (!lock.tryLock(100, TimeUnit.MILLISECONDS)) return false;  // захват ДО try
    try {
        // ... critical section
        return true;
    } finally { lock.unlock(); }   // unlock только там, где лок реально взят
}
```

`tryLock` с таймаутом позволяет отказаться от ожидания. `refill` должен брать тот же экземпляр `lock`. Такой же результат на отдельных независимых счётчиках не защищает составные инварианты. [Java SE 21, ReentrantLock](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/locks/ReentrantLock.html)

**Lock-free вариант** — на `AtomicInteger` и CAS-цикле (compare-and-set): обновляем счётчик без блокировки, повторяя попытку, если кто-то опередил.

```java
public class Slot {
    private final AtomicInteger quantity = new AtomicInteger(0);

    public boolean tryDecrement() {
        while (true) {
            int cur = quantity.get();
            if (cur == 0) return false;
            if (quantity.compareAndSet(cur, cur - 1)) return true;
        }
    }
}
```

**Что выбрать на практике:** реальный автомат однопользовательский — у машины физически один человек, поэтому конкурируют не два покупателя, а покупка и admin-операция (через сервисный порт / удалённо). Для такой нагрузки `synchronized` полностью достаточно; lock-free здесь — преждевременная оптимизация (overengineering), и это стоит честно сказать на собеседовании.

**Самый чистый вариант на время пополнения:** перевести машину в `OutOfService` на время `refill`. Окно гонки это резко сужает, но не закрывает само по себе: сам переход в `OutOfService` — тоже изменение общего состояния, поэтому он должен быть атомарным и дожидаться завершения уже начатой покупки.

---

## Q20. Сбой питания при выдаче, замятие монет, мошенничество

```text
Перед запуском мотора долговечно записано намерение покупки v17, оплата подтверждена. Питание пропало, после старта нет записи о выдаче. Датчик прохода импульсный, независимого долговечного счётчика нет. Отключение могло случиться до выхода товара или между выходом и записью результата.
Какие выводы допустимы и какое действие безопасно до сверки?
```

Намерение операции записывают до команды исполнительному устройству. У записи есть идентификаторы покупки и команды, выпущенный резерв, принятая сумма и ожидаемый эффект. Результат датчика тоже фиксируют долговечно. Между физическим выходом товара и записью результата остаётся окно сбоя.

| Доказательство после запуска | Действие |
|---|---|
| Подтверждён выход товара | Учесть выдачу один раз, проверить оплату и остаток сдачи. |
| Достоверно известно, что товар не выдан | Освободить резерв и оформить отмену или возврат по исходной оплате. |
| Результат неизвестен | Сохранить незавершённую операцию и заблокировать повтор выдачи до сверки. |

В карточке возможны оба физических исхода. Отсутствие отметки не доказывает, что товар остался в ячейке. Импульсный датчик не воспроизводит потерянное событие после питания. Сверку можно усилить долговечной телеметрией устройства с идентификатором команды. Если такой функции нет, нужен регламент ручной сверки товара, кассы и записи платежа. Идемпотентность записи в БД защищает учёт. Для безопасного повтора физической команды отдельная гарантия нужна от самого устройства.

При замятии баланс увеличивают только после аппаратного подтверждения приёма. Если положение монеты неизвестно, закрывают приём, сохраняют событие для сверки и вызывают обслуживание. Валидатор проверяет номинал и подлинность до зачисления, а контроллер связывает каждый подтверждённый взнос с одной покупкой.

Для безналичной оплаты используют сертифицированный терминал и идентификаторы операции провайдера. Домен продажи и журнал обходятся без PAN, PIN и данных дорожки. Точные требования к терминалу, хранению и обработке определяет договор интеграции. Для лимитов и отказов важен результат терминала или процессинга. [Stripe Terminal, приём карт](https://docs.stripe.com/terminal/payments/collect-card-payment)

---

## Q21. Журнал транзакций (audit log)

```text
Начало смены: 2000 центов наличными во всех кассетах. За смену автомат принял 750, выдал 125 сдачи и 100 наличного возврата. Сотрудник инкассировал 500. Картой захвачено ещё 900 центов.
Что ожидается при пересчёте наличных, и какие записи нужны для сверки продажи с картой и с физической выдачей?
```

Журнал — это не «логирование для дебага», а финансовая необходимость. Каждая транзакция (успех, отмена, отказ, возврат) фиксируется записью с суммами и статусом, и в конце дня всё это должно сойтись с наличными в кассе. Без журнала сверка, расследование пропаж и восстановление после сбоя из Q20 держатся на косвенных источниках — необнуляемых счётчиках монетоприёмника (MDB/DEX) и выписке эквайера, — а связать их с конкретной продажей уже нечем.

```java
public record TransactionRecord(
    UUID id,
    Instant timestamp,
    String slotId,
    String productName,
    BigDecimal price,
    BigDecimal paid,
    BigDecimal change,
    PaymentMethod method,
    TransactionStatus status     // PENDING, SUCCESS, CANCELLED, FAILED, REFUNDED
) {}

public interface AuditLog {
    void record(TransactionRecord r);
    List<TransactionRecord> between(Instant from, Instant to);
    BigDecimal totalRevenue(LocalDate date);
    Optional<TransactionRecord> findLastPendingTransaction();
}
```

Для каждого эффекта журнал хранит идентификаторы покупки и операции, время, сумму и подтверждённый или неизвестный исход. `TransactionRecord` в листинге показывает итоговый снимок. Изменения оплаты, выдачи и кассы хранятся как отдельные записи.

**Где хранить**

- **Локально.** В SQLite с `journal_mode=WAL` и `synchronous=FULL` выполняется дополнительная синхронизация WAL при каждом коммите. При `NORMAL` последние коммиты могут быть потеряны при обесточивании. Гарантия опирается на корректную синхронизацию хранилища. Физическая выдача остаётся отдельным эффектом (Q20). [SQLite, synchronous](https://sqlite.org/pragma.html#pragma_synchronous)
- **Синхронизация:** периодическая выгрузка в центральную систему для бухгалтерии и сверки.
- **Сверка (reconciliation).** Остаток по всем наличным отсекам равен начальному остатку плюс подтверждённые поступления и пополнения, минус подтверждённые сдача, возвраты и инкассация. В карточке ожидаются `2000 + 750 − 125 − 100 − 500 = 2025` центов. Карточные 900 сверяют по идентификатору операции и выписке эквайера. Возвраты и повторные события коррелируют с исходной покупкой, чтобы сумма учитывалась один раз. Для восстановления отдельно записывают намерения и результаты выдачи, сдачи и возврата.

---

## Q22. Расширения: безналичная оплата, лояльность, корзина, динамическое ценообразование

```text
Покупатель согласился на цену 125 центов за товар. После выбора система обновила цену до 150. В расширенной версии в корзине две позиции, и после оплаты выдана только первая. Для карты шлюз может вернуть промежуточный статус.
Что должно оставаться неизменным, и какие новые исходы должен поддержать жизненный цикл покупки?
```

На этапе выбора цены стратегия формирует предложение для покупателя. Снимок цены, валюты, позиции и скидки живёт вместе с покупкой. В карточке согласованная цена остаётся 125 центов в пределах срока действия предложения. Цена 150 применяется к новому предложению. Если предложению можно истечь до оплаты, правила пересогласования видны покупателю.

**Безналичная оплата (Strategy + Adapter).** В автомате с терминалом адаптер связывает состояние покупки со статусом операции провайдера. Например, Stripe Terminal работает с PaymentIntent. Для USD в запрос передают целую сумму в центах. В режиме ручного capture авторизация означает готовность к capture, тогда как промежуточный статус `processing` требует дождаться окончательного исхода. При потере ответа сохраняют неизвестный результат, сверяют ту же операцию и используют стабильный ключ идемпотентности для повтора запроса в пределах контракта провайдера. [Stripe Terminal](https://docs.stripe.com/terminal/payments/collect-card-payment) · [Минорные единицы](https://docs.stripe.com/currencies#minor-units) · [Обработка сетевых ошибок](https://docs.stripe.com/error-low-level)

```java
// Java 21. USD, цены уже зафиксированы для каждой позиции.
record CartLine(String slotId, long unitPriceCents, int quantity) {}

static long cartTotal(List<CartLine> lines) {
    long total = 0;
    for (var line : lines) {
        total = Math.addExact(total, Math.multiplyExact(line.unitPriceCents(), line.quantity()));
    }
    return total;
}
```

**Лояльность и динамическая цена.** `LoyaltyAccount` хранит баллы, `PricingStrategy` применяет условия акции по времени, остатку или спросу. Фиксируйте итог рядом с позициями. Списание баллов привязывают к исходу покупки, чтобы повтор сообщения не потратил их второй раз.

**Корзина.** Каждая позиция резервируется и получает отдельный результат физической выдачи. Если из двух оплаченных позиций выдана одна, автомат сохраняет результат по обеим, освобождает резерв невыданной позиции, когда исход известен, и выполняет частичный возврат по правилам расчёта. При неопределённом результате нужна сверка. Верхнеуровневые состояния можно переиспользовать, а протокол выдачи, обработки частичного успеха и возврата расширяется.

---

## Q23. Подход к тестированию: переходы состояний + property-based

```text
Тестовая модель считает наличные во всех кассетах и в escrow. В начале там 200 центов. В одном прогоне автомат принял 150 и выдал 25 сдачи, в другом получил 100 и вернул их после отмены. Пополнения кассы и инкассации в прогоне нет.
Какие проверки нужны на отдельных переходах и какой инвариант годится для случайных последовательностей?
```

Конечный автомат удобно тестировать именно потому, что он формально описан. Диаграмма переходов из Q7 напрямую превращается в матрицу тест-кейсов «из состояния X по событию Y → ожидаем состояние Z». А самое ценное свойство (деньги не теряются) проверяется property-based тестом, который сам генерирует случайные последовательности действий.

**1. Тесты по таблице переходов:** каждая допустимая стрелка диаграммы — отдельный кейс.

```java
@ParameterizedTest
@MethodSource("stateTransitionMatrix")
void stateTransition(State from, Event event, Class<? extends State> expectedTo) {
    var vm = new VendingMachine();
    vm.setState(from);
    event.applyTo(vm);
    assertThat(vm.getState()).isInstanceOf(expectedTo);
}

static Stream<Arguments> stateTransitionMatrix() {
    return Stream.of(
        Arguments.of(idle(), selectProduct("A3"), ProductSelectedState.class),
        Arguments.of(productSelected(), insertMoney(25), AcceptingPaymentState.class),
        Arguments.of(acceptingPayment(), cancel(), IdleState.class),
        // полная матрица переходов
    );
}
```

**2. Недопустимые переходы:** проверяем, что запрещённое действие падает с `IllegalStateException`.

```java
@Test
void insertMoney_inIdle_throwsIllegalState() {
    var vm = new VendingMachine();  // в Idle
    assertThatThrownBy(() -> vm.insertMoney(new CoinMoney(Coin.QUARTER)))
        .isInstanceOf(IllegalStateException.class);
}
```

**3. Property-based (jqwik).** Генерируем последовательности команд, а тестовый адаптер независимо фиксирует подтверждённый приём и выдачу денег. Проверяем начальную сумму плюс реально принятые деньги минус реально выданные. В обоих сценариях считаем все наличные отсеки вместе, включая escrow. При успехе остаётся `200 + 150 − 25 = 325`, при отмене `200 + 100 − 100 = 200`. Снаружи наблюдаем сдачу и возврат; выручка уже входит в итоговый остаток.

```java
// HardwareFixture моделирует все наличные отсеки и журнал устройств.
@Property
void cashIsConserved(@ForAll("eventSequences") List<Event> events) {
    var fixture = HardwareFixture.withChangeFund(200);
    for (var event : events) {
        fixture.drive(event);
        assertThat(fixture.cashInsideCents()).isEqualTo(
            200 + fixture.acceptedCents() - fixture.paidOutCents());
    }
}

@Provide
Arbitrary<List<Event>> eventSequences() {
    return Arbitraries.of(selectProduct("A3"), insertMoney(25), cancel())
                      .list().ofMaxSize(20);
}
```

В тестах подаются события отдельного тестового стенда. Ожидаемый отказ команды тоже проверяют: внёс ли валидатор деньги, возникла ли команда мотору, был ли освобождён резерв. Одного сравнения типа состояния недостаточно. Отдельные тесты моделируют потерю подтверждения и поздний callback.

**4. Тесты на конкурентность:** нагружаем `Inventory` множеством потоков и проверяем, что обновления не теряются (lost update из Q19) — итоговый остаток сходится.

```java
// Java 21. Inventory в фикстуре содержит слот A3 с остатком 100.
@Test
void purchaseAndRefillPreserveQuantity() throws Exception {
    var inventory = inventoryWithStock("A3", 100);
    var start = new CountDownLatch(1);
    try (var executor = Executors.newFixedThreadPool(2)) {
        var sales = executor.submit(() -> {
            start.await();
            for (int i = 0; i < 100; i++) {
                assertThat(inventory.decrement("A3")).isTrue();
            }
            return null;
        });
        var refills = executor.submit(() -> {
            start.await();
            for (int i = 0; i < 100; i++) {
                inventory.refill("A3", 10);
            }
            return null;
        });
        start.countDown();
        sales.get(5, TimeUnit.SECONDS);
        refills.get(5, TimeUnit.SECONDS);
    }
    assertThat(inventory.snapshot("A3").quantity()).isEqualTo(1000);
}
```

---

## Q24. Антипаттерны: гигантский switch, деньги во float, открытое изменяемое состояние

```java
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

class InventoryView {
    static class Slot { int quantity = 1; }

    public static void main(String[] args) {
        Map<String, Slot> original = new HashMap<>();
        original.put("A3", new Slot());
        var view = Collections.unmodifiableMap(original);
        view.get("A3").quantity = 0;
        System.out.println(original.get("A3").quantity);
    }
}
```

Эта таблица — чек-лист того, чего интервьюер ждёт, что вы *не* сделаете. Каждая строка — частая ошибка и её правильная альтернатива из нашего дизайна. Пройтись по ней в конце ответа — хороший способ показать зрелость: вы не только знаете, как делать, но и понимаете, как делать не надо.

| Антипаттерн | Почему плохо | Как правильно |
|---|---|---|
| `switch (state)` в каждом методе | Дублирование, нарушение OCP | State pattern |
| `double price` | Ошибки floating-point | `BigDecimal` + scale=2 |
| `String state` («idle», «paid») | Тип-как-строка: опечатки молча проходят компиляцию | Enum или классы State |
| Публичный `vm.setState(SomeState)` | Любой код может сломать автомат | Непубличный переход через контроллер с проверкой состояния |
| Бизнес-логика в UI | Тесты тянут за собой UI-обвязку: медленно и хрупко, headless спасает лишь частично | Домен отделён, UI лишь делегирует |
| `Map<String, Integer>` вместо inventory | Нет инкапсуляции, гонки | Класс `Inventory` с synchronized-методами |
| Чувствительные карточные данные в журнале | Расширяется доступ к данным карты | Для сверки используют идентификатор платежа провайдера |
| `Thread.sleep` для таймаута | Блокирует поток | `ScheduledExecutorService` + отмена задачи |
| Один гигантский метод `process()` | God-метод | Каждая операция = отдельный метод State |
| `vm.getInventory().getSlots()` отдаёт изменяемую `Map` | Вызывающий код может сломать инварианты | Неизменяемые DTO, скопированные под блокировкой |

В Java-примере выводится `0`: `unmodifiableMap` запрещает менять состав отображения через обёртку. Она оставляет тот же изменяемый объект `Slot` доступным по ключу. Неизменяемый снимок должен содержать и неизменяемые значения, например `SlotSnapshot` с идентификатором и числом единиц. [Java SE 21, Collections.unmodifiableMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Collections.html#unmodifiableMap(java.util.Map))

**Запах кода — «много `instanceof`»:**

```java
// ПЛОХО
if (state instanceof IdleState) { ... }
else if (state instanceof ProductSelectedState) { ... }
```

Если вы пишете такие цепочки, значит поведение, которому место **внутри** State, вытащено наружу. Лечится переносом этой логики в метод соответствующего состояния — тогда диспетчеризация по состоянию делается полиморфизмом, а не вручную.

---

## See also

- [System Design Interview — meta-методология](./system-design-interview.md)
- [OO Design: Parking Lot — родственный паттерн (Strategy/Factory)](./design-parking-lot-oo-interview.md)
- [OO Design: Elevator — State pattern + multi-elevator scheduling](./design-elevator-oo-interview.md)
- [Java Core — enum, sealed, records, BigDecimal](../programming-languages/java/java-core-interview.md)
- [Java Concurrency — synchronized, ReentrantLock, AtomicInteger](../programming-languages/java/java-concurrency-interview.md)
- [Clean Architecture — слои, DIP, тестируемость](../architecture/clean-architecture-interview.md)
- [Dynamic Programming — change-making как unbounded knapsack](../algorithms/algorithmic-paradigms/dynamic-programming-interview.md)
- [Algorithms — greedy, complexity analysis](../algorithms/algorithms-interview.md)
- [Design Payment System — реальная интеграция со Stripe/3DS](./design-payment-system-interview.md)
