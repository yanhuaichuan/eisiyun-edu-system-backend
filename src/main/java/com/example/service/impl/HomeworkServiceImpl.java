package com.example.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dao.HomeworkMapper;
import com.example.entity.Homework;
import com.example.service.HomeworkService;
import com.example.vo.HomeworkVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author norris
 */
@Service
public class HomeworkServiceImpl extends ServiceImpl<HomeworkMapper, Homework> implements HomeworkService {

    @Resource
    private HomeworkMapper homeworkMapper;


    @Override
    public HomeworkVo findPage(HomeworkVo homework) {
        Map wrapper = new HashMap();
        wrapper.put("kechengId", homework.getKechengId());
        wrapper.put("zhangjieId", homework.getZhangjieId());
        wrapper.put("status", homework.getStatus());
        wrapper.put("userId", homework.getUserId());
        wrapper.put("id", homework.getId());
        Page<Homework> page = new Page<>(homework.getCurrent(), homework.getCurrentNum());
        homeworkMapper.selectPageInner(page, wrapper);
        List<Homework> homeworkList = page.getRecords();
        homework.setList(homeworkList);
        homework.setPages(page.getPages());
        homework.setTotal(page.getTotal());
        homework.setCurrent(page.getCurrent());
        homework.setCurrentNum(page.getSize());
        return homework;
    }

    @Override
    public List<Homework> findUserInfo(String userId, String type) {
        List<Homework> homeworkList;
        if ("zhangjie".equals(type)) {
            homeworkList = homeworkMapper.selectFindZhangjieList(userId);
        } else {
            homeworkList = homeworkMapper.selectFindKechegList(userId);
        }
        return homeworkList;
    }

}
