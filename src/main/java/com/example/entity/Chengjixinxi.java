package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("chengjixinxi")
@Data
public class Chengjixinxi {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
	
	@TableField(value = "chengjibianhao")	private String chengjibianhao;	@TableField(value = "kechengbianhao")	private String kechengbianhao;	@TableField(value = "kechengmingcheng")	private String kechengmingcheng;	@TableField(value = "yonghuming")	private String yonghuming;	@TableField(value = "xueshengxingming")	private String xueshengxingming;	@TableField(value = "zuoyeqingkuang")	private String zuoyeqingkuang;	@TableField(value = "chengji")	private String chengji;	@TableField(value = "xuefen")	private String xuefen;	@TableField(value = "jiaoshigonghao")	private String jiaoshigonghao;	@TableField(value = "jiaoshixingming")	private String jiaoshixingming;	@TableField(value = "jiaoshidianhua")	private String jiaoshidianhua;	@TableField(value = "beizhu")	private String beizhu;	
    
	
	
    @TableField(value = "addtime")
    private Date addtime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

	public String getChengjibianhao() {
        return chengjibianhao;
    }
    public void setChengjibianhao(String chengjibianhao) {
		this.chengjibianhao = chengjibianhao;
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
    }	public String getYonghuming() {
        return yonghuming;
    }
    public void setYonghuming(String yonghuming) {
		this.yonghuming = yonghuming;
    }	public String getXueshengxingming() {
        return xueshengxingming;
    }
    public void setXueshengxingming(String xueshengxingming) {
		this.xueshengxingming = xueshengxingming;
    }	public String getZuoyeqingkuang() {
        return zuoyeqingkuang;
    }
    public void setZuoyeqingkuang(String zuoyeqingkuang) {
		this.zuoyeqingkuang = zuoyeqingkuang;
    }	public String getChengji() {
        return chengji;
    }
    public void setChengji(String chengji) {
		this.chengji = chengji;
    }	public String getXuefen() {
        return xuefen;
    }
    public void setXuefen(String xuefen) {
		this.xuefen = xuefen;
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