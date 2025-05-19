package com.example.service.impl;

import cn.hutool.crypto.SecureUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.ResultCode;
import com.example.dao.*;
import com.example.entity.Jiaoshi;
import com.example.exception.CustomException;
import com.example.service.JiaoshiService;
import com.example.vo.JiaoshiVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Service("jiaoshiService")
public class JiaoshiServiceImpl extends ServiceImpl<JiaoshiDao, Jiaoshi> implements JiaoshiService {

    @Resource
    private JiaoshiDao jiaoshiDao;

    public Jiaoshi add(Jiaoshi jiaoshi) {
		if(jiaoshi.getMima()==null) {jiaoshi.setMima(SecureUtil.md5("001"));}else {jiaoshi.setMima(SecureUtil.md5(jiaoshi.getMima())); }
	    LambdaQueryWrapper<Jiaoshi> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Jiaoshi::getJiaoshigonghao,jiaoshi.getJiaoshigonghao());
        Jiaoshi findJiaoshi = jiaoshiDao.selectOne(wrapper);
        if (findJiaoshi != null) {
            throw new CustomException("1001", "" + jiaoshi.getJiaoshigonghao() + "\"已存在");
        }
        jiaoshi.setAddtime(new Date());
        jiaoshiDao.insert(jiaoshi);
        return jiaoshi;
    }
	
	
	
    public void delete(Long id) {
        jiaoshiDao.deleteById(id);
    }
	

    public void update(Jiaoshi jiaoshi) {
         LambdaQueryWrapper<Jiaoshi> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(Jiaoshi::getJiaoshigonghao,jiaoshi.getJiaoshigonghao());
        Jiaoshi findJiaoshi = jiaoshiDao.selectOne(wrapper);
		if (findJiaoshi != null && jiaoshi.getId() != findJiaoshi.getId()) {
            throw new CustomException("1001", "" + jiaoshi.getJiaoshigonghao() + "\"已存在");
        }
        jiaoshiDao.updateById(jiaoshi);
    }
	
	@Override
    public List<Map<String, Object>> daochuexcel() {
        return jiaoshiDao.daochuexcel();
    }

    @Override
    public Jiaoshi findById(Integer id) {
        return jiaoshiDao.selectById(id);
    }

    public JiaoshiVo findPage(JiaoshiVo jiaoshiVo) {
        LambdaQueryWrapper<Jiaoshi> wrapper = Wrappers.lambdaQuery();
		wrapper.like(ObjectUtils.isNotEmpty(jiaoshiVo.getJiaoshigonghao()), Jiaoshi::getJiaoshigonghao,jiaoshiVo.getJiaoshigonghao());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshiVo.getMima()), Jiaoshi::getMima,jiaoshiVo.getMima());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshiVo.getJiaoshixingming()), Jiaoshi::getJiaoshixingming,jiaoshiVo.getJiaoshixingming());        wrapper.eq(ObjectUtils.isNotEmpty(jiaoshiVo.getXingbie()), Jiaoshi::getXingbie,jiaoshiVo.getXingbie());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshiVo.getJiaoshishenfenzheng()), Jiaoshi::getJiaoshishenfenzheng,jiaoshiVo.getJiaoshishenfenzheng());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshiVo.getJiaoshidianhua()), Jiaoshi::getJiaoshidianhua,jiaoshiVo.getJiaoshidianhua());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshiVo.getJiguan()), Jiaoshi::getJiguan,jiaoshiVo.getJiguan());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshiVo.getZhaopian()), Jiaoshi::getZhaopian,jiaoshiVo.getZhaopian());        wrapper.like(ObjectUtils.isNotEmpty(jiaoshiVo.getBeizhu()), Jiaoshi::getBeizhu,jiaoshiVo.getBeizhu());        
		wrapper.orderByDesc(Jiaoshi::getId);
        Page<Jiaoshi> page = new Page<>(jiaoshiVo.getCurrent(),jiaoshiVo.getCurrentNum());
        jiaoshiDao.selectPage(page,wrapper);
        List<Jiaoshi> jiaoshis = page.getRecords();
        jiaoshiVo.setList(jiaoshis);
        jiaoshiVo.setPages(page.getPages());
        jiaoshiVo.setTotal(page.getTotal());
        jiaoshiVo.setCurrent(page.getCurrent());
        jiaoshiVo.setCurrentNum(page.getSize());
        return jiaoshiVo;
    }

    @Override
    public void deleteList(List<Jiaoshi> list) {
        List<Integer> ids =  list.stream().map(Jiaoshi::getId).collect(Collectors.toList());
        jiaoshiDao.deleteBatchIds(ids);
    }
	
	@Override
    public Jiaoshi login(Jiaoshi jiaoshi) {
        LambdaQueryWrapper<Jiaoshi> wrapper = new LambdaQueryWrapper();
        wrapper.eq(ObjectUtils.isNotEmpty(jiaoshi.getJiaoshigonghao()), Jiaoshi::getJiaoshigonghao,jiaoshi.getJiaoshigonghao());
        Jiaoshi jiaoshiInfo = jiaoshiDao.selectOne(wrapper);
        if (jiaoshiInfo == null) {
            throw new CustomException(ResultCode.USER_ACCOUNT_ERROR);
        }
        if (!SecureUtil.md5(jiaoshi.getMima()).equalsIgnoreCase(jiaoshiInfo.getMima())) {
            throw new CustomException(ResultCode.USER_ACCOUNT_ERROR);
        }
        return jiaoshiInfo;
    }
	
	
	
	//youxxianxci
}
