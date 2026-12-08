package com.ndedu.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

//标志当前类是配置类
@Configuration
//启用spring安全框架的安全功能
@EnableWebSecurity
//方法级别的安全，
@EnableMethodSecurity
public class SecurityConfig {
    // 1. 【必须补充】声明并注入你的 JWT 过滤器
    @Autowired
//    private JwtAuthenticationFilter jwtAuthenticationFilter;
    //定义不会拦截的路径
    private  static final String[] PUBLIC_PATHS  = {
            "/api/auth/test",
            "/api/auth/login"
    };
    //@Bean 将这个方法的返回值（SecurityFilterChain 对象）交给 Spring 容器管理。
    @Bean
    //作用：配置一条安全过滤器链，拦截所有请求，放行白名单接口，对其余接口进行 JWT 认证，并且不依赖传统的 Session 会话。
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception  {
        http
       //        禁用 CSRF（无状态 JWT API 不需要）
                .csrf(AbstractHttpConfigurer::disable)
//                设置为无状态会话
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                请求授权规则，定义哪些 URL 可以匿名访问，哪些需要登录。
                .authorizeHttpRequests(auth->auth
//                        允许白名单路径（如登录、注册接口）无 Token 直接访问。
                        .requestMatchers(PUBLIC_PATHS).permitAll()
//                        除了白名单，其他所有请求（比如查询订单、修改用户信息）都必须经过身份认证才能访问。
                                .anyRequest().authenticated()
                );

//              添加自定义 JWT 过滤器
//                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
//        构建并返回配置好的 HttpSecurity 对象。包含所有配置的安全过滤规则
        return http.build();

    }
}
