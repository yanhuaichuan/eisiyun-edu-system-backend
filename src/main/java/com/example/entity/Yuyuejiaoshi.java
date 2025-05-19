package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("yuyuejiaoshi")
@Data
public class Yuyuejiaoshi {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
	
	@TableField(value = "yuyuebianhao")	private String yuyuebianhao;	@TableField(value = "kechengbianhao")	private String kechengbianhao;	@TableField(value = "kechengmingcheng")	private String kechengmingcheng;	@TableField(value = "jiaoshigonghao")	private String jiaoshigonghao;	@TableField(value = "jiaoshixingming")	private String jiaoshixingming;	@TableField(value = "jiaoshidianhua")	private String jiaoshidianhua;	@TableField(value = "jiaoshibianhao")	private String jiaoshibianhao;	@TableField(value = "leixing")	private String leixing;	@TableField(value = "jiaoshimingcheng")	private String jiaoshimingcheng;	@TableField(value = "didian")	private String didian;	@TableField(value = "shangkeshijian")	private String shangkeshijian;	@TableField(value = "beizhu")	private String beizhu;	@TableField(value = "issh")	private String issh;	@TableField(value = "shhf")	private String shhf;	
    
	
	
    @TableField(value = "addtime")
    private Date addtime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

	public String getYuyuebianhao() {
        return yuyuebianhao;
    }
    public void setYuyuebianhao(String yuyuebianhao) {
		this.yuyuebianhao = yuyuebianhao;
    }	public String getKechengbianhao() {
        return kechengbianhao;
    }
    public void setKechengbianhao(String kechengbianhao) {
		this.kechengbianhao = kechengbianhao;
    }	public String getKechengmingcheng() {
        return kechengmingcheng;
    }
    public void setKechengmingcheng(String kechengmingcheng) {
		this.kechengmingcheng = kechengmingcheng;
    }	public String getJiaoshigonghao() {
        return jiaoshigonghao;
    }
    public void setJiaoshigonghao(String jiaoshigonghao) {
		this.jiaoshigonghao = jiaoshigonghao;
    }	public String getJiaoshixingming() {
        return jiaoshixingming;
    }
    public void setJiaoshixingming(String jiaoshixingming) {
		this.jiaoshixingming = jiaoshixingming;
    }	public String getJiaoshidianhua() {
        return jiaoshidianhua;
    }
    public void setJiaoshidianhua(String jiaoshidianhua) {
		this.jiaoshidianhua = jiaoshidianhua;
    }	public String getJiaoshibianhao() {
        return jiaoshibianhao;
    }
    public void setJiaoshibianhao(String jiaoshibianhao) {
		this.jiaoshibianhao = jiaoshibianhao;
    }	public String getLeixing() {
        return leixing;
    }
    public void setLeixing(String leixing) {
		this.leixing = leixing;
    }	public String getJiaoshimingcheng() {
        return jiaoshimingcheng;
    }
    public void setJiaoshimingcheng(String jiaoshimingcheng) {
		this.jiaoshimingcheng = jiaoshimingcheng;
    }	public String getDidian() {
        return didian;
    }
    public void setDidian(String didian) {
		this.didian = didian;
    }	public String getShangkeshijian() {
        return shangkeshijian;
    }
    public void setShangkeshijian(String shangkeshijian) {
		this.shangkeshijian = shangkeshijian;
    }	public String getBeizhu() {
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