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
