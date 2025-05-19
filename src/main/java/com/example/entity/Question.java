package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author norris
 */
@Data
@TableName("question")
public class Question {
    @TableId(type = IdType.AUTO)
    private String id;

    @TableField(value = "shijuan_id")
    private String shijuanId;

    @TableField(value = "timu_id")
    private String timuId;

    @TableField(value = "timu_type")
    private String timuType;
}
