package com.example.vo;
import com.example.entity.Buzhizuoye;
import lombok.Data;
import java.util.List;
@Data
public class BuzhizuoyeVo extends Buzhizuoye {
	private List<Buzhizuoye> list;//所有数据
    private long pages;//总页数
    private long total;//总记录数
    private long current;//当前页
    private long currentNum = 10;//当前页数据数

    private String username;

    private String role;
}