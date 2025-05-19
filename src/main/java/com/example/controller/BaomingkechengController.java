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
import com.example.entity.Baomingkecheng;
import com.example.exception.CustomException;
import com.example.service.BaomingkechengService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.BaomingkechengVo;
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
@RequestMapping(value = "/baomingkecheng")
public class BaomingkechengController {

    @Resource
    private BaomingkechengService baomingkechengService;

    @PostMapping
    public Result<Baomingkecheng> add(@RequestBody BaomingkechengVo baomingkecheng) {
		//yoxuxiaxnci
        baomingkechengService.add(baomingkecheng);
        return Result.success(baomingkecheng);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("baomingbianhao","报名编号");        row.put("kechengbianhao","课程编号");        row.put("leixing","类型");        row.put("kechengmingcheng","课程名称");        row.put("kebaorenshu","可报人数");        row.put("baomingrenshu","报名人数");        row.put("jiaoshigonghao","教师工号");        row.put("jiaoshixingming","教师姓名");        row.put("jiaoshidianhua","教师电话");        row.put("yonghuming","用户名");        row.put("xueshengxingming","学生姓名");        row.put("xueshengdianhua","学生电话");        row.put("beizhu","备注");        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = baomingkechengService.daochuexcel();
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
    public Result<Baomingkecheng> deleteList(@RequestBody BaomingkechengVo baomingkecheng) {
        baomingkechengService.deleteList(baomingkecheng.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        baomingkechengService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody BaomingkechengVo baomingkecheng) {
        baomingkechengService.update(baomingkecheng);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Baomingkecheng> detail(@PathVariable Integer id) {
        Baomingkecheng baomingkecheng = baomingkechengService.findById(id);
        return Result.success(baomingkecheng);
    }

    @GetMapping
    public Result<List<Baomingkecheng>> all() {
        return Result.success(baomingkechengService.list());
    }

    @PostMapping("/page")
    public Result<BaomingkechengVo> page(@RequestBody BaomingkechengVo baomingkechengVo) {
        return Result.success(baomingkechengService.findPage(baomingkechengVo));
    }
	
	@PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        ExcelReader reader = ExcelUtil.getReader(file.getInputStream());
        List<Baomingkecheng> baomingkechengs = reader.readAll(Baomingkecheng.class);
		
        baomingkechengService.saveBatch(baomingkechengs);
        return Result.success();
    }
	
	//youupdt2login
}
