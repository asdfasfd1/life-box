package com.lifebox.controller;

import com.lifebox.entity.LearningProject;
import com.lifebox.repository.LearningProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/learning")
public class LearningProjectController {
    @Autowired
    private LearningProjectRepository repo;
    @GetMapping
    public List<LearningProject> listAll() { return repo.findAllByOrderByCreatedAtDesc(); }
    @GetMapping("/active")
    public List<LearningProject> listActive() { return repo.findByIsActiveTrueOrderByCreatedAtDesc(); }
    @PostMapping
    public LearningProject create(@RequestBody LearningProject project) { return repo.save(project); }
    @PutMapping("/{id}/progress")
    public ResponseEntity<Void> updateProgress(@PathVariable Long id, @RequestParam Integer progress) {
        LearningProject project = repo.findById(id).orElseThrow(() -> new RuntimeException("Project not found: " + id));
        project.setProgress(progress); repo.save(project);
        return ResponseEntity.ok().build();
    }
    @PutMapping("/{id}")
    public LearningProject update(@PathVariable Long id, @RequestBody LearningProject project) {
        LearningProject existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Project not found: " + id));
        existing.setName(project.getName()); existing.setType(project.getType());
        existing.setProgress(project.getProgress()); existing.setIsActive(project.getIsActive());
        return repo.save(existing);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { repo.deleteById(id); return ResponseEntity.ok().build(); }
}
