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
import com.example.entity.Chengji;
import com.example.exception.CustomException;
import com.example.service.ChengjiService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.ChengjiVo;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping(value = "/chengji")
public class ChengjiController {

    @Resource
    private ChengjiService chengjiService;

    @PostMapping
    public Result<Chengji> add(@RequestBody ChengjiVo chengji) {
		//yoxuxiaxnci
        chengjiService.add(chengji);
        return Result.success(chengji);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("yonghuming","用户名");        row.put("shijuanbianhao","试卷编号");        row.put("danxuanti","单选题");        row.put("duoxuanti","多选题");        row.put("tiankongti","填空题");        row.put("panduanti","判断题");        row.put("zongchengji","总成绩");        row.put("ceshishijian","测试时间");        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = chengjiService.daochuexcel();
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
    public Result<Chengji> deleteList(@RequestBody ChengjiVo chengji) {
        chengjiService.deleteList(chengji.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        chengjiService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody ChengjiVo chengji) {
        chengjiService.update(chengji);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Chengji> detail(@PathVariable Integer id) {
        Chengji chengji = chengjiService.findById(id);
        return Result.success(chengji);
    }

    @GetMapping
    public Result<List<Chengji>> all() {
        return Result.success(chengjiService.list());
    }

    @PostMapping("/page")
    public Result<ChengjiVo> page(@RequestBody ChengjiVo chengjiVo) {
        return Result.success(chengjiService.findPage(chengjiVo));
    }
	//youupdt2login
}
