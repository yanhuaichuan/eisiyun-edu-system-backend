package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("chengji")
@Data
public class Chengji {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
	
	@TableField(value = "yonghuming")	private String yonghuming;	@TableField(value = "shijuanbianhao")	private String shijuanbianhao;	@TableField(value = "danxuanti")	private String danxuanti;	@TableField(value = "duoxuanti")	private String duoxuanti;	@TableField(value = "tiankongti")	private String tiankongti;	@TableField(value = "panduanti")	private String panduanti;	@TableField(value = "zongchengji")	private String zongchengji;	@TableField(value = "ceshishijian")	private String ceshishijian;	
    
	
	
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
    }	public String getShijuanbianhao() {
        return shijuanbianhao;
    }
    public void setShijuanbianhao(String shijuanbianhao) {
		this.shijuanbianhao = shijuanbianhao;
    }	public String getDanxuanti() {
        return danxuanti;
    }
    public void setDanxuanti(String danxuanti) {
		this.danxuanti = danxuanti;
    }	public String getDuoxuanti() {
        return duoxuanti;
    }
    public void setDuoxuanti(String duoxuanti) {
		this.duoxuanti = duoxuanti;
    }	public String getTiankongti() {
        return tiankongti;
    }
    public void setTiankongti(String tiankongti) {
		this.tiankongti = tiankongti;
    }	public String getPanduanti() {
        return panduanti;
    }
    public void setPanduanti(String panduanti) {
		this.panduanti = panduanti;
    }	public String getZongchengji() {
        return zongchengji;
    }
    public void setZongchengji(String zongchengji) {
		this.zongchengji = zongchengji;
    }	public String getCeshishijian() {
        return ceshishijian;
    }
    public void setCeshishijian(String ceshishijian) {
		this.ceshishijian = ceshishijian;
    }	
	

    public Date getAddtime() {
        return addtime;
    }

    public void setAddtme(Date addtime) {
        this.addtime = addtime;
    }
}