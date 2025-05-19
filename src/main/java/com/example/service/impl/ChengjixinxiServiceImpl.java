package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Chengjixinxi;
import com.example.exception.CustomException;
import com.example.service.ChengjixinxiService;
import com.example.vo.ChengjixinxiVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("chengjixinxiService")
public class ChengjixinxiServiceImpl extends ServiceImpl<ChengjixinxiDao, Chengjixinxi> implements ChengjixinxiService {

    @Resource
    private ChengjixinxiDao chengjixinxiDao;

    public Chengjixinxi add(Chengjixinxi chengjixinxi) {
		
	   //youquchong1
        chengjixinxi.setAddtime(new Date());
        chengjixinxiDao.insert(chengjixinxi);
        return chengjixinxi;
    }
	
	
	
    public void delete(Long id) {
        chengjixinxiDao.deleteById(id);
    }
	

    public void update(Chengjixinxi chengjixinxi) {
        //youquchong2
        chengjixinxiDao.updateById(chengjixinxi);
    }
	
	@Override
    public List<Map<String, Object>> daochuexcel() {
        return chengjixinxiDao.daochuexcel();
    }

    @Override
    public Chengjixinxi findById(Integer id) {
        return chengjixinxiDao.selectById(id);
    }

    public ChengjixinxiVo findPage(ChengjixinxiVo chengjixinxiVo) {
        LambdaQueryWrapper<Chengjixinxi> wrapper = Wrappers.lambdaQuery();
		wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getChengjibianhao()), Chengjixinxi::getChengjibianhao,chengjixinxiVo.getChengjibianhao());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getKechengbianhao()), Chengjixinxi::getKechengbianhao,chengjixinxiVo.getKechengbianhao());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getKechengmingcheng()), Chengjixinxi::getKechengmingcheng,chengjixinxiVo.getKechengmingcheng());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getYonghuming()), Chengjixinxi::getYonghuming,chengjixinxiVo.getYonghuming());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getXueshengxingming()), Chengjixinxi::getXueshengxingming,chengjixinxiVo.getXueshengxingming());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getZuoyeqingkuang()), Chengjixinxi::getZuoyeqingkuang,chengjixinxiVo.getZuoyeqingkuang());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getChengji()), Chengjixinxi::getChengji,chengjixinxiVo.getChengji());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getXuefen()), Chengjixinxi::getXuefen,chengjixinxiVo.getXuefen());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getJiaoshigonghao()), Chengjixinxi::getJiaoshigonghao,chengjixinxiVo.getJiaoshigonghao());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getJiaoshixingming()), Chengjixinxi::getJiaoshixingming,chengjixinxiVo.getJiaoshixingming());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getJiaoshidianhua()), Chengjixinxi::getJiaoshidianhua,chengjixinxiVo.getJiaoshidianhua());        wrapper.like(ObjectUtils.isNotEmpty(chengjixinxiVo.getBeizhu()), Chengjixinxi::getBeizhu,chengjixinxiVo.getBeizhu());        
		wrapper.orderByDesc(Chengjixinxi::getId);
        Page<Chengjixinxi> page = new Page<>(chengjixinxiVo.getCurrent(),chengjixinxiVo.getCurrentNum());
        chengjixinxiDao.selectPage(page,wrapper);
        List<Chengjixinxi> chengjixinxis = page.getRecords();
        chengjixinxiVo.setList(chengjixinxis);
        chengjixinxiVo.setPages(page.getPages());
        chengjixinxiVo.setTotal(page.getTotal());
        chengjixinxiVo.setCurrent(page.getCurrent());
        chengjixinxiVo.setCurrentNum(page.getSize());
        return chengjixinxiVo;
    }

    @Override
    public void deleteList(List<Chengjixinxi> list) {
        List<Integer> ids =  list.stream().map(Chengjixinxi::getId).collect(Collectors.toList());
        chengjixinxiDao.deleteBatchIds(ids);
    }
	
	
	
	
	
	//youxxianxci
}
