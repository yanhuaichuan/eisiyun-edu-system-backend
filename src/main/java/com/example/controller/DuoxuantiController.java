package com.example.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.example.common.Result;
import com.example.common.ResultCode;
import com.example.entity.Danxuanti;
import com.example.entity.Duoxuanti;
import com.example.exception.CustomException;
import com.example.service.DuoxuantiService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.DuoxuantiVo;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping(value = "/duoxuanti")
public class DuoxuantiController {

    @Resource
    private DuoxuantiService duoxuantiService;

    @PostMapping
    public Result<Duoxuanti> add(@RequestBody DuoxuantiVo duoxuanti) {
		//yoxuxiaxnci
        duoxuantiService.add(duoxuanti);
        return Result.success(duoxuanti);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("shitibianhao","试题编号");
        row.put("kecheng","课程");
        row.put("timu","题目");
        row.put("xuanxiangA","选项A");
        row.put("xuanxiangB","选项B");
        row.put("xuanxiangC","选项C");
        row.put("xuanxiangD","选项D");
        row.put("daan","答案");
        row.put("jiexi","解析");
        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = duoxuantiService.daochuexcel();
        for (Map<String, Object> map : daochuexcellist) {
            list.add(map);
        }
        // 2. 写excel
        ExcelWriter writer = ExcelUtil.getWriter(true);
        writer.write(list, true);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        response.setHeader("Content-Disposition","attachment;filename=chaoba.xlsx");
        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        writer.close();
        IoUtil.close(System.out);
    }
	
	

    @PostMapping("/deleteList")
    public Result<Duoxuanti> deleteList(@RequestBody DuoxuantiVo duoxuanti) {
        duoxuantiService.deleteList(duoxuanti.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        duoxuantiService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody DuoxuantiVo duoxuanti) {
        duoxuantiService.update(duoxuanti);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Duoxuanti> detail(@PathVariable Integer id) {
        Duoxuanti duoxuanti = duoxuantiService.findById(id);
        return Result.success(duoxuanti);
    }

    @GetMapping
    public Result<List<Duoxuanti>> all() {
        return Result.success(duoxuantiService.list());
    }

    @PostMapping("/page")
    public Result<DuoxuantiVo> page(@RequestBody DuoxuantiVo duoxuantiVo) {
        return Result.success(duoxuantiService.findPage(duoxuantiVo));
    }

    @PostMapping("/list")
    public Result<List<Duoxuanti>> getByIds(@RequestBody Integer[] ids) {
        List<Duoxuanti> list = duoxuantiService.findByIds(ids);
        return Result.success(list);
    }
}
