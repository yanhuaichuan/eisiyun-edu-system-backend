package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("zjkcbind")
public class ZjkcBind {
    @TableId(type = IdType.AUTO, value = "id")
    private Long id;

    @TableField(value = "kcId")
    private String kcId;

    @TableField(value = "zjId")
    private String zjId;

}