package com.microservice.common.core.enums;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description 用户错误编码与消极枚举
 * @createDate 2026/5/1 18:01
 * @since 1.0.0
 */
public enum UserCodeMsg implements ErrorCodeMsg {
    /**
     * 用户成功
     */
    USER_CODE_MSG_SUCCESS(UserCode.USER_CODE_SUCCESS, "成功", "success");

    private final String code;

    private final String msgZh;

    private final String msgEn;

    UserCodeMsg(ErrorCode errorCode, String msgZh, String msgEn) {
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
