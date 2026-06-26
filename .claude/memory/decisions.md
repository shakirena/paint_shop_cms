# Architectural Decisions

*Только решения, влияющие на 2+ stories. Дописывает architect или developer.*

---

## DEC-001: Нет service layer

**Decision:** Controller вызывает Repository напрямую (как CustomerController).  
**Reason:** Ранняя стадия проекта, CRUD операции простые, overhead service layer не оправдан.  
**Applies to:** Все новые контроллеры пока не появится сложная бизнес-логика.  
**Revisit when:** Появится логика с несколькими репозиториями или транзакциями между ними.

---

## DEC-002: Delete через HTTP GET

**Decision:** `@GetMapping("/{id}/delete")` вместо `@DeleteMapping`.  
**Reason:** Thymeleaf templates поддерживают только GET и POST в HTML forms. Без JavaScript.  
**Applies to:** Все delete операции в Thymeleaf MVC.

---

## DEC-003: ddl-auto=update

**Decision:** Hibernate управляет схемой БД автоматически.  
**Reason:** Быстрая итерация на ранней стадии.  
**Risk:** В production нужно перейти на Flyway/Liquibase migrations.  
**Applies to:** Все новые JPA entities — просто добавлять поля, Hibernate создаёт/изменяет таблицы.

---

## DEC-004: UI на русском языке

**Decision:** Все Thymeleaf шаблоны, сообщения и labels — на русском.  
**Reason:** Целевая аудитория — русскоязычные сотрудники paint shop.  
**Applies to:** Все новые templates.
