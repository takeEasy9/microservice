package com.microservice.user.auth.center.controller;

import com.microservice.commom.log.util.TraceUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * OpenTelemetry 链路追踪测试控制器
 * 用于验证微服务间的分布式追踪功能
 *
 * @author takeEasy9
 * @version 1.0.0
 * @description OpenTelemetry 链路追踪测试接口
 * @createDate 2026/4/28
 * @since 1.0.0
 */
@RestController
@RequestMapping("/api/config")
public class OpentelemetryTraceController {
    private static final Logger log = LoggerFactory.getLogger(OpentelemetryTraceController.class);

    @Value("${spring.application.name:unknown}")
    private String applicationName;

    @Value("${server.port:8080}")
    private int serverPort;

    @GetMapping("/test")
    public Map<String, Object> testTrace() {
        String traceId = TraceUtil.getTraceId();
        String spanId = TraceUtil.genSpanId();
        List<String> endpointList = new ArrayList<>();
        log.info("是否虚拟线程: {}, {}", Thread.currentThread().isVirtual(), System.getProperty("java.version"));
        log.info("========== OpenTelemetry Trace Test ==========");
        log.info("Application: {}", applicationName);
        log.info("Port: {}", serverPort);
        log.info("Trace ID: {}", traceId);
        log.info("Span ID: {}", spanId);
        log.info("Endpoint: /api/config/test");
        log.info("Timestamp: {}", System.currentTimeMillis());
        log.info("================================================");

        Map<String, Object> response = new HashMap<>();
        response.put("applicationName", applicationName);
        response.put("port", serverPort);
        response.put("traceId", traceId);
        response.put("spanId", spanId);
        response.put("endpoint", "/api/config/test");
        response.put("message", "OpenTelemetry trace test successful!");
        response.put("timestamp", System.currentTimeMillis());

        return response;
    }

}
