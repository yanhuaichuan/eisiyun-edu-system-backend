package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Kecheng;
import com.example.entity.Zhangjie;
import com.example.vo.FrontKeChengVo;
import com.example.vo.KechengVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface KechengService extends IService<Kecheng> {
    Kecheng add(Kecheng kecheng);
    void delete(Long id);
    void update(Kecheng kecheng);
    Kecheng findById(Integer id);
    KechengVo findPage(KechengVo kechengVo);
	
    void deleteList(List<Kecheng> list);
	
	
	List<Map<String, Object>> daochuexcel();

    List<Zhangjie> kechengList(String id);
    //youxxianxci
}
