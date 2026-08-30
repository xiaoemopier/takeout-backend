package com.example.takeoutbackend.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.takeoutbackend.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.math.BigDecimal;

/**
 * <p>
 * 订单表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("orders") // 请根据实际表名修改，如 wm_order
public class Orders extends BaseEntity {

    /**
     * 订单ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 订单编号（业务单号）
     */
    private String orderNo;

    /**
     * 下单用户ID
     */
    private Long userId;

    /**
     * 所属商家ID
     */
    private Long merchantId;

    /**
     * 订单总金额
     */
    private BigDecimal totalAmount;

    /**
     * 配送费
     */
    private BigDecimal deliveryFee;

    /**
     * 收件人
     */
    private String receiverName;

    /**
     * 收件人电话
     */
    private String receiverPhone;

    /**
     * 收货地址（快照）
     */
    private String receiverAddress;

    /**
     * 用户备注
     */
    private String remark;

    /**
     * 订单状态：0待支付 1已支付/待接单 2备餐中 3配送中 4已完成 5已取消
     */
    private Integer status;

    // createTime 和 updateTime 通常继承自 BaseEntity
}
