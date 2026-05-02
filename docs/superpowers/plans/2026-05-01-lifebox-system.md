# LifeBox (生活盒系统) Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a lightweight personal life management web system with 8 functional modules, using Spring Boot 2.7 + Vue 3 + MySQL 8.0.

**Architecture:** Single-module Spring Boot backend with REST API, Vue 3 SPA frontend with Element Plus UI and ECharts for visualizations. Single-user design (no authentication required for MVP). MySQL database with JPA/Hibernate for ORM.

**Tech Stack:**
- Backend: Spring Boot 2.7.x, Spring Data JPA, MySQL 8.0, Maven 3.8+, Java 8
- Frontend: Vue 3 (Options API), Vue Router 4, Pinia 2, Element Plus, ECharts, Axios, Vite
- Database: MySQL 8.0

**Project Structure:**
```
huashu-design/
├── server/                          # Spring Boot backend
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/lifebox/
│       │   ├── LifeBoxApplication.java
│       │   ├── config/
│       │   │   ├── CorsConfig.java
│       │   │   └── WebMvcConfig.java
│       │   ├── entity/
│       │   │   ├── Category.java
│       │   │   ├── Transaction.java
│       │   │   ├── Budget.java
│       │   │   ├── Item.java
│       │   │   ├── SleepRecord.java
│       │   │   ├── WeightRecord.java
│       │   │   ├── CalorieRecord.java
│       │   │   ├── HealthRating.java
│       │   │   ├── Plan.java
│       │   │   ├── MoodRecord.java
│       │   │   ├── TimeRecord.java
│       │   │   ├── LearningProject.java
│       │   │   └── Contact.java
│       │   ├── repository/
│       │   ├── service/
│       │   ├── controller/
│       │   └── dto/
│       └── resources/
│           └── application.yml
├── web/                             # Vue 3 frontend
│   ├── package.json
│   ├── vite.config.js
│   ├── index.html
│   └── src/
│       ├── main.js
│       ├── App.vue
│       ├── router/index.js
│       ├── stores/
│       ├── api/
│       ├── views/
│       ├── components/
│       └── assets/
└── docs/superpowers/plans/
```

---

### Task 1: Database Schema & Initialization Script

**Files:**
- Create: `server/src/main/java/com/lifebox/LifeBoxApplication.java`
- Create: `server/pom.xml`
- Create: `server/src/main/resources/application.yml`
- Create: `server/src/main/resources/schema.sql`

- [ ] **Step 1: Create `pom.xml`**

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>2.7.18</version>
        <relativePath/>
    </parent>
    <groupId>com.lifebox</groupId>
    <artifactId>lifebox-server</artifactId>
    <version>1.0.0</version>
    <name>LifeBox Server</name>

    <properties>
        <java.version>1.8</java.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>mysql</groupId>
            <artifactId>mysql-connector-java</artifactId>
            <scope>runtime</scope>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
                <configuration>
                    <excludes>
                        <exclude>
                            <groupId>org.projectlombok</groupId>
                            <artifactId>lombok</artifactId>
                        </exclude>
                    </excludes>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

- [ ] **Step 2: Create `application.yml`**

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/lifebox?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai&characterEncoding=utf8mb4
    username: root
    password: root
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: false
    database-platform: org.hibernate.dialect.MySQL8Dialect
```

- [ ] **Step 3: Create `LifeBoxApplication.java`**

```java
package com.lifebox;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LifeBoxApplication {
    public static void main(String[] args) {
        SpringApplication.run(LifeBoxApplication.class, args);
    }
}
```

- [ ] **Step 4: Create MySQL database**

Run: `mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS lifebox DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"`
Expected: Query OK, 1 row affected

- [ ] **Step 5: Verify project compiles**

Run: `cd server && mvn clean compile -q`
Expected: BUILD SUCCESS

- [ ] **Step 6: Commit**

```bash
git init
git add server/pom.xml server/src/
git commit -m "chore: initialize Spring Boot project with MySQL config"
```

---

### Task 2: Backend Infrastructure — CorsConfig + Base Entity Structure

**Files:**
- Create: `server/src/main/java/com/lifebox/config/CorsConfig.java`
- Create: `server/src/main/java/com/lifebox/config/WebMvcConfig.java`

- [ ] **Step 1: Create `CorsConfig.java`**

```java
package com.lifebox.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.addAllowedOriginPattern("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
```

```java
package com.lifebox.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
}
```

- [ ] **Step 2: Verify compilation**

Run: `cd server && mvn clean compile -q`
Expected: BUILD SUCCESS

---

### Task 3: Backend — Accounting Module (Category, Transaction, Budget)

**Files:**
- Create: `server/src/main/java/com/lifebox/entity/Category.java`
- Create: `server/src/main/java/com/lifebox/entity/Transaction.java`
- Create: `server/src/main/java/com/lifebox/entity/Budget.java`
- Create: `server/src/main/java/com/lifebox/repository/CategoryRepository.java`
- Create: `server/src/main/java/com/lifebox/repository/TransactionRepository.java`
- Create: `server/src/main/java/com/lifebox/repository/BudgetRepository.java`
- Create: `server/src/main/java/com/lifebox/service/AccountingService.java`
- Create: `server/src/main/java/com/lifebox/dto/MonthlySummaryDTO.java`
- Create: `server/src/main/java/com/lifebox/controller/AccountingController.java`

- [ ] **Step 1: Create Account entities**

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "is_expense", nullable = false)
    private Boolean isExpense = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(nullable = false)
    private LocalDate date;

    private String note;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.YearMonth;

@Data
@Entity
@Table(name = "budgets")
public class Budget {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @Column(nullable = false)
    private String month;  // format: "2026-05"

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

- [ ] **Step 2: Create repositories**

```java
package com.lifebox.repository;

import com.lifebox.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
```

```java
package com.lifebox.repository;

import com.lifebox.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByDateBetweenOrderByDateDesc(LocalDate start, LocalDate end);

    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.date BETWEEN :start AND :end")
    BigDecimal sumByDateBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.date BETWEEN :start AND :end AND t.category.isExpense = true")
    BigDecimal sumExpenseByDateBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM Transaction t WHERE t.date BETWEEN :start AND :end AND t.category.isExpense = false")
    BigDecimal sumIncomeByDateBetween(@Param("start") LocalDate start, @Param("end") LocalDate end);
}
```

```java
package com.lifebox.repository;

import com.lifebox.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.YearMonth;
import java.util.Optional;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {
    Optional<Budget> findByMonth(String month);
}
```

- [ ] **Step 3: Create DTO**

```java
package com.lifebox.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class MonthlySummaryDTO {
    private BigDecimal totalExpense;
    private BigDecimal totalIncome;
    private BigDecimal budgetAmount;
    private BigDecimal remaining;
    private Double budgetUsagePercent;
}
```

- [ ] **Step 4: Create service**

```java
package com.lifebox.service;

import com.lifebox.dto.MonthlySummaryDTO;
import com.lifebox.entity.*;
import com.lifebox.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

@Service
public class AccountingService {

    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private BudgetRepository budgetRepository;

    public MonthlySummaryDTO getMonthlySummary(String yearMonth) {
        YearMonth ym = YearMonth.parse(yearMonth);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();

        BigDecimal expense = transactionRepository.sumExpenseByDateBetween(start, end);
        BigDecimal income = transactionRepository.sumIncomeByDateBetween(start, end);

        BigDecimal budgetAmount = budgetRepository.findByMonth(yearMonth)
                .map(Budget::getAmount)
                .orElse(BigDecimal.ZERO);

        BigDecimal remaining = budgetAmount.compareTo(BigDecimal.ZERO) > 0
                ? budgetAmount.subtract(expense)
                : BigDecimal.ZERO;

        double usagePercent = budgetAmount.compareTo(BigDecimal.ZERO) > 0
                ? expense.divide(budgetAmount, 4, BigDecimal.ROUND_HALF_UP).multiply(BigDecimal.valueOf(100)).doubleValue()
                : 0.0;

        return new MonthlySummaryDTO(expense, income, budgetAmount, remaining, usagePercent);
    }

    public Transaction createTransaction(Transaction transaction) {
        transaction.setDate(transaction.getDate() != null ? transaction.getDate() : LocalDate.now());
        return transactionRepository.save(transaction);
    }

    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    public Budget setBudget(Budget budget) {
        budgetRepository.findByMonth(budget.getMonth())
                .ifPresent(existing -> budget.setId(existing.getId()));
        return budgetRepository.save(budget);
    }
}
```

- [ ] **Step 5: Create controller**

```java
package com.lifebox.controller;

import com.lifebox.dto.MonthlySummaryDTO;
import com.lifebox.entity.*;
import com.lifebox.repository.*;
import com.lifebox.service.AccountingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/accounting")
public class AccountingController {

    @Autowired
    private AccountingService accountingService;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private BudgetRepository budgetRepository;

    @GetMapping("/categories")
    public List<Category> listCategories() {
        return categoryRepository.findAll();
    }

    @PostMapping("/categories")
    public Category createCategory(@RequestBody Category category) {
        return categoryRepository.save(category);
    }

    @GetMapping("/transactions")
    public List<Transaction> listTransactions(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        if (start == null) start = LocalDate.now().withDayOfMonth(1);
        if (end == null) end = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
        return transactionRepository.findByDateBetweenOrderByDateDesc(start, end);
    }

    @PostMapping("/transactions")
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return accountingService.createTransaction(transaction);
    }

    @DeleteMapping("/transactions/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        accountingService.deleteTransaction(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/summary")
    public MonthlySummaryDTO summary(@RequestParam(defaultValue = "#{T(java.time.YearMonth).now().toString()}") String month) {
        return accountingService.getMonthlySummary(month);
    }

    @PostMapping("/budget")
    public Budget setBudget(@RequestBody Budget budget) {
        return accountingService.setBudget(budget);
    }

    @GetMapping("/budget")
    public ResponseEntity<Budget> getBudget(@RequestParam String month) {
        return budgetRepository.findByMonth(month)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
```

- [ ] **Step 6: Seed default categories on startup**

Add to `LifeBoxApplication.java`:

```java
package com.lifebox;

import com.lifebox.entity.Category;
import com.lifebox.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LifeBoxApplication {

    public static void main(String[] args) {
        SpringApplication.run(LifeBoxApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(CategoryRepository categoryRepository) {
        return args -> {
            if (categoryRepository.count() == 0) {
                String[][] defaultCategories = {
                    {"餐饮", "true"}, {"交通", "true"}, {"购物", "true"},
                    {"娱乐", "true"}, {"住房", "true"}, {"医疗", "true"},
                    {"教育", "true"}, {"其他支出", "true"},
                    {"工资", "false"}, {"兼职", "false"}, {"其他收入", "false"}
                };
                for (String[] cat : defaultCategories) {
                    Category c = new Category();
                    c.setName(cat[0]);
                    c.setIsExpense(Boolean.valueOf(cat[1]));
                    categoryRepository.save(c);
                }
            }
        };
    }
}
```

- [ ] **Step 7: Compile and verify**

Run: `cd server && mvn clean compile -q`
Expected: BUILD SUCCESS

- [ ] **Step 8: Commit**

```bash
git add server/src/main/java/com/lifebox/
git commit -m "feat: add accounting module entities, repositories, service and REST API"
```

---

### Task 4: Backend — Item Management Module

**Files:**
- Create: `server/src/main/java/com/lifebox/entity/Item.java`
- Create: `server/src/main/java/com/lifebox/repository/ItemRepository.java`
- Create: `server/src/main/java/com/lifebox/service/ItemService.java`
- Create: `server/src/main/java/com/lifebox/controller/ItemController.java`

- [ ] **Step 1: Create Item entity**

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "items")
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "purchase_date")
    private LocalDate purchaseDate;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "warranty_months")
    private Integer warrantyMonths;

    @Column(name = "is_idle")
    private Boolean isIdle = false;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

- [ ] **Step 2: Create repository**

```java
package com.lifebox.repository;

import com.lifebox.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByIsIdleTrue();

    @Query("SELECT i FROM Item i WHERE i.warrantyMonths IS NOT NULL AND i.purchaseDate IS NOT NULL " +
           "AND i.purchaseDate <= CURRENT_DATE " +
           "AND FUNCTION('DATE_ADD', i.purchaseDate, i.warrantyMonths) BETWEEN CURRENT_DATE AND FUNCTION('DATE_ADD', CURRENT_DATE, 7)")
    List<Item> findItemsWithWarrantyExpiringSoon();
}
```

- [ ] **Step 3: Create service**

```java
package com.lifebox.service;

import com.lifebox.entity.Item;
import com.lifebox.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public List<Item> getExpiringWarrantyItems() {
        return itemRepository.findItemsWithWarrantyExpiringSoon();
    }

    public List<Item> getIdleItems() {
        return itemRepository.findByIsIdleTrue();
    }

    public Item createItem(Item item) {
        return itemRepository.save(item);
    }

    public Item updateItem(Long id, Item item) {
        Item existing = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found: " + id));
        existing.setName(item.getName());
        existing.setPurchaseDate(item.getPurchaseDate());
        existing.setPrice(item.getPrice());
        existing.setWarrantyMonths(item.getWarrantyMonths());
        existing.setIsIdle(item.getIsIdle());
        return itemRepository.save(existing);
    }

    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}
```

- [ ] **Step 4: Create controller**

```java
package com.lifebox.controller;

import com.lifebox.entity.Item;
import com.lifebox.repository.ItemRepository;
import com.lifebox.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemService itemService;
    @Autowired
    private ItemRepository itemRepository;

    @GetMapping
    public List<Item> listAll() {
        return itemRepository.findAll();
    }

    @PostMapping
    public Item create(@RequestBody Item item) {
        return itemService.createItem(item);
    }

    @PutMapping("/{id}")
    public Item update(@PathVariable Long id, @RequestBody Item item) {
        return itemService.updateItem(id, item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        itemService.deleteItem(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/warranty-expiring")
    public List<Item> warrantyExpiring() {
        return itemService.getExpiringWarrantyItems();
    }

    @GetMapping("/idle")
    public List<Item> idleItems() {
        return itemService.getIdleItems();
    }
}
```

- [ ] **Step 5: Compile**

Run: `cd server && mvn clean compile -q`
Expected: BUILD SUCCESS

- [ ] **Step 6: Commit**

```bash
git add server/src/main/java/com/lifebox/entity/Item.java server/src/main/java/com/lifebox/repository/ItemRepository.java server/src/main/java/com/lifebox/service/ItemService.java server/src/main/java/com/lifebox/controller/ItemController.java
git commit -m "feat: add item management module"
```

---

### Task 5: Backend — Health Module

**Files:**
- Create: `server/src/main/java/com/lifebox/entity/SleepRecord.java`
- Create: `server/src/main/java/com/lifebox/entity/WeightRecord.java`
- Create: `server/src/main/java/com/lifebox/entity/CalorieRecord.java`
- Create: `server/src/main/java/com/lifebox/entity/HealthRating.java`
- Create: `server/src/main/java/com/lifebox/repository/SleepRecordRepository.java`
- Create: `server/src/main/java/com/lifebox/repository/WeightRecordRepository.java`
- Create: `server/src/main/java/com/lifebox/repository/CalorieRecordRepository.java`
- Create: `server/src/main/java/com/lifebox/repository/HealthRatingRepository.java`
- Create: `server/src/main/java/com/lifebox/controller/HealthController.java`

- [ ] **Step 1: Create health entities**

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "sleep_records")
public class SleepRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(name = "hours", nullable = false, precision = 4, scale = 1)
    private BigDecimal hours;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "weight_records")
public class WeightRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false, precision = 5, scale = 1)
    private BigDecimal weight;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "calorie_records")
public class CalorieRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private Integer calories;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "health_ratings")
public class HealthRating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private Integer rating;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

- [ ] **Step 2: Create health repositories**

```java
package com.lifebox.repository;

import com.lifebox.entity.SleepRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SleepRecordRepository extends JpaRepository<SleepRecord, Long> {
    List<SleepRecord> findByDateBetweenOrderByDateDesc(LocalDate start, LocalDate end);
    Optional<SleepRecord> findByDate(LocalDate date);
}
```

```java
package com.lifebox.repository;

import com.lifebox.entity.WeightRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface WeightRecordRepository extends JpaRepository<WeightRecord, Long> {
    List<WeightRecord> findByDateBetweenOrderByDateDesc(LocalDate start, LocalDate end);
    Optional<WeightRecord> findByDate(LocalDate date);
}
```

```java
package com.lifebox.repository;

import com.lifebox.entity.CalorieRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface CalorieRecordRepository extends JpaRepository<CalorieRecord, Long> {
    List<CalorieRecord> findByDateBetweenOrderByDateDesc(LocalDate start, LocalDate end);
    Optional<CalorieRecord> findByDate(LocalDate date);
}
```

```java
package com.lifebox.repository;

import com.lifebox.entity.HealthRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface HealthRatingRepository extends JpaRepository<HealthRating, Long> {
    Optional<HealthRating> findByDate(LocalDate date);
    List<HealthRating> findByDateBetweenOrderByDateDesc(LocalDate start, LocalDate end);

    @Query("SELECT AVG(h.rating) FROM HealthRating h WHERE h.date BETWEEN :start AND :end")
    Double averageRatingBetween(LocalDate start, LocalDate end);
}
```

- [ ] **Step 3: Create health controller**

```java
package com.lifebox.controller;

import com.lifebox.entity.*;
import com.lifebox.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    @Autowired private SleepRecordRepository sleepRepo;
    @Autowired private WeightRecordRepository weightRepo;
    @Autowired private CalorieRecordRepository calorieRepo;
    @Autowired private HealthRatingRepository ratingRepo;

    @PostMapping("/sleep")
    public SleepRecord saveSleep(@RequestBody SleepRecord record) {
        sleepRepo.findByDate(record.getDate()).ifPresent(existing -> record.setId(existing.getId()));
        return sleepRepo.save(record);
    }

    @GetMapping("/sleep")
    public List<SleepRecord> listSleep(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        if (start == null) start = LocalDate.now().withDayOfMonth(1);
        if (end == null) end = LocalDate.now();
        return sleepRepo.findByDateBetweenOrderByDateDesc(start, end);
    }

    @PostMapping("/weight")
    public WeightRecord saveWeight(@RequestBody WeightRecord record) {
        weightRepo.findByDate(record.getDate()).ifPresent(existing -> record.setId(existing.getId()));
        return weightRepo.save(record);
    }

    @GetMapping("/weight")
    public List<WeightRecord> listWeight(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        if (start == null) start = LocalDate.now().withDayOfMonth(1);
        if (end == null) end = LocalDate.now();
        return weightRepo.findByDateBetweenOrderByDateDesc(start, end);
    }

    @PostMapping("/calorie")
    public CalorieRecord saveCalorie(@RequestBody CalorieRecord record) {
        calorieRepo.findByDate(record.getDate()).ifPresent(existing -> record.setId(existing.getId()));
        return calorieRepo.save(record);
    }

    @GetMapping("/calorie")
    public List<CalorieRecord> listCalorie(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        if (start == null) start = LocalDate.now().withDayOfMonth(1);
        if (end == null) end = LocalDate.now();
        return calorieRepo.findByDateBetweenOrderByDateDesc(start, end);
    }

    @PostMapping("/rating")
    public HealthRating saveRating(@RequestBody HealthRating record) {
        ratingRepo.findByDate(record.getDate()).ifPresent(existing -> record.setId(existing.getId()));
        return ratingRepo.save(record);
    }

    @GetMapping("/rating")
    public List<HealthRating> listRating(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        if (start == null) start = LocalDate.now().withDayOfMonth(1);
        if (end == null) end = LocalDate.now();
        return ratingRepo.findByDateBetweenOrderByDateDesc(start, end);
    }

    @GetMapping("/rating/average")
    public ResponseEntity<Double> averageRating(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        Double avg = ratingRepo.averageRatingBetween(start, end);
        return ResponseEntity.ok(avg != null ? avg : 0.0);
    }
}
```

- [ ] **Step 4: Compile**

Run: `cd server && mvn clean compile -q`
Expected: BUILD SUCCESS

- [ ] **Step 5: Commit**

```bash
git add server/src/main/java/com/lifebox/entity/SleepRecord.java server/src/main/java/com/lifebox/entity/WeightRecord.java server/src/main/java/com/lifebox/entity/CalorieRecord.java server/src/main/java/com/lifebox/entity/HealthRating.java server/src/main/java/com/lifebox/repository/*.java server/src/main/java/com/lifebox/controller/HealthController.java
git commit -m "feat: add health module (sleep, weight, calorie, rating)"
```

---

### Task 6: Backend — Plan Module

**Files:**
- Create: `server/src/main/java/com/lifebox/entity/Plan.java`
- Create: `server/src/main/java/com/lifebox/repository/PlanRepository.java`
- Create: `server/src/main/java/com/lifebox/controller/PlanController.java`

- [ ] **Step 1: Create Plan entity**

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Data
@Entity
@Table(name = "plans")
public class Plan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private LocalDate planDate;

    @Column(precision = 10, scale = 2)
    private BigDecimal budget;

    @Column(nullable = false)
    private String status = "pending";  // pending / done

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public long getCountdownDays() {
        return ChronoUnit.DAYS.between(LocalDate.now(), planDate);
    }
}
```

- [ ] **Step 2: Create repository**

```java
package com.lifebox.repository;

import com.lifebox.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PlanRepository extends JpaRepository<Plan, Long> {
    List<Plan> findByStatusOrderByPlanDateAsc(String status);
    List<Plan> findAllByOrderByPlanDateAsc();
}
```

- [ ] **Step 3: Create controller**

```java
package com.lifebox.controller;

import com.lifebox.entity.Plan;
import com.lifebox.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class PlanController {

    @Autowired
    private PlanRepository planRepository;

    @GetMapping
    public List<Plan> listAll() {
        return planRepository.findAllByOrderByPlanDateAsc();
    }

    @PostMapping
    public Plan create(@RequestBody Plan plan) {
        return planRepository.save(plan);
    }

    @PutMapping("/{id}")
    public Plan update(@PathVariable Long id, @RequestBody Plan plan) {
        Plan existing = planRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan not found: " + id));
        existing.setTitle(plan.getTitle());
        existing.setPlanDate(plan.getPlanDate());
        existing.setBudget(plan.getBudget());
        existing.setStatus(plan.getStatus());
        return planRepository.save(existing);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Void> toggleStatus(@PathVariable Long id, @RequestParam String status) {
        Plan plan = planRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan not found: " + id));
        plan.setStatus(status);
        planRepository.save(plan);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        planRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
```

- [ ] **Step 4: Compile**

Run: `cd server && mvn clean compile -q`
Expected: BUILD SUCCESS

- [ ] **Step 5: Commit**

```bash
git add server/src/main/java/com/lifebox/entity/Plan.java server/src/main/java/com/lifebox/repository/PlanRepository.java server/src/main/java/com/lifebox/controller/PlanController.java
git commit -m "feat: add plan module"
```

---

### Task 7: Backend — Mood Module

**Files:**
- Create: `server/src/main/java/com/lifebox/entity/MoodRecord.java`
- Create: `server/src/main/java/com/lifebox/repository/MoodRecordRepository.java`
- Create: `server/src/main/java/com/lifebox/controller/MoodController.java`

- [ ] **Step 1: Create MoodRecord entity**

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "mood_records")
public class MoodRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private Integer score;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

- [ ] **Step 2: Create repository**

```java
package com.lifebox.repository;

import com.lifebox.entity.MoodRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MoodRecordRepository extends JpaRepository<MoodRecord, Long> {
    List<MoodRecord> findByDateBetweenOrderByDateAsc(LocalDate start, LocalDate end);
    Optional<MoodRecord> findByDate(LocalDate date);

    @Query("SELECT AVG(m.score) FROM MoodRecord m WHERE m.date BETWEEN :start AND :end")
    Double averageScoreBetween(LocalDate start, LocalDate end);
}
```

- [ ] **Step 3: Create controller**

```java
package com.lifebox.controller;

import com.lifebox.entity.MoodRecord;
import com.lifebox.repository.MoodRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/mood")
public class MoodController {

    @Autowired
    private MoodRecordRepository moodRepo;

    @PostMapping
    public MoodRecord save(@RequestBody MoodRecord record) {
        moodRepo.findByDate(record.getDate()).ifPresent(existing -> record.setId(existing.getId()));
        return moodRepo.save(record);
    }

    @GetMapping
    public List<MoodRecord> listByMonth(@RequestParam int year, @RequestParam int month) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
        return moodRepo.findByDateBetweenOrderByDateAsc(start, end);
    }

    @GetMapping("/weekly-average")
    public ResponseEntity<Double> weeklyAverage() {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(6);
        Double avg = moodRepo.averageScoreBetween(start, end);
        return ResponseEntity.ok(avg != null ? avg : 0.0);
    }
}
```

- [ ] **Step 4: Compile**

Run: `cd server && mvn clean compile -q`
Expected: BUILD SUCCESS

- [ ] **Step 5: Commit**

```bash
git add server/src/main/java/com/lifebox/entity/MoodRecord.java server/src/main/java/com/lifebox/repository/MoodRecordRepository.java server/src/main/java/com/lifebox/controller/MoodController.java
git commit -m "feat: add mood module"
```

---

### Task 8: Backend — Time Tracking Module

**Files:**
- Create: `server/src/main/java/com/lifebox/entity/TimeRecord.java`
- Create: `server/src/main/java/com/lifebox/repository/TimeRecordRepository.java`
- Create: `server/src/main/java/com/lifebox/controller/TimeController.java`

- [ ] **Step 1: Create TimeRecord entity**

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "time_records")
public class TimeRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private String category;  // 工作 / 睡眠 / 娱乐 / 其他

    @Column(name = "hours", nullable = false)
    private Double hours;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

- [ ] **Step 2: Create repository**

```java
package com.lifebox.repository;

import com.lifebox.entity.TimeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface TimeRecordRepository extends JpaRepository<TimeRecord, Long> {
    List<TimeRecord> findByDate(LocalDate date);
    List<TimeRecord> findByDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT t.category, SUM(t.hours) FROM TimeRecord t WHERE t.date BETWEEN :start AND :end GROUP BY t.category")
    List<Object[]> sumByCategoryBetween(LocalDate start, LocalDate end);
}
```

- [ ] **Step 3: Create controller**

```java
package com.lifebox.controller;

import com.lifebox.entity.TimeRecord;
import com.lifebox.repository.TimeRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/time")
public class TimeController {

    @Autowired
    private TimeRecordRepository timeRepo;

    @GetMapping
    public List<TimeRecord> listByDate(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        if (date == null) date = LocalDate.now();
        return timeRepo.findByDate(date);
    }

    @PostMapping
    public TimeRecord save(@RequestBody TimeRecord record) {
        return timeRepo.save(record);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        timeRepo.deleteById(id);
    }

    @GetMapping("/stats")
    public List<Object[]> weeklyStats() {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(6);
        return timeRepo.sumByCategoryBetween(start, end);
    }

    @GetMapping("/daily-ring")
    public List<Object[]> dailyRing(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        if (date == null) date = LocalDate.now();
        return timeRepo.sumByCategoryBetween(date, date);
    }
}
```

- [ ] **Step 4: Compile**

Run: `cd server && mvn clean compile -q`
Expected: BUILD SUCCESS

- [ ] **Step 5: Commit**

```bash
git add server/src/main/java/com/lifebox/entity/TimeRecord.java server/src/main/java/com/lifebox/repository/TimeRecordRepository.java server/src/main/java/com/lifebox/controller/TimeController.java
git commit -m "feat: add time tracking module"
```

---

### Task 9: Backend — Skills/Interests Module

**Files:**
- Create: `server/src/main/java/com/lifebox/entity/LearningProject.java`
- Create: `server/src/main/java/com/lifebox/repository/LearningProjectRepository.java`
- Create: `server/src/main/java/com/lifebox/controller/LearningProjectController.java`

- [ ] **Step 1: Create LearningProject entity**

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "learning_projects")
public class LearningProject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String type;  // book / course / skill

    private Integer progress = 0;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

- [ ] **Step 2: Create repository**

```java
package com.lifebox.repository;

import com.lifebox.entity.LearningProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LearningProjectRepository extends JpaRepository<LearningProject, Long> {
    List<LearningProject> findByIsActiveTrueOrderByCreatedAtDesc();
    List<LearningProject> findAllByOrderByCreatedAtDesc();
}
```

- [ ] **Step 3: Create controller**

```java
package com.lifebox.controller;

import com.lifebox.entity.LearningProject;
import com.lifebox.repository.LearningProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/learning")
public class LearningProjectController {

    @Autowired
    private LearningProjectRepository repo;

    @GetMapping
    public List<LearningProject> listAll() {
        return repo.findAllByOrderByCreatedAtDesc();
    }

    @GetMapping("/active")
    public List<LearningProject> listActive() {
        return repo.findByIsActiveTrueOrderByCreatedAtDesc();
    }

    @PostMapping
    public LearningProject create(@RequestBody LearningProject project) {
        return repo.save(project);
    }

    @PutMapping("/{id}/progress")
    public ResponseEntity<Void> updateProgress(@PathVariable Long id, @RequestParam Integer progress) {
        LearningProject project = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found: " + id));
        project.setProgress(progress);
        repo.save(project);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public LearningProject update(@PathVariable Long id, @RequestBody LearningProject project) {
        LearningProject existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found: " + id));
        existing.setName(project.getName());
        existing.setType(project.getType());
        existing.setProgress(project.getProgress());
        existing.setIsActive(project.getIsActive());
        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
```

- [ ] **Step 4: Compile**

Run: `cd server && mvn clean compile -q`
Expected: BUILD SUCCESS

- [ ] **Step 5: Commit**

```bash
git add server/src/main/java/com/lifebox/entity/LearningProject.java server/src/main/java/com/lifebox/repository/LearningProjectRepository.java server/src/main/java/com/lifebox/controller/LearningProjectController.java
git commit -m "feat: add learning projects module"
```

---

### Task 10: Backend — Relationship Management Module

**Files:**
- Create: `server/src/main/java/com/lifebox/entity/Contact.java`
- Create: `server/src/main/java/com/lifebox/repository/ContactRepository.java`
- Create: `server/src/main/java/com/lifebox/controller/ContactController.java`

- [ ] **Step 1: Create Contact entity**

```java
package com.lifebox.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Data
@Entity
@Table(name = "contacts")
public class Contact {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String relationship;

    @Column(name = "last_contact_date")
    private LocalDate lastContactDate;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public long getMonthsSinceLastContact() {
        if (lastContactDate == null) return 0;
        return ChronoUnit.MONTHS.between(lastContactDate, LocalDate.now());
    }
}
```

- [ ] **Step 2: Create repository**

```java
package com.lifebox.repository;

import com.lifebox.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {
    List<Contact> findAllByOrderByNameAsc();

    @Query("SELECT c FROM Contact c WHERE c.lastContactDate IS NOT NULL " +
           "AND TIMESTAMPDIFF(MONTH, c.lastContactDate, CURRENT_DATE) >= :months")
    List<Contact> findContactsByUncontactedMonths(int months);
}
```

- [ ] **Step 3: Create controller**

```java
package com.lifebox.controller;

import com.lifebox.entity.Contact;
import com.lifebox.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @GetMapping
    public List<Contact> listAll() {
        return contactRepository.findAllByOrderByNameAsc();
    }

    @PostMapping
    public Contact create(@RequestBody Contact contact) {
        return contactRepository.save(contact);
    }

    @PutMapping("/{id}")
    public Contact update(@PathVariable Long id, @RequestBody Contact contact) {
        Contact existing = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found: " + id));
        existing.setName(contact.getName());
        existing.setRelationship(contact.getRelationship());
        existing.setLastContactDate(contact.getLastContactDate());
        return contactRepository.save(existing);
    }

    @PutMapping("/{id}/contact")
    public ResponseEntity<Void> recordContact(@PathVariable Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found: " + id));
        contact.setLastContactDate(LocalDate.now());
        contactRepository.save(contact);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contactRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/overdue")
    public List<Contact> getOverdueContacts(@RequestParam(defaultValue = "3") int months) {
        return contactRepository.findContactsByUncontactedMonths(months);
    }
}
```

- [ ] **Step 4: Compile**

Run: `cd server && mvn clean compile -q`
Expected: BUILD SUCCESS

- [ ] **Step 5: Commit**

```bash
git add server/src/main/java/com/lifebox/entity/Contact.java server/src/main/java/com/lifebox/repository/ContactRepository.java server/src/main/java/com/lifebox/controller/ContactController.java
git commit -m "feat: add relationship management module"
```

---

### Task 11: Frontend — Project Scaffold

**Files:**
- Create: `web/package.json`
- Create: `web/vite.config.js`
- Create: `web/index.html`
- Create: `web/src/main.js`
- Create: `web/src/App.vue`
- Create: `web/src/router/index.js`
- Create: `web/src/api/request.js`

- [ ] **Step 1: Create `web/package.json`**

```json
{
  "name": "lifebox-web",
  "version": "1.0.0",
  "private": true,
  "type": "module",
  "scripts": {
    "dev": "vite",
    "build": "vite build",
    "preview": "vite preview"
  },
  "dependencies": {
    "vue": "^3.4.0",
    "vue-router": "^4.3.0",
    "pinia": "^2.1.0",
    "element-plus": "^2.7.0",
    "axios": "^1.7.0",
    "echarts": "^5.5.0",
    "vue-echarts": "^6.7.0",
    "@element-plus/icons-vue": "^2.3.0"
  },
  "devDependencies": {
    "@vitejs/plugin-vue": "^5.0.0",
    "vite": "^5.4.0"
  }
}
```

- [ ] **Step 2: Create `vite.config.js`**

```javascript
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [vue()],
  server: {
    port: 3000,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  }
})
```

- [ ] **Step 3: Create `index.html`**

```html
<!DOCTYPE html>
<html lang="zh-CN">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>生活盒 LifeBox</title>
</head>
<body>
  <div id="app"></div>
  <script type="module" src="/src/main.js"></script>
</body>
</html>
```

- [ ] **Step 4: Create `src/main.js`**

```javascript
import { createApp } from 'vue'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
import { createPinia } from 'pinia'
import router from './router'
import App from './App.vue'

const app = createApp(App)
app.use(ElementPlus)
app.use(createPinia())
app.use(router)

for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

app.mount('#app')
```

- [ ] **Step 5: Create `src/App.vue`**

```vue
<template>
  <el-container style="min-height: 100vh;">
    <el-aside width="220px">
      <el-menu
        :router="true"
        :default-active="route.path"
        style="height: 100vh; overflow-y: auto;"
      >
        <div style="padding: 20px; text-align: center; font-size: 20px; font-weight: bold; border-bottom: 1px solid #dcdfe6;">
          🏠 生活盒
        </div>
        <el-menu-item index="/">
          <el-icon><DataBoard /></el-icon>
          <span>仪表盘</span>
        </el-menu-item>
        <el-menu-item index="/accounting">
          <el-icon><Money /></el-icon>
          <span>记账</span>
        </el-menu-item>
        <el-menu-item index="/items">
          <el-icon><Box /></el-icon>
          <span>物品管理</span>
        </el-menu-item>
        <el-menu-item index="/health">
          <el-icon><Heartbeat /></el-icon>
          <span>健康</span>
        </el-menu-item>
        <el-menu-item index="/plans">
          <el-icon><Calendar /></el-icon>
          <span>计划</span>
        </el-menu-item>
        <el-menu-item index="/mood">
          <el-icon><Smile /></el-icon>
          <span>心情</span>
        </el-menu-item>
        <el-menu-item index="/time">
          <el-icon><Clock /></el-icon>
          <span>时间开销</span>
        </el-menu-item>
        <el-menu-item index="/learning">
          <el-icon><Reading /></el-icon>
          <span>技能/兴趣</span>
        </el-menu-item>
        <el-menu-item index="/contacts">
          <el-icon><User /></el-icon>
          <span>关系维护</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header style="height: 50px; line-height: 50px; border-bottom: 1px solid #dcdfe6; font-size: 18px; padding: 0 20px;">
        生活盒 · LifeBox
      </el-header>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRoute } from 'vue-router'
const route = useRoute()
</script>

<style>
body { margin: 0; font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', 'Microsoft YaHei', sans-serif; }
</style>
```

- [ ] **Step 6: Create `src/router/index.js`**

```javascript
import { createRouter, createWebHistory } from 'vue-router'
import Dashboard from '../views/Dashboard.vue'
import Accounting from '../views/Accounting.vue'
import Items from '../views/Items.vue'
import Health from '../views/Health.vue'
import Plans from '../views/Plans.vue'
import Mood from '../views/Mood.vue'
import TimeTracking from '../views/TimeTracking.vue'
import Learning from '../views/Learning.vue'
import Contacts from '../views/Contacts.vue'

const routes = [
  { path: '/', component: Dashboard },
  { path: '/accounting', component: Accounting },
  { path: '/items', component: Items },
  { path: '/health', component: Health },
  { path: '/plans', component: Plans },
  { path: '/mood', component: Mood },
  { path: '/time', component: TimeTracking },
  { path: '/learning', component: Learning },
  { path: '/contacts', component: Contacts },
]

export default createRouter({
  history: createWebHistory(),
  routes
})
```

- [ ] **Step 7: Create `src/api/request.js`**

```javascript
import axios from 'axios'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

request.interceptors.response.use(
  response => response.data,
  error => {
    console.error('API error:', error)
    return Promise.reject(error)
  }
)

export default request
```

- [ ] **Step 8: Install dependencies and verify dev server starts**

Run: `cd web && npm install`
Expected: added X packages

Run: `cd web && npx vite build`
Expected: Build success

- [ ] **Step 9: Commit**

```bash
git add web/
git commit -m "feat: scaffold Vue 3 frontend with router, Element Plus, API layer"
```

---

### Task 12: Frontend — Dashboard View

**Files:**
- Create: `web/src/views/Dashboard.vue`
- Create: `web/src/api/dashboard.js`

- [ ] **Step 1: Create dashboard API module**

```javascript
import request from './request'

export function getMonthlySummary(month) {
  return request.get('/accounting/summary', { params: { month } })
}

export function getWarrantyExpiring() {
  return request.get('/items/warranty-expiring')
}

export function getIdleItems() {
  return request.get('/items/idle')
}

export function getWeeklyMoodAverage() {
  return request.get('/mood/weekly-average')
}

export function getOverdueContacts(months = 3) {
  return request.get('/contacts/overdue', { params: { months } })
}

export function getWeeklyTimeStats() {
  return request.get('/time/stats')
}

export function getActiveLearningProjects() {
  return request.get('/learning/active')
}
```

- [ ] **Step 2: Create Dashboard.vue**

```vue
<template>
  <div>
    <h2>📊 仪表盘</h2>
    <el-row :gutter="20">
      <!-- 本月收支 -->
      <el-col :span="8">
        <el-card>
          <template #header>本月收支</template>
          <div v-if="summary">
            <p>支出：<span style="color: #f56c6c;">¥{{ summary.totalExpense }}</span></p>
            <p>收入：<span style="color: #67c23a;">¥{{ summary.totalIncome }}</span></p>
            <p v-if="summary.budgetAmount > 0">
              预算剩余：<span :style="{ color: summary.budgetUsagePercent > 80 ? '#f56c6c' : '#909399' }">
                ¥{{ summary.remaining }}
              </span>
            </p>
            <el-progress
              v-if="summary.budgetUsagePercent > 0"
              :percentage="Math.round(summary.budgetUsagePercent)"
              :status="summary.budgetUsagePercent >= 80 ? 'exception' : 'success'"
            />
          </div>
          <el-empty v-else description="暂无数据" />
        </el-card>
      </el-col>

      <!-- 保修到期提醒 -->
      <el-col :span="8">
        <el-card>
          <template #header><span style="color: #e6a23c;">⚠️ 保修即将到期</span></template>
          <div v-if="warrantyItems.length > 0">
            <p v-for="item in warrantyItems" :key="item.id">
              {{ item.name }} - {{ item.purchaseDate }}
            </p>
          </div>
          <el-empty v-else description="暂无到期提醒" />
        </el-card>
      </el-col>

      <!-- 周均心情 -->
      <el-col :span="8">
        <el-card>
          <template #header>😊 本周心情</template>
          <div style="text-align: center; font-size: 48px;">
            {{ weeklyMood > 0 ? getMoodEmoji(weeklyMood) : '-' }}
          </div>
          <div style="text-align: center;">
            均分：{{ weeklyMood > 0 ? weeklyMood.toFixed(1) : '--' }}
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- 进行中项目 -->
      <el-col :span="8">
        <el-card>
          <template #header>📚 进行中项目</template>
          <div v-if="activeProjects.length > 0">
            <div v-for="p in activeProjects" :key="p.id" style="margin-bottom: 12px;">
              <span>{{ p.name }}</span>
              <el-progress :percentage="p.progress" :stroke-width="12" />
            </div>
          </div>
          <el-empty v-else description="暂无进行中项目" />
        </el-card>
      </el-col>

      <!-- 闲置物品 -->
      <el-col :span="8">
        <el-card>
          <template #header>📦 闲置物品</template>
          <div v-if="idleItems.length > 0">
            <el-tag v-for="item in idleItems" :key="item.id" style="margin: 4px;">
              {{ item.name }}
            </el-tag>
          </div>
          <el-empty v-else description="暂无闲置物品" />
        </el-card>
      </el-col>

      <!-- 久未联系 -->
      <el-col :span="8">
        <el-card>
          <template #header>👤 久未联系（{{ overdueContacts.length }}人）</template>
          <div v-if="overdueContacts.length > 0">
            <p v-for="c in overdueContacts" :key="c.id">
              {{ c.name }}（{{ c.relationship }}）- {{ c.monthsSinceLastContact }}个月未联系
            </p>
          </div>
          <el-empty v-else description="暂无久未联系" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as dashApi from '../api/dashboard'

const summary = ref(null)
const warrantyItems = ref([])
const idleItems = ref([])
const weeklyMood = ref(0)
const overdueContacts = ref([])
const activeProjects = ref([])

function getMoodEmoji(score) {
  const emojis = ['', '😢', '😟', '😐', '😊', '😄']
  return emojis[Math.round(score)] || '😐'
}

onMounted(async () => {
  const now = new Date()
  const month = `${now.getFullYear()}-${String(now.getMonth() + 1).padStart(2, '0')}`
  summary.value = await dashApi.getMonthlySummary(month)
  warrantyItems.value = await dashApi.getWarrantyExpiring()
  idleItems.value = await dashApi.getIdleItems()
  weeklyMood.value = await dashApi.getWeeklyMoodAverage()
  overdueContacts.value = await dashApi.getOverdueContacts()
  activeProjects.value = await dashApi.getActiveLearningProjects()
})
</script>
```

- [ ] **Step 3: Build to verify no errors**

Run: `cd web && npx vite build`
Expected: Build success

- [ ] **Step 4: Commit**

```bash
git add web/src/views/Dashboard.vue web/src/api/dashboard.js
git commit -m "feat: add dashboard view"
```

---

### Task 13: Frontend — Accounting View

**Files:**
- Create: `web/src/views/Accounting.vue`
- Create: `web/src/api/accounting.js`

- [ ] **Step 1: Create accounting API module**

```javascript
import request from './request'

export function getCategories() {
  return request.get('/accounting/categories')
}

export function createCategory(data) {
  return request.post('/accounting/categories', data)
}

export function getTransactions(params) {
  return request.get('/accounting/transactions', { params })
}

export function createTransaction(data) {
  return request.post('/accounting/transactions', data)
}

export function deleteTransaction(id) {
  return request.delete(`/accounting/transactions/${id}`)
}

export function getMonthlySummary(month) {
  return request.get('/accounting/summary', { params: { month } })
}

export function setBudget(data) {
  return request.post('/accounting/budget', data)
}

export function getBudget(month) {
  return request.get('/accounting/budget', { params: { month } })
}
```

- [ ] **Step 2: Create Accounting.vue**

```vue
<template>
  <div>
    <h2>💰 记账</h2>

    <el-card style="margin-bottom: 20px;">
      <template #header>本月概览</template>
      <el-row :gutter="20" v-if="summary">
        <el-col :span="6">
          <div class="stat-item">
            <div class="stat-label">总支出</div>
            <div class="stat-value" style="color: #f56c6c;">¥{{ summary.totalExpense }}</div>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="stat-item">
            <div class="stat-label">总收入</div>
            <div class="stat-value" style="color: #67c23a;">¥{{ summary.totalIncome }}</div>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="stat-item">
            <div class="stat-label">预算</div>
            <div class="stat-value">¥{{ summary.budgetAmount }}</div>
          </div>
        </el-col>
        <el-col :span="6">
          <div class="stat-item">
            <div class="stat-label">剩余</div>
            <div class="stat-value" :style="{ color: summary.budgetUsagePercent >= 80 ? '#f56c6c' : '#67c23a' }">
              ¥{{ summary.remaining }}
            </div>
          </div>
        </el-col>
      </el-row>
      <el-progress
        v-if="summary && summary.budgetAmount > 0"
        :percentage="Math.round(summary.budgetUsagePercent)"
        :status="summary.budgetUsagePercent >= 80 ? 'exception' : 'success'"
        style="margin-top: 10px;"
      />
      <div v-if="summary && summary.budgetUsagePercent >= 80" style="color: #f56c6c; margin-top: 8px;">
        ⚠️ 预算使用已超过80%，请注意控制支出
      </div>
    </el-card>

    <el-row :gutter="20">
      <el-col :span="12">
        <el-card>
          <template #header>
            <span>快速记账</span>
          </template>
          <el-form :model="form" label-width="80px">
            <el-form-item label="金额">
              <el-input-number v-model="form.amount" :min="0.01" :precision="2" style="width: 200px;" />
            </el-form-item>
            <el-form-item label="分类">
              <el-select v-model="form.categoryId" placeholder="选择分类" style="width: 200px;">
                <el-option
                  v-for="cat in categories"
                  :key="cat.id"
                  :label="cat.name"
                  :value="cat.id"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="日期">
              <el-date-picker v-model="form.date" type="date" value-format="YYYY-MM-DD" />
            </el-form-item>
            <el-form-item label="备注">
              <el-input v-model="form.note" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="submitTransaction">保存</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>

      <el-col :span="12">
        <el-card>
          <template #header>
            <span>设置预算</span>
          </template>
          <el-form :model="budgetForm" label-width="80px">
            <el-form-item label="月份">
              <el-date-picker
                v-model="budgetForm.month"
                type="month"
                value-format="YYYY-MM"
                @change="loadBudget"
              />
            </el-form-item>
            <el-form-item label="预算金额">
              <el-input-number v-model="budgetForm.amount" :min="0" :precision="2" style="width: 200px;" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="submitBudget">设置预算</el-button>
            </el-form-item>
          </el-form>
        </el-card>
      </el-col>
    </el-row>

    <el-card style="margin-top: 20px;">
      <template #header>
        <span>交易记录</span>
      </template>
      <el-table :data="transactions" stripe style="width: 100%;">
        <el-table-column prop="date" label="日期" width="120" />
        <el-table-column label="分类" width="100">
          <template #default="{ row }">{{ row.category?.name }}</template>
        </el-table-column>
        <el-table-column prop="amount" label="金额" width="120">
          <template #default="{ row }">
            <span :style="{ color: row.category?.isExpense ? '#f56c6c' : '#67c23a' }">
              {{ row.category?.isExpense ? '-' : '+' }}¥{{ row.amount }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="note" label="备注" />
        <el-table-column label="操作" width="80">
          <template #default="{ row }">
            <el-button type="danger" size="small" @click="removeTransaction(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as accApi from '../api/accounting'

const categories = ref([])
const transactions = ref([])
const summary = ref(null)

const form = ref({
  amount: 0,
  categoryId: null,
  date: new Date().toISOString().slice(0, 10),
  note: ''
})

const budgetForm = ref({
  month: new Date().toISOString().slice(0, 7),
  amount: 0
})

async function loadData() {
  const month = budgetForm.value.month
  summary.value = await accApi.getMonthlySummary(month)
  transactions.value = await accApi.getTransactions()
  categories.value = await accApi.getCategories()
}

async function loadBudget() {
  try {
    const budget = await accApi.getBudget(budgetForm.value.month)
    budgetForm.value.amount = budget.amount
  } catch {
    budgetForm.value.amount = 0
  }
  summary.value = await accApi.getMonthlySummary(budgetForm.value.month)
  transactions.value = await accApi.getTransactions()
}

async function submitTransaction() {
  const cat = categories.value.find(c => c.id === form.value.categoryId)
  await accApi.createTransaction({
    amount: form.value.amount,
    category: { id: form.value.categoryId },
    date: form.value.date,
    note: form.value.note
  })
  form.value.amount = 0
  form.value.note = ''
  loadData()
}

async function removeTransaction(id) {
  await accApi.deleteTransaction(id)
  loadData()
}

async function submitBudget() {
  await accApi.setBudget({
    month: budgetForm.value.month,
    amount: budgetForm.value.amount
  })
  loadData()
}

onMounted(loadData)
</script>

<style scoped>
.stat-item { text-align: center; }
.stat-label { font-size: 14px; color: #909399; }
.stat-value { font-size: 24px; font-weight: bold; margin-top: 4px; }
</style>
```

- [ ] **Step 3: Build**

Run: `cd web && npx vite build`
Expected: Build success

- [ ] **Step 4: Commit**

```bash
git add web/src/views/Accounting.vue web/src/api/accounting.js
git commit -m "feat: add accounting view with transaction entry and budget"
```

---

### Task 14: Frontend — Items Management View

**Files:**
- Create: `web/src/views/Items.vue`
- Create: `web/src/api/items.js`

- [ ] **Step 1: Create items API module**

```javascript
import request from './request'

export function getItems() {
  return request.get('/items')
}

export function createItem(data) {
  return request.post('/items', data)
}

export function updateItem(id, data) {
  return request.put(`/items/${id}`, data)
}

export function deleteItem(id) {
  return request.delete(`/items/${id}`)
}

export function getWarrantyExpiring() {
  return request.get('/items/warranty-expiring')
}

export function getIdleItems() {
  return request.get('/items/idle')
}
```

- [ ] **Step 2: Create Items.vue**

```vue
<template>
  <div>
    <h2>📦 物品管理</h2>

    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-card>
          <div class="alert-card">
            <div class="alert-title">保修到期提醒</div>
            <div class="alert-count" style="color: #e6a23c;">{{ warrantyItems.length }}</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div class="alert-card">
            <div class="alert-title">闲置物品</div>
            <div class="alert-count" style="color: #909399;">{{ idleItems.length }}</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-card>
      <template #header>
        <el-button type="primary" @click="dialogVisible = true">添加物品</el-button>
      </template>

      <el-table :data="items" stripe style="width: 100%;">
        <el-table-column prop="name" label="名称" />
        <el-table-column prop="purchaseDate" label="购买日期" width="120" />
        <el-table-column prop="price" label="价格" width="100" />
        <el-table-column label="保修到期" width="120">
          <template #default="{ row }">
            <span v-if="row.warrantyMonths">
              {{ row.purchaseDate ? getWarrantyEnd(row) : '-' }}
            </span>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column prop="isIdle" label="闲置" width="80">
          <template #default="{ row }">
            <el-tag v-if="row.isIdle" type="info">闲置</el-tag>
            <el-tag v-else type="success">在用</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button size="small" @click="editItem(row)">编辑</el-button>
            <el-button size="small" type="primary" @click="toggleIdle(row)">
              {{ row.isIdle ? '标记在用' : '标记闲置' }}
            </el-button>
            <el-button size="small" type="danger" @click="deleteItem(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="editing ? '编辑物品' : '添加物品'" width="400px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="购买日期">
          <el-date-picker v-model="form.purchaseDate" type="date" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="价格">
          <el-input-number v-model="form.price" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="保修期限">
          <el-input-number v-model="form.warrantyMonths" :min="0" /> 个月
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveItem">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as itemsApi from '../api/items'

const items = ref([])
const warrantyItems = ref([])
const idleItems = ref([])
const dialogVisible = ref(false)
const editing = ref(false)
const form = ref({
  id: null, name: '', purchaseDate: '', price: 0, warrantyMonths: 0
})

function getWarrantyEnd(row) {
  if (!row.purchaseDate || !row.warrantyMonths) return '-'
  const d = new Date(row.purchaseDate)
  d.setMonth(d.getMonth() + row.warrantyMonths)
  return d.toISOString().slice(0, 10)
}

async function loadData() {
  items.value = await itemsApi.getItems()
  warrantyItems.value = await itemsApi.getWarrantyExpiring()
  idleItems.value = await itemsApi.getIdleItems()
}

function editItem(row) {
  editing.value = true
  form.value = { ...row }
  dialogVisible.value = true
}

async function toggleIdle(row) {
  await itemsApi.updateItem(row.id, { ...row, isIdle: !row.isIdle })
  loadData()
}

async function saveItem() {
  if (editing.value) {
    await itemsApi.updateItem(form.value.id, form.value)
  } else {
    await itemsApi.createItem(form.value)
  }
  dialogVisible.value = false
  editing.value = false
  form.value = { id: null, name: '', purchaseDate: '', price: 0, warrantyMonths: 0 }
  loadData()
}

async function deleteItem(id) {
  await itemsApi.deleteItem(id)
  loadData()
}

onMounted(loadData)
</script>

<style scoped>
.alert-card { text-align: center; }
.alert-title { font-size: 14px; color: #909399; }
.alert-count { font-size: 32px; font-weight: bold; margin-top: 8px; }
</style>
```

- [ ] **Step 3: Build**

Run: `cd web && npx vite build`
Expected: Build success

- [ ] **Step 4: Commit**

```bash
git add web/src/views/Items.vue web/src/api/items.js
git commit -m "feat: add items management view"
```

---

### Task 15: Frontend — Health View

**Files:**
- Create: `web/src/views/Health.vue`
- Create: `web/src/api/health.js`

- [ ] **Step 1: Create health API module**

```javascript
import request from './request'

export function saveSleep(data) { return request.post('/health/sleep', data) }
export function getSleep(params) { return request.get('/health/sleep', { params }) }

export function saveWeight(data) { return request.post('/health/weight', data) }
export function getWeight(params) { return request.get('/health/weight', { params }) }

export function saveCalorie(data) { return request.post('/health/calorie', data) }
export function getCalorie(params) { return request.get('/health/calorie', { params }) }

export function saveRating(data) { return request.post('/health/rating', data) }
export function getRating(params) { return request.get('/health/rating', { params }) }
export function getAverageRating(start, end) {
  return request.get('/health/rating/average', { params: { start, end } })
}
```

- [ ] **Step 2: Create Health.vue**

```vue
<template>
  <div>
    <h2>🏃 健康</h2>

    <el-row :gutter="20">
      <!-- 睡眠 -->
      <el-col :span="12">
        <el-card>
          <template #header>😴 睡眠记录</template>
          <el-form :model="sleepForm" inline>
            <el-form-item label="日期">
              <el-date-picker v-model="sleepForm.date" type="date" value-format="YYYY-MM-DD" />
            </el-form-item>
            <el-form-item label="小时">
              <el-input-number v-model="sleepForm.hours" :min="0" :max="24" :precision="1" :step="0.5" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="saveSleep">记录</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="sleepRecords" size="small" max-height="200">
            <el-table-column prop="date" label="日期" width="120" />
            <el-table-column prop="hours" label="时长(h)" />
          </el-table>
        </el-card>
      </el-col>

      <!-- 体重 -->
      <el-col :span="12">
        <el-card>
          <template #header>⚖️ 体重记录</template>
          <el-form :model="weightForm" inline>
            <el-form-item label="日期">
              <el-date-picker v-model="weightForm.date" type="date" value-format="YYYY-MM-DD" />
            </el-form-item>
            <el-form-item label="体重(kg)">
              <el-input-number v-model="weightForm.weight" :min="20" :max="300" :precision="1" :step="0.1" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="saveWeight">记录</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="weightRecords" size="small" max-height="200">
            <el-table-column prop="date" label="日期" width="120" />
            <el-table-column prop="weight" label="体重(kg)" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top: 20px;">
      <!-- 热量 -->
      <el-col :span="12">
        <el-card>
          <template #header>🔥 热量摄入</template>
          <el-form :model="calorieForm" inline>
            <el-form-item label="日期">
              <el-date-picker v-model="calorieForm.date" type="date" value-format="YYYY-MM-DD" />
            </el-form-item>
            <el-form-item label="千卡">
              <el-input-number v-model="calorieForm.calories" :min="0" :max="10000" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="saveCalorie">记录</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="calorieRecords" size="small" max-height="200">
            <el-table-column prop="date" label="日期" width="120" />
            <el-table-column prop="calories" label="千卡" />
          </el-table>
        </el-card>
      </el-col>

      <!-- 健康自评 -->
      <el-col :span="12">
        <el-card>
          <template #header>📝 每日健康自评</template>
          <el-form :model="ratingForm" inline>
            <el-form-item label="日期">
              <el-date-picker v-model="ratingForm.date" type="date" value-format="YYYY-MM-DD" />
            </el-form-item>
            <el-form-item label="评分">
              <el-rate v-model="ratingForm.rating" :max="5" show-score />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="saveRating">记录</el-button>
            </el-form-item>
          </el-form>
          <el-table :data="ratingRecords" size="small" max-height="200">
            <el-table-column prop="date" label="日期" width="120" />
            <el-table-column label="评分">
              <template #default="{ row }">
                <el-rate :model-value="row.rating" :max="5" disabled />
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as healthApi from '../api/health'

const sleepForm = ref({ date: new Date().toISOString().slice(0, 10), hours: 8 })
const weightForm = ref({ date: new Date().toISOString().slice(0, 10), weight: 70 })
const calorieForm = ref({ date: new Date().toISOString().slice(0, 10), calories: 2000 })
const ratingForm = ref({ date: new Date().toISOString().slice(0, 10), rating: 3 })
const sleepRecords = ref([])
const weightRecords = ref([])
const calorieRecords = ref([])
const ratingRecords = ref([])

async function loadData() {
  sleepRecords.value = await healthApi.getSleep()
  weightRecords.value = await healthApi.getWeight()
  calorieRecords.value = await healthApi.getCalorie()
  ratingRecords.value = await healthApi.getRating()
}

async function saveSleep() {
  await healthApi.saveSleep(sleepForm.value)
  sleepRecords.value = await healthApi.getSleep()
}

async function saveWeight() {
  await healthApi.saveWeight(weightForm.value)
  weightRecords.value = await healthApi.getWeight()
}

async function saveCalorie() {
  await healthApi.saveCalorie(calorieForm.value)
  calorieRecords.value = await healthApi.getCalorie()
}

async function saveRating() {
  await healthApi.saveRating(ratingForm.value)
  ratingRecords.value = await healthApi.getRating()
}

onMounted(loadData)
</script>
```

- [ ] **Step 3: Build**

Run: `cd web && npx vite build`
Expected: Build success

- [ ] **Step 4: Commit**

```bash
git add web/src/views/Health.vue web/src/api/health.js
git commit -m "feat: add health view with sleep, weight, calorie, rating"
```

---

### Task 16: Frontend — Plans View

**Files:**
- Create: `web/src/views/Plans.vue`
- Create: `web/src/api/plans.js`

- [ ] **Step 1: Create plans API module**

```javascript
import request from './request'

export function getPlans() { return request.get('/plans') }
export function createPlan(data) { return request.post('/plans', data) }
export function updatePlan(id, data) { return request.put(`/plans/${id}`, data) }
export function togglePlanStatus(id, status) { return request.put(`/plans/${id}/status`, null, { params: { status } }) }
export function deletePlan(id) { return request.delete(`/plans/${id}`) }
```

- [ ] **Step 2: Create Plans.vue**

```vue
<template>
  <div>
    <h2>📅 计划</h2>

    <el-card>
      <template #header>
        <el-button type="primary" @click="dialogVisible = true">创建计划</el-button>
      </template>

      <el-table :data="plans" stripe>
        <el-table-column prop="title" label="计划" />
        <el-table-column prop="planDate" label="日期" width="120" />
        <el-table-column label="倒计时" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.countdownDays > 0" type="warning">{{ row.countdownDays }}天</el-tag>
            <el-tag v-else-if="row.countdownDays === 0" type="success">今天</el-tag>
            <el-tag v-else type="info">已过期</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="budget" label="预算" width="100">
          <template #default="{ row }">
            {{ row.budget ? '¥' + row.budget : '-' }}
          </template>
        </el-table-column>
        <el-table-column label="状态" width="100">
          <template #default="{ row }">
            <el-switch
              :model-value="row.status === 'done'"
              active-text="已去"
              inactive-text="待去"
              @change="toggleStatus(row)"
            />
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120">
          <template #default="{ row }">
            <el-button size="small" @click="editPlan(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deletePlan(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="editing ? '编辑计划' : '创建计划'" width="400px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="计划名称">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="日期">
          <el-date-picker v-model="form.planDate" type="date" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="预算">
          <el-input-number v-model="form.budget" :min="0" :precision="2" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="savePlan">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as plansApi from '../api/plans'

const plans = ref([])
const dialogVisible = ref(false)
const editing = ref(false)
const form = ref({ id: null, title: '', planDate: '', budget: 0 })

async function loadData() {
  plans.value = await plansApi.getPlans()
}

function editPlan(row) {
  editing.value = true
  form.value = { ...row }
  dialogVisible.value = true
}

async function savePlan() {
  if (editing.value) {
    await plansApi.updatePlan(form.value.id, form.value)
  } else {
    await plansApi.createPlan(form.value)
  }
  dialogVisible.value = false
  editing.value = false
  form.value = { id: null, title: '', planDate: '', budget: 0 }
  loadData()
}

async function toggleStatus(row) {
  const newStatus = row.status === 'done' ? 'pending' : 'done'
  await plansApi.togglePlanStatus(row.id, newStatus)
  loadData()
}

async function deletePlan(id) {
  await plansApi.deletePlan(id)
  loadData()
}

onMounted(loadData)
</script>
```

- [ ] **Step 3: Build**

Run: `cd web && npx vite build`
Expected: Build success

- [ ] **Step 4: Commit**

```bash
git add web/src/views/Plans.vue web/src/api/plans.js
git commit -m "feat: add plans view with countdown and status toggle"
```

---

### Task 17: Frontend — Mood View

**Files:**
- Create: `web/src/views/Mood.vue`
- Create: `web/src/api/mood.js`

- [ ] **Step 1: Create mood API module**

```javascript
import request from './request'

export function saveMood(data) { return request.post('/mood', data) }
export function getMoodByMonth(year, month) { return request.get('/mood', { params: { year, month } }) }
export function getWeeklyAverage() { return request.get('/mood/weekly-average') }
```

- [ ] **Step 2: Create Mood.vue**

```vue
<template>
  <div>
    <h2>😊 心情</h2>

    <el-row :gutter="20">
      <el-col :span="8">
        <el-card>
          <template #header>今日心情</template>
          <div style="text-align: center; padding: 20px;">
            <div style="font-size: 64px; margin-bottom: 10px;">
              {{ todayRecord ? getEmoji(todayRecord.score) : '-' }}
            </div>
            <el-rate v-model="todayScore" :max="5" @change="saveTodayMood" />
            <div style="margin-top: 10px; color: #909399;">
              点击星星记录今日心情
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="8">
        <el-card>
          <template #header>本周均分</template>
          <div style="text-align: center; padding: 20px;">
            <div style="font-size: 64px;">{{ weeklyAvg > 0 ? getEmoji(Math.round(weeklyAvg)) : '-' }}</div>
            <div style="font-size: 24px;">{{ weeklyAvg > 0 ? weeklyAvg.toFixed(1) : '--' }}</div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="8">
        <el-card>
          <template #header>月选择</template>
          <el-date-picker
            v-model="currentMonth"
            type="month"
            value-format="YYYY-MM"
            @change="loadMonthData"
            style="width: 100%;"
          />
        </el-card>
      </el-col>
    </el-row>

    <el-card style="margin-top: 20px;">
      <template #header>
        {{ currentMonth }} 心情日历
      </template>
      <div style="display: flex; flex-wrap: wrap; gap: 8px;">
        <div
          v-for="day in daysInMonth"
          :key="day"
          :style="{ width: '40px', height: '40px', display: 'flex', alignItems: 'center', justifyContent: 'center', borderRadius: '8px', backgroundColor: getDayColor(day), color: '#fff', fontWeight: 'bold', fontSize: '14px' }"
        >
          {{ day }}
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import * as moodApi from '../api/mood'

const todayRecord = ref(null)
const todayScore = ref(0)
const weeklyAvg = ref(0)
const currentMonth = ref(new Date().toISOString().slice(0, 7))
const monthRecords = ref([])

const daysInMonth = computed(() => {
  const [y, m] = currentMonth.value.split('-').map(Number)
  return new Date(y, m, 0).getDate()
})

function getEmoji(score) {
  const emojis = ['', '😢', '😟', '😐', '😊', '😄']
  return emojis[score] || '😐'
}

function getDayColor(day) {
  const [y, m] = currentMonth.value.split('-').map(Number)
  const dateStr = `${y}-${String(m).padStart(2, '0')}-${String(day).padStart(2, '0')}`
  const record = monthRecords.value.find(r => r.date === dateStr)
  if (!record) return '#ebeef5'  // no data
  const colors = ['', '#e74c3c', '#e67e22', '#f1c40f', '#2ecc71', '#27ae60']
  return colors[record.score] || '#ebeef5'
}

async function saveTodayMood(score) {
  const todayStr = new Date().toISOString().slice(0, 10)
  await moodApi.saveMood({ date: todayStr, score })
  await loadMonthData()
  weeklyAvg.value = await moodApi.getWeeklyAverage()
}

async function loadMonthData() {
  const [y, m] = currentMonth.value.split('-').map(Number)
  monthRecords.value = await moodApi.getMoodByMonth(y, m)
  const todayStr = new Date().toISOString().slice(0, 10)
  todayRecord.value = monthRecords.value.find(r => r.date === todayStr) || null
  todayScore.value = todayRecord.value ? todayRecord.value.score : 0
}

onMounted(async () => {
  await loadMonthData()
  weeklyAvg.value = await moodApi.getWeeklyAverage()
})
</script>
```

- [ ] **Step 3: Build**

Run: `cd web && npx vite build`
Expected: Build success

- [ ] **Step 4: Commit**

```bash
git add web/src/views/Mood.vue web/src/api/mood.js
git commit -m "feat: add mood view with calendar and weekly average"
```

---

### Task 18: Frontend — Time Tracking View

**Files:**
- Create: `web/src/views/TimeTracking.vue`
- Create: `web/src/api/time.js`

- [ ] **Step 1: Create time API module**

```javascript
import request from './request'

export function getTimeRecords(date) { return request.get('/time', { params: { date } }) }
export function saveTimeRecord(data) { return request.post('/time', data) }
export function deleteTimeRecord(id) { return request.delete(`/time/${id}`) }
export function getWeeklyStats() { return request.get('/time/stats') }
export function getDailyRing(date) { return request.get('/time/daily-ring', { params: { date } }) }
```

- [ ] **Step 2: Create TimeTracking.vue**

```vue
<template>
  <div>
    <h2>⏰ 时间开销</h2>

    <el-row :gutter="20">
      <el-col :span="12">
        <el-card>
          <template #header>
            每日记录
            <el-date-picker
              v-model="currentDate"
              type="date"
              value-format="YYYY-MM-DD"
              @change="loadDayData"
              style="width: 140px; margin-left: 10px;"
            />
          </template>
          <el-form :model="form" inline>
            <el-form-item label="类别">
              <el-select v-model="form.category" style="width: 120px;">
                <el-option label="工作" value="工作" />
                <el-option label="睡眠" value="睡眠" />
                <el-option label="娱乐" value="娱乐" />
                <el-option label="其他" value="其他" />
              </el-select>
            </el-form-item>
            <el-form-item label="小时">
              <el-input-number v-model="form.hours" :min="0.5" :max="24" :step="0.5" :precision="1" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="saveRecord">添加</el-button>
            </el-form-item>
          </el-form>

          <el-table :data="dayRecords" size="small">
            <el-table-column prop="category" label="类别" width="100" />
            <el-table-column prop="hours" label="小时" width="100" />
            <el-table-column label="操作" width="80">
              <template #default="{ row }">
                <el-button size="small" type="danger" @click="removeRecord(row.id)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>

          <div style="margin-top: 10px; color: #909399;">
            合计：{{ totalHours }}小时
          </div>
        </el-card>
      </el-col>

      <el-col :span="12">
        <el-card>
          <template #header>24小时分布</template>
          <div ref="ringChart" style="height: 300px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-card style="margin-top: 20px;">
      <template #header>本周时间占比统计</template>
      <div ref="barChart" style="height: 300px;"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch, nextTick } from 'vue'
import * as echarts from 'echarts'
import * as timeApi from '../api/time'

const currentDate = ref(new Date().toISOString().slice(0, 10))
const dayRecords = ref([])
const weeklyStats = ref([])
const ringChart = ref(null)
const barChart = ref(null)

const form = ref({ category: '工作', hours: 8 })

const totalHours = computed(() => {
  return dayRecords.value.reduce((s, r) => s + r.hours, 0)
})

async function loadDayData() {
  dayRecords.value = await timeApi.getTimeRecords(currentDate.value)
  weeklyStats.value = await timeApi.getWeeklyStats()
  nextTick(initCharts)
}

async function saveRecord() {
  await timeApi.saveTimeRecord({
    date: currentDate.value,
    category: form.value.category,
    hours: form.value.hours
  })
  loadDayData()
}

async function removeRecord(id) {
  await timeApi.deleteTimeRecord(id)
  loadDayData()
}

function initCharts() {
  if (!ringChart.value) return
  const ring = echarts.init(ringChart.value)
  const ringData = dayRecords.value.map(r => ({ name: r.category, value: r.hours }))
  ring.setOption({
    tooltip: { trigger: 'item' },
    series: [{
      type: 'pie',
      radius: ['40%', '70%'],
      data: ringData.length > 0 ? ringData : [{ name: '无数据', value: 1 }],
      label: { show: true }
    }]
  })

  if (!barChart.value) return
  const bar = echarts.init(barChart.value)
  const categories = [...new Set(weeklyStats.value.map(s => s[0]))]
  const data = categories.map(c => {
    const found = weeklyStats.value.find(s => s[0] === c)
    return { name: c, value: found ? found[1] : 0 }
  })
  bar.setOption({
    tooltip: { trigger: 'axis' },
    xAxis: { type: 'category', data: data.map(d => d.name) },
    yAxis: { type: 'value', name: '小时' },
    series: [{ type: 'bar', data: data.map(d => d.value) }]
  })
}

watch(ringChart, () => { if (ringChart.value) nextTick(initCharts) })
watch(barChart, () => { if (barChart.value) nextTick(initCharts) })

onMounted(loadDayData)
</script>
```

- [ ] **Step 3: Build**

Run: `cd web && npx vite build`
Expected: Build success

- [ ] **Step 4: Commit**

```bash
git add web/src/views/TimeTracking.vue web/src/api/time.js
git commit -m "feat: add time tracking view with ECharts ring and bar charts"
```

---

### Task 19: Frontend — Learning Projects View

**Files:**
- Create: `web/src/views/Learning.vue`
- Create: `web/src/api/learning.js`

- [ ] **Step 1: Create learning API module**

```javascript
import request from './request'

export function getProjects() { return request.get('/learning') }
export function getActiveProjects() { return request.get('/learning/active') }
export function createProject(data) { return request.post('/learning', data) }
export function updateProject(id, data) { return request.put(`/learning/${id}`, data) }
export function updateProgress(id, progress) { return request.put(`/learning/${id}/progress`, null, { params: { progress } }) }
export function deleteProject(id) { return request.delete(`/learning/${id}`) }
```

- [ ] **Step 2: Create Learning.vue**

```vue
<template>
  <div>
    <h2>📚 技能/兴趣</h2>

    <el-card>
      <template #header>
        <el-button type="primary" @click="dialogVisible = true">创建学习项目</el-button>
      </template>

      <el-table :data="projects" stripe>
        <el-table-column prop="name" label="名称" />
        <el-table-column prop="type" label="类型" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.type === 'book'" type="primary">书籍</el-tag>
            <el-tag v-else-if="row.type === 'course'" type="success">课程</el-tag>
            <el-tag v-else-if="row.type === 'skill'" type="warning">技能</el-tag>
            <span v-else>{{ row.type }}</span>
          </template>
        </el-table-column>
        <el-table-column label="进度" width="250">
          <template #default="{ row }">
            <el-progress :percentage="row.progress" :stroke-width="15" />
          </template>
        </el-table-column>
        <el-table-column prop="isActive" label="状态" width="80">
          <template #default="{ row }">
            <el-tag v-if="row.isActive" type="success">进行中</el-tag>
            <el-tag v-else type="info">已完成</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button size="small" @click="editProject(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="removeProject(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="editing ? '编辑项目' : '创建学习项目'" width="400px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="类型">
          <el-select v-model="form.type" style="width: 200px;">
            <el-option label="书籍" value="book" />
            <el-option label="课程" value="course" />
            <el-option label="技能" value="skill" />
          </el-select>
        </el-form-item>
        <el-form-item label="进度">
          <el-slider v-model="form.progress" :min="0" :max="100" show-input />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveProject">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as learningApi from '../api/learning'

const projects = ref([])
const dialogVisible = ref(false)
const editing = ref(false)
const form = ref({ id: null, name: '', type: 'book', progress: 0 })

async function loadData() {
  projects.value = await learningApi.getProjects()
}

function editProject(row) {
  editing.value = true
  form.value = { ...row }
  dialogVisible.value = true
}

async function saveProject() {
  if (editing.value) {
    await learningApi.updateProject(form.value.id, form.value)
  } else {
    await learningApi.createProject(form.value)
  }
  dialogVisible.value = false
  editing.value = false
  form.value = { id: null, name: '', type: 'book', progress: 0 }
  loadData()
}

async function removeProject(id) {
  await learningApi.deleteProject(id)
  loadData()
}

onMounted(loadData)
</script>
```

- [ ] **Step 3: Build**

Run: `cd web && npx vite build`
Expected: Build success

- [ ] **Step 4: Commit**

```bash
git add web/src/views/Learning.vue web/src/api/learning.js
git commit -m "feat: add learning projects view"
```

---

### Task 20: Frontend — Contacts View

**Files:**
- Create: `web/src/views/Contacts.vue`
- Create: `web/src/api/contacts.js`

- [ ] **Step 1: Create contacts API module**

```javascript
import request from './request'

export function getContacts() { return request.get('/contacts') }
export function createContact(data) { return request.post('/contacts', data) }
export function updateContact(id, data) { return request.put(`/contacts/${id}`, data) }
export function recordContact(id) { return request.put(`/contacts/${id}/contact`) }
export function deleteContact(id) { return request.delete(`/contacts/${id}`) }
export function getOverdueContacts(months = 3) { return request.get('/contacts/overdue', { params: { months } }) }
```

- [ ] **Step 2: Create Contacts.vue**

```vue
<template>
  <div>
    <h2>👤 关系维护</h2>

    <el-card>
      <template #header>
        <el-button type="primary" @click="dialogVisible = true">添加联系人</el-button>
      </template>

      <el-table :data="contacts" stripe>
        <el-table-column prop="name" label="姓名" width="120" />
        <el-table-column prop="relationship" label="关系" width="120" />
        <el-table-column prop="lastContactDate" label="上次联系" width="130" />
        <el-table-column label="未联系" width="100">
          <template #default="{ row }">
            <el-tag
              v-if="row.monthsSinceLastContact >= 3"
              type="danger"
            >
              {{ row.monthsSinceLastContact }}个月
            </el-tag>
            <span v-else>{{ row.monthsSinceLastContact }}个月</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button size="small" type="success" @click="recordedContact(row)">联系过了</el-button>
            <el-button size="small" @click="editContact(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="removeContact(row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="editing ? '编辑联系人' : '添加联系人'" width="400px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="姓名">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="关系">
          <el-input v-model="form.relationship" placeholder="朋友/家人/同事..." />
        </el-form-item>
        <el-form-item label="上次联系日期">
          <el-date-picker v-model="form.lastContactDate" type="date" value-format="YYYY-MM-DD" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveContact">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import * as contactsApi from '../api/contacts'

const contacts = ref([])
const dialogVisible = ref(false)
const editing = ref(false)
const form = ref({ id: null, name: '', relationship: '', lastContactDate: '' })

async function loadData() {
  contacts.value = await contactsApi.getContacts()
}

function editContact(row) {
  editing.value = true
  form.value = { ...row }
  dialogVisible.value = true
}

async function saveContact() {
  if (editing.value) {
    await contactsApi.updateContact(form.value.id, form.value)
  } else {
    await contactsApi.createContact(form.value)
  }
  dialogVisible.value = false
  editing.value = false
  form.value = { id: null, name: '', relationship: '', lastContactDate: '' }
  loadData()
}

async function recordedContact(row) {
  await contactsApi.recordContact(row.id)
  loadData()
}

async function removeContact(id) {
  await contactsApi.deleteContact(id)
  loadData()
}

onMounted(loadData)
</script>
```

- [ ] **Step 3: Build**

Run: `cd web && npx vite build`
Expected: Build success

- [ ] **Step 4: Commit**

```bash
git add web/src/views/Contacts.vue web/src/api/contacts.js
git commit -m "feat: add relationship management view"
```

---

### Task 21: Integration Test — Start Backend and Verify API

**Files:** (no new files, test all APIs)

- [ ] **Step 1: Start backend server**

Run: `cd server && mvn spring-boot:run`
Expected: Server starts on port 8080, MySQL tables auto-created

- [ ] **Step 2: Test accounting APIs**

```bash
# List categories
curl -s http://localhost:8080/api/accounting/categories | head -50

# Create a transaction
curl -s -X POST http://localhost:8080/api/accounting/transactions \
  -H "Content-Type: application/json" \
  -d '{"amount": 100, "category": {"id": 1}, "date": "2026-05-01", "note": "午餐"}'

# Get monthly summary
curl -s "http://localhost:8080/api/accounting/summary?month=2026-05"

# Set budget
curl -s -X POST http://localhost:8080/api/accounting/budget \
  -H "Content-Type: application/json" \
  -d '{"month": "2026-05", "amount": 5000}'
```

Expected: All return valid JSON with no errors

- [ ] **Step 3: Test other module APIs**

```bash
# Items
curl -s -X POST http://localhost:8080/api/items \
  -H "Content-Type: application/json" \
  -d '{"name":"笔记本电脑","purchaseDate":"2025-05-01","price":8000,"warrantyMonths":24}'

# Plans
curl -s -X POST http://localhost:8080/api/plans \
  -H "Content-Type: application/json" \
  -d '{"title":"五一旅行","planDate":"2026-05-05","budget":3000}'

# Mood
curl -s -X POST http://localhost:8080/api/mood \
  -H "Content-Type: application/json" \
  -d '{"date":"2026-05-01","score":4}'

# Time
curl -s -X POST http://localhost:8080/api/time \
  -H "Content-Type: application/json" \
  -d '{"date":"2026-05-01","category":"工作","hours":8}'

# Learning
curl -s -X POST http://localhost:8080/api/learning \
  -H "Content-Type: application/json" \
  -d '{"name":"Vue3实战","type":"course","progress":30}'

# Contacts
curl -s -X POST http://localhost:8080/api/contacts \
  -H "Content-Type: application/json" \
  -d '{"name":"张三","relationship":"朋友","lastContactDate":"2026-01-15"}'

# Health
curl -s -X POST http://localhost:8080/api/health/sleep \
  -H "Content-Type: application/json" \
  -d '{"date":"2026-05-01","hours":7.5}'
```

Expected: All return 200 OK with valid JSON

- [ ] **Step 4: Start frontend dev server and verify**

Run: `cd web && npx vite --host`
Expected: Vite dev server runs on port 3000

Open: http://localhost:3000 in browser — dashboard loads without errors in console

- [ ] **Step 5: Final commit**

```bash
git add -A
git commit -m "chore: integration test and final adjustments"
```

---

## Self-Review

**1. Spec coverage:**
- Task 1-2: Project setup and infrastructure (CORS, DB)
- Task 3: Accounting module (quick entry + budget + monthly stats + 80% warning) ✓
- Task 4: Item management (add item + warranty expiring + idle marking) ✓
- Task 5: Health module (sleep, weight, calorie, daily rating) ✓
- Task 6: Plan module (create + countdown + status) ✓
- Task 7: Mood module (daily score + calendar + weekly trend) ✓
- Task 8: Time tracking module (daily entry + ring chart + weekly stats) ✓
- Task 9: Learning/skills module (create project + progress bar) ✓
- Task 10: Relationship module (add contact + last contact date + overdue reminder) ✓
- Task 11-20: All frontend views matching each backend module ✓
- Task 21: Integration test covering all APIs ✓

**2. No placeholders —** every step has complete code.

**3. Type consistency —** entity field names match across controller/service/repository layers. API paths in frontend requests match backend `@RequestMapping` values (e.g., `/api/accounting`, `/api/items`).
