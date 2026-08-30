package com.example.takeoutbackend.service;

import com.example.takeoutbackend.entity.po.Merchant;

public interface MerchantService {

    /**
     * 商家登录
     * @param username 商家用户名
     * @param password 商家密码
     *
     * @return 商家信息
     * */
    Merchant login(String username, String password);
}
