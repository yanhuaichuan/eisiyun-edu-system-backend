package com.example.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.entity.CourseComment;
import com.example.service.CourseCommentService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/commentOpt")
public class CommentController {
    @Resource
    private CourseCommentService commentService;

    /**
     * 获取评论列表
     */
    @GetMapping("/list")
    public Map<String, Object> getCommentList(@RequestParam Map<String, Object> params) {
        IPage<CourseComment> commentPage = commentService.getCommentList(params);
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("data", new HashMap<String, Object>() {{
            put("list", commentPage.getRecords());
            put("total", commentPage.getTotal());
        }});
        return result;
    }

    /**
     * 新增评论
     */
    @PostMapping("/create")
    public Map<String, Object> createComment(@RequestBody CourseComment comment) {
        Map<String, Object> result = new HashMap<>();
        boolean success = commentService.save(comment);
        if (success) {
            result.put("code", 0);
            result.put("msg", "评论新增成功！");
        } else {
            result.put("code", 1);
            result.put("msg", "评论新增失败！");
        }
        return result;
    }

    /**
     * 编辑评论
     */
    @PostMapping("/update")
    public Map<String, Object> updateComment(@RequestBody CourseComment comment) {
        Map<String, Object> result = new HashMap<>();
        boolean success = commentService.updateById(comment);
        if (success) {
            result.put("code", 0);
            result.put("msg", "评论编辑成功！");
        } else {
            result.put("code", 1);
            result.put("msg", "评论编辑失败！");
        }
        return result;
    }

    /**
     * 删除评论
     */
    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteComment(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        boolean success = commentService.removeById(id);
        if (success) {
            result.put("code", 0);
            result.put("msg", "评论删除成功！");
        } else {
            result.put("code", 1);
            result.put("msg", "评论删除失败！");
        }
        return result;
    }
}
