package com.example.takeoutbackend.service.impl;

import com.example.takeoutbackend.Mapper.CategoryMapper;
import com.example.takeoutbackend.Mapper.MerchantMapper;
import com.example.takeoutbackend.service.CartService;
import com.example.takeoutbackend.service.CategoryService;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {


    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }
}
