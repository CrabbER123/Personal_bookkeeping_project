package com.ityihang.service;

import com.ityihang.dto.RegisterRequest;
import com.ityihang.pojo.User;

public interface UserService {

    void add(RegisterRequest registerRequest);

    User findByUsername(String username);

    User findById(Integer id);
}
