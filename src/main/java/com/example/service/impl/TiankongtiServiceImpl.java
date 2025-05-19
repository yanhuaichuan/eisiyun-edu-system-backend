package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Tiankongti;
import com.example.exception.CustomException;
import com.example.service.TiankongtiService;
import com.example.vo.TiankongtiVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("tiankongtiService")
public class TiankongtiServiceImpl extends ServiceImpl<TiankongtiDao, Tiankongti> implements TiankongtiService {

    @Resource
    private TiankongtiDao tiankongtiDao;

    public Tiankongti add(Tiankongti tiankongti) {
		
	    LambdaQueryWrapper<Tiankongti> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Tiankongti::getShitibianhao,tiankongti.getShitibianhao());
        Tiankongti findTiankongti = tiankongtiDao.selectOne(wrapper);
        if (findTiankongti != null) {
            throw new CustomException("1001", "" + tiankongti.getShitibianhao() + "\"已存在");
        }
        tiankongti.setAddtime(new Date());
        tiankongtiDao.insert(tiankongti);
        return tiankongti;
    }
	
	
	
    public void delete(Long id) {
        tiankongtiDao.deleteById(id);
    }
	

    public void update(Tiankongti tiankongti) {
         LambdaQueryWrapper<Tiankongti> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Tiankongti::getShitibianhao,tiankongti.getShitibianhao());
        Tiankongti findTiankongti = tiankongtiDao.selectOne(wrapper);
		if (findTiankongti != null && tiankongti.getId() != findTiankongti.getId()) {
            throw new CustomException("1001", "" + tiankongti.getShitibianhao() + "\"已存在");
        }
        tiankongtiDao.updateById(tiankongti);
    }
	
	@Override
    public List<Map<String, Object>> daochuexcel() {
        return tiankongtiDao.daochuexcel();
    }

    @Override
    public Tiankongti findById(Integer id) {
        return tiankongtiDao.selectById(id);
    }

    public TiankongtiVo findPage(TiankongtiVo tiankongtiVo) {
        LambdaQueryWrapper<Tiankongti> wrapper = Wrappers.lambdaQuery();
		wrapper.like(ObjectUtils.isNotEmpty(tiankongtiVo.getShitibianhao()), Tiankongti::getShitibianhao,tiankongtiVo.getShitibianhao());
        wrapper.like(ObjectUtils.isNotEmpty(tiankongtiVo.getKecheng()), Tiankongti::getKecheng,tiankongtiVo.getKecheng());
        wrapper.like(ObjectUtils.isNotEmpty(tiankongtiVo.getTimu()), Tiankongti::getTimu,tiankongtiVo.getTimu());
        wrapper.like(ObjectUtils.isNotEmpty(tiankongtiVo.getDaan()), Tiankongti::getDaan,tiankongtiVo.getDaan());
        wrapper.like(ObjectUtils.isNotEmpty(tiankongtiVo.getJiexi()), Tiankongti::getJiexi,tiankongtiVo.getJiexi());
        
        Page<Tiankongti> page = new Page<>(tiankongtiVo.getCurrent(),tiankongtiVo.getCurrentNum());
        tiankongtiDao.selectPage(page,wrapper);
        List<Tiankongti> tiankongtis = page.getRecords();
        tiankongtiVo.setList(tiankongtis);
        tiankongtiVo.setPages(page.getPages());
        tiankongtiVo.setTotal(page.getTotal());
        tiankongtiVo.setCurrent(page.getCurrent());
        tiankongtiVo.setCurrentNum(page.getSize());
        return tiankongtiVo;
    }

    @Override
    public void deleteList(List<Tiankongti> list) {
        List<Integer> ids =  list.stream().map(Tiankongti::getId).collect(Collectors.toList());
        tiankongtiDao.deleteBatchIds(ids);
    }

    @Override
    public List<Tiankongti> findByKecheng(String kecheng) {
        return tiankongtiDao.selectByKecheng(kecheng);
    }

    @Override
    public List<Tiankongti> findByIds(Integer[] ids) {
        return tiankongtiDao.selectByIds(ids);
    }
}
