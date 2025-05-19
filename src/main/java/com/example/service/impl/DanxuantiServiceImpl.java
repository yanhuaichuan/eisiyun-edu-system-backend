package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.dao.DanxuantiDao;
import com.example.entity.Danxuanti;
import com.example.entity.Homework;
import com.example.exception.CustomException;
import com.example.service.DanxuantiService;
import com.example.service.EditHomeworkService;
import com.example.vo.DanxuantiVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service("danxuantiService")
public class DanxuantiServiceImpl extends ServiceImpl<DanxuantiDao, Danxuanti> implements DanxuantiService {


    @Resource
    private DanxuantiDao danxuantiDao;

    public Danxuanti add(Danxuanti danxuanti) {

        LambdaQueryWrapper<Danxuanti> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Danxuanti::getShitibianhao, danxuanti.getShitibianhao());
        Danxuanti findDanxuanti = danxuantiDao.selectOne(wrapper);
        if (findDanxuanti != null) {
            throw new CustomException("1001", "" + danxuanti.getShitibianhao() + "\"已存在");
        }
        danxuanti.setAddtime(new Date());
        danxuantiDao.insert(danxuanti);
        return danxuanti;
    }


    public void delete(Long id) {
        danxuantiDao.deleteById(id);
    }


    public void update(Danxuanti danxuanti) {


        LambdaQueryWrapper<Danxuanti> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Danxuanti::getShitibianhao, danxuanti.getShitibianhao());
        Danxuanti findDanxuanti = danxuantiDao.selectOne(wrapper);
        if (findDanxuanti != null && danxuanti.getId() != findDanxuanti.getId()) {
            throw new CustomException("1001", "" + danxuanti.getShitibianhao() + "\"已存在");
        }
        danxuantiDao.updateById(danxuanti);
    }

    @Override
    public List<Map<String, Object>> daochuexcel() {
        return danxuantiDao.daochuexcel();
    }

    @Override
    public Danxuanti findById(Integer id) {
        return danxuantiDao.selectById(id);
    }

    public DanxuantiVo findPage(DanxuantiVo danxuantiVo) {
        LambdaQueryWrapper<Danxuanti> wrapper = Wrappers.lambdaQuery();
        wrapper.like(ObjectUtils.isNotEmpty(danxuantiVo.getShitibianhao()), Danxuanti::getShitibianhao, danxuantiVo.getShitibianhao());
        wrapper.like(ObjectUtils.isNotEmpty(danxuantiVo.getKecheng()), Danxuanti::getKecheng, danxuantiVo.getKecheng());
        wrapper.like(ObjectUtils.isNotEmpty(danxuantiVo.getTimu()), Danxuanti::getTimu, danxuantiVo.getTimu());
        wrapper.like(ObjectUtils.isNotEmpty(danxuantiVo.getXuanxiangA()), Danxuanti::getXuanxiangA, danxuantiVo.getXuanxiangA());
        wrapper.like(ObjectUtils.isNotEmpty(danxuantiVo.getXuanxiangB()), Danxuanti::getXuanxiangB, danxuantiVo.getXuanxiangB());
        wrapper.like(ObjectUtils.isNotEmpty(danxuantiVo.getXuanxiangC()), Danxuanti::getXuanxiangC, danxuantiVo.getXuanxiangC());
        wrapper.like(ObjectUtils.isNotEmpty(danxuantiVo.getXuanxiangD()), Danxuanti::getXuanxiangD, danxuantiVo.getXuanxiangD());
        wrapper.like(ObjectUtils.isNotEmpty(danxuantiVo.getDaan()), Danxuanti::getDaan, danxuantiVo.getDaan());
        wrapper.like(ObjectUtils.isNotEmpty(danxuantiVo.getJiexi()), Danxuanti::getJiexi, danxuantiVo.getJiexi());

        Page<Danxuanti> page = new Page<>(danxuantiVo.getCurrent(), danxuantiVo.getCurrentNum());
        danxuantiDao.selectPage(page, wrapper);
        List<Danxuanti> danxuantis = page.getRecords();
        danxuantiVo.setList(danxuantis);
        danxuantiVo.setPages(page.getPages());
        danxuantiVo.setTotal(page.getTotal());
        danxuantiVo.setCurrent(page.getCurrent());
        danxuantiVo.setCurrentNum(page.getSize());
        return danxuantiVo;
    }

    @Override
    public void deleteList(List<Danxuanti> list) {
        List<Integer> ids = list.stream().map(Danxuanti::getId).collect(Collectors.toList());
        danxuantiDao.deleteBatchIds(ids);
    }

    @Override
    public List<Danxuanti> findByKecheng(String kecheng) {
        return danxuantiDao.selectByKecheng(kecheng);
    }

    @Override
    public List<Danxuanti> findByIds(Integer[] ids) {
        return danxuantiDao.selectByIds(ids);
    }
}
