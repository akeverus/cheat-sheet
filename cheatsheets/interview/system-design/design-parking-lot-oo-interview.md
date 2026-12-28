---
title: "OO Design: Дизайн парковки"
description: "Низкоуровневый дизайн Parking Lot — классическая задача OO design на интервью. Классы, паттерны (Singleton, Strategy, Factory, Observer), thread safety, SOLID."
tags:
  - interview
  - system-design
  - design-parking-lot
  - oo-design
type: "interview"
difficulty: "intermediate"
aliases:
  - "Design Parking Lot interview"
  - "Parking Lot OO design"
  - "Дизайн парковки собеседование"
  - "LLD Parking Lot"
updated: "2026-05-22"
---

# OO Design: Parking Lot — собеседование

> Дата актуализации: 2026-05-22

Классическая задача на Low Level Design (LLD): спроектировать систему управления парковкой. Цель — показать владение OOP, паттернами GoF, SOLID, многопоточностью, а не нарисовать «всё что вспомнил». Интервьюер смотрит на структуру классов, разделение ответственности, эволюционируемость и обработку конкурентных кейсов.

## Полезные ссылки

- [Refactoring Guru — каталог паттернов GoF](https://refactoring.guru/ru/design-patterns)
- [Baeldung — SOLID Principles in Java](https://www.baeldung.com/solid-principles)
- [Educative — Object-Oriented Design Interview](https://www.educative.io/courses/grokking-the-object-oriented-design-interview)
- [Source Making — Design Patterns](https://sourcemaking.com/design_patterns)
- [Martin Fowler — Patterns of Enterprise Application Architecture](https://martinfowler.com/eaaCatalog/)
- [Java Concurrency in Practice](https://jcip.net/) — Goetz et al., классика по многопоточности
- [Effective Java — Joshua Bloch](https://www.oreilly.com/library/view/effective-java-3rd/9780134686097/) — главы по immutability, builder, singleton

## Содержание

**Requirements и use cases**
- [Q1. Какие у системы functional и non-functional требования (!)](#q1-какие-у-системы-functional-и-non-functional-требования)
- [Q2. Кто actors и какие use cases (!)](#q2-кто-actors-и-какие-use-cases)
- [Q3. Что сразу отрезаем как out of scope](#q3-что-сразу-отрезаем-как-out-of-scope)

**Классы и responsibilities**
- [Q4. Иерархия Vehicle (!)](#q4-иерархия-vehicle)
- [Q5. Иерархия ParkingSpot (!)](#q5-иерархия-parkingspot)
- [Q6. ParkingFloor — что хранит и за что отвечает (!)](#q6-parkingfloor-что-хранит-и-за-что-отвечает)
- [Q7. ParkingLot — почему Singleton оправдан (!)](#q7-parkinglot-почему-singleton-оправдан)
- [Q8. Ticket и Payment — почему две разные сущности (!)](#q8-ticket-и-payment-почему-две-разные-сущности)
- [Q9. ParkingRate — табличное ценообразование (!)](#q9-parkingrate-табличное-ценообразование)

**UML и диаграммы**
- [Q10. Class diagram целиком (!)](#q10-class-diagram-целиком)
- [Q11. Sequence: въезд автомобиля](#q11-sequence-въезд-автомобиля)
- [Q12. Sequence: выезд и оплата](#q12-sequence-выезд-и-оплата)
- [Q13. State diagram билета](#q13-state-diagram-билета)

**Паттерны GoF**
- [Q14. Какие паттерны GoF задействованы (!)](#q14-какие-паттерны-gof-задействованы)
- [Q15. Strategy для PaymentMethod — почему именно Strategy (!)](#q15-strategy-для-paymentmethod-почему-именно-strategy)
- [Q16. Factory для SpotAllocation](#q16-factory-для-spotallocation)
- [Q17. Observer для DisplayBoard (!)](#q17-observer-для-displayboard)
- [Q18. State для Ticket — зачем (!)](#q18-state-для-ticket-зачем)

**SOLID применение**
- [Q19. SOLID на этом дизайне по пунктам (!)](#q19-solid-на-этом-дизайне-по-пунктам)
- [Q20. Composition over Inheritance — где сработало](#q20-composition-over-inheritance-где-сработало)

**Thread safety**
- [Q21. Гонка за один spot — как защищаемся (!)](#q21-гонка-за-один-spot-как-защищаемся)
- [Q22. Гранулярность блокировки: lot / floor / spot (!)](#q22-гранулярность-блокировки-lot-floor-spot)
- [Q23. Optimistic locking и CAS для бронирования](#q23-optimistic-locking-и-cas-для-бронирования)

**Edge cases и extensions**
- [Q24. Граничные случаи: потерянный билет, заполненная парковка, ранний выезд (!)](#q24-граничные-случаи-потерянный-билет-заполненная-парковка-ранний-выезд)
- [Q25. Persistent state и restart](#q25-persistent-state-и-restart)
- [Q26. Расширения: EV charging, reservations, dynamic pricing](#q26-расширения-ev-charging-reservations-dynamic-pricing)
- [Q27. REST API наружу](#q27-rest-api-наружу)
- [Q28. Anti-patterns: чего избегать (!)](#q28-anti-patterns-чего-избегать)

---

## Q1. Какие у системы functional и non-functional требования (!)

```text
У одной парковки 2 этажа, 2 въезда и 2 выезда. Нужно назначать места автомобилям и мотоциклам, рассчитывать плату на выезде и показывать остаток. Билет выдаётся за p95 < 200 мс, а два въезда не могут подтвердить одно место. Как разложить эти требования по категориям?
```

Functional-требования отвечают на вопрос «что система делает», non-functional — «насколько хорошо». Это разные категории, и интервьюер хочет видеть, что вы их не смешиваете: типы транспорта и тарификация — это поведение, а thread safety и latency — качества.

**Functional** (поведение):
- парковка для разных типов транспорта: `Motorcycle`, `Car`, `Truck` (van/SUV считаем `Car`);
- multi-floor, multi-entrance, multi-exit;
- въезд: выдать билет с временем заезда и назначенным spot;
- выезд: посчитать тариф по времени, принять оплату, освободить spot;
- discount: monthly subscribers (флаг на `Ticket`);
- handicapped/electric spots на отдельных этажах;
- display board у въезда: «свободно: 12 motorcycle, 80 compact, 25 large».

**Non-functional** (качества — каждое прямо диктует решение в коде):
- **thread safety**: два потока (две камеры на двух въездах) не должны выдать один spot — отсюда `floorLock`/CAS;
- **availability**: 99.95% можно задать как целевой SLO. Если общая БД недоступна, входы без отдельного протокола резервирования закрыты для новых назначений. Табло может показывать последний снимок с пометкой о его возрасте;
- **latency**: p95 выдачи билета < 200 мс – иначе очередь на въезде; значит синхронный поход в банк на входе исключён;
- **audit log**: все события (вход/выход/оплата) персистятся для финансов и разбора спорных ситуаций;
- **observability**: метрики занятости в реал-тайме.

**Рекомендация:** проговорить этот список вслух и зафиксировать scope в первые минуты — половина успеха интервью именно здесь, потому что дальше весь дизайн опирается на эти ограничения.

## Q2. Кто actors и какие use cases (!)

```text
Водитель просит билет, дежурный разбирает утерю, администратор меняет тариф. Датчик передаёт событие о проезде, а внутри приложения задача обновляет статистику. Въезд без оплаты, расчёт и оплата на выезде. Кто здесь взаимодействует с системой и какие сценарии принадлежат этим ролям?
```

Actors — это внешние роли, которые взаимодействуют с системой; для каждой выписываем её use cases. Это нужно, чтобы не забыть неочевидные сценарии (потерянный билет, настройка тарифов) и сразу увидеть, какие сущности понадобятся.

**Actors**:

| Actor | Use cases |
|-------|-----------|
| `Driver` | взять билет на въезде, оплатить и выехать, проверить тариф |
| `ParkingAttendant` | помочь с потерянным билетом, провести ручной платёж, освободить занятый spot |
| `Admin` | настроить тарифы, добавить/закрыть этаж, посмотреть отчёты по выручке |
| Датчик проезда | сообщить о проезде автомобиля через барьер |

Фоновая задача пересчёта занятости и внутренних алертов входит в реализацию приложения. Во внешней схеме актором остаётся независимый источник событий, например датчик.

**Главный happy path**:
1. машина подъезжает к `EntrancePanel`;
2. система проверяет наличие свободного spot подходящего типа;
3. выдаёт `Ticket` (с `entryTime`, `spotId`);
4. при выезде на `ExitPanel` сканируется ticket;
5. рассчитывается сумма по `ParkingRate` и создаётся попытка `Payment`;
6. после подтверждения оплаты разрешается выезд. Место возвращается в выдачу после подтверждения, что автомобиль его покинул (Q12).

## Q3. Что сразу отрезаем как out of scope

```text
На 45 минут дана одна парковка. Камера уже возвращает номер, шлюз предоставляет тестовый контракт оплаты, мобильного приложения в задании нет. Нужно разобрать выдачу места, билет и выезд. Где провести границу проектируемой системы?
```

Явное обрезание scope — это не слабость, а сигнал зрелости: вы показываете, что умеете расставлять приоритеты под ограничение времени. В интервью на 45 минут нет смысла проектировать всё, поэтому проговариваем границы и заменяем внешние интеграции на интерфейсы-заглушки:

- shuttle bus между терминалами — нет;
- license plate recognition (CV) — считаем чёрным ящиком, который вернёт строку;
- интеграция с банком – `PaymentGateway` скрывает протокол провайдера. Для рабочего выезда нужны контракт повтора, ключ попытки и способ сверить неизвестный исход (Q12, Q25);
- мобильное приложение клиента — отдельная задача;
- multi-tenant (сеть парковок) — на этом интервью одна сущность `ParkingLot`.

Приём с интерфейсом вместо реализации (`PaymentGateway`, распознавание номеров) позволяет не утонуть в деталях внешних систем, но оставить точки расширения.

## Q4. Иерархия Vehicle (!)

```text
В Java 21 у Motorcycle, Car и Truck есть номер и категория. Все три сейчас выполняют одни и те же операции. В будущем у электромобиля может появиться собственный контракт зарядки. Как смоделировать эти типы сейчас и когда изменить модель?
```

Ниже показан вариант с абстрактным `Vehicle`, общими полями `licenseNumber` и `type` и конкретными типами. Это учебный пример наследования. При текущих требованиях достаточно одного `Vehicle` с `VehicleType`. Подкласс нужен, когда у типа появляется самостоятельный контракт поведения или данных.

```java
public enum VehicleType { MOTORCYCLE, CAR, TRUCK }

public abstract class Vehicle {
    private final String licenseNumber;
    private final VehicleType type;

    protected Vehicle(String licenseNumber, VehicleType type) {
        this.licenseNumber = licenseNumber;
        this.type = type;
    }

    public VehicleType getType() { return type; }
    public String getLicenseNumber() { return licenseNumber; }
}

public final class Motorcycle extends Vehicle {
    public Motorcycle(String license) { super(license, VehicleType.MOTORCYCLE); }
}

public final class Car extends Vehicle {
    public Car(String license) { super(license, VehicleType.CAR); }
}

public final class Truck extends Vehicle {
    public Truck(String license) { super(license, VehicleType.TRUCK); }
}
```

**Спорный момент:** нужны ли вообще отдельные подклассы или хватит одного `Vehicle` + поля `VehicleType`? Правило простое: если все три типа ведут себя одинаково (как сейчас — у них только данные) — берите один класс с `enum`, без иерархии. Подклассы оправданы лишь там, где у типа появляется специфичное поведение или поля — например, у `ElectricCar` есть `chargingPort`. Хороший ответ на интервью — назвать этот компромисс вслух, а не молча выбрать одну из веток.

## Q5. Иерархия ParkingSpot (!)

```text
Обычные места трёх размеров. Motorcycle допускается на все три, Car на COMPACT и LARGE, Truck только на LARGE. Позже появится место с проверкой отдельного права допуска. Где разместить проверку, если клиент выдачи работает одинаково со всеми местами?
```

`ParkingSpot` – `abstract`-класс, и в отличие от `Vehicle` здесь подклассы могут быть оправданы: каждый тип места отличается **совместимостью** с типами транспорта, и эта разница – реальное поведение, которое и выносим в `canFitVehicle`. Базовый класс держит общее состояние (занятость, ссылку на машину) и потокобезопасные методы `assignVehicle`/`removeVehicle`.

```java
public enum SpotSize { MOTORCYCLE, COMPACT, LARGE, HANDICAPPED, ELECTRIC }

public abstract class ParkingSpot {
    protected final String id;
    protected final SpotSize size;
    private volatile Vehicle parkedVehicle;

    protected ParkingSpot(String id, SpotSize size) {
        this.id = id;
        this.size = size;
    }

    /** Может ли spot принять конкретный vehicle. Переопределяется в подклассах. */
    public abstract boolean canFitVehicle(Vehicle vehicle);

    public synchronized boolean assignVehicle(Vehicle v) {
        if (v == null || parkedVehicle != null || !canFitVehicle(v)) return false;
        this.parkedVehicle = v;
        return true;
    }

    public synchronized boolean removeVehicle(Vehicle expected) {
        if (expected == null || parkedVehicle != expected) return false;
        parkedVehicle = null;
        return true;
    }

    public boolean isAvailable() { return parkedVehicle == null; }
    public String getId() { return id; }
    public SpotSize getSize() { return size; }
}

public class MotorcycleSpot extends ParkingSpot {
    public MotorcycleSpot(String id) { super(id, SpotSize.MOTORCYCLE); }
    @Override public boolean canFitVehicle(Vehicle v) {
        return v.getType() == VehicleType.MOTORCYCLE;
    }
}

public class CompactSpot extends ParkingSpot {
    public CompactSpot(String id) { super(id, SpotSize.COMPACT); }
    @Override public boolean canFitVehicle(Vehicle v) {
        return v.getType() == VehicleType.MOTORCYCLE || v.getType() == VehicleType.CAR;
    }
}

public class LargeSpot extends ParkingSpot {
    public LargeSpot(String id) { super(id, SpotSize.LARGE); }
    @Override public boolean canFitVehicle(Vehicle v) {
        return true; // вмещает всё
    }
}
```

**Правило совместимости:** Для трёх обычных размеров `Motorcycle` допускается на все три, `Truck` только в `LARGE`, `Car` в `COMPACT` или `LARGE`. Для льготных и зарядных мест действуют отдельные правила. Главная мысль: это полиморфизм в чистом виде. Решение «подходит ли место машине» принимает сам spot через `canFitVehicle`, а не внешний `if/switch` по типам. Кандидатов для подбора всё равно надо включить в конфигурацию или правила поиска. Для локального примера `removeVehicle` проверяет ссылку на назначенный объект. При повторном въезде того же автомобиля надёжнее сравнивать уникальный ID назначения, как в Q21.

## Q6. ParkingFloor — что хранит и за что отвечает (!)

```text
Java 21, один процесс. У этажа F1 есть места C1 и L1 и собственное табло. Два входа могут одновременно запросить C1. Парковка задаёт порядок обхода этажей, незанятый этаж должен работать независимо от соседнего. Какие данные и операции принадлежат F1?
```

`ParkingFloor` владеет состоянием одного этажа: списком `ParkingSpot` (сгруппированным по размеру), локальным `DisplayBoard` и методом подбора свободного места. Зачем выделять этот слой вообще? Чтобы `ParkingLot` не стал god-классом: этаж сам отвечает за свои места и за атомарность их выдачи, а `ParkingLot` только обходит этажи.

```java
public class ParkingFloor {
    private final String floorId;
    private final Map<SpotSize, List<ParkingSpot>> spotsBySize;
    private final DisplayBoard displayBoard;
    private final ReentrantLock floorLock = new ReentrantLock();

    public ParkingFloor(String floorId, List<ParkingSpot> spots) {
        this.floorId = floorId;
        this.spotsBySize = spots.stream()
            .collect(Collectors.groupingBy(ParkingSpot::getSize));
        this.displayBoard = new DisplayBoard(this);
    }

    /** Найти и зарезервировать spot за один атомарный шаг. */
    public Optional<ParkingSpot> assignVehicleToSpot(Vehicle vehicle) {
        floorLock.lock();
        try {
            for (ParkingSpot spot : candidateSpots(vehicle.getType())) {
                if (spot.assignVehicle(vehicle)) {
                    return Optional.of(spot);
                }
            }
            return Optional.empty();
        } finally {
            floorLock.unlock();
        }
    }

    private List<ParkingSpot> candidateSpots(VehicleType type) {
        return switch (type) {
            case MOTORCYCLE -> mergeAll(SpotSize.MOTORCYCLE, SpotSize.COMPACT, SpotSize.LARGE);
            case CAR -> mergeAll(SpotSize.COMPACT, SpotSize.LARGE);
            case TRUCK -> spotsBySize.getOrDefault(SpotSize.LARGE, List.of());
        };
    }

    private List<ParkingSpot> mergeAll(SpotSize... sizes) {
        return Arrays.stream(sizes)
            .flatMap(s -> spotsBySize.getOrDefault(s, List.of()).stream())
            .toList();
    }

    public int freeCount(SpotSize size) {
        return (int) spotsBySize.getOrDefault(size, List.of()).stream()
            .filter(ParkingSpot::isAvailable).count();
    }
}
```

Листинг показывает подбор в одном процессе. Табло обновляется отдельно по подтверждённым изменениям (Q17). Если учёт выдачи долговечный, обновление табло начинается после фиксации билета и назначения. Медленные вызовы подписчиков держите вне `floorLock`.

`floorLock` сериализует выбор кандидата на этом этаже, если все операции, влияющие на порядок кандидатов, следуют тому же протоколу. Атомарный `spot.assignVehicle` уже защищает одно место. Замок этажа нужен для составного правила, например порядка назначения вместе со счётчиком. В другом процессе этот замок недоступен (Q22, Q23).

## Q7. ParkingLot — почему Singleton оправдан (!)

```text
Одна физическая парковка, одна JVM, один загрузчик класса ParkingLot, одна конфигурация при запуске. Две панели обращаются к локальной модели с местами. Позже возможен второй экземпляр приложения. Что в этой постановке гарантирует единственный экземпляр и где кончается эта гарантия?
```

`ParkingLot` – корневая сущность системы. Singleton здесь оправдан конкретным инвариантом: в учебном однопроцессном варианте панели используют одну локальную модель парковки. Это правильная мотивация – против неправильной «удобно достать откуда угодно» (так Singleton превращается в глобальную переменную). В коде ниже – потокобезопасная ленивая инициализация через double-checked locking (`volatile` + двойная проверка под `synchronized`).

```java
public class ParkingLot {
    private static volatile ParkingLot instance;

    private final String name;
    private final List<ParkingFloor> floors;
    private final List<EntrancePanel> entrances;
    private final List<ExitPanel> exits;
    private final ParkingRate rate;
    private final EntryService entryService;

    private ParkingLot(String name, List<ParkingFloor> floors,
                       List<EntrancePanel> entrances, List<ExitPanel> exits,
                       ParkingRate rate, EntryService entryService) {
        this.name = name;
        this.floors = floors;
        this.entrances = entrances;
        this.exits = exits;
        this.rate = rate;
        this.entryService = entryService;
    }

    public static ParkingLot init(Config cfg) {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = ParkingLotBuilder.from(cfg).build();
                }
            }
        }
        return instance;
    }

    public static ParkingLot getInstance() {
        if (instance == null) throw new IllegalStateException("ParkingLot not initialised");
        return instance;
    }

    public Optional<Ticket> parkVehicle(String entryKey, Vehicle vehicle) {
        return entryService.issueTicket(entryKey, vehicle);
    }
}
```

**Минусы Singleton и как их закрыть:**
- **трудно тестировать** (глобальное состояние течёт между тестами) — прячем доступ за интерфейсом `ParkingFacility` и в тестах подкладываем mock;
- **скрытая глобальная зависимость** — для интервью оправдываем тем, что это и есть единственная физическая парковка, но честно признаём цену;
- **трение с DI** – в Spring чище взять `@Component` со `singleton scope`: контейнер хранит один экземпляр на определение бина в одном контейнере. [Spring Framework, Singleton Scope](https://docs.spring.io/spring-framework/reference/core/beans/factory-scopes.html#beans-factory-scopes-singleton)

Double-checked locking с `volatile` публикует инициализированный объект в пределах одного загруженного класса Java. Он не координирует несколько JVM и не защищает каждое последующее изменение состояния. `EntryService` отвечает за атомарность выдачи в долговечном варианте Q11. [JLS 21 §17.4.5](https://docs.oracle.com/javase/specs/jls/se21/html/jls-17.html#jls-17.4.5)

## Q8. Ticket и Payment — почему две разные сущности (!)

```text
Билет T17 появляется в 10:00 с местом C1. На выезде в 12:00 первая оплата картой отклонена, вторая наличными принята. Обе попытки нужны для аудита, правила поездки и способы оплаты меняются независимо. Как распределить данные и поведение?
```

Потому что у них разные жизненные циклы и разные причины меняться – а это прямое показание разделить их (SRP). `Ticket` рождается при въезде, живёт до выезда, может быть утерян или просрочен. `Payment` создаётся только в момент оплаты, имеет собственный статус (`PENDING` до известного результата, затем `COMPLETED` или `FAILED`. Возврат возможен после `COMPLETED`) и собственное поведение для каждого способа оплаты.

```java
public enum TicketStatus { ACTIVE, PAID, LOST, EXPIRED }

public class Ticket {
    private final String ticketId;
    private final String vehicleLicense;
    private final String spotId;
    private final Instant entryTime;
    private volatile TicketStatus status;

    public Ticket(String vehicleLicense, String spotId, Instant entryTime) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicleLicense = vehicleLicense;
        this.spotId = spotId;
        this.entryTime = entryTime;
        this.status = TicketStatus.ACTIVE;
    }

    public Duration duration(Instant now) { return Duration.between(entryTime, now); }
    public synchronized void markPaid() {
        if (status == TicketStatus.PAID) return;
        if (status != TicketStatus.ACTIVE && status != TicketStatus.LOST) {
            throw new IllegalStateException("Ticket cannot be paid");
        }
        status = TicketStatus.PAID;
    }

    public synchronized void markLost() {
        if (status == TicketStatus.LOST) return;
        if (status != TicketStatus.ACTIVE) throw new IllegalStateException("Ticket is not active");
        status = TicketStatus.LOST;
    }
    // getters...
}

public enum PaymentStatus { PENDING, COMPLETED, FAILED, REFUNDED }

public abstract class Payment {
    protected final BigDecimal amount;
    protected final Instant createdAt;
    protected PaymentStatus status;
    protected String externalRef;

    protected Payment(BigDecimal amount) {
        this.amount = amount;
        this.createdAt = Instant.now();
        this.status = PaymentStatus.PENDING;
    }

    public abstract boolean initiateTransaction();
}

public class CreditCardPayment extends Payment {
    private final String paymentToken;
    private final PaymentGateway gateway;

    public CreditCardPayment(BigDecimal amount, String paymentToken, PaymentGateway gateway) {
        super(amount);
        this.paymentToken = paymentToken;
        this.gateway = gateway;
    }

    @Override
    public boolean initiateTransaction() {
        GatewayResult r = gateway.charge(paymentToken, amount);
        this.externalRef = r.referenceId();
        this.status = r.success() ? PaymentStatus.COMPLETED : PaymentStatus.FAILED;
        return r.success();
    }
}

public class CashPayment extends Payment {
    public CashPayment(BigDecimal amount) { super(amount); }
    @Override public boolean initiateTransaction() {
        this.status = PaymentStatus.COMPLETED;
        return true;
    }
}
```

Листинг показывает границы сущностей. Сокращённый адаптер карты не передаёт ключ, а адаптер наличных предполагает уже подтверждённый приём денег. Протокол выезда с сохранением попытки, дедупликацией и сверкой неизвестного исхода разобран в Q12, Q15 и Q25. Один билет связан с несколькими попытками, а переход `markPaid` вызывается после подтверждённого результата, включая подтверждённую оплату штрафа.

**Подводный камень:** если запихнуть оплату внутрь `Ticket`, нарушим SRP — у билета появится вторая причина меняться: добавили новый способ оплаты (UPI, Apple Pay) — и трогаем класс билета, хотя сам билет не изменился. Разделение оставляет `Ticket` стабильным, а варьируется только иерархия `Payment`.

## Q9. ParkingRate — табличное ценообразование (!)

```text
Тариф задаёт 0 при стоянке меньше 15 минут. Начиная с 15 минут оплачивается всё время с округлением вверх до целого часа. Первый час стоит 4.00, второй и третий по 3.50, следующие по 2.50. Как хранить правила и что начислить за 59 мин 59 с и за 60 мин 1 с?
```

Тариф моделируем как **данные** (список тиров), а не как код (цепочку `if`). Тарифы редко плоские — обычно «первый час дорого, дальше дешевле», и каждое изменение цен не должно требовать правки и пересборки кода. Поэтому `ParkingRate` хранит список `Tier` (до какого часа действует и сколько стоит), а `calculate` просто проходит по тирам и суммирует стоимость по часам. Меняется цена — меняется конфиг, а не алгоритм.

```java
public class ParkingRate {
    /** Tier: до какого часа действует и сколько стоит за час. */
    public record Tier(long upToBilledHours, BigDecimal hourlyRate) {}

    private final List<Tier> tiers;
    private final BigDecimal lostTicketPenalty;
    private final Duration freeGracePeriod; // 15 минут

    public ParkingRate(List<Tier> tiers, BigDecimal lostTicketPenalty, Duration grace) {
        this.tiers = List.copyOf(tiers);
        this.lostTicketPenalty = lostTicketPenalty;
        this.freeGracePeriod = grace;
    }

    public BigDecimal calculate(Duration parked) {
        if (parked.isNegative()) throw new IllegalArgumentException("Negative duration");
        if (parked.compareTo(freeGracePeriod) < 0) return BigDecimal.ZERO.setScale(2);

        BigDecimal total = BigDecimal.ZERO;
        long seconds = parked.getSeconds();
        long hours = seconds / 3600;
        if (seconds % 3600 != 0 || parked.getNano() != 0) hours++;

        long hourCursor = 0;
        for (Tier tier : tiers) {
            long hoursInTier = Math.min(tier.upToBilledHours(), hours) - hourCursor;
            if (hoursInTier <= 0) break;
            total = total.add(tier.hourlyRate().multiply(BigDecimal.valueOf(hoursInTier)));
            hourCursor += hoursInTier;
            if (hourCursor >= hours) break;
        }
        if (hourCursor < hours) throw new IllegalArgumentException("Incomplete tariff");
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal lostTicket() { return lostTicketPenalty; }
}
```

Типовая конфигурация:

| Tier | до часа | $/час |
|------|---------|-------|
| 1 | 1 | 4.00 |
| 2 | 3 | 3.50 |
| 3 | без ограничения | 2.50 |

Границы тиров строго возрастают. Для открытого последнего тира конфиг использует `Long.MAX_VALUE`. Стоянка в 14:59 бесплатна, в 15:00 стоит 4.00. За 59:59 берут 4.00, за 60:01 берут 7.50. Если отсечь секунды через `Duration.toMinutes()`, для 60:01 получится 60 минут и будет потерян оплачиваемый час. [Java 21, Duration](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/Duration.html)

**Расширяемость (OCP):** сезонная скидка или промокод — это `Decorator` поверх `ParkingRate`, который домножает результат, а не правка существующего класса. Подробнее про этот приём — Q20.

## Q10. Class diagram целиком (!)

```text
Парковка P1 содержит этаж F1, у F1 есть места. Этаж должен тестироваться без создания парковки. Билет T17 имеет две попытки оплаты, историю которых хранят для аудита отдельно. Какие связи и кратности показать на диаграмме?
```

```mermaid
classDiagram
    class ParkingLot
    class ParkingFloor
    class ParkingSpot
    class Ticket
    class Payment
```

Ниже сводная объектная модель основного сценария. Она показывает владение и контракты операций. Атомарную реализацию выдачи и освобождения смотрите в Q21 и Q23. Обратите внимание на типы связей: `*--` (композиция) означает «целое владеет частью, и часть не живёт без целого» (этаж без парковки не существует), `<|--` – наследование, `-->` – слабую ассоциацию (попытка платежа связана с билетом по его ID и хранится отдельно).

```mermaid
classDiagram
    class ParkingLot {
        -List~ParkingFloor~ floors
        -List~EntrancePanel~ entrances
        -List~ExitPanel~ exits
        -ParkingRate rate
        +parkVehicle(entryKey, Vehicle) Optional~Ticket~
        +authorizeExit(Ticket) ExitAuthorization
    }

    class ParkingFloor {
        -String floorId
        -List~ParkingSpot~ spots
        -DisplayBoard board
        +assignVehicleToSpot(Vehicle) Optional~Assignment~
        +freeSpot(spotId, expectedAssignmentId) boolean
    }

    class ParkingSpot {
        <<abstract>>
        -String id
        -SpotSize size
        -Assignment currentAssignment
        +canFitVehicle(Vehicle) boolean
        +tryAssign(Assignment) boolean
        +release(expectedAssignmentId) boolean
    }

    class MotorcycleSpot
    class CompactSpot
    class LargeSpot
    class HandicappedSpot

    class Assignment {
        -UUID id
        -String spotId
        -Vehicle vehicle
    }

    class Vehicle {
        -String licenseNumber
        -VehicleType type
    }

    class Ticket {
        -String ticketId
        -String spotId
        -UUID assignmentId
        -Instant entryTime
        -TicketStatus status
        +markPaid()
    }

    class Payment {
        -String attemptId
        -String ticketId
        -BigDecimal amount
        -PaymentMethod method
        -PaymentStatus status
        -String externalRef
    }

    class PaymentStrategy {
        <<interface>>
        +charge(PaymentAttempt) PaymentResult
    }
    class CashPaymentStrategy
    class CardPaymentStrategy

    class ParkingRate {
        -List~Tier~ tiers
        +calculate(Duration) BigDecimal
    }

    class EntrancePanel {
        +printTicket(Vehicle) Ticket
    }
    class ExitPanel {
        +scanTicket(String) Ticket
        +processPayment(Ticket, PaymentMethod)
    }
    class DisplayBoard {
        +showFreeSpots()
    }

    ParkingLot "1" *-- "1..*" ParkingFloor
    ParkingLot "1" *-- "1..*" EntrancePanel
    ParkingLot "1" *-- "1..*" ExitPanel
    ParkingLot "1" *-- "1" ParkingRate
    ParkingFloor "1" *-- "1..*" ParkingSpot
    ParkingFloor "1" *-- "1" DisplayBoard
    ParkingSpot <|-- MotorcycleSpot
    ParkingSpot <|-- CompactSpot
    ParkingSpot <|-- LargeSpot
    ParkingSpot <|-- HandicappedSpot
    PaymentStrategy <|.. CashPaymentStrategy
    PaymentStrategy <|.. CardPaymentStrategy
    PaymentStrategy ..> PaymentAttempt
    Payment "0..*" --> "1" Ticket : ticketId
    ParkingSpot "1" --> "0..1" Assignment : текущее назначение
    Assignment --> "1" Vehicle
```

При каждой выдаче создаётся новый ID назначения, который сохраняется в билете. Освобождение проверяет текущий ID под тем же замком либо условной записью. После новой выдачи C1 с A18 команда для A17 вернёт `false` и оставит A18, даже если вернулся тот же автомобиль.

Для одинакового поведения категорий достаточно одного `Vehicle` с полем `VehicleType` (Q4). `Payment` хранит попытку для аудита. Сервис выезда выбирает `PaymentStrategy` и передаёт ей сохранённые параметры в виде `PaymentAttempt` (Q15). Панели вызывают сервисы въезда и выезда через переданные им интерфейсы (Q11, Q12).

**Направленность связей** — главное, что стоит проговорить: `ParkingLot` знает про `ParkingFloor`, но не наоборот (зависимости идут сверху вниз). Однонаправленность убирает циклы и позволяет тестировать `ParkingFloor` изолированно, без поднятия всей парковки.

## Q11. Sequence: въезд автомобиля

```text
Две панели одновременно запрашивают въезд. C1 осталось единственным совместимым местом. Запрос панели A повторяется с тем же entryKey после потери ответа. PostgreSQL хранит занятость и билеты. Что должно произойти до печати и как обработать повтор?
```

```mermaid
sequenceDiagram
    participant A as Панель A
    participant B as Панель B
    participant Entry as Сервис въезда
    A->>Entry: въезд entry-A
    B->>Entry: въезд entry-B
    A->>Entry: повтор entry-A после потери ответа
```

В локальной модели из Q6 этаж выполняет поиск и назначение под одной блокировкой. При двух процессах PostgreSQL становится источником истины. Атомарное занятие свободного места и сохранение билета вместе с результатом по `entryKey` происходят в одной транзакции. Уникальность ключа проверяйте в пределах парковки. Для повтора с другими параметрами возвращайте конфликт ключа.

Ниже основные ветки долговечной выдачи. При отсутствии места транзакция освобождает регистрацию ключа, чтобы следующая попытка могла снова проверить вместимость.

```mermaid
sequenceDiagram
    actor Driver
    participant Panel as EntrancePanel
    participant Entry as EntryService
    participant Store as PostgreSQL
    participant Board as DisplayBoard
    Driver->>Panel: нажать кнопку
    Panel->>Entry: park(entryKey, vehicle)
    Entry->>Store: начать транзакцию, зарегистрировать ключ
    alt повтор завершённой выдачи с теми же параметрами
        Store-->>Entry: сохранённый билет
        Entry-->>Panel: тот же билет
    else ключ новый и место удалось занять
        Entry->>Store: назначение, билет, результат ключа и событие
        Store-->>Entry: commit
        Entry-->>Panel: выдать билет
        Store-->>Board: подтверждённое изменение через outbox
    else подходящих свободных мест нет
        Entry->>Store: rollback незавершённой выдачи
        Entry-->>Panel: мест нет
    end
```
Если ошибка вызвала rollback, ни билет, ни назначение не должны остаться. Повтор с тем же ключом может попытаться занять место. Если commit прошёл, а ответ потерялся, возвращается прежний билет с C1, без нового назначения. Ключи A и B у двух независимых запросов различаются. Если commit A прошёл первым, запрос B получит отказ из-за отсутствия места.

Панель печатает билет после подтверждённой выдачи. Табло потребляет события после commit и может отставать. Сбой печати или табло не делает C1 свободным. Для запоздалых и повторных событий см. Q17.

## Q12. Sequence: выезд и оплата

```text
Билет T17 активен. Шлюз мог списать 8.00, но ответ потерялся. Повтор с тем же ключом и параметрами поддерживается в пределах окна дедупликации шлюза. На соседних полосах могут одновременно действовать два разрешения. Датчик даёт импульс, а контроллер полосы ведёт циклы открытия. Место выдают снова только после подтверждения выезда. Как продолжить в ветках успеха, отказа и неизвестного исхода?
```

```mermaid
sequenceDiagram
    participant Exit as Сервис выезда
    participant Gateway as Шлюз
    participant Sensor as Датчик
    Exit->>Gateway: списание 8.00 за T17
    Note over Exit,Gateway: Ответ потерян, списание могло пройти
    Note over Sensor: Передаёт импульс контроллеру полосы
```

Выезд состоит из денежного расчёта, разрешения на выезд и подтверждения физического освобождения. Сумму и ID попытки фиксируют до первого вызова шлюза. Под блокировкой записи билета сервис создаёт или находит одну незавершённую попытку для этого выезда. Иначе две панели могут сохранить разные ключи и списать дважды. Платёжная стратегия получает эту попытку, а барьером управляет сервис выезда.

```mermaid
sequenceDiagram
    actor Driver
    participant Panel as ExitPanel
    participant Exit as ExitService
    participant Store as PostgreSQL
    participant GW as PaymentGateway
    participant Lane as Контроллер полосы и датчик

    Driver->>Panel: scan T17
    Panel->>Exit: начать или продолжить оплату
    Exit->>Store: сохранить P17, сумму, ключ и параметры
    Exit->>GW: списать 8.00 с ключом P17
    alt подтверждённый успех
        Exit->>Store: COMPLETED, билет PAID и разрешение выезда
        Store-->>Exit: commit
        Exit-->>Panel: разрешение E17 для полосы L1
        Panel->>Lane: открыть цикл E17
        Lane->>Exit: контроллер подтвердил проезд для E17 на L1
        Exit->>Store: сверить E17 с A17, закрыть посещение и освободить A17
    else подтверждённый отказ
        Exit->>Store: P17 FAILED
        Exit-->>Panel: можно выбрать другой способ
    else ответ потерян
        Exit-->>Panel: результат пока неизвестен
        Exit->>GW: сверка или допустимый повтор с ключом P17
    end
```
При неизвестном исходе попытка остаётся незавершённой, место остаётся занятым, новую попытку с другим ключом пока не открывают. Сверьте статус у провайдера или повторите прежний вызов с теми же параметрами и ключом в рамках контракта шлюза. Если окно дедупликации истекло и исход неизвестен, передайте попытку на сверку. После подтверждённого отказа можно начать новую попытку. Повтор подтверждения успеха для P17 возвращает уже сохранённое разрешение. [Stripe API, идемпотентные запросы](https://docs.stripe.com/api/idempotent_requests)

При открытии контроллер полосы связывает цикл с устойчивым ID разрешения E17. Сервис хранит соответствие E17 → (L1, T17, A17), где A17 обозначает конкретное назначение C1. При обработке сигнала контроллер передаёт ID того цикла, в котором зафиксировал проезд. Если оборудование отдаёт только запоздалый импульс и связь с циклом установить нельзя, назначение сохраняют до сверки. По одному номеру полосы определять цикл опасно.

В одной транзакции сервис сверяет полосу и ожидаемое назначение, закрывает посещение, освобождает A17 и сохраняет результат E17. Повтор E17 возвращает этот результат. Даже если C1 уже назначено другому водителю, обработка E17 его не освободит. Во время проезда на соседней полосе контроллер передаст другой ID. В модели без датчика совместить оплату и освобождение можно лишь при отдельно подтверждённом факте, что автомобиль уже покинул место.

## Q13. State diagram билета

```text
Для T17 водитель сначала сообщил об утере, затем оплатил положенный штраф. После оплаты пришли дубликат подтверждения и повторное сообщение об утере. Просроченные билеты отправляются дежурному. Как описать допустимые переходы и повторы?
```

```mermaid
flowchart LR
    A["Сообщение об утере"] --> B["Подтверждение оплаты штрафа"]
    B --> C["Дубликат подтверждения"]
    C --> D["Повторное сообщение об утере"]
```

Билет проходит конечный набор состояний, и диаграмма фиксирует, какие переходы вообще разрешены. Это не украшение: каждый переход — это бизнес-правило, которое потом превращается в код (см. State-паттерн в Q18).

```mermaid
stateDiagram-v2
    [*] --> ACTIVE: создан на въезде
    ACTIVE --> PAID: оплата успешна
    ACTIVE --> LOST: водитель заявил утерю
    ACTIVE --> EXPIRED: > 30 дней без выезда
    LOST --> PAID: оплачен штраф за утерю
    PAID --> [*]
    EXPIRED --> [*]
```

Статусы описывают билет самообслуживания. `PAID` и `EXPIRED` терминальны для этого автомата. Просроченный билет разбирает дежурный отдельной операцией, поэтому истечение срока не освобождает место. `LOST` переходит в `PAID` после подтверждённого штрафа. Методы `markPaid` и `markLost` проверяют исходный статус. Повтор того же подтверждения сохраняет `PAID`, позднее сообщение об утере перехода не создаёт. Состояние платежа и учёт физического проезда ведутся отдельно (Q12).

## Q14. Какие паттерны GoF задействованы (!)

```text
У парковки независимо меняются способ оплаты, правило подбора места и набор потребителей событий занятости. У билета операции зависят от статуса. Какие паттерны помогут в этих точках и с каким поведением связан каждый?
```

Паттерны здесь не самоцель — каждый закрывает конкретную точку вариативности в дизайне. Ниже карта «паттерн → где → зачем»; на интервью важно не вывалить весь список, а связать паттерн с проблемой, которую он решает.

| Паттерн | Где | Зачем |
|---------|-----|-------|
| Singleton | `ParkingLot` | общий объект модели согласно границам Q7 |
| Strategy | `Payment` (Cash/Card/UPI), `SpotAllocationStrategy` | менять способ оплаты или поиска spot без модификации клиента |
| Простая фабрика | `SpotFactory`, `VehicleFactory` | выбирать конкретный тип по входному `enum` |
| Builder / Abstract Factory | `ParkingLotBuilder` или фабрики семейства панелей и оборудования | Builder собирает корневой объект по конфигу. Abstract Factory нужна при смене согласованного семейства компонентов |
| Observer | `DisplayBoard` ← `ParkingFloor` | реактивно показывать число свободных мест |
| State | `Ticket` (ACTIVE/PAID/LOST/EXPIRED) | разное поведение в разных состояниях |
| Decorator | `DiscountedRate` поверх `ParkingRate` | сезонные скидки без модификации тарифа |
| Command | `ParkVehicleCommand`, `ExitCommand` | очередь действий, сохранять параметры операции и явно моделировать повтор |
| Chain of Responsibility | `EntryValidationChain` (банлист → допуск → доступность) | пошаговая валидация |

**Эмпирическое правило:** не тащите все девять. Назвать 4–5 паттернов, но каждый — с конкретным примером применения на этом дизайне, ценится выше, чем перечислить всё списком без обоснования. Лишние паттерны — это уже over-engineering (см. антипаттерны в Q28).

## Q15. Strategy для PaymentMethod — почему именно Strategy (!)

```text
На выезде водитель выбирает CASH или CARD для суммы 8.00. Меняются шлюз и порядок подтверждения наличных, а билет, статус платежа и правила выезда остаются общими. Как устроить вызов выбранного способа оплаты?
```

Strategy подходит, когда клиент выбирает один из нескольких алгоритмов с общим контрактом. Сервис выезда выбирает реализацию по `PaymentMethod`. Стратегия получает уже сохранённую попытку с суммой, способом оплаты и параметрами. Билет и правила выезда остаются у сервиса.

```java
enum PaymentOutcome { CONFIRMED, DECLINED, UNKNOWN }

record PaymentResult(PaymentOutcome outcome, String externalRef) {}

record PaymentAttempt(String id, BigDecimal amount, String paymentToken,
                      String gatewayKey) {}

interface PaymentStrategy {
    PaymentResult charge(PaymentAttempt attempt);
}

interface PaymentGateway {
    PaymentResult charge(String token, BigDecimal amount, String idempotencyKey);
}

interface CashReceipts {
    Optional<String> findConfirmed(String attemptId, BigDecimal amount);
}

record CardPaymentStrategy(PaymentGateway gateway) implements PaymentStrategy {
    @Override
    public PaymentResult charge(PaymentAttempt attempt) {
        return gateway.charge(attempt.paymentToken(), attempt.amount(), attempt.gatewayKey());
    }
}

record CashPaymentStrategy(CashReceipts receipts) implements PaymentStrategy {
    @Override
    public PaymentResult charge(PaymentAttempt attempt) {
        return receipts.findConfirmed(attempt.id(), attempt.amount())
            .map(ref -> new PaymentResult(PaymentOutcome.CONFIRMED, ref))
            .orElseGet(() -> new PaymentResult(PaymentOutcome.UNKNOWN, null));
    }
}
```

При сборке сервису передают `Map.of(CARD, cardStrategy, CASH, cashStrategy)`. Кассовый порт ищет подтверждённый приём по ID попытки и сумме. Отсутствие записи пока оставляет исход неизвестным. Если касса явно отклонила операцию, адаптер может вернуть `DECLINED` по отдельному подтверждению. Карточный адаптер транслирует таймаут в `UNKNOWN` и сохраняет параметры и ключ при повторе в пределах договора шлюза. [Stripe API, идемпотентные запросы](https://docs.stripe.com/api/idempotent_requests)

Пусть для попытки P17 на 8.00 касса сохранила квитанцию R17. Стратегия вернёт `CONFIRMED` с R17, а сервис запишет результат P17 и разрешение выезда. При потере ответа шлюза карточная ветка вернёт `UNKNOWN`. Тогда P17 остаётся доступной для сверки (Q12). `Payment` хранит сумму, состояние и внешнюю ссылку. Strategy даёт отдельную точку для смены алгоритма и подмены адаптера в тесте.

## Q16. Factory для SpotAllocation

```text
При запуске из конфигурации приходит запись C1 с типом COMPACT. Во время въезда уже существуют C1 и L1, оба свободны. Можно менять политику между ближайшим подходящим и наименьшим подходящим местом. Как разделить эти два этапа?
```

Простая фабрика централизует создание объектов: один `switch` по `enum` решает, какой подкласс `ParkingSpot` инстанцировать, и весь остальной код работает с абстрактным `ParkingSpot`. Используется при загрузке этажа из БД, где из конфига приходит размер места, а нужен конкретный объект.

```java
public class SpotFactory {
    public static ParkingSpot create(SpotConfig cfg) {
        return switch (cfg.size()) {
            case MOTORCYCLE   -> new MotorcycleSpot(cfg.id());
            case COMPACT      -> new CompactSpot(cfg.id());
            case LARGE        -> new LargeSpot(cfg.id());
            case HANDICAPPED  -> new HandicappedSpot(cfg.id());
            case ELECTRIC     -> new ElectricSpot(cfg.id(), cfg.chargingPowerKw());
        };
    }
}
```

**В чём выигрыш:** добавили `ElectricSpot` и зарегистрировали создание в фабрике. Клиентский код продолжает работать с `ParkingSpot`, если сохраняется его контракт и правила подбора учитывают новый тип. Без фабрики `new MotorcycleSpot(...)` был бы разбросан по десятку мест, и каждый новый тип требовал бы найти их все.

**Стратегия выбора места** — отдельная ось, и тут уже Strategy: фабрика решает «какой объект создать», а стратегия — «какое из свободных мест выбрать» (ближайшее к въезду, самое компактное и т.д.):

```java
public interface SpotAllocationStrategy {
    Optional<ParkingSpot> allocate(List<ParkingFloor> floors, Vehicle v);
}

/** Найти ближайший к въезду подходящий spot. */
public class NearestFirstAllocation implements SpotAllocationStrategy { /* ... */ }

/** Найти самый компактный из подходящих (плотная упаковка). */
public class SmallestFittingAllocation implements SpotAllocationStrategy { /* ... */ }
```

## Q17. Observer для DisplayBoard (!)

```text
На F1 число свободных мест COMPACT меняется с 2 на 1. Табло и метрики должны получить уведомление об этом подтверждённом переходе. Нового получателя нужно уметь зарегистрировать при сборке приложения без изменений ParkingFloor. Право выдавать место остаётся у системы назначения. Как связать этаж и получателей?
```

`ParkingFloor` сообщает об изменении через общий контракт подписчика. При сборке приложения можно добавить нового получателя, работая только с этим контрактом. Вызов отдельных методов табло и метрик прямо из этажа потребовал бы менять этаж при добавлении получателя.

Для локального примера остановите и дождитесь завершения всех изменений F1, включая въезды и освобождения. Под той же границей прочитайте начальный снимок и зарегистрируйте полностью созданных подписчиков, затем возобновите операции. Если остановить лишь въезды, выезд между чтением и подпиской оставит табло со старым остатком. Без паузы используют версию снимка и догоняют изменения от неё.

Переход этажа фиксирует событие со снимком всех остатков и монотонной версией этажа. Вызовы подписчиков выполняются после завершения перехода и вне замка этажа. В примере один диспетчер доставляет события этажа по порядку, а очередь повторов принимает задания с адресом конкретного получателя.

```java
record FloorUpdate(long version, Map<SpotSize, Integer> free) {
    FloorUpdate {
        free = Map.copyOf(free);
    }
}

interface SpotListener {
    void onUpdate(FloorUpdate update);
}

record Delivery(SpotListener listener, FloorUpdate update) {}

class FloorDispatcher {
    private final List<SpotListener> listeners = new CopyOnWriteArrayList<>();
    private final Queue<Delivery> retries = new ConcurrentLinkedQueue<>();

    void subscribe(SpotListener listener) {
        listeners.add(listener);
    }

    void publish(FloorUpdate update) {
        for (SpotListener listener : listeners) {
            deliver(new Delivery(listener, update));
        }
    }

    private void deliver(Delivery delivery) {
        try {
            delivery.listener().onUpdate(delivery.update());
        } catch (RuntimeException failure) {
            retries.add(delivery);
        }
    }

    void retryOne() {
        Delivery delivery = retries.poll();
        if (delivery != null) deliver(delivery);
    }
}

class DisplayBoard implements SpotListener {
    private volatile FloorUpdate current;

    DisplayBoard(FloorUpdate initial) {
        current = initial;
    }

    @Override public synchronized void onUpdate(FloorUpdate update) {
        if (update.version() > current.version()) current = update;
    }

    FloorUpdate snapshot() { return current; }
}
```

В примере снимок F1 v40 содержит два свободных COMPACT. Этаж подтверждает занятие и выпускает v41 с остатком один. Если табло при первом вызове бросит исключение, диспетчер поставит доставку табло в очередь повторов и вызовет метрики с v41. Отдельная задача вызывает `retryOne()` с задержкой. Если к моменту повтора табло уже приняло v42 с остатком два, повтор v41 оставит v42. Табло показывает текущее состояние. Получателю, который учитывает каждый переход, нужна обработка с дедупликацией по ID события и, если важен порядок, собственная последовательная доставка.

`CopyOnWriteArrayList` даёт обход снимка списка подписчиков. Добавление получателя копирует массив, поэтому коллекция подходит, когда подписчиков мало и их состав меняется редко. Очередь примера хранится в памяти. Для восстановления после падения используйте outbox после commit (Q11, Q25) и храните прогресс доставки. [Java 21, CopyOnWriteArrayList](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/CopyOnWriteArrayList.html)

## Q18. State для Ticket — зачем (!)

```text
У ACTIVE, LOST и PAID разные реакции на новую команду оплаты и сообщение об утере. Для LOST действует штраф. Для PAID возможен повтор уже сохранённого подтверждения P17. С ростом числа статусов проверки повторяются в нескольких операциях. Как организовать поведение и когда достаточно простых проверок?
```

State группирует правила по текущему состоянию билета. Билет делегирует проверку новой команды и применяет разрешённый переход. Сервис выезда сохраняет попытку, вызывает выбранную стратегию и фиксирует подтверждение с разрешением на выезд. Дубликат уже сохранённого подтверждения обрабатывает сервис по ID попытки до применения нового перехода.

```java
interface TicketState {
    BigDecimal quoteForNewPayment(BigDecimal normalFee, BigDecimal lostFee);
    TicketState onLostReport();
    TicketState onNewConfirmedPayment();
}

enum ExitTicketState implements TicketState {
    ACTIVE {
        @Override public BigDecimal quoteForNewPayment(BigDecimal normalFee, BigDecimal lostFee) {
            return normalFee;
        }

        @Override public TicketState onLostReport() { return LOST; }
    },
    LOST {
        @Override public BigDecimal quoteForNewPayment(BigDecimal normalFee, BigDecimal lostFee) {
            return lostFee;
        }
    },
    PAID {
        @Override public BigDecimal quoteForNewPayment(BigDecimal normalFee, BigDecimal lostFee) {
            throw new IllegalStateException("Already paid");
        }

        @Override public TicketState onNewConfirmedPayment() {
            throw new IllegalStateException("Already paid");
        }
    };

    @Override public TicketState onLostReport() { return this; }

    @Override public TicketState onNewConfirmedPayment() { return PAID; }
}
```

В листинге каждый объект состояния задаёт своё поведение, а для общих правил есть реализации по умолчанию. Если правил мало, достаточно простого `enum` и проверяемых методов перехода. Если поведение растёт, реализации `TicketState` можно вынести в отдельные классы для `ACTIVE`, `LOST` и `PAID`. Для каждого нового состояния тогда задают входящие и исходящие переходы.

Например, у T17 в `LOST` новая команда получает котировку со штрафом. Сервис создаёт или находит P17 до запроса на оплату. Подтверждение P17 переводит билет в `PAID` одной транзакцией с сохранением результата P17 и разрешения E17. Повтор подтверждения того же платежа возвращает E17. Самостоятельная новая команда для уже оплаченного билета получает отказ. Позднее сообщение об утере сохраняет `PAID`. Просроченные билеты до этого пути обрабатывает дежурный (Q13).

## Q19. SOLID на этом дизайне по пунктам (!)

```text
В системе добавляют оплату через новый шлюз, меняют тариф без изменения факта заезда и тестируют выдачу места на подставном репозитории. Где провести границы ответственности и какие контракты должны сохранять реализации?
```

Сильный ответ на интервью — не пересказ определений SOLID, а привязка каждого принципа к конкретному классу этого дизайна. Ниже именно так: что в коде является носителем каждого принципа и где он мог бы сломаться.

**S — Single Responsibility** (один класс — одна причина меняться):
- `Ticket` хранит факт заезда, не считает деньги (это `ParkingRate`);
- `ParkingFloor` управляет местами, не отвечает за тарификацию;
- `PaymentStrategy` проводит платёж, не знает про `Ticket`.

**O — Open/Closed**:
- добавить `UpiPayment`? новый класс с реализацией `PaymentStrategy` и регистрация в конфигурации выбора;
- добавить `ElectricSpot`? зарегистрировать создание в `SpotFactory` и проверить, что конфигурация подбора учитывает новый тип (Q16).

**L — Liskov Substitution**:
- `LargeSpot` подставляется вместо `ParkingSpot` без сюрпризов;
- **антипример**: если бы `MotorcycleSpot.assignVehicle` возвращает `true` при `canFitVehicle(truck) == false`. Это нарушает обещание базового контракта выдавать место только совместимому транспорту.

**I — Interface Segregation**:
- разделить `Bookable` (для бронирования) и `Releasable` (для освобождения) — клиент, которому нужно только освобождать, не зависит от методов резервирования.

```java
public interface Bookable { boolean book(Vehicle v); }
public interface Releasable { boolean release(UUID expectedAssignmentId); }
public abstract class ParkingSpot implements Bookable, Releasable { /* ... */ }
```

Клиент передаёт ID конкретного назначения. В общей БД репозиторий проверяет его в условии записи, в локальной модели проверка выполняется внутри замка либо CAS по объекту назначения (Q21). При смене A17 на A18 поздний `release(A17)` вернёт `false` и сохранит A18. Подставной репозиторий в тесте позволяет проверить, что сервис передал ожидаемый ID и обработал отказ.

**D. Dependency Inversion**
- `ParkingLot` зависит от `TicketRepository` (интерфейс), а не от конкретной `JdbcTicketRepository`;
- Карточная стратегия зависит от интерфейса `PaymentGateway`. С конкретным SDK работает адаптер шлюза.

## Q20. Composition over Inheritance — где сработало

```text
Базовый тариф вернул 10.00. Для этой поездки действуют оба множителя: 0.8 за выходные, затем 0.5 за льготу. Каждый применяется к сумме предыдущего шага. Как собрать такую комбинацию и какую сумму получит водитель?
```

Наследование плохо комбинируется — и это видно на тарифах. Соблазн: сделать `DiscountedRate extends ParkingRate`. Проблема — комбинаторный взрыв: каждое сочетание скидок требует отдельный класс (`DiscountedNightRate`, `SeniorDiscountedNightRate`, …), потому что классы нельзя «складывать». Композиция же складывается свободно: оборачиваем один объект в другой сколько угодно раз.

**Решение через композицию (Decorator)**:

```java
public interface Rate {
    BigDecimal calculate(Duration parked);
}

public class DiscountedRate implements Rate {
    private final Rate inner;
    private final BigDecimal multiplier;
    public DiscountedRate(Rate inner, BigDecimal multiplier) {
        this.inner = inner; this.multiplier = multiplier;
    }
    @Override
    public BigDecimal calculate(Duration parked) {
        return inner.calculate(parked).multiply(multiplier).setScale(2, RoundingMode.HALF_UP);
    }
}

// Использование:
Rate base = parked -> new BigDecimal("10.00");
Rate weekendRate = new DiscountedRate(base, new BigDecimal("0.8"));
Rate seniorWeekend = new DiscountedRate(weekendRate, new BigDecimal("0.5"));
```

В этом примере `seniorWeekend.calculate(Duration.ofHours(1))` возвращает `4.00`: `10.00 × 0.8 × 0.5`. Правила совместимости скидок и момент округления задаёт тарифный договор. Если округление требуется один раз в конце, не выполняйте его в каждом декораторе.

Любая комбинация скидок собирается из тех же двух классов — без новых типов. Это и есть Decorator (Q14): композиция через вложение объектов одного интерфейса вместо разрастания иерархии наследования.

## Q21. Гонка за один spot — как защищаемся (!)

```text
В Java 21 два потока делят один объект C1. Место подходит обеим заявкам. Оба потока заранее увидели C1 свободным. Запасных мест нет, освобождений до завершения обеих попыток нет. Как гарантировать ровно одно успешное назначение и что должен получить проигравший поток?
```

Это классическая гонка «check-then-act»: между «проверили, что место свободно» и «заняли его» вклинивается другой поток.

**Проблема:** два потока (две камеры на двух въездах) одновременно вызвали `parkVehicle`. Если просто пробежать по `spots` и взять первый `available`, оба потока увидят одно и то же свободное место как доступное и оба его «займут» — две машины на одном месте.

**Решение 1 — грубая блокировка на этаже** (то, что и реализовано в `ParkingFloor.assignVehicleToSpot`). Делаем «проверить + занять» одной атомарной операцией под `floorLock`:

```java
floorLock.lock();
try {
    for (ParkingSpot spot : candidates) {
        if (spot.assignVehicle(vehicle)) {
            return Optional.of(spot);
        }
    }
} finally { floorLock.unlock(); }
```

Так выдачу на одном этаже можно сериализовать. Станет ли замок узким местом, зависит от длительности критической секции и распределения въездов по этажам.

**Решение 2. CAS на месте.** У каждого въезда новый ID назначения. Java 21 гарантирует атомарное сравнение ссылок и установку в `compareAndSet`. При освобождении сравниваем с тем же ранее полученным объектом назначения. [Java 21, AtomicReference](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/atomic/AtomicReference.html)

```java
public abstract class ParkingSpot {
    public record Assignment(UUID id, Vehicle vehicle) {}
    private final AtomicReference<Assignment> parked = new AtomicReference<>();

    public boolean tryAssign(Assignment next) {
        Objects.requireNonNull(next);
        return canFitVehicle(next.vehicle()) && parked.compareAndSet(null, next);
    }

    public boolean release(Assignment expected) {
        return parked.compareAndSet(Objects.requireNonNull(expected), null);
    }

    public boolean isAvailable() { return parked.get() == null; }
    public abstract boolean canFitVehicle(Vehicle vehicle);
}
```

Тогда в floor — обычный цикл без lock:

```java
var assignment = new ParkingSpot.Assignment(UUID.randomUUID(), vehicle);
for (ParkingSpot spot : candidates) {
    if (spot.tryAssign(assignment)) return Optional.of(spot);
}
return Optional.empty();
```

Один CAS выигрывает гонку за C1. Пока второе назначение проверяет ссылку, там остаётся объект победителя. Второй CAS возвращает `false`, а поиск без запасных мест заканчивается отказом. Если бы между CAS место успели освободить, второй CAS мог бы законно выдать его снова. Для запрета такой выдачи проверяйте ожидаемую ревизию (Q23). Отдельный случай: после выезда A17 и повторной парковки с назначением A18 запоздалый `release(A17)` вернёт `false` и оставит A18 на месте, даже если объект автомобиля тот же. Сериализация остаётся на уровне обновления одной ссылки. Гарантия не распространяется на составные правила этажа, табло, несколько JVM или транзакцию выдачи билета.

## Q22. Гранулярность блокировки: lot / floor / spot (!)

```text
Одна JVM, три этажа. На каждом этаже выбор по порядку кандидатов, назначение и обновление точного счётчика составляют единый переход. Пока поток F1 приостановлен посреди этого перехода, поток F2 должен завершить свой переход и выдачу. То же требование действует, если на F1 после назначения зависла печать. Глобального порядка выбора места нет. Какая гранулярность блокировки выполняет оба требования?
```

Гранулярность замка определяет, какие операции сериализуются. Для одного процесса возможны три уровня.

| Уровень | Что защищает | Цена |
|---------|--------------|------|
| `ParkingLot` | общая политика на нескольких этажах | все выдачи ждут один замок |
| `ParkingFloor` | общий порядок кандидатов и счётчик этажа | разные этажи работают параллельно |
| `ParkingSpot` | уникальность одного назначения | составным операциям нужен отдельный протокол |

В условиях карточки начните с замка этажа. Все изменения, влияющие на порядок и точный счётчик, проходят под этим замком. Пока F1 держит свой замок, F2 берёт собственный замок и завершает выдачу. Зависшая печать на F1 тоже не должна задерживать F2. Сеть, печать и вызовы подписчиков выполняются за пределами критической секции. Общий замок парковки сохраняет порядок и счётчик, если контракт допускает ждать другие этажи. Если нужно взять замки двух этажей, задайте единый порядок захвата. Если инвариант сводится к одному месту, CAS или замок места из Q21 достаточен. При нескольких экземплярах процесса общий инвариант защищается в хранилище (Q23), а выбор гранулярности проверяется измерениями под ожидаемой нагрузкой.

## Q23. Optimistic locking и CAS для бронирования

```text
Два процесса видят в PostgreSQL 18 свободное C1 с version=7. Бронь должна относиться к прочитанной версии, даже если место успели занять и снова освободить. Оба пишут в одну БД под READ COMMITTED. Первый фиксирует назначение, пока второй ждёт ту же строку. Что проверять при записи и какой результат получит каждый?
```

Если `ParkingSpot` хранится в общей БД, локальный CAS координирует только потоки одного процесса. Условный `UPDATE` проверяет состояние прямо при записи. Проверка версии дополнительно связывает запись с конкретной ранее прочитанной версией. Во время самого `UPDATE` PostgreSQL всё равно берёт блокировку строки.

```sql
CREATE TABLE parking_spot (
    id             VARCHAR PRIMARY KEY,
    size           VARCHAR NOT NULL,
    vehicle_id     VARCHAR,
    assignment_id  VARCHAR UNIQUE,
    version        BIGINT NOT NULL DEFAULT 0,
    CHECK ((vehicle_id IS NULL) = (assignment_id IS NULL))
);
```

```java
public boolean tryReserve(String spotId, String vehicleId, String assignmentId,
                          long expectedVersion) {
    int updated = jdbc.update("""
        UPDATE parking_spot
           SET vehicle_id = ?, assignment_id = ?, version = version + 1
         WHERE id = ?
           AND assignment_id IS NULL
           AND version = ?
        """, vehicleId, assignmentId, spotId, expectedVersion);
    return updated == 1;
}

public boolean release(String spotId, String expectedAssignmentId) {
    int updated = jdbc.update("""
        UPDATE parking_spot
           SET vehicle_id = NULL, assignment_id = NULL, version = version + 1
         WHERE id = ?
           AND assignment_id = ?
        """, spotId, expectedAssignmentId);
    return updated == 1;
}
```

В PostgreSQL 18 при `READ COMMITTED` второй `UPDATE` дождётся первой транзакции и заново проверит предикат на обновлённой строке. После commit первого клиента версия равна 8 и место занято. Первый получил `updated == 1`, второй получит `0` и может выбрать другое место или перечитать состояние. При rollback первого второй сможет обновить подходящую строку. Одна проверка `assignment_id IS NULL` достаточна для инварианта единственного назначения. Версия нужна, если важно, чтобы строка не прошла цикл «занято → свободно» с момента чтения. Билет сохраняется в той же транзакции, результат выдаётся после commit (Q11). [PostgreSQL 18, Read Committed](https://www.postgresql.org/docs/18/transaction-iso.html#XACT-READ-COMMITTED)

Каждая новая выдача получает свежий ID назначения, который сохраняется с билетом. Для автомобиля V строка C1 проходит состояния `(assignment_id, vehicle_id, version)`: `(NULL, NULL, 7)` → `(A17, V, 8)` → `(NULL, NULL, 9)`. Повтор старой попытки занятия с `version = 7` изменит 0 строк, хотя место снова свободно.

Пусть тот же V снова въехал и получил A18. Теперь строка содержит `(A18, V, 10)`. Поздний `release("C1", "A17")` изменит 0 строк, вернёт `false` и оставит `(A18, V, 10)`. Проверка по одному `vehicle_id` пропустила бы этот вызов, потому что V совпадает у обоих визитов. Освобождение текущего A18 очистит оба ID и увеличит версию до 11.

Альтернатива в Jakarta Persistence 3.2 использует поле версии:

```java
@Entity
public class ParkingSpotEntity {
    @Id private String id;
    private String vehicleId;
    private String assignmentId;
    @Version private Long version;
}
```

При освобождении через сущность доменный метод сначала проверяет ожидаемый `assignmentId` и очищает оба поля при совпадении. При конфликте версии провайдер выбрасывает `OptimisticLockException`, в том числе во время flush или commit, и помечает транзакцию на rollback. Повтор выполняется в новой транзакции с перечитыванием. На более строгом уровне изоляции PostgreSQL также возможна ошибка сериализации с повтором всей транзакции. [Jakarta Persistence 3.2, Entity Versions](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2#entity-versions)

## Q24. Граничные случаи: потерянный билет, заполненная парковка, ранний выезд (!)

```text
Рассмотрите три независимых посещения. Дежурный проверяет номер водителя без билета, договор задаёт штраф 50.00. При полном въезде очередь отключена. Стоянка меньше 15 минут бесплатна, включая оформление выезда. Что должна сделать система в каждом случае?
```

Граничные случаи — то, что отличает «нарисовал классы» от «продумал систему». Интервьюер почти всегда копает именно сюда, поэтому стоит держать готовый ответ на каждый:

| Кейс | Поведение |
|------|-----------|
| **Lost ticket** | водитель идёт к attendant; после сверки номера и посещения статус билета → `LOST`. Оплата штрафа 50.00 позволяет подтвердить выезд |
| **Full lot** | `parkVehicle` возвращает `Optional.empty()`, на входе показывается «Full»; альтернатива — очередь въезда (`Queue<Vehicle>`) с FIFO |
| **Early exit (< 15 min)** | `ParkingRate.freeGracePeriod` → `BigDecimal.ZERO`, после фиксации нулевой суммы разрешается выезд. Место освобождается по подтверждению проезда |
| **Monthly subscriber** | флаг `Subscription` на `Vehicle`, `ParkingRate.calculate` возвращает 0 |
| **Билет старше 30 дней** | статус `EXPIRED`, выезд оформляет дежурный отдельной процедурой по договору |
| **Превышение лимита по времени** | таймер шлёт алерт владельцу через 24h |
| **Reserved spot занят чужой машиной** | tow truck, billing на нарушителя через license plate |

Эти кейсы — **главный** material для дополнительных вопросов от интервьюера. Имеет смысл проговорить 2–3 заранее, остальные держать наготове.

## Q25. Persistent state и restart

```text
Шлюз принял оплату T17, процесс упал до фиксации результата в БД. Там остались занятое место C1 с назначением A17, активный билет и попытка P17 с ключом шлюза. Табло держало счётчики в памяти. Контроллер полосы передаёт подтверждённый проезд с ID цикла открытия. Что восстановить при старте и как закончить оплату и выезд?
```

После рестарта система обязана помнить, кто где стоит — иначе у занятых мест «сбросится» статус и их выдадут повторно. Значит, всё критичное состояние (занятость мест, активные билеты, платежи) пишем в БД синхронно, а при старте восстанавливаем. Производные данные (счётчики на табло) не храним — пересчитываем из источника.

| Сущность | Persistence | Reload |
|----------|-------------|--------|
| `ParkingSpot.occupied` | UPDATE при assign/release | загрузить при старте |
| `Ticket` | INSERT при выдаче, UPDATE при оплате | билеты незавершённых посещений, включая оплаченные без подтверждения выезда |
| `Payment` | INSERT попытки до вызова шлюза, затем подтверждённый статус | для аудита |
| `ParkingRate` | конфиг в БД | загрузить при старте |
| `DisplayBoard counters` | derived state | пересчитать из `ParkingSpot` |

Шаблон загрузки:

```java
@PostConstruct
public void bootstrap() {
    ParkingSnapshot snapshot = readService.readConsistentSnapshot();
    localView.replaceFrom(snapshot);
    displayBoard.recount(snapshot.spots());
}
```

На старте читайте согласованный снимок и затем догоняйте изменения от его позиции либо обновляйте проекцию из БД. Локальный кеш ускоряет чтение. Решение о новой выдаче подтверждается в БД.

При старте `P17` всё ещё незавершена, а `C1` занято. Reconciliation получает результат у шлюза по сохранённому идентификатору или повторяет запрос с прежним ключом, если договор это допускает. При подтверждённом успехе одна транзакция сохраняет `COMPLETED`, переводит билет в `PAID`, фиксирует разрешение выезда и пишет событие в outbox. При повторном проходе сохраняется тот же результат. После выдачи разрешения E17 контроллер L1 связывает его с циклом открытия. Подтверждение проезда приходит с E17. Отдельная транзакция сверяет E17 с L1 и A17, сохраняет результат E17, освобождает A17 и пишет событие для табло. Повтор E17 читает сохранённый результат. При сигнале без однозначной связи с циклом C1 остаётся занятым до сверки (Q12).

Outbox устраняет разрыв между коммитом в БД и отправкой события. Разрыв между внешним списанием и записью в БД закрывают ключ попытки и сверка со шлюзом. Доставку outbox можно повторять, поэтому потребители подавляют дубли по ID события или используют состояние с версией. [AWS, Transactional Outbox](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/transactional-outbox.html)

## Q26. Расширения: EV charging, reservations, dynamic pricing

```text
EV-место измеряет кВт·ч, бронирование C1 действует до 12:15, а наценку при загрузке свыше 80% нужно зафиксировать в показанной клиенту котировке. В 12:14 одновременно приходят владелец брони и обычный въезд. Какие части модели меняются и какие правила нужно защитить?
```

Главная мысль ответа – показать, что дизайн расширяемый: каждое расширение использует свою точку вариативности. Появление нового инварианта, например исключительного права на место во времени, меняет и контур назначения.

**EV charging:**
```java
public class ElectricSpot extends ParkingSpot {
    private final double chargingPowerKw;
    private ChargingSession session;
    // Итог = стоимость стоянки + ставка за кВт·ч × потреблённые кВт·ч
}
```
Расчёт стоянки и энергии можно собрать из двух компонентов. Для стоимости энергии используйте измеренные кВт·ч, а мощность в кВт оставьте характеристикой оборудования.

**Reservation**:
- новая сущность `Reservation(spotId, from, to, vehicleId)`;
- бронь и назначение используют одно атомарное правило в общей БД. Можно проверить бронь и записать назначение одним условным переходом или несколькими операторами одной транзакции под общей блокировкой строки C1. Во втором варианте все изменения брони и назначения соблюдают тот же протокол. [PostgreSQL 18, блокировки строк](https://www.postgresql.org/docs/18/explicit-locking.html#LOCKING-ROWS) В 12:14 обычный въезд не получает C1, владелец брони может перевести её в назначение;
- срок брони проверяется по одному времени внутри операции. Завершение просроченной брони сравнивает ID и состояние, чтобы запоздалый job не освободил уже занятое место. Повтор с тем же ключом возвращает результат прежней команды.

**Dynamic pricing**:
- `DynamicRate implements Rate` с зависимостью от `OccupancyMetric`;
- при `occupancy > 80%` — наценка ×1.5;
- версия тарифа и сумма фиксируются в котировке. Повтор платежа за ту же котировку сохраняет сумму даже при изменившейся загрузке.

**Tiered VIP spots**:
- отдельный `SpotSize.VIP`;
- проверка по `Vehicle.tier()` в `canFitVehicle`.

## Q27. REST API наружу

```text
POST /api/v1/park пришёл с корректным запросом, свободных совместимых мест нет. При успешной выдаче клиент может повторить запрос с тем же ключом после потери ответа. Клиент должен различать отсутствие места, повтор с изменённым телом и технический сбой. Где принять решение и как отразить каждый результат в HTTP?
```

REST-слой — тонкая оболочка над доменом: эндпоинты повторяют use cases из Q2 (въезд, выезд, оплата, статус, админка), а вся логика остаётся в `ParkingLot`/сервисах. Ключевой принцип — контроллер только маппит HTTP в доменные вызовы и обратно.

| Endpoint | Метод | Назначение |
|----------|-------|-----------|
| `/api/v1/park` | POST | въезд, тело `{licensePlate, vehicleType}` → `Ticket` |
| `/api/v1/exit/{ticketId}` | POST | рассчитать и сохранить котировку |
| `/api/v1/exit/{ticketId}/payment` | POST | провести или продолжить попытку оплаты по ключу |
| `/api/v1/status` | GET | свободные места по этажам / типам |
| `/api/v1/tickets/{id}` | GET | состояние билета |
| `/api/v1/admin/rates` | PUT | поменять тариф (admin role) |
| `/api/v1/admin/floors/{id}/close` | POST | закрыть этаж на ремонт |

Контроллер принимает DTO, делегирует в `ParkingFacility` и преобразует ответ сервиса в HTTP. В этом API `409 Conflict` означает конфликт с текущим состоянием. Код в теле различает нехватку места и повтор с изменённым телом. Технический сбой передаётся обработчику ошибок, который возвращает соответствующий `5xx`. После потери ответа на успешную выдачу повтор с тем же ключом и телом возвращает сохранённый T17, даже если свободных мест больше нет. [RFC 9110 §15.5.10](https://www.rfc-editor.org/rfc/rfc9110.html#name-409-conflict)

```java
sealed interface ParkResult {
    record Issued(Ticket ticket) implements ParkResult {}
    record NoCapacity() implements ParkResult {}
    record KeyMismatch() implements ParkResult {}
}

record ParkError(String code) {}

@RestController
@RequestMapping("/api/v1")
public class ParkingController {
    private final ParkingFacility facility;

    public ParkingController(ParkingFacility facility) { this.facility = facility; }

    @PostMapping("/park")
    public ResponseEntity<?> park(@RequestHeader("Idempotency-Key") String key,
                                  @RequestBody ParkRequest req) {
        return switch (facility.parkVehicle(key, req.toDomain())) {
            case ParkResult.Issued issued -> ResponseEntity.ok(TicketDto.from(issued.ticket()));
            case ParkResult.NoCapacity ignored -> ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ParkError("NO_CAPACITY"));
            case ParkResult.KeyMismatch ignored -> ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ParkError("IDEMPOTENCY_KEY_MISMATCH"));
        };
    }
}
```

Листинг использует `switch` с шаблонами типов из Java 21. Сервис возвращает `Issued` для новой успешной выдачи и для повтора с найденным результатом. Атомарная запись билета, назначения и результата ключа относится к сервису (Q11). [JLS 21, switch expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.28)

## Q28. Anti-patterns: чего избегать (!)

```text
Добавление EV сейчас требует менять проверки размера в трёх классах. Ещё есть ставка в коде, общий изменяемый список мест и контроллер, который управляет оплатой и въездом. Какие проблемы проявятся при следующем изменении правил и где их исправлять?
```

Назвать антипаттерны — способ показать, что вы понимаете не только «как сделать хорошо», но и «как обычно делают плохо». Для каждого держите связку «симптом → лечение»: интервьюер ценит умение опознать запах в чужом коде:

| Anti-pattern | Симптом | Лечение |
|--------------|---------|---------|
| **God class** `ParkingLot` | 1000+ строк, делает всё | вынести `EntryService`, `ExitService`, `BillingService` |
| **Procedural в OO-одежде** | `if (vehicle.type == MOTORCYCLE) ... else if ...` повсюду | полиморфизм через `canFitVehicle`, double dispatch |
| **Анемичная модель** | `Ticket` — только getters/setters, логика в сервисе | методы поведения внутрь сущности (`markPaid`, `duration`) |
| **Hard-coded rates** | `BigDecimal price = new BigDecimal("4")` | конфиг через `ParkingRate` + admin endpoint |
| **Магические числа** | `if (minutes < 15)` | `freeGracePeriod` в конфиге |
| **Mutable shared state без защиты** | раздельные проверка и запись занятости | одна атомарная операция под замком, CAS или условная запись в общей БД |
| **Слишком много паттернов** | каждая фича = паттерн | YAGNI: добавлять при второй точке вариативности |
| **Spot-id как `int`** | конкатенации, проверки `> 0` | `record SpotId(String value)` value object |

**Лакмусовая бумажка качества дизайна** – стоимость изменения. Если один тип приходится добавлять в несколько несогласованных `if/switch`, легко пропустить место проверки. Вынесите правило совместимости в один контракт, а создание объектов сосредоточьте в фабрике. Масштаб изменения зависит от бизнес-правил и связей, а число файлов само по себе мало что говорит. Если изменение требований ведёт к точечному добавлению, а не к раскопкам по всему коду – значит точки вариативности расставлены верно.

---

## See also

- [System Design Interview](system-design-interview.md) — общий каркас собеседования
- [Design Patterns Interview](../design-patterns/design-patterns-interview.md) — GoF в деталях
- [Java OOP Interview](../programming-languages/java/java-oop-interview.md) — основы ООП
- [Java Core Interview](../programming-languages/java/java-core-interview.md) — базовые конструкции
- [Java Concurrency Interview](../programming-languages/java/java-concurrency-interview.md) — locks, CAS, volatile
- [Clean Architecture Interview](../architecture/clean-architecture-interview.md) — DIP и слои
- [Hexagonal Architecture Interview](../architecture/hexagonal-architecture-interview.md) — порты и адаптеры
- [Clean Code Practices Interview](../code-quality/clean-code-practices-interview.md) — практики чистого кода
- [Code Smells Interview](../code-quality/code-smells-interview.md) — антипаттерны
- [Refactoring Patterns Interview](../code-quality/refactoring-patterns-interview.md) — техники рефакторинга
- [OO Design: Vending Machine](design-vending-machine-oo-interview.md) — State pattern, payment processing, change-making, inventory, thread safety,…
