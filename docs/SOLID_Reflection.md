# RideWise – SOLID Principles Reflection

## S – Single Responsibility Principle

Every class has exactly one reason to change:

| Class              | Single Responsibility                              |
|--------------------|----------------------------------------------------|
| `Rider`            | Holds rider identity and location                  |
| `Driver`           | Holds driver identity, location, and availability  |
| `Ride`             | Models ride state and lifecycle transitions        |
| `FareReceipt`      | Represents an immutable fare calculation result    |
| `RiderService`     | Manages rider registration and lookup              |
| `DriverService`    | Manages driver registration and availability       |
| `RideService`      | Orchestrates the ride lifecycle                    |
| `NearestDriverStrategy` | Encapsulates nearest-driver matching logic    |
| `DefaultFareStrategy`   | Encapsulates standard fare calculation         |
| `IdGenerator`      | Generates unique IDs for domain objects            |

**Violation avoided:** We did NOT put fare logic inside `Ride`, or matching logic inside `Driver`.

---

## O – Open/Closed Principle

> Open for extension, closed for modification.

- `RideMatchingStrategy` and `FareStrategy` are interfaces.
- Adding a new matching algorithm (e.g., `HighestRatedDriverStrategy`) requires **zero changes** to `RideService`.
- Similarly, a `NightSurgeFareStrategy` can be added without touching any existing code.
- `RideService.setMatchingStrategy()` allows runtime strategy swaps without modifying the class.

---

## L – Liskov Substitution Principle

- Any implementation of `RideMatchingStrategy` can replace another without breaking `RideService`.
- `NearestDriverStrategy` and `LeastActiveDriverStrategy` are fully interchangeable.
- Same applies to `FareStrategy` implementations.

---

## I – Interface Segregation Principle

- `RideMatchingStrategy` exposes only `matchDriver()` — nothing else.
- `FareStrategy` exposes only `calculateFare()` — nothing else.
- Implementors are not forced to implement methods they don't need.

**Violation avoided:** We did NOT create one fat `StrategyInterface` with both matching and fare methods.

---

## D – Dependency Inversion Principle

- `RideService` depends on **abstractions** (`RideMatchingStrategy`, `FareStrategy`), not concrete classes.
- Concrete strategies (`NearestDriverStrategy`, `DefaultFareStrategy`) are injected via the constructor.
- This means `RideService` can work with any future strategy without recompilation.

```java
// Constructor injection — depends on interface, not implementation
public RideService(DriverService driverService,
                   RideMatchingStrategy matchingStrategy,  // abstraction
                   FareStrategy fareStrategy) {            // abstraction
```

---

## Additional Design Principles

### Composition over Inheritance
- No `extends` chains anywhere in the codebase.
- Behaviour (matching, pricing) is **composed** into `RideService` via strategy interfaces.
- `Ride` **composes** `FareReceipt` rather than extending some base class.

### Law of Demeter
- `RideService` only talks directly to `DriverService`, `Ride`, `Driver`, and strategies.
- It does not chain like `ride.getRider().getWallet().deduct()`.
- Each method only calls methods on objects it directly holds.

### Low Coupling / High Cohesion
- Services are isolated: `RiderService` has no knowledge of `DriverService` or `RideService`.
- Each package (`model`, `strategy`, `service`, `exception`, `util`) is cohesive and self-contained.
