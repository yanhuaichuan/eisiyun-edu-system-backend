package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Kebiao;
import com.example.vo.KebiaoVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface KebiaoService extends IService<Kebiao> {
    Kebiao add(Kebiao kebiao);
    void delete(Long id);
    void update(Kebiao kebiao);
    Kebiao findById(Integer id);
    KebiaoVo findPage(KebiaoVo kebiaoVo);
	
    void deleteList(List<Kebiao> list);
	
	
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
}
