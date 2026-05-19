package com.tripguide.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.tripguide.dto.ArticleDTO;
import com.tripguide.entity.Article;

public interface ArticleService extends IService<Article> {
    void publish(ArticleDTO dto);
    Page<Article> pageApproved(int pageNum, int pageSize, String keyword);
    Page<Article> pagePending(int pageNum, int pageSize);
    void approve(Long id);
    void reject(Long id, String reason);
}
