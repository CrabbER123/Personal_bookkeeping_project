package com.ityihang.service.impl;

import com.ityihang.dto.LoginRequest;
import com.ityihang.dto.RegisterRequest;
import com.ityihang.dto.UserResponse;
import com.ityihang.mapper.UserMapper;
import com.ityihang.pojo.User;
 import com.ityihang.service.UserService;
 import org.springframework.transaction.annotation.Transactional;
import com.ityihang.util.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

 @Service
 @Transactional
public class UserServiceImpl implements UserService {

    //注入usermapper
    public final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /*
    * 登录模块：
    * 1.根据用户名查找用户是否存在
    * 若不存在抛出异常，提示用户
    * 2.校验用户提供的密码加密后与数据库中的加密密码是否一致
    * 若不一致抛出异常，提示用户
    * 3.通过id生成令牌
    * 4.添加并返回响应类
    * */
    @Override
    public UserResponse login(LoginRequest loginRequest) {

        User user = userMapper.findByUsername(loginRequest.getUsername());
        // 错误信息统一用"用户名或密码错误"避免泄露用户是否存在
        if(user == null){
            throw new RuntimeException("用户名或者密码错误");
        }

        if(!(passwordEncoder.matches(loginRequest.getPassword(), user.getPasswordHash()))){
            throw new RuntimeException("用户名或者密码错误");
        }

        String token = new JwtUtil().generateToken(user.getId());

        return new UserResponse
                (user.getId(),user.getUsername(),user.getEmail(),token);

    }


    /*
    * 注册模块：
    * 1.通过用户名查找用户是否存在
    * 若存在，抛出错误并提醒用户
    * 2.将密码加密后存入数据库
    *
    * */

    // 用 BCrypt 而不是 MD5 是为了防止彩虹表攻击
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

    //通过用户名查找用户
    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }
    //通过id查找用户
    @Override
    public User findById(Integer id) {
        return userMapper.findById(id);
    }
}
