package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.service.CategoryService;
import com.example.takeoutbackend.service.MerchantService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 菜品分类表
 * </p>
 */
@RestController
@RequestMapping("/category")
public class CategoryController {

    private final CategoryService categoryService;


    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
}
