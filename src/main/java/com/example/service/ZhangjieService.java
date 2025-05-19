package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Zhangjie;

import java.util.Map;

public interface ZhangjieService extends IService<Zhangjie> {
    IPage<Zhangjie> getZhangjieList(Map<String, Object> params);
}