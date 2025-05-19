package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.EditHomework;
import com.example.entity.Homework;

import java.util.Map;

public interface EditHomeworkService extends IService<EditHomework> {
    Homework editHomework(String id);

    void submitHomework(Map<String, Object> homework);

    Map<String, Object> resultRate(String userId);
}
