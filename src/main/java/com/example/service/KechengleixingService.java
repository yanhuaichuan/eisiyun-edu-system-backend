package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Kechengleixing;
import com.example.vo.KechengleixingVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface KechengleixingService extends IService<Kechengleixing> {
    Kechengleixing add(Kechengleixing kechengleixing);
    void delete(Long id);
    void update(Kechengleixing kechengleixing);
    Kechengleixing findById(Integer id);
    KechengleixingVo findPage(KechengleixingVo kechengleixingVo);
	
    void deleteList(List<Kechengleixing> list);
	
	
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
}
