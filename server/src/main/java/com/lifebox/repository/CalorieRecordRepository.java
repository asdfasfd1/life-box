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
