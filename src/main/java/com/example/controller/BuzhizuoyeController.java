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
import com.example.entity.Buzhizuoye;
import com.example.exception.CustomException;
import com.example.service.BuzhizuoyeService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.BuzhizuoyeVo;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping(value = "/buzhizuoye")
public class BuzhizuoyeController {

    @Resource
    private BuzhizuoyeService buzhizuoyeService;

    @PostMapping
    public Result<Buzhizuoye> add(@RequestBody BuzhizuoyeVo buzhizuoye) {
		//yoxuxiaxnci
        buzhizuoyeService.add(buzhizuoye);
        return Result.success(buzhizuoye);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("kecheng","课程");        row.put("zhangjie","章节");        row.put("zuoye","作业");        row.put("fabushijian","发布时间");        row.put("gonghao","工号");        row.put("mingzi","名字");        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = buzhizuoyeService.daochuexcel();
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
    public Result<Buzhizuoye> deleteList(@RequestBody BuzhizuoyeVo buzhizuoye) {
        buzhizuoyeService.deleteList(buzhizuoye.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        buzhizuoyeService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody BuzhizuoyeVo buzhizuoye) {
        buzhizuoyeService.update(buzhizuoye);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Buzhizuoye> detail(@PathVariable Integer id) {
        Buzhizuoye buzhizuoye = buzhizuoyeService.findById(id);
        return Result.success(buzhizuoye);
    }

    @GetMapping
    public Result<List<Buzhizuoye>> all() {
        return Result.success(buzhizuoyeService.list());
    }

    @PostMapping("/page")
    public Result<BuzhizuoyeVo> page(@RequestBody BuzhizuoyeVo buzhizuoyeVo) {
        return Result.success(buzhizuoyeService.findPage(buzhizuoyeVo));
    }
	//youupdt2login
}
