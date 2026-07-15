package com.ityihang.pojo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    private Integer id;
    private String username;
    private String passwordHash;
    private String email;
    private LocalDateTime createTime;
}