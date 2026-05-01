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
