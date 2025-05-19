package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.entity.Danxuanti;
import com.example.entity.Panduanti;
import com.example.entity.Tiankongti;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface PanduantiDao extends BaseMapper<Panduanti> {

    @Select("select * from panduanti")
    List<Map<String, Object>> daochuexcel();

    @Select("select * from panduanti where kecheng=#{kecheng}")
    List<Panduanti> selectByKecheng(String kecheng);

    List<Panduanti> selectByIds(Integer[] ids);
}
