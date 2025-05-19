package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dao.KechengDao;
import com.example.entity.Kecheng;
import com.example.entity.Zhangjie;
import com.example.service.KechengService;
import com.example.service.ZhangjieService;
import com.example.vo.KechengVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service("kechengService")
public class KechengServiceImpl extends ServiceImpl<KechengDao, Kecheng> implements KechengService {

    @Resource
    private ZhangjieService zhangjieService;

    @Resource
    private KechengDao kechengDao;

    public Kecheng add(Kecheng kecheng) {

        //youquchong1
        kecheng.setAddtime(new Date());
        kechengDao.insert(kecheng);
        return kecheng;
    }


    public void delete(Long id) {
        kechengDao.deleteById(id);
    }


    public void update(Kecheng kecheng) {
        //youquchong2
        kechengDao.updateById(kecheng);
    }

    @Override
    public List<Map<String, Object>> daochuexcel() {
        return kechengDao.daochuexcel();
    }

    @Override
    public List<Zhangjie> kechengList(String id) {

        // 根据课程查询章节
        LambdaQueryWrapper<Zhangjie> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Zhangjie::getKechengbianhao, id);

        return zhangjieService.list(wrapper);
    }

    @Override
    public Kecheng findById(Integer id) {
        return kechengDao.selectById(id);
    }

    public KechengVo findPage(KechengVo kechengVo) {
        LambdaQueryWrapper<Kecheng> wrapper = Wrappers.lambdaQuery();
        wrapper.like(ObjectUtils.isNotEmpty(kechengVo.getKechengbianhao()), Kecheng::getKechengbianhao, kechengVo.getKechengbianhao());
        wrapper.like(ObjectUtils.isNotEmpty(kechengVo.getLeixing()), Kecheng::getLeixing, kechengVo.getLeixing());
        wrapper.like(ObjectUtils.isNotEmpty(kechengVo.getKechengmingcheng()), Kecheng::getKechengmingcheng, kechengVo.getKechengmingcheng());
        wrapper.like(ObjectUtils.isNotEmpty(kechengVo.getTupian()), Kecheng::getTupian, kechengVo.getTupian());
        wrapper.like(ObjectUtils.isNotEmpty(kechengVo.getMiaoshu()), Kecheng::getMiaoshu, kechengVo.getMiaoshu());
        wrapper.like(ObjectUtils.isNotEmpty(kechengVo.getKebaorenshu()), Kecheng::getKebaorenshu, kechengVo.getKebaorenshu());
        wrapper.like(ObjectUtils.isNotEmpty(kechengVo.getJiaoshigonghao()), Kecheng::getJiaoshigonghao, kechengVo.getJiaoshigonghao());
        wrapper.like(ObjectUtils.isNotEmpty(kechengVo.getJiaoshixingming()), Kecheng::getJiaoshixingming, kechengVo.getJiaoshixingming());
        wrapper.like(ObjectUtils.isNotEmpty(kechengVo.getJiaoshidianhua()), Kecheng::getJiaoshidianhua, kechengVo.getJiaoshidianhua());
        wrapper.like(ObjectUtils.isNotEmpty(kechengVo.getBeizhu()), Kecheng::getBeizhu, kechengVo.getBeizhu());
        wrapper.eq(ObjectUtils.isNotEmpty(kechengVo.getIssh()), Kecheng::getIssh, kechengVo.getIssh());

        wrapper.orderByDesc(Kecheng::getId);
        Page<Kecheng> page = new Page<>(kechengVo.getCurrent(), kechengVo.getCurrentNum());
        kechengDao.selectPage(page, wrapper);
        List<Kecheng> kechengs = page.getRecords();
        kechengVo.setList(kechengs);
        kechengVo.setPages(page.getPages());
        kechengVo.setTotal(page.getTotal());
        kechengVo.setCurrent(page.getCurrent());
        kechengVo.setCurrentNum(page.getSize());
        return kechengVo;
    }

    @Override
    public void deleteList(List<Kecheng> list) {
        List<Integer> ids = list.stream().map(Kecheng::getId).collect(Collectors.toList());
        kechengDao.deleteBatchIds(ids);
    }


    //youxxianxci
}
