package com.tripguide.controller;

import com.tripguide.dto.LoginDTO;
import com.tripguide.dto.RegisterDTO;
import com.tripguide.dto.Result;
import com.tripguide.entity.User;
import com.tripguide.service.UserService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Resource
    private UserService userService;

    @PostMapping("/login")
    public Result<?> login(@RequestBody LoginDTO dto) {
        try {
            return Result.ok(userService.login(dto));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/register")
    public Result<?> register(@RequestBody RegisterDTO dto) {
        try {
            userService.register(dto);
            return Result.ok();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/info")
    public Result<User> info() {
        return Result.ok(userService.getCurrentUser());
    }
}
