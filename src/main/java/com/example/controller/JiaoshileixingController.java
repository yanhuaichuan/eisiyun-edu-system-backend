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
import com.example.entity.Jiaoshileixing;
import com.example.exception.CustomException;
import com.example.service.JiaoshileixingService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.JiaoshileixingVo;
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
@RequestMapping(value = "/jiaoshileixing")
public class JiaoshileixingController {

    @Resource
    private JiaoshileixingService jiaoshileixingService;

    @PostMapping
    public Result<Jiaoshileixing> add(@RequestBody JiaoshileixingVo jiaoshileixing) {
		//yoxuxiaxnci
        jiaoshileixingService.add(jiaoshileixing);
        return Result.success(jiaoshileixing);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("leixing","类型");        row.put("beizhu","备注");        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = jiaoshileixingService.daochuexcel();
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
    public Result<Jiaoshileixing> deleteList(@RequestBody JiaoshileixingVo jiaoshileixing) {
        jiaoshileixingService.deleteList(jiaoshileixing.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        jiaoshileixingService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody JiaoshileixingVo jiaoshileixing) {
        jiaoshileixingService.update(jiaoshileixing);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Jiaoshileixing> detail(@PathVariable Integer id) {
        Jiaoshileixing jiaoshileixing = jiaoshileixingService.findById(id);
        return Result.success(jiaoshileixing);
    }

    @GetMapping
    public Result<List<Jiaoshileixing>> all() {
        return Result.success(jiaoshileixingService.list());
    }

    @PostMapping("/page")
    public Result<JiaoshileixingVo> page(@RequestBody JiaoshileixingVo jiaoshileixingVo) {
        return Result.success(jiaoshileixingService.findPage(jiaoshileixingVo));
    }
	
	@PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        ExcelReader reader = ExcelUtil.getReader(file.getInputStream());
        List<Jiaoshileixing> jiaoshileixings = reader.readAll(Jiaoshileixing.class);
		
        jiaoshileixingService.saveBatch(jiaoshileixings);
        return Result.success();
    }
	
	//youupdt2login
}
