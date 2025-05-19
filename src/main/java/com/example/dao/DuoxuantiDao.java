package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Danxuanti;
import com.example.entity.Duoxuanti;
import com.example.entity.Tiankongti;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface DuoxuantiDao extends BaseMapper<Duoxuanti> {

    @Select("select * from duoxuanti")
    List<Map<String, Object>> daochuexcel();

    @Select("select * from duoxuanti where kecheng=#{kecheng}")
    List<Duoxuanti> selectByKecheng(String kecheng);

    List<Duoxuanti> selectByIds(Integer[] ids);

}
