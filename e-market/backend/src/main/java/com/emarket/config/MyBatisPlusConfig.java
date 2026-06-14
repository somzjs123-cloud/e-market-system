package com.emarket.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis-Plus 配置类
 *
 * 主要配置:
 *   1. 分页插件 PaginationInnerInterceptor —— 自动拦截分页查询,
 *      配合 Page<T> 对象实现物理分页
 *   2. 数据库类型设置为 H2 (开发环境), 生产环境切换到 MySQL 时改 DbType.MYSQL
 */
@Configuration
public class MyBatisPlusConfig {

    /**
     * 注册 MyBatis-Plus 核心拦截器
     * 添加分页内部拦截器, 指定数据库类型为 H2 (兼容 MySQL 方言模式)
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 分页插件: 自动在 SQL 末尾追加 LIMIT 子句实现物理分页
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.H2));
        return interceptor;
    }
}
