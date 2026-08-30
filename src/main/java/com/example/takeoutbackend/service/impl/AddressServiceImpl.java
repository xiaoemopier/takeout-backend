package com.example.takeoutbackend.service.impl;

import com.example.takeoutbackend.Mapper.AddressMapper;
import com.example.takeoutbackend.service.AddressService;
import org.springframework.stereotype.Service;

@Service
public class AddressServiceImpl implements AddressService {


    private final AddressMapper addressMapper;

    public AddressServiceImpl(AddressMapper addressMapper) {
        this.addressMapper = addressMapper;
    }
}
