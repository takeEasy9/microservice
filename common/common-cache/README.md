# common-cache 模块

## 模块描述

common-cache 是一个提供缓存功能的通用模块，基于 Redis 和 Caffeine 实现，为微服务架构提供高效的缓存支持。

## 功能特性

- 基于 Redis 的分布式缓存支持
- 基于 Caffeine 的本地缓存支持
- 集成 Spring Boot 缓存抽象
- 提供连接池管理
- 支持测试环境配置

## 依赖关系

### 核心依赖

| 依赖项                            | 版本     | 用途          |
|--------------------------------|--------|-------------|
| common-core                    | 项目内    | 基础工具类       |
| common-spring                  | 项目内    | Spring 基础配置 |
| spring-boot-starter-data-redis | BOM 管理 | Redis 支持    |
| commons-pool2                  | BOM 管理 | 连接池         |
| caffeine                       | 版本管理   | 本地缓存        |

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-cache')
}
```

### 配置示例

在 application.yaml 中配置 Redis 连接：

```yaml
spring:
  redis:
    host: localhost
    port: 6379
    password: 
    lettuce:
      pool:
        max-active: 8
        max-wait: -1
        max-idle: 8
        min-idle: 0
```

### 缓存使用示例

```java
import org.springframework.cache.annotation.Cacheable;

@Service
public class UserService {
    
    @Cacheable(value = "users", key = "#id")
    public User getUserById(Long id) {
        // 从数据库获取用户信息
        return userRepository.findById(id).orElse(null);
    }
}
```

## 测试

模块使用 JUnit 5 进行测试，测试配置使用 test 环境。

## 注意事项

- 确保 Redis 服务正常运行
- 合理配置连接池参数以优化性能
- 根据业务需求选择合适的缓存策略

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5