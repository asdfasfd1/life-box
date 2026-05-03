# LifeBox (生活盒系统)

Full-stack personal life management system. Single-user, no authentication.

## Tech Stack

- **Backend**: Spring Boot 2.7.18, Java 8, Spring Data JPA, MySQL 8.0, Maven
- **Frontend**: Vue 3 (`<script setup>`), Vue Router 4, Pinia 2, Element Plus, ECharts, Axios, Vite 5

## How to Run

```bash
# Backend (needs MySQL on localhost:3306, db: lifebox, user: root / pwd: 123456)
cd server && mvn spring-boot:run

# Frontend (dev server at localhost:5173, proxies /api to :8080)
cd web && npm run dev
```

## API Modules

| Module | Endpoint | Key Features |
|--------|----------|-------------|
| Accounting | `/api/accounting` | Categories, transactions CRUD, budgets, monthly summary |
| Items | `/api/items` | CRUD, warranty tracking (7 days), idle toggle |
| Health | `/api/health` | Sleep/weight/calorie/rating records, upsert by date |
| Plans | `/api/plans` | CRUD, countdown, status toggle |
| Mood | `/api/mood` | Score records, monthly query, weekly avg |
| Time | `/api/time` | Daily records, category stats, ring/bar chart data |
| Learning | `/api/learning` | Projects with type & progress |
| Contacts | `/api/contacts` | CRUD, contact tracking, overdue filter |

## Database

- MySQL root password: `123456`, database: `lifebox`
- JPA `ddl-auto: update` — tables auto-created
- 11 seed categories: 8 expense (餐饮, 交通, 购物, 娱乐, 住房, 医疗, 教育, 其他) + 3 income (工资, 兼职, 投资)

## Project Structure

```
huashu-design/
├── server/src/main/java/com/lifebox/
│   ├── LifeBoxApplication.java        # Main + seed data CommandLineRunner
│   ├── config/                        # CorsConfig, GlobalExceptionHandler
│   ├── entity/                        # JPA entities
│   ├── repository/                    # Spring Data JPA repos
│   ├── service/                       # AccountingService, ItemService
│   ├── controller/                    # REST controllers (/api/*)
│   └── dto/                           # MonthlySummaryDTO
├── web/src/
│   ├── main.js / App.vue / router/    # Scaffold
│   ├── api/                           # Axios API modules
│   └── views/                         # 9 views (Dashboard + 8 modules)
└── docs/superpowers/plans/            # Original implementation plan
```

## Git

- 18 commits on `master`, no remote configured
- Known issue: warranty-expiring query uses 7 days (should be 3 months per spec)
- Build: `mvn test` passes, `npm run build` succeeds
