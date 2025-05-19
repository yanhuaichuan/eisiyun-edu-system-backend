package com.example.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.example.common.Result;
import com.example.entity.*;
import com.example.exception.CustomException;
import com.example.service.HomeworkService;
import com.example.service.QuestionService;
import com.example.service.ShijuanService;
import com.example.utils.BeanUtil;
import com.example.vo.ShijuanVo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/shijuan")
public class ShijuanController {

    @Resource
    private ShijuanService shijuanService;

    @Resource
    private QuestionService questionService;

    @Resource
    private HomeworkService homeworkService;

    @PostMapping
    public Result<Shijuan> add(@RequestBody ShijuanVo shijuan) {


        // 查重

//        LambdaQueryWrapper<Shijuan> wrapper = Wrappers.lambdaQuery();
//        wrapper.eq(Shijuan::getZhangjie, shijuan.getZhangjie());
//        int count = shijuanService.count(wrapper);
//        if (count >= 1) {
//            return Result.error("500","抱歉为重复的章节设置作业");
//        }


        List<Danxuanti> danxuantiList = shijuan.getDanxuantiList();
        List<Duoxuanti> duoxuantiList = shijuan.getDuoxuantiList();
        List<Panduanti> panduantiList = shijuan.getPanduantiList();
        List<Tiankongti> tiankongtiList = shijuan.getTiankongtiList();

        if (CollUtil.isEmpty(duoxuantiList) && CollUtil.isEmpty(danxuantiList)
                && CollUtil.isEmpty(panduantiList) && CollUtil.isEmpty(tiankongtiList)) {
            throw new CustomException("-1", "请选择题目！");
        }

        //yoxuxiaxnci
        shijuanService.add(shijuan);


        if (CollUtil.isNotEmpty(duoxuantiList) || CollUtil.isNotEmpty(danxuantiList)
                || CollUtil.isNotEmpty(panduantiList) || CollUtil.isNotEmpty(tiankongtiList)) {
            List<Question> questionList = saveQuestionInfo(shijuan, tiankongtiList, danxuantiList, panduantiList, duoxuantiList);
            questionService.saveBatch(questionList);
        }

        // TODO 影响报名课程的学生


        return Result.success(shijuan);
    }

    private static void batchProcessData(List<?> danxuantiList, Integer id, String type, List<Question> questionList) {

        if (CollUtil.isNotEmpty(danxuantiList)) {
            for (Object map : danxuantiList) {
                Map<String, Object> resultMap = BeanUtil.beanToMap(map);
                Integer timuId = (Integer) resultMap.get("id");
                Question question = new Question();
                question.setShijuanId(id.toString());
                question.setTimuId(timuId.toString());
                question.setTimuType(type);
                questionList.add(question);
            }
        }

    }


    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("shijuanbianhao", "试卷编号");
        row.put("kaikaoshijian", "开考时间");
        row.put("kecheng", "课程");
        row.put("danxuantishu", "单选题数");
        row.put("duoxuantishu", "多选题数");
        row.put("panduantishu", "判断题数");
        row.put("tiankongtishu", "填空题数");
        row.put("faburen", "发布人");


        row.put("addtime", "添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = shijuanService.daochuexcel();
        for (Map<String, Object> map : daochuexcellist) {
            list.add(map);
        }
        // 2. 写excel
        ExcelWriter writer = ExcelUtil.getWriter(true);
        writer.write(list, true);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        response.setHeader("Content-Disposition", "attachment;filename=chaoba.xlsx");
        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        writer.close();
        IoUtil.close(System.out);
    }


    @PostMapping("/deleteList")
    public Result<Shijuan> deleteList(@RequestBody ShijuanVo shijuan) {
        shijuanService.deleteList(shijuan.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        // TODO 影响报名课程的学生

        shijuanService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody ShijuanVo shijuan) {


        // 学生报名了的课程那试卷无法修改
        LambdaQueryWrapper<Homework> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(Homework::getShijuanId, shijuan.getId());
        int count = homeworkService.count(queryWrapper);
        if (count >= 1) {
            return Result.error("500", "抱歉，目前题目不支持修改，已经发布给学生");
        }

        List<Danxuanti> danxuantiList = shijuan.getDanxuantiList();
        List<Duoxuanti> duoxuantiList = shijuan.getDuoxuantiList();
        List<Panduanti> panduantiList = shijuan.getPanduantiList();
        List<Tiankongti> tiankongtiList = shijuan.getTiankongtiList();

        // 修改题目信息
        if (CollUtil.isEmpty(duoxuantiList) && CollUtil.isEmpty(danxuantiList)
                && CollUtil.isEmpty(panduantiList) && CollUtil.isEmpty(tiankongtiList)) {
            throw new CustomException("-1", "请选择题目！");
        }

        //yoxuxiaxnci
        shijuanService.update(shijuan);

        if (CollUtil.isNotEmpty(duoxuantiList) || CollUtil.isNotEmpty(danxuantiList)
                || CollUtil.isNotEmpty(panduantiList) || CollUtil.isNotEmpty(tiankongtiList)) {

            LambdaQueryWrapper<Question> wrapper = Wrappers.lambdaQuery();
            wrapper.eq(Question::getShijuanId, shijuan.getId());
            questionService.remove(wrapper);
            List<Question> questionList = saveQuestionInfo(shijuan, tiankongtiList, danxuantiList, panduantiList, duoxuantiList);
            questionService.saveBatch(questionList);
        }
        // TODO 影响报名课程的学生

        return Result.success();
    }

    private static List<Question> saveQuestionInfo(ShijuanVo shijuan, List<Tiankongti> tiankongtiList, List<Danxuanti> danxuantiList, List<Panduanti> panduantiList, List<Duoxuanti> duoxuantiList) {
        List<Question> questionList = new ArrayList<>();
        Integer id = shijuan.getId();
        batchProcessData(tiankongtiList, id, "TKT", questionList);
        batchProcessData(danxuantiList, id, "DXT", questionList);
        batchProcessData(panduantiList, id, "PDT", questionList);
        batchProcessData(duoxuantiList, id, "DUT", questionList);
        return questionList;
    }

    @GetMapping("/{id}")
    public Result<ShijuanVo> detail(@PathVariable Integer id) {
        ShijuanVo shijuan = shijuanService.findById(id);
        return Result.success(shijuan);
    }

    @GetMapping
    public Result<List<Shijuan>> all() {
        return Result.success(shijuanService.list());
    }

    @PostMapping("/page")
    public Result<ShijuanVo> page(@RequestBody ShijuanVo shijuanVo) {
        return Result.success(shijuanService.findPage(shijuanVo));
    }
}
