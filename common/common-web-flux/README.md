# common-web-flux 模块

## 模块描述

common-web-flux 是一个提供基于 WebFlux 的响应式 Web 功能的通用模块，为微服务架构提供非阻塞、响应式的 Web 支持。

## 功能特性

- 基于 Spring WebFlux 的响应式 Web 框架
- 支持异步非阻塞编程模型
- 集成 common-web-core 的基础功能
- 支持测试环境配置
- 提供响应式 RESTful API 开发能力

## 依赖关系

### 核心依赖

| 依赖项                         | 版本     | 用途           |
|-----------------------------|--------|--------------|
| common-web-core             | 项目内    | Web 核心功能     |
| spring-boot-starter-webflux | BOM 管理 | WebFlux 核心依赖 |

### 测试依赖

| 依赖项             | 版本  | 用途           |
|-----------------|-----|--------------|
| common-web-core | 项目内 | Web 核心功能测试支持 |

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-web-flux')
}
```

### 响应式控制器示例

```java
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class UserController {
    
    @GetMapping("/users/{id}")
    public Mono<User> getUserById(@PathVariable Long id) {
        // 模拟响应式数据获取
        return Mono.just(new User(id, "John Doe", "john@example.com"));
    }
    
    @GetMapping("/users")
    public Flux<User> getAllUsers() {
        // 模拟响应式数据获取
        return Flux.just(
            new User(1L, "John Doe", "john@example.com"),
            new User(2L, "Jane Smith", "jane@example.com")
        );
    }
}
```

### 响应式服务示例

```java
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class UserService {
    
    public Mono<User> findById(Long id) {
        // 模拟异步操作
        return Mono.fromCallable(() -> {
            // 模拟数据库查询
            Thread.sleep(100);
            return new User(id, "John Doe", "john@example.com");
        }).subscribeOn(Schedulers.boundedElastic());
    }
}
```

### 配置示例

在 application.yaml 中配置 WebFlux：

```yaml
spring:
  webflux:
    base-path: /api
  codec:
    max-in-memory-size: 10MB
```

## 测试

模块使用 JUnit 5 进行测试，测试配置使用 test 环境。

## 注意事项

- 确保使用响应式编程模型，充分利用 WebFlux 的非阻塞特性
- 注意与阻塞式代码的集成，避免阻塞事件循环
- 合理配置内存大小，避免内存溢出
- 考虑使用响应式数据库驱动以获得最佳性能

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5