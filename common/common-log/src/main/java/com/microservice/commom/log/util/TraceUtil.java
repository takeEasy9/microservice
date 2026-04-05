package com.microservice.commom.log.util;

import org.apache.skywalking.apm.toolkit.trace.TraceContext;
import org.slf4j.MDC;

import java.util.UUID;

/**
 * 全链路追踪工具类
 * 1. 优先获取 SkyWalking 原生 traceId、spanId
 * 2. 无 traceId 时自动生成兜底 ID
 * 3. 自动放入 MDC，日志可直接使用 %X{traceId}、%X{spanId}
 * 4. 支持跨线程传递
 */
public final class TraceUtil {

    /**
     * MDC 键名（与 logback .xml 保持一致）
     */
    public static final String KEY_TRACE_ID = "traceId";
    public static final String KEY_SPAN_ID = "spanId";

    private TraceUtil() {
    }

    /**
     * 初始化 trace 上下文（必须在业务执行前调用）
     */
    public static void initTrace() {
        try {
            String traceId = getTraceId();
            String spanId = getSpanId();
            MDC.put(KEY_TRACE_ID, traceId);
            MDC.put(KEY_SPAN_ID, spanId);
        } catch (Exception ignored) {}
    }

    /**
     * 获取 traceId（优先 SkyWalking，无则生成 UUID）
     */
    public static String getTraceId() {
        String traceId = TraceContext.traceId();
        if (traceId.isEmpty() || "N/A".equals(traceId)) {
            traceId = genTraceId();
        }
        return traceId;
    }

    /**
     * 获取 spanId（优先 SkyWalking，无则生成 4 位随机数）
     */
    public static String getSpanId() {
        String spanId = String.valueOf(TraceContext.spanId());
        if ("N/A".equals(spanId)) {
            spanId = genSpanId();
        }
        return spanId;
    }

    /**
     * 生成兜底 traceId
     */
    public static String genTraceId() {
        return "LOCAL-" + UUID.randomUUID().toString().replace("-", "");
    }

    /**
     * 生成兜底 spanId
     */
    public static String genSpanId() {
        return "SPAN-" + (int) ((Math.random() * 9000) + 1000);
    }

    /**
     * 清除 MDC（防止线程复用污染）
     */
    public static void clear() {
        MDC.remove(KEY_TRACE_ID);
        MDC.remove(KEY_SPAN_ID);
    }

    /**
     * 用于子线程传递上下文（包装 Runnable）
     */
    public static Runnable wrap(Runnable runnable) {
        String traceId = getTraceId();
        String spanId = getSpanId();
        return () -> {
            try {
                MDC.put(KEY_TRACE_ID, traceId);
                MDC.put(KEY_SPAN_ID, spanId);
                runnable.run();
            } finally {
                clear();
            }
        };
    }
}