package com.tripguide.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.tripguide.entity.SensitiveWord;

public interface SensitiveWordService extends IService<SensitiveWord> {
    boolean containsSensitiveWord(String text);
}
