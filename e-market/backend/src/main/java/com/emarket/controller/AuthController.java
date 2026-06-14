package com.emarket.controller;

import com.emarket.common.Result;
import com.emarket.dto.LoginRequest;
import com.emarket.dto.LoginResponse;
import com.emarket.entity.User;
import com.emarket.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器 —— 处理登录和注册请求
 *
 * 路径: /api/auth
 *   登录: POST /api/auth/login  (公开)
 *   注册: POST /api/auth/register (公开)
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    /** 构造器注入 UserService */
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 用户登录
     * POST /api/auth/login
     *
     * @param request 包含 username 和 password 的请求体
     * @return LoginResponse (token + 用户信息)
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = userService.login(request);
        return Result.success(response);
    }

    /**
     * 用户注册
     * POST /api/auth/register
     *
     * @param user 包含 username, password, nickname 等字段的用户对象
     * @return 注册成功的用户信息 (密码字段置空后返回)
     */
    @PostMapping("/register")
    public Result<User> register(@Valid @RequestBody User user) {
        User registered = userService.register(user);
        registered.setPassword(null); // 安全处理: 不返回密码
        return Result.success(registered);
    }
}
