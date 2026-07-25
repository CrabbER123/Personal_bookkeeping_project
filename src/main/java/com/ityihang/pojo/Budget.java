package com.ityihang.pojo;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Budget {
    private Integer id;
    private Integer userId;
    private Integer categoryId;
    private BigDecimal amount;
    private Integer month;
    private Integer year;
    private LocalDateTime createdAt;
    private String categoryName;
    private BigDecimal spent;
}