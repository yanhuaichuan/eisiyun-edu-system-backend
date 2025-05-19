package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Kechengleixing;
import com.example.exception.CustomException;
import com.example.service.KechengleixingService;
import com.example.vo.KechengleixingVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("kechengleixingService")
public class KechengleixingServiceImpl extends ServiceImpl<KechengleixingDao, Kechengleixing> implements KechengleixingService {

    @Resource
    private KechengleixingDao kechengleixingDao;

    public Kechengleixing add(Kechengleixing kechengleixing) {
		
	   //youquchong1
        kechengleixing.setAddtime(new Date());
        kechengleixingDao.insert(kechengleixing);
        return kechengleixing;
    }
	
	
	
    public void delete(Long id) {
        kechengleixingDao.deleteById(id);
    }
	

    public void update(Kechengleixing kechengleixing) {
        //youquchong2
        kechengleixingDao.updateById(kechengleixing);
    }
	
	@Override
    public List<Map<String, Object>> daochuexcel() {
        return kechengleixingDao.daochuexcel();
    }

    @Override
    public Kechengleixing findById(Integer id) {
        return kechengleixingDao.selectById(id);
    }

    public KechengleixingVo findPage(KechengleixingVo kechengleixingVo) {
        LambdaQueryWrapper<Kechengleixing> wrapper = Wrappers.lambdaQuery();
		wrapper.like(ObjectUtils.isNotEmpty(kechengleixingVo.getLeixing()), Kechengleixing::getLeixing,kechengleixingVo.getLeixing());        wrapper.like(ObjectUtils.isNotEmpty(kechengleixingVo.getBeizhu()), Kechengleixing::getBeizhu,kechengleixingVo.getBeizhu());        
		wrapper.orderByDesc(Kechengleixing::getId);
        Page<Kechengleixing> page = new Page<>(kechengleixingVo.getCurrent(),kechengleixingVo.getCurrentNum());
        kechengleixingDao.selectPage(page,wrapper);
        List<Kechengleixing> kechengleixings = page.getRecords();
        kechengleixingVo.setList(kechengleixings);
        kechengleixingVo.setPages(page.getPages());
        kechengleixingVo.setTotal(page.getTotal());
        kechengleixingVo.setCurrent(page.getCurrent());
        kechengleixingVo.setCurrentNum(page.getSize());
        return kechengleixingVo;
    }

    @Override
    public void deleteList(List<Kechengleixing> list) {
        List<Integer> ids =  list.stream().map(Kechengleixing::getId).collect(Collectors.toList());
        kechengleixingDao.deleteBatchIds(ids);
    }
	
	
	
	
	
	//youxxianxci
}
