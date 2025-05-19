package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Qiandaoqiantui;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface QiandaoqiantuiDao extends BaseMapper<Qiandaoqiantui> {

@Select("select * from qiandaoqiantui")
List<Map<String, Object>> daochuexcel();

//youxxianxci

//tonxgji1

}
