package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Jiaoshileixing;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface JiaoshileixingDao extends BaseMapper<Jiaoshileixing> {

@Select("select * from jiaoshileixing")
List<Map<String, Object>> daochuexcel();

//youxxianxci

//tonxgji1

}
