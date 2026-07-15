package com.ityihang.controller;

import com.ityihang.dto.LoginRequest;
import com.ityihang.dto.RegisterRequest;
import com.ityihang.dto.UserResponse;
import com.ityihang.pojo.Result;
import com.ityihang.pojo.User;
import com.ityihang.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
public class UserController {

    //userService注入
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    //用户注册
    @PostMapping(value = "/auth/register")
    public Result insert(@RequestBody RegisterRequest registerRequest){
        log.info("添加用户");
        userService.add(registerRequest);
        return Result.success();
    }

    //根据用户名查找用户
    @GetMapping(value = "/users")
    public Result findByUsername(@RequestParam String username){
        log.info("根据用户名查找:{}",username);
        User user = userService.findByUsername(username);
        return Result.success(user);
    }

    //根据id查找用户
    @GetMapping(value="/users/{id}")
    public Result findById(@PathVariable Integer id){
        log.info("根据id查找:{}",id);
        User user = userService.findById(id);
        return Result.success(user);
    }

    //用户登录
    @PostMapping("/auth/login")
    public Result login(@RequestBody LoginRequest loginRequest) {
        log.info("登录用户:{}",loginRequest);
        UserResponse response = userService.login(loginRequest);
        return Result.success(response);
    }


}
