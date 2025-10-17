package com.jwt.com.security;

import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.function.Function;

@Component
public class JwtUtil {

    private final Key secretKey = Keys.hmacShaKeyFor(
            "ThisIsASecretKeyForJwtAuthentication12345".getBytes()
    );

    private final long JWT_EXPIRATION = 1000 * 60 * 60 * 24; // 1 day

    // Generate JWT token
    public String generateToken(String username) {
        return Jwts.builder()
		        .setSubject(username)          // username
		        .claim("role", "USER")           // custom claim
		        .setIssuedAt(new Date())          // issue date
		        .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour expiry
		        .signWith(secretKey, SignatureAlgorithm.HS256) // HMACSHA256 signature
		        .compact();
    }

 // Extract username
    public String extractUsername(String token) {
        if (token == null || token.trim().isEmpty()) return null;
        return extractClaim(token, Claims::getSubject);
    }

    // Extract any claim
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // Extract all claims safely
    private Claims extractAllClaims(String token) {
        if (token == null || token.trim().isEmpty()) {
            throw new IllegalArgumentException("JWT token is missing");
        }
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Check if token is expired
    private boolean isTokenExpired(String token) {
        Date expiration = extractClaim(token, Claims::getExpiration);
        return expiration.before(new Date());
    }

    // Validate token with username
    public static void main(String[] args) {
    	System.out.println("validate");
    
    	
    }
    public boolean validateToken(String token, String username) {
        if (token == null || token.trim().isEmpty()) return false;
        final String extractedUsername = extractUsername(token);
        return extractedUsername != null
                && extractedUsername.equals(username)
                && !isTokenExpired(token);
    }
    
}