package com.example.vo;

import com.example.entity.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
public class ShijuanVo extends Shijuan {
    private List<Shijuan> list;//所有数据
    private long pages;//总页数
    private long total;//总记录数
    private long current;//当前页
    private long currentNum = 10;//当前页数据数


    private List<Danxuanti> danxuantiList = new ArrayList<>();
    private List<Duoxuanti> duoxuantiList = new ArrayList<>();
    private List<Panduanti> panduantiList = new ArrayList<>();
    private List<Tiankongti> tiankongtiList = new ArrayList<>();

}