package com.example.takeoutbackend.service.impl;

import com.example.takeoutbackend.Mapper.CartMapper;
import com.example.takeoutbackend.service.CartService;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {


    private final CartMapper cartMapper;

    public CartServiceImpl(CartMapper cartMapper) {
        this.cartMapper = cartMapper;
    }
}
