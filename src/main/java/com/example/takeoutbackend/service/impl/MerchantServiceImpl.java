package com.example.takeoutbackend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.takeoutbackend.Mapper.MerchantMapper;
import com.example.takeoutbackend.entity.po.Merchant;
import com.example.takeoutbackend.service.MerchantService;
import org.springframework.stereotype.Service;

@Service
public class MerchantServiceImpl implements MerchantService {


    private final MerchantMapper merchantMapper;

    public MerchantServiceImpl(MerchantMapper merchantMapper) {
        this.merchantMapper = merchantMapper;
    }

    @Override
    public Merchant login(String username, String password) {
        LambdaQueryWrapper<Merchant> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Merchant::getUsername, username);
        Merchant merchant = merchantMapper.selectOne(wrapper);
        if (merchant == null) {
            return null;
        }
        if (!merchant.getPassword().equals(password)) {
            return null;
        }
        return merchant;
    }
}
