# Story #{N}: {title}

*Шаблон. Каждый агент дописывает свой раздел — не перезаписывает чужие.*

---

## 📋 Задача (analyst)

**AC:** Given ... When ... Then ...  
**Роли:** {кто использует: ADMIN / MANAGER / MECHANIC / CLIENT}  
**Ограничения:** {что вне scope}  
**Зависимости:** #{N} (если есть)  
**Spec:** docs/specs/feature-{N}-{name}.md

---

## 🏗️ Архитектура (architect)

**Новые сущности:** {EntityName (table_name)}  
**Связи:** {EntityName → Order (ManyToOne)}  
**Маршруты:** {GET /path, POST /path, GET /path/{id}/delete}  
**Security:** {authenticated() baseline / ADMIN только для write}  
**Code stubs:** {перечислить созданные файлы}  
**Arch doc:** docs/arch/feature-{N}-{name}.md

---

## 💻 Реализация (developer)

**Branch:** feature/{N}-{name}  
**Новые файлы:**  
- src/main/java/.../model/{Entity}.java  
- src/main/java/.../repository/{Entity}Repository.java  
- src/main/java/.../controller/{Entity}Controller.java  
- src/main/resources/templates/{entity}-list.html  
- src/main/resources/templates/{entity}-form.html  
- src/test/java/.../{Entity}ControllerTest.java  

**Изменённые файлы:**  
- src/main/java/.../config/SecurityConfig.java  

**Build:** mvnw.cmd package — OK  
**Tests:** X passed, 0 failed

---

## 🔒 Security Review (security-reviewer)

**Verdict:** PASS / FAIL  
**Checked files:** {список}  
**Findings:** HIGH: 0, MEDIUM: 0, LOW: N  
**Notes:** {ключевые наблюдения}

---

## ✅ QA (qa-lead)

**Coverage:** X% (target ≥ 95%)  
**Tests:** X passed, 0 failed  
**Execution time:** Xs  
**TC doc:** docs/test-cases/feature-{N}-{name}.md  
**TCs:** {N} total, {M} automated
