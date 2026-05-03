# LifeBox (Life Box System)

LifeBox is a full-stack personal life management system designed to help you manage various aspects of daily life, including financial management, health tracking, item management, planning, mood recording, time tracking, skill learning, and relationship maintenance.

## Technology Stack

### Backend
- **Framework**: Spring Boot
- **Language**: Java
- **Database**: MySQL (localhost:3306)
- **Database Name**: lifebox
- **Username**: root
- **Password**: 123456

### Frontend
- **Framework**: Vue.js (built with Vite)
- **Development Server**: localhost:5173
- **API Proxy**: /api proxied to backend :8080

## Project Structure

```
life-box/
├── server/                    # Spring Boot backend
│   ├── src/main/java/com/lifebox/
│   │   ├── LifeBoxApplication.java    # Main application entry
│   │   ├── config/                   # Configuration classes
│   │   │   ├── CorsConfig.java       # CORS configuration
│   │   │   ├── GlobalExceptionHandler.java  # Global exception handling
│   │   │   └── WebMvcConfig.java     # Web MVC configuration
│   │   ├── controller/             # Controllers
│   │   │   ├── AccountingController.java   # Accounting module
│   │   │   ├── ContactController.java   # Contacts module
│   │   │   ├── HealthController.java   # Health module
│   │   │   ├── ItemController.java    # Item management module
│   │   │   ├── LearningProjectController.java  # Learning project module
│   │   │   ├── MoodController.java   # Mood recording module
│   │   │   ├── PlanController.java  # Planning module
│   │   │   └── TimeController.java  # Time tracking module
│   │   ├── dto/                   # Data Transfer Objects
│   │   │   └── MonthlySummaryDTO.java  # Monthly summary DTO
│   │   ├── entity/                # Entity classes
│   │   │   ├── Budget.java         # Budget
│   │   │   ├── CalorieRecord.java  # Calorie record
│   │   │   ├── Category.java       # Category
│   │   │   ├── Contact.java         # Contact
│   │   │   ├── HealthRating.java   # Health rating
│   │   │   ├── Item.java           # Item
│   │   │   ├── LearningProject.java # Learning project
│   │   │   ├── MoodRecord.java     # Mood record
│   │   │   ├── Plan.java          # Plan
│   │   │   ├── SleepRecord.java   # Sleep record
│   │   │   ├── TimeRecord.java    # Time record
│   │   │   ├── Transaction.java   # Transaction record
│   │   │   └── WeightRecord.java   # Weight record
│   │   ├── repository/            # Data repositories
│   │   │   └── (Multiple Repository interfaces)
│   │   └── service/              # Service layer
│   │       ├── AccountingService.java  # Accounting service
│   │       └── ItemService.java       # Item service
│   └── src/main/resources/
│       └── application.yml        # Application configuration
├── web/                        # Vue.js frontend
│   ├── index.html
│   └── (node_modules, etc.)
├── docs/                       # Documentation
│   └── superpowers/plans/
│       └── 2026-05-01-lifebox-system.md  # Implementation plan
└── CLAUDE.md                   # Project description
```

## Functional Modules

### 1. Accounting Module
- Category management (Category)
- Transaction records (Transaction)
- Budget setup (Budget)
- Monthly summary statistics

### 2. Health Module
- Sleep records (SleepRecord)
- Weight records (WeightRecord)
- Calorie records (CalorieRecord)
- Health ratings (HealthRating)

### 3. Item Management
- Item inventory management
- Warranty expiration alerts
- Query for idle items

### 4. Planning Module
- Plan creation and management
- Status tracking

### 5. Mood Module
- Mood recording
- Monthly/weekly trend analysis

### 6. Time Tracking
- Time logging
- Weekly statistics
- Daily overview view

### 7. Learning Projects
- Learning project management
- Progress tracking
- Categorization

### 8. Contacts
- Contact management
- Reminder for contact logs

## Quick Start

### Prerequisites
- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Node.js 18+

### Backend Startup

1. Create the database:
```sql
CREATE DATABASE lifebox CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. Configure database connection (application.yml):
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/lifebox
    username: root
    password: 123456
```

3. Start the backend:
```bash
cd server
mvn spring-boot:run
```

The backend will be available at http://localhost:8080

### Frontend Startup

```bash
cd web
npm install
npm run dev
```

The frontend will be available at http://localhost:5173

## API Endpoints

| Module | Path | Method | Description |
|--------|------|--------|-------------|
| Accounting | /api/accounting/categories | GET, POST | Manage categories |
| Accounting | /api/accounting/transactions | GET, POST | Manage transactions |
| Accounting | /api/accounting/summary | GET | Monthly summary |
| Accounting | /api/accounting/budget | GET, POST | Manage budget |
| Health | /api/health/sleep | GET, POST | Sleep records |
| Health | /api/health/weight | GET, POST | Weight records |
| Health | /api/health/calorie | GET, POST | Calorie records |
| Health | /api/health/rating | GET, POST | Health ratings |
| Items | /api/items | GET, POST, PUT, DELETE | Item management |
| Plans | /api/plans | GET, POST, PUT, DELETE | Plan management |
| Mood | /api/mood | GET, POST | Mood records |
| Time | /api/time | GET, POST, DELETE | Time records |
| Learning | /api/learning | GET, POST | Learning projects |
| Contacts | /api/contacts | GET, POST, PUT, DELETE | Contact management |

## License

This project is intended solely for personal learning and life management purposes.