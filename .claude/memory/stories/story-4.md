# Story #4 — Order CRUD

## 💻 Реализация (developer)
**Branch:** feature/4-order-crud

**Новые файлы:**
  - src/main/java/com/paintshop/paint_shop_cms/controller/OrderController.java
  - src/main/resources/templates/orders.html
  - src/main/resources/templates/order-form.html
  - src/main/resources/templates/order-detail.html
  - src/test/java/com/paintshop/paint_shop_cms/controller/OrderControllerTest.java

**Изменённые файлы:**
  - src/main/java/com/paintshop/paint_shop_cms/config/SecurityConfig.java (добавлен @EnableMethodSecurity)
  - pom.xml (добавлена test-зависимость spring-security-test)

**Маршруты:**
  - GET  /orders            — список (все роли)
  - GET  /orders/{id}       — детали (все роли)
  - GET  /orders/new        — форма создания (ADMIN/MANAGER)
  - POST /orders            — сохранить новый (ADMIN/MANAGER)
  - GET  /orders/{id}/edit  — форма редактирования (ADMIN/MANAGER)
  - POST /orders/{id}/edit  — обновить (ADMIN/MANAGER)
  - GET  /orders/{id}/delete— удалить (ADMIN/MANAGER)

**Security:** @PreAuthorize("hasAnyRole('ADMIN','MANAGER')") на write/delete; @EnableMethodSecurity в SecurityConfig. Чтение (list/detail) — любой аутентифицированный.

**Build:** ./mvnw.cmd package — BUILD SUCCESS
**Tests:** 11 passed, 0 failed (10 OrderControllerTest + 1 contextLoads)

**Заметки по Spring Boot 4:**
  - @WebMvcTest перенесён в org.springframework.boot.webmvc.test.autoconfigure
  - @MockBean удалён → используется @MockitoBean (org.springframework.test.context.bean.override.mockito)
  - Добавлена зависимость spring-security-test (отсутствовала) для @WithMockUser/csrf
  - sec:authorize в шаблонах НЕ используется (нет thymeleaf-extras-springsecurity на classpath, ломал рендеринг в @WebMvcTest). RBAC обеспечивается @PreAuthorize на контроллере; ссылки в UI видны всем, но доступ к write/delete блокируется сервером (403).
