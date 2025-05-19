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
import com.example.exception.CustomException;
import com.example.service.DanxuantiService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.DanxuantiVo;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping(value = "/danxuanti")
public class DanxuantiController {

    @Resource
    private DanxuantiService danxuantiService;

    @PostMapping
    public Result<Danxuanti> add(@RequestBody DanxuantiVo danxuanti) {
		//yoxuxiaxnci
        danxuantiService.add(danxuanti);
        return Result.success(danxuanti);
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
        List<Map<String, Object>> daochuexcellist = danxuantiService.daochuexcel();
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
    public Result<Danxuanti> deleteList(@RequestBody DanxuantiVo danxuanti) {
        danxuantiService.deleteList(danxuanti.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        danxuantiService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody DanxuantiVo danxuanti) {
        danxuantiService.update(danxuanti);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Danxuanti> detail(@PathVariable Integer id) {
        Danxuanti danxuanti = danxuantiService.findById(id);
        return Result.success(danxuanti);
    }

    @GetMapping
    public Result<List<Danxuanti>> all() {
        return Result.success(danxuantiService.list());
    }

    @PostMapping("/page")
    public Result<DanxuantiVo> page(@RequestBody DanxuantiVo danxuantiVo) {
        return Result.success(danxuantiService.findPage(danxuantiVo));
    }

    @PostMapping("/list")
    public Result<List<Danxuanti>> getByIds(@RequestBody Integer[] ids) {
        List<Danxuanti> list = danxuantiService.findByIds(ids);
        return Result.success(list);
    }
}
