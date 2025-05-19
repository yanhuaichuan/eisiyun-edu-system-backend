package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;


@TableName("kecheng")
@Data
public class Kecheng {
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField(value = "kechengbianhao")
    private String kechengbianhao;
    @TableField(value = "leixing")
    private String leixing;
    @TableField(value = "kechengmingcheng")
    private String kechengmingcheng;
    @TableField(value = "tupian")
    private String tupian;
    @TableField(value = "miaoshu")
    private String miaoshu;
    @TableField(value = "kebaorenshu")
    private String kebaorenshu;
    @TableField(value = "jiaoshigonghao")
    private String jiaoshigonghao;
    @TableField(value = "jiaoshixingming")
    private String jiaoshixingming;
    @TableField(value = "jiaoshidianhua")
    private String jiaoshidianhua;
    @TableField(value = "beizhu")
    private String beizhu;
    @TableField(value = "issh")
    private Boolean issh;

    @TableField(value = "addtime")
    private Date addtime;

    @TableField(exist = false)
    private List<String> zhangjie;

    @TableField(exist = false)
    private String selectedZhangjieText;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public String getTupian() {
        return tupian;
    }

    public void setTupian(String tupian) {
        this.tupian = tupian;
    }

    public String getMiaoshu() {
        return miaoshu;
    }

    public void setMiaoshu(String miaoshu) {
        this.miaoshu = miaoshu;
    }

    public String getKebaorenshu() {
        return kebaorenshu;
    }

    public void setKebaorenshu(String kebaorenshu) {
        this.kebaorenshu = kebaorenshu;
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