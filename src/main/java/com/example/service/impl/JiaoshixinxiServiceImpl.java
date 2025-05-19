package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Jiaoshixinxi;
import com.example.exception.CustomException;
import com.example.service.JiaoshixinxiService;
import com.example.vo.JiaoshixinxiVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("jiaoshixinxiService")
public class JiaoshixinxiServiceImpl extends ServiceImpl<JiaoshixinxiDao, Jiaoshixinxi> implements JiaoshixinxiService {

    @Resource
    private JiaoshixinxiDao jiaoshixinxiDao;

    public Jiaoshixinxi add(Jiaoshixinxi jiaoshixinxi) {
		
	   //youquchong1
        jiaoshixinxi.setAddtime(new Date());
        jiaoshixinxiDao.insert(jiaoshixinxi);
        return jiaoshixinxi;
    }
	
	
	
    public void delete(Long id) {
        jiaoshixinxiDao.deleteById(id);
    }
	

    public void update(Jiaoshixinxi jiaoshixinxi) {
        //youquchong2
        jiaoshixinxiDao.updateById(jiaoshixinxi);
    }
	
	@Override
    public List<Map<String, Object>> daochuexcel() {
        return jiaoshixinxiDao.daochuexcel();
    }

    @Override
    public Jiaoshixinxi findById(Integer id) {
        return jiaoshixinxiDao.selectById(id);
    }

    public JiaoshixinxiVo findPage(JiaoshixinxiVo jiaoshixinxiVo) {
        LambdaQueryWrapper<Jiaoshixinxi> wrapper = Wrappers.lambdaQuery();
		wrapper.like(ObjectUtils.isNotEmpty(jiaoshixinxiVo.getJiaoshibianhao()), Jiaoshixinxi::getJiaoshibianhao,jiaoshixinxiVo.getJiaoshibianhao());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshixinxiVo.getJiaoshimingcheng()), Jiaoshixinxi::getJiaoshimingcheng,jiaoshixinxiVo.getJiaoshimingcheng());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshixinxiVo.getLeixing()), Jiaoshixinxi::getLeixing,jiaoshixinxiVo.getLeixing());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshixinxiVo.getDidian()), Jiaoshixinxi::getDidian,jiaoshixinxiVo.getDidian());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshixinxiVo.getBeizhu()), Jiaoshixinxi::getBeizhu,jiaoshixinxiVo.getBeizhu());        
		wrapper.orderByDesc(Jiaoshixinxi::getId);
        Page<Jiaoshixinxi> page = new Page<>(jiaoshixinxiVo.getCurrent(),jiaoshixinxiVo.getCurrentNum());
        jiaoshixinxiDao.selectPage(page,wrapper);
        List<Jiaoshixinxi> jiaoshixinxis = page.getRecords();
        jiaoshixinxiVo.setList(jiaoshixinxis);
        jiaoshixinxiVo.setPages(page.getPages());
        jiaoshixinxiVo.setTotal(page.getTotal());
        jiaoshixinxiVo.setCurrent(page.getCurrent());
        jiaoshixinxiVo.setCurrentNum(page.getSize());
        return jiaoshixinxiVo;
    }

    @Override
    public void deleteList(List<Jiaoshixinxi> list) {
        List<Integer> ids =  list.stream().map(Jiaoshixinxi::getId).collect(Collectors.toList());
        jiaoshixinxiDao.deleteBatchIds(ids);
    }
	
	
	
	
	
	//youxxianxci
}
