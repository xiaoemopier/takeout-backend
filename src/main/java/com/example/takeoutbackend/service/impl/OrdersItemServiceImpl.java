package com.example.takeoutbackend.service.impl;

import com.example.takeoutbackend.Mapper.MerchantMapper;
import com.example.takeoutbackend.Mapper.OrdersItemMapper;
import com.example.takeoutbackend.service.AddressService;
import com.example.takeoutbackend.service.OrdersItemService;
import org.springframework.stereotype.Service;

@Service
public class OrdersItemServiceImpl implements OrdersItemService {


    private final OrdersItemMapper ordersItemMapper;

    public OrdersItemServiceImpl(OrdersItemMapper ordersItemMapper) {
        this.ordersItemMapper = ordersItemMapper;
    }
}
