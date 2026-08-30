package com.example.takeoutbackend.entity.po;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.takeoutbackend.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 购物车表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("cart") // 假设表名为 cart
public class Cart extends BaseEntity {

    /**
     * 购物车ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 所属用户ID
     */
    private Long userId;

    /**
     * 所属商家ID
     */
    private Long merchantId;

    /**
     * 菜品ID
     */
    private Long dishId;

    /**
     * 数量
     */
    private Integer quantity;

    // 注意：SQL中包含 create_time，如果你的 BaseEntity 中已有该字段，请在此处删除或忽略
}
