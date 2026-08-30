package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.service.CartService;
import com.example.takeoutbackend.service.MerchantService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 购物车表
 * </p>
 */
@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;


    public CartController(CartService cartService) {
        this.cartService = cartService;
    }
}
