package com.ndedu.common;

import lombok.Data;

//处理一些公用逻辑，比如响应
@Data
public class Result<T> {
    /** 状态码 */
    private Integer code;

    /** 提示信息 */
    private String message;

    /** 返回数据 */
    private T data;

//    类方法
//    无数据的成功响应（比如删除操作，只需告诉前端成功即可）。
    public static <T> Result<T> ok() {
        Result<T> result = new Result();
        result.setCode(ResultCode.SUCCESS.getCode());
        result.setMessage(ResultCode.SUCCESS.getMessage());
        return result;
    }
    //带数据的成功响应（比如查询列表、登录返回 Token）
    public static <T> Result<T> ok(T data) {
        Result<T> result = ok();
        result.setData(data);
        return result;
    }
    //    无自定义信息的通用错误响应（默认系统错误）。
    public static <T> Result<T> error() {
        Result<T> result = new Result();
        result.setCode(ResultCode.ERROR.getCode());
        result.setMessage(ResultCode.ERROR.getMessage());
        return result;
    }
    // 高度自定义的错误响应，通常用于参数校验失败（此时 data 可以放具体的字段错误提示列表）。
    public static <T> Result<T> error(Integer code, String message,T data) {
        Result<T> result = new Result();
        result.setCode(code);
        result.setMessage(message);
        result.setData(data);
        return result;
    }
}
