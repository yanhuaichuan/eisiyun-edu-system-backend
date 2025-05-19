package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Baomingkecheng;
import com.example.vo.BaomingkechengVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface BaomingkechengService extends IService<Baomingkecheng> {
    Baomingkecheng add(Baomingkecheng baomingkecheng);
    void delete(Long id);
    void update(Baomingkecheng baomingkecheng);
    Baomingkecheng findById(Integer id);
    BaomingkechengVo findPage(BaomingkechengVo baomingkechengVo);
	
    void deleteList(List<Baomingkecheng> list);
	
	
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
}
