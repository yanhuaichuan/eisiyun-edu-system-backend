package com.example.controller;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.example.common.Result;
import com.example.entity.FileInfo;
import com.example.entity.Kecheng;
import com.example.entity.Zhangjie;
import com.example.service.FileInfoService;
import com.example.service.KechengService;
import com.example.service.ZhangjieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.example.controller.FileController.BASE_PATH;

/**
 * @author norris
 */
@RestController
@RequestMapping("/zhangjie")
public class ZhangjieController {

    @Autowired
    private ZhangjieService zhangjieService;

    @Resource
    private KechengService kechengService;

    @Resource
    private FileInfoService fileInfoService;

    @PostMapping("/list")
    public Map<String, Object> getZhangjieList(@RequestBody Map<String, Object> params) {
        IPage<Zhangjie> page = zhangjieService.getZhangjieList(params);
        Map<String, Object> result = new HashMap<>();
        result.put("code", "0");
        result.put("data", new HashMap<String, Object>() {{
            put("list", page.getRecords());
            put("total", page.getTotal());
        }});
        return result;
    }


    @PostMapping("/allList")
    public Result allList(@RequestBody Map<String, Object> map) {
        Object kechengbianhao = null;
        String yonghuming = null;
        if (null != map) {
            kechengbianhao = map.get("kechengbianhao");
            yonghuming = map.get("yonghuming").toString();
        }

        if ("admin".equals(yonghuming)) {
            yonghuming = null;
        }
        List<Kecheng> kechengList = kechengService.lambdaQuery().eq(StrUtil.isNotBlank(yonghuming), Kecheng::getJiaoshigonghao, yonghuming).list();
        List<String> kechengListStr = new ArrayList<>();
        if (CollUtil.isNotEmpty(kechengList)) {
            kechengListStr = kechengList.stream().map(Kecheng::getKechengbianhao).collect(Collectors.toList());
        }
        List<Zhangjie> list = zhangjieService.lambdaQuery()
                .eq(null != kechengbianhao, Zhangjie::getKechengbianhao, kechengbianhao)
                .in(Zhangjie::getKechengbianhao, kechengListStr)
                .list();
        return Result.success(list);
    }

    @PostMapping("/detail/{id}")
    public Zhangjie detail(@PathVariable String id) {
        return zhangjieService.getById(id);
    }


    @PostMapping("/add")
    public Map<String, Object> addZhangjie(@RequestBody Zhangjie zhangjie) {
        Map<String, Object> result = new HashMap<>();

        // 查重
        LambdaQueryWrapper<Zhangjie> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Zhangjie::getName, zhangjie.getName());
        int count = zhangjieService.count(wrapper);
        if (count > 0) {
            result.put("code", "1");
            result.put("msg", "章节新增失败！章节名称不允许重复");
            return result;
        }


        if (zhangjieService.save(zhangjie)) {
            result.put("code", "0");
            result.put("msg", "章节新增成功！");
        } else {
            result.put("code", "1");
            result.put("msg", "章节新增失败！");
        }
        return result;
    }

    @PostMapping("/edit")
    public Map<String, Object> editZhangjie(@RequestBody Zhangjie zhangjie) {
        Map<String, Object> result = new HashMap<>();
        // 查重

        if (zhangjieService.updateById(zhangjie)) {
            result.put("code", "0");
            result.put("msg", "章节编辑成功！");
        } else {
            result.put("code", "1");
            result.put("msg", "章节编辑失败！");
        }
        return result;
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteZhangjie(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        if (zhangjieService.removeById(id)) {
            result.put("code", "0");
            result.put("msg", "章节删除成功！");
        } else {
            result.put("code", "1");
            result.put("msg", "章节删除失败！");
        }
        return result;
    }

    /**
     * 判断是否报名过课程
     * @return
     */
    @PostMapping("/upload")
    public Result upload(MultipartFile file, HttpServletRequest request) throws IOException {
        String originName = file.getOriginalFilename();
        if (originName == null) {
            return Result.error("1001", "文件名不能为空");
        }
        // 文件名加个时间戳
        String fileName = FileUtil.mainName(originName) + System.currentTimeMillis() + "." + FileUtil.extName(originName);

        // 2. 文件上传后端
        FileUtil.writeBytes(file.getBytes(), BASE_PATH + fileName);


        // 3. 文件名称入库，获取文件id
        FileInfo info = new FileInfo();
//        // 1
        info.setOriginName(originName);
//        // 1
        info.setFileName(fileName);


        FileInfo addInfo = fileInfoService.add(info);
        if (addInfo != null) {
            return Result.success(addInfo);
        } else {
            return Result.error("4001", "上传失败");
        }
    }


}