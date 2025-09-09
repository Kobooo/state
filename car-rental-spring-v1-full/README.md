
# Car Rental - Spring Boot (API v1)

In-memory Car Rental API with versioned base path `/api/v1`.

## Build & Run
```bash
mvn spring-boot:run
# or
mvn clean package
java -jar target/car-rental-spring-0.0.1-SNAPSHOT.jar
```

## API (v1)
- `GET /api/v1/availability?type=SEDAN&start=2025-01-01T10:00:00&days=3`
- `POST /api/v1/reservations`
  ```json
  {
    "carType": "SEDAN",
    "start": "2025-01-01T10:00:00",
    "days": 3,
    "customer": "Alice"
  }
  ```
- `GET /api/v1/reservations` (optional `type=SEDAN`)
- `DELETE /api/v1/reservations/{id}`

## Notes
- End time is **exclusive**; back-to-back reservations are allowed.
- Inventory defaults: SEDAN=2, SUV=1, VAN=1 (see `RentalService`).

## Tests
Run unit tests:
```bash
mvn -q -Dtest=RentalServiceTest test
```
