package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Jiaoshileixing;
import com.example.exception.CustomException;
import com.example.service.JiaoshileixingService;
import com.example.vo.JiaoshileixingVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("jiaoshileixingService")
public class JiaoshileixingServiceImpl extends ServiceImpl<JiaoshileixingDao, Jiaoshileixing> implements JiaoshileixingService {

    @Resource
    private JiaoshileixingDao jiaoshileixingDao;

    public Jiaoshileixing add(Jiaoshileixing jiaoshileixing) {
		
	   //youquchong1
        jiaoshileixing.setAddtime(new Date());
        jiaoshileixingDao.insert(jiaoshileixing);
        return jiaoshileixing;
    }
	
	
	
    public void delete(Long id) {
        jiaoshileixingDao.deleteById(id);
    }
	

    public void update(Jiaoshileixing jiaoshileixing) {
        //youquchong2
        jiaoshileixingDao.updateById(jiaoshileixing);
    }
	
	@Override
    public List<Map<String, Object>> daochuexcel() {
        return jiaoshileixingDao.daochuexcel();
    }

    @Override
    public Jiaoshileixing findById(Integer id) {
        return jiaoshileixingDao.selectById(id);
    }

    public JiaoshileixingVo findPage(JiaoshileixingVo jiaoshileixingVo) {
        LambdaQueryWrapper<Jiaoshileixing> wrapper = Wrappers.lambdaQuery();
		wrapper.like(ObjectUtils.isNotEmpty(jiaoshileixingVo.getLeixing()), Jiaoshileixing::getLeixing,jiaoshileixingVo.getLeixing());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshileixingVo.getBeizhu()), Jiaoshileixing::getBeizhu,jiaoshileixingVo.getBeizhu());        
		wrapper.orderByDesc(Jiaoshileixing::getId);
        Page<Jiaoshileixing> page = new Page<>(jiaoshileixingVo.getCurrent(),jiaoshileixingVo.getCurrentNum());
        jiaoshileixingDao.selectPage(page,wrapper);
        List<Jiaoshileixing> jiaoshileixings = page.getRecords();
        jiaoshileixingVo.setList(jiaoshileixings);
        jiaoshileixingVo.setPages(page.getPages());
        jiaoshileixingVo.setTotal(page.getTotal());
        jiaoshileixingVo.setCurrent(page.getCurrent());
        jiaoshileixingVo.setCurrentNum(page.getSize());
        return jiaoshileixingVo;
    }

    @Override
    public void deleteList(List<Jiaoshileixing> list) {
        List<Integer> ids =  list.stream().map(Jiaoshileixing::getId).collect(Collectors.toList());
        jiaoshileixingDao.deleteBatchIds(ids);
    }
	
	
	
	
	
	//youxxianxci
}
