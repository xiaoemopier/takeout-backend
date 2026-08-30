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
 * 菜品表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("dish") // 假设表名为 dish
public class Dish extends BaseEntity {

    /**
     * 菜品ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 所属商家ID
     */
    private Long merchantId;

    /**
     * 所属分类ID
     */
    private Long categoryId;

    /**
     * 菜品名称
     */
    private String name;

    /**
     * 菜品图片
     */
    private String image;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 菜品描述
     */
    private String description;

    /**
     * 库存（-1表示不限）
     */
    private Integer stock;

    /**
     * 上下架：0下架 1上架
     */
    private Integer status;

    /**
     * 排序序号
     */
    private Integer sortOrder;

    // create_time 和 update_time 通常由 BaseEntity 管理
}