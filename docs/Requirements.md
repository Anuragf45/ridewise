# RideWise – Requirements

## Functional Requirements

1. **Rider Registration** – Register a rider with name and location.
2. **Driver Registration** – Register a driver with name and location.
3. **Ride Booking** – A rider can request a ride from a pickup to a drop location.
4. **Driver Matching** – System selects an available driver using a pluggable strategy.
5. **Ride Lifecycle** – Rides progress through: REQUESTED → DRIVER_ASSIGNED → IN_PROGRESS → COMPLETED (or CANCELLED).
6. **Fare Calculation** – Fare is calculated at ride completion using a pluggable strategy.
7. **Ride Cancellation** – A ride can be cancelled before completion; the driver is freed.
8. **No Driver Handling** – System throws `NoDriverAvailableException` if no drivers are free.

## Non-Functional Requirements

1. Strategies must be swappable at runtime without changing core logic.
2. Code must follow SOLID principles throughout.
3. Composition over inheritance must be preferred.
4. System should be easily extensible (new strategies, fare types, etc.).
