package com.projectLGCNS.demo.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;

public class JwtUtil {
    private static final String secretKey = "jhsWebProject11111111111111111111111111111111111111111"; //암호화 키

    public static String generateToken(String userName) {
        long expireation = 1000 * 60 * 60; //유효시간 1시간

        return Jwts.builder()
                .setSubject(userName)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expireation))
                .signWith(SignatureAlgorithm.HS256, secretKey)
                .compact();
    }
}
