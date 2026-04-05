package com.microservice.user.auth.center;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description 统一用户认证中心启动类
 * @createDate 2026/4/4 9:42
 * @since 1.0.0
 */
@SpringBootApplication
@EnableTransactionManagement
@EnableAsync
@EnableAspectJAutoProxy(exposeProxy = true)
@EnableFeignClients
public class UserAuthCenterApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserAuthCenterApplication.class, args);
    }
}
