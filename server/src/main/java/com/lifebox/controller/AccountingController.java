package com.lifebox.controller;

import com.lifebox.dto.MonthlySummaryDTO;
import com.lifebox.entity.*;
import com.lifebox.repository.*;
import com.lifebox.service.AccountingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/accounting")
public class AccountingController {

    @Autowired
    private AccountingService accountingService;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private BudgetRepository budgetRepository;

    @GetMapping("/categories")
    public List<Category> listCategories() {
        return categoryRepository.findAll();
    }

    @PostMapping("/categories")
    public Category createCategory(@RequestBody Category category) {
        return categoryRepository.save(category);
    }

    @GetMapping("/transactions")
    public List<Transaction> listTransactions(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        if (start == null) start = LocalDate.now().withDayOfMonth(1);
        if (end == null) end = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
        return transactionRepository.findByDateBetweenOrderByDateDesc(start, end);
    }

    @PostMapping("/transactions")
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return accountingService.createTransaction(transaction);
    }

    @DeleteMapping("/transactions/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        accountingService.deleteTransaction(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/summary")
    public MonthlySummaryDTO summary(@RequestParam(defaultValue = "#{T(java.time.YearMonth).now().toString()}") String month) {
        return accountingService.getMonthlySummary(month);
    }

    @PostMapping("/budget")
    public Budget setBudget(@RequestBody Budget budget) {
        return accountingService.setBudget(budget);
    }

    @GetMapping("/budget")
    public ResponseEntity<Budget> getBudget(@RequestParam String month) {
        return budgetRepository.findByMonth(month)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
