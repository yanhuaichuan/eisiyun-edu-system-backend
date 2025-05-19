package com.example.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.example.common.Result;
import com.example.dao.ZjkcBindMapper;
import com.example.entity.Kecheng;
import com.example.entity.Zhangjie;
import com.example.entity.ZjkcBind;
import com.example.service.KechengService;
import com.example.service.ZhangjieService;
import com.example.vo.KechengVo;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/kecheng")
public class KechengController {

    @Resource
    private KechengService kechengService;

    @Resource
    private ZjkcBindMapper zjkcBindMapper;

    @Resource
    private ZhangjieService zhangjieService;

    @PostMapping
    public Result<Kecheng> add(@RequestBody KechengVo kecheng) {
        //yoxuxiaxnci
        kechengService.add(kecheng);
        List<String> zhangjie = kecheng.getZhangjie();
        // 新增章节
        if (CollUtil.isNotEmpty(zhangjie)) {
            for (String temp : zhangjie) {
                ZjkcBind zjkcBind = new ZjkcBind();
                zjkcBind.setZjId(temp);
                zjkcBind.setKcId(kecheng.getId().toString());
                zjkcBindMapper.insert(zjkcBind);
            }
        }

        return Result.success(kecheng);
    }


    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("kechengbianhao", "课程编号");
        row.put("leixing", "类型");
        row.put("kechengmingcheng", "课程名称");
        row.put("miaoshu", "描述");
        row.put("kebaorenshu", "可报人数");
        row.put("jiaoshigonghao", "教师工号");
        row.put("jiaoshixingming", "教师姓名");
        row.put("jiaoshidianhua", "教师电话");
        row.put("beizhu", "备注");


        row.put("addtime", "添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = kechengService.daochuexcel();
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
    public Result<Kecheng> deleteList(@RequestBody KechengVo kecheng) {
        kechengService.deleteList(kecheng.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        kechengService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody KechengVo kecheng) {

        kechengService.update(kecheng);
        List<String> zhangjie = kecheng.getZhangjie();
        if (CollUtil.isNotEmpty(zhangjie)) {
            // 删除原有章节
            LambdaQueryWrapper<ZjkcBind> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(ZjkcBind::getKcId, kecheng.getId());
            zjkcBindMapper.delete(wrapper);

            // 新增章节
            for (String temp : zhangjie) {
                ZjkcBind zjkcBind = new ZjkcBind();
                zjkcBind.setZjId(temp);
                zjkcBind.setKcId(kecheng.getId().toString());
                zjkcBindMapper.insert(zjkcBind);
            }

        }
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Kecheng> detail(@PathVariable Integer id) {
        Kecheng kecheng = kechengService.findById(id);

        LambdaQueryWrapper<ZjkcBind> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ZjkcBind::getKcId, id);
        List<ZjkcBind> zjkcBinds = zjkcBindMapper.selectList(wrapper);
        if (CollUtil.isNotEmpty(zjkcBinds)) {
            List<String> zjIds = zjkcBinds.stream().map(ZjkcBind::getZjId).collect(Collectors.toList());

            kecheng.setSelectedZhangjieText(String.join(",", zhangjieService.getBaseMapper().
                    selectBatchIds(zjIds).stream().
                    map(Zhangjie::getName).collect(Collectors.toList())));
        }
        return Result.success(kecheng);
    }

    @GetMapping("allList/{yonghuming}")
    public Result<List<Kecheng>> all(@PathVariable String yonghuming) {
        if ("admin".equals(yonghuming)) {
            yonghuming = null;
        }
        return Result.success(kechengService.lambdaQuery().eq(StrUtil.isNotBlank(yonghuming), Kecheng::getJiaoshigonghao, yonghuming).list());
    }

    @PostMapping("/page")
    public Result<KechengVo> page(@RequestBody KechengVo kechengVo) {
        return Result.success(kechengService.findPage(kechengVo));
    }

    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        ExcelReader reader = ExcelUtil.getReader(file.getInputStream());
        List<Kecheng> kechengs = reader.readAll(Kecheng.class);

        kechengService.saveBatch(kechengs);
        return Result.success();
    }

    //youupdt2login
}
