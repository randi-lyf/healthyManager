package com.ndedu.controller;

import com.ndedu.common.Result;
import com.ndedu.service.SysUserService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ndedu.DTO.request.UserLoginRequestDTO;

//标记这是一个专门返回数据（如 JSON）的控制器,后端只需要给前端提供 JSON 数据，不需要返回页面，就统一使用 @RestController。
@RestController
//建立请求 URL 与处理方法之间的映射关系（路由）。类级别的映射，所有接口都会带上 /api/auth前缀
@RequestMapping("/api/auth")
public class Authcontroller {

    @Autowired  //声明依赖
    public SysUserService sysUserService;

    @GetMapping("/test")
    public String test(){
        return "test";
    }
//  登录的请求逻辑
//  功能是：接收前端发来的登录请求（JSON 格式的用户名和密码），
//  进行参数校验后，调用 Service 层验证账号密码，最后将生成的 Token 或用户信息以统一的格式返回给前端。

    //声明这是一个处理 HTTP POST 请求的接口，路径为 /login。
    /**
     * @Valid：触发参数校验。你之前引入的 jakarta.validation 依赖就是为它服务的。
     *                      如果 UserLoginCommandDTO 中的 username
     *                      加了 @NotBlank，前端传空字符串时，这里会直接抛出校验异常，根本不会进入方法体。
     * @RequestBody：告诉 Spring 把前端发来的 JSON 字符串（比如 {"username":"admin",
     *                 "password":"123"}）反序列化成 Java 对象 UserLoginCommandDTO。
     *  UserLoginCommandDTO request：专门用来接收前端参数的；
     *  request 本质上是一个局部变量（引用地址）。它确实指向了一个 UserLoginRequestDTO 的实例。
     * 但这个实例是 Spring 框架通过反射帮你自动 new 出来的，不需要你自己写 new。
     * 如果这个请求的 JSON 格式与 UserLoginRequestDTO 的字段对不上（比如少传了必填项），Spring在创建实例或赋值时就会报错（这也是 @Valid 发挥作用的地方）。
     */
    @PostMapping("/login")
    public Result<?> login(@Valid @RequestBody UserLoginRequestDTO request ){
        System.out.println(request.getUsername());
        System.out.println(request.getPassword());
        //使用依赖
        sysUserService.login(request.getUsername(), request.getPassword());
        return Result.ok("helloword");
    }
}
