# common-log 模块

## 模块描述

common-log 是一个提供日志功能的通用模块，集成了 SkyWalking 的 trace 和 logback 工具，用于在日志中输出 traceId 和 spanId，为分布式系统的日志追踪提供支持。

## 功能特性

- 集成 SkyWalking 工具包，支持获取 traceId 和 spanId
- 支持在 Logback 日志中输出 traceId
- 无 Spring 依赖，可在纯 Java 环境中使用
- 提供统一的日志追踪能力

## 依赖关系

### 核心依赖

| 依赖项                        | 版本   | 用途                   |
|----------------------------|------|----------------------|
| common-core                | 项目内  | 基础工具类                |
| skywalking.toolkit.trace   | 版本管理 | 获取 traceId 和 spanId  |
| skywalking.toolkit.logback | 版本管理 | 在日志中输出 traceId       |
| slf4j-api                  | 编译时  | 日志接口（运行时由 Spring 提供） |

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-log')
}
```

### 配置 Logback

在 logback-spring.xml 中配置 SkyWalking 日志增强：

```xml
<?xml version="1.0" encoding="UTF-8"?>
<configuration>
    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder class="ch.qos.logback.core.encoder.LayoutWrappingEncoder">
            <layout class="org.apache.skywalking.apm.toolkit.log.logback.v1.x.TraceIdPatternLogbackLayout">
                <pattern>%d{yyyy-MM-dd HH:mm:ss.SSS} [%X{traceId}] [%thread] %-5level %logger{36} - %msg%n</pattern>
            </layout>
        </encoder>
    </appender>
    
    <root level="info">
        <appender-ref ref="CONSOLE" />
    </root>
</configuration>
```

### 手动获取 traceId 和 spanId

```java
import org.apache.skywalking.apm.toolkit.trace.TraceContext;

public class TraceIdExample {
    
    public void logWithTraceId() {
        // 获取 traceId
        String traceId = TraceContext.traceId();
        // 获取 spanId
        String spanId = TraceContext.spanId();
        
        // 在日志中输出
        System.out.println("TraceId: " + traceId + ", SpanId: " + spanId);
    }
}
```

### 日志使用示例

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogExample {
    
    private static final Logger logger = LoggerFactory.getLogger(LogExample.class);
    
    public void doSomething() {
        // 日志会自动包含 traceId
        logger.info("开始执行任务");
        
        try {
            // 业务逻辑
            logger.debug("执行中...");
        } catch (Exception e) {
            logger.error("执行失败", e);
        }
        
        logger.info("任务执行完成");
    }
}
```

## 测试

模块使用 JUnit 5 进行测试，测试配置使用 test 环境。

## 注意事项

- 确保 SkyWalking  agent 正确配置和启动
- 合理配置日志级别，避免日志过多影响性能
- 注意在生产环境中保护敏感信息，避免在日志中输出敏感数据
- 考虑使用异步日志以提高性能

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5