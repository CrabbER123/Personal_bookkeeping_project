package com.ityihang.controller;


import com.ityihang.pojo.Category;
import com.ityihang.pojo.Result;
import com.ityihang.service.CategoryService;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;


    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }


    @PostMapping
    public Result insert(@RequestBody Category category,@RequestAttribute Integer userId){
        log.info("添加类型:{}",category);
        categoryService.add(category,userId);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id){
        log.info("根据id查询:{}",id);
        List<Category> categoryList = categoryService.findById(id);
        return Result.success(categoryList);
    }

    @GetMapping
    public Result findByUser(@RequestAttribute Integer userId ,@RequestParam(required = false) String type){
        log.info("根据用户id或者类型查询:{},{}",userId,type);
        List<Category> categoryList= categoryService.findByUser(userId,type);
        return Result.success(categoryList);
    }

    @PutMapping("/{id}")
    public Result updateById(@RequestBody Category category){
        log.info("根据id修改:{}",category.getId());
        categoryService.update(category);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id){
        log.info("根据id删除:{}",id);
        categoryService.delete(id);
        return Result.success();
    }
}
