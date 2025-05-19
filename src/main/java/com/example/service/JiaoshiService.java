package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Jiaoshi;
import com.example.vo.JiaoshiVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface JiaoshiService extends IService<Jiaoshi> {
    Jiaoshi add(Jiaoshi jiaoshi);
    void delete(Long id);
    void update(Jiaoshi jiaoshi);
    Jiaoshi findById(Integer id);
    JiaoshiVo findPage(JiaoshiVo jiaoshiVo);
	Jiaoshi login(Jiaoshi jiaoshi);
    void deleteList(List<Jiaoshi> list);
	
	
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
}
