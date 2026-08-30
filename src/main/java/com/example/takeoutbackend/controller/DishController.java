package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.service.DishService;
import com.example.takeoutbackend.service.MerchantService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 菜品表
 * </p>
 */
@RestController
@RequestMapping("/dish")
public class DishController {

    private final DishService dishService;


    public DishController(DishService dishService) {
        this.dishService = dishService;
    }
}
