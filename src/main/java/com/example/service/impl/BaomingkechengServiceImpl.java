package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dao.BaomingkechengDao;
import com.example.entity.*;
import com.example.service.*;
import com.example.vo.BaomingkechengVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service("baomingkechengService")
public class BaomingkechengServiceImpl extends ServiceImpl<BaomingkechengDao, Baomingkecheng> implements BaomingkechengService {

    @Resource
    private BaomingkechengDao baomingkechengDao;

    @Resource
    private HomeworkService homeworkService;

    @Resource
    private EditHomeworkService editHomeworkService;

    @Resource
    private ZhangjieService zhangjieService;

    @Resource
    private ShijuanService shijuanService;

    @Resource
    private KechengService kechengService;

    @Resource
    private QuestionService questionService;

    public Baomingkecheng add(Baomingkecheng baomingkecheng) {

        //youquchong1
        baomingkecheng.setAddtime(new Date());
        baomingkechengDao.insert(baomingkecheng);


        // 将该课程对应的题目和试卷都放到报名的学生里面
        String kechengbianhao = baomingkecheng.getKechengbianhao();

        LambdaQueryWrapper<Kecheng> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Kecheng::getKechengbianhao, kechengbianhao);
        Kecheng kecheng = kechengService.getOne(wrapper);

        LambdaQueryWrapper<Zhangjie> zhangjieWrapper = Wrappers.lambdaQuery();
        zhangjieWrapper.eq(Zhangjie::getKechengbianhao, kechengbianhao);
        List<Zhangjie> list = zhangjieService.list(zhangjieWrapper);
        for (Zhangjie zhangjie : list) {

            LambdaQueryWrapper<Shijuan> queryWrapper = Wrappers.lambdaQuery();
            queryWrapper.eq(Shijuan::getZhangjie, zhangjie.getId());
            List<Shijuan> shijuanList = shijuanService.list(queryWrapper);
            for (Shijuan shijuan : shijuanList) {
                Homework homework = new Homework();
                homework.setKechengId(String.valueOf(kecheng.getId()));
                homework.setZhangjieId(String.valueOf(zhangjie.getId()));
                homework.setShijuanId(String.valueOf(shijuan.getId()));
                homework.setUserId(baomingkecheng.getUserId());
                homework.setStatus("未提交");
                homeworkService.save(homework);


                // 查询该课程中对应报名的题目

                Integer id = shijuan.getId();

                LambdaQueryWrapper<Question> questionWrapper = Wrappers.lambdaQuery();
                questionWrapper.eq(Question::getShijuanId, id);
                List<Question> questionList = questionService.list(questionWrapper);
                for (Question question : questionList) {
                    EditHomework editHomework = new EditHomework();
                    editHomework.setId(0);
                    editHomework.setTimuId(question.getTimuId());
                    editHomework.setHomeworkId(String.valueOf(homework.getId()));
                    editHomework.setAnswer("");
                    editHomework.setStatus("未填充");
                    editHomework.setTimuType(question.getTimuType());
                    editHomeworkService.save(editHomework);
                }
            }
        }
        return baomingkecheng;
    }


    public void delete(Long id) {
        baomingkechengDao.deleteById(id);
    }


    public void update(Baomingkecheng baomingkecheng) {
        //youquchong2
        baomingkechengDao.updateById(baomingkecheng);
    }

    @Override
    public List<Map<String, Object>> daochuexcel() {
        return baomingkechengDao.daochuexcel();
    }

    @Override
    public Baomingkecheng findById(Integer id) {
        return baomingkechengDao.selectById(id);
    }

    public BaomingkechengVo findPage(BaomingkechengVo baomingkechengVo) {
        LambdaQueryWrapper<Baomingkecheng> wrapper = Wrappers.lambdaQuery();
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getBaomingbianhao()), Baomingkecheng::getBaomingbianhao, baomingkechengVo.getBaomingbianhao());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getKechengbianhao()), Baomingkecheng::getKechengbianhao, baomingkechengVo.getKechengbianhao());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getLeixing()), Baomingkecheng::getLeixing, baomingkechengVo.getLeixing());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getKechengmingcheng()), Baomingkecheng::getKechengmingcheng, baomingkechengVo.getKechengmingcheng());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getKebaorenshu()), Baomingkecheng::getKebaorenshu, baomingkechengVo.getKebaorenshu());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getBaomingrenshu()), Baomingkecheng::getBaomingrenshu, baomingkechengVo.getBaomingrenshu());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getJiaoshigonghao()), Baomingkecheng::getJiaoshigonghao, baomingkechengVo.getJiaoshigonghao());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getJiaoshixingming()), Baomingkecheng::getJiaoshixingming, baomingkechengVo.getJiaoshixingming());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getJiaoshidianhua()), Baomingkecheng::getJiaoshidianhua, baomingkechengVo.getJiaoshidianhua());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getYonghuming()), Baomingkecheng::getYonghuming, baomingkechengVo.getYonghuming());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getXueshengxingming()), Baomingkecheng::getXueshengxingming, baomingkechengVo.getXueshengxingming());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getXueshengdianhua()), Baomingkecheng::getXueshengdianhua, baomingkechengVo.getXueshengdianhua());
        wrapper.like(ObjectUtils.isNotEmpty(baomingkechengVo.getBeizhu()), Baomingkecheng::getBeizhu, baomingkechengVo.getBeizhu());
        wrapper.eq(ObjectUtils.isNotEmpty(baomingkechengVo.getIssh()), Baomingkecheng::getIssh, baomingkechengVo.getIssh());

        wrapper.orderByDesc(Baomingkecheng::getId);
        Page<Baomingkecheng> page = new Page<>(baomingkechengVo.getCurrent(), baomingkechengVo.getCurrentNum());
        baomingkechengDao.selectPage(page, wrapper);
        List<Baomingkecheng> baomingkechengs = page.getRecords();
        baomingkechengVo.setList(baomingkechengs);
        baomingkechengVo.setPages(page.getPages());
        baomingkechengVo.setTotal(page.getTotal());
        baomingkechengVo.setCurrent(page.getCurrent());
        baomingkechengVo.setCurrentNum(page.getSize());
        return baomingkechengVo;
    }

    @Override
    public void deleteList(List<Baomingkecheng> list) {
        List<Integer> ids = list.stream().map(Baomingkecheng::getId).collect(Collectors.toList());
        baomingkechengDao.deleteBatchIds(ids);
    }


    //youxxianxci
}
