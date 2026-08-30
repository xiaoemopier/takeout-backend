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
 * 订单明细表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("orders_item") // 请根据实际表名修改
public class OrdersItem extends BaseEntity {

    /**
     * 明细ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 所属订单ID
     */
    private Long orderId;

    /**
     * 对应菜品ID
     */
    private Long dishId;

    /**
     * 菜品名称（快照）
     */
    private String dishName;

    /**
     * 菜品图片（快照）
     */
    private String dishImage;

    /**
     * 下单时单价（快照）
     */
    private BigDecimal price;

    /**
     * 购买数量
     */
    private Integer quantity;

    /**
     * 小计金额
     */
    private BigDecimal subtotal;

    // 此表SQL未包含 create_time/update_time，若需继承 BaseEntity 请确认基类字段是否允许为 null 或去掉继承
}
