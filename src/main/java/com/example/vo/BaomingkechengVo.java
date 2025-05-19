package com.example.vo;
import com.example.entity.Baomingkecheng;
import lombok.Data;
import java.util.List;
@Data
public class BaomingkechengVo extends Baomingkecheng {
	private List<Baomingkecheng> list;//所有数据
    private long pages;//总页数
    private long total;//总记录数
    private long current;//当前页
    private long currentNum = 10;//当前页数据数

    private String yonghuming;

}