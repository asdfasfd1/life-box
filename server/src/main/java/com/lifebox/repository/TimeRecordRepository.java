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
