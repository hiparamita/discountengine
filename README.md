# Discount Engine

Checklist
- [x] Add a project overview
- [x] Document prerequisites (Java + Maven)
- [x] Show how to build and run tests
- [x] Provide example usage and expected results
- [x] Note small implementation details (API name and behavior)

Overview

A tiny Java project that applies discounts to a shopping cart. Items are represented by the `com.example.model.Item` record. Discounts are applied in two steps:
1. Percentage discount (applied first)
2. Flat amount discount (applied after percentage)

The main processing class is `com.example.DiscountEngine` which takes a `List<Item>` and exposes a method to apply discounts and return the transformed list.

Prerequisites

- JDK 17 or later (this project uses Java records)
- Apache Maven 3.6+ (for build and tests)

Build

From the repository root (where `pom.xml` lives) run:

```cmd
mvn -v
mvn clean package
```

Run tests

```cmd
mvn test
```

Project structure (important files)

- `src/main/java/com/example/DiscountEngine.java` - discount logic
- `src/main/java/com/example/Main.java` - small program entrypoint
- `src/main/java/com/example/model/Item.java` - item record (category, price)
- `src/test/java/DiscountEngineTest.java` - unit tests

API / Usage

The `DiscountEngine` is constructed with a cart (list of items):

```java
List<Item> cart = List.of(new Item("Electronics", 100), new Item("Clothing", 50));
DiscountEngine engine = new DiscountEngine(cart);
```

To apply a percentage then a flat discount call the engine's processing method. NOTE: the current codebase has a misspelled method name `orocessDiscounts` (typo) — call this exact name unless you rename the method in code.

Example (current API name):

```java
List<Item> discounted = engine.orocessDiscounts(20, 5); // 20% then -$5
```

Discount calculation example

- Electronics at $100 with 20% then $5 flat:
  - percentage: 100 * (1 - 0.20) = 80
  - flat: 80 - 5 = 75
  - resulting price = 75

Edge cases and behavior notes

- Items with non-positive prices are filtered out (validator)
- Empty category strings are filtered out
- Flat discounts will not reduce price below zero (uses `Math.max(0, ...)`)
- Percentage discount is applied first, then flat discount (this matters for expected amounts)

Testing notes

- The bundled unit test (`DiscountEngineTest`) currently prints results and does not assert outcomes; add `assertEquals` checks to validate expected prices (for example, verify Electronics becomes 75 for 20% + $5 flat).

Running the sample program

After `mvn clean package`, you can run the small `Main` class (if it prints or demonstrates behavior) with:

```cmd
java -cp target\classes com.example.Main
```

If you prefer to run via Maven (requires the exec plugin to be configured), you can run:

```cmd
mvn -Dexec.mainClass="com.example.Main" exec:java
```

