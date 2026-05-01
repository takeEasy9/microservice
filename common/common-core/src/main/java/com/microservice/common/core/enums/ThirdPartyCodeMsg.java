package com.microservice.common.core.enums;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description 第三方错误码与枚举
 * @createDate 2026/5/1 18:02
 * @since 1.0.0
 */
public enum ThirdPartyCodeMsg implements ErrorCodeMsg {
    /**
     * 用户成功
     */
    USER_CODE_MSG_SUCCESS(ThirdPartyCode.THIRD_PARTY_CODE_SUCCESS, "成功", "success");

    private final String code;

    private final String msgZh;

    private final String msgEn;

    ThirdPartyCodeMsg(ErrorCode errorCode, String msgZh, String msgEn) {
        this.code = errorCode.getCode();
        this.msgZh = msgZh;
        this.msgEn = msgEn;
    }

    @Override
    public String getMsgZh() {
        return this.msgZh;
    }

    @Override
    public String getMsgEn() {
        return this.msgEn;
    }

    @Override
    public String getCode() {
        return this.code;
    }
}
