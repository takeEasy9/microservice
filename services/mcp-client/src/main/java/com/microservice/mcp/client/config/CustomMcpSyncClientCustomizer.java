package com.microservice.mcp.client.config;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.spec.McpSchema;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.mcp.customizer.McpClientCustomizer;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;


/**
 * @author takeEasy9
 * @version 1.0.0
 * @description
 * @createDate 2026/5/10 9:02
 * @since 1.0.0
 */
@Component
public class CustomMcpSyncClientCustomizer implements McpClientCustomizer<McpClient.AsyncSpec> {
    private static final Logger logger = LoggerFactory.getLogger(CustomMcpSyncClientCustomizer.class);

    @Override
    public void customize(String name, McpClient.AsyncSpec spec) {
        spec.toolsChangeConsumer(tools -> {
            for (McpSchema.Tool tool : tools) {
                logger.info("tool name: {}, tool desc: {}", tool.name(), tool.description());
            }
            return Mono.empty();
        });
    }
}
