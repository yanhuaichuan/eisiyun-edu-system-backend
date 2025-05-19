package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Danxuanti;
import com.example.entity.Tiankongti;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface TiankongtiDao extends BaseMapper<Tiankongti> {

    @Select("select * from tiankongti")
    List<Map<String, Object>> daochuexcel();

    @Select("select * from tiankongti where kecheng=#{kecheng}")
    List<Tiankongti> selectByKecheng(String kecheng);

    List<Tiankongti> selectByIds(Integer[] ids);
}
