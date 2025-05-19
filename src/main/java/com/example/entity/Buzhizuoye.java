package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("buzhizuoye")
@Data
public class Buzhizuoye {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
	
	@TableField(value = "kecheng")	private String kecheng;	@TableField(value = "zhangjie")	private String zhangjie;	@TableField(value = "zuoye")	private String zuoye;	@TableField(value = "fabushijian")	private String fabushijian;	@TableField(value = "gonghao")	private String gonghao;	@TableField(value = "mingzi")	private String mingzi;	
    
	
	
    @TableField(value = "addtime")
    private Date addtime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

	public String getKecheng() {
        return kecheng;
    }
    public void setKecheng(String kecheng) {
		this.kecheng = kecheng;
    }	public String getZhangjie() {
        return zhangjie;
    }
    public void setZhangjie(String zhangjie) {
		this.zhangjie = zhangjie;
    }	public String getZuoye() {
        return zuoye;
    }
    public void setZuoye(String zuoye) {
		this.zuoye = zuoye;
    }	public String getFabushijian() {
        return fabushijian;
    }
    public void setFabushijian(String fabushijian) {
		this.fabushijian = fabushijian;
    }	public String getGonghao() {
        return gonghao;
    }
    public void setGonghao(String gonghao) {
		this.gonghao = gonghao;
    }	public String getMingzi() {
        return mingzi;
    }
    public void setMingzi(String mingzi) {
		this.mingzi = mingzi;
    }	
	

    public Date getAddtime() {
        return addtime;
    }

    public void setAddtme(Date addtime) {
        this.addtime = addtime;
    }
}