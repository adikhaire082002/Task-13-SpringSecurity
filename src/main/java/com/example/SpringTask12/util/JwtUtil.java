package com.example.SpringTask12.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    private final String key = "secret-key-for-this-application-aditya08";
    private final SecretKey secretKey = Keys.hmacShaKeyFor(key.getBytes());

    private final long EXPIRATION_TIME = 1000*60*60; //1 hour


    public String generateToken(Authentication authentication) {

      return   Jwts.builder()
                .setSubject(authentication.getName())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public String getUserNameFromToken(String token) {
        String subject = getClaim(token).getSubject();
        return subject;
    }

    public Claims getClaim(String token) {
        Claims body = Jwts.parser()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return body;
    }

    public boolean validateToken(UserDetails userDetails, String jwtToken) {
            return userDetails.getUsername().equals(getUserNameFromToken(jwtToken)) && !isExpired(jwtToken);
    }

    public boolean isExpired(String token) {
        Date expiration = getClaim(token).getExpiration();
        return expiration.before(new Date());
    }


}
