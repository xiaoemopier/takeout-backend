package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.entity.po.Merchant;
import com.example.takeoutbackend.service.MerchantService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/*
 * 商家信息表
 * */
@RestController
@RequestMapping("/merchant")
public class MerchantController {

    private final MerchantService merchantService;

    public MerchantController(MerchantService merchantService) {
        this.merchantService = merchantService;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        Merchant merchant = merchantService.login(username, password);

        Map<String, Object> result = new HashMap<>();
        if (merchant != null) {
            result.put("code", 200);
            result.put("msg", "登录成功");
            result.put("data", merchant);
        } else {
            result.put("code", 400);
            result.put("msg", "用户名或密码错误");
            result.put("data", null);
        }
        return result;
    }
}
