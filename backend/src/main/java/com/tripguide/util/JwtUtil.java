package com.tripguide.util;

import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTUtil;
import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {
    private static final String KEY = "trip-guide-guard-secret-key-2024";

    public String createToken(Long userId, String username, String role) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("userId", userId);
        payload.put("username", username);
        payload.put("role", role);
        payload.put("exp", System.currentTimeMillis() + 24 * 60 * 60 * 1000);
        return JWTUtil.createToken(payload, KEY.getBytes());
    }

    public boolean verify(String token) {
        try {
            return JWTUtil.verify(token, KEY.getBytes());
        } catch (Exception e) {
            return false;
        }
    }

    public Long getUserId(String token) {
        JWT jwt = JWTUtil.parseToken(token);
        return Long.valueOf(jwt.getPayload("userId").toString());
    }

    public String getUsername(String token) {
        JWT jwt = JWTUtil.parseToken(token);
        return jwt.getPayload("username").toString();
    }

    public String getRole(String token) {
        JWT jwt = JWTUtil.parseToken(token);
        return jwt.getPayload("role").toString();
    }
}
