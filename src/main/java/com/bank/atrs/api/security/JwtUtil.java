package com.bank.atrs.api.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // 1️⃣ Constants (INTERVIEW FRIENDLY)
    private static final String SECRET_KEY =
            "atrs-secret-key-atrs-secret-key-atrs"; // >= 32 chars

    private static final long EXPIRATION_TIME =
            1000 * 60 * 60; // 1 hour

    // 2️⃣ Signing key
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    // 3️⃣ Generate JWT
    public String generateToken(String username, String role) {

        // IMPORTANT: enforce ROLE_ prefix
        if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role;
        }

        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // 4️⃣ Extract username
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    // 5️⃣ Extract role
    public String extractRole(String token) {
        return getClaims(token).get("role", String.class);
    }

    // 6️⃣ Validate token
    public boolean validateToken(String token) {
        try {
            getClaims(token);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    // 7️⃣ Internal claims parser
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}