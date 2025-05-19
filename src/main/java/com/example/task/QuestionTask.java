package com.example.task;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.example.entity.*;
import com.example.service.*;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
@EnableScheduling
public class QuestionTask {


    @Resource
    private KechengService kechengService;

    @Resource
    private ZhangjieService zhangjieService;

    @Resource
    private ShijuanService shijuanService;

    @Resource
    private HomeworkService homeworkService;

    @Resource
    private EditHomeworkService editHomeworkService;


    @Resource
    private QuestionService questionService;


    @Resource
    private BaomingkechengService baomingkechengService;


    //    @Scheduled(cron = "10,30,59 * * * * *")
    @Scheduled(cron = "10 * * * * *")
    public void publishQuestion() {

        // 查询所有被学生报名的课程
        List<Baomingkecheng> baomingkechengList = baomingkechengService.list();
        for (Baomingkecheng baomingkecheng : baomingkechengList) {

            String kechengbianhao = baomingkecheng.getKechengbianhao();
            // 将该课程对应的题目和试卷都放到报名的学生里面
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
                    // TODO  判断该试卷也没有被绑定到学生作业中
                    Integer shijuanId = shijuan.getId();
                    LambdaQueryWrapper<Homework> wrapper1 = Wrappers.lambdaQuery();
                    wrapper1.eq(Homework::getShijuanId, shijuanId);
                    int count = homeworkService.count(wrapper1);

                    if (count >= 0) {
                        continue;
                    }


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
        }


    }
}
