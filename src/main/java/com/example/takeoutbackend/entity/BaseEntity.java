package com.example.takeoutbackend.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class BaseEntity implements Serializable {

    /*
     * 创建时间
     * */
    private LocalDateTime createTime;

    /*
     * 修改时间
     * */
    private LocalDateTime updateTime;
}
