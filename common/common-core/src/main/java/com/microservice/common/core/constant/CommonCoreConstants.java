package com.microservice.common.core.constant;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description
 * @createDate 2026/3/18 11:02
 * @since 1.0.0
 */
public class CommonCoreConstants {
    private CommonCoreConstants() {
        // 工具类不允许实例化
    }

    /** HTTP 协议前缀 */
    public static final String HTTP_SCHEME = "http://";

    /** HTTPS 协议前缀 */
    public static final String HTTPS_SCHEME = "https://";

    /** 路径分隔符 */
    public static final String PATH_SEPARATOR = "/";

    /** 默认连接超时（毫秒） */
    public static final int DEFAULT_CONNECT_TIMEOUT_MS = 5000;

    /** 默认读取超时（毫秒） */
    public static final int DEFAULT_READ_TIMEOUT_MS = 10000;
}
