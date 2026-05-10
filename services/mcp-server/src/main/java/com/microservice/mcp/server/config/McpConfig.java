package com.microservice.mcp.server.config;

import com.microservice.mcp.server.CommonTool;
import io.modelcontextprotocol.spec.McpSchema;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description mcp 配置类
 * @createDate 2026/5/9 21:16
 * @since 1.0.0
 */
@Configuration
public class McpConfig {
    private static final Logger logger = LoggerFactory.getLogger(McpConfig.class);

    @Bean
    ToolCallbackProvider tools(CommonTool commonTool) {
        return MethodToolCallbackProvider.builder().toolObjects(commonTool).build();
    }

    /**
     * 配置服务能力
     * @return McpSchema.ServerCapabilities.Builder
     */
    @Bean
    public McpSchema.ServerCapabilities.Builder capabilitiesBuilder() {
        return McpSchema.ServerCapabilities.builder()
                .tools(true)
                .prompts(true)
                .resources(true, true);
    }
}
