package com.example.service.impl;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dao.ZhangjieMapper;
import com.example.entity.Zhangjie;
import com.example.service.ZhangjieService;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @author norris
 */
@Service
public class ZhangjieServiceImpl extends ServiceImpl<ZhangjieMapper, Zhangjie> implements ZhangjieService {
    @Override
    public IPage<Zhangjie> getZhangjieList(Map<String, Object> params) {
        Integer page = (Integer) params.get("page");
        Integer limit = (Integer) params.get("limit");
        String keyword = (String) params.get("keyword");
        String kechengbianhao = (String) params.get("kechengbianhao");

        Page<Zhangjie> pageParam = new Page<>(page, limit);
        QueryWrapper<Zhangjie> queryWrapper = new QueryWrapper<>();
        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like("name", keyword);
        }
        if (StrUtil.isNotBlank(kechengbianhao)) {
            queryWrapper.like("kechengbianhao", kechengbianhao);
        }
        return this.page(pageParam, queryWrapper);
    }
}