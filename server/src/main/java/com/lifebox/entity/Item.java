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
