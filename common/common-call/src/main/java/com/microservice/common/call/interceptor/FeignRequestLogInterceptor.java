// package com.microservice.common.call.interceptor;


// import feign.RequestInterceptor;
// import feign.RequestTemplate;
// import feign.Response;
// import feign.Util;
// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;

// import java.io.IOException;
// import java.nio.charset.StandardCharsets;
// import java.util.*;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description Feign 请求日志统一打印拦截器
 * @createDate 2026/3/21 16:37
 * @since 1.0.0
 */
// public class FeignRequestLogInterceptor implements RequestInterceptor {
//     private static final Logger log = LoggerFactory.getLogger("FEIGN-REQUEST");

//     // 敏感头脱敏
//     private static final Set<String> SENSITIVE_HEADERS = new HashSet<>(Arrays.asList(
//             "authorization", "token", "cookie", "set-cookie", "password"
//     ));

//     @Override
//     public void apply(RequestTemplate template) {
//         try {
//             String method = template.method();
//             String url = template.url();
//             Map<String, String> headers = formatHeaders(template.headers());

//             String body = template.body() != null ? new String(template.body(), StandardCharsets.UTF_8) : "";
//             if (body.length() > 2000) {
//                 body = "[TOO LONG, SKIPPED]";
//             }
//             log.info("""
//                     =================================== FEIGN REQUEST ===================================
//                     URL        : {} {}
//                     HEADERS    : {}
//                     BODY       : {}
//                     =====================================================================================""",
//                     method, url,
//                     headers,
//                     body
//             );
//         } catch (Exception e) {
//             log.error("Feign request log print error", e);
//         }
//     }

//     /**
//      * 打印响应日志（提供给外部调用）
//      */
//     public void logResponse(Response response) {
//         try {
//             int status = response.status();
//             String url = response.request().url();
//             String method = response.request().httpMethod().name();
//             String body = "";

//             if (response.body() != null) {
//                 body = Util.toString(response.body().asReader(StandardCharsets.UTF_8));
//                 if (body.length() > 2000) {
//                     body = "[TOO LONG, SKIPPED]";
//                 }
//             }

//             log.info("""
//                     =================================== FEIGN RESPONSE ==================================
//                     URL        : {} {}
//                     STATUS     : {}
//                     BODY       : {}
//                     =====================================================================================""",
//                     method, url,
//                     status,
//                     body
//             );
//         } catch (IOException e) {
//             log.error("Feign response log print error", e);
//         }
//     }

//     /**
//      * 头信息格式化（Feign 头是 Map<String, Collection<String>>）
//      */
//     private Map<String, String> formatHeaders(Map<String, Collection<String>> headersMap) {
//         Map<String, String> result = new HashMap<>();
//         for (Map.Entry<String, Collection<String>> entry : headersMap.entrySet()) {
//             String key = entry.getKey().toLowerCase(Locale.ROOT);
//             String value = String.join(",", entry.getValue());

//             if (SENSITIVE_HEADERS.contains(key)) {
//                 result.put(entry.getKey(), "[PROTECTED]");
//             } else {
//                 result.put(entry.getKey(), value);
//             }
//         }
//         return result;
//     }
// }
