# common-core 模块

## 模块描述

common-core 是一个基础工具库模块，提供了项目中通用的工具类和辅助功能，为其他模块提供基础支持。

## 功能特性

- 集成 Guava 工具库，提供丰富的集合、缓存、并发等工具
- 集成 Commons Lang3，提供字符串处理、日期操作等工具
- 集成 Commons IO，提供文件操作、IO 处理等工具
- 生成源码和 javadoc jar 包，便于代码查阅和文档生成

## 依赖关系

### 核心依赖

| 依赖项           | 版本   | 用途           |
|---------------|------|--------------|
| guava         | 版本管理 | 提供丰富的工具类     |
| commons-lang3 | 版本管理 | 提供字符串、日期等工具类 |
| commons-io    | 版本管理 | 提供文件和 IO 工具类 |

### 测试依赖

| 依赖项           | 版本   | 用途     |
|---------------|------|--------|
| junit-jupiter | 版本管理 | 单元测试框架 |

## 使用方法

### 引入依赖

在项目的 build.gradle 文件中添加：

```gradle
dependencies {
    implementation project(':common:common-core')
}
```

### 工具类使用示例

#### Guava 工具类示例

```java
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;

public class GuavaExample {
    
    public void useImmutableList() {
        // 创建不可变列表
        ImmutableList<String> list = ImmutableList.of("a", "b", "c");
    }
    
    public void useMaps() {
        // 创建并发地图
        Map<String, String> concurrentMap = Maps.newConcurrentMap();
    }
    
    public void useCache() {
        // 创建缓存
        Cache<String, Object> cache = CacheBuilder.newBuilder()
            .maximumSize(1000)
            .expireAfterWrite(10, TimeUnit.MINUTES)
            .build();
    }
}
```

#### Commons Lang3 工具类示例

```java
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;

public class CommonsLang3Example {
    
    public void useStringUtils() {
        // 字符串处理
        String str = "  hello world  ";
        String trimmed = StringUtils.trim(str);
        boolean isEmpty = StringUtils.isEmpty(str);
    }
    
    public void useDateUtils() {
        // 日期处理
        Date date = new Date();
        Date futureDate = DateUtils.addDays(date, 7);
    }
}
```

#### Commons IO 工具类示例

```java
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

public class CommonsIOExample {
    
    public void useFileUtils() throws IOException {
        // 文件操作
        File file = new File("example.txt");
        String content = FileUtils.readFileToString(file, StandardCharsets.UTF_8);
        FileUtils.writeStringToFile(file, "Hello World", StandardCharsets.UTF_8);
    }
    
    public void useIOUtils() throws IOException {
        // IO 操作
        try (InputStream is = getClass().getResourceAsStream("example.txt")) {
            String content = IOUtils.toString(is, StandardCharsets.UTF_8);
        }
    }
}
```

## 构建配置

### 生成源码和文档

模块配置了自动生成源码 jar 和 javadoc jar：

```gradle
java {
    withJavadocJar()
    withSourcesJar()
}
```

## 版本信息

- 模块类型：Java 库
- 构建工具：Gradle
- 测试框架：JUnit 5