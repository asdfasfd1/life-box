package com.lifebox.controller;

import com.lifebox.entity.MoodRecord;
import com.lifebox.repository.MoodRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/mood")
public class MoodController {
    @Autowired
    private MoodRecordRepository moodRepo;
    @PostMapping
    public MoodRecord save(@RequestBody MoodRecord record) {
        moodRepo.findByDate(record.getDate()).ifPresent(existing -> record.setId(existing.getId()));
        return moodRepo.save(record);
    }
    @GetMapping
    public List<MoodRecord> listByMonth(@RequestParam int year, @RequestParam int month) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
        return moodRepo.findByDateBetweenOrderByDateAsc(start, end);
    }
    @GetMapping("/weekly-average")
    public ResponseEntity<Double> weeklyAverage() {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(6);
        Double avg = moodRepo.averageScoreBetween(start, end);
        return ResponseEntity.ok(avg != null ? avg : 0.0);
    }
}
