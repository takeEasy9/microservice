package com.microservice.mcp.server;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.util.Map;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description
 * @createDate 2026/5/9 21:13
 * @since 1.0.0
 */
@Component
public class CommonTool {
    private static final Logger logger = LoggerFactory.getLogger(CommonTool.class);


    @Tool(description = "获取某个城市当前天气预报")
    String getCurrentWeather(@ToolParam(description = "城市名") String city) {
        logger.info("准备查询 {} 天气预报", city);
        RestClient client = RestClient.create(URI.create("https://api.vvhan.com"));
        Map<?, ?> result = client.get()
                .uri("/api/weather?city={0}", city)
                .retrieve().body(Map.class);
        try {
            logger.info("result: {}", new ObjectMapper().writeValueAsString(result));
            return new ObjectMapper().writeValueAsString(result);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Tool(description = "获取IP地址详细信息")
    String getIpAddressInfo(@ToolParam(description = "IP地址") String ip) {
        logger.info("准备查询 {} 详细信息", ip);
        RestClient client = RestClient.create(URI.create("https://api.vvhan.com"));
        Map<?, ?> result = client.get().uri("/api/ipInfo?ip={0}", ip).retrieve().body(Map.class);
        try {
            return new ObjectMapper().writeValueAsString(result);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
