# common-spring 模块

## 模块描述

common-spring 是一个提供 Spring Boot 核心配置的通用模块，为其他模块提供 Spring 基础能力，包括核心启动器、AOP 支持和验证支持。

## 功能特性

- 集成 Spring Boot 核心启动器
- 提供 AOP（面向切面编程）支持
- 提供 Bean 验证支持
- 统一的测试环境配置
- 为其他模块提供 Spring 基础能力

## 依赖关系

### 核心依赖

| 依赖项                            | 版本     | 用途                |
|--------------------------------|--------|-------------------|
| common-core                    | 项目内    | 基础工具类             |
| spring-boot-starter            | BOM 管理 | Spring Boot 核心启动器 |
| spring-boot-starter-aop        | BOM 管理 | AOP 支持            |
| spring-boot-starter-validation | BOM 管理 | Bean 验证支持         |

### 测试依赖

| 依赖项                      | 版本     | 用途               |
|--------------------------|--------|------------------|
| spring-boot-starter-test | BOM 管理 | Spring Boot 测试支持 |

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-spring')
}
```

### AOP 使用示例

```java
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    
    @Before("execution(* com.example.service.*.*(..))")
    public void logBefore() {
        System.out.println("方法执行前的日志");
    }
}
```

### 验证使用示例

```java
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class User {
    
    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 20, message = "用户名长度必须在3-20之间")
    private String username;
    
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, message = "密码长度不能少于6位")
    private String password;
    
    // getters and setters
    // ...
}
```

```java
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
public class UserController {
    
    @PostMapping("/users")
    public String createUser(@Valid @RequestBody User user) {
        // 创建用户
        return "用户创建成功";
    }
}
```

## 测试配置

模块配置了所有 common 子模块的测试任务，统一激活 test 环境：

```gradle
tasks.withType(Test).configureEach {
    systemProperty "spring.profiles.active", "test"
}
```

## 注意事项

- 确保 Spring Boot 版本与项目其他模块兼容
- 合理使用 AOP，避免过度使用影响性能
- 注意验证规则的设置，确保数据的有效性
- 在测试环境中正确配置相关依赖

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5