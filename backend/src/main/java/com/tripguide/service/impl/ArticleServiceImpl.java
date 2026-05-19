package com.tripguide.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tripguide.dto.ArticleDTO;
import com.tripguide.entity.Article;
import com.tripguide.entity.User;
import com.tripguide.mapper.ArticleMapper;
import com.tripguide.service.ArticleService;
import com.tripguide.service.SensitiveWordService;
import com.tripguide.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;

@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements ArticleService {

    @Resource
    private UserService userService;
    @Resource
    private SensitiveWordService sensitiveWordService;

    @Override
    public void publish(ArticleDTO dto) {
        User user = userService.getCurrentUser();
        // 敏感词检测
        String fullText = dto.getTitle() + " " + dto.getContent();
        if (sensitiveWordService.containsSensitiveWord(fullText)) {
            throw new RuntimeException("内容包含敏感词，请修改后重试");
        }
        Article article = new Article();
        article.setTitle(dto.getTitle());
        article.setContent(dto.getContent());
        article.setSummary(dto.getSummary());
        article.setCoverImage(dto.getCoverImage());
        article.setUserId(user.getId());
        article.setStatus("PENDING");
        article.setViewCount(0);
        save(article);
    }

    @Override
    public Page<Article> pageApproved(int pageNum, int pageSize, String keyword) {
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<Article>()
                .eq(Article::getStatus, "APPROVED");
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Article::getTitle, keyword);
        }
        wrapper.orderByDesc(Article::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public Page<Article> pagePending(int pageNum, int pageSize) {
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<Article>()
                .eq(Article::getStatus, "PENDING")
                .orderByDesc(Article::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public void approve(Long id) {
        Article article = getById(id);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        article.setStatus("APPROVED");
        updateById(article);
    }

    @Override
    public void reject(Long id, String reason) {
        Article article = getById(id);
        if (article == null) {
            throw new RuntimeException("文章不存在");
        }
        article.setStatus("REJECTED");
        article.setRejectReason(reason);
        updateById(article);
    }
}
