package com.ityihang.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CategoryStats {
    private String categoryName;
    private BigDecimal amount;
    private String type;
    private double percentage;
}
