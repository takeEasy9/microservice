package com.microservice.common.core.enums;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description 接口错误编码与消息接口
 * @createDate 2026/5/1 17:56
 * @since 1.0.0
 */
public interface ErrorCodeMsg extends ErrorCode {
    /**
     * 获取中文消息
     * @return String 中文消息
     */
    String getMsgZh();

    /**
     * 获取英文消息
     * @return String 英文消息
     */
    String getMsgEn();
}
