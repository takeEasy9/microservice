package com.microservice.mcp.client.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description
 * @createDate 2026/5/10 9:55
 * @since 1.0.0
 */
@Configuration
public class McpClientConfiguration {


    @Primary
    @Bean
    public ChatClient chatClient(ChatModel chatModel, SyncMcpToolCallbackProvider syncMcpToolCallbackProvider) {
        return ChatClient.builder(chatModel)
                .defaultToolCallbacks(syncMcpToolCallbackProvider)
                .build();
    }
}
