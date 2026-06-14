package com.emarket.dto;

/**
 * 登录响应 DTO —— 登录成功后返回给前端的用户凭证信息
 *
 * 包含 JWT Token 及用户基本信息, 前端保存后用于后续认证请求
 */
public class LoginResponse {
    /** JWT 认证令牌, 后续请求需在 Authorization 头中携带 */
    private String token;
    /** 用户ID */
    private Long userId;
    /** 登录用户名 */
    private String username;
    /** 用户昵称 */
    private String nickname;

    public LoginResponse() {}

    /**
     * 全参构造器
     * @param token    JWT令牌
     * @param userId   用户ID
     * @param username 用户名
     * @param nickname 昵称
     */
    public LoginResponse(String token, Long userId, String username, String nickname) {
        this.token = token;
        this.userId = userId;
        this.username = username;
        this.nickname = nickname;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
}
