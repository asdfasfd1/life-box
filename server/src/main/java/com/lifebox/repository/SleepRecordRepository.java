package com.lifebox.repository;

import com.lifebox.entity.SleepRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SleepRecordRepository extends JpaRepository<SleepRecord, Long> {
    List<SleepRecord> findByDateBetweenOrderByDateDesc(LocalDate start, LocalDate end);
    Optional<SleepRecord> findByDate(LocalDate date);
}
