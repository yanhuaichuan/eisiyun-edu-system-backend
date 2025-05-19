package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Danxuanti;
import com.example.vo.DanxuantiVo;

import java.util.List;
import java.util.Map;

public interface DanxuantiService extends IService<Danxuanti> {
    Danxuanti add(Danxuanti danxuanti);
    void delete(Long id);
    void update(Danxuanti danxuanti);
    Danxuanti findById(Integer id);
    DanxuantiVo findPage(DanxuantiVo danxuantiVo);
	
    void deleteList(List<Danxuanti> list);
	
	
	List<Map<String, Object>> daochuexcel();

    List<Danxuanti> findByKecheng(String kecheng);

    List<Danxuanti> findByIds(Integer[] ids);
}
