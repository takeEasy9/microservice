package com.microservice.common.call.annotation;

import java.lang.annotation.*;

/**
 * 模仿 Dubbo 的 @RpcReference / @Service 注解
 * 用于标记这是一个远程服务接口，会被自动扫描生成 Feign 代理
 *
 * @author takeEasy9
 * @version 1.0.0
 * @description 远程服务接口标记注解
 * @createDate 2026/3/16 21:13
 * @since 1.0.0
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RpcInterface {

    /**
     * 服务名称，对应注册中心中的服务名
     * 如果为空，默认使用接口全限定名
     */
    String serviceName() default "";

    /**
     * 服务分组，用于区分同接口不同版本
     */
    String group() default "";

    /**
     * 服务版本
     */
    String version() default "";

    /**
     * 是否开启 fallback 降级
     */
    boolean fallbackEnabled() default false;

    /**
     * 降级实现类
     */
    Class<?> fallback() default void.class;
}
