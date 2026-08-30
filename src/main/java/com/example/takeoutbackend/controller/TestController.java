package com.example.takeoutbackend.controller;

import com.example.takeoutbackend.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {


    @GetMapping("/test")
    public Result<Object> test() {
        return Result.sucess("hello 外卖平台");
    }
}
