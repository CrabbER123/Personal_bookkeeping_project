package com.ityihang.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

public class JwtUtil {
    //KEY
     private static final String SECRET = "ityihang.personalbookkeepingproject.walletkey";
     private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    //生成令牌
    public String generateToken(Integer userId) {
        //令牌有效时间为24小时 24*60*60*1000毫秒
        long EXPIRATION_MS = 24 * 60 * 60 * 1000;
        return Jwts.builder()
                .subject(userId.toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                .signWith(KEY).compact();
    }

    //解析令牌
    public Integer parseUserId(String token) {
        return Integer.valueOf(Jwts.parser().verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject());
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
