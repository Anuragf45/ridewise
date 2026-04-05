# RideWise – Class Model

## Package Structure

```
src/com/airtribe/ridewise/
├── Main.java                          # Entry point & demo
├── model/
│   ├── Rider.java                     # Rider entity
│   ├── Driver.java                    # Driver entity
│   ├── Ride.java                      # Ride entity (composes FareReceipt)
│   ├── FareReceipt.java               # Immutable receipt (owned by Ride)
│   └── RideStatus.java                # Enum: REQUESTED → COMPLETED/CANCELLED
├── strategy/
│   ├── RideMatchingStrategy.java      # Interface for driver matching
│   ├── NearestDriverStrategy.java     # Match by Euclidean distance
│   ├── LeastActiveDriverStrategy.java # Match by fewest completed rides
│   ├── FareStrategy.java              # Interface for fare calculation
│   ├── DefaultFareStrategy.java       # ₹20 base + ₹10/km
│   └── PeakHourFareStrategy.java      # 1.5x multiplier on default
├── service/
│   ├── RiderService.java              # Manages rider registry
│   ├── DriverService.java             # Manages driver registry & availability
│   └── RideService.java               # Orchestrates ride lifecycle + strategies
├── exception/
│   └── NoDriverAvailableException.java
└── util/
    └── IdGenerator.java               # Thread-safe ID generation
```

## Key Classes

### Rider
| Field       | Type   | Description              |
|-------------|--------|--------------------------|
| riderId     | String | Unique ID (RIDER-N)      |
| name        | String | Rider's name             |
| locationX/Y | double | Current coordinates      |

### Driver
| Field               | Type    | Description                   |
|---------------------|---------|-------------------------------|
| driverId            | String  | Unique ID (DRIVER-N)          |
| name                | String  | Driver's name                 |
| locationX/Y         | double  | Current coordinates           |
| available           | boolean | Whether driver can be matched |
| totalRidesCompleted | int     | Used by LeastActiveStrategy   |

### Ride
| Field       | Type        | Description                        |
|-------------|-------------|------------------------------------|
| rideId      | String      | Unique ID (RIDE-N)                 |
| rider       | Rider       | Associated rider (Association)     |
| driver      | Driver      | Assigned driver (Association)      |
| pickupX/Y   | double      | Pickup coordinates                 |
| dropX/Y     | double      | Drop coordinates                   |
| status      | RideStatus  | Current lifecycle status           |
| fareReceipt | FareReceipt | Created at completion (Composition)|

### FareReceipt
Immutable value object created at ride completion.

| Field       | Type   | Description               |
|-------------|--------|---------------------------|
| rideId      | String | Parent ride ID            |
| distanceKm  | double | Euclidean trip distance   |
| baseFare    | double | Fixed base fare           |
| totalFare   | double | Final charge to rider     |
| fareType    | String | Strategy label            |

## Strategy Interfaces

### RideMatchingStrategy
```java
Optional<Driver> matchDriver(Ride ride, List<Driver> availableDrivers);
```
Implementations: `NearestDriverStrategy`, `LeastActiveDriverStrategy`

### FareStrategy
```java
FareReceipt calculateFare(Ride ride);
```
Implementations: `DefaultFareStrategy`, `PeakHourFareStrategy`
