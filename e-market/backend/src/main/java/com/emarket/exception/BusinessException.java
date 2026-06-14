package com.emarket.exception;

/**
 * 自定义业务异常 —— 用于抛出可预期的业务逻辑错误
 *
 * 与 GlobalExceptionHandler 配合使用:
 *   抛出 BusinessException(400, "库存不足") 后, 全局异常处理器会捕获并返回
 *   {"code": 400, "message": "库存不足"} 给前端
 *
 * 包含业务错误码和错误消息, 错误码遵循 HTTP 状态码语义:
 *   400 - 参数/业务逻辑错误
 *   401 - 未授权/Token过期
 *   404 - 资源不存在
 *   500 - 服务器内部错误
 */
public class BusinessException extends RuntimeException {
    /** 业务错误码 */
    private final Integer code;

    /**
     * 创建默认500错误码的异常
     * @param message 错误描述
     */
    public BusinessException(String message) {
        super(message);
        this.code = 500;
    }

    /**
     * 创建指定错误码的异常
     * @param code    业务错误码
     * @param message 错误描述
     */
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    /** 获取业务错误码 */
    public Integer getCode() { return code; }
}
