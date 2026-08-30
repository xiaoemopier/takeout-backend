package com.example.takeoutbackend.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.example.takeoutbackend.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/*
* 商家信息表
* */
@Data
@EqualsAndHashCode(callSuper = true)
public class Merchant extends BaseEntity {


    @TableId(type = IdType.AUTO)
    private Long id;

    /*
     * 商家登录用户名
     * */
    private String username;
    /*
     * 密码（加密存储）
     * */
    private String password;
    /*
     * 店铺名称
     * */
    private String shopName;
    /*
     * 店铺logo
     * */
    private String shopLogo;
    /*
     * 店铺封面图
     * */
    private String shopImage;
    /*
     * 店铺简介
     * */
    private String description;
    /*
     * 联系电话
     * */
    private String phone;
    /*
     * 店铺地址
     * */
    private String address;
    /*
     * 配送费
     * */
    private BigDecimal deliveryFee;
    /*
     * 起送价
     * */
    private BigDecimal minPrice;
    /*
     * 营业状态：0休息 1营业
     * */
    private Integer businessStatus;
    /*
     * 审核状态：0待审核 1通过 2驳回
     * */
    private Integer auditStatus;


}
