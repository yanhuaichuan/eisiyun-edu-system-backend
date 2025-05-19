package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Shijuan;
import com.example.vo.ShijuanVo;
import org.apache.poi.ss.formula.functions.T;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface ShijuanService extends IService<Shijuan> {
    Shijuan add(Shijuan shijuan);
    void delete(Long id);
    void update(Shijuan shijuan);
    ShijuanVo findById(Integer id);
    ShijuanVo findPage(ShijuanVo shijuanVo);
	
    void deleteList(List<Shijuan> list);
	
	
	List<Map<String, Object>> daochuexcel();

}
