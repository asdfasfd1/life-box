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
