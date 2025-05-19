package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dao.PanduantiDao;
import com.example.entity.Panduanti;
import com.example.exception.CustomException;
import com.example.service.PanduantiService;
import com.example.vo.PanduantiVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service("panduantiService")
public class PanduantiServiceImpl extends ServiceImpl<PanduantiDao, Panduanti> implements PanduantiService {

    @Resource
    private PanduantiDao panduantiDao;

    public Panduanti add(Panduanti panduanti) {

        LambdaQueryWrapper<Panduanti> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Panduanti::getShitibianhao, panduanti.getShitibianhao());
        Panduanti findPanduanti = panduantiDao.selectOne(wrapper);
        if (findPanduanti != null) {
            throw new CustomException("1001", "" + panduanti.getShitibianhao() + "\"已存在");
        }
        panduanti.setAddtime(new Date());
        panduantiDao.insert(panduanti);
        return panduanti;
    }


    public void delete(Long id) {
        panduantiDao.deleteById(id);
    }


    public void update(Panduanti panduanti) {
        LambdaQueryWrapper<Panduanti> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Panduanti::getShitibianhao, panduanti.getShitibianhao());
        Panduanti findPanduanti = panduantiDao.selectOne(wrapper);
        if (findPanduanti != null && panduanti.getId() != findPanduanti.getId()) {
            throw new CustomException("1001", "" + panduanti.getShitibianhao() + "\"已存在");
        }
        panduantiDao.updateById(panduanti);
    }

    @Override
    public List<Map<String, Object>> daochuexcel() {
        return panduantiDao.daochuexcel();
    }

    @Override
    public Panduanti findById(Integer id) {
        return panduantiDao.selectById(id);
    }

    public PanduantiVo findPage(PanduantiVo panduantiVo) {
        LambdaQueryWrapper<Panduanti> wrapper = Wrappers.lambdaQuery();
        wrapper.like(ObjectUtils.isNotEmpty(panduantiVo.getShitibianhao()), Panduanti::getShitibianhao, panduantiVo.getShitibianhao());
        wrapper.like(ObjectUtils.isNotEmpty(panduantiVo.getKecheng()), Panduanti::getKecheng, panduantiVo.getKecheng());
        wrapper.like(ObjectUtils.isNotEmpty(panduantiVo.getTimu()), Panduanti::getTimu, panduantiVo.getTimu());
        wrapper.like(ObjectUtils.isNotEmpty(panduantiVo.getDaan()), Panduanti::getDaan, panduantiVo.getDaan());
        wrapper.like(ObjectUtils.isNotEmpty(panduantiVo.getJiexi()), Panduanti::getJiexi, panduantiVo.getJiexi());

        Page<Panduanti> page = new Page<>(panduantiVo.getCurrent(), panduantiVo.getCurrentNum());
        panduantiDao.selectPage(page, wrapper);
        List<Panduanti> panduantis = page.getRecords();
        panduantiVo.setList(panduantis);
        panduantiVo.setPages(page.getPages());
        panduantiVo.setTotal(page.getTotal());
        panduantiVo.setCurrent(page.getCurrent());
        panduantiVo.setCurrentNum(page.getSize());
        return panduantiVo;
    }

    @Override
    public void deleteList(List<Panduanti> list) {
        List<Integer> ids = list.stream().map(Panduanti::getId).collect(Collectors.toList());
        panduantiDao.deleteBatchIds(ids);
    }

    @Override
    public List<Panduanti> findByKecheng(String kecheng) {
        return panduantiDao.selectByKecheng(kecheng);
    }

    @Override
    public List<Panduanti> findByIds(Integer[] ids) {
        return panduantiDao.selectByIds(ids);
    }
}
