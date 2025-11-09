package com.avtechky.banking.security;

import com.avtechky.banking.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class AuthUtils {
    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    


    public String generateAccessToken(User user) {
        return Jwts.builder().setSubject(user.getUsername()).
                claim("UserId", user.getId())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*10*60*10)) // 10 hours
                .signWith(getSecretKey())
                .compact();
    }


    public String getUsernameFromToken(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .setAllowedClockSkewSeconds(60)
                .build()
                .parseClaimsJws(token).getBody().getSubject();
    }

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecretKey));
    }

    public Long getUserIdFromToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(getSecretKey())
                    .setAllowedClockSkewSeconds(60)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            return claims.get("UserId", Long.class);
        }catch (Exception e) {
            throw new JwtException("Invalid token");
        }
    }
}