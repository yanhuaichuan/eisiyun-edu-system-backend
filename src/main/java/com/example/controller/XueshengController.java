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
import com.example.entity.Xuesheng;
import com.example.exception.CustomException;
import com.example.service.XueshengService;
import com.example.utils.MapWrapperUtils;
import com.example.utils.jwt.JwtUtil;
import com.example.vo.XueshengVo;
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
@RequestMapping(value = "/xuesheng")
public class XueshengController {

    @Resource
    private XueshengService xueshengService;

    @PostMapping
    public Result<Xuesheng> add(@RequestBody XueshengVo xuesheng) {
		//yoxuxiaxnci
        xueshengService.add(xuesheng);
        return Result.success(xuesheng);
    }
	
	
    @GetMapping("/getExcel")
    public void getExcel(HttpServletResponse response) throws IOException {
        // 1. 生成excel
        Map<String, Object> row = new LinkedHashMap<>();
        row.put("yonghuming","用户名");        row.put("xueshengxingming","学生姓名");        row.put("xingbie","性别");        row.put("xueshengshenfenzheng","学生身份证");        row.put("xueshengdianhua","学生电话");        row.put("jiguan","籍贯");        row.put("beizhu","备注");        

        row.put("addtime","添加时间");
        List<Map<String, Object>> list = CollUtil.newArrayList(row);
        List<Map<String, Object>> daochuexcellist = xueshengService.daochuexcel();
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
	
	@GetMapping("/xuesheng_tj_xingbie")    public Result xuesheng_tj_xingbie() {        return Result.success(xueshengService.xuesheng_tj_xingbie());    }    

    @PostMapping("/deleteList")
    public Result<Xuesheng> deleteList(@RequestBody XueshengVo xuesheng) {
        xueshengService.deleteList(xuesheng.getList());
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id) {
        xueshengService.delete(id);
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody XueshengVo xuesheng) {
        xueshengService.update(xuesheng);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result<Xuesheng> detail(@PathVariable Integer id) {
        Xuesheng xuesheng = xueshengService.findById(id);
        return Result.success(xuesheng);
    }

    @GetMapping
    public Result<List<Xuesheng>> all() {
        return Result.success(xueshengService.list());
    }

    @PostMapping("/page")
    public Result<XueshengVo> page(@RequestBody XueshengVo xueshengVo) {
        return Result.success(xueshengService.findPage(xueshengVo));
    }
	
	@PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        ExcelReader reader = ExcelUtil.getReader(file.getInputStream());
        List<Xuesheng> xueshengs = reader.readAll(Xuesheng.class);
		for (Xuesheng xuesheng : xueshengs) { xuesheng.setMima("dc5c7986daef50c1e02ab09b442ee34f");}
        xueshengService.saveBatch(xueshengs);
        return Result.success();
    }
	
	    @PostMapping("/login")
    public Result login(@RequestBody Xuesheng xuesheng, HttpServletRequest request) {
        if (StrUtil.isBlank(xuesheng.getYonghuming()) || StrUtil.isBlank(xuesheng.getMima())) {
            throw new CustomException(ResultCode.PARAM_LOST_ERROR);
        }
        Xuesheng login = xueshengService.login(xuesheng);
//        if(!login.getStatus()){
//            return Result.error("1001","状态限制，无法登录系统");
//        }
        if(login != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("user", login);
            Map<String, Object> map = MapWrapperUtils.builder(MapWrapperUtils.KEY_USER_ID,xuesheng.getId());
            String token = JwtUtil.creatToken(map);
            hashMap.put("token", token);
            return Result.success(hashMap);
        }else {
            return Result.error();
        }
    }
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Xuesheng info, HttpServletRequest request) {
        Xuesheng xuesheng = xueshengService.findById(info.getId());
        String oldPassword = SecureUtil.md5(info.getMima());
        if (!oldPassword.equals(xuesheng.getMima())) {
            return Result.error(ResultCode.PARAM_PASSWORD_ERROR.code, ResultCode.PARAM_PASSWORD_ERROR.msg);
        }
        info.setMima(SecureUtil.md5(info.getNewPassword()));
        Xuesheng xuesheng1 = new Xuesheng();
        BeanUtils.copyProperties(info, xuesheng1);
        xueshengService.update(xuesheng1);
        return Result.success();
    }
	@PostMapping("/register")
    public Result<Xuesheng> register(@RequestBody XueshengVo xuesheng) {
        xueshengService.add(xuesheng);
        return Result.success(xuesheng);
    }
}
