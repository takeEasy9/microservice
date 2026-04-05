# common-call 模块

## 模块描述

common-call 是一个提供远程服务调用功能的通用模块，基于 Spring Cloud OpenFeign 实现，为微服务架构提供高效、声明式的服务间通信能力。

## 功能特性

- 基于 OpenFeign 的声明式 HTTP 客户端
- 集成 OkHttp 连接池，提升性能
- 支持服务发现和负载均衡
- 集成日志功能
- 支持测试环境配置

## 依赖关系

### 核心依赖

| 依赖项                            | 版本     | 用途             |
|--------------------------------|--------|----------------|
| common-core                    | 项目内    | 基础工具类          |
| common-log                     | 项目内    | 日志功能           |
| common-spring                  | 项目内    | Spring 基础配置    |
| common-web-core                | 项目内    | Web 核心功能（仅编译时） |
| spring-cloud-starter-openfeign | BOM 管理 | Feign 核心依赖     |
| feign.okhttp                   | 版本管理   | OkHttp 连接池     |

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-call')
}
```

### 启用 Feign

在 Spring Boot 应用主类上添加注解：

```java
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

### 定义 Feign 客户端

```java
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service")
public interface UserServiceClient {
    
    @GetMapping("/users/{id}")
    User getUserById(@PathVariable("id") Long id);
}
```

### 使用 Feign 客户端

```java
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    
    @Autowired
    private UserServiceClient userServiceClient;
    
    public User getUserById(Long id) {
        return userServiceClient.getUserById(id);
    }
}
```

## 测试

模块使用 JUnit 5 进行测试，测试配置使用 test 环境。

## 注意事项

- 确保服务注册中心正常运行
- 合理配置 OkHttp 连接池参数以优化性能
- 为 Feign 客户端添加适当的超时和重试机制
- 考虑添加断路器以提高系统稳定性

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5