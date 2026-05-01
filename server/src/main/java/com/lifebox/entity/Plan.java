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
    private String status = "pending";
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    public long getCountdownDays() {
        return ChronoUnit.DAYS.between(LocalDate.now(), planDate);
    }
}
