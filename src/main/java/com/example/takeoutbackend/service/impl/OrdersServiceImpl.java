package com.example.takeoutbackend.service.impl;

import com.example.takeoutbackend.Mapper.MerchantMapper;
import com.example.takeoutbackend.Mapper.OrdersMapper;
import com.example.takeoutbackend.service.OrdersItemService;
import com.example.takeoutbackend.service.OrdersService;
import org.springframework.stereotype.Service;

@Service
public class OrdersServiceImpl implements OrdersService {


    private final OrdersMapper ordersMapper;

    public OrdersServiceImpl(OrdersMapper ordersMapper) {
        this.ordersMapper = ordersMapper;
    }
}
