package com.ityihang.service;

import com.ityihang.pojo.Category;

import java.util.List;

public interface CategoryService {
    void add(Category category,Integer userId);

    List<Category> findById(Integer id);

    void update(Category category);

    void delete(Integer id);

    List<Category> findByUser(Integer userId, String type);
}
