package com.microservice.common.call.annotation;

import java.lang.annotation.*;

/**
 * 服务调用方注入标记，模仿 Dubbo @RpcReference
 * 用于标记需要注入远程服务代理的字段
 *
 * @author takeEasy9
 * @version 1.0.0
 * @description 远程服务注入标记
 * @createDate 2026/3/16 21:15
 * @since 1.0.0
 */
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RpcReference {

    /**
     * 服务名称
     */
    String serviceName() default "";

    /**
     * 服务分组
     */
    String group() default "";

    /**
     * 服务版本
     */
    String version() default "";

    /**
     * 超时时间（毫秒）
     */
    int timeout() default 10000;

    /**
     * 重试次数
     */
    int retries() default 3;
}
