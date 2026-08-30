package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.service.AdminService;
import com.example.takeoutbackend.service.MerchantService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 管理员表
 * </p>
 */
@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;


    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }
}
