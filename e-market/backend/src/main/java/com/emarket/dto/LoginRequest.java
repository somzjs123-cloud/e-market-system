package com.emarket.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * 登录请求 DTO —— 接收前端提交的登录表单
 *
 * 包含 @NotBlank 校验注解, 由 Controller 的 @Valid 触发校验,
 * 校验失败时由 GlobalExceptionHandler.handleValidationException 统一处理
 */
public class LoginRequest {
    /** 用户名, 不能为空 */
    @NotBlank(message = "用户名不能为空")
    private String username;
    /** 密码, 不能为空 */
    @NotBlank(message = "密码不能为空")
    private String password;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
