package com.example.takeoutbackend.service.impl;

import com.example.takeoutbackend.Mapper.FileRecordMapper;
import com.example.takeoutbackend.Mapper.MerchantMapper;
import com.example.takeoutbackend.service.AddressService;
import com.example.takeoutbackend.service.FileRecordService;
import org.springframework.stereotype.Service;

@Service
public class FileRecordServiceImpl implements FileRecordService {


    private final FileRecordMapper fileRecordMapper;

    public FileRecordServiceImpl(FileRecordMapper fileRecordMapper) {
        this.fileRecordMapper = fileRecordMapper;
    }
}
