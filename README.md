# Vehicle Rental System (Java Console App)

A console-based vehicle rental system supporting 2-wheelers (Bike, Scooty,
Electric Scooty) and 4-wheelers (Car). Built to demonstrate all core OOP
pillars: **Abstraction, Inheritance, Polymorphism, Encapsulation, Interfaces,
and Exception Handling.**

## How to compile & run

```bash
javac *.java
java Main
```

No external libraries or database needed — everything runs from the console
using in-memory `ArrayList` / `HashMap` collections.

## Class Overview & Member Mapping

| File(s) | Concept demonstrated | Suggested owner |
|---|---|---|
| `Vehicle.java` | Abstract class, abstraction, encapsulation | Member 1 |
| `TwoWheeler.java`, `FourWheeler.java`, `Bike.java`, `Scooty.java`, `Car.java` | Inheritance hierarchy | Member 1 |
| `Rentable.java`, `Chargeable.java`, `ElectricScooty.java` | Interfaces, multiple interface implementation, polymorphism | Member 2 |
| `Customer.java`, `Admin.java` | Encapsulation, user roles | Member 3 |
| `RentalTransaction.java`, `RentalSystem.java` | Collections (ArrayList/HashMap), business logic, billing | Member 4 |
| `VehicleNotAvailableException.java`, `InvalidCustomerException.java`, `Main.java` | Custom exceptions, console menu, integration | Member 5 |

## Menu Options

1. Register Customer
2. View Available Vehicles
3. View All Vehicles (with status)
4. Rent a Vehicle
5. Return a Vehicle
6. View All Transactions / Bills
7. [Admin] Add Vehicle
8. [Admin] Remove Vehicle
9. Charge an Electric Scooty
0. Exit

## Sample Flow to Try

1. Choose `1` → register a customer, note the generated Customer ID (e.g. `CUS001`).
2. Choose `2` → see available vehicles and their IDs (e.g. `E01`).
3. Choose `4` → enter your Customer ID, the Vehicle ID, and hours → get instant billing.
4. Try renting the same vehicle again → you'll see `VehicleNotAvailableException` handled gracefully.
5. Choose `5` → return the vehicle, see the final bill again.
6. Choose `6` → view the full transaction history.

## Extending This Project (next steps for your team)

- Persist data to a file or database (currently in-memory only — resets on exit)
- Add a `discount` or `loyalty points` field to `Customer`
- Add date-based booking instead of just hour counts
- Split into packages (`model`, `service`, `exception`) for larger-scale structure
- Add JUnit tests for `RentalSystem` methods
