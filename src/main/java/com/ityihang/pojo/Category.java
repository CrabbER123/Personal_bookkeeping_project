package com.ityihang.pojo;

import lombok.Data;

@Data
public class Category {
    private Integer id;
    private Integer userId;
    private String name;
    private String type;
    private Integer sortOrder;


}
