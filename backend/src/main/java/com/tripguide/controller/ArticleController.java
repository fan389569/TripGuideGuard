package com.tripguide.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tripguide.dto.ArticleDTO;
import com.tripguide.dto.Result;
import com.tripguide.entity.Article;
import com.tripguide.entity.User;
import com.tripguide.service.ArticleService;
import com.tripguide.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/api/article")
public class ArticleController {

    @Resource
    private ArticleService articleService;
    @Resource
    private UserService userService;

    @PostMapping("/publish")
    public Result<?> publish(@RequestBody ArticleDTO dto) {
        articleService.publish(dto);
        return Result.ok();
    }

    @GetMapping("/list")
    public Result<Page<Article>> list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword) {
        return Result.ok(articleService.pageApproved(pageNum, pageSize, keyword));
    }

    @GetMapping("/detail/{id}")
    public Result<Article> detail(@PathVariable Long id) {
        Article article = articleService.getById(id);
        if (article == null) {
            return Result.error("文章不存在");
        }
        article.setViewCount(article.getViewCount() + 1);
        articleService.updateById(article);
        return Result.ok(article);
    }

    @GetMapping("/my")
    public Result<Page<Article>> myArticles(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        User user = userService.getCurrentUser();
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<Article>()
                .eq(Article::getUserId, user.getId())
                .orderByDesc(Article::getCreateTime);
        return Result.ok(articleService.page(new Page<>(pageNum, pageSize), wrapper));
    }
}
