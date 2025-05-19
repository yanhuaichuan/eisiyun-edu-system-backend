package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;


@TableName("tiankongti")
@Data
public class Tiankongti {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
	
	@TableField(value = "shitibianhao")	private String shitibianhao;	@TableField(value = "kecheng")	private String kecheng;	@TableField(value = "timu")	private String timu;	@TableField(value = "daan")	private String daan;	@TableField(value = "jiexi")	private String jiexi;	
    
	
	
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