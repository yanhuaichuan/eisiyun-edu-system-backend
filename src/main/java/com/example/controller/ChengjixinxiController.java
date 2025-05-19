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
import com.example.entity.Chengjixinxi;
import com.example.exception.CustomException;
import com.example.service.ChengjixinxiService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.ChengjixinxiVo;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

import cn.hutool.poi.excel.ExcelReader;
import org.springframework.web.multipart.MultipartFile;
import java.util.function.Function;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/chengjixinxi")
public class ChengjixinxiController {

    @Resource
    private ChengjixinxiService chengjixinxiService;

    @PostMapping
    public Result<Chengjixinxi> add(@RequestBody ChengjixinxiVo chengjixinxi) {
		//yoxuxiaxnci
        chengjixinxiService.add(chengjixinxi);
        return Result.success(chengjixinxi);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("chengjibianhao","成绩编号");        row.put("kechengbianhao","课程编号");        row.put("kechengmingcheng","课程名称");        row.put("yonghuming","用户名");        row.put("xueshengxingming","学生姓名");        row.put("zuoyeqingkuang","作业情况");        row.put("chengji","成绩");        row.put("xuefen","学分");        row.put("jiaoshigonghao","教师工号");        row.put("jiaoshixingming","教师姓名");        row.put("jiaoshidianhua","教师电话");        row.put("beizhu","备注");        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = chengjixinxiService.daochuexcel();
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
    public Result<Chengjixinxi> deleteList(@RequestBody ChengjixinxiVo chengjixinxi) {
        chengjixinxiService.deleteList(chengjixinxi.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        chengjixinxiService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody ChengjixinxiVo chengjixinxi) {
        chengjixinxiService.update(chengjixinxi);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Chengjixinxi> detail(@PathVariable Integer id) {
        Chengjixinxi chengjixinxi = chengjixinxiService.findById(id);
        return Result.success(chengjixinxi);
    }

    @GetMapping
    public Result<List<Chengjixinxi>> all() {
        return Result.success(chengjixinxiService.list());
    }

    @PostMapping("/page")
    public Result<ChengjixinxiVo> page(@RequestBody ChengjixinxiVo chengjixinxiVo) {
        return Result.success(chengjixinxiService.findPage(chengjixinxiVo));
    }
	
	@PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        ExcelReader reader = ExcelUtil.getReader(file.getInputStream());
        List<Chengjixinxi> chengjixinxis = reader.readAll(Chengjixinxi.class);
		
        chengjixinxiService.saveBatch(chengjixinxis);
        return Result.success();
    }
	
	//youupdt2login
}
