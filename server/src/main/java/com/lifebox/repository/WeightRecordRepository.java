package com.lifebox.repository;

import com.lifebox.entity.WeightRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface WeightRecordRepository extends JpaRepository<WeightRecord, Long> {
    List<WeightRecord> findByDateBetweenOrderByDateDesc(LocalDate start, LocalDate end);
    Optional<WeightRecord> findByDate(LocalDate date);
}
