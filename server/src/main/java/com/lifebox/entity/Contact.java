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
