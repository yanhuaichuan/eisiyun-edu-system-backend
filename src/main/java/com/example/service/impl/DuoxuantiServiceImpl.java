package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dao.DuoxuantiDao;
import com.example.entity.Duoxuanti;
import com.example.exception.CustomException;
import com.example.service.DuoxuantiService;
import com.example.vo.DuoxuantiVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service("duoxuantiService")
public class DuoxuantiServiceImpl extends ServiceImpl<DuoxuantiDao, Duoxuanti> implements DuoxuantiService {

    @Resource
    private DuoxuantiDao duoxuantiDao;

    public Duoxuanti add(Duoxuanti duoxuanti) {

        LambdaQueryWrapper<Duoxuanti> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Duoxuanti::getShitibianhao, duoxuanti.getShitibianhao());
        Duoxuanti findDuoxuanti = duoxuantiDao.selectOne(wrapper);
        if (findDuoxuanti != null) {
            throw new CustomException("1001", "" + duoxuanti.getShitibianhao() + "\"已存在");
        }
        duoxuanti.setAddtime(new Date());
        duoxuantiDao.insert(duoxuanti);
        return duoxuanti;
    }


    public void delete(Long id) {
        duoxuantiDao.deleteById(id);
    }


    public void update(Duoxuanti duoxuanti) {
        LambdaQueryWrapper<Duoxuanti> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Duoxuanti::getShitibianhao, duoxuanti.getShitibianhao());
        Duoxuanti findDuoxuanti = duoxuantiDao.selectOne(wrapper);
        if (findDuoxuanti != null && duoxuanti.getId() != findDuoxuanti.getId()) {
            throw new CustomException("1001", "" + duoxuanti.getShitibianhao() + "\"已存在");
        }
        duoxuantiDao.updateById(duoxuanti);
    }

    @Override
    public List<Map<String, Object>> daochuexcel() {
        return duoxuantiDao.daochuexcel();
    }

    @Override
    public Duoxuanti findById(Integer id) {
        return duoxuantiDao.selectById(id);
    }

    public DuoxuantiVo findPage(DuoxuantiVo duoxuantiVo) {
        LambdaQueryWrapper<Duoxuanti> wrapper = Wrappers.lambdaQuery();
        wrapper.like(ObjectUtils.isNotEmpty(duoxuantiVo.getShitibianhao()), Duoxuanti::getShitibianhao, duoxuantiVo.getShitibianhao());
        wrapper.like(ObjectUtils.isNotEmpty(duoxuantiVo.getKecheng()), Duoxuanti::getKecheng, duoxuantiVo.getKecheng());
        wrapper.like(ObjectUtils.isNotEmpty(duoxuantiVo.getTimu()), Duoxuanti::getTimu, duoxuantiVo.getTimu());
        wrapper.like(ObjectUtils.isNotEmpty(duoxuantiVo.getXuanxiangA()), Duoxuanti::getXuanxiangA, duoxuantiVo.getXuanxiangA());
        wrapper.like(ObjectUtils.isNotEmpty(duoxuantiVo.getXuanxiangB()), Duoxuanti::getXuanxiangB, duoxuantiVo.getXuanxiangB());
        wrapper.like(ObjectUtils.isNotEmpty(duoxuantiVo.getXuanxiangC()), Duoxuanti::getXuanxiangC, duoxuantiVo.getXuanxiangC());
        wrapper.like(ObjectUtils.isNotEmpty(duoxuantiVo.getXuanxiangD()), Duoxuanti::getXuanxiangD, duoxuantiVo.getXuanxiangD());
        wrapper.like(ObjectUtils.isNotEmpty(duoxuantiVo.getDaan()), Duoxuanti::getDaan, duoxuantiVo.getDaan());
        wrapper.like(ObjectUtils.isNotEmpty(duoxuantiVo.getJiexi()), Duoxuanti::getJiexi, duoxuantiVo.getJiexi());

        Page<Duoxuanti> page = new Page<>(duoxuantiVo.getCurrent(), duoxuantiVo.getCurrentNum());
        duoxuantiDao.selectPage(page, wrapper);
        List<Duoxuanti> duoxuantis = page.getRecords();
        duoxuantiVo.setList(duoxuantis);
        duoxuantiVo.setPages(page.getPages());
        duoxuantiVo.setTotal(page.getTotal());
        duoxuantiVo.setCurrent(page.getCurrent());
        duoxuantiVo.setCurrentNum(page.getSize());
        return duoxuantiVo;
    }

    @Override
    public void deleteList(List<Duoxuanti> list) {
        List<Integer> ids = list.stream().map(Duoxuanti::getId).collect(Collectors.toList());
        duoxuantiDao.deleteBatchIds(ids);
    }

    @Override
    public List<Duoxuanti> findByKecheng(String kecheng) {
        return duoxuantiDao.selectByKecheng(kecheng);
    }

    @Override
    public List<Duoxuanti> findByIds(Integer[] ids) {
        return duoxuantiDao.selectByIds(ids);
    }
}
