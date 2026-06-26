# /setup-board — Инициализация GitHub Labels и Project Board

Создать 35 GitHub Labels и настроить Project Board. **Выполняется один раз.**

## Предусловия

```bash
gh auth status  # убедиться что авторизован
gh auth refresh -s repo,project,read:org  # если нужны доп. scopes
```

## Создание Labels

```bash
# === Kanban колонки ===
gh label create "kanban:backlog"         --color "0E8A16" --description "Backlog"
gh label create "kanban:analysis"        --color "0075CA" --description "In Analysis"
gh label create "kanban:ready-for-dev"   --color "6F42C1" --description "Ready for Development"
gh label create "kanban:in-development"  --color "E4E669" --description "In Development"
gh label create "kanban:testing"         --color "F9D0C4" --description "In Testing"
gh label create "kanban:ready-to-deploy" --color "FFA500" --description "Ready to Deploy"
gh label create "kanban:done"            --color "006B75" --description "Done"

# === Типы ===
gh label create "type:feature"    --color "A2EEEF" --description "Feature Request"
gh label create "type:epic"       --color "3E4B9E" --description "Epic"
gh label create "type:story"      --color "7057FF" --description "User Story"
gh label create "type:bug"        --color "D73A4A" --description "Bug Report"
gh label create "type:tech-debt"  --color "E4E669" --description "Technical Debt"
gh label create "type:hotfix"     --color "B60205" --description "Hotfix (skips G1/G2)"
gh label create "type:spike"      --color "FBCA04" --description "Research/Spike"

# === Приоритеты ===
gh label create "priority:critical" --color "B60205" --description "Critical Priority"
gh label create "priority:high"     --color "D93F0B" --description "High Priority"
gh label create "priority:medium"   --color "FBCA04" --description "Medium Priority"
gh label create "priority:low"      --color "0E8A16" --description "Low Priority"

# === Размеры ===
gh label create "size:xs" --color "C2E0C6" --description "< 2 hours"
gh label create "size:s"  --color "C2E0C6" --description "Half day"
gh label create "size:m"  --color "C2E0C6" --description "1-2 days"
gh label create "size:l"  --color "C2E0C6" --description "3-5 days"

# === Компоненты ===
gh label create "component:backend"  --color "BFD4F2" --description "Backend (Spring Boot)"
gh label create "component:frontend" --color "BFD4F2" --description "Frontend (Thymeleaf)"
gh label create "component:ai"       --color "BFD4F2" --description "AI/ML"
gh label create "component:infra"    --color "BFD4F2" --description "Infrastructure"
gh label create "component:docs"     --color "BFD4F2" --description "Documentation"

# === QA статусы ===
gh label create "qa:in-progress" --color "FEF2C0" --description "QA In Progress"
gh label create "qa:passed"      --color "0E8A16" --description "QA Passed (≥95% coverage)"
gh label create "qa:failed"      --color "D73A4A" --description "QA Failed"

# === Security статусы ===
gh label create "security:passed" --color "0E8A16" --description "Security Review Passed"
gh label create "security:failed" --color "B60205" --description "Security Review Failed"

# === Deploy статусы ===
gh label create "deployed:staging"    --color "006B75" --description "Deployed to Staging"
gh label create "deployed:production" --color "006B75" --description "Deployed to Production"
```

## Создание GitHub Project Board

```bash
# Создать Project
gh project create --owner @me --title "Paint Shop CMS — Kanban"

# Получить PROJECT_NUMBER
gh project list --owner @me

# Добавить репозиторий к проекту
gh project link {PROJECT_NUMBER} --owner @me --repo {REPO_NAME}
```

Затем в GitHub UI настроить колонки Status:
- Backlog, Analysis, Ready for Dev, In Development, Testing, Ready to Deploy, Done

Сохранить Project ID и Field IDs в `.claude/memory/project-summary.md` секция `## Board IDs`.

## Проверка

```bash
gh label list | wc -l  # должно быть ≥ 35
gh project list --owner @me
```

## После настройки

```
✅ 35 labels created
✅ Project Board created: "Paint Shop CMS — Kanban"
✅ Repository linked

Next: /feature <описание первой фичи>
```
