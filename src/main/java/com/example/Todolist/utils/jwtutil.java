package com.example.Todolist.utils;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.sql.Date;

@Component
public class jwtutil {
    private final String SECRET="This project is all about springboot basic applications";
    private final long EXPIRATION=1000*60;
    private final Key secretKey= Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    public String generateToken(String email) {
        return Jwts.builder().setSubject(email).setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(secretKey, SignatureAlgorithm.HS256).compact();
    }
    public String extractEmail(String token) {
        return Jwts.parser().setSigningKey(secretKey).
                build().parseClaimsJws(token).getBody().getSubject();
    }
    public boolean validateToken(String token) {
        try{
                extractEmail(token);
                return true;
        }
        catch(JwtException e){
            return false;
        }
    }
}
