package com.emarket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * E-Market 电商平台 —— SpringBoot 应用入口
 *
 * @SpringBootApplication 组合了 @Configuration, @EnableAutoConfiguration, @ComponentScan
 *         自动配置并扫描当前包及其子包下的所有组件
 */
@SpringBootApplication
public class EmarketApplication {

    /**
     * 应用主入口方法
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(EmarketApplication.class, args);
    }
}
