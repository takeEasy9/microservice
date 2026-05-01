package com.microservice.common.core.enums;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description 系统错误编码枚举, A-BB-CCC型, 2-系统执行错误, 01-用户中心
 * @createDate 2026/5/1 18:52
 * @since 1.0.0
 */
public enum SystemCode implements ErrorCode {
    /**
     * 用户中心错误编码枚举
     */
    SYSTEM_CODE_SUCCESS("201000");

    private final String code;

    SystemCode(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return this.code;
    }
}
