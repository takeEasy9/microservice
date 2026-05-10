package com.microservice.mcp.server.controller;

import io.modelcontextprotocol.server.McpAsyncServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import reactor.core.publisher.Mono;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description
 * @createDate 2026/5/10 9:00
 * @since 1.0.0
 */
public class ServerController {
    private static final Logger logger = LoggerFactory.getLogger(ServerController.class);
    private final McpAsyncServer mcpAsyncServer;

    public ServerController(McpAsyncServer mcpAsyncServer) {
        this.mcpAsyncServer = mcpAsyncServer;
    }

    @GetMapping("/remove/tool/{name}")
    public Mono<Void> removeTool(@PathVariable String name) {
        logger.info("remove tool , tool name is {}", name);
        return mcpAsyncServer.removeTool(name);
    }
}
