package com.ityihang.service.impl;

import com.ityihang.mapper.CategoryMapper;
import com.ityihang.pojo.Category;
import com.ityihang.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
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
    public List<Category> findById(Integer id) {
        return  categoryMapper.findById(id);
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
