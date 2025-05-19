package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("baomingkecheng")
@Data
public class Baomingkecheng {
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField(value = "baomingbianhao")
    private String baomingbianhao;
    @TableField(value = "kechengbianhao")
    private String kechengbianhao;
    @TableField(value = "leixing")
    private String leixing;
    @TableField(value = "kechengmingcheng")
    private String kechengmingcheng;
    @TableField(value = "kebaorenshu")
    private String kebaorenshu;
    @TableField(value = "baomingrenshu")
    private String baomingrenshu;
    @TableField(value = "jiaoshigonghao")
    private String jiaoshigonghao;
    @TableField(value = "jiaoshixingming")
    private String jiaoshixingming;
    @TableField(value = "jiaoshidianhua")
    private String jiaoshidianhua;
    @TableField(value = "yonghuming")
    private String yonghuming;
    @TableField(value = "xueshengxingming")
    private String xueshengxingming;
    @TableField(value = "xueshengdianhua")
    private String xueshengdianhua;
    @TableField(value = "beizhu")
    private String beizhu;
    @TableField(value = "issh")
    private Boolean issh;


    @TableField(value = "userId")
    private String userId;


    @TableField(value = "addtime")
    private Date addtime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBaomingbianhao() {
        return baomingbianhao;
    }

    public void setBaomingbianhao(String baomingbianhao) {
        this.baomingbianhao = baomingbianhao;
    }

    public String getKechengbianhao() {
        return kechengbianhao;
    }

    public void setKechengbianhao(String kechengbianhao) {
        this.kechengbianhao = kechengbianhao;
    }

    public String getLeixing() {
        return leixing;
    }

    public void setLeixing(String leixing) {
        this.leixing = leixing;
    }

    public String getKechengmingcheng() {
        return kechengmingcheng;
    }

    public void setKechengmingcheng(String kechengmingcheng) {
        this.kechengmingcheng = kechengmingcheng;
    }

    public String getKebaorenshu() {
        return kebaorenshu;
    }

    public void setKebaorenshu(String kebaorenshu) {
        this.kebaorenshu = kebaorenshu;
    }

    public String getBaomingrenshu() {
        return baomingrenshu;
    }

    public void setBaomingrenshu(String baomingrenshu) {
        this.baomingrenshu = baomingrenshu;
    }

    public String getJiaoshigonghao() {
        return jiaoshigonghao;
    }

    public void setJiaoshigonghao(String jiaoshigonghao) {
        this.jiaoshigonghao = jiaoshigonghao;
    }

    public String getJiaoshixingming() {
        return jiaoshixingming;
    }

    public void setJiaoshixingming(String jiaoshixingming) {
        this.jiaoshixingming = jiaoshixingming;
    }

    public String getJiaoshidianhua() {
        return jiaoshidianhua;
    }

    public void setJiaoshidianhua(String jiaoshidianhua) {
        this.jiaoshidianhua = jiaoshidianhua;
    }

    public String getYonghuming() {
        return yonghuming;
    }

    public void setYonghuming(String yonghuming) {
        this.yonghuming = yonghuming;
    }

    public String getXueshengxingming() {
        return xueshengxingming;
    }

    public void setXueshengxingming(String xueshengxingming) {
        this.xueshengxingming = xueshengxingming;
    }

    public String getXueshengdianhua() {
        return xueshengdianhua;
    }

    public void setXueshengdianhua(String xueshengdianhua) {
        this.xueshengdianhua = xueshengdianhua;
    }

    public String getBeizhu() {
        return beizhu;
    }

    public void setBeizhu(String beizhu) {
        this.beizhu = beizhu;
    }


    public Date getAddtime() {
        return addtime;
    }

    public void setAddtme(Date addtime) {
        this.addtime = addtime;
    }
}