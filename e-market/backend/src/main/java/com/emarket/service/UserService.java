package com.emarket.service;

import com.emarket.dto.LoginRequest;
import com.emarket.dto.LoginResponse;
import com.emarket.entity.User;

/**
 * 用户服务接口 —— 定义用户认证与用户管理的业务操作
 *
 * 核心功能:
 *   login()    — 用户名密码登录, 返回 JWT Token
 *   register() — 用户注册 (MD5加密存储密码)
 *   getById()  — 根据ID查询用户
 */
public interface UserService {
    /** 用户登录, 校验用户名密码并生成 JWT Token */
    LoginResponse login(LoginRequest request);

    /** 用户注册, 密码使用 MD5 加密后存储 */
    User register(User user);

    /** 根据ID查询用户信息 */
    User getById(Long id);
}
