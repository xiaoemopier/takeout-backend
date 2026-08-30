package com.example.takeoutbackend.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.takeoutbackend.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 菜品分类表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("category") // 假设表名为 category
public class Category extends BaseEntity {

    /**
     * 分类ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 所属商家ID
     */
    private Long merchantId;

    /**
     * 分类名称
     */
    private String name;

    /**
     * 排序序号
     */
    private Integer sortOrder;

    // create_time 通常由 BaseEntity 管理
}
