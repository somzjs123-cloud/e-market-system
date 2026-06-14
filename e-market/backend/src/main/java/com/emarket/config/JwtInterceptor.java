package com.emarket.config;

import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTUtil;
import com.emarket.exception.BusinessException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.nio.charset.StandardCharsets;

/**
 * JWT 认证拦截器 —— 对 /api/** 路径进行身份验证
 *
 * 拦截逻辑:
 *   1. OPTIONS 预检请求直接放行 (CORS)
 *   2. /api/auth/ 和 /h2-console 路径放行 (登录注册不需要认证)
 *   3. 从请求头 Authorization 中提取 Bearer Token
 *   4. 使用 JWT 密钥验证 Token 有效性
 *   5. 验证通过后将 userId 存入 request 属性, 供 Controller 使用
 *
 * 详见 WebConfig 中的拦截器注册配置
 */
@Component
public class JwtInterceptor implements HandlerInterceptor {

    /** JWT 签名密钥, 从配置文件注入 */
    @Value("${jwt.secret}")
    private String jwtSecret;

    /**
     * 请求前拦截处理 —— 在 Controller 方法执行前调用
     * @return true 放行, 抛 BusinessException 则拦截
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 1. 放行 OPTIONS 预检请求 (浏览器CORS跨域时会先发一个OPTIONS探测)
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 2. 放行认证相关接口和 H2 数据库控制台
        String path = request.getRequestURI();
        if (path.startsWith("/api/auth/") || path.startsWith("/h2-console")) {
            return true;
        }

        // 3. 从请求头获取 Token, 兼容 "Bearer xxx" 格式
        String token = request.getHeader("Authorization");
        if (token == null || token.isEmpty()) {
            throw new BusinessException(401, "未登录或Token已过期");
        }

        if (token.startsWith("Bearer ")) {
            token = token.substring(7); // 去掉 "Bearer " 前缀
        }

        try {
            // 4. 解析并验证 JWT Token
            JWT jwt = JWTUtil.parseToken(token);
            if (!jwt.setKey(jwtSecret.getBytes(StandardCharsets.UTF_8)).verify()) {
                throw new BusinessException(401, "Token验证失败");
            }
            // 5. 从 JWT payload 中提取 userId, 存入 request 属性供后续使用
            Long userId = Long.parseLong(jwt.getPayload("userId").toString());
            request.setAttribute("userId", userId);
        } catch (BusinessException e) {
            throw e; // 业务异常直接重新抛出
        } catch (Exception e) {
            throw new BusinessException(401, "Token验证失败"); // 解析失败统一为401
        }
        return true;
    }
}
