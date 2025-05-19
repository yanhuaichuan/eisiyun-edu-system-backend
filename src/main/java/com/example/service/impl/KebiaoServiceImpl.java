package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Kebiao;
import com.example.exception.CustomException;
import com.example.service.KebiaoService;
import com.example.vo.KebiaoVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("kebiaoService")
public class KebiaoServiceImpl extends ServiceImpl<KebiaoDao, Kebiao> implements KebiaoService {

    @Resource
    private KebiaoDao kebiaoDao;

    public Kebiao add(Kebiao kebiao) {
		
	   //youquchong1
        kebiao.setAddtime(new Date());
        kebiaoDao.insert(kebiao);
        return kebiao;
    }
	
	
	
    public void delete(Long id) {
        kebiaoDao.deleteById(id);
    }
	

    public void update(Kebiao kebiao) {
        //youquchong2
        kebiaoDao.updateById(kebiao);
    }
	
	@Override
    public List<Map<String, Object>> daochuexcel() {
        return kebiaoDao.daochuexcel();
    }

    @Override
    public Kebiao findById(Integer id) {
        return kebiaoDao.selectById(id);
    }

    public KebiaoVo findPage(KebiaoVo kebiaoVo) {
        LambdaQueryWrapper<Kebiao> wrapper = Wrappers.lambdaQuery();
		wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getKebiaobianhao()), Kebiao::getKebiaobianhao,kebiaoVo.getKebiaobianhao());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getKechengbianhao()), Kebiao::getKechengbianhao,kebiaoVo.getKechengbianhao());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getKechengmingcheng()), Kebiao::getKechengmingcheng,kebiaoVo.getKechengmingcheng());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getJiaoshigonghao()), Kebiao::getJiaoshigonghao,kebiaoVo.getJiaoshigonghao());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getJiaoshixingming()), Kebiao::getJiaoshixingming,kebiaoVo.getJiaoshixingming());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getJiaoshidianhua()), Kebiao::getJiaoshidianhua,kebiaoVo.getJiaoshidianhua());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getJiaoshibianhao()), Kebiao::getJiaoshibianhao,kebiaoVo.getJiaoshibianhao());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getJiaoshimingcheng()), Kebiao::getJiaoshimingcheng,kebiaoVo.getJiaoshimingcheng());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getLeixing()), Kebiao::getLeixing,kebiaoVo.getLeixing());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getDidian()), Kebiao::getDidian,kebiaoVo.getDidian());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getShangkeshijian()), Kebiao::getShangkeshijian,kebiaoVo.getShangkeshijian());        wrapper.like(ObjectUtils.isNotEmpty(kebiaoVo.getBeizhu()), Kebiao::getBeizhu,kebiaoVo.getBeizhu());        
		wrapper.orderByDesc(Kebiao::getId);
        Page<Kebiao> page = new Page<>(kebiaoVo.getCurrent(),kebiaoVo.getCurrentNum());
        kebiaoDao.selectPage(page,wrapper);
        List<Kebiao> kebiaos = page.getRecords();
        kebiaoVo.setList(kebiaos);
        kebiaoVo.setPages(page.getPages());
        kebiaoVo.setTotal(page.getTotal());
        kebiaoVo.setCurrent(page.getCurrent());
        kebiaoVo.setCurrentNum(page.getSize());
        return kebiaoVo;
    }

    @Override
    public void deleteList(List<Kebiao> list) {
        List<Integer> ids =  list.stream().map(Kebiao::getId).collect(Collectors.toList());
        kebiaoDao.deleteBatchIds(ids);
    }
	
	
	
	
	
	//youxxianxci
}
