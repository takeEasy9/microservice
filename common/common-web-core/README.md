# common-web-core 模块

## 模块描述

common-web-core 是一个提供 Web 核心功能的通用模块，为 Web 相关模块提供基础支持，依赖于 common-core 和 common-spring 模块，集成了它们的所有能力。

## 功能特性

- 集成 common-core 的基础工具类
- 集成 common-spring 的 Spring Boot 核心功能
- 为 Web 相关模块提供统一的基础依赖
- 支持测试环境配置

## 依赖关系

### 核心依赖

| 依赖项           | 版本  | 用途               |
|---------------|-----|------------------|
| common-core   | 项目内 | 基础工具类            |
| common-spring | 项目内 | Spring Boot 核心功能 |

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-web-core')
}
```

### 基础配置

该模块作为 Web 相关模块的基础，提供了统一的依赖管理，确保 Web 模块能够正常使用 common-core 和 common-spring 的功能。

## 测试

模块使用 JUnit 5 进行测试，测试配置使用标准配置。

## 注意事项

- 该模块主要作为基础依赖模块，为其他 Web 相关模块提供支持
- 确保与 common-core 和 common-spring 模块版本兼容
- 在使用时，需要根据具体的 Web 框架（如 MVC 或 WebFlux）选择相应的具体实现模块

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5