package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Kechengleixing;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface KechengleixingDao extends BaseMapper<Kechengleixing> {

@Select("select * from kechengleixing")
List<Map<String, Object>> daochuexcel();

//youxxianxci

//tonxgji1

}
