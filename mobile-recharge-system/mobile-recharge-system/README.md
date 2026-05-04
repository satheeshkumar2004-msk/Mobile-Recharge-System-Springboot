# Mobile Recharge System — Spring Boot REST API

Converted from a console-based Java app to a full Spring Boot REST API with JPA persistence and HTML frontend.
**All original business logic is preserved exactly.**

---

## 🏗️ Project Structure

```
mobile-recharge-system/
├── pom.xml
└── src/main/
    ├── java/com/phonemanagement/
    │   ├── MobileRechargeApplication.java      ← Spring Boot entry point
    │   ├── model/
    │   │   ├── User.java                        ← JPA Entity (same fields as original)
    │   │   └── Recharge.java                    ← JPA Entity (same fields as original)
    │   ├── repository/
    │   │   ├── UserRepository.java              ← Replaces FileHandler user logic
    │   │   └── RechargeRepository.java          ← Replaces FileHandler recharge logic
    │   ├── service/
    │   │   └── RechargeService.java                ← All original logic preserved
    │   ├── controller/
    │   │   ├── UserController.java              ← REST endpoints for users
    │   │   └── RechargeController.java          ← REST endpoints for recharges
    │   └── exception/
    │       ├── UserNotFoundException.java
    │       ├── DuplicatePhoneNumberException.java
    │       ├── InvalidRechargeAmountException.java
    │       └── GlobalExceptionHandler.java      ← @RestControllerAdvice
    └── resources/
        ├── application.properties
        └── static/
            └── index.html                       ← Full HTML frontend
```

---

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven 3.8+

### Run
```bash
mvn spring-boot:run
```

- **App URL:** http://localhost:8080
- **H2 Console:** http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:mobilerechargedb`
  - User: `sa` | Password: *(empty)*

---

## 🔌 REST API Reference

### Users

| Original Menu  | Method | Endpoint                   | Description          |
|---------------|--------|----------------------------|----------------------|
| Option 1      | POST   | `/api/users`               | Add new user         |
| Option 2      | GET    | `/api/users`               | View all users       |
| Option 3      | GET    | `/api/users/{phoneNumber}` | Search user by phone |

#### POST /api/users
```json
{
  "name": "Satheesh",
  "phoneNumber": "9876543210",
  "balance": 500.0
}
```

### Recharges

| Original Menu  | Method | Endpoint                          | Description              |
|---------------|--------|-----------------------------------|--------------------------|
| Option 4      | POST   | `/api/recharges`                  | Perform recharge         |
| Option 5      | GET    | `/api/recharges`                  | View all recharge history|
| Option 6      | GET    | `/api/recharges/user/{phone}`     | View user's history      |

#### POST /api/recharges
```json
{
  "phoneNumber": "9876543210",
  "amount": 199.0
}
```

---

## ⚠️ Exception Handling

All errors return structured JSON:
```json
{
  "timestamp": "2026-05-02 16:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "User not found for: 9999999999"
}
```

| Exception                      | HTTP Status | Trigger                         |
|-------------------------------|-------------|----------------------------------|
| `UserNotFoundException`        | 404         | Phone/ID not found               |
| `DuplicatePhoneNumberException`| 409         | Phone already registered         |
| `InvalidRechargeAmountException`| 400        | Amount ≤ 0                       |
| Validation errors              | 400         | Missing/invalid request fields   |
| Unexpected errors              | 500         | Any unhandled exception          |

---

## 🔄 What Changed vs Original

| Original                  | Spring Boot Version                          |
|--------------------------|----------------------------------------------|
| `FileHandler` (txt files)| JPA Repositories + H2 database               |
| `Scanner` input           | REST API JSON request body                   |
| `System.out.println`     | JSON HTTP responses                          |
| `if (user == null)`      | `UserNotFoundException` (proper exception)   |
| Console menu (Main.java) | HTML frontend with fetch API calls           |
| In-memory `userMap`      | Database query via `findByPhoneNumber()`     |

**All business logic in `RechargeService.java` is identical to the original.**

---

## 🛢️ Switch to MySQL (Production)

In `application.properties`, replace H2 config with:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mobilerechargedb
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

And add MySQL dependency to `pom.xml`:
```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```
