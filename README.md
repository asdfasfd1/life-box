
![输入图片说明](image.png)

Based on the code map provided, I can see this is a LifeBox (生活盒系统) project - a personal life management system with a Java Spring Boot backend and what appears to be a Vue.js frontend. Let me provide a comprehensive README based on the structure I've identified:

---

# LifeBox (生活盒系统)

LifeBox 是一个全栈个人生活管理系统，帮助您管理日常生活中的各个方面，包括财务管理、健康追踪、物品管理、计划制定、情绪记录、时间跟踪、技能学习和人际关系维护等。

## 技术栈

### 后端
- **框架**: Spring Boot
- **语言**: Java
- **数据库**: MySQL (localhost:3306)
- **数据库名**: lifebox
- **用户名**: root
- **密码**: 123456

### 前端
- **框架**: Vue.js (使用 Vite 构建)
- **开发服务器**: localhost:5173
- **API代理**: /api 代理到后端 :8080

## 项目结构

```
life-box/
├── server/                    # Spring Boot 后端
│   ├── src/main/java/com/lifebox/
│   │   ├── LifeBoxApplication.java    # 主应用入口
│   │   ├── config/                   # 配置类
│   │   │   ├── CorsConfig.java       # CORS跨域配置
│   │   │   ├── GlobalExceptionHandler.java  # 全局异常处理
│   │   │   └── WebMvcConfig.java     # Web MVC配置
│   │   ├── controller/             # 控制器
│   │   │   ├── AccountingController.java   # 记账模块
│   │   │   ├── ContactController.java   # 联系人模块
│   │   │   ├── HealthController.java   # 健康模块
│   │   │   ├── ItemController.java    # 物品管理模块
│   │   │   ├── LearningProjectController.java  # 学习项目模块
│   │   │   ├── MoodController.java   # 情绪记录模块
│   │   │   ├── PlanController.java  # 计划模块
│   │   │   └── TimeController.java  # 时间跟踪模块
│   │   ├── dto/                   # 数据传输对象
│   │   │   └── MonthlySummaryDTO.java  # 月度汇总DTO
│   │   ├── entity/                # 实体类
│   │   │   ├── Budget.java         # 预算
│   │   │   ├── CalorieRecord.java  # 卡路里记录
│   │   │   ├── Category.java       # 分类
│   │   │   ├── Contact.java         # 联系人
│   │   │   ├── HealthRating.java   # 健康评级
│   │   │   ├── Item.java           # 物品
│   │   │   ├── LearningProject.java # 学习项目
│   │   │   ├── MoodRecord.java     # 情绪记录
│   │   │   ├── Plan.java          # 计划
│   │   │   ├── SleepRecord.java   # 睡眠记录
│   │   │   ├── TimeRecord.java    # 时间记录
│   │   │   ├── Transaction.java   # 交易记录
│   │   │   └── WeightRecord.java   # 体重记录
│   │   ├── repository/            # 数据仓库
│   │   │   └── (多个Repository接口)
│   │   └── service/              # 服务层
│   │       ├── AccountingService.java  # 记账服务
│   │       └── ItemService.java       # 物品服务
│   └── src/main/resources/
│       └── application.yml        # 应用配置
├── web/                        # Vue.js 前端
│   ├── index.html
│   └── (node_modules等)
├── docs/                       # 文档
│   └── superpowers/plans/
│       └── 2026-05-01-lifebox-system.md  # 实现计划
└── CLAUDE.md                   # 项目说明
```

## 功能模块

### 1. 记账模块 (Accounting)
- 分类管理 (Category)
- 交易记录 (Transaction) 
- 预算设置 (Budget)
- 月度汇总统计

### 2. 健康模块 (Health)
- 睡眠记录 (SleepRecord)
- 体重记录 (WeightRecord)
- 卡路里记录 (CalorieRecord)
- 健康评级 (HealthRating)

### 3. 物品管理 (Items)
- 物品清单管理
- 保修期提醒
- 闲置物品查询

### 4. 计划模块 (Plans)
- 计划制定与管理
- 状态跟踪

### 5. 情绪模块 (Mood)
- 情绪记录
- 月度/周度趋势分析

### 6. 时间跟踪 (Time)
- 时间记录
- 每周统计
- 日环视图

### 7. 学习项目 (Learning)
- 学习项目管理
- 进度跟踪
- 分类管理

### 8. 联系人 (Contacts)
- 联系人管理
- 联系记录提醒

## 快速开始

### 前提条件
- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Node.js 18+

### 后端启动

1. 创建数据库:
```sql
CREATE DATABASE lifebox CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 配置数据库连接 (application.yml):
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/lifebox
    username: root
    password: 123456
```

3. 启动后端:
```bash
cd server
mvn spring-boot:run
```

后端将在 http://localhost:8080 启动

### 前端启动

```bash
cd web
npm install
npm run dev
```

前端将在 http://localhost:5173 启动

## API 接口

| 模块 | 路径 | 方法 | 描述 |
|------|------|------|------|
| 记账 | /api/accounting/categories | GET, POST | 分类管理 |
| 记账 | /api/accounting/transactions | GET, POST | 交易记录 |
| 记账 | /api/accounting/summary | GET | 月度汇总 |
| 记账 | /api/accounting/budget | GET, POST | 预算管理 |
| 健康 | /api/health/sleep | GET, POST | 睡眠记录 |
| 健康 | /api/health/weight | GET, POST | 体重记录 |
| 健康 | /api/health/calorie | GET, POST | 卡路里记录 |
| 健康 | /api/health/rating | GET, POST | 健康评级 |
| 物品 | /api/items | GET, POST, PUT, DELETE | 物品管理 |
| 计划 | /api/plans | GET, POST, PUT, DELETE | 计划管理 |
| 情绪 | /api/mood | GET, POST | 情绪记录 |
| 时间 | /api/time | GET, POST, DELETE | 时间记录 |
| 学习 | /api/learning | GET, POST | 学习项目 |
| 联系人 | /api/contacts | GET, POST, PUT, DELETE | 联系人 |

## 许可证

本项目仅供个人学习和生活管理使用。

---

这个 README 基于项目的代码结构进行了详细的描述。如果需要更具体的信息或有任何疑问，请随时提出。