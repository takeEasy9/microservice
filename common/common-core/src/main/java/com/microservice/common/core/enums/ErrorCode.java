package com.microservice.common.core.enums;

/**
 * @author takeEasy9
 * @version 1.0.0
 * @description 接口错误编码
 * @createDate 2026/5/1 17:43
 * @since 1.0.0
 */
public interface ErrorCode {
    /**
     * 接口错误编码, A-BB-CCC 型
     * 第一段:错误来源(Type/Source) -- 1位 报警级别和处理策略
     * 1-用户端错误(U)
     * 2-系统执行错误(S)
     * 3-第三方错误(T)
     * 第二段:业务域/服务标识(Domain) -- 2位 业务域/功能域
     * 00-通用/基础架构错误
     * 01-用户中心
     * 02-商品中心
     * 扩容建议:微服务超过99个, 可扩展为3位
     * 第三段:具体错误编号(Case) -- 3或4位 业务错误码
     * 自增数字,标识具体的业务场景
     * 0001-099:该服务内的通用错误, 如用户中心-通用参数错误
     * 100-999:具体场景错误, 如 用户中心-手机号注册-格式错误
     *
     *
     * @return String
     */
    String getCode();
}
