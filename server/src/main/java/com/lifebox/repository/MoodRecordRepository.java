package com.lifebox.repository;

import com.lifebox.entity.MoodRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MoodRecordRepository extends JpaRepository<MoodRecord, Long> {
    List<MoodRecord> findByDateBetweenOrderByDateAsc(LocalDate start, LocalDate end);
    Optional<MoodRecord> findByDate(LocalDate date);
    @Query("SELECT AVG(m.score) FROM MoodRecord m WHERE m.date BETWEEN :start AND :end")
    Double averageScoreBetween(LocalDate start, LocalDate end);
}
