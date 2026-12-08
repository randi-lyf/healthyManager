package com.ndedu.exception;

import com.ndedu.common.Result;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.View;

import java.util.List;
import java.util.stream.Collectors;

//标记为全局异常的处理类
//作用是：拦截项目中抛出的各种异常，并统一转换成前端能够识别的 Result 格式返回，避免将丑陋的 500 错误堆栈直接暴露给前端。
@RestControllerAdvice  //自动扫描restController和Controller类
public class GlobalExceptionHandler {
    private final View error;

    public GlobalExceptionHandler(View error) {
        this.error = error;
    }
//异常处理类型

//  处理参数校验异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> handleValidException (MethodArgumentNotValidException e) {
//      从异常中获取所有的字段错误信息，返回一个集合用list接收
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
//        构建错误信息
        String message = fieldErrors.stream()
                   //异常字段名：异常信息
                .map(error->error.getField()+":"+error.getDefaultMessage())
                //收集信息，以  , 分割
                .collect(Collectors.joining(","));
//        返回错误信息和错误码
        return Result.error(400,message,null);
    }

}
