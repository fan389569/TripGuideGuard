package com.tripguide.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tripguide.dto.Result;
import com.tripguide.entity.Article;
import com.tripguide.service.ArticleService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Resource
    private ArticleService articleService;

    @GetMapping("/articles/pending")
    public Result<Page<Article>> pendingArticles(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        return Result.ok(articleService.pagePending(pageNum, pageSize));
    }

    @PostMapping("/articles/approve/{id}")
    public Result<?> approve(@PathVariable Long id) {
        try {
            articleService.approve(id);
            return Result.ok();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/articles/reject/{id}")
    public Result<?> reject(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            articleService.reject(id, body.get("reason"));
            return Result.ok();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
