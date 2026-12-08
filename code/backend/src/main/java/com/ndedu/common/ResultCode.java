package com.ndedu.common;


//定义响应枚举类
public enum ResultCode {
// 静态常量对象
    SUCCESS(200,"操作成功"),
    ERROR(-1, "操作失败"),
    UNAUTHORIZED(401, "暂未登录或token已经过期"),
    SYSTEM_ERROR(500, "系统错误");

    private Integer code;
    private String msg;

    private ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
    public Integer getCode() {
        return code;
    }
    public String getMessage() {
        return msg;
    }
}
