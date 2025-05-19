package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Yuyuejiaoshi;
import com.example.exception.CustomException;
import com.example.service.YuyuejiaoshiService;
import com.example.vo.YuyuejiaoshiVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("yuyuejiaoshiService")
public class YuyuejiaoshiServiceImpl extends ServiceImpl<YuyuejiaoshiDao, Yuyuejiaoshi> implements YuyuejiaoshiService {

    @Resource
    private YuyuejiaoshiDao yuyuejiaoshiDao;

    public Yuyuejiaoshi add(Yuyuejiaoshi yuyuejiaoshi) {
		
	   //youquchong1
        yuyuejiaoshi.setAddtime(new Date());
        yuyuejiaoshiDao.insert(yuyuejiaoshi);
        return yuyuejiaoshi;
    }
	
	
	
    public void delete(Long id) {
        yuyuejiaoshiDao.deleteById(id);
    }
	

    public void update(Yuyuejiaoshi yuyuejiaoshi) {
        //youquchong2
        yuyuejiaoshiDao.updateById(yuyuejiaoshi);
    }
	
	@Override
    public List<Map<String, Object>> daochuexcel() {
        return yuyuejiaoshiDao.daochuexcel();
    }

    @Override
    public Yuyuejiaoshi findById(Integer id) {
        return yuyuejiaoshiDao.selectById(id);
    }

    public YuyuejiaoshiVo findPage(YuyuejiaoshiVo yuyuejiaoshiVo) {
        LambdaQueryWrapper<Yuyuejiaoshi> wrapper = Wrappers.lambdaQuery();
		wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getYuyuebianhao()), Yuyuejiaoshi::getYuyuebianhao,yuyuejiaoshiVo.getYuyuebianhao());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getKechengbianhao()), Yuyuejiaoshi::getKechengbianhao,yuyuejiaoshiVo.getKechengbianhao());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getKechengmingcheng()), Yuyuejiaoshi::getKechengmingcheng,yuyuejiaoshiVo.getKechengmingcheng());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getJiaoshigonghao()), Yuyuejiaoshi::getJiaoshigonghao,yuyuejiaoshiVo.getJiaoshigonghao());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getJiaoshixingming()), Yuyuejiaoshi::getJiaoshixingming,yuyuejiaoshiVo.getJiaoshixingming());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getJiaoshidianhua()), Yuyuejiaoshi::getJiaoshidianhua,yuyuejiaoshiVo.getJiaoshidianhua());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getJiaoshibianhao()), Yuyuejiaoshi::getJiaoshibianhao,yuyuejiaoshiVo.getJiaoshibianhao());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getLeixing()), Yuyuejiaoshi::getLeixing,yuyuejiaoshiVo.getLeixing());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getJiaoshimingcheng()), Yuyuejiaoshi::getJiaoshimingcheng,yuyuejiaoshiVo.getJiaoshimingcheng());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getDidian()), Yuyuejiaoshi::getDidian,yuyuejiaoshiVo.getDidian());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getShangkeshijian()), Yuyuejiaoshi::getShangkeshijian,yuyuejiaoshiVo.getShangkeshijian());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getBeizhu()), Yuyuejiaoshi::getBeizhu,yuyuejiaoshiVo.getBeizhu());        wrapper.like(ObjectUtils.isNotEmpty(yuyuejiaoshiVo.getIssh()), Yuyuejiaoshi::getIssh,yuyuejiaoshiVo.getIssh());        
		wrapper.orderByDesc(Yuyuejiaoshi::getId);
        Page<Yuyuejiaoshi> page = new Page<>(yuyuejiaoshiVo.getCurrent(),yuyuejiaoshiVo.getCurrentNum());
        yuyuejiaoshiDao.selectPage(page,wrapper);
        List<Yuyuejiaoshi> yuyuejiaoshis = page.getRecords();
        yuyuejiaoshiVo.setList(yuyuejiaoshis);
        yuyuejiaoshiVo.setPages(page.getPages());
        yuyuejiaoshiVo.setTotal(page.getTotal());
        yuyuejiaoshiVo.setCurrent(page.getCurrent());
        yuyuejiaoshiVo.setCurrentNum(page.getSize());
        return yuyuejiaoshiVo;
    }

    @Override
    public void deleteList(List<Yuyuejiaoshi> list) {
        List<Integer> ids =  list.stream().map(Yuyuejiaoshi::getId).collect(Collectors.toList());
        yuyuejiaoshiDao.deleteBatchIds(ids);
    }
	
	
	
	
	
	//youxxianxci
}
