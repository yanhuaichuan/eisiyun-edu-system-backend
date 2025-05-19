package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Yuyuejiaoshi;
import com.example.vo.YuyuejiaoshiVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface YuyuejiaoshiService extends IService<Yuyuejiaoshi> {
    Yuyuejiaoshi add(Yuyuejiaoshi yuyuejiaoshi);
    void delete(Long id);
    void update(Yuyuejiaoshi yuyuejiaoshi);
    Yuyuejiaoshi findById(Integer id);
    YuyuejiaoshiVo findPage(YuyuejiaoshiVo yuyuejiaoshiVo);
	
    void deleteList(List<Yuyuejiaoshi> list);
	
	
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
}
