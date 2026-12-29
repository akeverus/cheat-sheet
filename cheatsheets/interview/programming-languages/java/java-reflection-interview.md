---
title: "Вопросы на собеседовании: Рефлексия Java"
description: "Java Reflection API: Class, Method, Field, Constructor, InvocationHandler, динамические прокси, производительность, применение в фреймворках"
tags:
  - interview
  - java
  - java-reflection-interview
type: "interview"
difficulty: "intermediate"
aliases:
  - "Вопросы на собеседовании"
  - "Java Reflection"
  - "Java Reflection interview"
  - "Java Reflection собеседование"
prerequisites: []
next: []
updated: "2026-11-06"
---
# Вопросы на собеседовании: Рефлексия Java

`Java Reflection API` позволяет исследовать метаданные классов, вызывать методы и менять значения полей во время выполнения. Его используют Spring, Hibernate, Jackson и JUnit. На собеседовании важно понимать, как фреймворк находит и вызывает код приложения.

## Полезные ссылки

### Официальная документация

- [Java Reflection Tutorial (Oracle)](https://docs.oracle.com/javase/tutorial/reflect/) — официальный гайд
- [java.lang.reflect JavaDoc](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/package-summary.html)

### Baeldung tutorials

- [Guide to Java Reflection](https://www.baeldung.com/java-reflection) — основы
- [Call Methods at Runtime Using Reflection](https://www.baeldung.com/java-method-reflection)
- [Retrieve Fields via Reflection](https://www.baeldung.com/java-reflection-class-fields)

## Содержание

- [Полезные ссылки](#полезные-ссылки)
- [See also](#see-also)

**Основы**
- [Q1. Что такое Reflection в Java и для чего используется?](#q1)
- [Q2. Как получить объект `Class<?>`?](#q2)
- [Q3. Что можно узнать через объект `Class<?>`?](#q3)

**Работа с полями**
- [Q4. Как получить и изменить значение поля через рефлексию?](#q4)
- [Q5. В чём разница между `getField()` и `getDeclaredField()`?](#q5)

**Работа с методами**
- [Q6. Как вызвать метод через рефлексию?](#q6)
- [Q7. Как вызвать статический метод через рефлексию?](#q7)
- [Q8. Как вызвать приватный метод через рефлексию?](#q8)

**Конструкторы и создание объектов**
- [Q9. Как создать объект через рефлексию?](#q9)

**Аннотации и generics**
- [Q10. Как получить аннотации через рефлексию?](#q10)
- [Q11. Как получить generic-тип параметра через рефлексию?](#q11)

**Динамические прокси**
- [Q12. Что такое `java.lang.reflect.Proxy` и как работает?](#q12)

**Производительность и безопасность**
- [Q13. Каковы недостатки и ограничения рефлексии?](#q13)
- [Q14. Что такое `setAccessible(true)` и какие есть риски?](#q14)
- [Q15. Как рефлексия используется в Java-фреймворках?](#q15)

**Method Handles**
- [Q16. Что такое `MethodHandle` и чем он лучше рефлексии?](#q16)

---

<a id="q1"></a>

## Q1. Что такое Reflection в Java и для чего используется?

```text
JUnit-подобный раннер получает уже загруженный класс плагина.
При сборке раннера этого класса ещё не было. Раннер должен найти
методы с аннотацией @Test, имеющей RetentionPolicy.RUNTIME, и вызвать их.
Какие возможности Java позволяют это сделать и где их граница?
```

**Reflection** — это API для исследования метаданных Java-классов во время выполнения: он позволяет находить поля, методы, конструкторы и аннотации, вызывать методы и менять значения полей. Состав уже загруженного класса обычная рефлексия не меняет.

Ключевая идея: обычный код жёстко привязан к именам типов на этапе компиляции. Рефлексия снимает это ограничение — она работает поверх метаданных, которые компилятор кладёт в `.class`-файл. После загрузки класса они доступны как объект `Class<?>`, через который и идёт весь самоанализ.

```text
Компиляция → .class файл → ClassLoader → Class<?> объект
                                                 ↓
                              Reflection API: изучаем члены и вызываем их
```

**Зачем это нужно.** Фреймворк часто получает типы приложения уже во время выполнения. Например, тестовый раннер может проверить метаданные методов и вызвать найденные тесты. Поддержка конкретной аннотации и политика вызова относятся к самому раннеру.

**Где используется:**
- **Spring**: DI через конструкторы и поля, AOP-прокси, обработка `@Autowired`, `@Value`
- **Hibernate**: маппинг полей `@Entity` → колонки БД
- **Jackson**: чтение и запись полей при (де)сериализации JSON
- **JUnit**: поиск `@Test`-методов и их вызов
- **Lombok** обрабатывает код на этапе компиляции. Сгенерированный геттер можно вызвать как обычный метод.
- **Java Serialization** восстанавливает состояние по собственному контракту. Например, для сериализуемого record при чтении вызывается канонический конструктор. [Спецификация Object Serialization](https://docs.oracle.com/en/java/javase/25/docs/specs/serialization/input.html)

**Основные классы (пакет `java.lang.reflect`, кроме `Class`):**
- `java.lang.Class<T>` — точка входа, представляет загруженный тип
- `Field` — поле класса
- `Method` — метод
- `Constructor<T>` — конструктор
- `Parameter` — параметр метода или конструктора

<a id="q2"></a>

## Q2. Как получить объект `Class<?>`?

```text
Java 25. Загрузчику класса Demo доступен demo.Plugin. Его static-блок
печатает "init". Первые три проверки независимы, в начале каждой Plugin
ещё не инициализирован. Вызовы Class.forName выполняются из класса Demo.
Сравните Plugin.class, Class.forName("demo.Plugin") и
Class.forName("demo.Plugin", false, Demo.class.getClassLoader()).
Отдельно рассмотрите instance.getClass() для уже созданного Plugin.
```

```java
// 1. Через .class (compile-time)
Class<String> c1 = String.class;
Class<int[]> c2 = int[].class;

// 2. Через getClass() у экземпляра
String str = "hello";
Class<?> c3 = str.getClass();

// 3. Через Class.forName() (runtime, по имени)
Class<?> c4 = Class.forName("java.util.ArrayList");
Class<?> c5 = Class.forName("com.example.MyClass");

// 4. Через ClassLoader
Class<?> c6 = Thread.currentThread()
    .getContextClassLoader()
    .loadClass("com.example.MyClass");

// 5. Через обёртку примитива
Class<?> c7 = Integer.TYPE;   // int (примитив)
Class<?> c8 = Integer.class;  // java.lang.Integer (обёртка)
```

Какой способ выбрать:

- Литерал `.class` подходит, когда тип известен на этапе компиляции. Тип проверяет компилятор, а сам литерал не инициирует инициализацию.
- `getClass()` — когда есть экземпляр и нужен его **реальный** тип в рантайме (для прокси/подклассов вернётся именно фактический класс).
- `Class.forName(name)` — когда имя класса известно только как строка (из конфига, по имени драйвера и т. п.).

`Class.forName(name)` использует загрузчик класса вызывающего кода и запрашивает инициализацию. Для ещё не инициализированного `Plugin` это приводит к выполнению его статического блока. Повторный вызов после успешной инициализации блок заново не запускает. Отсутствие класса может дать `ClassNotFoundException`, а сбой его инициализатора может дать `ExceptionInInitializerError`. На этом эффекте был построен старый способ регистрации JDBC-драйвера. После `Class.forName("org.postgresql.Driver")` статический блок драйвера регистрировал его в `DriverManager`. Если инициализация не нужна, используйте перегрузку `Class.forName(name, false, classLoader)`.

`ClassLoader.loadClass(name)` и `Class.forName(name, false, loader)` сами по себе не запрашивают инициализацию. Контекстный загрузчик потока может отличаться от загрузчика вызывающего класса. Типы с одинаковым бинарным именем, определённые разными загрузчиками, могут оказаться разными типами JVM. Перегрузка `Class.forName(module, name)` ищет в указанном модуле, возвращает `null` при отсутствии совпадения и не инициализирует класс. [Class, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Class.html) и [JLS §12.4.1](https://docs.oracle.com/javase/specs/jls/se25/html/jls-12.html#jls-12.4.1).

<a id="q3"></a>

## Q3. Что можно узнать через объект `Class<?>`?

```text
Parent и Child объявлены как публичные классы верхнего уровня
в отдельных файлах Parent.java и Child.java. Оба файла скомпилированы javac 25.
Исследуем Child.class. Parent реализует Runnable и объявляет
public void run() и protected void reset(). Child extends Parent
implements AutoCloseable, объявляет public void close() и private int state.
Какие сведения доступны о типе и какие из указанных членов видны через
getMethods(), getDeclaredMethods(), getFields() и getDeclaredFields()?
```

У объекта `Class<?>` можно запросить имя и пакет, сведения об иерархии, интерфейсах, модификаторах, членах и аннотациях. Объект `Class<?>` также позволяет узнать модуль через `getModule()`, начиная с Java 9.

Для полей и методов `getFields/getMethods` возвращают public-члены с унаследованными, а `getDeclaredFields/getDeclaredMethods` — члены любой видимости, объявленные в самом классе. Конструкторы не наследуются: `getConstructors` и `getDeclaredConstructors` различаются видимостью, но оба относятся к данному классу. Подробнее — в Q5.

```java
Class<?> cls = Order.class;

// Основная информация
cls.getName();                // "com.example.Order"
cls.getSimpleName();          // "Order"
cls.getCanonicalName();       // "com.example.Order"
cls.getPackageName();         // "com.example"
cls.getSuperclass();          // родительский класс
cls.getInterfaces();          // реализованные интерфейсы
cls.isInterface();            // false
cls.isEnum();                 // false
cls.isRecord();               // false (Java 16+)
cls.isAnnotation();           // false

// Модификаторы
int mod = cls.getModifiers();
Modifier.isPublic(mod);       // true
Modifier.isAbstract(mod);     // false

// Члены класса
cls.getFields();              // public поля (включая унаследованные)
cls.getDeclaredFields();      // все поля только этого класса
cls.getMethods();             // public методы (+ унаследованные)
cls.getDeclaredMethods();     // все методы только этого класса
cls.getConstructors();        // public конструкторы
cls.getDeclaredConstructors(); // все конструкторы

// Аннотации
cls.getAnnotation(Entity.class);
cls.getAnnotations();
cls.getDeclaredAnnotations();
```

У `Child` среди указанных методов `getMethods()` находит `run` и `close`, а `getDeclaredMethods()` возвращает `close`. Метод `reset` объявлен у `Parent` и доступен в его собственном наборе объявленных методов. Поле `state` видно через `getDeclaredFields()` у `Child`. Порядок возвращённых массивов API не гарантирует. Среди объявленных методов могут быть синтетические и bridge-методы, добавленные компилятором. [Class, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Class.html).

Если убрать `public` у `Parent`, сохранив публичный `Child`, `javac 25` добавит в `Child` синтетический bridge-метод `run()`. Он делегирует вызов публичному `Parent.run()`. Тогда `Child.class.getDeclaredMethods()` покажет и `close()`, и `run()`, а `Child.class.getMethod("run").getDeclaringClass()` вернёт `Child.class`. [OpenJDK 25u, TransTypes.java](https://github.com/openjdk/jdk25u/blob/master/src/jdk.compiler/share/classes/com/sun/tools/javac/comp/TransTypes.java#L325-L332).

<a id="q4"></a>

## Q4. Как получить и изменить значение поля через рефлексию?

```text
Java 25, class path. User и вызывающий код находятся в одном пакете,
объявлены в разных верхнеуровневых классах. User объявляет public int age = 30,
private String name и public static int count. Поля допускают изменение.
Как прочитать age, присвоить name значение "Alice" и записать 1 в count?
```

Алгоритм один и тот же: получить объект `Field` через `Class`, при необходимости открыть доступ, затем читать через `field.get(obj)` и писать через `field.set(obj, value)`. Объект `obj` — это экземпляр, у которого читаем/пишем поле (для статического поля передают `null`).

Разница в способе получить `Field`:
- Для `age` подходит `getField("age")`. В показанном пакете вызывающему коду доступен и класс, и его публичное поле.
- **private-поле** — `getDeclaredField("...")` находит его, но не даёт права доступа. Из чужого класса может понадобиться `setAccessible(true)`, если модуль позволяет подавить проверку.

```java
public class User {
    private String name;
    public int age;
    public static int count;
}

User user = new User();
user.age = 30;

// Публичное поле — напрямую
Field ageField = User.class.getField("age");
int age = (int) ageField.get(user);           // 30
ageField.set(user, 31);

// Приватное поле — нужен setAccessible(true)
Field nameField = User.class.getDeclaredField("name");
nameField.setAccessible(true);                // открываем доступ
nameField.set(user, "Alice");
String name = (String) nameField.get(user);   // "Alice"

Field countField = User.class.getField("count");
countField.setInt(null, 1);

```

**Граница модулей.** Внутри одного модуля `setAccessible(true)` может открыть private-поле. При обращении к private-полю другого модуля пакет должен быть открыт вызывающему модулю; иначе будет `InaccessibleObjectException`. Запись в некоторые `final`-поля ограничена даже после успешного открытия доступа.

При работе со статическим полем получатель игнорируется. Для поля экземпляра нужен объект подходящего типа. `Field.get` возвращает примитив в обёртке, а у `getInt` и `setInt` примитивные сигнатуры. `Field.set` поддерживает распаковку и расширение примитивного типа, но сужение вроде передачи `Long` в поле `int` даёт `IllegalArgumentException`. [Field.set, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/Field.html#set(java.lang.Object,java.lang.Object)).

<a id="q5"></a>

## Q5. В чём разница между `getField()` и `getDeclaredField()`?

```text
Java 25. Parent объявляет public String parentField и private String parentPrivate.
Child extends Parent и объявляет private String childField. Начинаем с Child.class.
Какие из этих полей найдут getField(name) и getDeclaredField(name)?
Как получить метаданные parentPrivate, если Parent известен?
```

Кратко: **`getField` видит только `public`, зато с наследованием; `getDeclaredField` видит любую видимость, но только в самом классе**. Это два ортогональных ограничения — видимость и наследование, — и их легко перепутать на собеседовании.

| Метод | Видит | Возвращает |
|---|---|---|
| `getField(name)` | public поля + унаследованные public | `Field` |
| `getDeclaredField(name)` | ВСЕ поля (private/protected/public) только этого класса | `Field` |
| `getFields()` | все public поля + унаследованные | `Field[]` |
| `getDeclaredFields()` | все поля только этого класса | `Field[]` |

Для методов действует похожая пара `getMethod/getDeclaredMethod`. Конструкторы никогда не наследуются. `getConstructor` ищет только публичный конструктор самого класса, а `getDeclaredConstructor` ищет среди всех его конструкторов.

```java
class Parent {
    public String parentField;
    private String parentPrivate;
}

class Child extends Parent {
    private String childField;
}

Class<?> cls = Child.class;

cls.getField("parentField");          // OK — public из Parent
cls.getDeclaredField("childField");   // OK — private в Child
cls.getField("childField");           // NoSuchFieldException — не public
cls.getDeclaredField("parentPrivate"); // NoSuchFieldException — не в Child
```

**Подводный камень.** `getDeclaredField` не видит унаследованные приватные поля — поэтому, чтобы добраться до приватного поля родителя, нужно подниматься по иерархии: в цикле вызывать `getSuperclass()` и на каждом уровне пробовать `getDeclaredField`. Именно так делают утилиты вроде Spring `ReflectionUtils.findField`.

Если `Parent` известен, достаточно `Parent.class.getDeclaredField("parentPrivate")`. Выбранный `Field` хранит объявляющий тип в `getDeclaringClass()`. Если `Child` скроет публичное одноимённое поле `Parent` своим публичным полем, поиск `Child.class.getField(name)` выберет поле `Child`. Поиск по `Parent.class` позволяет явно получить другое поле, в том числе для чтения на экземпляре `Child`. [Class.getField, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Class.html#getField(java.lang.String)).

<a id="q6"></a>

## Q6. Как вызвать метод через рефлексию?

```text
Java 25, class path. public class Calculator в том же пакете объявляет
public int add(int a, int b) и public long add(long a, long b).
Первая перегрузка при a < 0 выбрасывает IllegalStateException("negative").
Вызывающий код находится в том же пакете и создаёт Calculator calc = new Calculator().
Как через Reflection API выбрать первую перегрузку и вызвать её для (5, 3)?
Вызовы для (5, 3), (-1, 3) и (5L, 3L) независимы и используют один найденный Method.
Чем отличаются их результаты?
```

`Class.getMethod` ищет публичный метод по имени и точному набору типов параметров. В примере `int.class` и `long.class` выбирают разные перегрузки. В условии фактический класс получателя совпадает с `Calculator`. Если заменить получатель экземпляром подкласса, который переопределяет `add(int, int)`, тот же `Method` вызовет переопределение. Динамическая диспетчеризация выбирает реализацию уже найденной сигнатуры.

```java
public class Calculator {
    public int add(int a, int b) {
        if (a < 0) throw new IllegalStateException("negative");
        return a + b;
    }

    public long add(long a, long b) {
        return a + b;
    }
}
```

Для `Calculator calc = new Calculator()` три независимые попытки через один найденный метод дадут разные результаты.

```java
Method add = Calculator.class.getMethod("add", int.class, int.class);
int result = (Integer) add.invoke(calc, 5, 3);  // 8
add.invoke(calc, -1, 3);                       // InvocationTargetException
add.invoke(calc, 5L, 3L);                      // IllegalArgumentException
```

У первой попытки результат примитивного метода упакован в `Integer`. Метод с `void` возвращает через API `null`. Для второй попытки `getCause()` даёт исходную `IllegalStateException("negative")`. Третья попытка до тела метода не доходит. При передаче `Long` потребовалось бы сужение до `int`. `IllegalAccessException` означает, что вызывающий код не имеет доступа к выбранному члену.

Если слой обёртки должен сохранить исключение целевого метода, причину можно пробросить явно. Такой помощник объявляет `throws Throwable` или обрабатывает конкретные типы на границе своего контракта.

```java
static Object call(Method method, Object target, Object[] args) throws Throwable {
    try {
        return method.invoke(target, args);
    } catch (InvocationTargetException e) {
        throw e.getCause();
    }
}
```

У метода `void addAll(String... values)` сигнатура поиска содержит `String[].class`. Чтобы `Method.invoke` получил ровно один фактический аргумент, передайте массив как `(Object) new String[]{"a", "b"}`. [Method.invoke, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/Method.html#invoke(java.lang.Object,java.lang.Object...)).

<a id="q7"></a>

## Q7. Как вызвать статический метод через рефлексию?

```text
Java 25, class path. public class MathUtils объявляет
public static int square(int n) { return n * n; }.
Method square уже найден по имени и int.class. Экземпляра MathUtils нет.
Как передать число 5 и что означает первый параметр Method.invoke?
```

Для статического метода обычно пишут `method.invoke(null, args)`. API игнорирует аргумент получателя и при ненулевом значении, но `null` яснее показывает, что экземпляр не нужен.

```java
public class MathUtils {
    public static int square(int n) { return n * n; }
}

Method method = MathUtils.class.getMethod("square", int.class);
int result = (int) method.invoke(null, 5);  // null вместо instance → статический метод
// result = 25
```

То есть `invoke(null, args)` читается как «вызвать без получателя» — а это и есть статический вызов.

Вызов статического метода инициализирует объявляющий класс, если тот ещё не был инициализирован. Эта стадия может дать `ExceptionInInitializerError`. При исключении из самого тела применяется `InvocationTargetException`, как в Q6. [Method.invoke, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/Method.html#invoke(java.lang.Object,java.lang.Object...)).

<a id="q8"></a>

## Q8. Как вызвать приватный метод через рефлексию?

```text
Java 25. В модуле demo.app публичный класс demo.internal.SecretService
объявляет private String generateToken(String userId). Вызывающий код
находится в другом верхнеуровневом классе модуля demo.app и имеет экземпляр
SecretService service. Как вызвать метод для "user-123"?
Что меняется, если вызывающий класс перенести в demo.tool, который читает
demo.app, а пакет demo.internal ему экспортирован и не открыт?
```

Метод ищут через `getDeclaredMethod`, который видит private-члены. Поиск возвращает описание метода. В этом примере вызывающий код находится в другом верхнеуровневом классе, поэтому для вызова нужно подавить проверку доступа. Код внутри того же верхнеуровневого класса, в том числе во вложенном классе, уже имеет доступ к его private-членам. [JLS 25 §6.6.1](https://docs.oracle.com/javase/specs/jls/se25/html/jls-6.html#jls-6.6.1). В показанном `demo.app` вызывающий код может подавить проверку, поскольку модуль тот же.

```java
public class SecretService {
    private String generateToken(String userId) {
        return UUID.randomUUID() + ":" + userId;
    }
}

SecretService service = new SecretService();

Method method = SecretService.class.getDeclaredMethod("generateToken", String.class);
method.setAccessible(true);  // нужно при вызове из чужого класса, если модуль разрешает
String token = (String) method.invoke(service, "user-123");
```

**Применение в тестировании.** Дёргать `private`-методы из тестов через рефлексию — почти всегда **запах дизайна**: если приватную логику хочется протестировать напрямую, обычно она просится быть выделенной в отдельный класс с публичным API. Тестировать стоит через публичный контракт. Исключение оправдано для legacy-кода, где полноценный рефакторинг слишком дорог.

Чтобы не писать рефлексию руками, в Spring-тестах используют хелпер: `ReflectionTestUtils.invokeMethod(bean, "privateMethod", args)`.

После переноса в `demo.tool` поиск по `getDeclaredMethod` по-прежнему находит объявление. Одного `exports demo.internal` достаточно для обычного обращения к доступному публичному API, но для показанного private-метода требуется `opens demo.internal to demo.tool` или эквивалентный `--add-opens demo.app/demo.internal=demo.tool`. Без открытия обычный `invoke` даёт `IllegalAccessException`, а попытка `setAccessible(true)` даёт `InaccessibleObjectException`. [AccessibleObject, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/AccessibleObject.html).

<a id="q9"></a>

## Q9. Как создать объект через рефлексию?

```text
Java 25, class path. public class Order объявляет public Order() и
public Order(String ref, BigDecimal amount) throws IOException.
Второй конструктор выбрасывает IOException, если сумма отрицательна.
Как создать Order с ref-001 и 99.99 через рефлексию? Что наблюдает
вызывающий код при сумме -1 и чем отличается Class.newInstance()?
```

`Constructor.newInstance` создаёт объект и запускает выбранный конструктор. Для публичного конструктора подходит `getConstructor`. `getDeclaredConstructor` найдёт и непубличный, но для вызова всё равно понадобится доступ.

```java
import java.io.IOException;
import java.math.BigDecimal;

public class Order {
    private final String ref;
    private final BigDecimal amount;

    public Order() {
        this.ref = "draft";
        this.amount = BigDecimal.ZERO;
    }

    public Order(String ref, BigDecimal amount) throws IOException {
        if (amount.signum() < 0) throw new IOException("negative amount");
        this.ref = ref;
        this.amount = amount;
    }
}
```

С доступом к публичному классу и импорте `java.lang.reflect.Constructor` вызов выглядит так.

```java
Order draft = Order.class.getConstructor().newInstance();
Constructor<Order> ctor = Order.class.getConstructor(String.class, BigDecimal.class);
Order order = ctor.newInstance("ref-001", new BigDecimal("99.99"));
```

При сумме `-1` вызывающий код получает `InvocationTargetException` с причиной `IOException("negative amount")`. Если конструктор с данной сигнатурой отсутствует, ошибка на этапе поиска имеет тип `NoSuchMethodException`. Попытка вызвать найденный конструктор абстрактного класса даёт `InstantiationException`. Несовместимые аргументы дают `IllegalArgumentException`, а недостаточный доступ даёт `IllegalAccessException`.

`Class.newInstance()` устарел с Java 9. Он вызывает только доступный конструктор без параметров и пробрасывает исключение конструктора напрямую, включая checked-исключения вне своего объявленного контракта. У `Constructor.newInstance` эти исключения находятся внутри `InvocationTargetException`. [Class.newInstance](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Class.html#newInstance()), [Constructor.newInstance](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/Constructor.html#newInstance(java.lang.Object...)).

**Применение.** Jakarta Persistence 3.2 требует от класса сущности публичного или защищённого конструктора без параметров. Доступ к состоянию может идти через поля или свойства в зависимости от стратегии маппинга. Десериализатор Jackson может использовать конструктор или фабрику с параметрами, например через `@JsonCreator`. [Jakarta Persistence §2.1](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2#the-entity-class), [Jackson Annotations](https://github.com/FasterXML/jackson-annotations#annotations-for-deserialization).

<a id="q10"></a>

## Q10. Как получить аннотации через рефлексию?

```text
Java 25. Три аннотации поставлены на Parent. @Tag имеет RUNTIME и @Inherited,
@Marker объявлена без @Retention, @Draft имеет SOURCE. Child extends Parent
и аннотаций не объявляет. Что вернут getAnnotation для каждого из этих типов
на Parent.class и Child.class? Что изменится при getDeclaredAnnotation?
```

Аннотации читаются через те же объекты рефлексии: `getAnnotation(Тип.class)` (одна конкретная), `getAnnotations()` (все, включая унаследованные с `@Inherited`) или `isAnnotationPresent(Тип.class)` (проверка наличия). Эти методы есть у `Class`, `Field`, `Method`, `Constructor` и `Parameter` — то есть аннотацию можно достать там, где она навешана.

```java
@Table(name = "orders")
@Entity
public class Order {
    @Column(name = "order_ref")
    @NotNull
    private String ref;

    @Transactional
    public void process() { }
}

Class<?> cls = Order.class;

// Аннотация на классе
Table table = cls.getAnnotation(Table.class);
String tableName = table.name();  // "orders"

// Все аннотации на классе
Annotation[] annotations = cls.getAnnotations();

// Аннотация на поле
Field ref = cls.getDeclaredField("ref");
Column column = ref.getAnnotation(Column.class);
String colName = column.name();  // "order_ref"

// Аннотация на методе
Method processMethod = cls.getDeclaredMethod("process");
Transactional tx = processMethod.getAnnotation(Transactional.class);

// Аннотации параметров метода
Method m = SomeClass.class.getMethod("doSomething", String.class);
Parameter[] params = m.getParameters();
for (Parameter p : params) {
    if (p.isAnnotationPresent(NotNull.class)) {
        // ...
    }
}
```

**Критически важно — `@Retention`.** Аннотация видна через рефлексию, только если она объявлена с `@Retention(RetentionPolicy.RUNTIME)`. Политика хранения определяет, до какого этапа аннотация «доживает»:

- `SOURCE` — только для компилятора/IDE (`@Override`, `@SuppressWarnings`), в `.class` не попадает;
- `CLASS` (по умолчанию) сохраняется в class-файле, а API рефлексии её не возвращает;
- `RUNTIME` — есть в байткоде и доступна в рантайме — только её можно прочитать рефлексией.

Поэтому все «рантайм-аннотации» фреймворков (`@Entity`, `@Autowired`, `@Test`) помечены `RUNTIME`. Если своя аннотация «не читается» рефлексией — первым делом проверьте `@Retention`.

На `Parent.class` и `Child.class` вызов `getAnnotation(Tag.class)` вернёт `Tag`. У `Child` она присутствует через суперкласс, поэтому `getDeclaredAnnotation(Tag.class)` там вернёт `null`. Для `Marker` и `Draft` оба способа дадут `null` на обоих классах. `@Inherited` действует на аннотации классов по цепочке суперклассов. Аннотация интерфейса и аннотация переопределённого метода таким способом не наследуются. Если тип повторяемый, для чтения отдельных экземпляров подходит `getAnnotationsByType`. Аннотацию на использовании типа, например `List<@NonNull String>`, ищут через `AnnotatedType` для соответствующего типа или аргумента. [AnnotatedElement, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/AnnotatedElement.html), [JLS §9.6.4](https://docs.oracle.com/javase/specs/jls/se25/html/jls-9.html#jls-9.6.4).

<a id="q11"></a>

## Q11. Как получить generic-тип параметра через рефлексию?

```text
Java 25. UserRepository объявляет поля List<String> names,
Map<String, List<Integer>> cache и List raw. Также есть обычный экземпляр
new ArrayList<String>() без анонимного подкласса. Откуда можно извлечь String
или List<Integer> через Reflection API и как проверить тип метаданных?
```

Кажется, что из-за `type erasure` параметры дженериков в рантайме недоступны — и для **значений** это правда: у `new ArrayList<String>()` в рантайме просто `ArrayList`. Но `erasure` стирает типы не везде. Объявления полей, сигнатуры методов и `extends`-связь суперкласса компилятор сохраняет в метаданных `.class` (атрибут `Signature`). Поэтому такие generic-типы можно прочитать — через `getGenericType()`/`getGenericSuperclass()` и каст к `ParameterizedType`, а затем `getActualTypeArguments()`:

```java
public class UserRepository {
    private List<String> names;
    private Map<String, List<Integer>> cache;
    private List raw;
}

// Получить generic-тип поля
Field namesField = UserRepository.class.getDeclaredField("names");
ParameterizedType type = (ParameterizedType) namesField.getGenericType();
Type elementType = type.getActualTypeArguments()[0];
// elementType = class java.lang.String

// Вложенный generic
Field cacheField = UserRepository.class.getDeclaredField("cache");
ParameterizedType cacheType = (ParameterizedType) cacheField.getGenericType();
Type valueType = cacheType.getActualTypeArguments()[1];
// valueType = java.util.List<java.lang.Integer>

// Через суперкласс (TypeReference trick)
abstract class TypeReference<T> {
    Type getType() { return ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0]; }
}
// Jackson использует именно это для new TypeReference<List<User>>() {}
```

Приведение к `ParameterizedType` подходит для показанных `names` и `cache`. Для `raw` метод `getGenericType()` вернёт `List.class`. В общем случае проверьте вид `Type` через `instanceof`. Например, у поля типа `T` будет `TypeVariable`, а у аргумента в `List<? extends Number>` будет `WildcardType`. `Method.getGenericParameterTypes()` читает объявленные типы параметров метода из тех же метаданных. У обычного экземпляра `new ArrayList<String>()` метод `getClass()` возвращает `ArrayList.class` без привязки `String` к этому экземпляру. Приём с анонимным подклассом работает потому, что его объявленный generic-суперкласс содержит конкретный аргумент. [Field.getGenericType](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/Field.html#getGenericType()), [JVMS §4.7.9](https://docs.oracle.com/javase/specs/jvms/se25/html/jvms-4.html#jvms-4.7.9).

<a id="q12"></a>

## Q12. Что такое `java.lang.reflect.Proxy` и как работает?

```text
Java 25, class path. public interface OrderService объявляет
String createOrder(String ref) throws IOException. Класс RealOrderService
реализует интерфейс и имеет дополнительный public void clearCache().
Клиенты должны получать OrderService с логированием вызовов и делегированием.
Какую роль играет обработчик и будет ли clearCache() методом прокси?
```

`Proxy.newProxyInstance` создаёт объект класса, реализующего переданные интерфейсы. Вызов метода интерфейса приходит к одному связанному с экземпляром `InvocationHandler`. Обработчик может делегировать реальному объекту, записывать события или сам вычислять результат.

```java
public interface OrderService {
    String createOrder(String ref) throws java.io.IOException;
}
```

При наличии `OrderService realOrderService` обработчик с делегированием можно собрать так. Импорты `InvocationHandler`, `InvocationTargetException` и `Proxy` берутся из `java.lang.reflect`.

```java
InvocationHandler handler = (proxy, method, callArgs) -> {
    System.out.println("Before: " + method.getName());
    try {
        Object result = method.invoke(realOrderService, callArgs);
        System.out.println("After: " + method.getName());
        return result;
    } catch (InvocationTargetException e) {
        throw e.getCause();
    }
};

OrderService proxy = (OrderService) Proxy.newProxyInstance(
    OrderService.class.getClassLoader(),
    new Class<?>[] { OrderService.class },
    handler
);
String id = proxy.createOrder("ref-001");
```

Вызов `createOrder` приходит в обработчик с объектом `Method` и аргументом `"ref-001"`. Метод реализации `clearCache` не входит в интерфейс и у прокси отсутствует. `equals`, `hashCode` и `toString` также диспетчеризуются обработчику. Если обработчик пробросит checked-исключение вне `throws` интерфейсного метода, клиент получит `UndeclaredThrowableException`. Разворачивание `InvocationTargetException` в примере позволяет объявленной `IOException` дойти до клиента как `IOException`. Для default-метода обработчик может явно делегировать к реализации интерфейса через `InvocationHandler.invokeDefault`, доступный с Java 16. [Proxy, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/Proxy.html), [InvocationHandler](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/InvocationHandler.html).

В обычном Spring AOP интерфейсный прокси даёт доступ через интерфейсы. При классовом проксировании CGLIB создаёт подкласс, поэтому `final`-класс исключает этот способ, а `final`-методы нельзя перехватить переопределением. Выбор зависит от конфигурации. В Spring Boot 3.5 автоконфигурация AOP по умолчанию выбирает классовые прокси. `spring.aop.proxy-target-class=false` позволяет выбрать JDK-прокси при подходящем интерфейсе. [Spring Framework 6.2.19, DefaultAopProxyFactory](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-aop/src/main/java/org/springframework/aop/framework/DefaultAopProxyFactory.java), [Spring Boot 3.5, AOP](https://docs.spring.io/spring-boot/3.5/reference/features/aop.html).

<a id="q13"></a>

## Q13. Каковы недостатки и ограничения рефлексии?

```text
Сервис переносит участок с JDK 17 на JDK 25. Один вариант ищет Method
по строковому имени на каждый запрос, второй переиспользует найденный Method.
Оба выполняют одну операцию над одинаковыми данными. Замеров ещё нет.
Какие свойства можно вывести из кода и что нужно измерить отдельно?
```

Рефлексия переносит часть проверок с компиляции на выполнение. Строковое имя метода может устареть после переименования, а несовпадение параметров обнаружится лишь при поиске или вызове. `Method.invoke` выполняет проверки доступа и преобразования аргументов. Точная цена зависит от JDK, формы вызова и разогрева, поэтому для горячего участка нужен замер, а не фиксированный коэффициент замедления.

Поиск `Method` или `Field` при каждом вызове добавляет лишнюю работу. Инфраструктурный код обычно переиспользует найденные метаданные, если его жизненный цикл это позволяет. В native image динамическое обнаружение классов и членов может потребовать конфигурации или поддержки сборочного инструмента.

Во втором варианте исчезает повторный поиск по имени. Фактический выигрыш зависит от точки вызова и реализации JDK. Начиная с JDK 18 OpenJDK реализует core reflection через method handles. JEP 416 отдельно отмечает случаи, когда JIT может считать `Method`, `Constructor` или `Field` константой, и случаи, когда объект берётся из изменяемой переменной или массива. Результаты замера для этих форм различаются. Для сравнения измерьте поиск отдельно от вызова и сравнивайте варианты на целевой JDK с прогревом и одинаковым телом метода. При долгоживущем кеше учитывайте, что сильные ссылки на метаданные могут удерживать загрузчик плагина. [JEP 416](https://openjdk.org/jeps/416), [GraalVM Native Image для JDK 25](https://www.graalvm.org/jdk25/reference-manual/native-image/metadata/).

<a id="q14"></a>

## Q14. Что такое `setAccessible(true)` и какие есть риски?

```text
Java 25, module path. module demo.domain { exports demo.model; }
module demo.tool { requires demo.domain; }
Публичный User из demo.model объявляет поля экземпляра private String name
и public int age. Получатель для каждой проверки: User user = new User().
Код demo.tool сам получает свежий Field для каждой попытки. Подавление
проверок доступа у каждого Field исходно выключено. Дополнительных флагов JVM нет.
Для каждого поля независимо проверьте прямую запись, setAccessible(true)
с последующей записью при успехе и trySetAccessible() с записью при true.
Значения для записи: "Alice" в name и 31 в age.
Как изменятся эти попытки для name в отдельном запуске, если в demo.domain
добавить opens demo.model to demo.tool?
```

`setAccessible(true)` включает подавление Java-проверок доступа для конкретного отражённого объекта, если модульные правила это позволяют. В сценарии на Java 25 публичный `User.age` доступен из `demo.tool` через экспорт пакета, поэтому `Field.setInt(user, 31)` работает без подавления проверки. Для этого публичного поля `setAccessible(true)` также допустим, а `trySetAccessible()` вернёт `true`.

Для `User.name` при одном `exports` результаты независимых попыток различаются.

- Поиск через `getDeclaredField("name")` возвращает метаданные.
- Чтение или запись без подавления проверки даёт `IllegalAccessException`.
- `setAccessible(true)` бросает `InaccessibleObjectException`, а `trySetAccessible()` возвращает `false`.
- После добавления `opens demo.model to demo.tool` к `demo.domain` или запуска с `--add-opens demo.domain/demo.model=demo.tool` можно открыть доступ и записать `name`. `exports` можно оставить для исходного публичного API.

```java
Field name = User.class.getDeclaredField("name");
if (name.trySetAccessible()) {
    name.set(user, "Alice");
}
```

Проверка в листинге начинает с заново полученного `Field`. После добавления `opens` вызов `trySetAccessible()` возвращает `true`, и запись выполняется. Отдельная прямая запись через свежий `Field` по-прежнему даёт `IllegalAccessException`. Открытый пакет позволяет подавить проверку доступа, и это состояние относится к конкретному объекту `Field`.

Модульные правила действуют с Java 9. Для JDK 17 JEP 403 убрал возможность открыть внутренние пакеты JDK массово через `--illegal-access`. Точечное открытие пакета по-прежнему возможно. При выборе `opens` учитывайте, какой модуль реально выполняет вызов и какие внутренние детали вы открываете.

В Java 25 флаг подавления проверки не даёт разрешения записывать `static final`, `final`-поля record и скрытых классов. Изменяемость обычных экземплярных `final` имеет отдельные ограничения и не предназначена для обновления уже опубликованного состояния. В JDK 26 JEP 500 вводит дополнительные ограничения для записи таких полей через deep reflection. В режиме JDK 26 по умолчанию (`warn`) запись в подходящее экземплярное `final`-поле может выполниться с предупреждением, если прочие проверки пройдены. Для разрешённой мутации вызывающему модулю нужна отдельная возможность записи в `final`-поля. [Mutation methods, Java SE 26](https://docs.oracle.com/en/java/javase/26/docs/api/java.base/java/lang/reflect/doc-files/MutationMethods.html).

[AccessibleObject.setAccessible, Java SE 25](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/AccessibleObject.html#setAccessible(boolean)), [Field.set](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/Field.html#set(java.lang.Object,java.lang.Object)), [JEP 403](https://openjdk.org/jeps/403), [JEP 500](https://openjdk.org/jeps/500).

<a id="q15"></a>

## Q15. Как рефлексия используется в Java-фреймворках?

```text
Spring Framework 6.2.19, JVM. Контейнер создаёт экземпляры prototype-бина
с полем @Autowired. Два экземпляра получают зависимость. В соседнем классе
геттер сгенерирован Lombok при сборке. Какие действия относятся к рефлексии?
Что можно переиспользовать между двумя созданиями экземпляра?
```

Spring, Hibernate и другие фреймворки находят аннотации, конструкторы, поля и методы, затем связывают их с конфигурацией, внедрением зависимостей или маппингом. Часть найденных метаданных кешируется, но момент поиска и срок жизни кеша зависят от конкретной подсистемы. Нельзя обобщать это до правила «вся рефлексия происходит один раз при старте».

`Lombok` изменяет результат компиляции и не служит примером рефлективного вызова в работающем приложении. `MapStruct` тоже генерирует код при сборке.

В Spring Framework 6.2.19 `AutowiredAnnotationBeanPostProcessor` хранит `InjectionMetadata`, в обычном сценарии по имени бина. При создании экземпляра Spring может повторно использовать найденное поле и сохранённые данные для разрешения зависимости. На обычном пути обработки бина `AutowiredFieldElement.inject` при ненулевом `value` вызывает `ReflectionUtils.makeAccessible(field)`, затем `field.set(bean, value)`. Для двух экземпляров `prototype` это две записи с разными получателями `bean`, даже если значение является ссылкой на один singleton. У `prototype` внедрение может происходить по запросу после старта. Генерация геттера Lombok относится к сборке. [AutowiredAnnotationBeanPostProcessor, исходник 6.2.19](https://github.com/spring-projects/spring-framework/blob/v6.2.19/spring-beans/src/main/java/org/springframework/beans/factory/annotation/AutowiredAnnotationBeanPostProcessor.java), [Lombok, Getter/Setter](https://projectlombok.org/features/GetterSetter).

<a id="q16"></a>

## Q16. Что такое `MethodHandle` и чем он лучше рефлексии?

```text
Java 25. lookup.findVirtual(String.class, "substring",
    MethodType.methodType(String.class, int.class, int.class))
вернул handle h. Каждый вызов рассматривается отдельно.
String a = (String) h.invokeExact("Hello", 0, 3);
Object b = h.invokeExact("Hello", 0, 3);
Object c = h.invoke("Hello", 0, 3);
Что произойдёт в каждом случае? Когда проверяется доступ к целевому методу?
```

`MethodHandle` из `java.lang.invoke` представляет динамически найденную операцию с определённым `MethodType`. `MethodHandles.Lookup` проверяет право доступа при создании handle. При последующем вызове право доступа к самой цели повторно не проверяется; `invokeExact` требует точного совпадения сигнатуры, а `invoke` допускает адаптацию типов.

```java
MethodHandles.Lookup lookup = MethodHandles.lookup();
MethodHandle substring = lookup.findVirtual(
    String.class,
    "substring",
    MethodType.methodType(String.class, int.class, int.class)
);
String a = (String) substring.invokeExact("Hello", 0, 3);
Object c = substring.invoke("Hello", 0, 3);
```

JVM может оптимизировать повторяющийся вызов handle, но преимущество по времени не гарантировано во всяком сценарии. Для выбора между `Method.invoke` и `MethodHandle` полезны профиль и измерение на целевой JDK. Родственный `VarHandle` работает с полями и массивами и задаёт режимы памяти, включая `volatile` и атомарные операции.

У handle тип `(String, int, int)String`. Первый `String` в списке параметров является получателем виртуального вызова. Вызов с результатом `(String)` возвращает `"Hel"`. В независимой строке `Object b = h.invokeExact("Hello", 0, 3)` статический тип результата в точке вызова равен `Object`, поэтому JVM бросит `WrongMethodTypeException`. `invoke` в третьей строке адаптирует возвращаемое значение до `Object` и вернёт `"Hel"`. Исключение из тела цели проходит напрямую.

`MethodHandle` доступен с Java 7. `privateLookupIn` из Java 9 при переходе между модулями требует подходящего исходного `Lookup` и одновременно читабельности целевого модуля и открытого целевого пакета. Уже созданный handle можно передать как возможность вызвать цель, поэтому получателя такого handle выбирают с учётом доверия. `VarHandle` доступен с Java 9. [MethodHandle](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/invoke/MethodHandle.html), [MethodHandles.privateLookupIn](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/invoke/MethodHandles.html#privateLookupIn(java.lang.Class,java.lang.invoke.MethodHandles.Lookup)), [VarHandle](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/invoke/VarHandle.html).

## See also

- [Java Core](java-core-interview.md) — ClassLoader, class loading mechanism
- [Java Initialization](java-initialization-interview.md) — `<clinit>`, `Class.forName()` инициализирует класс
- [Java Generics](java-generics-interview.md) — type erasure и как его обойти через `ParameterizedType`
- [Java Concurrency](java-concurrency-interview.md) — MethodHandle как thread-safe механизм вызова
- [Spring AOP](../../frameworks/spring/spring-aop-interview.md) — JDK Dynamic Proxy через `java.lang.reflect.Proxy`
- [Spring Framework](../../frameworks/spring/spring-framework-interview.md) — DI через рефлексию, BeanFactory, @Autowired
- [Spring Data JPA](../../frameworks/spring/spring-data-jpa-interview.md) — Hibernate использует рефлексию для маппинга Entity
- [Jackson](java-jackson-interview.md) — ObjectMapper использует рефлексию для сериализации
- [JVM](../../jvm/jvm-interview.md) — classloading, bytecode, invokedynamic, MethodHandle как JVM-уровень
