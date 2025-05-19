package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Yuyuejiaoshi;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface YuyuejiaoshiDao extends BaseMapper<Yuyuejiaoshi> {

@Select("select * from yuyuejiaoshi")
List<Map<String, Object>> daochuexcel();

//youxxianxci

//tonxgji1

}
