package com.example.takeoutbackend.service.impl;

import com.example.takeoutbackend.Mapper.UserMapper;
import com.example.takeoutbackend.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {


    private final UserMapper userMapper;


    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }
}
