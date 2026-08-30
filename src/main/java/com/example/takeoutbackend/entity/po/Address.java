package com.example.takeoutbackend.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.takeoutbackend.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 收货地址表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("address") // 请根据实际数据库表名修改，如 user_address
public class Address extends BaseEntity {

    /**
     * 地址ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 所属用户ID
     */
    private Long userId;

    /**
     * 收件人姓名
     */
    private String receiverName;

    /**
     * 收件人电话
     */
    private String receiverPhone;

    /**
     * 详细地址
     */
    private String detailAddress;

    /**
     * 是否默认：0否 1是
     */
    private Integer isDefault;

}