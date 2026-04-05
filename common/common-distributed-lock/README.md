# common-distributed-lock 模块

## 模块描述

common-distributed-lock 是一个提供分布式锁功能的通用模块，基于 Redisson 实现，为微服务架构提供可靠的分布式锁机制，确保在分布式环境下的数据一致性和操作原子性。

## 功能特性

- 基于 Redisson 的分布式锁实现
- 支持多种锁类型：可重入锁、公平锁、读写锁等
- 支持锁的自动过期，防止死锁
- 集成 Spring Boot，使用方便
- 支持测试环境配置

## 依赖关系

### 核心依赖

| 依赖项                          | 版本   | 用途            |
|------------------------------|------|---------------|
| common-core                  | 项目内  | 基础工具类         |
| common-spring                | 项目内  | Spring 基础配置   |
| redisson.spring.boot.starter | 版本管理 | Redisson 核心依赖 |

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-distributed-lock')
}
```

### 配置示例

在 application.yaml 中配置 Redisson 连接：

```yaml
spring:
  redis:
    host: localhost
    port: 6379
    password: 
    timeout: 10000

redisson:
  config:
    singleServerConfig:
      address: redis://localhost:6379
      password: 
      database: 0
      connectionMinimumIdleSize: 10
      connectionPoolSize: 64
      idleConnectionTimeout: 10000
      connectTimeout: 10000
      timeout: 3000
      retryAttempts: 3
      retryInterval: 1500
```

### 分布式锁使用示例

#### 可重入锁示例

```java
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class DistributedLockService {
    
    @Autowired
    private RedissonClient redissonClient;
    
    public void processWithLock() {
        // 获取锁
        RLock lock = redissonClient.getLock("myLock");
        
        try {
            // 尝试获取锁，最多等待10秒，锁自动过期时间为30秒
            boolean locked = lock.tryLock(10, 30, TimeUnit.SECONDS);
            if (locked) {
                // 执行业务逻辑
                System.out.println("获取锁成功，执行业务逻辑");
                // 模拟业务操作
                Thread.sleep(5000);
            } else {
                System.out.println("获取锁失败");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            // 释放锁
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }
}
```

#### 公平锁示例

```java
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FairLockService {
    
    @Autowired
    private RedissonClient redissonClient;
    
    public void processWithFairLock() {
        // 获取公平锁
        RLock fairLock = redissonClient.getFairLock("myFairLock");
        
        try {
            // 加锁
            fairLock.lock();
            // 执行业务逻辑
            System.out.println("获取公平锁成功，执行业务逻辑");
        } finally {
            // 释放锁
            fairLock.unlock();
        }
    }
}
```

#### 读写锁示例

```java
import org.redisson.api.RReadWriteLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReadWriteLockService {
    
    @Autowired
    private RedissonClient redissonClient;
    
    // 读操作
    public void readOperation() {
        RReadWriteLock rwLock = redissonClient.getReadWriteLock("myReadWriteLock");
        rwLock.readLock().lock();
        
        try {
            // 执行读操作
            System.out.println("获取读锁成功，执行读操作");
        } finally {
            rwLock.readLock().unlock();
        }
    }
    
    // 写操作
    public void writeOperation() {
        RReadWriteLock rwLock = redissonClient.getReadWriteLock("myReadWriteLock");
        rwLock.writeLock().lock();
        
        try {
            // 执行写操作
            System.out.println("获取写锁成功，执行写操作");
        } finally {
            rwLock.writeLock().unlock();
        }
    }
}
```

## 测试

模块使用 JUnit 5 进行测试，测试配置使用 test 环境。

## 注意事项

- 确保 Redis 服务正常运行
- 合理设置锁的过期时间，避免死锁
- 注意锁的粒度，避免锁范围过大影响性能
- 在 finally 块中释放锁，确保锁能够被正确释放
- 考虑添加重试机制，提高锁获取的成功率

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5