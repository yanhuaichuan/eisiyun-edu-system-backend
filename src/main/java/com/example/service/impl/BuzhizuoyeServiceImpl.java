package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Buzhizuoye;
import com.example.exception.CustomException;
import com.example.service.BaomingkechengService;
import com.example.service.BuzhizuoyeService;
import com.example.vo.BaomingkechengVo;
import com.example.vo.BuzhizuoyeVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("buzhizuoyeService")
public class BuzhizuoyeServiceImpl extends ServiceImpl<BuzhizuoyeDao, Buzhizuoye> implements BuzhizuoyeService {

    @Resource
    private BuzhizuoyeDao buzhizuoyeDao;

    @Resource
    private BaomingkechengService baomingkechengService;

    public Buzhizuoye add(Buzhizuoye buzhizuoye) {

        //youquchong1
        buzhizuoye.setAddtime(new Date());
        buzhizuoyeDao.insert(buzhizuoye);
        return buzhizuoye;
    }


    public void delete(Long id) {
        buzhizuoyeDao.deleteById(id);
    }


    public void update(Buzhizuoye buzhizuoye) {
        //youquchong2
        buzhizuoyeDao.updateById(buzhizuoye);
    }

    @Override
    public List<Map<String, Object>> daochuexcel() {
        return buzhizuoyeDao.daochuexcel();
    }

    @Override
    public Buzhizuoye findById(Integer id) {
        return buzhizuoyeDao.selectById(id);
    }

    public BuzhizuoyeVo findPage(BuzhizuoyeVo buzhizuoyeVo) {
        String role = buzhizuoyeVo.getRole();

//        new
        if(null != role){
            if(role.equals("xuesheng")){
                BaomingkechengVo baomingkechengVo = new BaomingkechengVo();
                baomingkechengVo.setYonghuming(buzhizuoyeVo.getUsername());
                BaomingkechengVo servicePage = baomingkechengService.findPage(baomingkechengVo);
                if (null == servicePage.getList() || servicePage.getList().isEmpty()) {
                    return new BuzhizuoyeVo();
                }
            }
        }



        LambdaQueryWrapper<Buzhizuoye> wrapper = Wrappers.lambdaQuery();
        wrapper.like(ObjectUtils.isNotEmpty(buzhizuoyeVo.getKecheng()), Buzhizuoye::getKecheng, buzhizuoyeVo.getKecheng());
        wrapper.like(ObjectUtils.isNotEmpty(buzhizuoyeVo.getZhangjie()), Buzhizuoye::getZhangjie, buzhizuoyeVo.getZhangjie());
        wrapper.like(ObjectUtils.isNotEmpty(buzhizuoyeVo.getZuoye()), Buzhizuoye::getZuoye, buzhizuoyeVo.getZuoye());
        wrapper.like(ObjectUtils.isNotEmpty(buzhizuoyeVo.getFabushijian()), Buzhizuoye::getFabushijian, buzhizuoyeVo.getFabushijian());
//        wrapper.like(ObjectUtils.isNotEmpty(buzhizuoyeVo.getGonghao()), Buzhizuoye::getGonghao, buzhizuoyeVo.getGonghao());
        wrapper.like(ObjectUtils.isNotEmpty(buzhizuoyeVo.getMingzi()), Buzhizuoye::getMingzi, buzhizuoyeVo.getMingzi());

        Page<Buzhizuoye> page = new Page<>(buzhizuoyeVo.getCurrent(), buzhizuoyeVo.getCurrentNum());
        buzhizuoyeDao.selectPage(page, wrapper);
        List<Buzhizuoye> buzhizuoyes = page.getRecords();
        buzhizuoyeVo.setList(buzhizuoyes);
        buzhizuoyeVo.setPages(page.getPages());
        buzhizuoyeVo.setTotal(page.getTotal());
        buzhizuoyeVo.setCurrent(page.getCurrent());
        buzhizuoyeVo.setCurrentNum(page.getSize());
        return buzhizuoyeVo;
    }

    @Override
    public void deleteList(List<Buzhizuoye> list) {
        List<Integer> ids = list.stream().map(Buzhizuoye::getId).collect(Collectors.toList());
        buzhizuoyeDao.deleteBatchIds(ids);
    }


    //youxxianxci
}
