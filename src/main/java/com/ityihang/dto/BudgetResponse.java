package com.ityihang.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BudgetResponse {
    private Integer id;
    private Integer categoryId;
    private String categoryName;
    private BigDecimal amount;
    private BigDecimal spent;
    private BigDecimal remaining;
    private Integer month;
    private Integer year;
    private boolean overBudget;
}