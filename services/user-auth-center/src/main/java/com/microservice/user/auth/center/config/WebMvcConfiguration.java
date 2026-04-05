package com.microservice.user.auth.center.config;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description web mvc 配置
 * @createDate 2024/10/2 22:34
 * @since 1.0.0
 */
@Configuration
public class WebMvcConfiguration implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**") // 仅对API路径启用CORS
                .allowedOrigins("*") // 允许所有来源
                .allowedHeaders("*") // 允许所有请求头
                .allowedMethods("GET", "POST", "PUT", "DELETE") // 限制允许的方法
                .exposedHeaders("Authorization")// 限制允许的请求头
                .maxAge(3600L);
    }
}
