package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Danxuanti;
import com.example.entity.Panduanti;
import com.example.vo.PanduantiVo;

import java.util.List;
import java.util.Map;

public interface PanduantiService extends IService<Panduanti> {
    Panduanti add(Panduanti panduanti);

    void delete(Long id);

    void update(Panduanti panduanti);

    Panduanti findById(Integer id);

    PanduantiVo findPage(PanduantiVo panduantiVo);

    void deleteList(List<Panduanti> list);

    List<Map<String, Object>> daochuexcel();

    List<Panduanti> findByKecheng(String kecheng);

    List<Panduanti> findByIds(Integer[] ids);
}
