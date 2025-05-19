package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Buzhizuoye;
import com.example.vo.BuzhizuoyeVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface BuzhizuoyeService extends IService<Buzhizuoye> {
    Buzhizuoye add(Buzhizuoye buzhizuoye);
    void delete(Long id);
    void update(Buzhizuoye buzhizuoye);
    Buzhizuoye findById(Integer id);
    BuzhizuoyeVo findPage(BuzhizuoyeVo buzhizuoyeVo);
	
    void deleteList(List<Buzhizuoye> list);
	
	
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
}
