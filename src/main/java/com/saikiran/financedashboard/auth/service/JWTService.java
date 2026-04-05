package com.saikiran.financedashboard.auth.service;

import com.saikiran.financedashboard.auth.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JWTService {

    private final String secretKey = "mysecretkeymysecretkeymysecretkey";

    //  Generate Token
    public String generateToken(User user) {

        Map<String, Object> claims = new HashMap<>();
        claims.put("role", user.getRole().name());

        return Jwts.builder()
                   .claims(claims) // cleaner than claims().add().and()
                   .subject(user.getUsername())
                   .issuedAt(new Date(System.currentTimeMillis()))
                   .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30)) // 30 mins
                   .signWith(getKey())
                   .compact();
    }

    //  Extract Username
    public String extractUserName(String token) {
        return extractAllClaims(token).getSubject();
    }

    //  Validate Token
    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            final String username = extractUserName(token);
            return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
        } catch (Exception e) {
            return false;
        }
    }

    //  Check Expiration
    private boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    //  Extract All Claims
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                   .setSigningKey(getKey())
                   .build()
                   .parseClaimsJws(token)
                   .getBody();
    }

    public <T> T extractClaim(String token, Function<Claims, T> resolver) {
        final Claims claims = extractAllClaims(token);
        return resolver.apply(claims);
    }

    // Secret Key
    private Key getKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }
}