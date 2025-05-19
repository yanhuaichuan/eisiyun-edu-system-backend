package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.*;
import com.example.exception.CustomException;
import com.example.service.*;
import com.example.vo.ShijuanVo;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

@Service("shijuanService")
public class ShijuanServiceImpl extends ServiceImpl<ShijuanDao, Shijuan> implements ShijuanService {

    @Resource
    private ShijuanDao shijuanDao;

    @Resource
    private DanxuantiService danxuantiService;
    @Resource
    private DuoxuantiService duoxuantiService;
    @Resource
    private PanduantiService panduantiService;
    @Resource
    private TiankongtiService tiankongtiService;

    @Resource
    private QuestionMapper questionMapper;

    @Resource
    private KechengService kechengService;

    @Resource
    private ZhangjieService zhangjieService;

    public Shijuan add(Shijuan shijuan) {
        shijuanDao.insert(shijuan);
        return shijuan;
    }

    public void delete(Long id) {
        shijuanDao.deleteById(id);
    }


    public void update(Shijuan shijuan) {
        //youquchong2
        shijuanDao.updateById(shijuan);
    }

    @Override
    public List<Map<String, Object>> daochuexcel() {
        return shijuanDao.daochuexcel();
    }

    @Override
    public ShijuanVo findById(Integer id) {

        Shijuan shijuan = shijuanDao.selectById(id);
        ShijuanVo shijuanVo = new ShijuanVo();
        BeanUtil.copyProperties(shijuan, shijuanVo);


        LambdaQueryWrapper<Question> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Question::getShijuanId, shijuan.getId());
        List<Question> questions = questionMapper.selectList(wrapper);
        // 空值处理
        if (CollUtil.isNotEmpty(questions)) {
            for (Question question : questions) {
                switch (question.getTimuType()) {
                    case "DXT":
                        LambdaQueryWrapper<Danxuanti> tkw = Wrappers.lambdaQuery();
                        tkw.eq(Danxuanti::getId, question.getTimuId());
                        shijuanVo.setDanxuantiList(danxuantiService.list(tkw));
                        break;
                    case "DUT":
                        LambdaQueryWrapper<Duoxuanti> dut = Wrappers.lambdaQuery();
                        dut.eq(Duoxuanti::getId, question.getTimuId());
                        shijuanVo.setDuoxuantiList(duoxuantiService.list(dut));
                        break;
                    case "TKT":
                        LambdaQueryWrapper<Tiankongti> tkt = Wrappers.lambdaQuery();
                        tkt.eq(Tiankongti::getId, question.getTimuId());
                        shijuanVo.setTiankongtiList(tiankongtiService.list(tkt));
                        break;
                    case "PDT":
                        LambdaQueryWrapper<Panduanti> pdt = Wrappers.lambdaQuery();
                        pdt.eq(Panduanti::getId, question.getTimuId());
                        shijuanVo.setPanduantiList(panduantiService.list(pdt));
                        break;
                }
            }
        }
        return shijuanVo;
    }

    public ShijuanVo findPage(ShijuanVo shijuanVo) {
        LambdaQueryWrapper<Shijuan> wrapper = Wrappers.lambdaQuery();
        wrapper.like(ObjectUtils.isNotEmpty(shijuanVo.getShijuanbianhao()), Shijuan::getShijuanbianhao, shijuanVo.getShijuanbianhao());
        wrapper.like(ObjectUtils.isNotEmpty(shijuanVo.getShijuanmingcheng()), Shijuan::getShijuanmingcheng, shijuanVo.getShijuanmingcheng());
        wrapper.like(ObjectUtils.isNotEmpty(shijuanVo.getZhangjie()), Shijuan::getZhangjie, shijuanVo.getZhangjie());
        wrapper.like(ObjectUtils.isNotEmpty(shijuanVo.getFaburen()), Shijuan::getFaburen, shijuanVo.getFaburen());
        wrapper.eq(ObjectUtils.isNotEmpty(shijuanVo.getCreateBy()), Shijuan::getCreateBy, shijuanVo.getCreateBy());

        Page<Shijuan> page = new Page<>(shijuanVo.getCurrent(), shijuanVo.getCurrentNum());
        shijuanDao.selectPage(page, wrapper);

        List<Shijuan> shijuans = page.getRecords();

        for (Shijuan shijuan : shijuans) {

            String kecheng = shijuan.getKecheng();
            if (StrUtil.isNotBlank(kecheng)) {
                Kecheng kechengInfo = kechengService.lambdaQuery().eq(Kecheng::getKechengbianhao, kecheng).one();
                if (null != kechengInfo) {
                    shijuan.setKechengName(kechengInfo.getKechengmingcheng());
                }
            }

            String zhangjie = shijuan.getZhangjie();
            if (StrUtil.isNotBlank(zhangjie)) {
                Zhangjie zhangjieInfo = zhangjieService.lambdaQuery().eq(Zhangjie::getId, zhangjie).one();
                if (null != zhangjieInfo) {
                    shijuan.setZhangjieName(zhangjieInfo.getName());
                }

            }

            LambdaQueryWrapper<Question> wrapperQue = Wrappers.lambdaQuery();
            wrapperQue.eq(Question::getShijuanId, shijuan.getId());
            List<Question> questions = questionMapper.selectList(wrapperQue);
            if (CollUtil.isNotEmpty(questions)) {

                // TODO 查询对应类型下题目
                for (Question question : questions) {
                    String timuType = question.getTimuType();
                    String timuId = question.getTimuId();
                    switch (timuType) {
                        case "DXT":
                            LambdaQueryWrapper<Danxuanti> tkw = Wrappers.lambdaQuery();
                            tkw.eq(Danxuanti::getId, timuId);
                            shijuan.setDanxuantishu(danxuantiService.count(tkw));
                            break;
                        case "DUT":
                            LambdaQueryWrapper<Duoxuanti> dxw = Wrappers.lambdaQuery();
                            dxw.eq(Duoxuanti::getId, timuId);
                            shijuan.setDuoxuantishu(duoxuantiService.count(dxw));
                            break;
                        case "TKT":
                            LambdaQueryWrapper<Tiankongti> tkwappper = Wrappers.lambdaQuery();
                            tkwappper.eq(Tiankongti::getId, timuId);
                            shijuan.setTiankongtishu(tiankongtiService.count(tkwappper));
                            break;
                        case "PDT":
                            LambdaQueryWrapper<Panduanti> pdt = Wrappers.lambdaQuery();
                            pdt.eq(Panduanti::getId, timuId);
                            shijuan.setPanduantishu(panduantiService.count(pdt));
                            break;
                    }
                }
            }
        }

        shijuanVo.setList(shijuans);
        shijuanVo.setPages(page.getPages());
        shijuanVo.setTotal(page.getTotal());
        shijuanVo.setCurrent(page.getCurrent());
        shijuanVo.setCurrentNum(page.getSize());
        return shijuanVo;
    }

    @Override
    public void deleteList(List<Shijuan> list) {
        List<Integer> ids = list.stream().map(Shijuan::getId).collect(Collectors.toList());
        shijuanDao.deleteBatchIds(ids);
    }

}
