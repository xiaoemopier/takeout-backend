package com.example.takeoutbackend.entity.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.takeoutbackend.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 文件上传记录表
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("file_record") // 假设表名为 file_record
public class FileRecord extends BaseEntity {

    /**
     * 文件ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 原始文件名
     */
    private String originalName;

    /**
     * 存储文件名
     */
    private String storedName;

    /**
     * 访问路径
     */
    private String url;

    /**
     * 文件类型：image/other
     */
    private String type;

    // create_time 通常由 BaseEntity 管理
}