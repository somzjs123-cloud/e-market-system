package com.emarket.common;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * 统一 API 响应结果封装 —— 所有 Controller 接口都返回此类型
 *
 * @param <T> 响应数据的泛型类型
 *
 * 使用示例:
 *   Result.success(data)           — 成功, 返回数据
 *   Result.success(data, pageInfo) — 成功, 返回数据及分页信息
 *   Result.error(400, "参数错误")   — 业务失败, 带错误码
 *   Result.error("系统繁忙")        — 服务器内部错误 (默认500)
 *
 * @JsonInclude(NON_NULL) 确保 page 字段为 null 时不序列化到 JSON
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Result<T> {
    /** HTTP 状态码风格: 200成功, 400参数错误, 401未授权, 404不存在, 500服务器错误 */
    private Integer code;
    /** 提示信息 */
    private String message;
    /** 响应数据载体 */
    private T data;
    /** 分页信息 (仅分页查询时不为null) */
    private PageInfo page;

    public Result() {}

    private Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // ====== 成功响应的工厂方法 ======

    /** 成功但无数据返回 (如删除操作) */
    public static <T> Result<T> success() {
        return new Result<>(200, "success", null);
    }

    /** 成功且返回数据 */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }

    /** 成功返回数据并附带分页元信息 */
    public static <T> Result<T> success(T data, PageInfo page) {
        Result<T> result = new Result<>(200, "success", data);
        result.setPage(page);
        return result;
    }

    // ====== 错误响应的工厂方法 ======

    /** 自定义错误码和错误消息 */
    public static <T> Result<T> error(Integer code, String message) {
        return new Result<>(code, message, null);
    }

    /** 默认500服务器错误 */
    public static <T> Result<T> error(String message) {
        return new Result<>(500, message, null);
    }

    // ====== Getter / Setter ======
    public Integer getCode() { return code; }
    public void setCode(Integer code) { this.code = code; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
    public PageInfo getPage() { return page; }
    public void setPage(PageInfo page) { this.page = page; }
}
