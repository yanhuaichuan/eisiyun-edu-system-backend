package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


/**
 * @author norris
 */
@TableName("shijuan")
@Data
public class Shijuan {
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField(value = "shijuanbianhao")
    private String shijuanbianhao;

    @TableField(value = "zhangjie")
    private String zhangjie;

    @TableField(exist = false)
    private String zhangjieName;

    @TableField(value = "kecheng")
    private String kecheng;

    @TableField(exist = false)
    private String kechengName;

    @TableField(value = "shijuanmingcheng")
    private String shijuanmingcheng;

    @TableField(value = "faburen")
    private String faburen;

    @TableField(value = "created_time")
    private Date createdTime;

    @TableField(value = "create_by")
    private String createBy;

    @TableField(value = "updated_time")
    private Date updatedTime;

    @TableField(exist = false)
    private int danxuantishu;

    @TableField(exist = false)
    private int duoxuantishu;

    @TableField(exist = false)
    private int panduantishu;

    @TableField(exist = false)
    private int tiankongtishu;

}