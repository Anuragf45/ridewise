# RideWise – Console-Based Ride-Sharing System

A Low-Level Design (LLD) demonstration project built in Java, showcasing:

- **Strategy Pattern** – Pluggable ride matching and fare calculation
- **Composition over Inheritance** – No inheritance chains; behaviour composed via interfaces
- **SOLID Principles** – Each class has one responsibility, open for extension
- **Law of Demeter** – Services only talk to their direct collaborators

## Project Structure

```
src/com/airtribe/ridewise/
├── Main.java              # Entry point with 4 demo scenarios
├── model/                 # Domain entities
├── strategy/              # Pluggable algorithms (matching + fare)
├── service/               # Business logic services
├── exception/             # Custom exceptions
└── util/                  # ID generation utility
docs/
├── Requirements.md
├── Class_Model.md
├── Object_Relationships.md
└── SOLID_Reflection.md
```

## How to Run

### Compile
```bash
javac -d out $(find src -name "*.java")
```

### Run
```bash
java -cp out com.airtribe.ridewise.Main
```

## Demo Scenarios

1. **Nearest Driver + Default Fare** – Alice books a ride, closest driver is assigned, fare at ₹10/km
2. **Least Active + Peak Hour Fare** – Bob books with strategies swapped at runtime (1.5x surge)
3. **Ride Cancellation** – Charlie books and cancels; driver freed correctly
4. **No Drivers Available** – `NoDriverAvailableException` thrown when all drivers are busy

## Strategies

| Strategy               | Logic                                      |
|------------------------|--------------------------------------------|
| NearestDriverStrategy  | Picks driver with minimum Euclidean distance to pickup |
| LeastActiveDriverStrategy | Picks driver with fewest completed rides |
| DefaultFareStrategy    | ₹20 base + ₹10 per km                    |
| PeakHourFareStrategy   | 1.5× multiplier on DefaultFare            |
