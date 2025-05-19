package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Chengji;
import com.example.exception.CustomException;
import com.example.service.ChengjiService;
import com.example.vo.ChengjiVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("chengjiService")
public class ChengjiServiceImpl extends ServiceImpl<ChengjiDao, Chengji> implements ChengjiService {

    @Resource
    private ChengjiDao chengjiDao;

    public Chengji add(Chengji chengji) {
		
	   //youquchong1
        chengji.setAddtime(new Date());
        chengjiDao.insert(chengji);
        return chengji;
    }
	
	
	
    public void delete(Long id) {
        chengjiDao.deleteById(id);
    }
	

    public void update(Chengji chengji) {
        //youquchong2
        chengjiDao.updateById(chengji);
    }
	
	@Override
    public List<Map<String, Object>> daochuexcel() {
        return chengjiDao.daochuexcel();
    }

    @Override
    public Chengji findById(Integer id) {
        return chengjiDao.selectById(id);
    }

    public ChengjiVo findPage(ChengjiVo chengjiVo) {
        LambdaQueryWrapper<Chengji> wrapper = Wrappers.lambdaQuery();
		wrapper.like(ObjectUtils.isNotEmpty(chengjiVo.getYonghuming()), Chengji::getYonghuming,chengjiVo.getYonghuming());        wrapper.like(ObjectUtils.isNotEmpty(chengjiVo.getShijuanbianhao()), Chengji::getShijuanbianhao,chengjiVo.getShijuanbianhao());        wrapper.like(ObjectUtils.isNotEmpty(chengjiVo.getDanxuanti()), Chengji::getDanxuanti,chengjiVo.getDanxuanti());        wrapper.like(ObjectUtils.isNotEmpty(chengjiVo.getDuoxuanti()), Chengji::getDuoxuanti,chengjiVo.getDuoxuanti());        wrapper.like(ObjectUtils.isNotEmpty(chengjiVo.getTiankongti()), Chengji::getTiankongti,chengjiVo.getTiankongti());        wrapper.like(ObjectUtils.isNotEmpty(chengjiVo.getPanduanti()), Chengji::getPanduanti,chengjiVo.getPanduanti());        wrapper.like(ObjectUtils.isNotEmpty(chengjiVo.getZongchengji()), Chengji::getZongchengji,chengjiVo.getZongchengji());        wrapper.like(ObjectUtils.isNotEmpty(chengjiVo.getCeshishijian()), Chengji::getCeshishijian,chengjiVo.getCeshishijian());        
        Page<Chengji> page = new Page<>(chengjiVo.getCurrent(),chengjiVo.getCurrentNum());
        chengjiDao.selectPage(page,wrapper);
        List<Chengji> chengjis = page.getRecords();
        chengjiVo.setList(chengjis);
        chengjiVo.setPages(page.getPages());
        chengjiVo.setTotal(page.getTotal());
        chengjiVo.setCurrent(page.getCurrent());
        chengjiVo.setCurrentNum(page.getSize());
        return chengjiVo;
    }

    @Override
    public void deleteList(List<Chengji> list) {
        List<Integer> ids =  list.stream().map(Chengji::getId).collect(Collectors.toList());
        chengjiDao.deleteBatchIds(ids);
    }
	
	
	
	
	
	//youxxianxci
}
