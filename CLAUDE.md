# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Run the application (requires PostgreSQL running)
./mvnw spring-boot:run          # Linux/Mac
mvnw.cmd spring-boot:run        # Windows

# Run tests (requires PostgreSQL running)
./mvnw test

# Build JAR without running tests
./mvnw package -DskipTests

# Run all tests including integration
./mvnw verify
```

## Tech Stack

- **Spring Boot 4.1.0** + **Java 17**
- **Spring Data JPA** + **Hibernate** — ORM, `ddl-auto=update` (schema auto-managed)
- **PostgreSQL** — database at `localhost:5432/paintshop`
- **Spring Security** — form-based login with BCrypt passwords, role-based access
- **Thymeleaf** — server-side templates (UI is in Russian)

## Architecture

Standard Spring MVC — no service layer yet; controllers call repositories directly.

```
src/main/java/com/paintshop/paint_shop_cms/
  config/
    SecurityConfig.java           # Form login → /orders on success, BCrypt bean
    CustomUserDetailsService.java # Loads user by username field (not login field)
    DataInitializer.java          # Seeds admin user on first startup
  controller/
    AuthController.java           # GET /login
    CustomerController.java       # CRUD for customers
  model/                          # JPA entities: Customer, Order, User
  repository/                     # Spring Data JPA interfaces

src/main/resources/
  application.properties          # DB connection, JPA config
  templates/                      # Thymeleaf HTML (login, customers, customer-form)
```

**When adding a new domain feature:** create the entity → repository → controller → Thymeleaf templates. Mirror the CustomerController pattern.

## Database

Config in `application.properties` (not `.env`):
- URL: `jdbc:postgresql://localhost:5432/paintshop`
- Username: `postgres` / Password: `secret123`

`DataInitializer` seeds a default admin on first run: **username** `admin`, **password** `admin123`, **role** `ADMIN`.

## Key Conventions

- **Auth uses `username` field**, not `login`. `User` has both a `login` column and a `username` column; `CustomUserDetailsService` calls `findByUsername()`. The `login` field is currently unused by auth.
- **Delete via GET** — `CustomerController` uses `@GetMapping("/{id}/delete")` (not `DELETE`), consistent with Thymeleaf form constraints.
- **Roles** are stored as plain strings (`ADMIN`, etc.) in `User.role`; Spring Security prefixes them as `ROLE_ADMIN` at load time via `SimpleGrantedAuthority`.
- The `customers.html` template references `customer.email` but `Customer` has no `email` field — this will render blank until the field is added to the entity.

## Current State

- **Implemented:** Customer list, create, delete; login/logout flow.
- **Model-only (no controller/templates yet):** `Order` — linked to `Customer` and `User` with `title`, `description`, `createdAt`. The UI already links to `/orders` but the route doesn't exist.
- **Not implemented:** Order management, user management, role-based UI restrictions.
