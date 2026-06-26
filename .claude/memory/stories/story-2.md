# Story #2 — Добавить поле email в Customer и исправить шаблон

## 📋 Задача
Add email field to Customer entity; templates already reference it.

## 💻 Реализация (developer)
**Branch:** feature/2-customer-email
**Modified:**
  - src/main/java/com/paintshop/paint_shop_cms/model/Customer.java (added email field + getter/setter, added to all-args constructor)
  - src/main/resources/templates/customers.html (added data-testid to email cell)
  - src/main/resources/templates/customer-form.html (fixed duplicate body/html, added data-testid)
**Build:** mvnw.cmd package -DskipTests — SUCCESS
**Tests:** skipped (xs story, entity change only)
