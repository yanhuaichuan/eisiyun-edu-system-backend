package com.example.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("course_comment")
public class CourseComment {

    @TableId
    private Long id;

    @TableField("course_no")
    private String courseNo;

    @TableField("content")
    private String content;

    @TableField("yonghuming")
    private String yonghuming;

    @TableField(exist = false)
    private String author;

    @TableField("create_time")
    private Date createTime;

}