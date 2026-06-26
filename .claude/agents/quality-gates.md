# Quality Gates — Shared Protocol

Этот файл читается Team Leads напрямую. Не является агентом.

---

## Структура каждого gate

1. Выполни все проверки из чеклиста.
2. Собери реальный вывод команд (не утверждения).
3. Оставь **Quality Gate Report** comment в issue.
4. Вынеси вердикт: PASS ✅ / NEEDS WORK ⚠️ / BLOCKED 🚫.

### Verdicts

| Verdict | Значение | Действие |
|---------|----------|----------|
| **PASS** ✅ | Все проверки выполнены | Переход в следующую колонку |
| **NEEDS WORK** ⚠️ | Мелкие проблемы | Fix inline, повтори gate |
| **BLOCKED** 🚫 | Критическая проблема | СТОП, issue остаётся в текущей колонке |

### Шаблон Quality Gate Report

```
## Quality Gate Report — G{N}: {переход}

**Issue:** #{N} — {title}
**Date:** {date}
**Enforcer:** {agent-name}

### Checks

| # | Check | Status | Evidence |
|---|-------|--------|----------|
| 1 | ... | ✅/❌ | {реальный вывод команды} |

### Verdict: PASS ✅ / NEEDS WORK ⚠️ / BLOCKED 🚫

{Комментарий если не PASS}
```

---

## G1: backlog → analysis

**Enforcer:** analysis-lead  
**Команды проверки:** `gh issue view #{N}`

| # | Проверка |
|---|----------|
| 1 | Business value понятна: зачем нужна фича, кому выгодна |
| 2 | Acceptance Criteria присутствуют (хотя бы 2-3 AC) |
| 3 | Нет дубликатов: `gh issue list --label type:feature` не показывает аналогичные |
| 4 | Тип выставлен: `type:feature`, `type:bug`, `type:tech-debt`, `type:hotfix`, `type:spike` |
| 5 | Приоритет выставлен: `priority:critical/high/medium/low` |

---

## G2: analysis → ready-for-dev

**Enforcer:** analysis-lead  
**Файлы:** `docs/specs/feature-{N}-{name}.md`, `docs/arch/feature-{N}-{name}.md`

| # | Проверка |
|---|----------|
| 1 | Spec существует и содержит FR + NFR + Given/When/Then для каждого AC |
| 2 | SD-1: каждая User Story — ровно ОДИН Given/When/Then блок |
| 3 | SD-2: каждая story проходит INVEST (Independent, Negotiable, Valuable, Estimable, Small, Testable) |
| 4 | SD-3: нет `size:xl` у stories, максимум 3 рабочих дня |
| 5 | SD-4: шаблон соблюдён (User Story + G/W/T + Вне Scope + Technical Notes) |
| 6 | SD-5: в title нет ` и ` / ` and `; в AC нет "and also" и двух Given-блоков |
| 7 | Arch doc существует: ERD, API contracts, ADR при необходимости |
| 8 | Code stubs созданы architect'ом |
| 9 | `component:backend/frontend/infra` label выставлен |

---

## G3: ready-for-dev → in-development

**Enforcer:** dev-lead  
**Команды проверки:**

```bash
# Build OK
mvnw.cmd package -DskipTests
# Dependency check
gh issue view #{N} | grep -E "Blocked by|Depends on|Requires"
# WIP check
gh issue list --label "kanban:in-development" | wc -l
```

| # | Проверка |
|---|----------|
| 1 | Build проходит: `mvnw.cmd package -DskipTests` — exit code 0 |
| 2 | Все AC testable: каждый AC имеет ровно один G/W/T (SD-1) |
| 3 | Зависимости resolved: блокирующие issues закрыты или `kanban:done` |
| 4 | WIP < 5: `kanban:in-development` не более 4 открытых issues |
| 5 | Конфликтов нет: `git diff origin/main...feature/{N}` без критических конфликтов |

---

## G4: in-development → testing

**Enforcer:** dev-lead  
**Команды проверки:**

```bash
# Build + tests
mvnw.cmd package
# Lint (checkstyle if configured)
mvnw.cmd checkstyle:check 2>/dev/null || echo "no checkstyle"
# No orphaned files
git status --short
# No TODO/FIXME
grep -r "TODO\|FIXME" src/main/java/com/paintshop/ --include="*.java"
```

| # | Проверка |
|---|----------|
| 1 | Build + unit tests OK: `mvnw.cmd package` — exit code 0 |
| 2 | Unit tests написаны для service/controller слоя |
| 3 | Нет orphaned файлов в git (нет незакомиченного мусора) |
| 4 | Нет TODO/FIXME в новых файлах |
| 5 | `security:passed` label выставлен security-reviewer'ом |
| 6 | Developer оставил comment с полным списком изменённых файлов |

---

## G5: testing → ready-to-deploy

**Enforcer:** qa-lead  
**Команды проверки:**

```bash
# Coverage report (JaCoCo)
mvnw.cmd verify
# Coverage threshold check
cat target/site/jacoco/index.html | grep -o "Total.*%" | head -1
# TC docs
ls docs/test-cases/feature-{N}-*.md
```

| # | Проверка |
|---|----------|
| 1 | Coverage ≥ 95% новых файлов (JaCoCo report); для hotfix ≥ 50% |
| 2 | Все AC верифицированы тестами (каждый AC имеет тест) |
| 3 | TC docs созданы: `docs/test-cases/feature-{N}-{name}.md` |
| 4 | `traceability-tc.md` обновлён |
| 5 | `security:passed` label присутствует (проверить, НЕ выставлять!) |
| 6 | `qa:passed` label выставлен tester'ом |
| 7 | Все тесты выполняются < 2 мин |

**BLOCKED** немедленно если `security:passed` отсутствует.

---

## G6: ready-to-deploy → done

**Enforcer:** ops-lead  
**Команды проверки:**

```bash
# Pre-deploy tests
mvnw.cmd verify
# Health check (после деплоя)
curl -f http://localhost:8080/actuator/health || curl -f http://localhost:8080/login
# Smoke test
curl -f http://localhost:8080/customers
# Logs check
docker logs paint-shop-cms --since 60s 2>&1 | grep -E "ERROR|WARN" || echo "logs clean"
```

| # | Проверка |
|---|----------|
| 1 | `kanban:ready-to-deploy` + `qa:passed` + `security:passed` присутствуют |
| 2 | `mvnw.cmd verify` — все тесты зелёные |
| 3 | Health endpoint отвечает OK (или `/login` с 200) |
| 4 | Smoke test основных маршрутов пройден |
| 5 | В логах нет ERROR/WARN первые 60 секунд |
| 6 | Rollback команда задокументирована в comment |
| 7 | При Production: ждать `APPROVE PRODUCTION DEPLOY` от человека |
