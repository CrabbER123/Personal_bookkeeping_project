package com.ityihang.dto;


import lombok.Data;

@Data
public class CategoryResponse {
    private Integer id;
    private String name;
    private String type;       // "income" 或 "expense"
    private Integer sortOrder;
}
