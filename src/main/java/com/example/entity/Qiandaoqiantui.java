package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("qiandaoqiantui")
@Data
public class Qiandaoqiantui {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
	
	@TableField(value = "bianhao")	private String bianhao;	@TableField(value = "kebiaobianhao")	private String kebiaobianhao;	@TableField(value = "kechengbianhao")	private String kechengbianhao;	@TableField(value = "kechengmingcheng")	private String kechengmingcheng;	@TableField(value = "jiaoshibianhao")	private String jiaoshibianhao;	@TableField(value = "jiaoshimingcheng")	private String jiaoshimingcheng;	@TableField(value = "jiaoshigonghao")	private String jiaoshigonghao;	@TableField(value = "jiaoshixingming")	private String jiaoshixingming;	@TableField(value = "qiandaoshijian")	private String qiandaoshijian;	@TableField(value = "qiantuishijian")	private String qiantuishijian;	@TableField(value = "yonghuming")	private String yonghuming;	@TableField(value = "xueshengxingming")	private String xueshengxingming;	@TableField(value = "beizhu")	private String beizhu;	
    
	
	
    @TableField(value = "addtime")
    private Date addtime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

	public String getBianhao() {
        return bianhao;
    }
    public void setBianhao(String bianhao) {
		this.bianhao = bianhao;
    }	public String getKebiaobianhao() {
        return kebiaobianhao;
    }
    public void setKebiaobianhao(String kebiaobianhao) {
		this.kebiaobianhao = kebiaobianhao;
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
    }	public String getJiaoshibianhao() {
        return jiaoshibianhao;
    }
    public void setJiaoshibianhao(String jiaoshibianhao) {
		this.jiaoshibianhao = jiaoshibianhao;
    }	public String getJiaoshimingcheng() {
        return jiaoshimingcheng;
    }
    public void setJiaoshimingcheng(String jiaoshimingcheng) {
		this.jiaoshimingcheng = jiaoshimingcheng;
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
    }	public String getQiandaoshijian() {
        return qiandaoshijian;
    }
    public void setQiandaoshijian(String qiandaoshijian) {
		this.qiandaoshijian = qiandaoshijian;
    }	public String getQiantuishijian() {
        return qiantuishijian;
    }
    public void setQiantuishijian(String qiantuishijian) {
		this.qiantuishijian = qiantuishijian;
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