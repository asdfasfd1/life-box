package com.lifebox.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class MonthlySummaryDTO {
    private BigDecimal totalExpense;
    private BigDecimal totalIncome;
    private BigDecimal budgetAmount;
    private BigDecimal remaining;
    private Double budgetUsagePercent;
}
