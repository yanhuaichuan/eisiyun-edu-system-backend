package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Kebiao;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface KebiaoDao extends BaseMapper<Kebiao> {

@Select("select * from kebiao")
List<Map<String, Object>> daochuexcel();

//youxxianxci

//tonxgji1

}
