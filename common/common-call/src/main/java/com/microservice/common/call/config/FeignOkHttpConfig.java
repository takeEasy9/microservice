package com.microservice.common.call.config;

// import feign.Client;
// import feign.okhttp.OkHttpClient;
// import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
// import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;

// import java.util.concurrent.TimeUnit;

/**
 * Feign 使用 OkHttp 连接池配置
 * 提升远程调用性能，复用连接
 *
 * @author takeEasy9
 * @version 1.0.0
 * @description Feign OkHttp 配置
 * @createDate 2026/3/16 21:17
 * @since 1.0.0
 */
// @Configuration
// @ConditionalOnClass(OkHttpClient.class)
// public class FeignOkHttpConfig {

//     @Bean
//     @ConditionalOnMissingBean
//     public Client feignClient() {
//         okhttp3.OkHttpClient okHttpClient = new okhttp3.OkHttpClient.Builder()
//                 // 连接超时
//                 .connectTimeout(10, TimeUnit.SECONDS)
//                 // 读超时
//                 .readTimeout(60, TimeUnit.SECONDS)
//                 // 写超时
//                 .writeTimeout(60, TimeUnit.SECONDS)
//                 // 连接池配置
//                 .connectionPool(new okhttp3.ConnectionPool(10, 5, TimeUnit.MINUTES))
//                 // 允许重试
//                 .retryOnConnectionFailure(true)
//                 .build();
//         return new OkHttpClient(okHttpClient);
//     }
// }
