package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("xuesheng")
@Data
public class Xuesheng {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
	
	@TableField(value = "yonghuming")
	private String yonghuming;
	@TableField(value = "mima")
	private String mima;
	@TableField(value = "xueshengxingming")
	private String xueshengxingming;
	@TableField(value = "xingbie")
	private String xingbie;
	@TableField(value = "xueshengshenfenzheng")
	private String xueshengshenfenzheng;
	@TableField(value = "xueshengdianhua")
	private String xueshengdianhua;
	@TableField(value = "jiguan")
	private String jiguan;
	@TableField(value = "zhaopian")
	private String zhaopian;
	@TableField(value = "beizhu")
	private String beizhu;
	@TableField(exist = false)
	private String newPassword;
	
    
	
	
    @TableField(value = "addtime")
    private Date addtime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

	public String getYonghuming() {
        return yonghuming;
    }
    public void setYonghuming(String yonghuming) {
		this.yonghuming = yonghuming;
    }
	public String getMima() {
        return mima;
    }
    public void setMima(String mima) {
		this.mima = mima;
    }
	public String getXueshengxingming() {
        return xueshengxingming;
    }
    public void setXueshengxingming(String xueshengxingming) {
		this.xueshengxingming = xueshengxingming;
    }
    public void setXueshengshenfenzheng(String xueshengshenfenzheng) {
		this.xueshengshenfenzheng = xueshengshenfenzheng;
    }
	public String getXueshengdianhua() {
        return xueshengdianhua;
    }
    public void setXueshengdianhua(String xueshengdianhua) {
		this.xueshengdianhua = xueshengdianhua;
    }
	public String getJiguan() {
        return jiguan;
    }
    public void setJiguan(String jiguan) {
		this.jiguan = jiguan;
    }
	public String getZhaopian() {
        return zhaopian;
    }
    public void setZhaopian(String zhaopian) {
		this.zhaopian = zhaopian;
    }
	public String getBeizhu() {
        return beizhu;
    }
    public void setBeizhu(String beizhu) {
		this.beizhu = beizhu;
    }
	public String getNewPassword() {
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