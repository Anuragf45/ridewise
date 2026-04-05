# RideWise – Object Relationships

## Relationship Table

| From          | To                  | Type        | Explanation                                                                 |
|---------------|---------------------|-------------|-----------------------------------------------------------------------------|
| Rider         | Ride                | Association | A rider participates in a ride but exists independently of it               |
| Driver        | Ride                | Association | A driver is assigned to a ride but exists independently of it               |
| Ride          | FareReceipt         | Composition | FareReceipt is created by and belongs exclusively to a Ride                 |
| RideService   | RideMatchingStrategy| Composition | RideService owns and delegates to a strategy; strategy has no life outside  |
| RideService   | FareStrategy        | Composition | Same as above — strategy is held and used by RideService                    |
| RideService   | DriverService       | Dependency  | RideService calls DriverService to query available drivers                  |

## Composition vs Association – Why It Matters

### Association (Rider → Ride, Driver → Ride)
- `Rider` and `Driver` objects are registered independently via their own services.
- A `Ride` holds **references** to them, but does not create or destroy them.
- If a ride is cancelled, the Rider and Driver continue to exist in their registries.

### Composition (Ride → FareReceipt)
- `FareReceipt` is created **inside** `RideService.completeRide()` and stored on the `Ride`.
- It makes no sense for a `FareReceipt` to exist without a completed `Ride`.
- The `Ride` owns the lifecycle of its receipt.

### Composition (RideService → Strategies)
- `RideMatchingStrategy` and `FareStrategy` are held by `RideService`.
- They can be swapped at runtime (`setMatchingStrategy`, `setFareStrategy`).
- This is the **Strategy Pattern**: behaviour is composed in, not inherited.

## UML-Style Summary

```
RiderService ──manages──► [Rider] ──────────────────┐
                                                    ▼ (association)
DriverService ──manages──► [Driver] ──────────────► [Ride] ──composes──► [FareReceipt]
                                                    ▲
RideService ──orchestrates──────────────────────────┘
    │
    ├──composes──► RideMatchingStrategy (NearestDriver | LeastActive)
    └──composes──► FareStrategy         (Default | PeakHour)
```
