package com.emarket.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC 配置类 —— 配置 CORS 跨域和拦截器
 *
 * CORS 配置:
 *   允许所有来源("*")访问, 支持 GET/POST/PUT/DELETE/OPTIONS 方法,
 *   允许携带认证信息 (credentials), 预检缓存 1 小时
 *
 * 拦截器配置:
 *   JwtInterceptor 拦截 /api/** 请求,
 *   但排除登录注册 (/api/auth/**)、商品查询、H2 控制台等公开接口
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final JwtInterceptor jwtInterceptor;

    /**
     * 构造器注入 JwtInterceptor
     */
    public WebConfig(JwtInterceptor jwtInterceptor) {
        this.jwtInterceptor = jwtInterceptor;
    }

    /**
     * 配置 CORS 跨域访问规则
     * 由于前后端分离开发 (Vite 端口3000, SpringBoot端口8080), 必须配置跨域
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")                    // 允许所有路径
                .allowedOriginPatterns("*")           // 允许所有域名来源
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 允许的方法
                .allowedHeaders("*")                  // 允许所有请求头
                .allowCredentials(true)               // 允许携带 Cookie/Token
                .maxAge(3600);                        // 预检请求缓存秒数
    }

    /**
     * 注册 JWT 认证拦截器
     * 拦截 /api/** 的所有请求, 但排除以下公开路径:
     *   /api/auth/**        — 登录/注册接口
     *   /api/products/query  — 商品列表查询
     *   /api/products/*     — 商品详情查询
     *   /h2-console/**       — H2 数据库管理控制台
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/auth/**", "/api/products/query", "/api/products/*")
                .excludePathPatterns("/h2-console/**");
    }
}
