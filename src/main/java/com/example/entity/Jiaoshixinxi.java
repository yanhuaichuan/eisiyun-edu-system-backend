package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("jiaoshixinxi")
@Data
public class Jiaoshixinxi {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
	
	@TableField(value = "jiaoshibianhao")	private String jiaoshibianhao;	@TableField(value = "jiaoshimingcheng")	private String jiaoshimingcheng;	@TableField(value = "leixing")	private String leixing;	@TableField(value = "didian")	private String didian;	@TableField(value = "beizhu")	private String beizhu;	
    
	
	
    @TableField(value = "addtime")
    private Date addtime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

	public String getJiaoshibianhao() {
        return jiaoshibianhao;
    }
    public void setJiaoshibianhao(String jiaoshibianhao) {
		this.jiaoshibianhao = jiaoshibianhao;
    }	public String getJiaoshimingcheng() {
        return jiaoshimingcheng;
    }
    public void setJiaoshimingcheng(String jiaoshimingcheng) {
		this.jiaoshimingcheng = jiaoshimingcheng;
    }	public String getLeixing() {
        return leixing;
    }
    public void setLeixing(String leixing) {
		this.leixing = leixing;
    }	public String getDidian() {
        return didian;
    }
    public void setDidian(String didian) {
		this.didian = didian;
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