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
# Вопросы на собеседовании: `OO Design – Vending Machine`

Покупатель внёс деньги, мотор получил команду, а подтверждение выдачи потерялось. Как понять, что автомат должен покупателю? На собеседовании за 30–45 минут разберите одну продажу от выбора до сверки. Отделите правила переходов от управления устройствами и проведите по той же модели отмену, нехватку сдачи и сбой питания.

## Полезные ссылки

- [Refactoring Guru – State pattern](https://refactoring.guru/design-patterns/state)
- [Refactoring Guru – Strategy pattern](https://refactoring.guru/design-patterns/strategy)
- [GoF Design Patterns (книга)](https://en.wikipedia.org/wiki/Design_Patterns)
- [Java BigDecimal – почему не float для денег](https://docs.oracle.com/javase/8/docs/api/java/math/BigDecimal.html)
- [Change-making problem (Wikipedia)](https://en.wikipedia.org/wiki/Change-making_problem)
- [Canonical coin systems (Xuan Cai)](https://arxiv.org/abs/0809.0400)

## Содержание

**Requirements**
- [Q1. Функциональные и нефункциональные требования (!)](#q1-функциональные-и-нефункциональные-требования-)
- [Q2. Действующие лица и сценарии использования](#q2-действующие-лица-и-сценарии-использования)

**Классы и responsibilities**
- [Q3. Ключевые сущности: VendingMachine, Product, Inventory, Slot](#q3-ключевые-сущности-vendingmachine-product-inventory-slot)
- [Q4. Деньги: Coin, Note, способ оплаты (!)](#q4-деньги-coin-note-способ-оплаты-)
- [Q5. Почему деньги – это BigDecimal/центы, а не float (!)](#q5-почему-деньги--это-bigdecimalценты-а-не-float-)

**UML class diagram**
- [Q6. UML-диаграмма классов](#q6-uml-диаграмма-классов)

**State machine**
- [Q7. Состояния и переходы (Idle → ProductSelected → ...) (!)](#q7-состояния-и-переходы-idle--productselected---)
- [Q8. State pattern: интерфейс + 6 конкретных классов (!)](#q8-state-pattern-интерфейс--6-конкретных-классов-)
- [Q9. Защита от недопустимых действий: что блокировать в каждом состоянии](#q9-защита-от-недопустимых-действий-что-блокировать-в-каждом-состоянии)

**Sequence flows**
- [Q10. Основной сценарий: выбор → оплата → выдача → сдача](#q10-основной-сценарий-выбор--оплата--выдача--сдача)
- [Q11. Отмена в середине оплаты – возврат денег](#q11-отмена-в-середине-оплаты--возврат-денег)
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

Возможность купить товар за наличные или по карте описывает функцию. Срок реакции панели и бюджет ожидания авторизации задают измеримые ограничения. Сообщение «Карта прочитана, ждём банк» подтверждает ввод без обещания успешного списания.

**Функциональные требования (что машина делает):**

| Сценарий | Описание |
|---|---|
| Select product | Покупатель выбирает слот (например, `A3`) |
| Insert coins/notes | Принимать монеты/банкноты, считать баланс |
| Insert card (NFC) | Безналичная оплата через payment gateway |
| Dispense product | Выдать товар после успешной оплаты |
| Return change | Точно посчитать и выдать сдачу |
| Cancel | Принять отмену, пока координатор не зафиксировал решение о выдаче |
| Restock (admin) | Авторизованный персонал пополняет товар |
| Maintenance mode | Перевод в `OutOfService` (для ремонта) |

**Нефункциональные требования** – здесь и проявляется специфика именно автомата:

- **Отклик в реальном времени.** В примере панель подтверждает ввод в течение 1 секунды. Это бюджет отклика интерфейса. Для онлайн-авторизации отведено 5 секунд. До этого машина показывает прогресс. После таймаута она закрывает ожидание покупателя и сверяет исход по идентификатору операции. Позднюю авторизацию уже отменённой покупки отменяют у провайдера. Сам таймаут исход оплаты не устанавливает.
- **Не отдавать товар без оплаты в покупательском режиме** – главный инвариант. Его нарушение = прямой убыток, поэтому проверяется на доменном уровне, а не только в UI. Выдача без платежа существует только в явно выделенных режимах (free-vend, сервисная тестовая выдача, компенсация сбоя) – под аутентификацией и с отдельной записью в журнале.
- **Точная сдача** – арифметика с float запрещена: ошибка округления на копейку при тысячах транзакций превращается в недостачу кассы.
- **Журнал транзакций** – нужен для сверки кассы (reconciliation) и выявления мошенничества (fraud detection).
- **Честная недоступность** – состояние `OutOfService` явное и видимое, а не молчаливый отказ: пользователь сразу понимает, что машина не работает.
- **Безопасность** – admin-доступ только через аутентификацию (ключ / RFID / passcode), чтобы никто чужой не пополнял кассу и не менял цены.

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

Один мотор обслуживает и покупателя, и техника. Для продажи необходима оплата. Для теста нужны проверенные сервисные права, отсутствие активной продажи и отдельная запись о расходе товара. Покупательская команда не принимает флаг обхода оплаты.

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

- **Customer** – основной актёр; у лицевой панели он один за раз, поэтому покупательская сессия строго последовательна. Параллельно с ней идут операции Admin (удалённый защищённый канал) и Restocker (сервисный доступ у самого автомата) – и вот они уже конкурируют с покупкой за общее состояние (см. Q19).
- **Restocker** – пополняет товар, забирает наличность из кассы.
- **Admin** – конфигурация, отчёты, управление ценами; работает через защищённый канал, а не через лицевую панель.

---

## Q3. Ключевые сущности: VendingMachine, Product, Inventory, Slot

```text
В ячейках A3 и B2 лежит товар с SKU COKE. В A3 осталась одна банка, в B2 пять. Покупатель выбрал A3 и получил банку именно из A3. Нужно сохранить единое название товара и раздельные остатки.
Как распределить данные и изменение остатков между четырьмя сущностями?
```

Скелет дизайна – четыре класса с чётко разведёнными зонами ответственности. `VendingMachine` играет роль Context в паттерне State: он не содержит логики переходов, а делегирует каждое событие текущему состоянию. Состояние одной покупки (выбранный товар, накопленный баланс, выбранная стратегия оплаты) живёт прямо в Context, потому что оно общее для всех состояний и переживает их смену.

Обратите внимание на разделение `Product` и `Slot`. Это типичная ошибка – слить их в одно. Но `Product` (SKU, имя, цена) – это *что* продаётся, а `Slot` (`"A3"`, количество) – это *где физически лежит* товар: один и тот же `Product` может занимать несколько слотов, а слот привязан к конкретной ячейке автомата.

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

    // Менять состояние вправе только координатор после проверки события.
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

В момент выбора `Inventory` удерживает единицу за покупкой. В A3 физически одна банка, доступно ноль. После сигнала выдачи склад погашает резерв и учитывает нулевой остаток A3. В B2 остаются пять банок того же SKU. Листинги показывают отдельные части контракта, имена событий в них сокращены.

---

## Q4. Деньги: Coin, Note, способ оплаты (!)

```text
В Java 21 автомат принимает монеты и банкноты только из фиксированных списков. В карту и NFC не поступают физические деньги. Валидатор сообщает о принятой наличности, а платёжный шлюз сообщает об исходе операции.
Как описать номиналы, платёжные средства и поведение способов оплаты?
```

Допустимые номиналы фиксируют в `enum Coin` и `enum Note`. Физический валидатор проверяет номинал до приёма денег. `sealed interface Money` объединяет данные о монете, банкноте и карточной операции. Для показанных конечных реализаций компилятор может проверить полноту pattern `switch`. Sealed-типы доступны без preview с Java 17, а pattern matching для `switch` стал финальным в Java 21. `CardCharge` описывает данные. Исход операции приходит от шлюза. [JLS 21, полнота switch](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11.1.1)

`PaymentStrategy` определяет, как начать расчёт и запросить возврат. Адаптер карты преобразует сообщения шлюза в исходы домена. Приём наличных подтверждает валидатор. Новый канал можно подключить к существующей стратегии, а новый подтип `Money` потребует пересмотра исчерпывающих `switch`.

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
enum Outcome { AUTHORIZED, CAPTURED, CANCELED, REFUNDED, PENDING, FAILED, UNKNOWN }
record Result(String paymentId, Outcome outcome) {}

interface PaymentStrategy {
    Result start(String purchaseId, long cents);
    Result refund(String paymentId, long cents, String operationId);
}

interface CardGateway {
    Result authorize(String purchaseId, String token, long cents);
    Result capture(String paymentId, String operationId);
    Result cancel(String paymentId, String operationId);
    Result refund(String paymentId, long cents, String operationId);
}

record CardPaymentStrategy(CardGateway gateway, String token) implements PaymentStrategy {
    public Result start(String purchaseId, long cents) {
        return gateway.authorize(purchaseId, token, cents);
    }
    public Result refund(String paymentId, long cents, String operationId) {
        return gateway.refund(paymentId, cents, operationId);
    }
}
```

При двух покупках одной картой по 125 центов токен и сумма совпадают. Сохраните ссылку на платёж каждой покупки. В режиме ручного списания для `requires_capture` выбирают [capture](https://docs.stripe.com/api/payment_intents/capture) или [отмену авторизации](https://docs.stripe.com/api/payment_intents/cancel). После списания [возврат](https://docs.stripe.com/api/refunds/create) адресуют исходному PaymentIntent или Charge. Каждый частичный возврат получает собственный ID операции. При потере ответа на авторизацию платёж ищут по сохранённой связи с покупкой. Ожидание и неизвестный исход не разрешают выдачу. Для наличных нужны свои исходы приёма и возврата, без операций карточной авторизации.

---

## Q5. Почему деньги – это BigDecimal/центы, а не float (!)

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

При цене 0.80 сумма `0.70 + 0.10` в `double` равна `0.7999999999999999`. Автомат запросит доплату, хотя покупатель внёс точную сумму. При вычислении сдачи `0.3 - 0.2` получается `0.09999999999999998`. Простое усечение до целых центов после умножения на 100 потеряет цент.

**Чем считать деньги – варианты:**

| Подход | Плюсы | Минусы |
|---|---|---|
| `BigDecimal` со scale=2 | Точно, читабельно, есть MathContext | Масштаб зависит от валюты. Для USD лишние дробные знаки можно отклонить через `setScale(2, RoundingMode.UNNECESSARY)` |
| `long cents` (целые центы) | Быстро, ложится в БД нативно | Нет защиты от смешения валют, ручное форматирование |
| `Money` value-object (Joda Money / Moneta) | Типобезопасно, валюта внутри типа | Внешняя зависимость |
| `double` / `float` | – | **Для сумм к оплате, сдачи и остатков – никогда.** Допустимы разве что аналитические агрегаты, где цент не единица учёта |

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

Диаграмма собирает воедино всё, что обсуждалось выше. Главное, на что смотреть при чтении, – тип связей:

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
        -applyTransition(event)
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
        +confirmSale(commandId)
        +refill(id, qty)
    }

    class PaymentStrategy {
        <<interface>>
        +start(purchaseId, cents) Result
        +refund(paymentId, cents, operationId) Result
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
Из Idle выбирают последнюю единицу A3 за 125 центов. Выбор удерживает её за покупкой. Физический остаток учитывают по подтверждённым выдачам. ProductSelected означает выбор без взносов, AcceptingPayment действует при положительной неполной оплате. При достаточной сумме и обеспеченной сдаче координатор фиксирует решение о выдаче и закрывает отмену до отправки команды. ReturningChange нужен лишь при долге по сдаче.
В escrow последовательно приняты 100 и 25 центов. Датчик дважды сообщает об одной выдаче с одним ID. Перенос денег в кассу подтверждён. Как меняются режим, доступное количество и физический остаток? Что изменится при отмене между взносами?
```

```mermaid
flowchart LR
    A["Idle, A3 доступен, цена 125"] --> B["Выбор A3"]
    B --> C["Внесено 100 центов"]
    C --> D["Внесено ещё 25 центов"]
    D --> E["Два сигнала об одной выдаче"]
```

Состояние определяет, какие события обрабатывает автомат. В базовой модели шесть состояний. Операции с неизвестным исходом и ошибки оборудования блокируют новые продажи через `OutOfService`. Незавершённая покупка при этом остаётся в журнале.

```mermaid
stateDiagram-v2
    [*] --> Idle: восстановление закончено
    Idle --> ProductSelected: резерв доступной единицы
    Idle --> OutOfService: переход в обслуживание
    ProductSelected --> AcceptingPayment: частичная оплата
    ProductSelected --> Dispensing: покупка готова к выдаче
    AcceptingPayment --> AcceptingPayment: сумма меньше цены
    AcceptingPayment --> Dispensing: покупка готова к выдаче
    ProductSelected --> Idle: отмена или таймаут
    AcceptingPayment --> Idle: возврат подтверждён
    AcceptingPayment --> OutOfService: исход возврата неизвестен
    Dispensing --> ReturningChange: товар выдан, сдача нужна
    Dispensing --> Idle: товар выдан, точный расчёт завершён
    Dispensing --> OutOfService: сбой или неизвестный результат
    ReturningChange --> Idle: сдача выдана
    ReturningChange --> OutOfService: сбой или неизвестный результат
    OutOfService --> Idle: сервис и сверка завершены
```

Координатор последовательно рассматривает события одной сессии. Проверка права отмены и запись победившего решения выполняются в одной транзакции. Если победила отмена, выдача запрещена. Если зафиксировано намерение выдачи, отмена уже закрыта, даже когда команда ещё ждёт отправки. Первый взнос, сразу покрывший цену, позволяет пропустить ожидание доплаты.

После выбора `ProductSelected` доступно ноль единиц при одной физической. После 100 центов в `AcceptingPayment` остаётся доплатить 25. Последний взнос переводит покупку в `Dispensing`. Первое подтверждение погашает резерв и уменьшает учётный остаток до нуля. Повтор с тем же ID ничего не списывает. После подтверждения переноса 125 из escrow в кассу автомат переходит в `Idle` без выдачи сдачи.

Отмена на 100 центах оставляет банку на месте. Пока возврат выполняется, `AcceptingPayment` хранит признак незавершённой отмены, ввод закрыт. Подтверждение возврата освобождает резерв и завершает сессию. При неизвестном исходе автомат переходит в `OutOfService` до сверки.

Повтор отмены в `Idle` в этой модели отклоняется как недопустимая команда. Повтор сообщения от устройства с тем же идентификатором обрабатывается идемпотентно.

---

## Q8. State pattern: интерфейс + 6 конкретных классов (!)

```text
Автомат на Java 21 должен поддержать шесть режимов. В Idle разрешён выбор товара, в AcceptingPayment до начала возврата разрешены внесение денег и отмена, а в Dispensing покупательские команды запрещены. У контекста одна точка входа на каждую покупательскую команду.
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
| `IdleState` | Выбор доступного слота создаёт сессию и резерв. При пустом слоте показывает сообщение. |
| `ProductSelectedState` | Первый взнос запускает проверку готовности к выдаче. Отмена до внесения денег освобождает выбранный товар. |
| `AcceptingPaymentState` | До отмены принимает взносы, отмену или действующий таймаут. При начатом возврате ждёт его результат. |
| `DispensingState` | После сигнала устройства учитывает выдачу один раз. Завершает расчёт или запрашивает сдачу. |
| `ReturningChangeState` | Учитывает фактический результат размена по резерву, созданному перед запуском мотора. |
| `OutOfServiceState` | Сообщает о недоступности. Сервисный вход разрешает новые покупки после сверки. |

Общий метод готовности используют первое и последующие внесения. Он проверяет оплату и резервы, долговечно запоминает команду, затем инициирует физическое действие. Если кассета откажет при выдаче уже зарезервированной сдачи, сохраняется обязательство вернуть остаток. Успех возврата фиксируется по факту. Перед диспетчеризацией обратного вызова координатор сверяет идентификатор покупки и команды.

Один координатор записывает решение и намерение до команды мотору или возвратному механизму. При закрытии ввода он также гасит таймер и завершает учёт уже начатого приёма денег. Результат возврата приходит отдельным внутренним событием. Повторные подтверждения отсеиваются до вызова `State`.

---

## Q9. Защита от недопустимых действий: что блокировать в каждом состоянии

```text
Менять слот до закрытия покупки запрещено. В AcceptingPayment внесено 100 из 125 центов. Со старого экрана пришёл выбор другого слота. После доплаты координатор зафиксировал выдачу и перешёл в Dispensing. Отмена поступила до ответа мотора, остановка которого не гарантирована. Затем датчик подтвердил текущую команду. Отмена конкурирует за одно решение с выдачей.
Как должны отработать домен и интерфейс в каждом случае?
```

Домен проверяет допустимость команды в текущем состоянии. Панель делает те же ограничения видимыми для покупателя. У мотора нет покупательской кнопки запуска, а подтверждения приходят со стороны оборудования.

| Состояние | Выбор | Приём денег | Отмена | Событие оборудования |
|---|---|---|---|---|
| `Idle` | Доступный слот | Закрыт | Запрещена | Нет ожидаемого результата выдачи |
| `ProductSelected` | Сначала отменить текущий выбор | Открыт по правилам оплаты | Разрешена | Подтверждённый взнос |
| `AcceptingPayment` | Запрещён | До начала отмены | Пока решение не принято | Подтверждённый взнос или возврат |
| `Dispensing` | Запрещён | Закрыт | Запрещена | Результат команды мотору |
| `ReturningChange` | Запрещён | Закрыт | Запрещена | Результат выдачи сдачи |
| `OutOfService` | Сообщение о недоступности | Закрыт | Новых покупательских отмен нет | Результаты незавершённых эффектов для сверки |

В сценарии карточки домен отклоняет выбор нового слота и сохраняет 100 центов в текущей покупке. Отмена после фиксации намерения выдачи тоже отклоняется. Подтверждение от датчика принимается для ожидаемой команды этой покупки. Запрещённое действие в Java API может давать `IllegalStateException`. На панели это превращается в понятное сообщение. Монетоприёмнику отдельно запрещают физически принимать монеты, когда внесение денег закрыто.

---

## Q10. Основной сценарий: выбор → оплата → выдача → сдача

```text
Два независимых прогона начинаются с пяти единиц A3 по 125 центов. Выбор резервирует одну единицу. Физический остаток учитывают по датчику, доступное количество исключает резервы. Принимаются 25 центов, затем банкнота 100 в первом прогоне или 200 во втором. Взносы остаются в возвратном escrow до подтверждения выдачи товара.
Для сдачи доступны только четыре монеты по 25. После старта мотора инкассатор может забрать любые свободные монеты. Только резерв защищает их. Запуск разрешён при полной оплате и гарантии точной сдачи до выплаты. Все устройства подтверждают успех.
Как распределить действия между State, координатором, складом и разменником? Каковы остаток товара и сдача в каждом прогоне?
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

Контекст передаёт событие текущему `State`. Тот вызывает координатор покупки, который управляет резервами, журналом и командами устройств. Простой подсчёт свободных монет оставляет инкассатору возможность изъять их, пока работает мотор.

```mermaid
sequenceDiagram
    actor C as Покупатель
    participant VM as VendingMachine
    participant S as Текущее State
    participant P as Координатор
    participant M as Мотор
    participant E as Escrow
    participant Inv as Inventory
    participant CD as ChangeDispenser
    participant Log as AuditLog
    C->>VM: selectProduct(A3)
    VM->>S: select(A3)
    S->>P: открыть покупку
    P->>Inv: удержать единицу A3
    P->>Log: сохранить резерв и цену 125
    loop Для каждого взноса
        E-->>VM: подтверждён приём с ID
        VM->>S: moneyAccepted
        S->>P: учесть взнос
        P->>Log: сохранить сумму и место хранения
    end
    opt Переплата
        P->>CD: удержать 4 монеты по 25
        CD-->>P: резерв подтверждён
    end
    P->>Log: закрыть отмену и записать намерение выдачи
    P->>M: выдать A3
    M-->>P: выход подтверждён
    P->>Inv: погасить резерв и списать по ID команды
    P->>Log: подтвердить выдачу и записать намерение переноса
    P->>E: перенести взносы в кассу
    E-->>P: перенос подтверждён
    P->>Log: записать перенос
    opt Сдача 100 центов
        P->>Log: записать намерение выплаты
        P->>CD: выдать резерв
        CD-->>P: выплачено 100
        P->>Log: записать результат
    end
    P->>Log: завершить продажу
    P-->>VM: расчёт завершён
    VM-->>C: покупка завершена
```

В обоих прогонах остаток уменьшается с 5 до 4. При `25 + 100 = 125` результат проходит из `Dispensing` в `Idle`. Во втором прогоне принято `25 + 200 = 225` и машина выдаёт `225 − 125 = 100` центов сдачи через `ReturningChange`. Журнал связывает входную сумму, товар и подтверждённую сдачу с одной покупкой.

Списание и запись результата повторно применимы по одному ID без второго списания. Перенос из escrow в кассу не увеличивает общую наличность. В этой конфигурации отдельный фонд для отмены не нужен. Если банкнота уходит в невозвратный стекер, резерв компенсации из Q11 держат до подтверждения продажи либо расходуют на возврат. Его нельзя одновременно обещать на сдачу. Если из четырёх монет вышли три и четвёртая достоверно осталась внутри, журнал фиксирует выплату 75 и долг 25. При неизвестном положении последней монеты сначала нужна сверка.

---

## Q11. Отмена в середине оплаты – возврат денег

```text
Координатор принял отмену до фиксации решения о выдаче. Внесено 125 центов. Монета 25 в возвратном escrow, банкнота 100 в стекере без механизма выдачи банкнот. Для компенсации удержаны четыре монеты по 25. Escrow и разменник подтверждают выплаты независимо. В отдельной карточной сессии PaymentIntent имеет статус requires_capture, списание ещё не запускалось.
Что и каким способом нужно вернуть до закрытия каждой сессии?
```

Приняв отмену, координатор фиксирует её до отправки команд и закрывает ввод. Для каждого устройства он хранит отдельное намерение и подтверждённый результат. Наличную сессию закрывают, когда подтверждены обе выплаты. Для карты проверяют статус исходного платежа.

```text
CASH: escrow вернуть 25 центов, дождаться подтверждения
CASH: выдать из зарезервированного фонда 4 × 25 центов
CARD: отменить подтверждённую авторизацию с ручным capture
SUCCESS: зафиксировать результат, освободить товар, перейти в Idle
UNKNOWN: сохранить незавершённый возврат, сверить исход
```

При подтверждении только возврата из escrow остаётся обязательство на 100 центов. Повторный сигнал о тех же 25 не уменьшает его. Банкнота остаётся в стекере, поэтому компенсацию обеспечивают до её приёма. После выплаты всех 125 центов резерв монет израсходован. При успешной продаже резерв компенсации освобождают.

Для карты достаточно подтверждённой [отмены PaymentIntent](https://docs.stripe.com/api/payment_intents/cancel). Срок, когда эмитент снова покажет средства доступными, автомат не определяет. Если списание состоялось, при доказанной невыдаче нужен возврат по исходному платежу.

Локальная запись о намерении помогает восстановиться после сбоя. При потерянном ответе от оборудования или шлюза повторяют проверку по идентификатору эффекта. Возврат фиксируют по подтверждённой сумме.

---

## Q12. Нет товара и недостаточно денег

```text
Сценарий 1: Idle, A3 пуст, покупатель выбирает A3.
Сценарий 2. В B2 зарезервирована единица за 125 центов. Принято 25 центов, возврат исправен. Таймер отмены настроен на 30 секунд после последнего принятого взноса. Новых событий за этот срок нет. При одинаковом времени сначала обрабатывается таймер, затем предложение валидатора.
Что меняется в состоянии, балансе, остатке и сообщении в каждом случае?
```

Если A3 пуст, выбор из `Idle` оставляет машину в `Idle`: товар не резервируется, баланс остаётся нулевым. Панель показывает «Товар закончился». При 25 центах из 125 в B2 машина остаётся в режиме приёма оплаты. По истечении 30 секунд бездействия она возвращает 25 центов и после подтверждения освобождает резерв B2. Остаток товара не меняется в обоих сценариях.

Таймер привязывают к покупке и последнему принятому событию. Его callback обрабатывается тем же координатором, что и платёж. Опоздавший таймер старой сессии и таймер, уже заменённый новым после взноса, игнорируются.

```java
// Фрагмент координатора. Вызывается в той же очереди, что и взносы.
void onUserInactive(long sessionId, long timerVersion) {
    if (currentPurchase != null
            && currentPurchase.id() == sessionId
            && currentPurchase.timerVersion() == timerVersion
            && currentPurchase.canStillCancel()) {
        currentState.timeout(sessionId);
    }
}
```

Взнос до истечения срока обновляет версию таймера или завершает приём. Ровно на границе сначала фиксируется отмена. Валидатор возвращает новое предложение без зачисления. После решения о выдаче старый таймер уже не действует.

---

## Q13. Паттерны GoF (!)

```text
Режимы меняют допустимые команды. Автомат выбирает наличный или карточный способ расчёта для продажи. Администратору нужен сигнал о низком остатке, а часть сервисных операций требуется ставить в очередь и журналировать.
Какие паттерны помогают выполнить каждое требование и какие здесь необязательны?
```

Сильный ответ – не просто перечислить паттерны, а привязать каждый к конкретной проблеме в этом дизайне. State и Strategy здесь несущие, остальные – опциональные расширения, которые стоит назвать, чтобы показать кругозор, но не тащить в базовое решение без необходимости.

| Паттерн | Где | Зачем |
|---|---|---|
| **State** (главный) | `VendingMachine` + `State` интерфейс + 6 конкретных классов | Убрать `switch/if` по состоянию, добавлять состояния без правки Context |
| **Strategy** | `PaymentStrategy` (Cash/Card/NFC) | Подменять способ оплаты, добавлять новые без правки VM |
| **Observer** | `InventoryObserver` слушает `Inventory.decrement` | Low-stock алерт админу, dashboard updates |
| **Command** | `AdminCommand`: `RefillCommand`, `SetPriceCommand`, `EnterMaintenanceCommand` | Очередь admin-действий и их запись в audit log; для undo интерфейсу нужен ещё `undo()` и снимок состояния |
| **Singleton** | `VendingMachine` (один на физический автомат) | Один контроллер на физическое устройство задаёт область жизни объекта. Глобальный Singleton для этого не нужен. |
| **Factory Method** | `StateFactory.create(StateType, vm)` | Если состояний много и они с зависимостями. Статический `create` со switch – это Simple Factory, идиома, а не паттерн из каталога GoF |
| **Template Method** | `AbstractPaymentStrategy.process()` = validate → charge → log | Общий каркас для всех payment-стратегий |

**Observer – пример:**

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

**Command – для admin restocking:**

```java
public sealed interface AdminCommand
        permits RefillCommand, SetPriceCommand, EnterMaintenanceCommand {
    void execute(VendingMachine vm);
}
public record RefillCommand(String slotId, int qty) implements AdminCommand {
    public void execute(VendingMachine vm) {
        vm.refillAfterAccessCheck(slotId, qty);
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

- **Дублирование** – один и тот же `switch` по состоянию в каждом из ~5 методов.
- **Нарушение OCP** – новое состояние требует правок во *всех* методах сразу, легко что-то забыть.
- **Состояние трудно протестировать изолированно** – сначала надо привести весь объект в нужное состояние, и тест тянет за собой всю логику класса, а не одну ветку.
- Правила одного режима приходится искать в нескольких обработчиках.

**Как State это лечит:**

- Каждое состояние – отдельный класс, всё его поведение собрано в одном месте.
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

- **Каноническая система монет** – это система, в которой жадный алгоритм всегда выдаёт оптимум.
- US (1, 5, 10, 25 центов) – каноническая.
- EUR (1, 2, 5, 10, 20, 50 центов) – каноническая.
- **Контрпример** (неканоническая система): номиналы {1, 3, 4} и сдача 6 – жадный возьмёт `4+1+1 = 3 монеты`, а оптимум `3+3 = 2 монеты`. Именно из-за таких систем жадность нельзя применять вслепую.

В карточке при неограниченном запасе получается `25 + 5`. В ограниченных кассетах greedy берёт 25 и не может набрать ещё 5. Точное решение `10 + 10 + 10` существует. Даже успешный greedy на ограниченном фонде может использовать больше монет, чем оптимум. Например, для 30 центов при одной монете 25, трёх по 10, пяти по 1 и без монет по 5 он выдаёт шесть монет. Если требуется минимум, проверяйте ответ точным алгоритмом. [Исследование канонических систем, Xuan Cai](https://arxiv.org/abs/0809.0400)

**Сложность:** `O(n + k)`, где `n` – число номиналов (внешний цикл), `k` – число выданных монет: внутренние `while` суммарно дают ровно `k` итераций. На практике выполняется мгновенно.

---

## Q16. Алгоритм DP для произвольных номиналов

```text
Номиналы 1, 3 и 4 цента, запас каждого не ограничен, целевая сумма 6. Требуется вернуть минимальное число монет и сами номиналы. Для другой кассы есть только номиналы 5 и 10, целевая сумма 3.
Как таблица DP и восстановление ответа работают на этих двух входах?
```

Если система монет неканоническая (или нужна гарантия оптимума при любом наборе номиналов), на смену жадности приходит динамическое программирование. Идея: `dp[i]` – минимальное число монет, чтобы набрать сумму `i`; считаем снизу вверх от 0 до целевой суммы, перебирая для каждой суммы все номиналы. Массив `prev` хранит, какой монетой пришли в каждую сумму, – по нему потом восстанавливается сам набор монет. Считать удобнее в целых центах, чтобы уйти от дробей.

```java
// Учебный лимит автомата в центах USD.
static final int MAX_TARGET = 10_000;

static int targetCents(BigDecimal amount) {
    int cents = amount.movePointRight(2).intValueExact();
    if (cents < 0 || cents > MAX_TARGET) throw new IllegalArgumentException();
    return cents;
}

static Optional<List<Integer>> minimumCoins(int target, int[] coins) {
    if (target < 0 || target > MAX_TARGET) throw new IllegalArgumentException();
    for (int c : coins) if (c <= 0) throw new IllegalArgumentException();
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

Перед выделением массивов `targetCents(new BigDecimal("0.06"))` даёт 6. Для `"0.001"` и `"21474836.48"` метод [intValueExact](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/math/BigDecimal.html#intValueExact()) выбрасывает `ArithmeticException` из-за дробного цента или переполнения. Для `"100.01"` срабатывает отдельный лимит автомата.

В конечном фонде для каждого номинала перебирают от нуля до доступного числа монет, беря остаток суммы из предыдущего слоя DP. Если достаточно любого плана, успешный greedy можно проверить и зарезервировать. Когда нужен минимум, даже найденный план требует проверки точным поиском при отсутствии доказанной гарантии оптимальности. Неограниченный DP может предложить отсутствующие монеты.

---

## Q17. Режим «только без сдачи» и граничные случаи

```text
В режиме «только без сдачи» переплата запрещена независимо от запаса монет. Единица за 125 центов зарезервирована, 100 приняты и доступны к возврату. В этой конфигурации валидатор поддерживает и 25, и 50 центов. В двух независимых попытках он удерживает предложенную монету до решения. В кассетах есть 25 центов для размена. Остальные условия выдачи выполнены.
Как меняются баланс и доступность выдачи в обоих случаях?
```

Правило приёма задаёт режим автомата. Состояние кассет важно для выбора режима и для продаж со сдачей. В этой конфигурации набор номиналов расширен по сравнению с Q4.

В карточке монета в 25 центов даёт ровно 125, сдача нулевая, автомат может начать выдачу при выполнении остальных условий. Монета в 50 центов дала бы 150 и потребовала бы 25 сдачи. Валидатор возвращает эту монету до подтверждения приёма, баланс остаётся 100. Покупатель может внести подходящий номинал или отменить покупку и получить ранее внесённые деньги.

```java
// Фрагмент правила для монеты, которую валидатор ещё может вернуть.
long proposedBalance = Math.addExact(acceptedBalance, offeredCoin);
long change = proposedBalance - price;
if (change > 0 && (exactOnly ||
        !changeDispenser.tryReserveExact(change, purchaseId))) {
    coinValidator.rejectOfferedCoin();
} else {
    coinValidator.acceptOfferedCoin();
}
```

При включённой выдаче сдачи автомат резервирует сдачу с учётом конечных остатков. Для проверки выполнимости подходит bounded DP. Если подходит любой точный набор, greedy можно использовать как быстрый путь к допустимому набору с проверкой результата. После отказа greedy поиск продолжают, чтобы не исключить размен из трёх монет по 10 в примере Q15. Резерв по идентификатору покупки защищает от одновременной инкассации или другого расходования монет. При неуспехе приёма текущей монеты резерв освобождают после установления исхода.

Если оборудование уже переместило деньги туда, откуда их нельзя выдать, автомату нужен заранее обеспеченный способ возврата. Сбой при возврате или выдаче уже зарезервированной сдачи оставляет незавершённое денежное обязательство в журнале. Режим обслуживания нужен при неисправности или невозможности корректно продолжать продажи.

---

## Q18. Применение принципов SOLID

```text
VendingMachine напрямую создаёт StripeClient. Ядро обязано компилироваться без Stripe SDK и поддерживать замену провайдера без изменения контракта покупки. Локальный тест должен воспроизвести успех и отказ без сети. Наличные обслуживаются отдельно от карточного шлюза. Служебные команды доступны только через отдельный интерфейс и не входят в State.
Где преобразовать статусы провайдера, как подключить тестовую реализацию и какие принципы SOLID объясняют границы?
```

Проверяйте зависимости на двух уровнях. Сначала соберите модуль покупки без SDK. Затем подайте через тестовую реализацию разные исходы одной и той же операции. Такой тест различает независимость сборки и возможность работать без сети.

**SRP (единственная ответственность)** – каждый класс делает одну вещь:
- `VendingMachine` – координация (Context) и тонкая точка входа для admin-команд.
- Каждый `State` – поведение в одном режиме.
- `Inventory` – управление товаром.
- `ChangeDispenser` – выдача сдачи.
- `AuditLog` – логирование.

**OCP (открытость/закрытость).** Для `MaintenanceCalibrationState` добавляют класс и меняют правила входа и выхода из этого режима. Обработчики `VendingMachine` продолжают делегировать события через общий интерфейс.

**LSP (подстановка Лисков)** – все реализации `State` взаимозаменяемы, потому что контракт объявлен явно: операция, недопустимая в текущем режиме, завершается `IllegalStateException`. Раз это часть контракта супертипа, а не сюрприз конкретной реализации, вызывающий код одинаково работает с любым состоянием. Default-метод при этом лишь задаёт поведение по умолчанию – переопределить его реализация вправе.

**ISP (разделение интерфейсов).** `State` ограничен событиями покупки. У административных операций есть отдельный вход с проверкой прав, поэтому состояния покупки не зависят от интерфейса администрирования.

**DIP (инверсия зависимостей).** Контракты `PaymentStrategy` и `Result` из Q4 определены в ядре. Адаптер Stripe переводит `requires_capture` в `AUTHORIZED`, `processing` в `PENDING`, а подтверждённое списание в `CAPTURED`. Связывает объекты точка сборки приложения. Заглушка `StripeClient` отключит сеть, но оставит зависимость компиляции от SDK, если этот тип есть в конструкторе ядра. Для проверки решения о выдаче подставьте реализацию доменного контракта, возвращающую `CAPTURED` или `FAILED`. В этой модели только первый исход позволяет продолжить карточную продажу.

---

## Q19. Параллельное пополнение и покупка: synchronized / ReentrantLock (!)

```text
В Java 21 покупка и пополнение используют один объект Inventory. У A3 остаток 1. Одна подтверждённая продажа уменьшает остаток на 1, одно пополнение добавляет 10. В обеих операциях изменение состоит из чтения и записи.
Как защитить инвариант, и каким будет итог при любом порядке двух успешных операций?
```

Если оба потока прочтут 1, продажа подготовит 0, а пополнение 11. Последняя запись оставит 0 или 11. Защитите чтение, проверку и запись одним монитором. В листинге показано изменение физического остатка по уже проверенному уникальному подтверждению. Резервы и дедупликация вынесены за пределы примера.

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

Оба порядка дают `1 − 1 + 10 = 10`. Единицу резервируют при выборе. При подтверждении списание и погашение резерва выполняют вместе. Чтение снимков защищают тем же монитором. Внешние обработчики и механика работают за его пределами.

[ConcurrentHashMap.compute](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ConcurrentHashMap.html#compute(K,java.util.function.BiFunction)) атомарно заменяет значение для ключа. Оба пути могут вычислять новый неизменяемый снимок слота внутри `compute`. Прямая запись `slots.get(id).quantity++` по общей ссылке обходит эту защиту. Для нескольких слотов одной корзины нужна отдельная координация.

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

**Lock-free вариант** – на `AtomicInteger` и CAS-цикле (compare-and-set): обновляем счётчик без блокировки, повторяя попытку, если кто-то опередил.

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

**Что выбрать на практике:** реальный автомат однопользовательский – у машины физически один человек, поэтому конкурируют не два покупателя, а покупка и admin-операция (через сервисный порт / удалённо). Для такой нагрузки `synchronized` полностью достаточно; lock-free здесь – преждевременная оптимизация (overengineering), и это стоит честно сказать на собеседовании.

**Самый чистый вариант на время пополнения:** перевести машину в `OutOfService` на время `refill`. Окно гонки это резко сужает, но не закрывает само по себе: сам переход в `OutOfService` – тоже изменение общего состояния, поэтому он должен быть атомарным и дожидаться завершения уже начатой покупки.

---

## Q20. Сбой питания при выдаче, замятие монет, мошенничество

```text
В журнале v17 сохранены подтверждение оплаты, резерв A3 и намерение выдачи с ID команды. После сбоя нет записи результата. Питание могло пропасть до выхода товара или после выхода до записи. Датчик импульсный, независимого счётчика нет, мотор не запоминает ID. По правилам аппарата открытая операция требует сверки до следующей продажи.
Какие выводы допустимы и какое действие безопасно до сверки?
```

При приёме денег отдельно сохраняют ID взноса, сумму, место хранения, резерв возврата или ссылку на платёж и его статус. При сбое после этой записи, но до намерения выдачи, оплата уже известна. По протоколу Q8 без зафиксированного намерения команда не могла уйти. Если сбой произошёл ещё до записи приёма, сверяют также валидатор или шлюз.

После команды результат и погашение складского резерва можно записать одной транзакцией. При раздельных хранилищах сначала сохраняют подтверждение, затем идемпотентно применяют списание по ID команды. После сбоя между записями повторяют только складской шаг.

| Доказательство после запуска | Действие |
|---|---|
| Подтверждён выход товара | Учесть выдачу один раз, проверить оплату и остаток сдачи. |
| Достоверно известно, что товар не выдан | Освободить резерв и оформить отмену или возврат по исходной оплате. |
| Результат неизвестен | Сохранить незавершённую операцию и заблокировать повтор выдачи до сверки. |

В карточке возможны оба физических исхода. Отсутствие отметки не доказывает, что товар остался в ячейке. Импульсный датчик не воспроизводит потерянное событие после питания. Сверку можно усилить долговечной телеметрией устройства с идентификатором команды. Если такой функции нет, нужен регламент ручной сверки товара, кассы и записи платежа. Идемпотентность записи в БД защищает учёт. Для безопасного повтора физической команды отдельная гарантия нужна от самого устройства.

Даже долговечный журнал контроллера может отставать от мотора. Доказательством невыдачи служит, например, окончательный отказ устройства до запуска с гарантией, что команда больше не исполнится. Для повтора без риска второй выдачи устройство должно сохранять защиту от повторного эффекта по ID через перезапуск, включая сбой сразу после движения механизма. В v17 такой гарантии нет. До сверки нельзя автоматически ни выдавать повторно, ни возвращать деньги.

При замятии баланс увеличивают только после аппаратного подтверждения приёма. Если положение монеты неизвестно, закрывают приём, сохраняют событие для сверки и вызывают обслуживание. Валидатор проверяет номинал и подлинность до зачисления, а контроллер связывает каждый подтверждённый взнос с одной покупкой.

Для безналичной оплаты используют сертифицированный терминал и идентификаторы операции провайдера. Домен продажи и журнал обходятся без PAN, PIN и данных дорожки. Точные требования к терминалу, хранению и обработке определяет договор интеграции. Для лимитов и отказов важен результат терминала или процессинга. [Stripe Terminal, приём карт](https://docs.stripe.com/terminal/payments/collect-card-payment)

---

## Q21. Журнал транзакций (audit log)

```text
В начале смены во всех наличных отсеках 2000 центов. На обеих границах смены escrow пуст. Принято 750, выдано 125 сдачи и 100 наличного возврата, инкассировано 500. Других движений наличных нет. По карте отдельно списано 900 центов.
Что ожидается при пересчёте наличных, и какие записи нужны для сверки продажи с картой и с физической выдачей?
```

Журнал связывает платёж, выдачу и возврат с конкретной покупкой. Одной выписки эквайера недостаточно для ответа на вопрос, вышел ли товар. Сверяйте подтверждения каждого устройства отдельно.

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
В первом сценарии покупатель согласился на 125 центов. Пока предложение действует, цена каталога выросла до 150. Во втором сценарии две единицы стоят 125 и 175 центов. До оплаты скидку 30 распределили по строкам как 10 и 20. Шлюз сначала сообщил processing, затем подтвердил списание всей суммы со скидкой. Выдана только первая единица, невыдача второй доказана. Возврат равен оплаченной сумме невыданной строки.
Какую цену применять в первом сценарии? Когда можно начать выдачу во втором и сколько вернуть при частичном успехе?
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

В корзине зафиксированы `125 − 10 = 115` и `175 − 20 = 155` центов. К оплате 270. До подтверждения списания выдача закрыта. За вторую строку возвращают 155 по ID исходного платежа, за первую остаётся 115. Повторное сообщение о невыдаче той же строки не создаёт второй возврат. Текущие цены каталога в расчёт не входят.

---

## Q23. Подход к тестированию: переходы состояний + property-based

```text
В каждом независимом прогоне в кассетах и escrow вместе 200 центов. Счётчики на входе и выходе фиксируют физическое движение денег, остаток можно пересчитать по отсекам. В первом прогоне принято 150 и выдано 25 сдачи. Во втором принято 100 и оформлена отмена с отдельным подтверждением возврата всех 100. Пополнений и инкассации нет. Уведомление устройства может потеряться или повториться.
Какие проверки нужны на отдельных переходах и какой инвариант годится для случайных последовательностей?
```

Конечный автомат удобно тестировать именно потому, что он формально описан. Диаграмма переходов из Q7 напрямую превращается в матрицу тест-кейсов «из состояния X по событию Y → ожидаем состояние Z». А самое ценное свойство (деньги не теряются) проверяется property-based тестом, который сам генерирует случайные последовательности действий.

**1. Тесты по таблице переходов:** каждая допустимая стрелка диаграммы – отдельный кейс.

```java
// Фрагмент теста с управляемым устройством. Цена A3 равна 125.
@Test
void cancellationWaitsForReturn() {
    var f = HardwareFixture.withChangeFund(200);
    f.select("A3");
    assertThat(f.mode()).isEqualTo(PRODUCT_SELECTED);
    f.acceptIntoEscrow(100);
    assertThat(f.mode()).isEqualTo(ACCEPTING_PAYMENT);
    f.cancel();
    assertThat(f.returnCommands()).hasSize(1);
    assertThat(f.inputOpen()).isFalse();
    assertThat(f.mode()).isNotEqualTo(IDLE);
    var id = f.returnCommands().getFirst().id();
    f.devicePaysOnce(id, 100);
    f.confirmReturn(id, 100);
    f.confirmReturn(id, 100);
    assertThat(f.mode()).isEqualTo(IDLE);
    assertThat(f.returnCommands()).hasSize(1);
    assertThat(f.exitCounter()).isEqualTo(100);
    assertThat(f.reserved("A3")).isZero();
}
```

**2. Недопустимые переходы:** проверяем, что запрещённое действие падает с `IllegalStateException`.

```java
@Test
void insertMoney_inIdle_throwsIllegalState() {
    var vm = idleFixture().machine();
    assertThatThrownBy(() -> vm.insertMoney(new CoinMoney(Coin.QUARTER)))
        .isInstanceOf(IllegalStateException.class);
}
```

**3. Property-based (jqwik).** Генерируем последовательности команд, а тестовый адаптер независимо фиксирует подтверждённый приём и выдачу денег. Проверяем начальную сумму плюс реально принятые деньги минус реально выданные. В обоих сценариях считаем все наличные отсеки вместе, включая escrow. При успехе остаётся `200 + 150 − 25 = 325`, при отмене `200 + 100 − 100 = 200`. Снаружи наблюдаем сдачу и возврат; выручка уже входит в итоговый остаток.

```java
// События стенда. Сценарий начинается после сброса стенда в Idle.
@Property
void cashIsConserved(@ForAll("eventSequences") List<Event> events) {
    var f = HardwareFixture.withChangeFund(200);
    var model = new PurchaseModel(125);
    for (var event : events) {
        var expected = model.step(event);
        var actual = f.drive(event);
        assertThat(actual).isEqualTo(expected);
        assertThat(f.countContentsIncludingEscrow()).isEqualTo(
            200 + f.entryCounter() - f.exitCounter());
    }
}

@Provide
Arbitrary<List<Event>> eventSequences() {
    return Arbitraries.of(SELECT_A3, OFFER_25, OFFER_100, OFFER_200,
        CANCEL, PRODUCT_OK, PAY_75_OF_100, LOSE_CALLBACK,
        DUPLICATE_LAST_CALLBACK, CONFIRM_RETURN, TIMEOUT)
        .list().ofMinSize(1).ofMaxSize(20);
}
```

`PurchaseModel` предсказывает режим, решение и список новых команд. `drive` преобразует ожидаемое исключение недопустимой команды в результат отказа. Для невозможного аппаратного события стенд и модель возвращают «нет ожидаемой команды». Счётчики срабатывают при пересечении границы аппарата, даже если callback потерян. Пересчёт суммирует содержимое отсеков независимо от счётчиков. Внутренний перенос из escrow не меняет ни один счётчик.

Закрепите редкие трассы отдельными тестами. Начните с отмены в `Idle` и проверьте отказ без команд. Затем внесите 25 и 200 за товар ценой 125. После подтверждения товара и окончательной выплаты только 75 из 100 внутри будет `200 + 225 − 75 = 350`, долг составит 25. В другом прогоне потеря сообщения о выходе товара оставляет исход неизвестным. Повтор полученного подтверждения не запускает мотор или выплату ещё раз.

**4. Тесты на конкурентность:** нагружаем `Inventory` множеством потоков и проверяем, что обновления не теряются (lost update из Q19) – итоговый остаток сходится.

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

Например, вызов `setState(Idle)` при незакрытом балансе 100 откроет новую покупку и потеряет связь денег с прежним покупателем. Видимость package-private всё ещё позволяет сделать это из того же пакета. Команда завершения должна проверить подтверждения, отсутствие долга и закрытие резервов перед переходом.

| Антипаттерн | Почему плохо | Как правильно |
|---|---|---|
| `switch (state)` в каждом методе | Дублирование, нарушение OCP | State pattern |
| `double price` | Ошибки floating-point | `BigDecimal` + scale=2 |
| `String state` («idle», «paid») | Тип-как-строка: опечатки молча проходят компиляцию | Enum или классы State |
| Публичный `vm.setState(SomeState)` | Любой код может сломать автомат | Непубличный переход через контроллер с проверкой состояния |
| Бизнес-логика в UI | Тесты тянут за собой UI-обвязку: медленно и хрупко, headless спасает лишь частично | Домен отделён, UI лишь делегирует |
| `Map<String, Integer>` вместо inventory | Нет инкапсуляции, гонки | Класс `Inventory` с synchronized-методами |
| Чувствительные карточные данные в журнале | Расширяется доступ к данным карты | Для сверки используют идентификатор платежа провайдера |
| `Thread.sleep` для таймаута | Блокирует поток | `ScheduledExecutorService` и проверка версии таймера |
| Один гигантский метод `process()` | God-метод | Каждая операция = отдельный метод State |
| `vm.getInventory().getSlots()` отдаёт изменяемую `Map` | Вызывающий код может сломать инварианты | Неизменяемые DTO, скопированные под блокировкой |

В Java-примере выводится `0`: `unmodifiableMap` запрещает менять состав отображения через обёртку. Она оставляет тот же изменяемый объект `Slot` доступным по ключу. Неизменяемый снимок должен содержать и неизменяемые значения, например `SlotSnapshot` с идентификатором и числом единиц. [Java SE 21, Collections.unmodifiableMap](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Collections.html#unmodifiableMap(java.util.Map))

**Запах кода – «много `instanceof`»:**

```java
// ПЛОХО
if (state instanceof IdleState) { ... }
else if (state instanceof ProductSelectedState) { ... }
```

Если вы пишете такие цепочки, значит поведение, которому место **внутри** State, вытащено наружу. Лечится переносом этой логики в метод соответствующего состояния – тогда диспетчеризация по состоянию делается полиморфизмом, а не вручную.

---

## See also

- [System Design Interview – meta-методология](./system-design-interview.md)
- [OO Design: Parking Lot – родственный паттерн (Strategy/Factory)](./design-parking-lot-oo-interview.md)
- [OO Design: Elevator – State pattern + multi-elevator scheduling](./design-elevator-oo-interview.md)
- [Java Core – enum, sealed, records, BigDecimal](../programming-languages/java/java-core-interview.md)
- [Java Concurrency – synchronized, ReentrantLock, AtomicInteger](../programming-languages/java/java-concurrency-interview.md)
- [Clean Architecture – слои, DIP, тестируемость](../architecture/clean-architecture-interview.md)
- [Dynamic Programming – change-making как unbounded knapsack](../algorithms/algorithmic-paradigms/dynamic-programming-interview.md)
- [Algorithms – greedy, complexity analysis](../algorithms/algorithms-interview.md)
- [Design Payment System – реальная интеграция со Stripe/3DS](./design-payment-system-interview.md)
