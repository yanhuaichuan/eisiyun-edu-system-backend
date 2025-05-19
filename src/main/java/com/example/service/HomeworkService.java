package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Homework;
import com.example.vo.HomeworkVo;

import java.util.List;
import java.util.Map;

public interface HomeworkService extends IService<Homework> {

    HomeworkVo findPage(HomeworkVo comment);

    List<Homework> findUserInfo(String userId, String zhangjie);

}
