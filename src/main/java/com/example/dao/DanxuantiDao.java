package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Danxuanti;
import com.example.entity.Tiankongti;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface DanxuantiDao extends BaseMapper<Danxuanti> {

    @Select("select * from danxuanti")
    List<Map<String, Object>> daochuexcel();

    @Select("select * from danxuanti where kecheng=#{kecheng}")
    List<Danxuanti> selectByKecheng(String kecheng);

//    @Select("select * from danxuanti where id in <foreach collection='array' item='id' open='(' close=')' separator=','>#{id}</foreach>")
//    @Select("select * from danxuanti where id in <foreach collection='array' index='index' item='id' open='(' separator=',' close=')'>#{array[${index}]}</foreach>")
    List<Danxuanti> selectByIds(Integer[] ids);

}
