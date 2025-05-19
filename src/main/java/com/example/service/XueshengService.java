package com.example.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.Xuesheng;
import com.example.vo.XueshengVo;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

public interface XueshengService extends IService<Xuesheng> {
    Xuesheng add(Xuesheng xuesheng);
    void delete(Long id);
    void update(Xuesheng xuesheng);
    Xuesheng findById(Integer id);
    XueshengVo findPage(XueshengVo xueshengVo);
	Xuesheng login(Xuesheng xuesheng);
    void deleteList(List<Xuesheng> list);
	List<Map<String,Object>> xuesheng_tj_xingbie();    
	void findxueshengyonghuming(Xuesheng xuesheng);
	List<Map<String, Object>> daochuexcel();
	//youxxianxci
}
