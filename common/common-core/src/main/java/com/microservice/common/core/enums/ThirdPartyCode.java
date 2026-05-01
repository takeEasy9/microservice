package com.microservice.common.core.enums;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description 用户错误编码枚举, A-BB-CCC型, 2-第三方错误, 01-用户中心
 * @createDate 2026/5/1 18:52
 * @since 1.0.0
 */
public enum ThirdPartyCode implements ErrorCode {
    /**
     * GUI成功
     */
    THIRD_PARTY_CODE_SUCCESS("301000"),
    ;

    private final String code;

    ThirdPartyCode(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return this.code;
    }
}
