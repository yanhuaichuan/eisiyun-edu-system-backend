package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Jiaoshi;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface JiaoshiDao extends BaseMapper<Jiaoshi> {

@Select("select * from jiaoshi")
List<Map<String, Object>> daochuexcel();

//youxxianxci

//tonxgji1

}
