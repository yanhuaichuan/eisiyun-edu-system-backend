package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Shijuan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface ShijuanDao extends BaseMapper<Shijuan> {

    @Select("select * from shijuan")
    List<Map<String, Object>> daochuexcel();

}
