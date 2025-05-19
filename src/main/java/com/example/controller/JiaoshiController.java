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
import com.example.entity.Jiaoshi;
import com.example.exception.CustomException;
import com.example.service.JiaoshiService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.JiaoshiVo;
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
@RequestMapping(value = "/jiaoshi")
public class JiaoshiController {

    @Resource
    private JiaoshiService jiaoshiService;

    @PostMapping
    public Result<Jiaoshi> add(@RequestBody JiaoshiVo jiaoshi) {
		//yoxuxiaxnci
        jiaoshiService.add(jiaoshi);
        return Result.success(jiaoshi);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("jiaoshigonghao","教师工号");        row.put("jiaoshixingming","教师姓名");        row.put("xingbie","性别");        row.put("jiaoshishenfenzheng","教师身份证");        row.put("jiaoshidianhua","教师电话");        row.put("jiguan","籍贯");        row.put("beizhu","备注");        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = jiaoshiService.daochuexcel();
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
    public Result<Jiaoshi> deleteList(@RequestBody JiaoshiVo jiaoshi) {
        jiaoshiService.deleteList(jiaoshi.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        jiaoshiService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody JiaoshiVo jiaoshi) {
        jiaoshiService.update(jiaoshi);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Jiaoshi> detail(@PathVariable Integer id) {
        Jiaoshi jiaoshi = jiaoshiService.findById(id);
        return Result.success(jiaoshi);
    }

    @GetMapping
    public Result<List<Jiaoshi>> all() {
        return Result.success(jiaoshiService.list());
    }

    @PostMapping("/page")
    public Result<JiaoshiVo> page(@RequestBody JiaoshiVo jiaoshiVo) {
        return Result.success(jiaoshiService.findPage(jiaoshiVo));
    }
	
	@PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        ExcelReader reader = ExcelUtil.getReader(file.getInputStream());
        List<Jiaoshi> jiaoshis = reader.readAll(Jiaoshi.class);
		for (Jiaoshi jiaoshi : jiaoshis) { jiaoshi.setMima("dc5c7986daef50c1e02ab09b442ee34f");}
        jiaoshiService.saveBatch(jiaoshis);
        return Result.success();
    }
	
	    @PostMapping("/login")
    public Result login(@RequestBody Jiaoshi jiaoshi, HttpServletRequest request) {
        if (StrUtil.isBlank(jiaoshi.getJiaoshigonghao()) || StrUtil.isBlank(jiaoshi.getMima())) {
            throw new CustomException(ResultCode.PARAM_LOST_ERROR);
        }
        Jiaoshi login = jiaoshiService.login(jiaoshi);
//        if(!login.getStatus()){
//            return Result.error("1001","状态限制，无法登录系统");
//        }
        if(login != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("user", login);
            Map<String, Object> map = MapWrapperUtils.builder(MapWrapperUtils.KEY_USER_ID,jiaoshi.getId());
            String token = JwtUtil.creatToken(map);
            hashMap.put("token", token);
            return Result.success(hashMap);
        }else {
            return Result.error();
        }
    }
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Jiaoshi info, HttpServletRequest request) {
        Jiaoshi jiaoshi = jiaoshiService.findById(info.getId());
        String oldPassword = SecureUtil.md5(info.getMima());
        if (!oldPassword.equals(jiaoshi.getMima())) {
            return Result.error(ResultCode.PARAM_PASSWORD_ERROR.code, ResultCode.PARAM_PASSWORD_ERROR.msg);
        }
        info.setMima(SecureUtil.md5(info.getNewPassword()));
        Jiaoshi jiaoshi1 = new Jiaoshi();
        BeanUtils.copyProperties(info, jiaoshi1);
        jiaoshiService.update(jiaoshi1);
        return Result.success();
    }
	@PostMapping("/register")
    public Result<Jiaoshi> register(@RequestBody JiaoshiVo jiaoshi) {
        jiaoshiService.add(jiaoshi);
        return Result.success(jiaoshi);
    }
}
