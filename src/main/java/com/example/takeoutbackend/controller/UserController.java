package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.service.MerchantService;
import com.example.takeoutbackend.service.UserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 用户表
 * </p>
 */
@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }
}
