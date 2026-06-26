# /init (agents) — Полная инициализация агентной системы

Инициализировать мультиагентную систему на проекте. **Выполняется один раз.**

> Примечание: эта команда инициализирует агентную систему, не путать со встроенной командой `/init` для создания CLAUDE.md.

## Что делает

1. Проверяет структуру `.claude/` директории
2. Создаёт недостающие директории
3. Инициализирует memory файлы
4. Проверяет GitHub CLI авторизацию
5. Проверяет build инструменты
6. Запускает `/setup-board` если labels не созданы

## Алгоритм

### 1. Проверить структуру

```bash
ls .claude/agents/
ls .claude/commands/
ls .claude/memory/
ls .claude/memory/stories/
```

### 2. Инициализировать memory

```bash
# project-summary.md — если не существует
# Создать из CLAUDE.md + текущей структуры проекта
cat CLAUDE.md
ls src/main/java/com/paintshop/paint_shop_cms/
```

Создать `.claude/memory/project-summary.md` (если нет) — сжатый контекст проекта.

### 3. Проверить GitHub CLI

```bash
gh auth status
gh repo view --json name,owner
```

### 4. Проверить build

```bash
mvnw.cmd package -DskipTests
```

### 5. Проверить labels

```bash
gh label list | grep "kanban:" | wc -l
```

Если < 7 → предложить запустить `/setup-board`.

### 6. Создать docs структуру

```bash
mkdir -p docs/specs docs/arch docs/test-cases
```

## После инициализации

```
✅ .claude/ structure verified
✅ Memory initialized: project-summary.md, active-sprint.md, decisions.md
✅ GitHub CLI: authorized as {user}
✅ Build: mvnw.cmd package OK
✅ Labels: 35 found
✅ docs/ structure created

System ready. Start with:
  /feature <описание первой фичи>
```
