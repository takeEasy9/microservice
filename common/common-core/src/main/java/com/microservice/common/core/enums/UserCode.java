package com.microservice.common.core.enums;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description 用户错误编码枚举, A-BB-CCC型, 1-用户端错误, 01-用户中心
 * @createDate 2026/5/1 18:53
 * @since 1.0.0
 */
public enum UserCode implements ErrorCode {
    /**
     * 用户中心
     */
    USER_CODE_SUCCESS("101000"),
    ;

    private final String code;

    UserCode(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return this.code;
    }
}
