package com.microservice.common.call.annotation;

import com.microservice.common.call.processor.RpcInterfaceScannerRegistrar;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

/**
 * 开启 Rpc 调用自动扫描
 * 在启动类上添加此注解，指定要扫描的 Rpc 接口包路径
 * <p>
 * 使用示例：
 * <pre>
 * {@code @SpringBootApplication}
 * {@code @EnableRpcCall}(basePackages = "com.microservice.api")
 * public class OrderServiceApplication {
 *     public static void main(String[] args) {
 *         SpringApplication.run(OrderServiceApplication.class, args);
 *     }
 * }
 * </pre>
 *
 * @author takeEasy9
 * @version 1.0.0
 * @description 开启Rpc调用自动扫描
 * @createDate 2026/3/18 09:46
 * @since 1.0.0
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(RpcInterfaceScannerRegistrar.class)
public @interface EnableRpcCall {

    /**
     * 需要扫描的 Rpc 接口包路径
     * 如果不指定，默认扫描当前注解所在类的包及其子包
     */
    String[] basePackages() default {};
}
