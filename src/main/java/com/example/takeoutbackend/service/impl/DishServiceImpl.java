package com.example.takeoutbackend.service.impl;

import com.example.takeoutbackend.Mapper.DishMapper;
import com.example.takeoutbackend.Mapper.MerchantMapper;
import com.example.takeoutbackend.service.AdminService;
import com.example.takeoutbackend.service.DishService;
import org.springframework.stereotype.Service;

@Service
public class DishServiceImpl implements DishService {


    private final DishMapper dishMapper;

    public DishServiceImpl(DishMapper dishMapper) {
        this.dishMapper = dishMapper;
    }
}
