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
import com.example.entity.Tiankongti;
import com.example.exception.CustomException;
import com.example.service.TiankongtiService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.TiankongtiVo;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping(value = "/tiankongti")
public class TiankongtiController {

    @Resource
    private TiankongtiService tiankongtiService;

    @PostMapping
    public Result<Tiankongti> add(@RequestBody TiankongtiVo tiankongti) {
		//yoxuxiaxnci
        tiankongtiService.add(tiankongti);
        return Result.success(tiankongti);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("shitibianhao","试题编号");
        row.put("kecheng","课程");
        row.put("timu","题目");
        row.put("daan","答案");
        row.put("jiexi","解析");
        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = tiankongtiService.daochuexcel();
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
    public Result<Tiankongti> deleteList(@RequestBody TiankongtiVo tiankongti) {
        tiankongtiService.deleteList(tiankongti.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        tiankongtiService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody TiankongtiVo tiankongti) {
        tiankongtiService.update(tiankongti);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Tiankongti> detail(@PathVariable Integer id) {
        Tiankongti tiankongti = tiankongtiService.findById(id);
        return Result.success(tiankongti);
    }

    @GetMapping
    public Result<List<Tiankongti>> all() {
        return Result.success(tiankongtiService.list());
    }

    @PostMapping("/page")
    public Result<TiankongtiVo> page(@RequestBody TiankongtiVo tiankongtiVo) {
        return Result.success(tiankongtiService.findPage(tiankongtiVo));
    }

    @PostMapping("/list")
    public Result<List<Tiankongti>> getByIds(@RequestBody Integer[] ids) {
        List<Tiankongti> list = tiankongtiService.findByIds(ids);
        return Result.success(list);
    }
}
