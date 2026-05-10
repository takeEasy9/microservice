package com.microservice.mcp.client.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.AsyncMcpToolCallbackProvider;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description chat controller
 * @createDate 2026/5/10 8:40
 * @since 1.0.0
 */
@RestController
public class ChatController {
    private final ChatClient chatClient;

    public ChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/ask")
    public Answer  ask(@RequestBody Question question) {
        return chatClient.prompt()
                .user(question.question())
                .call()
                .entity(Answer.class);

    }

    record Answer(String answer) {
    }

    record Question(String question) {
    }
}
