package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("danxuanti")
@Data
public class Danxuanti {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
	
	@TableField(value = "shitibianhao")	private String shitibianhao;	@TableField(value = "kecheng")	private String kecheng;	@TableField(value = "timu")	private String timu;	@TableField(value = "xuanxiangA")	private String xuanxiangA;	@TableField(value = "xuanxiangB")	private String xuanxiangB;	@TableField(value = "xuanxiangC")	private String xuanxiangC;	@TableField(value = "xuanxiangD")	private String xuanxiangD;	@TableField(value = "daan")	private String daan;	@TableField(value = "jiexi")	private String jiexi;	
    
	
	
    @TableField(value = "addtime")
    private Date addtime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

	public String getShitibianhao() {
        return shitibianhao;
    }
    public void setShitibianhao(String shitibianhao) {
		this.shitibianhao = shitibianhao;
    }	public String getKecheng() {
        return kecheng;
    }
    public void setKecheng(String kecheng) {
		this.kecheng = kecheng;
    }	public String getTimu() {
        return timu;
    }
    public void setTimu(String timu) {
		this.timu = timu;
    }	public String getXuanxiangA() {
        return xuanxiangA;
    }
    public void setXuanxiangA(String xuanxiangA) {
		this.xuanxiangA = xuanxiangA;
    }	public String getXuanxiangB() {
        return xuanxiangB;
    }
    public void setXuanxiangB(String xuanxiangB) {
		this.xuanxiangB = xuanxiangB;
    }	public String getXuanxiangC() {
        return xuanxiangC;
    }
    public void setXuanxiangC(String xuanxiangC) {
		this.xuanxiangC = xuanxiangC;
    }	public String getXuanxiangD() {
        return xuanxiangD;
    }
    public void setXuanxiangD(String xuanxiangD) {
		this.xuanxiangD = xuanxiangD;
    }	public String getDaan() {
        return daan;
    }
    public void setDaan(String daan) {
		this.daan = daan;
    }	public String getJiexi() {
        return jiexi;
    }
    public void setJiexi(String jiexi) {
		this.jiexi = jiexi;
    }	
	

    public Date getAddtime() {
        return addtime;
    }

    public void setAddtme(Date addtime) {
        this.addtime = addtime;
    }
}