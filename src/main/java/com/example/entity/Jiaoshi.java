package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("jiaoshi")
@Data
public class Jiaoshi {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
	
	@TableField(value = "jiaoshigonghao")	private String jiaoshigonghao;	@TableField(value = "mima")	private String mima;	@TableField(value = "jiaoshixingming")	private String jiaoshixingming;	@TableField(value = "xingbie")	private Boolean xingbie;	@TableField(value = "jiaoshishenfenzheng")	private String jiaoshishenfenzheng;	@TableField(value = "jiaoshidianhua")	private String jiaoshidianhua;	@TableField(value = "jiguan")	private String jiguan;	@TableField(value = "zhaopian")	private String zhaopian;	@TableField(value = "beizhu")	private String beizhu;	@TableField(exist = false)	private String newPassword;	
    
	
	
    @TableField(value = "addtime")
    private Date addtime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

	public String getJiaoshigonghao() {
        return jiaoshigonghao;
    }
    public void setJiaoshigonghao(String jiaoshigonghao) {
		this.jiaoshigonghao = jiaoshigonghao;
    }	public String getMima() {
        return mima;
    }
    public void setMima(String mima) {
		this.mima = mima;
    }	public String getJiaoshixingming() {
        return jiaoshixingming;
    }
    public void setJiaoshixingming(String jiaoshixingming) {
		this.jiaoshixingming = jiaoshixingming;
    }	public Boolean getXingbie() {
        return xingbie;
    }
    public void setXingbie(Boolean xingbie) {
		this.xingbie = xingbie;
    }	public String getJiaoshishenfenzheng() {
        return jiaoshishenfenzheng;
    }
    public void setJiaoshishenfenzheng(String jiaoshishenfenzheng) {
		this.jiaoshishenfenzheng = jiaoshishenfenzheng;
    }	public String getJiaoshidianhua() {
        return jiaoshidianhua;
    }
    public void setJiaoshidianhua(String jiaoshidianhua) {
		this.jiaoshidianhua = jiaoshidianhua;
    }	public String getJiguan() {
        return jiguan;
    }
    public void setJiguan(String jiguan) {
		this.jiguan = jiguan;
    }	public String getZhaopian() {
        return zhaopian;
    }
    public void setZhaopian(String zhaopian) {
		this.zhaopian = zhaopian;
    }	public String getBeizhu() {
        return beizhu;
    }
    public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
    }	public String getNewPassword() {
        return newPassword;
    }
    public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
    }	
	

    public Date getAddtime() {
        return addtime;
    }

    public void setAddtme(Date addtime) {
        this.addtime = addtime;
    }
}