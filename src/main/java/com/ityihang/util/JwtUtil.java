package com.ityihang.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

public class JwtUtil {
    //KEY
    private final String SECRET = "ityihang.personalbookkeepingproject.walletkey";
    private final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    //令牌有效时间为24小时 24*60*60*1000毫秒
    private final long EXPIRATION_MS = 24 * 60 * 60 * 1000;

    //生成令牌
    public String generateToken(Integer userId) {
        String token = Jwts.builder()
                .subject(userId.toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                .signWith(KEY).compact();
        return token;
    }

    //解析令牌
    public Integer parseUserId(String token) {
        Integer subject = Integer.valueOf(Jwts.parser().verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject());
        return subject;
    }

    //校验令牌
    public boolean validateToken(String token){
        try {
            parseUserId(token);
            return true;
        }catch (Exception e){
            return false;
        }
    }
}
