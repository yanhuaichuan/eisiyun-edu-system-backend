package com.example.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.entity.Homework;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface HomeworkMapper extends BaseMapper<Homework> {

    IPage<Homework> selectPageInner(IPage<Homework> page, @Param("ew") Map wrapper);

    List<Homework> selectFindZhangjieList(@Param("userId") String userId);

    List<Homework> selectFindKechegList(@Param("userId") String userId);
}