package com.microservice.mcp.stdio.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description mcp server 启动类
 * @createDate 2026/5/10 8:33
 * @since 1.0.0
 */
@SpringBootApplication
public class McpStdioServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(McpStdioServerApplication.class, args);
    }
}
