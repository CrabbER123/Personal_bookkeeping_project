package com.ityihang.dto;

import lombok.Data;

@Data
public class CategoryRequest {
    private String name;
    private String type;
    private Integer sortOrder;
}
