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
import com.example.entity.Kebiao;
import com.example.exception.CustomException;
import com.example.service.KebiaoService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.KebiaoVo;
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
@RequestMapping(value = "/kebiao")
public class KebiaoController {

    @Resource
    private KebiaoService kebiaoService;

    @PostMapping
    public Result<Kebiao> add(@RequestBody KebiaoVo kebiao) {
		//yoxuxiaxnci
        kebiaoService.add(kebiao);
        return Result.success(kebiao);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("kebiaobianhao","课表编号");        row.put("kechengbianhao","课程编号");        row.put("kechengmingcheng","课程名称");        row.put("jiaoshigonghao","教师工号");        row.put("jiaoshixingming","教师姓名");        row.put("jiaoshidianhua","教师电话");        row.put("jiaoshibianhao","教室编号");        row.put("jiaoshimingcheng","教室名称");        row.put("leixing","类型");        row.put("didian","地点");        row.put("shangkeshijian","上课时间");        row.put("beizhu","备注");        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = kebiaoService.daochuexcel();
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
    public Result<Kebiao> deleteList(@RequestBody KebiaoVo kebiao) {
        kebiaoService.deleteList(kebiao.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        kebiaoService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody KebiaoVo kebiao) {
        kebiaoService.update(kebiao);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Kebiao> detail(@PathVariable Integer id) {
        Kebiao kebiao = kebiaoService.findById(id);
        return Result.success(kebiao);
    }

    @GetMapping
    public Result<List<Kebiao>> all() {
        return Result.success(kebiaoService.list());
    }

    @PostMapping("/page")
    public Result<KebiaoVo> page(@RequestBody KebiaoVo kebiaoVo) {
        return Result.success(kebiaoService.findPage(kebiaoVo));
    }
	
	@PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        ExcelReader reader = ExcelUtil.getReader(file.getInputStream());
        List<Kebiao> kebiaos = reader.readAll(Kebiao.class);
		
        kebiaoService.saveBatch(kebiaos);
        return Result.success();
    }
	
	//youupdt2login
}
