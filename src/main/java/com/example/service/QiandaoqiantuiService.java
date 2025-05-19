package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Qiandaoqiantui;
import com.example.vo.QiandaoqiantuiVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface QiandaoqiantuiService extends IService<Qiandaoqiantui> {
    Qiandaoqiantui add(Qiandaoqiantui qiandaoqiantui);
    void delete(Long id);
    void update(Qiandaoqiantui qiandaoqiantui);
    Qiandaoqiantui findById(Integer id);
    QiandaoqiantuiVo findPage(QiandaoqiantuiVo qiandaoqiantuiVo);
	
    void deleteList(List<Qiandaoqiantui> list);
	
	
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
}
