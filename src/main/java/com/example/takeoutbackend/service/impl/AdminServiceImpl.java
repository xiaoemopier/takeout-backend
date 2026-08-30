package com.example.takeoutbackend.service.impl;

import com.example.takeoutbackend.Mapper.AdminMapper;
import com.example.takeoutbackend.service.AdminService;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {


    private final AdminMapper adminMapper;

    public AdminServiceImpl(AdminMapper adminMapper) {
        this.adminMapper = adminMapper;
    }
}
