package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.service.MerchantService;
import com.example.takeoutbackend.service.OrdersItemService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 订单明细表
 * </p>
 */
@RestController
@RequestMapping("/orders_item")
public class OrdersItemController {

    private final OrdersItemService ordersItemService;


    public OrdersItemController(OrdersItemService ordersItemService) {
        this.ordersItemService = ordersItemService;
    }
}
