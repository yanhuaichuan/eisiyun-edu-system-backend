package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Chengji;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface ChengjiDao extends BaseMapper<Chengji> {

@Select("select * from chengji")
List<Map<String, Object>> daochuexcel();

//youxxianxci

//tonxgji1

}
