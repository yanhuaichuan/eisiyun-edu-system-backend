package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Jiaoshileixing;
import com.example.vo.JiaoshileixingVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface JiaoshileixingService extends IService<Jiaoshileixing> {
    Jiaoshileixing add(Jiaoshileixing jiaoshileixing);
    void delete(Long id);
    void update(Jiaoshileixing jiaoshileixing);
    Jiaoshileixing findById(Integer id);
    JiaoshileixingVo findPage(JiaoshileixingVo jiaoshileixingVo);
	
    void deleteList(List<Jiaoshileixing> list);
	
	
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
}
