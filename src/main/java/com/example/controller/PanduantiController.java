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
import com.example.entity.Panduanti;
import com.example.exception.CustomException;
import com.example.service.PanduantiService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.PanduantiVo;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping(value = "/panduanti")
public class PanduantiController {

    @Resource
    private PanduantiService panduantiService;

    @PostMapping
    public Result<Panduanti> add(@RequestBody PanduantiVo panduanti) {
		//yoxuxiaxnci
        panduantiService.add(panduanti);
        return Result.success(panduanti);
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
        List<Map<String, Object>> daochuexcellist = panduantiService.daochuexcel();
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
    public Result<Panduanti> deleteList(@RequestBody PanduantiVo panduanti) {
        panduantiService.deleteList(panduanti.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        panduantiService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody PanduantiVo panduanti) {
        panduantiService.update(panduanti);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Panduanti> detail(@PathVariable Integer id) {
        Panduanti panduanti = panduantiService.findById(id);
        return Result.success(panduanti);
    }

    @GetMapping
    public Result<List<Panduanti>> all() {
        return Result.success(panduantiService.list());
    }

    @PostMapping("/page")
    public Result<PanduantiVo> page(@RequestBody PanduantiVo panduantiVo) {
        return Result.success(panduantiService.findPage(panduantiVo));
    }

    @PostMapping("/list")
    public Result<List<Panduanti>> getByIds(@RequestBody Integer[] ids) {
        List<Panduanti> list = panduantiService.findByIds(ids);
        return Result.success(list);
    }
}
