package com.ityihang.service.impl;

import com.ityihang.dto.RegisterRequest;
import com.ityihang.mapper.UserMapper;
import com.ityihang.pojo.User;
import com.ityihang.service.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService {
    public final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }



    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    @Override
    public void add(RegisterRequest registerRequest) {

        //查看用户是否存在
        if(findByUsername(registerRequest.getUsername()) != null){
            throw new RuntimeException("用户已存在");
        }
        //不存在，加密密码，存入user
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setEmail(registerRequest.getEmail());
        user.setPasswordHash(passwordEncoder.encode(registerRequest.getPassword()));//加密密码
        user.setCreateTime(LocalDateTime.now());

        userMapper.add(user);
    }

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public User findById(Integer id) {
        return userMapper.findById(id);
    }
}
