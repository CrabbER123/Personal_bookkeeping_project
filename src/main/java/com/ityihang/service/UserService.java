package com.ityihang.service;

import com.ityihang.dto.LoginRequest;
import com.ityihang.dto.RegisterRequest;
import com.ityihang.dto.UserResponse;
import com.ityihang.pojo.User;

public interface UserService {

    //登录
    UserResponse login(LoginRequest loginRequest);
    //注册
    void add(RegisterRequest registerRequest);
    //用户名查找
    User findByUsername(String username);
    //id查找
    User findById(Integer id);
}
