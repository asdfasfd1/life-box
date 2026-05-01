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
    private String category;
    @Column(name = "hours", nullable = false)
    private Double hours;
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
