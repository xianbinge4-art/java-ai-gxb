package com.gxb.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtils {

    // 密钥
    private static final String SIGN_KEY = "tlias";

    // 过期时间（12小时）
    private static final Long EXPIRE = 1000 * 60 * 60 * 12L;

    /**
     * 生成JWT
     */
    public static String generateJwt(Map<String, Object> claims) {

        String jwt = Jwts.builder()
                .addClaims(claims) // 自定义内容
                .signWith(SignatureAlgorithm.HS256, SIGN_KEY) // 签名算法
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE)) // 过期时间
                .compact();

        return jwt;
    }

    /**
     * 解析JWT
     */
    public static Claims parseJwt(String token) {

        Claims claims = Jwts.parser()
                .setSigningKey(SIGN_KEY)
                .parseClaimsJws(token)
                .getBody();

        return claims;
    }
}