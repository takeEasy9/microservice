package com.microservice.mcp.stdio.server.config;

import com.microservice.mcp.stdio.server.DateTimeService;
import io.modelcontextprotocol.spec.McpSchema;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description
 * @createDate 2026/5/9 21:25
 * @since 1.0.0
 */
@Configuration
public class ExampleConfig {
    @Bean
    public ToolCallbackProvider dateTimeTools(DateTimeService dateTimeService) {
        return MethodToolCallbackProvider.builder().toolObjects(dateTimeService).build();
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
