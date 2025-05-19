package com.example.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dao.CourseCommentMapper;
import com.example.entity.CourseComment;
import com.example.entity.Jiaoshi;
import com.example.entity.Kecheng;
import com.example.entity.Xuesheng;
import com.example.service.CourseCommentService;
import com.example.service.JiaoshiService;
import com.example.service.KechengService;
import com.example.service.XueshengService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CourseCommentServiceImpl extends ServiceImpl<CourseCommentMapper, CourseComment> implements CourseCommentService {

    @Resource
    private XueshengService xueshengService;

    @Resource
    private JiaoshiService jiaoshiService;

    @Resource
    private KechengService kechengService;

    @Override
    public List<CourseComment> getCommentsByCourseNo(String courseNo) {

        List<CourseComment> courseComments = lambdaQuery().eq(CourseComment::getCourseNo, courseNo).orderByDesc(CourseComment::getCreateTime).list();

        for (CourseComment courseComment : courseComments) {
            String yonghuming = courseComment.getYonghuming();
            Xuesheng xuesheng = xueshengService.lambdaQuery().eq(Xuesheng::getYonghuming, yonghuming).one();
            if (null != xuesheng) {
                courseComment.setAuthor(xuesheng.getXueshengxingming());
            }

            Jiaoshi jiaoshi = jiaoshiService.lambdaQuery().eq(Jiaoshi::getJiaoshigonghao, yonghuming).one();
            if (null != jiaoshi) {
                courseComment.setAuthor(jiaoshi.getJiaoshixingming());
            }
        }
        return courseComments;
    }

    @Override
    public IPage<CourseComment> getCommentList(Map<String, Object> params) {
        Integer page = Integer.parseInt((String) params.get("page"));
        Integer limit = Integer.parseInt((String) params.get("limit"));
        String courseNo = (String) params.get("course_no");
        String author = (String) params.get("author");
        String yonghuming = (String) params.get("yonghuming");

        Page<CourseComment> commentPage = new Page<>(page, limit);
        QueryWrapper<CourseComment> queryWrapper = new QueryWrapper<>();

        if (!"admin".equals(yonghuming)) {

            List<Kecheng> kechengList = kechengService.lambdaQuery().eq(Kecheng::getJiaoshigonghao, yonghuming).list();
            if (CollUtil.isNotEmpty(kechengList)) {
                List<String> kechengbianhaoList = kechengList.stream().map(Kecheng::getKechengbianhao).collect(Collectors.toList());
                queryWrapper.in("course_no", kechengbianhaoList);
            }
        }
        if (courseNo != null && !courseNo.isEmpty()) {
            queryWrapper.like("course_no", courseNo);
        }
        if (author != null && !author.isEmpty()) {
            queryWrapper.like("author", author);
        }

        IPage<CourseComment> paged = this.page(commentPage, queryWrapper);
        List<CourseComment> records = paged.getRecords();
        for (CourseComment record : records) {
            record.setAuthor(xueshengService.lambdaQuery().eq(Xuesheng::getYonghuming, record.getYonghuming()).one().getXueshengxingming());
        }

        return paged;
    }
}