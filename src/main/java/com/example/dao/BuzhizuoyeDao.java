package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Buzhizuoye;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface BuzhizuoyeDao extends BaseMapper<Buzhizuoye> {

@Select("select * from buzhizuoye")
List<Map<String, Object>> daochuexcel();

//youxxianxci

//tonxgji1

}
