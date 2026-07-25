package com.ityihang.service.impl;

import com.ityihang.mapper.CategoryMapper;
import com.ityihang.pojo.Category;
 import com.ityihang.service.CategoryService;
 import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

 @Service
 @Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    @Override
    public void add(Category category,Integer userId) {
        category.setUserId(userId);
        Integer maxOrder = categoryMapper.selectMaxOrder(userId);
        category.setSortOrder(maxOrder == null ? 0 : maxOrder + 1);
        categoryMapper.add(category);

    }

    @Override
    public Category findById(Integer id) {
                List<Category> list = categoryMapper.findById(id);
        return list.isEmpty() ? null : list.getFirst();
    }

    @Override
    public void update(Category category) {
        categoryMapper.update(category);
    }

    @Override
    public void delete(Integer id) {
        categoryMapper.deleteById(id);
    }

    @Override
    public List<Category> findByUser(Integer userId, String type) {
        return categoryMapper.findByUserId(userId,type);
    }


}
