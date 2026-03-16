package com.example.finance.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.JwtException;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // Must be at least 32 characters
    private final String SECRET =
            "mysecretkeymysecretkeymysecretkeymysecretkey";

    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    private final long EXPIRATION_TIME = 86400000; // 24 hours


    // ✅ GENERATE TOKEN
    public String generateToken(String email) {

        return Jwts.builder()

                .setSubject(email)

                .setIssuedAt(new Date())

                .setExpiration(
                        new Date(System.currentTimeMillis() + EXPIRATION_TIME)
                )

                .signWith(key, SignatureAlgorithm.HS256)

                .compact();
    }


    // ✅ EXTRACT EMAIL
    public String extractEmail(String token) {

        return extractClaims(token).getSubject();
    }


    // ✅ EXTRACT CLAIMS
    private Claims extractClaims(String token) {

        return Jwts

                .parserBuilder()

                .setSigningKey(key)

                .build()

                .parseClaimsJws(token)

                .getBody();
    }


    // ✅ VALIDATE TOKEN
    public boolean isTokenValid(String token) {

        try {

            Jwts

                    .parserBuilder()

                    .setSigningKey(key)

                    .build()

                    .parseClaimsJws(token);

            return true;

        }

        catch (JwtException | IllegalArgumentException e) {

            return false;
        }
    }

}