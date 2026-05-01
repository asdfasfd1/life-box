package com.lifebox.repository;

import com.lifebox.entity.HealthRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface HealthRatingRepository extends JpaRepository<HealthRating, Long> {
    Optional<HealthRating> findByDate(LocalDate date);
    List<HealthRating> findByDateBetweenOrderByDateDesc(LocalDate start, LocalDate end);
    @Query("SELECT AVG(h.rating) FROM HealthRating h WHERE h.date BETWEEN :start AND :end")
    Double averageRatingBetween(LocalDate start, LocalDate end);
}
