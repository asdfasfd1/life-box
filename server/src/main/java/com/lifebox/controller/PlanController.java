package com.lifebox.controller;

import com.lifebox.entity.Plan;
import com.lifebox.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class PlanController {
    @Autowired
    private PlanRepository planRepository;
    @GetMapping
    public List<Plan> listAll() { return planRepository.findAllByOrderByPlanDateAsc(); }
    @PostMapping
    public Plan create(@RequestBody Plan plan) { return planRepository.save(plan); }
    @PutMapping("/{id}")
    public Plan update(@PathVariable Long id, @RequestBody Plan plan) {
        Plan existing = planRepository.findById(id).orElseThrow(() -> new RuntimeException("Plan not found: " + id));
        existing.setTitle(plan.getTitle()); existing.setPlanDate(plan.getPlanDate());
        existing.setBudget(plan.getBudget()); existing.setStatus(plan.getStatus());
        return planRepository.save(existing);
    }
    @PutMapping("/{id}/status")
    public ResponseEntity<Void> toggleStatus(@PathVariable Long id, @RequestParam String status) {
        Plan plan = planRepository.findById(id).orElseThrow(() -> new RuntimeException("Plan not found: " + id));
        plan.setStatus(status); planRepository.save(plan);
        return ResponseEntity.ok().build();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { planRepository.deleteById(id); return ResponseEntity.ok().build(); }
}
