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
@TableName("edithomework")
public class EditHomework {

    @TableId(type = IdType.AUTO)
    private Integer id;

    @TableField(value = "timu_id")
    private String timuId;

    @TableField(value = "homework_id")
    private String homeworkId;

    @TableField(value = "answer")
    private String answer;

    @TableField(value = "status")
    private String status;

    @TableField(value = "timu_type")
    private String timuType;

    @TableField(exist = false)
    private Danxuanti singleChoiceQuestion;

    @TableField(exist = false)
    private Duoxuanti multipleChoiceQuestion;

    @TableField(exist = false)
    private Panduanti shortAnswerQuestion;

    @TableField(exist = false)
    private Tiankongti fillInTheBlanksQuestion;


}