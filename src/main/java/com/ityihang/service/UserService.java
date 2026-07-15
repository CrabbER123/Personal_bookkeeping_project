package com.ityihang.service;

import com.ityihang.dto.LoginRequest;
import com.ityihang.dto.RegisterRequest;
import com.ityihang.dto.UserResponse;
import com.ityihang.pojo.User;

public interface UserService {

    UserResponse login(LoginRequest loginRequest);



    void add(RegisterRequest registerRequest);

    User findByUsername(String username);

    User findById(Integer id);
}
