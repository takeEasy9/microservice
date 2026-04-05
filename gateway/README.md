# gateway 模块

## 模块描述

gateway 是一个预留的微服务网关模块，用于为微服务架构提供统一的入口和路由管理。当前模块处于初始状态，后续将根据业务需求集成具体的网关实现。

## 功能特性

- 预留模块结构，为后续网关功能做准备
- 基础的 Java 项目配置
- 集成 JUnit 5 测试框架

## 依赖关系

### 核心依赖

| 依赖项 | 版本 | 用途 |
|-------|------|------|
| junit-jupiter | 5.10.0 | 单元测试框架 |

## 未来规划

- 集成 Spring Cloud Gateway 或 Zuul 等网关技术
- 提供请求路由和负载均衡功能
- 支持服务发现和动态路由
- 集成认证和授权机制
- 提供请求限流和熔断功能
- 支持跨域请求处理

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':gateway')
}
```

### 未来使用示例

#### 路由配置示例

```yaml
spring:
  cloud:
    gateway:
      routes:
        - id: user-service
          uri: lb://user-service
          predicates:
            - Path=/api/users/**
          filters:
            - StripPrefix=2
        - id: product-service
          uri: lb://product-service
          predicates:
            - Path=/api/products/**
          filters:
            - StripPrefix=2
```

#### 网关启动类示例

```java
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
    
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("user-service", r -> r.path("/api/users/**")
                .uri("lb://user-service"))
            .route("product-service", r -> r.path("/api/products/**")
                .uri("lb://product-service"))
            .build();
    }
}
```

## 测试

模块使用 JUnit 5 进行测试，测试配置使用标准配置。

## 注意事项

- 模块目前处于初始状态，尚未实现具体的网关功能
- 后续将根据业务需求添加具体的网关依赖和实现
- 建议在使用前先确认模块的实现状态

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5