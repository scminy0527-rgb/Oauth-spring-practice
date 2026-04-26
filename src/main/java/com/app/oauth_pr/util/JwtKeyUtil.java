package com.app.oauth_pr.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

@Component
@Data
@RequiredArgsConstructor
public class JwtKeyUtil {
//    시크릿 키
    @Value("${jwt.secret}")
    private String secretKey;

//    유저의 id 랑 이메일을 받아서 jwt 키를 만드는 매서드 정의
//    access 토큰 만드는 기능
    public String generateAccessToken(Map<String, Object> claims) {

        long period = 1000L * 60 * 60 * 24;
        Date dealLine = new Date(System.currentTimeMillis() + period);

        String jwtKey = Jwts.builder()
                .claims(claims)
                .issuedAt(new Date())
                .expiration(dealLine)
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .compact();

        return jwtKey;
    }

//    refresh 토큰 만드는 것
    public String generateRefreshToken(Map<String, Object> claims) {

        long period = 1000L * 60 * 60 * 24 * 3;
        Date dealLine = new Date(System.currentTimeMillis() + period);

        String jwtKey = Jwts.builder()
                .claims(claims)
                .issuedAt(new Date())
                .expiration(dealLine)
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .compact();

        return jwtKey;
    }
}
