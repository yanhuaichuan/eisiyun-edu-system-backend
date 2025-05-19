package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Qiandaoqiantui;
import com.example.exception.CustomException;
import com.example.service.QiandaoqiantuiService;
import com.example.vo.QiandaoqiantuiVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("qiandaoqiantuiService")
public class QiandaoqiantuiServiceImpl extends ServiceImpl<QiandaoqiantuiDao, Qiandaoqiantui> implements QiandaoqiantuiService {

    @Resource
    private QiandaoqiantuiDao qiandaoqiantuiDao;

    public Qiandaoqiantui add(Qiandaoqiantui qiandaoqiantui) {
		
	   //youquchong1
        qiandaoqiantui.setAddtime(new Date());
        qiandaoqiantuiDao.insert(qiandaoqiantui);
        return qiandaoqiantui;
    }
	
	
	
    public void delete(Long id) {
        qiandaoqiantuiDao.deleteById(id);
    }
	

    public void update(Qiandaoqiantui qiandaoqiantui) {
        //youquchong2
        qiandaoqiantuiDao.updateById(qiandaoqiantui);
    }
	
	@Override
    public List<Map<String, Object>> daochuexcel() {
        return qiandaoqiantuiDao.daochuexcel();
    }

    @Override
    public Qiandaoqiantui findById(Integer id) {
        return qiandaoqiantuiDao.selectById(id);
    }

    public QiandaoqiantuiVo findPage(QiandaoqiantuiVo qiandaoqiantuiVo) {
        LambdaQueryWrapper<Qiandaoqiantui> wrapper = Wrappers.lambdaQuery();
		wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getBianhao()), Qiandaoqiantui::getBianhao,qiandaoqiantuiVo.getBianhao());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getKebiaobianhao()), Qiandaoqiantui::getKebiaobianhao,qiandaoqiantuiVo.getKebiaobianhao());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getKechengbianhao()), Qiandaoqiantui::getKechengbianhao,qiandaoqiantuiVo.getKechengbianhao());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getKechengmingcheng()), Qiandaoqiantui::getKechengmingcheng,qiandaoqiantuiVo.getKechengmingcheng());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getJiaoshibianhao()), Qiandaoqiantui::getJiaoshibianhao,qiandaoqiantuiVo.getJiaoshibianhao());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getJiaoshimingcheng()), Qiandaoqiantui::getJiaoshimingcheng,qiandaoqiantuiVo.getJiaoshimingcheng());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getJiaoshigonghao()), Qiandaoqiantui::getJiaoshigonghao,qiandaoqiantuiVo.getJiaoshigonghao());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getJiaoshixingming()), Qiandaoqiantui::getJiaoshixingming,qiandaoqiantuiVo.getJiaoshixingming());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getQiandaoshijian()), Qiandaoqiantui::getQiandaoshijian,qiandaoqiantuiVo.getQiandaoshijian());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getQiantuishijian()), Qiandaoqiantui::getQiantuishijian,qiandaoqiantuiVo.getQiantuishijian());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getYonghuming()), Qiandaoqiantui::getYonghuming,qiandaoqiantuiVo.getYonghuming());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getXueshengxingming()), Qiandaoqiantui::getXueshengxingming,qiandaoqiantuiVo.getXueshengxingming());        wrapper.like(ObjectUtils.isNotEmpty(qiandaoqiantuiVo.getBeizhu()), Qiandaoqiantui::getBeizhu,qiandaoqiantuiVo.getBeizhu());        
		wrapper.orderByDesc(Qiandaoqiantui::getId);
        Page<Qiandaoqiantui> page = new Page<>(qiandaoqiantuiVo.getCurrent(),qiandaoqiantuiVo.getCurrentNum());
        qiandaoqiantuiDao.selectPage(page,wrapper);
        List<Qiandaoqiantui> qiandaoqiantuis = page.getRecords();
        qiandaoqiantuiVo.setList(qiandaoqiantuis);
        qiandaoqiantuiVo.setPages(page.getPages());
        qiandaoqiantuiVo.setTotal(page.getTotal());
        qiandaoqiantuiVo.setCurrent(page.getCurrent());
        qiandaoqiantuiVo.setCurrentNum(page.getSize());
        return qiandaoqiantuiVo;
    }

    @Override
    public void deleteList(List<Qiandaoqiantui> list) {
        List<Integer> ids =  list.stream().map(Qiandaoqiantui::getId).collect(Collectors.toList());
        qiandaoqiantuiDao.deleteBatchIds(ids);
    }
	
	
	
	
	
	//youxxianxci
}
