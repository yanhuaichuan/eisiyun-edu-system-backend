package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Chengjixinxi;
import com.example.vo.ChengjixinxiVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface ChengjixinxiService extends IService<Chengjixinxi> {
    Chengjixinxi add(Chengjixinxi chengjixinxi);
    void delete(Long id);
    void update(Chengjixinxi chengjixinxi);
    Chengjixinxi findById(Integer id);
    ChengjixinxiVo findPage(ChengjixinxiVo chengjixinxiVo);
	
    void deleteList(List<Chengjixinxi> list);
	
	
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
}
