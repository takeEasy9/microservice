// package com.microservice.common.call.interceptor;

// import com.microservice.commom.log.util.TraceUtil;
// import feign.RequestInterceptor;
// import feign.RequestTemplate;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @since 1.0.0
 * @description traceId 透传拦截器
 * @createDate 2026/3/21 14:54
 */
// public class FeignTraceIdInterceptor implements RequestInterceptor {
//     /**
//      * SkyWalking 官方 Header
//      */
//     private static final String SKY_WALKING_SW3_HEADER = "sw3";

//     @Override
//     public void apply(RequestTemplate template) {
//         try {
//             String traceId = TraceUtil.getTraceId();
//             if (traceId.isBlank() || "N/A".equals(traceId)) {
//                 return;
//             }
//             // 传递给下游，自动接续链路
//             template.header(SKY_WALKING_SW3_HEADER, traceId);
//         } catch (Exception ignored) {
//             // 忽略异常，不影响业务
//         }
//     }
// }
