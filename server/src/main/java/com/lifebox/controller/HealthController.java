package com.lifebox.controller;

import com.lifebox.entity.*;
import com.lifebox.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/health")
public class HealthController {
    @Autowired private SleepRecordRepository sleepRepo;
    @Autowired private WeightRecordRepository weightRepo;
    @Autowired private CalorieRecordRepository calorieRepo;
    @Autowired private HealthRatingRepository ratingRepo;

    @PostMapping("/sleep")
    public SleepRecord saveSleep(@RequestBody SleepRecord record) {
        sleepRepo.findByDate(record.getDate()).ifPresent(existing -> record.setId(existing.getId()));
        return sleepRepo.save(record);
    }

    @GetMapping("/sleep")
    public List<SleepRecord> listSleep(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        if (start == null) start = LocalDate.now().withDayOfMonth(1);
        if (end == null) end = LocalDate.now();
        return sleepRepo.findByDateBetweenOrderByDateDesc(start, end);
    }

    @PostMapping("/weight")
    public WeightRecord saveWeight(@RequestBody WeightRecord record) {
        weightRepo.findByDate(record.getDate()).ifPresent(existing -> record.setId(existing.getId()));
        return weightRepo.save(record);
    }

    @GetMapping("/weight")
    public List<WeightRecord> listWeight(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        if (start == null) start = LocalDate.now().withDayOfMonth(1);
        if (end == null) end = LocalDate.now();
        return weightRepo.findByDateBetweenOrderByDateDesc(start, end);
    }

    @PostMapping("/calorie")
    public CalorieRecord saveCalorie(@RequestBody CalorieRecord record) {
        calorieRepo.findByDate(record.getDate()).ifPresent(existing -> record.setId(existing.getId()));
        return calorieRepo.save(record);
    }

    @GetMapping("/calorie")
    public List<CalorieRecord> listCalorie(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        if (start == null) start = LocalDate.now().withDayOfMonth(1);
        if (end == null) end = LocalDate.now();
        return calorieRepo.findByDateBetweenOrderByDateDesc(start, end);
    }

    @PostMapping("/rating")
    public HealthRating saveRating(@RequestBody HealthRating record) {
        ratingRepo.findByDate(record.getDate()).ifPresent(existing -> record.setId(existing.getId()));
        return ratingRepo.save(record);
    }

    @GetMapping("/rating")
    public List<HealthRating> listRating(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        if (start == null) start = LocalDate.now().withDayOfMonth(1);
        if (end == null) end = LocalDate.now();
        return ratingRepo.findByDateBetweenOrderByDateDesc(start, end);
    }

    @GetMapping("/rating/average")
    public ResponseEntity<Double> averageRating(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        Double avg = ratingRepo.averageRatingBetween(start, end);
        return ResponseEntity.ok(avg != null ? avg : 0.0);
    }
}
