package com.ityihang.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MonthlyStatsResponse{
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private List<CategoryStats> details;
}
