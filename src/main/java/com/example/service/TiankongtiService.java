package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Tiankongti;
import com.example.vo.TiankongtiVo;

import java.util.List;
import java.util.Map;

public interface TiankongtiService extends IService<Tiankongti> {
    Tiankongti add(Tiankongti tiankongti);
    void delete(Long id);
    void update(Tiankongti tiankongti);
    Tiankongti findById(Integer id);
    TiankongtiVo findPage(TiankongtiVo tiankongtiVo);
	
    void deleteList(List<Tiankongti> list);
	
	
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
    List<Tiankongti> findByKecheng(String kecheng);

    List<Tiankongti> findByIds(Integer[] ids);
}
