package com.ndedu.utils;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtils {
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    public String generateToken(Long userId,String username) {
       Map<String, Object> claims = new HashMap<String, Object>();
       claims.put("userId", userId);
       claims.put("username", username);
//        生成 Token（令牌）
        return Jwts.builder()
                .claims(claims)  //设置自定义载荷把 userId 和 username 存进去
                .subject(username) //代表这个 Token 是签发给谁的（通常就是用户名）
                .issuedAt(new Date())//签发时间，记录这个 Token 是什么时候生成的
                .expiration(new Date(System.currentTimeMillis() + expiration)) //过期时间表示当前时间加上你设定的有效时长（比如 24 小时）
                .signWith(getkey())//它使用指定的密钥对前面所有内容进行加密计算，生成一段签名
                .compact();//将上面所有的配置组装成一个标准的 JWT 字符串（类似 xxxxx.yyyyy.zzzzz 的三段式结构）。
    }
    /**
     * 获取签名密钥（>= 256 bits）
     */
    private SecretKey getkey() {
        // 将字符串密钥转换为UTF-8编码的字节数组
        //secret 通常是你在 application.yml 里配置的一长串随机字符串
       byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        // 从字节数组创建HMAC-SHA256密钥
       return Keys.hmacShaKeyFor(keyBytes);
    }

}
