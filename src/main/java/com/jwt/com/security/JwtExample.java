package com.jwt.com.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtExample {

    public static void main(String[] args) {
        // Secret key (keep it safe!)
        Key secretKey = Keys.hmacShaKeyFor("ThisIsASecretKeyForJwtAuthentication12345".getBytes());

        // Generate JWT token
        String jwtToken = Jwts.builder()
                .setSubject("testuser")          // username
                .claim("role", "USER")           // custom claim
                .setIssuedAt(new Date())          // issue date
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour expiry
                .signWith(secretKey, SignatureAlgorithm.HS256) // HMACSHA256 signature
                .compact();

        System.out.println("Generated JWT Token:");
        System.out.println(jwtToken);

        // Verify and parse JWT
        var claims = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(jwtToken)
                .getBody();

        System.out.println("\nDecoded Claims:");
        System.out.println("Username: " + claims.getSubject());
        System.out.println("Role: " + claims.get("role"));
        System.out.println("Expiration: " + claims.getExpiration());
    }
}

