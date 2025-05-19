package com.example.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.dao.CollectDao;
import com.example.dao.FileInfoDao;
import com.example.entity.Collect;
import com.example.entity.FileInfo;
import com.example.entity.Jiaoshi;import com.example.entity.Kecheng;
import com.example.service.CollectService;
import com.example.service.JiaoshiService;import com.example.service.KechengService;


import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service("collectService")
public class CollectServiceImpl  extends ServiceImpl<CollectDao, Collect> implements CollectService {

    @Resource
    private CollectDao collectDao;
	
	@Resourceprivate JiaoshiService jiaoshiService;@Resourceprivate KechengService kechengService;
   

    public Collect add(Collect collect) {
        Collect collect1 = collectDao.findByUser(collect);
        if(collect1 == null) {
            collectDao.insert(collect);
            return collect;
        }else {
            return null;
        }
    }

    public void delete(Integer id) {
        collectDao.deleteById(id);
    }

    public void update(Collect collect) {
        collectDao.updateById(collect);
    }

    public Collect findById(Long id) {
        return collectDao.selectById(id);
    }

    public List<Collect> findFrontPages(Integer userId) {
        List<Collect> collects;
        if (userId != null){
            collects = collectDao.findByEndUserId(userId);
        } else {
            collects = new ArrayList<>();
        }
        for (Collect collect : collects) {
            packOrder(collect);
        }
        return collects;
    }
    /**
     * 包装收藏的用户和商品信息
     */

	public List<Jiaoshi> findPaperByJiaoshi(Integer id) {
        List<Collect> collects = collectDao.findByEndUserId(id);
        List<Jiaoshi> jiaoshiList = new ArrayList<>();
        for (Collect collect : collects) {
            Integer foreignId = collect.getShangpinxinxiID();
            Jiaoshi jiaoshi = null;
            if(foreignId != null){
                jiaoshi = jiaoshiService.findById(foreignId);
            };
            if(jiaoshi != null){
                jiaoshiList.add(jiaoshi);
            }
        }
        return jiaoshiList;
    }
	
	private void packOrder(Collect collect) {
        collect.setJiaoshi(jiaoshiService.findById(collect.getUserId()));
        List<Kecheng> goodsList = CollUtil.newArrayList();
        collect.setProductList(goodsList);
        Kecheng goodsDetail = kechengService.findById(collect.getShangpinxinxiID());
        if (goodsDetail != null) {
            goodsList.add(goodsDetail);
        }
    }

	@Override
    public void deleteByUserId(Integer id, Integer userId) {
        collectDao.deleteByUserId(id,userId);
    }
    
}
