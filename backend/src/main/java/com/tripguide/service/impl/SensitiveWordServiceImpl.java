package com.tripguide.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.tripguide.entity.SensitiveWord;
import com.tripguide.mapper.SensitiveWordMapper;
import com.tripguide.service.SensitiveWordService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SensitiveWordServiceImpl extends ServiceImpl<SensitiveWordMapper, SensitiveWord> implements SensitiveWordService {

    @Override
    public boolean containsSensitiveWord(String text) {
        if (text == null) return false;
        List<SensitiveWord> words = list();
        return words.stream().anyMatch(w -> text.contains(w.getWord()));
    }
}
