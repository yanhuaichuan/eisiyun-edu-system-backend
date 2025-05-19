package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Danxuanti;
import com.example.entity.Duoxuanti;
import com.example.vo.DuoxuantiVo;

import java.util.List;
import java.util.Map;

public interface DuoxuantiService extends IService<Duoxuanti> {
    Duoxuanti add(Duoxuanti duoxuanti);

    void delete(Long id);

    void update(Duoxuanti duoxuanti);

    Duoxuanti findById(Integer id);

    DuoxuantiVo findPage(DuoxuantiVo duoxuantiVo);

    void deleteList(List<Duoxuanti> list);

    List<Map<String, Object>> daochuexcel();

    List<Duoxuanti> findByKecheng(String kecheng);

    List<Duoxuanti> findByIds(Integer[] ids);
}
