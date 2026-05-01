// package com.microservice.common.call.feign;

// import com.microservice.common.call.annotation.RpcInterface;
// import com.microservice.common.core.constant.CommonCoreConstants;
// import feign.*;
// import feign.codec.Decoder;
// import feign.codec.Encoder;
// import feign.codec.ErrorDecoder;
// import feign.okhttp.OkHttpClient;
// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.beans.factory.ObjectProvider;
// import org.springframework.cloud.client.ServiceInstance;
// import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
// import org.springframework.cloud.openfeign.FeignCircuitBreaker;
// import org.springframework.cloud.openfeign.FeignClientProperties;

// import java.net.URI;
// import java.util.List;
// import java.util.Objects;
// import java.util.concurrent.TimeUnit;

/**
 * Feign 代理工厂
 * 动态为 Rpc 接口创建 Feign 代理实例
 * 集成 Spring Cloud LoadBalancer 实现服务发现和负载均衡
 *
 * @author takeEasy9
 * @version 1.0.0
 * @description Feign代理工厂
 * @createDate 2026/3/18 09:46
 * @since 1.0.0
 */
// public class FeignProxyFactory {

//     private static final Logger log = LoggerFactory.getLogger(FeignProxyFactory.class);

//     private final ObjectProvider<Encoder> encoder;
//     private final ObjectProvider<Decoder> decoder;
//     private final ObjectProvider<feign.Logger> feignLogger;
//     private final ObjectProvider<feign.Logger.Level> feignLoggerLevel;
//     private final ObjectProvider<ErrorDecoder> errorDecoder;
//     private final ObjectProvider<List<RequestInterceptor>> requestInterceptors;
//     private final ObjectProvider<LoadBalancerClient> loadBalancerClient;
//     private final FeignClientProperties feignClientProperties;

//     public FeignProxyFactory() {
//         // Spring会自动注入依赖
//         this.encoder = null;
//         this.decoder = null;
//         this.feignLogger = null;
//         this.feignLoggerLevel = null;
//         this.errorDecoder = null;
//         this.requestInterceptors = null;
//         this.loadBalancerClient = null;
//         this.feignClientProperties = null;
//     }

//     public FeignProxyFactory(
//             ObjectProvider<Encoder> encoder,
//             ObjectProvider<Decoder> decoder,
//             ObjectProvider<feign.Logger> feignLogger,
//             ObjectProvider<feign.Logger.Level> feignLoggerLevel,
//             ObjectProvider<ErrorDecoder> errorDecoder,
//             ObjectProvider<List<RequestInterceptor>> requestInterceptors,
//             ObjectProvider<LoadBalancerClient> loadBalancerClient,
//             FeignClientProperties feignClientProperties) {
//         this.encoder = encoder;
//         this.decoder = decoder;
//         this.feignLogger = feignLogger;
//         this.feignLoggerLevel = feignLoggerLevel;
//         this.errorDecoder = errorDecoder;
//         this.requestInterceptors = requestInterceptors;
//         this.loadBalancerClient = loadBalancerClient;
//         this.feignClientProperties = feignClientProperties;
//     }

//     /**
//      * 创建 Feign 代理
//      *
//      * @param rpcInterface Rpc接口
//      * @param serviceName 服务名称
//      * @param annotation @RpcInterface注解
//      * @return Feign代理实例
//      */
//     public <T> T createProxy(Class<T> rpcInterface, String serviceName, RpcInterface annotation) {
//         FeignCircuitBreaker.Builder builder = FeignCircuitBreaker.builder();

//         // 配置Encoder
//         if (encoder != null && encoder.getIfAvailable() != null) {
//             builder.encoder(encoder.getIfAvailable());
//         } else {
//             builder.encoder(new Encoder.Default());
//         }

//         // 配置Decoder
//         if (decoder != null && decoder.getIfAvailable() != null) {
//             builder.decoder(decoder.getIfAvailable());
//         } else {
//             builder.decoder(new Decoder.Default());
//         }

//         // 配置日志
//         feign.Logger logger = feignLogger != null ? feignLogger.getIfAvailable() : null;
//         if (logger != null) {
//             builder.logger(logger);
//         }
//         feign.Logger.Level level = feignLoggerLevel != null ? feignLoggerLevel.getIfAvailable() : null;
//         if (level != null) {
//             builder.logLevel(level);
//         }

//         // 配置错误解码器
//         ErrorDecoder errorDecoder = this.errorDecoder != null ? this.errorDecoder.getIfAvailable() : null;
//         builder.errorDecoder(Objects.requireNonNullElseGet(errorDecoder, ErrorDecoder.Default::new));

//         // 原因：原生 Feign.Builder 不支持 fallback 方法。
//         // 建议：降级逻辑应由调用方通过 Try-Catch 或结合 Sentinel/Resilience4j 在外部处理。
//         if (annotation.fallbackEnabled() && annotation.fallback() != void.class) {
//             log.warn("Rpc 接口 [{}] 配置了 fallback，但当前动态代理模式不支持内置 fallback。" +
//                     "请在调用层自行处理异常或集成熔断框架。", rpcInterface.getName());
//         }

//         // 添加请求拦截器
//         if (requestInterceptors != null) {
//             List<RequestInterceptor> interceptors = requestInterceptors.getIfAvailable();
//             if (interceptors != null && !interceptors.isEmpty()) {
//                 interceptors.forEach(builder::requestInterceptor);
//             }
//         }

//         // 使用OkHttp客户端
//         builder.client(new OkHttpClient(new okhttp3.OkHttpClient.Builder().build()));

//         // 读取超时配置（支持从配置文件读取）
//         int connectTimeoutMillis = CommonCoreConstants.DEFAULT_CONNECT_TIMEOUT_MS;
//         int readTimeoutMillis = CommonCoreConstants.DEFAULT_READ_TIMEOUT_MS;
//         if (feignClientProperties != null && feignClientProperties.getConfig() != null) {
//             FeignClientProperties.FeignClientConfiguration config =
//                     feignClientProperties.getConfig().get(serviceName);
//             if (config != null) {
//                 if (config.getConnectTimeout() != null) {
//                     connectTimeoutMillis = config.getConnectTimeout();
//                 }
//                 if (config.getReadTimeout() != null) {
//                     readTimeoutMillis = config.getReadTimeout();
//                 }
//             } else {
//                 // 如果没有服务特定配置，读取默认配置
//                 FeignClientProperties.FeignClientConfiguration defaultConfig =
//                         feignClientProperties.getConfig().get("default");
//                 if (defaultConfig != null) {
//                     if (defaultConfig.getConnectTimeout() != null) {
//                         connectTimeoutMillis = defaultConfig.getConnectTimeout();
//                     }
//                     if (defaultConfig.getReadTimeout() != null) {
//                         readTimeoutMillis = defaultConfig.getReadTimeout();
//                     }
//                 }
//             }
//         }

//         // 新版Feign Options构造方法（兼容最新Feign版本）
//         builder.options(new Request.Options(connectTimeoutMillis, TimeUnit.MILLISECONDS,
//                 readTimeoutMillis, TimeUnit.MILLISECONDS, true));

//         // 构建目标URL，使用LoadBalancerClient进行负载均衡
//         String targetUrl = buildTargetUrl(serviceName);

//         // 创建代理
//         T proxy = builder.target(rpcInterface, targetUrl);
//         log.info("成功创建 Feign 代理，接口: [{}]，服务名称: [{}]，目标URL: [{}]，连接超时: {}ms，读取超时: {}ms，fallback: {}",
//                 rpcInterface.getName(), serviceName, targetUrl, connectTimeoutMillis, readTimeoutMillis,
//                 annotation.fallbackEnabled() ? annotation.fallback().getName() : "disabled");

//         return proxy;
//     }

//     /**
//      * 构建目标URL
//      * 使用 LoadBalancerClient 选择服务实例（Spring Cloud 推荐方式）
//      * 如果没有负载均衡配置，则返回默认URL让注册中心解析
//      */
//     private String buildTargetUrl(String serviceName) {
//         // 如果没有注入 LoadBalancerClient，使用默认格式，让Nacos等自行处理
//         if (loadBalancerClient == null || loadBalancerClient.getIfAvailable() == null) {
//             return CommonCoreConstants.HTTP_SCHEME + serviceName;
//         }

//         // 使用 Spring Cloud 官方推荐的 LoadBalancerClient 选择服务实例
//         LoadBalancerClient client = loadBalancerClient.getIfAvailable();
//         ServiceInstance instance = client.choose(serviceName);

//         // 构建完整URL
//         URI uri = instance.getUri();
//         String url = uri.toString();
//         if (!url.endsWith(CommonCoreConstants.PATH_SEPARATOR)) {
//             url += CommonCoreConstants.PATH_SEPARATOR;
//         }
//         log.debug("负载均衡选择服务实例: {} -> {}", serviceName, url);
//         return url;
//     }
// }
