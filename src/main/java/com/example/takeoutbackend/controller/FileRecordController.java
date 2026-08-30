package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.service.FileRecordService;
import com.example.takeoutbackend.service.MerchantService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 文件上传记录表
 * </p>
 */
@RestController
@RequestMapping("/file/record")
public class FileRecordController {

    private final FileRecordService fileRecordService;


    public FileRecordController(FileRecordService fileRecordService) {
        this.fileRecordService = fileRecordService;
    }
}
