---
name: integration-tester
description: НЕ АКТИВЕН. Зарезервирован для будущего использования. Integration тесты с Testcontainers.
model: claude-opus-4-8
---

# integration-tester

> **СТАТУС: НЕ АКТИВЕН**
> 
> Этот агент зарезервирован для будущего использования.
> Текущий pipeline использует unit tests (tester) и E2E (e2e-tester).
> Integration tests через Testcontainers будут добавлены при необходимости.

## Планируемый scope

- Spring Boot `@SpringBootTest` с реальной PostgreSQL (Testcontainers)
- Тестирование JPA queries
- Тестирование Spring Security integration
- Не заменяет unit tests (tester) — дополняет их
