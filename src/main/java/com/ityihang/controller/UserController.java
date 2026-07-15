package com.ityihang.controller;

import com.ityihang.dto.RegisterRequest;
import com.ityihang.pojo.Result;
import com.ityihang.pojo.User;
import com.ityihang.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping(value = "/users")
    public Result insert(@RequestBody RegisterRequest registerRequest){
        log.info("添加用户");
        userService.add(registerRequest);
        return Result.success();
    }

    @GetMapping(value = "/users")
    public Result findByUsername(@RequestParam String username){
        log.info("根据用户名查找:{}",username);
        User user = userService.findByUsername(username);
        return Result.success(user);
    }

    @GetMapping(value="/users/{id}")
    public Result findById(@PathVariable Integer id){
        log.info("根据id查找:{}",id);
        User user = userService.findById(id);
        return Result.success(user);
    }


}
