package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.service.AddressService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 收货地址表
 * </p>
 */
@RestController
@RequestMapping("/address")
public class AddressController {

    private final AddressService addressService;


    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }
}
