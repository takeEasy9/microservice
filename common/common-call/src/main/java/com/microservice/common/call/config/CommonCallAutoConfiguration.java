package com.microservice.common.call.config;

// import com.microservice.common.call.interceptor.FeignRequestLogInterceptor;
// import feign.Logger;
// import feign.RequestInterceptor;
// import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
// import org.springframework.cloud.openfeign.EnableFeignClients;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.ComponentScan;
// import org.springframework.context.annotation.Configuration;

/**
 * common-call 自动配置类
 *
 * @author takeEasy9
 * @version 1.0.0
 * @description 公共调用模块自动配置
 * @createDate 2026/3/16 21:18
 * @since 1.0.0
 */
// @Configuration
// @ComponentScan(basePackageClasses = CommonCallAutoConfiguration.class)
// @EnableFeignClients(basePackages = "com.microservice")
public class CommonCallAutoConfiguration {

    // /**
    //  * 请求日志拦截器
    //  * 统一打印请求参数
    //  */
    // @Bean
    // public RequestInterceptor feignRequestLogInterceptor() {
    //     return new FeignRequestLogInterceptor();
    // }

    // /**
    //  * Feign 日志级别配置，开发环境打开 full 日志方便调试
    //  */
    // @Bean
    // @ConditionalOnProperty(prefix = "common.call.feign", name = "log-level", havingValue = "full", matchIfMissing = false)
    // public Logger.Level feignLoggerLevel() {
    //     return Logger.Level.FULL;
    // }

    // /**
    //  * 默认日志级别
    //  */
    // @Bean
    // @ConditionalOnProperty(prefix = "common.call.feign", name = "log-level", havingValue = "basic", matchIfMissing = true)
    // public Logger.Level feignLoggerLevelDefault() {
    //     return Logger.Level.BASIC;
    // }
}
