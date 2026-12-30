package com.example.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

@Component
public class JwtTokenUtil {

    // HS256 签名密钥从配置/环境变量读取，长度必须 >= 32 字节（256 位）
    private final SecretKey key;
    private final long expireMillis;

    public JwtTokenUtil(@Value("${tlias.jwt.secret}") String secret,
                        @Value("${tlias.jwt.expire-millis:3600000}") long expireMillis) {
        byte[] secretBytes = secret.getBytes(StandardCharsets.UTF_8);
        if (secretBytes.length < 32) {
            throw new IllegalStateException(
                    "JWT secret is missing or shorter than 32 bytes. Please set the JWT_SECRET environment variable (>= 32 bytes).");
        }
        this.key = Keys.hmacShaKeyFor(secretBytes);
        this.expireMillis = expireMillis;
    }

    public String generateToken(Map<String, Object> claims) {
        Date now = new Date();
        return Jwts.builder()
                .claims(claims)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expireMillis))
                .signWith(key, Jwts.SIG.HS256)
                .compact();
    }

    public Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
