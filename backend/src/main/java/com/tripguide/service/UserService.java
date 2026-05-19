package com.tripguide.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.tripguide.dto.LoginDTO;
import com.tripguide.dto.RegisterDTO;
import com.tripguide.entity.User;
import java.util.Map;

public interface UserService extends IService<User> {
    Map<String, Object> login(LoginDTO dto);
    void register(RegisterDTO dto);
    User getCurrentUser();
}
