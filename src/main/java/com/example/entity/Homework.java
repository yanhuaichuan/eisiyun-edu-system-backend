package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author norris
 */
@Data
@TableName("homework")
public class Homework {

    @TableId(type = IdType.AUTO)
    private Integer id;

    @TableField(value = "kecheng_id")
    private String kechengId;

    @TableField(exist = false)
    private String kechengName;

    @TableField(value = "zhangjie_id")
    private String zhangjieId;

    @TableField(exist = false)
    private String zhangjieName;

    @TableField(value = "shijuan_id")
    private String shijuanId;

    @TableField(exist = false)
    private String shijuanName;

    @TableField(value = "user_id")
    private String userId;

    @TableField(value = "create_time")
    private Date createTime;

    @TableField(value = "status")
    private String status;

    @TableField(exist = false)
    private List<EditHomework> editHomeworkList;

}