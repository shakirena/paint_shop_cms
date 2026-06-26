# Project Summary — Paint Shop CMS

*Сжатый контекст для агентов. ~500 токенов. Читать ПЕРВЫМ вместо полного CLAUDE.md.*

---

## Stack

- **Spring Boot 4.1.0** + **Java 17** + **Maven** (wrapper: `mvnw.cmd` на Windows)
- **Spring Data JPA** + **Hibernate** + **PostgreSQL** (`localhost:5432/paintshop`, ddl-auto=update)
- **Spring Security** — form login (`/login`), BCrypt, roles через `ROLE_` prefix
- **Thymeleaf** — server-side templates, UI на **русском языке**
- Package: `com.paintshop.paint_shop_cms`

## Build Commands

```bash
mvnw.cmd spring-boot:run       # запуск
mvnw.cmd test                  # unit tests
mvnw.cmd package -DskipTests   # сборка без тестов
mvnw.cmd verify                # build + tests + JaCoCo coverage
```

## Architecture

MVC без service layer: Controller → Repository → PostgreSQL

```
src/main/java/com/paintshop/paint_shop_cms/
  config/   SecurityConfig, CustomUserDetailsService, DataInitializer
  model/    Customer, Order, User
  repository/ CustomerRepository, OrderRepository, UserRepository
  controller/ AuthController, CustomerController (only these 2)

src/main/resources/templates/
  login.html, customers.html, customer-form.html
```

## Current State

| Entity | Model | Repository | Controller | Templates |
|--------|-------|------------|-----------|-----------|
| Customer | ✅ | ✅ | ✅ | ✅ list + form |
| Order | ✅ | ✅ | ❌ | ❌ |
| User | ✅ | ✅ | ❌ | ❌ |

**Known bug:** `customers.html` references `customer.email` — поле отсутствует в модели Customer.

## Auth & Roles

- Default admin: username=`admin`, password=`admin123`, role=`ADMIN`
- Auth: Spring Security form login → `CustomUserDetailsService.findByUsername()`
- Roles in code: `ADMIN`, `MANAGER`, `MECHANIC`, `CLIENT` (stored as role, loaded as ROLE_*)
- **Note:** `User.login` field exists but NOT used for auth — `username` field is used

## Security

- All routes require `authenticated()` (global rule in SecurityConfig)
- BCrypt encoder bean
- CSRF enabled (do NOT disable)
- Success URL: `/orders` (route not implemented yet)

## Data Model

```
Customer: id, name*, phone, address, note
Order: id, title*, description(2000), createdAt*, customer_id*, user_id*
User: id, login(unique), password*, username*, role
```
*= not null

## Board IDs
*(заполняется после /setup-board)*
- PROJECT_ID: —
- STATUS_FIELD_ID: —
