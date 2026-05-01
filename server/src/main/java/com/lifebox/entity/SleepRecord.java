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
