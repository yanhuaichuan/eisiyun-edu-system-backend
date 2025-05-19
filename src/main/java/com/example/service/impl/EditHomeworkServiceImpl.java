package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dao.EditHomeworkMapper;
import com.example.entity.*;
import com.example.service.*;
import com.example.vo.HomeworkVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EditHomeworkServiceImpl extends ServiceImpl<EditHomeworkMapper, EditHomework> implements EditHomeworkService {

    @Resource
    private DanxuantiService danxuantiService;
    @Resource
    private DuoxuantiService duoxuantiService;
    @Resource
    private PanduantiService panduantiService;
    @Resource
    private TiankongtiService tiankongtiService;

    @Resource
    private EditHomeworkMapper editHomeworkMapper;

    @Resource
    private HomeworkService homeworkService;

    @Override
    public Homework editHomework(String id) {
        Homework homeworkAll = new Homework();
        HomeworkVo param = new HomeworkVo();
        param.setId(Integer.valueOf(id));
        HomeworkVo page = homeworkService.findPage(param);
        Homework homeworkRes = page.getList().get(0);

        LambdaQueryWrapper<EditHomework> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(EditHomework::getHomeworkId, id);
        List<EditHomework> homeworks = editHomeworkMapper.selectList(wrapper);
        for (EditHomework homework : homeworks) {
            String timuType = homework.getTimuType();
            String timuId = homework.getTimuId();
            switch (timuType) {
                case "DXT":
                    homework.setSingleChoiceQuestion(danxuantiService.getBaseMapper().selectById(timuId));
                    break;
                case "DUT":
                    homework.setMultipleChoiceQuestion(duoxuantiService.getBaseMapper().selectById(timuId));
                    break;
                case "TKT":
                    homework.setFillInTheBlanksQuestion(tiankongtiService.getBaseMapper().selectById(timuId));
                    break;
                case "PDT":
                    homework.setShortAnswerQuestion(panduantiService.getBaseMapper().selectById(timuId));
                    break;
            }
        }
        BeanUtil.copyProperties(homeworkRes, homeworkAll);
        homeworkAll.setEditHomeworkList(homeworks);
        return homeworkAll;
    }

    @Override
    public void submitHomework(Map<String, Object> homework) {
        List<Map<String, Object>> singleAnswers = (List<Map<String, Object>>) homework.get("singleAnswers");
        List<Map<String, Object>> multipleAnswers = (List<Map<String, Object>>) homework.get("multipleAnswers");
        List<Map<String, Object>> fillAnswers = (List<Map<String, Object>>) homework.get("fillAnswers");
        List<Map<String, Object>> shortAnswers = (List<Map<String, Object>>) homework.get("shortAnswers");
        // 答题设置
        // 1. 答题状态
        Homework homeworkInfo = new Homework();
        homeworkInfo.setId((Integer) homework.get("homeworkId"));
        homeworkInfo.setStatus("已提交");
        homeworkService.updateById(homeworkInfo);
        // 2. 答题答案
        processQuestion(singleAnswers);
        processQuestion(multipleAnswers);
        processQuestion(fillAnswers);
        processQuestion(shortAnswers);
    }

    @Override
    public Map<String, Object> resultRate(String userId) {

        List<Integer> resultStrList = homeworkService.lambdaQuery().eq(Homework::getUserId, userId).list().stream().map(Homework::getId).collect(Collectors.toList());

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("correctCount", this.lambdaQuery().in(EditHomework::getHomeworkId, resultStrList).list().stream().filter(res -> "正确".equals(res.getStatus())).count());
        resultMap.put("wrongCount", this.lambdaQuery().in(EditHomework::getHomeworkId, resultStrList).list().stream().filter(res -> "错误".equals(res.getStatus())).count());
        return resultMap;
    }

    private void processQuestion(List<Map<String, Object>> multipleAnswers) {
        if (CollUtil.isNotEmpty(multipleAnswers)) {
            for (Map<String, Object> answer : multipleAnswers) {
                LambdaUpdateWrapper<EditHomework> wrapper = new LambdaUpdateWrapper<>();
                wrapper.set(EditHomework::getStatus, answer.get("answerStatus").toString());
                wrapper.set(EditHomework::getAnswer, answer.get("answer").toString());
                wrapper.eq(EditHomework::getId, answer.get("id"));
                wrapper.eq(EditHomework::getTimuType, answer.get("type"));
                this.update(wrapper);
            }
        }
    }
}
