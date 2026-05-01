package com.lifebox.controller;

import com.lifebox.entity.TimeRecord;
import com.lifebox.repository.TimeRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/time")
public class TimeController {
    @Autowired
    private TimeRecordRepository timeRepo;
    @GetMapping
    public List<TimeRecord> listByDate(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        if (date == null) date = LocalDate.now();
        return timeRepo.findByDate(date);
    }
    @PostMapping
    public TimeRecord save(@RequestBody TimeRecord record) { return timeRepo.save(record); }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { timeRepo.deleteById(id); }
    @GetMapping("/stats")
    public List<Object[]> weeklyStats() {
        LocalDate end = LocalDate.now();
        LocalDate start = end.minusDays(6);
        return timeRepo.sumByCategoryBetween(start, end);
    }
    @GetMapping("/daily-ring")
    public List<Object[]> dailyRing(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        if (date == null) date = LocalDate.now();
        return timeRepo.sumByCategoryBetween(date, date);
    }
}
