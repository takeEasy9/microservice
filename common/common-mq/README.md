# common-mq 模块

## 模块描述

common-mq 是一个预留的消息队列模块，用于为微服务架构提供消息队列相关的功能支持。当前模块处于初始状态，后续将根据业务需求集成具体的消息队列实现。

## 功能特性

- 预留模块结构，为后续消息队列功能做准备
- 基础的 Java 项目配置
- 集成 JUnit 5 测试框架

## 依赖关系

### 核心依赖

| 依赖项           | 版本     | 用途     |
|---------------|--------|--------|
| junit-jupiter | 5.10.0 | 单元测试框架 |

## 未来规划

- 集成 RabbitMQ 或 Kafka 等消息队列中间件
- 提供消息发送和接收的统一接口
- 支持消息序列化和反序列化
- 提供消息重试和死信队列机制
- 集成 Spring Cloud Stream 或 Spring AMQP

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-mq')
}
```

### 未来使用示例

#### 消息发送示例

```java
@Service
public class MessageProducer {
    
    @Autowired
    private RabbitTemplate rabbitTemplate;
    
    public void sendMessage(String message) {
        rabbitTemplate.convertAndSend("exchange", "routingKey", message);
    }
}
```

#### 消息接收示例

```java
@Service
public class MessageConsumer {
    
    @RabbitListener(queues = "queue")
    public void receiveMessage(String message) {
        System.out.println("Received message: " + message);
        // 处理消息
    }
}
```

## 测试

模块使用 JUnit 5 进行测试，测试配置使用标准配置。

## 注意事项

- 模块目前处于初始状态，尚未实现具体的消息队列功能
- 后续将根据业务需求添加具体的消息队列依赖和实现
- 建议在使用前先确认模块的实现状态

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5