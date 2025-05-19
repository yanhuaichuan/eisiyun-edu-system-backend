package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.CourseComment;

import java.util.List;
import java.util.Map;

public interface CourseCommentService extends IService<CourseComment> {
    List<CourseComment> getCommentsByCourseNo(String courseNo);

    IPage<CourseComment> getCommentList(Map<String, Object> params);
}