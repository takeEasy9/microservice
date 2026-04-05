# common-web-mvc 模块

## 模块描述

common-web-mvc 是一个提供基于 Spring MVC 的 Web 功能的通用模块，为微服务架构提供传统的同步阻塞式 Web 支持。

## 功能特性

- 基于 Spring MVC 的 Web 框架
- 支持同步阻塞式编程模型
- 集成 common-web-core 的基础功能
- 支持测试环境配置
- 提供 RESTful API 开发能力
- 集成 WebTestClient 用于测试

## 依赖关系

### 核心依赖

| 依赖项                     | 版本     | 用途              |
|-------------------------|--------|-----------------|
| common-web-core         | 项目内    | Web 核心功能        |
| spring-boot-starter-web | BOM 管理 | Spring MVC 核心依赖 |

### 测试依赖

| 依赖项                         | 版本     | 用途                |
|-----------------------------|--------|-------------------|
| common-web-core             | 项目内    | Web 核心功能测试支持      |
| spring-boot-starter-webflux | BOM 管理 | 仅用于 WebTestClient |

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-web-mvc')
}
```

### 控制器示例

```java
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    
    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id) {
        // 同步获取用户信息
        return userService.findById(id);
    }
    
    @GetMapping("/users")
    public List<User> getAllUsers() {
        // 同步获取所有用户
        return userService.findAll();
    }
}
```

### 服务层示例

```java
import org.springframework.stereotype.Service;

@Service
public class UserService {
    
    public User findById(Long id) {
        // 同步数据库查询
        return userRepository.findById(id).orElse(null);
    }
    
    public List<User> findAll() {
        // 同步数据库查询
        return userRepository.findAll();
    }
}
```

### 配置示例

在 application.yaml 中配置 Spring MVC：

```yaml
spring:
  mvc:
    servlet:
      path: /api
  web:
    resources:
      static-locations: classpath:/static/
```

## 测试

模块使用 JUnit 5 进行测试，并集成了 WebTestClient 用于测试 RESTful API：

```java
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.test.web.reactive.server.WebTestClient;

@WebFluxTest(UserController.class)
public class UserControllerTest {
    
    @Autowired
    private WebTestClient webTestClient;
    
    @Test
    public void testGetUserById() {
        webTestClient.get()
            .uri("/users/1")
            .exchange()
            .expectStatus().isOk()
            .expectBody(User.class)
            .isEqualTo(new User(1L, "John Doe", "john@example.com"));
    }
}
```

## 注意事项

- 适用于传统的同步阻塞式 Web 应用
- 注意处理并发请求，避免阻塞主线程
- 合理配置线程池大小，优化性能
- 考虑使用异步方法处理耗时操作

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5