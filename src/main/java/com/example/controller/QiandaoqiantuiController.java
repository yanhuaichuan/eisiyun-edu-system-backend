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
import com.example.entity.Qiandaoqiantui;
import com.example.exception.CustomException;
import com.example.service.QiandaoqiantuiService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.QiandaoqiantuiVo;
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
@RequestMapping(value = "/qiandaoqiantui")
public class QiandaoqiantuiController {

    @Resource
    private QiandaoqiantuiService qiandaoqiantuiService;

    @PostMapping
    public Result<Qiandaoqiantui> add(@RequestBody QiandaoqiantuiVo qiandaoqiantui) {
		//yoxuxiaxnci
        qiandaoqiantuiService.add(qiandaoqiantui);
        return Result.success(qiandaoqiantui);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("bianhao","编号");        row.put("kebiaobianhao","课表编号");        row.put("kechengbianhao","课程编号");        row.put("kechengmingcheng","课程名称");        row.put("jiaoshibianhao","教室编号");        row.put("jiaoshimingcheng","教室名称");        row.put("jiaoshigonghao","教师工号");        row.put("jiaoshixingming","教师姓名");        row.put("qiandaoshijian","签到时间");        row.put("qiantuishijian","签退时间");        row.put("yonghuming","用户名");        row.put("xueshengxingming","学生姓名");        row.put("beizhu","备注");        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = qiandaoqiantuiService.daochuexcel();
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
    public Result<Qiandaoqiantui> deleteList(@RequestBody QiandaoqiantuiVo qiandaoqiantui) {
        qiandaoqiantuiService.deleteList(qiandaoqiantui.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        qiandaoqiantuiService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody QiandaoqiantuiVo qiandaoqiantui) {
        qiandaoqiantuiService.update(qiandaoqiantui);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Qiandaoqiantui> detail(@PathVariable Integer id) {
        Qiandaoqiantui qiandaoqiantui = qiandaoqiantuiService.findById(id);
        return Result.success(qiandaoqiantui);
    }

    @GetMapping
    public Result<List<Qiandaoqiantui>> all() {
        return Result.success(qiandaoqiantuiService.list());
    }

    @PostMapping("/page")
    public Result<QiandaoqiantuiVo> page(@RequestBody QiandaoqiantuiVo qiandaoqiantuiVo) {
        return Result.success(qiandaoqiantuiService.findPage(qiandaoqiantuiVo));
    }
	
	@PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        ExcelReader reader = ExcelUtil.getReader(file.getInputStream());
        List<Qiandaoqiantui> qiandaoqiantuis = reader.readAll(Qiandaoqiantui.class);
		
        qiandaoqiantuiService.saveBatch(qiandaoqiantuis);
        return Result.success();
    }
	
	//youupdt2login
}
