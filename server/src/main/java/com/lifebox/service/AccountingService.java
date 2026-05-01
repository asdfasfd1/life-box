package com.lifebox.service;

import com.lifebox.dto.MonthlySummaryDTO;
import com.lifebox.entity.*;
import com.lifebox.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

@Service
public class AccountingService {

    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private BudgetRepository budgetRepository;

    public MonthlySummaryDTO getMonthlySummary(String yearMonth) {
        YearMonth ym = YearMonth.parse(yearMonth);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();

        BigDecimal expense = transactionRepository.sumExpenseByDateBetween(start, end);
        BigDecimal income = transactionRepository.sumIncomeByDateBetween(start, end);

        BigDecimal budgetAmount = budgetRepository.findByMonth(yearMonth)
                .map(Budget::getAmount)
                .orElse(BigDecimal.ZERO);

        BigDecimal remaining = budgetAmount.compareTo(BigDecimal.ZERO) > 0
                ? budgetAmount.subtract(expense)
                : BigDecimal.ZERO;

        double usagePercent = budgetAmount.compareTo(BigDecimal.ZERO) > 0
                ? expense.divide(budgetAmount, 4, BigDecimal.ROUND_HALF_UP).multiply(BigDecimal.valueOf(100)).doubleValue()
                : 0.0;

        return new MonthlySummaryDTO(expense, income, budgetAmount, remaining, usagePercent);
    }

    public Transaction createTransaction(Transaction transaction) {
        transaction.setDate(transaction.getDate() != null ? transaction.getDate() : LocalDate.now());
        return transactionRepository.save(transaction);
    }

    public void deleteTransaction(Long id) {
        transactionRepository.deleteById(id);
    }

    public Budget setBudget(Budget budget) {
        budgetRepository.findByMonth(budget.getMonth())
                .ifPresent(existing -> budget.setId(existing.getId()));
        return budgetRepository.save(budget);
    }
}
