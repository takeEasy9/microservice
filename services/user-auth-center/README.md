# user-auth-center 模块

## 模块描述

user-auth-center 是一个用户认证中心模块，用于为微服务架构提供统一的用户认证和授权功能。当前模块处于初始状态，后续将根据业务需求集成具体的认证实现。

## 功能特性

- 预留模块结构，为后续认证功能做准备
- 基础的 Java 项目配置
- 集成 JUnit 5 测试框架

## 依赖关系

### 核心依赖

| 依赖项 | 版本 | 用途 |
|-------|------|------|
| junit-jupiter | 5.10.0 | 单元测试框架 |

## 未来规划

- 集成 Spring Security 和 Spring Security OAuth2
- 提供用户注册、登录、注销功能
- 支持 JWT 令牌生成和验证
- 实现基于角色的权限管理
- 集成第三方登录（如微信、QQ、GitHub等）
- 提供用户信息管理功能

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':services:user-auth-center')
}
```

### 未来使用示例

#### 用户登录示例

```java
@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        String token = authService.login(request.getUsername(), request.getPassword());
        return ResponseEntity.ok(new TokenResponse(token));
    }
    
    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        authService.logout();
        return ResponseEntity.ok("Logout successful");
    }
}
```

#### JWT 配置示例

```yaml
spring:
  security:
    oauth2:
      resourceserver:
        jwt:
          issuer-uri: http://localhost:8080/auth/oauth2/jwks

jwt:
  secret: your-secret-key
  expiration: 3600
```

## 测试

模块使用 JUnit 5 进行测试，测试配置使用标准配置。

## 注意事项

- 模块目前处于初始状态，尚未实现具体的认证功能
- 后续将根据业务需求添加具体的认证依赖和实现
- 建议在使用前先确认模块的实现状态

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5