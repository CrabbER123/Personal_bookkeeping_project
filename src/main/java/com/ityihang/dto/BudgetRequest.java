package com.ityihang.dto;

import lombok.Data;

@Data
public class BudgetRequest {
    private Integer categoryId;
    private java.math.BigDecimal amount;
    private Integer month;
    private Integer year;
}