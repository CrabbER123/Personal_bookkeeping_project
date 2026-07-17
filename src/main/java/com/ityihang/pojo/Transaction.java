package com.ityihang.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
    private Integer id;
    private Integer userId;
    private Integer categoryId;
    private Double amount;
    private String type;
    private String note;
    private LocalDate transactionDate;
    private LocalDateTime createdAt;

    private String categoryName;
}
