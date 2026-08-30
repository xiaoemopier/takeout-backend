package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.service.MerchantService;
import com.example.takeoutbackend.service.OrdersService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 订单表
 * </p>
 */
@RestController
@RequestMapping("/orders")
public class OrdersController {

    private final OrdersService ordersService;


    public OrdersController(OrdersService ordersService) {
        this.ordersService = ordersService;
    }
}
