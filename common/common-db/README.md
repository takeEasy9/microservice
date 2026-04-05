# common-db 模块

## 模块描述

common-db 是一个提供数据库访问功能的通用模块，基于 Spring Data JPA 和 Druid 连接池实现，为微服务架构提供高效、可靠的数据库操作能力。

## 功能特性

- 基于 Spring Data JPA 的 ORM 支持
- 集成 Druid 连接池，提供高性能的数据库连接管理
- 支持测试环境配置
- 提供统一的数据库访问接口

## 依赖关系

### 核心依赖

| 依赖项                          | 版本     | 用途                   |
|------------------------------|--------|----------------------|
| common-core                  | 项目内    | 基础工具类                |
| spring-boot-starter-data-jpa | BOM 管理 | Spring Data JPA 核心依赖 |
| druid.spring.boot.starter    | 版本管理   | Druid 连接池            |

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-db')
}
```

### 配置示例

在 application.yaml 中配置数据库连接：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/example_db?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=UTC
    username: root
    password: password
    driver-class-name: com.mysql.cj.jdbc.Driver
    type: com.alibaba.druid.pool.DruidDataSource
    druid:
      initial-size: 5
      min-idle: 5
      max-active: 20
      max-wait: 60000
      time-between-eviction-runs-millis: 60000
      min-evictable-idle-time-millis: 300000
      validation-query: SELECT 1 FROM DUAL
      test-while-idle: true
      test-on-borrow: false
      test-on-return: false
      pool-prepared-statements: true
      max-pool-prepared-statement-per-connection-size: 20
      filters: stat,wall,log4j
      connection-properties: druid.stat.mergeSql=true;druid.stat.slowSqlMillis=5000
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
```

### 实体类示例

```java
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String email;
    
    // getters and setters
    // ...
}
```

### 仓库接口示例

```java
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
```

### 服务层示例

```java
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    public User save(User user) {
        return userRepository.save(user);
    }
    
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
```

## 测试

模块使用 test 环境配置进行测试，确保数据库操作的正确性。

## 注意事项

- 确保数据库服务正常运行
- 合理配置 Druid 连接池参数以优化性能
- 注意 JPA 实体类的映射关系
- 考虑添加事务管理以确保数据一致性

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5